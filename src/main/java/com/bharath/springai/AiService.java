package com.bharath.springai;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.audio.transcription.AudioTranscriptionPrompt;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.document.Document;
import org.springframework.ai.moderation.Moderation;
import org.springframework.ai.moderation.ModerationPrompt;
import org.springframework.ai.moderation.ModerationResult;
import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionModel;
import org.springframework.ai.openai.OpenAiAudioTranscriptionOptions;
import org.springframework.ai.openai.OpenAiModerationModel;
import org.springframework.ai.openai.api.OpenAiAudioApi.TranscriptResponseFormat;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;

import com.bharath.springai.tools.WeatherAdvise;
import com.bharath.springai.tools.WeatherTools;

import reactor.core.publisher.Flux;

@Service
public class AiService {
	
	private ChatClient chatClient;

	@Autowired
	private VectorStore vectorStore;
	
	@Autowired
	private OpenAiAudioTranscriptionModel openaiAudioTranscriptionModel;
	
	@Autowired
	private OpenAiAudioSpeechModel openAiAudioSpeechModel;
	
	@Autowired
	private OpenAiModerationModel moderationModel;
	
	private static final Logger log = LoggerFactory.getLogger(AiService.class);

	
	public AiService(ChatClient.Builder builder,ChatMemory chatMemory) {
		chatClient = builder.defaultAdvisors(new SimpleLoggerAdvisor(),MessageChatMemoryAdvisor.builder(chatMemory).build()).build();
	}
	
	public ChatResponse generateAnswer(String question) {
		log.info("Generating answer for question: {} ...\n--------------------------->>", question);
		ChatResponse resp = chatClient.prompt(question).call().chatResponse();
		log.info("---------------------------<<DONE");
		return resp;
	}
	
	public Flux<ChatResponse> streamChatResponse(String question) {
		log.info("Generating ChatResponse for question: {} ...\n--------------------------->>", question);
		return chatClient.prompt(question).stream().chatResponse();
	}
	
	public Flux<String> streamAnswer(String question) {
		log.info("Generating answer for question: {} ...\n--------------------------->>", question);
		return chatClient.prompt(question).stream().content();
	}
	
	public List<Document> searchJobs(String query) {
		return vectorStore.similaritySearch(SearchRequest.builder().topK(2).query(query).build());
	}

	public Object answer(String query) {
		return chatClient.prompt(query).advisors(QuestionAnswerAdvisor.builder(vectorStore).build()).call().content();
	}
	public Object answerLegal(String query) {
		return chatClient.prompt(query).advisors(QuestionAnswerAdvisor.builder(vectorStore).build()).call().content();
	}
	public String explainImage(String prompt, String path) {
		log.info("Explaining image for prompt: {} ...\n--------------------------->>", prompt);
		String explanation = chatClient.prompt()
				.user(u -> u.text(prompt).media(MimeTypeUtils.IMAGE_JPEG, new FileSystemResource(path))).call()
				.content();
		log.info("---------------------------<<DONE: {}", explanation);
		return explanation;
	}
	
	public String getDietAdvice(String prompt, String path, String path2) {
		return chatClient.prompt()
				.user(u -> u.text(prompt)
						.media(MimeTypeUtils.IMAGE_JPEG, new FileSystemResource(path))
						.media(MimeTypeUtils.IMAGE_JPEG, new FileSystemResource(path2))).call().content();
	}

	public String speechToText(String path) {
		log.info("Transcribing audio from path: {} ...\n--------------------------->>", path);
		OpenAiAudioTranscriptionOptions options = OpenAiAudioTranscriptionOptions.builder().responseFormat(TranscriptResponseFormat.TEXT).build();
		AudioTranscriptionPrompt prompt = new AudioTranscriptionPrompt(new FileSystemResource(path), options);
		return openaiAudioTranscriptionModel.call(prompt ).getResult().getOutput();
	}
	
	public String speechToQuiz(String path) {
		String transcrption = speechToText(path);
		return generateAnswer("Generate a multiple choice quiz from the following text: "+transcrption).getResult().getOutput().getText();
	}

	public byte[] textToSpeech(String text) {
		return openAiAudioSpeechModel.call(text);
	}
	
	public String weatherQuery(String query) {
//		ToolCallback[] tools = ToolCallbacks.from(new WeatherTools());
//		ToolCallingChatOptions chatOptions = ToolCallingChatOptions.builder()
//		    .toolCallbacks(tools)
//		    .
//		    .build();
//		Prompt prompt = new Prompt(query, chatOptions);
		String result = chatClient.prompt(query).tools(new WeatherTools()).call().content();
		System.out.println("weatherQuery result: " + result);
		return chatClient.prompt(result).tools(new WeatherAdvise()).call().content();
	}
	
	public ModerationResult moderateContent(String content) {
		 Moderation output = moderationModel.call(new ModerationPrompt(content)).getResult().getOutput();
		 return output.getResults().get(0);
	}
	
}

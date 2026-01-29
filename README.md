### Environment
* Docker
* Maria DB

### LLMs on Docker
* Run LLM on port 8181 as follow
  docker run -p 8181:8080 -v models:/models localai/localai:latest
  
* Import LLMs:
  * qwen3-vl-2b-instruct  
  * qwen3-embedding-4b
  * whisper-tiny-en
  * pocket-tts

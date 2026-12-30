package com.example.RagApplication.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ChatService {

    @Autowired
    VectorStore vectorStore;

    private ChatClient chatClient;

//    public ChatService(ChatClient.Builder chatClient, SessionService sessionService){
//        this.chatClient = chatClient.defaultAdvisors(SessionAdvisors.builder(sessionService).build() ).build();
//    }
    public ChatService(ChatClient.Builder chatClient, SessionService sessionService){
        this.chatClient = chatClient.defaultAdvisors().build();
    }


    public void saveData(List<String> list){
            List<Document> doc = list.stream().map(Document::new).collect(Collectors.toList());

            vectorStore.add(doc);
    }


    public Flux<String> response(String message, String sessionId) {
//        SearchRequest searchRequest = SearchRequest.builder().query(message).topK(5).similarityThreshold(0.6).build();
//       List<Document> documents = vectorStore.similaritySearch(searchRequest);
//       List<String> documentList = documents.stream().map(x -> x.getText()).toList();
//
//       log.info("Document List that Match this User Query {}",documentList);
//
//       String contextdata = String.join(", ",documentList);

        Advisor retrievalAugmentationAdvisor = RetrievalAugmentationAdvisor.builder()
                .documentRetriever(VectorStoreDocumentRetriever.builder()
                        .topK(3)
                        .similarityThreshold(0.50)
                        .vectorStore(vectorStore)
                        .build())
                .queryAugmenter(ContextualQueryAugmenter.builder().allowEmptyContext(true).build())
                .build();

        return chatClient.prompt()
                .advisors(retrievalAugmentationAdvisor)
                .user(message)
                .stream()
                .content();
    }
}

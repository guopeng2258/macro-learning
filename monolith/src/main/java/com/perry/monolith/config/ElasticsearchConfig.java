//package com.perry.monolith.config;
//
//import co.elastic.clients.elasticsearch.ElasticsearchClient;
//import co.elastic.clients.json.jackson.JacksonJsonpMapper;
//import co.elastic.clients.transport.ElasticsearchTransport;
//import co.elastic.clients.transport.rest_client.RestClientTransport;
//import org.apache.http.HttpHost;
//import org.apache.http.HttpRequestInterceptor;
//import org.elasticsearch.client.RestClient;
//import org.elasticsearch.client.RestClientBuilder;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
//
///**
// * @description Elasticsearch配置类
// */
//@Configuration
//@EnableElasticsearchRepositories(basePackages = "com.perry.monolith.nosql.elasticsearch.repository")
//public class ElasticsearchConfig {
//
//    @Value("${spring.elasticsearch.uris}")
//    private String elasticsearchUri;
//
//    @Bean
//    public RestClient restClient() {
//        // 解析URI获取主机和端口
//        String[] parts = elasticsearchUri.replace("http://", "").split(":");
//        String hostname = parts[0];
//        int port = Integer.parseInt(parts[1]);
//
//        RestClientBuilder builder = RestClient.builder(new HttpHost(hostname, port));
//        builder.setHttpClientConfigCallback(httpClientBuilder -> {
//            httpClientBuilder.addInterceptorLast((HttpRequestInterceptor)
//                    (request, context) -> {
//                        request.addHeader("X-Elastic-Product", "Elasticsearch");
//                        request.addHeader("Content-Type", "application/json");
//                    });
//            return httpClientBuilder;
//        });
//
//        return builder.build();
//    }
//
//    @Bean
//    public ElasticsearchTransport elasticsearchTransport(RestClient restClient) {
//        return new RestClientTransport(restClient, new JacksonJsonpMapper());
//    }
//
//    @Bean
//    public ElasticsearchClient elasticsearchClient(ElasticsearchTransport transport) {
//        return new ElasticsearchClient(transport);
//    }
//}
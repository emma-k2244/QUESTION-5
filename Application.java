

package vu.gateawayconfig;


public final class GatewayConfig {
    // Static instance - eagerly initialized (thread-safe)
    private static final GatewayConfig instance = new GatewayConfig();
    
    private String apiKey;
    private String baseUrl;
    private int timeout;
    private int maxConnections;
    
    
    private GatewayConfig() {
        this.apiKey = "";
        this.baseUrl = "http://localhost:8080";
        this.timeout = 30000;
        this.maxConnections = 100;
    }
    
    
    public static GatewayConfig getInstance() {
        return instance;
    }
    
    public String getApiKey() {
        return apiKey;
    }
    
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
    public String getBaseUrl() {
        return baseUrl;
    }
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }
    public int getTimeout() {
        return timeout;
    }
    public void setTimeout(int timeout) {
        this.timeout = timeout;
    } 
    public int getMaxConnections() {
        return maxConnections;
    }
    public void setMaxConnections(int maxConnections) {
        this.maxConnections = maxConnections;
    }
}
public class Application {
    public static void main(String[] args) {
      
        GatewayConfig config = GatewayConfig.getInstance();
        
        // Configure the application
        config.setApiKey("sk-12345");
        config.setBaseUrl("https://api.example.com");
        config.setTimeout(5000);
        
        // Use the configuration throughout the application
        System.out.println("API Key: " + config.getApiKey());
        System.out.println("Base URL: " + config.getBaseUrl());
        System.out.println("Timeout: " + config.getTimeout());
        
        
        GatewayConfig sameInstance = GatewayConfig.getInstance();
        System.out.println("Same instance: " + (config == sameInstance));
    }
}


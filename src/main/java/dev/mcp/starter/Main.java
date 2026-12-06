package dev.mcp.starter;

import io.modelcontextprotocol.json.McpJsonDefaults;
import io.modelcontextprotocol.server.McpServer;
import io.modelcontextprotocol.server.transport.StdioServerTransportProvider;
import io.modelcontextprotocol.spec.McpSchema.CallToolResult;
import io.modelcontextprotocol.spec.McpSchema.ServerCapabilities;
import io.modelcontextprotocol.spec.McpSchema.TextContent;
import io.modelcontextprotocol.spec.McpSchema.Tool;

import java.util.List;
import java.util.Map;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        var transport = new StdioServerTransportProvider(McpJsonDefaults.getMapper());
        var inputSchema = Map.<String, Object>of(
                "type", "object",
                "properties", Map.of("text", Map.of("type", "string")),
                "required", List.of("text"),
                "additionalProperties", false);
        var echo = Tool.builder("echo", inputSchema)
                .description("Returns the supplied text unchanged.")
                .build();

        McpServer.sync(transport)
                .serverInfo("java-mcp-server", "0.1.0")
                .capabilities(ServerCapabilities.builder().tools(false).build())
                .toolCall(echo, (exchange, request) -> CallToolResult.builder()
                        .content(List.of(new TextContent((String) request.arguments().get("text"))))
                        .isError(false)
                        .build())
                .build();
    }
}

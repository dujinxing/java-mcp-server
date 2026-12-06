# Java MCP Server

使用官方 MCP Java SDK 的入门示例。服务通过标准输入和输出（STDIO）与本地 MCP 客户端通信，支持 MCP `2025-11-25` 会话协议。示例工具 `echo` 接收 `text` 字符串并原样返回。

## 构建

需要 JDK 17 或更高版本和 Maven 3.9 或更高版本。在项目根目录运行：

```sh
mvn clean package
```

构建产物 `target/java-mcp-server.jar` 已包含运行时依赖。

## 连接 MCP 客户端

在支持 `mcpServers` 配置的 MCP 客户端中添加以下配置，并替换 JAR 路径。在 Windows 上可以使用 `C:/projects/java-mcp-server/target/java-mcp-server.jar` 这类形式。

```json
{
  "mcpServers": {
    "java-mcp-server": {
      "command": "java",
      "args": ["-jar", "/absolute/path/to/target/java-mcp-server.jar"]
    }
  }
}
```

连接后调用 `echo`，参数传入 `{"text":"你好，MCP！"}`。返回的文本应为 `你好，MCP！`。

要添加工具，可在 `Main.java` 中定义工具的输入 JSON Schema，并在服务器构建器上注册对应的 `toolCall` 处理函数。STDIO 使用标准输出传输协议消息，应用日志应写入标准错误。

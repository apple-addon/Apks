.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final acceptSocket:Ljava/net/Socket;

.field private final httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

.field private final inputStream:Ljava/io/InputStream;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Ljava/io/InputStream;Ljava/net/Socket;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->inputStream:Ljava/io/InputStream;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    return-void
.end method

.method public run()V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->getTempFileManagerFactory()Lcom/hiby/music/sdk/net/http/server/nano/core/util/IFactory;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/util/IFactory;->create()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object v4, v1

    .line 19
    check-cast v4, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;

    .line 20
    .line 21
    new-instance v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->inputStream:Ljava/io/InputStream;

    .line 26
    .line 27
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/net/Socket;->getInetAddress()Ljava/net/InetAddress;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    iget-object v8, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 34
    .line 35
    move-object v2, v1

    .line 36
    move-object v6, v0

    .line 37
    invoke-direct/range {v2 .. v8}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;-><init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/tempfiles/ITempFileManager;Ljava/io/InputStream;Ljava/io/OutputStream;Ljava/net/InetAddress;Ljava/net/Socket;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/net/Socket;->isClosed()Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/HTTPSession;->execute()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :catchall_0
    move-exception v1

    .line 53
    goto :goto_4

    .line 54
    :catch_0
    move-exception v1

    .line 55
    goto :goto_2

    .line 56
    :cond_0
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->inputStream:Ljava/io/InputStream;

    .line 60
    .line 61
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 65
    .line 66
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->asyncRunner:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;

    .line 72
    .line 73
    invoke-interface {v0, p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;->closed(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;)V

    .line 74
    .line 75
    .line 76
    goto :goto_3

    .line 77
    :goto_2
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    instance-of v3, v1, Ljava/net/SocketException;

    .line 82
    .line 83
    if-eqz v3, :cond_1

    .line 84
    .line 85
    if-eqz v2, :cond_1

    .line 86
    .line 87
    const-string v3, "NanoHttpd Shutdown"

    .line 88
    .line 89
    invoke-virtual {v2, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_1

    .line 94
    .line 95
    instance-of v2, v1, Ljava/net/SocketTimeoutException;

    .line 96
    .line 97
    if-eqz v2, :cond_0

    .line 98
    .line 99
    :cond_1
    const-string v2, "Communication with the client broken, or an bug in the handler code"

    .line 100
    .line 101
    invoke-static {v2, v1}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :goto_3
    return-void

    .line 106
    :goto_4
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->inputStream:Ljava/io/InputStream;

    .line 110
    .line 111
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->acceptSocket:Ljava/net/Socket;

    .line 115
    .line 116
    invoke-static {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->safeClose(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 120
    .line 121
    iget-object v0, v0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->asyncRunner:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;

    .line 122
    .line 123
    invoke-interface {v0, p0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;->closed(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;)V

    .line 124
    .line 125
    .line 126
    throw v1
.end method

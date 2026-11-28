.class public Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private bindException:Ljava/lang/Exception;

.field private hasBinded:Z

.field private httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

.field private final timeout:I


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->hasBinded:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 8
    .line 9
    iput p2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->timeout:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getBindException()Ljava/lang/Exception;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->bindException:Ljava/lang/Exception;

    .line 2
    .line 3
    return-object v0
.end method

.method public hasBinded()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->hasBinded:Z

    .line 2
    .line 3
    return v0
.end method

.method public run()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->getMyServerSocket()Ljava/net/ServerSocket;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 8
    .line 9
    iget-object v1, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->hostname:Ljava/lang/String;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 16
    .line 17
    iget-object v3, v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->hostname:Ljava/lang/String;

    .line 18
    .line 19
    iget v2, v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->myPort:I

    .line 20
    .line 21
    invoke-direct {v1, v3, v2}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    goto :goto_4

    .line 27
    :cond_0
    new-instance v1, Ljava/net/InetSocketAddress;

    .line 28
    .line 29
    iget-object v2, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 30
    .line 31
    iget v2, v2, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->myPort:I

    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/net/InetSocketAddress;-><init>(I)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0, v1}, Ljava/net/ServerSocket;->bind(Ljava/net/SocketAddress;)V

    .line 37
    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->hasBinded:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->getMyServerSocket()Ljava/net/ServerSocket;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->timeout:I

    .line 53
    .line 54
    if-lez v1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :catch_1
    move-exception v0

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v0, v2}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->createClientHandler(Ljava/net/Socket;Ljava/io/InputStream;)Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v1, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 73
    .line 74
    iget-object v1, v1, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->asyncRunner:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;

    .line 75
    .line 76
    invoke-interface {v1, v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/threading/IAsyncRunner;->exec(Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ClientHandler;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :goto_2
    const-string v1, "Communication with the client broken"

    .line 81
    .line 82
    invoke-static {v1, v0}, Lcom/hiby/music/sdk/util/LogPlus;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :goto_3
    iget-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->httpd:Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/NanoHTTPD;->getMyServerSocket()Ljava/net/ServerSocket;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Ljava/net/ServerSocket;->isClosed()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_1

    .line 96
    .line 97
    return-void

    .line 98
    :goto_4
    iput-object v0, p0, Lcom/hiby/music/sdk/net/http/server/nano/core/protocols/http/ServerRunnable;->bindException:Ljava/lang/Exception;

    .line 99
    .line 100
    return-void
.end method

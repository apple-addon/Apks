.class public Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/transport/spi/StreamServer;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lorg/teleal/cling/transport/spi/StreamServer<",
        "Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;",
        ">;"
    }
.end annotation


# static fields
.field private static final log:Ljava/util/logging/Logger;


# instance fields
.field protected final configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

.field protected globalParams:Lorg/apache/http/params/HttpParams;

.field protected router:Lorg/teleal/cling/transport/Router;

.field protected serverSocket:Ljava/net/ServerSocket;

.field private volatile stopped:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/transport/spi/StreamServer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/apache/http/params/BasicHttpParams;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/apache/http/params/BasicHttpParams;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->stopped:Z

    .line 13
    .line 14
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;
    .locals 1

    .line 2
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    return-object v0
.end method

.method public bridge synthetic getConfiguration()Lorg/teleal/cling/transport/spi/StreamServerConfiguration;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    move-result-object v0

    return-object v0
.end method

.method public declared-synchronized getPort()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalPort()I

    .line 5
    .line 6
    .line 7
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0

    .line 12
    throw v0
.end method

.method public declared-synchronized init(Ljava/net/InetAddress;Lorg/teleal/cling/transport/Router;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/transport/spi/InitializationException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iput-object p2, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->router:Lorg/teleal/cling/transport/Router;

    .line 3
    .line 4
    new-instance p2, Ljava/net/ServerSocket;

    .line 5
    .line 6
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 7
    .line 8
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->getListenPort()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 13
    .line 14
    invoke-virtual {v1}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->getTcpConnectionBacklog()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {p2, v0, v1, p1}, Ljava/net/ServerSocket;-><init>(IILjava/net/InetAddress;)V

    .line 19
    .line 20
    .line 21
    iput-object p2, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 22
    .line 23
    sget-object p1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 24
    .line 25
    new-instance p2, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v0, "Created socket (for receiving TCP streams) on: "

    .line 31
    .line 32
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/net/ServerSocket;->getLocalSocketAddress()Ljava/net/SocketAddress;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p1, p2}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 52
    .line 53
    const-string p2, "http.socket.timeout"

    .line 54
    .line 55
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 56
    .line 57
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->getDataWaitTimeoutSeconds()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    mul-int/lit16 v0, v0, 0x3e8

    .line 62
    .line 63
    invoke-interface {p1, p2, v0}, Lorg/apache/http/params/HttpParams;->setIntParameter(Ljava/lang/String;I)Lorg/apache/http/params/HttpParams;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string p2, "http.socket.buffer-size"

    .line 68
    .line 69
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 70
    .line 71
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->getBufferSizeKilobytes()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    mul-int/lit16 v0, v0, 0x400

    .line 76
    .line 77
    invoke-interface {p1, p2, v0}, Lorg/apache/http/params/HttpParams;->setIntParameter(Ljava/lang/String;I)Lorg/apache/http/params/HttpParams;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    const-string p2, "http.connection.stalecheck"

    .line 82
    .line 83
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 84
    .line 85
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->isStaleConnectionCheck()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    invoke-interface {p1, p2, v0}, Lorg/apache/http/params/HttpParams;->setBooleanParameter(Ljava/lang/String;Z)Lorg/apache/http/params/HttpParams;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string p2, "http.tcp.nodelay"

    .line 94
    .line 95
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;

    .line 96
    .line 97
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamServerConfigurationImpl;->isTcpNoDelay()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-interface {p1, p2, v0}, Lorg/apache/http/params/HttpParams;->setBooleanParameter(Ljava/lang/String;Z)Lorg/apache/http/params/HttpParams;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    .line 104
    monitor-exit p0

    .line 105
    return-void

    .line 106
    :catchall_0
    move-exception p1

    .line 107
    goto :goto_0

    .line 108
    :catch_0
    move-exception p1

    .line 109
    :try_start_1
    new-instance p2, Lorg/teleal/cling/transport/spi/InitializationException;

    .line 110
    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v1, "Could not initialize "

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    const-string v1, ": "

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v0

    .line 148
    invoke-direct {p2, v0, p1}, Lorg/teleal/cling/transport/spi/InitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 149
    .line 150
    .line 151
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 152
    :goto_0
    monitor-exit p0

    .line 153
    throw p1
.end method

.method public run()V
    .locals 5

    .line 1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Entering blocking receiving loop, listening for HTTP stream requests on: "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/net/ServerSocket;->getLocalSocketAddress()Ljava/net/SocketAddress;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    iget-boolean v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->stopped:Z

    .line 30
    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    :try_start_0
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    new-instance v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl$1;

    .line 40
    .line 41
    invoke-direct {v1, p0}, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl$1;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;)V

    .line 42
    .line 43
    .line 44
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 45
    .line 46
    new-instance v3, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v4, "Incoming connection from: "

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/net/Socket;->getInetAddress()Ljava/net/InetAddress;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 71
    .line 72
    invoke-virtual {v1, v0, v2}, Lorg/apache/http/impl/DefaultHttpServerConnection;->bind(Ljava/net/Socket;Lorg/apache/http/params/HttpParams;)V

    .line 73
    .line 74
    .line 75
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;

    .line 76
    .line 77
    iget-object v2, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->router:Lorg/teleal/cling/transport/Router;

    .line 78
    .line 79
    invoke-interface {v2}, Lorg/teleal/cling/transport/Router;->getProtocolFactory()Lorg/teleal/cling/protocol/ProtocolFactory;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    iget-object v3, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 84
    .line 85
    invoke-direct {v0, v2, v1, v3}, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;-><init>(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/apache/http/HttpServerConnection;Lorg/apache/http/params/HttpParams;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->router:Lorg/teleal/cling/transport/Router;

    .line 89
    .line 90
    invoke-interface {v1, v0}, Lorg/teleal/cling/transport/Router;->received(Lorg/teleal/cling/transport/spi/UpnpStream;)V
    :try_end_0
    .catch Ljava/io/InterruptedIOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :catch_0
    move-exception v0

    .line 95
    goto :goto_1

    .line 96
    :catch_1
    move-exception v0

    .line 97
    goto :goto_2

    .line 98
    :catch_2
    move-exception v0

    .line 99
    goto :goto_3

    .line 100
    :goto_1
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 101
    .line 102
    new-instance v2, Ljava/lang/StringBuilder;

    .line 103
    .line 104
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 105
    .line 106
    .line 107
    const-string v3, "Exception initializing receiving loop: "

    .line 108
    .line 109
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v1, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :goto_2
    iget-boolean v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->stopped:Z

    .line 128
    .line 129
    if-nez v1, :cond_0

    .line 130
    .line 131
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 132
    .line 133
    new-instance v2, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 136
    .line 137
    .line 138
    const-string v3, "Exception using server socket: "

    .line 139
    .line 140
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-virtual {v1, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    goto :goto_4

    .line 158
    :goto_3
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 159
    .line 160
    new-instance v2, Ljava/lang/StringBuilder;

    .line 161
    .line 162
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 163
    .line 164
    .line 165
    const-string v3, "I/O has been interrupted, stopping receiving loop, bytes transfered: "

    .line 166
    .line 167
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    iget v0, v0, Ljava/io/InterruptedIOException;->bytesTransferred:I

    .line 171
    .line 172
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v1, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    :cond_0
    :goto_4
    :try_start_1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 183
    .line 184
    const-string v1, "Receiving loop stopped"

    .line 185
    .line 186
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 190
    .line 191
    invoke-virtual {v1}, Ljava/net/ServerSocket;->isClosed()Z

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    if-nez v1, :cond_1

    .line 196
    .line 197
    const-string v1, "Closing streaming server socket"

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 203
    .line 204
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    .line 205
    .line 206
    .line 207
    goto :goto_5

    .line 208
    :catch_3
    move-exception v0

    .line 209
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 210
    .line 211
    new-instance v2, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 214
    .line 215
    .line 216
    const-string v3, "Exception closing streaming server socket: "

    .line 217
    .line 218
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    .line 220
    .line 221
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v1, v0}, Ljava/util/logging/Logger;->info(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    :cond_1
    :goto_5
    return-void
.end method

.method public declared-synchronized stop()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->stopped:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    :try_start_1
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->serverSocket:Ljava/net/ServerSocket;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_1

    .line 13
    :catch_0
    move-exception v0

    .line 14
    :try_start_2
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamServerImpl;->log:Ljava/util/logging/Logger;

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    const-string v3, "Exception closing streaming server socket: "

    .line 22
    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v1, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    .line 35
    .line 36
    :goto_0
    monitor-exit p0

    .line 37
    return-void

    .line 38
    :goto_1
    monitor-exit p0

    .line 39
    throw v0
.end method

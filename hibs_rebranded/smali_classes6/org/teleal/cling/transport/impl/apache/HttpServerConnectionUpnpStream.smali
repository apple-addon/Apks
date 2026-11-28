.class public Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;
.super Lorg/teleal/cling/transport/spi/UpnpStream;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream$UpnpHttpService;
    }
.end annotation


# static fields
.field private static final log:Ljava/util/logging/Logger;


# instance fields
.field protected final connection:Lorg/apache/http/HttpServerConnection;

.field protected final httpProcessor:Lorg/apache/http/protocol/BasicHttpProcessor;

.field protected final httpService:Lorg/apache/http/protocol/HttpService;

.field protected final params:Lorg/apache/http/params/HttpParams;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/transport/spi/UpnpStream;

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
    sput-object v0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/protocol/ProtocolFactory;Lorg/apache/http/HttpServerConnection;Lorg/apache/http/params/HttpParams;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lorg/teleal/cling/transport/spi/UpnpStream;-><init>(Lorg/teleal/cling/protocol/ProtocolFactory;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lorg/apache/http/protocol/BasicHttpProcessor;

    .line 5
    .line 6
    invoke-direct {p1}, Lorg/apache/http/protocol/BasicHttpProcessor;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->httpProcessor:Lorg/apache/http/protocol/BasicHttpProcessor;

    .line 10
    .line 11
    iput-object p2, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 12
    .line 13
    iput-object p3, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->params:Lorg/apache/http/params/HttpParams;

    .line 14
    .line 15
    new-instance p2, Lorg/apache/http/protocol/ResponseDate;

    .line 16
    .line 17
    invoke-direct {p2}, Lorg/apache/http/protocol/ResponseDate;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Lorg/apache/http/protocol/BasicHttpProcessor;->addInterceptor(Lorg/apache/http/HttpResponseInterceptor;)V

    .line 21
    .line 22
    .line 23
    new-instance p2, Lorg/apache/http/protocol/ResponseContent;

    .line 24
    .line 25
    invoke-direct {p2}, Lorg/apache/http/protocol/ResponseContent;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Lorg/apache/http/protocol/BasicHttpProcessor;->addInterceptor(Lorg/apache/http/HttpResponseInterceptor;)V

    .line 29
    .line 30
    .line 31
    new-instance p2, Lorg/apache/http/protocol/ResponseConnControl;

    .line 32
    .line 33
    invoke-direct {p2}, Lorg/apache/http/protocol/ResponseConnControl;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Lorg/apache/http/protocol/BasicHttpProcessor;->addInterceptor(Lorg/apache/http/HttpResponseInterceptor;)V

    .line 37
    .line 38
    .line 39
    new-instance p2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream$UpnpHttpService;

    .line 40
    .line 41
    new-instance v0, Lorg/apache/http/impl/DefaultConnectionReuseStrategy;

    .line 42
    .line 43
    invoke-direct {v0}, Lorg/apache/http/impl/DefaultConnectionReuseStrategy;-><init>()V

    .line 44
    .line 45
    .line 46
    new-instance v1, Lorg/apache/http/impl/DefaultHttpResponseFactory;

    .line 47
    .line 48
    invoke-direct {v1}, Lorg/apache/http/impl/DefaultHttpResponseFactory;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-direct {p2, p0, p1, v0, v1}, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream$UpnpHttpService;-><init>(Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;Lorg/apache/http/protocol/HttpProcessor;Lorg/apache/http/ConnectionReuseStrategy;Lorg/apache/http/HttpResponseFactory;)V

    .line 52
    .line 53
    .line 54
    iput-object p2, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->httpService:Lorg/apache/http/protocol/HttpService;

    .line 55
    .line 56
    invoke-virtual {p2, p3}, Lorg/apache/http/protocol/HttpService;->setParams(Lorg/apache/http/params/HttpParams;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public static synthetic access$000()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic access$100(Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/teleal/cling/transport/spi/UpnpStream;->responseException(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;Lorg/teleal/cling/model/message/StreamResponseMessage;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lorg/teleal/cling/transport/spi/UpnpStream;->responseSent(Lorg/teleal/cling/model/message/StreamResponseMessage;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getConnection()Lorg/apache/http/HttpServerConnection;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 2
    .line 3
    return-object v0
.end method

.method public run()V
    .locals 5

    .line 1
    const-string v0, "Error closing connection: "

    .line 2
    .line 3
    :goto_0
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 10
    .line 11
    invoke-interface {v1}, Lorg/apache/http/HttpConnection;->isOpen()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 18
    .line 19
    const-string v2, "Handling request on open connection..."

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lorg/apache/http/protocol/BasicHttpContext;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v1, v2}, Lorg/apache/http/protocol/BasicHttpContext;-><init>(Lorg/apache/http/protocol/HttpContext;)V

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->httpService:Lorg/apache/http/protocol/HttpService;

    .line 31
    .line 32
    iget-object v3, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 33
    .line 34
    invoke-virtual {v2, v3, v1}, Lorg/apache/http/protocol/HttpService;->handleRequest(Lorg/apache/http/HttpServerConnection;Lorg/apache/http/protocol/HttpContext;)V
    :try_end_0
    .catch Lorg/apache/http/ConnectionClosedException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/apache/http/HttpException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    goto/16 :goto_7

    .line 40
    .line 41
    :catch_0
    move-exception v1

    .line 42
    goto :goto_2

    .line 43
    :catch_1
    move-exception v1

    .line 44
    goto :goto_3

    .line 45
    :catch_2
    move-exception v1

    .line 46
    goto :goto_4

    .line 47
    :catch_3
    move-exception v1

    .line 48
    goto/16 :goto_5

    .line 49
    .line 50
    :cond_0
    :try_start_1
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 51
    .line 52
    invoke-interface {v1}, Lorg/apache/http/HttpConnection;->shutdown()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4

    .line 53
    .line 54
    .line 55
    goto/16 :goto_6

    .line 56
    .line 57
    :catch_4
    move-exception v1

    .line 58
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 59
    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    :goto_1
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v2, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_6

    .line 83
    .line 84
    :goto_2
    :try_start_2
    new-instance v2, Lorg/teleal/cling/transport/spi/UnsupportedDataException;

    .line 85
    .line 86
    new-instance v3, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v4, "Request malformed: "

    .line 92
    .line 93
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-direct {v2, v3, v1}, Lorg/teleal/cling/transport/spi/UnsupportedDataException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    throw v2

    .line 111
    :goto_3
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 112
    .line 113
    new-instance v3, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v4, "I/O exception during HTTP request processing: "

    .line 119
    .line 120
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/spi/UpnpStream;->responseException(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 138
    .line 139
    .line 140
    :try_start_3
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 141
    .line 142
    invoke-interface {v1}, Lorg/apache/http/HttpConnection;->shutdown()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_5

    .line 143
    .line 144
    .line 145
    goto :goto_6

    .line 146
    :catch_5
    move-exception v1

    .line 147
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 148
    .line 149
    new-instance v3, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :goto_4
    :try_start_4
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 156
    .line 157
    new-instance v3, Ljava/lang/StringBuilder;

    .line 158
    .line 159
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 160
    .line 161
    .line 162
    const-string v4, "Server-side closed socket (this is \'normal\' behavior of Apache HTTP Core!): "

    .line 163
    .line 164
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v2, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 179
    .line 180
    .line 181
    :try_start_5
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 182
    .line 183
    invoke-interface {v1}, Lorg/apache/http/HttpConnection;->shutdown()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_6

    .line 184
    .line 185
    .line 186
    goto :goto_6

    .line 187
    :catch_6
    move-exception v1

    .line 188
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 189
    .line 190
    new-instance v3, Ljava/lang/StringBuilder;

    .line 191
    .line 192
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 193
    .line 194
    .line 195
    goto/16 :goto_1

    .line 196
    .line 197
    :goto_5
    :try_start_6
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 198
    .line 199
    const-string v3, "Client closed connection"

    .line 200
    .line 201
    invoke-virtual {v2, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, v1}, Lorg/teleal/cling/transport/spi/UpnpStream;->responseException(Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 205
    .line 206
    .line 207
    :try_start_7
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 208
    .line 209
    invoke-interface {v1}, Lorg/apache/http/HttpConnection;->shutdown()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_7

    .line 210
    .line 211
    .line 212
    goto :goto_6

    .line 213
    :catch_7
    move-exception v1

    .line 214
    sget-object v2, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 215
    .line 216
    new-instance v3, Ljava/lang/StringBuilder;

    .line 217
    .line 218
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_1

    .line 222
    .line 223
    :goto_6
    return-void

    .line 224
    :goto_7
    :try_start_8
    iget-object v2, p0, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->connection:Lorg/apache/http/HttpServerConnection;

    .line 225
    .line 226
    invoke-interface {v2}, Lorg/apache/http/HttpConnection;->shutdown()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_8

    .line 227
    .line 228
    .line 229
    goto :goto_8

    .line 230
    :catch_8
    move-exception v2

    .line 231
    sget-object v3, Lorg/teleal/cling/transport/impl/apache/HttpServerConnectionUpnpStream;->log:Ljava/util/logging/Logger;

    .line 232
    .line 233
    new-instance v4, Ljava/lang/StringBuilder;

    .line 234
    .line 235
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v0

    .line 245
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v3, v0}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    :goto_8
    throw v1
.end method

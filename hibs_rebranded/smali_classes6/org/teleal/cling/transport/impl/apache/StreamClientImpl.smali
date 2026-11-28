.class public Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/teleal/cling/transport/spi/StreamClient;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lorg/teleal/cling/transport/spi/StreamClient<",
        "Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;",
        ">;"
    }
.end annotation


# static fields
.field private static final log:Ljava/util/logging/Logger;


# instance fields
.field protected final clientConnectionManager:Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;

.field protected final configuration:Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

.field protected final globalParams:Lorg/apache/http/params/HttpParams;

.field protected final httpClient:Lorg/apache/http/impl/client/DefaultHttpClient;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/transport/spi/StreamClient;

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
    sput-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/teleal/cling/transport/spi/InitializationException;
        }
    .end annotation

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
    iput-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 10
    .line 11
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 12
    .line 13
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getMaxTotalConnections()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {v0, p1}, Lorg/apache/http/conn/params/ConnManagerParams;->setMaxTotalConnections(Lorg/apache/http/params/HttpParams;I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getConnectionTimeoutSeconds()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    mul-int/lit16 p1, p1, 0x3e8

    .line 33
    .line 34
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpConnectionParams;->setConnectionTimeout(Lorg/apache/http/params/HttpParams;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getDataReadTimeoutSeconds()I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    mul-int/lit16 p1, p1, 0x3e8

    .line 46
    .line 47
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpConnectionParams;->setSoTimeout(Lorg/apache/http/params/HttpParams;I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getContentCharset()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpProtocolParams;->setContentCharset(Lorg/apache/http/params/HttpParams;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getSocketBufferSize()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    const/4 v1, -0x1

    .line 70
    if-eq p1, v1, :cond_0

    .line 71
    .line 72
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getSocketBufferSize()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpConnectionParams;->setSocketBufferSize(Lorg/apache/http/params/HttpParams;I)V

    .line 81
    .line 82
    .line 83
    :cond_0
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getStaleCheckingEnabled()Z

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpConnectionParams;->setStaleCheckingEnabled(Lorg/apache/http/params/HttpParams;Z)V

    .line 92
    .line 93
    .line 94
    new-instance p1, Lorg/apache/http/conn/scheme/SchemeRegistry;

    .line 95
    .line 96
    invoke-direct {p1}, Lorg/apache/http/conn/scheme/SchemeRegistry;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v2, Lorg/apache/http/conn/scheme/Scheme;

    .line 100
    .line 101
    invoke-static {}, Lorg/apache/http/conn/scheme/PlainSocketFactory;->getSocketFactory()Lorg/apache/http/conn/scheme/PlainSocketFactory;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    const/16 v4, 0x50

    .line 106
    .line 107
    const-string v5, "http"

    .line 108
    .line 109
    invoke-direct {v2, v5, v3, v4}, Lorg/apache/http/conn/scheme/Scheme;-><init>(Ljava/lang/String;Lorg/apache/http/conn/scheme/SocketFactory;I)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p1, v2}, Lorg/apache/http/conn/scheme/SchemeRegistry;->register(Lorg/apache/http/conn/scheme/Scheme;)Lorg/apache/http/conn/scheme/Scheme;

    .line 113
    .line 114
    .line 115
    new-instance v2, Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;

    .line 116
    .line 117
    invoke-direct {v2, v0, p1}, Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;-><init>(Lorg/apache/http/params/HttpParams;Lorg/apache/http/conn/scheme/SchemeRegistry;)V

    .line 118
    .line 119
    .line 120
    iput-object v2, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->clientConnectionManager:Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;

    .line 121
    .line 122
    new-instance p1, Lorg/apache/http/impl/client/DefaultHttpClient;

    .line 123
    .line 124
    invoke-direct {p1, v2, v0}, Lorg/apache/http/impl/client/DefaultHttpClient;-><init>(Lorg/apache/http/conn/ClientConnectionManager;Lorg/apache/http/params/HttpParams;)V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->httpClient:Lorg/apache/http/impl/client/DefaultHttpClient;

    .line 128
    .line 129
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getRequestRetryCount()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eq v0, v1, :cond_1

    .line 138
    .line 139
    new-instance v0, Lorg/apache/http/impl/client/DefaultHttpRequestRetryHandler;

    .line 140
    .line 141
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getRequestRetryCount()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    const/4 v2, 0x0

    .line 150
    invoke-direct {v0, v1, v2}, Lorg/apache/http/impl/client/DefaultHttpRequestRetryHandler;-><init>(IZ)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v0}, Lorg/apache/http/impl/client/DefaultHttpClient;->setHttpRequestRetryHandler(Lorg/apache/http/client/HttpRequestRetryHandler;)V

    .line 154
    .line 155
    .line 156
    :cond_1
    return-void
.end method

.method public static synthetic access$000()Ljava/util/logging/Logger;
    .locals 1

    .line 1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public createHttpRequest(Lorg/teleal/cling/model/message/UpnpMessage;Lorg/teleal/cling/model/message/UpnpRequest;)Lorg/apache/http/client/methods/HttpUriRequest;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/apache/http/MethodNotSupportedException;
        }
    .end annotation

    .line 1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$5;->$SwitchMap$org$teleal$cling$model$message$UpnpRequest$Method:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getMethod()Lorg/teleal/cling/model/message/UpnpRequest$Method;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_4

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_3

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    if-eq v0, v1, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    if-eq v0, v1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x5

    .line 26
    if-ne v0, v1, :cond_0

    .line 27
    .line 28
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$3;

    .line 29
    .line 30
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getURI()Ljava/net/URI;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-direct {v0, p0, p2}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$3;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;Ljava/net/URI;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->createHttpRequestEntity(Lorg/teleal/cling/model/message/UpnpMessage;)Lorg/apache/http/HttpEntity;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-interface {v0, p1}, Lorg/apache/http/HttpEntityEnclosingRequest;->setEntity(Lorg/apache/http/HttpEntity;)V

    .line 42
    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_0
    new-instance p1, Lorg/apache/http/MethodNotSupportedException;

    .line 46
    .line 47
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getHttpMethodName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-direct {p1, p2}, Lorg/apache/http/MethodNotSupportedException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_1
    new-instance v0, Lorg/apache/http/client/methods/HttpPost;

    .line 56
    .line 57
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getURI()Ljava/net/URI;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-direct {v0, p2}, Lorg/apache/http/client/methods/HttpPost;-><init>(Ljava/net/URI;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->createHttpRequestEntity(Lorg/teleal/cling/model/message/UpnpMessage;)Lorg/apache/http/HttpEntity;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-interface {v0, p1}, Lorg/apache/http/HttpEntityEnclosingRequest;->setEntity(Lorg/apache/http/HttpEntity;)V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_2
    new-instance p1, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$2;

    .line 73
    .line 74
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getURI()Ljava/net/URI;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-direct {p1, p0, p2}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$2;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;Ljava/net/URI;)V

    .line 79
    .line 80
    .line 81
    return-object p1

    .line 82
    :cond_3
    new-instance p1, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$1;

    .line 83
    .line 84
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getURI()Ljava/net/URI;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-direct {p1, p0, p2}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$1;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;Ljava/net/URI;)V

    .line 89
    .line 90
    .line 91
    return-object p1

    .line 92
    :cond_4
    new-instance p1, Lorg/apache/http/client/methods/HttpGet;

    .line 93
    .line 94
    invoke-virtual {p2}, Lorg/teleal/cling/model/message/UpnpRequest;->getURI()Ljava/net/URI;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Lorg/apache/http/client/methods/HttpGet;-><init>(Ljava/net/URI;)V

    .line 99
    .line 100
    .line 101
    return-object p1
.end method

.method public createHttpRequestEntity(Lorg/teleal/cling/model/message/UpnpMessage;)Lorg/apache/http/HttpEntity;
    .locals 2

    .line 1
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getBodyType()Lorg/teleal/cling/model/message/UpnpMessage$BodyType;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lorg/teleal/cling/model/message/UpnpMessage$BodyType;->BYTES:Lorg/teleal/cling/model/message/UpnpMessage$BodyType;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 14
    .line 15
    const-string v1, "Preparing HTTP request entity as byte[]"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lorg/apache/http/entity/ByteArrayEntity;

    .line 21
    .line 22
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getBodyBytes()[B

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Lorg/apache/http/entity/ByteArrayEntity;-><init>([B)V

    .line 27
    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_0
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 31
    .line 32
    const-string v1, "Preparing HTTP request entity as string"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :try_start_0
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getContentTypeCharset()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v1, Lorg/apache/http/entity/StringEntity;

    .line 42
    .line 43
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getBodyString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const-string v0, "UTF-8"

    .line 51
    .line 52
    :goto_0
    invoke-direct {v1, p1, v0}, Lorg/apache/http/entity/StringEntity;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    .line 54
    .line 55
    return-object v1

    .line 56
    :catch_0
    move-exception p1

    .line 57
    new-instance v0, Ljava/lang/RuntimeException;

    .line 58
    .line 59
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    throw v0
.end method

.method public createResponseHandler()Lorg/apache/http/client/ResponseHandler;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lorg/apache/http/client/ResponseHandler<",
            "Lorg/teleal/cling/model/message/StreamResponseMessage;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl$4;-><init>(Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;
    .locals 1

    .line 2
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->configuration:Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    return-object v0
.end method

.method public bridge synthetic getConfiguration()Lorg/teleal/cling/transport/spi/StreamClientConfiguration;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    move-result-object v0

    return-object v0
.end method

.method public getRequestParams(Lorg/teleal/cling/model/message/StreamRequestMessage;)Lorg/apache/http/params/HttpParams;
    .locals 3

    .line 1
    new-instance v0, Lorg/apache/http/params/BasicHttpParams;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/apache/http/params/BasicHttpParams;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getOperation()Lorg/teleal/cling/model/message/UpnpOperation;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Lorg/teleal/cling/model/message/UpnpRequest;

    .line 11
    .line 12
    invoke-virtual {v1}, Lorg/teleal/cling/model/message/UpnpOperation;->getHttpMinorVersion()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    sget-object v1, Lorg/apache/http/HttpVersion;->HTTP_1_0:Lorg/apache/http/HttpVersion;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    sget-object v1, Lorg/apache/http/HttpVersion;->HTTP_1_1:Lorg/apache/http/HttpVersion;

    .line 22
    .line 23
    :goto_0
    const-string v2, "http.protocol.version"

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Lorg/apache/http/params/HttpParams;->setParameter(Ljava/lang/String;Ljava/lang/Object;)Lorg/apache/http/params/HttpParams;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getConfiguration()Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getUdaMajorVersion()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getUdaMinorVersion()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    invoke-virtual {v1, v2, p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientConfigurationImpl;->getUserAgentValue(II)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-static {v0, p1}, Lorg/apache/http/params/HttpProtocolParams;->setUserAgent(Lorg/apache/http/params/HttpParams;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, Lorg/apache/http/params/DefaultedHttpParams;

    .line 48
    .line 49
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->globalParams:Lorg/apache/http/params/HttpParams;

    .line 50
    .line 51
    invoke-direct {p1, v0, v1}, Lorg/apache/http/params/DefaultedHttpParams;-><init>(Lorg/apache/http/params/HttpParams;Lorg/apache/http/params/HttpParams;)V

    .line 52
    .line 53
    .line 54
    return-object p1
.end method

.method public sendRequest(Lorg/teleal/cling/model/message/StreamRequestMessage;)Lorg/teleal/cling/model/message/StreamResponseMessage;
    .locals 5

    .line 1
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getOperation()Lorg/teleal/cling/model/message/UpnpOperation;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lorg/teleal/cling/model/message/UpnpRequest;

    .line 6
    .line 7
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v3, "Preparing HTTP request message with method \'"

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Lorg/teleal/cling/model/message/UpnpRequest;->getHttpMethodName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v3, "\': "

    .line 27
    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v1, v2}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const/4 v2, 0x0

    .line 42
    :try_start_0
    invoke-virtual {p0, p1, v0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->createHttpRequest(Lorg/teleal/cling/model/message/UpnpMessage;Lorg/teleal/cling/model/message/UpnpRequest;)Lorg/apache/http/client/methods/HttpUriRequest;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p0, p1}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->getRequestParams(Lorg/teleal/cling/model/message/StreamRequestMessage;)Lorg/apache/http/params/HttpParams;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-interface {v0, v3}, Lorg/apache/http/HttpMessage;->setParams(Lorg/apache/http/params/HttpParams;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Lorg/teleal/cling/model/message/UpnpMessage;->getHeaders()Lorg/teleal/cling/model/message/UpnpHeaders;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-static {v0, v3}, Lorg/teleal/cling/transport/impl/apache/HeaderUtil;->add(Lorg/apache/http/HttpMessage;Lorg/teleal/common/http/Headers;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v4, "Sending HTTP request: "

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-interface {v0}, Lorg/apache/http/client/methods/HttpUriRequest;->getURI()Ljava/net/URI;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-virtual {v1, v3}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->httpClient:Lorg/apache/http/impl/client/DefaultHttpClient;

    .line 85
    .line 86
    invoke-virtual {p0}, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->createResponseHandler()Lorg/apache/http/client/ResponseHandler;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v1, v0, v3}, Lorg/apache/http/impl/client/DefaultHttpClient;->execute(Lorg/apache/http/client/methods/HttpUriRequest;Lorg/apache/http/client/ResponseHandler;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    check-cast v0, Lorg/teleal/cling/model/message/StreamResponseMessage;
    :try_end_0
    .catch Lorg/apache/http/MethodNotSupportedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lorg/apache/http/client/ClientProtocolException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 95
    .line 96
    return-object v0

    .line 97
    :catch_0
    move-exception p1

    .line 98
    goto :goto_0

    .line 99
    :catch_1
    move-exception v0

    .line 100
    goto :goto_1

    .line 101
    :catch_2
    move-exception p1

    .line 102
    goto :goto_2

    .line 103
    :goto_0
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 104
    .line 105
    new-instance v1, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    .line 109
    .line 110
    const-string v3, "Client connection was aborted: "

    .line 111
    .line 112
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-virtual {v0, p1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    return-object v2

    .line 130
    :goto_1
    sget-object v1, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 131
    .line 132
    new-instance v3, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v4, "HTTP protocol exception executing request: "

    .line 138
    .line 139
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {v1, p1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    new-instance p1, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 155
    .line 156
    .line 157
    const-string v3, "Cause: "

    .line 158
    .line 159
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    invoke-static {v0}, Lorg/teleal/common/util/Exceptions;->unwrap(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    invoke-virtual {v1, p1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    return-object v2

    .line 177
    :goto_2
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 178
    .line 179
    new-instance v1, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 182
    .line 183
    .line 184
    const-string v3, "Request aborted: "

    .line 185
    .line 186
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {v0, p1}, Ljava/util/logging/Logger;->warning(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    return-object v2
.end method

.method public stop()V
    .locals 2

    .line 1
    sget-object v0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-string v1, "Shutting down HTTP client connection manager/pool"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lorg/teleal/cling/transport/impl/apache/StreamClientImpl;->clientConnectionManager:Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;

    .line 9
    .line 10
    invoke-virtual {v0}, Lorg/apache/http/impl/conn/tsccm/ThreadSafeClientConnManager;->shutdown()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

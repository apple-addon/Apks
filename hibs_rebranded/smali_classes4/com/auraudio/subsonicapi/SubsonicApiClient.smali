.class public Lcom/auraudio/subsonicapi/SubsonicApiClient;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;
    }
.end annotation


# static fields
.field private static final READ_TIMEOUT:J = 0xea60L

.field private static baseUrl:Ljava/lang/String; = ""

.field public static final jacksonMapper:LG3/u;


# instance fields
.field private baseOkClient:Lokhttp3/OkHttpClient;

.field private config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

.field private okHttpClient:Lokhttp3/OkHttpClient;

.field private okLogger:Lokhttp3/logging/HttpLoggingInterceptor$Logger;

.field private onProtocolChangeListener:Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;

.field private proxyPasswordInterceptor:Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;

.field private retrofit:Lretrofit2/Retrofit;

.field private versionInterceptor:Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;

.field private wrappedApi:Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LG3/u;

    .line 2
    .line 3
    invoke-direct {v0}, LG3/u;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LG3/h;->u:LG3/h;

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {v0, v1, v2}, LG3/u;->e0(LG3/h;Z)LG3/u;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, LG3/h;->g:LG3/h;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v0, v1, v3}, LG3/u;->e0(LG3/h;Z)LG3/u;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, LG3/h;->s:LG3/h;

    .line 21
    .line 22
    invoke-virtual {v0, v1, v2}, LG3/u;->e0(LG3/h;Z)LG3/u;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, LU3/d;

    .line 27
    .line 28
    invoke-direct {v1}, LU3/d;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, LG3/u;->A2(LG3/t;)LG3/u;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->jacksonMapper:LG3/u;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>(Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lokhttp3/logging/HttpLoggingInterceptor$Logger;->DEFAULT:Lokhttp3/logging/HttpLoggingInterceptor$Logger;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->okLogger:Lokhttp3/logging/HttpLoggingInterceptor$Logger;

    .line 7
    .line 8
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 9
    .line 10
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->baseOkClient:Lokhttp3/OkHttpClient;

    .line 18
    .line 19
    iput-object p1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->init()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->lambda$getHostnameVerifier$2(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result p0

    return p0
.end method

.method public static synthetic b(Lcom/auraudio/subsonicapi/SubsonicApiClient;Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->lambda$init$0(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/subsonicapi/SubsonicApiClient;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->lambda$init$1(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    return-void
.end method

.method private static getHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/a;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private static getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 4

    .line 1
    :try_start_0
    const-string v0, "SSL"

    .line 2
    .line 3
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getTrustManager()[Ljavax/net/ssl/TrustManager;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/security/SecureRandom;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-virtual {v0, v3, v1, v2}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 21
    .line 22
    .line 23
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    return-object v0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    new-instance v1, Ljava/lang/RuntimeException;

    .line 27
    .line 28
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    throw v1
.end method

.method private static getTrustManager()[Ljavax/net/ssl/TrustManager;
    .locals 3

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicApiClient$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient$1;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    new-array v1, v1, [Ljavax/net/ssl/TrustManager;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    aput-object v0, v1, v2

    .line 11
    .line 12
    return-object v1
.end method

.method private static getX509TrustManager()Ljavax/net/ssl/X509TrustManager;
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/subsonicapi/SubsonicApiClient$2;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/auraudio/subsonicapi/SubsonicApiClient$2;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method private init()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->baseUrl:Ljava/lang/String;

    .line 4
    .line 5
    sput-object v0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->baseUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->baseOkClient:Lokhttp3/OkHttpClient;

    .line 8
    .line 9
    invoke-virtual {v0}, Lokhttp3/OkHttpClient;->newBuilder()Lokhttp3/OkHttpClient$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 14
    .line 15
    iget-boolean v1, v1, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->allowSelfSignedCertificate:Z

    .line 16
    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {}, Lcom/auraudio/subsonicapi/SubsonicApiClient;->getHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 36
    .line 37
    .line 38
    :cond_0
    const-wide/32 v1, 0xea60

    .line 39
    .line 40
    .line 41
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2, v3}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lcom/auraudio/subsonicapi/b;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/auraudio/subsonicapi/b;-><init>(Lcom/auraudio/subsonicapi/SubsonicApiClient;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;

    .line 57
    .line 58
    iget-object v2, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 59
    .line 60
    iget-object v2, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 61
    .line 62
    invoke-direct {v1, v2}, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;-><init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->versionInterceptor:Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance v1, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 74
    .line 75
    iget-object v3, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 76
    .line 77
    new-instance v4, Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;

    .line 78
    .line 79
    iget-object v2, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 80
    .line 81
    invoke-direct {v4, v2}, Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    new-instance v2, Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;

    .line 85
    .line 86
    iget-object v5, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 87
    .line 88
    iget-object v5, v5, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->password:Ljava/lang/String;

    .line 89
    .line 90
    invoke-direct {v2, v5}, Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object v5, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 94
    .line 95
    iget-boolean v5, v5, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->forcePlainTextPassword:Z

    .line 96
    .line 97
    invoke-direct {v1, v3, v4, v2, v5}, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;-><init>(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Lcom/auraudio/subsonicapi/interceptor/PasswordHexInterceptor;Lcom/auraudio/subsonicapi/interceptor/PasswordMd5Interceptor;Z)V

    .line 98
    .line 99
    .line 100
    iput-object v1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->proxyPasswordInterceptor:Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;

    .line 101
    .line 102
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    new-instance v1, Lcom/auraudio/subsonicapi/interceptor/RangeHeaderInterceptor;

    .line 107
    .line 108
    invoke-direct {v1}, Lcom/auraudio/subsonicapi/interceptor/RangeHeaderInterceptor;-><init>()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iput-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->okHttpClient:Lokhttp3/OkHttpClient;

    .line 120
    .line 121
    new-instance v0, Lretrofit2/Retrofit$Builder;

    .line 122
    .line 123
    invoke-direct {v0}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 124
    .line 125
    .line 126
    sget-object v1, Lcom/auraudio/subsonicapi/SubsonicApiClient;->baseUrl:Ljava/lang/String;

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iget-object v1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->okHttpClient:Lokhttp3/OkHttpClient;

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    new-instance v1, Lcom/auraudio/subsonicapi/c;

    .line 139
    .line 140
    invoke-direct {v1, p0}, Lcom/auraudio/subsonicapi/c;-><init>(Lcom/auraudio/subsonicapi/SubsonicApiClient;)V

    .line 141
    .line 142
    .line 143
    sget-object v2, Lcom/auraudio/subsonicapi/SubsonicApiClient;->jacksonMapper:LG3/u;

    .line 144
    .line 145
    invoke-static {v1, v2}, Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;->create(Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory$INotifier;LG3/u;)Lcom/auraudio/subsonicapi/VersionAwareJacksonConverterFactory;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    iput-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->retrofit:Lretrofit2/Retrofit;

    .line 158
    .line 159
    new-instance v1, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;

    .line 160
    .line 161
    const-class v2, Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 162
    .line 163
    invoke-virtual {v0, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Lcom/auraudio/subsonicapi/ISubsonicApi;

    .line 168
    .line 169
    iget-object v2, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 170
    .line 171
    iget-object v3, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 172
    .line 173
    iget-boolean v2, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->isRealProtocolVersion:Z

    .line 174
    .line 175
    invoke-direct {v1, v0, v3, v2}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;-><init>(Lcom/auraudio/subsonicapi/ISubsonicApi;Lcom/auraudio/subsonicapi/SubsonicAPIVersions;Z)V

    .line 176
    .line 177
    .line 178
    iput-object v1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->wrappedApi:Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;

    .line 179
    .line 180
    return-void
.end method

.method private static synthetic lambda$getHostnameVerifier$2(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    const/4 p0, 0x1

    return p0
.end method

.method private synthetic lambda$init$0(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Lokhttp3/HttpUrl;->newBuilder()Lokhttp3/HttpUrl$Builder;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 14
    .line 15
    iget-object v2, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->username:Ljava/lang/String;

    .line 16
    .line 17
    const-string v3, "u"

    .line 18
    .line 19
    invoke-virtual {v1, v3, v2}, Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 24
    .line 25
    iget-object v2, v2, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->clientID:Ljava/lang/String;

    .line 26
    .line 27
    const-string v3, "c"

    .line 28
    .line 29
    invoke-virtual {v1, v3, v2}, Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "f"

    .line 34
    .line 35
    const-string v3, "json"

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Lokhttp3/HttpUrl$Builder;->addQueryParameter(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/HttpUrl$Builder;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lokhttp3/HttpUrl$Builder;->build()Lokhttp3/HttpUrl;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0}, Lokhttp3/Request;->newBuilder()Lokhttp3/Request$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v2, v1}, Lokhttp3/Request$Builder;->url(Lokhttp3/HttpUrl;)Lokhttp3/Request$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->username()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    if-nez v2, :cond_0

    .line 66
    .line 67
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->password()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-nez v2, :cond_0

    .line 80
    .line 81
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 82
    .line 83
    .line 84
    move-result-object v2

    .line 85
    invoke-virtual {v2}, Lokhttp3/HttpUrl;->username()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    invoke-virtual {v0}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {v0}, Lokhttp3/HttpUrl;->password()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {v2, v0}, Lokhttp3/Credentials;->basic(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    const-string v2, "Authorization"

    .line 102
    .line 103
    invoke-virtual {v1, v2, v0}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    .line 104
    .line 105
    .line 106
    :cond_0
    invoke-virtual {v1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-interface {p1, v0}, Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1
.end method

.method private synthetic lambda$init$1(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 4
    .line 5
    if-ne v1, p1, :cond_0

    .line 6
    .line 7
    iget-boolean v1, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->isRealProtocolVersion:Z

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    :cond_0
    iput-object p1, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 12
    .line 13
    :cond_1
    return-void
.end method


# virtual methods
.method public getApi()Lcom/auraudio/subsonicapi/ISubsonicApi;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->wrappedApi:Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOkhttpClient()Lokhttp3/OkHttpClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->okHttpClient:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    return-object v0
.end method

.method public setOnProtocolChangeListener(Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->onProtocolChangeListener:Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;

    .line 2
    .line 3
    return-void
.end method

.method public setProtocolVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->config:Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;

    .line 2
    .line 3
    iput-object p1, v0, Lcom/auraudio/subsonicapi/SubsonicClientConfiguration;->minimalProtocolVersion:Lcom/auraudio/subsonicapi/SubsonicAPIVersions;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->proxyPasswordInterceptor:Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/auraudio/subsonicapi/interceptor/ProxyPasswordInterceptor;->setApiVersions(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->wrappedApi:Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->setCurrentApiVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->wrappedApi:Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Lcom/auraudio/subsonicapi/ApiVersionCheckWrapper;->setRealProtocolVersion(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->versionInterceptor:Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auraudio/subsonicapi/interceptor/VersionInterceptor;->setProtocolVersion(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/subsonicapi/SubsonicApiClient;->onProtocolChangeListener:Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-interface {v0, p1}, Lcom/auraudio/subsonicapi/SubsonicApiClient$OnProtocolChangeListener;->onChange(Lcom/auraudio/subsonicapi/SubsonicAPIVersions;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    return-void
.end method

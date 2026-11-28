.class public Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance$TrustAllCerts;
    }
.end annotation


# static fields
.field private static sInstance:Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;


# instance fields
.field private mOkHttpClient_http:Lokhttp3/OkHttpClient;

.field private mOkHttpClient_https:Lokhttp3/OkHttpClient;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->initOkhttpClient_http()V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->initOkhttpClient_https()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private createSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    const-string v1, "TLS"

    .line 3
    .line 4
    invoke-static {v1}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x1

    .line 9
    new-array v2, v2, [Ljavax/net/ssl/TrustManager;

    .line 10
    .line 11
    new-instance v3, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance$TrustAllCerts;

    .line 12
    .line 13
    invoke-direct {v3, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance$TrustAllCerts;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;)V

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    aput-object v3, v2, v4

    .line 18
    .line 19
    new-instance v3, Ljava/security/SecureRandom;

    .line 20
    .line 21
    invoke-direct {v3}, Ljava/security/SecureRandom;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0, v2, v3}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 28
    .line 29
    .line 30
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    :catch_0
    return-object v0
.end method

.method public static declared-synchronized getInstance()Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;
    .locals 2

    .line 1
    const-class v0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->sInstance:Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 5
    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    new-instance v1, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 9
    .line 10
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->sInstance:Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    sget-object v1, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->sInstance:Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object v1

    .line 22
    :goto_1
    monitor-exit v0

    .line 23
    throw v1
.end method

.method private initOkhttpClient_http()V
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v2, 0x1e

    .line 9
    .line 10
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_http:Lokhttp3/OkHttpClient;

    .line 27
    .line 28
    return-void
.end method

.method private initOkhttpClient_https()V
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/OkHttpClient$Builder;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    const-wide/16 v2, 0x1e

    .line 9
    .line 10
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->createSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    new-instance v2, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance$1;

    .line 27
    .line 28
    invoke-direct {v2, p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance$1;-><init>(Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    new-instance v1, LH2/p;

    .line 36
    .line 37
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_https:Lokhttp3/OkHttpClient;

    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public client_http()Lokhttp3/OkHttpClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_http:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->initOkhttpClient_http()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_http:Lokhttp3/OkHttpClient;

    .line 9
    .line 10
    return-object v0
.end method

.method public client_https()Lokhttp3/OkHttpClient;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_https:Lokhttp3/OkHttpClient;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->initOkhttpClient_https()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/OKHttpClientInstance;->mOkHttpClient_https:Lokhttp3/OkHttpClient;

    .line 9
    .line 10
    return-object v0
.end method

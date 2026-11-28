.class public Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;,
        Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "AppOnlineDataGetHelper"

.field private static volatile helper:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

.field private static final object:Ljava/lang/Object;


# instance fields
.field private mAppdataServices:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;

.field private mDownloadList:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;",
            ">;"
        }
    .end annotation
.end field

.field private mOnlineData:Lja/B;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/B<",
            "Lcom/google/gson/JsonObject;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->object:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 10
    .line 11
    return-void
.end method

.method private getBaseUrl()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->otaServerUrl()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "/"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :cond_0
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->helper:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->helper:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->helper:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->helper:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;

    .line 27
    .line 28
    return-object v0
.end method

.method private getRetrofit()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 2
    .line 3
    invoke-direct {v0}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 9
    .line 10
    .line 11
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 12
    .line 13
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 21
    .line 22
    const-wide/16 v2, 0xf

    .line 23
    .line 24
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    new-instance v1, LH2/p;

    .line 57
    .line 58
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const/4 v1, 0x1

    .line 66
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 75
    .line 76
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-direct {p0}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getBaseUrl()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    return-object v0
.end method


# virtual methods
.method public addDownloadReq(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->object:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v1, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1
.end method

.method public getAppDataFromURL(Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mOnlineData:Lja/B;

    .line 2
    .line 3
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$1;-><init>(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lja/I;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public getDownLoadReq(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->object:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/FinalDownFiles;

    .line 19
    .line 20
    monitor-exit v0

    .line 21
    return-object p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    monitor-exit v0

    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1

    .line 27
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    throw p1
.end method

.method public initDownloadUtils(Landroid/content/Context;)Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->getRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-class v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mAppdataServices:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;

    .line 14
    .line 15
    return-object p0
.end method

.method public isContainsReq(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public removeDownloadReq(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->object:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mDownloadList:Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw p1
.end method

.method public setData(Ljava/lang/String;)Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mAppdataServices:Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;

    .line 2
    .line 3
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 4
    .line 5
    sget-object v3, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 6
    .line 7
    sget-object v4, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 8
    .line 9
    sget-object v5, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v6, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 12
    .line 13
    const-string v7, "4.3.11"

    .line 14
    .line 15
    const-string v8, "5587"

    .line 16
    .line 17
    move-object v1, p1

    .line 18
    invoke-interface/range {v0 .. v8}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppdataServices;->getOnlineData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper;->mOnlineData:Lja/B;

    .line 23
    .line 24
    return-object p0
.end method

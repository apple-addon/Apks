.class public Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;
    }
.end annotation


# static fields
.field static final DdataPath:Ljava/lang/String; = "app/advert/getAdvertInfo"

.field static final DdataPathV2:Ljava/lang/String; = "app/advert/getAdvertInfo/v2"

.field static final UdataPath:Ljava/lang/String; = "app/advert/updateAdvertRecord"

.field private static utils2:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;


# instance fields
.field private final PICTUREID:Ljava/lang/String;

.field private final channel:Ljava/lang/String;

.field private code:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field public listener:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;

.field private mac:Ljava/lang/String;

.field private page_times:Ljava/lang/String;

.field private resolution:Ljava/lang/String;

.field private tag:Ljava/lang/String;

.field private times:Ljava/lang/String;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "AdvertisementUtils2"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->tag:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "Android"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->channel:Ljava/lang/String;

    .line 11
    .line 12
    const-string v0, "picture_id"

    .line 13
    .line 14
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->PICTUREID:Ljava/lang/String;

    .line 15
    .line 16
    return-void
.end method

.method private UploadResBodyCall(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;",
            ")",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->code:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->resolution:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->times:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->page_times:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->mac:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->id:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v10, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 20
    .line 21
    sget-object v11, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 22
    .line 23
    sget-object v12, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 24
    .line 25
    sget-object v13, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v14

    .line 31
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionCode()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v15

    .line 35
    const-string v16, "international"

    .line 36
    .line 37
    const-string v17, "app"

    .line 38
    .line 39
    const-string v4, "Android"

    .line 40
    .line 41
    invoke-interface/range {v1 .. v17}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;->uploadAdvertisementMessage(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;)Lretrofit2/Retrofit;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->setRetrofit()Lretrofit2/Retrofit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->UploadResBodyCall(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getResponseBodyCall(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private getBaseUrl()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/DebugConfig;->getAdvertisementUrl()Ljava/lang/String;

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

.method public static getInstance()Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->utils2:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->utils2:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->utils2:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;

    .line 13
    .line 14
    return-object v0
.end method

.method private getResponseBodyCall(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;)Lretrofit2/Call;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;",
            ")",
            "Lretrofit2/Call<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v2, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->code:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->resolution:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v5, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->mac:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v6, v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->id:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v7, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v8, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v9, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v10, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 18
    .line 19
    sget-object v11, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v12

    .line 25
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->versionCode()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v13

    .line 29
    const-string v14, "international"

    .line 30
    .line 31
    const-string v15, "app"

    .line 32
    .line 33
    const-string v4, "Android"

    .line 34
    .line 35
    move-object/from16 v1, p1

    .line 36
    .line 37
    invoke-interface/range {v1 .. v15}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$AdvertisementMessageService;->downLoadAdvertisementMessageV2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    return-object v1
.end method

.method private setRetrofit()Lretrofit2/Retrofit;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->tag:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "setRetrofit base url:"

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getBaseUrl()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    new-instance v0, Lokhttp3/logging/HttpLoggingInterceptor;

    .line 28
    .line 29
    invoke-direct {v0}, Lokhttp3/logging/HttpLoggingInterceptor;-><init>()V

    .line 30
    .line 31
    .line 32
    sget-object v1, Lokhttp3/logging/HttpLoggingInterceptor$Level;->BODY:Lokhttp3/logging/HttpLoggingInterceptor$Level;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Lokhttp3/logging/HttpLoggingInterceptor;->setLevel(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;

    .line 35
    .line 36
    .line 37
    new-instance v1, Lokhttp3/OkHttpClient$Builder;

    .line 38
    .line 39
    invoke-direct {v1}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lokhttp3/OkHttpClient$Builder;->addInterceptor(Lokhttp3/Interceptor;)Lokhttp3/OkHttpClient$Builder;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 47
    .line 48
    const-wide/16 v2, 0xf

    .line 49
    .line 50
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {v0, v2, v3, v1}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getSSLSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getX509TrustManager()Ljavax/net/ssl/X509TrustManager;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v1, v2}, Lokhttp3/OkHttpClient$Builder;->sslSocketFactory(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/OkHttpClient$Builder;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    new-instance v1, LH2/p;

    .line 83
    .line 84
    invoke-direct {v1}, LH2/p;-><init>()V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->hostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/OkHttpClient$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    const/4 v1, 0x1

    .line 92
    invoke-virtual {v0, v1}, Lokhttp3/OkHttpClient$Builder;->retryOnConnectionFailure(Z)Lokhttp3/OkHttpClient$Builder;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    new-instance v1, Lretrofit2/Retrofit$Builder;

    .line 101
    .line 102
    invoke-direct {v1}, Lretrofit2/Retrofit$Builder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->getBaseUrl()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->baseUrl(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-static {}, Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;->create()Lretrofit2/adapter/rxjava2/RxJava2CallAdapterFactory;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addCallAdapterFactory(Lretrofit2/CallAdapter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v1}, Lretrofit2/converter/gson/GsonConverterFactory;->create(Lcom/google/gson/Gson;)Lretrofit2/converter/gson/GsonConverterFactory;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit$Builder;->addConverterFactory(Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit$Builder;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    return-object v0
.end method


# virtual methods
.method public getAdvertisementMessage()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$2;-><init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setDownloadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;)Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->code:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->resolution:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->id:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->mac:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->listener:Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils$InfoListener;

    .line 10
    .line 11
    return-object p0
.end method

.method public setUploadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->code:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->resolution:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->times:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->page_times:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->mac:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;->id:Ljava/lang/String;

    .line 12
    .line 13
    return-object p0
.end method

.method public uploadAdvShowMessage()V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2$1;-><init>(Lcom/auraudio/music/smartplayer/utils/AdvertisementUtils2;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

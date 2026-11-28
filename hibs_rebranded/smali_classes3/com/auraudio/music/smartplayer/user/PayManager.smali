.class public Lcom/auraudio/music/smartplayer/user/PayManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# static fields
.field private static final TAG:Ljava/lang/String; = "PayManager"

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sInstance:Lcom/auraudio/music/smartplayer/user/PayManager;


# instance fields
.field private editor:Landroid/content/SharedPreferences$Editor;

.field private mAutoLoginEnable:Z

.field private mContext:Landroid/content/Context;

.field private mCurrentLoginRequest:Lcom/auraudio/music/smartplayer/user/Call;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/HibyUser;",
            ">;"
        }
    .end annotation
.end field

.field private mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

.field private sonyVipData:Lcom/auraudio/music/online/sony/SonyVipData;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/user/PayManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mAutoLoginEnable:Z

    .line 6
    .line 7
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mContext:Landroid/content/Context;

    .line 8
    .line 9
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)I
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/user/PayManager;->getJsonIntValue(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/user/PayManager;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/user/PayManager;->getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/user/PayManager;)Lcom/auraudio/music/online/sony/SonyVipData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->sonyVipData:Lcom/auraudio/music/online/sony/SonyVipData;

    .line 2
    .line 3
    return-object p0
.end method

.method private declared-synchronized checkService()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->pay()Lretrofit2/Retrofit;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    :goto_0
    monitor-exit p0

    .line 24
    return-void

    .line 25
    :goto_1
    monitor-exit p0

    .line 26
    throw v0
.end method

.method private creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;
    .locals 1

    .line 1
    const-string v0, "application/json;charset=utf-8"

    .line 2
    .line 3
    invoke-static {v0}, Lokhttp3/MediaType;->parse(Ljava/lang/String;)Lokhttp3/MediaType;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0, p1}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method private getChannel()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/ApIConfig;->getChannel()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/user/PayManager;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/user/PayManager;->sInstance:Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 2
    .line 3
    return-object v0
.end method

.method private getJsonBooleanValue(Lorg/json/JSONObject;Ljava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getBoolean(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    :goto_0
    return p1
.end method

.method private getJsonIntValue(Lorg/json/JSONObject;Ljava/lang/String;)I
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 2
    .line 3
    .line 4
    move-result p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, -0x1

    .line 11
    :goto_0
    return p1
.end method

.method private getJsonStringValue(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    goto :goto_0

    .line 6
    :catch_0
    move-exception p1

    .line 7
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    :goto_0
    return-object p1
.end method

.method public static init(Landroid/content/Context;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/user/PayManager;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/user/PayManager;->sInstance:Lcom/auraudio/music/smartplayer/user/PayManager;

    .line 7
    .line 8
    return-void
.end method

.method private removeSharedPreferencesValue(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method private saveSharedPreferencesValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 18
    .line 19
    invoke-interface {v0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->editor:Landroid/content/SharedPreferences$Editor;

    .line 23
    .line 24
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 25
    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public findMmqProductPrice(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/smartplayer/user/MmqPriceInfo;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    :try_start_0
    const-string v1, "warehouse"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    const-string p1, "type"

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    const-string p1, "platform"

    .line 20
    .line 21
    const-string p2, "android"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 40
    .line 41
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->findProductPrice(Lokhttp3/RequestBody;)Lja/B;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, Lcom/auraudio/music/smartplayer/user/PayManager$1;

    .line 46
    .line 47
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$1;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance p2, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 55
    .line 56
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 57
    .line 58
    .line 59
    return-object p2
.end method

.method public findSonyProductPrice()Lcom/auraudio/music/smartplayer/user/Call;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/online/sony/SonyVipData;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    :try_start_0
    const-string v1, "warehouse"

    .line 10
    .line 11
    const-string v2, "SONY"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 14
    .line 15
    .line 16
    const-string v1, "type"

    .line 17
    .line 18
    const-string v2, "1"

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 21
    .line 22
    .line 23
    const-string v1, "platform"

    .line 24
    .line 25
    const-string v2, "android"

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v1

    .line 32
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->sonyVipData:Lcom/auraudio/music/online/sony/SonyVipData;

    .line 36
    .line 37
    if-nez v1, :cond_0

    .line 38
    .line 39
    new-instance v1, Lcom/auraudio/music/online/sony/SonyVipData;

    .line 40
    .line 41
    invoke-direct {v1}, Lcom/auraudio/music/online/sony/SonyVipData;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->sonyVipData:Lcom/auraudio/music/online/sony/SonyVipData;

    .line 45
    .line 46
    :cond_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/user/PayManager;->creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 55
    .line 56
    invoke-interface {v1, v0}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->findProductPrice(Lokhttp3/RequestBody;)Lja/B;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    new-instance v1, Lcom/auraudio/music/smartplayer/user/PayManager$5;

    .line 61
    .line 62
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$5;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 70
    .line 71
    invoke-direct {v1, v0}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 72
    .line 73
    .line 74
    return-object v1
.end method

.method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public requestBillInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/online/sony/BillInfoV3;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    :try_start_0
    const-string v1, "user_name"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    const-string p1, "totalFee"

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    const-string p1, "fromchannel"

    .line 20
    .line 21
    const-string p2, "app"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    const-string p1, "platform"

    .line 27
    .line 28
    const-string p2, "android"

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string p1, "resourceChannel"

    .line 34
    .line 35
    invoke-virtual {v0, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    const-string p1, "productList"

    .line 39
    .line 40
    invoke-virtual {v0, p1, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception p1

    .line 45
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 57
    .line 58
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->addSonyBill(Lokhttp3/RequestBody;)Lja/B;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    new-instance p2, Lcom/auraudio/music/smartplayer/user/PayManager$3;

    .line 63
    .line 64
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$3;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance p2, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 72
    .line 73
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 74
    .line 75
    .line 76
    return-object p2
.end method

.method public requestBillInfoV3(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONArray;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lorg/json/JSONArray;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lcom/auraudio/music/online/sony/BillInfoV3;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    :try_start_0
    const-string v1, "user_name"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    const-string p1, "totalFee"

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    .line 18
    .line 19
    const-string p1, "fromchannel"

    .line 20
    .line 21
    const-string p2, "app"

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 24
    .line 25
    .line 26
    const-string p1, "platform"

    .line 27
    .line 28
    const-string p2, "android"

    .line 29
    .line 30
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    .line 32
    .line 33
    const-string p1, "resourceChannel"

    .line 34
    .line 35
    invoke-virtual {v0, p1, p4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    const-string p1, "payChannel"

    .line 39
    .line 40
    invoke-virtual {v0, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 41
    .line 42
    .line 43
    const-string p1, "productList"

    .line 44
    .line 45
    invoke-virtual {v0, p1, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catch_0
    move-exception p1

    .line 50
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/user/PayManager;->creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 62
    .line 63
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->addSonyBillV3(Lokhttp3/RequestBody;)Lja/B;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    new-instance p2, Lcom/auraudio/music/smartplayer/user/PayManager$2;

    .line 68
    .line 69
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$2;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance p2, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 77
    .line 78
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 79
    .line 80
    .line 81
    return-object p2
.end method

.method public requestQrPayResult(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 5
    .line 6
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->requestQrPayResult(Ljava/lang/String;)Lja/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lcom/auraudio/music/smartplayer/user/PayManager$6;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$6;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lja/B;->map(Lra/o;)Lja/B;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    new-instance v0, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 20
    .line 21
    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public updateCouponBill(Ljava/lang/String;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/user/Call;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/smartplayer/user/Call<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/user/PayManager;->checkService()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lorg/json/JSONObject;

    .line 5
    .line 6
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 7
    .line 8
    .line 9
    :try_start_0
    const-string v1, "id"

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    .line 13
    .line 14
    const-string p1, "billNo"

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception p1

    .line 21
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/user/PayManager;->mPayService:Lcom/auraudio/music/smartplayer/user/HibyPayService;

    .line 25
    .line 26
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-direct {p0, p2}, Lcom/auraudio/music/smartplayer/user/PayManager;->creatRquestBody(Ljava/lang/String;)Lokhttp3/RequestBody;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p1, p2}, Lcom/auraudio/music/smartplayer/user/HibyPayService;->updateCouponBill(Lokhttp3/RequestBody;)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    new-instance p2, Lcom/auraudio/music/smartplayer/user/PayManager$4;

    .line 39
    .line 40
    invoke-direct {p2, p0}, Lcom/auraudio/music/smartplayer/user/PayManager$4;-><init>(Lcom/auraudio/music/smartplayer/user/PayManager;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Lja/B;->map(Lra/o;)Lja/B;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance p2, Lcom/auraudio/music/smartplayer/user/UserCall;

    .line 48
    .line 49
    invoke-direct {p2, p1}, Lcom/auraudio/music/smartplayer/user/UserCall;-><init>(Lja/B;)V

    .line 50
    .line 51
    .line 52
    return-object p2
.end method

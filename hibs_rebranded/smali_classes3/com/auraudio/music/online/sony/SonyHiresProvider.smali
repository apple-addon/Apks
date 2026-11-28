.class public Lcom/auraudio/music/online/sony/SonyHiresProvider;
.super Lcom/auraudio/music/online/f;
.source "SourceFile"


# static fields
.field public static final MY_PROVIDER:Ljava/lang/String; = "www.sony.com"


# instance fields
.field private isMvMode:Z

.field private mContext:Landroid/content/Context;

.field private mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

.field private mVersionCode:Ljava/lang/String;

.field private wifiMac:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/online/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->isMvMode:Z

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {}, Lc6/c;->b()Lc6/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Lc6/c;->a()Lretrofit2/Retrofit;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v0, Lcom/auraudio/music/online/sony/SonyApiService;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/online/sony/SonyApiService;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 30
    .line 31
    iput-object p2, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$100(Lcom/auraudio/music/online/sony/SonyHiresProvider;Ljava/lang/Throwable;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkException(Lcom/google/gson/JsonObject;)I
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    const/16 v1, -0x14d

    .line 16
    .line 17
    :try_start_0
    const-string v2, "status"

    .line 18
    .line 19
    invoke-virtual {p1, v2}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsInt()I

    .line 24
    .line 25
    .line 26
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    const/4 v2, 0x0

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    const/4 p1, 0x1

    .line 30
    const/16 p1, -0x14d

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    :goto_0
    if-ne p1, v1, :cond_1

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    return p1

    .line 39
    :cond_2
    :goto_1
    const/4 p1, -0x1

    .line 40
    return p1
.end method

.method private onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lretrofit2/HttpException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    move-object v0, p1

    .line 6
    check-cast v0, Lretrofit2/HttpException;

    .line 7
    .line 8
    invoke-virtual {v0}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lretrofit2/Response;->errorBody()Lokhttp3/ResponseBody;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    move-object v1, p1

    .line 21
    check-cast v1, Lretrofit2/HttpException;

    .line 22
    .line 23
    invoke-virtual {v1}, Lretrofit2/HttpException;->response()Lretrofit2/Response;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1}, Lretrofit2/Response;->code()I

    .line 28
    .line 29
    .line 30
    move-result v1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    :try_start_1
    new-instance v2, Lorg/json/JSONObject;

    .line 32
    .line 33
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v3, "resultCode"

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception v0

    .line 43
    goto :goto_1

    .line 44
    :catch_1
    move-exception v2

    .line 45
    :try_start_2
    invoke-static {v2}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    new-instance v2, Lc6/b;

    .line 49
    .line 50
    invoke-direct {v2, v1, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 58
    .line 59
    .line 60
    :cond_0
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method private onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/JsonObject;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->checkException(Lcom/google/gson/JsonObject;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lc6/b;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, v1, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Lc6/b;

    .line 19
    .line 20
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {v1, v0, p1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move-object v0, v1

    .line 28
    :goto_0
    invoke-interface {p2, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method private standardReposeBody(Lja/B;Lc6/a;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/B;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, Lcom/auraudio/music/online/sony/SonyHiresProvider$5;

    .line 18
    .line 19
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider$5;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider$6;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method private standardSubscribe(Lja/B;Lc6/a;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->isMvMode:Z

    if-eqz v0, :cond_0

    .line 2
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lja/J;Lc6/a;)V

    return-void

    .line 3
    :cond_0
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 4
    invoke-static {}, Lma/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lcom/auraudio/music/online/sony/SonyHiresProvider$1;

    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider$1;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    new-instance v1, Lcom/auraudio/music/online/sony/SonyHiresProvider$2;

    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider$2;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    .line 5
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method private standardSubscribe(Lja/B;Lja/J;Lc6/a;)V
    .locals 1

    .line 6
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lcom/auraudio/music/online/sony/SonyHiresProvider$3;

    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider$3;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    new-instance v0, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;

    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider$4;-><init>(Lcom/auraudio/music/online/sony/SonyHiresProvider;Lc6/a;)V

    .line 8
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method


# virtual methods
.method public addPlayRecord(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->addPlayRecord(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getAlbumByArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 3
    .line 4
    iget-object v2, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v8

    .line 10
    iget-object v10, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v11, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 13
    .line 14
    sget-object v12, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 15
    .line 16
    const-string v9, "APP"

    .line 17
    .line 18
    move-object v2, p1

    .line 19
    move-object v3, p2

    .line 20
    move-object/from16 v4, p3

    .line 21
    .line 22
    move-object/from16 v5, p4

    .line 23
    .line 24
    move-object/from16 v6, p5

    .line 25
    .line 26
    move-object/from16 v7, p6

    .line 27
    .line 28
    invoke-interface/range {v1 .. v12}, Lcom/auraudio/music/online/sony/SonyApiService;->getAlbumByArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    move-object/from16 v2, p7

    .line 33
    .line 34
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public getAlbumCategoryList(Ljava/lang/String;Lc6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v4, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v3, "APP"

    .line 16
    .line 17
    move-object v1, p1

    .line 18
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/online/sony/SonyApiService;->getAlbumCategoryList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getAlbumList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object/from16 v10, p4

    move-object/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    move-object/from16 v14, p8

    move-object/from16 v15, p9

    move/from16 v16, p10

    move/from16 v17, p11

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    iget-object v2, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iget-object v4, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v3, "APP"

    invoke-interface/range {v1 .. v17}, Lcom/auraudio/music/online/sony/SonyApiService;->getAlbumList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lja/B;

    move-result-object v1

    move-object/from16 v2, p12

    .line 3
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    return-void
.end method

.method public getAreaResourceList(ILjava/lang/String;Ljava/lang/String;IILc6/a;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 3
    .line 4
    iget-object v2, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v4, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 13
    .line 14
    const-string v3, "APP"

    .line 15
    .line 16
    move v6, p1

    .line 17
    move-object v7, p2

    .line 18
    move-object v8, p3

    .line 19
    move/from16 v9, p5

    .line 20
    .line 21
    move v10, p4

    .line 22
    invoke-interface/range {v1 .. v10}, Lcom/auraudio/music/online/sony/SonyApiService;->getAreaResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;II)Lja/B;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    move-object/from16 v2, p6

    .line 27
    .line 28
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public getBannerDetail(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    move-object v7, p2

    .line 19
    invoke-interface/range {v0 .. v7}, Lcom/auraudio/music/online/sony/SonyApiService;->getBannerDetail(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getBannerList(Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/online/sony/SonyApiService;->getBannerList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getChannelList(Ljava/lang/String;Lc6/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v4, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v7, 0x1

    .line 16
    const/16 v8, 0x3c

    .line 17
    .line 18
    const-string v3, "APP"

    .line 19
    .line 20
    move-object v1, p1

    .line 21
    invoke-interface/range {v0 .. v8}, Lcom/auraudio/music/online/sony/SonyApiService;->getChannelList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getChannelResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object v0, p0

    .line 2
    iget-object v1, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 3
    .line 4
    iget-object v2, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v4, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 11
    .line 12
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 13
    .line 14
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 15
    .line 16
    const-string v3, "APP"

    .line 17
    .line 18
    move-object/from16 v7, p1

    .line 19
    .line 20
    move-object/from16 v8, p2

    .line 21
    .line 22
    move-object/from16 v9, p3

    .line 23
    .line 24
    move-object/from16 v10, p4

    .line 25
    .line 26
    move-object/from16 v11, p5

    .line 27
    .line 28
    move-object/from16 v12, p6

    .line 29
    .line 30
    move/from16 v13, p7

    .line 31
    .line 32
    move/from16 v14, p8

    .line 33
    .line 34
    invoke-interface/range {v1 .. v14}, Lcom/auraudio/music/online/sony/SonyApiService;->getChannelResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lja/B;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    move-object/from16 v2, p9

    .line 39
    .line 40
    invoke-direct {p0, v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public getDownloadUrl(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->getDownloadUrl(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getExclusiveResourceList(IILc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v4, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    const-string v2, "SONY"

    .line 14
    .line 15
    const-string v3, "APP"

    .line 16
    .line 17
    move v6, p2

    .line 18
    move v7, p1

    .line 19
    invoke-interface/range {v0 .. v7}, Lcom/auraudio/music/online/sony/SonyApiService;->getExclusiveResourceList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getPaidMusics(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->getPaidMusics(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getPaidMusicsNoDecrypt(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->getPaidMusicsNoDecrypt(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getPlaylistCategoryList(Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/online/sony/SonyApiService;->getPlaylistCategoryList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public getPlaylistList(Ljava/lang/String;IILc6/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    move v7, p2

    .line 19
    move v8, p3

    .line 20
    invoke-interface/range {v0 .. v8}, Lcom/auraudio/music/online/sony/SonyApiService;->getPlaylistList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public getProviderId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "www.sony.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getSonyShareInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lc6/a;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v5, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move v3, p3

    .line 8
    move-object v4, p4

    .line 9
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/online/sony/SonyApiService;->getSonyShareInfo(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1, p5}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public getTrackInfo(Ljava/lang/String;Lc6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/online/sony/SonyApiService;->getTrackInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getTrackList(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    move-object v7, p2

    .line 19
    invoke-interface/range {v0 .. v7}, Lcom/auraudio/music/online/sony/SonyApiService;->getTrackList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getTrackPlayUrl(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->getTrackPlayUrl(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardReposeBody(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getTrackRankingByTypeCategoryList(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v3, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v4, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v7, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const-string v2, "APP"

    .line 16
    .line 17
    move-object v5, p1

    .line 18
    move-object v6, p2

    .line 19
    invoke-interface/range {v0 .. v7}, Lcom/auraudio/music/online/sony/SonyApiService;->getTrackRankingByTypeCategoryList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public getTrackRankingList(Lc6/a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v4, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 10
    .line 11
    sget-object v5, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v6, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    const-string v3, "APP"

    .line 17
    .line 18
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/online/sony/SonyApiService;->getTrackRankingList(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public getVersionCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public logout(Ljava/lang/String;Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Bearer "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/sony/SonyApiService;->logout(Ljava/lang/String;)Lja/B;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public onRequestActiveUser(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestAlbumBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestAlbumByArtistId(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestArtist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestArtistGroup(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestArtistGroupById(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/p;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestFavAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestFavTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestHotspot(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestMenuContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestMenuPlaylistContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestMusicListBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestOrderPlanListByPlanTyep(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestPlaylist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestSearch(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestTrackBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestTrialInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserId(ILjava/util/Map;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserProfile(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public onRequestUserProfileByPlanType(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILc6/a;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "II",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mSonyApiService:Lcom/auraudio/music/online/sony/SonyApiService;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    invoke-static {v2}, Lcom/hiby/music/sdk/Util;->getMacAddress(Landroid/content/Context;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v11

    .line 11
    iget-object v13, v0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->mVersionCode:Ljava/lang/String;

    .line 12
    .line 13
    sget-object v14, Lcom/auraudio/music/online/sony/SonyApiService;->SYSTEM:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v15, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 16
    .line 17
    const-string v12, "APP"

    .line 18
    .line 19
    move-object/from16 v2, p1

    .line 20
    .line 21
    move-object/from16 v3, p2

    .line 22
    .line 23
    move-object/from16 v4, p3

    .line 24
    .line 25
    move-object/from16 v5, p4

    .line 26
    .line 27
    move-object/from16 v6, p5

    .line 28
    .line 29
    move-object/from16 v7, p6

    .line 30
    .line 31
    move-object/from16 v8, p7

    .line 32
    .line 33
    move/from16 v9, p8

    .line 34
    .line 35
    move/from16 v10, p9

    .line 36
    .line 37
    invoke-interface/range {v1 .. v15}, Lcom/auraudio/music/online/sony/SonyApiService;->search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    move-object/from16 v2, p10

    .line 42
    .line 43
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/online/sony/SonyHiresProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public setMvMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/online/sony/SonyHiresProvider;->isMvMode:Z

    .line 2
    .line 3
    return-void
.end method

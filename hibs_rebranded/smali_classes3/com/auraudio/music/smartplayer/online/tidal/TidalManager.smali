.class public Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;
    }
.end annotation


# static fields
.field public static final HTTPS_HEAD:Ljava/lang/String; = "https://"

.field public static final HTTP_HEAD:Ljava/lang/String; = "http://"

.field public static final TIDAL_IMAGE_BASE_URL:Ljava/lang/String; = "https://resources.tidal.com/images/"

.field public static final holderSign:Ljava/lang/String; = "-"

.field public static final imageFormat:Ljava/lang/String; = ".jpg"

.field private static mInstance:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager; = null

.field public static final urlSign:Ljava/lang/String; = "/"


# instance fields
.field private final DEFAULT_COUNTRY_CODE:Ljava/lang/String;

.field private final TAG:Ljava/lang/String;

.field private addComplete:I

.field private mContext:Landroid/content/Context;

.field private mTidalApiService:Lcom/auraudio/music/online/tidal/TidalApiService;

.field private mTidalProvider:Lc6/d;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "TidalManager"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->TAG:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, "US"

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->DEFAULT_COUNTRY_CODE:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addComplete:I

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/RetrofitHelper;->get()Lretrofit2/Retrofit;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const-class v0, Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 28
    .line 29
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalApiService:Lcom/auraudio/music/online/tidal/TidalApiService;

    .line 30
    .line 31
    invoke-static {}, Lcom/auraudio/music/online/h;->a()Lcom/auraudio/music/online/h;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, "www.tidal.com"

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lcom/auraudio/music/online/h;->b(Ljava/lang/String;)Lcom/auraudio/music/online/k;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lc6/d;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 44
    .line 45
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)Lc6/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$200(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addComplete:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addComplete:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$300(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addPlaylistItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$500(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/Throwable;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private addPlaylistItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v3, ""

    .line 13
    .line 14
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    iget v3, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addComplete:I

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    new-instance v9, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;

    .line 27
    .line 28
    move-object v3, v9

    .line 29
    move-object v4, p0

    .line 30
    move-object v5, p1

    .line 31
    move-object v6, p3

    .line 32
    move-object v7, p2

    .line 33
    move-object v8, p4

    .line 34
    invoke-direct/range {v3 .. v8}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$13;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Lc6/a;)V

    .line 35
    .line 36
    .line 37
    const-string p1, "50"

    .line 38
    .line 39
    invoke-virtual {v0, v1, p1, v2, v9}, Lc6/d;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 40
    .line 41
    .line 42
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

.method public static getArtistImageUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, "https://resources.tidal.com/images/"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const-string v1, "-"

    .line 20
    .line 21
    const-string v2, "/"

    .line 22
    .line 23
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p0, "480x480"

    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p0, ".jpg"

    .line 47
    .line 48
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;
    .locals 3

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mInstance:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mInstance:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 13
    .line 14
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-direct {v1, v2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    sput-object v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mInstance:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    :goto_0
    monitor-exit v0

    .line 27
    goto :goto_2

    .line 28
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw v1

    .line 30
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mInstance:Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 31
    .line 32
    return-object v0
.end method

.method public static getPlaylistImageUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-string v0, "https://"

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    const-string v0, "http://"

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const-string v0, "-"

    .line 28
    .line 29
    const-string v1, "/"

    .line 30
    .line 31
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v2, "https://resources.tidal.com/images/"

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string p0, "640x640"

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string p0, ".jpg"

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :cond_2
    :goto_0
    return-object p0
.end method

.method public static isLogin(Landroid/content/Context;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lc6/f;->b(Landroid/content/Context;)Lc6/e;

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V
    .locals 3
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
    instance-of v0, p1, Lretrofit2/adapter/rxjava2/HttpException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    move-object v0, p1

    .line 6
    check-cast v0, Lretrofit2/adapter/rxjava2/HttpException;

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
    check-cast v1, Lretrofit2/adapter/rxjava2/HttpException;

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

    .line 31
    new-instance v2, Lc6/b;

    .line 32
    .line 33
    invoke-direct {v2, v1, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :catch_0
    move-exception v0

    .line 41
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    :cond_0
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->checkException(Lcom/google/gson/JsonObject;)I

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

.method private standardSubscribe(Lja/B;Lc6/a;)V
    .locals 2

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
    new-instance v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$24;

    .line 18
    .line 19
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$24;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$25;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$25;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public addInfoOnFavorite(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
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
    const-string v0, "albums"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 10
    .line 11
    invoke-virtual {p1, p2, p3}, Lc6/d;->h(Ljava/lang/String;Lc6/a;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "artists"

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 24
    .line 25
    invoke-virtual {p1, p2, p3}, Lc6/d;->i(Ljava/lang/String;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string v0, "playlists"

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 38
    .line 39
    invoke-virtual {p1, p2, p3}, Lc6/d;->k(Ljava/lang/String;Lc6/a;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string v0, "tracks"

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 52
    .line 53
    invoke-virtual {p1, p2, p3}, Lc6/d;->l(Ljava/lang/String;Lc6/a;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string v1, "addInfoOnFavorite: "

    .line 63
    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v1, "--"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    const-string v0, "TidalManager"

    .line 83
    .line 84
    invoke-static {v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    new-instance p2, Ljava/lang/Exception;

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 92
    .line 93
    .line 94
    const-string v1, "Do not get type "

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {p3, p2}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 110
    .line 111
    .line 112
    :goto_0
    return-void
.end method

.method public addItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "TRACK"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-virtual {v0, p1, p2, p3, p4}, Lc6/d;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const-string v1, "ALBUM"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getId()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;

    .line 42
    .line 43
    invoke-direct {v1, p0, p1, p3, p4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$12;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 44
    .line 45
    .line 46
    const-string p1, "50"

    .line 47
    .line 48
    const-string p3, "0"

    .line 49
    .line 50
    invoke-virtual {v0, p2, p1, p3, v1}, Lc6/d;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "EDITORIAL"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-nez v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "ARTIST"

    .line 71
    .line 72
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_2

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    new-instance p1, Ljava/lang/Exception;

    .line 80
    .line 81
    new-instance p3, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string v0, "Can not get type "

    .line 87
    .line 88
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;->getType()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p2

    .line 95
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {p4, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_3
    :goto_0
    const/4 v0, 0x0

    .line 110
    iput v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addComplete:I

    .line 111
    .line 112
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->addPlaylistItemsToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$ItemId;Ljava/lang/String;Lc6/a;)V

    .line 113
    .line 114
    .line 115
    :goto_1
    return-void
.end method

.method public createMediaList(Lcom/auraudio/music/online/onlinesource/b;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 10
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 11
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 12
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalItemsOnPlaylistBean;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 2
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Lcom/auraudio/music/smartplayer/online/tidal/bean/TidalTracksOnAlbumBean;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 8
    const-class v1, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createMediaList(Ljava/util/List;)Lcom/auraudio/music/smartplayer/medialist/MediaList;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/onlinesource/a;",
            ">;)",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;"
        }
    .end annotation

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;

    move-result-object v0

    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->MY_ID:Lcom/auraudio/music/smartplayer/xmodule/Xid;

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager;->getProvider(Lcom/auraudio/music/smartplayer/xmodule/Xid;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;

    .line 5
    const-class v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalAudioInfo;

    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalMediaProvider;->query(Ljava/lang/Class;Ljava/lang/Object;)Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQuery;->done()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/tidal/TidalQueryResult;

    .line 6
    new-instance v0, Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-direct {v0, p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;)V

    return-object v0
.end method

.method public createNewPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lc6/d;->m(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public fetchSession(Ljava/lang/String;Lc6/a;)V
    .locals 2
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$4;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$4;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lc6/d;->n(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getAlbumsOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "artist_album_list"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    new-instance p1, Lc6/b;

    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-direct {p1, p2, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p4, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 64
    .line 65
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$20;

    .line 66
    .line 67
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$20;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public getAllFavPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "tidal_allPlaylist"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    if-nez v2, :cond_0

    .line 49
    .line 50
    new-instance v2, Lc6/b;

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p3, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 60
    .line 61
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$18;

    .line 62
    .line 63
    invoke-direct {v3, p0, v1, p3, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$18;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2, p1, p2, v3}, Lc6/d;->p(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public getContributors(Ljava/lang/String;Lc6/a;)V
    .locals 4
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "tidal_contributor"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_0

    .line 46
    .line 47
    if-eqz p2, :cond_0

    .line 48
    .line 49
    new-instance v2, Lc6/b;

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 59
    .line 60
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$23;

    .line 61
    .line 62
    invoke-direct {v3, p0, v1, p2, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$23;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2, p1, v3}, Lc6/d;->q(Ljava/lang/String;Lc6/a;)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public getCreatedPlaylist(Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lc6/d;->s(Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getEditorialListPath(Ljava/lang/String;Lc6/a;)V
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    const-string v1, "_list"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    new-instance p1, Lc6/b;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    invoke-direct {p1, v0, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-interface {p2, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 45
    .line 46
    new-instance v2, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$8;

    .line 47
    .line 48
    invoke-direct {v2, p0, p2, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$8;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1, p1, v2}, Lc6/d;->t(Ljava/lang/String;Lc6/a;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public getEditorialPathInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 39
    .line 40
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_0

    .line 53
    .line 54
    new-instance p1, Lc6/b;

    .line 55
    .line 56
    const/4 p2, 0x0

    .line 57
    invoke-direct {p1, p2, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-interface {p6, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 65
    .line 66
    new-instance v8, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$9;

    .line 67
    .line 68
    invoke-direct {v8, p0, v1, p6, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$9;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    move-object v3, p1

    .line 72
    move-object v4, p2

    .line 73
    move-object v5, p3

    .line 74
    move-object v6, p4

    .line 75
    move-object v7, p5

    .line 76
    invoke-virtual/range {v2 .. v8}, Lc6/d;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public getInfoOnFav(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 33
    .line 34
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    new-instance v2, Lc6/b;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    invoke-direct {v2, v3, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p4, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 58
    .line 59
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$10;

    .line 60
    .line 61
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$10;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public getItemsOnPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "playlistInfo"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x1

    .line 38
    new-array v1, v1, [Ljava/lang/String;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 41
    .line 42
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$16;

    .line 47
    .line 48
    invoke-direct {v3, p0, v1, p4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$16;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;[Ljava/lang/String;Lc6/a;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 52
    .line 53
    .line 54
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 55
    .line 56
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$17;

    .line 57
    .line 58
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$17;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;[Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public getPlaylistETag(Ljava/lang/String;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$11;

    .line 2
    .line 3
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$11;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getPlaylistInfo(Ljava/lang/String;Lc6/a;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getPlaylistInfo(Ljava/lang/String;Lc6/a;)V
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lc6/d;->y(Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getSimilarOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "tidal_artist_similar_list"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    new-instance p1, Lc6/b;

    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-direct {p1, p2, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p4, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 64
    .line 65
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$21;

    .line 66
    .line 67
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$21;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public getSubscriptionInfo()Lc6/e$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc6/d;->B()Lc6/e$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSubscriptionType(Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getSubscriptionInfo()Lc6/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$5;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->requestSubscription(Lc6/a;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lc6/e$a;->d()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p1, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public getToken(Ljava/lang/String;Lc6/a;)V
    .locals 2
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$2;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$2;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lc6/d;->getToken(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getTopTracksOnArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "artist_track_list"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    new-instance p1, Lc6/b;

    .line 54
    .line 55
    const/4 p2, 0x0

    .line 56
    invoke-direct {p1, p2, v1}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-interface {p4, p1}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 64
    .line 65
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$19;

    .line 66
    .line 67
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$19;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public getTrackStreamUrl(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 2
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$22;

    .line 4
    .line 5
    invoke-direct {v1, p0, p3}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$22;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, v1}, Lc6/d;->D(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public getTracksOnAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 7
    .line 8
    invoke-virtual {v1}, Lc6/d;->F()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "albumInfo"

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    new-array v1, v1, [Ljava/lang/String;

    .line 33
    .line 34
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v2}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$14;

    .line 41
    .line 42
    invoke-direct {v3, p0, v1, p4}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$14;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;[Ljava/lang/String;Lc6/a;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, v0, v3}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringAsyn(Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 49
    .line 50
    new-instance v3, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$15;

    .line 51
    .line 52
    invoke-direct {v3, p0, v1, p4, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$15;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;[Ljava/lang/String;Lc6/a;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, p1, p2, p3, v3}, Lc6/d;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public isLogin()Z
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    invoke-virtual {v0}, Lc6/d;->G()Z

    move-result v0

    return v0
.end method

.method public isSubscriptionHiFi(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getSubscriptionInfo()Lc6/e$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$6;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$6;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->requestSubscription(Lc6/a;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {v0}, Lc6/e$a;->c()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    const-string v2, "FREE"

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-interface {p1, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance v1, Ljava/lang/Exception;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/alibaba/fastjson/JSON;->toJSONString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method

.method public isTokenValid()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc6/d;->isTokenValid()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;)V
    .locals 0

    .line 1
    invoke-interface {p3}, Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public logout(Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lc6/d;->H(Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public reNamePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lc6/d;->J(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public refreshToken(Ljava/lang/String;Lc6/a;)V
    .locals 2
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$3;

    .line 4
    .line 5
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$3;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1, v1}, Lc6/d;->refreshToken(Ljava/lang/String;Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public removeCustomPlaylist(Ljava/lang/String;Lc6/a;)V
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lc6/d;->K(Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeFavInfo(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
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
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lc6/d;->L(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public removeItemForUserPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lc6/d;->M(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public requestLoginUrl(Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lorg/json/JSONObject;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$1;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$1;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lc6/d;->N(Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public requestSubscription(Lc6/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/e$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$7;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager$7;-><init>(Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;Lc6/a;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lc6/d;->A(Lc6/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public searchInfo(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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
    const-string v0, "TRACKS"

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 10
    .line 11
    invoke-virtual {p2, p3, p4, p1, p5}, Lc6/d;->R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-string v0, "ALBUMS"

    .line 16
    .line 17
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 24
    .line 25
    invoke-virtual {p2, p3, p4, p1, p5}, Lc6/d;->O(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const-string v0, "ARTISTS"

    .line 30
    .line 31
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 38
    .line 39
    invoke-virtual {p2, p3, p4, p1, p5}, Lc6/d;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const-string v0, "PLAYLISTS"

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eqz v0, :cond_3

    .line 50
    .line 51
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->mTidalProvider:Lc6/d;

    .line 52
    .line 53
    invoke-virtual {p2, p3, p4, p1, p5}, Lc6/d;->Q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 60
    .line 61
    .line 62
    const-string p3, "searchInfo: "

    .line 63
    .line 64
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    const-string p3, "TidalManager"

    .line 75
    .line 76
    invoke-static {p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    .line 78
    .line 79
    new-instance p1, Ljava/lang/Exception;

    .line 80
    .line 81
    new-instance p3, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 84
    .line 85
    .line 86
    const-string p4, "Can not get type "

    .line 87
    .line 88
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-interface {p5, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    return-void
.end method

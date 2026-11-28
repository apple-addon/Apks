.class public Lcom/auraudio/music/online/qobuz/QobuzProvider;
.super Lcom/auraudio/music/online/f;
.source "SourceFile"


# static fields
.field public static final MY_PROVIDER:Ljava/lang/String; = "www.qobuz.com"

.field public static final TAG:Ljava/lang/String; = "QobuzProvider"


# instance fields
.field private APP_ID:Ljava/lang/String;

.field private mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

.field private mBearer:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mQobuzUser:Lcom/auraudio/music/online/qobuz/QobuzUserBean;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/online/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "575344876"

    .line 5
    .line 6
    iput-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mBearer:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    invoke-static {}, Lc6/c;->b()Lc6/c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Lc6/c;->a()Lretrofit2/Retrofit;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const-class v0, Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 29
    .line 30
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 31
    .line 32
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/online/qobuz/QobuzProvider;Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private checkException(Lcom/google/gson/JsonObject;)I
    .locals 4

    .line 1
    if-eqz p1, :cond_4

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
    goto :goto_2

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    const/16 v1, -0x14d

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    const-string v3, "status"

    .line 19
    .line 20
    invoke-virtual {p1, v3}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    const-string v3, "code"

    .line 29
    .line 30
    invoke-virtual {p1, v3}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/google/gson/JsonElement;->getAsInt()I

    .line 35
    .line 36
    .line 37
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    move-object v3, v2

    .line 39
    const/4 v2, 0x0

    .line 40
    goto :goto_0

    .line 41
    :catch_0
    const/4 p1, 0x1

    .line 42
    move-object v3, v2

    .line 43
    const/16 p1, -0x14d

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    :goto_0
    if-ne p1, v1, :cond_1

    .line 47
    .line 48
    if-nez v2, :cond_3

    .line 49
    .line 50
    :cond_1
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    const-string v1, "error"

    .line 63
    .line 64
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_2

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    return p1

    .line 72
    :cond_3
    :goto_1
    return v0

    .line 73
    :cond_4
    :goto_2
    const/4 p1, -0x1

    .line 74
    return p1
.end method

.method public static formatData(Ljava/lang/String;J)Ljava/lang/String;
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const-string p0, ""

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    const-wide/16 v0, 0x3e8

    .line 11
    .line 12
    mul-long p1, p1, v0

    .line 13
    .line 14
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 15
    .line 16
    invoke-direct {v0, p0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Ljava/util/Date;

    .line 20
    .line 21
    invoke-direct {p0, p1, p2}, Ljava/util/Date;-><init>(J)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method private onErrorForUserNotLogin(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "QobuzProvider"

    .line 2
    .line 3
    const-string v1, "Please login first."

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    new-instance v0, Lc6/b;

    .line 9
    .line 10
    const/16 v1, -0xc9

    .line 11
    .line 12
    const-string v2, "Please login Qobuz first"

    .line 13
    .line 14
    invoke-direct {v0, v1, v2}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v0}, Lc6/a;->onSuccess(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method private onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V
    .locals 5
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

    .line 31
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 32
    .line 33
    new-instance v3, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v4, "tag-n debug 9-30 onErrorResponse "

    .line 39
    .line 40
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v4, "---"

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    new-instance v2, Lc6/b;

    .line 62
    .line 63
    invoke-direct {v2, v1, v0}, Lc6/b;-><init>(ILjava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-interface {p2, v2}, Lc6/a;->onSuccess(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :catch_0
    move-exception v0

    .line 71
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 72
    .line 73
    .line 74
    :cond_0
    invoke-interface {p2, p1}, Lc6/a;->onError(Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 78
    .line 79
    .line 80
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
    invoke-direct {p0, p1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->checkException(Lcom/google/gson/JsonObject;)I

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
    new-instance v0, Lcom/auraudio/music/online/qobuz/QobuzProvider$1;

    .line 18
    .line 19
    invoke-direct {v0, p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider$1;-><init>(Lcom/auraudio/music/online/qobuz/QobuzProvider;Lc6/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lcom/auraudio/music/online/qobuz/QobuzProvider$2;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider$2;-><init>(Lcom/auraudio/music/online/qobuz/QobuzProvider;Lc6/a;)V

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
.method public addFavorites(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 28
    .line 29
    invoke-interface {p1, p2, v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->addFavorite(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lja/B;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public addTracksToPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->addTracksToPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->createPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public deleteAlbumFavorites(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->deleteAlbumFavorite(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public deleteArtistFavorites(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->deleteArtistFavorite(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public deleteTrackFavorites(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->deleteTrackFavorite(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getAlbum(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getArtistData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    move-object v7, p4

    .line 25
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getArtistData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-direct {p0, p1, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public getBearer()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mBearer:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mBearer:Ljava/lang/String;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mBearer:Ljava/lang/String;

    .line 18
    .line 19
    return-object v0
.end method

.method public getFeaturedAlbums(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getFeaturedAlbums(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public getFeaturedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getFeaturedPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public getFeaturedTypes(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getFeaturedTypes(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 9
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
    invoke-virtual {p0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    const-wide/16 v5, 0x3e8

    .line 27
    .line 28
    div-long/2addr v3, v5

    .line 29
    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, ""

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v7

    .line 41
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v1, "trackgetFileUrlformat_id"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v1, "intent"

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string v1, "track_id"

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
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, "6dc277296c6d6dc5627ff8c1c199f1d7"

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-static {v0}, Lcom/auraudio/music/online/o;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 87
    .line 88
    iget-object v3, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 89
    .line 90
    move-object v4, p2

    .line 91
    move-object v5, p3

    .line 92
    move-object v8, p1

    .line 93
    invoke-interface/range {v1 .. v8}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getFileUrl(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public getFilterPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getFilterPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public getGenres(Lc6/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getGenres(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public getPlaylist(Ljava/lang/String;Lc6/a;)V
    .locals 8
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    const-string v5, "tracks"

    .line 22
    .line 23
    const-string v6, "1001"

    .line 24
    .line 25
    const-string v7, "0"

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public getProviderId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "www.qobuz.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mQobuzUser:Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getCache()Lcom/auraudio/music/online/qobuz/QobuzUserCache;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->createUserFromCache(Landroid/content/Context;)Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mQobuzUser:Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mQobuzUser:Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 18
    .line 19
    return-object v0
.end method

.method public getSimilarArtists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getSimilarArtists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public getToken(Ljava/lang/String;Lc6/a;)V
    .locals 6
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 4
    .line 5
    const-string v4, "authorization_code"

    .line 6
    .line 7
    const-string v5, "https://www.auraudio.com"

    .line 8
    .line 9
    const-string v2, "lt6ivi2c98ixljx5uskjuil85s1vpzmx"

    .line 10
    .line 11
    move-object v3, p1

    .line 12
    invoke-interface/range {v0 .. v5}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public getUserFavorites(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 8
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/online/qobuz/QobuzUserBean;->getId()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ""

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 45
    .line 46
    move-object v5, p1

    .line 47
    move-object v6, p2

    .line 48
    move-object v7, p3

    .line 49
    invoke-interface/range {v1 .. v7}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getUserFavorites(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public getUserInfo(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getUserInfo(Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public getUserPlaylists(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->getUserPlaylists(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public isTokenValid()Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getBearer()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_2

    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->isRefresh()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return v1

    .line 19
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessTokenTime(Landroid/content/Context;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    sub-long/2addr v2, v4

    .line 30
    const-wide/16 v4, 0x3e8

    .line 31
    .line 32
    div-long/2addr v2, v4

    .line 33
    const-wide/16 v4, 0xe10

    .line 34
    .line 35
    div-long/2addr v2, v4

    .line 36
    const-wide/16 v4, 0x8

    .line 37
    .line 38
    cmp-long v0, v2, v4

    .line 39
    .line 40
    if-gtz v0, :cond_1

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    return v0

    .line 44
    :cond_1
    invoke-static {}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->setRefresh()V

    .line 45
    .line 46
    .line 47
    :cond_2
    return v1
.end method

.method public login(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 0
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

.method public refreshToken(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 4
    .line 5
    const-string v2, "lt6ivi2c98ixljx5uskjuil85s1vpzmx"

    .line 6
    .line 7
    const-string v3, "refresh_token"

    .line 8
    .line 9
    invoke-interface {v0, v1, v2, p1, v3}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->refreshToken(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public removePlaylist(Ljava/lang/String;Lc6/a;)V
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
    invoke-virtual {p0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->removePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public removeTracksFromPlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->removeTracksFromPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public search(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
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
    const-string v0, "ALBUMS"

    .line 2
    .line 3
    invoke-virtual {p4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "PLAYLISTS"

    .line 14
    .line 15
    invoke-virtual {p4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0, p1, p2, p3, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const-string v0, "ARTISTS"

    .line 26
    .line 27
    invoke-virtual {p4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    invoke-virtual {p0, p1, p2, p3, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const-string v0, "TRACKS"

    .line 38
    .line 39
    invoke-virtual {p4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p4

    .line 43
    if-eqz p4, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0, p1, p2, p3, p5}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->searchTrack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_0
    return-void
.end method

.method public searchAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->searchAlbum(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public searchArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->searchArtist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public searchPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->searchPlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public searchTrack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 7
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    move-object v4, p1

    .line 22
    move-object v5, p2

    .line 23
    move-object v6, p3

    .line 24
    invoke-interface/range {v1 .. v6}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->searchTrack(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1, p4}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public setQobuzUser(Lcom/auraudio/music/online/qobuz/QobuzUserBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mQobuzUser:Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 2
    .line 3
    return-void
.end method

.method public subscribePlaylist(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->subscribePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public unSubscribePlaylist(Ljava/lang/String;Lc6/a;)V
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
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-direct {p0, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->unsubscribePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public updatePlaylist(Ljava/lang/String;Ljava/lang/String;Lc6/a;)V
    .locals 3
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
    invoke-virtual {p0}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->getQobuzUser()Lcom/auraudio/music/online/qobuz/QobuzUserBean;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-direct {p0, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->onErrorForUserNotLogin(Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mContext:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/online/qobuz/QobuzUserCache;->getAccessToken(Landroid/content/Context;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->mApiService:Lcom/auraudio/music/online/qobuz/QobuzApiService;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/auraudio/music/online/qobuz/QobuzProvider;->APP_ID:Ljava/lang/String;

    .line 20
    .line 21
    invoke-interface {v1, v2, v0, p1, p2}, Lcom/auraudio/music/online/qobuz/QobuzApiService;->updatePlaylist(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lja/B;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-direct {p0, p1, p3}, Lcom/auraudio/music/online/qobuz/QobuzProvider;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

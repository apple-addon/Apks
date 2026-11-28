.class public Lb6/a;
.super Lcom/auraudio/music/online/f;
.source "SourceFile"


# static fields
.field public static final f:Ljava/lang/String; = "www.hifi.com"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/lang/String;

.field public c:Lcom/auraudio/music/online/hifi/HiFiApiService;

.field public d:Ljava/lang/String;

.field public e:Z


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
    iput-object v0, p0, Lb6/a;->d:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lb6/a;->e:Z

    .line 10
    .line 11
    iput-object p1, p0, Lb6/a;->a:Landroid/content/Context;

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
    const-class v0, Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 28
    .line 29
    iput-object p1, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 30
    .line 31
    iput-object p2, p0, Lb6/a;->d:Ljava/lang/String;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic b(Lb6/a;Lcom/google/gson/JsonObject;Lc6/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lb6/a;->onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lb6/a;Ljava/lang/Throwable;Lc6/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lb6/a;->onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final checkException(Lcom/google/gson/JsonObject;)I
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

.method public d(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestAlbumDetail(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestAlbumList(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestAlbumListByArtist(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public g(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestArtistGroup(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getProviderId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "www.hifi.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getVersionCode()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lb6/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public h(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestArtistGroupDetail(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public i(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestIndex(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public j(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestPlaylistDetail(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public k(Lokhttp3/RequestBody;Lc6/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/RequestBody;",
            "Lc6/a<",
            "Lc6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lb6/a;->c:Lcom/auraudio/music/online/hifi/HiFiApiService;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/auraudio/music/online/hifi/HiFiApiService;->requestPlaylistList(Lokhttp3/RequestBody;)Lja/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1, p2}, Lb6/a;->standardSubscribe(Lja/B;Lc6/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onErrorResponse(Ljava/lang/Throwable;Lc6/a;)V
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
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

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public final onSuccessResponse(Lcom/google/gson/JsonObject;Lc6/a;)V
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
    invoke-virtual {p0, p1}, Lb6/a;->checkException(Lcom/google/gson/JsonObject;)I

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

.method public setMvMode(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lb6/a;->e:Z

    .line 2
    .line 3
    return-void
.end method

.method public final standardReposeBody(Lja/B;Lc6/a;)V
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
    new-instance v0, Lb6/a$e;

    .line 18
    .line 19
    invoke-direct {v0, p0, p2}, Lb6/a$e;-><init>(Lb6/a;Lc6/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lb6/a$f;

    .line 23
    .line 24
    invoke-direct {v1, p0, p2}, Lb6/a$f;-><init>(Lb6/a;Lc6/a;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final standardSubscribe(Lja/B;Lc6/a;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .line 1
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 2
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance v0, Lb6/a$a;

    invoke-direct {v0, p0, p2}, Lb6/a$a;-><init>(Lb6/a;Lc6/a;)V

    new-instance v1, Lb6/a$b;

    invoke-direct {v1, p0, p2}, Lb6/a$b;-><init>(Lb6/a;Lc6/a;)V

    .line 3
    invoke-virtual {p1, v0, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

.method public final standardSubscribe(Lja/B;Lja/J;Lc6/a;)V
    .locals 1

    .line 4
    invoke-static {}, LNa/b;->c()Lja/J;

    move-result-object v0

    invoke-virtual {p1, v0}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    move-result-object p1

    .line 5
    invoke-virtual {p1, p2}, Lja/B;->observeOn(Lja/J;)Lja/B;

    move-result-object p1

    new-instance p2, Lb6/a$c;

    invoke-direct {p2, p0, p3}, Lb6/a$c;-><init>(Lb6/a;Lc6/a;)V

    new-instance v0, Lb6/a$d;

    invoke-direct {v0, p0, p3}, Lb6/a$d;-><init>(Lb6/a;Lc6/a;)V

    .line 6
    invoke-virtual {p1, p2, v0}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    return-void
.end method

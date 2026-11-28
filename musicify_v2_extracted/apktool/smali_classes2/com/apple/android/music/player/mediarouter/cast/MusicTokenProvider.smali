.class public Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "MusicTokenProvider"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;ZLMh/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->lambda$fetchCastBag$2(ZLzh/n;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static acceptSafely(LDh/e;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "LDh/e<",
            "TT;>;TT;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    :catchall_0
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;Ljava/lang/String;Lzh/n;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->lambda$fetchCastBag$1(Lzh/n;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;Ljava/lang/String;Lzh/n;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->lambda$fetchCastBag$0(Ljava/lang/String;Lzh/n;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private createCastTokensBag(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 3

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Llb/b;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getCountryCode()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    new-instance v1, Lorg/json/JSONObject;

    .line 22
    .line 23
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 24
    .line 25
    .line 26
    :try_start_0
    const-string v2, "storefront"

    .line 27
    .line 28
    invoke-virtual {v1, v2, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const-string p0, "countrycode"

    .line 34
    .line 35
    invoke-virtual {v1, p0, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    .line 37
    .line 38
    :cond_1
    const-string p0, "developerKey"

    .line 39
    .line 40
    invoke-virtual {v1, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 41
    .line 42
    .line 43
    const-string p0, "musicUserToken"

    .line 44
    .line 45
    invoke-virtual {v1, p0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    const-string p0, "isQA"

    .line 49
    .line 50
    sget-object p1, Lja/B;->a:Lja/B;

    .line 51
    .line 52
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 57
    .line 58
    sget-object v0, Lja/B;->c:LO2/e$a;

    .line 59
    .line 60
    invoke-virtual {p1, v0, p2}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    check-cast p1, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {v1, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    .line 72
    .line 73
    :catch_0
    return-object v1
.end method

.method public static bridge synthetic d(LDh/e;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->acceptSafely(LDh/e;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic lambda$fetchCastBag$0(Ljava/lang/String;Lzh/n;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p3}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->createCastTokensBag(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p2, LMh/a$a;

    .line 6
    .line 7
    invoke-virtual {p2, p0}, LMh/a$a;->a(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method private synthetic lambda$fetchCastBag$1(Lzh/n;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/i;

    .line 10
    .line 11
    invoke-direct {v0, p0, p2, p1}, Lcom/apple/android/music/player/mediarouter/cast/i;-><init>(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;Ljava/lang/String;Lzh/n;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p2, v0}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchUserToken(Ljava/lang/String;LDh/e;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    new-instance p0, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 21
    .line 22
    .line 23
    check-cast p1, LMh/a$a;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, LMh/a$a;->a(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method private lambda$fetchCastBag$2(ZLzh/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lja/T;->a:Lja/T;

    .line 4
    .line 5
    const-string p1, "key_api_token_"

    .line 6
    .line 7
    const-string v0, "com.apple.music.Chromecast"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    sget-object v0, Lja/T;->a:Lja/T;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object v0, LNj/Y;->a:LXj/c;

    .line 19
    .line 20
    sget-object v0, LXj/b;->b:LXj/b;

    .line 21
    .line 22
    new-instance v1, Lja/O;

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, p1, v2}, Lja/O;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    new-instance p1, Lja/O;

    .line 32
    .line 33
    const-string v1, "key_music_user_token"

    .line 34
    .line 35
    invoke-direct {p1, v1, v2}, Lja/O;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 36
    .line 37
    .line 38
    invoke-static {v0, p1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    :cond_0
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;

    .line 42
    .line 43
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->fetchApiToken(LDh/e;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public fetchApiToken(LDh/e;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LDh/e<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    sget-object v0, Lja/T;->a:Lja/T;

    .line 2
    .line 3
    const-string v0, "key_api_token_"

    .line 4
    .line 5
    const-string v1, "com.apple.music.Chromecast"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lja/T;->a:Lja/T;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 17
    .line 18
    sget-object v1, LXj/b;->b:LXj/b;

    .line 19
    .line 20
    new-instance v2, Lja/K;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    invoke-direct {v2, v0, v3}, Lja/K;-><init>(Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    invoke-interface {p1, v0}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 45
    .line 46
    .line 47
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;

    .line 48
    .line 49
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;LDh/e;)V

    .line 50
    .line 51
    .line 52
    new-instance p0, Lzb/e;

    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-direct {p0, p1, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p0, v0}, LPb/e;->b(Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public fetchCastBag(Z)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lzh/m<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LJ4/l0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ4/l0;-><init>(Ljava/lang/Object;Z)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LMh/a;

    .line 7
    .line 8
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public fetchUserToken(Ljava/lang/String;LDh/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LDh/e<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p1, p1, Llb/b;->p:Lai/t;

    .line 6
    .line 7
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljb/s;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;

    .line 14
    .line 15
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider$2;-><init>(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;LDh/e;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljb/s;->d(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method

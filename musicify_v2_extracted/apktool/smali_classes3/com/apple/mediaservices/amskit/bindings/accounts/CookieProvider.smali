.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u0006\u0010\t\u001a\u00020\nH\u0097@\u00a2\u0006\u0002\u0010\u000bJ\"\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\n0\u000eH\u0097@\u00a2\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007H\u0097@\u00a2\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\u000e0\u0007H\u0097@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;",
        "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;",
        "httpCookieProvider",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V",
        "addCookie",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "",
        "httpCookie",
        "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
        "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "addCookies",
        "cookies",
        "",
        "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "clear",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "getCookies",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V
    .locals 1

    .line 1
    const-string v0, "httpCookieProvider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->getCookies$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->getCookies$lambda$2(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getCookies$lambda$2(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Ljava/util/List;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->asSequence()LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, LS/Z;

    .line 6
    .line 7
    const/4 v1, 0x4

    .line 8
    invoke-direct {v0, v1}, LS/Z;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0, v0}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-static {p0}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static final getCookies$lambda$2$lambda$1(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;->toJavaCookie(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public addCookie(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;->toHTTPCookieImpl(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;->addCookie(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 12
    .line 13
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public addCookies(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-long v1, v1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->reserve(J)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 29
    .line 30
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;->toHTTPCookieImpl(Lcom/apple/mediaservices/amskit/accounts/Cookie;)Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->emplaceBack(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 39
    .line 40
    invoke-virtual {p1, v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;->addCookies(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 45
    .line 46
    invoke-virtual {p1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public clear(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lkotlin/Unit;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;->clear()Lcom/apple/mediaservices/amskit/bindings/UnitTask;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 8
    .line 9
    invoke-virtual {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getCookies(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/util/List<",
            "Lcom/apple/mediaservices/amskit/accounts/Cookie;",
            ">;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 52
    .line 53
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;->getCookies()Lcom/apple/mediaservices/amskit/bindings/HTTPCookieVectorTask;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;->httpCookieProvider:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;

    .line 58
    .line 59
    iput v3, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider$getCookies$1;->label:I

    .line 60
    .line 61
    invoke-virtual {p1, p0, v0}, Lcom/apple/mediaservices/amskit/bindings/Task;->await(Lorg/bytedeco/javacpp/Pointer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-ne p1, v1, :cond_3

    .line 66
    .line 67
    return-object v1

    .line 68
    :cond_3
    :goto_1
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 69
    .line 70
    new-instance p0, LI/H0;

    .line 71
    .line 72
    const/4 v0, 0x5

    .line 73
    invoke-direct {p0, v0}, LI/H0;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/ExpectedKt;->map(Lcom/apple/mediaservices/amskit/bindings/Expected;Loi/l;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

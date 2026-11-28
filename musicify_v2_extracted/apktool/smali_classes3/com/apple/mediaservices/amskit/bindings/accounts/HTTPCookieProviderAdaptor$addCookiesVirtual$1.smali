.class final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->addCookiesVirtual(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieProviderAdaptor$addCookiesVirtual$1"
    f = "HTTPCookieProviderAdaptor.kt"
    l = {
        0x22
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LNj/G;",
        "",
        "<anonymous>",
        "(LNj/G;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $cookies:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$cookies:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->invokeSuspend$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$0(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImplKt;->toJavaCookie(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;)Lcom/apple/mediaservices/amskit/accounts/Cookie;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$cookies:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->label:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$cookies:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->asSequence()LFj/i;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/a;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v1}, LFj/t;->H(LFj/i;Loi/l;)LFj/x;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;

    .line 45
    .line 46
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;->access$getCookieProvider$p(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor;)Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->label:I

    .line 51
    .line 52
    invoke-interface {v1, p1, p0}, Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;->addCookies(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_2

    .line 57
    .line 58
    return-object v0

    .line 59
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 60
    .line 61
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderAdaptor$addCookiesVirtual$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 65
    .line 66
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 67
    .line 68
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 72
    .line 73
    .line 74
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method

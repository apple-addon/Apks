.class final Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->handleOpenUrl(Lcom/apple/mediaservices/amskit/bindings/AMSURL;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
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
    c = "com.apple.mediaservices.amskit.authentication.InterruptHandlerAdaptor$handleOpenUrl$1"
    f = "IAuthenticateHandler.kt"
    l = {
        0x3b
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
.field final synthetic $task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

.field final synthetic $url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/AMSURL;",
            "Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;",
            "Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->this$0:Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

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
    new-instance p1, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->this$0:Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/AMSURL;Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->invoke(LNj/G;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->deswizzle()V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->this$0:Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor;->getOuter()Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$url:Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    iput v2, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->label:I

    .line 43
    .line 44
    invoke-interface {p1, v1, p0}, Lcom/apple/mediaservices/amskit/authentication/IInterruptHandler;->handleOpenUrl(Ljava/net/URL;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-ne p1, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 52
    .line 53
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/bindings/Expected;->getOrThrow()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/authentication/InterruptHandlerAdaptor$handleOpenUrl$1;->$task:Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;

    .line 57
    .line 58
    new-instance p1, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;

    .line 59
    .line 60
    invoke-direct {p1}, Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;-><init>()V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/UnitTask$Completable;->complete(Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;)V

    .line 64
    .line 65
    .line 66
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0
.end method

.class final Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->addInvalidatedObserver()LQj/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LPj/t<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.bag.BagServiceImpl$addInvalidatedObserver$1"
    f = "BagServiceImpl.kt"
    l = {
        0x8b
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LPj/t;",
        "",
        "<anonymous>",
        "(LPj/t;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public static synthetic c(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->invokeSuspend$lambda$1(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final invokeSuspend$lambda$1(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;->reset()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;->close()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Lorg/bytedeco/javacpp/Pointer;->close()V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;-><init>(Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPj/t;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LPj/t;

    .line 28
    .line 29
    new-instance v1, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;-><init>(LPj/t;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v1}, Lcom/apple/mediaservices/amskit/bindings/BagUtils;->createInvalidateObserver(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->this$0:Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;

    .line 39
    .line 40
    :try_start_0
    invoke-virtual {v4}, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl;->getBag()Lcom/apple/mediaservices/amskit/bindings/BagService;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    invoke-virtual {v4, v3}, Lcom/apple/mediaservices/amskit/bindings/BagService;->observeInvalidated(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;

    .line 45
    .line 46
    .line 47
    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-static {v3, v5}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    new-instance v3, Lcom/apple/mediaservices/amskit/bag/b;

    .line 53
    .line 54
    invoke-direct {v3, v4, v1}, Lcom/apple/mediaservices/amskit/bag/b;-><init>(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1$callback$1;)V

    .line 55
    .line 56
    .line 57
    iput v2, p0, Lcom/apple/mediaservices/amskit/bag/BagServiceImpl$addInvalidatedObserver$1;->label:I

    .line 58
    .line 59
    invoke-static {p1, v3, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, v0, :cond_2

    .line 64
    .line 65
    return-object v0

    .line 66
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 67
    .line 68
    return-object p0

    .line 69
    :catchall_0
    move-exception p0

    .line 70
    :try_start_1
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    invoke-static {v3, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 73
    .line 74
    .line 75
    throw p1
.end method

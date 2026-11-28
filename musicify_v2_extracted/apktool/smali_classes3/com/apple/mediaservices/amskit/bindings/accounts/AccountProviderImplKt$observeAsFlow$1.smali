.class public final Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt;->observeAsFlow(Loi/l;)LQj/g;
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
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImplKt$observeAsFlow$1"
    f = "AccountProviderImpl.kt"
    l = {
        0xba
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LPj/t;",
        "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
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
.field final synthetic $observe:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;",
            ">;"
        }
    .end annotation
.end field

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Loi/l;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->$observe:Loi/l;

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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->$observe:Loi/l;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;-><init>(Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->L$0:Ljava/lang/Object;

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
            "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject$AccountChangedEvent;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LPj/t;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->invoke(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->label:I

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
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->L$0:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, LPj/t;

    .line 28
    .line 29
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;

    .line 30
    .line 31
    invoke-direct {v1, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;-><init>(LPj/t;)V

    .line 32
    .line 33
    .line 34
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->$observe:Loi/l;

    .line 35
    .line 36
    invoke-interface {v3, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;

    .line 41
    .line 42
    new-instance v4, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$1;

    .line 43
    .line 44
    invoke-direct {v4, v3, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;)V

    .line 45
    .line 46
    .line 47
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->label:I

    .line 48
    .line 49
    invoke-static {p1, v4, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    if-ne p0, v0, :cond_2

    .line 54
    .line 55
    return-object v0

    .line 56
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method

.method public final invokeSuspend$$forInline(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->L$0:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, LPj/t;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;

    .line 6
    .line 7
    invoke-direct {v0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;-><init>(LPj/t;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1;->$observe:Loi/l;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;

    .line 17
    .line 18
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$1;

    .line 19
    .line 20
    invoke-direct {v2, v1, v0}, Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImplKt$observeAsFlow$1$cb$1;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p1, v2, p0}, LPj/r;->a(LPj/t;Loi/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method

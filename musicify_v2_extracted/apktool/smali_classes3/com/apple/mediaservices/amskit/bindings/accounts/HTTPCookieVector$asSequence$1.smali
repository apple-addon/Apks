.class final Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->asSequence()LFj/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/h;",
        "Loi/p<",
        "LFj/k<",
        "-",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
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
    c = "com.apple.mediaservices.amskit.bindings.accounts.HTTPCookieVector$asSequence$1"
    f = "HTTPCookieImpl.kt"
    l = {
        0x76
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LFj/k;",
        "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
        "",
        "<anonymous>",
        "(LFj/k;)V"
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

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 4
    .line 5
    invoke-direct {v0, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$0:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/k<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LFj/k;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->label:I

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
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$2:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$1:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$0:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v4, LFj/k;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$0:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, LFj/k;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->begin()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->this$0:Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;

    .line 48
    .line 49
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector;->end()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    move-object v4, v3

    .line 54
    move-object v3, v1

    .line 55
    move-object v1, v4

    .line 56
    move-object v4, p1

    .line 57
    :goto_0
    invoke-virtual {v3, v1}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;->equalTo(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-nez p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;->get()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieImpl;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object v4, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$0:Ljava/lang/Object;

    .line 68
    .line 69
    iput-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$1:Ljava/lang/Object;

    .line 70
    .line 71
    iput-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->L$2:Ljava/lang/Object;

    .line 72
    .line 73
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$asSequence$1;->label:I

    .line 74
    .line 75
    invoke-virtual {v4, p1, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    if-ne p1, v0, :cond_2

    .line 80
    .line 81
    return-object v0

    .line 82
    :cond_2
    :goto_1
    invoke-virtual {v3}, Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;->increment()Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieVector$Iterator;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    goto :goto_0

    .line 87
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method

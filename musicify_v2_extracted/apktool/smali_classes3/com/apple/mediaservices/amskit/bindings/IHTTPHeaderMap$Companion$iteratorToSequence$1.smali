.class final Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;
.super Lgi/h;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion;->iteratorToSequence$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)LFj/i;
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
        "Lkotlin/Pair<",
        "+",
        "Ljava/lang/String;",
        "+",
        "Ljava/lang/String;",
        ">;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap$Companion$iteratorToSequence$1"
    f = "EncodeHttpRequestBindings.kt"
    l = {
        0xae
    }
    m = "invokeSuspend"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u00020\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "LFj/k;",
        "Lkotlin/Pair;",
        "",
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
.field final synthetic $begin:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

.field final synthetic $end:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I


# direct methods
.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$begin:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$end:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/h;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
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
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$begin:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$end:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;-><init>(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/k<",
            "-",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    move-result-object p0

    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LFj/k;

    check-cast p2, Lkotlin/coroutines/Continuation;

    invoke-virtual {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->invoke(LFj/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->label:I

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
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->L$0:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LFj/k;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    move-object p1, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->L$0:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p1, LFj/k;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$begin:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 35
    .line 36
    :goto_0
    iget-object v3, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$end:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;->isEqual(Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-nez v3, :cond_3

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;->first()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;->second()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v4, Lkotlin/Pair;

    .line 53
    .line 54
    invoke-direct {v4, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->L$0:Ljava/lang/Object;

    .line 58
    .line 59
    iput v2, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->label:I

    .line 60
    .line 61
    invoke-virtual {p1, v4, p0}, LFj/k;->a(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lfi/a;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-ne v1, v0, :cond_2

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Companion$iteratorToSequence$1;->$begin:Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;->increment()Lcom/apple/mediaservices/amskit/bindings/IHTTPHeaderMap$Iterator;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0
.end method

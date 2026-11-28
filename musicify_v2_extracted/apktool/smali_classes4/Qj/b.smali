.class public final LQj/b;
.super LQj/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LQj/d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final e:Lgi/i;


# direct methods
.method public constructor <init>(Loi/p;Lei/e;ILPj/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "LPj/t<",
            "-TT;>;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LQj/d;-><init>(Loi/p;Lei/e;ILPj/a;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lgi/i;

    .line 5
    .line 6
    iput-object p1, p0, LQj/b;->e:Lgi/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPj/t<",
            "-TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, LQj/b$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LQj/b$a;

    .line 7
    .line 8
    iget v1, v0, LQj/b$a;->d:I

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
    iput v1, v0, LQj/b$a;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LQj/b$a;

    .line 21
    .line 22
    check-cast p2, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p2}, LQj/b$a;-><init>(LQj/b;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p2, v0, LQj/b$a;->b:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v0, LQj/b$a;->d:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    iget-object p1, v0, LQj/b$a;->a:LPj/t;

    .line 39
    .line 40
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object p1, v0, LQj/b$a;->a:LPj/t;

    .line 56
    .line 57
    iput v3, v0, LQj/b$a;->d:I

    .line 58
    .line 59
    invoke-super {p0, p1, v0}, LQj/d;->f(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    if-ne p0, v1, :cond_3

    .line 64
    .line 65
    return-object v1

    .line 66
    :cond_3
    :goto_1
    invoke-interface {p1}, LPj/w;->J()Z

    .line 67
    .line 68
    .line 69
    move-result p0

    .line 70
    if-eqz p0, :cond_4

    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    const-string p1, "\'awaitClose { yourCallbackOrListener.cancel() }\' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."

    .line 78
    .line 79
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0
.end method

.method public final g(Lei/e;ILPj/a;)LRj/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")",
            "LRj/g<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LQj/b;

    .line 2
    .line 3
    iget-object p0, p0, LQj/b;->e:Lgi/i;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, LQj/b;-><init>(Loi/p;Lei/e;ILPj/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

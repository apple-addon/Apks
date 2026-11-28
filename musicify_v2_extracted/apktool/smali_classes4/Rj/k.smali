.class public final LRj/k;
.super LRj/i;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "LRj/i<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final e:Lgi/i;


# direct methods
.method public constructor <init>(Loi/q;LQj/g;Lei/e;ILPj/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/q<",
            "-",
            "LQj/h<",
            "-TR;>;-TT;-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "LQj/g<",
            "+TT;>;",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p4, p5, p2, p3}, LRj/i;-><init>(ILPj/a;LQj/g;Lei/e;)V

    .line 2
    .line 3
    .line 4
    check-cast p1, Lgi/i;

    .line 5
    .line 6
    iput-object p1, p0, LRj/k;->e:Lgi/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(Lei/e;ILPj/a;)LRj/g;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")",
            "LRj/g<",
            "TR;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LRj/k;

    .line 2
    .line 3
    iget-object v1, p0, LRj/k;->e:Lgi/i;

    .line 4
    .line 5
    iget-object v2, p0, LRj/i;->d:LQj/g;

    .line 6
    .line 7
    move-object v3, p1

    .line 8
    move v4, p2

    .line 9
    move-object v5, p3

    .line 10
    invoke-direct/range {v0 .. v5}, LRj/k;-><init>(Loi/q;LQj/g;Lei/e;ILPj/a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public final k(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQj/h<",
            "-TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, LRj/k$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, LRj/k$a;-><init>(LRj/k;LQj/h;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    invoke-static {v0, p2}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 12
    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0
.end method

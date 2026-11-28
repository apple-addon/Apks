.class public final LRj/l;
.super LRj/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LRj/g<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final d:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "LQj/g<",
            "TT;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Iterable;Lei/e;ILPj/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+",
            "LQj/g<",
            "+TT;>;>;",
            "Lei/e;",
            "I",
            "LPj/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p2, p3, p4}, LRj/g;-><init>(Lei/e;ILPj/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRj/l;->d:Ljava/lang/Iterable;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f(LPj/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
    new-instance p2, LRj/y;

    .line 2
    .line 3
    invoke-direct {p2, p1}, LRj/y;-><init>(LPj/t;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LRj/l;->d:Ljava/lang/Iterable;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, LQj/g;

    .line 23
    .line 24
    new-instance v1, LRj/l$a;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-direct {v1, v0, p2, v2}, LRj/l$a;-><init>(LQj/g;LRj/y;Lkotlin/coroutines/Continuation;)V

    .line 28
    .line 29
    .line 30
    const/4 v0, 0x3

    .line 31
    invoke-static {p1, v2, v2, v1, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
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
    new-instance v0, LRj/l;

    .line 2
    .line 3
    iget-object p0, p0, LRj/l;->d:Ljava/lang/Iterable;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1, p2, p3}, LRj/l;-><init>(Ljava/lang/Iterable;Lei/e;ILPj/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final j(LNj/G;)LPj/v;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/G;",
            ")",
            "LPj/v<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LRj/f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LRj/f;-><init>(LRj/g;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    sget-object v1, LPj/a;->SUSPEND:LPj/a;

    .line 8
    .line 9
    sget-object v2, LNj/I;->DEFAULT:LNj/I;

    .line 10
    .line 11
    const/4 v3, 0x4

    .line 12
    iget v4, p0, LRj/g;->b:I

    .line 13
    .line 14
    invoke-static {v4, v3, v1}, LPj/k;->a(IILPj/a;)LPj/c;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object p0, p0, LRj/g;->a:Lei/e;

    .line 19
    .line 20
    invoke-static {p1, p0}, LNj/A;->b(LNj/G;Lei/e;)Lei/e;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    new-instance p1, LPj/s;

    .line 25
    .line 26
    invoke-direct {p1, p0, v1}, LPj/i;-><init>(Lei/e;LPj/c;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v2, p1, v0}, LNj/a;->B0(LNj/I;LNj/a;Loi/p;)V

    .line 30
    .line 31
    .line 32
    return-object p1
.end method

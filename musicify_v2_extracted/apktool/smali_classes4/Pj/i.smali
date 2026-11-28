.class public LPj/i;
.super LNj/a;
.source "MusicApp"

# interfaces
.implements LPj/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LNj/a<",
        "Lkotlin/Unit;",
        ">;",
        "LPj/h<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final d:LPj/c;


# direct methods
.method public constructor <init>(Lei/e;LPj/c;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, LNj/a;-><init>(Lei/e;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LPj/i;->d:LPj/c;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A()LYj/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LYj/c;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LPj/c;->A()LYj/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final B()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LPj/c;->B()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final D(LPj/r$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LPj/c;->D(LPj/r$b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-TE;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LPj/c;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final H(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, p1, v0}, LPj/c;->h(Ljava/lang/Throwable;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public final I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, LPj/w;->I(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final J()Z
    .locals 0

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LPj/c;->J()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final Q(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    iget-object v0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, p1, v1}, LPj/c;->h(Ljava/lang/Throwable;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, LNj/x0;->P(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final a(Ljava/util/concurrent/CancellationException;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LNj/x0;->e0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    new-instance p1, LNj/s0;

    .line 11
    .line 12
    invoke-virtual {p0}, LNj/a;->T()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p1, v0, v1, p0}, LNj/s0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;LNj/x0;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0, p1}, LPj/i;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final e(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final iterator()LPj/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LPj/j<",
            "TE;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LPj/c$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LPj/c$a;-><init>(LPj/c;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final s(LRj/n$a;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, LPj/c;->C(LPj/c;Lgi/c;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 11
    .line 12
    return-object p0
.end method

.method public final y()LYj/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LYj/c;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LPj/c;->y()LYj/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

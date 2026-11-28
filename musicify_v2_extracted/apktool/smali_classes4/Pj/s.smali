.class public final LPj/s;
.super LPj/i;
.source "MusicApp"

# interfaces
.implements LPj/t;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LPj/i<",
        "TE;>;",
        "LPj/t<",
        "TE;>;"
    }
.end annotation


# virtual methods
.method public final A0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lkotlin/Unit;

    .line 2
    .line 3
    iget-object p0, p0, LPj/i;->d:LPj/c;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-virtual {p0, p1}, LPj/c;->H(Ljava/lang/Throwable;)Z

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j()LPj/s;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final z0(Ljava/lang/Throwable;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, LPj/i;->d:LPj/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, p1, v1}, LPj/c;->h(Ljava/lang/Throwable;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    if-nez p2, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LNj/a;->c:Lei/e;

    .line 13
    .line 14
    invoke-static {p0, p1}, LNj/E;->a(Lei/e;Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

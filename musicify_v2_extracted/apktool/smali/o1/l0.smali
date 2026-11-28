.class public final Lo1/l0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$c;Loi/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "LO0/i$c;",
            ":",
            "Lo1/k0;",
            ">(TT;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO0/i$c;->g:Lo1/m0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lo1/m0;

    .line 6
    .line 7
    move-object v1, p0

    .line 8
    check-cast v1, Lo1/k0;

    .line 9
    .line 10
    invoke-direct {v0, v1}, Lo1/m0;-><init>(Lo1/k0;)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LO0/i$c;->g:Lo1/m0;

    .line 14
    .line 15
    :cond_0
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-interface {p0}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    sget-object v1, Lo1/m0;->b:Lo1/m0$a;

    .line 24
    .line 25
    iget-object p0, p0, Lo1/A0;->a:LM0/t;

    .line 26
    .line 27
    invoke-virtual {p0, v0, v1, p1}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.class public LXj/f;
.super LNj/i0;
.source "MusicApp"


# instance fields
.field public b:LXj/a;


# virtual methods
.method public final c0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    const/4 p1, 0x6

    .line 2
    iget-object p0, p0, LXj/f;->b:LXj/a;

    .line 3
    .line 4
    invoke-static {p0, p2, p1}, LXj/a;->c(LXj/a;Ljava/lang/Runnable;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final l0(Lei/e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    .line 2
    iget-object p0, p0, LXj/f;->b:LXj/a;

    .line 3
    .line 4
    invoke-static {p0, p2, p1}, LXj/a;->c(LXj/a;Ljava/lang/Runnable;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final z0()Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, LXj/f;->b:LXj/a;

    .line 2
    .line 3
    return-object p0
.end method

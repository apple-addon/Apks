.class public interface abstract LV5/b;
.super Ljava/lang/Object;
.source "MusicApp"


# virtual methods
.method public a()LNj/C;
    .locals 0

    .line 1
    invoke-interface {p0}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, LEi/N;->d(Ljava/util/concurrent/Executor;)LNj/C;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public abstract b()Landroidx/work/impl/utils/m;
.end method

.method public c(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-interface {p0}, LV5/b;->b()Landroidx/work/impl/utils/m;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, Landroidx/work/impl/utils/m;->execute(Ljava/lang/Runnable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

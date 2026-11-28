.class public abstract LZf/k;
.super LZf/j;
.source "MusicApp"

# interfaces
.implements LZf/q;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LZf/k$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "LZf/j<",
        "TV;>;",
        "LZf/q<",
        "TV;>;"
    }
.end annotation


# virtual methods
.method public final o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    check-cast p0, LZf/k$a;

    .line 2
    .line 3
    iget-object p0, p0, LZf/k$a;->a:LZf/b;

    .line 4
    .line 5
    invoke-interface {p0, p1, p2}, LZf/q;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

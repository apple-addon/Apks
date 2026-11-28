.class public final LMh/p$a;
.super LQh/c;
.source "MusicApp"

# interfaces
.implements Lzh/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMh/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LQh/c<",
        "TT;>;",
        "Lzh/o<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x29b22beb2ba33c0L


# instance fields
.field public c:LAh/b;


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LMh/p$a;->c:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LMh/p$a;->c:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LQh/c;->a:Lzh/f;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzk/b;->d(Lzk/c;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, LQh/c;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object p0, p0, LMh/p$a;->c:LAh/b;

    .line 9
    .line 10
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p0, p0, LQh/c;->a:Lzh/f;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.class public abstract LIh/n$a;
.super LQh/a;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LIh/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LQh/a<",
        "TT;>;",
        "Lzh/f<",
        "TT;>;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x725dec0716520049L


# instance fields
.field public final a:Lzh/l$b;

.field public final b:I

.field public final c:I

.field public final d:Ljava/util/concurrent/atomic/AtomicLong;

.field public e:Lzk/c;

.field public f:LTh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/g<",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile g:Z

.field public volatile h:Z

.field public j:Ljava/lang/Throwable;

.field public k:I

.field public l:J

.field public x:Z


# direct methods
.method public constructor <init>(Lzh/l$b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LIh/n$a;->a:Lzh/l$b;

    .line 5
    .line 6
    iput p2, p0, LIh/n$a;->b:I

    .line 7
    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LIh/n$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 14
    .line 15
    shr-int/lit8 p1, p2, 0x2

    .line 16
    .line 17
    sub-int/2addr p2, p1

    .line 18
    iput p2, p0, LIh/n$a;->c:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/n$a;->h:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LIh/n$a;->h:Z

    .line 7
    .line 8
    invoke-virtual {p0}, LIh/n$a;->k()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LIh/n$a;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, LIh/n$a;->k:I

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, LIh/n$a;->k()V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    iget-object v0, p0, LIh/n$a;->f:LTh/g;

    .line 16
    .line 17
    invoke-interface {v0, p1}, LTh/g;->offer(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_2

    .line 22
    .line 23
    iget-object p1, p0, LIh/n$a;->e:Lzk/c;

    .line 24
    .line 25
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 26
    .line 27
    .line 28
    new-instance p1, LBh/f;

    .line 29
    .line 30
    invoke-direct {p1}, LBh/f;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, LIh/n$a;->j:Ljava/lang/Throwable;

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    iput-boolean p1, p0, LIh/n$a;->h:Z

    .line 37
    .line 38
    :cond_2
    invoke-virtual {p0}, LIh/n$a;->k()V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/n$a;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LIh/n$a;->g:Z

    .line 8
    .line 9
    iget-object v0, p0, LIh/n$a;->e:Lzk/c;

    .line 10
    .line 11
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LIh/n$a;->a:Lzh/l$b;

    .line 15
    .line 16
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 17
    .line 18
    .line 19
    iget-boolean v0, p0, LIh/n$a;->x:Z

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, LIh/n$a;->f:LTh/g;

    .line 30
    .line 31
    invoke-interface {p0}, LTh/g;->clear()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public final clear()V
    .locals 0

    .line 1
    iget-object p0, p0, LIh/n$a;->f:LTh/g;

    .line 2
    .line 3
    invoke-interface {p0}, LTh/g;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(ZZLzk/b;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lzk/b<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LIh/n$a;->g:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, LIh/n$a;->clear()V

    .line 7
    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    if-eqz p1, :cond_2

    .line 11
    .line 12
    iget-object p1, p0, LIh/n$a;->j:Ljava/lang/Throwable;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iput-boolean v1, p0, LIh/n$a;->g:Z

    .line 17
    .line 18
    invoke-virtual {p0}, LIh/n$a;->clear()V

    .line 19
    .line 20
    .line 21
    invoke-interface {p3, p1}, Lzk/b;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LIh/n$a;->a:Lzh/l$b;

    .line 25
    .line 26
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    if-eqz p2, :cond_2

    .line 31
    .line 32
    iput-boolean v1, p0, LIh/n$a;->g:Z

    .line 33
    .line 34
    invoke-interface {p3}, Lzk/b;->b()V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, LIh/n$a;->a:Lzh/l$b;

    .line 38
    .line 39
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_2
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public final g(I)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, LIh/n$a;->x:Z

    .line 3
    .line 4
    const/4 p0, 0x2

    .line 5
    return p0
.end method

.method public abstract h()V
.end method

.method public abstract i()V
.end method

.method public final isEmpty()Z
    .locals 0

    .line 1
    iget-object p0, p0, LIh/n$a;->f:LTh/g;

    .line 2
    .line 3
    invoke-interface {p0}, LTh/g;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public abstract j()V
.end method

.method public final k()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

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
    iget-object v0, p0, LIh/n$a;->a:Lzh/l$b;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LIh/n$a;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LVh/a;->a(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iput-object p1, p0, LIh/n$a;->j:Ljava/lang/Throwable;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LIh/n$a;->h:Z

    .line 13
    .line 14
    invoke-virtual {p0}, LIh/n$a;->k()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, LIh/n$a;->x:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LIh/n$a;->i()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget v0, p0, LIh/n$a;->k:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, LIh/n$a;->j()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-virtual {p0}, LIh/n$a;->h()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final s(J)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, LQh/g;->g(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LIh/n$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-static {v0, p1, p2}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, LIh/n$a;->k()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.class public abstract LLh/c$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "MusicApp"

# interfaces
.implements Lzh/f;
.implements Lzk/c;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LLh/c;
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
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lzh/f<",
        "TT;>;",
        "Lzk/c;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x7ffc3440018b78e6L


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LTh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LTh/h<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final d:Lzh/l$b;

.field public e:Lzk/c;

.field public volatile f:Z

.field public g:Ljava/lang/Throwable;

.field public final h:Ljava/util/concurrent/atomic/AtomicLong;

.field public volatile j:Z

.field public k:I


# direct methods
.method public constructor <init>(ILTh/h;Lzh/l$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LTh/h<",
            "TT;>;",
            "Lzh/l$b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LLh/c$a;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 10
    .line 11
    iput p1, p0, LLh/c$a;->a:I

    .line 12
    .line 13
    iput-object p2, p0, LLh/c$a;->c:LTh/h;

    .line 14
    .line 15
    shr-int/lit8 p2, p1, 0x2

    .line 16
    .line 17
    sub-int/2addr p1, p2

    .line 18
    iput p1, p0, LLh/c$a;->b:I

    .line 19
    .line 20
    iput-object p3, p0, LLh/c$a;->d:Lzh/l$b;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LLh/c$a;->f:Z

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
    iput-boolean v0, p0, LLh/c$a;->f:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, LLh/c$a;->d:Lzh/l$b;

    .line 16
    .line 17
    invoke-virtual {v0, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 18
    .line 19
    .line 20
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLh/c$a;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, LLh/c$a;->c:LTh/h;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LTh/h;->offer(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-object p1, p0, LLh/c$a;->e:Lzk/c;

    .line 15
    .line 16
    invoke-interface {p1}, Lzk/c;->cancel()V

    .line 17
    .line 18
    .line 19
    new-instance p1, LBh/f;

    .line 20
    .line 21
    invoke-direct {p1}, LBh/f;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, p1}, LLh/c$a;->onError(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_2

    .line 33
    .line 34
    iget-object p1, p0, LLh/c$a;->d:Lzh/l$b;

    .line 35
    .line 36
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 37
    .line 38
    .line 39
    :cond_2
    :goto_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LLh/c$a;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LLh/c$a;->j:Z

    .line 7
    .line 8
    iget-object v0, p0, LLh/c$a;->e:Lzk/c;

    .line 9
    .line 10
    invoke-interface {v0}, Lzk/c;->cancel()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LLh/c$a;->d:Lzh/l$b;

    .line 14
    .line 15
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, LLh/c$a;->c:LTh/h;

    .line 25
    .line 26
    invoke-virtual {p0}, LTh/h;->clear()V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LLh/c$a;->f:Z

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
    iput-object p1, p0, LLh/c$a;->g:Ljava/lang/Throwable;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, LLh/c$a;->f:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_1

    .line 19
    .line 20
    iget-object p1, p0, LLh/c$a;->d:Lzh/l$b;

    .line 21
    .line 22
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 23
    .line 24
    .line 25
    :cond_1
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
    iget-object v0, p0, LLh/c$a;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-static {v0, p1, p2}, Lcom/apple/android/music/library3/librarypin/q;->d(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, LLh/c$a;->d:Lzh/l$b;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Lzh/l$b;->b(Ljava/lang/Runnable;)LAh/b;

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

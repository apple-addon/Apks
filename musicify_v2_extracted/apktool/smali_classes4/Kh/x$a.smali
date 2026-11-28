.class public final LKh/x$a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/x;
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
        "Ljava/util/concurrent/atomic/AtomicReference<",
        "LAh/b;",
        ">;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0xaebf798afbe73bfL


# instance fields
.field public final a:LSh/c;

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lzh/l$b;

.field public e:LAh/b;

.field public volatile f:Z


# direct methods
.method public constructor <init>(LSh/c;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/x$a;->a:LSh/c;

    .line 5
    .line 6
    iput-wide p2, p0, LKh/x$a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LKh/x$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LKh/x$a;->d:Lzh/l$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/x$a;->e:LAh/b;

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
    iput-object p1, p0, LKh/x$a;->e:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/x$a;->a:LSh/c;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, LSh/c;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/x$a;->a:LSh/c;

    .line 2
    .line 3
    invoke-virtual {v0}, LSh/c;->b()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/x$a;->d:Lzh/l$b;

    .line 7
    .line 8
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/x$a;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LKh/x$a;->f:Z

    .line 7
    .line 8
    iget-object v0, p0, LKh/x$a;->a:LSh/c;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LSh/c;->c(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LAh/b;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, LAh/b;->dispose()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p1, p0, LKh/x$a;->d:Lzh/l$b;

    .line 25
    .line 26
    iget-wide v0, p0, LKh/x$a;->b:J

    .line 27
    .line 28
    iget-object v2, p0, LKh/x$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 29
    .line 30
    invoke-virtual {p1, p0, v0, v1, v2}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p0, p1}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/x$a;->e:LAh/b;

    .line 2
    .line 3
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/x$a;->d:Lzh/l$b;

    .line 7
    .line 8
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LKh/x$a;->d:Lzh/l$b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/x$a;->a:LSh/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LSh/c;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/x$a;->d:Lzh/l$b;

    .line 7
    .line 8
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final run()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LKh/x$a;->f:Z

    .line 3
    .line 4
    return-void
.end method

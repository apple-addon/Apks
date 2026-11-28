.class public final LKh/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:LSh/c;

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lzh/l$b;

.field public e:LAh/b;

.field public f:LKh/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKh/c$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile g:J

.field public h:Z


# direct methods
.method public constructor <init>(LSh/c;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/c$b;->a:LSh/c;

    .line 5
    .line 6
    iput-wide p2, p0, LKh/c$b;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LKh/c$b;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LKh/c$b;->d:Lzh/l$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/c$b;->e:LAh/b;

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
    iput-object p1, p0, LKh/c$b;->e:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/c$b;->a:LSh/c;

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
    iget-boolean v0, p0, LKh/c$b;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LKh/c$b;->h:Z

    .line 8
    .line 9
    iget-object v0, p0, LKh/c$b;->f:LKh/c$a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, LKh/c$a;->run()V

    .line 19
    .line 20
    .line 21
    :cond_2
    iget-object v0, p0, LKh/c$b;->a:LSh/c;

    .line 22
    .line 23
    invoke-virtual {v0}, LSh/c;->b()V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LKh/c$b;->d:Lzh/l$b;

    .line 27
    .line 28
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LKh/c$b;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-wide v0, p0, LKh/c$b;->g:J

    .line 7
    .line 8
    const-wide/16 v2, 0x1

    .line 9
    .line 10
    add-long/2addr v0, v2

    .line 11
    iput-wide v0, p0, LKh/c$b;->g:J

    .line 12
    .line 13
    iget-object v2, p0, LKh/c$b;->f:LKh/c$a;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-static {v2}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    new-instance v2, LKh/c$a;

    .line 21
    .line 22
    invoke-direct {v2, p1, v0, v1, p0}, LKh/c$a;-><init>(Ljava/lang/Object;JLKh/c$b;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, LKh/c$b;->f:LKh/c$a;

    .line 26
    .line 27
    iget-object p1, p0, LKh/c$b;->d:Lzh/l$b;

    .line 28
    .line 29
    iget-wide v0, p0, LKh/c$b;->b:J

    .line 30
    .line 31
    iget-object p0, p0, LKh/c$b;->c:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    invoke-virtual {p1, v2, v0, v1, p0}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {v2, p0}, LEh/b;->n(Ljava/util/concurrent/atomic/AtomicReference;LAh/b;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/c$b;->e:LAh/b;

    .line 2
    .line 3
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/c$b;->d:Lzh/l$b;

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
    iget-object p0, p0, LKh/c$b;->d:Lzh/l$b;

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
    iget-boolean v0, p0, LKh/c$b;->h:Z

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
    iget-object v0, p0, LKh/c$b;->f:LKh/c$a;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 14
    .line 15
    .line 16
    :cond_1
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, LKh/c$b;->h:Z

    .line 18
    .line 19
    iget-object v0, p0, LKh/c$b;->a:LSh/c;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, LSh/c;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LKh/c$b;->d:Lzh/l$b;

    .line 25
    .line 26
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

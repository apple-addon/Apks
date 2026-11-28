.class public final LK3/M$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK3/h$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LK3/i$f;

.field public final synthetic b:LK3/M;


# direct methods
.method public constructor <init>(LK3/M;LK3/i$f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK3/M$a;->b:LK3/M;

    .line 5
    .line 6
    iput-object p2, p0, LK3/M$a;->a:LK3/i$f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/M$a;->b:LK3/M;

    .line 2
    .line 3
    iget-object v1, v0, LK3/M;->j:LK3/M$a;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, v0, LK3/M;->n:LK3/Q$a;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, v0, LK3/M;->O:Z

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, LK3/Q$a;->a:LK3/Q;

    .line 21
    .line 22
    iget-object p0, p0, LO3/u;->k0:Landroidx/media3/exoplayer/j$a;

    .line 23
    .line 24
    if-eqz p0, :cond_1

    .line 25
    .line 26
    invoke-interface {p0}, Landroidx/media3/exoplayer/j$a;->b()V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/M$a;->b:LK3/M;

    .line 2
    .line 3
    iget-object v1, v0, LK3/M;->j:LK3/M$a;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-boolean p0, v0, LK3/M;->M:Z

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    const/4 p0, 0x1

    .line 17
    iput-boolean p0, v0, LK3/M;->N:Z

    .line 18
    .line 19
    :cond_1
    :goto_0
    return-void
.end method

.method public final c(J)V
    .locals 2

    .line 1
    iget-object v0, p0, LK3/M$a;->b:LK3/M;

    .line 2
    .line 3
    iget-object v1, v0, LK3/M;->j:LK3/M$a;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, v0, LK3/M;->n:LK3/Q$a;

    .line 13
    .line 14
    if-eqz p0, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    iget-object p0, p0, LK3/Q$a;->a:LK3/Q;

    .line 18
    .line 19
    iput-boolean v0, p0, LK3/Q;->w1:Z

    .line 20
    .line 21
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 22
    .line 23
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    new-instance v1, LK3/k;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1, p2}, LK3/k;-><init>(LK3/q;J)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    :goto_0
    return-void
.end method

.method public final d()V
    .locals 14

    .line 1
    iget-object v0, p0, LK3/M$a;->b:LK3/M;

    .line 2
    .line 3
    iget-object v1, v0, LK3/M;->j:LK3/M$a;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object p0, v0, LK3/M;->n:LK3/Q$a;

    .line 13
    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    iget-object p0, v0, LK3/M;->p:LK3/M$d;

    .line 17
    .line 18
    iget v1, p0, LK3/M$d;->d:I

    .line 19
    .line 20
    const/4 v2, -0x1

    .line 21
    if-eq v1, v2, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, LK3/M$d;->e:LK3/i$f;

    .line 24
    .line 25
    iget p0, p0, LK3/i$f;->f:I

    .line 26
    .line 27
    div-int/2addr p0, v1

    .line 28
    int-to-long v1, p0

    .line 29
    iget-object p0, v0, LK3/M;->t:LK3/h;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    invoke-interface {p0}, LK3/h;->getSampleRate()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    invoke-static {p0, v1, v2}, LC3/d0;->T(IJ)J

    .line 39
    .line 40
    .line 41
    move-result-wide v1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 49
    .line 50
    .line 51
    move-result-wide v3

    .line 52
    iget-wide v5, v0, LK3/M;->W:J

    .line 53
    .line 54
    sub-long v12, v3, v5

    .line 55
    .line 56
    iget-object p0, v0, LK3/M;->n:LK3/Q$a;

    .line 57
    .line 58
    iget-object v0, v0, LK3/M;->p:LK3/M$d;

    .line 59
    .line 60
    iget-object v0, v0, LK3/M$d;->e:LK3/i$f;

    .line 61
    .line 62
    iget v9, v0, LK3/i$f;->f:I

    .line 63
    .line 64
    invoke-static {v1, v2}, LC3/d0;->e0(J)J

    .line 65
    .line 66
    .line 67
    move-result-wide v10

    .line 68
    iget-object p0, p0, LK3/Q$a;->a:LK3/Q;

    .line 69
    .line 70
    iget-object v8, p0, LK3/Q;->l1:LK3/q;

    .line 71
    .line 72
    iget-object p0, v8, LK3/q;->a:Landroid/os/Handler;

    .line 73
    .line 74
    if-eqz p0, :cond_2

    .line 75
    .line 76
    new-instance v7, LK3/j;

    .line 77
    .line 78
    invoke-direct/range {v7 .. v13}, LK3/j;-><init>(LK3/q;IJJ)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 82
    .line 83
    .line 84
    :cond_2
    :goto_1
    return-void
.end method

.method public final onReleased()V
    .locals 4

    .line 1
    sget-object v0, LK3/M;->c0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndDecrement()I

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK3/M$a;->b:LK3/M;

    .line 7
    .line 8
    iget-object v0, v0, LK3/M;->n:LK3/Q$a;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    new-instance v1, LC4/f;

    .line 13
    .line 14
    iget-object p0, p0, LK3/M$a;->a:LK3/i$f;

    .line 15
    .line 16
    iget p0, p0, LK3/i$f;->a:I

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    invoke-direct {v1, p0}, LC4/f;-><init>(I)V

    .line 20
    .line 21
    .line 22
    iget-object p0, v0, LK3/Q$a;->a:LK3/Q;

    .line 23
    .line 24
    iget-object p0, p0, LK3/Q;->l1:LK3/q;

    .line 25
    .line 26
    iget-object v0, p0, LK3/q;->a:Landroid/os/Handler;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    new-instance v2, LK3/l;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-direct {v2, p0, v3, v1}, LK3/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

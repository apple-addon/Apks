.class public abstract LPh/d;
.super LE0/x;
.source "MusicApp"

# interfaces
.implements Lzh/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LE0/x;",
        "Lzh/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final c:Ljava/util/concurrent/atomic/AtomicLong;

.field public final d:LYh/a;

.field public final e:LNh/a;

.field public volatile f:Z

.field public volatile g:Z


# direct methods
.method public constructor <init>(LYh/a;LNh/a;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, LE0/x;-><init>(I)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    .line 12
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 18
    .line 19
    iput-object p1, p0, LPh/d;->d:LYh/a;

    .line 20
    .line 21
    iput-object p2, p0, LPh/d;->e:LNh/a;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public abstract r(LYh/a;Ljava/lang/Object;)V
.end method

.method public final t()Z
    .locals 0

    .line 1
    iget-object p0, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final u(Ljava/lang/Object;LAh/b;)V
    .locals 7

    .line 1
    iget-object v0, p0, LPh/d;->d:LYh/a;

    .line 2
    .line 3
    iget-object v1, p0, LPh/d;->e:LNh/a;

    .line 4
    .line 5
    iget-object v2, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    if-nez v3, :cond_3

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/4 v4, 0x1

    .line 15
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_3

    .line 20
    .line 21
    iget-object v2, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 24
    .line 25
    .line 26
    move-result-wide v2

    .line 27
    const-wide/16 v5, 0x0

    .line 28
    .line 29
    cmp-long v5, v2, v5

    .line 30
    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    invoke-virtual {v1}, LNh/a;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0, v0, p1}, LPh/d;->r(LYh/a;Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const-wide v4, 0x7fffffffffffffffL

    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    cmp-long p1, v2, v4

    .line 48
    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, LPh/d;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 52
    .line 53
    const-wide/16 v2, -0x1

    .line 54
    .line 55
    invoke-virtual {p1, v2, v3}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 56
    .line 57
    .line 58
    :cond_0
    iget-object p1, p0, LPh/d;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    const/4 v2, -0x1

    .line 61
    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    invoke-virtual {v1, p1}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    iput-boolean v4, p0, LPh/d;->f:Z

    .line 73
    .line 74
    invoke-interface {p2}, LAh/b;->dispose()V

    .line 75
    .line 76
    .line 77
    new-instance p0, LBh/c;

    .line 78
    .line 79
    const-string p1, "Could not emit value due to lack of requests"

    .line 80
    .line 81
    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, p0}, LYh/a;->onError(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_3
    invoke-virtual {v1, p1}, LNh/a;->offer(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, LPh/d;->t()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_4

    .line 96
    .line 97
    :goto_0
    return-void

    .line 98
    :cond_4
    :goto_1
    invoke-static {v1, v0, p2, p0}, LQd/b;->f(LNh/a;LYh/a;LAh/b;LPh/d;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

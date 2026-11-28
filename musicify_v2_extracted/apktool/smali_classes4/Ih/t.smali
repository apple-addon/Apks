.class public final LIh/t;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/t$b;,
        LIh/t$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lzh/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:LIh/r;

.field public final c:I

.field public d:LIh/t$a;


# direct methods
.method public constructor <init>(LIh/r;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LIh/t;->b:LIh/r;

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput p1, p0, LIh/t;->c:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/t;->d:LIh/t$a;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, LIh/t$a;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LIh/t$a;-><init>(LIh/t;)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LIh/t;->d:LIh/t$a;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    :goto_0
    iget-wide v1, v0, LIh/t$a;->b:J

    .line 17
    .line 18
    const-wide/16 v3, 0x1

    .line 19
    .line 20
    add-long/2addr v1, v3

    .line 21
    iput-wide v1, v0, LIh/t$a;->b:J

    .line 22
    .line 23
    iget-boolean v3, v0, LIh/t$a;->c:Z

    .line 24
    .line 25
    if-nez v3, :cond_1

    .line 26
    .line 27
    iget v3, p0, LIh/t;->c:I

    .line 28
    .line 29
    int-to-long v3, v3

    .line 30
    cmp-long v1, v1, v3

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x1

    .line 35
    iput-boolean v1, v0, LIh/t$a;->c:Z

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 v1, 0x0

    .line 39
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    iget-object v2, p0, LIh/t;->b:LIh/r;

    .line 41
    .line 42
    new-instance v3, LIh/t$b;

    .line 43
    .line 44
    invoke-direct {v3, p1, p0, v0}, LIh/t$b;-><init>(Lzh/f;LIh/t;LIh/t$a;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v3}, Lzh/c;->g(Lzh/f;)V

    .line 48
    .line 49
    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    iget-object p0, p0, LIh/t;->b:LIh/r;

    .line 53
    .line 54
    invoke-virtual {p0, v0}, LIh/r;->i(LDh/e;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void

    .line 58
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 59
    throw p1
.end method

.method public final i(LIh/t$a;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LIh/t;->d:LIh/t$a;

    .line 3
    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget-wide v0, p1, LIh/t$a;->b:J

    .line 10
    .line 11
    const-wide/16 v2, 0x1

    .line 12
    .line 13
    sub-long/2addr v0, v2

    .line 14
    iput-wide v0, p1, LIh/t$a;->b:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    cmp-long p1, v0, v2

    .line 19
    .line 20
    if-nez p1, :cond_0

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    iput-object p1, p0, LIh/t;->d:LIh/t$a;

    .line 24
    .line 25
    iget-object p1, p0, LIh/t;->b:LIh/r;

    .line 26
    .line 27
    invoke-virtual {p1}, LIh/r;->j()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_0
    move-exception p1

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    :goto_0
    monitor-exit p0

    .line 34
    return-void

    .line 35
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    throw p1
.end method

.method public final j(LIh/t$a;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p1, LIh/t$a;->b:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, LIh/t;->d:LIh/t$a;

    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, LIh/t;->d:LIh/t$a;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LAh/b;

    .line 22
    .line 23
    invoke-static {p1}, LEh/b;->a(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 24
    .line 25
    .line 26
    if-nez v0, :cond_0

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    iput-boolean v0, p1, LIh/t$a;->d:Z

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget-object p1, p0, LIh/t;->b:LIh/r;

    .line 35
    .line 36
    invoke-virtual {p1}, LIh/r;->j()V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    throw p1
.end method

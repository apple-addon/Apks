.class public final LAa/q$a;
.super Lva/v;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements Loa/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "Lva/v<",
        "TT;TU;TU;>;",
        "Ljava/lang/Runnable;",
        "Loa/c;"
    }
.end annotation


# instance fields
.field public final T:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final X:J

.field public final Y:Ljava/util/concurrent/TimeUnit;

.field public final Z:I

.field public final b1:Lja/J$c;

.field public g1:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TU;"
        }
    .end annotation
.end field

.field public h1:Loa/c;

.field public final k0:Z

.field public k1:Loa/c;

.field public p1:J

.field public q1:J


# direct methods
.method public constructor <init>(Lja/I;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLja/J$c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TU;>;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "IZ",
            "Lja/J$c;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LDa/a;

    .line 2
    .line 3
    invoke-direct {v0}, LDa/a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lva/v;-><init>(Lja/I;Lua/n;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, LAa/q$a;->T:Ljava/util/concurrent/Callable;

    .line 10
    .line 11
    iput-wide p3, p0, LAa/q$a;->X:J

    .line 12
    .line 13
    iput-object p5, p0, LAa/q$a;->Y:Ljava/util/concurrent/TimeUnit;

    .line 14
    .line 15
    iput p6, p0, LAa/q$a;->Z:I

    .line 16
    .line 17
    iput-boolean p7, p0, LAa/q$a;->k0:Z

    .line 18
    .line 19
    iput-object p8, p0, LAa/q$a;->b1:Lja/J$c;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/v;->M:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lva/v;->M:Z

    .line 7
    .line 8
    iget-object v0, p0, LAa/q$a;->k1:Loa/c;

    .line 9
    .line 10
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LAa/q$a;->b1:Lja/J$c;

    .line 14
    .line 15
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 16
    .line 17
    .line 18
    monitor-enter p0

    .line 19
    const/4 v0, 0x0

    .line 20
    :try_start_0
    iput-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw v0

    .line 27
    :cond_0
    :goto_0
    return-void
.end method

.method public bridge synthetic e(Lja/I;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LAa/q$a;->i(Lja/I;Ljava/util/Collection;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public i(Lja/I;Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TU;>;TU;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1, p2}, Lja/I;->onNext(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lva/v;->M:Z

    .line 2
    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 3

    .line 1
    iget-object v0, p0, LAa/q$a;->b1:Lja/J$c;

    .line 2
    .line 3
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-object v1, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object v1, p0, Lva/v;->L:Lua/n;

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lua/o;->offer(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, Lva/v;->O:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Lva/v;->c()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p0, Lva/v;->L:Lua/n;

    .line 28
    .line 29
    iget-object v1, p0, Lva/v;->K:Lja/I;

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    invoke-static {v0, v1, v2, p0, p0}, LHa/v;->d(Lua/n;Lja/I;ZLoa/c;LHa/r;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw v0
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    iput-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 4
    .line 5
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    iget-object v0, p0, Lva/v;->K:Lja/I;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LAa/q$a;->b1:Lja/J$c;

    .line 12
    .line 13
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 3
    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget v1, p0, LAa/q$a;->Z:I

    .line 18
    .line 19
    if-ge p1, v1, :cond_1

    .line 20
    .line 21
    monitor-exit p0

    .line 22
    return-void

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    iput-object p1, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 25
    .line 26
    iget-wide v1, p0, LAa/q$a;->p1:J

    .line 27
    .line 28
    const-wide/16 v3, 0x1

    .line 29
    .line 30
    add-long/2addr v1, v3

    .line 31
    iput-wide v1, p0, LAa/q$a;->p1:J

    .line 32
    .line 33
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-boolean p1, p0, LAa/q$a;->k0:Z

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, LAa/q$a;->h1:Loa/c;

    .line 39
    .line 40
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 41
    .line 42
    .line 43
    :cond_2
    const/4 p1, 0x0

    .line 44
    invoke-virtual {p0, v0, p1, p0}, Lva/v;->h(Ljava/lang/Object;ZLoa/c;)V

    .line 45
    .line 46
    .line 47
    :try_start_1
    iget-object p1, p0, LAa/q$a;->T:Ljava/util/concurrent/Callable;

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string v0, "The buffer supplied is null"

    .line 54
    .line 55
    invoke-static {p1, v0}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Ljava/util/Collection;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 60
    .line 61
    monitor-enter p0

    .line 62
    :try_start_2
    iput-object p1, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 63
    .line 64
    iget-wide v0, p0, LAa/q$a;->q1:J

    .line 65
    .line 66
    add-long/2addr v0, v3

    .line 67
    iput-wide v0, p0, LAa/q$a;->q1:J

    .line 68
    .line 69
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    iget-boolean p1, p0, LAa/q$a;->k0:Z

    .line 71
    .line 72
    if-eqz p1, :cond_3

    .line 73
    .line 74
    iget-object v0, p0, LAa/q$a;->b1:Lja/J$c;

    .line 75
    .line 76
    iget-wide v4, p0, LAa/q$a;->X:J

    .line 77
    .line 78
    iget-object v6, p0, LAa/q$a;->Y:Ljava/util/concurrent/TimeUnit;

    .line 79
    .line 80
    move-object v1, p0

    .line 81
    move-wide v2, v4

    .line 82
    invoke-virtual/range {v0 .. v6}, Lja/J$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    iput-object p1, p0, LAa/q$a;->h1:Loa/c;

    .line 87
    .line 88
    :cond_3
    return-void

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 91
    throw p1

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    invoke-static {p1}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    iget-object v0, p0, Lva/v;->K:Lja/I;

    .line 97
    .line 98
    invoke-interface {v0, p1}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, LAa/q$a;->dispose()V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :goto_0
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 106
    throw p1
.end method

.method public onSubscribe(Loa/c;)V
    .locals 7

    .line 1
    iget-object v0, p0, LAa/q$a;->k1:Loa/c;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lsa/d;->h(Loa/c;Loa/c;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LAa/q$a;->k1:Loa/c;

    .line 10
    .line 11
    :try_start_0
    iget-object v0, p0, LAa/q$a;->T:Ljava/util/concurrent/Callable;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "The buffer supplied is null"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    iput-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 26
    .line 27
    iget-object p1, p0, Lva/v;->K:Lja/I;

    .line 28
    .line 29
    invoke-interface {p1, p0}, Lja/I;->onSubscribe(Loa/c;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, LAa/q$a;->b1:Lja/J$c;

    .line 33
    .line 34
    iget-wide v4, p0, LAa/q$a;->X:J

    .line 35
    .line 36
    iget-object v6, p0, LAa/q$a;->Y:Ljava/util/concurrent/TimeUnit;

    .line 37
    .line 38
    move-object v1, p0

    .line 39
    move-wide v2, v4

    .line 40
    invoke-virtual/range {v0 .. v6}, Lja/J$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iput-object p1, p0, LAa/q$a;->h1:Loa/c;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lva/v;->K:Lja/I;

    .line 55
    .line 56
    invoke-static {v0, p1}, Lsa/e;->k(Ljava/lang/Throwable;Lja/I;)V

    .line 57
    .line 58
    .line 59
    iget-object p1, p0, LAa/q$a;->b1:Lja/J$c;

    .line 60
    .line 61
    invoke-interface {p1}, Loa/c;->dispose()V

    .line 62
    .line 63
    .line 64
    :cond_0
    :goto_0
    return-void
.end method

.method public run()V
    .locals 7

    .line 1
    :try_start_0
    iget-object v0, p0, LAa/q$a;->T:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The bufferSupplier returned a null buffer"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lta/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    .line 15
    monitor-enter p0

    .line 16
    :try_start_1
    iget-object v1, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget-wide v2, p0, LAa/q$a;->p1:J

    .line 21
    .line 22
    iget-wide v4, p0, LAa/q$a;->q1:J

    .line 23
    .line 24
    cmp-long v6, v2, v4

    .line 25
    .line 26
    if-eqz v6, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iput-object v0, p0, LAa/q$a;->g1:Ljava/util/Collection;

    .line 30
    .line 31
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-virtual {p0, v1, v0, p0}, Lva/v;->h(Ljava/lang/Object;ZLoa/c;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    :goto_0
    :try_start_2
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :goto_1
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    throw v0

    .line 43
    :catchall_1
    move-exception v0

    .line 44
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LAa/q$a;->dispose()V

    .line 48
    .line 49
    .line 50
    iget-object v1, p0, Lva/v;->K:Lja/I;

    .line 51
    .line 52
    invoke-interface {v1, v0}, Lja/I;->onError(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

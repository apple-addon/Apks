.class public LLb/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/n0;


# static fields
.field public static final d:Lorg/slf4j/Logger;


# instance fields
.field public final a:LLb/d0;

.field public final b:LLb/k0;

.field public final c:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/m0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/m0;->d:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/d0;LLb/k0;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 5
    .line 6
    const-wide/16 v1, 0x1

    .line 7
    .line 8
    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LLb/m0;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 12
    .line 13
    iput-object p1, p0, LLb/m0;->a:LLb/d0;

    .line 14
    .line 15
    invoke-virtual {p2}, LLb/k0;->a()LLb/k0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, LLb/m0;->b:LLb/k0;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public O2()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    iget-object v1, p0, LLb/m0;->a:LLb/d0;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LLb/k0;->k(LLb/d0;)Ldb/G;

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Q1()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lqb/n;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    check-cast v2, Lqb/n;

    .line 20
    .line 21
    invoke-virtual {v2}, Lqb/n;->e1()Lqb/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget-object v2, v2, Lqb/b;->g:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 31
    .line 32
    .line 33
    return-object v2

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    goto :goto_2

    .line 36
    :catchall_1
    move-exception v2

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    :try_start_3
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    return-object v0

    .line 46
    :goto_0
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 47
    :catchall_2
    move-exception v3

    .line 48
    if-eqz v1, :cond_1

    .line 49
    .line 50
    :try_start_5
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :catchall_3
    move-exception v1

    .line 55
    :try_start_6
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_1
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 59
    :goto_2
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 60
    :catchall_4
    move-exception v2

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    :try_start_8
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :catchall_5
    move-exception v0

    .line 68
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_3
    throw v2
.end method

.method public V0()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->s()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public a1()J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    instance-of v3, v2, Lqb/n;

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    check-cast v2, Lqb/n;

    .line 20
    .line 21
    invoke-virtual {v2}, Lqb/n;->e1()Lqb/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    iget v2, v2, Lqb/b;->p:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    mul-int/lit16 v2, v2, 0x3e8

    .line 28
    .line 29
    int-to-long v2, v2

    .line 30
    const-wide/16 v4, 0x3c

    .line 31
    .line 32
    mul-long v2, v2, v4

    .line 33
    .line 34
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 38
    .line 39
    .line 40
    return-wide v2

    .line 41
    :catchall_0
    move-exception v1

    .line 42
    goto :goto_2

    .line 43
    :catchall_1
    move-exception v2

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    :try_start_3
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 49
    .line 50
    .line 51
    const-wide/16 v0, 0x0

    .line 52
    .line 53
    return-wide v0

    .line 54
    :goto_0
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 55
    :catchall_2
    move-exception v3

    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    :try_start_5
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_3
    move-exception v1

    .line 63
    :try_start_6
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    :goto_1
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 67
    :goto_2
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 68
    :catchall_4
    move-exception v2

    .line 69
    if-eqz v0, :cond_2

    .line 70
    .line 71
    :try_start_8
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catchall_5
    move-exception v0

    .line 76
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :cond_2
    :goto_3
    throw v2
.end method

.method public a2(Ldb/L;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LLb/m0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return p1

    .line 7
    :cond_0
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 8
    .line 9
    check-cast p1, LLb/m0;

    .line 10
    .line 11
    iget-object p1, p1, LLb/m0;->b:LLb/k0;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LLb/k0;->v(LLb/k0;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public b()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->m()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b3()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Llb/m;->T()Z

    .line 16
    .line 17
    .line 18
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catchall_1
    move-exception v2

    .line 29
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catchall_2
    move-exception v3

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_3
    move-exception v1

    .line 38
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 42
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 43
    :catchall_4
    move-exception v2

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_5
    move-exception v0

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    throw v2
.end method

.method public c()LLb/m0;
    .locals 5

    .line 1
    iget-object v0, p0, LLb/m0;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x1

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 14
    .line 15
    invoke-virtual {v0}, LLb/k0;->a()LLb/k0;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object p0
.end method

.method public declared-synchronized close()V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/m0;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    .line 5
    monitor-exit p0

    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception v0

    .line 8
    monitor-exit p0

    .line 9
    throw v0
.end method

.method public varargs d1(Llb/f;[LLb/B;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/f<",
            "TT;>;[",
            "LLb/B;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, p2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public e()LLb/f0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->q()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public finalize()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    sget-object v0, LLb/m0;->d:Lorg/slf4j/Logger;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "Tree handle was not properly released "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, LLb/m0;->a:LLb/d0;

    .line 26
    .line 27
    invoke-virtual {v2}, LLb/d0;->getURL()Ljava/net/URL;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-void
.end method

.method public g(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    iget-object v1, p0, LLb/m0;->a:LLb/d0;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, LLb/k0;->z(LLb/d0;Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getReceiveBufferSize()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Llb/m;->getReceiveBufferSize()I

    .line 16
    .line 17
    .line 18
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catchall_1
    move-exception v2

    .line 29
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catchall_2
    move-exception v3

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_3
    move-exception v1

    .line 38
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 42
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 43
    :catchall_4
    move-exception v2

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_5
    move-exception v0

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    throw v2
.end method

.method public getSendBufferSize()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Llb/m;->getSendBufferSize()I

    .line 16
    .line 17
    .line 18
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catchall_1
    move-exception v2

    .line 29
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catchall_2
    move-exception v3

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_3
    move-exception v1

    .line 38
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 42
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 43
    :catchall_4
    move-exception v2

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_5
    move-exception v0

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    throw v2
.end method

.method public bridge synthetic getSession()Ldb/H;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/m0;->e()LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public varargs i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;[",
            "LLb/B;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    iget-object v1, p0, LLb/m0;->a:LLb/d0;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, LLb/k0;->A(LLb/d0;Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public isConnected()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->u()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public o()Z
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :try_start_1
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    :try_start_2
    invoke-virtual {v1}, LLb/h0;->o()Z

    .line 12
    .line 13
    .line 14
    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 15
    :try_start_3
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 16
    .line 17
    .line 18
    :try_start_4
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_0

    .line 19
    .line 20
    .line 21
    return v2

    .line 22
    :catch_0
    move-exception v0

    .line 23
    goto :goto_3

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    goto :goto_1

    .line 26
    :catchall_1
    move-exception v2

    .line 27
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 28
    :catchall_2
    move-exception v3

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    :try_start_6
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :catchall_3
    move-exception v1

    .line 36
    :try_start_7
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    :goto_0
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 40
    :goto_1
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 41
    :catchall_4
    move-exception v2

    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    :try_start_9
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :catchall_5
    move-exception v0

    .line 49
    :try_start_a
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_2
    throw v2
    :try_end_a
    .catch LLb/O; {:try_start_a .. :try_end_a} :catch_0

    .line 53
    :goto_3
    sget-object v1, LLb/m0;->d:Lorg/slf4j/Logger;

    .line 54
    .line 55
    const-string v2, "Failed to connect for determining SMB2 support"

    .line 56
    .line 57
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    return v0
.end method

.method public q()I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->H1()Llb/m;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-interface {v2}, Llb/m;->g()I

    .line 16
    .line 17
    .line 18
    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 19
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 23
    .line 24
    .line 25
    return v2

    .line 26
    :catchall_0
    move-exception v1

    .line 27
    goto :goto_1

    .line 28
    :catchall_1
    move-exception v2

    .line 29
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 30
    :catchall_2
    move-exception v3

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_3
    move-exception v1

    .line 38
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 42
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 43
    :catchall_4
    move-exception v2

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 47
    .line 48
    .line 49
    goto :goto_2

    .line 50
    :catchall_5
    move-exception v0

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_2
    throw v2
.end method

.method public r(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LLb/k0;->t(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public release()V
    .locals 5

    .line 1
    iget-object v0, p0, LLb/m0;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-nez v4, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 14
    .line 15
    invoke-virtual {v0}, LLb/k0;->w()V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    if-ltz v4, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    new-instance v0, Ldb/x;

    .line 23
    .line 24
    const-string v1, "Usage count dropped below zero"

    .line 25
    .line 26
    invoke-direct {v0, v1}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw v0
.end method

.method public y2()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->n()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public z()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, LLb/m0;->b:LLb/k0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/k0;->o()LLb/f0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :try_start_0
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    :try_start_1
    invoke-virtual {v1}, LLb/h0;->z()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    :try_start_2
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, LLb/f0;->close()V

    .line 19
    .line 20
    .line 21
    return-object v2

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    goto :goto_1

    .line 24
    :catchall_1
    move-exception v2

    .line 25
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 26
    :catchall_2
    move-exception v3

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    :try_start_4
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_3
    move-exception v1

    .line 34
    :try_start_5
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 38
    :goto_1
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 39
    :catchall_4
    move-exception v2

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :catchall_5
    move-exception v0

    .line 47
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_2
    throw v2
.end method

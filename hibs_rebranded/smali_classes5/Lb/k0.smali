.class public LLb/k0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final i:Lorg/slf4j/Logger;

.field public static final j:Ljava/util/Random;


# instance fields
.field public final a:Ldb/d;

.field public final b:LLb/k0;

.field public c:LLb/o0;

.field public volatile d:Z

.field public volatile e:Z

.field public f:LLb/i0;

.field public g:Z

.field public final h:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/k0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    new-instance v0, Ljava/util/Random;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, LLb/k0;->j:Ljava/util/Random;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(LLb/k0;)V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object v0, p0, LLb/k0;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 7
    iget-object v0, p1, LLb/k0;->a:Ldb/d;

    iput-object v0, p0, LLb/k0;->a:Ldb/d;

    .line 8
    iput-object p1, p0, LLb/k0;->b:LLb/k0;

    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object v0, p0, LLb/k0;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    iput-object p1, p0, LLb/k0;->a:Ldb/d;

    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, LLb/k0;->b:LLb/k0;

    return-void
.end method

.method public static h(LLb/k0;)LLb/k0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/k0;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LLb/l0;

    .line 14
    .line 15
    invoke-direct {v0, p0}, LLb/l0;-><init>(LLb/k0;)V

    .line 16
    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v0, LLb/k0;

    .line 20
    .line 21
    invoke-direct {v0, p0}, LLb/k0;-><init>(LLb/k0;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public static i(Ldb/d;)LLb/k0;
    .locals 1

    .line 1
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->n()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v0, LLb/l0;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LLb/l0;-><init>(Ldb/d;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, LLb/k0;

    .line 18
    .line 19
    invoke-direct {v0, p0}, LLb/k0;-><init>(Ldb/d;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method


# virtual methods
.method public varargs A(LLb/d0;Llb/c;Llb/d;[LLb/B;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "LLb/d0;",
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
    array-length v0, p4

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    const-class p4, LLb/B;

    .line 5
    .line 6
    invoke-static {p4}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    .line 7
    .line 8
    .line 9
    move-result-object p4

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {p4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p4

    .line 15
    invoke-static {p4}, Ljava/util/EnumSet;->copyOf(Ljava/util/Collection;)Ljava/util/EnumSet;

    .line 16
    .line 17
    .line 18
    move-result-object p4

    .line 19
    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, LLb/k0;->z(LLb/d0;Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public final B(LLb/d0;Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "LLb/d0;",
            "Llb/c;",
            "TT;",
            "Ljava/util/Set<",
            "LLb/B;",
            ">;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            LLb/d;
        }
    .end annotation

    .line 1
    const/16 v0, 0xa

    .line 2
    .line 3
    :goto_0
    if-lez v0, :cond_4

    .line 4
    .line 5
    instance-of v1, p2, Llb/g;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object v1, p2

    .line 10
    check-cast v1, Llb/g;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v1}, LLb/k0;->l(LLb/d0;Llb/g;)Ldb/G;

    .line 13
    .line 14
    .line 15
    :cond_0
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 16
    .line 17
    .line 18
    move-result-object v1
    :try_end_0
    .catch LLb/d; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    :try_start_1
    invoke-virtual {v1, p2, p3, p4}, LLb/o0;->d0(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 25
    :try_start_2
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_2
    .catch LLb/d; {:try_start_2 .. :try_end_2} :catch_0

    .line 26
    .line 27
    .line 28
    return-object v2

    .line 29
    :catch_0
    move-exception v1

    .line 30
    goto :goto_3

    .line 31
    :catchall_0
    move-exception v2

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    :try_start_3
    new-instance v2, Ldb/e;

    .line 34
    .line 35
    const-string v3, "Failed to get tree connection"

    .line 36
    .line 37
    invoke-direct {v2, v3}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    :goto_1
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 42
    :catchall_1
    move-exception v3

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    :try_start_5
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :catchall_2
    move-exception v1

    .line 50
    :try_start_6
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_2
    throw v3
    :try_end_6
    .catch LLb/d; {:try_start_6 .. :try_end_6} :catch_0

    .line 54
    :goto_3
    invoke-virtual {v1}, LLb/d;->g()Ldb/l;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    const-class v3, Lmb/b;

    .line 59
    .line 60
    invoke-interface {v2, v3}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Lmb/b;

    .line 65
    .line 66
    invoke-interface {v2}, Lmb/b;->o()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_3

    .line 71
    .line 72
    invoke-interface {p2}, Llb/b;->reset()V

    .line 73
    .line 74
    .line 75
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 76
    .line 77
    const-string v3, "send0"

    .line 78
    .line 79
    invoke-interface {v2, v3, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    add-int/lit8 v0, v0, -0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    throw v1

    .line 86
    :cond_4
    new-instance p1, Ldb/e;

    .line 87
    .line 88
    const-string p2, "Loop in DFS referrals"

    .line 89
    .line 90
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    throw p1
.end method

.method public C(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LLb/k0;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public final declared-synchronized D(LLb/o0;)V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-ne v0, p1, :cond_1

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_4

    .line 16
    :cond_0
    :goto_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :cond_1
    :try_start_1
    iget-boolean v1, p0, LLb/k0;->d:Z

    .line 19
    .line 20
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 21
    .line 22
    const-string v3, "Switching tree"

    .line 23
    .line 24
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    const/4 v4, 0x1

    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    new-instance v5, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v6, "Acquired tree on switch "

    .line 37
    .line 38
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-interface {v2, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, LLb/o0;->c()LLb/o0;

    .line 52
    .line 53
    .line 54
    iput-boolean v4, p0, LLb/k0;->d:Z

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    iput-boolean v3, p0, LLb/k0;->d:Z

    .line 60
    .line 61
    :goto_1
    iput-object p1, p0, LLb/k0;->c:LLb/o0;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {v0, v4}, LLb/o0;->X(Z)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object p1, p0, LLb/k0;->b:LLb/k0;

    .line 71
    .line 72
    if-eqz p1, :cond_4

    .line 73
    .line 74
    iget-boolean p1, p0, LLb/k0;->e:Z

    .line 75
    .line 76
    if-eqz p1, :cond_4

    .line 77
    .line 78
    const-string p1, "Releasing delegate"

    .line 79
    .line 80
    invoke-interface {v2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iput-boolean v3, p0, LLb/k0;->e:Z

    .line 84
    .line 85
    iget-object p1, p0, LLb/k0;->b:LLb/k0;

    .line 86
    .line 87
    invoke-virtual {p1}, LLb/k0;->w()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 88
    .line 89
    .line 90
    :cond_4
    if-eqz v0, :cond_5

    .line 91
    .line 92
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    .line 94
    .line 95
    :cond_5
    monitor-exit p0

    .line 96
    return-void

    .line 97
    :goto_2
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 98
    :catchall_2
    move-exception v1

    .line 99
    if-eqz v0, :cond_6

    .line 100
    .line 101
    :try_start_4
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :catchall_3
    move-exception v0

    .line 106
    :try_start_5
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    :cond_6
    :goto_3
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 110
    :goto_4
    monitor-exit p0

    .line 111
    throw p1
.end method

.method public a()LLb/k0;
    .locals 6

    .line 1
    iget-object v0, p0, LLb/k0;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Acquire tree connection "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v3, 0x1

    .line 44
    .line 45
    cmp-long v5, v0, v3

    .line 46
    .line 47
    if-nez v5, :cond_5

    .line 48
    .line 49
    monitor-enter p0

    .line 50
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 54
    const/4 v1, 0x1

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    :try_start_1
    iget-boolean v3, p0, LLb/k0;->d:Z

    .line 58
    .line 59
    if-nez v3, :cond_2

    .line 60
    .line 61
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_1

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "Acquire tree on first usage "

    .line 73
    .line 74
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception v1

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    :goto_0
    invoke-virtual {v0}, LLb/o0;->c()LLb/o0;

    .line 91
    .line 92
    .line 93
    iput-boolean v1, p0, LLb/k0;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :goto_1
    :try_start_2
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 97
    :catchall_1
    move-exception v2

    .line 98
    :try_start_3
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :catchall_2
    move-exception v0

    .line 103
    :try_start_4
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    throw v2

    .line 107
    :catchall_3
    move-exception v0

    .line 108
    goto :goto_4

    .line 109
    :cond_2
    :goto_3
    if-eqz v0, :cond_3

    .line 110
    .line 111
    invoke-virtual {v0}, LLb/o0;->close()V

    .line 112
    .line 113
    .line 114
    :cond_3
    iget-object v0, p0, LLb/k0;->b:LLb/k0;

    .line 115
    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    iget-boolean v0, p0, LLb/k0;->e:Z

    .line 119
    .line 120
    if-nez v0, :cond_4

    .line 121
    .line 122
    const-string v0, "Acquire delegate on first usage"

    .line 123
    .line 124
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    iget-object v0, p0, LLb/k0;->b:LLb/k0;

    .line 128
    .line 129
    invoke-virtual {v0}, LLb/k0;->a()LLb/k0;

    .line 130
    .line 131
    .line 132
    iput-boolean v1, p0, LLb/k0;->e:Z

    .line 133
    .line 134
    :cond_4
    monitor-exit p0

    .line 135
    goto :goto_5

    .line 136
    :goto_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 137
    throw v0

    .line 138
    :cond_5
    :goto_5
    return-object p0
.end method

.method public b()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LLb/k0;->u()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LLb/k0;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    cmp-long v4, v0, v2

    .line 16
    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Tree connection was not properly released "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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

.method public declared-synchronized c(LLb/d0;)LLb/m0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->o()LLb/f0;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 6
    :try_start_1
    invoke-virtual {p0}, LLb/k0;->u()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 13
    .line 14
    .line 15
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    :try_start_2
    invoke-virtual {v1}, LLb/h0;->W0()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, LLb/h0;->z()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-nez v2, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 32
    .line 33
    const-string v3, "Disconnecting failed tree and session"

    .line 34
    .line 35
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {p0, v2}, LLb/k0;->j(Z)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    .line 41
    .line 42
    :cond_1
    :try_start_3
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 43
    .line 44
    .line 45
    goto :goto_3

    .line 46
    :catchall_1
    move-exception p1

    .line 47
    goto :goto_5

    .line 48
    :goto_1
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 49
    :catchall_2
    move-exception v2

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    :try_start_5
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 53
    .line 54
    .line 55
    goto :goto_2

    .line 56
    :catchall_3
    move-exception v1

    .line 57
    :try_start_6
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    :goto_2
    throw v2

    .line 61
    :cond_3
    :goto_3
    invoke-virtual {p0}, LLb/k0;->u()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_5

    .line 66
    .line 67
    sget-object v1, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 68
    .line 69
    const-string v2, "Already connected"

    .line 70
    .line 71
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    new-instance v1, LLb/m0;

    .line 75
    .line 76
    invoke-direct {v1, p1, p0}, LLb/m0;-><init>(LLb/d0;LLb/k0;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 77
    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 82
    .line 83
    .line 84
    goto :goto_4

    .line 85
    :catchall_4
    move-exception p1

    .line 86
    goto :goto_7

    .line 87
    :cond_4
    :goto_4
    monitor-exit p0

    .line 88
    return-object v1

    .line 89
    :cond_5
    :try_start_8
    invoke-virtual {p1}, LLb/d0;->f()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {p0, p1, v1}, LLb/k0;->d(LLb/d0;Ljava/lang/String;)LLb/m0;

    .line 94
    .line 95
    .line 96
    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 97
    if-eqz v0, :cond_6

    .line 98
    .line 99
    :try_start_9
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 100
    .line 101
    .line 102
    :cond_6
    monitor-exit p0

    .line 103
    return-object p1

    .line 104
    :goto_5
    :try_start_a
    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 105
    :catchall_5
    move-exception v1

    .line 106
    if-eqz v0, :cond_7

    .line 107
    .line 108
    :try_start_b
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 109
    .line 110
    .line 111
    goto :goto_6

    .line 112
    :catchall_6
    move-exception v0

    .line 113
    :try_start_c
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    :cond_7
    :goto_6
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 117
    :goto_7
    monitor-exit p0

    .line 118
    throw p1
.end method

.method public declared-synchronized d(LLb/d0;Ljava/lang/String;)LLb/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x0

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, LLb/k0;->e(LLb/d0;Ljava/lang/String;Ldb/l;)LLb/m0;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    monitor-exit p0

    .line 8
    return-object p1

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    monitor-exit p0

    .line 11
    throw p1
.end method

.method public declared-synchronized e(LLb/d0;Ljava/lang/String;Ldb/l;)LLb/m0;
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LLb/k0;->p()LLb/o0;

    .line 7
    .line 8
    .line 9
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 10
    const/4 v11, 0x0

    .line 11
    if-eqz v10, :cond_7

    .line 12
    .line 13
    :try_start_1
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 14
    .line 15
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v2, "Tree is "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    move-object v1, v0

    .line 44
    goto/16 :goto_8

    .line 45
    .line 46
    :cond_0
    :goto_0
    invoke-virtual/range {p1 .. p1}, LLb/d0;->b()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v10}, LLb/o0;->k()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-static {v1, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_7

    .line 59
    .line 60
    invoke-virtual {v10}, LLb/o0;->j()LLb/f0;

    .line 61
    .line 62
    .line 63
    move-result-object v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    :try_start_2
    invoke-virtual {v12}, LLb/f0;->m()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v12}, LLb/f0;->D()Z

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    if-nez v2, :cond_5

    .line 73
    .line 74
    invoke-virtual {v12}, LLb/f0;->s()LLb/h0;

    .line 75
    .line 76
    .line 77
    move-result-object v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 78
    :try_start_3
    invoke-virtual {v10}, LLb/o0;->k()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    const/4 v7, 0x0

    .line 83
    move-object/from16 v1, p0

    .line 84
    .line 85
    move-object/from16 v2, p1

    .line 86
    .line 87
    move-object/from16 v3, p2

    .line 88
    .line 89
    move-object v5, v11

    .line 90
    move-object v6, v10

    .line 91
    invoke-virtual/range {v1 .. v7}, LLb/k0;->f(LLb/d0;Ljava/lang/String;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;)LLb/o0;

    .line 92
    .line 93
    .line 94
    move-result-object v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 95
    :try_start_4
    invoke-virtual {v8, v1}, LLb/k0;->D(LLb/o0;)V

    .line 96
    .line 97
    .line 98
    new-instance v0, LLb/m0;

    .line 99
    .line 100
    invoke-direct {v0, v9, v8}, LLb/m0;-><init>(LLb/d0;LLb/k0;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 101
    .line 102
    .line 103
    if-eqz v1, :cond_1

    .line 104
    .line 105
    :try_start_5
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    move-object v1, v0

    .line 111
    goto :goto_4

    .line 112
    :cond_1
    :goto_1
    if-eqz v11, :cond_2

    .line 113
    .line 114
    :try_start_6
    invoke-virtual {v11}, LOb/f;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :catchall_2
    move-exception v0

    .line 119
    move-object v1, v0

    .line 120
    goto :goto_6

    .line 121
    :cond_2
    :goto_2
    :try_start_7
    invoke-virtual {v12}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 122
    .line 123
    .line 124
    :try_start_8
    invoke-virtual {v10}, LLb/o0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 125
    .line 126
    .line 127
    monitor-exit p0

    .line 128
    return-object v0

    .line 129
    :catchall_3
    move-exception v0

    .line 130
    goto/16 :goto_2c

    .line 131
    .line 132
    :catchall_4
    move-exception v0

    .line 133
    move-object v2, v0

    .line 134
    :try_start_9
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 135
    :catchall_5
    move-exception v0

    .line 136
    move-object v3, v0

    .line 137
    if-eqz v1, :cond_3

    .line 138
    .line 139
    :try_start_a
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :catchall_6
    move-exception v0

    .line 144
    move-object v1, v0

    .line 145
    :try_start_b
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 146
    .line 147
    .line 148
    :cond_3
    :goto_3
    throw v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 149
    :goto_4
    :try_start_c
    throw v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 150
    :catchall_7
    move-exception v0

    .line 151
    move-object v2, v0

    .line 152
    if-eqz v11, :cond_4

    .line 153
    .line 154
    :try_start_d
    invoke-virtual {v11}, LOb/f;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 155
    .line 156
    .line 157
    goto :goto_5

    .line 158
    :catchall_8
    move-exception v0

    .line 159
    move-object v3, v0

    .line 160
    :try_start_e
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 161
    .line 162
    .line 163
    :cond_4
    :goto_5
    throw v2

    .line 164
    :cond_5
    const-string v2, "Session no longer valid"

    .line 165
    .line 166
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 167
    .line 168
    .line 169
    :try_start_f
    invoke-virtual {v12}, LLb/f0;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 170
    .line 171
    .line 172
    goto :goto_a

    .line 173
    :goto_6
    :try_start_10
    throw v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_9

    .line 174
    :catchall_9
    move-exception v0

    .line 175
    move-object v2, v0

    .line 176
    if-eqz v12, :cond_6

    .line 177
    .line 178
    :try_start_11
    invoke-virtual {v12}, LLb/f0;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_a

    .line 179
    .line 180
    .line 181
    goto :goto_7

    .line 182
    :catchall_a
    move-exception v0

    .line 183
    move-object v3, v0

    .line 184
    :try_start_12
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    :cond_6
    :goto_7
    throw v2
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 188
    :goto_8
    :try_start_13
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_b

    .line 189
    :catchall_b
    move-exception v0

    .line 190
    move-object v2, v0

    .line 191
    :try_start_14
    invoke-virtual {v10}, LLb/o0;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    .line 192
    .line 193
    .line 194
    goto :goto_9

    .line 195
    :catchall_c
    move-exception v0

    .line 196
    move-object v3, v0

    .line 197
    :try_start_15
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    :goto_9
    throw v2

    .line 201
    :cond_7
    move-object v1, v11

    .line 202
    :goto_a
    if-eqz v10, :cond_8

    .line 203
    .line 204
    invoke-virtual {v10}, LLb/o0;->close()V

    .line 205
    .line 206
    .line 207
    :cond_8
    invoke-virtual/range {p1 .. p1}, LLb/d0;->f()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-virtual/range {p1 .. p1}, LLb/d0;->getType()I

    .line 212
    .line 213
    .line 214
    move-result v2

    .line 215
    const/16 v3, 0x8

    .line 216
    .line 217
    if-eq v2, v3, :cond_a

    .line 218
    .line 219
    invoke-virtual/range {p1 .. p1}, LLb/d0;->k()Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    if-eqz v2, :cond_a

    .line 224
    .line 225
    const-string v2, "\\"

    .line 226
    .line 227
    invoke-virtual/range {p1 .. p1}, LLb/d0;->k()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    if-eqz v2, :cond_9

    .line 236
    .line 237
    goto :goto_b

    .line 238
    :cond_9
    invoke-virtual/range {p1 .. p1}, LLb/d0;->k()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v2

    .line 242
    goto :goto_c

    .line 243
    :cond_a
    :goto_b
    move-object v2, v11

    .line 244
    :goto_c
    invoke-virtual/range {p1 .. p1}, LLb/d0;->b()Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    if-eqz p3, :cond_b

    .line 249
    .line 250
    move-object/from16 v10, p3

    .line 251
    .line 252
    goto :goto_d

    .line 253
    :cond_b
    iget-object v4, v8, LLb/k0;->a:Ldb/d;

    .line 254
    .line 255
    invoke-interface {v4}, Ldb/d;->i()Ldb/m;

    .line 256
    .line 257
    .line 258
    move-result-object v4

    .line 259
    iget-object v5, v8, LLb/k0;->a:Ldb/d;

    .line 260
    .line 261
    invoke-virtual/range {p1 .. p1}, LLb/d0;->b()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v6

    .line 265
    invoke-interface {v4, v5, v0, v6, v2}, Ldb/m;->c(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldb/l;

    .line 266
    .line 267
    .line 268
    move-result-object v0

    .line 269
    move-object v10, v0

    .line 270
    :goto_d
    move-object/from16 v0, p2

    .line 271
    .line 272
    move-object v12, v10

    .line 273
    :goto_e
    if-eqz v12, :cond_c

    .line 274
    .line 275
    invoke-interface {v12}, Ldb/l;->getDomain()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    invoke-interface {v12}, Ldb/l;->getServer()Ljava/lang/String;

    .line 280
    .line 281
    .line 282
    move-result-object v1

    .line 283
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 284
    .line 285
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v1

    .line 289
    invoke-interface {v12}, Ldb/l;->b()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v2
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_3

    .line 293
    move-object v6, v0

    .line 294
    move-object v7, v1

    .line 295
    move-object v5, v2

    .line 296
    goto :goto_f

    .line 297
    :cond_c
    move-object v7, v0

    .line 298
    move-object v6, v1

    .line 299
    move-object v5, v3

    .line 300
    :goto_f
    :try_start_16
    iget-boolean v0, v8, LLb/k0;->g:Z
    :try_end_16
    .catch Ljava/io/IOException; {:try_start_16 .. :try_end_16} :catch_0
    .catchall {:try_start_16 .. :try_end_16} :catchall_3

    .line 301
    .line 302
    if-eqz v0, :cond_14

    .line 303
    .line 304
    :try_start_17
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 305
    .line 306
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 307
    .line 308
    .line 309
    move-result v1
    :try_end_17
    .catch Ljava/io/IOException; {:try_start_17 .. :try_end_17} :catch_2
    .catchall {:try_start_17 .. :try_end_17} :catchall_3

    .line 310
    if-eqz v1, :cond_d

    .line 311
    .line 312
    :try_start_18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 315
    .line 316
    .line 317
    const-string v2, "Using exclusive transport for "

    .line 318
    .line 319
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    .line 321
    .line 322
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 323
    .line 324
    .line 325
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/io/IOException; {:try_start_18 .. :try_end_18} :catch_0
    .catchall {:try_start_18 .. :try_end_18} :catchall_3

    .line 330
    .line 331
    .line 332
    goto :goto_10

    .line 333
    :catch_0
    move-exception v0

    .line 334
    move-object/from16 v18, v5

    .line 335
    .line 336
    move-object v14, v7

    .line 337
    move-object/from16 v17, v11

    .line 338
    .line 339
    move-object v11, v6

    .line 340
    goto/16 :goto_2b

    .line 341
    .line 342
    :cond_d
    :goto_10
    :try_start_19
    iget-object v0, v8, LLb/k0;->a:Ldb/d;

    .line 343
    .line 344
    invoke-interface {v0}, Ldb/d;->j()Ldb/J;

    .line 345
    .line 346
    .line 347
    move-result-object v13

    .line 348
    iget-object v14, v8, LLb/k0;->a:Ldb/d;

    .line 349
    .line 350
    invoke-virtual/range {p1 .. p1}, LLb/d0;->getPort()I

    .line 351
    .line 352
    .line 353
    move-result v16

    .line 354
    invoke-virtual/range {p1 .. p1}, LLb/d0;->m()Z

    .line 355
    .line 356
    .line 357
    move-result v18

    .line 358
    const/16 v17, 0x1

    .line 359
    .line 360
    move-object v15, v7

    .line 361
    invoke-interface/range {v13 .. v18}, Ldb/J;->h(Ldb/d;Ljava/lang/String;IZZ)Ldb/I;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    const-class v1, LLb/i0;

    .line 366
    .line 367
    invoke-interface {v0, v1}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, LLb/i0;

    .line 372
    .line 373
    iput-object v0, v8, LLb/k0;->f:LLb/i0;

    .line 374
    .line 375
    iget-object v1, v8, LLb/k0;->a:Ldb/d;

    .line 376
    .line 377
    invoke-interface {v0, v1, v7, v6}, LLb/i0;->W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    const-class v2, LLb/g0;

    .line 382
    .line 383
    invoke-interface {v1, v2}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 384
    .line 385
    .line 386
    move-result-object v1

    .line 387
    move-object v13, v1

    .line 388
    check-cast v13, LLb/g0;
    :try_end_19
    .catch Ljava/io/IOException; {:try_start_19 .. :try_end_19} :catch_2
    .catchall {:try_start_19 .. :try_end_19} :catchall_3

    .line 389
    .line 390
    :try_start_1a
    invoke-interface {v13, v5, v11}, LLb/g0;->Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;

    .line 391
    .line 392
    .line 393
    move-result-object v1

    .line 394
    const-class v2, LLb/o0;

    .line 395
    .line 396
    invoke-interface {v1, v2}, Ldb/K;->a(Ljava/lang/Class;)Ldb/K;

    .line 397
    .line 398
    .line 399
    move-result-object v1

    .line 400
    move-object v14, v1

    .line 401
    check-cast v14, LLb/o0;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_14

    .line 402
    .line 403
    move-object/from16 v1, p0

    .line 404
    .line 405
    move-object/from16 v2, p1

    .line 406
    .line 407
    move-object v3, v7

    .line 408
    move-object v4, v5

    .line 409
    move-object v15, v5

    .line 410
    move-object v5, v0

    .line 411
    move-object v11, v6

    .line 412
    move-object v6, v14

    .line 413
    move-object/from16 p2, v7

    .line 414
    .line 415
    move-object v7, v12

    .line 416
    :try_start_1b
    invoke-virtual/range {v1 .. v7}, LLb/k0;->f(LLb/d0;Ljava/lang/String;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;)LLb/o0;

    .line 417
    .line 418
    .line 419
    move-result-object v1
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_e

    .line 420
    if-eqz v12, :cond_e

    .line 421
    .line 422
    :try_start_1c
    invoke-virtual {v1, v12}, LLb/o0;->i0(Ldb/l;)V

    .line 423
    .line 424
    .line 425
    if-eq v12, v10, :cond_e

    .line 426
    .line 427
    const-class v0, Lmb/b;

    .line 428
    .line 429
    invoke-interface {v12, v0}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    check-cast v0, Lmb/b;

    .line 434
    .line 435
    invoke-interface {v0}, Lmb/b;->g()V

    .line 436
    .line 437
    .line 438
    goto :goto_11

    .line 439
    :catchall_d
    move-exception v0

    .line 440
    move-object v2, v0

    .line 441
    goto :goto_17

    .line 442
    :cond_e
    :goto_11
    invoke-virtual {v8, v1}, LLb/k0;->D(LLb/o0;)V

    .line 443
    .line 444
    .line 445
    new-instance v0, LLb/m0;

    .line 446
    .line 447
    invoke-direct {v0, v9, v8}, LLb/m0;-><init>(LLb/d0;LLb/k0;)V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_d

    .line 448
    .line 449
    .line 450
    if-eqz v1, :cond_f

    .line 451
    .line 452
    :try_start_1d
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 453
    .line 454
    .line 455
    goto :goto_12

    .line 456
    :catchall_e
    move-exception v0

    .line 457
    move-object v1, v0

    .line 458
    goto :goto_19

    .line 459
    :cond_f
    :goto_12
    if-eqz v14, :cond_10

    .line 460
    .line 461
    :try_start_1e
    invoke-virtual {v14}, LLb/o0;->close()V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 462
    .line 463
    .line 464
    goto :goto_14

    .line 465
    :catchall_f
    move-exception v0

    .line 466
    :goto_13
    move-object v1, v0

    .line 467
    goto :goto_1b

    .line 468
    :cond_10
    :goto_14
    :try_start_1f
    invoke-interface {v13}, Ldb/H;->close()V
    :try_end_1f
    .catch Ljava/io/IOException; {:try_start_1f .. :try_end_1f} :catch_1
    .catchall {:try_start_1f .. :try_end_1f} :catchall_3

    .line 469
    .line 470
    .line 471
    monitor-exit p0

    .line 472
    return-object v0

    .line 473
    :catch_1
    move-exception v0

    .line 474
    :goto_15
    move-object/from16 v14, p2

    .line 475
    .line 476
    move-object/from16 v18, v15

    .line 477
    .line 478
    :goto_16
    const/16 v17, 0x0

    .line 479
    .line 480
    goto/16 :goto_2b

    .line 481
    .line 482
    :goto_17
    :try_start_20
    throw v2
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 483
    :catchall_10
    move-exception v0

    .line 484
    move-object v3, v0

    .line 485
    if-eqz v1, :cond_11

    .line 486
    .line 487
    :try_start_21
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_11

    .line 488
    .line 489
    .line 490
    goto :goto_18

    .line 491
    :catchall_11
    move-exception v0

    .line 492
    move-object v1, v0

    .line 493
    :try_start_22
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 494
    .line 495
    .line 496
    :cond_11
    :goto_18
    throw v3
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_e

    .line 497
    :goto_19
    :try_start_23
    throw v1
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_12

    .line 498
    :catchall_12
    move-exception v0

    .line 499
    move-object v2, v0

    .line 500
    if-eqz v14, :cond_12

    .line 501
    .line 502
    :try_start_24
    invoke-virtual {v14}, LLb/o0;->close()V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_13

    .line 503
    .line 504
    .line 505
    goto :goto_1a

    .line 506
    :catchall_13
    move-exception v0

    .line 507
    move-object v3, v0

    .line 508
    :try_start_25
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 509
    .line 510
    .line 511
    :cond_12
    :goto_1a
    throw v2
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_f

    .line 512
    :catchall_14
    move-exception v0

    .line 513
    move-object v15, v5

    .line 514
    move-object v11, v6

    .line 515
    move-object/from16 p2, v7

    .line 516
    .line 517
    goto :goto_13

    .line 518
    :goto_1b
    :try_start_26
    throw v1
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_15

    .line 519
    :catchall_15
    move-exception v0

    .line 520
    move-object v2, v0

    .line 521
    if-eqz v13, :cond_13

    .line 522
    .line 523
    :try_start_27
    invoke-interface {v13}, Ldb/H;->close()V
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_16

    .line 524
    .line 525
    .line 526
    goto :goto_1c

    .line 527
    :catchall_16
    move-exception v0

    .line 528
    move-object v3, v0

    .line 529
    :try_start_28
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 530
    .line 531
    .line 532
    :cond_13
    :goto_1c
    throw v2

    .line 533
    :catch_2
    move-exception v0

    .line 534
    move-object v15, v5

    .line 535
    move-object v11, v6

    .line 536
    move-object/from16 p2, v7

    .line 537
    .line 538
    goto :goto_15

    .line 539
    :cond_14
    move-object v15, v5

    .line 540
    move-object v11, v6

    .line 541
    move-object/from16 p2, v7

    .line 542
    .line 543
    iget-object v0, v8, LLb/k0;->a:Ldb/d;

    .line 544
    .line 545
    invoke-interface {v0}, Ldb/d;->j()Ldb/J;

    .line 546
    .line 547
    .line 548
    move-result-object v13

    .line 549
    iget-object v14, v8, LLb/k0;->a:Ldb/d;

    .line 550
    .line 551
    invoke-virtual/range {p1 .. p1}, LLb/d0;->getPort()I

    .line 552
    .line 553
    .line 554
    move-result v16

    .line 555
    invoke-virtual/range {p1 .. p1}, LLb/d0;->m()Z

    .line 556
    .line 557
    .line 558
    move-result v18
    :try_end_28
    .catch Ljava/io/IOException; {:try_start_28 .. :try_end_28} :catch_1
    .catchall {:try_start_28 .. :try_end_28} :catchall_3

    .line 559
    const/16 v17, 0x0

    .line 560
    .line 561
    move-object v7, v15

    .line 562
    move-object/from16 v15, p2

    .line 563
    .line 564
    :try_start_29
    invoke-interface/range {v13 .. v18}, Ldb/J;->h(Ldb/d;Ljava/lang/String;IZZ)Ldb/I;

    .line 565
    .line 566
    .line 567
    move-result-object v0

    .line 568
    const-class v1, LLb/i0;

    .line 569
    .line 570
    invoke-interface {v0, v1}, Ldb/I;->a(Ljava/lang/Class;)Ldb/I;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    move-object v13, v0

    .line 575
    check-cast v13, LLb/i0;
    :try_end_29
    .catch Ljava/io/IOException; {:try_start_29 .. :try_end_29} :catch_4
    .catchall {:try_start_29 .. :try_end_29} :catchall_3

    .line 576
    .line 577
    :try_start_2a
    iget-object v0, v8, LLb/k0;->a:Ldb/d;
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_23

    .line 578
    .line 579
    move-object/from16 v14, p2

    .line 580
    .line 581
    :try_start_2b
    invoke-interface {v13, v0, v14, v11}, LLb/i0;->W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    const-class v1, LLb/g0;

    .line 586
    .line 587
    invoke-interface {v0, v1}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    move-object v15, v0

    .line 592
    check-cast v15, LLb/g0;
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_22

    .line 593
    .line 594
    const/4 v6, 0x0

    .line 595
    :try_start_2c
    invoke-interface {v15, v7, v6}, LLb/g0;->Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    const-class v1, LLb/o0;

    .line 600
    .line 601
    invoke-interface {v0, v1}, Ldb/K;->a(Ljava/lang/Class;)Ldb/K;

    .line 602
    .line 603
    .line 604
    move-result-object v0

    .line 605
    move-object/from16 v16, v0

    .line 606
    .line 607
    check-cast v16, LLb/o0;
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_1f

    .line 608
    .line 609
    move-object/from16 v1, p0

    .line 610
    .line 611
    move-object/from16 v2, p1

    .line 612
    .line 613
    move-object v3, v14

    .line 614
    move-object v4, v7

    .line 615
    move-object v5, v13

    .line 616
    move-object/from16 v17, v6

    .line 617
    .line 618
    move-object/from16 v6, v16

    .line 619
    .line 620
    move-object/from16 v18, v7

    .line 621
    .line 622
    move-object v7, v12

    .line 623
    :try_start_2d
    invoke-virtual/range {v1 .. v7}, LLb/k0;->f(LLb/d0;Ljava/lang/String;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;)LLb/o0;

    .line 624
    .line 625
    .line 626
    move-result-object v1
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_18

    .line 627
    if-eqz v12, :cond_15

    .line 628
    .line 629
    :try_start_2e
    invoke-virtual {v1, v12}, LLb/o0;->i0(Ldb/l;)V

    .line 630
    .line 631
    .line 632
    if-eq v12, v10, :cond_15

    .line 633
    .line 634
    const-class v0, Lmb/b;

    .line 635
    .line 636
    invoke-interface {v12, v0}, Ldb/l;->a(Ljava/lang/Class;)Ldb/l;

    .line 637
    .line 638
    .line 639
    move-result-object v0

    .line 640
    check-cast v0, Lmb/b;

    .line 641
    .line 642
    invoke-interface {v0}, Lmb/b;->g()V

    .line 643
    .line 644
    .line 645
    goto :goto_1d

    .line 646
    :catchall_17
    move-exception v0

    .line 647
    move-object v2, v0

    .line 648
    goto :goto_22

    .line 649
    :cond_15
    :goto_1d
    invoke-virtual {v8, v1}, LLb/k0;->D(LLb/o0;)V

    .line 650
    .line 651
    .line 652
    new-instance v0, LLb/m0;

    .line 653
    .line 654
    invoke-direct {v0, v9, v8}, LLb/m0;-><init>(LLb/d0;LLb/k0;)V
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_17

    .line 655
    .line 656
    .line 657
    if-eqz v1, :cond_16

    .line 658
    .line 659
    :try_start_2f
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_18

    .line 660
    .line 661
    .line 662
    goto :goto_1e

    .line 663
    :catchall_18
    move-exception v0

    .line 664
    move-object v1, v0

    .line 665
    goto :goto_24

    .line 666
    :cond_16
    :goto_1e
    if-eqz v16, :cond_17

    .line 667
    .line 668
    :try_start_30
    invoke-virtual/range {v16 .. v16}, LLb/o0;->close()V
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_19

    .line 669
    .line 670
    .line 671
    goto :goto_20

    .line 672
    :catchall_19
    move-exception v0

    .line 673
    :goto_1f
    move-object v1, v0

    .line 674
    goto :goto_26

    .line 675
    :cond_17
    :goto_20
    :try_start_31
    invoke-interface {v15}, Ldb/H;->close()V
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_1a

    .line 676
    .line 677
    .line 678
    :try_start_32
    invoke-interface {v13}, Ldb/I;->close()V
    :try_end_32
    .catch Ljava/io/IOException; {:try_start_32 .. :try_end_32} :catch_3
    .catchall {:try_start_32 .. :try_end_32} :catchall_3

    .line 679
    .line 680
    .line 681
    monitor-exit p0

    .line 682
    return-object v0

    .line 683
    :catch_3
    move-exception v0

    .line 684
    goto/16 :goto_2b

    .line 685
    .line 686
    :catchall_1a
    move-exception v0

    .line 687
    :goto_21
    move-object v1, v0

    .line 688
    goto :goto_29

    .line 689
    :goto_22
    :try_start_33
    throw v2
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_1b

    .line 690
    :catchall_1b
    move-exception v0

    .line 691
    move-object v3, v0

    .line 692
    if-eqz v1, :cond_18

    .line 693
    .line 694
    :try_start_34
    invoke-virtual {v1}, LLb/o0;->close()V
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_1c

    .line 695
    .line 696
    .line 697
    goto :goto_23

    .line 698
    :catchall_1c
    move-exception v0

    .line 699
    move-object v1, v0

    .line 700
    :try_start_35
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 701
    .line 702
    .line 703
    :cond_18
    :goto_23
    throw v3
    :try_end_35
    .catchall {:try_start_35 .. :try_end_35} :catchall_18

    .line 704
    :goto_24
    :try_start_36
    throw v1
    :try_end_36
    .catchall {:try_start_36 .. :try_end_36} :catchall_1d

    .line 705
    :catchall_1d
    move-exception v0

    .line 706
    move-object v2, v0

    .line 707
    if-eqz v16, :cond_19

    .line 708
    .line 709
    :try_start_37
    invoke-virtual/range {v16 .. v16}, LLb/o0;->close()V
    :try_end_37
    .catchall {:try_start_37 .. :try_end_37} :catchall_1e

    .line 710
    .line 711
    .line 712
    goto :goto_25

    .line 713
    :catchall_1e
    move-exception v0

    .line 714
    move-object v3, v0

    .line 715
    :try_start_38
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 716
    .line 717
    .line 718
    :cond_19
    :goto_25
    throw v2
    :try_end_38
    .catchall {:try_start_38 .. :try_end_38} :catchall_19

    .line 719
    :catchall_1f
    move-exception v0

    .line 720
    move-object/from16 v17, v6

    .line 721
    .line 722
    move-object/from16 v18, v7

    .line 723
    .line 724
    goto :goto_1f

    .line 725
    :goto_26
    :try_start_39
    throw v1
    :try_end_39
    .catchall {:try_start_39 .. :try_end_39} :catchall_20

    .line 726
    :catchall_20
    move-exception v0

    .line 727
    move-object v2, v0

    .line 728
    if-eqz v15, :cond_1a

    .line 729
    .line 730
    :try_start_3a
    invoke-interface {v15}, Ldb/H;->close()V
    :try_end_3a
    .catchall {:try_start_3a .. :try_end_3a} :catchall_21

    .line 731
    .line 732
    .line 733
    goto :goto_27

    .line 734
    :catchall_21
    move-exception v0

    .line 735
    move-object v3, v0

    .line 736
    :try_start_3b
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 737
    .line 738
    .line 739
    :cond_1a
    :goto_27
    throw v2
    :try_end_3b
    .catchall {:try_start_3b .. :try_end_3b} :catchall_1a

    .line 740
    :catchall_22
    move-exception v0

    .line 741
    :goto_28
    move-object/from16 v18, v7

    .line 742
    .line 743
    const/16 v17, 0x0

    .line 744
    .line 745
    goto :goto_21

    .line 746
    :catchall_23
    move-exception v0

    .line 747
    move-object/from16 v14, p2

    .line 748
    .line 749
    goto :goto_28

    .line 750
    :goto_29
    :try_start_3c
    throw v1
    :try_end_3c
    .catchall {:try_start_3c .. :try_end_3c} :catchall_24

    .line 751
    :catchall_24
    move-exception v0

    .line 752
    move-object v2, v0

    .line 753
    if-eqz v13, :cond_1b

    .line 754
    .line 755
    :try_start_3d
    invoke-interface {v13}, Ldb/I;->close()V
    :try_end_3d
    .catchall {:try_start_3d .. :try_end_3d} :catchall_25

    .line 756
    .line 757
    .line 758
    goto :goto_2a

    .line 759
    :catchall_25
    move-exception v0

    .line 760
    move-object v3, v0

    .line 761
    :try_start_3e
    invoke-virtual {v1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 762
    .line 763
    .line 764
    :cond_1b
    :goto_2a
    throw v2
    :try_end_3e
    .catch Ljava/io/IOException; {:try_start_3e .. :try_end_3e} :catch_3
    .catchall {:try_start_3e .. :try_end_3e} :catchall_3

    .line 765
    :catch_4
    move-exception v0

    .line 766
    move-object/from16 v14, p2

    .line 767
    .line 768
    move-object/from16 v18, v7

    .line 769
    .line 770
    goto/16 :goto_16

    .line 771
    .line 772
    :goto_2b
    :try_start_3f
    sget-object v1, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 773
    .line 774
    const-string v2, "Referral failed, trying next"

    .line 775
    .line 776
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 777
    .line 778
    .line 779
    if-eqz v12, :cond_1c

    .line 780
    .line 781
    invoke-interface {v12}, Ldb/l;->next()Ldb/l;

    .line 782
    .line 783
    .line 784
    move-result-object v12

    .line 785
    :cond_1c
    if-eq v12, v10, :cond_1d

    .line 786
    .line 787
    move-object v1, v11

    .line 788
    move-object v0, v14

    .line 789
    move-object/from16 v11, v17

    .line 790
    .line 791
    move-object/from16 v3, v18

    .line 792
    .line 793
    goto/16 :goto_e

    .line 794
    .line 795
    :cond_1d
    throw v0
    :try_end_3f
    .catchall {:try_start_3f .. :try_end_3f} :catchall_3

    .line 796
    :goto_2c
    monitor-exit p0

    .line 797
    throw v0
.end method

.method public final f(LLb/d0;Ljava/lang/String;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;)LLb/o0;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-interface {p4}, LLb/i0;->n1()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, LLb/d0;->j()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, LLb/k0;->a:Ldb/d;

    .line 22
    .line 23
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-interface {v1}, Ldb/i;->h()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    .line 37
    .line 38
    const-string v2, "Signatures for file enabled but not required "

    .line 39
    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    if-eqz p6, :cond_1

    .line 54
    .line 55
    invoke-virtual {p5}, LLb/o0;->H()V

    .line 56
    .line 57
    .line 58
    :cond_1
    :try_start_0
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_2

    .line 63
    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v2, "doConnect: "

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    invoke-interface {v0, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catch_0
    move-exception p2

    .line 86
    move-object v6, p2

    .line 87
    goto :goto_1

    .line 88
    :cond_2
    :goto_0
    const/4 p2, 0x0

    .line 89
    invoke-virtual {p5, p2, p2}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p5}, LLb/o0;->c()LLb/o0;

    .line 93
    .line 94
    .line 95
    move-result-object p1
    :try_end_0
    .catch LLb/K; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    return-object p1

    .line 97
    :goto_1
    sget-object p2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 98
    .line 99
    const-string v0, "Authentication failed"

    .line 100
    .line 101
    invoke-interface {p2, v0, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    move-object v0, p0

    .line 105
    move-object v1, p1

    .line 106
    move-object v2, p3

    .line 107
    move-object v3, p4

    .line 108
    move-object v4, p5

    .line 109
    move-object v5, p6

    .line 110
    invoke-virtual/range {v0 .. v6}, LLb/k0;->y(LLb/d0;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;LLb/K;)LLb/o0;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1
.end method

.method public g(LLb/d0;)LLb/m0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const-string v0, "Failed to connect to server"

    .line 2
    .line 3
    :try_start_0
    invoke-virtual {p0, p1}, LLb/k0;->c(LLb/d0;)LLb/m0;

    .line 4
    .line 5
    .line 6
    move-result-object p1
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    return-object p1

    .line 8
    :catch_0
    move-exception p1

    .line 9
    new-instance v1, LLb/O;

    .line 10
    .line 11
    invoke-direct {v1, v0, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    throw v1

    .line 15
    :catch_1
    move-exception p1

    .line 16
    throw p1

    .line 17
    :catch_2
    move-exception p1

    .line 18
    new-instance v1, LLb/O;

    .line 19
    .line 20
    invoke-direct {v1, v0, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    throw v1
.end method

.method public declared-synchronized j(Z)V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->o()LLb/f0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_6

    .line 16
    :cond_0
    :goto_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :cond_1
    :try_start_1
    invoke-virtual {v0}, LLb/f0;->s()LLb/h0;

    .line 19
    .line 20
    .line 21
    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 22
    :try_start_2
    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 23
    :try_start_3
    invoke-virtual {p0}, LLb/k0;->r()LLb/o0;

    .line 24
    .line 25
    .line 26
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 27
    if-eqz v2, :cond_2

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v4, 0x0

    .line 31
    const/4 v5, 0x0

    .line 32
    :try_start_4
    invoke-virtual {v2, p1, v3}, LLb/o0;->y0(ZZ)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 33
    .line 34
    .line 35
    :try_start_5
    iput-object v5, p0, LLb/k0;->c:LLb/o0;

    .line 36
    .line 37
    iput-boolean v4, p0, LLb/k0;->d:Z

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catchall_1
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :catchall_2
    move-exception p1

    .line 43
    iput-object v5, p0, LLb/k0;->c:LLb/o0;

    .line 44
    .line 45
    iput-boolean v4, p0, LLb/k0;->d:Z

    .line 46
    .line 47
    throw p1

    .line 48
    :cond_2
    iget-object v2, p0, LLb/k0;->b:LLb/k0;

    .line 49
    .line 50
    invoke-virtual {v2, p1}, LLb/k0;->j(Z)V

    .line 51
    .line 52
    .line 53
    :goto_1
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 54
    :try_start_6
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 55
    .line 56
    .line 57
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 58
    .line 59
    .line 60
    monitor-exit p0

    .line 61
    return-void

    .line 62
    :catchall_3
    move-exception p1

    .line 63
    goto :goto_4

    .line 64
    :goto_2
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 65
    :try_start_9
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 66
    :catchall_4
    move-exception p1

    .line 67
    :try_start_a
    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 68
    :catchall_5
    move-exception v2

    .line 69
    if-eqz v1, :cond_3

    .line 70
    .line 71
    :try_start_b
    invoke-virtual {v1}, LOb/f;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catchall_6
    move-exception v1

    .line 76
    :try_start_c
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :cond_3
    :goto_3
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 80
    :goto_4
    :try_start_d
    throw p1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 81
    :catchall_7
    move-exception v1

    .line 82
    :try_start_e
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    .line 83
    .line 84
    .line 85
    goto :goto_5

    .line 86
    :catchall_8
    move-exception v0

    .line 87
    :try_start_f
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    :goto_5
    throw v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_0

    .line 91
    :goto_6
    monitor-exit p0

    .line 92
    throw p1
.end method

.method public k(LLb/d0;)Ldb/G;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, LLb/k0;->l(LLb/d0;Llb/g;)Ldb/G;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public l(LLb/d0;Llb/g;)Ldb/G;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lqb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    iget-object v1, p0, LLb/k0;->a:Ldb/d;

    .line 8
    .line 9
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ldb/i;->t()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x1

    .line 18
    add-int/2addr v1, v2

    .line 19
    if-ge v0, v1, :cond_5

    .line 20
    .line 21
    :try_start_0
    invoke-virtual {p0, p1, p2}, LLb/k0;->x(LLb/d0;Llb/g;)Ldb/G;

    .line 22
    .line 23
    .line 24
    move-result-object p1
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    return-object p1

    .line 26
    :catch_0
    move-exception v1

    .line 27
    invoke-virtual {v1}, LLb/O;->c()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    const v4, -0x3ffffddb    # -2.000131f

    .line 32
    .line 33
    .line 34
    if-eq v3, v4, :cond_2

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    instance-of v3, v3, LOb/g;

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    throw v1

    .line 46
    :cond_2
    :goto_1
    sget-object v3, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 47
    .line 48
    const-string v4, "resolveDfs"

    .line 49
    .line 50
    invoke-interface {v3, v4, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 62
    .line 63
    .line 64
    const-string v5, "Retrying ("

    .line 65
    .line 66
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    const-string v5, ") resolveDfs: "

    .line 73
    .line 74
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    const-string v1, "Disconnecting tree on DFS retry"

    .line 88
    .line 89
    invoke-interface {v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v2}, LLb/k0;->j(Z)V

    .line 93
    .line 94
    .line 95
    :try_start_1
    sget-object v1, LLb/k0;->j:Ljava/util/Random;

    .line 96
    .line 97
    const/16 v2, 0x1388

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    add-int/lit16 v1, v1, 0x1f4

    .line 104
    .line 105
    int-to-long v1, v1

    .line 106
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :catch_1
    move-exception v1

    .line 111
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 112
    .line 113
    invoke-interface {v2, v4, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    :goto_2
    invoke-virtual {p0, p1}, LLb/k0;->g(LLb/d0;)LLb/m0;

    .line 117
    .line 118
    .line 119
    move-result-object v1

    .line 120
    if-eqz v1, :cond_4

    .line 121
    .line 122
    invoke-interface {v1}, Ldb/L;->close()V

    .line 123
    .line 124
    .line 125
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_5
    return-object p1
.end method

.method public m()Ldb/i;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/k0;->a:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/o0;->k()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, LLb/o0;->close()V

    .line 10
    .line 11
    .line 12
    return-object v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    :catchall_1
    move-exception v2

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_2
    move-exception v0

    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    :goto_0
    throw v2
.end method

.method public o()LLb/f0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/k0;->r()LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LLb/o0;->j()LLb/f0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return-object v0
.end method

.method public final declared-synchronized p()LLb/o0;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/k0;->c:LLb/o0;

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, LLb/o0;->e(Z)LLb/o0;

    .line 8
    .line 9
    .line 10
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    .line 12
    return-object v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    :try_start_1
    iget-object v1, p0, LLb/k0;->b:LLb/k0;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, LLb/k0;->p()LLb/o0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, LLb/k0;->c:LLb/o0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return-object v0

    .line 27
    :cond_1
    monitor-exit p0

    .line 28
    return-object v0

    .line 29
    :goto_0
    monitor-exit p0

    .line 30
    throw v0
.end method

.method public q()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/k0;->r()LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-wide/16 v0, -0x1

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    invoke-virtual {v0}, LLb/o0;->p()J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final declared-synchronized r()LLb/o0;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/k0;->c:LLb/o0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-object v0

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, LLb/k0;->b:LLb/k0;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, LLb/k0;->r()LLb/o0;

    .line 13
    .line 14
    .line 15
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    monitor-exit p0

    .line 17
    return-object v0

    .line 18
    :catchall_0
    move-exception v0

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    monitor-exit p0

    .line 21
    const/4 v0, 0x0

    .line 22
    return-object v0

    .line 23
    :goto_0
    monitor-exit p0

    .line 24
    throw v0
.end method

.method public s()I
    .locals 3

    .line 1
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/o0;->V0()I

    .line 6
    .line 7
    .line 8
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, LLb/o0;->close()V

    .line 10
    .line 11
    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v1

    .line 14
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    :catchall_1
    move-exception v2

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_2
    move-exception v0

    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    :goto_0
    throw v2
.end method

.method public t(I)Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/k0;->o()LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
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
    invoke-virtual {v1, p1}, LLb/h0;->r(I)Z

    .line 12
    .line 13
    .line 14
    move-result p1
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
    return p1

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :catchall_1
    move-exception p1

    .line 25
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 26
    :catchall_2
    move-exception v2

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
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    :goto_0
    throw v2

    .line 38
    :cond_1
    new-instance p1, LLb/O;

    .line 39
    .line 40
    const-string v1, "Not connected"

    .line 41
    .line 42
    invoke-direct {p1, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 46
    :goto_1
    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 47
    :catchall_4
    move-exception v1

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    :try_start_7
    invoke-virtual {v0}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :catchall_5
    move-exception v0

    .line 55
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_2
    throw v1
.end method

.method public declared-synchronized u()Z
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->r()LLb/o0;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, LLb/o0;->isConnected()Z

    .line 9
    .line 10
    .line 11
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :goto_1
    monitor-exit p0

    .line 22
    throw v0
.end method

.method public v(LLb/k0;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {p1}, LLb/k0;->p()LLb/o0;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1}, LLb/o0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, LLb/o0;->close()V

    .line 25
    .line 26
    .line 27
    :cond_2
    return v1

    .line 28
    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    :catchall_1
    move-exception v1

    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 33
    .line 34
    .line 35
    goto :goto_3

    .line 36
    :catchall_2
    move-exception v0

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    :cond_3
    :goto_3
    throw v1
.end method

.method public w()V
    .locals 6

    .line 1
    iget-object v0, p0, LLb/k0;->h:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "Release tree connection "

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v4, " "

    .line 29
    .line 30
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    cmp-long v5, v0, v3

    .line 46
    .line 47
    if-nez v5, :cond_6

    .line 48
    .line 49
    monitor-enter p0

    .line 50
    :try_start_0
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 51
    .line 52
    .line 53
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 54
    :try_start_1
    iget-boolean v1, p0, LLb/k0;->d:Z

    .line 55
    .line 56
    const/4 v3, 0x0

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v4, "Tree connection no longer in use, release tree "

    .line 73
    .line 74
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-interface {v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :catchall_0
    move-exception v1

    .line 89
    goto :goto_4

    .line 90
    :cond_1
    :goto_0
    iput-boolean v3, p0, LLb/k0;->d:Z

    .line 91
    .line 92
    invoke-virtual {v0}, LLb/o0;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    .line 94
    .line 95
    :cond_2
    if-eqz v0, :cond_3

    .line 96
    .line 97
    :try_start_2
    invoke-virtual {v0}, LLb/o0;->close()V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    goto :goto_6

    .line 103
    :cond_3
    :goto_1
    iget-object v0, p0, LLb/k0;->b:LLb/k0;

    .line 104
    .line 105
    if-eqz v0, :cond_4

    .line 106
    .line 107
    iget-boolean v0, p0, LLb/k0;->e:Z

    .line 108
    .line 109
    if-eqz v0, :cond_4

    .line 110
    .line 111
    iput-boolean v3, p0, LLb/k0;->e:Z

    .line 112
    .line 113
    iget-object v0, p0, LLb/k0;->b:LLb/k0;

    .line 114
    .line 115
    invoke-virtual {v0}, LLb/k0;->w()V

    .line 116
    .line 117
    .line 118
    :cond_4
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 119
    iget-object v0, p0, LLb/k0;->f:LLb/i0;

    .line 120
    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    monitor-enter p0

    .line 124
    :try_start_3
    const-string v1, "Disconnecting exclusive transport"

    .line 125
    .line 126
    invoke-interface {v2, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    iput-object v1, p0, LLb/k0;->f:LLb/i0;

    .line 131
    .line 132
    iput-object v1, p0, LLb/k0;->c:LLb/o0;

    .line 133
    .line 134
    iput-boolean v3, p0, LLb/k0;->d:Z

    .line 135
    .line 136
    invoke-interface {v0}, Ldb/I;->close()V

    .line 137
    .line 138
    .line 139
    invoke-interface {v0, v3, v3}, LLb/i0;->J0(ZZ)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :catchall_2
    move-exception v0

    .line 144
    goto :goto_3

    .line 145
    :catch_0
    move-exception v0

    .line 146
    :try_start_4
    sget-object v1, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 147
    .line 148
    const-string v2, "Failed to close exclusive transport"

    .line 149
    .line 150
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :goto_2
    monitor-exit p0

    .line 154
    goto :goto_7

    .line 155
    :goto_3
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 156
    throw v0

    .line 157
    :goto_4
    :try_start_5
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 158
    :catchall_3
    move-exception v2

    .line 159
    if-eqz v0, :cond_5

    .line 160
    .line 161
    :try_start_6
    invoke-virtual {v0}, LLb/o0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 162
    .line 163
    .line 164
    goto :goto_5

    .line 165
    :catchall_4
    move-exception v0

    .line 166
    :try_start_7
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    :goto_5
    throw v2

    .line 170
    :goto_6
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 171
    throw v0

    .line 172
    :cond_6
    if-ltz v5, :cond_8

    .line 173
    .line 174
    :cond_7
    :goto_7
    return-void

    .line 175
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 176
    .line 177
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 178
    .line 179
    .line 180
    const-string v1, "Usage count dropped below zero "

    .line 181
    .line 182
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    new-instance v0, Ldb/x;

    .line 196
    .line 197
    const-string v1, "Usage count dropped below zero"

    .line 198
    .line 199
    invoke-direct {v0, v1}, Ldb/x;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0
.end method

.method public final x(LLb/d0;Llb/g;)Ldb/G;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/k0;->g(LLb/d0;)LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, LLb/m0;->e()LLb/f0;

    .line 6
    .line 7
    .line 8
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    :try_start_1
    invoke-virtual {v1}, LLb/f0;->s()LLb/h0;

    .line 10
    .line 11
    .line 12
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 13
    :try_start_2
    invoke-virtual {p0}, LLb/k0;->p()LLb/o0;

    .line 14
    .line 15
    .line 16
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 17
    :try_start_3
    invoke-virtual {v2}, LLb/h0;->S2()Z

    .line 18
    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    invoke-interface {p2}, Llb/g;->getPath()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    goto :goto_0

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto/16 :goto_6

    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, LLb/d0;->k()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    :goto_0
    if-eqz p2, :cond_1

    .line 35
    .line 36
    invoke-interface {p2}, Llb/g;->F()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    const/16 v6, 0x5c

    .line 47
    .line 48
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, LLb/d0;->getServer()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v7

    .line 55
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, LLb/d0;->b()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, LLb/d0;->k()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v6

    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    :goto_1
    invoke-virtual {v3}, LLb/o0;->C()Z

    .line 80
    .line 81
    .line 82
    move-result v6
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 83
    const-string v7, "Not in DFS"

    .line 84
    .line 85
    if-nez v6, :cond_2

    .line 86
    .line 87
    :try_start_4
    invoke-virtual {v3}, LLb/o0;->D()Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-nez v6, :cond_6

    .line 92
    .line 93
    :cond_2
    invoke-virtual {v3}, LLb/o0;->C()Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-eqz v6, :cond_12

    .line 98
    .line 99
    invoke-virtual {v3}, LLb/o0;->s()Ldb/l;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    if-eqz v6, :cond_5

    .line 104
    .line 105
    sget-object v7, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 106
    .line 107
    invoke-interface {v7}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-eqz v8, :cond_3

    .line 112
    .line 113
    const-string v8, "Need to adjust request path %s (full: %s) -> %s"

    .line 114
    .line 115
    const/4 v9, 0x3

    .line 116
    new-array v9, v9, [Ljava/lang/Object;

    .line 117
    .line 118
    const/4 v10, 0x0

    .line 119
    aput-object v4, v9, v10

    .line 120
    .line 121
    const/4 v10, 0x1

    .line 122
    aput-object v5, v9, v10

    .line 123
    .line 124
    const/4 v5, 0x2

    .line 125
    aput-object v6, v9, v5

    .line 126
    .line 127
    invoke-static {v8, v9}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v5

    .line 131
    invoke-interface {v7, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    :cond_3
    invoke-virtual {p1, v6, v4}, LLb/d0;->e(Ldb/l;Ljava/lang/String;)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-eqz p2, :cond_4

    .line 139
    .line 140
    invoke-interface {p2, v4}, Llb/g;->setPath(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 141
    .line 142
    .line 143
    :cond_4
    :try_start_5
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 144
    .line 145
    .line 146
    :try_start_6
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 147
    .line 148
    .line 149
    :try_start_7
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 150
    .line 151
    .line 152
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 153
    .line 154
    .line 155
    return-object p1

    .line 156
    :catchall_1
    move-exception p1

    .line 157
    goto/16 :goto_c

    .line 158
    .line 159
    :catchall_2
    move-exception p1

    .line 160
    goto/16 :goto_a

    .line 161
    .line 162
    :catchall_3
    move-exception p1

    .line 163
    goto/16 :goto_8

    .line 164
    .line 165
    :cond_5
    :try_start_8
    sget-object v6, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 166
    .line 167
    const-string v8, "No tree referral but in DFS"

    .line 168
    .line 169
    invoke-interface {v6, v8}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_6
    if-eqz p2, :cond_7

    .line 173
    .line 174
    invoke-virtual {v1}, LLb/f0;->m()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v1}, LLb/f0;->p()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v8

    .line 182
    invoke-interface {p2, v6, v8, v5}, Llb/g;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    :cond_7
    iget-object v6, p0, LLb/k0;->a:Ldb/d;

    .line 186
    .line 187
    invoke-interface {v6}, Ldb/d;->i()Ldb/m;

    .line 188
    .line 189
    .line 190
    move-result-object v6

    .line 191
    iget-object v8, p0, LLb/k0;->a:Ldb/d;

    .line 192
    .line 193
    invoke-virtual {p1}, LLb/d0;->getServer()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v9

    .line 197
    invoke-virtual {p1}, LLb/d0;->b()Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object v10

    .line 201
    invoke-virtual {p1}, LLb/d0;->k()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v11

    .line 205
    invoke-interface {v6, v8, v9, v10, v11}, Ldb/m;->c(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ldb/l;

    .line 206
    .line 207
    .line 208
    move-result-object v6

    .line 209
    if-eqz v6, :cond_f

    .line 210
    .line 211
    sget-object v7, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 212
    .line 213
    invoke-interface {v7}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    if-eqz v8, :cond_8

    .line 218
    .line 219
    new-instance v8, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    const-string v9, "Resolved "

    .line 225
    .line 226
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    const-string v5, " -> "

    .line 233
    .line 234
    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 235
    .line 236
    .line 237
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    invoke-interface {v7, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    :cond_8
    invoke-virtual {p1, v6, v4}, LLb/d0;->e(Ldb/l;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v4

    .line 251
    if-eqz p2, :cond_9

    .line 252
    .line 253
    invoke-interface {p2, v4}, Llb/g;->setPath(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    :cond_9
    invoke-virtual {v3}, LLb/o0;->k()Ljava/lang/String;

    .line 257
    .line 258
    .line 259
    move-result-object p2

    .line 260
    invoke-interface {v6}, Ldb/l;->b()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result p2

    .line 268
    if-nez p2, :cond_e

    .line 269
    .line 270
    move-object p2, v6

    .line 271
    :goto_2
    sget-object v4, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 272
    .line 273
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 274
    .line 275
    .line 276
    move-result v5

    .line 277
    if-eqz v5, :cond_a

    .line 278
    .line 279
    new-instance v5, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 282
    .line 283
    .line 284
    const-string v7, "Need to switch tree for "

    .line 285
    .line 286
    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 297
    .line 298
    .line 299
    :cond_a
    :try_start_9
    invoke-virtual {v1}, LLb/f0;->p()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {p0, p1, v5, p2}, LLb/k0;->e(LLb/d0;Ljava/lang/String;Ldb/l;)LLb/m0;

    .line 304
    .line 305
    .line 306
    move-result-object v5
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 307
    :try_start_a
    const-string v7, "Switched tree"

    .line 308
    .line 309
    invoke-interface {v4, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 310
    .line 311
    .line 312
    if-eqz v5, :cond_b

    .line 313
    .line 314
    :try_start_b
    invoke-virtual {v5}, LLb/m0;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 315
    .line 316
    .line 317
    goto :goto_3

    .line 318
    :catch_0
    move-exception v4

    .line 319
    goto :goto_5

    .line 320
    :cond_b
    :goto_3
    :try_start_c
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 321
    .line 322
    .line 323
    :try_start_d
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 324
    .line 325
    .line 326
    :try_start_e
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 330
    .line 331
    .line 332
    return-object p1

    .line 333
    :catchall_4
    move-exception v4

    .line 334
    :try_start_f
    throw v4
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 335
    :catchall_5
    move-exception v7

    .line 336
    if-eqz v5, :cond_c

    .line 337
    .line 338
    :try_start_10
    invoke-virtual {v5}, LLb/m0;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_6

    .line 339
    .line 340
    .line 341
    goto :goto_4

    .line 342
    :catchall_6
    move-exception v5

    .line 343
    :try_start_11
    invoke-virtual {v4, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 344
    .line 345
    .line 346
    :cond_c
    :goto_4
    throw v7
    :try_end_11
    .catch Ljava/io/IOException; {:try_start_11 .. :try_end_11} :catch_0
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    .line 347
    :goto_5
    :try_start_12
    sget-object v5, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 348
    .line 349
    const-string v7, "Failed to connect tree"

    .line 350
    .line 351
    invoke-interface {v5, v7, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 352
    .line 353
    .line 354
    invoke-interface {p2}, Ldb/l;->next()Ldb/l;

    .line 355
    .line 356
    .line 357
    move-result-object p2

    .line 358
    if-eq p2, v6, :cond_d

    .line 359
    .line 360
    goto :goto_2

    .line 361
    :cond_d
    new-instance p1, Ldb/e;

    .line 362
    .line 363
    const-string p2, "All referral tree connections failed"

    .line 364
    .line 365
    invoke-direct {p1, p2, v4}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 366
    .line 367
    .line 368
    throw p1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 369
    :cond_e
    :try_start_13
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    .line 370
    .line 371
    .line 372
    :try_start_14
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 373
    .line 374
    .line 375
    :try_start_15
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 379
    .line 380
    .line 381
    return-object p1

    .line 382
    :cond_f
    :try_start_16
    invoke-virtual {v3}, LLb/o0;->C()Z

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    if-eqz v4, :cond_11

    .line 387
    .line 388
    instance-of v4, p2, Ltb/d;

    .line 389
    .line 390
    if-nez v4, :cond_11

    .line 391
    .line 392
    instance-of v4, p2, Lqb/d;

    .line 393
    .line 394
    if-nez v4, :cond_11

    .line 395
    .line 396
    instance-of p2, p2, Lqb/h;

    .line 397
    .line 398
    if-nez p2, :cond_11

    .line 399
    .line 400
    sget-object p1, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 401
    .line 402
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 403
    .line 404
    .line 405
    move-result p2

    .line 406
    if-eqz p2, :cond_10

    .line 407
    .line 408
    new-instance p2, Ljava/lang/StringBuilder;

    .line 409
    .line 410
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 411
    .line 412
    .line 413
    const-string v4, "No referral available for  "

    .line 414
    .line 415
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 416
    .line 417
    .line 418
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    :cond_10
    new-instance p1, Ldb/e;

    .line 429
    .line 430
    new-instance p2, Ljava/lang/StringBuilder;

    .line 431
    .line 432
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 433
    .line 434
    .line 435
    const-string v4, "No referral but in domain DFS "

    .line 436
    .line 437
    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    .line 439
    .line 440
    invoke-virtual {p2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 441
    .line 442
    .line 443
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 444
    .line 445
    .line 446
    move-result-object p2

    .line 447
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    throw p1

    .line 451
    :cond_11
    sget-object p2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 452
    .line 453
    invoke-interface {p2, v7}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_0

    .line 454
    .line 455
    .line 456
    :try_start_17
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_3

    .line 457
    .line 458
    .line 459
    :try_start_18
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_2

    .line 460
    .line 461
    .line 462
    :try_start_19
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    .line 463
    .line 464
    .line 465
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 466
    .line 467
    .line 468
    return-object p1

    .line 469
    :cond_12
    :try_start_1a
    sget-object p2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 470
    .line 471
    invoke-interface {p2, v7}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_0

    .line 472
    .line 473
    .line 474
    :try_start_1b
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_3

    .line 475
    .line 476
    .line 477
    :try_start_1c
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_2

    .line 478
    .line 479
    .line 480
    :try_start_1d
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    .line 481
    .line 482
    .line 483
    invoke-virtual {v0}, LLb/m0;->close()V

    .line 484
    .line 485
    .line 486
    return-object p1

    .line 487
    :goto_6
    :try_start_1e
    throw p1
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_7

    .line 488
    :catchall_7
    move-exception p2

    .line 489
    if-eqz v3, :cond_13

    .line 490
    .line 491
    :try_start_1f
    invoke-virtual {v3}, LLb/o0;->close()V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    .line 492
    .line 493
    .line 494
    goto :goto_7

    .line 495
    :catchall_8
    move-exception v3

    .line 496
    :try_start_20
    invoke-virtual {p1, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 497
    .line 498
    .line 499
    :cond_13
    :goto_7
    throw p2
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_3

    .line 500
    :goto_8
    :try_start_21
    throw p1
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_9

    .line 501
    :catchall_9
    move-exception p2

    .line 502
    if-eqz v2, :cond_14

    .line 503
    .line 504
    :try_start_22
    invoke-virtual {v2}, LOb/f;->close()V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_a

    .line 505
    .line 506
    .line 507
    goto :goto_9

    .line 508
    :catchall_a
    move-exception v2

    .line 509
    :try_start_23
    invoke-virtual {p1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 510
    .line 511
    .line 512
    :cond_14
    :goto_9
    throw p2
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_2

    .line 513
    :goto_a
    :try_start_24
    throw p1
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_b

    .line 514
    :catchall_b
    move-exception p2

    .line 515
    if-eqz v1, :cond_15

    .line 516
    .line 517
    :try_start_25
    invoke-virtual {v1}, LLb/f0;->close()V
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_c

    .line 518
    .line 519
    .line 520
    goto :goto_b

    .line 521
    :catchall_c
    move-exception v1

    .line 522
    :try_start_26
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 523
    .line 524
    .line 525
    :cond_15
    :goto_b
    throw p2
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_1

    .line 526
    :goto_c
    :try_start_27
    throw p1
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_d

    .line 527
    :catchall_d
    move-exception p2

    .line 528
    if-eqz v0, :cond_16

    .line 529
    .line 530
    :try_start_28
    invoke-virtual {v0}, LLb/m0;->close()V
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_e

    .line 531
    .line 532
    .line 533
    goto :goto_d

    .line 534
    :catchall_e
    move-exception v0

    .line 535
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 536
    .line 537
    .line 538
    :cond_16
    :goto_d
    throw p2
.end method

.method public final y(LLb/d0;Ljava/lang/String;LLb/i0;LLb/o0;Ldb/l;LLb/K;)LLb/o0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/K;,
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, LLb/o0;->j()LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object p4

    .line 5
    :try_start_0
    invoke-virtual {p4}, LLb/f0;->g()LLb/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ldb/j;->c()Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    const-class v1, LLb/o0;

    .line 14
    .line 15
    const-class v2, LLb/g0;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    if-nez v0, :cond_5

    .line 19
    .line 20
    :try_start_1
    invoke-virtual {p4}, LLb/f0;->g()LLb/b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ldb/j;->d()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, LLb/k0;->a:Ldb/d;

    .line 33
    .line 34
    invoke-virtual {p1}, LLb/d0;->getURL()Ljava/net/URL;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Ljava/net/URL;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {v0, p1, p6}, Ldb/d;->h(Ljava/lang/String;Ljava/lang/Throwable;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_4

    .line 47
    .line 48
    sget-object p1, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 49
    .line 50
    const-string p6, "Trying to renew credentials after auth error"

    .line 51
    .line 52
    invoke-interface {p1, p6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LLb/k0;->a:Ldb/d;

    .line 56
    .line 57
    invoke-virtual {p4}, LLb/f0;->p()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p6

    .line 61
    invoke-virtual {p4}, LLb/f0;->m()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {p3, p1, p6, v0}, LLb/i0;->W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-interface {p1, v2}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, LLb/g0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 74
    .line 75
    :try_start_2
    invoke-interface {p1, p2, v3}, LLb/g0;->Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-interface {p2, v1}, Ldb/K;->a(Ljava/lang/Class;)Ldb/K;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    check-cast p2, LLb/o0;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 84
    .line 85
    if-eqz p5, :cond_1

    .line 86
    .line 87
    :try_start_3
    invoke-virtual {p2}, LLb/o0;->H()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :catchall_0
    move-exception p3

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    :goto_0
    invoke-virtual {p2, v3, v3}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, LLb/o0;->c()LLb/o0;

    .line 97
    .line 98
    .line 99
    move-result-object p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 100
    :try_start_4
    invoke-virtual {p2}, LLb/o0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 101
    .line 102
    .line 103
    :try_start_5
    invoke-interface {p1}, Ldb/H;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 104
    .line 105
    .line 106
    invoke-virtual {p4}, LLb/f0;->close()V

    .line 107
    .line 108
    .line 109
    return-object p3

    .line 110
    :catchall_1
    move-exception p1

    .line 111
    goto/16 :goto_a

    .line 112
    .line 113
    :catchall_2
    move-exception p2

    .line 114
    goto :goto_3

    .line 115
    :goto_1
    :try_start_6
    throw p3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    :catchall_3
    move-exception p5

    .line 117
    if-eqz p2, :cond_2

    .line 118
    .line 119
    :try_start_7
    invoke-virtual {p2}, LLb/o0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :catchall_4
    move-exception p2

    .line 124
    :try_start_8
    invoke-virtual {p3, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    :cond_2
    :goto_2
    throw p5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 128
    :goto_3
    :try_start_9
    throw p2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 129
    :catchall_5
    move-exception p3

    .line 130
    if-eqz p1, :cond_3

    .line 131
    .line 132
    :try_start_a
    invoke-interface {p1}, Ldb/H;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :catchall_6
    move-exception p1

    .line 137
    :try_start_b
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    :cond_3
    :goto_4
    throw p3

    .line 141
    :cond_4
    throw p6
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 142
    :cond_5
    :goto_5
    :try_start_c
    iget-object p1, p0, LLb/k0;->a:Ldb/d;

    .line 143
    .line 144
    invoke-interface {p1}, Ldb/d;->c()Ldb/d;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-virtual {p4}, LLb/f0;->p()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p5

    .line 152
    invoke-virtual {p4}, LLb/f0;->m()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    invoke-interface {p3, p1, p5, v0}, LLb/i0;->W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-interface {p1, v2}, Ldb/H;->a(Ljava/lang/Class;)Ldb/H;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    check-cast p1, LLb/g0;
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 165
    .line 166
    :try_start_d
    invoke-interface {p1, p2, v3}, LLb/g0;->Z(Ljava/lang/String;Ljava/lang/String;)Ldb/K;

    .line 167
    .line 168
    .line 169
    move-result-object p2

    .line 170
    invoke-interface {p2, v1}, Ldb/K;->a(Ljava/lang/Class;)Ldb/K;

    .line 171
    .line 172
    .line 173
    move-result-object p2

    .line 174
    check-cast p2, LLb/o0;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 175
    .line 176
    :try_start_e
    invoke-virtual {p2, v3, v3}, LLb/o0;->p0(Llb/c;Llb/d;)Llb/d;

    .line 177
    .line 178
    .line 179
    sget-object p3, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 180
    .line 181
    const-string p5, "Anonymous retry succeeded"

    .line 182
    .line 183
    invoke-interface {p3, p5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p2}, LLb/o0;->c()LLb/o0;

    .line 187
    .line 188
    .line 189
    move-result-object p3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    .line 190
    :try_start_f
    invoke-virtual {p2}, LLb/o0;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 191
    .line 192
    .line 193
    :try_start_10
    invoke-interface {p1}, Ldb/H;->close()V
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 194
    .line 195
    .line 196
    invoke-virtual {p4}, LLb/f0;->close()V

    .line 197
    .line 198
    .line 199
    return-object p3

    .line 200
    :catch_0
    move-exception p1

    .line 201
    goto :goto_9

    .line 202
    :catchall_7
    move-exception p2

    .line 203
    goto :goto_7

    .line 204
    :catchall_8
    move-exception p3

    .line 205
    :try_start_11
    throw p3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    .line 206
    :catchall_9
    move-exception p5

    .line 207
    if-eqz p2, :cond_6

    .line 208
    .line 209
    :try_start_12
    invoke-virtual {p2}, LLb/o0;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    .line 210
    .line 211
    .line 212
    goto :goto_6

    .line 213
    :catchall_a
    move-exception p2

    .line 214
    :try_start_13
    invoke-virtual {p3, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 215
    .line 216
    .line 217
    :cond_6
    :goto_6
    throw p5
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_7

    .line 218
    :goto_7
    :try_start_14
    throw p2
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    .line 219
    :catchall_b
    move-exception p3

    .line 220
    if-eqz p1, :cond_7

    .line 221
    .line 222
    :try_start_15
    invoke-interface {p1}, Ldb/H;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_c

    .line 223
    .line 224
    .line 225
    goto :goto_8

    .line 226
    :catchall_c
    move-exception p1

    .line 227
    :try_start_16
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    :cond_7
    :goto_8
    throw p3
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_0
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    .line 231
    :goto_9
    :try_start_17
    sget-object p2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 232
    .line 233
    const-string p3, "Retry also failed"

    .line 234
    .line 235
    invoke-interface {p2, p3, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 236
    .line 237
    .line 238
    throw p6
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    .line 239
    :goto_a
    :try_start_18
    throw p1
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_d

    .line 240
    :catchall_d
    move-exception p2

    .line 241
    if-eqz p4, :cond_8

    .line 242
    .line 243
    :try_start_19
    invoke-virtual {p4}, LLb/f0;->close()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    .line 244
    .line 245
    .line 246
    goto :goto_b

    .line 247
    :catchall_e
    move-exception p3

    .line 248
    invoke-virtual {p1, p3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 249
    .line 250
    .line 251
    :cond_8
    :goto_b
    throw p2
.end method

.method public z(LLb/d0;Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "LLb/d0;",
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
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    const/4 v3, 0x1

    .line 6
    const-string v4, "send"

    .line 7
    .line 8
    instance-of v0, v2, Llb/g;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    move-object v0, v2

    .line 14
    check-cast v0, Llb/g;

    .line 15
    .line 16
    move-object v6, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v6, v5

    .line 19
    :goto_0
    if-eqz v6, :cond_1

    .line 20
    .line 21
    invoke-interface {v6}, Llb/g;->getPath()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v7, v0

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object v7, v5

    .line 28
    :goto_1
    if-eqz v6, :cond_2

    .line 29
    .line 30
    invoke-interface {v6}, Llb/g;->F()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    move-object v8, v0

    .line 35
    goto :goto_2

    .line 36
    :cond_2
    move-object v8, v5

    .line 37
    :goto_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    const-string v9, "\\"

    .line 43
    .line 44
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual/range {p1 .. p1}, LLb/d0;->getServer()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual/range {p1 .. p1}, LLb/d0;->b()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v9

    .line 61
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {p1 .. p1}, LLb/d0;->k()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    iget-object v0, v1, LLb/k0;->a:Ldb/d;

    .line 76
    .line 77
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {v0}, Ldb/i;->t()I

    .line 82
    .line 83
    .line 84
    move-result v10

    .line 85
    move-object v0, v5

    .line 86
    const/4 v11, 0x1

    .line 87
    :goto_3
    if-gt v11, v10, :cond_e

    .line 88
    .line 89
    if-eqz v6, :cond_3

    .line 90
    .line 91
    invoke-interface {v6, v5, v5, v9}, Llb/g;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    :cond_3
    :try_start_0
    invoke-virtual/range {p0 .. p4}, LLb/k0;->B(LLb/d0;Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 95
    .line 96
    .line 97
    move-result-object v0
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    return-object v0

    .line 99
    :catch_0
    move-exception v0

    .line 100
    move-object v12, v0

    .line 101
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 102
    .line 103
    invoke-interface {v0, v4, v12}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    move-object/from16 v13, p4

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :catch_1
    move-exception v0

    .line 110
    move-object v12, v0

    .line 111
    sget-object v0, LLb/B;->c:LLb/B;

    .line 112
    .line 113
    move-object/from16 v13, p4

    .line 114
    .line 115
    invoke-interface {v13, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_d

    .line 120
    .line 121
    invoke-virtual {v12}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    instance-of v0, v0, LOb/g;

    .line 126
    .line 127
    if-nez v0, :cond_4

    .line 128
    .line 129
    invoke-virtual {v12}, LLb/O;->c()I

    .line 130
    .line 131
    .line 132
    move-result v0

    .line 133
    const v14, -0x3ffffff3    # -2.000003f

    .line 134
    .line 135
    .line 136
    if-ne v0, v14, :cond_d

    .line 137
    .line 138
    :cond_4
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 139
    .line 140
    invoke-interface {v0, v4, v12}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 141
    .line 142
    .line 143
    :goto_4
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 144
    .line 145
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 146
    .line 147
    .line 148
    move-result v14

    .line 149
    if-eqz v14, :cond_5

    .line 150
    .line 151
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v14

    .line 155
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 156
    .line 157
    .line 158
    move-result-object v15

    .line 159
    const/4 v5, 0x3

    .line 160
    new-array v5, v5, [Ljava/lang/Object;

    .line 161
    .line 162
    const/16 v16, 0x0

    .line 163
    .line 164
    aput-object v14, v5, v16

    .line 165
    .line 166
    aput-object v15, v5, v3

    .line 167
    .line 168
    const/4 v14, 0x2

    .line 169
    aput-object v2, v5, v14

    .line 170
    .line 171
    const-string v14, "Retrying (%d/%d) request %s"

    .line 172
    .line 173
    invoke-static {v14, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 178
    .line 179
    .line 180
    :cond_5
    const-string v5, "Disconnecting tree on send retry"

    .line 181
    .line 182
    invoke-interface {v0, v5, v12}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v1, v3}, LLb/k0;->j(Z)V

    .line 186
    .line 187
    .line 188
    if-lt v11, v10, :cond_6

    .line 189
    .line 190
    move-object v0, v12

    .line 191
    goto/16 :goto_a

    .line 192
    .line 193
    :cond_6
    if-eq v11, v3, :cond_7

    .line 194
    .line 195
    :try_start_1
    sget-object v0, LLb/k0;->j:Ljava/util/Random;

    .line 196
    .line 197
    const/16 v5, 0x3e8

    .line 198
    .line 199
    invoke-virtual {v0, v5}, Ljava/util/Random;->nextInt(I)I

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    add-int/lit16 v0, v0, 0x1f4

    .line 204
    .line 205
    int-to-long v14, v0

    .line 206
    invoke-static {v14, v15}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_2

    .line 207
    .line 208
    .line 209
    goto :goto_5

    .line 210
    :catch_2
    move-exception v0

    .line 211
    sget-object v5, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 212
    .line 213
    const-string v14, "interrupted sleep in send"

    .line 214
    .line 215
    invoke-interface {v5, v14, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    :cond_7
    :goto_5
    if-eqz v2, :cond_8

    .line 219
    .line 220
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 221
    .line 222
    const-string v5, "Restting request"

    .line 223
    .line 224
    invoke-interface {v0, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    invoke-interface/range {p2 .. p2}, Llb/b;->reset()V

    .line 228
    .line 229
    .line 230
    :cond_8
    if-eqz v6, :cond_9

    .line 231
    .line 232
    invoke-interface {v6, v7}, Llb/g;->setPath(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v6}, Llb/g;->getDomain()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    invoke-interface {v6}, Llb/g;->getServer()Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    invoke-interface {v6, v0, v5, v8}, Llb/g;->r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    :cond_9
    if-eqz p3, :cond_a

    .line 247
    .line 248
    invoke-interface/range {p3 .. p3}, Llb/b;->reset()V

    .line 249
    .line 250
    .line 251
    :cond_a
    :try_start_2
    invoke-virtual/range {p0 .. p1}, LLb/k0;->g(LLb/d0;)LLb/m0;

    .line 252
    .line 253
    .line 254
    move-result-object v5
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_3

    .line 255
    :try_start_3
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 256
    .line 257
    const-string v14, "Have new tree connection for retry"

    .line 258
    .line 259
    invoke-interface {v0, v14}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 260
    .line 261
    .line 262
    if-eqz v5, :cond_b

    .line 263
    .line 264
    :try_start_4
    invoke-interface {v5}, Ldb/L;->close()V
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_3

    .line 265
    .line 266
    .line 267
    goto :goto_6

    .line 268
    :catch_3
    move-exception v0

    .line 269
    goto :goto_8

    .line 270
    :cond_b
    :goto_6
    move-object v0, v12

    .line 271
    goto :goto_9

    .line 272
    :catchall_0
    move-exception v0

    .line 273
    move-object v12, v0

    .line 274
    :try_start_5
    throw v12
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 275
    :catchall_1
    move-exception v0

    .line 276
    move-object v14, v0

    .line 277
    if-eqz v5, :cond_c

    .line 278
    .line 279
    :try_start_6
    invoke-interface {v5}, Ldb/L;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :catchall_2
    move-exception v0

    .line 284
    move-object v5, v0

    .line 285
    :try_start_7
    invoke-virtual {v12, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 286
    .line 287
    .line 288
    :cond_c
    :goto_7
    throw v14
    :try_end_7
    .catch LLb/O; {:try_start_7 .. :try_end_7} :catch_3

    .line 289
    :goto_8
    sget-object v5, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 290
    .line 291
    const-string v12, "Failed to connect tree on retry"

    .line 292
    .line 293
    invoke-interface {v5, v12, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 294
    .line 295
    .line 296
    :goto_9
    add-int/2addr v11, v3

    .line 297
    const/4 v5, 0x0

    .line 298
    goto/16 :goto_3

    .line 299
    .line 300
    :cond_d
    sget-object v0, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 301
    .line 302
    const-string v2, "Not retrying"

    .line 303
    .line 304
    invoke-interface {v0, v2, v12}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 305
    .line 306
    .line 307
    throw v12

    .line 308
    :cond_e
    :goto_a
    if-eqz v0, :cond_f

    .line 309
    .line 310
    sget-object v2, LLb/k0;->i:Lorg/slf4j/Logger;

    .line 311
    .line 312
    const-string v3, "All attempts have failed, last exception"

    .line 313
    .line 314
    invoke-interface {v2, v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 315
    .line 316
    .line 317
    throw v0

    .line 318
    :cond_f
    new-instance v0, LLb/O;

    .line 319
    .line 320
    const-string v2, "All attempts failed, but no exception"

    .line 321
    .line 322
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    throw v0
.end method

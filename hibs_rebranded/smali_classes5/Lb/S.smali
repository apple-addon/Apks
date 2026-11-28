.class public LLb/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/B;


# static fields
.field public static final o:Lorg/slf4j/Logger;


# instance fields
.field public final a:Ldb/i;

.field public final b:I

.field public final c:[B

.field public d:Z

.field public final e:J

.field public f:LLb/m0;

.field public final g:Ljava/util/concurrent/atomic/AtomicLong;

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:Ljava/lang/String;

.field public final m:[Ljava/lang/StackTraceElement;

.field public n:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/S;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/S;->o:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/i;ILLb/m0;Ljava/lang/String;IIIIJ)V
    .locals 3

    .line 18
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 19
    iput-boolean v0, p0, LLb/S;->d:Z

    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, LLb/S;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 21
    iput-object p1, p0, LLb/S;->a:Ldb/i;

    .line 22
    iput p2, p0, LLb/S;->b:I

    .line 23
    iput-wide p9, p0, LLb/S;->n:J

    const/4 p2, 0x0

    .line 24
    iput-object p2, p0, LLb/S;->c:[B

    .line 25
    iput-object p4, p0, LLb/S;->l:Ljava/lang/String;

    .line 26
    iput p5, p0, LLb/S;->h:I

    .line 27
    iput p6, p0, LLb/S;->i:I

    .line 28
    iput p7, p0, LLb/S;->j:I

    .line 29
    iput p8, p0, LLb/S;->k:I

    .line 30
    invoke-virtual {p3}, LLb/m0;->c()LLb/m0;

    move-result-object p4

    iput-object p4, p0, LLb/S;->f:LLb/m0;

    .line 31
    invoke-virtual {p3}, LLb/m0;->f()J

    move-result-wide p3

    iput-wide p3, p0, LLb/S;->e:J

    .line 32
    invoke-interface {p1}, Ldb/i;->n()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 33
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    iput-object p1, p0, LLb/S;->m:[Ljava/lang/StackTraceElement;

    goto :goto_0

    .line 34
    :cond_0
    iput-object p2, p0, LLb/S;->m:[Ljava/lang/StackTraceElement;

    :goto_0
    return-void
.end method

.method public constructor <init>(Ldb/i;[BLLb/m0;Ljava/lang/String;IIIIJ)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LLb/S;->d:Z

    .line 3
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x1

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, LLb/S;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 4
    iput-object p1, p0, LLb/S;->a:Ldb/i;

    .line 5
    iput-object p2, p0, LLb/S;->c:[B

    .line 6
    iput-wide p9, p0, LLb/S;->n:J

    const/4 p2, 0x0

    .line 7
    iput p2, p0, LLb/S;->b:I

    .line 8
    iput-object p4, p0, LLb/S;->l:Ljava/lang/String;

    .line 9
    iput p5, p0, LLb/S;->h:I

    .line 10
    iput p6, p0, LLb/S;->i:I

    .line 11
    iput p7, p0, LLb/S;->j:I

    .line 12
    iput p8, p0, LLb/S;->k:I

    .line 13
    invoke-virtual {p3}, LLb/m0;->c()LLb/m0;

    move-result-object p2

    iput-object p2, p0, LLb/S;->f:LLb/m0;

    .line 14
    invoke-virtual {p3}, LLb/m0;->f()J

    move-result-wide p2

    iput-wide p2, p0, LLb/S;->e:J

    .line 15
    invoke-interface {p1}, Ldb/i;->n()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 16
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    iput-object p1, p0, LLb/S;->m:[Ljava/lang/StackTraceElement;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 17
    iput-object p1, p0, LLb/S;->m:[Ljava/lang/StackTraceElement;

    :goto_0
    return-void
.end method


# virtual methods
.method public declared-synchronized O1(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    invoke-virtual {p0, p1, p2, v0}, LLb/S;->e(JZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p1

    .line 9
    monitor-exit p0

    .line 10
    throw p1
.end method

.method public bridge synthetic Z2()Ldb/L;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/S;->i()LLb/m0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()LLb/S;
    .locals 4

    .line 1
    iget-object v0, p0, LLb/S;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    sget-object v2, LLb/S;->o:Lorg/slf4j/Logger;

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
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x2

    .line 20
    new-array v1, v1, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object p0, v1, v3

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    aput-object v0, v1, v3

    .line 27
    .line 28
    const-string v0, "Acquire %s (%d)"

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-object p0
.end method

.method public close()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/S;->release()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public e(JZ)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object p3, p0, LLb/S;->f:LLb/m0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz p3, :cond_2

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {p0}, LLb/S;->m1()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_2

    .line 12
    .line 13
    sget-object v2, LLb/S;->o:Lorg/slf4j/Logger;

    .line 14
    .line 15
    invoke-interface {v2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 24
    .line 25
    .line 26
    const-string v4, "Closing file handle "

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    invoke-virtual {p3}, LLb/m0;->o()Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    const/4 v3, 0x1

    .line 49
    if-eqz v2, :cond_1

    .line 50
    .line 51
    new-instance p1, Lwb/c;

    .line 52
    .line 53
    iget-object p2, p0, LLb/S;->a:Ldb/i;

    .line 54
    .line 55
    iget-object v2, p0, LLb/S;->c:[B

    .line 56
    .line 57
    invoke-direct {p1, p2, v2}, Lwb/c;-><init>(Ldb/i;[B)V

    .line 58
    .line 59
    .line 60
    new-array p2, v3, [LLb/B;

    .line 61
    .line 62
    sget-object v2, LLb/B;->c:LLb/B;

    .line 63
    .line 64
    aput-object v2, p2, v1

    .line 65
    .line 66
    invoke-virtual {p3, p1, p2}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_1
    new-instance v2, Lqb/d;

    .line 71
    .line 72
    iget-object v4, p0, LLb/S;->a:Ldb/i;

    .line 73
    .line 74
    iget v5, p0, LLb/S;->b:I

    .line 75
    .line 76
    invoke-direct {v2, v4, v5, p1, p2}, Lqb/d;-><init>(Ldb/i;IJ)V

    .line 77
    .line 78
    .line 79
    new-instance p1, Lqb/c;

    .line 80
    .line 81
    iget-object p2, p0, LLb/S;->a:Ldb/i;

    .line 82
    .line 83
    invoke-direct {p1, p2}, Lqb/c;-><init>(Ldb/i;)V

    .line 84
    .line 85
    .line 86
    new-array p2, v3, [LLb/B;

    .line 87
    .line 88
    sget-object v3, LLb/B;->c:LLb/B;

    .line 89
    .line 90
    aput-object v3, p2, v1

    .line 91
    .line 92
    invoke-virtual {p3, v2, p1, p2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :goto_1
    iput-boolean v1, p0, LLb/S;->d:Z

    .line 97
    .line 98
    invoke-virtual {p3}, LLb/m0;->release()V

    .line 99
    .line 100
    .line 101
    iput-object v0, p0, LLb/S;->f:LLb/m0;

    .line 102
    .line 103
    throw p1

    .line 104
    :cond_2
    :goto_2
    iput-boolean v1, p0, LLb/S;->d:Z

    .line 105
    .line 106
    if-eqz p3, :cond_3

    .line 107
    .line 108
    invoke-virtual {p3}, LLb/m0;->release()V

    .line 109
    .line 110
    .line 111
    :cond_3
    iput-object v0, p0, LLb/S;->f:LLb/m0;

    .line 112
    .line 113
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    instance-of v0, p1, LLb/S;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, LLb/S;

    .line 8
    .line 9
    iget-object v0, p0, LLb/S;->c:[B

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v3, p1, LLb/S;->c:[B

    .line 15
    .line 16
    invoke-static {v0, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-wide v3, p0, LLb/S;->e:J

    .line 23
    .line 24
    iget-wide v5, p1, LLb/S;->e:J

    .line 25
    .line 26
    cmp-long p1, v3, v5

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    return v1

    .line 32
    :cond_2
    iget v0, p0, LLb/S;->b:I

    .line 33
    .line 34
    iget v3, p1, LLb/S;->b:I

    .line 35
    .line 36
    if-ne v0, v3, :cond_3

    .line 37
    .line 38
    iget-wide v3, p0, LLb/S;->e:J

    .line 39
    .line 40
    iget-wide v5, p1, LLb/S;->e:J

    .line 41
    .line 42
    cmp-long p1, v3, v5

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    const/4 v1, 0x1

    .line 47
    :cond_3
    return v1
.end method

.method public f()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/S;->m1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, LLb/S;->b:I

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    new-instance v0, LLb/O;

    .line 11
    .line 12
    const-string v1, "Descriptor is no longer valid"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public finalize()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/S;->g:Ljava/util/concurrent/atomic/AtomicLong;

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
    iget-boolean v0, p0, LLb/S;->d:Z

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    sget-object v0, LLb/S;->o:Lorg/slf4j/Logger;

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    const-string v2, "File handle was not properly closed: "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, LLb/S;->m:[Ljava/lang/StackTraceElement;

    .line 40
    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
.end method

.method public g()[B
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/S;->m1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LLb/S;->c:[B

    .line 8
    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, LLb/O;

    .line 11
    .line 12
    const-string v1, "Descriptor is no longer valid"

    .line 13
    .line 14
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0
.end method

.method public hashCode()I
    .locals 7

    .line 1
    iget-object v0, p0, LLb/S;->c:[B

    .line 2
    .line 3
    const-wide/16 v1, 0x3

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    int-to-long v3, v0

    .line 12
    iget-wide v5, p0, LLb/S;->e:J

    .line 13
    .line 14
    :goto_0
    mul-long v5, v5, v1

    .line 15
    .line 16
    add-long/2addr v3, v5

    .line 17
    long-to-int v0, v3

    .line 18
    return v0

    .line 19
    :cond_0
    iget v0, p0, LLb/S;->b:I

    .line 20
    .line 21
    int-to-long v3, v0

    .line 22
    iget-wide v5, p0, LLb/S;->e:J

    .line 23
    .line 24
    goto :goto_0
.end method

.method public i()LLb/m0;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/S;->f:LLb/m0;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/m0;->c()LLb/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LLb/S;->d:Z

    .line 3
    .line 4
    return-void
.end method

.method public m1()Z
    .locals 5

    .line 1
    iget-boolean v0, p0, LLb/S;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, LLb/S;->e:J

    .line 6
    .line 7
    iget-object v2, p0, LLb/S;->f:LLb/m0;

    .line 8
    .line 9
    invoke-virtual {v2}, LLb/m0;->f()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    cmp-long v4, v0, v2

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, LLb/S;->f:LLb/m0;

    .line 18
    .line 19
    invoke-virtual {v0}, LLb/m0;->isConnected()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    return v0
.end method

.method public q0()J
    .locals 2

    .line 1
    iget-wide v0, p0, LLb/S;->n:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public declared-synchronized release()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/S;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    .line 4
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    const/4 v2, 0x0

    .line 9
    const-wide/16 v3, 0x0

    .line 10
    .line 11
    cmp-long v5, v0, v3

    .line 12
    .line 13
    if-nez v5, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0, v3, v4, v2}, LLb/S;->e(JZ)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    sget-object v3, LLb/S;->o:Lorg/slf4j/Logger;

    .line 22
    .line 23
    invoke-interface {v3}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    const-string v4, "Release %s (%d)"

    .line 30
    .line 31
    const/4 v5, 0x2

    .line 32
    new-array v5, v5, [Ljava/lang/Object;

    .line 33
    .line 34
    aput-object p0, v5, v2

    .line 35
    .line 36
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v1, 0x1

    .line 41
    aput-object v0, v5, v1

    .line 42
    .line 43
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-interface {v3, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :goto_1
    monitor-exit p0

    .line 53
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    iget-object v2, p0, LLb/S;->l:Ljava/lang/String;

    .line 6
    .line 7
    aput-object v2, v0, v1

    .line 8
    .line 9
    iget-object v1, p0, LLb/S;->c:[B

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget v1, p0, LLb/S;->b:I

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_0
    const/4 v2, 0x1

    .line 25
    aput-object v1, v0, v2

    .line 26
    .line 27
    iget-wide v1, p0, LLb/S;->e:J

    .line 28
    .line 29
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x2

    .line 34
    aput-object v1, v0, v2

    .line 35
    .line 36
    iget v1, p0, LLb/S;->h:I

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x3

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    iget v1, p0, LLb/S;->i:I

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const/4 v2, 0x4

    .line 52
    aput-object v1, v0, v2

    .line 53
    .line 54
    iget v1, p0, LLb/S;->j:I

    .line 55
    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v2, 0x5

    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    iget v1, p0, LLb/S;->k:I

    .line 64
    .line 65
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const/4 v2, 0x6

    .line 70
    aput-object v1, v0, v2

    .line 71
    .line 72
    const-string v1, "FileHandle %s [fid=%s,tree=%d,flags=%x,access=%x,attrs=%x,options=%x]"

    .line 73
    .line 74
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method

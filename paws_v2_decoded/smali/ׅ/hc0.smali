.class public final Lׅ/hc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lokio/Socket;


# instance fields
.field public final A:Lׅ/ac0;

.field public final B:I

.field public H:Z

.field public final K:Ljava/util/ArrayDeque;

.field public O:Ljava/io/IOException;

.field public final P:Lׅ/ec0;

.field public final X:Lׅ/x32;

.field public final p:Lׅ/gc0;

.field public x:J

.field public y:J

.field public О:Lׅ/i00;

.field public final Р:Lׅ/fc0;

.field public final р:Lׅ/gc0;


# direct methods
.method public constructor <init>(ILׅ/ac0;ZZLokhttp3/Headers;)V
    .locals 3

    .line 1
    const-string v0, "connection"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lׅ/hc0;->B:I

    .line 10
    .line 11
    iput-object p2, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 12
    .line 13
    new-instance v0, Lׅ/x32;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lׅ/x32;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/hc0;->X:Lׅ/x32;

    .line 19
    .line 20
    iget-object p1, p2, Lׅ/ac0;->с:Lׅ/do1;

    .line 21
    .line 22
    invoke-virtual {p1}, Lׅ/do1;->В()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    int-to-long v0, p1

    .line 27
    iput-wide v0, p0, Lׅ/hc0;->y:J

    .line 28
    .line 29
    new-instance p1, Ljava/util/ArrayDeque;

    .line 30
    .line 31
    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lׅ/hc0;->K:Ljava/util/ArrayDeque;

    .line 35
    .line 36
    new-instance v0, Lׅ/fc0;

    .line 37
    .line 38
    iget-object p2, p2, Lׅ/ac0;->c:Lׅ/do1;

    .line 39
    .line 40
    invoke-virtual {p2}, Lׅ/do1;->В()I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    int-to-long v1, p2

    .line 45
    invoke-direct {v0, p0, v1, v2, p4}, Lׅ/fc0;-><init>(Lׅ/hc0;JZ)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 49
    .line 50
    new-instance p2, Lׅ/ec0;

    .line 51
    .line 52
    invoke-direct {p2, p0, p3}, Lׅ/ec0;-><init>(Lׅ/hc0;Z)V

    .line 53
    .line 54
    .line 55
    iput-object p2, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 56
    .line 57
    new-instance p2, Lׅ/gc0;

    .line 58
    .line 59
    invoke-direct {p2, p0}, Lׅ/gc0;-><init>(Lׅ/hc0;)V

    .line 60
    .line 61
    .line 62
    iput-object p2, p0, Lׅ/hc0;->р:Lׅ/gc0;

    .line 63
    .line 64
    new-instance p2, Lׅ/gc0;

    .line 65
    .line 66
    invoke-direct {p2, p0}, Lׅ/gc0;-><init>(Lׅ/hc0;)V

    .line 67
    .line 68
    .line 69
    iput-object p2, p0, Lׅ/hc0;->p:Lׅ/gc0;

    .line 70
    .line 71
    if-eqz p5, :cond_1

    .line 72
    .line 73
    invoke-virtual {p0}, Lׅ/hc0;->X()Z

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    if-nez p2, :cond_0

    .line 78
    .line 79
    invoke-virtual {p1, p5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 84
    .line 85
    const-string p2, "locally-initiated streams shouldn\'t have headers yet"

    .line 86
    .line 87
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_1
    invoke-virtual {p0}, Lׅ/hc0;->X()Z

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_2

    .line 96
    .line 97
    return-void

    .line 98
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 99
    .line 100
    const-string p2, "remotely-initiated streams should have headers"

    .line 101
    .line 102
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    throw p1
.end method


# virtual methods
.method public final A(Lׅ/i00;Ljava/io/IOException;)Z
    .locals 2

    .line 1
    sget-object v0, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 5
    .line 6
    .line 7
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :cond_0
    :try_start_1
    iput-object p1, p0, Lׅ/hc0;->О:Lׅ/i00;

    .line 14
    .line 15
    iput-object p2, p0, Lׅ/hc0;->O:Ljava/io/IOException;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 21
    .line 22
    iget-boolean p1, p1, Lׅ/fc0;->A:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 27
    .line 28
    iget-boolean p1, p1, Lׅ/ec0;->B:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    .line 30
    if-eqz p1, :cond_1

    .line 31
    .line 32
    monitor-exit p0

    .line 33
    return v1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    monitor-exit p0

    .line 37
    iget-object p1, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 38
    .line 39
    iget p2, p0, Lׅ/hc0;->B:I

    .line 40
    .line 41
    invoke-virtual {p1, p2}, Lׅ/ac0;->A(I)Lׅ/hc0;

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x1

    .line 45
    return p1

    .line 46
    :goto_0
    monitor-exit p0

    .line 47
    throw p1
.end method

.method public final B()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 2
    .line 3
    iget-boolean v1, v0, Lׅ/ec0;->X:Z

    .line 4
    .line 5
    if-nez v1, :cond_3

    .line 6
    .line 7
    iget-boolean v0, v0, Lׅ/ec0;->B:Z

    .line 8
    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Lׅ/hc0;->O:Ljava/io/IOException;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Lׅ/ux1;

    .line 23
    .line 24
    invoke-virtual {p0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v0, v1}, Lׅ/ux1;-><init>(Lׅ/i00;)V

    .line 32
    .line 33
    .line 34
    :goto_0
    throw v0

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    new-instance v0, Ljava/io/IOException;

    .line 37
    .line 38
    const-string v1, "stream finished"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 45
    .line 46
    const-string v1, "stream closed"

    .line 47
    .line 48
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v0
.end method

.method public final X()Z
    .locals 4

    .line 1
    iget v0, p0, Lׅ/hc0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    and-int/2addr v0, v1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v3, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    if-ne v1, v0, :cond_1

    .line 17
    .line 18
    return v1

    .line 19
    :cond_1
    return v2
.end method

.method public final cancel()V
    .locals 1

    .line 1
    sget-object v0, Lׅ/i00;->Р:Lׅ/i00;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/hc0;->х(Lׅ/i00;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final getSink()Lokio/Sink;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSource()Lokio/Source;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 2
    .line 3
    return-object v0
.end method

.method public final x()Z
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 3
    .line 4
    .line 5
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return v1

    .line 11
    :cond_0
    :try_start_1
    iget-object v0, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 12
    .line 13
    iget-boolean v2, v0, Lׅ/fc0;->A:Z

    .line 14
    .line 15
    if-nez v2, :cond_1

    .line 16
    .line 17
    iget-boolean v0, v0, Lׅ/fc0;->K:Z

    .line 18
    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    iget-object v0, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 25
    .line 26
    iget-boolean v2, v0, Lׅ/ec0;->B:Z

    .line 27
    .line 28
    if-nez v2, :cond_2

    .line 29
    .line 30
    iget-boolean v0, v0, Lׅ/ec0;->X:Z

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    :cond_2
    iget-boolean v0, p0, Lׅ/hc0;->H:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    monitor-exit p0

    .line 39
    return v1

    .line 40
    :cond_3
    monitor-exit p0

    .line 41
    const/4 v0, 0x1

    .line 42
    return v0

    .line 43
    :goto_1
    monitor-exit p0

    .line 44
    throw v0
.end method

.method public final y(Lokhttp3/Headers;Z)V
    .locals 2

    .line 1
    const-string v0, "headers"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-boolean v0, p0, Lׅ/hc0;->H:Z

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-string v0, ":status"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    const-string v0, ":method"

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 32
    .line 33
    iput-object p1, v0, Lׅ/fc0;->y:Lokhttp3/Headers;

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    :goto_0
    iput-boolean v1, p0, Lׅ/hc0;->H:Z

    .line 39
    .line 40
    iget-object v0, p0, Lׅ/hc0;->K:Ljava/util/ArrayDeque;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :goto_1
    if-eqz p2, :cond_2

    .line 46
    .line 47
    iget-object p1, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 48
    .line 49
    iput-boolean v1, p1, Lׅ/fc0;->A:Z

    .line 50
    .line 51
    :cond_2
    invoke-virtual {p0}, Lׅ/hc0;->x()Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    .line 57
    .line 58
    monitor-exit p0

    .line 59
    if-nez p1, :cond_3

    .line 60
    .line 61
    iget-object p1, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 62
    .line 63
    iget p2, p0, Lׅ/hc0;->B:I

    .line 64
    .line 65
    invoke-virtual {p1, p2}, Lׅ/ac0;->A(I)Lׅ/hc0;

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void

    .line 69
    :goto_2
    monitor-exit p0

    .line 70
    throw p1
.end method

.method public final А(Lׅ/i00;Ljava/io/IOException;)V
    .locals 1

    .line 1
    invoke-virtual {p0, p1, p2}, Lׅ/hc0;->A(Lׅ/i00;Ljava/io/IOException;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget p2, p0, Lׅ/hc0;->B:I

    .line 9
    .line 10
    iget-object v0, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 11
    .line 12
    iget-object v0, v0, Lׅ/ac0;->f:Lׅ/ic0;

    .line 13
    .line 14
    invoke-virtual {v0, p2, p1}, Lׅ/ic0;->X(ILׅ/i00;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final В()V
    .locals 2

    .line 1
    sget-object v0, Lׅ/vb2;->В:Ljava/util/TimeZone;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object v0, p0, Lׅ/hc0;->Р:Lׅ/fc0;

    .line 5
    .line 6
    iget-boolean v1, v0, Lׅ/fc0;->A:Z

    .line 7
    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    iget-boolean v0, v0, Lׅ/fc0;->K:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lׅ/hc0;->P:Lׅ/ec0;

    .line 15
    .line 16
    iget-boolean v1, v0, Lׅ/ec0;->B:Z

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    iget-boolean v0, v0, Lׅ/ec0;->X:Z

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    :goto_0
    const/4 v0, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/4 v0, 0x0

    .line 30
    :goto_1
    invoke-virtual {p0}, Lׅ/hc0;->x()Z

    .line 31
    .line 32
    .line 33
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    monitor-exit p0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    sget-object v0, Lׅ/i00;->Р:Lׅ/i00;

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p0, v0, v1}, Lׅ/hc0;->А(Lׅ/i00;Ljava/io/IOException;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    if-nez v1, :cond_3

    .line 45
    .line 46
    iget-object v0, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 47
    .line 48
    iget v1, p0, Lׅ/hc0;->B:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lׅ/ac0;->A(I)Lׅ/hc0;

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void

    .line 54
    :goto_2
    monitor-exit p0

    .line 55
    throw v0
.end method

.method public final Х()Lׅ/i00;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lׅ/hc0;->О:Lׅ/i00;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    monitor-exit p0

    .line 8
    throw v0
.end method

.method public final у(Lׅ/i00;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lׅ/hc0;->Х()Lׅ/i00;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iput-object p1, p0, Lׅ/hc0;->О:Lׅ/i00;

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V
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
    goto :goto_1

    .line 16
    :cond_0
    :goto_0
    monitor-exit p0

    .line 17
    return-void

    .line 18
    :goto_1
    monitor-exit p0

    .line 19
    throw p1
.end method

.method public final х(Lׅ/i00;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lׅ/hc0;->A(Lׅ/i00;Ljava/io/IOException;)Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/hc0;->A:Lׅ/ac0;

    .line 10
    .line 11
    iget v1, p0, Lׅ/hc0;->B:I

    .line 12
    .line 13
    invoke-virtual {v0, v1, p1}, Lׅ/ac0;->x(ILׅ/i00;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

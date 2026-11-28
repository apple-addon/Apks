.class public abstract Lׅ/nk2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/util/List;

.field public final B:Ljava/lang/String;

.field public А:Lׅ/l22;

.field public final В:Lׅ/sn0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lׅ/xj;->B(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, Lׅ/nk2;->B:Ljava/lang/String;

    .line 8
    .line 9
    new-instance p1, Lׅ/sn0;

    .line 10
    .line 11
    const-string v0, "MediaControlChannel"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p1, v0, v1}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lׅ/nk2;->В:Lׅ/sn0;

    .line 18
    .line 19
    new-instance p1, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-static {p1}, Lj$/util/DesugarCollections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iput-object p1, p0, Lׅ/nk2;->A:Ljava/util/List;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final B()J
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/nk2;->А:Lׅ/l22;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v1, p0, Lׅ/nk2;->В:Lׅ/sn0;

    .line 9
    .line 10
    iget-object v2, v1, Lׅ/sn0;->В:Ljava/lang/String;

    .line 11
    .line 12
    const-string v3, "Attempt to generate requestId without a sink"

    .line 13
    .line 14
    invoke-virtual {v1, v3, v0}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    const-wide/16 v0, 0x0

    .line 22
    .line 23
    return-wide v0

    .line 24
    :cond_0
    iget-object v0, v0, Lׅ/l22;->X:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Ljava/util/concurrent/atomic/AtomicLong;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    .line 29
    .line 30
    .line 31
    move-result-wide v0

    .line 32
    return-wide v0
.end method

.method public final А(Ljava/lang/String;J)V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    aput-object p1, v1, v2

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    aput-object v3, v1, v4

    .line 10
    .line 11
    iget-object v3, p0, Lׅ/nk2;->В:Lׅ/sn0;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object v4, v3, Lׅ/sn0;->В:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v5, Landroid/os/Build;->TYPE:Ljava/lang/String;

    .line 19
    .line 20
    const-string v6, "user"

    .line 21
    .line 22
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    iget-boolean v5, v3, Lׅ/sn0;->B:Z

    .line 29
    .line 30
    if-eqz v5, :cond_0

    .line 31
    .line 32
    invoke-static {v4, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    const-string v0, "Sending text message: %s to: %s"

    .line 39
    .line 40
    invoke-virtual {v3, v0, v1}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v4, v0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    :cond_0
    iget-object v0, p0, Lׅ/nk2;->А:Lׅ/l22;

    .line 48
    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    new-array p1, v2, [Ljava/lang/Object;

    .line 52
    .line 53
    const-string p2, "Attempt to send text message without a sink"

    .line 54
    .line 55
    invoke-virtual {v3, p2, p1}, Lׅ/sn0;->A(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {v4, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_1
    iget-object v1, v0, Lׅ/l22;->A:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v1, Lׅ/bs2;

    .line 66
    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    check-cast v1, Lׅ/ui2;

    .line 70
    .line 71
    iget-object v2, p0, Lׅ/nk2;->B:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v1, v2, p1}, Lׅ/ui2;->К(Ljava/lang/String;Ljava/lang/String;)Lׅ/kx0;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    new-instance v1, Lׅ/m51;

    .line 78
    .line 79
    const/4 v2, 0x4

    .line 80
    invoke-direct {v1, v0, p2, p3, v2}, Lׅ/m51;-><init>(Ljava/lang/Object;JI)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    sget-object p2, Lׅ/zz1;->В:Lׅ/gm1;

    .line 87
    .line 88
    new-instance p3, Lׅ/fp2;

    .line 89
    .line 90
    invoke-direct {p3, p2, v1}, Lׅ/fp2;-><init>(Ljava/util/concurrent/Executor;Lׅ/yz0;)V

    .line 91
    .line 92
    .line 93
    iget-object p2, p1, Lׅ/kx0;->А:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast p2, Lׅ/b62;

    .line 96
    .line 97
    invoke-virtual {p2, p3}, Lׅ/b62;->В(Lׅ/fp2;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Lׅ/kx0;->Р()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 105
    .line 106
    const-string p2, "Device is not connected"

    .line 107
    .line 108
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p1
.end method

.method public final В(Lׅ/zg2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/nk2;->A:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

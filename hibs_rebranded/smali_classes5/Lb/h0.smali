.class public LLb/h0;
.super LOb/f;
.source "SourceFile"

# interfaces
.implements LLb/i0;
.implements Ldb/A;


# static fields
.field public static I:Lorg/slf4j/Logger;


# instance fields
.field public C:Llb/i;

.field public final D:Ljava/util/concurrent/Semaphore;

.field public final E:I

.field public H:[B

.field public k:Z

.field public l:Ljava/net/InetAddress;

.field public m:I

.field public n:Ldb/b;

.field public o:Ljava/net/Socket;

.field public p:I

.field public final q:Ljava/util/concurrent/atomic/AtomicLong;

.field public r:Ljava/io/OutputStream;

.field public s:Ljava/io/InputStream;

.field public final t:[B

.field public u:J

.field public final v:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LLb/f0;",
            ">;"
        }
    .end annotation
.end field

.field public w:Ljava/lang/String;

.field public final x:Ldb/d;

.field public final y:Z

.field public z:Llb/m;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/h0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ldb/d;Ldb/b;ILjava/net/InetAddress;IZ)V
    .locals 4

    .line 1
    invoke-direct {p0}, LOb/f;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, LLb/h0;->k:Z

    .line 6
    .line 7
    new-instance v1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, LLb/h0;->q:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    .line 14
    const/16 v1, 0x400

    .line 15
    .line 16
    new-array v1, v1, [B

    .line 17
    .line 18
    iput-object v1, p0, LLb/h0;->t:[B

    .line 19
    .line 20
    new-instance v1, Ljava/util/LinkedList;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, LLb/h0;->v:Ljava/util/List;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    iput-object v1, p0, LLb/h0;->w:Ljava/lang/String;

    .line 29
    .line 30
    new-instance v1, Ljava/util/concurrent/Semaphore;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, v2, v2}, Ljava/util/concurrent/Semaphore;-><init>(IZ)V

    .line 34
    .line 35
    .line 36
    iput-object v1, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 37
    .line 38
    const/16 v1, 0x200

    .line 39
    .line 40
    iput v1, p0, LLb/h0;->E:I

    .line 41
    .line 42
    const/16 v1, 0x40

    .line 43
    .line 44
    new-array v1, v1, [B

    .line 45
    .line 46
    iput-object v1, p0, LLb/h0;->H:[B

    .line 47
    .line 48
    iput-object p1, p0, LLb/h0;->x:Ldb/d;

    .line 49
    .line 50
    if-nez p6, :cond_0

    .line 51
    .line 52
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 53
    .line 54
    .line 55
    move-result-object p6

    .line 56
    invoke-interface {p6}, Ldb/d;->b()Ldb/i;

    .line 57
    .line 58
    .line 59
    move-result-object p6

    .line 60
    invoke-interface {p6}, Ldb/i;->h()Z

    .line 61
    .line 62
    .line 63
    move-result p6

    .line 64
    if-eqz p6, :cond_1

    .line 65
    .line 66
    :cond_0
    const/4 v0, 0x1

    .line 67
    :cond_1
    iput-boolean v0, p0, LLb/h0;->y:Z

    .line 68
    .line 69
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    invoke-interface {p1}, Ldb/i;->q0()I

    .line 78
    .line 79
    .line 80
    move-result p1

    .line 81
    int-to-long v2, p1

    .line 82
    add-long/2addr v0, v2

    .line 83
    iput-wide v0, p0, LLb/h0;->u:J

    .line 84
    .line 85
    iput-object p2, p0, LLb/h0;->n:Ldb/b;

    .line 86
    .line 87
    iput p3, p0, LLb/h0;->p:I

    .line 88
    .line 89
    iput-object p4, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 90
    .line 91
    iput p5, p0, LLb/h0;->m:I

    .line 92
    .line 93
    return-void
.end method


# virtual methods
.method public A1(LOb/c;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-virtual {p0, p1}, LLb/h0;->p(LOb/c;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p1

    .line 6
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 7
    .line 8
    const-string v1, "send failed"

    .line 9
    .line 10
    invoke-interface {v0, v1, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    :try_start_1
    invoke-virtual {p0, v0}, LOb/f;->g(Z)Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_1
    move-exception v0

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 23
    .line 24
    const-string v2, "disconnect failed"

    .line 25
    .line 26
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    throw p1
.end method

.method public B0([BII[B)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/h0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, LLb/h0;->z:Llb/m;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    check-cast v0, LBb/f;

    .line 10
    .line 11
    invoke-virtual {v0}, LBb/f;->q()Ldb/n;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Ldb/n;->h:Ldb/n;

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ldb/n;->a(Ldb/n;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0}, LBb/f;->n1()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    invoke-static {}, LNb/b;->h()Ljava/security/MessageDigest;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz p4, :cond_0

    .line 35
    .line 36
    invoke-virtual {v0, p4}, Ljava/security/MessageDigest;->update([B)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Ljava/security/MessageDigest;->update([BII)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    return-object p1

    .line 47
    :cond_1
    new-instance p1, LLb/q0;

    .line 48
    .line 49
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 50
    .line 51
    .line 52
    throw p1

    .line 53
    :cond_2
    new-instance p1, LLb/q0;

    .line 54
    .line 55
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_3
    new-instance p1, LLb/q0;

    .line 60
    .line 61
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p1
.end method

.method public D(LOb/c;LOb/e;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LOb/e;",
            ">(",
            "LOb/c;",
            "TT;)Z"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/h0;->k:Z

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
    move-object v0, p1

    .line 8
    check-cast v0, Lvb/c;

    .line 9
    .line 10
    move-object v2, p2

    .line 11
    check-cast v2, Lvb/d;

    .line 12
    .line 13
    monitor-enter v2

    .line 14
    :try_start_0
    invoke-virtual {v2}, Lvb/b;->j0()Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_5

    .line 19
    .line 20
    invoke-virtual {v2}, Lvb/d;->Y0()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-nez v3, :cond_5

    .line 25
    .line 26
    invoke-virtual {v2}, Lvb/b;->G0()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    const/16 v4, 0x103

    .line 31
    .line 32
    if-ne v3, v4, :cond_5

    .line 33
    .line 34
    invoke-virtual {v2}, Lvb/b;->s0()J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    const-wide/16 v5, 0x0

    .line 39
    .line 40
    cmp-long v7, v3, v5

    .line 41
    .line 42
    if-eqz v7, :cond_5

    .line 43
    .line 44
    const/4 v1, 0x1

    .line 45
    invoke-virtual {v2, v1}, Lvb/d;->a1(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lvb/b;->j0()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    xor-int/2addr v3, v1

    .line 53
    invoke-virtual {v2}, Lvb/b;->s0()J

    .line 54
    .line 55
    .line 56
    move-result-wide v4

    .line 57
    invoke-virtual {v0, v4, v5}, Lvb/b;->P0(J)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Lvb/d;->j()Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_1

    .line 65
    .line 66
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    invoke-virtual {p0, p1}, LLb/h0;->u(LOb/c;)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    int-to-long v6, p1

    .line 75
    add-long/2addr v4, v6

    .line 76
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v2, p1}, Lvb/d;->f0(Ljava/lang/Long;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :catchall_0
    move-exception p1

    .line 85
    goto :goto_1

    .line 86
    :cond_1
    :goto_0
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 87
    .line 88
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_2

    .line 93
    .line 94
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 95
    .line 96
    new-instance v0, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const-string v4, "Have intermediate reply "

    .line 102
    .line 103
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    :cond_2
    if-eqz v3, :cond_4

    .line 117
    .line 118
    invoke-virtual {v2}, Lvb/b;->u0()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    sget-object p2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 123
    .line 124
    invoke-interface {p2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    if-eqz p2, :cond_3

    .line 129
    .line 130
    sget-object p2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 131
    .line 132
    new-instance v0, Ljava/lang/StringBuilder;

    .line 133
    .line 134
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v3, "Credit from intermediate "

    .line 138
    .line 139
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-interface {p2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :cond_3
    iget-object p2, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 153
    .line 154
    invoke-virtual {p2, p1}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 155
    .line 156
    .line 157
    :cond_4
    monitor-exit v2

    .line 158
    return v1

    .line 159
    :cond_5
    monitor-exit v2

    .line 160
    return v1

    .line 161
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    throw p1
.end method

.method public bridge synthetic F0(Ldb/d;)Ldb/H;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LLb/h0;->R1(Ldb/d;)LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final F2(Llb/c;Llb/b;Ljava/util/Set;)Llb/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/b;",
            ":",
            "LOb/e;",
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
            Ljava/io/IOException;,
            LLb/O;,
            LOb/g;,
            Ljava/io/EOFException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Llb/b;->X()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-interface {p2, v0}, Llb/b;->h0(I)V

    .line 6
    .line 7
    .line 8
    check-cast p1, Lsb/a;

    .line 9
    .line 10
    move-object v0, p2

    .line 11
    check-cast v0, Lsb/b;

    .line 12
    .line 13
    invoke-virtual {v0}, Lsb/b;->reset()V

    .line 14
    .line 15
    .line 16
    :try_start_0
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v1}, Ldb/d;->n()Ldb/c;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v1}, Ldb/c;->getBuffer()[B

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {p1, v1}, Lsb/a;->h1([B)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Lsb/a;->a1()Lsb/a;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Lsb/a;->hasMoreElements()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    new-instance v1, Lqb/c;

    .line 41
    .line 42
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-direct {v1, v2}, Lqb/c;-><init>(Ldb/i;)V

    .line 51
    .line 52
    .line 53
    invoke-super {p0, p1, v1, p3}, LOb/f;->p0(LOb/c;LOb/e;Ljava/util/Set;)LOb/e;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1}, Lpb/c;->U()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_0

    .line 61
    .line 62
    invoke-virtual {p0, p1, v1}, LLb/h0;->P0(Lpb/c;Lpb/c;)Z

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p2

    .line 67
    goto/16 :goto_8

    .line 68
    .line 69
    :catch_0
    move-exception p2

    .line 70
    goto/16 :goto_7

    .line 71
    .line 72
    :cond_0
    :goto_0
    invoke-virtual {p1}, Lsb/a;->a1()Lsb/a;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lpb/c;->b()J

    .line 77
    .line 78
    .line 79
    move-result-wide v1

    .line 80
    goto :goto_1

    .line 81
    :cond_1
    invoke-virtual {p0, p1}, LLb/h0;->X(LOb/c;)J

    .line 82
    .line 83
    .line 84
    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lpb/c;->e0()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, LLb/h0;->u(LOb/c;)I

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    int-to-long v3, v3

    .line 93
    sget-object v5, LLb/B;->b:LLb/B;

    .line 94
    .line 95
    invoke-interface {p3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-nez v5, :cond_2

    .line 100
    .line 101
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 102
    .line 103
    .line 104
    move-result-wide v5

    .line 105
    add-long/2addr v5, v3

    .line 106
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-virtual {v0, v5}, Lpb/c;->f0(Ljava/lang/Long;)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :catchall_1
    move-exception p2

    .line 115
    goto/16 :goto_6

    .line 116
    .line 117
    :cond_2
    const/4 v5, 0x0

    .line 118
    invoke-virtual {v0, v5}, Lpb/c;->f0(Ljava/lang/Long;)V

    .line 119
    .line 120
    .line 121
    :goto_2
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    invoke-interface {v5}, Ldb/d;->n()Ldb/c;

    .line 126
    .line 127
    .line 128
    move-result-object v5

    .line 129
    invoke-interface {v5}, Ldb/c;->getBuffer()[B

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v0, v5}, Lsb/b;->i1([B)V

    .line 134
    .line 135
    .line 136
    iget-object v5, p0, LOb/f;->g:Ljava/util/Map;

    .line 137
    .line 138
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    invoke-interface {v5, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    :cond_3
    invoke-virtual {p0, p1}, LLb/h0;->A1(LOb/c;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {p1}, Lsb/a;->hasMoreElements()Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-eqz v5, :cond_4

    .line 153
    .line 154
    invoke-virtual {p1}, Lsb/a;->a1()Lsb/a;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    if-nez v5, :cond_3

    .line 159
    .line 160
    :cond_4
    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 161
    :goto_3
    :try_start_2
    invoke-virtual {v0}, Lpb/c;->n0()Z

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    if-eqz v5, :cond_8

    .line 166
    .line 167
    invoke-virtual {v0}, Lsb/b;->hasMoreElements()Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-eqz v5, :cond_5

    .line 172
    .line 173
    goto :goto_4

    .line 174
    :cond_5
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 175
    :try_start_3
    invoke-virtual {v0}, Lpb/c;->n0()Z

    .line 176
    .line 177
    .line 178
    move-result p3

    .line 179
    if-eqz p3, :cond_7

    .line 180
    .line 181
    invoke-virtual {v0}, Lpb/c;->U()I

    .line 182
    .line 183
    .line 184
    move-result p3

    .line 185
    if-eqz p3, :cond_6

    .line 186
    .line 187
    invoke-virtual {p0, p1, v0}, LLb/h0;->P0(Lpb/c;Lpb/c;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 188
    .line 189
    .line 190
    :cond_6
    :try_start_4
    iget-object p3, p0, LOb/f;->g:Ljava/util/Map;

    .line 191
    .line 192
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-interface {p3, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 200
    .line 201
    .line 202
    move-result-object p3

    .line 203
    invoke-interface {p3}, Ldb/d;->n()Ldb/c;

    .line 204
    .line 205
    .line 206
    move-result-object p3

    .line 207
    invoke-virtual {v0}, Lsb/b;->h1()[B

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    invoke-interface {p3, v0}, Ldb/c;->a([B)V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 215
    .line 216
    .line 217
    move-result-object p3

    .line 218
    invoke-interface {p3}, Ldb/d;->n()Ldb/c;

    .line 219
    .line 220
    .line 221
    move-result-object p3

    .line 222
    invoke-virtual {p1}, Lsb/a;->f1()[B

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    invoke-interface {p3, p1}, Ldb/c;->a([B)V

    .line 227
    .line 228
    .line 229
    return-object p2

    .line 230
    :cond_7
    :try_start_5
    new-instance p2, LOb/g;

    .line 231
    .line 232
    const-string p3, "Failed to read response"

    .line 233
    .line 234
    invoke-direct {p2, p3}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 238
    :catchall_2
    move-exception p2

    .line 239
    goto :goto_5

    .line 240
    :cond_8
    :goto_4
    :try_start_6
    sget-object v5, LLb/B;->b:LLb/B;

    .line 241
    .line 242
    invoke-interface {p3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v5

    .line 246
    if-nez v5, :cond_a

    .line 247
    .line 248
    invoke-virtual {v0, v3, v4}, Ljava/lang/Object;->wait(J)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0}, Lpb/c;->j()Ljava/lang/Long;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 256
    .line 257
    .line 258
    move-result-wide v3

    .line 259
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 260
    .line 261
    .line 262
    move-result-wide v5

    .line 263
    sub-long/2addr v3, v5

    .line 264
    const-wide/16 v5, 0x0

    .line 265
    .line 266
    cmp-long v7, v3, v5

    .line 267
    .line 268
    if-lez v7, :cond_9

    .line 269
    .line 270
    goto :goto_3

    .line 271
    :cond_9
    new-instance p2, LOb/g;

    .line 272
    .line 273
    new-instance p3, Ljava/lang/StringBuilder;

    .line 274
    .line 275
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 279
    .line 280
    .line 281
    const-string v3, " timedout waiting for response to "

    .line 282
    .line 283
    invoke-virtual {p3, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object p3

    .line 293
    invoke-direct {p2, p3}, LOb/g;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw p2

    .line 297
    :cond_a
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V

    .line 298
    .line 299
    .line 300
    sget-object v5, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 301
    .line 302
    invoke-interface {v5}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 303
    .line 304
    .line 305
    move-result v5

    .line 306
    if-eqz v5, :cond_b

    .line 307
    .line 308
    sget-object v5, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 309
    .line 310
    new-instance v6, Ljava/lang/StringBuilder;

    .line 311
    .line 312
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 313
    .line 314
    .line 315
    const-string v7, "Wait returned "

    .line 316
    .line 317
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {p0}, LLb/h0;->W0()Z

    .line 321
    .line 322
    .line 323
    move-result v7

    .line 324
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 325
    .line 326
    .line 327
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 328
    .line 329
    .line 330
    move-result-object v6

    .line 331
    invoke-interface {v5, v6}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    :cond_b
    invoke-virtual {p0}, LLb/h0;->W0()Z

    .line 335
    .line 336
    .line 337
    move-result v5

    .line 338
    if-nez v5, :cond_c

    .line 339
    .line 340
    goto/16 :goto_3

    .line 341
    .line 342
    :cond_c
    new-instance p2, Ljava/io/EOFException;

    .line 343
    .line 344
    const-string p3, "Transport closed while waiting for result"

    .line 345
    .line 346
    invoke-direct {p2, p3}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw p2

    .line 350
    :goto_5
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 351
    :try_start_7
    throw p2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 352
    :goto_6
    :try_start_8
    iget-object p3, p0, LOb/f;->g:Ljava/util/Map;

    .line 353
    .line 354
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 355
    .line 356
    .line 357
    move-result-object v1

    .line 358
    invoke-interface {p3, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 362
    .line 363
    .line 364
    move-result-object p3

    .line 365
    invoke-interface {p3}, Ldb/d;->n()Ldb/c;

    .line 366
    .line 367
    .line 368
    move-result-object p3

    .line 369
    invoke-virtual {v0}, Lsb/b;->h1()[B

    .line 370
    .line 371
    .line 372
    move-result-object v0

    .line 373
    invoke-interface {p3, v0}, Ldb/c;->a([B)V

    .line 374
    .line 375
    .line 376
    throw p2
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 377
    :goto_7
    :try_start_9
    new-instance p3, LOb/g;

    .line 378
    .line 379
    invoke-direct {p3, p2}, LOb/g;-><init>(Ljava/lang/Throwable;)V

    .line 380
    .line 381
    .line 382
    throw p3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 383
    :goto_8
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 384
    .line 385
    .line 386
    move-result-object p3

    .line 387
    invoke-interface {p3}, Ldb/d;->n()Ldb/c;

    .line 388
    .line 389
    .line 390
    move-result-object p3

    .line 391
    invoke-virtual {p1}, Lsb/a;->f1()[B

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    invoke-interface {p3, p1}, Ldb/c;->a([B)V

    .line 396
    .line 397
    .line 398
    throw p2
.end method

.method public G1()Llb/i;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->C:Llb/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 2
    .line 3
    invoke-super {p0}, LOb/f;->H()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/net/Socket;->isClosed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public H0()[B
    .locals 3

    .line 1
    iget-object v0, p0, LLb/h0;->z:Llb/m;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    instance-of v2, v0, Lqb/n;

    .line 8
    .line 9
    if-eqz v2, :cond_1

    .line 10
    .line 11
    check-cast v0, Lqb/n;

    .line 12
    .line 13
    invoke-virtual {v0}, Lqb/n;->e1()Lqb/b;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v0, v0, Lqb/b;->r:[B

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    return-object v1
.end method

.method public H1()Llb/m;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/h0;->z:Llb/m;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/h0;->x:Ldb/d;

    .line 6
    .line 7
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ldb/i;->a0()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-long v0, v0

    .line 16
    invoke-virtual {p0, v0, v1}, LOb/f;->f(J)Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    iget-object v0, p0, LLb/h0;->z:Llb/m;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    new-instance v0, LLb/O;

    .line 28
    .line 29
    const-string v1, "Connection did not complete, failed to get negotiation response"

    .line 30
    .line 31
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw v0

    .line 35
    :goto_1
    new-instance v1, LLb/O;

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw v1
.end method

.method public H2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 23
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
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    instance-of v7, v0, Llb/f;

    .line 9
    .line 10
    if-eqz v7, :cond_2

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    move-object v7, v0

    .line 15
    check-cast v7, Llb/f;

    .line 16
    .line 17
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-interface {v7, v8}, Llb/f;->R(Ldb/d;)Llb/d;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-virtual/range {p0 .. p0}, LLb/h0;->o()Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-nez v7, :cond_1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    new-instance v0, Ljava/io/IOException;

    .line 34
    .line 35
    const-string v2, "Should not provide response argument for SMB2"

    .line 36
    .line 37
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_2
    invoke-interface/range {p1 .. p2}, Llb/b;->g0(Llb/d;)V

    .line 42
    .line 43
    .line 44
    :goto_0
    move-object/from16 v7, p2

    .line 45
    .line 46
    :goto_1
    if-eqz v7, :cond_2d

    .line 47
    .line 48
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 49
    .line 50
    .line 51
    move-result-object v8

    .line 52
    invoke-interface {v8}, Ldb/d;->b()Ldb/i;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    invoke-interface {v8}, Ldb/i;->q()I

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    move-object v9, v0

    .line 61
    :goto_2
    if-eqz v9, :cond_2a

    .line 62
    .line 63
    move-object v11, v9

    .line 64
    const/4 v12, 0x0

    .line 65
    const/4 v13, 0x0

    .line 66
    const/4 v14, 0x0

    .line 67
    :goto_3
    if-eqz v11, :cond_d

    .line 68
    .line 69
    add-int/2addr v12, v6

    .line 70
    invoke-interface {v11}, Llb/c;->size()I

    .line 71
    .line 72
    .line 73
    move-result v15

    .line 74
    invoke-interface {v11}, LOb/c;->o()I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    invoke-interface {v11}, Llb/c;->getNext()Llb/c;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    sget-object v16, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 83
    .line 84
    invoke-interface/range {v16 .. v16}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 85
    .line 86
    .line 87
    move-result v16

    .line 88
    if-eqz v16, :cond_3

    .line 89
    .line 90
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 91
    .line 92
    const-string v6, "%s costs %d avail %d (%s)"

    .line 93
    .line 94
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    move-result-object v18

    .line 98
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v18

    .line 102
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v19

    .line 106
    iget-object v5, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 107
    .line 108
    invoke-virtual {v5}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 109
    .line 110
    .line 111
    move-result v5

    .line 112
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    move/from16 v21, v12

    .line 117
    .line 118
    iget-object v12, v1, LOb/f;->b:Ljava/lang/String;

    .line 119
    .line 120
    move-object/from16 v22, v7

    .line 121
    .line 122
    const/4 v7, 0x4

    .line 123
    new-array v7, v7, [Ljava/lang/Object;

    .line 124
    .line 125
    const/16 v20, 0x0

    .line 126
    .line 127
    aput-object v18, v7, v20

    .line 128
    .line 129
    const/16 v17, 0x1

    .line 130
    .line 131
    aput-object v19, v7, v17

    .line 132
    .line 133
    const/16 v16, 0x2

    .line 134
    .line 135
    aput-object v5, v7, v16

    .line 136
    .line 137
    const/4 v5, 0x3

    .line 138
    aput-object v12, v7, v5

    .line 139
    .line 140
    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_3
    move-object/from16 v22, v7

    .line 149
    .line 150
    move/from16 v21, v12

    .line 151
    .line 152
    :goto_4
    if-eqz v3, :cond_4

    .line 153
    .line 154
    invoke-interface {v11, v3}, Llb/c;->d0(Llb/c;)Z

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    if-eqz v4, :cond_5

    .line 159
    .line 160
    :cond_4
    add-int v4, v13, v15

    .line 161
    .line 162
    if-ge v4, v8, :cond_5

    .line 163
    .line 164
    iget-object v5, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 165
    .line 166
    invoke-virtual {v5, v10}, Ljava/util/concurrent/Semaphore;->tryAcquire(I)Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    if-eqz v5, :cond_5

    .line 171
    .line 172
    move v13, v4

    .line 173
    move-object v14, v11

    .line 174
    move/from16 v12, v21

    .line 175
    .line 176
    move-object/from16 v7, v22

    .line 177
    .line 178
    const/4 v6, 0x1

    .line 179
    move-object v11, v3

    .line 180
    goto :goto_3

    .line 181
    :cond_5
    if-nez v14, :cond_6

    .line 182
    .line 183
    add-int/2addr v13, v15

    .line 184
    if-gt v13, v8, :cond_7

    .line 185
    .line 186
    :cond_6
    const/4 v3, 0x2

    .line 187
    const/4 v5, 0x3

    .line 188
    const/16 v20, 0x0

    .line 189
    .line 190
    goto :goto_5

    .line 191
    :cond_7
    new-instance v0, LLb/O;

    .line 192
    .line 193
    const-string v2, "Request size %d exceeds allowable size %d: %s"

    .line 194
    .line 195
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    const/4 v5, 0x3

    .line 204
    new-array v5, v5, [Ljava/lang/Object;

    .line 205
    .line 206
    const/16 v20, 0x0

    .line 207
    .line 208
    aput-object v3, v5, v20

    .line 209
    .line 210
    const/4 v3, 0x1

    .line 211
    aput-object v4, v5, v3

    .line 212
    .line 213
    const/4 v3, 0x2

    .line 214
    aput-object v11, v5, v3

    .line 215
    .line 216
    invoke-static {v2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0

    .line 224
    :goto_5
    if-nez v14, :cond_b

    .line 225
    .line 226
    :try_start_0
    invoke-virtual {v1, v11}, LLb/h0;->u(LOb/c;)I

    .line 227
    .line 228
    .line 229
    move-result v4

    .line 230
    int-to-long v6, v4

    .line 231
    sget-object v4, LLb/B;->b:LLb/B;

    .line 232
    .line 233
    invoke-interface {v2, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    if-eqz v4, :cond_8

    .line 238
    .line 239
    iget-object v4, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 240
    .line 241
    invoke-virtual {v4, v10}, Ljava/util/concurrent/Semaphore;->acquire(I)V

    .line 242
    .line 243
    .line 244
    goto :goto_6

    .line 245
    :catch_0
    move-exception v0

    .line 246
    goto :goto_a

    .line 247
    :cond_8
    iget-object v4, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 248
    .line 249
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 250
    .line 251
    invoke-virtual {v4, v10, v6, v7, v12}, Ljava/util/concurrent/Semaphore;->tryAcquire(IJLjava/util/concurrent/TimeUnit;)Z

    .line 252
    .line 253
    .line 254
    move-result v4

    .line 255
    if-eqz v4, :cond_a

    .line 256
    .line 257
    :goto_6
    monitor-enter v11
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 258
    :try_start_1
    invoke-interface {v11}, Llb/c;->J()Llb/c;

    .line 259
    .line 260
    .line 261
    move-result-object v10

    .line 262
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 263
    .line 264
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 265
    .line 266
    .line 267
    move-result v4

    .line 268
    if-eqz v4, :cond_9

    .line 269
    .line 270
    if-eqz v10, :cond_9

    .line 271
    .line 272
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 273
    .line 274
    new-instance v6, Ljava/lang/StringBuilder;

    .line 275
    .line 276
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 277
    .line 278
    .line 279
    const-string v7, "Insufficient credits, send only first "

    .line 280
    .line 281
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    const-string v7, " next is "

    .line 288
    .line 289
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 290
    .line 291
    .line 292
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v6

    .line 299
    invoke-interface {v4, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 300
    .line 301
    .line 302
    goto :goto_7

    .line 303
    :catchall_0
    move-exception v0

    .line 304
    goto :goto_9

    .line 305
    :cond_9
    :goto_7
    monitor-exit v11

    .line 306
    :goto_8
    move/from16 v12, v21

    .line 307
    .line 308
    goto :goto_b

    .line 309
    :goto_9
    monitor-exit v11
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 310
    :try_start_2
    throw v0

    .line 311
    :cond_a
    new-instance v0, LLb/O;

    .line 312
    .line 313
    const-string v2, "Failed to acquire credits in time"

    .line 314
    .line 315
    invoke-direct {v0, v2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    throw v0
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    .line 319
    :goto_a
    new-instance v2, Ljava/io/InterruptedIOException;

    .line 320
    .line 321
    const-string v3, "Interrupted while acquiring credits"

    .line 322
    .line 323
    invoke-direct {v2, v3}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 327
    .line 328
    .line 329
    throw v2

    .line 330
    :cond_b
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 331
    .line 332
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 333
    .line 334
    .line 335
    move-result v4

    .line 336
    if-eqz v4, :cond_c

    .line 337
    .line 338
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 339
    .line 340
    new-instance v6, Ljava/lang/StringBuilder;

    .line 341
    .line 342
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 343
    .line 344
    .line 345
    const-string v7, "Not enough credits, split at "

    .line 346
    .line 347
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 348
    .line 349
    .line 350
    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 351
    .line 352
    .line 353
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 354
    .line 355
    .line 356
    move-result-object v6

    .line 357
    invoke-interface {v4, v6}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    :cond_c
    monitor-enter v14

    .line 361
    :try_start_3
    invoke-interface {v14}, Llb/c;->J()Llb/c;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    monitor-exit v14

    .line 366
    goto :goto_8

    .line 367
    :catchall_1
    move-exception v0

    .line 368
    monitor-exit v14
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 369
    throw v0

    .line 370
    :cond_d
    move-object/from16 v22, v7

    .line 371
    .line 372
    const/4 v3, 0x2

    .line 373
    const/4 v5, 0x3

    .line 374
    const/16 v20, 0x0

    .line 375
    .line 376
    const/4 v10, 0x0

    .line 377
    :goto_b
    iget-object v4, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 378
    .line 379
    invoke-virtual {v4}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 380
    .line 381
    .line 382
    move-result v4

    .line 383
    rsub-int v4, v4, 0x200

    .line 384
    .line 385
    sub-int/2addr v4, v12

    .line 386
    const/4 v6, 0x1

    .line 387
    add-int/2addr v4, v6

    .line 388
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 393
    .line 394
    invoke-interface {v7}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 395
    .line 396
    .line 397
    move-result v7

    .line 398
    if-eqz v7, :cond_e

    .line 399
    .line 400
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 401
    .line 402
    new-instance v11, Ljava/lang/StringBuilder;

    .line 403
    .line 404
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 405
    .line 406
    .line 407
    const-string v13, "Request credits "

    .line 408
    .line 409
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 410
    .line 411
    .line 412
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v11

    .line 419
    invoke-interface {v7, v11}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 420
    .line 421
    .line 422
    :cond_e
    invoke-interface {v0, v4}, LOb/c;->s(I)V

    .line 423
    .line 424
    .line 425
    :try_start_4
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 426
    .line 427
    .line 428
    move-result-object v4

    .line 429
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 430
    .line 431
    invoke-interface {v7}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 432
    .line 433
    .line 434
    move-result v7

    .line 435
    if-eqz v7, :cond_f

    .line 436
    .line 437
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 438
    .line 439
    new-instance v11, Ljava/lang/StringBuilder;

    .line 440
    .line 441
    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    .line 442
    .line 443
    .line 444
    const-string v13, "Sending "

    .line 445
    .line 446
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v11

    .line 456
    invoke-interface {v7, v11}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    goto :goto_c

    .line 460
    :catchall_2
    move-exception v0

    .line 461
    goto/16 :goto_14

    .line 462
    .line 463
    :cond_f
    :goto_c
    invoke-super {v1, v9, v4, v2}, LOb/f;->p0(LOb/c;LOb/e;Ljava/util/Set;)LOb/e;

    .line 464
    .line 465
    .line 466
    move-result-object v4

    .line 467
    check-cast v4, Llb/d;

    .line 468
    .line 469
    invoke-virtual {v1, v9, v4}, LLb/h0;->N0(Llb/c;Llb/d;)Z

    .line 470
    .line 471
    .line 472
    move-result v7

    .line 473
    if-nez v7, :cond_18

    .line 474
    .line 475
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 476
    .line 477
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 478
    .line 479
    .line 480
    move-result v0

    .line 481
    if-eqz v0, :cond_10

    .line 482
    .line 483
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 484
    .line 485
    new-instance v2, Ljava/lang/StringBuilder;

    .line 486
    .line 487
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 488
    .line 489
    .line 490
    const-string v3, "Breaking on error "

    .line 491
    .line 492
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 493
    .line 494
    .line 495
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 496
    .line 497
    .line 498
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v2

    .line 502
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 503
    .line 504
    .line 505
    :cond_10
    const/4 v5, 0x0

    .line 506
    :goto_d
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 507
    .line 508
    .line 509
    move-result v0

    .line 510
    if-eqz v0, :cond_11

    .line 511
    .line 512
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 513
    .line 514
    const-string v2, "Async"

    .line 515
    .line 516
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 517
    .line 518
    .line 519
    goto :goto_e

    .line 520
    :cond_11
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    invoke-interface {v0}, LOb/e;->n0()Z

    .line 525
    .line 526
    .line 527
    move-result v2

    .line 528
    if-eqz v2, :cond_12

    .line 529
    .line 530
    invoke-interface {v0}, LOb/e;->O()I

    .line 531
    .line 532
    .line 533
    move-result v0

    .line 534
    add-int/2addr v5, v0

    .line 535
    :cond_12
    invoke-interface {v9}, Llb/c;->getNext()Llb/c;

    .line 536
    .line 537
    .line 538
    move-result-object v0

    .line 539
    if-nez v0, :cond_17

    .line 540
    .line 541
    :goto_e
    invoke-virtual/range {p0 .. p0}, LLb/h0;->W0()Z

    .line 542
    .line 543
    .line 544
    move-result v0

    .line 545
    if-nez v0, :cond_15

    .line 546
    .line 547
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    if-nez v0, :cond_15

    .line 552
    .line 553
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-interface {v0}, Llb/d;->j0()Z

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    if-nez v0, :cond_15

    .line 562
    .line 563
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    invoke-interface {v0}, LOb/e;->D()Z

    .line 568
    .line 569
    .line 570
    move-result v0

    .line 571
    if-nez v0, :cond_15

    .line 572
    .line 573
    if-nez v5, :cond_15

    .line 574
    .line 575
    iget-object v0, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 576
    .line 577
    invoke-virtual {v0}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 578
    .line 579
    .line 580
    move-result v0

    .line 581
    if-gtz v0, :cond_14

    .line 582
    .line 583
    if-lez v12, :cond_13

    .line 584
    .line 585
    goto :goto_f

    .line 586
    :cond_13
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 587
    .line 588
    new-instance v2, Ljava/lang/StringBuilder;

    .line 589
    .line 590
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 591
    .line 592
    .line 593
    const-string v3, "Server "

    .line 594
    .line 595
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 596
    .line 597
    .line 598
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    const-string v3, " took away all our credits"

    .line 602
    .line 603
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v2

    .line 610
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 611
    .line 612
    .line 613
    goto/16 :goto_19

    .line 614
    .line 615
    :cond_14
    :goto_f
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 616
    .line 617
    new-instance v2, Ljava/lang/StringBuilder;

    .line 618
    .line 619
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 620
    .line 621
    .line 622
    const-string v3, "Server "

    .line 623
    .line 624
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 625
    .line 626
    .line 627
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 628
    .line 629
    .line 630
    const-string v3, " returned zero credits for "

    .line 631
    .line 632
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 633
    .line 634
    .line 635
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 636
    .line 637
    .line 638
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 643
    .line 644
    .line 645
    goto/16 :goto_19

    .line 646
    .line 647
    :cond_15
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 648
    .line 649
    .line 650
    move-result v0

    .line 651
    if-nez v0, :cond_2b

    .line 652
    .line 653
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 654
    .line 655
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 656
    .line 657
    .line 658
    move-result v0

    .line 659
    if-eqz v0, :cond_16

    .line 660
    .line 661
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 662
    .line 663
    new-instance v2, Ljava/lang/StringBuilder;

    .line 664
    .line 665
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 666
    .line 667
    .line 668
    const-string v3, "Adding credits "

    .line 669
    .line 670
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 671
    .line 672
    .line 673
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 674
    .line 675
    .line 676
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 677
    .line 678
    .line 679
    move-result-object v2

    .line 680
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 681
    .line 682
    .line 683
    :cond_16
    iget-object v0, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 684
    .line 685
    invoke-virtual {v0, v5}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 686
    .line 687
    .line 688
    goto/16 :goto_19

    .line 689
    .line 690
    :cond_17
    move-object v9, v0

    .line 691
    goto/16 :goto_d

    .line 692
    .line 693
    :cond_18
    if-eqz v10, :cond_19

    .line 694
    .line 695
    :try_start_5
    invoke-interface {v4, v10}, Llb/d;->V(Llb/c;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 696
    .line 697
    .line 698
    :cond_19
    const/4 v4, 0x0

    .line 699
    :goto_10
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 700
    .line 701
    .line 702
    move-result v7

    .line 703
    if-eqz v7, :cond_1a

    .line 704
    .line 705
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 706
    .line 707
    const-string v11, "Async"

    .line 708
    .line 709
    invoke-interface {v7, v11}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 710
    .line 711
    .line 712
    goto :goto_11

    .line 713
    :cond_1a
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 714
    .line 715
    .line 716
    move-result-object v7

    .line 717
    invoke-interface {v7}, LOb/e;->n0()Z

    .line 718
    .line 719
    .line 720
    move-result v11

    .line 721
    if-eqz v11, :cond_1b

    .line 722
    .line 723
    invoke-interface {v7}, LOb/e;->O()I

    .line 724
    .line 725
    .line 726
    move-result v7

    .line 727
    add-int/2addr v4, v7

    .line 728
    :cond_1b
    invoke-interface {v9}, Llb/c;->getNext()Llb/c;

    .line 729
    .line 730
    .line 731
    move-result-object v7

    .line 732
    if-nez v7, :cond_21

    .line 733
    .line 734
    :goto_11
    invoke-virtual/range {p0 .. p0}, LLb/h0;->W0()Z

    .line 735
    .line 736
    .line 737
    move-result v7

    .line 738
    if-nez v7, :cond_1e

    .line 739
    .line 740
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 741
    .line 742
    .line 743
    move-result v7

    .line 744
    if-nez v7, :cond_1e

    .line 745
    .line 746
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 747
    .line 748
    .line 749
    move-result-object v7

    .line 750
    invoke-interface {v7}, Llb/d;->j0()Z

    .line 751
    .line 752
    .line 753
    move-result v7

    .line 754
    if-nez v7, :cond_1e

    .line 755
    .line 756
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 757
    .line 758
    .line 759
    move-result-object v7

    .line 760
    invoke-interface {v7}, LOb/e;->D()Z

    .line 761
    .line 762
    .line 763
    move-result v7

    .line 764
    if-nez v7, :cond_1e

    .line 765
    .line 766
    if-nez v4, :cond_1e

    .line 767
    .line 768
    iget-object v4, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 769
    .line 770
    invoke-virtual {v4}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 771
    .line 772
    .line 773
    move-result v4

    .line 774
    if-gtz v4, :cond_1d

    .line 775
    .line 776
    if-lez v12, :cond_1c

    .line 777
    .line 778
    goto :goto_12

    .line 779
    :cond_1c
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 780
    .line 781
    new-instance v7, Ljava/lang/StringBuilder;

    .line 782
    .line 783
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 784
    .line 785
    .line 786
    const-string v9, "Server "

    .line 787
    .line 788
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 789
    .line 790
    .line 791
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 792
    .line 793
    .line 794
    const-string v9, " took away all our credits"

    .line 795
    .line 796
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 797
    .line 798
    .line 799
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 800
    .line 801
    .line 802
    move-result-object v7

    .line 803
    invoke-interface {v4, v7}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 804
    .line 805
    .line 806
    goto :goto_13

    .line 807
    :cond_1d
    :goto_12
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 808
    .line 809
    new-instance v7, Ljava/lang/StringBuilder;

    .line 810
    .line 811
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 812
    .line 813
    .line 814
    const-string v11, "Server "

    .line 815
    .line 816
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 817
    .line 818
    .line 819
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 820
    .line 821
    .line 822
    const-string v11, " returned zero credits for "

    .line 823
    .line 824
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 825
    .line 826
    .line 827
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 828
    .line 829
    .line 830
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 831
    .line 832
    .line 833
    move-result-object v7

    .line 834
    invoke-interface {v4, v7}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 835
    .line 836
    .line 837
    goto :goto_13

    .line 838
    :cond_1e
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 839
    .line 840
    .line 841
    move-result v7

    .line 842
    if-nez v7, :cond_20

    .line 843
    .line 844
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 845
    .line 846
    invoke-interface {v7}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 847
    .line 848
    .line 849
    move-result v7

    .line 850
    if-eqz v7, :cond_1f

    .line 851
    .line 852
    sget-object v7, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 853
    .line 854
    new-instance v9, Ljava/lang/StringBuilder;

    .line 855
    .line 856
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 857
    .line 858
    .line 859
    const-string v11, "Adding credits "

    .line 860
    .line 861
    invoke-virtual {v9, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 862
    .line 863
    .line 864
    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 865
    .line 866
    .line 867
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 868
    .line 869
    .line 870
    move-result-object v9

    .line 871
    invoke-interface {v7, v9}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 872
    .line 873
    .line 874
    :cond_1f
    iget-object v7, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 875
    .line 876
    invoke-virtual {v7, v4}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 877
    .line 878
    .line 879
    :cond_20
    :goto_13
    move-object v9, v10

    .line 880
    move-object/from16 v7, v22

    .line 881
    .line 882
    goto/16 :goto_2

    .line 883
    .line 884
    :cond_21
    move-object v9, v7

    .line 885
    goto/16 :goto_10

    .line 886
    .line 887
    :goto_14
    const/4 v5, 0x0

    .line 888
    :goto_15
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 889
    .line 890
    .line 891
    move-result v2

    .line 892
    if-eqz v2, :cond_22

    .line 893
    .line 894
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 895
    .line 896
    const-string v3, "Async"

    .line 897
    .line 898
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 899
    .line 900
    .line 901
    goto :goto_16

    .line 902
    :cond_22
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 903
    .line 904
    .line 905
    move-result-object v2

    .line 906
    invoke-interface {v2}, LOb/e;->n0()Z

    .line 907
    .line 908
    .line 909
    move-result v3

    .line 910
    if-eqz v3, :cond_23

    .line 911
    .line 912
    invoke-interface {v2}, LOb/e;->O()I

    .line 913
    .line 914
    .line 915
    move-result v2

    .line 916
    add-int/2addr v5, v2

    .line 917
    :cond_23
    invoke-interface {v9}, Llb/c;->getNext()Llb/c;

    .line 918
    .line 919
    .line 920
    move-result-object v2

    .line 921
    if-nez v2, :cond_29

    .line 922
    .line 923
    :goto_16
    invoke-virtual/range {p0 .. p0}, LLb/h0;->W0()Z

    .line 924
    .line 925
    .line 926
    move-result v2

    .line 927
    if-nez v2, :cond_26

    .line 928
    .line 929
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 930
    .line 931
    .line 932
    move-result v2

    .line 933
    if-nez v2, :cond_26

    .line 934
    .line 935
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 936
    .line 937
    .line 938
    move-result-object v2

    .line 939
    invoke-interface {v2}, Llb/d;->j0()Z

    .line 940
    .line 941
    .line 942
    move-result v2

    .line 943
    if-nez v2, :cond_26

    .line 944
    .line 945
    invoke-interface {v9}, Llb/b;->getResponse()Llb/d;

    .line 946
    .line 947
    .line 948
    move-result-object v2

    .line 949
    invoke-interface {v2}, LOb/e;->D()Z

    .line 950
    .line 951
    .line 952
    move-result v2

    .line 953
    if-nez v2, :cond_26

    .line 954
    .line 955
    if-nez v5, :cond_26

    .line 956
    .line 957
    iget-object v2, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 958
    .line 959
    invoke-virtual {v2}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 960
    .line 961
    .line 962
    move-result v2

    .line 963
    if-gtz v2, :cond_25

    .line 964
    .line 965
    if-lez v12, :cond_24

    .line 966
    .line 967
    goto :goto_17

    .line 968
    :cond_24
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 969
    .line 970
    new-instance v3, Ljava/lang/StringBuilder;

    .line 971
    .line 972
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 973
    .line 974
    .line 975
    const-string v4, "Server "

    .line 976
    .line 977
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 978
    .line 979
    .line 980
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 981
    .line 982
    .line 983
    const-string v4, " took away all our credits"

    .line 984
    .line 985
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 986
    .line 987
    .line 988
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 989
    .line 990
    .line 991
    move-result-object v3

    .line 992
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 993
    .line 994
    .line 995
    goto :goto_18

    .line 996
    :cond_25
    :goto_17
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 997
    .line 998
    new-instance v3, Ljava/lang/StringBuilder;

    .line 999
    .line 1000
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1001
    .line 1002
    .line 1003
    const-string v4, "Server "

    .line 1004
    .line 1005
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1009
    .line 1010
    .line 1011
    const-string v4, " returned zero credits for "

    .line 1012
    .line 1013
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1014
    .line 1015
    .line 1016
    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    .line 1019
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v3

    .line 1023
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 1024
    .line 1025
    .line 1026
    goto :goto_18

    .line 1027
    :cond_26
    invoke-interface {v9}, Llb/c;->a0()Z

    .line 1028
    .line 1029
    .line 1030
    move-result v2

    .line 1031
    if-nez v2, :cond_28

    .line 1032
    .line 1033
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 1034
    .line 1035
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 1036
    .line 1037
    .line 1038
    move-result v2

    .line 1039
    if-eqz v2, :cond_27

    .line 1040
    .line 1041
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 1042
    .line 1043
    new-instance v3, Ljava/lang/StringBuilder;

    .line 1044
    .line 1045
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 1046
    .line 1047
    .line 1048
    const-string v4, "Adding credits "

    .line 1049
    .line 1050
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1051
    .line 1052
    .line 1053
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1054
    .line 1055
    .line 1056
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v3

    .line 1060
    invoke-interface {v2, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 1061
    .line 1062
    .line 1063
    :cond_27
    iget-object v2, v1, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 1064
    .line 1065
    invoke-virtual {v2, v5}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 1066
    .line 1067
    .line 1068
    :cond_28
    :goto_18
    throw v0

    .line 1069
    :cond_29
    move-object v9, v2

    .line 1070
    goto/16 :goto_15

    .line 1071
    .line 1072
    :cond_2a
    move-object/from16 v22, v7

    .line 1073
    .line 1074
    :cond_2b
    :goto_19
    invoke-interface/range {v22 .. v22}, LOb/e;->n0()Z

    .line 1075
    .line 1076
    .line 1077
    move-result v0

    .line 1078
    if-eqz v0, :cond_2c

    .line 1079
    .line 1080
    return-object v22

    .line 1081
    :cond_2c
    new-instance v0, Ljava/io/IOException;

    .line 1082
    .line 1083
    const-string v2, "No response"

    .line 1084
    .line 1085
    invoke-interface/range {v22 .. v22}, LOb/e;->getException()Ljava/lang/Exception;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v3

    .line 1089
    invoke-direct {v0, v2, v3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 1090
    .line 1091
    .line 1092
    throw v0

    .line 1093
    :cond_2d
    new-instance v0, Ljava/io/IOException;

    .line 1094
    .line 1095
    const-string v2, "Invalid response"

    .line 1096
    .line 1097
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 1098
    .line 1099
    .line 1100
    throw v0
.end method

.method public final I0(LOb/e;Ljava/lang/String;Llb/g;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;,
            LLb/d;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ldb/i;->p0()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-interface {p3}, Llb/g;->getServer()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-interface {p3}, Llb/g;->getDomain()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    const/4 v7, 0x1

    .line 29
    move-object v2, p0

    .line 30
    move-object v4, p2

    .line 31
    invoke-virtual/range {v2 .. v7}, LLb/h0;->J2(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception p1

    .line 37
    new-instance p2, LLb/O;

    .line 38
    .line 39
    const-string p3, "Failed to get DFS referral"

    .line 40
    .line 41
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    throw p2

    .line 45
    :cond_0
    move-object v0, v1

    .line 46
    :goto_0
    if-nez v0, :cond_2

    .line 47
    .line 48
    sget-object p2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 49
    .line 50
    invoke-interface {p2}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_1

    .line 55
    .line 56
    sget-object p2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 57
    .line 58
    new-instance p3, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    const-string v0, "Error code: 0x"

    .line 64
    .line 65
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-interface {p1}, LOb/e;->U()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/16 v2, 0x8

    .line 73
    .line 74
    invoke-static {v0, v2}, LNb/e;->c(II)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p3

    .line 85
    invoke-interface {p2, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_1
    new-instance p2, LLb/O;

    .line 89
    .line 90
    invoke-interface {p1}, LOb/e;->U()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-direct {p2, p1, v1}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 95
    .line 96
    .line 97
    throw p2

    .line 98
    :cond_2
    invoke-interface {p3}, Llb/g;->getDomain()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    invoke-interface {p1}, Ldb/i;->k0()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_3

    .line 117
    .line 118
    instance-of p1, v0, Lmb/a;

    .line 119
    .line 120
    if-eqz p1, :cond_3

    .line 121
    .line 122
    move-object p1, v0

    .line 123
    check-cast p1, Lmb/a;

    .line 124
    .line 125
    invoke-interface {p3}, Llb/g;->getDomain()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p3

    .line 129
    invoke-virtual {p1, p3}, Lmb/a;->n(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    :cond_3
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 133
    .line 134
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_4

    .line 139
    .line 140
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 141
    .line 142
    new-instance p3, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 145
    .line 146
    .line 147
    const-string v1, "Got referral "

    .line 148
    .line 149
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object p3

    .line 159
    invoke-interface {p1, p3}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    :cond_4
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-interface {p1}, Ldb/d;->i()Ldb/m;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 171
    .line 172
    .line 173
    move-result-object p3

    .line 174
    invoke-interface {p1, p3, p2, v0}, Ldb/m;->d(Ldb/d;Ljava/lang/String;Ldb/l;)V

    .line 175
    .line 176
    .line 177
    new-instance p1, LLb/d;

    .line 178
    .line 179
    invoke-direct {p1, v0}, LLb/d;-><init>(Ldb/l;)V

    .line 180
    .line 181
    .line 182
    throw p1
.end method

.method public I1()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->v:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public I2()I
    .locals 1

    .line 1
    iget-object v0, p0, LOb/f;->g:Ljava/util/Map;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public J1()[B
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->H:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public J2(Ldb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ldb/l;
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p4

    .line 4
    .line 5
    move/from16 v2, p5

    .line 6
    .line 7
    sget-object v3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 8
    .line 9
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    sget-object v3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 16
    .line 17
    new-instance v4, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v5, "Resolving DFS path "

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v3, v4}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    const/4 v4, 0x1

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x2

    .line 44
    if-lt v3, v6, :cond_1

    .line 45
    .line 46
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    const/16 v7, 0x5c

    .line 51
    .line 52
    if-ne v3, v7, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0, v4}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-eq v3, v7, :cond_2

    .line 59
    .line 60
    :cond_1
    move-object/from16 v3, p0

    .line 61
    .line 62
    move-object/from16 v7, p1

    .line 63
    .line 64
    move-object/from16 v8, p3

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    new-instance v1, LLb/O;

    .line 68
    .line 69
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v3, "Path must not start with double slash: "

    .line 75
    .line 76
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-direct {v1, v0}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v1

    .line 90
    :goto_0
    invoke-virtual {v3, v7, v8, v1}, LLb/h0;->V1(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/f0;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    :try_start_0
    invoke-virtual {v8}, LLb/f0;->s()LLb/h0;

    .line 95
    .line 96
    .line 97
    move-result-object v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 98
    :try_start_1
    const-string v10, "IPC$"

    .line 99
    .line 100
    const/4 v11, 0x0

    .line 101
    invoke-virtual {v8, v10, v11}, LLb/f0;->k(Ljava/lang/String;Ljava/lang/String;)LLb/o0;

    .line 102
    .line 103
    .line 104
    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 105
    :try_start_2
    new-instance v12, Lmb/c;

    .line 106
    .line 107
    const/4 v13, 0x3

    .line 108
    invoke-direct {v12, v0, v13}, Lmb/c;-><init>(Ljava/lang/String;I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual/range {p0 .. p0}, LLb/h0;->o()Z

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    if-eqz v13, :cond_3

    .line 116
    .line 117
    new-instance v13, Lzb/a;

    .line 118
    .line 119
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    const v15, 0x60194

    .line 124
    .line 125
    .line 126
    invoke-direct {v13, v14, v15}, Lzb/a;-><init>(Ldb/i;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v13, v4}, Lzb/a;->f1(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v13, v12}, Lzb/a;->g1(Ldb/p;)V

    .line 133
    .line 134
    .line 135
    new-array v4, v5, [LLb/B;

    .line 136
    .line 137
    invoke-virtual {v10, v13, v4}, LLb/o0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    check-cast v4, Lzb/b;

    .line 142
    .line 143
    const-class v12, Lmb/d;

    .line 144
    .line 145
    invoke-virtual {v4, v12}, Lzb/b;->i1(Ljava/lang/Class;)Ldb/k;

    .line 146
    .line 147
    .line 148
    move-result-object v4

    .line 149
    check-cast v4, Lmb/d;

    .line 150
    .line 151
    goto :goto_1

    .line 152
    :catchall_0
    move-exception v0

    .line 153
    move-object v1, v0

    .line 154
    goto/16 :goto_6

    .line 155
    .line 156
    :cond_3
    new-instance v4, Lub/e;

    .line 157
    .line 158
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 159
    .line 160
    .line 161
    move-result-object v12

    .line 162
    invoke-direct {v4, v12}, Lub/e;-><init>(Ldb/i;)V

    .line 163
    .line 164
    .line 165
    new-instance v12, Lub/d;

    .line 166
    .line 167
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 168
    .line 169
    .line 170
    move-result-object v13

    .line 171
    invoke-direct {v12, v13, v0}, Lub/d;-><init>(Ldb/i;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v10, v12, v4}, LLb/o0;->a0(Llb/c;Llb/d;)Llb/d;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4}, Lub/e;->r1()Lmb/d;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    :goto_1
    invoke-virtual {v4}, Lmb/d;->d()I

    .line 182
    .line 183
    .line 184
    move-result v12
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 185
    if-nez v12, :cond_6

    .line 186
    .line 187
    if-eqz v10, :cond_4

    .line 188
    .line 189
    :try_start_3
    invoke-virtual {v10}, LLb/o0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :catchall_1
    move-exception v0

    .line 194
    move-object v1, v0

    .line 195
    goto/16 :goto_8

    .line 196
    .line 197
    :cond_4
    :goto_2
    if-eqz v9, :cond_5

    .line 198
    .line 199
    :try_start_4
    invoke-virtual {v9}, LOb/f;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :catchall_2
    move-exception v0

    .line 204
    move-object v1, v0

    .line 205
    goto/16 :goto_a

    .line 206
    .line 207
    :cond_5
    :goto_3
    invoke-virtual {v8}, LLb/f0;->close()V

    .line 208
    .line 209
    .line 210
    return-object v11

    .line 211
    :cond_6
    if-eqz v2, :cond_7

    .line 212
    .line 213
    :try_start_5
    invoke-virtual {v4}, Lmb/d;->d()I

    .line 214
    .line 215
    .line 216
    move-result v12

    .line 217
    if-ge v12, v2, :cond_8

    .line 218
    .line 219
    :cond_7
    invoke-virtual {v4}, Lmb/d;->d()I

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    :cond_8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 224
    .line 225
    .line 226
    move-result-wide v12

    .line 227
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    invoke-interface {v7}, Ldb/i;->H()J

    .line 232
    .line 233
    .line 234
    move-result-wide v14

    .line 235
    const-wide/16 v16, 0x3e8

    .line 236
    .line 237
    mul-long v14, v14, v16

    .line 238
    .line 239
    add-long/2addr v12, v14

    .line 240
    invoke-virtual {v4}, Lmb/d;->h()[Lmb/e;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    :goto_4
    if-ge v5, v2, :cond_b

    .line 245
    .line 246
    aget-object v14, v7, v5

    .line 247
    .line 248
    invoke-virtual {v4}, Lmb/d;->f()I

    .line 249
    .line 250
    .line 251
    move-result v15

    .line 252
    invoke-static {v14, v0, v12, v13, v15}, Lmb/a;->r(Lmb/e;Ljava/lang/String;JI)Lmb/a;

    .line 253
    .line 254
    .line 255
    move-result-object v14

    .line 256
    invoke-virtual {v14, v1}, Lmb/a;->w(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v4}, Lmb/d;->i()I

    .line 260
    .line 261
    .line 262
    move-result v15

    .line 263
    and-int/2addr v15, v6

    .line 264
    if-nez v15, :cond_9

    .line 265
    .line 266
    invoke-virtual {v14}, Lmb/a;->s()I

    .line 267
    .line 268
    .line 269
    move-result v15

    .line 270
    and-int/2addr v15, v6

    .line 271
    if-nez v15, :cond_9

    .line 272
    .line 273
    sget-object v15, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 274
    .line 275
    new-instance v6, Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 278
    .line 279
    .line 280
    const-string v0, "Non-root referral is not final "

    .line 281
    .line 282
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 283
    .line 284
    .line 285
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    invoke-interface {v15, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    invoke-virtual {v14}, Lmb/a;->u()V

    .line 296
    .line 297
    .line 298
    :cond_9
    if-nez v11, :cond_a

    .line 299
    .line 300
    goto :goto_5

    .line 301
    :cond_a
    invoke-virtual {v11, v14}, Lmb/a;->k(Lmb/b;)V

    .line 302
    .line 303
    .line 304
    :goto_5
    add-int/lit8 v5, v5, 0x1

    .line 305
    .line 306
    move-object/from16 v0, p2

    .line 307
    .line 308
    move-object v11, v14

    .line 309
    const/4 v6, 0x2

    .line 310
    goto :goto_4

    .line 311
    :cond_b
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 312
    .line 313
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_c

    .line 318
    .line 319
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 320
    .line 321
    new-instance v1, Ljava/lang/StringBuilder;

    .line 322
    .line 323
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 324
    .line 325
    .line 326
    const-string v2, "Got referral "

    .line 327
    .line 328
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 329
    .line 330
    .line 331
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 332
    .line 333
    .line 334
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 335
    .line 336
    .line 337
    move-result-object v1

    .line 338
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 339
    .line 340
    .line 341
    :cond_c
    if-eqz v10, :cond_d

    .line 342
    .line 343
    :try_start_6
    invoke-virtual {v10}, LLb/o0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 344
    .line 345
    .line 346
    :cond_d
    if-eqz v9, :cond_e

    .line 347
    .line 348
    :try_start_7
    invoke-virtual {v9}, LOb/f;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 349
    .line 350
    .line 351
    :cond_e
    invoke-virtual {v8}, LLb/f0;->close()V

    .line 352
    .line 353
    .line 354
    return-object v11

    .line 355
    :goto_6
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 356
    :catchall_3
    move-exception v0

    .line 357
    move-object v2, v0

    .line 358
    if-eqz v10, :cond_f

    .line 359
    .line 360
    :try_start_9
    invoke-virtual {v10}, LLb/o0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 361
    .line 362
    .line 363
    goto :goto_7

    .line 364
    :catchall_4
    move-exception v0

    .line 365
    move-object v4, v0

    .line 366
    :try_start_a
    invoke-virtual {v1, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 367
    .line 368
    .line 369
    :cond_f
    :goto_7
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 370
    :goto_8
    :try_start_b
    throw v1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 371
    :catchall_5
    move-exception v0

    .line 372
    move-object v2, v0

    .line 373
    if-eqz v9, :cond_10

    .line 374
    .line 375
    :try_start_c
    invoke-virtual {v9}, LOb/f;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 376
    .line 377
    .line 378
    goto :goto_9

    .line 379
    :catchall_6
    move-exception v0

    .line 380
    move-object v4, v0

    .line 381
    :try_start_d
    invoke-virtual {v1, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 382
    .line 383
    .line 384
    :cond_10
    :goto_9
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    .line 385
    :goto_a
    :try_start_e
    throw v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 386
    :catchall_7
    move-exception v0

    .line 387
    move-object v2, v0

    .line 388
    if-eqz v8, :cond_11

    .line 389
    .line 390
    :try_start_f
    invoke-virtual {v8}, LLb/f0;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 391
    .line 392
    .line 393
    goto :goto_b

    .line 394
    :catchall_8
    move-exception v0

    .line 395
    move-object v4, v0

    .line 396
    invoke-virtual {v1, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 397
    .line 398
    .line 399
    :cond_11
    :goto_b
    throw v2
.end method

.method public L2(Llb/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/h0;->C:Llb/i;

    .line 2
    .line 3
    return-void
.end method

.method public final N0(Llb/c;Llb/d;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;)Z"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :goto_0
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-boolean p2, p0, LLb/h0;->k:Z

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    move-object p2, p1

    .line 9
    check-cast p2, Lvb/b;

    .line 10
    .line 11
    invoke-interface {p1}, Llb/b;->getResponse()Llb/d;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, p2, v1}, LLb/h0;->S0(Lvb/b;LOb/e;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    return v0

    .line 22
    :cond_0
    move-object p2, p1

    .line 23
    check-cast p2, Lpb/c;

    .line 24
    .line 25
    invoke-interface {p1}, Llb/b;->getResponse()Llb/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lpb/c;

    .line 30
    .line 31
    invoke-virtual {p0, p2, v1}, LLb/h0;->P0(Lpb/c;Lpb/c;)Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p2, :cond_1

    .line 36
    .line 37
    return v0

    .line 38
    :cond_1
    invoke-interface {p1}, Llb/c;->getNext()Llb/c;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    const/4 p1, 0x1

    .line 44
    return p1
.end method

.method public P0(Lpb/c;Lpb/c;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x30002

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    const v0, -0x3ffffda9    # -2.0001428f

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v0}, Lpb/c;->L0(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, LLb/O;->e(I)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p2, v0}, Lpb/c;->L0(I)V

    .line 26
    .line 27
    .line 28
    :goto_0
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    sparse-switch v0, :sswitch_data_0

    .line 35
    .line 36
    .line 37
    packed-switch v0, :pswitch_data_0

    .line 38
    .line 39
    .line 40
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 41
    .line 42
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 49
    .line 50
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    const-string v2, "Error code: 0x"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    const/16 v3, 0x8

    .line 65
    .line 66
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, " for "

    .line 74
    .line 75
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-interface {v0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    new-instance p1, LLb/O;

    .line 97
    .line 98
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    const/4 v0, 0x0

    .line 103
    invoke-direct {p1, p2, v0}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :sswitch_0
    new-instance p1, LLb/q0;

    .line 108
    .line 109
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 110
    .line 111
    .line 112
    throw p1

    .line 113
    :sswitch_1
    invoke-virtual {p1}, Lpb/c;->getPath()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    invoke-virtual {p0, p2, v0, p1}, LLb/h0;->I0(LOb/e;Ljava/lang/String;Llb/g;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :pswitch_0
    :sswitch_2
    new-instance p1, LLb/K;

    .line 122
    .line 123
    invoke-virtual {p2}, Lpb/c;->U()I

    .line 124
    .line 125
    .line 126
    move-result p2

    .line 127
    invoke-direct {p1, p2}, LLb/K;-><init>(I)V

    .line 128
    .line 129
    .line 130
    throw p1

    .line 131
    :goto_1
    :sswitch_3
    const/4 p1, 0x0

    .line 132
    goto :goto_2

    .line 133
    :cond_2
    :sswitch_4
    const/4 p1, 0x1

    .line 134
    :goto_2
    invoke-virtual {p2}, Lpb/c;->x()Z

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    if-nez p2, :cond_3

    .line 139
    .line 140
    return p1

    .line 141
    :cond_3
    new-instance p1, LLb/O;

    .line 142
    .line 143
    const-string p2, "Signature verification failed."

    .line 144
    .line 145
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw p1

    .line 149
    :sswitch_data_0
    .sparse-switch
        -0x7ffffffb -> :sswitch_3
        -0x3fffffea -> :sswitch_3
        -0x3fffffde -> :sswitch_2
        -0x3fffff96 -> :sswitch_2
        -0x3fffff5e -> :sswitch_1
        -0x3fffff45 -> :sswitch_0
        -0x3ffffe74 -> :sswitch_2
        -0x3ffffdcc -> :sswitch_2
        -0x3ffffda9 -> :sswitch_1
        0x0 -> :sswitch_4
    .end sparse-switch

    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    :pswitch_data_0
    .packed-switch -0x3fffff93
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public P1(LBb/f;)I
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/h0;->y:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, LBb/f;->C()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 p1, 0x3

    .line 17
    :goto_1
    return p1
.end method

.method public P2()V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/h0;->x:Ldb/d;

    .line 2
    .line 3
    new-instance v1, LGb/b;

    .line 4
    .line 5
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, p0, LLb/h0;->n:Ldb/b;

    .line 10
    .line 11
    invoke-interface {v3}, Ldb/b;->h()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    const/16 v4, 0x20

    .line 16
    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct {v1, v2, v3, v4, v5}, LGb/b;-><init>(Ldb/i;Ljava/lang/String;ILjava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    new-instance v2, Ljava/net/Socket;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/net/Socket;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 27
    .line 28
    iget-object v3, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 29
    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    new-instance v3, Ljava/net/InetSocketAddress;

    .line 33
    .line 34
    iget-object v4, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 35
    .line 36
    iget v5, p0, LLb/h0;->m:I

    .line 37
    .line 38
    invoke-direct {v3, v4, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Ljava/net/Socket;->bind(Ljava/net/SocketAddress;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 45
    .line 46
    new-instance v3, Ljava/net/InetSocketAddress;

    .line 47
    .line 48
    iget-object v4, p0, LLb/h0;->n:Ldb/b;

    .line 49
    .line 50
    invoke-interface {v4}, Ldb/b;->e()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const/16 v5, 0x8b

    .line 55
    .line 56
    invoke-direct {v3, v4, v5}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-interface {v4}, Ldb/i;->d0()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    invoke-virtual {v2, v3, v4}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 71
    .line 72
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-interface {v3}, Ldb/i;->w()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    invoke-virtual {v2, v3}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    iput-object v2, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 90
    .line 91
    iget-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iput-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 98
    .line 99
    new-instance v2, LGb/k;

    .line 100
    .line 101
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-interface {v0}, Ldb/d;->g()Ldb/r;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    invoke-interface {v4}, Ldb/r;->getLocalName()Ldb/t;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    invoke-direct {v2, v3, v1, v4}, LGb/k;-><init>(Ldb/i;Ldb/t;Ldb/t;)V

    .line 114
    .line 115
    .line 116
    iget-object v3, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 117
    .line 118
    iget-object v4, p0, LLb/h0;->t:[B

    .line 119
    .line 120
    const/4 v5, 0x0

    .line 121
    invoke-virtual {v2, v4, v5}, LGb/m;->m([BI)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    invoke-virtual {v3, v4, v5, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 126
    .line 127
    .line 128
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 129
    .line 130
    iget-object v3, p0, LLb/h0;->t:[B

    .line 131
    .line 132
    const/4 v4, 0x4

    .line 133
    invoke-static {v2, v3, v5, v4}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-lt v2, v4, :cond_8

    .line 138
    .line 139
    iget-object v2, p0, LLb/h0;->t:[B

    .line 140
    .line 141
    aget-byte v2, v2, v5

    .line 142
    .line 143
    and-int/lit16 v2, v2, 0xff

    .line 144
    .line 145
    const/4 v3, -0x1

    .line 146
    const/4 v4, 0x2

    .line 147
    const/4 v6, 0x1

    .line 148
    if-eq v2, v3, :cond_7

    .line 149
    .line 150
    const/16 v3, 0x82

    .line 151
    .line 152
    if-eq v2, v3, :cond_5

    .line 153
    .line 154
    const/16 v7, 0x83

    .line 155
    .line 156
    if-ne v2, v7, :cond_4

    .line 157
    .line 158
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 159
    .line 160
    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    and-int/lit16 v2, v2, 0xff

    .line 165
    .line 166
    const/16 v5, 0x80

    .line 167
    .line 168
    if-eq v2, v5, :cond_2

    .line 169
    .line 170
    if-ne v2, v3, :cond_1

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_1
    invoke-virtual {p0, v6}, LOb/f;->g(Z)Z

    .line 174
    .line 175
    .line 176
    new-instance v0, LGb/h;

    .line 177
    .line 178
    invoke-direct {v0, v4, v2}, LGb/h;-><init>(II)V

    .line 179
    .line 180
    .line 181
    throw v0

    .line 182
    :cond_2
    :goto_1
    iget-object v2, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 183
    .line 184
    invoke-virtual {v2}, Ljava/net/Socket;->close()V

    .line 185
    .line 186
    .line 187
    iget-object v2, p0, LLb/h0;->n:Ldb/b;

    .line 188
    .line 189
    invoke-interface {v2, v0}, Ldb/b;->c(Ldb/d;)Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    iput-object v2, v1, LGb/b;->a:Ljava/lang/String;

    .line 194
    .line 195
    if-eqz v2, :cond_3

    .line 196
    .line 197
    goto/16 :goto_0

    .line 198
    .line 199
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 200
    .line 201
    new-instance v1, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 204
    .line 205
    .line 206
    const-string v2, "Failed to establish session with "

    .line 207
    .line 208
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    iget-object v2, p0, LLb/h0;->n:Ldb/b;

    .line 212
    .line 213
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0

    .line 224
    :cond_4
    invoke-virtual {p0, v6}, LOb/f;->g(Z)Z

    .line 225
    .line 226
    .line 227
    new-instance v0, LGb/h;

    .line 228
    .line 229
    invoke-direct {v0, v4, v5}, LGb/h;-><init>(II)V

    .line 230
    .line 231
    .line 232
    throw v0

    .line 233
    :cond_5
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 234
    .line 235
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_6

    .line 240
    .line 241
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 242
    .line 243
    new-instance v1, Ljava/lang/StringBuilder;

    .line 244
    .line 245
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 246
    .line 247
    .line 248
    const-string v2, "session established ok with "

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    iget-object v2, p0, LLb/h0;->n:Ldb/b;

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    :cond_6
    return-void

    .line 266
    :cond_7
    invoke-virtual {p0, v6}, LOb/f;->g(Z)Z

    .line 267
    .line 268
    .line 269
    new-instance v0, LGb/h;

    .line 270
    .line 271
    invoke-direct {v0, v4, v3}, LGb/h;-><init>(II)V

    .line 272
    .line 273
    .line 274
    throw v0

    .line 275
    :cond_8
    :try_start_0
    iget-object v0, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 276
    .line 277
    invoke-virtual {v0}, Ljava/net/Socket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 278
    .line 279
    .line 280
    goto :goto_2

    .line 281
    :catch_0
    move-exception v0

    .line 282
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 283
    .line 284
    const-string v2, "Failed to close socket"

    .line 285
    .line 286
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 287
    .line 288
    .line 289
    :goto_2
    new-instance v0, LLb/O;

    .line 290
    .line 291
    const-string v1, "EOF during NetBIOS session request"

    .line 292
    .line 293
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    throw v0
.end method

.method public R1(Ldb/d;)LLb/f0;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, LLb/h0;->V1(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/f0;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public S0(Lvb/b;LOb/e;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-interface {p2}, LOb/e;->U()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    sparse-switch v0, :sswitch_data_0

    .line 7
    .line 8
    .line 9
    goto :goto_1

    .line 10
    :sswitch_0
    instance-of v0, p1, Llb/g;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    check-cast p1, Llb/g;

    .line 15
    .line 16
    invoke-interface {p1}, Llb/g;->F()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, p2, v0, p1}, LLb/h0;->I0(LOb/e;Ljava/lang/String;Llb/g;)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p2, LLb/O;

    .line 25
    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    const-string v1, "Invalid request for a DFS NT_STATUS_PATH_NOT_COVERED response "

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p2, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p2

    .line 55
    :sswitch_1
    new-instance p1, LLb/K;

    .line 56
    .line 57
    invoke-interface {p2}, LOb/e;->U()I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-direct {p1, p2}, LLb/K;-><init>(I)V

    .line 62
    .line 63
    .line 64
    throw p1

    .line 65
    :sswitch_2
    new-instance p1, LLb/q0;

    .line 66
    .line 67
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 68
    .line 69
    .line 70
    throw p1

    .line 71
    :sswitch_3
    const/4 v1, 0x1

    .line 72
    goto :goto_0

    .line 73
    :sswitch_4
    instance-of v0, p2, Lyb/d;

    .line 74
    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    instance-of v0, p2, Lzb/b;

    .line 79
    .line 80
    if-eqz v0, :cond_4

    .line 81
    .line 82
    move-object v0, p2

    .line 83
    check-cast v0, Lzb/b;

    .line 84
    .line 85
    invoke-virtual {v0}, Lzb/b;->d1()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    const v2, 0x11c017

    .line 90
    .line 91
    .line 92
    if-eq v0, v2, :cond_2

    .line 93
    .line 94
    const v2, 0x11400c

    .line 95
    .line 96
    .line 97
    if-ne v0, v2, :cond_4

    .line 98
    .line 99
    :cond_2
    :goto_0
    :sswitch_5
    invoke-interface {p2}, LOb/e;->x()Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-nez p1, :cond_3

    .line 104
    .line 105
    return v1

    .line 106
    :cond_3
    new-instance p1, LLb/F;

    .line 107
    .line 108
    const-string p2, "Signature verification failed."

    .line 109
    .line 110
    invoke-direct {p1, p2}, LLb/F;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    throw p1

    .line 114
    :cond_4
    :goto_1
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 115
    .line 116
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_5

    .line 121
    .line 122
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 123
    .line 124
    new-instance v1, Ljava/lang/StringBuilder;

    .line 125
    .line 126
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 127
    .line 128
    .line 129
    const-string v2, "Error code: 0x"

    .line 130
    .line 131
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-interface {p2}, LOb/e;->U()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    const/16 v3, 0x8

    .line 139
    .line 140
    invoke-static {v2, v3}, LNb/e;->c(II)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v2, " for "

    .line 148
    .line 149
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-interface {v0, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_5
    new-instance p1, LLb/O;

    .line 171
    .line 172
    invoke-interface {p2}, LOb/e;->U()I

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    const/4 v0, 0x0

    .line 177
    invoke-direct {p1, p2, v0}, LLb/O;-><init>(ILjava/lang/Throwable;)V

    .line 178
    .line 179
    .line 180
    throw p1

    .line 181
    :sswitch_data_0
    .sparse-switch
        -0x7ffffffb -> :sswitch_4
        -0x7ffffffa -> :sswitch_3
        -0x3ffffff0 -> :sswitch_2
        -0x3fffffea -> :sswitch_5
        -0x3fffffde -> :sswitch_1
        -0x3fffff96 -> :sswitch_1
        -0x3fffff93 -> :sswitch_1
        -0x3fffff92 -> :sswitch_1
        -0x3fffff91 -> :sswitch_1
        -0x3fffff90 -> :sswitch_1
        -0x3fffff8f -> :sswitch_1
        -0x3fffff8e -> :sswitch_1
        -0x3fffff45 -> :sswitch_2
        -0x3ffffe74 -> :sswitch_1
        -0x3ffffdcc -> :sswitch_1
        -0x3ffffda9 -> :sswitch_0
        0x0 -> :sswitch_3
        0x103 -> :sswitch_5
        0x10b -> :sswitch_5
        0x10c -> :sswitch_5
    .end sparse-switch
.end method

.method public S2()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/h0;->x:Ldb/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/i;->a0()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    int-to-long v0, v0

    .line 12
    invoke-super {p0, v0, v1}, LOb/f;->f(J)Z

    .line 13
    .line 14
    .line 15
    move-result v0
    :try_end_0
    .catch LOb/g; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return v0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    new-instance v1, LLb/O;

    .line 19
    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v3, "Failed to connect: "

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, LLb/h0;->n:Ldb/b;

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw v1
.end method

.method public final T2([B)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/h0;->H:[B

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    array-length v1, p1

    .line 5
    iget-object v2, p0, LLb/h0;->H:[B

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-virtual {p0, p1, v3, v1, v2}, LLb/h0;->B0([BII[B)[B

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LLb/h0;->H:[B

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    throw p1
.end method

.method public declared-synchronized V1(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/f0;
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 3
    .line 4
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v2, "Currently "

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LLb/h0;->v:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, " session(s) active for "

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    goto/16 :goto_3

    .line 49
    .line 50
    :cond_0
    :goto_0
    if-eqz p2, :cond_1

    .line 51
    .line 52
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 53
    .line 54
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    :cond_1
    if-eqz p3, :cond_2

    .line 59
    .line 60
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 61
    .line 62
    invoke-virtual {p3, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p3

    .line 66
    :cond_2
    iget-object v0, p0, LLb/h0;->v:Ljava/util/List;

    .line 67
    .line 68
    invoke-interface {v0}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_6

    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, LLb/f0;

    .line 83
    .line 84
    invoke-virtual {v1, p1, p2, p3}, LLb/f0;->X(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    if-eqz v2, :cond_5

    .line 89
    .line 90
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 91
    .line 92
    invoke-interface {p1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_4

    .line 97
    .line 98
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 99
    .line 100
    new-instance p2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    const-string p3, "Reusing existing session "

    .line 106
    .line 107
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    :cond_4
    invoke-virtual {v1}, LLb/f0;->c()LLb/f0;

    .line 121
    .line 122
    .line 123
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 124
    monitor-exit p0

    .line 125
    return-object p1

    .line 126
    :cond_5
    :try_start_1
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 127
    .line 128
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-eqz v2, :cond_3

    .line 133
    .line 134
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 135
    .line 136
    new-instance v3, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const-string v4, "Existing session "

    .line 142
    .line 143
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v1, " does not match "

    .line 150
    .line 151
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-interface {p1}, Ldb/d;->getCredentials()Ldb/j;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-interface {v2, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_6
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-interface {v0}, Ldb/i;->q0()I

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-lez v0, :cond_9

    .line 178
    .line 179
    iget-wide v0, p0, LLb/h0;->u:J

    .line 180
    .line 181
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 182
    .line 183
    .line 184
    move-result-wide v2

    .line 185
    cmp-long v4, v0, v2

    .line 186
    .line 187
    if-gez v4, :cond_9

    .line 188
    .line 189
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    invoke-interface {v0}, Ldb/i;->q0()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    int-to-long v0, v0

    .line 198
    add-long/2addr v0, v2

    .line 199
    iput-wide v0, p0, LLb/h0;->u:J

    .line 200
    .line 201
    iget-object v0, p0, LLb/h0;->v:Ljava/util/List;

    .line 202
    .line 203
    invoke-interface {v0}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    :cond_7
    :goto_2
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    .line 208
    .line 209
    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_9

    .line 212
    .line 213
    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    check-cast v1, LLb/f0;

    .line 218
    .line 219
    invoke-virtual {v1}, LLb/f0;->j()Ljava/lang/Long;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    if-eqz v4, :cond_7

    .line 224
    .line 225
    invoke-virtual {v1}, LLb/f0;->j()Ljava/lang/Long;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 230
    .line 231
    .line 232
    move-result-wide v4

    .line 233
    cmp-long v6, v4, v2

    .line 234
    .line 235
    if-gez v6, :cond_7

    .line 236
    .line 237
    invoke-virtual {v1}, LLb/f0;->D2()Z

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    if-nez v4, :cond_7

    .line 242
    .line 243
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 244
    .line 245
    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-eqz v4, :cond_8

    .line 250
    .line 251
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 252
    .line 253
    new-instance v5, Ljava/lang/StringBuilder;

    .line 254
    .line 255
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 256
    .line 257
    .line 258
    const-string v6, "Closing session after timeout "

    .line 259
    .line 260
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 264
    .line 265
    .line 266
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v5

    .line 270
    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    :cond_8
    const/4 v4, 0x0

    .line 274
    invoke-virtual {v1, v4, v4}, LLb/f0;->J(ZZ)Z

    .line 275
    .line 276
    .line 277
    goto :goto_2

    .line 278
    :cond_9
    new-instance v0, LLb/f0;

    .line 279
    .line 280
    invoke-direct {v0, p1, p2, p3, p0}, LLb/f0;-><init>(Ldb/d;Ljava/lang/String;Ljava/lang/String;LLb/h0;)V

    .line 281
    .line 282
    .line 283
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 284
    .line 285
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 286
    .line 287
    .line 288
    move-result p1

    .line 289
    if-eqz p1, :cond_a

    .line 290
    .line 291
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 292
    .line 293
    new-instance p2, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 296
    .line 297
    .line 298
    const-string p3, "Establishing new session "

    .line 299
    .line 300
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 301
    .line 302
    .line 303
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    const-string p3, " on "

    .line 307
    .line 308
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 309
    .line 310
    .line 311
    iget-object p3, p0, LOb/f;->b:Ljava/lang/String;

    .line 312
    .line 313
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 314
    .line 315
    .line 316
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object p2

    .line 320
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 321
    .line 322
    .line 323
    :cond_a
    iget-object p1, p0, LLb/h0;->v:Ljava/util/List;

    .line 324
    .line 325
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 326
    .line 327
    .line 328
    monitor-exit p0

    .line 329
    return-object v0

    .line 330
    :goto_3
    monitor-exit p0

    .line 331
    throw p1
.end method

.method public W0()Z
    .locals 2

    .line 1
    iget-object v0, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 2
    .line 3
    invoke-super {p0}, LOb/f;->W0()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/net/Socket;->isClosed()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 21
    :goto_1
    return v0
.end method

.method public W1(LOb/e;)V
    .locals 3

    .line 1
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "Received notification "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Lorg/slf4j/Logger;->info(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public bridge synthetic W2(Ldb/d;Ljava/lang/String;Ljava/lang/String;)Ldb/H;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LLb/h0;->V1(Ldb/d;Ljava/lang/String;Ljava/lang/String;)LLb/f0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public X(LOb/c;)J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/h0;->q:Ljava/util/concurrent/atomic/AtomicLong;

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
    sub-long/2addr v0, v2

    .line 10
    iget-boolean v2, p0, LLb/h0;->k:Z

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    const-wide/16 v2, 0x7d00

    .line 15
    .line 16
    rem-long/2addr v0, v2

    .line 17
    :cond_0
    check-cast p1, Llb/b;

    .line 18
    .line 19
    invoke-interface {p1, v0, v1}, Llb/b;->c(J)V

    .line 20
    .line 21
    .line 22
    return-wide v0
.end method

.method public Y0([B)Ljavax/crypto/Cipher;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean p1, p0, LLb/h0;->k:Z

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    iget-object p1, p0, LLb/h0;->z:Llb/m;

    .line 6
    .line 7
    if-eqz p1, :cond_2

    .line 8
    .line 9
    check-cast p1, LBb/f;

    .line 10
    .line 11
    invoke-virtual {p1}, LBb/f;->q()Ldb/n;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, Ldb/n;->h:Ldb/n;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ldb/n;->a(Ldb/n;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p1}, LBb/f;->q()Ldb/n;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v0, Ldb/n;->f:Ldb/n;

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Ldb/n;->a(Ldb/n;)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance p1, LLb/q0;

    .line 37
    .line 38
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 39
    .line 40
    .line 41
    throw p1

    .line 42
    :cond_1
    invoke-virtual {p1}, LBb/f;->m1()I

    .line 43
    .line 44
    .line 45
    :goto_0
    new-instance p1, LLb/q0;

    .line 46
    .line 47
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p1

    .line 51
    :cond_2
    new-instance p1, LLb/q0;

    .line 52
    .line 53
    invoke-direct {p1}, LLb/q0;-><init>()V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public a(Ljava/lang/Class;)Ldb/I;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ldb/I;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p1
.end method

.method public a0()Ljava/lang/Long;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 2
    .line 3
    iget-object v1, p0, LLb/h0;->t:[B

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x4

    .line 7
    invoke-static {v0, v1, v2, v3}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-ge v0, v3, :cond_1

    .line 13
    .line 14
    return-object v1

    .line 15
    :cond_1
    iget-object v0, p0, LLb/h0;->t:[B

    .line 16
    .line 17
    aget-byte v4, v0, v2

    .line 18
    .line 19
    const/16 v5, -0x7b

    .line 20
    .line 21
    if-eq v4, v5, :cond_0

    .line 22
    .line 23
    iget-object v4, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 24
    .line 25
    const/16 v5, 0x20

    .line 26
    .line 27
    invoke-static {v4, v0, v3, v5}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ge v0, v5, :cond_2

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_2
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 35
    .line 36
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 43
    .line 44
    new-instance v4, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v6, "New data read: "

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-interface {v0, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 65
    .line 66
    iget-object v4, p0, LLb/h0;->t:[B

    .line 67
    .line 68
    invoke-static {v4, v3, v5}, LNb/e;->f([BII)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    invoke-interface {v0, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    iget-object v0, p0, LLb/h0;->t:[B

    .line 76
    .line 77
    aget-byte v4, v0, v2

    .line 78
    .line 79
    const/16 v6, 0x42

    .line 80
    .line 81
    const/4 v7, 0x7

    .line 82
    const/16 v8, 0x4d

    .line 83
    .line 84
    const/4 v9, 0x6

    .line 85
    const/16 v10, 0x53

    .line 86
    .line 87
    const/4 v11, 0x5

    .line 88
    const/4 v12, 0x1

    .line 89
    if-nez v4, :cond_5

    .line 90
    .line 91
    aget-byte v13, v0, v3

    .line 92
    .line 93
    const/4 v14, -0x2

    .line 94
    if-ne v13, v14, :cond_5

    .line 95
    .line 96
    aget-byte v13, v0, v11

    .line 97
    .line 98
    if-ne v13, v10, :cond_5

    .line 99
    .line 100
    aget-byte v13, v0, v9

    .line 101
    .line 102
    if-ne v13, v8, :cond_5

    .line 103
    .line 104
    aget-byte v13, v0, v7

    .line 105
    .line 106
    if-ne v13, v6, :cond_5

    .line 107
    .line 108
    iput-boolean v12, p0, LLb/h0;->k:Z

    .line 109
    .line 110
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 111
    .line 112
    const/16 v3, 0x24

    .line 113
    .line 114
    invoke-static {v2, v0, v3, v5}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-ge v0, v5, :cond_4

    .line 119
    .line 120
    return-object v1

    .line 121
    :cond_4
    iget-object v0, p0, LLb/h0;->t:[B

    .line 122
    .line 123
    const/16 v1, 0x1c

    .line 124
    .line 125
    invoke-static {v0, v1}, LNb/c;->l([BI)J

    .line 126
    .line 127
    .line 128
    move-result-wide v0

    .line 129
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    return-object v0

    .line 134
    :cond_5
    const/4 v13, -0x1

    .line 135
    if-nez v4, :cond_6

    .line 136
    .line 137
    aget-byte v4, v0, v12

    .line 138
    .line 139
    if-nez v4, :cond_6

    .line 140
    .line 141
    aget-byte v4, v0, v3

    .line 142
    .line 143
    if-ne v4, v13, :cond_6

    .line 144
    .line 145
    aget-byte v4, v0, v11

    .line 146
    .line 147
    if-ne v4, v10, :cond_6

    .line 148
    .line 149
    aget-byte v4, v0, v9

    .line 150
    .line 151
    if-ne v4, v8, :cond_6

    .line 152
    .line 153
    aget-byte v4, v0, v7

    .line 154
    .line 155
    if-ne v4, v6, :cond_6

    .line 156
    .line 157
    const/16 v1, 0x22

    .line 158
    .line 159
    invoke-static {v0, v1}, LNb/c;->h([BI)S

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    int-to-long v0, v0

    .line 164
    const-wide/32 v2, 0xffff

    .line 165
    .line 166
    .line 167
    and-long/2addr v0, v2

    .line 168
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    return-object v0

    .line 173
    :cond_6
    const/4 v0, 0x0

    .line 174
    :goto_1
    const/16 v4, 0x23

    .line 175
    .line 176
    if-ge v0, v4, :cond_7

    .line 177
    .line 178
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 179
    .line 180
    new-instance v6, Ljava/lang/StringBuilder;

    .line 181
    .line 182
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 183
    .line 184
    .line 185
    const-string v7, "Possibly out of phase, trying to resync "

    .line 186
    .line 187
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 188
    .line 189
    .line 190
    iget-object v7, p0, LLb/h0;->t:[B

    .line 191
    .line 192
    const/16 v8, 0x10

    .line 193
    .line 194
    invoke-static {v7, v2, v8}, LNb/e;->f([BII)Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v6

    .line 205
    invoke-interface {v4, v6}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    iget-object v4, p0, LLb/h0;->t:[B

    .line 209
    .line 210
    add-int/lit8 v6, v0, 0x1

    .line 211
    .line 212
    aget-byte v7, v4, v6

    .line 213
    .line 214
    aput-byte v7, v4, v0

    .line 215
    .line 216
    move v0, v6

    .line 217
    goto :goto_1

    .line 218
    :cond_7
    iget-object v0, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 219
    .line 220
    invoke-virtual {v0}, Ljava/io/InputStream;->read()I

    .line 221
    .line 222
    .line 223
    move-result v0

    .line 224
    if-ne v0, v13, :cond_8

    .line 225
    .line 226
    return-object v1

    .line 227
    :cond_8
    iget-object v6, p0, LLb/h0;->t:[B

    .line 228
    .line 229
    int-to-byte v0, v0

    .line 230
    aput-byte v0, v6, v4

    .line 231
    .line 232
    goto/16 :goto_0
.end method

.method public bridge synthetic c()LOb/f;
    .locals 1

    .line 1
    invoke-virtual {p0}, LLb/h0;->y0()LLb/h0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c1(Ljava/lang/Long;)LOb/e;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-boolean v1, p0, LLb/h0;->k:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    cmp-long p1, v1, v3

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    iget-object p1, p0, LLb/h0;->t:[B

    .line 21
    .line 22
    const/16 v1, 0x10

    .line 23
    .line 24
    invoke-static {p1, v1}, LNb/c;->h([BI)S

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    const v1, 0xffff

    .line 29
    .line 30
    .line 31
    and-int/2addr p1, v1

    .line 32
    const/16 v1, 0x12

    .line 33
    .line 34
    if-ne p1, v1, :cond_4

    .line 35
    .line 36
    new-instance p1, LAb/d;

    .line 37
    .line 38
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-direct {p1, v0}, LAb/d;-><init>(Ldb/i;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_2
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 51
    .line 52
    .line 53
    move-result-wide v1

    .line 54
    const-wide/32 v3, 0xffff

    .line 55
    .line 56
    .line 57
    cmp-long p1, v1, v3

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    iget-object p1, p0, LLb/h0;->t:[B

    .line 63
    .line 64
    const/16 v1, 0x8

    .line 65
    .line 66
    aget-byte p1, p1, v1

    .line 67
    .line 68
    const/16 v1, 0x24

    .line 69
    .line 70
    if-ne p1, v1, :cond_4

    .line 71
    .line 72
    new-instance p1, Lqb/i;

    .line 73
    .line 74
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-interface {v0}, Ldb/d;->b()Ldb/i;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-direct {p1, v0}, Lqb/i;-><init>(Ldb/i;)V

    .line 83
    .line 84
    .line 85
    return-object p1

    .line 86
    :cond_4
    return-object v0
.end method

.method public getContext()Ldb/d;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->x:Ldb/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemoteAddress()Ldb/b;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->n:Ldb/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/h0;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-virtual {p0}, LLb/h0;->H1()Llb/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Llb/m;->C()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public i()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 2
    .line 3
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 10
    .line 11
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v2, "Connecting in state "

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget v2, p0, LOb/f;->a:I

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, " addr "

    .line 27
    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, LLb/h0;->n:Ldb/b;

    .line 32
    .line 33
    invoke-interface {v2}, Ldb/b;->e()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    :cond_0
    :try_start_0
    iget v0, p0, LLb/h0;->p:I

    .line 48
    .line 49
    invoke-virtual {p0, v0}, LLb/h0;->k2(I)Llb/k;

    .line 50
    .line 51
    .line 52
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception v0

    .line 55
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-interface {v1}, Ldb/i;->g0()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-eqz v1, :cond_8

    .line 68
    .line 69
    iget v0, p0, LLb/h0;->p:I

    .line 70
    .line 71
    if-eqz v0, :cond_1

    .line 72
    .line 73
    const/16 v1, 0x1bd

    .line 74
    .line 75
    if-ne v0, v1, :cond_2

    .line 76
    .line 77
    :cond_1
    const/16 v1, 0x8b

    .line 78
    .line 79
    :cond_2
    iput v1, p0, LLb/h0;->p:I

    .line 80
    .line 81
    const/4 v0, 0x0

    .line 82
    iput-boolean v0, p0, LLb/h0;->k:Z

    .line 83
    .line 84
    iget-object v0, p0, LLb/h0;->q:Ljava/util/concurrent/atomic/AtomicLong;

    .line 85
    .line 86
    const-wide/16 v1, 0x0

    .line 87
    .line 88
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 89
    .line 90
    .line 91
    iget v0, p0, LLb/h0;->p:I

    .line 92
    .line 93
    invoke-virtual {p0, v0}, LLb/h0;->k2(I)Llb/k;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    :goto_0
    if-eqz v0, :cond_7

    .line 98
    .line 99
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    if-eqz v1, :cond_7

    .line 104
    .line 105
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 106
    .line 107
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 108
    .line 109
    .line 110
    move-result v1

    .line 111
    if-eqz v1, :cond_3

    .line 112
    .line 113
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 114
    .line 115
    new-instance v2, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v3, "Negotiation response on "

    .line 121
    .line 122
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    iget-object v3, p0, LOb/f;->b:Ljava/lang/String;

    .line 126
    .line 127
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    const-string v3, " :"

    .line 131
    .line 132
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    :cond_3
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v0}, Llb/k;->a()Llb/l;

    .line 154
    .line 155
    .line 156
    move-result-object v3

    .line 157
    invoke-interface {v1, v2, v3}, Llb/m;->S(Ldb/d;Llb/l;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_6

    .line 162
    .line 163
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    invoke-interface {v1}, Llb/m;->C()Z

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 172
    .line 173
    .line 174
    move-result-object v2

    .line 175
    invoke-interface {v2}, Llb/m;->d()Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    sget-object v3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 180
    .line 181
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v3, :cond_4

    .line 186
    .line 187
    sget-object v3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 188
    .line 189
    new-instance v4, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v5, "Signature negotiation enforced "

    .line 195
    .line 196
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget-boolean v5, p0, LLb/h0;->y:Z

    .line 200
    .line 201
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    const-string v5, " (server "

    .line 205
    .line 206
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    const-string v1, ") enabled "

    .line 213
    .line 214
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-interface {v1}, Ldb/i;->d()Z

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    const-string v1, ")"

    .line 239
    .line 240
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    invoke-interface {v3, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    :cond_4
    iget-object v1, p0, LLb/h0;->n:Ldb/b;

    .line 251
    .line 252
    invoke-interface {v1}, Ldb/b;->f()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    iput-object v1, p0, LLb/h0;->w:Ljava/lang/String;

    .line 257
    .line 258
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    iput-object v1, p0, LLb/h0;->z:Llb/m;

    .line 263
    .line 264
    invoke-virtual {v0}, Llb/k;->c()Llb/m;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-interface {v1}, Llb/m;->q()Ldb/n;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    sget-object v2, Ldb/n;->h:Ldb/n;

    .line 273
    .line 274
    invoke-virtual {v1, v2}, Ldb/n;->a(Ldb/n;)Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-eqz v1, :cond_5

    .line 279
    .line 280
    invoke-virtual {v0}, Llb/k;->b()[B

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {p0, v1}, LLb/h0;->T2([B)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v0}, Llb/k;->d()[B

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {p0, v0}, LLb/h0;->T2([B)V

    .line 292
    .line 293
    .line 294
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 295
    .line 296
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_5

    .line 301
    .line 302
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 303
    .line 304
    new-instance v1, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 307
    .line 308
    .line 309
    const-string v2, "Preauth hash after negotiate "

    .line 310
    .line 311
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    iget-object v2, p0, LLb/h0;->H:[B

    .line 315
    .line 316
    invoke-static {v2}, LNb/e;->e([B)Ljava/lang/String;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    :cond_5
    return-void

    .line 331
    :cond_6
    new-instance v0, LLb/O;

    .line 332
    .line 333
    const-string v1, "This client is not compatible with the server."

    .line 334
    .line 335
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 336
    .line 337
    .line 338
    throw v0

    .line 339
    :cond_7
    new-instance v0, LLb/O;

    .line 340
    .line 341
    const-string v1, "Failed to connect."

    .line 342
    .line 343
    invoke-direct {v0, v1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    throw v0

    .line 347
    :cond_8
    throw v0
.end method

.method public declared-synchronized j(ZZ)Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/h0;->v:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, LOb/f;->C()J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    const/4 v3, 0x0

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    const-wide/16 v4, 0x1

    .line 16
    .line 17
    cmp-long v6, v1, v4

    .line 18
    .line 19
    if-nez v6, :cond_1

    .line 20
    .line 21
    :cond_0
    if-nez p2, :cond_2

    .line 22
    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    cmp-long p2, v1, v4

    .line 26
    .line 27
    if-lez p2, :cond_2

    .line 28
    .line 29
    :cond_1
    sget-object p2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 30
    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v2, "Disconnecting transport while still in use "

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v2, ": "

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object v2, p0, LLb/h0;->v:Ljava/util/List;

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-interface {p2, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 p2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :catchall_0
    move-exception p1

    .line 64
    goto/16 :goto_9

    .line 65
    .line 66
    :cond_2
    const/4 p2, 0x0

    .line 67
    :goto_0
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 68
    .line 69
    invoke-interface {v1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_3

    .line 74
    .line 75
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 76
    .line 77
    new-instance v2, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    const-string v4, "Disconnecting transport "

    .line 83
    .line 84
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-interface {v1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    .line 96
    .line 97
    :cond_3
    const/4 v1, 0x0

    .line 98
    :try_start_1
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 99
    .line 100
    invoke-interface {v2}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    if-eqz v2, :cond_4

    .line 105
    .line 106
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 107
    .line 108
    new-instance v4, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v5, "Currently "

    .line 114
    .line 115
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v5, p0, LLb/h0;->v:Ljava/util/List;

    .line 119
    .line 120
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v5, " session(s) active for "

    .line 128
    .line 129
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    invoke-interface {v2, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :catchall_1
    move-exception p1

    .line 144
    goto/16 :goto_8

    .line 145
    .line 146
    :catch_0
    move-exception p1

    .line 147
    goto :goto_6

    .line 148
    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_5

    .line 153
    .line 154
    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    check-cast v2, LLb/f0;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 159
    .line 160
    :try_start_2
    invoke-virtual {v2, p1, v3}, LLb/f0;->J(ZZ)Z

    .line 161
    .line 162
    .line 163
    move-result v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 164
    or-int/2addr p2, v2

    .line 165
    :goto_2
    :try_start_3
    invoke-interface {v0}, Ljava/util/ListIterator;->remove()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 166
    .line 167
    .line 168
    goto :goto_1

    .line 169
    :catchall_2
    move-exception p1

    .line 170
    goto :goto_3

    .line 171
    :catch_1
    move-exception v2

    .line 172
    :try_start_4
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 173
    .line 174
    const-string v5, "Failed to close session"

    .line 175
    .line 176
    invoke-interface {v4, v5, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 177
    .line 178
    .line 179
    goto :goto_2

    .line 180
    :goto_3
    :try_start_5
    invoke-interface {v0}, Ljava/util/ListIterator;->remove()V

    .line 181
    .line 182
    .line 183
    throw p1

    .line 184
    :cond_5
    iget-object p1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 185
    .line 186
    if-eqz p1, :cond_6

    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/net/Socket;->shutdownOutput()V

    .line 189
    .line 190
    .line 191
    iget-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 192
    .line 193
    invoke-virtual {p1}, Ljava/io/OutputStream;->close()V

    .line 194
    .line 195
    .line 196
    iget-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 197
    .line 198
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 199
    .line 200
    .line 201
    iget-object p1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 202
    .line 203
    invoke-virtual {p1}, Ljava/net/Socket;->close()V

    .line 204
    .line 205
    .line 206
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 207
    .line 208
    const-string v0, "Socket closed"

    .line 209
    .line 210
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_6
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 215
    .line 216
    const-string v0, "Not yet initialized"

    .line 217
    .line 218
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 219
    .line 220
    .line 221
    :goto_4
    :try_start_6
    iput-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 222
    .line 223
    iput-object v1, p0, LLb/h0;->C:Llb/i;

    .line 224
    .line 225
    iput-object v1, p0, LLb/h0;->w:Ljava/lang/String;

    .line 226
    .line 227
    iget-object p1, p0, LLb/h0;->x:Ldb/d;

    .line 228
    .line 229
    invoke-interface {p1}, Ldb/d;->j()Ldb/J;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    :goto_5
    invoke-interface {p1, p0}, Ldb/J;->a(Ldb/I;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 234
    .line 235
    .line 236
    goto :goto_7

    .line 237
    :goto_6
    :try_start_7
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 238
    .line 239
    const-string v2, "Exception in disconnect"

    .line 240
    .line 241
    invoke-interface {v0, v2, p1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 242
    .line 243
    .line 244
    :try_start_8
    iput-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 245
    .line 246
    iput-object v1, p0, LLb/h0;->C:Llb/i;

    .line 247
    .line 248
    iput-object v1, p0, LLb/h0;->w:Ljava/lang/String;

    .line 249
    .line 250
    iget-object p1, p0, LLb/h0;->x:Ldb/d;

    .line 251
    .line 252
    invoke-interface {p1}, Ldb/d;->j()Ldb/J;

    .line 253
    .line 254
    .line 255
    move-result-object p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 256
    goto :goto_5

    .line 257
    :goto_7
    monitor-exit p0

    .line 258
    return p2

    .line 259
    :goto_8
    :try_start_9
    iput-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 260
    .line 261
    iput-object v1, p0, LLb/h0;->C:Llb/i;

    .line 262
    .line 263
    iput-object v1, p0, LLb/h0;->w:Ljava/lang/String;

    .line 264
    .line 265
    iget-object p2, p0, LLb/h0;->x:Ldb/d;

    .line 266
    .line 267
    invoke-interface {p2}, Ldb/d;->j()Ldb/J;

    .line 268
    .line 269
    .line 270
    move-result-object p2

    .line 271
    invoke-interface {p2, p0}, Ldb/J;->a(Ldb/I;)V

    .line 272
    .line 273
    .line 274
    throw p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 275
    :goto_9
    monitor-exit p0

    .line 276
    throw p1
.end method

.method public j2(Ldb/b;ILjava/net/InetAddress;ILjava/lang/String;)Z
    .locals 3

    .line 1
    iget v0, p0, LOb/f;->a:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_5

    .line 6
    .line 7
    iget v0, p0, LOb/f;->a:I

    .line 8
    .line 9
    const/4 v1, 0x6

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    if-nez p5, :cond_1

    .line 14
    .line 15
    invoke-interface {p1}, Ldb/b;->f()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p5

    .line 19
    :cond_1
    iget-object v0, p0, LLb/h0;->w:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p5, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p5

    .line 27
    if-eqz p5, :cond_5

    .line 28
    .line 29
    :cond_2
    iget-object p5, p0, LLb/h0;->n:Ldb/b;

    .line 30
    .line 31
    invoke-virtual {p1, p5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_5

    .line 36
    .line 37
    if-eqz p2, :cond_3

    .line 38
    .line 39
    iget p1, p0, LLb/h0;->p:I

    .line 40
    .line 41
    if-eq p2, p1, :cond_3

    .line 42
    .line 43
    const/16 p5, 0x1bd

    .line 44
    .line 45
    if-ne p2, p5, :cond_5

    .line 46
    .line 47
    const/16 p2, 0x8b

    .line 48
    .line 49
    if-ne p1, p2, :cond_5

    .line 50
    .line 51
    :cond_3
    iget-object p1, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 52
    .line 53
    if-eq p3, p1, :cond_4

    .line 54
    .line 55
    if-eqz p3, :cond_5

    .line 56
    .line 57
    invoke-virtual {p3, p1}, Ljava/net/InetAddress;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    :cond_4
    iget p1, p0, LLb/h0;->m:I

    .line 64
    .line 65
    if-ne p4, p1, :cond_5

    .line 66
    .line 67
    const/4 v2, 0x1

    .line 68
    :cond_5
    :goto_0
    return v2
.end method

.method public k(LOb/e;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Llb/b;

    .line 3
    .line 4
    iget-object v1, p0, LLb/h0;->z:Llb/m;

    .line 5
    .line 6
    invoke-interface {v1, p1}, Llb/m;->Q(LOb/e;)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    iget-boolean v1, p0, LLb/h0;->k:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v0}, LLb/h0;->y1(Llb/b;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {p0, v0}, LLb/h0;->q1(Llb/b;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :goto_1
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 24
    .line 25
    const-string v2, "Failure decoding message, disconnecting transport"

    .line 26
    .line 27
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, LOb/e;->n(Ljava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    monitor-enter p1

    .line 34
    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 35
    .line 36
    .line 37
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw v0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    throw v0
.end method

.method public final k2(I)Llb/k;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LOb/f;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/16 v1, 0x8b

    .line 5
    .line 6
    if-ne p1, v1, :cond_0

    .line 7
    .line 8
    :try_start_0
    invoke-virtual {p0}, LLb/h0;->P2()V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto/16 :goto_2

    .line 14
    .line 15
    :cond_0
    if-nez p1, :cond_1

    .line 16
    .line 17
    const/16 p1, 0x1bd

    .line 18
    .line 19
    :cond_1
    new-instance v1, Ljava/net/Socket;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/net/Socket;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 25
    .line 26
    iget-object v2, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 27
    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    new-instance v2, Ljava/net/InetSocketAddress;

    .line 31
    .line 32
    iget-object v3, p0, LLb/h0;->l:Ljava/net/InetAddress;

    .line 33
    .line 34
    iget v4, p0, LLb/h0;->m:I

    .line 35
    .line 36
    invoke-direct {v2, v3, v4}, Ljava/net/InetSocketAddress;-><init>(Ljava/net/InetAddress;I)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Ljava/net/Socket;->bind(Ljava/net/SocketAddress;)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 43
    .line 44
    new-instance v2, Ljava/net/InetSocketAddress;

    .line 45
    .line 46
    iget-object v3, p0, LLb/h0;->n:Ldb/b;

    .line 47
    .line 48
    invoke-interface {v3}, Ldb/b;->e()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-direct {v2, v3, p1}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, LLb/h0;->x:Ldb/d;

    .line 56
    .line 57
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p1}, Ldb/i;->d0()I

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    invoke-virtual {v1, v2, p1}, Ljava/net/Socket;->connect(Ljava/net/SocketAddress;I)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 69
    .line 70
    iget-object v1, p0, LLb/h0;->x:Ldb/d;

    .line 71
    .line 72
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-interface {v1}, Ldb/i;->w()I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-virtual {p1, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 84
    .line 85
    invoke-virtual {p1}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 90
    .line 91
    iget-object p1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    iput-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 98
    .line 99
    :goto_0
    iget-object p1, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/util/concurrent/Semaphore;->drainPermits()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-nez p1, :cond_3

    .line 106
    .line 107
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 108
    .line 109
    const-string v1, "It appears we previously lost some credits"

    .line 110
    .line 111
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    :cond_3
    iget-boolean p1, p0, LLb/h0;->k:Z

    .line 115
    .line 116
    const/4 v1, 0x0

    .line 117
    if-nez p1, :cond_d

    .line 118
    .line 119
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-interface {p1}, Ldb/i;->T()Z

    .line 128
    .line 129
    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_4

    .line 132
    .line 133
    goto/16 :goto_1

    .line 134
    .line 135
    :cond_4
    new-instance p1, Lqb/m;

    .line 136
    .line 137
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    iget-boolean v3, p0, LLb/h0;->y:Z

    .line 146
    .line 147
    invoke-direct {p1, v2, v3}, Lqb/m;-><init>(Ldb/i;Z)V

    .line 148
    .line 149
    .line 150
    const/4 v2, 0x1

    .line 151
    invoke-virtual {p0, p1, v2}, LLb/h0;->v2(Llb/c;Z)I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    invoke-virtual {p0}, LLb/h0;->t2()V

    .line 156
    .line 157
    .line 158
    iget-boolean v4, p0, LLb/h0;->k:Z

    .line 159
    .line 160
    const/4 v5, 0x0

    .line 161
    const/4 v6, 0x4

    .line 162
    if-nez v4, :cond_8

    .line 163
    .line 164
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    invoke-interface {v2}, Ldb/i;->k()Ldb/n;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    invoke-virtual {v2}, Ldb/n;->d()Z

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    if-nez v2, :cond_7

    .line 181
    .line 182
    new-instance v2, Lqb/n;

    .line 183
    .line 184
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-direct {v2, v4}, Lqb/n;-><init>(Ldb/d;)V

    .line 189
    .line 190
    .line 191
    iget-object v4, p0, LLb/h0;->t:[B

    .line 192
    .line 193
    invoke-interface {v2, v4, v6}, Llb/b;->i0([BI)I

    .line 194
    .line 195
    .line 196
    invoke-interface {v2}, LOb/e;->w()V

    .line 197
    .line 198
    .line 199
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 200
    .line 201
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    if-eqz v4, :cond_5

    .line 206
    .line 207
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 208
    .line 209
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    invoke-interface {v4, v7}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 217
    .line 218
    iget-object v7, p0, LLb/h0;->t:[B

    .line 219
    .line 220
    invoke-static {v7, v6, v3}, LNb/e;->f([BII)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v3

    .line 224
    invoke-interface {v4, v3}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 225
    .line 226
    .line 227
    :cond_5
    invoke-interface {v2}, Llb/m;->L()I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    if-lez v3, :cond_6

    .line 232
    .line 233
    iget-object v4, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 234
    .line 235
    invoke-virtual {v4, v3}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 236
    .line 237
    .line 238
    :cond_6
    iget-object v3, p0, LLb/h0;->t:[B

    .line 239
    .line 240
    invoke-static {v3, v5}, Ljava/util/Arrays;->fill([BB)V

    .line 241
    .line 242
    .line 243
    new-instance v3, Llb/k;

    .line 244
    .line 245
    invoke-direct {v3, p1, v2, v1, v1}, Llb/k;-><init>(Llb/l;Llb/m;[B[B)V

    .line 246
    .line 247
    .line 248
    monitor-exit v0

    .line 249
    return-object v3

    .line 250
    :cond_7
    new-instance p1, Ldb/e;

    .line 251
    .line 252
    const-string v1, "Server does not support SMB2"

    .line 253
    .line 254
    invoke-direct {p1, v1}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    throw p1

    .line 258
    :cond_8
    new-instance p1, LBb/f;

    .line 259
    .line 260
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-direct {p1, v3}, LBb/f;-><init>(Ldb/i;)V

    .line 269
    .line 270
    .line 271
    iget-object v3, p0, LLb/h0;->t:[B

    .line 272
    .line 273
    invoke-virtual {p1, v3, v6}, Lvb/b;->i0([BI)I

    .line 274
    .line 275
    .line 276
    invoke-virtual {p1}, Lvb/d;->w()V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p1}, LBb/f;->h1()I

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    const/16 v4, 0x2ff

    .line 284
    .line 285
    if-ne v3, v4, :cond_9

    .line 286
    .line 287
    invoke-virtual {p0, p1}, LLb/h0;->s2(LBb/f;)Llb/k;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    monitor-exit v0

    .line 292
    return-object p1

    .line 293
    :cond_9
    invoke-virtual {p1}, LBb/f;->h1()I

    .line 294
    .line 295
    .line 296
    move-result v3

    .line 297
    const/16 v4, 0x202

    .line 298
    .line 299
    if-ne v3, v4, :cond_c

    .line 300
    .line 301
    invoke-virtual {p1}, LBb/f;->L()I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    if-lez v3, :cond_a

    .line 306
    .line 307
    iget-object v4, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 308
    .line 309
    invoke-virtual {v4, v3}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 310
    .line 311
    .line 312
    :cond_a
    iget-object v3, p0, LLb/h0;->t:[B

    .line 313
    .line 314
    invoke-static {v3, v5}, Ljava/util/Arrays;->fill([BB)V

    .line 315
    .line 316
    .line 317
    new-instance v3, Llb/k;

    .line 318
    .line 319
    new-instance v4, LBb/e;

    .line 320
    .line 321
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 322
    .line 323
    .line 324
    move-result-object v5

    .line 325
    invoke-interface {v5}, Ldb/d;->b()Ldb/i;

    .line 326
    .line 327
    .line 328
    move-result-object v5

    .line 329
    iget-boolean v6, p0, LLb/h0;->y:Z

    .line 330
    .line 331
    if-eqz v6, :cond_b

    .line 332
    .line 333
    const/4 v2, 0x2

    .line 334
    :cond_b
    invoke-direct {v4, v5, v2}, LBb/e;-><init>(Ldb/i;I)V

    .line 335
    .line 336
    .line 337
    invoke-direct {v3, v4, p1, v1, v1}, Llb/k;-><init>(Llb/l;Llb/m;[B[B)V

    .line 338
    .line 339
    .line 340
    monitor-exit v0

    .line 341
    return-object v3

    .line 342
    :cond_c
    new-instance p1, Ldb/e;

    .line 343
    .line 344
    const-string v1, "Server returned invalid dialect verison in multi protocol negotiation"

    .line 345
    .line 346
    invoke-direct {p1, v1}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw p1

    .line 350
    :cond_d
    :goto_1
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 351
    .line 352
    const-string v2, "Using SMB2 only negotiation"

    .line 353
    .line 354
    invoke-interface {p1, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {p0, v1}, LLb/h0;->s2(LBb/f;)Llb/k;

    .line 358
    .line 359
    .line 360
    move-result-object p1

    .line 361
    monitor-exit v0

    .line 362
    return-object p1

    .line 363
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 364
    throw p1
.end method

.method public declared-synchronized l1(Z)V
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
    invoke-virtual {p0, p1, v0}, LLb/h0;->j(ZZ)Z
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

.method public n1()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/h0;->y:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, LLb/h0;->H1()Llb/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Llb/m;->T()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-interface {v0}, Llb/m;->C()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    :cond_1
    return v1
.end method

.method public o()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/h0;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, LLb/h0;->H1()Llb/m;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v0, v0, LBb/f;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 17
    :goto_1
    return v0
.end method

.method public p(LOb/c;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Llb/b;

    .line 2
    .line 3
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ldb/c;->getBuffer()[B

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :try_start_0
    iget-object v1, p0, LOb/f;->f:Ljava/lang/Object;

    .line 16
    .line 17
    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    const/4 v2, 0x4

    .line 19
    :try_start_1
    invoke-interface {p1, v0, v2}, Llb/b;->k([BI)I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    const v4, 0xffff

    .line 24
    .line 25
    .line 26
    and-int/2addr v4, v3

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static {v4, v0, v5}, LNb/c;->u(I[BI)I

    .line 29
    .line 30
    .line 31
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 32
    .line 33
    invoke-interface {v4}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    :cond_0
    sget-object v4, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-interface {v4, v6}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    instance-of v4, p1, Lpb/a;

    .line 49
    .line 50
    if-eqz v4, :cond_1

    .line 51
    .line 52
    check-cast p1, Lpb/a;

    .line 53
    .line 54
    invoke-virtual {p1}, Lpb/a;->Y0()Lpb/c;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-nez p1, :cond_0

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    :goto_0
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 64
    .line 65
    invoke-static {v0, v2, v3}, LNb/e;->f([BII)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    invoke-interface {p1, v4}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 73
    .line 74
    add-int/2addr v3, v2

    .line 75
    invoke-virtual {p1, v0, v5, v3}, Ljava/io/OutputStream;->write([BII)V

    .line 76
    .line 77
    .line 78
    iget-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 81
    .line 82
    .line 83
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p1}, Ldb/d;->n()Ldb/c;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-interface {p1, v0}, Ldb/c;->a([B)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :goto_1
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 97
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 98
    :catchall_1
    move-exception p1

    .line 99
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {v1}, Ldb/d;->n()Ldb/c;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v1, v0}, Ldb/c;->a([B)V

    .line 108
    .line 109
    .line 110
    throw p1
.end method

.method public final q1(Llb/b;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ldb/c;->getBuffer()[B

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :try_start_0
    iget-object v1, p0, LLb/h0;->t:[B

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    const/16 v3, 0x24

    .line 17
    .line 18
    invoke-static {v1, v2, v0, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-static {v0, v1}, LNb/c;->g([BI)S

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const v2, 0xffff

    .line 27
    .line 28
    .line 29
    and-int/2addr v1, v2

    .line 30
    const/16 v4, 0x21

    .line 31
    .line 32
    if-lt v1, v4, :cond_4

    .line 33
    .line 34
    add-int/lit8 v4, v1, 0x4

    .line 35
    .line 36
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-interface {v5}, Ldb/d;->b()Ldb/i;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-interface {v5}, Ldb/i;->q()I

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-gt v4, v2, :cond_4

    .line 53
    .line 54
    const/16 v2, 0x9

    .line 55
    .line 56
    invoke-static {v0, v2}, LNb/c;->j([BI)I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-interface {p1}, Llb/b;->X()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    const/16 v5, 0x2e

    .line 65
    .line 66
    const/4 v6, 0x4

    .line 67
    if-ne v4, v5, :cond_2

    .line 68
    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    const v4, -0x7ffffffb

    .line 72
    .line 73
    .line 74
    if-ne v2, v4, :cond_2

    .line 75
    .line 76
    :cond_0
    move-object v1, p1

    .line 77
    check-cast v1, Lqb/t;

    .line 78
    .line 79
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 80
    .line 81
    const/16 v4, 0x1b

    .line 82
    .line 83
    invoke-static {v2, v0, v3, v4}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 84
    .line 85
    .line 86
    invoke-interface {p1, v0, v6}, Llb/b;->i0([BI)I

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1}, Lqb/t;->g1()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    add-int/lit8 p1, p1, -0x3b

    .line 94
    .line 95
    invoke-virtual {v1}, Lpb/c;->o0()I

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-lez v2, :cond_1

    .line 100
    .line 101
    if-lez p1, :cond_1

    .line 102
    .line 103
    if-ge p1, v6, :cond_1

    .line 104
    .line 105
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 106
    .line 107
    const/16 v3, 0x3f

    .line 108
    .line 109
    invoke-static {v2, v0, v3, p1}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 110
    .line 111
    .line 112
    goto :goto_0

    .line 113
    :catchall_0
    move-exception p1

    .line 114
    goto :goto_2

    .line 115
    :cond_1
    :goto_0
    invoke-virtual {v1}, Lqb/t;->f1()I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    if-lez p1, :cond_3

    .line 120
    .line 121
    iget-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 122
    .line 123
    invoke-virtual {v1}, Lqb/t;->e1()[B

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1}, Lqb/t;->h1()I

    .line 128
    .line 129
    .line 130
    move-result v3

    .line 131
    invoke-virtual {v1}, Lqb/t;->f1()I

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-static {p1, v2, v3, v1}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_2
    iget-object v2, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 140
    .line 141
    add-int/lit8 v1, v1, -0x20

    .line 142
    .line 143
    invoke-static {v2, v0, v3, v1}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 144
    .line 145
    .line 146
    invoke-interface {p1, v0, v6}, Llb/b;->i0([BI)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    .line 148
    .line 149
    :cond_3
    :goto_1
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-interface {p1}, Ldb/d;->n()Ldb/c;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1, v0}, Ldb/c;->a([B)V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :cond_4
    :try_start_1
    new-instance p1, Ljava/io/IOException;

    .line 162
    .line 163
    new-instance v2, Ljava/lang/StringBuilder;

    .line 164
    .line 165
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 166
    .line 167
    .line 168
    const-string v3, "Invalid payload size: "

    .line 169
    .line 170
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-direct {p1, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    :goto_2
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-interface {v1}, Ldb/d;->n()Ldb/c;

    .line 189
    .line 190
    .line 191
    move-result-object v1

    .line 192
    invoke-interface {v1, v0}, Ldb/c;->a([B)V

    .line 193
    .line 194
    .line 195
    throw p1
.end method

.method public r(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h0;->H1()Llb/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p1}, Llb/m;->W(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public s(Ljava/lang/Long;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LOb/f;->e:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, LLb/h0;->t:[B

    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    invoke-static {v1, v2}, LNb/c;->g([BI)S

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const v2, 0xffff

    .line 12
    .line 13
    .line 14
    and-int/2addr v1, v2

    .line 15
    const/16 v2, 0x21

    .line 16
    .line 17
    if-lt v1, v2, :cond_3

    .line 18
    .line 19
    add-int/lit8 v2, v1, 0x4

    .line 20
    .line 21
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v3}, Ldb/d;->b()Ldb/i;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-interface {v3}, Ldb/i;->getReceiveBufferSize()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-le v2, v3, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, p1}, LLb/h0;->c1(Ljava/lang/Long;)LOb/e;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 43
    .line 44
    const-string v1, "Parsing notification"

    .line 45
    .line 46
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, LLb/h0;->k(LOb/e;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v2}, LLb/h0;->W1(LOb/e;)V

    .line 53
    .line 54
    .line 55
    monitor-exit v0

    .line 56
    return-void

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    sget-object v2, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 60
    .line 61
    new-instance v3, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 64
    .line 65
    .line 66
    const-string v4, "Skipping message "

    .line 67
    .line 68
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {v2, p1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, LLb/h0;->o()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    iget-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 88
    .line 89
    add-int/lit8 v1, v1, -0x40

    .line 90
    .line 91
    int-to-long v1, v1

    .line 92
    invoke-virtual {p1, v1, v2}, Ljava/io/InputStream;->skip(J)J

    .line 93
    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_2
    iget-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 97
    .line 98
    add-int/lit8 v1, v1, -0x20

    .line 99
    .line 100
    int-to-long v1, v1

    .line 101
    invoke-virtual {p1, v1, v2}, Ljava/io/InputStream;->skip(J)J

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    :goto_0
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 106
    .line 107
    const-string v1, "Flusing stream input"

    .line 108
    .line 109
    invoke-interface {p1, v1}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/io/InputStream;->available()I

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    int-to-long v1, v1

    .line 119
    invoke-virtual {p1, v1, v2}, Ljava/io/InputStream;->skip(J)J

    .line 120
    .line 121
    .line 122
    :goto_1
    monitor-exit v0

    .line 123
    return-void

    .line 124
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    throw p1
.end method

.method public final s2(LBb/f;)Llb/k;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/net/SocketException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LLb/h0;->P1(LBb/f;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v1, LBb/e;

    .line 6
    .line 7
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-direct {v1, v2, v0}, LBb/e;-><init>(Ldb/i;I)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    :try_start_0
    iget-object v4, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 22
    .line 23
    invoke-virtual {v4}, Ljava/util/concurrent/Semaphore;->availablePermits()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    rsub-int v4, v4, 0x200

    .line 28
    .line 29
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {v1, v4}, Lvb/c;->s(I)V

    .line 34
    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 p1, 0x0

    .line 41
    :goto_0
    invoke-virtual {p0, v1, p1}, LLb/h0;->v2(Llb/c;Z)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-interface {v4}, Ldb/d;->b()Ldb/i;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    invoke-interface {v4}, Ldb/i;->n0()Ldb/n;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    sget-object v5, Ldb/n;->h:Ldb/n;

    .line 58
    .line 59
    invoke-virtual {v4, v5}, Ldb/n;->a(Ldb/n;)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/4 v5, 0x4

    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    new-array v6, p1, [B

    .line 67
    .line 68
    iget-object v7, p0, LLb/h0;->t:[B

    .line 69
    .line 70
    invoke-static {v7, v5, v6, v2, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    goto :goto_4

    .line 76
    :cond_1
    move-object v6, v3

    .line 77
    :goto_1
    invoke-virtual {p0}, LLb/h0;->t2()V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    invoke-virtual {v1, p1}, Lvb/c;->b1(Ldb/d;)Lvb/d;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    check-cast p1, LBb/f;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    .line 90
    :try_start_1
    iget-object v7, p0, LLb/h0;->t:[B

    .line 91
    .line 92
    invoke-virtual {p1, v7, v5}, Lvb/b;->i0([BI)I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    invoke-virtual {p1}, Lvb/d;->w()V

    .line 97
    .line 98
    .line 99
    if-eqz v4, :cond_2

    .line 100
    .line 101
    new-array v3, v7, [B

    .line 102
    .line 103
    iget-object v4, p0, LLb/h0;->t:[B

    .line 104
    .line 105
    invoke-static {v4, v5, v3, v2, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 106
    .line 107
    .line 108
    move-object v4, v3

    .line 109
    move-object v3, v6

    .line 110
    goto :goto_2

    .line 111
    :catchall_1
    move-exception v1

    .line 112
    move-object v3, p1

    .line 113
    move-object p1, v1

    .line 114
    goto :goto_4

    .line 115
    :cond_2
    move-object v4, v3

    .line 116
    :goto_2
    sget-object v6, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 117
    .line 118
    invoke-interface {v6}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-eqz v6, :cond_3

    .line 123
    .line 124
    sget-object v6, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 125
    .line 126
    invoke-virtual {p1}, LBb/f;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    invoke-interface {v6, v7}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    sget-object v6, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 134
    .line 135
    iget-object v7, p0, LLb/h0;->t:[B

    .line 136
    .line 137
    invoke-static {v7, v5, v2}, LNb/e;->f([BII)Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-interface {v6, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    :cond_3
    new-instance v5, Llb/k;

    .line 145
    .line 146
    invoke-direct {v5, v1, p1, v3, v4}, Llb/k;-><init>(Llb/l;Llb/m;[B[B)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1}, Lvb/d;->O()I

    .line 150
    .line 151
    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_4

    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_4
    move v0, p1

    .line 157
    :goto_3
    iget-object p1, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 158
    .line 159
    invoke-virtual {p1, v0}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 160
    .line 161
    .line 162
    iget-object p1, p0, LLb/h0;->t:[B

    .line 163
    .line 164
    invoke-static {p1, v2}, Ljava/util/Arrays;->fill([BB)V

    .line 165
    .line 166
    .line 167
    return-object v5

    .line 168
    :goto_4
    if-eqz v3, :cond_5

    .line 169
    .line 170
    invoke-virtual {v3}, Lvb/d;->O()I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    goto :goto_5

    .line 175
    :cond_5
    const/4 v1, 0x0

    .line 176
    :goto_5
    if-nez v1, :cond_6

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_6
    move v0, v1

    .line 180
    :goto_6
    iget-object v1, p0, LLb/h0;->D:Ljava/util/concurrent/Semaphore;

    .line 181
    .line 182
    invoke-virtual {v1, v0}, Ljava/util/concurrent/Semaphore;->release(I)V

    .line 183
    .line 184
    .line 185
    iget-object v0, p0, LLb/h0;->t:[B

    .line 186
    .line 187
    invoke-static {v0, v2}, Ljava/util/Arrays;->fill([BB)V

    .line 188
    .line 189
    .line 190
    throw p1
.end method

.method public final t2()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/net/SocketException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 2
    .line 3
    iget-object v1, p0, LLb/h0;->x:Ldb/d;

    .line 4
    .line 5
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ldb/i;->d0()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LLb/h0;->a0()Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 23
    .line 24
    iget-object v1, p0, LLb/h0;->x:Ldb/d;

    .line 25
    .line 26
    invoke-interface {v1}, Ldb/d;->b()Ldb/i;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Ldb/i;->w()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LLb/h0;->t:[B

    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    invoke-static {v0, v1}, LNb/c;->g([BI)S

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const v1, 0xffff

    .line 45
    .line 46
    .line 47
    and-int/2addr v0, v1

    .line 48
    const/16 v1, 0x21

    .line 49
    .line 50
    if-lt v0, v1, :cond_1

    .line 51
    .line 52
    add-int/lit8 v1, v0, 0x4

    .line 53
    .line 54
    iget-object v2, p0, LLb/h0;->t:[B

    .line 55
    .line 56
    array-length v3, v2

    .line 57
    if-gt v1, v3, :cond_1

    .line 58
    .line 59
    iget-boolean v1, p0, LLb/h0;->k:Z

    .line 60
    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    const/16 v1, 0x40

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/16 v1, 0x20

    .line 67
    .line 68
    :goto_0
    iget-object v3, p0, LLb/h0;->s:Ljava/io/InputStream;

    .line 69
    .line 70
    add-int/lit8 v4, v1, 0x4

    .line 71
    .line 72
    sub-int/2addr v0, v1

    .line 73
    invoke-static {v3, v2, v4, v0}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 74
    .line 75
    .line 76
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 77
    .line 78
    const-string v1, "Read negotiate response"

    .line 79
    .line 80
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_1
    new-instance v1, Ljava/io/IOException;

    .line 85
    .line 86
    new-instance v2, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v3, "Invalid payload size: "

    .line 92
    .line 93
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {v1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v1

    .line 107
    :cond_2
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 108
    .line 109
    const-string v1, "transport closed in negotiate"

    .line 110
    .line 111
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 115
    :catchall_0
    move-exception v0

    .line 116
    iget-object v1, p0, LLb/h0;->o:Ljava/net/Socket;

    .line 117
    .line 118
    iget-object v2, p0, LLb/h0;->x:Ldb/d;

    .line 119
    .line 120
    invoke-interface {v2}, Ldb/d;->b()Ldb/i;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    invoke-interface {v2}, Ldb/i;->w()I

    .line 125
    .line 126
    .line 127
    move-result v2

    .line 128
    invoke-virtual {v1, v2}, Ljava/net/Socket;->setSoTimeout(I)V

    .line 129
    .line 130
    .line 131
    throw v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LOb/f;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, "["

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, LLb/h0;->n:Ldb/b;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ":"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, LLb/h0;->p:I

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ",state="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, LOb/f;->a:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ",signingEnforced="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-boolean v1, p0, LLb/h0;->y:Z

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ",usage="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LOb/f;->C()J

    .line 59
    .line 60
    .line 61
    move-result-wide v1

    .line 62
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v1, "]"

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    return-object v0
.end method

.method public u(LOb/c;)I
    .locals 1

    .line 1
    instance-of v0, p1, Llb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Llb/c;

    .line 6
    .line 7
    invoke-interface {p1}, Llb/c;->b0()Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    invoke-virtual {p0}, LLb/h0;->getContext()Ldb/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {p1}, Ldb/i;->a0()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public final v2(Llb/c;Z)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LLb/h0;->X(LOb/c;)J

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    invoke-interface {p1, v0, v1}, Llb/b;->c(J)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LLb/h0;->q:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    .line 14
    const-wide/16 v0, 0x1

    .line 15
    .line 16
    invoke-virtual {p2, v0, v1}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    .line 17
    .line 18
    .line 19
    :goto_0
    iget-object p2, p0, LLb/h0;->t:[B

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    invoke-interface {p1, p2, v0}, Llb/b;->k([BI)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    const v1, 0xffff

    .line 27
    .line 28
    .line 29
    and-int/2addr v1, p2

    .line 30
    iget-object v2, p0, LLb/h0;->t:[B

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-static {v1, v2, v3}, LNb/c;->u(I[BI)I

    .line 34
    .line 35
    .line 36
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 37
    .line 38
    invoke-interface {v1}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    sget-object v1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {v1, p1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 54
    .line 55
    iget-object v1, p0, LLb/h0;->t:[B

    .line 56
    .line 57
    invoke-static {v1, v0, p2}, LNb/e;->f([BII)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 65
    .line 66
    iget-object v0, p0, LLb/h0;->t:[B

    .line 67
    .line 68
    add-int/lit8 v1, p2, 0x4

    .line 69
    .line 70
    invoke-virtual {p1, v0, v3, v1}, Ljava/io/OutputStream;->write([BII)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, LLb/h0;->r:Ljava/io/OutputStream;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    .line 76
    .line 77
    .line 78
    sget-object p1, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 79
    .line 80
    const-string v0, "Wrote negotiate request"

    .line 81
    .line 82
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return p2
.end method

.method public x2(Llb/c;Llb/d;)Llb/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Llb/d;",
            ">(",
            "Llb/c;",
            "TT;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, LLb/h0;->z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public y0()LLb/h0;
    .locals 1

    .line 1
    invoke-super {p0}, LOb/f;->c()LOb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, LLb/h0;

    .line 6
    .line 7
    return-object v0
.end method

.method public final y1(Llb/b;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Llb/h;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v2, 0x40

    .line 5
    .line 6
    iget-object v3, v1, LLb/h0;->t:[B

    .line 7
    .line 8
    const/4 v4, 0x2

    .line 9
    invoke-static {v3, v4}, LNb/c;->g([BI)S

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const v5, 0xffff

    .line 14
    .line 15
    .line 16
    and-int/2addr v3, v5

    .line 17
    iget-object v5, v1, LLb/h0;->t:[B

    .line 18
    .line 19
    const/4 v6, 0x1

    .line 20
    aget-byte v7, v5, v6

    .line 21
    .line 22
    and-int/lit16 v7, v7, 0xff

    .line 23
    .line 24
    shl-int/lit8 v7, v7, 0x10

    .line 25
    .line 26
    or-int/2addr v3, v7

    .line 27
    const/16 v7, 0x41

    .line 28
    .line 29
    if-lt v3, v7, :cond_12

    .line 30
    .line 31
    aget-byte v7, v5, v0

    .line 32
    .line 33
    if-nez v7, :cond_11

    .line 34
    .line 35
    const/4 v7, 0x4

    .line 36
    aget-byte v8, v5, v7

    .line 37
    .line 38
    const/4 v9, -0x2

    .line 39
    if-ne v8, v9, :cond_11

    .line 40
    .line 41
    const/4 v8, 0x5

    .line 42
    aget-byte v8, v5, v8

    .line 43
    .line 44
    const/16 v9, 0x53

    .line 45
    .line 46
    if-ne v8, v9, :cond_11

    .line 47
    .line 48
    const/4 v8, 0x6

    .line 49
    aget-byte v8, v5, v8

    .line 50
    .line 51
    const/16 v9, 0x4d

    .line 52
    .line 53
    if-ne v8, v9, :cond_11

    .line 54
    .line 55
    const/4 v8, 0x7

    .line 56
    aget-byte v8, v5, v8

    .line 57
    .line 58
    const/16 v9, 0x42

    .line 59
    .line 60
    if-ne v8, v9, :cond_11

    .line 61
    .line 62
    const/16 v8, 0x18

    .line 63
    .line 64
    invoke-static {v5, v8}, LNb/c;->j([BI)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 69
    .line 70
    .line 71
    move-result-object v8

    .line 72
    invoke-interface {v8}, Ldb/d;->b()Ldb/i;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-interface {v8}, Ldb/i;->q()I

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v5, :cond_0

    .line 81
    .line 82
    move v9, v5

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    move v9, v3

    .line 85
    :goto_0
    const-string v10, "Message size %d exceeds maxiumum buffer size %d"

    .line 86
    .line 87
    if-gt v9, v8, :cond_10

    .line 88
    .line 89
    move-object/from16 v9, p1

    .line 90
    .line 91
    check-cast v9, Lvb/d;

    .line 92
    .line 93
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 94
    .line 95
    .line 96
    move-result-object v11

    .line 97
    invoke-interface {v11}, Ldb/d;->n()Ldb/c;

    .line 98
    .line 99
    .line 100
    move-result-object v11

    .line 101
    invoke-interface {v11}, Ldb/c;->getBuffer()[B

    .line 102
    .line 103
    .line 104
    move-result-object v11

    .line 105
    if-eqz v5, :cond_1

    .line 106
    .line 107
    move v12, v5

    .line 108
    goto :goto_1

    .line 109
    :cond_1
    move v12, v3

    .line 110
    :goto_1
    :try_start_0
    iget-object v13, v1, LLb/h0;->t:[B

    .line 111
    .line 112
    invoke-static {v13, v7, v11, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 113
    .line 114
    .line 115
    iget-object v7, v1, LLb/h0;->s:Ljava/io/InputStream;

    .line 116
    .line 117
    add-int/lit8 v13, v12, -0x40

    .line 118
    .line 119
    invoke-static {v7, v11, v2, v13}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9, v12}, Lvb/b;->S0(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v9, v11, v0}, Lvb/b;->i0([BI)I

    .line 126
    .line 127
    .line 128
    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    const-string v13, "WHAT? ( read %d decoded %d ): %s"

    .line 130
    .line 131
    const/4 v14, 0x3

    .line 132
    if-gt v7, v12, :cond_f

    .line 133
    .line 134
    const-string v15, "Overlapping commands"

    .line 135
    .line 136
    if-eqz v5, :cond_3

    .line 137
    .line 138
    if-gt v7, v5, :cond_2

    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_2
    :try_start_1
    new-instance v0, Ljava/io/IOException;

    .line 142
    .line 143
    invoke-direct {v0, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v0

    .line 147
    :catchall_0
    move-exception v0

    .line 148
    goto/16 :goto_7

    .line 149
    .line 150
    :cond_3
    :goto_2
    sub-int/2addr v3, v12

    .line 151
    :goto_3
    if-lez v3, :cond_e

    .line 152
    .line 153
    if-eqz v5, :cond_e

    .line 154
    .line 155
    invoke-virtual {v9}, Lvb/d;->e()Llb/d;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    move-object v9, v5

    .line 160
    check-cast v9, Lvb/d;

    .line 161
    .line 162
    if-nez v9, :cond_4

    .line 163
    .line 164
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 165
    .line 166
    const-string v2, "Response not properly set up"

    .line 167
    .line 168
    invoke-interface {v0, v2}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    iget-object v0, v1, LLb/h0;->s:Ljava/io/InputStream;

    .line 172
    .line 173
    int-to-long v2, v3

    .line 174
    invoke-virtual {v0, v2, v3}, Ljava/io/InputStream;->skip(J)J

    .line 175
    .line 176
    .line 177
    goto/16 :goto_6

    .line 178
    .line 179
    :cond_4
    iget-object v5, v1, LLb/h0;->s:Ljava/io/InputStream;

    .line 180
    .line 181
    invoke-static {v5, v11, v0, v2}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 182
    .line 183
    .line 184
    const/16 v5, 0x14

    .line 185
    .line 186
    invoke-static {v11, v5}, LNb/c;->j([BI)I

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    if-eqz v5, :cond_5

    .line 191
    .line 192
    if-gt v5, v8, :cond_6

    .line 193
    .line 194
    :cond_5
    if-nez v5, :cond_8

    .line 195
    .line 196
    if-le v3, v8, :cond_8

    .line 197
    .line 198
    :cond_6
    new-instance v2, Ljava/io/IOException;

    .line 199
    .line 200
    new-array v4, v4, [Ljava/lang/Object;

    .line 201
    .line 202
    if-eqz v5, :cond_7

    .line 203
    .line 204
    move v3, v5

    .line 205
    :cond_7
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    aput-object v3, v4, v0

    .line 210
    .line 211
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    aput-object v0, v4, v6

    .line 216
    .line 217
    invoke-static {v10, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v2

    .line 225
    :cond_8
    if-eqz v5, :cond_9

    .line 226
    .line 227
    move v7, v5

    .line 228
    goto :goto_4

    .line 229
    :cond_9
    move v7, v3

    .line 230
    :goto_4
    sget-object v12, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 231
    .line 232
    invoke-interface {v12}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 233
    .line 234
    .line 235
    move-result v12

    .line 236
    if-eqz v12, :cond_a

    .line 237
    .line 238
    sget-object v12, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 239
    .line 240
    const-string v2, "Compound next command %d read size %d remain %d"

    .line 241
    .line 242
    new-array v4, v14, [Ljava/lang/Object;

    .line 243
    .line 244
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 245
    .line 246
    .line 247
    move-result-object v17

    .line 248
    aput-object v17, v4, v0

    .line 249
    .line 250
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v17

    .line 254
    aput-object v17, v4, v6

    .line 255
    .line 256
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 257
    .line 258
    .line 259
    move-result-object v17

    .line 260
    const/16 v16, 0x2

    .line 261
    .line 262
    aput-object v17, v4, v16

    .line 263
    .line 264
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v2

    .line 268
    invoke-interface {v12, v2}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    :cond_a
    invoke-virtual {v9, v7}, Lvb/b;->S0(I)V

    .line 272
    .line 273
    .line 274
    iget-object v2, v1, LLb/h0;->s:Ljava/io/InputStream;

    .line 275
    .line 276
    const/16 v4, 0x40

    .line 277
    .line 278
    add-int/lit8 v12, v7, -0x40

    .line 279
    .line 280
    invoke-static {v2, v11, v4, v12}, LOb/f;->i0(Ljava/io/InputStream;[BII)I

    .line 281
    .line 282
    .line 283
    invoke-virtual {v9, v11, v0, v6}, Lvb/b;->r0([BIZ)I

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-gt v2, v7, :cond_d

    .line 288
    .line 289
    if-eqz v5, :cond_c

    .line 290
    .line 291
    if-gt v2, v5, :cond_b

    .line 292
    .line 293
    goto :goto_5

    .line 294
    :cond_b
    new-instance v0, Ljava/io/IOException;

    .line 295
    .line 296
    invoke-direct {v0, v15}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 297
    .line 298
    .line 299
    throw v0

    .line 300
    :cond_c
    :goto_5
    sub-int/2addr v3, v7

    .line 301
    const/16 v2, 0x40

    .line 302
    .line 303
    const/4 v4, 0x2

    .line 304
    goto/16 :goto_3

    .line 305
    .line 306
    :cond_d
    new-instance v3, Ljava/io/IOException;

    .line 307
    .line 308
    new-array v4, v14, [Ljava/lang/Object;

    .line 309
    .line 310
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    aput-object v5, v4, v0

    .line 315
    .line 316
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    aput-object v0, v4, v6

    .line 321
    .line 322
    const/4 v0, 0x2

    .line 323
    aput-object v9, v4, v0

    .line 324
    .line 325
    invoke-static {v13, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-direct {v3, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 330
    .line 331
    .line 332
    throw v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 333
    :cond_e
    :goto_6
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-interface {v0}, Ldb/d;->n()Ldb/c;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    invoke-interface {v0, v11}, Ldb/c;->a([B)V

    .line 342
    .line 343
    .line 344
    return-void

    .line 345
    :cond_f
    :try_start_2
    new-instance v2, Ljava/io/IOException;

    .line 346
    .line 347
    new-array v3, v14, [Ljava/lang/Object;

    .line 348
    .line 349
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    aput-object v4, v3, v0

    .line 354
    .line 355
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    aput-object v0, v3, v6

    .line 360
    .line 361
    const/4 v0, 0x2

    .line 362
    aput-object v9, v3, v0

    .line 363
    .line 364
    invoke-static {v13, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v0

    .line 368
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 369
    .line 370
    .line 371
    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 372
    :goto_7
    invoke-virtual/range {p0 .. p0}, LLb/h0;->getContext()Ldb/d;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    invoke-interface {v2}, Ldb/d;->n()Ldb/c;

    .line 377
    .line 378
    .line 379
    move-result-object v2

    .line 380
    invoke-interface {v2, v11}, Ldb/c;->a([B)V

    .line 381
    .line 382
    .line 383
    throw v0

    .line 384
    :cond_10
    new-instance v2, Ljava/io/IOException;

    .line 385
    .line 386
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 387
    .line 388
    .line 389
    move-result-object v3

    .line 390
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    const/4 v5, 0x2

    .line 395
    new-array v5, v5, [Ljava/lang/Object;

    .line 396
    .line 397
    aput-object v3, v5, v0

    .line 398
    .line 399
    aput-object v4, v5, v6

    .line 400
    .line 401
    invoke-static {v10, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 406
    .line 407
    .line 408
    throw v2

    .line 409
    :cond_11
    new-instance v0, Ljava/io/IOException;

    .line 410
    .line 411
    const-string v2, "Houston we have a synchronization problem"

    .line 412
    .line 413
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    throw v0

    .line 417
    :cond_12
    new-instance v0, Ljava/io/IOException;

    .line 418
    .line 419
    new-instance v2, Ljava/lang/StringBuilder;

    .line 420
    .line 421
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 422
    .line 423
    .line 424
    const-string v4, "Invalid payload size: "

    .line 425
    .line 426
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 427
    .line 428
    .line 429
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v2

    .line 436
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    throw v0
.end method

.method public z()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/h0;->w:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public z2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;
    .locals 3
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
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/h0;->S2()Z

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LLb/h0;->k:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    instance-of v1, p1, Lvb/b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p2, LLb/O;

    .line 14
    .line 15
    new-instance p3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v0, "Not an SMB2 request "

    .line 21
    .line 22
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-direct {p2, p1}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p2

    .line 44
    :cond_1
    :goto_0
    if-nez v0, :cond_3

    .line 45
    .line 46
    instance-of v0, p1, Lpb/c;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    new-instance p1, LLb/O;

    .line 52
    .line 53
    const-string p2, "Not an SMB1 request"

    .line 54
    .line 55
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_3
    :goto_1
    iget-object v0, p0, LLb/h0;->z:Llb/m;

    .line 60
    .line 61
    invoke-interface {v0, p1}, Llb/m;->l(Llb/b;)V

    .line 62
    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    invoke-interface {p1, p2}, Llb/b;->g0(Llb/d;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Llb/b;->getDigest()Llb/i;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {p2, v0}, Llb/b;->Y(Llb/i;)V

    .line 74
    .line 75
    .line 76
    :cond_4
    :try_start_0
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 77
    .line 78
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_5

    .line 83
    .line 84
    sget-object v0, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 85
    .line 86
    new-instance v1, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v2, "Sending "

    .line 92
    .line 93
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    goto :goto_2

    .line 107
    :catch_0
    move-exception p1

    .line 108
    goto :goto_4

    .line 109
    :catch_1
    move-exception p1

    .line 110
    goto :goto_5

    .line 111
    :cond_5
    :goto_2
    invoke-interface {p1}, LOb/c;->p()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {p0, p1}, LLb/h0;->A1(LOb/c;)V

    .line 118
    .line 119
    .line 120
    const/4 p1, 0x0

    .line 121
    return-object p1

    .line 122
    :cond_6
    instance-of v0, p1, Lsb/a;

    .line 123
    .line 124
    if-eqz v0, :cond_7

    .line 125
    .line 126
    invoke-virtual {p0, p1, p2, p3}, LLb/h0;->F2(Llb/c;Llb/b;Ljava/util/Set;)Llb/b;

    .line 127
    .line 128
    .line 129
    move-result-object p2

    .line 130
    check-cast p2, Llb/d;

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    if-eqz p2, :cond_8

    .line 134
    .line 135
    invoke-interface {p1}, Llb/b;->X()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    invoke-interface {p2, v0}, Llb/b;->h0(I)V

    .line 140
    .line 141
    .line 142
    :cond_8
    invoke-virtual {p0, p1, p2, p3}, LLb/h0;->H2(Llb/c;Llb/d;Ljava/util/Set;)Llb/d;

    .line 143
    .line 144
    .line 145
    move-result-object p2
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 146
    :goto_3
    sget-object p3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 147
    .line 148
    invoke-interface {p3}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 149
    .line 150
    .line 151
    move-result p3

    .line 152
    if-eqz p3, :cond_9

    .line 153
    .line 154
    sget-object p3, LLb/h0;->I:Lorg/slf4j/Logger;

    .line 155
    .line 156
    new-instance v0, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 159
    .line 160
    .line 161
    const-string v1, "Response is "

    .line 162
    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    invoke-interface {p3, v0}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    :cond_9
    invoke-virtual {p0, p1, p2}, LLb/h0;->N0(Llb/c;Llb/d;)Z

    .line 177
    .line 178
    .line 179
    return-object p2

    .line 180
    :goto_4
    new-instance p2, LLb/O;

    .line 181
    .line 182
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p3

    .line 186
    invoke-direct {p2, p3, p1}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw p2

    .line 190
    :goto_5
    throw p1
.end method

.class public LLb/U;
.super Ljava/io/OutputStream;
.source "SourceFile"


# static fields
.field public static final q:Lorg/slf4j/Logger;


# instance fields
.field public a:LLb/P;

.field public b:Z

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:J

.field public i:[B

.field public j:Lqb/F;

.field public k:Lqb/G;

.field public l:Lqb/E;

.field public m:Lqb/H;

.field public n:LLb/S;

.field public o:I

.field public final p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/U;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/P;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LLb/U;-><init>(LLb/P;Z)V

    return-void
.end method

.method public constructor <init>(LLb/P;LLb/m0;LLb/S;III)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 27
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    const/4 v0, 0x1

    .line 28
    new-array v0, v0, [B

    iput-object v0, p0, LLb/U;->i:[B

    .line 29
    iput-object p1, p0, LLb/U;->a:LLb/P;

    .line 30
    iput-object p3, p0, LLb/U;->n:LLb/S;

    .line 31
    iput p4, p0, LLb/U;->d:I

    .line 32
    iput p5, p0, LLb/U;->e:I

    .line 33
    iput p6, p0, LLb/U;->o:I

    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, LLb/U;->b:Z

    .line 35
    invoke-virtual {p2}, LLb/m0;->o()Z

    move-result p1

    iput-boolean p1, p0, LLb/U;->p:Z

    .line 36
    invoke-virtual {p0, p2}, LLb/U;->f(LLb/m0;)V

    return-void
.end method

.method public constructor <init>(LLb/P;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 3
    if-eqz p2, :cond_0

    const/16 v0, 0x16

    const/16 v4, 0x16

    goto :goto_0

    :cond_0
    const/16 v0, 0x52

    const/16 v4, 0x52

    :goto_0
    const/4 v5, 0x0

    const/4 v6, 0x7

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    .line 4
    invoke-direct/range {v1 .. v6}, LLb/U;-><init>(LLb/P;ZIII)V

    return-void
.end method

.method public constructor <init>(LLb/P;ZIII)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 5
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    const/4 v0, 0x1

    .line 6
    new-array v1, v0, [B

    iput-object v1, p0, LLb/U;->i:[B

    .line 7
    iput-object p1, p0, LLb/U;->a:LLb/P;

    .line 8
    iput-boolean p2, p0, LLb/U;->b:Z

    .line 9
    iput p3, p0, LLb/U;->d:I

    .line 10
    iput p5, p0, LLb/U;->o:I

    or-int/lit8 p3, p4, 0x2

    .line 11
    iput p3, p0, LLb/U;->e:I

    .line 12
    :try_start_0
    invoke-virtual {p1}, LLb/P;->k()LLb/m0;

    move-result-object p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :try_start_1
    invoke-virtual {p1}, LLb/m0;->o()Z

    move-result p3

    iput-boolean p3, p0, LLb/U;->p:Z

    .line 14
    invoke-virtual {p0}, LLb/U;->c()LLb/S;

    move-result-object p4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz p2, :cond_0

    .line 15
    :try_start_2
    invoke-virtual {p4}, LLb/S;->q0()J

    move-result-wide v1

    iput-wide v1, p0, LLb/U;->h:J

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_2

    .line 16
    :cond_0
    :goto_0
    invoke-virtual {p0, p1}, LLb/U;->f(LLb/m0;)V

    if-nez p2, :cond_1

    if-eqz p3, :cond_1

    .line 17
    new-instance p2, Lxb/e;

    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    move-result-object p3

    invoke-virtual {p4}, LLb/S;->g()[B

    move-result-object p5

    invoke-direct {p2, p3, p5}, Lxb/e;-><init>(Ldb/i;[B)V

    .line 18
    new-instance p3, Lob/d;

    const-wide/16 v1, 0x0

    invoke-direct {p3, v1, v2}, Lob/d;-><init>(J)V

    invoke-virtual {p2, p3}, Lxb/e;->h1(Lob/g;)V

    .line 19
    new-array p3, v0, [LLb/B;

    sget-object p5, LLb/B;->c:LLb/B;

    const/4 v0, 0x0

    aput-object p5, p3, v0

    invoke-virtual {p1, p2, p3}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    if-eqz p4, :cond_2

    .line 20
    :try_start_3
    invoke-virtual {p4}, LLb/S;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p2

    goto :goto_4

    .line 21
    :cond_2
    :goto_1
    :try_start_4
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_6

    .line 22
    :goto_2
    :try_start_5
    throw p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception p3

    if-eqz p4, :cond_3

    .line 23
    :try_start_6
    invoke-virtual {p4}, LLb/S;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception p4

    :try_start_7
    invoke-virtual {p2, p4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    throw p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 24
    :goto_4
    :try_start_8
    throw p2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :catchall_4
    move-exception p3

    if-eqz p1, :cond_4

    .line 25
    :try_start_9
    invoke-virtual {p1}, LLb/m0;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_5

    :catchall_5
    move-exception p1

    :try_start_a
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_4
    :goto_5
    throw p3
    :try_end_a
    .catch Ldb/e; {:try_start_a .. :try_end_a} :catch_0

    .line 26
    :goto_6
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object p1

    throw p1
.end method


# virtual methods
.method public declared-synchronized c()LLb/S;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, LLb/U;->isOpen()Z

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v1, p0, LLb/U;->a:LLb/P;

    .line 9
    .line 10
    iget v2, p0, LLb/U;->d:I

    .line 11
    .line 12
    iget v3, p0, LLb/U;->e:I

    .line 13
    .line 14
    iget v4, p0, LLb/U;->o:I

    .line 15
    .line 16
    const/16 v5, 0x80

    .line 17
    .line 18
    const/4 v6, 0x0

    .line 19
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, LLb/U;->n:LLb/S;

    .line 28
    .line 29
    iget-boolean v1, p0, LLb/U;->b:Z

    .line 30
    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, LLb/S;->q0()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    iput-wide v0, p0, LLb/U;->h:J

    .line 38
    .line 39
    sget-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 40
    .line 41
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_0

    .line 46
    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    .line 49
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 50
    .line 51
    .line 52
    const-string v2, "File pointer is at "

    .line 53
    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-wide v2, p0, LLb/U;->h:J

    .line 58
    .line 59
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    goto :goto_1

    .line 72
    :cond_0
    :goto_0
    iget-object v0, p0, LLb/U;->n:LLb/S;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return-object v0

    .line 76
    :cond_1
    :try_start_1
    sget-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 77
    .line 78
    const-string v1, "File already open"

    .line 79
    .line 80
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, LLb/U;->n:LLb/S;

    .line 84
    .line 85
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 86
    .line 87
    .line 88
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    monitor-exit p0

    .line 90
    return-object v0

    .line 91
    :goto_1
    monitor-exit p0

    .line 92
    throw v0
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LLb/U;->n:LLb/S;

    .line 3
    .line 4
    invoke-virtual {v1}, LLb/S;->m1()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, LLb/U;->n:LLb/S;

    .line 11
    .line 12
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception v1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object v1, p0, LLb/U;->a:LLb/P;

    .line 19
    .line 20
    invoke-virtual {v1}, LLb/P;->e()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, LLb/U;->i:[B

    .line 24
    .line 25
    return-void

    .line 26
    :goto_1
    iget-object v2, p0, LLb/U;->a:LLb/P;

    .line 27
    .line 28
    invoke-virtual {v2}, LLb/P;->e()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, LLb/U;->i:[B

    .line 32
    .line 33
    throw v1
.end method

.method public e()LLb/m0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/U;->a:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->k()LLb/m0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final f(LLb/m0;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, LLb/m0;->getSendBufferSize()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, LLb/U;->p:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iput v0, p0, LLb/U;->f:I

    .line 10
    .line 11
    iput v0, p0, LLb/U;->g:I

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget v1, p0, LLb/U;->d:I

    .line 15
    .line 16
    and-int/lit8 v1, v1, -0x51

    .line 17
    .line 18
    iput v1, p0, LLb/U;->d:I

    .line 19
    .line 20
    add-int/lit8 v0, v0, -0x46

    .line 21
    .line 22
    iput v0, p0, LLb/U;->f:I

    .line 23
    .line 24
    const/16 v0, 0x10

    .line 25
    .line 26
    invoke-virtual {p1, v0}, LLb/m0;->r(I)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput-boolean v0, p0, LLb/U;->c:Z

    .line 31
    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    sget-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 35
    .line 36
    const-string v1, "No support for NT SMBs"

    .line 37
    .line 38
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    const v0, 0x8000

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, LLb/m0;->r(I)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1}, LLb/m0;->b3()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-interface {v0}, Ldb/i;->getSendBufferSize()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    add-int/lit8 v0, v0, -0x46

    .line 65
    .line 66
    const v1, 0xffb9

    .line 67
    .line 68
    .line 69
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    iput v0, p0, LLb/U;->g:I

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    sget-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 77
    .line 78
    const-string v1, "No support or SMB signing is enabled, not enabling large writes"

    .line 79
    .line 80
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget v0, p0, LLb/U;->f:I

    .line 84
    .line 85
    iput v0, p0, LLb/U;->g:I

    .line 86
    .line 87
    :goto_0
    sget-object v0, LLb/U;->q:Lorg/slf4j/Logger;

    .line 88
    .line 89
    invoke-interface {v0}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_3

    .line 94
    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v2, "Negotiated file write size is "

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    iget v2, p0, LLb/U;->g:I

    .line 106
    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-interface {v0, v1}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :cond_3
    iget-boolean v0, p0, LLb/U;->c:Z

    .line 118
    .line 119
    if-eqz v0, :cond_4

    .line 120
    .line 121
    new-instance v0, Lqb/F;

    .line 122
    .line 123
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Lqb/F;-><init>(Ldb/i;)V

    .line 128
    .line 129
    .line 130
    iput-object v0, p0, LLb/U;->j:Lqb/F;

    .line 131
    .line 132
    new-instance v0, Lqb/G;

    .line 133
    .line 134
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    invoke-direct {v0, p1}, Lqb/G;-><init>(Ldb/i;)V

    .line 139
    .line 140
    .line 141
    iput-object v0, p0, LLb/U;->k:Lqb/G;

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_4
    new-instance v0, Lqb/E;

    .line 145
    .line 146
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Lqb/E;-><init>(Ldb/i;)V

    .line 151
    .line 152
    .line 153
    iput-object v0, p0, LLb/U;->l:Lqb/E;

    .line 154
    .line 155
    new-instance v0, Lqb/H;

    .line 156
    .line 157
    invoke-virtual {p1}, LLb/m0;->b()Ldb/i;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-direct {v0, p1}, Lqb/H;-><init>(Ldb/i;)V

    .line 162
    .line 163
    .line 164
    iput-object v0, p0, LLb/U;->m:Lqb/H;

    .line 165
    .line 166
    :goto_1
    return-void
.end method

.method public g()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/U;->c()LLb/S;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LLb/S;->close()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public i([BIII)V
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    move/from16 v0, p3

    if-gtz v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v2, v1, LLb/U;->i:[B

    if-eqz v2, :cond_d

    .line 3
    invoke-virtual/range {p0 .. p0}, LLb/U;->c()LLb/S;

    move-result-object v2

    .line 4
    :try_start_0
    invoke-virtual {v2}, LLb/S;->i()LLb/m0;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    sget-object v4, LLb/U;->q:Lorg/slf4j/Logger;

    invoke-interface {v4}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    move-result v5

    if-eqz v5, :cond_1

    .line 6
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "write: fid="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, ",off="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v6, p2

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ",len="

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ",fp="

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v7, v1, LLb/U;->h:J

    invoke-virtual {v5, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v4, v0

    goto/16 :goto_7

    :cond_1
    move/from16 v6, p2

    :goto_0
    move v4, v0

    move v0, v6

    .line 7
    :cond_2
    iget-object v5, v1, LLb/U;->a:LLb/P;

    invoke-virtual {v5}, LLb/P;->getType()I

    move-result v5

    const/4 v14, 0x1

    if-ne v5, v14, :cond_3

    iget v5, v1, LLb/U;->g:I

    goto :goto_1

    :cond_3
    iget v5, v1, LLb/U;->f:I

    :goto_1
    if-le v4, v5, :cond_4

    goto :goto_2

    :cond_4
    move v5, v4

    .line 8
    :goto_2
    iget-boolean v6, v1, LLb/U;->p:Z

    const/4 v15, 0x0

    if-eqz v6, :cond_5

    .line 9
    new-instance v6, Lyb/e;

    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    move-result-object v7

    invoke-virtual {v2}, LLb/S;->g()[B

    move-result-object v8

    invoke-direct {v6, v7, v8}, Lyb/e;-><init>(Ldb/i;[B)V

    .line 10
    iget-wide v7, v1, LLb/U;->h:J

    invoke-virtual {v6, v7, v8}, Lyb/e;->g1(J)V

    move-object/from16 v13, p1

    .line 11
    invoke-virtual {v6, v13, v0, v5}, Lyb/e;->f1([BII)V

    .line 12
    new-array v5, v14, [LLb/B;

    sget-object v7, LLb/B;->c:LLb/B;

    aput-object v7, v5, v15

    invoke-virtual {v3, v6, v5}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    move-result-object v5

    check-cast v5, Lyb/f;

    .line 13
    invoke-virtual {v5}, Lyb/f;->b1()I

    move-result v5

    int-to-long v5, v5

    .line 14
    iget-wide v7, v1, LLb/U;->h:J

    add-long/2addr v7, v5

    iput-wide v7, v1, LLb/U;->h:J

    :goto_3
    int-to-long v7, v4

    sub-long/2addr v7, v5

    long-to-int v4, v7

    int-to-long v7, v0

    add-long/2addr v7, v5

    long-to-int v0, v7

    goto/16 :goto_5

    :cond_5
    move-object/from16 v13, p1

    .line 15
    iget-boolean v6, v1, LLb/U;->c:Z

    if-eqz v6, :cond_7

    .line 16
    iget-object v6, v1, LLb/U;->j:Lqb/F;

    invoke-virtual {v2}, LLb/S;->f()I

    move-result v7

    iget-wide v8, v1, LLb/U;->h:J

    sub-int v10, v4, v5

    move-object/from16 v11, p1

    move v12, v0

    move v13, v5

    invoke-virtual/range {v6 .. v13}, Lqb/F;->d1(IJI[BII)V

    and-int/lit8 v6, p4, 0x1

    if-eqz v6, :cond_6

    .line 17
    iget-object v6, v1, LLb/U;->j:Lqb/F;

    invoke-virtual {v2}, LLb/S;->f()I

    move-result v7

    iget-wide v8, v1, LLb/U;->h:J

    move v10, v4

    move-object/from16 v11, p1

    move v12, v0

    move v13, v5

    invoke-virtual/range {v6 .. v13}, Lqb/F;->d1(IJI[BII)V

    .line 18
    iget-object v5, v1, LLb/U;->j:Lqb/F;

    const/16 v6, 0x8

    invoke-virtual {v5, v6}, Lqb/F;->e1(I)V

    goto :goto_4

    .line 19
    :cond_6
    iget-object v5, v1, LLb/U;->j:Lqb/F;

    invoke-virtual {v5, v15}, Lqb/F;->e1(I)V

    .line 20
    :goto_4
    iget-object v5, v1, LLb/U;->j:Lqb/F;

    iget-object v6, v1, LLb/U;->k:Lqb/G;

    new-array v7, v14, [LLb/B;

    sget-object v8, LLb/B;->c:LLb/B;

    aput-object v8, v7, v15

    invoke-virtual {v3, v5, v6, v7}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 21
    iget-object v5, v1, LLb/U;->k:Lqb/G;

    invoke-virtual {v5}, Lqb/G;->d1()J

    move-result-wide v5

    .line 22
    iget-wide v7, v1, LLb/U;->h:J

    add-long/2addr v7, v5

    iput-wide v7, v1, LLb/U;->h:J

    goto :goto_3

    .line 23
    :cond_7
    sget-object v13, LLb/U;->q:Lorg/slf4j/Logger;

    invoke-interface {v13}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    move-result v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/16 v16, 0x3

    const/16 v17, 0x2

    const/4 v12, 0x4

    const-string v11, "Wrote at %d remain %d off %d len %d"

    if-eqz v6, :cond_8

    .line 24
    :try_start_2
    new-array v6, v12, [Ljava/lang/Object;

    iget-wide v7, v1, LLb/U;->h:J

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    aput-object v7, v6, v15

    sub-int v7, v4, v5

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v6, v14

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v6, v17

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v6, v16

    invoke-static {v11, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v13, v6}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 25
    :cond_8
    iget-object v6, v1, LLb/U;->l:Lqb/E;

    invoke-virtual {v2}, LLb/S;->f()I

    move-result v7

    iget-wide v8, v1, LLb/U;->h:J

    sub-int v10, v4, v5

    move-object/from16 v18, v11

    move-object/from16 v11, p1

    const/4 v14, 0x4

    move v12, v0

    move-object/from16 p3, v13

    move v13, v5

    invoke-virtual/range {v6 .. v13}, Lqb/E;->Y0(IJI[BII)V

    .line 26
    iget-object v6, v1, LLb/U;->l:Lqb/E;

    iget-object v7, v1, LLb/U;->m:Lqb/H;

    new-array v8, v15, [LLb/B;

    invoke-virtual {v3, v6, v7, v8}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 27
    iget-object v6, v1, LLb/U;->m:Lqb/H;

    invoke-virtual {v6}, Lqb/H;->Y0()J

    move-result-wide v6

    .line 28
    iget-wide v8, v1, LLb/U;->h:J

    add-long/2addr v8, v6

    iput-wide v8, v1, LLb/U;->h:J

    int-to-long v8, v4

    sub-long/2addr v8, v6

    long-to-int v4, v8

    int-to-long v8, v0

    add-long/2addr v8, v6

    long-to-int v0, v8

    .line 29
    invoke-interface/range {p3 .. p3}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    move-result v6

    if-eqz v6, :cond_9

    .line 30
    new-array v6, v14, [Ljava/lang/Object;

    iget-wide v7, v1, LLb/U;->h:J

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    aput-object v7, v6, v15

    sub-int v7, v4, v5

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x1

    aput-object v7, v6, v8

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    aput-object v7, v6, v17

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    aput-object v5, v6, v16

    move-object/from16 v5, v18

    invoke-static {v5, v6}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v6, p3

    invoke-interface {v6, v5}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_9
    :goto_5
    if-gtz v4, :cond_2

    if-eqz v3, :cond_a

    .line 31
    :try_start_3
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object v3, v0

    goto :goto_9

    :cond_a
    :goto_6
    invoke-virtual {v2}, LLb/S;->close()V

    return-void

    .line 32
    :goto_7
    :try_start_4
    throw v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    move-object v5, v0

    if-eqz v3, :cond_b

    .line 33
    :try_start_5
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_8

    :catchall_3
    move-exception v0

    move-object v3, v0

    :try_start_6
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_b
    :goto_8
    throw v5
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 34
    :goto_9
    :try_start_7
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    move-exception v0

    move-object v4, v0

    if-eqz v2, :cond_c

    .line 35
    :try_start_8
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_a

    :catchall_5
    move-exception v0

    move-object v2, v0

    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_c
    :goto_a
    throw v4

    .line 36
    :cond_d
    new-instance v0, Ljava/io/IOException;

    const-string v2, "Bad file descriptor"

    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/U;->n:LLb/S;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    iget-object v0, p0, LLb/U;->i:[B

    int-to-byte p1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, v0, v1, p1}, LLb/U;->write([BII)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 5
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LLb/U;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, LLb/U;->i([BIII)V

    return-void
.end method

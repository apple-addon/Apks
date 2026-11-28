.class public LLb/T;
.super Ljava/io/InputStream;
.source "SourceFile"


# static fields
.field public static final m:Lorg/slf4j/Logger;


# instance fields
.field public a:LLb/S;

.field public b:J

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:[B

.field public i:LLb/P;

.field public j:Z

.field public final k:Z

.field public l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/T;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/T;->m:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/P;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    move-object v0, p0

    move-object v1, p1

    .line 2
    invoke-direct/range {v0 .. v5}, LLb/T;-><init>(LLb/P;IIIZ)V

    return-void
.end method

.method public constructor <init>(LLb/P;IIIZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [B

    iput-object v0, p0, LLb/T;->h:[B

    .line 6
    iput-object p1, p0, LLb/T;->i:LLb/P;

    .line 7
    iput-boolean p5, p0, LLb/T;->k:Z

    .line 8
    iput p2, p0, LLb/T;->e:I

    .line 9
    iput p3, p0, LLb/T;->f:I

    .line 10
    iput p4, p0, LLb/T;->g:I

    .line 11
    :try_start_0
    invoke-virtual {p1}, LLb/P;->k()LLb/m0;

    move-result-object p2
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :try_start_1
    invoke-interface {p2}, Ldb/L;->o()Z

    move-result p3

    iput-boolean p3, p0, LLb/T;->l:Z

    .line 13
    invoke-virtual {p1}, LLb/P;->getType()I

    move-result p1

    const/16 p3, 0x10

    if-eq p1, p3, :cond_1

    .line 14
    invoke-virtual {p0}, LLb/T;->c()LLb/S;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ldb/B;->close()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    iget p1, p0, LLb/T;->e:I

    and-int/lit8 p1, p1, -0x51

    iput p1, p0, LLb/T;->e:I

    .line 16
    :cond_1
    invoke-virtual {p0, p2}, LLb/T;->e(LLb/n0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    :try_start_2
    invoke-interface {p2}, Ldb/L;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_3

    .line 18
    :goto_1
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p2, :cond_2

    .line 19
    :try_start_4
    invoke-interface {p2}, Ldb/L;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception p2

    :try_start_5
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    throw p3
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 20
    :goto_3
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object p1

    throw p1
.end method

.method public constructor <init>(LLb/P;LLb/m0;LLb/S;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 21
    invoke-direct {p0}, Ljava/io/InputStream;-><init>()V

    const/4 v0, 0x1

    .line 22
    new-array v0, v0, [B

    iput-object v0, p0, LLb/T;->h:[B

    .line 23
    iput-object p1, p0, LLb/T;->i:LLb/P;

    .line 24
    iput-object p3, p0, LLb/T;->a:LLb/S;

    const/4 p1, 0x0

    .line 25
    iput-boolean p1, p0, LLb/T;->k:Z

    .line 26
    invoke-virtual {p2}, LLb/m0;->o()Z

    move-result p1

    iput-boolean p1, p0, LLb/T;->l:Z

    .line 27
    :try_start_0
    invoke-virtual {p0, p2}, LLb/T;->e(LLb/n0;)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 28
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object p1

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ldb/d;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;,
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 3
    new-instance v1, LLb/P;

    invoke-direct {v1, p1, p2}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    const/4 v4, 0x7

    const/4 v5, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x1

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, LLb/T;-><init>(LLb/P;IIIZ)V

    return-void
.end method

.method public static i(LLb/O;)Ljava/io/IOException;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, LOb/g;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    move-object p0, v0

    .line 10
    check-cast p0, LOb/g;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    :cond_0
    instance-of v1, v0, Ljava/lang/InterruptedException;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    new-instance p0, Ljava/io/InterruptedIOException;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {p0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object p0
.end method


# virtual methods
.method public available()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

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
    iget-object v0, p0, LLb/T;->a:LLb/S;

    .line 3
    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    invoke-virtual {v0}, LLb/S;->m1()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LLb/T;->a:LLb/S;

    .line 14
    .line 15
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 16
    .line 17
    .line 18
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    monitor-exit p0

    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto :goto_2

    .line 23
    :cond_1
    :goto_0
    :try_start_1
    iget-object v1, p0, LLb/T;->i:LLb/P;

    .line 24
    .line 25
    instance-of v0, v1, LLb/W;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    move-object v0, v1

    .line 30
    check-cast v0, LLb/W;

    .line 31
    .line 32
    invoke-virtual {v0}, LLb/W;->n()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const/high16 v2, 0xff0000

    .line 37
    .line 38
    and-int v3, v0, v2

    .line 39
    .line 40
    iget v4, p0, LLb/T;->g:I

    .line 41
    .line 42
    const/16 v5, 0x80

    .line 43
    .line 44
    const/4 v6, 0x0

    .line 45
    const/16 v2, 0x20

    .line 46
    .line 47
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, LLb/T;->a:LLb/S;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    iget v2, p0, LLb/T;->e:I

    .line 55
    .line 56
    iget v3, p0, LLb/T;->f:I

    .line 57
    .line 58
    iget v4, p0, LLb/T;->g:I

    .line 59
    .line 60
    const/16 v5, 0x80

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, LLb/T;->a:LLb/S;

    .line 72
    .line 73
    :goto_1
    iget-object v0, p0, LLb/T;->a:LLb/S;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 74
    .line 75
    monitor-exit p0

    .line 76
    return-object v0

    .line 77
    :goto_2
    monitor-exit p0

    .line 78
    throw v0
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, LLb/T;->a:LLb/S;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, LLb/S;->close()V
    :try_end_0
    .catch LLb/O; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_2

    .line 12
    :catch_0
    move-exception v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :goto_0
    iput-object v0, p0, LLb/T;->h:[B

    .line 15
    .line 16
    iput-object v0, p0, LLb/T;->a:LLb/S;

    .line 17
    .line 18
    iget-boolean v0, p0, LLb/T;->k:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-object v0, p0, LLb/T;->i:LLb/P;

    .line 23
    .line 24
    invoke-virtual {v0}, LLb/P;->close()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void

    .line 28
    :goto_1
    :try_start_1
    invoke-static {v1}, LLb/T;->i(LLb/O;)Ljava/io/IOException;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    :goto_2
    iput-object v0, p0, LLb/T;->h:[B

    .line 34
    .line 35
    iput-object v0, p0, LLb/T;->a:LLb/S;

    .line 36
    .line 37
    iget-boolean v0, p0, LLb/T;->k:Z

    .line 38
    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, LLb/T;->i:LLb/P;

    .line 42
    .line 43
    invoke-virtual {v0}, LLb/P;->close()V

    .line 44
    .line 45
    .line 46
    :cond_2
    throw v1
.end method

.method public final e(LLb/n0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/T;->l:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, LLb/n0;->getReceiveBufferSize()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iput v0, p0, LLb/T;->c:I

    .line 10
    .line 11
    invoke-interface {p1}, LLb/n0;->getReceiveBufferSize()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iput p1, p0, LLb/T;->d:I

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-interface {p1}, LLb/n0;->getReceiveBufferSize()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    add-int/lit8 v0, v0, -0x46

    .line 23
    .line 24
    invoke-interface {p1}, LLb/n0;->q()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    add-int/lit8 v1, v1, -0x46

    .line 29
    .line 30
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, LLb/T;->c:I

    .line 35
    .line 36
    const/16 v0, 0x4000

    .line 37
    .line 38
    invoke-interface {p1, v0}, LLb/n0;->r(I)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, LLb/T;->j:Z

    .line 46
    .line 47
    invoke-interface {p1}, Ldb/L;->b()Ldb/i;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-interface {v0}, Ldb/i;->getReceiveBufferSize()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    add-int/lit8 v0, v0, -0x46

    .line 56
    .line 57
    invoke-interface {p1}, LLb/n0;->b3()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_1

    .line 62
    .line 63
    const p1, 0xffb9

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    const p1, 0xffffb9

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, LLb/T;->d:I

    .line 75
    .line 76
    sget-object p1, LLb/T;->m:Lorg/slf4j/Logger;

    .line 77
    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 81
    .line 82
    .line 83
    const-string v1, "Enabling LARGE_READX with "

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget v1, p0, LLb/T;->d:I

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    sget-object p1, LLb/T;->m:Lorg/slf4j/Logger;

    .line 102
    .line 103
    const-string v0, "LARGE_READX disabled"

    .line 104
    .line 105
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget p1, p0, LLb/T;->c:I

    .line 109
    .line 110
    iput p1, p0, LLb/T;->d:I

    .line 111
    .line 112
    :goto_1
    sget-object p1, LLb/T;->m:Lorg/slf4j/Logger;

    .line 113
    .line 114
    invoke-interface {p1}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    new-instance v0, Ljava/lang/StringBuilder;

    .line 121
    .line 122
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 123
    .line 124
    .line 125
    const-string v1, "Negotiated file read size is "

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    iget v1, p0, LLb/T;->d:I

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-interface {p1, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    :cond_3
    return-void
.end method

.method public f()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/T;->c()LLb/S;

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

.method public g([BII)I
    .locals 28
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    move/from16 v0, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    if-gtz v3, :cond_0

    .line 11
    .line 12
    return v4

    .line 13
    :cond_0
    iget-wide v5, v1, LLb/T;->b:J

    .line 14
    .line 15
    iget-object v7, v1, LLb/T;->h:[B

    .line 16
    .line 17
    if-eqz v7, :cond_13

    .line 18
    .line 19
    invoke-virtual/range {p0 .. p0}, LLb/T;->c()LLb/S;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    :try_start_0
    invoke-virtual {v7}, LLb/S;->i()LLb/m0;

    .line 24
    .line 25
    .line 26
    move-result-object v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    :try_start_1
    sget-object v9, LLb/T;->m:Lorg/slf4j/Logger;

    .line 28
    .line 29
    invoke-interface {v9}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 30
    .line 31
    .line 32
    move-result v10

    .line 33
    if-eqz v10, :cond_1

    .line 34
    .line 35
    new-instance v10, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    const-string v11, "read: fid="

    .line 41
    .line 42
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v11, ",off="

    .line 49
    .line 50
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v10, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    const-string v11, ",len="

    .line 57
    .line 58
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-interface {v9, v10}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    move-object v2, v0

    .line 74
    goto/16 :goto_c

    .line 75
    .line 76
    :cond_1
    :goto_0
    new-instance v9, Lqb/t;

    .line 77
    .line 78
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 79
    .line 80
    .line 81
    move-result-object v10

    .line 82
    invoke-direct {v9, v10, v2, v0}, Lqb/t;-><init>(Ldb/i;[BI)V

    .line 83
    .line 84
    .line 85
    iget-object v10, v1, LLb/T;->i:LLb/P;

    .line 86
    .line 87
    invoke-virtual {v10}, LLb/P;->getType()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    const/4 v11, 0x1

    .line 92
    if-ne v10, v11, :cond_2

    .line 93
    .line 94
    iget v12, v1, LLb/T;->d:I

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    iget v12, v1, LLb/T;->c:I

    .line 98
    .line 99
    :goto_1
    move v13, v3

    .line 100
    move v3, v0

    .line 101
    :goto_2
    if-le v13, v12, :cond_3

    .line 102
    .line 103
    move v15, v12

    .line 104
    goto :goto_3

    .line 105
    :cond_3
    move v15, v13

    .line 106
    :goto_3
    sget-object v0, LLb/T;->m:Lorg/slf4j/Logger;

    .line 107
    .line 108
    invoke-interface {v0}, Lorg/slf4j/Logger;->isTraceEnabled()Z

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    if-eqz v14, :cond_4

    .line 113
    .line 114
    new-instance v14, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v4, "read: len="

    .line 120
    .line 121
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v4, ",r="

    .line 128
    .line 129
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v4, ",fp="

    .line 136
    .line 137
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    move/from16 v21, v12

    .line 141
    .line 142
    iget-wide v11, v1, LLb/T;->b:J

    .line 143
    .line 144
    invoke-virtual {v14, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v11, ",b.length="

    .line 148
    .line 149
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    array-length v11, v2

    .line 153
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v11

    .line 160
    invoke-interface {v0, v11}, Lorg/slf4j/Logger;->trace(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 161
    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_4
    move/from16 v21, v12

    .line 165
    .line 166
    :goto_4
    const/16 v12, 0x10

    .line 167
    .line 168
    :try_start_2
    invoke-virtual {v8}, LLb/m0;->o()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    const-wide/16 v22, -0x1

    .line 173
    .line 174
    const-wide/16 v24, 0x0

    .line 175
    .line 176
    if-eqz v0, :cond_9

    .line 177
    .line 178
    new-instance v0, Lyb/c;

    .line 179
    .line 180
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 181
    .line 182
    .line 183
    move-result-object v14

    .line 184
    invoke-virtual {v7}, LLb/S;->g()[B

    .line 185
    .line 186
    .line 187
    move-result-object v4

    .line 188
    invoke-direct {v0, v14, v4, v2, v3}, Lyb/c;-><init>(Ldb/i;[B[BI)V

    .line 189
    .line 190
    .line 191
    if-ne v10, v12, :cond_5

    .line 192
    .line 193
    move-wide/from16 v11, v24

    .line 194
    .line 195
    goto :goto_5

    .line 196
    :cond_5
    iget-wide v11, v1, LLb/T;->b:J

    .line 197
    .line 198
    :goto_5
    invoke-virtual {v0, v11, v12}, Lyb/c;->g1(J)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0, v15}, Lyb/c;->j1(I)V

    .line 202
    .line 203
    .line 204
    sub-int v4, v13, v15

    .line 205
    .line 206
    invoke-virtual {v0, v4}, Lyb/c;->k1(I)V
    :try_end_2
    .catch LLb/O; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 207
    .line 208
    .line 209
    const/4 v4, 0x1

    .line 210
    :try_start_3
    new-array v11, v4, [LLb/B;

    .line 211
    .line 212
    sget-object v12, LLb/B;->c:LLb/B;

    .line 213
    .line 214
    const/4 v14, 0x0

    .line 215
    aput-object v12, v11, v14

    .line 216
    .line 217
    invoke-virtual {v8, v0, v11}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Lyb/d;

    .line 222
    .line 223
    invoke-virtual {v0}, Lyb/d;->b1()I

    .line 224
    .line 225
    .line 226
    move-result v0
    :try_end_3
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 227
    goto :goto_6

    .line 228
    :catch_0
    move-exception v0

    .line 229
    :try_start_4
    invoke-virtual {v0}, LLb/O;->c()I

    .line 230
    .line 231
    .line 232
    move-result v11

    .line 233
    const v12, -0x3fffffef    # -2.000004f

    .line 234
    .line 235
    .line 236
    if-ne v11, v12, :cond_8

    .line 237
    .line 238
    sget-object v11, LLb/T;->m:Lorg/slf4j/Logger;

    .line 239
    .line 240
    const-string v12, "Reached end of file"

    .line 241
    .line 242
    invoke-interface {v11, v12, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 243
    .line 244
    .line 245
    const/4 v0, -0x1

    .line 246
    :goto_6
    if-gtz v0, :cond_7

    .line 247
    .line 248
    iget-wide v2, v1, LLb/T;->b:J
    :try_end_4
    .catch LLb/O; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 249
    .line 250
    sub-long v9, v2, v5

    .line 251
    .line 252
    cmp-long v0, v9, v24

    .line 253
    .line 254
    if-lez v0, :cond_6

    .line 255
    .line 256
    sub-long v22, v2, v5

    .line 257
    .line 258
    :cond_6
    move-wide/from16 v2, v22

    .line 259
    .line 260
    long-to-int v0, v2

    .line 261
    :try_start_5
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 262
    .line 263
    .line 264
    invoke-virtual {v7}, LLb/S;->close()V

    .line 265
    .line 266
    .line 267
    return v0

    .line 268
    :catchall_1
    move-exception v0

    .line 269
    move-object v2, v0

    .line 270
    goto/16 :goto_e

    .line 271
    .line 272
    :catch_1
    move-exception v0

    .line 273
    const/16 v2, 0x10

    .line 274
    .line 275
    goto/16 :goto_b

    .line 276
    .line 277
    :cond_7
    :try_start_6
    iget-wide v11, v1, LLb/T;->b:J

    .line 278
    .line 279
    move-wide/from16 v26, v5

    .line 280
    .line 281
    int-to-long v4, v0

    .line 282
    add-long/2addr v11, v4

    .line 283
    iput-wide v11, v1, LLb/T;->b:J

    .line 284
    .line 285
    add-int/2addr v3, v0

    .line 286
    sub-int/2addr v13, v0

    .line 287
    move v12, v15

    .line 288
    move/from16 v5, v21

    .line 289
    .line 290
    const/4 v4, 0x1

    .line 291
    const/4 v11, 0x0

    .line 292
    goto/16 :goto_9

    .line 293
    .line 294
    :cond_8
    throw v0

    .line 295
    :cond_9
    move-wide/from16 v26, v5

    .line 296
    .line 297
    new-instance v0, Lqb/s;

    .line 298
    .line 299
    invoke-virtual {v8}, LLb/m0;->b()Ldb/i;

    .line 300
    .line 301
    .line 302
    move-result-object v4

    .line 303
    invoke-virtual {v7}, LLb/S;->f()I

    .line 304
    .line 305
    .line 306
    move-result v16

    .line 307
    iget-wide v5, v1, LLb/T;->b:J

    .line 308
    .line 309
    const/16 v20, 0x0

    .line 310
    .line 311
    move-object v14, v0

    .line 312
    move v12, v15

    .line 313
    move-object v15, v4

    .line 314
    move-wide/from16 v17, v5

    .line 315
    .line 316
    move/from16 v19, v12

    .line 317
    .line 318
    invoke-direct/range {v14 .. v20}, Lqb/s;-><init>(Ldb/i;IJILpb/c;)V

    .line 319
    .line 320
    .line 321
    const/16 v4, 0x10

    .line 322
    .line 323
    if-ne v10, v4, :cond_b

    .line 324
    .line 325
    const/16 v4, 0x400

    .line 326
    .line 327
    invoke-virtual {v0, v4}, Lqb/s;->h1(I)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0, v4}, Lqb/s;->g1(I)V

    .line 331
    .line 332
    .line 333
    invoke-virtual {v0, v4}, Lqb/s;->k1(I)V

    .line 334
    .line 335
    .line 336
    :cond_a
    :goto_7
    const/4 v4, 0x1

    .line 337
    goto :goto_8

    .line 338
    :cond_b
    iget-boolean v4, v1, LLb/T;->j:Z

    .line 339
    .line 340
    if-eqz v4, :cond_a

    .line 341
    .line 342
    const v4, 0xffff

    .line 343
    .line 344
    .line 345
    and-int v5, v12, v4

    .line 346
    .line 347
    invoke-virtual {v0, v5}, Lqb/s;->g1(I)V

    .line 348
    .line 349
    .line 350
    shr-int/lit8 v5, v12, 0x10

    .line 351
    .line 352
    and-int/2addr v4, v5

    .line 353
    invoke-virtual {v0, v4}, Lqb/s;->i1(I)V

    .line 354
    .line 355
    .line 356
    goto :goto_7

    .line 357
    :goto_8
    new-array v5, v4, [LLb/B;

    .line 358
    .line 359
    sget-object v6, LLb/B;->c:LLb/B;

    .line 360
    .line 361
    const/4 v11, 0x0

    .line 362
    aput-object v6, v5, v11

    .line 363
    .line 364
    invoke-virtual {v8, v0, v9, v5}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 365
    .line 366
    .line 367
    invoke-virtual {v9}, Lqb/t;->f1()I

    .line 368
    .line 369
    .line 370
    move-result v0
    :try_end_6
    .catch LLb/O; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 371
    if-gtz v0, :cond_d

    .line 372
    .line 373
    :try_start_7
    iget-wide v2, v1, LLb/T;->b:J
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 374
    .line 375
    sub-long v4, v2, v26

    .line 376
    .line 377
    cmp-long v0, v4, v24

    .line 378
    .line 379
    if-lez v0, :cond_c

    .line 380
    .line 381
    sub-long v22, v2, v26

    .line 382
    .line 383
    :cond_c
    move-wide/from16 v2, v22

    .line 384
    .line 385
    long-to-int v0, v2

    .line 386
    :try_start_8
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 387
    .line 388
    .line 389
    invoke-virtual {v7}, LLb/S;->close()V

    .line 390
    .line 391
    .line 392
    return v0

    .line 393
    :cond_d
    :try_start_9
    iget-wide v5, v1, LLb/T;->b:J

    .line 394
    .line 395
    int-to-long v14, v0

    .line 396
    add-long/2addr v5, v14

    .line 397
    iput-wide v5, v1, LLb/T;->b:J

    .line 398
    .line 399
    sub-int/2addr v13, v0

    .line 400
    invoke-virtual {v9, v0}, Lqb/t;->d1(I)V

    .line 401
    .line 402
    .line 403
    move/from16 v5, v21

    .line 404
    .line 405
    :goto_9
    if-le v13, v5, :cond_f

    .line 406
    .line 407
    if-eq v0, v12, :cond_e

    .line 408
    .line 409
    goto :goto_a

    .line 410
    :cond_e
    move v12, v5

    .line 411
    move-wide/from16 v5, v26

    .line 412
    .line 413
    const/4 v4, 0x0

    .line 414
    const/4 v11, 0x1

    .line 415
    goto/16 :goto_2

    .line 416
    .line 417
    :cond_f
    :goto_a
    iget-wide v2, v1, LLb/T;->b:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 418
    .line 419
    sub-long v2, v2, v26

    .line 420
    .line 421
    long-to-int v0, v2

    .line 422
    :try_start_a
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 423
    .line 424
    .line 425
    invoke-virtual {v7}, LLb/S;->close()V

    .line 426
    .line 427
    .line 428
    return v0

    .line 429
    :goto_b
    if-ne v10, v2, :cond_10

    .line 430
    .line 431
    :try_start_b
    invoke-virtual {v0}, LLb/O;->c()I

    .line 432
    .line 433
    .line 434
    move-result v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 435
    const v3, -0x3ffffeb5    # -2.000079f

    .line 436
    .line 437
    .line 438
    if-ne v2, v3, :cond_10

    .line 439
    .line 440
    :try_start_c
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    .line 441
    .line 442
    .line 443
    invoke-virtual {v7}, LLb/S;->close()V

    .line 444
    .line 445
    .line 446
    const/4 v2, -0x1

    .line 447
    return v2

    .line 448
    :cond_10
    :try_start_d
    invoke-static {v0}, LLb/T;->i(LLb/O;)Ljava/io/IOException;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    throw v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 453
    :goto_c
    :try_start_e
    throw v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    .line 454
    :catchall_2
    move-exception v0

    .line 455
    move-object v3, v0

    .line 456
    if-eqz v8, :cond_11

    .line 457
    .line 458
    :try_start_f
    invoke-virtual {v8}, LLb/m0;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 459
    .line 460
    .line 461
    goto :goto_d

    .line 462
    :catchall_3
    move-exception v0

    .line 463
    move-object v4, v0

    .line 464
    :try_start_10
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 465
    .line 466
    .line 467
    :cond_11
    :goto_d
    throw v3
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 468
    :goto_e
    :try_start_11
    throw v2
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 469
    :catchall_4
    move-exception v0

    .line 470
    move-object v3, v0

    .line 471
    if-eqz v7, :cond_12

    .line 472
    .line 473
    :try_start_12
    invoke-virtual {v7}, LLb/S;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_5

    .line 474
    .line 475
    .line 476
    goto :goto_f

    .line 477
    :catchall_5
    move-exception v0

    .line 478
    move-object v4, v0

    .line 479
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 480
    .line 481
    .line 482
    :cond_12
    :goto_f
    throw v3

    .line 483
    :cond_13
    new-instance v0, Ljava/io/IOException;

    .line 484
    .line 485
    const-string v2, "Bad file descriptor"

    .line 486
    .line 487
    invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    throw v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/T;->h:[B

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LLb/T;->read([BII)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, LLb/T;->h:[B

    aget-byte v0, v0, v2

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 3
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LLb/T;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 4
    invoke-virtual {p0, p1, p2, p3}, LLb/T;->g([BII)I

    move-result p1

    return p1
.end method

.method public skip(J)J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-lez v2, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LLb/T;->b:J

    .line 8
    .line 9
    add-long/2addr v0, p1

    .line 10
    iput-wide v0, p0, LLb/T;->b:J

    .line 11
    .line 12
    return-wide p1

    .line 13
    :cond_0
    return-wide v0
.end method

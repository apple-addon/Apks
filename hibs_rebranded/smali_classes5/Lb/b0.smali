.class public LLb/b0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/E;


# static fields
.field public static final n:Lorg/slf4j/Logger;

.field public static final o:I = 0x842


# instance fields
.field public a:LLb/P;

.field public b:J

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:[B

.field public i:Lqb/G;

.field public j:Z

.field public final k:Z

.field public l:LLb/S;

.field public m:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LLb/b0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/b0;->n:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(LLb/P;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x7

    const/4 v1, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v1}, LLb/b0;-><init>(LLb/P;Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(LLb/P;Ljava/lang/String;IZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, LLb/b0;->d:I

    iput v0, p0, LLb/b0;->g:I

    const/16 v0, 0x8

    .line 6
    new-array v0, v0, [B

    iput-object v0, p0, LLb/b0;->h:[B

    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, LLb/b0;->i:Lqb/G;

    .line 8
    iput-object p1, p0, LLb/b0;->a:LLb/P;

    .line 9
    iput p3, p0, LLb/b0;->m:I

    .line 10
    iput-boolean p4, p0, LLb/b0;->k:Z

    .line 11
    :try_start_0
    invoke-virtual {p1}, LLb/P;->k()LLb/m0;

    move-result-object p1
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    :try_start_1
    const-string p3, "r"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p3

    const/4 p4, 0x1

    if-eqz p3, :cond_0

    const/16 p2, 0x11

    .line 13
    iput p2, p0, LLb/b0;->c:I

    .line 14
    iput p4, p0, LLb/b0;->d:I

    goto :goto_0

    :catchall_0
    move-exception p2

    goto/16 :goto_2

    .line 15
    :cond_0
    const-string p3, "rw"

    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    const/16 p2, 0x17

    .line 16
    iput p2, p0, LLb/b0;->c:I

    .line 17
    new-instance p2, Lqb/G;

    invoke-interface {p1}, Ldb/L;->b()Ldb/i;

    move-result-object p3

    invoke-direct {p2, p3}, Lqb/G;-><init>(Ldb/i;)V

    iput-object p2, p0, LLb/b0;->i:Lqb/G;

    const/16 p2, 0x842

    .line 18
    iput p2, p0, LLb/b0;->g:I

    const/4 p2, 0x3

    .line 19
    iput p2, p0, LLb/b0;->d:I

    .line 20
    :goto_0
    invoke-virtual {p0}, LLb/b0;->c()LLb/S;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-interface {p2}, Ldb/B;->close()V

    .line 21
    :cond_1
    invoke-interface {p1}, LLb/n0;->getReceiveBufferSize()I

    move-result p2

    add-int/lit8 p2, p2, -0x46

    iput p2, p0, LLb/b0;->e:I

    .line 22
    invoke-interface {p1}, LLb/n0;->getSendBufferSize()I

    move-result p2

    add-int/lit8 p2, p2, -0x46

    iput p2, p0, LLb/b0;->f:I

    const/16 p2, 0x4000

    .line 23
    invoke-interface {p1, p2}, LLb/n0;->r(I)Z

    move-result p2

    const p3, 0xffb9

    if-eqz p2, :cond_3

    .line 24
    iput-boolean p4, p0, LLb/b0;->j:Z

    .line 25
    invoke-interface {p1}, Ldb/L;->b()Ldb/i;

    move-result-object p2

    invoke-interface {p2}, Ldb/i;->getReceiveBufferSize()I

    move-result p2

    add-int/lit8 p2, p2, -0x46

    invoke-interface {p1}, LLb/n0;->b3()Z

    move-result p4

    if-eqz p4, :cond_2

    const p4, 0xffb9

    goto :goto_1

    :cond_2
    const p4, 0xffffb9

    :goto_1
    invoke-static {p2, p4}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, LLb/b0;->e:I

    :cond_3
    const p2, 0x8000

    .line 26
    invoke-interface {p1, p2}, LLb/n0;->r(I)Z

    move-result p2

    if-eqz p2, :cond_4

    invoke-interface {p1}, LLb/n0;->b3()Z

    move-result p2

    if-nez p2, :cond_4

    .line 27
    invoke-interface {p1}, Ldb/L;->b()Ldb/i;

    move-result-object p2

    invoke-interface {p2}, Ldb/i;->getSendBufferSize()I

    move-result p2

    add-int/lit8 p2, p2, -0x46

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, LLb/b0;->f:I

    :cond_4
    const-wide/16 p2, 0x0

    .line 28
    iput-wide p2, p0, LLb/b0;->b:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    :try_start_2
    invoke-interface {p1}, Ldb/L;->close()V
    :try_end_2
    .catch Ldb/e; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_4

    .line 30
    :cond_5
    :try_start_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    const-string p3, "Invalid mode"

    invoke-direct {p2, p3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 31
    :goto_2
    :try_start_4
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p1, :cond_6

    .line 32
    :try_start_5
    invoke-interface {p1}, Ldb/L;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception p1

    :try_start_6
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_6
    :goto_3
    throw p3
    :try_end_6
    .catch Ldb/e; {:try_start_6 .. :try_end_6} :catch_0

    .line 33
    :goto_4
    invoke-static {p1}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object p1

    throw p1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILdb/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;,
            Ljava/net/MalformedURLException;
        }
    .end annotation

    .line 3
    new-instance v0, LLb/P;

    invoke-direct {v0, p1, p4}, LLb/P;-><init>(Ljava/lang/String;Ldb/d;)V

    const/4 p1, 0x1

    invoke-direct {p0, v0, p2, p3, p1}, LLb/b0;-><init>(LLb/P;Ljava/lang/String;IZ)V

    return-void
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
    iget-object v0, p0, LLb/b0;->l:LLb/S;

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
    iget-object v0, p0, LLb/b0;->l:LLb/S;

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
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    :try_start_1
    iget-object v1, p0, LLb/b0;->a:LLb/P;

    .line 24
    .line 25
    iget v2, p0, LLb/b0;->c:I

    .line 26
    .line 27
    iget v3, p0, LLb/b0;->d:I

    .line 28
    .line 29
    iget v4, p0, LLb/b0;->m:I

    .line 30
    .line 31
    iget v6, p0, LLb/b0;->g:I

    .line 32
    .line 33
    const/16 v5, 0x80

    .line 34
    .line 35
    invoke-virtual/range {v1 .. v6}, LLb/P;->j2(IIIII)LLb/S;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, LLb/S;->c()LLb/S;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, LLb/b0;->l:LLb/S;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return-object v0

    .line 47
    :goto_1
    monitor-exit p0

    .line 48
    throw v0
.end method

.method public declared-synchronized close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LLb/b0;->l:LLb/S;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    :try_start_1
    invoke-virtual {v0}, LLb/S;->close()V
    :try_end_1
    .catch Ldb/e; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    :try_start_2
    iput-object v0, p0, LLb/b0;->l:LLb/S;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_2

    .line 15
    :catch_0
    move-exception v0

    .line 16
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 21
    :cond_0
    :goto_0
    :try_start_3
    iget-object v0, p0, LLb/b0;->a:LLb/P;

    .line 22
    .line 23
    invoke-virtual {v0}, LLb/P;->e()V

    .line 24
    .line 25
    .line 26
    iget-boolean v0, p0, LLb/b0;->k:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iget-object v0, p0, LLb/b0;->a:LLb/P;

    .line 31
    .line 32
    invoke-virtual {v0}, LLb/P;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception v0

    .line 37
    goto :goto_3

    .line 38
    :cond_1
    :goto_1
    monitor-exit p0

    .line 39
    return-void

    .line 40
    :goto_2
    :try_start_4
    iget-object v1, p0, LLb/b0;->a:LLb/P;

    .line 41
    .line 42
    invoke-virtual {v1}, LLb/P;->e()V

    .line 43
    .line 44
    .line 45
    iget-boolean v1, p0, LLb/b0;->k:Z

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    iget-object v1, p0, LLb/b0;->a:LLb/P;

    .line 50
    .line 51
    invoke-virtual {v1}, LLb/P;->close()V

    .line 52
    .line 53
    .line 54
    :cond_2
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 55
    :goto_3
    monitor-exit p0

    .line 56
    throw v0
.end method

.method public e()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/b0;->c()LLb/S;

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

.method public getFilePointer()J
    .locals 2

    .line 1
    iget-wide v0, p0, LLb/b0;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public length()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->a:LLb/P;

    .line 2
    .line 3
    invoke-virtual {v0}, LLb/P;->length()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public read()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 35
    iget-object v0, p0, LLb/b0;->h:[B

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    return v1

    .line 36
    :cond_0
    iget-object v0, p0, LLb/b0;->h:[B

    aget-byte v0, v0, v2

    and-int/lit16 v0, v0, 0xff

    return v0
.end method

.method public read([B)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 37
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->read([BII)I

    move-result p1

    return p1
.end method

.method public read([BII)I
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const/4 v3, 0x0

    if-gtz p3, :cond_0

    return v3

    .line 2
    :cond_0
    iget-wide v4, v1, LLb/b0;->b:J

    .line 3
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LLb/b0;->c()LLb/S;

    move-result-object v6
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_1

    .line 4
    :try_start_1
    invoke-virtual {v6}, LLb/S;->i()LLb/m0;

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 5
    :try_start_2
    new-instance v8, Lqb/t;

    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    move-result-object v0

    move/from16 v9, p2

    invoke-direct {v8, v0, v2, v9}, Lqb/t;-><init>(Ldb/i;[BI)V

    move/from16 v10, p3

    .line 6
    :goto_0
    iget v0, v1, LLb/b0;->e:I

    if-le v10, v0, :cond_1

    move v14, v0

    goto :goto_1

    :cond_1
    move v14, v10

    .line 7
    :goto_1
    invoke-virtual {v7}, LLb/m0;->o()Z

    move-result v0

    const/4 v15, 0x1

    if-eqz v0, :cond_3

    .line 8
    new-instance v0, Lyb/c;

    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    move-result-object v11

    invoke-virtual {v6}, LLb/S;->g()[B

    move-result-object v12

    invoke-direct {v0, v11, v12, v2, v9}, Lyb/c;-><init>(Ldb/i;[B[BI)V

    .line 9
    iget-wide v11, v1, LLb/b0;->b:J

    invoke-virtual {v0, v11, v12}, Lyb/c;->g1(J)V

    .line 10
    invoke-virtual {v0, v14}, Lyb/c;->j1(I)V

    sub-int v11, v10, v9

    .line 11
    invoke-virtual {v0, v11}, Lyb/c;->k1(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 12
    :try_start_3
    new-array v11, v15, [LLb/B;

    sget-object v12, LLb/B;->c:LLb/B;

    aput-object v12, v11, v3

    invoke-virtual {v7, v0, v11}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    move-result-object v0

    check-cast v0, Lyb/d;

    .line 13
    invoke-virtual {v0}, Lyb/d;->b1()I

    move-result v0
    :try_end_3
    .catch LLb/O; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object v2, v0

    goto/16 :goto_6

    :catch_0
    move-exception v0

    .line 14
    :try_start_4
    invoke-virtual {v0}, LLb/O;->c()I

    move-result v11

    const v12, -0x3fffffef    # -2.000004f

    if-ne v11, v12, :cond_2

    .line 15
    sget-object v11, LLb/b0;->n:Lorg/slf4j/Logger;

    const-string v12, "Reached end of file"

    invoke-interface {v11, v12, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, -0x1

    :goto_2
    move-wide/from16 v18, v4

    move v5, v14

    const/4 v4, 0x0

    goto :goto_3

    .line 16
    :cond_2
    throw v0

    .line 17
    :cond_3
    new-instance v0, Lqb/s;

    invoke-virtual {v7}, LLb/m0;->b()Ldb/i;

    move-result-object v12

    invoke-virtual {v6}, LLb/S;->f()I

    move-result v13

    move-wide/from16 v18, v4

    iget-wide v3, v1, LLb/b0;->b:J

    const/16 v17, 0x0

    move-object v11, v0

    move v5, v14

    const/4 v2, 0x1

    move-wide v14, v3

    move/from16 v16, v5

    invoke-direct/range {v11 .. v17}, Lqb/s;-><init>(Ldb/i;IJILpb/c;)V

    .line 18
    iget-boolean v3, v1, LLb/b0;->j:Z

    if-eqz v3, :cond_4

    const v3, 0xffff

    and-int v4, v5, v3

    .line 19
    invoke-virtual {v0, v4}, Lqb/s;->g1(I)V

    shr-int/lit8 v4, v5, 0x10

    and-int/2addr v3, v4

    .line 20
    invoke-virtual {v0, v3}, Lqb/s;->i1(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 21
    :cond_4
    :try_start_5
    new-array v2, v2, [LLb/B;

    sget-object v3, LLb/B;->c:LLb/B;

    const/4 v4, 0x0

    aput-object v3, v2, v4

    invoke-virtual {v7, v0, v8, v2}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 22
    invoke-virtual {v8}, Lqb/t;->f1()I

    move-result v0
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_3
    if-gtz v0, :cond_6

    .line 23
    :try_start_6
    iget-wide v2, v1, LLb/b0;->b:J
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    sub-long v4, v2, v18

    const-wide/16 v8, 0x0

    cmp-long v0, v4, v8

    if-lez v0, :cond_5

    sub-long v2, v2, v18

    goto :goto_4

    :cond_5
    const-wide/16 v2, -0x1

    :goto_4
    long-to-int v0, v2

    .line 24
    :try_start_7
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    invoke-virtual {v6}, LLb/S;->close()V
    :try_end_8
    .catch Ldb/e; {:try_start_8 .. :try_end_8} :catch_1

    return v0

    :catch_1
    move-exception v0

    goto :goto_a

    :catchall_1
    move-exception v0

    move-object v2, v0

    goto :goto_8

    .line 25
    :cond_6
    :try_start_9
    iget-wide v2, v1, LLb/b0;->b:J

    int-to-long v11, v0

    add-long/2addr v2, v11

    iput-wide v2, v1, LLb/b0;->b:J

    sub-int/2addr v10, v0

    add-int/2addr v9, v0

    .line 26
    invoke-virtual {v8, v0}, Lqb/t;->d1(I)V

    if-lez v10, :cond_8

    if-eq v0, v5, :cond_7

    goto :goto_5

    :cond_7
    move-object/from16 v2, p1

    move-wide/from16 v4, v18

    const/4 v3, 0x0

    goto/16 :goto_0

    .line 27
    :cond_8
    :goto_5
    iget-wide v2, v1, LLb/b0;->b:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    sub-long v2, v2, v18

    long-to-int v0, v2

    .line 28
    :try_start_a
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :try_start_b
    invoke-virtual {v6}, LLb/S;->close()V
    :try_end_b
    .catch Ldb/e; {:try_start_b .. :try_end_b} :catch_1

    return v0

    :catch_2
    move-exception v0

    .line 29
    :try_start_c
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object v0

    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 30
    :goto_6
    :try_start_d
    throw v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :catchall_2
    move-exception v0

    move-object v3, v0

    if-eqz v7, :cond_9

    .line 31
    :try_start_e
    invoke-virtual {v7}, LLb/m0;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v0

    move-object v4, v0

    :try_start_f
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_9
    :goto_7
    throw v3
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 32
    :goto_8
    :try_start_10
    throw v2
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    :catchall_4
    move-exception v0

    move-object v3, v0

    if-eqz v6, :cond_a

    .line 33
    :try_start_11
    invoke-virtual {v6}, LLb/S;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    goto :goto_9

    :catchall_5
    move-exception v0

    move-object v4, v0

    :try_start_12
    invoke-virtual {v2, v4}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_a
    :goto_9
    throw v3
    :try_end_12
    .catch Ldb/e; {:try_start_12 .. :try_end_12} :catch_1

    .line 34
    :goto_a
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object v0

    throw v0
.end method

.method public final readBoolean()Z
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {p0, v0, v1, v2}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    aget-byte v0, v0, v1

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    return v1

    .line 19
    :cond_1
    new-instance v0, LLb/M;

    .line 20
    .line 21
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public final readByte()B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    aget-byte v0, v0, v2

    .line 14
    .line 15
    return v0

    .line 16
    :cond_0
    new-instance v0, LLb/M;

    .line 17
    .line 18
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0
.end method

.method public final readChar()C
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LNb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    int-to-char v0, v0

    .line 18
    return v0

    .line 19
    :cond_0
    new-instance v0, LLb/M;

    .line 20
    .line 21
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public final readDouble()D
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LLb/b0;->h:[B

    .line 13
    .line 14
    invoke-static {v0, v2}, LNb/c;->a([BI)D

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    new-instance v0, LLb/M;

    .line 20
    .line 21
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public final readFloat()F
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LNb/c;->c([BI)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LLb/M;

    .line 19
    .line 20
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final readFully([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 4
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->readFully([BII)V

    return-void
.end method

.method public final readFully([BII)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    :cond_0
    add-int v1, p2, v0

    sub-int v2, p3, v0

    .line 2
    invoke-virtual {p0, p1, v1, v2}, LLb/b0;->read([BII)I

    move-result v1

    if-ltz v1, :cond_1

    add-int/2addr v0, v1

    if-lt v0, p3, :cond_0

    return-void

    .line 3
    :cond_1
    new-instance p1, LLb/M;

    invoke-direct {p1}, LLb/M;-><init>()V

    throw p1
.end method

.method public final readInt()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LNb/c;->i([BI)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LLb/M;

    .line 19
    .line 20
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final readLine()Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuffer;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, -0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, -0x1

    .line 9
    :goto_0
    if-nez v2, :cond_2

    .line 10
    .line 11
    invoke-virtual {p0}, LLb/b0;->read()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    if-eq v3, v1, :cond_1

    .line 17
    .line 18
    const/16 v5, 0xa

    .line 19
    .line 20
    if-eq v3, v5, :cond_1

    .line 21
    .line 22
    const/16 v6, 0xd

    .line 23
    .line 24
    if-eq v3, v6, :cond_0

    .line 25
    .line 26
    int-to-char v4, v3

    .line 27
    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-wide v6, p0, LLb/b0;->b:J

    .line 32
    .line 33
    invoke-virtual {p0}, LLb/b0;->read()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eq v2, v5, :cond_1

    .line 38
    .line 39
    iput-wide v6, p0, LLb/b0;->b:J

    .line 40
    .line 41
    :cond_1
    const/4 v2, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    if-ne v3, v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_3

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    return-object v0

    .line 53
    :cond_3
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public final readLong()J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-ltz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, LLb/b0;->h:[B

    .line 13
    .line 14
    invoke-static {v0, v2}, LNb/c;->k([BI)J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    new-instance v0, LLb/M;

    .line 20
    .line 21
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method

.method public final readShort()S
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LNb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LLb/M;

    .line 19
    .line 20
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final readUTF()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LLb/b0;->readUnsignedShort()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-array v1, v0, [B

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {p0, v1, v2, v0}, LLb/b0;->read([BII)I

    .line 9
    .line 10
    .line 11
    :try_start_0
    invoke-static {v1, v2, v0}, LNb/c;->m([BII)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    return-object v0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    new-instance v1, LLb/O;

    .line 18
    .line 19
    const-string v2, ""

    .line 20
    .line 21
    invoke-direct {v1, v2, v0}, LLb/O;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    throw v1
.end method

.method public final readUnsignedByte()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    aget-byte v0, v0, v2

    .line 14
    .line 15
    and-int/lit16 v0, v0, 0xff

    .line 16
    .line 17
    return v0

    .line 18
    :cond_0
    new-instance v0, LLb/M;

    .line 19
    .line 20
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0
.end method

.method public final readUnsignedShort()I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LLb/b0;->read([BII)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LLb/b0;->h:[B

    .line 12
    .line 13
    invoke-static {v0, v2}, LNb/c;->g([BI)S

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const v1, 0xffff

    .line 18
    .line 19
    .line 20
    and-int/2addr v0, v1

    .line 21
    return v0

    .line 22
    :cond_0
    new-instance v0, LLb/M;

    .line 23
    .line 24
    invoke-direct {v0}, LLb/M;-><init>()V

    .line 25
    .line 26
    .line 27
    throw v0
.end method

.method public seek(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LLb/b0;->b:J

    .line 2
    .line 3
    return-void
.end method

.method public setLength(J)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    move-wide/from16 v0, p1

    .line 2
    .line 3
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LLb/b0;->c()LLb/S;

    .line 4
    .line 5
    .line 6
    move-result-object v2
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    :try_start_1
    invoke-virtual {v2}, LLb/S;->i()LLb/m0;

    .line 8
    .line 9
    .line 10
    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    .line 11
    :try_start_2
    invoke-virtual {v3}, LLb/m0;->o()Z

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x1

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    new-instance v4, Lxb/e;

    .line 20
    .line 21
    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    invoke-virtual {v2}, LLb/S;->g()[B

    .line 26
    .line 27
    .line 28
    move-result-object v8

    .line 29
    invoke-direct {v4, v7, v8}, Lxb/e;-><init>(Ldb/i;[B)V

    .line 30
    .line 31
    .line 32
    new-instance v7, Lob/d;

    .line 33
    .line 34
    invoke-direct {v7, v0, v1}, Lob/d;-><init>(J)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v4, v7}, Lxb/e;->h1(Lob/g;)V

    .line 38
    .line 39
    .line 40
    new-array v0, v6, [LLb/B;

    .line 41
    .line 42
    sget-object v1, LLb/B;->c:LLb/B;

    .line 43
    .line 44
    aput-object v1, v0, v5

    .line 45
    .line 46
    invoke-virtual {v3, v4, v0}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    .line 47
    .line 48
    .line 49
    :goto_0
    move-object/from16 v1, p0

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    move-object/from16 v1, p0

    .line 54
    .line 55
    :goto_1
    move-object v4, v0

    .line 56
    goto :goto_4

    .line 57
    :cond_0
    const/16 v4, 0x10

    .line 58
    .line 59
    invoke-virtual {v3, v4}, LLb/m0;->r(I)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_1

    .line 64
    .line 65
    new-instance v4, Lub/j;

    .line 66
    .line 67
    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    invoke-virtual {v2}, LLb/S;->f()I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    new-instance v9, Lob/d;

    .line 76
    .line 77
    invoke-direct {v9, v0, v1}, Lob/d;-><init>(J)V

    .line 78
    .line 79
    .line 80
    invoke-direct {v4, v7, v8, v9}, Lub/j;-><init>(Ldb/i;ILob/g;)V

    .line 81
    .line 82
    .line 83
    new-instance v0, Lub/k;

    .line 84
    .line 85
    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-direct {v0, v1}, Lub/k;-><init>(Ldb/i;)V

    .line 90
    .line 91
    .line 92
    new-array v1, v6, [LLb/B;

    .line 93
    .line 94
    sget-object v6, LLb/B;->c:LLb/B;

    .line 95
    .line 96
    aput-object v6, v1, v5

    .line 97
    .line 98
    invoke-virtual {v3, v4, v0, v1}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 99
    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_1
    new-instance v4, Lqb/H;

    .line 103
    .line 104
    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    invoke-direct {v4, v7}, Lqb/H;-><init>(Ldb/i;)V

    .line 109
    .line 110
    .line 111
    new-instance v7, Lqb/E;

    .line 112
    .line 113
    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    .line 114
    .line 115
    .line 116
    move-result-object v9

    .line 117
    invoke-virtual {v2}, LLb/S;->f()I

    .line 118
    .line 119
    .line 120
    move-result v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 121
    const-wide v11, 0xffffffffL

    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    and-long/2addr v0, v11

    .line 127
    long-to-int v11, v0

    .line 128
    move-object/from16 v1, p0

    .line 129
    .line 130
    :try_start_3
    iget-object v13, v1, LLb/b0;->h:[B

    .line 131
    .line 132
    const/4 v14, 0x0

    .line 133
    const/4 v15, 0x0

    .line 134
    const/4 v12, 0x0

    .line 135
    move-object v8, v7

    .line 136
    invoke-direct/range {v8 .. v15}, Lqb/E;-><init>(Ldb/i;III[BII)V

    .line 137
    .line 138
    .line 139
    new-array v0, v6, [LLb/B;

    .line 140
    .line 141
    sget-object v6, LLb/B;->c:LLb/B;

    .line 142
    .line 143
    aput-object v6, v0, v5

    .line 144
    .line 145
    invoke-virtual {v3, v7, v4, v0}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 146
    .line 147
    .line 148
    :goto_2
    :try_start_4
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 149
    .line 150
    .line 151
    :try_start_5
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_5
    .catch Ldb/e; {:try_start_5 .. :try_end_5} :catch_0

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :catch_0
    move-exception v0

    .line 156
    goto :goto_8

    .line 157
    :catchall_1
    move-exception v0

    .line 158
    :goto_3
    move-object v3, v0

    .line 159
    goto :goto_6

    .line 160
    :catchall_2
    move-exception v0

    .line 161
    goto :goto_1

    .line 162
    :goto_4
    :try_start_6
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 163
    :catchall_3
    move-exception v0

    .line 164
    move-object v5, v0

    .line 165
    if-eqz v3, :cond_2

    .line 166
    .line 167
    :try_start_7
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 168
    .line 169
    .line 170
    goto :goto_5

    .line 171
    :catchall_4
    move-exception v0

    .line 172
    move-object v3, v0

    .line 173
    :try_start_8
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 174
    .line 175
    .line 176
    :cond_2
    :goto_5
    throw v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 177
    :catchall_5
    move-exception v0

    .line 178
    move-object/from16 v1, p0

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :goto_6
    :try_start_9
    throw v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 182
    :catchall_6
    move-exception v0

    .line 183
    move-object v4, v0

    .line 184
    if-eqz v2, :cond_3

    .line 185
    .line 186
    :try_start_a
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 187
    .line 188
    .line 189
    goto :goto_7

    .line 190
    :catchall_7
    move-exception v0

    .line 191
    move-object v2, v0

    .line 192
    :try_start_b
    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 193
    .line 194
    .line 195
    :cond_3
    :goto_7
    throw v4
    :try_end_b
    .catch Ldb/e; {:try_start_b .. :try_end_b} :catch_0

    .line 196
    :catch_1
    move-exception v0

    .line 197
    move-object/from16 v1, p0

    .line 198
    .line 199
    :goto_8
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    throw v0
.end method

.method public skipBytes(I)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    if-lez p1, :cond_0

    .line 2
    .line 3
    iget-wide v0, p0, LLb/b0;->b:J

    .line 4
    .line 5
    int-to-long v2, p1

    .line 6
    add-long/2addr v0, v2

    .line 7
    iput-wide v0, p0, LLb/b0;->b:J

    .line 8
    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public write(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 22
    iget-object v0, p0, LLb/b0;->h:[B

    int-to-byte p1, p1

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    const/4 p1, 0x1

    .line 23
    invoke-virtual {p0, v0, v1, p1}, LLb/b0;->write([BII)V

    return-void
.end method

.method public write([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 24
    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    if-gtz p3, :cond_0

    return-void

    .line 2
    :cond_0
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LLb/b0;->c()LLb/S;

    move-result-object v2
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 3
    :try_start_1
    invoke-virtual {v2}, LLb/S;->i()LLb/m0;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move/from16 v0, p2

    move/from16 v14, p3

    .line 4
    :cond_1
    :try_start_2
    iget v4, v1, LLb/b0;->f:I

    if-le v14, v4, :cond_2

    move v12, v4

    goto :goto_0

    :cond_2
    move v12, v14

    .line 5
    :goto_0
    invoke-virtual {v3}, LLb/m0;->o()Z

    move-result v4

    const/4 v15, 0x0

    const/4 v13, 0x1

    if-eqz v4, :cond_3

    .line 6
    new-instance v4, Lyb/e;

    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    move-result-object v5

    invoke-virtual {v2}, LLb/S;->g()[B

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lyb/e;-><init>(Ldb/i;[B)V

    .line 7
    iget-wide v5, v1, LLb/b0;->b:J

    invoke-virtual {v4, v5, v6}, Lyb/e;->g1(J)V

    sub-int v5, v14, v12

    sub-int/2addr v5, v0

    .line 8
    invoke-virtual {v4, v5}, Lyb/e;->h1(I)V

    move-object/from16 v11, p1

    .line 9
    invoke-virtual {v4, v11, v0, v12}, Lyb/e;->f1([BII)V

    .line 10
    new-array v5, v13, [LLb/B;

    sget-object v6, LLb/B;->c:LLb/B;

    aput-object v6, v5, v15

    invoke-virtual {v3, v4, v5}, LLb/m0;->d1(Llb/f;[LLb/B;)Llb/d;

    move-result-object v4

    check-cast v4, Lyb/f;

    .line 11
    invoke-virtual {v4}, Lyb/f;->b1()I

    move-result v4

    int-to-long v4, v4

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v4, v0

    goto :goto_2

    :cond_3
    move-object/from16 v11, p1

    .line 12
    new-instance v10, Lqb/F;

    invoke-virtual {v3}, LLb/m0;->b()Ldb/i;

    move-result-object v5

    invoke-virtual {v2}, LLb/S;->f()I

    move-result v6

    iget-wide v7, v1, LLb/b0;->b:J

    sub-int v4, v14, v12

    sub-int v9, v4, v0

    const/16 v16, 0x0

    move-object v4, v10

    move-object/from16 v17, v10

    move-object/from16 v10, p1

    move v11, v0

    const/4 v15, 0x1

    move-object/from16 v13, v16

    invoke-direct/range {v4 .. v13}, Lqb/F;-><init>(Ldb/i;IJI[BIILpb/c;)V

    .line 13
    iget-object v4, v1, LLb/b0;->i:Lqb/G;

    new-array v5, v15, [LLb/B;

    sget-object v6, LLb/B;->c:LLb/B;

    const/4 v7, 0x0

    aput-object v6, v5, v7

    move-object/from16 v6, v17

    invoke-virtual {v3, v6, v4, v5}, LLb/m0;->i(Llb/c;Llb/d;[LLb/B;)Llb/d;

    .line 14
    iget-object v4, v1, LLb/b0;->i:Lqb/G;

    invoke-virtual {v4}, Lqb/G;->d1()J

    move-result-wide v4

    .line 15
    :goto_1
    iget-wide v6, v1, LLb/b0;->b:J

    add-long/2addr v6, v4

    iput-wide v6, v1, LLb/b0;->b:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    int-to-long v6, v14

    sub-long/2addr v6, v4

    long-to-int v14, v6

    int-to-long v6, v0

    add-long/2addr v6, v4

    long-to-int v0, v6

    if-gtz v14, :cond_1

    .line 16
    :try_start_3
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_4
    .catch Ldb/e; {:try_start_4 .. :try_end_4} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object v3, v0

    goto :goto_4

    .line 17
    :goto_2
    :try_start_5
    throw v4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v0

    move-object v5, v0

    if-eqz v3, :cond_4

    .line 18
    :try_start_6
    invoke-virtual {v3}, LLb/m0;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v0

    move-object v3, v0

    :try_start_7
    invoke-virtual {v4, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_4
    :goto_3
    throw v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 19
    :goto_4
    :try_start_8
    throw v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :catchall_4
    move-exception v0

    move-object v4, v0

    if-eqz v2, :cond_5

    .line 20
    :try_start_9
    invoke-virtual {v2}, LLb/S;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_5

    :catchall_5
    move-exception v0

    move-object v2, v0

    :try_start_a
    invoke-virtual {v3, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_5
    :goto_5
    throw v4
    :try_end_a
    .catch Ldb/e; {:try_start_a .. :try_end_a} :catch_0

    .line 21
    :goto_6
    invoke-static {v0}, LLb/O;->f(Ldb/e;)LLb/O;

    move-result-object v0

    throw v0
.end method

.method public final writeBoolean(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    int-to-byte p1, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    aput-byte p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, p1}, LLb/b0;->write([BII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final writeByte(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    int-to-byte p1, p1

    .line 4
    const/4 v1, 0x0

    .line 5
    aput-byte p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1, p1}, LLb/b0;->write([BII)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final writeBytes(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length v0, p1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final writeChar(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    int-to-short p1, p1

    .line 2
    iget-object v0, p0, LLb/b0;->h:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, v0, v1}, LNb/c;->s(S[BI)I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LLb/b0;->h:[B

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeChars(Ljava/lang/String;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    mul-int/lit8 v1, v0, 0x2

    .line 6
    .line 7
    new-array v2, v1, [B

    .line 8
    .line 9
    new-array v3, v0, [C

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    invoke-virtual {p1, v4, v0, v3, v4}, Ljava/lang/String;->getChars(II[CI)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    const/4 v5, 0x0

    .line 17
    :goto_0
    if-ge p1, v0, :cond_0

    .line 18
    .line 19
    add-int/lit8 v6, v5, 0x1

    .line 20
    .line 21
    aget-char v7, v3, p1

    .line 22
    .line 23
    ushr-int/lit8 v8, v7, 0x8

    .line 24
    .line 25
    int-to-byte v8, v8

    .line 26
    aput-byte v8, v2, v5

    .line 27
    .line 28
    add-int/lit8 v5, v5, 0x2

    .line 29
    .line 30
    int-to-byte v7, v7

    .line 31
    aput-byte v7, v2, v6

    .line 32
    .line 33
    add-int/lit8 p1, p1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, v2, v4, v1}, LLb/b0;->write([BII)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final writeDouble(D)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1}, LNb/c;->n(D[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LLb/b0;->h:[B

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, p1, v1, p2}, LLb/b0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeFloat(F)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, LNb/c;->p(F[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LLb/b0;->h:[B

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final writeInt(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, LNb/c;->u(I[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LLb/b0;->h:[B

    .line 8
    .line 9
    const/4 v0, 0x4

    .line 10
    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final writeLong(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/b0;->h:[B

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1}, LNb/c;->w(J[BI)I

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, LLb/b0;->h:[B

    .line 8
    .line 9
    const/16 p2, 0x8

    .line 10
    .line 11
    invoke-virtual {p0, p1, v1, p2}, LLb/b0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeShort(I)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    int-to-short p1, p1

    .line 2
    iget-object v0, p0, LLb/b0;->h:[B

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-static {p1, v0, v1}, LNb/c;->s(S[BI)I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LLb/b0;->h:[B

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    invoke-virtual {p0, p1, v1, v0}, LLb/b0;->write([BII)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final writeUTF(Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LLb/O;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v2, v0, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    const/16 v5, 0x7f

    .line 15
    .line 16
    if-le v4, v5, :cond_1

    .line 17
    .line 18
    const/16 v5, 0x7ff

    .line 19
    .line 20
    if-le v4, v5, :cond_0

    .line 21
    .line 22
    const/4 v4, 0x3

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const/4 v4, 0x2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 v4, 0x1

    .line 27
    :goto_1
    add-int/2addr v3, v4

    .line 28
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    new-array v0, v3, [B

    .line 32
    .line 33
    invoke-virtual {p0, v3}, LLb/b0;->writeShort(I)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1, v0, v1, v3}, LNb/c;->y(Ljava/lang/String;[BII)I

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, v1, v3}, LLb/b0;->write([BII)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

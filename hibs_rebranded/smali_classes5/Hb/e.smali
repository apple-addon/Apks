.class public LHb/e;
.super LHb/b;
.source "SourceFile"


# instance fields
.field public I:[B

.field public J:[B

.field public K:Ljava/lang/String;

.field public L:Ljava/lang/String;

.field public M:Ljava/lang/String;

.field public N:[B

.field public O:[B

.field public P:[B

.field public Q:Z


# direct methods
.method public constructor <init>(I[B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 86
    invoke-direct {p0}, LHb/b;-><init>()V

    const/4 v0, 0x0

    .line 87
    iput-object v0, p0, LHb/e;->N:[B

    .line 88
    iput-object v0, p0, LHb/e;->O:[B

    .line 89
    iput-object v0, p0, LHb/e;->P:[B

    .line 90
    invoke-virtual {p0, p1}, LHb/b;->h(I)V

    .line 91
    invoke-virtual {p0, p2}, LHb/e;->I([B)V

    .line 92
    invoke-virtual {p0, p3}, LHb/e;->K([B)V

    .line 93
    invoke-virtual {p0, p4}, LHb/e;->G(Ljava/lang/String;)V

    .line 94
    invoke-virtual {p0, p5}, LHb/e;->L(Ljava/lang/String;)V

    .line 95
    invoke-virtual {p0, p6}, LHb/e;->M(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;)V
    .locals 1

    .line 78
    invoke-direct {p0}, LHb/b;-><init>()V

    const/4 v0, 0x0

    .line 79
    iput-object v0, p0, LHb/e;->N:[B

    .line 80
    iput-object v0, p0, LHb/e;->O:[B

    .line 81
    iput-object v0, p0, LHb/e;->P:[B

    .line 82
    invoke-static {p1}, LHb/e;->n(Ldb/d;)I

    move-result v0

    invoke-virtual {p0, v0}, LHb/b;->h(I)V

    .line 83
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->j0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LHb/e;->G(Ljava/lang/String;)V

    .line 84
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    move-result-object v0

    invoke-interface {v0}, Ldb/i;->l0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LHb/e;->L(Ljava/lang/String;)V

    .line 85
    invoke-interface {p1}, Ldb/d;->g()Ldb/r;

    move-result-object p1

    invoke-interface {p1}, Ldb/r;->a()Ldb/s;

    move-result-object p1

    invoke-interface {p1}, Ldb/b;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LHb/e;->M(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ldb/e;
        }
    .end annotation

    .line 1
    const/4 v9, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move/from16 v8, p8

    .line 2
    invoke-direct/range {v0 .. v9}, LHb/e;-><init>(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ldb/e;
        }
    .end annotation

    .line 3
    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    move/from16 v10, p9

    .line 4
    invoke-direct/range {v0 .. v10}, LHb/e;-><init>(Ldb/d;LHb/d;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/d;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;,
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 5
    const/4 v5, 0x0

    const/4 v10, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move/from16 v9, p8

    .line 6
    invoke-direct/range {v0 .. v10}, LHb/e;-><init>(Ldb/d;LHb/d;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(Ldb/d;LHb/d;Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ldb/e;
        }
    .end annotation

    .line 7
    move-object/from16 v0, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v1, p5

    move-object/from16 v9, p6

    move-object/from16 v10, p7

    .line 8
    invoke-direct/range {p0 .. p0}, LHb/b;-><init>()V

    const/4 v2, 0x0

    .line 9
    iput-object v2, v0, LHb/e;->N:[B

    .line 10
    iput-object v2, v0, LHb/e;->O:[B

    .line 11
    iput-object v2, v0, LHb/e;->P:[B

    .line 12
    invoke-static/range {p1 .. p2}, LHb/e;->o(Ldb/d;LHb/d;)I

    move-result v3

    or-int v3, p9, v3

    invoke-virtual {v0, v3}, LHb/b;->h(I)V

    move-object/from16 v3, p8

    .line 13
    invoke-virtual {v0, v3}, LHb/e;->M(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v0, v9}, LHb/e;->G(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v0, v10}, LHb/e;->L(Ljava/lang/String;)V

    if-nez v1, :cond_0

    if-eqz p4, :cond_1

    :cond_0
    if-nez p10, :cond_2

    if-eqz v1, :cond_2

    .line 16
    invoke-virtual/range {p5 .. p5}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2

    .line 17
    :cond_1
    invoke-virtual {v0, v2}, LHb/e;->I([B)V

    .line 18
    invoke-virtual {v0, v2}, LHb/e;->K([B)V

    return-void

    :cond_2
    if-nez p4, :cond_3

    .line 19
    invoke-static/range {p5 .. p5}, LLb/A;->f(Ljava/lang/String;)[B

    move-result-object v3

    move-object v11, v3

    goto :goto_0

    :cond_3
    move-object/from16 v11, p4

    .line 20
    :goto_0
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v3

    invoke-interface {v3}, Ldb/i;->t0()I

    move-result v3

    const/16 v4, 0x18

    const/16 v15, 0x8

    if-eqz v3, :cond_b

    const/4 v6, 0x1

    if-eq v3, v6, :cond_b

    const/4 v5, 0x2

    if-eq v3, v5, :cond_a

    const/4 v5, 0x3

    if-eq v3, v5, :cond_4

    const/4 v5, 0x4

    if-eq v3, v5, :cond_4

    const/4 v5, 0x5

    if-eq v3, v5, :cond_4

    .line 21
    invoke-static {v7, v8, v1}, LHb/e;->s(Ldb/d;LHb/d;Ljava/lang/String;)[B

    move-result-object v1

    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    .line 22
    invoke-static {v7, v8, v11}, LHb/e;->A(Ldb/d;LHb/d;[B)[B

    move-result-object v1

    invoke-virtual {v0, v1}, LHb/e;->K([B)V

    goto/16 :goto_3

    .line 23
    :cond_4
    invoke-virtual/range {p2 .. p2}, LHb/d;->u()[B

    move-result-object v1

    if-eqz v1, :cond_5

    .line 24
    invoke-static {v1}, LIb/d;->b([B)Ljava/util/List;

    move-result-object v1

    move-object v5, v1

    goto :goto_1

    :cond_5
    move-object v5, v2

    :goto_1
    const/4 v3, 0x7

    .line 25
    invoke-static {v5, v3}, LIb/d;->a(Ljava/util/List;I)Z

    move-result v16

    if-nez v16, :cond_6

    .line 26
    new-array v4, v15, [B

    .line 27
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v1

    invoke-interface {v1}, Ldb/i;->s0()Ljava/security/SecureRandom;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/security/SecureRandom;->nextBytes([B)V

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const/4 v12, 0x7

    move-object/from16 v3, p6

    move-object/from16 v17, v4

    move-object/from16 v4, p7

    move-object v13, v5

    move-object v5, v11

    const/4 v14, 0x1

    move-object/from16 v6, v17

    .line 28
    invoke-static/range {v1 .. v6}, LHb/e;->u(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;[B[B)[B

    move-result-object v1

    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    goto :goto_2

    :cond_6
    move-object v13, v5

    const/4 v12, 0x7

    const/4 v14, 0x1

    .line 29
    new-array v1, v4, [B

    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    :goto_2
    if-eqz v13, :cond_7

    const/high16 v1, 0x800000

    .line 30
    invoke-virtual {v0, v1, v14}, LHb/b;->g(IZ)V

    .line 31
    :cond_7
    invoke-static {v9, v10, v11}, LLb/A;->n(Ljava/lang/String;Ljava/lang/String;[B)[B

    move-result-object v1

    .line 32
    new-array v2, v15, [B

    .line 33
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v3

    invoke-interface {v3}, Ldb/i;->s0()Ljava/security/SecureRandom;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 34
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    const-wide v5, 0xa9730b66800L

    add-long/2addr v3, v5

    const-wide/16 v5, 0x2710

    mul-long v3, v3, v5

    if-eqz v16, :cond_8

    .line 35
    invoke-static {v13, v12}, LIb/d;->d(Ljava/util/List;I)LIb/c;

    move-result-object v3

    check-cast v3, LIb/g;

    invoke-virtual {v3}, LIb/g;->d()J

    move-result-wide v3

    :cond_8
    move-object/from16 p4, p0

    move-object/from16 p5, p1

    move-object/from16 p6, p3

    move-object/from16 p7, v13

    move/from16 p8, v16

    move-wide/from16 p9, v3

    .line 36
    invoke-virtual/range {p4 .. p10}, LHb/e;->E(Ldb/d;Ljava/lang/String;Ljava/util/List;ZJ)[B

    move-result-object v5

    move-object/from16 p3, p1

    move-object/from16 p4, p2

    move-object/from16 p5, v1

    move-object/from16 p6, v2

    move-object/from16 p7, v5

    move-wide/from16 p8, v3

    invoke-static/range {p3 .. p9}, LHb/e;->x(Ldb/d;LHb/d;[B[B[BJ)[B

    move-result-object v2

    .line 37
    invoke-virtual {v0, v2}, LHb/e;->K([B)V

    .line 38
    invoke-static {v1}, LNb/b;->d([B)Ljava/security/MessageDigest;

    move-result-object v1

    .line 39
    iget-object v2, v0, LHb/e;->J:[B

    const/4 v3, 0x0

    const/16 v4, 0x10

    invoke-virtual {v1, v2, v3, v4}, Ljava/security/MessageDigest;->update([BII)V

    .line 40
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    const/high16 v2, 0x40000000    # 2.0f

    .line 41
    invoke-virtual {v0, v2}, LHb/b;->a(I)Z

    move-result v2

    if-eqz v2, :cond_9

    .line 42
    new-array v2, v4, [B

    iput-object v2, v0, LHb/e;->N:[B

    .line 43
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v2

    invoke-interface {v2}, Ldb/i;->s0()Ljava/security/SecureRandom;

    move-result-object v2

    iget-object v3, v0, LHb/e;->N:[B

    invoke-virtual {v2, v3}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 44
    new-array v2, v4, [B

    .line 45
    invoke-static {v1}, LNb/b;->b([B)Ljavax/crypto/Cipher;

    move-result-object v1

    .line 46
    iget-object v3, v0, LHb/e;->N:[B

    const/16 v4, 0x10

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 p1, v1

    move-object/from16 p2, v3

    move/from16 p3, v6

    move/from16 p4, v4

    move-object/from16 p5, v2

    move/from16 p6, v5

    invoke-virtual/range {p1 .. p6}, Ljavax/crypto/Cipher;->update([BII[BI)I

    .line 47
    invoke-virtual {v0, v2}, LHb/e;->H([B)V

    goto/16 :goto_3

    .line 48
    :cond_9
    iput-object v1, v0, LHb/e;->N:[B

    goto/16 :goto_3

    .line 49
    :cond_a
    invoke-static {v7, v8, v11}, LHb/e;->A(Ldb/d;LHb/d;[B)[B

    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    .line 51
    invoke-virtual {v0, v1}, LHb/e;->K([B)V

    goto/16 :goto_3

    :cond_b
    const/high16 v2, 0x80000

    .line 52
    invoke-virtual {v0, v2}, LHb/b;->a(I)Z

    move-result v2

    if-nez v2, :cond_c

    .line 53
    invoke-static {v7, v8, v1}, LHb/e;->s(Ldb/d;LHb/d;Ljava/lang/String;)[B

    move-result-object v1

    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    .line 54
    invoke-static {v7, v8, v11}, LHb/e;->A(Ldb/d;LHb/d;[B)[B

    move-result-object v1

    invoke-virtual {v0, v1}, LHb/e;->K([B)V

    goto/16 :goto_3

    .line 55
    :cond_c
    new-array v1, v4, [B

    .line 56
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v2

    invoke-interface {v2}, Ldb/i;->s0()Ljava/security/SecureRandom;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/security/SecureRandom;->nextBytes([B)V

    const/4 v2, 0x0

    .line 57
    invoke-static {v1, v15, v4, v2}, Ljava/util/Arrays;->fill([BIIB)V

    .line 58
    invoke-virtual/range {p2 .. p2}, LHb/d;->o()[B

    move-result-object v3

    invoke-static {v11, v3, v1}, LLb/A;->g([B[B[B)[B

    move-result-object v3

    .line 59
    invoke-virtual {v0, v1}, LHb/e;->I([B)V

    .line 60
    invoke-virtual {v0, v3}, LHb/e;->K([B)V

    const/16 v3, 0x10

    .line 61
    new-array v4, v3, [B

    .line 62
    invoke-virtual/range {p2 .. p2}, LHb/d;->o()[B

    move-result-object v3

    invoke-static {v3, v2, v4, v2, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    invoke-static {v1, v2, v4, v15, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 64
    invoke-static {}, LNb/b;->e()Ljava/security/MessageDigest;

    move-result-object v1

    .line 65
    invoke-virtual {v1, v11}, Ljava/security/MessageDigest;->update([B)V

    .line 66
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    .line 67
    invoke-static {v1}, LNb/b;->d([B)Ljava/security/MessageDigest;

    move-result-object v1

    .line 68
    invoke-virtual {v1, v4}, Ljava/security/MessageDigest;->update([B)V

    .line 69
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    const/high16 v2, 0x40000000    # 2.0f

    .line 70
    invoke-virtual {v0, v2}, LHb/b;->a(I)Z

    move-result v2

    if-eqz v2, :cond_d

    const/16 v2, 0x10

    .line 71
    new-array v3, v2, [B

    iput-object v3, v0, LHb/e;->N:[B

    .line 72
    invoke-interface/range {p1 .. p1}, Ldb/d;->b()Ldb/i;

    move-result-object v3

    invoke-interface {v3}, Ldb/i;->s0()Ljava/security/SecureRandom;

    move-result-object v3

    iget-object v4, v0, LHb/e;->N:[B

    invoke-virtual {v3, v4}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 73
    new-array v2, v2, [B

    .line 74
    invoke-static {v1}, LNb/b;->b([B)Ljavax/crypto/Cipher;

    move-result-object v1

    .line 75
    iget-object v3, v0, LHb/e;->N:[B

    const/16 v4, 0x10

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 p1, v1

    move-object/from16 p2, v3

    move/from16 p3, v6

    move/from16 p4, v4

    move-object/from16 p5, v2

    move/from16 p6, v5

    invoke-virtual/range {p1 .. p6}, Ljavax/crypto/Cipher;->update([BII[BI)I

    .line 76
    invoke-virtual {v0, v2}, LHb/e;->H([B)V

    goto :goto_3

    .line 77
    :cond_d
    iput-object v1, v0, LHb/e;->N:[B

    :goto_3
    return-void
.end method

.method public constructor <init>([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 96
    invoke-direct {p0}, LHb/b;-><init>()V

    const/4 v0, 0x0

    .line 97
    iput-object v0, p0, LHb/e;->N:[B

    .line 98
    iput-object v0, p0, LHb/e;->O:[B

    .line 99
    iput-object v0, p0, LHb/e;->P:[B

    .line 100
    invoke-direct {p0, p1}, LHb/e;->F([B)V

    return-void
.end method

.method public static A(Ldb/d;LHb/d;[B)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, LHb/d;->o()[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p2, p0}, LLb/A;->i([B[B)[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method private F([B)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    :goto_0
    const/16 v4, 0x8

    .line 7
    .line 8
    if-ge v3, v4, :cond_1

    .line 9
    .line 10
    aget-byte v4, v1, v3

    .line 11
    .line 12
    sget-object v5, LHb/b;->B:[B

    .line 13
    .line 14
    aget-byte v5, v5, v3

    .line 15
    .line 16
    if-ne v4, v5, :cond_0

    .line 17
    .line 18
    add-int/lit8 v3, v3, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    new-instance v1, Ljava/io/IOException;

    .line 22
    .line 23
    const-string v2, "Not an NTLMSSP message."

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v1

    .line 29
    :cond_1
    invoke-static {v1, v4}, LHb/b;->e([BI)I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v5, 0x3

    .line 34
    if-ne v3, v5, :cond_7

    .line 35
    .line 36
    const/16 v3, 0xc

    .line 37
    .line 38
    invoke-static {v1, v3}, LHb/b;->d([BI)[B

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v0, v3}, LHb/e;->I([B)V

    .line 43
    .line 44
    .line 45
    const/16 v3, 0x10

    .line 46
    .line 47
    invoke-static {v1, v3}, LHb/b;->e([BI)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    const/16 v6, 0x14

    .line 52
    .line 53
    invoke-static {v1, v6}, LHb/b;->d([BI)[B

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-virtual {v0, v6}, LHb/e;->K([B)V

    .line 58
    .line 59
    .line 60
    const/16 v6, 0x18

    .line 61
    .line 62
    invoke-static {v1, v6}, LHb/b;->e([BI)I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    const/16 v7, 0x1c

    .line 67
    .line 68
    invoke-static {v1, v7}, LHb/b;->d([BI)[B

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    const/16 v8, 0x20

    .line 73
    .line 74
    invoke-static {v1, v8}, LHb/b;->e([BI)I

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    const/16 v9, 0x24

    .line 79
    .line 80
    invoke-static {v1, v9}, LHb/b;->d([BI)[B

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    const/16 v10, 0x28

    .line 85
    .line 86
    invoke-static {v1, v10}, LHb/b;->e([BI)I

    .line 87
    .line 88
    .line 89
    move-result v10

    .line 90
    const/16 v11, 0x2c

    .line 91
    .line 92
    invoke-static {v1, v11}, LHb/b;->d([BI)[B

    .line 93
    .line 94
    .line 95
    move-result-object v11

    .line 96
    const/16 v12, 0x30

    .line 97
    .line 98
    invoke-static {v1, v12}, LHb/b;->e([BI)I

    .line 99
    .line 100
    .line 101
    move-result v12

    .line 102
    const/16 v13, 0x40

    .line 103
    .line 104
    const/4 v14, 0x1

    .line 105
    const/16 v15, 0x34

    .line 106
    .line 107
    if-lt v5, v13, :cond_4

    .line 108
    .line 109
    if-lt v6, v13, :cond_4

    .line 110
    .line 111
    if-lt v8, v13, :cond_4

    .line 112
    .line 113
    if-lt v10, v13, :cond_4

    .line 114
    .line 115
    if-ge v12, v13, :cond_2

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    invoke-static {v1, v15}, LHb/b;->d([BI)[B

    .line 119
    .line 120
    .line 121
    move-result-object v15

    .line 122
    invoke-virtual {v0, v15}, LHb/e;->H([B)V

    .line 123
    .line 124
    .line 125
    const/16 v15, 0x3c

    .line 126
    .line 127
    invoke-static {v1, v15}, LHb/b;->e([BI)I

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    invoke-virtual {v0, v15}, LHb/b;->h(I)V

    .line 132
    .line 133
    .line 134
    and-int/2addr v14, v15

    .line 135
    if-eqz v14, :cond_3

    .line 136
    .line 137
    const-string v14, "UTF-16LE"

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_3
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v14

    .line 144
    :goto_1
    const/4 v15, 0x0

    .line 145
    goto :goto_3

    .line 146
    :cond_4
    :goto_2
    const/16 v13, 0x202

    .line 147
    .line 148
    invoke-virtual {v0, v13}, LHb/b;->h(I)V

    .line 149
    .line 150
    .line 151
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v13

    .line 155
    move-object v14, v13

    .line 156
    const/16 v13, 0x34

    .line 157
    .line 158
    const/4 v15, 0x1

    .line 159
    :goto_3
    new-instance v2, Ljava/lang/String;

    .line 160
    .line 161
    invoke-direct {v2, v7, v14}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v0, v2}, LHb/e;->G(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    new-instance v2, Ljava/lang/String;

    .line 168
    .line 169
    invoke-direct {v2, v9, v14}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v0, v2}, LHb/e;->L(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    new-instance v2, Ljava/lang/String;

    .line 176
    .line 177
    invoke-direct {v2, v11, v14}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0, v2}, LHb/e;->M(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    add-int/lit8 v2, v13, 0x18

    .line 184
    .line 185
    if-nez v15, :cond_6

    .line 186
    .line 187
    if-lt v5, v2, :cond_6

    .line 188
    .line 189
    if-lt v6, v2, :cond_6

    .line 190
    .line 191
    if-lt v8, v2, :cond_6

    .line 192
    .line 193
    if-lt v10, v2, :cond_6

    .line 194
    .line 195
    if-ge v12, v2, :cond_5

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_5
    add-int/2addr v13, v4

    .line 199
    new-array v2, v3, [B

    .line 200
    .line 201
    const/4 v4, 0x0

    .line 202
    invoke-static {v1, v13, v2, v4, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0, v2}, LHb/e;->J([B)V

    .line 206
    .line 207
    .line 208
    :cond_6
    :goto_4
    return-void

    .line 209
    :cond_7
    new-instance v1, Ljava/io/IOException;

    .line 210
    .line 211
    const-string v2, "Not a Type 3 message."

    .line 212
    .line 213
    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw v1
.end method

.method public static n(Ldb/d;)I
    .locals 1

    .line 1
    invoke-interface {p0}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ldb/i;->m0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p0, 0x2

    .line 14
    :goto_0
    const v0, 0x2000200

    .line 15
    .line 16
    .line 17
    or-int/2addr p0, v0

    .line 18
    return p0
.end method

.method public static o(Ldb/d;LHb/d;)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, LHb/e;->n(Ldb/d;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x1

    .line 9
    invoke-virtual {p1, p0}, LHb/b;->a(I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 p0, 0x2

    .line 17
    :goto_0
    const p1, 0x2000200

    .line 18
    .line 19
    .line 20
    or-int/2addr p0, p1

    .line 21
    return p0
.end method

.method public static s(Ldb/d;LHb/d;Ljava/lang/String;)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p1}, LHb/d;->o()[B

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-static {p0, p2, p1}, LLb/A;->k(Ldb/d;Ljava/lang/String;[B)[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 16
    return-object p0
.end method

.method public static t(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-static {p4}, LLb/A;->f(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v4

    .line 9
    move-object v0, p0

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, p3

    .line 13
    move-object v5, p5

    .line 14
    invoke-static/range {v0 .. v5}, LHb/e;->u(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;[B[B)[B

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static u(Ldb/d;LHb/d;Ljava/lang/String;Ljava/lang/String;[B[B)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-eqz p3, :cond_1

    .line 6
    .line 7
    if-eqz p4, :cond_1

    .line 8
    .line 9
    if-nez p5, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1}, LHb/d;->o()[B

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p2, p3, p4, p0, p5}, LLb/A;->d(Ljava/lang/String;Ljava/lang/String;[B[B[B)[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static x(Ldb/d;LHb/d;[B[B[BJ)[B
    .locals 6

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, LHb/d;->o()[B

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    move-object v0, p2

    .line 13
    move-object v2, p3

    .line 14
    move-wide v3, p5

    .line 15
    move-object v5, p4

    .line 16
    invoke-static/range {v0 .. v5}, LLb/A;->j([B[B[BJ[B)[B

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public static z(Ldb/d;LHb/d;Ljava/lang/String;)[B
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return-object p0

    .line 5
    :cond_0
    invoke-static {p2}, LLb/A;->f(Ljava/lang/String;)[B

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p0, p1, p2}, LHb/e;->A(Ldb/d;LHb/d;[B)[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method


# virtual methods
.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->L:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->M:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public D()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LHb/e;->Q:Z

    .line 2
    .line 3
    return v0
.end method

.method public final E(Ldb/d;Ljava/lang/String;Ljava/util/List;ZJ)[B
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LIb/c;",
            ">;ZJ)[B"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ldb/i;->e0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-nez p3, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1

    .line 15
    :cond_0
    if-nez p3, :cond_1

    .line 16
    .line 17
    new-instance p3, Ljava/util/LinkedList;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/util/LinkedList;-><init>()V

    .line 20
    .line 21
    .line 22
    :cond_1
    const/16 v0, 0x10

    .line 23
    .line 24
    invoke-virtual {p0, v0}, LHb/b;->a(I)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_4

    .line 29
    .line 30
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-interface {v1}, Ldb/i;->e0()Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    if-eqz p4, :cond_4

    .line 41
    .line 42
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 43
    .line 44
    .line 45
    move-result-object p4

    .line 46
    invoke-interface {p4}, Ldb/i;->f0()Z

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    if-nez p4, :cond_4

    .line 51
    .line 52
    :cond_2
    const/4 p4, 0x1

    .line 53
    iput-boolean p4, p0, LHb/e;->Q:Z

    .line 54
    .line 55
    new-array p4, v0, [B

    .line 56
    .line 57
    iput-object p4, p0, LHb/e;->P:[B

    .line 58
    .line 59
    const/4 p4, 0x6

    .line 60
    invoke-static {p3, p4}, LIb/d;->d(Ljava/util/List;I)LIb/c;

    .line 61
    .line 62
    .line 63
    move-result-object p4

    .line 64
    check-cast p4, LIb/b;

    .line 65
    .line 66
    if-eqz p4, :cond_3

    .line 67
    .line 68
    invoke-virtual {p4}, LIb/b;->d()I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    const/4 p4, 0x0

    .line 74
    :goto_0
    or-int/lit8 p4, p4, 0x2

    .line 75
    .line 76
    new-instance v1, LIb/b;

    .line 77
    .line 78
    invoke-direct {v1, p4}, LIb/b;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-static {p3, v1}, LIb/d;->g(Ljava/util/List;LIb/c;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    new-instance p4, LIb/g;

    .line 85
    .line 86
    invoke-direct {p4, p5, p6}, LIb/g;-><init>(J)V

    .line 87
    .line 88
    .line 89
    invoke-static {p3, p4}, LIb/d;->g(Ljava/util/List;LIb/c;)V

    .line 90
    .line 91
    .line 92
    if-eqz p2, :cond_5

    .line 93
    .line 94
    new-instance p4, LIb/f;

    .line 95
    .line 96
    invoke-direct {p4, p2}, LIb/f;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p3, p4}, LIb/d;->g(Ljava/util/List;LIb/c;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    new-instance p2, LIb/c;

    .line 103
    .line 104
    const/16 p4, 0xa

    .line 105
    .line 106
    new-array p5, v0, [B

    .line 107
    .line 108
    invoke-direct {p2, p4, p5}, LIb/c;-><init>(I[B)V

    .line 109
    .line 110
    .line 111
    invoke-static {p3, p2}, LIb/d;->g(Ljava/util/List;LIb/c;)V

    .line 112
    .line 113
    .line 114
    new-instance p2, LIb/e;

    .line 115
    .line 116
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-direct {p2, p1}, LIb/e;-><init>(Ldb/i;)V

    .line 121
    .line 122
    .line 123
    invoke-static {p3, p2}, LIb/d;->g(Ljava/util/List;LIb/c;)V

    .line 124
    .line 125
    .line 126
    invoke-static {p3}, LIb/d;->c(Ljava/util/List;)[B

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    return-object p1
.end method

.method public G(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public H([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->O:[B

    .line 2
    .line 3
    return-void
.end method

.method public I([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->I:[B

    .line 2
    .line 3
    return-void
.end method

.method public J([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->P:[B

    .line 2
    .line 3
    return-void
.end method

.method public K([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->J:[B

    .line 2
    .line 3
    return-void
.end method

.method public L(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->L:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public M(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LHb/e;->M:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public N([B[B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;,
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LHb/e;->N:[B

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {v0}, LNb/b;->d([B)Ljava/security/MessageDigest;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LHb/e;->i()[B

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p0, p1}, LHb/e;->J([B)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public i()[B
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, LHb/b;->a(I)Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, LHb/b;->c()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    :goto_0
    invoke-virtual/range {p0 .. p0}, LHb/e;->p()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string v5, "UTF-16LE"

    .line 22
    .line 23
    const/16 v6, 0x40

    .line 24
    .line 25
    if-eqz v4, :cond_2

    .line 26
    .line 27
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-eqz v7, :cond_2

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v4, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    :goto_1
    array-length v7, v4

    .line 45
    add-int/2addr v7, v6

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move-object v4, v2

    .line 48
    const/16 v7, 0x40

    .line 49
    .line 50
    :goto_2
    invoke-virtual/range {p0 .. p0}, LHb/e;->B()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    if-eqz v8, :cond_4

    .line 55
    .line 56
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    if-eqz v9, :cond_4

    .line 61
    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    invoke-virtual {v8, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 65
    .line 66
    .line 67
    move-result-object v8

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    invoke-virtual {v8}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {v8, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    :goto_3
    array-length v9, v8

    .line 78
    add-int/2addr v7, v9

    .line 79
    goto :goto_4

    .line 80
    :cond_4
    move-object v8, v2

    .line 81
    :goto_4
    invoke-virtual/range {p0 .. p0}, LHb/e;->C()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    if-eqz v9, :cond_6

    .line 86
    .line 87
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 88
    .line 89
    .line 90
    move-result v10

    .line 91
    if-eqz v10, :cond_6

    .line 92
    .line 93
    if-eqz v1, :cond_5

    .line 94
    .line 95
    invoke-virtual {v9, v5}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    :goto_5
    move-object v2, v1

    .line 100
    goto :goto_6

    .line 101
    :cond_5
    invoke-virtual {v9}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v1, v3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    goto :goto_5

    .line 110
    :goto_6
    array-length v1, v2

    .line 111
    add-int/2addr v7, v1

    .line 112
    :cond_6
    invoke-virtual/range {p0 .. p0}, LHb/e;->w()[B

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    const/high16 v3, 0x2000000

    .line 117
    .line 118
    if-eqz v1, :cond_7

    .line 119
    .line 120
    add-int/lit8 v7, v7, 0x18

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_7
    invoke-virtual {v0, v3}, LHb/b;->a(I)Z

    .line 124
    .line 125
    .line 126
    move-result v5

    .line 127
    if-eqz v5, :cond_8

    .line 128
    .line 129
    add-int/lit8 v7, v7, 0x8

    .line 130
    .line 131
    :cond_8
    :goto_7
    invoke-virtual/range {p0 .. p0}, LHb/e;->r()[B

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    const/4 v9, 0x0

    .line 136
    if-eqz v5, :cond_9

    .line 137
    .line 138
    array-length v10, v5

    .line 139
    goto :goto_8

    .line 140
    :cond_9
    const/4 v10, 0x0

    .line 141
    :goto_8
    add-int/2addr v7, v10

    .line 142
    invoke-virtual/range {p0 .. p0}, LHb/e;->y()[B

    .line 143
    .line 144
    .line 145
    move-result-object v10

    .line 146
    if-eqz v10, :cond_a

    .line 147
    .line 148
    array-length v11, v10

    .line 149
    goto :goto_9

    .line 150
    :cond_a
    const/4 v11, 0x0

    .line 151
    :goto_9
    add-int/2addr v7, v11

    .line 152
    invoke-virtual/range {p0 .. p0}, LHb/e;->q()[B

    .line 153
    .line 154
    .line 155
    move-result-object v11

    .line 156
    if-eqz v11, :cond_b

    .line 157
    .line 158
    array-length v12, v11

    .line 159
    goto :goto_a

    .line 160
    :cond_b
    const/4 v12, 0x0

    .line 161
    :goto_a
    add-int/2addr v7, v12

    .line 162
    new-array v7, v7, [B

    .line 163
    .line 164
    sget-object v12, LHb/b;->B:[B

    .line 165
    .line 166
    const/16 v13, 0x8

    .line 167
    .line 168
    invoke-static {v12, v9, v7, v9, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 169
    .line 170
    .line 171
    const/4 v12, 0x3

    .line 172
    invoke-static {v7, v13, v12}, LHb/b;->l([BII)V

    .line 173
    .line 174
    .line 175
    const/16 v12, 0xc

    .line 176
    .line 177
    invoke-static {v7, v12, v5}, LHb/b;->j([BI[B)I

    .line 178
    .line 179
    .line 180
    move-result v12

    .line 181
    const/16 v13, 0x14

    .line 182
    .line 183
    invoke-static {v7, v13, v10}, LHb/b;->j([BI[B)I

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    const/16 v14, 0x1c

    .line 188
    .line 189
    invoke-static {v7, v14, v4}, LHb/b;->j([BI[B)I

    .line 190
    .line 191
    .line 192
    move-result v14

    .line 193
    const/16 v15, 0x24

    .line 194
    .line 195
    invoke-static {v7, v15, v8}, LHb/b;->j([BI[B)I

    .line 196
    .line 197
    .line 198
    move-result v15

    .line 199
    const/16 v6, 0x2c

    .line 200
    .line 201
    invoke-static {v7, v6, v2}, LHb/b;->j([BI[B)I

    .line 202
    .line 203
    .line 204
    move-result v6

    .line 205
    const/16 v9, 0x34

    .line 206
    .line 207
    invoke-static {v7, v9, v11}, LHb/b;->j([BI[B)I

    .line 208
    .line 209
    .line 210
    move-result v9

    .line 211
    const/16 v3, 0x3c

    .line 212
    .line 213
    move/from16 v17, v9

    .line 214
    .line 215
    invoke-virtual/range {p0 .. p0}, LHb/b;->b()I

    .line 216
    .line 217
    .line 218
    move-result v9

    .line 219
    invoke-static {v7, v3, v9}, LHb/b;->l([BII)V

    .line 220
    .line 221
    .line 222
    const/high16 v3, 0x2000000

    .line 223
    .line 224
    invoke-virtual {v0, v3}, LHb/b;->a(I)Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    if-eqz v3, :cond_c

    .line 229
    .line 230
    sget-object v3, LHb/b;->C:[B

    .line 231
    .line 232
    array-length v9, v3

    .line 233
    move-object/from16 v16, v11

    .line 234
    .line 235
    const/16 v0, 0x40

    .line 236
    .line 237
    const/4 v11, 0x0

    .line 238
    invoke-static {v3, v11, v7, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 239
    .line 240
    .line 241
    array-length v3, v3

    .line 242
    :goto_b
    add-int/2addr v0, v3

    .line 243
    goto :goto_c

    .line 244
    :cond_c
    move-object/from16 v16, v11

    .line 245
    .line 246
    const/16 v0, 0x40

    .line 247
    .line 248
    if-eqz v1, :cond_d

    .line 249
    .line 250
    sget-object v3, LHb/b;->C:[B

    .line 251
    .line 252
    array-length v3, v3

    .line 253
    goto :goto_b

    .line 254
    :cond_d
    :goto_c
    if-eqz v1, :cond_e

    .line 255
    .line 256
    const/16 v3, 0x10

    .line 257
    .line 258
    const/4 v9, 0x0

    .line 259
    invoke-static {v1, v9, v7, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 260
    .line 261
    .line 262
    add-int/lit8 v0, v0, 0x10

    .line 263
    .line 264
    :cond_e
    invoke-static {v7, v0, v12, v5}, LHb/b;->k([BII[B)I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    add-int/2addr v0, v1

    .line 269
    invoke-static {v7, v0, v13, v10}, LHb/b;->k([BII[B)I

    .line 270
    .line 271
    .line 272
    move-result v1

    .line 273
    add-int/2addr v0, v1

    .line 274
    invoke-static {v7, v0, v14, v4}, LHb/b;->k([BII[B)I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    add-int/2addr v0, v1

    .line 279
    invoke-static {v7, v0, v15, v8}, LHb/b;->k([BII[B)I

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    add-int/2addr v0, v1

    .line 284
    invoke-static {v7, v0, v6, v2}, LHb/b;->k([BII[B)I

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    add-int/2addr v0, v1

    .line 289
    move-object/from16 v1, v16

    .line 290
    .line 291
    move/from16 v2, v17

    .line 292
    .line 293
    invoke-static {v7, v0, v2, v1}, LHb/b;->k([BII[B)I

    .line 294
    .line 295
    .line 296
    return-object v7
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->K:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->O:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public r()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->I:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-virtual {p0}, LHb/e;->B()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LHb/e;->p()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LHb/e;->C()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, LHb/e;->r()[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p0}, LHb/e;->y()[B

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0}, LHb/e;->q()[B

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    new-instance v6, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    const-string v7, "Type3Message[domain="

    .line 31
    .line 32
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string v1, ",user="

    .line 39
    .line 40
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v0, ",workstation="

    .line 47
    .line 48
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string v0, ",lmResponse="

    .line 55
    .line 56
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v0, " bytes>"

    .line 60
    .line 61
    const-string v1, "<"

    .line 62
    .line 63
    const-string v2, "null"

    .line 64
    .line 65
    if-nez v3, :cond_0

    .line 66
    .line 67
    move-object v3, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    new-instance v7, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    array-length v3, v3

    .line 78
    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    :goto_0
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v3, ",ntResponse="

    .line 92
    .line 93
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    if-nez v4, :cond_1

    .line 97
    .line 98
    move-object v3, v2

    .line 99
    goto :goto_1

    .line 100
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    array-length v4, v4

    .line 109
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    :goto_1
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    const-string v3, ",sessionKey="

    .line 123
    .line 124
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    if-nez v5, :cond_2

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_2
    new-instance v2, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    array-length v1, v5

    .line 139
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    :goto_2
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v0, ",flags=0x"

    .line 153
    .line 154
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, LHb/b;->b()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    const/16 v1, 0x8

    .line 162
    .line 163
    invoke-static {v0, v1}, LNb/e;->c(II)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v0, "]"

    .line 171
    .line 172
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    return-object v0
.end method

.method public v()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->N:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public w()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->P:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public y()[B
    .locals 1

    .line 1
    iget-object v0, p0, LHb/e;->J:[B

    .line 2
    .line 3
    return-object v0
.end method

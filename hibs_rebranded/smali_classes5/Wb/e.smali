.class public LWb/e;
.super LWb/b;
.source "SourceFile"


# static fields
.field public static final J:J = 0xa9730b66800L

.field public static final K:I

.field public static final L:Ljava/lang/String;

.field public static final M:Ljava/lang/String;

.field public static final N:Ljava/lang/String;

.field public static final O:Ljava/lang/String;

.field public static final P:I

.field public static final Q:Ljava/security/SecureRandom;


# instance fields
.field public C:[B

.field public D:[B

.field public E:Ljava/lang/String;

.field public F:Ljava/lang/String;

.field public G:Ljava/lang/String;

.field public H:[B

.field public I:[B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LWb/e;->Q:Ljava/security/SecureRandom;

    .line 7
    .line 8
    const-string v0, "jcifs.smb.client.useUnicode"

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v0, v1}, LPb/a;->b(Ljava/lang/String;Z)Z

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
    const/4 v1, 0x2

    .line 19
    :goto_0
    or-int/lit16 v0, v1, 0x200

    .line 20
    .line 21
    sput v0, LWb/e;->K:I

    .line 22
    .line 23
    const-string v0, "jcifs.smb.client.domain"

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, LWb/e;->L:Ljava/lang/String;

    .line 31
    .line 32
    const-string v0, "jcifs.smb.client.username"

    .line 33
    .line 34
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LWb/e;->M:Ljava/lang/String;

    .line 39
    .line 40
    const-string v0, "jcifs.smb.client.password"

    .line 41
    .line 42
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    sput-object v0, LWb/e;->N:Ljava/lang/String;

    .line 47
    .line 48
    :try_start_0
    invoke-static {}, LVb/g;->u()LVb/g;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, LVb/g;->s()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 56
    :catch_0
    sput-object v1, LWb/e;->O:Ljava/lang/String;

    .line 57
    .line 58
    const-string v0, "jcifs.smb.lmCompatibility"

    .line 59
    .line 60
    const/4 v1, 0x3

    .line 61
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    sput v0, LWb/e;->P:I

    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 66
    invoke-direct {p0}, LWb/b;-><init>()V

    const/4 v0, 0x0

    .line 67
    iput-object v0, p0, LWb/e;->H:[B

    .line 68
    iput-object v0, p0, LWb/e;->I:[B

    .line 69
    invoke-static {}, LWb/e;->n()I

    move-result v0

    invoke-virtual {p0, v0}, LWb/b;->h(I)V

    .line 70
    invoke-static {}, LWb/e;->m()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->E(Ljava/lang/String;)V

    .line 71
    invoke-static {}, LWb/e;->q()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->I(Ljava/lang/String;)V

    .line 72
    invoke-static {}, LWb/e;->r()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->J(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(I[B[BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 94
    invoke-direct {p0}, LWb/b;-><init>()V

    const/4 v0, 0x0

    .line 95
    iput-object v0, p0, LWb/e;->H:[B

    .line 96
    iput-object v0, p0, LWb/e;->I:[B

    .line 97
    invoke-virtual {p0, p1}, LWb/b;->h(I)V

    .line 98
    invoke-virtual {p0, p2}, LWb/e;->F([B)V

    .line 99
    invoke-virtual {p0, p3}, LWb/e;->G([B)V

    .line 100
    invoke-virtual {p0, p4}, LWb/e;->E(Ljava/lang/String;)V

    .line 101
    invoke-virtual {p0, p5}, LWb/e;->I(Ljava/lang/String;)V

    .line 102
    invoke-virtual {p0, p6}, LWb/e;->J(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LWb/d;)V
    .locals 5

    .line 73
    invoke-direct {p0}, LWb/b;-><init>()V

    const/4 v0, 0x0

    .line 74
    iput-object v0, p0, LWb/e;->H:[B

    .line 75
    iput-object v0, p0, LWb/e;->I:[B

    .line 76
    invoke-static {p1}, LWb/e;->o(LWb/d;)I

    move-result v0

    invoke-virtual {p0, v0}, LWb/b;->h(I)V

    .line 77
    invoke-static {}, LWb/e;->r()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->J(Ljava/lang/String;)V

    .line 78
    invoke-static {}, LWb/e;->m()Ljava/lang/String;

    move-result-object v0

    .line 79
    invoke-virtual {p0, v0}, LWb/e;->E(Ljava/lang/String;)V

    .line 80
    invoke-static {}, LWb/e;->q()Ljava/lang/String;

    move-result-object v1

    .line 81
    invoke-virtual {p0, v1}, LWb/e;->I(Ljava/lang/String;)V

    .line 82
    invoke-static {}, LWb/e;->p()Ljava/lang/String;

    move-result-object v2

    .line 83
    sget v3, LWb/e;->P:I

    if-eqz v3, :cond_2

    const/4 v4, 0x1

    if-eq v3, v4, :cond_2

    const/4 v4, 0x2

    if-eq v3, v4, :cond_1

    const/4 v4, 0x3

    if-eq v3, v4, :cond_0

    const/4 v4, 0x4

    if-eq v3, v4, :cond_0

    const/4 v4, 0x5

    if-eq v3, v4, :cond_0

    .line 84
    invoke-static {p1, v2}, LWb/e;->u(LWb/d;Ljava/lang/String;)[B

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->F([B)V

    .line 85
    invoke-static {p1, v2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p0, p1}, LWb/e;->G([B)V

    goto :goto_0

    :cond_0
    const/16 v3, 0x8

    .line 86
    new-array v3, v3, [B

    .line 87
    sget-object v4, LWb/e;->Q:Ljava/security/SecureRandom;

    invoke-virtual {v4, v3}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 88
    invoke-static {p1, v0, v1, v2, v3}, LWb/e;->v(LWb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)[B

    move-result-object p1

    invoke-virtual {p0, p1}, LWb/e;->F([B)V

    goto :goto_0

    .line 89
    :cond_1
    invoke-static {p1, v2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object p1

    .line 90
    invoke-virtual {p0, p1}, LWb/e;->F([B)V

    .line 91
    invoke-virtual {p0, p1}, LWb/e;->G([B)V

    goto :goto_0

    .line 92
    :cond_2
    invoke-static {p1, v2}, LWb/e;->u(LWb/d;Ljava/lang/String;)[B

    move-result-object v0

    invoke-virtual {p0, v0}, LWb/e;->F([B)V

    .line 93
    invoke-static {p1, v2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object p1

    invoke-virtual {p0, p1}, LWb/e;->G([B)V

    :goto_0
    return-void
.end method

.method public constructor <init>(LWb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 12

    .line 1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    .line 2
    invoke-direct {p0}, LWb/b;-><init>()V

    const/4 v5, 0x0

    .line 3
    iput-object v5, v0, LWb/e;->H:[B

    .line 4
    iput-object v5, v0, LWb/e;->I:[B

    .line 5
    invoke-static {p1}, LWb/e;->o(LWb/d;)I

    move-result v5

    or-int v5, p6, v5

    invoke-virtual {p0, v5}, LWb/b;->h(I)V

    if-nez p5, :cond_0

    .line 6
    invoke-static {}, LWb/e;->r()Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    :cond_0
    move-object/from16 v5, p5

    .line 7
    :goto_0
    invoke-virtual {p0, v5}, LWb/e;->J(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, p3}, LWb/e;->E(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p0, v4}, LWb/e;->I(Ljava/lang/String;)V

    .line 10
    sget v5, LWb/e;->P:I

    const/high16 v6, 0x40000000    # 2.0f

    const/4 v7, 0x0

    const/16 v8, 0x8

    const/16 v9, 0x10

    if-eqz v5, :cond_4

    const/4 v10, 0x1

    if-eq v5, v10, :cond_4

    const/4 v10, 0x2

    if-eq v5, v10, :cond_3

    const/4 v10, 0x3

    if-eq v5, v10, :cond_1

    const/4 v10, 0x4

    if-eq v5, v10, :cond_1

    const/4 v10, 0x5

    if-eq v5, v10, :cond_1

    .line 11
    invoke-static {p1, p2}, LWb/e;->u(LWb/d;Ljava/lang/String;)[B

    move-result-object v3

    invoke-virtual {p0, v3}, LWb/e;->F([B)V

    .line 12
    invoke-static {p1, p2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object v1

    invoke-virtual {p0, v1}, LWb/e;->G([B)V

    goto/16 :goto_1

    .line 13
    :cond_1
    invoke-static {p3, v4, p2}, LXb/v;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B

    move-result-object v5

    .line 14
    new-array v10, v8, [B

    .line 15
    sget-object v11, LWb/e;->Q:Ljava/security/SecureRandom;

    invoke-virtual {v11, v10}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 16
    invoke-static {p1, p3, v4, p2, v10}, LWb/e;->v(LWb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)[B

    move-result-object v2

    invoke-virtual {p0, v2}, LWb/e;->F([B)V

    .line 17
    new-array v2, v8, [B

    .line 18
    invoke-virtual {v11, v2}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 19
    invoke-static {p1, v5, v2}, LWb/e;->x(LWb/d;[B[B)[B

    move-result-object v1

    invoke-virtual {p0, v1}, LWb/e;->G([B)V

    .line 20
    invoke-virtual {p0}, LWb/b;->b()I

    move-result v1

    and-int/2addr v1, v9

    if-ne v1, v9, :cond_7

    .line 21
    new-instance v1, LYb/d;

    invoke-direct {v1, v5}, LYb/d;-><init>([B)V

    .line 22
    iget-object v2, v0, LWb/e;->D:[B

    invoke-virtual {v1, v2, v7, v9}, Ljava/security/MessageDigest;->update([BII)V

    .line 23
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    .line 24
    invoke-virtual {p0}, LWb/b;->b()I

    move-result v2

    and-int/2addr v2, v6

    if-eqz v2, :cond_2

    .line 25
    new-array v2, v9, [B

    iput-object v2, v0, LWb/e;->H:[B

    .line 26
    invoke-virtual {v11, v2}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 27
    new-array v2, v9, [B

    .line 28
    new-instance v3, LYb/i;

    invoke-direct {v3, v1}, LYb/i;-><init>([B)V

    .line 29
    iget-object v1, v0, LWb/e;->H:[B

    const/16 v4, 0x10

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object p1, v3

    move-object p2, v1

    move p3, v6

    move/from16 p4, v4

    move-object/from16 p5, v2

    move/from16 p6, v5

    invoke-virtual/range {p1 .. p6}, LYb/i;->b([BII[BI)V

    .line 30
    invoke-virtual {p0, v2}, LWb/e;->H([B)V

    goto/16 :goto_1

    .line 31
    :cond_2
    iput-object v1, v0, LWb/e;->H:[B

    .line 32
    invoke-virtual {p0, v1}, LWb/e;->H([B)V

    goto/16 :goto_1

    .line 33
    :cond_3
    invoke-static {p1, p2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object v1

    .line 34
    invoke-virtual {p0, v1}, LWb/e;->F([B)V

    .line 35
    invoke-virtual {p0, v1}, LWb/e;->G([B)V

    goto/16 :goto_1

    .line 36
    :cond_4
    invoke-virtual {p0}, LWb/b;->b()I

    move-result v3

    const/high16 v4, 0x80000

    and-int/2addr v3, v4

    if-nez v3, :cond_5

    .line 37
    invoke-static {p1, p2}, LWb/e;->u(LWb/d;Ljava/lang/String;)[B

    move-result-object v3

    invoke-virtual {p0, v3}, LWb/e;->F([B)V

    .line 38
    invoke-static {p1, p2}, LWb/e;->z(LWb/d;Ljava/lang/String;)[B

    move-result-object v1

    invoke-virtual {p0, v1}, LWb/e;->G([B)V

    goto/16 :goto_1

    :cond_5
    const/16 v3, 0x18

    .line 39
    new-array v4, v3, [B

    .line 40
    sget-object v5, LWb/e;->Q:Ljava/security/SecureRandom;

    invoke-virtual {v5, v4}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 41
    invoke-static {v4, v8, v3, v7}, Ljava/util/Arrays;->fill([BIIB)V

    .line 42
    invoke-static {p2}, LXb/v;->r(Ljava/lang/String;)[B

    move-result-object v2

    .line 43
    invoke-virtual {p1}, LWb/d;->m()[B

    move-result-object v3

    .line 44
    invoke-static {v2, v3, v4}, LXb/v;->g([B[B[B)[B

    move-result-object v3

    .line 45
    invoke-virtual {p0, v4}, LWb/e;->F([B)V

    .line 46
    invoke-virtual {p0, v3}, LWb/e;->G([B)V

    .line 47
    invoke-virtual {p0}, LWb/b;->b()I

    move-result v3

    and-int/2addr v3, v9

    if-ne v3, v9, :cond_7

    .line 48
    new-array v3, v9, [B

    .line 49
    invoke-virtual {p1}, LWb/d;->m()[B

    move-result-object v1

    invoke-static {v1, v7, v3, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 50
    invoke-static {v4, v7, v3, v8, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    new-instance v1, LYb/g;

    invoke-direct {v1}, LYb/g;-><init>()V

    .line 52
    invoke-virtual {v1, v2}, Ljava/security/MessageDigest;->update([B)V

    .line 53
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    .line 54
    new-instance v2, LYb/d;

    invoke-direct {v2, v1}, LYb/d;-><init>([B)V

    .line 55
    invoke-virtual {v2, v3}, Ljava/security/MessageDigest;->update([B)V

    .line 56
    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v1

    .line 57
    invoke-virtual {p0}, LWb/b;->b()I

    move-result v2

    and-int/2addr v2, v6

    if-eqz v2, :cond_6

    .line 58
    new-array v2, v9, [B

    iput-object v2, v0, LWb/e;->H:[B

    .line 59
    invoke-virtual {v5, v2}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 60
    new-array v2, v9, [B

    .line 61
    new-instance v3, LYb/i;

    invoke-direct {v3, v1}, LYb/i;-><init>([B)V

    .line 62
    iget-object v1, v0, LWb/e;->H:[B

    const/16 v4, 0x10

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object p1, v3

    move-object p2, v1

    move p3, v6

    move/from16 p4, v4

    move-object/from16 p5, v2

    move/from16 p6, v5

    invoke-virtual/range {p1 .. p6}, LYb/i;->b([BII[BI)V

    .line 63
    invoke-virtual {p0, v2}, LWb/e;->H([B)V

    goto :goto_1

    .line 64
    :cond_6
    iput-object v1, v0, LWb/e;->H:[B

    .line 65
    invoke-virtual {p0, v1}, LWb/e;->H([B)V

    :cond_7
    :goto_1
    return-void
.end method

.method public constructor <init>([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 103
    invoke-direct {p0}, LWb/b;-><init>()V

    const/4 v0, 0x0

    .line 104
    iput-object v0, p0, LWb/e;->H:[B

    .line 105
    iput-object v0, p0, LWb/e;->I:[B

    .line 106
    invoke-direct {p0, p1}, LWb/e;->D([B)V

    return-void
.end method

.method private D([B)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0x8

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    aget-byte v1, p1, v0

    .line 7
    .line 8
    sget-object v2, LWb/b;->z:[B

    .line 9
    .line 10
    aget-byte v2, v2, v0

    .line 11
    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 18
    .line 19
    const-string v0, "Not an NTLMSSP message."

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1, v1}, LWb/b;->e([BI)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/4 v1, 0x3

    .line 30
    if-ne v0, v1, :cond_5

    .line 31
    .line 32
    const/16 v0, 0xc

    .line 33
    .line 34
    invoke-static {p1, v0}, LWb/b;->d([BI)[B

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    const/16 v1, 0x10

    .line 39
    .line 40
    invoke-static {p1, v1}, LWb/b;->e([BI)I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    const/16 v2, 0x14

    .line 45
    .line 46
    invoke-static {p1, v2}, LWb/b;->d([BI)[B

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    const/16 v3, 0x18

    .line 51
    .line 52
    invoke-static {p1, v3}, LWb/b;->e([BI)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    const/16 v4, 0x1c

    .line 57
    .line 58
    invoke-static {p1, v4}, LWb/b;->d([BI)[B

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    const/16 v5, 0x20

    .line 63
    .line 64
    invoke-static {p1, v5}, LWb/b;->e([BI)I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/16 v6, 0x24

    .line 69
    .line 70
    invoke-static {p1, v6}, LWb/b;->d([BI)[B

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    const/16 v7, 0x28

    .line 75
    .line 76
    invoke-static {p1, v7}, LWb/b;->e([BI)I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    const/16 v8, 0x2c

    .line 81
    .line 82
    invoke-static {p1, v8}, LWb/b;->d([BI)[B

    .line 83
    .line 84
    .line 85
    move-result-object v8

    .line 86
    const/16 v9, 0x30

    .line 87
    .line 88
    invoke-static {p1, v9}, LWb/b;->e([BI)I

    .line 89
    .line 90
    .line 91
    move-result v9

    .line 92
    const/16 v10, 0x34

    .line 93
    .line 94
    if-eq v1, v10, :cond_4

    .line 95
    .line 96
    if-eq v3, v10, :cond_4

    .line 97
    .line 98
    if-eq v5, v10, :cond_4

    .line 99
    .line 100
    if-eq v7, v10, :cond_4

    .line 101
    .line 102
    if-ne v9, v10, :cond_2

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    invoke-static {p1, v10}, LWb/b;->d([BI)[B

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const/16 v3, 0x3c

    .line 110
    .line 111
    invoke-static {p1, v3}, LWb/b;->e([BI)I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    and-int/lit8 v3, p1, 0x1

    .line 116
    .line 117
    if-eqz v3, :cond_3

    .line 118
    .line 119
    const-string v3, "UTF-16LE"

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    invoke-static {}, LWb/b;->c()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    goto :goto_2

    .line 127
    :cond_4
    :goto_1
    invoke-static {}, LWb/b;->c()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    const/4 v1, 0x0

    .line 132
    const/16 p1, 0x202

    .line 133
    .line 134
    :goto_2
    invoke-virtual {p0, v1}, LWb/e;->H([B)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, p1}, LWb/b;->h(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v0}, LWb/e;->F([B)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, v2}, LWb/e;->G([B)V

    .line 144
    .line 145
    .line 146
    new-instance p1, Ljava/lang/String;

    .line 147
    .line 148
    invoke-direct {p1, v4, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1}, LWb/e;->E(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    new-instance p1, Ljava/lang/String;

    .line 155
    .line 156
    invoke-direct {p1, v6, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p1}, LWb/e;->I(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    new-instance p1, Ljava/lang/String;

    .line 163
    .line 164
    invoke-direct {p1, v8, v3}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, p1}, LWb/e;->J(Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :cond_5
    new-instance p1, Ljava/io/IOException;

    .line 172
    .line 173
    const-string v0, "Not a Type 3 message."

    .line 174
    .line 175
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    throw p1
.end method

.method public static m()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LWb/e;->L:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static n()I
    .locals 1

    .line 1
    sget v0, LWb/e;->K:I

    .line 2
    .line 3
    return v0
.end method

.method public static o(LWb/d;)I
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget p0, LWb/e;->K:I

    .line 4
    .line 5
    return p0

    .line 6
    :cond_0
    invoke-virtual {p0}, LWb/b;->b()I

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x1

    .line 11
    and-int/2addr p0, v0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x2

    .line 16
    :goto_0
    or-int/lit16 p0, v0, 0x200

    .line 17
    .line 18
    return p0
.end method

.method public static p()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LWb/e;->N:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static q()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LWb/e;->M:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static r()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LWb/e;->O:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static u(LWb/d;Ljava/lang/String;)[B
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1, p0}, LXb/v;->k(Ljava/lang/String;[B)[B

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

.method public static v(LWb/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)[B
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_1

    .line 8
    .line 9
    if-nez p4, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-static {p1, p2, p3, p0, p4}, LXb/v;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B)[B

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

.method public static x(LWb/d;[B[B)[B
    .locals 10

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    const-wide v2, 0xa9730b66800L

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    add-long/2addr v0, v2

    .line 18
    const-wide/16 v2, 0x2710

    .line 19
    .line 20
    mul-long v7, v0, v2

    .line 21
    .line 22
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 23
    .line 24
    .line 25
    move-result-object v5

    .line 26
    invoke-virtual {p0}, LWb/d;->t()[B

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    move-object v4, p1

    .line 31
    move-object v6, p2

    .line 32
    invoke-static/range {v4 .. v9}, LXb/v;->i([B[B[BJ[B)[B

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 38
    return-object p0
.end method

.method public static z(LWb/d;Ljava/lang/String;)[B
    .locals 0

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0}, LWb/d;->m()[B

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {p1, p0}, LXb/v;->h(Ljava/lang/String;[B)[B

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


# virtual methods
.method public A()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->I:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public B()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->F:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public C()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->G:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public E(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public F([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->C:[B

    .line 2
    .line 3
    return-void
.end method

.method public G([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->D:[B

    .line 2
    .line 3
    return-void
.end method

.method public H([B)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->I:[B

    .line 2
    .line 3
    return-void
.end method

.method public I(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->F:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public J(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LWb/e;->G:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public i()[B
    .locals 16

    .line 1
    :try_start_0
    invoke-virtual/range {p0 .. p0}, LWb/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x1

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    const/4 v3, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    move-object v4, v3

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    invoke-static {}, LWb/b;->c()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    :goto_1
    invoke-virtual/range {p0 .. p0}, LWb/e;->s()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    const-string v6, "UTF-16LE"

    .line 27
    .line 28
    if-eqz v5, :cond_3

    .line 29
    .line 30
    :try_start_1
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 31
    .line 32
    .line 33
    move-result v7

    .line 34
    if-eqz v7, :cond_3

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    goto :goto_2

    .line 43
    :catch_0
    move-exception v0

    .line 44
    goto/16 :goto_c

    .line 45
    .line 46
    :cond_2
    invoke-virtual {v5, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    move-object v5, v3

    .line 52
    :goto_2
    if-eqz v5, :cond_4

    .line 53
    .line 54
    array-length v7, v5

    .line 55
    goto :goto_3

    .line 56
    :cond_4
    const/4 v7, 0x0

    .line 57
    :goto_3
    invoke-virtual/range {p0 .. p0}, LWb/e;->B()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    if-eqz v8, :cond_6

    .line 62
    .line 63
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    if-eqz v9, :cond_6

    .line 68
    .line 69
    if-eqz v1, :cond_5

    .line 70
    .line 71
    invoke-virtual {v8, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    invoke-virtual {v8}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v8

    .line 80
    invoke-virtual {v8, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 81
    .line 82
    .line 83
    move-result-object v8

    .line 84
    goto :goto_4

    .line 85
    :cond_6
    move-object v8, v3

    .line 86
    :goto_4
    if-eqz v8, :cond_7

    .line 87
    .line 88
    array-length v9, v8

    .line 89
    goto :goto_5

    .line 90
    :cond_7
    const/4 v9, 0x0

    .line 91
    :goto_5
    invoke-virtual/range {p0 .. p0}, LWb/e;->C()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v10

    .line 95
    if-eqz v10, :cond_9

    .line 96
    .line 97
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    if-eqz v11, :cond_9

    .line 102
    .line 103
    if-eqz v1, :cond_8

    .line 104
    .line 105
    invoke-virtual {v10, v6}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    :goto_6
    move-object v3, v1

    .line 110
    goto :goto_7

    .line 111
    :cond_8
    invoke-virtual {v10}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {v1, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    goto :goto_6

    .line 120
    :cond_9
    :goto_7
    if-eqz v3, :cond_a

    .line 121
    .line 122
    array-length v1, v3

    .line 123
    goto :goto_8

    .line 124
    :cond_a
    const/4 v1, 0x0

    .line 125
    :goto_8
    invoke-virtual/range {p0 .. p0}, LWb/e;->t()[B

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    if-eqz v4, :cond_b

    .line 130
    .line 131
    array-length v6, v4

    .line 132
    goto :goto_9

    .line 133
    :cond_b
    const/4 v6, 0x0

    .line 134
    :goto_9
    invoke-virtual/range {p0 .. p0}, LWb/e;->y()[B

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    if-eqz v10, :cond_c

    .line 139
    .line 140
    array-length v11, v10

    .line 141
    goto :goto_a

    .line 142
    :cond_c
    const/4 v11, 0x0

    .line 143
    :goto_a
    invoke-virtual/range {p0 .. p0}, LWb/e;->A()[B

    .line 144
    .line 145
    .line 146
    move-result-object v12

    .line 147
    if-eqz v12, :cond_d

    .line 148
    .line 149
    array-length v13, v12

    .line 150
    goto :goto_b

    .line 151
    :cond_d
    const/4 v13, 0x0

    .line 152
    :goto_b
    add-int/lit8 v14, v7, 0x40

    .line 153
    .line 154
    add-int/2addr v14, v9

    .line 155
    add-int/2addr v14, v1

    .line 156
    add-int/2addr v14, v6

    .line 157
    add-int/2addr v14, v11

    .line 158
    add-int/2addr v14, v13

    .line 159
    new-array v13, v14, [B

    .line 160
    .line 161
    sget-object v14, LWb/b;->z:[B

    .line 162
    .line 163
    const/16 v15, 0x8

    .line 164
    .line 165
    invoke-static {v14, v2, v13, v2, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 166
    .line 167
    .line 168
    const/4 v2, 0x3

    .line 169
    invoke-static {v13, v15, v2}, LWb/b;->k([BII)V

    .line 170
    .line 171
    .line 172
    const/16 v2, 0xc

    .line 173
    .line 174
    const/16 v14, 0x40

    .line 175
    .line 176
    invoke-static {v13, v2, v14, v4}, LWb/b;->j([BII[B)V

    .line 177
    .line 178
    .line 179
    add-int/2addr v6, v14

    .line 180
    const/16 v2, 0x14

    .line 181
    .line 182
    invoke-static {v13, v2, v6, v10}, LWb/b;->j([BII[B)V

    .line 183
    .line 184
    .line 185
    add-int/2addr v6, v11

    .line 186
    const/16 v2, 0x1c

    .line 187
    .line 188
    invoke-static {v13, v2, v6, v5}, LWb/b;->j([BII[B)V

    .line 189
    .line 190
    .line 191
    add-int/2addr v6, v7

    .line 192
    const/16 v2, 0x24

    .line 193
    .line 194
    invoke-static {v13, v2, v6, v8}, LWb/b;->j([BII[B)V

    .line 195
    .line 196
    .line 197
    add-int/2addr v6, v9

    .line 198
    const/16 v2, 0x2c

    .line 199
    .line 200
    invoke-static {v13, v2, v6, v3}, LWb/b;->j([BII[B)V

    .line 201
    .line 202
    .line 203
    add-int/2addr v6, v1

    .line 204
    const/16 v1, 0x34

    .line 205
    .line 206
    invoke-static {v13, v1, v6, v12}, LWb/b;->j([BII[B)V

    .line 207
    .line 208
    .line 209
    const/16 v1, 0x3c

    .line 210
    .line 211
    invoke-static {v13, v1, v0}, LWb/b;->k([BII)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 212
    .line 213
    .line 214
    return-object v13

    .line 215
    :goto_c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    throw v1
.end method

.method public s()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->E:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->C:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    invoke-virtual {p0}, LWb/e;->B()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LWb/e;->s()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, LWb/e;->C()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, LWb/e;->t()[B

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {p0}, LWb/e;->y()[B

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    invoke-virtual {p0}, LWb/e;->A()[B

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
    invoke-virtual {p0}, LWb/b;->b()I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    const/16 v1, 0x8

    .line 162
    .line 163
    invoke-static {v0, v1}, LYb/e;->d(II)Ljava/lang/String;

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

.method public w()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->H:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public y()[B
    .locals 1

    .line 1
    iget-object v0, p0, LWb/e;->D:[B

    .line 2
    .line 3
    return-object v0
.end method

.class public LXb/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXb/h0;


# static fields
.field public static f:LYb/f;


# instance fields
.field public a:Ljava/security/MessageDigest;

.field public b:[B

.field public c:Z

.field public d:I

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LXb/z;->f:LYb/f;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(LXb/s0;LXb/v;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 14
    const-string v0, "MD5"

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    .line 15
    iput-boolean v1, p0, LXb/z;->c:Z

    .line 16
    :try_start_0
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v2

    iput-object v2, p0, LXb/z;->a:Ljava/security/MessageDigest;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1

    .line 17
    :try_start_1
    sget v0, LXb/h0;->z4:I

    const/16 v2, 0x18

    const/16 v3, 0x28

    const/4 v4, 0x5

    const/16 v5, 0x10

    if-eqz v0, :cond_1

    const/4 v6, 0x1

    if-eq v0, v6, :cond_1

    const/4 v6, 0x2

    if-eq v0, v6, :cond_1

    const/4 v6, 0x3

    if-eq v0, v6, :cond_0

    const/4 v6, 0x4

    if-eq v0, v6, :cond_0

    if-eq v0, v4, :cond_0

    .line 18
    new-array v3, v3, [B

    iput-object v3, p0, LXb/z;->b:[B

    .line 19
    iget-object v6, p1, LXb/s0;->v:LXb/s0$a;

    iget-object v6, v6, LXb/s0$a;->r:[B

    invoke-virtual {p2, v6, v3, v1}, LXb/v;->n([B[BI)V

    .line 20
    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    iget-object p1, p1, LXb/s0$a;->r:[B

    invoke-virtual {p2, p1}, LXb/v;->m([B)[B

    move-result-object p1

    iget-object p2, p0, LXb/z;->b:[B

    invoke-static {p1, v1, p2, v5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 21
    :cond_0
    new-array v2, v5, [B

    iput-object v2, p0, LXb/z;->b:[B

    .line 22
    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    iget-object p1, p1, LXb/s0$a;->r:[B

    invoke-virtual {p2, p1, v2, v1}, LXb/v;->n([B[BI)V

    goto :goto_0

    .line 23
    :cond_1
    new-array v3, v3, [B

    iput-object v3, p0, LXb/z;->b:[B

    .line 24
    iget-object v6, p1, LXb/s0;->v:LXb/s0$a;

    iget-object v6, v6, LXb/s0$a;->r:[B

    invoke-virtual {p2, v6, v3, v1}, LXb/v;->n([B[BI)V

    .line 25
    iget-object p1, p1, LXb/s0;->v:LXb/s0$a;

    iget-object p1, p1, LXb/s0$a;->r:[B

    invoke-virtual {p2, p1}, LXb/v;->m([B)[B

    move-result-object p1

    iget-object p2, p0, LXb/z;->b:[B

    invoke-static {p1, v1, p2, v5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 26
    :goto_0
    sget p1, LYb/f;->b:I

    if-lt p1, v4, :cond_2

    .line 27
    sget-object p1, LXb/z;->f:LYb/f;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "LM_COMPATIBILITY="

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    sget-object p1, LXb/z;->f:LYb/f;

    iget-object p2, p0, LXb/z;->b:[B

    array-length v0, p2

    invoke-static {p1, p2, v1, v0}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    :cond_2
    return-void

    .line 29
    :goto_1
    new-instance p2, LXb/i0;

    const-string v0, ""

    invoke-direct {p2, v0, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    .line 30
    sget p2, LYb/f;->b:I

    if-lez p2, :cond_3

    .line 31
    sget-object p2, LXb/z;->f:LYb/f;

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 32
    :cond_3
    new-instance p2, LXb/i0;

    invoke-direct {p2, v0, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public constructor <init>([BZ)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const-string v0, "MD5"

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, p0, LXb/z;->c:Z

    .line 3
    :try_start_0
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v2

    iput-object v2, p0, LXb/z;->a:Ljava/security/MessageDigest;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    iput-object p1, p0, LXb/z;->b:[B

    .line 5
    iput-boolean p2, p0, LXb/z;->c:Z

    .line 6
    iput v1, p0, LXb/z;->d:I

    .line 7
    iput v1, p0, LXb/z;->e:I

    .line 8
    sget p2, LYb/f;->b:I

    const/4 v0, 0x5

    if-lt p2, v0, :cond_0

    .line 9
    sget-object p2, LXb/z;->f:LYb/f;

    const-string v0, "macSigningKey:"

    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 10
    sget-object p2, LXb/z;->f:LYb/f;

    array-length v0, p1

    invoke-static {p2, p1, v1, v0}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    :cond_0
    return-void

    :catch_0
    move-exception p1

    .line 11
    sget p2, LYb/f;->b:I

    if-lez p2, :cond_1

    .line 12
    sget-object p2, LXb/z;->f:LYb/f;

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 13
    :cond_1
    new-instance p2, LXb/i0;

    invoke-direct {p2, v0, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method


# virtual methods
.method public a()[B
    .locals 4

    .line 1
    iget-object v0, p0, LXb/z;->a:Ljava/security/MessageDigest;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget v1, LYb/f;->b:I

    .line 8
    .line 9
    const/4 v2, 0x5

    .line 10
    const/4 v3, 0x0

    .line 11
    if-lt v1, v2, :cond_0

    .line 12
    .line 13
    sget-object v1, LXb/z;->f:LYb/f;

    .line 14
    .line 15
    const-string v2, "digest: "

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sget-object v1, LXb/z;->f:LYb/f;

    .line 21
    .line 22
    array-length v2, v0

    .line 23
    invoke-static {v1, v0, v3, v2}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 24
    .line 25
    .line 26
    sget-object v1, LXb/z;->f:LYb/f;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/io/OutputStream;->flush()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iput v3, p0, LXb/z;->d:I

    .line 32
    .line 33
    return-object v0
.end method

.method public b([BIILXb/y;LXb/y;)V
    .locals 4

    .line 1
    iget v0, p0, LXb/z;->e:I

    .line 2
    .line 3
    iput v0, p4, LXb/y;->t:I

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    if-eqz p5, :cond_0

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    iput v0, p5, LXb/y;->t:I

    .line 11
    .line 12
    iput-boolean p4, p5, LXb/y;->u:Z

    .line 13
    .line 14
    :cond_0
    :try_start_0
    iget-object p5, p0, LXb/z;->b:[B

    .line 15
    .line 16
    array-length v0, p5

    .line 17
    invoke-virtual {p0, p5, p4, v0}, LXb/z;->c([BII)V

    .line 18
    .line 19
    .line 20
    add-int/lit8 p5, p2, 0xe

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    :goto_0
    const/16 v1, 0x8

    .line 24
    .line 25
    if-ge v0, v1, :cond_1

    .line 26
    .line 27
    add-int v1, p5, v0

    .line 28
    .line 29
    aput-byte p4, p1, v1

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_4

    .line 36
    :catch_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    iget v0, p0, LXb/z;->e:I

    .line 39
    .line 40
    int-to-long v2, v0

    .line 41
    invoke-static {v2, v3, p1, p5}, LXb/y;->w(J[BI)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p1, p2, p3}, LXb/z;->c([BII)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LXb/z;->a()[B

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    invoke-static {p2, p4, p1, p5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 52
    .line 53
    .line 54
    iget-boolean p2, p0, LXb/z;->c:Z

    .line 55
    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    iput-boolean p4, p0, LXb/z;->c:Z

    .line 59
    .line 60
    const-string p2, "BSRSPYL "

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/String;->getBytes()[B

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    invoke-static {p2, p4, p1, p5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    .line 68
    .line 69
    :cond_2
    :goto_1
    iget p1, p0, LXb/z;->e:I

    .line 70
    .line 71
    add-int/lit8 p1, p1, 0x2

    .line 72
    .line 73
    iput p1, p0, LXb/z;->e:I

    .line 74
    .line 75
    goto :goto_3

    .line 76
    :goto_2
    :try_start_1
    sget p2, LYb/f;->b:I

    .line 77
    .line 78
    if-lez p2, :cond_2

    .line 79
    .line 80
    sget-object p2, LXb/z;->f:LYb/f;

    .line 81
    .line 82
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :goto_3
    return-void

    .line 87
    :goto_4
    iget p2, p0, LXb/z;->e:I

    .line 88
    .line 89
    add-int/lit8 p2, p2, 0x2

    .line 90
    .line 91
    iput p2, p0, LXb/z;->e:I

    .line 92
    .line 93
    throw p1
.end method

.method public c([BII)V
    .locals 3

    .line 1
    sget v0, LYb/f;->b:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    sget-object v0, LXb/z;->f:LYb/f;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "update: "

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v2, p0, LXb/z;->d:I

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, " "

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ":"

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sget-object v0, LXb/z;->f:LYb/f;

    .line 47
    .line 48
    const/16 v1, 0x100

    .line 49
    .line 50
    invoke-static {p3, v1}, Ljava/lang/Math;->min(II)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    invoke-static {v0, p1, p2, v1}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 55
    .line 56
    .line 57
    sget-object v0, LXb/z;->f:LYb/f;

    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 60
    .line 61
    .line 62
    :cond_0
    if-nez p3, :cond_1

    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iget-object v0, p0, LXb/z;->a:Ljava/security/MessageDigest;

    .line 66
    .line 67
    invoke-virtual {v0, p1, p2, p3}, Ljava/security/MessageDigest;->update([BII)V

    .line 68
    .line 69
    .line 70
    iget p1, p0, LXb/z;->d:I

    .line 71
    .line 72
    add-int/lit8 p1, p1, 0x1

    .line 73
    .line 74
    iput p1, p0, LXb/z;->d:I

    .line 75
    .line 76
    return-void
.end method

.method public d([BILXb/y;)Z
    .locals 6

    .line 1
    iget-object v0, p0, LXb/z;->b:[B

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-virtual {p0, v0, v2, v1}, LXb/z;->c([BII)V

    .line 6
    .line 7
    .line 8
    const/16 v0, 0xe

    .line 9
    .line 10
    invoke-virtual {p0, p1, p2, v0}, LXb/z;->c([BII)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, p2, 0xe

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    new-array v3, v1, [B

    .line 18
    .line 19
    iget v4, p3, LXb/y;->t:I

    .line 20
    .line 21
    int-to-long v4, v4

    .line 22
    invoke-static {v4, v5, v3, v2}, LXb/y;->w(J[BI)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v3, v2, v1}, LXb/z;->c([BII)V

    .line 26
    .line 27
    .line 28
    add-int/lit8 p2, p2, 0x16

    .line 29
    .line 30
    iget-byte v3, p3, LXb/y;->c:B

    .line 31
    .line 32
    const/16 v4, 0x2e

    .line 33
    .line 34
    if-ne v3, v4, :cond_0

    .line 35
    .line 36
    move-object v3, p3

    .line 37
    check-cast v3, LXb/U;

    .line 38
    .line 39
    iget v4, p3, LXb/y;->f:I

    .line 40
    .line 41
    iget v5, v3, LXb/U;->I2:I

    .line 42
    .line 43
    sub-int/2addr v4, v5

    .line 44
    add-int/lit8 v4, v4, -0x16

    .line 45
    .line 46
    invoke-virtual {p0, p1, p2, v4}, LXb/z;->c([BII)V

    .line 47
    .line 48
    .line 49
    iget-object p2, v3, LXb/U;->x2:[B

    .line 50
    .line 51
    iget v4, v3, LXb/U;->y2:I

    .line 52
    .line 53
    iget v3, v3, LXb/U;->I2:I

    .line 54
    .line 55
    invoke-virtual {p0, p2, v4, v3}, LXb/z;->c([BII)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    iget v3, p3, LXb/y;->f:I

    .line 60
    .line 61
    add-int/lit8 v3, v3, -0x16

    .line 62
    .line 63
    invoke-virtual {p0, p1, p2, v3}, LXb/z;->c([BII)V

    .line 64
    .line 65
    .line 66
    :goto_0
    invoke-virtual {p0}, LXb/z;->a()[B

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    const/4 v3, 0x0

    .line 71
    :goto_1
    if-ge v3, v1, :cond_3

    .line 72
    .line 73
    aget-byte v4, p2, v3

    .line 74
    .line 75
    add-int v5, v0, v3

    .line 76
    .line 77
    aget-byte v5, p1, v5

    .line 78
    .line 79
    if-eq v4, v5, :cond_2

    .line 80
    .line 81
    sget v3, LYb/f;->b:I

    .line 82
    .line 83
    const/4 v4, 0x2

    .line 84
    if-lt v3, v4, :cond_1

    .line 85
    .line 86
    sget-object v3, LXb/z;->f:LYb/f;

    .line 87
    .line 88
    const-string v4, "signature verification failure"

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    sget-object v3, LXb/z;->f:LYb/f;

    .line 94
    .line 95
    invoke-static {v3, p2, v2, v1}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 96
    .line 97
    .line 98
    sget-object p2, LXb/z;->f:LYb/f;

    .line 99
    .line 100
    invoke-static {p2, p1, v0, v1}, LYb/e;->a(Ljava/io/PrintStream;[BII)V

    .line 101
    .line 102
    .line 103
    :cond_1
    const/4 p1, 0x1

    .line 104
    iput-boolean p1, p3, LXb/y;->u:Z

    .line 105
    .line 106
    return p1

    .line 107
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    iput-boolean v2, p3, LXb/y;->u:Z

    .line 111
    .line 112
    return v2
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "LM_COMPATIBILITY="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget v1, LXb/h0;->z4:I

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, " MacSigningKey="

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, LXb/z;->b:[B

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    array-length v3, v1

    .line 25
    invoke-static {v1, v2, v3}, LYb/e;->f([BII)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

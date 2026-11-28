.class public final LXb/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/security/Principal;
.implements Ljava/io/Serializable;


# static fields
.field public static final i:I

.field public static final j:Ljava/util/Random;

.field public static k:LYb/f; = null

.field public static final l:[B

.field public static m:Ljava/lang/String; = null

.field public static n:Ljava/lang/String; = null

.field public static o:Ljava/lang/String; = null

.field public static final p:Ljava/lang/String; = ""

.field public static final q:LXb/v;

.field public static final r:LXb/v;

.field public static final s:LXb/v;

.field public static final t:LXb/v;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:[B

.field public e:[B

.field public f:Z

.field public g:[B

.field public h:[B


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "jcifs.smb.lmCompatibility"

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-static {v0, v1}, LPb/a;->f(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, LXb/v;->i:I

    .line 9
    .line 10
    new-instance v0, Ljava/util/Random;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v0, LXb/v;->j:Ljava/util/Random;

    .line 16
    .line 17
    invoke-static {}, LYb/f;->c()LYb/f;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, LXb/v;->k:LYb/f;

    .line 22
    .line 23
    const/16 v0, 0x8

    .line 24
    .line 25
    new-array v0, v0, [B

    .line 26
    .line 27
    fill-array-data v0, :array_0

    .line 28
    .line 29
    .line 30
    sput-object v0, LXb/v;->l:[B

    .line 31
    .line 32
    new-instance v0, LXb/v;

    .line 33
    .line 34
    const-string v1, ""

    .line 35
    .line 36
    invoke-direct {v0, v1, v1, v1}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LXb/v;->q:LXb/v;

    .line 40
    .line 41
    new-instance v0, LXb/v;

    .line 42
    .line 43
    invoke-direct {v0, v1, v1, v1}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    sput-object v0, LXb/v;->r:LXb/v;

    .line 47
    .line 48
    new-instance v0, LXb/v;

    .line 49
    .line 50
    const-string v2, "?"

    .line 51
    .line 52
    const-string v3, "GUEST"

    .line 53
    .line 54
    invoke-direct {v0, v2, v3, v1}, LXb/v;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sput-object v0, LXb/v;->s:LXb/v;

    .line 58
    .line 59
    new-instance v0, LXb/v;

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    invoke-direct {v0, v1}, LXb/v;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sput-object v0, LXb/v;->t:LXb/v;

    .line 66
    .line 67
    return-void

    .line 68
    nop

    .line 69
    :array_0
    .array-data 1
        0x4bt
        0x47t
        0x53t
        0x21t
        0x40t
        0x23t
        0x24t
        0x25t
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LXb/v;->f:Z

    const/4 v1, 0x0

    .line 3
    iput-object v1, p0, LXb/v;->g:[B

    .line 4
    iput-object v1, p0, LXb/v;->h:[B

    .line 5
    iput-object v1, p0, LXb/v;->c:Ljava/lang/String;

    iput-object v1, p0, LXb/v;->b:Ljava/lang/String;

    iput-object v1, p0, LXb/v;->a:Ljava/lang/String;

    if-eqz p1, :cond_3

    .line 6
    :try_start_0
    invoke-static {p1}, LXb/v;->t(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :catch_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    .line 8
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    move-result v4

    const/16 v5, 0x3b

    if-ne v4, v5, :cond_0

    .line 9
    invoke-virtual {p1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LXb/v;->a:Ljava/lang/String;

    add-int/lit8 v3, v2, 0x1

    goto :goto_1

    :cond_0
    const/16 v5, 0x3a

    if-ne v4, v5, :cond_1

    add-int/lit8 v0, v2, 0x1

    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LXb/v;->c:Ljava/lang/String;

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 11
    :cond_2
    :goto_2
    invoke-virtual {p1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LXb/v;->b:Ljava/lang/String;

    .line 12
    :cond_3
    invoke-static {}, LXb/v;->q()V

    .line 13
    iget-object p1, p0, LXb/v;->a:Ljava/lang/String;

    if-nez p1, :cond_4

    sget-object p1, LXb/v;->m:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->a:Ljava/lang/String;

    .line 14
    :cond_4
    iget-object p1, p0, LXb/v;->b:Ljava/lang/String;

    if-nez p1, :cond_5

    sget-object p1, LXb/v;->n:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->b:Ljava/lang/String;

    .line 15
    :cond_5
    iget-object p1, p0, LXb/v;->c:Ljava/lang/String;

    if-nez p1, :cond_6

    sget-object p1, LXb/v;->o:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->c:Ljava/lang/String;

    :cond_6
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, LXb/v;->f:Z

    const/4 v1, 0x0

    .line 18
    iput-object v1, p0, LXb/v;->g:[B

    .line 19
    iput-object v1, p0, LXb/v;->h:[B

    if-eqz p2, :cond_1

    const/16 v1, 0x40

    .line 20
    invoke-virtual {p2, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_0

    add-int/lit8 p1, v1, 0x1

    .line 21
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    .line 22
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/16 v1, 0x5c

    .line 23
    invoke-virtual {p2, v1}, Ljava/lang/String;->indexOf(I)I

    move-result v1

    if-lez v1, :cond_1

    .line 24
    invoke-virtual {p2, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    add-int/lit8 v1, v1, 0x1

    .line 25
    invoke-virtual {p2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    .line 26
    :cond_1
    :goto_0
    iput-object p1, p0, LXb/v;->a:Ljava/lang/String;

    .line 27
    iput-object p2, p0, LXb/v;->b:Ljava/lang/String;

    .line 28
    iput-object p3, p0, LXb/v;->c:Ljava/lang/String;

    .line 29
    invoke-static {}, LXb/v;->q()V

    if-nez p1, :cond_2

    .line 30
    sget-object p1, LXb/v;->m:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->a:Ljava/lang/String;

    :cond_2
    if-nez p2, :cond_3

    .line 31
    sget-object p1, LXb/v;->n:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->b:Ljava/lang/String;

    :cond_3
    if-nez p3, :cond_4

    .line 32
    sget-object p1, LXb/v;->o:Ljava/lang/String;

    iput-object p1, p0, LXb/v;->c:Ljava/lang/String;

    :cond_4
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;[B[B[B)V
    .locals 1

    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, LXb/v;->f:Z

    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, LXb/v;->g:[B

    .line 36
    iput-object v0, p0, LXb/v;->h:[B

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    if-eqz p4, :cond_0

    if-eqz p5, :cond_0

    .line 37
    iput-object p1, p0, LXb/v;->a:Ljava/lang/String;

    .line 38
    iput-object p2, p0, LXb/v;->b:Ljava/lang/String;

    .line 39
    iput-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 40
    iput-object p3, p0, LXb/v;->h:[B

    .line 41
    iput-object p4, p0, LXb/v;->d:[B

    .line 42
    iput-object p5, p0, LXb/v;->e:[B

    const/4 p1, 0x1

    .line 43
    iput-boolean p1, p0, LXb/v;->f:Z

    return-void

    .line 44
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "External credentials cannot be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static a([B[B[B)V
    .locals 7

    .line 1
    const/4 v0, 0x7

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    const/16 v2, 0x8

    .line 5
    .line 6
    new-array v3, v2, [B

    .line 7
    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    :goto_0
    array-length v6, p0

    .line 11
    div-int/2addr v6, v0

    .line 12
    if-ge v5, v6, :cond_0

    .line 13
    .line 14
    mul-int/lit8 v6, v5, 0x7

    .line 15
    .line 16
    invoke-static {p0, v6, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 17
    .line 18
    .line 19
    new-instance v6, LYb/b;

    .line 20
    .line 21
    invoke-direct {v6, v1}, LYb/b;-><init>([B)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v6, p1, v3}, LYb/b;->h([B[B)V

    .line 25
    .line 26
    .line 27
    mul-int/lit8 v6, v5, 0x8

    .line 28
    .line 29
    invoke-static {v3, v4, p2, v6, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    add-int/lit8 v5, v5, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    return-void
.end method

.method public static b([B[B[BII)[B
    .locals 1

    .line 1
    new-instance v0, LYb/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LYb/d;-><init>([B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2, p3, p4}, Ljava/security/MessageDigest;->update([BII)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    array-length p1, p0

    .line 17
    array-length p3, p2

    .line 18
    add-int/2addr p1, p3

    .line 19
    new-array p1, p1, [B

    .line 20
    .line 21
    array-length p3, p0

    .line 22
    const/4 p4, 0x0

    .line 23
    invoke-static {p0, p4, p1, p4, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 24
    .line 25
    .line 26
    array-length p0, p0

    .line 27
    array-length p3, p2

    .line 28
    invoke-static {p2, p4, p1, p0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method

.method public static e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B)[B
    .locals 3

    .line 1
    const-string v0, "UTF-16LE"

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    :try_start_0
    new-array v1, v1, [B

    .line 6
    .line 7
    new-instance v2, LYb/g;

    .line 8
    .line 9
    invoke-direct {v2}, LYb/g;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {v2, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 17
    .line 18
    .line 19
    new-instance p2, LYb/d;

    .line 20
    .line 21
    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-direct {p2, v2}, LYb/d;-><init>([B)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p2, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p2, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 48
    .line 49
    .line 50
    new-instance p0, LYb/d;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/security/MessageDigest;->digest()[B

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {p0, p1}, LYb/d;-><init>([B)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p3}, Ljava/security/MessageDigest;->update([B)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0, p4}, Ljava/security/MessageDigest;->update([B)V

    .line 63
    .line 64
    .line 65
    const/16 p1, 0x10

    .line 66
    .line 67
    const/4 p2, 0x0

    .line 68
    invoke-virtual {p0, v1, p2, p1}, Ljava/security/MessageDigest;->digest([BII)I

    .line 69
    .line 70
    .line 71
    const/16 p0, 0x8

    .line 72
    .line 73
    invoke-static {p4, p2, v1, p1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    return-object v1

    .line 77
    :catch_0
    move-exception p0

    .line 78
    sget p1, LYb/f;->b:I

    .line 79
    .line 80
    if-lez p1, :cond_0

    .line 81
    .line 82
    sget-object p1, LXb/v;->k:LYb/f;

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 85
    .line 86
    .line 87
    :cond_0
    const/4 p0, 0x0

    .line 88
    return-object p0
.end method

.method public static f([B[B[B)[B
    .locals 2

    .line 1
    array-length v0, p2

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, p1, p2, v1, v0}, LXb/v;->b([B[B[BII)[B

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static g([B[B[B)[B
    .locals 4

    .line 1
    const-string v0, "MD5"

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    new-array v2, v1, [B

    .line 6
    .line 7
    :try_start_0
    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {v3, p2, p1, v1}, Ljava/security/MessageDigest;->update([BII)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/security/MessageDigest;->digest()[B

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-static {p2, p1, v2, p1, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    const/16 p2, 0x15

    .line 26
    .line 27
    new-array p2, p2, [B

    .line 28
    .line 29
    const/16 v0, 0x10

    .line 30
    .line 31
    invoke-static {p0, p1, p2, p1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 32
    .line 33
    .line 34
    const/16 p0, 0x18

    .line 35
    .line 36
    new-array p0, p0, [B

    .line 37
    .line 38
    invoke-static {p2, v2, p0}, LXb/v;->a([B[B[B)V

    .line 39
    .line 40
    .line 41
    return-object p0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    sget p1, LYb/f;->b:I

    .line 44
    .line 45
    if-lez p1, :cond_0

    .line 46
    .line 47
    sget-object p1, LXb/v;->k:LYb/f;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 50
    .line 51
    .line 52
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 53
    .line 54
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public static h(Ljava/lang/String;[B)[B
    .locals 4

    .line 1
    const/16 v0, 0x15

    .line 2
    .line 3
    new-array v0, v0, [B

    .line 4
    .line 5
    const/16 v1, 0x18

    .line 6
    .line 7
    new-array v1, v1, [B

    .line 8
    .line 9
    :try_start_0
    const-string v2, "UTF-16LE"

    .line 10
    .line 11
    invoke-virtual {p0, v2}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 12
    .line 13
    .line 14
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p0

    .line 17
    sget v2, LYb/f;->b:I

    .line 18
    .line 19
    if-lez v2, :cond_0

    .line 20
    .line 21
    sget-object v2, LXb/v;->k:LYb/f;

    .line 22
    .line 23
    invoke-virtual {p0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    :goto_0
    new-instance v2, LYb/g;

    .line 28
    .line 29
    invoke-direct {v2}, LYb/g;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 33
    .line 34
    .line 35
    const/4 p0, 0x0

    .line 36
    const/16 v3, 0x10

    .line 37
    .line 38
    :try_start_1
    invoke-virtual {v2, v0, p0, v3}, Ljava/security/MessageDigest;->digest([BII)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :catch_1
    move-exception p0

    .line 43
    sget v2, LYb/f;->b:I

    .line 44
    .line 45
    if-lez v2, :cond_1

    .line 46
    .line 47
    sget-object v2, LXb/v;->k:LYb/f;

    .line 48
    .line 49
    invoke-virtual {p0, v2}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_1
    invoke-static {v0, p1, v1}, LXb/v;->a([B[B[B)V

    .line 53
    .line 54
    .line 55
    return-object v1
.end method

.method public static i([B[B[BJ[B)[B
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p5, :cond_0

    .line 3
    .line 4
    array-length v1, p5

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v1, 0x0

    .line 7
    :goto_0
    add-int/lit8 v2, v1, 0x1c

    .line 8
    .line 9
    add-int/lit8 v3, v1, 0x20

    .line 10
    .line 11
    new-array v4, v3, [B

    .line 12
    .line 13
    const/16 v5, 0x101

    .line 14
    .line 15
    invoke-static {v5, v4, v0}, LYb/c;->v(I[BI)I

    .line 16
    .line 17
    .line 18
    const/4 v5, 0x4

    .line 19
    invoke-static {v0, v4, v5}, LYb/c;->v(I[BI)I

    .line 20
    .line 21
    .line 22
    const/16 v5, 0x8

    .line 23
    .line 24
    invoke-static {p3, p4, v4, v5}, LYb/c;->x(J[BI)I

    .line 25
    .line 26
    .line 27
    const/16 p3, 0x10

    .line 28
    .line 29
    invoke-static {p2, v0, v4, p3, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    const/16 p2, 0x18

    .line 33
    .line 34
    invoke-static {v0, v4, p2}, LYb/c;->v(I[BI)I

    .line 35
    .line 36
    .line 37
    if-eqz p5, :cond_1

    .line 38
    .line 39
    const/16 p2, 0x1c

    .line 40
    .line 41
    invoke-static {p5, v0, v4, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-static {v0, v4, v2}, LYb/c;->v(I[BI)I

    .line 45
    .line 46
    .line 47
    invoke-static {p0, p1, v4, v0, v3}, LXb/v;->b([B[B[BII)[B

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0
.end method

.method public static k(Ljava/lang/String;[B)[B
    .locals 5

    .line 1
    const/16 v0, 0xe

    .line 2
    .line 3
    new-array v1, v0, [B

    .line 4
    .line 5
    const/16 v2, 0x15

    .line 6
    .line 7
    new-array v2, v2, [B

    .line 8
    .line 9
    const/16 v3, 0x18

    .line 10
    .line 11
    new-array v3, v3, [B

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object v4, LXb/h0;->c6:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p0, v4}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 20
    .line 21
    .line 22
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    array-length v4, p0

    .line 24
    if-le v4, v0, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v0, v4

    .line 28
    :goto_0
    const/4 v4, 0x0

    .line 29
    invoke-static {p0, v4, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    sget-object p0, LXb/v;->l:[B

    .line 33
    .line 34
    invoke-static {v1, p0, v2}, LXb/v;->a([B[B[B)V

    .line 35
    .line 36
    .line 37
    invoke-static {v2, p1, v3}, LXb/v;->a([B[B[B)V

    .line 38
    .line 39
    .line 40
    return-object v3

    .line 41
    :catch_0
    move-exception p0

    .line 42
    new-instance p1, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    const-string v0, "Try setting jcifs.encoding=US-ASCII"

    .line 45
    .line 46
    invoke-direct {p1, v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public static q()V
    .locals 2

    .line 1
    sget-object v0, LXb/v;->m:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "jcifs.smb.client.domain"

    .line 7
    .line 8
    const-string v1, "?"

    .line 9
    .line 10
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LXb/v;->m:Ljava/lang/String;

    .line 15
    .line 16
    const-string v0, "jcifs.smb.client.username"

    .line 17
    .line 18
    const-string v1, "GUEST"

    .line 19
    .line 20
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LXb/v;->n:Ljava/lang/String;

    .line 25
    .line 26
    const-string v0, "jcifs.smb.client.password"

    .line 27
    .line 28
    const-string v1, ""

    .line 29
    .line 30
    invoke-static {v0, v1}, LPb/a;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, LXb/v;->o:Ljava/lang/String;

    .line 35
    .line 36
    return-void
.end method

.method public static r(Ljava/lang/String;)[B
    .locals 2

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    :try_start_0
    new-instance v0, LYb/g;

    .line 4
    .line 5
    invoke-direct {v0}, LYb/g;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v1, "UTF-16LE"

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {v0, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    .line 18
    .line 19
    .line 20
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-object p0

    .line 22
    :catch_0
    move-exception p0

    .line 23
    new-instance v0, Ljava/lang/RuntimeException;

    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw v0

    .line 33
    :cond_0
    new-instance p0, Ljava/lang/RuntimeException;

    .line 34
    .line 35
    const-string v0, "Password parameter is required"

    .line 36
    .line 37
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
.end method

.method public static s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[B
    .locals 2

    .line 1
    const-string v0, "UTF-16LE"

    .line 2
    .line 3
    :try_start_0
    new-instance v1, LYb/g;

    .line 4
    .line 5
    invoke-direct {v1}, LYb/g;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {v1, p2}, Ljava/security/MessageDigest;->update([B)V

    .line 13
    .line 14
    .line 15
    new-instance p2, LYb/d;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-direct {p2, v1}, LYb/d;-><init>([B)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p2, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-virtual {p2, p0}, Ljava/security/MessageDigest;->update([B)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/security/MessageDigest;->digest()[B

    .line 43
    .line 44
    .line 45
    move-result-object p0
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    return-object p0

    .line 47
    :catch_0
    move-exception p0

    .line 48
    new-instance p1, Ljava/lang/RuntimeException;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public static t(Ljava/lang/String;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NumberFormatException;,
            Ljava/io/UnsupportedEncodingException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v1, v0, [B

    .line 3
    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    new-array v3, v2, [C

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x0

    .line 17
    const/4 v7, 0x0

    .line 18
    :goto_0
    if-ge v5, v2, :cond_4

    .line 19
    .line 20
    if-eqz v7, :cond_2

    .line 21
    .line 22
    if-eq v7, v0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    add-int/lit8 v7, v5, 0x2

    .line 26
    .line 27
    invoke-virtual {p0, v5, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    const/16 v8, 0x10

    .line 32
    .line 33
    invoke-static {v7, v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    and-int/lit16 v7, v7, 0xff

    .line 38
    .line 39
    int-to-byte v7, v7

    .line 40
    aput-byte v7, v1, v4

    .line 41
    .line 42
    add-int/lit8 v7, v6, 0x1

    .line 43
    .line 44
    new-instance v8, Ljava/lang/String;

    .line 45
    .line 46
    const-string v9, "ASCII"

    .line 47
    .line 48
    invoke-direct {v8, v1, v4, v0, v9}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v8, v4}, Ljava/lang/String;->charAt(I)C

    .line 52
    .line 53
    .line 54
    move-result v8

    .line 55
    aput-char v8, v3, v6

    .line 56
    .line 57
    add-int/lit8 v5, v5, 0x1

    .line 58
    .line 59
    move v6, v7

    .line 60
    const/4 v7, 0x0

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    const/16 v9, 0x25

    .line 67
    .line 68
    if-ne v8, v9, :cond_3

    .line 69
    .line 70
    const/4 v7, 0x1

    .line 71
    goto :goto_1

    .line 72
    :cond_3
    add-int/lit8 v9, v6, 0x1

    .line 73
    .line 74
    aput-char v8, v3, v6

    .line 75
    .line 76
    move v6, v9

    .line 77
    :goto_1
    add-int/2addr v5, v0

    .line 78
    goto :goto_0

    .line 79
    :cond_4
    new-instance p0, Ljava/lang/String;

    .line 80
    .line 81
    invoke-direct {p0, v3, v4, v6}, Ljava/lang/String;-><init>([CII)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method


# virtual methods
.method public c([B)[B
    .locals 4

    .line 1
    iget-boolean v0, p0, LXb/v;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LXb/v;->d:[B

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    sget v0, LXb/v;->i:I

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_3

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, p1}, LXb/v;->k(Ljava/lang/String;[B)[B

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    iget-object v0, p0, LXb/v;->g:[B

    .line 35
    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    const/16 v0, 0x8

    .line 39
    .line 40
    new-array v0, v0, [B

    .line 41
    .line 42
    iput-object v0, p0, LXb/v;->g:[B

    .line 43
    .line 44
    sget-object v1, LXb/v;->j:Ljava/util/Random;

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Ljava/util/Random;->nextBytes([B)V

    .line 47
    .line 48
    .line 49
    :cond_2
    iget-object v0, p0, LXb/v;->a:Ljava/lang/String;

    .line 50
    .line 51
    iget-object v1, p0, LXb/v;->b:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v2, p0, LXb/v;->c:Ljava/lang/String;

    .line 54
    .line 55
    iget-object v3, p0, LXb/v;->g:[B

    .line 56
    .line 57
    invoke-static {v0, v1, v2, p1, v3}, LXb/v;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B)[B

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    return-object p1

    .line 62
    :cond_3
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {v0, p1}, LXb/v;->h(Ljava/lang/String;[B)[B

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_4
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {v0, p1}, LXb/v;->k(Ljava/lang/String;[B)[B

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    return-object p1
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/v;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p1, LXb/v;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    check-cast p1, LXb/v;

    .line 7
    .line 8
    iget-object v0, p1, LXb/v;->a:Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v2, p0, LXb/v;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget-object v0, p1, LXb/v;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v2, p0, LXb/v;->b:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    iget-boolean v0, p0, LXb/v;->f:Z

    .line 45
    .line 46
    const/4 v2, 0x1

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    iget-boolean v3, p1, LXb/v;->f:Z

    .line 50
    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    iget-object v0, p0, LXb/v;->d:[B

    .line 54
    .line 55
    iget-object v3, p1, LXb/v;->d:[B

    .line 56
    .line 57
    invoke-static {v0, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    iget-object v0, p0, LXb/v;->e:[B

    .line 64
    .line 65
    iget-object p1, p1, LXb/v;->e:[B

    .line 66
    .line 67
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([B[B)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_0

    .line 72
    .line 73
    const/4 v1, 0x1

    .line 74
    :cond_0
    return v1

    .line 75
    :cond_1
    if-nez v0, :cond_2

    .line 76
    .line 77
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 78
    .line 79
    iget-object p1, p1, LXb/v;->c:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_2

    .line 86
    .line 87
    return v2

    .line 88
    :cond_2
    return v1
.end method

.method public getName()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, LXb/v;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LXb/v;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "?"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object v1, p0, LXb/v;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v1, "\\"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, LXb/v;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, LXb/v;->b:Ljava/lang/String;

    .line 45
    .line 46
    :goto_0
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LXb/v;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public l([B)[B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    sget v0, LXb/v;->i:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_1

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    if-eq v0, p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x4

    .line 15
    if-eq v0, p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x5

    .line 18
    if-eq v0, p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p1, LXb/i0;

    .line 23
    .line 24
    const-string v0, "NTLMv2 requires extended security (jcifs.smb.client.useExtendedSecurity must be true if jcifs.smb.lmCompatibility >= 3)"

    .line 25
    .line 26
    invoke-direct {p1, v0}, LXb/i0;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1

    .line 30
    :cond_1
    const/16 v0, 0x28

    .line 31
    .line 32
    new-array v0, v0, [B

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {p0, p1, v0, v1}, LXb/v;->n([B[BI)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1}, LXb/v;->m([B)[B

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/16 v2, 0x10

    .line 43
    .line 44
    const/16 v3, 0x18

    .line 45
    .line 46
    invoke-static {p1, v1, v0, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 47
    .line 48
    .line 49
    return-object v0
.end method

.method public m([B)[B
    .locals 2

    .line 1
    iget-boolean v0, p0, LXb/v;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LXb/v;->e:[B

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    sget v0, LXb/v;->i:I

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x3

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    if-eq v0, v1, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    if-eq v0, v1, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, p1}, LXb/v;->h(Ljava/lang/String;[B)[B

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    new-array p1, p1, [B

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    iget-object v0, p0, LXb/v;->c:Ljava/lang/String;

    .line 39
    .line 40
    invoke-static {v0, p1}, LXb/v;->h(Ljava/lang/String;[B)[B

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    return-object p1
.end method

.method public n([B[BI)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LXb/i0;
        }
    .end annotation

    .line 1
    const-string v0, "UTF-16LE"

    .line 2
    .line 3
    iget-boolean v1, p0, LXb/v;->f:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    new-instance v1, LYb/g;

    .line 9
    .line 10
    invoke-direct {v1}, LYb/g;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, LXb/v;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, Ljava/security/MessageDigest;->update([B)V

    .line 20
    .line 21
    .line 22
    sget v2, LXb/v;->i:I

    .line 23
    .line 24
    const/16 v3, 0x10

    .line 25
    .line 26
    if-eqz v2, :cond_3

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    if-eq v2, v4, :cond_3

    .line 30
    .line 31
    const/4 v4, 0x2

    .line 32
    if-eq v2, v4, :cond_3

    .line 33
    .line 34
    const/4 v4, 0x3

    .line 35
    if-eq v2, v4, :cond_1

    .line 36
    .line 37
    const/4 v4, 0x4

    .line 38
    if-eq v2, v4, :cond_1

    .line 39
    .line 40
    const/4 v4, 0x5

    .line 41
    if-eq v2, v4, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v1, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, p2, p3, v3}, Ljava/security/MessageDigest;->digest([BII)I

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :catch_0
    move-exception p1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    iget-object v2, p0, LXb/v;->g:[B

    .line 57
    .line 58
    if-nez v2, :cond_2

    .line 59
    .line 60
    const/16 v2, 0x8

    .line 61
    .line 62
    new-array v2, v2, [B

    .line 63
    .line 64
    iput-object v2, p0, LXb/v;->g:[B

    .line 65
    .line 66
    sget-object v4, LXb/v;->j:Ljava/util/Random;

    .line 67
    .line 68
    invoke-virtual {v4, v2}, Ljava/util/Random;->nextBytes([B)V

    .line 69
    .line 70
    .line 71
    :cond_2
    new-instance v2, LYb/d;

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-direct {v2, v1}, LYb/d;-><init>([B)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, LXb/v;->b:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v2, v1}, Ljava/security/MessageDigest;->update([B)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, LXb/v;->a:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v1}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v2, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    new-instance v1, LYb/d;

    .line 111
    .line 112
    invoke-direct {v1, v0}, LYb/d;-><init>([B)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, LXb/v;->g:[B

    .line 119
    .line 120
    invoke-virtual {v1, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 121
    .line 122
    .line 123
    new-instance p1, LYb/d;

    .line 124
    .line 125
    invoke-direct {p1, v0}, LYb/d;-><init>([B)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, p2, p3, v3}, Ljava/security/MessageDigest;->digest([BII)I

    .line 136
    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_3
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {v1, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1, p2, p3, v3}, Ljava/security/MessageDigest;->digest([BII)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    .line 148
    .line 149
    :goto_0
    return-void

    .line 150
    :goto_1
    new-instance p2, LXb/i0;

    .line 151
    .line 152
    const-string p3, ""

    .line 153
    .line 154
    invoke-direct {p2, p3, p1}, LXb/i0;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    throw p2
.end method

.method public o([B)[B
    .locals 2

    .line 1
    iget-boolean v0, p0, LXb/v;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    return-object p1

    .line 7
    :cond_0
    const/16 v0, 0x10

    .line 8
    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    :try_start_0
    invoke-virtual {p0, p1, v0, v1}, LXb/v;->n([B[BI)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception p1

    .line 17
    sget v1, LYb/f;->b:I

    .line 18
    .line 19
    if-lez v1, :cond_1

    .line 20
    .line 21
    sget-object v1, LXb/v;->k:LYb/f;

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintStream;)V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-object v0
.end method

.method public p()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LXb/v;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, LXb/v;->getName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

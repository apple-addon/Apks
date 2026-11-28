.class public Lvb/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llb/i;


# static fields
.field public static final b:Lorg/slf4j/Logger;

.field public static final c:I = 0x30

.field public static final d:I = 0x10


# instance fields
.field public final a:Ljavax/crypto/Mac;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lvb/i;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lvb/i;->b:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>([BI[B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x202

    .line 5
    .line 6
    if-eq p2, v0, :cond_3

    .line 7
    .line 8
    const/16 v0, 0x210

    .line 9
    .line 10
    if-eq p2, v0, :cond_3

    .line 11
    .line 12
    const/16 v0, 0x300

    .line 13
    .line 14
    const-string v1, "AESCMAC"

    .line 15
    .line 16
    if-eq p2, v0, :cond_2

    .line 17
    .line 18
    const/16 v0, 0x302

    .line 19
    .line 20
    if-eq p2, v0, :cond_2

    .line 21
    .line 22
    const/16 v0, 0x311

    .line 23
    .line 24
    if-ne p2, v0, :cond_1

    .line 25
    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    invoke-static {p2, p1, p3}, Lvb/j;->d(I[B[B)[B

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, LNb/b;->g()Ljava/security/Provider;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-static {v1, p2}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljavax/crypto/Mac;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p2, "Missing preauthIntegrityHash for SMB 3.1"

    .line 44
    .line 45
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p1

    .line 49
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    const-string p2, "Unknown dialect"

    .line 52
    .line 53
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    const/4 p3, 0x0

    .line 58
    new-array p3, p3, [B

    .line 59
    .line 60
    invoke-static {p2, p1, p3}, Lvb/j;->d(I[B[B)[B

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-static {}, LNb/b;->g()Ljava/security/Provider;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-static {v1, p2}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljavax/crypto/Mac;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    const-string p2, "HmacSHA256"

    .line 74
    .line 75
    invoke-static {p2}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    :goto_0
    new-instance p3, Ljavax/crypto/spec/SecretKeySpec;

    .line 80
    .line 81
    const-string v0, "HMAC"

    .line 82
    .line 83
    invoke-direct {p3, p1, v0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, p3}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 87
    .line 88
    .line 89
    iput-object p2, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 90
    .line 91
    return-void
.end method


# virtual methods
.method public declared-synchronized a([BIIILlb/b;)Z
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p4, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 3
    .line 4
    invoke-virtual {p4}, Ljavax/crypto/Mac;->reset()V

    .line 5
    .line 6
    .line 7
    add-int/lit8 p4, p2, 0x10

    .line 8
    .line 9
    invoke-static {p1, p4}, LFb/a;->b([BI)I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    and-int/lit8 p4, p4, 0x8

    .line 14
    .line 15
    const/4 p5, 0x1

    .line 16
    if-nez p4, :cond_0

    .line 17
    .line 18
    sget-object p1, Lvb/i;->b:Lorg/slf4j/Logger;

    .line 19
    .line 20
    const-string p2, "The server did not sign a message we expected to be signed"

    .line 21
    .line 22
    invoke-interface {p1, p2}, Lorg/slf4j/Logger;->error(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    monitor-exit p0

    .line 26
    return p5

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/16 p4, 0x10

    .line 30
    .line 31
    :try_start_1
    new-array v0, p4, [B

    .line 32
    .line 33
    add-int/lit8 v1, p2, 0x30

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {p1, v1, v0, v2, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 37
    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    :goto_0
    if-ge v3, p4, :cond_1

    .line 41
    .line 42
    add-int v4, v1, v3

    .line 43
    .line 44
    aput-byte v2, p1, v4

    .line 45
    .line 46
    add-int/lit8 v3, v3, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget-object v1, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 50
    .line 51
    invoke-virtual {v1, p1, p2, p3}, Ljavax/crypto/Mac;->update([BII)V

    .line 52
    .line 53
    .line 54
    new-array p1, p4, [B

    .line 55
    .line 56
    iget-object p2, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 57
    .line 58
    invoke-virtual {p2}, Ljavax/crypto/Mac;->doFinal()[B

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-static {p2, v2, p1, v2, p4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 63
    .line 64
    .line 65
    invoke-static {v0, p1}, Ljava/security/MessageDigest;->isEqual([B[B)Z

    .line 66
    .line 67
    .line 68
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 69
    if-nez p1, :cond_2

    .line 70
    .line 71
    monitor-exit p0

    .line 72
    return p5

    .line 73
    :cond_2
    monitor-exit p0

    .line 74
    return v2

    .line 75
    :goto_1
    monitor-exit p0

    .line 76
    throw p1
.end method

.method public declared-synchronized b([BIILlb/b;Llb/b;)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object p4, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 3
    .line 4
    invoke-virtual {p4}, Ljavax/crypto/Mac;->reset()V

    .line 5
    .line 6
    .line 7
    add-int/lit8 p4, p2, 0x30

    .line 8
    .line 9
    const/4 p5, 0x0

    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    const/16 v1, 0x10

    .line 12
    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    add-int v1, p4, v0

    .line 16
    .line 17
    aput-byte p5, p1, v1

    .line 18
    .line 19
    add-int/lit8 v0, v0, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    add-int/lit8 v0, p2, 0x10

    .line 25
    .line 26
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    or-int/lit8 v2, v2, 0x8

    .line 31
    .line 32
    int-to-long v2, v2

    .line 33
    invoke-static {v2, v3, p1, v0}, LFb/a;->g(J[BI)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 37
    .line 38
    invoke-virtual {v0, p1, p2, p3}, Ljavax/crypto/Mac;->update([BII)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, Lvb/i;->a:Ljavax/crypto/Mac;

    .line 42
    .line 43
    invoke-virtual {p2}, Ljavax/crypto/Mac;->doFinal()[B

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p2, p5, p1, p4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :goto_1
    monitor-exit p0

    .line 53
    throw p1
.end method

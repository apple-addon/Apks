.class public LLb/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LLb/G;


# static fields
.field public static final i:Lorg/slf4j/Logger;

.field public static j:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;


# instance fields
.field public a:LLb/G;

.field public b:Z

.field public c:Z

.field public d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public f:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

.field public g:Z

.field public h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, LLb/s0;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LLb/s0;->i:Lorg/slf4j/Logger;

    .line 8
    .line 9
    :try_start_0
    new-instance v0, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 10
    .line 11
    const-string v1, "1.3.6.1.5.5.2"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, LLb/s0;->j:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :catch_0
    move-exception v0

    .line 20
    sget-object v1, LLb/s0;->i:Lorg/slf4j/Logger;

    .line 21
    .line 22
    const-string v2, "Failed to initialize OID"

    .line 23
    .line 24
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->error(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public constructor <init>(Ldb/i;LLb/G;)V
    .locals 1

    .line 1
    invoke-interface {p2}, LLb/G;->f()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, LLb/s0;-><init>(Ldb/i;LLb/G;[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)V

    return-void
.end method

.method public constructor <init>(Ldb/i;LLb/G;[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, LLb/s0;->b:Z

    .line 4
    iput-object p2, p0, LLb/s0;->a:LLb/G;

    .line 5
    iput-object p3, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 6
    invoke-interface {p1}, Ldb/i;->e0()Z

    move-result p2

    if-nez p2, :cond_0

    invoke-interface {p1}, Ldb/i;->f0()Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, LLb/s0;->g:Z

    .line 7
    invoke-interface {p1}, Ldb/i;->e0()Z

    move-result p1

    iput-boolean p1, p0, LLb/s0;->h:Z

    return-void
.end method

.method public static m([Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)[B
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "DER"

    .line 7
    .line 8
    invoke-static {v0, v1}, Lorg/bouncycastle/asn1/ASN1OutputStream;->create(Ljava/io/OutputStream;Ljava/lang/String;)Lorg/bouncycastle/asn1/ASN1OutputStream;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lorg/bouncycastle/asn1/DERSequence;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lorg/bouncycastle/asn1/DERSequence;-><init>([Lorg/bouncycastle/asn1/ASN1Encodable;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, v2}, Lorg/bouncycastle/asn1/ASN1OutputStream;->writeObject(Lorg/bouncycastle/asn1/ASN1Primitive;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lorg/bouncycastle/asn1/ASN1OutputStream;->close()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 24
    .line 25
    .line 26
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    return-object p0

    .line 28
    :catch_0
    move-exception p0

    .line 29
    new-instance v0, Ldb/e;

    .line 30
    .line 31
    const-string v1, "Failed to encode mechList"

    .line 32
    .line 33
    invoke-direct {v0, v1, p0}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static p([B)LMb/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LMb/d;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    aget-byte v0, p0, v0

    .line 3
    .line 4
    const/16 v1, -0x5f

    .line 5
    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/16 v1, 0x60

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    new-instance v0, LMb/a;

    .line 13
    .line 14
    invoke-direct {v0, p0}, LMb/a;-><init>([B)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, LMb/d;

    .line 19
    .line 20
    const-string v0, "Invalid token type"

    .line 21
    .line 22
    invoke-direct {p0, v0}, LMb/d;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    new-instance v0, LMb/b;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LMb/b;-><init>([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    :goto_0
    return-object v0

    .line 32
    :catch_0
    new-instance p0, LMb/d;

    .line 33
    .line 34
    const-string v0, "Invalid token"

    .line 35
    .line 36
    invoke-direct {p0, v0}, LMb/d;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p0
.end method

.method public static q([BII)LMb/e;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LMb/d;
        }
    .end annotation

    .line 1
    new-array v0, p2, [B

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    array-length v1, p0

    .line 6
    if-ne v1, p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    invoke-static {p0, p1, v0, v1, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    move-object p0, v0

    .line 14
    :goto_0
    invoke-static {p0}, LLb/s0;->p([B)LMb/e;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/s0;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 8
    .line 9
    invoke-interface {v0}, LLb/G;->a()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public c([B[B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/s0;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, LLb/G;->c([B[B)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ldb/e;

    .line 12
    .line 13
    const-string p2, "Context is not established"

    .line 14
    .line 15
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0}, LLb/G;->d()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public dispose()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0}, LLb/G;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LLb/s0;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 6
    .line 7
    invoke-interface {v0}, LLb/G;->e()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    return v0
.end method

.method public f()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 3
    .line 4
    sget-object v1, LLb/s0;->j:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    return-object v0
.end method

.method public g(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LLb/G;->g(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public getFlags()I
    .locals 1

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0}, LLb/G;->getFlags()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public i()[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0}, LLb/G;->i()[B

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public j([B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/s0;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 6
    .line 7
    invoke-interface {v0, p1}, LLb/G;->j([B)[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance p1, Ldb/e;

    .line 13
    .line 14
    const-string v0, "Context is not established"

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public k([BII)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/s0;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LLb/s0;->r()LMb/e;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LLb/s0;->s([BII)LMb/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    :goto_0
    if-nez p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :cond_1
    invoke-virtual {p1}, LMb/e;->f()[B

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    return-object p1

    .line 25
    :cond_2
    new-instance p1, Ldb/e;

    .line 26
    .line 27
    const-string p2, "Already complete"

    .line 28
    .line 29
    invoke-direct {p1, p2}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1
.end method

.method public final l()[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    invoke-interface {v0}, LLb/G;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return-object v0

    .line 11
    :cond_0
    iget-object v0, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 12
    .line 13
    invoke-static {v0}, LLb/s0;->m([Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)[B

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, LLb/s0;->a:LLb/G;

    .line 18
    .line 19
    invoke-interface {v2, v1}, LLb/G;->j([B)[B

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, LLb/s0;->i:Lorg/slf4j/Logger;

    .line 24
    .line 25
    invoke-interface {v3}, Lorg/slf4j/Logger;->isDebugEnabled()Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    new-instance v4, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string v5, "Out Mech list "

    .line 37
    .line 38
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    .line 56
    .line 57
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 58
    .line 59
    .line 60
    const-string v4, "Out Mech list encoded "

    .line 61
    .line 62
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    .line 81
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    .line 83
    .line 84
    const-string v1, "Out Mech list MIC "

    .line 85
    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-static {v2}, LNb/e;->e([B)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v3, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    return-object v2
.end method

.method public n()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public o()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;
    .locals 1

    .line 1
    iget-object v0, p0, LLb/s0;->f:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r()LMb/e;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    new-array v2, v1, [B

    .line 5
    .line 6
    invoke-interface {v0, v2, v1, v1}, LLb/G;->k([BII)[B

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    new-instance v1, LMb/a;

    .line 11
    .line 12
    iget-object v2, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 13
    .line 14
    iget-object v3, p0, LLb/s0;->a:LLb/G;

    .line 15
    .line 16
    invoke-interface {v3}, LLb/G;->getFlags()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-direct {v1, v2, v3, v0, v4}, LMb/a;-><init>([Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;I[B[B)V

    .line 22
    .line 23
    .line 24
    return-object v1
.end method

.method public final s([BII)LMb/e;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, LLb/s0;->q([BII)LMb/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    instance-of p2, p1, LMb/a;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz p2, :cond_4

    .line 11
    .line 12
    move-object p2, p1

    .line 13
    check-cast p2, LMb/a;

    .line 14
    .line 15
    invoke-virtual {p2}, LMb/a;->i()[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iput-object v2, p0, LLb/s0;->f:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 20
    .line 21
    aget-object v3, v2, p3

    .line 22
    .line 23
    iget-object v4, p0, LLb/s0;->a:LLb/G;

    .line 24
    .line 25
    invoke-interface {v4, v3}, LLb/G;->b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_0

    .line 30
    .line 31
    invoke-virtual {p2}, LMb/e;->b()[B

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    goto/16 :goto_3

    .line 36
    .line 37
    :cond_0
    array-length p2, v2

    .line 38
    const/4 v3, 0x0

    .line 39
    :goto_0
    if-ge v3, p2, :cond_2

    .line 40
    .line 41
    aget-object v4, v2, v3

    .line 42
    .line 43
    iget-object v5, p0, LLb/s0;->a:LLb/G;

    .line 44
    .line 45
    invoke-interface {v5, v4}, LLb/G;->b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    move-object v4, v1

    .line 56
    :goto_1
    if-eqz v4, :cond_3

    .line 57
    .line 58
    move-object p2, v1

    .line 59
    goto :goto_3

    .line 60
    :cond_3
    new-instance p1, LLb/O;

    .line 61
    .line 62
    const-string p2, "Server does advertise any supported mechanism"

    .line 63
    .line 64
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_4
    instance-of p2, p1, LMb/b;

    .line 69
    .line 70
    if-eqz p2, :cond_16

    .line 71
    .line 72
    move-object p2, p1

    .line 73
    check-cast p2, LMb/b;

    .line 74
    .line 75
    iget-boolean v2, p0, LLb/s0;->b:Z

    .line 76
    .line 77
    if-eqz v2, :cond_7

    .line 78
    .line 79
    iget-object v2, p0, LLb/s0;->a:LLb/G;

    .line 80
    .line 81
    invoke-virtual {p2}, LMb/b;->g()Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v2, v3}, LLb/G;->b(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_6

    .line 90
    .line 91
    invoke-virtual {p2}, LMb/b;->g()Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    iput-object v2, p0, LLb/s0;->e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 96
    .line 97
    invoke-virtual {p2}, LMb/b;->h()I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    const/4 v3, 0x3

    .line 102
    if-ne v2, v3, :cond_5

    .line 103
    .line 104
    iput-boolean v0, p0, LLb/s0;->h:Z

    .line 105
    .line 106
    :cond_5
    iput-boolean p3, p0, LLb/s0;->b:Z

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_6
    new-instance p1, LLb/O;

    .line 110
    .line 111
    new-instance p3, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v0, "Server chose an unsupported mechanism "

    .line 117
    .line 118
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p2}, LMb/b;->g()Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p1

    .line 136
    :cond_7
    invoke-virtual {p2}, LMb/b;->g()Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    if-eqz v2, :cond_9

    .line 141
    .line 142
    invoke-virtual {p2}, LMb/b;->g()Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    iget-object v3, p0, LLb/s0;->e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 147
    .line 148
    invoke-virtual {v2, v3}, Lorg/bouncycastle/asn1/ASN1Primitive;->equals(Lorg/bouncycastle/asn1/ASN1Primitive;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_8

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_8
    new-instance p1, LLb/O;

    .line 156
    .line 157
    const-string p2, "Server switched mechanism"

    .line 158
    .line 159
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    throw p1

    .line 163
    :cond_9
    :goto_2
    invoke-virtual {p2}, LMb/e;->b()[B

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    :goto_3
    instance-of v2, p1, LMb/b;

    .line 168
    .line 169
    const/4 v3, -0x1

    .line 170
    if-eqz v2, :cond_c

    .line 171
    .line 172
    iget-object v4, p0, LLb/s0;->a:LLb/G;

    .line 173
    .line 174
    invoke-interface {v4}, LLb/G;->e()Z

    .line 175
    .line 176
    .line 177
    move-result v4

    .line 178
    if-eqz v4, :cond_c

    .line 179
    .line 180
    check-cast p1, LMb/b;

    .line 181
    .line 182
    invoke-virtual {p1}, LMb/b;->h()I

    .line 183
    .line 184
    .line 185
    move-result p2

    .line 186
    if-ne p2, v0, :cond_a

    .line 187
    .line 188
    invoke-virtual {p1}, LMb/e;->b()[B

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    if-nez p2, :cond_a

    .line 193
    .line 194
    invoke-virtual {p1}, LMb/e;->a()[B

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    if-eqz p2, :cond_a

    .line 199
    .line 200
    invoke-virtual {p1}, LMb/e;->a()[B

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    invoke-virtual {p0, p1}, LLb/s0;->u([B)V

    .line 205
    .line 206
    .line 207
    new-instance p1, LMb/b;

    .line 208
    .line 209
    invoke-virtual {p0}, LLb/s0;->l()[B

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    invoke-direct {p1, v3, v1, v1, p2}, LMb/b;-><init>(ILorg/bouncycastle/asn1/ASN1ObjectIdentifier;[B[B)V

    .line 214
    .line 215
    .line 216
    return-object p1

    .line 217
    :cond_a
    invoke-virtual {p1}, LMb/b;->h()I

    .line 218
    .line 219
    .line 220
    move-result p2

    .line 221
    if-nez p2, :cond_b

    .line 222
    .line 223
    invoke-virtual {p1}, LMb/e;->a()[B

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p0, p1}, LLb/s0;->u([B)V

    .line 228
    .line 229
    .line 230
    iput-boolean v0, p0, LLb/s0;->c:Z

    .line 231
    .line 232
    return-object v1

    .line 233
    :cond_b
    new-instance p1, LLb/O;

    .line 234
    .line 235
    const-string p2, "SPNEGO negotiation did not complete"

    .line 236
    .line 237
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    throw p1

    .line 241
    :cond_c
    if-nez p2, :cond_d

    .line 242
    .line 243
    invoke-virtual {p0}, LLb/s0;->r()LMb/e;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    return-object p1

    .line 248
    :cond_d
    iget-object v4, p0, LLb/s0;->a:LLb/G;

    .line 249
    .line 250
    array-length v5, p2

    .line 251
    invoke-interface {v4, p2, p3, v5}, LLb/G;->k([BII)[B

    .line 252
    .line 253
    .line 254
    move-result-object p2

    .line 255
    if-eqz v2, :cond_14

    .line 256
    .line 257
    check-cast p1, LMb/b;

    .line 258
    .line 259
    invoke-virtual {p1}, LMb/b;->h()I

    .line 260
    .line 261
    .line 262
    move-result p3

    .line 263
    if-nez p3, :cond_10

    .line 264
    .line 265
    iget-object p3, p0, LLb/s0;->a:LLb/G;

    .line 266
    .line 267
    invoke-interface {p3}, LLb/G;->e()Z

    .line 268
    .line 269
    .line 270
    move-result p3

    .line 271
    if-eqz p3, :cond_10

    .line 272
    .line 273
    invoke-virtual {p1}, LMb/e;->a()[B

    .line 274
    .line 275
    .line 276
    move-result-object p1

    .line 277
    invoke-virtual {p0, p1}, LLb/s0;->u([B)V

    .line 278
    .line 279
    .line 280
    iget-boolean p1, p0, LLb/s0;->g:Z

    .line 281
    .line 282
    if-eqz p1, :cond_f

    .line 283
    .line 284
    iget-boolean p1, p0, LLb/s0;->h:Z

    .line 285
    .line 286
    if-eqz p1, :cond_e

    .line 287
    .line 288
    goto :goto_4

    .line 289
    :cond_e
    move-object p1, v1

    .line 290
    goto :goto_5

    .line 291
    :cond_f
    :goto_4
    invoke-virtual {p0}, LLb/s0;->l()[B

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    :goto_5
    iput-boolean v0, p0, LLb/s0;->c:Z

    .line 296
    .line 297
    goto :goto_7

    .line 298
    :cond_10
    iget-object p3, p0, LLb/s0;->a:LLb/G;

    .line 299
    .line 300
    invoke-interface {p3}, LLb/G;->a()Z

    .line 301
    .line 302
    .line 303
    move-result p3

    .line 304
    if-eqz p3, :cond_12

    .line 305
    .line 306
    iget-boolean p3, p0, LLb/s0;->g:Z

    .line 307
    .line 308
    if-eqz p3, :cond_11

    .line 309
    .line 310
    iget-boolean p3, p0, LLb/s0;->h:Z

    .line 311
    .line 312
    if-eqz p3, :cond_12

    .line 313
    .line 314
    :cond_11
    invoke-virtual {p0}, LLb/s0;->l()[B

    .line 315
    .line 316
    .line 317
    move-result-object p1

    .line 318
    goto :goto_7

    .line 319
    :cond_12
    invoke-virtual {p1}, LMb/b;->h()I

    .line 320
    .line 321
    .line 322
    move-result p1

    .line 323
    const/4 p3, 0x2

    .line 324
    if-eq p1, p3, :cond_13

    .line 325
    .line 326
    goto :goto_6

    .line 327
    :cond_13
    new-instance p1, LLb/O;

    .line 328
    .line 329
    const-string p2, "SPNEGO mechanism was rejected"

    .line 330
    .line 331
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 332
    .line 333
    .line 334
    throw p1

    .line 335
    :cond_14
    :goto_6
    move-object p1, v1

    .line 336
    :goto_7
    if-nez p2, :cond_15

    .line 337
    .line 338
    iget-object p3, p0, LLb/s0;->a:LLb/G;

    .line 339
    .line 340
    invoke-interface {p3}, LLb/G;->e()Z

    .line 341
    .line 342
    .line 343
    move-result p3

    .line 344
    if-eqz p3, :cond_15

    .line 345
    .line 346
    return-object v1

    .line 347
    :cond_15
    new-instance p3, LMb/b;

    .line 348
    .line 349
    invoke-direct {p3, v3, v1, p2, p1}, LMb/b;-><init>(ILorg/bouncycastle/asn1/ASN1ObjectIdentifier;[B[B)V

    .line 350
    .line 351
    .line 352
    return-object p3

    .line 353
    :cond_16
    new-instance p1, LLb/O;

    .line 354
    .line 355
    const-string p2, "Invalid token"

    .line 356
    .line 357
    invoke-direct {p1, p2}, LLb/O;-><init>(Ljava/lang/String;)V

    .line 358
    .line 359
    .line 360
    throw p1
.end method

.method public t([Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)V
    .locals 0

    .line 1
    iput-object p1, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SPNEGO["

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, LLb/s0;->a:LLb/G;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "]"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final u([B)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, LLb/s0;->g:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 9
    .line 10
    invoke-interface {v0}, LLb/G;->d()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_3

    .line 15
    .line 16
    :cond_1
    iget-boolean v0, p0, LLb/s0;->h:Z

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 21
    .line 22
    iget-object v1, p0, LLb/s0;->e:Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 23
    .line 24
    invoke-interface {v0, v1}, LLb/G;->g(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    new-instance p1, Ldb/e;

    .line 32
    .line 33
    const-string v0, "SPNEGO integrity is required but not available"

    .line 34
    .line 35
    invoke-direct {p1, v0}, Ldb/e;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_3
    :goto_0
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 40
    .line 41
    invoke-interface {v0}, LLb/G;->a()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_6

    .line 46
    .line 47
    if-nez p1, :cond_4

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_4
    :try_start_0
    iget-object v0, p0, LLb/s0;->d:[Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 51
    .line 52
    invoke-static {v0}, LLb/s0;->m([Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;)[B

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    sget-object v2, LLb/s0;->i:Lorg/slf4j/Logger;

    .line 57
    .line 58
    invoke-interface {v2}, Lorg/slf4j/Logger;->isInfoEnabled()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_5

    .line 63
    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    const-string v4, "In Mech list "

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-static {v0}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    const-string v3, "In Mech list encoded "

    .line 94
    .line 95
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-static {v1}, LNb/e;->e([B)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    new-instance v0, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    .line 116
    .line 117
    const-string v3, "In Mech list MIC "

    .line 118
    .line 119
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-static {p1}, LNb/e;->e([B)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    invoke-interface {v2, v0}, Lorg/slf4j/Logger;->debug(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_1

    .line 137
    :catch_0
    move-exception p1

    .line 138
    goto :goto_2

    .line 139
    :cond_5
    :goto_1
    iget-object v0, p0, LLb/s0;->a:LLb/G;

    .line 140
    .line 141
    invoke-interface {v0, v1, p1}, LLb/G;->c([B[B)V
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 142
    .line 143
    .line 144
    return-void

    .line 145
    :goto_2
    new-instance v0, Ldb/e;

    .line 146
    .line 147
    const-string v1, "Failed to verify mechanismListMIC"

    .line 148
    .line 149
    invoke-direct {v0, v1, p1}, Ldb/e;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 150
    .line 151
    .line 152
    throw v0

    .line 153
    :cond_6
    :goto_3
    return-void
.end method

.class public abstract LQ9/j;
.super LQ9/p;
.source "SourceFile"


# direct methods
.method public constructor <init>(LN9/z;Ljava/security/Key;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LQ9/p;-><init>(LN9/z;Ljava/security/Key;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LN9/z;->g()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const-string p2, "SignatureAlgorithm must be a HMAC SHA algorithm."

    .line 9
    .line 10
    invoke-static {p1, p2}, LR9/b;->n(ZLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static f()Ljavax/crypto/SecretKey;
    .locals 1

    .line 1
    sget-object v0, LN9/z;->i:LN9/z;

    .line 2
    .line 3
    invoke-static {v0}, LQ9/j;->g(LN9/z;)Ljavax/crypto/SecretKey;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static g(LN9/z;)Ljavax/crypto/SecretKey;
    .locals 1

    .line 1
    sget-object v0, LQ9/p;->c:Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-static {p0, v0}, LQ9/j;->h(LN9/z;Ljava/security/SecureRandom;)Ljavax/crypto/SecretKey;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static h(LN9/z;Ljava/security/SecureRandom;)Ljavax/crypto/SecretKey;
    .locals 2

    .line 1
    invoke-virtual {p0}, LN9/z;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "SignatureAlgorithm argument must represent an HMAC algorithm."

    .line 6
    .line 7
    invoke-static {v0, v1}, LR9/b;->n(ZLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget-object v0, LQ9/j$a;->a:[I

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    aget v0, v0, v1

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    const/16 v0, 0x40

    .line 25
    .line 26
    new-array v0, v0, [B

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/16 v0, 0x30

    .line 30
    .line 31
    new-array v0, v0, [B

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 v0, 0x20

    .line 35
    .line 36
    new-array v0, v0, [B

    .line 37
    .line 38
    :goto_0
    invoke-virtual {p1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 39
    .line 40
    .line 41
    new-instance p1, Ljavax/crypto/spec/SecretKeySpec;

    .line 42
    .line 43
    invoke-virtual {p0}, LN9/z;->d()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-direct {p1, v0, p0}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-object p1
.end method

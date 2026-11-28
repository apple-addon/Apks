.class public abstract LQ9/e;
.super LQ9/p;
.source "SourceFile"


# static fields
.field public static final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LN9/z;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LQ9/e;->f()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, LQ9/e;->d:Ljava/util/Map;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(LN9/z;Ljava/security/Key;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LQ9/p;-><init>(LN9/z;Ljava/security/Key;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, LN9/z;->f()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const-string p2, "SignatureAlgorithm must be an Elliptic Curve algorithm."

    .line 9
    .line 10
    invoke-static {p1, p2}, LR9/b;->n(ZLjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public static f()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "LN9/z;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LN9/z;->m:LN9/z;

    .line 7
    .line 8
    const-string v2, "secp256r1"

    .line 9
    .line 10
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    sget-object v1, LN9/z;->n:LN9/z;

    .line 14
    .line 15
    const-string v2, "secp384r1"

    .line 16
    .line 17
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object v1, LN9/z;->o:LN9/z;

    .line 21
    .line 22
    const-string v2, "secp521r1"

    .line 23
    .line 24
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    return-object v0
.end method

.method public static g()Ljava/security/KeyPair;
    .locals 1

    .line 1
    sget-object v0, LN9/z;->o:LN9/z;

    .line 2
    .line 3
    invoke-static {v0}, LQ9/e;->h(LN9/z;)Ljava/security/KeyPair;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static h(LN9/z;)Ljava/security/KeyPair;
    .locals 1

    .line 1
    sget-object v0, LQ9/p;->c:Ljava/security/SecureRandom;

    .line 2
    .line 3
    invoke-static {p0, v0}, LQ9/e;->i(LN9/z;Ljava/security/SecureRandom;)Ljava/security/KeyPair;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static i(LN9/z;Ljava/security/SecureRandom;)Ljava/security/KeyPair;
    .locals 2

    .line 1
    const-string v0, "ECDSA"

    .line 2
    .line 3
    const-string v1, "BC"

    .line 4
    .line 5
    invoke-static {v0, v1, p0, p1}, LQ9/e;->j(Ljava/lang/String;Ljava/lang/String;LN9/z;Ljava/security/SecureRandom;)Ljava/security/KeyPair;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static j(Ljava/lang/String;Ljava/lang/String;LN9/z;Ljava/security/SecureRandom;)Ljava/security/KeyPair;
    .locals 2

    .line 1
    const-string v0, "SignatureAlgorithm argument cannot be null."

    .line 2
    .line 3
    invoke-static {p2, v0}, LR9/b;->y(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, LN9/z;->f()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const-string v1, "SignatureAlgorithm argument must represent an Elliptic Curve algorithm."

    .line 11
    .line 12
    invoke-static {v0, v1}, LR9/b;->n(ZLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :try_start_0
    invoke-static {p0, p1}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    sget-object p1, LQ9/e;->d:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {p1}, Lorg/bouncycastle/jce/ECNamedCurveTable;->getParameterSpec(Ljava/lang/String;)Lorg/bouncycastle/jce/spec/ECNamedCurveParameterSpec;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0, p1, p3}, Ljava/security/KeyPairGenerator;->initialize(Ljava/security/spec/AlgorithmParameterSpec;Ljava/security/SecureRandom;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    return-object p0

    .line 39
    :catch_0
    move-exception p0

    .line 40
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    new-instance p2, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    .line 46
    .line 47
    const-string p3, "Unable to generate Elliptic Curve KeyPair: "

    .line 48
    .line 49
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p3

    .line 56
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    invoke-direct {p1, p2, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    throw p1
.end method

.method public static k(LN9/z;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/q;
        }
    .end annotation

    .line 1
    sget-object v0, LQ9/e$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    const/16 p0, 0x84

    .line 19
    .line 20
    return p0

    .line 21
    :cond_0
    new-instance v0, LN9/q;

    .line 22
    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v2, "Unsupported Algorithm: "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-direct {v0, p0}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_1
    const/16 p0, 0x60

    .line 49
    .line 50
    return p0

    .line 51
    :cond_2
    const/16 p0, 0x40

    .line 52
    .line 53
    return p0
.end method

.method public static l([BI)[B
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/q;
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    const-string v2, "Invalid ECDSA signature format"

    .line 5
    .line 6
    if-lt v0, v1, :cond_5

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    aget-byte v0, p0, v0

    .line 10
    .line 11
    const/16 v1, 0x30

    .line 12
    .line 13
    if-ne v0, v1, :cond_5

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    aget-byte v0, p0, v0

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/16 v3, -0x7f

    .line 24
    .line 25
    if-ne v0, v3, :cond_4

    .line 26
    .line 27
    const/4 v0, 0x3

    .line 28
    :goto_0
    add-int/lit8 v3, v0, 0x1

    .line 29
    .line 30
    aget-byte v3, p0, v3

    .line 31
    .line 32
    move v4, v3

    .line 33
    :goto_1
    if-lez v4, :cond_1

    .line 34
    .line 35
    add-int/lit8 v5, v0, 0x2

    .line 36
    .line 37
    add-int/2addr v5, v3

    .line 38
    sub-int/2addr v5, v4

    .line 39
    aget-byte v5, p0, v5

    .line 40
    .line 41
    if-nez v5, :cond_1

    .line 42
    .line 43
    add-int/lit8 v4, v4, -0x1

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    add-int/lit8 v5, v0, 0x2

    .line 47
    .line 48
    add-int/2addr v5, v3

    .line 49
    add-int/lit8 v6, v5, 0x1

    .line 50
    .line 51
    aget-byte v6, p0, v6

    .line 52
    .line 53
    move v7, v6

    .line 54
    :goto_2
    if-lez v7, :cond_2

    .line 55
    .line 56
    add-int/lit8 v8, v5, 0x2

    .line 57
    .line 58
    add-int/2addr v8, v6

    .line 59
    sub-int/2addr v8, v7

    .line 60
    aget-byte v8, p0, v8

    .line 61
    .line 62
    if-nez v8, :cond_2

    .line 63
    .line 64
    add-int/lit8 v7, v7, -0x1

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_2
    invoke-static {v4, v7}, Ljava/lang/Math;->max(II)I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    div-int/2addr p1, v1

    .line 72
    invoke-static {v8, p1}, Ljava/lang/Math;->max(II)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    add-int/lit8 v8, v0, -0x1

    .line 77
    .line 78
    aget-byte v8, p0, v8

    .line 79
    .line 80
    and-int/lit16 v9, v8, 0xff

    .line 81
    .line 82
    array-length v10, p0

    .line 83
    sub-int/2addr v10, v0

    .line 84
    if-ne v9, v10, :cond_3

    .line 85
    .line 86
    and-int/lit16 v8, v8, 0xff

    .line 87
    .line 88
    add-int/lit8 v3, v3, 0x4

    .line 89
    .line 90
    add-int/2addr v3, v6

    .line 91
    if-ne v8, v3, :cond_3

    .line 92
    .line 93
    aget-byte v0, p0, v0

    .line 94
    .line 95
    if-ne v0, v1, :cond_3

    .line 96
    .line 97
    aget-byte v0, p0, v5

    .line 98
    .line 99
    if-ne v0, v1, :cond_3

    .line 100
    .line 101
    mul-int/lit8 v0, p1, 0x2

    .line 102
    .line 103
    new-array v2, v0, [B

    .line 104
    .line 105
    sub-int v3, v5, v4

    .line 106
    .line 107
    sub-int/2addr p1, v4

    .line 108
    invoke-static {p0, v3, v2, p1, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 109
    .line 110
    .line 111
    add-int/2addr v5, v1

    .line 112
    add-int/2addr v5, v6

    .line 113
    sub-int/2addr v5, v7

    .line 114
    sub-int/2addr v0, v7

    .line 115
    invoke-static {p0, v5, v2, v0, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 116
    .line 117
    .line 118
    return-object v2

    .line 119
    :cond_3
    new-instance p0, LN9/q;

    .line 120
    .line 121
    invoke-direct {p0, v2}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_4
    new-instance p0, LN9/q;

    .line 126
    .line 127
    invoke-direct {p0, v2}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw p0

    .line 131
    :cond_5
    new-instance p0, LN9/q;

    .line 132
    .line 133
    invoke-direct {p0, v2}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0
.end method

.method public static m([B)[B
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LN9/q;
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x2

    .line 3
    div-int/2addr v0, v1

    .line 4
    move v2, v0

    .line 5
    :goto_0
    if-lez v2, :cond_0

    .line 6
    .line 7
    sub-int v3, v0, v2

    .line 8
    .line 9
    aget-byte v3, p0, v3

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    add-int/lit8 v2, v2, -0x1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sub-int v3, v0, v2

    .line 17
    .line 18
    aget-byte v4, p0, v3

    .line 19
    .line 20
    if-gez v4, :cond_1

    .line 21
    .line 22
    add-int/lit8 v4, v2, 0x1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v4, v2

    .line 26
    :goto_1
    move v5, v0

    .line 27
    :goto_2
    if-lez v5, :cond_2

    .line 28
    .line 29
    mul-int/lit8 v6, v0, 0x2

    .line 30
    .line 31
    sub-int/2addr v6, v5

    .line 32
    aget-byte v6, p0, v6

    .line 33
    .line 34
    if-nez v6, :cond_2

    .line 35
    .line 36
    add-int/lit8 v5, v5, -0x1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    mul-int/lit8 v0, v0, 0x2

    .line 40
    .line 41
    sub-int/2addr v0, v5

    .line 42
    aget-byte v6, p0, v0

    .line 43
    .line 44
    if-gez v6, :cond_3

    .line 45
    .line 46
    add-int/lit8 v6, v5, 0x1

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move v6, v5

    .line 50
    :goto_3
    add-int/lit8 v7, v4, 0x4

    .line 51
    .line 52
    add-int/2addr v7, v6

    .line 53
    const/16 v8, 0xff

    .line 54
    .line 55
    if-gt v7, v8, :cond_5

    .line 56
    .line 57
    const/16 v8, 0x80

    .line 58
    .line 59
    const/4 v9, 0x1

    .line 60
    if-ge v7, v8, :cond_4

    .line 61
    .line 62
    add-int/lit8 v8, v4, 0x6

    .line 63
    .line 64
    add-int/2addr v8, v6

    .line 65
    new-array v8, v8, [B

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    add-int/lit8 v8, v4, 0x7

    .line 69
    .line 70
    add-int/2addr v8, v6

    .line 71
    new-array v8, v8, [B

    .line 72
    .line 73
    const/16 v10, -0x7f

    .line 74
    .line 75
    aput-byte v10, v8, v9

    .line 76
    .line 77
    const/4 v9, 0x2

    .line 78
    :goto_4
    const/4 v10, 0x0

    .line 79
    const/16 v11, 0x30

    .line 80
    .line 81
    aput-byte v11, v8, v10

    .line 82
    .line 83
    add-int/lit8 v10, v9, 0x1

    .line 84
    .line 85
    int-to-byte v7, v7

    .line 86
    aput-byte v7, v8, v9

    .line 87
    .line 88
    add-int/lit8 v7, v9, 0x2

    .line 89
    .line 90
    aput-byte v1, v8, v10

    .line 91
    .line 92
    add-int/lit8 v9, v9, 0x3

    .line 93
    .line 94
    int-to-byte v10, v4

    .line 95
    aput-byte v10, v8, v7

    .line 96
    .line 97
    add-int/2addr v9, v4

    .line 98
    sub-int v4, v9, v2

    .line 99
    .line 100
    invoke-static {p0, v3, v8, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 101
    .line 102
    .line 103
    add-int/lit8 v2, v9, 0x1

    .line 104
    .line 105
    aput-byte v1, v8, v9

    .line 106
    .line 107
    add-int/2addr v9, v1

    .line 108
    int-to-byte v1, v6

    .line 109
    aput-byte v1, v8, v2

    .line 110
    .line 111
    add-int/2addr v9, v6

    .line 112
    sub-int/2addr v9, v5

    .line 113
    invoke-static {p0, v0, v8, v9, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 114
    .line 115
    .line 116
    return-object v8

    .line 117
    :cond_5
    new-instance p0, LN9/q;

    .line 118
    .line 119
    const-string v0, "Invalid ECDSA signature format"

    .line 120
    .line 121
    invoke-direct {p0, v0}, LN9/q;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    throw p0
.end method

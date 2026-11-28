.class public final Ljg/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lhg/a;


# instance fields
.field public final a:Ljavax/crypto/spec/SecretKeySpec;

.field public final b:[B

.field public final c:[B


# direct methods
.method public constructor <init>([B)V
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
    array-length v0, p1

    .line 5
    invoke-static {v0}, Ljg/s;->a(I)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Ljavax/crypto/spec/SecretKeySpec;

    .line 9
    .line 10
    const-string v1, "AES"

    .line 11
    .line 12
    invoke-direct {v0, p1, v1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Ljg/o;->a:Ljavax/crypto/spec/SecretKeySpec;

    .line 16
    .line 17
    sget-object p1, Ljg/l;->e:Ljg/l;

    .line 18
    .line 19
    const-string v1, "AES/ECB/NoPadding"

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Ljg/l;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Ljavax/crypto/Cipher;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-virtual {p1, v1, v0}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V

    .line 29
    .line 30
    .line 31
    const/16 v0, 0x10

    .line 32
    .line 33
    new-array v0, v0, [B

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->n([B)[B

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Ljg/o;->b:[B

    .line 44
    .line 45
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->n([B)[B

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iput-object p1, p0, Ljg/o;->c:[B

    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public final a(I[B)[B
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-gt p1, v0, :cond_3

    .line 4
    .line 5
    sget-object v1, Ljg/l;->e:Ljg/l;

    .line 6
    .line 7
    const-string v2, "AES/ECB/NoPadding"

    .line 8
    .line 9
    invoke-virtual {v1, v2}, Ljg/l;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljavax/crypto/Cipher;

    .line 14
    .line 15
    iget-object v2, p0, Ljg/o;->a:Ljavax/crypto/spec/SecretKeySpec;

    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {v1, v3, v2}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V

    .line 19
    .line 20
    .line 21
    array-length v2, p2

    .line 22
    int-to-double v4, v2

    .line 23
    const-wide/high16 v6, 0x4030000000000000L    # 16.0

    .line 24
    .line 25
    div-double/2addr v4, v6

    .line 26
    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D

    .line 27
    .line 28
    .line 29
    move-result-wide v4

    .line 30
    double-to-int v2, v4

    .line 31
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    mul-int/lit8 v4, v2, 0x10

    .line 36
    .line 37
    array-length v5, p2

    .line 38
    const/4 v6, 0x0

    .line 39
    if-ne v4, v5, :cond_0

    .line 40
    .line 41
    add-int/lit8 v4, v2, -0x1

    .line 42
    .line 43
    mul-int/2addr v4, v0

    .line 44
    iget-object p0, p0, Ljg/o;->b:[B

    .line 45
    .line 46
    invoke-static {v4, p2, v6, p0, v0}, Ljg/f;->d(I[BI[BI)[B

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    add-int/lit8 v4, v2, -0x1

    .line 52
    .line 53
    mul-int/2addr v4, v0

    .line 54
    array-length v5, p2

    .line 55
    invoke-static {p2, v4, v5}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    array-length v5, v4

    .line 60
    if-ge v5, v0, :cond_2

    .line 61
    .line 62
    invoke-static {v4, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    array-length v4, v4

    .line 67
    const/16 v7, -0x80

    .line 68
    .line 69
    aput-byte v7, v5, v4

    .line 70
    .line 71
    iget-object p0, p0, Ljg/o;->c:[B

    .line 72
    .line 73
    invoke-static {v5, p0}, Ljg/f;->e([B[B)[B

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    :goto_0
    new-array v4, v0, [B

    .line 78
    .line 79
    move v5, v6

    .line 80
    :goto_1
    add-int/lit8 v7, v2, -0x1

    .line 81
    .line 82
    if-ge v5, v7, :cond_1

    .line 83
    .line 84
    mul-int/lit8 v7, v5, 0x10

    .line 85
    .line 86
    invoke-static {v6, v4, v7, p2, v0}, Ljg/f;->d(I[BI[BI)[B

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v1, v4}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 91
    .line 92
    .line 93
    move-result-object v4

    .line 94
    add-int/lit8 v5, v5, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_1
    invoke-static {p0, v4}, Ljg/f;->e([B[B)[B

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {v1, p0}, Ljavax/crypto/Cipher;->doFinal([B)[B

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0

    .line 110
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 111
    .line 112
    const-string p1, "x must be smaller than a block."

    .line 113
    .line 114
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    throw p0

    .line 118
    :cond_3
    new-instance p0, Ljava/security/InvalidAlgorithmParameterException;

    .line 119
    .line 120
    const-string p1, "outputLength too large, max is 16 bytes"

    .line 121
    .line 122
    invoke-direct {p0, p1}, Ljava/security/InvalidAlgorithmParameterException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p0
.end method

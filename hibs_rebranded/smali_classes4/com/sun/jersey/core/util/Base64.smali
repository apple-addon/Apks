.class public final Lcom/sun/jersey/core/util/Base64;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final BASELENGTH:I = 0x100

.field private static final EIGHTBIT:I = 0x8

.field private static final FOURBYTE:I = 0x4

.field private static final LOOKUPLENGTH:I = 0x40

.field private static final PAD:B = 0x3dt

.field private static final SIGN:I = -0x80

.field private static final SIXTEENBIT:I = 0x10

.field private static final TWENTYFOURBITGROUP:I = 0x18

.field static final base64:[I

.field private static base64Alphabet:[B

.field private static lookUpBase64Alphabet:[B


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    const/16 v0, 0x3d

    .line 2
    .line 3
    const/16 v2, 0x33

    .line 4
    .line 5
    const/16 v4, 0x19

    .line 6
    .line 7
    const/16 v5, 0x3f

    .line 8
    .line 9
    const/16 v6, 0x2f

    .line 10
    .line 11
    const/16 v7, 0x3e

    .line 12
    .line 13
    const/16 v8, 0x2b

    .line 14
    .line 15
    const/16 v10, 0x61

    .line 16
    .line 17
    const/16 v11, 0x30

    .line 18
    .line 19
    const/16 v12, 0x41

    .line 20
    .line 21
    const/4 v13, -0x1

    .line 22
    const/16 v14, 0x100

    .line 23
    .line 24
    new-array v15, v14, [B

    .line 25
    .line 26
    sput-object v15, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 27
    .line 28
    const/16 v15, 0x40

    .line 29
    .line 30
    new-array v15, v15, [B

    .line 31
    .line 32
    sput-object v15, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    .line 33
    .line 34
    const/4 v15, 0x0

    .line 35
    const/4 v1, 0x0

    .line 36
    :goto_0
    if-ge v1, v14, :cond_0

    .line 37
    .line 38
    sget-object v16, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 39
    .line 40
    aput-byte v13, v16, v1

    .line 41
    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/16 v1, 0x5a

    .line 46
    .line 47
    :goto_1
    if-lt v1, v12, :cond_1

    .line 48
    .line 49
    sget-object v16, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 50
    .line 51
    add-int/lit8 v3, v1, -0x41

    .line 52
    .line 53
    int-to-byte v3, v3

    .line 54
    aput-byte v3, v16, v1

    .line 55
    .line 56
    add-int/2addr v1, v13

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    const/16 v1, 0x7a

    .line 59
    .line 60
    :goto_2
    if-lt v1, v10, :cond_2

    .line 61
    .line 62
    sget-object v3, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 63
    .line 64
    add-int/lit8 v9, v1, -0x47

    .line 65
    .line 66
    int-to-byte v9, v9

    .line 67
    aput-byte v9, v3, v1

    .line 68
    .line 69
    add-int/2addr v1, v13

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const/16 v9, 0x39

    .line 72
    .line 73
    :goto_3
    if-lt v9, v11, :cond_3

    .line 74
    .line 75
    sget-object v1, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 76
    .line 77
    add-int/lit8 v3, v9, 0x4

    .line 78
    .line 79
    int-to-byte v3, v3

    .line 80
    aput-byte v3, v1, v9

    .line 81
    .line 82
    add-int/2addr v9, v13

    .line 83
    goto :goto_3

    .line 84
    :cond_3
    sget-object v1, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    .line 85
    .line 86
    aput-byte v7, v1, v8

    .line 87
    .line 88
    aput-byte v5, v1, v6

    .line 89
    .line 90
    const/4 v1, 0x0

    .line 91
    :goto_4
    if-gt v1, v4, :cond_4

    .line 92
    .line 93
    sget-object v3, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    .line 94
    .line 95
    add-int/lit8 v9, v1, 0x41

    .line 96
    .line 97
    int-to-byte v9, v9

    .line 98
    aput-byte v9, v3, v1

    .line 99
    .line 100
    add-int/lit8 v1, v1, 0x1

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_4
    const/4 v1, 0x0

    .line 104
    const/16 v3, 0x1a

    .line 105
    .line 106
    :goto_5
    if-gt v3, v2, :cond_5

    .line 107
    .line 108
    sget-object v4, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    .line 109
    .line 110
    add-int/lit8 v9, v1, 0x61

    .line 111
    .line 112
    int-to-byte v9, v9

    .line 113
    aput-byte v9, v4, v3

    .line 114
    .line 115
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    add-int/lit8 v1, v1, 0x1

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_5
    const/16 v1, 0x34

    .line 121
    .line 122
    :goto_6
    if-gt v1, v0, :cond_6

    .line 123
    .line 124
    sget-object v2, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    .line 125
    .line 126
    add-int/lit8 v3, v15, 0x30

    .line 127
    .line 128
    int-to-byte v3, v3

    .line 129
    aput-byte v3, v2, v1

    .line 130
    .line 131
    add-int/lit8 v1, v1, 0x1

    .line 132
    .line 133
    add-int/lit8 v15, v15, 0x1

    .line 134
    .line 135
    goto :goto_6

    .line 136
    :cond_6
    sget-object v0, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    .line 137
    .line 138
    aput-byte v8, v0, v7

    .line 139
    .line 140
    aput-byte v6, v0, v5

    .line 141
    .line 142
    new-array v0, v14, [I

    .line 143
    .line 144
    fill-array-data v0, :array_0

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/sun/jersey/core/util/Base64;->base64:[I

    .line 148
    .line 149
    return-void

    .line 150
    nop

    .line 151
    :array_0
    .array-data 4
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x3e
        0x40
        0x40
        0x40
        0x3f
        0x34
        0x35
        0x36
        0x37
        0x38
        0x39
        0x3a
        0x3b
        0x3c
        0x3d
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x0
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
        0xc
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x14
        0x15
        0x16
        0x17
        0x18
        0x19
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x1a
        0x1b
        0x1c
        0x1d
        0x1e
        0x1f
        0x20
        0x21
        0x22
        0x23
        0x24
        0x25
        0x26
        0x27
        0x28
        0x29
        0x2a
        0x2b
        0x2c
        0x2d
        0x2e
        0x2f
        0x30
        0x31
        0x32
        0x33
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
        0x40
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static base64Decode(Ljava/lang/String;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    array-length v4, p0

    .line 14
    if-ge v1, v4, :cond_2

    .line 15
    .line 16
    sget-object v4, Lcom/sun/jersey/core/util/Base64;->base64:[I

    .line 17
    .line 18
    aget-char v5, p0, v1

    .line 19
    .line 20
    and-int/lit16 v5, v5, 0xff

    .line 21
    .line 22
    aget v4, v4, v5

    .line 23
    .line 24
    const/16 v5, 0x40

    .line 25
    .line 26
    if-lt v4, v5, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    shl-int/lit8 v2, v2, 0x6

    .line 30
    .line 31
    or-int/2addr v2, v4

    .line 32
    add-int/lit8 v4, v3, 0x6

    .line 33
    .line 34
    const/16 v5, 0x8

    .line 35
    .line 36
    if-lt v4, v5, :cond_1

    .line 37
    .line 38
    add-int/lit8 v3, v3, -0x2

    .line 39
    .line 40
    shr-int v4, v2, v3

    .line 41
    .line 42
    and-int/lit16 v4, v4, 0xff

    .line 43
    .line 44
    int-to-char v4, v4

    .line 45
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move v3, v4

    .line 50
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public static decode(Ljava/lang/String;)[B
    .locals 0

    .line 20
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/util/Base64;->decode([B)[B

    move-result-object p0

    return-object p0
.end method

.method public static decode([B)[B
    .locals 10

    .line 1
    array-length v0, p0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    new-array p0, v1, [B

    return-object p0

    .line 2
    :cond_0
    array-length v0, p0

    div-int/lit8 v0, v0, 0x4

    .line 3
    array-length v2, p0

    :cond_1
    add-int/lit8 v3, v2, -0x1

    .line 4
    aget-byte v3, p0, v3

    const/16 v4, 0x3d

    if-ne v3, v4, :cond_2

    add-int/lit8 v2, v2, -0x1

    if-nez v2, :cond_1

    .line 5
    new-array p0, v1, [B

    return-object p0

    :cond_2
    sub-int/2addr v2, v0

    .line 6
    new-array v2, v2, [B

    const/4 v3, 0x0

    :goto_0
    if-ge v1, v0, :cond_6

    mul-int/lit8 v5, v1, 0x4

    add-int/lit8 v6, v5, 0x2

    .line 7
    aget-byte v6, p0, v6

    add-int/lit8 v7, v5, 0x3

    .line 8
    aget-byte v7, p0, v7

    .line 9
    sget-object v8, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    aget-byte v9, p0, v5

    aget-byte v9, v8, v9

    add-int/lit8 v5, v5, 0x1

    .line 10
    aget-byte v5, p0, v5

    aget-byte v5, v8, v5

    if-eq v6, v4, :cond_3

    if-eq v7, v4, :cond_3

    .line 11
    aget-byte v6, v8, v6

    .line 12
    aget-byte v7, v8, v7

    shl-int/lit8 v8, v9, 0x2

    shr-int/lit8 v9, v5, 0x4

    or-int/2addr v8, v9

    int-to-byte v8, v8

    .line 13
    aput-byte v8, v2, v3

    add-int/lit8 v8, v3, 0x1

    and-int/lit8 v5, v5, 0xf

    shl-int/lit8 v5, v5, 0x4

    shr-int/lit8 v9, v6, 0x2

    and-int/lit8 v9, v9, 0xf

    or-int/2addr v5, v9

    int-to-byte v5, v5

    .line 14
    aput-byte v5, v2, v8

    add-int/lit8 v5, v3, 0x2

    shl-int/lit8 v6, v6, 0x6

    or-int/2addr v6, v7

    int-to-byte v6, v6

    .line 15
    aput-byte v6, v2, v5

    goto :goto_1

    :cond_3
    if-ne v6, v4, :cond_4

    shl-int/lit8 v6, v9, 0x2

    shr-int/lit8 v5, v5, 0x4

    or-int/2addr v5, v6

    int-to-byte v5, v5

    .line 16
    aput-byte v5, v2, v3

    goto :goto_1

    :cond_4
    if-ne v7, v4, :cond_5

    .line 17
    aget-byte v6, v8, v6

    shl-int/lit8 v7, v9, 0x2

    shr-int/lit8 v8, v5, 0x4

    or-int/2addr v7, v8

    int-to-byte v7, v7

    .line 18
    aput-byte v7, v2, v3

    add-int/lit8 v7, v3, 0x1

    and-int/lit8 v5, v5, 0xf

    shl-int/lit8 v5, v5, 0x4

    shr-int/lit8 v6, v6, 0x2

    and-int/lit8 v6, v6, 0xf

    or-int/2addr v5, v6

    int-to-byte v5, v5

    .line 19
    aput-byte v5, v2, v7

    :cond_5
    :goto_1
    add-int/lit8 v3, v3, 0x3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_6
    return-object v2
.end method

.method public static encode(Ljava/lang/String;)[B
    .locals 0

    .line 24
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/util/Base64;->encode([B)[B

    move-result-object p0

    return-object p0
.end method

.method public static encode([B)[B
    .locals 13

    .line 1
    array-length v0, p0

    const/16 v1, 0x8

    mul-int/lit8 v0, v0, 0x8

    .line 2
    rem-int/lit8 v2, v0, 0x18

    .line 3
    div-int/lit8 v0, v0, 0x18

    if-eqz v2, :cond_0

    add-int/lit8 v3, v0, 0x1

    mul-int/lit8 v3, v3, 0x4

    .line 4
    new-array v3, v3, [B

    goto :goto_0

    :cond_0
    mul-int/lit8 v3, v0, 0x4

    .line 5
    new-array v3, v3, [B

    :goto_0
    const/4 v4, 0x0

    :goto_1
    if-ge v4, v0, :cond_4

    mul-int/lit8 v5, v4, 0x3

    .line 6
    aget-byte v6, p0, v5

    add-int/lit8 v7, v5, 0x1

    .line 7
    aget-byte v7, p0, v7

    add-int/lit8 v5, v5, 0x2

    .line 8
    aget-byte v5, p0, v5

    and-int/lit8 v8, v7, 0xf

    int-to-byte v8, v8

    and-int/lit8 v9, v6, 0x3

    int-to-byte v9, v9

    mul-int/lit8 v10, v4, 0x4

    and-int/lit8 v11, v6, -0x80

    shr-int/lit8 v6, v6, 0x2

    if-nez v11, :cond_1

    :goto_2
    int-to-byte v6, v6

    goto :goto_3

    :cond_1
    xor-int/lit16 v6, v6, 0xc0

    goto :goto_2

    :goto_3
    and-int/lit8 v11, v7, -0x80

    shr-int/lit8 v7, v7, 0x4

    if-nez v11, :cond_2

    :goto_4
    int-to-byte v7, v7

    goto :goto_5

    :cond_2
    xor-int/lit16 v7, v7, 0xf0

    goto :goto_4

    :goto_5
    and-int/lit8 v11, v5, -0x80

    if-nez v11, :cond_3

    shr-int/lit8 v11, v5, 0x6

    :goto_6
    int-to-byte v11, v11

    goto :goto_7

    :cond_3
    shr-int/lit8 v11, v5, 0x6

    xor-int/lit16 v11, v11, 0xfc

    goto :goto_6

    .line 9
    :goto_7
    sget-object v12, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    aget-byte v6, v12, v6

    aput-byte v6, v3, v10

    add-int/lit8 v6, v10, 0x1

    shl-int/lit8 v9, v9, 0x4

    or-int/2addr v7, v9

    .line 10
    aget-byte v7, v12, v7

    aput-byte v7, v3, v6

    add-int/lit8 v6, v10, 0x2

    shl-int/lit8 v7, v8, 0x2

    or-int/2addr v7, v11

    .line 11
    aget-byte v7, v12, v7

    aput-byte v7, v3, v6

    add-int/lit8 v10, v10, 0x3

    and-int/lit8 v5, v5, 0x3f

    .line 12
    aget-byte v5, v12, v5

    aput-byte v5, v3, v10

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_4
    mul-int/lit8 v0, v4, 0x3

    mul-int/lit8 v4, v4, 0x4

    const/16 v5, 0x3d

    if-ne v2, v1, :cond_6

    .line 13
    aget-byte p0, p0, v0

    and-int/lit8 v0, p0, 0x3

    int-to-byte v0, v0

    and-int/lit8 v1, p0, -0x80

    shr-int/lit8 p0, p0, 0x2

    if-nez v1, :cond_5

    :goto_8
    int-to-byte p0, p0

    goto :goto_9

    :cond_5
    xor-int/lit16 p0, p0, 0xc0

    goto :goto_8

    .line 14
    :goto_9
    sget-object v1, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    aget-byte p0, v1, p0

    aput-byte p0, v3, v4

    add-int/lit8 p0, v4, 0x1

    shl-int/lit8 v0, v0, 0x4

    .line 15
    aget-byte v0, v1, v0

    aput-byte v0, v3, p0

    add-int/lit8 p0, v4, 0x2

    .line 16
    aput-byte v5, v3, p0

    add-int/lit8 v4, v4, 0x3

    .line 17
    aput-byte v5, v3, v4

    goto :goto_e

    :cond_6
    const/16 v1, 0x10

    if-ne v2, v1, :cond_9

    .line 18
    aget-byte v1, p0, v0

    add-int/lit8 v0, v0, 0x1

    .line 19
    aget-byte p0, p0, v0

    and-int/lit8 v0, p0, 0xf

    int-to-byte v0, v0

    and-int/lit8 v2, v1, 0x3

    int-to-byte v2, v2

    and-int/lit8 v6, v1, -0x80

    shr-int/lit8 v1, v1, 0x2

    if-nez v6, :cond_7

    :goto_a
    int-to-byte v1, v1

    goto :goto_b

    :cond_7
    xor-int/lit16 v1, v1, 0xc0

    goto :goto_a

    :goto_b
    and-int/lit8 v6, p0, -0x80

    shr-int/lit8 p0, p0, 0x4

    if-nez v6, :cond_8

    :goto_c
    int-to-byte p0, p0

    goto :goto_d

    :cond_8
    xor-int/lit16 p0, p0, 0xf0

    goto :goto_c

    .line 20
    :goto_d
    sget-object v6, Lcom/sun/jersey/core/util/Base64;->lookUpBase64Alphabet:[B

    aget-byte v1, v6, v1

    aput-byte v1, v3, v4

    add-int/lit8 v1, v4, 0x1

    shl-int/lit8 v2, v2, 0x4

    or-int/2addr p0, v2

    .line 21
    aget-byte p0, v6, p0

    aput-byte p0, v3, v1

    add-int/lit8 p0, v4, 0x2

    shl-int/lit8 v0, v0, 0x2

    .line 22
    aget-byte v0, v6, v0

    aput-byte v0, v3, p0

    add-int/lit8 v4, v4, 0x3

    .line 23
    aput-byte v5, v3, v4

    :cond_9
    :goto_e
    return-object v3
.end method

.method public static isArrayByteBase64([B)Z
    .locals 5

    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return v1

    .line 6
    :cond_0
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    :goto_0
    if-ge v3, v0, :cond_2

    .line 9
    .line 10
    aget-byte v4, p0, v3

    .line 11
    .line 12
    invoke-static {v4}, Lcom/sun/jersey/core/util/Base64;->isBase64(B)Z

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    if-nez v4, :cond_1

    .line 17
    .line 18
    return v2

    .line 19
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    return v1
.end method

.method public static isBase64(B)Z
    .locals 2

    const/16 v0, 0x3d

    if-eq p0, v0, :cond_1

    .line 2
    sget-object v0, Lcom/sun/jersey/core/util/Base64;->base64Alphabet:[B

    and-int/lit8 v1, p0, 0xf

    and-int/lit16 p0, p0, 0xf0

    add-int/2addr v1, p0

    aget-byte p0, v0, v1

    const/4 v0, -0x1

    if-eq p0, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method public static isBase64(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    invoke-static {p0}, Lcom/sun/jersey/core/util/Base64;->isArrayByteBase64([B)Z

    move-result p0

    return p0
.end method

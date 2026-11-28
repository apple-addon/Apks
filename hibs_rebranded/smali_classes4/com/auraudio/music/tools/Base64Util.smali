.class public Lcom/auraudio/music/tools/Base64Util;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final ALPHABET:[C

.field private static toInt:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-string v0, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/tools/Base64Util;->ALPHABET:[C

    .line 8
    .line 9
    const/16 v0, 0x80

    .line 10
    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    sput-object v0, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    sget-object v1, Lcom/auraudio/music/tools/Base64Util;->ALPHABET:[C

    .line 17
    .line 18
    array-length v2, v1

    .line 19
    if-ge v0, v2, :cond_0

    .line 20
    .line 21
    sget-object v2, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 22
    .line 23
    aget-char v1, v1, v0

    .line 24
    .line 25
    aput v0, v2, v1

    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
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

.method public static decode(Ljava/lang/String;)[B
    .locals 10

    .line 1
    const-string v0, "=="

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x2

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v0, "="

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 v0, 0x0

    .line 24
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    mul-int/lit8 v3, v3, 0x3

    .line 29
    .line 30
    div-int/lit8 v3, v3, 0x4

    .line 31
    .line 32
    sub-int/2addr v3, v0

    .line 33
    new-array v0, v3, [B

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    if-ge v1, v5, :cond_4

    .line 41
    .line 42
    sget-object v5, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 43
    .line 44
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    aget v5, v5, v6

    .line 49
    .line 50
    sget-object v6, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 51
    .line 52
    add-int/lit8 v7, v1, 0x1

    .line 53
    .line 54
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    aget v6, v6, v7

    .line 59
    .line 60
    add-int/lit8 v7, v4, 0x1

    .line 61
    .line 62
    shl-int/2addr v5, v2

    .line 63
    shr-int/lit8 v8, v6, 0x4

    .line 64
    .line 65
    or-int/2addr v5, v8

    .line 66
    and-int/lit16 v5, v5, 0xff

    .line 67
    .line 68
    int-to-byte v5, v5

    .line 69
    aput-byte v5, v0, v4

    .line 70
    .line 71
    if-lt v7, v3, :cond_2

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_2
    sget-object v5, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 75
    .line 76
    add-int/lit8 v8, v1, 0x2

    .line 77
    .line 78
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    aget v5, v5, v8

    .line 83
    .line 84
    add-int/lit8 v8, v4, 0x2

    .line 85
    .line 86
    shl-int/lit8 v6, v6, 0x4

    .line 87
    .line 88
    shr-int/lit8 v9, v5, 0x2

    .line 89
    .line 90
    or-int/2addr v6, v9

    .line 91
    and-int/lit16 v6, v6, 0xff

    .line 92
    .line 93
    int-to-byte v6, v6

    .line 94
    aput-byte v6, v0, v7

    .line 95
    .line 96
    if-lt v8, v3, :cond_3

    .line 97
    .line 98
    return-object v0

    .line 99
    :cond_3
    sget-object v6, Lcom/auraudio/music/tools/Base64Util;->toInt:[I

    .line 100
    .line 101
    add-int/lit8 v7, v1, 0x3

    .line 102
    .line 103
    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    .line 104
    .line 105
    .line 106
    move-result v7

    .line 107
    aget v6, v6, v7

    .line 108
    .line 109
    add-int/lit8 v4, v4, 0x3

    .line 110
    .line 111
    shl-int/lit8 v5, v5, 0x6

    .line 112
    .line 113
    or-int/2addr v5, v6

    .line 114
    and-int/lit16 v5, v5, 0xff

    .line 115
    .line 116
    int-to-byte v5, v5

    .line 117
    aput-byte v5, v0, v8

    .line 118
    .line 119
    add-int/lit8 v1, v1, 0x4

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_4
    return-object v0
.end method

.method public static encode([B)Ljava/lang/String;
    .locals 13

    .line 1
    array-length v0, p0

    .line 2
    add-int/lit8 v1, v0, 0x2

    .line 3
    .line 4
    div-int/lit8 v1, v1, 0x3

    .line 5
    .line 6
    mul-int/lit8 v1, v1, 0x4

    .line 7
    .line 8
    new-array v1, v1, [C

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    const/4 v5, 0x2

    .line 14
    if-ge v3, v0, :cond_2

    .line 15
    .line 16
    add-int/lit8 v6, v3, 0x1

    .line 17
    .line 18
    aget-byte v7, p0, v3

    .line 19
    .line 20
    if-ge v6, v0, :cond_0

    .line 21
    .line 22
    add-int/lit8 v3, v3, 0x2

    .line 23
    .line 24
    aget-byte v6, p0, v6

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v3, v6

    .line 28
    const/4 v6, 0x0

    .line 29
    :goto_1
    if-ge v3, v0, :cond_1

    .line 30
    .line 31
    add-int/lit8 v8, v3, 0x1

    .line 32
    .line 33
    aget-byte v3, p0, v3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_1
    move v8, v3

    .line 37
    const/4 v3, 0x0

    .line 38
    :goto_2
    add-int/lit8 v9, v4, 0x1

    .line 39
    .line 40
    sget-object v10, Lcom/auraudio/music/tools/Base64Util;->ALPHABET:[C

    .line 41
    .line 42
    shr-int/lit8 v11, v7, 0x2

    .line 43
    .line 44
    and-int/lit8 v11, v11, 0x3f

    .line 45
    .line 46
    aget-char v11, v10, v11

    .line 47
    .line 48
    aput-char v11, v1, v4

    .line 49
    .line 50
    add-int/lit8 v11, v4, 0x2

    .line 51
    .line 52
    shl-int/lit8 v7, v7, 0x4

    .line 53
    .line 54
    and-int/lit16 v12, v6, 0xff

    .line 55
    .line 56
    shr-int/lit8 v12, v12, 0x4

    .line 57
    .line 58
    or-int/2addr v7, v12

    .line 59
    and-int/lit8 v7, v7, 0x3f

    .line 60
    .line 61
    aget-char v7, v10, v7

    .line 62
    .line 63
    aput-char v7, v1, v9

    .line 64
    .line 65
    add-int/lit8 v7, v4, 0x3

    .line 66
    .line 67
    shl-int/lit8 v5, v6, 0x2

    .line 68
    .line 69
    and-int/lit16 v6, v3, 0xff

    .line 70
    .line 71
    shr-int/lit8 v6, v6, 0x6

    .line 72
    .line 73
    or-int/2addr v5, v6

    .line 74
    and-int/lit8 v5, v5, 0x3f

    .line 75
    .line 76
    aget-char v5, v10, v5

    .line 77
    .line 78
    aput-char v5, v1, v11

    .line 79
    .line 80
    add-int/lit8 v4, v4, 0x4

    .line 81
    .line 82
    and-int/lit8 v3, v3, 0x3f

    .line 83
    .line 84
    aget-char v3, v10, v3

    .line 85
    .line 86
    aput-char v3, v1, v7

    .line 87
    .line 88
    move v3, v8

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    rem-int/lit8 v0, v0, 0x3

    .line 91
    .line 92
    const/16 p0, 0x3d

    .line 93
    .line 94
    const/4 v2, 0x1

    .line 95
    if-eq v0, v2, :cond_3

    .line 96
    .line 97
    if-eq v0, v5, :cond_4

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_3
    add-int/lit8 v4, v4, -0x1

    .line 101
    .line 102
    aput-char p0, v1, v4

    .line 103
    .line 104
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 105
    .line 106
    aput-char p0, v1, v4

    .line 107
    .line 108
    :goto_3
    new-instance p0, Ljava/lang/String;

    .line 109
    .line 110
    invoke-direct {p0, v1}, Ljava/lang/String;-><init>([C)V

    .line 111
    .line 112
    .line 113
    return-object p0
.end method

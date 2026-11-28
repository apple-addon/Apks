.class public Lcom/auraudio/music/smartplayer/utils/Base64;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final ALPHABET:Ljava/lang/String; = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"


# direct methods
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
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    new-array p0, v1, [B

    .line 9
    .line 10
    return-object p0

    .line 11
    :cond_0
    add-int/lit8 v2, v0, -0x2

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/16 v3, 0x3d

    .line 18
    .line 19
    if-ne v2, v3, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    add-int/lit8 v2, v0, -0x1

    .line 24
    .line 25
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v2, v3, :cond_2

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v2, 0x0

    .line 34
    :goto_0
    mul-int/lit8 v3, v0, 0x3

    .line 35
    .line 36
    div-int/lit8 v3, v3, 0x4

    .line 37
    .line 38
    sub-int/2addr v3, v2

    .line 39
    new-array v2, v3, [B

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    :cond_3
    :goto_1
    if-ge v1, v0, :cond_5

    .line 43
    .line 44
    add-int/lit8 v5, v1, 0x1

    .line 45
    .line 46
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 47
    .line 48
    .line 49
    move-result v6

    .line 50
    const-string v7, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 51
    .line 52
    invoke-virtual {v7, v6}, Ljava/lang/String;->indexOf(I)I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    and-int/lit16 v6, v6, 0xff

    .line 57
    .line 58
    shl-int/lit8 v6, v6, 0x12

    .line 59
    .line 60
    add-int/lit8 v8, v1, 0x2

    .line 61
    .line 62
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-virtual {v7, v5}, Ljava/lang/String;->indexOf(I)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    and-int/lit16 v5, v5, 0xff

    .line 71
    .line 72
    shl-int/lit8 v5, v5, 0xc

    .line 73
    .line 74
    or-int/2addr v5, v6

    .line 75
    add-int/lit8 v6, v1, 0x3

    .line 76
    .line 77
    invoke-virtual {p0, v8}, Ljava/lang/String;->charAt(I)C

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    invoke-virtual {v7, v8}, Ljava/lang/String;->indexOf(I)I

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    and-int/lit16 v8, v8, 0xff

    .line 86
    .line 87
    shl-int/lit8 v8, v8, 0x6

    .line 88
    .line 89
    or-int/2addr v5, v8

    .line 90
    add-int/lit8 v1, v1, 0x4

    .line 91
    .line 92
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    invoke-virtual {v7, v6}, Ljava/lang/String;->indexOf(I)I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    and-int/lit16 v6, v6, 0xff

    .line 101
    .line 102
    or-int/2addr v5, v6

    .line 103
    add-int/lit8 v6, v4, 0x1

    .line 104
    .line 105
    ushr-int/lit8 v7, v5, 0x10

    .line 106
    .line 107
    int-to-byte v7, v7

    .line 108
    aput-byte v7, v2, v4

    .line 109
    .line 110
    if-ge v6, v3, :cond_4

    .line 111
    .line 112
    add-int/lit8 v4, v4, 0x2

    .line 113
    .line 114
    ushr-int/lit8 v7, v5, 0x8

    .line 115
    .line 116
    and-int/lit16 v7, v7, 0xff

    .line 117
    .line 118
    int-to-byte v7, v7

    .line 119
    aput-byte v7, v2, v6

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_4
    move v4, v6

    .line 123
    :goto_2
    if-ge v4, v3, :cond_3

    .line 124
    .line 125
    add-int/lit8 v6, v4, 0x1

    .line 126
    .line 127
    and-int/lit16 v5, v5, 0xff

    .line 128
    .line 129
    int-to-byte v5, v5

    .line 130
    aput-byte v5, v2, v4

    .line 131
    .line 132
    move v4, v6

    .line 133
    goto :goto_1

    .line 134
    :cond_5
    return-object v2
.end method

.method public static encode([B)Ljava/lang/String;
    .locals 8

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    const-string p0, ""

    .line 5
    .line 6
    return-object p0

    .line 7
    :cond_0
    new-instance v1, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    int-to-double v2, v0

    .line 10
    const-wide/high16 v4, 0x4008000000000000L    # 3.0

    .line 11
    .line 12
    div-double/2addr v2, v4

    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 14
    .line 15
    .line 16
    move-result-wide v2

    .line 17
    double-to-int v2, v2

    .line 18
    mul-int/lit8 v2, v2, 0x4

    .line 19
    .line 20
    invoke-direct {v1, v2}, Ljava/lang/StringBuffer;-><init>(I)V

    .line 21
    .line 22
    .line 23
    rem-int/lit8 v2, v0, 0x3

    .line 24
    .line 25
    sub-int/2addr v0, v2

    .line 26
    const/4 v3, 0x0

    .line 27
    :goto_0
    const-string v4, "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/"

    .line 28
    .line 29
    if-ge v3, v0, :cond_1

    .line 30
    .line 31
    add-int/lit8 v5, v3, 0x1

    .line 32
    .line 33
    aget-byte v6, p0, v3

    .line 34
    .line 35
    and-int/lit16 v6, v6, 0xff

    .line 36
    .line 37
    shl-int/lit8 v6, v6, 0x10

    .line 38
    .line 39
    add-int/lit8 v7, v3, 0x2

    .line 40
    .line 41
    aget-byte v5, p0, v5

    .line 42
    .line 43
    and-int/lit16 v5, v5, 0xff

    .line 44
    .line 45
    shl-int/lit8 v5, v5, 0x8

    .line 46
    .line 47
    or-int/2addr v5, v6

    .line 48
    add-int/lit8 v3, v3, 0x3

    .line 49
    .line 50
    aget-byte v6, p0, v7

    .line 51
    .line 52
    and-int/lit16 v6, v6, 0xff

    .line 53
    .line 54
    or-int/2addr v5, v6

    .line 55
    ushr-int/lit8 v6, v5, 0x12

    .line 56
    .line 57
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 62
    .line 63
    .line 64
    ushr-int/lit8 v6, v5, 0xc

    .line 65
    .line 66
    and-int/lit8 v6, v6, 0x3f

    .line 67
    .line 68
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 73
    .line 74
    .line 75
    ushr-int/lit8 v6, v5, 0x6

    .line 76
    .line 77
    and-int/lit8 v6, v6, 0x3f

    .line 78
    .line 79
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    invoke-virtual {v1, v6}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 84
    .line 85
    .line 86
    and-int/lit8 v5, v5, 0x3f

    .line 87
    .line 88
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    invoke-virtual {v1, v4}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_1
    if-nez v2, :cond_2

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    return-object p0

    .line 103
    :cond_2
    const/4 v0, 0x1

    .line 104
    if-ne v2, v0, :cond_3

    .line 105
    .line 106
    aget-byte p0, p0, v3

    .line 107
    .line 108
    and-int/lit16 p0, p0, 0xff

    .line 109
    .line 110
    shl-int/lit8 p0, p0, 0x4

    .line 111
    .line 112
    ushr-int/lit8 v0, p0, 0x6

    .line 113
    .line 114
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 119
    .line 120
    .line 121
    and-int/lit8 p0, p0, 0x3f

    .line 122
    .line 123
    invoke-virtual {v4, p0}, Ljava/lang/String;->charAt(I)C

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 128
    .line 129
    .line 130
    const-string p0, "=="

    .line 131
    .line 132
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_3
    add-int/lit8 v0, v3, 0x1

    .line 141
    .line 142
    aget-byte v2, p0, v3

    .line 143
    .line 144
    and-int/lit16 v2, v2, 0xff

    .line 145
    .line 146
    shl-int/lit8 v2, v2, 0x8

    .line 147
    .line 148
    aget-byte p0, p0, v0

    .line 149
    .line 150
    and-int/lit16 p0, p0, 0xff

    .line 151
    .line 152
    or-int/2addr p0, v2

    .line 153
    shl-int/lit8 p0, p0, 0x2

    .line 154
    .line 155
    ushr-int/lit8 v0, p0, 0xc

    .line 156
    .line 157
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 162
    .line 163
    .line 164
    ushr-int/lit8 v0, p0, 0x6

    .line 165
    .line 166
    and-int/lit8 v0, v0, 0x3f

    .line 167
    .line 168
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    invoke-virtual {v1, v0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 173
    .line 174
    .line 175
    and-int/lit8 p0, p0, 0x3f

    .line 176
    .line 177
    invoke-virtual {v4, p0}, Ljava/lang/String;->charAt(I)C

    .line 178
    .line 179
    .line 180
    move-result p0

    .line 181
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(C)Ljava/lang/StringBuffer;

    .line 182
    .line 183
    .line 184
    const-string p0, "="

    .line 185
    .line 186
    invoke-virtual {v1, p0}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object p0

    .line 193
    return-object p0
.end method

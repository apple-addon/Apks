.class public Ll9/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[C

.field public static final b:[B


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/16 v0, 0x40

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    fill-array-data v0, :array_0

    .line 6
    .line 7
    .line 8
    sput-object v0, Ll9/a;->a:[C

    .line 9
    .line 10
    const/16 v0, 0x100

    .line 11
    .line 12
    new-array v0, v0, [B

    .line 13
    .line 14
    sput-object v0, Ll9/a;->b:[B

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    const/16 v2, 0xff

    .line 19
    .line 20
    if-lt v1, v2, :cond_1

    .line 21
    .line 22
    :goto_1
    sget-object v1, Ll9/a;->a:[C

    .line 23
    .line 24
    array-length v2, v1

    .line 25
    if-lt v0, v2, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    sget-object v2, Ll9/a;->b:[B

    .line 29
    .line 30
    aget-char v1, v1, v0

    .line 31
    .line 32
    int-to-byte v3, v0

    .line 33
    aput-byte v3, v2, v1

    .line 34
    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    sget-object v2, Ll9/a;->b:[B

    .line 39
    .line 40
    const/4 v3, -0x1

    .line 41
    aput-byte v3, v2, v1

    .line 42
    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    nop

    .line 47
    :array_0
    .array-data 2
        0x41s
        0x42s
        0x43s
        0x44s
        0x45s
        0x46s
        0x47s
        0x48s
        0x49s
        0x4as
        0x4bs
        0x4cs
        0x4ds
        0x4es
        0x4fs
        0x50s
        0x51s
        0x52s
        0x53s
        0x54s
        0x55s
        0x56s
        0x57s
        0x58s
        0x59s
        0x5as
        0x61s
        0x62s
        0x63s
        0x64s
        0x65s
        0x66s
        0x67s
        0x68s
        0x69s
        0x6as
        0x6bs
        0x6cs
        0x6ds
        0x6es
        0x6fs
        0x70s
        0x71s
        0x72s
        0x73s
        0x74s
        0x75s
        0x76s
        0x77s
        0x78s
        0x79s
        0x7as
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
        0x2bs
        0x2cs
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

.method public static a([CILjava/text/CharacterIterator;)I
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, -0x1

    .line 3
    :goto_0
    const/4 v2, -0x1

    .line 4
    :goto_1
    invoke-interface {p2}, Ljava/text/CharacterIterator;->next()C

    .line 5
    .line 6
    .line 7
    move-result v3

    .line 8
    int-to-byte v3, v3

    .line 9
    if-ne v3, v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_5

    .line 12
    .line 13
    :cond_0
    const/16 v4, 0x2d

    .line 14
    .line 15
    if-ne v3, v4, :cond_1

    .line 16
    .line 17
    if-eqz v0, :cond_a

    .line 18
    .line 19
    add-int/lit8 p2, p1, 0x1

    .line 20
    .line 21
    const/16 v0, 0x26

    .line 22
    .line 23
    aput-char v0, p0, p1

    .line 24
    .line 25
    move p1, p2

    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_1
    invoke-interface {p2}, Ljava/text/CharacterIterator;->next()C

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    int-to-byte v0, v0

    .line 33
    if-eq v0, v1, :cond_a

    .line 34
    .line 35
    if-ne v0, v4, :cond_2

    .line 36
    .line 37
    goto/16 :goto_5

    .line 38
    .line 39
    :cond_2
    sget-object v5, Ll9/a;->b:[B

    .line 40
    .line 41
    and-int/lit16 v3, v3, 0xff

    .line 42
    .line 43
    aget-byte v3, v5, v3

    .line 44
    .line 45
    and-int/lit16 v0, v0, 0xff

    .line 46
    .line 47
    aget-byte v0, v5, v0

    .line 48
    .line 49
    shl-int/lit8 v3, v3, 0x2

    .line 50
    .line 51
    and-int/lit16 v3, v3, 0xfc

    .line 52
    .line 53
    ushr-int/lit8 v6, v0, 0x4

    .line 54
    .line 55
    and-int/lit8 v6, v6, 0x3

    .line 56
    .line 57
    or-int/2addr v3, v6

    .line 58
    int-to-byte v3, v3

    .line 59
    if-eq v2, v1, :cond_3

    .line 60
    .line 61
    add-int/lit8 v6, p1, 0x1

    .line 62
    .line 63
    shl-int/lit8 v2, v2, 0x8

    .line 64
    .line 65
    and-int/lit16 v3, v3, 0xff

    .line 66
    .line 67
    or-int/2addr v2, v3

    .line 68
    int-to-char v2, v2

    .line 69
    aput-char v2, p0, p1

    .line 70
    .line 71
    move p1, v6

    .line 72
    const/4 v2, -0x1

    .line 73
    goto :goto_2

    .line 74
    :cond_3
    and-int/lit16 v2, v3, 0xff

    .line 75
    .line 76
    :goto_2
    invoke-interface {p2}, Ljava/text/CharacterIterator;->next()C

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    int-to-byte v3, v3

    .line 81
    const/16 v6, 0x3d

    .line 82
    .line 83
    const/4 v7, 0x0

    .line 84
    if-ne v3, v6, :cond_4

    .line 85
    .line 86
    :goto_3
    const/4 v0, 0x0

    .line 87
    goto :goto_1

    .line 88
    :cond_4
    if-eq v3, v1, :cond_a

    .line 89
    .line 90
    if-ne v3, v4, :cond_5

    .line 91
    .line 92
    goto :goto_5

    .line 93
    :cond_5
    and-int/lit16 v3, v3, 0xff

    .line 94
    .line 95
    aget-byte v3, v5, v3

    .line 96
    .line 97
    shl-int/lit8 v0, v0, 0x4

    .line 98
    .line 99
    and-int/lit16 v0, v0, 0xf0

    .line 100
    .line 101
    ushr-int/lit8 v8, v3, 0x2

    .line 102
    .line 103
    and-int/lit8 v8, v8, 0xf

    .line 104
    .line 105
    or-int/2addr v0, v8

    .line 106
    int-to-byte v0, v0

    .line 107
    if-eq v2, v1, :cond_6

    .line 108
    .line 109
    add-int/lit8 v8, p1, 0x1

    .line 110
    .line 111
    shl-int/lit8 v2, v2, 0x8

    .line 112
    .line 113
    and-int/lit16 v0, v0, 0xff

    .line 114
    .line 115
    or-int/2addr v0, v2

    .line 116
    int-to-char v0, v0

    .line 117
    aput-char v0, p0, p1

    .line 118
    .line 119
    move p1, v8

    .line 120
    const/4 v2, -0x1

    .line 121
    goto :goto_4

    .line 122
    :cond_6
    and-int/lit16 v0, v0, 0xff

    .line 123
    .line 124
    move v2, v0

    .line 125
    :goto_4
    invoke-interface {p2}, Ljava/text/CharacterIterator;->next()C

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    int-to-byte v0, v0

    .line 130
    if-ne v0, v6, :cond_7

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_7
    if-eq v0, v1, :cond_a

    .line 134
    .line 135
    if-ne v0, v4, :cond_8

    .line 136
    .line 137
    goto :goto_5

    .line 138
    :cond_8
    and-int/lit16 v0, v0, 0xff

    .line 139
    .line 140
    aget-byte v0, v5, v0

    .line 141
    .line 142
    shl-int/lit8 v3, v3, 0x6

    .line 143
    .line 144
    and-int/lit16 v3, v3, 0xc0

    .line 145
    .line 146
    and-int/lit8 v0, v0, 0x3f

    .line 147
    .line 148
    or-int/2addr v0, v3

    .line 149
    int-to-byte v0, v0

    .line 150
    if-eq v2, v1, :cond_9

    .line 151
    .line 152
    shl-int/lit8 v2, v2, 0x8

    .line 153
    .line 154
    and-int/lit16 v0, v0, 0xff

    .line 155
    .line 156
    or-int/2addr v0, v2

    .line 157
    int-to-char v0, v0

    .line 158
    add-int/lit8 v2, p1, 0x1

    .line 159
    .line 160
    aput-char v0, p0, p1

    .line 161
    .line 162
    move p1, v2

    .line 163
    const/4 v0, 0x0

    .line 164
    goto/16 :goto_0

    .line 165
    .line 166
    :cond_9
    and-int/lit16 v2, v0, 0xff

    .line 167
    .line 168
    goto :goto_3

    .line 169
    :cond_a
    :goto_5
    return p1
.end method

.method public static b(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    new-array v0, v0, [C

    .line 15
    .line 16
    new-instance v1, Ljava/text/StringCharacterIterator;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Ljava/text/StringCharacterIterator;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/text/StringCharacterIterator;->first()C

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    :goto_0
    const v6, 0xffff

    .line 29
    .line 30
    .line 31
    if-ne v2, v6, :cond_2

    .line 32
    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    new-instance p0, Ljava/lang/String;

    .line 36
    .line 37
    invoke-direct {p0, v0, v3, v5}, Ljava/lang/String;-><init>([CII)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object p0

    .line 41
    :cond_2
    const/16 v6, 0x26

    .line 42
    .line 43
    if-ne v2, v6, :cond_3

    .line 44
    .line 45
    invoke-static {v0, v5, v1}, Ll9/a;->a([CILjava/text/CharacterIterator;)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    const/4 v4, 0x1

    .line 50
    move v5, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    add-int/lit8 v6, v5, 0x1

    .line 53
    .line 54
    aput-char v2, v0, v5

    .line 55
    .line 56
    move v5, v6

    .line 57
    :goto_1
    invoke-virtual {v1}, Ljava/text/StringCharacterIterator;->next()C

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    :goto_2
    return-object p0
.end method

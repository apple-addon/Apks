.class public LYb/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J = 0xa9730b66800L

.field public static final b:J = 0x7c25b080L

.field public static final c:I = 0x1

.field public static final d:I = 0x2

.field public static final e:I = 0x3

.field public static final f:I = 0x4

.field public static final g:I = 0x5

.field public static final h:I = 0x6

.field public static final i:I = 0x7

.field public static final j:I = 0x8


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

.method public static a([BI)D
    .locals 0

    .line 1
    invoke-static {p0, p1}, LYb/c;->k([BI)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public static b([BI)D
    .locals 0

    .line 1
    invoke-static {p0, p1}, LYb/c;->l([BI)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 6
    .line 7
    .line 8
    move-result-wide p0

    .line 9
    return-wide p0
.end method

.method public static c([BI)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, LYb/c;->i([BI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static d([BI)F
    .locals 0

    .line 1
    invoke-static {p0, p1}, LYb/c;->j([BI)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static e([BII)Ljava/util/Date;
    .locals 10

    .line 1
    const-wide/32 v0, 0x7c25b080

    .line 2
    .line 3
    .line 4
    const-wide v2, 0xffffffffL

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    const-wide v4, 0xa9730b66800L

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    const-wide/16 v6, 0x2710

    .line 15
    .line 16
    const-wide/16 v8, 0x3e8

    .line 17
    .line 18
    packed-switch p2, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string p1, "Unsupported time encoding"

    .line 24
    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :pswitch_0
    new-instance p2, Ljava/util/Date;

    .line 30
    .line 31
    invoke-static {p0, p1}, LYb/c;->l([BI)J

    .line 32
    .line 33
    .line 34
    move-result-wide p0

    .line 35
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 36
    .line 37
    .line 38
    return-object p2

    .line 39
    :pswitch_1
    new-instance p2, Ljava/util/Date;

    .line 40
    .line 41
    invoke-static {p0, p1}, LYb/c;->k([BI)J

    .line 42
    .line 43
    .line 44
    move-result-wide p0

    .line 45
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :pswitch_2
    invoke-static {p0, p1}, LYb/c;->k([BI)J

    .line 50
    .line 51
    .line 52
    move-result-wide p0

    .line 53
    new-instance p2, Ljava/util/Date;

    .line 54
    .line 55
    div-long/2addr p0, v6

    .line 56
    sub-long/2addr p0, v4

    .line 57
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 58
    .line 59
    .line 60
    return-object p2

    .line 61
    :pswitch_3
    invoke-static {p0, p1}, LYb/c;->l([BI)J

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    new-instance p2, Ljava/util/Date;

    .line 66
    .line 67
    div-long/2addr p0, v6

    .line 68
    sub-long/2addr p0, v4

    .line 69
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 70
    .line 71
    .line 72
    return-object p2

    .line 73
    :pswitch_4
    new-instance p2, Ljava/util/Date;

    .line 74
    .line 75
    invoke-static {p0, p1}, LYb/c;->j([BI)I

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    int-to-long p0, p0

    .line 80
    and-long/2addr p0, v2

    .line 81
    sub-long/2addr p0, v0

    .line 82
    mul-long p0, p0, v8

    .line 83
    .line 84
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 85
    .line 86
    .line 87
    return-object p2

    .line 88
    :pswitch_5
    new-instance p2, Ljava/util/Date;

    .line 89
    .line 90
    invoke-static {p0, p1}, LYb/c;->i([BI)I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    int-to-long p0, p0

    .line 95
    and-long/2addr p0, v2

    .line 96
    sub-long/2addr p0, v0

    .line 97
    mul-long p0, p0, v8

    .line 98
    .line 99
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 100
    .line 101
    .line 102
    return-object p2

    .line 103
    :pswitch_6
    new-instance p2, Ljava/util/Date;

    .line 104
    .line 105
    invoke-static {p0, p1}, LYb/c;->j([BI)I

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    int-to-long p0, p0

    .line 110
    mul-long p0, p0, v8

    .line 111
    .line 112
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 113
    .line 114
    .line 115
    return-object p2

    .line 116
    :pswitch_7
    new-instance p2, Ljava/util/Date;

    .line 117
    .line 118
    invoke-static {p0, p1}, LYb/c;->i([BI)I

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    int-to-long p0, p0

    .line 123
    mul-long p0, p0, v8

    .line 124
    .line 125
    invoke-direct {p2, p0, p1}, Ljava/util/Date;-><init>(J)V

    .line 126
    .line 127
    .line 128
    return-object p2

    .line 129
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static f([BII[C)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    add-int/lit8 v2, p1, 0x1

    .line 4
    .line 5
    if-ge v2, p2, :cond_1

    .line 6
    .line 7
    invoke-static {p0, p1}, LYb/c;->h([BI)S

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-char v2, v2

    .line 12
    aput-char v2, p3, v1

    .line 13
    .line 14
    if-nez v2, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    add-int/lit8 p1, p1, 0x2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    :goto_1
    new-instance p0, Ljava/lang/String;

    .line 23
    .line 24
    invoke-direct {p0, p3, v0, v1}, Ljava/lang/String;-><init>([CII)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public static g([BI)S
    .locals 1

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x8

    .line 6
    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 8
    .line 9
    aget-byte p0, p0, p1

    .line 10
    .line 11
    and-int/lit16 p0, p0, 0xff

    .line 12
    .line 13
    or-int/2addr p0, v0

    .line 14
    int-to-short p0, p0

    .line 15
    return p0
.end method

.method public static h([BI)S
    .locals 1

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    aget-byte p0, p0, p1

    .line 8
    .line 9
    and-int/lit16 p0, p0, 0xff

    .line 10
    .line 11
    shl-int/lit8 p0, p0, 0x8

    .line 12
    .line 13
    or-int/2addr p0, v0

    .line 14
    int-to-short p0, p0

    .line 15
    return p0
.end method

.method public static i([BI)I
    .locals 2

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    shl-int/lit8 v0, v0, 0x18

    .line 6
    .line 7
    add-int/lit8 v1, p1, 0x1

    .line 8
    .line 9
    aget-byte v1, p0, v1

    .line 10
    .line 11
    and-int/lit16 v1, v1, 0xff

    .line 12
    .line 13
    shl-int/lit8 v1, v1, 0x10

    .line 14
    .line 15
    or-int/2addr v0, v1

    .line 16
    add-int/lit8 v1, p1, 0x2

    .line 17
    .line 18
    aget-byte v1, p0, v1

    .line 19
    .line 20
    and-int/lit16 v1, v1, 0xff

    .line 21
    .line 22
    shl-int/lit8 v1, v1, 0x8

    .line 23
    .line 24
    or-int/2addr v0, v1

    .line 25
    add-int/lit8 p1, p1, 0x3

    .line 26
    .line 27
    aget-byte p0, p0, p1

    .line 28
    .line 29
    and-int/lit16 p0, p0, 0xff

    .line 30
    .line 31
    or-int/2addr p0, v0

    .line 32
    return p0
.end method

.method public static j([BI)I
    .locals 2

    .line 1
    aget-byte v0, p0, p1

    .line 2
    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 4
    .line 5
    add-int/lit8 v1, p1, 0x1

    .line 6
    .line 7
    aget-byte v1, p0, v1

    .line 8
    .line 9
    and-int/lit16 v1, v1, 0xff

    .line 10
    .line 11
    shl-int/lit8 v1, v1, 0x8

    .line 12
    .line 13
    or-int/2addr v0, v1

    .line 14
    add-int/lit8 v1, p1, 0x2

    .line 15
    .line 16
    aget-byte v1, p0, v1

    .line 17
    .line 18
    and-int/lit16 v1, v1, 0xff

    .line 19
    .line 20
    shl-int/lit8 v1, v1, 0x10

    .line 21
    .line 22
    or-int/2addr v0, v1

    .line 23
    add-int/lit8 p1, p1, 0x3

    .line 24
    .line 25
    aget-byte p0, p0, p1

    .line 26
    .line 27
    and-int/lit16 p0, p0, 0xff

    .line 28
    .line 29
    shl-int/lit8 p0, p0, 0x18

    .line 30
    .line 31
    or-int/2addr p0, v0

    .line 32
    return p0
.end method

.method public static k([BI)J
    .locals 5

    .line 1
    invoke-static {p0, p1}, LYb/c;->i([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    const-wide v2, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v0, v2

    .line 12
    const/16 v4, 0x20

    .line 13
    .line 14
    shl-long/2addr v0, v4

    .line 15
    add-int/lit8 p1, p1, 0x4

    .line 16
    .line 17
    invoke-static {p0, p1}, LYb/c;->i([BI)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    int-to-long p0, p0

    .line 22
    and-long/2addr p0, v2

    .line 23
    or-long/2addr p0, v0

    .line 24
    return-wide p0
.end method

.method public static l([BI)J
    .locals 5

    .line 1
    add-int/lit8 v0, p1, 0x4

    .line 2
    .line 3
    invoke-static {p0, v0}, LYb/c;->j([BI)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    const-wide v2, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    and-long/2addr v0, v2

    .line 14
    const/16 v4, 0x20

    .line 15
    .line 16
    shl-long/2addr v0, v4

    .line 17
    invoke-static {p0, p1}, LYb/c;->j([BI)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    int-to-long p0, p0

    .line 22
    and-long/2addr p0, v2

    .line 23
    or-long/2addr p0, v0

    .line 24
    return-wide p0
.end method

.method public static m([BII)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sub-int v0, p2, p1

    .line 2
    .line 3
    new-array v0, v0, [C

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge p1, p2, :cond_8

    .line 8
    .line 9
    add-int/lit8 v3, p1, 0x1

    .line 10
    .line 11
    aget-byte v4, p0, p1

    .line 12
    .line 13
    and-int/lit16 v5, v4, 0xff

    .line 14
    .line 15
    if-eqz v5, :cond_8

    .line 16
    .line 17
    const/16 v6, 0x80

    .line 18
    .line 19
    if-ge v5, v6, :cond_0

    .line 20
    .line 21
    int-to-char p1, v5

    .line 22
    aput-char p1, v0, v2

    .line 23
    .line 24
    move p1, v3

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit16 v5, v4, 0xe0

    .line 27
    .line 28
    const-string v7, "Invalid UTF-8 sequence"

    .line 29
    .line 30
    const/16 v8, 0xc0

    .line 31
    .line 32
    if-ne v5, v8, :cond_3

    .line 33
    .line 34
    sub-int v5, p2, v3

    .line 35
    .line 36
    const/4 v9, 0x2

    .line 37
    if-ge v5, v9, :cond_1

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    and-int/lit8 v4, v4, 0x1f

    .line 41
    .line 42
    shl-int/lit8 v4, v4, 0x6

    .line 43
    .line 44
    int-to-char v4, v4

    .line 45
    aput-char v4, v0, v2

    .line 46
    .line 47
    add-int/lit8 p1, p1, 0x2

    .line 48
    .line 49
    aget-byte v3, p0, v3

    .line 50
    .line 51
    and-int/lit8 v5, v3, 0x3f

    .line 52
    .line 53
    or-int/2addr v4, v5

    .line 54
    int-to-char v4, v4

    .line 55
    aput-char v4, v0, v2

    .line 56
    .line 57
    and-int/2addr v3, v8

    .line 58
    if-ne v3, v6, :cond_2

    .line 59
    .line 60
    if-lt v4, v6, :cond_2

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_2
    new-instance p0, Ljava/io/IOException;

    .line 64
    .line 65
    invoke-direct {p0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p0

    .line 69
    :cond_3
    and-int/lit16 v5, v4, 0xf0

    .line 70
    .line 71
    const/16 v9, 0xe0

    .line 72
    .line 73
    if-ne v5, v9, :cond_7

    .line 74
    .line 75
    sub-int v5, p2, v3

    .line 76
    .line 77
    const/4 v9, 0x3

    .line 78
    if-ge v5, v9, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    and-int/lit8 v4, v4, 0xf

    .line 82
    .line 83
    shl-int/lit8 v4, v4, 0xc

    .line 84
    .line 85
    int-to-char v4, v4

    .line 86
    aput-char v4, v0, v2

    .line 87
    .line 88
    add-int/lit8 v5, p1, 0x2

    .line 89
    .line 90
    aget-byte v3, p0, v3

    .line 91
    .line 92
    and-int/lit16 v9, v3, 0xc0

    .line 93
    .line 94
    if-ne v9, v6, :cond_6

    .line 95
    .line 96
    and-int/lit8 v3, v3, 0x3f

    .line 97
    .line 98
    shl-int/lit8 v3, v3, 0x6

    .line 99
    .line 100
    or-int/2addr v3, v4

    .line 101
    int-to-char v3, v3

    .line 102
    aput-char v3, v0, v2

    .line 103
    .line 104
    add-int/lit8 p1, p1, 0x3

    .line 105
    .line 106
    aget-byte v4, p0, v5

    .line 107
    .line 108
    and-int/lit8 v5, v4, 0x3f

    .line 109
    .line 110
    or-int/2addr v3, v5

    .line 111
    int-to-char v3, v3

    .line 112
    aput-char v3, v0, v2

    .line 113
    .line 114
    and-int/2addr v4, v8

    .line 115
    if-ne v4, v6, :cond_5

    .line 116
    .line 117
    const/16 v4, 0x800

    .line 118
    .line 119
    if-lt v3, v4, :cond_5

    .line 120
    .line 121
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_5
    new-instance p0, Ljava/io/IOException;

    .line 125
    .line 126
    invoke-direct {p0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p0

    .line 130
    :cond_6
    new-instance p0, Ljava/io/IOException;

    .line 131
    .line 132
    invoke-direct {p0, v7}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    throw p0

    .line 136
    :cond_7
    new-instance p0, Ljava/io/IOException;

    .line 137
    .line 138
    const-string p1, "Unsupported UTF-8 sequence"

    .line 139
    .line 140
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    throw p0

    .line 144
    :cond_8
    :goto_2
    new-instance p0, Ljava/lang/String;

    .line 145
    .line 146
    invoke-direct {p0, v0, v1, v2}, Ljava/lang/String;-><init>([CII)V

    .line 147
    .line 148
    .line 149
    return-object p0
.end method

.method public static n(D[BI)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1, p2, p3}, LYb/c;->w(J[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static o(D[BI)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ljava/lang/Double;->doubleToLongBits(D)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-static {p0, p1, p2, p3}, LYb/c;->x(J[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static p(F[BI)I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0, p1, p2}, LYb/c;->u(I[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static q(F[BI)I
    .locals 0

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0, p1, p2}, LYb/c;->v(I[BI)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static r(Ljava/util/Date;[BII)I
    .locals 8

    .line 1
    const-wide/32 v0, 0x7c25b080

    .line 2
    .line 3
    .line 4
    const-wide/16 v2, 0x2710

    .line 5
    .line 6
    const-wide v4, 0xa9730b66800L

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    const-wide/16 v6, 0x3e8

    .line 12
    .line 13
    packed-switch p3, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "Unsupported time encoding"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :pswitch_0
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v0

    .line 28
    invoke-static {v0, v1, p1, p2}, LYb/c;->x(J[BI)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0

    .line 33
    :pswitch_1
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    invoke-static {v0, v1, p1, p2}, LYb/c;->w(J[BI)I

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    return p0

    .line 42
    :pswitch_2
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 43
    .line 44
    .line 45
    move-result-wide v0

    .line 46
    add-long/2addr v0, v4

    .line 47
    mul-long v0, v0, v2

    .line 48
    .line 49
    invoke-static {v0, v1, p1, p2}, LYb/c;->w(J[BI)I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0

    .line 54
    :pswitch_3
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 55
    .line 56
    .line 57
    move-result-wide v0

    .line 58
    add-long/2addr v0, v4

    .line 59
    mul-long v0, v0, v2

    .line 60
    .line 61
    invoke-static {v0, v1, p1, p2}, LYb/c;->x(J[BI)I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0

    .line 66
    :pswitch_4
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 67
    .line 68
    .line 69
    move-result-wide v2

    .line 70
    div-long/2addr v2, v6

    .line 71
    add-long/2addr v2, v0

    .line 72
    long-to-int p0, v2

    .line 73
    invoke-static {p0, p1, p2}, LYb/c;->v(I[BI)I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    return p0

    .line 78
    :pswitch_5
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 79
    .line 80
    .line 81
    move-result-wide v2

    .line 82
    div-long/2addr v2, v6

    .line 83
    add-long/2addr v2, v0

    .line 84
    long-to-int p0, v2

    .line 85
    invoke-static {p0, p1, p2}, LYb/c;->u(I[BI)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    return p0

    .line 90
    :pswitch_6
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    div-long/2addr v0, v6

    .line 95
    long-to-int p0, v0

    .line 96
    invoke-static {p0, p1, p2}, LYb/c;->v(I[BI)I

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    return p0

    .line 101
    :pswitch_7
    invoke-virtual {p0}, Ljava/util/Date;->getTime()J

    .line 102
    .line 103
    .line 104
    move-result-wide v0

    .line 105
    div-long/2addr v0, v6

    .line 106
    long-to-int p0, v0

    .line 107
    invoke-static {p0, p1, p2}, LYb/c;->u(I[BI)I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    return p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static s(S[BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p0, 0x8

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    int-to-byte v1, v1

    .line 8
    aput-byte v1, p1, p2

    .line 9
    .line 10
    and-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    int-to-byte p0, p0

    .line 13
    aput-byte p0, p1, v0

    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    return p0
.end method

.method public static t(S[BI)I
    .locals 2

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    and-int/lit16 v1, p0, 0xff

    .line 4
    .line 5
    int-to-byte v1, v1

    .line 6
    aput-byte v1, p1, p2

    .line 7
    .line 8
    shr-int/lit8 p0, p0, 0x8

    .line 9
    .line 10
    and-int/lit16 p0, p0, 0xff

    .line 11
    .line 12
    int-to-byte p0, p0

    .line 13
    aput-byte p0, p1, v0

    .line 14
    .line 15
    const/4 p0, 0x2

    .line 16
    return p0
.end method

.method public static u(I[BI)I
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    shr-int/lit8 v1, p0, 0x18

    .line 4
    .line 5
    and-int/lit16 v1, v1, 0xff

    .line 6
    .line 7
    int-to-byte v1, v1

    .line 8
    aput-byte v1, p1, p2

    .line 9
    .line 10
    add-int/lit8 v1, p2, 0x2

    .line 11
    .line 12
    shr-int/lit8 v2, p0, 0x10

    .line 13
    .line 14
    and-int/lit16 v2, v2, 0xff

    .line 15
    .line 16
    int-to-byte v2, v2

    .line 17
    aput-byte v2, p1, v0

    .line 18
    .line 19
    add-int/lit8 p2, p2, 0x3

    .line 20
    .line 21
    shr-int/lit8 v0, p0, 0x8

    .line 22
    .line 23
    and-int/lit16 v0, v0, 0xff

    .line 24
    .line 25
    int-to-byte v0, v0

    .line 26
    aput-byte v0, p1, v1

    .line 27
    .line 28
    and-int/lit16 p0, p0, 0xff

    .line 29
    .line 30
    int-to-byte p0, p0

    .line 31
    aput-byte p0, p1, p2

    .line 32
    .line 33
    const/4 p0, 0x4

    .line 34
    return p0
.end method

.method public static v(I[BI)I
    .locals 3

    .line 1
    add-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    and-int/lit16 v1, p0, 0xff

    .line 4
    .line 5
    int-to-byte v1, v1

    .line 6
    aput-byte v1, p1, p2

    .line 7
    .line 8
    add-int/lit8 v1, p2, 0x2

    .line 9
    .line 10
    shr-int/lit8 v2, p0, 0x8

    .line 11
    .line 12
    and-int/lit16 v2, v2, 0xff

    .line 13
    .line 14
    int-to-byte v2, v2

    .line 15
    aput-byte v2, p1, v0

    .line 16
    .line 17
    add-int/lit8 p2, p2, 0x3

    .line 18
    .line 19
    shr-int/lit8 v0, p0, 0x10

    .line 20
    .line 21
    and-int/lit16 v0, v0, 0xff

    .line 22
    .line 23
    int-to-byte v0, v0

    .line 24
    aput-byte v0, p1, v1

    .line 25
    .line 26
    shr-int/lit8 p0, p0, 0x18

    .line 27
    .line 28
    and-int/lit16 p0, p0, 0xff

    .line 29
    .line 30
    int-to-byte p0, p0

    .line 31
    aput-byte p0, p1, p2

    .line 32
    .line 33
    const/4 p0, 0x4

    .line 34
    return p0
.end method

.method public static w(J[BI)I
    .locals 4

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long v2, p0, v0

    .line 7
    .line 8
    long-to-int v3, v2

    .line 9
    add-int/lit8 v2, p3, 0x4

    .line 10
    .line 11
    invoke-static {v3, p2, v2}, LYb/c;->u(I[BI)I

    .line 12
    .line 13
    .line 14
    const/16 v2, 0x20

    .line 15
    .line 16
    shr-long/2addr p0, v2

    .line 17
    and-long/2addr p0, v0

    .line 18
    long-to-int p1, p0

    .line 19
    invoke-static {p1, p2, p3}, LYb/c;->u(I[BI)I

    .line 20
    .line 21
    .line 22
    const/16 p0, 0x8

    .line 23
    .line 24
    return p0
.end method

.method public static x(J[BI)I
    .locals 4

    .line 1
    const-wide v0, 0xffffffffL

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long v2, p0, v0

    .line 7
    .line 8
    long-to-int v3, v2

    .line 9
    invoke-static {v3, p2, p3}, LYb/c;->v(I[BI)I

    .line 10
    .line 11
    .line 12
    const/16 v2, 0x20

    .line 13
    .line 14
    shr-long/2addr p0, v2

    .line 15
    and-long/2addr p0, v0

    .line 16
    long-to-int p1, p0

    .line 17
    add-int/lit8 p3, p3, 0x4

    .line 18
    .line 19
    invoke-static {p1, p2, p3}, LYb/c;->v(I[BI)I

    .line 20
    .line 21
    .line 22
    const/16 p0, 0x8

    .line 23
    .line 24
    return p0
.end method

.method public static y(Ljava/lang/String;[BII)I
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, p2

    .line 7
    :goto_0
    if-ge v2, p3, :cond_4

    .line 8
    .line 9
    if-ge v1, v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    const/4 v4, 0x1

    .line 16
    if-lt v3, v4, :cond_0

    .line 17
    .line 18
    const/16 v4, 0x7f

    .line 19
    .line 20
    if-gt v3, v4, :cond_0

    .line 21
    .line 22
    add-int/lit8 v4, v2, 0x1

    .line 23
    .line 24
    int-to-byte v3, v3

    .line 25
    aput-byte v3, p1, v2

    .line 26
    .line 27
    move v2, v4

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    const/16 v4, 0x7ff

    .line 30
    .line 31
    if-le v3, v4, :cond_2

    .line 32
    .line 33
    sub-int v4, p3, v2

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    if-ge v4, v5, :cond_1

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_1
    add-int/lit8 v4, v2, 0x1

    .line 40
    .line 41
    shr-int/lit8 v5, v3, 0xc

    .line 42
    .line 43
    and-int/lit8 v5, v5, 0xf

    .line 44
    .line 45
    or-int/lit16 v5, v5, 0xe0

    .line 46
    .line 47
    int-to-byte v5, v5

    .line 48
    aput-byte v5, p1, v2

    .line 49
    .line 50
    add-int/lit8 v5, v2, 0x2

    .line 51
    .line 52
    shr-int/lit8 v6, v3, 0x6

    .line 53
    .line 54
    and-int/lit8 v6, v6, 0x3f

    .line 55
    .line 56
    or-int/lit16 v6, v6, 0x80

    .line 57
    .line 58
    int-to-byte v6, v6

    .line 59
    aput-byte v6, p1, v4

    .line 60
    .line 61
    add-int/lit8 v2, v2, 0x3

    .line 62
    .line 63
    and-int/lit8 v3, v3, 0x3f

    .line 64
    .line 65
    or-int/lit16 v3, v3, 0x80

    .line 66
    .line 67
    int-to-byte v3, v3

    .line 68
    aput-byte v3, p1, v5

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    sub-int v4, p3, v2

    .line 72
    .line 73
    const/4 v5, 0x2

    .line 74
    if-ge v4, v5, :cond_3

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    add-int/lit8 v4, v2, 0x1

    .line 78
    .line 79
    shr-int/lit8 v5, v3, 0x6

    .line 80
    .line 81
    and-int/lit8 v5, v5, 0x1f

    .line 82
    .line 83
    or-int/lit16 v5, v5, 0xc0

    .line 84
    .line 85
    int-to-byte v5, v5

    .line 86
    aput-byte v5, p1, v2

    .line 87
    .line 88
    add-int/lit8 v2, v2, 0x2

    .line 89
    .line 90
    and-int/lit8 v3, v3, 0x3f

    .line 91
    .line 92
    or-int/lit16 v3, v3, 0x80

    .line 93
    .line 94
    int-to-byte v3, v3

    .line 95
    aput-byte v3, p1, v4

    .line 96
    .line 97
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    :goto_2
    sub-int/2addr v2, p2

    .line 101
    return v2
.end method

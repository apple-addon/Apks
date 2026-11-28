.class public final LO3/r;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Landroid/media/MediaCodecInfo$CodecCapabilities;

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public j:I

.field public k:I

.field public l:F


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iput-object p1, p0, LO3/r;->a:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p2, p0, LO3/r;->b:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p3, p0, LO3/r;->c:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p4, p0, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 14
    .line 15
    iput-boolean p5, p0, LO3/r;->g:Z

    .line 16
    .line 17
    iput-boolean p8, p0, LO3/r;->e:Z

    .line 18
    .line 19
    iput-boolean p9, p0, LO3/r;->f:Z

    .line 20
    .line 21
    iput-boolean p10, p0, LO3/r;->h:Z

    .line 22
    .line 23
    invoke-static {p2}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iput-boolean p1, p0, LO3/r;->i:Z

    .line 28
    .line 29
    const p1, -0x800001

    .line 30
    .line 31
    .line 32
    iput p1, p0, LO3/r;->l:F

    .line 33
    .line 34
    const/4 p1, -0x1

    .line 35
    iput p1, p0, LO3/r;->j:I

    .line 36
    .line 37
    iput p1, p0, LO3/r;->k:I

    .line 38
    .line 39
    return-void
.end method

.method public static a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getWidthAlignment()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getHeightAlignment()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    new-instance v2, Landroid/graphics/Point;

    .line 10
    .line 11
    invoke-static {p1, v0}, LC3/d0;->g(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    mul-int/2addr p1, v0

    .line 16
    invoke-static {p2, v1}, LC3/d0;->g(II)I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    mul-int/2addr p2, v1

    .line 21
    invoke-direct {v2, p1, p2}, Landroid/graphics/Point;-><init>(II)V

    .line 22
    .line 23
    .line 24
    iget p1, v2, Landroid/graphics/Point;->x:I

    .line 25
    .line 26
    iget p2, v2, Landroid/graphics/Point;->y:I

    .line 27
    .line 28
    const-wide/high16 v0, -0x4010000000000000L    # -1.0

    .line 29
    .line 30
    cmpl-double v0, p3, v0

    .line 31
    .line 32
    if-eqz v0, :cond_4

    .line 33
    .line 34
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 35
    .line 36
    cmpg-double v0, p3, v0

    .line 37
    .line 38
    if-gez v0, :cond_0

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_0
    invoke-static {p3, p4}, Ljava/lang/Math;->floor(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide p3

    .line 45
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/media/MediaCodecInfo$VideoCapabilities;->areSizeAndRateSupported(IID)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getAchievableFrameRatesFor(II)Landroid/util/Range;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-nez p0, :cond_2

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-virtual {p0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Ljava/lang/Double;

    .line 64
    .line 65
    invoke-virtual {p0}, Ljava/lang/Double;->doubleValue()D

    .line 66
    .line 67
    .line 68
    move-result-wide p0

    .line 69
    cmpg-double p0, p3, p0

    .line 70
    .line 71
    if-gtz p0, :cond_3

    .line 72
    .line 73
    :goto_0
    const/4 p0, 0x1

    .line 74
    return p0

    .line 75
    :cond_3
    :goto_1
    const/4 p0, 0x0

    .line 76
    return p0

    .line 77
    :cond_4
    :goto_2
    invoke-virtual {p0, p1, p2}, Landroid/media/MediaCodecInfo$VideoCapabilities;->isSizeSupported(II)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    return p0
.end method

.method public static i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZ)LO3/r;
    .locals 11

    .line 1
    new-instance v0, LO3/r;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 6
    .line 7
    const-string v3, "adaptive-playback"

    .line 8
    .line 9
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    move v8, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v8, v1

    .line 18
    :goto_0
    if-eqz p3, :cond_1

    .line 19
    .line 20
    const-string v3, "tunneled-playback"

    .line 21
    .line 22
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    :cond_1
    if-nez p7, :cond_3

    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    const-string v3, "secure-playback"

    .line 31
    .line 32
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move v9, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_3
    :goto_1
    move v9, v2

    .line 42
    :goto_2
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 43
    .line 44
    const/16 v4, 0x23

    .line 45
    .line 46
    if-lt v3, v4, :cond_5

    .line 47
    .line 48
    if-eqz p3, :cond_5

    .line 49
    .line 50
    const-string v3, "detached-surface"

    .line 51
    .line 52
    invoke-virtual {p3, v3}, Landroid/media/MediaCodecInfo$CodecCapabilities;->isFeatureSupported(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    if-eqz v3, :cond_5

    .line 57
    .line 58
    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 59
    .line 60
    const-string v4, "Xiaomi"

    .line 61
    .line 62
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v4

    .line 66
    if-nez v4, :cond_5

    .line 67
    .line 68
    const-string v4, "OPPO"

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-nez v4, :cond_5

    .line 75
    .line 76
    const-string v4, "realme"

    .line 77
    .line 78
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-nez v4, :cond_5

    .line 83
    .line 84
    const-string v4, "motorola"

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    if-nez v4, :cond_5

    .line 91
    .line 92
    const-string v4, "LENOVO"

    .line 93
    .line 94
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-eqz v3, :cond_4

    .line 99
    .line 100
    goto :goto_3

    .line 101
    :cond_4
    move v10, v2

    .line 102
    move-object v1, p0

    .line 103
    move-object v3, p2

    .line 104
    move-object v4, p3

    .line 105
    move v5, p4

    .line 106
    move/from16 v6, p5

    .line 107
    .line 108
    move/from16 v7, p6

    .line 109
    .line 110
    move-object v2, p1

    .line 111
    goto :goto_4

    .line 112
    :cond_5
    :goto_3
    move v10, v1

    .line 113
    move-object v2, p1

    .line 114
    move-object v3, p2

    .line 115
    move-object v4, p3

    .line 116
    move v5, p4

    .line 117
    move/from16 v6, p5

    .line 118
    .line 119
    move/from16 v7, p6

    .line 120
    .line 121
    move-object v1, p0

    .line 122
    :goto_4
    invoke-direct/range {v0 .. v10}, LO3/r;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZZZZZ)V

    .line 123
    .line 124
    .line 125
    return-object v0
.end method


# virtual methods
.method public final b(Lz3/r;Lz3/r;)LI3/f;
    .locals 9

    .line 1
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p2, Lz3/r;->o:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const/16 v0, 0x8

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    iget-boolean v2, p0, LO3/r;->i:Z

    .line 17
    .line 18
    if-eqz v2, :cond_11

    .line 19
    .line 20
    iget v2, p1, Lz3/r;->A:I

    .line 21
    .line 22
    iget v3, p2, Lz3/r;->A:I

    .line 23
    .line 24
    if-eq v2, v3, :cond_1

    .line 25
    .line 26
    or-int/lit16 v0, v0, 0x400

    .line 27
    .line 28
    :cond_1
    iget v2, p1, Lz3/r;->w:I

    .line 29
    .line 30
    iget v3, p1, Lz3/r;->v:I

    .line 31
    .line 32
    iget v4, p2, Lz3/r;->w:I

    .line 33
    .line 34
    iget v5, p2, Lz3/r;->v:I

    .line 35
    .line 36
    if-ne v3, v5, :cond_2

    .line 37
    .line 38
    if-eq v2, v4, :cond_3

    .line 39
    .line 40
    :cond_2
    const/4 v1, 0x1

    .line 41
    :cond_3
    iget-boolean v6, p0, LO3/r;->e:Z

    .line 42
    .line 43
    if-nez v6, :cond_4

    .line 44
    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    or-int/lit16 v0, v0, 0x200

    .line 48
    .line 49
    :cond_4
    iget-object v6, p1, Lz3/r;->E:Lz3/l;

    .line 50
    .line 51
    iget-object v7, p2, Lz3/r;->E:Lz3/l;

    .line 52
    .line 53
    invoke-static {v6, v7}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    if-nez v8, :cond_6

    .line 58
    .line 59
    invoke-static {v6}, Lz3/l;->e(Lz3/l;)Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_5

    .line 64
    .line 65
    invoke-static {v7}, Lz3/l;->e(Lz3/l;)Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-nez v6, :cond_6

    .line 70
    .line 71
    :cond_5
    or-int/lit16 v0, v0, 0x800

    .line 72
    .line 73
    :cond_6
    sget-object v6, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 74
    .line 75
    const-string v7, "SM-T230"

    .line 76
    .line 77
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_7

    .line 82
    .line 83
    const-string v6, "OMX.MARVELL.VIDEO.HW.CODA7542DECODER"

    .line 84
    .line 85
    iget-object v7, p0, LO3/r;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v6

    .line 91
    if-eqz v6, :cond_7

    .line 92
    .line 93
    invoke-virtual {p1, p2}, Lz3/r;->b(Lz3/r;)Z

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    if-nez v6, :cond_7

    .line 98
    .line 99
    or-int/lit8 v0, v0, 0x2

    .line 100
    .line 101
    :cond_7
    const/4 v6, -0x1

    .line 102
    iget v7, p1, Lz3/r;->x:I

    .line 103
    .line 104
    if-eq v7, v6, :cond_8

    .line 105
    .line 106
    iget v8, p1, Lz3/r;->y:I

    .line 107
    .line 108
    if-eq v8, v6, :cond_8

    .line 109
    .line 110
    iget v6, p2, Lz3/r;->x:I

    .line 111
    .line 112
    if-ne v7, v6, :cond_8

    .line 113
    .line 114
    iget v6, p2, Lz3/r;->y:I

    .line 115
    .line 116
    if-ne v8, v6, :cond_8

    .line 117
    .line 118
    if-eqz v1, :cond_8

    .line 119
    .line 120
    or-int/lit8 v0, v0, 0x2

    .line 121
    .line 122
    :cond_8
    iget-object v1, p2, Lz3/r;->o:Ljava/lang/String;

    .line 123
    .line 124
    if-nez v0, :cond_a

    .line 125
    .line 126
    const-string v6, "video/dolby-vision"

    .line 127
    .line 128
    invoke-static {v1, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    if-eqz v6, :cond_a

    .line 133
    .line 134
    invoke-static {p1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 135
    .line 136
    .line 137
    move-result-object v6

    .line 138
    invoke-static {p2}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 139
    .line 140
    .line 141
    move-result-object v7

    .line 142
    if-eqz v6, :cond_9

    .line 143
    .line 144
    if-eqz v7, :cond_9

    .line 145
    .line 146
    iget-object v6, v6, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v6, Ljava/lang/Integer;

    .line 149
    .line 150
    iget-object v7, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 151
    .line 152
    invoke-virtual {v6, v7}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-nez v6, :cond_a

    .line 157
    .line 158
    :cond_9
    or-int/lit8 v0, v0, 0x2

    .line 159
    .line 160
    :cond_a
    iget-boolean v6, p0, LO3/r;->f:Z

    .line 161
    .line 162
    if-eqz v6, :cond_d

    .line 163
    .line 164
    const-string v6, "video/avc"

    .line 165
    .line 166
    invoke-static {v1, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v1

    .line 170
    if-nez v1, :cond_b

    .line 171
    .line 172
    goto :goto_1

    .line 173
    :cond_b
    if-ne v3, v5, :cond_d

    .line 174
    .line 175
    if-eq v2, v4, :cond_c

    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_c
    invoke-static {p1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 179
    .line 180
    .line 181
    move-result-object v1

    .line 182
    invoke-static {p2}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    if-eqz v1, :cond_d

    .line 187
    .line 188
    if-eqz v2, :cond_d

    .line 189
    .line 190
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 191
    .line 192
    check-cast v2, Ljava/lang/Integer;

    .line 193
    .line 194
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 195
    .line 196
    .line 197
    move-result v2

    .line 198
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v1, Ljava/lang/Integer;

    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    if-le v2, v1, :cond_d

    .line 207
    .line 208
    or-int/lit8 v0, v0, 0x2

    .line 209
    .line 210
    :cond_d
    :goto_1
    if-nez v0, :cond_f

    .line 211
    .line 212
    new-instance v1, LI3/f;

    .line 213
    .line 214
    invoke-virtual {p1, p2}, Lz3/r;->b(Lz3/r;)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_e

    .line 219
    .line 220
    const/4 v0, 0x3

    .line 221
    :goto_2
    move v5, v0

    .line 222
    goto :goto_3

    .line 223
    :cond_e
    const/4 v0, 0x2

    .line 224
    goto :goto_2

    .line 225
    :goto_3
    const/4 v6, 0x0

    .line 226
    iget-object v2, p0, LO3/r;->a:Ljava/lang/String;

    .line 227
    .line 228
    move-object v3, p1

    .line 229
    move-object v4, p2

    .line 230
    invoke-direct/range {v1 .. v6}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 231
    .line 232
    .line 233
    return-object v1

    .line 234
    :cond_f
    move-object v4, p1

    .line 235
    move-object v5, p2

    .line 236
    :cond_10
    move v7, v0

    .line 237
    goto/16 :goto_4

    .line 238
    .line 239
    :cond_11
    move-object v4, p1

    .line 240
    move-object v5, p2

    .line 241
    iget p1, v4, Lz3/r;->G:I

    .line 242
    .line 243
    iget p2, v5, Lz3/r;->G:I

    .line 244
    .line 245
    if-eq p1, p2, :cond_12

    .line 246
    .line 247
    or-int/lit16 v0, v0, 0x1000

    .line 248
    .line 249
    :cond_12
    iget p1, v4, Lz3/r;->H:I

    .line 250
    .line 251
    iget p2, v5, Lz3/r;->H:I

    .line 252
    .line 253
    if-eq p1, p2, :cond_13

    .line 254
    .line 255
    or-int/lit16 v0, v0, 0x2000

    .line 256
    .line 257
    :cond_13
    iget p1, v4, Lz3/r;->I:I

    .line 258
    .line 259
    iget p2, v5, Lz3/r;->I:I

    .line 260
    .line 261
    if-eq p1, p2, :cond_14

    .line 262
    .line 263
    or-int/lit16 v0, v0, 0x4000

    .line 264
    .line 265
    :cond_14
    iget-object p1, p0, LO3/r;->b:Ljava/lang/String;

    .line 266
    .line 267
    if-nez v0, :cond_17

    .line 268
    .line 269
    const-string p2, "audio/mp4a-latm"

    .line 270
    .line 271
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result p2

    .line 275
    const-string v1, "audio/ac4"

    .line 276
    .line 277
    if-nez p2, :cond_15

    .line 278
    .line 279
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 280
    .line 281
    .line 282
    move-result p2

    .line 283
    if-eqz p2, :cond_17

    .line 284
    .line 285
    :cond_15
    invoke-static {v4}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    invoke-static {v5}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 290
    .line 291
    .line 292
    move-result-object v2

    .line 293
    if-eqz p2, :cond_17

    .line 294
    .line 295
    if-eqz v2, :cond_17

    .line 296
    .line 297
    iget-object v3, p2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 298
    .line 299
    check-cast v3, Ljava/lang/Integer;

    .line 300
    .line 301
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 302
    .line 303
    .line 304
    move-result v3

    .line 305
    iget-object v6, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 306
    .line 307
    check-cast v6, Ljava/lang/Integer;

    .line 308
    .line 309
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 310
    .line 311
    .line 312
    move-result v6

    .line 313
    const/16 v7, 0x2a

    .line 314
    .line 315
    if-ne v3, v7, :cond_16

    .line 316
    .line 317
    if-ne v6, v7, :cond_16

    .line 318
    .line 319
    new-instance v2, LI3/f;

    .line 320
    .line 321
    const/4 v6, 0x3

    .line 322
    const/4 v7, 0x0

    .line 323
    iget-object v3, p0, LO3/r;->a:Ljava/lang/String;

    .line 324
    .line 325
    invoke-direct/range {v2 .. v7}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 326
    .line 327
    .line 328
    return-object v2

    .line 329
    :cond_16
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    move-result v1

    .line 333
    if-eqz v1, :cond_17

    .line 334
    .line 335
    invoke-virtual {p2, v2}, Landroid/util/Pair;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result p2

    .line 339
    if-eqz p2, :cond_17

    .line 340
    .line 341
    new-instance v2, LI3/f;

    .line 342
    .line 343
    const/4 v6, 0x3

    .line 344
    const/4 v7, 0x0

    .line 345
    iget-object v3, p0, LO3/r;->a:Ljava/lang/String;

    .line 346
    .line 347
    invoke-direct/range {v2 .. v7}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 348
    .line 349
    .line 350
    return-object v2

    .line 351
    :cond_17
    if-nez v0, :cond_19

    .line 352
    .line 353
    const-string p2, "audio/eac3-joc"

    .line 354
    .line 355
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result p2

    .line 359
    if-nez p2, :cond_18

    .line 360
    .line 361
    const-string p2, "audio/eac3"

    .line 362
    .line 363
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 364
    .line 365
    .line 366
    move-result p2

    .line 367
    if-eqz p2, :cond_19

    .line 368
    .line 369
    :cond_18
    new-instance v2, LI3/f;

    .line 370
    .line 371
    const/4 v6, 0x3

    .line 372
    const/4 v7, 0x0

    .line 373
    iget-object v3, p0, LO3/r;->a:Ljava/lang/String;

    .line 374
    .line 375
    invoke-direct/range {v2 .. v7}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 376
    .line 377
    .line 378
    return-object v2

    .line 379
    :cond_19
    invoke-virtual {v4, v5}, Lz3/r;->b(Lz3/r;)Z

    .line 380
    .line 381
    .line 382
    move-result p2

    .line 383
    if-nez p2, :cond_1a

    .line 384
    .line 385
    or-int/lit8 v0, v0, 0x20

    .line 386
    .line 387
    :cond_1a
    const-string p2, "audio/opus"

    .line 388
    .line 389
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result p1

    .line 393
    if-eqz p1, :cond_1b

    .line 394
    .line 395
    or-int/lit8 p1, v0, 0x2

    .line 396
    .line 397
    move v0, p1

    .line 398
    :cond_1b
    if-nez v0, :cond_10

    .line 399
    .line 400
    new-instance v2, LI3/f;

    .line 401
    .line 402
    const/4 v6, 0x1

    .line 403
    const/4 v7, 0x0

    .line 404
    iget-object v3, p0, LO3/r;->a:Ljava/lang/String;

    .line 405
    .line 406
    invoke-direct/range {v2 .. v7}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 407
    .line 408
    .line 409
    return-object v2

    .line 410
    :goto_4
    new-instance v2, LI3/f;

    .line 411
    .line 412
    iget-object v3, p0, LO3/r;->a:Ljava/lang/String;

    .line 413
    .line 414
    const/4 v6, 0x0

    .line 415
    invoke-direct/range {v2 .. v7}, LI3/f;-><init>(Ljava/lang/String;Lz3/r;Lz3/r;II)V

    .line 416
    .line 417
    .line 418
    return-object v2
.end method

.method public final c(Landroid/content/Context;Lz3/r;Z)Z
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const/4 v4, 0x3

    .line 6
    invoke-static {v1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 7
    .line 8
    .line 9
    move-result-object v7

    .line 10
    iget-object v8, v0, LO3/r;->c:Ljava/lang/String;

    .line 11
    .line 12
    const-string v9, "video/hevc"

    .line 13
    .line 14
    iget-object v11, v1, Lz3/r;->o:Ljava/lang/String;

    .line 15
    .line 16
    if-eqz v11, :cond_7

    .line 17
    .line 18
    const-string v12, "video/mv-hevc"

    .line 19
    .line 20
    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v13

    .line 24
    if-eqz v13, :cond_7

    .line 25
    .line 26
    invoke-static {v8}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v13

    .line 30
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    if-eqz v12, :cond_0

    .line 35
    .line 36
    :goto_0
    const/16 v18, 0x1

    .line 37
    .line 38
    goto/16 :goto_10

    .line 39
    .line 40
    :cond_0
    invoke-virtual {v13, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v12

    .line 44
    if-eqz v12, :cond_7

    .line 45
    .line 46
    sget-object v7, LO3/y;->a:Ljava/util/HashMap;

    .line 47
    .line 48
    iget-object v7, v1, Lz3/r;->r:Ljava/util/List;

    .line 49
    .line 50
    const/4 v12, 0x0

    .line 51
    :goto_1
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v13

    .line 55
    if-ge v12, v13, :cond_5

    .line 56
    .line 57
    invoke-interface {v7, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v13

    .line 61
    check-cast v13, [B

    .line 62
    .line 63
    array-length v14, v13

    .line 64
    if-le v14, v4, :cond_4

    .line 65
    .line 66
    new-array v15, v4, [Z

    .line 67
    .line 68
    sget-object v16, LUf/E;->b:LUf/E$b;

    .line 69
    .line 70
    new-instance v2, LUf/E$a;

    .line 71
    .line 72
    invoke-direct {v2}, LUf/E$a;-><init>()V

    .line 73
    .line 74
    .line 75
    const/4 v6, 0x0

    .line 76
    :goto_2
    array-length v3, v13

    .line 77
    if-ge v6, v3, :cond_2

    .line 78
    .line 79
    array-length v3, v13

    .line 80
    invoke-static {v13, v6, v3, v15}, LD3/g;->b([BII[Z)I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    array-length v6, v13

    .line 85
    if-eq v3, v6, :cond_1

    .line 86
    .line 87
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-virtual {v2, v6}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    add-int/lit8 v6, v3, 0x3

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_2
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const/4 v3, 0x0

    .line 102
    :goto_3
    iget v6, v2, LUf/l0;->d:I

    .line 103
    .line 104
    if-ge v3, v6, :cond_4

    .line 105
    .line 106
    invoke-virtual {v2, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Ljava/lang/Integer;

    .line 111
    .line 112
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 113
    .line 114
    .line 115
    move-result v6

    .line 116
    add-int/2addr v6, v4

    .line 117
    if-ge v6, v14, :cond_3

    .line 118
    .line 119
    new-instance v6, LD3/i;

    .line 120
    .line 121
    invoke-virtual {v2, v3}, LUf/l0;->get(I)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v15

    .line 125
    check-cast v15, Ljava/lang/Integer;

    .line 126
    .line 127
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 128
    .line 129
    .line 130
    move-result v15

    .line 131
    add-int/2addr v15, v4

    .line 132
    invoke-direct {v6, v13, v15, v14}, LD3/i;-><init>([BII)V

    .line 133
    .line 134
    .line 135
    invoke-static {v6}, LD3/g;->f(LD3/i;)LD3/g$b;

    .line 136
    .line 137
    .line 138
    move-result-object v15

    .line 139
    iget v5, v15, LD3/g$b;->a:I

    .line 140
    .line 141
    const/16 v10, 0x21

    .line 142
    .line 143
    if-ne v5, v10, :cond_3

    .line 144
    .line 145
    iget v5, v15, LD3/g$b;->b:I

    .line 146
    .line 147
    if-nez v5, :cond_3

    .line 148
    .line 149
    const/4 v2, 0x4

    .line 150
    invoke-virtual {v6, v2}, LD3/i;->j(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v6, v4}, LD3/i;->e(I)I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    invoke-virtual {v6}, LD3/i;->i()V

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x1

    .line 161
    const/4 v5, 0x0

    .line 162
    invoke-static {v6, v3, v2, v5}, LD3/g;->g(LD3/i;ZILD3/g$c;)LD3/g$c;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    iget-object v3, v2, LD3/g$c;->e:[I

    .line 167
    .line 168
    iget v4, v2, LD3/g$c;->f:I

    .line 169
    .line 170
    iget v6, v2, LD3/g$c;->a:I

    .line 171
    .line 172
    iget-boolean v7, v2, LD3/g$c;->b:Z

    .line 173
    .line 174
    iget v10, v2, LD3/g$c;->c:I

    .line 175
    .line 176
    iget v2, v2, LD3/g$c;->d:I

    .line 177
    .line 178
    move/from16 v22, v2

    .line 179
    .line 180
    move-object/from16 v23, v3

    .line 181
    .line 182
    move/from16 v24, v4

    .line 183
    .line 184
    move/from16 v19, v6

    .line 185
    .line 186
    move/from16 v20, v7

    .line 187
    .line 188
    move/from16 v21, v10

    .line 189
    .line 190
    invoke-static/range {v19 .. v24}, LC3/l;->a(IZII[II)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    goto :goto_4

    .line 195
    :cond_3
    const/4 v5, 0x0

    .line 196
    const/16 v18, 0x1

    .line 197
    .line 198
    add-int/lit8 v3, v3, 0x1

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_4
    const/4 v5, 0x0

    .line 202
    const/16 v18, 0x1

    .line 203
    .line 204
    add-int/lit8 v12, v12, 0x1

    .line 205
    .line 206
    goto/16 :goto_1

    .line 207
    .line 208
    :cond_5
    const/4 v5, 0x0

    .line 209
    move-object v2, v5

    .line 210
    :goto_4
    if-nez v2, :cond_6

    .line 211
    .line 212
    move-object v2, v5

    .line 213
    const/4 v5, -0x1

    .line 214
    goto :goto_5

    .line 215
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v3

    .line 219
    sget v4, LC3/d0;->a:I

    .line 220
    .line 221
    const-string v4, "\\."

    .line 222
    .line 223
    const/4 v5, -0x1

    .line 224
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    iget-object v4, v1, Lz3/r;->E:Lz3/l;

    .line 229
    .line 230
    invoke-static {v2, v3, v4}, LC3/l;->c(Ljava/lang/String;[Ljava/lang/String;Lz3/l;)Landroid/util/Pair;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    :goto_5
    move-object v7, v2

    .line 235
    goto :goto_6

    .line 236
    :cond_7
    const/4 v5, -0x1

    .line 237
    :goto_6
    if-nez v7, :cond_8

    .line 238
    .line 239
    goto/16 :goto_0

    .line 240
    .line 241
    :cond_8
    iget-object v2, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast v2, Ljava/lang/Integer;

    .line 244
    .line 245
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 246
    .line 247
    .line 248
    move-result v2

    .line 249
    iget-object v3, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 250
    .line 251
    check-cast v3, Ljava/lang/Integer;

    .line 252
    .line 253
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 254
    .line 255
    .line 256
    move-result v3

    .line 257
    const-string v4, "video/dolby-vision"

    .line 258
    .line 259
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    const/16 v6, 0x8

    .line 264
    .line 265
    iget-object v7, v0, LO3/r;->b:Ljava/lang/String;

    .line 266
    .line 267
    if-eqz v4, :cond_c

    .line 268
    .line 269
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 273
    .line 274
    .line 275
    move-result v4

    .line 276
    sparse-switch v4, :sswitch_data_0

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :sswitch_0
    const-string v4, "video/avc"

    .line 281
    .line 282
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v4

    .line 286
    if-nez v4, :cond_9

    .line 287
    .line 288
    goto :goto_7

    .line 289
    :cond_9
    const/4 v5, 0x2

    .line 290
    goto :goto_7

    .line 291
    :sswitch_1
    invoke-virtual {v7, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    move-result v4

    .line 295
    if-nez v4, :cond_a

    .line 296
    .line 297
    goto :goto_7

    .line 298
    :cond_a
    const/4 v5, 0x1

    .line 299
    goto :goto_7

    .line 300
    :sswitch_2
    const-string v4, "video/av01"

    .line 301
    .line 302
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    if-nez v4, :cond_b

    .line 307
    .line 308
    goto :goto_7

    .line 309
    :cond_b
    const/4 v5, 0x0

    .line 310
    :goto_7
    packed-switch v5, :pswitch_data_0

    .line 311
    .line 312
    .line 313
    goto :goto_9

    .line 314
    :pswitch_0
    move v2, v6

    .line 315
    :goto_8
    const/4 v3, 0x0

    .line 316
    goto :goto_9

    .line 317
    :pswitch_1
    const/4 v2, 0x2

    .line 318
    goto :goto_8

    .line 319
    :cond_c
    :goto_9
    iget-boolean v4, v0, LO3/r;->i:Z

    .line 320
    .line 321
    const-string v5, "audio/ac4"

    .line 322
    .line 323
    if-nez v4, :cond_d

    .line 324
    .line 325
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result v4

    .line 329
    if-nez v4, :cond_d

    .line 330
    .line 331
    const/16 v4, 0x2a

    .line 332
    .line 333
    if-eq v2, v4, :cond_d

    .line 334
    .line 335
    goto/16 :goto_0

    .line 336
    .line 337
    :cond_d
    iget-object v4, v0, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 338
    .line 339
    if-eqz v4, :cond_e

    .line 340
    .line 341
    iget-object v10, v4, Landroid/media/MediaCodecInfo$CodecCapabilities;->profileLevels:[Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 342
    .line 343
    if-nez v10, :cond_f

    .line 344
    .line 345
    :cond_e
    const/4 v10, 0x0

    .line 346
    new-array v11, v10, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 347
    .line 348
    move-object v10, v11

    .line 349
    :cond_f
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v5

    .line 353
    if-eqz v5, :cond_13

    .line 354
    .line 355
    array-length v5, v10

    .line 356
    if-nez v5, :cond_13

    .line 357
    .line 358
    if-eqz v4, :cond_10

    .line 359
    .line 360
    invoke-virtual {v4}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    if-eqz v4, :cond_10

    .line 365
    .line 366
    invoke-virtual {v4}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    .line 367
    .line 368
    .line 369
    move-result v4

    .line 370
    goto :goto_a

    .line 371
    :cond_10
    const/4 v4, 0x2

    .line 372
    :goto_a
    const/16 v5, 0x12

    .line 373
    .line 374
    if-le v4, v5, :cond_11

    .line 375
    .line 376
    const/16 v6, 0x10

    .line 377
    .line 378
    :cond_11
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 379
    .line 380
    .line 381
    move-result-object v4

    .line 382
    const-string v5, "android.hardware.type.automotive"

    .line 383
    .line 384
    invoke-virtual {v4, v5}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 385
    .line 386
    .line 387
    move-result v4

    .line 388
    const/16 v5, 0x402

    .line 389
    .line 390
    if-eqz v4, :cond_12

    .line 391
    .line 392
    invoke-static {v5, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    filled-new-array {v4}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    :goto_b
    move-object v10, v4

    .line 401
    goto :goto_c

    .line 402
    :cond_12
    const/16 v4, 0x101

    .line 403
    .line 404
    invoke-static {v4, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    const/16 v10, 0x201

    .line 409
    .line 410
    invoke-static {v10, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 411
    .line 412
    .line 413
    move-result-object v10

    .line 414
    const/16 v11, 0x202

    .line 415
    .line 416
    invoke-static {v11, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 417
    .line 418
    .line 419
    move-result-object v11

    .line 420
    invoke-static {v5, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 421
    .line 422
    .line 423
    move-result-object v5

    .line 424
    const/16 v12, 0x404

    .line 425
    .line 426
    invoke-static {v12, v6}, LO3/y;->b(II)Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 427
    .line 428
    .line 429
    move-result-object v6

    .line 430
    filled-new-array {v4, v10, v11, v5, v6}, [Landroid/media/MediaCodecInfo$CodecProfileLevel;

    .line 431
    .line 432
    .line 433
    move-result-object v4

    .line 434
    goto :goto_b

    .line 435
    :cond_13
    :goto_c
    array-length v4, v10

    .line 436
    const/4 v5, 0x0

    .line 437
    :goto_d
    if-ge v5, v4, :cond_1a

    .line 438
    .line 439
    aget-object v6, v10, v5

    .line 440
    .line 441
    iget v11, v6, Landroid/media/MediaCodecInfo$CodecProfileLevel;->profile:I

    .line 442
    .line 443
    if-ne v11, v2, :cond_14

    .line 444
    .line 445
    iget v6, v6, Landroid/media/MediaCodecInfo$CodecProfileLevel;->level:I

    .line 446
    .line 447
    if-ge v6, v3, :cond_16

    .line 448
    .line 449
    if-nez p3, :cond_14

    .line 450
    .line 451
    goto :goto_e

    .line 452
    :cond_14
    const/4 v6, 0x2

    .line 453
    :cond_15
    const/16 v18, 0x1

    .line 454
    .line 455
    goto :goto_11

    .line 456
    :cond_16
    :goto_e
    invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    move-result v6

    .line 460
    if-eqz v6, :cond_18

    .line 461
    .line 462
    const/4 v6, 0x2

    .line 463
    if-ne v6, v2, :cond_19

    .line 464
    .line 465
    sget-object v11, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 466
    .line 467
    const-string v12, "sailfish"

    .line 468
    .line 469
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 470
    .line 471
    .line 472
    move-result v12

    .line 473
    if-nez v12, :cond_17

    .line 474
    .line 475
    const-string v12, "marlin"

    .line 476
    .line 477
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v11

    .line 481
    if-eqz v11, :cond_19

    .line 482
    .line 483
    :cond_17
    const/4 v11, 0x1

    .line 484
    goto :goto_f

    .line 485
    :cond_18
    const/4 v6, 0x2

    .line 486
    :cond_19
    const/4 v11, 0x0

    .line 487
    :goto_f
    if-nez v11, :cond_15

    .line 488
    .line 489
    goto/16 :goto_0

    .line 490
    .line 491
    :goto_10
    return v18

    .line 492
    :goto_11
    add-int/lit8 v5, v5, 0x1

    .line 493
    .line 494
    goto :goto_d

    .line 495
    :cond_1a
    new-instance v2, Ljava/lang/StringBuilder;

    .line 496
    .line 497
    const-string v3, "codec.profileLevel, "

    .line 498
    .line 499
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    iget-object v1, v1, Lz3/r;->k:Ljava/lang/String;

    .line 503
    .line 504
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 505
    .line 506
    .line 507
    const-string v1, ", "

    .line 508
    .line 509
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 510
    .line 511
    .line 512
    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    .line 514
    .line 515
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 516
    .line 517
    .line 518
    move-result-object v1

    .line 519
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    const/16 v17, 0x0

    .line 523
    .line 524
    return v17

    .line 525
    :sswitch_data_0
    .sparse-switch
        -0x631b55f6 -> :sswitch_2
        -0x63185e82 -> :sswitch_1
        0x4f62373a -> :sswitch_0
    .end sparse-switch

    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Lz3/r;)Z
    .locals 2

    .line 1
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "audio/flac"

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget p1, p1, Lz3/r;->I:I

    .line 12
    .line 13
    const/16 v0, 0x16

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v0, 0x22

    .line 20
    .line 21
    if-ge p1, v0, :cond_1

    .line 22
    .line 23
    iget-object p0, p0, LO3/r;->a:Ljava/lang/String;

    .line 24
    .line 25
    const-string p1, "c2.android.flac.decoder"

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 37
    return p0
.end method

.method public final e(Landroid/content/Context;Lz3/r;)Z
    .locals 7

    .line 1
    iget-object v0, p2, Lz3/r;->o:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LO3/r;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    invoke-static {p2}, LO3/y;->c(Lz3/r;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move v0, v3

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    move v0, v2

    .line 27
    :goto_1
    if-nez v0, :cond_2

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_2
    invoke-virtual {p0, p1, p2, v2}, LO3/r;->c(Landroid/content/Context;Lz3/r;Z)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_3

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_3
    invoke-virtual {p0, p2}, LO3/r;->d(Lz3/r;)Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-nez p1, :cond_4

    .line 42
    .line 43
    :goto_2
    return v3

    .line 44
    :cond_4
    iget-boolean p1, p0, LO3/r;->i:Z

    .line 45
    .line 46
    if-eqz p1, :cond_6

    .line 47
    .line 48
    iget p1, p2, Lz3/r;->v:I

    .line 49
    .line 50
    if-lez p1, :cond_11

    .line 51
    .line 52
    iget v0, p2, Lz3/r;->w:I

    .line 53
    .line 54
    if-gtz v0, :cond_5

    .line 55
    .line 56
    goto/16 :goto_5

    .line 57
    .line 58
    :cond_5
    iget p2, p2, Lz3/r;->z:F

    .line 59
    .line 60
    float-to-double v1, p2

    .line 61
    invoke-virtual {p0, p1, v0, v1, v2}, LO3/r;->g(IID)Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    return p0

    .line 66
    :cond_6
    iget-object p1, p0, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 67
    .line 68
    const/4 v0, -0x1

    .line 69
    iget v4, p2, Lz3/r;->H:I

    .line 70
    .line 71
    if-eq v4, v0, :cond_9

    .line 72
    .line 73
    if-nez p1, :cond_7

    .line 74
    .line 75
    const-string p1, "sampleRate.caps"

    .line 76
    .line 77
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    return v3

    .line 81
    :cond_7
    invoke-virtual {p1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    if-nez v5, :cond_8

    .line 86
    .line 87
    const-string p1, "sampleRate.aCaps"

    .line 88
    .line 89
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return v3

    .line 93
    :cond_8
    invoke-virtual {v5, v4}, Landroid/media/MediaCodecInfo$AudioCapabilities;->isSampleRateSupported(I)Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-nez v5, :cond_9

    .line 98
    .line 99
    new-instance p1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string p2, "sampleRate.support, "

    .line 102
    .line 103
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    return v3

    .line 117
    :cond_9
    iget p2, p2, Lz3/r;->G:I

    .line 118
    .line 119
    if-eq p2, v0, :cond_11

    .line 120
    .line 121
    if-nez p1, :cond_a

    .line 122
    .line 123
    const-string p1, "channelCount.caps"

    .line 124
    .line 125
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    return v3

    .line 129
    :cond_a
    invoke-virtual {p1}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getAudioCapabilities()Landroid/media/MediaCodecInfo$AudioCapabilities;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    if-nez p1, :cond_b

    .line 134
    .line 135
    const-string p1, "channelCount.aCaps"

    .line 136
    .line 137
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return v3

    .line 141
    :cond_b
    invoke-virtual {p1}, Landroid/media/MediaCodecInfo$AudioCapabilities;->getMaxInputChannelCount()I

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    if-gt p1, v2, :cond_10

    .line 146
    .line 147
    if-lez p1, :cond_c

    .line 148
    .line 149
    goto/16 :goto_4

    .line 150
    .line 151
    :cond_c
    const-string v0, "audio/mpeg"

    .line 152
    .line 153
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-nez v0, :cond_10

    .line 158
    .line 159
    const-string v0, "audio/3gpp"

    .line 160
    .line 161
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_10

    .line 166
    .line 167
    const-string v0, "audio/amr-wb"

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-nez v0, :cond_10

    .line 174
    .line 175
    const-string v0, "audio/mp4a-latm"

    .line 176
    .line 177
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    if-nez v0, :cond_10

    .line 182
    .line 183
    const-string v0, "audio/vorbis"

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_10

    .line 190
    .line 191
    const-string v0, "audio/opus"

    .line 192
    .line 193
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-nez v0, :cond_10

    .line 198
    .line 199
    const-string v0, "audio/raw"

    .line 200
    .line 201
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-nez v0, :cond_10

    .line 206
    .line 207
    const-string v0, "audio/flac"

    .line 208
    .line 209
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_10

    .line 214
    .line 215
    const-string v0, "audio/g711-alaw"

    .line 216
    .line 217
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_10

    .line 222
    .line 223
    const-string v0, "audio/g711-mlaw"

    .line 224
    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-nez v0, :cond_10

    .line 230
    .line 231
    const-string v0, "audio/gsm"

    .line 232
    .line 233
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_d

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_d
    const-string v0, "audio/ac3"

    .line 241
    .line 242
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_e

    .line 247
    .line 248
    const/4 v0, 0x6

    .line 249
    goto :goto_3

    .line 250
    :cond_e
    const-string v0, "audio/eac3"

    .line 251
    .line 252
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v0

    .line 256
    if-eqz v0, :cond_f

    .line 257
    .line 258
    const/16 v0, 0x10

    .line 259
    .line 260
    goto :goto_3

    .line 261
    :cond_f
    const/16 v0, 0x1e

    .line 262
    .line 263
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 264
    .line 265
    const-string v4, "AssumedMaxChannelAdjustment: "

    .line 266
    .line 267
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    iget-object v4, p0, LO3/r;->a:Ljava/lang/String;

    .line 271
    .line 272
    const-string v5, ", ["

    .line 273
    .line 274
    const-string v6, " to "

    .line 275
    .line 276
    invoke-static {v1, v4, v5, p1, v6}, LJ3/B;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 280
    .line 281
    .line 282
    const-string p1, "]"

    .line 283
    .line 284
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    invoke-static {p1}, LC3/x;->g(Ljava/lang/String;)V

    .line 292
    .line 293
    .line 294
    move p1, v0

    .line 295
    :cond_10
    :goto_4
    if-ge p1, p2, :cond_11

    .line 296
    .line 297
    new-instance p1, Ljava/lang/StringBuilder;

    .line 298
    .line 299
    const-string v0, "channelCount.support, "

    .line 300
    .line 301
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    invoke-virtual {p0, p1}, LO3/r;->h(Ljava/lang/String;)V

    .line 312
    .line 313
    .line 314
    return v3

    .line 315
    :cond_11
    :goto_5
    return v2
.end method

.method public final f(Lz3/r;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LO3/r;->i:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, LO3/r;->e:Z

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    invoke-static {p1}, LC3/l;->b(Lz3/r;)Landroid/util/Pair;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    const/16 p1, 0x2a

    .line 23
    .line 24
    if-ne p0, p1, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x1

    .line 27
    return p0

    .line 28
    :cond_1
    const/4 p0, 0x0

    .line 29
    return p0
.end method

.method public final g(IID)Z
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move-wide/from16 v3, p3

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    iget-object v6, v0, LO3/r;->d:Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 11
    .line 12
    if-nez v6, :cond_0

    .line 13
    .line 14
    const-string v1, "sizeAndRate.caps"

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return v5

    .line 20
    :cond_0
    const-string v7, "c2.mtk.avc.decoder.secure"

    .line 21
    .line 22
    iget-object v8, v0, LO3/r;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {v7, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    const-string v9, "@"

    .line 29
    .line 30
    const-string v10, "x"

    .line 31
    .line 32
    if-nez v7, :cond_1

    .line 33
    .line 34
    const-string v7, "OMX.sprd.h264.decoder.secure"

    .line 35
    .line 36
    invoke-virtual {v7, v8}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    if-eqz v7, :cond_2

    .line 41
    .line 42
    :cond_1
    const-wide/high16 v11, 0x403e000000000000L    # 30.0

    .line 43
    .line 44
    cmpl-double v7, v3, v11

    .line 45
    .line 46
    if-lez v7, :cond_2

    .line 47
    .line 48
    const-string v6, "sizeAndRate.workaround, "

    .line 49
    .line 50
    const-string v7, " "

    .line 51
    .line 52
    invoke-static {v6, v1, v8, v7, v10}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return v5

    .line 73
    :cond_2
    invoke-virtual {v6}, Landroid/media/MediaCodecInfo$CodecCapabilities;->getVideoCapabilities()Landroid/media/MediaCodecInfo$VideoCapabilities;

    .line 74
    .line 75
    .line 76
    move-result-object v6

    .line 77
    if-nez v6, :cond_3

    .line 78
    .line 79
    const-string v1, "sizeAndRate.vCaps"

    .line 80
    .line 81
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return v5

    .line 85
    :cond_3
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 86
    .line 87
    sget-object v11, LO3/s;->a:Ljava/lang/Boolean;

    .line 88
    .line 89
    const/4 v12, 0x2

    .line 90
    const/4 v13, 0x1

    .line 91
    if-eqz v11, :cond_4

    .line 92
    .line 93
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result v11

    .line 97
    if-eqz v11, :cond_4

    .line 98
    .line 99
    move/from16 v16, v5

    .line 100
    .line 101
    goto/16 :goto_5

    .line 102
    .line 103
    :cond_4
    invoke-virtual {v6}, Landroid/media/MediaCodecInfo$VideoCapabilities;->getSupportedPerformancePoints()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    if-eqz v11, :cond_5

    .line 108
    .line 109
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-eqz v14, :cond_6

    .line 114
    .line 115
    :cond_5
    move/from16 v16, v5

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_6
    new-instance v14, Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 119
    .line 120
    double-to-int v15, v3

    .line 121
    invoke-direct {v14, v1, v2, v15}, Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;-><init>(III)V

    .line 122
    .line 123
    .line 124
    move v15, v5

    .line 125
    move/from16 v16, v15

    .line 126
    .line 127
    :goto_0
    invoke-interface {v11}, Ljava/util/List;->size()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-ge v15, v5, :cond_8

    .line 132
    .line 133
    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    check-cast v5, Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;

    .line 138
    .line 139
    invoke-virtual {v5, v14}, Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;->covers(Landroid/media/MediaCodecInfo$VideoCapabilities$PerformancePoint;)Z

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    if-eqz v5, :cond_7

    .line 144
    .line 145
    move v5, v12

    .line 146
    goto :goto_1

    .line 147
    :cond_7
    add-int/lit8 v15, v15, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_8
    move v5, v13

    .line 151
    :goto_1
    if-ne v5, v13, :cond_d

    .line 152
    .line 153
    sget-object v11, LO3/s;->a:Ljava/lang/Boolean;

    .line 154
    .line 155
    if-nez v11, :cond_d

    .line 156
    .line 157
    const/16 v11, 0x25

    .line 158
    .line 159
    if-lt v7, v11, :cond_a

    .line 160
    .line 161
    :cond_9
    move/from16 v7, v16

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_a
    invoke-static {v13}, LO3/s$a;->a(Z)I

    .line 165
    .line 166
    .line 167
    move-result v11

    .line 168
    const/16 v14, 0x23

    .line 169
    .line 170
    if-lt v7, v14, :cond_c

    .line 171
    .line 172
    if-ne v11, v13, :cond_9

    .line 173
    .line 174
    :cond_b
    :goto_2
    move v7, v13

    .line 175
    goto :goto_3

    .line 176
    :cond_c
    invoke-static/range {v16 .. v16}, LO3/s$a;->a(Z)I

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    if-ne v7, v12, :cond_b

    .line 181
    .line 182
    if-ne v11, v13, :cond_9

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :goto_3
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 186
    .line 187
    .line 188
    move-result-object v11

    .line 189
    sput-object v11, LO3/s;->a:Ljava/lang/Boolean;

    .line 190
    .line 191
    if-eqz v7, :cond_d

    .line 192
    .line 193
    :goto_4
    move/from16 v5, v16

    .line 194
    .line 195
    :cond_d
    :goto_5
    if-ne v5, v12, :cond_e

    .line 196
    .line 197
    goto/16 :goto_7

    .line 198
    .line 199
    :cond_e
    if-ne v5, v13, :cond_f

    .line 200
    .line 201
    const-string v5, "sizeAndRate.cover, "

    .line 202
    .line 203
    invoke-static {v5, v1, v10, v2, v9}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    return v16

    .line 218
    :cond_f
    invoke-static {v6, v1, v2, v3, v4}, LO3/r;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 219
    .line 220
    .line 221
    move-result v5

    .line 222
    if-nez v5, :cond_13

    .line 223
    .line 224
    if-ge v1, v2, :cond_12

    .line 225
    .line 226
    const-string v5, "OMX.MTK.VIDEO.DECODER.HEVC"

    .line 227
    .line 228
    invoke-virtual {v5, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    if-eqz v5, :cond_10

    .line 233
    .line 234
    const-string v5, "mcv5a"

    .line 235
    .line 236
    sget-object v7, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 237
    .line 238
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_10

    .line 243
    .line 244
    goto :goto_6

    .line 245
    :cond_10
    invoke-static {v6, v2, v1, v3, v4}, LO3/r;->a(Landroid/media/MediaCodecInfo$VideoCapabilities;IID)Z

    .line 246
    .line 247
    .line 248
    move-result v5

    .line 249
    if-nez v5, :cond_11

    .line 250
    .line 251
    goto :goto_6

    .line 252
    :cond_11
    const-string v5, "sizeAndRate.rotated, "

    .line 253
    .line 254
    invoke-static {v5, v1, v10, v2, v9}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    const-string v2, "AssumedSupport ["

    .line 266
    .line 267
    const-string v3, "] ["

    .line 268
    .line 269
    const-string v4, ", "

    .line 270
    .line 271
    invoke-static {v2, v1, v3, v8, v4}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    iget-object v0, v0, LO3/r;->b:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    sget-object v0, LC3/d0;->e:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    const-string v0, "]"

    .line 289
    .line 290
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 291
    .line 292
    .line 293
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    return v13

    .line 301
    :cond_12
    :goto_6
    const-string v5, "sizeAndRate.support, "

    .line 302
    .line 303
    invoke-static {v5, v1, v10, v2, v9}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    invoke-virtual {v0, v1}, LO3/r;->h(Ljava/lang/String;)V

    .line 315
    .line 316
    .line 317
    return v16

    .line 318
    :cond_13
    :goto_7
    return v13
.end method

.method public final h(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "NoSupport ["

    .line 2
    .line 3
    const-string v1, "] ["

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, LO3/r;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string v0, ", "

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, LO3/r;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    sget-object p0, LC3/d0;->e:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, "]"

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, LC3/x;->b(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LO3/r;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

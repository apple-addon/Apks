.class public final Lcom/apple/android/music/playback/util/AudioRendererUtil;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field private static final TAG:Ljava/lang/String; = "AudioRendererUtil"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static calculateVolumeFromLoudness(FF)F
    .locals 6

    .line 1
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sub-float/2addr p1, p0

    .line 17
    const/high16 p0, 0x41a00000    # 20.0f

    .line 18
    .line 19
    div-float/2addr p1, p0

    .line 20
    float-to-double p0, p1

    .line 21
    const-wide/high16 v2, 0x4024000000000000L    # 10.0

    .line 22
    .line 23
    invoke-static {v2, v3, p0, p1}, Ljava/lang/Math;->pow(DD)D

    .line 24
    .line 25
    .line 26
    move-result-wide p0

    .line 27
    double-to-float p0, p0

    .line 28
    float-to-double v2, p0

    .line 29
    const-wide/high16 v4, 0x3ff0000000000000L    # 1.0

    .line 30
    .line 31
    cmpl-double p1, v2, v4

    .line 32
    .line 33
    if-lez p1, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const-wide/16 v0, 0x0

    .line 37
    .line 38
    cmpg-double p1, v2, v0

    .line 39
    .line 40
    if-gez p1, :cond_2

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    move v1, p0

    .line 45
    :cond_3
    :goto_0
    return v1
.end method

.method public static equalsFormatForReconfiguration(Lcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/Format;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_4

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-class v2, Lcom/google/android/exoplayer2/Format;

    .line 11
    .line 12
    if-eq v1, v2, :cond_0

    .line 13
    .line 14
    goto/16 :goto_1

    .line 15
    .line 16
    :cond_0
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 17
    .line 18
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->bitDepth:I

    .line 19
    .line 20
    if-ne v1, v2, :cond_4

    .line 21
    .line 22
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->width:I

    .line 23
    .line 24
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->width:I

    .line 25
    .line 26
    if-ne v1, v2, :cond_4

    .line 27
    .line 28
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->height:I

    .line 29
    .line 30
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->height:I

    .line 31
    .line 32
    if-ne v1, v2, :cond_4

    .line 33
    .line 34
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 35
    .line 36
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->frameRate:F

    .line 37
    .line 38
    cmpl-float v1, v1, v2

    .line 39
    .line 40
    if-nez v1, :cond_4

    .line 41
    .line 42
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 43
    .line 44
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->rotationDegrees:I

    .line 45
    .line 46
    if-ne v1, v2, :cond_4

    .line 47
    .line 48
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 49
    .line 50
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->pixelWidthHeightRatio:F

    .line 51
    .line 52
    cmpl-float v1, v1, v2

    .line 53
    .line 54
    if-nez v1, :cond_4

    .line 55
    .line 56
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 57
    .line 58
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->stereoMode:I

    .line 59
    .line 60
    if-ne v1, v2, :cond_4

    .line 61
    .line 62
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 63
    .line 64
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->channelCount:I

    .line 65
    .line 66
    if-ne v1, v2, :cond_4

    .line 67
    .line 68
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 69
    .line 70
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->sampleRate:I

    .line 71
    .line 72
    if-ne v1, v2, :cond_4

    .line 73
    .line 74
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 75
    .line 76
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->pcmEncoding:I

    .line 77
    .line 78
    if-ne v1, v2, :cond_4

    .line 79
    .line 80
    iget-wide v1, p0, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 81
    .line 82
    iget-wide v3, p1, Lcom/google/android/exoplayer2/Format;->subsampleOffsetUs:J

    .line 83
    .line 84
    cmp-long v1, v1, v3

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 89
    .line 90
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->selectionFlags:I

    .line 91
    .line 92
    if-ne v1, v2, :cond_4

    .line 93
    .line 94
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->id:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_4

    .line 103
    .line 104
    iget v1, p0, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 105
    .line 106
    iget v2, p1, Lcom/google/android/exoplayer2/Format;->accessibilityChannel:I

    .line 107
    .line 108
    if-ne v1, v2, :cond_4

    .line 109
    .line 110
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 111
    .line 112
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->containerMimeType:Ljava/lang/String;

    .line 113
    .line 114
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_4

    .line 119
    .line 120
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->sampleMimeType:Ljava/lang/String;

    .line 123
    .line 124
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_4

    .line 129
    .line 130
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->codecs:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_4

    .line 139
    .line 140
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 141
    .line 142
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->drmInitData:Lcom/google/android/exoplayer2/drm/DrmInitData;

    .line 143
    .line 144
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-eqz v1, :cond_4

    .line 149
    .line 150
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 151
    .line 152
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->colorInfo:Lcom/google/android/exoplayer2/video/ColorInfo;

    .line 153
    .line 154
    invoke-static {v1, v2}, Lcom/google/android/exoplayer2/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_4

    .line 159
    .line 160
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 161
    .line 162
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->projectionData:[B

    .line 163
    .line 164
    invoke-static {v1, v2}, Ljava/util/Arrays;->equals([B[B)Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-eqz v1, :cond_4

    .line 169
    .line 170
    iget-object v1, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 171
    .line 172
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    iget-object v2, p1, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 177
    .line 178
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    if-eq v1, v2, :cond_1

    .line 183
    .line 184
    goto :goto_1

    .line 185
    :cond_1
    move v1, v0

    .line 186
    :goto_0
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 187
    .line 188
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-ge v1, v2, :cond_3

    .line 193
    .line 194
    iget-object v2, p0, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 195
    .line 196
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    check-cast v2, [B

    .line 201
    .line 202
    iget-object v3, p1, Lcom/google/android/exoplayer2/Format;->initializationData:Ljava/util/List;

    .line 203
    .line 204
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    check-cast v3, [B

    .line 209
    .line 210
    invoke-static {v2, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    if-nez v2, :cond_2

    .line 215
    .line 216
    return v0

    .line 217
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_3
    const/4 p0, 0x1

    .line 221
    return p0

    .line 222
    :cond_4
    :goto_1
    return v0
.end method

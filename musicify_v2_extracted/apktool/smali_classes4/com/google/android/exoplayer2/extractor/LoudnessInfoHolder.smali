.class public final Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u000cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@BX\u0086\u000e\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;",
        "",
        "<init>",
        "()V",
        "normalizationInfo",
        "Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;",
        "value",
        "",
        "loudness",
        "getLoudness",
        "()F",
        "setFromMetadata",
        "",
        "metadata",
        "Lcom/google/android/exoplayer2/metadata/Metadata;",
        "setFromComment",
        "data",
        "",
        "hasLoudnessInfo",
        "Companion",
        "ExoPlayerCore_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;

.field private static final LOUDNESS_COMMENT_PATTERN:Ljava/lang/String; = "^ ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})"

.field private static final LOUDNESS_DESCRIPTION:Ljava/lang/String; = "iTunNORM"

.field private static final LOUDNESS_DOMAIN:Ljava/lang/String; = "com.apple.iTunes"

.field private static final REFERENCE_LOUDNESS_LUFS:F = -16.0f

.field private static final TAG:Ljava/lang/String;

.field private static final kNormalizationPowerGainCoeff:F = 1000.0f


# instance fields
.field private loudness:F

.field private normalizationInfo:Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->Companion:Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion;

    .line 8
    .line 9
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 10
    .line 11
    const-class v1, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->TAG:Ljava/lang/String;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 5
    .line 6
    iput v0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->loudness:F

    .line 7
    .line 8
    return-void
.end method

.method private final setFromComment(Ljava/lang/String;)Z
    .locals 10

    .line 1
    const-string v0, "^ ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "compile(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "input"

    .line 13
    .line 14
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "matcher(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-static {v0, v1, p1}, LGj/p;->d(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LGj/k;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto/16 :goto_0

    .line 34
    .line 35
    :cond_0
    :try_start_0
    invoke-virtual {p1}, LGj/k;->b()Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1}, LGj/k;->b()Ljava/util/List;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lbi/a;

    .line 44
    .line 45
    invoke-virtual {p1}, Lbi/a;->d()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    check-cast v0, Lbi/c;

    .line 50
    .line 51
    new-instance v2, Lbi/c$d;

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    invoke-direct {v2, v0, v3, p1}, Lbi/c$d;-><init>(Lbi/c;II)V

    .line 55
    .line 56
    .line 57
    new-instance v4, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Ljava/lang/String;

    .line 64
    .line 65
    const/16 v0, 0x10

    .line 66
    .line 67
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    invoke-virtual {v2, v3}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    check-cast v5, Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v5, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    filled-new-array {p1, v5}, [I

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    const/4 p1, 0x2

    .line 86
    invoke-virtual {v2, p1}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Ljava/lang/String;

    .line 91
    .line 92
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    const/4 v6, 0x3

    .line 97
    invoke-virtual {v2, v6}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {v6, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    filled-new-array {p1, v6}, [I

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    const/4 p1, 0x4

    .line 112
    invoke-virtual {v2, p1}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Ljava/lang/String;

    .line 117
    .line 118
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    const/4 v7, 0x5

    .line 123
    invoke-virtual {v2, v7}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v7

    .line 127
    check-cast v7, Ljava/lang/String;

    .line 128
    .line 129
    invoke-static {v7, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    filled-new-array {p1, v7}, [I

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    const/4 p1, 0x6

    .line 138
    invoke-virtual {v2, p1}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    check-cast p1, Ljava/lang/String;

    .line 143
    .line 144
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    const/4 v8, 0x7

    .line 149
    invoke-virtual {v2, v8}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v8

    .line 153
    check-cast v8, Ljava/lang/String;

    .line 154
    .line 155
    invoke-static {v8, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    filled-new-array {p1, v8}, [I

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    const/16 p1, 0x8

    .line 164
    .line 165
    invoke-virtual {v2, p1}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    check-cast p1, Ljava/lang/String;

    .line 170
    .line 171
    invoke-static {p1, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    const/16 v9, 0x9

    .line 176
    .line 177
    invoke-virtual {v2, v9}, Lbi/c$d;->get(I)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    check-cast v2, Ljava/lang/String;

    .line 182
    .line 183
    invoke-static {v2, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    filled-new-array {p1, v0}, [I

    .line 188
    .line 189
    .line 190
    move-result-object v9

    .line 191
    invoke-direct/range {v4 .. v9}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;-><init>([I[I[I[I[I)V

    .line 192
    .line 193
    .line 194
    iput-object v4, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->normalizationInfo:Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 195
    .line 196
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->getAvgPerceivedPowerCoeff()[I

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    aget p1, p1, v1

    .line 201
    .line 202
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->getAvgPerceivedPowerCoeff()[I

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    aget v0, v0, v3

    .line 207
    .line 208
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    int-to-float p1, p1

    .line 213
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->getPeakAmplitude()[I

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    aget v0, v0, v1

    .line 218
    .line 219
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->getPeakAmplitude()[I

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    aget v2, v2, v3

    .line 224
    .line 225
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    int-to-float v0, v0

    .line 230
    invoke-virtual {v4}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    const/4 v2, 0x0

    .line 234
    cmpg-float v4, p1, v2

    .line 235
    .line 236
    if-gtz v4, :cond_1

    .line 237
    .line 238
    goto :goto_0

    .line 239
    :cond_1
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 240
    .line 241
    div-float/2addr v4, p1

    .line 242
    float-to-double v4, v4

    .line 243
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 244
    .line 245
    .line 246
    move-result-wide v4

    .line 247
    double-to-float p1, v4

    .line 248
    cmpl-float v2, v0, v2

    .line 249
    .line 250
    if-lez v2, :cond_2

    .line 251
    .line 252
    mul-float v2, p1, v0

    .line 253
    .line 254
    const v4, 0x46e42000    # 29200.0f

    .line 255
    .line 256
    .line 257
    cmpl-float v2, v2, v4

    .line 258
    .line 259
    if-ltz v2, :cond_2

    .line 260
    .line 261
    div-float p1, v4, v0

    .line 262
    .line 263
    :cond_2
    float-to-double v4, p1

    .line 264
    invoke-static {v4, v5}, Ljava/lang/Math;->log10(D)D

    .line 265
    .line 266
    .line 267
    move-result-wide v4

    .line 268
    double-to-float v0, v4

    .line 269
    const/high16 v2, 0x41a00000    # 20.0f

    .line 270
    .line 271
    mul-float/2addr v0, v2

    .line 272
    const/high16 v2, -0x3e800000    # -16.0f

    .line 273
    .line 274
    sub-float/2addr v2, v0

    .line 275
    const/16 v0, 0xa

    .line 276
    .line 277
    int-to-float v0, v0

    .line 278
    mul-float/2addr v2, v0

    .line 279
    float-to-double v4, v2

    .line 280
    invoke-static {v4, v5}, Ljava/lang/Math;->rint(D)D

    .line 281
    .line 282
    .line 283
    move-result-wide v4

    .line 284
    double-to-float v2, v4

    .line 285
    div-float/2addr v2, v0

    .line 286
    iput v2, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->loudness:F

    .line 287
    .line 288
    const-string p0, "%5.2f"

    .line 289
    .line 290
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p1

    .line 302
    invoke-static {p0, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 303
    .line 304
    .line 305
    return v3

    .line 306
    :catch_0
    :goto_0
    return v1
.end method


# virtual methods
.method public final getLoudness()F
    .locals 0

    .line 1
    iget p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->loudness:F

    .line 2
    .line 3
    return p0
.end method

.method public final hasLoudnessInfo()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->normalizationInfo:Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder$Companion$NormalizationData;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->loudness:F

    .line 6
    .line 7
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    return p0
.end method

.method public final setFromMetadata(Lcom/google/android/exoplayer2/metadata/Metadata;)Z
    .locals 6

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/google/android/exoplayer2/metadata/Metadata;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move v2, v1

    .line 12
    :goto_0
    if-ge v2, v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1, v2}, Lcom/google/android/exoplayer2/metadata/Metadata;->get(I)Lcom/google/android/exoplayer2/metadata/Metadata$Entry;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    instance-of v4, v3, Lcom/google/android/exoplayer2/metadata/id3/InternalFrame;

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    check-cast v3, Lcom/google/android/exoplayer2/metadata/id3/InternalFrame;

    .line 23
    .line 24
    iget-object v4, v3, Lcom/google/android/exoplayer2/metadata/id3/InternalFrame;->domain:Ljava/lang/String;

    .line 25
    .line 26
    const-string v5, "com.apple.iTunes"

    .line 27
    .line 28
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    iget-object v4, v3, Lcom/google/android/exoplayer2/metadata/id3/InternalFrame;->description:Ljava/lang/String;

    .line 35
    .line 36
    const-string v5, "iTunNORM"

    .line 37
    .line 38
    invoke-virtual {v5, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_0

    .line 43
    .line 44
    iget-object v3, v3, Lcom/google/android/exoplayer2/metadata/id3/InternalFrame;->text:Ljava/lang/String;

    .line 45
    .line 46
    const-string v4, "text"

    .line 47
    .line 48
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-direct {p0, v3}, Lcom/google/android/exoplayer2/extractor/LoudnessInfoHolder;->setFromComment(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_0

    .line 56
    .line 57
    const/4 p0, 0x1

    .line 58
    return p0

    .line 59
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    return v1
.end method

.class public final enum Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation runtime Lcom/google/gson/annotations/JsonAdapter;
    value = Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason$Adapter;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason$Adapter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum c:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum d:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum e:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum f:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum g:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum h:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum i:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum j:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum k:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum l:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum m:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum n:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum o:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum p:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum q:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum r:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum s:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum t:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum u:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum v:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum w:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final enum x:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

.field public static final synthetic y:[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "ContainerNotSupported"

    .line 5
    .line 6
    const-string v3, "CONTAINERNOTSUPPORTED"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->b:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "VideoCodecNotSupported"

    .line 17
    .line 18
    const-string v3, "VIDEOCODECNOTSUPPORTED"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->c:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "AudioCodecNotSupported"

    .line 29
    .line 30
    const-string v3, "AUDIOCODECNOTSUPPORTED"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->d:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 36
    .line 37
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "ContainerBitrateExceedsLimit"

    .line 41
    .line 42
    const-string v3, "CONTAINERBITRATEEXCEEDSLIMIT"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->e:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 48
    .line 49
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "AudioBitrateNotSupported"

    .line 53
    .line 54
    const-string v3, "AUDIOBITRATENOTSUPPORTED"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->f:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 60
    .line 61
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "AudioChannelsNotSupported"

    .line 65
    .line 66
    const-string v3, "AUDIOCHANNELSNOTSUPPORTED"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->g:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 72
    .line 73
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "VideoResolutionNotSupported"

    .line 77
    .line 78
    const-string v3, "VIDEORESOLUTIONNOTSUPPORTED"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->h:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 84
    .line 85
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "UnknownVideoStreamInfo"

    .line 89
    .line 90
    const-string v3, "UNKNOWNVIDEOSTREAMINFO"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->i:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 96
    .line 97
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 98
    .line 99
    const/16 v1, 0x8

    .line 100
    .line 101
    const-string v2, "UnknownAudioStreamInfo"

    .line 102
    .line 103
    const-string v3, "UNKNOWNAUDIOSTREAMINFO"

    .line 104
    .line 105
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 106
    .line 107
    .line 108
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->j:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 109
    .line 110
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 111
    .line 112
    const/16 v1, 0x9

    .line 113
    .line 114
    const-string v2, "AudioProfileNotSupported"

    .line 115
    .line 116
    const-string v3, "AUDIOPROFILENOTSUPPORTED"

    .line 117
    .line 118
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->k:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 122
    .line 123
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 124
    .line 125
    const/16 v1, 0xa

    .line 126
    .line 127
    const-string v2, "AudioSampleRateNotSupported"

    .line 128
    .line 129
    const-string v3, "AUDIOSAMPLERATENOTSUPPORTED"

    .line 130
    .line 131
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 132
    .line 133
    .line 134
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->l:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 135
    .line 136
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 137
    .line 138
    const/16 v1, 0xb

    .line 139
    .line 140
    const-string v2, "AnamorphicVideoNotSupported"

    .line 141
    .line 142
    const-string v3, "ANAMORPHICVIDEONOTSUPPORTED"

    .line 143
    .line 144
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->m:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 148
    .line 149
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 150
    .line 151
    const/16 v1, 0xc

    .line 152
    .line 153
    const-string v2, "InterlacedVideoNotSupported"

    .line 154
    .line 155
    const-string v3, "INTERLACEDVIDEONOTSUPPORTED"

    .line 156
    .line 157
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 158
    .line 159
    .line 160
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->n:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 161
    .line 162
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 163
    .line 164
    const/16 v1, 0xd

    .line 165
    .line 166
    const-string v2, "SecondaryAudioNotSupported"

    .line 167
    .line 168
    const-string v3, "SECONDARYAUDIONOTSUPPORTED"

    .line 169
    .line 170
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 171
    .line 172
    .line 173
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->o:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 174
    .line 175
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 176
    .line 177
    const/16 v1, 0xe

    .line 178
    .line 179
    const-string v2, "RefFramesNotSupported"

    .line 180
    .line 181
    const-string v3, "REFFRAMESNOTSUPPORTED"

    .line 182
    .line 183
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 184
    .line 185
    .line 186
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->p:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 187
    .line 188
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 189
    .line 190
    const/16 v1, 0xf

    .line 191
    .line 192
    const-string v2, "VideoBitDepthNotSupported"

    .line 193
    .line 194
    const-string v3, "VIDEOBITDEPTHNOTSUPPORTED"

    .line 195
    .line 196
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 197
    .line 198
    .line 199
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->q:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 200
    .line 201
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 202
    .line 203
    const/16 v1, 0x10

    .line 204
    .line 205
    const-string v2, "VideoBitrateNotSupported"

    .line 206
    .line 207
    const-string v3, "VIDEOBITRATENOTSUPPORTED"

    .line 208
    .line 209
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 210
    .line 211
    .line 212
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->r:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 213
    .line 214
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 215
    .line 216
    const/16 v1, 0x11

    .line 217
    .line 218
    const-string v2, "VideoFramerateNotSupported"

    .line 219
    .line 220
    const-string v3, "VIDEOFRAMERATENOTSUPPORTED"

    .line 221
    .line 222
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 223
    .line 224
    .line 225
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->s:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 226
    .line 227
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 228
    .line 229
    const/16 v1, 0x12

    .line 230
    .line 231
    const-string v2, "VideoLevelNotSupported"

    .line 232
    .line 233
    const-string v3, "VIDEOLEVELNOTSUPPORTED"

    .line 234
    .line 235
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 236
    .line 237
    .line 238
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->t:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 239
    .line 240
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 241
    .line 242
    const/16 v1, 0x13

    .line 243
    .line 244
    const-string v2, "VideoProfileNotSupported"

    .line 245
    .line 246
    const-string v3, "VIDEOPROFILENOTSUPPORTED"

    .line 247
    .line 248
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 249
    .line 250
    .line 251
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->u:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 252
    .line 253
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 254
    .line 255
    const/16 v1, 0x14

    .line 256
    .line 257
    const-string v2, "AudioBitDepthNotSupported"

    .line 258
    .line 259
    const-string v3, "AUDIOBITDEPTHNOTSUPPORTED"

    .line 260
    .line 261
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 262
    .line 263
    .line 264
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->v:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 265
    .line 266
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 267
    .line 268
    const/16 v1, 0x15

    .line 269
    .line 270
    const-string v2, "SubtitleCodecNotSupported"

    .line 271
    .line 272
    const-string v3, "SUBTITLECODECNOTSUPPORTED"

    .line 273
    .line 274
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 275
    .line 276
    .line 277
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->w:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 278
    .line 279
    new-instance v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 280
    .line 281
    const/16 v1, 0x16

    .line 282
    .line 283
    const-string v2, "DirectPlayError"

    .line 284
    .line 285
    const-string v3, "DIRECTPLAYERROR"

    .line 286
    .line 287
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 288
    .line 289
    .line 290
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->x:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 291
    .line 292
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->a()[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    sput-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->y:[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 297
    .line 298
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;
    .locals 3

    .line 1
    const/16 v0, 0x17

    .line 2
    .line 3
    new-array v0, v0, [Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 4
    .line 5
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->b:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    aput-object v1, v0, v2

    .line 9
    .line 10
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->c:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->d:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    aput-object v1, v0, v2

    .line 19
    .line 20
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->e:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 21
    .line 22
    const/4 v2, 0x3

    .line 23
    aput-object v1, v0, v2

    .line 24
    .line 25
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->f:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 26
    .line 27
    const/4 v2, 0x4

    .line 28
    aput-object v1, v0, v2

    .line 29
    .line 30
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->g:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    aput-object v1, v0, v2

    .line 34
    .line 35
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->h:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 36
    .line 37
    const/4 v2, 0x6

    .line 38
    aput-object v1, v0, v2

    .line 39
    .line 40
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->i:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 41
    .line 42
    const/4 v2, 0x7

    .line 43
    aput-object v1, v0, v2

    .line 44
    .line 45
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->j:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 46
    .line 47
    const/16 v2, 0x8

    .line 48
    .line 49
    aput-object v1, v0, v2

    .line 50
    .line 51
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->k:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 52
    .line 53
    const/16 v2, 0x9

    .line 54
    .line 55
    aput-object v1, v0, v2

    .line 56
    .line 57
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->l:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 58
    .line 59
    const/16 v2, 0xa

    .line 60
    .line 61
    aput-object v1, v0, v2

    .line 62
    .line 63
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->m:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 64
    .line 65
    const/16 v2, 0xb

    .line 66
    .line 67
    aput-object v1, v0, v2

    .line 68
    .line 69
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->n:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 70
    .line 71
    const/16 v2, 0xc

    .line 72
    .line 73
    aput-object v1, v0, v2

    .line 74
    .line 75
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->o:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 76
    .line 77
    const/16 v2, 0xd

    .line 78
    .line 79
    aput-object v1, v0, v2

    .line 80
    .line 81
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->p:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 82
    .line 83
    const/16 v2, 0xe

    .line 84
    .line 85
    aput-object v1, v0, v2

    .line 86
    .line 87
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->q:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 88
    .line 89
    const/16 v2, 0xf

    .line 90
    .line 91
    aput-object v1, v0, v2

    .line 92
    .line 93
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->r:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 94
    .line 95
    const/16 v2, 0x10

    .line 96
    .line 97
    aput-object v1, v0, v2

    .line 98
    .line 99
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->s:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 100
    .line 101
    const/16 v2, 0x11

    .line 102
    .line 103
    aput-object v1, v0, v2

    .line 104
    .line 105
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->t:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 106
    .line 107
    const/16 v2, 0x12

    .line 108
    .line 109
    aput-object v1, v0, v2

    .line 110
    .line 111
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->u:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 112
    .line 113
    const/16 v2, 0x13

    .line 114
    .line 115
    aput-object v1, v0, v2

    .line 116
    .line 117
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->v:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 118
    .line 119
    const/16 v2, 0x14

    .line 120
    .line 121
    aput-object v1, v0, v2

    .line 122
    .line 123
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->w:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 124
    .line 125
    const/16 v2, 0x15

    .line 126
    .line 127
    aput-object v1, v0, v2

    .line 128
    .line 129
    sget-object v1, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->x:Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 130
    .line 131
    const/16 v2, 0x16

    .line 132
    .line 133
    aput-object v1, v0, v2

    .line 134
    .line 135
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;
    .locals 5

    .line 1
    invoke-static {}, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->values()[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    iget-object v4, v3, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->y:[Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/eby/io/swagger/client/model/TranscodeReason;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

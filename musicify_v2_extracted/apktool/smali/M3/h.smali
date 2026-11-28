.class public final LM3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/k$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/h$c;,
        LM3/h$b;,
        LM3/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LV3/k$a<",
        "LM3/g;",
        ">;"
    }
.end annotation


# static fields
.field public static final A:Ljava/util/regex/Pattern;

.field public static final A0:Ljava/util/regex/Pattern;

.field public static final B:Ljava/util/regex/Pattern;

.field public static final B0:Ljava/util/regex/Pattern;

.field public static final C:Ljava/util/regex/Pattern;

.field public static final C0:Ljava/util/regex/Pattern;

.field public static final D:Ljava/util/regex/Pattern;

.field public static final D0:Ljava/util/regex/Pattern;

.field public static final E:Ljava/util/regex/Pattern;

.field public static final E0:Ljava/util/regex/Pattern;

.field public static final F:Ljava/util/regex/Pattern;

.field public static final F0:Ljava/util/regex/Pattern;

.field public static final G:Ljava/util/regex/Pattern;

.field public static final G0:Ljava/util/regex/Pattern;

.field public static final H:Ljava/util/regex/Pattern;

.field public static final H0:Ljava/util/regex/Pattern;

.field public static final I:Ljava/util/regex/Pattern;

.field public static final J:Ljava/util/regex/Pattern;

.field public static final K:Ljava/util/regex/Pattern;

.field public static final L:Ljava/util/regex/Pattern;

.field public static final M:Ljava/util/regex/Pattern;

.field public static final N:Ljava/util/regex/Pattern;

.field public static final O:Ljava/util/regex/Pattern;

.field public static final P:Ljava/util/regex/Pattern;

.field public static final Q:Ljava/util/regex/Pattern;

.field public static final R:Ljava/util/regex/Pattern;

.field public static final S:Ljava/util/regex/Pattern;

.field public static final T:Ljava/util/regex/Pattern;

.field public static final U:Ljava/util/regex/Pattern;

.field public static final V:Ljava/util/regex/Pattern;

.field public static final W:Ljava/util/regex/Pattern;

.field public static final X:Ljava/util/regex/Pattern;

.field public static final Y:Ljava/util/regex/Pattern;

.field public static final Z:Ljava/util/regex/Pattern;

.field public static final a0:Ljava/util/regex/Pattern;

.field public static final b0:Ljava/util/regex/Pattern;

.field public static final c:Ljava/util/regex/Pattern;

.field public static final c0:Ljava/util/regex/Pattern;

.field public static final d:Ljava/util/regex/Pattern;

.field public static final d0:Ljava/util/regex/Pattern;

.field public static final e:Ljava/util/regex/Pattern;

.field public static final e0:Ljava/util/regex/Pattern;

.field public static final f:Ljava/util/regex/Pattern;

.field public static final f0:Ljava/util/regex/Pattern;

.field public static final g:Ljava/util/regex/Pattern;

.field public static final g0:Ljava/util/regex/Pattern;

.field public static final h:Ljava/util/regex/Pattern;

.field public static final h0:Ljava/util/regex/Pattern;

.field public static final i:Ljava/util/regex/Pattern;

.field public static final i0:Ljava/util/regex/Pattern;

.field public static final j:Ljava/util/regex/Pattern;

.field public static final j0:Ljava/util/regex/Pattern;

.field public static final k:Ljava/util/regex/Pattern;

.field public static final k0:Ljava/util/regex/Pattern;

.field public static final l:Ljava/util/regex/Pattern;

.field public static final l0:Ljava/util/regex/Pattern;

.field public static final m:Ljava/util/regex/Pattern;

.field public static final m0:Ljava/util/regex/Pattern;

.field public static final n:Ljava/util/regex/Pattern;

.field public static final n0:Ljava/util/regex/Pattern;

.field public static final o:Ljava/util/regex/Pattern;

.field public static final o0:Ljava/util/regex/Pattern;

.field public static final p:Ljava/util/regex/Pattern;

.field public static final p0:Ljava/util/regex/Pattern;

.field public static final q:Ljava/util/regex/Pattern;

.field public static final q0:Ljava/util/regex/Pattern;

.field public static final r:Ljava/util/regex/Pattern;

.field public static final r0:Ljava/util/regex/Pattern;

.field public static final s:Ljava/util/regex/Pattern;

.field public static final s0:Ljava/util/regex/Pattern;

.field public static final t:Ljava/util/regex/Pattern;

.field public static final t0:Ljava/util/regex/Pattern;

.field public static final u:Ljava/util/regex/Pattern;

.field public static final u0:Ljava/util/regex/Pattern;

.field public static final v:Ljava/util/regex/Pattern;

.field public static final v0:Ljava/util/regex/Pattern;

.field public static final w:Ljava/util/regex/Pattern;

.field public static final w0:Ljava/util/regex/Pattern;

.field public static final x:Ljava/util/regex/Pattern;

.field public static final x0:Ljava/util/regex/Pattern;

.field public static final y:Ljava/util/regex/Pattern;

.field public static final y0:Ljava/util/regex/Pattern;

.field public static final z:Ljava/util/regex/Pattern;

.field public static final z0:Ljava/util/regex/Pattern;


# instance fields
.field public final a:LM3/f;

.field public final b:LM3/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "AVERAGE-BANDWIDTH=(\\d+)\\b"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LM3/h;->c:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    const-string v0, "VIDEO=\"([^\"]*+)\""

    .line 10
    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, LM3/h;->d:Ljava/util/regex/Pattern;

    .line 16
    .line 17
    const-string v0, "AUDIO=\"([^\"]*+)\""

    .line 18
    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, LM3/h;->e:Ljava/util/regex/Pattern;

    .line 24
    .line 25
    const-string v0, "SUBTITLES=\"([^\"]*+)\""

    .line 26
    .line 27
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LM3/h;->f:Ljava/util/regex/Pattern;

    .line 32
    .line 33
    const-string v0, "CLOSED-CAPTIONS=\"([^\"]*+)\""

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    sput-object v0, LM3/h;->g:Ljava/util/regex/Pattern;

    .line 40
    .line 41
    const-string v0, "[^-]BANDWIDTH=(\\d+)\\b"

    .line 42
    .line 43
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    sput-object v0, LM3/h;->h:Ljava/util/regex/Pattern;

    .line 48
    .line 49
    const-string v0, "CHANNELS=\"([^\"]*+)\""

    .line 50
    .line 51
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    sput-object v0, LM3/h;->i:Ljava/util/regex/Pattern;

    .line 56
    .line 57
    const-string v0, "VIDEO-RANGE=(SDR|PQ|HLG)"

    .line 58
    .line 59
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    sput-object v0, LM3/h;->j:Ljava/util/regex/Pattern;

    .line 64
    .line 65
    const-string v0, "CODECS=\"([^\"]*+)\""

    .line 66
    .line 67
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, LM3/h;->k:Ljava/util/regex/Pattern;

    .line 72
    .line 73
    const-string v0, "SUPPLEMENTAL-CODECS=\"([^\"]*+)\""

    .line 74
    .line 75
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, LM3/h;->l:Ljava/util/regex/Pattern;

    .line 80
    .line 81
    const-string v0, "RESOLUTION=(\\d+x\\d+)"

    .line 82
    .line 83
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    sput-object v0, LM3/h;->m:Ljava/util/regex/Pattern;

    .line 88
    .line 89
    const-string v0, "FRAME-RATE=([\\d\\.]+)\\b"

    .line 90
    .line 91
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    sput-object v0, LM3/h;->n:Ljava/util/regex/Pattern;

    .line 96
    .line 97
    const-string v0, "PATHWAY-ID=\"([^\"]*+)\""

    .line 98
    .line 99
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    sput-object v0, LM3/h;->o:Ljava/util/regex/Pattern;

    .line 104
    .line 105
    const-string v0, "STABLE-VARIANT-ID=\"([^\"]*+)\""

    .line 106
    .line 107
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    sput-object v0, LM3/h;->p:Ljava/util/regex/Pattern;

    .line 112
    .line 113
    const-string v0, "STABLE-RENDITION-ID=\"([^\"]*+)\""

    .line 114
    .line 115
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sput-object v0, LM3/h;->q:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    const-string v0, "#EXT-X-TARGETDURATION:(\\d+)\\b"

    .line 122
    .line 123
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    sput-object v0, LM3/h;->r:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    const-string v0, "DURATION=([\\d\\.]+)\\b"

    .line 130
    .line 131
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    sput-object v0, LM3/h;->s:Ljava/util/regex/Pattern;

    .line 136
    .line 137
    const-string v0, "[:,]DURATION=([\\d\\.]+)\\b"

    .line 138
    .line 139
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    sput-object v0, LM3/h;->t:Ljava/util/regex/Pattern;

    .line 144
    .line 145
    const-string v0, "PART-TARGET=([\\d\\.]+)\\b"

    .line 146
    .line 147
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, LM3/h;->u:Ljava/util/regex/Pattern;

    .line 152
    .line 153
    const-string v0, "#EXT-X-VERSION:(\\d+)\\b"

    .line 154
    .line 155
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    sput-object v0, LM3/h;->v:Ljava/util/regex/Pattern;

    .line 160
    .line 161
    const-string v0, "#EXT-X-PLAYLIST-TYPE:(.+)\\b"

    .line 162
    .line 163
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    sput-object v0, LM3/h;->w:Ljava/util/regex/Pattern;

    .line 168
    .line 169
    const-string v0, "CAN-SKIP-UNTIL=([\\d\\.]+)\\b"

    .line 170
    .line 171
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    sput-object v0, LM3/h;->x:Ljava/util/regex/Pattern;

    .line 176
    .line 177
    const-string v0, "CAN-SKIP-DATERANGES"

    .line 178
    .line 179
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    sput-object v0, LM3/h;->y:Ljava/util/regex/Pattern;

    .line 184
    .line 185
    const-string v0, "SKIPPED-SEGMENTS=(\\d+)\\b"

    .line 186
    .line 187
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    sput-object v0, LM3/h;->z:Ljava/util/regex/Pattern;

    .line 192
    .line 193
    const-string v0, "[:|,]HOLD-BACK=([\\d\\.]+)\\b"

    .line 194
    .line 195
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    sput-object v0, LM3/h;->A:Ljava/util/regex/Pattern;

    .line 200
    .line 201
    const-string v0, "PART-HOLD-BACK=([\\d\\.]+)\\b"

    .line 202
    .line 203
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    sput-object v0, LM3/h;->B:Ljava/util/regex/Pattern;

    .line 208
    .line 209
    const-string v0, "CAN-BLOCK-RELOAD"

    .line 210
    .line 211
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, LM3/h;->C:Ljava/util/regex/Pattern;

    .line 216
    .line 217
    const-string v0, "#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b"

    .line 218
    .line 219
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    sput-object v0, LM3/h;->D:Ljava/util/regex/Pattern;

    .line 224
    .line 225
    const-string v0, "#EXTINF:([\\d\\.]+)\\b"

    .line 226
    .line 227
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    sput-object v0, LM3/h;->E:Ljava/util/regex/Pattern;

    .line 232
    .line 233
    const-string v0, "#EXT-X-BITRATE:([\\d\\.]+)\\b"

    .line 234
    .line 235
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    sput-object v0, LM3/h;->F:Ljava/util/regex/Pattern;

    .line 240
    .line 241
    const-string v0, "#EXTINF:[\\d\\.]+\\b,(.+)"

    .line 242
    .line 243
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 244
    .line 245
    .line 246
    move-result-object v0

    .line 247
    sput-object v0, LM3/h;->G:Ljava/util/regex/Pattern;

    .line 248
    .line 249
    const-string v0, "LAST-MSN=(\\d+)\\b"

    .line 250
    .line 251
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    sput-object v0, LM3/h;->H:Ljava/util/regex/Pattern;

    .line 256
    .line 257
    const-string v0, "LAST-PART=(\\d+)\\b"

    .line 258
    .line 259
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    sput-object v0, LM3/h;->I:Ljava/util/regex/Pattern;

    .line 264
    .line 265
    const-string v0, "TIME-OFFSET=(-?[\\d\\.]+)\\b"

    .line 266
    .line 267
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    sput-object v0, LM3/h;->J:Ljava/util/regex/Pattern;

    .line 272
    .line 273
    const-string v0, "#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b"

    .line 274
    .line 275
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    sput-object v0, LM3/h;->K:Ljava/util/regex/Pattern;

    .line 280
    .line 281
    const-string v0, "BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\""

    .line 282
    .line 283
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    sput-object v0, LM3/h;->L:Ljava/util/regex/Pattern;

    .line 288
    .line 289
    const-string v0, "BYTERANGE-START=(\\d+)\\b"

    .line 290
    .line 291
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    sput-object v0, LM3/h;->M:Ljava/util/regex/Pattern;

    .line 296
    .line 297
    const-string v0, "BYTERANGE-LENGTH=(\\d+)\\b"

    .line 298
    .line 299
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    sput-object v0, LM3/h;->N:Ljava/util/regex/Pattern;

    .line 304
    .line 305
    const-string v0, "METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)"

    .line 306
    .line 307
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    sput-object v0, LM3/h;->O:Ljava/util/regex/Pattern;

    .line 312
    .line 313
    const-string v0, "KEYFORMAT=\"([^\"]*+)\""

    .line 314
    .line 315
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 316
    .line 317
    .line 318
    move-result-object v0

    .line 319
    sput-object v0, LM3/h;->P:Ljava/util/regex/Pattern;

    .line 320
    .line 321
    const-string v0, "KEYFORMATVERSIONS=\"([^\"]*+)\""

    .line 322
    .line 323
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    sput-object v0, LM3/h;->Q:Ljava/util/regex/Pattern;

    .line 328
    .line 329
    const-string v0, "URI=\"([^\"]*+)\""

    .line 330
    .line 331
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    sput-object v0, LM3/h;->R:Ljava/util/regex/Pattern;

    .line 336
    .line 337
    const-string v0, "IV=([^,.*]+)"

    .line 338
    .line 339
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    sput-object v0, LM3/h;->S:Ljava/util/regex/Pattern;

    .line 344
    .line 345
    const-string v0, "TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)"

    .line 346
    .line 347
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    sput-object v0, LM3/h;->T:Ljava/util/regex/Pattern;

    .line 352
    .line 353
    const-string v0, "TYPE=(PART|MAP)"

    .line 354
    .line 355
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 356
    .line 357
    .line 358
    move-result-object v0

    .line 359
    sput-object v0, LM3/h;->U:Ljava/util/regex/Pattern;

    .line 360
    .line 361
    const-string v0, "LANGUAGE=\"([^\"]*+)\""

    .line 362
    .line 363
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    sput-object v0, LM3/h;->V:Ljava/util/regex/Pattern;

    .line 368
    .line 369
    const-string v0, "NAME=\"([^\"]*+)\""

    .line 370
    .line 371
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    sput-object v0, LM3/h;->W:Ljava/util/regex/Pattern;

    .line 376
    .line 377
    const-string v0, "QUERYPARAM=\"([^\"]*+)\""

    .line 378
    .line 379
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 380
    .line 381
    .line 382
    move-result-object v0

    .line 383
    sput-object v0, LM3/h;->X:Ljava/util/regex/Pattern;

    .line 384
    .line 385
    const-string v0, "GROUP-ID=\"([^\"]*+)\""

    .line 386
    .line 387
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    sput-object v0, LM3/h;->Y:Ljava/util/regex/Pattern;

    .line 392
    .line 393
    const-string v0, "CHARACTERISTICS=\"([^\"]*+)\""

    .line 394
    .line 395
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 396
    .line 397
    .line 398
    move-result-object v0

    .line 399
    sput-object v0, LM3/h;->Z:Ljava/util/regex/Pattern;

    .line 400
    .line 401
    const-string v0, "INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\""

    .line 402
    .line 403
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 404
    .line 405
    .line 406
    move-result-object v0

    .line 407
    sput-object v0, LM3/h;->a0:Ljava/util/regex/Pattern;

    .line 408
    .line 409
    const-string v0, "AUTOSELECT"

    .line 410
    .line 411
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    sput-object v0, LM3/h;->b0:Ljava/util/regex/Pattern;

    .line 416
    .line 417
    const-string v0, "DEFAULT"

    .line 418
    .line 419
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    sput-object v0, LM3/h;->c0:Ljava/util/regex/Pattern;

    .line 424
    .line 425
    const-string v0, "FORCED"

    .line 426
    .line 427
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    sput-object v0, LM3/h;->d0:Ljava/util/regex/Pattern;

    .line 432
    .line 433
    const-string v0, "INDEPENDENT"

    .line 434
    .line 435
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 436
    .line 437
    .line 438
    move-result-object v0

    .line 439
    sput-object v0, LM3/h;->e0:Ljava/util/regex/Pattern;

    .line 440
    .line 441
    const-string v0, "GAP"

    .line 442
    .line 443
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 444
    .line 445
    .line 446
    move-result-object v0

    .line 447
    sput-object v0, LM3/h;->f0:Ljava/util/regex/Pattern;

    .line 448
    .line 449
    const-string v0, "PRECISE"

    .line 450
    .line 451
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 452
    .line 453
    .line 454
    move-result-object v0

    .line 455
    sput-object v0, LM3/h;->g0:Ljava/util/regex/Pattern;

    .line 456
    .line 457
    const-string v0, "HDCP-LEVEL=(TYPE-0|TYPE-1|NONE)"

    .line 458
    .line 459
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 460
    .line 461
    .line 462
    move-result-object v0

    .line 463
    sput-object v0, LM3/h;->h0:Ljava/util/regex/Pattern;

    .line 464
    .line 465
    const-string v0, "SCORE=(\\d+)\\b"

    .line 466
    .line 467
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 468
    .line 469
    .line 470
    move-result-object v0

    .line 471
    sput-object v0, LM3/h;->i0:Ljava/util/regex/Pattern;

    .line 472
    .line 473
    const-string v0, "ALLOWED-CPC=\"(.+?)\""

    .line 474
    .line 475
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    sput-object v0, LM3/h;->j0:Ljava/util/regex/Pattern;

    .line 480
    .line 481
    const-string v0, "VALUE=\"([^\"]*+)\""

    .line 482
    .line 483
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 484
    .line 485
    .line 486
    move-result-object v0

    .line 487
    sput-object v0, LM3/h;->k0:Ljava/util/regex/Pattern;

    .line 488
    .line 489
    const-string v0, "IMPORT=\"([^\"]*+)\""

    .line 490
    .line 491
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    sput-object v0, LM3/h;->l0:Ljava/util/regex/Pattern;

    .line 496
    .line 497
    const-string v0, "DATA-ID=\"(.+?)\""

    .line 498
    .line 499
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 500
    .line 501
    .line 502
    move-result-object v0

    .line 503
    sput-object v0, LM3/h;->m0:Ljava/util/regex/Pattern;

    .line 504
    .line 505
    const-string v0, "[:,]ID=\"([^\"]*+)\""

    .line 506
    .line 507
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 508
    .line 509
    .line 510
    move-result-object v0

    .line 511
    sput-object v0, LM3/h;->n0:Ljava/util/regex/Pattern;

    .line 512
    .line 513
    const-string v0, "CLASS=\"([^\"]*+)\""

    .line 514
    .line 515
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 516
    .line 517
    .line 518
    move-result-object v0

    .line 519
    sput-object v0, LM3/h;->o0:Ljava/util/regex/Pattern;

    .line 520
    .line 521
    const-string v0, "START-DATE=\"([^\"]*+)\""

    .line 522
    .line 523
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 524
    .line 525
    .line 526
    move-result-object v0

    .line 527
    sput-object v0, LM3/h;->p0:Ljava/util/regex/Pattern;

    .line 528
    .line 529
    const-string v0, "CUE=\"([^\"]*+)\""

    .line 530
    .line 531
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    sput-object v0, LM3/h;->q0:Ljava/util/regex/Pattern;

    .line 536
    .line 537
    const-string v0, "END-DATE=\"([^\"]*+)\""

    .line 538
    .line 539
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 540
    .line 541
    .line 542
    move-result-object v0

    .line 543
    sput-object v0, LM3/h;->r0:Ljava/util/regex/Pattern;

    .line 544
    .line 545
    const-string v0, "PLANNED-DURATION=([\\d\\.]+)\\b"

    .line 546
    .line 547
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    sput-object v0, LM3/h;->s0:Ljava/util/regex/Pattern;

    .line 552
    .line 553
    const-string v0, "END-ON-NEXT"

    .line 554
    .line 555
    invoke-static {v0}, LM3/h;->b(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    sput-object v0, LM3/h;->t0:Ljava/util/regex/Pattern;

    .line 560
    .line 561
    const-string v0, "X-ASSET-URI=\"([^\"]*+)\""

    .line 562
    .line 563
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 564
    .line 565
    .line 566
    move-result-object v0

    .line 567
    sput-object v0, LM3/h;->u0:Ljava/util/regex/Pattern;

    .line 568
    .line 569
    const-string v0, "X-ASSET-LIST=\"([^\"]*+)\""

    .line 570
    .line 571
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 572
    .line 573
    .line 574
    move-result-object v0

    .line 575
    sput-object v0, LM3/h;->v0:Ljava/util/regex/Pattern;

    .line 576
    .line 577
    const-string v0, "X-RESUME-OFFSET=(-?[\\d\\.]+)\\b"

    .line 578
    .line 579
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    sput-object v0, LM3/h;->w0:Ljava/util/regex/Pattern;

    .line 584
    .line 585
    const-string v0, "X-PLAYOUT-LIMIT=([\\d\\.]+)\\b"

    .line 586
    .line 587
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    sput-object v0, LM3/h;->x0:Ljava/util/regex/Pattern;

    .line 592
    .line 593
    const-string v0, "X-SNAP=\"([^\"]*+)\""

    .line 594
    .line 595
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 596
    .line 597
    .line 598
    move-result-object v0

    .line 599
    sput-object v0, LM3/h;->y0:Ljava/util/regex/Pattern;

    .line 600
    .line 601
    const-string v0, "X-RESTRICT=\"([^\"]*+)\""

    .line 602
    .line 603
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    sput-object v0, LM3/h;->z0:Ljava/util/regex/Pattern;

    .line 608
    .line 609
    const-string v0, "X-CONTENT-MAY-VARY=\"([^\"]*+)\""

    .line 610
    .line 611
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 612
    .line 613
    .line 614
    move-result-object v0

    .line 615
    sput-object v0, LM3/h;->A0:Ljava/util/regex/Pattern;

    .line 616
    .line 617
    const-string v0, "X-TIMELINE-OCCUPIES=\"([^\"]*+)\""

    .line 618
    .line 619
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    sput-object v0, LM3/h;->B0:Ljava/util/regex/Pattern;

    .line 624
    .line 625
    const-string v0, "X-TIMELINE-STYLE=\"([^\"]*+)\""

    .line 626
    .line 627
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 628
    .line 629
    .line 630
    move-result-object v0

    .line 631
    sput-object v0, LM3/h;->C0:Ljava/util/regex/Pattern;

    .line 632
    .line 633
    const-string v0, "X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b"

    .line 634
    .line 635
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 636
    .line 637
    .line 638
    move-result-object v0

    .line 639
    sput-object v0, LM3/h;->D0:Ljava/util/regex/Pattern;

    .line 640
    .line 641
    const-string v0, "X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b"

    .line 642
    .line 643
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 644
    .line 645
    .line 646
    move-result-object v0

    .line 647
    sput-object v0, LM3/h;->E0:Ljava/util/regex/Pattern;

    .line 648
    .line 649
    const-string v0, "X-SKIP-CONTROL-LABEL-ID=\"([^\"]*+)\""

    .line 650
    .line 651
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    sput-object v0, LM3/h;->F0:Ljava/util/regex/Pattern;

    .line 656
    .line 657
    const-string v0, "\\{\\$([a-zA-Z0-9\\-_]+)\\}"

    .line 658
    .line 659
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    sput-object v0, LM3/h;->G0:Ljava/util/regex/Pattern;

    .line 664
    .line 665
    const-string v0, "\\b(X-[A-Z0-9-]+)="

    .line 666
    .line 667
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 668
    .line 669
    .line 670
    move-result-object v0

    .line 671
    sput-object v0, LM3/h;->H0:Ljava/util/regex/Pattern;

    .line 672
    .line 673
    return-void
.end method

.method public constructor <init>(LM3/f;LM3/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/h;->a:LM3/f;

    .line 5
    .line 6
    iput-object p2, p0, LM3/h;->b:LM3/d;

    .line 7
    .line 8
    return-void
.end method

.method public static b(Ljava/lang/String;)Ljava/util/regex/Pattern;
    .locals 1

    .line 1
    const-string v0, "=(NO|YES)"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static c(Ljava/lang/String;[Lz3/p$b;)Lz3/p;
    .locals 11

    .line 1
    array-length v0, p1

    .line 2
    new-array v0, v0, [Lz3/p$b;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    array-length v2, p1

    .line 6
    if-ge v1, v2, :cond_0

    .line 7
    .line 8
    aget-object v2, p1, v1

    .line 9
    .line 10
    new-instance v3, Lz3/p$b;

    .line 11
    .line 12
    iget-object v9, v2, Lz3/p$b;->g:[B

    .line 13
    .line 14
    iget-object v6, v2, Lz3/p$b;->d:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v8, v2, Lz3/p$b;->f:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v4, v2, Lz3/p$b;->b:Ljava/util/UUID;

    .line 19
    .line 20
    iget-object v5, v2, Lz3/p$b;->c:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v7, 0x0

    .line 23
    iget-object v10, v2, Lz3/p$b;->h:[B

    .line 24
    .line 25
    invoke-direct/range {v3 .. v10}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[B[B)V

    .line 26
    .line 27
    .line 28
    aput-object v3, v0, v1

    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    new-instance p1, Lz3/p;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-direct {p1, p0, v1, v0}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method public static d(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LM3/h$c;)Lz3/p$b;
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    sget-object v4, LM3/h;->Q:Ljava/util/regex/Pattern;

    .line 10
    .line 11
    const-string v5, "1"

    .line 12
    .line 13
    invoke-static {v0, v4, v5, v2, v3}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    sget-object v6, LM3/h;->S:Ljava/util/regex/Pattern;

    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    invoke-static {v0, v6, v7, v2, v3}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v6

    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    invoke-static {v6}, Lcom/apple/android/music/library3/librarypin/q;->j(Ljava/lang/String;)[B

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    new-instance v8, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v9, "iv: "

    .line 33
    .line 34
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {v6}, LC3/d0;->c0([B)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v9

    .line 41
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    invoke-static {v8}, LC3/x;->b(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    move-object v15, v6

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-object v15, v7

    .line 54
    :goto_0
    const-string v6, "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"

    .line 55
    .line 56
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    const/16 v8, 0x2c

    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    sget-object v10, LM3/h;->R:Ljava/util/regex/Pattern;

    .line 64
    .line 65
    if-eqz v6, :cond_3

    .line 66
    .line 67
    invoke-static {v0, v10, v2, v3}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v14

    .line 71
    const-string v0, ";"

    .line 72
    .line 73
    invoke-virtual {v14, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    array-length v1, v0

    .line 78
    const-string v2, ""

    .line 79
    .line 80
    move v3, v9

    .line 81
    :goto_1
    if-ge v3, v1, :cond_2

    .line 82
    .line 83
    aget-object v4, v0, v3

    .line 84
    .line 85
    const-string v5, "base64"

    .line 86
    .line 87
    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_1

    .line 92
    .line 93
    move-object v2, v4

    .line 94
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-virtual {v2, v8}, Ljava/lang/String;->indexOf(I)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0, v9}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 106
    .line 107
    .line 108
    move-result-object v13

    .line 109
    invoke-static {v13}, Lt4/i;->b([B)[B

    .line 110
    .line 111
    .line 112
    move-result-object v16

    .line 113
    new-instance v9, Lz3/p$b;

    .line 114
    .line 115
    sget-object v10, Lz3/k;->e:Ljava/util/UUID;

    .line 116
    .line 117
    const/4 v11, 0x0

    .line 118
    const-string v12, "video/mp4"

    .line 119
    .line 120
    invoke-direct/range {v9 .. v16}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[B[B)V

    .line 121
    .line 122
    .line 123
    return-object v9

    .line 124
    :cond_3
    const-string v6, "com.widevine"

    .line 125
    .line 126
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v6

    .line 130
    if-eqz v6, :cond_4

    .line 131
    .line 132
    new-instance v1, Lz3/p$b;

    .line 133
    .line 134
    sget-object v2, Lz3/k;->e:Ljava/util/UUID;

    .line 135
    .line 136
    sget v3, LC3/d0;->a:I

    .line 137
    .line 138
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 139
    .line 140
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    const-string v3, "hls"

    .line 145
    .line 146
    invoke-direct {v1, v2, v3, v0}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    .line 147
    .line 148
    .line 149
    return-object v1

    .line 150
    :cond_4
    const-string v6, "com.microsoft.playready"

    .line 151
    .line 152
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eqz v6, :cond_5

    .line 157
    .line 158
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v4

    .line 162
    if-eqz v4, :cond_5

    .line 163
    .line 164
    invoke-static {v0, v10, v2, v3}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {v0, v8}, Ljava/lang/String;->indexOf(I)I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-static {v0, v9}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    sget-object v2, Lz3/k;->f:Ljava/util/UUID;

    .line 181
    .line 182
    invoke-static {v2, v0}, Lt4/i;->a(Ljava/util/UUID;[B)[B

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    new-instance v1, Lz3/p$b;

    .line 187
    .line 188
    const/4 v7, 0x0

    .line 189
    const/4 v8, 0x0

    .line 190
    const/4 v3, 0x0

    .line 191
    const-string v4, "video/mp4"

    .line 192
    .line 193
    const/4 v6, 0x0

    .line 194
    invoke-direct/range {v1 .. v8}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[B[B)V

    .line 195
    .line 196
    .line 197
    return-object v1

    .line 198
    :cond_5
    const-string v4, "com.apple.streamingkeydelivery"

    .line 199
    .line 200
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_6

    .line 205
    .line 206
    invoke-static {v0, v10, v2, v3}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v14

    .line 210
    new-instance v9, Lz3/p$b;

    .line 211
    .line 212
    sget-object v10, Lz3/k;->g:Ljava/util/UUID;

    .line 213
    .line 214
    const-string v12, "video/mp4"

    .line 215
    .line 216
    const/4 v13, 0x0

    .line 217
    const/4 v11, 0x0

    .line 218
    const/16 v16, 0x0

    .line 219
    .line 220
    invoke-direct/range {v9 .. v16}, Lz3/p$b;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[BLjava/lang/String;[B[B)V

    .line 221
    .line 222
    .line 223
    return-object v9

    .line 224
    :cond_6
    return-object v7
.end method

.method public static e(LM3/f;LM3/d;LM3/h$b;Landroid/net/Uri;LM3/h$c;)LM3/d;
    .locals 142
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    .line 1
    const-string v3, "POST"

    const-string v4, "ONCE"

    const-string v5, "PRE"

    invoke-virtual/range {p3 .. p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v10

    .line 2
    iget-boolean v11, v0, LM3/g;->c:Z

    if-eqz v1, :cond_0

    .line 3
    iget-object v13, v1, LM3/d;->y:LM3/d$e;

    goto :goto_0

    :cond_0
    const/4 v13, 0x0

    .line 4
    :goto_0
    new-instance v14, Ljava/util/HashMap;

    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    .line 5
    new-instance v15, Ljava/util/HashMap;

    invoke-direct {v15}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 7
    new-instance v17, Ljava/util/ArrayList;

    invoke-direct/range {v17 .. v17}, Ljava/util/ArrayList;-><init>()V

    const/16 v18, 0x0

    .line 8
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 9
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 10
    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 11
    new-instance v12, Ljava/util/LinkedHashMap;

    invoke-direct {v12}, Ljava/util/LinkedHashMap;-><init>()V

    .line 12
    new-instance v22, LM3/d$g;

    const/16 v25, 0x0

    const-wide v26, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v23, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v28, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v30, 0x0

    invoke-direct/range {v22 .. v30}, LM3/d$g;-><init>(JZJJZ)V

    move/from16 v23, v11

    .line 13
    new-instance v11, Ljava/util/TreeMap;

    invoke-direct {v11}, Ljava/util/TreeMap;-><init>()V

    const-wide v24, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v26, v13

    .line 14
    const-string v13, ""

    const-wide/16 v27, -0x1

    const-wide/16 v29, 0x0

    move-object/from16 v83, v13

    move-object/from16 v55, v17

    move/from16 v33, v18

    move/from16 v40, v33

    move/from16 v78, v40

    move/from16 v84, v78

    move/from16 v34, v23

    move-wide/from16 v56, v24

    move-wide/from16 v60, v56

    move-wide/from16 v64, v60

    move-wide/from16 v66, v64

    move-object/from16 v37, v26

    move-wide/from16 v31, v27

    move-wide/from16 v53, v31

    move-wide/from16 v27, v29

    move-wide/from16 v38, v27

    move-wide/from16 v58, v38

    move-wide/from16 v62, v58

    move-wide/from16 v68, v62

    move-wide/from16 v72, v68

    move-wide/from16 v76, v72

    move-wide/from16 v79, v76

    move-wide/from16 v81, v79

    const/16 v24, 0x0

    const/16 v29, 0x1

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v44, 0x0

    const/16 v48, 0x0

    move-object/from16 v17, v15

    move/from16 v23, v84

    move/from16 v25, v23

    move/from16 v26, v25

    move/from16 v30, v26

    const/4 v15, 0x0

    .line 15
    :goto_1
    invoke-virtual/range {p2 .. p2}, LM3/h$b;->a()Z

    move-result v41

    if-eqz v41, :cond_bb

    move-object/from16 v85, v12

    .line 16
    invoke-virtual/range {p2 .. p2}, LM3/h$b;->b()Ljava/lang/String;

    move-result-object v12

    move-object/from16 v86, v7

    .line 17
    const-string v7, "#EXT"

    invoke-virtual {v12, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    .line 18
    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_1
    const-string v7, "#EXT-X-PLAYLIST-TYPE"

    invoke-virtual {v12, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_4

    .line 20
    sget-object v7, LM3/h;->w:Ljava/util/regex/Pattern;

    .line 21
    invoke-static {v12, v7, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    .line 22
    const-string v12, "VOD"

    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_2

    const/16 v23, 0x1

    goto :goto_2

    .line 23
    :cond_2
    const-string v12, "EVENT"

    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    const/16 v23, 0x2

    :cond_3
    :goto_2
    move-object/from16 v12, v85

    :goto_3
    move-object/from16 v7, v86

    goto :goto_1

    .line 24
    :cond_4
    const-string v7, "#EXT-X-I-FRAMES-ONLY"

    invoke-virtual {v12, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    const/16 v78, 0x1

    goto :goto_1

    .line 25
    :cond_5
    const-string v7, "#EXT-X-START"

    invoke-virtual {v12, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    const-wide v41, 0x412e848000000000L    # 1000000.0

    if-eqz v7, :cond_6

    .line 26
    sget-object v7, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    move-object/from16 v87, v9

    sget-object v9, LM3/h;->J:Ljava/util/regex/Pattern;

    invoke-static {v12, v9, v7, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v45

    move-object v7, v4

    move-object v9, v5

    mul-double v4, v45, v41

    double-to-long v4, v4

    move-wide/from16 v41, v4

    .line 27
    sget-object v4, LM3/h;->g0:Ljava/util/regex/Pattern;

    .line 28
    invoke-static {v2, v12, v4}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v33

    move-object v4, v7

    move-object v5, v9

    move-wide/from16 v60, v41

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    :goto_4
    move-object/from16 v9, v87

    goto/16 :goto_1

    :cond_6
    move-object v7, v4

    move-object/from16 v87, v9

    move-object v9, v5

    .line 29
    const-string v4, "#EXT-X-SERVER-CONTROL"

    invoke-virtual {v12, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_a

    .line 30
    sget-object v4, LM3/h;->x:Ljava/util/regex/Pattern;

    move-object/from16 v70, v7

    move-object v5, v8

    const-wide/high16 v7, -0x3c20000000000000L    # -9.223372036854776E18

    invoke-static {v12, v4, v7, v8, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v45

    cmpl-double v4, v45, v7

    if-nez v4, :cond_7

    move-wide/from16 v89, v66

    goto :goto_5

    :cond_7
    mul-double v7, v45, v41

    double-to-long v7, v7

    move-wide/from16 v89, v7

    .line 31
    :goto_5
    sget-object v4, LM3/h;->y:Ljava/util/regex/Pattern;

    .line 32
    invoke-static {v2, v12, v4}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v91

    .line 33
    sget-object v4, LM3/h;->A:Ljava/util/regex/Pattern;

    const-wide/high16 v7, -0x3c20000000000000L    # -9.223372036854776E18

    .line 34
    invoke-static {v12, v4, v7, v8, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v45

    cmpl-double v4, v45, v7

    if-nez v4, :cond_8

    move-wide/from16 v92, v66

    goto :goto_6

    :cond_8
    mul-double v7, v45, v41

    double-to-long v7, v7

    move-wide/from16 v92, v7

    .line 35
    :goto_6
    sget-object v4, LM3/h;->B:Ljava/util/regex/Pattern;

    const-wide/high16 v7, -0x3c20000000000000L    # -9.223372036854776E18

    .line 36
    invoke-static {v12, v4, v7, v8, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v45

    cmpl-double v4, v45, v7

    if-nez v4, :cond_9

    move-wide/from16 v94, v66

    goto :goto_7

    :cond_9
    mul-double v7, v45, v41

    double-to-long v7, v7

    move-wide/from16 v94, v7

    .line 37
    :goto_7
    sget-object v4, LM3/h;->C:Ljava/util/regex/Pattern;

    .line 38
    invoke-static {v2, v12, v4}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v96

    .line 39
    new-instance v88, LM3/d$g;

    invoke-direct/range {v88 .. v96}, LM3/d$g;-><init>(JZJJZ)V

    move-object v8, v5

    move-object v5, v9

    move-object/from16 v4, v70

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v22, v88

    goto/16 :goto_1

    :cond_a
    move-object/from16 v70, v7

    move-object v5, v8

    .line 40
    const-string v4, "#EXT-X-PART-INF"

    invoke-virtual {v12, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_b

    .line 41
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v7, LM3/h;->u:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v7

    mul-double v7, v7, v41

    double-to-long v7, v7

    move-wide/from16 v56, v7

    move-object/from16 v4, v70

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object v8, v5

    move-object v5, v9

    goto/16 :goto_4

    .line 42
    :cond_b
    const-string v4, "#EXT-X-MAP"

    invoke-virtual {v12, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    sget-object v7, LM3/h;->L:Ljava/util/regex/Pattern;

    const-string v8, "@"

    move/from16 v43, v4

    sget-object v4, LM3/h;->R:Ljava/util/regex/Pattern;

    if-eqz v43, :cond_11

    .line 43
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v42

    const/4 v4, 0x0

    .line 44
    invoke-static {v12, v7, v4, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_c

    .line 45
    sget v4, LC3/d0;->a:I

    const/4 v4, -0x1

    .line 46
    invoke-virtual {v7, v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v7

    .line 47
    aget-object v4, v7, v18

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v53

    .line 48
    array-length v4, v7

    const/4 v8, 0x1

    if-le v4, v8, :cond_c

    .line 49
    aget-object v4, v7, v8

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v72

    :cond_c
    move-wide/from16 v45, v53

    cmp-long v4, v45, v31

    if-nez v4, :cond_d

    move-wide/from16 v72, v62

    :cond_d
    if-eqz v44, :cond_f

    if-eqz v48, :cond_e

    goto :goto_8

    .line 50
    :cond_e
    const-string v0, "The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128."

    invoke-static {v0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    .line 51
    :cond_f
    :goto_8
    new-instance v41, LM3/d$e;

    move-object/from16 v47, v44

    move-wide/from16 v43, v72

    invoke-direct/range {v41 .. v48}, LM3/d$e;-><init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v44, v47

    move-object/from16 v88, v48

    if-eqz v4, :cond_10

    add-long v72, v72, v45

    :cond_10
    move-object v8, v5

    move-object v5, v9

    move-wide/from16 v53, v31

    move-object/from16 v37, v41

    move-object/from16 v4, v70

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    goto/16 :goto_1

    :cond_11
    move-object/from16 v43, v5

    move-object/from16 v88, v48

    .line 52
    const-string v5, "#EXT-X-TARGETDURATION"

    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    move-object/from16 v71, v9

    move-object/from16 v89, v10

    const-wide/32 v9, 0xf4240

    if-eqz v5, :cond_12

    .line 53
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v5, LM3/h;->r:Ljava/util/regex/Pattern;

    invoke-static {v12, v5, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    int-to-long v4, v4

    mul-long v64, v4, v9

    :goto_9
    move-object/from16 v8, v43

    :goto_a
    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    :goto_b
    move-object/from16 v10, v89

    goto/16 :goto_1

    .line 54
    :cond_12
    const-string v5, "#EXT-X-MEDIA-SEQUENCE"

    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_13

    .line 55
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v5, LM3/h;->D:Ljava/util/regex/Pattern;

    invoke-static {v12, v5, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v68

    move-object/from16 v8, v43

    move-wide/from16 v27, v68

    goto :goto_a

    .line 56
    :cond_13
    const-string v5, "#EXT-X-VERSION"

    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 57
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v5, LM3/h;->v:Ljava/util/regex/Pattern;

    invoke-static {v12, v5, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v29

    goto :goto_9

    .line 58
    :cond_14
    const-string v5, "#EXT-X-DEFINE"

    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_19

    .line 59
    sget-object v4, LM3/h;->W:Ljava/util/regex/Pattern;

    const/4 v5, 0x0

    invoke-static {v12, v4, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    .line 60
    sget-object v7, LM3/h;->X:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v4, :cond_15

    .line 61
    invoke-static {v4, v14}, LM3/h;->n(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 62
    sget-object v5, LM3/h;->k0:Ljava/util/regex/Pattern;

    .line 63
    invoke-static {v12, v5, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v5

    .line 64
    invoke-virtual {v14, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v5, p3

    goto :goto_c

    :cond_15
    if-eqz v7, :cond_17

    .line 65
    invoke-static {v7, v14}, LM3/h;->n(Ljava/lang/String;Ljava/util/HashMap;)V

    move-object/from16 v5, p3

    .line 66
    invoke-virtual {v5, v7}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_16

    .line 67
    invoke-virtual {v14, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_c

    .line 68
    :cond_16
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "QUERYPARAM \""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\" not found in playlist URI"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    move-result-object v0

    throw v0

    :cond_17
    move-object/from16 v5, p3

    .line 69
    sget-object v4, LM3/h;->l0:Ljava/util/regex/Pattern;

    .line 70
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    .line 71
    invoke-static {v4, v14}, LM3/h;->n(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 72
    iget-object v7, v0, LM3/f;->l:Ljava/util/Map;

    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-eqz v7, :cond_18

    .line 73
    invoke-virtual {v14, v4, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_18
    :goto_c
    move-object/from16 v90, v11

    move-object/from16 v105, v13

    move-object v12, v15

    move-object/from16 v4, v17

    move-object/from16 v91, v43

    move-wide/from16 v52, v53

    move-object/from16 v0, v55

    move-object/from16 v15, v70

    move-object/from16 v9, v71

    move-wide/from16 v45, v76

    move-object/from16 v41, v83

    move/from16 v54, v84

    move-object/from16 v7, v85

    move-object v13, v3

    move-object v3, v6

    move-object/from16 v43, v36

    goto/16 :goto_74

    :cond_19
    move-object/from16 v5, p3

    .line 74
    const-string v9, "#EXTINF"

    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1a

    .line 75
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v7, LM3/h;->E:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    .line 76
    new-instance v7, Ljava/math/BigDecimal;

    invoke-direct {v7, v4}, Ljava/math/BigDecimal;-><init>(Ljava/lang/String;)V

    .line 77
    new-instance v4, Ljava/math/BigDecimal;

    const-wide/32 v8, 0xf4240

    invoke-direct {v4, v8, v9}, Ljava/math/BigDecimal;-><init>(J)V

    invoke-virtual {v7, v4}, Ljava/math/BigDecimal;->multiply(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;

    move-result-object v4

    invoke-virtual {v4}, Ljava/math/BigDecimal;->longValue()J

    move-result-wide v81

    .line 78
    sget-object v4, LM3/h;->G:Ljava/util/regex/Pattern;

    .line 79
    invoke-static {v12, v4, v13, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v83

    goto/16 :goto_9

    .line 80
    :cond_1a
    const-string v9, "#EXT-X-BITRATE"

    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_1b

    .line 81
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v7, LM3/h;->F:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    goto :goto_c

    .line 82
    :cond_1b
    const-string v9, "#EXT-X-SKIP"

    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    const-wide/16 v45, 0x1

    if-eqz v9, :cond_24

    .line 83
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v7, LM3/h;->z:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    if-eqz v1, :cond_1c

    .line 84
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1c

    const/4 v7, 0x1

    goto :goto_d

    :cond_1c
    move/from16 v7, v18

    :goto_d
    invoke-static {v7}, LF3/m;->y(Z)V

    .line 85
    sget v7, LC3/d0;->a:I

    iget-wide v7, v1, LM3/d;->k:J

    sub-long v7, v27, v7

    long-to-int v7, v7

    add-int/2addr v4, v7

    if-ltz v7, :cond_23

    .line 86
    iget-object v8, v1, LM3/d;->r:LUf/E;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v9

    if-gt v4, v9, :cond_23

    move-wide/from16 v97, v76

    move-object/from16 v48, v88

    :goto_e
    if-ge v7, v4, :cond_22

    .line 87
    invoke-interface {v8, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LM3/d$e;

    move v10, v4

    .line 88
    iget-wide v4, v1, LM3/d;->k:J

    cmp-long v4, v27, v4

    if-eqz v4, :cond_1e

    .line 89
    iget v4, v1, LM3/d;->j:I

    sub-int v4, v4, v26

    iget v5, v9, LM3/d$f;->d:I

    add-int v96, v4, v5

    .line 90
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move/from16 v5, v18

    move-wide/from16 v105, v97

    .line 91
    :goto_f
    iget-object v12, v9, LM3/d$e;->y:LUf/E;

    invoke-interface {v12}, Ljava/util/List;->size()I

    move-result v0

    if-ge v5, v0, :cond_1d

    .line 92
    invoke-interface {v12, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LM3/d$c;

    .line 93
    new-instance v99, LM3/d$c;

    .line 94
    iget-boolean v12, v0, LM3/d$c;->x:Z

    move/from16 v42, v7

    move-object/from16 v41, v8

    .line 95
    iget-wide v7, v0, LM3/d$f;->k:J

    move/from16 v36, v5

    iget-boolean v5, v0, LM3/d$f;->l:Z

    move/from16 v114, v5

    iget-object v5, v0, LM3/d$f;->a:Ljava/lang/String;

    move-object/from16 v100, v5

    iget-object v5, v0, LM3/d$f;->b:LM3/d$e;

    move-wide/from16 v112, v7

    iget-wide v7, v0, LM3/d$f;->c:J

    move-object/from16 v101, v5

    iget-object v5, v0, LM3/d$f;->f:Lz3/p;

    move-object/from16 v107, v5

    iget-object v5, v0, LM3/d$f;->g:Ljava/lang/String;

    move-object/from16 v108, v5

    iget-object v5, v0, LM3/d$f;->h:Ljava/lang/String;

    move-wide/from16 v102, v7

    iget-wide v7, v0, LM3/d$f;->j:J

    move-object/from16 v109, v5

    iget-boolean v5, v0, LM3/d$c;->y:Z

    move/from16 v116, v5

    move-wide/from16 v110, v7

    move/from16 v115, v12

    move/from16 v104, v96

    invoke-direct/range {v99 .. v116}, LM3/d$c;-><init>(Ljava/lang/String;LM3/d$e;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-object/from16 v5, v99

    .line 96
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    iget-wide v7, v0, LM3/d$f;->c:J

    add-long v105, v105, v7

    const/16 v19, 0x1

    add-int/lit8 v5, v36, 0x1

    move-object/from16 v0, p0

    move-object/from16 v8, v41

    move/from16 v7, v42

    goto :goto_f

    :cond_1d
    move/from16 v42, v7

    move-object/from16 v41, v8

    .line 98
    new-instance v90, LM3/d$e;

    iget-wide v7, v9, LM3/d$f;->k:J

    iget-boolean v0, v9, LM3/d$f;->l:Z

    iget-object v5, v9, LM3/d$f;->a:Ljava/lang/String;

    iget-object v12, v9, LM3/d$f;->b:LM3/d$e;

    move/from16 v106, v0

    iget-object v0, v9, LM3/d$e;->x:Ljava/lang/String;

    move-object/from16 v107, v4

    move-object/from16 v91, v5

    iget-wide v4, v9, LM3/d$f;->c:J

    move-object/from16 v93, v0

    iget-object v0, v9, LM3/d$f;->f:Lz3/p;

    move-object/from16 v99, v0

    iget-object v0, v9, LM3/d$f;->g:Ljava/lang/String;

    move-object/from16 v100, v0

    iget-object v0, v9, LM3/d$f;->h:Ljava/lang/String;

    move-wide/from16 v94, v4

    iget-wide v4, v9, LM3/d$f;->j:J

    move-object/from16 v101, v0

    move-wide/from16 v102, v4

    move-wide/from16 v104, v7

    move-object/from16 v92, v12

    invoke-direct/range {v90 .. v107}, LM3/d$e;-><init>(Ljava/lang/String;LM3/d$e;Ljava/lang/String;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V

    move-object/from16 v9, v90

    goto :goto_10

    :cond_1e
    move/from16 v42, v7

    move-object/from16 v41, v8

    .line 99
    :goto_10
    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    iget-wide v4, v9, LM3/d$f;->c:J

    add-long v97, v97, v4

    .line 101
    iget-wide v4, v9, LM3/d$f;->k:J

    cmp-long v0, v4, v31

    if-eqz v0, :cond_1f

    .line 102
    iget-wide v7, v9, LM3/d$f;->j:J

    add-long v72, v7, v4

    .line 103
    :cond_1f
    iget-object v0, v9, LM3/d$f;->h:Ljava/lang/String;

    if-eqz v0, :cond_20

    .line 104
    invoke-static/range {v68 .. v69}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_21

    :cond_20
    move-object/from16 v48, v0

    :cond_21
    add-long v68, v68, v45

    const/16 v19, 0x1

    add-int/lit8 v7, v42, 0x1

    .line 105
    iget v0, v9, LM3/d$f;->d:I

    iget-object v4, v9, LM3/d$f;->b:LM3/d$e;

    iget-object v5, v9, LM3/d$f;->f:Lz3/p;

    iget-object v8, v9, LM3/d$f;->g:Ljava/lang/String;

    move/from16 v40, v0

    move-object/from16 v37, v4

    move-object/from16 v36, v5

    move-object/from16 v44, v8

    move v4, v10

    move-object/from16 v8, v41

    move-wide/from16 v38, v97

    move-object/from16 v0, p0

    move-object/from16 v5, p3

    goto/16 :goto_e

    :cond_22
    move-object/from16 v0, p0

    move-object/from16 v8, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v10, v89

    move-wide/from16 v76, v97

    goto/16 :goto_1

    .line 106
    :cond_23
    new-instance v0, LM3/h$a;

    .line 107
    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    .line 108
    throw v0

    .line 109
    :cond_24
    const-string v0, "#EXT-X-KEY"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2b

    .line 110
    sget-object v0, LM3/h;->O:Ljava/util/regex/Pattern;

    invoke-static {v12, v0, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v0

    .line 111
    sget-object v5, LM3/h;->P:Ljava/util/regex/Pattern;

    const-string v7, "identity"

    invoke-static {v12, v5, v7, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v5

    .line 112
    const-string v8, "NONE"

    invoke-virtual {v8, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_25

    .line 113
    invoke-virtual {v11}, Ljava/util/TreeMap;->clear()V

    const/16 v36, 0x0

    const/16 v44, 0x0

    const/16 v48, 0x0

    goto :goto_15

    .line 114
    :cond_25
    sget-object v8, LM3/h;->S:Ljava/util/regex/Pattern;

    const/4 v9, 0x0

    invoke-static {v12, v8, v9, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v8

    .line 115
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_27

    .line 116
    const-string v5, "AES-128"

    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_26

    .line 117
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v44, v0

    move-object/from16 v48, v8

    goto :goto_15

    :cond_26
    move-object/from16 v48, v8

    :goto_11
    const/16 v44, 0x0

    goto :goto_15

    :cond_27
    if-nez v15, :cond_2a

    .line 118
    const-string v4, "SAMPLE-AES-CENC"

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_29

    const-string v4, "SAMPLE-AES-CTR"

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_28

    goto :goto_13

    :cond_28
    const-string v0, "cbcs"

    :goto_12
    move-object v15, v0

    goto :goto_14

    :cond_29
    :goto_13
    const-string v0, "cenc"

    goto :goto_12

    .line 119
    :cond_2a
    :goto_14
    invoke-static {v12, v5, v14, v2}, LM3/h;->d(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LM3/h$c;)Lz3/p$b;

    move-result-object v0

    if-eqz v0, :cond_26

    .line 120
    invoke-virtual {v11, v5, v0}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v48, v8

    const/16 v36, 0x0

    goto :goto_11

    :goto_15
    move-object/from16 v0, p0

    move-object/from16 v8, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    goto/16 :goto_b

    .line 121
    :cond_2b
    const-string v0, "#EXT-X-BYTERANGE"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2d

    .line 122
    sget-object v0, LM3/h;->K:Ljava/util/regex/Pattern;

    .line 123
    invoke-static {v12, v0, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v0

    .line 124
    sget v4, LC3/d0;->a:I

    const/4 v4, -0x1

    .line 125
    invoke-virtual {v0, v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v0

    .line 126
    aget-object v4, v0, v18

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v53

    .line 127
    array-length v4, v0

    const/4 v5, 0x1

    if-le v4, v5, :cond_2c

    .line 128
    aget-object v0, v0, v5

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7

    move-wide/from16 v72, v7

    :cond_2c
    :goto_16
    move-object/from16 v0, p0

    goto/16 :goto_9

    :cond_2d
    const/4 v5, 0x1

    .line 129
    const-string v0, "#EXT-X-DISCONTINUITY-SEQUENCE"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    const/16 v9, 0x3a

    if-eqz v0, :cond_2e

    .line 130
    invoke-virtual {v12, v9}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    add-int/2addr v0, v5

    invoke-virtual {v12, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v26

    move-object/from16 v0, p0

    move/from16 v25, v5

    goto/16 :goto_9

    .line 131
    :cond_2e
    const-string v0, "#EXT-X-DISCONTINUITY"

    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2f

    add-int/lit8 v40, v40, 0x1

    goto :goto_16

    .line 132
    :cond_2f
    const-string v0, "#EXT-X-PROGRAM-DATE-TIME"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_30

    cmp-long v0, v58, v62

    if-nez v0, :cond_18

    .line 133
    invoke-virtual {v12, v9}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    add-int/2addr v0, v5

    invoke-virtual {v12, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LC3/d0;->Q(Ljava/lang/String;)J

    move-result-wide v4

    invoke-static {v4, v5}, LC3/d0;->N(J)J

    move-result-wide v4

    sub-long v58, v4, v76

    goto :goto_16

    .line 134
    :cond_30
    const-string v0, "#EXT-X-GAP"

    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    move-object/from16 v0, p0

    move-object/from16 v8, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    const/16 v84, 0x1

    goto/16 :goto_1

    .line 135
    :cond_31
    const-string v0, "#EXT-X-INDEPENDENT-SEGMENTS"

    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_32

    move-object/from16 v0, p0

    move-object/from16 v8, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    const/16 v34, 0x1

    goto/16 :goto_1

    .line 136
    :cond_32
    const-string v0, "#EXT-X-ENDLIST"

    invoke-virtual {v12, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_33

    move-object/from16 v0, p0

    move-object/from16 v8, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    const/16 v30, 0x1

    goto/16 :goto_1

    .line 137
    :cond_33
    const-string v0, "#EXT-X-RENDITION-REPORT"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_34

    .line 138
    sget-object v0, LM3/h;->H:Ljava/util/regex/Pattern;

    .line 139
    invoke-static {v2, v12, v0}, LM3/h;->j(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v7

    .line 140
    sget-object v0, LM3/h;->I:Ljava/util/regex/Pattern;

    const/4 v5, -0x1

    .line 141
    invoke-static {v12, v0, v5, v2}, LM3/h;->i(Ljava/lang/String;Ljava/util/regex/Pattern;ILM3/h$c;)I

    move-result v0

    .line 142
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v5, v89

    .line 143
    invoke-static {v5, v4}, LC3/V;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 144
    new-instance v9, LM3/d$d;

    invoke-direct {v9, v4, v7, v8, v0}, LM3/d$d;-><init>(Landroid/net/Uri;JI)V

    move-object/from16 v0, v43

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v91, v0

    :goto_17
    move-object/from16 v90, v11

    move-object/from16 v105, v13

    move-object v12, v15

    move-object/from16 v4, v17

    move-object/from16 v43, v36

    move-wide/from16 v52, v53

    move-object/from16 v0, v55

    move-object/from16 v15, v70

    move-object/from16 v9, v71

    move-wide/from16 v45, v76

    move-object/from16 v41, v83

    move/from16 v54, v84

    move-object/from16 v7, v85

    move-object v13, v3

    move-object v3, v6

    goto/16 :goto_74

    :cond_34
    move-object/from16 v0, v43

    move-object/from16 v5, v89

    .line 145
    const-string v9, "#EXT-X-PRELOAD-HINT"

    invoke-virtual {v12, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_3d

    if-eqz v24, :cond_35

    :goto_18
    move-object/from16 v91, v0

    move-object/from16 v89, v5

    goto :goto_17

    .line 146
    :cond_35
    sget-object v7, LM3/h;->U:Ljava/util/regex/Pattern;

    .line 147
    invoke-static {v12, v7, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    .line 148
    const-string v8, "PART"

    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_36

    goto :goto_18

    :cond_36
    move-object/from16 v9, v36

    .line 149
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v36

    .line 150
    sget-object v4, LM3/h;->M:Ljava/util/regex/Pattern;

    .line 151
    invoke-static {v2, v12, v4}, LM3/h;->j(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v7

    .line 152
    sget-object v4, LM3/h;->N:Ljava/util/regex/Pattern;

    .line 153
    invoke-static {v2, v12, v4}, LM3/h;->j(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)J

    move-result-wide v48

    if-nez v44, :cond_37

    const/16 v45, 0x0

    goto :goto_19

    :cond_37
    if-eqz v88, :cond_38

    move-object/from16 v45, v88

    goto :goto_19

    .line 154
    :cond_38
    invoke-static/range {v68 .. v69}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v45, v4

    :goto_19
    if-nez v9, :cond_39

    .line 155
    invoke-virtual {v11}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_39

    .line 156
    invoke-virtual {v11}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v4

    move/from16 v9, v18

    new-array v10, v9, [Lz3/p$b;

    invoke-interface {v4, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Lz3/p$b;

    .line 157
    new-instance v9, Lz3/p;

    const/4 v10, 0x1

    .line 158
    invoke-direct {v9, v15, v10, v4}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    if-nez v35, :cond_39

    .line 159
    invoke-static {v15, v4}, LM3/h;->c(Ljava/lang/String;[Lz3/p$b;)Lz3/p;

    move-result-object v4

    move-object/from16 v43, v9

    goto :goto_1a

    :cond_39
    move-object/from16 v43, v9

    move-object/from16 v4, v35

    :goto_1a
    cmp-long v9, v7, v31

    if-eqz v9, :cond_3a

    cmp-long v10, v48, v31

    if-eqz v10, :cond_3c

    .line 160
    :cond_3a
    new-instance v35, LM3/d$c;

    if-eqz v9, :cond_3b

    move-wide/from16 v46, v7

    :goto_1b
    move-wide/from16 v41, v38

    goto :goto_1c

    :cond_3b
    move-wide/from16 v46, v62

    goto :goto_1b

    :goto_1c
    const-wide/16 v38, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x1

    .line 161
    invoke-direct/range {v35 .. v52}, LM3/d$c;-><init>(Ljava/lang/String;LM3/d$e;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-wide/from16 v38, v41

    move-object/from16 v24, v35

    :cond_3c
    move-object v8, v0

    move-object/from16 v35, v4

    move-object v10, v5

    move-object/from16 v36, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    const/16 v18, 0x0

    :goto_1d
    move-object/from16 v0, p0

    goto/16 :goto_1

    :cond_3d
    move-object/from16 v9, v36

    .line 162
    const-string v10, "#EXT-X-PART"

    invoke-virtual {v12, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_46

    if-nez v44, :cond_3e

    const/16 v45, 0x0

    goto :goto_1e

    :cond_3e
    if-eqz v88, :cond_3f

    move-object/from16 v45, v88

    goto :goto_1e

    .line 163
    :cond_3f
    invoke-static/range {v68 .. v69}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v10

    move-object/from16 v45, v10

    .line 164
    :goto_1e
    invoke-static {v12, v4, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v36

    .line 165
    sget-object v4, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    sget-object v10, LM3/h;->s:Ljava/util/regex/Pattern;

    invoke-static {v12, v10, v4, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v46

    move-object/from16 v89, v5

    mul-double v4, v46, v41

    double-to-long v4, v4

    .line 166
    sget-object v10, LM3/h;->e0:Ljava/util/regex/Pattern;

    .line 167
    invoke-static {v2, v12, v10}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v10

    if-eqz v34, :cond_40

    .line 168
    invoke-interface/range {v55 .. v55}, Ljava/util/List;->isEmpty()Z

    move-result v41

    if-eqz v41, :cond_40

    const/16 v41, 0x1

    goto :goto_1f

    :cond_40
    const/16 v41, 0x0

    :goto_1f
    or-int v51, v10, v41

    .line 169
    sget-object v10, LM3/h;->f0:Ljava/util/regex/Pattern;

    .line 170
    invoke-static {v2, v12, v10}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v50

    const/4 v10, 0x0

    .line 171
    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_42

    .line 172
    sget v10, LC3/d0;->a:I

    const/4 v10, -0x1

    .line 173
    invoke-virtual {v7, v8, v10}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v7

    const/16 v18, 0x0

    .line 174
    aget-object v8, v7, v18

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v41

    .line 175
    array-length v8, v7

    const/4 v10, 0x1

    if-le v8, v10, :cond_41

    .line 176
    aget-object v7, v7, v10

    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v79

    :cond_41
    move-wide/from16 v48, v41

    goto :goto_20

    :cond_42
    move-wide/from16 v48, v31

    :goto_20
    cmp-long v7, v48, v31

    if-nez v7, :cond_43

    move-wide/from16 v46, v62

    goto :goto_21

    :cond_43
    move-wide/from16 v46, v79

    :goto_21
    if-nez v9, :cond_44

    .line 177
    invoke-virtual {v11}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_44

    .line 178
    invoke-virtual {v11}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v8

    const/4 v9, 0x0

    new-array v10, v9, [Lz3/p$b;

    invoke-interface {v8, v10}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Lz3/p$b;

    .line 179
    new-instance v9, Lz3/p;

    const/4 v10, 0x1

    .line 180
    invoke-direct {v9, v15, v10, v8}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    if-nez v35, :cond_44

    .line 181
    invoke-static {v15, v8}, LM3/h;->c(Ljava/lang/String;[Lz3/p$b;)Lz3/p;

    move-result-object v8

    move-object/from16 v43, v9

    goto :goto_22

    :cond_44
    move-object/from16 v43, v9

    move-object/from16 v8, v35

    .line 182
    :goto_22
    new-instance v35, LM3/d$c;

    const/16 v52, 0x0

    move-wide/from16 v41, v38

    move-wide/from16 v38, v4

    invoke-direct/range {v35 .. v52}, LM3/d$c;-><init>(Ljava/lang/String;LM3/d$e;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZZZ)V

    move-object/from16 v5, v35

    move-wide/from16 v9, v38

    move-wide/from16 v38, v41

    move-object/from16 v4, v55

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-long v38, v38, v9

    if-eqz v7, :cond_45

    add-long v46, v46, v48

    :cond_45
    move-wide/from16 v79, v46

    move-object/from16 v55, v4

    move-object/from16 v35, v8

    move-object/from16 v36, v43

    move-object/from16 v4, v70

    move-object/from16 v5, v71

    move-object/from16 v12, v85

    move-object/from16 v7, v86

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    const/16 v18, 0x0

    move-object v8, v0

    goto/16 :goto_1d

    :cond_46
    move-object/from16 v89, v5

    move-object/from16 v4, v55

    .line 183
    const-string v5, "#EXT-X-DATERANGE"

    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    sget-object v8, LM3/h;->t0:Ljava/util/regex/Pattern;

    sget-object v10, LM3/h;->s0:Ljava/util/regex/Pattern;

    sget-object v4, LM3/h;->t:Ljava/util/regex/Pattern;

    move/from16 v36, v7

    sget-object v7, LM3/h;->q0:Ljava/util/regex/Pattern;

    move-object/from16 v43, v9

    sget-object v9, LM3/h;->r0:Ljava/util/regex/Pattern;

    move-object/from16 v90, v11

    sget-object v11, LM3/h;->p0:Ljava/util/regex/Pattern;

    sget-object v1, LM3/h;->n0:Ljava/util/regex/Pattern;

    move-object/from16 v91, v0

    sget-object v0, LM3/h;->o0:Ljava/util/regex/Pattern;

    const-wide/16 v47, 0x0

    move-object/from16 v49, v5

    move-object/from16 v92, v6

    if-eqz v36, :cond_9f

    .line 184
    invoke-static {v12, v0, v13, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "com.apple.hls.interstitial"

    .line 185
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9f

    .line 186
    invoke-static {v12, v1, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v0

    .line 187
    sget-object v1, LM3/h;->u0:Ljava/util/regex/Pattern;

    const/4 v5, 0x0

    invoke-static {v12, v1, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_47

    .line 188
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v21

    move-object/from16 v1, v21

    goto :goto_23

    :cond_47
    move-object v1, v5

    .line 189
    :goto_23
    sget-object v6, LM3/h;->v0:Ljava/util/regex/Pattern;

    invoke-static {v12, v6, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_48

    .line 190
    invoke-static {v6}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v21

    move-object/from16 v6, v21

    goto :goto_24

    :cond_48
    move-object v6, v5

    .line 191
    :goto_24
    invoke-static {v12, v11, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_49

    .line 192
    invoke-static {v11}, LC3/d0;->Q(Ljava/lang/String;)J

    move-result-wide v45

    invoke-static/range {v45 .. v46}, LC3/d0;->N(J)J

    move-result-wide v45

    move-wide/from16 v97, v45

    goto :goto_25

    :cond_49
    move-wide/from16 v97, v66

    .line 193
    :goto_25
    invoke-static {v12, v9, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_4a

    .line 194
    invoke-static {v9}, LC3/d0;->Q(Ljava/lang/String;)J

    move-result-wide v45

    invoke-static/range {v45 .. v46}, LC3/d0;->N(J)J

    move-result-wide v45

    move-wide/from16 v103, v45

    goto :goto_26

    :cond_4a
    move-wide/from16 v103, v66

    .line 195
    :goto_26
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 196
    invoke-static {v12, v7, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    .line 197
    const-string v5, ","

    if-eqz v7, :cond_4e

    .line 198
    sget v11, LC3/d0;->a:I

    const/4 v11, -0x1

    .line 199
    invoke-virtual {v7, v5, v11}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v7

    .line 200
    array-length v11, v7

    move-object/from16 v36, v7

    const/4 v7, 0x0

    :goto_27
    if-ge v7, v11, :cond_4e

    aget-object v45, v36, v7

    move/from16 v46, v7

    .line 201
    invoke-virtual/range {v45 .. v45}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v7

    .line 202
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    move-result v45

    sparse-switch v45, :sswitch_data_0

    :goto_28
    move-object/from16 v105, v13

    move-object/from16 v106, v15

    move-object/from16 v13, v70

    move-object/from16 v15, v71

    :goto_29
    const/16 v45, -0x1

    goto :goto_2a

    :sswitch_0
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v45

    if-nez v45, :cond_4b

    goto :goto_28

    :cond_4b
    move-object/from16 v105, v13

    move-object/from16 v106, v15

    move-object/from16 v13, v70

    move-object/from16 v15, v71

    const/16 v45, 0x2

    goto :goto_2a

    :sswitch_1
    move-object/from16 v105, v13

    move-object/from16 v13, v70

    invoke-virtual {v7, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v45

    move-object/from16 v106, v15

    move-object/from16 v15, v71

    if-nez v45, :cond_4c

    goto :goto_29

    :cond_4c
    const/16 v45, 0x1

    goto :goto_2a

    :sswitch_2
    move-object/from16 v105, v13

    move-object/from16 v106, v15

    move-object/from16 v13, v70

    move-object/from16 v15, v71

    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v45

    if-nez v45, :cond_4d

    goto :goto_29

    :cond_4d
    const/16 v45, 0x0

    :goto_2a
    packed-switch v45, :pswitch_data_0

    :goto_2b
    const/16 v19, 0x1

    goto :goto_2c

    .line 203
    :pswitch_0
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2b

    :goto_2c
    add-int/lit8 v7, v46, 0x1

    move-object/from16 v70, v13

    move-object/from16 v71, v15

    move-object/from16 v13, v105

    move-object/from16 v15, v106

    goto :goto_27

    :cond_4e
    move-object/from16 v105, v13

    move-object/from16 v106, v15

    move-object/from16 v13, v70

    move-object/from16 v15, v71

    move-object/from16 v36, v6

    const-wide/high16 v6, -0x4010000000000000L    # -1.0

    .line 204
    invoke-static {v12, v4, v6, v7, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v45

    cmpl-double v4, v45, v47

    if-ltz v4, :cond_4f

    mul-double v6, v45, v41

    double-to-long v6, v6

    move-wide/from16 v111, v6

    const-wide/high16 v6, -0x4010000000000000L    # -1.0

    goto :goto_2d

    :cond_4f
    move-wide/from16 v111, v66

    .line 205
    :goto_2d
    invoke-static {v12, v10, v6, v7, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v10

    cmpl-double v4, v10, v47

    if-ltz v4, :cond_50

    mul-double v10, v10, v41

    double-to-long v6, v10

    move-wide/from16 v117, v6

    goto :goto_2e

    :cond_50
    move-wide/from16 v117, v66

    .line 206
    :goto_2e
    invoke-static {v2, v12, v8}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v4

    .line 207
    sget-object v6, LM3/h;->w0:Ljava/util/regex/Pattern;

    const-wide/16 v7, 0x1

    .line 208
    invoke-static {v12, v6, v7, v8, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v10

    cmpl-double v6, v10, v7

    if-eqz v6, :cond_51

    mul-double v10, v10, v41

    double-to-long v6, v10

    move-wide/from16 v123, v6

    goto :goto_2f

    :cond_51
    move-wide/from16 v123, v66

    .line 209
    :goto_2f
    sget-object v6, LM3/h;->x0:Ljava/util/regex/Pattern;

    const-wide/high16 v7, -0x4010000000000000L    # -1.0

    .line 210
    invoke-static {v12, v6, v7, v8, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v10

    cmpl-double v6, v10, v47

    if-ltz v6, :cond_52

    mul-double v10, v10, v41

    double-to-long v6, v10

    move-wide/from16 v129, v6

    goto :goto_30

    :cond_52
    move-wide/from16 v129, v66

    .line 211
    :goto_30
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 212
    sget-object v7, LM3/h;->y0:Ljava/util/regex/Pattern;

    const/4 v10, 0x0

    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_54

    .line 213
    sget v8, LC3/d0;->a:I

    const/4 v11, -0x1

    .line 214
    invoke-virtual {v7, v5, v11}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v7

    .line 215
    array-length v8, v7

    const/4 v10, 0x0

    :goto_31
    if-ge v10, v8, :cond_54

    aget-object v11, v7, v10

    .line 216
    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    .line 217
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v45, v4

    const-string v4, "IN"

    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_53

    const-string v4, "OUT"

    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_53

    :goto_32
    const/16 v19, 0x1

    goto :goto_33

    .line 218
    :cond_53
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_32

    :goto_33
    add-int/lit8 v10, v10, 0x1

    move/from16 v4, v45

    goto :goto_31

    :cond_54
    move/from16 v45, v4

    .line 219
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 220
    sget-object v7, LM3/h;->z0:Ljava/util/regex/Pattern;

    const/4 v10, 0x0

    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_56

    .line 221
    sget v8, LC3/d0;->a:I

    const/4 v11, -0x1

    .line 222
    invoke-virtual {v7, v5, v11}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v5

    .line 223
    array-length v7, v5

    const/4 v8, 0x0

    :goto_34
    if-ge v8, v7, :cond_56

    aget-object v10, v5, v8

    .line 224
    invoke-virtual {v10}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v10

    .line 225
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v11, "JUMP"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_55

    const-string v11, "SKIP"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_55

    :goto_35
    const/16 v19, 0x1

    goto :goto_36

    .line 226
    :cond_55
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_35

    :goto_36
    add-int/lit8 v8, v8, 0x1

    goto :goto_34

    :cond_56
    const/16 v19, 0x1

    .line 227
    sget-object v5, LM3/h;->A0:Ljava/util/regex/Pattern;

    const/4 v10, 0x0

    invoke-static {v12, v5, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_57

    .line 228
    const-string v7, "NO"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    xor-int/lit8 v5, v5, 0x1

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v21

    move-object/from16 v5, v21

    goto :goto_37

    :cond_57
    move-object v5, v10

    .line 229
    :goto_37
    sget-object v7, LM3/h;->B0:Ljava/util/regex/Pattern;

    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_59

    .line 230
    const-string v8, "RANGE"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_58

    goto :goto_38

    .line 231
    :cond_58
    const-string v8, "POINT"

    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_59

    goto :goto_38

    :cond_59
    const/4 v8, 0x0

    .line 232
    :goto_38
    sget-object v7, LM3/h;->C0:Ljava/util/regex/Pattern;

    const/4 v10, 0x0

    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_5b

    .line 233
    const-string v10, "PRIMARY"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5a

    goto :goto_39

    .line 234
    :cond_5a
    const-string v10, "HIGHLIGHT"

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5b

    goto :goto_39

    :cond_5b
    const/4 v10, 0x0

    .line 235
    :goto_39
    sget-object v7, LM3/h;->D0:Ljava/util/regex/Pattern;

    move-object/from16 v46, v10

    const-wide/high16 v10, -0x4010000000000000L    # -1.0

    .line 236
    invoke-static {v12, v7, v10, v11, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v49

    cmpl-double v7, v49, v47

    if-ltz v7, :cond_5c

    mul-double v10, v49, v41

    double-to-long v10, v10

    move-wide/from16 v135, v10

    goto :goto_3a

    :cond_5c
    move-wide/from16 v135, v66

    .line 237
    :goto_3a
    sget-object v7, LM3/h;->E0:Ljava/util/regex/Pattern;

    const-wide/high16 v10, -0x4010000000000000L    # -1.0

    .line 238
    invoke-static {v12, v7, v10, v11, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v10

    cmpl-double v7, v10, v47

    if-ltz v7, :cond_5d

    mul-double v10, v10, v41

    double-to-long v10, v10

    move-wide/from16 v51, v10

    goto :goto_3b

    :cond_5d
    move-wide/from16 v51, v66

    .line 239
    :goto_3b
    sget-object v7, LM3/h;->F0:Ljava/util/regex/Pattern;

    const/4 v10, 0x0

    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    .line 240
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    const/16 v11, 0x11

    .line 241
    invoke-virtual {v12, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .line 242
    sget-object v12, LM3/h;->H0:Ljava/util/regex/Pattern;

    .line 243
    invoke-static {v2, v11, v12}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    move-result-object v12

    .line 244
    :goto_3c
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    move-result v41

    if-eqz v41, :cond_6e

    move-object/from16 v41, v12

    .line 245
    invoke-virtual/range {v41 .. v41}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    move-result-object v12

    .line 246
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    move-result v42

    move-object/from16 v137, v15

    sparse-switch v42, :sswitch_data_1

    :goto_3d
    const/4 v15, -0x1

    goto/16 :goto_3f

    :sswitch_3
    const-string v15, "X-SKIP-CONTROL-LABEL-ID="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_5e

    goto/16 :goto_3e

    :cond_5e
    const/16 v15, 0xb

    goto/16 :goto_3f

    :sswitch_4
    const-string v15, "X-ASSET-URI="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_5f

    goto/16 :goto_3e

    :cond_5f
    const/16 v15, 0xa

    goto/16 :goto_3f

    :sswitch_5
    const-string v15, "X-RESUME-OFFSET="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_60

    goto/16 :goto_3e

    :cond_60
    const/16 v15, 0x9

    goto/16 :goto_3f

    :sswitch_6
    const-string v15, "X-RESTRICT="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_61

    goto/16 :goto_3e

    :cond_61
    const/16 v15, 0x8

    goto/16 :goto_3f

    :sswitch_7
    const-string v15, "X-SKIP-CONTROL-OFFSET="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_62

    goto :goto_3e

    :cond_62
    const/4 v15, 0x7

    goto :goto_3f

    :sswitch_8
    const-string v15, "X-SKIP-CONTROL-DURATION="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_63

    goto :goto_3e

    :cond_63
    const/4 v15, 0x6

    goto :goto_3f

    :sswitch_9
    const-string v15, "X-TIMELINE-OCCUPIES="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_64

    goto :goto_3e

    :cond_64
    const/4 v15, 0x5

    goto :goto_3f

    :sswitch_a
    const-string v15, "X-ASSET-LIST="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_65

    goto :goto_3e

    :cond_65
    const/4 v15, 0x4

    goto :goto_3f

    :sswitch_b
    const-string v15, "X-TIMELINE-STYLE="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_66

    goto :goto_3e

    :cond_66
    const/4 v15, 0x3

    goto :goto_3f

    :sswitch_c
    const-string v15, "X-PLAYOUT-LIMIT="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_67

    goto :goto_3e

    :cond_67
    const/4 v15, 0x2

    goto :goto_3f

    :sswitch_d
    const-string v15, "X-CONTENT-MAY-VARY="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_68

    goto :goto_3e

    :cond_68
    const/4 v15, 0x1

    goto :goto_3f

    :sswitch_e
    const-string v15, "X-SNAP="

    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_69

    :goto_3e
    goto/16 :goto_3d

    :cond_69
    const/4 v15, 0x0

    :goto_3f
    packed-switch v15, :pswitch_data_1

    move-object/from16 v138, v13

    const/4 v13, 0x0

    const/4 v15, 0x1

    .line 247
    invoke-static {v15, v13, v12}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 248
    const-string v13, "="

    .line 249
    invoke-static {v12, v13}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 250
    invoke-virtual {v11, v13}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v19

    .line 251
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v13

    add-int v13, v13, v19

    move/from16 v19, v15

    .line 252
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v15

    move-object/from16 v139, v3

    add-int/lit8 v3, v13, 0x1

    if-ne v15, v3, :cond_6a

    const/4 v3, 0x1

    goto :goto_40

    :cond_6a
    const/4 v3, 0x2

    :goto_40
    add-int/2addr v3, v13

    .line 253
    invoke-virtual {v11, v13, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v3

    .line 254
    const-string v13, "\""

    invoke-virtual {v3, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_6b

    .line 255
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "=\"([^\"]*+)\""

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    .line 256
    invoke-static {v11, v3, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v3

    .line 257
    new-instance v13, LM3/d$a;

    const/4 v15, 0x0

    invoke-direct {v13, v12, v3, v15}, LM3/d$a;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    move-object/from16 v42, v7

    move-object v15, v8

    goto :goto_42

    .line 258
    :cond_6b
    const-string v13, "0x"

    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_6c

    const-string v13, "0X"

    invoke-virtual {v3, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6d

    :cond_6c
    move-object/from16 v42, v7

    move-object v15, v8

    goto :goto_41

    .line 259
    :cond_6d
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "=([\\d\\.]+)\\b"

    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    .line 260
    new-instance v13, LM3/d$a;

    .line 261
    sget-object v15, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    invoke-static {v11, v3, v15, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v42, v7

    move-object v15, v8

    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v7

    .line 262
    invoke-direct {v13, v12, v7, v8}, LM3/d$a;-><init>(Ljava/lang/String;D)V

    goto :goto_42

    .line 263
    :goto_41
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "=(0[xX][A-F0-9]+)"

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    .line 264
    invoke-static {v11, v3, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v3

    .line 265
    new-instance v13, LM3/d$a;

    const/4 v8, 0x1

    invoke-direct {v13, v12, v3, v8}, LM3/d$a;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 266
    :goto_42
    invoke-virtual {v10, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_43

    :pswitch_1
    move-object/from16 v139, v3

    move-object/from16 v42, v7

    move-object v15, v8

    move-object/from16 v138, v13

    :goto_43
    move-object v8, v15

    move-object/from16 v12, v41

    move-object/from16 v7, v42

    move-object/from16 v15, v137

    move-object/from16 v13, v138

    move-object/from16 v3, v139

    goto/16 :goto_3c

    :cond_6e
    move-object/from16 v139, v3

    move-object/from16 v42, v7

    move-object/from16 v138, v13

    move-object/from16 v137, v15

    move-object/from16 v3, v86

    move-object v15, v8

    .line 267
    invoke-virtual {v3, v0}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6f

    .line 268
    invoke-virtual {v3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LM3/d$b$a;

    goto :goto_44

    .line 269
    :cond_6f
    new-instance v7, LM3/d$b$a;

    invoke-direct {v7, v0}, LM3/d$b$a;-><init>(Ljava/lang/String;)V

    :goto_44
    if-nez v1, :cond_70

    .line 270
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_45

    .line 271
    :cond_70
    iget-object v8, v7, LM3/d$b$a;->c:Landroid/net/Uri;

    if-eqz v8, :cond_71

    .line 272
    invoke-virtual {v8, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v8

    const-string v11, "Can\'t change assetUri from %s to %s"

    iget-object v12, v7, LM3/d$b$a;->c:Landroid/net/Uri;

    .line 273
    invoke-static {v8, v11, v12, v1}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 274
    :cond_71
    iput-object v1, v7, LM3/d$b$a;->c:Landroid/net/Uri;

    :goto_45
    if-nez v36, :cond_72

    goto :goto_46

    .line 275
    :cond_72
    iget-object v1, v7, LM3/d$b$a;->d:Landroid/net/Uri;

    move-object/from16 v8, v36

    if-eqz v1, :cond_73

    .line 276
    invoke-virtual {v1, v8}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v11, "Can\'t change assetListUri from %s to %s"

    iget-object v12, v7, LM3/d$b$a;->d:Landroid/net/Uri;

    .line 277
    invoke-static {v1, v11, v12, v8}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 278
    :cond_73
    iput-object v8, v7, LM3/d$b$a;->d:Landroid/net/Uri;

    :goto_46
    cmp-long v1, v97, v66

    if-nez v1, :cond_74

    goto :goto_48

    .line 279
    :cond_74
    iget-wide v11, v7, LM3/d$b$a;->e:J

    cmp-long v1, v11, v66

    if-eqz v1, :cond_76

    cmp-long v1, v11, v97

    if-nez v1, :cond_75

    const/16 v93, 0x1

    goto :goto_47

    :cond_75
    const/16 v93, 0x0

    .line 280
    :goto_47
    const-string v94, "Can\'t change startDateUnixUs from %s to %s"

    move-wide/from16 v95, v11

    invoke-static/range {v93 .. v98}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_76
    move-wide/from16 v11, v97

    .line 281
    iput-wide v11, v7, LM3/d$b$a;->e:J

    :goto_48
    cmp-long v1, v103, v66

    if-nez v1, :cond_77

    goto :goto_4a

    .line 282
    :cond_77
    iget-wide v11, v7, LM3/d$b$a;->f:J

    cmp-long v1, v11, v66

    if-eqz v1, :cond_79

    cmp-long v1, v11, v103

    if-nez v1, :cond_78

    const/16 v99, 0x1

    goto :goto_49

    :cond_78
    const/16 v99, 0x0

    .line 283
    :goto_49
    const-string v100, "Can\'t change endDateUnixUs from %s to %s"

    move-wide/from16 v101, v11

    invoke-static/range {v99 .. v104}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_79
    move-wide/from16 v11, v103

    .line 284
    iput-wide v11, v7, LM3/d$b$a;->f:J

    :goto_4a
    cmp-long v1, v111, v66

    if-nez v1, :cond_7a

    goto :goto_4c

    .line 285
    :cond_7a
    iget-wide v11, v7, LM3/d$b$a;->g:J

    cmp-long v1, v11, v66

    if-eqz v1, :cond_7c

    cmp-long v1, v11, v111

    if-nez v1, :cond_7b

    const/16 v107, 0x1

    goto :goto_4b

    :cond_7b
    const/16 v107, 0x0

    .line 286
    :goto_4b
    const-string v108, "Can\'t change durationUs from %s to %s"

    move-wide/from16 v109, v11

    invoke-static/range {v107 .. v112}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_7c
    move-wide/from16 v11, v111

    .line 287
    iput-wide v11, v7, LM3/d$b$a;->g:J

    :goto_4c
    cmp-long v1, v117, v66

    if-nez v1, :cond_7d

    goto :goto_4e

    .line 288
    :cond_7d
    iget-wide v11, v7, LM3/d$b$a;->h:J

    cmp-long v1, v11, v66

    if-eqz v1, :cond_7f

    cmp-long v1, v11, v117

    if-nez v1, :cond_7e

    const/16 v113, 0x1

    goto :goto_4d

    :cond_7e
    const/16 v113, 0x0

    .line 289
    :goto_4d
    const-string v114, "Can\'t change plannedDurationUs from %s to %s"

    move-wide/from16 v115, v11

    invoke-static/range {v113 .. v118}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_7f
    move-wide/from16 v11, v117

    .line 290
    iput-wide v11, v7, LM3/d$b$a;->h:J

    .line 291
    :goto_4e
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const-string v8, " to "

    const-string v11, ", "

    if-eqz v1, :cond_80

    goto :goto_4f

    .line 292
    :cond_80
    iget-object v1, v7, LM3/d$b$a;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_81

    .line 293
    iget-object v1, v7, LM3/d$b$a;->i:Ljava/util/ArrayList;

    .line 294
    invoke-virtual {v1, v9}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v1

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "Can\'t change cue from "

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v13, v7, LM3/d$b$a;->i:Ljava/util/ArrayList;

    .line 295
    invoke-static {v11, v13}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    invoke-static {v11, v9}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    .line 297
    invoke-static {v12, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 298
    :cond_81
    iput-object v9, v7, LM3/d$b$a;->i:Ljava/util/ArrayList;

    :goto_4f
    if-nez v45, :cond_82

    goto :goto_50

    :cond_82
    const/4 v1, 0x1

    .line 299
    iput-boolean v1, v7, LM3/d$b$a;->j:Z

    :goto_50
    cmp-long v1, v123, v66

    if-nez v1, :cond_83

    .line 300
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_52

    .line 301
    :cond_83
    iget-wide v12, v7, LM3/d$b$a;->k:J

    cmp-long v1, v12, v66

    if-eqz v1, :cond_85

    cmp-long v1, v12, v123

    if-nez v1, :cond_84

    const/16 v119, 0x1

    goto :goto_51

    :cond_84
    const/16 v119, 0x0

    .line 302
    :goto_51
    const-string v120, "Can\'t change resumeOffsetUs from %s to %s"

    move-wide/from16 v121, v12

    invoke-static/range {v119 .. v124}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_85
    move-wide/from16 v12, v123

    .line 303
    iput-wide v12, v7, LM3/d$b$a;->k:J

    :goto_52
    cmp-long v1, v129, v66

    if-nez v1, :cond_86

    goto :goto_54

    .line 304
    :cond_86
    iget-wide v12, v7, LM3/d$b$a;->l:J

    cmp-long v1, v12, v66

    if-eqz v1, :cond_88

    cmp-long v1, v12, v129

    if-nez v1, :cond_87

    const/16 v125, 0x1

    goto :goto_53

    :cond_87
    const/16 v125, 0x0

    .line 305
    :goto_53
    const-string v126, "Can\'t change playoutLimitUs from %s to %s"

    move-wide/from16 v127, v12

    invoke-static/range {v125 .. v130}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_88
    move-wide/from16 v12, v129

    .line 306
    iput-wide v12, v7, LM3/d$b$a;->l:J

    .line 307
    :goto_54
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_89

    goto :goto_55

    .line 308
    :cond_89
    iget-object v1, v7, LM3/d$b$a;->m:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8a

    .line 309
    iget-object v1, v7, LM3/d$b$a;->m:Ljava/util/ArrayList;

    .line 310
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v1

    new-instance v9, Ljava/lang/StringBuilder;

    const-string v12, "Can\'t change snapTypes from "

    invoke-direct {v9, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v12, v7, LM3/d$b$a;->m:Ljava/util/ArrayList;

    .line 311
    invoke-static {v11, v12}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    invoke-static {v11, v6}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    .line 313
    invoke-static {v9, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 314
    :cond_8a
    iput-object v6, v7, LM3/d$b$a;->m:Ljava/util/ArrayList;

    .line 315
    :goto_55
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_8b

    goto :goto_56

    .line 316
    :cond_8b
    iget-object v1, v7, LM3/d$b$a;->n:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8c

    .line 317
    iget-object v1, v7, LM3/d$b$a;->n:Ljava/util/ArrayList;

    .line 318
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->equals(Ljava/lang/Object;)Z

    move-result v1

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v9, "Can\'t change restrictions from "

    invoke-direct {v6, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v9, v7, LM3/d$b$a;->n:Ljava/util/ArrayList;

    .line 319
    invoke-static {v11, v9}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 320
    invoke-static {v11, v4}, Ljava/lang/String;->join(Ljava/lang/CharSequence;Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 321
    invoke-static {v6, v1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 322
    :cond_8c
    iput-object v4, v7, LM3/d$b$a;->n:Ljava/util/ArrayList;

    .line 323
    :goto_56
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_8d

    goto :goto_59

    :cond_8d
    const/4 v9, 0x0

    .line 324
    :goto_57
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v9, v1, :cond_90

    .line 325
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LM3/d$a;

    .line 326
    iget-object v4, v1, LM3/d$a;->a:Ljava/lang/String;

    .line 327
    iget-object v6, v7, LM3/d$b$a;->b:Ljava/util/HashMap;

    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LM3/d$a;

    if-eqz v8, :cond_8f

    .line 328
    invoke-virtual {v8, v1}, LM3/d$a;->equals(Ljava/lang/Object;)Z

    move-result v11

    .line 329
    iget-wide v12, v8, LM3/d$a;->c:D

    invoke-static {v12, v13}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v12

    move/from16 v36, v9

    move-object v13, v10

    .line 330
    iget-wide v9, v1, LM3/d$a;->c:D

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    iget-object v8, v8, LM3/d$a;->d:Ljava/lang/String;

    iget-object v10, v1, LM3/d$a;->d:Ljava/lang/String;

    filled-new-array {v4, v8, v12, v10, v9}, [Ljava/lang/Object;

    move-result-object v8

    if-eqz v11, :cond_8e

    goto :goto_58

    .line 331
    :cond_8e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t change %s from %s %s to %s %s"

    invoke-static {v1, v8}, LBd/c;->k(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_8f
    move/from16 v36, v9

    move-object v13, v10

    .line 332
    :goto_58
    invoke-virtual {v6, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v19, 0x1

    add-int/lit8 v9, v36, 0x1

    move-object v10, v13

    goto :goto_57

    :cond_90
    :goto_59
    if-nez v5, :cond_91

    goto :goto_5a

    .line 333
    :cond_91
    iget-object v1, v7, LM3/d$b$a;->o:Ljava/lang/Boolean;

    if-eqz v1, :cond_92

    .line 334
    invoke-virtual {v1, v5}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v4, "Can\'t change contentMayVary from %s to %s"

    iget-object v6, v7, LM3/d$b$a;->o:Ljava/lang/Boolean;

    .line 335
    invoke-static {v1, v4, v6, v5}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 336
    :cond_92
    iput-object v5, v7, LM3/d$b$a;->o:Ljava/lang/Boolean;

    :goto_5a
    if-nez v15, :cond_93

    goto :goto_5b

    .line 337
    :cond_93
    iget-object v1, v7, LM3/d$b$a;->p:Ljava/lang/String;

    if-eqz v1, :cond_94

    .line 338
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v4, "Can\'t change timelineOccupies from %s to %s"

    iget-object v5, v7, LM3/d$b$a;->p:Ljava/lang/String;

    .line 339
    invoke-static {v1, v4, v5, v15}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 340
    :cond_94
    iput-object v15, v7, LM3/d$b$a;->p:Ljava/lang/String;

    :goto_5b
    if-nez v46, :cond_95

    goto :goto_5c

    .line 341
    :cond_95
    iget-object v1, v7, LM3/d$b$a;->q:Ljava/lang/String;

    move-object/from16 v10, v46

    if-eqz v1, :cond_96

    .line 342
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v4, "Can\'t change timelineStyle from %s to %s"

    iget-object v5, v7, LM3/d$b$a;->q:Ljava/lang/String;

    .line 343
    invoke-static {v1, v4, v5, v10}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 344
    :cond_96
    iput-object v10, v7, LM3/d$b$a;->q:Ljava/lang/String;

    :goto_5c
    cmp-long v1, v135, v66

    if-nez v1, :cond_97

    goto :goto_5e

    .line 345
    :cond_97
    iget-wide v4, v7, LM3/d$b$a;->r:J

    cmp-long v1, v4, v66

    if-eqz v1, :cond_99

    cmp-long v1, v4, v135

    if-nez v1, :cond_98

    const/16 v131, 0x1

    goto :goto_5d

    :cond_98
    const/16 v131, 0x0

    .line 346
    :goto_5d
    const-string v132, "Can\'t change skipControlOffsetUs from %s to %s"

    move-wide/from16 v133, v4

    invoke-static/range {v131 .. v136}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_99
    move-wide/from16 v10, v135

    .line 347
    iput-wide v10, v7, LM3/d$b$a;->r:J

    :goto_5e
    cmp-long v1, v51, v66

    if-nez v1, :cond_9a

    goto :goto_60

    .line 348
    :cond_9a
    iget-wide v4, v7, LM3/d$b$a;->s:J

    cmp-long v1, v4, v66

    if-eqz v1, :cond_9c

    cmp-long v1, v4, v51

    if-nez v1, :cond_9b

    const/16 v47, 0x1

    goto :goto_5f

    :cond_9b
    const/16 v47, 0x0

    .line 349
    :goto_5f
    const-string v48, "Can\'t change skipControlDurationUs from %s to %s"

    move-wide/from16 v49, v4

    invoke-static/range {v47 .. v52}, LF3/m;->p(ZLjava/lang/String;JJ)V

    :cond_9c
    move-wide/from16 v10, v51

    .line 350
    iput-wide v10, v7, LM3/d$b$a;->s:J

    :goto_60
    if-nez v42, :cond_9d

    goto :goto_61

    .line 351
    :cond_9d
    iget-object v1, v7, LM3/d$b$a;->t:Ljava/lang/String;

    move-object/from16 v4, v42

    if-eqz v1, :cond_9e

    .line 352
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v5, "Can\'t change skipControlLabelId from %s to %s"

    iget-object v6, v7, LM3/d$b$a;->t:Ljava/lang/String;

    .line 353
    invoke-static {v1, v5, v6, v4}, LF3/m;->r(ZLjava/lang/String;Ljava/lang/Object;Ljava/lang/Comparable;)V

    .line 354
    :cond_9e
    iput-object v4, v7, LM3/d$b$a;->t:Ljava/lang/String;

    .line 355
    :goto_61
    invoke-virtual {v3, v0, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v86, v3

    move-object/from16 v4, v17

    move-wide/from16 v52, v53

    move-object/from16 v0, v55

    move-wide/from16 v45, v76

    move-object/from16 v41, v83

    move/from16 v54, v84

    move-object/from16 v7, v85

    move-object/from16 v3, v92

    move-object/from16 v12, v106

    move-object/from16 v9, v137

    move-object/from16 v15, v138

    move-object/from16 v13, v139

    goto/16 :goto_74

    :cond_9f
    move-object/from16 v139, v3

    move-object/from16 v105, v13

    move-object/from16 v106, v15

    move-object/from16 v138, v70

    move-object/from16 v137, v71

    move-object/from16 v3, v86

    move-object/from16 v5, v49

    .line 356
    invoke-virtual {v12, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_b1

    .line 357
    invoke-static {v12, v1, v14, v2}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v1

    const/4 v5, 0x0

    .line 358
    invoke-static {v12, v0, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v0

    .line 359
    invoke-static {v12, v11, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_a0

    .line 360
    invoke-static {v6}, LC3/d0;->Q(Ljava/lang/String;)J

    move-result-wide v45

    invoke-static/range {v45 .. v46}, LC3/d0;->N(J)J

    move-result-wide v45

    move-wide/from16 v140, v45

    goto :goto_62

    :cond_a0
    move-wide/from16 v140, v66

    .line 361
    :goto_62
    invoke-static {v12, v9, v5, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_a1

    .line 362
    invoke-static {v6}, LC3/d0;->Q(Ljava/lang/String;)J

    move-result-wide v5

    invoke-static {v5, v6}, LC3/d0;->N(J)J

    move-result-wide v5

    move-wide/from16 v45, v5

    :goto_63
    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    goto :goto_64

    :cond_a1
    move-wide/from16 v45, v66

    goto :goto_63

    .line 363
    :goto_64
    invoke-static {v12, v4, v5, v6, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v49

    cmpl-double v4, v49, v47

    if-ltz v4, :cond_a2

    mul-double v5, v49, v41

    double-to-long v4, v5

    move-object/from16 v86, v3

    move-wide/from16 v49, v4

    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    goto :goto_65

    :cond_a2
    move-object/from16 v86, v3

    move-wide v3, v5

    move-wide/from16 v49, v66

    .line 364
    :goto_65
    invoke-static {v12, v10, v3, v4, v2}, LM3/h;->h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D

    move-result-wide v3

    cmpl-double v5, v3, v47

    if-ltz v5, :cond_a3

    mul-double v3, v3, v41

    double-to-long v3, v3

    goto :goto_66

    :cond_a3
    move-wide/from16 v3, v66

    .line 365
    :goto_66
    invoke-static {v2, v12, v8}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    move-result v5

    .line 366
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const/4 v10, 0x0

    .line 367
    invoke-static {v12, v7, v10, v14, v2}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_a7

    .line 368
    invoke-static {v7}, LC3/d0;->Y(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v7

    array-length v8, v7

    const/4 v9, 0x0

    :goto_67
    if-ge v9, v8, :cond_a7

    aget-object v11, v7, v9

    .line 369
    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v11

    .line 370
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v12

    sparse-switch v12, :sswitch_data_2

    move-object/from16 v12, v137

    move-object/from16 v15, v138

    move-object/from16 v13, v139

    :goto_68
    const/16 v21, -0x1

    goto :goto_69

    :sswitch_f
    move-object/from16 v13, v139

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_a4

    move-object/from16 v12, v137

    move-object/from16 v15, v138

    goto :goto_68

    :cond_a4
    move-object/from16 v12, v137

    move-object/from16 v15, v138

    const/16 v21, 0x2

    goto :goto_69

    :sswitch_10
    move-object/from16 v15, v138

    move-object/from16 v13, v139

    invoke-virtual {v11, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_a5

    move-object/from16 v12, v137

    goto :goto_68

    :cond_a5
    move-object/from16 v12, v137

    const/16 v21, 0x1

    goto :goto_69

    :sswitch_11
    move-object/from16 v12, v137

    move-object/from16 v15, v138

    move-object/from16 v13, v139

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v21

    if-nez v21, :cond_a6

    goto :goto_68

    :cond_a6
    const/16 v21, 0x0

    :goto_69
    packed-switch v21, :pswitch_data_2

    :goto_6a
    const/16 v19, 0x1

    goto :goto_6b

    .line 371
    :pswitch_2
    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6a

    :goto_6b
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v137, v12

    move-object/from16 v139, v13

    move-object/from16 v138, v15

    goto :goto_67

    :cond_a7
    move-object/from16 v12, v137

    move-object/from16 v15, v138

    move-object/from16 v13, v139

    move-object/from16 v7, v85

    .line 372
    invoke-virtual {v7, v1}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_a8

    .line 373
    invoke-virtual {v7, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lz3/n$a;

    .line 374
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_6c

    .line 375
    :cond_a8
    new-instance v8, Lz3/n$a;

    invoke-direct {v8, v1}, Lz3/n$a;-><init>(Ljava/lang/String;)V

    :goto_6c
    if-eqz v0, :cond_a9

    .line 376
    iput-object v0, v8, Lz3/n$a;->b:Ljava/lang/String;

    :cond_a9
    move-wide/from16 v10, v140

    cmp-long v0, v10, v66

    if-eqz v0, :cond_aa

    .line 377
    iput-wide v10, v8, Lz3/n$a;->c:J

    :cond_aa
    cmp-long v0, v45, v66

    if-eqz v0, :cond_ab

    move-wide/from16 v9, v45

    .line 378
    iput-wide v9, v8, Lz3/n$a;->d:J

    :cond_ab
    cmp-long v0, v49, v66

    if-eqz v0, :cond_ac

    move-wide/from16 v9, v49

    .line 379
    iput-wide v9, v8, Lz3/n$a;->e:J

    :cond_ac
    cmp-long v0, v3, v66

    if-eqz v0, :cond_ad

    .line 380
    iput-wide v3, v8, Lz3/n$a;->f:J

    .line 381
    :cond_ad
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_ae

    .line 382
    iput-object v6, v8, Lz3/n$a;->g:Ljava/util/AbstractCollection;

    :cond_ae
    if-eqz v5, :cond_af

    const/4 v10, 0x1

    .line 383
    iput-boolean v10, v8, Lz3/n$a;->h:Z

    .line 384
    :cond_af
    invoke-virtual {v7, v1, v8}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v9, v12

    :cond_b0
    move-object/from16 v4, v17

    move-wide/from16 v52, v53

    move-object/from16 v0, v55

    move-wide/from16 v45, v76

    move-object/from16 v41, v83

    move/from16 v54, v84

    move-object/from16 v3, v92

    move-object/from16 v12, v106

    goto/16 :goto_74

    :cond_b1
    move-object/from16 v86, v3

    move-object/from16 v7, v85

    move-object/from16 v9, v137

    move-object/from16 v15, v138

    move-object/from16 v13, v139

    .line 385
    const-string v0, "#"

    invoke-virtual {v12, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_b0

    if-nez v44, :cond_b2

    const/16 v49, 0x0

    goto :goto_6d

    :cond_b2
    if-eqz v88, :cond_b3

    move-object/from16 v49, v88

    goto :goto_6d

    .line 386
    :cond_b3
    invoke-static/range {v68 .. v69}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v48

    move-object/from16 v49, v48

    :goto_6d
    add-long v0, v68, v45

    .line 387
    invoke-static {v12, v14, v2}, LM3/h;->m(Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v4, v17

    .line 388
    invoke-virtual {v4, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LM3/d$e;

    cmp-long v6, v53, v31

    if-nez v6, :cond_b4

    move-wide/from16 v50, v62

    goto :goto_6e

    :cond_b4
    if-eqz v78, :cond_b5

    if-nez v37, :cond_b5

    if-nez v5, :cond_b5

    .line 389
    new-instance v68, LM3/d$e;

    const/16 v75, 0x0

    const-wide/16 v70, 0x0

    const/16 v74, 0x0

    move-object/from16 v69, v3

    invoke-direct/range {v68 .. v75}, LM3/d$e;-><init>(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;)V

    move-object/from16 v5, v68

    .line 390
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b5
    move-wide/from16 v50, v72

    :goto_6e
    if-nez v43, :cond_b7

    .line 391
    invoke-virtual/range {v90 .. v90}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_b7

    .line 392
    invoke-virtual/range {v90 .. v90}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    move-result-object v8

    const/4 v10, 0x0

    new-array v11, v10, [Lz3/p$b;

    invoke-interface {v8, v11}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [Lz3/p$b;

    .line 393
    new-instance v11, Lz3/p;

    move-object/from16 v12, v106

    const/4 v10, 0x1

    .line 394
    invoke-direct {v11, v12, v10, v8}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    if-nez v35, :cond_b6

    .line 395
    invoke-static {v12, v8}, LM3/h;->c(Ljava/lang/String;[Lz3/p$b;)Lz3/p;

    move-result-object v8

    move-object/from16 v35, v8

    :cond_b6
    move-object/from16 v47, v11

    goto :goto_6f

    :cond_b7
    move-object/from16 v12, v106

    move-object/from16 v47, v43

    :goto_6f
    cmp-long v8, v81, v66

    if-nez v8, :cond_b8

    move-wide/from16 v68, v0

    move-object/from16 v17, v4

    move-object v5, v9

    move-object v3, v13

    move-object v4, v15

    move-object/from16 v36, v47

    move-wide/from16 v72, v50

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    move-object/from16 v11, v90

    move-object/from16 v8, v91

    move-object/from16 v6, v92

    move-object/from16 v13, v105

    const/16 v18, 0x0

    :goto_70
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v15, v12

    :goto_71
    move-object v12, v7

    goto/16 :goto_3

    .line 396
    :cond_b8
    new-instance v38, LM3/d$e;

    move-object/from16 v48, v44

    move/from16 v44, v40

    if-eqz v37, :cond_b9

    move-object/from16 v40, v37

    :goto_72
    move-object/from16 v39, v3

    move-wide/from16 v52, v53

    move-wide/from16 v45, v76

    move-wide/from16 v42, v81

    move-object/from16 v41, v83

    move/from16 v54, v84

    goto :goto_73

    :cond_b9
    move-object/from16 v40, v5

    goto :goto_72

    .line 397
    :goto_73
    invoke-direct/range {v38 .. v55}, LM3/d$e;-><init>(Ljava/lang/String;LM3/d$e;Ljava/lang/String;JIJLz3/p;Ljava/lang/String;Ljava/lang/String;JJZLjava/util/List;)V

    move-object/from16 v5, v38

    move-wide/from16 v81, v42

    move/from16 v40, v44

    move-object/from16 v44, v48

    move-object/from16 v3, v92

    .line 398
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-long v38, v45, v81

    .line 399
    new-instance v55, Ljava/util/ArrayList;

    invoke-direct/range {v55 .. v55}, Ljava/util/ArrayList;-><init>()V

    if-eqz v6, :cond_ba

    add-long v50, v50, v52

    :cond_ba
    move-wide/from16 v72, v50

    move-wide/from16 v68, v0

    move-object v6, v3

    move-object/from16 v17, v4

    move-object v5, v9

    move-object v3, v13

    move-object v4, v15

    move-wide/from16 v53, v31

    move-wide/from16 v76, v38

    move-object/from16 v36, v47

    move-wide/from16 v81, v62

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    move-object/from16 v11, v90

    move-object/from16 v8, v91

    move-object/from16 v13, v105

    move-object/from16 v83, v13

    const/16 v18, 0x0

    const/16 v84, 0x0

    goto :goto_70

    :goto_74
    move-object/from16 v1, p1

    move-object/from16 v55, v0

    move-object v6, v3

    move-object/from16 v17, v4

    move-object v5, v9

    move-object v3, v13

    move-object v4, v15

    move-object/from16 v83, v41

    move-object/from16 v36, v43

    move-wide/from16 v76, v45

    move/from16 v84, v54

    move-object/from16 v9, v87

    move-object/from16 v48, v88

    move-object/from16 v10, v89

    move-object/from16 v11, v90

    move-object/from16 v8, v91

    move-object/from16 v13, v105

    const/16 v18, 0x0

    move-object/from16 v0, p0

    move-object v15, v12

    move-wide/from16 v53, v52

    goto/16 :goto_71

    :cond_bb
    move-object v3, v6

    move-object/from16 v86, v7

    move-object/from16 v91, v8

    move-object/from16 v87, v9

    move-object v7, v12

    move-object/from16 v0, v55

    .line 400
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v9, 0x0

    .line 401
    :goto_75
    invoke-virtual/range {v91 .. v91}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v9, v2, :cond_bf

    move-object/from16 v5, v91

    .line 402
    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LM3/d$d;

    .line 403
    iget-wide v10, v2, LM3/d$d;->b:J

    cmp-long v4, v10, v31

    if-nez v4, :cond_bc

    .line 404
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    int-to-long v10, v4

    add-long v10, v27, v10

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v4

    int-to-long v12, v4

    sub-long/2addr v10, v12

    .line 405
    :cond_bc
    iget v4, v2, LM3/d$d;->c:I

    const/4 v6, -0x1

    if-ne v4, v6, :cond_be

    cmp-long v8, v56, v66

    if-eqz v8, :cond_be

    .line 406
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_bd

    invoke-static {v3}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LM3/d$e;

    iget-object v4, v4, LM3/d$e;->y:LUf/E;

    move-object/from16 v55, v4

    goto :goto_76

    :cond_bd
    move-object/from16 v55, v0

    .line 407
    :goto_76
    invoke-interface/range {v55 .. v55}, Ljava/util/List;->size()I

    move-result v4

    const/16 v19, 0x1

    add-int/lit8 v4, v4, -0x1

    goto :goto_77

    :cond_be
    const/16 v19, 0x1

    .line 408
    :goto_77
    new-instance v8, LM3/d$d;

    iget-object v2, v2, LM3/d$d;->a:Landroid/net/Uri;

    invoke-direct {v8, v2, v10, v11, v4}, LM3/d$d;-><init>(Landroid/net/Uri;JI)V

    invoke-virtual {v1, v2, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v91, v5

    goto :goto_75

    :cond_bf
    const/16 v19, 0x1

    if-eqz v24, :cond_c0

    move-object/from16 v2, v24

    .line 409
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 410
    :cond_c0
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 411
    invoke-virtual/range {v86 .. v86}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_c1
    :goto_78
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_c2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LM3/d$b$a;

    .line 412
    invoke-virtual {v5}, LM3/d$b$a;->a()LM3/d$b;

    move-result-object v5

    if-eqz v5, :cond_c1

    .line 413
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_78

    .line 414
    :cond_c2
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 415
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_c3
    :goto_79
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lz3/n$a;

    .line 416
    iget-wide v7, v6, Lz3/n$a;->c:J

    cmp-long v7, v7, v66

    if-nez v7, :cond_c4

    const/4 v7, 0x0

    goto :goto_7a

    .line 417
    :cond_c4
    new-instance v7, Lz3/n;

    invoke-direct {v7, v6}, Lz3/n;-><init>(Lz3/n$a;)V

    :goto_7a
    if-eqz v7, :cond_c3

    .line 418
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_79

    :cond_c5
    cmp-long v5, v58, v62

    if-nez v5, :cond_c6

    if-eqz p1, :cond_c6

    move-object/from16 v5, p1

    .line 419
    iget-boolean v6, v5, LM3/d;->p:Z

    if-eqz v6, :cond_c6

    .line 420
    iget-wide v5, v5, LM3/d;->h:J

    move-wide/from16 v58, v5

    .line 421
    :cond_c6
    new-instance v16, LM3/d;

    .line 422
    invoke-virtual/range {p3 .. p3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v5

    cmp-long v6, v58, v62

    if-eqz v6, :cond_c7

    move/from16 v36, v19

    :goto_7b
    move-object/from16 v39, v0

    move-object/from16 v41, v1

    move-object/from16 v42, v2

    move-object/from16 v38, v3

    move-object/from16 v43, v4

    move-object/from16 v18, v5

    move-object/from16 v40, v22

    move/from16 v17, v23

    move/from16 v22, v33

    move-object/from16 v44, v37

    move-wide/from16 v32, v56

    move-wide/from16 v23, v58

    move-wide/from16 v20, v60

    move-object/from16 v19, v87

    move-object/from16 v37, v35

    move/from16 v35, v30

    move-wide/from16 v30, v64

    goto :goto_7c

    :cond_c7
    const/16 v36, 0x0

    goto :goto_7b

    :goto_7c
    invoke-direct/range {v16 .. v44}, LM3/d;-><init>(ILjava/lang/String;Ljava/util/List;JZJZIJIJJZZZLz3/p;Ljava/util/List;Ljava/util/List;LM3/d$g;Ljava/util/Map;Ljava/util/List;Ljava/util/List;LM3/d$e;)V

    return-object v16

    nop

    :sswitch_data_0
    .sparse-switch
        0x13683 -> :sswitch_2
        0x251681 -> :sswitch_1
        0x2590a0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7f5b7c02 -> :sswitch_e
        -0x6ddab8e6 -> :sswitch_d
        -0x8e0f436 -> :sswitch_c
        -0x22a979d -> :sswitch_b
        0x17ad642d -> :sswitch_a
        0x32acec39 -> :sswitch_9
        0x3f8488e0 -> :sswitch_8
        0x4bf74f81 -> :sswitch_7
        0x57c501cc -> :sswitch_6
        0x6837ce7f -> :sswitch_5
        0x6c2295e3 -> :sswitch_4
        0x7c029fc0 -> :sswitch_3
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        0x13683 -> :sswitch_11
        0x251681 -> :sswitch_10
        0x2590a0 -> :sswitch_f
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

.method public static f(LM3/h$b;Landroid/net/Uri;LM3/h$c;)LM3/f;
    .locals 61
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const-string v4, "parseMultivariantPlaylist() IN"

    .line 4
    .line 5
    invoke-static {v4}, LC3/x;->b(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    new-instance v5, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    new-instance v6, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v7, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    new-instance v8, Ljava/util/HashSet;

    .line 28
    .line 29
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 30
    .line 31
    .line 32
    new-instance v10, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v11, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v12, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v13, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 50
    .line 51
    .line 52
    new-instance v9, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    new-instance v14, Ljava/util/ArrayList;

    .line 58
    .line 59
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 60
    .line 61
    .line 62
    new-instance v15, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v1, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 73
    .line 74
    .line 75
    move-result-object v17

    .line 76
    invoke-virtual/range {v17 .. v17}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    const-string v2, "file"

    .line 81
    .line 82
    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    const/4 v2, 0x1

    .line 94
    :goto_0
    const/16 v16, 0x0

    .line 95
    .line 96
    const/16 v22, 0x0

    .line 97
    .line 98
    const/16 v23, 0x3

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_0
    const/4 v2, 0x0

    .line 102
    goto :goto_0

    .line 103
    :goto_1
    invoke-virtual/range {p0 .. p0}, LM3/h$b;->a()Z

    .line 104
    .line 105
    .line 106
    move-result v24

    .line 107
    const/16 v25, 0x0

    .line 108
    .line 109
    const-string v3, "cdn"

    .line 110
    .line 111
    move-object/from16 v26, v12

    .line 112
    .line 113
    const-string v27, "application/x-mpegURL"

    .line 114
    .line 115
    const-string v12, "/"

    .line 116
    .line 117
    move-object/from16 v30, v13

    .line 118
    .line 119
    sget-object v13, LM3/h;->V:Ljava/util/regex/Pattern;

    .line 120
    .line 121
    move-object/from16 v31, v11

    .line 122
    .line 123
    sget-object v11, LM3/h;->W:Ljava/util/regex/Pattern;

    .line 124
    .line 125
    move-object/from16 v32, v10

    .line 126
    .line 127
    sget-object v10, LM3/h;->R:Ljava/util/regex/Pattern;

    .line 128
    .line 129
    move-object/from16 v33, v5

    .line 130
    .line 131
    const-string v5, ","

    .line 132
    .line 133
    if-eqz v24, :cond_2f

    .line 134
    .line 135
    move-object/from16 v24, v7

    .line 136
    .line 137
    invoke-virtual/range {p0 .. p0}, LM3/h$b;->b()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v7

    .line 141
    move/from16 v44, v2

    .line 142
    .line 143
    const-string v2, "#EXT"

    .line 144
    .line 145
    invoke-virtual {v7, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    if-eqz v2, :cond_1

    .line 150
    .line 151
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    :cond_1
    const-string v2, "#EXT-X-I-FRAME-STREAM-INF"

    .line 155
    .line 156
    invoke-virtual {v7, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    move/from16 v34, v2

    .line 161
    .line 162
    const-string v2, "#EXT-X-DEFINE"

    .line 163
    .line 164
    invoke-virtual {v7, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    move/from16 v35, v2

    .line 169
    .line 170
    sget-object v2, LM3/h;->k0:Ljava/util/regex/Pattern;

    .line 171
    .line 172
    if-eqz v35, :cond_4

    .line 173
    .line 174
    move-object/from16 v45, v15

    .line 175
    .line 176
    const/4 v15, 0x0

    .line 177
    invoke-static {v7, v11, v15, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-eqz v3, :cond_2

    .line 182
    .line 183
    invoke-static {v3, v6}, LM3/h;->n(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 184
    .line 185
    .line 186
    invoke-static {v7, v2, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v6, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-object/from16 v15, p1

    .line 194
    .line 195
    goto/16 :goto_5

    .line 196
    .line 197
    :cond_2
    sget-object v2, LM3/h;->X:Ljava/util/regex/Pattern;

    .line 198
    .line 199
    invoke-static {v7, v2, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    invoke-static {v2, v6}, LM3/h;->n(Ljava/lang/String;Ljava/util/HashMap;)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v15, p1

    .line 207
    .line 208
    invoke-virtual {v15, v2}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object v3

    .line 212
    if-eqz v3, :cond_3

    .line 213
    .line 214
    invoke-virtual {v6, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    goto/16 :goto_5

    .line 218
    .line 219
    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    const-string v1, "QUERYPARAM \""

    .line 222
    .line 223
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    const-string v1, "\" not found in playlist URI"

    .line 230
    .line 231
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    invoke-static {v0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    throw v0

    .line 243
    :cond_4
    move-object/from16 v45, v15

    .line 244
    .line 245
    move-object/from16 v15, p1

    .line 246
    .line 247
    const-string v11, "#EXT-X-INDEPENDENT-SEGMENTS"

    .line 248
    .line 249
    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v11

    .line 253
    if-eqz v11, :cond_5

    .line 254
    .line 255
    move-object/from16 v57, v1

    .line 256
    .line 257
    move-object/from16 v60, v8

    .line 258
    .line 259
    move-object/from16 v59, v9

    .line 260
    .line 261
    move-object/from16 v58, v14

    .line 262
    .line 263
    move-object/from16 v7, v24

    .line 264
    .line 265
    move-object/from16 v9, v33

    .line 266
    .line 267
    move/from16 v3, v44

    .line 268
    .line 269
    const/16 v16, 0x1

    .line 270
    .line 271
    goto/16 :goto_19

    .line 272
    .line 273
    :cond_5
    const-string v11, "#EXT-X-MEDIA"

    .line 274
    .line 275
    invoke-virtual {v7, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 276
    .line 277
    .line 278
    move-result v11

    .line 279
    if-eqz v11, :cond_6

    .line 280
    .line 281
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    goto/16 :goto_5

    .line 285
    .line 286
    :cond_6
    const-string v11, "#EXT-X-START"

    .line 287
    .line 288
    invoke-virtual {v7, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 289
    .line 290
    .line 291
    move-result v11

    .line 292
    if-eqz v11, :cond_7

    .line 293
    .line 294
    sget-object v2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 295
    .line 296
    sget-object v3, LM3/h;->J:Ljava/util/regex/Pattern;

    .line 297
    .line 298
    invoke-static {v7, v3, v2, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v2

    .line 302
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 303
    .line 304
    .line 305
    move-result-wide v2

    .line 306
    const-wide v10, 0x412e848000000000L    # 1000000.0

    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    mul-double/2addr v2, v10

    .line 312
    double-to-long v2, v2

    .line 313
    move-object/from16 v57, v1

    .line 314
    .line 315
    move-wide/from16 v19, v2

    .line 316
    .line 317
    :goto_2
    move-object/from16 v60, v8

    .line 318
    .line 319
    move-object/from16 v59, v9

    .line 320
    .line 321
    move-object/from16 v58, v14

    .line 322
    .line 323
    move-object/from16 v7, v24

    .line 324
    .line 325
    move-object/from16 v9, v33

    .line 326
    .line 327
    move/from16 v3, v44

    .line 328
    .line 329
    goto/16 :goto_19

    .line 330
    .line 331
    :cond_7
    const-string v11, "#EXT-X-SESSION-KEY"

    .line 332
    .line 333
    invoke-virtual {v7, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 334
    .line 335
    .line 336
    move-result v11

    .line 337
    if-eqz v11, :cond_a

    .line 338
    .line 339
    sget-object v2, LM3/h;->P:Ljava/util/regex/Pattern;

    .line 340
    .line 341
    const-string v3, "identity"

    .line 342
    .line 343
    invoke-static {v7, v2, v3, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v2

    .line 347
    invoke-static {v7, v2, v6, v0}, LM3/h;->d(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;LM3/h$c;)Lz3/p$b;

    .line 348
    .line 349
    .line 350
    move-result-object v2

    .line 351
    if-eqz v2, :cond_c

    .line 352
    .line 353
    sget-object v3, LM3/h;->O:Ljava/util/regex/Pattern;

    .line 354
    .line 355
    invoke-static {v7, v3, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    const-string v5, "SAMPLE-AES-CENC"

    .line 360
    .line 361
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result v5

    .line 365
    if-nez v5, :cond_9

    .line 366
    .line 367
    const-string v5, "SAMPLE-AES-CTR"

    .line 368
    .line 369
    invoke-virtual {v5, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v3

    .line 373
    if-eqz v3, :cond_8

    .line 374
    .line 375
    goto :goto_3

    .line 376
    :cond_8
    const-string v3, "cbcs"

    .line 377
    .line 378
    goto :goto_4

    .line 379
    :cond_9
    :goto_3
    const-string v3, "cenc"

    .line 380
    .line 381
    :goto_4
    new-instance v5, Lz3/p;

    .line 382
    .line 383
    filled-new-array {v2}, [Lz3/p$b;

    .line 384
    .line 385
    .line 386
    move-result-object v2

    .line 387
    const/4 v7, 0x1

    .line 388
    invoke-direct {v5, v3, v7, v2}, Lz3/p;-><init>(Ljava/lang/String;Z[Lz3/p$b;)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    goto :goto_5

    .line 395
    :cond_a
    const-string v11, "#EXT-X-SESSION-DATA"

    .line 396
    .line 397
    invoke-virtual {v7, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 398
    .line 399
    .line 400
    move-result v11

    .line 401
    if-eqz v11, :cond_b

    .line 402
    .line 403
    sget-object v3, LM3/h;->m0:Ljava/util/regex/Pattern;

    .line 404
    .line 405
    const/4 v5, 0x0

    .line 406
    invoke-static {v7, v3, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v3

    .line 410
    invoke-static {v7, v10, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v10

    .line 414
    invoke-static {v7, v2, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v2

    .line 418
    invoke-static {v7, v13, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    new-instance v7, LM3/f$b;

    .line 423
    .line 424
    invoke-direct {v7, v3, v2, v5, v10}, LM3/f$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    goto :goto_5

    .line 431
    :cond_b
    const-string v2, "#EXT-X-STREAM-INF"

    .line 432
    .line 433
    invoke-virtual {v7, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 434
    .line 435
    .line 436
    move-result v2

    .line 437
    if-nez v2, :cond_d

    .line 438
    .line 439
    if-eqz v34, :cond_c

    .line 440
    .line 441
    goto :goto_6

    .line 442
    :cond_c
    :goto_5
    move-object/from16 v57, v1

    .line 443
    .line 444
    goto :goto_2

    .line 445
    :cond_d
    :goto_6
    const-string v2, "CLOSED-CAPTIONS=NONE"

    .line 446
    .line 447
    invoke-virtual {v7, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 448
    .line 449
    .line 450
    move-result v2

    .line 451
    or-int v22, v22, v2

    .line 452
    .line 453
    if-eqz v34, :cond_e

    .line 454
    .line 455
    const/16 v2, 0x4000

    .line 456
    .line 457
    goto :goto_7

    .line 458
    :cond_e
    move/from16 v2, v25

    .line 459
    .line 460
    :goto_7
    sget-object v11, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 461
    .line 462
    sget-object v13, LM3/h;->h:Ljava/util/regex/Pattern;

    .line 463
    .line 464
    invoke-static {v7, v13, v11, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v11

    .line 468
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 469
    .line 470
    .line 471
    move-result v11

    .line 472
    sget-object v13, LM3/h;->c:Ljava/util/regex/Pattern;

    .line 473
    .line 474
    move-object/from16 v57, v1

    .line 475
    .line 476
    const/4 v1, -0x1

    .line 477
    invoke-static {v7, v13, v1, v0}, LM3/h;->i(Ljava/lang/String;Ljava/util/regex/Pattern;ILM3/h$c;)I

    .line 478
    .line 479
    .line 480
    move-result v13

    .line 481
    sget-object v1, LM3/h;->j:Ljava/util/regex/Pattern;

    .line 482
    .line 483
    move-object/from16 v58, v14

    .line 484
    .line 485
    const/4 v14, 0x0

    .line 486
    invoke-static {v7, v1, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 487
    .line 488
    .line 489
    move-result-object v1

    .line 490
    sget-object v15, LM3/h;->k:Ljava/util/regex/Pattern;

    .line 491
    .line 492
    invoke-static {v7, v15, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v15

    .line 496
    move-object/from16 v59, v9

    .line 497
    .line 498
    sget-object v9, LM3/h;->l:Ljava/util/regex/Pattern;

    .line 499
    .line 500
    invoke-static {v7, v9, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 501
    .line 502
    .line 503
    move-result-object v9

    .line 504
    if-eqz v9, :cond_10

    .line 505
    .line 506
    sget v14, LC3/d0;->a:I

    .line 507
    .line 508
    const/4 v14, 0x2

    .line 509
    invoke-virtual {v9, v5, v14}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v9

    .line 513
    aget-object v9, v9, v25

    .line 514
    .line 515
    const/4 v14, -0x1

    .line 516
    invoke-virtual {v9, v12, v14}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v9

    .line 520
    aget-object v12, v9, v25

    .line 521
    .line 522
    array-length v14, v9

    .line 523
    move-object/from16 v35, v9

    .line 524
    .line 525
    const/4 v9, 0x1

    .line 526
    if-le v14, v9, :cond_f

    .line 527
    .line 528
    aget-object v14, v35, v9

    .line 529
    .line 530
    move/from16 v35, v2

    .line 531
    .line 532
    const/4 v9, 0x2

    .line 533
    goto :goto_9

    .line 534
    :cond_f
    move/from16 v35, v2

    .line 535
    .line 536
    const/4 v9, 0x2

    .line 537
    :goto_8
    const/4 v14, 0x0

    .line 538
    goto :goto_9

    .line 539
    :cond_10
    move/from16 v35, v2

    .line 540
    .line 541
    const/4 v9, 0x2

    .line 542
    const/4 v12, 0x0

    .line 543
    goto :goto_8

    .line 544
    :goto_9
    invoke-static {v15, v9}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 545
    .line 546
    .line 547
    move-result-object v2

    .line 548
    invoke-static {v2, v12}, Lz3/A;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 549
    .line 550
    .line 551
    move-result v9

    .line 552
    if-nez v9, :cond_12

    .line 553
    .line 554
    :cond_11
    :goto_a
    move/from16 v48, v11

    .line 555
    .line 556
    goto/16 :goto_14

    .line 557
    .line 558
    :cond_12
    const-string v9, "db4"

    .line 559
    .line 560
    move-object/from16 v36, v2

    .line 561
    .line 562
    const-string v2, "db1p"

    .line 563
    .line 564
    if-nez v12, :cond_13

    .line 565
    .line 566
    move/from16 v48, v11

    .line 567
    .line 568
    goto :goto_b

    .line 569
    :cond_13
    if-eqz v1, :cond_11

    .line 570
    .line 571
    if-nez v14, :cond_14

    .line 572
    .line 573
    goto :goto_a

    .line 574
    :cond_14
    move/from16 v48, v11

    .line 575
    .line 576
    const-string v11, "PQ"

    .line 577
    .line 578
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 579
    .line 580
    .line 581
    move-result v11

    .line 582
    if-eqz v11, :cond_15

    .line 583
    .line 584
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 585
    .line 586
    .line 587
    move-result v11

    .line 588
    if-eqz v11, :cond_26

    .line 589
    .line 590
    :cond_15
    const-string v11, "SDR"

    .line 591
    .line 592
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v11

    .line 596
    if-eqz v11, :cond_16

    .line 597
    .line 598
    const-string v11, "db2g"

    .line 599
    .line 600
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    move-result v11

    .line 604
    if-eqz v11, :cond_26

    .line 605
    .line 606
    :cond_16
    const-string v11, "HLG"

    .line 607
    .line 608
    invoke-virtual {v1, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 609
    .line 610
    .line 611
    move-result v11

    .line 612
    if-eqz v11, :cond_17

    .line 613
    .line 614
    invoke-virtual {v14, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 615
    .line 616
    .line 617
    move-result v11

    .line 618
    if-nez v11, :cond_17

    .line 619
    .line 620
    goto/16 :goto_14

    .line 621
    .line 622
    :cond_17
    :goto_b
    if-nez v15, :cond_18

    .line 623
    .line 624
    :goto_c
    const/16 v49, 0x0

    .line 625
    .line 626
    goto :goto_f

    .line 627
    :cond_18
    invoke-static {v15, v12}, Lz3/A;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 628
    .line 629
    .line 630
    move-result v11

    .line 631
    if-nez v11, :cond_19

    .line 632
    .line 633
    goto :goto_c

    .line 634
    :cond_19
    const-string v11, "dvhe"

    .line 635
    .line 636
    invoke-virtual {v15, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 637
    .line 638
    .line 639
    move-result v11

    .line 640
    const/16 v37, 0x6

    .line 641
    .line 642
    if-nez v11, :cond_1d

    .line 643
    .line 644
    const-string v11, "dvh1"

    .line 645
    .line 646
    invoke-virtual {v15, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 647
    .line 648
    .line 649
    move-result v11

    .line 650
    if-nez v11, :cond_1d

    .line 651
    .line 652
    const-string v11, "dav1"

    .line 653
    .line 654
    invoke-virtual {v15, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 655
    .line 656
    .line 657
    move-result v11

    .line 658
    if-eqz v11, :cond_1a

    .line 659
    .line 660
    goto :goto_d

    .line 661
    :cond_1a
    if-eqz v14, :cond_1c

    .line 662
    .line 663
    invoke-virtual {v14, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    if-eqz v2, :cond_1b

    .line 668
    .line 669
    move/from16 v2, v37

    .line 670
    .line 671
    move/from16 v52, v2

    .line 672
    .line 673
    const/4 v14, -0x1

    .line 674
    const/16 v51, 0x2

    .line 675
    .line 676
    goto :goto_e

    .line 677
    :cond_1b
    invoke-virtual {v14, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 678
    .line 679
    .line 680
    move-result v2

    .line 681
    if-eqz v2, :cond_1c

    .line 682
    .line 683
    move/from16 v2, v37

    .line 684
    .line 685
    const/4 v14, -0x1

    .line 686
    const/16 v51, 0x2

    .line 687
    .line 688
    const/16 v52, 0x7

    .line 689
    .line 690
    goto :goto_e

    .line 691
    :cond_1c
    const/4 v2, -0x1

    .line 692
    const/4 v14, -0x1

    .line 693
    const/16 v51, -0x1

    .line 694
    .line 695
    const/16 v52, -0x1

    .line 696
    .line 697
    goto :goto_e

    .line 698
    :cond_1d
    :goto_d
    move/from16 v2, v37

    .line 699
    .line 700
    move/from16 v52, v2

    .line 701
    .line 702
    const/4 v14, -0x1

    .line 703
    const/16 v51, 0x1

    .line 704
    .line 705
    :goto_e
    if-ne v2, v14, :cond_1e

    .line 706
    .line 707
    goto :goto_c

    .line 708
    :cond_1e
    new-instance v49, Lz3/l;

    .line 709
    .line 710
    const/16 v55, 0x0

    .line 711
    .line 712
    const/16 v53, -0x1

    .line 713
    .line 714
    move/from16 v54, v53

    .line 715
    .line 716
    move/from16 v50, v2

    .line 717
    .line 718
    invoke-direct/range {v49 .. v55}, Lz3/l;-><init>(IIIII[B)V

    .line 719
    .line 720
    .line 721
    :goto_f
    if-eqz v12, :cond_1f

    .line 722
    .line 723
    goto :goto_10

    .line 724
    :cond_1f
    move-object/from16 v12, v36

    .line 725
    .line 726
    :goto_10
    invoke-static {v15}, LC3/d0;->Z(Ljava/lang/String;)[Ljava/lang/String;

    .line 727
    .line 728
    .line 729
    move-result-object v2

    .line 730
    array-length v9, v2

    .line 731
    if-nez v9, :cond_21

    .line 732
    .line 733
    :cond_20
    const/4 v2, 0x0

    .line 734
    goto :goto_12

    .line 735
    :cond_21
    new-instance v9, Ljava/lang/StringBuilder;

    .line 736
    .line 737
    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    .line 738
    .line 739
    .line 740
    array-length v11, v2

    .line 741
    move/from16 v14, v25

    .line 742
    .line 743
    :goto_11
    if-ge v14, v11, :cond_24

    .line 744
    .line 745
    aget-object v15, v2, v14

    .line 746
    .line 747
    invoke-static {v15}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 748
    .line 749
    .line 750
    move-result-object v29

    .line 751
    move-object/from16 v36, v2

    .line 752
    .line 753
    invoke-static/range {v29 .. v29}, Lz3/A;->h(Ljava/lang/String;)I

    .line 754
    .line 755
    .line 756
    move-result v2

    .line 757
    move/from16 v29, v11

    .line 758
    .line 759
    const/4 v11, 0x2

    .line 760
    if-eq v11, v2, :cond_23

    .line 761
    .line 762
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 763
    .line 764
    .line 765
    move-result v2

    .line 766
    if-lez v2, :cond_22

    .line 767
    .line 768
    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 769
    .line 770
    .line 771
    :cond_22
    invoke-virtual {v9, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 772
    .line 773
    .line 774
    :cond_23
    const/16 v21, 0x1

    .line 775
    .line 776
    add-int/lit8 v14, v14, 0x1

    .line 777
    .line 778
    move/from16 v11, v29

    .line 779
    .line 780
    move-object/from16 v2, v36

    .line 781
    .line 782
    goto :goto_11

    .line 783
    :cond_24
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->length()I

    .line 784
    .line 785
    .line 786
    move-result v2

    .line 787
    if-lez v2, :cond_20

    .line 788
    .line 789
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 790
    .line 791
    .line 792
    move-result-object v2

    .line 793
    :goto_12
    if-eqz v2, :cond_25

    .line 794
    .line 795
    invoke-static {v12, v5, v2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v2

    .line 799
    move-object v15, v2

    .line 800
    goto :goto_13

    .line 801
    :cond_25
    move-object v15, v12

    .line 802
    :goto_13
    move-object/from16 v2, v49

    .line 803
    .line 804
    goto :goto_15

    .line 805
    :cond_26
    :goto_14
    const/4 v2, 0x0

    .line 806
    :goto_15
    sget-object v5, LM3/h;->m:Ljava/util/regex/Pattern;

    .line 807
    .line 808
    const/4 v14, 0x0

    .line 809
    invoke-static {v7, v5, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v5

    .line 813
    if-eqz v5, :cond_27

    .line 814
    .line 815
    const-string v9, "x"

    .line 816
    .line 817
    const/4 v14, -0x1

    .line 818
    invoke-virtual {v5, v9, v14}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 819
    .line 820
    .line 821
    move-result-object v5

    .line 822
    aget-object v9, v5, v25

    .line 823
    .line 824
    invoke-static {v9}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 825
    .line 826
    .line 827
    move-result v9

    .line 828
    const/16 v21, 0x1

    .line 829
    .line 830
    aget-object v5, v5, v21

    .line 831
    .line 832
    invoke-static {v5}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 833
    .line 834
    .line 835
    move-result v5

    .line 836
    if-lez v9, :cond_27

    .line 837
    .line 838
    if-gtz v5, :cond_28

    .line 839
    .line 840
    :cond_27
    const/4 v5, -0x1

    .line 841
    const/4 v9, -0x1

    .line 842
    :cond_28
    sget-object v11, LM3/h;->n:Ljava/util/regex/Pattern;

    .line 843
    .line 844
    const/4 v14, 0x0

    .line 845
    invoke-static {v7, v11, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 846
    .line 847
    .line 848
    move-result-object v11

    .line 849
    if-eqz v11, :cond_29

    .line 850
    .line 851
    invoke-static {v11}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 852
    .line 853
    .line 854
    move-result v11

    .line 855
    goto :goto_16

    .line 856
    :cond_29
    const/high16 v11, -0x40800000    # -1.0f

    .line 857
    .line 858
    :goto_16
    sget-object v12, LM3/h;->o:Ljava/util/regex/Pattern;

    .line 859
    .line 860
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v42

    .line 864
    sget-object v12, LM3/h;->d:Ljava/util/regex/Pattern;

    .line 865
    .line 866
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 867
    .line 868
    .line 869
    move-result-object v49

    .line 870
    sget-object v12, LM3/h;->e:Ljava/util/regex/Pattern;

    .line 871
    .line 872
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v12

    .line 876
    if-eqz v12, :cond_2a

    .line 877
    .line 878
    invoke-virtual {v8, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 879
    .line 880
    .line 881
    :cond_2a
    move-object/from16 v39, v12

    .line 882
    .line 883
    sget-object v12, LM3/h;->f:Ljava/util/regex/Pattern;

    .line 884
    .line 885
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 886
    .line 887
    .line 888
    move-result-object v51

    .line 889
    sget-object v12, LM3/h;->g:Ljava/util/regex/Pattern;

    .line 890
    .line 891
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v52

    .line 895
    sget-object v12, LM3/h;->j0:Ljava/util/regex/Pattern;

    .line 896
    .line 897
    const-string v14, ""

    .line 898
    .line 899
    invoke-static {v7, v12, v14, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 900
    .line 901
    .line 902
    move-result-object v12

    .line 903
    sget-object v14, LM3/h;->h0:Ljava/util/regex/Pattern;

    .line 904
    .line 905
    move-object/from16 v60, v8

    .line 906
    .line 907
    const/4 v8, 0x0

    .line 908
    invoke-static {v7, v14, v8, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v14

    .line 912
    sget-object v8, LM3/h;->i0:Ljava/util/regex/Pattern;

    .line 913
    .line 914
    move-object/from16 v55, v14

    .line 915
    .line 916
    move/from16 v14, v25

    .line 917
    .line 918
    invoke-static {v7, v8, v14, v0}, LM3/h;->i(Ljava/lang/String;Ljava/util/regex/Pattern;ILM3/h$c;)I

    .line 919
    .line 920
    .line 921
    move-result v8

    .line 922
    sget-object v14, LM3/h;->p:Ljava/util/regex/Pattern;

    .line 923
    .line 924
    move/from16 v56, v8

    .line 925
    .line 926
    const/4 v8, 0x0

    .line 927
    invoke-static {v7, v14, v8, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 928
    .line 929
    .line 930
    move-result-object v43

    .line 931
    if-eqz v34, :cond_2b

    .line 932
    .line 933
    invoke-static {v7, v10, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 934
    .line 935
    .line 936
    move-result-object v8

    .line 937
    invoke-static {v4, v8}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 938
    .line 939
    .line 940
    move-result-object v8

    .line 941
    goto :goto_17

    .line 942
    :cond_2b
    invoke-virtual/range {p0 .. p0}, LM3/h$b;->a()Z

    .line 943
    .line 944
    .line 945
    move-result v8

    .line 946
    if-eqz v8, :cond_2e

    .line 947
    .line 948
    invoke-virtual/range {p0 .. p0}, LM3/h$b;->b()Ljava/lang/String;

    .line 949
    .line 950
    .line 951
    move-result-object v8

    .line 952
    invoke-static {v8, v6, v0}, LM3/h;->m(Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v8

    .line 956
    invoke-static {v4, v8}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 957
    .line 958
    .line 959
    move-result-object v8

    .line 960
    :goto_17
    if-eqz v8, :cond_2c

    .line 961
    .line 962
    invoke-virtual {v8, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 963
    .line 964
    .line 965
    move-result-object v3

    .line 966
    goto :goto_18

    .line 967
    :cond_2c
    const/4 v3, 0x0

    .line 968
    :goto_18
    new-instance v10, Lz3/r$a;

    .line 969
    .line 970
    invoke-direct {v10}, Lz3/r$a;-><init>()V

    .line 971
    .line 972
    .line 973
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->size()I

    .line 974
    .line 975
    .line 976
    move-result v14

    .line 977
    invoke-static {v14}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 978
    .line 979
    .line 980
    move-result-object v14

    .line 981
    iput-object v14, v10, Lz3/r$a;->a:Ljava/lang/String;

    .line 982
    .line 983
    invoke-static/range {v27 .. v27}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 984
    .line 985
    .line 986
    move-result-object v14

    .line 987
    iput-object v14, v10, Lz3/r$a;->m:Ljava/lang/String;

    .line 988
    .line 989
    iput-object v15, v10, Lz3/r$a;->j:Ljava/lang/String;

    .line 990
    .line 991
    iput v13, v10, Lz3/r$a;->h:I

    .line 992
    .line 993
    move/from16 v14, v48

    .line 994
    .line 995
    iput v14, v10, Lz3/r$a;->i:I

    .line 996
    .line 997
    iput v9, v10, Lz3/r$a;->u:I

    .line 998
    .line 999
    iput v5, v10, Lz3/r$a;->v:I

    .line 1000
    .line 1001
    iput v11, v10, Lz3/r$a;->y:F

    .line 1002
    .line 1003
    move/from16 v5, v35

    .line 1004
    .line 1005
    iput v5, v10, Lz3/r$a;->f:I

    .line 1006
    .line 1007
    iput-object v2, v10, Lz3/r$a;->D:Lz3/l;

    .line 1008
    .line 1009
    iput-object v1, v10, Lz3/r$a;->P:Ljava/lang/String;

    .line 1010
    .line 1011
    iput-object v12, v10, Lz3/r$a;->Q:Ljava/lang/String;

    .line 1012
    .line 1013
    move-object/from16 v2, v55

    .line 1014
    .line 1015
    iput-object v2, v10, Lz3/r$a;->R:Ljava/lang/String;

    .line 1016
    .line 1017
    move/from16 v5, v56

    .line 1018
    .line 1019
    iput v5, v10, Lz3/r$a;->S:I

    .line 1020
    .line 1021
    iput-object v3, v10, Lz3/r$a;->T:Ljava/lang/String;

    .line 1022
    .line 1023
    move/from16 v3, v44

    .line 1024
    .line 1025
    iput-boolean v3, v10, Lz3/r$a;->U:Z

    .line 1026
    .line 1027
    new-instance v9, Lz3/r;

    .line 1028
    .line 1029
    invoke-direct {v9, v10}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1030
    .line 1031
    .line 1032
    new-instance v34, LM3/f$c;

    .line 1033
    .line 1034
    move-object/from16 v37, v7

    .line 1035
    .line 1036
    move-object/from16 v35, v8

    .line 1037
    .line 1038
    move-object/from16 v36, v9

    .line 1039
    .line 1040
    move-object/from16 v38, v49

    .line 1041
    .line 1042
    move-object/from16 v40, v51

    .line 1043
    .line 1044
    move-object/from16 v41, v52

    .line 1045
    .line 1046
    invoke-direct/range {v34 .. v43}, LM3/f$c;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1047
    .line 1048
    .line 1049
    move-object/from16 v7, v24

    .line 1050
    .line 1051
    move-object/from16 v9, v34

    .line 1052
    .line 1053
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1054
    .line 1055
    .line 1056
    move-object/from16 v9, v33

    .line 1057
    .line 1058
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1059
    .line 1060
    .line 1061
    move-result-object v10

    .line 1062
    check-cast v10, Ljava/util/ArrayList;

    .line 1063
    .line 1064
    if-nez v10, :cond_2d

    .line 1065
    .line 1066
    new-instance v10, Ljava/util/ArrayList;

    .line 1067
    .line 1068
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 1069
    .line 1070
    .line 1071
    invoke-virtual {v9, v8, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1072
    .line 1073
    .line 1074
    :cond_2d
    new-instance v46, LL3/n$a;

    .line 1075
    .line 1076
    move-object/from16 v53, v1

    .line 1077
    .line 1078
    move-object/from16 v55, v2

    .line 1079
    .line 1080
    move/from16 v56, v5

    .line 1081
    .line 1082
    move-object/from16 v54, v12

    .line 1083
    .line 1084
    move/from16 v47, v13

    .line 1085
    .line 1086
    move/from16 v48, v14

    .line 1087
    .line 1088
    move-object/from16 v50, v39

    .line 1089
    .line 1090
    invoke-direct/range {v46 .. v56}, LL3/n$a;-><init>(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 1091
    .line 1092
    .line 1093
    move-object/from16 v1, v46

    .line 1094
    .line 1095
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1096
    .line 1097
    .line 1098
    :goto_19
    move v2, v3

    .line 1099
    move-object v5, v9

    .line 1100
    move-object/from16 v12, v26

    .line 1101
    .line 1102
    move-object/from16 v13, v30

    .line 1103
    .line 1104
    move-object/from16 v11, v31

    .line 1105
    .line 1106
    move-object/from16 v10, v32

    .line 1107
    .line 1108
    move-object/from16 v15, v45

    .line 1109
    .line 1110
    move-object/from16 v1, v57

    .line 1111
    .line 1112
    move-object/from16 v14, v58

    .line 1113
    .line 1114
    move-object/from16 v9, v59

    .line 1115
    .line 1116
    move-object/from16 v8, v60

    .line 1117
    .line 1118
    goto/16 :goto_1

    .line 1119
    .line 1120
    :cond_2e
    const-string v0, "#EXT-X-STREAM-INF must be followed by another line"

    .line 1121
    .line 1122
    invoke-static {v0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v0

    .line 1126
    throw v0

    .line 1127
    :cond_2f
    move-object/from16 v57, v1

    .line 1128
    .line 1129
    move-object/from16 v60, v8

    .line 1130
    .line 1131
    move-object/from16 v59, v9

    .line 1132
    .line 1133
    move-object/from16 v58, v14

    .line 1134
    .line 1135
    move-object/from16 v45, v15

    .line 1136
    .line 1137
    move-object/from16 v9, v33

    .line 1138
    .line 1139
    new-instance v1, Ljava/util/ArrayList;

    .line 1140
    .line 1141
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 1142
    .line 1143
    .line 1144
    new-instance v2, Ljava/util/HashSet;

    .line 1145
    .line 1146
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 1147
    .line 1148
    .line 1149
    const/4 v8, 0x0

    .line 1150
    :goto_1a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1151
    .line 1152
    .line 1153
    move-result v14

    .line 1154
    if-ge v8, v14, :cond_32

    .line 1155
    .line 1156
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v14

    .line 1160
    check-cast v14, LM3/f$c;

    .line 1161
    .line 1162
    iget-object v15, v14, LM3/f$c;->a:Landroid/net/Uri;

    .line 1163
    .line 1164
    invoke-virtual {v2, v15}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v15

    .line 1168
    if-eqz v15, :cond_31

    .line 1169
    .line 1170
    iget-object v15, v14, LM3/f$c;->b:Lz3/r;

    .line 1171
    .line 1172
    move-object/from16 p0, v2

    .line 1173
    .line 1174
    iget-object v2, v15, Lz3/r;->l:Lz3/z;

    .line 1175
    .line 1176
    if-nez v2, :cond_30

    .line 1177
    .line 1178
    const/4 v2, 0x1

    .line 1179
    goto :goto_1b

    .line 1180
    :cond_30
    const/4 v2, 0x0

    .line 1181
    :goto_1b
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 1182
    .line 1183
    .line 1184
    new-instance v2, LL3/n;

    .line 1185
    .line 1186
    move/from16 v24, v8

    .line 1187
    .line 1188
    iget-object v8, v14, LM3/f$c;->a:Landroid/net/Uri;

    .line 1189
    .line 1190
    invoke-virtual {v9, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v8

    .line 1194
    check-cast v8, Ljava/util/ArrayList;

    .line 1195
    .line 1196
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1197
    .line 1198
    .line 1199
    move-object/from16 v33, v9

    .line 1200
    .line 1201
    const/4 v9, 0x0

    .line 1202
    invoke-direct {v2, v9, v9, v8}, LL3/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 1203
    .line 1204
    .line 1205
    new-instance v8, Lz3/z;

    .line 1206
    .line 1207
    move-object/from16 v34, v2

    .line 1208
    .line 1209
    const/4 v9, 0x1

    .line 1210
    new-array v2, v9, [Lz3/z$a;

    .line 1211
    .line 1212
    const/16 v25, 0x0

    .line 1213
    .line 1214
    aput-object v34, v2, v25

    .line 1215
    .line 1216
    invoke-direct {v8, v2}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 1217
    .line 1218
    .line 1219
    invoke-virtual {v15}, Lz3/r;->a()Lz3/r$a;

    .line 1220
    .line 1221
    .line 1222
    move-result-object v2

    .line 1223
    iput-object v8, v2, Lz3/r$a;->k:Lz3/z;

    .line 1224
    .line 1225
    new-instance v8, Lz3/r;

    .line 1226
    .line 1227
    invoke-direct {v8, v2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1228
    .line 1229
    .line 1230
    new-instance v34, LM3/f$c;

    .line 1231
    .line 1232
    iget-object v2, v14, LM3/f$c;->h:Ljava/lang/String;

    .line 1233
    .line 1234
    iget-object v9, v14, LM3/f$c;->i:Ljava/lang/String;

    .line 1235
    .line 1236
    iget-object v15, v14, LM3/f$c;->a:Landroid/net/Uri;

    .line 1237
    .line 1238
    move-object/from16 v42, v2

    .line 1239
    .line 1240
    iget-object v2, v14, LM3/f$c;->c:Ljava/lang/String;

    .line 1241
    .line 1242
    move-object/from16 v37, v2

    .line 1243
    .line 1244
    iget-object v2, v14, LM3/f$c;->d:Ljava/lang/String;

    .line 1245
    .line 1246
    move-object/from16 v38, v2

    .line 1247
    .line 1248
    iget-object v2, v14, LM3/f$c;->e:Ljava/lang/String;

    .line 1249
    .line 1250
    move-object/from16 v39, v2

    .line 1251
    .line 1252
    iget-object v2, v14, LM3/f$c;->f:Ljava/lang/String;

    .line 1253
    .line 1254
    iget-object v14, v14, LM3/f$c;->g:Ljava/lang/String;

    .line 1255
    .line 1256
    move-object/from16 v40, v2

    .line 1257
    .line 1258
    move-object/from16 v36, v8

    .line 1259
    .line 1260
    move-object/from16 v43, v9

    .line 1261
    .line 1262
    move-object/from16 v41, v14

    .line 1263
    .line 1264
    move-object/from16 v35, v15

    .line 1265
    .line 1266
    invoke-direct/range {v34 .. v43}, LM3/f$c;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 1267
    .line 1268
    .line 1269
    move-object/from16 v2, v34

    .line 1270
    .line 1271
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1272
    .line 1273
    .line 1274
    :goto_1c
    const/16 v21, 0x1

    .line 1275
    .line 1276
    goto :goto_1d

    .line 1277
    :cond_31
    move-object/from16 p0, v2

    .line 1278
    .line 1279
    move/from16 v24, v8

    .line 1280
    .line 1281
    move-object/from16 v33, v9

    .line 1282
    .line 1283
    goto :goto_1c

    .line 1284
    :goto_1d
    add-int/lit8 v8, v24, 0x1

    .line 1285
    .line 1286
    move-object/from16 v2, p0

    .line 1287
    .line 1288
    move-object/from16 v9, v33

    .line 1289
    .line 1290
    goto/16 :goto_1a

    .line 1291
    .line 1292
    :cond_32
    const/4 v2, 0x0

    .line 1293
    const/4 v14, 0x0

    .line 1294
    const/4 v15, 0x0

    .line 1295
    :goto_1e
    invoke-virtual/range {v59 .. v59}, Ljava/util/ArrayList;->size()I

    .line 1296
    .line 1297
    .line 1298
    move-result v8

    .line 1299
    if-ge v14, v8, :cond_56

    .line 1300
    .line 1301
    move-object/from16 v8, v59

    .line 1302
    .line 1303
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1304
    .line 1305
    .line 1306
    move-result-object v9

    .line 1307
    check-cast v9, Ljava/lang/String;

    .line 1308
    .line 1309
    move-object/from16 p0, v1

    .line 1310
    .line 1311
    sget-object v1, LM3/h;->Y:Ljava/util/regex/Pattern;

    .line 1312
    .line 1313
    invoke-static {v9, v1, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v1

    .line 1317
    move-object/from16 v24, v2

    .line 1318
    .line 1319
    invoke-static {v9, v11, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v2

    .line 1323
    move-object/from16 v33, v11

    .line 1324
    .line 1325
    sget-object v11, LM3/h;->q:Ljava/util/regex/Pattern;

    .line 1326
    .line 1327
    move-object/from16 v34, v15

    .line 1328
    .line 1329
    const/4 v15, 0x0

    .line 1330
    invoke-static {v9, v11, v15, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1331
    .line 1332
    .line 1333
    move-result-object v11

    .line 1334
    new-instance v15, Lz3/r$a;

    .line 1335
    .line 1336
    invoke-direct {v15}, Lz3/r$a;-><init>()V

    .line 1337
    .line 1338
    .line 1339
    move-object/from16 v35, v12

    .line 1340
    .line 1341
    const-string v12, ":"

    .line 1342
    .line 1343
    invoke-static {v1, v12, v2}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v12

    .line 1347
    iput-object v12, v15, Lz3/r$a;->a:Ljava/lang/String;

    .line 1348
    .line 1349
    iput-object v2, v15, Lz3/r$a;->b:Ljava/lang/String;

    .line 1350
    .line 1351
    invoke-static/range {v27 .. v27}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v12

    .line 1355
    iput-object v12, v15, Lz3/r$a;->m:Ljava/lang/String;

    .line 1356
    .line 1357
    sget-object v12, LM3/h;->c0:Ljava/util/regex/Pattern;

    .line 1358
    .line 1359
    invoke-static {v0, v9, v12}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 1360
    .line 1361
    .line 1362
    move-result v12

    .line 1363
    move/from16 v36, v12

    .line 1364
    .line 1365
    sget-object v12, LM3/h;->d0:Ljava/util/regex/Pattern;

    .line 1366
    .line 1367
    invoke-static {v0, v9, v12}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 1368
    .line 1369
    .line 1370
    move-result v12

    .line 1371
    if-eqz v12, :cond_33

    .line 1372
    .line 1373
    const/16 v18, 0x2

    .line 1374
    .line 1375
    or-int/lit8 v12, v36, 0x2

    .line 1376
    .line 1377
    move/from16 v36, v12

    .line 1378
    .line 1379
    :cond_33
    sget-object v12, LM3/h;->b0:Ljava/util/regex/Pattern;

    .line 1380
    .line 1381
    invoke-static {v0, v9, v12}, LM3/h;->g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z

    .line 1382
    .line 1383
    .line 1384
    move-result v12

    .line 1385
    if-eqz v12, :cond_34

    .line 1386
    .line 1387
    or-int/lit8 v12, v36, 0x4

    .line 1388
    .line 1389
    goto :goto_1f

    .line 1390
    :cond_34
    move/from16 v12, v36

    .line 1391
    .line 1392
    :goto_1f
    iput v12, v15, Lz3/r$a;->e:I

    .line 1393
    .line 1394
    sget-object v12, LM3/h;->Z:Ljava/util/regex/Pattern;

    .line 1395
    .line 1396
    move-object/from16 v36, v11

    .line 1397
    .line 1398
    const/4 v11, 0x0

    .line 1399
    invoke-static {v9, v12, v11, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v12

    .line 1403
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1404
    .line 1405
    .line 1406
    move-result v11

    .line 1407
    if-eqz v11, :cond_35

    .line 1408
    .line 1409
    move-object/from16 v37, v5

    .line 1410
    .line 1411
    const/4 v5, 0x0

    .line 1412
    goto :goto_23

    .line 1413
    :cond_35
    sget v11, LC3/d0;->a:I

    .line 1414
    .line 1415
    const/4 v11, -0x1

    .line 1416
    invoke-virtual {v12, v5, v11}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v12

    .line 1420
    const-string v11, "public.accessibility.describes-video"

    .line 1421
    .line 1422
    invoke-static {v12, v11}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1423
    .line 1424
    .line 1425
    move-result v11

    .line 1426
    if-eqz v11, :cond_36

    .line 1427
    .line 1428
    const/16 v11, 0x200

    .line 1429
    .line 1430
    :goto_20
    move-object/from16 v37, v5

    .line 1431
    .line 1432
    goto :goto_21

    .line 1433
    :cond_36
    const/4 v11, 0x0

    .line 1434
    goto :goto_20

    .line 1435
    :goto_21
    const-string v5, "public.accessibility.transcribes-spoken-dialog"

    .line 1436
    .line 1437
    invoke-static {v12, v5}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1438
    .line 1439
    .line 1440
    move-result v5

    .line 1441
    if-eqz v5, :cond_37

    .line 1442
    .line 1443
    or-int/lit16 v11, v11, 0x1000

    .line 1444
    .line 1445
    :cond_37
    const-string v5, "public.accessibility.describes-music-and-sound"

    .line 1446
    .line 1447
    invoke-static {v12, v5}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1448
    .line 1449
    .line 1450
    move-result v5

    .line 1451
    if-eqz v5, :cond_38

    .line 1452
    .line 1453
    or-int/lit16 v11, v11, 0x400

    .line 1454
    .line 1455
    :cond_38
    const-string v5, "public.easy-to-read"

    .line 1456
    .line 1457
    invoke-static {v12, v5}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1458
    .line 1459
    .line 1460
    move-result v5

    .line 1461
    if-eqz v5, :cond_39

    .line 1462
    .line 1463
    or-int/lit16 v11, v11, 0x2000

    .line 1464
    .line 1465
    :cond_39
    const-string v5, "public.original-content"

    .line 1466
    .line 1467
    invoke-static {v12, v5}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1468
    .line 1469
    .line 1470
    move-result v5

    .line 1471
    if-eqz v5, :cond_3a

    .line 1472
    .line 1473
    const/high16 v5, 0x10000

    .line 1474
    .line 1475
    or-int/2addr v11, v5

    .line 1476
    :cond_3a
    const-string v5, "com.apple.amp.appletv.home-team-radio"

    .line 1477
    .line 1478
    invoke-static {v12, v5}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1479
    .line 1480
    .line 1481
    move-result v5

    .line 1482
    if-eqz v5, :cond_3b

    .line 1483
    .line 1484
    const/high16 v5, 0x20000

    .line 1485
    .line 1486
    or-int/2addr v5, v11

    .line 1487
    goto :goto_22

    .line 1488
    :cond_3b
    move v5, v11

    .line 1489
    :goto_22
    const-string v11, "com.apple.amp.appletv.away-team-radio"

    .line 1490
    .line 1491
    invoke-static {v12, v11}, LC3/d0;->m([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1492
    .line 1493
    .line 1494
    move-result v11

    .line 1495
    if-eqz v11, :cond_3c

    .line 1496
    .line 1497
    const/high16 v11, 0x40000

    .line 1498
    .line 1499
    or-int/2addr v5, v11

    .line 1500
    :cond_3c
    :goto_23
    iput v5, v15, Lz3/r$a;->f:I

    .line 1501
    .line 1502
    const/4 v5, 0x0

    .line 1503
    invoke-static {v9, v13, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1504
    .line 1505
    .line 1506
    move-result-object v11

    .line 1507
    iput-object v11, v15, Lz3/r$a;->d:Ljava/lang/String;

    .line 1508
    .line 1509
    invoke-static {v9, v10, v5, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1510
    .line 1511
    .line 1512
    move-result-object v11

    .line 1513
    if-nez v11, :cond_3d

    .line 1514
    .line 1515
    const/4 v5, 0x0

    .line 1516
    goto :goto_24

    .line 1517
    :cond_3d
    invoke-static {v4, v11}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 1518
    .line 1519
    .line 1520
    move-result-object v5

    .line 1521
    :goto_24
    if-eqz v5, :cond_3e

    .line 1522
    .line 1523
    invoke-virtual {v5, v3}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 1524
    .line 1525
    .line 1526
    move-result-object v11

    .line 1527
    goto :goto_25

    .line 1528
    :cond_3e
    const/4 v11, 0x0

    .line 1529
    :goto_25
    iput-object v11, v15, Lz3/r$a;->T:Ljava/lang/String;

    .line 1530
    .line 1531
    new-instance v11, Lz3/z;

    .line 1532
    .line 1533
    new-instance v12, LL3/n;

    .line 1534
    .line 1535
    move-object/from16 v38, v3

    .line 1536
    .line 1537
    sget-object v3, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 1538
    .line 1539
    invoke-direct {v12, v1, v2, v3}, LL3/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 1540
    .line 1541
    .line 1542
    move-object/from16 v39, v4

    .line 1543
    .line 1544
    const/4 v3, 0x1

    .line 1545
    new-array v4, v3, [Lz3/z$a;

    .line 1546
    .line 1547
    const/16 v25, 0x0

    .line 1548
    .line 1549
    aput-object v12, v4, v25

    .line 1550
    .line 1551
    invoke-direct {v11, v4}, Lz3/z;-><init>([Lz3/z$a;)V

    .line 1552
    .line 1553
    .line 1554
    sget-object v3, LM3/h;->T:Ljava/util/regex/Pattern;

    .line 1555
    .line 1556
    invoke-static {v9, v3, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v3

    .line 1560
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 1561
    .line 1562
    .line 1563
    move-result v4

    .line 1564
    sparse-switch v4, :sswitch_data_0

    .line 1565
    .line 1566
    .line 1567
    :goto_26
    const/4 v3, -0x1

    .line 1568
    goto :goto_27

    .line 1569
    :sswitch_0
    const-string v4, "VIDEO"

    .line 1570
    .line 1571
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1572
    .line 1573
    .line 1574
    move-result v3

    .line 1575
    if-nez v3, :cond_3f

    .line 1576
    .line 1577
    goto :goto_26

    .line 1578
    :cond_3f
    move/from16 v3, v23

    .line 1579
    .line 1580
    goto :goto_27

    .line 1581
    :sswitch_1
    const-string v4, "AUDIO"

    .line 1582
    .line 1583
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1584
    .line 1585
    .line 1586
    move-result v3

    .line 1587
    if-nez v3, :cond_40

    .line 1588
    .line 1589
    goto :goto_26

    .line 1590
    :cond_40
    const/4 v3, 0x2

    .line 1591
    goto :goto_27

    .line 1592
    :sswitch_2
    const-string v4, "CLOSED-CAPTIONS"

    .line 1593
    .line 1594
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1595
    .line 1596
    .line 1597
    move-result v3

    .line 1598
    if-nez v3, :cond_41

    .line 1599
    .line 1600
    goto :goto_26

    .line 1601
    :cond_41
    const/4 v3, 0x1

    .line 1602
    goto :goto_27

    .line 1603
    :sswitch_3
    const-string v4, "SUBTITLES"

    .line 1604
    .line 1605
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1606
    .line 1607
    .line 1608
    move-result v3

    .line 1609
    if-nez v3, :cond_42

    .line 1610
    .line 1611
    goto :goto_26

    .line 1612
    :cond_42
    const/4 v3, 0x0

    .line 1613
    :goto_27
    packed-switch v3, :pswitch_data_0

    .line 1614
    .line 1615
    .line 1616
    :goto_28
    move-object/from16 v36, v10

    .line 1617
    .line 1618
    move/from16 v1, v23

    .line 1619
    .line 1620
    move-object/from16 v2, v26

    .line 1621
    .line 1622
    move-object/from16 v9, v30

    .line 1623
    .line 1624
    move-object/from16 v12, v31

    .line 1625
    .line 1626
    move-object/from16 v10, v35

    .line 1627
    .line 1628
    const/16 v25, 0x0

    .line 1629
    .line 1630
    :goto_29
    const/16 v28, 0x0

    .line 1631
    .line 1632
    const/16 v29, 0x7

    .line 1633
    .line 1634
    goto/16 :goto_37

    .line 1635
    .line 1636
    :pswitch_0
    const/4 v3, 0x0

    .line 1637
    :goto_2a
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1638
    .line 1639
    .line 1640
    move-result v4

    .line 1641
    if-ge v3, v4, :cond_44

    .line 1642
    .line 1643
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1644
    .line 1645
    .line 1646
    move-result-object v4

    .line 1647
    check-cast v4, LM3/f$c;

    .line 1648
    .line 1649
    iget-object v9, v4, LM3/f$c;->d:Ljava/lang/String;

    .line 1650
    .line 1651
    invoke-virtual {v1, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1652
    .line 1653
    .line 1654
    move-result v9

    .line 1655
    if-eqz v9, :cond_43

    .line 1656
    .line 1657
    goto :goto_2b

    .line 1658
    :cond_43
    const/16 v21, 0x1

    .line 1659
    .line 1660
    add-int/lit8 v3, v3, 0x1

    .line 1661
    .line 1662
    goto :goto_2a

    .line 1663
    :cond_44
    const/4 v4, 0x0

    .line 1664
    :goto_2b
    if-eqz v4, :cond_45

    .line 1665
    .line 1666
    iget-object v1, v4, LM3/f$c;->b:Lz3/r;

    .line 1667
    .line 1668
    iget-object v3, v1, Lz3/r;->k:Ljava/lang/String;

    .line 1669
    .line 1670
    const/4 v9, 0x2

    .line 1671
    invoke-static {v3, v9}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 1672
    .line 1673
    .line 1674
    move-result-object v3

    .line 1675
    iput-object v3, v15, Lz3/r$a;->j:Ljava/lang/String;

    .line 1676
    .line 1677
    invoke-static {v3}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1678
    .line 1679
    .line 1680
    move-result-object v3

    .line 1681
    invoke-static {v3}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v3

    .line 1685
    iput-object v3, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 1686
    .line 1687
    iget v3, v1, Lz3/r;->v:I

    .line 1688
    .line 1689
    iput v3, v15, Lz3/r$a;->u:I

    .line 1690
    .line 1691
    iget v3, v1, Lz3/r;->w:I

    .line 1692
    .line 1693
    iput v3, v15, Lz3/r$a;->v:I

    .line 1694
    .line 1695
    iget v1, v1, Lz3/r;->z:F

    .line 1696
    .line 1697
    iput v1, v15, Lz3/r$a;->y:F

    .line 1698
    .line 1699
    :cond_45
    if-nez v5, :cond_46

    .line 1700
    .line 1701
    goto :goto_28

    .line 1702
    :cond_46
    iput-object v11, v15, Lz3/r$a;->k:Lz3/z;

    .line 1703
    .line 1704
    new-instance v1, LM3/f$a;

    .line 1705
    .line 1706
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1707
    .line 1708
    .line 1709
    move-result-object v3

    .line 1710
    check-cast v3, Ljava/lang/String;

    .line 1711
    .line 1712
    new-instance v3, Lz3/r;

    .line 1713
    .line 1714
    invoke-direct {v3, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1715
    .line 1716
    .line 1717
    move-object/from16 v4, v36

    .line 1718
    .line 1719
    invoke-direct {v1, v5, v3, v2, v4}, LM3/f$a;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;)V

    .line 1720
    .line 1721
    .line 1722
    move-object/from16 v3, v32

    .line 1723
    .line 1724
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1725
    .line 1726
    .line 1727
    goto :goto_28

    .line 1728
    :pswitch_1
    move-object/from16 v4, v36

    .line 1729
    .line 1730
    const/4 v12, 0x0

    .line 1731
    :goto_2c
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 1732
    .line 1733
    .line 1734
    move-result v3

    .line 1735
    if-ge v12, v3, :cond_48

    .line 1736
    .line 1737
    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v3

    .line 1741
    check-cast v3, LM3/f$c;

    .line 1742
    .line 1743
    move-object/from16 v36, v10

    .line 1744
    .line 1745
    iget-object v10, v3, LM3/f$c;->e:Ljava/lang/String;

    .line 1746
    .line 1747
    invoke-virtual {v1, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1748
    .line 1749
    .line 1750
    move-result v10

    .line 1751
    if-eqz v10, :cond_47

    .line 1752
    .line 1753
    move-object v10, v3

    .line 1754
    :goto_2d
    const/4 v3, 0x1

    .line 1755
    goto :goto_2e

    .line 1756
    :cond_47
    const/4 v3, 0x1

    .line 1757
    add-int/2addr v12, v3

    .line 1758
    move-object/from16 v10, v36

    .line 1759
    .line 1760
    goto :goto_2c

    .line 1761
    :cond_48
    move-object/from16 v36, v10

    .line 1762
    .line 1763
    const/4 v10, 0x0

    .line 1764
    goto :goto_2d

    .line 1765
    :goto_2e
    if-eqz v10, :cond_49

    .line 1766
    .line 1767
    iget-object v12, v10, LM3/f$c;->b:Lz3/r;

    .line 1768
    .line 1769
    move-object/from16 v40, v10

    .line 1770
    .line 1771
    iget-object v10, v12, Lz3/r;->k:Ljava/lang/String;

    .line 1772
    .line 1773
    invoke-static {v10, v3}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 1774
    .line 1775
    .line 1776
    move-result-object v10

    .line 1777
    iput-object v10, v15, Lz3/r$a;->j:Ljava/lang/String;

    .line 1778
    .line 1779
    invoke-static {v10}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v3

    .line 1783
    iget v10, v12, Lz3/r;->h:I

    .line 1784
    .line 1785
    iput v10, v15, Lz3/r$a;->h:I

    .line 1786
    .line 1787
    goto :goto_2f

    .line 1788
    :cond_49
    move-object/from16 v40, v10

    .line 1789
    .line 1790
    const/4 v3, 0x0

    .line 1791
    :goto_2f
    sget-object v10, LM3/h;->i:Ljava/util/regex/Pattern;

    .line 1792
    .line 1793
    const/4 v12, 0x0

    .line 1794
    invoke-static {v9, v10, v12, v6, v0}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1795
    .line 1796
    .line 1797
    move-result-object v9

    .line 1798
    if-eqz v9, :cond_4a

    .line 1799
    .line 1800
    sget v10, LC3/d0;->a:I

    .line 1801
    .line 1802
    move-object/from16 v10, v35

    .line 1803
    .line 1804
    const/4 v12, 0x2

    .line 1805
    invoke-virtual {v9, v10, v12}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 1806
    .line 1807
    .line 1808
    move-result-object v35

    .line 1809
    const/16 v25, 0x0

    .line 1810
    .line 1811
    aget-object v12, v35, v25

    .line 1812
    .line 1813
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1814
    .line 1815
    .line 1816
    move-result v12

    .line 1817
    iput v12, v15, Lz3/r$a;->F:I

    .line 1818
    .line 1819
    const-string v12, "audio/eac3"

    .line 1820
    .line 1821
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1822
    .line 1823
    .line 1824
    move-result v12

    .line 1825
    if-eqz v12, :cond_4b

    .line 1826
    .line 1827
    const-string v12, "/JOC"

    .line 1828
    .line 1829
    invoke-virtual {v9, v12}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 1830
    .line 1831
    .line 1832
    move-result v9

    .line 1833
    if-eqz v9, :cond_4b

    .line 1834
    .line 1835
    const-string v3, "ec+3"

    .line 1836
    .line 1837
    iput-object v3, v15, Lz3/r$a;->j:Ljava/lang/String;

    .line 1838
    .line 1839
    const-string v3, "audio/eac3-joc"

    .line 1840
    .line 1841
    goto :goto_30

    .line 1842
    :cond_4a
    move-object/from16 v10, v35

    .line 1843
    .line 1844
    const/16 v25, 0x0

    .line 1845
    .line 1846
    :cond_4b
    :goto_30
    invoke-static {v3}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 1847
    .line 1848
    .line 1849
    move-result-object v3

    .line 1850
    iput-object v3, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 1851
    .line 1852
    if-eqz v5, :cond_4e

    .line 1853
    .line 1854
    move-object/from16 v3, v60

    .line 1855
    .line 1856
    invoke-virtual {v3, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 1857
    .line 1858
    .line 1859
    move-result v1

    .line 1860
    if-nez v1, :cond_4c

    .line 1861
    .line 1862
    move-object/from16 v60, v3

    .line 1863
    .line 1864
    move/from16 v1, v23

    .line 1865
    .line 1866
    move-object/from16 v2, v26

    .line 1867
    .line 1868
    move-object/from16 v9, v30

    .line 1869
    .line 1870
    move-object/from16 v12, v31

    .line 1871
    .line 1872
    goto/16 :goto_29

    .line 1873
    .line 1874
    :cond_4c
    iput-object v11, v15, Lz3/r$a;->k:Lz3/z;

    .line 1875
    .line 1876
    new-instance v1, LM3/f$a;

    .line 1877
    .line 1878
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1879
    .line 1880
    .line 1881
    move-result-object v9

    .line 1882
    check-cast v9, Ljava/lang/String;

    .line 1883
    .line 1884
    new-instance v9, Lz3/r;

    .line 1885
    .line 1886
    invoke-direct {v9, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1887
    .line 1888
    .line 1889
    invoke-direct {v1, v5, v9, v2, v4}, LM3/f$a;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;)V

    .line 1890
    .line 1891
    .line 1892
    move-object/from16 v12, v31

    .line 1893
    .line 1894
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1895
    .line 1896
    .line 1897
    :cond_4d
    move-object/from16 v60, v3

    .line 1898
    .line 1899
    move/from16 v1, v23

    .line 1900
    .line 1901
    move-object/from16 v2, v26

    .line 1902
    .line 1903
    move-object/from16 v9, v30

    .line 1904
    .line 1905
    goto/16 :goto_29

    .line 1906
    .line 1907
    :cond_4e
    move-object/from16 v12, v31

    .line 1908
    .line 1909
    move-object/from16 v3, v60

    .line 1910
    .line 1911
    if-eqz v40, :cond_4d

    .line 1912
    .line 1913
    new-instance v1, Lz3/r;

    .line 1914
    .line 1915
    invoke-direct {v1, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 1916
    .line 1917
    .line 1918
    move-object v15, v1

    .line 1919
    move-object/from16 v60, v3

    .line 1920
    .line 1921
    move/from16 v1, v23

    .line 1922
    .line 1923
    move-object/from16 v2, v26

    .line 1924
    .line 1925
    move-object/from16 v9, v30

    .line 1926
    .line 1927
    const/16 v21, 0x1

    .line 1928
    .line 1929
    const/16 v28, 0x0

    .line 1930
    .line 1931
    :goto_31
    const/16 v29, 0x7

    .line 1932
    .line 1933
    goto/16 :goto_38

    .line 1934
    .line 1935
    :pswitch_2
    move-object/from16 v12, v31

    .line 1936
    .line 1937
    move-object/from16 v4, v36

    .line 1938
    .line 1939
    move-object/from16 v3, v60

    .line 1940
    .line 1941
    const/16 v25, 0x0

    .line 1942
    .line 1943
    move-object/from16 v36, v10

    .line 1944
    .line 1945
    move-object/from16 v10, v35

    .line 1946
    .line 1947
    sget-object v1, LM3/h;->a0:Ljava/util/regex/Pattern;

    .line 1948
    .line 1949
    invoke-static {v9, v1, v6, v0}, LM3/h;->l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 1950
    .line 1951
    .line 1952
    move-result-object v1

    .line 1953
    const-string v5, "CC"

    .line 1954
    .line 1955
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1956
    .line 1957
    .line 1958
    move-result v5

    .line 1959
    if-eqz v5, :cond_4f

    .line 1960
    .line 1961
    const/4 v9, 0x2

    .line 1962
    invoke-virtual {v1, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1963
    .line 1964
    .line 1965
    move-result-object v1

    .line 1966
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1967
    .line 1968
    .line 1969
    move-result v1

    .line 1970
    const-string v5, "application/cea-608"

    .line 1971
    .line 1972
    move-object v11, v5

    .line 1973
    const/4 v5, 0x7

    .line 1974
    goto :goto_32

    .line 1975
    :cond_4f
    const/4 v5, 0x7

    .line 1976
    const/4 v9, 0x2

    .line 1977
    invoke-virtual {v1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1978
    .line 1979
    .line 1980
    move-result-object v1

    .line 1981
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1982
    .line 1983
    .line 1984
    move-result v1

    .line 1985
    const-string v11, "application/cea-708"

    .line 1986
    .line 1987
    :goto_32
    if-nez v24, :cond_50

    .line 1988
    .line 1989
    new-instance v18, Ljava/util/ArrayList;

    .line 1990
    .line 1991
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 1992
    .line 1993
    .line 1994
    move-object/from16 v5, v18

    .line 1995
    .line 1996
    goto :goto_33

    .line 1997
    :cond_50
    move-object/from16 v5, v24

    .line 1998
    .line 1999
    :goto_33
    const/16 v9, 0x40

    .line 2000
    .line 2001
    iput v9, v15, Lz3/r$a;->f:I

    .line 2002
    .line 2003
    invoke-static {v11}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 2004
    .line 2005
    .line 2006
    move-result-object v9

    .line 2007
    iput-object v9, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 2008
    .line 2009
    iput v1, v15, Lz3/r$a;->K:I

    .line 2010
    .line 2011
    new-instance v1, Lz3/r;

    .line 2012
    .line 2013
    invoke-direct {v1, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 2014
    .line 2015
    .line 2016
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 2017
    .line 2018
    .line 2019
    new-instance v1, LM3/f$a;

    .line 2020
    .line 2021
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2022
    .line 2023
    .line 2024
    move-result-object v9

    .line 2025
    check-cast v9, Ljava/lang/String;

    .line 2026
    .line 2027
    new-instance v9, Lz3/r;

    .line 2028
    .line 2029
    invoke-direct {v9, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 2030
    .line 2031
    .line 2032
    const/4 v11, 0x0

    .line 2033
    invoke-direct {v1, v11, v9, v2, v4}, LM3/f$a;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;)V

    .line 2034
    .line 2035
    .line 2036
    move-object/from16 v9, v30

    .line 2037
    .line 2038
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2039
    .line 2040
    .line 2041
    move-object/from16 v60, v3

    .line 2042
    .line 2043
    move-object/from16 v24, v5

    .line 2044
    .line 2045
    move-object/from16 v28, v11

    .line 2046
    .line 2047
    move/from16 v1, v23

    .line 2048
    .line 2049
    move-object/from16 v2, v26

    .line 2050
    .line 2051
    move-object/from16 v15, v34

    .line 2052
    .line 2053
    const/16 v21, 0x1

    .line 2054
    .line 2055
    goto :goto_31

    .line 2056
    :pswitch_3
    move-object/from16 v9, v30

    .line 2057
    .line 2058
    move-object/from16 v12, v31

    .line 2059
    .line 2060
    move-object/from16 v4, v36

    .line 2061
    .line 2062
    const/16 v25, 0x0

    .line 2063
    .line 2064
    const/16 v28, 0x0

    .line 2065
    .line 2066
    const/16 v29, 0x7

    .line 2067
    .line 2068
    move-object/from16 v36, v10

    .line 2069
    .line 2070
    move-object/from16 v10, v35

    .line 2071
    .line 2072
    move/from16 v0, v25

    .line 2073
    .line 2074
    :goto_34
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 2075
    .line 2076
    .line 2077
    move-result v3

    .line 2078
    if-ge v0, v3, :cond_52

    .line 2079
    .line 2080
    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2081
    .line 2082
    .line 2083
    move-result-object v3

    .line 2084
    check-cast v3, LM3/f$c;

    .line 2085
    .line 2086
    move/from16 v30, v0

    .line 2087
    .line 2088
    iget-object v0, v3, LM3/f$c;->f:Ljava/lang/String;

    .line 2089
    .line 2090
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2091
    .line 2092
    .line 2093
    move-result v0

    .line 2094
    if-eqz v0, :cond_51

    .line 2095
    .line 2096
    goto :goto_35

    .line 2097
    :cond_51
    const/16 v21, 0x1

    .line 2098
    .line 2099
    add-int/lit8 v0, v30, 0x1

    .line 2100
    .line 2101
    goto :goto_34

    .line 2102
    :cond_52
    move-object/from16 v3, v28

    .line 2103
    .line 2104
    :goto_35
    if-eqz v3, :cond_53

    .line 2105
    .line 2106
    iget-object v0, v3, LM3/f$c;->b:Lz3/r;

    .line 2107
    .line 2108
    iget-object v0, v0, Lz3/r;->k:Ljava/lang/String;

    .line 2109
    .line 2110
    move/from16 v1, v23

    .line 2111
    .line 2112
    invoke-static {v0, v1}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 2113
    .line 2114
    .line 2115
    move-result-object v0

    .line 2116
    iput-object v0, v15, Lz3/r$a;->j:Ljava/lang/String;

    .line 2117
    .line 2118
    invoke-static {v0}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 2119
    .line 2120
    .line 2121
    move-result-object v0

    .line 2122
    goto :goto_36

    .line 2123
    :cond_53
    move/from16 v1, v23

    .line 2124
    .line 2125
    move-object/from16 v0, v28

    .line 2126
    .line 2127
    :goto_36
    if-nez v0, :cond_54

    .line 2128
    .line 2129
    const-string v0, "text/vtt"

    .line 2130
    .line 2131
    :cond_54
    invoke-static {v0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 2132
    .line 2133
    .line 2134
    move-result-object v0

    .line 2135
    iput-object v0, v15, Lz3/r$a;->n:Ljava/lang/String;

    .line 2136
    .line 2137
    iput-object v11, v15, Lz3/r$a;->k:Lz3/z;

    .line 2138
    .line 2139
    if-eqz v5, :cond_55

    .line 2140
    .line 2141
    new-instance v0, LM3/f$a;

    .line 2142
    .line 2143
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2144
    .line 2145
    .line 2146
    move-result-object v3

    .line 2147
    check-cast v3, Ljava/lang/String;

    .line 2148
    .line 2149
    new-instance v3, Lz3/r;

    .line 2150
    .line 2151
    invoke-direct {v3, v15}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 2152
    .line 2153
    .line 2154
    invoke-direct {v0, v5, v3, v2, v4}, LM3/f$a;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;)V

    .line 2155
    .line 2156
    .line 2157
    move-object/from16 v2, v26

    .line 2158
    .line 2159
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2160
    .line 2161
    .line 2162
    goto :goto_37

    .line 2163
    :cond_55
    move-object/from16 v2, v26

    .line 2164
    .line 2165
    const-string v0, "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping"

    .line 2166
    .line 2167
    invoke-static {v0}, LC3/x;->g(Ljava/lang/String;)V

    .line 2168
    .line 2169
    .line 2170
    :goto_37
    move-object/from16 v15, v34

    .line 2171
    .line 2172
    const/16 v21, 0x1

    .line 2173
    .line 2174
    :goto_38
    add-int/lit8 v14, v14, 0x1

    .line 2175
    .line 2176
    move-object/from16 v0, p2

    .line 2177
    .line 2178
    move/from16 v23, v1

    .line 2179
    .line 2180
    move-object/from16 v26, v2

    .line 2181
    .line 2182
    move-object/from16 v59, v8

    .line 2183
    .line 2184
    move-object/from16 v30, v9

    .line 2185
    .line 2186
    move-object/from16 v31, v12

    .line 2187
    .line 2188
    move-object/from16 v2, v24

    .line 2189
    .line 2190
    move-object/from16 v11, v33

    .line 2191
    .line 2192
    move-object/from16 v5, v37

    .line 2193
    .line 2194
    move-object/from16 v3, v38

    .line 2195
    .line 2196
    move-object/from16 v4, v39

    .line 2197
    .line 2198
    move-object/from16 v1, p0

    .line 2199
    .line 2200
    move-object v12, v10

    .line 2201
    move-object/from16 v10, v36

    .line 2202
    .line 2203
    goto/16 :goto_1e

    .line 2204
    .line 2205
    :cond_56
    move-object/from16 p0, v1

    .line 2206
    .line 2207
    move-object/from16 v24, v2

    .line 2208
    .line 2209
    move-object/from16 v34, v15

    .line 2210
    .line 2211
    move-object/from16 v2, v26

    .line 2212
    .line 2213
    move-object/from16 v9, v30

    .line 2214
    .line 2215
    move-object/from16 v12, v31

    .line 2216
    .line 2217
    if-eqz v22, :cond_57

    .line 2218
    .line 2219
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2220
    .line 2221
    move-object v15, v0

    .line 2222
    goto :goto_39

    .line 2223
    :cond_57
    move-object/from16 v15, v24

    .line 2224
    .line 2225
    :goto_39
    const-string v0, "parseMultivariantPlaylist() OUT"

    .line 2226
    .line 2227
    invoke-static {v0}, LC3/x;->b(Ljava/lang/String;)V

    .line 2228
    .line 2229
    .line 2230
    move-object/from16 v17, v6

    .line 2231
    .line 2232
    new-instance v6, LM3/f;

    .line 2233
    .line 2234
    invoke-virtual/range {p1 .. p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 2235
    .line 2236
    .line 2237
    move-result-object v7

    .line 2238
    move-object v13, v9

    .line 2239
    move-object v11, v12

    .line 2240
    move-wide/from16 v20, v19

    .line 2241
    .line 2242
    move-object/from16 v10, v32

    .line 2243
    .line 2244
    move-object/from16 v14, v34

    .line 2245
    .line 2246
    move-object/from16 v8, v45

    .line 2247
    .line 2248
    move-object/from16 v19, v57

    .line 2249
    .line 2250
    move-object/from16 v18, v58

    .line 2251
    .line 2252
    move-object/from16 v9, p0

    .line 2253
    .line 2254
    move-object v12, v2

    .line 2255
    invoke-direct/range {v6 .. v21}, LM3/f;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lz3/r;Ljava/util/List;ZLjava/util/Map;Ljava/util/List;Ljava/util/List;J)V

    .line 2256
    .line 2257
    .line 2258
    return-object v6

    :sswitch_data_0
    .sparse-switch
        -0x392db8c5 -> :sswitch_3
        -0x13dc6572 -> :sswitch_2
        0x3bba3b6 -> :sswitch_1
        0x4de1c5b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    const-string p1, "YES"

    .line 17
    .line 18
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public static h(Ljava/lang/String;Ljava/util/regex/Pattern;DLM3/h$c;)D
    .locals 0

    .line 1
    invoke-static {p4, p0, p1}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    return-wide p2
.end method

.method public static i(Ljava/lang/String;Ljava/util/regex/Pattern;ILM3/h$c;)I
    .locals 0

    .line 1
    invoke-static {p3, p0, p1}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0

    .line 24
    :cond_0
    return p2
.end method

.method public static j(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)J
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_0
    const-wide/16 p0, -0x1

    .line 25
    .line 26
    return-wide p0
.end method

.method public static k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/regex/Pattern;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LM3/h$c;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-static {p4, p0, p1}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-interface {p3}, Ljava/util/Map;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_2

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {p2, p3, p4}, LM3/h;->m(Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_2
    :goto_0
    return-object p2
.end method

.method public static l(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/regex/Pattern;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LM3/h$c;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, p2, p3}, LM3/h;->k(Ljava/lang/String;Ljava/util/regex/Pattern;Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p2

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    return-object p2

    .line 9
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string p3, "Couldn\'t match "

    .line 12
    .line 13
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p1, " in "

    .line 24
    .line 25
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    throw p0
.end method

.method public static m(Ljava/lang/String;Ljava/util/Map;LM3/h$c;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "LM3/h$c;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object v0, LM3/h;->G0:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-static {p2, p0, v0}, LM3/h$c;->a(LM3/h$c;Ljava/lang/String;Ljava/util/regex/Pattern;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    new-instance p2, Ljava/lang/StringBuffer;

    .line 8
    .line 9
    invoke-direct {p2}, Ljava/lang/StringBuffer;-><init>()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :goto_0
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/regex/Matcher;->quoteReplacement(Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0, p2, v0}, Ljava/util/regex/Matcher;->appendReplacement(Ljava/lang/StringBuffer;Ljava/lang/String;)Ljava/util/regex/Matcher;

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {p0, p2}, Ljava/util/regex/Matcher;->appendTail(Ljava/lang/StringBuffer;)Ljava/lang/StringBuffer;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public static n(Ljava/lang/String;Ljava/util/HashMap;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lz3/B;
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const-string v0, "duplicate variable name \""

    .line 11
    .line 12
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string p0, "\""

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-static {p0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    throw p0
.end method


# virtual methods
.method public final a(Landroid/net/Uri;LF3/l;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/BufferedReader;

    .line 2
    .line 3
    new-instance v1, Ljava/io/InputStreamReader;

    .line 4
    .line 5
    invoke-direct {v1, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 6
    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 9
    .line 10
    .line 11
    new-instance p2, Ljava/util/ArrayDeque;

    .line 12
    .line 13
    invoke-direct {p2}, Ljava/util/ArrayDeque;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v1, LM3/h$c;

    .line 17
    .line 18
    const/16 v2, 0x10

    .line 19
    .line 20
    const/high16 v3, 0x3f400000    # 0.75f

    .line 21
    .line 22
    const/4 v4, 0x1

    .line 23
    invoke-direct {v1, v2, v3, v4}, Ljava/util/LinkedHashMap;-><init>(IFZ)V

    .line 24
    .line 25
    .line 26
    :try_start_0
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/16 v3, 0xef

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    if-ne v2, v3, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/16 v3, 0xbb

    .line 40
    .line 41
    if-ne v2, v3, :cond_6

    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v3, 0xbf

    .line 48
    .line 49
    if-eq v2, v3, :cond_0

    .line 50
    .line 51
    goto :goto_3

    .line 52
    :cond_0
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    :cond_1
    :goto_0
    const/4 v3, -0x1

    .line 57
    if-eq v2, v3, :cond_2

    .line 58
    .line 59
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_2

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    move v5, v4

    .line 71
    :goto_1
    const/4 v6, 0x7

    .line 72
    if-ge v5, v6, :cond_4

    .line 73
    .line 74
    const-string v6, "#EXTM3U"

    .line 75
    .line 76
    invoke-virtual {v6, v5}, Ljava/lang/String;->charAt(I)C

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-eq v2, v6, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    add-int/lit8 v5, v5, 0x1

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_4
    :goto_2
    if-eq v2, v3, :cond_5

    .line 91
    .line 92
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_5

    .line 97
    .line 98
    invoke-static {v2}, LC3/d0;->K(I)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-nez v4, :cond_5

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/io/BufferedReader;->read()I

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    goto :goto_2

    .line 109
    :cond_5
    invoke-static {v2}, LC3/d0;->K(I)Z

    .line 110
    .line 111
    .line 112
    move-result v4

    .line 113
    :cond_6
    :goto_3
    if-eqz v4, :cond_c

    .line 114
    .line 115
    :goto_4
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    if-eqz v2, :cond_b

    .line 120
    .line 121
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    if-eqz v3, :cond_7

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_7
    const-string v3, "#EXT-X-STREAM-INF"

    .line 133
    .line 134
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    if-eqz v3, :cond_8

    .line 139
    .line 140
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    new-instance p0, LM3/h$b;

    .line 144
    .line 145
    invoke-direct {p0, p2, v0}, LM3/h$b;-><init>(Ljava/util/ArrayDeque;Ljava/io/BufferedReader;)V

    .line 146
    .line 147
    .line 148
    invoke-static {p0, p1, v1}, LM3/h;->f(LM3/h$b;Landroid/net/Uri;LM3/h$c;)LM3/f;

    .line 149
    .line 150
    .line 151
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 152
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 153
    .line 154
    .line 155
    return-object p0

    .line 156
    :catchall_0
    move-exception p0

    .line 157
    goto :goto_6

    .line 158
    :cond_8
    :try_start_1
    const-string v3, "#EXT-X-TARGETDURATION"

    .line 159
    .line 160
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-nez v3, :cond_a

    .line 165
    .line 166
    const-string v3, "#EXT-X-MEDIA-SEQUENCE"

    .line 167
    .line 168
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 169
    .line 170
    .line 171
    move-result v3

    .line 172
    if-nez v3, :cond_a

    .line 173
    .line 174
    const-string v3, "#EXTINF"

    .line 175
    .line 176
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 177
    .line 178
    .line 179
    move-result v3

    .line 180
    if-nez v3, :cond_a

    .line 181
    .line 182
    const-string v3, "#EXT-X-KEY"

    .line 183
    .line 184
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-nez v3, :cond_a

    .line 189
    .line 190
    const-string v3, "#EXT-X-BYTERANGE"

    .line 191
    .line 192
    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 193
    .line 194
    .line 195
    move-result v3

    .line 196
    if-nez v3, :cond_a

    .line 197
    .line 198
    const-string v3, "#EXT-X-DISCONTINUITY"

    .line 199
    .line 200
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-nez v3, :cond_a

    .line 205
    .line 206
    const-string v3, "#EXT-X-DISCONTINUITY-SEQUENCE"

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    .line 210
    .line 211
    move-result v3

    .line 212
    if-nez v3, :cond_a

    .line 213
    .line 214
    const-string v3, "#EXT-X-ENDLIST"

    .line 215
    .line 216
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-eqz v3, :cond_9

    .line 221
    .line 222
    goto :goto_5

    .line 223
    :cond_9
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    goto :goto_4

    .line 227
    :cond_a
    :goto_5
    invoke-virtual {p2, v2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    iget-object v2, p0, LM3/h;->a:LM3/f;

    .line 231
    .line 232
    iget-object p0, p0, LM3/h;->b:LM3/d;

    .line 233
    .line 234
    new-instance v3, LM3/h$b;

    .line 235
    .line 236
    invoke-direct {v3, p2, v0}, LM3/h$b;-><init>(Ljava/util/ArrayDeque;Ljava/io/BufferedReader;)V

    .line 237
    .line 238
    .line 239
    invoke-static {v2, p0, v3, p1, v1}, LM3/h;->e(LM3/f;LM3/d;LM3/h$b;Landroid/net/Uri;LM3/h$c;)LM3/d;

    .line 240
    .line 241
    .line 242
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 243
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 244
    .line 245
    .line 246
    return-object p0

    .line 247
    :cond_b
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 248
    .line 249
    .line 250
    const-string p0, "Failed to parse the playlist, could not identify any tags."

    .line 251
    .line 252
    invoke-static {p0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 253
    .line 254
    .line 255
    move-result-object p0

    .line 256
    throw p0

    .line 257
    :cond_c
    :try_start_2
    const-string p0, "Input does not start with the #EXTM3U header."

    .line 258
    .line 259
    invoke-static {p0}, Lz3/B;->b(Ljava/lang/String;)Lz3/B;

    .line 260
    .line 261
    .line 262
    move-result-object p0

    .line 263
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 264
    :goto_6
    invoke-static {v0}, LC3/d0;->h(Ljava/io/Closeable;)V

    .line 265
    .line 266
    .line 267
    throw p0
.end method

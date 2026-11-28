.class public Ll3/h;
.super Lorg/xml/sax/ext/DefaultHandler2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll3/h$a;,
        Ll3/h$b;
    }
.end annotation


# static fields
.field public static final C:Ljava/lang/String; = "mask"

.field public static C1:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final D:Ljava/lang/String; = "path"

.field public static final E:Ljava/lang/String; = "pattern"

.field public static final H:Ljava/lang/String; = "polygon"

.field public static final I:Ljava/lang/String; = "polyline"

.field public static I1:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ll3/d$o;",
            ">;"
        }
    .end annotation
.end field

.field public static final K:Ljava/lang/String; = "radialGradient"

.field public static final L:Ljava/lang/String; = "rect"

.field public static final M:Ljava/lang/String; = "solidColor"

.field public static final O:Ljava/lang/String; = "stop"

.field public static final Q:Ljava/lang/String; = "style"

.field public static final T:Ljava/lang/String; = "switch"

.field public static T1:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static V1:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ll3/d$D$b;",
            ">;"
        }
    .end annotation
.end field

.field public static final X:Ljava/lang/String; = "symbol"

.field public static final Y:Ljava/lang/String; = "text"

.field public static final Z:Ljava/lang/String; = "textPath"

.field public static final b1:Ljava/lang/String; = "tref"

.field public static b2:Ljava/util/HashMap; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ll3/c$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final g1:Ljava/lang/String; = "tspan"

.field public static g2:Ljava/util/HashSet; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final h1:Ljava/lang/String; = "use"

.field public static synthetic h2:[I = null

.field public static final k:Ljava/lang/String; = "SVGParser"

.field public static final k0:Ljava/lang/String; = "title"

.field public static final k1:Ljava/lang/String; = "view"

.field public static final l:Ljava/lang/String; = "http://www.w3.org/2000/svg"

.field public static final m:Ljava/lang/String; = "http://www.w3.org/1999/xlink"

.field public static final n:Ljava/lang/String; = "http://www.w3.org/TR/SVG11/feature#"

.field public static final o:Ljava/lang/String; = "svg"

.field public static final p:Ljava/lang/String; = "a"

.field public static final p1:Ljava/lang/String; = "none"

.field public static final q:Ljava/lang/String; = "circle"

.field public static final q1:Ljava/lang/String; = "currentColor"

.field public static final r:Ljava/lang/String; = "clipPath"

.field public static final s:Ljava/lang/String; = "defs"

.field public static final t:Ljava/lang/String; = "desc"

.field public static final u:Ljava/lang/String; = "ellipse"

.field public static final v:Ljava/lang/String; = "g"

.field public static final w:Ljava/lang/String; = "image"

.field public static final x:Ljava/lang/String; = "line"

.field public static final x1:Ljava/lang/String; = "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|"

.field public static final y:Ljava/lang/String; = "linearGradient"

.field public static final y1:Ljava/lang/String; = "|visible|hidden|collapse|"

.field public static final z:Ljava/lang/String; = "marker"


# instance fields
.field public a:Ll3/d;

.field public b:Ll3/d$I;

.field public c:Z

.field public d:I

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/StringBuilder;

.field public h:Z

.field public i:Ljava/lang/StringBuilder;

.field public j:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    const/16 v1, 0x9

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 16
    .line 17
    new-instance v0, Ljava/util/HashMap;

    .line 18
    .line 19
    const/16 v1, 0xd

    .line 20
    .line 21
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 22
    .line 23
    .line 24
    sput-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 25
    .line 26
    new-instance v0, Ljava/util/HashMap;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Ll3/h;->V1:Ljava/util/HashMap;

    .line 33
    .line 34
    new-instance v0, Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 40
    .line 41
    new-instance v0, Ljava/util/HashSet;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 44
    .line 45
    .line 46
    sput-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 47
    .line 48
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 49
    .line 50
    const v1, 0xf0f8ff

    .line 51
    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    const-string v2, "aliceblue"

    .line 58
    .line 59
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 63
    .line 64
    const v1, 0xfaebd7

    .line 65
    .line 66
    .line 67
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const-string v2, "antiquewhite"

    .line 72
    .line 73
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 77
    .line 78
    const v1, 0xffff

    .line 79
    .line 80
    .line 81
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    const-string v2, "aqua"

    .line 86
    .line 87
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 91
    .line 92
    const v2, 0x7fffd4

    .line 93
    .line 94
    .line 95
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    const-string v3, "aquamarine"

    .line 100
    .line 101
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 105
    .line 106
    const v2, 0xf0ffff

    .line 107
    .line 108
    .line 109
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const-string v3, "azure"

    .line 114
    .line 115
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 119
    .line 120
    const v2, 0xf5f5dc

    .line 121
    .line 122
    .line 123
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    const-string v3, "beige"

    .line 128
    .line 129
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 133
    .line 134
    const v2, 0xffe4c4

    .line 135
    .line 136
    .line 137
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    const-string v3, "bisque"

    .line 142
    .line 143
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 147
    .line 148
    const/4 v2, 0x0

    .line 149
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const-string v3, "black"

    .line 154
    .line 155
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 159
    .line 160
    const v2, 0xffebcd

    .line 161
    .line 162
    .line 163
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const-string v3, "blanchedalmond"

    .line 168
    .line 169
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 173
    .line 174
    const/16 v2, 0xff

    .line 175
    .line 176
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    const-string v3, "blue"

    .line 181
    .line 182
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 186
    .line 187
    const v2, 0x8a2be2

    .line 188
    .line 189
    .line 190
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    const-string v3, "blueviolet"

    .line 195
    .line 196
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 200
    .line 201
    const v2, 0xa52a2a

    .line 202
    .line 203
    .line 204
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    const-string v3, "brown"

    .line 209
    .line 210
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 214
    .line 215
    const v2, 0xdeb887

    .line 216
    .line 217
    .line 218
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 219
    .line 220
    .line 221
    move-result-object v2

    .line 222
    const-string v3, "burlywood"

    .line 223
    .line 224
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 228
    .line 229
    const v2, 0x5f9ea0

    .line 230
    .line 231
    .line 232
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    const-string v3, "cadetblue"

    .line 237
    .line 238
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 242
    .line 243
    const v2, 0x7fff00

    .line 244
    .line 245
    .line 246
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    const-string v3, "chartreuse"

    .line 251
    .line 252
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 256
    .line 257
    const v2, 0xd2691e

    .line 258
    .line 259
    .line 260
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 261
    .line 262
    .line 263
    move-result-object v2

    .line 264
    const-string v3, "chocolate"

    .line 265
    .line 266
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 270
    .line 271
    const v2, 0xff7f50

    .line 272
    .line 273
    .line 274
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    const-string v3, "coral"

    .line 279
    .line 280
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 284
    .line 285
    const v2, 0x6495ed

    .line 286
    .line 287
    .line 288
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 289
    .line 290
    .line 291
    move-result-object v2

    .line 292
    const-string v3, "cornflowerblue"

    .line 293
    .line 294
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 298
    .line 299
    const v2, 0xfff8dc

    .line 300
    .line 301
    .line 302
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 303
    .line 304
    .line 305
    move-result-object v2

    .line 306
    const-string v3, "cornsilk"

    .line 307
    .line 308
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 312
    .line 313
    const v2, 0xdc143c

    .line 314
    .line 315
    .line 316
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    const-string v3, "crimson"

    .line 321
    .line 322
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 326
    .line 327
    const-string v2, "cyan"

    .line 328
    .line 329
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 333
    .line 334
    const/16 v1, 0x8b

    .line 335
    .line 336
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    const-string v2, "darkblue"

    .line 341
    .line 342
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 346
    .line 347
    const v1, 0x8b8b

    .line 348
    .line 349
    .line 350
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    const-string v2, "darkcyan"

    .line 355
    .line 356
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 360
    .line 361
    const v1, 0xb8860b

    .line 362
    .line 363
    .line 364
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    const-string v2, "darkgoldenrod"

    .line 369
    .line 370
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 374
    .line 375
    const v1, 0xa9a9a9

    .line 376
    .line 377
    .line 378
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    const-string v2, "darkgray"

    .line 383
    .line 384
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 388
    .line 389
    const/16 v2, 0x6400

    .line 390
    .line 391
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 392
    .line 393
    .line 394
    move-result-object v2

    .line 395
    const-string v3, "darkgreen"

    .line 396
    .line 397
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 401
    .line 402
    const-string v2, "darkgrey"

    .line 403
    .line 404
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 405
    .line 406
    .line 407
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 408
    .line 409
    const v1, 0xbdb76b

    .line 410
    .line 411
    .line 412
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 413
    .line 414
    .line 415
    move-result-object v1

    .line 416
    const-string v2, "darkkhaki"

    .line 417
    .line 418
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 419
    .line 420
    .line 421
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 422
    .line 423
    const v1, 0x8b008b

    .line 424
    .line 425
    .line 426
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    .line 428
    .line 429
    move-result-object v1

    .line 430
    const-string v2, "darkmagenta"

    .line 431
    .line 432
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 436
    .line 437
    const v1, 0x556b2f

    .line 438
    .line 439
    .line 440
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 441
    .line 442
    .line 443
    move-result-object v1

    .line 444
    const-string v2, "darkolivegreen"

    .line 445
    .line 446
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 450
    .line 451
    const v1, 0xff8c00

    .line 452
    .line 453
    .line 454
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 455
    .line 456
    .line 457
    move-result-object v1

    .line 458
    const-string v2, "darkorange"

    .line 459
    .line 460
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 464
    .line 465
    const v1, 0x9932cc

    .line 466
    .line 467
    .line 468
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 469
    .line 470
    .line 471
    move-result-object v1

    .line 472
    const-string v2, "darkorchid"

    .line 473
    .line 474
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 478
    .line 479
    const/high16 v1, 0x8b0000

    .line 480
    .line 481
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    const-string v2, "darkred"

    .line 486
    .line 487
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 491
    .line 492
    const v1, 0xe9967a

    .line 493
    .line 494
    .line 495
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 496
    .line 497
    .line 498
    move-result-object v1

    .line 499
    const-string v2, "darksalmon"

    .line 500
    .line 501
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 505
    .line 506
    const v1, 0x8fbc8f

    .line 507
    .line 508
    .line 509
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 510
    .line 511
    .line 512
    move-result-object v1

    .line 513
    const-string v2, "darkseagreen"

    .line 514
    .line 515
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 519
    .line 520
    const v1, 0x483d8b

    .line 521
    .line 522
    .line 523
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 524
    .line 525
    .line 526
    move-result-object v1

    .line 527
    const-string v2, "darkslateblue"

    .line 528
    .line 529
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 533
    .line 534
    const v1, 0x2f4f4f

    .line 535
    .line 536
    .line 537
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 538
    .line 539
    .line 540
    move-result-object v1

    .line 541
    const-string v2, "darkslategray"

    .line 542
    .line 543
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 547
    .line 548
    const-string v2, "darkslategrey"

    .line 549
    .line 550
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 551
    .line 552
    .line 553
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 554
    .line 555
    const v1, 0xced1

    .line 556
    .line 557
    .line 558
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 559
    .line 560
    .line 561
    move-result-object v1

    .line 562
    const-string v2, "darkturquoise"

    .line 563
    .line 564
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 568
    .line 569
    const v1, 0x9400d3

    .line 570
    .line 571
    .line 572
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 573
    .line 574
    .line 575
    move-result-object v1

    .line 576
    const-string v2, "darkviolet"

    .line 577
    .line 578
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 579
    .line 580
    .line 581
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 582
    .line 583
    const v1, 0xff1493

    .line 584
    .line 585
    .line 586
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 587
    .line 588
    .line 589
    move-result-object v1

    .line 590
    const-string v2, "deeppink"

    .line 591
    .line 592
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 593
    .line 594
    .line 595
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 596
    .line 597
    const v1, 0xbfff

    .line 598
    .line 599
    .line 600
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 601
    .line 602
    .line 603
    move-result-object v1

    .line 604
    const-string v2, "deepskyblue"

    .line 605
    .line 606
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 610
    .line 611
    const v1, 0x696969

    .line 612
    .line 613
    .line 614
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 615
    .line 616
    .line 617
    move-result-object v1

    .line 618
    const-string v2, "dimgray"

    .line 619
    .line 620
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 624
    .line 625
    const-string v2, "dimgrey"

    .line 626
    .line 627
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 628
    .line 629
    .line 630
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 631
    .line 632
    const v1, 0x1e90ff

    .line 633
    .line 634
    .line 635
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 636
    .line 637
    .line 638
    move-result-object v1

    .line 639
    const-string v2, "dodgerblue"

    .line 640
    .line 641
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 642
    .line 643
    .line 644
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 645
    .line 646
    const v1, 0xb22222

    .line 647
    .line 648
    .line 649
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 650
    .line 651
    .line 652
    move-result-object v1

    .line 653
    const-string v2, "firebrick"

    .line 654
    .line 655
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 659
    .line 660
    const v1, 0xfffaf0

    .line 661
    .line 662
    .line 663
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    const-string v2, "floralwhite"

    .line 668
    .line 669
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 670
    .line 671
    .line 672
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 673
    .line 674
    const v1, 0x228b22

    .line 675
    .line 676
    .line 677
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 678
    .line 679
    .line 680
    move-result-object v1

    .line 681
    const-string v2, "forestgreen"

    .line 682
    .line 683
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 687
    .line 688
    const v1, 0xff00ff

    .line 689
    .line 690
    .line 691
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 692
    .line 693
    .line 694
    move-result-object v1

    .line 695
    const-string v2, "fuchsia"

    .line 696
    .line 697
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 698
    .line 699
    .line 700
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 701
    .line 702
    const v2, 0xdcdcdc

    .line 703
    .line 704
    .line 705
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 706
    .line 707
    .line 708
    move-result-object v2

    .line 709
    const-string v3, "gainsboro"

    .line 710
    .line 711
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 715
    .line 716
    const v2, 0xf8f8ff

    .line 717
    .line 718
    .line 719
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 720
    .line 721
    .line 722
    move-result-object v2

    .line 723
    const-string v3, "ghostwhite"

    .line 724
    .line 725
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 726
    .line 727
    .line 728
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 729
    .line 730
    const v2, 0xffd700

    .line 731
    .line 732
    .line 733
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 734
    .line 735
    .line 736
    move-result-object v2

    .line 737
    const-string v3, "gold"

    .line 738
    .line 739
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 743
    .line 744
    const v2, 0xdaa520

    .line 745
    .line 746
    .line 747
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 748
    .line 749
    .line 750
    move-result-object v2

    .line 751
    const-string v3, "goldenrod"

    .line 752
    .line 753
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 757
    .line 758
    const v2, 0x808080

    .line 759
    .line 760
    .line 761
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 762
    .line 763
    .line 764
    move-result-object v2

    .line 765
    const-string v3, "gray"

    .line 766
    .line 767
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 771
    .line 772
    const v3, 0x8000

    .line 773
    .line 774
    .line 775
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 776
    .line 777
    .line 778
    move-result-object v3

    .line 779
    const-string v4, "green"

    .line 780
    .line 781
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 785
    .line 786
    const v3, 0xadff2f

    .line 787
    .line 788
    .line 789
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 790
    .line 791
    .line 792
    move-result-object v3

    .line 793
    const-string v4, "greenyellow"

    .line 794
    .line 795
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 796
    .line 797
    .line 798
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 799
    .line 800
    const-string v3, "grey"

    .line 801
    .line 802
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 803
    .line 804
    .line 805
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 806
    .line 807
    const v2, 0xf0fff0

    .line 808
    .line 809
    .line 810
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 811
    .line 812
    .line 813
    move-result-object v2

    .line 814
    const-string v3, "honeydew"

    .line 815
    .line 816
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 820
    .line 821
    const v2, 0xff69b4

    .line 822
    .line 823
    .line 824
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 825
    .line 826
    .line 827
    move-result-object v2

    .line 828
    const-string v3, "hotpink"

    .line 829
    .line 830
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 831
    .line 832
    .line 833
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 834
    .line 835
    const v2, 0xcd5c5c

    .line 836
    .line 837
    .line 838
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 839
    .line 840
    .line 841
    move-result-object v2

    .line 842
    const-string v3, "indianred"

    .line 843
    .line 844
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 845
    .line 846
    .line 847
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 848
    .line 849
    const v2, 0x4b0082

    .line 850
    .line 851
    .line 852
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 853
    .line 854
    .line 855
    move-result-object v2

    .line 856
    const-string v3, "indigo"

    .line 857
    .line 858
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 859
    .line 860
    .line 861
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 862
    .line 863
    const v2, 0xfffff0

    .line 864
    .line 865
    .line 866
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 867
    .line 868
    .line 869
    move-result-object v2

    .line 870
    const-string v3, "ivory"

    .line 871
    .line 872
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 876
    .line 877
    const v2, 0xf0e68c

    .line 878
    .line 879
    .line 880
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    const-string v3, "khaki"

    .line 885
    .line 886
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 890
    .line 891
    const v2, 0xe6e6fa

    .line 892
    .line 893
    .line 894
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 895
    .line 896
    .line 897
    move-result-object v2

    .line 898
    const-string v3, "lavender"

    .line 899
    .line 900
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 901
    .line 902
    .line 903
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 904
    .line 905
    const v2, 0xfff0f5

    .line 906
    .line 907
    .line 908
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 909
    .line 910
    .line 911
    move-result-object v2

    .line 912
    const-string v3, "lavenderblush"

    .line 913
    .line 914
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 915
    .line 916
    .line 917
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 918
    .line 919
    const v2, 0x7cfc00

    .line 920
    .line 921
    .line 922
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 923
    .line 924
    .line 925
    move-result-object v2

    .line 926
    const-string v3, "lawngreen"

    .line 927
    .line 928
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 929
    .line 930
    .line 931
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 932
    .line 933
    const v2, 0xfffacd

    .line 934
    .line 935
    .line 936
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 937
    .line 938
    .line 939
    move-result-object v2

    .line 940
    const-string v3, "lemonchiffon"

    .line 941
    .line 942
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 946
    .line 947
    const v2, 0xadd8e6

    .line 948
    .line 949
    .line 950
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 951
    .line 952
    .line 953
    move-result-object v2

    .line 954
    const-string v3, "lightblue"

    .line 955
    .line 956
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 957
    .line 958
    .line 959
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 960
    .line 961
    const v2, 0xf08080

    .line 962
    .line 963
    .line 964
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 965
    .line 966
    .line 967
    move-result-object v2

    .line 968
    const-string v3, "lightcoral"

    .line 969
    .line 970
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 971
    .line 972
    .line 973
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 974
    .line 975
    const v2, 0xe0ffff

    .line 976
    .line 977
    .line 978
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 979
    .line 980
    .line 981
    move-result-object v2

    .line 982
    const-string v3, "lightcyan"

    .line 983
    .line 984
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 985
    .line 986
    .line 987
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 988
    .line 989
    const v2, 0xfafad2

    .line 990
    .line 991
    .line 992
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 993
    .line 994
    .line 995
    move-result-object v2

    .line 996
    const-string v3, "lightgoldenrodyellow"

    .line 997
    .line 998
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 999
    .line 1000
    .line 1001
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1002
    .line 1003
    const v2, 0xd3d3d3

    .line 1004
    .line 1005
    .line 1006
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v2

    .line 1010
    const-string v3, "lightgray"

    .line 1011
    .line 1012
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1013
    .line 1014
    .line 1015
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1016
    .line 1017
    const v3, 0x90ee90

    .line 1018
    .line 1019
    .line 1020
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1021
    .line 1022
    .line 1023
    move-result-object v3

    .line 1024
    const-string v4, "lightgreen"

    .line 1025
    .line 1026
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1027
    .line 1028
    .line 1029
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1030
    .line 1031
    const-string v3, "lightgrey"

    .line 1032
    .line 1033
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1034
    .line 1035
    .line 1036
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1037
    .line 1038
    const v2, 0xffb6c1

    .line 1039
    .line 1040
    .line 1041
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1042
    .line 1043
    .line 1044
    move-result-object v2

    .line 1045
    const-string v3, "lightpink"

    .line 1046
    .line 1047
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1048
    .line 1049
    .line 1050
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1051
    .line 1052
    const v2, 0xffa07a

    .line 1053
    .line 1054
    .line 1055
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1056
    .line 1057
    .line 1058
    move-result-object v2

    .line 1059
    const-string v3, "lightsalmon"

    .line 1060
    .line 1061
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1062
    .line 1063
    .line 1064
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1065
    .line 1066
    const v2, 0x20b2aa

    .line 1067
    .line 1068
    .line 1069
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v2

    .line 1073
    const-string v3, "lightseagreen"

    .line 1074
    .line 1075
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1076
    .line 1077
    .line 1078
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1079
    .line 1080
    const v2, 0x87cefa

    .line 1081
    .line 1082
    .line 1083
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1084
    .line 1085
    .line 1086
    move-result-object v2

    .line 1087
    const-string v3, "lightskyblue"

    .line 1088
    .line 1089
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1090
    .line 1091
    .line 1092
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1093
    .line 1094
    const v2, 0x778899

    .line 1095
    .line 1096
    .line 1097
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1098
    .line 1099
    .line 1100
    move-result-object v2

    .line 1101
    const-string v3, "lightslategray"

    .line 1102
    .line 1103
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1104
    .line 1105
    .line 1106
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1107
    .line 1108
    const-string v3, "lightslategrey"

    .line 1109
    .line 1110
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1111
    .line 1112
    .line 1113
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1114
    .line 1115
    const v2, 0xb0c4de

    .line 1116
    .line 1117
    .line 1118
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1119
    .line 1120
    .line 1121
    move-result-object v2

    .line 1122
    const-string v3, "lightsteelblue"

    .line 1123
    .line 1124
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1125
    .line 1126
    .line 1127
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1128
    .line 1129
    const v2, 0xffffe0

    .line 1130
    .line 1131
    .line 1132
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1133
    .line 1134
    .line 1135
    move-result-object v2

    .line 1136
    const-string v3, "lightyellow"

    .line 1137
    .line 1138
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1139
    .line 1140
    .line 1141
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1142
    .line 1143
    const v2, 0xff00

    .line 1144
    .line 1145
    .line 1146
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v2

    .line 1150
    const-string v3, "lime"

    .line 1151
    .line 1152
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1153
    .line 1154
    .line 1155
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1156
    .line 1157
    const v2, 0x32cd32

    .line 1158
    .line 1159
    .line 1160
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1161
    .line 1162
    .line 1163
    move-result-object v2

    .line 1164
    const-string v3, "limegreen"

    .line 1165
    .line 1166
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1167
    .line 1168
    .line 1169
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1170
    .line 1171
    const v2, 0xfaf0e6

    .line 1172
    .line 1173
    .line 1174
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1175
    .line 1176
    .line 1177
    move-result-object v2

    .line 1178
    const-string v3, "linen"

    .line 1179
    .line 1180
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1181
    .line 1182
    .line 1183
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1184
    .line 1185
    const-string v2, "magenta"

    .line 1186
    .line 1187
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1188
    .line 1189
    .line 1190
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1191
    .line 1192
    const/high16 v1, 0x800000

    .line 1193
    .line 1194
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1195
    .line 1196
    .line 1197
    move-result-object v1

    .line 1198
    const-string v2, "maroon"

    .line 1199
    .line 1200
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1201
    .line 1202
    .line 1203
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1204
    .line 1205
    const v1, 0x66cdaa

    .line 1206
    .line 1207
    .line 1208
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1209
    .line 1210
    .line 1211
    move-result-object v1

    .line 1212
    const-string v2, "mediumaquamarine"

    .line 1213
    .line 1214
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1215
    .line 1216
    .line 1217
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1218
    .line 1219
    const/16 v1, 0xcd

    .line 1220
    .line 1221
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v1

    .line 1225
    const-string v2, "mediumblue"

    .line 1226
    .line 1227
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1228
    .line 1229
    .line 1230
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1231
    .line 1232
    const v1, 0xba55d3

    .line 1233
    .line 1234
    .line 1235
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1236
    .line 1237
    .line 1238
    move-result-object v1

    .line 1239
    const-string v2, "mediumorchid"

    .line 1240
    .line 1241
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1242
    .line 1243
    .line 1244
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1245
    .line 1246
    const v1, 0x9370db

    .line 1247
    .line 1248
    .line 1249
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1250
    .line 1251
    .line 1252
    move-result-object v1

    .line 1253
    const-string v2, "mediumpurple"

    .line 1254
    .line 1255
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1256
    .line 1257
    .line 1258
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1259
    .line 1260
    const v1, 0x3cb371

    .line 1261
    .line 1262
    .line 1263
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1264
    .line 1265
    .line 1266
    move-result-object v1

    .line 1267
    const-string v2, "mediumseagreen"

    .line 1268
    .line 1269
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1270
    .line 1271
    .line 1272
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1273
    .line 1274
    const v1, 0x7b68ee

    .line 1275
    .line 1276
    .line 1277
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1278
    .line 1279
    .line 1280
    move-result-object v1

    .line 1281
    const-string v2, "mediumslateblue"

    .line 1282
    .line 1283
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1284
    .line 1285
    .line 1286
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1287
    .line 1288
    const v1, 0xfa9a

    .line 1289
    .line 1290
    .line 1291
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1292
    .line 1293
    .line 1294
    move-result-object v1

    .line 1295
    const-string v2, "mediumspringgreen"

    .line 1296
    .line 1297
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1298
    .line 1299
    .line 1300
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1301
    .line 1302
    const v1, 0x48d1cc

    .line 1303
    .line 1304
    .line 1305
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1306
    .line 1307
    .line 1308
    move-result-object v1

    .line 1309
    const-string v2, "mediumturquoise"

    .line 1310
    .line 1311
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1312
    .line 1313
    .line 1314
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1315
    .line 1316
    const v1, 0xc71585

    .line 1317
    .line 1318
    .line 1319
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1320
    .line 1321
    .line 1322
    move-result-object v1

    .line 1323
    const-string v2, "mediumvioletred"

    .line 1324
    .line 1325
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1326
    .line 1327
    .line 1328
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1329
    .line 1330
    const v1, 0x191970

    .line 1331
    .line 1332
    .line 1333
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1334
    .line 1335
    .line 1336
    move-result-object v1

    .line 1337
    const-string v2, "midnightblue"

    .line 1338
    .line 1339
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1343
    .line 1344
    const v1, 0xf5fffa

    .line 1345
    .line 1346
    .line 1347
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1348
    .line 1349
    .line 1350
    move-result-object v1

    .line 1351
    const-string v2, "mintcream"

    .line 1352
    .line 1353
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1354
    .line 1355
    .line 1356
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1357
    .line 1358
    const v1, 0xffe4e1

    .line 1359
    .line 1360
    .line 1361
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v1

    .line 1365
    const-string v2, "mistyrose"

    .line 1366
    .line 1367
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1368
    .line 1369
    .line 1370
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1371
    .line 1372
    const v1, 0xffe4b5    # 2.3500096E-38f

    .line 1373
    .line 1374
    .line 1375
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1376
    .line 1377
    .line 1378
    move-result-object v1

    .line 1379
    const-string v2, "moccasin"

    .line 1380
    .line 1381
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1382
    .line 1383
    .line 1384
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1385
    .line 1386
    const v1, 0xffdead

    .line 1387
    .line 1388
    .line 1389
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v1

    .line 1393
    const-string v2, "navajowhite"

    .line 1394
    .line 1395
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1396
    .line 1397
    .line 1398
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1399
    .line 1400
    const/16 v1, 0x80

    .line 1401
    .line 1402
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v1

    .line 1406
    const-string v2, "navy"

    .line 1407
    .line 1408
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1409
    .line 1410
    .line 1411
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1412
    .line 1413
    const v1, 0xfdf5e6

    .line 1414
    .line 1415
    .line 1416
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1417
    .line 1418
    .line 1419
    move-result-object v1

    .line 1420
    const-string v2, "oldlace"

    .line 1421
    .line 1422
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1423
    .line 1424
    .line 1425
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1426
    .line 1427
    const v1, 0x808000

    .line 1428
    .line 1429
    .line 1430
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v1

    .line 1434
    const-string v2, "olive"

    .line 1435
    .line 1436
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1437
    .line 1438
    .line 1439
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1440
    .line 1441
    const v1, 0x6b8e23

    .line 1442
    .line 1443
    .line 1444
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1445
    .line 1446
    .line 1447
    move-result-object v1

    .line 1448
    const-string v2, "olivedrab"

    .line 1449
    .line 1450
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1451
    .line 1452
    .line 1453
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1454
    .line 1455
    const v1, 0xffa500

    .line 1456
    .line 1457
    .line 1458
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v1

    .line 1462
    const-string v2, "orange"

    .line 1463
    .line 1464
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1465
    .line 1466
    .line 1467
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1468
    .line 1469
    const v1, 0xff4500

    .line 1470
    .line 1471
    .line 1472
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1473
    .line 1474
    .line 1475
    move-result-object v1

    .line 1476
    const-string v2, "orangered"

    .line 1477
    .line 1478
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1479
    .line 1480
    .line 1481
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1482
    .line 1483
    const v1, 0xda70d6

    .line 1484
    .line 1485
    .line 1486
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1487
    .line 1488
    .line 1489
    move-result-object v1

    .line 1490
    const-string v2, "orchid"

    .line 1491
    .line 1492
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1493
    .line 1494
    .line 1495
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1496
    .line 1497
    const v1, 0xeee8aa

    .line 1498
    .line 1499
    .line 1500
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1501
    .line 1502
    .line 1503
    move-result-object v1

    .line 1504
    const-string v2, "palegoldenrod"

    .line 1505
    .line 1506
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1507
    .line 1508
    .line 1509
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1510
    .line 1511
    const v1, 0x98fb98

    .line 1512
    .line 1513
    .line 1514
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1515
    .line 1516
    .line 1517
    move-result-object v1

    .line 1518
    const-string v2, "palegreen"

    .line 1519
    .line 1520
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1521
    .line 1522
    .line 1523
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1524
    .line 1525
    const v1, 0xafeeee

    .line 1526
    .line 1527
    .line 1528
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1529
    .line 1530
    .line 1531
    move-result-object v1

    .line 1532
    const-string v2, "paleturquoise"

    .line 1533
    .line 1534
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1535
    .line 1536
    .line 1537
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1538
    .line 1539
    const v1, 0xdb7093

    .line 1540
    .line 1541
    .line 1542
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1543
    .line 1544
    .line 1545
    move-result-object v1

    .line 1546
    const-string v2, "palevioletred"

    .line 1547
    .line 1548
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1549
    .line 1550
    .line 1551
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1552
    .line 1553
    const v1, 0xffefd5

    .line 1554
    .line 1555
    .line 1556
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1557
    .line 1558
    .line 1559
    move-result-object v1

    .line 1560
    const-string v2, "papayawhip"

    .line 1561
    .line 1562
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1563
    .line 1564
    .line 1565
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1566
    .line 1567
    const v1, 0xffdab9

    .line 1568
    .line 1569
    .line 1570
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1571
    .line 1572
    .line 1573
    move-result-object v1

    .line 1574
    const-string v2, "peachpuff"

    .line 1575
    .line 1576
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1577
    .line 1578
    .line 1579
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1580
    .line 1581
    const v1, 0xcd853f

    .line 1582
    .line 1583
    .line 1584
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1585
    .line 1586
    .line 1587
    move-result-object v1

    .line 1588
    const-string v2, "peru"

    .line 1589
    .line 1590
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1591
    .line 1592
    .line 1593
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1594
    .line 1595
    const v1, 0xffc0cb

    .line 1596
    .line 1597
    .line 1598
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1599
    .line 1600
    .line 1601
    move-result-object v1

    .line 1602
    const-string v2, "pink"

    .line 1603
    .line 1604
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1605
    .line 1606
    .line 1607
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1608
    .line 1609
    const v1, 0xdda0dd

    .line 1610
    .line 1611
    .line 1612
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1613
    .line 1614
    .line 1615
    move-result-object v1

    .line 1616
    const-string v2, "plum"

    .line 1617
    .line 1618
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1619
    .line 1620
    .line 1621
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1622
    .line 1623
    const v1, 0xb0e0e6

    .line 1624
    .line 1625
    .line 1626
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1627
    .line 1628
    .line 1629
    move-result-object v1

    .line 1630
    const-string v2, "powderblue"

    .line 1631
    .line 1632
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1633
    .line 1634
    .line 1635
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1636
    .line 1637
    const v1, 0x800080

    .line 1638
    .line 1639
    .line 1640
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1641
    .line 1642
    .line 1643
    move-result-object v1

    .line 1644
    const-string v2, "purple"

    .line 1645
    .line 1646
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1647
    .line 1648
    .line 1649
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1650
    .line 1651
    const/high16 v1, 0xff0000

    .line 1652
    .line 1653
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1654
    .line 1655
    .line 1656
    move-result-object v1

    .line 1657
    const-string v2, "red"

    .line 1658
    .line 1659
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1660
    .line 1661
    .line 1662
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1663
    .line 1664
    const v1, 0xbc8f8f

    .line 1665
    .line 1666
    .line 1667
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1668
    .line 1669
    .line 1670
    move-result-object v1

    .line 1671
    const-string v2, "rosybrown"

    .line 1672
    .line 1673
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1674
    .line 1675
    .line 1676
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1677
    .line 1678
    const v1, 0x4169e1

    .line 1679
    .line 1680
    .line 1681
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1682
    .line 1683
    .line 1684
    move-result-object v1

    .line 1685
    const-string v2, "royalblue"

    .line 1686
    .line 1687
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1688
    .line 1689
    .line 1690
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1691
    .line 1692
    const v1, 0x8b4513

    .line 1693
    .line 1694
    .line 1695
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1696
    .line 1697
    .line 1698
    move-result-object v1

    .line 1699
    const-string v2, "saddlebrown"

    .line 1700
    .line 1701
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1702
    .line 1703
    .line 1704
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1705
    .line 1706
    const v1, 0xfa8072

    .line 1707
    .line 1708
    .line 1709
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1710
    .line 1711
    .line 1712
    move-result-object v1

    .line 1713
    const-string v2, "salmon"

    .line 1714
    .line 1715
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1716
    .line 1717
    .line 1718
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1719
    .line 1720
    const v1, 0xf4a460

    .line 1721
    .line 1722
    .line 1723
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1724
    .line 1725
    .line 1726
    move-result-object v1

    .line 1727
    const-string v2, "sandybrown"

    .line 1728
    .line 1729
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1730
    .line 1731
    .line 1732
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1733
    .line 1734
    const v1, 0x2e8b57

    .line 1735
    .line 1736
    .line 1737
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1738
    .line 1739
    .line 1740
    move-result-object v1

    .line 1741
    const-string v2, "seagreen"

    .line 1742
    .line 1743
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1744
    .line 1745
    .line 1746
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1747
    .line 1748
    const v1, 0xfff5ee

    .line 1749
    .line 1750
    .line 1751
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1752
    .line 1753
    .line 1754
    move-result-object v1

    .line 1755
    const-string v2, "seashell"

    .line 1756
    .line 1757
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1758
    .line 1759
    .line 1760
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1761
    .line 1762
    const v1, 0xa0522d

    .line 1763
    .line 1764
    .line 1765
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1766
    .line 1767
    .line 1768
    move-result-object v1

    .line 1769
    const-string v2, "sienna"

    .line 1770
    .line 1771
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1772
    .line 1773
    .line 1774
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1775
    .line 1776
    const v1, 0xc0c0c0

    .line 1777
    .line 1778
    .line 1779
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v1

    .line 1783
    const-string v2, "silver"

    .line 1784
    .line 1785
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1786
    .line 1787
    .line 1788
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1789
    .line 1790
    const v1, 0x87ceeb

    .line 1791
    .line 1792
    .line 1793
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1794
    .line 1795
    .line 1796
    move-result-object v1

    .line 1797
    const-string v2, "skyblue"

    .line 1798
    .line 1799
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1800
    .line 1801
    .line 1802
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1803
    .line 1804
    const v1, 0x6a5acd

    .line 1805
    .line 1806
    .line 1807
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1808
    .line 1809
    .line 1810
    move-result-object v1

    .line 1811
    const-string v2, "slateblue"

    .line 1812
    .line 1813
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1814
    .line 1815
    .line 1816
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1817
    .line 1818
    const v1, 0x708090

    .line 1819
    .line 1820
    .line 1821
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1822
    .line 1823
    .line 1824
    move-result-object v1

    .line 1825
    const-string v2, "slategray"

    .line 1826
    .line 1827
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1828
    .line 1829
    .line 1830
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1831
    .line 1832
    const-string v2, "slategrey"

    .line 1833
    .line 1834
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1835
    .line 1836
    .line 1837
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1838
    .line 1839
    const v1, 0xfffafa

    .line 1840
    .line 1841
    .line 1842
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1843
    .line 1844
    .line 1845
    move-result-object v1

    .line 1846
    const-string v2, "snow"

    .line 1847
    .line 1848
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1849
    .line 1850
    .line 1851
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1852
    .line 1853
    const v1, 0xff7f

    .line 1854
    .line 1855
    .line 1856
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1857
    .line 1858
    .line 1859
    move-result-object v1

    .line 1860
    const-string v2, "springgreen"

    .line 1861
    .line 1862
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1863
    .line 1864
    .line 1865
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1866
    .line 1867
    const v1, 0x4682b4

    .line 1868
    .line 1869
    .line 1870
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1871
    .line 1872
    .line 1873
    move-result-object v1

    .line 1874
    const-string v2, "steelblue"

    .line 1875
    .line 1876
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1877
    .line 1878
    .line 1879
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1880
    .line 1881
    const v1, 0xd2b48c

    .line 1882
    .line 1883
    .line 1884
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1885
    .line 1886
    .line 1887
    move-result-object v1

    .line 1888
    const-string v2, "tan"

    .line 1889
    .line 1890
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1891
    .line 1892
    .line 1893
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1894
    .line 1895
    const v1, 0x8080

    .line 1896
    .line 1897
    .line 1898
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1899
    .line 1900
    .line 1901
    move-result-object v1

    .line 1902
    const-string v2, "teal"

    .line 1903
    .line 1904
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1905
    .line 1906
    .line 1907
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1908
    .line 1909
    const v1, 0xd8bfd8

    .line 1910
    .line 1911
    .line 1912
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1913
    .line 1914
    .line 1915
    move-result-object v1

    .line 1916
    const-string v2, "thistle"

    .line 1917
    .line 1918
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1919
    .line 1920
    .line 1921
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1922
    .line 1923
    const v1, 0xff6347

    .line 1924
    .line 1925
    .line 1926
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1927
    .line 1928
    .line 1929
    move-result-object v1

    .line 1930
    const-string v2, "tomato"

    .line 1931
    .line 1932
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1933
    .line 1934
    .line 1935
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1936
    .line 1937
    const v1, 0x40e0d0

    .line 1938
    .line 1939
    .line 1940
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1941
    .line 1942
    .line 1943
    move-result-object v1

    .line 1944
    const-string v2, "turquoise"

    .line 1945
    .line 1946
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1947
    .line 1948
    .line 1949
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1950
    .line 1951
    const v1, 0xee82ee

    .line 1952
    .line 1953
    .line 1954
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1955
    .line 1956
    .line 1957
    move-result-object v1

    .line 1958
    const-string v2, "violet"

    .line 1959
    .line 1960
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1961
    .line 1962
    .line 1963
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1964
    .line 1965
    const v1, 0xf5deb3

    .line 1966
    .line 1967
    .line 1968
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1969
    .line 1970
    .line 1971
    move-result-object v1

    .line 1972
    const-string v2, "wheat"

    .line 1973
    .line 1974
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1975
    .line 1976
    .line 1977
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1978
    .line 1979
    const v1, 0xffffff

    .line 1980
    .line 1981
    .line 1982
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1983
    .line 1984
    .line 1985
    move-result-object v1

    .line 1986
    const-string v2, "white"

    .line 1987
    .line 1988
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1989
    .line 1990
    .line 1991
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 1992
    .line 1993
    const v1, 0xf5f5f5

    .line 1994
    .line 1995
    .line 1996
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1997
    .line 1998
    .line 1999
    move-result-object v1

    .line 2000
    const-string v2, "whitesmoke"

    .line 2001
    .line 2002
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2003
    .line 2004
    .line 2005
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 2006
    .line 2007
    const v1, 0xffff00

    .line 2008
    .line 2009
    .line 2010
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2011
    .line 2012
    .line 2013
    move-result-object v1

    .line 2014
    const-string v2, "yellow"

    .line 2015
    .line 2016
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2017
    .line 2018
    .line 2019
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 2020
    .line 2021
    const v1, 0x9acd32

    .line 2022
    .line 2023
    .line 2024
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2025
    .line 2026
    .line 2027
    move-result-object v1

    .line 2028
    const-string v2, "yellowgreen"

    .line 2029
    .line 2030
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2031
    .line 2032
    .line 2033
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2034
    .line 2035
    new-instance v1, Ll3/d$o;

    .line 2036
    .line 2037
    sget-object v2, Ll3/d$c0;->g:Ll3/d$c0;

    .line 2038
    .line 2039
    const v3, 0x3f31a9fc    # 0.694f

    .line 2040
    .line 2041
    .line 2042
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2043
    .line 2044
    .line 2045
    const-string v3, "xx-small"

    .line 2046
    .line 2047
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2048
    .line 2049
    .line 2050
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2051
    .line 2052
    new-instance v1, Ll3/d$o;

    .line 2053
    .line 2054
    const v3, 0x3f553f7d    # 0.833f

    .line 2055
    .line 2056
    .line 2057
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2058
    .line 2059
    .line 2060
    const-string v3, "x-small"

    .line 2061
    .line 2062
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2063
    .line 2064
    .line 2065
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2066
    .line 2067
    new-instance v1, Ll3/d$o;

    .line 2068
    .line 2069
    const/high16 v3, 0x41200000    # 10.0f

    .line 2070
    .line 2071
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2072
    .line 2073
    .line 2074
    const-string v3, "small"

    .line 2075
    .line 2076
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2077
    .line 2078
    .line 2079
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2080
    .line 2081
    new-instance v1, Ll3/d$o;

    .line 2082
    .line 2083
    const/high16 v3, 0x41400000    # 12.0f

    .line 2084
    .line 2085
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2086
    .line 2087
    .line 2088
    const-string v3, "medium"

    .line 2089
    .line 2090
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2091
    .line 2092
    .line 2093
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2094
    .line 2095
    new-instance v1, Ll3/d$o;

    .line 2096
    .line 2097
    const v3, 0x41666666    # 14.4f

    .line 2098
    .line 2099
    .line 2100
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2101
    .line 2102
    .line 2103
    const-string v3, "large"

    .line 2104
    .line 2105
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2106
    .line 2107
    .line 2108
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2109
    .line 2110
    new-instance v1, Ll3/d$o;

    .line 2111
    .line 2112
    const v3, 0x418a6666    # 17.3f

    .line 2113
    .line 2114
    .line 2115
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2116
    .line 2117
    .line 2118
    const-string v3, "x-large"

    .line 2119
    .line 2120
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2121
    .line 2122
    .line 2123
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2124
    .line 2125
    new-instance v1, Ll3/d$o;

    .line 2126
    .line 2127
    const v3, 0x41a5999a    # 20.7f

    .line 2128
    .line 2129
    .line 2130
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2131
    .line 2132
    .line 2133
    const-string v2, "xx-large"

    .line 2134
    .line 2135
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2136
    .line 2137
    .line 2138
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2139
    .line 2140
    new-instance v1, Ll3/d$o;

    .line 2141
    .line 2142
    sget-object v2, Ll3/d$c0;->i:Ll3/d$c0;

    .line 2143
    .line 2144
    const v3, 0x42a6a8f6    # 83.33f

    .line 2145
    .line 2146
    .line 2147
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2148
    .line 2149
    .line 2150
    const-string v3, "smaller"

    .line 2151
    .line 2152
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2153
    .line 2154
    .line 2155
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2156
    .line 2157
    new-instance v1, Ll3/d$o;

    .line 2158
    .line 2159
    const/high16 v3, 0x42f00000    # 120.0f

    .line 2160
    .line 2161
    invoke-direct {v1, v3, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 2162
    .line 2163
    .line 2164
    const-string v2, "larger"

    .line 2165
    .line 2166
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2167
    .line 2168
    .line 2169
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2170
    .line 2171
    const/16 v1, 0x190

    .line 2172
    .line 2173
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2174
    .line 2175
    .line 2176
    move-result-object v1

    .line 2177
    const-string v2, "normal"

    .line 2178
    .line 2179
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2180
    .line 2181
    .line 2182
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2183
    .line 2184
    const/16 v3, 0x2bc

    .line 2185
    .line 2186
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2187
    .line 2188
    .line 2189
    move-result-object v3

    .line 2190
    const-string v4, "bold"

    .line 2191
    .line 2192
    invoke-virtual {v0, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2193
    .line 2194
    .line 2195
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2196
    .line 2197
    const/4 v4, 0x1

    .line 2198
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2199
    .line 2200
    .line 2201
    move-result-object v4

    .line 2202
    const-string v5, "bolder"

    .line 2203
    .line 2204
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2205
    .line 2206
    .line 2207
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2208
    .line 2209
    const/4 v4, -0x1

    .line 2210
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2211
    .line 2212
    .line 2213
    move-result-object v4

    .line 2214
    const-string v5, "lighter"

    .line 2215
    .line 2216
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2217
    .line 2218
    .line 2219
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2220
    .line 2221
    const/16 v4, 0x64

    .line 2222
    .line 2223
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2224
    .line 2225
    .line 2226
    move-result-object v4

    .line 2227
    const-string v5, "100"

    .line 2228
    .line 2229
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2230
    .line 2231
    .line 2232
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2233
    .line 2234
    const/16 v4, 0xc8

    .line 2235
    .line 2236
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2237
    .line 2238
    .line 2239
    move-result-object v4

    .line 2240
    const-string v5, "200"

    .line 2241
    .line 2242
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2243
    .line 2244
    .line 2245
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2246
    .line 2247
    const/16 v4, 0x12c

    .line 2248
    .line 2249
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2250
    .line 2251
    .line 2252
    move-result-object v4

    .line 2253
    const-string v5, "300"

    .line 2254
    .line 2255
    invoke-virtual {v0, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2256
    .line 2257
    .line 2258
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2259
    .line 2260
    const-string v4, "400"

    .line 2261
    .line 2262
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2263
    .line 2264
    .line 2265
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2266
    .line 2267
    const/16 v1, 0x1f4

    .line 2268
    .line 2269
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2270
    .line 2271
    .line 2272
    move-result-object v1

    .line 2273
    const-string v4, "500"

    .line 2274
    .line 2275
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2276
    .line 2277
    .line 2278
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2279
    .line 2280
    const/16 v1, 0x258

    .line 2281
    .line 2282
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2283
    .line 2284
    .line 2285
    move-result-object v1

    .line 2286
    const-string v4, "600"

    .line 2287
    .line 2288
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2289
    .line 2290
    .line 2291
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2292
    .line 2293
    const-string v1, "700"

    .line 2294
    .line 2295
    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2296
    .line 2297
    .line 2298
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2299
    .line 2300
    const/16 v1, 0x320

    .line 2301
    .line 2302
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2303
    .line 2304
    .line 2305
    move-result-object v1

    .line 2306
    const-string v3, "800"

    .line 2307
    .line 2308
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2309
    .line 2310
    .line 2311
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2312
    .line 2313
    const/16 v1, 0x384

    .line 2314
    .line 2315
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2316
    .line 2317
    .line 2318
    move-result-object v1

    .line 2319
    const-string v3, "900"

    .line 2320
    .line 2321
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2322
    .line 2323
    .line 2324
    sget-object v0, Ll3/h;->V1:Ljava/util/HashMap;

    .line 2325
    .line 2326
    sget-object v1, Ll3/d$D$b;->a:Ll3/d$D$b;

    .line 2327
    .line 2328
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2329
    .line 2330
    .line 2331
    sget-object v0, Ll3/h;->V1:Ljava/util/HashMap;

    .line 2332
    .line 2333
    const-string v1, "italic"

    .line 2334
    .line 2335
    sget-object v2, Ll3/d$D$b;->b:Ll3/d$D$b;

    .line 2336
    .line 2337
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2338
    .line 2339
    .line 2340
    sget-object v0, Ll3/h;->V1:Ljava/util/HashMap;

    .line 2341
    .line 2342
    const-string v1, "oblique"

    .line 2343
    .line 2344
    sget-object v2, Ll3/d$D$b;->c:Ll3/d$D$b;

    .line 2345
    .line 2346
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2347
    .line 2348
    .line 2349
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2350
    .line 2351
    const-string v1, "none"

    .line 2352
    .line 2353
    sget-object v2, Ll3/c$a;->a:Ll3/c$a;

    .line 2354
    .line 2355
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2356
    .line 2357
    .line 2358
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2359
    .line 2360
    const-string v1, "xMinYMin"

    .line 2361
    .line 2362
    sget-object v2, Ll3/c$a;->b:Ll3/c$a;

    .line 2363
    .line 2364
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2365
    .line 2366
    .line 2367
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2368
    .line 2369
    const-string v1, "xMidYMin"

    .line 2370
    .line 2371
    sget-object v2, Ll3/c$a;->c:Ll3/c$a;

    .line 2372
    .line 2373
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2374
    .line 2375
    .line 2376
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2377
    .line 2378
    const-string v1, "xMaxYMin"

    .line 2379
    .line 2380
    sget-object v2, Ll3/c$a;->d:Ll3/c$a;

    .line 2381
    .line 2382
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2383
    .line 2384
    .line 2385
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2386
    .line 2387
    const-string v1, "xMinYMid"

    .line 2388
    .line 2389
    sget-object v2, Ll3/c$a;->e:Ll3/c$a;

    .line 2390
    .line 2391
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2392
    .line 2393
    .line 2394
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2395
    .line 2396
    const-string v1, "xMidYMid"

    .line 2397
    .line 2398
    sget-object v2, Ll3/c$a;->f:Ll3/c$a;

    .line 2399
    .line 2400
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2401
    .line 2402
    .line 2403
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2404
    .line 2405
    const-string v1, "xMaxYMid"

    .line 2406
    .line 2407
    sget-object v2, Ll3/c$a;->g:Ll3/c$a;

    .line 2408
    .line 2409
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2410
    .line 2411
    .line 2412
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2413
    .line 2414
    const-string v1, "xMinYMax"

    .line 2415
    .line 2416
    sget-object v2, Ll3/c$a;->h:Ll3/c$a;

    .line 2417
    .line 2418
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2419
    .line 2420
    .line 2421
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2422
    .line 2423
    const-string v1, "xMidYMax"

    .line 2424
    .line 2425
    sget-object v2, Ll3/c$a;->i:Ll3/c$a;

    .line 2426
    .line 2427
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2428
    .line 2429
    .line 2430
    sget-object v0, Ll3/h;->b2:Ljava/util/HashMap;

    .line 2431
    .line 2432
    const-string v1, "xMaxYMax"

    .line 2433
    .line 2434
    sget-object v2, Ll3/c$a;->j:Ll3/c$a;

    .line 2435
    .line 2436
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2437
    .line 2438
    .line 2439
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2440
    .line 2441
    const-string v1, "Structure"

    .line 2442
    .line 2443
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2444
    .line 2445
    .line 2446
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2447
    .line 2448
    const-string v1, "BasicStructure"

    .line 2449
    .line 2450
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2451
    .line 2452
    .line 2453
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2454
    .line 2455
    const-string v1, "ConditionalProcessing"

    .line 2456
    .line 2457
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2458
    .line 2459
    .line 2460
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2461
    .line 2462
    const-string v1, "Image"

    .line 2463
    .line 2464
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2465
    .line 2466
    .line 2467
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2468
    .line 2469
    const-string v1, "Style"

    .line 2470
    .line 2471
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2472
    .line 2473
    .line 2474
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2475
    .line 2476
    const-string v1, "ViewportAttribute"

    .line 2477
    .line 2478
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2479
    .line 2480
    .line 2481
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2482
    .line 2483
    const-string v1, "Shape"

    .line 2484
    .line 2485
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2486
    .line 2487
    .line 2488
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2489
    .line 2490
    const-string v1, "BasicText"

    .line 2491
    .line 2492
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2493
    .line 2494
    .line 2495
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2496
    .line 2497
    const-string v1, "PaintAttribute"

    .line 2498
    .line 2499
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2500
    .line 2501
    .line 2502
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2503
    .line 2504
    const-string v1, "BasicPaintAttribute"

    .line 2505
    .line 2506
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2507
    .line 2508
    .line 2509
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2510
    .line 2511
    const-string v1, "OpacityAttribute"

    .line 2512
    .line 2513
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2514
    .line 2515
    .line 2516
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2517
    .line 2518
    const-string v1, "BasicGraphicsAttribute"

    .line 2519
    .line 2520
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2521
    .line 2522
    .line 2523
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2524
    .line 2525
    const-string v1, "Marker"

    .line 2526
    .line 2527
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2528
    .line 2529
    .line 2530
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2531
    .line 2532
    const-string v1, "Gradient"

    .line 2533
    .line 2534
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2535
    .line 2536
    .line 2537
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2538
    .line 2539
    const-string v1, "Pattern"

    .line 2540
    .line 2541
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2542
    .line 2543
    .line 2544
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2545
    .line 2546
    const-string v1, "Clip"

    .line 2547
    .line 2548
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2549
    .line 2550
    .line 2551
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2552
    .line 2553
    const-string v1, "BasicClip"

    .line 2554
    .line 2555
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2556
    .line 2557
    .line 2558
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2559
    .line 2560
    const-string v1, "Mask"

    .line 2561
    .line 2562
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2563
    .line 2564
    .line 2565
    sget-object v0, Ll3/h;->g2:Ljava/util/HashSet;

    .line 2566
    .line 2567
    const-string v1, "View"

    .line 2568
    .line 2569
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 2570
    .line 2571
    .line 2572
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/xml/sax/ext/DefaultHandler2;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Ll3/h;->a:Ll3/d;

    .line 6
    .line 7
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Ll3/h;->c:Z

    .line 11
    .line 12
    iput-boolean v1, p0, Ll3/h;->e:Z

    .line 13
    .line 14
    iput-object v0, p0, Ll3/h;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 17
    .line 18
    iput-boolean v1, p0, Ll3/h;->h:Z

    .line 19
    .line 20
    iput-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 21
    .line 22
    iput-object v0, p0, Ll3/h;->j:Ljava/util/HashSet;

    .line 23
    .line 24
    return-void
.end method

.method public static B0(Ll3/d$D;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    const-string v0, "inherit"

    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    .line 3
    :cond_1
    invoke-static {}, Ll3/h;->a()[I

    move-result-object v0

    invoke-static {p1}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_14

    const/4 v1, 0x3

    if-eq v0, v1, :cond_13

    const/4 v1, 0x5

    if-eq v0, v1, :cond_12

    const/4 v1, 0x6

    if-eq v0, v1, :cond_11

    const/16 v1, 0x9

    if-eq v0, v1, :cond_10

    const/16 v1, 0x24

    if-eq v0, v1, :cond_f

    const/16 v1, 0x29

    if-eq v0, v1, :cond_e

    const/16 v1, 0x2b

    if-eq v0, v1, :cond_d

    const/16 v1, 0x4f

    if-eq v0, v1, :cond_c

    const/16 v1, 0x3b

    const-string v2, "currentColor"

    if-eq v0, v1, :cond_a

    const/16 v1, 0x3c

    if-eq v0, v1, :cond_9

    const/16 v1, 0x4b

    if-eq v0, v1, :cond_8

    const/16 v1, 0x4c

    if-eq v0, v1, :cond_7

    const-string v1, "none"

    const/4 v3, -0x1

    const/16 v4, 0x7c

    packed-switch v0, :pswitch_data_0

    packed-switch v0, :pswitch_data_1

    packed-switch v0, :pswitch_data_2

    packed-switch v0, :pswitch_data_3

    goto/16 :goto_4

    .line 4
    :pswitch_0
    invoke-virtual {p2, v4}, Ljava/lang/String;->indexOf(I)I

    move-result p1

    if-gez p1, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-static {v4}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "|visible|hidden|collapse|"

    invoke-virtual {v0, p1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    if-eq p1, v3, :cond_2

    .line 5
    const-string p1, "visible"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->D:Ljava/lang/Boolean;

    .line 6
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x2000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 7
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Invalid value for \"visibility\" attribute: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 8
    :pswitch_1
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->T:Ljava/lang/Float;

    .line 9
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x400000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 10
    :pswitch_2
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 11
    invoke-static {}, Ll3/d$f;->a()Ll3/d$f;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->Q:Ll3/d$N;

    goto :goto_0

    .line 12
    :cond_3
    invoke-static {p2}, Ll3/h;->P(Ljava/lang/String;)Ll3/d$e;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->Q:Ll3/d$N;

    .line 13
    :goto_0
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x200000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 14
    :pswitch_3
    invoke-static {p2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->g:Ll3/d$o;

    .line 15
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x20

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 16
    :pswitch_4
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->f:Ljava/lang/Float;

    .line 17
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x10

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 18
    :pswitch_5
    invoke-static {p2}, Ll3/h;->U(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->j:Ljava/lang/Float;

    .line 19
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x100

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 20
    :pswitch_6
    invoke-static {p2}, Ll3/h;->o0(Ljava/lang/String;)Ll3/d$D$d;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->i:Ll3/d$D$d;

    .line 21
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x80

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 22
    :pswitch_7
    invoke-static {p2}, Ll3/h;->n0(Ljava/lang/String;)Ll3/d$D$c;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->h:Ll3/d$D$c;

    .line 23
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x40

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 24
    :pswitch_8
    invoke-static {p2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->l:Ll3/d$o;

    .line 25
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x400

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 26
    :pswitch_9
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    const/4 p1, 0x0

    .line 27
    iput-object p1, p0, Ll3/d$D;->k:[Ll3/d$o;

    goto :goto_1

    .line 28
    :cond_4
    invoke-static {p2}, Ll3/h;->m0(Ljava/lang/String;)[Ll3/d$o;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->k:[Ll3/d$o;

    .line 29
    :goto_1
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x200

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 30
    :pswitch_a
    const-string p1, "stroke"

    invoke-static {p2, p1}, Ll3/h;->h0(Ljava/lang/String;Ljava/lang/String;)Ll3/d$N;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->e:Ll3/d$N;

    .line 31
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x8

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 32
    :pswitch_b
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->H:Ljava/lang/Float;

    .line 33
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x8000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 34
    :pswitch_c
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 35
    invoke-static {}, Ll3/d$f;->a()Ll3/d$f;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->E:Ll3/d$N;

    goto :goto_2

    .line 36
    :cond_5
    invoke-static {p2}, Ll3/h;->P(Ljava/lang/String;)Ll3/d$e;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->E:Ll3/d$N;

    .line 37
    :goto_2
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x4000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 38
    :pswitch_d
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->z:Ljava/lang/String;

    .line 39
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x800000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 40
    :pswitch_e
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->y:Ljava/lang/String;

    .line 41
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x400000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 42
    :pswitch_f
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->x:Ljava/lang/String;

    .line 43
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x200000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 44
    :pswitch_10
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->x:Ljava/lang/String;

    .line 45
    iput-object p1, p0, Ll3/d$D;->y:Ljava/lang/String;

    .line 46
    iput-object p1, p0, Ll3/d$D;->z:Ljava/lang/String;

    .line 47
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0xe00000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 48
    :pswitch_11
    invoke-static {p2}, Ll3/h;->Y(Ljava/lang/String;)Ll3/d$D$b;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->r:Ll3/d$D$b;

    .line 49
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x10000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 50
    :pswitch_12
    invoke-static {p2}, Ll3/h;->Z(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 51
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x8000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 52
    :pswitch_13
    invoke-static {p2}, Ll3/h;->X(Ljava/lang/String;)Ll3/d$o;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->p:Ll3/d$o;

    .line 53
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x4000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 54
    :pswitch_14
    invoke-static {p2}, Ll3/h;->W(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->o:Ljava/util/List;

    .line 55
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x2000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 56
    :pswitch_15
    invoke-static {p0, p2}, Ll3/h;->V(Ll3/d$D;Ljava/lang/String;)V

    goto/16 :goto_4

    .line 57
    :pswitch_16
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->d:Ljava/lang/Float;

    .line 58
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x4

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 59
    :pswitch_17
    invoke-static {p2}, Ll3/h;->T(Ljava/lang/String;)Ll3/d$D$a;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->c:Ll3/d$D$a;

    .line 60
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x2

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 61
    :pswitch_18
    const-string p1, "fill"

    invoke-static {p2, p1}, Ll3/h;->h0(Ljava/lang/String;Ljava/lang/String;)Ll3/d$N;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->b:Ll3/d$N;

    .line 62
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x1

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 63
    :pswitch_19
    invoke-virtual {p2, v4}, Ljava/lang/String;->indexOf(I)I

    move-result p1

    if-gez p1, :cond_6

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-static {v4}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|"

    invoke-virtual {v0, p1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result p1

    if-eq p1, v3, :cond_6

    .line 64
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->C:Ljava/lang/Boolean;

    .line 65
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x1000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 66
    :cond_6
    new-instance p0, Lorg/xml/sax/SAXException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Invalid value for \"display\" attribute: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 67
    :cond_7
    invoke-static {p2}, Ll3/h;->s0(Ljava/lang/String;)Ll3/d$D$f;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->s:Ll3/d$D$f;

    .line 68
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x20000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 69
    :cond_8
    invoke-static {p2}, Ll3/h;->r0(Ljava/lang/String;)Ll3/d$D$e;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->u:Ll3/d$D$e;

    .line 70
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x40000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 71
    :cond_9
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->O:Ljava/lang/Float;

    .line 72
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x100000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 73
    :cond_a
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_b

    .line 74
    invoke-static {}, Ll3/d$f;->a()Ll3/d$f;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->M:Ll3/d$N;

    goto :goto_3

    .line 75
    :cond_b
    invoke-static {p2}, Ll3/h;->P(Ljava/lang/String;)Ll3/d$e;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->M:Ll3/d$N;

    .line 76
    :goto_3
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x80000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 77
    :cond_c
    invoke-static {p2}, Ll3/h;->v0(Ljava/lang/String;)Ll3/d$D$h;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->X:Ll3/d$D$h;

    .line 78
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x800000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto/16 :goto_4

    .line 79
    :cond_d
    invoke-static {p2}, Ll3/h;->g0(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->v:Ljava/lang/Boolean;

    .line 80
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x80000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 81
    :cond_e
    invoke-static {p2}, Ll3/h;->f0(Ljava/lang/String;)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->m:Ljava/lang/Float;

    .line 82
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x800

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 83
    :cond_f
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->L:Ljava/lang/String;

    .line 84
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x40000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 85
    :cond_10
    invoke-static {p2}, Ll3/h;->t0(Ljava/lang/String;)Ll3/d$D$g;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->t:Ll3/d$D$g;

    .line 86
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide v0, 0x1000000000L

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 87
    :cond_11
    invoke-static {p2}, Ll3/h;->P(Ljava/lang/String;)Ll3/d$e;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->n:Ll3/d$e;

    .line 88
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/16 v0, 0x1000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 89
    :cond_12
    invoke-static {p2}, Ll3/h;->T(Ljava/lang/String;)Ll3/d$D$a;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->K:Ll3/d$D$a;

    .line 90
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x20000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 91
    :cond_13
    invoke-static {p2, p1}, Ll3/h;->a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->I:Ljava/lang/String;

    .line 92
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x10000000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    goto :goto_4

    .line 93
    :cond_14
    invoke-static {p2}, Ll3/h;->O(Ljava/lang/String;)Ll3/d$b;

    move-result-object p1

    iput-object p1, p0, Ll3/d$D;->w:Ll3/d$b;

    .line 94
    iget-wide p1, p0, Ll3/d$D;->a:J

    const-wide/32 v0, 0x100000

    or-long/2addr p1, v0

    iput-wide p1, p0, Ll3/d$D;->a:J

    :goto_4
    return-void

    :pswitch_data_0
    .packed-switch 0xf
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1d
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x3f
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x59
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static O(Ljava/lang/String;)Ll3/d$b;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "auto"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "rect("

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    new-instance v0, Ll3/h$b;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-direct {v0, v1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 36
    .line 37
    .line 38
    invoke-static {v0}, Ll3/h;->e0(Ll3/h$b;)Ll3/d$o;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 43
    .line 44
    .line 45
    invoke-static {v0}, Ll3/h;->e0(Ll3/h$b;)Ll3/d$o;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Ll3/h;->e0(Ll3/h$b;)Ll3/d$o;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 57
    .line 58
    .line 59
    invoke-static {v0}, Ll3/h;->e0(Ll3/h$b;)Ll3/d$o;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 64
    .line 65
    .line 66
    const/16 v5, 0x29

    .line 67
    .line 68
    invoke-virtual {v0, v5}, Ll3/h$b;->c(C)Z

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_1

    .line 73
    .line 74
    new-instance p0, Ll3/d$b;

    .line 75
    .line 76
    invoke-direct {p0, v1, v2, v3, v4}, Ll3/d$b;-><init>(Ll3/d$o;Ll3/d$o;Ll3/d$o;Ll3/d$o;)V

    .line 77
    .line 78
    .line 79
    return-object p0

    .line 80
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 81
    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    const-string v2, "Bad rect() clip definition: "

    .line 85
    .line 86
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    throw v0

    .line 100
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 101
    .line 102
    const-string v0, "Invalid clip attribute shape. Only rect() is supported."

    .line 103
    .line 104
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p0
.end method

.method public static P(Ljava/lang/String;)Ll3/d$e;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/16 v1, 0x23

    .line 7
    .line 8
    const/4 v2, 0x4

    .line 9
    const/16 v3, 0x10

    .line 10
    .line 11
    if-ne v0, v1, :cond_2

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x7

    .line 18
    const/4 v4, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    new-instance v0, Ll3/d$e;

    .line 22
    .line 23
    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-direct {v0, v1}, Ll3/d$e;-><init>(I)V

    .line 32
    .line 33
    .line 34
    return-object v0

    .line 35
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-ne v0, v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {p0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0, v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    and-int/lit16 v1, v0, 0xf00

    .line 50
    .line 51
    and-int/lit16 v3, v0, 0xf0

    .line 52
    .line 53
    and-int/lit8 v0, v0, 0xf

    .line 54
    .line 55
    new-instance v4, Ll3/d$e;

    .line 56
    .line 57
    shl-int/lit8 v5, v1, 0x10

    .line 58
    .line 59
    shl-int/lit8 v1, v1, 0xc

    .line 60
    .line 61
    or-int/2addr v1, v5

    .line 62
    shl-int/lit8 v5, v3, 0x8

    .line 63
    .line 64
    or-int/2addr v1, v5

    .line 65
    shl-int/lit8 v2, v3, 0x4

    .line 66
    .line 67
    or-int/2addr v1, v2

    .line 68
    shl-int/lit8 v2, v0, 0x4

    .line 69
    .line 70
    or-int/2addr v1, v2

    .line 71
    or-int/2addr v0, v1

    .line 72
    invoke-direct {v4, v0}, Ll3/d$e;-><init>(I)V

    .line 73
    .line 74
    .line 75
    return-object v4

    .line 76
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 77
    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v2, "Bad hex colour value: "

    .line 81
    .line 82
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v0, v1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 96
    :catch_0
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 97
    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string v2, "Bad colour value: "

    .line 101
    .line 102
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    throw v0

    .line 116
    :cond_2
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 117
    .line 118
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    const-string v1, "rgb("

    .line 123
    .line 124
    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    new-instance v0, Ll3/h$b;

    .line 131
    .line 132
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    invoke-direct {v0, v1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 140
    .line 141
    .line 142
    invoke-static {v0}, Ll3/h;->Q(Ll3/h$b;)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 147
    .line 148
    .line 149
    invoke-static {v0}, Ll3/h;->Q(Ll3/h$b;)I

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 154
    .line 155
    .line 156
    invoke-static {v0}, Ll3/h;->Q(Ll3/h$b;)I

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 161
    .line 162
    .line 163
    const/16 v5, 0x29

    .line 164
    .line 165
    invoke-virtual {v0, v5}, Ll3/h$b;->c(C)Z

    .line 166
    .line 167
    .line 168
    move-result v0

    .line 169
    if-eqz v0, :cond_3

    .line 170
    .line 171
    new-instance p0, Ll3/d$e;

    .line 172
    .line 173
    shl-int/lit8 v0, v1, 0x10

    .line 174
    .line 175
    shl-int/lit8 v1, v2, 0x8

    .line 176
    .line 177
    or-int/2addr v0, v1

    .line 178
    or-int/2addr v0, v4

    .line 179
    invoke-direct {p0, v0}, Ll3/d$e;-><init>(I)V

    .line 180
    .line 181
    .line 182
    return-object p0

    .line 183
    :cond_3
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 184
    .line 185
    new-instance v1, Ljava/lang/StringBuilder;

    .line 186
    .line 187
    const-string v2, "Bad rgb() colour value: "

    .line 188
    .line 189
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    .line 194
    .line 195
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object p0

    .line 199
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    throw v0

    .line 203
    :cond_4
    invoke-static {p0}, Ll3/h;->R(Ljava/lang/String;)Ll3/d$e;

    .line 204
    .line 205
    .line 206
    move-result-object p0

    .line 207
    return-object p0
.end method

.method public static Q(Ll3/h$b;)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ll3/h$b;->m()Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x25

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Ll3/h$b;->c(C)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    const/4 v1, 0x0

    .line 16
    const/16 v2, 0xff

    .line 17
    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    const/16 p0, 0x64

    .line 21
    .line 22
    if-gez v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    if-le v0, p0, :cond_1

    .line 27
    .line 28
    const/16 v0, 0x64

    .line 29
    .line 30
    :cond_1
    :goto_0
    mul-int/lit16 v0, v0, 0xff

    .line 31
    .line 32
    div-int/2addr v0, p0

    .line 33
    return v0

    .line 34
    :cond_2
    if-gez v0, :cond_3

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_3
    if-le v0, v2, :cond_4

    .line 39
    .line 40
    const/16 v0, 0xff

    .line 41
    .line 42
    :cond_4
    :goto_1
    return v0
.end method

.method public static R(Ljava/lang/String;)Ll3/d$e;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    sget-object v0, Ll3/h;->C1:Ljava/util/HashMap;

    .line 2
    .line 3
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 4
    .line 5
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance p0, Ll3/d$e;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-direct {p0, v0}, Ll3/d$e;-><init>(I)V

    .line 24
    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_0
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 28
    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v2, "Invalid colour keyword: "

    .line 32
    .line 33
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public static S(Ljava/lang/String;)Ll3/d$N;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "none"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    const-string v0, "currentColor"

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-static {}, Ll3/d$f;->a()Ll3/d$f;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_1
    invoke-static {p0}, Ll3/h;->P(Ljava/lang/String;)Ll3/d$e;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method

.method public static T(Ljava/lang/String;)Ll3/d$D$a;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "nonzero"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$a;->a:Ll3/d$D$a;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "evenodd"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$a;->b:Ll3/d$D$a;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Invalid fill-rule property: "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static U(Ljava/lang/String;)F
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    :try_start_0
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 8
    .line 9
    .line 10
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return p0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lorg/xml/sax/SAXException;

    .line 14
    .line 15
    new-instance v2, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v3, "Invalid float value: "

    .line 18
    .line 19
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-direct {v1, p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 30
    .line 31
    .line 32
    throw v1

    .line 33
    :cond_0
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 34
    .line 35
    const-string v0, "Invalid float value (empty string)"

    .line 36
    .line 37
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw p0
.end method

.method public static V(Ll3/d$D;Ljava/lang/String;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const/16 v1, 0x7c

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "|caption|icon|menu|message-box|small-caption|status-bar|"

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v1, -0x1

    .line 29
    if-eq v0, v1, :cond_0

    .line 30
    .line 31
    return-void

    .line 32
    :cond_0
    new-instance v0, Ll3/h$b;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    move-object v1, p1

    .line 39
    move-object v2, v1

    .line 40
    :goto_0
    const/16 v3, 0x2f

    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ll3/h$b;->q(C)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 47
    .line 48
    .line 49
    if-eqz v4, :cond_a

    .line 50
    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    const-string v5, "normal"

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    if-nez p1, :cond_3

    .line 66
    .line 67
    sget-object p1, Ll3/h;->T1:Ljava/util/HashMap;

    .line 68
    .line 69
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    check-cast p1, Ljava/lang/Integer;

    .line 74
    .line 75
    if-eqz p1, :cond_3

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    if-nez v1, :cond_4

    .line 79
    .line 80
    sget-object v1, Ll3/h;->V1:Ljava/util/HashMap;

    .line 81
    .line 82
    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    check-cast v1, Ll3/d$D$b;

    .line 87
    .line 88
    if-eqz v1, :cond_4

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_4
    if-nez v2, :cond_5

    .line 92
    .line 93
    const-string v2, "small-caps"

    .line 94
    .line 95
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v2

    .line 99
    if-eqz v2, :cond_5

    .line 100
    .line 101
    move-object v2, v4

    .line 102
    goto :goto_0

    .line 103
    :cond_5
    :goto_1
    invoke-static {v4}, Ll3/h;->X(Ljava/lang/String;)Ll3/d$o;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v0, v3}, Ll3/h$b;->c(C)Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    if-eqz v3, :cond_6

    .line 121
    .line 122
    invoke-static {v3}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 126
    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 130
    .line 131
    const-string p1, "Invalid font style attribute: missing line-height"

    .line 132
    .line 133
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    throw p0

    .line 137
    :cond_7
    :goto_2
    invoke-virtual {v0}, Ll3/h$b;->t()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-static {v0}, Ll3/h;->W(Ljava/lang/String;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    iput-object v0, p0, Ll3/d$D;->o:Ljava/util/List;

    .line 146
    .line 147
    iput-object v2, p0, Ll3/d$D;->p:Ll3/d$o;

    .line 148
    .line 149
    if-nez p1, :cond_8

    .line 150
    .line 151
    const/16 p1, 0x190

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    :goto_3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iput-object p1, p0, Ll3/d$D;->q:Ljava/lang/Integer;

    .line 163
    .line 164
    if-nez v1, :cond_9

    .line 165
    .line 166
    sget-object v1, Ll3/d$D$b;->a:Ll3/d$D$b;

    .line 167
    .line 168
    :cond_9
    iput-object v1, p0, Ll3/d$D;->r:Ll3/d$D$b;

    .line 169
    .line 170
    iget-wide v0, p0, Ll3/d$D;->a:J

    .line 171
    .line 172
    const-wide/32 v2, 0x1e000

    .line 173
    .line 174
    .line 175
    or-long/2addr v0, v2

    .line 176
    iput-wide v0, p0, Ll3/d$D;->a:J

    .line 177
    .line 178
    return-void

    .line 179
    :cond_a
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 180
    .line 181
    const-string p1, "Invalid font style attribute: missing font size and family"

    .line 182
    .line 183
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    throw p0
.end method

.method public static W(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->o()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    const/16 v1, 0x2c

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ll3/h$b;->q(C)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :cond_1
    if-nez v1, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    if-nez p0, :cond_3

    .line 23
    .line 24
    new-instance p0, Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 27
    .line 28
    .line 29
    :cond_3
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_0

    .line 40
    .line 41
    :goto_0
    return-object p0
.end method

.method public static X(Ljava/lang/String;)Ll3/d$o;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    sget-object v0, Ll3/h;->I1:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ll3/d$o;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-static {p0}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public static Y(Ljava/lang/String;)Ll3/d$D$b;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    sget-object v0, Ll3/h;->V1:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ll3/d$D$b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "Invalid font-style property: "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public static Z(Ljava/lang/String;)Ljava/lang/Integer;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    sget-object v0, Ll3/h;->T1:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Integer;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 13
    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    const-string v2, "Invalid font-weight property: "

    .line 17
    .line 18
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public static synthetic a()[I
    .locals 3

    .line 1
    sget-object v0, Ll3/h;->h2:[I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Ll3/h$a;->values()[Ll3/h$a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    array-length v0, v0

    .line 11
    new-array v0, v0, [I

    .line 12
    .line 13
    :try_start_0
    sget-object v1, Ll3/h$a;->a:Ll3/h$a;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    :catch_0
    :try_start_1
    sget-object v1, Ll3/h$a;->jb:Ll3/h$a;

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/16 v2, 0x5c

    .line 29
    .line 30
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 31
    .line 32
    :catch_1
    :try_start_2
    sget-object v1, Ll3/h$a;->b:Ll3/h$a;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x2

    .line 39
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 40
    .line 41
    :catch_2
    :try_start_3
    sget-object v1, Ll3/h$a;->d:Ll3/h$a;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x4

    .line 48
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 49
    .line 50
    :catch_3
    :try_start_4
    sget-object v1, Ll3/h$a;->c:Ll3/h$a;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    const/4 v2, 0x3

    .line 57
    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 58
    .line 59
    :catch_4
    :try_start_5
    sget-object v1, Ll3/h$a;->e:Ll3/h$a;

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    const/4 v2, 0x5

    .line 66
    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 67
    .line 68
    :catch_5
    :try_start_6
    sget-object v1, Ll3/h$a;->f:Ll3/h$a;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    const/4 v2, 0x6

    .line 75
    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 76
    .line 77
    :catch_6
    :try_start_7
    sget-object v1, Ll3/h$a;->g:Ll3/h$a;

    .line 78
    .line 79
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    const/4 v2, 0x7

    .line 84
    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 85
    .line 86
    :catch_7
    :try_start_8
    sget-object v1, Ll3/h$a;->h:Ll3/h$a;

    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    const/16 v2, 0x8

    .line 93
    .line 94
    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 95
    .line 96
    :catch_8
    :try_start_9
    sget-object v1, Ll3/h$a;->n:Ll3/h$a;

    .line 97
    .line 98
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    const/16 v2, 0xe

    .line 103
    .line 104
    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 105
    .line 106
    :catch_9
    :try_start_a
    sget-object v1, Ll3/h$a;->i:Ll3/h$a;

    .line 107
    .line 108
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    const/16 v2, 0x9

    .line 113
    .line 114
    aput v2, v0, v1
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 115
    .line 116
    :catch_a
    :try_start_b
    sget-object v1, Ll3/h$a;->o:Ll3/h$a;

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    const/16 v2, 0xf

    .line 123
    .line 124
    aput v2, v0, v1
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 125
    .line 126
    :catch_b
    :try_start_c
    sget-object v1, Ll3/h$a;->j:Ll3/h$a;

    .line 127
    .line 128
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    const/16 v2, 0xa

    .line 133
    .line 134
    aput v2, v0, v1
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 135
    .line 136
    :catch_c
    :try_start_d
    sget-object v1, Ll3/h$a;->k:Ll3/h$a;

    .line 137
    .line 138
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    const/16 v2, 0xb

    .line 143
    .line 144
    aput v2, v0, v1
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 145
    .line 146
    :catch_d
    :try_start_e
    sget-object v1, Ll3/h$a;->p:Ll3/h$a;

    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    const/16 v2, 0x10

    .line 153
    .line 154
    aput v2, v0, v1
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 155
    .line 156
    :catch_e
    :try_start_f
    sget-object v1, Ll3/h$a;->r:Ll3/h$a;

    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    const/16 v2, 0x12

    .line 163
    .line 164
    aput v2, v0, v1
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 165
    .line 166
    :catch_f
    :try_start_10
    sget-object v1, Ll3/h$a;->q:Ll3/h$a;

    .line 167
    .line 168
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 169
    .line 170
    .line 171
    move-result v1

    .line 172
    const/16 v2, 0x11

    .line 173
    .line 174
    aput v2, v0, v1
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 175
    .line 176
    :catch_10
    :try_start_11
    sget-object v1, Ll3/h$a;->s:Ll3/h$a;

    .line 177
    .line 178
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    const/16 v2, 0x13

    .line 183
    .line 184
    aput v2, v0, v1
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 185
    .line 186
    :catch_11
    :try_start_12
    sget-object v1, Ll3/h$a;->t:Ll3/h$a;

    .line 187
    .line 188
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    const/16 v2, 0x14

    .line 193
    .line 194
    aput v2, v0, v1
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 195
    .line 196
    :catch_12
    :try_start_13
    sget-object v1, Ll3/h$a;->u:Ll3/h$a;

    .line 197
    .line 198
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    const/16 v2, 0x15

    .line 203
    .line 204
    aput v2, v0, v1
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 205
    .line 206
    :catch_13
    :try_start_14
    sget-object v1, Ll3/h$a;->w:Ll3/h$a;

    .line 207
    .line 208
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 209
    .line 210
    .line 211
    move-result v1

    .line 212
    const/16 v2, 0x17

    .line 213
    .line 214
    aput v2, v0, v1
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 215
    .line 216
    :catch_14
    :try_start_15
    sget-object v1, Ll3/h$a;->v:Ll3/h$a;

    .line 217
    .line 218
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    const/16 v2, 0x16

    .line 223
    .line 224
    aput v2, v0, v1
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 225
    .line 226
    :catch_15
    :try_start_16
    sget-object v1, Ll3/h$a;->l:Ll3/h$a;

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    const/16 v2, 0xc

    .line 233
    .line 234
    aput v2, v0, v1
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 235
    .line 236
    :catch_16
    :try_start_17
    sget-object v1, Ll3/h$a;->m:Ll3/h$a;

    .line 237
    .line 238
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 239
    .line 240
    .line 241
    move-result v1

    .line 242
    const/16 v2, 0xd

    .line 243
    .line 244
    aput v2, v0, v1
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 245
    .line 246
    :catch_17
    :try_start_18
    sget-object v1, Ll3/h$a;->x:Ll3/h$a;

    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 249
    .line 250
    .line 251
    move-result v1

    .line 252
    const/16 v2, 0x18

    .line 253
    .line 254
    aput v2, v0, v1
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 255
    .line 256
    :catch_18
    :try_start_19
    sget-object v1, Ll3/h$a;->y:Ll3/h$a;

    .line 257
    .line 258
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 259
    .line 260
    .line 261
    move-result v1

    .line 262
    const/16 v2, 0x19

    .line 263
    .line 264
    aput v2, v0, v1
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 265
    .line 266
    :catch_19
    :try_start_1a
    sget-object v1, Ll3/h$a;->z:Ll3/h$a;

    .line 267
    .line 268
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 269
    .line 270
    .line 271
    move-result v1

    .line 272
    const/16 v2, 0x1a

    .line 273
    .line 274
    aput v2, v0, v1
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 275
    .line 276
    :catch_1a
    :try_start_1b
    sget-object v1, Ll3/h$a;->C:Ll3/h$a;

    .line 277
    .line 278
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    const/16 v2, 0x1b

    .line 283
    .line 284
    aput v2, v0, v1
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 285
    .line 286
    :catch_1b
    :try_start_1c
    sget-object v1, Ll3/h$a;->D:Ll3/h$a;

    .line 287
    .line 288
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    const/16 v2, 0x1c

    .line 293
    .line 294
    aput v2, v0, v1
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 295
    .line 296
    :catch_1c
    :try_start_1d
    sget-object v1, Ll3/h$a;->E:Ll3/h$a;

    .line 297
    .line 298
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 299
    .line 300
    .line 301
    move-result v1

    .line 302
    const/16 v2, 0x1d

    .line 303
    .line 304
    aput v2, v0, v1
    :try_end_1d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1d .. :try_end_1d} :catch_1d

    .line 305
    .line 306
    :catch_1d
    :try_start_1e
    sget-object v1, Ll3/h$a;->L:Ll3/h$a;

    .line 307
    .line 308
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    const/16 v2, 0x21

    .line 313
    .line 314
    aput v2, v0, v1
    :try_end_1e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1e .. :try_end_1e} :catch_1e

    .line 315
    .line 316
    :catch_1e
    :try_start_1f
    sget-object v1, Ll3/h$a;->M:Ll3/h$a;

    .line 317
    .line 318
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 319
    .line 320
    .line 321
    move-result v1

    .line 322
    const/16 v2, 0x22

    .line 323
    .line 324
    aput v2, v0, v1
    :try_end_1f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1f .. :try_end_1f} :catch_1f

    .line 325
    .line 326
    :catch_1f
    :try_start_20
    sget-object v1, Ll3/h$a;->O:Ll3/h$a;

    .line 327
    .line 328
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    const/16 v2, 0x23

    .line 333
    .line 334
    aput v2, v0, v1
    :try_end_20
    .catch Ljava/lang/NoSuchFieldError; {:try_start_20 .. :try_end_20} :catch_20

    .line 335
    .line 336
    :catch_20
    :try_start_21
    sget-object v1, Ll3/h$a;->K:Ll3/h$a;

    .line 337
    .line 338
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    const/16 v2, 0x20

    .line 343
    .line 344
    aput v2, v0, v1
    :try_end_21
    .catch Ljava/lang/NoSuchFieldError; {:try_start_21 .. :try_end_21} :catch_21

    .line 345
    .line 346
    :catch_21
    :try_start_22
    sget-object v1, Ll3/h$a;->I:Ll3/h$a;

    .line 347
    .line 348
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 349
    .line 350
    .line 351
    move-result v1

    .line 352
    const/16 v2, 0x1f

    .line 353
    .line 354
    aput v2, v0, v1
    :try_end_22
    .catch Ljava/lang/NoSuchFieldError; {:try_start_22 .. :try_end_22} :catch_22

    .line 355
    .line 356
    :catch_22
    :try_start_23
    sget-object v1, Ll3/h$a;->H:Ll3/h$a;

    .line 357
    .line 358
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 359
    .line 360
    .line 361
    move-result v1

    .line 362
    const/16 v2, 0x1e

    .line 363
    .line 364
    aput v2, v0, v1
    :try_end_23
    .catch Ljava/lang/NoSuchFieldError; {:try_start_23 .. :try_end_23} :catch_23

    .line 365
    .line 366
    :catch_23
    :try_start_24
    sget-object v1, Ll3/h$a;->Q:Ll3/h$a;

    .line 367
    .line 368
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 369
    .line 370
    .line 371
    move-result v1

    .line 372
    const/16 v2, 0x24

    .line 373
    .line 374
    aput v2, v0, v1
    :try_end_24
    .catch Ljava/lang/NoSuchFieldError; {:try_start_24 .. :try_end_24} :catch_24

    .line 375
    .line 376
    :catch_24
    :try_start_25
    sget-object v1, Ll3/h$a;->T:Ll3/h$a;

    .line 377
    .line 378
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 379
    .line 380
    .line 381
    move-result v1

    .line 382
    const/16 v2, 0x25

    .line 383
    .line 384
    aput v2, v0, v1
    :try_end_25
    .catch Ljava/lang/NoSuchFieldError; {:try_start_25 .. :try_end_25} :catch_25

    .line 385
    .line 386
    :catch_25
    :try_start_26
    sget-object v1, Ll3/h$a;->X:Ll3/h$a;

    .line 387
    .line 388
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    const/16 v2, 0x26

    .line 393
    .line 394
    aput v2, v0, v1
    :try_end_26
    .catch Ljava/lang/NoSuchFieldError; {:try_start_26 .. :try_end_26} :catch_26

    .line 395
    .line 396
    :catch_26
    :try_start_27
    sget-object v1, Ll3/h$a;->Y:Ll3/h$a;

    .line 397
    .line 398
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 399
    .line 400
    .line 401
    move-result v1

    .line 402
    const/16 v2, 0x27

    .line 403
    .line 404
    aput v2, v0, v1
    :try_end_27
    .catch Ljava/lang/NoSuchFieldError; {:try_start_27 .. :try_end_27} :catch_27

    .line 405
    .line 406
    :catch_27
    :try_start_28
    sget-object v1, Ll3/h$a;->Z:Ll3/h$a;

    .line 407
    .line 408
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 409
    .line 410
    .line 411
    move-result v1

    .line 412
    const/16 v2, 0x28

    .line 413
    .line 414
    aput v2, v0, v1
    :try_end_28
    .catch Ljava/lang/NoSuchFieldError; {:try_start_28 .. :try_end_28} :catch_28

    .line 415
    .line 416
    :catch_28
    :try_start_29
    sget-object v1, Ll3/h$a;->k0:Ll3/h$a;

    .line 417
    .line 418
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 419
    .line 420
    .line 421
    move-result v1

    .line 422
    const/16 v2, 0x29

    .line 423
    .line 424
    aput v2, v0, v1
    :try_end_29
    .catch Ljava/lang/NoSuchFieldError; {:try_start_29 .. :try_end_29} :catch_29

    .line 425
    .line 426
    :catch_29
    :try_start_2a
    sget-object v1, Ll3/h$a;->b1:Ll3/h$a;

    .line 427
    .line 428
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 429
    .line 430
    .line 431
    move-result v1

    .line 432
    const/16 v2, 0x2a

    .line 433
    .line 434
    aput v2, v0, v1
    :try_end_2a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2a .. :try_end_2a} :catch_2a

    .line 435
    .line 436
    :catch_2a
    :try_start_2b
    sget-object v1, Ll3/h$a;->g1:Ll3/h$a;

    .line 437
    .line 438
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 439
    .line 440
    .line 441
    move-result v1

    .line 442
    const/16 v2, 0x2b

    .line 443
    .line 444
    aput v2, v0, v1
    :try_end_2b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2b .. :try_end_2b} :catch_2b

    .line 445
    .line 446
    :catch_2b
    :try_start_2c
    sget-object v1, Ll3/h$a;->h1:Ll3/h$a;

    .line 447
    .line 448
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    const/16 v2, 0x2c

    .line 453
    .line 454
    aput v2, v0, v1
    :try_end_2c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2c .. :try_end_2c} :catch_2c

    .line 455
    .line 456
    :catch_2c
    :try_start_2d
    sget-object v1, Ll3/h$a;->k1:Ll3/h$a;

    .line 457
    .line 458
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 459
    .line 460
    .line 461
    move-result v1

    .line 462
    const/16 v2, 0x2d

    .line 463
    .line 464
    aput v2, v0, v1
    :try_end_2d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2d .. :try_end_2d} :catch_2d

    .line 465
    .line 466
    :catch_2d
    :try_start_2e
    sget-object v1, Ll3/h$a;->p1:Ll3/h$a;

    .line 467
    .line 468
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 469
    .line 470
    .line 471
    move-result v1

    .line 472
    const/16 v2, 0x2e

    .line 473
    .line 474
    aput v2, v0, v1
    :try_end_2e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2e .. :try_end_2e} :catch_2e

    .line 475
    .line 476
    :catch_2e
    :try_start_2f
    sget-object v1, Ll3/h$a;->q1:Ll3/h$a;

    .line 477
    .line 478
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    const/16 v2, 0x2f

    .line 483
    .line 484
    aput v2, v0, v1
    :try_end_2f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2f .. :try_end_2f} :catch_2f

    .line 485
    .line 486
    :catch_2f
    :try_start_30
    sget-object v1, Ll3/h$a;->x1:Ll3/h$a;

    .line 487
    .line 488
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 489
    .line 490
    .line 491
    move-result v1

    .line 492
    const/16 v2, 0x30

    .line 493
    .line 494
    aput v2, v0, v1
    :try_end_30
    .catch Ljava/lang/NoSuchFieldError; {:try_start_30 .. :try_end_30} :catch_30

    .line 495
    .line 496
    :catch_30
    :try_start_31
    sget-object v1, Ll3/h$a;->y1:Ll3/h$a;

    .line 497
    .line 498
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    const/16 v2, 0x31

    .line 503
    .line 504
    aput v2, v0, v1
    :try_end_31
    .catch Ljava/lang/NoSuchFieldError; {:try_start_31 .. :try_end_31} :catch_31

    .line 505
    .line 506
    :catch_31
    :try_start_32
    sget-object v1, Ll3/h$a;->C1:Ll3/h$a;

    .line 507
    .line 508
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 509
    .line 510
    .line 511
    move-result v1

    .line 512
    const/16 v2, 0x32

    .line 513
    .line 514
    aput v2, v0, v1
    :try_end_32
    .catch Ljava/lang/NoSuchFieldError; {:try_start_32 .. :try_end_32} :catch_32

    .line 515
    .line 516
    :catch_32
    :try_start_33
    sget-object v1, Ll3/h$a;->I1:Ll3/h$a;

    .line 517
    .line 518
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 519
    .line 520
    .line 521
    move-result v1

    .line 522
    const/16 v2, 0x33

    .line 523
    .line 524
    aput v2, v0, v1
    :try_end_33
    .catch Ljava/lang/NoSuchFieldError; {:try_start_33 .. :try_end_33} :catch_33

    .line 525
    .line 526
    :catch_33
    :try_start_34
    sget-object v1, Ll3/h$a;->T1:Ll3/h$a;

    .line 527
    .line 528
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 529
    .line 530
    .line 531
    move-result v1

    .line 532
    const/16 v2, 0x34

    .line 533
    .line 534
    aput v2, v0, v1
    :try_end_34
    .catch Ljava/lang/NoSuchFieldError; {:try_start_34 .. :try_end_34} :catch_34

    .line 535
    .line 536
    :catch_34
    :try_start_35
    sget-object v1, Ll3/h$a;->b2:Ll3/h$a;

    .line 537
    .line 538
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 539
    .line 540
    .line 541
    move-result v1

    .line 542
    const/16 v2, 0x36

    .line 543
    .line 544
    aput v2, v0, v1
    :try_end_35
    .catch Ljava/lang/NoSuchFieldError; {:try_start_35 .. :try_end_35} :catch_35

    .line 545
    .line 546
    :catch_35
    :try_start_36
    sget-object v1, Ll3/h$a;->V1:Ll3/h$a;

    .line 547
    .line 548
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 549
    .line 550
    .line 551
    move-result v1

    .line 552
    const/16 v2, 0x35

    .line 553
    .line 554
    aput v2, v0, v1
    :try_end_36
    .catch Ljava/lang/NoSuchFieldError; {:try_start_36 .. :try_end_36} :catch_36

    .line 555
    .line 556
    :catch_36
    :try_start_37
    sget-object v1, Ll3/h$a;->h2:Ll3/h$a;

    .line 557
    .line 558
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 559
    .line 560
    .line 561
    move-result v1

    .line 562
    const/16 v2, 0x38

    .line 563
    .line 564
    aput v2, v0, v1
    :try_end_37
    .catch Ljava/lang/NoSuchFieldError; {:try_start_37 .. :try_end_37} :catch_37

    .line 565
    .line 566
    :catch_37
    :try_start_38
    sget-object v1, Ll3/h$a;->g2:Ll3/h$a;

    .line 567
    .line 568
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 569
    .line 570
    .line 571
    move-result v1

    .line 572
    const/16 v2, 0x37

    .line 573
    .line 574
    aput v2, v0, v1
    :try_end_38
    .catch Ljava/lang/NoSuchFieldError; {:try_start_38 .. :try_end_38} :catch_38

    .line 575
    .line 576
    :catch_38
    :try_start_39
    sget-object v1, Ll3/h$a;->p2:Ll3/h$a;

    .line 577
    .line 578
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 579
    .line 580
    .line 581
    move-result v1

    .line 582
    const/16 v2, 0x39

    .line 583
    .line 584
    aput v2, v0, v1
    :try_end_39
    .catch Ljava/lang/NoSuchFieldError; {:try_start_39 .. :try_end_39} :catch_39

    .line 585
    .line 586
    :catch_39
    :try_start_3a
    sget-object v1, Ll3/h$a;->q2:Ll3/h$a;

    .line 587
    .line 588
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    const/16 v2, 0x3a

    .line 593
    .line 594
    aput v2, v0, v1
    :try_end_3a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3a .. :try_end_3a} :catch_3a

    .line 595
    .line 596
    :catch_3a
    :try_start_3b
    sget-object v1, Ll3/h$a;->x2:Ll3/h$a;

    .line 597
    .line 598
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    const/16 v2, 0x3b

    .line 603
    .line 604
    aput v2, v0, v1
    :try_end_3b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3b .. :try_end_3b} :catch_3b

    .line 605
    .line 606
    :catch_3b
    :try_start_3c
    sget-object v1, Ll3/h$a;->y2:Ll3/h$a;

    .line 607
    .line 608
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    const/16 v2, 0x3c

    .line 613
    .line 614
    aput v2, v0, v1
    :try_end_3c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3c .. :try_end_3c} :catch_3c

    .line 615
    .line 616
    :catch_3c
    :try_start_3d
    sget-object v1, Ll3/h$a;->C2:Ll3/h$a;

    .line 617
    .line 618
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 619
    .line 620
    .line 621
    move-result v1

    .line 622
    const/16 v2, 0x3d

    .line 623
    .line 624
    aput v2, v0, v1
    :try_end_3d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3d .. :try_end_3d} :catch_3d

    .line 625
    .line 626
    :catch_3d
    :try_start_3e
    sget-object v1, Ll3/h$a;->I2:Ll3/h$a;

    .line 627
    .line 628
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 629
    .line 630
    .line 631
    move-result v1

    .line 632
    const/16 v2, 0x3e

    .line 633
    .line 634
    aput v2, v0, v1
    :try_end_3e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3e .. :try_end_3e} :catch_3e

    .line 635
    .line 636
    :catch_3e
    :try_start_3f
    sget-object v1, Ll3/h$a;->V2:Ll3/h$a;

    .line 637
    .line 638
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 639
    .line 640
    .line 641
    move-result v1

    .line 642
    const/16 v2, 0x3f

    .line 643
    .line 644
    aput v2, v0, v1
    :try_end_3f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3f .. :try_end_3f} :catch_3f

    .line 645
    .line 646
    :catch_3f
    :try_start_40
    sget-object v1, Ll3/h$a;->h3:Ll3/h$a;

    .line 647
    .line 648
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 649
    .line 650
    .line 651
    move-result v1

    .line 652
    const/16 v2, 0x40

    .line 653
    .line 654
    aput v2, v0, v1
    :try_end_40
    .catch Ljava/lang/NoSuchFieldError; {:try_start_40 .. :try_end_40} :catch_40

    .line 655
    .line 656
    :catch_40
    :try_start_41
    sget-object v1, Ll3/h$a;->q3:Ll3/h$a;

    .line 657
    .line 658
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 659
    .line 660
    .line 661
    move-result v1

    .line 662
    const/16 v2, 0x41

    .line 663
    .line 664
    aput v2, v0, v1
    :try_end_41
    .catch Ljava/lang/NoSuchFieldError; {:try_start_41 .. :try_end_41} :catch_41

    .line 665
    .line 666
    :catch_41
    :try_start_42
    sget-object v1, Ll3/h$a;->V3:Ll3/h$a;

    .line 667
    .line 668
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    const/16 v2, 0x42

    .line 673
    .line 674
    aput v2, v0, v1
    :try_end_42
    .catch Ljava/lang/NoSuchFieldError; {:try_start_42 .. :try_end_42} :catch_42

    .line 675
    .line 676
    :catch_42
    :try_start_43
    sget-object v1, Ll3/h$a;->b4:Ll3/h$a;

    .line 677
    .line 678
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 679
    .line 680
    .line 681
    move-result v1

    .line 682
    const/16 v2, 0x43

    .line 683
    .line 684
    aput v2, v0, v1
    :try_end_43
    .catch Ljava/lang/NoSuchFieldError; {:try_start_43 .. :try_end_43} :catch_43

    .line 685
    .line 686
    :catch_43
    :try_start_44
    sget-object v1, Ll3/h$a;->h4:Ll3/h$a;

    .line 687
    .line 688
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 689
    .line 690
    .line 691
    move-result v1

    .line 692
    const/16 v2, 0x44

    .line 693
    .line 694
    aput v2, v0, v1
    :try_end_44
    .catch Ljava/lang/NoSuchFieldError; {:try_start_44 .. :try_end_44} :catch_44

    .line 695
    .line 696
    :catch_44
    :try_start_45
    sget-object v1, Ll3/h$a;->I4:Ll3/h$a;

    .line 697
    .line 698
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 699
    .line 700
    .line 701
    move-result v1

    .line 702
    const/16 v2, 0x45

    .line 703
    .line 704
    aput v2, v0, v1
    :try_end_45
    .catch Ljava/lang/NoSuchFieldError; {:try_start_45 .. :try_end_45} :catch_45

    .line 705
    .line 706
    :catch_45
    :try_start_46
    sget-object v1, Ll3/h$a;->R4:Ll3/h$a;

    .line 707
    .line 708
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 709
    .line 710
    .line 711
    move-result v1

    .line 712
    const/16 v2, 0x46

    .line 713
    .line 714
    aput v2, v0, v1
    :try_end_46
    .catch Ljava/lang/NoSuchFieldError; {:try_start_46 .. :try_end_46} :catch_46

    .line 715
    .line 716
    :catch_46
    :try_start_47
    sget-object v1, Ll3/h$a;->h5:Ll3/h$a;

    .line 717
    .line 718
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 719
    .line 720
    .line 721
    move-result v1

    .line 722
    const/16 v2, 0x47

    .line 723
    .line 724
    aput v2, v0, v1
    :try_end_47
    .catch Ljava/lang/NoSuchFieldError; {:try_start_47 .. :try_end_47} :catch_47

    .line 725
    .line 726
    :catch_47
    :try_start_48
    sget-object v1, Ll3/h$a;->h6:Ll3/h$a;

    .line 727
    .line 728
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 729
    .line 730
    .line 731
    move-result v1

    .line 732
    const/16 v2, 0x48

    .line 733
    .line 734
    aput v2, v0, v1
    :try_end_48
    .catch Ljava/lang/NoSuchFieldError; {:try_start_48 .. :try_end_48} :catch_48

    .line 735
    .line 736
    :catch_48
    :try_start_49
    sget-object v1, Ll3/h$a;->R8:Ll3/h$a;

    .line 737
    .line 738
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 739
    .line 740
    .line 741
    move-result v1

    .line 742
    const/16 v2, 0x49

    .line 743
    .line 744
    aput v2, v0, v1
    :try_end_49
    .catch Ljava/lang/NoSuchFieldError; {:try_start_49 .. :try_end_49} :catch_49

    .line 745
    .line 746
    :catch_49
    :try_start_4a
    sget-object v1, Ll3/h$a;->ba:Ll3/h$a;

    .line 747
    .line 748
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 749
    .line 750
    .line 751
    move-result v1

    .line 752
    const/16 v2, 0x4a

    .line 753
    .line 754
    aput v2, v0, v1
    :try_end_4a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4a .. :try_end_4a} :catch_4a

    .line 755
    .line 756
    :catch_4a
    :try_start_4b
    sget-object v1, Ll3/h$a;->Sa:Ll3/h$a;

    .line 757
    .line 758
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 759
    .line 760
    .line 761
    move-result v1

    .line 762
    const/16 v2, 0x4b

    .line 763
    .line 764
    aput v2, v0, v1
    :try_end_4b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4b .. :try_end_4b} :catch_4b

    .line 765
    .line 766
    :catch_4b
    :try_start_4c
    sget-object v1, Ll3/h$a;->Ta:Ll3/h$a;

    .line 767
    .line 768
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 769
    .line 770
    .line 771
    move-result v1

    .line 772
    const/16 v2, 0x4c

    .line 773
    .line 774
    aput v2, v0, v1
    :try_end_4c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4c .. :try_end_4c} :catch_4c

    .line 775
    .line 776
    :catch_4c
    :try_start_4d
    sget-object v1, Ll3/h$a;->Ua:Ll3/h$a;

    .line 777
    .line 778
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 779
    .line 780
    .line 781
    move-result v1

    .line 782
    const/16 v2, 0x4d

    .line 783
    .line 784
    aput v2, v0, v1
    :try_end_4d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4d .. :try_end_4d} :catch_4d

    .line 785
    .line 786
    :catch_4d
    :try_start_4e
    sget-object v1, Ll3/h$a;->Va:Ll3/h$a;

    .line 787
    .line 788
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 789
    .line 790
    .line 791
    move-result v1

    .line 792
    const/16 v2, 0x4e

    .line 793
    .line 794
    aput v2, v0, v1
    :try_end_4e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4e .. :try_end_4e} :catch_4e

    .line 795
    .line 796
    :catch_4e
    :try_start_4f
    sget-object v1, Ll3/h$a;->Wa:Ll3/h$a;

    .line 797
    .line 798
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 799
    .line 800
    .line 801
    move-result v1

    .line 802
    const/16 v2, 0x4f

    .line 803
    .line 804
    aput v2, v0, v1
    :try_end_4f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4f .. :try_end_4f} :catch_4f

    .line 805
    .line 806
    :catch_4f
    :try_start_50
    sget-object v1, Ll3/h$a;->Xa:Ll3/h$a;

    .line 807
    .line 808
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 809
    .line 810
    .line 811
    move-result v1

    .line 812
    const/16 v2, 0x50

    .line 813
    .line 814
    aput v2, v0, v1
    :try_end_50
    .catch Ljava/lang/NoSuchFieldError; {:try_start_50 .. :try_end_50} :catch_50

    .line 815
    .line 816
    :catch_50
    :try_start_51
    sget-object v1, Ll3/h$a;->Ya:Ll3/h$a;

    .line 817
    .line 818
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 819
    .line 820
    .line 821
    move-result v1

    .line 822
    const/16 v2, 0x51

    .line 823
    .line 824
    aput v2, v0, v1
    :try_end_51
    .catch Ljava/lang/NoSuchFieldError; {:try_start_51 .. :try_end_51} :catch_51

    .line 825
    .line 826
    :catch_51
    :try_start_52
    sget-object v1, Ll3/h$a;->gb:Ll3/h$a;

    .line 827
    .line 828
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 829
    .line 830
    .line 831
    move-result v1

    .line 832
    const/16 v2, 0x59

    .line 833
    .line 834
    aput v2, v0, v1
    :try_end_52
    .catch Ljava/lang/NoSuchFieldError; {:try_start_52 .. :try_end_52} :catch_52

    .line 835
    .line 836
    :catch_52
    :try_start_53
    sget-object v1, Ll3/h$a;->hb:Ll3/h$a;

    .line 837
    .line 838
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    const/16 v2, 0x5a

    .line 843
    .line 844
    aput v2, v0, v1
    :try_end_53
    .catch Ljava/lang/NoSuchFieldError; {:try_start_53 .. :try_end_53} :catch_53

    .line 845
    .line 846
    :catch_53
    :try_start_54
    sget-object v1, Ll3/h$a;->ib:Ll3/h$a;

    .line 847
    .line 848
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 849
    .line 850
    .line 851
    move-result v1

    .line 852
    const/16 v2, 0x5b

    .line 853
    .line 854
    aput v2, v0, v1
    :try_end_54
    .catch Ljava/lang/NoSuchFieldError; {:try_start_54 .. :try_end_54} :catch_54

    .line 855
    .line 856
    :catch_54
    :try_start_55
    sget-object v1, Ll3/h$a;->Za:Ll3/h$a;

    .line 857
    .line 858
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 859
    .line 860
    .line 861
    move-result v1

    .line 862
    const/16 v2, 0x52

    .line 863
    .line 864
    aput v2, v0, v1
    :try_end_55
    .catch Ljava/lang/NoSuchFieldError; {:try_start_55 .. :try_end_55} :catch_55

    .line 865
    .line 866
    :catch_55
    :try_start_56
    sget-object v1, Ll3/h$a;->ab:Ll3/h$a;

    .line 867
    .line 868
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 869
    .line 870
    .line 871
    move-result v1

    .line 872
    const/16 v2, 0x53

    .line 873
    .line 874
    aput v2, v0, v1
    :try_end_56
    .catch Ljava/lang/NoSuchFieldError; {:try_start_56 .. :try_end_56} :catch_56

    .line 875
    .line 876
    :catch_56
    :try_start_57
    sget-object v1, Ll3/h$a;->cb:Ll3/h$a;

    .line 877
    .line 878
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 879
    .line 880
    .line 881
    move-result v1

    .line 882
    const/16 v2, 0x55

    .line 883
    .line 884
    aput v2, v0, v1
    :try_end_57
    .catch Ljava/lang/NoSuchFieldError; {:try_start_57 .. :try_end_57} :catch_57

    .line 885
    .line 886
    :catch_57
    :try_start_58
    sget-object v1, Ll3/h$a;->eb:Ll3/h$a;

    .line 887
    .line 888
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 889
    .line 890
    .line 891
    move-result v1

    .line 892
    const/16 v2, 0x57

    .line 893
    .line 894
    aput v2, v0, v1
    :try_end_58
    .catch Ljava/lang/NoSuchFieldError; {:try_start_58 .. :try_end_58} :catch_58

    .line 895
    .line 896
    :catch_58
    :try_start_59
    sget-object v1, Ll3/h$a;->bb:Ll3/h$a;

    .line 897
    .line 898
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 899
    .line 900
    .line 901
    move-result v1

    .line 902
    const/16 v2, 0x54

    .line 903
    .line 904
    aput v2, v0, v1
    :try_end_59
    .catch Ljava/lang/NoSuchFieldError; {:try_start_59 .. :try_end_59} :catch_59

    .line 905
    .line 906
    :catch_59
    :try_start_5a
    sget-object v1, Ll3/h$a;->db:Ll3/h$a;

    .line 907
    .line 908
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 909
    .line 910
    .line 911
    move-result v1

    .line 912
    const/16 v2, 0x56

    .line 913
    .line 914
    aput v2, v0, v1
    :try_end_5a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5a .. :try_end_5a} :catch_5a

    .line 915
    .line 916
    :catch_5a
    :try_start_5b
    sget-object v1, Ll3/h$a;->fb:Ll3/h$a;

    .line 917
    .line 918
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 919
    .line 920
    .line 921
    move-result v1

    .line 922
    const/16 v2, 0x58

    .line 923
    .line 924
    aput v2, v0, v1
    :try_end_5b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5b .. :try_end_5b} :catch_5b

    .line 925
    .line 926
    :catch_5b
    sput-object v0, Ll3/h;->h2:[I

    .line 927
    .line 928
    return-object v0
.end method

.method public static a0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "none"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    const-string v0, "url("

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    const-string v0, ")"

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    add-int/lit8 p1, p1, -0x1

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    invoke-virtual {p0, v0, p1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_1
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v1, "Bad "

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string p1, " attribute. Expected \"none\" or \"url()\" format"

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0
.end method

.method public static c0(Ljava/lang/String;)Ll3/d$o;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    sget-object v1, Ll3/d$c0;->a:Ll3/d$c0;

    .line 12
    .line 13
    add-int/lit8 v2, v0, -0x1

    .line 14
    .line 15
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/16 v3, 0x25

    .line 20
    .line 21
    if-ne v2, v3, :cond_0

    .line 22
    .line 23
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    sget-object v1, Ll3/d$c0;->i:Ll3/d$c0;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    if-le v0, v3, :cond_1

    .line 30
    .line 31
    invoke-static {v2}, Ljava/lang/Character;->isLetter(C)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    add-int/lit8 v2, v0, -0x2

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-static {v2}, Ljava/lang/Character;->isLetter(C)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    add-int/lit8 v0, v0, -0x2

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :try_start_0
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-static {v1}, Ll3/d$c0;->valueOf(Ljava/lang/String;)Ll3/d$c0;

    .line 62
    .line 63
    .line 64
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    goto :goto_0

    .line 66
    :catch_0
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 67
    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    .line 69
    .line 70
    const-string v2, "Invalid length unit specifier: "

    .line 71
    .line 72
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 87
    :try_start_1
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    new-instance v2, Ll3/d$o;

    .line 96
    .line 97
    invoke-direct {v2, v0, v1}, Ll3/d$o;-><init>(FLl3/d$c0;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 98
    .line 99
    .line 100
    return-object v2

    .line 101
    :catch_1
    move-exception v0

    .line 102
    new-instance v1, Lorg/xml/sax/SAXException;

    .line 103
    .line 104
    new-instance v2, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v3, "Invalid length value: "

    .line 107
    .line 108
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    invoke-direct {v1, p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 119
    .line 120
    .line 121
    throw v1

    .line 122
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 123
    .line 124
    const-string v0, "Invalid length value (empty string)"

    .line 125
    .line 126
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    throw p0
.end method

.method public static d0(Ljava/lang/String;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ll3/d$o;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ll3/h$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ll3/h$b;->x()V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-virtual {v1}, Ll3/h$b;->e()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    invoke-virtual {v1}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_2

    .line 33
    .line 34
    invoke-virtual {v1}, Ll3/h$b;->r()Ll3/d$c0;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-nez v2, :cond_1

    .line 39
    .line 40
    sget-object v2, Ll3/d$c0;->a:Ll3/d$c0;

    .line 41
    .line 42
    :cond_1
    new-instance v3, Ll3/d$o;

    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-direct {v3, p0, v2}, Ll3/d$o;-><init>(FLl3/d$c0;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ll3/h$b;->w()Z

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 59
    .line 60
    new-instance v0, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    const-string v2, "Invalid length list value: "

    .line 63
    .line 64
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1}, Ll3/h$b;->b()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0

    .line 82
    :cond_3
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 83
    .line 84
    const-string v0, "Invalid length list (empty string)"

    .line 85
    .line 86
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p0
.end method

.method public static e0(Ll3/h$b;)Ll3/d$o;
    .locals 1

    .line 1
    const-string v0, "auto"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ll3/h$b;->d(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance p0, Ll3/d$o;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-direct {p0, v0}, Ll3/d$o;-><init>(F)V

    .line 13
    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Ll3/h$b;->n()Ll3/d$o;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method public static f0(Ljava/lang/String;)F
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-static {p0}, Ll3/h;->U(Ljava/lang/String;)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x0

    .line 6
    cmpg-float v1, p0, v0

    .line 7
    .line 8
    if-gez v1, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpl-float v1, p0, v0

    .line 15
    .line 16
    if-lez v1, :cond_1

    .line 17
    .line 18
    const/high16 p0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    :cond_1
    :goto_0
    return p0
.end method

.method public static g0(Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "visible"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    const-string v0, "auto"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const-string v0, "hidden"

    .line 19
    .line 20
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    const-string v0, "scroll"

    .line 27
    .line 28
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 36
    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "Invalid toverflow property: "

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw v0

    .line 55
    :cond_2
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_3
    :goto_1
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 59
    .line 60
    return-object p0
.end method

.method public static h0(Ljava/lang/String;Ljava/lang/String;)Ll3/d$N;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "url("

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    const-string v0, ")"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, -0x1

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x4

    .line 19
    invoke-virtual {p0, p1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-lez v0, :cond_0

    .line 42
    .line 43
    invoke-static {p0}, Ll3/h;->S(Ljava/lang/String;)Ll3/d$N;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 p0, 0x0

    .line 49
    :goto_0
    new-instance v0, Ll3/d$t;

    .line 50
    .line 51
    invoke-direct {v0, p1, p0}, Ll3/d$t;-><init>(Ljava/lang/String;Ll3/d$N;)V

    .line 52
    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_1
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 56
    .line 57
    new-instance v0, Ljava/lang/StringBuilder;

    .line 58
    .line 59
    const-string v1, "Bad "

    .line 60
    .line 61
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string p1, " attribute. Unterminated url() reference"

    .line 68
    .line 69
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    throw p0

    .line 80
    :cond_2
    invoke-static {p0}, Ll3/h;->S(Ljava/lang/String;)Ll3/d$N;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method

.method public static i0(Ljava/lang/String;)Ll3/d$v;
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v9, Ll3/d$v;

    .line 9
    .line 10
    invoke-direct {v9}, Ll3/d$v;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    return-object v9

    .line 20
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->i()Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    const/16 v2, 0x4d

    .line 29
    .line 30
    const/16 v10, 0x6d

    .line 31
    .line 32
    if-eq v1, v2, :cond_1

    .line 33
    .line 34
    if-eq v1, v10, :cond_1

    .line 35
    .line 36
    return-object v9

    .line 37
    :cond_1
    const/4 v11, 0x0

    .line 38
    move v12, v1

    .line 39
    const/4 v1, 0x0

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v13, 0x0

    .line 44
    const/4 v14, 0x0

    .line 45
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 46
    .line 47
    .line 48
    const/16 v5, 0x6c

    .line 49
    .line 50
    const/high16 v6, 0x40000000    # 2.0f

    .line 51
    .line 52
    const-string v7, " path segment"

    .line 53
    .line 54
    const-string v8, "Bad path coords for "

    .line 55
    .line 56
    const-string v15, "SVGParser"

    .line 57
    .line 58
    sparse-switch v12, :sswitch_data_0

    .line 59
    .line 60
    .line 61
    return-object v9

    .line 62
    :sswitch_0
    invoke-virtual {v9}, Ll3/d$v;->close()V

    .line 63
    .line 64
    .line 65
    move v1, v13

    .line 66
    move v2, v1

    .line 67
    move v3, v14

    .line 68
    :goto_1
    move v4, v3

    .line 69
    goto/16 :goto_4

    .line 70
    .line 71
    :sswitch_1
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    if-nez v4, :cond_3

    .line 76
    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .line 94
    .line 95
    return-object v9

    .line 96
    :cond_3
    const/16 v5, 0x76

    .line 97
    .line 98
    if-ne v12, v5, :cond_4

    .line 99
    .line 100
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    add-float/2addr v4, v3

    .line 105
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    :cond_4
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 110
    .line 111
    .line 112
    move-result v3

    .line 113
    invoke-virtual {v9, v1, v3}, Ll3/d$v;->e(FF)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    goto :goto_1

    .line 121
    :sswitch_2
    mul-float v5, v1, v6

    .line 122
    .line 123
    sub-float v2, v5, v2

    .line 124
    .line 125
    mul-float v6, v6, v3

    .line 126
    .line 127
    sub-float v4, v6, v4

    .line 128
    .line 129
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    if-nez v6, :cond_5

    .line 141
    .line 142
    new-instance v0, Ljava/lang/StringBuilder;

    .line 143
    .line 144
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 158
    .line 159
    .line 160
    return-object v9

    .line 161
    :cond_5
    const/16 v7, 0x74

    .line 162
    .line 163
    if-ne v12, v7, :cond_6

    .line 164
    .line 165
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 166
    .line 167
    .line 168
    move-result v5

    .line 169
    add-float/2addr v5, v1

    .line 170
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    add-float/2addr v1, v3

    .line 179
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    :cond_6
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    invoke-virtual {v9, v2, v4, v1, v3}, Ll3/d$v;->a(FFFF)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    goto/16 :goto_4

    .line 203
    .line 204
    :sswitch_3
    mul-float v5, v1, v6

    .line 205
    .line 206
    sub-float v2, v5, v2

    .line 207
    .line 208
    mul-float v6, v6, v3

    .line 209
    .line 210
    sub-float v4, v6, v4

    .line 211
    .line 212
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 220
    .line 221
    .line 222
    move-result-object v6

    .line 223
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 224
    .line 225
    .line 226
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 227
    .line 228
    .line 229
    move-result-object v16

    .line 230
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 234
    .line 235
    .line 236
    move-result-object v17

    .line 237
    if-nez v17, :cond_7

    .line 238
    .line 239
    new-instance v0, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v0

    .line 254
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    return-object v9

    .line 258
    :cond_7
    const/16 v7, 0x73

    .line 259
    .line 260
    if-ne v12, v7, :cond_8

    .line 261
    .line 262
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 263
    .line 264
    .line 265
    move-result v7

    .line 266
    add-float/2addr v7, v1

    .line 267
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 268
    .line 269
    .line 270
    move-result-object v16

    .line 271
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 272
    .line 273
    .line 274
    move-result v7

    .line 275
    add-float/2addr v7, v3

    .line 276
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 277
    .line 278
    .line 279
    move-result-object v17

    .line 280
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 281
    .line 282
    .line 283
    move-result v5

    .line 284
    add-float/2addr v5, v1

    .line 285
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 286
    .line 287
    .line 288
    move-result-object v5

    .line 289
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    add-float/2addr v1, v3

    .line 294
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 295
    .line 296
    .line 297
    move-result-object v6

    .line 298
    :cond_8
    move-object v8, v5

    .line 299
    move-object v15, v6

    .line 300
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 301
    .line 302
    .line 303
    move-result v5

    .line 304
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 305
    .line 306
    .line 307
    move-result v6

    .line 308
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 309
    .line 310
    .line 311
    move-result v7

    .line 312
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 313
    .line 314
    .line 315
    move-result v18

    .line 316
    move-object v1, v9

    .line 317
    move v3, v4

    .line 318
    move v4, v5

    .line 319
    move v5, v6

    .line 320
    move v6, v7

    .line 321
    move/from16 v7, v18

    .line 322
    .line 323
    invoke-virtual/range {v1 .. v7}, Ll3/d$v;->c(FFFFFF)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 327
    .line 328
    .line 329
    move-result v2

    .line 330
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 331
    .line 332
    .line 333
    move-result v4

    .line 334
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 339
    .line 340
    .line 341
    move-result v3

    .line 342
    goto/16 :goto_4

    .line 343
    .line 344
    :sswitch_4
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 356
    .line 357
    .line 358
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 359
    .line 360
    .line 361
    move-result-object v5

    .line 362
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 363
    .line 364
    .line 365
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 366
    .line 367
    .line 368
    move-result-object v6

    .line 369
    if-nez v6, :cond_9

    .line 370
    .line 371
    new-instance v0, Ljava/lang/StringBuilder;

    .line 372
    .line 373
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v0

    .line 386
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 387
    .line 388
    .line 389
    return-object v9

    .line 390
    :cond_9
    const/16 v7, 0x71

    .line 391
    .line 392
    if-ne v12, v7, :cond_a

    .line 393
    .line 394
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 395
    .line 396
    .line 397
    move-result v5

    .line 398
    add-float/2addr v5, v1

    .line 399
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 404
    .line 405
    .line 406
    move-result v6

    .line 407
    add-float/2addr v6, v3

    .line 408
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 409
    .line 410
    .line 411
    move-result-object v6

    .line 412
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 413
    .line 414
    .line 415
    move-result v2

    .line 416
    add-float/2addr v2, v1

    .line 417
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 422
    .line 423
    .line 424
    move-result v1

    .line 425
    add-float/2addr v1, v3

    .line 426
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 427
    .line 428
    .line 429
    move-result-object v4

    .line 430
    :cond_a
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 435
    .line 436
    .line 437
    move-result v3

    .line 438
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 439
    .line 440
    .line 441
    move-result v7

    .line 442
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 443
    .line 444
    .line 445
    move-result v8

    .line 446
    invoke-virtual {v9, v1, v3, v7, v8}, Ll3/d$v;->a(FFFF)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 454
    .line 455
    .line 456
    move-result v4

    .line 457
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 462
    .line 463
    .line 464
    move-result v3

    .line 465
    goto/16 :goto_4

    .line 466
    .line 467
    :sswitch_5
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 472
    .line 473
    .line 474
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 475
    .line 476
    .line 477
    move-result-object v4

    .line 478
    if-nez v4, :cond_b

    .line 479
    .line 480
    new-instance v0, Ljava/lang/StringBuilder;

    .line 481
    .line 482
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 483
    .line 484
    .line 485
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 486
    .line 487
    .line 488
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 489
    .line 490
    .line 491
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v0

    .line 495
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 496
    .line 497
    .line 498
    return-object v9

    .line 499
    :cond_b
    if-ne v12, v10, :cond_c

    .line 500
    .line 501
    invoke-virtual {v9}, Ll3/d$v;->g()Z

    .line 502
    .line 503
    .line 504
    move-result v6

    .line 505
    if-nez v6, :cond_c

    .line 506
    .line 507
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 508
    .line 509
    .line 510
    move-result v2

    .line 511
    add-float/2addr v2, v1

    .line 512
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 513
    .line 514
    .line 515
    move-result-object v2

    .line 516
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 517
    .line 518
    .line 519
    move-result v1

    .line 520
    add-float/2addr v1, v3

    .line 521
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 522
    .line 523
    .line 524
    move-result-object v4

    .line 525
    :cond_c
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 526
    .line 527
    .line 528
    move-result v1

    .line 529
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 530
    .line 531
    .line 532
    move-result v3

    .line 533
    invoke-virtual {v9, v1, v3}, Ll3/d$v;->b(FF)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 537
    .line 538
    .line 539
    move-result v1

    .line 540
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 541
    .line 542
    .line 543
    move-result v3

    .line 544
    if-ne v12, v10, :cond_d

    .line 545
    .line 546
    goto :goto_2

    .line 547
    :cond_d
    const/16 v5, 0x4c

    .line 548
    .line 549
    :goto_2
    move v2, v1

    .line 550
    move v13, v2

    .line 551
    move v4, v3

    .line 552
    move v14, v4

    .line 553
    move v12, v5

    .line 554
    goto/16 :goto_4

    .line 555
    .line 556
    :sswitch_6
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 557
    .line 558
    .line 559
    move-result-object v2

    .line 560
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 564
    .line 565
    .line 566
    move-result-object v4

    .line 567
    if-nez v4, :cond_e

    .line 568
    .line 569
    new-instance v0, Ljava/lang/StringBuilder;

    .line 570
    .line 571
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 572
    .line 573
    .line 574
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 578
    .line 579
    .line 580
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 585
    .line 586
    .line 587
    return-object v9

    .line 588
    :cond_e
    if-ne v12, v5, :cond_f

    .line 589
    .line 590
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 591
    .line 592
    .line 593
    move-result v2

    .line 594
    add-float/2addr v2, v1

    .line 595
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 596
    .line 597
    .line 598
    move-result-object v2

    .line 599
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 600
    .line 601
    .line 602
    move-result v1

    .line 603
    add-float/2addr v1, v3

    .line 604
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 605
    .line 606
    .line 607
    move-result-object v4

    .line 608
    :cond_f
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 609
    .line 610
    .line 611
    move-result v1

    .line 612
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 613
    .line 614
    .line 615
    move-result v3

    .line 616
    invoke-virtual {v9, v1, v3}, Ll3/d$v;->e(FF)V

    .line 617
    .line 618
    .line 619
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 620
    .line 621
    .line 622
    move-result v1

    .line 623
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 624
    .line 625
    .line 626
    move-result v3

    .line 627
    :goto_3
    move v2, v1

    .line 628
    goto/16 :goto_1

    .line 629
    .line 630
    :sswitch_7
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 631
    .line 632
    .line 633
    move-result-object v2

    .line 634
    if-nez v2, :cond_10

    .line 635
    .line 636
    new-instance v0, Ljava/lang/StringBuilder;

    .line 637
    .line 638
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 642
    .line 643
    .line 644
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 648
    .line 649
    .line 650
    move-result-object v0

    .line 651
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 652
    .line 653
    .line 654
    return-object v9

    .line 655
    :cond_10
    const/16 v5, 0x68

    .line 656
    .line 657
    if-ne v12, v5, :cond_11

    .line 658
    .line 659
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 660
    .line 661
    .line 662
    move-result v2

    .line 663
    add-float/2addr v2, v1

    .line 664
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 665
    .line 666
    .line 667
    move-result-object v2

    .line 668
    :cond_11
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 669
    .line 670
    .line 671
    move-result v1

    .line 672
    invoke-virtual {v9, v1, v3}, Ll3/d$v;->e(FF)V

    .line 673
    .line 674
    .line 675
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 676
    .line 677
    .line 678
    move-result v1

    .line 679
    move v2, v1

    .line 680
    goto/16 :goto_4

    .line 681
    .line 682
    :sswitch_8
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 683
    .line 684
    .line 685
    move-result-object v2

    .line 686
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 687
    .line 688
    .line 689
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 690
    .line 691
    .line 692
    move-result-object v4

    .line 693
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 694
    .line 695
    .line 696
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 697
    .line 698
    .line 699
    move-result-object v5

    .line 700
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 701
    .line 702
    .line 703
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 704
    .line 705
    .line 706
    move-result-object v6

    .line 707
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 708
    .line 709
    .line 710
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 711
    .line 712
    .line 713
    move-result-object v16

    .line 714
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 715
    .line 716
    .line 717
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 718
    .line 719
    .line 720
    move-result-object v17

    .line 721
    if-nez v17, :cond_12

    .line 722
    .line 723
    new-instance v0, Ljava/lang/StringBuilder;

    .line 724
    .line 725
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 729
    .line 730
    .line 731
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 732
    .line 733
    .line 734
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 735
    .line 736
    .line 737
    move-result-object v0

    .line 738
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 739
    .line 740
    .line 741
    return-object v9

    .line 742
    :cond_12
    const/16 v7, 0x63

    .line 743
    .line 744
    if-ne v12, v7, :cond_13

    .line 745
    .line 746
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 747
    .line 748
    .line 749
    move-result v7

    .line 750
    add-float/2addr v7, v1

    .line 751
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 752
    .line 753
    .line 754
    move-result-object v16

    .line 755
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 756
    .line 757
    .line 758
    move-result v7

    .line 759
    add-float/2addr v7, v3

    .line 760
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 761
    .line 762
    .line 763
    move-result-object v17

    .line 764
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 765
    .line 766
    .line 767
    move-result v2

    .line 768
    add-float/2addr v2, v1

    .line 769
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 774
    .line 775
    .line 776
    move-result v4

    .line 777
    add-float/2addr v4, v3

    .line 778
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 779
    .line 780
    .line 781
    move-result-object v4

    .line 782
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 783
    .line 784
    .line 785
    move-result v5

    .line 786
    add-float/2addr v5, v1

    .line 787
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 788
    .line 789
    .line 790
    move-result-object v5

    .line 791
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 792
    .line 793
    .line 794
    move-result v1

    .line 795
    add-float/2addr v1, v3

    .line 796
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 797
    .line 798
    .line 799
    move-result-object v6

    .line 800
    :cond_13
    move-object v8, v5

    .line 801
    move-object v15, v6

    .line 802
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 803
    .line 804
    .line 805
    move-result v2

    .line 806
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 807
    .line 808
    .line 809
    move-result v3

    .line 810
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 811
    .line 812
    .line 813
    move-result v4

    .line 814
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 815
    .line 816
    .line 817
    move-result v5

    .line 818
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 819
    .line 820
    .line 821
    move-result v6

    .line 822
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 823
    .line 824
    .line 825
    move-result v7

    .line 826
    move-object v1, v9

    .line 827
    invoke-virtual/range {v1 .. v7}, Ll3/d$v;->c(FFFFFF)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 831
    .line 832
    .line 833
    move-result v2

    .line 834
    invoke-virtual {v15}, Ljava/lang/Float;->floatValue()F

    .line 835
    .line 836
    .line 837
    move-result v4

    .line 838
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Float;->floatValue()F

    .line 839
    .line 840
    .line 841
    move-result v1

    .line 842
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 843
    .line 844
    .line 845
    move-result v3

    .line 846
    goto/16 :goto_4

    .line 847
    .line 848
    :sswitch_9
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 849
    .line 850
    .line 851
    move-result-object v2

    .line 852
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 853
    .line 854
    .line 855
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 856
    .line 857
    .line 858
    move-result-object v4

    .line 859
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 860
    .line 861
    .line 862
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 863
    .line 864
    .line 865
    move-result-object v5

    .line 866
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 867
    .line 868
    .line 869
    invoke-virtual {v0}, Ll3/h$b;->j()Ljava/lang/Boolean;

    .line 870
    .line 871
    .line 872
    move-result-object v6

    .line 873
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 874
    .line 875
    .line 876
    invoke-virtual {v0}, Ll3/h$b;->j()Ljava/lang/Boolean;

    .line 877
    .line 878
    .line 879
    move-result-object v16

    .line 880
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 881
    .line 882
    .line 883
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 884
    .line 885
    .line 886
    move-result-object v17

    .line 887
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 888
    .line 889
    .line 890
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 891
    .line 892
    .line 893
    move-result-object v18

    .line 894
    if-eqz v18, :cond_17

    .line 895
    .line 896
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 897
    .line 898
    .line 899
    move-result v19

    .line 900
    cmpg-float v19, v19, v11

    .line 901
    .line 902
    if-ltz v19, :cond_17

    .line 903
    .line 904
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 905
    .line 906
    .line 907
    move-result v19

    .line 908
    cmpg-float v19, v19, v11

    .line 909
    .line 910
    if-gez v19, :cond_14

    .line 911
    .line 912
    goto :goto_5

    .line 913
    :cond_14
    const/16 v7, 0x61

    .line 914
    .line 915
    if-ne v12, v7, :cond_15

    .line 916
    .line 917
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 918
    .line 919
    .line 920
    move-result v7

    .line 921
    add-float/2addr v7, v1

    .line 922
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 923
    .line 924
    .line 925
    move-result-object v17

    .line 926
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Float;->floatValue()F

    .line 927
    .line 928
    .line 929
    move-result v1

    .line 930
    add-float/2addr v1, v3

    .line 931
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 932
    .line 933
    .line 934
    move-result-object v18

    .line 935
    :cond_15
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 936
    .line 937
    .line 938
    move-result v2

    .line 939
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 940
    .line 941
    .line 942
    move-result v3

    .line 943
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 944
    .line 945
    .line 946
    move-result v4

    .line 947
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 948
    .line 949
    .line 950
    move-result v5

    .line 951
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    .line 952
    .line 953
    .line 954
    move-result v6

    .line 955
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 956
    .line 957
    .line 958
    move-result v7

    .line 959
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Float;->floatValue()F

    .line 960
    .line 961
    .line 962
    move-result v8

    .line 963
    move-object v1, v9

    .line 964
    invoke-virtual/range {v1 .. v8}, Ll3/d$v;->d(FFFZZFF)V

    .line 965
    .line 966
    .line 967
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Float;->floatValue()F

    .line 968
    .line 969
    .line 970
    move-result v1

    .line 971
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Float;->floatValue()F

    .line 972
    .line 973
    .line 974
    move-result v3

    .line 975
    goto/16 :goto_3

    .line 976
    .line 977
    :goto_4
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 978
    .line 979
    .line 980
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 981
    .line 982
    .line 983
    move-result v5

    .line 984
    if-eqz v5, :cond_16

    .line 985
    .line 986
    return-object v9

    .line 987
    :cond_16
    invoke-virtual {v0}, Ll3/h$b;->f()Z

    .line 988
    .line 989
    .line 990
    move-result v5

    .line 991
    if-eqz v5, :cond_2

    .line 992
    .line 993
    invoke-virtual {v0}, Ll3/h$b;->i()Ljava/lang/Integer;

    .line 994
    .line 995
    .line 996
    move-result-object v5

    .line 997
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 998
    .line 999
    .line 1000
    move-result v12

    .line 1001
    goto/16 :goto_0

    .line 1002
    .line 1003
    :cond_17
    :goto_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1004
    .line 1005
    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1006
    .line 1007
    .line 1008
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1012
    .line 1013
    .line 1014
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1015
    .line 1016
    .line 1017
    move-result-object v0

    .line 1018
    invoke-static {v15, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 1019
    .line 1020
    .line 1021
    return-object v9

    .line 1022
    nop

    .line 1023
    :sswitch_data_0
    .sparse-switch
        0x41 -> :sswitch_9
        0x43 -> :sswitch_8
        0x48 -> :sswitch_7
        0x4c -> :sswitch_6
        0x4d -> :sswitch_5
        0x51 -> :sswitch_4
        0x53 -> :sswitch_3
        0x54 -> :sswitch_2
        0x56 -> :sswitch_1
        0x5a -> :sswitch_0
        0x61 -> :sswitch_9
        0x63 -> :sswitch_8
        0x68 -> :sswitch_7
        0x6c -> :sswitch_6
        0x6d -> :sswitch_5
        0x71 -> :sswitch_4
        0x73 -> :sswitch_3
        0x74 -> :sswitch_2
        0x76 -> :sswitch_1
        0x7a -> :sswitch_0
    .end sparse-switch
.end method

.method public static j0(Ll3/d$O;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "defer"

    .line 14
    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    :cond_0
    sget-object v2, Ll3/h;->b2:Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Ll3/c$a;

    .line 35
    .line 36
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    const-string v2, "meet"

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    sget-object p1, Ll3/c$b;->a:Ll3/c$b;

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    const-string v2, "slice"

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    sget-object p1, Ll3/c$b;->b:Ll3/c$b;

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 72
    .line 73
    new-instance v0, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    const-string v1, "Invalid preserveAspectRatio definition: "

    .line 76
    .line 77
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-direct {p0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p0

    .line 91
    :cond_3
    const/4 p1, 0x0

    .line 92
    :goto_0
    new-instance v0, Ll3/c;

    .line 93
    .line 94
    invoke-direct {v0, v1, p1}, Ll3/c;-><init>(Ll3/c$a;Ll3/c$b;)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, Ll3/d$O;->o:Ll3/c;

    .line 98
    .line 99
    return-void
.end method

.method public static k0(Ljava/lang/String;)Ljava/util/Set;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "http://www.w3.org/TR/SVG11/feature#"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 29
    .line 30
    const/16 v2, 0x23

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v1, "UNSUPPORTED"

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :goto_1
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 46
    .line 47
    .line 48
    goto :goto_0
.end method

.method public static l0(Ljava/lang/String;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 26
    .line 27
    .line 28
    goto :goto_0
.end method

.method public static m0(Ljava/lang/String;)[Ll3/d$o;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    return-object v2

    .line 17
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->n()Ll3/d$o;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    return-object v2

    .line 24
    :cond_1
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    const-string v4, "Invalid stroke-dasharray. Dash segemnts cannot be negative: "

    .line 29
    .line 30
    if-nez v3, :cond_6

    .line 31
    .line 32
    invoke-virtual {v1}, Ll3/d$o;->b()F

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    new-instance v5, Ljava/util/ArrayList;

    .line 37
    .line 38
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    cmpl-float p0, v3, p0

    .line 52
    .line 53
    if-nez p0, :cond_2

    .line 54
    .line 55
    return-object v2

    .line 56
    :cond_2
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    new-array p0, p0, [Ll3/d$o;

    .line 61
    .line 62
    invoke-interface {v5, p0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, [Ll3/d$o;

    .line 67
    .line 68
    return-object p0

    .line 69
    :cond_3
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0}, Ll3/h$b;->n()Ll3/d$o;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 79
    .line 80
    .line 81
    move-result v6

    .line 82
    if-nez v6, :cond_4

    .line 83
    .line 84
    invoke-interface {v5, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1}, Ll3/d$o;->b()F

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    add-float/2addr v3, v1

    .line 92
    goto :goto_0

    .line 93
    :cond_4
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 94
    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    throw v0

    .line 111
    :cond_5
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 112
    .line 113
    new-instance v1, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v2, "Invalid stroke-dasharray. Non-Length content found: "

    .line 116
    .line 117
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v0

    .line 131
    :cond_6
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    throw v0
.end method

.method public static n0(Ljava/lang/String;)Ll3/d$D$c;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "butt"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$c;->a:Ll3/d$D$c;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "round"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$c;->b:Ll3/d$D$c;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    const-string v0, "square"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p0, Ll3/d$D$c;->c:Ll3/d$D$c;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v2, "Invalid stroke-linecap property: "

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0
.end method

.method public static o0(Ljava/lang/String;)Ll3/d$D$d;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "miter"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$d;->a:Ll3/d$D$d;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "round"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$d;->b:Ll3/d$D$d;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    const-string v0, "bevel"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p0, Ll3/d$D$d;->c:Ll3/d$D$d;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v2, "Invalid stroke-linejoin property: "

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0
.end method

.method public static p0(Ll3/d$K;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    const-string v1, "/\\*.*?\\*/"

    .line 4
    .line 5
    const-string v2, ""

    .line 6
    .line 7
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    :goto_0
    const/16 p1, 0x3a

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ll3/h$b;->q(C)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ll3/h$b;->c(C)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 31
    .line 32
    .line 33
    const/16 p1, 0x3b

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ll3/h$b;->q(C)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-nez v2, :cond_2

    .line 40
    .line 41
    :goto_1
    return-void

    .line 42
    :cond_2
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_3

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Ll3/h$b;->c(C)Z

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    :cond_3
    iget-object p1, p0, Ll3/d$K;->f:Ll3/d$D;

    .line 58
    .line 59
    if-nez p1, :cond_4

    .line 60
    .line 61
    new-instance p1, Ll3/d$D;

    .line 62
    .line 63
    invoke-direct {p1}, Ll3/d$D;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Ll3/d$K;->f:Ll3/d$D;

    .line 67
    .line 68
    :cond_4
    iget-object p1, p0, Ll3/d$K;->f:Ll3/d$D;

    .line 69
    .line 70
    invoke-static {p1, v1, v2}, Ll3/h;->B0(Ll3/d$D;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 74
    .line 75
    .line 76
    goto :goto_0
.end method

.method public static q0(Ljava/lang/String;)Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/HashSet;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    .line 9
    .line 10
    .line 11
    :goto_0
    invoke-virtual {v0}, Ll3/h$b;->e()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-virtual {v0}, Ll3/h$b;->p()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/16 v2, 0x2d

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, -0x1

    .line 29
    if-eq v2, v3, :cond_1

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    invoke-virtual {v1, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    :cond_1
    new-instance v2, Ljava/util/Locale;

    .line 37
    .line 38
    const-string v3, ""

    .line 39
    .line 40
    invoke-direct {v2, v1, v3, v3}, Ljava/util/Locale;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {p0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 51
    .line 52
    .line 53
    goto :goto_0
.end method

.method public static r0(Ljava/lang/String;)Ll3/d$D$e;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "start"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$e;->a:Ll3/d$D$e;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "middle"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$e;->b:Ll3/d$D$e;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    const-string v0, "end"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p0, Ll3/d$D$e;->c:Ll3/d$D$e;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v2, "Invalid text-anchor property: "

    .line 39
    .line 40
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw v0
.end method

.method public static s0(Ljava/lang/String;)Ll3/d$D$f;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "none"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$f;->a:Ll3/d$D$f;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "underline"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$f;->b:Ll3/d$D$f;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    const-string v0, "overline"

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    sget-object p0, Ll3/d$D$f;->c:Ll3/d$D$f;

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    const-string v0, "line-through"

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    sget-object p0, Ll3/d$D$f;->d:Ll3/d$D$f;

    .line 43
    .line 44
    return-object p0

    .line 45
    :cond_3
    const-string v0, "blink"

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    sget-object p0, Ll3/d$D$f;->e:Ll3/d$D$f;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_4
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 57
    .line 58
    new-instance v1, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v2, "Invalid text-decoration property: "

    .line 61
    .line 62
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw v0
.end method

.method public static t0(Ljava/lang/String;)Ll3/d$D$g;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "ltr"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$g;->a:Ll3/d$D$g;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "rtl"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$g;->b:Ll3/d$D$g;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Invalid direction property: "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static v0(Ljava/lang/String;)Ll3/d$D$h;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const-string v0, "none"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Ll3/d$D$h;->a:Ll3/d$D$h;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const-string v0, "non-scaling-stroke"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object p0, Ll3/d$D$h;->b:Ll3/d$D$h;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 24
    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v2, "Invalid vector-effect property: "

    .line 28
    .line 29
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-direct {v0, p0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0
.end method

.method public static w0(Ljava/lang/String;)Ll3/d$a;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/h$b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Ll3/h$b;->x()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v0}, Ll3/h$b;->w()Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const/4 v4, 0x0

    .line 47
    cmpg-float v3, v3, v4

    .line 48
    .line 49
    if-ltz v3, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    cmpg-float v3, v3, v4

    .line 56
    .line 57
    if-ltz v3, :cond_0

    .line 58
    .line 59
    new-instance v3, Ll3/d$a;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-direct {v3, p0, v1, v2, v0}, Ll3/d$a;-><init>(FFFF)V

    .line 78
    .line 79
    .line 80
    return-object v3

    .line 81
    :cond_0
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 82
    .line 83
    const-string v0, "Invalid viewBox. height cannot be negative"

    .line 84
    .line 85
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_1
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 90
    .line 91
    const-string v0, "Invalid viewBox. width cannot be negative"

    .line 92
    .line 93
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_2
    new-instance p0, Lorg/xml/sax/SAXException;

    .line 98
    .line 99
    const-string v0, "Invalid viewBox definition - should have four numbers"

    .line 100
    .line 101
    invoke-direct {p0, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p0
.end method


# virtual methods
.method public final A(Ll3/d$x;Lorg/xml/sax/Attributes;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_8

    .line 38
    .line 39
    const/16 v3, 0x1b

    .line 40
    .line 41
    if-eq v2, v3, :cond_6

    .line 42
    .line 43
    const-string v3, "userSpaceOnUse"

    .line 44
    .line 45
    const-string v4, "objectBoundingBox"

    .line 46
    .line 47
    packed-switch v2, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    packed-switch v2, :pswitch_data_1

    .line 51
    .line 52
    .line 53
    goto/16 :goto_1

    .line 54
    .line 55
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p1, Ll3/d$x;->u:Ll3/d$o;

    .line 60
    .line 61
    goto/16 :goto_1

    .line 62
    .line 63
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iput-object v1, p1, Ll3/d$x;->t:Ll3/d$o;

    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    iput-object v1, p1, Ll3/d$x;->v:Ll3/d$o;

    .line 76
    .line 77
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 85
    .line 86
    const-string p2, "Invalid <pattern> element. width cannot be negative"

    .line 87
    .line 88
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :pswitch_3
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_2

    .line 97
    .line 98
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 99
    .line 100
    iput-object v1, p1, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_3

    .line 108
    .line 109
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 110
    .line 111
    iput-object v1, p1, Ll3/d$x;->q:Ljava/lang/Boolean;

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 115
    .line 116
    const-string p2, "Invalid value for attribute patternUnits"

    .line 117
    .line 118
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p1

    .line 122
    :pswitch_4
    invoke-virtual {p0, v1}, Ll3/h;->u0(Ljava/lang/String;)Landroid/graphics/Matrix;

    .line 123
    .line 124
    .line 125
    move-result-object v1

    .line 126
    iput-object v1, p1, Ll3/d$x;->s:Landroid/graphics/Matrix;

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :pswitch_5
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_4

    .line 134
    .line 135
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 136
    .line 137
    iput-object v1, p1, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_4
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_5

    .line 145
    .line 146
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 147
    .line 148
    iput-object v1, p1, Ll3/d$x;->r:Ljava/lang/Boolean;

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_5
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 152
    .line 153
    const-string p2, "Invalid value for attribute patternContentUnits"

    .line 154
    .line 155
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw p1

    .line 159
    :cond_6
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 160
    .line 161
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    if-nez v2, :cond_7

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_7
    iput-object v1, p1, Ll3/d$x;->x:Ljava/lang/String;

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_8
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    iput-object v1, p1, Ll3/d$x;->w:Ll3/d$o;

    .line 180
    .line 181
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    if-nez v1, :cond_9

    .line 186
    .line 187
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 188
    .line 189
    goto/16 :goto_0

    .line 190
    .line 191
    :cond_9
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 192
    .line 193
    const-string p2, "Invalid <pattern> element. height cannot be negative"

    .line 194
    .line 195
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 196
    .line 197
    .line 198
    throw p1

    .line 199
    :pswitch_data_0
    .packed-switch 0x2d
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    :pswitch_data_1
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final A0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<polyline>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$y;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$y;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "polyline"

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1, v1}, Ll3/h;->B(Ll3/d$y;Lorg/xml/sax/Attributes;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final B(Ll3/d$y;Lorg/xml/sax/Attributes;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-lt v1, v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v2}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Ll3/h$a;->x1:Ll3/h$a;

    .line 19
    .line 20
    if-ne v2, v3, :cond_5

    .line 21
    .line 22
    new-instance v2, Ll3/h$b;

    .line 23
    .line 24
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-direct {v2, v3}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance v3, Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 37
    .line 38
    .line 39
    :goto_1
    invoke-virtual {v2}, Ll3/h$b;->e()Z

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    if-eqz v4, :cond_2

    .line 44
    .line 45
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    new-array v2, v2, [F

    .line 50
    .line 51
    iput-object v2, p1, Ll3/d$y;->o:[F

    .line 52
    .line 53
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    const/4 v2, 0x0

    .line 58
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_1

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    check-cast v3, Ljava/lang/Float;

    .line 70
    .line 71
    iget-object v5, p1, Ll3/d$y;->o:[F

    .line 72
    .line 73
    add-int/lit8 v6, v2, 0x1

    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    aput v3, v5, v2

    .line 80
    .line 81
    move v2, v6

    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    const-string v5, "Invalid <"

    .line 88
    .line 89
    if-eqz v4, :cond_4

    .line 90
    .line 91
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    if-eqz v6, :cond_3

    .line 99
    .line 100
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 101
    .line 102
    .line 103
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 111
    .line 112
    new-instance p2, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {p2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    const-string p3, "> points attribute. There should be an even number of coordinates."

    .line 121
    .line 122
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    throw p1

    .line 133
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 134
    .line 135
    new-instance p2, Ljava/lang/StringBuilder;

    .line 136
    .line 137
    invoke-direct {p2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string p3, "> points attribute. Non-coordinate content found in list."

    .line 144
    .line 145
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object p2

    .line 152
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p1

    .line 156
    :cond_5
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 157
    .line 158
    goto/16 :goto_0
.end method

.method public final C(Ll3/d$P;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/4 v3, 0x7

    .line 36
    if-eq v2, v3, :cond_6

    .line 37
    .line 38
    const/16 v3, 0x8

    .line 39
    .line 40
    if-eq v2, v3, :cond_5

    .line 41
    .line 42
    const/16 v3, 0xc

    .line 43
    .line 44
    if-eq v2, v3, :cond_4

    .line 45
    .line 46
    const/16 v3, 0xd

    .line 47
    .line 48
    if-eq v2, v3, :cond_3

    .line 49
    .line 50
    const/16 v3, 0x32

    .line 51
    .line 52
    if-eq v2, v3, :cond_1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p1, Ll3/d$P;->o:Ll3/d$o;

    .line 60
    .line 61
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_2

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 69
    .line 70
    const-string p2, "Invalid <radialGradient> element. r cannot be negative"

    .line 71
    .line 72
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    throw p1

    .line 76
    :cond_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    iput-object v1, p1, Ll3/d$P;->q:Ll3/d$o;

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    iput-object v1, p1, Ll3/d$P;->p:Ll3/d$o;

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iput-object v1, p1, Ll3/d$P;->n:Ll3/d$o;

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_6
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    iput-object v1, p1, Ll3/d$P;->m:Ll3/d$o;

    .line 102
    .line 103
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 104
    .line 105
    goto :goto_0
.end method

.method public final C0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<radialGradient>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$P;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$P;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->t(Ll3/d$i;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->C(Ll3/d$P;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final D(Ll3/d$A;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_6

    .line 38
    .line 39
    const/16 v3, 0x39

    .line 40
    .line 41
    if-eq v2, v3, :cond_4

    .line 42
    .line 43
    const/16 v3, 0x3a

    .line 44
    .line 45
    if-eq v2, v3, :cond_2

    .line 46
    .line 47
    packed-switch v2, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput-object v1, p1, Ll3/d$A;->p:Ll3/d$o;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p1, Ll3/d$A;->o:Ll3/d$o;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p1, Ll3/d$A;->q:Ll3/d$o;

    .line 70
    .line 71
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 79
    .line 80
    const-string p2, "Invalid <rect> element. width cannot be negative"

    .line 81
    .line 82
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :cond_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    iput-object v1, p1, Ll3/d$A;->t:Ll3/d$o;

    .line 91
    .line 92
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_3

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 100
    .line 101
    const-string p2, "Invalid <rect> element. ry cannot be negative"

    .line 102
    .line 103
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p1

    .line 107
    :cond_4
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 108
    .line 109
    .line 110
    move-result-object v1

    .line 111
    iput-object v1, p1, Ll3/d$A;->s:Ll3/d$o;

    .line 112
    .line 113
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    if-nez v1, :cond_5

    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 121
    .line 122
    const-string p2, "Invalid <rect> element. rx cannot be negative"

    .line 123
    .line 124
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p1

    .line 128
    :cond_6
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    iput-object v1, p1, Ll3/d$A;->r:Ll3/d$o;

    .line 133
    .line 134
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_7

    .line 139
    .line 140
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 141
    .line 142
    goto/16 :goto_0

    .line 143
    .line 144
    :cond_7
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 145
    .line 146
    const-string p2, "Invalid <rect> element. height cannot be negative"

    .line 147
    .line 148
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p1

    .line 152
    nop

    .line 153
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final D0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<rect>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$A;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$A;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->D(Ll3/d$A;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final E(Ll3/d$E;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_3

    .line 38
    .line 39
    const/16 v3, 0x50

    .line 40
    .line 41
    if-eq v2, v3, :cond_2

    .line 42
    .line 43
    packed-switch v2, :pswitch_data_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p1, Ll3/d$E;->r:Ll3/d$o;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p1, Ll3/d$E;->q:Ll3/d$o;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p1, Ll3/d$E;->s:Ll3/d$o;

    .line 66
    .line 67
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 75
    .line 76
    const-string p2, "Invalid <svg> element. width cannot be negative"

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_2
    iput-object v1, p1, Ll3/d$E;->u:Ljava/lang/String;

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iput-object v1, p1, Ll3/d$E;->t:Ll3/d$o;

    .line 90
    .line 91
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-nez v1, :cond_4

    .line 96
    .line 97
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 101
    .line 102
    const-string p2, "Invalid <svg> element. height cannot be negative"

    .line 103
    .line 104
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    throw p1

    .line 108
    nop

    .line 109
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public E0([Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    array-length v1, p1

    .line 4
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput-object v0, p0, Ll3/h;->j:Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-static {v0, p1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final F(Ll3/d$C;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x28

    .line 36
    .line 37
    if-eq v2, v3, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {p0, v1}, Ll3/h;->b0(Ljava/lang/String;)Ljava/lang/Float;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iput-object v1, p1, Ll3/d$C;->h:Ljava/lang/Float;

    .line 45
    .line 46
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 47
    .line 48
    goto :goto_0
.end method

.method public final F0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<solidColor>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$B;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$B;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 33
    .line 34
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 41
    .line 42
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 43
    .line 44
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p1
.end method

.method public final G(Ll3/d$K;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    invoke-static {}, Ll3/h;->a()[I

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    aget v2, v2, v3

    .line 41
    .line 42
    const/4 v3, 0x1

    .line 43
    if-eq v2, v3, :cond_4

    .line 44
    .line 45
    const/16 v3, 0x49

    .line 46
    .line 47
    if-eq v2, v3, :cond_3

    .line 48
    .line 49
    iget-object v1, p1, Ll3/d$K;->e:Ll3/d$D;

    .line 50
    .line 51
    if-nez v1, :cond_2

    .line 52
    .line 53
    new-instance v1, Ll3/d$D;

    .line 54
    .line 55
    invoke-direct {v1}, Ll3/d$D;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v1, p1, Ll3/d$K;->e:Ll3/d$D;

    .line 59
    .line 60
    :cond_2
    iget-object v1, p1, Ll3/d$K;->e:Ll3/d$D;

    .line 61
    .line 62
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    invoke-static {v1, v2, v3}, Ll3/h;->B0(Ll3/d$D;Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-static {p1, v1}, Ll3/h;->p0(Ll3/d$K;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-static {v1}, Ll3/a;->f(Ljava/lang/String;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    iput-object v1, p1, Ll3/d$K;->g:Ljava/util/List;

    .line 87
    .line 88
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    goto :goto_0
.end method

.method public final G0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<stop>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    instance-of v0, v0, Ll3/d$i;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v0, Ll3/d$C;

    .line 18
    .line 19
    invoke-direct {v0}, Ll3/d$C;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 25
    .line 26
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 27
    .line 28
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, p1}, Ll3/h;->F(Ll3/d$C;Lorg/xml/sax/Attributes;)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 40
    .line 41
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 42
    .line 43
    .line 44
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. <stop> elements are only valid inside <linearGradiant> or <radialGradient> elements."

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 56
    .line 57
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 58
    .line 59
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    throw p1
.end method

.method public final H(Ll3/d$T;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1b

    .line 36
    .line 37
    if-eq v2, v3, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 41
    .line 42
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    iput-object v1, p1, Ll3/d$T;->o:Ljava/lang/String;

    .line 54
    .line 55
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 56
    .line 57
    goto :goto_0
.end method

.method public final H0(Lorg/xml/sax/Attributes;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v2, "<style>"

    .line 5
    .line 6
    invoke-virtual {p0, v2, v1}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v1, :cond_4

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    const-string v2, "all"

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    :goto_0
    invoke-interface {p1}, Lorg/xml/sax/Attributes;->getLength()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-lt v0, v4, :cond_1

    .line 22
    .line 23
    if-eqz v3, :cond_0

    .line 24
    .line 25
    sget-object p1, Ll3/a$e;->h:Ll3/a$e;

    .line 26
    .line 27
    invoke-static {v2, p1}, Ll3/a;->b(Ljava/lang/String;Ll3/a$e;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iput-boolean v1, p0, Ll3/h;->h:Z

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    iput-boolean v1, p0, Ll3/h;->c:Z

    .line 37
    .line 38
    iput v1, p0, Ll3/h;->d:I

    .line 39
    .line 40
    :goto_1
    return-void

    .line 41
    :cond_1
    invoke-interface {p1, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    invoke-static {}, Ll3/h;->a()[I

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-interface {p1, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v6

    .line 57
    invoke-static {v6}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    aget v5, v5, v6

    .line 66
    .line 67
    const/16 v6, 0x27

    .line 68
    .line 69
    if-eq v5, v6, :cond_3

    .line 70
    .line 71
    const/16 v6, 0x4e

    .line 72
    .line 73
    if-eq v5, v6, :cond_2

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_2
    const-string v3, "text/css"

    .line 77
    .line 78
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    goto :goto_2

    .line 83
    :cond_3
    move-object v2, v4

    .line 84
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 88
    .line 89
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 90
    .line 91
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    throw p1
.end method

.method public final I(Ll3/d$Y;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1b

    .line 36
    .line 37
    if-eq v2, v3, :cond_2

    .line 38
    .line 39
    const/16 v3, 0x3e

    .line 40
    .line 41
    if-eq v2, v3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p1, Ll3/d$Y;->p:Ll3/d$o;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 52
    .line 53
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-nez v2, :cond_3

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_3
    iput-object v1, p1, Ll3/d$Y;->o:Ljava/lang/String;

    .line 65
    .line 66
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 67
    .line 68
    goto :goto_0
.end method

.method public final I0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<svg>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Ll3/d$E;

    .line 10
    .line 11
    invoke-direct {v0}, Ll3/d$E;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 15
    .line 16
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 21
    .line 22
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0, p1}, Ll3/h;->M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v0, p1}, Ll3/h;->E(Ll3/d$E;Lorg/xml/sax/Attributes;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 38
    .line 39
    if-nez p1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->a:Ll3/d;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Ll3/d;->S(Ll3/d$E;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 51
    .line 52
    return-void
.end method

.method public final J(Ll3/d$Z;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0xa

    .line 36
    .line 37
    if-eq v2, v3, :cond_4

    .line 38
    .line 39
    const/16 v3, 0xb

    .line 40
    .line 41
    if-eq v2, v3, :cond_3

    .line 42
    .line 43
    const/16 v3, 0x53

    .line 44
    .line 45
    if-eq v2, v3, :cond_2

    .line 46
    .line 47
    const/16 v3, 0x54

    .line 48
    .line 49
    if-eq v2, v3, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-static {v1}, Ll3/h;->d0(Ljava/lang/String;)Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iput-object v1, p1, Ll3/d$Z;->p:Ljava/util/List;

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-static {v1}, Ll3/h;->d0(Ljava/lang/String;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iput-object v1, p1, Ll3/d$Z;->o:Ljava/util/List;

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-static {v1}, Ll3/h;->d0(Ljava/lang/String;)Ljava/util/List;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    iput-object v1, p1, Ll3/d$Z;->r:Ljava/util/List;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    invoke-static {v1}, Ll3/h;->d0(Ljava/lang/String;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iput-object v1, p1, Ll3/d$Z;->q:Ljava/util/List;

    .line 78
    .line 79
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    goto :goto_0
.end method

.method public final J0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<symbol>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$S;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$S;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final K(Ll3/d$m;Lorg/xml/sax/Attributes;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    sget-object v2, Ll3/h$a;->Ua:Ll3/h$a;

    .line 18
    .line 19
    if-ne v1, v2, :cond_1

    .line 20
    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {p0, v1}, Ll3/h;->u0(Ljava/lang/String;)Landroid/graphics/Matrix;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p1, v1}, Ll3/d$m;->k(Landroid/graphics/Matrix;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0
.end method

.method public final K0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<text>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$V;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$V;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->J(Ll3/d$Z;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final L(Ll3/d$d0;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_4

    .line 38
    .line 39
    const/16 v3, 0x1b

    .line 40
    .line 41
    if-eq v2, v3, :cond_2

    .line 42
    .line 43
    packed-switch v2, :pswitch_data_0

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p1, Ll3/d$d0;->r:Ll3/d$o;

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p1, Ll3/d$d0;->q:Ll3/d$o;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput-object v1, p1, Ll3/d$d0;->s:Ll3/d$o;

    .line 66
    .line 67
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 75
    .line 76
    const-string p2, "Invalid <use> element. width cannot be negative"

    .line 77
    .line 78
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1

    .line 82
    :cond_2
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 83
    .line 84
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v3

    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v2

    .line 92
    if-nez v2, :cond_3

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_3
    iput-object v1, p1, Ll3/d$d0;->p:Ljava/lang/String;

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, p1, Ll3/d$d0;->t:Ll3/d$o;

    .line 103
    .line 104
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 105
    .line 106
    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_5

    .line 109
    .line 110
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 114
    .line 115
    const-string p2, "Invalid <use> element. height cannot be negative"

    .line 116
    .line 117
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1

    .line 121
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final L0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<textPath>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    new-instance v0, Ll3/d$Y;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$Y;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->I(Ll3/d$Y;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    iget-object p1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 46
    .line 47
    instance-of v1, p1, Ll3/d$a0;

    .line 48
    .line 49
    if-eqz v1, :cond_0

    .line 50
    .line 51
    check-cast p1, Ll3/d$a0;

    .line 52
    .line 53
    invoke-virtual {v0, p1}, Ll3/d$Y;->g(Ll3/d$a0;)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    check-cast p1, Ll3/d$W;

    .line 58
    .line 59
    invoke-interface {p1}, Ll3/d$W;->e()Ll3/d$a0;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Ll3/d$Y;->g(Ll3/d$a0;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void

    .line 67
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 68
    .line 69
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 70
    .line 71
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public final M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x31

    .line 36
    .line 37
    if-eq v2, v3, :cond_2

    .line 38
    .line 39
    const/16 v3, 0x51

    .line 40
    .line 41
    if-eq v2, v3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {v1}, Ll3/h;->w0(Ljava/lang/String;)Ll3/d$a;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    iput-object v1, p1, Ll3/d$Q;->p:Ll3/d$a;

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-static {p1, v1}, Ll3/h;->j0(Ll3/d$O;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    goto :goto_0
.end method

.method public final M0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<tref>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    instance-of v0, v0, Ll3/d$X;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Ll3/d$T;

    .line 18
    .line 19
    invoke-direct {v0}, Ll3/d$T;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 25
    .line 26
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 27
    .line 28
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, p1}, Ll3/h;->H(Ll3/d$T;Lorg/xml/sax/Attributes;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 48
    .line 49
    instance-of v1, p1, Ll3/d$a0;

    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    check-cast p1, Ll3/d$a0;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Ll3/d$T;->g(Ll3/d$a0;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    check-cast p1, Ll3/d$W;

    .line 60
    .line 61
    invoke-interface {p1}, Ll3/d$W;->e()Ll3/d$a0;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0, p1}, Ll3/d$T;->g(Ll3/d$a0;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    return-void

    .line 69
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 70
    .line 71
    const-string v0, "Invalid document. <tref> elements are only valid inside <text> or <tspan> elements."

    .line 72
    .line 73
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw p1

    .line 77
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 78
    .line 79
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 80
    .line 81
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public final N(Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    new-instance v0, Ll3/a;

    .line 2
    .line 3
    sget-object v1, Ll3/a$e;->h:Ll3/a$e;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ll3/a;-><init>(Ll3/a$e;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ll3/a;->d(Ljava/lang/String;)Ll3/a$g;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v1, p1}, Ll3/d;->b(Ll3/a$g;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final N0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<tspan>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    instance-of v0, v0, Ll3/d$X;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    new-instance v0, Ll3/d$U;

    .line 18
    .line 19
    invoke-direct {v0}, Ll3/d$U;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 25
    .line 26
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 27
    .line 28
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 29
    .line 30
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0, p1}, Ll3/h;->J(Ll3/d$Z;Lorg/xml/sax/Attributes;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 43
    .line 44
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 48
    .line 49
    iget-object p1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 50
    .line 51
    instance-of v1, p1, Ll3/d$a0;

    .line 52
    .line 53
    if-eqz v1, :cond_0

    .line 54
    .line 55
    check-cast p1, Ll3/d$a0;

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Ll3/d$U;->g(Ll3/d$a0;)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    check-cast p1, Ll3/d$W;

    .line 62
    .line 63
    invoke-interface {p1}, Ll3/d$W;->e()Ll3/d$a0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {v0, p1}, Ll3/d$U;->g(Ll3/d$a0;)V

    .line 68
    .line 69
    .line 70
    :goto_0
    return-void

    .line 71
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 72
    .line 73
    const-string v0, "Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements."

    .line 74
    .line 75
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw p1

    .line 79
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 80
    .line 81
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 82
    .line 83
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw p1
.end method

.method public final O0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<use>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$d0;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$d0;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->L(Ll3/d$d0;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final P0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<view>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$e0;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$e0;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 36
    .line 37
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 44
    .line 45
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method

.method public final Q0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<switch>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$R;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$R;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final b(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<circle>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$c;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$c;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->o(Ll3/d$c;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final b0(Ljava/lang/String;)Ljava/lang/Float;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x1

    .line 16
    sub-int/2addr v1, v2

    .line 17
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/16 v3, 0x25

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    if-ne v1, v3, :cond_0

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v2, 0x0

    .line 30
    :goto_0
    :try_start_0
    invoke-virtual {p1, v4, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/high16 v1, 0x42c80000    # 100.0f

    .line 39
    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    div-float/2addr v0, v1

    .line 43
    :cond_1
    const/4 v2, 0x0

    .line 44
    cmpg-float v3, v0, v2

    .line 45
    .line 46
    if-gez v3, :cond_2

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    cmpl-float v2, v0, v1

    .line 51
    .line 52
    if-lez v2, :cond_3

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v1, v0

    .line 56
    :goto_1
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 57
    .line 58
    .line 59
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    return-object p1

    .line 61
    :catch_0
    move-exception v0

    .line 62
    new-instance v1, Lorg/xml/sax/SAXException;

    .line 63
    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    const-string v3, "Invalid offset value in <stop>: "

    .line 67
    .line 68
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-direct {v1, p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;Ljava/lang/Exception;)V

    .line 79
    .line 80
    .line 81
    throw v1

    .line 82
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 83
    .line 84
    const-string v0, "Invalid offset value in <stop> (empty string)"

    .line 85
    .line 86
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw p1
.end method

.method public final c(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<clipPath>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$d;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$d;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->p(Ll3/d$d;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public characters([CII)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ll3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Ll3/h;->e:Z

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_2
    iget-boolean v0, p0, Ll3/h;->h:Z

    .line 28
    .line 29
    if-eqz v0, :cond_4

    .line 30
    .line 31
    iget-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 41
    .line 42
    :cond_3
    iget-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 43
    .line 44
    invoke-virtual {v0, p1, p2, p3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_4
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 49
    .line 50
    instance-of v1, v0, Ll3/d$X;

    .line 51
    .line 52
    if-eqz v1, :cond_7

    .line 53
    .line 54
    check-cast v0, Ll3/d$G;

    .line 55
    .line 56
    iget-object v1, v0, Ll3/d$G;->i:Ljava/util/List;

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_5

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    goto :goto_0

    .line 66
    :cond_5
    iget-object v0, v0, Ll3/d$G;->i:Ljava/util/List;

    .line 67
    .line 68
    add-int/lit8 v1, v1, -0x1

    .line 69
    .line 70
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Ll3/d$M;

    .line 75
    .line 76
    :goto_0
    instance-of v1, v0, Ll3/d$b0;

    .line 77
    .line 78
    if-eqz v1, :cond_6

    .line 79
    .line 80
    check-cast v0, Ll3/d$b0;

    .line 81
    .line 82
    iget-object v1, v0, Ll3/d$b0;->c:Ljava/lang/String;

    .line 83
    .line 84
    new-instance v2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, Ljava/lang/String;

    .line 94
    .line 95
    invoke-direct {v1, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    iput-object p1, v0, Ll3/d$b0;->c:Ljava/lang/String;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 109
    .line 110
    check-cast v0, Ll3/d$G;

    .line 111
    .line 112
    new-instance v1, Ll3/d$b0;

    .line 113
    .line 114
    new-instance v2, Ljava/lang/String;

    .line 115
    .line 116
    invoke-direct {v2, p1, p2, p3}, Ljava/lang/String;-><init>([CII)V

    .line 117
    .line 118
    .line 119
    invoke-direct {v1, v2}, Ll3/d$b0;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v1}, Ll3/d$G;->a(Ll3/d$M;)V

    .line 123
    .line 124
    .line 125
    :cond_7
    :goto_1
    return-void
.end method

.method public comment([CII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Ll3/h;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Ll3/h;->h:Z

    .line 7
    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v0, p3}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    :cond_2
    return-void
.end method

.method public final varargs d(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<defs>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$g;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$g;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 36
    .line 37
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 41
    .line 42
    return-void

    .line 43
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 44
    .line 45
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 46
    .line 47
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p1
.end method

.method public endDocument()V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lorg/xml/sax/ext/DefaultHandler2;->endDocument()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Lorg/xml/sax/ext/DefaultHandler2;->endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p3, p0, Ll3/h;->c:Z

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    iget p3, p0, Ll3/h;->d:I

    .line 10
    .line 11
    add-int/lit8 p3, p3, -0x1

    .line 12
    .line 13
    iput p3, p0, Ll3/h;->d:I

    .line 14
    .line 15
    if-nez p3, :cond_0

    .line 16
    .line 17
    iput-boolean v0, p0, Ll3/h;->c:Z

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const-string p3, "http://www.w3.org/2000/svg"

    .line 21
    .line 22
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    if-nez p3, :cond_1

    .line 27
    .line 28
    const-string p3, ""

    .line 29
    .line 30
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-nez p1, :cond_1

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    const-string p1, "title"

    .line 38
    .line 39
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    const-string v1, "desc"

    .line 44
    .line 45
    if-nez p3, :cond_6

    .line 46
    .line 47
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_2

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :cond_2
    const-string p1, "style"

    .line 56
    .line 57
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_3

    .line 62
    .line 63
    iget-object p1, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 64
    .line 65
    if-eqz p1, :cond_3

    .line 66
    .line 67
    iput-boolean v0, p0, Ll3/h;->h:Z

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {p0, p1}, Ll3/h;->N(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iget-object p1, p0, Ll3/h;->i:Ljava/lang/StringBuilder;

    .line 77
    .line 78
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    const-string p1, "svg"

    .line 83
    .line 84
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_4

    .line 89
    .line 90
    const-string p1, "defs"

    .line 91
    .line 92
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_4

    .line 97
    .line 98
    const-string p1, "g"

    .line 99
    .line 100
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_4

    .line 105
    .line 106
    const-string p1, "use"

    .line 107
    .line 108
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    if-nez p1, :cond_4

    .line 113
    .line 114
    const-string p1, "image"

    .line 115
    .line 116
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_4

    .line 121
    .line 122
    const-string p1, "text"

    .line 123
    .line 124
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_4

    .line 129
    .line 130
    const-string p1, "tspan"

    .line 131
    .line 132
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    if-nez p1, :cond_4

    .line 137
    .line 138
    const-string p1, "switch"

    .line 139
    .line 140
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    if-nez p1, :cond_4

    .line 145
    .line 146
    const-string p1, "symbol"

    .line 147
    .line 148
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-nez p1, :cond_4

    .line 153
    .line 154
    const-string p1, "marker"

    .line 155
    .line 156
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result p1

    .line 160
    if-nez p1, :cond_4

    .line 161
    .line 162
    const-string p1, "linearGradient"

    .line 163
    .line 164
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-nez p1, :cond_4

    .line 169
    .line 170
    const-string p1, "radialGradient"

    .line 171
    .line 172
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result p1

    .line 176
    if-nez p1, :cond_4

    .line 177
    .line 178
    const-string p1, "stop"

    .line 179
    .line 180
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-nez p1, :cond_4

    .line 185
    .line 186
    const-string p1, "clipPath"

    .line 187
    .line 188
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-nez p1, :cond_4

    .line 193
    .line 194
    const-string p1, "textPath"

    .line 195
    .line 196
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    if-nez p1, :cond_4

    .line 201
    .line 202
    const-string p1, "pattern"

    .line 203
    .line 204
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    if-nez p1, :cond_4

    .line 209
    .line 210
    const-string p1, "view"

    .line 211
    .line 212
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-nez p1, :cond_4

    .line 217
    .line 218
    const-string p1, "mask"

    .line 219
    .line 220
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    if-nez p1, :cond_4

    .line 225
    .line 226
    const-string p1, "solidColor"

    .line 227
    .line 228
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result p1

    .line 232
    if-eqz p1, :cond_5

    .line 233
    .line 234
    :cond_4
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 235
    .line 236
    check-cast p1, Ll3/d$M;

    .line 237
    .line 238
    iget-object p1, p1, Ll3/d$M;->b:Ll3/d$I;

    .line 239
    .line 240
    iput-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 241
    .line 242
    :cond_5
    return-void

    .line 243
    :cond_6
    :goto_0
    iput-boolean v0, p0, Ll3/h;->e:Z

    .line 244
    .line 245
    iget-object p2, p0, Ll3/h;->f:Ljava/lang/String;

    .line 246
    .line 247
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    if-eqz p1, :cond_7

    .line 252
    .line 253
    iget-object p1, p0, Ll3/h;->a:Ll3/d;

    .line 254
    .line 255
    iget-object p2, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 256
    .line 257
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object p2

    .line 261
    invoke-virtual {p1, p2}, Ll3/d;->T(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    goto :goto_1

    .line 265
    :cond_7
    iget-object p1, p0, Ll3/h;->f:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result p1

    .line 271
    if-eqz p1, :cond_8

    .line 272
    .line 273
    iget-object p1, p0, Ll3/h;->a:Ll3/d;

    .line 274
    .line 275
    iget-object p2, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 276
    .line 277
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    invoke-virtual {p1, p2}, Ll3/d;->K(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    :cond_8
    :goto_1
    iget-object p1, p0, Ll3/h;->g:Ljava/lang/StringBuilder;

    .line 285
    .line 286
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 287
    .line 288
    .line 289
    return-void
.end method

.method public final f(Ll3/d$M;Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "SVGParser"

    .line 18
    .line 19
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    instance-of v0, p1, Ll3/d$G;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    invoke-direct {v0, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string p2, "  "

    .line 36
    .line 37
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    check-cast p1, Ll3/d$G;

    .line 45
    .line 46
    iget-object p1, p1, Ll3/d$G;->i:Ljava/util/List;

    .line 47
    .line 48
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Ll3/d$M;

    .line 64
    .line 65
    invoke-virtual {p0, v0, p2}, Ll3/h;->f(Ll3/d$M;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    :goto_1
    return-void
.end method

.method public final g(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<ellipse>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$h;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$h;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->s(Ll3/d$h;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final h(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<g>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$l;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$l;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final i(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<image>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$n;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$n;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->u(Ll3/d$n;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final j(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<line>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$p;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$p;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->v(Ll3/d$p;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final k(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<linearGradiant>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$L;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$L;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->t(Ll3/d$i;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->w(Ll3/d$L;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public final l(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<marker>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$q;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$q;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->x(Ll3/d$q;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final m(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<mask>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$r;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$r;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->y(Ll3/d$r;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 39
    .line 40
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 47
    .line 48
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 49
    .line 50
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p1
.end method

.method public n(Ljava/io/InputStream;)Ll3/d;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ll3/g;
        }
    .end annotation

    .line 1
    invoke-static {}, Ljavax/xml/parsers/SAXParserFactory;->newInstance()Ljavax/xml/parsers/SAXParserFactory;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljavax/xml/parsers/SAXParserFactory;->newSAXParser()Ljavax/xml/parsers/SAXParser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljavax/xml/parsers/SAXParser;->getXMLReader()Lorg/xml/sax/XMLReader;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0, p0}, Lorg/xml/sax/XMLReader;->setContentHandler(Lorg/xml/sax/ContentHandler;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "http://xml.org/sax/properties/lexical-handler"

    .line 17
    .line 18
    invoke-interface {v0, v1, p0}, Lorg/xml/sax/XMLReader;->setProperty(Ljava/lang/String;Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Lorg/xml/sax/InputSource;

    .line 22
    .line 23
    invoke-direct {v1, p1}, Lorg/xml/sax/InputSource;-><init>(Ljava/io/InputStream;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v0, v1}, Lorg/xml/sax/XMLReader;->parse(Lorg/xml/sax/InputSource;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/xml/parsers/ParserConfigurationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/xml/sax/SAXException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ll3/h;->a:Ll3/d;

    .line 30
    .line 31
    return-object p1

    .line 32
    :catch_0
    move-exception p1

    .line 33
    goto :goto_0

    .line 34
    :catch_1
    move-exception p1

    .line 35
    goto :goto_1

    .line 36
    :catch_2
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :goto_0
    new-instance v0, Ll3/g;

    .line 39
    .line 40
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    const-string v2, "SVG parse error: "

    .line 43
    .line 44
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Lorg/xml/sax/SAXException;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-direct {v0, v1, p1}, Ll3/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v0

    .line 62
    :goto_1
    new-instance v0, Ll3/g;

    .line 63
    .line 64
    const-string v1, "XML Parser problem"

    .line 65
    .line 66
    invoke-direct {v0, v1, p1}, Ll3/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v0

    .line 70
    :goto_2
    new-instance v0, Ll3/g;

    .line 71
    .line 72
    const-string v1, "File error"

    .line 73
    .line 74
    invoke-direct {v0, v1, p1}, Ll3/g;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 75
    .line 76
    .line 77
    throw v0
.end method

.method public final o(Ll3/d$c;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/4 v3, 0x7

    .line 36
    if-eq v2, v3, :cond_4

    .line 37
    .line 38
    const/16 v3, 0x8

    .line 39
    .line 40
    if-eq v2, v3, :cond_3

    .line 41
    .line 42
    const/16 v3, 0x32

    .line 43
    .line 44
    if-eq v2, v3, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iput-object v1, p1, Ll3/d$c;->q:Ll3/d$o;

    .line 52
    .line 53
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 61
    .line 62
    const-string p2, "Invalid <circle> element. r cannot be negative"

    .line 63
    .line 64
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p1

    .line 68
    :cond_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 69
    .line 70
    .line 71
    move-result-object v1

    .line 72
    iput-object v1, p1, Ll3/d$c;->p:Ll3/d$o;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    iput-object v1, p1, Ll3/d$c;->o:Ll3/d$o;

    .line 80
    .line 81
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    goto :goto_0
.end method

.method public final p(Ll3/d$d;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/4 v3, 0x4

    .line 36
    if-eq v2, v3, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string v2, "objectBoundingBox"

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 48
    .line 49
    iput-object v1, p1, Ll3/d$d;->p:Ljava/lang/Boolean;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_2
    const-string v2, "userSpaceOnUse"

    .line 53
    .line 54
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 61
    .line 62
    iput-object v1, p1, Ll3/d$d;->p:Ljava/lang/Boolean;

    .line 63
    .line 64
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 68
    .line 69
    const-string p2, "Invalid value for attribute clipPathUnits"

    .line 70
    .line 71
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p1
.end method

.method public final q(Ll3/d$F;Lorg/xml/sax/Attributes;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-lt v1, v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {}, Ll3/h;->a()[I

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v4}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    aget v3, v3, v4

    .line 35
    .line 36
    const/16 v4, 0x4a

    .line 37
    .line 38
    if-eq v3, v4, :cond_2

    .line 39
    .line 40
    packed-switch v3, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :pswitch_0
    invoke-static {v2}, Ll3/h;->W(Ljava/lang/String;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    new-instance v3, Ljava/util/HashSet;

    .line 49
    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-direct {v3, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    invoke-direct {v3, v0}, Ljava/util/HashSet;-><init>(I)V

    .line 57
    .line 58
    .line 59
    :goto_1
    invoke-interface {p1, v3}, Ll3/d$F;->d(Ljava/util/Set;)V

    .line 60
    .line 61
    .line 62
    goto :goto_2

    .line 63
    :pswitch_1
    invoke-static {v2}, Ll3/h;->l0(Ljava/lang/String;)Ljava/util/Set;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {p1, v2}, Ll3/d$F;->i(Ljava/util/Set;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :pswitch_2
    invoke-interface {p1, v2}, Ll3/d$F;->j(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :pswitch_3
    invoke-static {v2}, Ll3/h;->k0(Ljava/lang/String;)Ljava/util/Set;

    .line 76
    .line 77
    .line 78
    move-result-object v2

    .line 79
    invoke-interface {p1, v2}, Ll3/d$F;->f(Ljava/util/Set;)V

    .line 80
    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-static {v2}, Ll3/h;->q0(Ljava/lang/String;)Ljava/util/Set;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {p1, v2}, Ll3/d$F;->h(Ljava/util/Set;)V

    .line 88
    .line 89
    .line 90
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :pswitch_data_0
    .packed-switch 0x35
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final r(Ll3/d$K;Lorg/xml/sax/Attributes;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getQName(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "id"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_5

    .line 20
    .line 21
    const-string v2, "xml:id"

    .line 22
    .line 23
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const-string v2, "xml:space"

    .line 31
    .line 32
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    const-string v0, "default"

    .line 47
    .line 48
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    .line 56
    iput-object p2, p1, Ll3/d$K;->d:Ljava/lang/Boolean;

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const-string v0, "preserve"

    .line 60
    .line 61
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 68
    .line 69
    iput-object p2, p1, Ll3/d$K;->d:Ljava/lang/Boolean;

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 73
    .line 74
    new-instance v0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    const-string v1, "Invalid value for \"xml:space\" attribute: "

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p1

    .line 92
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_5
    :goto_1
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p2

    .line 99
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p2

    .line 103
    iput-object p2, p1, Ll3/d$K;->c:Ljava/lang/String;

    .line 104
    .line 105
    :goto_2
    return-void
.end method

.method public final s(Ll3/d$h;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/4 v3, 0x7

    .line 36
    if-eq v2, v3, :cond_6

    .line 37
    .line 38
    const/16 v3, 0x8

    .line 39
    .line 40
    if-eq v2, v3, :cond_5

    .line 41
    .line 42
    const/16 v3, 0x39

    .line 43
    .line 44
    if-eq v2, v3, :cond_3

    .line 45
    .line 46
    const/16 v3, 0x3a

    .line 47
    .line 48
    if-eq v2, v3, :cond_1

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput-object v1, p1, Ll3/d$h;->r:Ll3/d$o;

    .line 56
    .line 57
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 65
    .line 66
    const-string p2, "Invalid <ellipse> element. ry cannot be negative"

    .line 67
    .line 68
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p1, Ll3/d$h;->q:Ll3/d$o;

    .line 77
    .line 78
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_4

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 86
    .line 87
    const-string p2, "Invalid <ellipse> element. rx cannot be negative"

    .line 88
    .line 89
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    throw p1

    .line 93
    :cond_5
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    iput-object v1, p1, Ll3/d$h;->p:Ll3/d$o;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_6
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    iput-object v1, p1, Ll3/d$h;->o:Ll3/d$o;

    .line 105
    .line 106
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 107
    .line 108
    goto :goto_0
.end method

.method public startDocument()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lorg/xml/sax/ext/DefaultHandler2;->startDocument()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ll3/d;

    .line 5
    .line 6
    invoke-direct {v0}, Ll3/d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ll3/h;->a:Ll3/d;

    .line 10
    .line 11
    return-void
.end method

.method public startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lorg/xml/sax/ext/DefaultHandler2;->startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V

    .line 2
    .line 3
    .line 4
    iget-boolean p3, p0, Ll3/h;->c:Z

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    iget p1, p0, Ll3/h;->d:I

    .line 10
    .line 11
    add-int/2addr p1, v0

    .line 12
    iput p1, p0, Ll3/h;->d:I

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    const-string p3, "http://www.w3.org/2000/svg"

    .line 16
    .line 17
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    const-string p3, ""

    .line 24
    .line 25
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const-string p1, "svg"

    .line 33
    .line 34
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    invoke-virtual {p0, p4}, Ll3/h;->I0(Lorg/xml/sax/Attributes;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_2
    const-string p1, "g"

    .line 46
    .line 47
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    invoke-virtual {p0, p4}, Ll3/h;->h(Lorg/xml/sax/Attributes;)V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :cond_3
    const-string p1, "defs"

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0, p4}, Ll3/h;->e(Lorg/xml/sax/Attributes;)V

    .line 67
    .line 68
    .line 69
    goto/16 :goto_1

    .line 70
    .line 71
    :cond_4
    const-string p1, "use"

    .line 72
    .line 73
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_5

    .line 78
    .line 79
    invoke-virtual {p0, p4}, Ll3/h;->O0(Lorg/xml/sax/Attributes;)V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_1

    .line 83
    .line 84
    :cond_5
    const-string p1, "path"

    .line 85
    .line 86
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    invoke-virtual {p0, p4}, Ll3/h;->x0(Lorg/xml/sax/Attributes;)V

    .line 93
    .line 94
    .line 95
    goto/16 :goto_1

    .line 96
    .line 97
    :cond_6
    const-string p1, "rect"

    .line 98
    .line 99
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_7

    .line 104
    .line 105
    invoke-virtual {p0, p4}, Ll3/h;->D0(Lorg/xml/sax/Attributes;)V

    .line 106
    .line 107
    .line 108
    goto/16 :goto_1

    .line 109
    .line 110
    :cond_7
    const-string p1, "circle"

    .line 111
    .line 112
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_8

    .line 117
    .line 118
    invoke-virtual {p0, p4}, Ll3/h;->b(Lorg/xml/sax/Attributes;)V

    .line 119
    .line 120
    .line 121
    goto/16 :goto_1

    .line 122
    .line 123
    :cond_8
    const-string p1, "ellipse"

    .line 124
    .line 125
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_9

    .line 130
    .line 131
    invoke-virtual {p0, p4}, Ll3/h;->g(Lorg/xml/sax/Attributes;)V

    .line 132
    .line 133
    .line 134
    goto/16 :goto_1

    .line 135
    .line 136
    :cond_9
    const-string p1, "line"

    .line 137
    .line 138
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p1

    .line 142
    if-eqz p1, :cond_a

    .line 143
    .line 144
    invoke-virtual {p0, p4}, Ll3/h;->j(Lorg/xml/sax/Attributes;)V

    .line 145
    .line 146
    .line 147
    goto/16 :goto_1

    .line 148
    .line 149
    :cond_a
    const-string p1, "polyline"

    .line 150
    .line 151
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_b

    .line 156
    .line 157
    invoke-virtual {p0, p4}, Ll3/h;->A0(Lorg/xml/sax/Attributes;)V

    .line 158
    .line 159
    .line 160
    goto/16 :goto_1

    .line 161
    .line 162
    :cond_b
    const-string p1, "polygon"

    .line 163
    .line 164
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result p1

    .line 168
    if-eqz p1, :cond_c

    .line 169
    .line 170
    invoke-virtual {p0, p4}, Ll3/h;->z0(Lorg/xml/sax/Attributes;)V

    .line 171
    .line 172
    .line 173
    goto/16 :goto_1

    .line 174
    .line 175
    :cond_c
    const-string p1, "text"

    .line 176
    .line 177
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result p1

    .line 181
    if-eqz p1, :cond_d

    .line 182
    .line 183
    invoke-virtual {p0, p4}, Ll3/h;->K0(Lorg/xml/sax/Attributes;)V

    .line 184
    .line 185
    .line 186
    goto/16 :goto_1

    .line 187
    .line 188
    :cond_d
    const-string p1, "tspan"

    .line 189
    .line 190
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    if-eqz p1, :cond_e

    .line 195
    .line 196
    invoke-virtual {p0, p4}, Ll3/h;->N0(Lorg/xml/sax/Attributes;)V

    .line 197
    .line 198
    .line 199
    goto/16 :goto_1

    .line 200
    .line 201
    :cond_e
    const-string p1, "tref"

    .line 202
    .line 203
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-eqz p1, :cond_f

    .line 208
    .line 209
    invoke-virtual {p0, p4}, Ll3/h;->M0(Lorg/xml/sax/Attributes;)V

    .line 210
    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :cond_f
    const-string p1, "switch"

    .line 215
    .line 216
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result p1

    .line 220
    if-eqz p1, :cond_10

    .line 221
    .line 222
    invoke-virtual {p0, p4}, Ll3/h;->Q0(Lorg/xml/sax/Attributes;)V

    .line 223
    .line 224
    .line 225
    goto/16 :goto_1

    .line 226
    .line 227
    :cond_10
    const-string p1, "symbol"

    .line 228
    .line 229
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-eqz p1, :cond_11

    .line 234
    .line 235
    invoke-virtual {p0, p4}, Ll3/h;->J0(Lorg/xml/sax/Attributes;)V

    .line 236
    .line 237
    .line 238
    goto/16 :goto_1

    .line 239
    .line 240
    :cond_11
    const-string p1, "marker"

    .line 241
    .line 242
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    if-eqz p1, :cond_12

    .line 247
    .line 248
    invoke-virtual {p0, p4}, Ll3/h;->l(Lorg/xml/sax/Attributes;)V

    .line 249
    .line 250
    .line 251
    goto/16 :goto_1

    .line 252
    .line 253
    :cond_12
    const-string p1, "linearGradient"

    .line 254
    .line 255
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    if-eqz p1, :cond_13

    .line 260
    .line 261
    invoke-virtual {p0, p4}, Ll3/h;->k(Lorg/xml/sax/Attributes;)V

    .line 262
    .line 263
    .line 264
    goto/16 :goto_1

    .line 265
    .line 266
    :cond_13
    const-string p1, "radialGradient"

    .line 267
    .line 268
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result p1

    .line 272
    if-eqz p1, :cond_14

    .line 273
    .line 274
    invoke-virtual {p0, p4}, Ll3/h;->C0(Lorg/xml/sax/Attributes;)V

    .line 275
    .line 276
    .line 277
    goto/16 :goto_1

    .line 278
    .line 279
    :cond_14
    const-string p1, "stop"

    .line 280
    .line 281
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    if-eqz p1, :cond_15

    .line 286
    .line 287
    invoke-virtual {p0, p4}, Ll3/h;->G0(Lorg/xml/sax/Attributes;)V

    .line 288
    .line 289
    .line 290
    goto/16 :goto_1

    .line 291
    .line 292
    :cond_15
    const-string p1, "a"

    .line 293
    .line 294
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result p1

    .line 298
    if-eqz p1, :cond_16

    .line 299
    .line 300
    invoke-virtual {p0, p4}, Ll3/h;->h(Lorg/xml/sax/Attributes;)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_1

    .line 304
    .line 305
    :cond_16
    const-string p1, "title"

    .line 306
    .line 307
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 308
    .line 309
    .line 310
    move-result p1

    .line 311
    if-nez p1, :cond_20

    .line 312
    .line 313
    const-string p1, "desc"

    .line 314
    .line 315
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result p1

    .line 319
    if-eqz p1, :cond_17

    .line 320
    .line 321
    goto/16 :goto_0

    .line 322
    .line 323
    :cond_17
    const-string p1, "clipPath"

    .line 324
    .line 325
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    if-eqz p1, :cond_18

    .line 330
    .line 331
    invoke-virtual {p0, p4}, Ll3/h;->c(Lorg/xml/sax/Attributes;)V

    .line 332
    .line 333
    .line 334
    goto :goto_1

    .line 335
    :cond_18
    const-string p1, "textPath"

    .line 336
    .line 337
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    if-eqz p1, :cond_19

    .line 342
    .line 343
    invoke-virtual {p0, p4}, Ll3/h;->L0(Lorg/xml/sax/Attributes;)V

    .line 344
    .line 345
    .line 346
    goto :goto_1

    .line 347
    :cond_19
    const-string p1, "pattern"

    .line 348
    .line 349
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result p1

    .line 353
    if-eqz p1, :cond_1a

    .line 354
    .line 355
    invoke-virtual {p0, p4}, Ll3/h;->y0(Lorg/xml/sax/Attributes;)V

    .line 356
    .line 357
    .line 358
    goto :goto_1

    .line 359
    :cond_1a
    const-string p1, "image"

    .line 360
    .line 361
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 362
    .line 363
    .line 364
    move-result p1

    .line 365
    if-eqz p1, :cond_1b

    .line 366
    .line 367
    invoke-virtual {p0, p4}, Ll3/h;->i(Lorg/xml/sax/Attributes;)V

    .line 368
    .line 369
    .line 370
    goto :goto_1

    .line 371
    :cond_1b
    const-string p1, "view"

    .line 372
    .line 373
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result p1

    .line 377
    if-eqz p1, :cond_1c

    .line 378
    .line 379
    invoke-virtual {p0, p4}, Ll3/h;->P0(Lorg/xml/sax/Attributes;)V

    .line 380
    .line 381
    .line 382
    goto :goto_1

    .line 383
    :cond_1c
    const-string p1, "mask"

    .line 384
    .line 385
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result p1

    .line 389
    if-eqz p1, :cond_1d

    .line 390
    .line 391
    invoke-virtual {p0, p4}, Ll3/h;->m(Lorg/xml/sax/Attributes;)V

    .line 392
    .line 393
    .line 394
    goto :goto_1

    .line 395
    :cond_1d
    const-string p1, "style"

    .line 396
    .line 397
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result p1

    .line 401
    if-eqz p1, :cond_1e

    .line 402
    .line 403
    invoke-virtual {p0, p4}, Ll3/h;->H0(Lorg/xml/sax/Attributes;)V

    .line 404
    .line 405
    .line 406
    goto :goto_1

    .line 407
    :cond_1e
    const-string p1, "solidColor"

    .line 408
    .line 409
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 410
    .line 411
    .line 412
    move-result p1

    .line 413
    if-eqz p1, :cond_1f

    .line 414
    .line 415
    invoke-virtual {p0, p4}, Ll3/h;->F0(Lorg/xml/sax/Attributes;)V

    .line 416
    .line 417
    .line 418
    goto :goto_1

    .line 419
    :cond_1f
    iput-boolean v0, p0, Ll3/h;->c:Z

    .line 420
    .line 421
    iput v0, p0, Ll3/h;->d:I

    .line 422
    .line 423
    goto :goto_1

    .line 424
    :cond_20
    :goto_0
    iput-boolean v0, p0, Ll3/h;->e:Z

    .line 425
    .line 426
    iput-object p2, p0, Ll3/h;->f:Ljava/lang/String;

    .line 427
    .line 428
    :goto_1
    return-void
.end method

.method public final t(Ll3/d$i;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x18

    .line 36
    .line 37
    if-eq v2, v3, :cond_7

    .line 38
    .line 39
    const/16 v3, 0x19

    .line 40
    .line 41
    if-eq v2, v3, :cond_4

    .line 42
    .line 43
    const/16 v3, 0x1b

    .line 44
    .line 45
    if-eq v2, v3, :cond_2

    .line 46
    .line 47
    const/16 v3, 0x3d

    .line 48
    .line 49
    if-eq v2, v3, :cond_1

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    :try_start_0
    invoke-static {v1}, Ll3/d$j;->valueOf(Ljava/lang/String;)Ll3/d$j;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    iput-object v2, p1, Ll3/d$i;->k:Ll3/d$j;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :catch_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 60
    .line 61
    new-instance p2, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string v0, "Invalid spreadMethod attribute. \""

    .line 64
    .line 65
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v0, "\" is not a valid value."

    .line 72
    .line 73
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p1

    .line 84
    :cond_2
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 85
    .line 86
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-nez v2, :cond_3

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    iput-object v1, p1, Ll3/d$i;->l:Ljava/lang/String;

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    const-string v2, "objectBoundingBox"

    .line 101
    .line 102
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_5

    .line 107
    .line 108
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    iput-object v1, p1, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    const-string v2, "userSpaceOnUse"

    .line 114
    .line 115
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_6

    .line 120
    .line 121
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 122
    .line 123
    iput-object v1, p1, Ll3/d$i;->i:Ljava/lang/Boolean;

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 127
    .line 128
    const-string p2, "Invalid value for attribute gradientUnits"

    .line 129
    .line 130
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p1

    .line 134
    :cond_7
    invoke-virtual {p0, v1}, Ll3/h;->u0(Ljava/lang/String;)Landroid/graphics/Matrix;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    iput-object v1, p1, Ll3/d$i;->j:Landroid/graphics/Matrix;

    .line 139
    .line 140
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 141
    .line 142
    goto/16 :goto_0
.end method

.method public final u(Ll3/d$n;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_5

    .line 38
    .line 39
    const/16 v3, 0x1b

    .line 40
    .line 41
    if-eq v2, v3, :cond_3

    .line 42
    .line 43
    const/16 v3, 0x31

    .line 44
    .line 45
    if-eq v2, v3, :cond_2

    .line 46
    .line 47
    packed-switch v2, :pswitch_data_0

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iput-object v1, p1, Ll3/d$n;->r:Ll3/d$o;

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iput-object v1, p1, Ll3/d$n;->q:Ll3/d$o;

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iput-object v1, p1, Ll3/d$n;->s:Ll3/d$o;

    .line 70
    .line 71
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 79
    .line 80
    const-string p2, "Invalid <use> element. width cannot be negative"

    .line 81
    .line 82
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw p1

    .line 86
    :cond_2
    invoke-static {p1, v1}, Ll3/h;->j0(Ll3/d$O;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const-string v2, "http://www.w3.org/1999/xlink"

    .line 91
    .line 92
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getURI(I)Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_4

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_4
    iput-object v1, p1, Ll3/d$n;->p:Ljava/lang/String;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iput-object v1, p1, Ll3/d$n;->t:Ll3/d$o;

    .line 111
    .line 112
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_6

    .line 117
    .line 118
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_6
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 122
    .line 123
    const-string p2, "Invalid <use> element. height cannot be negative"

    .line 124
    .line 125
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    throw p1

    .line 129
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final u0(Ljava/lang/String;)Landroid/graphics/Matrix;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Landroid/graphics/Matrix;

    .line 3
    .line 4
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v2, Ll3/h$b;

    .line 8
    .line 9
    invoke-direct {v2, p1}, Ll3/h$b;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 13
    .line 14
    .line 15
    :goto_0
    invoke-virtual {v2}, Ll3/h$b;->e()Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_2

    .line 22
    .line 23
    :cond_0
    invoke-virtual {v2}, Ll3/h$b;->l()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_12

    .line 28
    .line 29
    const-string v4, "matrix"

    .line 30
    .line 31
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    const/16 v5, 0x29

    .line 36
    .line 37
    const-string v6, "Invalid transform list: "

    .line 38
    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 70
    .line 71
    .line 72
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 77
    .line 78
    .line 79
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 84
    .line 85
    .line 86
    if-eqz v10, :cond_1

    .line 87
    .line 88
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_1

    .line 93
    .line 94
    new-instance v5, Landroid/graphics/Matrix;

    .line 95
    .line 96
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 104
    .line 105
    .line 106
    move-result v6

    .line 107
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 116
    .line 117
    .line 118
    move-result v8

    .line 119
    invoke-virtual {v10}, Ljava/lang/Float;->floatValue()F

    .line 120
    .line 121
    .line 122
    move-result v9

    .line 123
    const/16 v10, 0x9

    .line 124
    .line 125
    new-array v10, v10, [F

    .line 126
    .line 127
    const/4 v11, 0x0

    .line 128
    aput v3, v10, v11

    .line 129
    .line 130
    const/4 v3, 0x1

    .line 131
    aput v6, v10, v3

    .line 132
    .line 133
    const/4 v3, 0x2

    .line 134
    aput v7, v10, v3

    .line 135
    .line 136
    const/4 v3, 0x3

    .line 137
    aput v4, v10, v3

    .line 138
    .line 139
    const/4 v3, 0x4

    .line 140
    aput v8, v10, v3

    .line 141
    .line 142
    const/4 v3, 0x5

    .line 143
    aput v9, v10, v3

    .line 144
    .line 145
    const/4 v3, 0x6

    .line 146
    aput v0, v10, v3

    .line 147
    .line 148
    const/4 v3, 0x7

    .line 149
    aput v0, v10, v3

    .line 150
    .line 151
    const/high16 v3, 0x3f800000    # 1.0f

    .line 152
    .line 153
    const/16 v4, 0x8

    .line 154
    .line 155
    aput v3, v10, v4

    .line 156
    .line 157
    invoke-virtual {v5, v10}, Landroid/graphics/Matrix;->setValues([F)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v1, v5}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 161
    .line 162
    .line 163
    goto/16 :goto_1

    .line 164
    .line 165
    :cond_1
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 166
    .line 167
    new-instance v1, Ljava/lang/StringBuilder;

    .line 168
    .line 169
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    throw v0

    .line 183
    :cond_2
    const-string v4, "translate"

    .line 184
    .line 185
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v4

    .line 189
    if-eqz v4, :cond_5

    .line 190
    .line 191
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 195
    .line 196
    .line 197
    move-result-object v3

    .line 198
    invoke-virtual {v2}, Ll3/h$b;->s()Ljava/lang/Float;

    .line 199
    .line 200
    .line 201
    move-result-object v4

    .line 202
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 203
    .line 204
    .line 205
    if-eqz v3, :cond_4

    .line 206
    .line 207
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    if-eqz v5, :cond_4

    .line 212
    .line 213
    if-nez v4, :cond_3

    .line 214
    .line 215
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 216
    .line 217
    .line 218
    move-result v3

    .line 219
    invoke-virtual {v1, v3, v0}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 220
    .line 221
    .line 222
    goto/16 :goto_1

    .line 223
    .line 224
    :cond_3
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 233
    .line 234
    .line 235
    goto/16 :goto_1

    .line 236
    .line 237
    :cond_4
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 238
    .line 239
    new-instance v1, Ljava/lang/StringBuilder;

    .line 240
    .line 241
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object p1

    .line 251
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    throw v0

    .line 255
    :cond_5
    const-string v4, "scale"

    .line 256
    .line 257
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-eqz v4, :cond_8

    .line 262
    .line 263
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-virtual {v2}, Ll3/h$b;->s()Ljava/lang/Float;

    .line 271
    .line 272
    .line 273
    move-result-object v4

    .line 274
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 275
    .line 276
    .line 277
    if-eqz v3, :cond_7

    .line 278
    .line 279
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 280
    .line 281
    .line 282
    move-result v5

    .line 283
    if-eqz v5, :cond_7

    .line 284
    .line 285
    if-nez v4, :cond_6

    .line 286
    .line 287
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    invoke-virtual {v1, v4, v3}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 296
    .line 297
    .line 298
    goto/16 :goto_1

    .line 299
    .line 300
    :cond_6
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 309
    .line 310
    .line 311
    goto/16 :goto_1

    .line 312
    .line 313
    :cond_7
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 314
    .line 315
    new-instance v1, Ljava/lang/StringBuilder;

    .line 316
    .line 317
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    throw v0

    .line 331
    :cond_8
    const-string v4, "rotate"

    .line 332
    .line 333
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 334
    .line 335
    .line 336
    move-result v4

    .line 337
    if-eqz v4, :cond_c

    .line 338
    .line 339
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 343
    .line 344
    .line 345
    move-result-object v3

    .line 346
    invoke-virtual {v2}, Ll3/h$b;->s()Ljava/lang/Float;

    .line 347
    .line 348
    .line 349
    move-result-object v4

    .line 350
    invoke-virtual {v2}, Ll3/h$b;->s()Ljava/lang/Float;

    .line 351
    .line 352
    .line 353
    move-result-object v7

    .line 354
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 355
    .line 356
    .line 357
    if-eqz v3, :cond_b

    .line 358
    .line 359
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 360
    .line 361
    .line 362
    move-result v5

    .line 363
    if-eqz v5, :cond_b

    .line 364
    .line 365
    if-nez v4, :cond_9

    .line 366
    .line 367
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    invoke-virtual {v1, v3}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 372
    .line 373
    .line 374
    goto/16 :goto_1

    .line 375
    .line 376
    :cond_9
    if-eqz v7, :cond_a

    .line 377
    .line 378
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 379
    .line 380
    .line 381
    move-result v3

    .line 382
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 383
    .line 384
    .line 385
    move-result v4

    .line 386
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 387
    .line 388
    .line 389
    move-result v5

    .line 390
    invoke-virtual {v1, v3, v4, v5}, Landroid/graphics/Matrix;->preRotate(FFF)Z

    .line 391
    .line 392
    .line 393
    goto/16 :goto_1

    .line 394
    .line 395
    :cond_a
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 396
    .line 397
    new-instance v1, Ljava/lang/StringBuilder;

    .line 398
    .line 399
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object p1

    .line 409
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 410
    .line 411
    .line 412
    throw v0

    .line 413
    :cond_b
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 414
    .line 415
    new-instance v1, Ljava/lang/StringBuilder;

    .line 416
    .line 417
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 421
    .line 422
    .line 423
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 424
    .line 425
    .line 426
    move-result-object p1

    .line 427
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    throw v0

    .line 431
    :cond_c
    const-string v4, "skewX"

    .line 432
    .line 433
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    move-result v4

    .line 437
    if-eqz v4, :cond_e

    .line 438
    .line 439
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 443
    .line 444
    .line 445
    move-result-object v3

    .line 446
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 447
    .line 448
    .line 449
    if-eqz v3, :cond_d

    .line 450
    .line 451
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 452
    .line 453
    .line 454
    move-result v4

    .line 455
    if-eqz v4, :cond_d

    .line 456
    .line 457
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 458
    .line 459
    .line 460
    move-result v3

    .line 461
    float-to-double v3, v3

    .line 462
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 463
    .line 464
    .line 465
    move-result-wide v3

    .line 466
    invoke-static {v3, v4}, Ljava/lang/Math;->tan(D)D

    .line 467
    .line 468
    .line 469
    move-result-wide v3

    .line 470
    double-to-float v3, v3

    .line 471
    invoke-virtual {v1, v3, v0}, Landroid/graphics/Matrix;->preSkew(FF)Z

    .line 472
    .line 473
    .line 474
    goto :goto_1

    .line 475
    :cond_d
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 476
    .line 477
    new-instance v1, Ljava/lang/StringBuilder;

    .line 478
    .line 479
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    .line 484
    .line 485
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 486
    .line 487
    .line 488
    move-result-object p1

    .line 489
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 490
    .line 491
    .line 492
    throw v0

    .line 493
    :cond_e
    const-string v4, "skewY"

    .line 494
    .line 495
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    move-result v4

    .line 499
    if-eqz v4, :cond_11

    .line 500
    .line 501
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v2}, Ll3/h$b;->k()Ljava/lang/Float;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    invoke-virtual {v2}, Ll3/h$b;->x()V

    .line 509
    .line 510
    .line 511
    if-eqz v3, :cond_10

    .line 512
    .line 513
    invoke-virtual {v2, v5}, Ll3/h$b;->c(C)Z

    .line 514
    .line 515
    .line 516
    move-result v4

    .line 517
    if-eqz v4, :cond_10

    .line 518
    .line 519
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 520
    .line 521
    .line 522
    move-result v3

    .line 523
    float-to-double v3, v3

    .line 524
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 525
    .line 526
    .line 527
    move-result-wide v3

    .line 528
    invoke-static {v3, v4}, Ljava/lang/Math;->tan(D)D

    .line 529
    .line 530
    .line 531
    move-result-wide v3

    .line 532
    double-to-float v3, v3

    .line 533
    invoke-virtual {v1, v0, v3}, Landroid/graphics/Matrix;->preSkew(FF)Z

    .line 534
    .line 535
    .line 536
    :goto_1
    invoke-virtual {v2}, Ll3/h$b;->e()Z

    .line 537
    .line 538
    .line 539
    move-result v3

    .line 540
    if-eqz v3, :cond_f

    .line 541
    .line 542
    :goto_2
    return-object v1

    .line 543
    :cond_f
    invoke-virtual {v2}, Ll3/h$b;->w()Z

    .line 544
    .line 545
    .line 546
    goto/16 :goto_0

    .line 547
    .line 548
    :cond_10
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 549
    .line 550
    new-instance v1, Ljava/lang/StringBuilder;

    .line 551
    .line 552
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 553
    .line 554
    .line 555
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object p1

    .line 562
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 563
    .line 564
    .line 565
    throw v0

    .line 566
    :cond_11
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 567
    .line 568
    new-instance v0, Ljava/lang/StringBuilder;

    .line 569
    .line 570
    const-string v1, "Invalid transform list fn: "

    .line 571
    .line 572
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 576
    .line 577
    .line 578
    const-string v1, ")"

    .line 579
    .line 580
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 581
    .line 582
    .line 583
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v0

    .line 587
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    throw p1

    .line 591
    :cond_12
    new-instance v0, Lorg/xml/sax/SAXException;

    .line 592
    .line 593
    new-instance v1, Ljava/lang/StringBuilder;

    .line 594
    .line 595
    const-string v2, "Bad transform function encountered in transform list: "

    .line 596
    .line 597
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 601
    .line 602
    .line 603
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 604
    .line 605
    .line 606
    move-result-object p1

    .line 607
    invoke-direct {v0, p1}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    throw v0
.end method

.method public final v(Ll3/d$p;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    packed-switch v2, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p1, Ll3/d$p;->r:Ll3/d$o;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iput-object v1, p1, Ll3/d$p;->q:Ll3/d$o;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iput-object v1, p1, Ll3/d$p;->p:Ll3/d$o;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, p1, Ll3/d$p;->o:Ll3/d$o;

    .line 65
    .line 66
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final w(Ll3/d$L;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    packed-switch v2, :pswitch_data_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iput-object v1, p1, Ll3/d$L;->p:Ll3/d$o;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iput-object v1, p1, Ll3/d$L;->o:Ll3/d$o;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iput-object v1, p1, Ll3/d$L;->n:Ll3/d$o;

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :pswitch_3
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    iput-object v1, p1, Ll3/d$L;->m:Ll3/d$o;

    .line 65
    .line 66
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :pswitch_data_0
    .packed-switch 0x55
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x(Ll3/d$q;Lorg/xml/sax/Attributes;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-lt v1, v2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {}, Ll3/h;->a()[I

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-interface {p2, v1}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-static {v4}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    aget v3, v3, v4

    .line 35
    .line 36
    const/16 v4, 0x2a

    .line 37
    .line 38
    if-eq v3, v4, :cond_7

    .line 39
    .line 40
    const/16 v4, 0x33

    .line 41
    .line 42
    if-eq v3, v4, :cond_6

    .line 43
    .line 44
    const/16 v4, 0x34

    .line 45
    .line 46
    if-eq v3, v4, :cond_5

    .line 47
    .line 48
    packed-switch v3, :pswitch_data_0

    .line 49
    .line 50
    .line 51
    goto/16 :goto_1

    .line 52
    .line 53
    :pswitch_0
    invoke-static {v2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iput-object v2, p1, Ll3/d$q;->t:Ll3/d$o;

    .line 58
    .line 59
    invoke-virtual {v2}, Ll3/d$o;->h()Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-nez v2, :cond_1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 67
    .line 68
    const-string p2, "Invalid <marker> element. markerWidth cannot be negative"

    .line 69
    .line 70
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p1

    .line 74
    :pswitch_1
    const-string v3, "strokeWidth"

    .line 75
    .line 76
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-eqz v3, :cond_2

    .line 81
    .line 82
    iput-boolean v0, p1, Ll3/d$q;->q:Z

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const-string v3, "userSpaceOnUse"

    .line 86
    .line 87
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_3

    .line 92
    .line 93
    const/4 v2, 0x1

    .line 94
    iput-boolean v2, p1, Ll3/d$q;->q:Z

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 98
    .line 99
    const-string p2, "Invalid value for attribute markerUnits"

    .line 100
    .line 101
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    throw p1

    .line 105
    :pswitch_2
    invoke-static {v2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    iput-object v2, p1, Ll3/d$q;->u:Ll3/d$o;

    .line 110
    .line 111
    invoke-virtual {v2}, Ll3/d$o;->h()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    if-nez v2, :cond_4

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 119
    .line 120
    const-string p2, "Invalid <marker> element. markerHeight cannot be negative"

    .line 121
    .line 122
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1

    .line 126
    :cond_5
    invoke-static {v2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    iput-object v2, p1, Ll3/d$q;->s:Ll3/d$o;

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :cond_6
    invoke-static {v2}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    iput-object v2, p1, Ll3/d$q;->r:Ll3/d$o;

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_7
    const-string v3, "auto"

    .line 141
    .line 142
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    if-eqz v3, :cond_8

    .line 147
    .line 148
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 149
    .line 150
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    iput-object v2, p1, Ll3/d$q;->v:Ljava/lang/Float;

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_8
    invoke-static {v2}, Ll3/h;->U(Ljava/lang/String;)F

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    iput-object v2, p1, Ll3/d$q;->v:Ljava/lang/Float;

    .line 166
    .line 167
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 168
    .line 169
    goto/16 :goto_0

    .line 170
    .line 171
    :pswitch_data_0
    .packed-switch 0x21
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final x0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<path>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$u;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$u;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->z(Ll3/d$u;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 48
    .line 49
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 50
    .line 51
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1
.end method

.method public final y(Ll3/d$r;Lorg/xml/sax/Attributes;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0x1a

    .line 36
    .line 37
    if-eq v2, v3, :cond_8

    .line 38
    .line 39
    const/16 v3, 0x25

    .line 40
    .line 41
    const-string v4, "userSpaceOnUse"

    .line 42
    .line 43
    const-string v5, "objectBoundingBox"

    .line 44
    .line 45
    if-eq v2, v3, :cond_5

    .line 46
    .line 47
    const/16 v3, 0x26

    .line 48
    .line 49
    if-eq v2, v3, :cond_2

    .line 50
    .line 51
    packed-switch v2, :pswitch_data_0

    .line 52
    .line 53
    .line 54
    goto/16 :goto_1

    .line 55
    .line 56
    :pswitch_0
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    iput-object v1, p1, Ll3/d$r;->r:Ll3/d$o;

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :pswitch_1
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    iput-object v1, p1, Ll3/d$r;->q:Ll3/d$o;

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :pswitch_2
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p1, Ll3/d$r;->s:Ll3/d$o;

    .line 75
    .line 76
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-nez v1, :cond_1

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_1
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 84
    .line 85
    const-string p2, "Invalid <mask> element. width cannot be negative"

    .line 86
    .line 87
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_2
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_3

    .line 96
    .line 97
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 98
    .line 99
    iput-object v1, p1, Ll3/d$r;->o:Ljava/lang/Boolean;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    if-eqz v1, :cond_4

    .line 107
    .line 108
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 109
    .line 110
    iput-object v1, p1, Ll3/d$r;->o:Ljava/lang/Boolean;

    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_4
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 114
    .line 115
    const-string p2, "Invalid value for attribute maskUnits"

    .line 116
    .line 117
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    throw p1

    .line 121
    :cond_5
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    if-eqz v2, :cond_6

    .line 126
    .line 127
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 128
    .line 129
    iput-object v1, p1, Ll3/d$r;->p:Ljava/lang/Boolean;

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_6
    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_7

    .line 137
    .line 138
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 139
    .line 140
    iput-object v1, p1, Ll3/d$r;->p:Ljava/lang/Boolean;

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_7
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 144
    .line 145
    const-string p2, "Invalid value for attribute maskContentUnits"

    .line 146
    .line 147
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    throw p1

    .line 151
    :cond_8
    invoke-static {v1}, Ll3/h;->c0(Ljava/lang/String;)Ll3/d$o;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    iput-object v1, p1, Ll3/d$r;->t:Ll3/d$o;

    .line 156
    .line 157
    invoke-virtual {v1}, Ll3/d$o;->h()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-nez v1, :cond_9

    .line 162
    .line 163
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_9
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 168
    .line 169
    const-string p2, "Invalid <mask> element. height cannot be negative"

    .line 170
    .line 171
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    throw p1

    .line 175
    :pswitch_data_0
    .packed-switch 0x52
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final y0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<pattern>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$x;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$x;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->M(Ll3/d$Q;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0, p1}, Ll3/h;->A(Ll3/d$x;Lorg/xml/sax/Attributes;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 42
    .line 43
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.method public final z(Ll3/d$u;Lorg/xml/sax/Attributes;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p2}, Lorg/xml/sax/Attributes;->getLength()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getValue(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {}, Ll3/h;->a()[I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {p2, v0}, Lorg/xml/sax/Attributes;->getLocalName(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-static {v3}, Ll3/h$a;->a(Ljava/lang/String;)Ll3/h$a;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    aget v2, v2, v3

    .line 34
    .line 35
    const/16 v3, 0xe

    .line 36
    .line 37
    if-eq v2, v3, :cond_3

    .line 38
    .line 39
    const/16 v3, 0x2c

    .line 40
    .line 41
    if-eq v2, v3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-static {v1}, Ll3/h;->U(Ljava/lang/String;)F

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iput-object v1, p1, Ll3/d$u;->p:Ljava/lang/Float;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    const/4 v2, 0x0

    .line 59
    cmpg-float v1, v1, v2

    .line 60
    .line 61
    if-ltz v1, :cond_2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 65
    .line 66
    const-string p2, "Invalid <path> element. pathLength cannot be negative"

    .line 67
    .line 68
    invoke-direct {p1, p2}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p1

    .line 72
    :cond_3
    invoke-static {v1}, Ll3/h;->i0(Ljava/lang/String;)Ll3/d$v;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    iput-object v1, p1, Ll3/d$u;->o:Ll3/d$v;

    .line 77
    .line 78
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 79
    .line 80
    goto :goto_0
.end method

.method public final z0(Lorg/xml/sax/Attributes;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xml/sax/SAXException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    const-string v1, "<polygon>"

    .line 5
    .line 6
    invoke-virtual {p0, v1, v0}, Ll3/h;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ll3/h;->b:Ll3/d$I;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Ll3/d$z;

    .line 14
    .line 15
    invoke-direct {v0}, Ll3/d$z;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Ll3/h;->a:Ll3/d;

    .line 19
    .line 20
    iput-object v1, v0, Ll3/d$M;->a:Ll3/d;

    .line 21
    .line 22
    iget-object v1, p0, Ll3/h;->b:Ll3/d$I;

    .line 23
    .line 24
    iput-object v1, v0, Ll3/d$M;->b:Ll3/d$I;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p1}, Ll3/h;->r(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, p1}, Ll3/h;->G(Ll3/d$K;Lorg/xml/sax/Attributes;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Ll3/h;->K(Ll3/d$m;Lorg/xml/sax/Attributes;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0, p1}, Ll3/h;->q(Ll3/d$F;Lorg/xml/sax/Attributes;)V

    .line 36
    .line 37
    .line 38
    const-string v1, "polygon"

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1, v1}, Ll3/h;->B(Ll3/d$y;Lorg/xml/sax/Attributes;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Ll3/h;->b:Ll3/d$I;

    .line 44
    .line 45
    invoke-interface {p1, v0}, Ll3/d$I;->a(Ll3/d$M;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    new-instance p1, Lorg/xml/sax/SAXException;

    .line 50
    .line 51
    const-string v0, "Invalid document. Root element must be <svg>"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lorg/xml/sax/SAXException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1
.end method

.class public final enum Lcom/apple/android/music/common/N;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/N$b;,
        Lcom/apple/android/music/common/N$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/common/N;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/common/N;

.field public static final enum INSTANCE:Lcom/apple/android/music/common/N;

.field private static final MAX_ALLOWED_ML_REQUEST_AT_A_TIME:I = 0xc8

.field private static final MIN_BUFFER_TIMEOUT:I = 0xc8


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final artistPidsWithoutArtwork:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final artworkErrorHandling:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Ljava/lang/Throwable;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/K;",
            ">;>;"
        }
    .end annotation
.end field

.field private artworkResultStream:LCh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LCh/a<",
            "Lcom/apple/android/music/common/K;",
            ">;"
        }
    .end annotation
.end field

.field private bindStreamInput:Lzh/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/d<",
            "Lcom/apple/android/music/common/N$b;",
            ">;"
        }
    .end annotation
.end field

.field private final capNumberOfRequests:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/O;",
            ">;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/O;",
            ">;>;"
        }
    .end annotation
.end field

.field private final initMLArtworkRequest:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Lcom/apple/android/music/common/O;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/O;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isArtworkNotEmpty:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/K;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isNotEmpty:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/O;",
            ">;>;"
        }
    .end annotation
.end field

.field private final networkCheck:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final processMLArtworkAndObserveResult:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Lcom/apple/android/music/common/O;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/K;",
            ">;>;"
        }
    .end annotation
.end field

.field private final queryAndSaveImageUrlsFromLibrary:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/K;",
            ">;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/K;",
            ">;>;"
        }
    .end annotation
.end field

.field private final queryImageUrlsFromLibraryInternal:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/K;",
            ">;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/K;",
            ">;>;"
        }
    .end annotation
.end field

.field private streamInput:Lzh/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/d<",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final unsatisfied4UpArtworkRequest:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final unsatisfiedArtworkRequest:LDh/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/h<",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final usePlaceholderOnRequest:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Lcom/apple/android/music/common/O;",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final useValidCached4UpArtwork:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Lcom/apple/android/music/common/O;",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final useValidCachedArtwork:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Lcom/apple/android/music/common/O;",
            "Lcom/apple/android/music/common/O;",
            ">;"
        }
    .end annotation
.end field

.field private final wrapperErrorHandling:LDh/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDh/g<",
            "Ljava/lang/Throwable;",
            "Lzh/c<",
            "Lcom/apple/android/music/common/O;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/N;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/common/N;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 7
    .line 8
    filled-new-array {v0}, [Lcom/apple/android/music/common/N;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Lcom/apple/android/music/common/N;->$VALUES:[Lcom/apple/android/music/common/N;

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v2, "INSTANCE"

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    const-class v2, Lcom/apple/android/music/common/N;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iput-object v2, v0, Lcom/apple/android/music/common/N;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iput-object v2, v0, Lcom/apple/android/music/common/N;->artistPidsWithoutArtwork:Ljava/util/Set;

    .line 22
    .line 23
    new-instance v2, LG8/e;

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v0, v4}, LG8/e;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    iput-object v2, v0, Lcom/apple/android/music/common/N;->useValidCachedArtwork:LDh/g;

    .line 30
    .line 31
    new-instance v5, LG8/g;

    .line 32
    .line 33
    const/4 v6, 0x5

    .line 34
    invoke-direct {v5, v0, v6}, LG8/g;-><init>(Ljava/lang/Object;I)V

    .line 35
    .line 36
    .line 37
    iput-object v5, v0, Lcom/apple/android/music/common/N;->unsatisfiedArtworkRequest:LDh/h;

    .line 38
    .line 39
    new-instance v7, LJ4/S;

    .line 40
    .line 41
    const/4 v8, 0x6

    .line 42
    invoke-direct {v7, v0, v8}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 43
    .line 44
    .line 45
    iput-object v7, v0, Lcom/apple/android/music/common/N;->isNotEmpty:LDh/h;

    .line 46
    .line 47
    new-instance v9, LG8/i;

    .line 48
    .line 49
    const/4 v10, 0x3

    .line 50
    invoke-direct {v9, v0, v10}, LG8/i;-><init>(Ljava/lang/Object;I)V

    .line 51
    .line 52
    .line 53
    iput-object v9, v0, Lcom/apple/android/music/common/N;->capNumberOfRequests:LDh/g;

    .line 54
    .line 55
    new-instance v11, LJ4/U;

    .line 56
    .line 57
    invoke-direct {v11, v0}, LJ4/U;-><init>(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iput-object v11, v0, Lcom/apple/android/music/common/N;->wrapperErrorHandling:LDh/g;

    .line 61
    .line 62
    new-instance v11, LG8/k;

    .line 63
    .line 64
    invoke-direct {v11, v0}, LG8/k;-><init>(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iput-object v11, v0, Lcom/apple/android/music/common/N;->initMLArtworkRequest:LDh/g;

    .line 68
    .line 69
    new-instance v12, LG8/l;

    .line 70
    .line 71
    invoke-direct {v12, v0, v10}, LG8/l;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    iput-object v12, v0, Lcom/apple/android/music/common/N;->useValidCached4UpArtwork:LDh/g;

    .line 75
    .line 76
    new-instance v13, LJ4/N0;

    .line 77
    .line 78
    invoke-direct {v13, v0, v8}, LJ4/N0;-><init>(Ljava/lang/Object;I)V

    .line 79
    .line 80
    .line 81
    iput-object v13, v0, Lcom/apple/android/music/common/N;->usePlaceholderOnRequest:LDh/g;

    .line 82
    .line 83
    new-instance v14, LJ4/Y;

    .line 84
    .line 85
    invoke-direct {v14, v0, v8}, LJ4/Y;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    iput-object v14, v0, Lcom/apple/android/music/common/N;->unsatisfied4UpArtworkRequest:LDh/h;

    .line 89
    .line 90
    new-instance v8, LJ3/t;

    .line 91
    .line 92
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 93
    .line 94
    .line 95
    iput-object v8, v0, Lcom/apple/android/music/common/N;->networkCheck:LDh/h;

    .line 96
    .line 97
    new-instance v15, LG8/p;

    .line 98
    .line 99
    invoke-direct {v15, v0, v10}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 100
    .line 101
    .line 102
    iput-object v15, v0, Lcom/apple/android/music/common/N;->processMLArtworkAndObserveResult:LDh/g;

    .line 103
    .line 104
    move/from16 v16, v3

    .line 105
    .line 106
    new-instance v3, LB3/b;

    .line 107
    .line 108
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object v3, v0, Lcom/apple/android/music/common/N;->isArtworkNotEmpty:LDh/h;

    .line 112
    .line 113
    new-instance v1, LI6/t;

    .line 114
    .line 115
    invoke-direct {v1, v0, v4}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 116
    .line 117
    .line 118
    iput-object v1, v0, Lcom/apple/android/music/common/N;->queryImageUrlsFromLibraryInternal:LDh/g;

    .line 119
    .line 120
    new-instance v1, LG8/v;

    .line 121
    .line 122
    invoke-direct {v1, v0}, LG8/v;-><init>(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iput-object v1, v0, Lcom/apple/android/music/common/N;->artworkErrorHandling:LDh/g;

    .line 126
    .line 127
    new-instance v4, LG8/w;

    .line 128
    .line 129
    invoke-direct {v4, v0, v10}, LG8/w;-><init>(Ljava/lang/Object;I)V

    .line 130
    .line 131
    .line 132
    iput-object v4, v0, Lcom/apple/android/music/common/N;->queryAndSaveImageUrlsFromLibrary:LDh/g;

    .line 133
    .line 134
    new-instance v10, LI3/u;

    .line 135
    .line 136
    invoke-direct {v10, v0}, LI3/u;-><init>(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    sget-object v6, Lzh/a;->LATEST:Lzh/a;

    .line 140
    .line 141
    invoke-static {v10, v6}, Lzh/c;->c(Lzh/e;Lzh/a;)LIh/e;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    new-instance v10, LIh/m;

    .line 146
    .line 147
    invoke-direct {v10, v6, v2}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 148
    .line 149
    .line 150
    new-instance v2, LI3/v;

    .line 151
    .line 152
    const/4 v6, 0x5

    .line 153
    invoke-direct {v2, v0, v6}, LI3/v;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    sget-object v6, Lzh/a;->BUFFER:Lzh/a;

    .line 157
    .line 158
    invoke-static {v2, v6}, Lzh/c;->c(Lzh/e;Lzh/a;)LIh/e;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    sget-object v6, LWh/a;->c:LOh/f;

    .line 163
    .line 164
    invoke-virtual {v2, v6}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 165
    .line 166
    .line 167
    move-result-object v2

    .line 168
    new-instance v6, LI3/w;

    .line 169
    .line 170
    move-object/from16 v18, v10

    .line 171
    .line 172
    const/4 v10, 0x1

    .line 173
    invoke-direct {v6, v0, v10}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 174
    .line 175
    .line 176
    new-instance v10, LIh/m;

    .line 177
    .line 178
    invoke-direct {v10, v2, v6}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 179
    .line 180
    .line 181
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    invoke-virtual {v10, v2}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    new-instance v6, LI/B0;

    .line 190
    .line 191
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 192
    .line 193
    .line 194
    new-instance v10, LIh/m;

    .line 195
    .line 196
    invoke-direct {v10, v2, v6}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 197
    .line 198
    .line 199
    const/4 v2, 0x2

    .line 200
    new-array v6, v2, [Lzk/a;

    .line 201
    .line 202
    aput-object v18, v6, v16

    .line 203
    .line 204
    const/16 v17, 0x1

    .line 205
    .line 206
    aput-object v10, v6, v17

    .line 207
    .line 208
    new-instance v10, LIh/i;

    .line 209
    .line 210
    invoke-direct {v10, v6}, LIh/i;-><init>([Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    sget-object v6, LFh/a;->a:LFh/a$h;

    .line 214
    .line 215
    move-object/from16 v16, v1

    .line 216
    .line 217
    sget v1, Lzh/c;->a:I

    .line 218
    .line 219
    invoke-virtual {v10, v6, v2, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 220
    .line 221
    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 224
    .line 225
    .line 226
    new-instance v6, LIh/g;

    .line 227
    .line 228
    invoke-direct {v6, v2, v5}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 229
    .line 230
    .line 231
    new-instance v2, LIh/p;

    .line 232
    .line 233
    invoke-direct {v2, v6}, LIh/b;-><init>(Lzh/c;)V

    .line 234
    .line 235
    .line 236
    new-instance v5, LJ3/n;

    .line 237
    .line 238
    const/4 v6, 0x5

    .line 239
    invoke-direct {v5, v0, v6}, LJ3/n;-><init>(Ljava/lang/Object;I)V

    .line 240
    .line 241
    .line 242
    new-instance v6, LIh/o;

    .line 243
    .line 244
    invoke-direct {v6, v2, v5}, LIh/o;-><init>(LIh/p;LJ3/n;)V

    .line 245
    .line 246
    .line 247
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 248
    .line 249
    move-object v2, v4

    .line 250
    const-wide/16 v4, 0xc8

    .line 251
    .line 252
    invoke-virtual {v6, v4, v5}, Lzh/c;->b(J)LIh/c;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    new-instance v5, LIh/g;

    .line 257
    .line 258
    invoke-direct {v5, v4, v7}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 259
    .line 260
    .line 261
    invoke-virtual {v5, v9, v1, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 262
    .line 263
    .line 264
    move-result-object v4

    .line 265
    invoke-virtual {v4, v11, v1, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 270
    .line 271
    .line 272
    new-instance v5, LIh/m;

    .line 273
    .line 274
    invoke-direct {v5, v4, v12}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 275
    .line 276
    .line 277
    new-instance v4, LIh/m;

    .line 278
    .line 279
    invoke-direct {v4, v5, v13}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 280
    .line 281
    .line 282
    new-instance v5, LIh/g;

    .line 283
    .line 284
    invoke-direct {v5, v4, v14}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 285
    .line 286
    .line 287
    new-instance v4, LIh/g;

    .line 288
    .line 289
    invoke-direct {v4, v5, v8}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v4, v15, v1, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 293
    .line 294
    .line 295
    move-result-object v4

    .line 296
    const-wide/16 v5, 0x64

    .line 297
    .line 298
    invoke-virtual {v4, v5, v6}, Lzh/c;->b(J)LIh/c;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    new-instance v5, LIh/g;

    .line 303
    .line 304
    invoke-direct {v5, v4, v3}, LIh/g;-><init>(Lzh/c;LDh/h;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5, v2, v1, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 312
    .line 313
    .line 314
    new-instance v2, LIh/q;

    .line 315
    .line 316
    move-object/from16 v3, v16

    .line 317
    .line 318
    invoke-direct {v2, v1, v3}, LIh/q;-><init>(Lzh/c;LDh/g;)V

    .line 319
    .line 320
    .line 321
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    invoke-virtual {v2, v1}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 326
    .line 327
    .line 328
    move-result-object v1

    .line 329
    invoke-virtual {v1}, Lzh/c;->f()LIh/r;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    iput-object v1, v0, Lcom/apple/android/music/common/N;->artworkResultStream:LCh/a;

    .line 334
    .line 335
    new-instance v0, LRh/d;

    .line 336
    .line 337
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1, v0}, LIh/r;->i(LDh/e;)V

    .line 341
    .line 342
    .line 343
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/N;LIh/e$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/N;->streamInput:Lzh/d;

    .line 2
    .line 3
    return-void
.end method

.method public static e(Lcom/apple/android/music/common/N;LIh/e$b;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    new-instance v0, LIh/e$i;

    .line 5
    .line 6
    invoke-direct {v0, p1}, LIh/e$i;-><init>(LIh/e$b;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/N;->bindStreamInput:Lzh/d;

    .line 10
    .line 11
    return-void
.end method

.method public static g(Lcom/apple/android/music/common/N;Lcom/apple/android/music/common/O;)LIh/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/N;->artworkResultStream:LCh/a;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lzh/c;->g(Lzh/f;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p1, Lcom/apple/android/music/common/O;->e:Ljava/util/ArrayList;

    .line 15
    .line 16
    const-string p1, "source is null"

    .line 17
    .line 18
    invoke-static {p0, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    new-instance p1, LIh/j;

    .line 22
    .line 23
    invoke-direct {p1, p0}, LIh/j;-><init>(Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-object p1
.end method

.method public static n(Lcom/apple/android/music/common/N;Ljava/util/List;ZLjava/util/ArrayList;Ljava/util/concurrent/CountDownLatch;Ljava/util/Map;)V
    .locals 15

    .line 1
    move-object/from16 v0, p5

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_c

    .line 15
    .line 16
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    check-cast v2, Lcom/apple/android/music/common/K;

    .line 21
    .line 22
    iget-wide v3, v2, Lcom/apple/android/music/common/K;->a:J

    .line 23
    .line 24
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x1

    .line 34
    const/4 v7, 0x6

    .line 35
    if-eqz v4, :cond_5

    .line 36
    .line 37
    :try_start_0
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Ljava/util/Vector;

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/util/Vector;->iterator()Ljava/util/Iterator;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    :cond_1
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_0

    .line 52
    .line 53
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v8

    .line 57
    check-cast v8, Lv6/a$a;

    .line 58
    .line 59
    iget-object v9, v8, Lv6/a$a;->b:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    .line 61
    iget-object v10, v8, Lv6/a$a;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 62
    .line 63
    :try_start_1
    invoke-static {v9, v6}, Li7/e;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v9

    .line 67
    iget-object v11, v8, Lv6/a$a;->a:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v12, v2, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 70
    .line 71
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    iget-object v8, v8, Lv6/a$a;->b:Ljava/lang/String;

    .line 78
    .line 79
    if-eqz v8, :cond_2

    .line 80
    .line 81
    invoke-static {v8}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    if-eqz v8, :cond_2

    .line 86
    .line 87
    move v8, v6

    .line 88
    goto :goto_2

    .line 89
    :cond_2
    move v8, v5

    .line 90
    :goto_2
    if-eqz v8, :cond_1

    .line 91
    .line 92
    iget-wide v13, v2, Lcom/apple/android/music/common/K;->a:J

    .line 93
    .line 94
    invoke-static {v13, v14, v11, v10}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v8

    .line 98
    if-eqz v8, :cond_3

    .line 99
    .line 100
    sget-object v11, Li7/j;->INSTANCE:Li7/j;

    .line 101
    .line 102
    invoke-virtual {v11, v8, v9}, Li7/j;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    :cond_3
    iget v8, v2, Lcom/apple/android/music/common/K;->c:I

    .line 106
    .line 107
    if-ne v8, v7, :cond_4

    .line 108
    .line 109
    sget-object v8, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 110
    .line 111
    if-ne v10, v8, :cond_4

    .line 112
    .line 113
    sget-object v8, Li7/j;->INSTANCE:Li7/j;

    .line 114
    .line 115
    invoke-virtual {v8, v3, v9}, Li7/j;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    if-ne v10, v12, :cond_1

    .line 119
    .line 120
    iput-object v9, v2, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :catch_0
    :cond_5
    iget v4, v2, Lcom/apple/android/music/common/K;->c:I

    .line 124
    .line 125
    const/4 v8, 0x3

    .line 126
    if-ne v4, v8, :cond_a

    .line 127
    .line 128
    iget-wide v8, v2, Lcom/apple/android/music/common/K;->b:J

    .line 129
    .line 130
    const-wide/16 v10, 0x0

    .line 131
    .line 132
    cmp-long v4, v8, v10

    .line 133
    .line 134
    if-eqz v4, :cond_a

    .line 135
    .line 136
    invoke-static {v6, v8, v9}, LF9/o;->h(IJ)LM6/d;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    :try_start_2
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    invoke-static {v8, v5}, Lcom/apple/android/music/common/N;->z(Ljava/util/List;Z)Lzh/m;

    .line 145
    .line 146
    .line 147
    move-result-object v8

    .line 148
    invoke-virtual {v8}, Lzh/m;->d()Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    check-cast v8, Ljava/util/Map;

    .line 153
    .line 154
    iget-wide v9, v2, Lcom/apple/android/music/common/K;->b:J

    .line 155
    .line 156
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v9

    .line 160
    invoke-interface {v8, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result v10

    .line 164
    if-eqz v10, :cond_9

    .line 165
    .line 166
    invoke-interface {v8, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v8

    .line 170
    check-cast v8, Ljava/util/Vector;

    .line 171
    .line 172
    invoke-virtual {v8}, Ljava/util/Vector;->iterator()Ljava/util/Iterator;

    .line 173
    .line 174
    .line 175
    move-result-object v8

    .line 176
    :cond_6
    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 177
    .line 178
    .line 179
    move-result v9

    .line 180
    if-eqz v9, :cond_8

    .line 181
    .line 182
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    check-cast v9, Lv6/a$a;

    .line 187
    .line 188
    iget-object v10, v9, Lv6/a$a;->b:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 189
    .line 190
    iget-object v11, v9, Lv6/a$a;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 191
    .line 192
    :try_start_3
    invoke-static {v10, v6}, Li7/e;->b(Ljava/lang/String;Z)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    iget-object v12, v2, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 197
    .line 198
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    iget-object v13, v9, Lv6/a$a;->b:Ljava/lang/String;

    .line 202
    .line 203
    if-eqz v13, :cond_7

    .line 204
    .line 205
    invoke-static {v13}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 206
    .line 207
    .line 208
    move-result v13

    .line 209
    if-eqz v13, :cond_7

    .line 210
    .line 211
    move v13, v6

    .line 212
    goto :goto_4

    .line 213
    :cond_7
    move v13, v5

    .line 214
    :goto_4
    if-eqz v13, :cond_6

    .line 215
    .line 216
    iget-wide v13, v2, Lcom/apple/android/music/common/K;->b:J

    .line 217
    .line 218
    iget-object v9, v9, Lv6/a$a;->a:Ljava/lang/String;

    .line 219
    .line 220
    invoke-static {v13, v14, v9, v11}, Lcom/apple/android/music/common/N;->q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v9

    .line 224
    sget-object v13, Li7/j;->INSTANCE:Li7/j;

    .line 225
    .line 226
    invoke-virtual {v13, v9, v10}, Li7/j;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    if-ne v11, v12, :cond_6

    .line 230
    .line 231
    iput-object v10, v2, Lcom/apple/android/music/common/K;->d:Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :catchall_0
    move-exception v0

    .line 235
    move-object p0, v0

    .line 236
    goto :goto_5

    .line 237
    :cond_8
    invoke-virtual {v4}, LM6/d;->d()V

    .line 238
    .line 239
    .line 240
    goto/16 :goto_0

    .line 241
    .line 242
    :catch_1
    :cond_9
    invoke-virtual {v4}, LM6/d;->d()V

    .line 243
    .line 244
    .line 245
    goto :goto_6

    .line 246
    :goto_5
    invoke-virtual {v4}, LM6/d;->d()V

    .line 247
    .line 248
    .line 249
    throw p0

    .line 250
    :cond_a
    :goto_6
    if-eqz p2, :cond_b

    .line 251
    .line 252
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    move-result v3

    .line 256
    if-nez v3, :cond_b

    .line 257
    .line 258
    iget v3, v2, Lcom/apple/android/music/common/K;->c:I

    .line 259
    .line 260
    if-ne v3, v7, :cond_b

    .line 261
    .line 262
    iget-object v3, v2, Lcom/apple/android/music/common/K;->h:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 263
    .line 264
    sget-object v4, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 265
    .line 266
    if-ne v3, v4, :cond_b

    .line 267
    .line 268
    iget-object v3, p0, Lcom/apple/android/music/common/N;->artistPidsWithoutArtwork:Ljava/util/Set;

    .line 269
    .line 270
    iget-wide v6, v2, Lcom/apple/android/music/common/K;->a:J

    .line 271
    .line 272
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 273
    .line 274
    .line 275
    move-result-object v4

    .line 276
    invoke-interface {v3, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    :cond_b
    iput-boolean v5, v2, Lcom/apple/android/music/common/K;->f:Z

    .line 280
    .line 281
    goto/16 :goto_0

    .line 282
    .line 283
    :cond_c
    invoke-virtual/range {p3 .. p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 284
    .line 285
    .line 286
    move-result-object p0

    .line 287
    :goto_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    if-eqz v0, :cond_d

    .line 292
    .line 293
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    check-cast v0, LM6/d;

    .line 298
    .line 299
    invoke-virtual {v0}, LM6/d;->d()V

    .line 300
    .line 301
    .line 302
    goto :goto_7

    .line 303
    :cond_d
    invoke-virtual/range {p4 .. p4}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 304
    .line 305
    .line 306
    return-void
.end method

.method public static o(Lcom/apple/android/music/common/N;Lcom/apple/android/music/common/O;)LIh/q;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 15
    .line 16
    .line 17
    new-instance v0, LIh/l;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LIh/l;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object p1, LWh/a;->c:LOh/f;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, LJ3/v;

    .line 29
    .line 30
    const/4 v1, 0x3

    .line 31
    invoke-direct {v0, v1}, LJ3/v;-><init>(I)V

    .line 32
    .line 33
    .line 34
    new-instance v1, LIh/m;

    .line 35
    .line 36
    invoke-direct {v1, p1, v0}, LIh/m;-><init>(Lzh/c;LDh/g;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/music/common/N;->wrapperErrorHandling:LDh/g;

    .line 40
    .line 41
    const-string p1, "fallbackSupplier is null"

    .line 42
    .line 43
    invoke-static {p0, p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    new-instance p1, LIh/q;

    .line 47
    .line 48
    invoke-direct {p1, v1, p0}, LIh/q;-><init>(Lzh/c;LDh/g;)V

    .line 49
    .line 50
    .line 51
    return-object p1
.end method

.method public static p(Lcom/apple/android/music/common/N;Ljava/util/List;)LIh/q;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const-string v0, "item is null"

    .line 5
    .line 6
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    new-instance v0, LIh/l;

    .line 10
    .line 11
    invoke-direct {v0, p1}, LIh/l;-><init>(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LWh/a;->c:LOh/f;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Lzh/c;->e(Lzh/l;)LIh/n;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/apple/android/music/common/N;->queryImageUrlsFromLibraryInternal:LDh/g;

    .line 21
    .line 22
    sget v1, Lzh/c;->a:I

    .line 23
    .line 24
    invoke-virtual {p1, v0, v1, v1}, Lzh/c;->d(LDh/g;II)Lzh/c;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object p0, p0, Lcom/apple/android/music/common/N;->artworkErrorHandling:LDh/g;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const-string v0, "fallbackSupplier is null"

    .line 34
    .line 35
    invoke-static {p0, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    new-instance v0, LIh/q;

    .line 39
    .line 40
    invoke-direct {v0, p1, p0}, LIh/q;-><init>(Lzh/c;LDh/g;)V

    .line 41
    .line 42
    .line 43
    return-object v0
.end method

.method public static q(JLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/common/N;->r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p1, "_"

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p4}, Lcom/apple/android/music/model/ArtworkVariantType;->getValue()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_0
    const/4 p0, 0x0

    .line 39
    return-object p0
.end method

.method public static s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    :try_start_0
    invoke-static {p0}, Lcom/apple/android/music/common/N;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_1

    .line 9
    .line 10
    sget-object v0, Li7/j;->INSTANCE:Li7/j;

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p0

    .line 17
    :catch_0
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public static t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getFetchableArtworkToken()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-static {v0, v2}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    const-wide/16 v4, 0x0

    .line 19
    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    invoke-static {v0, v3}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_4

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 41
    .line 42
    .line 43
    move-result-wide v4

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    instance-of v3, v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AlbumLibraryAttributes;->getRepresentativeItemPersistentId()J

    .line 56
    .line 57
    .line 58
    move-result-wide v4

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 71
    .line 72
    .line 73
    move-result-wide v4

    .line 74
    :cond_4
    :goto_1
    if-eqz v1, :cond_5

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_5

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_5
    const/4 v2, 0x0

    .line 84
    :goto_2
    sget-object p0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 85
    .line 86
    invoke-static {v2, v4, v5, v1, p0}, Lcom/apple/android/music/common/N;->r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0
.end method

.method public static u(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 14
    .line 15
    .line 16
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_0

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Ljava/util/Map$Entry;

    .line 39
    .line 40
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/lang/String;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/common/N;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/common/N;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/common/N;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/N;->$VALUES:[Lcom/apple/android/music/common/N;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/common/N;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/common/N;

    .line 8
    .line 9
    return-object v0
.end method

.method public static z(Ljava/util/List;Z)Lzh/m;
    .locals 3

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, LF9/o;->t()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eqz p0, :cond_2

    .line 13
    .line 14
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->Screenshot:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object p1, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->Unknown:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 31
    .line 32
    :goto_0
    const/4 v2, 0x1

    .line 33
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 34
    .line 35
    invoke-virtual {v1, p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    new-instance v1, LH6/b;

    .line 40
    .line 41
    const/4 v2, 0x4

    .line 42
    invoke-direct {v1, p0, v2, v0}, LH6/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_2
    :goto_1
    invoke-static {v0}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0
.end method


# virtual methods
.method public final v(Lcom/apple/android/music/common/O;Lcom/apple/android/music/common/N$a;)V
    .locals 17

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    const-string v2, "error url"

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/apple/android/music/common/O;->c:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/N$a;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-static {v4, v3}, Lq8/G0;->h(Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x1

    .line 33
    const/16 v6, 0x24

    .line 34
    .line 35
    if-eq v4, v5, :cond_2

    .line 36
    .line 37
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    if-ne v4, v6, :cond_1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 45
    .line 46
    .line 47
    move-result-wide v7

    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getCollectionPersistentId()J

    .line 50
    .line 51
    .line 52
    move-result-wide v7

    .line 53
    :goto_1
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 57
    .line 58
    .line 59
    invoke-static {v3, v5}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    const/4 v9, 0x4

    .line 64
    if-nez v4, :cond_3

    .line 65
    .line 66
    invoke-static {v3, v9}, Lcom/apple/android/music/model/Album;->isRepresentingMediaType(Lcom/apple/android/music/model/CollectionItemView;I)Z

    .line 67
    .line 68
    .line 69
    move-result v4

    .line 70
    if-eqz v4, :cond_5

    .line 71
    .line 72
    :cond_3
    instance-of v4, v3, Lcom/apple/android/music/model/extensions/Delegator;

    .line 73
    .line 74
    if-eqz v4, :cond_4

    .line 75
    .line 76
    move-object v4, v3

    .line 77
    check-cast v4, Lcom/apple/android/music/model/extensions/Delegator;

    .line 78
    .line 79
    invoke-interface {v4}, Lcom/apple/android/music/model/extensions/Delegator;->getDelegate()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move-object v4, v3

    .line 85
    :goto_2
    instance-of v10, v4, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 86
    .line 87
    if-eqz v10, :cond_5

    .line 88
    .line 89
    check-cast v4, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 90
    .line 91
    invoke-virtual {v4}, Lcom/apple/android/music/model/AlbumCollectionItem;->getRepresentativeItemPersistentID()J

    .line 92
    .line 93
    .line 94
    move-result-wide v7

    .line 95
    :cond_5
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    const/4 v10, 0x0

    .line 100
    if-ne v4, v9, :cond_8

    .line 101
    .line 102
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    sget-object v11, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 107
    .line 108
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    .line 114
    .line 115
    invoke-static {v11}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-nez v4, :cond_8

    .line 120
    .line 121
    :try_start_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-interface {v4, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Ljava/lang/String;

    .line 130
    .line 131
    if-eqz v4, :cond_6

    .line 132
    .line 133
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 134
    .line 135
    .line 136
    move-result v11

    .line 137
    if-nez v11, :cond_6

    .line 138
    .line 139
    move v11, v5

    .line 140
    goto :goto_3

    .line 141
    :cond_6
    move v11, v10

    .line 142
    :goto_3
    invoke-static {v11, v7, v8, v4, v0}, Lcom/apple/android/music/common/N;->r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    if-eqz v4, :cond_7

    .line 147
    .line 148
    sget-object v11, Li7/j;->INSTANCE:Li7/j;

    .line 149
    .line 150
    invoke-virtual {v11, v4}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 154
    if-eqz v4, :cond_7

    .line 155
    .line 156
    move v4, v5

    .line 157
    goto :goto_4

    .line 158
    :catch_0
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    :cond_7
    move v4, v10

    .line 162
    :goto_4
    xor-int/2addr v4, v5

    .line 163
    goto :goto_5

    .line 164
    :cond_8
    move v4, v10

    .line 165
    :goto_5
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    if-ne v11, v9, :cond_9

    .line 170
    .line 171
    if-eqz v4, :cond_a

    .line 172
    .line 173
    :cond_9
    invoke-static {v7, v8}, Li7/a;->i(J)Z

    .line 174
    .line 175
    .line 176
    move-result v4

    .line 177
    if-eqz v4, :cond_a

    .line 178
    .line 179
    invoke-static {v7, v8}, Li7/a;->f(J)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_a
    const/4 v4, 0x0

    .line 191
    :try_start_1
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 192
    .line 193
    .line 194
    move-result-object v9

    .line 195
    invoke-interface {v9, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    check-cast v9, Ljava/lang/String;

    .line 200
    .line 201
    if-eqz v9, :cond_b

    .line 202
    .line 203
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    if-nez v11, :cond_b

    .line 208
    .line 209
    move v11, v5

    .line 210
    goto :goto_6

    .line 211
    :cond_b
    move v11, v10

    .line 212
    :goto_6
    invoke-static {v11, v7, v8, v9, v0}, Lcom/apple/android/music/common/N;->r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v12

    .line 216
    if-eqz v12, :cond_c

    .line 217
    .line 218
    sget-object v13, Li7/j;->INSTANCE:Li7/j;

    .line 219
    .line 220
    invoke-virtual {v13, v12}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v13

    .line 224
    goto :goto_7

    .line 225
    :cond_c
    move-object v13, v4

    .line 226
    :goto_7
    if-eqz v13, :cond_d

    .line 227
    .line 228
    invoke-static {v13}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 229
    .line 230
    .line 231
    move-result v14

    .line 232
    if-eqz v14, :cond_d

    .line 233
    .line 234
    invoke-interface {v1, v13, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v1, v12, v0}, Lcom/apple/android/music/common/N$a;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 238
    .line 239
    .line 240
    goto/16 :goto_b

    .line 241
    .line 242
    :cond_d
    sget-object v13, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 243
    .line 244
    if-ne v0, v13, :cond_e

    .line 245
    .line 246
    sget-object v14, Li7/j;->INSTANCE:Li7/j;

    .line 247
    .line 248
    invoke-virtual {v14, v7, v8}, Li7/j;->p(J)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v14

    .line 252
    goto :goto_8

    .line 253
    :cond_e
    move-object v14, v4

    .line 254
    :goto_8
    invoke-static {v14}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 255
    .line 256
    .line 257
    move-result v15

    .line 258
    if-nez v15, :cond_f

    .line 259
    .line 260
    if-eqz v12, :cond_f

    .line 261
    .line 262
    sget-object v14, Li7/j;->INSTANCE:Li7/j;

    .line 263
    .line 264
    invoke-virtual {v14, v12}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v14

    .line 268
    :cond_f
    const/4 v15, 0x6

    .line 269
    if-eqz v14, :cond_11

    .line 270
    .line 271
    invoke-static {v14}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 272
    .line 273
    .line 274
    move-result v16

    .line 275
    if-eqz v16, :cond_11

    .line 276
    .line 277
    invoke-interface {v1, v14, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 278
    .line 279
    .line 280
    if-nez v12, :cond_10

    .line 281
    .line 282
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    if-ne v9, v15, :cond_10

    .line 287
    .line 288
    invoke-static {v7, v8}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v9

    .line 292
    goto :goto_9

    .line 293
    :cond_10
    move-object v9, v12

    .line 294
    :goto_9
    invoke-interface {v1, v9, v0}, Lcom/apple/android/music/common/N$a;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 295
    .line 296
    .line 297
    if-eqz v11, :cond_14

    .line 298
    .line 299
    sget-object v9, Li7/j;->INSTANCE:Li7/j;

    .line 300
    .line 301
    invoke-virtual {v9, v7, v8}, Li7/j;->u(J)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v9, v12, v14}, Li7/j;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    goto :goto_b

    .line 308
    :cond_11
    if-eqz v11, :cond_13

    .line 309
    .line 310
    invoke-static {v9}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 311
    .line 312
    .line 313
    move-result-object v11

    .line 314
    if-eqz v11, :cond_12

    .line 315
    .line 316
    const-string v12, "file"

    .line 317
    .line 318
    invoke-virtual {v11}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v11

    .line 322
    invoke-virtual {v12, v11}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 323
    .line 324
    .line 325
    move-result v11

    .line 326
    if-eqz v11, :cond_12

    .line 327
    .line 328
    goto :goto_a

    .line 329
    :cond_12
    invoke-static {v9}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 330
    .line 331
    .line 332
    move-result v11

    .line 333
    if-eqz v11, :cond_13

    .line 334
    .line 335
    :goto_a
    invoke-interface {v1, v9, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 336
    .line 337
    .line 338
    goto :goto_b

    .line 339
    :cond_13
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 340
    .line 341
    .line 342
    move-result v9

    .line 343
    if-ne v9, v15, :cond_14

    .line 344
    .line 345
    if-ne v0, v13, :cond_14

    .line 346
    .line 347
    move-object/from16 v9, p0

    .line 348
    .line 349
    iget-object v9, v9, Lcom/apple/android/music/common/N;->artistPidsWithoutArtwork:Ljava/util/Set;

    .line 350
    .line 351
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 352
    .line 353
    .line 354
    move-result-object v11

    .line 355
    invoke-interface {v9, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 356
    .line 357
    .line 358
    move-result v9

    .line 359
    if-eqz v9, :cond_14

    .line 360
    .line 361
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 362
    .line 363
    .line 364
    goto :goto_b

    .line 365
    :catch_1
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 366
    .line 367
    .line 368
    :cond_14
    :goto_b
    invoke-interface {v1, v0}, Lcom/apple/android/music/common/N$a;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v2

    .line 372
    if-nez v2, :cond_19

    .line 373
    .line 374
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 375
    .line 376
    .line 377
    move-result v2

    .line 378
    if-eq v2, v5, :cond_15

    .line 379
    .line 380
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 381
    .line 382
    .line 383
    move-result v2

    .line 384
    if-ne v2, v6, :cond_19

    .line 385
    .line 386
    :cond_15
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 387
    .line 388
    .line 389
    move-result-wide v11

    .line 390
    const-wide/16 v13, 0x0

    .line 391
    .line 392
    cmp-long v2, v11, v13

    .line 393
    .line 394
    if-eqz v2, :cond_19

    .line 395
    .line 396
    cmp-long v2, v11, v7

    .line 397
    .line 398
    if-eqz v2, :cond_19

    .line 399
    .line 400
    invoke-static {v11, v12}, Li7/a;->i(J)Z

    .line 401
    .line 402
    .line 403
    move-result v2

    .line 404
    if-eqz v2, :cond_16

    .line 405
    .line 406
    invoke-static {v11, v12}, Li7/a;->f(J)Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v2

    .line 410
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 414
    .line 415
    .line 416
    return-void

    .line 417
    :cond_16
    :try_start_2
    invoke-interface {v3}, Lcom/apple/android/music/model/CollectionItemView;->getAllArtworkTokens()Ljava/util/Map;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object v2

    .line 425
    check-cast v2, Ljava/lang/String;

    .line 426
    .line 427
    if-eqz v2, :cond_17

    .line 428
    .line 429
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    if-nez v3, :cond_17

    .line 434
    .line 435
    goto :goto_c

    .line 436
    :cond_17
    move v5, v10

    .line 437
    :goto_c
    invoke-static {v5, v11, v12, v2, v0}, Lcom/apple/android/music/common/N;->r(ZJLjava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 438
    .line 439
    .line 440
    move-result-object v2

    .line 441
    if-eqz v2, :cond_18

    .line 442
    .line 443
    sget-object v3, Li7/j;->INSTANCE:Li7/j;

    .line 444
    .line 445
    invoke-virtual {v3, v2}, Li7/j;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v4

    .line 449
    :cond_18
    if-eqz v4, :cond_19

    .line 450
    .line 451
    invoke-static {v4}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    .line 452
    .line 453
    .line 454
    move-result v3

    .line 455
    if-eqz v3, :cond_19

    .line 456
    .line 457
    invoke-interface {v1, v4, v0}, Lcom/apple/android/music/common/N$a;->setImageUrl(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 458
    .line 459
    .line 460
    invoke-interface {v1, v2, v0}, Lcom/apple/android/music/common/N$a;->setImageUrlCacheKey(Ljava/lang/String;Lcom/apple/android/music/model/ArtworkVariantType;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 461
    .line 462
    .line 463
    :catch_2
    :cond_19
    return-void
.end method

.method public final w(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/model/ArtworkVariantType;->DEFAULT:Lcom/apple/android/music/model/ArtworkVariantType;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/music/common/N;->x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final x(Lcom/apple/android/music/model/extensions/DelegatingCollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Lcom/apple/android/music/common/N;->u(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/N;->streamInput:Lzh/d;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/O;

    .line 7
    .line 8
    invoke-direct {v0, p1, p2}, Lcom/apple/android/music/common/O;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, v0}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final y(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V
    .locals 2

    .line 1
    invoke-static {p1, p2}, Lcom/apple/android/music/common/N;->u(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/common/N;->bindStreamInput:Lzh/d;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/common/N$b;

    .line 7
    .line 8
    new-instance v1, Lcom/apple/android/music/common/O;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, Lcom/apple/android/music/common/O;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/ArtworkVariantType;)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, p2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl(Lcom/apple/android/music/model/ArtworkVariantType;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-direct {v0, v1, p1}, Lcom/apple/android/music/common/N$b;-><init>(Lcom/apple/android/music/common/O;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-interface {p0, v0}, Lzh/b;->c(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.class public final Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Z

.field public final synthetic c:J

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ZJLz0/t0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "ZJ",
            "Lz0/t0<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->b:Z

    .line 7
    .line 8
    iput-wide p5, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->c:J

    .line 9
    .line 10
    iput-object p7, p0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS/A;

    .line 6
    .line 7
    move-object/from16 v15, p2

    .line 8
    .line 9
    check-cast v15, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const-string v3, "$this$Card"

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v2, 0x11

    .line 25
    .line 26
    const/16 v2, 0x10

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_5

    .line 41
    .line 42
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 43
    .line 44
    const/high16 v2, 0x3f800000    # 1.0f

    .line 45
    .line 46
    invoke-static {v1, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v3, v2}, LS/f1;->c(LO0/i;F)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget-object v3, LO0/c$a;->e:LO0/e;

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    invoke-static {v3, v4}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-interface {v15}, Lz0/n;->m()J

    .line 62
    .line 63
    .line 64
    move-result-wide v5

    .line 65
    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    invoke-interface {v15}, Lz0/n;->q()Lz0/J0;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-static {v2, v15}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 78
    .line 79
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 83
    .line 84
    invoke-interface {v15}, Lz0/n;->k()Lz0/c;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    if-eqz v8, :cond_a

    .line 89
    .line 90
    invoke-interface {v15}, Lz0/n;->G()V

    .line 91
    .line 92
    .line 93
    invoke-interface {v15}, Lz0/n;->g()Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-eqz v8, :cond_2

    .line 98
    .line 99
    invoke-interface {v15, v7}, Lz0/n;->H(Loi/a;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    invoke-interface {v15}, Lz0/n;->r()V

    .line 104
    .line 105
    .line 106
    :goto_1
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 107
    .line 108
    invoke-static {v3, v7, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 112
    .line 113
    invoke-static {v6, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 114
    .line 115
    .line 116
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 121
    .line 122
    invoke-static {v15, v3, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 123
    .line 124
    .line 125
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 126
    .line 127
    invoke-static {v15, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 128
    .line 129
    .line 130
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 131
    .line 132
    invoke-static {v2, v3, v15}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    iget-object v2, v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 136
    .line 137
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 138
    .line 139
    .line 140
    sget-object v3, LRb/n;->d:Lz0/E1;

    .line 141
    .line 142
    invoke-interface {v15, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Lbc/a;

    .line 147
    .line 148
    iget-wide v5, v3, Lbc/a;->X:J

    .line 149
    .line 150
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    new-instance v8, Landroid/graphics/drawable/ColorDrawable;

    .line 155
    .line 156
    invoke-direct {v8, v3}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageAspectRatio()F

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    invoke-static {v1, v3, v4}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    const v3, 0x273f54b

    .line 168
    .line 169
    .line 170
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    const/4 v5, 0x2

    .line 178
    if-eq v3, v5, :cond_4

    .line 179
    .line 180
    const/4 v6, 0x6

    .line 181
    if-eq v3, v6, :cond_3

    .line 182
    .line 183
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 184
    .line 185
    invoke-interface {v15, v3}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    check-cast v3, Lbc/f;

    .line 190
    .line 191
    iget-object v3, v3, Lbc/f;->g:La0/g;

    .line 192
    .line 193
    goto :goto_2

    .line 194
    :cond_3
    sget-object v3, La0/h;->a:La0/g;

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_4
    sget-object v3, LV0/a0;->a:LV0/a0$a;

    .line 198
    .line 199
    :goto_2
    invoke-interface {v15}, Lz0/n;->J()V

    .line 200
    .line 201
    .line 202
    invoke-static {v1, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    if-ne v3, v5, :cond_5

    .line 211
    .line 212
    sget-object v3, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 213
    .line 214
    invoke-virtual {v3}, Lj7/a;->a()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v3

    .line 218
    goto :goto_3

    .line 219
    :cond_5
    sget-object v3, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 220
    .line 221
    invoke-virtual {v3}, Lj7/a;->a()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    :goto_3
    iget-object v6, v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->d:Lz0/t0;

    .line 226
    .line 227
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v7

    .line 231
    check-cast v7, Ljava/lang/String;

    .line 232
    .line 233
    iget-boolean v9, v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->b:Z

    .line 234
    .line 235
    if-eqz v9, :cond_6

    .line 236
    .line 237
    sget-object v5, Lm1/k$a;->d:Lm1/k$a$d;

    .line 238
    .line 239
    goto :goto_4

    .line 240
    :cond_6
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    if-ne v9, v5, :cond_7

    .line 245
    .line 246
    sget-object v5, Lm1/k$a;->a:Lm1/k$a$a;

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_7
    sget-object v5, Lm1/k$a;->b:Lm1/k$a$e;

    .line 250
    .line 251
    :goto_4
    invoke-static {v2}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    invoke-static {v9, v15, v4}, Lu1/c;->a(ILz0/n;I)LZ0/c;

    .line 256
    .line 257
    .line 258
    move-result-object v12

    .line 259
    new-instance v13, LU0/f;

    .line 260
    .line 261
    iget-wide v9, v0, Lcom/apple/android/music/library3/librarypin/LibraryPinKt$a;->c:J

    .line 262
    .line 263
    invoke-direct {v13, v9, v10}, LU0/f;-><init>(J)V

    .line 264
    .line 265
    .line 266
    const v0, -0x535266f

    .line 267
    .line 268
    .line 269
    invoke-interface {v15, v0}, Lz0/n;->P(I)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v15, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v0

    .line 276
    invoke-interface {v15, v6}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 277
    .line 278
    .line 279
    move-result v4

    .line 280
    or-int/2addr v0, v4

    .line 281
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v4

    .line 285
    if-nez v0, :cond_8

    .line 286
    .line 287
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 288
    .line 289
    if-ne v4, v0, :cond_9

    .line 290
    .line 291
    :cond_8
    new-instance v4, LW/u;

    .line 292
    .line 293
    const/4 v0, 0x1

    .line 294
    invoke-direct {v4, v2, v0, v6}, LW/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 295
    .line 296
    .line 297
    invoke-interface {v15, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 298
    .line 299
    .line 300
    :cond_9
    move-object v14, v4

    .line 301
    check-cast v14, Loi/l;

    .line 302
    .line 303
    invoke-interface {v15}, Lz0/n;->J()V

    .line 304
    .line 305
    .line 306
    const/16 v17, 0x8

    .line 307
    .line 308
    const/16 v18, 0x292

    .line 309
    .line 310
    move-object v4, v7

    .line 311
    move-object v7, v5

    .line 312
    move-object v5, v3

    .line 313
    const/4 v3, 0x0

    .line 314
    const/4 v6, 0x0

    .line 315
    const/4 v9, 0x0

    .line 316
    const/4 v10, 0x3

    .line 317
    const/4 v11, 0x0

    .line 318
    const/16 v16, 0x0

    .line 319
    .line 320
    move-object v2, v1

    .line 321
    invoke-static/range {v2 .. v18}, LSb/F0;->a(LO0/i;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lm1/k;Landroid/graphics/drawable/ColorDrawable;LV0/B;ILjava/util/List;LZ0/c;LU0/f;Loi/l;Lz0/n;III)V

    .line 322
    .line 323
    .line 324
    invoke-interface {v15}, Lz0/n;->u()V

    .line 325
    .line 326
    .line 327
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 328
    .line 329
    return-object v0

    .line 330
    :cond_a
    invoke-static {}, LNj/K;->g()V

    .line 331
    .line 332
    .line 333
    const/4 v0, 0x0

    .line 334
    throw v0
.end method

.class public final Lla/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:Lla/d;

.field public final synthetic a:LN8/d;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:LW8/c;

.field public final synthetic x:I

.field public final synthetic y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LN8/d;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;LW8/c;ILjava/util/List;Lla/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;>;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "LW8/c;",
            "I",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lla/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/Y;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/Y;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lla/Y;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lla/Y;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lla/Y;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lla/Y;->f:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 15
    .line 16
    iput-object p7, p0, Lla/Y;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 17
    .line 18
    iput-object p8, p0, Lla/Y;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, Lla/Y;->j:Ljava/util/Map;

    .line 21
    .line 22
    iput-object p10, p0, Lla/Y;->k:Ljava/util/List;

    .line 23
    .line 24
    iput-object p11, p0, Lla/Y;->l:LW8/c;

    .line 25
    .line 26
    iput p12, p0, Lla/Y;->x:I

    .line 27
    .line 28
    iput-object p13, p0, Lla/Y;->y:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object p14, p0, Lla/Y;->H:Lla/d;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v17, p2

    .line 8
    .line 9
    check-cast v17, Lz0/n;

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
    const-string v3, "$this$item"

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
    invoke-interface/range {v17 .. v17}, Lz0/n;->j()Z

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
    invoke-interface/range {v17 .. v17}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_7

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lla/Y;->b:Ljava/lang/String;

    .line 43
    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    const-string v2, ""

    .line 47
    .line 48
    move-object v3, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    move-object v3, v1

    .line 51
    :goto_1
    iget-object v2, v0, Lla/Y;->a:LN8/d;

    .line 52
    .line 53
    iget v4, v0, Lla/Y;->c:I

    .line 54
    .line 55
    iget-object v5, v0, Lla/Y;->d:Ljava/lang/String;

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    move-object/from16 v6, v17

    .line 59
    .line 60
    invoke-static/range {v2 .. v7}, Lla/I;->f(LN8/d;Ljava/lang/String;ILjava/lang/String;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    const v2, 0x2dae8fa8

    .line 64
    .line 65
    .line 66
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 67
    .line 68
    .line 69
    iget-object v9, v0, Lla/Y;->e:Ljava/lang/String;

    .line 70
    .line 71
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    iget-object v3, v0, Lla/Y;->f:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 76
    .line 77
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    or-int/2addr v2, v4

    .line 82
    iget-object v4, v0, Lla/Y;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 83
    .line 84
    invoke-interface {v6, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    or-int/2addr v2, v4

    .line 89
    iget-object v4, v0, Lla/Y;->d:Ljava/lang/String;

    .line 90
    .line 91
    invoke-interface {v6, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    or-int/2addr v2, v5

    .line 96
    iget-object v5, v0, Lla/Y;->h:Ljava/lang/String;

    .line 97
    .line 98
    invoke-interface {v6, v5}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    or-int/2addr v2, v7

    .line 103
    iget-object v15, v0, Lla/Y;->j:Ljava/util/Map;

    .line 104
    .line 105
    invoke-interface {v6, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    move-result v7

    .line 109
    or-int/2addr v2, v7

    .line 110
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 115
    .line 116
    if-nez v2, :cond_4

    .line 117
    .line 118
    if-ne v7, v8, :cond_3

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_3
    move-object v2, v8

    .line 122
    goto :goto_3

    .line 123
    :cond_4
    :goto_2
    new-instance v7, Lla/V;

    .line 124
    .line 125
    iget-object v11, v0, Lla/Y;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 126
    .line 127
    iget-object v12, v0, Lla/Y;->d:Ljava/lang/String;

    .line 128
    .line 129
    move-object v2, v8

    .line 130
    iget-object v8, v0, Lla/Y;->H:Lla/d;

    .line 131
    .line 132
    iget-object v10, v0, Lla/Y;->f:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 133
    .line 134
    iget-object v13, v0, Lla/Y;->h:Ljava/lang/String;

    .line 135
    .line 136
    iget-object v14, v0, Lla/Y;->j:Ljava/util/Map;

    .line 137
    .line 138
    invoke-direct/range {v7 .. v14}, Lla/V;-><init>(Lla/d;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 139
    .line 140
    .line 141
    invoke-interface {v6, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :goto_3
    check-cast v7, Loi/a;

    .line 145
    .line 146
    invoke-interface {v6}, Lz0/n;->J()V

    .line 147
    .line 148
    .line 149
    const v8, 0x2daeb34f

    .line 150
    .line 151
    .line 152
    invoke-interface {v6, v8}, Lz0/n;->P(I)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v8

    .line 159
    invoke-interface {v6, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v10

    .line 163
    or-int/2addr v8, v10

    .line 164
    iget v10, v0, Lla/Y;->c:I

    .line 165
    .line 166
    invoke-interface {v6, v10}, Lz0/n;->e(I)Z

    .line 167
    .line 168
    .line 169
    move-result v11

    .line 170
    or-int/2addr v8, v11

    .line 171
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 172
    .line 173
    .line 174
    move-result-object v11

    .line 175
    iget-object v12, v0, Lla/Y;->H:Lla/d;

    .line 176
    .line 177
    if-nez v8, :cond_5

    .line 178
    .line 179
    if-ne v11, v2, :cond_6

    .line 180
    .line 181
    :cond_5
    new-instance v11, Lla/W;

    .line 182
    .line 183
    invoke-direct {v11, v12, v9, v4, v10}, Lla/W;-><init>(Lla/d;Ljava/lang/String;Ljava/lang/String;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v6, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_6
    move-object v14, v11

    .line 190
    check-cast v14, Loi/q;

    .line 191
    .line 192
    invoke-interface {v6}, Lz0/n;->J()V

    .line 193
    .line 194
    .line 195
    const v4, 0x2daed83e

    .line 196
    .line 197
    .line 198
    invoke-interface {v6, v4}, Lz0/n;->P(I)V

    .line 199
    .line 200
    .line 201
    invoke-interface {v6, v10}, Lz0/n;->e(I)Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    invoke-interface {v6, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v8

    .line 209
    or-int/2addr v4, v8

    .line 210
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    if-nez v4, :cond_7

    .line 215
    .line 216
    if-ne v8, v2, :cond_8

    .line 217
    .line 218
    :cond_7
    new-instance v8, Lla/X;

    .line 219
    .line 220
    invoke-direct {v8, v12, v10, v3}, Lla/X;-><init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V

    .line 221
    .line 222
    .line 223
    invoke-interface {v6, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    :cond_8
    check-cast v8, Loi/p;

    .line 227
    .line 228
    invoke-interface {v6}, Lz0/n;->J()V

    .line 229
    .line 230
    .line 231
    const v4, 0x2daefa84

    .line 232
    .line 233
    .line 234
    invoke-interface {v6, v4}, Lz0/n;->P(I)V

    .line 235
    .line 236
    .line 237
    invoke-interface {v6, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v4

    .line 241
    invoke-interface {v6, v15}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    move-result v10

    .line 245
    or-int/2addr v4, v10

    .line 246
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    if-nez v4, :cond_9

    .line 251
    .line 252
    if-ne v10, v2, :cond_a

    .line 253
    .line 254
    :cond_9
    new-instance v10, LRb/A;

    .line 255
    .line 256
    invoke-direct {v10, v9, v15}, LRb/A;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 257
    .line 258
    .line 259
    invoke-interface {v6, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    :cond_a
    move-object v12, v10

    .line 263
    check-cast v12, LRb/A;

    .line 264
    .line 265
    invoke-interface {v6}, Lz0/n;->J()V

    .line 266
    .line 267
    .line 268
    const-string v2, "MORE_TO_HEAR"

    .line 269
    .line 270
    invoke-virtual {v9, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-nez v1, :cond_b

    .line 275
    .line 276
    move-object v11, v9

    .line 277
    goto :goto_4

    .line 278
    :cond_b
    move-object v11, v1

    .line 279
    :goto_4
    iget-object v1, v0, Lla/Y;->k:Ljava/util/List;

    .line 280
    .line 281
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 282
    .line 283
    .line 284
    move-result v4

    .line 285
    iget-object v9, v0, Lla/Y;->y:Ljava/lang/Object;

    .line 286
    .line 287
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 288
    .line 289
    .line 290
    move-result v9

    .line 291
    invoke-static {v3, v5, v4, v9}, Lla/I;->l(Lcom/apple/android/music/mediaapi/models/internals/Relationship;Ljava/lang/String;II)Z

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    if-eqz v3, :cond_c

    .line 296
    .line 297
    :goto_5
    move-object/from16 v17, v6

    .line 298
    .line 299
    move-object v13, v7

    .line 300
    goto :goto_6

    .line 301
    :cond_c
    const/4 v7, 0x0

    .line 302
    goto :goto_5

    .line 303
    :goto_6
    iget-object v6, v0, Lla/Y;->l:LW8/c;

    .line 304
    .line 305
    const/16 v19, 0x0

    .line 306
    .line 307
    const v20, 0x820d

    .line 308
    .line 309
    .line 310
    move-object v15, v8

    .line 311
    move v8, v2

    .line 312
    const/4 v2, 0x0

    .line 313
    iget-object v3, v0, Lla/Y;->d:Ljava/lang/String;

    .line 314
    .line 315
    const/4 v4, 0x0

    .line 316
    iget v7, v0, Lla/Y;->x:I

    .line 317
    .line 318
    const/4 v9, 0x0

    .line 319
    const/4 v10, 0x0

    .line 320
    const/16 v16, 0x0

    .line 321
    .line 322
    const/high16 v18, 0x6000000

    .line 323
    .line 324
    move-object v5, v1

    .line 325
    invoke-static/range {v2 .. v20}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 326
    .line 327
    .line 328
    :goto_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 329
    .line 330
    return-object v0
.end method

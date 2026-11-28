.class public final Lla/O;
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
.field public final synthetic a:LN8/d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lla/d;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Lmh/w;


# direct methods
.method public constructor <init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lla/d;Ljava/lang/String;Loi/a;ZZLmh/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Ljava/lang/String;",
            "Lla/d;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;ZZ",
            "Lmh/w;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/O;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/O;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lla/O;->c:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lla/O;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 11
    .line 12
    iput-object p5, p0, Lla/O;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lla/O;->f:Lla/d;

    .line 15
    .line 16
    iput-object p7, p0, Lla/O;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/O;->h:Loi/a;

    .line 19
    .line 20
    iput-boolean p9, p0, Lla/O;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lla/O;->k:Z

    .line 23
    .line 24
    iput-object p11, p0, Lla/O;->l:Lmh/w;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    move-object/from16 v6, p2

    .line 8
    .line 9
    check-cast v6, Lz0/n;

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
    invoke-interface {v6}, Lz0/n;->j()Z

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
    invoke-interface {v6}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lla/O;->a:LN8/d;

    .line 43
    .line 44
    iget-object v2, v0, Lla/O;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    iget-object v3, v0, Lla/O;->c:Ljava/util/Map;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-static {v1, v2, v3, v6, v4}, Lla/I;->d(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, v0, Lla/O;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 53
    .line 54
    invoke-static {v1, v6}, Lla/I;->m(Lcom/apple/android/music/profiles2/ArtistViewModel;Lz0/n;)Lz0/t0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v6}, LRb/I;->d(Lz0/n;)Z

    .line 59
    .line 60
    .line 61
    move-result v19

    .line 62
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v13

    .line 70
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    check-cast v1, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result v17

    .line 80
    invoke-static {v2}, Lla/f0;->C(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 81
    .line 82
    .line 83
    move-result v18

    .line 84
    const v1, -0x2f434617

    .line 85
    .line 86
    .line 87
    invoke-interface {v6, v1}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    iget-object v1, v0, Lla/O;->f:Lla/d;

    .line 91
    .line 92
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-interface {v6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    or-int/2addr v3, v5

    .line 101
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 106
    .line 107
    if-nez v3, :cond_2

    .line 108
    .line 109
    if-ne v5, v7, :cond_3

    .line 110
    .line 111
    :cond_2
    new-instance v5, LBa/u;

    .line 112
    .line 113
    const/4 v3, 0x3

    .line 114
    invoke-direct {v5, v1, v3, v2}, LBa/u;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    :cond_3
    move-object v14, v5

    .line 121
    check-cast v14, Loi/a;

    .line 122
    .line 123
    invoke-interface {v6}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    const v3, -0x2f433df7

    .line 127
    .line 128
    .line 129
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    invoke-interface {v6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v5

    .line 140
    or-int/2addr v3, v5

    .line 141
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    if-nez v3, :cond_4

    .line 146
    .line 147
    if-ne v5, v7, :cond_5

    .line 148
    .line 149
    :cond_4
    new-instance v5, LF7/z;

    .line 150
    .line 151
    const/4 v3, 0x4

    .line 152
    invoke-direct {v5, v1, v3, v2}, LF7/z;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    :cond_5
    move-object v15, v5

    .line 159
    check-cast v15, Loi/a;

    .line 160
    .line 161
    invoke-interface {v6}, Lz0/n;->J()V

    .line 162
    .line 163
    .line 164
    const v3, -0x2f433553

    .line 165
    .line 166
    .line 167
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v6, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v3

    .line 174
    invoke-interface {v6, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v5

    .line 178
    or-int/2addr v3, v5

    .line 179
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    if-nez v3, :cond_6

    .line 184
    .line 185
    if-ne v5, v7, :cond_7

    .line 186
    .line 187
    :cond_6
    new-instance v5, LF7/G;

    .line 188
    .line 189
    const/4 v3, 0x2

    .line 190
    invoke-direct {v5, v1, v3, v2}, LF7/G;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    invoke-interface {v6, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 194
    .line 195
    .line 196
    :cond_7
    move-object/from16 v16, v5

    .line 197
    .line 198
    check-cast v16, Loi/a;

    .line 199
    .line 200
    invoke-interface {v6}, Lz0/n;->J()V

    .line 201
    .line 202
    .line 203
    new-instance v3, Lla/v0;

    .line 204
    .line 205
    iget-object v1, v0, Lla/O;->g:Ljava/lang/String;

    .line 206
    .line 207
    iget-object v2, v0, Lla/O;->h:Loi/a;

    .line 208
    .line 209
    const/4 v8, 0x0

    .line 210
    const/4 v10, 0x0

    .line 211
    const/4 v11, 0x0

    .line 212
    iget-object v12, v0, Lla/O;->e:Ljava/lang/String;

    .line 213
    .line 214
    const/16 v22, 0xd

    .line 215
    .line 216
    move-object/from16 v20, v1

    .line 217
    .line 218
    move-object/from16 v21, v2

    .line 219
    .line 220
    move-object v7, v3

    .line 221
    invoke-direct/range {v7 .. v22}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 222
    .line 223
    .line 224
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 225
    .line 226
    invoke-interface {v6, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    check-cast v1, Landroid/content/res/Configuration;

    .line 231
    .line 232
    iget v1, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 233
    .line 234
    int-to-float v1, v1

    .line 235
    iget-boolean v2, v0, Lla/O;->j:Z

    .line 236
    .line 237
    if-eqz v2, :cond_8

    .line 238
    .line 239
    const/high16 v5, 0x3f000000    # 0.5f

    .line 240
    .line 241
    goto :goto_1

    .line 242
    :cond_8
    const/high16 v5, 0x3f800000    # 1.0f

    .line 243
    .line 244
    :goto_1
    mul-float/2addr v1, v5

    .line 245
    iget-boolean v5, v0, Lla/O;->k:Z

    .line 246
    .line 247
    iget-object v0, v0, Lla/O;->l:Lmh/w;

    .line 248
    .line 249
    if-eqz v5, :cond_9

    .line 250
    .line 251
    const v2, 0x46e2b798

    .line 252
    .line 253
    .line 254
    invoke-interface {v6, v2}, Lz0/n;->P(I)V

    .line 255
    .line 256
    .line 257
    sget-object v5, Lla/i2;->Landscape:Lla/i2;

    .line 258
    .line 259
    const/16 v7, 0xc00

    .line 260
    .line 261
    move-object v2, v0

    .line 262
    move v4, v1

    .line 263
    invoke-static/range {v2 .. v7}, Lla/T0;->h(Lmh/w;Lla/v0;FLla/i2;Lz0/n;I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v6}, Lz0/n;->J()V

    .line 267
    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_9
    move/from16 v23, v2

    .line 271
    .line 272
    move-object v2, v0

    .line 273
    move/from16 v0, v23

    .line 274
    .line 275
    if-eqz v0, :cond_a

    .line 276
    .line 277
    const v0, 0x46e68bd9

    .line 278
    .line 279
    .line 280
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 281
    .line 282
    .line 283
    sget-object v5, Lla/i2;->Portrait:Lla/i2;

    .line 284
    .line 285
    const/16 v7, 0xc00

    .line 286
    .line 287
    move v4, v1

    .line 288
    invoke-static/range {v2 .. v7}, Lla/T0;->h(Lmh/w;Lla/v0;FLla/i2;Lz0/n;I)V

    .line 289
    .line 290
    .line 291
    invoke-interface {v6}, Lz0/n;->J()V

    .line 292
    .line 293
    .line 294
    goto :goto_2

    .line 295
    :cond_a
    const v0, -0x2f42c3f7

    .line 296
    .line 297
    .line 298
    invoke-interface {v6, v0}, Lz0/n;->P(I)V

    .line 299
    .line 300
    .line 301
    invoke-static {v3, v2, v1, v6, v4}, Lla/C0;->f(Lla/v0;Lmh/w;FLz0/n;I)V

    .line 302
    .line 303
    .line 304
    invoke-interface {v6}, Lz0/n;->J()V

    .line 305
    .line 306
    .line 307
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 308
    .line 309
    return-object v0
.end method

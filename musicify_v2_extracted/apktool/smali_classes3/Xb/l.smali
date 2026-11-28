.class public final LXb/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic L:LQ/k;

.field public final synthetic M:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz1/X;

.field public final synthetic e:Lw0/u5;

.field public final synthetic f:Z

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:LO0/i;

.field public final synthetic l:Z

.field public final synthetic x:LE1/Z;

.field public final synthetic y:Ljava/lang/String;


# direct methods
.method public constructor <init>(IILoi/a;Lz1/X;Lw0/u5;ZILjava/lang/String;Loi/l;LO0/i;ZLE1/Z;Ljava/lang/String;LH0/h;LQ/k;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LXb/l;->a:I

    .line 5
    .line 6
    iput p2, p0, LXb/l;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LXb/l;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LXb/l;->d:Lz1/X;

    .line 11
    .line 12
    iput-object p5, p0, LXb/l;->e:Lw0/u5;

    .line 13
    .line 14
    iput-boolean p6, p0, LXb/l;->f:Z

    .line 15
    .line 16
    iput p7, p0, LXb/l;->g:I

    .line 17
    .line 18
    iput-object p8, p0, LXb/l;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, LXb/l;->j:Loi/l;

    .line 21
    .line 22
    iput-object p10, p0, LXb/l;->k:LO0/i;

    .line 23
    .line 24
    iput-boolean p11, p0, LXb/l;->l:Z

    .line 25
    .line 26
    iput-object p12, p0, LXb/l;->x:LE1/Z;

    .line 27
    .line 28
    iput-object p13, p0, LXb/l;->y:Ljava/lang/String;

    .line 29
    .line 30
    iput-object p14, p0, LXb/l;->H:LH0/h;

    .line 31
    .line 32
    iput-object p15, p0, LXb/l;->L:LQ/k;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, LXb/l;->M:Loi/p;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    new-instance v5, Lb0/T0;

    .line 33
    .line 34
    iget v1, v0, LXb/l;->b:I

    .line 35
    .line 36
    const/16 v2, 0x71

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    iget v4, v0, LXb/l;->a:I

    .line 40
    .line 41
    invoke-direct {v5, v3, v4, v1, v2}, Lb0/T0;-><init>(IIII)V

    .line 42
    .line 43
    .line 44
    const v1, 0xcb36ff1

    .line 45
    .line 46
    .line 47
    invoke-interface {v15, v1}, Lz0/n;->P(I)V

    .line 48
    .line 49
    .line 50
    iget-object v1, v0, LXb/l;->c:Loi/a;

    .line 51
    .line 52
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 61
    .line 62
    if-nez v2, :cond_2

    .line 63
    .line 64
    if-ne v3, v4, :cond_3

    .line 65
    .line 66
    :cond_2
    new-instance v3, LM0/s;

    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    invoke-direct {v3, v1, v2}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    move-object v7, v3

    .line 76
    check-cast v7, Loi/l;

    .line 77
    .line 78
    invoke-interface {v15}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    const v2, 0xcb379f1

    .line 82
    .line 83
    .line 84
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    if-nez v2, :cond_4

    .line 96
    .line 97
    if-ne v3, v4, :cond_5

    .line 98
    .line 99
    :cond_4
    new-instance v3, LXb/i;

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    invoke-direct {v3, v2, v1}, LXb/i;-><init>(ILoi/a;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    move-object v8, v3

    .line 109
    check-cast v8, Loi/l;

    .line 110
    .line 111
    invoke-interface {v15}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    const v2, 0xcb37511

    .line 115
    .line 116
    .line 117
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    if-nez v2, :cond_6

    .line 129
    .line 130
    if-ne v3, v4, :cond_7

    .line 131
    .line 132
    :cond_6
    new-instance v3, LSb/N2;

    .line 133
    .line 134
    const/4 v2, 0x1

    .line 135
    invoke-direct {v3, v1, v2}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 136
    .line 137
    .line 138
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    :cond_7
    move-object v9, v3

    .line 142
    check-cast v9, Loi/l;

    .line 143
    .line 144
    invoke-interface {v15}, Lz0/n;->J()V

    .line 145
    .line 146
    .line 147
    const v2, 0xcb37f51

    .line 148
    .line 149
    .line 150
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    if-nez v2, :cond_8

    .line 162
    .line 163
    if-ne v3, v4, :cond_9

    .line 164
    .line 165
    :cond_8
    new-instance v3, LW/n;

    .line 166
    .line 167
    const/4 v2, 0x1

    .line 168
    invoke-direct {v3, v1, v2}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 169
    .line 170
    .line 171
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_9
    move-object v10, v3

    .line 175
    check-cast v10, Loi/l;

    .line 176
    .line 177
    invoke-interface {v15}, Lz0/n;->J()V

    .line 178
    .line 179
    .line 180
    const v2, 0xcb38471

    .line 181
    .line 182
    .line 183
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v15, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    if-nez v2, :cond_a

    .line 195
    .line 196
    if-ne v3, v4, :cond_b

    .line 197
    .line 198
    :cond_a
    new-instance v3, LSb/S2;

    .line 199
    .line 200
    const/4 v2, 0x1

    .line 201
    invoke-direct {v3, v2, v1}, LSb/S2;-><init>(ILoi/a;)V

    .line 202
    .line 203
    .line 204
    invoke-interface {v15, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_b
    move-object v11, v3

    .line 208
    check-cast v11, Loi/l;

    .line 209
    .line 210
    invoke-interface {v15}, Lz0/n;->J()V

    .line 211
    .line 212
    .line 213
    new-instance v6, Lb0/S0;

    .line 214
    .line 215
    const/16 v12, 0x8

    .line 216
    .line 217
    invoke-direct/range {v6 .. v12}, Lb0/S0;-><init>(Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;I)V

    .line 218
    .line 219
    .line 220
    iget-object v1, v0, LXb/l;->e:Lw0/u5;

    .line 221
    .line 222
    const/16 v31, 0x0

    .line 223
    .line 224
    const v32, 0xfffffe

    .line 225
    .line 226
    .line 227
    iget-object v2, v0, LXb/l;->d:Lz1/X;

    .line 228
    .line 229
    iget-wide v3, v1, Lw0/u5;->a:J

    .line 230
    .line 231
    const-wide/16 v19, 0x0

    .line 232
    .line 233
    const/16 v21, 0x0

    .line 234
    .line 235
    const/16 v22, 0x0

    .line 236
    .line 237
    const-wide/16 v23, 0x0

    .line 238
    .line 239
    const/16 v25, 0x0

    .line 240
    .line 241
    const/16 v26, 0x0

    .line 242
    .line 243
    const-wide/16 v27, 0x0

    .line 244
    .line 245
    const/16 v29, 0x0

    .line 246
    .line 247
    const/16 v30, 0x0

    .line 248
    .line 249
    move-object/from16 v16, v2

    .line 250
    .line 251
    move-wide/from16 v17, v3

    .line 252
    .line 253
    invoke-static/range {v16 .. v32}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 254
    .line 255
    .line 256
    move-result-object v4

    .line 257
    new-instance v13, LV0/i0;

    .line 258
    .line 259
    iget-wide v2, v1, Lw0/u5;->i:J

    .line 260
    .line 261
    invoke-direct {v13, v2, v3}, LV0/i0;-><init>(J)V

    .line 262
    .line 263
    .line 264
    iget-boolean v7, v0, LXb/l;->f:Z

    .line 265
    .line 266
    if-eqz v7, :cond_c

    .line 267
    .line 268
    const/4 v8, 0x1

    .line 269
    goto :goto_1

    .line 270
    :cond_c
    iget v3, v0, LXb/l;->g:I

    .line 271
    .line 272
    move v8, v3

    .line 273
    :goto_1
    new-instance v16, LXb/k;

    .line 274
    .line 275
    iget-object v10, v0, LXb/l;->x:LE1/Z;

    .line 276
    .line 277
    iget-object v3, v0, LXb/l;->d:Lz1/X;

    .line 278
    .line 279
    iget-object v9, v0, LXb/l;->y:Ljava/lang/String;

    .line 280
    .line 281
    iget-object v11, v0, LXb/l;->H:LH0/h;

    .line 282
    .line 283
    iget-object v12, v0, LXb/l;->h:Ljava/lang/String;

    .line 284
    .line 285
    iget-object v14, v0, LXb/l;->L:LQ/k;

    .line 286
    .line 287
    iget-object v2, v0, LXb/l;->M:Loi/p;

    .line 288
    .line 289
    move-object/from16 v24, v1

    .line 290
    .line 291
    move-object/from16 v23, v2

    .line 292
    .line 293
    move-object/from16 v25, v3

    .line 294
    .line 295
    move/from16 v20, v7

    .line 296
    .line 297
    move-object/from16 v17, v9

    .line 298
    .line 299
    move-object/from16 v21, v10

    .line 300
    .line 301
    move-object/from16 v18, v11

    .line 302
    .line 303
    move-object/from16 v19, v12

    .line 304
    .line 305
    move-object/from16 v22, v14

    .line 306
    .line 307
    invoke-direct/range {v16 .. v25}, LXb/k;-><init>(Ljava/lang/String;LH0/h;Ljava/lang/String;ZLE1/Z;LQ/k;Loi/p;Lw0/u5;Lz1/X;)V

    .line 308
    .line 309
    .line 310
    move-object/from16 v1, v16

    .line 311
    .line 312
    const v2, 0x1633a166

    .line 313
    .line 314
    .line 315
    const/4 v3, 0x1

    .line 316
    invoke-static {v2, v3, v1, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 317
    .line 318
    .line 319
    move-result-object v14

    .line 320
    const/high16 v17, 0x30000

    .line 321
    .line 322
    const/16 v18, 0x3410

    .line 323
    .line 324
    iget-object v1, v0, LXb/l;->j:Loi/l;

    .line 325
    .line 326
    iget-object v2, v0, LXb/l;->k:LO0/i;

    .line 327
    .line 328
    iget-boolean v3, v0, LXb/l;->l:Z

    .line 329
    .line 330
    const/4 v9, 0x0

    .line 331
    const/4 v11, 0x0

    .line 332
    const/4 v12, 0x0

    .line 333
    const/16 v16, 0x0

    .line 334
    .line 335
    move-object/from16 v0, v19

    .line 336
    .line 337
    invoke-static/range {v0 .. v18}, Lb0/J;->b(Ljava/lang/String;Loi/l;LO0/i;ZLz1/X;Lb0/T0;Lb0/S0;ZIILE1/Z;Loi/l;LQ/k;LV0/i0;LH0/h;Lz0/n;III)V

    .line 338
    .line 339
    .line 340
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 341
    .line 342
    return-object v0
.end method

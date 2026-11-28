.class public final synthetic LD1/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LD1/g;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD1/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 32

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, v0, LD1/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget v0, v0, LD1/g;->a:I

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v0, p1

    .line 13
    .line 14
    check-cast v0, Ljava/util/List;

    .line 15
    .line 16
    check-cast v3, Lo0/q;

    .line 17
    .line 18
    invoke-virtual {v3}, Lo0/q;->r2()Lo0/f;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    iget-object v5, v3, Lo0/q;->M:Lz1/X;

    .line 23
    .line 24
    iget-object v3, v3, Lo0/q;->X:LV0/C;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    invoke-interface {v3}, LV0/C;->a()J

    .line 29
    .line 30
    .line 31
    move-result-wide v6

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-wide v6, LV0/y;->i:J

    .line 34
    .line 35
    :goto_0
    const/16 v16, 0x0

    .line 36
    .line 37
    const-wide/16 v17, 0x0

    .line 38
    .line 39
    const-wide/16 v8, 0x0

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v11, 0x0

    .line 43
    const/4 v12, 0x0

    .line 44
    const-wide/16 v13, 0x0

    .line 45
    .line 46
    const/4 v15, 0x0

    .line 47
    const v19, 0xfffffe

    .line 48
    .line 49
    .line 50
    invoke-static/range {v5 .. v19}, Lz1/X;->e(Lz1/X;JJLD1/p;LD1/n;LD1/f;JLK1/i;IJI)Lz1/X;

    .line 51
    .line 52
    .line 53
    move-result-object v22

    .line 54
    iget-object v3, v4, Lo0/f;->o:LO1/n;

    .line 55
    .line 56
    if-nez v3, :cond_1

    .line 57
    .line 58
    :goto_1
    move-object v7, v2

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    iget-object v5, v4, Lo0/f;->i:Lm1/v;

    .line 61
    .line 62
    if-nez v5, :cond_2

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    new-instance v6, Lz1/c;

    .line 66
    .line 67
    iget-object v7, v4, Lo0/f;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-direct {v6, v7}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    iget-object v7, v4, Lo0/f;->j:Lz1/b;

    .line 73
    .line 74
    if-nez v7, :cond_3

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    iget-object v7, v4, Lo0/f;->n:Lz1/w;

    .line 78
    .line 79
    if-nez v7, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    iget-wide v7, v4, Lo0/f;->p:J

    .line 83
    .line 84
    const-wide v9, -0x1fffffffdL

    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    and-long v30, v7, v9

    .line 90
    .line 91
    new-instance v7, Lz1/Q;

    .line 92
    .line 93
    new-instance v20, Lz1/P;

    .line 94
    .line 95
    sget-object v23, Lbi/x;->a:Lbi/x;

    .line 96
    .line 97
    iget v8, v4, Lo0/f;->f:I

    .line 98
    .line 99
    iget-boolean v9, v4, Lo0/f;->e:Z

    .line 100
    .line 101
    iget v10, v4, Lo0/f;->d:I

    .line 102
    .line 103
    iget-object v11, v4, Lo0/f;->c:LD1/f$a;

    .line 104
    .line 105
    move-object/from16 v28, v3

    .line 106
    .line 107
    move-object/from16 v27, v5

    .line 108
    .line 109
    move-object/from16 v21, v6

    .line 110
    .line 111
    move/from16 v24, v8

    .line 112
    .line 113
    move/from16 v25, v9

    .line 114
    .line 115
    move/from16 v26, v10

    .line 116
    .line 117
    move-object/from16 v29, v11

    .line 118
    .line 119
    invoke-direct/range {v20 .. v31}, Lz1/P;-><init>(Lz1/c;Lz1/X;Ljava/util/List;IZILO1/c;LO1/n;LD1/f$a;J)V

    .line 120
    .line 121
    .line 122
    move-object/from16 v3, v20

    .line 123
    .line 124
    move-object/from16 v24, v27

    .line 125
    .line 126
    move-object/from16 v25, v29

    .line 127
    .line 128
    new-instance v11, Lz1/s;

    .line 129
    .line 130
    new-instance v20, Lz1/t;

    .line 131
    .line 132
    invoke-direct/range {v20 .. v25}, Lz1/t;-><init>(Lz1/c;Lz1/X;Ljava/util/List;LO1/c;LD1/f$a;)V

    .line 133
    .line 134
    .line 135
    iget v15, v4, Lo0/f;->f:I

    .line 136
    .line 137
    iget v5, v4, Lo0/f;->d:I

    .line 138
    .line 139
    move/from16 v16, v5

    .line 140
    .line 141
    move-object/from16 v12, v20

    .line 142
    .line 143
    move-wide/from16 v13, v30

    .line 144
    .line 145
    invoke-direct/range {v11 .. v16}, Lz1/s;-><init>(Lz1/t;JII)V

    .line 146
    .line 147
    .line 148
    iget-wide v4, v4, Lo0/f;->l:J

    .line 149
    .line 150
    invoke-direct {v7, v3, v11, v4, v5}, Lz1/Q;-><init>(Lz1/P;Lz1/s;J)V

    .line 151
    .line 152
    .line 153
    :goto_2
    if-eqz v7, :cond_5

    .line 154
    .line 155
    invoke-interface {v0, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-object v2, v7

    .line 159
    :cond_5
    if-eqz v2, :cond_6

    .line 160
    .line 161
    const/4 v1, 0x1

    .line 162
    :cond_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    return-object v0

    .line 167
    :pswitch_0
    move-object/from16 v0, p1

    .line 168
    .line 169
    check-cast v0, Landroid/view/View;

    .line 170
    .line 171
    check-cast v3, Lcom/apple/android/music/common/MainActivity;

    .line 172
    .line 173
    invoke-virtual {v3}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    if-eqz v0, :cond_7

    .line 178
    .line 179
    invoke-virtual {v0}, Landroidx/drawerlayout/widget/DrawerLayout;->close()V

    .line 180
    .line 181
    .line 182
    :cond_7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 183
    .line 184
    return-object v0

    .line 185
    :pswitch_1
    move-object/from16 v0, p1

    .line 186
    .line 187
    check-cast v0, Lz0/S;

    .line 188
    .line 189
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 190
    .line 191
    const-string v1, "$this$DisposableEffect"

    .line 192
    .line 193
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 197
    .line 198
    invoke-static {v3, v2}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 199
    .line 200
    .line 201
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment$f;

    .line 202
    .line 203
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 204
    .line 205
    .line 206
    return-object v0

    .line 207
    :pswitch_2
    move-object/from16 v0, p1

    .line 208
    .line 209
    check-cast v0, Lz0/S;

    .line 210
    .line 211
    new-instance v0, LW/d0;

    .line 212
    .line 213
    check-cast v3, LW/b0;

    .line 214
    .line 215
    invoke-direct {v0, v3, v1}, LW/d0;-><init>(Ljava/lang/Object;I)V

    .line 216
    .line 217
    .line 218
    return-object v0

    .line 219
    :pswitch_3
    move-object/from16 v0, p1

    .line 220
    .line 221
    check-cast v0, LRb/q;

    .line 222
    .line 223
    check-cast v3, Lz0/t0;

    .line 224
    .line 225
    invoke-interface {v3, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 229
    .line 230
    return-object v0

    .line 231
    :pswitch_4
    move-object/from16 v0, p1

    .line 232
    .line 233
    check-cast v0, Lo1/L0;

    .line 234
    .line 235
    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.layout.InsetsConsumingModifierNode"

    .line 236
    .line 237
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    check-cast v0, LS/h0;

    .line 241
    .line 242
    check-cast v3, LS/h0;

    .line 243
    .line 244
    iget-object v1, v3, LS/h0;->M:LS/t1;

    .line 245
    .line 246
    iget-object v2, v0, LS/h0;->L:LS/t1;

    .line 247
    .line 248
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    if-nez v2, :cond_8

    .line 253
    .line 254
    iput-object v1, v0, LS/h0;->L:LS/t1;

    .line 255
    .line 256
    invoke-virtual {v0}, LS/h0;->s2()V

    .line 257
    .line 258
    .line 259
    :cond_8
    sget-object v0, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 260
    .line 261
    return-object v0

    .line 262
    :pswitch_5
    move-object/from16 v0, p1

    .line 263
    .line 264
    check-cast v0, Lz0/S;

    .line 265
    .line 266
    new-instance v0, LI/P0$a;

    .line 267
    .line 268
    check-cast v3, LI/C0;

    .line 269
    .line 270
    invoke-direct {v0, v3}, LI/P0$a;-><init>(LI/C0;)V

    .line 271
    .line 272
    .line 273
    return-object v0

    .line 274
    :pswitch_6
    move-object/from16 v0, p1

    .line 275
    .line 276
    check-cast v0, LD1/x;

    .line 277
    .line 278
    iget-object v6, v0, LD1/x;->b:LD1/p;

    .line 279
    .line 280
    new-instance v4, LD1/x;

    .line 281
    .line 282
    const/4 v5, 0x0

    .line 283
    iget v7, v0, LD1/x;->c:I

    .line 284
    .line 285
    iget v8, v0, LD1/x;->d:I

    .line 286
    .line 287
    iget-object v9, v0, LD1/x;->e:Ljava/lang/Object;

    .line 288
    .line 289
    invoke-direct/range {v4 .. v9}, LD1/x;-><init>(LD1/f;LD1/p;IILjava/lang/Object;)V

    .line 290
    .line 291
    .line 292
    check-cast v3, LD1/i;

    .line 293
    .line 294
    invoke-virtual {v3, v4}, LD1/i;->b(LD1/x;)LD1/A;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    return-object v0

    .line 303
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

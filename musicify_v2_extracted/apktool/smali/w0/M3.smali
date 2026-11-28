.class public final Lw0/M3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw0/M3;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lw0/M3;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lw0/M3;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    check-cast v2, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    and-int/lit8 v2, v2, 0x3

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 33
    .line 34
    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :cond_1
    :goto_0
    iget-object v0, v0, Lw0/M3;->b:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const/4 v3, 0x0

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getYear()Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    move-object v2, v3

    .line 54
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    if-eqz v4, :cond_3

    .line 59
    .line 60
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getPeriod()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    move-object v4, v3

    .line 66
    :goto_2
    const-string v5, "all-time"

    .line 67
    .line 68
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_5

    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    :cond_4
    :goto_3
    move-object v2, v3

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    if-eqz v2, :cond_4

    .line 81
    .line 82
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    invoke-static {v0}, Lcom/apple/android/music/utils/i;->p(I)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    goto :goto_3

    .line 91
    :goto_4
    if-eqz v2, :cond_6

    .line 92
    .line 93
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 94
    .line 95
    invoke-interface {v1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Lbc/g;

    .line 100
    .line 101
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 104
    .line 105
    .line 106
    move-result-object v22

    .line 107
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 108
    .line 109
    invoke-interface {v1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lbc/a;

    .line 114
    .line 115
    iget-wide v4, v0, Lbc/a;->z:J

    .line 116
    .line 117
    const/16 v25, 0x0

    .line 118
    .line 119
    const v26, 0x1fffa

    .line 120
    .line 121
    .line 122
    const/4 v3, 0x0

    .line 123
    const-wide/16 v6, 0x0

    .line 124
    .line 125
    const/4 v8, 0x0

    .line 126
    const/4 v9, 0x0

    .line 127
    const/4 v10, 0x0

    .line 128
    const-wide/16 v11, 0x0

    .line 129
    .line 130
    const/4 v13, 0x0

    .line 131
    const/4 v14, 0x0

    .line 132
    const-wide/16 v15, 0x0

    .line 133
    .line 134
    const/16 v17, 0x0

    .line 135
    .line 136
    const/16 v18, 0x0

    .line 137
    .line 138
    const/16 v19, 0x0

    .line 139
    .line 140
    const/16 v20, 0x0

    .line 141
    .line 142
    const/16 v21, 0x0

    .line 143
    .line 144
    const/16 v24, 0x0

    .line 145
    .line 146
    move-object/from16 v23, v1

    .line 147
    .line 148
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 149
    .line 150
    .line 151
    :cond_6
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 152
    .line 153
    return-object v0

    .line 154
    :pswitch_0
    move-object/from16 v1, p1

    .line 155
    .line 156
    check-cast v1, Lz0/n;

    .line 157
    .line 158
    move-object/from16 v2, p2

    .line 159
    .line 160
    check-cast v2, Ljava/lang/Number;

    .line 161
    .line 162
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    and-int/lit8 v3, v2, 0x3

    .line 167
    .line 168
    const/4 v4, 0x2

    .line 169
    const/4 v5, 0x1

    .line 170
    const/4 v6, 0x0

    .line 171
    if-eq v3, v4, :cond_7

    .line 172
    .line 173
    move v3, v5

    .line 174
    goto :goto_6

    .line 175
    :cond_7
    move v3, v6

    .line 176
    :goto_6
    and-int/2addr v2, v5

    .line 177
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_c

    .line 182
    .line 183
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 184
    .line 185
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 186
    .line 187
    invoke-static {v3, v6}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 188
    .line 189
    .line 190
    move-result-object v3

    .line 191
    invoke-interface {v1}, Lz0/n;->K()I

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    invoke-interface {v1}, Lz0/n;->q()Lz0/J0;

    .line 196
    .line 197
    .line 198
    move-result-object v5

    .line 199
    invoke-static {v2, v1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 200
    .line 201
    .line 202
    move-result-object v2

    .line 203
    sget-object v7, Lo1/g;->I:Lo1/g$a;

    .line 204
    .line 205
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 206
    .line 207
    .line 208
    sget-object v7, Lo1/g$a;->b:Lo1/E$a;

    .line 209
    .line 210
    invoke-interface {v1}, Lz0/n;->k()Lz0/c;

    .line 211
    .line 212
    .line 213
    move-result-object v8

    .line 214
    if-eqz v8, :cond_b

    .line 215
    .line 216
    invoke-interface {v1}, Lz0/n;->G()V

    .line 217
    .line 218
    .line 219
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    if-eqz v8, :cond_8

    .line 224
    .line 225
    invoke-interface {v1, v7}, Lz0/n;->H(Loi/a;)V

    .line 226
    .line 227
    .line 228
    goto :goto_7

    .line 229
    :cond_8
    invoke-interface {v1}, Lz0/n;->r()V

    .line 230
    .line 231
    .line 232
    :goto_7
    sget-object v7, Lo1/g$a;->f:Lo1/g$a$c;

    .line 233
    .line 234
    invoke-static {v3, v7, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 235
    .line 236
    .line 237
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 238
    .line 239
    invoke-static {v5, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 240
    .line 241
    .line 242
    sget-object v3, Lo1/g$a;->g:Lo1/g$a$b;

    .line 243
    .line 244
    invoke-interface {v1}, Lz0/n;->g()Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    if-nez v5, :cond_9

    .line 249
    .line 250
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v5

    .line 254
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v7

    .line 258
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-nez v5, :cond_a

    .line 263
    .line 264
    :cond_9
    invoke-static {v4, v1, v4, v3}, LF9/f;->d(ILz0/n;ILo1/g$a$b;)V

    .line 265
    .line 266
    .line 267
    :cond_a
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 268
    .line 269
    invoke-static {v2, v3, v1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 270
    .line 271
    .line 272
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    iget-object v0, v0, Lw0/M3;->b:Ljava/lang/Object;

    .line 277
    .line 278
    check-cast v0, LH0/h;

    .line 279
    .line 280
    invoke-virtual {v0, v1, v2}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 281
    .line 282
    .line 283
    invoke-interface {v1}, Lz0/n;->u()V

    .line 284
    .line 285
    .line 286
    goto :goto_8

    .line 287
    :cond_b
    invoke-static {}, LNj/K;->g()V

    .line 288
    .line 289
    .line 290
    const/4 v0, 0x0

    .line 291
    throw v0

    .line 292
    :cond_c
    invoke-interface {v1}, Lz0/n;->I()V

    .line 293
    .line 294
    .line 295
    :goto_8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 296
    .line 297
    return-object v0

    .line 298
    nop

    .line 299
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

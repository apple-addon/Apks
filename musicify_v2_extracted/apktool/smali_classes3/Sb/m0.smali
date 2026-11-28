.class public final synthetic LSb/m0;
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
    iput p2, p0, LSb/m0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/m0;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget v0, p0, LSb/m0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    check-cast p2, LNj/G;

    .line 9
    .line 10
    iget-object p0, p0, LSb/m0;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment;->Y:Landroid/os/Handler;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    new-instance v0, LJ4/u2;

    .line 19
    .line 20
    const/4 v1, 0x2

    .line 21
    invoke-direct {v0, p0, v1, p2}, LJ4/u2;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 25
    .line 26
    .line 27
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    check-cast p1, Li1/x;

    .line 31
    .line 32
    check-cast p2, LU0/c;

    .line 33
    .line 34
    const-string v0, "change"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Li1/x;->a()V

    .line 40
    .line 41
    .line 42
    iget-wide p1, p2, LU0/c;->a:J

    .line 43
    .line 44
    iget-object p0, p0, LSb/m0;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, LSb/S0;

    .line 47
    .line 48
    iget-object v0, p0, LSb/S0;->h:Lz0/z0;

    .line 49
    .line 50
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const-wide v2, 0xffffffffL

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    and-long/2addr p1, v2

    .line 60
    long-to-int p1, p1

    .line 61
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    add-float/2addr p1, v1

    .line 66
    iget-object p2, p0, LSb/S0;->h:Lz0/z0;

    .line 67
    .line 68
    invoke-virtual {p2, p1}, Lz0/p1;->o(F)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, LSb/S0;->b()LU/l;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-nez p1, :cond_1

    .line 76
    .line 77
    goto/16 :goto_3

    .line 78
    .line 79
    :cond_1
    invoke-interface {p1}, LU/l;->a()I

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    int-to-float p2, p2

    .line 84
    invoke-virtual {p0}, LSb/S0;->c()F

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    add-float/2addr v1, p2

    .line 89
    invoke-interface {p1}, LU/l;->getSize()I

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    int-to-float p2, p2

    .line 94
    add-float/2addr p2, v1

    .line 95
    sub-float v2, p2, v1

    .line 96
    .line 97
    const/high16 v3, 0x40000000    # 2.0f

    .line 98
    .line 99
    div-float/2addr v2, v3

    .line 100
    add-float/2addr v2, v1

    .line 101
    iget-object v3, p0, LSb/S0;->a:LU/L;

    .line 102
    .line 103
    invoke-virtual {v3}, LU/L;->j()LU/w;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    invoke-interface {v4}, LU/w;->h()Ljava/util/List;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    check-cast v4, Ljava/lang/Iterable;

    .line 112
    .line 113
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-eqz v5, :cond_3

    .line 122
    .line 123
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v5

    .line 127
    move-object v6, v5

    .line 128
    check-cast v6, LU/l;

    .line 129
    .line 130
    invoke-interface {v6}, LU/l;->a()I

    .line 131
    .line 132
    .line 133
    move-result v7

    .line 134
    invoke-interface {v6}, LU/l;->a()I

    .line 135
    .line 136
    .line 137
    move-result v8

    .line 138
    invoke-interface {v6}, LU/l;->getSize()I

    .line 139
    .line 140
    .line 141
    move-result v9

    .line 142
    add-int/2addr v9, v8

    .line 143
    float-to-int v8, v2

    .line 144
    if-gt v7, v8, :cond_2

    .line 145
    .line 146
    if-gt v8, v9, :cond_2

    .line 147
    .line 148
    invoke-interface {p1}, LU/l;->getIndex()I

    .line 149
    .line 150
    .line 151
    move-result v7

    .line 152
    invoke-interface {v6}, LU/l;->getIndex()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    if-eq v7, v6, :cond_2

    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_3
    const/4 v5, 0x0

    .line 160
    :goto_0
    check-cast v5, LU/l;

    .line 161
    .line 162
    if-eqz v5, :cond_6

    .line 163
    .line 164
    invoke-interface {p1}, LU/l;->getIndex()I

    .line 165
    .line 166
    .line 167
    move-result p2

    .line 168
    invoke-virtual {v3}, LU/L;->h()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eq p2, v0, :cond_4

    .line 173
    .line 174
    invoke-interface {v5}, LU/l;->getIndex()I

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    invoke-virtual {v3}, LU/L;->h()I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-ne p2, v0, :cond_5

    .line 183
    .line 184
    :cond_4
    invoke-virtual {v3}, LU/L;->h()I

    .line 185
    .line 186
    .line 187
    move-result p2

    .line 188
    invoke-virtual {v3}, LU/L;->i()I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    invoke-virtual {v3, p2, v0}, LU/L;->k(II)V

    .line 193
    .line 194
    .line 195
    :cond_5
    invoke-interface {p1}, LU/l;->getIndex()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    add-int/lit8 p1, p1, -0x5

    .line 200
    .line 201
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-interface {v5}, LU/l;->getIndex()I

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    add-int/lit8 p2, p2, -0x5

    .line 210
    .line 211
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    iget-object v0, p0, LSb/S0;->c:Loi/p;

    .line 216
    .line 217
    invoke-interface {v0, p1, p2}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    invoke-interface {v5}, LU/l;->getIndex()I

    .line 221
    .line 222
    .line 223
    move-result p1

    .line 224
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iget-object p0, p0, LSb/S0;->f:Lz0/C0;

    .line 229
    .line 230
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_6
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 235
    .line 236
    .line 237
    move-result p1

    .line 238
    const/4 v2, 0x0

    .line 239
    cmpl-float p1, p1, v2

    .line 240
    .line 241
    if-lez p1, :cond_7

    .line 242
    .line 243
    invoke-virtual {v3}, LU/L;->j()LU/w;

    .line 244
    .line 245
    .line 246
    move-result-object p1

    .line 247
    invoke-interface {p1}, LU/w;->i()I

    .line 248
    .line 249
    .line 250
    move-result p1

    .line 251
    int-to-float p1, p1

    .line 252
    sub-float/2addr p2, p1

    .line 253
    cmpg-float p1, p2, v2

    .line 254
    .line 255
    if-gez p1, :cond_a

    .line 256
    .line 257
    goto :goto_1

    .line 258
    :cond_7
    invoke-virtual {v0}, Lz0/p1;->a()F

    .line 259
    .line 260
    .line 261
    move-result p1

    .line 262
    cmpg-float p1, p1, v2

    .line 263
    .line 264
    if-gez p1, :cond_9

    .line 265
    .line 266
    invoke-virtual {v3}, LU/L;->j()LU/w;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-interface {p1}, LU/w;->m()I

    .line 271
    .line 272
    .line 273
    move-result p1

    .line 274
    int-to-float p1, p1

    .line 275
    sub-float/2addr v1, p1

    .line 276
    cmpl-float p1, v1, v2

    .line 277
    .line 278
    if-lez p1, :cond_8

    .line 279
    .line 280
    goto :goto_1

    .line 281
    :cond_8
    move p2, v1

    .line 282
    goto :goto_2

    .line 283
    :cond_9
    :goto_1
    move p2, v2

    .line 284
    :cond_a
    :goto_2
    cmpg-float p1, p2, v2

    .line 285
    .line 286
    if-nez p1, :cond_b

    .line 287
    .line 288
    goto :goto_3

    .line 289
    :cond_b
    iget-object p0, p0, LSb/S0;->g:LPj/c;

    .line 290
    .line 291
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 299
    .line 300
    return-object p0

    .line 301
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

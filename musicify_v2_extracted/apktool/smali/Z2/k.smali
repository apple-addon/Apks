.class public final synthetic LZ2/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LZ2/k;->a:I

    iput-object p3, p0, LZ2/k;->b:Ljava/lang/Object;

    iput-object p4, p0, LZ2/k;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LZ2/l;Landroid/content/Context;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LZ2/k;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZ2/k;->b:Ljava/lang/Object;

    iput-object p2, p0, LZ2/k;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LZ2/k;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, LZ2/k;->c:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Lmh/w;

    .line 21
    .line 22
    iget-object p0, p0, LZ2/k;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lla/M1;

    .line 25
    .line 26
    invoke-static {p0, v0, p1, p2}, Lla/B1;->a(Lla/M1;Lmh/w;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    check-cast p1, Lz0/n;

    .line 33
    .line 34
    check-cast p2, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    const/4 p2, 0x1

    .line 40
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v0, p0, LZ2/k;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Ljava/lang/String;

    .line 47
    .line 48
    iget-object p0, p0, LZ2/k;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, LF7/g;

    .line 51
    .line 52
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/settings2/fragment/AccountSettingsSubscriptionFragmentKt;->a(Ljava/lang/String;LF7/g;Lz0/n;I)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_1
    move-object v3, p1

    .line 59
    check-cast v3, Lz0/n;

    .line 60
    .line 61
    check-cast p2, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    and-int/lit8 p1, p1, 0x3

    .line 68
    .line 69
    const/4 p2, 0x2

    .line 70
    if-ne p1, p2, :cond_1

    .line 71
    .line 72
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    if-nez p1, :cond_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_0
    invoke-interface {v3}, Lz0/n;->I()V

    .line 80
    .line 81
    .line 82
    goto/16 :goto_4

    .line 83
    .line 84
    :cond_1
    :goto_0
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-ne p1, p2, :cond_2

    .line 91
    .line 92
    new-instance p1, LO1/h;

    .line 93
    .line 94
    const-wide/16 v0, 0x0

    .line 95
    .line 96
    invoke-direct {p1, v0, v1}, LO1/h;-><init>(J)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-interface {v3, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    check-cast p1, Lz0/t0;

    .line 107
    .line 108
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 109
    .line 110
    iget-object v1, p0, LZ2/k;->b:Ljava/lang/Object;

    .line 111
    .line 112
    move-object v6, v1

    .line 113
    check-cast v6, LZ2/l;

    .line 114
    .line 115
    invoke-interface {v3, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    iget-object p0, p0, LZ2/k;->c:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast p0, Landroid/content/Context;

    .line 122
    .line 123
    invoke-interface {v3, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    or-int/2addr v1, v2

    .line 128
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    const/4 v7, 0x0

    .line 133
    if-nez v1, :cond_3

    .line 134
    .line 135
    if-ne v2, p2, :cond_4

    .line 136
    .line 137
    :cond_3
    new-instance v2, LZ2/o;

    .line 138
    .line 139
    invoke-direct {v2, v6, p0, p1, v7}, LZ2/o;-><init>(LZ2/l;Landroid/content/Context;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 140
    .line 141
    .line 142
    invoke-interface {v3, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    :cond_4
    check-cast v2, Loi/p;

    .line 146
    .line 147
    invoke-static {v0, v2, v3}, LC4/f;->i(Ljava/lang/Object;Loi/p;Lz0/n;)Lz0/t0;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    const/4 v8, 0x0

    .line 162
    if-eqz v0, :cond_8

    .line 163
    .line 164
    const v0, -0x5bda1222

    .line 165
    .line 166
    .line 167
    invoke-interface {v3, v0}, Lz0/n;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-ne v0, p2, :cond_5

    .line 175
    .line 176
    iget-object v0, v6, LZ2/l;->e:LZ2/f0;

    .line 177
    .line 178
    new-instance v1, LZ2/r;

    .line 179
    .line 180
    iget-object v2, v6, LZ2/l;->f:LZ2/i;

    .line 181
    .line 182
    invoke-direct {v1, v0, p0, v2, v7}, LZ2/r;-><init>(LZ2/f0;Landroid/content/Context;LX2/r;Lkotlin/coroutines/Continuation;)V

    .line 183
    .line 184
    .line 185
    new-instance v0, LQj/d;

    .line 186
    .line 187
    sget-object p0, Lei/f;->a:Lei/f;

    .line 188
    .line 189
    sget-object v2, LPj/a;->SUSPEND:LPj/a;

    .line 190
    .line 191
    const/4 v4, -0x2

    .line 192
    invoke-direct {v0, v1, p0, v4, v2}, LQj/d;-><init>(Loi/p;Lei/e;ILPj/a;)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_5
    check-cast v0, LQj/g;

    .line 199
    .line 200
    const/4 v1, 0x0

    .line 201
    const/4 v2, 0x0

    .line 202
    const/16 v4, 0x30

    .line 203
    .line 204
    const/4 v5, 0x2

    .line 205
    invoke-static/range {v0 .. v5}, LC4/f;->b(LQj/g;Ljava/lang/Object;Lei/e;Lz0/n;II)Lz0/t0;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    move-object v4, p0

    .line 214
    check-cast v4, Loi/p;

    .line 215
    .line 216
    if-nez v4, :cond_6

    .line 217
    .line 218
    const p0, -0x5bd81d4b

    .line 219
    .line 220
    .line 221
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 222
    .line 223
    .line 224
    invoke-interface {v3}, Lz0/n;->J()V

    .line 225
    .line 226
    .line 227
    goto :goto_1

    .line 228
    :cond_6
    const p0, -0x5bd81d4a

    .line 229
    .line 230
    .line 231
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 232
    .line 233
    .line 234
    move-object v5, v3

    .line 235
    iget-object v3, v6, LZ2/l;->h:LZ2/k1;

    .line 236
    .line 237
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    check-cast p0, LO1/h;

    .line 242
    .line 243
    iget-wide v1, p0, LO1/h;->a:J

    .line 244
    .line 245
    const/4 v0, 0x0

    .line 246
    invoke-static/range {v0 .. v5}, LZ2/j1;->a(IJLZ2/k1;Loi/p;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    move-object v3, v5

    .line 250
    invoke-interface {v3}, Lz0/n;->J()V

    .line 251
    .line 252
    .line 253
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    :goto_1
    if-nez v7, :cond_7

    .line 256
    .line 257
    const p0, -0x4d490390

    .line 258
    .line 259
    .line 260
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 261
    .line 262
    .line 263
    invoke-static {v3, v8}, LZ2/w0;->a(Lz0/n;I)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v3}, Lz0/n;->J()V

    .line 267
    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_7
    const p0, -0x4d49195c

    .line 271
    .line 272
    .line 273
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 274
    .line 275
    .line 276
    invoke-interface {v3}, Lz0/n;->J()V

    .line 277
    .line 278
    .line 279
    :goto_2
    invoke-interface {v3}, Lz0/n;->J()V

    .line 280
    .line 281
    .line 282
    goto :goto_3

    .line 283
    :cond_8
    const p0, -0x5bd6e6ce

    .line 284
    .line 285
    .line 286
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-static {v3, v8}, LZ2/w0;->a(Lz0/n;I)V

    .line 290
    .line 291
    .line 292
    invoke-interface {v3}, Lz0/n;->J()V

    .line 293
    .line 294
    .line 295
    :goto_3
    invoke-interface {v3, v6}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    move-result p0

    .line 299
    invoke-interface {v3}, Lz0/n;->A()Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    if-nez p0, :cond_9

    .line 304
    .line 305
    if-ne p1, p2, :cond_a

    .line 306
    .line 307
    :cond_9
    new-instance p1, LO4/B;

    .line 308
    .line 309
    const/4 p0, 0x4

    .line 310
    invoke-direct {p1, v6, p0}, LO4/B;-><init>(Ljava/lang/Object;I)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v3, p1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    :cond_a
    check-cast p1, Loi/a;

    .line 317
    .line 318
    invoke-interface {v3, p1}, Lz0/n;->D(Loi/a;)V

    .line 319
    .line 320
    .line 321
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    .line 323
    return-object p0

    .line 324
    nop

    .line 325
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.class public final Lf/d;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ZLoi/a;Lz0/n;II)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const v0, -0x158b58d6

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    const/4 v0, 0x1

    .line 9
    and-int/lit8 v1, p4, 0x1

    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    or-int/lit8 v3, p3, 0x6

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    and-int/lit8 v3, p3, 0x6

    .line 18
    .line 19
    if-nez v3, :cond_2

    .line 20
    .line 21
    invoke-virtual {p2, p0}, Lz0/q;->c(Z)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    move v3, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v3, 0x2

    .line 30
    :goto_0
    or-int/2addr v3, p3

    .line 31
    goto :goto_1

    .line 32
    :cond_2
    move v3, p3

    .line 33
    :goto_1
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    const/16 v4, 0x20

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_3
    const/16 v4, 0x10

    .line 43
    .line 44
    :goto_2
    or-int/2addr v3, v4

    .line 45
    and-int/lit8 v4, v3, 0x13

    .line 46
    .line 47
    const/16 v5, 0x12

    .line 48
    .line 49
    if-ne v4, v5, :cond_5

    .line 50
    .line 51
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_4

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_c

    .line 62
    .line 63
    :cond_5
    :goto_3
    if-eqz v1, :cond_6

    .line 64
    .line 65
    move p0, v0

    .line 66
    :cond_6
    invoke-static {p1, p2}, LC4/f;->j(Ljava/lang/Object;Lz0/n;)Lz0/t0;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 75
    .line 76
    if-ne v4, v5, :cond_7

    .line 77
    .line 78
    new-instance v4, Lf/d$d;

    .line 79
    .line 80
    invoke-direct {v4, v1, p0}, Lf/d$d;-><init>(Lz0/t0;Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_7
    check-cast v4, Lf/d$d;

    .line 87
    .line 88
    and-int/lit8 v1, v3, 0xe

    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    if-ne v1, v2, :cond_8

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_8
    move v0, v3

    .line 95
    :goto_4
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v1

    .line 99
    if-nez v0, :cond_9

    .line 100
    .line 101
    if-ne v1, v5, :cond_a

    .line 102
    .line 103
    :cond_9
    new-instance v1, Lf/d$a;

    .line 104
    .line 105
    invoke-direct {v1, v4, p0}, Lf/d$a;-><init>(Lf/d$d;Z)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_a
    check-cast v1, Loi/a;

    .line 112
    .line 113
    sget-object v0, Lz0/V;->a:Lz0/S;

    .line 114
    .line 115
    invoke-virtual {p2, v1}, Lz0/q;->D(Loi/a;)V

    .line 116
    .line 117
    .line 118
    sget-object v0, Lf/i;->a:Lz0/T;

    .line 119
    .line 120
    invoke-virtual {p2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Le/C;

    .line 125
    .line 126
    const/4 v1, 0x0

    .line 127
    if-nez v0, :cond_f

    .line 128
    .line 129
    const v0, 0x206f5359

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 133
    .line 134
    .line 135
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 136
    .line 137
    invoke-virtual {p2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/view/View;

    .line 142
    .line 143
    const-string v2, "<this>"

    .line 144
    .line 145
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :goto_5
    if-eqz v0, :cond_e

    .line 149
    .line 150
    const v2, 0x7f0a0b60

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    instance-of v6, v2, Le/C;

    .line 158
    .line 159
    if-eqz v6, :cond_b

    .line 160
    .line 161
    check-cast v2, Le/C;

    .line 162
    .line 163
    goto :goto_6

    .line 164
    :cond_b
    move-object v2, v1

    .line 165
    :goto_6
    if-eqz v2, :cond_c

    .line 166
    .line 167
    move-object v0, v2

    .line 168
    goto :goto_7

    .line 169
    :cond_c
    invoke-static {v0}, LN5/b0;->f(Landroid/view/View;)Landroid/view/ViewParent;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    instance-of v2, v0, Landroid/view/View;

    .line 174
    .line 175
    if-eqz v2, :cond_d

    .line 176
    .line 177
    check-cast v0, Landroid/view/View;

    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_d
    move-object v0, v1

    .line 181
    goto :goto_5

    .line 182
    :cond_e
    move-object v0, v1

    .line 183
    :goto_7
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 184
    .line 185
    .line 186
    goto :goto_8

    .line 187
    :cond_f
    const v2, 0x206f49c8

    .line 188
    .line 189
    .line 190
    invoke-virtual {p2, v2}, Lz0/q;->P(I)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 194
    .line 195
    .line 196
    :goto_8
    if-nez v0, :cond_12

    .line 197
    .line 198
    const v0, 0x206f5b2c

    .line 199
    .line 200
    .line 201
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 205
    .line 206
    invoke-virtual {p2, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Landroid/content/Context;

    .line 211
    .line 212
    :goto_9
    instance-of v2, v0, Landroid/content/ContextWrapper;

    .line 213
    .line 214
    if-eqz v2, :cond_11

    .line 215
    .line 216
    instance-of v2, v0, Le/C;

    .line 217
    .line 218
    if-eqz v2, :cond_10

    .line 219
    .line 220
    move-object v1, v0

    .line 221
    goto :goto_a

    .line 222
    :cond_10
    check-cast v0, Landroid/content/ContextWrapper;

    .line 223
    .line 224
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    goto :goto_9

    .line 229
    :cond_11
    :goto_a
    move-object v0, v1

    .line 230
    check-cast v0, Le/C;

    .line 231
    .line 232
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 233
    .line 234
    .line 235
    goto :goto_b

    .line 236
    :cond_12
    const v1, 0x206f4a19

    .line 237
    .line 238
    .line 239
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 243
    .line 244
    .line 245
    :goto_b
    if-eqz v0, :cond_16

    .line 246
    .line 247
    invoke-interface {v0}, Le/C;->m0()Le/y;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->getLocalLifecycleOwner()Lz0/O0;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    check-cast v1, Landroidx/lifecycle/C;

    .line 260
    .line 261
    invoke-virtual {p2, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v2

    .line 265
    invoke-virtual {p2, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    or-int/2addr v2, v3

    .line 270
    invoke-virtual {p2}, Lz0/q;->A()Ljava/lang/Object;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    if-nez v2, :cond_13

    .line 275
    .line 276
    if-ne v3, v5, :cond_14

    .line 277
    .line 278
    :cond_13
    new-instance v3, Lf/d$b;

    .line 279
    .line 280
    invoke-direct {v3, v0, v1, v4}, Lf/d$b;-><init>(Le/y;Landroidx/lifecycle/C;Lf/d$d;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {p2, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_14
    check-cast v3, Loi/l;

    .line 287
    .line 288
    invoke-static {v1, v0, v3, p2}, Lz0/V;->a(Ljava/lang/Object;Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 289
    .line 290
    .line 291
    :goto_c
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 292
    .line 293
    .line 294
    move-result-object p2

    .line 295
    if-eqz p2, :cond_15

    .line 296
    .line 297
    new-instance v0, Lf/d$c;

    .line 298
    .line 299
    invoke-direct {v0, p0, p1, p3, p4}, Lf/d$c;-><init>(ZLoi/a;II)V

    .line 300
    .line 301
    .line 302
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 303
    .line 304
    :cond_15
    return-void

    .line 305
    :cond_16
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 306
    .line 307
    const-string p1, "No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner"

    .line 308
    .line 309
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 310
    .line 311
    .line 312
    throw p0
.end method

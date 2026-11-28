.class public final Lbc/e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lbc/e$a;
    }
.end annotation


# direct methods
.method public static final a(LH0/h;Lz0/n;I)V
    .locals 20

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move/from16 v7, p2

    .line 4
    .line 5
    const v0, -0x7a5b2020

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    or-int/2addr v0, v7

    .line 25
    and-int/lit8 v2, v0, 0x3

    .line 26
    .line 27
    if-ne v2, v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_2

    .line 40
    .line 41
    :cond_2
    :goto_1
    new-instance v8, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;

    .line 42
    .line 43
    sget-object v1, LRb/n;->d:Lz0/E1;

    .line 44
    .line 45
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Lbc/a;

    .line 50
    .line 51
    iget-wide v9, v2, Lbc/a;->J:J

    .line 52
    .line 53
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lbc/a;

    .line 58
    .line 59
    iget-wide v11, v2, Lbc/a;->b:J

    .line 60
    .line 61
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lbc/a;

    .line 66
    .line 67
    iget-wide v13, v2, Lbc/a;->t:J

    .line 68
    .line 69
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    check-cast v2, Lbc/a;

    .line 74
    .line 75
    iget-wide v5, v2, Lbc/a;->u:J

    .line 76
    .line 77
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    check-cast v1, Lbc/a;

    .line 82
    .line 83
    iget-wide v1, v1, Lbc/a;->z:J

    .line 84
    .line 85
    const/16 v19, 0x0

    .line 86
    .line 87
    move-wide/from16 v17, v1

    .line 88
    .line 89
    move-wide v15, v5

    .line 90
    invoke-direct/range {v8 .. v19}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;-><init>(JJJJJLkotlin/jvm/internal/g;)V

    .line 91
    .line 92
    .line 93
    sget-object v1, LRb/n;->e:Lz0/E1;

    .line 94
    .line 95
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Lbc/g;

    .line 100
    .line 101
    iget-object v2, v2, Lbc/g;->B:Lg8/a;

    .line 102
    .line 103
    invoke-virtual {v2, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Lbc/g;

    .line 112
    .line 113
    iget-object v5, v5, Lbc/g;->d:Lg8/a;

    .line 114
    .line 115
    invoke-virtual {v5, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    check-cast v6, Lbc/g;

    .line 124
    .line 125
    iget-object v6, v6, Lbc/g;->w:Lg8/a;

    .line 126
    .line 127
    invoke-virtual {v6, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-virtual {v4, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    check-cast v1, Lbc/g;

    .line 136
    .line 137
    iget-object v1, v1, Lbc/g;->l:Lg8/a;

    .line 138
    .line 139
    invoke-virtual {v1, v4}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    new-instance v9, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;

    .line 144
    .line 145
    invoke-direct {v9, v2, v1, v6, v5}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;-><init>(Lz1/X;Lz1/X;Lz1/X;Lz1/X;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v4}, LRb/I;->a(Lz0/n;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    shl-int/lit8 v0, v0, 0x9

    .line 153
    .line 154
    and-int/lit16 v5, v0, 0x1c00

    .line 155
    .line 156
    const/4 v6, 0x0

    .line 157
    move-object v0, v8

    .line 158
    move-object v1, v9

    .line 159
    invoke-static/range {v0 .. v6}, Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitThemeKt;->OnBoardingKitTheme(Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitColorScheme;Lcom/apple/applemediaservices/onboardingkit/theme/OnBoardingKitTypography;ZLoi/p;Lz0/n;II)V

    .line 160
    .line 161
    .line 162
    :goto_2
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    if-eqz v0, :cond_3

    .line 167
    .line 168
    new-instance v1, Lb0/n0;

    .line 169
    .line 170
    const/4 v2, 0x1

    .line 171
    invoke-direct {v1, v7, v2, v3}, Lb0/n0;-><init>(IILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 175
    .line 176
    :cond_3
    return-void
.end method

.method public static final b(ZLH0/h;Lz0/n;II)V
    .locals 7

    .line 1
    const v0, -0x24dcb63b

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    and-int/lit8 v0, p3, 0x6

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    and-int/lit8 v0, p4, 0x1

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p2, p0}, Lz0/q;->c(Z)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int/2addr v0, p3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v0, p3

    .line 28
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 29
    .line 30
    if-nez v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    const/16 v1, 0x20

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/16 v1, 0x10

    .line 42
    .line 43
    :goto_2
    or-int/2addr v0, v1

    .line 44
    :cond_3
    and-int/lit8 v0, v0, 0x13

    .line 45
    .line 46
    const/16 v1, 0x12

    .line 47
    .line 48
    if-ne v0, v1, :cond_5

    .line 49
    .line 50
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_4

    .line 55
    .line 56
    goto :goto_3

    .line 57
    :cond_4
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 58
    .line 59
    .line 60
    goto/16 :goto_b

    .line 61
    .line 62
    :cond_5
    :goto_3
    invoke-virtual {p2}, Lz0/q;->z0()V

    .line 63
    .line 64
    .line 65
    and-int/lit8 v0, p3, 0x1

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    invoke-virtual {p2}, Lz0/q;->g0()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_6
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 77
    .line 78
    .line 79
    and-int/lit8 v0, p4, 0x1

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_7
    :goto_4
    and-int/lit8 v0, p4, 0x1

    .line 83
    .line 84
    if-eqz v0, :cond_8

    .line 85
    .line 86
    invoke-static {p2}, LB3/h;->m(Lz0/n;)Z

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    :cond_8
    :goto_5
    invoke-virtual {p2}, Lz0/q;->Z()V

    .line 91
    .line 92
    .line 93
    sget-object v0, LW8/e;->a:LW8/e;

    .line 94
    .line 95
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    invoke-static {p2}, LW8/e;->a(Lz0/n;)LW8/a;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    sget-object v1, Lbc/e$a;->a:[I

    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    aget v0, v1, v0

    .line 109
    .line 110
    packed-switch v0, :pswitch_data_0

    .line 111
    .line 112
    .line 113
    new-instance p0, Lai/n;

    .line 114
    .line 115
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 116
    .line 117
    .line 118
    throw p0

    .line 119
    :pswitch_0
    sget-object v0, Lbc/r;->a:Lbc/l;

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :pswitch_1
    sget-object v0, Lbc/q;->a:Lbc/l;

    .line 123
    .line 124
    goto :goto_6

    .line 125
    :pswitch_2
    sget-object v0, Lbc/p;->a:Lbc/l;

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :pswitch_3
    sget-object v0, Lbc/o;->a:Lbc/l;

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :pswitch_4
    sget-object v0, Lbc/n;->a:Lbc/l;

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :pswitch_5
    sget-object v0, Lbc/m;->a:Lbc/l;

    .line 135
    .line 136
    :goto_6
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 137
    .line 138
    invoke-virtual {p2, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    check-cast v1, Landroid/content/res/Resources;

    .line 143
    .line 144
    const v2, 0x7f050012

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez p0, :cond_a

    .line 152
    .line 153
    new-instance v2, Lkotlin/Pair;

    .line 154
    .line 155
    if-eqz v1, :cond_9

    .line 156
    .line 157
    sget-object v1, Lbc/u;->a:Lbc/a;

    .line 158
    .line 159
    goto :goto_7

    .line 160
    :cond_9
    sget-object v1, Lbc/t;->a:Lbc/a;

    .line 161
    .line 162
    :goto_7
    sget-object v3, Lbc/v;->a:Lw0/o0;

    .line 163
    .line 164
    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    goto :goto_9

    .line 168
    :cond_a
    new-instance v2, Lkotlin/Pair;

    .line 169
    .line 170
    if-eqz v1, :cond_b

    .line 171
    .line 172
    sget-object v1, Lbc/j;->a:Lbc/a;

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_b
    sget-object v1, Lbc/i;->a:Lbc/a;

    .line 176
    .line 177
    :goto_8
    sget-object v3, Lbc/k;->a:Lw0/o0;

    .line 178
    .line 179
    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :goto_9
    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    check-cast v1, Lbc/a;

    .line 187
    .line 188
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, Lw0/o0;

    .line 193
    .line 194
    const v3, 0x37c52a9a

    .line 195
    .line 196
    .line 197
    invoke-virtual {p2, v3}, Lz0/q;->P(I)V

    .line 198
    .line 199
    .line 200
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 201
    .line 202
    const/16 v4, 0x1f

    .line 203
    .line 204
    const/4 v5, 0x0

    .line 205
    const/4 v6, 0x1

    .line 206
    if-lt v3, v4, :cond_c

    .line 207
    .line 208
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 209
    .line 210
    invoke-virtual {p2, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 211
    .line 212
    .line 213
    move-result-object v3

    .line 214
    check-cast v3, Landroid/content/res/Configuration;

    .line 215
    .line 216
    invoke-static {v3}, Lp1/k;->a(Landroid/content/res/Configuration;)I

    .line 217
    .line 218
    .line 219
    move-result v3

    .line 220
    if-lez v3, :cond_c

    .line 221
    .line 222
    move v3, v6

    .line 223
    goto :goto_a

    .line 224
    :cond_c
    move v3, v5

    .line 225
    :goto_a
    invoke-virtual {p2, v5}, Lz0/q;->Y(Z)V

    .line 226
    .line 227
    .line 228
    sget-object v4, LRb/n;->c:Lz0/E1;

    .line 229
    .line 230
    invoke-virtual {v4, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 235
    .line 236
    invoke-virtual {v4, v1}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 241
    .line 242
    sget-object v5, Lbc/x;->a:LBa/q;

    .line 243
    .line 244
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v5, v3}, LBa/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    invoke-virtual {v4, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 253
    .line 254
    .line 255
    move-result-object v3

    .line 256
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 257
    .line 258
    sget-object v5, Lbc/w;->a:Lbc/f;

    .line 259
    .line 260
    invoke-virtual {v4, v5}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 261
    .line 262
    .line 263
    move-result-object v4

    .line 264
    filled-new-array {v0, v1, v3, v4}, [Lz0/P0;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    new-instance v1, Lbc/d;

    .line 269
    .line 270
    invoke-direct {v1, v2, p1}, Lbc/d;-><init>(Lw0/o0;LH0/h;)V

    .line 271
    .line 272
    .line 273
    const v2, 0x7f4fe85

    .line 274
    .line 275
    .line 276
    invoke-static {v2, v6, v1, p2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    const/16 v2, 0x38

    .line 281
    .line 282
    invoke-static {v0, v1, p2, v2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 283
    .line 284
    .line 285
    :goto_b
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 286
    .line 287
    .line 288
    move-result-object p2

    .line 289
    if-eqz p2, :cond_d

    .line 290
    .line 291
    new-instance v0, Lbc/b;

    .line 292
    .line 293
    invoke-direct {v0, p0, p1, p3, p4}, Lbc/b;-><init>(ZLH0/h;II)V

    .line 294
    .line 295
    .line 296
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 297
    .line 298
    :cond_d
    return-void

    .line 299
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

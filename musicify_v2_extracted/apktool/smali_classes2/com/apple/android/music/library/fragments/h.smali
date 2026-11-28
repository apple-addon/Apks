.class public final Lcom/apple/android/music/library/fragments/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/library/fragments/h;

.field public static final b:Lz0/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/library/fragments/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Lz0/n;I)V
    .locals 27

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    const v1, 0x302b92df

    .line 4
    .line 5
    .line 6
    move-object/from16 v2, p1

    .line 7
    .line 8
    invoke-interface {v2, v1}, Lz0/n;->i(I)Lz0/q;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v0, 0x3

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-ne v2, v3, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-nez v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 25
    .line 26
    .line 27
    move-object/from16 v23, v1

    .line 28
    .line 29
    goto :goto_3

    .line 30
    :cond_1
    :goto_0
    sget-object v2, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 31
    .line 32
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Integer;

    .line 37
    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const v3, 0x7f0a006b

    .line 46
    .line 47
    .line 48
    if-ne v2, v3, :cond_3

    .line 49
    .line 50
    const v2, 0x7f1405ea

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    :goto_1
    const v2, 0x7f140804

    .line 55
    .line 56
    .line 57
    :goto_2
    invoke-static {v1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 62
    .line 63
    const/high16 v4, 0x3f800000    # 1.0f

    .line 64
    .line 65
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    sget v4, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v6, 0x1

    .line 73
    invoke-static {v3, v5, v4, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 78
    .line 79
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Lbc/a;

    .line 84
    .line 85
    iget-wide v4, v4, Lbc/a;->z:J

    .line 86
    .line 87
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 88
    .line 89
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v6

    .line 93
    check-cast v6, Lbc/g;

    .line 94
    .line 95
    iget-object v6, v6, Lbc/g;->j:Lg8/a;

    .line 96
    .line 97
    invoke-virtual {v6, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 98
    .line 99
    .line 100
    move-result-object v22

    .line 101
    new-instance v14, LK1/h;

    .line 102
    .line 103
    const/4 v6, 0x3

    .line 104
    invoke-direct {v14, v6}, LK1/h;-><init>(I)V

    .line 105
    .line 106
    .line 107
    const/16 v21, 0x0

    .line 108
    .line 109
    const/16 v24, 0x30

    .line 110
    .line 111
    const-wide/16 v6, 0x0

    .line 112
    .line 113
    const/4 v8, 0x0

    .line 114
    const/4 v9, 0x0

    .line 115
    const/4 v10, 0x0

    .line 116
    const-wide/16 v11, 0x0

    .line 117
    .line 118
    const/4 v13, 0x0

    .line 119
    const-wide/16 v15, 0x0

    .line 120
    .line 121
    const/16 v17, 0x0

    .line 122
    .line 123
    const/16 v18, 0x0

    .line 124
    .line 125
    const/16 v19, 0x0

    .line 126
    .line 127
    const/16 v20, 0x0

    .line 128
    .line 129
    const/16 v25, 0x0

    .line 130
    .line 131
    const v26, 0x1fbf8

    .line 132
    .line 133
    .line 134
    move-object/from16 v23, v1

    .line 135
    .line 136
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 137
    .line 138
    .line 139
    :goto_3
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    if-eqz v1, :cond_4

    .line 144
    .line 145
    new-instance v2, Lb0/R1;

    .line 146
    .line 147
    const/4 v3, 0x1

    .line 148
    move-object/from16 v4, p0

    .line 149
    .line 150
    invoke-direct {v2, v0, v3, v4}, Lb0/R1;-><init>(IILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 154
    .line 155
    :cond_4
    return-void
.end method

.method public final b(Loi/l;Loi/l;Lz0/n;I)V
    .locals 21
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "LOa/d;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const v4, -0x6e8385d4

    .line 9
    .line 10
    .line 11
    move-object/from16 v5, p3

    .line 12
    .line 13
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    const/4 v6, 0x2

    .line 22
    const/4 v7, 0x4

    .line 23
    if-eqz v5, :cond_0

    .line 24
    .line 25
    move v5, v7

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v5, v6

    .line 28
    :goto_0
    or-int/2addr v5, v2

    .line 29
    invoke-virtual {v4, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v8

    .line 33
    if-eqz v8, :cond_1

    .line 34
    .line 35
    const/16 v8, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v8, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v5, v8

    .line 41
    and-int/lit16 v8, v5, 0x93

    .line 42
    .line 43
    const/16 v10, 0x92

    .line 44
    .line 45
    if-ne v8, v10, :cond_4

    .line 46
    .line 47
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result v8

    .line 51
    if-nez v8, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    :cond_3
    move-object/from16 v18, v4

    .line 58
    .line 59
    goto/16 :goto_6

    .line 60
    .line 61
    :cond_4
    :goto_2
    const/4 v8, 0x3

    .line 62
    const/4 v10, 0x0

    .line 63
    invoke-static {v10, v4, v10, v8}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 64
    .line 65
    .line 66
    move-result-object v13

    .line 67
    invoke-static {v4}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 68
    .line 69
    .line 70
    move-result-object v8

    .line 71
    if-eqz v8, :cond_e

    .line 72
    .line 73
    instance-of v11, v8, Landroidx/lifecycle/q;

    .line 74
    .line 75
    if-eqz v11, :cond_5

    .line 76
    .line 77
    move-object v11, v8

    .line 78
    check-cast v11, Landroidx/lifecycle/q;

    .line 79
    .line 80
    invoke-interface {v11}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 81
    .line 82
    .line 83
    move-result-object v11

    .line 84
    goto :goto_3

    .line 85
    :cond_5
    sget-object v11, Ls3/a$a;->b:Ls3/a$a;

    .line 86
    .line 87
    :goto_3
    sget-object v12, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 88
    .line 89
    const-class v14, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 90
    .line 91
    invoke-virtual {v12, v14}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 92
    .line 93
    .line 94
    move-result-object v12

    .line 95
    invoke-static {v12, v8, v11, v4}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 100
    .line 101
    sget-object v11, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 102
    .line 103
    invoke-virtual {v11}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v11

    .line 107
    check-cast v11, Ljava/lang/Integer;

    .line 108
    .line 109
    if-eqz v11, :cond_3

    .line 110
    .line 111
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    sget-object v12, Lz0/n$a;->a:Lz0/n$a$a;

    .line 116
    .line 117
    if-ne v11, v12, :cond_6

    .line 118
    .line 119
    sget-object v11, Lz0/V;->a:Lz0/S;

    .line 120
    .line 121
    invoke-virtual {v4}, Lz0/q;->p()Lei/e;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    invoke-static {v11, v4}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 126
    .line 127
    .line 128
    move-result-object v11

    .line 129
    :cond_6
    check-cast v11, LNj/G;

    .line 130
    .line 131
    const v14, -0x32e63d67    # -1.612292E8f

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v14}, Lz0/q;->P(I)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v14

    .line 141
    if-ne v14, v12, :cond_7

    .line 142
    .line 143
    new-instance v14, Lcom/apple/android/music/collection2/fragment/c;

    .line 144
    .line 145
    invoke-direct {v14, v11, v3, v13}, Lcom/apple/android/music/collection2/fragment/c;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v4, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    :cond_7
    check-cast v14, Loi/a;

    .line 152
    .line 153
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 154
    .line 155
    .line 156
    sget-object v11, LRb/n;->c:Lz0/E1;

    .line 157
    .line 158
    invoke-virtual {v4, v11}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    check-cast v11, Lbc/l;

    .line 163
    .line 164
    iget v11, v11, Lbc/l;->b:F

    .line 165
    .line 166
    invoke-static {v11, v6}, LS/O0;->a(FI)LS/T0;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    sget v11, Lcom/apple/android/music/library/fragments/o;->a:F

    .line 171
    .line 172
    sget-wide v15, LV0/y;->h:J

    .line 173
    .line 174
    const v9, -0x32e51cd5

    .line 175
    .line 176
    .line 177
    invoke-virtual {v4, v9}, Lz0/q;->P(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v9

    .line 184
    if-ne v9, v12, :cond_8

    .line 185
    .line 186
    new-instance v9, LSa/h;

    .line 187
    .line 188
    invoke-direct {v9, v3}, LSa/h;-><init>(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_8
    check-cast v9, Loi/a;

    .line 195
    .line 196
    invoke-virtual {v4, v10}, Lz0/q;->Y(Z)V

    .line 197
    .line 198
    .line 199
    const v3, -0x32e5d4ad    # -1.6165816E8f

    .line 200
    .line 201
    .line 202
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result v3

    .line 209
    and-int/lit8 v10, v5, 0xe

    .line 210
    .line 211
    if-ne v10, v7, :cond_9

    .line 212
    .line 213
    const/4 v7, 0x1

    .line 214
    goto :goto_4

    .line 215
    :cond_9
    const/4 v7, 0x0

    .line 216
    :goto_4
    or-int/2addr v3, v7

    .line 217
    and-int/lit8 v5, v5, 0x70

    .line 218
    .line 219
    const/16 v7, 0x20

    .line 220
    .line 221
    if-ne v5, v7, :cond_a

    .line 222
    .line 223
    const/16 v17, 0x1

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_a
    const/16 v17, 0x0

    .line 227
    .line 228
    :goto_5
    or-int v3, v3, v17

    .line 229
    .line 230
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    if-nez v3, :cond_b

    .line 235
    .line 236
    if-ne v5, v12, :cond_c

    .line 237
    .line 238
    :cond_b
    new-instance v5, Lcom/apple/android/music/library/fragments/e;

    .line 239
    .line 240
    invoke-direct {v5, v8, v0, v14, v1}, Lcom/apple/android/music/library/fragments/e;-><init>(Lcom/apple/android/music/library/LibraryDetailsViewModel;Loi/l;Loi/a;Loi/l;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_c
    check-cast v5, Loi/l;

    .line 247
    .line 248
    const/4 v3, 0x0

    .line 249
    invoke-virtual {v4, v3}, Lz0/q;->Y(Z)V

    .line 250
    .line 251
    .line 252
    sget-object v17, Lcom/apple/android/music/library/fragments/a;->c:LH0/h;

    .line 253
    .line 254
    move-object v14, v9

    .line 255
    move-wide v8, v15

    .line 256
    const/4 v15, 0x0

    .line 257
    const v19, 0xc00d80

    .line 258
    .line 259
    .line 260
    move-object/from16 v16, v5

    .line 261
    .line 262
    const/4 v5, 0x0

    .line 263
    move v7, v11

    .line 264
    const-wide/16 v10, 0x0

    .line 265
    .line 266
    const/4 v12, 0x0

    .line 267
    const/16 v20, 0x131

    .line 268
    .line 269
    move-object/from16 v18, v4

    .line 270
    .line 271
    invoke-static/range {v5 .. v20}, Lcom/apple/android/music/ui/modal/x0;->a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V

    .line 272
    .line 273
    .line 274
    :goto_6
    invoke-virtual/range {v18 .. v18}, Lz0/q;->a0()Lz0/S0;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    if-eqz v3, :cond_d

    .line 279
    .line 280
    new-instance v4, Lcom/apple/android/music/library/fragments/f;

    .line 281
    .line 282
    move-object/from16 v5, p0

    .line 283
    .line 284
    invoke-direct {v4, v5, v0, v1, v2}, Lcom/apple/android/music/library/fragments/f;-><init>(Lcom/apple/android/music/library/fragments/h;Loi/l;Loi/l;I)V

    .line 285
    .line 286
    .line 287
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 288
    .line 289
    :cond_d
    return-void

    .line 290
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 291
    .line 292
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 293
    .line 294
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw v0
.end method

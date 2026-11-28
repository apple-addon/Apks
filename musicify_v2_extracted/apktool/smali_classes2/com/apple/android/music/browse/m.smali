.class public final Lcom/apple/android/music/browse/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lcom/apple/android/music/browse/m;

.field public static final b:Lz0/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/browse/m;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/browse/m;->a:Lcom/apple/android/music/browse/m;

    .line 7
    .line 8
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/apple/android/music/browse/m;->b:Lz0/C0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a(Loi/l;Lz0/n;I)V
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/model/Link;",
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
    move/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x2

    .line 8
    const v5, -0x76fa47f9

    .line 9
    .line 10
    .line 11
    move-object/from16 v6, p2

    .line 12
    .line 13
    invoke-interface {v6, v5}, Lz0/n;->i(I)Lz0/q;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    invoke-virtual {v5, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    if-eqz v6, :cond_0

    .line 22
    .line 23
    move v6, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v6, v4

    .line 26
    :goto_0
    or-int/2addr v6, v1

    .line 27
    and-int/lit8 v7, v6, 0x13

    .line 28
    .line 29
    const/16 v8, 0x12

    .line 30
    .line 31
    if-ne v7, v8, :cond_3

    .line 32
    .line 33
    invoke-virtual {v5}, Lz0/q;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v7

    .line 37
    if-nez v7, :cond_1

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    invoke-virtual {v5}, Lz0/q;->I()V

    .line 41
    .line 42
    .line 43
    :cond_2
    move-object/from16 v19, v5

    .line 44
    .line 45
    goto/16 :goto_4

    .line 46
    .line 47
    :cond_3
    :goto_1
    invoke-static {v5}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    if-eqz v7, :cond_c

    .line 52
    .line 53
    instance-of v8, v7, Landroidx/lifecycle/q;

    .line 54
    .line 55
    if-eqz v8, :cond_4

    .line 56
    .line 57
    move-object v8, v7

    .line 58
    check-cast v8, Landroidx/lifecycle/q;

    .line 59
    .line 60
    invoke-interface {v8}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    sget-object v8, Ls3/a$a;->b:Ls3/a$a;

    .line 66
    .line 67
    :goto_2
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 68
    .line 69
    const-class v10, Lcom/apple/android/music/browse/TopChartViewModel;

    .line 70
    .line 71
    invoke-virtual {v9, v10}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 72
    .line 73
    .line 74
    move-result-object v9

    .line 75
    invoke-static {v9, v7, v8, v5}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    check-cast v7, Lcom/apple/android/music/browse/TopChartViewModel;

    .line 80
    .line 81
    const/4 v8, 0x3

    .line 82
    invoke-static {v2, v5, v2, v8}, Lw0/N2;->f(ZLz0/n;II)Lw0/n4;

    .line 83
    .line 84
    .line 85
    move-result-object v14

    .line 86
    sget-object v8, Lcom/apple/android/music/browse/m;->b:Lz0/C0;

    .line 87
    .line 88
    invoke-virtual {v8}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    check-cast v8, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    if-eqz v8, :cond_2

    .line 99
    .line 100
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 105
    .line 106
    if-ne v8, v9, :cond_5

    .line 107
    .line 108
    sget-object v8, Lz0/V;->a:Lz0/S;

    .line 109
    .line 110
    invoke-virtual {v5}, Lz0/q;->p()Lei/e;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-static {v8, v5}, LI/B0;->f(Lei/e;Lz0/q;)Lz0/e1;

    .line 115
    .line 116
    .line 117
    move-result-object v8

    .line 118
    :cond_5
    check-cast v8, LNj/G;

    .line 119
    .line 120
    const v10, -0x6ba4a3e7

    .line 121
    .line 122
    .line 123
    invoke-virtual {v5, v10}, Lz0/q;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v10

    .line 130
    if-ne v10, v9, :cond_6

    .line 131
    .line 132
    new-instance v10, LBa/F;

    .line 133
    .line 134
    invoke-direct {v10, v8, v3, v14}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v5, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_6
    check-cast v10, Loi/a;

    .line 141
    .line 142
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 143
    .line 144
    .line 145
    sget-object v8, LRb/n;->c:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v5, v8}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v8

    .line 151
    check-cast v8, Lbc/l;

    .line 152
    .line 153
    iget v8, v8, Lbc/l;->b:F

    .line 154
    .line 155
    invoke-static {v8, v4}, LS/O0;->a(FI)LS/T0;

    .line 156
    .line 157
    .line 158
    move-result-object v8

    .line 159
    move-object v11, v8

    .line 160
    sget v8, Lcom/apple/android/music/browse/a;->a:F

    .line 161
    .line 162
    sget-wide v12, LV0/y;->h:J

    .line 163
    .line 164
    const v15, -0x6ba40935

    .line 165
    .line 166
    .line 167
    invoke-virtual {v5, v15}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v15

    .line 174
    if-ne v15, v9, :cond_7

    .line 175
    .line 176
    new-instance v15, LSa/i;

    .line 177
    .line 178
    invoke-direct {v15, v4}, LSa/i;-><init>(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_7
    check-cast v15, Loi/a;

    .line 185
    .line 186
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 187
    .line 188
    .line 189
    const v4, -0x6ba43fba

    .line 190
    .line 191
    .line 192
    invoke-virtual {v5, v4}, Lz0/q;->P(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v5, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    and-int/lit8 v6, v6, 0xe

    .line 200
    .line 201
    if-ne v6, v3, :cond_8

    .line 202
    .line 203
    const/4 v3, 0x1

    .line 204
    goto :goto_3

    .line 205
    :cond_8
    move v3, v2

    .line 206
    :goto_3
    or-int/2addr v3, v4

    .line 207
    invoke-virtual {v5}, Lz0/q;->A()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v4

    .line 211
    if-nez v3, :cond_9

    .line 212
    .line 213
    if-ne v4, v9, :cond_a

    .line 214
    .line 215
    :cond_9
    new-instance v4, Lcom/apple/android/music/browse/j;

    .line 216
    .line 217
    invoke-direct {v4, v7, v0, v10}, Lcom/apple/android/music/browse/j;-><init>(Lcom/apple/android/music/browse/TopChartViewModel;Loi/l;Loi/a;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v5, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 221
    .line 222
    .line 223
    :cond_a
    move-object/from16 v17, v4

    .line 224
    .line 225
    check-cast v17, Loi/l;

    .line 226
    .line 227
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 228
    .line 229
    .line 230
    sget-object v18, Lcom/apple/android/music/browse/b;->b:LH0/h;

    .line 231
    .line 232
    const/16 v16, 0x0

    .line 233
    .line 234
    const v20, 0xc00d80

    .line 235
    .line 236
    .line 237
    const/4 v6, 0x0

    .line 238
    move-object v7, v11

    .line 239
    move-wide v9, v12

    .line 240
    const-wide/16 v11, 0x0

    .line 241
    .line 242
    const/4 v13, 0x0

    .line 243
    const/16 v21, 0x131

    .line 244
    .line 245
    move-object/from16 v19, v5

    .line 246
    .line 247
    invoke-static/range {v6 .. v21}, Lcom/apple/android/music/ui/modal/x0;->a(LO0/i;LS/T0;FJJFLw0/n4;Loi/a;Loi/l;Loi/l;LH0/h;Lz0/n;II)V

    .line 248
    .line 249
    .line 250
    :goto_4
    invoke-virtual/range {v19 .. v19}, Lz0/q;->a0()Lz0/S0;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    if-eqz v3, :cond_b

    .line 255
    .line 256
    new-instance v4, Lcom/apple/android/music/browse/k;

    .line 257
    .line 258
    move-object/from16 v5, p0

    .line 259
    .line 260
    invoke-direct {v4, v5, v0, v1, v2}, Lcom/apple/android/music/browse/k;-><init>(Ljava/lang/Object;Lai/f;II)V

    .line 261
    .line 262
    .line 263
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 264
    .line 265
    :cond_b
    return-void

    .line 266
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 267
    .line 268
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 269
    .line 270
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    throw v0
.end method

.method public final b(Lz0/n;I)V
    .locals 27

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    const v1, 0x593d3d43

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
    and-int/lit8 v2, v0, 0x1

    .line 13
    .line 14
    if-nez v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Lz0/q;->j()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {v1}, Lz0/q;->I()V

    .line 24
    .line 25
    .line 26
    move-object/from16 v23, v1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    const v2, 0x7f14058d

    .line 30
    .line 31
    .line 32
    invoke-static {v1, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 37
    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 39
    .line 40
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    sget v4, Lcom/apple/android/music/ui/modal/H;->a:F

    .line 45
    .line 46
    const/4 v5, 0x0

    .line 47
    const/4 v6, 0x1

    .line 48
    invoke-static {v3, v5, v4, v6}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 53
    .line 54
    invoke-virtual {v1, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    check-cast v4, Lbc/a;

    .line 59
    .line 60
    iget-wide v4, v4, Lbc/a;->z:J

    .line 61
    .line 62
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 63
    .line 64
    invoke-virtual {v1, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    check-cast v6, Lbc/g;

    .line 69
    .line 70
    iget-object v6, v6, Lbc/g;->j:Lg8/a;

    .line 71
    .line 72
    invoke-virtual {v6, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 73
    .line 74
    .line 75
    move-result-object v22

    .line 76
    new-instance v14, LK1/h;

    .line 77
    .line 78
    const/4 v6, 0x3

    .line 79
    invoke-direct {v14, v6}, LK1/h;-><init>(I)V

    .line 80
    .line 81
    .line 82
    const/16 v21, 0x0

    .line 83
    .line 84
    const/16 v24, 0x30

    .line 85
    .line 86
    const-wide/16 v6, 0x0

    .line 87
    .line 88
    const/4 v8, 0x0

    .line 89
    const/4 v9, 0x0

    .line 90
    const/4 v10, 0x0

    .line 91
    const-wide/16 v11, 0x0

    .line 92
    .line 93
    const/4 v13, 0x0

    .line 94
    const-wide/16 v15, 0x0

    .line 95
    .line 96
    const/16 v17, 0x0

    .line 97
    .line 98
    const/16 v18, 0x0

    .line 99
    .line 100
    const/16 v19, 0x0

    .line 101
    .line 102
    const/16 v20, 0x0

    .line 103
    .line 104
    const/16 v25, 0x0

    .line 105
    .line 106
    const v26, 0x1fbf8

    .line 107
    .line 108
    .line 109
    move-object/from16 v23, v1

    .line 110
    .line 111
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 112
    .line 113
    .line 114
    :goto_1
    invoke-virtual/range {v23 .. v23}, Lz0/q;->a0()Lz0/S0;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_2

    .line 119
    .line 120
    new-instance v2, Lcom/apple/android/music/browse/i;

    .line 121
    .line 122
    move-object/from16 v3, p0

    .line 123
    .line 124
    invoke-direct {v2, v3, v0}, Lcom/apple/android/music/browse/i;-><init>(Lcom/apple/android/music/browse/m;I)V

    .line 125
    .line 126
    .line 127
    iput-object v2, v1, Lz0/S0;->d:Loi/p;

    .line 128
    .line 129
    :cond_2
    return-void
.end method

.class public final Lk8/i1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V
    .locals 13

    .line 1
    const v0, 0x508ce885

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x4

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    move p1, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move p1, v0

    .line 19
    :goto_0
    or-int/2addr p1, p2

    .line 20
    and-int/lit8 v2, p1, 0x3

    .line 21
    .line 22
    if-ne v2, v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 32
    .line 33
    .line 34
    goto/16 :goto_4

    .line 35
    .line 36
    :cond_2
    :goto_1
    sget-object v0, Lq3/c;->a:Lz0/O0;

    .line 37
    .line 38
    invoke-virtual {v7, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/lifecycle/C;

    .line 43
    .line 44
    const v2, -0x2f10b35f

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 55
    .line 56
    if-ne v2, v10, :cond_3

    .line 57
    .line 58
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-static {v2}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v7, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    move-object v11, v2

    .line 68
    check-cast v11, Lz0/t0;

    .line 69
    .line 70
    const/4 v12, 0x0

    .line 71
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 72
    .line 73
    .line 74
    const v2, -0x2f10a8ca

    .line 75
    .line 76
    .line 77
    invoke-virtual {v7, v2}, Lz0/q;->P(I)V

    .line 78
    .line 79
    .line 80
    and-int/lit8 p1, p1, 0xe

    .line 81
    .line 82
    const/4 v2, 0x1

    .line 83
    if-ne p1, v1, :cond_4

    .line 84
    .line 85
    move v3, v2

    .line 86
    goto :goto_2

    .line 87
    :cond_4
    move v3, v12

    .line 88
    :goto_2
    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    or-int/2addr v3, v4

    .line 93
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    if-nez v3, :cond_5

    .line 98
    .line 99
    if-ne v4, v10, :cond_6

    .line 100
    .line 101
    :cond_5
    new-instance v4, LCk/I;

    .line 102
    .line 103
    const/4 v3, 0x5

    .line 104
    invoke-direct {v4, v0, v3, p0}, LCk/I;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v7, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    :cond_6
    check-cast v4, Loi/l;

    .line 111
    .line 112
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 113
    .line 114
    .line 115
    invoke-static {v0, v4, v7}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 116
    .line 117
    .line 118
    new-instance v0, Li/e;

    .line 119
    .line 120
    invoke-direct {v0}, Li/a;-><init>()V

    .line 121
    .line 122
    .line 123
    const v3, -0x2f106b1d

    .line 124
    .line 125
    .line 126
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 127
    .line 128
    .line 129
    if-ne p1, v1, :cond_7

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_7
    move v2, v12

    .line 133
    :goto_3
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    if-nez v2, :cond_8

    .line 138
    .line 139
    if-ne p1, v10, :cond_9

    .line 140
    .line 141
    :cond_8
    new-instance p1, LBa/d0;

    .line 142
    .line 143
    invoke-direct {p1, p0, v11}, LBa/d0;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/t0;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v7, p1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_9
    check-cast p1, Loi/l;

    .line 150
    .line 151
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 152
    .line 153
    .line 154
    invoke-static {v0, p1, v7}, LW/K;->g(Li/e;Loi/l;Lz0/n;)Lf/j;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    const v0, 0x7f08041d

    .line 159
    .line 160
    .line 161
    const/16 v1, 0x36

    .line 162
    .line 163
    invoke-static {v0, v7, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    const v0, -0x2f104461

    .line 168
    .line 169
    .line 170
    invoke-virtual {v7, v0}, Lz0/q;->P(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    if-nez v0, :cond_a

    .line 182
    .line 183
    if-ne v1, v10, :cond_b

    .line 184
    .line 185
    :cond_a
    new-instance v1, LCk/V;

    .line 186
    .line 187
    const/4 v0, 0x7

    .line 188
    invoke-direct {v1, p1, v0}, LCk/V;-><init>(Ljava/lang/Object;I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 192
    .line 193
    .line 194
    :cond_b
    move-object v3, v1

    .line 195
    check-cast v3, Loi/a;

    .line 196
    .line 197
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 198
    .line 199
    .line 200
    const/4 v5, 0x1

    .line 201
    const/4 v6, 0x0

    .line 202
    const/4 v1, 0x0

    .line 203
    const/4 v4, 0x0

    .line 204
    const v8, 0x36006

    .line 205
    .line 206
    .line 207
    const/16 v9, 0x8

    .line 208
    .line 209
    invoke-static/range {v1 .. v9}, Lk8/q1;->a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V

    .line 210
    .line 211
    .line 212
    invoke-interface {v11}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    check-cast p1, Ljava/lang/Boolean;

    .line 217
    .line 218
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 219
    .line 220
    .line 221
    move-result p1

    .line 222
    if-eqz p1, :cond_d

    .line 223
    .line 224
    const p1, -0x2f10282b

    .line 225
    .line 226
    .line 227
    invoke-virtual {v7, p1}, Lz0/q;->P(I)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    if-ne p1, v10, :cond_c

    .line 235
    .line 236
    new-instance p1, Lk8/f1;

    .line 237
    .line 238
    const/4 v0, 0x0

    .line 239
    invoke-direct {p1, v11, v0}, Lk8/f1;-><init>(Lz0/t0;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v7, p1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_c
    check-cast p1, Loi/a;

    .line 246
    .line 247
    invoke-virtual {v7, v12}, Lz0/q;->Y(Z)V

    .line 248
    .line 249
    .line 250
    const/4 v0, 0x6

    .line 251
    invoke-static {p1, v7, v0}, Lk8/l1;->a(Loi/a;Lz0/n;I)V

    .line 252
    .line 253
    .line 254
    :cond_d
    :goto_4
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    if-eqz p1, :cond_e

    .line 259
    .line 260
    new-instance v0, Lb0/Y0;

    .line 261
    .line 262
    invoke-direct {v0, p0, p2}, Lb0/Y0;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;I)V

    .line 263
    .line 264
    .line 265
    iput-object v0, p1, Lz0/S0;->d:Loi/p;

    .line 266
    .line 267
    :cond_e
    return-void
.end method

.method public static final b(Lj8/C;Loi/l;Lz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj8/C;",
            "Loi/l<",
            "-",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x1fec9077

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const/4 v0, 0x4

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    move p2, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p2, 0x2

    .line 18
    :goto_0
    or-int/2addr p2, p3

    .line 19
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/16 v2, 0x20

    .line 24
    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    move v1, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    const/16 v1, 0x10

    .line 30
    .line 31
    :goto_1
    or-int/2addr p2, v1

    .line 32
    and-int/lit8 v1, p2, 0x13

    .line 33
    .line 34
    const/16 v3, 0x12

    .line 35
    .line 36
    if-ne v1, v3, :cond_3

    .line 37
    .line 38
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 46
    .line 47
    .line 48
    move-object v1, p0

    .line 49
    goto :goto_5

    .line 50
    :cond_3
    :goto_2
    const v1, 0x7f08041d

    .line 51
    .line 52
    .line 53
    const/16 v3, 0x36

    .line 54
    .line 55
    invoke-static {v1, v7, v3}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    const v3, 0x70980c77

    .line 60
    .line 61
    .line 62
    invoke-virtual {v7, v3}, Lz0/q;->P(I)V

    .line 63
    .line 64
    .line 65
    and-int/lit8 v3, p2, 0x70

    .line 66
    .line 67
    const/4 v4, 0x0

    .line 68
    const/4 v5, 0x1

    .line 69
    if-ne v3, v2, :cond_4

    .line 70
    .line 71
    move v2, v5

    .line 72
    goto :goto_3

    .line 73
    :cond_4
    move v2, v4

    .line 74
    :goto_3
    and-int/lit8 p2, p2, 0xe

    .line 75
    .line 76
    if-ne p2, v0, :cond_5

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_5
    move v5, v4

    .line 80
    :goto_4
    or-int v0, v2, v5

    .line 81
    .line 82
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-nez v0, :cond_6

    .line 87
    .line 88
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 89
    .line 90
    if-ne v2, v0, :cond_7

    .line 91
    .line 92
    :cond_6
    new-instance v2, LR5/a;

    .line 93
    .line 94
    const/4 v0, 0x2

    .line 95
    invoke-direct {v2, p1, v0, p0}, LR5/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v7, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_7
    move-object v3, v2

    .line 102
    check-cast v3, Loi/a;

    .line 103
    .line 104
    invoke-virtual {v7, v4}, Lz0/q;->Y(Z)V

    .line 105
    .line 106
    .line 107
    const v0, 0x36000

    .line 108
    .line 109
    .line 110
    or-int v8, p2, v0

    .line 111
    .line 112
    const/4 v5, 0x1

    .line 113
    const/4 v6, 0x1

    .line 114
    const/4 v4, 0x0

    .line 115
    const/16 v9, 0x8

    .line 116
    .line 117
    move-object v2, v1

    .line 118
    move-object v1, p0

    .line 119
    invoke-static/range {v1 .. v9}, Lk8/q1;->a(Lj8/C;Lb1/d;Loi/a;ZZZLz0/n;II)V

    .line 120
    .line 121
    .line 122
    :goto_5
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    if-eqz p0, :cond_8

    .line 127
    .line 128
    new-instance p2, Lk8/e1;

    .line 129
    .line 130
    invoke-direct {p2, v1, p1, p3}, Lk8/e1;-><init>(Lj8/C;Loi/l;I)V

    .line 131
    .line 132
    .line 133
    iput-object p2, p0, Lz0/S0;->d:Loi/p;

    .line 134
    .line 135
    :cond_8
    return-void
.end method

.method public static final c(Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V
    .locals 9

    .line 1
    const-string v0, "onUpdateSelection"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, -0x1f5a391b

    .line 7
    .line 8
    .line 9
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    invoke-virtual {v6, p0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p3

    .line 17
    if-eqz p3, :cond_0

    .line 18
    .line 19
    const/4 p3, 0x4

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p3, 0x2

    .line 22
    :goto_0
    or-int/2addr p3, p4

    .line 23
    invoke-virtual {v6, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    const/16 v0, 0x20

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const/16 v0, 0x10

    .line 33
    .line 34
    :goto_1
    or-int/2addr p3, v0

    .line 35
    invoke-virtual {v6, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    const/16 v0, 0x100

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v0, 0x80

    .line 45
    .line 46
    :goto_2
    or-int/2addr p3, v0

    .line 47
    and-int/lit16 p3, p3, 0x93

    .line 48
    .line 49
    const/16 v0, 0x92

    .line 50
    .line 51
    if-ne p3, v0, :cond_4

    .line 52
    .line 53
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-nez p3, :cond_3

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_3
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 61
    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_4
    :goto_3
    const p3, 0x7f14077a

    .line 65
    .line 66
    .line 67
    invoke-static {v6, p3}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    new-instance p3, Lk8/h1;

    .line 72
    .line 73
    invoke-direct {p3, p2, p1, p0}, Lk8/h1;-><init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lj8/C;Loi/l;)V

    .line 74
    .line 75
    .line 76
    const v0, -0xafdbdae

    .line 77
    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    invoke-static {v0, v2, p3, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    sget-object p3, LRb/n;->f:Lz0/E1;

    .line 85
    .line 86
    invoke-virtual {v6, p3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p3

    .line 90
    check-cast p3, Lbc/f;

    .line 91
    .line 92
    iget-object v5, p3, Lbc/f;->k:La0/g;

    .line 93
    .line 94
    const/4 v2, 0x0

    .line 95
    const/4 v3, 0x0

    .line 96
    const/16 v7, 0xc00

    .line 97
    .line 98
    const/4 v8, 0x6

    .line 99
    invoke-static/range {v1 .. v8}, Lk8/y1;->a(Ljava/lang/String;Loi/a;LO0/i;LH0/h;La0/g;Lz0/n;II)V

    .line 100
    .line 101
    .line 102
    :goto_4
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_5

    .line 107
    .line 108
    new-instance v0, LSb/w2;

    .line 109
    .line 110
    invoke-direct {v0, p0, p1, p2, p4}, LSb/w2;-><init>(Loi/l;Lj8/C;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;I)V

    .line 111
    .line 112
    .line 113
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 114
    .line 115
    :cond_5
    return-void
.end method

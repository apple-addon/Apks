.class public final LTa/j0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(FLoi/a;Loi/a;ZLz0/n;I)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Loi/a<",
            "Ljava/lang/String;",
            ">;",
            "Loi/a<",
            "+",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;",
            ">;Z",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const v0, 0x2ff2bf5b

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v7

    .line 8
    invoke-virtual {v7, p0}, Lz0/q;->d(F)Z

    .line 9
    .line 10
    .line 11
    move-result p4

    .line 12
    if-eqz p4, :cond_0

    .line 13
    .line 14
    const/4 p4, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p4, 0x2

    .line 17
    :goto_0
    or-int/2addr p4, p5

    .line 18
    invoke-virtual {v7, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v0, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr p4, v0

    .line 30
    invoke-virtual {v7, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    const/16 v0, 0x100

    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const/16 v0, 0x80

    .line 40
    .line 41
    :goto_2
    or-int/2addr p4, v0

    .line 42
    invoke-virtual {v7, p3}, Lz0/q;->c(Z)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    const/16 v0, 0x800

    .line 49
    .line 50
    goto :goto_3

    .line 51
    :cond_3
    const/16 v0, 0x400

    .line 52
    .line 53
    :goto_3
    or-int/2addr p4, v0

    .line 54
    and-int/lit16 p4, p4, 0x493

    .line 55
    .line 56
    const/16 v0, 0x492

    .line 57
    .line 58
    if-ne p4, v0, :cond_5

    .line 59
    .line 60
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 61
    .line 62
    .line 63
    move-result p4

    .line 64
    if-nez p4, :cond_4

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :cond_4
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 68
    .line 69
    .line 70
    goto :goto_6

    .line 71
    :cond_5
    :goto_4
    sget-object p4, LO0/i$a;->a:LO0/i$a;

    .line 72
    .line 73
    const/high16 v0, 0x3f800000    # 1.0f

    .line 74
    .line 75
    invoke-static {p4, v0}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object p4

    .line 79
    sget v0, Lcom/apple/android/music/ui/modal/L;->j:F

    .line 80
    .line 81
    add-float v1, p0, v0

    .line 82
    .line 83
    invoke-static {p4, v0, v1}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p4

    .line 91
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 92
    .line 93
    const/4 v1, 0x1

    .line 94
    if-ne p4, v0, :cond_6

    .line 95
    .line 96
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p4

    .line 100
    check-cast p4, Ljava/lang/CharSequence;

    .line 101
    .line 102
    invoke-interface {p4}, Ljava/lang/CharSequence;->length()I

    .line 103
    .line 104
    .line 105
    move-result p4

    .line 106
    if-lez p4, :cond_6

    .line 107
    .line 108
    move p4, v1

    .line 109
    goto :goto_5

    .line 110
    :cond_6
    const/4 p4, 0x0

    .line 111
    :goto_5
    sget-object v3, LTa/i;->a:LH/N0;

    .line 112
    .line 113
    sget-object v4, LTa/i;->b:LH/P0;

    .line 114
    .line 115
    new-instance v0, LTa/j0$a;

    .line 116
    .line 117
    invoke-direct {v0, p1, p3}, LTa/j0$a;-><init>(Loi/a;Z)V

    .line 118
    .line 119
    .line 120
    const v5, -0x3901bcd

    .line 121
    .line 122
    .line 123
    invoke-static {v5, v1, v0, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 124
    .line 125
    .line 126
    move-result-object v6

    .line 127
    const/16 v9, 0x10

    .line 128
    .line 129
    const/4 v5, 0x0

    .line 130
    const v8, 0x30d80

    .line 131
    .line 132
    .line 133
    move v1, p4

    .line 134
    invoke-static/range {v1 .. v9}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 135
    .line 136
    .line 137
    :goto_6
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 138
    .line 139
    .line 140
    move-result-object p4

    .line 141
    if-eqz p4, :cond_7

    .line 142
    .line 143
    new-instance v0, LTa/g0;

    .line 144
    .line 145
    move v1, p0

    .line 146
    move-object v2, p1

    .line 147
    move-object v3, p2

    .line 148
    move v4, p3

    .line 149
    move v5, p5

    .line 150
    invoke-direct/range {v0 .. v5}, LTa/g0;-><init>(FLoi/a;Loi/a;ZI)V

    .line 151
    .line 152
    .line 153
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 154
    .line 155
    :cond_7
    return-void
.end method

.method public static final b(LTa/q;LTa/m;Lz0/n;I)V
    .locals 11
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ConfigurationScreenWidthHeight"
        }
    .end annotation

    .line 1
    const-string v0, "idleParams"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "generationParams"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, 0x4bc2432d    # 2.5462362E7f

    .line 12
    .line 13
    .line 14
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    invoke-virtual {v4, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const/4 v0, 0x2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    const/4 p2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p2, v0

    .line 28
    :goto_0
    or-int/2addr p2, p3

    .line 29
    invoke-virtual {v4, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v1, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr p2, v1

    .line 41
    and-int/lit8 p2, p2, 0x13

    .line 42
    .line 43
    const/16 v1, 0x12

    .line 44
    .line 45
    if-ne p2, v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 55
    .line 56
    .line 57
    goto/16 :goto_3

    .line 58
    .line 59
    :cond_3
    :goto_2
    sget-object p2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 60
    .line 61
    invoke-virtual {v4, p2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    check-cast p2, Landroid/content/res/Configuration;

    .line 66
    .line 67
    iget v1, p2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 68
    .line 69
    int-to-float v1, v1

    .line 70
    iget p2, p2, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 71
    .line 72
    int-to-float p2, p2

    .line 73
    sget-object v7, LI/D;->d:LI/C;

    .line 74
    .line 75
    const/16 v8, 0xfa

    .line 76
    .line 77
    const/4 v9, 0x0

    .line 78
    invoke-static {v8, v9, v7, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    const/16 v6, 0x8

    .line 83
    .line 84
    const-string v3, "screenWidth"

    .line 85
    .line 86
    const/16 v5, 0x180

    .line 87
    .line 88
    invoke-static/range {v1 .. v6}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 89
    .line 90
    .line 91
    move-result-object v10

    .line 92
    invoke-static {v8, v9, v7, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    const/16 v6, 0x8

    .line 97
    .line 98
    const-string v3, "screenHeight"

    .line 99
    .line 100
    const/16 v5, 0x180

    .line 101
    .line 102
    move v1, p2

    .line 103
    invoke-static/range {v1 .. v6}, LI/g;->a(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    new-instance v1, Lkotlin/Pair;

    .line 108
    .line 109
    invoke-interface {v10}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    check-cast v2, LO1/f;

    .line 114
    .line 115
    iget v2, v2, LO1/f;->a:F

    .line 116
    .line 117
    new-instance v3, LO1/f;

    .line 118
    .line 119
    invoke-direct {v3, v2}, LO1/f;-><init>(F)V

    .line 120
    .line 121
    .line 122
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object p2

    .line 126
    check-cast p2, LO1/f;

    .line 127
    .line 128
    iget p2, p2, LO1/f;->a:F

    .line 129
    .line 130
    new-instance v2, LO1/f;

    .line 131
    .line 132
    invoke-direct {v2, p2}, LO1/f;-><init>(F)V

    .line 133
    .line 134
    .line 135
    invoke-direct {v1, v3, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    sget-object p2, LTa/s;->a:LTa/s;

    .line 139
    .line 140
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    sget-object p2, LTa/s;->h:LQj/l0;

    .line 144
    .line 145
    invoke-static {p2, v4}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 150
    .line 151
    const v3, 0x2106a6cb

    .line 152
    .line 153
    .line 154
    invoke-virtual {v4, v3}, Lz0/q;->P(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v3

    .line 161
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 162
    .line 163
    if-ne v3, v5, :cond_4

    .line 164
    .line 165
    new-instance v3, LI/g1;

    .line 166
    .line 167
    const/4 v5, 0x4

    .line 168
    invoke-direct {v3, v5}, LI/g1;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v4, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    check-cast v3, Loi/l;

    .line 175
    .line 176
    invoke-virtual {v4, v9}, Lz0/q;->Y(Z)V

    .line 177
    .line 178
    .line 179
    invoke-static {v2, v3}, LS0/l;->b(LO0/i;Loi/l;)LO0/i;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object p2

    .line 187
    check-cast p2, LTa/a;

    .line 188
    .line 189
    iget-object p2, p2, LTa/a;->a:Ljava/lang/Enum;

    .line 190
    .line 191
    check-cast p2, LTa/e;

    .line 192
    .line 193
    const/16 v3, 0x1f4

    .line 194
    .line 195
    invoke-static {v3, v9, v7, v0}, LI/m;->f(IILI/B;I)LI/R0;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    new-instance v0, LTa/j0$b;

    .line 200
    .line 201
    invoke-direct {v0, v1, p0, p1}, LTa/j0$b;-><init>(Lkotlin/Pair;LTa/q;LTa/m;)V

    .line 202
    .line 203
    .line 204
    const v1, -0x29150a8

    .line 205
    .line 206
    .line 207
    const/4 v5, 0x1

    .line 208
    invoke-static {v1, v5, v0, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    const/16 v8, 0x8

    .line 213
    .line 214
    move-object v6, v4

    .line 215
    const/4 v4, 0x0

    .line 216
    const/16 v7, 0x6000

    .line 217
    .line 218
    move-object v1, p2

    .line 219
    invoke-static/range {v1 .. v8}, LH/l0;->b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 220
    .line 221
    .line 222
    move-object v4, v6

    .line 223
    :goto_3
    invoke-virtual {v4}, Lz0/q;->a0()Lz0/S0;

    .line 224
    .line 225
    .line 226
    move-result-object p2

    .line 227
    if-eqz p2, :cond_5

    .line 228
    .line 229
    new-instance v0, LTa/c0;

    .line 230
    .line 231
    invoke-direct {v0, p0, p1, p3}, LTa/c0;-><init>(LTa/q;LTa/m;I)V

    .line 232
    .line 233
    .line 234
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 235
    .line 236
    :cond_5
    return-void
.end method

.method public static final c(Loi/a;LTa/n;LTa/r;Lz0/n;I)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ConfigurationScreenWidthHeight"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "Ljava/lang/Integer;",
            ">;",
            "LTa/n;",
            "LTa/r;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    const-string v0, "typingSpeed"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "generationParams"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "inputParams"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, 0x4be0a7f5    # 2.9446122E7f

    .line 17
    .line 18
    .line 19
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object p3

    .line 23
    and-int/lit8 v0, p4, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p3, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/16 v0, 0x20

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/16 v0, 0x10

    .line 37
    .line 38
    :goto_0
    or-int/2addr v0, p4

    .line 39
    goto :goto_1

    .line 40
    :cond_1
    move v0, p4

    .line 41
    :goto_1
    and-int/lit16 v1, p4, 0x180

    .line 42
    .line 43
    if-nez v1, :cond_3

    .line 44
    .line 45
    invoke-virtual {p3, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    const/16 v1, 0x100

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v1, 0x80

    .line 55
    .line 56
    :goto_2
    or-int/2addr v0, v1

    .line 57
    :cond_3
    and-int/lit16 v1, v0, 0x91

    .line 58
    .line 59
    const/16 v2, 0x90

    .line 60
    .line 61
    if-ne v1, v2, :cond_5

    .line 62
    .line 63
    invoke-virtual {p3}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    invoke-virtual {p3}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    goto :goto_4

    .line 74
    :cond_5
    :goto_3
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 75
    .line 76
    invoke-virtual {p3, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    check-cast v2, Landroid/content/res/Configuration;

    .line 81
    .line 82
    iget v2, v2, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 83
    .line 84
    invoke-virtual {p3, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/content/res/Configuration;

    .line 89
    .line 90
    iget v1, v1, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 91
    .line 92
    new-instance v3, Lkotlin/Pair;

    .line 93
    .line 94
    int-to-float v1, v1

    .line 95
    new-instance v4, LO1/f;

    .line 96
    .line 97
    invoke-direct {v4, v1}, LO1/f;-><init>(F)V

    .line 98
    .line 99
    .line 100
    int-to-float v1, v2

    .line 101
    new-instance v2, LO1/f;

    .line 102
    .line 103
    invoke-direct {v2, v1}, LO1/f;-><init>(F)V

    .line 104
    .line 105
    .line 106
    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    shr-int/lit8 v1, v0, 0x3

    .line 110
    .line 111
    and-int/lit8 v1, v1, 0x70

    .line 112
    .line 113
    invoke-static {v3, p2, p3, v1}, LVa/u;->d(Lkotlin/Pair;LTa/r;Lz0/n;I)V

    .line 114
    .line 115
    .line 116
    and-int/lit8 v0, v0, 0x70

    .line 117
    .line 118
    invoke-static {v3, p1, p3, v0}, LVa/k;->e(Lkotlin/Pair;LTa/n;Lz0/n;I)V

    .line 119
    .line 120
    .line 121
    :goto_4
    invoke-virtual {p3}, Lz0/q;->a0()Lz0/S0;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    if-eqz p3, :cond_6

    .line 126
    .line 127
    new-instance v0, LTa/f0;

    .line 128
    .line 129
    invoke-direct {v0, p0, p1, p2, p4}, LTa/f0;-><init>(Loi/a;LTa/n;LTa/r;I)V

    .line 130
    .line 131
    .line 132
    iput-object v0, p3, Lz0/S0;->d:Loi/p;

    .line 133
    .line 134
    :cond_6
    return-void
.end method

.method public static final d(Loi/a;Loi/a;Lz0/n;I)V
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/a<",
            "+",
            "LTa/e;",
            ">;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x6f2909e9

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v7

    .line 16
    invoke-virtual {v7, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v10, 0x4

    .line 21
    const/4 v11, 0x2

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    move v3, v10

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v3, v11

    .line 27
    :goto_0
    or-int/2addr v3, v2

    .line 28
    invoke-virtual {v7, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 33
    .line 34
    const/16 v4, 0x20

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/16 v4, 0x10

    .line 38
    .line 39
    :goto_1
    or-int/2addr v3, v4

    .line 40
    and-int/lit8 v3, v3, 0x13

    .line 41
    .line 42
    const/16 v4, 0x12

    .line 43
    .line 44
    if-ne v3, v4, :cond_3

    .line 45
    .line 46
    invoke-virtual {v7}, Lz0/q;->j()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    invoke-virtual {v7}, Lz0/q;->I()V

    .line 54
    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_3
    :goto_2
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, LTa/e;

    .line 63
    .line 64
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    const-string v12, "state"

    .line 75
    .line 76
    invoke-static {v3, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    sget-object v13, LTa/S;->a:[I

    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    aget v3, v13, v3

    .line 86
    .line 87
    const/4 v15, 0x3

    .line 88
    const/high16 v16, 0x3f800000    # 1.0f

    .line 89
    .line 90
    const/4 v5, 0x1

    .line 91
    if-eq v3, v5, :cond_4

    .line 92
    .line 93
    if-eq v3, v11, :cond_7

    .line 94
    .line 95
    if-eq v3, v15, :cond_5

    .line 96
    .line 97
    if-ne v3, v10, :cond_6

    .line 98
    .line 99
    if-eqz v4, :cond_5

    .line 100
    .line 101
    :cond_4
    move/from16 v4, v16

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    const/4 v4, 0x0

    .line 105
    goto :goto_3

    .line 106
    :cond_6
    new-instance v0, Lai/n;

    .line 107
    .line 108
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 109
    .line 110
    .line 111
    throw v0

    .line 112
    :cond_7
    const v3, 0x3f4ccccd    # 0.8f

    .line 113
    .line 114
    .line 115
    move v4, v3

    .line 116
    :goto_3
    sget-object v3, LI/D;->d:LI/C;

    .line 117
    .line 118
    const/16 v6, 0x1f4

    .line 119
    .line 120
    const/4 v8, 0x0

    .line 121
    invoke-static {v6, v8, v3, v11}, LI/m;->f(IILI/B;I)LI/R0;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    const/16 v9, 0x14

    .line 126
    .line 127
    const-string v6, "gradientAlpha"

    .line 128
    .line 129
    move/from16 v17, v8

    .line 130
    .line 131
    const/16 v8, 0xc00

    .line 132
    .line 133
    move/from16 p2, v5

    .line 134
    .line 135
    move-object v5, v3

    .line 136
    move/from16 v3, p2

    .line 137
    .line 138
    move/from16 v14, v17

    .line 139
    .line 140
    const/16 p2, 0x0

    .line 141
    .line 142
    invoke-static/range {v4 .. v9}, LI/g;->b(FLI/E;Ljava/lang/String;Lz0/n;II)Lz0/D1;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    check-cast v5, LTa/e;

    .line 151
    .line 152
    invoke-static {v5, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    aget v5, v13, v5

    .line 160
    .line 161
    const v6, 0x3e99999a    # 0.3f

    .line 162
    .line 163
    .line 164
    const v8, 0x3f333333    # 0.7f

    .line 165
    .line 166
    .line 167
    if-eq v5, v3, :cond_b

    .line 168
    .line 169
    if-eq v5, v11, :cond_a

    .line 170
    .line 171
    if-eq v5, v15, :cond_9

    .line 172
    .line 173
    if-ne v5, v10, :cond_8

    .line 174
    .line 175
    new-instance v5, Lkotlin/Pair;

    .line 176
    .line 177
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 178
    .line 179
    .line 180
    move-result-object v6

    .line 181
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-direct {v5, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    goto :goto_4

    .line 189
    :cond_8
    new-instance v0, Lai/n;

    .line 190
    .line 191
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 192
    .line 193
    .line 194
    throw v0

    .line 195
    :cond_9
    new-instance v5, Lkotlin/Pair;

    .line 196
    .line 197
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    invoke-direct {v5, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    goto :goto_4

    .line 209
    :cond_a
    new-instance v5, Lkotlin/Pair;

    .line 210
    .line 211
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    invoke-direct {v5, v8, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_b
    new-instance v5, Lkotlin/Pair;

    .line 224
    .line 225
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 226
    .line 227
    .line 228
    move-result-object v6

    .line 229
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 230
    .line 231
    .line 232
    move-result-object v8

    .line 233
    invoke-direct {v5, v6, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 234
    .line 235
    .line 236
    :goto_4
    invoke-virtual {v5}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    check-cast v6, Ljava/lang/Number;

    .line 241
    .line 242
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 243
    .line 244
    .line 245
    move-result v6

    .line 246
    invoke-virtual {v5}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    check-cast v5, Ljava/lang/Number;

    .line 251
    .line 252
    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    .line 253
    .line 254
    .line 255
    move-result v5

    .line 256
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    check-cast v8, Ljava/lang/Number;

    .line 261
    .line 262
    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    .line 263
    .line 264
    .line 265
    move-result v8

    .line 266
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    check-cast v9, LTa/e;

    .line 271
    .line 272
    const v10, 0x5f68622

    .line 273
    .line 274
    .line 275
    invoke-virtual {v7, v10}, Lz0/q;->P(I)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v7, v8}, Lz0/q;->d(F)Z

    .line 279
    .line 280
    .line 281
    move-result v8

    .line 282
    invoke-virtual {v7, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    move-result v9

    .line 286
    or-int/2addr v8, v9

    .line 287
    invoke-virtual {v7}, Lz0/q;->A()Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v9

    .line 291
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 292
    .line 293
    if-nez v8, :cond_c

    .line 294
    .line 295
    if-ne v9, v10, :cond_f

    .line 296
    .line 297
    :cond_c
    invoke-interface {v4}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v4

    .line 301
    check-cast v4, Ljava/lang/Number;

    .line 302
    .line 303
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 304
    .line 305
    .line 306
    move-result v4

    .line 307
    new-instance v8, Lui/f;

    .line 308
    .line 309
    const/16 v9, 0xc

    .line 310
    .line 311
    invoke-direct {v8, v14, v9, v3}, Lui/d;-><init>(III)V

    .line 312
    .line 313
    .line 314
    new-instance v3, Ljava/util/ArrayList;

    .line 315
    .line 316
    const/16 v11, 0xa

    .line 317
    .line 318
    invoke-static {v8, v11}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 319
    .line 320
    .line 321
    move-result v11

    .line 322
    invoke-direct {v3, v11}, Ljava/util/ArrayList;-><init>(I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v8}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    :goto_5
    move-object v11, v8

    .line 330
    check-cast v11, Lui/e;

    .line 331
    .line 332
    iget-boolean v11, v11, Lui/e;->c:Z

    .line 333
    .line 334
    if-eqz v11, :cond_e

    .line 335
    .line 336
    move-object v11, v8

    .line 337
    check-cast v11, Lbi/D;

    .line 338
    .line 339
    invoke-virtual {v11}, Lbi/D;->a()I

    .line 340
    .line 341
    .line 342
    move-result v11

    .line 343
    sub-float v12, v5, v6

    .line 344
    .line 345
    int-to-float v11, v11

    .line 346
    mul-float/2addr v12, v11

    .line 347
    int-to-float v13, v9

    .line 348
    div-float/2addr v12, v13

    .line 349
    add-float/2addr v12, v6

    .line 350
    div-float/2addr v11, v13

    .line 351
    sub-float v11, v16, v11

    .line 352
    .line 353
    mul-float v13, v11, v11

    .line 354
    .line 355
    const/high16 v15, 0x40000000    # 2.0f

    .line 356
    .line 357
    mul-float/2addr v11, v15

    .line 358
    const/high16 v15, 0x40400000    # 3.0f

    .line 359
    .line 360
    sub-float/2addr v15, v11

    .line 361
    mul-float/2addr v15, v13

    .line 362
    mul-float/2addr v15, v4

    .line 363
    invoke-static {v12}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 364
    .line 365
    .line 366
    move-result-object v11

    .line 367
    sget-wide v12, LV0/y;->b:J

    .line 368
    .line 369
    cmpg-float v17, v15, p2

    .line 370
    .line 371
    if-gez v17, :cond_d

    .line 372
    .line 373
    move/from16 v15, p2

    .line 374
    .line 375
    :cond_d
    invoke-static {v12, v13, v15}, LV0/y;->b(JF)J

    .line 376
    .line 377
    .line 378
    move-result-wide v12

    .line 379
    new-instance v15, LV0/y;

    .line 380
    .line 381
    invoke-direct {v15, v12, v13}, LV0/y;-><init>(J)V

    .line 382
    .line 383
    .line 384
    new-instance v12, Lkotlin/Pair;

    .line 385
    .line 386
    invoke-direct {v12, v11, v15}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v3, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    goto :goto_5

    .line 393
    :cond_e
    new-array v4, v14, [Lkotlin/Pair;

    .line 394
    .line 395
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v3

    .line 399
    check-cast v3, [Lkotlin/Pair;

    .line 400
    .line 401
    array-length v4, v3

    .line 402
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    check-cast v3, [Lkotlin/Pair;

    .line 407
    .line 408
    const/16 v4, 0xe

    .line 409
    .line 410
    move/from16 v5, p2

    .line 411
    .line 412
    invoke-static {v3, v5, v5, v4}, LV0/v$a;->h([Lkotlin/Pair;FFI)LV0/S;

    .line 413
    .line 414
    .line 415
    move-result-object v9

    .line 416
    invoke-virtual {v7, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    :cond_f
    check-cast v9, LV0/v;

    .line 420
    .line 421
    const v3, 0x5f6a419

    .line 422
    .line 423
    .line 424
    invoke-static {v3, v7, v14}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v3

    .line 428
    if-ne v3, v10, :cond_10

    .line 429
    .line 430
    new-instance v3, LK/V0;

    .line 431
    .line 432
    const/16 v4, 0x8

    .line 433
    .line 434
    invoke-direct {v3, v4}, LK/V0;-><init>(I)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v7, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 438
    .line 439
    .line 440
    :cond_10
    check-cast v3, Loi/a;

    .line 441
    .line 442
    invoke-virtual {v7, v14}, Lz0/q;->Y(Z)V

    .line 443
    .line 444
    .line 445
    new-instance v4, LTa/h$a;

    .line 446
    .line 447
    invoke-direct {v4, v9}, LTa/h$a;-><init>(LV0/v;)V

    .line 448
    .line 449
    .line 450
    const/4 v5, 0x6

    .line 451
    const/16 v6, 0x18

    .line 452
    .line 453
    invoke-static {v3, v4, v6, v7, v5}, LTa/a0;->a(Loi/a;LTa/h;ILz0/n;I)V

    .line 454
    .line 455
    .line 456
    :goto_6
    invoke-virtual {v7}, Lz0/q;->a0()Lz0/S0;

    .line 457
    .line 458
    .line 459
    move-result-object v3

    .line 460
    if-eqz v3, :cond_11

    .line 461
    .line 462
    new-instance v4, LTa/b0;

    .line 463
    .line 464
    const/4 v5, 0x0

    .line 465
    invoke-direct {v4, v2, v5, v0, v1}, LTa/b0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 466
    .line 467
    .line 468
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 469
    .line 470
    :cond_11
    return-void
.end method

.method public static final e(FLoi/a;LTa/q;LTa/r;LTa/n;LTa/m;Lz0/n;I)V
    .locals 26
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LTa/q;",
            "LTa/r;",
            "LTa/n;",
            "LTa/m;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    move-object/from16 v5, p4

    .line 8
    .line 9
    move-object/from16 v6, p5

    .line 10
    .line 11
    const-string v0, "isRationaleVisible"

    .line 12
    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const v0, -0x33988eb1    # -6.0671292E7f

    .line 17
    .line 18
    .line 19
    move-object/from16 v1, p6

    .line 20
    .line 21
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 22
    .line 23
    .line 24
    move-result-object v11

    .line 25
    move/from16 v1, p0

    .line 26
    .line 27
    invoke-virtual {v11, v1}, Lz0/q;->d(F)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int v0, p7, v0

    .line 37
    .line 38
    invoke-virtual {v11, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    if-eqz v8, :cond_1

    .line 43
    .line 44
    const/16 v8, 0x20

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const/16 v8, 0x10

    .line 48
    .line 49
    :goto_1
    or-int/2addr v0, v8

    .line 50
    invoke-virtual {v11, v3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v8

    .line 54
    if-eqz v8, :cond_2

    .line 55
    .line 56
    const/16 v8, 0x100

    .line 57
    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const/16 v8, 0x80

    .line 60
    .line 61
    :goto_2
    or-int/2addr v0, v8

    .line 62
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_3

    .line 67
    .line 68
    const/16 v8, 0x800

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/16 v8, 0x400

    .line 72
    .line 73
    :goto_3
    or-int/2addr v0, v8

    .line 74
    invoke-virtual {v11, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_4

    .line 79
    .line 80
    const/16 v8, 0x4000

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const/16 v8, 0x2000

    .line 84
    .line 85
    :goto_4
    or-int/2addr v0, v8

    .line 86
    invoke-virtual {v11, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    if-eqz v8, :cond_5

    .line 91
    .line 92
    const/high16 v8, 0x20000

    .line 93
    .line 94
    goto :goto_5

    .line 95
    :cond_5
    const/high16 v8, 0x10000

    .line 96
    .line 97
    :goto_5
    or-int/2addr v0, v8

    .line 98
    const v8, 0x12493

    .line 99
    .line 100
    .line 101
    and-int/2addr v8, v0

    .line 102
    const v9, 0x12492

    .line 103
    .line 104
    .line 105
    if-ne v8, v9, :cond_7

    .line 106
    .line 107
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 108
    .line 109
    .line 110
    move-result v8

    .line 111
    if-nez v8, :cond_6

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_6
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 115
    .line 116
    .line 117
    move-object v13, v4

    .line 118
    goto/16 :goto_15

    .line 119
    .line 120
    :cond_7
    :goto_6
    invoke-static {v11}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 121
    .line 122
    .line 123
    move-result-object v8

    .line 124
    if-eqz v8, :cond_28

    .line 125
    .line 126
    instance-of v9, v8, Landroidx/lifecycle/q;

    .line 127
    .line 128
    if-eqz v9, :cond_8

    .line 129
    .line 130
    move-object v9, v8

    .line 131
    check-cast v9, Landroidx/lifecycle/q;

    .line 132
    .line 133
    invoke-interface {v9}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    goto :goto_7

    .line 138
    :cond_8
    sget-object v9, Ls3/a$a;->b:Ls3/a$a;

    .line 139
    .line 140
    :goto_7
    sget-object v10, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 141
    .line 142
    const-class v12, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 143
    .line 144
    invoke-virtual {v10, v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 145
    .line 146
    .line 147
    move-result-object v10

    .line 148
    invoke-static {v10, v8, v9, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    check-cast v8, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 153
    .line 154
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getShaderState()LQj/x0;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    invoke-static {v9, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 159
    .line 160
    .line 161
    move-result-object v16

    .line 162
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getMotionEnabled()LQj/x0;

    .line 163
    .line 164
    .line 165
    move-result-object v9

    .line 166
    invoke-static {v9, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 167
    .line 168
    .line 169
    move-result-object v17

    .line 170
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getEditState()LQj/x0;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    invoke-static {v9, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 175
    .line 176
    .line 177
    move-result-object v15

    .line 178
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getGenerationMessage()LQj/x0;

    .line 179
    .line 180
    .line 181
    move-result-object v9

    .line 182
    invoke-static {v9, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 183
    .line 184
    .line 185
    move-result-object v9

    .line 186
    invoke-virtual {v8}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTypingSpeed()LQj/x0;

    .line 187
    .line 188
    .line 189
    move-result-object v8

    .line 190
    invoke-static {v8, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 191
    .line 192
    .line 193
    move-result-object v8

    .line 194
    sget-object v10, LUa/X;->a:Lz0/T;

    .line 195
    .line 196
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    check-cast v10, LUa/c;

    .line 201
    .line 202
    sget-object v12, LTa/s;->a:LTa/s;

    .line 203
    .line 204
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    sget-object v12, LTa/s;->d:LQj/l0;

    .line 208
    .line 209
    invoke-static {v12, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 210
    .line 211
    .line 212
    move-result-object v12

    .line 213
    sget-object v13, LTa/s;->h:LQj/l0;

    .line 214
    .line 215
    invoke-static {v13, v11}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 216
    .line 217
    .line 218
    move-result-object v13

    .line 219
    const v14, -0x28f16cb3

    .line 220
    .line 221
    .line 222
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v11, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v14

    .line 229
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v7

    .line 233
    move-object/from16 v18, v8

    .line 234
    .line 235
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 236
    .line 237
    if-nez v14, :cond_9

    .line 238
    .line 239
    if-ne v7, v8, :cond_a

    .line 240
    .line 241
    :cond_9
    new-instance v7, LCk/w;

    .line 242
    .line 243
    const/4 v14, 0x2

    .line 244
    invoke-direct {v7, v13, v14}, LCk/w;-><init>(Lz0/t0;I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    :cond_a
    check-cast v7, Loi/a;

    .line 251
    .line 252
    const/4 v13, 0x0

    .line 253
    invoke-virtual {v11, v13}, Lz0/q;->Y(Z)V

    .line 254
    .line 255
    .line 256
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 257
    .line 258
    .line 259
    move-result-object v14

    .line 260
    check-cast v14, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 261
    .line 262
    const v13, -0x28f16577

    .line 263
    .line 264
    .line 265
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v11, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 269
    .line 270
    .line 271
    move-result v13

    .line 272
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v14

    .line 276
    move/from16 v20, v13

    .line 277
    .line 278
    if-nez v20, :cond_b

    .line 279
    .line 280
    if-ne v14, v8, :cond_e

    .line 281
    .line 282
    :cond_b
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 283
    .line 284
    .line 285
    move-result-object v14

    .line 286
    check-cast v14, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 287
    .line 288
    const-string v13, "<this>"

    .line 289
    .line 290
    invoke-static {v14, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    sget-object v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 294
    .line 295
    if-eq v14, v13, :cond_d

    .line 296
    .line 297
    sget-object v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->REFINING:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 298
    .line 299
    if-eq v14, v13, :cond_d

    .line 300
    .line 301
    sget-object v13, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->ERROR:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 302
    .line 303
    if-ne v14, v13, :cond_c

    .line 304
    .line 305
    goto :goto_8

    .line 306
    :cond_c
    const/4 v13, 0x0

    .line 307
    goto :goto_9

    .line 308
    :cond_d
    :goto_8
    const/4 v13, 0x1

    .line 309
    :goto_9
    invoke-static {v13}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 310
    .line 311
    .line 312
    move-result-object v14

    .line 313
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    :cond_e
    check-cast v14, Ljava/lang/Boolean;

    .line 317
    .line 318
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 319
    .line 320
    .line 321
    move-result v13

    .line 322
    const/4 v14, 0x0

    .line 323
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 324
    .line 325
    .line 326
    move/from16 v21, v0

    .line 327
    .line 328
    new-array v0, v14, [Ljava/lang/Object;

    .line 329
    .line 330
    const v14, -0x28f153f9

    .line 331
    .line 332
    .line 333
    invoke-virtual {v11, v14}, Lz0/q;->P(I)V

    .line 334
    .line 335
    .line 336
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v14

    .line 340
    if-ne v14, v8, :cond_f

    .line 341
    .line 342
    new-instance v14, LSa/k;

    .line 343
    .line 344
    const/4 v1, 0x2

    .line 345
    invoke-direct {v14, v1}, LSa/k;-><init>(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v11, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    :cond_f
    check-cast v14, Loi/a;

    .line 352
    .line 353
    const/4 v1, 0x0

    .line 354
    invoke-virtual {v11, v1}, Lz0/q;->Y(Z)V

    .line 355
    .line 356
    .line 357
    const/16 v1, 0x30

    .line 358
    .line 359
    invoke-static {v0, v14, v11, v1}, LL0/d;->d([Ljava/lang/Object;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    check-cast v0, Lz0/t0;

    .line 364
    .line 365
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    check-cast v1, Ljava/lang/String;

    .line 370
    .line 371
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object v14

    .line 375
    check-cast v14, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 376
    .line 377
    move-object/from16 v22, v7

    .line 378
    .line 379
    const v7, -0x28f14940

    .line 380
    .line 381
    .line 382
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v11, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v7

    .line 389
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v23

    .line 393
    or-int v7, v7, v23

    .line 394
    .line 395
    invoke-virtual {v11, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    move-result v23

    .line 399
    or-int v7, v7, v23

    .line 400
    .line 401
    move/from16 v23, v7

    .line 402
    .line 403
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 404
    .line 405
    .line 406
    move-result-object v7

    .line 407
    if-nez v23, :cond_10

    .line 408
    .line 409
    if-ne v7, v8, :cond_11

    .line 410
    .line 411
    :cond_10
    new-instance v7, LTa/j0$c;

    .line 412
    .line 413
    const/4 v4, 0x0

    .line 414
    invoke-direct {v7, v15, v9, v0, v4}, LTa/j0$c;-><init>(Lz0/t0;Lz0/t0;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    :cond_11
    check-cast v7, Loi/p;

    .line 421
    .line 422
    const/4 v4, 0x0

    .line 423
    invoke-virtual {v11, v4}, Lz0/q;->Y(Z)V

    .line 424
    .line 425
    .line 426
    invoke-static {v1, v14, v7, v11}, Lz0/V;->f(Ljava/lang/Object;Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 427
    .line 428
    .line 429
    const v1, -0x28f115ad

    .line 430
    .line 431
    .line 432
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v11, v10}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v1

    .line 439
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v4

    .line 443
    if-nez v1, :cond_13

    .line 444
    .line 445
    if-ne v4, v8, :cond_12

    .line 446
    .line 447
    goto :goto_a

    .line 448
    :cond_12
    move-object/from16 v25, v4

    .line 449
    .line 450
    move-object v4, v0

    .line 451
    move-object/from16 v0, v25

    .line 452
    .line 453
    goto :goto_d

    .line 454
    :cond_13
    :goto_a
    iget-object v1, v10, LUa/c;->c:Loi/a;

    .line 455
    .line 456
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 457
    .line 458
    .line 459
    move-result-object v1

    .line 460
    if-nez v1, :cond_15

    .line 461
    .line 462
    iget-object v1, v10, LUa/c;->b:Loi/a;

    .line 463
    .line 464
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    check-cast v1, LV0/y;

    .line 469
    .line 470
    iget-wide v9, v1, LV0/y;->a:J

    .line 471
    .line 472
    move-object v4, v0

    .line 473
    sget-wide v0, LV0/y;->h:J

    .line 474
    .line 475
    invoke-static {v9, v10, v0, v1}, LV0/y;->c(JJ)Z

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    if-nez v0, :cond_14

    .line 480
    .line 481
    goto :goto_b

    .line 482
    :cond_14
    const/4 v0, 0x0

    .line 483
    goto :goto_c

    .line 484
    :cond_15
    move-object v4, v0

    .line 485
    :goto_b
    const/4 v0, 0x1

    .line 486
    :goto_c
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 487
    .line 488
    .line 489
    move-result-object v0

    .line 490
    invoke-virtual {v11, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    :goto_d
    check-cast v0, Ljava/lang/Boolean;

    .line 494
    .line 495
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 496
    .line 497
    .line 498
    move-result v0

    .line 499
    const/4 v14, 0x0

    .line 500
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 501
    .line 502
    .line 503
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object v1

    .line 507
    check-cast v1, LTa/a;

    .line 508
    .line 509
    iget-object v1, v1, LTa/a;->a:Ljava/lang/Enum;

    .line 510
    .line 511
    check-cast v1, LTa/g;

    .line 512
    .line 513
    invoke-interface {v15}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    check-cast v7, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 518
    .line 519
    const v9, -0x28f0fe6a

    .line 520
    .line 521
    .line 522
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v11, v13}, Lz0/q;->c(Z)Z

    .line 526
    .line 527
    .line 528
    move-result v9

    .line 529
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 530
    .line 531
    .line 532
    move-result v1

    .line 533
    or-int/2addr v1, v9

    .line 534
    invoke-virtual {v11, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 535
    .line 536
    .line 537
    move-result v7

    .line 538
    or-int/2addr v1, v7

    .line 539
    invoke-virtual {v11, v0}, Lz0/q;->c(Z)Z

    .line 540
    .line 541
    .line 542
    move-result v7

    .line 543
    or-int/2addr v1, v7

    .line 544
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v7

    .line 548
    if-nez v1, :cond_16

    .line 549
    .line 550
    if-ne v7, v8, :cond_17

    .line 551
    .line 552
    :cond_16
    new-instance v1, LTa/d0;

    .line 553
    .line 554
    invoke-direct {v1, v13, v12, v0, v15}, LTa/d0;-><init>(ZLz0/t0;ZLz0/t0;)V

    .line 555
    .line 556
    .line 557
    invoke-static {v1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 558
    .line 559
    .line 560
    move-result-object v7

    .line 561
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 562
    .line 563
    .line 564
    :cond_17
    check-cast v7, Lz0/D1;

    .line 565
    .line 566
    const/4 v14, 0x0

    .line 567
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 568
    .line 569
    .line 570
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 571
    .line 572
    .line 573
    move-result-object v0

    .line 574
    check-cast v0, LTa/n0;

    .line 575
    .line 576
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    move-result-object v1

    .line 580
    check-cast v1, LTa/e;

    .line 581
    .line 582
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 583
    .line 584
    .line 585
    move-result-object v9

    .line 586
    check-cast v9, Ljava/lang/Boolean;

    .line 587
    .line 588
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 589
    .line 590
    .line 591
    move-result v9

    .line 592
    const v10, -0x28f0a778

    .line 593
    .line 594
    .line 595
    invoke-virtual {v11, v10}, Lz0/q;->P(I)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v0

    .line 602
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    move-result v1

    .line 606
    or-int/2addr v0, v1

    .line 607
    invoke-virtual {v11, v9}, Lz0/q;->c(Z)Z

    .line 608
    .line 609
    .line 610
    move-result v1

    .line 611
    or-int/2addr v0, v1

    .line 612
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    move-result-object v1

    .line 616
    if-nez v0, :cond_18

    .line 617
    .line 618
    if-ne v1, v8, :cond_1c

    .line 619
    .line 620
    :cond_18
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    move-result-object v0

    .line 624
    check-cast v0, LTa/n0;

    .line 625
    .line 626
    sget-object v1, LTa/n0$b;->a:LTa/n0$b;

    .line 627
    .line 628
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    move-result v0

    .line 632
    if-eqz v0, :cond_1b

    .line 633
    .line 634
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v0

    .line 638
    sget-object v1, LTa/e;->IDLE:LTa/e;

    .line 639
    .line 640
    if-eq v0, v1, :cond_1a

    .line 641
    .line 642
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v0

    .line 646
    sget-object v1, LTa/e;->PRE_INPUT_INPUT:LTa/e;

    .line 647
    .line 648
    if-eq v0, v1, :cond_1a

    .line 649
    .line 650
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 651
    .line 652
    .line 653
    move-result-object v0

    .line 654
    sget-object v1, LTa/e;->TRACK:LTa/e;

    .line 655
    .line 656
    if-ne v0, v1, :cond_19

    .line 657
    .line 658
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    check-cast v0, Ljava/lang/Boolean;

    .line 663
    .line 664
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 665
    .line 666
    .line 667
    move-result v0

    .line 668
    if-eqz v0, :cond_19

    .line 669
    .line 670
    goto :goto_e

    .line 671
    :cond_19
    const/4 v0, 0x0

    .line 672
    goto :goto_f

    .line 673
    :cond_1a
    :goto_e
    const/4 v0, 0x1

    .line 674
    goto :goto_f

    .line 675
    :cond_1b
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    sget-object v1, LTa/e;->IDLE:LTa/e;

    .line 680
    .line 681
    if-eq v0, v1, :cond_1a

    .line 682
    .line 683
    invoke-interface/range {v22 .. v22}, Loi/a;->invoke()Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v0

    .line 687
    sget-object v1, LTa/e;->TRACK:LTa/e;

    .line 688
    .line 689
    if-ne v0, v1, :cond_19

    .line 690
    .line 691
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 692
    .line 693
    .line 694
    move-result-object v0

    .line 695
    check-cast v0, Ljava/lang/Boolean;

    .line 696
    .line 697
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 698
    .line 699
    .line 700
    move-result v0

    .line 701
    if-eqz v0, :cond_19

    .line 702
    .line 703
    goto :goto_e

    .line 704
    :goto_f
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 705
    .line 706
    .line 707
    move-result-object v1

    .line 708
    invoke-virtual {v11, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 709
    .line 710
    .line 711
    :cond_1c
    check-cast v1, Ljava/lang/Boolean;

    .line 712
    .line 713
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 714
    .line 715
    .line 716
    move-result v0

    .line 717
    const/4 v14, 0x0

    .line 718
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 719
    .line 720
    .line 721
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 722
    .line 723
    const/high16 v9, 0x3f800000    # 1.0f

    .line 724
    .line 725
    invoke-static {v1, v9}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 726
    .line 727
    .line 728
    move-result-object v1

    .line 729
    sget-object v9, LO0/c$a;->a:LO0/e;

    .line 730
    .line 731
    invoke-static {v9, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 732
    .line 733
    .line 734
    move-result-object v9

    .line 735
    iget-wide v12, v11, Lz0/q;->T:J

    .line 736
    .line 737
    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    .line 738
    .line 739
    .line 740
    move-result v10

    .line 741
    invoke-virtual {v11}, Lz0/q;->T()Lz0/J0;

    .line 742
    .line 743
    .line 744
    move-result-object v12

    .line 745
    invoke-static {v1, v11}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 746
    .line 747
    .line 748
    move-result-object v1

    .line 749
    sget-object v13, Lo1/g;->I:Lo1/g$a;

    .line 750
    .line 751
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 752
    .line 753
    .line 754
    sget-object v13, Lo1/g$a;->b:Lo1/E$a;

    .line 755
    .line 756
    invoke-virtual {v11}, Lz0/q;->G()V

    .line 757
    .line 758
    .line 759
    iget-boolean v14, v11, Lz0/q;->S:Z

    .line 760
    .line 761
    if-eqz v14, :cond_1d

    .line 762
    .line 763
    invoke-virtual {v11, v13}, Lz0/q;->H(Loi/a;)V

    .line 764
    .line 765
    .line 766
    goto :goto_10

    .line 767
    :cond_1d
    invoke-virtual {v11}, Lz0/q;->r()V

    .line 768
    .line 769
    .line 770
    :goto_10
    sget-object v13, Lo1/g$a;->f:Lo1/g$a$c;

    .line 771
    .line 772
    invoke-static {v9, v13, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 773
    .line 774
    .line 775
    sget-object v9, Lo1/g$a;->e:Lo1/g$a$e;

    .line 776
    .line 777
    invoke-static {v12, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 778
    .line 779
    .line 780
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 781
    .line 782
    .line 783
    move-result-object v9

    .line 784
    sget-object v10, Lo1/g$a;->g:Lo1/g$a$b;

    .line 785
    .line 786
    invoke-static {v11, v9, v10}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 787
    .line 788
    .line 789
    sget-object v9, Lo1/g$a;->h:Lo1/g$a$a;

    .line 790
    .line 791
    invoke-static {v11, v9}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 792
    .line 793
    .line 794
    sget-object v9, Lo1/g$a;->d:Lo1/g$a$d;

    .line 795
    .line 796
    invoke-static {v1, v9, v11}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 797
    .line 798
    .line 799
    const v1, -0xfa5bf38

    .line 800
    .line 801
    .line 802
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 803
    .line 804
    .line 805
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 806
    .line 807
    .line 808
    move-result-object v1

    .line 809
    check-cast v1, LTa/n0;

    .line 810
    .line 811
    sget-object v9, LTa/n0$c;->a:LTa/n0$c;

    .line 812
    .line 813
    invoke-static {v1, v9}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 814
    .line 815
    .line 816
    move-result v1

    .line 817
    if-nez v1, :cond_22

    .line 818
    .line 819
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v1

    .line 823
    check-cast v1, Ljava/lang/Boolean;

    .line 824
    .line 825
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 826
    .line 827
    .line 828
    move-result v1

    .line 829
    if-eqz v1, :cond_1e

    .line 830
    .line 831
    sget-object v1, LTa/e;->TRACK:LTa/e;

    .line 832
    .line 833
    :goto_11
    move-object v7, v1

    .line 834
    goto :goto_12

    .line 835
    :cond_1e
    sget-object v1, LTa/e;->GENERATION:LTa/e;

    .line 836
    .line 837
    goto :goto_11

    .line 838
    :goto_12
    sget-object v1, LI/D;->d:LI/C;

    .line 839
    .line 840
    const/16 v9, 0x1f4

    .line 841
    .line 842
    const/4 v10, 0x2

    .line 843
    const/4 v14, 0x0

    .line 844
    invoke-static {v9, v14, v1, v10}, LI/m;->f(IILI/B;I)LI/R0;

    .line 845
    .line 846
    .line 847
    move-result-object v9

    .line 848
    new-instance v1, LTa/j0$d;

    .line 849
    .line 850
    invoke-direct {v1, v3, v6}, LTa/j0$d;-><init>(LTa/q;LTa/m;)V

    .line 851
    .line 852
    .line 853
    const v10, -0x21e9ba87

    .line 854
    .line 855
    .line 856
    const/4 v12, 0x1

    .line 857
    invoke-static {v10, v12, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 858
    .line 859
    .line 860
    move-result-object v1

    .line 861
    move-object v10, v8

    .line 862
    const/4 v8, 0x0

    .line 863
    move-object v13, v10

    .line 864
    const-string v10, "bgCrossFade"

    .line 865
    .line 866
    move-object/from16 v19, v13

    .line 867
    .line 868
    const/16 v13, 0x6c00

    .line 869
    .line 870
    move/from16 v20, v14

    .line 871
    .line 872
    const/4 v14, 0x2

    .line 873
    move-object/from16 p6, v11

    .line 874
    .line 875
    move-object v11, v1

    .line 876
    move-object/from16 v1, v18

    .line 877
    .line 878
    move-object/from16 v18, v15

    .line 879
    .line 880
    move v15, v12

    .line 881
    move-object/from16 v12, p6

    .line 882
    .line 883
    move/from16 p6, v0

    .line 884
    .line 885
    move-object/from16 v24, v19

    .line 886
    .line 887
    move-object/from16 v0, v22

    .line 888
    .line 889
    invoke-static/range {v7 .. v14}, LH/l0;->b(Ljava/lang/Object;LO0/i;LI/E;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 890
    .line 891
    .line 892
    move-object v11, v12

    .line 893
    sget-object v10, LTa/j;->b:LH/P0;

    .line 894
    .line 895
    sget-object v9, LTa/j;->a:LH/N0;

    .line 896
    .line 897
    new-instance v7, LTa/j0$e;

    .line 898
    .line 899
    invoke-direct {v7, v0, v2}, LTa/j0$e;-><init>(Loi/a;Loi/a;)V

    .line 900
    .line 901
    .line 902
    const v0, 0x6617a3f6

    .line 903
    .line 904
    .line 905
    invoke-static {v0, v15, v7, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 906
    .line 907
    .line 908
    move-result-object v12

    .line 909
    const/4 v8, 0x0

    .line 910
    move-object v13, v11

    .line 911
    const/4 v11, 0x0

    .line 912
    const v14, 0x30d80

    .line 913
    .line 914
    .line 915
    move/from16 v20, v15

    .line 916
    .line 917
    const/16 v15, 0x12

    .line 918
    .line 919
    move/from16 v7, p6

    .line 920
    .line 921
    move-object/from16 v0, v18

    .line 922
    .line 923
    move/from16 v2, v20

    .line 924
    .line 925
    invoke-static/range {v7 .. v15}, LH/S;->d(ZLO0/i;LH/N0;LH/P0;Ljava/lang/String;LH0/h;Lz0/n;II)V

    .line 926
    .line 927
    .line 928
    move-object v11, v13

    .line 929
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 930
    .line 931
    .line 932
    move-result-object v7

    .line 933
    check-cast v7, LTa/n0;

    .line 934
    .line 935
    sget-object v8, LTa/n0$b;->a:LTa/n0$b;

    .line 936
    .line 937
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 938
    .line 939
    .line 940
    move-result v7

    .line 941
    if-eqz v7, :cond_21

    .line 942
    .line 943
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 944
    .line 945
    const/16 v8, 0x1f

    .line 946
    .line 947
    if-lt v7, v8, :cond_21

    .line 948
    .line 949
    if-eqz v5, :cond_21

    .line 950
    .line 951
    if-eqz p3, :cond_21

    .line 952
    .line 953
    const v7, -0xfa4e561

    .line 954
    .line 955
    .line 956
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 957
    .line 958
    .line 959
    invoke-virtual {v11, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 960
    .line 961
    .line 962
    move-result v7

    .line 963
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 964
    .line 965
    .line 966
    move-result-object v8

    .line 967
    move-object/from16 v10, v24

    .line 968
    .line 969
    if-nez v7, :cond_1f

    .line 970
    .line 971
    if-ne v8, v10, :cond_20

    .line 972
    .line 973
    :cond_1f
    new-instance v8, LCk/F;

    .line 974
    .line 975
    const/4 v7, 0x1

    .line 976
    invoke-direct {v8, v1, v7}, LCk/F;-><init>(Ljava/lang/Object;I)V

    .line 977
    .line 978
    .line 979
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 980
    .line 981
    .line 982
    :cond_20
    check-cast v8, Loi/a;

    .line 983
    .line 984
    const/4 v14, 0x0

    .line 985
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 986
    .line 987
    .line 988
    shr-int/lit8 v1, v21, 0x9

    .line 989
    .line 990
    and-int/lit8 v1, v1, 0x70

    .line 991
    .line 992
    shr-int/lit8 v7, v21, 0x3

    .line 993
    .line 994
    and-int/lit16 v7, v7, 0x380

    .line 995
    .line 996
    or-int/2addr v1, v7

    .line 997
    move-object/from16 v13, p3

    .line 998
    .line 999
    invoke-static {v8, v5, v13, v11, v1}, LTa/j0;->c(Loi/a;LTa/n;LTa/r;Lz0/n;I)V

    .line 1000
    .line 1001
    .line 1002
    goto :goto_14

    .line 1003
    :cond_21
    move-object/from16 v13, p3

    .line 1004
    .line 1005
    move-object/from16 v10, v24

    .line 1006
    .line 1007
    :goto_13
    const/4 v14, 0x0

    .line 1008
    goto :goto_14

    .line 1009
    :cond_22
    move-object/from16 v13, p3

    .line 1010
    .line 1011
    move-object v10, v8

    .line 1012
    move-object v0, v15

    .line 1013
    const/4 v2, 0x1

    .line 1014
    goto :goto_13

    .line 1015
    :goto_14
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 1016
    .line 1017
    .line 1018
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v1

    .line 1022
    check-cast v1, Ljava/lang/Boolean;

    .line 1023
    .line 1024
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1025
    .line 1026
    .line 1027
    move-result v1

    .line 1028
    const v7, -0xfa4acf5

    .line 1029
    .line 1030
    .line 1031
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 1032
    .line 1033
    .line 1034
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    move-result v7

    .line 1038
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 1039
    .line 1040
    .line 1041
    move-result-object v8

    .line 1042
    if-nez v7, :cond_23

    .line 1043
    .line 1044
    if-ne v8, v10, :cond_24

    .line 1045
    .line 1046
    :cond_23
    new-instance v8, LCk/G;

    .line 1047
    .line 1048
    const/4 v7, 0x1

    .line 1049
    invoke-direct {v8, v4, v7}, LCk/G;-><init>(Ljava/lang/Object;I)V

    .line 1050
    .line 1051
    .line 1052
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1053
    .line 1054
    .line 1055
    :cond_24
    check-cast v8, Loi/a;

    .line 1056
    .line 1057
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 1058
    .line 1059
    .line 1060
    const v4, -0xfa4b37b

    .line 1061
    .line 1062
    .line 1063
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1067
    .line 1068
    .line 1069
    move-result v4

    .line 1070
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 1071
    .line 1072
    .line 1073
    move-result-object v7

    .line 1074
    if-nez v4, :cond_25

    .line 1075
    .line 1076
    if-ne v7, v10, :cond_26

    .line 1077
    .line 1078
    :cond_25
    new-instance v7, LE5/a;

    .line 1079
    .line 1080
    const/4 v4, 0x2

    .line 1081
    invoke-direct {v7, v0, v4}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v11, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1085
    .line 1086
    .line 1087
    :cond_26
    move-object v9, v7

    .line 1088
    check-cast v9, Loi/a;

    .line 1089
    .line 1090
    invoke-virtual {v11, v14}, Lz0/q;->Y(Z)V

    .line 1091
    .line 1092
    .line 1093
    and-int/lit8 v12, v21, 0xe

    .line 1094
    .line 1095
    move/from16 v7, p0

    .line 1096
    .line 1097
    move v10, v1

    .line 1098
    invoke-static/range {v7 .. v12}, LTa/j0;->a(FLoi/a;Loi/a;ZLz0/n;I)V

    .line 1099
    .line 1100
    .line 1101
    invoke-virtual {v11, v2}, Lz0/q;->Y(Z)V

    .line 1102
    .line 1103
    .line 1104
    :goto_15
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1105
    .line 1106
    .line 1107
    move-result-object v8

    .line 1108
    if-eqz v8, :cond_27

    .line 1109
    .line 1110
    new-instance v0, LTa/e0;

    .line 1111
    .line 1112
    move/from16 v1, p0

    .line 1113
    .line 1114
    move-object/from16 v2, p1

    .line 1115
    .line 1116
    move/from16 v7, p7

    .line 1117
    .line 1118
    move-object v4, v13

    .line 1119
    invoke-direct/range {v0 .. v7}, LTa/e0;-><init>(FLoi/a;LTa/q;LTa/r;LTa/n;LTa/m;I)V

    .line 1120
    .line 1121
    .line 1122
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 1123
    .line 1124
    :cond_27
    return-void

    .line 1125
    :cond_28
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1126
    .line 1127
    const-string v1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 1128
    .line 1129
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1130
    .line 1131
    .line 1132
    throw v0
.end method

.method public static final f(LTa/q;LTa/m;Lz0/n;I)V
    .locals 5

    .line 1
    const v0, -0x66a2b61

    .line 2
    .line 3
    .line 4
    invoke-interface {p2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-virtual {p2, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    :goto_0
    or-int/2addr v0, p3

    .line 18
    invoke-virtual {p2, p1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/16 v1, 0x20

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/16 v1, 0x10

    .line 28
    .line 29
    :goto_1
    or-int/2addr v0, v1

    .line 30
    and-int/lit8 v1, v0, 0x13

    .line 31
    .line 32
    const/16 v2, 0x12

    .line 33
    .line 34
    if-ne v1, v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {p2}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {p2}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_4

    .line 47
    .line 48
    :cond_3
    :goto_2
    invoke-static {p2}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    if-eqz v1, :cond_a

    .line 53
    .line 54
    instance-of v2, v1, Landroidx/lifecycle/q;

    .line 55
    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    move-object v2, v1

    .line 59
    check-cast v2, Landroidx/lifecycle/q;

    .line 60
    .line 61
    invoke-interface {v2}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    sget-object v2, Ls3/a$a;->b:Ls3/a$a;

    .line 67
    .line 68
    :goto_3
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 69
    .line 70
    const-class v4, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 71
    .line 72
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    invoke-static {v3, v1, v2, p2}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 81
    .line 82
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getShaderState()LQj/x0;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    invoke-static {v1, p2}, LC4/f;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, LTa/n0;

    .line 95
    .line 96
    sget-object v2, LTa/n0$b;->a:LTa/n0$b;

    .line 97
    .line 98
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    const/4 v3, 0x0

    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    const v1, -0x1b1cf4e8

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v1}, Lz0/q;->P(I)V

    .line 109
    .line 110
    .line 111
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 112
    .line 113
    const/16 v2, 0x1f

    .line 114
    .line 115
    if-lt v1, v2, :cond_5

    .line 116
    .line 117
    if-eqz p0, :cond_5

    .line 118
    .line 119
    if-eqz p1, :cond_5

    .line 120
    .line 121
    and-int/lit8 v0, v0, 0x7e

    .line 122
    .line 123
    invoke-static {p0, p1, p2, v0}, LTa/j0;->b(LTa/q;LTa/m;Lz0/n;I)V

    .line 124
    .line 125
    .line 126
    :cond_5
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 127
    .line 128
    .line 129
    goto :goto_4

    .line 130
    :cond_6
    sget-object v0, LTa/n0$a;->a:LTa/n0$a;

    .line 131
    .line 132
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_7

    .line 137
    .line 138
    const v0, -0x1b17f530

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 142
    .line 143
    .line 144
    invoke-static {p2, v3}, LUa/F;->a(Lz0/n;I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    sget-object v0, LTa/n0$c;->a:LTa/n0$c;

    .line 152
    .line 153
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_9

    .line 158
    .line 159
    const v0, -0x1b16b59f

    .line 160
    .line 161
    .line 162
    invoke-virtual {p2, v0}, Lz0/q;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p2, v3}, Lz0/q;->Y(Z)V

    .line 166
    .line 167
    .line 168
    :goto_4
    invoke-virtual {p2}, Lz0/q;->a0()Lz0/S0;

    .line 169
    .line 170
    .line 171
    move-result-object p2

    .line 172
    if-eqz p2, :cond_8

    .line 173
    .line 174
    new-instance v0, LTa/h0;

    .line 175
    .line 176
    invoke-direct {v0, p0, p1, p3}, LTa/h0;-><init>(LTa/q;LTa/m;I)V

    .line 177
    .line 178
    .line 179
    iput-object v0, p2, Lz0/S0;->d:Loi/p;

    .line 180
    .line 181
    :cond_8
    return-void

    .line 182
    :cond_9
    const p0, 0xfa433e5

    .line 183
    .line 184
    .line 185
    invoke-static {p0, p2, v3}, LJ3/A;->a(ILz0/q;Z)Lai/n;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    throw p0

    .line 190
    :cond_a
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 191
    .line 192
    const-string p1, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 193
    .line 194
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    throw p0
.end method

.class public final Lcom/apple/android/music/player2/w0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(IJLO0/i;Loi/a;Lz0/n;)V
    .locals 14

    .line 1
    move-wide v2, p1

    .line 2
    move-object/from16 v5, p4

    .line 3
    .line 4
    const-string v0, "onClick"

    .line 5
    .line 6
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const v0, -0x7aeab4f2

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p5

    .line 13
    .line 14
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 15
    .line 16
    .line 17
    move-result-object v11

    .line 18
    move-object/from16 v4, p3

    .line 19
    .line 20
    invoke-virtual {v11, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x2

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v1

    .line 30
    :goto_0
    or-int/2addr v0, p0

    .line 31
    invoke-virtual {v11, v2, v3}, Lz0/q;->f(J)Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    const/16 v6, 0x20

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const/16 v6, 0x10

    .line 41
    .line 42
    :goto_1
    or-int/2addr v0, v6

    .line 43
    invoke-virtual {v11, v5}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-eqz v6, :cond_2

    .line 48
    .line 49
    const/16 v6, 0x100

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v6, 0x80

    .line 53
    .line 54
    :goto_2
    or-int/2addr v0, v6

    .line 55
    and-int/lit16 v0, v0, 0x93

    .line 56
    .line 57
    const/16 v6, 0x92

    .line 58
    .line 59
    if-ne v0, v6, :cond_4

    .line 60
    .line 61
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 69
    .line 70
    .line 71
    goto :goto_5

    .line 72
    :cond_4
    :goto_3
    invoke-static {v11}, Lt3/a;->a(Lz0/n;)Landroidx/lifecycle/g0;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_8

    .line 77
    .line 78
    instance-of v6, v0, Landroidx/lifecycle/q;

    .line 79
    .line 80
    if-eqz v6, :cond_5

    .line 81
    .line 82
    move-object v6, v0

    .line 83
    check-cast v6, Landroidx/lifecycle/q;

    .line 84
    .line 85
    invoke-interface {v6}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    goto :goto_4

    .line 90
    :cond_5
    sget-object v6, Ls3/a$a;->b:Ls3/a$a;

    .line 91
    .line 92
    :goto_4
    sget-object v7, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 93
    .line 94
    const-class v8, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 95
    .line 96
    invoke-virtual {v7, v8}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    invoke-static {v7, v0, v6, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    check-cast v0, Lcom/apple/android/music/player2/FullScreenVideoViewModel;

    .line 105
    .line 106
    const/4 v6, 0x0

    .line 107
    const/4 v7, 0x0

    .line 108
    invoke-static {v6, v1, v2, v3, v7}, Lw0/C3;->a(FIJZ)Lw0/D3;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    const v1, 0x1addf4ad

    .line 113
    .line 114
    .line 115
    invoke-virtual {v11, v1}, Lz0/q;->P(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 123
    .line 124
    if-ne v1, v8, :cond_6

    .line 125
    .line 126
    invoke-static {v11}, LJ3/j;->c(Lz0/q;)LQ/l;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    :cond_6
    check-cast v1, LQ/k;

    .line 131
    .line 132
    invoke-virtual {v11, v7}, Lz0/q;->Y(Z)V

    .line 133
    .line 134
    .line 135
    const/4 v7, 0x0

    .line 136
    const/4 v8, 0x0

    .line 137
    const/16 v10, 0x1c

    .line 138
    .line 139
    move-object v9, v5

    .line 140
    move-object v5, v1

    .line 141
    invoke-static/range {v4 .. v10}, LK/U;->b(LO0/i;LQ/k;LK/I0;ZLw1/l;Loi/a;I)LO0/i;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    invoke-virtual {v0}, Lcom/apple/android/music/player2/FullScreenVideoViewModel;->isMuteDisplayed()Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    sget-object v7, LO0/c$a;->e:LO0/e;

    .line 150
    .line 151
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    new-instance v1, Lcom/apple/android/music/player2/v0;

    .line 156
    .line 157
    invoke-direct {v1, v2, v3, v0}, Lcom/apple/android/music/player2/v0;-><init>(JLcom/apple/android/music/player2/FullScreenVideoViewModel;)V

    .line 158
    .line 159
    .line 160
    const v0, -0x121db92f    # -8.753653E27f

    .line 161
    .line 162
    .line 163
    const/4 v6, 0x1

    .line 164
    invoke-static {v0, v6, v1, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 165
    .line 166
    .line 167
    move-result-object v10

    .line 168
    const-string v8, "volume_mute_switcher"

    .line 169
    .line 170
    const/4 v9, 0x0

    .line 171
    const/4 v6, 0x0

    .line 172
    const v12, 0x186c00

    .line 173
    .line 174
    .line 175
    const/16 v13, 0x24

    .line 176
    .line 177
    invoke-static/range {v4 .. v13}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 178
    .line 179
    .line 180
    :goto_5
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    if-eqz v6, :cond_7

    .line 185
    .line 186
    new-instance v0, Lcom/apple/android/music/player2/u0;

    .line 187
    .line 188
    move v1, p0

    .line 189
    move-object/from16 v4, p3

    .line 190
    .line 191
    move-object/from16 v5, p4

    .line 192
    .line 193
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player2/u0;-><init>(IJLO0/i;Loi/a;)V

    .line 194
    .line 195
    .line 196
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 197
    .line 198
    :cond_7
    return-void

    .line 199
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 200
    .line 201
    const-string v0, "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"

    .line 202
    .line 203
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw p0
.end method

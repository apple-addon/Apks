.class public final Lcom/apple/android/music/replayinapp/p;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;Lz0/n;I)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/replayinapp/r$c;",
            "Lwa/B0;",
            "Loi/l<",
            "-",
            "Lwa/B0;",
            "Lkotlin/Unit;",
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
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const-string v4, "tabBarUiState"

    .line 10
    .line 11
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "selectedTab"

    .line 15
    .line 16
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v4, "onTabSelected"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const v4, 0x746fd36a

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p3

    .line 28
    .line 29
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 30
    .line 31
    .line 32
    move-result-object v14

    .line 33
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x2

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    const/4 v4, 0x4

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move v4, v5

    .line 43
    :goto_0
    or-int/2addr v4, v3

    .line 44
    invoke-virtual {v14, v1}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    const/16 v7, 0x20

    .line 49
    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    move v6, v7

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const/16 v6, 0x10

    .line 55
    .line 56
    :goto_1
    or-int/2addr v4, v6

    .line 57
    invoke-virtual {v14, v2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    const/16 v8, 0x100

    .line 62
    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    move v6, v8

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    const/16 v6, 0x80

    .line 68
    .line 69
    :goto_2
    or-int/2addr v4, v6

    .line 70
    and-int/lit16 v6, v4, 0x93

    .line 71
    .line 72
    const/16 v9, 0x92

    .line 73
    .line 74
    if-ne v6, v9, :cond_4

    .line 75
    .line 76
    invoke-virtual {v14}, Lz0/q;->j()Z

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-nez v6, :cond_3

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_3
    invoke-virtual {v14}, Lz0/q;->I()V

    .line 84
    .line 85
    .line 86
    goto/16 :goto_6

    .line 87
    .line 88
    :cond_4
    :goto_3
    iget-object v6, v0, Lcom/apple/android/music/replayinapp/r$c;->a:Ljava/util/List;

    .line 89
    .line 90
    invoke-interface {v6, v1}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    invoke-static {v6, v14, v5}, LU/O;->a(ILz0/n;I)LU/L;

    .line 95
    .line 96
    .line 97
    move-result-object v9

    .line 98
    invoke-interface {v1}, Lwa/B0;->getId()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v10

    .line 102
    const v11, 0x5e6cfe4

    .line 103
    .line 104
    .line 105
    invoke-virtual {v14, v11}, Lz0/q;->P(I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v14, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v11

    .line 112
    invoke-virtual {v14, v6}, Lz0/q;->e(I)Z

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    or-int/2addr v11, v12

    .line 117
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v12

    .line 121
    sget-object v13, Lz0/n$a;->a:Lz0/n$a$a;

    .line 122
    .line 123
    if-nez v11, :cond_5

    .line 124
    .line 125
    if-ne v12, v13, :cond_6

    .line 126
    .line 127
    :cond_5
    new-instance v12, Lcom/apple/android/music/replayinapp/p$a;

    .line 128
    .line 129
    const/4 v11, 0x0

    .line 130
    invoke-direct {v12, v9, v6, v11}, Lcom/apple/android/music/replayinapp/p$a;-><init>(LU/L;ILkotlin/coroutines/Continuation;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v14, v12}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_6
    check-cast v12, Loi/p;

    .line 137
    .line 138
    const/4 v6, 0x0

    .line 139
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 140
    .line 141
    .line 142
    invoke-static {v10, v12, v14}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 143
    .line 144
    .line 145
    sget-object v10, LRb/n;->c:Lz0/E1;

    .line 146
    .line 147
    invoke-virtual {v14, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    check-cast v10, Lbc/l;

    .line 152
    .line 153
    iget v10, v10, Lbc/l;->b:F

    .line 154
    .line 155
    invoke-static {v10, v5}, LS/O0;->a(FI)LS/T0;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    const v10, 0x5e6f5b1

    .line 160
    .line 161
    .line 162
    invoke-virtual {v14, v10}, Lz0/q;->P(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v14, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    and-int/lit8 v11, v4, 0x70

    .line 170
    .line 171
    const/4 v12, 0x1

    .line 172
    if-eq v11, v7, :cond_7

    .line 173
    .line 174
    move v7, v6

    .line 175
    goto :goto_4

    .line 176
    :cond_7
    move v7, v12

    .line 177
    :goto_4
    or-int/2addr v7, v10

    .line 178
    and-int/lit16 v4, v4, 0x380

    .line 179
    .line 180
    if-ne v4, v8, :cond_8

    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_8
    move v12, v6

    .line 184
    :goto_5
    or-int v4, v7, v12

    .line 185
    .line 186
    invoke-virtual {v14}, Lz0/q;->A()Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    if-nez v4, :cond_9

    .line 191
    .line 192
    if-ne v7, v13, :cond_a

    .line 193
    .line 194
    :cond_9
    new-instance v7, Lcom/apple/android/music/collection/mediaapi/fragment/O0;

    .line 195
    .line 196
    const/4 v4, 0x1

    .line 197
    invoke-direct {v7, v0, v1, v2, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/O0;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_a
    move-object v13, v7

    .line 204
    check-cast v13, Loi/l;

    .line 205
    .line 206
    invoke-virtual {v14, v6}, Lz0/q;->Y(Z)V

    .line 207
    .line 208
    .line 209
    const/4 v11, 0x0

    .line 210
    const/4 v12, 0x0

    .line 211
    move-object v7, v5

    .line 212
    const/4 v5, 0x0

    .line 213
    const/4 v8, 0x0

    .line 214
    move-object v6, v9

    .line 215
    const/4 v9, 0x0

    .line 216
    const/4 v10, 0x0

    .line 217
    const/4 v15, 0x0

    .line 218
    const/16 v16, 0x1f9

    .line 219
    .line 220
    invoke-static/range {v5 .. v16}, LU/c;->b(LO0/i$a;LU/L;LS/T0;LS/e$e;LO0/e$b;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 221
    .line 222
    .line 223
    :goto_6
    invoke-virtual {v14}, Lz0/q;->a0()Lz0/S0;

    .line 224
    .line 225
    .line 226
    move-result-object v4

    .line 227
    if-eqz v4, :cond_b

    .line 228
    .line 229
    new-instance v5, Lcom/apple/android/music/utils/X0;

    .line 230
    .line 231
    invoke-direct {v5, v0, v1, v2, v3}, Lcom/apple/android/music/utils/X0;-><init>(Lcom/apple/android/music/replayinapp/r$c;Lwa/B0;Loi/l;I)V

    .line 232
    .line 233
    .line 234
    iput-object v5, v4, Lz0/S0;->d:Loi/p;

    .line 235
    .line 236
    :cond_b
    return-void
.end method

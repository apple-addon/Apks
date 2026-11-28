.class public final Lcom/apple/android/music/ui/modal/D0;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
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
    move/from16 v14, p3

    .line 6
    .line 7
    const-string v2, "label"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v2, "onClick"

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const v2, -0x1726d701

    .line 18
    .line 19
    .line 20
    move-object/from16 v3, p2

    .line 21
    .line 22
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 23
    .line 24
    .line 25
    move-result-object v11

    .line 26
    and-int/lit8 v2, v14, 0x6

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {v11, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    const/4 v2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v2, 0x2

    .line 39
    :goto_0
    or-int/2addr v2, v14

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v2, v14

    .line 42
    :goto_1
    and-int/lit8 v3, v14, 0x30

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_2

    .line 51
    .line 52
    const/16 v3, 0x20

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v3, 0x10

    .line 56
    .line 57
    :goto_2
    or-int/2addr v2, v3

    .line 58
    :cond_3
    and-int/lit8 v3, v2, 0x13

    .line 59
    .line 60
    const/16 v4, 0x12

    .line 61
    .line 62
    if-ne v3, v4, :cond_5

    .line 63
    .line 64
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-nez v3, :cond_4

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    goto :goto_4

    .line 75
    :cond_5
    :goto_3
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 76
    .line 77
    const/high16 v4, 0x3f800000    # 1.0f

    .line 78
    .line 79
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 80
    .line 81
    .line 82
    move-result-object v3

    .line 83
    sget v4, Lcom/apple/android/music/ui/modal/M;->a:F

    .line 84
    .line 85
    sget v5, Lcom/apple/android/music/ui/modal/M;->b:F

    .line 86
    .line 87
    invoke-static {v3, v4, v5, v4, v4}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    sget v4, Lcom/apple/android/music/ui/modal/M;->c:F

    .line 92
    .line 93
    invoke-static {v3, v4}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    new-instance v15, Lw0/B;

    .line 98
    .line 99
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 100
    .line 101
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Lbc/a;

    .line 106
    .line 107
    iget-wide v5, v5, Lbc/a;->J:J

    .line 108
    .line 109
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    check-cast v7, Lbc/a;

    .line 114
    .line 115
    iget-wide v7, v7, Lbc/a;->l:J

    .line 116
    .line 117
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v9

    .line 121
    check-cast v9, Lbc/a;

    .line 122
    .line 123
    iget-wide v9, v9, Lbc/a;->w:J

    .line 124
    .line 125
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    check-cast v4, Lbc/a;

    .line 130
    .line 131
    iget-wide v12, v4, Lbc/a;->A:J

    .line 132
    .line 133
    move-wide/from16 v16, v5

    .line 134
    .line 135
    move-wide/from16 v18, v7

    .line 136
    .line 137
    move-wide/from16 v20, v9

    .line 138
    .line 139
    move-wide/from16 v22, v12

    .line 140
    .line 141
    invoke-direct/range {v15 .. v23}, Lw0/B;-><init>(JJJJ)V

    .line 142
    .line 143
    .line 144
    sget-object v4, LRb/n;->f:Lz0/E1;

    .line 145
    .line 146
    invoke-virtual {v11, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    check-cast v4, Lbc/f;

    .line 151
    .line 152
    iget-object v4, v4, Lbc/f;->j:La0/g;

    .line 153
    .line 154
    new-instance v5, Lcom/apple/android/music/ui/modal/D0$a;

    .line 155
    .line 156
    invoke-direct {v5, v0}, Lcom/apple/android/music/ui/modal/D0$a;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    const v6, -0x4fdb6cf1

    .line 160
    .line 161
    .line 162
    const/4 v7, 0x1

    .line 163
    invoke-static {v6, v7, v5, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 164
    .line 165
    .line 166
    move-result-object v10

    .line 167
    shr-int/lit8 v2, v2, 0x3

    .line 168
    .line 169
    and-int/lit8 v2, v2, 0xe

    .line 170
    .line 171
    const/high16 v5, 0x30000000

    .line 172
    .line 173
    or-int v12, v2, v5

    .line 174
    .line 175
    const/4 v8, 0x0

    .line 176
    const/4 v9, 0x0

    .line 177
    move-object v2, v3

    .line 178
    const/4 v3, 0x0

    .line 179
    const/4 v6, 0x0

    .line 180
    const/4 v7, 0x0

    .line 181
    const/16 v13, 0x1e4

    .line 182
    .line 183
    move-object v5, v15

    .line 184
    invoke-static/range {v1 .. v13}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 185
    .line 186
    .line 187
    :goto_4
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    if-eqz v2, :cond_6

    .line 192
    .line 193
    new-instance v3, Lcom/apple/android/music/ui/modal/C0;

    .line 194
    .line 195
    const/4 v4, 0x0

    .line 196
    invoke-direct {v3, v14, v4, v0, v1}, Lcom/apple/android/music/ui/modal/C0;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 200
    .line 201
    :cond_6
    return-void
.end method

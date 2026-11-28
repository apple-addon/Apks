.class public final Lk8/f2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LO0/i$a;Ljava/lang/String;Loi/a;Lz0/n;I)V
    .locals 16

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    const-string v0, "onLinkClicked"

    .line 6
    .line 7
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x37371b60

    .line 11
    .line 12
    .line 13
    move-object/from16 v1, p3

    .line 14
    .line 15
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 16
    .line 17
    .line 18
    move-result-object v12

    .line 19
    or-int/lit8 v0, p4, 0x6

    .line 20
    .line 21
    invoke-virtual {v12, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    const/16 v1, 0x20

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/16 v1, 0x10

    .line 31
    .line 32
    :goto_0
    or-int/2addr v0, v1

    .line 33
    invoke-virtual {v12, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    const/16 v1, 0x100

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/16 v1, 0x80

    .line 43
    .line 44
    :goto_1
    or-int/2addr v0, v1

    .line 45
    and-int/lit16 v1, v0, 0x93

    .line 46
    .line 47
    const/16 v4, 0x92

    .line 48
    .line 49
    if-ne v1, v4, :cond_3

    .line 50
    .line 51
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 59
    .line 60
    .line 61
    move-object/from16 v1, p0

    .line 62
    .line 63
    goto/16 :goto_3

    .line 64
    .line 65
    :cond_3
    :goto_2
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 66
    .line 67
    const/high16 v4, 0x3f800000    # 1.0f

    .line 68
    .line 69
    invoke-static {v1, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    sget v5, Lk8/g2;->a:F

    .line 74
    .line 75
    const/4 v6, 0x0

    .line 76
    const/4 v7, 0x2

    .line 77
    invoke-static {v4, v5, v6, v7}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    const-string v5, "ticket_link"

    .line 82
    .line 83
    invoke-static {v4, v5, v12}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    const v5, 0x7f070610

    .line 88
    .line 89
    .line 90
    invoke-static {v12, v5}, LE1/M;->f(Lz0/n;I)F

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    sget-object v6, LRb/n;->d:Lz0/E1;

    .line 95
    .line 96
    invoke-virtual {v12, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Lbc/a;

    .line 101
    .line 102
    iget-wide v7, v7, Lbc/a;->P:J

    .line 103
    .line 104
    sget-object v14, LRb/n;->f:Lz0/E1;

    .line 105
    .line 106
    invoke-virtual {v12, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    check-cast v9, Lbc/f;

    .line 111
    .line 112
    iget-object v9, v9, Lbc/f;->j:La0/g;

    .line 113
    .line 114
    invoke-static {v5, v7, v8, v4, v9}, LK/E;->a(FJLO0/i;LV0/f0;)LO0/i;

    .line 115
    .line 116
    .line 117
    move-result-object v15

    .line 118
    sget-object v4, Lw0/C;->a:LS/T0;

    .line 119
    .line 120
    invoke-virtual {v12, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v4

    .line 124
    check-cast v4, Lbc/a;

    .line 125
    .line 126
    iget-wide v4, v4, Lbc/a;->l:J

    .line 127
    .line 128
    const v6, 0x3d23d70a    # 0.04f

    .line 129
    .line 130
    .line 131
    invoke-static {v4, v5, v6}, LV0/y;->b(JF)J

    .line 132
    .line 133
    .line 134
    move-result-wide v4

    .line 135
    const-wide/16 v8, 0x0

    .line 136
    .line 137
    const-wide/16 v10, 0x0

    .line 138
    .line 139
    const-wide/16 v6, 0x0

    .line 140
    .line 141
    const/16 v13, 0xe

    .line 142
    .line 143
    invoke-static/range {v4 .. v13}, Lw0/C;->a(JJJJLz0/n;I)Lw0/B;

    .line 144
    .line 145
    .line 146
    move-result-object v7

    .line 147
    invoke-virtual {v12, v14}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Lbc/f;

    .line 152
    .line 153
    iget-object v6, v4, Lbc/f;->j:La0/g;

    .line 154
    .line 155
    new-instance v4, Lk8/e2;

    .line 156
    .line 157
    invoke-direct {v4, v2}, Lk8/e2;-><init>(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    const v5, -0x75992cb0

    .line 161
    .line 162
    .line 163
    const/4 v8, 0x1

    .line 164
    invoke-static {v5, v8, v4, v12}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    shr-int/lit8 v0, v0, 0x6

    .line 169
    .line 170
    and-int/lit8 v0, v0, 0xe

    .line 171
    .line 172
    const/high16 v5, 0x30000000

    .line 173
    .line 174
    or-int v14, v0, v5

    .line 175
    .line 176
    const/4 v10, 0x0

    .line 177
    const/4 v11, 0x0

    .line 178
    const/4 v5, 0x0

    .line 179
    const/4 v8, 0x0

    .line 180
    const/4 v9, 0x0

    .line 181
    move-object v13, v12

    .line 182
    move-object v12, v4

    .line 183
    move-object v4, v15

    .line 184
    const/16 v15, 0x1e4

    .line 185
    .line 186
    invoke-static/range {v3 .. v15}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 187
    .line 188
    .line 189
    move-object v12, v13

    .line 190
    :goto_3
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 191
    .line 192
    .line 193
    move-result-object v6

    .line 194
    if-eqz v6, :cond_4

    .line 195
    .line 196
    new-instance v0, Lcom/apple/android/music/collection2/fragment/e;

    .line 197
    .line 198
    const/4 v5, 0x2

    .line 199
    move-object/from16 v3, p2

    .line 200
    .line 201
    move/from16 v4, p4

    .line 202
    .line 203
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection2/fragment/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 204
    .line 205
    .line 206
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 207
    .line 208
    :cond_4
    return-void
.end method

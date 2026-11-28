.class public final LSb/H2;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/util/List;JLoi/l;Lz0/n;I)V
    .locals 25
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LA7/b;",
            ">;J",
            "Loi/l<",
            "-",
            "LA7/b;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v2, p1

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const-string v0, "onRecordLabelClicked"

    .line 8
    .line 9
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const v0, 0x522e42ea

    .line 13
    .line 14
    .line 15
    move-object/from16 v5, p4

    .line 16
    .line 17
    invoke-interface {v5, v0}, Lz0/n;->i(I)Lz0/q;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v8, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x2

    .line 30
    :goto_0
    or-int v0, p5, v0

    .line 31
    .line 32
    invoke-virtual {v8, v2, v3}, Lz0/q;->f(J)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_1

    .line 37
    .line 38
    const/16 v5, 0x20

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    const/16 v5, 0x10

    .line 42
    .line 43
    :goto_1
    or-int/2addr v0, v5

    .line 44
    invoke-virtual {v8, v4}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v5

    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    const/16 v5, 0x100

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v5, 0x80

    .line 54
    .line 55
    :goto_2
    or-int/2addr v0, v5

    .line 56
    and-int/lit16 v5, v0, 0x93

    .line 57
    .line 58
    const/16 v6, 0x92

    .line 59
    .line 60
    if-ne v5, v6, :cond_4

    .line 61
    .line 62
    invoke-virtual {v8}, Lz0/q;->j()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-nez v5, :cond_3

    .line 67
    .line 68
    goto :goto_3

    .line 69
    :cond_3
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 70
    .line 71
    .line 72
    move-object v13, v1

    .line 73
    move-wide v11, v2

    .line 74
    move-object v14, v4

    .line 75
    move-object/from16 v21, v8

    .line 76
    .line 77
    goto/16 :goto_4

    .line 78
    .line 79
    :cond_4
    :goto_3
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-eqz v5, :cond_5

    .line 84
    .line 85
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 86
    .line 87
    .line 88
    move-result-object v6

    .line 89
    if-eqz v6, :cond_6

    .line 90
    .line 91
    new-instance v0, LSb/E2;

    .line 92
    .line 93
    move/from16 v5, p5

    .line 94
    .line 95
    invoke-direct/range {v0 .. v5}, LSb/E2;-><init>(Ljava/util/List;JLoi/l;I)V

    .line 96
    .line 97
    .line 98
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 99
    .line 100
    return-void

    .line 101
    :cond_5
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 102
    .line 103
    sget v5, LSb/D2;->a:F

    .line 104
    .line 105
    const/4 v3, 0x0

    .line 106
    const/4 v4, 0x0

    .line 107
    const/4 v2, 0x0

    .line 108
    const/4 v6, 0x7

    .line 109
    invoke-static/range {v1 .. v6}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 118
    .line 119
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    check-cast v3, Landroid/content/res/Resources;

    .line 124
    .line 125
    const v4, 0x7f120024

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v4, v2}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    sget-object v3, LRb/n;->e:Lz0/E1;

    .line 133
    .line 134
    invoke-virtual {v8, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    check-cast v3, Lbc/g;

    .line 139
    .line 140
    iget-object v3, v3, Lbc/g;->C:Lg8/a;

    .line 141
    .line 142
    invoke-virtual {v3, v8}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 143
    .line 144
    .line 145
    move-result-object v20

    .line 146
    shl-int/lit8 v0, v0, 0x3

    .line 147
    .line 148
    and-int/lit16 v0, v0, 0x380

    .line 149
    .line 150
    or-int/lit8 v22, v0, 0x30

    .line 151
    .line 152
    const/16 v18, 0x0

    .line 153
    .line 154
    const/16 v19, 0x0

    .line 155
    .line 156
    const-wide/16 v4, 0x0

    .line 157
    .line 158
    const/4 v6, 0x0

    .line 159
    const/4 v7, 0x0

    .line 160
    move-object/from16 v21, v8

    .line 161
    .line 162
    const/4 v8, 0x0

    .line 163
    const-wide/16 v9, 0x0

    .line 164
    .line 165
    const/4 v11, 0x0

    .line 166
    const/4 v12, 0x0

    .line 167
    const-wide/16 v13, 0x0

    .line 168
    .line 169
    const/4 v15, 0x0

    .line 170
    const/16 v16, 0x0

    .line 171
    .line 172
    const/16 v17, 0x0

    .line 173
    .line 174
    const/16 v23, 0x0

    .line 175
    .line 176
    const v24, 0x1fff8

    .line 177
    .line 178
    .line 179
    move-object v0, v2

    .line 180
    move-wide/from16 v2, p1

    .line 181
    .line 182
    invoke-static/range {v0 .. v24}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 183
    .line 184
    .line 185
    move-wide v11, v2

    .line 186
    move-object/from16 v8, v21

    .line 187
    .line 188
    sget-object v2, LS/e;->a:LS/e$k;

    .line 189
    .line 190
    new-instance v0, LSb/H2$a;

    .line 191
    .line 192
    move-object/from16 v13, p0

    .line 193
    .line 194
    move-object/from16 v14, p3

    .line 195
    .line 196
    invoke-direct {v0, v13, v14, v11, v12}, LSb/H2$a;-><init>(Ljava/util/List;Loi/l;J)V

    .line 197
    .line 198
    .line 199
    const v1, -0xb37a59b

    .line 200
    .line 201
    .line 202
    const/4 v3, 0x1

    .line 203
    invoke-static {v1, v3, v0, v8}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 204
    .line 205
    .line 206
    move-result-object v7

    .line 207
    const/4 v5, 0x0

    .line 208
    const/4 v6, 0x0

    .line 209
    const/4 v1, 0x0

    .line 210
    const/4 v3, 0x0

    .line 211
    const/4 v4, 0x0

    .line 212
    const v9, 0x180030

    .line 213
    .line 214
    .line 215
    const/16 v10, 0x3d

    .line 216
    .line 217
    invoke-static/range {v1 .. v10}, LS/S;->b(LO0/i;LS/e$e;LS/e$m;LO0/e$b;IILH0/h;Lz0/n;II)V

    .line 218
    .line 219
    .line 220
    :goto_4
    invoke-virtual/range {v21 .. v21}, Lz0/q;->a0()Lz0/S0;

    .line 221
    .line 222
    .line 223
    move-result-object v6

    .line 224
    if-eqz v6, :cond_6

    .line 225
    .line 226
    new-instance v0, LSb/F2;

    .line 227
    .line 228
    move/from16 v5, p5

    .line 229
    .line 230
    move-wide v2, v11

    .line 231
    move-object v1, v13

    .line 232
    move-object v4, v14

    .line 233
    invoke-direct/range {v0 .. v5}, LSb/F2;-><init>(Ljava/util/List;JLoi/l;I)V

    .line 234
    .line 235
    .line 236
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 237
    .line 238
    :cond_6
    return-void
.end method

.class public final Lac/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;Lz0/n;II)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LO0/i;",
            "J",
            "Lz1/X;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "text"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onClick"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const v0, -0x71145a29

    .line 12
    .line 13
    .line 14
    move-object/from16 v3, p6

    .line 15
    .line 16
    invoke-interface {v3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 17
    .line 18
    .line 19
    move-result-object v9

    .line 20
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x2

    .line 29
    :goto_0
    or-int v0, p7, v0

    .line 30
    .line 31
    and-int/lit8 v3, p7, 0x30

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v9, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    const/16 v3, 0x20

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v3, 0x10

    .line 45
    .line 46
    :goto_1
    or-int/2addr v0, v3

    .line 47
    :cond_2
    and-int/lit8 v3, p8, 0x4

    .line 48
    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    or-int/lit16 v0, v0, 0x180

    .line 52
    .line 53
    move-object/from16 v4, p2

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_3
    move-object/from16 v4, p2

    .line 57
    .line 58
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_4

    .line 63
    .line 64
    const/16 v5, 0x100

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/16 v5, 0x80

    .line 68
    .line 69
    :goto_2
    or-int/2addr v0, v5

    .line 70
    :goto_3
    and-int/lit8 v5, p8, 0x8

    .line 71
    .line 72
    if-nez v5, :cond_5

    .line 73
    .line 74
    move-wide/from16 v5, p3

    .line 75
    .line 76
    invoke-virtual {v9, v5, v6}, Lz0/q;->f(J)Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    if-eqz v7, :cond_6

    .line 81
    .line 82
    const/16 v7, 0x800

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_5
    move-wide/from16 v5, p3

    .line 86
    .line 87
    :cond_6
    const/16 v7, 0x400

    .line 88
    .line 89
    :goto_4
    or-int/2addr v0, v7

    .line 90
    or-int/lit16 v0, v0, 0x2000

    .line 91
    .line 92
    and-int/lit16 v7, v0, 0x2493

    .line 93
    .line 94
    const/16 v8, 0x2492

    .line 95
    .line 96
    if-ne v7, v8, :cond_8

    .line 97
    .line 98
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-nez v7, :cond_7

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_7
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 106
    .line 107
    .line 108
    move-object v3, v4

    .line 109
    move-wide v4, v5

    .line 110
    move-object/from16 v6, p5

    .line 111
    .line 112
    goto/16 :goto_a

    .line 113
    .line 114
    :cond_8
    :goto_5
    invoke-virtual {v9}, Lz0/q;->z0()V

    .line 115
    .line 116
    .line 117
    and-int/lit8 v7, p7, 0x1

    .line 118
    .line 119
    const v8, -0xe001

    .line 120
    .line 121
    .line 122
    if-eqz v7, :cond_b

    .line 123
    .line 124
    invoke-virtual {v9}, Lz0/q;->g0()Z

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    if-eqz v7, :cond_9

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_9
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 132
    .line 133
    .line 134
    and-int/lit8 v3, p8, 0x8

    .line 135
    .line 136
    if-eqz v3, :cond_a

    .line 137
    .line 138
    and-int/lit16 v0, v0, -0x1c01

    .line 139
    .line 140
    :cond_a
    and-int/2addr v0, v8

    .line 141
    move-object v3, v4

    .line 142
    move-wide v12, v5

    .line 143
    move v4, v0

    .line 144
    move-object/from16 v0, p5

    .line 145
    .line 146
    goto :goto_9

    .line 147
    :cond_b
    :goto_6
    if-eqz v3, :cond_c

    .line 148
    .line 149
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_c
    move-object v3, v4

    .line 153
    :goto_7
    and-int/lit8 v4, p8, 0x8

    .line 154
    .line 155
    if-eqz v4, :cond_d

    .line 156
    .line 157
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 158
    .line 159
    invoke-virtual {v9, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    check-cast v4, Lbc/a;

    .line 164
    .line 165
    iget-wide v4, v4, Lbc/a;->J:J

    .line 166
    .line 167
    and-int/lit16 v0, v0, -0x1c01

    .line 168
    .line 169
    goto :goto_8

    .line 170
    :cond_d
    move-wide v4, v5

    .line 171
    :goto_8
    sget-object v6, LRb/n;->e:Lz0/E1;

    .line 172
    .line 173
    invoke-virtual {v9, v6}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    check-cast v6, Lbc/g;

    .line 178
    .line 179
    iget-object v6, v6, Lbc/g;->t:Lg8/a;

    .line 180
    .line 181
    invoke-virtual {v6, v9}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    and-int/2addr v0, v8

    .line 186
    move-wide v12, v4

    .line 187
    move v4, v0

    .line 188
    move-object v0, v6

    .line 189
    :goto_9
    invoke-virtual {v9}, Lz0/q;->Z()V

    .line 190
    .line 191
    .line 192
    new-instance v5, Lac/b$a;

    .line 193
    .line 194
    invoke-direct {v5, p0, v12, v13, v0}, Lac/b$a;-><init>(Ljava/lang/String;JLz1/X;)V

    .line 195
    .line 196
    .line 197
    const v6, -0x163104c6

    .line 198
    .line 199
    .line 200
    const/4 v7, 0x1

    .line 201
    invoke-static {v6, v7, v5, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    shr-int/lit8 v4, v4, 0x3

    .line 206
    .line 207
    and-int/lit8 v5, v4, 0xe

    .line 208
    .line 209
    const/high16 v6, 0x30000000

    .line 210
    .line 211
    or-int/2addr v5, v6

    .line 212
    and-int/lit8 v4, v4, 0x70

    .line 213
    .line 214
    or-int v10, v5, v4

    .line 215
    .line 216
    const/4 v6, 0x0

    .line 217
    const/4 v7, 0x0

    .line 218
    const/4 v4, 0x0

    .line 219
    const/4 v5, 0x0

    .line 220
    const/16 v11, 0x1fc

    .line 221
    .line 222
    move-object v2, p1

    .line 223
    invoke-static/range {v2 .. v11}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 224
    .line 225
    .line 226
    move-object v6, v0

    .line 227
    move-wide v4, v12

    .line 228
    :goto_a
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 229
    .line 230
    .line 231
    move-result-object v9

    .line 232
    if-eqz v9, :cond_e

    .line 233
    .line 234
    new-instance v0, Lac/a;

    .line 235
    .line 236
    move-object v1, p0

    .line 237
    move-object v2, p1

    .line 238
    move/from16 v7, p7

    .line 239
    .line 240
    move/from16 v8, p8

    .line 241
    .line 242
    invoke-direct/range {v0 .. v8}, Lac/a;-><init>(Ljava/lang/String;Loi/a;LO0/i;JLz1/X;II)V

    .line 243
    .line 244
    .line 245
    iput-object v0, v9, Lz0/S0;->d:Loi/p;

    .line 246
    .line 247
    :cond_e
    return-void
.end method

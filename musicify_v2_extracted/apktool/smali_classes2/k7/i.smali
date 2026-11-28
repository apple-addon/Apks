.class public final Lk7/i;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LU0/d;Loi/a;Lmh/w;Ljava/lang/String;LO0/i;Lz0/n;II)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LU0/d;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lmh/w;",
            "Ljava/lang/String;",
            "LO0/i;",
            "Lz0/n;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object v3, p3

    .line 2
    move/from16 v11, p6

    .line 3
    .line 4
    const-string v0, "onDismiss"

    .line 5
    .line 6
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "message"

    .line 10
    .line 11
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const v0, 0x3118d469

    .line 15
    .line 16
    .line 17
    move-object/from16 v2, p5

    .line 18
    .line 19
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 20
    .line 21
    .line 22
    move-result-object v9

    .line 23
    and-int/lit8 v0, v11, 0x6

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {v9, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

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
    or-int/2addr v0, v11

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move v0, v11

    .line 39
    :goto_1
    and-int/lit8 v2, v11, 0x30

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    invoke-virtual {v9, p1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    const/16 v2, 0x20

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/16 v2, 0x10

    .line 53
    .line 54
    :goto_2
    or-int/2addr v0, v2

    .line 55
    :cond_3
    and-int/lit16 v2, v11, 0x180

    .line 56
    .line 57
    if-nez v2, :cond_5

    .line 58
    .line 59
    invoke-virtual {v9, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_4

    .line 64
    .line 65
    const/16 v2, 0x100

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/16 v2, 0x80

    .line 69
    .line 70
    :goto_3
    or-int/2addr v0, v2

    .line 71
    :cond_5
    and-int/lit16 v2, v11, 0xc00

    .line 72
    .line 73
    if-nez v2, :cond_7

    .line 74
    .line 75
    invoke-virtual {v9, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    if-eqz v2, :cond_6

    .line 80
    .line 81
    const/16 v2, 0x800

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_6
    const/16 v2, 0x400

    .line 85
    .line 86
    :goto_4
    or-int/2addr v0, v2

    .line 87
    :cond_7
    and-int/lit8 v2, p7, 0x10

    .line 88
    .line 89
    if-eqz v2, :cond_9

    .line 90
    .line 91
    or-int/lit16 v0, v0, 0x6000

    .line 92
    .line 93
    :cond_8
    move-object/from16 v4, p4

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_9
    and-int/lit16 v4, v11, 0x6000

    .line 97
    .line 98
    if-nez v4, :cond_8

    .line 99
    .line 100
    move-object/from16 v4, p4

    .line 101
    .line 102
    invoke-virtual {v9, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-eqz v5, :cond_a

    .line 107
    .line 108
    const/16 v5, 0x4000

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_a
    const/16 v5, 0x2000

    .line 112
    .line 113
    :goto_5
    or-int/2addr v0, v5

    .line 114
    :goto_6
    and-int/lit16 v5, v0, 0x2493

    .line 115
    .line 116
    const/16 v6, 0x2492

    .line 117
    .line 118
    if-ne v5, v6, :cond_c

    .line 119
    .line 120
    invoke-virtual {v9}, Lz0/q;->j()Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-nez v5, :cond_b

    .line 125
    .line 126
    goto :goto_8

    .line 127
    :cond_b
    invoke-virtual {v9}, Lz0/q;->I()V

    .line 128
    .line 129
    .line 130
    :goto_7
    move-object v5, v4

    .line 131
    goto :goto_b

    .line 132
    :cond_c
    :goto_8
    if-eqz v2, :cond_d

    .line 133
    .line 134
    sget-object v2, LO0/i$a;->a:LO0/i$a;

    .line 135
    .line 136
    move-object v4, v2

    .line 137
    :cond_d
    const v2, 0x7f140b30

    .line 138
    .line 139
    .line 140
    invoke-static {v9, v2}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    new-instance v5, LSb/U4;

    .line 145
    .line 146
    sget-wide v6, LV0/y;->h:J

    .line 147
    .line 148
    invoke-static {v9}, LRb/c;->a(Lz0/n;)LRb/b;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    if-nez v8, :cond_e

    .line 153
    .line 154
    goto :goto_a

    .line 155
    :cond_e
    iget-boolean v6, v8, LRb/b;->a:Z

    .line 156
    .line 157
    if-eqz v6, :cond_f

    .line 158
    .line 159
    sget v6, LBa/j0;->c:F

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_f
    sget v6, LBa/j0;->b:F

    .line 163
    .line 164
    :goto_9
    iget-wide v7, v8, LRb/b;->b:J

    .line 165
    .line 166
    invoke-static {v7, v8, v6}, LV0/y;->b(JF)J

    .line 167
    .line 168
    .line 169
    move-result-wide v6

    .line 170
    :goto_a
    invoke-direct {v5, p2, v6, v7}, LSb/U4;-><init>(Lmh/w;J)V

    .line 171
    .line 172
    .line 173
    const v6, 0x7f0705ed

    .line 174
    .line 175
    .line 176
    invoke-static {v9, v6}, LE1/M;->f(Lz0/n;I)F

    .line 177
    .line 178
    .line 179
    move-result v6

    .line 180
    const v7, 0x7f0705ec

    .line 181
    .line 182
    .line 183
    invoke-static {v9, v7}, LE1/M;->f(Lz0/n;I)F

    .line 184
    .line 185
    .line 186
    move-result v7

    .line 187
    invoke-static {v6, v7}, LEi/k0;->b(FF)J

    .line 188
    .line 189
    .line 190
    move-result-wide v6

    .line 191
    new-instance v8, LO1/h;

    .line 192
    .line 193
    invoke-direct {v8, v6, v7}, LO1/h;-><init>(J)V

    .line 194
    .line 195
    .line 196
    move-object v7, v8

    .line 197
    sget-object v8, La0/h;->a:La0/g;

    .line 198
    .line 199
    and-int/lit8 v6, v0, 0xe

    .line 200
    .line 201
    const v10, 0xc06000

    .line 202
    .line 203
    .line 204
    or-int/2addr v6, v10

    .line 205
    and-int/lit8 v10, v0, 0x70

    .line 206
    .line 207
    or-int/2addr v6, v10

    .line 208
    and-int/lit16 v10, v0, 0x1c00

    .line 209
    .line 210
    or-int/2addr v6, v10

    .line 211
    shl-int/lit8 v0, v0, 0x3

    .line 212
    .line 213
    const/high16 v10, 0x70000

    .line 214
    .line 215
    and-int/2addr v0, v10

    .line 216
    or-int v10, v6, v0

    .line 217
    .line 218
    const/4 v6, 0x0

    .line 219
    move-object v0, p0

    .line 220
    move-object v1, p1

    .line 221
    invoke-static/range {v0 .. v10}, LSb/d;->a(LU0/d;Loi/a;Ljava/lang/String;Ljava/lang/String;LO0/i;LSb/U4;LV0/y;LO1/h;La0/g;Lz0/n;I)V

    .line 222
    .line 223
    .line 224
    goto :goto_7

    .line 225
    :goto_b
    invoke-virtual {v9}, Lz0/q;->a0()Lz0/S0;

    .line 226
    .line 227
    .line 228
    move-result-object v8

    .line 229
    if-eqz v8, :cond_10

    .line 230
    .line 231
    new-instance v0, Lk7/h;

    .line 232
    .line 233
    move-object v1, p0

    .line 234
    move-object v2, p1

    .line 235
    move-object v3, p2

    .line 236
    move-object v4, p3

    .line 237
    move/from16 v7, p7

    .line 238
    .line 239
    move v6, v11

    .line 240
    invoke-direct/range {v0 .. v7}, Lk7/h;-><init>(LU0/d;Loi/a;Lmh/w;Ljava/lang/String;LO0/i;II)V

    .line 241
    .line 242
    .line 243
    iput-object v0, v8, Lz0/S0;->d:Loi/p;

    .line 244
    .line 245
    :cond_10
    return-void
.end method

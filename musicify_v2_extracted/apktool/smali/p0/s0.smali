.class public final Lp0/s0;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp0/s0$c;
    }
.end annotation


# direct methods
.method public static final a(ZLK1/g;Lp0/p0;Lz0/n;I)V
    .locals 12

    .line 1
    move/from16 v11, p4

    .line 2
    .line 3
    const v0, -0x50245748

    .line 4
    .line 5
    .line 6
    move-object v2, p3

    .line 7
    invoke-interface {p3, v0}, Lz0/n;->i(I)Lz0/q;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    and-int/lit8 v0, v11, 0x6

    .line 12
    .line 13
    const/4 v2, 0x4

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v8, p0}, Lz0/q;->c(Z)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    move v0, v2

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x2

    .line 25
    :goto_0
    or-int/2addr v0, v11

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move v0, v11

    .line 28
    :goto_1
    and-int/lit8 v3, v11, 0x30

    .line 29
    .line 30
    const/16 v4, 0x20

    .line 31
    .line 32
    if-nez v3, :cond_3

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {v8, v3}, Lz0/q;->e(I)Z

    .line 39
    .line 40
    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    move v3, v4

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v3, 0x10

    .line 47
    .line 48
    :goto_2
    or-int/2addr v0, v3

    .line 49
    :cond_3
    and-int/lit16 v3, v11, 0x180

    .line 50
    .line 51
    if-nez v3, :cond_5

    .line 52
    .line 53
    invoke-virtual {v8, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    if-eqz v3, :cond_4

    .line 58
    .line 59
    const/16 v3, 0x100

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_4
    const/16 v3, 0x80

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v3

    .line 65
    :cond_5
    and-int/lit16 v3, v0, 0x93

    .line 66
    .line 67
    const/4 v5, 0x1

    .line 68
    const/16 v6, 0x92

    .line 69
    .line 70
    const/4 v7, 0x0

    .line 71
    if-eq v3, v6, :cond_6

    .line 72
    .line 73
    move v3, v5

    .line 74
    goto :goto_4

    .line 75
    :cond_6
    move v3, v7

    .line 76
    :goto_4
    and-int/lit8 v6, v0, 0x1

    .line 77
    .line 78
    invoke-virtual {v8, v6, v3}, Lz0/q;->s(IZ)Z

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    if-eqz v3, :cond_11

    .line 83
    .line 84
    and-int/lit8 v3, v0, 0xe

    .line 85
    .line 86
    if-ne v3, v2, :cond_7

    .line 87
    .line 88
    move v6, v5

    .line 89
    goto :goto_5

    .line 90
    :cond_7
    move v6, v7

    .line 91
    :goto_5
    invoke-virtual {v8, p2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v9

    .line 95
    or-int/2addr v6, v9

    .line 96
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 101
    .line 102
    if-nez v6, :cond_8

    .line 103
    .line 104
    if-ne v9, v10, :cond_9

    .line 105
    .line 106
    :cond_8
    new-instance v9, Lp0/n0;

    .line 107
    .line 108
    invoke-direct {v9, p2, p0}, Lp0/n0;-><init>(Lp0/p0;Z)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v8, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    :cond_9
    check-cast v9, Lb0/m1;

    .line 115
    .line 116
    invoke-virtual {v8, p2}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-ne v3, v2, :cond_a

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_a
    move v5, v7

    .line 124
    :goto_6
    or-int v2, v6, v5

    .line 125
    .line 126
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    if-nez v2, :cond_b

    .line 131
    .line 132
    if-ne v3, v10, :cond_c

    .line 133
    .line 134
    :cond_b
    new-instance v3, Lp0/s0$a;

    .line 135
    .line 136
    invoke-direct {v3, p2, p0}, Lp0/s0$a;-><init>(Lp0/p0;Z)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v8, v3}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_c
    check-cast v3, Lp0/r;

    .line 143
    .line 144
    invoke-virtual {p2}, Lp0/p0;->n()LE1/L;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    iget-wide v5, v2, LE1/L;->b:J

    .line 149
    .line 150
    invoke-static {v5, v6}, Lz1/W;->h(J)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz p0, :cond_d

    .line 155
    .line 156
    invoke-virtual {p2}, Lp0/p0;->n()LE1/L;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    iget-wide v5, v5, LE1/L;->b:J

    .line 161
    .line 162
    shr-long v4, v5, v4

    .line 163
    .line 164
    :goto_7
    long-to-int v4, v4

    .line 165
    goto :goto_8

    .line 166
    :cond_d
    invoke-virtual {p2}, Lp0/p0;->n()LE1/L;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    iget-wide v4, v4, LE1/L;->b:J

    .line 171
    .line 172
    const-wide v6, 0xffffffffL

    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    and-long/2addr v4, v6

    .line 178
    goto :goto_7

    .line 179
    :goto_8
    iget-object v5, p2, Lp0/p0;->d:Lb0/U0;

    .line 180
    .line 181
    if-eqz v5, :cond_e

    .line 182
    .line 183
    invoke-virtual {v5}, Lb0/U0;->d()Lb0/O1;

    .line 184
    .line 185
    .line 186
    move-result-object v5

    .line 187
    if-eqz v5, :cond_e

    .line 188
    .line 189
    iget-object v5, v5, Lb0/O1;->a:Lz1/Q;

    .line 190
    .line 191
    invoke-static {v5, v4}, Lb0/N1;->a(Lz1/Q;I)F

    .line 192
    .line 193
    .line 194
    move-result v4

    .line 195
    :goto_9
    move v6, v4

    .line 196
    goto :goto_a

    .line 197
    :cond_e
    const/4 v4, 0x0

    .line 198
    goto :goto_9

    .line 199
    :goto_a
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 200
    .line 201
    invoke-virtual {v8, v9}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    invoke-virtual {v8}, Lz0/q;->A()Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    if-nez v5, :cond_f

    .line 210
    .line 211
    if-ne v7, v10, :cond_10

    .line 212
    .line 213
    :cond_f
    new-instance v7, Lp0/s0$b;

    .line 214
    .line 215
    invoke-direct {v7, v9}, Lp0/s0$b;-><init>(Lb0/m1;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v8, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    :cond_10
    check-cast v7, Landroidx/compose/ui/input/pointer/PointerInputEventHandler;

    .line 222
    .line 223
    invoke-static {v4, v9, v7}, Li1/M;->b(LO0/i;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    shl-int/lit8 v0, v0, 0x3

    .line 228
    .line 229
    and-int/lit16 v9, v0, 0x3f0

    .line 230
    .line 231
    const/16 v10, 0x10

    .line 232
    .line 233
    const-wide/16 v4, 0x0

    .line 234
    .line 235
    move v1, p0

    .line 236
    move-object v0, v3

    .line 237
    move v3, v2

    .line 238
    move-object v2, p1

    .line 239
    invoke-static/range {v0 .. v10}, Lp0/j;->b(Lp0/r;ZLK1/g;ZJFLO0/i;Lz0/n;II)V

    .line 240
    .line 241
    .line 242
    goto :goto_b

    .line 243
    :cond_11
    invoke-virtual {v8}, Lz0/q;->I()V

    .line 244
    .line 245
    .line 246
    :goto_b
    invoke-virtual {v8}, Lz0/q;->a0()Lz0/S0;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    if-eqz v0, :cond_12

    .line 251
    .line 252
    new-instance v2, Lb0/e0;

    .line 253
    .line 254
    invoke-direct {v2, p0, p1, p2, v11}, Lb0/e0;-><init>(ZLK1/g;Lp0/p0;I)V

    .line 255
    .line 256
    .line 257
    iput-object v2, v0, Lz0/S0;->d:Loi/p;

    .line 258
    .line 259
    :cond_12
    return-void
.end method

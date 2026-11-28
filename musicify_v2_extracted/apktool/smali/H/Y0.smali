.class public final LH/Y0;
.super LH/U0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/Y0$a;
    }
.end annotation


# instance fields
.field public L:LI/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/l<",
            "LO1/l;",
            ">;"
        }
    .end annotation
.end field

.field public M:LO0/e;

.field public Q:J

.field public T:J

.field public U:Z

.field public final V:Lz0/C0;


# direct methods
.method public constructor <init>(LI/l;LO0/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/Y0;->L:LI/l;

    .line 5
    .line 6
    iput-object p2, p0, LH/Y0;->M:LO0/e;

    .line 7
    .line 8
    sget-wide p1, LH/W;->a:J

    .line 9
    .line 10
    iput-wide p1, p0, LH/Y0;->Q:J

    .line 11
    .line 12
    const/16 p1, 0xf

    .line 13
    .line 14
    const/4 p2, 0x0

    .line 15
    invoke-static {p2, p2, p1}, LO1/b;->b(III)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    iput-wide p1, p0, LH/Y0;->T:J

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LH/Y0;->V:Lz0/C0;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 2

    .line 1
    sget-wide v0, LH/W;->a:J

    .line 2
    .line 3
    iput-wide v0, p0, LH/Y0;->Q:J

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, LH/Y0;->U:Z

    .line 7
    .line 8
    return-void
.end method

.method public final l2()V
    .locals 1

    .line 1
    iget-object p0, p0, LH/Y0;->V:Lz0/C0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v6, p3

    .line 4
    .line 5
    invoke-interface/range {p1 .. p1}, Lm1/v;->k0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iput-wide v6, v1, LH/Y0;->T:J

    .line 13
    .line 14
    iput-boolean v2, v1, LH/Y0;->U:Z

    .line 15
    .line 16
    invoke-interface/range {p2 .. p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :goto_0
    move-object v8, v0

    .line 21
    goto :goto_3

    .line 22
    :cond_0
    iget-boolean v0, v1, LH/Y0;->U:Z

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-wide v3, v1, LH/Y0;->T:J

    .line 27
    .line 28
    :goto_1
    move-object/from16 v0, p2

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_1
    move-wide v3, v6

    .line 32
    goto :goto_1

    .line 33
    :goto_2
    invoke-interface {v0, v3, v4}, Lm1/Z;->z(J)Lm1/y0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :goto_3
    iget v0, v8, Lm1/y0;->a:I

    .line 39
    .line 40
    iget v3, v8, Lm1/y0;->b:I

    .line 41
    .line 42
    int-to-long v4, v0

    .line 43
    const/16 v9, 0x20

    .line 44
    .line 45
    shl-long/2addr v4, v9

    .line 46
    int-to-long v10, v3

    .line 47
    const-wide v12, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v10, v12

    .line 53
    or-long/2addr v10, v4

    .line 54
    invoke-interface/range {p1 .. p1}, Lm1/v;->k0()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_2

    .line 59
    .line 60
    iput-wide v10, v1, LH/Y0;->Q:J

    .line 61
    .line 62
    move/from16 p2, v9

    .line 63
    .line 64
    move-wide v0, v10

    .line 65
    move-wide/from16 v16, v0

    .line 66
    .line 67
    goto/16 :goto_9

    .line 68
    .line 69
    :cond_2
    iget-wide v3, v1, LH/Y0;->Q:J

    .line 70
    .line 71
    sget-wide v14, LH/W;->a:J

    .line 72
    .line 73
    invoke-static {v3, v4, v14, v15}, LO1/l;->b(JJ)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_3

    .line 78
    .line 79
    iget-wide v3, v1, LH/Y0;->Q:J

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_3
    move-wide v3, v10

    .line 83
    :goto_4
    iget-object v14, v1, LH/Y0;->V:Lz0/C0;

    .line 84
    .line 85
    invoke-virtual {v14}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, LH/Y0$a;

    .line 90
    .line 91
    if-eqz v0, :cond_7

    .line 92
    .line 93
    iget-object v5, v0, LH/Y0$a;->a:LI/c;

    .line 94
    .line 95
    invoke-virtual {v5}, LI/c;->d()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    check-cast v15, LO1/l;

    .line 100
    .line 101
    move/from16 p2, v9

    .line 102
    .line 103
    move-wide/from16 v16, v10

    .line 104
    .line 105
    iget-wide v9, v15, LO1/l;->a:J

    .line 106
    .line 107
    invoke-static {v3, v4, v9, v10}, LO1/l;->b(JJ)Z

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    if-nez v9, :cond_4

    .line 112
    .line 113
    iget-object v9, v5, LI/c;->d:Lz0/C0;

    .line 114
    .line 115
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v9

    .line 119
    check-cast v9, Ljava/lang/Boolean;

    .line 120
    .line 121
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    if-nez v9, :cond_4

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_4
    const/4 v2, 0x0

    .line 129
    :goto_5
    iget-object v9, v5, LI/c;->e:Lz0/C0;

    .line 130
    .line 131
    invoke-virtual {v9}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v9

    .line 135
    check-cast v9, LO1/l;

    .line 136
    .line 137
    iget-wide v9, v9, LO1/l;->a:J

    .line 138
    .line 139
    invoke-static {v3, v4, v9, v10}, LO1/l;->b(JJ)Z

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    if-eqz v9, :cond_6

    .line 144
    .line 145
    if-eqz v2, :cond_5

    .line 146
    .line 147
    goto :goto_6

    .line 148
    :cond_5
    move-object v1, v0

    .line 149
    goto :goto_7

    .line 150
    :cond_6
    :goto_6
    invoke-virtual {v5}, LI/c;->d()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    check-cast v2, LO1/l;

    .line 155
    .line 156
    iget-wide v9, v2, LO1/l;->a:J

    .line 157
    .line 158
    iput-wide v9, v0, LH/Y0$a;->b:J

    .line 159
    .line 160
    invoke-virtual {v1}, LO0/i$c;->f2()LNj/G;

    .line 161
    .line 162
    .line 163
    move-result-object v9

    .line 164
    move-object v1, v0

    .line 165
    new-instance v0, LH/Z0;

    .line 166
    .line 167
    const/4 v5, 0x0

    .line 168
    move-wide v2, v3

    .line 169
    move-object/from16 v4, p0

    .line 170
    .line 171
    invoke-direct/range {v0 .. v5}, LH/Z0;-><init>(LH/Y0$a;JLH/Y0;Lkotlin/coroutines/Continuation;)V

    .line 172
    .line 173
    .line 174
    const/4 v2, 0x3

    .line 175
    const/4 v3, 0x0

    .line 176
    invoke-static {v9, v3, v3, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 177
    .line 178
    .line 179
    :goto_7
    move-object v0, v1

    .line 180
    goto :goto_8

    .line 181
    :cond_7
    move/from16 p2, v9

    .line 182
    .line 183
    move-wide/from16 v16, v10

    .line 184
    .line 185
    new-instance v0, LH/Y0$a;

    .line 186
    .line 187
    new-instance v1, LI/c;

    .line 188
    .line 189
    new-instance v5, LO1/l;

    .line 190
    .line 191
    invoke-direct {v5, v3, v4}, LO1/l;-><init>(J)V

    .line 192
    .line 193
    .line 194
    sget-object v9, LI/i1;->h:LI/T0;

    .line 195
    .line 196
    int-to-long v10, v2

    .line 197
    shl-long v18, v10, p2

    .line 198
    .line 199
    and-long/2addr v10, v12

    .line 200
    or-long v10, v18, v10

    .line 201
    .line 202
    new-instance v2, LO1/l;

    .line 203
    .line 204
    invoke-direct {v2, v10, v11}, LO1/l;-><init>(J)V

    .line 205
    .line 206
    .line 207
    const/16 v10, 0x8

    .line 208
    .line 209
    invoke-direct {v1, v5, v9, v2, v10}, LI/c;-><init>(Ljava/lang/Object;LI/S0;Ljava/lang/Object;I)V

    .line 210
    .line 211
    .line 212
    invoke-direct {v0, v1, v3, v4}, LH/Y0$a;-><init>(LI/c;J)V

    .line 213
    .line 214
    .line 215
    :goto_8
    invoke-virtual {v14, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    iget-object v0, v0, LH/Y0$a;->a:LI/c;

    .line 219
    .line 220
    invoke-virtual {v0}, LI/c;->d()Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    check-cast v0, LO1/l;

    .line 225
    .line 226
    iget-wide v0, v0, LO1/l;->a:J

    .line 227
    .line 228
    invoke-static {v6, v7, v0, v1}, LO1/b;->d(JJ)J

    .line 229
    .line 230
    .line 231
    move-result-wide v0

    .line 232
    :goto_9
    shr-long v2, v0, p2

    .line 233
    .line 234
    long-to-int v4, v2

    .line 235
    and-long/2addr v0, v12

    .line 236
    long-to-int v5, v0

    .line 237
    new-instance v0, LH/Y0$b;

    .line 238
    .line 239
    move-object/from16 v1, p0

    .line 240
    .line 241
    move-object/from16 v6, p1

    .line 242
    .line 243
    move-object v7, v8

    .line 244
    move-wide/from16 v2, v16

    .line 245
    .line 246
    invoke-direct/range {v0 .. v7}, LH/Y0$b;-><init>(LH/Y0;JIILm1/d0;Lm1/y0;)V

    .line 247
    .line 248
    .line 249
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 250
    .line 251
    move-object/from16 v6, p1

    .line 252
    .line 253
    invoke-interface {v6, v4, v5, v1, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    return-object v0
.end method

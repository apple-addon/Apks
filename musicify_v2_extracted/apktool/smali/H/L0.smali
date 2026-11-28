.class public final LH/L0;
.super LH/U0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/L0$a;
    }
.end annotation


# instance fields
.field public L:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">;"
        }
    .end annotation
.end field

.field public M:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/l;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public Q:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public T:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public U:LH/M0;

.field public V:LH/O0;

.field public W:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public X:LH/T0;

.field public Y:J

.field public Z:LO0/c;

.field public final a0:LH/L0$i;

.field public final b0:LH/L0$j;


# direct methods
.method public constructor <init>(LI/C0;LI/C0$a;LI/C0$a;LI/C0$a;LH/M0;LH/O0;Loi/a;LH/T0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "LH/m0;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/l;",
            "LI/p;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;",
            "LH/M0;",
            "LH/O0;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LH/T0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/L0;->L:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LH/L0;->M:LI/C0$a;

    .line 7
    .line 8
    iput-object p3, p0, LH/L0;->Q:LI/C0$a;

    .line 9
    .line 10
    iput-object p4, p0, LH/L0;->T:LI/C0$a;

    .line 11
    .line 12
    iput-object p5, p0, LH/L0;->U:LH/M0;

    .line 13
    .line 14
    iput-object p6, p0, LH/L0;->V:LH/O0;

    .line 15
    .line 16
    iput-object p7, p0, LH/L0;->W:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, LH/L0;->X:LH/T0;

    .line 19
    .line 20
    sget-wide p1, LH/W;->a:J

    .line 21
    .line 22
    iput-wide p1, p0, LH/L0;->Y:J

    .line 23
    .line 24
    const/16 p1, 0xf

    .line 25
    .line 26
    const/4 p2, 0x0

    .line 27
    invoke-static {p2, p2, p1}, LO1/b;->b(III)J

    .line 28
    .line 29
    .line 30
    new-instance p1, LH/L0$i;

    .line 31
    .line 32
    invoke-direct {p1, p0}, LH/L0$i;-><init>(LH/L0;)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, LH/L0;->a0:LH/L0$i;

    .line 36
    .line 37
    new-instance p1, LH/L0$j;

    .line 38
    .line 39
    invoke-direct {p1, p0}, LH/L0$j;-><init>(LH/L0;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LH/L0;->b0:LH/L0$j;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 2

    .line 1
    sget-wide v0, LH/W;->a:J

    .line 2
    .line 3
    iput-wide v0, p0, LH/L0;->Y:J

    .line 4
    .line 5
    return-void
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LH/L0;->L:LI/C0;

    .line 6
    .line 7
    iget-object v2, v2, LI/C0;->a:LI/b0;

    .line 8
    .line 9
    iget-object v2, v2, LI/b0;->b:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v2}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, v0, LH/L0;->L:LI/C0;

    .line 16
    .line 17
    iget-object v3, v3, LI/C0;->d:Lz0/C0;

    .line 18
    .line 19
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const/4 v4, 0x0

    .line 24
    if-ne v2, v3, :cond_0

    .line 25
    .line 26
    iput-object v4, v0, LH/L0;->Z:LO0/c;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v2, v0, LH/L0;->Z:LO0/c;

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v0}, LH/L0;->r2()LO0/c;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 40
    .line 41
    :cond_1
    iput-object v2, v0, LH/L0;->Z:LO0/c;

    .line 42
    .line 43
    :cond_2
    :goto_0
    invoke-interface {v1}, Lm1/v;->k0()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 48
    .line 49
    const-wide v5, 0xffffffffL

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    const/16 v7, 0x20

    .line 55
    .line 56
    if-eqz v2, :cond_3

    .line 57
    .line 58
    invoke-interface/range {p2 .. p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    iget v4, v2, Lm1/y0;->a:I

    .line 63
    .line 64
    iget v8, v2, Lm1/y0;->b:I

    .line 65
    .line 66
    int-to-long v9, v4

    .line 67
    shl-long/2addr v9, v7

    .line 68
    int-to-long v11, v8

    .line 69
    and-long/2addr v11, v5

    .line 70
    or-long v8, v9, v11

    .line 71
    .line 72
    iput-wide v8, v0, LH/L0;->Y:J

    .line 73
    .line 74
    shr-long v10, v8, v7

    .line 75
    .line 76
    long-to-int v0, v10

    .line 77
    and-long v4, v8, v5

    .line 78
    .line 79
    long-to-int v4, v4

    .line 80
    new-instance v5, LH/L0$b;

    .line 81
    .line 82
    invoke-direct {v5, v2}, LH/L0$b;-><init>(Lm1/y0;)V

    .line 83
    .line 84
    .line 85
    invoke-interface {v1, v0, v4, v3, v5}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    return-object v0

    .line 90
    :cond_3
    iget-object v2, v0, LH/L0;->W:Loi/a;

    .line 91
    .line 92
    invoke-interface {v2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    check-cast v2, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-eqz v2, :cond_a

    .line 103
    .line 104
    iget-object v2, v0, LH/L0;->X:LH/T0;

    .line 105
    .line 106
    invoke-interface {v2}, LH/T0;->a()LH/s0;

    .line 107
    .line 108
    .line 109
    move-result-object v14

    .line 110
    invoke-interface/range {p2 .. p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 111
    .line 112
    .line 113
    move-result-object v9

    .line 114
    iget v2, v9, Lm1/y0;->a:I

    .line 115
    .line 116
    iget v8, v9, Lm1/y0;->b:I

    .line 117
    .line 118
    int-to-long v10, v2

    .line 119
    shl-long/2addr v10, v7

    .line 120
    int-to-long v12, v8

    .line 121
    and-long/2addr v12, v5

    .line 122
    or-long/2addr v10, v12

    .line 123
    iget-wide v12, v0, LH/L0;->Y:J

    .line 124
    .line 125
    move-wide v15, v5

    .line 126
    sget-wide v4, LH/W;->a:J

    .line 127
    .line 128
    invoke-static {v12, v13, v4, v5}, LO1/l;->b(JJ)Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-nez v4, :cond_4

    .line 133
    .line 134
    iget-wide v4, v0, LH/L0;->Y:J

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_4
    move-wide v4, v10

    .line 138
    :goto_1
    iget-object v6, v0, LH/L0;->M:LI/C0$a;

    .line 139
    .line 140
    if-eqz v6, :cond_5

    .line 141
    .line 142
    new-instance v2, LH/L0$e;

    .line 143
    .line 144
    invoke-direct {v2, v0, v4, v5}, LH/L0$e;-><init>(LH/L0;J)V

    .line 145
    .line 146
    .line 147
    iget-object v8, v0, LH/L0;->a0:LH/L0$i;

    .line 148
    .line 149
    invoke-virtual {v6, v8, v2}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    goto :goto_2

    .line 154
    :cond_5
    const/4 v2, 0x0

    .line 155
    :goto_2
    if-eqz v2, :cond_6

    .line 156
    .line 157
    invoke-virtual {v2}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, LO1/l;

    .line 162
    .line 163
    iget-wide v10, v2, LO1/l;->a:J

    .line 164
    .line 165
    :cond_6
    move-wide/from16 v12, p3

    .line 166
    .line 167
    invoke-static {v12, v13, v10, v11}, LO1/b;->d(JJ)J

    .line 168
    .line 169
    .line 170
    move-result-wide v20

    .line 171
    iget-object v2, v0, LH/L0;->Q:LI/C0$a;

    .line 172
    .line 173
    const-wide/16 v10, 0x0

    .line 174
    .line 175
    if-eqz v2, :cond_7

    .line 176
    .line 177
    new-instance v6, LH/L0$g;

    .line 178
    .line 179
    invoke-direct {v6, v0, v4, v5}, LH/L0$g;-><init>(LH/L0;J)V

    .line 180
    .line 181
    .line 182
    sget-object v8, LH/L0$f;->a:LH/L0$f;

    .line 183
    .line 184
    invoke-virtual {v2, v8, v6}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 185
    .line 186
    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v2}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v2

    .line 192
    check-cast v2, LO1/j;

    .line 193
    .line 194
    iget-wide v12, v2, LO1/j;->a:J

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_7
    move-wide v12, v10

    .line 198
    :goto_3
    iget-object v2, v0, LH/L0;->T:LI/C0$a;

    .line 199
    .line 200
    if-eqz v2, :cond_8

    .line 201
    .line 202
    new-instance v6, LH/L0$h;

    .line 203
    .line 204
    invoke-direct {v6, v0, v4, v5}, LH/L0$h;-><init>(LH/L0;J)V

    .line 205
    .line 206
    .line 207
    iget-object v8, v0, LH/L0;->b0:LH/L0$j;

    .line 208
    .line 209
    invoke-virtual {v2, v8, v6}, LI/C0$a;->a(Loi/l;Loi/l;)LI/C0$a$a;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    invoke-virtual {v2}, LI/C0$a$a;->getValue()Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    check-cast v2, LO1/j;

    .line 218
    .line 219
    move v6, v7

    .line 220
    iget-wide v7, v2, LO1/j;->a:J

    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_8
    move v6, v7

    .line 224
    move-wide v7, v10

    .line 225
    :goto_4
    iget-object v0, v0, LH/L0;->Z:LO0/c;

    .line 226
    .line 227
    if-eqz v0, :cond_9

    .line 228
    .line 229
    sget-object v22, LO1/n;->Ltr:LO1/n;

    .line 230
    .line 231
    move-object/from16 v17, v0

    .line 232
    .line 233
    move-wide/from16 v18, v4

    .line 234
    .line 235
    invoke-interface/range {v17 .. v22}, LO0/c;->a(JJLO1/n;)J

    .line 236
    .line 237
    .line 238
    move-result-wide v10

    .line 239
    :cond_9
    invoke-static {v10, v11, v7, v8}, LO1/j;->d(JJ)J

    .line 240
    .line 241
    .line 242
    move-result-wide v10

    .line 243
    shr-long v4, v20, v6

    .line 244
    .line 245
    long-to-int v0, v4

    .line 246
    and-long v4, v20, v15

    .line 247
    .line 248
    long-to-int v2, v4

    .line 249
    new-instance v8, LH/L0$c;

    .line 250
    .line 251
    invoke-direct/range {v8 .. v14}, LH/L0$c;-><init>(Lm1/y0;JJLoi/l;)V

    .line 252
    .line 253
    .line 254
    invoke-interface {v1, v0, v2, v3, v8}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    return-object v0

    .line 259
    :cond_a
    move-wide/from16 v12, p3

    .line 260
    .line 261
    invoke-interface/range {p2 .. p4}, Lm1/Z;->z(J)Lm1/y0;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    iget v2, v0, Lm1/y0;->a:I

    .line 266
    .line 267
    iget v4, v0, Lm1/y0;->b:I

    .line 268
    .line 269
    new-instance v5, LH/L0$d;

    .line 270
    .line 271
    invoke-direct {v5, v0}, LH/L0$d;-><init>(Lm1/y0;)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v1, v2, v4, v3, v5}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    return-object v0
.end method

.method public final r2()LO0/c;
    .locals 3

    .line 1
    iget-object v0, p0, LH/L0;->L:LI/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, LI/C0;->e()LI/C0$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LH/m0;->PreEnter:LH/m0;

    .line 8
    .line 9
    sget-object v2, LH/m0;->Visible:LH/m0;

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, LI/C0$b;->d(Ljava/lang/Enum;Ljava/lang/Enum;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object v0, p0, LH/L0;->U:LH/M0;

    .line 18
    .line 19
    invoke-virtual {v0}, LH/M0;->a()LH/f1;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    iget-object v0, v0, LH/f1;->c:LH/X;

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    iget-object v0, v0, LH/X;->a:LO0/c;

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-object v0

    .line 33
    :cond_1
    :goto_0
    iget-object p0, p0, LH/L0;->V:LH/O0;

    .line 34
    .line 35
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 40
    .line 41
    if-eqz p0, :cond_5

    .line 42
    .line 43
    iget-object p0, p0, LH/X;->a:LO0/c;

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_2
    iget-object v0, p0, LH/L0;->V:LH/O0;

    .line 47
    .line 48
    invoke-virtual {v0}, LH/O0;->a()LH/f1;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v0, v0, LH/f1;->c:LH/X;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget-object v0, v0, LH/X;->a:LO0/c;

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    return-object v0

    .line 62
    :cond_4
    :goto_1
    iget-object p0, p0, LH/L0;->U:LH/M0;

    .line 63
    .line 64
    invoke-virtual {p0}, LH/M0;->a()LH/f1;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 69
    .line 70
    if-eqz p0, :cond_5

    .line 71
    .line 72
    iget-object p0, p0, LH/X;->a:LO0/c;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_5
    const/4 p0, 0x0

    .line 76
    return-object p0
.end method

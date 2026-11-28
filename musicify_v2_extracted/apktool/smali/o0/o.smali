.class public final Lo0/o;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/r;
.implements Lo1/G0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/o$a;
    }
.end annotation


# instance fields
.field public L:Lz1/c;

.field public M:Lz1/X;

.field public Q:LD1/f$a;

.field public T:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lz1/Q;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public U:I

.field public V:Z

.field public W:I

.field public X:I

.field public Y:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;"
        }
    .end annotation
.end field

.field public Z:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Ljava/util/List<",
            "LU0/d;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public a0:Lo0/i;

.field public b0:LV0/C;

.field public c0:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lo0/o$a;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public d0:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lm1/a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public e0:Lo0/e;

.field public f0:LI/E0;

.field public g0:Lo0/o$a;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    iput-object p1, p0, Lo0/o;->L:Lz1/c;

    .line 3
    iput-object p2, p0, Lo0/o;->M:Lz1/X;

    .line 4
    iput-object p3, p0, Lo0/o;->Q:LD1/f$a;

    .line 5
    iput-object p4, p0, Lo0/o;->T:Loi/l;

    .line 6
    iput p5, p0, Lo0/o;->U:I

    .line 7
    iput-boolean p6, p0, Lo0/o;->V:Z

    .line 8
    iput p7, p0, Lo0/o;->W:I

    .line 9
    iput p8, p0, Lo0/o;->X:I

    .line 10
    iput-object p9, p0, Lo0/o;->Y:Ljava/util/List;

    .line 11
    iput-object p10, p0, Lo0/o;->Z:Loi/l;

    .line 12
    iput-object p11, p0, Lo0/o;->a0:Lo0/i;

    .line 13
    iput-object p12, p0, Lo0/o;->b0:LV0/C;

    .line 14
    iput-object p13, p0, Lo0/o;->c0:Loi/l;

    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 7

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    iget-object v1, p0, Lo0/o;->f0:LI/E0;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    new-instance v1, LI/E0;

    .line 8
    .line 9
    invoke-direct {v1, p0, v0}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, Lo0/o;->f0:LI/E0;

    .line 13
    .line 14
    :cond_0
    iget-object v2, p0, Lo0/o;->L:Lz1/c;

    .line 15
    .line 16
    sget-object v3, Lw1/H;->a:[Lvi/l;

    .line 17
    .line 18
    sget-object v3, Lw1/D;->B:Lw1/K;

    .line 19
    .line 20
    invoke-static {v2}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {p1, v3, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object v2, p0, Lo0/o;->g0:Lo0/o$a;

    .line 28
    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget-object v3, v2, Lo0/o$a;->b:Lz1/c;

    .line 32
    .line 33
    sget-object v4, Lw1/D;->C:Lw1/K;

    .line 34
    .line 35
    sget-object v5, Lw1/H;->a:[Lvi/l;

    .line 36
    .line 37
    const/16 v6, 0x10

    .line 38
    .line 39
    aget-object v6, v5, v6

    .line 40
    .line 41
    invoke-interface {p1, v4, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-boolean v2, v2, Lo0/o$a;->c:Z

    .line 45
    .line 46
    sget-object v3, Lw1/D;->D:Lw1/K;

    .line 47
    .line 48
    const/16 v4, 0x11

    .line 49
    .line 50
    aget-object v4, v5, v4

    .line 51
    .line 52
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-interface {p1, v3, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    new-instance v2, LC9/k;

    .line 60
    .line 61
    const/16 v3, 0xd

    .line 62
    .line 63
    invoke-direct {v2, p0, v3}, LC9/k;-><init>(Ljava/lang/Object;I)V

    .line 64
    .line 65
    .line 66
    sget-object v3, Lw1/p;->l:Lw1/K;

    .line 67
    .line 68
    new-instance v4, Lw1/a;

    .line 69
    .line 70
    const/4 v5, 0x0

    .line 71
    invoke-direct {v4, v5, v2}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 72
    .line 73
    .line 74
    invoke-interface {p1, v3, v4}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    new-instance v2, LSb/K1;

    .line 78
    .line 79
    const/16 v3, 0xb

    .line 80
    .line 81
    invoke-direct {v2, p0, v3}, LSb/K1;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    sget-object v3, Lw1/p;->m:Lw1/K;

    .line 85
    .line 86
    new-instance v4, Lw1/a;

    .line 87
    .line 88
    invoke-direct {v4, v5, v2}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {p1, v3, v4}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance v2, LK/L0;

    .line 95
    .line 96
    invoke-direct {v2, p0, v0}, LK/L0;-><init>(Ljava/lang/Object;I)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lw1/p;->n:Lw1/K;

    .line 100
    .line 101
    new-instance v0, Lw1/a;

    .line 102
    .line 103
    invoke-direct {v0, v5, v2}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 104
    .line 105
    .line 106
    invoke-interface {p1, p0, v0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1, v1}, Lw1/H;->b(Lw1/L;Loi/l;)V

    .line 110
    .line 111
    .line 112
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lo0/e;->e(LO1/n;)Lz1/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lz1/t;->c()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Lb0/l1;->a(F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LO0/i$c;->H:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto/16 :goto_f

    .line 8
    .line 9
    :cond_0
    iget-object v1, v0, Lo0/o;->a0:Lo0/i;

    .line 10
    .line 11
    move-object/from16 v2, p1

    .line 12
    .line 13
    iget-object v9, v2, Lo1/H;->a:LX0/a;

    .line 14
    .line 15
    const/4 v10, 0x3

    .line 16
    const-wide v11, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    const/16 v13, 0x20

    .line 22
    .line 23
    const/4 v14, 0x0

    .line 24
    if-eqz v1, :cond_b

    .line 25
    .line 26
    iget-object v3, v1, Lo0/i;->b:Lp0/Z;

    .line 27
    .line 28
    invoke-interface {v3}, Lp0/Z;->d()LF/q;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    iget-wide v4, v1, Lo0/i;->a:J

    .line 33
    .line 34
    invoke-virtual {v3, v4, v5}, LF/q;->b(J)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lp0/D;

    .line 39
    .line 40
    if-nez v3, :cond_1

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    iget-object v4, v3, Lp0/D;->b:Lp0/D$a;

    .line 44
    .line 45
    iget-object v5, v3, Lp0/D;->a:Lp0/D$a;

    .line 46
    .line 47
    iget-boolean v3, v3, Lp0/D;->c:Z

    .line 48
    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    iget v6, v5, Lp0/D$a;->b:I

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget v6, v4, Lp0/D$a;->b:I

    .line 55
    .line 56
    :goto_0
    if-nez v3, :cond_3

    .line 57
    .line 58
    iget v3, v4, Lp0/D$a;->b:I

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    iget v3, v5, Lp0/D$a;->b:I

    .line 62
    .line 63
    :goto_1
    if-ne v6, v3, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    if-lez v6, :cond_5

    .line 67
    .line 68
    move v6, v14

    .line 69
    :cond_5
    if-lez v3, :cond_6

    .line 70
    .line 71
    move v3, v14

    .line 72
    :cond_6
    iget-object v4, v1, Lo0/i;->d:Lo0/m;

    .line 73
    .line 74
    iget-object v4, v4, Lo0/m;->b:Lz1/Q;

    .line 75
    .line 76
    if-eqz v4, :cond_7

    .line 77
    .line 78
    invoke-virtual {v4, v6, v3}, Lz1/Q;->j(II)LV0/k;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    goto :goto_2

    .line 83
    :cond_7
    const/4 v3, 0x0

    .line 84
    :goto_2
    if-nez v3, :cond_8

    .line 85
    .line 86
    :goto_3
    goto/16 :goto_6

    .line 87
    .line 88
    :cond_8
    iget-object v4, v1, Lo0/i;->d:Lo0/m;

    .line 89
    .line 90
    iget-object v4, v4, Lo0/m;->b:Lz1/Q;

    .line 91
    .line 92
    if-eqz v4, :cond_a

    .line 93
    .line 94
    iget-object v5, v4, Lz1/Q;->a:Lz1/P;

    .line 95
    .line 96
    iget v5, v5, Lz1/P;->f:I

    .line 97
    .line 98
    if-ne v5, v10, :cond_9

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_9
    invoke-virtual {v4}, Lz1/Q;->d()Z

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    if-eqz v4, :cond_a

    .line 106
    .line 107
    invoke-interface {v9}, LX0/e;->c()J

    .line 108
    .line 109
    .line 110
    move-result-wide v4

    .line 111
    shr-long/2addr v4, v13

    .line 112
    long-to-int v4, v4

    .line 113
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v18

    .line 117
    invoke-interface {v9}, LX0/e;->c()J

    .line 118
    .line 119
    .line 120
    move-result-wide v4

    .line 121
    and-long/2addr v4, v11

    .line 122
    long-to-int v4, v4

    .line 123
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 124
    .line 125
    .line 126
    move-result v19

    .line 127
    iget-object v4, v9, LX0/a;->b:LX0/a$b;

    .line 128
    .line 129
    invoke-virtual {v4}, LX0/a$b;->d()J

    .line 130
    .line 131
    .line 132
    move-result-wide v5

    .line 133
    invoke-virtual {v4}, LX0/a$b;->a()LV0/x;

    .line 134
    .line 135
    .line 136
    move-result-object v7

    .line 137
    invoke-interface {v7}, LV0/x;->save()V

    .line 138
    .line 139
    .line 140
    :try_start_0
    iget-object v15, v4, LX0/a$b;->a:LX0/b;

    .line 141
    .line 142
    const/16 v20, 0x1

    .line 143
    .line 144
    const/16 v16, 0x0

    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    invoke-virtual/range {v15 .. v20}, LX0/b;->g(FFFFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 149
    .line 150
    .line 151
    move-wide v7, v5

    .line 152
    move-object v6, v4

    .line 153
    :try_start_1
    iget-wide v4, v1, Lo0/i;->c:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 154
    .line 155
    move-object v1, v6

    .line 156
    const/4 v6, 0x0

    .line 157
    move-wide v15, v7

    .line 158
    const/4 v7, 0x0

    .line 159
    const/16 v8, 0x3c

    .line 160
    .line 161
    move-wide/from16 v21, v15

    .line 162
    .line 163
    move-wide v15, v11

    .line 164
    move-wide/from16 v11, v21

    .line 165
    .line 166
    :try_start_2
    invoke-static/range {v2 .. v8}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 167
    .line 168
    .line 169
    invoke-static {v1, v11, v12}, LH/a;->i(LX0/a$b;J)V

    .line 170
    .line 171
    .line 172
    goto :goto_7

    .line 173
    :catchall_0
    move-exception v0

    .line 174
    goto :goto_4

    .line 175
    :catchall_1
    move-exception v0

    .line 176
    move-object v1, v6

    .line 177
    move-wide v11, v7

    .line 178
    goto :goto_4

    .line 179
    :catchall_2
    move-exception v0

    .line 180
    move-object v1, v4

    .line 181
    move-wide v11, v5

    .line 182
    :goto_4
    invoke-static {v1, v11, v12}, LH/a;->i(LX0/a$b;J)V

    .line 183
    .line 184
    .line 185
    throw v0

    .line 186
    :cond_a
    :goto_5
    move-wide v15, v11

    .line 187
    const/4 v7, 0x0

    .line 188
    const/16 v8, 0x3c

    .line 189
    .line 190
    iget-wide v4, v1, Lo0/i;->c:J

    .line 191
    .line 192
    const/4 v6, 0x0

    .line 193
    move-object/from16 v2, p1

    .line 194
    .line 195
    invoke-static/range {v2 .. v8}, LX0/e;->g0(LX0/e;LV0/X;JFLX0/f;I)V

    .line 196
    .line 197
    .line 198
    goto :goto_7

    .line 199
    :cond_b
    :goto_6
    move-wide v15, v11

    .line 200
    :goto_7
    iget-object v1, v9, LX0/a;->b:LX0/a$b;

    .line 201
    .line 202
    invoke-virtual {v1}, LX0/a$b;->a()LV0/x;

    .line 203
    .line 204
    .line 205
    move-result-object v3

    .line 206
    invoke-virtual/range {p0 .. p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    iget-object v2, v1, Lo0/e;->n:Lz1/Q;

    .line 211
    .line 212
    if-eqz v2, :cond_1d

    .line 213
    .line 214
    invoke-virtual {v2}, Lz1/Q;->d()Z

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    const/4 v9, 0x1

    .line 219
    if-eqz v1, :cond_d

    .line 220
    .line 221
    iget v1, v0, Lo0/o;->U:I

    .line 222
    .line 223
    if-ne v1, v10, :cond_c

    .line 224
    .line 225
    goto :goto_8

    .line 226
    :cond_c
    move v1, v9

    .line 227
    goto :goto_9

    .line 228
    :cond_d
    :goto_8
    move v1, v14

    .line 229
    :goto_9
    if-eqz v1, :cond_e

    .line 230
    .line 231
    iget-wide v4, v2, Lz1/Q;->c:J

    .line 232
    .line 233
    shr-long v6, v4, v13

    .line 234
    .line 235
    long-to-int v6, v6

    .line 236
    int-to-float v6, v6

    .line 237
    and-long/2addr v4, v15

    .line 238
    long-to-int v4, v4

    .line 239
    int-to-float v4, v4

    .line 240
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    int-to-long v5, v5

    .line 245
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    int-to-long v7, v4

    .line 250
    shl-long v4, v5, v13

    .line 251
    .line 252
    and-long v6, v7, v15

    .line 253
    .line 254
    or-long/2addr v4, v6

    .line 255
    const-wide/16 v6, 0x0

    .line 256
    .line 257
    invoke-static {v6, v7, v4, v5}, LL0/a;->e(JJ)LU0/d;

    .line 258
    .line 259
    .line 260
    move-result-object v4

    .line 261
    invoke-interface {v3}, LV0/x;->save()V

    .line 262
    .line 263
    .line 264
    invoke-interface {v3, v4}, LV0/x;->r(LU0/d;)V

    .line 265
    .line 266
    .line 267
    :cond_e
    :try_start_3
    iget-object v4, v0, Lo0/o;->M:Lz1/X;

    .line 268
    .line 269
    iget-object v4, v4, Lz1/X;->a:Lz1/L;

    .line 270
    .line 271
    iget-object v5, v4, Lz1/L;->m:LK1/i;

    .line 272
    .line 273
    if-nez v5, :cond_f

    .line 274
    .line 275
    sget-object v5, LK1/i;->b:LK1/i;

    .line 276
    .line 277
    :cond_f
    move-object v7, v5

    .line 278
    iget-object v5, v4, Lz1/L;->n:LV0/e0;

    .line 279
    .line 280
    if-nez v5, :cond_10

    .line 281
    .line 282
    sget-object v5, LV0/e0;->d:LV0/e0;

    .line 283
    .line 284
    :cond_10
    move-object v6, v5

    .line 285
    iget-object v5, v4, Lz1/L;->p:LX0/f;

    .line 286
    .line 287
    if-nez v5, :cond_11

    .line 288
    .line 289
    sget-object v5, LX0/i;->a:LX0/i;

    .line 290
    .line 291
    :cond_11
    move-object v8, v5

    .line 292
    goto :goto_a

    .line 293
    :catchall_3
    move-exception v0

    .line 294
    goto/16 :goto_11

    .line 295
    .line 296
    :goto_a
    iget-object v4, v4, Lz1/L;->a:LK1/k;

    .line 297
    .line 298
    invoke-interface {v4}, LK1/k;->d()LV0/v;

    .line 299
    .line 300
    .line 301
    move-result-object v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 302
    iget-object v2, v2, Lz1/Q;->b:Lz1/s;

    .line 303
    .line 304
    if-eqz v4, :cond_12

    .line 305
    .line 306
    :try_start_4
    iget-object v5, v0, Lo0/o;->M:Lz1/X;

    .line 307
    .line 308
    iget-object v5, v5, Lz1/X;->a:Lz1/L;

    .line 309
    .line 310
    iget-object v5, v5, Lz1/L;->a:LK1/k;

    .line 311
    .line 312
    invoke-interface {v5}, LK1/k;->getAlpha()F

    .line 313
    .line 314
    .line 315
    move-result v5

    .line 316
    invoke-static/range {v2 .. v8}, Lz1/s;->j(Lz1/s;LV0/x;LV0/v;FLV0/e0;LK1/i;LX0/f;)V

    .line 317
    .line 318
    .line 319
    goto :goto_d

    .line 320
    :cond_12
    iget-object v4, v0, Lo0/o;->b0:LV0/C;

    .line 321
    .line 322
    if-eqz v4, :cond_13

    .line 323
    .line 324
    invoke-interface {v4}, LV0/C;->a()J

    .line 325
    .line 326
    .line 327
    move-result-wide v4

    .line 328
    goto :goto_b

    .line 329
    :cond_13
    sget-wide v4, LV0/y;->i:J

    .line 330
    .line 331
    :goto_b
    const-wide/16 v10, 0x10

    .line 332
    .line 333
    cmp-long v12, v4, v10

    .line 334
    .line 335
    if-eqz v12, :cond_14

    .line 336
    .line 337
    goto :goto_c

    .line 338
    :cond_14
    iget-object v4, v0, Lo0/o;->M:Lz1/X;

    .line 339
    .line 340
    invoke-virtual {v4}, Lz1/X;->b()J

    .line 341
    .line 342
    .line 343
    move-result-wide v4

    .line 344
    cmp-long v4, v4, v10

    .line 345
    .line 346
    if-eqz v4, :cond_15

    .line 347
    .line 348
    iget-object v4, v0, Lo0/o;->M:Lz1/X;

    .line 349
    .line 350
    invoke-virtual {v4}, Lz1/X;->b()J

    .line 351
    .line 352
    .line 353
    move-result-wide v4

    .line 354
    goto :goto_c

    .line 355
    :cond_15
    sget-wide v4, LV0/y;->b:J

    .line 356
    .line 357
    :goto_c
    invoke-static/range {v2 .. v8}, Lz1/s;->i(Lz1/s;LV0/x;JLV0/e0;LK1/i;LX0/f;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 358
    .line 359
    .line 360
    :goto_d
    if-eqz v1, :cond_16

    .line 361
    .line 362
    invoke-interface {v3}, LV0/x;->g()V

    .line 363
    .line 364
    .line 365
    :cond_16
    iget-object v1, v0, Lo0/o;->g0:Lo0/o$a;

    .line 366
    .line 367
    if-eqz v1, :cond_17

    .line 368
    .line 369
    iget-boolean v1, v1, Lo0/o$a;->c:Z

    .line 370
    .line 371
    if-ne v1, v9, :cond_17

    .line 372
    .line 373
    move v1, v14

    .line 374
    goto :goto_e

    .line 375
    :cond_17
    iget-object v1, v0, Lo0/o;->L:Lz1/c;

    .line 376
    .line 377
    invoke-static {v1}, LD1/c;->o(Lz1/c;)Z

    .line 378
    .line 379
    .line 380
    move-result v1

    .line 381
    :goto_e
    if-nez v1, :cond_1b

    .line 382
    .line 383
    iget-object v0, v0, Lo0/o;->Y:Ljava/util/List;

    .line 384
    .line 385
    check-cast v0, Ljava/util/Collection;

    .line 386
    .line 387
    if-eqz v0, :cond_18

    .line 388
    .line 389
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-eqz v0, :cond_19

    .line 394
    .line 395
    :cond_18
    move v14, v9

    .line 396
    :cond_19
    if-nez v14, :cond_1a

    .line 397
    .line 398
    goto :goto_10

    .line 399
    :cond_1a
    :goto_f
    return-void

    .line 400
    :cond_1b
    :goto_10
    invoke-virtual/range {p1 .. p1}, Lo1/H;->Z1()V

    .line 401
    .line 402
    .line 403
    return-void

    .line 404
    :goto_11
    if-eqz v1, :cond_1c

    .line 405
    .line 406
    invoke-interface {v3}, LV0/x;->g()V

    .line 407
    .line 408
    .line 409
    :cond_1c
    throw v0

    .line 410
    :cond_1d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 411
    .line 412
    new-instance v2, Ljava/lang/StringBuilder;

    .line 413
    .line 414
    const-string v3, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "

    .line 415
    .line 416
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 420
    .line 421
    .line 422
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v1

    .line 426
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 427
    .line 428
    .line 429
    throw v0
.end method

.method public final k(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p3, p1}, Lo0/e;->a(ILO1/n;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final n(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p3, p1}, Lo0/e;->a(ILO1/n;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 4

    .line 1
    const-string v0, "TextAnnotatedStringNode:measure"

    .line 2
    .line 3
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, p3, p4, v1}, Lo0/e;->c(JLO1/n;)Z

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    iget-object p4, v0, Lo0/e;->n:Lz1/Q;

    .line 19
    .line 20
    if-eqz p4, :cond_6

    .line 21
    .line 22
    iget-object v0, p4, Lz1/Q;->b:Lz1/s;

    .line 23
    .line 24
    iget-object v0, v0, Lz1/s;->a:Lz1/t;

    .line 25
    .line 26
    invoke-virtual {v0}, Lz1/t;->a()Z

    .line 27
    .line 28
    .line 29
    if-eqz p3, :cond_4

    .line 30
    .line 31
    const/4 p3, 0x2

    .line 32
    invoke-static {p0, p3}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Lo1/d0;->C1()V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lo0/o;->T:Loi/l;

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    invoke-interface {v0, p4}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    :cond_0
    iget-object v0, p0, Lo0/o;->a0:Lo0/i;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v1, v0, Lo0/i;->d:Lo0/m;

    .line 51
    .line 52
    iget-object v1, v1, Lo0/m;->b:Lz1/Q;

    .line 53
    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    iget-object v1, v1, Lz1/Q;->a:Lz1/P;

    .line 57
    .line 58
    iget-object v1, v1, Lz1/P;->a:Lz1/c;

    .line 59
    .line 60
    iget-object v2, p4, Lz1/Q;->a:Lz1/P;

    .line 61
    .line 62
    iget-object v2, v2, Lz1/P;->a:Lz1/c;

    .line 63
    .line 64
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-nez v1, :cond_1

    .line 69
    .line 70
    iget-object v1, v0, Lo0/i;->b:Lp0/Z;

    .line 71
    .line 72
    invoke-interface {v1}, Lp0/Z;->c()V

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object v1, v0, Lo0/i;->d:Lo0/m;

    .line 76
    .line 77
    const/4 v2, 0x1

    .line 78
    const/4 v3, 0x0

    .line 79
    invoke-static {v1, v3, p4, v2}, Lo0/m;->a(Lo0/m;Lo1/d0;Lz1/Q;I)Lo0/m;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    iput-object v1, v0, Lo0/i;->d:Lo0/m;

    .line 84
    .line 85
    :cond_2
    iget-object v0, p0, Lo0/o;->d0:Ljava/util/Map;

    .line 86
    .line 87
    if-nez v0, :cond_3

    .line 88
    .line 89
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 90
    .line 91
    invoke-direct {v0, p3}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 92
    .line 93
    .line 94
    :cond_3
    sget-object p3, Lm1/b;->a:Lm1/o;

    .line 95
    .line 96
    iget v1, p4, Lz1/Q;->d:F

    .line 97
    .line 98
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-interface {v0, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    sget-object p3, Lm1/b;->b:Lm1/o;

    .line 110
    .line 111
    iget v1, p4, Lz1/Q;->e:F

    .line 112
    .line 113
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 114
    .line 115
    .line 116
    move-result v1

    .line 117
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    invoke-interface {v0, p3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    iput-object v0, p0, Lo0/o;->d0:Ljava/util/Map;

    .line 125
    .line 126
    :cond_4
    iget-object p3, p0, Lo0/o;->Z:Loi/l;

    .line 127
    .line 128
    if-eqz p3, :cond_5

    .line 129
    .line 130
    iget-object v0, p4, Lz1/Q;->f:Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-interface {p3, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    .line 134
    .line 135
    :cond_5
    const/16 p3, 0x20

    .line 136
    .line 137
    iget-wide v0, p4, Lz1/Q;->c:J

    .line 138
    .line 139
    shr-long p3, v0, p3

    .line 140
    .line 141
    long-to-int p3, p3

    .line 142
    const-wide v2, 0xffffffffL

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    and-long/2addr v0, v2

    .line 148
    long-to-int p4, v0

    .line 149
    :try_start_1
    invoke-static {p3, p3, p4, p4}, LO1/a$a;->b(IIII)J

    .line 150
    .line 151
    .line 152
    move-result-wide v0

    .line 153
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 154
    .line 155
    .line 156
    move-result-object p2

    .line 157
    iget-object p0, p0, Lo0/o;->d0:Ljava/util/Map;

    .line 158
    .line 159
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    new-instance v0, LSb/w;

    .line 163
    .line 164
    const/4 v1, 0x5

    .line 165
    invoke-direct {v0, p2, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 166
    .line 167
    .line 168
    invoke-interface {p1, p3, p4, p0, v0}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 169
    .line 170
    .line 171
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 172
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 173
    .line 174
    .line 175
    return-object p0

    .line 176
    :cond_6
    :try_start_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 177
    .line 178
    new-instance p1, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    const-string p2, "Internal Error: MultiParagraphLayoutCache could not provide TextLayoutResult during the draw phase. Please report this bug on the official Issue Tracker with the following diagnostic information: "

    .line 181
    .line 182
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 196
    :catchall_0
    move-exception p0

    .line 197
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 198
    .line 199
    .line 200
    throw p0
.end method

.method public final r2(ZZZZ)V
    .locals 13

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    if-eqz p4, :cond_2

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0}, Lo0/o;->s2()Lo0/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lo0/o;->L:Lz1/c;

    .line 12
    .line 13
    iget-object v2, p0, Lo0/o;->M:Lz1/X;

    .line 14
    .line 15
    iget-object v3, p0, Lo0/o;->Q:LD1/f$a;

    .line 16
    .line 17
    iget v4, p0, Lo0/o;->U:I

    .line 18
    .line 19
    iget-boolean v5, p0, Lo0/o;->V:Z

    .line 20
    .line 21
    iget v6, p0, Lo0/o;->W:I

    .line 22
    .line 23
    iget v7, p0, Lo0/o;->X:I

    .line 24
    .line 25
    iget-object v8, p0, Lo0/o;->Y:Ljava/util/List;

    .line 26
    .line 27
    iput-object v1, v0, Lo0/e;->a:Lz1/c;

    .line 28
    .line 29
    iget-object v1, v0, Lo0/e;->k:Lz1/X;

    .line 30
    .line 31
    invoke-virtual {v2, v1}, Lz1/X;->c(Lz1/X;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iput-object v2, v0, Lo0/e;->k:Lz1/X;

    .line 36
    .line 37
    const/4 v2, -0x1

    .line 38
    const/4 v9, 0x0

    .line 39
    const/4 v10, 0x2

    .line 40
    if-nez v1, :cond_1

    .line 41
    .line 42
    iget-wide v11, v0, Lo0/e;->q:J

    .line 43
    .line 44
    shl-long/2addr v11, v10

    .line 45
    iput-wide v11, v0, Lo0/e;->q:J

    .line 46
    .line 47
    iput-object v9, v0, Lo0/e;->l:Lz1/t;

    .line 48
    .line 49
    iput-object v9, v0, Lo0/e;->n:Lz1/Q;

    .line 50
    .line 51
    iput v2, v0, Lo0/e;->p:I

    .line 52
    .line 53
    iput v2, v0, Lo0/e;->o:I

    .line 54
    .line 55
    :cond_1
    iput-object v3, v0, Lo0/e;->b:LD1/f$a;

    .line 56
    .line 57
    iput v4, v0, Lo0/e;->c:I

    .line 58
    .line 59
    iput-boolean v5, v0, Lo0/e;->d:Z

    .line 60
    .line 61
    iput v6, v0, Lo0/e;->e:I

    .line 62
    .line 63
    iput v7, v0, Lo0/e;->f:I

    .line 64
    .line 65
    iput-object v8, v0, Lo0/e;->g:Ljava/util/List;

    .line 66
    .line 67
    iget-wide v3, v0, Lo0/e;->q:J

    .line 68
    .line 69
    shl-long/2addr v3, v10

    .line 70
    const-wide/16 v5, 0x2

    .line 71
    .line 72
    or-long/2addr v3, v5

    .line 73
    iput-wide v3, v0, Lo0/e;->q:J

    .line 74
    .line 75
    iput-object v9, v0, Lo0/e;->l:Lz1/t;

    .line 76
    .line 77
    iput-object v9, v0, Lo0/e;->n:Lz1/Q;

    .line 78
    .line 79
    iput v2, v0, Lo0/e;->p:I

    .line 80
    .line 81
    iput v2, v0, Lo0/e;->o:I

    .line 82
    .line 83
    :cond_2
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 84
    .line 85
    if-nez v0, :cond_3

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    if-nez p2, :cond_4

    .line 89
    .line 90
    if-eqz p1, :cond_5

    .line 91
    .line 92
    iget-object v0, p0, Lo0/o;->f0:LI/E0;

    .line 93
    .line 94
    if-eqz v0, :cond_5

    .line 95
    .line 96
    :cond_4
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Lo1/E;->Q()V

    .line 101
    .line 102
    .line 103
    :cond_5
    if-nez p2, :cond_6

    .line 104
    .line 105
    if-nez p3, :cond_6

    .line 106
    .line 107
    if-eqz p4, :cond_7

    .line 108
    .line 109
    :cond_6
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    invoke-virtual {p2}, Lo1/E;->P()V

    .line 114
    .line 115
    .line 116
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 117
    .line 118
    .line 119
    :cond_7
    if-eqz p1, :cond_8

    .line 120
    .line 121
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 122
    .line 123
    .line 124
    :cond_8
    :goto_0
    return-void
.end method

.method public final s(Lo1/L;Lm1/u;I)I
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lo0/o;->t2(LO1/c;)Lo0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p1}, Lm1/v;->getLayoutDirection()LO1/n;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lo0/e;->e(LO1/n;)Lz1/t;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lz1/t;->b()F

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    invoke-static {p0}, Lb0/l1;->a(F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final s2()Lo0/e;
    .locals 10

    .line 1
    iget-object v0, p0, Lo0/o;->e0:Lo0/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lo0/e;

    .line 6
    .line 7
    iget-object v2, p0, Lo0/o;->L:Lz1/c;

    .line 8
    .line 9
    iget-object v3, p0, Lo0/o;->M:Lz1/X;

    .line 10
    .line 11
    iget-object v4, p0, Lo0/o;->Q:LD1/f$a;

    .line 12
    .line 13
    iget v5, p0, Lo0/o;->U:I

    .line 14
    .line 15
    iget-boolean v6, p0, Lo0/o;->V:Z

    .line 16
    .line 17
    iget v7, p0, Lo0/o;->W:I

    .line 18
    .line 19
    iget v8, p0, Lo0/o;->X:I

    .line 20
    .line 21
    iget-object v9, p0, Lo0/o;->Y:Ljava/util/List;

    .line 22
    .line 23
    invoke-direct/range {v1 .. v9}, Lo0/e;-><init>(Lz1/c;Lz1/X;LD1/f$a;IZIILjava/util/List;)V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, Lo0/o;->e0:Lo0/e;

    .line 27
    .line 28
    :cond_0
    iget-object p0, p0, Lo0/o;->e0:Lo0/e;

    .line 29
    .line 30
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-object p0
.end method

.method public final t2(LO1/c;)Lo0/e;
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/o;->g0:Lo0/o$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, v0, Lo0/o$a;->c:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-object v0, v0, Lo0/o$a;->d:Lo0/e;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lo0/e;->d(LO1/c;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lo0/o;->s2()Lo0/e;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p1}, Lo0/e;->d(LO1/c;)V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public final u2(Loi/l;Loi/l;Lo0/i;Loi/l;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lz1/Q;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Ljava/util/List<",
            "LU0/d;",
            ">;",
            "Lkotlin/Unit;",
            ">;",
            "Lo0/i;",
            "Loi/l<",
            "-",
            "Lo0/o$a;",
            "Lkotlin/Unit;",
            ">;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo0/o;->T:Loi/l;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lo0/o;->T:Loi/l;

    .line 7
    .line 8
    move p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    iget-object v0, p0, Lo0/o;->Z:Loi/l;

    .line 12
    .line 13
    if-eq v0, p2, :cond_1

    .line 14
    .line 15
    iput-object p2, p0, Lo0/o;->Z:Loi/l;

    .line 16
    .line 17
    move p1, v1

    .line 18
    :cond_1
    iget-object p2, p0, Lo0/o;->a0:Lo0/i;

    .line 19
    .line 20
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-nez p2, :cond_2

    .line 25
    .line 26
    iput-object p3, p0, Lo0/o;->a0:Lo0/i;

    .line 27
    .line 28
    move p1, v1

    .line 29
    :cond_2
    iget-object p2, p0, Lo0/o;->c0:Loi/l;

    .line 30
    .line 31
    if-eq p2, p4, :cond_3

    .line 32
    .line 33
    iput-object p4, p0, Lo0/o;->c0:Loi/l;

    .line 34
    .line 35
    return v1

    .line 36
    :cond_3
    return p1
.end method

.method public final v2(Lz1/X;Ljava/util/List;IIZLD1/f$a;I)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/o;->M:Lz1/X;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lz1/X;->c(Lz1/X;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    xor-int/2addr v0, v1

    .line 9
    iput-object p1, p0, Lo0/o;->M:Lz1/X;

    .line 10
    .line 11
    iget-object p1, p0, Lo0/o;->Y:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    iput-object p2, p0, Lo0/o;->Y:Ljava/util/List;

    .line 20
    .line 21
    move v0, v1

    .line 22
    :cond_0
    iget p1, p0, Lo0/o;->X:I

    .line 23
    .line 24
    if-eq p1, p3, :cond_1

    .line 25
    .line 26
    iput p3, p0, Lo0/o;->X:I

    .line 27
    .line 28
    move v0, v1

    .line 29
    :cond_1
    iget p1, p0, Lo0/o;->W:I

    .line 30
    .line 31
    if-eq p1, p4, :cond_2

    .line 32
    .line 33
    iput p4, p0, Lo0/o;->W:I

    .line 34
    .line 35
    move v0, v1

    .line 36
    :cond_2
    iget-boolean p1, p0, Lo0/o;->V:Z

    .line 37
    .line 38
    if-eq p1, p5, :cond_3

    .line 39
    .line 40
    iput-boolean p5, p0, Lo0/o;->V:Z

    .line 41
    .line 42
    move v0, v1

    .line 43
    :cond_3
    iget-object p1, p0, Lo0/o;->Q:LD1/f$a;

    .line 44
    .line 45
    invoke-static {p1, p6}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_4

    .line 50
    .line 51
    iput-object p6, p0, Lo0/o;->Q:LD1/f$a;

    .line 52
    .line 53
    move v0, v1

    .line 54
    :cond_4
    iget p1, p0, Lo0/o;->U:I

    .line 55
    .line 56
    if-ne p1, p7, :cond_5

    .line 57
    .line 58
    move v1, v0

    .line 59
    goto :goto_0

    .line 60
    :cond_5
    iput p7, p0, Lo0/o;->U:I

    .line 61
    .line 62
    :goto_0
    return v1
.end method

.method public final w2(Lz1/c;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lo0/o;->L:Lz1/c;

    .line 2
    .line 3
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lo0/o;->L:Lz1/c;

    .line 12
    .line 13
    iget-object v1, v1, Lz1/c;->a:Ljava/util/List;

    .line 14
    .line 15
    iget-object v2, p1, Lz1/c;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 29
    :goto_1
    if-eqz v1, :cond_2

    .line 30
    .line 31
    iput-object p1, p0, Lo0/o;->L:Lz1/c;

    .line 32
    .line 33
    :cond_2
    if-nez v0, :cond_3

    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    iput-object p1, p0, Lo0/o;->g0:Lo0/o$a;

    .line 37
    .line 38
    :cond_3
    return v1
.end method

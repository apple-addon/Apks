.class public final Lp0/p0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final A:Lp0/p0$b;

.field public final B:Lp0/p0$a;

.field public C:Z

.field public final a:Lb0/Z1;

.field public b:LE1/B;

.field public c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LE1/L;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public d:Lb0/U0;

.field public final e:Lz0/C0;

.field public f:LE1/Z;

.field public g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lp1/l0;

.field public i:LNj/G;

.field public j:Lp0/s;

.field public k:Lp1/e1;

.field public l:Ld1/a;

.field public m:LT0/A;

.field public final n:Lz0/C0;

.field public final o:Lz0/C0;

.field public p:J

.field public q:Lz1/W;

.field public r:J

.field public final s:Lz0/C0;

.field public final t:Lz0/C0;

.field public u:I

.field public v:LE1/L;

.field public w:Lp0/d0;

.field public x:Lz1/W;

.field public final y:Lz0/C0;

.field public final z:Lh0/q;


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lp0/p0;-><init>(Lb0/Z1;)V

    return-void
.end method

.method public constructor <init>(Lb0/Z1;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp0/p0;->a:Lb0/Z1;

    .line 3
    sget-object p1, Lb0/b2;->a:Lb0/a2;

    .line 4
    iput-object p1, p0, Lp0/p0;->b:LE1/B;

    .line 5
    new-instance p1, LSa/C;

    const/4 v0, 0x7

    invoke-direct {p1, v0}, LSa/C;-><init>(I)V

    iput-object p1, p0, Lp0/p0;->c:Loi/l;

    .line 6
    new-instance p1, LE1/L;

    const/4 v0, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x7

    invoke-direct {p1, v3, v1, v2, v0}, LE1/L;-><init>(IJLjava/lang/String;)V

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lp0/p0;->e:Lz0/C0;

    .line 7
    sget-object p1, LE1/Z$a;->a:LA/c;

    iput-object p1, p0, Lp0/p0;->f:LE1/Z;

    .line 8
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object v4

    iput-object v4, p0, Lp0/p0;->n:Lz0/C0;

    .line 9
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lp0/p0;->o:Lz0/C0;

    .line 10
    iput-wide v1, p0, Lp0/p0;->p:J

    .line 11
    iput-wide v1, p0, Lp0/p0;->r:J

    .line 12
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lp0/p0;->s:Lz0/C0;

    .line 13
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lp0/p0;->t:Lz0/C0;

    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lp0/p0;->u:I

    .line 15
    new-instance p1, LE1/L;

    invoke-direct {p1, v3, v1, v2, v0}, LE1/L;-><init>(IJLjava/lang/String;)V

    iput-object p1, p0, Lp0/p0;->v:LE1/L;

    .line 16
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lp0/p0;->y:Lz0/C0;

    .line 17
    new-instance p1, Lh0/q;

    invoke-direct {p1}, Lh0/q;-><init>()V

    iput-object p1, p0, Lp0/p0;->z:Lh0/q;

    .line 18
    new-instance p1, Lp0/p0$b;

    invoke-direct {p1, p0}, Lp0/p0$b;-><init>(Lp0/p0;)V

    iput-object p1, p0, Lp0/p0;->A:Lp0/p0$b;

    .line 19
    new-instance p1, Lp0/p0$a;

    invoke-direct {p1, p0}, Lp0/p0$a;-><init>(Lp0/p0;)V

    iput-object p1, p0, Lp0/p0;->B:Lp0/p0$a;

    return-void
.end method

.method public static final a(Lp0/p0;)Lkotlin/Pair;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lp0/p0;->m()Lz1/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lp0/p0;->x:Lz1/W;

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-object v2, p0, Lp0/p0;->b:LE1/B;

    .line 17
    .line 18
    const/16 v3, 0x20

    .line 19
    .line 20
    iget-wide v4, v1, Lz1/W;->a:J

    .line 21
    .line 22
    shr-long v6, v4, v3

    .line 23
    .line 24
    long-to-int v1, v6

    .line 25
    invoke-interface {v2, v1}, LE1/B;->b(I)I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object p0, p0, Lp0/p0;->b:LE1/B;

    .line 30
    .line 31
    const-wide v2, 0xffffffffL

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    and-long/2addr v2, v4

    .line 37
    long-to-int v2, v2

    .line 38
    invoke-interface {p0, v2}, LE1/B;->b(I)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    invoke-static {v1, p0}, LNj/u0;->d(II)J

    .line 43
    .line 44
    .line 45
    move-result-wide v1

    .line 46
    new-instance p0, Lkotlin/Pair;

    .line 47
    .line 48
    new-instance v3, Lz1/W;

    .line 49
    .line 50
    invoke-direct {v3, v1, v2}, Lz1/W;-><init>(J)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p0, v0, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-object p0

    .line 57
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 58
    return-object p0
.end method

.method public static final b(Lp0/p0;Lz1/W;)V
    .locals 10

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :cond_0
    iget-object v1, p0, Lp0/p0;->j:Lp0/s;

    .line 8
    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p0}, Lp0/p0;->m()Lz1/c;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_3

    .line 17
    .line 18
    iget-object v2, v0, Lz1/c;->b:Ljava/lang/String;

    .line 19
    .line 20
    if-nez v2, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    iget-object v7, p0, Lp0/p0;->b:LE1/B;

    .line 24
    .line 25
    const/16 v0, 0x20

    .line 26
    .line 27
    iget-wide v3, p1, Lz1/W;->a:J

    .line 28
    .line 29
    shr-long v5, v3, v0

    .line 30
    .line 31
    long-to-int v0, v5

    .line 32
    invoke-interface {v7, v0}, LE1/B;->b(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    const-wide v5, 0xffffffffL

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    and-long/2addr v3, v5

    .line 42
    long-to-int v3, v3

    .line 43
    invoke-interface {v7, v3}, LE1/B;->b(I)I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-static {v0, v3}, LNj/u0;->d(II)J

    .line 48
    .line 49
    .line 50
    move-result-wide v3

    .line 51
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-lez v0, :cond_3

    .line 56
    .line 57
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    iget-object v9, p0, Lp0/p0;->i:LNj/G;

    .line 64
    .line 65
    if-eqz v9, :cond_3

    .line 66
    .line 67
    new-instance v0, Lp0/o0;

    .line 68
    .line 69
    const/4 v8, 0x0

    .line 70
    move-object v6, p0

    .line 71
    move-object v5, p1

    .line 72
    invoke-direct/range {v0 .. v8}, Lp0/o0;-><init>(Lp0/s;Ljava/lang/String;JLz1/W;Lp0/p0;LE1/B;Lkotlin/coroutines/Continuation;)V

    .line 73
    .line 74
    .line 75
    const/4 p0, 0x3

    .line 76
    const/4 p1, 0x0

    .line 77
    invoke-static {v9, p1, p1, v0, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 78
    .line 79
    .line 80
    :cond_3
    :goto_0
    return-void
.end method

.method public static final c(Lp0/p0;LE1/L;JZZLp0/E;Z)J
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lp0/p0;->d:Lb0/U0;

    .line 6
    .line 7
    if-eqz v2, :cond_14

    .line 8
    .line 9
    invoke-virtual {v2}, Lb0/U0;->d()Lb0/O1;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    goto/16 :goto_9

    .line 16
    .line 17
    :cond_0
    iget-object v3, v0, Lp0/p0;->b:LE1/B;

    .line 18
    .line 19
    iget-wide v4, v1, LE1/L;->b:J

    .line 20
    .line 21
    sget v6, Lz1/W;->c:I

    .line 22
    .line 23
    const/16 v6, 0x20

    .line 24
    .line 25
    shr-long/2addr v4, v6

    .line 26
    long-to-int v4, v4

    .line 27
    invoke-interface {v3, v4}, LE1/B;->b(I)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    iget-object v4, v0, Lp0/p0;->b:LE1/B;

    .line 32
    .line 33
    iget-wide v7, v1, LE1/L;->b:J

    .line 34
    .line 35
    const-wide v9, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long v11, v7, v9

    .line 41
    .line 42
    long-to-int v5, v11

    .line 43
    invoke-interface {v4, v5}, LE1/B;->b(I)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    invoke-static {v3, v4}, LNj/u0;->d(II)J

    .line 48
    .line 49
    .line 50
    move-result-wide v15

    .line 51
    const/4 v3, 0x0

    .line 52
    move-wide/from16 v4, p2

    .line 53
    .line 54
    invoke-virtual {v2, v4, v5, v3}, Lb0/O1;->b(JZ)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-nez p5, :cond_2

    .line 59
    .line 60
    if-eqz p4, :cond_1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    shr-long v11, v15, v6

    .line 64
    .line 65
    long-to-int v5, v11

    .line 66
    move v12, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_0
    move v12, v4

    .line 69
    :goto_1
    if-eqz p5, :cond_4

    .line 70
    .line 71
    if-eqz p4, :cond_3

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_3
    and-long v13, v15, v9

    .line 75
    .line 76
    long-to-int v5, v13

    .line 77
    move v13, v5

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    :goto_2
    move v13, v4

    .line 80
    :goto_3
    iget-object v5, v0, Lp0/p0;->w:Lp0/d0;

    .line 81
    .line 82
    const/4 v11, -0x1

    .line 83
    if-nez p4, :cond_5

    .line 84
    .line 85
    if-eqz v5, :cond_5

    .line 86
    .line 87
    iget v14, v0, Lp0/p0;->u:I

    .line 88
    .line 89
    if-ne v14, v11, :cond_6

    .line 90
    .line 91
    :cond_5
    move v14, v11

    .line 92
    :cond_6
    iget-object v11, v2, Lb0/O1;->a:Lz1/Q;

    .line 93
    .line 94
    move/from16 v17, p4

    .line 95
    .line 96
    move/from16 v18, p5

    .line 97
    .line 98
    invoke-static/range {v11 .. v18}, Lp0/T;->a(Lz1/Q;IIIJZZ)Lp0/d0;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-virtual {v2, v5}, Lp0/d0;->b(Lp0/d0;)Z

    .line 103
    .line 104
    .line 105
    move-result v5

    .line 106
    if-nez v5, :cond_7

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_7
    iput-object v2, v0, Lp0/p0;->w:Lp0/d0;

    .line 110
    .line 111
    iput v4, v0, Lp0/p0;->u:I

    .line 112
    .line 113
    move-object/from16 v4, p6

    .line 114
    .line 115
    invoke-interface {v4, v2}, Lp0/E;->c(Lp0/d0;)Lp0/D;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    iget-object v4, v0, Lp0/p0;->b:LE1/B;

    .line 120
    .line 121
    iget-object v5, v2, Lp0/D;->a:Lp0/D$a;

    .line 122
    .line 123
    iget v5, v5, Lp0/D$a;->b:I

    .line 124
    .line 125
    invoke-interface {v4, v5}, LE1/B;->a(I)I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    iget-object v5, v0, Lp0/p0;->b:LE1/B;

    .line 130
    .line 131
    iget-object v2, v2, Lp0/D;->b:Lp0/D$a;

    .line 132
    .line 133
    iget v2, v2, Lp0/D$a;->b:I

    .line 134
    .line 135
    invoke-interface {v5, v2}, LE1/B;->a(I)I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    invoke-static {v4, v2}, LNj/u0;->d(II)J

    .line 140
    .line 141
    .line 142
    move-result-wide v4

    .line 143
    invoke-static {v4, v5, v7, v8}, Lz1/W;->c(JJ)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    if-eqz v2, :cond_8

    .line 148
    .line 149
    :goto_4
    return-wide v7

    .line 150
    :cond_8
    invoke-static {v4, v5}, Lz1/W;->h(J)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    invoke-static {v7, v8}, Lz1/W;->h(J)Z

    .line 155
    .line 156
    .line 157
    move-result v11

    .line 158
    const/4 v12, 0x1

    .line 159
    if-eq v2, v11, :cond_9

    .line 160
    .line 161
    and-long/2addr v9, v4

    .line 162
    long-to-int v2, v9

    .line 163
    shr-long v9, v4, v6

    .line 164
    .line 165
    long-to-int v6, v9

    .line 166
    invoke-static {v2, v6}, LNj/u0;->d(II)J

    .line 167
    .line 168
    .line 169
    move-result-wide v9

    .line 170
    invoke-static {v9, v10, v7, v8}, Lz1/W;->c(JJ)Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_9

    .line 175
    .line 176
    move v2, v12

    .line 177
    goto :goto_5

    .line 178
    :cond_9
    move v2, v3

    .line 179
    :goto_5
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    if-eqz v6, :cond_a

    .line 184
    .line 185
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-eqz v6, :cond_a

    .line 190
    .line 191
    move v6, v12

    .line 192
    goto :goto_6

    .line 193
    :cond_a
    move v6, v3

    .line 194
    :goto_6
    iget-object v1, v1, LE1/L;->a:Lz1/c;

    .line 195
    .line 196
    if-eqz p7, :cond_b

    .line 197
    .line 198
    iget-object v7, v1, Lz1/c;->b:Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 201
    .line 202
    .line 203
    move-result v7

    .line 204
    if-lez v7, :cond_b

    .line 205
    .line 206
    if-nez v2, :cond_b

    .line 207
    .line 208
    if-nez v6, :cond_b

    .line 209
    .line 210
    iget-object v2, v0, Lp0/p0;->l:Ld1/a;

    .line 211
    .line 212
    if-eqz v2, :cond_b

    .line 213
    .line 214
    const/16 v6, 0x9

    .line 215
    .line 216
    invoke-interface {v2, v6}, Ld1/a;->a(I)V

    .line 217
    .line 218
    .line 219
    :cond_b
    invoke-static {v1, v4, v5}, Lp0/p0;->e(Lz1/c;J)LE1/L;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    iget-object v2, v0, Lp0/p0;->c:Loi/l;

    .line 224
    .line 225
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    new-instance v1, Lz1/W;

    .line 229
    .line 230
    invoke-direct {v1, v4, v5}, Lz1/W;-><init>(J)V

    .line 231
    .line 232
    .line 233
    iput-object v1, v0, Lp0/p0;->x:Lz1/W;

    .line 234
    .line 235
    if-nez p7, :cond_c

    .line 236
    .line 237
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    xor-int/2addr v1, v12

    .line 242
    invoke-virtual {v0, v1}, Lp0/p0;->t(Z)V

    .line 243
    .line 244
    .line 245
    :cond_c
    iget-object v1, v0, Lp0/p0;->d:Lb0/U0;

    .line 246
    .line 247
    if-eqz v1, :cond_d

    .line 248
    .line 249
    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    iget-object v1, v1, Lb0/U0;->q:Lz0/C0;

    .line 254
    .line 255
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 256
    .line 257
    .line 258
    :cond_d
    iget-object v1, v0, Lp0/p0;->d:Lb0/U0;

    .line 259
    .line 260
    if-eqz v1, :cond_f

    .line 261
    .line 262
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    if-nez v2, :cond_e

    .line 267
    .line 268
    invoke-static {v0, v12}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-eqz v2, :cond_e

    .line 273
    .line 274
    move v2, v12

    .line 275
    goto :goto_7

    .line 276
    :cond_e
    move v2, v3

    .line 277
    :goto_7
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 278
    .line 279
    .line 280
    move-result-object v2

    .line 281
    iget-object v1, v1, Lb0/U0;->m:Lz0/C0;

    .line 282
    .line 283
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 284
    .line 285
    .line 286
    :cond_f
    iget-object v1, v0, Lp0/p0;->d:Lb0/U0;

    .line 287
    .line 288
    if-eqz v1, :cond_11

    .line 289
    .line 290
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 291
    .line 292
    .line 293
    move-result v2

    .line 294
    if-nez v2, :cond_10

    .line 295
    .line 296
    invoke-static {v0, v3}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 297
    .line 298
    .line 299
    move-result v2

    .line 300
    if-eqz v2, :cond_10

    .line 301
    .line 302
    move v2, v12

    .line 303
    goto :goto_8

    .line 304
    :cond_10
    move v2, v3

    .line 305
    :goto_8
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    iget-object v1, v1, Lb0/U0;->n:Lz0/C0;

    .line 310
    .line 311
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 312
    .line 313
    .line 314
    :cond_11
    iget-object v1, v0, Lp0/p0;->d:Lb0/U0;

    .line 315
    .line 316
    if-eqz v1, :cond_13

    .line 317
    .line 318
    invoke-static {v4, v5}, Lz1/W;->d(J)Z

    .line 319
    .line 320
    .line 321
    move-result v2

    .line 322
    if-eqz v2, :cond_12

    .line 323
    .line 324
    invoke-static {v0, v12}, Lp0/y0;->a(Lp0/p0;Z)Z

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_12

    .line 329
    .line 330
    move v3, v12

    .line 331
    :cond_12
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    iget-object v1, v1, Lb0/U0;->o:Lz0/C0;

    .line 336
    .line 337
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    :cond_13
    return-wide v4

    .line 341
    :cond_14
    :goto_9
    sget-wide v0, Lz1/W;->b:J

    .line 342
    .line 343
    return-wide v0
.end method

.method public static e(Lz1/c;J)LE1/L;
    .locals 2

    .line 1
    new-instance v0, LE1/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, p2, v1}, LE1/L;-><init>(Lz1/c;JLz1/W;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method


# virtual methods
.method public final d(Z)LNj/J0;
    .locals 4

    .line 1
    iget-object v0, p0, Lp0/p0;->i:LNj/G;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v2, LNj/I;->UNDISPATCHED:LNj/I;

    .line 7
    .line 8
    new-instance v3, Lp0/k0;

    .line 9
    .line 10
    invoke-direct {v3, p0, p1, v1}, Lp0/k0;-><init>(Lp0/p0;ZLkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-static {v0, v1, v2, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    return-object v1
.end method

.method public final f()V
    .locals 4

    .line 1
    iget-object v0, p0, Lp0/p0;->i:LNj/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 6
    .line 7
    new-instance v2, Lp0/m0;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, v3}, Lp0/m0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-static {v0, v3, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final g(LU0/c;)V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-wide v0, v0, LE1/L;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v0, v1

    .line 24
    :goto_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v2, p0, Lp0/p0;->b:LE1/B;

    .line 29
    .line 30
    const/4 v3, 0x1

    .line 31
    iget-wide v4, p1, LU0/c;->a:J

    .line 32
    .line 33
    invoke-virtual {v0, v4, v5, v3}, Lb0/O1;->b(JZ)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-interface {v2, v0}, LE1/B;->a(I)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget-wide v2, v0, LE1/L;->b:J

    .line 47
    .line 48
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    :goto_1
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-static {v0, v0}, LNj/u0;->d(II)J

    .line 57
    .line 58
    .line 59
    move-result-wide v3

    .line 60
    const/4 v0, 0x5

    .line 61
    invoke-static {v2, v1, v3, v4, v0}, LE1/L;->a(LE1/L;Lz1/c;JI)LE1/L;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p0, Lp0/p0;->c:Loi/l;

    .line 66
    .line 67
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    new-instance v1, Lz1/W;

    .line 71
    .line 72
    iget-wide v2, v0, LE1/L;->b:J

    .line 73
    .line 74
    invoke-direct {v1, v2, v3}, Lz1/W;-><init>(J)V

    .line 75
    .line 76
    .line 77
    iput-object v1, p0, Lp0/p0;->x:Lz1/W;

    .line 78
    .line 79
    :cond_2
    if-eqz p1, :cond_3

    .line 80
    .line 81
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iget-object p1, p1, LE1/L;->a:Lz1/c;

    .line 86
    .line 87
    iget-object p1, p1, Lz1/c;->b:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-lez p1, :cond_3

    .line 94
    .line 95
    sget-object p1, Lb0/G0;->Cursor:Lb0/G0;

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_3
    sget-object p1, Lb0/G0;->None:Lb0/G0;

    .line 99
    .line 100
    :goto_2
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 101
    .line 102
    .line 103
    const/4 p1, 0x0

    .line 104
    invoke-virtual {p0, p1}, Lp0/p0;->t(Z)V

    .line 105
    .line 106
    .line 107
    return-void
.end method

.method public final h(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb0/U0;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lp0/p0;->m:LT0/A;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0}, LT0/A;->a(LT0/A;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Lp0/p0;->v:LE1/L;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Lp0/p0;->t(Z)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lb0/G0;->Selection:Lb0/G0;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final i()LU0/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->t:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LU0/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public final j()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->n:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final k()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->o:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final l(Z)J
    .locals 5

    .line 1
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, v0, Lb0/O1;->a:Lz1/Q;

    .line 12
    .line 13
    invoke-virtual {p0}, Lp0/p0;->m()Lz1/c;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget-object v2, v0, Lz1/Q;->a:Lz1/P;

    .line 21
    .line 22
    iget-object v2, v2, Lz1/P;->a:Lz1/c;

    .line 23
    .line 24
    iget-object v2, v2, Lz1/c;->b:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    iget-wide v1, v1, LE1/L;->b:J

    .line 42
    .line 43
    sget v3, Lz1/W;->c:I

    .line 44
    .line 45
    const/16 v3, 0x20

    .line 46
    .line 47
    shr-long/2addr v1, v3

    .line 48
    :goto_0
    long-to-int v1, v1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    iget-wide v1, v1, LE1/L;->b:J

    .line 51
    .line 52
    sget v3, Lz1/W;->c:I

    .line 53
    .line 54
    const-wide v3, 0xffffffffL

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    and-long/2addr v1, v3

    .line 60
    goto :goto_0

    .line 61
    :goto_1
    iget-object v2, p0, Lp0/p0;->b:LE1/B;

    .line 62
    .line 63
    invoke-interface {v2, v1}, LE1/B;->b(I)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-virtual {p0}, Lp0/p0;->n()LE1/L;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    iget-wide v2, p0, LE1/L;->b:J

    .line 72
    .line 73
    invoke-static {v2, v3}, Lz1/W;->h(J)Z

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    invoke-static {v0, v1, p1, p0}, Lcom/apple/android/music/library3/N0;->h(Lz1/Q;IZZ)J

    .line 78
    .line 79
    .line 80
    move-result-wide p0

    .line 81
    return-wide p0

    .line 82
    :cond_3
    :goto_2
    const-wide p0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    return-wide p0
.end method

.method public final m()Lz1/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lb0/U0;->a:Lb0/k1;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lb0/k1;->a:Lz1/c;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public final n()LE1/L;
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LE1/L;

    .line 8
    .line 9
    return-object p0
.end method

.method public final o()V
    .locals 0

    .line 1
    iget-object p0, p0, Lp0/p0;->z:Lh0/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Lh0/q;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p()V
    .locals 4

    .line 1
    iget-object v0, p0, Lp0/p0;->i:LNj/G;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, LNj/I;->UNDISPATCHED:LNj/I;

    .line 6
    .line 7
    new-instance v2, Lp0/q0;

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-direct {v2, p0, v3}, Lp0/q0;-><init>(Lp0/p0;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    invoke-static {v0, v3, v1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final q(Lb0/G0;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lb0/U0;->a()Lb0/G0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    :cond_0
    if-eqz p0, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lb0/U0;->k:Lz0/C0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final r()V
    .locals 4

    .line 1
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, LM0/g;->e()Loi/l;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    invoke-static {v0}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    :try_start_0
    invoke-virtual {p0}, Lp0/p0;->k()Z

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    iget-object v3, p0, Lp0/p0;->d:Lb0/U0;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    iget-object v3, v3, Lb0/U0;->q:Lz0/C0;

    .line 28
    .line 29
    invoke-virtual {v3}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    invoke-static {v0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, Lp0/p0;->z:Lh0/q;

    .line 48
    .line 49
    invoke-virtual {p0}, Lh0/q;->b()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    :goto_1
    invoke-static {v0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :goto_2
    invoke-static {v0, v2, v1}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 60
    .line 61
    .line 62
    throw p0
.end method

.method public final s(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Lp0/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lp0/r0;

    .line 7
    .line 8
    iget v1, v0, Lp0/r0;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lp0/r0;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lp0/r0;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lp0/r0;-><init>(Lp0/p0;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lp0/r0;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lp0/r0;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p0, v0, Lp0/r0;->a:Lp0/p0;

    .line 37
    .line 38
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    iget-object p1, p0, Lp0/p0;->h:Lp1/l0;

    .line 54
    .line 55
    if-eqz p1, :cond_5

    .line 56
    .line 57
    iput-object p0, v0, Lp0/r0;->a:Lp0/p0;

    .line 58
    .line 59
    iput v3, v0, Lp0/r0;->d:I

    .line 60
    .line 61
    invoke-interface {p1}, Lp1/l0;->c()Landroid/content/ClipboardManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/4 v0, 0x0

    .line 70
    if-eqz p1, :cond_3

    .line 71
    .line 72
    const-string v2, "text/*"

    .line 73
    .line 74
    invoke-virtual {p1, v2}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-ne p1, v3, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    move v3, v0

    .line 82
    :goto_1
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    if-ne p1, v1, :cond_4

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_4
    :goto_2
    check-cast p1, Ljava/lang/Boolean;

    .line 90
    .line 91
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lp0/p0;->y:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0
.end method

.method public final t(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lp0/p0;->d:Lb0/U0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, v0, Lb0/U0;->l:Lz0/C0;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0}, Lp0/p0;->r()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    invoke-virtual {p0}, Lp0/p0;->o()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

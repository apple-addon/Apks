.class public abstract LX/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LO/e1;


# instance fields
.field public final A:LX/S;

.field public B:J

.field public final C:LW/e0;

.field public final D:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final E:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final F:Lz0/C0;

.field public final G:Lz0/C0;

.field public final H:Lz0/C0;

.field public final I:Lz0/C0;

.field public a:Z

.field public b:LX/J;

.field public final c:Lz0/C0;

.field public final d:LX/M;

.field public e:I

.field public f:I

.field public g:J

.field public h:J

.field public i:F

.field public j:F

.field public final k:LO/D;

.field public final l:Z

.field public m:I

.field public n:LW/f0$b;

.field public o:Z

.field public final p:Lz0/C0;

.field public q:LO1/c;

.field public final r:LQ/l;

.field public final s:Lz0/A0;

.field public final t:Lz0/A0;

.field public final u:Lz0/M;

.field public final v:LW/f0;

.field public final w:LX/q;

.field public final x:LW/k;

.field public final y:LW/c;

.field public final z:Lz0/C0;


# direct methods
.method public constructor <init>(IF)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    float-to-double v0, p2

    .line 5
    const-wide/high16 v2, -0x4020000000000000L    # -0.5

    .line 6
    .line 7
    cmpg-double v2, v2, v0

    .line 8
    .line 9
    if-gtz v2, :cond_0

    .line 10
    .line 11
    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    .line 12
    .line 13
    cmpg-double v0, v0, v2

    .line 14
    .line 15
    if-gtz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    const-string v1, "currentPageOffsetFraction "

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v1, " is not within the range -0.5 to 0.5"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, LR/d;->a(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    :goto_0
    new-instance v0, LU0/c;

    .line 41
    .line 42
    const-wide/16 v1, 0x0

    .line 43
    .line 44
    invoke-direct {v0, v1, v2}, LU0/c;-><init>(J)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, LX/U;->c:Lz0/C0;

    .line 52
    .line 53
    new-instance v0, LX/M;

    .line 54
    .line 55
    invoke-direct {v0, p1, p2, p0}, LX/M;-><init>(IFLX/U;)V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, LX/U;->d:LX/M;

    .line 59
    .line 60
    iput p1, p0, LX/U;->e:I

    .line 61
    .line 62
    const-wide v0, 0x7fffffffffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    iput-wide v0, p0, LX/U;->g:J

    .line 68
    .line 69
    new-instance p2, LVb/A0;

    .line 70
    .line 71
    const/4 v0, 0x1

    .line 72
    invoke-direct {p2, p0, v0}, LVb/A0;-><init>(Ljava/lang/Object;I)V

    .line 73
    .line 74
    .line 75
    new-instance v0, LO/D;

    .line 76
    .line 77
    invoke-direct {v0, p2}, LO/D;-><init>(Loi/l;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, LX/U;->k:LO/D;

    .line 81
    .line 82
    const/4 p2, 0x1

    .line 83
    iput-boolean p2, p0, LX/U;->l:Z

    .line 84
    .line 85
    const/4 p2, -0x1

    .line 86
    iput p2, p0, LX/U;->m:I

    .line 87
    .line 88
    sget-object v0, LX/X;->c:LX/J;

    .line 89
    .line 90
    sget-object v1, Lz0/v0;->a:Lz0/v0;

    .line 91
    .line 92
    new-instance v2, Lz0/C0;

    .line 93
    .line 94
    invoke-direct {v2, v0, v1}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 95
    .line 96
    .line 97
    iput-object v2, p0, LX/U;->p:Lz0/C0;

    .line 98
    .line 99
    sget-object v0, LX/X;->b:LX/X$b;

    .line 100
    .line 101
    iput-object v0, p0, LX/U;->q:LO1/c;

    .line 102
    .line 103
    new-instance v0, LQ/l;

    .line 104
    .line 105
    invoke-direct {v0}, LQ/l;-><init>()V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, LX/U;->r:LQ/l;

    .line 109
    .line 110
    new-instance v0, Lz0/A0;

    .line 111
    .line 112
    invoke-direct {v0, p2}, Lz0/A0;-><init>(I)V

    .line 113
    .line 114
    .line 115
    iput-object v0, p0, LX/U;->s:Lz0/A0;

    .line 116
    .line 117
    new-instance p2, Lz0/A0;

    .line 118
    .line 119
    invoke-direct {p2, p1}, Lz0/A0;-><init>(I)V

    .line 120
    .line 121
    .line 122
    iput-object p2, p0, LX/U;->t:Lz0/A0;

    .line 123
    .line 124
    sget-object p1, Lz0/G1;->a:Lz0/G1;

    .line 125
    .line 126
    new-instance p2, LG5/e;

    .line 127
    .line 128
    const/4 v0, 0x3

    .line 129
    invoke-direct {p2, p0, v0}, LG5/e;-><init>(Ljava/lang/Object;I)V

    .line 130
    .line 131
    .line 132
    invoke-static {p2, p1}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    iput-object p2, p0, LX/U;->u:Lz0/M;

    .line 137
    .line 138
    new-instance p2, LG5/f;

    .line 139
    .line 140
    const/4 v0, 0x4

    .line 141
    invoke-direct {p2, p0, v0}, LG5/f;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    invoke-static {p2, p1}, LC4/f;->g(Loi/a;Lz0/t1;)Lz0/M;

    .line 145
    .line 146
    .line 147
    new-instance p1, LW/f0;

    .line 148
    .line 149
    new-instance p2, LR4/j;

    .line 150
    .line 151
    const/4 v0, 0x3

    .line 152
    invoke-direct {p2, p0, v0}, LR4/j;-><init>(Ljava/lang/Object;I)V

    .line 153
    .line 154
    .line 155
    const/4 v0, 0x0

    .line 156
    invoke-direct {p1, v0, p2}, LW/f0;-><init>(LW/G0;Loi/l;)V

    .line 157
    .line 158
    .line 159
    iput-object p1, p0, LX/U;->v:LW/f0;

    .line 160
    .line 161
    new-instance p1, LC3/b;

    .line 162
    .line 163
    invoke-direct {p1, p0}, LC3/b;-><init>(LX/U;)V

    .line 164
    .line 165
    .line 166
    new-instance p2, LX/q;

    .line 167
    .line 168
    new-instance v1, LBa/K;

    .line 169
    .line 170
    const/4 v2, 0x1

    .line 171
    invoke-direct {v1, p0, v2}, LBa/K;-><init>(Ljava/lang/Object;I)V

    .line 172
    .line 173
    .line 174
    invoke-direct {p2, p1}, LW/d;-><init>(LC3/b;)V

    .line 175
    .line 176
    .line 177
    iput-object p2, p0, LX/U;->w:LX/q;

    .line 178
    .line 179
    new-instance p1, LW/k;

    .line 180
    .line 181
    invoke-direct {p1}, LW/k;-><init>()V

    .line 182
    .line 183
    .line 184
    iput-object p1, p0, LX/U;->x:LW/k;

    .line 185
    .line 186
    new-instance p1, LW/c;

    .line 187
    .line 188
    invoke-direct {p1}, LW/c;-><init>()V

    .line 189
    .line 190
    .line 191
    iput-object p1, p0, LX/U;->y:LW/c;

    .line 192
    .line 193
    invoke-static {v0}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    iput-object p1, p0, LX/U;->z:Lz0/C0;

    .line 198
    .line 199
    new-instance p1, LX/S;

    .line 200
    .line 201
    invoke-direct {p1, p0}, LX/S;-><init>(LX/U;)V

    .line 202
    .line 203
    .line 204
    iput-object p1, p0, LX/U;->A:LX/S;

    .line 205
    .line 206
    const/16 p1, 0xf

    .line 207
    .line 208
    const/4 p2, 0x0

    .line 209
    invoke-static {p2, p2, p1}, LO1/b;->b(III)J

    .line 210
    .line 211
    .line 212
    move-result-wide p1

    .line 213
    iput-wide p1, p0, LX/U;->B:J

    .line 214
    .line 215
    new-instance p1, LW/e0;

    .line 216
    .line 217
    invoke-direct {p1}, LW/e0;-><init>()V

    .line 218
    .line 219
    .line 220
    iput-object p1, p0, LX/U;->C:LW/e0;

    .line 221
    .line 222
    invoke-static {}, LW/B0;->a()Lz0/t0;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    iput-object p1, p0, LX/U;->D:Lz0/t0;

    .line 227
    .line 228
    invoke-static {}, LW/B0;->a()Lz0/t0;

    .line 229
    .line 230
    .line 231
    move-result-object p1

    .line 232
    iput-object p1, p0, LX/U;->E:Lz0/t0;

    .line 233
    .line 234
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 235
    .line 236
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    iput-object p2, p0, LX/U;->F:Lz0/C0;

    .line 241
    .line 242
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 243
    .line 244
    .line 245
    move-result-object p2

    .line 246
    iput-object p2, p0, LX/U;->G:Lz0/C0;

    .line 247
    .line 248
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 249
    .line 250
    .line 251
    move-result-object p2

    .line 252
    iput-object p2, p0, LX/U;->H:Lz0/C0;

    .line 253
    .line 254
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    iput-object p1, p0, LX/U;->I:Lz0/C0;

    .line 259
    .line 260
    return-void
.end method

.method public static synthetic g(LX/d;ILgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {v2, v2, v1, v0}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0, p1, v0, p2}, LX/U;->f(ILI/l0;Lgi/c;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static j(ZLX/J;)I
    .locals 1

    .line 1
    iget v0, p1, LX/J;->h:I

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    add-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    if-gez v0, :cond_0

    .line 8
    .line 9
    const p0, 0x7fffffff

    .line 10
    .line 11
    .line 12
    return p0

    .line 13
    :cond_0
    invoke-virtual {p1}, LX/J;->i()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, LX/m;

    .line 22
    .line 23
    invoke-interface {p0}, LX/m;->getIndex()I

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    add-int/2addr p0, v0

    .line 28
    return p0

    .line 29
    :cond_1
    invoke-virtual {p1}, LX/J;->i()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, LX/m;

    .line 38
    .line 39
    invoke-interface {p0}, LX/m;->getIndex()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    sub-int/2addr p0, v0

    .line 44
    add-int/lit8 p0, p0, -0x1

    .line 45
    .line 46
    return p0
.end method

.method public static u(LX/U;LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX/U;",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p3, LX/U$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LX/U$a;

    .line 7
    .line 8
    iget v1, v0, LX/U$a;->f:I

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
    iput v1, v0, LX/U$a;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX/U$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LX/U$a;-><init>(LX/U;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LX/U$a;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LX/U$a;->f:I

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-eq v2, v4, :cond_2

    .line 36
    .line 37
    if-ne v2, v3, :cond_1

    .line 38
    .line 39
    iget-object p0, v0, LX/U$a;->a:LX/U;

    .line 40
    .line 41
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p2, v0, LX/U$a;->c:Loi/p;

    .line 54
    .line 55
    iget-object p1, v0, LX/U$a;->b:LK/O0;

    .line 56
    .line 57
    iget-object p0, v0, LX/U$a;->a:LX/U;

    .line 58
    .line 59
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iput-object p0, v0, LX/U$a;->a:LX/U;

    .line 67
    .line 68
    iput-object p1, v0, LX/U$a;->b:LK/O0;

    .line 69
    .line 70
    iput-object p2, v0, LX/U$a;->c:Loi/p;

    .line 71
    .line 72
    iput v4, v0, LX/U$a;->f:I

    .line 73
    .line 74
    invoke-virtual {p0, v0}, LX/U;->i(Lgi/c;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    if-ne p3, v1, :cond_4

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_4
    :goto_1
    iget-object p3, p0, LX/U;->k:LO/D;

    .line 82
    .line 83
    invoke-virtual {p3}, LO/D;->b()Z

    .line 84
    .line 85
    .line 86
    move-result p3

    .line 87
    if-nez p3, :cond_5

    .line 88
    .line 89
    invoke-virtual {p0}, LX/U;->l()I

    .line 90
    .line 91
    .line 92
    move-result p3

    .line 93
    iget-object v2, p0, LX/U;->t:Lz0/A0;

    .line 94
    .line 95
    invoke-virtual {v2, p3}, Lz0/q1;->f(I)V

    .line 96
    .line 97
    .line 98
    :cond_5
    iput-object p0, v0, LX/U$a;->a:LX/U;

    .line 99
    .line 100
    const/4 p3, 0x0

    .line 101
    iput-object p3, v0, LX/U$a;->b:LK/O0;

    .line 102
    .line 103
    iput-object p3, v0, LX/U$a;->c:Loi/p;

    .line 104
    .line 105
    iput v3, v0, LX/U$a;->f:I

    .line 106
    .line 107
    iget-object p3, p0, LX/U;->k:LO/D;

    .line 108
    .line 109
    invoke-virtual {p3, p1, p2, v0}, LO/D;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    if-ne p1, v1, :cond_6

    .line 114
    .line 115
    :goto_2
    return-object v1

    .line 116
    :cond_6
    :goto_3
    iget-object p0, p0, LX/U;->s:Lz0/A0;

    .line 117
    .line 118
    const/4 p1, -0x1

    .line 119
    invoke-virtual {p0, p1}, Lz0/q1;->f(I)V

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0
.end method


# virtual methods
.method public final a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK/O0;",
            "Loi/p<",
            "-",
            "LO/O0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, LX/U;->u(LX/U;LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->k:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0}, LO/D;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final c()Z
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->G:Lz0/C0;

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

.method public final d()Z
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->F:Lz0/C0;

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

.method public final e(F)F
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->k:LO/D;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LO/D;->e(F)F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f(ILI/l0;Lgi/c;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p3, LX/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LX/P;

    .line 7
    .line 8
    iget v1, v0, LX/P;->e:I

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
    iput v1, v0, LX/P;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LX/P;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LX/P;-><init>(LX/U;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LX/P;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LX/P;->e:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_4

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_5

    .line 44
    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget p1, v0, LX/P;->a:I

    .line 54
    .line 55
    iget-object p2, v0, LX/P;->b:LI/l;

    .line 56
    .line 57
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    move-object v9, p2

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, LX/U;->l()I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    if-ne p1, p3, :cond_5

    .line 70
    .line 71
    invoke-virtual {p0}, LX/U;->m()F

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    cmpg-float p3, p3, v3

    .line 76
    .line 77
    if-nez p3, :cond_5

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_5
    invoke-virtual {p0}, LX/U;->o()I

    .line 81
    .line 82
    .line 83
    move-result p3

    .line 84
    if-nez p3, :cond_6

    .line 85
    .line 86
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_6
    iput-object p2, v0, LX/P;->b:LI/l;

    .line 90
    .line 91
    iput p1, v0, LX/P;->a:I

    .line 92
    .line 93
    iput v5, v0, LX/P;->e:I

    .line 94
    .line 95
    invoke-virtual {p0, v0}, LX/U;->i(Lgi/c;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p3

    .line 99
    if-ne p3, v1, :cond_3

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :goto_2
    float-to-double p2, v3

    .line 103
    const-wide/high16 v5, -0x4020000000000000L    # -0.5

    .line 104
    .line 105
    cmpg-double v2, v5, p2

    .line 106
    .line 107
    if-gtz v2, :cond_7

    .line 108
    .line 109
    const-wide/high16 v5, 0x3fe0000000000000L    # 0.5

    .line 110
    .line 111
    cmpg-double p2, p2, v5

    .line 112
    .line 113
    if-gtz p2, :cond_7

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_7
    new-instance p2, Ljava/lang/StringBuilder;

    .line 117
    .line 118
    const-string p3, "pageOffsetFraction "

    .line 119
    .line 120
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string p3, " is not within the range -0.5 to 0.5"

    .line 127
    .line 128
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p2

    .line 135
    invoke-static {p2}, LR/d;->a(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    :goto_3
    invoke-virtual {p0, p1}, LX/U;->k(I)I

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    invoke-virtual {p0}, LX/U;->q()I

    .line 143
    .line 144
    .line 145
    move-result p1

    .line 146
    int-to-float p1, p1

    .line 147
    mul-float v8, v3, p1

    .line 148
    .line 149
    new-instance v5, LX/Q;

    .line 150
    .line 151
    const/4 v10, 0x0

    .line 152
    move-object v6, p0

    .line 153
    invoke-direct/range {v5 .. v10}, LX/Q;-><init>(LX/U;IFLI/l;Lkotlin/coroutines/Continuation;)V

    .line 154
    .line 155
    .line 156
    const/4 p0, 0x0

    .line 157
    iput-object p0, v0, LX/P;->b:LI/l;

    .line 158
    .line 159
    iput v4, v0, LX/P;->e:I

    .line 160
    .line 161
    sget-object p0, LK/O0;->Default:LK/O0;

    .line 162
    .line 163
    invoke-virtual {v6, p0, v5, v0}, LX/U;->a(LK/O0;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object p0

    .line 167
    if-ne p0, v1, :cond_8

    .line 168
    .line 169
    :goto_4
    return-object v1

    .line 170
    :cond_8
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method

.method public final h(LX/J;ZZ)V
    .locals 8

    .line 1
    iget-object v0, p1, LX/J;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, p0, LX/U;->v:LW/f0;

    .line 8
    .line 9
    iput v1, v2, LW/f0;->f:I

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-boolean v1, p0, LX/U;->a:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iput-object p1, p0, LX/U;->b:LX/J;

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v1, 0x1

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    iput-boolean v1, p0, LX/U;->a:Z

    .line 24
    .line 25
    :cond_1
    const/4 p2, 0x0

    .line 26
    iget-object v2, p0, LX/U;->d:LX/M;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    iget v4, p1, LX/J;->k:F

    .line 30
    .line 31
    if-eqz p3, :cond_2

    .line 32
    .line 33
    iget-object p3, v2, LX/M;->c:Lz0/z0;

    .line 34
    .line 35
    invoke-virtual {p3, v4}, Lz0/p1;->o(F)V

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget-object p3, p1, LX/J;->j:LX/l;

    .line 43
    .line 44
    if-eqz p3, :cond_3

    .line 45
    .line 46
    iget-object v5, p3, LX/l;->d:Ljava/lang/Object;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_3
    move-object v5, v3

    .line 50
    :goto_0
    iput-object v5, v2, LX/M;->e:Ljava/lang/Object;

    .line 51
    .line 52
    iget-boolean v5, v2, LX/M;->d:Z

    .line 53
    .line 54
    if-nez v5, :cond_4

    .line 55
    .line 56
    check-cast v0, Ljava/util/Collection;

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_6

    .line 63
    .line 64
    :cond_4
    iput-boolean v1, v2, LX/M;->d:Z

    .line 65
    .line 66
    if-eqz p3, :cond_5

    .line 67
    .line 68
    iget p3, p3, LX/l;->a:I

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_5
    move p3, p2

    .line 72
    :goto_1
    iget-object v0, v2, LX/M;->b:Lz0/A0;

    .line 73
    .line 74
    invoke-virtual {v0, p3}, Lz0/q1;->f(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, v2, LX/M;->f:LW/a0;

    .line 78
    .line 79
    invoke-virtual {v0, p3}, LW/a0;->d(I)V

    .line 80
    .line 81
    .line 82
    iget-object p3, v2, LX/M;->c:Lz0/z0;

    .line 83
    .line 84
    invoke-virtual {p3, v4}, Lz0/p1;->o(F)V

    .line 85
    .line 86
    .line 87
    :cond_6
    iget p3, p0, LX/U;->m:I

    .line 88
    .line 89
    const/4 v0, -0x1

    .line 90
    if-eq p3, v0, :cond_8

    .line 91
    .line 92
    invoke-virtual {p1}, LX/J;->i()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    check-cast p3, Ljava/util/Collection;

    .line 97
    .line 98
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 99
    .line 100
    .line 101
    move-result p3

    .line 102
    if-nez p3, :cond_8

    .line 103
    .line 104
    iget-boolean p3, p0, LX/U;->o:Z

    .line 105
    .line 106
    invoke-static {p3, p1}, LX/U;->j(ZLX/J;)I

    .line 107
    .line 108
    .line 109
    move-result p3

    .line 110
    iget v2, p0, LX/U;->m:I

    .line 111
    .line 112
    if-eq v2, p3, :cond_8

    .line 113
    .line 114
    iput v0, p0, LX/U;->m:I

    .line 115
    .line 116
    iget-object p3, p0, LX/U;->n:LW/f0$b;

    .line 117
    .line 118
    if-eqz p3, :cond_7

    .line 119
    .line 120
    invoke-interface {p3}, LW/f0$b;->cancel()V

    .line 121
    .line 122
    .line 123
    :cond_7
    iput-object v3, p0, LX/U;->n:LW/f0$b;

    .line 124
    .line 125
    :cond_8
    :goto_2
    iget-object p3, p0, LX/U;->p:Lz0/C0;

    .line 126
    .line 127
    invoke-virtual {p3, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-boolean p3, p1, LX/J;->m:Z

    .line 131
    .line 132
    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 133
    .line 134
    .line 135
    move-result-object p3

    .line 136
    iget-object v0, p0, LX/U;->F:Lz0/C0;

    .line 137
    .line 138
    invoke-virtual {v0, p3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iget-object p3, p1, LX/J;->i:LX/l;

    .line 142
    .line 143
    if-eqz p3, :cond_9

    .line 144
    .line 145
    iget v0, p3, LX/l;->a:I

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_9
    move v0, p2

    .line 149
    :goto_3
    iget v2, p1, LX/J;->l:I

    .line 150
    .line 151
    if-nez v0, :cond_b

    .line 152
    .line 153
    if-eqz v2, :cond_a

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_a
    move v1, p2

    .line 157
    :cond_b
    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v1, p0, LX/U;->G:Lz0/C0;

    .line 162
    .line 163
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    if-eqz p3, :cond_c

    .line 167
    .line 168
    iget p3, p3, LX/l;->a:I

    .line 169
    .line 170
    iput p3, p0, LX/U;->e:I

    .line 171
    .line 172
    :cond_c
    iput v2, p0, LX/U;->f:I

    .line 173
    .line 174
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 175
    .line 176
    .line 177
    move-result-object p3

    .line 178
    if-eqz p3, :cond_d

    .line 179
    .line 180
    invoke-virtual {p3}, LM0/g;->e()Loi/l;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    :cond_d
    invoke-static {p3}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    :try_start_0
    iget-boolean v1, p0, LX/U;->l:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 189
    .line 190
    const/16 v2, 0x20

    .line 191
    .line 192
    const-wide v4, 0xffffffffL

    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    if-nez v1, :cond_f

    .line 198
    .line 199
    :cond_e
    :goto_5
    invoke-static {p3, v0, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 200
    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_f
    :try_start_1
    iget v1, p1, LX/J;->h:I

    .line 204
    .line 205
    invoke-virtual {p0}, LX/U;->o()I

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-lt v1, v6, :cond_10

    .line 210
    .line 211
    goto :goto_5

    .line 212
    :cond_10
    iget v1, p0, LX/U;->j:F

    .line 213
    .line 214
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    const/high16 v6, 0x3f000000    # 0.5f

    .line 219
    .line 220
    cmpg-float v1, v1, v6

    .line 221
    .line 222
    if-gtz v1, :cond_11

    .line 223
    .line 224
    goto :goto_5

    .line 225
    :cond_11
    iget v1, p0, LX/U;->j:F

    .line 226
    .line 227
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 228
    .line 229
    .line 230
    move-result-object v6

    .line 231
    invoke-interface {v6}, LX/B;->a()LO/D0;

    .line 232
    .line 233
    .line 234
    move-result-object v6

    .line 235
    sget-object v7, LO/D0;->Vertical:LO/D0;

    .line 236
    .line 237
    if-ne v6, v7, :cond_12

    .line 238
    .line 239
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    invoke-virtual {p0}, LX/U;->r()J

    .line 244
    .line 245
    .line 246
    move-result-wide v6

    .line 247
    and-long/2addr v6, v4

    .line 248
    long-to-int v6, v6

    .line 249
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 250
    .line 251
    .line 252
    move-result v6

    .line 253
    neg-float v6, v6

    .line 254
    invoke-static {v6}, Ljava/lang/Math;->signum(F)F

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    cmpg-float v1, v1, v6

    .line 259
    .line 260
    if-nez v1, :cond_13

    .line 261
    .line 262
    goto :goto_6

    .line 263
    :cond_12
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 264
    .line 265
    .line 266
    move-result v1

    .line 267
    invoke-virtual {p0}, LX/U;->r()J

    .line 268
    .line 269
    .line 270
    move-result-wide v6

    .line 271
    shr-long/2addr v6, v2

    .line 272
    long-to-int v6, v6

    .line 273
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    neg-float v6, v6

    .line 278
    invoke-static {v6}, Ljava/lang/Math;->signum(F)F

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    cmpg-float v1, v1, v6

    .line 283
    .line 284
    if-nez v1, :cond_13

    .line 285
    .line 286
    goto :goto_6

    .line 287
    :cond_13
    invoke-virtual {p0}, LX/U;->s()Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-eqz v1, :cond_e

    .line 292
    .line 293
    :goto_6
    iget v1, p0, LX/U;->j:F

    .line 294
    .line 295
    invoke-virtual {p0, v1, p1}, LX/U;->t(FLX/J;)V

    .line 296
    .line 297
    .line 298
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 299
    .line 300
    goto :goto_5

    .line 301
    :catchall_0
    move-exception p0

    .line 302
    goto :goto_a

    .line 303
    :goto_7
    invoke-virtual {p0}, LX/U;->o()I

    .line 304
    .line 305
    .line 306
    move-result p3

    .line 307
    invoke-static {p1, p3}, LX/X;->a(LX/B;I)J

    .line 308
    .line 309
    .line 310
    move-result-wide v0

    .line 311
    iput-wide v0, p0, LX/U;->g:J

    .line 312
    .line 313
    invoke-virtual {p0}, LX/U;->o()I

    .line 314
    .line 315
    .line 316
    sget-object p3, LO/D0;->Horizontal:LO/D0;

    .line 317
    .line 318
    iget-object v0, p1, LX/J;->e:LO/D0;

    .line 319
    .line 320
    if-ne v0, p3, :cond_14

    .line 321
    .line 322
    invoke-virtual {p1}, LX/J;->c()J

    .line 323
    .line 324
    .line 325
    move-result-wide v0

    .line 326
    shr-long/2addr v0, v2

    .line 327
    :goto_8
    long-to-int p3, v0

    .line 328
    goto :goto_9

    .line 329
    :cond_14
    invoke-virtual {p1}, LX/J;->c()J

    .line 330
    .line 331
    .line 332
    move-result-wide v0

    .line 333
    and-long/2addr v0, v4

    .line 334
    goto :goto_8

    .line 335
    :goto_9
    iget-object p1, p1, LX/J;->n:LP/o$a;

    .line 336
    .line 337
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 338
    .line 339
    .line 340
    invoke-static {p2, p2, p3}, Lui/j;->h(III)I

    .line 341
    .line 342
    .line 343
    move-result p1

    .line 344
    int-to-long p1, p1

    .line 345
    iget-wide v0, p0, LX/U;->g:J

    .line 346
    .line 347
    cmp-long p3, p1, v0

    .line 348
    .line 349
    if-lez p3, :cond_15

    .line 350
    .line 351
    move-wide p1, v0

    .line 352
    :cond_15
    iput-wide p1, p0, LX/U;->h:J

    .line 353
    .line 354
    return-void

    .line 355
    :goto_a
    invoke-static {p3, v0, v3}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 356
    .line 357
    .line 358
    throw p0
.end method

.method public final i(Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LX/U;->p:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, LX/X;->c:LX/J;

    .line 8
    .line 9
    if-ne v0, v1, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, LX/U;->y:LW/c;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LW/c;->e(Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 18
    .line 19
    if-ne p0, p1, :cond_0

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 23
    .line 24
    return-object p0

    .line 25
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method

.method public final k(I)I
    .locals 2

    .line 1
    invoke-virtual {p0}, LX/U;->o()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, LX/U;->o()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    add-int/lit8 p0, p0, -0x1

    .line 13
    .line 14
    invoke-static {p1, v1, p0}, Lui/j;->h(III)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_0
    return v1
.end method

.method public final l()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->d:LX/M;

    .line 2
    .line 3
    iget-object p0, p0, LX/M;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final m()F
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->d:LX/M;

    .line 2
    .line 3
    iget-object p0, p0, LX/M;->c:Lz0/z0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/p1;->a()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final n()LX/B;
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->p:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LX/B;

    .line 8
    .line 9
    return-object p0
.end method

.method public abstract o()I
.end method

.method public final p()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/U;->p:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LX/J;

    .line 8
    .line 9
    iget p0, p0, LX/J;->b:I

    .line 10
    .line 11
    return p0
.end method

.method public final q()I
    .locals 1

    .line 1
    invoke-virtual {p0}, LX/U;->p()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, LX/U;->p:Lz0/C0;

    .line 6
    .line 7
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LX/J;

    .line 12
    .line 13
    iget p0, p0, LX/J;->c:I

    .line 14
    .line 15
    add-int/2addr p0, v0

    .line 16
    return p0
.end method

.method public final r()J
    .locals 2

    .line 1
    iget-object p0, p0, LX/U;->c:Lz0/C0;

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
    iget-wide v0, p0, LU0/c;->a:J

    .line 10
    .line 11
    return-wide v0
.end method

.method public final s()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, LX/U;->r()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 6
    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    float-to-int v0, v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, LX/U;->r()J

    .line 17
    .line 18
    .line 19
    move-result-wide v0

    .line 20
    const-wide v2, 0xffffffffL

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    and-long/2addr v0, v2

    .line 26
    long-to-int p0, v0

    .line 27
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    float-to-int p0, p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    :cond_0
    const/4 p0, 0x0

    .line 37
    return p0
.end method

.method public final t(FLX/J;)V
    .locals 7

    .line 1
    iget-boolean v0, p0, LX/U;->l:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p2}, LX/J;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_5

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    cmpl-float v0, p1, v0

    .line 21
    .line 22
    if-lez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-static {v0, p2}, LX/U;->j(ZLX/J;)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-ltz v2, :cond_5

    .line 32
    .line 33
    invoke-virtual {p0}, LX/U;->o()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-ge v2, v1, :cond_5

    .line 38
    .line 39
    iget v1, p0, LX/U;->m:I

    .line 40
    .line 41
    if-eq v2, v1, :cond_3

    .line 42
    .line 43
    iget-boolean v1, p0, LX/U;->o:Z

    .line 44
    .line 45
    if-eq v1, v0, :cond_2

    .line 46
    .line 47
    iget-object v1, p0, LX/U;->n:LW/f0$b;

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    invoke-interface {v1}, LW/f0$b;->cancel()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iput-boolean v0, p0, LX/U;->o:Z

    .line 55
    .line 56
    iput v2, p0, LX/U;->m:I

    .line 57
    .line 58
    iget-wide v3, p0, LX/U;->B:J

    .line 59
    .line 60
    iget-object v1, p0, LX/U;->v:LW/f0;

    .line 61
    .line 62
    const/4 v6, 0x0

    .line 63
    const/4 v5, 0x1

    .line 64
    invoke-virtual/range {v1 .. v6}, LW/f0;->a(IJZLoi/l;)LW/f0$b;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    iput-object v1, p0, LX/U;->n:LW/f0$b;

    .line 69
    .line 70
    :cond_3
    if-eqz v0, :cond_4

    .line 71
    .line 72
    invoke-virtual {p2}, LX/J;->i()Ljava/util/List;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    check-cast v0, LX/m;

    .line 81
    .line 82
    iget v1, p2, LX/J;->c:I

    .line 83
    .line 84
    iget v2, p2, LX/J;->b:I

    .line 85
    .line 86
    add-int/2addr v1, v2

    .line 87
    invoke-interface {v0}, LX/m;->a()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    add-int/2addr v0, v1

    .line 92
    iget p2, p2, LX/J;->g:I

    .line 93
    .line 94
    sub-int/2addr v0, p2

    .line 95
    int-to-float p2, v0

    .line 96
    cmpg-float p1, p2, p1

    .line 97
    .line 98
    if-gez p1, :cond_5

    .line 99
    .line 100
    iget-object p0, p0, LX/U;->n:LW/f0$b;

    .line 101
    .line 102
    if-eqz p0, :cond_5

    .line 103
    .line 104
    invoke-interface {p0}, LW/f0$b;->c()V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    invoke-virtual {p2}, LX/J;->i()Ljava/util/List;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {v0}, Lbi/v;->b0(Ljava/util/List;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, LX/m;

    .line 117
    .line 118
    invoke-interface {v0}, LX/m;->a()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iget p2, p2, LX/J;->f:I

    .line 123
    .line 124
    sub-int/2addr p2, v0

    .line 125
    int-to-float p2, p2

    .line 126
    neg-float p1, p1

    .line 127
    cmpg-float p1, p2, p1

    .line 128
    .line 129
    if-gez p1, :cond_5

    .line 130
    .line 131
    iget-object p0, p0, LX/U;->n:LW/f0$b;

    .line 132
    .line 133
    if-eqz p0, :cond_5

    .line 134
    .line 135
    invoke-interface {p0}, LW/f0$b;->c()V

    .line 136
    .line 137
    .line 138
    :cond_5
    :goto_1
    return-void
.end method

.method public final v(FIZ)V
    .locals 3

    .line 1
    iget-object v0, p0, LX/U;->d:LX/M;

    .line 2
    .line 3
    iget-object v1, v0, LX/M;->b:Lz0/A0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lz0/q1;->p()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, v0, LX/M;->c:Lz0/z0;

    .line 10
    .line 11
    if-ne v1, p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {v2}, Lz0/p1;->a()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    cmpg-float v1, v1, p1

    .line 18
    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v1, p0, LX/U;->w:LX/q;

    .line 23
    .line 24
    invoke-virtual {v1}, LW/d;->b()V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object v1, v0, LX/M;->b:Lz0/A0;

    .line 28
    .line 29
    invoke-virtual {v1, p2}, Lz0/q1;->f(I)V

    .line 30
    .line 31
    .line 32
    iget-object v1, v0, LX/M;->f:LW/a0;

    .line 33
    .line 34
    invoke-virtual {v1, p2}, LW/a0;->d(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, p1}, Lz0/p1;->o(F)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    iput-object p1, v0, LX/M;->e:Ljava/lang/Object;

    .line 42
    .line 43
    if-eqz p3, :cond_2

    .line 44
    .line 45
    iget-object p0, p0, LX/U;->z:Lz0/C0;

    .line 46
    .line 47
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lm1/C0;

    .line 52
    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    invoke-interface {p0}, Lm1/C0;->f()V

    .line 56
    .line 57
    .line 58
    :cond_1
    return-void

    .line 59
    :cond_2
    iget-object p0, p0, LX/U;->E:Lz0/t0;

    .line 60
    .line 61
    invoke-static {p0}, LW/B0;->b(Lz0/t0;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

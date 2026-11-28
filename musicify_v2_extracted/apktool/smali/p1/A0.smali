.class public final Lp1/A0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/p0;


# instance fields
.field public H:I

.field public L:J

.field public M:LV0/U;

.field public Q:Z

.field public T:Z

.field public U:Z

.field public V:Z

.field public final W:Lp1/z0;

.field public a:LY0/e;

.field public final b:LV0/I;

.field public final c:Landroidx/compose/ui/platform/a;

.field public d:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "-",
            "LV0/x;",
            "-",
            "LY0/e;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public e:Lo1/d0$f;

.field public f:J

.field public g:Z

.field public final h:[F

.field public j:[F

.field public k:Z

.field public l:LO1/c;

.field public x:LO1/n;

.field public final y:LX0/a;


# direct methods
.method public constructor <init>(LY0/e;LV0/I;Landroidx/compose/ui/platform/a;Loi/p;Lo1/d0$f;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/A0;->a:LY0/e;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/A0;->b:LV0/I;

    .line 7
    .line 8
    iput-object p3, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 9
    .line 10
    iput-object p4, p0, Lp1/A0;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lp1/A0;->e:Lo1/d0$f;

    .line 13
    .line 14
    const p1, 0x7fffffff

    .line 15
    .line 16
    .line 17
    int-to-long p1, p1

    .line 18
    const/16 p3, 0x20

    .line 19
    .line 20
    shl-long p3, p1, p3

    .line 21
    .line 22
    const-wide v0, 0xffffffffL

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    and-long/2addr p1, v0

    .line 28
    or-long/2addr p1, p3

    .line 29
    iput-wide p1, p0, Lp1/A0;->f:J

    .line 30
    .line 31
    invoke-static {}, LV0/T;->a()[F

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lp1/A0;->h:[F

    .line 36
    .line 37
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iput-object p1, p0, Lp1/A0;->l:LO1/c;

    .line 42
    .line 43
    sget-object p1, LO1/n;->Ltr:LO1/n;

    .line 44
    .line 45
    iput-object p1, p0, Lp1/A0;->x:LO1/n;

    .line 46
    .line 47
    new-instance p1, LX0/a;

    .line 48
    .line 49
    invoke-direct {p1}, LX0/a;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lp1/A0;->y:LX0/a;

    .line 53
    .line 54
    sget-wide p1, LV0/l0;->b:J

    .line 55
    .line 56
    iput-wide p1, p0, Lp1/A0;->L:J

    .line 57
    .line 58
    const/4 p1, 0x1

    .line 59
    iput-boolean p1, p0, Lp1/A0;->U:Z

    .line 60
    .line 61
    new-instance p1, Lp1/z0;

    .line 62
    .line 63
    invoke-direct {p1, p0}, Lp1/z0;-><init>(Lp1/A0;)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lp1/A0;->W:Lp1/z0;

    .line 67
    .line 68
    return-void
.end method


# virtual methods
.method public final a([F)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp1/A0;->m()[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1, p0}, LV0/T;->e([F[F)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final b(LU0/b;Z)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lp1/A0;->l()[F

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lp1/A0;->m()[F

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    :goto_0
    iget-boolean p0, p0, Lp1/A0;->U:Z

    .line 13
    .line 14
    if-nez p0, :cond_2

    .line 15
    .line 16
    if-nez p2, :cond_1

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    iput p0, p1, LU0/b;->a:F

    .line 20
    .line 21
    iput p0, p1, LU0/b;->b:F

    .line 22
    .line 23
    iput p0, p1, LU0/b;->c:F

    .line 24
    .line 25
    iput p0, p1, LU0/b;->d:F

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-static {p2, p1}, LV0/T;->c([FLU0/b;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    return-void
.end method

.method public final c(JZ)J
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lp1/A0;->l()[F

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    if-nez p3, :cond_1

    .line 8
    .line 9
    const-wide p0, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    return-wide p0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lp1/A0;->m()[F

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    :cond_1
    iget-boolean p0, p0, Lp1/A0;->U:Z

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    return-wide p1

    .line 24
    :cond_2
    invoke-static {p1, p2, p3}, LV0/T;->b(J[F)J

    .line 25
    .line 26
    .line 27
    move-result-wide p0

    .line 28
    return-wide p0
.end method

.method public final d(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/A0;->f:J

    .line 2
    .line 3
    invoke-static {p1, p2, v0, v1}, LO1/l;->b(JJ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 10
    .line 11
    iget-boolean v1, v0, Landroidx/compose/ui/platform/a;->x:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    const/high16 v1, -0x3f800000    # -4.0f

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/a;->R(F)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-wide p1, p0, Lp1/A0;->f:J

    .line 21
    .line 22
    iget-boolean p1, p0, Lp1/A0;->k:Z

    .line 23
    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    iget-boolean p1, p0, Lp1/A0;->g:Z

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 31
    .line 32
    .line 33
    iget-boolean p1, p0, Lp1/A0;->k:Z

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    if-eq p2, p1, :cond_1

    .line 37
    .line 38
    iput-boolean p2, p0, Lp1/A0;->k:Z

    .line 39
    .line 40
    invoke-virtual {v0, p0, p2}, Landroidx/compose/ui/platform/a;->A(Lo1/p0;Z)V

    .line 41
    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public final destroy()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lp1/A0;->d:Loi/p;

    .line 3
    .line 4
    iput-object v0, p0, Lp1/A0;->e:Lo1/d0$f;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lp1/A0;->g:Z

    .line 8
    .line 9
    iget-boolean v0, p0, Lp1/A0;->k:Z

    .line 10
    .line 11
    iget-object v1, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lp1/A0;->k:Z

    .line 17
    .line 18
    invoke-virtual {v1, p0, v0}, Landroidx/compose/ui/platform/a;->A(Lo1/p0;Z)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object v0, p0, Lp1/A0;->b:LV0/I;

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 26
    .line 27
    invoke-interface {v0, v2}, LV0/I;->a(LY0/e;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-object v0, v1, Landroidx/compose/ui/platform/a;->X0:LQg/b;

    .line 31
    .line 32
    iget-object v2, v0, LQg/b;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/lang/ref/ReferenceQueue;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/ref/ReferenceQueue;->poll()Ljava/lang/ref/Reference;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-object v3, v0, LQg/b;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v3, LB0/c;

    .line 43
    .line 44
    if-eqz v2, :cond_2

    .line 45
    .line 46
    invoke-virtual {v3, v2}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    :cond_2
    if-nez v2, :cond_1

    .line 50
    .line 51
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 52
    .line 53
    iget-object v0, v0, LQg/b;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Ljava/lang/ref/ReferenceQueue;

    .line 56
    .line 57
    invoke-direct {v2, p0, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object v0, v1, Landroidx/compose/ui/platform/a;->i0:LF/H;

    .line 64
    .line 65
    invoke-virtual {v0, p0}, LF/H;->k(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    :cond_3
    return-void
.end method

.method public final e(LV0/c0;)V
    .locals 14

    .line 1
    iget v0, p1, LV0/c0;->a:I

    .line 2
    .line 3
    iget v1, p0, Lp1/A0;->H:I

    .line 4
    .line 5
    or-int/2addr v0, v1

    .line 6
    iget-object v1, p1, LV0/c0;->V:LO1/n;

    .line 7
    .line 8
    iput-object v1, p0, Lp1/A0;->x:LO1/n;

    .line 9
    .line 10
    iget-object v1, p1, LV0/c0;->U:LO1/c;

    .line 11
    .line 12
    iput-object v1, p0, Lp1/A0;->l:LO1/c;

    .line 13
    .line 14
    and-int/lit16 v1, v0, 0x1000

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-wide v2, p1, LV0/c0;->H:J

    .line 19
    .line 20
    iput-wide v2, p0, Lp1/A0;->L:J

    .line 21
    .line 22
    :cond_0
    and-int/lit8 v2, v0, 0x1

    .line 23
    .line 24
    if-eqz v2, :cond_2

    .line 25
    .line 26
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 27
    .line 28
    iget v3, p1, LV0/c0;->b:F

    .line 29
    .line 30
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 31
    .line 32
    iget v4, v2, LY0/h;->j:F

    .line 33
    .line 34
    cmpg-float v4, v4, v3

    .line 35
    .line 36
    if-nez v4, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iput v3, v2, LY0/h;->j:F

    .line 40
    .line 41
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Landroid/graphics/RenderNode;->setScaleX(F)Z

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    and-int/lit8 v2, v0, 0x2

    .line 47
    .line 48
    if-eqz v2, :cond_4

    .line 49
    .line 50
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 51
    .line 52
    iget v3, p1, LV0/c0;->c:F

    .line 53
    .line 54
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 55
    .line 56
    iget v4, v2, LY0/h;->k:F

    .line 57
    .line 58
    cmpg-float v4, v4, v3

    .line 59
    .line 60
    if-nez v4, :cond_3

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_3
    iput v3, v2, LY0/h;->k:F

    .line 64
    .line 65
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Landroid/graphics/RenderNode;->setScaleY(F)Z

    .line 68
    .line 69
    .line 70
    :cond_4
    :goto_1
    and-int/lit8 v2, v0, 0x4

    .line 71
    .line 72
    if-eqz v2, :cond_5

    .line 73
    .line 74
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 75
    .line 76
    iget v3, p1, LV0/c0;->d:F

    .line 77
    .line 78
    invoke-virtual {v2, v3}, LY0/e;->h(F)V

    .line 79
    .line 80
    .line 81
    :cond_5
    and-int/lit8 v2, v0, 0x8

    .line 82
    .line 83
    if-eqz v2, :cond_7

    .line 84
    .line 85
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 86
    .line 87
    iget v3, p1, LV0/c0;->e:F

    .line 88
    .line 89
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 90
    .line 91
    iget v4, v2, LY0/h;->l:F

    .line 92
    .line 93
    cmpg-float v4, v4, v3

    .line 94
    .line 95
    if-nez v4, :cond_6

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_6
    iput v3, v2, LY0/h;->l:F

    .line 99
    .line 100
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 101
    .line 102
    invoke-virtual {v2, v3}, Landroid/graphics/RenderNode;->setTranslationX(F)Z

    .line 103
    .line 104
    .line 105
    :cond_7
    :goto_2
    and-int/lit8 v2, v0, 0x10

    .line 106
    .line 107
    if-eqz v2, :cond_9

    .line 108
    .line 109
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 110
    .line 111
    iget v3, p1, LV0/c0;->f:F

    .line 112
    .line 113
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 114
    .line 115
    iget v4, v2, LY0/h;->m:F

    .line 116
    .line 117
    cmpg-float v4, v4, v3

    .line 118
    .line 119
    if-nez v4, :cond_8

    .line 120
    .line 121
    goto :goto_3

    .line 122
    :cond_8
    iput v3, v2, LY0/h;->m:F

    .line 123
    .line 124
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 125
    .line 126
    invoke-virtual {v2, v3}, Landroid/graphics/RenderNode;->setTranslationY(F)Z

    .line 127
    .line 128
    .line 129
    :cond_9
    :goto_3
    and-int/lit8 v2, v0, 0x20

    .line 130
    .line 131
    const/4 v3, 0x0

    .line 132
    const/4 v4, 0x1

    .line 133
    if-eqz v2, :cond_b

    .line 134
    .line 135
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 136
    .line 137
    iget v5, p1, LV0/c0;->g:F

    .line 138
    .line 139
    iget-object v6, v2, LY0/e;->a:LY0/h;

    .line 140
    .line 141
    iget v7, v6, LY0/h;->n:F

    .line 142
    .line 143
    cmpg-float v7, v7, v5

    .line 144
    .line 145
    if-nez v7, :cond_a

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_a
    iput v5, v6, LY0/h;->n:F

    .line 149
    .line 150
    iget-object v6, v6, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 151
    .line 152
    invoke-virtual {v6, v5}, Landroid/graphics/RenderNode;->setElevation(F)Z

    .line 153
    .line 154
    .line 155
    iput-boolean v4, v2, LY0/e;->g:Z

    .line 156
    .line 157
    invoke-virtual {v2}, LY0/e;->a()V

    .line 158
    .line 159
    .line 160
    :goto_4
    iget v2, p1, LV0/c0;->g:F

    .line 161
    .line 162
    cmpl-float v2, v2, v3

    .line 163
    .line 164
    if-lez v2, :cond_b

    .line 165
    .line 166
    iget-boolean v2, p0, Lp1/A0;->V:Z

    .line 167
    .line 168
    if-nez v2, :cond_b

    .line 169
    .line 170
    iget-object v2, p0, Lp1/A0;->e:Lo1/d0$f;

    .line 171
    .line 172
    if-eqz v2, :cond_b

    .line 173
    .line 174
    invoke-virtual {v2}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    :cond_b
    and-int/lit8 v2, v0, 0x40

    .line 178
    .line 179
    if-eqz v2, :cond_c

    .line 180
    .line 181
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 182
    .line 183
    iget-wide v5, p1, LV0/c0;->h:J

    .line 184
    .line 185
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 186
    .line 187
    iget-wide v7, v2, LY0/h;->o:J

    .line 188
    .line 189
    invoke-static {v5, v6, v7, v8}, LV0/y;->c(JJ)Z

    .line 190
    .line 191
    .line 192
    move-result v7

    .line 193
    if-nez v7, :cond_c

    .line 194
    .line 195
    iput-wide v5, v2, LY0/h;->o:J

    .line 196
    .line 197
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 198
    .line 199
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 200
    .line 201
    .line 202
    move-result v5

    .line 203
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setAmbientShadowColor(I)Z

    .line 204
    .line 205
    .line 206
    :cond_c
    and-int/lit16 v2, v0, 0x80

    .line 207
    .line 208
    if-eqz v2, :cond_d

    .line 209
    .line 210
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 211
    .line 212
    iget-wide v5, p1, LV0/c0;->j:J

    .line 213
    .line 214
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 215
    .line 216
    iget-wide v7, v2, LY0/h;->p:J

    .line 217
    .line 218
    invoke-static {v5, v6, v7, v8}, LV0/y;->c(JJ)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    if-nez v7, :cond_d

    .line 223
    .line 224
    iput-wide v5, v2, LY0/h;->p:J

    .line 225
    .line 226
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 227
    .line 228
    invoke-static {v5, v6}, LF3/m;->L(J)I

    .line 229
    .line 230
    .line 231
    move-result v5

    .line 232
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setSpotShadowColor(I)Z

    .line 233
    .line 234
    .line 235
    :cond_d
    and-int/lit16 v2, v0, 0x400

    .line 236
    .line 237
    if-eqz v2, :cond_f

    .line 238
    .line 239
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 240
    .line 241
    iget v5, p1, LV0/c0;->x:F

    .line 242
    .line 243
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 244
    .line 245
    iget v6, v2, LY0/h;->s:F

    .line 246
    .line 247
    cmpg-float v6, v6, v5

    .line 248
    .line 249
    if-nez v6, :cond_e

    .line 250
    .line 251
    goto :goto_5

    .line 252
    :cond_e
    iput v5, v2, LY0/h;->s:F

    .line 253
    .line 254
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 255
    .line 256
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setRotationZ(F)Z

    .line 257
    .line 258
    .line 259
    :cond_f
    :goto_5
    and-int/lit16 v2, v0, 0x100

    .line 260
    .line 261
    if-eqz v2, :cond_11

    .line 262
    .line 263
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 264
    .line 265
    iget v5, p1, LV0/c0;->k:F

    .line 266
    .line 267
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 268
    .line 269
    iget v6, v2, LY0/h;->q:F

    .line 270
    .line 271
    cmpg-float v6, v6, v5

    .line 272
    .line 273
    if-nez v6, :cond_10

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :cond_10
    iput v5, v2, LY0/h;->q:F

    .line 277
    .line 278
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 279
    .line 280
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setRotationX(F)Z

    .line 281
    .line 282
    .line 283
    :cond_11
    :goto_6
    and-int/lit16 v2, v0, 0x200

    .line 284
    .line 285
    if-eqz v2, :cond_13

    .line 286
    .line 287
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 288
    .line 289
    iget v5, p1, LV0/c0;->l:F

    .line 290
    .line 291
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 292
    .line 293
    iget v6, v2, LY0/h;->r:F

    .line 294
    .line 295
    cmpg-float v6, v6, v5

    .line 296
    .line 297
    if-nez v6, :cond_12

    .line 298
    .line 299
    goto :goto_7

    .line 300
    :cond_12
    iput v5, v2, LY0/h;->r:F

    .line 301
    .line 302
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 303
    .line 304
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setRotationY(F)Z

    .line 305
    .line 306
    .line 307
    :cond_13
    :goto_7
    and-int/lit16 v2, v0, 0x800

    .line 308
    .line 309
    if-eqz v2, :cond_15

    .line 310
    .line 311
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 312
    .line 313
    iget v5, p1, LV0/c0;->y:F

    .line 314
    .line 315
    iget-object v2, v2, LY0/e;->a:LY0/h;

    .line 316
    .line 317
    iget v6, v2, LY0/h;->t:F

    .line 318
    .line 319
    cmpg-float v6, v6, v5

    .line 320
    .line 321
    if-nez v6, :cond_14

    .line 322
    .line 323
    goto :goto_8

    .line 324
    :cond_14
    iput v5, v2, LY0/h;->t:F

    .line 325
    .line 326
    iget-object v2, v2, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 327
    .line 328
    invoke-virtual {v2, v5}, Landroid/graphics/RenderNode;->setCameraDistance(F)Z

    .line 329
    .line 330
    .line 331
    :cond_15
    :goto_8
    if-eqz v1, :cond_18

    .line 332
    .line 333
    iget-wide v1, p0, Lp1/A0;->L:J

    .line 334
    .line 335
    sget-wide v5, LV0/l0;->b:J

    .line 336
    .line 337
    invoke-static {v1, v2, v5, v6}, LV0/l0;->a(JJ)Z

    .line 338
    .line 339
    .line 340
    move-result v1

    .line 341
    const-wide v5, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    if-eqz v1, :cond_16

    .line 347
    .line 348
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 349
    .line 350
    iget-wide v7, v1, LY0/e;->v:J

    .line 351
    .line 352
    invoke-static {v7, v8, v5, v6}, LU0/c;->b(JJ)Z

    .line 353
    .line 354
    .line 355
    move-result v2

    .line 356
    if-nez v2, :cond_18

    .line 357
    .line 358
    iput-wide v5, v1, LY0/e;->v:J

    .line 359
    .line 360
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 361
    .line 362
    iget-object v1, v1, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 363
    .line 364
    invoke-virtual {v1}, Landroid/graphics/RenderNode;->resetPivot()Z

    .line 365
    .line 366
    .line 367
    goto :goto_9

    .line 368
    :cond_16
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 369
    .line 370
    iget-wide v7, p0, Lp1/A0;->L:J

    .line 371
    .line 372
    invoke-static {v7, v8}, LV0/l0;->b(J)F

    .line 373
    .line 374
    .line 375
    move-result v2

    .line 376
    iget-wide v7, p0, Lp1/A0;->f:J

    .line 377
    .line 378
    const/16 v9, 0x20

    .line 379
    .line 380
    shr-long/2addr v7, v9

    .line 381
    long-to-int v7, v7

    .line 382
    int-to-float v7, v7

    .line 383
    mul-float/2addr v2, v7

    .line 384
    iget-wide v7, p0, Lp1/A0;->L:J

    .line 385
    .line 386
    invoke-static {v7, v8}, LV0/l0;->c(J)F

    .line 387
    .line 388
    .line 389
    move-result v7

    .line 390
    iget-wide v10, p0, Lp1/A0;->f:J

    .line 391
    .line 392
    const-wide v12, 0xffffffffL

    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    and-long/2addr v10, v12

    .line 398
    long-to-int v8, v10

    .line 399
    int-to-float v8, v8

    .line 400
    mul-float/2addr v7, v8

    .line 401
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 402
    .line 403
    .line 404
    move-result v2

    .line 405
    int-to-long v10, v2

    .line 406
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    int-to-long v7, v2

    .line 411
    shl-long/2addr v10, v9

    .line 412
    and-long/2addr v7, v12

    .line 413
    or-long/2addr v7, v10

    .line 414
    iget-wide v10, v1, LY0/e;->v:J

    .line 415
    .line 416
    invoke-static {v10, v11, v7, v8}, LU0/c;->b(JJ)Z

    .line 417
    .line 418
    .line 419
    move-result v2

    .line 420
    if-nez v2, :cond_18

    .line 421
    .line 422
    iput-wide v7, v1, LY0/e;->v:J

    .line 423
    .line 424
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 425
    .line 426
    const-wide v10, 0x7fffffff7fffffffL

    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    and-long/2addr v10, v7

    .line 432
    cmp-long v2, v10, v5

    .line 433
    .line 434
    iget-object v1, v1, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 435
    .line 436
    if-nez v2, :cond_17

    .line 437
    .line 438
    invoke-virtual {v1}, Landroid/graphics/RenderNode;->resetPivot()Z

    .line 439
    .line 440
    .line 441
    goto :goto_9

    .line 442
    :cond_17
    shr-long v5, v7, v9

    .line 443
    .line 444
    long-to-int v2, v5

    .line 445
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    invoke-virtual {v1, v2}, Landroid/graphics/RenderNode;->setPivotX(F)Z

    .line 450
    .line 451
    .line 452
    and-long v5, v7, v12

    .line 453
    .line 454
    long-to-int v2, v5

    .line 455
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 456
    .line 457
    .line 458
    move-result v2

    .line 459
    invoke-virtual {v1, v2}, Landroid/graphics/RenderNode;->setPivotY(F)Z

    .line 460
    .line 461
    .line 462
    :cond_18
    :goto_9
    and-int/lit16 v1, v0, 0x4000

    .line 463
    .line 464
    if-eqz v1, :cond_19

    .line 465
    .line 466
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 467
    .line 468
    iget-boolean v2, p1, LV0/c0;->M:Z

    .line 469
    .line 470
    invoke-virtual {v1, v2}, LY0/e;->i(Z)V

    .line 471
    .line 472
    .line 473
    :cond_19
    const/high16 v1, 0x20000

    .line 474
    .line 475
    and-int/2addr v1, v0

    .line 476
    if-eqz v1, :cond_1a

    .line 477
    .line 478
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 479
    .line 480
    iget-object v2, p1, LV0/c0;->W:LV0/b0;

    .line 481
    .line 482
    invoke-virtual {v1, v2}, LY0/e;->j(LV0/b0;)V

    .line 483
    .line 484
    .line 485
    :cond_1a
    const/high16 v1, 0x40000

    .line 486
    .line 487
    and-int/2addr v1, v0

    .line 488
    if-eqz v1, :cond_1b

    .line 489
    .line 490
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 491
    .line 492
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 493
    .line 494
    :cond_1b
    const/high16 v1, 0x80000

    .line 495
    .line 496
    and-int/2addr v1, v0

    .line 497
    if-eqz v1, :cond_1e

    .line 498
    .line 499
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 500
    .line 501
    iget v2, p1, LV0/c0;->X:I

    .line 502
    .line 503
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 504
    .line 505
    iget v5, v1, LY0/h;->i:I

    .line 506
    .line 507
    if-ne v5, v2, :cond_1c

    .line 508
    .line 509
    goto :goto_a

    .line 510
    :cond_1c
    iput v2, v1, LY0/h;->i:I

    .line 511
    .line 512
    iget-object v5, v1, LY0/h;->e:Landroid/graphics/Paint;

    .line 513
    .line 514
    if-nez v5, :cond_1d

    .line 515
    .line 516
    new-instance v5, Landroid/graphics/Paint;

    .line 517
    .line 518
    invoke-direct {v5}, Landroid/graphics/Paint;-><init>()V

    .line 519
    .line 520
    .line 521
    iput-object v5, v1, LY0/h;->e:Landroid/graphics/Paint;

    .line 522
    .line 523
    :cond_1d
    invoke-static {v2}, LV0/a;->a(I)Landroid/graphics/BlendMode;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setBlendMode(Landroid/graphics/BlendMode;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v1}, LY0/h;->f()V

    .line 531
    .line 532
    .line 533
    :cond_1e
    :goto_a
    const v1, 0x8000

    .line 534
    .line 535
    .line 536
    and-int/2addr v1, v0

    .line 537
    const/4 v2, 0x0

    .line 538
    if-eqz v1, :cond_23

    .line 539
    .line 540
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 541
    .line 542
    iget v5, p1, LV0/c0;->Q:I

    .line 543
    .line 544
    if-nez v5, :cond_1f

    .line 545
    .line 546
    move v6, v2

    .line 547
    goto :goto_b

    .line 548
    :cond_1f
    if-ne v5, v4, :cond_20

    .line 549
    .line 550
    move v6, v4

    .line 551
    goto :goto_b

    .line 552
    :cond_20
    const/4 v6, 0x2

    .line 553
    if-ne v5, v6, :cond_22

    .line 554
    .line 555
    :goto_b
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 556
    .line 557
    iget v5, v1, LY0/h;->y:I

    .line 558
    .line 559
    if-ne v5, v6, :cond_21

    .line 560
    .line 561
    goto :goto_c

    .line 562
    :cond_21
    iput v6, v1, LY0/h;->y:I

    .line 563
    .line 564
    invoke-virtual {v1}, LY0/h;->f()V

    .line 565
    .line 566
    .line 567
    goto :goto_c

    .line 568
    :cond_22
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 569
    .line 570
    const-string p1, "Not supported composition strategy"

    .line 571
    .line 572
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 573
    .line 574
    .line 575
    throw p0

    .line 576
    :cond_23
    :goto_c
    and-int/lit16 v1, v0, 0x1f1b

    .line 577
    .line 578
    if-eqz v1, :cond_24

    .line 579
    .line 580
    iput-boolean v4, p0, Lp1/A0;->Q:Z

    .line 581
    .line 582
    iput-boolean v4, p0, Lp1/A0;->T:Z

    .line 583
    .line 584
    :cond_24
    iget-object v1, p0, Lp1/A0;->M:LV0/U;

    .line 585
    .line 586
    iget-object v5, p1, LV0/c0;->Y:LV0/U;

    .line 587
    .line 588
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 589
    .line 590
    .line 591
    move-result v1

    .line 592
    if-nez v1, :cond_26

    .line 593
    .line 594
    iget-object v1, p1, LV0/c0;->Y:LV0/U;

    .line 595
    .line 596
    iput-object v1, p0, Lp1/A0;->M:LV0/U;

    .line 597
    .line 598
    if-nez v1, :cond_25

    .line 599
    .line 600
    goto :goto_d

    .line 601
    :cond_25
    iget-object v2, p0, Lp1/A0;->a:LY0/e;

    .line 602
    .line 603
    invoke-static {v2, v1}, LY0/g;->b(LY0/e;LV0/U;)V

    .line 604
    .line 605
    .line 606
    instance-of v1, v1, LV0/U$a;

    .line 607
    .line 608
    if-eqz v1, :cond_27

    .line 609
    .line 610
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 611
    .line 612
    const/16 v2, 0x21

    .line 613
    .line 614
    if-ge v1, v2, :cond_27

    .line 615
    .line 616
    iget-object v1, p0, Lp1/A0;->e:Lo1/d0$f;

    .line 617
    .line 618
    if-eqz v1, :cond_27

    .line 619
    .line 620
    invoke-virtual {v1}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 621
    .line 622
    .line 623
    goto :goto_d

    .line 624
    :cond_26
    move v4, v2

    .line 625
    :cond_27
    :goto_d
    iget p1, p1, LV0/c0;->a:I

    .line 626
    .line 627
    iput p1, p0, Lp1/A0;->H:I

    .line 628
    .line 629
    if-nez v0, :cond_28

    .line 630
    .line 631
    if-eqz v4, :cond_2a

    .line 632
    .line 633
    :cond_28
    iget-object p0, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 634
    .line 635
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 636
    .line 637
    .line 638
    move-result-object p1

    .line 639
    if-eqz p1, :cond_29

    .line 640
    .line 641
    invoke-interface {p1, p0, p0}, Landroid/view/ViewParent;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 642
    .line 643
    .line 644
    :cond_29
    iget-boolean p1, p0, Landroidx/compose/ui/platform/a;->x:Z

    .line 645
    .line 646
    if-eqz p1, :cond_2a

    .line 647
    .line 648
    invoke-virtual {p0, v3}, Landroidx/compose/ui/platform/a;->R(F)V

    .line 649
    .line 650
    .line 651
    :cond_2a
    return-void
.end method

.method public final f(LV0/x;LY0/e;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lp1/A0;->k()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lp1/A0;->a:LY0/e;

    .line 5
    .line 6
    iget-object v0, v0, LY0/e;->a:LY0/h;

    .line 7
    .line 8
    iget v0, v0, LY0/h;->n:F

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    cmpl-float v0, v0, v1

    .line 12
    .line 13
    if-lez v0, :cond_0

    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iput-boolean v0, p0, Lp1/A0;->V:Z

    .line 19
    .line 20
    iget-object v0, p0, Lp1/A0;->y:LX0/a;

    .line 21
    .line 22
    iget-object v1, v0, LX0/a;->b:LX0/a$b;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, LX0/a$b;->e(LV0/x;)V

    .line 25
    .line 26
    .line 27
    iput-object p2, v1, LX0/a$b;->b:LY0/e;

    .line 28
    .line 29
    iget-object p0, p0, Lp1/A0;->a:LY0/e;

    .line 30
    .line 31
    invoke-static {v0, p0}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final g(J)Z
    .locals 21

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-wide v2, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long v2, p1, v2

    .line 16
    .line 17
    long-to-int v0, v2

    .line 18
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    move-object/from16 v0, p0

    .line 23
    .line 24
    iget-object v0, v0, Lp1/A0;->a:LY0/e;

    .line 25
    .line 26
    iget-boolean v3, v0, LY0/e;->w:Z

    .line 27
    .line 28
    if-eqz v3, :cond_b

    .line 29
    .line 30
    invoke-virtual {v0}, LY0/e;->e()LV0/U;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v3, v0, LV0/U$b;

    .line 35
    .line 36
    if-eqz v3, :cond_0

    .line 37
    .line 38
    check-cast v0, LV0/U$b;

    .line 39
    .line 40
    iget-object v0, v0, LV0/U$b;->a:LU0/d;

    .line 41
    .line 42
    iget v3, v0, LU0/d;->a:F

    .line 43
    .line 44
    cmpg-float v3, v3, v1

    .line 45
    .line 46
    if-gtz v3, :cond_8

    .line 47
    .line 48
    iget v3, v0, LU0/d;->c:F

    .line 49
    .line 50
    cmpg-float v1, v1, v3

    .line 51
    .line 52
    if-gez v1, :cond_8

    .line 53
    .line 54
    iget v1, v0, LU0/d;->b:F

    .line 55
    .line 56
    cmpg-float v1, v1, v2

    .line 57
    .line 58
    if-gtz v1, :cond_8

    .line 59
    .line 60
    iget v0, v0, LU0/d;->d:F

    .line 61
    .line 62
    cmpg-float v0, v2, v0

    .line 63
    .line 64
    if-gez v0, :cond_8

    .line 65
    .line 66
    goto/16 :goto_0

    .line 67
    .line 68
    :cond_0
    instance-of v3, v0, LV0/U$c;

    .line 69
    .line 70
    if-eqz v3, :cond_9

    .line 71
    .line 72
    check-cast v0, LV0/U$c;

    .line 73
    .line 74
    iget-object v0, v0, LV0/U$c;->a:LU0/e;

    .line 75
    .line 76
    iget v3, v0, LU0/e;->a:F

    .line 77
    .line 78
    cmpg-float v3, v1, v3

    .line 79
    .line 80
    if-ltz v3, :cond_8

    .line 81
    .line 82
    iget v3, v0, LU0/e;->c:F

    .line 83
    .line 84
    cmpl-float v4, v1, v3

    .line 85
    .line 86
    if-gez v4, :cond_8

    .line 87
    .line 88
    iget v4, v0, LU0/e;->b:F

    .line 89
    .line 90
    cmpg-float v5, v2, v4

    .line 91
    .line 92
    if-ltz v5, :cond_8

    .line 93
    .line 94
    iget v5, v0, LU0/e;->d:F

    .line 95
    .line 96
    cmpl-float v6, v2, v5

    .line 97
    .line 98
    if-ltz v6, :cond_1

    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :cond_1
    iget-wide v6, v0, LU0/e;->e:J

    .line 103
    .line 104
    const/16 v8, 0x20

    .line 105
    .line 106
    shr-long v9, v6, v8

    .line 107
    .line 108
    long-to-int v9, v9

    .line 109
    invoke-static {v9}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 110
    .line 111
    .line 112
    move-result v10

    .line 113
    iget-wide v11, v0, LU0/e;->f:J

    .line 114
    .line 115
    shr-long v13, v11, v8

    .line 116
    .line 117
    long-to-int v13, v13

    .line 118
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    add-float/2addr v14, v10

    .line 123
    invoke-virtual {v0}, LU0/e;->b()F

    .line 124
    .line 125
    .line 126
    move-result v10

    .line 127
    cmpg-float v10, v14, v10

    .line 128
    .line 129
    if-gtz v10, :cond_7

    .line 130
    .line 131
    iget-wide v14, v0, LU0/e;->h:J

    .line 132
    .line 133
    move/from16 p0, v8

    .line 134
    .line 135
    move v10, v9

    .line 136
    shr-long v8, v14, p0

    .line 137
    .line 138
    long-to-int v8, v8

    .line 139
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 140
    .line 141
    .line 142
    move-result v9

    .line 143
    move/from16 v16, v1

    .line 144
    .line 145
    move/from16 p1, v2

    .line 146
    .line 147
    iget-wide v1, v0, LU0/e;->g:J

    .line 148
    .line 149
    move-wide/from16 v17, v1

    .line 150
    .line 151
    shr-long v1, v17, p0

    .line 152
    .line 153
    long-to-int v1, v1

    .line 154
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    add-float/2addr v2, v9

    .line 159
    invoke-virtual {v0}, LU0/e;->b()F

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    cmpg-float v2, v2, v9

    .line 164
    .line 165
    if-gtz v2, :cond_6

    .line 166
    .line 167
    const-wide v19, 0xffffffffL

    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    and-long v6, v6, v19

    .line 173
    .line 174
    long-to-int v2, v6

    .line 175
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    and-long v14, v14, v19

    .line 180
    .line 181
    long-to-int v7, v14

    .line 182
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    add-float/2addr v9, v6

    .line 187
    invoke-virtual {v0}, LU0/e;->a()F

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    cmpg-float v6, v9, v6

    .line 192
    .line 193
    if-gtz v6, :cond_6

    .line 194
    .line 195
    and-long v11, v11, v19

    .line 196
    .line 197
    long-to-int v6, v11

    .line 198
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    and-long v11, v17, v19

    .line 203
    .line 204
    long-to-int v11, v11

    .line 205
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 206
    .line 207
    .line 208
    move-result v12

    .line 209
    add-float/2addr v12, v9

    .line 210
    invoke-virtual {v0}, LU0/e;->a()F

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    cmpg-float v9, v12, v9

    .line 215
    .line 216
    if-gtz v9, :cond_6

    .line 217
    .line 218
    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 219
    .line 220
    .line 221
    move-result v9

    .line 222
    iget v10, v0, LU0/e;->a:F

    .line 223
    .line 224
    add-float/2addr v9, v10

    .line 225
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 226
    .line 227
    .line 228
    move-result v2

    .line 229
    add-float/2addr v2, v4

    .line 230
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 231
    .line 232
    .line 233
    move-result v12

    .line 234
    sub-float v12, v3, v12

    .line 235
    .line 236
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 237
    .line 238
    .line 239
    move-result v6

    .line 240
    add-float/2addr v4, v6

    .line 241
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    sub-float/2addr v3, v1

    .line 246
    invoke-static {v11}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    sub-float v1, v5, v1

    .line 251
    .line 252
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 253
    .line 254
    .line 255
    move-result v6

    .line 256
    sub-float/2addr v5, v6

    .line 257
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 258
    .line 259
    .line 260
    move-result v6

    .line 261
    add-float/2addr v6, v10

    .line 262
    cmpg-float v7, v16, v9

    .line 263
    .line 264
    if-gez v7, :cond_2

    .line 265
    .line 266
    cmpg-float v7, p1, v2

    .line 267
    .line 268
    if-gez v7, :cond_2

    .line 269
    .line 270
    iget-wide v5, v0, LU0/e;->e:J

    .line 271
    .line 272
    move v4, v2

    .line 273
    move v3, v9

    .line 274
    move/from16 v1, v16

    .line 275
    .line 276
    move/from16 v2, p1

    .line 277
    .line 278
    invoke-static/range {v1 .. v6}, Lp1/Z0;->b(FFFFJ)Z

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    goto/16 :goto_2

    .line 283
    .line 284
    :cond_2
    move/from16 v2, p1

    .line 285
    .line 286
    cmpg-float v7, v16, v6

    .line 287
    .line 288
    if-gez v7, :cond_3

    .line 289
    .line 290
    cmpl-float v7, v2, v5

    .line 291
    .line 292
    if-lez v7, :cond_3

    .line 293
    .line 294
    move v4, v5

    .line 295
    move v3, v6

    .line 296
    iget-wide v5, v0, LU0/e;->h:J

    .line 297
    .line 298
    move/from16 v1, v16

    .line 299
    .line 300
    invoke-static/range {v1 .. v6}, Lp1/Z0;->b(FFFFJ)Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    goto :goto_2

    .line 305
    :cond_3
    move v5, v3

    .line 306
    move v6, v4

    .line 307
    cmpl-float v3, v16, v12

    .line 308
    .line 309
    if-lez v3, :cond_4

    .line 310
    .line 311
    cmpg-float v3, v2, v6

    .line 312
    .line 313
    if-gez v3, :cond_4

    .line 314
    .line 315
    move v4, v6

    .line 316
    iget-wide v5, v0, LU0/e;->f:J

    .line 317
    .line 318
    move v3, v12

    .line 319
    move/from16 v1, v16

    .line 320
    .line 321
    invoke-static/range {v1 .. v6}, Lp1/Z0;->b(FFFFJ)Z

    .line 322
    .line 323
    .line 324
    move-result v0

    .line 325
    goto :goto_2

    .line 326
    :cond_4
    cmpl-float v3, v16, v5

    .line 327
    .line 328
    if-lez v3, :cond_5

    .line 329
    .line 330
    cmpl-float v3, v2, v1

    .line 331
    .line 332
    if-lez v3, :cond_5

    .line 333
    .line 334
    move v3, v5

    .line 335
    iget-wide v5, v0, LU0/e;->g:J

    .line 336
    .line 337
    move v4, v1

    .line 338
    move/from16 v1, v16

    .line 339
    .line 340
    invoke-static/range {v1 .. v6}, Lp1/Z0;->b(FFFFJ)Z

    .line 341
    .line 342
    .line 343
    move-result v0

    .line 344
    goto :goto_2

    .line 345
    :cond_5
    :goto_0
    const/4 v0, 0x1

    .line 346
    goto :goto_2

    .line 347
    :cond_6
    move/from16 v2, p1

    .line 348
    .line 349
    move/from16 v1, v16

    .line 350
    .line 351
    :cond_7
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-static {v3, v0}, LV0/X;->F(LV0/X;LU0/e;)V

    .line 356
    .line 357
    .line 358
    invoke-static {v3, v1, v2}, Lp1/Z0;->a(LV0/X;FF)Z

    .line 359
    .line 360
    .line 361
    move-result v0

    .line 362
    goto :goto_2

    .line 363
    :cond_8
    :goto_1
    const/4 v0, 0x0

    .line 364
    goto :goto_2

    .line 365
    :cond_9
    instance-of v3, v0, LV0/U$a;

    .line 366
    .line 367
    if-eqz v3, :cond_a

    .line 368
    .line 369
    check-cast v0, LV0/U$a;

    .line 370
    .line 371
    iget-object v0, v0, LV0/U$a;->a:LV0/k;

    .line 372
    .line 373
    invoke-static {v0, v1, v2}, Lp1/Z0;->a(LV0/X;FF)Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    :goto_2
    return v0

    .line 378
    :cond_a
    new-instance v0, Lai/n;

    .line 379
    .line 380
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 381
    .line 382
    .line 383
    throw v0

    .line 384
    :cond_b
    const/4 v0, 0x1

    .line 385
    return v0
.end method

.method public final getUnderlyingMatrix-sQKQjiQ()[F
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp1/A0;->m()[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final h(Loi/p;Lo1/d0$f;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lp1/A0;->b:LV0/I;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 6
    .line 7
    iget-boolean v1, v1, LY0/e;->s:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const-string v1, "layer should have been released before reuse"

    .line 12
    .line 13
    invoke-static {v1}, Ll1/a;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    invoke-interface {v0}, LV0/I;->c()LY0/e;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lp1/A0;->a:LY0/e;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lp1/A0;->g:Z

    .line 24
    .line 25
    iput-object p1, p0, Lp1/A0;->d:Loi/p;

    .line 26
    .line 27
    iput-object p2, p0, Lp1/A0;->e:Lo1/d0$f;

    .line 28
    .line 29
    iput-boolean v0, p0, Lp1/A0;->Q:Z

    .line 30
    .line 31
    iput-boolean v0, p0, Lp1/A0;->T:Z

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    iput-boolean p1, p0, Lp1/A0;->U:Z

    .line 35
    .line 36
    iget-object p1, p0, Lp1/A0;->h:[F

    .line 37
    .line 38
    invoke-static {p1}, LV0/T;->d([F)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lp1/A0;->j:[F

    .line 42
    .line 43
    if-eqz p1, :cond_1

    .line 44
    .line 45
    invoke-static {p1}, LV0/T;->d([F)V

    .line 46
    .line 47
    .line 48
    :cond_1
    sget-wide p1, LV0/l0;->b:J

    .line 49
    .line 50
    iput-wide p1, p0, Lp1/A0;->L:J

    .line 51
    .line 52
    iput-boolean v0, p0, Lp1/A0;->V:Z

    .line 53
    .line 54
    const p1, 0x7fffffff

    .line 55
    .line 56
    .line 57
    int-to-long p1, p1

    .line 58
    const/16 v1, 0x20

    .line 59
    .line 60
    shl-long v1, p1, v1

    .line 61
    .line 62
    const-wide v3, 0xffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    and-long/2addr p1, v3

    .line 68
    or-long/2addr p1, v1

    .line 69
    iput-wide p1, p0, Lp1/A0;->f:J

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    iput-object p1, p0, Lp1/A0;->M:LV0/U;

    .line 73
    .line 74
    iput v0, p0, Lp1/A0;->H:I

    .line 75
    .line 76
    return-void

    .line 77
    :cond_2
    const-string p0, "currently reuse is only supported when we manage the layer lifecycle"

    .line 78
    .line 79
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    throw p0
.end method

.method public final i([F)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lp1/A0;->l()[F

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p0}, LV0/T;->e([F[F)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final invalidate()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lp1/A0;->k:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lp1/A0;->g:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 12
    .line 13
    .line 14
    iget-boolean v1, p0, Lp1/A0;->k:Z

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    if-eq v2, v1, :cond_0

    .line 18
    .line 19
    iput-boolean v2, p0, Lp1/A0;->k:Z

    .line 20
    .line 21
    invoke-virtual {v0, p0, v2}, Landroidx/compose/ui/platform/a;->A(Lo1/p0;Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final j(J)V
    .locals 9

    .line 1
    iget-object v0, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/compose/ui/platform/a;->x:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/high16 v1, -0x3f800000    # -4.0f

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/a;->R(F)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lp1/A0;->a:LY0/e;

    .line 13
    .line 14
    iget-wide v1, p0, LY0/e;->t:J

    .line 15
    .line 16
    invoke-static {v1, v2, p1, p2}, LO1/j;->b(JJ)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    iput-wide p1, p0, LY0/e;->t:J

    .line 23
    .line 24
    iget-wide v1, p0, LY0/e;->u:J

    .line 25
    .line 26
    const/16 v3, 0x20

    .line 27
    .line 28
    shr-long v4, p1, v3

    .line 29
    .line 30
    long-to-int v4, v4

    .line 31
    const-wide v5, 0xffffffffL

    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    and-long/2addr p1, v5

    .line 37
    long-to-int p1, p1

    .line 38
    iget-object p0, p0, LY0/e;->a:LY0/h;

    .line 39
    .line 40
    shr-long v7, v1, v3

    .line 41
    .line 42
    long-to-int p2, v7

    .line 43
    add-int/2addr p2, v4

    .line 44
    and-long/2addr v5, v1

    .line 45
    long-to-int v3, v5

    .line 46
    add-int/2addr v3, p1

    .line 47
    iget-object v5, p0, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 48
    .line 49
    invoke-virtual {v5, v4, p1, p2, v3}, Landroid/graphics/RenderNode;->setPosition(IIII)Z

    .line 50
    .line 51
    .line 52
    invoke-static {v1, v2}, LO1/m;->c(J)J

    .line 53
    .line 54
    .line 55
    move-result-wide p1

    .line 56
    iput-wide p1, p0, LY0/h;->d:J

    .line 57
    .line 58
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    invoke-interface {p0, v0, v0}, Landroid/view/ViewParent;->onDescendantInvalidated(Landroid/view/View;Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    return-void
.end method

.method public final k()V
    .locals 12

    .line 1
    iget-object v0, p0, Lp1/A0;->c:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    iget-boolean v1, v0, Landroidx/compose/ui/platform/a;->x:Z

    .line 4
    .line 5
    iget-boolean v1, p0, Lp1/A0;->k:Z

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-wide v1, p0, Lp1/A0;->L:J

    .line 10
    .line 11
    sget-wide v3, LV0/l0;->b:J

    .line 12
    .line 13
    invoke-static {v1, v2, v3, v4}, LV0/l0;->a(JJ)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 20
    .line 21
    iget-wide v1, v1, LY0/e;->u:J

    .line 22
    .line 23
    iget-wide v3, p0, Lp1/A0;->f:J

    .line 24
    .line 25
    invoke-static {v1, v2, v3, v4}, LO1/l;->b(JJ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Lp1/A0;->a:LY0/e;

    .line 32
    .line 33
    iget-wide v2, p0, Lp1/A0;->L:J

    .line 34
    .line 35
    invoke-static {v2, v3}, LV0/l0;->b(J)F

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    iget-wide v3, p0, Lp1/A0;->f:J

    .line 40
    .line 41
    const/16 v5, 0x20

    .line 42
    .line 43
    shr-long/2addr v3, v5

    .line 44
    long-to-int v3, v3

    .line 45
    int-to-float v3, v3

    .line 46
    mul-float/2addr v2, v3

    .line 47
    iget-wide v3, p0, Lp1/A0;->L:J

    .line 48
    .line 49
    invoke-static {v3, v4}, LV0/l0;->c(J)F

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    iget-wide v6, p0, Lp1/A0;->f:J

    .line 54
    .line 55
    const-wide v8, 0xffffffffL

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    and-long/2addr v6, v8

    .line 61
    long-to-int v4, v6

    .line 62
    int-to-float v4, v4

    .line 63
    mul-float/2addr v3, v4

    .line 64
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    int-to-long v6, v2

    .line 69
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    int-to-long v2, v2

    .line 74
    shl-long/2addr v6, v5

    .line 75
    and-long/2addr v2, v8

    .line 76
    or-long/2addr v2, v6

    .line 77
    iget-wide v6, v1, LY0/e;->v:J

    .line 78
    .line 79
    invoke-static {v6, v7, v2, v3}, LU0/c;->b(JJ)Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-nez v4, :cond_1

    .line 84
    .line 85
    iput-wide v2, v1, LY0/e;->v:J

    .line 86
    .line 87
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 88
    .line 89
    const-wide v6, 0x7fffffff7fffffffL

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    and-long/2addr v6, v2

    .line 95
    const-wide v10, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    cmp-long v4, v6, v10

    .line 101
    .line 102
    iget-object v1, v1, LY0/h;->c:Landroid/graphics/RenderNode;

    .line 103
    .line 104
    if-nez v4, :cond_0

    .line 105
    .line 106
    invoke-virtual {v1}, Landroid/graphics/RenderNode;->resetPivot()Z

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_0
    shr-long v4, v2, v5

    .line 111
    .line 112
    long-to-int v4, v4

    .line 113
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    invoke-virtual {v1, v4}, Landroid/graphics/RenderNode;->setPivotX(F)Z

    .line 118
    .line 119
    .line 120
    and-long/2addr v2, v8

    .line 121
    long-to-int v2, v2

    .line 122
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 123
    .line 124
    .line 125
    move-result v2

    .line 126
    invoke-virtual {v1, v2}, Landroid/graphics/RenderNode;->setPivotY(F)Z

    .line 127
    .line 128
    .line 129
    :cond_1
    :goto_0
    iget-object v3, p0, Lp1/A0;->a:LY0/e;

    .line 130
    .line 131
    iget-object v4, p0, Lp1/A0;->l:LO1/c;

    .line 132
    .line 133
    iget-object v5, p0, Lp1/A0;->x:LO1/n;

    .line 134
    .line 135
    iget-wide v6, p0, Lp1/A0;->f:J

    .line 136
    .line 137
    iget-object v8, p0, Lp1/A0;->W:Lp1/z0;

    .line 138
    .line 139
    invoke-virtual/range {v3 .. v8}, LY0/e;->g(LO1/c;LO1/n;JLoi/l;)V

    .line 140
    .line 141
    .line 142
    iget-boolean v1, p0, Lp1/A0;->k:Z

    .line 143
    .line 144
    if-eqz v1, :cond_2

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    iput-boolean v1, p0, Lp1/A0;->k:Z

    .line 148
    .line 149
    invoke-virtual {v0, p0, v1}, Landroidx/compose/ui/platform/a;->A(Lo1/p0;Z)V

    .line 150
    .line 151
    .line 152
    :cond_2
    return-void
.end method

.method public final l()[F
    .locals 4

    .line 1
    iget-object v0, p0, Lp1/A0;->j:[F

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LV0/T;->a()[F

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lp1/A0;->j:[F

    .line 10
    .line 11
    :cond_0
    iget-boolean v1, p0, Lp1/A0;->T:Z

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    if-nez v1, :cond_1

    .line 16
    .line 17
    aget p0, v0, v3

    .line 18
    .line 19
    invoke-static {p0}, Ljava/lang/Float;->isNaN(F)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_3

    .line 24
    .line 25
    return-object v2

    .line 26
    :cond_1
    iput-boolean v3, p0, Lp1/A0;->T:Z

    .line 27
    .line 28
    invoke-virtual {p0}, Lp1/A0;->m()[F

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iget-boolean p0, p0, Lp1/A0;->U:Z

    .line 33
    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    return-object v1

    .line 37
    :cond_2
    invoke-static {v1, v0}, LH1/n;->f([F[F)Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_4

    .line 42
    .line 43
    :cond_3
    return-object v0

    .line 44
    :cond_4
    const/high16 p0, 0x7fc00000    # Float.NaN

    .line 45
    .line 46
    aput p0, v0, v3

    .line 47
    .line 48
    return-object v2
.end method

.method public final m()[F
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, Lp1/A0;->Q:Z

    .line 4
    .line 5
    iget-object v2, v0, Lp1/A0;->h:[F

    .line 6
    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    iget-object v1, v0, Lp1/A0;->a:LY0/e;

    .line 10
    .line 11
    iget-wide v3, v1, LY0/e;->v:J

    .line 12
    .line 13
    const-wide v5, 0x7fffffff7fffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    and-long/2addr v5, v3

    .line 19
    const-wide v7, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    cmp-long v5, v5, v7

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    iget-wide v3, v0, Lp1/A0;->f:J

    .line 29
    .line 30
    invoke-static {v3, v4}, LO1/m;->c(J)J

    .line 31
    .line 32
    .line 33
    move-result-wide v3

    .line 34
    invoke-static {v3, v4}, LJ2/a;->g(J)J

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    :cond_0
    const/16 v5, 0x20

    .line 39
    .line 40
    shr-long v5, v3, v5

    .line 41
    .line 42
    long-to-int v5, v5

    .line 43
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    const-wide v6, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v3, v6

    .line 53
    long-to-int v3, v3

    .line 54
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    iget-object v1, v1, LY0/e;->a:LY0/h;

    .line 59
    .line 60
    iget v4, v1, LY0/h;->l:F

    .line 61
    .line 62
    iget v6, v1, LY0/h;->m:F

    .line 63
    .line 64
    iget v7, v1, LY0/h;->q:F

    .line 65
    .line 66
    iget v8, v1, LY0/h;->r:F

    .line 67
    .line 68
    iget v9, v1, LY0/h;->s:F

    .line 69
    .line 70
    iget v10, v1, LY0/h;->j:F

    .line 71
    .line 72
    iget v1, v1, LY0/h;->k:F

    .line 73
    .line 74
    float-to-double v11, v7

    .line 75
    const-wide v13, 0x3f91df46a2529d39L    # 0.017453292519943295

    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    mul-double/2addr v11, v13

    .line 81
    move-wide v15, v13

    .line 82
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 83
    .line 84
    .line 85
    move-result-wide v13

    .line 86
    double-to-float v7, v13

    .line 87
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 88
    .line 89
    .line 90
    move-result-wide v11

    .line 91
    double-to-float v11, v11

    .line 92
    neg-float v12, v7

    .line 93
    mul-float v13, v6, v11

    .line 94
    .line 95
    const/4 v14, 0x0

    .line 96
    mul-float v17, v14, v7

    .line 97
    .line 98
    sub-float v13, v13, v17

    .line 99
    .line 100
    mul-float/2addr v6, v7

    .line 101
    mul-float v17, v14, v11

    .line 102
    .line 103
    add-float v17, v17, v6

    .line 104
    .line 105
    move v6, v14

    .line 106
    move-wide/from16 v18, v15

    .line 107
    .line 108
    float-to-double v14, v8

    .line 109
    mul-double v14, v14, v18

    .line 110
    .line 111
    move/from16 v16, v6

    .line 112
    .line 113
    move v8, v7

    .line 114
    invoke-static {v14, v15}, Ljava/lang/Math;->sin(D)D

    .line 115
    .line 116
    .line 117
    move-result-wide v6

    .line 118
    double-to-float v6, v6

    .line 119
    invoke-static {v14, v15}, Ljava/lang/Math;->cos(D)D

    .line 120
    .line 121
    .line 122
    move-result-wide v14

    .line 123
    double-to-float v7, v14

    .line 124
    neg-float v14, v6

    .line 125
    mul-float v15, v8, v6

    .line 126
    .line 127
    mul-float/2addr v8, v7

    .line 128
    mul-float v20, v11, v6

    .line 129
    .line 130
    mul-float v21, v11, v7

    .line 131
    .line 132
    mul-float v22, v4, v7

    .line 133
    .line 134
    mul-float v23, v17, v6

    .line 135
    .line 136
    add-float v23, v23, v22

    .line 137
    .line 138
    neg-float v4, v4

    .line 139
    mul-float/2addr v4, v6

    .line 140
    mul-float v17, v17, v7

    .line 141
    .line 142
    add-float v17, v17, v4

    .line 143
    .line 144
    move v6, v3

    .line 145
    float-to-double v3, v9

    .line 146
    mul-double v3, v3, v18

    .line 147
    .line 148
    move-wide/from16 v18, v3

    .line 149
    .line 150
    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->sin(D)D

    .line 151
    .line 152
    .line 153
    move-result-wide v3

    .line 154
    double-to-float v3, v3

    .line 155
    move v9, v6

    .line 156
    move v4, v7

    .line 157
    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->cos(D)D

    .line 158
    .line 159
    .line 160
    move-result-wide v6

    .line 161
    double-to-float v6, v6

    .line 162
    neg-float v7, v3

    .line 163
    mul-float v18, v7, v4

    .line 164
    .line 165
    mul-float v19, v6, v15

    .line 166
    .line 167
    add-float v19, v19, v18

    .line 168
    .line 169
    mul-float/2addr v4, v6

    .line 170
    mul-float/2addr v15, v3

    .line 171
    add-float/2addr v15, v4

    .line 172
    mul-float v4, v3, v11

    .line 173
    .line 174
    mul-float/2addr v11, v6

    .line 175
    mul-float/2addr v7, v14

    .line 176
    mul-float v18, v6, v8

    .line 177
    .line 178
    add-float v18, v18, v7

    .line 179
    .line 180
    mul-float/2addr v6, v14

    .line 181
    mul-float/2addr v3, v8

    .line 182
    add-float/2addr v3, v6

    .line 183
    mul-float/2addr v15, v10

    .line 184
    mul-float/2addr v4, v10

    .line 185
    mul-float/2addr v3, v10

    .line 186
    mul-float v19, v19, v1

    .line 187
    .line 188
    mul-float/2addr v11, v1

    .line 189
    mul-float v18, v18, v1

    .line 190
    .line 191
    const/high16 v1, 0x3f800000    # 1.0f

    .line 192
    .line 193
    mul-float v20, v20, v1

    .line 194
    .line 195
    mul-float/2addr v12, v1

    .line 196
    mul-float v21, v21, v1

    .line 197
    .line 198
    array-length v6, v2

    .line 199
    const/16 v7, 0x10

    .line 200
    .line 201
    const/4 v8, 0x0

    .line 202
    if-ge v6, v7, :cond_1

    .line 203
    .line 204
    goto :goto_0

    .line 205
    :cond_1
    aput v15, v2, v8

    .line 206
    .line 207
    const/4 v6, 0x1

    .line 208
    aput v4, v2, v6

    .line 209
    .line 210
    const/4 v6, 0x2

    .line 211
    aput v3, v2, v6

    .line 212
    .line 213
    const/4 v6, 0x3

    .line 214
    aput v16, v2, v6

    .line 215
    .line 216
    const/4 v6, 0x4

    .line 217
    aput v19, v2, v6

    .line 218
    .line 219
    const/4 v6, 0x5

    .line 220
    aput v11, v2, v6

    .line 221
    .line 222
    const/4 v6, 0x6

    .line 223
    aput v18, v2, v6

    .line 224
    .line 225
    const/4 v6, 0x7

    .line 226
    aput v16, v2, v6

    .line 227
    .line 228
    const/16 v6, 0x8

    .line 229
    .line 230
    aput v20, v2, v6

    .line 231
    .line 232
    const/16 v6, 0x9

    .line 233
    .line 234
    aput v12, v2, v6

    .line 235
    .line 236
    const/16 v6, 0xa

    .line 237
    .line 238
    aput v21, v2, v6

    .line 239
    .line 240
    const/16 v6, 0xb

    .line 241
    .line 242
    aput v16, v2, v6

    .line 243
    .line 244
    neg-float v6, v5

    .line 245
    mul-float/2addr v15, v6

    .line 246
    mul-float v7, v9, v19

    .line 247
    .line 248
    sub-float/2addr v15, v7

    .line 249
    add-float v15, v15, v23

    .line 250
    .line 251
    add-float/2addr v15, v5

    .line 252
    const/16 v5, 0xc

    .line 253
    .line 254
    aput v15, v2, v5

    .line 255
    .line 256
    mul-float/2addr v4, v6

    .line 257
    mul-float v5, v9, v11

    .line 258
    .line 259
    sub-float/2addr v4, v5

    .line 260
    add-float/2addr v4, v13

    .line 261
    add-float/2addr v4, v9

    .line 262
    const/16 v5, 0xd

    .line 263
    .line 264
    aput v4, v2, v5

    .line 265
    .line 266
    mul-float/2addr v6, v3

    .line 267
    mul-float v3, v9, v18

    .line 268
    .line 269
    sub-float/2addr v6, v3

    .line 270
    add-float v6, v6, v17

    .line 271
    .line 272
    const/16 v3, 0xe

    .line 273
    .line 274
    aput v6, v2, v3

    .line 275
    .line 276
    const/16 v3, 0xf

    .line 277
    .line 278
    aput v1, v2, v3

    .line 279
    .line 280
    :goto_0
    iput-boolean v8, v0, Lp1/A0;->Q:Z

    .line 281
    .line 282
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 283
    .line 284
    .line 285
    move-result v1

    .line 286
    iput-boolean v1, v0, Lp1/A0;->U:Z

    .line 287
    .line 288
    :cond_2
    return-object v2
.end method

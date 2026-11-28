.class public final LO/a1;
.super LO/T;
.source "MusicApp"

# interfaces
.implements Lg1/f;
.implements Lo1/G0;


# instance fields
.field public k0:LK/X0;

.field public l0:LO/f0;

.field public final m0:Lh1/b;

.field public final n0:LO/P0;

.field public final o0:LO/C;

.field public final p0:LO/m1;

.field public final q0:LO/V0;

.field public final r0:LT0/I;

.field public final s0:LO/w;

.field public t0:LO/W0;

.field public u0:LO/d1;

.field public v0:LO/o0;


# direct methods
.method public constructor <init>(LK/X0;LO/f0;LO/D0;LO/e1;LQ/k;LX/p;ZZ)V
    .locals 10

    .line 1
    move/from16 v9, p7

    .line 2
    .line 3
    sget-object v0, LO/R0;->a:LCc/a;

    .line 4
    .line 5
    invoke-direct {p0, v0, v9, p5, p3}, LO/T;-><init>(Loi/l;ZLQ/k;LO/D0;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, LO/a1;->k0:LK/X0;

    .line 9
    .line 10
    iput-object p2, p0, LO/a1;->l0:LO/f0;

    .line 11
    .line 12
    new-instance v6, Lh1/b;

    .line 13
    .line 14
    invoke-direct {v6}, Lh1/b;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v6, p0, LO/a1;->m0:Lh1/b;

    .line 18
    .line 19
    new-instance v0, LO/P0;

    .line 20
    .line 21
    invoke-direct {v0, v9}, LO/P0;-><init>(Z)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0, v0}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LO/a1;->n0:LO/P0;

    .line 28
    .line 29
    new-instance v0, LO/C;

    .line 30
    .line 31
    sget-object v1, LO/R0;->d:LO/R0$c;

    .line 32
    .line 33
    new-instance v3, LH/d1;

    .line 34
    .line 35
    invoke-direct {v3, v1}, LH/d1;-><init>(LO1/c;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, LI/z;

    .line 39
    .line 40
    invoke-direct {v1, v3}, LI/z;-><init>(LI/G;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v1}, LO/C;-><init>(LI/y;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, LO/a1;->o0:LO/C;

    .line 47
    .line 48
    iget-object v2, p0, LO/a1;->k0:LK/X0;

    .line 49
    .line 50
    iget-object v1, p0, LO/a1;->l0:LO/f0;

    .line 51
    .line 52
    if-nez v1, :cond_0

    .line 53
    .line 54
    move-object v3, v0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    move-object v3, v1

    .line 57
    :goto_0
    new-instance v0, LO/m1;

    .line 58
    .line 59
    new-instance v8, LF7/l;

    .line 60
    .line 61
    const/4 v1, 0x1

    .line 62
    invoke-direct {v8, p0, v1}, LF7/l;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    move-object v7, p0

    .line 66
    move-object v4, p3

    .line 67
    move-object v1, p4

    .line 68
    move/from16 v5, p8

    .line 69
    .line 70
    invoke-direct/range {v0 .. v8}, LO/m1;-><init>(LO/e1;LK/X0;LO/f0;LO/D0;ZLh1/b;LO/a1;LF7/l;)V

    .line 71
    .line 72
    .line 73
    move-object v3, v0

    .line 74
    move-object v0, v6

    .line 75
    iput-object v3, p0, LO/a1;->p0:LO/m1;

    .line 76
    .line 77
    new-instance v8, LO/V0;

    .line 78
    .line 79
    invoke-direct {v8, v3, v9}, LO/V0;-><init>(LO/m1;Z)V

    .line 80
    .line 81
    .line 82
    iput-object v8, p0, LO/a1;->q0:LO/V0;

    .line 83
    .line 84
    new-instance v1, LT0/J;

    .line 85
    .line 86
    const/16 v2, 0xa

    .line 87
    .line 88
    const/4 v4, 0x2

    .line 89
    const/4 v5, 0x0

    .line 90
    invoke-direct {v1, v4, v5, v2}, LT0/J;-><init>(ILoi/p;I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, v1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 94
    .line 95
    .line 96
    check-cast v1, LT0/I;

    .line 97
    .line 98
    iput-object v1, p0, LO/a1;->r0:LT0/I;

    .line 99
    .line 100
    new-instance v1, LO/w;

    .line 101
    .line 102
    new-instance v6, LF7/m;

    .line 103
    .line 104
    const/4 v2, 0x1

    .line 105
    invoke-direct {v6, p0, v2}, LF7/m;-><init>(Ljava/lang/Object;I)V

    .line 106
    .line 107
    .line 108
    move-object v2, p3

    .line 109
    move-object/from16 v5, p6

    .line 110
    .line 111
    move/from16 v4, p8

    .line 112
    .line 113
    invoke-direct/range {v1 .. v6}, LO/w;-><init>(LO/D0;LO/m1;ZLX/p;LF7/m;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 117
    .line 118
    .line 119
    iput-object v1, p0, LO/a1;->s0:LO/w;

    .line 120
    .line 121
    new-instance v2, Lh1/g;

    .line 122
    .line 123
    invoke-direct {v2, v8, v0}, Lh1/g;-><init>(Lh1/a;Lh1/b;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v2}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 127
    .line 128
    .line 129
    new-instance v0, LY/i;

    .line 130
    .line 131
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 132
    .line 133
    .line 134
    iput-object v1, v0, LY/i;->L:LO/w;

    .line 135
    .line 136
    invoke-virtual {p0, v0}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 137
    .line 138
    .line 139
    return-void
.end method


# virtual methods
.method public final D2(J)V
    .locals 0

    .line 1
    return-void
.end method

.method public final E2(LO/F$d;)V
    .locals 3

    .line 1
    iget-object v0, p0, LO/a1;->m0:Lh1/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh1/b;->c()LNj/G;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LO/a1$a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v1, p1, p0, v2}, LO/a1$a;-><init>(LO/F$d;LO/a1;Lkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x3

    .line 14
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final I0(Lw1/L;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LO/T;->U:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, LO/a1;->t0:LO/W0;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LO/a1;->u0:LO/d1;

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    new-instance v0, LO/W0;

    .line 15
    .line 16
    invoke-direct {v0, p0}, LO/W0;-><init>(LO/a1;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LO/a1;->t0:LO/W0;

    .line 20
    .line 21
    new-instance v0, LO/d1;

    .line 22
    .line 23
    invoke-direct {v0, p0, v1}, LO/d1;-><init>(LO/a1;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, LO/a1;->u0:LO/d1;

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, LO/a1;->t0:LO/W0;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    sget-object v2, Lw1/H;->a:[Lvi/l;

    .line 33
    .line 34
    sget-object v2, Lw1/p;->d:Lw1/K;

    .line 35
    .line 36
    new-instance v3, Lw1/a;

    .line 37
    .line 38
    invoke-direct {v3, v1, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v2, v3}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget-object p0, p0, LO/a1;->u0:LO/d1;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    sget-object v0, Lw1/H;->a:[Lvi/l;

    .line 49
    .line 50
    sget-object v0, Lw1/p;->e:Lw1/K;

    .line 51
    .line 52
    invoke-interface {p1, v0, p0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method public final J2()Z
    .locals 1

    .line 1
    iget-object p0, p0, LO/a1;->p0:LO/m1;

    .line 2
    .line 3
    iget-object v0, p0, LO/m1;->a:LO/e1;

    .line 4
    .line 5
    invoke-interface {v0}, LO/e1;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_2

    .line 10
    .line 11
    iget-object p0, p0, LO/m1;->b:LK/X0;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    invoke-interface {p0}, LK/X0;->i()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p0, v0

    .line 22
    :goto_0
    if-eqz p0, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    return v0

    .line 26
    :cond_2
    :goto_1
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method public final M2(LK/X0;LO/f0;LO/D0;LO/e1;LQ/k;LX/p;ZZ)V
    .locals 10

    .line 1
    move/from16 v2, p7

    .line 2
    .line 3
    move/from16 v3, p8

    .line 4
    .line 5
    iget-boolean v4, p0, LO/T;->U:Z

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    const/4 v6, 0x0

    .line 9
    if-eq v4, v2, :cond_0

    .line 10
    .line 11
    iget-object v4, p0, LO/a1;->q0:LO/V0;

    .line 12
    .line 13
    iput-boolean v2, v4, LO/V0;->b:Z

    .line 14
    .line 15
    iget-object v4, p0, LO/a1;->n0:LO/P0;

    .line 16
    .line 17
    iput-boolean v2, v4, LO/P0;->M:Z

    .line 18
    .line 19
    move v7, v5

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v7, v6

    .line 22
    :goto_0
    if-nez p2, :cond_1

    .line 23
    .line 24
    iget-object v4, p0, LO/a1;->o0:LO/C;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move-object v4, p2

    .line 28
    :goto_1
    iget-object v8, p0, LO/a1;->p0:LO/m1;

    .line 29
    .line 30
    iget-object v9, v8, LO/m1;->a:LO/e1;

    .line 31
    .line 32
    invoke-static {v9, p4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v9

    .line 36
    if-nez v9, :cond_2

    .line 37
    .line 38
    iput-object p4, v8, LO/m1;->a:LO/e1;

    .line 39
    .line 40
    move v6, v5

    .line 41
    :cond_2
    iput-object p1, v8, LO/m1;->b:LK/X0;

    .line 42
    .line 43
    iget-object v1, v8, LO/m1;->d:LO/D0;

    .line 44
    .line 45
    if-eq v1, p3, :cond_3

    .line 46
    .line 47
    iput-object p3, v8, LO/m1;->d:LO/D0;

    .line 48
    .line 49
    move v6, v5

    .line 50
    :cond_3
    iget-boolean v1, v8, LO/m1;->e:Z

    .line 51
    .line 52
    if-eq v1, v3, :cond_4

    .line 53
    .line 54
    iput-boolean v3, v8, LO/m1;->e:Z

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    move v5, v6

    .line 58
    :goto_2
    iput-object v4, v8, LO/m1;->c:LO/f0;

    .line 59
    .line 60
    iget-object v1, p0, LO/a1;->m0:Lh1/b;

    .line 61
    .line 62
    iput-object v1, v8, LO/m1;->f:Lh1/b;

    .line 63
    .line 64
    iget-object v1, p0, LO/a1;->s0:LO/w;

    .line 65
    .line 66
    iput-object p3, v1, LO/w;->L:LO/D0;

    .line 67
    .line 68
    iput-boolean v3, v1, LO/w;->Q:Z

    .line 69
    .line 70
    move-object/from16 v0, p6

    .line 71
    .line 72
    iput-object v0, v1, LO/w;->T:LX/p;

    .line 73
    .line 74
    iput-object p1, p0, LO/a1;->k0:LK/X0;

    .line 75
    .line 76
    iput-object p2, p0, LO/a1;->l0:LO/f0;

    .line 77
    .line 78
    sget-object v1, LO/R0;->a:LCc/a;

    .line 79
    .line 80
    iget-object p1, v8, LO/m1;->d:LO/D0;

    .line 81
    .line 82
    sget-object p2, LO/D0;->Vertical:LO/D0;

    .line 83
    .line 84
    if-ne p1, p2, :cond_5

    .line 85
    .line 86
    :goto_3
    move-object v0, p0

    .line 87
    move-object v4, p2

    .line 88
    move-object v3, p5

    .line 89
    goto :goto_4

    .line 90
    :cond_5
    sget-object p2, LO/D0;->Horizontal:LO/D0;

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :goto_4
    invoke-virtual/range {v0 .. v5}, LO/T;->L2(Loi/l;ZLQ/k;LO/D0;Z)V

    .line 94
    .line 95
    .line 96
    if-eqz v7, :cond_6

    .line 97
    .line 98
    const/4 p1, 0x0

    .line 99
    iput-object p1, p0, LO/a1;->t0:LO/W0;

    .line 100
    .line 101
    iput-object p1, p0, LO/a1;->u0:LO/d1;

    .line 102
    .line 103
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 108
    .line 109
    .line 110
    :cond_6
    return-void
.end method

.method public final O0(Landroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final g1(Landroid/view/KeyEvent;)Z
    .locals 11

    .line 1
    iget-boolean v0, p0, LO/T;->U:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_5

    .line 5
    .line 6
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    sget-wide v4, Lg1/a;->D:J

    .line 11
    .line 12
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-static {v0}, LE1/M;->b(I)J

    .line 23
    .line 24
    .line 25
    move-result-wide v2

    .line 26
    sget-wide v4, Lg1/a;->C:J

    .line 27
    .line 28
    invoke-static {v2, v3, v4, v5}, Lg1/a;->a(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_5

    .line 33
    .line 34
    :cond_0
    invoke-static {p1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v2, 0x2

    .line 39
    if-ne v0, v2, :cond_5

    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/view/KeyEvent;->isCtrlPressed()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_5

    .line 46
    .line 47
    iget-object v0, p0, LO/a1;->p0:LO/m1;

    .line 48
    .line 49
    iget-object v0, v0, LO/m1;->d:LO/D0;

    .line 50
    .line 51
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 52
    .line 53
    const/4 v3, 0x1

    .line 54
    if-ne v0, v2, :cond_1

    .line 55
    .line 56
    move v1, v3

    .line 57
    :cond_1
    const/4 v0, 0x0

    .line 58
    iget-object v2, p0, LO/a1;->s0:LO/w;

    .line 59
    .line 60
    const/16 v4, 0x20

    .line 61
    .line 62
    const-wide v5, 0xffffffffL

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    if-eqz v1, :cond_3

    .line 68
    .line 69
    iget-wide v1, v2, LO/w;->X:J

    .line 70
    .line 71
    and-long/2addr v1, v5

    .line 72
    long-to-int v1, v1

    .line 73
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    invoke-static {p1}, LE1/M;->b(I)J

    .line 78
    .line 79
    .line 80
    move-result-wide v7

    .line 81
    sget-wide v9, Lg1/a;->C:J

    .line 82
    .line 83
    invoke-static {v7, v8, v9, v10}, Lg1/a;->a(JJ)Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_2

    .line 88
    .line 89
    int-to-float p1, v1

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    int-to-float p1, v1

    .line 92
    neg-float p1, p1

    .line 93
    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    int-to-long v0, v0

    .line 98
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    int-to-long v7, p1

    .line 103
    shl-long/2addr v0, v4

    .line 104
    :goto_1
    and-long v4, v7, v5

    .line 105
    .line 106
    or-long/2addr v0, v4

    .line 107
    goto :goto_3

    .line 108
    :cond_3
    iget-wide v1, v2, LO/w;->X:J

    .line 109
    .line 110
    shr-long/2addr v1, v4

    .line 111
    long-to-int v1, v1

    .line 112
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-static {p1}, LE1/M;->b(I)J

    .line 117
    .line 118
    .line 119
    move-result-wide v7

    .line 120
    sget-wide v9, Lg1/a;->C:J

    .line 121
    .line 122
    invoke-static {v7, v8, v9, v10}, Lg1/a;->a(JJ)Z

    .line 123
    .line 124
    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_4

    .line 127
    .line 128
    int-to-float p1, v1

    .line 129
    goto :goto_2

    .line 130
    :cond_4
    int-to-float p1, v1

    .line 131
    neg-float p1, p1

    .line 132
    :goto_2
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    int-to-long v1, p1

    .line 137
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 138
    .line 139
    .line 140
    move-result p1

    .line 141
    int-to-long v7, p1

    .line 142
    shl-long v0, v1, v4

    .line 143
    .line 144
    goto :goto_1

    .line 145
    :goto_3
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    new-instance v2, LO/a1$b;

    .line 150
    .line 151
    const/4 v4, 0x0

    .line 152
    invoke-direct {v2, p0, v0, v1, v4}, LO/a1$b;-><init>(LO/a1;JLkotlin/coroutines/Continuation;)V

    .line 153
    .line 154
    .line 155
    const/4 p0, 0x3

    .line 156
    invoke-static {p1, v4, v4, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 157
    .line 158
    .line 159
    return v3

    .line 160
    :cond_5
    return v1
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j2()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v0, v0, Lo1/E;->b0:LO1/c;

    .line 11
    .line 12
    iget-object v1, p0, LO/a1;->o0:LO/C;

    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v2, LH/d1;

    .line 18
    .line 19
    invoke-direct {v2, v0}, LH/d1;-><init>(LO1/c;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LI/z;

    .line 23
    .line 24
    invoke-direct {v0, v2}, LI/z;-><init>(LI/G;)V

    .line 25
    .line 26
    .line 27
    iput-object v0, v1, LO/C;->a:LI/y;

    .line 28
    .line 29
    :goto_0
    iget-object v0, p0, LO/a1;->v0:LO/o0;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 38
    .line 39
    iput-object p0, v0, LO/o0;->d:LO1/c;

    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LO/T;->m1()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v0, v0, Lo1/E;->b0:LO1/c;

    .line 14
    .line 15
    iget-object v1, p0, LO/a1;->o0:LO/C;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    new-instance v2, LH/d1;

    .line 21
    .line 22
    invoke-direct {v2, v0}, LH/d1;-><init>(LO1/c;)V

    .line 23
    .line 24
    .line 25
    new-instance v0, LI/z;

    .line 26
    .line 27
    invoke-direct {v0, v2}, LI/z;-><init>(LI/G;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, v1, LO/C;->a:LI/y;

    .line 31
    .line 32
    :goto_0
    iget-object v0, p0, LO/a1;->v0:LO/o0;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 41
    .line 42
    iput-object p0, v0, LO/o0;->d:LO1/c;

    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 15

    .line 1
    move-object/from16 v7, p1

    .line 2
    .line 3
    move-object/from16 v8, p2

    .line 4
    .line 5
    move-wide/from16 v9, p3

    .line 6
    .line 7
    iget-object v0, v7, Li1/o;->a:Ljava/lang/Object;

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    check-cast v1, Ljava/util/Collection;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v11, 0x0

    .line 17
    move v3, v11

    .line 18
    :goto_0
    if-ge v3, v1, :cond_1

    .line 19
    .line 20
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    check-cast v4, Li1/x;

    .line 25
    .line 26
    iget-object v5, p0, LO/T;->T:Loi/l;

    .line 27
    .line 28
    iget v4, v4, Li1/x;->i:I

    .line 29
    .line 30
    new-instance v6, Li1/I;

    .line 31
    .line 32
    invoke-direct {v6, v4}, Li1/I;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v5, v6}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    check-cast v4, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-eqz v4, :cond_0

    .line 46
    .line 47
    invoke-super/range {p0 .. p4}, LO/T;->p0(Li1/o;Li1/p;J)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    :goto_1
    iget-boolean v0, p0, LO/T;->U:Z

    .line 55
    .line 56
    if-eqz v0, :cond_7

    .line 57
    .line 58
    sget-object v0, Li1/p;->Initial:Li1/p;

    .line 59
    .line 60
    const/4 v12, 0x6

    .line 61
    if-ne v8, v0, :cond_3

    .line 62
    .line 63
    iget v0, v7, Li1/o;->f:I

    .line 64
    .line 65
    if-ne v0, v12, :cond_3

    .line 66
    .line 67
    iget-object v0, p0, LO/a1;->v0:LO/o0;

    .line 68
    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    new-instance v13, LO/o0;

    .line 72
    .line 73
    new-instance v14, LO/q;

    .line 74
    .line 75
    invoke-static {p0}, Lo1/l;->a(Lo1/j;)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-static {v0}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-direct {v14, v0}, LO/q;-><init>(Landroid/view/ViewConfiguration;)V

    .line 88
    .line 89
    .line 90
    new-instance v0, LO/Z0;

    .line 91
    .line 92
    const-class v3, LO/a1;

    .line 93
    .line 94
    const-string v4, "onWheelScrollStopped"

    .line 95
    .line 96
    const/4 v1, 0x2

    .line 97
    const-string v5, "onWheelScrollStopped-TH1AsA0(J)V"

    .line 98
    .line 99
    const/4 v6, 0x4

    .line 100
    move-object v2, p0

    .line 101
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/a;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    iget-object v1, v1, Lo1/E;->b0:LO1/c;

    .line 109
    .line 110
    iget-object v3, p0, LO/a1;->p0:LO/m1;

    .line 111
    .line 112
    invoke-direct {v13, v3, v14, v0, v1}, LO/o0;-><init>(LO/m1;LO/q;LO/Z0;LO1/c;)V

    .line 113
    .line 114
    .line 115
    iput-object v13, p0, LO/a1;->v0:LO/o0;

    .line 116
    .line 117
    :cond_2
    iget-object v0, p0, LO/a1;->v0:LO/o0;

    .line 118
    .line 119
    if-eqz v0, :cond_3

    .line 120
    .line 121
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    iget-object v3, v0, LO/o0;->g:LNj/J0;

    .line 126
    .line 127
    if-nez v3, :cond_3

    .line 128
    .line 129
    new-instance v3, LO/w0;

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-direct {v3, v0, v4}, LO/w0;-><init>(LO/o0;Lkotlin/coroutines/Continuation;)V

    .line 133
    .line 134
    .line 135
    const/4 v5, 0x3

    .line 136
    invoke-static {v1, v4, v4, v3, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    iput-object v1, v0, LO/o0;->g:LNj/J0;

    .line 141
    .line 142
    :cond_3
    iget-object v0, p0, LO/a1;->v0:LO/o0;

    .line 143
    .line 144
    if-eqz v0, :cond_7

    .line 145
    .line 146
    iget v1, v7, Li1/o;->f:I

    .line 147
    .line 148
    if-ne v1, v12, :cond_7

    .line 149
    .line 150
    iget-object v1, v7, Li1/o;->a:Ljava/lang/Object;

    .line 151
    .line 152
    move-object v2, v1

    .line 153
    check-cast v2, Ljava/util/Collection;

    .line 154
    .line 155
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    move v3, v11

    .line 160
    :goto_2
    if-ge v3, v2, :cond_5

    .line 161
    .line 162
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    check-cast v4, Li1/x;

    .line 167
    .line 168
    invoke-virtual {v4}, Li1/x;->b()Z

    .line 169
    .line 170
    .line 171
    move-result v4

    .line 172
    if-eqz v4, :cond_4

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_5
    sget-object v2, Li1/p;->Initial:Li1/p;

    .line 179
    .line 180
    if-ne v8, v2, :cond_6

    .line 181
    .line 182
    iget-boolean v2, v0, LO/o0;->f:Z

    .line 183
    .line 184
    if-eqz v2, :cond_6

    .line 185
    .line 186
    invoke-virtual {v0, v7, v9, v10}, LO/o0;->d(Li1/o;J)Z

    .line 187
    .line 188
    .line 189
    move-object v2, v1

    .line 190
    check-cast v2, Ljava/util/Collection;

    .line 191
    .line 192
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    move v3, v11

    .line 197
    :goto_3
    if-ge v3, v2, :cond_6

    .line 198
    .line 199
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v4

    .line 203
    check-cast v4, Li1/x;

    .line 204
    .line 205
    invoke-virtual {v4}, Li1/x;->a()V

    .line 206
    .line 207
    .line 208
    add-int/lit8 v3, v3, 0x1

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_6
    sget-object v2, Li1/p;->Main:Li1/p;

    .line 212
    .line 213
    if-ne v8, v2, :cond_7

    .line 214
    .line 215
    iget-boolean v2, v0, LO/o0;->f:Z

    .line 216
    .line 217
    if-nez v2, :cond_7

    .line 218
    .line 219
    invoke-virtual {v0, v7, v9, v10}, LO/o0;->d(Li1/o;J)Z

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    if-eqz v0, :cond_7

    .line 224
    .line 225
    move-object v0, v1

    .line 226
    check-cast v0, Ljava/util/Collection;

    .line 227
    .line 228
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    :goto_4
    if-ge v11, v0, :cond_7

    .line 233
    .line 234
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    check-cast v2, Li1/x;

    .line 239
    .line 240
    invoke-virtual {v2}, Li1/x;->a()V

    .line 241
    .line 242
    .line 243
    add-int/lit8 v11, v11, 0x1

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_7
    :goto_5
    return-void
.end method

.method public final y2(LO/T$b$a;LO/T$b;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, LK/O0;->UserInput:LK/O0;

    .line 2
    .line 3
    new-instance v1, LO/Y0;

    .line 4
    .line 5
    iget-object p0, p0, LO/a1;->p0:LO/m1;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, p0, v2}, LO/Y0;-><init>(LO/T$b$a;LO/m1;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0, v1, p2}, LO/m1;->f(LK/O0;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 16
    .line 17
    if-ne p0, p1, :cond_0

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method

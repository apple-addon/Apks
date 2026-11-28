.class public abstract Lo1/d0;
.super Lo1/L;
.source "MusicApp"

# interfaces
.implements Lm1/Z;
.implements Lm1/A;
.implements Lo1/r0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/d0$e;
    }
.end annotation


# static fields
.field public static final s0:Lo1/d0$d;

.field public static final t0:Lo1/d0$c;

.field public static final u0:LV0/c0;

.field public static final v0:Lo1/z;

.field public static final w0:[F

.field public static final x0:Lo1/d0$a;

.field public static final y0:Lo1/d0$b;


# instance fields
.field public final M:Lo1/E;

.field public Q:Z

.field public T:Z

.field public U:Lo1/d0;

.field public V:Lo1/d0;

.field public W:Z

.field public X:Z

.field public Y:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public Z:LO1/c;

.field public a0:LO1/n;

.field public b0:F

.field public c0:Lm1/b0;

.field public d0:LF/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/G<",
            "Lm1/a;",
            ">;"
        }
    .end annotation
.end field

.field public e0:J

.field public f0:F

.field public g0:LU0/b;

.field public h0:Lo1/z;

.field public i0:LV0/f0;

.field public j0:Z

.field public k0:Z

.field public l0:LY0/e;

.field public m0:LV0/x;

.field public n0:Lo1/e0;

.field public final o0:Lo1/d0$f;

.field public p0:Z

.field public q0:Lo1/p0;

.field public r0:LY0/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lo1/d0$d;->a:Lo1/d0$d;

    .line 2
    .line 3
    sput-object v0, Lo1/d0;->s0:Lo1/d0$d;

    .line 4
    .line 5
    sget-object v0, Lo1/d0$c;->a:Lo1/d0$c;

    .line 6
    .line 7
    sput-object v0, Lo1/d0;->t0:Lo1/d0$c;

    .line 8
    .line 9
    new-instance v0, LV0/c0;

    .line 10
    .line 11
    invoke-direct {v0}, LV0/c0;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lo1/d0;->u0:LV0/c0;

    .line 15
    .line 16
    new-instance v0, Lo1/z;

    .line 17
    .line 18
    invoke-direct {v0}, Lo1/z;-><init>()V

    .line 19
    .line 20
    .line 21
    sput-object v0, Lo1/d0;->v0:Lo1/z;

    .line 22
    .line 23
    invoke-static {}, LV0/T;->a()[F

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lo1/d0;->w0:[F

    .line 28
    .line 29
    new-instance v0, Lo1/d0$a;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lo1/d0;->x0:Lo1/d0$a;

    .line 35
    .line 36
    new-instance v0, Lo1/d0$b;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    sput-object v0, Lo1/d0;->y0:Lo1/d0$b;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Lo1/E;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lo1/L;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/d0;->M:Lo1/E;

    .line 5
    .line 6
    iget-object v0, p1, Lo1/E;->b0:LO1/c;

    .line 7
    .line 8
    iput-object v0, p0, Lo1/d0;->Z:LO1/c;

    .line 9
    .line 10
    iget-object p1, p1, Lo1/E;->c0:LO1/n;

    .line 11
    .line 12
    iput-object p1, p0, Lo1/d0;->a0:LO1/n;

    .line 13
    .line 14
    const p1, 0x3f4ccccd    # 0.8f

    .line 15
    .line 16
    .line 17
    iput p1, p0, Lo1/d0;->b0:F

    .line 18
    .line 19
    const-wide/16 v0, 0x0

    .line 20
    .line 21
    iput-wide v0, p0, Lo1/d0;->e0:J

    .line 22
    .line 23
    sget-object p1, LV0/a0;->a:LV0/a0$a;

    .line 24
    .line 25
    iput-object p1, p0, Lo1/d0;->i0:LV0/f0;

    .line 26
    .line 27
    new-instance p1, Lo1/d0$f;

    .line 28
    .line 29
    invoke-direct {p1, p0}, Lo1/d0$f;-><init>(Lo1/d0;)V

    .line 30
    .line 31
    .line 32
    iput-object p1, p0, Lo1/d0;->o0:Lo1/d0$f;

    .line 33
    .line 34
    return-void
.end method

.method public static Y1(Lm1/A;)Lo1/d0;
    .locals 1

    .line 1
    instance-of v0, p0, Lm1/Y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lm1/Y;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, v0, Lm1/Y;->a:Lo1/N;

    .line 13
    .line 14
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    return-object v0

    .line 20
    :cond_2
    :goto_1
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"

    .line 21
    .line 22
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    check-cast p0, Lo1/d0;

    .line 26
    .line 27
    return-object p0
.end method


# virtual methods
.method public final A0()Lo1/L;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final B0()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final C1()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lo1/p0;->invalidate()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 10
    .line 11
    if-eqz p0, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0}, Lo1/d0;->C1()V

    .line 14
    .line 15
    .line 16
    :cond_1
    return-void
.end method

.method public final D1()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lo1/d0;->b0:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/d0;->D1()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    return p0

    .line 23
    :cond_1
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final E()Lm1/A;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    iget-object v1, p0, Lo1/d0;->M:Lo1/E;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    new-instance v0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 14
    .line 15
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v2, v1

    .line 19
    :goto_0
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const-string v3, "\n|"

    .line 22
    .line 23
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v3, " isAttached="

    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Lo1/E;->b()Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v3, " modifier="

    .line 42
    .line 43
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v3, v2, Lo1/E;->n0:LO0/i;

    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v3, " tail="

    .line 52
    .line 53
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    :cond_1
    invoke-virtual {p0}, Lo1/d0;->F1()V

    .line 76
    .line 77
    .line 78
    iget-object p0, v1, Lo1/E;->i0:Lo1/b0;

    .line 79
    .line 80
    iget-object p0, p0, Lo1/b0;->d:Lo1/d0;

    .line 81
    .line 82
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 83
    .line 84
    return-object p0
.end method

.method public final F1()V
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/J;->b()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final G(Lm1/A;[F)V
    .locals 1

    .line 1
    invoke-static {p1}, Lo1/d0;->Y1(Lm1/A;)Lo1/d0;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lo1/d0;->F1()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lo1/d0;->i1(Lo1/d0;)Lo1/d0;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p2}, LV0/T;->d([F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0, p2}, Lo1/d0;->f2(Lo1/d0;[F)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, p2}, Lo1/d0;->d2(Lo1/d0;[F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final G1()V
    .locals 14

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x80

    .line 3
    .line 4
    invoke-static {v1}, Lo1/h0;->g(I)Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    invoke-virtual {p0, v2}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_c

    .line 13
    .line 14
    iget-object v2, v2, LO0/i$c;->a:LO0/i$c;

    .line 15
    .line 16
    iget v2, v2, LO0/i$c;->d:I

    .line 17
    .line 18
    and-int/2addr v2, v1

    .line 19
    if-eqz v2, :cond_c

    .line 20
    .line 21
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2}, LM0/g;->e()Loi/l;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object v4, v3

    .line 34
    :goto_0
    invoke-static {v2}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    :try_start_0
    invoke-static {v1}, Lo1/h0;->g(I)Z

    .line 39
    .line 40
    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 45
    .line 46
    .line 47
    move-result-object v7

    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto/16 :goto_8

    .line 51
    .line 52
    :cond_1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    iget-object v7, v7, LO0/i$c;->e:LO0/i$c;

    .line 57
    .line 58
    if-nez v7, :cond_2

    .line 59
    .line 60
    goto/16 :goto_7

    .line 61
    .line 62
    :cond_2
    :goto_1
    invoke-virtual {p0, v6}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    :goto_2
    if-eqz v6, :cond_b

    .line 67
    .line 68
    iget v8, v6, LO0/i$c;->d:I

    .line 69
    .line 70
    and-int/2addr v8, v1

    .line 71
    if-eqz v8, :cond_b

    .line 72
    .line 73
    iget v8, v6, LO0/i$c;->c:I

    .line 74
    .line 75
    and-int/2addr v8, v1

    .line 76
    if-eqz v8, :cond_a

    .line 77
    .line 78
    move-object v9, v3

    .line 79
    move-object v8, v6

    .line 80
    :goto_3
    if-eqz v8, :cond_a

    .line 81
    .line 82
    instance-of v10, v8, Lo1/A;

    .line 83
    .line 84
    if-eqz v10, :cond_3

    .line 85
    .line 86
    check-cast v8, Lo1/A;

    .line 87
    .line 88
    iget-wide v10, p0, Lm1/y0;->c:J

    .line 89
    .line 90
    invoke-interface {v8, v10, v11}, Lo1/A;->f(J)V

    .line 91
    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_3
    iget v10, v8, LO0/i$c;->c:I

    .line 95
    .line 96
    and-int/2addr v10, v1

    .line 97
    if-eqz v10, :cond_9

    .line 98
    .line 99
    instance-of v10, v8, Lo1/m;

    .line 100
    .line 101
    if-eqz v10, :cond_9

    .line 102
    .line 103
    move-object v10, v8

    .line 104
    check-cast v10, Lo1/m;

    .line 105
    .line 106
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 107
    .line 108
    const/4 v11, 0x0

    .line 109
    move v12, v11

    .line 110
    :goto_4
    if-eqz v10, :cond_8

    .line 111
    .line 112
    iget v13, v10, LO0/i$c;->c:I

    .line 113
    .line 114
    and-int/2addr v13, v1

    .line 115
    if-eqz v13, :cond_7

    .line 116
    .line 117
    add-int/2addr v12, v0

    .line 118
    if-ne v12, v0, :cond_4

    .line 119
    .line 120
    move-object v8, v10

    .line 121
    goto :goto_5

    .line 122
    :cond_4
    if-nez v9, :cond_5

    .line 123
    .line 124
    new-instance v9, LB0/c;

    .line 125
    .line 126
    const/16 v13, 0x10

    .line 127
    .line 128
    new-array v13, v13, [LO0/i$c;

    .line 129
    .line 130
    invoke-direct {v9, v11, v13}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    if-eqz v8, :cond_6

    .line 134
    .line 135
    invoke-virtual {v9, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    move-object v8, v3

    .line 139
    :cond_6
    invoke-virtual {v9, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_7
    :goto_5
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_8
    if-ne v12, v0, :cond_9

    .line 146
    .line 147
    goto :goto_3

    .line 148
    :cond_9
    :goto_6
    invoke-static {v9}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 149
    .line 150
    .line 151
    move-result-object v8

    .line 152
    goto :goto_3

    .line 153
    :cond_a
    if-eq v6, v7, :cond_b

    .line 154
    .line 155
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_b
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    .line 160
    invoke-static {v2, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 161
    .line 162
    .line 163
    return-void

    .line 164
    :goto_8
    invoke-static {v2, v5, v4}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 165
    .line 166
    .line 167
    throw p0

    .line 168
    :cond_c
    return-void
.end method

.method public final H(Lm1/A;J)J
    .locals 3

    .line 1
    instance-of v0, p1, Lm1/Y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lm1/Y;

    .line 6
    .line 7
    iget-object v0, p1, Lm1/Y;->a:Lo1/N;

    .line 8
    .line 9
    iget-object v0, v0, Lo1/N;->M:Lo1/d0;

    .line 10
    .line 11
    invoke-virtual {v0}, Lo1/d0;->F1()V

    .line 12
    .line 13
    .line 14
    const-wide v0, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    xor-long/2addr p2, v0

    .line 20
    invoke-virtual {p1, p0, p2, p3}, Lm1/Y;->H(Lm1/A;J)J

    .line 21
    .line 22
    .line 23
    move-result-wide p0

    .line 24
    xor-long/2addr p0, v0

    .line 25
    return-wide p0

    .line 26
    :cond_0
    invoke-static {p1}, Lo1/d0;->Y1(Lm1/A;)Lo1/d0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lo1/d0;->F1()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p1}, Lo1/d0;->i1(Lo1/d0;)Lo1/d0;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    :goto_0
    if-eq p1, v0, :cond_2

    .line 38
    .line 39
    iget-object v1, p1, Lo1/d0;->q0:Lo1/p0;

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-interface {v1, p2, p3, v2}, Lo1/p0;->c(JZ)J

    .line 45
    .line 46
    .line 47
    move-result-wide p2

    .line 48
    :cond_1
    iget-wide v1, p1, Lo1/d0;->e0:J

    .line 49
    .line 50
    invoke-static {p2, p3, v1, v2}, LE1/M;->o(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide p2

    .line 54
    iget-object p1, p1, Lo1/d0;->V:Lo1/d0;

    .line 55
    .line 56
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    invoke-virtual {p0, v0, p2, p3}, Lo1/d0;->V0(Lo1/d0;J)J

    .line 61
    .line 62
    .line 63
    move-result-wide p0

    .line 64
    return-wide p0
.end method

.method public final I(J)J
    .locals 4

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0}, Lo1/d0;->F1()V

    .line 15
    .line 16
    .line 17
    :goto_0
    if-eqz p0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lo1/d0;->M:Lo1/E;

    .line 20
    .line 21
    iget-object v1, v0, Lo1/E;->i0:Lo1/b0;

    .line 22
    .line 23
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 24
    .line 25
    if-ne p0, v1, :cond_1

    .line 26
    .line 27
    iget-boolean v1, v0, Lo1/E;->c:Z

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1, v0}, Lx1/d;->b(Lo1/E;)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    const-wide v2, 0x7fffffff7fffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1, v2, v3}, LO1/j;->b(JJ)Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_1

    .line 53
    .line 54
    invoke-static {p1, p2, v0, v1}, LE1/M;->o(JJ)J

    .line 55
    .line 56
    .line 57
    move-result-wide p0

    .line 58
    return-wide p0

    .line 59
    :cond_1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 60
    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-interface {v0, p1, p2, v1}, Lo1/p0;->c(JZ)J

    .line 65
    .line 66
    .line 67
    move-result-wide p1

    .line 68
    :cond_2
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 69
    .line 70
    invoke-static {p1, p2, v0, v1}, LE1/M;->o(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide p1

    .line 74
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    return-wide p1
.end method

.method public final I1()V
    .locals 11

    .line 1
    const/high16 v0, 0x400000

    .line 2
    .line 3
    invoke-static {v0}, Lo1/h0;->g(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v2, v2, LO0/i$c;->e:LO0/i$c;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    :goto_1
    if-eqz v1, :cond_a

    .line 25
    .line 26
    iget v3, v1, LO0/i$c;->d:I

    .line 27
    .line 28
    and-int/2addr v3, v0

    .line 29
    if-eqz v3, :cond_a

    .line 30
    .line 31
    iget v3, v1, LO0/i$c;->c:I

    .line 32
    .line 33
    and-int/2addr v3, v0

    .line 34
    if-eqz v3, :cond_9

    .line 35
    .line 36
    const/4 v3, 0x0

    .line 37
    move-object v4, v1

    .line 38
    move-object v5, v3

    .line 39
    :goto_2
    if-eqz v4, :cond_9

    .line 40
    .line 41
    instance-of v6, v4, Lo1/A;

    .line 42
    .line 43
    if-eqz v6, :cond_2

    .line 44
    .line 45
    check-cast v4, Lo1/A;

    .line 46
    .line 47
    invoke-interface {v4, p0}, Lo1/A;->j(Lm1/A;)V

    .line 48
    .line 49
    .line 50
    goto :goto_5

    .line 51
    :cond_2
    iget v6, v4, LO0/i$c;->c:I

    .line 52
    .line 53
    and-int/2addr v6, v0

    .line 54
    if-eqz v6, :cond_8

    .line 55
    .line 56
    instance-of v6, v4, Lo1/m;

    .line 57
    .line 58
    if-eqz v6, :cond_8

    .line 59
    .line 60
    move-object v6, v4

    .line 61
    check-cast v6, Lo1/m;

    .line 62
    .line 63
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    move v8, v7

    .line 67
    :goto_3
    const/4 v9, 0x1

    .line 68
    if-eqz v6, :cond_7

    .line 69
    .line 70
    iget v10, v6, LO0/i$c;->c:I

    .line 71
    .line 72
    and-int/2addr v10, v0

    .line 73
    if-eqz v10, :cond_6

    .line 74
    .line 75
    add-int/lit8 v8, v8, 0x1

    .line 76
    .line 77
    if-ne v8, v9, :cond_3

    .line 78
    .line 79
    move-object v4, v6

    .line 80
    goto :goto_4

    .line 81
    :cond_3
    if-nez v5, :cond_4

    .line 82
    .line 83
    new-instance v5, LB0/c;

    .line 84
    .line 85
    const/16 v9, 0x10

    .line 86
    .line 87
    new-array v9, v9, [LO0/i$c;

    .line 88
    .line 89
    invoke-direct {v5, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    if-eqz v4, :cond_5

    .line 93
    .line 94
    invoke-virtual {v5, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    move-object v4, v3

    .line 98
    :cond_5
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    :cond_6
    :goto_4
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_7
    if-ne v8, v9, :cond_8

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_8
    :goto_5
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    goto :goto_2

    .line 112
    :cond_9
    if-eq v1, v2, :cond_a

    .line 113
    .line 114
    iget-object v1, v1, LO0/i$c;->f:LO0/i$c;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_a
    :goto_6
    return-void
.end method

.method public final K1()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/d0;->W:Z

    .line 3
    .line 4
    iget-object v0, p0, Lo1/d0;->o0:Lo1/d0$f;

    .line 5
    .line 6
    invoke-virtual {v0}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/d0;->W1()V

    .line 10
    .line 11
    .line 12
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    invoke-static {v0, v1, v2, v3}, LO1/j;->b(JJ)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 23
    .line 24
    invoke-virtual {p0}, Lo1/E;->W()V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public final N(Lm1/A;Z)LU0/d;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-interface {p1}, Lm1/A;->b()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v1, "LayoutCoordinates "

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v1, " is not attached!"

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {p1}, Lo1/d0;->Y1(Lm1/A;)Lo1/d0;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {v0}, Lo1/d0;->F1()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lo1/d0;->i1(Lo1/d0;)Lo1/d0;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Lo1/d0;->g0:LU0/b;

    .line 54
    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    new-instance v2, LU0/b;

    .line 58
    .line 59
    invoke-direct {v2}, LU0/b;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v2, p0, Lo1/d0;->g0:LU0/b;

    .line 63
    .line 64
    :cond_2
    const/4 v3, 0x0

    .line 65
    iput v3, v2, LU0/b;->a:F

    .line 66
    .line 67
    iput v3, v2, LU0/b;->b:F

    .line 68
    .line 69
    invoke-interface {p1}, Lm1/A;->a()J

    .line 70
    .line 71
    .line 72
    move-result-wide v3

    .line 73
    const/16 v5, 0x20

    .line 74
    .line 75
    shr-long/2addr v3, v5

    .line 76
    long-to-int v3, v3

    .line 77
    int-to-float v3, v3

    .line 78
    iput v3, v2, LU0/b;->c:F

    .line 79
    .line 80
    invoke-interface {p1}, Lm1/A;->a()J

    .line 81
    .line 82
    .line 83
    move-result-wide v3

    .line 84
    const-wide v5, 0xffffffffL

    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    and-long/2addr v3, v5

    .line 90
    long-to-int p1, v3

    .line 91
    int-to-float p1, p1

    .line 92
    iput p1, v2, LU0/b;->d:F

    .line 93
    .line 94
    :goto_0
    if-eq v0, v1, :cond_4

    .line 95
    .line 96
    const/4 p1, 0x0

    .line 97
    invoke-virtual {v0, v2, p2, p1}, Lo1/d0;->S1(LU0/b;ZZ)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, LU0/b;->b()Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_3

    .line 105
    .line 106
    sget-object p0, LU0/d;->e:LU0/d;

    .line 107
    .line 108
    return-object p0

    .line 109
    :cond_3
    iget-object v0, v0, Lo1/d0;->V:Lo1/d0;

    .line 110
    .line 111
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_4
    invoke-virtual {p0, v1, v2, p2}, Lo1/d0;->S0(Lo1/d0;LU0/b;Z)V

    .line 116
    .line 117
    .line 118
    new-instance p0, LU0/d;

    .line 119
    .line 120
    iget p1, v2, LU0/b;->a:F

    .line 121
    .line 122
    iget p2, v2, LU0/b;->b:F

    .line 123
    .line 124
    iget v0, v2, LU0/b;->c:F

    .line 125
    .line 126
    iget v1, v2, LU0/b;->d:F

    .line 127
    .line 128
    invoke-direct {p0, p1, p2, v0, v1}, LU0/d;-><init>(FFFF)V

    .line 129
    .line 130
    .line 131
    return-object p0
.end method

.method public final N1()V
    .locals 10

    .line 1
    const/high16 v0, 0x100000

    .line 2
    .line 3
    invoke-static {v0}, Lo1/h0;->g(I)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0, v1}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz v1, :cond_a

    .line 12
    .line 13
    iget-object v1, v1, LO0/i$c;->a:LO0/i$c;

    .line 14
    .line 15
    iget v1, v1, LO0/i$c;->d:I

    .line 16
    .line 17
    and-int/2addr v1, v0

    .line 18
    if-eqz v1, :cond_a

    .line 19
    .line 20
    invoke-static {v0}, Lo1/h0;->g(I)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v2, v2, LO0/i$c;->e:LO0/i$c;

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto/16 :goto_6

    .line 36
    .line 37
    :cond_1
    :goto_0
    invoke-virtual {p0, v1}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :goto_1
    if-eqz p0, :cond_a

    .line 42
    .line 43
    iget v1, p0, LO0/i$c;->d:I

    .line 44
    .line 45
    and-int/2addr v1, v0

    .line 46
    if-eqz v1, :cond_a

    .line 47
    .line 48
    iget v1, p0, LO0/i$c;->c:I

    .line 49
    .line 50
    and-int/2addr v1, v0

    .line 51
    if-eqz v1, :cond_9

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    move-object v3, p0

    .line 55
    move-object v4, v1

    .line 56
    :goto_2
    if-eqz v3, :cond_9

    .line 57
    .line 58
    instance-of v5, v3, Lo1/N0;

    .line 59
    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    check-cast v3, Lo1/N0;

    .line 63
    .line 64
    invoke-interface {v3}, Lo1/N0;->d2()V

    .line 65
    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_2
    iget v5, v3, LO0/i$c;->c:I

    .line 69
    .line 70
    and-int/2addr v5, v0

    .line 71
    if-eqz v5, :cond_8

    .line 72
    .line 73
    instance-of v5, v3, Lo1/m;

    .line 74
    .line 75
    if-eqz v5, :cond_8

    .line 76
    .line 77
    move-object v5, v3

    .line 78
    check-cast v5, Lo1/m;

    .line 79
    .line 80
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 81
    .line 82
    const/4 v6, 0x0

    .line 83
    move v7, v6

    .line 84
    :goto_3
    const/4 v8, 0x1

    .line 85
    if-eqz v5, :cond_7

    .line 86
    .line 87
    iget v9, v5, LO0/i$c;->c:I

    .line 88
    .line 89
    and-int/2addr v9, v0

    .line 90
    if-eqz v9, :cond_6

    .line 91
    .line 92
    add-int/lit8 v7, v7, 0x1

    .line 93
    .line 94
    if-ne v7, v8, :cond_3

    .line 95
    .line 96
    move-object v3, v5

    .line 97
    goto :goto_4

    .line 98
    :cond_3
    if-nez v4, :cond_4

    .line 99
    .line 100
    new-instance v4, LB0/c;

    .line 101
    .line 102
    const/16 v8, 0x10

    .line 103
    .line 104
    new-array v8, v8, [LO0/i$c;

    .line 105
    .line 106
    invoke-direct {v4, v6, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    if-eqz v3, :cond_5

    .line 110
    .line 111
    invoke-virtual {v4, v3}, LB0/c;->e(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    move-object v3, v1

    .line 115
    :cond_5
    invoke-virtual {v4, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    :goto_4
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 119
    .line 120
    goto :goto_3

    .line 121
    :cond_7
    if-ne v7, v8, :cond_8

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_8
    :goto_5
    invoke-static {v4}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    goto :goto_2

    .line 129
    :cond_9
    if-eq p0, v2, :cond_a

    .line 130
    .line 131
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_a
    :goto_6
    return-void
.end method

.method public final O0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/d0;->r0:LY0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v1, p0, Lo1/d0;->e0:J

    .line 6
    .line 7
    iget v3, p0, Lo1/d0;->f0:F

    .line 8
    .line 9
    invoke-virtual {p0, v1, v2, v3, v0}, Lo1/d0;->W(JFLY0/e;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 14
    .line 15
    iget v2, p0, Lo1/d0;->f0:F

    .line 16
    .line 17
    iget-object v3, p0, Lo1/d0;->Y:Loi/l;

    .line 18
    .line 19
    invoke-virtual {p0, v0, v1, v2, v3}, Lo1/d0;->X(JFLoi/l;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V
    .locals 18

    .line 1
    const/4 v11, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    move-object/from16 v0, p0

    .line 5
    .line 6
    move-object/from16 v1, p2

    .line 7
    .line 8
    move-wide/from16 v2, p3

    .line 9
    .line 10
    move-object/from16 v4, p5

    .line 11
    .line 12
    move/from16 v5, p6

    .line 13
    .line 14
    move/from16 v6, p7

    .line 15
    .line 16
    invoke-virtual/range {v0 .. v6}, Lo1/d0;->z1(Lo1/d0$e;JLo1/u;IZ)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    move/from16 v7, p6

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v12, 0x2

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v0, 0x3

    .line 26
    if-ne v7, v0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v1, 0x4

    .line 30
    if-ne v7, v1, :cond_10

    .line 31
    .line 32
    :goto_0
    move-object/from16 v1, p1

    .line 33
    .line 34
    move-object v2, v10

    .line 35
    :goto_1
    if-eqz v1, :cond_10

    .line 36
    .line 37
    instance-of v3, v1, Lo1/D0;

    .line 38
    .line 39
    if-eqz v3, :cond_9

    .line 40
    .line 41
    check-cast v1, Lo1/D0;

    .line 42
    .line 43
    invoke-interface {v1}, Lo1/D0;->S0()J

    .line 44
    .line 45
    .line 46
    move-result-wide v1

    .line 47
    const/16 v3, 0x20

    .line 48
    .line 49
    shr-long v3, p3, v3

    .line 50
    .line 51
    long-to-int v3, v3

    .line 52
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    move-object/from16 v5, p0

    .line 57
    .line 58
    iget-object v6, v5, Lo1/d0;->M:Lo1/E;

    .line 59
    .line 60
    iget-object v8, v6, Lo1/E;->c0:LO1/n;

    .line 61
    .line 62
    sget v9, Lo1/J0;->b:I

    .line 63
    .line 64
    const-wide/high16 v14, -0x8000000000000000L

    .line 65
    .line 66
    and-long/2addr v14, v1

    .line 67
    const-wide/16 v16, 0x0

    .line 68
    .line 69
    cmp-long v9, v14, v16

    .line 70
    .line 71
    if-eqz v9, :cond_3

    .line 72
    .line 73
    sget-object v14, LO1/n;->Ltr:LO1/n;

    .line 74
    .line 75
    if-ne v8, v14, :cond_2

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_2
    invoke-static {v12, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    goto :goto_3

    .line 83
    :cond_3
    :goto_2
    invoke-static {v13, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    :goto_3
    neg-int v8, v8

    .line 88
    int-to-float v8, v8

    .line 89
    cmpl-float v4, v4, v8

    .line 90
    .line 91
    if-ltz v4, :cond_10

    .line 92
    .line 93
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-virtual {v5}, Lm1/y0;->T()I

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    iget-object v6, v6, Lo1/E;->c0:LO1/n;

    .line 102
    .line 103
    if-eqz v9, :cond_5

    .line 104
    .line 105
    sget-object v8, LO1/n;->Ltr:LO1/n;

    .line 106
    .line 107
    if-ne v6, v8, :cond_4

    .line 108
    .line 109
    goto :goto_4

    .line 110
    :cond_4
    invoke-static {v13, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    goto :goto_5

    .line 115
    :cond_5
    :goto_4
    invoke-static {v12, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    :goto_5
    add-int/2addr v4, v6

    .line 120
    int-to-float v4, v4

    .line 121
    cmpg-float v3, v3, v4

    .line 122
    .line 123
    if-gez v3, :cond_10

    .line 124
    .line 125
    const-wide v3, 0xffffffffL

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    and-long v3, p3, v3

    .line 131
    .line 132
    long-to-int v3, v3

    .line 133
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-static {v11, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    neg-int v6, v6

    .line 142
    int-to-float v6, v6

    .line 143
    cmpl-float v4, v4, v6

    .line 144
    .line 145
    if-ltz v4, :cond_10

    .line 146
    .line 147
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    invoke-virtual {v5}, Lm1/y0;->Q()I

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    invoke-static {v0, v1, v2}, Lo1/J0$a;->a(IJ)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    add-int/2addr v0, v4

    .line 160
    int-to-float v0, v0

    .line 161
    cmpg-float v0, v3, v0

    .line 162
    .line 163
    if-gez v0, :cond_10

    .line 164
    .line 165
    new-instance v0, Lo1/d0$g;

    .line 166
    .line 167
    move-object/from16 v2, p1

    .line 168
    .line 169
    move-object/from16 v3, p2

    .line 170
    .line 171
    move-object/from16 v6, p5

    .line 172
    .line 173
    move/from16 v8, p7

    .line 174
    .line 175
    move/from16 v9, p8

    .line 176
    .line 177
    move/from16 v10, p9

    .line 178
    .line 179
    move-object v1, v5

    .line 180
    move-wide/from16 v4, p3

    .line 181
    .line 182
    invoke-direct/range {v0 .. v10}, Lo1/d0$g;-><init>(Lo1/d0;LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V

    .line 183
    .line 184
    .line 185
    move-object v3, v2

    .line 186
    iget v1, v6, Lo1/u;->c:I

    .line 187
    .line 188
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    iget-object v4, v6, Lo1/u;->b:LF/D;

    .line 193
    .line 194
    iget-object v5, v6, Lo1/u;->a:LF/H;

    .line 195
    .line 196
    const/4 v7, 0x0

    .line 197
    if-ne v1, v2, :cond_6

    .line 198
    .line 199
    iget v1, v6, Lo1/u;->c:I

    .line 200
    .line 201
    add-int/lit8 v2, v1, 0x1

    .line 202
    .line 203
    iget v9, v5, LF/P;->b:I

    .line 204
    .line 205
    invoke-virtual {v6, v2, v9}, Lo1/u;->e(II)V

    .line 206
    .line 207
    .line 208
    iget v2, v6, Lo1/u;->c:I

    .line 209
    .line 210
    add-int/2addr v2, v11

    .line 211
    iput v2, v6, Lo1/u;->c:I

    .line 212
    .line 213
    invoke-virtual {v5, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v7, v8, v11}, LIj/b;->b(FZZ)J

    .line 217
    .line 218
    .line 219
    move-result-wide v2

    .line 220
    invoke-virtual {v4, v2, v3}, LF/D;->a(J)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0}, Lo1/d0$g;->invoke()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    iput v1, v6, Lo1/u;->c:I

    .line 227
    .line 228
    return-void

    .line 229
    :cond_6
    invoke-virtual {v6}, Lo1/u;->d()J

    .line 230
    .line 231
    .line 232
    move-result-wide v1

    .line 233
    iget v9, v6, Lo1/u;->c:I

    .line 234
    .line 235
    invoke-static {v1, v2}, Lo1/p;->c(J)Z

    .line 236
    .line 237
    .line 238
    move-result v10

    .line 239
    if-eqz v10, :cond_8

    .line 240
    .line 241
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    iput v1, v6, Lo1/u;->c:I

    .line 246
    .line 247
    add-int/lit8 v2, v1, 0x1

    .line 248
    .line 249
    iget v10, v5, LF/P;->b:I

    .line 250
    .line 251
    invoke-virtual {v6, v2, v10}, Lo1/u;->e(II)V

    .line 252
    .line 253
    .line 254
    iget v2, v6, Lo1/u;->c:I

    .line 255
    .line 256
    add-int/2addr v2, v11

    .line 257
    iput v2, v6, Lo1/u;->c:I

    .line 258
    .line 259
    invoke-virtual {v5, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 260
    .line 261
    .line 262
    invoke-static {v7, v8, v11}, LIj/b;->b(FZZ)J

    .line 263
    .line 264
    .line 265
    move-result-wide v2

    .line 266
    invoke-virtual {v4, v2, v3}, LF/D;->a(J)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v0}, Lo1/d0$g;->invoke()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    iput v1, v6, Lo1/u;->c:I

    .line 273
    .line 274
    invoke-virtual {v6}, Lo1/u;->d()J

    .line 275
    .line 276
    .line 277
    move-result-wide v0

    .line 278
    invoke-static {v0, v1}, Lo1/p;->b(J)F

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    cmpg-float v0, v0, v7

    .line 283
    .line 284
    if-gez v0, :cond_7

    .line 285
    .line 286
    add-int/lit8 v0, v9, 0x1

    .line 287
    .line 288
    iget v1, v6, Lo1/u;->c:I

    .line 289
    .line 290
    add-int/2addr v1, v11

    .line 291
    invoke-virtual {v6, v0, v1}, Lo1/u;->e(II)V

    .line 292
    .line 293
    .line 294
    :cond_7
    iput v9, v6, Lo1/u;->c:I

    .line 295
    .line 296
    return-void

    .line 297
    :cond_8
    invoke-static {v1, v2}, Lo1/p;->b(J)F

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    cmpl-float v1, v1, v7

    .line 302
    .line 303
    if-lez v1, :cond_12

    .line 304
    .line 305
    iget v1, v6, Lo1/u;->c:I

    .line 306
    .line 307
    add-int/lit8 v2, v1, 0x1

    .line 308
    .line 309
    iget v9, v5, LF/P;->b:I

    .line 310
    .line 311
    invoke-virtual {v6, v2, v9}, Lo1/u;->e(II)V

    .line 312
    .line 313
    .line 314
    iget v2, v6, Lo1/u;->c:I

    .line 315
    .line 316
    add-int/2addr v2, v11

    .line 317
    iput v2, v6, Lo1/u;->c:I

    .line 318
    .line 319
    invoke-virtual {v5, v3}, LF/H;->g(Ljava/lang/Object;)V

    .line 320
    .line 321
    .line 322
    invoke-static {v7, v8, v11}, LIj/b;->b(FZZ)J

    .line 323
    .line 324
    .line 325
    move-result-wide v2

    .line 326
    invoke-virtual {v4, v2, v3}, LF/D;->a(J)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0}, Lo1/d0$g;->invoke()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    iput v1, v6, Lo1/u;->c:I

    .line 333
    .line 334
    return-void

    .line 335
    :cond_9
    move-object/from16 v3, p1

    .line 336
    .line 337
    move-object/from16 v6, p5

    .line 338
    .line 339
    move/from16 v8, p7

    .line 340
    .line 341
    iget v4, v1, LO0/i$c;->c:I

    .line 342
    .line 343
    const/16 v5, 0x10

    .line 344
    .line 345
    and-int/2addr v4, v5

    .line 346
    if-eqz v4, :cond_f

    .line 347
    .line 348
    instance-of v4, v1, Lo1/m;

    .line 349
    .line 350
    if-eqz v4, :cond_f

    .line 351
    .line 352
    move-object v4, v1

    .line 353
    check-cast v4, Lo1/m;

    .line 354
    .line 355
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 356
    .line 357
    move v7, v13

    .line 358
    :goto_6
    if-eqz v4, :cond_e

    .line 359
    .line 360
    iget v9, v4, LO0/i$c;->c:I

    .line 361
    .line 362
    and-int/2addr v9, v5

    .line 363
    if-eqz v9, :cond_d

    .line 364
    .line 365
    add-int/2addr v7, v11

    .line 366
    if-ne v7, v11, :cond_a

    .line 367
    .line 368
    move-object v1, v4

    .line 369
    goto :goto_7

    .line 370
    :cond_a
    if-nez v2, :cond_b

    .line 371
    .line 372
    new-instance v2, LB0/c;

    .line 373
    .line 374
    new-array v9, v5, [LO0/i$c;

    .line 375
    .line 376
    invoke-direct {v2, v13, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    :cond_b
    if-eqz v1, :cond_c

    .line 380
    .line 381
    invoke-virtual {v2, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 382
    .line 383
    .line 384
    move-object v1, v10

    .line 385
    :cond_c
    invoke-virtual {v2, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 386
    .line 387
    .line 388
    :cond_d
    :goto_7
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 389
    .line 390
    goto :goto_6

    .line 391
    :cond_e
    if-ne v7, v11, :cond_f

    .line 392
    .line 393
    :goto_8
    move/from16 v7, p6

    .line 394
    .line 395
    goto/16 :goto_1

    .line 396
    .line 397
    :cond_f
    invoke-static {v2}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    goto :goto_8

    .line 402
    :cond_10
    move-object/from16 v3, p1

    .line 403
    .line 404
    move-object/from16 v6, p5

    .line 405
    .line 406
    move/from16 v8, p7

    .line 407
    .line 408
    if-eqz p9, :cond_11

    .line 409
    .line 410
    invoke-virtual/range {p0 .. p8}, Lo1/d0;->t1(LO0/i$c;Lo1/d0$e;JLo1/u;IZF)V

    .line 411
    .line 412
    .line 413
    return-void

    .line 414
    :cond_11
    move-object/from16 v1, p2

    .line 415
    .line 416
    invoke-interface {v1, v3}, Lo1/d0$e;->b(LO0/i$c;)Z

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    if-eqz v0, :cond_19

    .line 421
    .line 422
    new-instance v0, Lo1/f0;

    .line 423
    .line 424
    move-wide/from16 v4, p3

    .line 425
    .line 426
    move/from16 v7, p6

    .line 427
    .line 428
    move/from16 v9, p8

    .line 429
    .line 430
    move-object v2, v3

    .line 431
    move-object v3, v1

    .line 432
    move-object/from16 v1, p0

    .line 433
    .line 434
    invoke-direct/range {v0 .. v9}, Lo1/f0;-><init>(Lo1/d0;LO0/i$c;Lo1/d0$e;JLo1/u;IZF)V

    .line 435
    .line 436
    .line 437
    iget v1, v6, Lo1/u;->c:I

    .line 438
    .line 439
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 440
    .line 441
    .line 442
    move-result v3

    .line 443
    iget-object v4, v6, Lo1/u;->b:LF/D;

    .line 444
    .line 445
    iget-object v5, v6, Lo1/u;->a:LF/H;

    .line 446
    .line 447
    if-ne v1, v3, :cond_16

    .line 448
    .line 449
    iget v1, v6, Lo1/u;->c:I

    .line 450
    .line 451
    add-int/lit8 v3, v1, 0x1

    .line 452
    .line 453
    iget v7, v5, LF/P;->b:I

    .line 454
    .line 455
    invoke-virtual {v6, v3, v7}, Lo1/u;->e(II)V

    .line 456
    .line 457
    .line 458
    iget v7, v6, Lo1/u;->c:I

    .line 459
    .line 460
    add-int/2addr v7, v11

    .line 461
    iput v7, v6, Lo1/u;->c:I

    .line 462
    .line 463
    invoke-virtual {v5, v2}, LF/H;->g(Ljava/lang/Object;)V

    .line 464
    .line 465
    .line 466
    invoke-static {v9, v8, v13}, LIj/b;->b(FZZ)J

    .line 467
    .line 468
    .line 469
    move-result-wide v7

    .line 470
    invoke-virtual {v4, v7, v8}, LF/D;->a(J)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v0}, Lo1/f0;->invoke()Ljava/lang/Object;

    .line 474
    .line 475
    .line 476
    iput v1, v6, Lo1/u;->c:I

    .line 477
    .line 478
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 479
    .line 480
    .line 481
    move-result v0

    .line 482
    if-eq v3, v0, :cond_13

    .line 483
    .line 484
    invoke-virtual {v6}, Lo1/u;->d()J

    .line 485
    .line 486
    .line 487
    move-result-wide v0

    .line 488
    invoke-static {v0, v1}, Lo1/p;->c(J)Z

    .line 489
    .line 490
    .line 491
    move-result v0

    .line 492
    if-eqz v0, :cond_12

    .line 493
    .line 494
    goto :goto_9

    .line 495
    :cond_12
    return-void

    .line 496
    :cond_13
    :goto_9
    iget v0, v6, Lo1/u;->c:I

    .line 497
    .line 498
    add-int/lit8 v1, v0, 0x1

    .line 499
    .line 500
    invoke-virtual {v5, v1}, LF/H;->l(I)Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    if-ltz v1, :cond_15

    .line 504
    .line 505
    iget v2, v4, LF/p;->b:I

    .line 506
    .line 507
    if-ge v1, v2, :cond_15

    .line 508
    .line 509
    iget-object v3, v4, LF/p;->a:[J

    .line 510
    .line 511
    aget-wide v5, v3, v1

    .line 512
    .line 513
    add-int/lit8 v5, v2, -0x1

    .line 514
    .line 515
    if-eq v1, v5, :cond_14

    .line 516
    .line 517
    add-int/2addr v0, v12

    .line 518
    invoke-static {v3, v3, v1, v0, v2}, Lla/f0;->j([J[JIII)V

    .line 519
    .line 520
    .line 521
    :cond_14
    iget v0, v4, LF/p;->b:I

    .line 522
    .line 523
    add-int/lit8 v0, v0, -0x1

    .line 524
    .line 525
    iput v0, v4, LF/p;->b:I

    .line 526
    .line 527
    return-void

    .line 528
    :cond_15
    const-string v0, "Index must be between 0 and size"

    .line 529
    .line 530
    invoke-static {v0}, LE/a;->m(Ljava/lang/String;)V

    .line 531
    .line 532
    .line 533
    throw v10

    .line 534
    :cond_16
    invoke-virtual {v6}, Lo1/u;->d()J

    .line 535
    .line 536
    .line 537
    move-result-wide v14

    .line 538
    iget v1, v6, Lo1/u;->c:I

    .line 539
    .line 540
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 541
    .line 542
    .line 543
    move-result v3

    .line 544
    iput v3, v6, Lo1/u;->c:I

    .line 545
    .line 546
    add-int/lit8 v7, v3, 0x1

    .line 547
    .line 548
    iget v10, v5, LF/P;->b:I

    .line 549
    .line 550
    invoke-virtual {v6, v7, v10}, Lo1/u;->e(II)V

    .line 551
    .line 552
    .line 553
    iget v7, v6, Lo1/u;->c:I

    .line 554
    .line 555
    add-int/2addr v7, v11

    .line 556
    iput v7, v6, Lo1/u;->c:I

    .line 557
    .line 558
    invoke-virtual {v5, v2}, LF/H;->g(Ljava/lang/Object;)V

    .line 559
    .line 560
    .line 561
    invoke-static {v9, v8, v13}, LIj/b;->b(FZZ)J

    .line 562
    .line 563
    .line 564
    move-result-wide v7

    .line 565
    invoke-virtual {v4, v7, v8}, LF/D;->a(J)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v0}, Lo1/f0;->invoke()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    iput v3, v6, Lo1/u;->c:I

    .line 572
    .line 573
    invoke-virtual {v6}, Lo1/u;->d()J

    .line 574
    .line 575
    .line 576
    move-result-wide v2

    .line 577
    iget v0, v6, Lo1/u;->c:I

    .line 578
    .line 579
    add-int/2addr v0, v11

    .line 580
    invoke-static {v6}, Lbi/o;->s(Ljava/util/List;)I

    .line 581
    .line 582
    .line 583
    move-result v4

    .line 584
    if-ge v0, v4, :cond_18

    .line 585
    .line 586
    invoke-static {v14, v15, v2, v3}, Lo1/p;->a(JJ)I

    .line 587
    .line 588
    .line 589
    move-result v0

    .line 590
    if-lez v0, :cond_18

    .line 591
    .line 592
    add-int/lit8 v0, v1, 0x1

    .line 593
    .line 594
    invoke-static {v2, v3}, Lo1/p;->c(J)Z

    .line 595
    .line 596
    .line 597
    move-result v2

    .line 598
    if-eqz v2, :cond_17

    .line 599
    .line 600
    iget v2, v6, Lo1/u;->c:I

    .line 601
    .line 602
    add-int/2addr v2, v12

    .line 603
    goto :goto_a

    .line 604
    :cond_17
    iget v2, v6, Lo1/u;->c:I

    .line 605
    .line 606
    add-int/2addr v2, v11

    .line 607
    :goto_a
    invoke-virtual {v6, v0, v2}, Lo1/u;->e(II)V

    .line 608
    .line 609
    .line 610
    goto :goto_b

    .line 611
    :cond_18
    iget v0, v6, Lo1/u;->c:I

    .line 612
    .line 613
    add-int/2addr v0, v11

    .line 614
    iget v2, v5, LF/P;->b:I

    .line 615
    .line 616
    invoke-virtual {v6, v0, v2}, Lo1/u;->e(II)V

    .line 617
    .line 618
    .line 619
    :goto_b
    iput v1, v6, Lo1/u;->c:I

    .line 620
    .line 621
    return-void

    .line 622
    :cond_19
    move/from16 v9, p8

    .line 623
    .line 624
    move-object v2, v3

    .line 625
    invoke-interface/range {p2 .. p2}, Lo1/d0$e;->a()I

    .line 626
    .line 627
    .line 628
    move-result v0

    .line 629
    invoke-static {v2, v0}, Lo1/g0;->a(Lo1/j;I)LO0/i$c;

    .line 630
    .line 631
    .line 632
    move-result-object v1

    .line 633
    const/4 v9, 0x0

    .line 634
    move-object/from16 v0, p0

    .line 635
    .line 636
    move-object/from16 v2, p2

    .line 637
    .line 638
    move-wide/from16 v3, p3

    .line 639
    .line 640
    move-object v5, v6

    .line 641
    move v7, v8

    .line 642
    move/from16 v6, p6

    .line 643
    .line 644
    move/from16 v8, p8

    .line 645
    .line 646
    invoke-virtual/range {v0 .. v9}, Lo1/d0;->P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V

    .line 647
    .line 648
    .line 649
    return-void
.end method

.method public Q1(LV0/x;LY0/e;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo1/d0;->Y0(LV0/x;LY0/e;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final R1(JFLoi/l;LY0/e;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;",
            "LY0/e;",
            ")V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lo1/d0;->M:Lo1/E;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p5, :cond_3

    .line 6
    .line 7
    if-nez p4, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string p4, "both ways to create layers shouldn\'t be used together"

    .line 11
    .line 12
    invoke-static {p4}, Ll1/a;->a(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :goto_0
    iget-object p4, p0, Lo1/d0;->r0:LY0/e;

    .line 16
    .line 17
    if-eq p4, p5, :cond_1

    .line 18
    .line 19
    iput-object v2, p0, Lo1/d0;->r0:LY0/e;

    .line 20
    .line 21
    invoke-virtual {p0, v2, v0}, Lo1/d0;->g2(Loi/l;Z)V

    .line 22
    .line 23
    .line 24
    iput-object p5, p0, Lo1/d0;->r0:LY0/e;

    .line 25
    .line 26
    :cond_1
    iget-object p4, p0, Lo1/d0;->q0:Lo1/p0;

    .line 27
    .line 28
    if-nez p4, :cond_5

    .line 29
    .line 30
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 31
    .line 32
    .line 33
    move-result-object p4

    .line 34
    iget-object v2, p0, Lo1/d0;->n0:Lo1/e0;

    .line 35
    .line 36
    if-nez v2, :cond_2

    .line 37
    .line 38
    new-instance v2, Lcom/apple/android/music/common/o0;

    .line 39
    .line 40
    const/4 v3, 0x2

    .line 41
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/common/o0;-><init>(Ljava/lang/Object;I)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lo1/e0;

    .line 45
    .line 46
    invoke-direct {v3, p0, v2}, Lo1/e0;-><init>(Lo1/d0;Lcom/apple/android/music/common/o0;)V

    .line 47
    .line 48
    .line 49
    iput-object v3, p0, Lo1/d0;->n0:Lo1/e0;

    .line 50
    .line 51
    move-object v2, v3

    .line 52
    :cond_2
    check-cast p4, Landroidx/compose/ui/platform/a;

    .line 53
    .line 54
    iget-object v3, p0, Lo1/d0;->o0:Lo1/d0$f;

    .line 55
    .line 56
    invoke-virtual {p4, v2, v3, p5}, Landroidx/compose/ui/platform/a;->n(Loi/p;Lo1/d0$f;LY0/e;)Lo1/p0;

    .line 57
    .line 58
    .line 59
    move-result-object p4

    .line 60
    iget-wide v4, p0, Lm1/y0;->c:J

    .line 61
    .line 62
    invoke-interface {p4, v4, v5}, Lo1/p0;->d(J)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p4, p1, p2}, Lo1/p0;->j(J)V

    .line 66
    .line 67
    .line 68
    iput-object p4, p0, Lo1/d0;->q0:Lo1/p0;

    .line 69
    .line 70
    const/4 p4, 0x1

    .line 71
    iput-boolean p4, v1, Lo1/E;->m0:Z

    .line 72
    .line 73
    invoke-virtual {v3}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_3
    iget-object p5, p0, Lo1/d0;->r0:LY0/e;

    .line 78
    .line 79
    if-eqz p5, :cond_4

    .line 80
    .line 81
    iput-object v2, p0, Lo1/d0;->r0:LY0/e;

    .line 82
    .line 83
    invoke-virtual {p0, v2, v0}, Lo1/d0;->g2(Loi/l;Z)V

    .line 84
    .line 85
    .line 86
    :cond_4
    invoke-virtual {p0, p4, v0}, Lo1/d0;->g2(Loi/l;Z)V

    .line 87
    .line 88
    .line 89
    :cond_5
    :goto_1
    iget-wide p4, p0, Lo1/d0;->e0:J

    .line 90
    .line 91
    invoke-static {p4, p5, p1, p2}, LO1/j;->b(JJ)Z

    .line 92
    .line 93
    .line 94
    move-result p4

    .line 95
    if-nez p4, :cond_8

    .line 96
    .line 97
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 98
    .line 99
    .line 100
    move-result-object p4

    .line 101
    const/high16 p5, -0x3f800000    # -4.0f

    .line 102
    .line 103
    check-cast p4, Landroidx/compose/ui/platform/a;

    .line 104
    .line 105
    invoke-virtual {p4, p5}, Landroidx/compose/ui/platform/a;->R(F)V

    .line 106
    .line 107
    .line 108
    iput-wide p1, p0, Lo1/d0;->e0:J

    .line 109
    .line 110
    iget-object p4, v1, Lo1/E;->j0:Lo1/J;

    .line 111
    .line 112
    iget-object p4, p4, Lo1/J;->p:Lo1/T;

    .line 113
    .line 114
    invoke-virtual {p4}, Lo1/T;->n0()V

    .line 115
    .line 116
    .line 117
    iget-object p4, p0, Lo1/d0;->q0:Lo1/p0;

    .line 118
    .line 119
    if-eqz p4, :cond_6

    .line 120
    .line 121
    invoke-interface {p4, p1, p2}, Lo1/p0;->j(J)V

    .line 122
    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_6
    iget-object p1, p0, Lo1/d0;->V:Lo1/d0;

    .line 126
    .line 127
    if-eqz p1, :cond_7

    .line 128
    .line 129
    invoke-virtual {p1}, Lo1/d0;->C1()V

    .line 130
    .line 131
    .line 132
    :cond_7
    :goto_2
    invoke-virtual {v1}, Lo1/E;->W()V

    .line 133
    .line 134
    .line 135
    invoke-static {p0}, Lo1/L;->J0(Lo1/d0;)V

    .line 136
    .line 137
    .line 138
    iget-object p1, v1, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 139
    .line 140
    if-eqz p1, :cond_8

    .line 141
    .line 142
    invoke-virtual {p1, v1}, Landroidx/compose/ui/platform/a;->C(Lo1/E;)V

    .line 143
    .line 144
    .line 145
    :cond_8
    iput p3, p0, Lo1/d0;->f0:F

    .line 146
    .line 147
    iget-object p1, v1, Lo1/E;->i0:Lo1/b0;

    .line 148
    .line 149
    iget-object p1, p1, Lo1/b0;->d:Lo1/d0;

    .line 150
    .line 151
    if-ne p0, p1, :cond_9

    .line 152
    .line 153
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-interface {p1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    invoke-virtual {p1, v1, v0}, Lx1/d;->e(Lo1/E;Z)V

    .line 162
    .line 163
    .line 164
    :cond_9
    iget-boolean p1, p0, Lo1/L;->l:Z

    .line 165
    .line 166
    if-nez p1, :cond_a

    .line 167
    .line 168
    invoke-virtual {p0}, Lo1/d0;->w0()Lm1/b0;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p0, p1}, Lo1/L;->n0(Lm1/b0;)V

    .line 173
    .line 174
    .line 175
    :cond_a
    return-void
.end method

.method public final S0(Lo1/d0;LU0/b;Z)V
    .locals 4

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lo1/d0;->V:Lo1/d0;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0, p1, p2, p3}, Lo1/d0;->S0(Lo1/d0;LU0/b;Z)V

    .line 9
    .line 10
    .line 11
    :cond_1
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 12
    .line 13
    const/16 p1, 0x20

    .line 14
    .line 15
    shr-long v2, v0, p1

    .line 16
    .line 17
    long-to-int v2, v2

    .line 18
    iget v3, p2, LU0/b;->a:F

    .line 19
    .line 20
    int-to-float v2, v2

    .line 21
    sub-float/2addr v3, v2

    .line 22
    iput v3, p2, LU0/b;->a:F

    .line 23
    .line 24
    iget v3, p2, LU0/b;->c:F

    .line 25
    .line 26
    sub-float/2addr v3, v2

    .line 27
    iput v3, p2, LU0/b;->c:F

    .line 28
    .line 29
    const-wide v2, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v0, v2

    .line 35
    long-to-int v0, v0

    .line 36
    iget v1, p2, LU0/b;->b:F

    .line 37
    .line 38
    int-to-float v0, v0

    .line 39
    sub-float/2addr v1, v0

    .line 40
    iput v1, p2, LU0/b;->b:F

    .line 41
    .line 42
    iget v1, p2, LU0/b;->d:F

    .line 43
    .line 44
    sub-float/2addr v1, v0

    .line 45
    iput v1, p2, LU0/b;->d:F

    .line 46
    .line 47
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-interface {v0, p2, v1}, Lo1/p0;->b(LU0/b;Z)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, Lo1/d0;->X:Z

    .line 56
    .line 57
    if-eqz v0, :cond_2

    .line 58
    .line 59
    if-eqz p3, :cond_2

    .line 60
    .line 61
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 62
    .line 63
    shr-long p0, v0, p1

    .line 64
    .line 65
    long-to-int p0, p0

    .line 66
    int-to-float p0, p0

    .line 67
    and-long/2addr v0, v2

    .line 68
    long-to-int p1, v0

    .line 69
    int-to-float p1, p1

    .line 70
    const/4 p3, 0x0

    .line 71
    invoke-virtual {p2, p3, p3, p0, p1}, LU0/b;->a(FFFF)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public final S1(LU0/b;ZZ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    const-wide v1, 0xffffffffL

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    const/16 v3, 0x20

    .line 9
    .line 10
    if-eqz v0, :cond_3

    .line 11
    .line 12
    iget-boolean v4, p0, Lo1/d0;->X:Z

    .line 13
    .line 14
    if-eqz v4, :cond_2

    .line 15
    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/d0;->m1()J

    .line 19
    .line 20
    .line 21
    move-result-wide p2

    .line 22
    shr-long v4, p2, v3

    .line 23
    .line 24
    long-to-int v4, v4

    .line 25
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    const/high16 v5, 0x40000000    # 2.0f

    .line 30
    .line 31
    div-float/2addr v4, v5

    .line 32
    and-long/2addr p2, v1

    .line 33
    long-to-int p2, p2

    .line 34
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    div-float/2addr p2, v5

    .line 39
    neg-float p3, v4

    .line 40
    neg-float v5, p2

    .line 41
    iget-wide v6, p0, Lm1/y0;->c:J

    .line 42
    .line 43
    shr-long v8, v6, v3

    .line 44
    .line 45
    long-to-int v8, v8

    .line 46
    int-to-float v8, v8

    .line 47
    add-float/2addr v8, v4

    .line 48
    and-long/2addr v6, v1

    .line 49
    long-to-int v4, v6

    .line 50
    int-to-float v4, v4

    .line 51
    add-float/2addr v4, p2

    .line 52
    invoke-virtual {p1, p3, v5, v8, v4}, LU0/b;->a(FFFF)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    if-eqz p2, :cond_1

    .line 57
    .line 58
    iget-wide p2, p0, Lm1/y0;->c:J

    .line 59
    .line 60
    shr-long v4, p2, v3

    .line 61
    .line 62
    long-to-int v4, v4

    .line 63
    int-to-float v4, v4

    .line 64
    and-long/2addr p2, v1

    .line 65
    long-to-int p2, p2

    .line 66
    int-to-float p2, p2

    .line 67
    const/4 p3, 0x0

    .line 68
    invoke-virtual {p1, p3, p3, v4, p2}, LU0/b;->a(FFFF)V

    .line 69
    .line 70
    .line 71
    :cond_1
    :goto_0
    invoke-virtual {p1}, LU0/b;->b()Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_2

    .line 76
    .line 77
    return-void

    .line 78
    :cond_2
    const/4 p2, 0x0

    .line 79
    invoke-interface {v0, p1, p2}, Lo1/p0;->b(LU0/b;Z)V

    .line 80
    .line 81
    .line 82
    :cond_3
    iget-wide p2, p0, Lo1/d0;->e0:J

    .line 83
    .line 84
    shr-long v3, p2, v3

    .line 85
    .line 86
    long-to-int p0, v3

    .line 87
    iget v0, p1, LU0/b;->a:F

    .line 88
    .line 89
    int-to-float p0, p0

    .line 90
    add-float/2addr v0, p0

    .line 91
    iput v0, p1, LU0/b;->a:F

    .line 92
    .line 93
    iget v0, p1, LU0/b;->c:F

    .line 94
    .line 95
    add-float/2addr v0, p0

    .line 96
    iput v0, p1, LU0/b;->c:F

    .line 97
    .line 98
    and-long/2addr p2, v1

    .line 99
    long-to-int p0, p2

    .line 100
    iget p2, p1, LU0/b;->b:F

    .line 101
    .line 102
    int-to-float p0, p0

    .line 103
    add-float/2addr p2, p0

    .line 104
    iput p2, p1, LU0/b;->b:F

    .line 105
    .line 106
    iget p2, p1, LU0/b;->d:F

    .line 107
    .line 108
    add-float/2addr p2, p0

    .line 109
    iput p2, p1, LU0/b;->d:F

    .line 110
    .line 111
    return-void
.end method

.method public final T1()Lo1/E;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    return-object p0
.end method

.method public final V0(Lo1/d0;J)J
    .locals 2

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    return-wide p2

    .line 4
    :cond_0
    iget-object v0, p0, Lo1/d0;->V:Lo1/d0;

    .line 5
    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    invoke-virtual {v0, p1, p2, p3}, Lo1/d0;->V0(Lo1/d0;J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p1

    .line 19
    invoke-virtual {p0, p1, p2}, Lo1/d0;->j1(J)J

    .line 20
    .line 21
    .line 22
    move-result-wide p0

    .line 23
    return-wide p0

    .line 24
    :cond_2
    :goto_0
    invoke-virtual {p0, p2, p3}, Lo1/d0;->j1(J)J

    .line 25
    .line 26
    .line 27
    move-result-wide p0

    .line 28
    return-wide p0
.end method

.method public W(JFLY0/e;)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lo1/d0;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-wide v1, p1, Lo1/N;->Q:J

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move v3, p3

    .line 17
    move-object v5, p4

    .line 18
    invoke-virtual/range {v0 .. v5}, Lo1/d0;->R1(JFLoi/l;LY0/e;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    move-object v0, p0

    .line 23
    move v3, p3

    .line 24
    move-object v5, p4

    .line 25
    const/4 v9, 0x0

    .line 26
    move-wide v6, p1

    .line 27
    move v8, v3

    .line 28
    move-object v10, v5

    .line 29
    move-object v5, v0

    .line 30
    invoke-virtual/range {v5 .. v10}, Lo1/d0;->R1(JFLoi/l;LY0/e;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final W0(J)J
    .locals 6

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v1, p1, v0

    .line 4
    .line 5
    long-to-int v1, v1

    .line 6
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    int-to-float v2, v2

    .line 15
    sub-float/2addr v1, v2

    .line 16
    const-wide v2, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p1, v2

    .line 22
    long-to-int p1, p1

    .line 23
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    int-to-float p0, p0

    .line 32
    sub-float/2addr p1, p0

    .line 33
    const/high16 p0, 0x40000000    # 2.0f

    .line 34
    .line 35
    div-float/2addr v1, p0

    .line 36
    const/4 p2, 0x0

    .line 37
    invoke-static {p2, v1}, Ljava/lang/Math;->max(FF)F

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    div-float/2addr p1, p0

    .line 42
    invoke-static {p2, p1}, Ljava/lang/Math;->max(FF)F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    int-to-long p1, p1

    .line 51
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    int-to-long v4, p0

    .line 56
    shl-long p0, p1, v0

    .line 57
    .line 58
    and-long v0, v4, v2

    .line 59
    .line 60
    or-long/2addr p0, v0

    .line 61
    return-wide p0
.end method

.method public final W1()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lo1/d0;->r0:LY0/e;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-object v1, p0, Lo1/d0;->r0:LY0/e;

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p0, v1, v0}, Lo1/d0;->g2(Loi/l;Z)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lo1/E;->f0(Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public X(JFLoi/l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JF",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-boolean v1, p0, Lo1/d0;->Q:Z

    .line 2
    .line 3
    if-eqz v1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-wide v1, v1, Lo1/N;->Q:J

    .line 13
    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v0, p0

    .line 16
    move v3, p3

    .line 17
    move-object v4, p4

    .line 18
    invoke-virtual/range {v0 .. v5}, Lo1/d0;->R1(JFLoi/l;LY0/e;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    const/4 v5, 0x0

    .line 23
    move-object v0, p0

    .line 24
    move-wide v1, p1

    .line 25
    move v3, p3

    .line 26
    move-object v4, p4

    .line 27
    invoke-virtual/range {v0 .. v5}, Lo1/d0;->R1(JFLoi/l;LY0/e;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final X0(JJ)F
    .locals 7

    .line 1
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    const/16 v1, 0x20

    .line 7
    .line 8
    shr-long v2, p3, v1

    .line 9
    .line 10
    long-to-int v2, v2

    .line 11
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    cmpl-float v0, v0, v2

    .line 16
    .line 17
    const-wide v2, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    if-ltz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    int-to-float v0, v0

    .line 29
    and-long v4, p3, v2

    .line 30
    .line 31
    long-to-int v4, v4

    .line 32
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    cmpl-float v0, v0, v4

    .line 37
    .line 38
    if-ltz v0, :cond_0

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_0
    invoke-virtual {p0, p3, p4}, Lo1/d0;->W0(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide p3

    .line 45
    shr-long v4, p3, v1

    .line 46
    .line 47
    long-to-int v0, v4

    .line 48
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    and-long/2addr p3, v2

    .line 53
    long-to-int p3, p3

    .line 54
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    shr-long v4, p1, v1

    .line 59
    .line 60
    long-to-int p4, v4

    .line 61
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    .line 63
    .line 64
    move-result p4

    .line 65
    const/4 v4, 0x0

    .line 66
    cmpg-float v5, p4, v4

    .line 67
    .line 68
    if-gez v5, :cond_1

    .line 69
    .line 70
    neg-float p4, p4

    .line 71
    goto :goto_0

    .line 72
    :cond_1
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    int-to-float v5, v5

    .line 77
    sub-float/2addr p4, v5

    .line 78
    :goto_0
    invoke-static {v4, p4}, Ljava/lang/Math;->max(FF)F

    .line 79
    .line 80
    .line 81
    move-result p4

    .line 82
    and-long/2addr p1, v2

    .line 83
    long-to-int p1, p1

    .line 84
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    cmpg-float p2, p1, v4

    .line 89
    .line 90
    if-gez p2, :cond_2

    .line 91
    .line 92
    neg-float p0, p1

    .line 93
    goto :goto_1

    .line 94
    :cond_2
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    int-to-float p0, p0

    .line 99
    sub-float p0, p1, p0

    .line 100
    .line 101
    :goto_1
    invoke-static {v4, p0}, Ljava/lang/Math;->max(FF)F

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    invoke-static {p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    int-to-long p1, p1

    .line 110
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 111
    .line 112
    .line 113
    move-result p0

    .line 114
    int-to-long v5, p0

    .line 115
    shl-long p0, p1, v1

    .line 116
    .line 117
    and-long/2addr v5, v2

    .line 118
    or-long/2addr p0, v5

    .line 119
    cmpl-float p2, v0, v4

    .line 120
    .line 121
    if-gtz p2, :cond_3

    .line 122
    .line 123
    cmpl-float p2, p3, v4

    .line 124
    .line 125
    if-lez p2, :cond_4

    .line 126
    .line 127
    :cond_3
    shr-long v4, p0, v1

    .line 128
    .line 129
    long-to-int p2, v4

    .line 130
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    cmpg-float p2, p2, v0

    .line 135
    .line 136
    if-gtz p2, :cond_4

    .line 137
    .line 138
    and-long v0, p0, v2

    .line 139
    .line 140
    long-to-int p2, v0

    .line 141
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    cmpg-float p2, p2, p3

    .line 146
    .line 147
    if-gtz p2, :cond_4

    .line 148
    .line 149
    invoke-static {p0, p1}, LU0/c;->d(J)F

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    return p0

    .line 154
    :cond_4
    :goto_2
    const/high16 p0, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 155
    .line 156
    return p0
.end method

.method public final X1(Lm1/b0;)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lo1/d0;->c0:Lm1/b0;

    .line 6
    .line 7
    if-eq v1, v2, :cond_18

    .line 8
    .line 9
    iput-object v1, v0, Lo1/d0;->c0:Lm1/b0;

    .line 10
    .line 11
    iget-object v3, v0, Lo1/d0;->M:Lo1/E;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-interface {v1}, Lm1/b0;->g()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    invoke-interface {v2}, Lm1/b0;->g()I

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-ne v5, v6, :cond_0

    .line 25
    .line 26
    invoke-interface {v1}, Lm1/b0;->e()I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    invoke-interface {v2}, Lm1/b0;->e()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eq v5, v2, :cond_f

    .line 35
    .line 36
    :cond_0
    invoke-interface {v1}, Lm1/b0;->g()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-interface {v1}, Lm1/b0;->e()I

    .line 41
    .line 42
    .line 43
    move-result v5

    .line 44
    iget-object v6, v0, Lo1/d0;->q0:Lo1/p0;

    .line 45
    .line 46
    const-wide v7, 0xffffffffL

    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    const/16 v9, 0x20

    .line 52
    .line 53
    if-eqz v6, :cond_1

    .line 54
    .line 55
    int-to-long v10, v2

    .line 56
    shl-long/2addr v10, v9

    .line 57
    int-to-long v12, v5

    .line 58
    and-long/2addr v12, v7

    .line 59
    or-long/2addr v10, v12

    .line 60
    invoke-interface {v6, v10, v11}, Lo1/p0;->d(J)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    invoke-virtual {v3}, Lo1/E;->h()Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_2

    .line 69
    .line 70
    iget-object v6, v0, Lo1/d0;->V:Lo1/d0;

    .line 71
    .line 72
    if-eqz v6, :cond_2

    .line 73
    .line 74
    invoke-virtual {v6}, Lo1/d0;->C1()V

    .line 75
    .line 76
    .line 77
    :cond_2
    :goto_0
    int-to-long v10, v2

    .line 78
    shl-long v9, v10, v9

    .line 79
    .line 80
    int-to-long v5, v5

    .line 81
    and-long/2addr v5, v7

    .line 82
    or-long/2addr v5, v9

    .line 83
    invoke-virtual {v0, v5, v6}, Lm1/y0;->Y(J)V

    .line 84
    .line 85
    .line 86
    iget-object v2, v0, Lo1/d0;->Y:Loi/l;

    .line 87
    .line 88
    if-eqz v2, :cond_3

    .line 89
    .line 90
    invoke-virtual {v0, v4}, Lo1/d0;->h2(Z)V

    .line 91
    .line 92
    .line 93
    :cond_3
    const/4 v2, 0x4

    .line 94
    invoke-static {v2}, Lo1/h0;->g(I)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    invoke-virtual {v0}, Lo1/d0;->n1()LO0/i$c;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-eqz v5, :cond_4

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_4
    iget-object v6, v6, LO0/i$c;->e:LO0/i$c;

    .line 106
    .line 107
    if-nez v6, :cond_5

    .line 108
    .line 109
    goto/16 :goto_7

    .line 110
    .line 111
    :cond_5
    :goto_1
    invoke-virtual {v0, v5}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    :goto_2
    if-eqz v5, :cond_e

    .line 116
    .line 117
    iget v7, v5, LO0/i$c;->d:I

    .line 118
    .line 119
    and-int/2addr v7, v2

    .line 120
    if-eqz v7, :cond_e

    .line 121
    .line 122
    iget v7, v5, LO0/i$c;->c:I

    .line 123
    .line 124
    and-int/2addr v7, v2

    .line 125
    if-eqz v7, :cond_d

    .line 126
    .line 127
    const/4 v7, 0x0

    .line 128
    move-object v8, v5

    .line 129
    move-object v9, v7

    .line 130
    :goto_3
    if-eqz v8, :cond_d

    .line 131
    .line 132
    instance-of v10, v8, Lo1/r;

    .line 133
    .line 134
    if-eqz v10, :cond_6

    .line 135
    .line 136
    check-cast v8, Lo1/r;

    .line 137
    .line 138
    invoke-interface {v8}, Lo1/r;->o1()V

    .line 139
    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_6
    iget v10, v8, LO0/i$c;->c:I

    .line 143
    .line 144
    and-int/2addr v10, v2

    .line 145
    if-eqz v10, :cond_c

    .line 146
    .line 147
    instance-of v10, v8, Lo1/m;

    .line 148
    .line 149
    if-eqz v10, :cond_c

    .line 150
    .line 151
    move-object v10, v8

    .line 152
    check-cast v10, Lo1/m;

    .line 153
    .line 154
    iget-object v10, v10, Lo1/m;->M:LO0/i$c;

    .line 155
    .line 156
    move v11, v4

    .line 157
    :goto_4
    const/4 v12, 0x1

    .line 158
    if-eqz v10, :cond_b

    .line 159
    .line 160
    iget v13, v10, LO0/i$c;->c:I

    .line 161
    .line 162
    and-int/2addr v13, v2

    .line 163
    if-eqz v13, :cond_a

    .line 164
    .line 165
    add-int/lit8 v11, v11, 0x1

    .line 166
    .line 167
    if-ne v11, v12, :cond_7

    .line 168
    .line 169
    move-object v8, v10

    .line 170
    goto :goto_5

    .line 171
    :cond_7
    if-nez v9, :cond_8

    .line 172
    .line 173
    new-instance v9, LB0/c;

    .line 174
    .line 175
    const/16 v12, 0x10

    .line 176
    .line 177
    new-array v12, v12, [LO0/i$c;

    .line 178
    .line 179
    invoke-direct {v9, v4, v12}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    :cond_8
    if-eqz v8, :cond_9

    .line 183
    .line 184
    invoke-virtual {v9, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    move-object v8, v7

    .line 188
    :cond_9
    invoke-virtual {v9, v10}, LB0/c;->e(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    :cond_a
    :goto_5
    iget-object v10, v10, LO0/i$c;->f:LO0/i$c;

    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_b
    if-ne v11, v12, :cond_c

    .line 195
    .line 196
    goto :goto_3

    .line 197
    :cond_c
    :goto_6
    invoke-static {v9}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 198
    .line 199
    .line 200
    move-result-object v8

    .line 201
    goto :goto_3

    .line 202
    :cond_d
    if-eq v5, v6, :cond_e

    .line 203
    .line 204
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_e
    :goto_7
    iget-object v2, v3, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 208
    .line 209
    if-eqz v2, :cond_f

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Landroidx/compose/ui/platform/a;->C(Lo1/E;)V

    .line 212
    .line 213
    .line 214
    :cond_f
    iget-object v2, v0, Lo1/d0;->d0:LF/G;

    .line 215
    .line 216
    if-eqz v2, :cond_10

    .line 217
    .line 218
    iget v2, v2, LF/N;->e:I

    .line 219
    .line 220
    if-eqz v2, :cond_10

    .line 221
    .line 222
    goto :goto_8

    .line 223
    :cond_10
    invoke-interface {v1}, Lm1/b0;->j()Ljava/util/Map;

    .line 224
    .line 225
    .line 226
    move-result-object v2

    .line 227
    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    .line 228
    .line 229
    .line 230
    move-result v2

    .line 231
    if-nez v2, :cond_18

    .line 232
    .line 233
    :goto_8
    iget-object v2, v0, Lo1/d0;->d0:LF/G;

    .line 234
    .line 235
    invoke-interface {v1}, Lm1/b0;->j()Ljava/util/Map;

    .line 236
    .line 237
    .line 238
    move-result-object v5

    .line 239
    if-nez v2, :cond_11

    .line 240
    .line 241
    goto :goto_b

    .line 242
    :cond_11
    iget v6, v2, LF/N;->e:I

    .line 243
    .line 244
    invoke-interface {v5}, Ljava/util/Map;->size()I

    .line 245
    .line 246
    .line 247
    move-result v7

    .line 248
    if-eq v6, v7, :cond_12

    .line 249
    .line 250
    goto :goto_b

    .line 251
    :cond_12
    iget-object v6, v2, LF/N;->b:[Ljava/lang/Object;

    .line 252
    .line 253
    iget-object v7, v2, LF/N;->c:[I

    .line 254
    .line 255
    iget-object v2, v2, LF/N;->a:[J

    .line 256
    .line 257
    array-length v8, v2

    .line 258
    add-int/lit8 v8, v8, -0x2

    .line 259
    .line 260
    if-ltz v8, :cond_18

    .line 261
    .line 262
    move v9, v4

    .line 263
    :goto_9
    aget-wide v10, v2, v9

    .line 264
    .line 265
    not-long v12, v10

    .line 266
    const/4 v14, 0x7

    .line 267
    shl-long/2addr v12, v14

    .line 268
    and-long/2addr v12, v10

    .line 269
    const-wide v14, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    and-long/2addr v12, v14

    .line 275
    cmp-long v12, v12, v14

    .line 276
    .line 277
    if-eqz v12, :cond_17

    .line 278
    .line 279
    sub-int v12, v9, v8

    .line 280
    .line 281
    not-int v12, v12

    .line 282
    ushr-int/lit8 v12, v12, 0x1f

    .line 283
    .line 284
    const/16 v13, 0x8

    .line 285
    .line 286
    rsub-int/lit8 v12, v12, 0x8

    .line 287
    .line 288
    move v14, v4

    .line 289
    :goto_a
    if-ge v14, v12, :cond_16

    .line 290
    .line 291
    const-wide/16 v15, 0xff

    .line 292
    .line 293
    and-long/2addr v15, v10

    .line 294
    const-wide/16 v17, 0x80

    .line 295
    .line 296
    cmp-long v15, v15, v17

    .line 297
    .line 298
    if-gez v15, :cond_15

    .line 299
    .line 300
    shl-int/lit8 v15, v9, 0x3

    .line 301
    .line 302
    add-int/2addr v15, v14

    .line 303
    aget-object v16, v6, v15

    .line 304
    .line 305
    aget v15, v7, v15

    .line 306
    .line 307
    move-object/from16 v4, v16

    .line 308
    .line 309
    check-cast v4, Lm1/a;

    .line 310
    .line 311
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v4

    .line 315
    check-cast v4, Ljava/lang/Integer;

    .line 316
    .line 317
    if-nez v4, :cond_13

    .line 318
    .line 319
    goto :goto_b

    .line 320
    :cond_13
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 321
    .line 322
    .line 323
    move-result v4

    .line 324
    if-eq v4, v15, :cond_15

    .line 325
    .line 326
    :goto_b
    iget-object v2, v3, Lo1/E;->j0:Lo1/J;

    .line 327
    .line 328
    iget-object v2, v2, Lo1/J;->p:Lo1/T;

    .line 329
    .line 330
    iget-object v2, v2, Lo1/T;->a0:Lo1/G;

    .line 331
    .line 332
    invoke-virtual {v2}, Lo1/a;->g()V

    .line 333
    .line 334
    .line 335
    iget-object v2, v0, Lo1/d0;->d0:LF/G;

    .line 336
    .line 337
    if-nez v2, :cond_14

    .line 338
    .line 339
    invoke-static {}, LF/O;->a()LF/G;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    iput-object v2, v0, Lo1/d0;->d0:LF/G;

    .line 344
    .line 345
    :cond_14
    invoke-virtual {v2}, LF/G;->c()V

    .line 346
    .line 347
    .line 348
    invoke-interface {v1}, Lm1/b0;->j()Ljava/util/Map;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-eqz v1, :cond_18

    .line 365
    .line 366
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    check-cast v1, Ljava/util/Map$Entry;

    .line 371
    .line 372
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object v1

    .line 380
    check-cast v1, Ljava/lang/Number;

    .line 381
    .line 382
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    invoke-virtual {v2, v1, v3}, LF/G;->h(ILjava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    goto :goto_c

    .line 390
    :cond_15
    shr-long/2addr v10, v13

    .line 391
    add-int/lit8 v14, v14, 0x1

    .line 392
    .line 393
    const/4 v4, 0x0

    .line 394
    goto :goto_a

    .line 395
    :cond_16
    if-ne v12, v13, :cond_18

    .line 396
    .line 397
    :cond_17
    if-eq v9, v8, :cond_18

    .line 398
    .line 399
    add-int/lit8 v9, v9, 0x1

    .line 400
    .line 401
    const/4 v4, 0x0

    .line 402
    goto/16 :goto_9

    .line 403
    .line 404
    :cond_18
    return-void
.end method

.method public final Y0(LV0/x;LY0/e;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lo1/p0;->f(LV0/x;LY0/e;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 10
    .line 11
    const/16 v2, 0x20

    .line 12
    .line 13
    shr-long v2, v0, v2

    .line 14
    .line 15
    long-to-int v2, v2

    .line 16
    int-to-float v2, v2

    .line 17
    const-wide v3, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr v0, v3

    .line 23
    long-to-int v0, v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-interface {p1, v2, v0}, LV0/x;->a(FF)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1, p2}, Lo1/d0;->d1(LV0/x;LY0/e;)V

    .line 29
    .line 30
    .line 31
    neg-float p0, v2

    .line 32
    neg-float p2, v0

    .line 33
    invoke-interface {p1, p0, p2}, LV0/x;->a(FF)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final Z0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lo1/d0;->W:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 10
    .line 11
    invoke-virtual {p0}, Lo1/E;->b()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final a2()LU0/d;
    .locals 8

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    sget-object v1, LU0/d;->e:LU0/d;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object v2, p0, Lo1/d0;->g0:LU0/b;

    .line 17
    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    new-instance v2, LU0/b;

    .line 21
    .line 22
    invoke-direct {v2}, LU0/b;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lo1/d0;->g0:LU0/b;

    .line 26
    .line 27
    :cond_1
    invoke-virtual {p0}, Lo1/d0;->m1()J

    .line 28
    .line 29
    .line 30
    move-result-wide v3

    .line 31
    invoke-virtual {p0, v3, v4}, Lo1/d0;->W0(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    const/16 v5, 0x20

    .line 36
    .line 37
    shr-long v5, v3, v5

    .line 38
    .line 39
    long-to-int v5, v5

    .line 40
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    .line 42
    .line 43
    move-result v6

    .line 44
    neg-float v6, v6

    .line 45
    iput v6, v2, LU0/b;->a:F

    .line 46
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
    move-result v4

    .line 58
    neg-float v4, v4

    .line 59
    iput v4, v2, LU0/b;->b:F

    .line 60
    .line 61
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    int-to-float v4, v4

    .line 66
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    add-float/2addr v5, v4

    .line 71
    iput v5, v2, LU0/b;->c:F

    .line 72
    .line 73
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 74
    .line 75
    .line 76
    move-result v4

    .line 77
    int-to-float v4, v4

    .line 78
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    add-float/2addr v3, v4

    .line 83
    iput v3, v2, LU0/b;->d:F

    .line 84
    .line 85
    :goto_0
    if-eq p0, v0, :cond_3

    .line 86
    .line 87
    const/4 v3, 0x0

    .line 88
    const/4 v4, 0x1

    .line 89
    invoke-virtual {p0, v2, v3, v4}, Lo1/d0;->S1(LU0/b;ZZ)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, LU0/b;->b()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_2

    .line 97
    .line 98
    :goto_1
    return-object v1

    .line 99
    :cond_2
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 100
    .line 101
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_3
    new-instance p0, LU0/d;

    .line 106
    .line 107
    iget v0, v2, LU0/b;->a:F

    .line 108
    .line 109
    iget v1, v2, LU0/b;->b:F

    .line 110
    .line 111
    iget v3, v2, LU0/b;->c:F

    .line 112
    .line 113
    iget v2, v2, LU0/b;->d:F

    .line 114
    .line 115
    invoke-direct {p0, v0, v1, v3, v2}, LU0/d;-><init>(FFFF)V

    .line 116
    .line 117
    .line 118
    return-object p0
.end method

.method public final b()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 6
    .line 7
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/E;->i0:Lo1/b0;

    .line 4
    .line 5
    const/16 v2, 0x40

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lo1/b0;->d(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v1, :cond_9

    .line 13
    .line 14
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 15
    .line 16
    .line 17
    new-instance p0, Lkotlin/jvm/internal/F;

    .line 18
    .line 19
    invoke-direct {p0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v1, v0, Lo1/E;->i0:Lo1/b0;

    .line 23
    .line 24
    iget-object v1, v1, Lo1/b0;->e:Lo1/I0;

    .line 25
    .line 26
    :goto_0
    if-eqz v1, :cond_8

    .line 27
    .line 28
    iget v4, v1, LO0/i$c;->c:I

    .line 29
    .line 30
    and-int/2addr v4, v2

    .line 31
    if-eqz v4, :cond_7

    .line 32
    .line 33
    move-object v4, v1

    .line 34
    move-object v5, v3

    .line 35
    :goto_1
    if-eqz v4, :cond_7

    .line 36
    .line 37
    instance-of v6, v4, Lo1/B0;

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    check-cast v4, Lo1/B0;

    .line 42
    .line 43
    iget-object v6, v0, Lo1/E;->b0:LO1/c;

    .line 44
    .line 45
    iget-object v7, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-interface {v4, v6, v7}, Lo1/B0;->q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iput-object v4, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 52
    .line 53
    goto :goto_4

    .line 54
    :cond_0
    iget v6, v4, LO0/i$c;->c:I

    .line 55
    .line 56
    and-int/2addr v6, v2

    .line 57
    if-eqz v6, :cond_6

    .line 58
    .line 59
    instance-of v6, v4, Lo1/m;

    .line 60
    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    move-object v6, v4

    .line 64
    check-cast v6, Lo1/m;

    .line 65
    .line 66
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 67
    .line 68
    const/4 v7, 0x0

    .line 69
    move v8, v7

    .line 70
    :goto_2
    const/4 v9, 0x1

    .line 71
    if-eqz v6, :cond_5

    .line 72
    .line 73
    iget v10, v6, LO0/i$c;->c:I

    .line 74
    .line 75
    and-int/2addr v10, v2

    .line 76
    if-eqz v10, :cond_4

    .line 77
    .line 78
    add-int/lit8 v8, v8, 0x1

    .line 79
    .line 80
    if-ne v8, v9, :cond_1

    .line 81
    .line 82
    move-object v4, v6

    .line 83
    goto :goto_3

    .line 84
    :cond_1
    if-nez v5, :cond_2

    .line 85
    .line 86
    new-instance v5, LB0/c;

    .line 87
    .line 88
    const/16 v9, 0x10

    .line 89
    .line 90
    new-array v9, v9, [LO0/i$c;

    .line 91
    .line 92
    invoke-direct {v5, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_2
    if-eqz v4, :cond_3

    .line 96
    .line 97
    invoke-virtual {v5, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    move-object v4, v3

    .line 101
    :cond_3
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_4
    :goto_3
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_5
    if-ne v8, v9, :cond_6

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_6
    :goto_4
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    goto :goto_1

    .line 115
    :cond_7
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_8
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 119
    .line 120
    return-object p0

    .line 121
    :cond_9
    return-object v3
.end method

.method public final d1(LV0/x;LY0/e;)V
    .locals 12

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Lo1/d0;->o1(I)LO0/i$c;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    if-nez v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0, p1, p2}, Lo1/d0;->Q1(LV0/x;LY0/e;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v2, p0, Lo1/d0;->M:Lo1/E;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-interface {v2}, Lo1/q0;->getSharedDrawScope()Lo1/H;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-wide v4, p0, Lm1/y0;->c:J

    .line 26
    .line 27
    invoke-static {v4, v5}, LO1/m;->c(J)J

    .line 28
    .line 29
    .line 30
    move-result-wide v5

    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x0

    .line 35
    move-object v10, v2

    .line 36
    :goto_0
    if-eqz v1, :cond_8

    .line 37
    .line 38
    instance-of v4, v1, Lo1/r;

    .line 39
    .line 40
    if-eqz v4, :cond_1

    .line 41
    .line 42
    move-object v8, v1

    .line 43
    check-cast v8, Lo1/r;

    .line 44
    .line 45
    move-object v7, p0

    .line 46
    move-object v4, p1

    .line 47
    move-object v9, p2

    .line 48
    invoke-virtual/range {v3 .. v9}, Lo1/H;->b(LV0/x;JLo1/d0;Lo1/r;LY0/e;)V

    .line 49
    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_1
    move-object v7, p0

    .line 53
    move-object v4, p1

    .line 54
    move-object v9, p2

    .line 55
    iget p0, v1, LO0/i$c;->c:I

    .line 56
    .line 57
    and-int/2addr p0, v0

    .line 58
    if-eqz p0, :cond_7

    .line 59
    .line 60
    instance-of p0, v1, Lo1/m;

    .line 61
    .line 62
    if-eqz p0, :cond_7

    .line 63
    .line 64
    move-object p0, v1

    .line 65
    check-cast p0, Lo1/m;

    .line 66
    .line 67
    iget-object p0, p0, Lo1/m;->M:LO0/i$c;

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    move p2, p1

    .line 71
    :goto_1
    const/4 v8, 0x1

    .line 72
    if-eqz p0, :cond_6

    .line 73
    .line 74
    iget v11, p0, LO0/i$c;->c:I

    .line 75
    .line 76
    and-int/2addr v11, v0

    .line 77
    if-eqz v11, :cond_5

    .line 78
    .line 79
    add-int/lit8 p2, p2, 0x1

    .line 80
    .line 81
    if-ne p2, v8, :cond_2

    .line 82
    .line 83
    move-object v1, p0

    .line 84
    goto :goto_2

    .line 85
    :cond_2
    if-nez v10, :cond_3

    .line 86
    .line 87
    new-instance v10, LB0/c;

    .line 88
    .line 89
    const/16 v8, 0x10

    .line 90
    .line 91
    new-array v8, v8, [LO0/i$c;

    .line 92
    .line 93
    invoke-direct {v10, p1, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_3
    if-eqz v1, :cond_4

    .line 97
    .line 98
    invoke-virtual {v10, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-object v1, v2

    .line 102
    :cond_4
    invoke-virtual {v10, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :cond_5
    :goto_2
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_6
    if-ne p2, v8, :cond_7

    .line 109
    .line 110
    :goto_3
    move-object p1, v4

    .line 111
    move-object p0, v7

    .line 112
    move-object p2, v9

    .line 113
    goto :goto_0

    .line 114
    :cond_7
    :goto_4
    invoke-static {v10}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    goto :goto_3

    .line 119
    :cond_8
    return-void
.end method

.method public final d2(Lo1/d0;[F)V
    .locals 5

    .line 1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lo1/d0;->V:Lo1/d0;

    .line 8
    .line 9
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lo1/d0;->d2(Lo1/d0;[F)V

    .line 13
    .line 14
    .line 15
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    invoke-static {v0, v1, v2, v3}, LO1/j;->b(JJ)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    sget-object p1, Lo1/d0;->w0:[F

    .line 26
    .line 27
    invoke-static {p1}, LV0/T;->d([F)V

    .line 28
    .line 29
    .line 30
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 31
    .line 32
    const/16 v2, 0x20

    .line 33
    .line 34
    shr-long v2, v0, v2

    .line 35
    .line 36
    long-to-int v2, v2

    .line 37
    int-to-float v2, v2

    .line 38
    neg-float v2, v2

    .line 39
    const-wide v3, 0xffffffffL

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    and-long/2addr v0, v3

    .line 45
    long-to-int v0, v0

    .line 46
    int-to-float v0, v0

    .line 47
    neg-float v0, v0

    .line 48
    invoke-static {p1, v2, v0}, LV0/T;->f([FFF)V

    .line 49
    .line 50
    .line 51
    invoke-static {p2, p1}, LV0/T;->e([F[F)V

    .line 52
    .line 53
    .line 54
    :cond_0
    iget-object p0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 55
    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    invoke-interface {p0, p2}, Lo1/p0;->i([F)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method

.method public final e1()Lm1/A;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final f2(Lo1/d0;[F)V
    .locals 6

    .line 1
    :goto_0
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p2}, Lo1/p0;->a([F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 15
    .line 16
    const-wide/16 v2, 0x0

    .line 17
    .line 18
    invoke-static {v0, v1, v2, v3}, LO1/j;->b(JJ)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-nez v2, :cond_1

    .line 23
    .line 24
    sget-object v2, Lo1/d0;->w0:[F

    .line 25
    .line 26
    invoke-static {v2}, LV0/T;->d([F)V

    .line 27
    .line 28
    .line 29
    const/16 v3, 0x20

    .line 30
    .line 31
    shr-long v3, v0, v3

    .line 32
    .line 33
    long-to-int v3, v3

    .line 34
    int-to-float v3, v3

    .line 35
    const-wide v4, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v0, v4

    .line 41
    long-to-int v0, v0

    .line 42
    int-to-float v0, v0

    .line 43
    invoke-static {v2, v3, v0}, LV0/T;->f([FFF)V

    .line 44
    .line 45
    .line 46
    invoke-static {p2, v2}, LV0/T;->e([F[F)V

    .line 47
    .line 48
    .line 49
    :cond_1
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 50
    .line 51
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    return-void
.end method

.method public abstract g1()V
.end method

.method public final g2(Loi/l;Z)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LV0/M;",
            "Lkotlin/Unit;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lo1/d0;->r0:LY0/e;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v0, "layerBlock can\'t be provided when explicitLayer is provided"

    .line 9
    .line 10
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 14
    const/4 v1, 0x1

    .line 15
    iget-object v2, p0, Lo1/d0;->M:Lo1/E;

    .line 16
    .line 17
    if-nez p2, :cond_3

    .line 18
    .line 19
    iget-object p2, p0, Lo1/d0;->Y:Loi/l;

    .line 20
    .line 21
    if-ne p2, p1, :cond_3

    .line 22
    .line 23
    iget-object p2, p0, Lo1/d0;->Z:LO1/c;

    .line 24
    .line 25
    iget-object v3, v2, Lo1/E;->b0:LO1/c;

    .line 26
    .line 27
    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_3

    .line 32
    .line 33
    iget-object p2, p0, Lo1/d0;->a0:LO1/n;

    .line 34
    .line 35
    iget-object v3, v2, Lo1/E;->c0:LO1/n;

    .line 36
    .line 37
    if-eq p2, v3, :cond_2

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move p2, v0

    .line 41
    goto :goto_2

    .line 42
    :cond_3
    :goto_1
    move p2, v1

    .line 43
    :goto_2
    iget-object v3, v2, Lo1/E;->b0:LO1/c;

    .line 44
    .line 45
    iput-object v3, p0, Lo1/d0;->Z:LO1/c;

    .line 46
    .line 47
    iget-object v3, v2, Lo1/E;->c0:LO1/n;

    .line 48
    .line 49
    iput-object v3, p0, Lo1/d0;->a0:LO1/n;

    .line 50
    .line 51
    invoke-virtual {v2}, Lo1/E;->b()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    iget-object v4, p0, Lo1/d0;->o0:Lo1/d0$f;

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    if-eqz v3, :cond_7

    .line 59
    .line 60
    if-eqz p1, :cond_7

    .line 61
    .line 62
    iput-object p1, p0, Lo1/d0;->Y:Loi/l;

    .line 63
    .line 64
    iget-object p1, p0, Lo1/d0;->q0:Lo1/p0;

    .line 65
    .line 66
    if-nez p1, :cond_5

    .line 67
    .line 68
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p2, p0, Lo1/d0;->n0:Lo1/e0;

    .line 73
    .line 74
    if-nez p2, :cond_4

    .line 75
    .line 76
    new-instance p2, Lcom/apple/android/music/common/o0;

    .line 77
    .line 78
    const/4 v0, 0x2

    .line 79
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/common/o0;-><init>(Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    new-instance v0, Lo1/e0;

    .line 83
    .line 84
    invoke-direct {v0, p0, p2}, Lo1/e0;-><init>(Lo1/d0;Lcom/apple/android/music/common/o0;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lo1/d0;->n0:Lo1/e0;

    .line 88
    .line 89
    move-object p2, v0

    .line 90
    :cond_4
    check-cast p1, Landroidx/compose/ui/platform/a;

    .line 91
    .line 92
    invoke-virtual {p1, p2, v4, v5}, Landroidx/compose/ui/platform/a;->n(Loi/p;Lo1/d0$f;LY0/e;)Lo1/p0;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iget-wide v5, p0, Lm1/y0;->c:J

    .line 97
    .line 98
    invoke-interface {p1, v5, v6}, Lo1/p0;->d(J)V

    .line 99
    .line 100
    .line 101
    iget-wide v5, p0, Lo1/d0;->e0:J

    .line 102
    .line 103
    invoke-interface {p1, v5, v6}, Lo1/p0;->j(J)V

    .line 104
    .line 105
    .line 106
    iput-object p1, p0, Lo1/d0;->q0:Lo1/p0;

    .line 107
    .line 108
    invoke-virtual {p0, v1}, Lo1/d0;->h2(Z)V

    .line 109
    .line 110
    .line 111
    iput-boolean v1, v2, Lo1/E;->m0:Z

    .line 112
    .line 113
    invoke-virtual {v4}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :cond_5
    if-eqz p2, :cond_6

    .line 118
    .line 119
    invoke-virtual {p0, v1}, Lo1/d0;->h2(Z)V

    .line 120
    .line 121
    .line 122
    :cond_6
    return-void

    .line 123
    :cond_7
    iput-object v5, p0, Lo1/d0;->Y:Loi/l;

    .line 124
    .line 125
    iget-object p1, p0, Lo1/d0;->q0:Lo1/p0;

    .line 126
    .line 127
    if-eqz p1, :cond_9

    .line 128
    .line 129
    invoke-interface {p1}, Lo1/p0;->getUnderlyingMatrix-sQKQjiQ()[F

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/p;->k([F)Z

    .line 134
    .line 135
    .line 136
    move-result p2

    .line 137
    if-nez p2, :cond_8

    .line 138
    .line 139
    invoke-virtual {v2}, Lo1/E;->W()V

    .line 140
    .line 141
    .line 142
    :cond_8
    invoke-interface {p1}, Lo1/p0;->destroy()V

    .line 143
    .line 144
    .line 145
    iput-boolean v1, v2, Lo1/E;->m0:Z

    .line 146
    .line 147
    invoke-virtual {v4}, Lo1/d0$f;->invoke()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    iget-boolean p1, p1, LO0/i$c;->H:Z

    .line 155
    .line 156
    if-eqz p1, :cond_9

    .line 157
    .line 158
    invoke-virtual {v2}, Lo1/E;->h()Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_9

    .line 163
    .line 164
    iget-object p1, v2, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 165
    .line 166
    if-eqz p1, :cond_9

    .line 167
    .line 168
    invoke-virtual {p1, v2}, Landroidx/compose/ui/platform/a;->C(Lo1/E;)V

    .line 169
    .line 170
    .line 171
    :cond_9
    iput-object v5, p0, Lo1/d0;->q0:Lo1/p0;

    .line 172
    .line 173
    iput-boolean v0, p0, Lo1/d0;->p0:Z

    .line 174
    .line 175
    return-void
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 4
    .line 5
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 4
    .line 5
    return-object p0
.end method

.method public final h2(Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lo1/d0;->r0:LY0/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 8
    .line 9
    if-eqz v0, :cond_d

    .line 10
    .line 11
    iget-object v1, p0, Lo1/d0;->Y:Loi/l;

    .line 12
    .line 13
    if-eqz v1, :cond_c

    .line 14
    .line 15
    sget-object v2, Lo1/d0;->u0:LV0/c0;

    .line 16
    .line 17
    invoke-virtual {v2}, LV0/c0;->b()V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lo1/d0;->M:Lo1/E;

    .line 21
    .line 22
    iget-object v4, v3, Lo1/E;->b0:LO1/c;

    .line 23
    .line 24
    iput-object v4, v2, LV0/c0;->U:LO1/c;

    .line 25
    .line 26
    iget-object v4, v3, Lo1/E;->c0:LO1/n;

    .line 27
    .line 28
    iput-object v4, v2, LV0/c0;->V:LO1/n;

    .line 29
    .line 30
    iget-wide v4, p0, Lm1/y0;->c:J

    .line 31
    .line 32
    invoke-static {v4, v5}, LO1/m;->c(J)J

    .line 33
    .line 34
    .line 35
    move-result-wide v4

    .line 36
    iput-wide v4, v2, LV0/c0;->T:J

    .line 37
    .line 38
    invoke-static {v3}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    invoke-interface {v4}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    new-instance v5, Lo1/d0$h;

    .line 47
    .line 48
    invoke-direct {v5, v1, p0}, Lo1/d0$h;-><init>(Loi/l;Lo1/d0;)V

    .line 49
    .line 50
    .line 51
    iget-object v1, v4, Lo1/A0;->a:LM0/t;

    .line 52
    .line 53
    sget-object v4, Lo1/d0;->s0:Lo1/d0$d;

    .line 54
    .line 55
    invoke-virtual {v1, p0, v4, v5}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lo1/d0;->h0:Lo1/z;

    .line 59
    .line 60
    if-nez v1, :cond_1

    .line 61
    .line 62
    new-instance v1, Lo1/z;

    .line 63
    .line 64
    invoke-direct {v1}, Lo1/z;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object v1, p0, Lo1/d0;->h0:Lo1/z;

    .line 68
    .line 69
    :cond_1
    sget-object v4, Lo1/d0;->v0:Lo1/z;

    .line 70
    .line 71
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget v5, v1, Lo1/z;->a:F

    .line 75
    .line 76
    iput v5, v4, Lo1/z;->a:F

    .line 77
    .line 78
    iget v5, v1, Lo1/z;->b:F

    .line 79
    .line 80
    iput v5, v4, Lo1/z;->b:F

    .line 81
    .line 82
    iget v5, v1, Lo1/z;->c:F

    .line 83
    .line 84
    iput v5, v4, Lo1/z;->c:F

    .line 85
    .line 86
    iget v5, v1, Lo1/z;->d:F

    .line 87
    .line 88
    iput v5, v4, Lo1/z;->d:F

    .line 89
    .line 90
    iget v5, v1, Lo1/z;->e:F

    .line 91
    .line 92
    iput v5, v4, Lo1/z;->e:F

    .line 93
    .line 94
    iget v5, v1, Lo1/z;->f:F

    .line 95
    .line 96
    iput v5, v4, Lo1/z;->f:F

    .line 97
    .line 98
    iget v5, v1, Lo1/z;->g:F

    .line 99
    .line 100
    iput v5, v4, Lo1/z;->g:F

    .line 101
    .line 102
    iget v5, v1, Lo1/z;->h:F

    .line 103
    .line 104
    iput v5, v4, Lo1/z;->h:F

    .line 105
    .line 106
    iget-wide v5, v1, Lo1/z;->i:J

    .line 107
    .line 108
    iput-wide v5, v4, Lo1/z;->i:J

    .line 109
    .line 110
    iget v5, v2, LV0/c0;->b:F

    .line 111
    .line 112
    iput v5, v1, Lo1/z;->a:F

    .line 113
    .line 114
    iget v5, v2, LV0/c0;->c:F

    .line 115
    .line 116
    iput v5, v1, Lo1/z;->b:F

    .line 117
    .line 118
    iget v5, v2, LV0/c0;->e:F

    .line 119
    .line 120
    iput v5, v1, Lo1/z;->c:F

    .line 121
    .line 122
    iget v5, v2, LV0/c0;->f:F

    .line 123
    .line 124
    iput v5, v1, Lo1/z;->d:F

    .line 125
    .line 126
    iget v5, v2, LV0/c0;->k:F

    .line 127
    .line 128
    iput v5, v1, Lo1/z;->e:F

    .line 129
    .line 130
    iget v5, v2, LV0/c0;->l:F

    .line 131
    .line 132
    iput v5, v1, Lo1/z;->f:F

    .line 133
    .line 134
    iget v5, v2, LV0/c0;->x:F

    .line 135
    .line 136
    iput v5, v1, Lo1/z;->g:F

    .line 137
    .line 138
    iget v5, v2, LV0/c0;->y:F

    .line 139
    .line 140
    iput v5, v1, Lo1/z;->h:F

    .line 141
    .line 142
    iget-wide v5, v2, LV0/c0;->H:J

    .line 143
    .line 144
    iput-wide v5, v1, Lo1/z;->i:J

    .line 145
    .line 146
    invoke-interface {v0, v2}, Lo1/p0;->e(LV0/c0;)V

    .line 147
    .line 148
    .line 149
    iget-boolean v0, p0, Lo1/d0;->X:Z

    .line 150
    .line 151
    iget-boolean v5, v2, LV0/c0;->M:Z

    .line 152
    .line 153
    iput-boolean v5, p0, Lo1/d0;->X:Z

    .line 154
    .line 155
    iget v2, v2, LV0/c0;->d:F

    .line 156
    .line 157
    iput v2, p0, Lo1/d0;->b0:F

    .line 158
    .line 159
    iget v2, v4, Lo1/z;->a:F

    .line 160
    .line 161
    iget v5, v1, Lo1/z;->a:F

    .line 162
    .line 163
    cmpg-float v2, v2, v5

    .line 164
    .line 165
    const/4 v5, 0x0

    .line 166
    if-nez v2, :cond_2

    .line 167
    .line 168
    iget v2, v4, Lo1/z;->b:F

    .line 169
    .line 170
    iget v6, v1, Lo1/z;->b:F

    .line 171
    .line 172
    cmpg-float v2, v2, v6

    .line 173
    .line 174
    if-nez v2, :cond_2

    .line 175
    .line 176
    iget v2, v4, Lo1/z;->c:F

    .line 177
    .line 178
    iget v6, v1, Lo1/z;->c:F

    .line 179
    .line 180
    cmpg-float v2, v2, v6

    .line 181
    .line 182
    if-nez v2, :cond_2

    .line 183
    .line 184
    iget v2, v4, Lo1/z;->d:F

    .line 185
    .line 186
    iget v6, v1, Lo1/z;->d:F

    .line 187
    .line 188
    cmpg-float v2, v2, v6

    .line 189
    .line 190
    if-nez v2, :cond_2

    .line 191
    .line 192
    iget v2, v4, Lo1/z;->e:F

    .line 193
    .line 194
    iget v6, v1, Lo1/z;->e:F

    .line 195
    .line 196
    cmpg-float v2, v2, v6

    .line 197
    .line 198
    if-nez v2, :cond_2

    .line 199
    .line 200
    iget v2, v4, Lo1/z;->f:F

    .line 201
    .line 202
    iget v6, v1, Lo1/z;->f:F

    .line 203
    .line 204
    cmpg-float v2, v2, v6

    .line 205
    .line 206
    if-nez v2, :cond_2

    .line 207
    .line 208
    iget v2, v4, Lo1/z;->g:F

    .line 209
    .line 210
    iget v6, v1, Lo1/z;->g:F

    .line 211
    .line 212
    cmpg-float v2, v2, v6

    .line 213
    .line 214
    if-nez v2, :cond_2

    .line 215
    .line 216
    iget v2, v4, Lo1/z;->h:F

    .line 217
    .line 218
    iget v6, v1, Lo1/z;->h:F

    .line 219
    .line 220
    cmpg-float v2, v2, v6

    .line 221
    .line 222
    if-nez v2, :cond_2

    .line 223
    .line 224
    iget-wide v6, v4, Lo1/z;->i:J

    .line 225
    .line 226
    iget-wide v1, v1, Lo1/z;->i:J

    .line 227
    .line 228
    invoke-static {v6, v7, v1, v2}, LV0/l0;->a(JJ)Z

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    if-eqz v1, :cond_2

    .line 233
    .line 234
    const/4 v1, 0x1

    .line 235
    goto :goto_0

    .line 236
    :cond_2
    move v1, v5

    .line 237
    :goto_0
    if-eqz p1, :cond_4

    .line 238
    .line 239
    if-eqz v1, :cond_3

    .line 240
    .line 241
    iget-boolean p1, p0, Lo1/d0;->X:Z

    .line 242
    .line 243
    if-eq v0, p1, :cond_4

    .line 244
    .line 245
    :cond_3
    iget-object p1, v3, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 246
    .line 247
    if-eqz p1, :cond_4

    .line 248
    .line 249
    invoke-virtual {p1, v3}, Landroidx/compose/ui/platform/a;->C(Lo1/E;)V

    .line 250
    .line 251
    .line 252
    :cond_4
    if-nez v1, :cond_e

    .line 253
    .line 254
    iget-object p1, v3, Lo1/E;->j0:Lo1/J;

    .line 255
    .line 256
    iget v0, p1, Lo1/J;->l:I

    .line 257
    .line 258
    if-lez v0, :cond_7

    .line 259
    .line 260
    iget-boolean v0, p1, Lo1/J;->k:Z

    .line 261
    .line 262
    if-nez v0, :cond_5

    .line 263
    .line 264
    iget-boolean v0, p1, Lo1/J;->j:Z

    .line 265
    .line 266
    if-eqz v0, :cond_6

    .line 267
    .line 268
    :cond_5
    invoke-virtual {v3, v5}, Lo1/E;->f0(Z)V

    .line 269
    .line 270
    .line 271
    :cond_6
    iget-object p1, p1, Lo1/J;->p:Lo1/T;

    .line 272
    .line 273
    invoke-virtual {p1}, Lo1/T;->n0()V

    .line 274
    .line 275
    .line 276
    :cond_7
    invoke-virtual {v3}, Lo1/E;->W()V

    .line 277
    .line 278
    .line 279
    invoke-static {v3}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 280
    .line 281
    .line 282
    move-result-object p1

    .line 283
    invoke-interface {p1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    iget-object v1, v3, Lo1/E;->i0:Lo1/b0;

    .line 288
    .line 289
    iget-object v1, v1, Lo1/b0;->d:Lo1/d0;

    .line 290
    .line 291
    if-ne p0, v1, :cond_8

    .line 292
    .line 293
    invoke-virtual {v0, v3, v5}, Lx1/d;->e(Lo1/E;Z)V

    .line 294
    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 298
    .line 299
    .line 300
    invoke-virtual {v3}, Lo1/E;->h()Z

    .line 301
    .line 302
    .line 303
    move-result p0

    .line 304
    if-nez p0, :cond_9

    .line 305
    .line 306
    goto :goto_2

    .line 307
    :cond_9
    invoke-static {v3}, Lx1/d;->f(Lo1/E;)J

    .line 308
    .line 309
    .line 310
    move-result-wide v1

    .line 311
    const-wide v6, 0x7fffffff7fffffffL

    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    invoke-static {v1, v2, v6, v7}, LO1/j;->b(JJ)Z

    .line 317
    .line 318
    .line 319
    move-result p0

    .line 320
    if-nez p0, :cond_b

    .line 321
    .line 322
    iput-wide v1, v3, Lo1/E;->f:J

    .line 323
    .line 324
    iput-boolean v5, v3, Lo1/E;->g:Z

    .line 325
    .line 326
    invoke-virtual {v3}, Lo1/E;->K()LB0/c;

    .line 327
    .line 328
    .line 329
    move-result-object p0

    .line 330
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 331
    .line 332
    iget p0, p0, LB0/c;->c:I

    .line 333
    .line 334
    move v2, v5

    .line 335
    :goto_1
    if-ge v2, p0, :cond_a

    .line 336
    .line 337
    aget-object v4, v1, v2

    .line 338
    .line 339
    check-cast v4, Lo1/E;

    .line 340
    .line 341
    invoke-virtual {v0, v4, v5}, Lx1/d;->e(Lo1/E;Z)V

    .line 342
    .line 343
    .line 344
    add-int/lit8 v2, v2, 0x1

    .line 345
    .line 346
    goto :goto_1

    .line 347
    :cond_a
    invoke-virtual {v0, v3}, Lx1/d;->d(Lo1/E;)V

    .line 348
    .line 349
    .line 350
    goto :goto_2

    .line 351
    :cond_b
    invoke-virtual {v0, v3}, Lx1/d;->c(Lo1/E;)V

    .line 352
    .line 353
    .line 354
    :goto_2
    iget p0, v3, Lo1/E;->s0:I

    .line 355
    .line 356
    if-lez p0, :cond_e

    .line 357
    .line 358
    check-cast p1, Landroidx/compose/ui/platform/a;

    .line 359
    .line 360
    invoke-virtual {p1, v3}, Landroidx/compose/ui/platform/a;->J(Lo1/E;)V

    .line 361
    .line 362
    .line 363
    return-void

    .line 364
    :cond_c
    const-string p0, "updateLayerParameters requires a non-null layerBlock"

    .line 365
    .line 366
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 367
    .line 368
    .line 369
    move-result-object p0

    .line 370
    throw p0

    .line 371
    :cond_d
    iget-object p0, p0, Lo1/d0;->Y:Loi/l;

    .line 372
    .line 373
    if-nez p0, :cond_f

    .line 374
    .line 375
    :cond_e
    :goto_3
    return-void

    .line 376
    :cond_f
    const-string p0, "null layer with a non-null layerBlock"

    .line 377
    .line 378
    invoke-static {p0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 379
    .line 380
    .line 381
    return-void
.end method

.method public final i(J)J
    .locals 3

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lo1/d0;->M:Lo1/E;

    .line 19
    .line 20
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/compose/ui/platform/a;

    .line 25
    .line 26
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->G()V

    .line 27
    .line 28
    .line 29
    iget-object v1, v1, Landroidx/compose/ui/platform/a;->D0:[F

    .line 30
    .line 31
    invoke-static {p1, p2, v1}, LV0/T;->b(J[F)J

    .line 32
    .line 33
    .line 34
    move-result-wide p1

    .line 35
    const-wide/16 v1, 0x0

    .line 36
    .line 37
    invoke-interface {v0, v1, v2}, Lm1/A;->I(J)J

    .line 38
    .line 39
    .line 40
    move-result-wide v1

    .line 41
    invoke-static {p1, p2, v1, v2}, LU0/c;->e(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide p1

    .line 45
    invoke-virtual {p0, v0, p1, p2}, Lo1/d0;->H(Lm1/A;J)J

    .line 46
    .line 47
    .line 48
    move-result-wide p0

    .line 49
    return-wide p0
.end method

.method public final i1(Lo1/d0;)Lo1/d0;
    .locals 5

    .line 1
    iget-object v0, p1, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    if-ne v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Lo1/d0;->n1()LO0/i$c;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    iget-object v2, v1, LO0/i$c;->a:LO0/i$c;

    .line 16
    .line 17
    iget-boolean v2, v2, LO0/i$c;->H:Z

    .line 18
    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    const-string v2, "visitLocalAncestors called on an unattached node"

    .line 22
    .line 23
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    iget-object v1, v1, LO0/i$c;->a:LO0/i$c;

    .line 27
    .line 28
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 29
    .line 30
    :goto_0
    if-eqz v1, :cond_7

    .line 31
    .line 32
    iget v2, v1, LO0/i$c;->c:I

    .line 33
    .line 34
    and-int/lit8 v2, v2, 0x2

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    if-ne v1, v0, :cond_1

    .line 39
    .line 40
    goto :goto_4

    .line 41
    :cond_1
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    :goto_1
    iget v2, v0, Lo1/E;->Q:I

    .line 45
    .line 46
    iget v3, v1, Lo1/E;->Q:I

    .line 47
    .line 48
    if-le v2, v3, :cond_3

    .line 49
    .line 50
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    move-object v2, v1

    .line 59
    :goto_2
    iget v3, v2, Lo1/E;->Q:I

    .line 60
    .line 61
    iget v4, v0, Lo1/E;->Q:I

    .line 62
    .line 63
    if-le v3, v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    goto :goto_2

    .line 73
    :cond_4
    :goto_3
    if-eq v0, v2, :cond_6

    .line 74
    .line 75
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-eqz v0, :cond_5

    .line 84
    .line 85
    if-eqz v2, :cond_5

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 89
    .line 90
    const-string p1, "layouts are not part of the same hierarchy"

    .line 91
    .line 92
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    throw p0

    .line 96
    :cond_6
    if-ne v2, v1, :cond_8

    .line 97
    .line 98
    :cond_7
    return-object p0

    .line 99
    :cond_8
    iget-object p0, p1, Lo1/d0;->M:Lo1/E;

    .line 100
    .line 101
    if-ne v0, p0, :cond_9

    .line 102
    .line 103
    :goto_4
    return-object p1

    .line 104
    :cond_9
    iget-object p0, v0, Lo1/E;->i0:Lo1/b0;

    .line 105
    .line 106
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 107
    .line 108
    return-object p0
.end method

.method public final i2(J)Z
    .locals 4

    .line 1
    const-wide v0, 0x7f8000007f800000L    # 1.404448428688076E306

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    and-long v2, p1, v0

    .line 7
    .line 8
    xor-long/2addr v0, v2

    .line 9
    const-wide v2, 0x100000001L

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    sub-long/2addr v0, v2

    .line 15
    const-wide v2, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    and-long/2addr v0, v2

    .line 21
    const-wide/16 v2, 0x0

    .line 22
    .line 23
    cmp-long v0, v0, v2

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    iget-boolean p0, p0, Lo1/d0;->X:Z

    .line 32
    .line 33
    if-eqz p0, :cond_0

    .line 34
    .line 35
    invoke-interface {v0, p1, p2}, Lo1/p0;->g(J)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    :cond_0
    const/4 p0, 0x1

    .line 42
    return p0

    .line 43
    :cond_1
    const/4 p0, 0x0

    .line 44
    return p0
.end method

.method public final j1(J)J
    .locals 6

    .line 1
    iget-wide v0, p0, Lo1/d0;->e0:J

    .line 2
    .line 3
    const/16 v2, 0x20

    .line 4
    .line 5
    shr-long v3, p1, v2

    .line 6
    .line 7
    long-to-int v3, v3

    .line 8
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    shr-long v4, v0, v2

    .line 13
    .line 14
    long-to-int v4, v4

    .line 15
    int-to-float v4, v4

    .line 16
    sub-float/2addr v3, v4

    .line 17
    const-wide v4, 0xffffffffL

    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    and-long/2addr p1, v4

    .line 23
    long-to-int p1, p1

    .line 24
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    and-long/2addr v0, v4

    .line 29
    long-to-int p2, v0

    .line 30
    int-to-float p2, p2

    .line 31
    sub-float/2addr p1, p2

    .line 32
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    int-to-long v0, p2

    .line 37
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    int-to-long p1, p1

    .line 42
    shl-long/2addr v0, v2

    .line 43
    and-long/2addr p1, v4

    .line 44
    or-long/2addr p1, v0

    .line 45
    iget-object p0, p0, Lo1/d0;->q0:Lo1/p0;

    .line 46
    .line 47
    if-eqz p0, :cond_0

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-interface {p0, p1, p2, v0}, Lo1/p0;->c(JZ)J

    .line 51
    .line 52
    .line 53
    move-result-wide p0

    .line 54
    return-wide p0

    .line 55
    :cond_0
    return-wide p1
.end method

.method public abstract l1()Lo1/N;
.end method

.method public final m(J)J
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Lo1/d0;->M:Lo1/E;

    .line 15
    .line 16
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/compose/ui/platform/a;

    .line 21
    .line 22
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/platform/a;->M(J)J

    .line 23
    .line 24
    .line 25
    move-result-wide p1

    .line 26
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0, v0, p1, p2}, Lo1/d0;->H(Lm1/A;J)J

    .line 31
    .line 32
    .line 33
    move-result-wide p0

    .line 34
    return-wide p0
.end method

.method public final m1()J
    .locals 3

    .line 1
    iget-object v0, p0, Lo1/d0;->Z:LO1/c;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/E;->d0:Lp1/p1;

    .line 6
    .line 7
    invoke-interface {p0}, Lp1/p1;->e()J

    .line 8
    .line 9
    .line 10
    move-result-wide v1

    .line 11
    invoke-interface {v0, v1, v2}, LO1/c;->U1(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    return-wide v0
.end method

.method public abstract n1()LO0/i$c;
.end method

.method public final o1(I)LO0/i$c;
    .locals 2

    .line 1
    invoke-static {p1}, Lo1/h0;->g(I)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, v1, LO0/i$c;->e:LO0/i$c;

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lo1/d0;->p1(Z)LO0/i$c;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    :goto_1
    if-eqz p0, :cond_3

    .line 22
    .line 23
    iget v0, p0, LO0/i$c;->d:I

    .line 24
    .line 25
    and-int/2addr v0, p1

    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    iget v0, p0, LO0/i$c;->c:I

    .line 29
    .line 30
    and-int/2addr v0, p1

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return-object p0

    .line 34
    :cond_2
    if-eq p0, v1, :cond_3

    .line 35
    .line 36
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method public final p(J)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lo1/d0;->I(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 6
    .line 7
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/compose/ui/platform/a;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->G()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Landroidx/compose/ui/platform/a;->C0:[F

    .line 17
    .line 18
    invoke-static {p1, p2, p0}, LV0/T;->b(J[F)J

    .line 19
    .line 20
    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public final p0()Lo1/L;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final p1(Z)LO0/i$c;
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object v0, v0, Lo1/E;->i0:Lo1/b0;

    .line 4
    .line 5
    iget-object v1, v0, Lo1/b0;->d:Lo1/d0;

    .line 6
    .line 7
    if-ne v1, p0, :cond_0

    .line 8
    .line 9
    iget-object p0, v0, Lo1/b0;->f:LO0/i$c;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 15
    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_2

    .line 23
    .line 24
    iget-object p0, p0, LO0/i$c;->f:LO0/i$c;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    iget-object p0, p0, Lo1/d0;->V:Lo1/d0;

    .line 28
    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_2
    const/4 p0, 0x0

    .line 37
    return-object p0
.end method

.method public final q(Lm1/A;J)J
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lo1/d0;->H(Lm1/A;J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public final s1(LO0/i$c;Lo1/d0$e;JLo1/u;IZ)V
    .locals 7

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object v4, p5

    .line 7
    move v5, p6

    .line 8
    move v6, p7

    .line 9
    invoke-virtual/range {v0 .. v6}, Lo1/d0;->z1(Lo1/d0$e;JLo1/u;IZ)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget v0, p5, Lo1/u;->c:I

    .line 14
    .line 15
    add-int/lit8 v1, v0, 0x1

    .line 16
    .line 17
    iget-object v2, p5, Lo1/u;->a:LF/H;

    .line 18
    .line 19
    iget v3, v2, LF/P;->b:I

    .line 20
    .line 21
    invoke-virtual {p5, v1, v3}, Lo1/u;->e(II)V

    .line 22
    .line 23
    .line 24
    iget v1, p5, Lo1/u;->c:I

    .line 25
    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 27
    .line 28
    iput v1, p5, Lo1/u;->c:I

    .line 29
    .line 30
    invoke-virtual {v2, p1}, LF/H;->g(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/high16 v1, -0x40800000    # -1.0f

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-static {v1, p7, v2}, LIj/b;->b(FZZ)J

    .line 37
    .line 38
    .line 39
    move-result-wide v1

    .line 40
    iget-object v3, p5, Lo1/u;->b:LF/D;

    .line 41
    .line 42
    invoke-virtual {v3, v1, v2}, LF/D;->a(J)V

    .line 43
    .line 44
    .line 45
    invoke-interface {p2}, Lo1/d0$e;->a()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    invoke-static {p1, v1}, Lo1/g0;->a(Lo1/j;I)LO0/i$c;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual/range {p0 .. p7}, Lo1/d0;->s1(LO0/i$c;Lo1/d0$e;JLo1/u;IZ)V

    .line 54
    .line 55
    .line 56
    iput v0, p5, Lo1/u;->c:I

    .line 57
    .line 58
    return-void
.end method

.method public final t1(LO0/i$c;Lo1/d0$e;JLo1/u;IZF)V
    .locals 11

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p2

    .line 5
    move-wide v2, p3

    .line 6
    move-object/from16 v4, p5

    .line 7
    .line 8
    move/from16 v5, p6

    .line 9
    .line 10
    move/from16 v6, p7

    .line 11
    .line 12
    invoke-virtual/range {v0 .. v6}, Lo1/d0;->z1(Lo1/d0$e;JLo1/u;IZ)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    move-object/from16 v4, p5

    .line 17
    .line 18
    iget v10, v4, Lo1/u;->c:I

    .line 19
    .line 20
    add-int/lit8 v0, v10, 0x1

    .line 21
    .line 22
    iget-object v1, v4, Lo1/u;->a:LF/H;

    .line 23
    .line 24
    iget v2, v1, LF/P;->b:I

    .line 25
    .line 26
    invoke-virtual {v4, v0, v2}, Lo1/u;->e(II)V

    .line 27
    .line 28
    .line 29
    iget v0, v4, Lo1/u;->c:I

    .line 30
    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    iput v0, v4, Lo1/u;->c:I

    .line 34
    .line 35
    invoke-virtual {v1, p1}, LF/H;->g(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    move/from16 v7, p7

    .line 40
    .line 41
    move/from16 v8, p8

    .line 42
    .line 43
    invoke-static {v8, v7, v0}, LIj/b;->b(FZZ)J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    iget-object v2, v4, Lo1/u;->b:LF/D;

    .line 48
    .line 49
    invoke-virtual {v2, v0, v1}, LF/D;->a(J)V

    .line 50
    .line 51
    .line 52
    invoke-interface {p2}, Lo1/d0$e;->a()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-static {p1, v0}, Lo1/g0;->a(Lo1/j;I)LO0/i$c;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const/4 v9, 0x1

    .line 61
    move-object v0, p0

    .line 62
    move-object v2, p2

    .line 63
    move/from16 v6, p6

    .line 64
    .line 65
    move-object v5, v4

    .line 66
    move-wide v3, p3

    .line 67
    invoke-virtual/range {v0 .. v9}, Lo1/d0;->P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V

    .line 68
    .line 69
    .line 70
    move-object v4, v5

    .line 71
    iput v10, v4, Lo1/u;->c:I

    .line 72
    .line 73
    return-void
.end method

.method public final u([F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    invoke-static {v0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1}, Lo1/d0;->Y1(Lm1/A;)Lo1/d0;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v1, p1}, Lo1/d0;->f2(Lo1/d0;[F)V

    .line 16
    .line 17
    .line 18
    check-cast v0, Li1/k;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Li1/k;->c([F)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final u0()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->c0:Lm1/b0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final w0()Lm1/b0;
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/d0;->c0:Lm1/b0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v0, "Asking for measurement result of unmeasured layout modifier"

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final x1(Lo1/d0$e;JLo1/u;IZ)V
    .locals 14

    .line 1
    move-wide/from16 v3, p2

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    move/from16 v6, p5

    .line 6
    .line 7
    invoke-interface {p1}, Lo1/d0$e;->a()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0, v0}, Lo1/d0;->o1(I)LO0/i$c;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {p0, v3, v4}, Lo1/d0;->i2(J)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/high16 v9, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 21
    .line 22
    const v10, 0x7fffffff

    .line 23
    .line 24
    .line 25
    const/4 v11, 0x1

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    if-ne v6, v11, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lo1/d0;->m1()J

    .line 31
    .line 32
    .line 33
    move-result-wide v11

    .line 34
    invoke-virtual {p0, v3, v4, v11, v12}, Lo1/d0;->X0(JJ)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    and-int/2addr v2, v10

    .line 43
    if-ge v2, v9, :cond_1

    .line 44
    .line 45
    iget v2, v5, Lo1/u;->c:I

    .line 46
    .line 47
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-ne v2, v7, :cond_0

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    invoke-static {v0, v8, v8}, LIj/b;->b(FZZ)J

    .line 55
    .line 56
    .line 57
    move-result-wide v7

    .line 58
    invoke-virtual {v5}, Lo1/u;->d()J

    .line 59
    .line 60
    .line 61
    move-result-wide v9

    .line 62
    invoke-static {v9, v10, v7, v8}, Lo1/p;->a(JJ)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-lez v2, :cond_1

    .line 67
    .line 68
    :goto_0
    const/4 v7, 0x0

    .line 69
    move-object v2, p1

    .line 70
    move v8, v0

    .line 71
    move-object v0, p0

    .line 72
    invoke-virtual/range {v0 .. v8}, Lo1/d0;->t1(LO0/i$c;Lo1/d0$e;JLo1/u;IZF)V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void

    .line 76
    :cond_2
    if-nez v1, :cond_3

    .line 77
    .line 78
    invoke-virtual/range {p0 .. p6}, Lo1/d0;->z1(Lo1/d0$e;JLo1/u;IZ)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    const/16 v0, 0x20

    .line 83
    .line 84
    shr-long v2, p2, v0

    .line 85
    .line 86
    long-to-int v0, v2

    .line 87
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    const-wide v2, 0xffffffffL

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    and-long v2, p2, v2

    .line 97
    .line 98
    long-to-int v2, v2

    .line 99
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    const/4 v3, 0x0

    .line 104
    cmpl-float v4, v0, v3

    .line 105
    .line 106
    if-ltz v4, :cond_4

    .line 107
    .line 108
    cmpl-float v3, v2, v3

    .line 109
    .line 110
    if-ltz v3, :cond_4

    .line 111
    .line 112
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    int-to-float v3, v3

    .line 117
    cmpg-float v0, v0, v3

    .line 118
    .line 119
    if-gez v0, :cond_4

    .line 120
    .line 121
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    int-to-float v0, v0

    .line 126
    cmpg-float v0, v2, v0

    .line 127
    .line 128
    if-gez v0, :cond_4

    .line 129
    .line 130
    move-object v0, p0

    .line 131
    move-object v2, p1

    .line 132
    move-wide/from16 v3, p2

    .line 133
    .line 134
    move-object/from16 v5, p4

    .line 135
    .line 136
    move/from16 v6, p5

    .line 137
    .line 138
    move/from16 v7, p6

    .line 139
    .line 140
    invoke-virtual/range {v0 .. v7}, Lo1/d0;->s1(LO0/i$c;Lo1/d0$e;JLo1/u;IZ)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_4
    move-wide/from16 v3, p2

    .line 145
    .line 146
    move-object/from16 v5, p4

    .line 147
    .line 148
    move/from16 v6, p5

    .line 149
    .line 150
    if-ne v6, v11, :cond_5

    .line 151
    .line 152
    invoke-virtual {p0}, Lo1/d0;->m1()J

    .line 153
    .line 154
    .line 155
    move-result-wide v12

    .line 156
    invoke-virtual {p0, v3, v4, v12, v13}, Lo1/d0;->X0(JJ)F

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    goto :goto_1

    .line 161
    :cond_5
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 162
    .line 163
    :goto_1
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    and-int/2addr v7, v10

    .line 168
    if-ge v7, v9, :cond_7

    .line 169
    .line 170
    iget v7, v5, Lo1/u;->c:I

    .line 171
    .line 172
    invoke-static {v5}, Lbi/o;->s(Ljava/util/List;)I

    .line 173
    .line 174
    .line 175
    move-result v9

    .line 176
    if-ne v7, v9, :cond_6

    .line 177
    .line 178
    move/from16 v7, p6

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_6
    move/from16 v7, p6

    .line 182
    .line 183
    invoke-static {v2, v7, v8}, LIj/b;->b(FZZ)J

    .line 184
    .line 185
    .line 186
    move-result-wide v9

    .line 187
    invoke-virtual {v5}, Lo1/u;->d()J

    .line 188
    .line 189
    .line 190
    move-result-wide v12

    .line 191
    invoke-static {v12, v13, v9, v10}, Lo1/p;->a(JJ)I

    .line 192
    .line 193
    .line 194
    move-result v9

    .line 195
    if-lez v9, :cond_8

    .line 196
    .line 197
    :goto_2
    move v9, v11

    .line 198
    :goto_3
    move-object v0, p0

    .line 199
    move v8, v2

    .line 200
    move-object v2, p1

    .line 201
    goto :goto_4

    .line 202
    :cond_7
    move/from16 v7, p6

    .line 203
    .line 204
    :cond_8
    move v9, v8

    .line 205
    goto :goto_3

    .line 206
    :goto_4
    invoke-virtual/range {v0 .. v9}, Lo1/d0;->P1(LO0/i$c;Lo1/d0$e;JLo1/u;IZFZ)V

    .line 207
    .line 208
    .line 209
    return-void
.end method

.method public final y(J)J
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo1/d0;->n1()LO0/i$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "LayoutCoordinate operations are only valid when isAttached is true"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p0, p1, p2}, Lo1/d0;->I(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p1

    .line 18
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 19
    .line 20
    invoke-static {p0}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroidx/compose/ui/platform/a;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/platform/a;->w(J)J

    .line 27
    .line 28
    .line 29
    move-result-wide p0

    .line 30
    return-wide p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->M:Lo1/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 4
    .line 5
    invoke-interface {p0}, LO1/c;->y1()F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public z1(Lo1/d0$e;JLo1/u;IZ)V
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p2, p3}, Lo1/d0;->j1(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide p2

    .line 9
    invoke-virtual/range {p0 .. p6}, Lo1/d0;->x1(Lo1/d0$e;JLo1/u;IZ)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

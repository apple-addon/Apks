.class public final Lo1/O;
.super Lm1/y0;
.source "MusicApp"

# interfaces
.implements Lm1/Z;
.implements Lo1/b;
.implements Lo1/Z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/O$a;,
        Lo1/O$b;
    }
.end annotation


# instance fields
.field public H:LO1/a;

.field public L:J

.field public M:Loi/l;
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

.field public Q:LY0/e;

.field public T:Lo1/O$a;

.field public final U:Lo1/K;

.field public final V:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/O;",
            ">;"
        }
    .end annotation
.end field

.field public W:Z

.field public X:Z

.field public final Y:Lo1/O$c;

.field public Z:Z

.field public a0:Ljava/lang/Object;

.field public b0:J

.field public final c0:Lo1/O$e;

.field public final d0:Lo1/O$d;

.field public e0:Z

.field public final f:Lo1/J;

.field public g:Z

.field public h:I

.field public j:I

.field public k:Lo1/E$f;

.field public l:Z

.field public x:Z

.field public y:Z


# direct methods
.method public constructor <init>(Lo1/J;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lm1/y0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    const v0, 0x7fffffff

    .line 7
    .line 8
    .line 9
    iput v0, p0, Lo1/O;->h:I

    .line 10
    .line 11
    iput v0, p0, Lo1/O;->j:I

    .line 12
    .line 13
    sget-object v0, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 14
    .line 15
    iput-object v0, p0, Lo1/O;->k:Lo1/E$f;

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    iput-wide v0, p0, Lo1/O;->L:J

    .line 20
    .line 21
    sget-object v0, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 22
    .line 23
    iput-object v0, p0, Lo1/O;->T:Lo1/O$a;

    .line 24
    .line 25
    new-instance v0, Lo1/K;

    .line 26
    .line 27
    invoke-direct {v0, p0}, Lo1/a;-><init>(Lo1/b;)V

    .line 28
    .line 29
    .line 30
    iput-object v0, p0, Lo1/O;->U:Lo1/K;

    .line 31
    .line 32
    new-instance v0, LB0/c;

    .line 33
    .line 34
    const/16 v1, 0x10

    .line 35
    .line 36
    new-array v1, v1, [Lo1/O;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-direct {v0, v2, v1}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lo1/O;->V:LB0/c;

    .line 43
    .line 44
    const/4 v0, 0x1

    .line 45
    iput-boolean v0, p0, Lo1/O;->W:Z

    .line 46
    .line 47
    new-instance v1, Lo1/O$c;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lo1/O$c;-><init>(Lo1/O;)V

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lo1/O;->Y:Lo1/O$c;

    .line 53
    .line 54
    iput-boolean v0, p0, Lo1/O;->Z:Z

    .line 55
    .line 56
    iget-object p1, p1, Lo1/J;->p:Lo1/T;

    .line 57
    .line 58
    iget-object p1, p1, Lo1/T;->U:Ljava/lang/Object;

    .line 59
    .line 60
    iput-object p1, p0, Lo1/O;->a0:Ljava/lang/Object;

    .line 61
    .line 62
    const/16 p1, 0xf

    .line 63
    .line 64
    invoke-static {v2, v2, p1}, LO1/b;->b(III)J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    iput-wide v0, p0, Lo1/O;->b0:J

    .line 69
    .line 70
    new-instance p1, Lo1/O$e;

    .line 71
    .line 72
    invoke-direct {p1, p0}, Lo1/O$e;-><init>(Lo1/O;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lo1/O;->c0:Lo1/O$e;

    .line 76
    .line 77
    new-instance p1, Lo1/O$d;

    .line 78
    .line 79
    invoke-direct {p1, p0}, Lo1/O$d;-><init>(Lo1/O;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lo1/O;->d0:Lo1/O$d;

    .line 83
    .line 84
    return-void
.end method


# virtual methods
.method public final A0(J)Z
    .locals 12

    .line 1
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    iget-object v2, v0, Lo1/J;->a:Lo1/E;

    .line 6
    .line 7
    :try_start_0
    iget-boolean v3, v1, Lo1/E;->t0:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    const-string v3, "measure is called on a deactivated node"

    .line 12
    .line 13
    invoke-static {v3}, Ll1/a;->a(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto/16 :goto_8

    .line 19
    .line 20
    :cond_0
    :goto_0
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-boolean v4, v2, Lo1/E;->h0:Z

    .line 25
    .line 26
    const/4 v5, 0x1

    .line 27
    const/4 v6, 0x0

    .line 28
    if-nez v4, :cond_2

    .line 29
    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    iget-boolean v3, v3, Lo1/E;->h0:Z

    .line 33
    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v3, v6

    .line 38
    goto :goto_2

    .line 39
    :cond_2
    :goto_1
    move v3, v5

    .line 40
    :goto_2
    iput-boolean v3, v2, Lo1/E;->h0:Z

    .line 41
    .line 42
    iget-object v3, v2, Lo1/E;->j0:Lo1/J;

    .line 43
    .line 44
    iget-boolean v3, v3, Lo1/J;->e:Z

    .line 45
    .line 46
    if-nez v3, :cond_6

    .line 47
    .line 48
    iget-object v3, p0, Lo1/O;->H:LO1/a;

    .line 49
    .line 50
    if-nez v3, :cond_3

    .line 51
    .line 52
    move v3, v6

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    iget-wide v3, v3, LO1/a;->a:J

    .line 55
    .line 56
    invoke-static {v3, v4, p1, p2}, LO1/a;->b(JJ)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    :goto_3
    if-nez v3, :cond_4

    .line 61
    .line 62
    goto :goto_4

    .line 63
    :cond_4
    iget-object p0, v2, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 64
    .line 65
    if-eqz p0, :cond_5

    .line 66
    .line 67
    invoke-virtual {p0, v2, v5}, Landroidx/compose/ui/platform/a;->o(Lo1/E;Z)V

    .line 68
    .line 69
    .line 70
    :cond_5
    invoke-virtual {v2}, Lo1/E;->i0()V

    .line 71
    .line 72
    .line 73
    return v6

    .line 74
    :cond_6
    :goto_4
    new-instance v2, LO1/a;

    .line 75
    .line 76
    invoke-direct {v2, p1, p2}, LO1/a;-><init>(J)V

    .line 77
    .line 78
    .line 79
    iput-object v2, p0, Lo1/O;->H:LO1/a;

    .line 80
    .line 81
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Z(J)V

    .line 82
    .line 83
    .line 84
    iget-object v2, p0, Lo1/O;->U:Lo1/K;

    .line 85
    .line 86
    iput-boolean v6, v2, Lo1/a;->f:Z

    .line 87
    .line 88
    sget-object v2, Lo1/O$f;->a:Lo1/O$f;

    .line 89
    .line 90
    invoke-virtual {p0, v2}, Lo1/O;->n(Loi/l;)V

    .line 91
    .line 92
    .line 93
    iget-boolean v2, p0, Lo1/O;->y:Z

    .line 94
    .line 95
    const-wide v3, 0xffffffffL

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    const/16 v7, 0x20

    .line 101
    .line 102
    if-eqz v2, :cond_7

    .line 103
    .line 104
    iget-wide v8, p0, Lm1/y0;->c:J

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_7
    const/high16 v2, -0x80000000

    .line 108
    .line 109
    int-to-long v8, v2

    .line 110
    shl-long v10, v8, v7

    .line 111
    .line 112
    and-long/2addr v8, v3

    .line 113
    or-long/2addr v8, v10

    .line 114
    :goto_5
    iput-boolean v5, p0, Lo1/O;->y:Z

    .line 115
    .line 116
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v2}, Lo1/d0;->l1()Lo1/N;

    .line 121
    .line 122
    .line 123
    move-result-object v2

    .line 124
    if-eqz v2, :cond_8

    .line 125
    .line 126
    move v10, v5

    .line 127
    goto :goto_6

    .line 128
    :cond_8
    move v10, v6

    .line 129
    :goto_6
    if-nez v10, :cond_9

    .line 130
    .line 131
    const-string v10, "Lookahead result from lookaheadRemeasure cannot be null"

    .line 132
    .line 133
    invoke-static {v10}, Ll1/a;->b(Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    :cond_9
    invoke-virtual {v0, p1, p2}, Lo1/J;->c(J)V

    .line 137
    .line 138
    .line 139
    iget p1, v2, Lm1/y0;->a:I

    .line 140
    .line 141
    iget p2, v2, Lm1/y0;->b:I

    .line 142
    .line 143
    int-to-long v10, p1

    .line 144
    shl-long/2addr v10, v7

    .line 145
    int-to-long p1, p2

    .line 146
    and-long/2addr p1, v3

    .line 147
    or-long/2addr p1, v10

    .line 148
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Y(J)V

    .line 149
    .line 150
    .line 151
    shr-long p0, v8, v7

    .line 152
    .line 153
    long-to-int p0, p0

    .line 154
    iget p1, v2, Lm1/y0;->a:I

    .line 155
    .line 156
    if-ne p0, p1, :cond_b

    .line 157
    .line 158
    and-long p0, v8, v3

    .line 159
    .line 160
    long-to-int p0, p0

    .line 161
    iget p1, v2, Lm1/y0;->b:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 162
    .line 163
    if-eq p0, p1, :cond_a

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_a
    return v6

    .line 167
    :cond_b
    :goto_7
    return v5

    .line 168
    :goto_8
    invoke-virtual {v1, p0}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 169
    .line 170
    .line 171
    const/4 p0, 0x0

    .line 172
    throw p0
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    const/4 v0, 0x7

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1, v0}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Q()I
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final T()I
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final W(JFLY0/e;)V
    .locals 0

    .line 1
    const/4 p3, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p4, p3}, Lo1/O;->w0(JLY0/e;Loi/l;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final X(JFLoi/l;)V
    .locals 0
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
    const/4 p3, 0x0

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lo1/O;->w0(JLY0/e;Loi/l;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final c0()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-boolean p0, p0, Lo1/J;->c:Z

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->a0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/O;->c0()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_2

    .line 8
    .line 9
    :cond_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lo1/O;->c0()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_1
    sget-object p1, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 19
    .line 20
    iput-object p1, p0, Lo1/O;->T:Lo1/O$a;

    .line 21
    .line 22
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 23
    .line 24
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 25
    .line 26
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iget-object p1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 31
    .line 32
    iget p0, p0, LB0/c;->c:I

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-ge v0, p0, :cond_2

    .line 36
    .line 37
    aget-object v1, p1, v0

    .line 38
    .line 39
    check-cast v1, Lo1/E;

    .line 40
    .line 41
    iget-object v1, v1, Lo1/E;->j0:Lo1/J;

    .line 42
    .line 43
    iget-object v1, v1, Lo1/J;->q:Lo1/O;

    .line 44
    .line 45
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v1, v2}, Lo1/O;->e0(Z)V

    .line 50
    .line 51
    .line 52
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_2
    :goto_1
    return-void
.end method

.method public final f(I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/O;->p0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p1}, Lm1/u;->f(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final g()Lo1/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lo1/J;->q:Lo1/O;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method

.method public final h(Lm1/a;)I
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lo1/E;->j0:Lo1/J;

    .line 13
    .line 14
    iget-object v1, v1, Lo1/J;->d:Lo1/E$d;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    sget-object v3, Lo1/E$d;->LookaheadMeasuring:Lo1/E$d;

    .line 19
    .line 20
    iget-object v4, p0, Lo1/O;->U:Lo1/K;

    .line 21
    .line 22
    const/4 v5, 0x1

    .line 23
    if-ne v1, v3, :cond_1

    .line 24
    .line 25
    iput-boolean v5, v4, Lo1/a;->c:Z

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 29
    .line 30
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    iget-object v1, v1, Lo1/E;->j0:Lo1/J;

    .line 37
    .line 38
    iget-object v2, v1, Lo1/J;->d:Lo1/E$d;

    .line 39
    .line 40
    :cond_2
    sget-object v1, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 41
    .line 42
    if-ne v2, v1, :cond_3

    .line 43
    .line 44
    iput-boolean v5, v4, Lo1/a;->d:Z

    .line 45
    .line 46
    :cond_3
    :goto_1
    iput-boolean v5, p0, Lo1/O;->l:Z

    .line 47
    .line 48
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, p1}, Lo1/L;->h(Lm1/a;)I

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    const/4 v0, 0x0

    .line 64
    iput-boolean v0, p0, Lo1/O;->l:Z

    .line 65
    .line 66
    return p1
.end method

.method public final j()Lo1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->U:Lo1/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k(Z)V
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lo1/d0;->l1()Lo1/N;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-boolean v0, v0, Lo1/L;->j:Z

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_1

    .line 30
    .line 31
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p0, :cond_1

    .line 40
    .line 41
    iput-boolean p1, p0, Lo1/L;->j:Z

    .line 42
    .line 43
    :cond_1
    return-void
.end method

.method public final l()V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/O;->X:Z

    .line 3
    .line 4
    iget-object v1, p0, Lo1/O;->U:Lo1/K;

    .line 5
    .line 6
    invoke-virtual {v1}, Lo1/a;->i()V

    .line 7
    .line 8
    .line 9
    iget-object v2, p0, Lo1/O;->f:Lo1/J;

    .line 10
    .line 11
    iget-boolean v3, v2, Lo1/J;->f:Z

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    iget-object v5, v2, Lo1/J;->a:Lo1/E;

    .line 15
    .line 16
    if-eqz v3, :cond_2

    .line 17
    .line 18
    invoke-virtual {v5}, Lo1/E;->K()LB0/c;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    iget-object v6, v3, LB0/c;->a:[Ljava/lang/Object;

    .line 23
    .line 24
    iget v3, v3, LB0/c;->c:I

    .line 25
    .line 26
    move v7, v4

    .line 27
    :goto_0
    if-ge v7, v3, :cond_2

    .line 28
    .line 29
    aget-object v8, v6, v7

    .line 30
    .line 31
    check-cast v8, Lo1/E;

    .line 32
    .line 33
    iget-object v9, v8, Lo1/E;->j0:Lo1/J;

    .line 34
    .line 35
    iget-boolean v9, v9, Lo1/J;->e:Z

    .line 36
    .line 37
    if-eqz v9, :cond_1

    .line 38
    .line 39
    invoke-virtual {v8}, Lo1/E;->F()Lo1/E$f;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    sget-object v10, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 44
    .line 45
    if-ne v9, v10, :cond_1

    .line 46
    .line 47
    iget-object v8, v8, Lo1/E;->j0:Lo1/J;

    .line 48
    .line 49
    iget-object v9, v8, Lo1/J;->q:Lo1/O;

    .line 50
    .line 51
    invoke-static {v9}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v8, v8, Lo1/J;->q:Lo1/O;

    .line 55
    .line 56
    if-eqz v8, :cond_0

    .line 57
    .line 58
    iget-object v8, v8, Lo1/O;->H:LO1/a;

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    const/4 v8, 0x0

    .line 62
    :goto_1
    invoke-static {v8}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-wide v10, v8, LO1/a;->a:J

    .line 66
    .line 67
    invoke-virtual {v9, v10, v11}, Lo1/O;->A0(J)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_1

    .line 72
    .line 73
    const/4 v8, 0x7

    .line 74
    invoke-static {v5, v4, v8}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 75
    .line 76
    .line 77
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    invoke-virtual {p0}, Lo1/O;->s()Lo1/v;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    iget-object v3, v3, Lo1/v;->A0:Lo1/v$a;

    .line 85
    .line 86
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-boolean v6, v2, Lo1/J;->g:Z

    .line 90
    .line 91
    if-nez v6, :cond_3

    .line 92
    .line 93
    iget-boolean v6, p0, Lo1/O;->l:Z

    .line 94
    .line 95
    if-nez v6, :cond_5

    .line 96
    .line 97
    iget-boolean v6, v3, Lo1/L;->l:Z

    .line 98
    .line 99
    if-nez v6, :cond_5

    .line 100
    .line 101
    iget-boolean v6, v2, Lo1/J;->f:Z

    .line 102
    .line 103
    if-eqz v6, :cond_5

    .line 104
    .line 105
    :cond_3
    iput-boolean v4, v2, Lo1/J;->f:Z

    .line 106
    .line 107
    iget-object v6, v2, Lo1/J;->d:Lo1/E$d;

    .line 108
    .line 109
    sget-object v7, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 110
    .line 111
    iput-object v7, v2, Lo1/J;->d:Lo1/E$d;

    .line 112
    .line 113
    invoke-virtual {v2, v4}, Lo1/J;->i(Z)V

    .line 114
    .line 115
    .line 116
    invoke-static {v5}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    invoke-interface {v7}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    iget-object v8, v7, Lo1/A0;->h:Lo1/w0;

    .line 125
    .line 126
    iget-object v7, v7, Lo1/A0;->a:LM0/t;

    .line 127
    .line 128
    iget-object v9, p0, Lo1/O;->Y:Lo1/O$c;

    .line 129
    .line 130
    invoke-virtual {v7, v5, v8, v9}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 131
    .line 132
    .line 133
    iput-object v6, v2, Lo1/J;->d:Lo1/E$d;

    .line 134
    .line 135
    iget-boolean v5, v2, Lo1/J;->m:Z

    .line 136
    .line 137
    if-eqz v5, :cond_4

    .line 138
    .line 139
    iget-boolean v3, v3, Lo1/L;->l:Z

    .line 140
    .line 141
    if-eqz v3, :cond_4

    .line 142
    .line 143
    invoke-virtual {p0}, Lo1/O;->requestLayout()V

    .line 144
    .line 145
    .line 146
    :cond_4
    iput-boolean v4, v2, Lo1/J;->g:Z

    .line 147
    .line 148
    :cond_5
    iget-boolean v2, v1, Lo1/a;->d:Z

    .line 149
    .line 150
    if-eqz v2, :cond_6

    .line 151
    .line 152
    iput-boolean v0, v1, Lo1/a;->e:Z

    .line 153
    .line 154
    :cond_6
    iget-boolean v0, v1, Lo1/a;->b:Z

    .line 155
    .line 156
    if-eqz v0, :cond_7

    .line 157
    .line 158
    invoke-virtual {v1}, Lo1/a;->f()Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_7

    .line 163
    .line 164
    invoke-virtual {v1}, Lo1/a;->h()V

    .line 165
    .line 166
    .line 167
    :cond_7
    iput-boolean v4, p0, Lo1/O;->X:Z

    .line 168
    .line 169
    return-void
.end method

.method public final l0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo1/O;->T:Lo1/O$a;

    .line 2
    .line 3
    iget-object v1, p0, Lo1/O;->f:Lo1/J;

    .line 4
    .line 5
    iget-boolean v2, v1, Lo1/J;->c:Z

    .line 6
    .line 7
    if-eqz v2, :cond_0

    .line 8
    .line 9
    sget-object v2, Lo1/O$a;->IsPlacedInApproach:Lo1/O$a;

    .line 10
    .line 11
    iput-object v2, p0, Lo1/O;->T:Lo1/O$a;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v2, Lo1/O$a;->IsPlacedInLookahead:Lo1/O$a;

    .line 15
    .line 16
    iput-object v2, p0, Lo1/O;->T:Lo1/O$a;

    .line 17
    .line 18
    :goto_0
    sget-object p0, Lo1/O$a;->IsPlacedInLookahead:Lo1/O$a;

    .line 19
    .line 20
    iget-object v2, v1, Lo1/J;->a:Lo1/E;

    .line 21
    .line 22
    if-eq v0, p0, :cond_1

    .line 23
    .line 24
    iget-boolean p0, v1, Lo1/J;->e:Z

    .line 25
    .line 26
    if-eqz p0, :cond_1

    .line 27
    .line 28
    const/4 p0, 0x6

    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-static {v2, v0, p0}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-virtual {v2}, Lo1/E;->K()LB0/c;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 38
    .line 39
    iget p0, p0, LB0/c;->c:I

    .line 40
    .line 41
    const/4 v1, 0x0

    .line 42
    :goto_1
    if-ge v1, p0, :cond_4

    .line 43
    .line 44
    aget-object v2, v0, v1

    .line 45
    .line 46
    check-cast v2, Lo1/E;

    .line 47
    .line 48
    iget-object v3, v2, Lo1/E;->j0:Lo1/J;

    .line 49
    .line 50
    iget-object v3, v3, Lo1/J;->q:Lo1/O;

    .line 51
    .line 52
    if-eqz v3, :cond_3

    .line 53
    .line 54
    iget v4, v3, Lo1/O;->j:I

    .line 55
    .line 56
    const v5, 0x7fffffff

    .line 57
    .line 58
    .line 59
    if-eq v4, v5, :cond_2

    .line 60
    .line 61
    invoke-virtual {v3}, Lo1/O;->l0()V

    .line 62
    .line 63
    .line 64
    invoke-static {v2}, Lo1/E;->h0(Lo1/E;)V

    .line 65
    .line 66
    .line 67
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 71
    .line 72
    const-string v0, "Error: Child node\'s lookahead pass delegate cannot be null when in a lookahead scope."

    .line 73
    .line 74
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0

    .line 78
    :cond_4
    return-void
.end method

.method public final n(Loi/l;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lo1/b;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 10
    .line 11
    iget p0, p0, LB0/c;->c:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, p0, :cond_0

    .line 15
    .line 16
    aget-object v2, v0, v1

    .line 17
    .line 18
    check-cast v2, Lo1/E;

    .line 19
    .line 20
    iget-object v2, v2, Lo1/E;->j0:Lo1/J;

    .line 21
    .line 22
    iget-object v2, v2, Lo1/J;->q:Lo1/O;

    .line 23
    .line 24
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public final n0()V
    .locals 6

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget v0, p0, Lo1/J;->o:I

    .line 4
    .line 5
    if-lez v0, :cond_3

    .line 6
    .line 7
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 8
    .line 9
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 14
    .line 15
    iget p0, p0, LB0/c;->c:I

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    move v2, v1

    .line 19
    :goto_0
    if-ge v2, p0, :cond_3

    .line 20
    .line 21
    aget-object v3, v0, v2

    .line 22
    .line 23
    check-cast v3, Lo1/E;

    .line 24
    .line 25
    iget-object v4, v3, Lo1/E;->j0:Lo1/J;

    .line 26
    .line 27
    iget-boolean v5, v4, Lo1/J;->m:Z

    .line 28
    .line 29
    if-nez v5, :cond_0

    .line 30
    .line 31
    iget-boolean v5, v4, Lo1/J;->n:Z

    .line 32
    .line 33
    if-eqz v5, :cond_1

    .line 34
    .line 35
    :cond_0
    iget-boolean v5, v4, Lo1/J;->f:Z

    .line 36
    .line 37
    if-nez v5, :cond_1

    .line 38
    .line 39
    invoke-virtual {v3, v1}, Lo1/E;->d0(Z)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object v3, v4, Lo1/J;->q:Lo1/O;

    .line 43
    .line 44
    if-eqz v3, :cond_2

    .line 45
    .line 46
    invoke-virtual {v3}, Lo1/O;->n0()V

    .line 47
    .line 48
    .line 49
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    return-void
.end method

.method public final o(I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/O;->p0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p1}, Lm1/u;->o(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final p0()V
    .locals 3

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v2, v1}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 11
    .line 12
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    iget-object v1, p0, Lo1/E;->f0:Lo1/E$f;

    .line 19
    .line 20
    sget-object v2, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 21
    .line 22
    if-ne v1, v2, :cond_2

    .line 23
    .line 24
    iget-object v1, v0, Lo1/E;->j0:Lo1/J;

    .line 25
    .line 26
    iget-object v1, v1, Lo1/J;->d:Lo1/E$d;

    .line 27
    .line 28
    sget-object v2, Lo1/O$b;->a:[I

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    aget v1, v2, v1

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-eq v1, v2, :cond_1

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    if-eq v1, v2, :cond_0

    .line 41
    .line 42
    iget-object v0, v0, Lo1/E;->f0:Lo1/E$f;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget-object v0, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object v0, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 49
    .line 50
    :goto_0
    iput-object v0, p0, Lo1/E;->f0:Lo1/E$f;

    .line 51
    .line 52
    :cond_2
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    sget-object v0, Lo1/E;->u0:Lo1/E$c;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lo1/E;->d0(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s()Lo1/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 8
    .line 9
    return-object p0
.end method

.method public final u0()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/O;->e0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    iget-object v2, v1, Lo1/J;->a:Lo1/E;

    .line 7
    .line 8
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    iget-object v3, p0, Lo1/O;->T:Lo1/O$a;

    .line 13
    .line 14
    sget-object v4, Lo1/O$a;->IsPlacedInLookahead:Lo1/O$a;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    if-eq v3, v4, :cond_0

    .line 18
    .line 19
    iget-boolean v4, v1, Lo1/J;->c:Z

    .line 20
    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    :cond_0
    sget-object v4, Lo1/O$a;->IsPlacedInApproach:Lo1/O$a;

    .line 24
    .line 25
    if-eq v3, v4, :cond_2

    .line 26
    .line 27
    iget-boolean v1, v1, Lo1/J;->c:Z

    .line 28
    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    :cond_1
    invoke-virtual {p0}, Lo1/O;->l0()V

    .line 32
    .line 33
    .line 34
    iget-boolean v1, p0, Lo1/O;->g:Z

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v2, v5}, Lo1/E;->d0(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    if-eqz v2, :cond_5

    .line 44
    .line 45
    iget-boolean v1, p0, Lo1/O;->g:Z

    .line 46
    .line 47
    if-nez v1, :cond_6

    .line 48
    .line 49
    iget-object v1, v2, Lo1/E;->j0:Lo1/J;

    .line 50
    .line 51
    iget-object v2, v1, Lo1/J;->d:Lo1/E$d;

    .line 52
    .line 53
    sget-object v3, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 54
    .line 55
    if-eq v2, v3, :cond_3

    .line 56
    .line 57
    sget-object v3, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 58
    .line 59
    if-ne v2, v3, :cond_6

    .line 60
    .line 61
    :cond_3
    iget v2, p0, Lo1/O;->j:I

    .line 62
    .line 63
    const v3, 0x7fffffff

    .line 64
    .line 65
    .line 66
    if-ne v2, v3, :cond_4

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_4
    const-string v2, "Place was called on a node which was placed already"

    .line 70
    .line 71
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    iget v2, v1, Lo1/J;->h:I

    .line 75
    .line 76
    iput v2, p0, Lo1/O;->j:I

    .line 77
    .line 78
    add-int/2addr v2, v0

    .line 79
    iput v2, v1, Lo1/J;->h:I

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_5
    iput v5, p0, Lo1/O;->j:I

    .line 83
    .line 84
    :cond_6
    :goto_1
    invoke-virtual {p0}, Lo1/O;->l()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final v(I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/O;->p0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p1}, Lm1/u;->v(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final w()I
    .locals 0

    .line 1
    iget p0, p0, Lo1/O;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public final w0(JLY0/e;Loi/l;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    iget-object v2, v0, Lo1/J;->a:Lo1/E;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    :try_start_0
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    iget-object v4, v4, Lo1/E;->j0:Lo1/J;

    .line 15
    .line 16
    iget-object v4, v4, Lo1/J;->d:Lo1/E$d;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object v4, v3

    .line 20
    :goto_0
    sget-object v5, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    if-ne v4, v5, :cond_1

    .line 24
    .line 25
    iput-boolean v6, v0, Lo1/J;->c:Z

    .line 26
    .line 27
    :cond_1
    iget-boolean v4, v2, Lo1/E;->t0:Z

    .line 28
    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    const-string v4, "place is called on a deactivated node"

    .line 32
    .line 33
    invoke-static {v4}, Ll1/a;->a(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    goto :goto_4

    .line 39
    :cond_2
    :goto_1
    iput-object v5, v0, Lo1/J;->d:Lo1/E$d;

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    iput-boolean v4, p0, Lo1/O;->x:Z

    .line 43
    .line 44
    iput-boolean v6, p0, Lo1/O;->e0:Z

    .line 45
    .line 46
    iget-wide v7, p0, Lo1/O;->L:J

    .line 47
    .line 48
    invoke-static {p1, p2, v7, v8}, LO1/j;->b(JJ)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_5

    .line 53
    .line 54
    iget-boolean v5, v0, Lo1/J;->n:Z

    .line 55
    .line 56
    if-nez v5, :cond_3

    .line 57
    .line 58
    iget-boolean v5, v0, Lo1/J;->m:Z

    .line 59
    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    :cond_3
    iput-boolean v4, v0, Lo1/J;->f:Z

    .line 63
    .line 64
    :cond_4
    invoke-virtual {p0}, Lo1/O;->n0()V

    .line 65
    .line 66
    .line 67
    :cond_5
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    iput-wide p1, p0, Lo1/O;->L:J

    .line 72
    .line 73
    iget-boolean v7, v0, Lo1/J;->f:Z

    .line 74
    .line 75
    if-nez v7, :cond_7

    .line 76
    .line 77
    iget-object v7, p0, Lo1/O;->T:Lo1/O$a;

    .line 78
    .line 79
    sget-object v8, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 80
    .line 81
    if-eq v7, v8, :cond_6

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_6
    move v4, v6

    .line 85
    :goto_2
    if-eqz v4, :cond_7

    .line 86
    .line 87
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v2}, Lo1/d0;->l1()Lo1/N;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-wide v4, v2, Lm1/y0;->e:J

    .line 99
    .line 100
    invoke-static {p1, p2, v4, v5}, LO1/j;->d(JJ)J

    .line 101
    .line 102
    .line 103
    move-result-wide p1

    .line 104
    invoke-virtual {v2, p1, p2}, Lo1/N;->X0(J)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lo1/O;->u0()V

    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_7
    invoke-virtual {v0, v6}, Lo1/J;->h(Z)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lo1/O;->U:Lo1/K;

    .line 115
    .line 116
    iput-boolean v6, p1, Lo1/a;->g:Z

    .line 117
    .line 118
    invoke-interface {v5}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p2, p0, Lo1/O;->d0:Lo1/O$d;

    .line 123
    .line 124
    iget-object v4, p1, Lo1/A0;->g:Lo1/v0;

    .line 125
    .line 126
    iget-object p1, p1, Lo1/A0;->a:LM0/t;

    .line 127
    .line 128
    invoke-virtual {p1, v2, v4, p2}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 129
    .line 130
    .line 131
    :goto_3
    iput-object p4, p0, Lo1/O;->M:Loi/l;

    .line 132
    .line 133
    iput-object p3, p0, Lo1/O;->Q:LY0/e;

    .line 134
    .line 135
    sget-object p0, Lo1/E$d;->Idle:Lo1/E$d;

    .line 136
    .line 137
    iput-object p0, v0, Lo1/J;->d:Lo1/E$d;

    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 140
    .line 141
    return-void

    .line 142
    :goto_4
    invoke-virtual {v1, p0}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 143
    .line 144
    .line 145
    throw v3
.end method

.method public final x(I)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/O;->p0()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lo1/O;->f:Lo1/J;

    .line 5
    .line 6
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lo1/d0;->l1()Lo1/N;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p0, p1}, Lm1/u;->x(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final z(J)Lm1/y0;
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/O;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, v1, Lo1/E;->j0:Lo1/J;

    .line 13
    .line 14
    iget-object v1, v1, Lo1/J;->d:Lo1/E$d;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    sget-object v3, Lo1/E$d;->LookaheadMeasuring:Lo1/E$d;

    .line 19
    .line 20
    if-eq v1, v3, :cond_2

    .line 21
    .line 22
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 23
    .line 24
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v1, v1, Lo1/E;->j0:Lo1/J;

    .line 31
    .line 32
    iget-object v2, v1, Lo1/J;->d:Lo1/E$d;

    .line 33
    .line 34
    :cond_1
    sget-object v1, Lo1/E$d;->LookaheadLayingOut:Lo1/E$d;

    .line 35
    .line 36
    if-ne v2, v1, :cond_3

    .line 37
    .line 38
    :cond_2
    const/4 v1, 0x0

    .line 39
    iput-boolean v1, v0, Lo1/J;->b:Z

    .line 40
    .line 41
    :cond_3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 42
    .line 43
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-eqz v2, :cond_9

    .line 48
    .line 49
    iget-object v3, p0, Lo1/O;->k:Lo1/E$f;

    .line 50
    .line 51
    sget-object v4, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 52
    .line 53
    if-eq v3, v4, :cond_5

    .line 54
    .line 55
    iget-boolean v1, v1, Lo1/E;->h0:Z

    .line 56
    .line 57
    if-eqz v1, :cond_4

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_4
    const-string v1, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    .line 61
    .line 62
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_5
    :goto_1
    iget-object v1, v2, Lo1/E;->j0:Lo1/J;

    .line 66
    .line 67
    iget-object v2, v1, Lo1/J;->d:Lo1/E$d;

    .line 68
    .line 69
    sget-object v3, Lo1/O$b;->a:[I

    .line 70
    .line 71
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    aget v2, v3, v2

    .line 76
    .line 77
    const/4 v3, 0x1

    .line 78
    if-eq v2, v3, :cond_8

    .line 79
    .line 80
    const/4 v3, 0x2

    .line 81
    if-eq v2, v3, :cond_8

    .line 82
    .line 83
    const/4 v3, 0x3

    .line 84
    if-eq v2, v3, :cond_7

    .line 85
    .line 86
    const/4 v3, 0x4

    .line 87
    if-ne v2, v3, :cond_6

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 91
    .line 92
    new-instance p1, Ljava/lang/StringBuilder;

    .line 93
    .line 94
    const-string p2, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    .line 95
    .line 96
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    iget-object p2, v1, Lo1/J;->d:Lo1/E$d;

    .line 100
    .line 101
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0

    .line 112
    :cond_7
    :goto_2
    sget-object v1, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_8
    sget-object v1, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 116
    .line 117
    :goto_3
    iput-object v1, p0, Lo1/O;->k:Lo1/E$f;

    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_9
    sget-object v1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 121
    .line 122
    iput-object v1, p0, Lo1/O;->k:Lo1/E$f;

    .line 123
    .line 124
    :goto_4
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 125
    .line 126
    iget-object v1, v0, Lo1/E;->f0:Lo1/E$f;

    .line 127
    .line 128
    sget-object v2, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 129
    .line 130
    if-ne v1, v2, :cond_a

    .line 131
    .line 132
    invoke-virtual {v0}, Lo1/E;->o()V

    .line 133
    .line 134
    .line 135
    :cond_a
    invoke-virtual {p0, p1, p2}, Lo1/O;->A0(J)Z

    .line 136
    .line 137
    .line 138
    return-object p0
.end method

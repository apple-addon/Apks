.class public final Lo1/T;
.super Lm1/y0;
.source "MusicApp"

# interfaces
.implements Lm1/Z;
.implements Lo1/b;
.implements Lo1/Z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/T$a;
    }
.end annotation


# instance fields
.field public H:J

.field public L:Loi/l;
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

.field public M:LY0/e;

.field public Q:F

.field public T:Z

.field public U:Ljava/lang/Object;

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Z

.field public Z:Z

.field public final a0:Lo1/G;

.field public final b0:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Lo1/T;",
            ">;"
        }
    .end annotation
.end field

.field public c0:Z

.field public d0:Z

.field public e0:J

.field public final f:Lo1/J;

.field public final f0:Lo1/T$c;

.field public g:Z

.field public final g0:Lo1/T$b;

.field public h:I

.field public h0:F

.field public i0:Z

.field public j:I

.field public j0:Loi/l;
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

.field public k:Z

.field public k0:LY0/e;

.field public l:Z

.field public l0:J

.field public m0:F

.field public final n0:Lo1/T$d;

.field public o0:Z

.field public x:Lo1/E$f;

.field public y:Z


# direct methods
.method public constructor <init>(Lo1/J;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lm1/y0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/T;->f:Lo1/J;

    .line 5
    .line 6
    const p1, 0x7fffffff

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lo1/T;->h:I

    .line 10
    .line 11
    iput p1, p0, Lo1/T;->j:I

    .line 12
    .line 13
    sget-object p1, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 14
    .line 15
    iput-object p1, p0, Lo1/T;->x:Lo1/E$f;

    .line 16
    .line 17
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    iput-wide v0, p0, Lo1/T;->H:J

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lo1/T;->T:Z

    .line 23
    .line 24
    new-instance v2, Lo1/G;

    .line 25
    .line 26
    invoke-direct {v2, p0}, Lo1/a;-><init>(Lo1/b;)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Lo1/T;->a0:Lo1/G;

    .line 30
    .line 31
    new-instance v2, LB0/c;

    .line 32
    .line 33
    const/16 v3, 0x10

    .line 34
    .line 35
    new-array v3, v3, [Lo1/T;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v2, v4, v3}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lo1/T;->b0:LB0/c;

    .line 42
    .line 43
    iput-boolean p1, p0, Lo1/T;->c0:Z

    .line 44
    .line 45
    const/16 p1, 0xf

    .line 46
    .line 47
    invoke-static {v4, v4, p1}, LO1/b;->b(III)J

    .line 48
    .line 49
    .line 50
    move-result-wide v2

    .line 51
    iput-wide v2, p0, Lo1/T;->e0:J

    .line 52
    .line 53
    new-instance p1, Lo1/T$c;

    .line 54
    .line 55
    invoke-direct {p1, p0}, Lo1/T$c;-><init>(Lo1/T;)V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, Lo1/T;->f0:Lo1/T$c;

    .line 59
    .line 60
    new-instance p1, Lo1/T$b;

    .line 61
    .line 62
    invoke-direct {p1, p0}, Lo1/T$b;-><init>(Lo1/T;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lo1/T;->g0:Lo1/T$b;

    .line 66
    .line 67
    iput-wide v0, p0, Lo1/T;->l0:J

    .line 68
    .line 69
    new-instance p1, Lo1/T$d;

    .line 70
    .line 71
    invoke-direct {p1, p0}, Lo1/T$d;-><init>(Lo1/T;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lo1/T;->n0:Lo1/T$d;

    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public final A0(JFLoi/l;LY0/e;)V
    .locals 8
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
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    :try_start_0
    iput-boolean v2, p0, Lo1/T;->W:Z

    .line 7
    .line 8
    iget-wide v3, p0, Lo1/T;->H:J

    .line 9
    .line 10
    invoke-static {p1, p2, v3, v4}, LO1/j;->b(JJ)Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    iget-boolean v3, p0, Lo1/T;->o0:Z

    .line 18
    .line 19
    if-eqz v3, :cond_3

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    move-object p0, v0

    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_0
    :goto_0
    iget-boolean v3, v0, Lo1/J;->k:Z

    .line 27
    .line 28
    if-nez v3, :cond_1

    .line 29
    .line 30
    iget-boolean v3, v0, Lo1/J;->j:Z

    .line 31
    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    iget-boolean v3, p0, Lo1/T;->o0:Z

    .line 35
    .line 36
    if-eqz v3, :cond_2

    .line 37
    .line 38
    :cond_1
    iput-boolean v2, p0, Lo1/T;->Y:Z

    .line 39
    .line 40
    iput-boolean v4, p0, Lo1/T;->o0:Z

    .line 41
    .line 42
    :cond_2
    invoke-virtual {p0}, Lo1/T;->n0()V

    .line 43
    .line 44
    .line 45
    :cond_3
    iget-object v3, v0, Lo1/J;->q:Lo1/O;

    .line 46
    .line 47
    if-eqz v3, :cond_5

    .line 48
    .line 49
    iget-object v5, v3, Lo1/O;->T:Lo1/O$a;

    .line 50
    .line 51
    sget-object v6, Lo1/O$a;->IsNotPlaced:Lo1/O$a;

    .line 52
    .line 53
    if-ne v5, v6, :cond_5

    .line 54
    .line 55
    iget-object v3, v3, Lo1/O;->f:Lo1/J;

    .line 56
    .line 57
    iget-object v5, v3, Lo1/J;->a:Lo1/E;

    .line 58
    .line 59
    invoke-static {v5}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 60
    .line 61
    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_4

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_4
    iput-boolean v2, v3, Lo1/J;->c:Z

    .line 67
    .line 68
    :cond_5
    :goto_1
    iget-object v3, v0, Lo1/J;->q:Lo1/O;

    .line 69
    .line 70
    if-eqz v3, :cond_9

    .line 71
    .line 72
    invoke-virtual {v3}, Lo1/O;->c0()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-ne v3, v2, :cond_9

    .line 77
    .line 78
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    iget-object v2, v2, Lo1/d0;->V:Lo1/d0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    iget-object v3, v0, Lo1/J;->a:Lo1/E;

    .line 85
    .line 86
    if-eqz v2, :cond_6

    .line 87
    .line 88
    :try_start_1
    iget-object v2, v2, Lo1/L;->x:Lm1/X;

    .line 89
    .line 90
    if-nez v2, :cond_7

    .line 91
    .line 92
    :cond_6
    invoke-static {v3}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-interface {v2}, Lo1/q0;->getPlacementScope()Lm1/y0$a;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    :cond_7
    iget-object v5, v0, Lo1/J;->q:Lo1/O;

    .line 101
    .line 102
    invoke-static {v5}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3}, Lo1/E;->H()Lo1/E;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    if-eqz v3, :cond_8

    .line 110
    .line 111
    iget-object v3, v3, Lo1/E;->j0:Lo1/J;

    .line 112
    .line 113
    iput v4, v3, Lo1/J;->h:I

    .line 114
    .line 115
    :cond_8
    const v3, 0x7fffffff

    .line 116
    .line 117
    .line 118
    iput v3, v5, Lo1/O;->j:I

    .line 119
    .line 120
    const/16 v3, 0x20

    .line 121
    .line 122
    shr-long v3, p1, v3

    .line 123
    .line 124
    long-to-int v3, v3

    .line 125
    const-wide v6, 0xffffffffL

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    and-long/2addr v6, p1

    .line 131
    long-to-int v4, v6

    .line 132
    invoke-static {v2, v5, v3, v4}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 133
    .line 134
    .line 135
    :cond_9
    iget-object v0, v0, Lo1/J;->q:Lo1/O;

    .line 136
    .line 137
    if-eqz v0, :cond_a

    .line 138
    .line 139
    iget-boolean v0, v0, Lo1/O;->x:Z

    .line 140
    .line 141
    if-nez v0, :cond_a

    .line 142
    .line 143
    const-string v0, "Error: Placement happened before lookahead."

    .line 144
    .line 145
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    :cond_a
    move-object v2, p0

    .line 149
    move-wide v3, p1

    .line 150
    move v5, p3

    .line 151
    move-object v6, p4

    .line 152
    move-object v7, p5

    .line 153
    invoke-virtual/range {v2 .. v7}, Lo1/T;->w0(JFLoi/l;LY0/e;)V

    .line 154
    .line 155
    .line 156
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 157
    .line 158
    return-void

    .line 159
    :goto_2
    invoke-virtual {v1, p0}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    const/4 p0, 0x0

    .line 163
    throw p0
.end method

.method public final B0(J)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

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
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_0
    :goto_0
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v2}, Lo1/E;->H()Lo1/E;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    iget-boolean v5, v2, Lo1/E;->h0:Z

    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    const/4 v7, 0x0

    .line 32
    if-nez v5, :cond_2

    .line 33
    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    iget-boolean v4, v4, Lo1/E;->h0:Z

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v4, v7

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    :goto_1
    move v4, v6

    .line 44
    :goto_2
    iput-boolean v4, v2, Lo1/E;->h0:Z

    .line 45
    .line 46
    invoke-virtual {v2}, Lo1/E;->D()Z

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_4

    .line 51
    .line 52
    iget-wide v4, p0, Lm1/y0;->d:J

    .line 53
    .line 54
    invoke-static {v4, v5, p1, p2}, LO1/a;->b(JJ)Z

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-nez v4, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    check-cast v3, Landroidx/compose/ui/platform/a;

    .line 62
    .line 63
    invoke-virtual {v3, v2, v7}, Landroidx/compose/ui/platform/a;->o(Lo1/E;Z)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v2}, Lo1/E;->i0()V

    .line 67
    .line 68
    .line 69
    return v7

    .line 70
    :cond_4
    :goto_3
    iget-object v3, p0, Lo1/T;->a0:Lo1/G;

    .line 71
    .line 72
    iput-boolean v7, v3, Lo1/a;->f:Z

    .line 73
    .line 74
    sget-object v3, Lo1/T$e;->a:Lo1/T$e;

    .line 75
    .line 76
    invoke-virtual {p0, v3}, Lo1/T;->n(Loi/l;)V

    .line 77
    .line 78
    .line 79
    iput-boolean v6, p0, Lo1/T;->k:Z

    .line 80
    .line 81
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    iget-wide v3, v3, Lm1/y0;->c:J

    .line 86
    .line 87
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Z(J)V

    .line 88
    .line 89
    .line 90
    iget-object v5, v0, Lo1/J;->d:Lo1/E$d;

    .line 91
    .line 92
    sget-object v8, Lo1/E$d;->Idle:Lo1/E$d;

    .line 93
    .line 94
    if-ne v5, v8, :cond_5

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_5
    const-string v5, "layout state is not idle before measure starts"

    .line 98
    .line 99
    invoke-static {v5}, Ll1/a;->b(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    :goto_4
    iput-wide p1, p0, Lo1/T;->e0:J

    .line 103
    .line 104
    sget-object p1, Lo1/E$d;->Measuring:Lo1/E$d;

    .line 105
    .line 106
    iput-object p1, v0, Lo1/J;->d:Lo1/E$d;

    .line 107
    .line 108
    iput-boolean v7, p0, Lo1/T;->X:Z

    .line 109
    .line 110
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 111
    .line 112
    .line 113
    move-result-object p2

    .line 114
    invoke-interface {p2}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    iget-object v5, p0, Lo1/T;->f0:Lo1/T$c;

    .line 119
    .line 120
    iget-object v9, p2, Lo1/A0;->c:Lo1/y0;

    .line 121
    .line 122
    iget-object p2, p2, Lo1/A0;->a:LM0/t;

    .line 123
    .line 124
    invoke-virtual {p2, v2, v9, v5}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 125
    .line 126
    .line 127
    iget-object p2, v0, Lo1/J;->d:Lo1/E$d;

    .line 128
    .line 129
    if-ne p2, p1, :cond_6

    .line 130
    .line 131
    iput-boolean v6, p0, Lo1/T;->Y:Z

    .line 132
    .line 133
    iput-boolean v6, p0, Lo1/T;->Z:Z

    .line 134
    .line 135
    iput-object v8, v0, Lo1/J;->d:Lo1/E$d;

    .line 136
    .line 137
    :cond_6
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget-wide p1, p1, Lm1/y0;->c:J

    .line 142
    .line 143
    invoke-static {p1, p2, v3, v4}, LO1/l;->b(JJ)Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    if-eqz p1, :cond_8

    .line 148
    .line 149
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iget p1, p1, Lm1/y0;->a:I

    .line 154
    .line 155
    iget p2, p0, Lm1/y0;->a:I

    .line 156
    .line 157
    if-ne p1, p2, :cond_8

    .line 158
    .line 159
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    iget p1, p1, Lm1/y0;->b:I

    .line 164
    .line 165
    iget p2, p0, Lm1/y0;->b:I

    .line 166
    .line 167
    if-eq p1, p2, :cond_7

    .line 168
    .line 169
    goto :goto_5

    .line 170
    :cond_7
    move v6, v7

    .line 171
    :cond_8
    :goto_5
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 172
    .line 173
    .line 174
    move-result-object p1

    .line 175
    iget p1, p1, Lm1/y0;->a:I

    .line 176
    .line 177
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 178
    .line 179
    .line 180
    move-result-object p2

    .line 181
    iget p2, p2, Lm1/y0;->b:I

    .line 182
    .line 183
    int-to-long v2, p1

    .line 184
    const/16 p1, 0x20

    .line 185
    .line 186
    shl-long/2addr v2, p1

    .line 187
    int-to-long p1, p2

    .line 188
    const-wide v4, 0xffffffffL

    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    and-long/2addr p1, v4

    .line 194
    or-long/2addr p1, v2

    .line 195
    invoke-virtual {p0, p1, p2}, Lm1/y0;->Y(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 196
    .line 197
    .line 198
    return v6

    .line 199
    :goto_6
    invoke-virtual {v1, p0}, Lo1/E;->j0(Ljava/lang/Throwable;)V

    .line 200
    .line 201
    .line 202
    const/4 p0, 0x0

    .line 203
    throw p0
.end method

.method public final O()V
    .locals 2

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    const/4 v0, 0x7

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {p0, v1, v0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final Q()I
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lm1/y0;->Q()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final T()I
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lm1/y0;->T()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final W(JFLY0/e;)V
    .locals 6

    .line 1
    const/4 v4, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-object v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lo1/T;->A0(JFLoi/l;LY0/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final X(JFLoi/l;)V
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
    const/4 v5, 0x0

    .line 2
    move-object v0, p0

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-object v4, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lo1/T;->A0(JFLoi/l;LY0/e;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final c0()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lo1/T;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-virtual {v1}, Lo1/E;->o0()V

    .line 6
    .line 7
    .line 8
    iget-boolean v1, p0, Lo1/T;->c0:Z

    .line 9
    .line 10
    iget-object v2, p0, Lo1/T;->b0:LB0/c;

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, LB0/c;->n()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 20
    .line 21
    invoke-virtual {v0}, Lo1/E;->K()LB0/c;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v3, v1, LB0/c;->a:[Ljava/lang/Object;

    .line 26
    .line 27
    iget v1, v1, LB0/c;->c:I

    .line 28
    .line 29
    const/4 v4, 0x0

    .line 30
    move v5, v4

    .line 31
    :goto_0
    if-ge v5, v1, :cond_2

    .line 32
    .line 33
    aget-object v6, v3, v5

    .line 34
    .line 35
    check-cast v6, Lo1/E;

    .line 36
    .line 37
    iget v7, v2, LB0/c;->c:I

    .line 38
    .line 39
    if-gt v7, v5, :cond_1

    .line 40
    .line 41
    iget-object v6, v6, Lo1/E;->j0:Lo1/J;

    .line 42
    .line 43
    iget-object v6, v6, Lo1/J;->p:Lo1/T;

    .line 44
    .line 45
    invoke-virtual {v2, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    iget-object v6, v6, Lo1/E;->j0:Lo1/J;

    .line 50
    .line 51
    iget-object v6, v6, Lo1/J;->p:Lo1/T;

    .line 52
    .line 53
    iget-object v7, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 54
    .line 55
    aget-object v8, v7, v5

    .line 56
    .line 57
    aput-object v6, v7, v5

    .line 58
    .line 59
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-virtual {v0}, Lo1/E;->A()Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, LB0/c$a;

    .line 67
    .line 68
    iget-object v0, v0, LB0/c$a;->a:LB0/c;

    .line 69
    .line 70
    iget v0, v0, LB0/c;->c:I

    .line 71
    .line 72
    iget v1, v2, LB0/c;->c:I

    .line 73
    .line 74
    invoke-virtual {v2, v0, v1}, LB0/c;->u(II)V

    .line 75
    .line 76
    .line 77
    iput-boolean v4, p0, Lo1/T;->c0:Z

    .line 78
    .line 79
    invoke-virtual {v2}, LB0/c;->n()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0
.end method

.method public final d()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->U:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lo1/T;->V:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lo1/T;->V:Z

    .line 5
    .line 6
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 7
    .line 8
    iget-object v2, p0, Lo1/J;->a:Lo1/E;

    .line 9
    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget-object v0, v2, Lo1/E;->i0:Lo1/b0;

    .line 13
    .line 14
    iget-object v0, v0, Lo1/b0;->c:Lo1/v;

    .line 15
    .line 16
    invoke-virtual {v0}, Lo1/d0;->I1()V

    .line 17
    .line 18
    .line 19
    invoke-static {v2}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, Lo1/q0;->getRectManager()Lx1/d;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 28
    .line 29
    invoke-virtual {v0, p0, v1}, Lx1/d;->e(Lo1/E;Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2}, Lo1/E;->D()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/4 v0, 0x6

    .line 37
    if-eqz p0, :cond_0

    .line 38
    .line 39
    invoke-static {v2, v1, v0}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iget-object p0, v2, Lo1/E;->j0:Lo1/J;

    .line 44
    .line 45
    iget-boolean p0, p0, Lo1/J;->e:Z

    .line 46
    .line 47
    if-eqz p0, :cond_1

    .line 48
    .line 49
    invoke-static {v2, v1, v0}, Lo1/E;->e0(Lo1/E;ZI)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_0
    iget-object p0, v2, Lo1/E;->i0:Lo1/b0;

    .line 53
    .line 54
    iget-object v0, p0, Lo1/b0;->d:Lo1/d0;

    .line 55
    .line 56
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 57
    .line 58
    iget-object p0, p0, Lo1/d0;->U:Lo1/d0;

    .line 59
    .line 60
    :goto_1
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_3

    .line 65
    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget-boolean v1, v0, Lo1/d0;->p0:Z

    .line 69
    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    invoke-virtual {v0}, Lo1/d0;->C1()V

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-object v0, v0, Lo1/d0;->U:Lo1/d0;

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {v2}, Lo1/E;->K()LB0/c;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    iget-object v0, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 83
    .line 84
    iget p0, p0, LB0/c;->c:I

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    :goto_2
    if-ge v1, p0, :cond_5

    .line 88
    .line 89
    aget-object v2, v0, v1

    .line 90
    .line 91
    check-cast v2, Lo1/E;

    .line 92
    .line 93
    invoke-virtual {v2}, Lo1/E;->I()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    const v4, 0x7fffffff

    .line 98
    .line 99
    .line 100
    if-eq v3, v4, :cond_4

    .line 101
    .line 102
    iget-object v3, v2, Lo1/E;->j0:Lo1/J;

    .line 103
    .line 104
    iget-object v3, v3, Lo1/J;->p:Lo1/T;

    .line 105
    .line 106
    invoke-virtual {v3}, Lo1/T;->e0()V

    .line 107
    .line 108
    .line 109
    invoke-static {v2}, Lo1/E;->h0(Lo1/E;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_5
    return-void
.end method

.method public final f(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, v0, Lo1/J;->q:Lo1/O;

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lo1/O;->f(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lo1/T;->p0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Lm1/u;->f(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final g()Lo1/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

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
    iget-object p0, p0, Lo1/J;->p:Lo1/T;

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
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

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
    sget-object v3, Lo1/E$d;->Measuring:Lo1/E$d;

    .line 19
    .line 20
    iget-object v4, p0, Lo1/T;->a0:Lo1/G;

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
    sget-object v1, Lo1/E$d;->LayingOut:Lo1/E$d;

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
    iput-boolean v5, p0, Lo1/T;->y:Z

    .line 47
    .line 48
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0, p1}, Lo1/L;->h(Lm1/a;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x0

    .line 57
    iput-boolean v0, p0, Lo1/T;->y:Z

    .line 58
    .line 59
    return p1
.end method

.method public final j()Lo1/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->a0:Lo1/G;

    .line 2
    .line 3
    return-object p0
.end method

.method public final k(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v1, v1, Lo1/L;->j:Z

    .line 8
    .line 9
    if-eq p1, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-boolean p1, v0, Lo1/L;->j:Z

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lo1/T;->o0:Z

    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final l()V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/T;->d0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lo1/T;->a0:Lo1/G;

    .line 5
    .line 6
    invoke-virtual {v1}, Lo1/a;->i()V

    .line 7
    .line 8
    .line 9
    iget-boolean v2, p0, Lo1/T;->Y:Z

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    iget-object v4, p0, Lo1/T;->f:Lo1/J;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    iget-object v2, v4, Lo1/J;->a:Lo1/E;

    .line 17
    .line 18
    invoke-virtual {v2}, Lo1/E;->K()LB0/c;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    iget-object v5, v2, LB0/c;->a:[Ljava/lang/Object;

    .line 23
    .line 24
    iget v2, v2, LB0/c;->c:I

    .line 25
    .line 26
    move v6, v3

    .line 27
    :goto_0
    if-ge v6, v2, :cond_1

    .line 28
    .line 29
    aget-object v7, v5, v6

    .line 30
    .line 31
    check-cast v7, Lo1/E;

    .line 32
    .line 33
    invoke-virtual {v7}, Lo1/E;->D()Z

    .line 34
    .line 35
    .line 36
    move-result v8

    .line 37
    if-eqz v8, :cond_0

    .line 38
    .line 39
    invoke-virtual {v7}, Lo1/E;->E()Lo1/E$f;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    sget-object v9, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 44
    .line 45
    if-ne v8, v9, :cond_0

    .line 46
    .line 47
    invoke-static {v7}, Lo1/E;->Z(Lo1/E;)Z

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    if-eqz v7, :cond_0

    .line 52
    .line 53
    iget-object v7, v4, Lo1/J;->a:Lo1/E;

    .line 54
    .line 55
    const/4 v8, 0x7

    .line 56
    invoke-static {v7, v3, v8}, Lo1/E;->g0(Lo1/E;ZI)V

    .line 57
    .line 58
    .line 59
    :cond_0
    add-int/lit8 v6, v6, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    iget-boolean v2, p0, Lo1/T;->Z:Z

    .line 63
    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    iget-boolean v2, p0, Lo1/T;->y:Z

    .line 67
    .line 68
    if-nez v2, :cond_3

    .line 69
    .line 70
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    iget-boolean v2, v2, Lo1/L;->l:Z

    .line 75
    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    iget-boolean v2, p0, Lo1/T;->Y:Z

    .line 79
    .line 80
    if-eqz v2, :cond_3

    .line 81
    .line 82
    :cond_2
    iput-boolean v3, p0, Lo1/T;->Y:Z

    .line 83
    .line 84
    iget-object v2, v4, Lo1/J;->d:Lo1/E$d;

    .line 85
    .line 86
    sget-object v5, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 87
    .line 88
    iput-object v5, v4, Lo1/J;->d:Lo1/E$d;

    .line 89
    .line 90
    invoke-virtual {v4, v3}, Lo1/J;->g(Z)V

    .line 91
    .line 92
    .line 93
    iget-object v5, v4, Lo1/J;->a:Lo1/E;

    .line 94
    .line 95
    invoke-static {v5}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    invoke-interface {v6}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 100
    .line 101
    .line 102
    move-result-object v6

    .line 103
    iget-object v7, v6, Lo1/A0;->e:Lo1/t0;

    .line 104
    .line 105
    iget-object v6, v6, Lo1/A0;->a:LM0/t;

    .line 106
    .line 107
    iget-object v8, p0, Lo1/T;->g0:Lo1/T$b;

    .line 108
    .line 109
    invoke-virtual {v6, v5, v7, v8}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 110
    .line 111
    .line 112
    iput-object v2, v4, Lo1/J;->d:Lo1/E$d;

    .line 113
    .line 114
    iput-boolean v3, p0, Lo1/T;->Z:Z

    .line 115
    .line 116
    :cond_3
    iget-boolean v2, v1, Lo1/a;->d:Z

    .line 117
    .line 118
    if-eqz v2, :cond_4

    .line 119
    .line 120
    iput-boolean v0, v1, Lo1/a;->e:Z

    .line 121
    .line 122
    :cond_4
    iget-boolean v0, v1, Lo1/a;->b:Z

    .line 123
    .line 124
    if-eqz v0, :cond_5

    .line 125
    .line 126
    invoke-virtual {v1}, Lo1/a;->f()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_5

    .line 131
    .line 132
    invoke-virtual {v1}, Lo1/a;->h()V

    .line 133
    .line 134
    .line 135
    :cond_5
    iput-boolean v3, p0, Lo1/T;->d0:Z

    .line 136
    .line 137
    return-void
.end method

.method public final l0()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lo1/T;->V:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lo1/T;->V:Z

    .line 7
    .line 8
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 9
    .line 10
    iget-object v1, p0, Lo1/J;->a:Lo1/E;

    .line 11
    .line 12
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Lo1/q0;->getRectManager()Lx1/d;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object p0, p0, Lo1/J;->a:Lo1/E;

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Lx1/d;->g(Lo1/E;)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 26
    .line 27
    iget-object v2, v1, Lo1/b0;->d:Lo1/d0;

    .line 28
    .line 29
    iget-object v1, v1, Lo1/b0;->c:Lo1/v;

    .line 30
    .line 31
    iget-object v1, v1, Lo1/d0;->U:Lo1/d0;

    .line 32
    .line 33
    :goto_0
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_0

    .line 38
    .line 39
    if-eqz v2, :cond_0

    .line 40
    .line 41
    invoke-virtual {v2}, Lo1/d0;->N1()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2}, Lo1/d0;->W1()V

    .line 45
    .line 46
    .line 47
    iget-object v2, v2, Lo1/d0;->U:Lo1/d0;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {p0}, Lo1/E;->K()LB0/c;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    iget-object v1, p0, LB0/c;->a:[Ljava/lang/Object;

    .line 55
    .line 56
    iget p0, p0, LB0/c;->c:I

    .line 57
    .line 58
    :goto_1
    if-ge v0, p0, :cond_1

    .line 59
    .line 60
    aget-object v2, v1, v0

    .line 61
    .line 62
    check-cast v2, Lo1/E;

    .line 63
    .line 64
    iget-object v2, v2, Lo1/E;->j0:Lo1/J;

    .line 65
    .line 66
    iget-object v2, v2, Lo1/J;->p:Lo1/T;

    .line 67
    .line 68
    invoke-virtual {v2}, Lo1/T;->l0()V

    .line 69
    .line 70
    .line 71
    add-int/lit8 v0, v0, 0x1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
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
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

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
    iget-object v2, v2, Lo1/J;->p:Lo1/T;

    .line 23
    .line 24
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void
.end method

.method public final n0()V
    .locals 7

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget v0, p0, Lo1/J;->l:I

    .line 4
    .line 5
    if-lez v0, :cond_2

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
    if-ge v2, p0, :cond_2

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
    iget-boolean v5, v4, Lo1/J;->j:Z

    .line 28
    .line 29
    iget-object v6, v4, Lo1/J;->p:Lo1/T;

    .line 30
    .line 31
    if-nez v5, :cond_0

    .line 32
    .line 33
    iget-boolean v4, v4, Lo1/J;->k:Z

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    :cond_0
    iget-boolean v4, v6, Lo1/T;->Y:Z

    .line 38
    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Lo1/E;->f0(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {v6}, Lo1/T;->n0()V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-void
.end method

.method public final o(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, v0, Lo1/J;->q:Lo1/O;

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lo1/O;->o(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lo1/T;->p0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Lm1/u;->o(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final p0()V
    .locals 3

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    const/4 v1, 0x7

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v2, v1}, Lo1/E;->g0(Lo1/E;ZI)V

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
    sget-object v2, Lo1/T$a;->a:[I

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
    const/4 v2, 0x1

    .line 37
    if-eq v1, v2, :cond_1

    .line 38
    .line 39
    const/4 v2, 0x2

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
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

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
    invoke-virtual {p0, v0}, Lo1/E;->f0(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final s()Lo1/v;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/T;->f:Lo1/J;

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
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/T;->i0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lo1/T;->f:Lo1/J;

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
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    iget v3, v3, Lo1/d0;->f0:F

    .line 17
    .line 18
    iget-object v1, v1, Lo1/J;->a:Lo1/E;

    .line 19
    .line 20
    iget-object v4, v1, Lo1/E;->i0:Lo1/b0;

    .line 21
    .line 22
    iget-object v5, v4, Lo1/b0;->d:Lo1/d0;

    .line 23
    .line 24
    :goto_0
    iget-object v6, v4, Lo1/b0;->c:Lo1/v;

    .line 25
    .line 26
    if-eq v5, v6, :cond_0

    .line 27
    .line 28
    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"

    .line 29
    .line 30
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v5, Lo1/C;

    .line 34
    .line 35
    iget v6, v5, Lo1/d0;->f0:F

    .line 36
    .line 37
    add-float/2addr v3, v6

    .line 38
    iget-object v5, v5, Lo1/d0;->U:Lo1/d0;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget v4, p0, Lo1/T;->h0:F

    .line 42
    .line 43
    cmpg-float v4, v3, v4

    .line 44
    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iput v3, p0, Lo1/T;->h0:F

    .line 49
    .line 50
    if-eqz v2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v2}, Lo1/E;->X()V

    .line 53
    .line 54
    .line 55
    :cond_2
    if-eqz v2, :cond_3

    .line 56
    .line 57
    invoke-virtual {v2}, Lo1/E;->N()V

    .line 58
    .line 59
    .line 60
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lo1/T;->s()Lo1/v;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget-boolean v3, v3, Lo1/L;->l:Z

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    if-nez v3, :cond_8

    .line 68
    .line 69
    iget-boolean v3, p0, Lo1/T;->V:Z

    .line 70
    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    iget-object v5, p0, Lo1/T;->a0:Lo1/G;

    .line 74
    .line 75
    invoke-virtual {v5}, Lo1/a;->e()Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v5, :cond_5

    .line 80
    .line 81
    :cond_4
    invoke-virtual {p0}, Lo1/T;->e0()V

    .line 82
    .line 83
    .line 84
    :cond_5
    if-nez v3, :cond_7

    .line 85
    .line 86
    if-eqz v2, :cond_6

    .line 87
    .line 88
    invoke-virtual {v2}, Lo1/E;->N()V

    .line 89
    .line 90
    .line 91
    :cond_6
    iget-boolean v1, p0, Lo1/T;->g:Z

    .line 92
    .line 93
    if-eqz v1, :cond_8

    .line 94
    .line 95
    if-eqz v2, :cond_8

    .line 96
    .line 97
    invoke-virtual {v2, v4}, Lo1/E;->f0(Z)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_7
    iget-object v1, v1, Lo1/E;->i0:Lo1/b0;

    .line 102
    .line 103
    iget-object v1, v1, Lo1/b0;->c:Lo1/v;

    .line 104
    .line 105
    invoke-virtual {v1}, Lo1/d0;->I1()V

    .line 106
    .line 107
    .line 108
    :cond_8
    :goto_2
    if-eqz v2, :cond_a

    .line 109
    .line 110
    iget-boolean v1, p0, Lo1/T;->g:Z

    .line 111
    .line 112
    if-nez v1, :cond_b

    .line 113
    .line 114
    iget-object v1, v2, Lo1/E;->j0:Lo1/J;

    .line 115
    .line 116
    iget-object v2, v1, Lo1/J;->d:Lo1/E$d;

    .line 117
    .line 118
    sget-object v3, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 119
    .line 120
    if-ne v2, v3, :cond_b

    .line 121
    .line 122
    iget v2, p0, Lo1/T;->j:I

    .line 123
    .line 124
    const v3, 0x7fffffff

    .line 125
    .line 126
    .line 127
    if-ne v2, v3, :cond_9

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_9
    const-string v2, "Place was called on a node which was placed already"

    .line 131
    .line 132
    invoke-static {v2}, Ll1/a;->b(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :goto_3
    iget v2, v1, Lo1/J;->i:I

    .line 136
    .line 137
    iput v2, p0, Lo1/T;->j:I

    .line 138
    .line 139
    add-int/2addr v2, v0

    .line 140
    iput v2, v1, Lo1/J;->i:I

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_a
    iput v4, p0, Lo1/T;->j:I

    .line 144
    .line 145
    :cond_b
    :goto_4
    invoke-virtual {p0}, Lo1/T;->l()V

    .line 146
    .line 147
    .line 148
    return-void
.end method

.method public final v(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, v0, Lo1/J;->q:Lo1/O;

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lo1/O;->v(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lo1/T;->p0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Lm1/u;->v(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final w()I
    .locals 0

    .line 1
    iget p0, p0, Lo1/T;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public final w0(JFLoi/l;LY0/e;)V
    .locals 8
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
    iget-object v6, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v0, v6, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    iget-boolean v0, v0, Lo1/E;->t0:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const-string v0, "place is called on a deactivated node"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->a(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, Lo1/E$d;->LayingOut:Lo1/E$d;

    .line 15
    .line 16
    iput-object v0, v6, Lo1/J;->d:Lo1/E$d;

    .line 17
    .line 18
    iput-wide p1, p0, Lo1/T;->H:J

    .line 19
    .line 20
    iput p3, p0, Lo1/T;->Q:F

    .line 21
    .line 22
    iput-object p4, p0, Lo1/T;->L:Loi/l;

    .line 23
    .line 24
    iput-object p5, p0, Lo1/T;->M:LY0/e;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iput-boolean v0, p0, Lo1/T;->i0:Z

    .line 28
    .line 29
    iget-object v1, v6, Lo1/J;->a:Lo1/E;

    .line 30
    .line 31
    invoke-static {v1}, Lo1/I;->a(Lo1/E;)Lo1/q0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    iget-boolean v3, p0, Lo1/T;->Y:Z

    .line 36
    .line 37
    if-nez v3, :cond_1

    .line 38
    .line 39
    iget-boolean v3, p0, Lo1/T;->V:Z

    .line 40
    .line 41
    if-eqz v3, :cond_1

    .line 42
    .line 43
    invoke-virtual {v6}, Lo1/J;->a()Lo1/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iget-wide v1, v0, Lm1/y0;->e:J

    .line 48
    .line 49
    invoke-static {p1, p2, v1, v2}, LO1/j;->d(JJ)J

    .line 50
    .line 51
    .line 52
    move-result-wide v1

    .line 53
    move v3, p3

    .line 54
    move-object v4, p4

    .line 55
    move-object v5, p5

    .line 56
    invoke-virtual/range {v0 .. v5}, Lo1/d0;->R1(JFLoi/l;LY0/e;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lo1/T;->u0()V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    iget-object v7, p0, Lo1/T;->a0:Lo1/G;

    .line 64
    .line 65
    iput-boolean v0, v7, Lo1/a;->g:Z

    .line 66
    .line 67
    invoke-virtual {v6, v0}, Lo1/J;->f(Z)V

    .line 68
    .line 69
    .line 70
    iput-object p4, p0, Lo1/T;->j0:Loi/l;

    .line 71
    .line 72
    iput-wide p1, p0, Lo1/T;->l0:J

    .line 73
    .line 74
    iput p3, p0, Lo1/T;->m0:F

    .line 75
    .line 76
    iput-object p5, p0, Lo1/T;->k0:LY0/e;

    .line 77
    .line 78
    invoke-interface {v2}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    iget-object p2, p1, Lo1/A0;->f:Lo1/u0;

    .line 83
    .line 84
    iget-object p1, p1, Lo1/A0;->a:LM0/t;

    .line 85
    .line 86
    iget-object p3, p0, Lo1/T;->n0:Lo1/T$d;

    .line 87
    .line 88
    invoke-virtual {p1, v1, p2, p3}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 89
    .line 90
    .line 91
    :goto_0
    sget-object p1, Lo1/E$d;->Idle:Lo1/E$d;

    .line 92
    .line 93
    iput-object p1, v6, Lo1/J;->d:Lo1/E$d;

    .line 94
    .line 95
    invoke-virtual {v6}, Lo1/J;->a()Lo1/d0;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget-boolean p1, p1, Lo1/L;->l:Z

    .line 100
    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    iget-boolean p1, v6, Lo1/J;->k:Z

    .line 104
    .line 105
    if-nez p1, :cond_2

    .line 106
    .line 107
    iget-boolean p1, v6, Lo1/J;->j:Z

    .line 108
    .line 109
    if-eqz p1, :cond_3

    .line 110
    .line 111
    :cond_2
    invoke-virtual {p0}, Lo1/T;->requestLayout()V

    .line 112
    .line 113
    .line 114
    :cond_3
    const/4 p1, 0x1

    .line 115
    iput-boolean p1, p0, Lo1/T;->l:Z

    .line 116
    .line 117
    return-void
.end method

.method public final x(I)I
    .locals 2

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    iget-object p0, v0, Lo1/J;->q:Lo1/O;

    .line 12
    .line 13
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lo1/O;->x(I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lo1/T;->p0()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Lo1/J;->a()Lo1/d0;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1}, Lm1/u;->x(I)I

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    return p0
.end method

.method public final z(J)Lm1/y0;
    .locals 4

    .line 1
    iget-object v0, p0, Lo1/T;->f:Lo1/J;

    .line 2
    .line 3
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 4
    .line 5
    iget-object v2, v1, Lo1/E;->f0:Lo1/E$f;

    .line 6
    .line 7
    sget-object v3, Lo1/E$f;->NotUsed:Lo1/E$f;

    .line 8
    .line 9
    if-ne v2, v3, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Lo1/E;->o()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, v0, Lo1/J;->a:Lo1/E;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/google/android/gms/internal/measurement/j2;->e(Lo1/E;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object v1, v0, Lo1/J;->q:Lo1/O;

    .line 23
    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iput-object v3, v1, Lo1/O;->k:Lo1/E$f;

    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Lo1/O;->z(J)Lm1/y0;

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, v0, Lo1/J;->a:Lo1/E;

    .line 33
    .line 34
    invoke-virtual {v0}, Lo1/E;->H()Lo1/E;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_6

    .line 39
    .line 40
    iget-object v2, p0, Lo1/T;->x:Lo1/E$f;

    .line 41
    .line 42
    if-eq v2, v3, :cond_3

    .line 43
    .line 44
    iget-boolean v0, v0, Lo1/E;->h0:Z

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const-string v0, "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"

    .line 50
    .line 51
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_0
    iget-object v0, v1, Lo1/E;->j0:Lo1/J;

    .line 55
    .line 56
    iget-object v1, v0, Lo1/J;->d:Lo1/E$d;

    .line 57
    .line 58
    sget-object v2, Lo1/T$a;->a:[I

    .line 59
    .line 60
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    aget v1, v2, v1

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    if-eq v1, v2, :cond_5

    .line 68
    .line 69
    const/4 v2, 0x2

    .line 70
    if-ne v1, v2, :cond_4

    .line 71
    .line 72
    sget-object v0, Lo1/E$f;->InLayoutBlock:Lo1/E$f;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 76
    .line 77
    new-instance p1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string p2, "Measurable could be only measured from the parent\'s measure or layout block. Parents state is "

    .line 80
    .line 81
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object p2, v0, Lo1/J;->d:Lo1/E$d;

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    throw p0

    .line 97
    :cond_5
    sget-object v0, Lo1/E$f;->InMeasureBlock:Lo1/E$f;

    .line 98
    .line 99
    :goto_1
    iput-object v0, p0, Lo1/T;->x:Lo1/E$f;

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_6
    iput-object v3, p0, Lo1/T;->x:Lo1/E$f;

    .line 103
    .line 104
    :goto_2
    invoke-virtual {p0, p1, p2}, Lo1/T;->B0(J)Z

    .line 105
    .line 106
    .line 107
    return-object p0
.end method

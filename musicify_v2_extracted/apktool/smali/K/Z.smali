.class public final LK/Z;
.super LK/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK/Z$a;
    }
.end annotation


# instance fields
.field public o0:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public p0:Z

.field public final q0:LF/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/E<",
            "LNj/r0;",
            ">;"
        }
    .end annotation
.end field

.field public final r0:LF/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/E<",
            "LK/Z$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Loi/a;Loi/a;ZLQ/k;LK/I0;ZZ)V
    .locals 8

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v7, p1

    move-object v1, p4

    move-object v2, p5

    move v3, p6

    move v4, p7

    .line 1
    invoke-direct/range {v0 .. v7}, LK/c;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 2
    iput-object p2, v0, LK/Z;->o0:Loi/a;

    .line 3
    iput-boolean p3, v0, LK/Z;->p0:Z

    .line 4
    sget p0, LF/r;->a:I

    .line 5
    new-instance p0, LF/E;

    const/4 p1, 0x6

    .line 6
    invoke-direct {p0, p1}, LF/E;-><init>(I)V

    .line 7
    iput-object p0, v0, LK/Z;->q0:LF/E;

    .line 8
    new-instance p0, LF/E;

    .line 9
    invoke-direct {p0, p1}, LF/E;-><init>(I)V

    .line 10
    iput-object p0, v0, LK/Z;->r0:LF/E;

    return-void
.end method


# virtual methods
.method public final C2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LK/Z;->G2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final D2(Landroid/view/KeyEvent;)Z
    .locals 6

    .line 1
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, LK/Z;->o0:Loi/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, LK/Z;->q0:LF/E;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, LF/q;->b(J)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v4, LK/Z$b;

    .line 23
    .line 24
    invoke-direct {v4, p0, v2}, LK/Z$b;-><init>(LK/Z;Lkotlin/coroutines/Continuation;)V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x3

    .line 28
    invoke-static {v3, v2, v2, v4, v5}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-virtual {p1, v0, v1, v2}, LF/E;->g(JLjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    :goto_0
    iget-object p0, p0, LK/Z;->r0:LF/E;

    .line 39
    .line 40
    invoke-virtual {p0, v0, v1}, LF/q;->b(J)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, LK/Z$a;

    .line 45
    .line 46
    if-nez p0, :cond_1

    .line 47
    .line 48
    return p1

    .line 49
    :cond_1
    const/4 p0, 0x0

    .line 50
    throw p0
.end method

.method public final E2(Landroid/view/KeyEvent;)V
    .locals 5

    .line 1
    invoke-static {p1}, Lg1/c;->i(Landroid/view/KeyEvent;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object p1, p0, LK/Z;->q0:LF/E;

    .line 6
    .line 7
    invoke-virtual {p1, v0, v1}, LF/q;->b(J)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, LF/q;->b(J)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    check-cast v2, LNj/r0;

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v2}, LNj/r0;->isActive()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-interface {v2, v4}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v3, 0x1

    .line 34
    :cond_1
    :goto_0
    invoke-virtual {p1, v0, v1}, LF/E;->f(J)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_2
    if-nez v3, :cond_3

    .line 38
    .line 39
    iget-object p0, p0, LK/c;->Y:Loi/a;

    .line 40
    .line 41
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    :cond_3
    return-void
.end method

.method public final G2()V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LK/Z;->q0:LF/E;

    .line 4
    .line 5
    iget-object v2, v1, LF/q;->c:[Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v1, LF/q;->a:[J

    .line 8
    .line 9
    array-length v4, v3

    .line 10
    add-int/lit8 v4, v4, -0x2

    .line 11
    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v10, 0x7

    .line 14
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    const/16 v13, 0x8

    .line 20
    .line 21
    const/4 v14, 0x0

    .line 22
    if-ltz v4, :cond_3

    .line 23
    .line 24
    move v15, v14

    .line 25
    const-wide/16 v16, 0x80

    .line 26
    .line 27
    :goto_0
    aget-wide v6, v3, v15

    .line 28
    .line 29
    const-wide/16 v18, 0xff

    .line 30
    .line 31
    not-long v8, v6

    .line 32
    shl-long/2addr v8, v10

    .line 33
    and-long/2addr v8, v6

    .line 34
    and-long/2addr v8, v11

    .line 35
    cmp-long v8, v8, v11

    .line 36
    .line 37
    if-eqz v8, :cond_2

    .line 38
    .line 39
    sub-int v8, v15, v4

    .line 40
    .line 41
    not-int v8, v8

    .line 42
    ushr-int/lit8 v8, v8, 0x1f

    .line 43
    .line 44
    rsub-int/lit8 v8, v8, 0x8

    .line 45
    .line 46
    move v9, v14

    .line 47
    :goto_1
    if-ge v9, v8, :cond_1

    .line 48
    .line 49
    and-long v20, v6, v18

    .line 50
    .line 51
    cmp-long v20, v20, v16

    .line 52
    .line 53
    if-gez v20, :cond_0

    .line 54
    .line 55
    shl-int/lit8 v20, v15, 0x3

    .line 56
    .line 57
    add-int v20, v20, v9

    .line 58
    .line 59
    aget-object v20, v2, v20

    .line 60
    .line 61
    move/from16 v21, v10

    .line 62
    .line 63
    move-object/from16 v10, v20

    .line 64
    .line 65
    check-cast v10, LNj/r0;

    .line 66
    .line 67
    invoke-interface {v10, v5}, LNj/r0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_0
    move/from16 v21, v10

    .line 72
    .line 73
    :goto_2
    shr-long/2addr v6, v13

    .line 74
    add-int/lit8 v9, v9, 0x1

    .line 75
    .line 76
    move/from16 v10, v21

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    move/from16 v21, v10

    .line 80
    .line 81
    if-ne v8, v13, :cond_4

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_2
    move/from16 v21, v10

    .line 85
    .line 86
    :goto_3
    if-eq v15, v4, :cond_4

    .line 87
    .line 88
    add-int/lit8 v15, v15, 0x1

    .line 89
    .line 90
    move/from16 v10, v21

    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_3
    move/from16 v21, v10

    .line 94
    .line 95
    const-wide/16 v16, 0x80

    .line 96
    .line 97
    const-wide/16 v18, 0xff

    .line 98
    .line 99
    :cond_4
    invoke-virtual {v1}, LF/E;->c()V

    .line 100
    .line 101
    .line 102
    iget-object v0, v0, LK/Z;->r0:LF/E;

    .line 103
    .line 104
    iget-object v1, v0, LF/q;->c:[Ljava/lang/Object;

    .line 105
    .line 106
    iget-object v2, v0, LF/q;->a:[J

    .line 107
    .line 108
    array-length v3, v2

    .line 109
    add-int/lit8 v3, v3, -0x2

    .line 110
    .line 111
    if-ltz v3, :cond_8

    .line 112
    .line 113
    move v4, v14

    .line 114
    :goto_4
    aget-wide v5, v2, v4

    .line 115
    .line 116
    not-long v7, v5

    .line 117
    shl-long v7, v7, v21

    .line 118
    .line 119
    and-long/2addr v7, v5

    .line 120
    and-long/2addr v7, v11

    .line 121
    cmp-long v7, v7, v11

    .line 122
    .line 123
    if-eqz v7, :cond_7

    .line 124
    .line 125
    sub-int v7, v4, v3

    .line 126
    .line 127
    not-int v7, v7

    .line 128
    ushr-int/lit8 v7, v7, 0x1f

    .line 129
    .line 130
    rsub-int/lit8 v7, v7, 0x8

    .line 131
    .line 132
    move v8, v14

    .line 133
    :goto_5
    if-ge v8, v7, :cond_6

    .line 134
    .line 135
    and-long v9, v5, v18

    .line 136
    .line 137
    cmp-long v9, v9, v16

    .line 138
    .line 139
    if-ltz v9, :cond_5

    .line 140
    .line 141
    shr-long/2addr v5, v13

    .line 142
    add-int/lit8 v8, v8, 0x1

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_5
    shl-int/lit8 v0, v4, 0x3

    .line 146
    .line 147
    add-int/2addr v0, v8

    .line 148
    aget-object v0, v1, v0

    .line 149
    .line 150
    check-cast v0, LK/Z$a;

    .line 151
    .line 152
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    const/4 v0, 0x0

    .line 156
    throw v0

    .line 157
    :cond_6
    if-ne v7, v13, :cond_8

    .line 158
    .line 159
    :cond_7
    if-eq v4, v3, :cond_8

    .line 160
    .line 161
    add-int/lit8 v4, v4, 0x1

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_8
    invoke-virtual {v0}, LF/E;->c()V

    .line 165
    .line 166
    .line 167
    return-void
.end method

.method public final l2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LK/Z;->G2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final u2(Lw1/L;)V
    .locals 3

    .line 1
    iget-object v0, p0, LK/Z;->o0:Loi/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LFj/m;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p0, v1}, LFj/m;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lw1/H;->a:[Lvi/l;

    .line 12
    .line 13
    sget-object p0, Lw1/p;->c:Lw1/K;

    .line 14
    .line 15
    new-instance v1, Lw1/a;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v2, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 19
    .line 20
    .line 21
    invoke-interface {p1, p0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final v2()Li1/T;
    .locals 1

    .line 1
    new-instance v0, LK/c0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LK/c0;-><init>(LK/Z;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Li1/M;->a(Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Li1/T;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

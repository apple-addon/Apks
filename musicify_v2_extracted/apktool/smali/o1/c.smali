.class public final Lo1/c;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B;
.implements Lo1/r;
.implements Lo1/G0;
.implements Lo1/D0;
.implements Ln1/f;
.implements Lo1/B0;
.implements Lo1/A;
.implements Lo1/t;
.implements LT0/j;
.implements LT0/z;
.implements LT0/E;
.implements Lo1/r0;
.implements LS0/b;


# instance fields
.field public L:LO0/i$b;

.field public M:Z

.field public Q:Ln1/a;

.field public T:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ln1/c<",
            "*>;>;"
        }
    .end annotation
.end field

.field public U:Lm1/A;


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v0, v0, Lo1/c;->L:LO0/i$b;

    .line 6
    .line 7
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"

    .line 8
    .line 9
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Lw1/u;

    .line 13
    .line 14
    invoke-interface {v0}, Lw1/u;->u()Lw1/q;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast v1, Lw1/q;

    .line 24
    .line 25
    iget-boolean v2, v0, Lw1/q;->c:Z

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    iput-boolean v3, v1, Lw1/q;->c:Z

    .line 31
    .line 32
    :cond_0
    iget-boolean v2, v0, Lw1/q;->d:Z

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iput-boolean v3, v1, Lw1/q;->d:Z

    .line 37
    .line 38
    :cond_1
    iget-object v0, v0, Lw1/q;->a:LF/K;

    .line 39
    .line 40
    iget-object v2, v0, LF/V;->b:[Ljava/lang/Object;

    .line 41
    .line 42
    iget-object v3, v0, LF/V;->c:[Ljava/lang/Object;

    .line 43
    .line 44
    iget-object v0, v0, LF/V;->a:[J

    .line 45
    .line 46
    array-length v4, v0

    .line 47
    add-int/lit8 v4, v4, -0x2

    .line 48
    .line 49
    if-ltz v4, :cond_8

    .line 50
    .line 51
    const/4 v6, 0x0

    .line 52
    :goto_0
    aget-wide v7, v0, v6

    .line 53
    .line 54
    not-long v9, v7

    .line 55
    const/4 v11, 0x7

    .line 56
    shl-long/2addr v9, v11

    .line 57
    and-long/2addr v9, v7

    .line 58
    const-wide v11, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    and-long/2addr v9, v11

    .line 64
    cmp-long v9, v9, v11

    .line 65
    .line 66
    if-eqz v9, :cond_7

    .line 67
    .line 68
    sub-int v9, v6, v4

    .line 69
    .line 70
    not-int v9, v9

    .line 71
    ushr-int/lit8 v9, v9, 0x1f

    .line 72
    .line 73
    const/16 v10, 0x8

    .line 74
    .line 75
    rsub-int/lit8 v9, v9, 0x8

    .line 76
    .line 77
    const/4 v11, 0x0

    .line 78
    :goto_1
    if-ge v11, v9, :cond_6

    .line 79
    .line 80
    const-wide/16 v12, 0xff

    .line 81
    .line 82
    and-long/2addr v12, v7

    .line 83
    const-wide/16 v14, 0x80

    .line 84
    .line 85
    cmp-long v12, v12, v14

    .line 86
    .line 87
    if-gez v12, :cond_5

    .line 88
    .line 89
    shl-int/lit8 v12, v6, 0x3

    .line 90
    .line 91
    add-int/2addr v12, v11

    .line 92
    aget-object v13, v2, v12

    .line 93
    .line 94
    aget-object v12, v3, v12

    .line 95
    .line 96
    check-cast v13, Lw1/K;

    .line 97
    .line 98
    iget-object v14, v1, Lw1/q;->a:LF/K;

    .line 99
    .line 100
    invoke-virtual {v14, v13}, LF/V;->a(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    if-nez v15, :cond_2

    .line 105
    .line 106
    invoke-virtual {v14, v13, v12}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_2
    instance-of v15, v12, Lw1/a;

    .line 111
    .line 112
    if-eqz v15, :cond_5

    .line 113
    .line 114
    invoke-virtual {v14, v13}, LF/V;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v15

    .line 118
    const-string v5, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"

    .line 119
    .line 120
    invoke-static {v15, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    check-cast v15, Lw1/a;

    .line 124
    .line 125
    new-instance v5, Lw1/a;

    .line 126
    .line 127
    move/from16 p1, v10

    .line 128
    .line 129
    iget-object v10, v15, Lw1/a;->a:Ljava/lang/String;

    .line 130
    .line 131
    if-nez v10, :cond_3

    .line 132
    .line 133
    move-object v10, v12

    .line 134
    check-cast v10, Lw1/a;

    .line 135
    .line 136
    iget-object v10, v10, Lw1/a;->a:Ljava/lang/String;

    .line 137
    .line 138
    :cond_3
    iget-object v15, v15, Lw1/a;->b:Lai/f;

    .line 139
    .line 140
    if-nez v15, :cond_4

    .line 141
    .line 142
    check-cast v12, Lw1/a;

    .line 143
    .line 144
    iget-object v15, v12, Lw1/a;->b:Lai/f;

    .line 145
    .line 146
    :cond_4
    invoke-direct {v5, v10, v15}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v14, v13, v5}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_5
    :goto_2
    move/from16 p1, v10

    .line 154
    .line 155
    :goto_3
    shr-long v7, v7, p1

    .line 156
    .line 157
    add-int/lit8 v11, v11, 0x1

    .line 158
    .line 159
    move/from16 v10, p1

    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_6
    move v5, v10

    .line 163
    if-ne v9, v5, :cond_8

    .line 164
    .line 165
    :cond_7
    if-eq v6, v4, :cond_8

    .line 166
    .line 167
    add-int/lit8 v6, v6, 0x1

    .line 168
    .line 169
    goto :goto_0

    .line 170
    :cond_8
    return-void
.end method

.method public final K1(Ln1/h;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lo1/c;->T:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 7
    .line 8
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "visitAncestors called on an unattached node"

    .line 13
    .line 14
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 18
    .line 19
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 20
    .line 21
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    :goto_0
    if-eqz p0, :cond_b

    .line 26
    .line 27
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 28
    .line 29
    iget-object v1, v1, Lo1/b0;->f:LO0/i$c;

    .line 30
    .line 31
    iget v1, v1, LO0/i$c;->d:I

    .line 32
    .line 33
    and-int/lit8 v1, v1, 0x20

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    if-eqz v1, :cond_9

    .line 37
    .line 38
    :goto_1
    if-eqz v0, :cond_9

    .line 39
    .line 40
    iget v1, v0, LO0/i$c;->c:I

    .line 41
    .line 42
    and-int/lit8 v1, v1, 0x20

    .line 43
    .line 44
    if-eqz v1, :cond_8

    .line 45
    .line 46
    move-object v1, v0

    .line 47
    move-object v3, v2

    .line 48
    :goto_2
    if-eqz v1, :cond_8

    .line 49
    .line 50
    instance-of v4, v1, Ln1/f;

    .line 51
    .line 52
    if-eqz v4, :cond_1

    .line 53
    .line 54
    check-cast v1, Ln1/f;

    .line 55
    .line 56
    invoke-interface {v1}, Ln1/f;->e0()Lde/f;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-virtual {v4, p1}, Lde/f;->H0(Ln1/c;)Z

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-eqz v4, :cond_7

    .line 65
    .line 66
    invoke-interface {v1}, Ln1/f;->e0()Lde/f;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-virtual {p0, p1}, Lde/f;->O0(Ln1/h;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_1
    iget v4, v1, LO0/i$c;->c:I

    .line 76
    .line 77
    and-int/lit8 v4, v4, 0x20

    .line 78
    .line 79
    if-eqz v4, :cond_7

    .line 80
    .line 81
    instance-of v4, v1, Lo1/m;

    .line 82
    .line 83
    if-eqz v4, :cond_7

    .line 84
    .line 85
    move-object v4, v1

    .line 86
    check-cast v4, Lo1/m;

    .line 87
    .line 88
    iget-object v4, v4, Lo1/m;->M:LO0/i$c;

    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    move v6, v5

    .line 92
    :goto_3
    const/4 v7, 0x1

    .line 93
    if-eqz v4, :cond_6

    .line 94
    .line 95
    iget v8, v4, LO0/i$c;->c:I

    .line 96
    .line 97
    and-int/lit8 v8, v8, 0x20

    .line 98
    .line 99
    if-eqz v8, :cond_5

    .line 100
    .line 101
    add-int/lit8 v6, v6, 0x1

    .line 102
    .line 103
    if-ne v6, v7, :cond_2

    .line 104
    .line 105
    move-object v1, v4

    .line 106
    goto :goto_4

    .line 107
    :cond_2
    if-nez v3, :cond_3

    .line 108
    .line 109
    new-instance v3, LB0/c;

    .line 110
    .line 111
    const/16 v7, 0x10

    .line 112
    .line 113
    new-array v7, v7, [LO0/i$c;

    .line 114
    .line 115
    invoke-direct {v3, v5, v7}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_3
    if-eqz v1, :cond_4

    .line 119
    .line 120
    invoke-virtual {v3, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    move-object v1, v2

    .line 124
    :cond_4
    invoke-virtual {v3, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_5
    :goto_4
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_6
    if-ne v6, v7, :cond_7

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_7
    invoke-static {v3}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    goto :goto_2

    .line 138
    :cond_8
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_9
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 142
    .line 143
    .line 144
    move-result-object p0

    .line 145
    if-eqz p0, :cond_a

    .line 146
    .line 147
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 148
    .line 149
    if-eqz v0, :cond_a

    .line 150
    .line 151
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 152
    .line 153
    goto/16 :goto_0

    .line 154
    .line 155
    :cond_a
    move-object v0, v2

    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :cond_b
    iget-object p0, p1, Ln1/c;->a:Loi/a;

    .line 159
    .line 160
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0
.end method

.method public final R1()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Li1/C;

    .line 9
    .line 10
    invoke-interface {p0}, Li1/C;->p1()Li1/F$b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final X()V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Li1/C;

    .line 9
    .line 10
    invoke-interface {p0}, Li1/C;->p1()Li1/F$b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final Z0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    return p0
.end method

.method public final c()J
    .locals 2

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-wide v0, p0, Lm1/y0;->c:J

    .line 8
    .line 9
    invoke-static {v0, v1}, LO1/m;->c(J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final d(LT0/H;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    instance-of v0, p0, LT0/i;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "onFocusEvent called on wrong node"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    check-cast p0, LT0/i;

    .line 13
    .line 14
    invoke-interface {p0, p1}, LT0/i;->d(LT0/H;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final e0()Lde/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/c;->Q:Ln1/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    sget-object p0, Ln1/b;->b:Ln1/b;

    .line 7
    .line 8
    return-object p0
.end method

.method public final f(J)V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    instance-of v0, p0, Lm1/q0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lm1/q0;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, Lm1/q0;->f(J)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final getDensity()LO1/c;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->b0:LO1/c;

    .line 6
    .line 7
    return-object p0
.end method

.method public final getLayoutDirection()LO1/n;
    .locals 0

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->c0:LO1/n;

    .line 6
    .line 7
    return-object p0
.end method

.method public final h(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/M;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2, p3}, Lm1/M;->h(Lo1/L;Lm1/u;I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    move-object v1, v0

    .line 9
    check-cast v1, LS0/k;

    .line 10
    .line 11
    iget-boolean v2, p0, Lo1/c;->M:Z

    .line 12
    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    instance-of v0, v0, LS0/j;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, Lo1/c;->L:LO0/i$b;

    .line 20
    .line 21
    instance-of v2, v0, LS0/j;

    .line 22
    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v2}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    sget-object v3, Lo1/e;->a:Lo1/e$b;

    .line 34
    .line 35
    new-instance v4, Lo1/d;

    .line 36
    .line 37
    invoke-direct {v4, v0, p0}, Lo1/d;-><init>(LO0/i$b;Lo1/c;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, v2, Lo1/A0;->a:LM0/t;

    .line 41
    .line 42
    invoke-virtual {v0, p0, v3, v4}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    iput-boolean v0, p0, Lo1/c;->M:Z

    .line 47
    .line 48
    :cond_1
    invoke-interface {v1, p1}, LS0/k;->i(Lo1/H;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final j(Lm1/A;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lo1/c;->U:Lm1/A;

    .line 2
    .line 3
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 4
    .line 5
    instance-of v0, p0, Lm1/p0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lm1/p0;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lm1/p0;->j(Lm1/A;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final j2()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lo1/c;->r2(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final k(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/M;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2, p3}, Lm1/M;->k(Lo1/L;Lm1/u;I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final k2()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lo1/c;->s2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/m0;

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lm1/m0;->m(Lo1/d0;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final m1()V
    .locals 10

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Li1/C;

    .line 9
    .line 10
    invoke-interface {p0}, Li1/C;->p1()Li1/F$b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object v0, p0, Li1/F$b;->b:Li1/F$a;

    .line 15
    .line 16
    sget-object v1, Li1/F$a;->Dispatching:Li1/F$a;

    .line 17
    .line 18
    if-ne v0, v1, :cond_0

    .line 19
    .line 20
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v2

    .line 24
    new-instance v0, Li1/G;

    .line 25
    .line 26
    iget-object v1, p0, Li1/F$b;->d:Li1/F;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Li1/G;-><init>(Li1/F;)V

    .line 29
    .line 30
    .line 31
    const/4 v6, 0x3

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    move-wide v4, v2

    .line 36
    invoke-static/range {v2 .. v9}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v2, v3}, Landroid/view/MotionEvent;->setSource(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Li1/G;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Landroid/view/MotionEvent;->recycle()V

    .line 48
    .line 49
    .line 50
    sget-object v0, Li1/F$a;->Unknown:Li1/F$a;

    .line 51
    .line 52
    iput-object v0, p0, Li1/F$b;->b:Li1/F$a;

    .line 53
    .line 54
    iput-boolean v3, v1, Li1/F;->c:Z

    .line 55
    .line 56
    const/4 v0, 0x0

    .line 57
    iput-object v0, p0, Li1/F$b;->c:Li1/o;

    .line 58
    .line 59
    :cond_0
    return-void
.end method

.method public final n(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/M;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2, p3}, Lm1/M;->n(Lo1/L;Lm1/u;I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final o(Lm1/d0;Lm1/Z;J)Lm1/b0;
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/M;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2, p3, p4}, Lm1/M;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final o1()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/c;->M:Z

    .line 3
    .line 4
    invoke-static {p0}, Lo1/s;->a(Lo1/r;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final p()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    instance-of v0, v0, Li1/C;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lo1/c;->m1()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final p0(Li1/o;Li1/p;J)V
    .locals 9

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string p3, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"

    .line 4
    .line 5
    invoke-static {p0, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Li1/C;

    .line 9
    .line 10
    invoke-interface {p0}, Li1/C;->p1()Li1/F$b;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    iget-object p3, p1, Li1/o;->a:Ljava/lang/Object;

    .line 18
    .line 19
    move-object p4, p3

    .line 20
    check-cast p4, Ljava/util/Collection;

    .line 21
    .line 22
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x0

    .line 27
    move v2, v1

    .line 28
    :goto_0
    const/4 v3, 0x1

    .line 29
    if-ge v2, v0, :cond_1

    .line 30
    .line 31
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Li1/x;

    .line 36
    .line 37
    invoke-static {v4}, LOc/c;->e(Li1/x;)Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-nez v5, :cond_0

    .line 42
    .line 43
    invoke-static {v4}, LOc/c;->g(Li1/x;)Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-nez v4, :cond_0

    .line 48
    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move v0, v1

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move v0, v3

    .line 55
    :goto_1
    if-eqz v0, :cond_4

    .line 56
    .line 57
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    move v4, v1

    .line 62
    :goto_2
    if-ge v4, v2, :cond_3

    .line 63
    .line 64
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    check-cast v5, Li1/x;

    .line 69
    .line 70
    invoke-virtual {v5}, Li1/x;->b()Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move v2, v3

    .line 81
    goto :goto_4

    .line 82
    :cond_4
    :goto_3
    move v2, v1

    .line 83
    :goto_4
    iget-object v4, p0, Li1/F$b;->d:Li1/F;

    .line 84
    .line 85
    iget-boolean v5, v4, Li1/F;->c:Z

    .line 86
    .line 87
    if-nez v5, :cond_8

    .line 88
    .line 89
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 90
    .line 91
    .line 92
    move-result v5

    .line 93
    move v6, v1

    .line 94
    :goto_5
    if-ge v6, v5, :cond_6

    .line 95
    .line 96
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Li1/x;

    .line 101
    .line 102
    invoke-static {v7}, LOc/c;->e(Li1/x;)Z

    .line 103
    .line 104
    .line 105
    move-result v8

    .line 106
    if-nez v8, :cond_8

    .line 107
    .line 108
    invoke-static {v7}, LOc/c;->g(Li1/x;)Z

    .line 109
    .line 110
    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_5

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_6
    if-eqz v2, :cond_7

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_7
    move v2, v1

    .line 122
    goto :goto_7

    .line 123
    :cond_8
    :goto_6
    move v2, v3

    .line 124
    :goto_7
    iget-object v5, p0, Li1/F$b;->b:Li1/F$a;

    .line 125
    .line 126
    sget-object v6, Li1/F$a;->NotDispatching:Li1/F$a;

    .line 127
    .line 128
    if-eq v5, v6, :cond_d

    .line 129
    .line 130
    sget-object v5, Li1/p;->Initial:Li1/p;

    .line 131
    .line 132
    if-ne p2, v5, :cond_b

    .line 133
    .line 134
    if-eqz v2, :cond_b

    .line 135
    .line 136
    iput-object p1, p0, Li1/F$b;->c:Li1/o;

    .line 137
    .line 138
    if-eqz v0, :cond_a

    .line 139
    .line 140
    iget-boolean v5, v4, Li1/F;->c:Z

    .line 141
    .line 142
    if-eqz v5, :cond_9

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_9
    move v5, v1

    .line 146
    goto :goto_9

    .line 147
    :cond_a
    :goto_8
    move v5, v3

    .line 148
    :goto_9
    invoke-virtual {p0, p1, v5}, Li1/F$b;->C(Li1/o;Z)V

    .line 149
    .line 150
    .line 151
    :cond_b
    sget-object v5, Li1/p;->Main:Li1/p;

    .line 152
    .line 153
    if-ne p2, v5, :cond_c

    .line 154
    .line 155
    if-eqz v0, :cond_c

    .line 156
    .line 157
    iget-object v5, p0, Li1/F$b;->c:Li1/o;

    .line 158
    .line 159
    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_c

    .line 164
    .line 165
    iget-boolean v5, v4, Li1/F;->c:Z

    .line 166
    .line 167
    if-eqz v5, :cond_c

    .line 168
    .line 169
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    move v6, v1

    .line 174
    :goto_a
    if-ge v6, v5, :cond_c

    .line 175
    .line 176
    invoke-interface {p3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 177
    .line 178
    .line 179
    move-result-object v7

    .line 180
    check-cast v7, Li1/x;

    .line 181
    .line 182
    invoke-virtual {v7}, Li1/x;->a()V

    .line 183
    .line 184
    .line 185
    add-int/lit8 v6, v6, 0x1

    .line 186
    .line 187
    goto :goto_a

    .line 188
    :cond_c
    sget-object v5, Li1/p;->Final:Li1/p;

    .line 189
    .line 190
    if-ne p2, v5, :cond_d

    .line 191
    .line 192
    if-nez v2, :cond_d

    .line 193
    .line 194
    iget-object v2, p0, Li1/F$b;->c:Li1/o;

    .line 195
    .line 196
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-nez v2, :cond_d

    .line 201
    .line 202
    invoke-virtual {p0, p1, v3}, Li1/F$b;->C(Li1/o;Z)V

    .line 203
    .line 204
    .line 205
    :cond_d
    sget-object v2, Li1/p;->Final:Li1/p;

    .line 206
    .line 207
    if-ne p2, v2, :cond_12

    .line 208
    .line 209
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 210
    .line 211
    .line 212
    move-result p2

    .line 213
    move v2, v1

    .line 214
    :goto_b
    if-ge v2, p2, :cond_f

    .line 215
    .line 216
    invoke-interface {p3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, Li1/x;

    .line 221
    .line 222
    invoke-static {v3}, LOc/c;->g(Li1/x;)Z

    .line 223
    .line 224
    .line 225
    move-result v3

    .line 226
    if-nez v3, :cond_e

    .line 227
    .line 228
    goto :goto_c

    .line 229
    :cond_e
    add-int/lit8 v2, v2, 0x1

    .line 230
    .line 231
    goto :goto_b

    .line 232
    :cond_f
    sget-object p2, Li1/F$a;->Unknown:Li1/F$a;

    .line 233
    .line 234
    iput-object p2, p0, Li1/F$b;->b:Li1/F$a;

    .line 235
    .line 236
    iput-boolean v1, v4, Li1/F;->c:Z

    .line 237
    .line 238
    const/4 p2, 0x0

    .line 239
    iput-object p2, p0, Li1/F$b;->c:Li1/o;

    .line 240
    .line 241
    :goto_c
    iget-object p2, p0, Li1/F$b;->c:Li1/o;

    .line 242
    .line 243
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 244
    .line 245
    .line 246
    move-result p2

    .line 247
    if-eqz p2, :cond_12

    .line 248
    .line 249
    if-eqz v0, :cond_12

    .line 250
    .line 251
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 252
    .line 253
    .line 254
    move-result p2

    .line 255
    move v0, v1

    .line 256
    :goto_d
    if-ge v0, p2, :cond_11

    .line 257
    .line 258
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v2

    .line 262
    check-cast v2, Li1/x;

    .line 263
    .line 264
    invoke-virtual {v2}, Li1/x;->b()Z

    .line 265
    .line 266
    .line 267
    move-result v2

    .line 268
    if-eqz v2, :cond_10

    .line 269
    .line 270
    iget-boolean p2, v4, Li1/F;->c:Z

    .line 271
    .line 272
    if-nez p2, :cond_11

    .line 273
    .line 274
    invoke-virtual {p0, p1}, Li1/F$b;->F(Li1/o;)V

    .line 275
    .line 276
    .line 277
    return-void

    .line 278
    :cond_10
    add-int/lit8 v0, v0, 0x1

    .line 279
    .line 280
    goto :goto_d

    .line 281
    :cond_11
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 282
    .line 283
    .line 284
    move-result p0

    .line 285
    :goto_e
    if-ge v1, p0, :cond_12

    .line 286
    .line 287
    invoke-interface {p3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    check-cast p1, Li1/x;

    .line 292
    .line 293
    invoke-virtual {p1}, Li1/x;->a()V

    .line 294
    .line 295
    .line 296
    add-int/lit8 v1, v1, 0x1

    .line 297
    .line 298
    goto :goto_e

    .line 299
    :cond_12
    return-void
.end method

.method public final q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/v0;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2}, Lm1/v0;->q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final r2(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "initializeModifier called on unattached node"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lo1/c;->L:LO0/i$b;

    .line 11
    .line 12
    iget v1, p0, LO0/i$c;->c:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x20

    .line 15
    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    instance-of v1, v0, Ln1/d;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    new-instance v1, Lo1/c$a;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lo1/c$a;-><init>(Lo1/c;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Landroidx/compose/ui/platform/a;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Landroidx/compose/ui/platform/a;->I(Loi/a;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    instance-of v1, v0, Ln1/g;

    .line 37
    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    move-object v1, v0

    .line 41
    check-cast v1, Ln1/g;

    .line 42
    .line 43
    iget-object v2, p0, Lo1/c;->Q:Ln1/a;

    .line 44
    .line 45
    if-eqz v2, :cond_2

    .line 46
    .line 47
    invoke-interface {v1}, Ln1/g;->getKey()Ln1/h;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    invoke-virtual {v2, v3}, Ln1/a;->H0(Ln1/c;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    iput-object v1, v2, Ln1/a;->b:Ln1/g;

    .line 58
    .line 59
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-interface {v2}, Lo1/q0;->getModifierLocalManager()Ln1/e;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-interface {v1}, Ln1/g;->getKey()Ln1/h;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    iget-object v3, v2, Ln1/e;->b:LB0/c;

    .line 72
    .line 73
    invoke-virtual {v3, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v3, v2, Ln1/e;->c:LB0/c;

    .line 77
    .line 78
    invoke-virtual {v3, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Ln1/e;->a()V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    new-instance v2, Ln1/a;

    .line 86
    .line 87
    const/16 v3, 0x16

    .line 88
    .line 89
    invoke-direct {v2, v3}, Lde/f;-><init>(I)V

    .line 90
    .line 91
    .line 92
    iput-object v1, v2, Ln1/a;->b:Ln1/g;

    .line 93
    .line 94
    iput-object v2, p0, Lo1/c;->Q:Ln1/a;

    .line 95
    .line 96
    invoke-static {p0}, Lo1/e;->a(Lo1/c;)Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-eqz v2, :cond_3

    .line 101
    .line 102
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-interface {v2}, Lo1/q0;->getModifierLocalManager()Ln1/e;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-interface {v1}, Ln1/g;->getKey()Ln1/h;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    iget-object v3, v2, Ln1/e;->b:LB0/c;

    .line 115
    .line 116
    invoke-virtual {v3, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object v3, v2, Ln1/e;->c:LB0/c;

    .line 120
    .line 121
    invoke-virtual {v3, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v2}, Ln1/e;->a()V

    .line 125
    .line 126
    .line 127
    :cond_3
    :goto_0
    iget v1, p0, LO0/i$c;->c:I

    .line 128
    .line 129
    and-int/lit8 v1, v1, 0x4

    .line 130
    .line 131
    const/4 v2, 0x2

    .line 132
    if-eqz v1, :cond_5

    .line 133
    .line 134
    instance-of v1, v0, LS0/j;

    .line 135
    .line 136
    if-eqz v1, :cond_4

    .line 137
    .line 138
    const/4 v1, 0x1

    .line 139
    iput-boolean v1, p0, Lo1/c;->M:Z

    .line 140
    .line 141
    :cond_4
    if-nez p1, :cond_5

    .line 142
    .line 143
    invoke-static {p0, v2}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1}, Lo1/d0;->C1()V

    .line 148
    .line 149
    .line 150
    :cond_5
    iget v1, p0, LO0/i$c;->c:I

    .line 151
    .line 152
    and-int/2addr v1, v2

    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    invoke-static {p0}, Lo1/e;->a(Lo1/c;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_6

    .line 160
    .line 161
    iget-object v1, p0, LO0/i$c;->h:Lo1/d0;

    .line 162
    .line 163
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    move-object v3, v1

    .line 167
    check-cast v3, Lo1/C;

    .line 168
    .line 169
    invoke-virtual {v3, p0}, Lo1/C;->k2(Lo1/B;)V

    .line 170
    .line 171
    .line 172
    iget-object v1, v1, Lo1/d0;->q0:Lo1/p0;

    .line 173
    .line 174
    if-eqz v1, :cond_6

    .line 175
    .line 176
    invoke-interface {v1}, Lo1/p0;->invalidate()V

    .line 177
    .line 178
    .line 179
    :cond_6
    if-nez p1, :cond_7

    .line 180
    .line 181
    invoke-static {p0, v2}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Lo1/d0;->C1()V

    .line 186
    .line 187
    .line 188
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-virtual {p1}, Lo1/E;->P()V

    .line 193
    .line 194
    .line 195
    :cond_7
    instance-of p1, v0, Lm1/D0;

    .line 196
    .line 197
    if-eqz p1, :cond_8

    .line 198
    .line 199
    move-object p1, v0

    .line 200
    check-cast p1, Lm1/D0;

    .line 201
    .line 202
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 203
    .line 204
    .line 205
    move-result-object v1

    .line 206
    invoke-interface {p1, v1}, Lm1/D0;->c0(Lo1/E;)V

    .line 207
    .line 208
    .line 209
    :cond_8
    iget p1, p0, LO0/i$c;->c:I

    .line 210
    .line 211
    and-int/lit16 p1, p1, 0x80

    .line 212
    .line 213
    if-eqz p1, :cond_9

    .line 214
    .line 215
    instance-of p1, v0, Lm1/q0;

    .line 216
    .line 217
    if-eqz p1, :cond_9

    .line 218
    .line 219
    invoke-static {p0}, Lo1/e;->a(Lo1/c;)Z

    .line 220
    .line 221
    .line 222
    move-result p1

    .line 223
    if-eqz p1, :cond_9

    .line 224
    .line 225
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-virtual {p1}, Lo1/E;->P()V

    .line 230
    .line 231
    .line 232
    :cond_9
    iget p1, p0, LO0/i$c;->c:I

    .line 233
    .line 234
    const/high16 v1, 0x400000

    .line 235
    .line 236
    and-int/2addr p1, v1

    .line 237
    if-eqz p1, :cond_a

    .line 238
    .line 239
    instance-of p1, v0, Lm1/p0;

    .line 240
    .line 241
    if-eqz p1, :cond_a

    .line 242
    .line 243
    const/4 p1, 0x0

    .line 244
    iput-object p1, p0, Lo1/c;->U:Lm1/A;

    .line 245
    .line 246
    invoke-static {p0}, Lo1/e;->a(Lo1/c;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    if-eqz v1, :cond_a

    .line 251
    .line 252
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 253
    .line 254
    .line 255
    move-result-object v1

    .line 256
    new-instance v2, Lo1/c$b;

    .line 257
    .line 258
    invoke-direct {v2, p0}, Lo1/c$b;-><init>(Lo1/c;)V

    .line 259
    .line 260
    .line 261
    check-cast v1, Landroidx/compose/ui/platform/a;

    .line 262
    .line 263
    iget-object v3, v1, Landroidx/compose/ui/platform/a;->y0:Lo1/S;

    .line 264
    .line 265
    iget-object v3, v3, Lo1/S;->f:LB0/c;

    .line 266
    .line 267
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, p1}, Landroidx/compose/ui/platform/a;->L(Lo1/E;)V

    .line 271
    .line 272
    .line 273
    :cond_a
    iget p1, p0, LO0/i$c;->c:I

    .line 274
    .line 275
    and-int/lit16 p1, p1, 0x100

    .line 276
    .line 277
    if-eqz p1, :cond_b

    .line 278
    .line 279
    instance-of p1, v0, Lm1/m0;

    .line 280
    .line 281
    if-eqz p1, :cond_b

    .line 282
    .line 283
    invoke-static {p0}, Lo1/e;->a(Lo1/c;)Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-eqz p1, :cond_b

    .line 288
    .line 289
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 290
    .line 291
    .line 292
    move-result-object p1

    .line 293
    invoke-virtual {p1}, Lo1/E;->P()V

    .line 294
    .line 295
    .line 296
    :cond_b
    instance-of p1, v0, LT0/C;

    .line 297
    .line 298
    if-eqz p1, :cond_c

    .line 299
    .line 300
    move-object p1, v0

    .line 301
    check-cast p1, LT0/C;

    .line 302
    .line 303
    invoke-interface {p1}, LT0/C;->W()LT0/A;

    .line 304
    .line 305
    .line 306
    move-result-object p1

    .line 307
    iget-object p1, p1, LT0/A;->a:LB0/c;

    .line 308
    .line 309
    invoke-virtual {p1, p0}, LB0/c;->e(Ljava/lang/Object;)V

    .line 310
    .line 311
    .line 312
    :cond_c
    iget p1, p0, LO0/i$c;->c:I

    .line 313
    .line 314
    and-int/lit8 p1, p1, 0x10

    .line 315
    .line 316
    if-eqz p1, :cond_d

    .line 317
    .line 318
    instance-of p1, v0, Li1/C;

    .line 319
    .line 320
    if-eqz p1, :cond_d

    .line 321
    .line 322
    check-cast v0, Li1/C;

    .line 323
    .line 324
    invoke-interface {v0}, Li1/C;->p1()Li1/F$b;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    iget-object v0, p0, LO0/i$c;->h:Lo1/d0;

    .line 329
    .line 330
    iput-object v0, p1, LI/Q0;->a:Ljava/lang/Object;

    .line 331
    .line 332
    :cond_d
    iget p1, p0, LO0/i$c;->c:I

    .line 333
    .line 334
    and-int/lit8 p1, p1, 0x8

    .line 335
    .line 336
    if-eqz p1, :cond_e

    .line 337
    .line 338
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 339
    .line 340
    .line 341
    move-result-object p0

    .line 342
    check-cast p0, Landroidx/compose/ui/platform/a;

    .line 343
    .line 344
    invoke-virtual {p0}, Landroidx/compose/ui/platform/a;->F()V

    .line 345
    .line 346
    .line 347
    :cond_e
    return-void
.end method

.method public final s(Lo1/L;Lm1/u;I)I
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    check-cast p0, Lm1/M;

    .line 9
    .line 10
    invoke-interface {p0, p1, p2, p3}, Lm1/M;->s(Lo1/L;Lm1/u;I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public final s2()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "unInitializeModifier called on unattached node"

    .line 6
    .line 7
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lo1/c;->L:LO0/i$b;

    .line 11
    .line 12
    iget v1, p0, LO0/i$c;->c:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x20

    .line 15
    .line 16
    if-eqz v1, :cond_2

    .line 17
    .line 18
    instance-of v1, v0, Ln1/g;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1}, Lo1/q0;->getModifierLocalManager()Ln1/e;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    move-object v2, v0

    .line 31
    check-cast v2, Ln1/g;

    .line 32
    .line 33
    invoke-interface {v2}, Ln1/g;->getKey()Ln1/h;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, v1, Ln1/e;->d:LB0/c;

    .line 38
    .line 39
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3, v4}, LB0/c;->e(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object v3, v1, Ln1/e;->e:LB0/c;

    .line 47
    .line 48
    invoke-virtual {v3, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ln1/e;->a()V

    .line 52
    .line 53
    .line 54
    :cond_1
    instance-of v1, v0, Ln1/d;

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    move-object v1, v0

    .line 59
    check-cast v1, Ln1/d;

    .line 60
    .line 61
    sget-object v2, Lo1/e;->a:Lo1/e$b;

    .line 62
    .line 63
    invoke-interface {v1}, Ln1/d;->s1()V

    .line 64
    .line 65
    .line 66
    :cond_2
    iget v1, p0, LO0/i$c;->c:I

    .line 67
    .line 68
    and-int/lit8 v1, v1, 0x8

    .line 69
    .line 70
    if-eqz v1, :cond_3

    .line 71
    .line 72
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Landroidx/compose/ui/platform/a;

    .line 77
    .line 78
    invoke-virtual {v1}, Landroidx/compose/ui/platform/a;->F()V

    .line 79
    .line 80
    .line 81
    :cond_3
    instance-of v1, v0, LT0/C;

    .line 82
    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    check-cast v0, LT0/C;

    .line 86
    .line 87
    invoke-interface {v0}, LT0/C;->W()LT0/A;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iget-object v0, v0, LT0/A;->a:LB0/c;

    .line 92
    .line 93
    invoke-virtual {v0, p0}, LB0/c;->s(Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    :cond_4
    return-void
.end method

.method public final t2()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lo1/c;->T:Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, Lo1/k;->h(Lo1/j;)Lo1/q0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Lo1/q0;->getSnapshotObserver()Lo1/A0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget-object v1, Lo1/e;->b:Lo1/e$c;

    .line 19
    .line 20
    new-instance v2, Lo1/c$c;

    .line 21
    .line 22
    invoke-direct {v2, p0}, Lo1/c$c;-><init>(Lo1/c;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, v0, Lo1/A0;->a:LM0/t;

    .line 26
    .line 27
    invoke-virtual {v0, p0, v1, v2}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final x1(LT0/v;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/c;->L:LO0/i$b;

    .line 2
    .line 3
    instance-of p1, p0, LT0/p;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const-string p1, "applyFocusProperties called on wrong node"

    .line 8
    .line 9
    invoke-static {p1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    check-cast p0, LT0/p;

    .line 13
    .line 14
    invoke-interface {p0}, LT0/p;->a2()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

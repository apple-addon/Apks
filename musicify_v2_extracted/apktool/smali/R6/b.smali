.class public final LR6/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LRe/Q;
.implements Lcom/airbnb/epoxy/k0;


# static fields
.field public static b:LW6/a; = null

.field public static c:Ljava/lang/String; = null

.field public static d:Z = false


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LR6/b;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static final c(Lgk/r;LHi/K;[C)Lhk/T;
    .locals 1

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lhk/T;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2}, Lhk/T;-><init>(LHi/K;[C)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public static final d(LO0/i;F)LO0/i;
    .locals 9

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    cmpg-float v0, p1, v0

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 v6, 0x0

    .line 9
    const/4 v7, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const v8, 0x7effb

    .line 14
    .line 15
    .line 16
    move-object v1, p0

    .line 17
    move v4, p1

    .line 18
    invoke-static/range {v1 .. v8}, LV0/L;->c(LO0/i;FFFFLV0/f0;ZI)LO0/i;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public static final e(LI/y;FF)F
    .locals 1

    .line 1
    invoke-interface {p0}, LI/y;->a()LI/q1;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, LI/o;

    .line 6
    .line 7
    invoke-direct {v0, p1}, LI/o;-><init>(F)V

    .line 8
    .line 9
    .line 10
    new-instance p1, LI/o;

    .line 11
    .line 12
    invoke-direct {p1, p2}, LI/o;-><init>(F)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0, p1}, LI/q1;->b(LI/s;LI/s;)LI/s;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, LI/o;

    .line 20
    .line 21
    iget p0, p0, LI/o;->a:F

    .line 22
    .line 23
    return p0
.end method

.method public static f(Ljava/lang/String;Ljava/lang/String;Z)I
    .locals 6

    .line 1
    sget-object v0, LR6/b;->b:LW6/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 v1, 0x3

    .line 8
    const/4 v4, 0x0

    .line 9
    move-object v2, p0

    .line 10
    move-object v3, p1

    .line 11
    move v5, p2

    .line 12
    invoke-virtual/range {v0 .. v5}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static declared-synchronized g()V
    .locals 9

    .line 1
    const-class v1, LR6/b;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    sget-object v0, LR6/b;->b:LW6/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    new-instance v2, LV6/a;

    .line 12
    .line 13
    const-string v6, "clear"

    .line 14
    .line 15
    const-string v7, ""

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v8, 0x0

    .line 20
    const/4 v3, -0x2

    .line 21
    invoke-direct/range {v2 .. v8}, LV6/a;-><init>(IIILjava/lang/String;Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    iget-object v0, v0, LW6/a;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, LXh/a;

    .line 27
    .line 28
    invoke-virtual {v0, v2}, LXh/a;->c(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    :cond_0
    monitor-exit v1

    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    throw v0
.end method

.method public static final h(LO0/i$c;Ljava/lang/Object;)Lo1/L0;
    .locals 10

    .line 1
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 2
    .line 3
    iget-boolean v0, v0, LO0/i$c;->H:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "visitAncestors called on an unattached node"

    .line 8
    .line 9
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LO0/i$c;->a:LO0/i$c;

    .line 13
    .line 14
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 15
    .line 16
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    const/4 v1, 0x0

    .line 21
    if-eqz p0, :cond_b

    .line 22
    .line 23
    iget-object v2, p0, Lo1/E;->i0:Lo1/b0;

    .line 24
    .line 25
    iget-object v2, v2, Lo1/b0;->f:LO0/i$c;

    .line 26
    .line 27
    iget v2, v2, LO0/i$c;->d:I

    .line 28
    .line 29
    const/high16 v3, 0x40000

    .line 30
    .line 31
    and-int/2addr v2, v3

    .line 32
    if-eqz v2, :cond_9

    .line 33
    .line 34
    :goto_1
    if-eqz v0, :cond_9

    .line 35
    .line 36
    iget v2, v0, LO0/i$c;->c:I

    .line 37
    .line 38
    and-int/2addr v2, v3

    .line 39
    if-eqz v2, :cond_8

    .line 40
    .line 41
    move-object v2, v0

    .line 42
    move-object v4, v1

    .line 43
    :goto_2
    if-eqz v2, :cond_8

    .line 44
    .line 45
    instance-of v5, v2, Lo1/L0;

    .line 46
    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    check-cast v2, Lo1/L0;

    .line 50
    .line 51
    invoke-interface {v2}, Lo1/L0;->x()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-eqz v5, :cond_7

    .line 60
    .line 61
    return-object v2

    .line 62
    :cond_1
    iget v5, v2, LO0/i$c;->c:I

    .line 63
    .line 64
    and-int/2addr v5, v3

    .line 65
    if-eqz v5, :cond_7

    .line 66
    .line 67
    instance-of v5, v2, Lo1/m;

    .line 68
    .line 69
    if-eqz v5, :cond_7

    .line 70
    .line 71
    move-object v5, v2

    .line 72
    check-cast v5, Lo1/m;

    .line 73
    .line 74
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    move v7, v6

    .line 78
    :goto_3
    const/4 v8, 0x1

    .line 79
    if-eqz v5, :cond_6

    .line 80
    .line 81
    iget v9, v5, LO0/i$c;->c:I

    .line 82
    .line 83
    and-int/2addr v9, v3

    .line 84
    if-eqz v9, :cond_5

    .line 85
    .line 86
    add-int/lit8 v7, v7, 0x1

    .line 87
    .line 88
    if-ne v7, v8, :cond_2

    .line 89
    .line 90
    move-object v2, v5

    .line 91
    goto :goto_4

    .line 92
    :cond_2
    if-nez v4, :cond_3

    .line 93
    .line 94
    new-instance v4, LB0/c;

    .line 95
    .line 96
    const/16 v8, 0x10

    .line 97
    .line 98
    new-array v8, v8, [LO0/i$c;

    .line 99
    .line 100
    invoke-direct {v4, v6, v8}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_3
    if-eqz v2, :cond_4

    .line 104
    .line 105
    invoke-virtual {v4, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    move-object v2, v1

    .line 109
    :cond_4
    invoke-virtual {v4, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_5
    :goto_4
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_6
    if-ne v7, v8, :cond_7

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_7
    invoke-static {v4}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    goto :goto_2

    .line 123
    :cond_8
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_9
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    if-eqz p0, :cond_a

    .line 131
    .line 132
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 133
    .line 134
    if-eqz v0, :cond_a

    .line 135
    .line 136
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_a
    move-object v0, v1

    .line 140
    goto :goto_0

    .line 141
    :cond_b
    return-object v1
.end method

.method public static final i(Lo1/j;Ljava/lang/Object;Loi/l;)V
    .locals 10

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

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
    const-string v0, "visitAncestors called on an unattached node"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 19
    .line 20
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    :goto_0
    if-eqz p0, :cond_e

    .line 25
    .line 26
    iget-object v1, p0, Lo1/E;->i0:Lo1/b0;

    .line 27
    .line 28
    iget-object v1, v1, Lo1/b0;->f:LO0/i$c;

    .line 29
    .line 30
    iget v1, v1, LO0/i$c;->d:I

    .line 31
    .line 32
    const/high16 v2, 0x40000

    .line 33
    .line 34
    and-int/2addr v1, v2

    .line 35
    const/4 v3, 0x0

    .line 36
    if-eqz v1, :cond_c

    .line 37
    .line 38
    :goto_1
    if-eqz v0, :cond_c

    .line 39
    .line 40
    iget v1, v0, LO0/i$c;->c:I

    .line 41
    .line 42
    and-int/2addr v1, v2

    .line 43
    if-eqz v1, :cond_b

    .line 44
    .line 45
    move-object v1, v0

    .line 46
    move-object v4, v3

    .line 47
    :goto_2
    if-eqz v1, :cond_b

    .line 48
    .line 49
    instance-of v5, v1, Lo1/L0;

    .line 50
    .line 51
    const/4 v6, 0x1

    .line 52
    if-eqz v5, :cond_2

    .line 53
    .line 54
    check-cast v1, Lo1/L0;

    .line 55
    .line 56
    invoke-interface {v1}, Lo1/L0;->x()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {p1, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-eqz v5, :cond_1

    .line 65
    .line 66
    invoke-interface {p2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    :cond_1
    if-nez v6, :cond_a

    .line 77
    .line 78
    goto/16 :goto_7

    .line 79
    .line 80
    :cond_2
    iget v5, v1, LO0/i$c;->c:I

    .line 81
    .line 82
    and-int/2addr v5, v2

    .line 83
    const/4 v7, 0x0

    .line 84
    if-eqz v5, :cond_3

    .line 85
    .line 86
    move v5, v6

    .line 87
    goto :goto_3

    .line 88
    :cond_3
    move v5, v7

    .line 89
    :goto_3
    if-eqz v5, :cond_a

    .line 90
    .line 91
    instance-of v5, v1, Lo1/m;

    .line 92
    .line 93
    if-eqz v5, :cond_a

    .line 94
    .line 95
    move-object v5, v1

    .line 96
    check-cast v5, Lo1/m;

    .line 97
    .line 98
    iget-object v5, v5, Lo1/m;->M:LO0/i$c;

    .line 99
    .line 100
    move v8, v7

    .line 101
    :goto_4
    if-eqz v5, :cond_9

    .line 102
    .line 103
    iget v9, v5, LO0/i$c;->c:I

    .line 104
    .line 105
    and-int/2addr v9, v2

    .line 106
    if-eqz v9, :cond_4

    .line 107
    .line 108
    move v9, v6

    .line 109
    goto :goto_5

    .line 110
    :cond_4
    move v9, v7

    .line 111
    :goto_5
    if-eqz v9, :cond_8

    .line 112
    .line 113
    add-int/lit8 v8, v8, 0x1

    .line 114
    .line 115
    if-ne v8, v6, :cond_5

    .line 116
    .line 117
    move-object v1, v5

    .line 118
    goto :goto_6

    .line 119
    :cond_5
    if-nez v4, :cond_6

    .line 120
    .line 121
    new-instance v4, LB0/c;

    .line 122
    .line 123
    const/16 v9, 0x10

    .line 124
    .line 125
    new-array v9, v9, [LO0/i$c;

    .line 126
    .line 127
    invoke-direct {v4, v7, v9}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_6
    if-eqz v1, :cond_7

    .line 131
    .line 132
    invoke-virtual {v4, v1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    move-object v1, v3

    .line 136
    :cond_7
    invoke-virtual {v4, v5}, LB0/c;->e(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    :goto_6
    iget-object v5, v5, LO0/i$c;->f:LO0/i$c;

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_9
    if-ne v8, v6, :cond_a

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :cond_a
    invoke-static {v4}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    goto :goto_2

    .line 150
    :cond_b
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_c
    invoke-virtual {p0}, Lo1/E;->H()Lo1/E;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    if-eqz p0, :cond_d

    .line 158
    .line 159
    iget-object v0, p0, Lo1/E;->i0:Lo1/b0;

    .line 160
    .line 161
    if-eqz v0, :cond_d

    .line 162
    .line 163
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 164
    .line 165
    goto/16 :goto_0

    .line 166
    .line 167
    :cond_d
    move-object v0, v3

    .line 168
    goto/16 :goto_0

    .line 169
    .line 170
    :cond_e
    :goto_7
    return-void
.end method

.method public static final j(Lo1/L0;Loi/l;)V
    .locals 11

    .line 1
    move-object v0, p0

    .line 2
    check-cast v0, LO0/i$c;

    .line 3
    .line 4
    iget-object v1, v0, LO0/i$c;->a:LO0/i$c;

    .line 5
    .line 6
    iget-boolean v1, v1, LO0/i$c;->H:Z

    .line 7
    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    const-string v1, "visitAncestors called on an unattached node"

    .line 11
    .line 12
    invoke-static {v1}, Ll1/a;->b(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, v0, LO0/i$c;->a:LO0/i$c;

    .line 16
    .line 17
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 18
    .line 19
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    :goto_0
    if-eqz v1, :cond_e

    .line 24
    .line 25
    iget-object v2, v1, Lo1/E;->i0:Lo1/b0;

    .line 26
    .line 27
    iget-object v2, v2, Lo1/b0;->f:LO0/i$c;

    .line 28
    .line 29
    iget v2, v2, LO0/i$c;->d:I

    .line 30
    .line 31
    const/high16 v3, 0x40000

    .line 32
    .line 33
    and-int/2addr v2, v3

    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v2, :cond_c

    .line 36
    .line 37
    :goto_1
    if-eqz v0, :cond_c

    .line 38
    .line 39
    iget v2, v0, LO0/i$c;->c:I

    .line 40
    .line 41
    and-int/2addr v2, v3

    .line 42
    if-eqz v2, :cond_b

    .line 43
    .line 44
    move-object v2, v0

    .line 45
    move-object v5, v4

    .line 46
    :goto_2
    if-eqz v2, :cond_b

    .line 47
    .line 48
    instance-of v6, v2, Lo1/L0;

    .line 49
    .line 50
    const/4 v7, 0x1

    .line 51
    if-eqz v6, :cond_2

    .line 52
    .line 53
    check-cast v2, Lo1/L0;

    .line 54
    .line 55
    invoke-interface {p0}, Lo1/L0;->x()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    invoke-interface {v2}, Lo1/L0;->x()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v8

    .line 63
    invoke-static {v6, v8}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-eqz v6, :cond_1

    .line 68
    .line 69
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    if-ne v6, v8, :cond_1

    .line 78
    .line 79
    invoke-interface {p1, v2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    :cond_1
    if-nez v7, :cond_a

    .line 90
    .line 91
    goto/16 :goto_7

    .line 92
    .line 93
    :cond_2
    iget v6, v2, LO0/i$c;->c:I

    .line 94
    .line 95
    and-int/2addr v6, v3

    .line 96
    const/4 v8, 0x0

    .line 97
    if-eqz v6, :cond_3

    .line 98
    .line 99
    move v6, v7

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move v6, v8

    .line 102
    :goto_3
    if-eqz v6, :cond_a

    .line 103
    .line 104
    instance-of v6, v2, Lo1/m;

    .line 105
    .line 106
    if-eqz v6, :cond_a

    .line 107
    .line 108
    move-object v6, v2

    .line 109
    check-cast v6, Lo1/m;

    .line 110
    .line 111
    iget-object v6, v6, Lo1/m;->M:LO0/i$c;

    .line 112
    .line 113
    move v9, v8

    .line 114
    :goto_4
    if-eqz v6, :cond_9

    .line 115
    .line 116
    iget v10, v6, LO0/i$c;->c:I

    .line 117
    .line 118
    and-int/2addr v10, v3

    .line 119
    if-eqz v10, :cond_4

    .line 120
    .line 121
    move v10, v7

    .line 122
    goto :goto_5

    .line 123
    :cond_4
    move v10, v8

    .line 124
    :goto_5
    if-eqz v10, :cond_8

    .line 125
    .line 126
    add-int/lit8 v9, v9, 0x1

    .line 127
    .line 128
    if-ne v9, v7, :cond_5

    .line 129
    .line 130
    move-object v2, v6

    .line 131
    goto :goto_6

    .line 132
    :cond_5
    if-nez v5, :cond_6

    .line 133
    .line 134
    new-instance v5, LB0/c;

    .line 135
    .line 136
    const/16 v10, 0x10

    .line 137
    .line 138
    new-array v10, v10, [LO0/i$c;

    .line 139
    .line 140
    invoke-direct {v5, v8, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    if-eqz v2, :cond_7

    .line 144
    .line 145
    invoke-virtual {v5, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    move-object v2, v4

    .line 149
    :cond_7
    invoke-virtual {v5, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_8
    :goto_6
    iget-object v6, v6, LO0/i$c;->f:LO0/i$c;

    .line 153
    .line 154
    goto :goto_4

    .line 155
    :cond_9
    if-ne v9, v7, :cond_a

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_a
    invoke-static {v5}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    goto :goto_2

    .line 163
    :cond_b
    iget-object v0, v0, LO0/i$c;->e:LO0/i$c;

    .line 164
    .line 165
    goto/16 :goto_1

    .line 166
    .line 167
    :cond_c
    invoke-virtual {v1}, Lo1/E;->H()Lo1/E;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    if-eqz v1, :cond_d

    .line 172
    .line 173
    iget-object v0, v1, Lo1/E;->i0:Lo1/b0;

    .line 174
    .line 175
    if-eqz v0, :cond_d

    .line 176
    .line 177
    iget-object v0, v0, Lo1/b0;->e:Lo1/I0;

    .line 178
    .line 179
    goto/16 :goto_0

    .line 180
    .line 181
    :cond_d
    move-object v0, v4

    .line 182
    goto/16 :goto_0

    .line 183
    .line 184
    :cond_e
    :goto_7
    return-void
.end method

.method public static final k(Lo1/j;Ljava/lang/String;Loi/l;)V
    .locals 12

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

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
    const-string v0, "visitSubtreeIf called on an unattached node"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance v0, LB0/c;

    .line 15
    .line 16
    const/16 v1, 0x10

    .line 17
    .line 18
    new-array v2, v1, [LO0/i$c;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v2, v2, LO0/i$c;->f:LO0/i$c;

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    iget p0, v0, LB0/c;->c:I

    .line 44
    .line 45
    if-eqz p0, :cond_e

    .line 46
    .line 47
    add-int/lit8 p0, p0, -0x1

    .line 48
    .line 49
    invoke-virtual {v0, p0}, LB0/c;->t(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, LO0/i$c;

    .line 54
    .line 55
    iget v2, p0, LO0/i$c;->d:I

    .line 56
    .line 57
    const/high16 v4, 0x40000

    .line 58
    .line 59
    and-int/2addr v2, v4

    .line 60
    if-eqz v2, :cond_d

    .line 61
    .line 62
    move-object v2, p0

    .line 63
    :goto_1
    if-eqz v2, :cond_d

    .line 64
    .line 65
    iget-boolean v5, v2, LO0/i$c;->H:Z

    .line 66
    .line 67
    if-eqz v5, :cond_d

    .line 68
    .line 69
    iget v5, v2, LO0/i$c;->c:I

    .line 70
    .line 71
    and-int/2addr v5, v4

    .line 72
    if-eqz v5, :cond_c

    .line 73
    .line 74
    const/4 v5, 0x0

    .line 75
    move-object v6, v2

    .line 76
    move-object v7, v5

    .line 77
    :goto_2
    if-eqz v6, :cond_c

    .line 78
    .line 79
    instance-of v8, v6, Lo1/L0;

    .line 80
    .line 81
    if-eqz v8, :cond_5

    .line 82
    .line 83
    check-cast v6, Lo1/L0;

    .line 84
    .line 85
    invoke-interface {v6}, Lo1/L0;->x()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {p1, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-eqz v8, :cond_3

    .line 94
    .line 95
    invoke-interface {p2, v6}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v6

    .line 99
    check-cast v6, Lo1/K0;

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_3
    sget-object v6, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 103
    .line 104
    :goto_3
    sget-object v8, Lo1/K0;->CancelTraversal:Lo1/K0;

    .line 105
    .line 106
    if-ne v6, v8, :cond_4

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_4
    sget-object v8, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 110
    .line 111
    if-eq v6, v8, :cond_2

    .line 112
    .line 113
    goto :goto_6

    .line 114
    :cond_5
    iget v8, v6, LO0/i$c;->c:I

    .line 115
    .line 116
    and-int/2addr v8, v4

    .line 117
    if-eqz v8, :cond_b

    .line 118
    .line 119
    instance-of v8, v6, Lo1/m;

    .line 120
    .line 121
    if-eqz v8, :cond_b

    .line 122
    .line 123
    move-object v8, v6

    .line 124
    check-cast v8, Lo1/m;

    .line 125
    .line 126
    iget-object v8, v8, Lo1/m;->M:LO0/i$c;

    .line 127
    .line 128
    move v9, v3

    .line 129
    :goto_4
    const/4 v10, 0x1

    .line 130
    if-eqz v8, :cond_a

    .line 131
    .line 132
    iget v11, v8, LO0/i$c;->c:I

    .line 133
    .line 134
    and-int/2addr v11, v4

    .line 135
    if-eqz v11, :cond_9

    .line 136
    .line 137
    add-int/lit8 v9, v9, 0x1

    .line 138
    .line 139
    if-ne v9, v10, :cond_6

    .line 140
    .line 141
    move-object v6, v8

    .line 142
    goto :goto_5

    .line 143
    :cond_6
    if-nez v7, :cond_7

    .line 144
    .line 145
    new-instance v7, LB0/c;

    .line 146
    .line 147
    new-array v10, v1, [LO0/i$c;

    .line 148
    .line 149
    invoke-direct {v7, v3, v10}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_7
    if-eqz v6, :cond_8

    .line 153
    .line 154
    invoke-virtual {v7, v6}, LB0/c;->e(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    move-object v6, v5

    .line 158
    :cond_8
    invoke-virtual {v7, v8}, LB0/c;->e(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    :cond_9
    :goto_5
    iget-object v8, v8, LO0/i$c;->f:LO0/i$c;

    .line 162
    .line 163
    goto :goto_4

    .line 164
    :cond_a
    if-ne v9, v10, :cond_b

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_b
    :goto_6
    invoke-static {v7}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 168
    .line 169
    .line 170
    move-result-object v6

    .line 171
    goto :goto_2

    .line 172
    :cond_c
    iget-object v2, v2, LO0/i$c;->f:LO0/i$c;

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_d
    invoke-static {v0, p0}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 176
    .line 177
    .line 178
    goto/16 :goto_0

    .line 179
    .line 180
    :cond_e
    :goto_7
    return-void
.end method

.method public static final l(Lo1/L0;Loi/l;)V
    .locals 13

    .line 1
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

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
    const-string v0, "visitSubtreeIf called on an unattached node"

    .line 10
    .line 11
    invoke-static {v0}, Ll1/a;->b(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance v0, LB0/c;

    .line 15
    .line 16
    const/16 v1, 0x10

    .line 17
    .line 18
    new-array v2, v1, [LO0/i$c;

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-direct {v0, v3, v2}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v2, v2, LO0/i$c;->f:LO0/i$c;

    .line 29
    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-interface {p0}, Lo1/j;->g()LO0/i$c;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    invoke-static {v0, v2}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    invoke-virtual {v0, v2}, LB0/c;->e(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    :goto_0
    iget v2, v0, LB0/c;->c:I

    .line 44
    .line 45
    if-eqz v2, :cond_e

    .line 46
    .line 47
    add-int/lit8 v2, v2, -0x1

    .line 48
    .line 49
    invoke-virtual {v0, v2}, LB0/c;->t(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, LO0/i$c;

    .line 54
    .line 55
    iget v4, v2, LO0/i$c;->d:I

    .line 56
    .line 57
    const/high16 v5, 0x40000

    .line 58
    .line 59
    and-int/2addr v4, v5

    .line 60
    if-eqz v4, :cond_d

    .line 61
    .line 62
    move-object v4, v2

    .line 63
    :goto_1
    if-eqz v4, :cond_d

    .line 64
    .line 65
    iget-boolean v6, v4, LO0/i$c;->H:Z

    .line 66
    .line 67
    if-eqz v6, :cond_d

    .line 68
    .line 69
    iget v6, v4, LO0/i$c;->c:I

    .line 70
    .line 71
    and-int/2addr v6, v5

    .line 72
    if-eqz v6, :cond_c

    .line 73
    .line 74
    const/4 v6, 0x0

    .line 75
    move-object v7, v4

    .line 76
    move-object v8, v6

    .line 77
    :goto_2
    if-eqz v7, :cond_c

    .line 78
    .line 79
    instance-of v9, v7, Lo1/L0;

    .line 80
    .line 81
    if-eqz v9, :cond_5

    .line 82
    .line 83
    check-cast v7, Lo1/L0;

    .line 84
    .line 85
    invoke-interface {p0}, Lo1/L0;->x()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v9

    .line 89
    invoke-interface {v7}, Lo1/L0;->x()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v10

    .line 93
    invoke-static {v9, v10}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    if-eqz v9, :cond_3

    .line 98
    .line 99
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    move-result-object v9

    .line 103
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    if-ne v9, v10, :cond_3

    .line 108
    .line 109
    invoke-interface {p1, v7}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    check-cast v7, Lo1/K0;

    .line 114
    .line 115
    goto :goto_3

    .line 116
    :cond_3
    sget-object v7, Lo1/K0;->ContinueTraversal:Lo1/K0;

    .line 117
    .line 118
    :goto_3
    sget-object v9, Lo1/K0;->CancelTraversal:Lo1/K0;

    .line 119
    .line 120
    if-ne v7, v9, :cond_4

    .line 121
    .line 122
    goto :goto_7

    .line 123
    :cond_4
    sget-object v9, Lo1/K0;->SkipSubtreeAndContinueTraversal:Lo1/K0;

    .line 124
    .line 125
    if-eq v7, v9, :cond_2

    .line 126
    .line 127
    goto :goto_6

    .line 128
    :cond_5
    iget v9, v7, LO0/i$c;->c:I

    .line 129
    .line 130
    and-int/2addr v9, v5

    .line 131
    if-eqz v9, :cond_b

    .line 132
    .line 133
    instance-of v9, v7, Lo1/m;

    .line 134
    .line 135
    if-eqz v9, :cond_b

    .line 136
    .line 137
    move-object v9, v7

    .line 138
    check-cast v9, Lo1/m;

    .line 139
    .line 140
    iget-object v9, v9, Lo1/m;->M:LO0/i$c;

    .line 141
    .line 142
    move v10, v3

    .line 143
    :goto_4
    const/4 v11, 0x1

    .line 144
    if-eqz v9, :cond_a

    .line 145
    .line 146
    iget v12, v9, LO0/i$c;->c:I

    .line 147
    .line 148
    and-int/2addr v12, v5

    .line 149
    if-eqz v12, :cond_9

    .line 150
    .line 151
    add-int/lit8 v10, v10, 0x1

    .line 152
    .line 153
    if-ne v10, v11, :cond_6

    .line 154
    .line 155
    move-object v7, v9

    .line 156
    goto :goto_5

    .line 157
    :cond_6
    if-nez v8, :cond_7

    .line 158
    .line 159
    new-instance v8, LB0/c;

    .line 160
    .line 161
    new-array v11, v1, [LO0/i$c;

    .line 162
    .line 163
    invoke-direct {v8, v3, v11}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    :cond_7
    if-eqz v7, :cond_8

    .line 167
    .line 168
    invoke-virtual {v8, v7}, LB0/c;->e(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    move-object v7, v6

    .line 172
    :cond_8
    invoke-virtual {v8, v9}, LB0/c;->e(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_9
    :goto_5
    iget-object v9, v9, LO0/i$c;->f:LO0/i$c;

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_a
    if-ne v10, v11, :cond_b

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_b
    :goto_6
    invoke-static {v8}, Lo1/k;->b(LB0/c;)LO0/i$c;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    goto :goto_2

    .line 186
    :cond_c
    iget-object v4, v4, LO0/i$c;->f:LO0/i$c;

    .line 187
    .line 188
    goto :goto_1

    .line 189
    :cond_d
    invoke-static {v0, v2}, Lo1/k;->a(LB0/c;LO0/i$c;)V

    .line 190
    .line 191
    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :cond_e
    :goto_7
    return-void
.end method

.method public static m(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    sget-object v0, LR6/b;->b:LW6/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v1, 0x5

    .line 9
    move-object v2, p0

    .line 10
    move-object v3, p1

    .line 11
    invoke-virtual/range {v0 .. v5}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static n(B)Z
    .locals 1

    .line 1
    const/16 v0, -0x41

    .line 2
    .line 3
    if-le p0, v0, :cond_0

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


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget p0, p0, LR6/b;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/google/android/gms/internal/measurement/s5;->b:Lcom/google/android/gms/internal/measurement/s5;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/s5;->get()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/android/gms/internal/measurement/r5;

    .line 13
    .line 14
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/r5;->f()J

    .line 15
    .line 16
    .line 17
    move-result-wide v0

    .line 18
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :pswitch_0
    sget-object p0, Lcom/google/android/gms/internal/measurement/L5;->b:Lcom/google/android/gms/internal/measurement/L5;

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/L5;->get()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Lcom/google/android/gms/internal/measurement/P5;

    .line 30
    .line 31
    invoke-interface {p0}, Lcom/google/android/gms/internal/measurement/P5;->a()Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method

.method public b(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public stop()V
    .locals 0

    .line 1
    return-void
.end method

.class public final Lmh/u;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/t;
.implements Lo1/A;
.implements Lo1/r;
.implements Lo1/L0;


# instance fields
.field public final L:Lmh/g;

.field public M:F

.field public Q:Lmh/w;

.field public T:Lmh/E;


# direct methods
.method public constructor <init>(Lmh/w;F)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lmh/g;

    .line 10
    .line 11
    invoke-direct {v0}, Lmh/g;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lmh/u;->L:Lmh/g;

    .line 15
    .line 16
    iget-object v0, v0, Lmh/g;->c:Lz0/z0;

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Lz0/p1;->o(F)V

    .line 19
    .line 20
    .line 21
    iput p2, p0, Lmh/u;->M:F

    .line 22
    .line 23
    iput-object p1, p0, Lmh/u;->Q:Lmh/w;

    .line 24
    .line 25
    return-void
.end method


# virtual methods
.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final i(Lo1/H;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lmh/u;->L:Lmh/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    :try_start_0
    iput-boolean v2, v0, Lmh/g;->g:Z

    .line 6
    .line 7
    iget-boolean v3, p0, LO0/i$c;->H:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    iput-boolean v1, v0, Lmh/g;->g:Z

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    :try_start_1
    iget-object v3, p1, Lo1/H;->a:LX0/a;

    .line 15
    .line 16
    invoke-interface {v3}, LX0/e;->c()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    invoke-static {v3, v4}, LU0/f;->c(J)F

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v3}, Lqi/a;->b(F)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-lt v3, v2, :cond_3

    .line 29
    .line 30
    sget-object v2, Lp1/o0;->g:Lz0/E1;

    .line 31
    .line 32
    invoke-static {p0, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, LV0/I;

    .line 37
    .line 38
    invoke-virtual {v0}, Lmh/g;->a()LY0/e;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    if-eqz v2, :cond_2

    .line 43
    .line 44
    iget-boolean v3, v2, LY0/e;->s:Z

    .line 45
    .line 46
    if-nez v3, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v2, 0x0

    .line 50
    :goto_0
    if-eqz v2, :cond_2

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {p0}, LV0/I;->c()LY0/e;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    iget-object p0, v0, Lmh/g;->f:Lz0/C0;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :goto_1
    new-instance p0, LBa/a0;

    .line 63
    .line 64
    invoke-direct {p0, p1, v2}, LBa/a0;-><init>(Lo1/H;LY0/e;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p1, v2, p0}, LX0/e;->t0(LX0/c;LY0/e;Loi/l;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p1, v2}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    goto :goto_3

    .line 76
    :cond_3
    invoke-static {p1}, Lg1/c;->h(Lo1/H;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    .line 79
    :goto_2
    iput-boolean v1, v0, Lmh/g;->g:Z

    .line 80
    .line 81
    return-void

    .line 82
    :goto_3
    iput-boolean v1, v0, Lmh/g;->g:Z

    .line 83
    .line 84
    throw p0
.end method

.method public final j(Lm1/A;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lmh/u;->L:Lmh/g;

    .line 2
    .line 3
    const-string v1, "coordinates"

    .line 4
    .line 5
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, LM0/g$a;->a()LM0/g;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, LM0/g;->e()Loi/l;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-static {v1}, LM0/g$a;->b(LM0/g;)LM0/g;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    :try_start_0
    invoke-virtual {v0}, Lmh/g;->b()J

    .line 25
    .line 26
    .line 27
    move-result-wide v4

    .line 28
    const-wide v6, 0x7fffffff7fffffffL

    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    and-long/2addr v4, v6

    .line 34
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    cmp-long v4, v4, v6

    .line 40
    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    iget-boolean v4, p0, LO0/i$c;->H:Z

    .line 44
    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const-wide/16 v4, 0x0

    .line 49
    .line 50
    invoke-interface {p1, v4, v5}, Lm1/A;->y(J)J

    .line 51
    .line 52
    .line 53
    move-result-wide v4

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    new-instance v6, LU0/c;

    .line 58
    .line 59
    invoke-direct {v6, v4, v5}, LU0/c;-><init>(J)V

    .line 60
    .line 61
    .line 62
    iget-object v4, v0, Lmh/g;->a:Lz0/C0;

    .line 63
    .line 64
    invoke-virtual {v4, v6}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Lm1/A;->a()J

    .line 68
    .line 69
    .line 70
    move-result-wide v4

    .line 71
    invoke-static {v4, v5}, LO1/m;->c(J)J

    .line 72
    .line 73
    .line 74
    move-result-wide v4

    .line 75
    new-instance p1, LU0/f;

    .line 76
    .line 77
    invoke-direct {p1, v4, v5}, LU0/f;-><init>(J)V

    .line 78
    .line 79
    .line 80
    iget-object v4, v0, Lmh/g;->b:Lz0/C0;

    .line 81
    .line 82
    invoke-virtual {v4, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 86
    .line 87
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Landroid/view/View;

    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    iput-object p0, v0, Lmh/g;->d:Landroid/view/WindowId;

    .line 98
    .line 99
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 100
    .line 101
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :catchall_0
    move-exception p0

    .line 106
    invoke-static {v1, v3, v2}, LM0/g$a;->d(LM0/g;LM0/g;Loi/l;)V

    .line 107
    .line 108
    .line 109
    throw p0
.end method

.method public final j2()V
    .locals 4

    .line 1
    iget-object v0, p0, Lmh/u;->Q:Lmh/w;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    const-string v1, "area"

    .line 7
    .line 8
    iget-object v2, p0, Lmh/u;->L:Lmh/g;

    .line 9
    .line 10
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Lmh/w;->a:LM0/q;

    .line 14
    .line 15
    invoke-virtual {v0, v2}, LM0/q;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 19
    .line 20
    invoke-static {p0, v0}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/content/Context;

    .line 25
    .line 26
    :goto_0
    instance-of v1, v0, Le/i;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    check-cast v0, Le/i;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    check-cast v0, Landroid/content/ContextWrapper;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "getBaseContext(...)"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v0, v2

    .line 51
    :goto_1
    if-nez v0, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    invoke-virtual {p0}, LO0/i$c;->f2()LNj/G;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-instance v3, Lmh/v;

    .line 59
    .line 60
    invoke-direct {v3, v0, p0, v2}, Lmh/v;-><init>(Le/i;Lmh/u;Lkotlin/coroutines/Continuation;)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    invoke-static {v1, v2, v2, v3, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 65
    .line 66
    .line 67
    :goto_2
    new-instance v0, Lmh/t;

    .line 68
    .line 69
    invoke-direct {v0, p0}, Lmh/t;-><init>(Lmh/u;)V

    .line 70
    .line 71
    .line 72
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 73
    .line 74
    invoke-static {p0, v1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroid/view/View;

    .line 79
    .line 80
    new-instance v2, Lmh/D;

    .line 81
    .line 82
    invoke-direct {v2, v0}, Lmh/D;-><init>(Lmh/t;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v0, v2}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 90
    .line 91
    .line 92
    new-instance v3, Lmh/E;

    .line 93
    .line 94
    invoke-direct {v3, v0, v1, v2}, Lmh/E;-><init>(Landroid/view/ViewTreeObserver;Landroid/view/View;Lmh/D;)V

    .line 95
    .line 96
    .line 97
    iput-object v3, p0, Lmh/u;->T:Lmh/E;

    .line 98
    .line 99
    return-void
.end method

.method public final k2()V
    .locals 5

    .line 1
    iget-object v0, p0, Lmh/u;->T:Lmh/E;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lmh/E;->dispose()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lmh/u;->L:Lmh/g;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    new-instance v1, LU0/c;

    .line 14
    .line 15
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    invoke-direct {v1, v2, v3}, LU0/c;-><init>(J)V

    .line 21
    .line 22
    .line 23
    iget-object v4, v0, Lmh/g;->a:Lz0/C0;

    .line 24
    .line 25
    invoke-virtual {v4, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    new-instance v1, LU0/f;

    .line 29
    .line 30
    invoke-direct {v1, v2, v3}, LU0/f;-><init>(J)V

    .line 31
    .line 32
    .line 33
    iget-object v2, v0, Lmh/g;->b:Lz0/C0;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    iput-boolean v1, v0, Lmh/g;->g:Z

    .line 40
    .line 41
    invoke-virtual {v0}, Lmh/g;->a()LY0/e;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    sget-object v2, Lp1/o0;->g:Lz0/E1;

    .line 48
    .line 49
    invoke-static {p0, v2}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, LV0/I;

    .line 54
    .line 55
    invoke-interface {v2, v1}, LV0/I;->a(LY0/e;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    iget-object v1, v0, Lmh/g;->f:Lz0/C0;

    .line 59
    .line 60
    const/4 v2, 0x0

    .line 61
    invoke-virtual {v1, v2}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, Lmh/u;->Q:Lmh/w;

    .line 65
    .line 66
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lmh/w;->a:LM0/q;

    .line 70
    .line 71
    invoke-virtual {p0, v0}, LM0/q;->remove(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public final l2()V
    .locals 4

    .line 1
    iget-object p0, p0, Lmh/u;->L:Lmh/g;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LU0/c;

    .line 7
    .line 8
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, LU0/c;-><init>(J)V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, Lmh/g;->a:Lz0/C0;

    .line 17
    .line 18
    invoke-virtual {v3, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, LU0/f;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2}, LU0/f;-><init>(J)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lmh/g;->b:Lz0/C0;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    iput-boolean v0, p0, Lmh/g;->g:Z

    .line 33
    .line 34
    return-void
.end method

.method public final m(Lo1/d0;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, LO0/i$c;->H:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    invoke-virtual {p1, v0, v1}, Lo1/d0;->y(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iget-object v2, p0, Lmh/u;->L:Lmh/g;

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    new-instance v3, LU0/c;

    .line 18
    .line 19
    invoke-direct {v3, v0, v1}, LU0/c;-><init>(J)V

    .line 20
    .line 21
    .line 22
    iget-object v0, v2, Lmh/g;->a:Lz0/C0;

    .line 23
    .line 24
    invoke-virtual {v0, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lo1/d0;->a()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-static {v0, v1}, LO1/m;->c(J)J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    new-instance p1, LU0/f;

    .line 36
    .line 37
    invoke-direct {p1, v0, v1}, LU0/f;-><init>(J)V

    .line 38
    .line 39
    .line 40
    iget-object v0, v2, Lmh/g;->b:Lz0/C0;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    sget-object p1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:Lz0/E1;

    .line 46
    .line 47
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getWindowId()Landroid/view/WindowId;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    iput-object p0, v2, Lmh/g;->d:Landroid/view/WindowId;

    .line 58
    .line 59
    return-void
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    sget-object p0, Lmh/A;->Source:Lmh/A;

    .line 2
    .line 3
    return-object p0
.end method

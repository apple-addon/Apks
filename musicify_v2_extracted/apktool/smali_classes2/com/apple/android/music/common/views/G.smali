.class public final Lcom/apple/android/music/common/views/G;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(LJ4/x;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/common/views/h;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/views/h;-><init>(LJ4/x;LNj/l;)V

    .line 17
    .line 18
    .line 19
    new-instance p0, Lcom/apple/android/music/common/views/g;

    .line 20
    .line 21
    invoke-direct {p0, p1, v0}, Lcom/apple/android/music/common/views/g;-><init>(Lcom/apple/android/music/common/views/h;LNj/l;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, Lcom/apple/android/music/common/views/f;

    .line 25
    .line 26
    invoke-direct {v1, p1, p0}, Lcom/apple/android/music/common/views/f;-><init>(Lcom/apple/android/music/common/views/h;Lcom/apple/android/music/common/views/g;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, LNj/l;->u(Loi/l;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 43
    .line 44
    return-object p0
.end method

.method public static final b(Landroid/animation/Animator;ZLgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/apple/android/music/common/views/l;

    .line 15
    .line 16
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/common/views/l;-><init>(Landroid/animation/Animator;Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, LNj/l;->u(Loi/l;)V

    .line 20
    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/common/views/m;

    .line 23
    .line 24
    invoke-direct {p1, v0}, Lcom/apple/android/music/common/views/m;-><init>(LNj/l;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 35
    .line 36
    if-ne p0, p1, :cond_0

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method

.method public static final c(Landroidx/recyclerview/widget/RecyclerView$f;JLgi/i;)Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v2, Lcom/apple/android/music/common/views/c;

    .line 2
    .line 3
    invoke-direct {v2, p0, p1, p2}, Lcom/apple/android/music/common/views/c;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;J)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/Integer;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->d()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    new-instance v3, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-direct {v3, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v2, v0, v3}, Lcom/apple/android/music/common/views/c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-ltz v0, :cond_0

    .line 32
    .line 33
    new-instance p0, Ljava/lang/Integer;

    .line 34
    .line 35
    invoke-direct {p0, v0}, Ljava/lang/Integer;-><init>(I)V

    .line 36
    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_0
    new-instance v5, LNj/l;

    .line 40
    .line 41
    invoke-static {p3}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 42
    .line 43
    .line 44
    move-result-object p3

    .line 45
    const/4 v0, 0x1

    .line 46
    invoke-direct {v5, v0, p3}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v5}, LNj/l;->s()V

    .line 50
    .line 51
    .line 52
    new-instance v0, Lcom/apple/android/music/common/views/o;

    .line 53
    .line 54
    move-object v1, p0

    .line 55
    move-wide v3, p1

    .line 56
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/common/views/o;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/common/views/c;JLNj/l;)V

    .line 57
    .line 58
    .line 59
    new-instance p0, Lcom/apple/android/music/common/views/n;

    .line 60
    .line 61
    invoke-direct {p0, v1, v0}, Lcom/apple/android/music/common/views/n;-><init>(Landroidx/recyclerview/widget/RecyclerView$f;Lcom/apple/android/music/common/views/o;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, p0}, LNj/l;->u(Loi/l;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView$f;->t(Landroidx/recyclerview/widget/RecyclerView$h;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v5}, LNj/l;->r()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 75
    .line 76
    return-object p0
.end method

.method public static final d(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/MusicContentFragment;->c:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget p0, p0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->n0:I

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-ne p0, v0, :cond_0

    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p0, LNj/l;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x1

    .line 20
    invoke-direct {p0, v0, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, LNj/l;->s()V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/common/views/u;

    .line 27
    .line 28
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/u;-><init>(LNj/l;)V

    .line 29
    .line 30
    .line 31
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const/4 v1, 0x0

    .line 36
    invoke-virtual {v0, v1, p1, v1}, Llh/b;->j(ILjava/lang/Object;Z)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcom/apple/android/music/common/views/t;

    .line 40
    .line 41
    invoke-direct {v0, p1}, Lcom/apple/android/music/common/views/t;-><init>(Lcom/apple/android/music/common/views/u;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, LNj/l;->u(Loi/l;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, LNj/l;->r()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 52
    .line 53
    if-ne p0, p1, :cond_1

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    return-object p0
.end method

.method public static final e(Landroidx/databinding/ViewDataBinding;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lcom/apple/android/music/common/views/y;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/views/y;-><init>(Landroidx/databinding/ViewDataBinding;LNj/l;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/common/views/x;

    .line 20
    .line 21
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/views/x;-><init>(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/common/views/y;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LNj/l;->u(Loi/l;)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    new-instance v1, Landroidx/databinding/c;

    .line 32
    .line 33
    sget-object v2, Landroidx/databinding/ViewDataBinding;->U:Landroidx/databinding/ViewDataBinding$c;

    .line 34
    .line 35
    invoke-direct {v1, v2}, Landroidx/databinding/c;-><init>(Landroidx/databinding/c$a;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 39
    .line 40
    :cond_0
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Landroidx/databinding/c;->a(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 50
    .line 51
    if-ne p0, p1, :cond_1

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method

.method public static final f(Ljava/lang/String;Loi/a;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/common/views/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/common/views/z;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/common/views/z;->c:I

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
    iput v1, v0, Lcom/apple/android/music/common/views/z;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/common/views/z;

    .line 21
    .line 22
    invoke-direct {v0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/common/views/z;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/common/views/z;->c:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, v0, Lcom/apple/android/music/common/views/z;->a:Loi/a;

    .line 52
    .line 53
    iput v3, v0, Lcom/apple/android/music/common/views/z;->c:I

    .line 54
    .line 55
    new-instance p2, LNj/l;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {p2, v3, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, LNj/l;->s()V

    .line 65
    .line 66
    .line 67
    new-instance v0, Lcom/apple/android/music/common/views/B;

    .line 68
    .line 69
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/common/views/B;-><init>(Ljava/lang/String;LNj/l;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Lcom/apple/android/music/common/views/A;

    .line 73
    .line 74
    invoke-direct {v2, p0, v0}, Lcom/apple/android/music/common/views/A;-><init>(Ljava/lang/String;Lcom/apple/android/music/common/views/B;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v2}, LNj/l;->u(Loi/l;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v0}, Lcom/apple/android/music/player/e;->F(LJ4/B$a;)V

    .line 81
    .line 82
    .line 83
    :try_start_0
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-ne p0, v1, :cond_3

    .line 91
    .line 92
    return-object v1

    .line 93
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :catchall_0
    move-exception p0

    .line 97
    invoke-static {v0}, Lcom/apple/android/music/player/e;->H(LJ4/B$a;)V

    .line 98
    .line 99
    .line 100
    throw p0
.end method

.method public static final g(Landroidx/lifecycle/H;Landroidx/lifecycle/C;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    new-instance p2, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;

    .line 15
    .line 16
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;-><init>(Landroidx/lifecycle/H;LNj/j;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/apple/android/music/common/views/D;

    .line 20
    .line 21
    invoke-direct {v1, p0, p2}, Lcom/apple/android/music/common/views/D;-><init>(Landroidx/lifecycle/H;Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$2$observer$1;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, LNj/l;->u(Loi/l;)V

    .line 25
    .line 26
    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 41
    .line 42
    return-object p0
.end method

.method public static final h(Landroidx/lifecycle/MutableLiveData;Landroidx/lifecycle/C;Lgi/i;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 2
    .line 3
    new-instance v1, LNj/l;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2, p2}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, LNj/l;->s()V

    .line 14
    .line 15
    .line 16
    new-instance p2, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$4$observer$1;

    .line 17
    .line 18
    invoke-direct {p2, v0, p0, v1}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitValue$4$observer$1;-><init>(Ljava/lang/Object;Landroidx/lifecycle/H;LNj/j;)V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lcom/apple/android/music/common/views/E;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v0, p0, v2, p2}, Lcom/apple/android/music/common/views/E;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, LNj/l;->u(Loi/l;)V

    .line 28
    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    invoke-virtual {p0, p1, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-virtual {v1}, LNj/l;->r()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 44
    .line 45
    return-object p0
.end method

.method public static final i(Landroidx/fragment/app/o;Lgi/i;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/lifecycle/C;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LNj/l;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {v0, v1, p1}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, LNj/l;->s()V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;

    .line 27
    .line 28
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;-><init>(Landroidx/fragment/app/o;LNj/j;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwnerLiveData()Landroidx/lifecycle/H;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 36
    .line 37
    .line 38
    new-instance v1, Lcom/apple/android/music/common/views/F;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1}, Lcom/apple/android/music/common/views/F;-><init>(Landroidx/fragment/app/o;Lcom/apple/android/music/common/views/AwaitViewSuspendablesKt$awaitViewLifecycleOwner$2$observer$1;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, LNj/l;->u(Loi/l;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 51
    .line 52
    return-object p0

    .line 53
    :cond_0
    return-object v0
.end method

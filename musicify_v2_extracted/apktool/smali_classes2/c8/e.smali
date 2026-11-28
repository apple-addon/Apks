.class public final Lc8/e;
.super Lc8/g;
.source "MusicApp"


# instance fields
.field public h:Landroid/content/Context;

.field public i:Landroid/widget/Scroller;

.field public j:Lcom/airbnb/epoxy/Carousel;

.field public k:Z


# virtual methods
.method public final b(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lc8/e;->h:Landroid/content/Context;

    .line 6
    .line 7
    new-instance v0, Landroid/widget/Scroller;

    .line 8
    .line 9
    iget-object v1, p0, Lc8/e;->h:Landroid/content/Context;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, "mCtx"

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    new-instance v4, Landroid/view/animation/DecelerateInterpolator;

    .line 17
    .line 18
    invoke-direct {v4}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0, v1, v4}, Landroid/widget/Scroller;-><init>(Landroid/content/Context;Landroid/view/animation/Interpolator;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lc8/e;->i:Landroid/widget/Scroller;

    .line 25
    .line 26
    iget-object v0, p0, Lc8/e;->h:Landroid/content/Context;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const v1, 0x7f050016

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iput-boolean v0, p0, Lc8/e;->k:Z

    .line 42
    .line 43
    move-object v0, p1

    .line 44
    check-cast v0, Lcom/airbnb/epoxy/Carousel;

    .line 45
    .line 46
    iput-object v0, p0, Lc8/e;->j:Lcom/airbnb/epoxy/Carousel;

    .line 47
    .line 48
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/G;->b(Landroidx/recyclerview/widget/RecyclerView;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_0
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw v2

    .line 56
    :cond_1
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v2
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView$n;Landroid/view/View;)[I
    .locals 2

    .line 1
    const-string v0, "layoutManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "targetView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [I

    .line 13
    .line 14
    iget-boolean v1, p0, Lc8/e;->k:Z

    .line 15
    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lc8/g;->n(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/z;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    check-cast p0, Landroidx/recyclerview/widget/x;

    .line 27
    .line 28
    iget-object p0, p0, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    :goto_0
    sub-int/2addr p1, p0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p0, p1}, Lc8/g;->n(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/z;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p2}, Landroid/view/View;->getRight()I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-virtual {p0}, Landroidx/recyclerview/widget/z;->g()I

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    goto :goto_0

    .line 49
    :goto_1
    const/4 p0, 0x0

    .line 50
    aput p1, v0, p0

    .line 51
    .line 52
    return-object v0
.end method

.method public final d(II)[I
    .locals 13

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [I

    .line 3
    .line 4
    iget-object v2, p0, Lc8/g;->g:Landroidx/recyclerview/widget/x;

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    iget-object v3, p0, Lc8/e;->j:Lcom/airbnb/epoxy/Carousel;

    .line 10
    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    invoke-virtual {v3}, Lcom/airbnb/epoxy/Carousel;->getNumViewsToShowOnScreen()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, Lqi/a;->b(F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    :cond_1
    invoke-virtual {v2}, Landroidx/recyclerview/widget/x;->g()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    iget-object v2, v2, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 26
    .line 27
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    sub-int/2addr v3, v2

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    div-int v10, v3, v0

    .line 38
    .line 39
    iget-object v4, p0, Lc8/e;->i:Landroid/widget/Scroller;

    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    const-string v3, "mScroller"

    .line 43
    .line 44
    if-eqz v4, :cond_4

    .line 45
    .line 46
    neg-int v9, v10

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v6, 0x0

    .line 49
    const/4 v11, 0x0

    .line 50
    const/4 v12, 0x0

    .line 51
    move v7, p1

    .line 52
    move v8, p2

    .line 53
    invoke-virtual/range {v4 .. v12}, Landroid/widget/Scroller;->fling(IIIIIIII)V

    .line 54
    .line 55
    .line 56
    iget-object p1, p0, Lc8/e;->i:Landroid/widget/Scroller;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    invoke-virtual {p1}, Landroid/widget/Scroller;->getFinalX()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    const/4 p2, 0x0

    .line 65
    aput p1, v1, p2

    .line 66
    .line 67
    iget-object p0, p0, Lc8/e;->i:Landroid/widget/Scroller;

    .line 68
    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    invoke-virtual {p0}, Landroid/widget/Scroller;->getFinalY()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    aput p0, v1, v2

    .line 76
    .line 77
    return-object v1

    .line 78
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v0

    .line 82
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_4
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    throw v0
.end method

.method public final e(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/RecyclerView$y;
    .locals 2

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView$y$b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/G;->e(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/RecyclerView$y;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Lc8/e;->h:Landroid/content/Context;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    new-instance v1, Lc8/e$a;

    .line 15
    .line 16
    invoke-direct {v1, p0, p1, v0}, Lc8/e$a;-><init>(Lc8/e;Landroidx/recyclerview/widget/RecyclerView$n;Landroid/content/Context;)V

    .line 17
    .line 18
    .line 19
    return-object v1

    .line 20
    :cond_1
    const-string p0, "mCtx"

    .line 21
    .line 22
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    throw p0
.end method

.method public final f(Landroidx/recyclerview/widget/RecyclerView$n;)Landroid/view/View;
    .locals 8

    .line 1
    invoke-virtual {p0, p1}, Lc8/g;->n(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_0
    instance-of v3, p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    if-eqz v3, :cond_3

    .line 17
    .line 18
    move-object v3, p1

    .line 19
    check-cast v3, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 20
    .line 21
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    const/4 v6, 0x1

    .line 26
    sub-int/2addr v5, v6

    .line 27
    const/4 v7, -0x1

    .line 28
    invoke-virtual {v3, v5, v7, v6, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;->h1(IIZZ)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    if-nez v5, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    :goto_0
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    sub-int/2addr v5, v6

    .line 44
    if-ne v7, v5, :cond_2

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    sub-int/2addr v7, v6

    .line 56
    if-ne v5, v7, :cond_3

    .line 57
    .line 58
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 59
    .line 60
    .line 61
    move-result v5

    .line 62
    invoke-virtual {v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->f1()I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    if-ne v5, v3, :cond_3

    .line 67
    .line 68
    :goto_1
    return-object v2

    .line 69
    :cond_3
    move-object v3, v0

    .line 70
    check-cast v3, Landroidx/recyclerview/widget/x;

    .line 71
    .line 72
    iget-object v3, v3, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 73
    .line 74
    invoke-virtual {v3}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    invoke-virtual {v0}, Landroidx/recyclerview/widget/z;->g()I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const v5, 0x7fffffff

    .line 83
    .line 84
    .line 85
    :goto_2
    if-ge v4, v1, :cond_6

    .line 86
    .line 87
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    if-eqz v6, :cond_5

    .line 92
    .line 93
    iget-boolean v7, p0, Lc8/e;->k:Z

    .line 94
    .line 95
    if-nez v7, :cond_4

    .line 96
    .line 97
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    sub-int/2addr v7, v3

    .line 102
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 103
    .line 104
    .line 105
    move-result v7

    .line 106
    if-ge v7, v5, :cond_5

    .line 107
    .line 108
    :goto_3
    move-object v2, v6

    .line 109
    move v5, v7

    .line 110
    goto :goto_4

    .line 111
    :cond_4
    invoke-virtual {v6}, Landroid/view/View;->getRight()I

    .line 112
    .line 113
    .line 114
    move-result v7

    .line 115
    sub-int/2addr v7, v0

    .line 116
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 117
    .line 118
    .line 119
    move-result v7

    .line 120
    if-ge v7, v5, :cond_5

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_5
    :goto_4
    add-int/lit8 v4, v4, 0x1

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_6
    return-object v2
.end method

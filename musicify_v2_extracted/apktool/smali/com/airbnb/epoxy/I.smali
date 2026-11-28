.class public abstract Lcom/airbnb/epoxy/I;
.super Landroidx/recyclerview/widget/p$d;
.source "MusicApp"


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "current"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "target"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 17
    .line 18
    check-cast p3, Lcom/airbnb/epoxy/J;

    .line 19
    .line 20
    check-cast p0, Lcom/airbnb/epoxy/C;

    .line 21
    .line 22
    invoke-virtual {p3}, Lcom/airbnb/epoxy/J;->s()V

    .line 23
    .line 24
    .line 25
    iget-object p1, p3, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method public final b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/ArrayList;II)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 1

    .line 1
    const-string v0, "selected"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dropTargets"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/p$d;->b(Landroidx/recyclerview/widget/RecyclerView$D;Ljava/util/ArrayList;II)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    instance-of p1, p0, Lcom/airbnb/epoxy/J;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    check-cast p0, Lcom/airbnb/epoxy/J;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return-object p0
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2}, Lcom/airbnb/epoxy/I;->u(Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final f(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    const-string p0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 7
    .line 8
    return-void
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
    .locals 2

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    check-cast p0, Lcom/airbnb/epoxy/C;

    .line 14
    .line 15
    invoke-virtual {p2}, Lcom/airbnb/epoxy/J;->s()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p2, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/airbnb/epoxy/C;->f:Lcom/airbnb/epoxy/J;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, Lcom/airbnb/epoxy/C;->g:Lcom/airbnb/epoxy/J;

    .line 25
    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    const v1, 0x7f0a0367

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 45
    .line 46
    .line 47
    invoke-interface {p0}, Lcom/airbnb/epoxy/g;->z()I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    return p0

    .line 52
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public final i(Landroidx/recyclerview/widget/RecyclerView$D;)F
    .locals 1

    .line 1
    const-string v0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/I;->v(Lcom/airbnb/epoxy/J;)F

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p3, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    invoke-virtual/range {p0 .. p7}, Lcom/airbnb/epoxy/I;->w(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;FFIZ)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final p(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FIZ)V
    .locals 0

    .line 1
    const-string p0, "c"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p0, p3, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    check-cast p3, Lcom/airbnb/epoxy/J;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p3, 0x0

    .line 19
    :goto_0
    const-string p0, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder"

    .line 20
    .line 21
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 2

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    check-cast p3, Lcom/airbnb/epoxy/J;

    .line 14
    .line 15
    check-cast p0, Lcom/airbnb/epoxy/C;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/airbnb/epoxy/C;->d:Lcom/airbnb/epoxy/r;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 26
    .line 27
    .line 28
    move-result p3

    .line 29
    invoke-virtual {p1, v0, p3}, Lcom/airbnb/epoxy/r;->moveModel(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2}, Lcom/airbnb/epoxy/J;->s()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p2, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 42
    .line 43
    iget-object p2, p2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 44
    .line 45
    invoke-virtual {p0, v0, p3, p2, p1}, Lcom/airbnb/epoxy/C;->C(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    new-instance p2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    const-string p3, "A model was dragged that is not a valid target: "

    .line 55
    .line 56
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0

    .line 74
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 75
    .line 76
    const-string p1, "A controller must be provided in the constructor if dragging is enabled"

    .line 77
    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p0
.end method

.method public final r(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;ILandroidx/recyclerview/widget/RecyclerView$D;III)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    check-cast p2, Lcom/airbnb/epoxy/J;

    .line 12
    .line 13
    check-cast p4, Lcom/airbnb/epoxy/J;

    .line 14
    .line 15
    invoke-super/range {p0 .. p7}, Landroidx/recyclerview/widget/p$d;->r(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;ILandroidx/recyclerview/widget/RecyclerView$D;III)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 5

    .line 1
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 2
    .line 3
    check-cast p0, Lcom/airbnb/epoxy/C;

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 27
    .line 28
    const v4, 0x7f0a0367

    .line 29
    .line 30
    .line 31
    invoke-virtual {v2, v4, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    if-ne p2, v2, :cond_0

    .line 36
    .line 37
    iput-object p1, p0, Lcom/airbnb/epoxy/C;->g:Lcom/airbnb/epoxy/J;

    .line 38
    .line 39
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0, v0, v1, p1}, Lcom/airbnb/epoxy/C;->G(Lcom/airbnb/epoxy/w;Landroid/view/View;I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :cond_0
    const/4 v0, 0x2

    .line 48
    if-ne p2, v0, :cond_4

    .line 49
    .line 50
    iput-object p1, p0, Lcom/airbnb/epoxy/C;->f:Lcom/airbnb/epoxy/J;

    .line 51
    .line 52
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/airbnb/epoxy/C;->B()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    .line 63
    const-string p2, "A model was selected that is not a valid target: "

    .line 64
    .line 65
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    throw p0

    .line 83
    :cond_2
    iget-object p1, p0, Lcom/airbnb/epoxy/C;->f:Lcom/airbnb/epoxy/J;

    .line 84
    .line 85
    const/4 p2, 0x0

    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 89
    .line 90
    .line 91
    iget-object p1, p0, Lcom/airbnb/epoxy/C;->f:Lcom/airbnb/epoxy/J;

    .line 92
    .line 93
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/airbnb/epoxy/C;->A()V

    .line 96
    .line 97
    .line 98
    iput-object p2, p0, Lcom/airbnb/epoxy/C;->f:Lcom/airbnb/epoxy/J;

    .line 99
    .line 100
    return-void

    .line 101
    :cond_3
    iget-object p1, p0, Lcom/airbnb/epoxy/C;->g:Lcom/airbnb/epoxy/J;

    .line 102
    .line 103
    if-eqz p1, :cond_4

    .line 104
    .line 105
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/airbnb/epoxy/C;->g:Lcom/airbnb/epoxy/J;

    .line 109
    .line 110
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 111
    .line 112
    invoke-virtual {p0}, Lcom/airbnb/epoxy/C;->F()V

    .line 113
    .line 114
    .line 115
    iput-object p2, p0, Lcom/airbnb/epoxy/C;->g:Lcom/airbnb/epoxy/J;

    .line 116
    .line 117
    :cond_4
    return-void
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 3

    .line 1
    const-string v0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/airbnb/epoxy/J;

    .line 7
    .line 8
    check-cast p0, Lcom/airbnb/epoxy/C;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/airbnb/epoxy/J;->s()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p1, Lcom/airbnb/epoxy/J;->u:Lcom/airbnb/epoxy/w;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-virtual {p0, v0}, Lcom/airbnb/epoxy/C;->y(Lcom/airbnb/epoxy/w;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {p0, v1, p2, p1, v0}, Lcom/airbnb/epoxy/C;->D(IILandroid/view/View;Lcom/airbnb/epoxy/w;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    new-instance p1, Ljava/lang/StringBuilder;

    .line 34
    .line 35
    const-string p2, "A model was swiped that is not a valid target: "

    .line 36
    .line 37
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public u(Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;)V
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public v(Lcom/airbnb/epoxy/J;)F
    .locals 0

    .line 1
    const-string p0, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/high16 p0, 0x3f000000    # 0.5f

    .line 7
    .line 8
    return p0
.end method

.method public w(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lcom/airbnb/epoxy/J;FFIZ)V
    .locals 1

    .line 1
    const-string v0, "c"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewHolder"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-super/range {p0 .. p7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

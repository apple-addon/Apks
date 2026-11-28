.class public final Lׅ/ra1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final synthetic В:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method public synthetic constructor <init>(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public A(II)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ls0;->t()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    const/4 v4, 0x1

    .line 12
    if-ge v3, v1, :cond_1

    .line 13
    .line 14
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 15
    .line 16
    invoke-virtual {v5, v3}, Lׅ/ls0;->s(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    if-eqz v5, :cond_0

    .line 25
    .line 26
    invoke-virtual {v5}, Lׅ/gb1;->K()Z

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-nez v6, :cond_0

    .line 31
    .line 32
    iget v6, v5, Lׅ/gb1;->B:I

    .line 33
    .line 34
    if-lt v6, p1, :cond_0

    .line 35
    .line 36
    invoke-virtual {v5, p2, v2}, Lׅ/gb1;->у(IZ)V

    .line 37
    .line 38
    .line 39
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 40
    .line 41
    iput-boolean v4, v5, Lׅ/eb1;->Х:Z

    .line 42
    .line 43
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 47
    .line 48
    iget-object v1, v1, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v3

    .line 54
    const/4 v5, 0x0

    .line 55
    :goto_1
    if-ge v5, v3, :cond_3

    .line 56
    .line 57
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Lׅ/gb1;

    .line 62
    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    iget v7, v6, Lׅ/gb1;->B:I

    .line 66
    .line 67
    if-lt v7, p1, :cond_2

    .line 68
    .line 69
    invoke-virtual {v6, p2, v2}, Lׅ/gb1;->у(IZ)V

    .line 70
    .line 71
    .line 72
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 76
    .line 77
    .line 78
    iput-boolean v4, v0, Landroidx/recyclerview/widget/RecyclerView;->V:Z

    .line 79
    .line 80
    return-void
.end method

.method public B(I)Lׅ/gb1;
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ls0;->t()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    move-object v4, v2

    .line 12
    :goto_0
    if-ge v3, v1, :cond_3

    .line 13
    .line 14
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 15
    .line 16
    invoke-virtual {v5, v3}, Lׅ/ls0;->s(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    if-eqz v5, :cond_2

    .line 25
    .line 26
    invoke-virtual {v5}, Lׅ/gb1;->Х()Z

    .line 27
    .line 28
    .line 29
    move-result v6

    .line 30
    if-nez v6, :cond_2

    .line 31
    .line 32
    iget v6, v5, Lׅ/gb1;->B:I

    .line 33
    .line 34
    if-eq v6, p1, :cond_0

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    iget-object v4, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 38
    .line 39
    iget-object v6, v5, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 40
    .line 41
    iget-object v4, v4, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v4, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_1

    .line 50
    .line 51
    move-object v4, v5

    .line 52
    goto :goto_1

    .line 53
    :cond_1
    move-object v4, v5

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_3
    :goto_2
    if-nez v4, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    iget-object p1, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 62
    .line 63
    iget-object v0, v4, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 64
    .line 65
    iget-object p1, p1, Lׅ/ls0;->x:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    :goto_3
    return-object v2

    .line 76
    :cond_5
    return-object v4
.end method

.method public X(Lׅ/gb1;Lׅ/sf0;Lׅ/sf0;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lׅ/cb1;->у(Lׅ/gb1;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->х(Lׅ/gb1;)V

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p1, v1}, Lׅ/gb1;->setIsRecyclable(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget v4, p2, Lׅ/sf0;->B:I

    .line 21
    .line 22
    iget v5, p2, Lׅ/sf0;->А:I

    .line 23
    .line 24
    iget-object p2, p1, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 25
    .line 26
    if-nez p3, :cond_0

    .line 27
    .line 28
    invoke-virtual {p2}, Landroid/view/View;->getLeft()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    :goto_0
    move v6, v1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    iget v1, p3, Lׅ/sf0;->B:I

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :goto_1
    if-nez p3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    :goto_2
    move v7, p3

    .line 44
    goto :goto_3

    .line 45
    :cond_1
    iget p3, p3, Lׅ/sf0;->А:I

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :goto_3
    invoke-virtual {p1}, Lׅ/gb1;->Х()Z

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    if-nez p3, :cond_2

    .line 53
    .line 54
    if-ne v4, v6, :cond_3

    .line 55
    .line 56
    if-eq v5, v7, :cond_2

    .line 57
    .line 58
    goto :goto_4

    .line 59
    :cond_2
    move-object v3, p1

    .line 60
    goto :goto_5

    .line 61
    :cond_3
    :goto_4
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result p3

    .line 65
    add-int/2addr p3, v6

    .line 66
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    add-int/2addr v1, v7

    .line 71
    invoke-virtual {p2, v6, v7, p3, v1}, Landroid/view/View;->layout(IIII)V

    .line 72
    .line 73
    .line 74
    move-object v3, p1

    .line 75
    invoke-virtual/range {v2 .. v7}, Lׅ/zr;->B(Lׅ/gb1;IIII)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    goto :goto_6

    .line 80
    :goto_5
    invoke-virtual {v2, v3}, Lׅ/zr;->K(Lׅ/gb1;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, v2, Lׅ/zr;->x:Ljava/util/ArrayList;

    .line 84
    .line 85
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    :goto_6
    if-eqz p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t()V

    .line 92
    .line 93
    .line 94
    :cond_4
    return-void
.end method

.method public x(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    iget-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->О:Lׅ/ta1;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public А(IILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ls0;->t()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr p2, p1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    const/4 v3, 0x2

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ge v2, v1, :cond_5

    .line 14
    .line 15
    iget-object v5, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 16
    .line 17
    invoke-virtual {v5, v2}, Lׅ/ls0;->s(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v5

    .line 21
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    if-eqz v6, :cond_4

    .line 26
    .line 27
    invoke-virtual {v6}, Lׅ/gb1;->K()Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    if-eqz v7, :cond_0

    .line 32
    .line 33
    goto :goto_2

    .line 34
    :cond_0
    iget v7, v6, Lׅ/gb1;->B:I

    .line 35
    .line 36
    if-lt v7, p1, :cond_4

    .line 37
    .line 38
    if-ge v7, p2, :cond_4

    .line 39
    .line 40
    invoke-virtual {v6, v3}, Lׅ/gb1;->В(I)V

    .line 41
    .line 42
    .line 43
    const/16 v3, 0x400

    .line 44
    .line 45
    if-nez p3, :cond_1

    .line 46
    .line 47
    invoke-virtual {v6, v3}, Lׅ/gb1;->В(I)V

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    iget v7, v6, Lׅ/gb1;->x:I

    .line 52
    .line 53
    and-int/2addr v3, v7

    .line 54
    if-nez v3, :cond_3

    .line 55
    .line 56
    iget-object v3, v6, Lׅ/gb1;->y:Ljava/util/ArrayList;

    .line 57
    .line 58
    if-nez v3, :cond_2

    .line 59
    .line 60
    new-instance v3, Ljava/util/ArrayList;

    .line 61
    .line 62
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 63
    .line 64
    .line 65
    iput-object v3, v6, Lׅ/gb1;->y:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-static {v3}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    iput-object v3, v6, Lׅ/gb1;->у:Ljava/util/List;

    .line 72
    .line 73
    :cond_2
    iget-object v3, v6, Lׅ/gb1;->y:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-virtual {v3, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    :cond_3
    :goto_1
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    check-cast v3, Lׅ/ab1;

    .line 83
    .line 84
    iput-boolean v4, v3, Lׅ/ab1;->А:Z

    .line 85
    .line 86
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_5
    iget-object p3, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 90
    .line 91
    iget-object v1, p3, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    sub-int/2addr v2, v4

    .line 98
    :goto_3
    if-ltz v2, :cond_8

    .line 99
    .line 100
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    check-cast v5, Lׅ/gb1;

    .line 105
    .line 106
    if-nez v5, :cond_6

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_6
    iget v6, v5, Lׅ/gb1;->B:I

    .line 110
    .line 111
    if-lt v6, p1, :cond_7

    .line 112
    .line 113
    if-ge v6, p2, :cond_7

    .line 114
    .line 115
    invoke-virtual {v5, v3}, Lׅ/gb1;->В(I)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p3, v2}, Lׅ/cb1;->х(I)V

    .line 119
    .line 120
    .line 121
    :cond_7
    :goto_4
    add-int/lit8 v2, v2, -0x1

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_8
    iput-boolean v4, v0, Landroidx/recyclerview/widget/RecyclerView;->W:Z

    .line 125
    .line 126
    return-void
.end method

.method public В(Lׅ/a3;)V
    .locals 3

    .line 1
    iget v0, p1, Lׅ/a3;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    if-eq v0, v1, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 20
    .line 21
    iget v1, p1, Lׅ/a3;->B:I

    .line 22
    .line 23
    iget p1, p1, Lׅ/a3;->A:I

    .line 24
    .line 25
    invoke-virtual {v0, v1, p1}, Lׅ/za1;->z(II)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 30
    .line 31
    iget v1, p1, Lׅ/a3;->B:I

    .line 32
    .line 33
    iget p1, p1, Lׅ/a3;->A:I

    .line 34
    .line 35
    invoke-virtual {v0, v1, p1}, Lׅ/za1;->E(II)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 40
    .line 41
    iget v1, p1, Lׅ/a3;->B:I

    .line 42
    .line 43
    iget p1, p1, Lׅ/a3;->A:I

    .line 44
    .line 45
    invoke-virtual {v0, v1, p1}, Lׅ/za1;->D(II)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_3
    iget-object v0, v2, Landroidx/recyclerview/widget/RecyclerView;->O:Lׅ/za1;

    .line 50
    .line 51
    iget v1, p1, Lׅ/a3;->B:I

    .line 52
    .line 53
    iget p1, p1, Lׅ/a3;->A:I

    .line 54
    .line 55
    invoke-virtual {v0, v1, p1}, Lׅ/za1;->v(II)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public Х(Lׅ/gb1;Lׅ/sf0;Lׅ/sf0;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Lׅ/gb1;->setIsRecyclable(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->t:Lׅ/zr;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget v3, p2, Lׅ/sf0;->B:I

    .line 15
    .line 16
    iget v5, p3, Lׅ/sf0;->B:I

    .line 17
    .line 18
    if-ne v3, v5, :cond_1

    .line 19
    .line 20
    iget v2, p2, Lׅ/sf0;->А:I

    .line 21
    .line 22
    iget v4, p3, Lׅ/sf0;->А:I

    .line 23
    .line 24
    if-eq v2, v4, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v2, p1

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    :goto_0
    iget v4, p2, Lׅ/sf0;->А:I

    .line 30
    .line 31
    iget v6, p3, Lׅ/sf0;->А:I

    .line 32
    .line 33
    move-object v2, p1

    .line 34
    invoke-virtual/range {v1 .. v6}, Lׅ/zr;->B(Lׅ/gb1;IIII)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    goto :goto_2

    .line 39
    :goto_1
    invoke-virtual {v1, v2}, Lׅ/zr;->K(Lׅ/gb1;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, v2, Lׅ/gb1;->itemView:Landroid/view/View;

    .line 43
    .line 44
    const/4 p2, 0x0

    .line 45
    invoke-virtual {p1, p2}, Landroid/view/View;->setAlpha(F)V

    .line 46
    .line 47
    .line 48
    iget-object p1, v1, Lׅ/zr;->y:Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    :goto_2
    if-eqz p1, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->t()V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public х(II)V
    .locals 11

    .line 1
    iget-object v0, p0, Lׅ/ra1;->В:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 4
    .line 5
    invoke-virtual {v1}, Lׅ/ls0;->t()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, -0x1

    .line 10
    const/4 v3, 0x1

    .line 11
    if-ge p1, p2, :cond_0

    .line 12
    .line 13
    move v4, p1

    .line 14
    move v5, p2

    .line 15
    const/4 v6, -0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v5, p1

    .line 18
    move v4, p2

    .line 19
    const/4 v6, 0x1

    .line 20
    :goto_0
    const/4 v7, 0x0

    .line 21
    const/4 v8, 0x0

    .line 22
    :goto_1
    if-ge v8, v1, :cond_4

    .line 23
    .line 24
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->K:Lׅ/ls0;

    .line 25
    .line 26
    invoke-virtual {v9, v8}, Lׅ/ls0;->s(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v9

    .line 30
    invoke-static {v9}, Landroidx/recyclerview/widget/RecyclerView;->f(Landroid/view/View;)Lׅ/gb1;

    .line 31
    .line 32
    .line 33
    move-result-object v9

    .line 34
    if-eqz v9, :cond_3

    .line 35
    .line 36
    iget v10, v9, Lׅ/gb1;->B:I

    .line 37
    .line 38
    if-lt v10, v4, :cond_3

    .line 39
    .line 40
    if-le v10, v5, :cond_1

    .line 41
    .line 42
    goto :goto_3

    .line 43
    :cond_1
    if-ne v10, p1, :cond_2

    .line 44
    .line 45
    sub-int v10, p2, p1

    .line 46
    .line 47
    invoke-virtual {v9, v10, v7}, Lׅ/gb1;->у(IZ)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v9, v6, v7}, Lׅ/gb1;->у(IZ)V

    .line 52
    .line 53
    .line 54
    :goto_2
    iget-object v9, v0, Landroidx/recyclerview/widget/RecyclerView;->T:Lׅ/eb1;

    .line 55
    .line 56
    iput-boolean v3, v9, Lׅ/eb1;->Х:Z

    .line 57
    .line 58
    :cond_3
    :goto_3
    add-int/lit8 v8, v8, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    iget-object v1, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Lׅ/cb1;

    .line 62
    .line 63
    iget-object v1, v1, Lׅ/cb1;->А:Ljava/util/ArrayList;

    .line 64
    .line 65
    if-ge p1, p2, :cond_5

    .line 66
    .line 67
    move v4, p1

    .line 68
    move v5, p2

    .line 69
    goto :goto_4

    .line 70
    :cond_5
    move v5, p1

    .line 71
    move v4, p2

    .line 72
    const/4 v2, 0x1

    .line 73
    :goto_4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    const/4 v8, 0x0

    .line 78
    :goto_5
    if-ge v8, v6, :cond_9

    .line 79
    .line 80
    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v9

    .line 84
    check-cast v9, Lׅ/gb1;

    .line 85
    .line 86
    if-eqz v9, :cond_8

    .line 87
    .line 88
    iget v10, v9, Lׅ/gb1;->B:I

    .line 89
    .line 90
    if-lt v10, v4, :cond_8

    .line 91
    .line 92
    if-le v10, v5, :cond_6

    .line 93
    .line 94
    goto :goto_6

    .line 95
    :cond_6
    if-ne v10, p1, :cond_7

    .line 96
    .line 97
    sub-int v10, p2, p1

    .line 98
    .line 99
    invoke-virtual {v9, v10, v7}, Lׅ/gb1;->у(IZ)V

    .line 100
    .line 101
    .line 102
    goto :goto_6

    .line 103
    :cond_7
    invoke-virtual {v9, v2, v7}, Lׅ/gb1;->у(IZ)V

    .line 104
    .line 105
    .line 106
    :cond_8
    :goto_6
    add-int/lit8 v8, v8, 0x1

    .line 107
    .line 108
    goto :goto_5

    .line 109
    :cond_9
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->requestLayout()V

    .line 110
    .line 111
    .line 112
    iput-boolean v3, v0, Landroidx/recyclerview/widget/RecyclerView;->V:Z

    .line 113
    .line 114
    return-void
.end method

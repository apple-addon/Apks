.class public Lc8/g;
.super Landroidx/recyclerview/widget/u;
.source "MusicApp"


# instance fields
.field public f:Landroidx/recyclerview/widget/y;

.field public g:Landroidx/recyclerview/widget/x;


# virtual methods
.method public final g(Landroidx/recyclerview/widget/RecyclerView$n;II)I
    .locals 9

    .line 1
    instance-of v0, p1, Landroidx/recyclerview/widget/RecyclerView$y$b;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_5

    .line 7
    .line 8
    :cond_0
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/u;->f(Landroidx/recyclerview/widget/RecyclerView$n;)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-nez v3, :cond_2

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_2
    invoke-static {v3}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 25
    .line 26
    .line 27
    move-result v3

    .line 28
    if-ne v3, v1, :cond_3

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_3
    const/4 v4, 0x0

    .line 33
    if-eqz v0, :cond_4

    .line 34
    .line 35
    move-object v0, p1

    .line 36
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$y$b;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_4
    move-object v0, v4

    .line 40
    :goto_0
    if-eqz v0, :cond_12

    .line 41
    .line 42
    add-int/lit8 v5, v2, -0x1

    .line 43
    .line 44
    invoke-interface {v0, v5}, Landroidx/recyclerview/widget/RecyclerView$y$b;->a(I)Landroid/graphics/PointF;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    goto/16 :goto_5

    .line 51
    .line 52
    :cond_5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->r()Z

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    const/4 v7, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    if-eqz v6, :cond_6

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Lc8/g;->n(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/z;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {p0, p1, v6, p2, v8}, Lc8/g;->m(Landroidx/recyclerview/widget/RecyclerView$n;Landroidx/recyclerview/widget/z;II)I

    .line 65
    .line 66
    .line 67
    move-result p2

    .line 68
    iget v6, v0, Landroid/graphics/PointF;->x:F

    .line 69
    .line 70
    cmpg-float v6, v6, v7

    .line 71
    .line 72
    if-gez v6, :cond_7

    .line 73
    .line 74
    neg-int p2, p2

    .line 75
    goto :goto_1

    .line 76
    :cond_6
    move p2, v8

    .line 77
    :cond_7
    :goto_1
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->s()Z

    .line 78
    .line 79
    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_a

    .line 82
    .line 83
    iget-object v6, p0, Lc8/g;->f:Landroidx/recyclerview/widget/y;

    .line 84
    .line 85
    if-eqz v6, :cond_8

    .line 86
    .line 87
    iget-object v6, v6, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 88
    .line 89
    if-eq v6, p1, :cond_9

    .line 90
    .line 91
    :cond_8
    new-instance v6, Landroidx/recyclerview/widget/y;

    .line 92
    .line 93
    invoke-direct {v6, p1}, Landroidx/recyclerview/widget/z;-><init>(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 94
    .line 95
    .line 96
    iput-object v6, p0, Lc8/g;->f:Landroidx/recyclerview/widget/y;

    .line 97
    .line 98
    :cond_9
    iget-object v6, p0, Lc8/g;->f:Landroidx/recyclerview/widget/y;

    .line 99
    .line 100
    invoke-static {v6}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, p1, v6, v8, p3}, Lc8/g;->m(Landroidx/recyclerview/widget/RecyclerView$n;Landroidx/recyclerview/widget/z;II)I

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    iget p3, v0, Landroid/graphics/PointF;->y:F

    .line 108
    .line 109
    cmpg-float p3, p3, v7

    .line 110
    .line 111
    if-gez p3, :cond_b

    .line 112
    .line 113
    neg-int p0, p0

    .line 114
    goto :goto_2

    .line 115
    :cond_a
    move p0, v8

    .line 116
    :cond_b
    :goto_2
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->s()Z

    .line 117
    .line 118
    .line 119
    move-result p3

    .line 120
    if-eqz p3, :cond_c

    .line 121
    .line 122
    move p2, p0

    .line 123
    :cond_c
    if-nez p2, :cond_d

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_d
    instance-of p0, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 127
    .line 128
    if-eqz p0, :cond_e

    .line 129
    .line 130
    move-object v4, p1

    .line 131
    check-cast v4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 132
    .line 133
    :cond_e
    if-eqz v4, :cond_f

    .line 134
    .line 135
    iget p0, v4, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 136
    .line 137
    goto :goto_3

    .line 138
    :cond_f
    const/4 p0, 0x1

    .line 139
    :goto_3
    mul-int/2addr p2, p0

    .line 140
    add-int/2addr p2, v3

    .line 141
    if-gez p2, :cond_10

    .line 142
    .line 143
    goto :goto_4

    .line 144
    :cond_10
    move v8, p2

    .line 145
    :goto_4
    if-lt v8, v2, :cond_11

    .line 146
    .line 147
    return v5

    .line 148
    :cond_11
    return v8

    .line 149
    :cond_12
    :goto_5
    return v1
.end method

.method public final m(Landroidx/recyclerview/widget/RecyclerView$n;Landroidx/recyclerview/widget/z;II)I
    .locals 11

    .line 1
    invoke-virtual {p0, p3, p4}, Landroidx/recyclerview/widget/G;->d(II)[I

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    const/4 p4, 0x1

    .line 10
    const/4 v0, 0x0

    .line 11
    const/high16 v1, 0x3f800000    # 1.0f

    .line 12
    .line 13
    if-nez p3, :cond_0

    .line 14
    .line 15
    goto/16 :goto_2

    .line 16
    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    const v3, 0x7fffffff

    .line 19
    .line 20
    .line 21
    const/high16 v4, -0x80000000

    .line 22
    .line 23
    move v5, v0

    .line 24
    move-object v6, v2

    .line 25
    move-object v7, v6

    .line 26
    :goto_0
    if-ge v5, p3, :cond_3

    .line 27
    .line 28
    invoke-virtual {p1, v5}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v8

    .line 32
    if-eqz v8, :cond_2

    .line 33
    .line 34
    invoke-static {v8}, Landroidx/recyclerview/widget/RecyclerView$n;->V(Landroid/view/View;)I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    const/4 v10, -0x1

    .line 39
    if-eq v9, v10, :cond_2

    .line 40
    .line 41
    if-ge v9, v3, :cond_1

    .line 42
    .line 43
    move-object v6, v8

    .line 44
    move v3, v9

    .line 45
    :cond_1
    if-le v9, v4, :cond_2

    .line 46
    .line 47
    move-object v7, v8

    .line 48
    move v4, v9

    .line 49
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-eqz v6, :cond_a

    .line 53
    .line 54
    if-nez v7, :cond_4

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_4
    invoke-virtual {p2, v6}, Landroidx/recyclerview/widget/z;->e(Landroid/view/View;)I

    .line 58
    .line 59
    .line 60
    move-result p3

    .line 61
    invoke-virtual {p2, v7}, Landroidx/recyclerview/widget/z;->e(Landroid/view/View;)I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    invoke-static {p3, v5}, Ljava/lang/Math;->min(II)I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    invoke-virtual {p2, v6}, Landroidx/recyclerview/widget/z;->b(Landroid/view/View;)I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    invoke-virtual {p2, v7}, Landroidx/recyclerview/widget/z;->b(Landroid/view/View;)I

    .line 74
    .line 75
    .line 76
    move-result p2

    .line 77
    invoke-static {v5, p2}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result p2

    .line 81
    sub-int/2addr p2, p3

    .line 82
    if-nez p2, :cond_5

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_5
    instance-of p3, p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 86
    .line 87
    if-eqz p3, :cond_6

    .line 88
    .line 89
    move-object v5, p1

    .line 90
    check-cast v5, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    move-object v5, v2

    .line 94
    :goto_1
    if-eqz v5, :cond_7

    .line 95
    .line 96
    iget-object v5, v5, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 97
    .line 98
    if-eqz v5, :cond_7

    .line 99
    .line 100
    move-object v6, p1

    .line 101
    check-cast v6, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 102
    .line 103
    iget v6, v6, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 104
    .line 105
    invoke-virtual {v5, v4, v6}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    :cond_7
    if-eqz p3, :cond_8

    .line 110
    .line 111
    move-object v2, p1

    .line 112
    check-cast v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 113
    .line 114
    :cond_8
    if-eqz v2, :cond_9

    .line 115
    .line 116
    iget-object p3, v2, Landroidx/recyclerview/widget/GridLayoutManager;->n0:Landroidx/recyclerview/widget/GridLayoutManager$c;

    .line 117
    .line 118
    if-eqz p3, :cond_9

    .line 119
    .line 120
    check-cast p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 121
    .line 122
    iget p1, p1, Landroidx/recyclerview/widget/GridLayoutManager;->i0:I

    .line 123
    .line 124
    invoke-virtual {p3, v3, p1}, Landroidx/recyclerview/widget/GridLayoutManager$c;->d(II)I

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    :cond_9
    int-to-float p1, p2

    .line 129
    mul-float/2addr p1, v1

    .line 130
    sub-int/2addr v4, v3

    .line 131
    add-int/2addr v4, p4

    .line 132
    int-to-float p2, v4

    .line 133
    div-float v1, p1, p2

    .line 134
    .line 135
    :cond_a
    :goto_2
    const/4 p1, 0x0

    .line 136
    cmpg-float p1, v1, p1

    .line 137
    .line 138
    if-gtz p1, :cond_b

    .line 139
    .line 140
    return v0

    .line 141
    :cond_b
    aget p1, p0, v0

    .line 142
    .line 143
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    aget p2, p0, p4

    .line 148
    .line 149
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    if-le p1, p2, :cond_c

    .line 154
    .line 155
    aget p0, p0, v0

    .line 156
    .line 157
    goto :goto_3

    .line 158
    :cond_c
    aget p0, p0, p4

    .line 159
    .line 160
    :goto_3
    int-to-float p0, p0

    .line 161
    div-float/2addr p0, v1

    .line 162
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 163
    .line 164
    .line 165
    move-result p0

    .line 166
    return p0
.end method

.method public final n(Landroidx/recyclerview/widget/RecyclerView$n;)Landroidx/recyclerview/widget/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lc8/g;->g:Landroidx/recyclerview/widget/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/recyclerview/widget/z;->a:Landroidx/recyclerview/widget/RecyclerView$n;

    .line 6
    .line 7
    if-eq v0, p1, :cond_1

    .line 8
    .line 9
    :cond_0
    new-instance v0, Landroidx/recyclerview/widget/x;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Landroidx/recyclerview/widget/z;-><init>(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lc8/g;->g:Landroidx/recyclerview/widget/x;

    .line 15
    .line 16
    :cond_1
    iget-object p0, p0, Lc8/g;->g:Landroidx/recyclerview/widget/x;

    .line 17
    .line 18
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    return-object p0
.end method

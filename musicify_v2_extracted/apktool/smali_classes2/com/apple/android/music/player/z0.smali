.class public final Lcom/apple/android/music/player/z0;
.super Landroidx/recyclerview/widget/p$d;
.source "MusicApp"


# instance fields
.field public H:Z

.field public final d:Lea/a;

.field public final e:Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

.field public final f:Landroid/graphics/drawable/ColorDrawable;

.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:I

.field public final j:I

.field public final k:I

.field public l:Z

.field public x:I

.field public y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lea/a;Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;)V
    .locals 1

    .line 1
    const-string v0, "playerAdapter"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewModel"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Landroidx/recyclerview/widget/p$d;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 15
    .line 16
    iput-object p3, p0, Lcom/apple/android/music/player/z0;->e:Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 17
    .line 18
    new-instance p2, Landroid/graphics/drawable/ColorDrawable;

    .line 19
    .line 20
    invoke-direct {p2}, Landroid/graphics/drawable/ColorDrawable;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p2, p0, Lcom/apple/android/music/player/z0;->f:Landroid/graphics/drawable/ColorDrawable;

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const p3, 0x7f0700e6

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    float-to-int p2, p2

    .line 37
    iput p2, p0, Lcom/apple/android/music/player/z0;->h:I

    .line 38
    .line 39
    const p2, 0x7f08031b

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Lcom/apple/android/music/player/z0;->g:Landroid/graphics/drawable/Drawable;

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const p3, 0x7f070607

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    iput p2, p0, Lcom/apple/android/music/player/z0;->j:I

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const p2, 0x7f06003a

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getColor(I)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput p1, p0, Lcom/apple/android/music/player/z0;->k:I

    .line 73
    .line 74
    return-void
.end method


# virtual methods
.method public final a(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 1

    .line 1
    const-string p0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "current"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "target"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    instance-of p0, p2, Lga/k;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    instance-of p0, p3, Lga/k;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    check-cast p2, Lga/k;

    .line 26
    .line 27
    check-cast p3, Lga/k;

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    iget p2, p2, Lga/k;->w:I

    .line 31
    .line 32
    iget p3, p3, Lga/k;->w:I

    .line 33
    .line 34
    if-ne p2, p3, :cond_0

    .line 35
    .line 36
    return p0

    .line 37
    :cond_0
    const/4 v0, 0x7

    .line 38
    if-ne p2, v0, :cond_1

    .line 39
    .line 40
    const/4 p2, 0x4

    .line 41
    if-ne p3, p2, :cond_1

    .line 42
    .line 43
    return p0

    .line 44
    :cond_1
    return p1
.end method

.method public final c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V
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
    invoke-super {p0, p1, p2}, Landroidx/recyclerview/widget/p$d;->c(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 12
    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/apple/android/music/player/z0;->l:Z

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    iget p1, p0, Lcom/apple/android/music/player/z0;->x:I

    .line 19
    .line 20
    iget p2, p0, Lcom/apple/android/music/player/z0;->y:I

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, p1, p2, v1}, Lea/a;->A(IIZ)V

    .line 26
    .line 27
    .line 28
    const/4 p1, -0x1

    .line 29
    iput p1, p0, Lcom/apple/android/music/player/z0;->x:I

    .line 30
    .line 31
    iput p1, p0, Lcom/apple/android/music/player/z0;->y:I

    .line 32
    .line 33
    :cond_0
    const/4 p1, 0x0

    .line 34
    iput-boolean p1, p0, Lcom/apple/android/music/player/z0;->l:Z

    .line 35
    .line 36
    iget-boolean p2, p0, Lcom/apple/android/music/player/z0;->H:Z

    .line 37
    .line 38
    if-eqz p2, :cond_1

    .line 39
    .line 40
    iget-object p2, p0, Lcom/apple/android/music/player/z0;->e:Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;

    .line 41
    .line 42
    invoke-virtual {p2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getDataItems()Landroidx/lifecycle/MutableLiveData;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-virtual {p2}, Lcom/apple/android/music/player/queuefa/NewPlayerQueueViewModel;->getDataItems()Landroidx/lifecycle/MutableLiveData;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {v0, p2}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iput-boolean p1, p0, Lcom/apple/android/music/player/z0;->H:Z

    .line 58
    .line 59
    :cond_1
    return-void
.end method

.method public final g(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;)I
    .locals 1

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
    iget-object p0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 12
    .line 13
    iget-boolean p0, p0, Lea/a;->k:Z

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    return p1

    .line 19
    :cond_0
    instance-of p0, p2, Lga/k;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    const/16 p1, 0x30

    .line 24
    .line 25
    :cond_1
    const/4 p0, 0x3

    .line 26
    invoke-static {p0, p1}, Landroidx/recyclerview/widget/p$d;->n(II)I

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method

.method public final k(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I
    .locals 7

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-gez p3, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->e1()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 24
    .line 25
    iget v1, v1, Lea/a;->m:I

    .line 26
    .line 27
    add-int/lit8 v1, v1, -0x1

    .line 28
    .line 29
    if-ge v0, v1, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_0
    move-object v0, p0

    .line 34
    move-object v1, p1

    .line 35
    move v2, p2

    .line 36
    move v3, p3

    .line 37
    move v4, p4

    .line 38
    move-wide v5, p5

    .line 39
    invoke-super/range {v0 .. v6}, Landroidx/recyclerview/widget/p$d;->k(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0

    .line 44
    :cond_1
    move-object v0, p0

    .line 45
    move-object v1, p1

    .line 46
    move v2, p2

    .line 47
    move v3, p3

    .line 48
    move v4, p4

    .line 49
    move-wide v5, p5

    .line 50
    invoke-super/range {v0 .. v6}, Landroidx/recyclerview/widget/p$d;->k(Landroidx/recyclerview/widget/RecyclerView;IIIJ)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
.end method

.method public final l()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 2
    .line 3
    iget-boolean p0, p0, Lea/a;->k:Z

    .line 4
    .line 5
    return p0
.end method

.method public final m()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V
    .locals 8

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
    iget-object v0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 12
    .line 13
    iget v1, v0, Lea/a;->n:I

    .line 14
    .line 15
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$n;->E(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    iget-object v2, p3, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 28
    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    int-to-float v3, v3

    .line 36
    add-float/2addr v3, p5

    .line 37
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    int-to-float v1, v1

    .line 42
    cmpg-float v1, v3, v1

    .line 43
    .line 44
    if-gez v1, :cond_1

    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    const-string v1, "itemView"

    .line 49
    .line 50
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 v1, 0x1

    .line 54
    if-ne p6, v1, :cond_6

    .line 55
    .line 56
    if-eqz p7, :cond_6

    .line 57
    .line 58
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    const/4 v3, -0x1

    .line 63
    if-eq v1, v3, :cond_5

    .line 64
    .line 65
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    iget v0, v0, Lea/a;->m:I

    .line 70
    .line 71
    if-ge v1, v0, :cond_2

    .line 72
    .line 73
    goto/16 :goto_3

    .line 74
    .line 75
    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    sub-int/2addr v0, v1

    .line 84
    iget-object v1, p0, Lcom/apple/android/music/player/z0;->f:Landroid/graphics/drawable/ColorDrawable;

    .line 85
    .line 86
    const-string v3, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable"

    .line 87
    .line 88
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    const v4, 0x7f060081

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    invoke-virtual {v1, v3}, Landroid/graphics/drawable/ColorDrawable;->setColor(I)V

    .line 107
    .line 108
    .line 109
    const/4 v3, 0x0

    .line 110
    cmpg-float v3, p4, v3

    .line 111
    .line 112
    if-gez v3, :cond_3

    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    float-to-int v5, p4

    .line 119
    add-int/2addr v4, v5

    .line 120
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    invoke-virtual {v1, v4, v5, v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 137
    .line 138
    .line 139
    move-result v4

    .line 140
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 145
    .line 146
    .line 147
    move-result v6

    .line 148
    float-to-int v7, p4

    .line 149
    add-int/2addr v6, v7

    .line 150
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 151
    .line 152
    .line 153
    move-result v7

    .line 154
    invoke-virtual {v1, v4, v5, v6, v7}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 155
    .line 156
    .line 157
    :goto_1
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/ColorDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, p0, Lcom/apple/android/music/player/z0;->g:Landroid/graphics/drawable/Drawable;

    .line 161
    .line 162
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 174
    .line 175
    .line 176
    move-result v6

    .line 177
    const/4 v7, 0x2

    .line 178
    invoke-static {v0, v5, v7, v6}, LG3/f;->a(IIII)I

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    add-int/2addr v5, v0

    .line 183
    iget v6, p0, Lcom/apple/android/music/player/z0;->h:I

    .line 184
    .line 185
    if-gez v3, :cond_4

    .line 186
    .line 187
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 188
    .line 189
    .line 190
    move-result v3

    .line 191
    sub-int/2addr v3, v6

    .line 192
    sub-int/2addr v3, v4

    .line 193
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    sub-int/2addr v2, v6

    .line 198
    goto :goto_2

    .line 199
    :cond_4
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    add-int/2addr v3, v6

    .line 204
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    add-int/2addr v2, v6

    .line 209
    add-int/2addr v2, v4

    .line 210
    :goto_2
    invoke-virtual {v1, v3, v0, v2, v5}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :cond_5
    :goto_3
    return-void

    .line 218
    :cond_6
    :goto_4
    invoke-super/range {p0 .. p7}, Landroidx/recyclerview/widget/p$d;->o(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FFIZ)V

    .line 219
    .line 220
    .line 221
    return-void
.end method

.method public final p(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;FIZ)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const-string v5, "c"

    .line 11
    .line 12
    invoke-static {v1, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v5, "viewHolder"

    .line 16
    .line 17
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v2, v2, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 21
    .line 22
    const-string v5, "itemView"

    .line 23
    .line 24
    invoke-static {v2, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    move/from16 v5, p5

    .line 28
    .line 29
    if-ne v5, v4, :cond_2

    .line 30
    .line 31
    if-eqz p6, :cond_2

    .line 32
    .line 33
    invoke-virtual/range {p2 .. p2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    iget-object v6, v0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 40
    .line 41
    iget v6, v6, Lea/a;->m:I

    .line 42
    .line 43
    add-int/lit8 v6, v6, -0x1

    .line 44
    .line 45
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/RecyclerView$n;->E(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    const/4 v5, 0x0

    .line 51
    :goto_0
    if-eqz v5, :cond_1

    .line 52
    .line 53
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    int-to-float v6, v6

    .line 58
    add-float/2addr v6, v3

    .line 59
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    add-int/2addr v5, v7

    .line 68
    int-to-float v5, v5

    .line 69
    cmpg-float v5, v6, v5

    .line 70
    .line 71
    if-gez v5, :cond_1

    .line 72
    .line 73
    goto/16 :goto_1

    .line 74
    .line 75
    :cond_1
    float-to-int v3, v3

    .line 76
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 77
    .line 78
    .line 79
    move-result v5

    .line 80
    iget v6, v0, Lcom/apple/android/music/player/z0;->j:I

    .line 81
    .line 82
    sub-int/2addr v5, v6

    .line 83
    add-int/2addr v5, v3

    .line 84
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 85
    .line 86
    .line 87
    move-result v7

    .line 88
    add-int/2addr v7, v3

    .line 89
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    add-int/2addr v8, v3

    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getBottom()I

    .line 95
    .line 96
    .line 97
    move-result v9

    .line 98
    add-int/2addr v9, v6

    .line 99
    add-int/2addr v9, v3

    .line 100
    new-instance v3, Landroid/graphics/Rect;

    .line 101
    .line 102
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 107
    .line 108
    .line 109
    move-result v10

    .line 110
    invoke-direct {v3, v6, v5, v10, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 111
    .line 112
    .line 113
    new-instance v6, Landroid/graphics/Rect;

    .line 114
    .line 115
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 116
    .line 117
    .line 118
    move-result v10

    .line 119
    invoke-virtual {v2}, Landroid/view/View;->getRight()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    invoke-direct {v6, v10, v8, v2, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 124
    .line 125
    .line 126
    new-instance v11, Landroid/graphics/LinearGradient;

    .line 127
    .line 128
    int-to-float v13, v7

    .line 129
    int-to-float v15, v5

    .line 130
    iget v0, v0, Lcom/apple/android/music/player/z0;->k:I

    .line 131
    .line 132
    const/4 v2, 0x0

    .line 133
    filled-new-array {v0, v2}, [I

    .line 134
    .line 135
    .line 136
    move-result-object v16

    .line 137
    new-array v5, v4, [F

    .line 138
    .line 139
    fill-array-data v5, :array_0

    .line 140
    .line 141
    .line 142
    sget-object v18, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 143
    .line 144
    const/4 v12, 0x0

    .line 145
    const/4 v14, 0x0

    .line 146
    move-object/from16 v17, v5

    .line 147
    .line 148
    invoke-direct/range {v11 .. v18}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 149
    .line 150
    .line 151
    new-instance v5, Landroid/graphics/Paint;

    .line 152
    .line 153
    const/4 v7, 0x4

    .line 154
    invoke-direct {v5, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v5, v11}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 158
    .line 159
    .line 160
    sget-object v7, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 161
    .line 162
    invoke-virtual {v5, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v1, v3, v5}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 166
    .line 167
    .line 168
    new-instance v17, Landroid/graphics/LinearGradient;

    .line 169
    .line 170
    int-to-float v3, v8

    .line 171
    int-to-float v7, v9

    .line 172
    filled-new-array {v0, v2}, [I

    .line 173
    .line 174
    .line 175
    move-result-object v22

    .line 176
    new-array v0, v4, [F

    .line 177
    .line 178
    fill-array-data v0, :array_1

    .line 179
    .line 180
    .line 181
    move-object/from16 v24, v18

    .line 182
    .line 183
    const/16 v18, 0x0

    .line 184
    .line 185
    const/16 v20, 0x0

    .line 186
    .line 187
    move-object/from16 v23, v0

    .line 188
    .line 189
    move/from16 v19, v3

    .line 190
    .line 191
    move/from16 v21, v7

    .line 192
    .line 193
    invoke-direct/range {v17 .. v24}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 194
    .line 195
    .line 196
    move-object/from16 v0, v17

    .line 197
    .line 198
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 199
    .line 200
    .line 201
    invoke-virtual {v1, v6, v5}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 202
    .line 203
    .line 204
    :cond_2
    :goto_1
    return-void

    .line 205
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data

    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    :array_1
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public final q(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$D;Landroidx/recyclerview/widget/RecyclerView$D;)Z
    .locals 1

    .line 1
    const-string v0, "recyclerView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "source"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iput p2, p0, Lcom/apple/android/music/player/z0;->y:I

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 22
    .line 23
    const/4 p3, 0x0

    .line 24
    invoke-virtual {p0, p1, p2, p3}, Lea/a;->A(IIZ)V

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p2, v0, :cond_1

    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    if-eqz p1, :cond_1

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    iput-boolean p2, p0, Lcom/apple/android/music/player/z0;->l:Z

    .line 20
    .line 21
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    iput p1, p0, Lcom/apple/android/music/player/z0;->x:I

    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final t(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 2

    .line 1
    const-string p2, "viewHolder"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$D;->c()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iget-object p0, p0, Lcom/apple/android/music/player/z0;->d:Lea/a;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/v;->w(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lfa/a;

    .line 17
    .line 18
    instance-of p2, p1, Lfa/e;

    .line 19
    .line 20
    if-eqz p2, :cond_0

    .line 21
    .line 22
    check-cast p1, Lfa/e;

    .line 23
    .line 24
    iget-object p1, p1, Lfa/e;->b:Lz3/w;

    .line 25
    .line 26
    iget-object p0, p0, Lea/a;->g:Lcom/apple/android/music/player/e1;

    .line 27
    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object p1, p1, Lz3/w;->d:Lz3/y;

    .line 32
    .line 33
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 34
    .line 35
    invoke-interface {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-eqz p1, :cond_0

    .line 40
    .line 41
    if-eqz p0, :cond_0

    .line 42
    .line 43
    const-string p2, "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 46
    .line 47
    .line 48
    move-result-wide p1

    .line 49
    new-instance v0, Landroid/os/Bundle;

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(I)V

    .line 53
    .line 54
    .line 55
    const-string v1, "com.apple.android.music.playback.command.ARGUMENT_PLAYBACK_QUEUE_ID"

    .line 56
    .line 57
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 58
    .line 59
    .line 60
    new-instance p1, LJ4/r4;

    .line 61
    .line 62
    const-string p2, "com.apple.android.music.playback.command.REMOVE_QUEUE_ITEM"

    .line 63
    .line 64
    invoke-direct {p1, p2, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, p1, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 68
    .line 69
    .line 70
    :cond_0
    return-void
.end method

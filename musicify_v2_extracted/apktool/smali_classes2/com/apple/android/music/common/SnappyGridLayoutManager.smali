.class public Lcom/apple/android/music/common/SnappyGridLayoutManager;
.super Landroidx/recyclerview/widget/RecyclerView$n;
.source "MusicApp"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final synthetic Y:I


# instance fields
.field public M:I

.field public Q:I

.field public T:I

.field public U:Z

.field public V:Z

.field public W:Ljava/lang/Integer;

.field public X:Lcom/apple/android/music/common/x0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-wide v0, 0x3fe8f5c28f5c28f6L    # 0.78

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 7
    .line 8
    .line 9
    const-wide v0, 0x3feccccccccccccdL    # 0.9

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final F()Landroidx/recyclerview/widget/RecyclerView$o;
    .locals 2

    .line 1
    new-instance p0, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    const/4 v1, -0x2

    .line 5
    invoke-direct {p0, v0, v1}, Landroidx/recyclerview/widget/RecyclerView$o;-><init>(II)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public final G0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)I
    .locals 8

    .line 1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_4

    .line 9
    :cond_0
    iget v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    move v3, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v3, v1

    .line 17
    :goto_0
    div-int v4, v1, v1

    .line 18
    .line 19
    add-int/2addr v4, v0

    .line 20
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-lt v4, v0, :cond_2

    .line 25
    .line 26
    move v0, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_2
    move v0, v1

    .line 29
    :goto_1
    if-eqz v3, :cond_3

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    goto :goto_4

    .line 34
    :cond_3
    xor-int/lit8 v4, v3, 0x1

    .line 35
    .line 36
    if-eqz v0, :cond_4

    .line 37
    .line 38
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    sub-int/2addr v5, v2

    .line 43
    goto :goto_2

    .line 44
    :cond_4
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    add-int/lit8 v5, v2, -0x2

    .line 49
    .line 50
    :goto_2
    invoke-virtual {p0, v5}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {p0, v4}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    neg-int v5, p1

    .line 59
    if-lez p1, :cond_5

    .line 60
    .line 61
    if-eqz v0, :cond_6

    .line 62
    .line 63
    if-eqz v2, :cond_6

    .line 64
    .line 65
    iget v6, p0, Landroidx/recyclerview/widget/RecyclerView$n;->H:I

    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingRight()I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    sub-int/2addr v6, v7

    .line 72
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    sub-int/2addr v6, v7

    .line 77
    invoke-static {v2}, Landroidx/recyclerview/widget/RecyclerView$n;->R(Landroid/view/View;)I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    sub-int/2addr v6, v2

    .line 82
    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    goto :goto_3

    .line 87
    :cond_5
    if-eqz v3, :cond_6

    .line 88
    .line 89
    if-eqz v4, :cond_6

    .line 90
    .line 91
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView$n;->O(Landroid/view/View;)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    neg-int v2, v2

    .line 96
    invoke-static {v5, v2}, Ljava/lang/Math;->min(II)I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    :cond_6
    :goto_3
    if-nez v5, :cond_7

    .line 101
    .line 102
    :goto_4
    return v1

    .line 103
    :cond_7
    invoke-virtual {p0, v5}, Landroidx/recyclerview/widget/RecyclerView$n;->d0(I)V

    .line 104
    .line 105
    .line 106
    const v1, 0x3c23d70a    # 0.01f

    .line 107
    .line 108
    .line 109
    if-ltz p1, :cond_8

    .line 110
    .line 111
    if-nez v0, :cond_9

    .line 112
    .line 113
    if-eqz v4, :cond_9

    .line 114
    .line 115
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView$n;->O(Landroid/view/View;)I

    .line 116
    .line 117
    .line 118
    move-result p1

    .line 119
    iget v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 120
    .line 121
    int-to-float v0, v0

    .line 122
    mul-float/2addr v0, v1

    .line 123
    float-to-int v0, v0

    .line 124
    neg-int v0, v0

    .line 125
    if-ge p1, v0, :cond_9

    .line 126
    .line 127
    const/4 p1, -0x2

    .line 128
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/common/SnappyGridLayoutManager;->U0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_8
    if-nez v3, :cond_9

    .line 133
    .line 134
    if-eqz v4, :cond_9

    .line 135
    .line 136
    invoke-static {v4}, Landroidx/recyclerview/widget/RecyclerView$n;->O(Landroid/view/View;)I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    iget v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 141
    .line 142
    int-to-float v0, v0

    .line 143
    mul-float/2addr v0, v1

    .line 144
    float-to-int v0, v0

    .line 145
    if-le p1, v0, :cond_9

    .line 146
    .line 147
    const/4 p1, -0x1

    .line 148
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/common/SnappyGridLayoutManager;->U0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 149
    .line 150
    .line 151
    :cond_9
    :goto_5
    neg-int p0, v5

    .line 152
    return p0
.end method

.method public final R0(Landroidx/recyclerview/widget/RecyclerView;I)V
    .locals 1

    .line 1
    if-gez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$n;->E(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 16
    .line 17
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->O(Landroid/view/View;)I

    .line 18
    .line 19
    .line 20
    iget v0, v0, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 21
    .line 22
    invoke-static {p1}, Landroidx/recyclerview/widget/RecyclerView$n;->R(Landroid/view/View;)I

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingLeft()I

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->getPaddingRight()I

    .line 29
    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    :cond_1
    const/4 p0, 0x0

    .line 38
    throw p0
.end method

.method public final U0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x3

    .line 3
    const/4 v2, 0x1

    .line 4
    if-eq p1, v1, :cond_7

    .line 5
    .line 6
    const/4 v1, -0x2

    .line 7
    if-eq p1, v1, :cond_4

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq p1, v1, :cond_0

    .line 11
    .line 12
    move p1, v0

    .line 13
    goto/16 :goto_5

    .line 14
    .line 15
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 16
    .line 17
    sub-int/2addr p1, v2

    .line 18
    iput p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    iget v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 23
    .line 24
    sub-int/2addr v1, v2

    .line 25
    iput v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 26
    .line 27
    :cond_1
    div-int v1, v0, v0

    .line 28
    .line 29
    add-int/2addr v1, p1

    .line 30
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-ge v1, p1, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    move v2, v0

    .line 38
    :goto_0
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 47
    .line 48
    if-nez v1, :cond_3

    .line 49
    .line 50
    move v1, v0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    iget v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 53
    .line 54
    :goto_1
    sub-int/2addr p1, v1

    .line 55
    goto :goto_5

    .line 56
    :cond_4
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 57
    .line 58
    if-lez p1, :cond_5

    .line 59
    .line 60
    iget v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 61
    .line 62
    add-int/2addr v1, v2

    .line 63
    iput v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 64
    .line 65
    :cond_5
    add-int/2addr p1, v2

    .line 66
    iput p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 67
    .line 68
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 69
    .line 70
    if-eqz p1, :cond_6

    .line 71
    .line 72
    move p1, v2

    .line 73
    goto :goto_2

    .line 74
    :cond_6
    move p1, v0

    .line 75
    :goto_2
    invoke-virtual {p0, v2}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    move v2, p1

    .line 84
    move p1, v1

    .line 85
    goto :goto_5

    .line 86
    :cond_7
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 87
    .line 88
    if-nez p1, :cond_8

    .line 89
    .line 90
    :goto_3
    move p1, v0

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iget-object v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->W:Ljava/lang/Integer;

    .line 97
    .line 98
    if-eqz v1, :cond_9

    .line 99
    .line 100
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    goto :goto_4

    .line 105
    :cond_9
    if-nez p1, :cond_a

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_a
    invoke-virtual {p1}, Landroid/view/View;->getLeft()I

    .line 109
    .line 110
    .line 111
    move-result p1

    .line 112
    :goto_4
    iget v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 113
    .line 114
    if-nez v1, :cond_b

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_b
    invoke-virtual {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v1

    .line 121
    iget-object v3, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->W:Ljava/lang/Integer;

    .line 122
    .line 123
    if-eqz v3, :cond_c

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_c
    if-nez v1, :cond_d

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_d
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 130
    .line 131
    .line 132
    :goto_5
    const/4 v1, 0x0

    .line 133
    iput-object v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->W:Ljava/lang/Integer;

    .line 134
    .line 135
    if-eqz v2, :cond_12

    .line 136
    .line 137
    iget-boolean v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->V:Z

    .line 138
    .line 139
    if-eqz v2, :cond_e

    .line 140
    .line 141
    invoke-virtual {p2}, Landroidx/recyclerview/widget/RecyclerView$u;->b()V

    .line 142
    .line 143
    .line 144
    iput-boolean v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->V:Z

    .line 145
    .line 146
    :cond_e
    invoke-virtual {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$n;->D(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 147
    .line 148
    .line 149
    new-instance v2, Ljava/util/ArrayList;

    .line 150
    .line 151
    const/4 v3, 0x2

    .line 152
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 153
    .line 154
    .line 155
    iget v3, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 156
    .line 157
    invoke-virtual {p3}, Landroidx/recyclerview/widget/RecyclerView$z;->b()I

    .line 158
    .line 159
    .line 160
    move-result p3

    .line 161
    if-ge v3, p3, :cond_10

    .line 162
    .line 163
    if-gez v3, :cond_f

    .line 164
    .line 165
    goto :goto_6

    .line 166
    :cond_f
    invoke-virtual {p2, v3}, Landroidx/recyclerview/widget/RecyclerView$u;->e(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->m(Landroid/view/View;)V

    .line 171
    .line 172
    .line 173
    iget p2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 174
    .line 175
    const/high16 p3, 0x40000000    # 2.0f

    .line 176
    .line 177
    invoke-static {p2, p3}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 178
    .line 179
    .line 180
    move-result p2

    .line 181
    iget p0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 182
    .line 183
    invoke-static {p0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 184
    .line 185
    .line 186
    move-result p0

    .line 187
    invoke-virtual {p1, p2, p0}, Landroid/view/View;->measure(II)V

    .line 188
    .line 189
    .line 190
    throw v1

    .line 191
    :cond_10
    :goto_6
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    .line 197
    .line 198
    move-result p3

    .line 199
    if-eqz p3, :cond_12

    .line 200
    .line 201
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object p3

    .line 205
    check-cast p3, Landroid/view/View;

    .line 206
    .line 207
    const v1, 0x7f0a0704

    .line 208
    .line 209
    .line 210
    invoke-virtual {p3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 211
    .line 212
    .line 213
    move-result-object v1

    .line 214
    if-eqz v1, :cond_11

    .line 215
    .line 216
    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    rsub-int/lit8 v1, v1, 0x0

    .line 221
    .line 222
    goto :goto_8

    .line 223
    :cond_11
    move v1, v0

    .line 224
    :goto_8
    iget v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 225
    .line 226
    add-int/2addr v2, p1

    .line 227
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredHeight()I

    .line 228
    .line 229
    .line 230
    move-result v3

    .line 231
    add-int/2addr v3, v1

    .line 232
    invoke-virtual {p3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 233
    .line 234
    .line 235
    move-result-object v4

    .line 236
    check-cast v4, Landroidx/recyclerview/widget/RecyclerView$o;

    .line 237
    .line 238
    iget-object v4, v4, Landroidx/recyclerview/widget/RecyclerView$o;->b:Landroid/graphics/Rect;

    .line 239
    .line 240
    iget v5, v4, Landroid/graphics/Rect;->left:I

    .line 241
    .line 242
    add-int/2addr v5, p1

    .line 243
    iget v6, v4, Landroid/graphics/Rect;->top:I

    .line 244
    .line 245
    add-int/2addr v1, v6

    .line 246
    iget v6, v4, Landroid/graphics/Rect;->right:I

    .line 247
    .line 248
    sub-int/2addr v2, v6

    .line 249
    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    .line 250
    .line 251
    sub-int/2addr v3, v4

    .line 252
    invoke-virtual {p3, v5, v1, v2, v3}, Landroid/view/View;->layout(IIII)V

    .line 253
    .line 254
    .line 255
    iget p3, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 256
    .line 257
    add-int/2addr p1, p3

    .line 258
    goto :goto_7

    .line 259
    :cond_12
    return-void
.end method

.method public final g0(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final q0(II)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 v0, 0x1

    .line 8
    sub-int/2addr p2, v0

    .line 9
    if-gt p1, p2, :cond_1

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    sub-int/2addr p1, v0

    .line 16
    iput p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 17
    .line 18
    :cond_0
    iget p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 19
    .line 20
    if-lez p1, :cond_1

    .line 21
    .line 22
    sub-int/2addr p1, v0

    .line 23
    iput p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 24
    .line 25
    :cond_1
    iput-boolean v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->V:Z

    .line 26
    .line 27
    return-void
.end method

.method public final r()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final t0(Landroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->X:Lcom/apple/android/music/common/x0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, v0, Lcom/apple/android/music/common/x0;->a:I

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->W:Ljava/lang/Integer;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->T()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->D(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->J()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    iget-boolean v0, p2, Landroidx/recyclerview/widget/RecyclerView$z;->g:Z

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    iget v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const/4 v0, -0x3

    .line 39
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/common/SnappyGridLayoutManager;->U0(ILandroidx/recyclerview/widget/RecyclerView$u;Landroidx/recyclerview/widget/RecyclerView$z;)V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_3
    const/4 p2, 0x0

    .line 44
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView$u;->e(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    int-to-float v1, p2

    .line 49
    div-float v2, v1, v1

    .line 50
    .line 51
    sub-float/2addr v2, v1

    .line 52
    float-to-int v1, v2

    .line 53
    iput v1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 54
    .line 55
    const/high16 v2, 0x40000000    # 2.0f

    .line 56
    .line 57
    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iget v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->M:I

    .line 62
    .line 63
    invoke-static {v2, p2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 64
    .line 65
    .line 66
    move-result v2

    .line 67
    invoke-virtual {v0, v1, v2}, Landroid/view/View;->measure(II)V

    .line 68
    .line 69
    .line 70
    invoke-static {v0}, Landroidx/recyclerview/widget/RecyclerView$n;->P(Landroid/view/View;)I

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$n;->D(Landroidx/recyclerview/widget/RecyclerView$u;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$u;->b()V

    .line 77
    .line 78
    .line 79
    iput p2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 80
    .line 81
    iput p2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 82
    .line 83
    const/4 p0, 0x0

    .line 84
    throw p0
.end method

.method public final u0(Landroidx/recyclerview/widget/RecyclerView$z;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->X:Lcom/apple/android/music/common/x0;

    .line 3
    .line 4
    return-void
.end method

.method public final v0(Landroid/os/Parcelable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Landroid/os/Bundle;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Landroid/os/Bundle;

    .line 7
    .line 8
    const-string v0, "FIRST_COMPLETELY_VISIBLE_POS"

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 15
    .line 16
    const-string v0, "FIRST_VISIBLE_POS"

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iput v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 23
    .line 24
    const-string v0, "START_TOWARDS_END"

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iput-boolean v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->U:Z

    .line 31
    .line 32
    const-string v0, "INVALIDATE_CACHE_VIEWS"

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iput-boolean v0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->V:Z

    .line 39
    .line 40
    const-string v0, "PENDING_STATE"

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/apple/android/music/common/x0;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->X:Lcom/apple/android/music/common/x0;

    .line 49
    .line 50
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$n;->F0()V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public final w0()Landroid/os/Parcelable;
    .locals 4

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "FIRST_COMPLETELY_VISIBLE_POS"

    .line 7
    .line 8
    iget v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    const-string v1, "FIRST_VISIBLE_POS"

    .line 14
    .line 15
    iget v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->Q:I

    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    const-string v1, "START_TOWARDS_END"

    .line 21
    .line 22
    iget-boolean v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->U:Z

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 25
    .line 26
    .line 27
    const-string v1, "INVALIDATE_CACHE_VIEWS"

    .line 28
    .line 29
    iget-boolean v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->V:Z

    .line 30
    .line 31
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    new-instance v1, Lcom/apple/android/music/common/x0;

    .line 35
    .line 36
    invoke-direct {v1}, Lcom/apple/android/music/common/x0;-><init>()V

    .line 37
    .line 38
    .line 39
    iget v2, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->T:I

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    if-nez v2, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p0, v3}, Landroidx/recyclerview/widget/RecyclerView$n;->I(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    iget-object p0, p0, Lcom/apple/android/music/common/SnappyGridLayoutManager;->W:Ljava/lang/Integer;

    .line 50
    .line 51
    if-eqz p0, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    if-nez v2, :cond_2

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    :goto_0
    iput v3, v1, Lcom/apple/android/music/common/x0;->a:I

    .line 66
    .line 67
    const-string p0, "PENDING_STATE"

    .line 68
    .line 69
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 70
    .line 71
    .line 72
    return-object v0
.end method

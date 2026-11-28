.class public final Lq8/R4;
.super Lq8/Q4;
.source "MusicApp"


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public l0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/R4;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0156

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0a9d

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0afc

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a08be

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x7

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a08c5

    .line 37
    .line 38
    .line 39
    const/16 v2, 0x8

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 42
    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 11
    .line 12
    if-nez p2, :cond_3

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/R4;->l0:J

    .line 16
    .line 17
    const-wide/16 v1, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v1

    .line 20
    iput-wide p1, p0, Lq8/R4;->l0:J

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1

    .line 27
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 28
    .line 29
    if-nez p2, :cond_3

    .line 30
    .line 31
    monitor-enter p0

    .line 32
    :try_start_1
    iget-wide p1, p0, Lq8/R4;->l0:J

    .line 33
    .line 34
    const-wide/16 v1, 0x2

    .line 35
    .line 36
    or-long/2addr p1, v1

    .line 37
    iput-wide p1, p0, Lq8/R4;->l0:J

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return v0

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    throw p1

    .line 44
    :cond_2
    check-cast p3, Landroidx/lifecycle/H;

    .line 45
    .line 46
    if-nez p2, :cond_3

    .line 47
    .line 48
    monitor-enter p0

    .line 49
    :try_start_2
    iget-wide p1, p0, Lq8/R4;->l0:J

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    or-long/2addr p1, v1

    .line 54
    iput-wide p1, p0, Lq8/R4;->l0:J

    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return v0

    .line 58
    :catchall_2
    move-exception p1

    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 60
    throw p1

    .line 61
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x129

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroidx/lifecycle/H;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/R4;->p0(Landroidx/lifecycle/H;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x12a

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroidx/lifecycle/H;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/R4;->q0(Landroidx/lifecycle/H;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x1a2

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Landroidx/lifecycle/H;

    .line 27
    .line 28
    iput-object p2, p0, Lq8/Q4;->h0:Landroidx/lifecycle/H;

    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    const/16 v0, 0x33

    .line 32
    .line 33
    if-ne v0, p1, :cond_3

    .line 34
    .line 35
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Lq8/R4;->o0(Landroid/content/res/ColorStateList;)V

    .line 38
    .line 39
    .line 40
    return v1

    .line 41
    :cond_3
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final l()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/R4;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/R4;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Q4;->i0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Q4;->j0:Landroidx/lifecycle/H;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Q4;->k0:Landroid/content/res/ColorStateList;

    .line 16
    .line 17
    const-wide/16 v8, 0x13

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    const/4 v13, 0x0

    .line 26
    if-eqz v10, :cond_2

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Integer;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    move-object v0, v11

    .line 38
    :goto_0
    if-eqz v6, :cond_1

    .line 39
    .line 40
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Ljava/lang/Integer;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move-object v6, v11

    .line 48
    :goto_1
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 53
    .line 54
    .line 55
    move-result v6

    .line 56
    int-to-float v10, v0

    .line 57
    int-to-float v6, v6

    .line 58
    add-float/2addr v10, v6

    .line 59
    iget-object v6, v1, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 60
    .line 61
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v6

    .line 65
    const v14, 0x7f070407

    .line 66
    .line 67
    .line 68
    invoke-virtual {v6, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 69
    .line 70
    .line 71
    move-result v6

    .line 72
    add-float/2addr v6, v10

    .line 73
    goto :goto_2

    .line 74
    :cond_2
    move v6, v12

    .line 75
    move v0, v13

    .line 76
    :goto_2
    const-wide/16 v14, 0x18

    .line 77
    .line 78
    and-long v16, v2, v14

    .line 79
    .line 80
    cmp-long v10, v16, v4

    .line 81
    .line 82
    move-wide/from16 v16, v4

    .line 83
    .line 84
    const/4 v4, 0x1

    .line 85
    if-eqz v10, :cond_5

    .line 86
    .line 87
    if-nez v7, :cond_3

    .line 88
    .line 89
    move v13, v4

    .line 90
    :cond_3
    if-eqz v10, :cond_5

    .line 91
    .line 92
    if-eqz v13, :cond_4

    .line 93
    .line 94
    const-wide/16 v18, 0x40

    .line 95
    .line 96
    :goto_3
    or-long v2, v2, v18

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_4
    const-wide/16 v18, 0x20

    .line 100
    .line 101
    goto :goto_3

    .line 102
    :cond_5
    :goto_4
    and-long/2addr v14, v2

    .line 103
    cmp-long v5, v14, v16

    .line 104
    .line 105
    if-eqz v5, :cond_7

    .line 106
    .line 107
    if-eqz v13, :cond_6

    .line 108
    .line 109
    iget-object v7, v1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 110
    .line 111
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    const v10, 0x7f060400

    .line 116
    .line 117
    .line 118
    invoke-static {v7, v10}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    :cond_6
    move-object v11, v7

    .line 123
    :cond_7
    const-wide/16 v13, 0x10

    .line 124
    .line 125
    and-long/2addr v13, v2

    .line 126
    cmp-long v7, v13, v16

    .line 127
    .line 128
    if-eqz v7, :cond_8

    .line 129
    .line 130
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 131
    .line 132
    const/16 v10, 0x15

    .line 133
    .line 134
    if-lt v7, v10, :cond_8

    .line 135
    .line 136
    iget-object v7, v1, Lq8/Q4;->Y:Leightbitlab/com/blurview/BlurView;

    .line 137
    .line 138
    invoke-virtual {v7, v4}, Landroid/view/View;->setClipToOutline(Z)V

    .line 139
    .line 140
    .line 141
    iget-object v7, v1, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 142
    .line 143
    invoke-virtual {v7, v4}, Landroid/view/View;->setClipToOutline(Z)V

    .line 144
    .line 145
    .line 146
    :cond_8
    if-eqz v5, :cond_9

    .line 147
    .line 148
    iget-object v4, v1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 149
    .line 150
    const-string v5, "view"

    .line 151
    .line 152
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v11}, Luf/j;->setItemIconTintList(Landroid/content/res/ColorStateList;)V

    .line 156
    .line 157
    .line 158
    iget-object v4, v1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 159
    .line 160
    const-string v5, "view"

    .line 161
    .line 162
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v4, v11}, Luf/j;->setItemTextColor(Landroid/content/res/ColorStateList;)V

    .line 166
    .line 167
    .line 168
    :cond_9
    const-wide/16 v4, 0x11

    .line 169
    .line 170
    and-long/2addr v4, v2

    .line 171
    cmp-long v4, v4, v16

    .line 172
    .line 173
    if-eqz v4, :cond_a

    .line 174
    .line 175
    iget-object v4, v1, Lq8/Q4;->Z:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 176
    .line 177
    int-to-float v0, v0

    .line 178
    invoke-static {v4, v12, v0}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 179
    .line 180
    .line 181
    :cond_a
    and-long/2addr v2, v8

    .line 182
    cmp-long v0, v2, v16

    .line 183
    .line 184
    if-eqz v0, :cond_b

    .line 185
    .line 186
    iget-object v0, v1, Lq8/Q4;->b0:Leightbitlab/com/blurview/BlurView;

    .line 187
    .line 188
    invoke-static {v0, v12, v6}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 189
    .line 190
    .line 191
    :cond_b
    return-void

    .line 192
    :catchall_0
    move-exception v0

    .line 193
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 194
    throw v0
.end method

.method public final o0(Landroid/content/res/ColorStateList;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Q4;->k0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/R4;->l0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/R4;->l0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x33

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final p0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Q4;->i0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/R4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/R4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x129

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final q0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Q4;->j0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/R4;->l0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/R4;->l0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x12a

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final r0(Landroidx/lifecycle/H;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/Q4;->h0:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-void
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/R4;->l0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0

    .line 16
    const/4 p0, 0x0

    .line 17
    return p0

    .line 18
    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/R4;->l0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 13
    throw v0
.end method

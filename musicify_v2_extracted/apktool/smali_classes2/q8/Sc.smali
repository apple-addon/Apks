.class public final Lq8/Sc;
.super Lq8/S7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final c0:Landroid/widget/FrameLayout;

.field public final d0:Lcom/apple/android/music/common/CustomImageView;

.field public final e0:LU8/b;

.field public final f0:LU8/c;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x2

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, v3}, Lq8/S7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v3, -0x1

    .line 16
    .line 17
    iput-wide v3, p0, Lq8/Sc;->g0:J

    .line 18
    .line 19
    iget-object p1, p0, Lq8/S7;->b0:Landroid/view/View;

    .line 20
    .line 21
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 22
    .line 23
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    aget-object p1, v0, p1

    .line 28
    .line 29
    check-cast p1, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    iput-object p1, p0, Lq8/Sc;->c0:Landroid/widget/FrameLayout;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    aget-object v0, v0, p1

    .line 38
    .line 39
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 40
    .line 41
    iput-object v0, p0, Lq8/Sc;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const v0, 0x7f0a02dc

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    new-instance p2, LU8/b;

    .line 53
    .line 54
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 55
    .line 56
    .line 57
    iput-object p2, p0, Lq8/Sc;->e0:LU8/b;

    .line 58
    .line 59
    new-instance p1, LU8/c;

    .line 60
    .line 61
    invoke-direct {p1, p0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, Lq8/Sc;->f0:LU8/c;

    .line 65
    .line 66
    invoke-virtual {p0}, Lq8/Sc;->x()V

    .line 67
    .line 68
    .line 69
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/Sc;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Sc;->g0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Sc;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Sc;->g0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x89

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Sc;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Sc;->g0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/S7;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/S7;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/S7;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/S7;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xe0

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lq8/S7;->a0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Sc;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Sc;->g0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_0
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/S7;->Z:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Sc;->g0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Sc;->g0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v1, 0x5f

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/S7;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Sc;->g0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/Sc;->g0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    const/4 v1, 0x0

    .line 92
    const/16 v2, 0x5c

    .line 93
    .line 94
    if-ne v2, p1, :cond_3

    .line 95
    .line 96
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 97
    .line 98
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 99
    .line 100
    .line 101
    iput-object p2, p0, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Sc;->g0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x1

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/Sc;->g0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Sc;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Sc;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/S7;->a0:Z

    .line 12
    .line 13
    iget-object v9, v1, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x73

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v17, v6, v4

    .line 19
    .line 20
    const-wide/16 v6, 0x41

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    if-eqz v17, :cond_1

    .line 25
    .line 26
    and-long v11, v2, v6

    .line 27
    .line 28
    cmp-long v11, v11, v4

    .line 29
    .line 30
    if-eqz v11, :cond_0

    .line 31
    .line 32
    if-eqz v9, :cond_0

    .line 33
    .line 34
    const-string v11, "browseCover"

    .line 35
    .line 36
    filled-new-array {v11}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v11

    .line 40
    invoke-interface {v9, v11}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v11

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object v11, v8

    .line 46
    :goto_0
    if-eqz v9, :cond_2

    .line 47
    .line 48
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 49
    .line 50
    .line 51
    move-result v10

    .line 52
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object v11, v8

    .line 58
    :cond_2
    :goto_1
    const-wide/16 v12, 0x51

    .line 59
    .line 60
    and-long/2addr v12, v2

    .line 61
    cmp-long v12, v12, v4

    .line 62
    .line 63
    if-eqz v12, :cond_3

    .line 64
    .line 65
    iget-object v12, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 66
    .line 67
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    invoke-static {v12, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    and-long/2addr v6, v2

    .line 73
    cmp-long v6, v6, v4

    .line 74
    .line 75
    if-eqz v6, :cond_4

    .line 76
    .line 77
    iget-object v6, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 78
    .line 79
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    invoke-static {v6, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 82
    .line 83
    .line 84
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 85
    .line 86
    check-cast v6, Lq8/w0;

    .line 87
    .line 88
    iget-object v7, v1, Lq8/Sc;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 89
    .line 90
    move v12, v10

    .line 91
    sget-object v10, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 92
    .line 93
    const/4 v13, 0x0

    .line 94
    const/4 v14, 0x0

    .line 95
    move-object v15, v8

    .line 96
    move-object v8, v11

    .line 97
    const/4 v11, 0x0

    .line 98
    move/from16 v16, v12

    .line 99
    .line 100
    const/4 v12, 0x0

    .line 101
    move-object/from16 v18, v15

    .line 102
    .line 103
    const/4 v15, 0x0

    .line 104
    move/from16 v19, v16

    .line 105
    .line 106
    const/16 v16, 0x0

    .line 107
    .line 108
    move-wide/from16 v20, v4

    .line 109
    .line 110
    move-object/from16 v4, v18

    .line 111
    .line 112
    move/from16 v5, v19

    .line 113
    .line 114
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 115
    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    move-wide/from16 v20, v4

    .line 119
    .line 120
    move-object v4, v8

    .line 121
    move v5, v10

    .line 122
    :goto_2
    const-wide/16 v6, 0x40

    .line 123
    .line 124
    and-long/2addr v2, v6

    .line 125
    cmp-long v2, v2, v20

    .line 126
    .line 127
    if-eqz v2, :cond_6

    .line 128
    .line 129
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 130
    .line 131
    const/16 v3, 0xe

    .line 132
    .line 133
    if-lt v2, v3, :cond_5

    .line 134
    .line 135
    iget-object v2, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 136
    .line 137
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 138
    .line 139
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 140
    .line 141
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    invoke-static {}, Lcom/apple/android/music/utils/i;->e()Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-virtual {v2, v3}, Lq/A;->setAllCaps(Z)V

    .line 149
    .line 150
    .line 151
    :cond_5
    iget-object v2, v1, Lq8/Sc;->c0:Landroid/widget/FrameLayout;

    .line 152
    .line 153
    iget-object v3, v1, Lq8/Sc;->e0:LU8/b;

    .line 154
    .line 155
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    iget-object v2, v1, Lq8/Sc;->c0:Landroid/widget/FrameLayout;

    .line 159
    .line 160
    iget-object v3, v1, Lq8/Sc;->f0:LU8/c;

    .line 161
    .line 162
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 163
    .line 164
    .line 165
    :cond_6
    if-eqz v17, :cond_7

    .line 166
    .line 167
    iget-object v1, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 168
    .line 169
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-static {v1, v5, v0, v4}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    return-void

    .line 175
    :catchall_0
    move-exception v0

    .line 176
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Sc;->g0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Sc;->g0:J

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

.class public final Lq8/h2;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:LU8/b;

.field public final f0:LU8/c;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/h2;->g0:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p1, v0, p1

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    iput-object p1, p0, Lq8/h2;->a0:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    aget-object p1, v0, v2

    .line 26
    .line 27
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 28
    .line 29
    iput-object p1, p0, Lq8/h2;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    aget-object v3, v0, p1

    .line 36
    .line 37
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    iput-object v3, p0, Lq8/h2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x3

    .line 45
    aget-object v0, v0, v3

    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    iput-object v0, p0, Lq8/h2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0a02dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, LU8/b;

    .line 61
    .line 62
    invoke-direct {p2, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lq8/h2;->e0:LU8/b;

    .line 66
    .line 67
    new-instance p2, LU8/c;

    .line 68
    .line 69
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lq8/h2;->f0:LU8/c;

    .line 73
    .line 74
    invoke-virtual {p0}, Lq8/h2;->x()V

    .line 75
    .line 76
    .line 77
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
    iget-wide p2, p0, Lq8/h2;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/h2;->g0:J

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
    iget-wide p2, p0, Lq8/h2;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/h2;->g0:J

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
    const/16 p3, 0x1a7

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/h2;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/h2;->g0:J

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
    iget-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/b1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/h2;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/h2;->g0:J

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
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/h2;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/h2;->g0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/4 v1, 0x0

    .line 61
    const/16 v2, 0x5c

    .line 62
    .line 63
    if-ne v2, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/h2;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/h2;->g0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/h2;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/h2;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x39

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v17, 0x29

    .line 19
    .line 20
    const-wide/16 v6, 0x21

    .line 21
    .line 22
    const-wide/16 v19, 0x31

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v10, 0x0

    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    and-long v11, v2, v19

    .line 29
    .line 30
    cmp-long v0, v11, v4

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    if-eqz v9, :cond_0

    .line 35
    .line 36
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v0, v8

    .line 42
    :goto_0
    and-long v11, v2, v6

    .line 43
    .line 44
    cmp-long v11, v11, v4

    .line 45
    .line 46
    if-eqz v11, :cond_2

    .line 47
    .line 48
    if-eqz v9, :cond_1

    .line 49
    .line 50
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 55
    .line 56
    .line 57
    move-result v11

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    move v11, v10

    .line 60
    move-object v10, v8

    .line 61
    :goto_1
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    invoke-static {v12, v9}, Lq8/s2;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v12

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    move-object v12, v8

    .line 73
    move v11, v10

    .line 74
    move-object v10, v12

    .line 75
    :goto_2
    and-long v13, v2, v17

    .line 76
    .line 77
    cmp-long v13, v13, v4

    .line 78
    .line 79
    if-eqz v13, :cond_3

    .line 80
    .line 81
    if-eqz v9, :cond_3

    .line 82
    .line 83
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    :cond_3
    move/from16 v24, v11

    .line 88
    .line 89
    move-object v11, v0

    .line 90
    move-object v0, v8

    .line 91
    move-object v8, v12

    .line 92
    move/from16 v12, v24

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move-object v0, v8

    .line 96
    move-object v11, v0

    .line 97
    move v12, v10

    .line 98
    move-object v10, v11

    .line 99
    :goto_3
    and-long/2addr v6, v2

    .line 100
    cmp-long v6, v6, v4

    .line 101
    .line 102
    if-eqz v6, :cond_6

    .line 103
    .line 104
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 105
    .line 106
    const/4 v7, 0x4

    .line 107
    if-lt v6, v7, :cond_5

    .line 108
    .line 109
    iget-object v6, v1, Lq8/h2;->a0:Landroid/widget/LinearLayout;

    .line 110
    .line 111
    invoke-virtual {v6, v8}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    :cond_5
    iget-object v6, v1, Lq8/h2;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 115
    .line 116
    invoke-virtual {v6, v12}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 117
    .line 118
    .line 119
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 120
    .line 121
    check-cast v6, Lq8/w0;

    .line 122
    .line 123
    iget-object v7, v1, Lq8/h2;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 124
    .line 125
    const/4 v13, 0x0

    .line 126
    const/4 v14, 0x0

    .line 127
    move-object v8, v10

    .line 128
    const/4 v10, 0x0

    .line 129
    move-object v12, v11

    .line 130
    const/4 v11, 0x0

    .line 131
    move-object v15, v12

    .line 132
    const/4 v12, 0x0

    .line 133
    move-object/from16 v16, v15

    .line 134
    .line 135
    const/4 v15, 0x0

    .line 136
    move-object/from16 v21, v16

    .line 137
    .line 138
    const/16 v16, 0x0

    .line 139
    .line 140
    move-wide/from16 v22, v4

    .line 141
    .line 142
    move-object/from16 v4, v21

    .line 143
    .line 144
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_6
    move-wide/from16 v22, v4

    .line 149
    .line 150
    move-object v4, v11

    .line 151
    :goto_4
    const-wide/16 v5, 0x20

    .line 152
    .line 153
    and-long/2addr v5, v2

    .line 154
    cmp-long v5, v5, v22

    .line 155
    .line 156
    if-eqz v5, :cond_7

    .line 157
    .line 158
    iget-object v5, v1, Lq8/h2;->a0:Landroid/widget/LinearLayout;

    .line 159
    .line 160
    iget-object v6, v1, Lq8/h2;->e0:LU8/b;

    .line 161
    .line 162
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 163
    .line 164
    .line 165
    iget-object v5, v1, Lq8/h2;->a0:Landroid/widget/LinearLayout;

    .line 166
    .line 167
    iget-object v6, v1, Lq8/h2;->f0:LU8/c;

    .line 168
    .line 169
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 170
    .line 171
    .line 172
    :cond_7
    and-long v5, v2, v17

    .line 173
    .line 174
    cmp-long v5, v5, v22

    .line 175
    .line 176
    if-eqz v5, :cond_8

    .line 177
    .line 178
    iget-object v5, v1, Lq8/h2;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    and-long v2, v2, v19

    .line 184
    .line 185
    cmp-long v0, v2, v22

    .line 186
    .line 187
    if-eqz v0, :cond_9

    .line 188
    .line 189
    iget-object v0, v1, Lq8/h2;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 190
    .line 191
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 192
    .line 193
    .line 194
    :cond_9
    return-void

    .line 195
    :catchall_0
    move-exception v0

    .line 196
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 197
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/h2;->g0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/h2;->g0:J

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

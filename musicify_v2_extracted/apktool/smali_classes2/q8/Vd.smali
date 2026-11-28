.class public final Lq8/Vd;
.super Lq8/M7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

.field public final h0:Lcom/apple/android/music/common/CustomImageView;

.field public final i0:Lcom/apple/android/music/common/views/Monogram;

.field public final j0:Landroid/widget/ImageView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:LU8/b;

.field public final m0:LU8/b;

.field public final n0:LU8/b;

.field public o0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x1

    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    move-object v7, v3

    .line 12
    check-cast v7, Landroid/widget/ImageView;

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    aget-object v4, v0, v3

    .line 16
    .line 17
    move-object v8, v4

    .line 18
    check-cast v8, Landroid/widget/FrameLayout;

    .line 19
    .line 20
    const/4 v4, 0x6

    .line 21
    aget-object v4, v0, v4

    .line 22
    .line 23
    move-object v9, v4

    .line 24
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    aget-object v4, v0, v4

    .line 28
    .line 29
    move-object v10, v4

    .line 30
    check-cast v10, Landroid/widget/FrameLayout;

    .line 31
    .line 32
    const/4 v4, 0x5

    .line 33
    aget-object v4, v0, v4

    .line 34
    .line 35
    move-object v11, v4

    .line 36
    check-cast v11, Lcom/apple/android/music/common/CustomImageView;

    .line 37
    .line 38
    const/16 v4, 0x8

    .line 39
    .line 40
    aget-object v4, v0, v4

    .line 41
    .line 42
    move-object v12, v4

    .line 43
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    move-object v4, p0

    .line 46
    move-object v5, p1

    .line 47
    move-object v6, p2

    .line 48
    invoke-direct/range {v4 .. v12}, Lq8/M7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 49
    .line 50
    .line 51
    const-wide/16 p0, -0x1

    .line 52
    .line 53
    iput-wide p0, v4, Lq8/Vd;->o0:J

    .line 54
    .line 55
    iget-object p0, v4, Lq8/M7;->c0:Landroid/view/View;

    .line 56
    .line 57
    check-cast p0, Landroid/widget/ImageView;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v4, Lq8/M7;->d0:Landroid/view/View;

    .line 63
    .line 64
    check-cast p0, Landroid/widget/FrameLayout;

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/16 p0, 0xa

    .line 70
    .line 71
    aget-object p0, v0, p0

    .line 72
    .line 73
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 74
    .line 75
    iput-object p0, v4, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 p0, 0x3

    .line 81
    aget-object p1, v0, p0

    .line 82
    .line 83
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 84
    .line 85
    iput-object p1, v4, Lq8/Vd;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const/4 p1, 0x4

    .line 91
    aget-object p1, v0, p1

    .line 92
    .line 93
    check-cast p1, Lcom/apple/android/music/common/views/Monogram;

    .line 94
    .line 95
    iput-object p1, v4, Lq8/Vd;->i0:Lcom/apple/android/music/common/views/Monogram;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const/4 p1, 0x7

    .line 101
    aget-object p1, v0, p1

    .line 102
    .line 103
    check-cast p1, Landroid/widget/ImageView;

    .line 104
    .line 105
    iput-object p1, v4, Lq8/Vd;->j0:Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/16 p1, 0x9

    .line 111
    .line 112
    aget-object p1, v0, p1

    .line 113
    .line 114
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    iput-object p1, v4, Lq8/Vd;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 117
    .line 118
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    iget-object p1, v4, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 122
    .line 123
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object p1, v4, Lq8/M7;->e0:Landroid/view/View;

    .line 127
    .line 128
    check-cast p1, Landroid/widget/FrameLayout;

    .line 129
    .line 130
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, v4, Lq8/M7;->f0:Landroid/view/View;

    .line 134
    .line 135
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 136
    .line 137
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iget-object p1, v4, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    const p1, 0x7f0a02dc

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6, p1, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    new-instance p1, LU8/b;

    .line 152
    .line 153
    invoke-direct {p1, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 154
    .line 155
    .line 156
    iput-object p1, v4, Lq8/Vd;->l0:LU8/b;

    .line 157
    .line 158
    new-instance p1, LU8/b;

    .line 159
    .line 160
    invoke-direct {p1, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 161
    .line 162
    .line 163
    iput-object p1, v4, Lq8/Vd;->m0:LU8/b;

    .line 164
    .line 165
    new-instance p1, LU8/b;

    .line 166
    .line 167
    invoke-direct {p1, v4, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 168
    .line 169
    .line 170
    iput-object p1, v4, Lq8/Vd;->n0:LU8/b;

    .line 171
    .line 172
    invoke-virtual {v4}, Lq8/Vd;->x()V

    .line 173
    .line 174
    .line 175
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
    iget-wide p2, p0, Lq8/Vd;->o0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Vd;->o0:J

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Vd;->o0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Vd;->o0:J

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
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Vd;->o0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Vd;->o0:J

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
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget v0, p0, Lq8/M7;->b0:I

    .line 14
    .line 15
    iget-object p0, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    if-eqz p2, :cond_3

    .line 18
    .line 19
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 24
    .line 25
    iget v0, p0, Lq8/M7;->b0:I

    .line 26
    .line 27
    iget-object p0, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 28
    .line 29
    if-eqz p2, :cond_3

    .line 30
    .line 31
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 36
    .line 37
    iget v0, p0, Lq8/M7;->b0:I

    .line 38
    .line 39
    iget-object p0, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->n(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Vd;->o0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/Vd;->o0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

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
    const/16 v2, 0x150

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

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
    iput p1, p0, Lq8/M7;->b0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Vd;->o0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/Vd;->o0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v1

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Vd;->o0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/Vd;->o0:J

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
    return v1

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
    return v0
.end method

.method public final l()V
    .locals 47

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Vd;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Vd;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x1

    .line 20
    const-wide/16 v17, 0x31

    .line 21
    .line 22
    const-wide/16 v12, 0x21

    .line 23
    .line 24
    if-eqz v0, :cond_1f

    .line 25
    .line 26
    and-long v15, v2, v12

    .line 27
    .line 28
    cmp-long v0, v15, v4

    .line 29
    .line 30
    const/16 v15, 0xd

    .line 31
    .line 32
    if-eqz v0, :cond_f

    .line 33
    .line 34
    invoke-static {v9}, Lq8/G0;->G(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 35
    .line 36
    .line 37
    move-result v16

    .line 38
    move-wide/from16 v19, v4

    .line 39
    .line 40
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 51
    .line 52
    .line 53
    move-result-object v8

    .line 54
    const-wide/16 v22, 0x29

    .line 55
    .line 56
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v10

    .line 60
    invoke-static {v4, v5, v8, v6, v10}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    const/16 v8, 0x25

    .line 69
    .line 70
    if-ne v5, v8, :cond_0

    .line 71
    .line 72
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    if-ne v5, v15, :cond_1

    .line 82
    .line 83
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getReason()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    const/4 v5, 0x0

    .line 89
    :goto_0
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    if-eq v8, v15, :cond_3

    .line 98
    .line 99
    sget-object v8, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 100
    .line 101
    if-eq v10, v8, :cond_2

    .line 102
    .line 103
    sget-object v8, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 104
    .line 105
    if-ne v10, v8, :cond_3

    .line 106
    .line 107
    :cond_2
    move v8, v7

    .line 108
    goto :goto_1

    .line 109
    :cond_3
    move v8, v6

    .line 110
    :goto_1
    iget-object v10, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 111
    .line 112
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    move-wide/from16 v25, v12

    .line 125
    .line 126
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v12

    .line 130
    const/4 v13, -0x1

    .line 131
    invoke-static {v10, v11, v6, v13, v12}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    iget-object v10, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 136
    .line 137
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 142
    .line 143
    .line 144
    move-result v11

    .line 145
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 146
    .line 147
    .line 148
    move-result-object v12

    .line 149
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    invoke-static {v10, v11, v12, v7, v13}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v10

    .line 157
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 158
    .line 159
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 160
    .line 161
    .line 162
    move-result-object v11

    .line 163
    invoke-static {v11, v9}, Lq8/G0;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    invoke-static {v9}, Lq8/G0;->e(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    if-eqz v0, :cond_5

    .line 172
    .line 173
    if-eqz v16, :cond_4

    .line 174
    .line 175
    const-wide/32 v27, 0x80000

    .line 176
    .line 177
    .line 178
    :goto_2
    or-long v2, v2, v27

    .line 179
    .line 180
    goto :goto_3

    .line 181
    :cond_4
    const-wide/32 v27, 0x40000

    .line 182
    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_5
    :goto_3
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondaryImageUrl()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v0

    .line 189
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 190
    .line 191
    .line 192
    move-result-object v13

    .line 193
    if-eqz v16, :cond_6

    .line 194
    .line 195
    const/16 v16, 0x0

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_6
    const/16 v16, 0x8

    .line 199
    .line 200
    :goto_4
    if-eqz v0, :cond_7

    .line 201
    .line 202
    move/from16 v27, v7

    .line 203
    .line 204
    goto :goto_5

    .line 205
    :cond_7
    const/16 v27, 0x0

    .line 206
    .line 207
    :goto_5
    sget-object v7, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 208
    .line 209
    if-ne v13, v7, :cond_8

    .line 210
    .line 211
    const v29, 0x7f08049a

    .line 212
    .line 213
    .line 214
    move/from16 v14, v29

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_8
    sget-object v14, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 218
    .line 219
    if-ne v13, v14, :cond_9

    .line 220
    .line 221
    const v14, 0x7f08049b

    .line 222
    .line 223
    .line 224
    goto :goto_6

    .line 225
    :cond_9
    const v14, 0x7f080499

    .line 226
    .line 227
    .line 228
    :goto_6
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 229
    .line 230
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 231
    .line 232
    .line 233
    move-result-object v15

    .line 234
    if-ne v13, v7, :cond_a

    .line 235
    .line 236
    const v7, 0x7f060432

    .line 237
    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_a
    sget-object v7, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 241
    .line 242
    if-ne v13, v7, :cond_b

    .line 243
    .line 244
    const v7, 0x7f0603f2

    .line 245
    .line 246
    .line 247
    goto :goto_7

    .line 248
    :cond_b
    const v7, 0x7f060452

    .line 249
    .line 250
    .line 251
    :goto_7
    invoke-virtual {v15, v7}, Landroid/content/Context;->getColor(I)I

    .line 252
    .line 253
    .line 254
    move-result v7

    .line 255
    and-long v31, v2, v25

    .line 256
    .line 257
    cmp-long v13, v31, v19

    .line 258
    .line 259
    if-eqz v13, :cond_d

    .line 260
    .line 261
    if-eqz v27, :cond_c

    .line 262
    .line 263
    const-wide/16 v31, 0x2000

    .line 264
    .line 265
    :goto_8
    or-long v2, v2, v31

    .line 266
    .line 267
    goto :goto_9

    .line 268
    :cond_c
    const-wide/16 v31, 0x1000

    .line 269
    .line 270
    goto :goto_8

    .line 271
    :cond_d
    :goto_9
    if-eqz v27, :cond_e

    .line 272
    .line 273
    const/4 v13, 0x0

    .line 274
    goto :goto_a

    .line 275
    :cond_e
    const/16 v13, 0x8

    .line 276
    .line 277
    goto :goto_a

    .line 278
    :cond_f
    move-wide/from16 v19, v4

    .line 279
    .line 280
    move-wide/from16 v25, v12

    .line 281
    .line 282
    const-wide/16 v22, 0x29

    .line 283
    .line 284
    const/4 v0, 0x0

    .line 285
    const/4 v4, 0x0

    .line 286
    const/4 v5, 0x0

    .line 287
    const/4 v6, 0x0

    .line 288
    const/4 v7, 0x0

    .line 289
    const/4 v8, 0x0

    .line 290
    const/4 v10, 0x0

    .line 291
    const/4 v11, 0x0

    .line 292
    const/4 v12, 0x0

    .line 293
    const/4 v13, 0x0

    .line 294
    const/4 v14, 0x0

    .line 295
    const/16 v16, 0x0

    .line 296
    .line 297
    :goto_a
    and-long v31, v2, v17

    .line 298
    .line 299
    cmp-long v15, v31, v19

    .line 300
    .line 301
    if-eqz v15, :cond_10

    .line 302
    .line 303
    if-eqz v9, :cond_10

    .line 304
    .line 305
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v15

    .line 309
    goto :goto_b

    .line 310
    :cond_10
    const/4 v15, 0x0

    .line 311
    :goto_b
    and-long v31, v2, v22

    .line 312
    .line 313
    cmp-long v27, v31, v19

    .line 314
    .line 315
    if-eqz v27, :cond_1e

    .line 316
    .line 317
    if-eqz v9, :cond_11

    .line 318
    .line 319
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v29

    .line 323
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 324
    .line 325
    .line 326
    move-result v31

    .line 327
    move/from16 v32, v31

    .line 328
    .line 329
    move-object/from16 v31, v0

    .line 330
    .line 331
    move/from16 v0, v32

    .line 332
    .line 333
    :goto_c
    move-wide/from16 v32, v2

    .line 334
    .line 335
    const/16 v2, 0xd

    .line 336
    .line 337
    goto :goto_d

    .line 338
    :cond_11
    move-object/from16 v31, v0

    .line 339
    .line 340
    const/4 v0, 0x0

    .line 341
    const/16 v29, 0x0

    .line 342
    .line 343
    goto :goto_c

    .line 344
    :goto_d
    if-eq v0, v2, :cond_12

    .line 345
    .line 346
    const/4 v2, 0x1

    .line 347
    goto :goto_e

    .line 348
    :cond_12
    const/4 v2, 0x0

    .line 349
    :goto_e
    if-eqz v27, :cond_14

    .line 350
    .line 351
    if-eqz v2, :cond_13

    .line 352
    .line 353
    const-wide/32 v34, 0x20200

    .line 354
    .line 355
    .line 356
    :goto_f
    or-long v32, v32, v34

    .line 357
    .line 358
    goto :goto_10

    .line 359
    :cond_13
    const-wide/32 v34, 0x10100

    .line 360
    .line 361
    .line 362
    goto :goto_f

    .line 363
    :cond_14
    :goto_10
    and-long v34, v32, v25

    .line 364
    .line 365
    cmp-long v3, v34, v19

    .line 366
    .line 367
    if-eqz v3, :cond_16

    .line 368
    .line 369
    if-eqz v2, :cond_15

    .line 370
    .line 371
    const-wide/32 v34, 0x8000

    .line 372
    .line 373
    .line 374
    :goto_11
    or-long v32, v32, v34

    .line 375
    .line 376
    goto :goto_12

    .line 377
    :cond_15
    const-wide/16 v34, 0x4000

    .line 378
    .line 379
    goto :goto_11

    .line 380
    :cond_16
    :goto_12
    and-long v34, v32, v25

    .line 381
    .line 382
    cmp-long v3, v34, v19

    .line 383
    .line 384
    if-eqz v3, :cond_18

    .line 385
    .line 386
    if-eqz v2, :cond_17

    .line 387
    .line 388
    goto :goto_13

    .line 389
    :cond_17
    const/16 v27, 0x4

    .line 390
    .line 391
    goto :goto_14

    .line 392
    :cond_18
    :goto_13
    const/16 v27, 0x0

    .line 393
    .line 394
    :goto_14
    move/from16 v34, v2

    .line 395
    .line 396
    if-eqz v3, :cond_1d

    .line 397
    .line 398
    const/16 v2, 0xd

    .line 399
    .line 400
    if-ne v0, v2, :cond_19

    .line 401
    .line 402
    const/4 v0, 0x1

    .line 403
    goto :goto_15

    .line 404
    :cond_19
    const/4 v0, 0x0

    .line 405
    :goto_15
    if-eqz v3, :cond_1b

    .line 406
    .line 407
    if-eqz v0, :cond_1a

    .line 408
    .line 409
    const-wide/32 v2, 0x200000

    .line 410
    .line 411
    .line 412
    :goto_16
    or-long v2, v32, v2

    .line 413
    .line 414
    goto :goto_17

    .line 415
    :cond_1a
    const-wide/32 v2, 0x100000

    .line 416
    .line 417
    .line 418
    goto :goto_16

    .line 419
    :cond_1b
    move-wide/from16 v2, v32

    .line 420
    .line 421
    :goto_17
    if-eqz v0, :cond_1c

    .line 422
    .line 423
    const/4 v0, 0x0

    .line 424
    goto :goto_18

    .line 425
    :cond_1c
    const/16 v0, 0x8

    .line 426
    .line 427
    :goto_18
    move-object/from16 v37, v29

    .line 428
    .line 429
    move-wide/from16 v29, v2

    .line 430
    .line 431
    move v2, v14

    .line 432
    move/from16 v3, v16

    .line 433
    .line 434
    :goto_19
    move-object v14, v4

    .line 435
    move-object/from16 v16, v9

    .line 436
    .line 437
    move-object v4, v15

    .line 438
    move/from16 v9, v27

    .line 439
    .line 440
    move-object/from16 v15, v31

    .line 441
    .line 442
    goto :goto_1a

    .line 443
    :cond_1d
    move v2, v14

    .line 444
    move/from16 v3, v16

    .line 445
    .line 446
    move-object/from16 v37, v29

    .line 447
    .line 448
    move-wide/from16 v29, v32

    .line 449
    .line 450
    const/4 v0, 0x0

    .line 451
    goto :goto_19

    .line 452
    :cond_1e
    move-object/from16 v31, v0

    .line 453
    .line 454
    move-wide/from16 v32, v2

    .line 455
    .line 456
    move v2, v14

    .line 457
    move/from16 v3, v16

    .line 458
    .line 459
    move-wide/from16 v29, v32

    .line 460
    .line 461
    const/4 v0, 0x0

    .line 462
    const/16 v34, 0x0

    .line 463
    .line 464
    const/16 v37, 0x0

    .line 465
    .line 466
    move-object v14, v4

    .line 467
    move-object/from16 v16, v9

    .line 468
    .line 469
    move-object v4, v15

    .line 470
    move-object/from16 v15, v31

    .line 471
    .line 472
    const/4 v9, 0x0

    .line 473
    goto :goto_1a

    .line 474
    :cond_1f
    move-wide/from16 v19, v4

    .line 475
    .line 476
    move-wide/from16 v25, v12

    .line 477
    .line 478
    const-wide/16 v22, 0x29

    .line 479
    .line 480
    move-wide/from16 v29, v2

    .line 481
    .line 482
    move-object/from16 v16, v9

    .line 483
    .line 484
    const/4 v0, 0x0

    .line 485
    const/4 v2, 0x0

    .line 486
    const/4 v3, 0x0

    .line 487
    const/4 v4, 0x0

    .line 488
    const/4 v5, 0x0

    .line 489
    const/4 v6, 0x0

    .line 490
    const/4 v7, 0x0

    .line 491
    const/4 v8, 0x0

    .line 492
    const/4 v9, 0x0

    .line 493
    const/4 v10, 0x0

    .line 494
    const/4 v11, 0x0

    .line 495
    const/4 v12, 0x0

    .line 496
    const/4 v13, 0x0

    .line 497
    const/4 v14, 0x0

    .line 498
    const/4 v15, 0x0

    .line 499
    const/16 v34, 0x0

    .line 500
    .line 501
    const/16 v37, 0x0

    .line 502
    .line 503
    :goto_1a
    const-wide/32 v31, 0x20000

    .line 504
    .line 505
    .line 506
    and-long v31, v29, v31

    .line 507
    .line 508
    cmp-long v27, v31, v19

    .line 509
    .line 510
    if-eqz v27, :cond_20

    .line 511
    .line 512
    if-nez v37, :cond_20

    .line 513
    .line 514
    const/16 v27, 0x1

    .line 515
    .line 516
    goto :goto_1b

    .line 517
    :cond_20
    const/16 v27, 0x0

    .line 518
    .line 519
    :goto_1b
    const-wide/16 v31, 0x200

    .line 520
    .line 521
    and-long v31, v29, v31

    .line 522
    .line 523
    cmp-long v31, v31, v19

    .line 524
    .line 525
    if-eqz v31, :cond_21

    .line 526
    .line 527
    if-eqz v37, :cond_21

    .line 528
    .line 529
    const/16 v28, 0x1

    .line 530
    .line 531
    goto :goto_1c

    .line 532
    :cond_21
    const/16 v28, 0x0

    .line 533
    .line 534
    :goto_1c
    and-long v31, v29, v22

    .line 535
    .line 536
    cmp-long v31, v31, v19

    .line 537
    .line 538
    if-eqz v31, :cond_2a

    .line 539
    .line 540
    if-eqz v34, :cond_22

    .line 541
    .line 542
    goto :goto_1d

    .line 543
    :cond_22
    const/16 v28, 0x0

    .line 544
    .line 545
    :goto_1d
    if-eqz v34, :cond_23

    .line 546
    .line 547
    goto :goto_1e

    .line 548
    :cond_23
    const/16 v27, 0x0

    .line 549
    .line 550
    :goto_1e
    if-eqz v31, :cond_25

    .line 551
    .line 552
    if-eqz v28, :cond_24

    .line 553
    .line 554
    const-wide/16 v31, 0x80

    .line 555
    .line 556
    :goto_1f
    or-long v29, v29, v31

    .line 557
    .line 558
    goto :goto_20

    .line 559
    :cond_24
    const-wide/16 v31, 0x40

    .line 560
    .line 561
    goto :goto_1f

    .line 562
    :cond_25
    :goto_20
    and-long v31, v29, v22

    .line 563
    .line 564
    cmp-long v31, v31, v19

    .line 565
    .line 566
    if-eqz v31, :cond_27

    .line 567
    .line 568
    if-eqz v27, :cond_26

    .line 569
    .line 570
    const-wide/16 v31, 0x800

    .line 571
    .line 572
    :goto_21
    or-long v29, v29, v31

    .line 573
    .line 574
    goto :goto_22

    .line 575
    :cond_26
    const-wide/16 v31, 0x400

    .line 576
    .line 577
    goto :goto_21

    .line 578
    :cond_27
    :goto_22
    if-eqz v28, :cond_28

    .line 579
    .line 580
    const/16 v28, 0x0

    .line 581
    .line 582
    goto :goto_23

    .line 583
    :cond_28
    const/16 v28, 0x8

    .line 584
    .line 585
    :goto_23
    if-eqz v27, :cond_29

    .line 586
    .line 587
    const/16 v21, 0x0

    .line 588
    .line 589
    goto :goto_24

    .line 590
    :cond_29
    const/16 v21, 0x8

    .line 591
    .line 592
    :goto_24
    move/from16 v46, v21

    .line 593
    .line 594
    move-object/from16 v21, v4

    .line 595
    .line 596
    move/from16 v4, v28

    .line 597
    .line 598
    goto :goto_25

    .line 599
    :cond_2a
    move-object/from16 v21, v4

    .line 600
    .line 601
    const/4 v4, 0x0

    .line 602
    const/16 v46, 0x0

    .line 603
    .line 604
    :goto_25
    const-wide/16 v27, 0x20

    .line 605
    .line 606
    and-long v27, v29, v27

    .line 607
    .line 608
    cmp-long v24, v27, v19

    .line 609
    .line 610
    if-eqz v24, :cond_2b

    .line 611
    .line 612
    move/from16 v24, v4

    .line 613
    .line 614
    iget-object v4, v1, Lq8/M7;->c0:Landroid/view/View;

    .line 615
    .line 616
    check-cast v4, Landroid/widget/ImageView;

    .line 617
    .line 618
    move-object/from16 v27, v5

    .line 619
    .line 620
    iget-object v5, v1, Lq8/Vd;->l0:LU8/b;

    .line 621
    .line 622
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 623
    .line 624
    .line 625
    iget-object v4, v1, Lq8/M7;->d0:Landroid/view/View;

    .line 626
    .line 627
    check-cast v4, Landroid/widget/FrameLayout;

    .line 628
    .line 629
    iget-object v5, v1, Lq8/Vd;->m0:LU8/b;

    .line 630
    .line 631
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 632
    .line 633
    .line 634
    iget-object v4, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 635
    .line 636
    iget-object v5, v1, Lq8/Vd;->n0:LU8/b;

    .line 637
    .line 638
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 639
    .line 640
    .line 641
    goto :goto_26

    .line 642
    :cond_2b
    move/from16 v24, v4

    .line 643
    .line 644
    move-object/from16 v27, v5

    .line 645
    .line 646
    :goto_26
    and-long v4, v29, v25

    .line 647
    .line 648
    cmp-long v4, v4, v19

    .line 649
    .line 650
    if-eqz v4, :cond_2c

    .line 651
    .line 652
    iget-object v4, v1, Lq8/M7;->c0:Landroid/view/View;

    .line 653
    .line 654
    check-cast v4, Landroid/widget/ImageView;

    .line 655
    .line 656
    invoke-virtual {v4, v9}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 657
    .line 658
    .line 659
    iget-object v4, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 660
    .line 661
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 662
    .line 663
    invoke-direct {v5, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 664
    .line 665
    .line 666
    invoke-virtual {v4, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 667
    .line 668
    .line 669
    iget-object v2, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 670
    .line 671
    invoke-virtual {v2, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 672
    .line 673
    .line 674
    iget-object v2, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 675
    .line 676
    invoke-static {v2, v8}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 677
    .line 678
    .line 679
    iget-object v2, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 680
    .line 681
    invoke-static {v2, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 682
    .line 683
    .line 684
    iget-object v2, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 685
    .line 686
    invoke-virtual {v2, v6}, Landroid/widget/ToggleButton;->setTextOff(Ljava/lang/CharSequence;)V

    .line 687
    .line 688
    .line 689
    iget-object v2, v1, Lq8/Vd;->g0:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 690
    .line 691
    invoke-virtual {v2, v10}, Landroid/widget/ToggleButton;->setTextOn(Ljava/lang/CharSequence;)V

    .line 692
    .line 693
    .line 694
    iget-object v2, v1, Lq8/Vd;->j0:Landroid/widget/ImageView;

    .line 695
    .line 696
    sget-object v4, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 697
    .line 698
    invoke-virtual {v2, v12}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 699
    .line 700
    .line 701
    iget-object v2, v1, Lq8/Vd;->j0:Landroid/widget/ImageView;

    .line 702
    .line 703
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 704
    .line 705
    .line 706
    iget-object v2, v1, Lq8/Vd;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 707
    .line 708
    invoke-static {v2, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 709
    .line 710
    .line 711
    iget-object v2, v1, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 712
    .line 713
    invoke-virtual {v2, v13}, Landroid/view/View;->setVisibility(I)V

    .line 714
    .line 715
    .line 716
    iget-object v2, v1, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 717
    .line 718
    invoke-static {v2, v15}, Lq8/G0;->o(Landroid/view/View;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    iget-object v2, v1, Lq8/M7;->f0:Landroid/view/View;

    .line 722
    .line 723
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 724
    .line 725
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 726
    .line 727
    .line 728
    iget-object v0, v1, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 729
    .line 730
    move-object/from16 v5, v27

    .line 731
    .line 732
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 733
    .line 734
    .line 735
    :cond_2c
    and-long v2, v29, v22

    .line 736
    .line 737
    cmp-long v0, v2, v19

    .line 738
    .line 739
    if-eqz v0, :cond_2d

    .line 740
    .line 741
    iget-object v0, v1, Lq8/Vd;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 742
    .line 743
    move/from16 v2, v24

    .line 744
    .line 745
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 746
    .line 747
    .line 748
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 749
    .line 750
    move-object v6, v0

    .line 751
    check-cast v6, Lq8/w0;

    .line 752
    .line 753
    iget-object v7, v1, Lq8/Vd;->h0:Lcom/apple/android/music/common/CustomImageView;

    .line 754
    .line 755
    const/4 v13, 0x0

    .line 756
    const/4 v14, 0x0

    .line 757
    const/4 v10, 0x0

    .line 758
    const/4 v11, 0x0

    .line 759
    const/4 v12, 0x0

    .line 760
    const/4 v15, 0x0

    .line 761
    move-object/from16 v9, v16

    .line 762
    .line 763
    const/16 v16, 0x0

    .line 764
    .line 765
    move-object/from16 v8, v37

    .line 766
    .line 767
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 768
    .line 769
    .line 770
    iget-object v0, v1, Lq8/Vd;->i0:Lcom/apple/android/music/common/views/Monogram;

    .line 771
    .line 772
    move/from16 v2, v46

    .line 773
    .line 774
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 775
    .line 776
    .line 777
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 778
    .line 779
    move-object/from16 v35, v0

    .line 780
    .line 781
    check-cast v35, Lq8/w0;

    .line 782
    .line 783
    iget-object v0, v1, Lq8/M7;->f0:Landroid/view/View;

    .line 784
    .line 785
    move-object/from16 v36, v0

    .line 786
    .line 787
    check-cast v36, Lcom/apple/android/music/common/CustomImageView;

    .line 788
    .line 789
    const/16 v42, 0x0

    .line 790
    .line 791
    const/16 v43, 0x0

    .line 792
    .line 793
    const/16 v38, 0x0

    .line 794
    .line 795
    const/16 v39, 0x0

    .line 796
    .line 797
    const/16 v40, 0x0

    .line 798
    .line 799
    const/16 v41, 0x0

    .line 800
    .line 801
    const/16 v44, 0x0

    .line 802
    .line 803
    const/16 v45, 0x0

    .line 804
    .line 805
    invoke-static/range {v35 .. v45}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 806
    .line 807
    .line 808
    :cond_2d
    and-long v2, v29, v17

    .line 809
    .line 810
    cmp-long v0, v2, v19

    .line 811
    .line 812
    if-eqz v0, :cond_2e

    .line 813
    .line 814
    iget-object v0, v1, Lq8/Vd;->i0:Lcom/apple/android/music/common/views/Monogram;

    .line 815
    .line 816
    move-object/from16 v15, v21

    .line 817
    .line 818
    invoke-virtual {v0, v15}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 819
    .line 820
    .line 821
    :cond_2e
    return-void

    .line 822
    :catchall_0
    move-exception v0

    .line 823
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 824
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Vd;->o0:J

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
    iput-wide v0, p0, Lq8/Vd;->o0:J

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

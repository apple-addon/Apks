.class public final Lq8/a4;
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

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/b;

.field public final g0:LU8/c;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x5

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
    iput-wide v3, p0, Lq8/a4;->h0:J

    .line 14
    .line 15
    const-class p1, Lq8/w0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    aget-object p1, v0, p1

    .line 22
    .line 23
    check-cast p1, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    iput-object p1, p0, Lq8/a4;->a0:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    aget-object p1, v0, v2

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    iput-object p1, p0, Lq8/a4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    aget-object v3, v0, p1

    .line 41
    .line 42
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    iput-object v3, p0, Lq8/a4;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x3

    .line 50
    aget-object v3, v0, v3

    .line 51
    .line 52
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    iput-object v3, p0, Lq8/a4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x4

    .line 60
    aget-object v0, v0, v3

    .line 61
    .line 62
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    iput-object v0, p0, Lq8/a4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const v0, 0x7f0a02dc

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    new-instance p2, LU8/b;

    .line 76
    .line 77
    invoke-direct {p2, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Lq8/a4;->f0:LU8/b;

    .line 81
    .line 82
    new-instance p2, LU8/c;

    .line 83
    .line 84
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 85
    .line 86
    .line 87
    iput-object p2, p0, Lq8/a4;->g0:LU8/c;

    .line 88
    .line 89
    invoke-virtual {p0}, Lq8/a4;->x()V

    .line 90
    .line 91
    .line 92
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
    iget-wide p2, p0, Lq8/a4;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/a4;->h0:J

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
    iget-wide p2, p0, Lq8/a4;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/a4;->h0:J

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
    iget-wide p2, p0, Lq8/a4;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/a4;->h0:J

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
    iget-wide p1, p0, Lq8/a4;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/a4;->h0:J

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/a4;->h0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/a4;->h0:J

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/a4;->h0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/a4;->h0:J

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
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/a4;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/a4;->h0:J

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
    const-wide/16 v17, 0x31

    .line 19
    .line 20
    const-wide/16 v7, 0x29

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const-wide/16 v19, 0x21

    .line 24
    .line 25
    const/4 v11, 0x1

    .line 26
    const/4 v12, 0x0

    .line 27
    const/4 v13, 0x0

    .line 28
    if-eqz v0, :cond_10

    .line 29
    .line 30
    and-long v14, v2, v19

    .line 31
    .line 32
    cmp-long v0, v14, v4

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    if-eqz v9, :cond_0

    .line 37
    .line 38
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 39
    .line 40
    .line 41
    move-result v13

    .line 42
    :cond_0
    and-long v14, v2, v17

    .line 43
    .line 44
    cmp-long v14, v14, v4

    .line 45
    .line 46
    if-eqz v14, :cond_1

    .line 47
    .line 48
    if-eqz v9, :cond_1

    .line 49
    .line 50
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v14

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    move-object v14, v10

    .line 56
    :goto_0
    and-long v15, v2, v7

    .line 57
    .line 58
    cmp-long v15, v15, v4

    .line 59
    .line 60
    if-eqz v15, :cond_f

    .line 61
    .line 62
    if-eqz v9, :cond_2

    .line 63
    .line 64
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v10

    .line 68
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 69
    .line 70
    .line 71
    move-result v15

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move v15, v12

    .line 74
    :goto_1
    move-wide/from16 v21, v4

    .line 75
    .line 76
    if-eqz v0, :cond_a

    .line 77
    .line 78
    const/16 v4, 0x21

    .line 79
    .line 80
    if-ne v15, v4, :cond_3

    .line 81
    .line 82
    move v4, v11

    .line 83
    goto :goto_2

    .line 84
    :cond_3
    move v4, v12

    .line 85
    :goto_2
    const/16 v5, 0x1e

    .line 86
    .line 87
    if-ne v15, v5, :cond_4

    .line 88
    .line 89
    move v5, v11

    .line 90
    goto :goto_3

    .line 91
    :cond_4
    move v5, v12

    .line 92
    :goto_3
    if-eqz v0, :cond_6

    .line 93
    .line 94
    if-eqz v4, :cond_5

    .line 95
    .line 96
    const-wide/16 v23, 0x2000

    .line 97
    .line 98
    :goto_4
    or-long v2, v2, v23

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_5
    const-wide/16 v23, 0x1000

    .line 102
    .line 103
    goto :goto_4

    .line 104
    :cond_6
    :goto_5
    and-long v23, v2, v19

    .line 105
    .line 106
    cmp-long v0, v23, v21

    .line 107
    .line 108
    if-eqz v0, :cond_8

    .line 109
    .line 110
    if-eqz v5, :cond_7

    .line 111
    .line 112
    const-wide/32 v23, 0x8000

    .line 113
    .line 114
    .line 115
    :goto_6
    or-long v2, v2, v23

    .line 116
    .line 117
    goto :goto_7

    .line 118
    :cond_7
    const-wide/16 v23, 0x4000

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_8
    :goto_7
    if-eqz v5, :cond_9

    .line 122
    .line 123
    move v0, v12

    .line 124
    goto :goto_8

    .line 125
    :cond_9
    const/16 v0, 0x8

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_a
    move v0, v12

    .line 129
    move v4, v0

    .line 130
    move v5, v4

    .line 131
    :goto_8
    const/4 v6, 0x6

    .line 132
    if-ne v15, v6, :cond_b

    .line 133
    .line 134
    move v6, v11

    .line 135
    goto :goto_9

    .line 136
    :cond_b
    move v6, v12

    .line 137
    :goto_9
    and-long v23, v2, v7

    .line 138
    .line 139
    cmp-long v23, v23, v21

    .line 140
    .line 141
    if-eqz v23, :cond_d

    .line 142
    .line 143
    if-eqz v6, :cond_c

    .line 144
    .line 145
    const-wide/16 v23, 0x800

    .line 146
    .line 147
    :goto_a
    or-long v2, v2, v23

    .line 148
    .line 149
    goto :goto_b

    .line 150
    :cond_c
    const-wide/16 v23, 0x400

    .line 151
    .line 152
    goto :goto_a

    .line 153
    :cond_d
    :goto_b
    if-eqz v6, :cond_e

    .line 154
    .line 155
    sget-object v6, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 156
    .line 157
    goto :goto_c

    .line 158
    :cond_e
    sget-object v6, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 159
    .line 160
    :goto_c
    move/from16 v28, v11

    .line 161
    .line 162
    move-object v11, v6

    .line 163
    move-wide v6, v7

    .line 164
    move-object v8, v10

    .line 165
    move-object v10, v14

    .line 166
    move/from16 v14, v28

    .line 167
    .line 168
    goto :goto_e

    .line 169
    :cond_f
    move-wide/from16 v21, v4

    .line 170
    .line 171
    move-wide v6, v7

    .line 172
    move-object v8, v10

    .line 173
    move v0, v12

    .line 174
    move v4, v0

    .line 175
    move v5, v4

    .line 176
    move v15, v5

    .line 177
    move-object v10, v14

    .line 178
    move v14, v11

    .line 179
    :goto_d
    move-object v11, v8

    .line 180
    goto :goto_e

    .line 181
    :cond_10
    move-wide/from16 v21, v4

    .line 182
    .line 183
    move-wide v6, v7

    .line 184
    move-object v8, v10

    .line 185
    move v14, v11

    .line 186
    move v0, v12

    .line 187
    move v4, v0

    .line 188
    move v5, v4

    .line 189
    move v15, v5

    .line 190
    goto :goto_d

    .line 191
    :goto_e
    and-long v23, v2, v19

    .line 192
    .line 193
    cmp-long v23, v23, v21

    .line 194
    .line 195
    const-wide/16 v24, 0x40

    .line 196
    .line 197
    if-eqz v23, :cond_13

    .line 198
    .line 199
    if-eqz v4, :cond_11

    .line 200
    .line 201
    move v5, v14

    .line 202
    :cond_11
    if-eqz v23, :cond_14

    .line 203
    .line 204
    if-eqz v5, :cond_12

    .line 205
    .line 206
    const-wide/16 v26, 0x80

    .line 207
    .line 208
    or-long v2, v2, v26

    .line 209
    .line 210
    goto :goto_f

    .line 211
    :cond_12
    or-long v2, v2, v24

    .line 212
    .line 213
    goto :goto_f

    .line 214
    :cond_13
    move v5, v12

    .line 215
    :cond_14
    :goto_f
    and-long v23, v2, v24

    .line 216
    .line 217
    cmp-long v4, v23, v21

    .line 218
    .line 219
    if-eqz v4, :cond_15

    .line 220
    .line 221
    const/16 v4, 0x9

    .line 222
    .line 223
    if-ne v15, v4, :cond_15

    .line 224
    .line 225
    move v4, v14

    .line 226
    goto :goto_10

    .line 227
    :cond_15
    move v4, v12

    .line 228
    :goto_10
    and-long v23, v2, v19

    .line 229
    .line 230
    cmp-long v15, v23, v21

    .line 231
    .line 232
    if-eqz v15, :cond_1a

    .line 233
    .line 234
    if-eqz v5, :cond_16

    .line 235
    .line 236
    move v4, v14

    .line 237
    :cond_16
    if-eqz v15, :cond_18

    .line 238
    .line 239
    if-eqz v4, :cond_17

    .line 240
    .line 241
    const-wide/16 v14, 0x200

    .line 242
    .line 243
    :goto_11
    or-long/2addr v2, v14

    .line 244
    goto :goto_12

    .line 245
    :cond_17
    const-wide/16 v14, 0x100

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_18
    :goto_12
    if-eqz v4, :cond_19

    .line 249
    .line 250
    const/16 v16, 0x8

    .line 251
    .line 252
    goto :goto_13

    .line 253
    :cond_19
    move/from16 v16, v12

    .line 254
    .line 255
    :goto_13
    move/from16 v4, v16

    .line 256
    .line 257
    goto :goto_14

    .line 258
    :cond_1a
    move v4, v12

    .line 259
    :goto_14
    const-wide/16 v14, 0x20

    .line 260
    .line 261
    and-long/2addr v14, v2

    .line 262
    cmp-long v5, v14, v21

    .line 263
    .line 264
    if-eqz v5, :cond_1b

    .line 265
    .line 266
    iget-object v5, v1, Lq8/a4;->a0:Landroid/widget/LinearLayout;

    .line 267
    .line 268
    iget-object v14, v1, Lq8/a4;->f0:LU8/b;

    .line 269
    .line 270
    invoke-virtual {v5, v14}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 271
    .line 272
    .line 273
    iget-object v5, v1, Lq8/a4;->a0:Landroid/widget/LinearLayout;

    .line 274
    .line 275
    iget-object v14, v1, Lq8/a4;->g0:LU8/c;

    .line 276
    .line 277
    invoke-virtual {v5, v14}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 278
    .line 279
    .line 280
    :cond_1b
    and-long v5, v2, v6

    .line 281
    .line 282
    cmp-long v5, v5, v21

    .line 283
    .line 284
    if-eqz v5, :cond_1c

    .line 285
    .line 286
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 287
    .line 288
    move-object v6, v5

    .line 289
    check-cast v6, Lq8/w0;

    .line 290
    .line 291
    iget-object v7, v1, Lq8/a4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 292
    .line 293
    move v5, v13

    .line 294
    const/4 v13, 0x0

    .line 295
    const/4 v14, 0x0

    .line 296
    move-object v15, v10

    .line 297
    const/4 v10, 0x0

    .line 298
    move/from16 v16, v12

    .line 299
    .line 300
    const/4 v12, 0x0

    .line 301
    move-object/from16 v23, v15

    .line 302
    .line 303
    const/4 v15, 0x0

    .line 304
    move/from16 v24, v16

    .line 305
    .line 306
    const/16 v16, 0x0

    .line 307
    .line 308
    move-wide/from16 v25, v2

    .line 309
    .line 310
    move-object/from16 v2, v23

    .line 311
    .line 312
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 313
    .line 314
    .line 315
    goto :goto_15

    .line 316
    :cond_1c
    move-wide/from16 v25, v2

    .line 317
    .line 318
    move-object v2, v10

    .line 319
    move v5, v13

    .line 320
    :goto_15
    and-long v6, v25, v19

    .line 321
    .line 322
    cmp-long v3, v6, v21

    .line 323
    .line 324
    if-eqz v3, :cond_1d

    .line 325
    .line 326
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 327
    .line 328
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    iget-object v6, v1, Lq8/a4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 333
    .line 334
    invoke-interface {v3, v6, v5, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 335
    .line 336
    .line 337
    iget-object v3, v1, Lq8/a4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 338
    .line 339
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 340
    .line 341
    .line 342
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 343
    .line 344
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 345
    .line 346
    .line 347
    move-result-object v3

    .line 348
    iget-object v4, v1, Lq8/a4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 349
    .line 350
    const/4 v5, 0x0

    .line 351
    invoke-interface {v3, v4, v9, v5}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 352
    .line 353
    .line 354
    iget-object v3, v1, Lq8/a4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 355
    .line 356
    invoke-virtual {v3, v0}, Landroid/view/View;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 360
    .line 361
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    iget-object v3, v1, Lq8/a4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 366
    .line 367
    invoke-virtual {v0, v3, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 368
    .line 369
    .line 370
    iget-object v0, v1, Lq8/a4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 371
    .line 372
    invoke-static {v0, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 373
    .line 374
    .line 375
    :cond_1d
    and-long v3, v25, v17

    .line 376
    .line 377
    cmp-long v0, v3, v21

    .line 378
    .line 379
    if-eqz v0, :cond_1e

    .line 380
    .line 381
    iget-object v0, v1, Lq8/a4;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 382
    .line 383
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    :cond_1e
    return-void

    .line 387
    :catchall_0
    move-exception v0

    .line 388
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 389
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/a4;->h0:J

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
    iput-wide v0, p0, Lq8/a4;->h0:J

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

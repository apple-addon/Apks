.class public final Lq8/Z3;
.super Lq8/E1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final c0:Landroid/widget/LinearLayout;

.field public final d0:Lcom/apple/android/music/common/CustomImageView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/b;

.field public final g0:LU8/c;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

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
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    const/4 v3, 0x4

    .line 13
    aget-object v3, v0, v3

    .line 14
    .line 15
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 16
    .line 17
    invoke-direct {p0, p1, p2, v2, v3}, Lq8/E1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 18
    .line 19
    .line 20
    const-wide/16 v2, -0x1

    .line 21
    .line 22
    iput-wide v2, p0, Lq8/Z3;->h0:J

    .line 23
    .line 24
    const-class p1, Lq8/w0;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lq8/E1;->X:Landroid/view/View;

    .line 30
    .line 31
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lq8/E1;->a0:Landroid/view/View;

    .line 37
    .line 38
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    aget-object p1, v0, p1

    .line 45
    .line 46
    check-cast p1, Landroid/widget/LinearLayout;

    .line 47
    .line 48
    iput-object p1, p0, Lq8/Z3;->c0:Landroid/widget/LinearLayout;

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x1

    .line 54
    aget-object v2, v0, p1

    .line 55
    .line 56
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 57
    .line 58
    iput-object v2, p0, Lq8/Z3;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 v2, 0x2

    .line 64
    aget-object v0, v0, v2

    .line 65
    .line 66
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    iput-object v0, p0, Lq8/Z3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const v0, 0x7f0a02dc

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance p2, LU8/b;

    .line 80
    .line 81
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 82
    .line 83
    .line 84
    iput-object p2, p0, Lq8/Z3;->f0:LU8/b;

    .line 85
    .line 86
    new-instance p1, LU8/c;

    .line 87
    .line 88
    invoke-direct {p1, p0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 89
    .line 90
    .line 91
    iput-object p1, p0, Lq8/Z3;->g0:LU8/c;

    .line 92
    .line 93
    invoke-virtual {p0}, Lq8/Z3;->x()V

    .line 94
    .line 95
    .line 96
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
    iget-wide p2, p0, Lq8/Z3;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Z3;->h0:J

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
    iget-wide p2, p0, Lq8/Z3;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Z3;->h0:J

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
    iget-wide p2, p0, Lq8/Z3;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Z3;->h0:J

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
    const/16 p3, 0x89

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Z3;->h0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Z3;->h0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 4
    .line 5
    iget v0, p0, Lq8/E1;->Z:I

    .line 6
    .line 7
    iget-object p0, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/apple/android/music/common/R0;

    .line 4
    .line 5
    iget v1, p0, Lq8/E1;->Z:I

    .line 6
    .line 7
    iget-object p0, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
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
    iput p1, p0, Lq8/E1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Z3;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Z3;->h0:J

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
    iput-object p2, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Z3;->h0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/Z3;->h0:J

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
    iput-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Z3;->h0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/Z3;->h0:J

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
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Z3;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Z3;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/E1;->b0:Ljava/lang/Object;

    .line 12
    .line 13
    move-object v9, v0

    .line 14
    check-cast v9, Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    const-wide/16 v6, 0x79

    .line 17
    .line 18
    and-long/2addr v6, v2

    .line 19
    cmp-long v0, v6, v4

    .line 20
    .line 21
    const-wide/16 v6, 0x49

    .line 22
    .line 23
    const-wide/16 v17, 0x71

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    const-wide/16 v10, 0x41

    .line 27
    .line 28
    const/4 v12, 0x0

    .line 29
    const/4 v13, 0x0

    .line 30
    if-eqz v0, :cond_c

    .line 31
    .line 32
    and-long v14, v2, v10

    .line 33
    .line 34
    cmp-long v0, v14, v4

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    if-eqz v9, :cond_0

    .line 39
    .line 40
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 41
    .line 42
    .line 43
    move-result v13

    .line 44
    :cond_0
    and-long v14, v2, v17

    .line 45
    .line 46
    cmp-long v0, v14, v4

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    if-eqz v9, :cond_1

    .line 51
    .line 52
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v14

    .line 60
    goto :goto_0

    .line 61
    :cond_1
    move-object v14, v8

    .line 62
    move v0, v12

    .line 63
    :goto_0
    and-long v15, v2, v6

    .line 64
    .line 65
    cmp-long v15, v15, v4

    .line 66
    .line 67
    if-eqz v15, :cond_b

    .line 68
    .line 69
    if-eqz v9, :cond_2

    .line 70
    .line 71
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 76
    .line 77
    .line 78
    move-result v16

    .line 79
    move-wide/from16 v19, v4

    .line 80
    .line 81
    move/from16 v4, v16

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-wide/from16 v19, v4

    .line 85
    .line 86
    move v4, v12

    .line 87
    :goto_1
    const/4 v5, 0x6

    .line 88
    if-ne v4, v5, :cond_3

    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    move v4, v12

    .line 93
    :goto_2
    if-eqz v15, :cond_5

    .line 94
    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    const-wide/16 v15, 0x100

    .line 98
    .line 99
    :goto_3
    or-long/2addr v2, v15

    .line 100
    goto :goto_4

    .line 101
    :cond_4
    const-wide/16 v15, 0x80

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_5
    :goto_4
    and-long v15, v2, v10

    .line 105
    .line 106
    cmp-long v5, v15, v19

    .line 107
    .line 108
    if-eqz v5, :cond_7

    .line 109
    .line 110
    if-eqz v4, :cond_6

    .line 111
    .line 112
    const-wide/16 v15, 0x400

    .line 113
    .line 114
    :goto_5
    or-long/2addr v2, v15

    .line 115
    goto :goto_6

    .line 116
    :cond_6
    const-wide/16 v15, 0x200

    .line 117
    .line 118
    goto :goto_5

    .line 119
    :cond_7
    :goto_6
    if-eqz v4, :cond_8

    .line 120
    .line 121
    sget-object v5, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_8
    sget-object v5, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 125
    .line 126
    :goto_7
    and-long v15, v2, v10

    .line 127
    .line 128
    cmp-long v15, v15, v19

    .line 129
    .line 130
    if-eqz v15, :cond_a

    .line 131
    .line 132
    if-eqz v4, :cond_9

    .line 133
    .line 134
    const/16 v4, 0x8

    .line 135
    .line 136
    goto :goto_8

    .line 137
    :cond_9
    move v4, v12

    .line 138
    :goto_8
    move-wide/from16 v21, v10

    .line 139
    .line 140
    move-object v11, v5

    .line 141
    move-object v5, v14

    .line 142
    move-wide/from16 v14, v21

    .line 143
    .line 144
    goto :goto_9

    .line 145
    :cond_a
    move-wide/from16 v21, v10

    .line 146
    .line 147
    move-object v11, v5

    .line 148
    move-object v5, v14

    .line 149
    move-wide/from16 v14, v21

    .line 150
    .line 151
    move v4, v12

    .line 152
    goto :goto_9

    .line 153
    :cond_b
    move-wide/from16 v19, v4

    .line 154
    .line 155
    move v4, v12

    .line 156
    move-object v5, v14

    .line 157
    move-wide v14, v10

    .line 158
    move-object v11, v8

    .line 159
    goto :goto_9

    .line 160
    :cond_c
    move-wide/from16 v19, v4

    .line 161
    .line 162
    move-object v5, v8

    .line 163
    move-wide v14, v10

    .line 164
    move v0, v12

    .line 165
    move v4, v0

    .line 166
    move-object v11, v5

    .line 167
    :goto_9
    and-long/2addr v14, v2

    .line 168
    cmp-long v10, v14, v19

    .line 169
    .line 170
    if-eqz v10, :cond_d

    .line 171
    .line 172
    iget-object v10, v1, Lq8/E1;->X:Landroid/view/View;

    .line 173
    .line 174
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 175
    .line 176
    invoke-virtual {v10, v4}, Landroid/view/View;->setVisibility(I)V

    .line 177
    .line 178
    .line 179
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 180
    .line 181
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    iget-object v10, v1, Lq8/E1;->X:Landroid/view/View;

    .line 186
    .line 187
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-interface {v4, v10, v9, v12}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 190
    .line 191
    .line 192
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 193
    .line 194
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 195
    .line 196
    .line 197
    move-result-object v4

    .line 198
    iget-object v10, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 199
    .line 200
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 201
    .line 202
    invoke-virtual {v4, v10, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 203
    .line 204
    .line 205
    iget-object v4, v1, Lq8/E1;->a0:Landroid/view/View;

    .line 206
    .line 207
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 208
    .line 209
    invoke-static {v4, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 210
    .line 211
    .line 212
    iget-object v4, v1, Lq8/Z3;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 213
    .line 214
    invoke-virtual {v4, v13}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 215
    .line 216
    .line 217
    iget-object v4, v1, Lq8/Z3;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 218
    .line 219
    invoke-virtual {v4, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 220
    .line 221
    .line 222
    iget-object v4, v1, Lq8/Z3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 223
    .line 224
    invoke-static {v4, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 225
    .line 226
    .line 227
    iget-object v4, v1, Lq8/Z3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 228
    .line 229
    invoke-static {v4, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 230
    .line 231
    .line 232
    :cond_d
    const-wide/16 v12, 0x40

    .line 233
    .line 234
    and-long/2addr v12, v2

    .line 235
    cmp-long v4, v12, v19

    .line 236
    .line 237
    if-eqz v4, :cond_e

    .line 238
    .line 239
    iget-object v4, v1, Lq8/Z3;->c0:Landroid/widget/LinearLayout;

    .line 240
    .line 241
    iget-object v10, v1, Lq8/Z3;->f0:LU8/b;

    .line 242
    .line 243
    invoke-virtual {v4, v10}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 244
    .line 245
    .line 246
    iget-object v4, v1, Lq8/Z3;->c0:Landroid/widget/LinearLayout;

    .line 247
    .line 248
    iget-object v10, v1, Lq8/Z3;->g0:LU8/c;

    .line 249
    .line 250
    invoke-virtual {v4, v10}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 251
    .line 252
    .line 253
    :cond_e
    and-long/2addr v6, v2

    .line 254
    cmp-long v4, v6, v19

    .line 255
    .line 256
    if-eqz v4, :cond_f

    .line 257
    .line 258
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 259
    .line 260
    move-object v6, v4

    .line 261
    check-cast v6, Lq8/w0;

    .line 262
    .line 263
    iget-object v7, v1, Lq8/Z3;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 264
    .line 265
    const/4 v13, 0x0

    .line 266
    const/4 v14, 0x0

    .line 267
    const/4 v10, 0x0

    .line 268
    const/4 v12, 0x0

    .line 269
    const/4 v15, 0x0

    .line 270
    const/16 v16, 0x0

    .line 271
    .line 272
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 273
    .line 274
    .line 275
    :cond_f
    const-wide/16 v6, 0x51

    .line 276
    .line 277
    and-long/2addr v6, v2

    .line 278
    cmp-long v4, v6, v19

    .line 279
    .line 280
    if-eqz v4, :cond_10

    .line 281
    .line 282
    iget-object v4, v1, Lq8/Z3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 283
    .line 284
    invoke-static {v4, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 285
    .line 286
    .line 287
    :cond_10
    and-long v2, v2, v17

    .line 288
    .line 289
    cmp-long v2, v2, v19

    .line 290
    .line 291
    if-eqz v2, :cond_11

    .line 292
    .line 293
    iget-object v1, v1, Lq8/Z3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 294
    .line 295
    invoke-static {v1, v0, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    :cond_11
    return-void

    .line 299
    :catchall_0
    move-exception v0

    .line 300
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 301
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Z3;->h0:J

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
    iput-wide v0, p0, Lq8/Z3;->h0:J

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

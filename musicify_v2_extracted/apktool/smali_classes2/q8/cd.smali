.class public final Lq8/cd;
.super Lq8/l2;
.source "MusicApp"

# interfaces
.implements LU8/a$a;


# static fields
.field public static final h0:Landroid/util/SparseIntArray;


# instance fields
.field public final d0:Lcom/apple/android/music/common/CustomImageView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/a;

.field public g0:J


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
    sput-object v0, Lq8/cd;->h0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0adc

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/cd;->h0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    aget-object v3, v0, v1

    .line 11
    .line 12
    move-object v7, v3

    .line 13
    check-cast v7, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 14
    .line 15
    const/4 v3, 0x5

    .line 16
    aget-object v3, v0, v3

    .line 17
    .line 18
    move-object v8, v3

    .line 19
    check-cast v8, Landroid/view/View;

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    aget-object v3, v0, v3

    .line 23
    .line 24
    move-object v9, v3

    .line 25
    check-cast v9, Landroid/widget/ImageView;

    .line 26
    .line 27
    const/4 v3, 0x6

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    check-cast v3, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    move-object v4, p0

    .line 33
    move-object v5, p1

    .line 34
    move-object v6, p2

    .line 35
    invoke-direct/range {v4 .. v9}, Lq8/l2;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 p0, -0x1

    .line 39
    .line 40
    iput-wide p0, v4, Lq8/cd;->g0:J

    .line 41
    .line 42
    iget-object p0, v4, Lq8/l2;->X:Landroid/view/View;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 45
    .line 46
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, v4, Lq8/l2;->b0:Landroid/view/View;

    .line 50
    .line 51
    check-cast p0, Landroid/widget/ImageView;

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x0

    .line 57
    aget-object p0, v0, p0

    .line 58
    .line 59
    check-cast p0, Landroid/widget/LinearLayout;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x2

    .line 65
    aget-object p0, v0, p0

    .line 66
    .line 67
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 68
    .line 69
    iput-object p0, v4, Lq8/cd;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x3

    .line 75
    aget-object p0, v0, p0

    .line 76
    .line 77
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    iput-object p0, v4, Lq8/cd;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const p0, 0x7f0a02dc

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    new-instance p0, LU8/a;

    .line 91
    .line 92
    invoke-direct {p0, v4, v1}, LU8/a;-><init>(LU8/a$a;I)V

    .line 93
    .line 94
    .line 95
    iput-object p0, v4, Lq8/cd;->f0:LU8/a;

    .line 96
    .line 97
    invoke-virtual {v4}, Lq8/cd;->x()V

    .line 98
    .line 99
    .line 100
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
    iget-wide p2, p0, Lq8/cd;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/cd;->g0:J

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
    iget-wide p2, p0, Lq8/cd;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/cd;->g0:J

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
    const/16 p3, 0xbf

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/cd;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/cd;->g0:J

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
    const/16 p3, 0x1b9

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/cd;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/cd;->g0:J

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

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/l2;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2, p3, p0, v0}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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
    iput p1, p0, Lq8/l2;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/cd;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/cd;->g0:J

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
    iput-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/cd;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/cd;->g0:J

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
    iput-object p2, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/cd;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/cd;->g0:J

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
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/cd;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/cd;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x79

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v6, 0x61

    .line 19
    .line 20
    const-wide/16 v10, 0x41

    .line 21
    .line 22
    const-wide/16 v12, 0x59

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    const/4 v15, 0x0

    .line 27
    if-eqz v0, :cond_4

    .line 28
    .line 29
    and-long v16, v2, v12

    .line 30
    .line 31
    cmp-long v0, v16, v4

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    if-eqz v9, :cond_0

    .line 36
    .line 37
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v16

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move-object v0, v8

    .line 47
    move-object/from16 v16, v0

    .line 48
    .line 49
    :goto_0
    and-long v17, v2, v10

    .line 50
    .line 51
    cmp-long v17, v17, v4

    .line 52
    .line 53
    if-eqz v17, :cond_1

    .line 54
    .line 55
    if-eqz v9, :cond_1

    .line 56
    .line 57
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isSharedPlaylist()Z

    .line 58
    .line 59
    .line 60
    move-result v14

    .line 61
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 62
    .line 63
    .line 64
    move-result v15

    .line 65
    :cond_1
    and-long v17, v2, v6

    .line 66
    .line 67
    cmp-long v17, v17, v4

    .line 68
    .line 69
    if-eqz v17, :cond_3

    .line 70
    .line 71
    if-eqz v9, :cond_2

    .line 72
    .line 73
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    :cond_2
    move-wide/from16 v17, v4

    .line 78
    .line 79
    iget-object v4, v1, Lq8/l2;->b0:Landroid/view/View;

    .line 80
    .line 81
    check-cast v4, Landroid/widget/ImageView;

    .line 82
    .line 83
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    const v5, 0x7f14023a

    .line 88
    .line 89
    .line 90
    move-wide/from16 v19, v6

    .line 91
    .line 92
    filled-new-array {v8}, [Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    invoke-virtual {v4, v5, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v4

    .line 100
    move-object v5, v8

    .line 101
    move-object v8, v0

    .line 102
    move-object v0, v5

    .line 103
    move-wide v5, v12

    .line 104
    move-object/from16 v12, v16

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move-wide/from16 v17, v4

    .line 108
    .line 109
    move-wide/from16 v19, v6

    .line 110
    .line 111
    move-object v4, v8

    .line 112
    move-wide v5, v12

    .line 113
    move-object/from16 v12, v16

    .line 114
    .line 115
    move-object v8, v0

    .line 116
    move-object v0, v4

    .line 117
    goto :goto_1

    .line 118
    :cond_4
    move-wide/from16 v17, v4

    .line 119
    .line 120
    move-wide/from16 v19, v6

    .line 121
    .line 122
    move-object v0, v8

    .line 123
    move-object v4, v0

    .line 124
    move-wide v5, v12

    .line 125
    move-object v12, v4

    .line 126
    :goto_1
    and-long/2addr v10, v2

    .line 127
    cmp-long v7, v10, v17

    .line 128
    .line 129
    if-eqz v7, :cond_5

    .line 130
    .line 131
    iget-object v7, v1, Lq8/l2;->X:Landroid/view/View;

    .line 132
    .line 133
    check-cast v7, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 134
    .line 135
    invoke-static {v7, v14}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 136
    .line 137
    .line 138
    iget-object v7, v1, Lq8/cd;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 139
    .line 140
    invoke-virtual {v7, v15}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 141
    .line 142
    .line 143
    :cond_5
    const-wide/16 v10, 0x40

    .line 144
    .line 145
    and-long/2addr v10, v2

    .line 146
    cmp-long v7, v10, v17

    .line 147
    .line 148
    if-eqz v7, :cond_6

    .line 149
    .line 150
    iget-object v7, v1, Lq8/l2;->X:Landroid/view/View;

    .line 151
    .line 152
    check-cast v7, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 153
    .line 154
    iget-object v10, v1, Lq8/cd;->f0:LU8/a;

    .line 155
    .line 156
    invoke-virtual {v7, v10}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 157
    .line 158
    .line 159
    :cond_6
    and-long v10, v2, v19

    .line 160
    .line 161
    cmp-long v7, v10, v17

    .line 162
    .line 163
    if-eqz v7, :cond_8

    .line 164
    .line 165
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 166
    .line 167
    const/4 v10, 0x4

    .line 168
    if-lt v7, v10, :cond_7

    .line 169
    .line 170
    iget-object v7, v1, Lq8/l2;->b0:Landroid/view/View;

    .line 171
    .line 172
    check-cast v7, Landroid/widget/ImageView;

    .line 173
    .line 174
    invoke-virtual {v7, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    :cond_7
    iget-object v4, v1, Lq8/cd;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    invoke-static {v4, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 180
    .line 181
    .line 182
    :cond_8
    and-long/2addr v2, v5

    .line 183
    cmp-long v0, v2, v17

    .line 184
    .line 185
    if-eqz v0, :cond_9

    .line 186
    .line 187
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 188
    .line 189
    move-object v6, v0

    .line 190
    check-cast v6, Lq8/w0;

    .line 191
    .line 192
    iget-object v7, v1, Lq8/cd;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 193
    .line 194
    const/4 v13, 0x0

    .line 195
    const/4 v14, 0x0

    .line 196
    const/4 v10, 0x0

    .line 197
    const/4 v11, 0x0

    .line 198
    const/4 v15, 0x0

    .line 199
    const/16 v16, 0x0

    .line 200
    .line 201
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 202
    .line 203
    .line 204
    :cond_9
    return-void

    .line 205
    :catchall_0
    move-exception v0

    .line 206
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 207
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/cd;->g0:J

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
    iput-wide v0, p0, Lq8/cd;->g0:J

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

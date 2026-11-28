.class public final Lq8/Ye;
.super Lq8/l2;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final h0:Landroid/util/SparseIntArray;


# instance fields
.field public final d0:Landroid/widget/LinearLayout;

.field public final e0:LU8/b;

.field public final f0:LU8/b;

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
    sput-object v0, Lq8/Ye;->h0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0630

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/Ye;->h0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Landroid/widget/FrameLayout;

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    aget-object v3, v0, v1

    .line 16
    .line 17
    move-object v7, v3

    .line 18
    check-cast v7, Landroid/widget/ImageView;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    aget-object v4, v0, v3

    .line 22
    .line 23
    move-object v8, v4

    .line 24
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 25
    .line 26
    const/4 v4, 0x3

    .line 27
    aget-object v4, v0, v4

    .line 28
    .line 29
    move-object v9, v4

    .line 30
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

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
    iput-wide p0, v4, Lq8/Ye;->g0:J

    .line 41
    .line 42
    iget-object p0, v4, Lq8/l2;->X:Landroid/view/View;

    .line 43
    .line 44
    check-cast p0, Landroid/widget/ImageView;

    .line 45
    .line 46
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, v4, Lq8/l2;->a0:Landroid/view/View;

    .line 50
    .line 51
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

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
    iput-object p0, v4, Lq8/Ye;->d0:Landroid/widget/LinearLayout;

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, v4, Lq8/l2;->b0:Landroid/view/View;

    .line 67
    .line 68
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const p0, 0x7f0a02dc

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    new-instance p0, LU8/b;

    .line 80
    .line 81
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 82
    .line 83
    .line 84
    iput-object p0, v4, Lq8/Ye;->e0:LU8/b;

    .line 85
    .line 86
    new-instance p0, LU8/b;

    .line 87
    .line 88
    invoke-direct {p0, v4, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 89
    .line 90
    .line 91
    iput-object p0, v4, Lq8/Ye;->f0:LU8/b;

    .line 92
    .line 93
    invoke-virtual {v4}, Lq8/Ye;->x()V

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
    iget-wide p2, p0, Lq8/Ye;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Ye;->g0:J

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
    iget-wide p2, p0, Lq8/Ye;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Ye;->g0:J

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
    iget-wide p2, p0, Lq8/Ye;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Ye;->g0:J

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
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/l2;->Y:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget v0, p0, Lq8/l2;->Z:I

    .line 21
    .line 22
    iget-object p0, p0, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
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
    iget-wide p1, p0, Lq8/Ye;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Ye;->g0:J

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
    iget-wide p1, p0, Lq8/Ye;->g0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/Ye;->g0:J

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
    iget-wide p1, p0, Lq8/Ye;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/Ye;->g0:J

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
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ye;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ye;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/l2;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x39

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v6, v6, v4

    .line 17
    .line 18
    const-wide/16 v7, 0x21

    .line 19
    .line 20
    const-wide/16 v9, 0x31

    .line 21
    .line 22
    const-wide/16 v11, 0x29

    .line 23
    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    if-eqz v6, :cond_3

    .line 27
    .line 28
    and-long v15, v2, v11

    .line 29
    .line 30
    cmp-long v6, v15, v4

    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    move-object v6, v13

    .line 42
    :goto_0
    and-long v15, v2, v9

    .line 43
    .line 44
    cmp-long v15, v15, v4

    .line 45
    .line 46
    if-eqz v15, :cond_1

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v13

    .line 54
    :cond_1
    and-long v15, v2, v7

    .line 55
    .line 56
    cmp-long v15, v15, v4

    .line 57
    .line 58
    if-eqz v15, :cond_2

    .line 59
    .line 60
    if-eqz v0, :cond_2

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 63
    .line 64
    .line 65
    move-result v14

    .line 66
    :cond_2
    move-object/from16 v17, v6

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move-object/from16 v17, v13

    .line 70
    .line 71
    :goto_1
    const-wide/16 v15, 0x20

    .line 72
    .line 73
    and-long/2addr v15, v2

    .line 74
    cmp-long v0, v15, v4

    .line 75
    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    iget-object v0, v1, Lq8/l2;->X:Landroid/view/View;

    .line 79
    .line 80
    check-cast v0, Landroid/widget/ImageView;

    .line 81
    .line 82
    iget-object v6, v1, Lq8/Ye;->f0:LU8/b;

    .line 83
    .line 84
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    iget-object v0, v1, Lq8/Ye;->d0:Landroid/widget/LinearLayout;

    .line 88
    .line 89
    iget-object v6, v1, Lq8/Ye;->e0:LU8/b;

    .line 90
    .line 91
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    :cond_4
    and-long v6, v2, v7

    .line 95
    .line 96
    cmp-long v0, v6, v4

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    iget-object v0, v1, Lq8/l2;->a0:Landroid/view/View;

    .line 101
    .line 102
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 103
    .line 104
    invoke-virtual {v0, v14}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 105
    .line 106
    .line 107
    :cond_5
    and-long v6, v2, v11

    .line 108
    .line 109
    cmp-long v0, v6, v4

    .line 110
    .line 111
    if-eqz v0, :cond_6

    .line 112
    .line 113
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 114
    .line 115
    move-object v15, v0

    .line 116
    check-cast v15, Lq8/w0;

    .line 117
    .line 118
    iget-object v0, v1, Lq8/l2;->a0:Landroid/view/View;

    .line 119
    .line 120
    move-object/from16 v16, v0

    .line 121
    .line 122
    check-cast v16, Lcom/apple/android/music/common/CustomImageView;

    .line 123
    .line 124
    sget-object v19, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 125
    .line 126
    const/16 v22, 0x0

    .line 127
    .line 128
    const/16 v23, 0x0

    .line 129
    .line 130
    const/16 v18, 0x0

    .line 131
    .line 132
    const/16 v20, 0x0

    .line 133
    .line 134
    const/16 v21, 0x0

    .line 135
    .line 136
    const/16 v24, 0x0

    .line 137
    .line 138
    const/16 v25, 0x0

    .line 139
    .line 140
    invoke-static/range {v15 .. v25}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    and-long/2addr v2, v9

    .line 144
    cmp-long v0, v2, v4

    .line 145
    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    iget-object v0, v1, Lq8/l2;->b0:Landroid/view/View;

    .line 149
    .line 150
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 153
    .line 154
    .line 155
    :cond_7
    return-void

    .line 156
    :catchall_0
    move-exception v0

    .line 157
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 158
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ye;->g0:J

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
    iput-wide v0, p0, Lq8/Ye;->g0:J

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

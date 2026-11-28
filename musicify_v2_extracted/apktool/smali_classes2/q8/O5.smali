.class public final Lq8/O5;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/Monogram;

.field public final d0:Landroid/widget/ImageView;

.field public final e0:Landroid/widget/ImageView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:LU8/b;

.field public final j0:LU8/c;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/16 v0, 0x8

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
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v3, -0x1

    .line 13
    .line 14
    iput-wide v3, p0, Lq8/O5;->k0:J

    .line 15
    .line 16
    const-class p1, Lq8/w0;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    aget-object p1, v0, p1

    .line 23
    .line 24
    check-cast p1, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    iput-object p1, p0, Lq8/O5;->a0:Landroid/widget/LinearLayout;

    .line 27
    .line 28
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    aget-object p1, v0, v2

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 34
    .line 35
    iput-object p1, p0, Lq8/O5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x2

    .line 41
    aget-object v3, v0, p1

    .line 42
    .line 43
    check-cast v3, Lcom/apple/android/music/common/views/Monogram;

    .line 44
    .line 45
    iput-object v3, p0, Lq8/O5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 46
    .line 47
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const/4 v3, 0x3

    .line 51
    aget-object v3, v0, v3

    .line 52
    .line 53
    check-cast v3, Landroid/widget/ImageView;

    .line 54
    .line 55
    iput-object v3, p0, Lq8/O5;->d0:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x4

    .line 61
    aget-object v3, v0, v3

    .line 62
    .line 63
    check-cast v3, Landroid/widget/ImageView;

    .line 64
    .line 65
    iput-object v3, p0, Lq8/O5;->e0:Landroid/widget/ImageView;

    .line 66
    .line 67
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 v3, 0x5

    .line 71
    aget-object v3, v0, v3

    .line 72
    .line 73
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    iput-object v3, p0, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 v3, 0x6

    .line 81
    aget-object v3, v0, v3

    .line 82
    .line 83
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    iput-object v3, p0, Lq8/O5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    const/4 v3, 0x7

    .line 91
    aget-object v0, v0, v3

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    iput-object v0, p0, Lq8/O5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    const v0, 0x7f0a02dc

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    new-instance p2, LU8/b;

    .line 107
    .line 108
    invoke-direct {p2, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 109
    .line 110
    .line 111
    iput-object p2, p0, Lq8/O5;->i0:LU8/b;

    .line 112
    .line 113
    new-instance p2, LU8/c;

    .line 114
    .line 115
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 116
    .line 117
    .line 118
    iput-object p2, p0, Lq8/O5;->j0:LU8/c;

    .line 119
    .line 120
    invoke-virtual {p0}, Lq8/O5;->x()V

    .line 121
    .line 122
    .line 123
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
    iget-wide p2, p0, Lq8/O5;->k0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/O5;->k0:J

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
    iget-wide p2, p0, Lq8/O5;->k0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/O5;->k0:J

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
    iget-wide p2, p0, Lq8/O5;->k0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/O5;->k0:J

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
    iget-wide p2, p0, Lq8/O5;->k0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/O5;->k0:J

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
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/O5;->k0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/O5;->k0:J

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
    iput p1, p0, Lq8/b1;->Z:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/O5;->k0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/O5;->k0:J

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
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/O5;->k0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/O5;->k0:J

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
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/O5;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/O5;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v0, v1, Lq8/b1;->Z:I

    .line 14
    .line 15
    const-wide/16 v6, 0x7b

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const-wide/16 v17, 0x71

    .line 21
    .line 22
    const/4 v11, 0x0

    .line 23
    const-wide/16 v12, 0x49

    .line 24
    .line 25
    const-wide/16 v14, 0x41

    .line 26
    .line 27
    const/16 v16, 0x1

    .line 28
    .line 29
    move-wide/from16 v19, v4

    .line 30
    .line 31
    const/4 v5, 0x0

    .line 32
    if-eqz v6, :cond_1c

    .line 33
    .line 34
    and-long v21, v2, v14

    .line 35
    .line 36
    cmp-long v6, v21, v19

    .line 37
    .line 38
    const/16 v21, 0x2

    .line 39
    .line 40
    if-eqz v6, :cond_b

    .line 41
    .line 42
    invoke-static {v9}, Lq8/G0;->G(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 43
    .line 44
    .line 45
    move-result v22

    .line 46
    invoke-static {v9}, Lq8/G0;->e(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 47
    .line 48
    .line 49
    move-result v23

    .line 50
    if-eqz v6, :cond_1

    .line 51
    .line 52
    if-eqz v22, :cond_0

    .line 53
    .line 54
    const-wide/32 v24, 0x100000

    .line 55
    .line 56
    .line 57
    :goto_0
    or-long v2, v2, v24

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const-wide/32 v24, 0x80000

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    :goto_1
    if-eqz v9, :cond_2

    .line 65
    .line 66
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getPosition()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 75
    .line 76
    .line 77
    move-result v24

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    move/from16 v24, v5

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v6, 0x0

    .line 83
    :goto_2
    and-long v25, v2, v14

    .line 84
    .line 85
    cmp-long v25, v25, v19

    .line 86
    .line 87
    if-eqz v25, :cond_4

    .line 88
    .line 89
    if-eqz v5, :cond_3

    .line 90
    .line 91
    const-wide/16 v25, 0x400

    .line 92
    .line 93
    :goto_3
    or-long v2, v2, v25

    .line 94
    .line 95
    goto :goto_4

    .line 96
    :cond_3
    const-wide/16 v25, 0x200

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    :goto_4
    if-eqz v22, :cond_5

    .line 100
    .line 101
    const/16 v22, 0x0

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_5
    const/16 v22, 0x8

    .line 105
    .line 106
    :goto_5
    if-eqz v5, :cond_6

    .line 107
    .line 108
    const/4 v5, 0x0

    .line 109
    goto :goto_6

    .line 110
    :cond_6
    const/4 v5, 0x4

    .line 111
    :goto_6
    if-lez v6, :cond_7

    .line 112
    .line 113
    move/from16 v6, v16

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_7
    const/4 v6, 0x0

    .line 117
    :goto_7
    and-long v25, v2, v14

    .line 118
    .line 119
    cmp-long v25, v25, v19

    .line 120
    .line 121
    if-eqz v25, :cond_9

    .line 122
    .line 123
    if-eqz v6, :cond_8

    .line 124
    .line 125
    const-wide/16 v25, 0x100

    .line 126
    .line 127
    :goto_8
    or-long v2, v2, v25

    .line 128
    .line 129
    goto :goto_9

    .line 130
    :cond_8
    const-wide/16 v25, 0x80

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_9
    :goto_9
    if-eqz v6, :cond_a

    .line 134
    .line 135
    move/from16 v6, v16

    .line 136
    .line 137
    goto :goto_a

    .line 138
    :cond_a
    move/from16 v6, v21

    .line 139
    .line 140
    goto :goto_a

    .line 141
    :cond_b
    move/from16 v24, v5

    .line 142
    .line 143
    const/4 v5, 0x0

    .line 144
    const/4 v6, 0x0

    .line 145
    const/16 v22, 0x0

    .line 146
    .line 147
    const/16 v23, 0x0

    .line 148
    .line 149
    :goto_a
    and-long v25, v2, v17

    .line 150
    .line 151
    cmp-long v25, v25, v19

    .line 152
    .line 153
    if-eqz v25, :cond_d

    .line 154
    .line 155
    if-eqz v9, :cond_c

    .line 156
    .line 157
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 158
    .line 159
    .line 160
    move-result v25

    .line 161
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object v26

    .line 165
    goto :goto_b

    .line 166
    :cond_c
    move-object/from16 v26, v11

    .line 167
    .line 168
    const/16 v25, 0x0

    .line 169
    .line 170
    :goto_b
    invoke-static {v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 171
    .line 172
    .line 173
    move-result v27

    .line 174
    goto :goto_c

    .line 175
    :cond_d
    move-object/from16 v26, v11

    .line 176
    .line 177
    const/16 v25, 0x0

    .line 178
    .line 179
    const/16 v27, 0x0

    .line 180
    .line 181
    :goto_c
    and-long v28, v2, v12

    .line 182
    .line 183
    cmp-long v28, v28, v19

    .line 184
    .line 185
    if-eqz v28, :cond_1b

    .line 186
    .line 187
    if-eqz v9, :cond_e

    .line 188
    .line 189
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v11

    .line 193
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 194
    .line 195
    .line 196
    move-result v28

    .line 197
    move/from16 v7, v28

    .line 198
    .line 199
    :goto_d
    const-wide/32 v28, 0x8000

    .line 200
    .line 201
    .line 202
    goto :goto_e

    .line 203
    :cond_e
    const/4 v7, 0x0

    .line 204
    goto :goto_d

    .line 205
    :goto_e
    invoke-static {v9}, Lcom/apple/android/music/i0;->e(Lcom/apple/android/music/model/CollectionItemView;)Lcom/apple/android/music/i0;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    and-long v30, v2, v14

    .line 210
    .line 211
    cmp-long v30, v30, v19

    .line 212
    .line 213
    if-eqz v30, :cond_16

    .line 214
    .line 215
    const/16 v10, 0xb

    .line 216
    .line 217
    if-ne v7, v10, :cond_f

    .line 218
    .line 219
    move/from16 v10, v16

    .line 220
    .line 221
    :goto_f
    move-wide/from16 v32, v12

    .line 222
    .line 223
    goto :goto_10

    .line 224
    :cond_f
    const/4 v10, 0x0

    .line 225
    goto :goto_f

    .line 226
    :goto_10
    const/4 v12, 0x6

    .line 227
    if-ne v7, v12, :cond_10

    .line 228
    .line 229
    move/from16 v12, v16

    .line 230
    .line 231
    goto :goto_11

    .line 232
    :cond_10
    const/4 v12, 0x0

    .line 233
    :goto_11
    if-eqz v30, :cond_12

    .line 234
    .line 235
    if-eqz v10, :cond_11

    .line 236
    .line 237
    const-wide/16 v34, 0x4000

    .line 238
    .line 239
    :goto_12
    or-long v2, v2, v34

    .line 240
    .line 241
    goto :goto_13

    .line 242
    :cond_11
    const-wide/16 v34, 0x2000

    .line 243
    .line 244
    goto :goto_12

    .line 245
    :cond_12
    :goto_13
    and-long v34, v2, v14

    .line 246
    .line 247
    cmp-long v13, v34, v19

    .line 248
    .line 249
    if-eqz v13, :cond_14

    .line 250
    .line 251
    if-eqz v12, :cond_13

    .line 252
    .line 253
    const-wide/32 v34, 0x40000

    .line 254
    .line 255
    .line 256
    :goto_14
    or-long v2, v2, v34

    .line 257
    .line 258
    goto :goto_15

    .line 259
    :cond_13
    const-wide/32 v34, 0x20000

    .line 260
    .line 261
    .line 262
    goto :goto_14

    .line 263
    :cond_14
    :goto_15
    if-eqz v10, :cond_15

    .line 264
    .line 265
    move/from16 v10, v21

    .line 266
    .line 267
    goto :goto_16

    .line 268
    :cond_15
    const/4 v10, 0x0

    .line 269
    :goto_16
    if-eqz v12, :cond_17

    .line 270
    .line 271
    goto :goto_17

    .line 272
    :cond_16
    move-wide/from16 v32, v12

    .line 273
    .line 274
    const/4 v10, 0x0

    .line 275
    :cond_17
    const/16 v21, 0x0

    .line 276
    .line 277
    :goto_17
    const/16 v12, 0x25

    .line 278
    .line 279
    if-eq v7, v12, :cond_18

    .line 280
    .line 281
    move/from16 v7, v16

    .line 282
    .line 283
    goto :goto_18

    .line 284
    :cond_18
    const/4 v7, 0x0

    .line 285
    :goto_18
    and-long v12, v2, v32

    .line 286
    .line 287
    cmp-long v12, v12, v19

    .line 288
    .line 289
    if-eqz v12, :cond_19

    .line 290
    .line 291
    if-eqz v7, :cond_1a

    .line 292
    .line 293
    const-wide/32 v12, 0x10000

    .line 294
    .line 295
    .line 296
    or-long/2addr v2, v12

    .line 297
    :cond_19
    :goto_19
    move-object v12, v8

    .line 298
    move/from16 v13, v21

    .line 299
    .line 300
    move/from16 v36, v25

    .line 301
    .line 302
    move/from16 v37, v27

    .line 303
    .line 304
    move v8, v7

    .line 305
    move v7, v6

    .line 306
    move/from16 v6, v24

    .line 307
    .line 308
    move-wide/from16 v38, v14

    .line 309
    .line 310
    move/from16 v14, v22

    .line 311
    .line 312
    move-wide/from16 v21, v38

    .line 313
    .line 314
    move/from16 v15, v23

    .line 315
    .line 316
    goto :goto_1a

    .line 317
    :cond_1a
    or-long v2, v2, v28

    .line 318
    .line 319
    goto :goto_19

    .line 320
    :cond_1b
    move-wide/from16 v32, v12

    .line 321
    .line 322
    const-wide/32 v28, 0x8000

    .line 323
    .line 324
    .line 325
    move-wide v7, v14

    .line 326
    move/from16 v14, v22

    .line 327
    .line 328
    move-wide/from16 v21, v7

    .line 329
    .line 330
    move v7, v6

    .line 331
    move-object v12, v11

    .line 332
    move/from16 v15, v23

    .line 333
    .line 334
    move/from16 v6, v24

    .line 335
    .line 336
    move/from16 v36, v25

    .line 337
    .line 338
    move/from16 v37, v27

    .line 339
    .line 340
    const/4 v8, 0x0

    .line 341
    const/4 v10, 0x0

    .line 342
    const/4 v13, 0x0

    .line 343
    goto :goto_1a

    .line 344
    :cond_1c
    move-wide/from16 v32, v12

    .line 345
    .line 346
    const-wide/32 v28, 0x8000

    .line 347
    .line 348
    .line 349
    move v6, v5

    .line 350
    move-object v12, v11

    .line 351
    move-object/from16 v26, v12

    .line 352
    .line 353
    move-wide/from16 v21, v14

    .line 354
    .line 355
    const/4 v5, 0x0

    .line 356
    const/4 v7, 0x0

    .line 357
    const/4 v8, 0x0

    .line 358
    const/4 v10, 0x0

    .line 359
    const/4 v13, 0x0

    .line 360
    const/4 v14, 0x0

    .line 361
    const/4 v15, 0x0

    .line 362
    const/16 v36, 0x0

    .line 363
    .line 364
    const/16 v37, 0x0

    .line 365
    .line 366
    :goto_1a
    and-long v23, v2, v28

    .line 367
    .line 368
    cmp-long v23, v23, v19

    .line 369
    .line 370
    if-eqz v23, :cond_1d

    .line 371
    .line 372
    if-eqz v11, :cond_1d

    .line 373
    .line 374
    move/from16 v23, v16

    .line 375
    .line 376
    goto :goto_1b

    .line 377
    :cond_1d
    const/16 v23, 0x0

    .line 378
    .line 379
    :goto_1b
    and-long v24, v2, v32

    .line 380
    .line 381
    cmp-long v24, v24, v19

    .line 382
    .line 383
    if-eqz v24, :cond_21

    .line 384
    .line 385
    if-eqz v8, :cond_1e

    .line 386
    .line 387
    goto :goto_1c

    .line 388
    :cond_1e
    move/from16 v16, v23

    .line 389
    .line 390
    :goto_1c
    if-eqz v24, :cond_20

    .line 391
    .line 392
    if-eqz v16, :cond_1f

    .line 393
    .line 394
    const-wide/16 v23, 0x1000

    .line 395
    .line 396
    :goto_1d
    or-long v2, v2, v23

    .line 397
    .line 398
    goto :goto_1e

    .line 399
    :cond_1f
    const-wide/16 v23, 0x800

    .line 400
    .line 401
    goto :goto_1d

    .line 402
    :cond_20
    :goto_1e
    if-eqz v16, :cond_21

    .line 403
    .line 404
    const/16 v31, 0x8

    .line 405
    .line 406
    goto :goto_1f

    .line 407
    :cond_21
    const/16 v31, 0x0

    .line 408
    .line 409
    :goto_1f
    const-wide/16 v23, 0x40

    .line 410
    .line 411
    and-long v23, v2, v23

    .line 412
    .line 413
    cmp-long v8, v23, v19

    .line 414
    .line 415
    if-eqz v8, :cond_22

    .line 416
    .line 417
    iget-object v8, v1, Lq8/O5;->a0:Landroid/widget/LinearLayout;

    .line 418
    .line 419
    iget-object v4, v1, Lq8/O5;->i0:LU8/b;

    .line 420
    .line 421
    invoke-virtual {v8, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 422
    .line 423
    .line 424
    iget-object v4, v1, Lq8/O5;->a0:Landroid/widget/LinearLayout;

    .line 425
    .line 426
    iget-object v8, v1, Lq8/O5;->j0:LU8/c;

    .line 427
    .line 428
    invoke-virtual {v4, v8}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 429
    .line 430
    .line 431
    :cond_22
    and-long v21, v2, v21

    .line 432
    .line 433
    cmp-long v4, v21, v19

    .line 434
    .line 435
    if-eqz v4, :cond_23

    .line 436
    .line 437
    iget-object v4, v1, Lq8/O5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 438
    .line 439
    invoke-virtual {v4, v6}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 440
    .line 441
    .line 442
    iget-object v4, v1, Lq8/O5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 443
    .line 444
    invoke-virtual {v4, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 445
    .line 446
    .line 447
    iget-object v4, v1, Lq8/O5;->d0:Landroid/widget/ImageView;

    .line 448
    .line 449
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 450
    .line 451
    .line 452
    iget-object v4, v1, Lq8/O5;->e0:Landroid/widget/ImageView;

    .line 453
    .line 454
    sget-object v5, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 455
    .line 456
    invoke-virtual {v4, v15}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 457
    .line 458
    .line 459
    iget-object v4, v1, Lq8/O5;->e0:Landroid/widget/ImageView;

    .line 460
    .line 461
    invoke-virtual {v4, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 462
    .line 463
    .line 464
    iget-object v4, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 465
    .line 466
    invoke-virtual {v4, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 467
    .line 468
    .line 469
    iget-object v4, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 470
    .line 471
    invoke-virtual {v4, v10}, Landroid/widget/TextView;->setMinLines(I)V

    .line 472
    .line 473
    .line 474
    iget-object v4, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 475
    .line 476
    invoke-static {v4, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 477
    .line 478
    .line 479
    iget-object v4, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 480
    .line 481
    invoke-static {v4, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 482
    .line 483
    .line 484
    iget-object v4, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 485
    .line 486
    invoke-static {v4, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 487
    .line 488
    .line 489
    iget-object v4, v1, Lq8/O5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 490
    .line 491
    invoke-virtual {v4, v13}, Landroid/widget/TextView;->setMinLines(I)V

    .line 492
    .line 493
    .line 494
    iget-object v4, v1, Lq8/O5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 495
    .line 496
    invoke-static {v4, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 497
    .line 498
    .line 499
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 500
    .line 501
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 502
    .line 503
    .line 504
    move-result-object v4

    .line 505
    iget-object v5, v1, Lq8/O5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 506
    .line 507
    const/4 v6, 0x0

    .line 508
    invoke-interface {v4, v5, v9, v6}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 509
    .line 510
    .line 511
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 512
    .line 513
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 514
    .line 515
    .line 516
    move-result-object v4

    .line 517
    iget-object v5, v1, Lq8/O5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 518
    .line 519
    invoke-virtual {v4, v5, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 520
    .line 521
    .line 522
    iget-object v4, v1, Lq8/O5;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 523
    .line 524
    invoke-static {v4, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 525
    .line 526
    .line 527
    :cond_23
    and-long v4, v2, v32

    .line 528
    .line 529
    cmp-long v4, v4, v19

    .line 530
    .line 531
    if-eqz v4, :cond_24

    .line 532
    .line 533
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 534
    .line 535
    move-object v6, v4

    .line 536
    check-cast v6, Lq8/w0;

    .line 537
    .line 538
    iget-object v7, v1, Lq8/O5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 539
    .line 540
    const/4 v13, 0x0

    .line 541
    const/4 v14, 0x0

    .line 542
    const/4 v10, 0x0

    .line 543
    move-object v8, v11

    .line 544
    move-object v11, v12

    .line 545
    const/4 v12, 0x0

    .line 546
    const/4 v15, 0x0

    .line 547
    const/16 v16, 0x0

    .line 548
    .line 549
    move-object/from16 v4, v26

    .line 550
    .line 551
    move/from16 v5, v31

    .line 552
    .line 553
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 554
    .line 555
    .line 556
    iget-object v6, v1, Lq8/O5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 557
    .line 558
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 559
    .line 560
    .line 561
    goto :goto_20

    .line 562
    :cond_24
    move-object/from16 v4, v26

    .line 563
    .line 564
    :goto_20
    const-wide/16 v5, 0x51

    .line 565
    .line 566
    and-long/2addr v5, v2

    .line 567
    cmp-long v5, v5, v19

    .line 568
    .line 569
    if-eqz v5, :cond_25

    .line 570
    .line 571
    iget-object v5, v1, Lq8/O5;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 572
    .line 573
    invoke-virtual {v5, v4}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    iget-object v5, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 577
    .line 578
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 579
    .line 580
    .line 581
    :cond_25
    and-long v5, v2, v17

    .line 582
    .line 583
    cmp-long v5, v5, v19

    .line 584
    .line 585
    if-eqz v5, :cond_26

    .line 586
    .line 587
    iget-object v5, v1, Lq8/O5;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 588
    .line 589
    move/from16 v6, v36

    .line 590
    .line 591
    move/from16 v7, v37

    .line 592
    .line 593
    invoke-static {v5, v6, v7, v4}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 594
    .line 595
    .line 596
    :cond_26
    const-wide/16 v4, 0x43

    .line 597
    .line 598
    and-long/2addr v2, v4

    .line 599
    cmp-long v2, v2, v19

    .line 600
    .line 601
    if-eqz v2, :cond_27

    .line 602
    .line 603
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 604
    .line 605
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 606
    .line 607
    .line 608
    move-result-object v2

    .line 609
    iget-object v1, v1, Lq8/O5;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 610
    .line 611
    invoke-interface {v2, v0, v1, v9}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 612
    .line 613
    .line 614
    :cond_27
    return-void

    .line 615
    :catchall_0
    move-exception v0

    .line 616
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 617
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/O5;->k0:J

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
    iput-wide v0, p0, Lq8/O5;->k0:J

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

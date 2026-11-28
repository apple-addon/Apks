.class public final Lq8/p7;
.super Lq8/o7;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public final b0:Landroid/widget/RelativeLayout;

.field public final c0:Lcom/apple/android/music/common/CustomImageView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/c;

.field public final g0:LU8/b;

.field public h0:J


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
    sput-object v0, Lq8/p7;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0703

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a070b

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/p7;->i0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x6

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
    const/4 v1, 0x5

    .line 15
    aget-object v1, v0, v1

    .line 16
    .line 17
    check-cast v1, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-direct {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 21
    .line 22
    .line 23
    const-wide/16 v3, -0x1

    .line 24
    .line 25
    iput-wide v3, p0, Lq8/p7;->h0:J

    .line 26
    .line 27
    const/4 p1, 0x0

    .line 28
    aget-object p1, v0, p1

    .line 29
    .line 30
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 31
    .line 32
    iput-object p1, p0, Lq8/p7;->b0:Landroid/widget/RelativeLayout;

    .line 33
    .line 34
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    aget-object p1, v0, v1

    .line 38
    .line 39
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 40
    .line 41
    iput-object p1, p0, Lq8/p7;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 42
    .line 43
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x2

    .line 47
    aget-object v3, v0, p1

    .line 48
    .line 49
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    iput-object v3, p0, Lq8/p7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const/4 v3, 0x3

    .line 57
    aget-object v0, v0, v3

    .line 58
    .line 59
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    iput-object v0, p0, Lq8/p7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const v0, 0x7f0a02dc

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    new-instance p2, LU8/c;

    .line 73
    .line 74
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 75
    .line 76
    .line 77
    iput-object p2, p0, Lq8/p7;->f0:LU8/c;

    .line 78
    .line 79
    new-instance p1, LU8/b;

    .line 80
    .line 81
    invoke-direct {p1, p0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 82
    .line 83
    .line 84
    iput-object p1, p0, Lq8/p7;->g0:LU8/b;

    .line 85
    .line 86
    invoke-virtual {p0}, Lq8/p7;->x()V

    .line 87
    .line 88
    .line 89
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
    iget-wide p2, p0, Lq8/p7;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/p7;->h0:J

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
    iget-wide p2, p0, Lq8/p7;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/p7;->h0:J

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
    iget-wide p2, p0, Lq8/p7;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/p7;->h0:J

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
    iget-wide p2, p0, Lq8/p7;->h0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x40

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/p7;->h0:J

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
    iget-object p2, p0, Lq8/o7;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/o7;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/o7;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/o7;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/o7;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/o7;->X:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/o7;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/p7;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/p7;->h0:J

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
    iput-object p2, p0, Lq8/o7;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/p7;->h0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/p7;->h0:J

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
    const/16 v1, 0x2d

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Lq8/w0;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/o7;->a0:Ljava/lang/Object;

    .line 67
    .line 68
    return v0

    .line 69
    :cond_2
    const/4 v1, 0x0

    .line 70
    const/16 v2, 0x5c

    .line 71
    .line 72
    if-ne v2, p1, :cond_3

    .line 73
    .line 74
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 75
    .line 76
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 77
    .line 78
    .line 79
    iput-object p2, p0, Lq8/o7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 80
    .line 81
    monitor-enter p0

    .line 82
    :try_start_4
    iget-wide p1, p0, Lq8/p7;->h0:J

    .line 83
    .line 84
    const-wide/16 v3, 0x1

    .line 85
    .line 86
    or-long/2addr p1, v3

    .line 87
    iput-wide p1, p0, Lq8/p7;->h0:J

    .line 88
    .line 89
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 90
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 94
    .line 95
    .line 96
    return v0

    .line 97
    :catchall_2
    move-exception p1

    .line 98
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 99
    throw p1

    .line 100
    :cond_3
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
    iget-wide v2, v1, Lq8/p7;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/p7;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/o7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0xf1

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v17, 0xe1

    .line 19
    .line 20
    const-wide/16 v6, 0x91

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    and-long v11, v2, v6

    .line 27
    .line 28
    cmp-long v0, v11, v4

    .line 29
    .line 30
    if-eqz v0, :cond_0

    .line 31
    .line 32
    if-eqz v9, :cond_0

    .line 33
    .line 34
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move-object v0, v8

    .line 40
    :goto_0
    and-long v11, v2, v17

    .line 41
    .line 42
    cmp-long v11, v11, v4

    .line 43
    .line 44
    if-eqz v11, :cond_1

    .line 45
    .line 46
    if-eqz v9, :cond_1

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
    :cond_1
    move-object/from16 v22, v8

    .line 57
    .line 58
    move-object v8, v0

    .line 59
    move-object/from16 v0, v22

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_2
    move-object v0, v8

    .line 63
    :goto_1
    const-wide/16 v11, 0x80

    .line 64
    .line 65
    and-long/2addr v11, v2

    .line 66
    cmp-long v11, v11, v4

    .line 67
    .line 68
    if-eqz v11, :cond_3

    .line 69
    .line 70
    iget-object v11, v1, Lq8/p7;->b0:Landroid/widget/RelativeLayout;

    .line 71
    .line 72
    iget-object v12, v1, Lq8/p7;->g0:LU8/b;

    .line 73
    .line 74
    invoke-virtual {v11, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 75
    .line 76
    .line 77
    iget-object v11, v1, Lq8/p7;->b0:Landroid/widget/RelativeLayout;

    .line 78
    .line 79
    iget-object v12, v1, Lq8/p7;->f0:LU8/c;

    .line 80
    .line 81
    invoke-virtual {v11, v12}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 82
    .line 83
    .line 84
    :cond_3
    and-long/2addr v6, v2

    .line 85
    cmp-long v6, v6, v4

    .line 86
    .line 87
    if-eqz v6, :cond_4

    .line 88
    .line 89
    iget-object v6, v1, Lq8/o7;->a0:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v6, Lq8/w0;

    .line 92
    .line 93
    iget-object v7, v1, Lq8/p7;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 94
    .line 95
    sget-object v11, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 96
    .line 97
    const/4 v13, 0x0

    .line 98
    const/4 v14, 0x0

    .line 99
    move v12, v10

    .line 100
    const/4 v10, 0x0

    .line 101
    move v15, v12

    .line 102
    const/4 v12, 0x0

    .line 103
    move/from16 v16, v15

    .line 104
    .line 105
    const/4 v15, 0x0

    .line 106
    move/from16 v19, v16

    .line 107
    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    move-wide/from16 v20, v4

    .line 111
    .line 112
    move/from16 v4, v19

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
    move v4, v10

    .line 121
    :goto_2
    const-wide/16 v5, 0xa1

    .line 122
    .line 123
    and-long/2addr v5, v2

    .line 124
    cmp-long v5, v5, v20

    .line 125
    .line 126
    if-eqz v5, :cond_5

    .line 127
    .line 128
    iget-object v5, v1, Lq8/p7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 129
    .line 130
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    const-wide/16 v5, 0x81

    .line 134
    .line 135
    and-long/2addr v5, v2

    .line 136
    cmp-long v5, v5, v20

    .line 137
    .line 138
    if-eqz v5, :cond_6

    .line 139
    .line 140
    iget-object v5, v1, Lq8/p7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    invoke-static {v5, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 143
    .line 144
    .line 145
    iget-object v5, v1, Lq8/p7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 146
    .line 147
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 148
    .line 149
    .line 150
    iget-object v5, v1, Lq8/p7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 153
    .line 154
    .line 155
    :cond_6
    and-long v2, v2, v17

    .line 156
    .line 157
    cmp-long v2, v2, v20

    .line 158
    .line 159
    if-eqz v2, :cond_7

    .line 160
    .line 161
    iget-object v1, v1, Lq8/p7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-static {v1, v4, v0}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 164
    .line 165
    .line 166
    :cond_7
    return-void

    .line 167
    :catchall_0
    move-exception v0

    .line 168
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 169
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/p7;->h0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/p7;->h0:J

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

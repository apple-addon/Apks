.class public final Lq8/T7;
.super Lq8/S7;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final k0:Landroid/util/SparseIntArray;


# instance fields
.field public final c0:Landroid/widget/RelativeLayout;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:LU8/c;

.field public final i0:LU8/b;

.field public j0:J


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
    sput-object v0, Lq8/T7;->k0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0705

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/T7;->k0:Landroid/util/SparseIntArray;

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
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 13
    .line 14
    const/4 v4, 0x6

    .line 15
    aget-object v4, v0, v4

    .line 16
    .line 17
    check-cast v4, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v3}, Lq8/S7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v3, -0x1

    .line 23
    .line 24
    iput-wide v3, p0, Lq8/T7;->j0:J

    .line 25
    .line 26
    const-class p1, Lq8/w0;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lq8/S7;->b0:Landroid/view/View;

    .line 32
    .line 33
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 34
    .line 35
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x0

    .line 39
    aget-object p1, v0, p1

    .line 40
    .line 41
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 42
    .line 43
    iput-object p1, p0, Lq8/T7;->c0:Landroid/widget/RelativeLayout;

    .line 44
    .line 45
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/4 p1, 0x2

    .line 49
    aget-object v3, v0, p1

    .line 50
    .line 51
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    iput-object v3, p0, Lq8/T7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 v3, 0x3

    .line 59
    aget-object v3, v0, v3

    .line 60
    .line 61
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    iput-object v3, p0, Lq8/T7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const/4 v3, 0x4

    .line 69
    aget-object v3, v0, v3

    .line 70
    .line 71
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 72
    .line 73
    iput-object v3, p0, Lq8/T7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    invoke-virtual {v3, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 v3, 0x5

    .line 79
    aget-object v0, v0, v3

    .line 80
    .line 81
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 82
    .line 83
    iput-object v0, p0, Lq8/T7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const v0, 0x7f0a02dc

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    new-instance p2, LU8/c;

    .line 95
    .line 96
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 97
    .line 98
    .line 99
    iput-object p2, p0, Lq8/T7;->h0:LU8/c;

    .line 100
    .line 101
    new-instance p1, LU8/b;

    .line 102
    .line 103
    invoke-direct {p1, p0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 104
    .line 105
    .line 106
    iput-object p1, p0, Lq8/T7;->i0:LU8/b;

    .line 107
    .line 108
    invoke-virtual {p0}, Lq8/T7;->x()V

    .line 109
    .line 110
    .line 111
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
    iget-wide p2, p0, Lq8/T7;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/T7;->j0:J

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
    iget-wide p2, p0, Lq8/T7;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/T7;->j0:J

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
    iget-wide p2, p0, Lq8/T7;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/T7;->j0:J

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
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/T7;->j0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x40

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/T7;->j0:J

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
    iput p1, p0, Lq8/S7;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/T7;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/T7;->j0:J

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
    iput-object p2, p0, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/T7;->j0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/T7;->j0:J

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
    const/16 v2, 0x192

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/S7;->a0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/T7;->j0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/T7;->j0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v2, 0x5f

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/S7;->Y:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/T7;->j0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/T7;->j0:J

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
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/T7;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/T7;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/S7;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/S7;->a0:Z

    .line 14
    .line 15
    const-wide/16 v6, 0xf5

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const/4 v7, 0x1

    .line 21
    const-wide/16 v17, 0x81

    .line 22
    .line 23
    const-wide/32 v10, 0x100000

    .line 24
    .line 25
    .line 26
    const-wide/16 v12, 0x91

    .line 27
    .line 28
    const-wide/16 v19, 0xa1

    .line 29
    .line 30
    const-wide/16 v14, 0x1000

    .line 31
    .line 32
    const-wide/16 v21, 0x2000

    .line 33
    .line 34
    const-wide/16 v23, 0xc1

    .line 35
    .line 36
    const/4 v8, 0x0

    .line 37
    const-wide/16 v25, 0xc5

    .line 38
    .line 39
    const/16 v16, 0x0

    .line 40
    .line 41
    const/16 v27, 0x0

    .line 42
    .line 43
    if-eqz v6, :cond_d

    .line 44
    .line 45
    and-long v28, v2, v23

    .line 46
    .line 47
    cmp-long v6, v28, v4

    .line 48
    .line 49
    if-eqz v6, :cond_3

    .line 50
    .line 51
    if-eqz v9, :cond_0

    .line 52
    .line 53
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v28

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    move-object/from16 v28, v8

    .line 59
    .line 60
    :goto_0
    if-nez v28, :cond_1

    .line 61
    .line 62
    move/from16 v29, v7

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move/from16 v29, v16

    .line 66
    .line 67
    :goto_1
    if-eqz v6, :cond_4

    .line 68
    .line 69
    if-eqz v29, :cond_2

    .line 70
    .line 71
    or-long v2, v2, v21

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_2
    or-long/2addr v2, v14

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    move-object/from16 v28, v8

    .line 77
    .line 78
    move/from16 v29, v16

    .line 79
    .line 80
    :cond_4
    :goto_2
    and-long v30, v2, v19

    .line 81
    .line 82
    cmp-long v6, v30, v4

    .line 83
    .line 84
    if-eqz v6, :cond_5

    .line 85
    .line 86
    if-eqz v9, :cond_5

    .line 87
    .line 88
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v6

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move-object v6, v8

    .line 94
    :goto_3
    and-long v30, v2, v12

    .line 95
    .line 96
    cmp-long v30, v30, v4

    .line 97
    .line 98
    if-eqz v30, :cond_6

    .line 99
    .line 100
    if-eqz v9, :cond_6

    .line 101
    .line 102
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v30

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    move-object/from16 v30, v8

    .line 108
    .line 109
    :goto_4
    and-long v31, v2, v25

    .line 110
    .line 111
    cmp-long v31, v31, v4

    .line 112
    .line 113
    if-eqz v31, :cond_a

    .line 114
    .line 115
    if-eqz v9, :cond_7

    .line 116
    .line 117
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 118
    .line 119
    .line 120
    move-result v32

    .line 121
    move-wide/from16 v41, v4

    .line 122
    .line 123
    move/from16 v4, v32

    .line 124
    .line 125
    move-wide/from16 v32, v41

    .line 126
    .line 127
    goto :goto_5

    .line 128
    :cond_7
    move-wide/from16 v32, v4

    .line 129
    .line 130
    move/from16 v4, v16

    .line 131
    .line 132
    :goto_5
    const/16 v5, 0x21

    .line 133
    .line 134
    if-ne v4, v5, :cond_8

    .line 135
    .line 136
    move v5, v7

    .line 137
    goto :goto_6

    .line 138
    :cond_8
    move/from16 v5, v16

    .line 139
    .line 140
    :goto_6
    if-eqz v31, :cond_b

    .line 141
    .line 142
    if-eqz v5, :cond_9

    .line 143
    .line 144
    const-wide/32 v34, 0x200000

    .line 145
    .line 146
    .line 147
    or-long v2, v2, v34

    .line 148
    .line 149
    goto :goto_7

    .line 150
    :cond_9
    or-long/2addr v2, v10

    .line 151
    goto :goto_7

    .line 152
    :cond_a
    move-wide/from16 v32, v4

    .line 153
    .line 154
    move/from16 v4, v16

    .line 155
    .line 156
    move v5, v4

    .line 157
    :cond_b
    :goto_7
    and-long v34, v2, v17

    .line 158
    .line 159
    cmp-long v31, v34, v32

    .line 160
    .line 161
    if-eqz v31, :cond_c

    .line 162
    .line 163
    if-eqz v9, :cond_c

    .line 164
    .line 165
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 166
    .line 167
    .line 168
    move-result v27

    .line 169
    :cond_c
    :goto_8
    move/from16 v36, v27

    .line 170
    .line 171
    goto :goto_9

    .line 172
    :cond_d
    move-wide/from16 v32, v4

    .line 173
    .line 174
    move-object v6, v8

    .line 175
    move-object/from16 v28, v6

    .line 176
    .line 177
    move-object/from16 v30, v28

    .line 178
    .line 179
    move/from16 v4, v16

    .line 180
    .line 181
    move v5, v4

    .line 182
    move/from16 v29, v5

    .line 183
    .line 184
    goto :goto_8

    .line 185
    :goto_9
    and-long/2addr v10, v2

    .line 186
    cmp-long v10, v10, v32

    .line 187
    .line 188
    if-eqz v10, :cond_f

    .line 189
    .line 190
    if-eqz v9, :cond_e

    .line 191
    .line 192
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 193
    .line 194
    .line 195
    move-result v4

    .line 196
    :cond_e
    const/4 v10, 0x6

    .line 197
    if-ne v4, v10, :cond_f

    .line 198
    .line 199
    move v10, v7

    .line 200
    goto :goto_a

    .line 201
    :cond_f
    move/from16 v10, v16

    .line 202
    .line 203
    :goto_a
    and-long v34, v2, v25

    .line 204
    .line 205
    cmp-long v11, v34, v32

    .line 206
    .line 207
    const-wide/32 v34, 0x10000

    .line 208
    .line 209
    .line 210
    if-eqz v11, :cond_12

    .line 211
    .line 212
    if-eqz v5, :cond_10

    .line 213
    .line 214
    move v10, v7

    .line 215
    :cond_10
    if-eqz v11, :cond_13

    .line 216
    .line 217
    if-eqz v10, :cond_11

    .line 218
    .line 219
    const-wide/32 v37, 0x20000

    .line 220
    .line 221
    .line 222
    or-long v2, v2, v37

    .line 223
    .line 224
    goto :goto_b

    .line 225
    :cond_11
    or-long v2, v2, v34

    .line 226
    .line 227
    goto :goto_b

    .line 228
    :cond_12
    move/from16 v10, v16

    .line 229
    .line 230
    :cond_13
    :goto_b
    and-long v34, v2, v34

    .line 231
    .line 232
    cmp-long v5, v34, v32

    .line 233
    .line 234
    if-eqz v5, :cond_15

    .line 235
    .line 236
    if-eqz v9, :cond_14

    .line 237
    .line 238
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    :cond_14
    const/16 v5, 0x1e

    .line 243
    .line 244
    if-ne v4, v5, :cond_15

    .line 245
    .line 246
    move v5, v7

    .line 247
    goto :goto_c

    .line 248
    :cond_15
    move/from16 v5, v16

    .line 249
    .line 250
    :goto_c
    and-long v34, v2, v25

    .line 251
    .line 252
    cmp-long v11, v34, v32

    .line 253
    .line 254
    const-wide/16 v34, 0x400

    .line 255
    .line 256
    if-eqz v11, :cond_18

    .line 257
    .line 258
    if-eqz v10, :cond_16

    .line 259
    .line 260
    move v5, v7

    .line 261
    :cond_16
    if-eqz v11, :cond_19

    .line 262
    .line 263
    if-eqz v5, :cond_17

    .line 264
    .line 265
    const-wide/16 v10, 0x800

    .line 266
    .line 267
    or-long/2addr v2, v10

    .line 268
    goto :goto_d

    .line 269
    :cond_17
    or-long v2, v2, v34

    .line 270
    .line 271
    goto :goto_d

    .line 272
    :cond_18
    move/from16 v5, v16

    .line 273
    .line 274
    :cond_19
    :goto_d
    and-long v10, v2, v34

    .line 275
    .line 276
    cmp-long v10, v10, v32

    .line 277
    .line 278
    const-wide/16 v37, 0x200

    .line 279
    .line 280
    if-eqz v10, :cond_1b

    .line 281
    .line 282
    xor-int/lit8 v11, v0, 0x1

    .line 283
    .line 284
    if-eqz v10, :cond_1c

    .line 285
    .line 286
    if-nez v0, :cond_1a

    .line 287
    .line 288
    or-long v2, v2, v37

    .line 289
    .line 290
    goto :goto_e

    .line 291
    :cond_1a
    const-wide/16 v39, 0x100

    .line 292
    .line 293
    or-long v2, v2, v39

    .line 294
    .line 295
    goto :goto_e

    .line 296
    :cond_1b
    move/from16 v11, v16

    .line 297
    .line 298
    :cond_1c
    :goto_e
    and-long v37, v2, v37

    .line 299
    .line 300
    cmp-long v0, v37, v32

    .line 301
    .line 302
    if-eqz v0, :cond_1e

    .line 303
    .line 304
    if-eqz v9, :cond_1d

    .line 305
    .line 306
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    :cond_1d
    const/16 v0, 0x9

    .line 311
    .line 312
    if-ne v4, v0, :cond_1e

    .line 313
    .line 314
    move v0, v7

    .line 315
    goto :goto_f

    .line 316
    :cond_1e
    move/from16 v0, v16

    .line 317
    .line 318
    :goto_f
    and-long v34, v2, v34

    .line 319
    .line 320
    cmp-long v4, v34, v32

    .line 321
    .line 322
    if-eqz v4, :cond_1f

    .line 323
    .line 324
    if-eqz v11, :cond_1f

    .line 325
    .line 326
    goto :goto_10

    .line 327
    :cond_1f
    move/from16 v0, v16

    .line 328
    .line 329
    :goto_10
    and-long v10, v2, v25

    .line 330
    .line 331
    cmp-long v4, v10, v32

    .line 332
    .line 333
    const-wide/32 v10, 0x40000

    .line 334
    .line 335
    .line 336
    if-eqz v4, :cond_22

    .line 337
    .line 338
    if-eqz v5, :cond_20

    .line 339
    .line 340
    move v0, v7

    .line 341
    :cond_20
    if-eqz v4, :cond_23

    .line 342
    .line 343
    if-eqz v0, :cond_21

    .line 344
    .line 345
    const-wide/32 v4, 0x80000

    .line 346
    .line 347
    .line 348
    or-long/2addr v2, v4

    .line 349
    goto :goto_11

    .line 350
    :cond_21
    or-long/2addr v2, v10

    .line 351
    goto :goto_11

    .line 352
    :cond_22
    move/from16 v0, v16

    .line 353
    .line 354
    :cond_23
    :goto_11
    and-long v4, v2, v10

    .line 355
    .line 356
    cmp-long v4, v4, v32

    .line 357
    .line 358
    if-eqz v4, :cond_27

    .line 359
    .line 360
    if-eqz v9, :cond_24

    .line 361
    .line 362
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v28

    .line 366
    :cond_24
    if-nez v28, :cond_25

    .line 367
    .line 368
    move/from16 v29, v7

    .line 369
    .line 370
    goto :goto_12

    .line 371
    :cond_25
    move/from16 v29, v16

    .line 372
    .line 373
    :goto_12
    and-long v4, v2, v23

    .line 374
    .line 375
    cmp-long v4, v4, v32

    .line 376
    .line 377
    if-eqz v4, :cond_27

    .line 378
    .line 379
    if-eqz v29, :cond_26

    .line 380
    .line 381
    or-long v2, v2, v21

    .line 382
    .line 383
    goto :goto_13

    .line 384
    :cond_26
    or-long/2addr v2, v14

    .line 385
    :cond_27
    :goto_13
    and-long v4, v2, v25

    .line 386
    .line 387
    cmp-long v4, v4, v32

    .line 388
    .line 389
    if-eqz v4, :cond_2b

    .line 390
    .line 391
    if-eqz v0, :cond_28

    .line 392
    .line 393
    goto :goto_14

    .line 394
    :cond_28
    move/from16 v7, v29

    .line 395
    .line 396
    :goto_14
    if-eqz v4, :cond_2a

    .line 397
    .line 398
    if-eqz v7, :cond_29

    .line 399
    .line 400
    const-wide/32 v4, 0x8000

    .line 401
    .line 402
    .line 403
    :goto_15
    or-long/2addr v2, v4

    .line 404
    goto :goto_16

    .line 405
    :cond_29
    const-wide/16 v4, 0x4000

    .line 406
    .line 407
    goto :goto_15

    .line 408
    :cond_2a
    :goto_16
    if-eqz v7, :cond_2b

    .line 409
    .line 410
    const/16 v16, 0x8

    .line 411
    .line 412
    :cond_2b
    move/from16 v0, v16

    .line 413
    .line 414
    and-long v4, v2, v23

    .line 415
    .line 416
    cmp-long v4, v4, v32

    .line 417
    .line 418
    if-eqz v4, :cond_2d

    .line 419
    .line 420
    if-eqz v29, :cond_2c

    .line 421
    .line 422
    const-string v28, ""

    .line 423
    .line 424
    :cond_2c
    invoke-static/range {v28 .. v28}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 425
    .line 426
    .line 427
    move-result-object v8

    .line 428
    :cond_2d
    move-object v5, v8

    .line 429
    and-long v7, v2, v12

    .line 430
    .line 431
    cmp-long v7, v7, v32

    .line 432
    .line 433
    if-eqz v7, :cond_2e

    .line 434
    .line 435
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 436
    .line 437
    check-cast v7, Lq8/w0;

    .line 438
    .line 439
    iget-object v8, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 440
    .line 441
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 442
    .line 443
    sget-object v11, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 444
    .line 445
    const/4 v13, 0x0

    .line 446
    const/4 v14, 0x0

    .line 447
    const/4 v10, 0x0

    .line 448
    const/4 v12, 0x0

    .line 449
    const/4 v15, 0x0

    .line 450
    const/16 v16, 0x0

    .line 451
    .line 452
    move-wide/from16 v21, v2

    .line 453
    .line 454
    move-object v2, v6

    .line 455
    move-object v6, v7

    .line 456
    move-object v7, v8

    .line 457
    move-object/from16 v8, v30

    .line 458
    .line 459
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 460
    .line 461
    .line 462
    goto :goto_17

    .line 463
    :cond_2e
    move-wide/from16 v21, v2

    .line 464
    .line 465
    move-object v2, v6

    .line 466
    :goto_17
    and-long v6, v21, v17

    .line 467
    .line 468
    cmp-long v3, v6, v32

    .line 469
    .line 470
    if-eqz v3, :cond_2f

    .line 471
    .line 472
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 473
    .line 474
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 475
    .line 476
    .line 477
    move-result-object v3

    .line 478
    iget-object v6, v1, Lq8/S7;->b0:Landroid/view/View;

    .line 479
    .line 480
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 481
    .line 482
    move/from16 v7, v36

    .line 483
    .line 484
    invoke-interface {v3, v6, v7, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 485
    .line 486
    .line 487
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 488
    .line 489
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    iget-object v6, v1, Lq8/T7;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 494
    .line 495
    invoke-virtual {v3, v6, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 496
    .line 497
    .line 498
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 499
    .line 500
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 505
    .line 506
    check-cast v6, Lq8/w0;

    .line 507
    .line 508
    iget-object v6, v1, Lq8/T7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 509
    .line 510
    invoke-virtual {v3, v6, v9}, Lq8/W2;->J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 511
    .line 512
    .line 513
    :cond_2f
    const-wide/16 v6, 0x80

    .line 514
    .line 515
    and-long v6, v21, v6

    .line 516
    .line 517
    cmp-long v3, v6, v32

    .line 518
    .line 519
    if-eqz v3, :cond_30

    .line 520
    .line 521
    iget-object v3, v1, Lq8/T7;->c0:Landroid/widget/RelativeLayout;

    .line 522
    .line 523
    iget-object v6, v1, Lq8/T7;->i0:LU8/b;

    .line 524
    .line 525
    invoke-virtual {v3, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 526
    .line 527
    .line 528
    iget-object v3, v1, Lq8/T7;->c0:Landroid/widget/RelativeLayout;

    .line 529
    .line 530
    iget-object v6, v1, Lq8/T7;->h0:LU8/c;

    .line 531
    .line 532
    invoke-virtual {v3, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 533
    .line 534
    .line 535
    :cond_30
    and-long v6, v21, v19

    .line 536
    .line 537
    cmp-long v3, v6, v32

    .line 538
    .line 539
    if-eqz v3, :cond_31

    .line 540
    .line 541
    iget-object v3, v1, Lq8/T7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 542
    .line 543
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 544
    .line 545
    .line 546
    :cond_31
    if-eqz v4, :cond_32

    .line 547
    .line 548
    iget-object v2, v1, Lq8/T7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 549
    .line 550
    invoke-static {v2, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 551
    .line 552
    .line 553
    :cond_32
    and-long v2, v21, v25

    .line 554
    .line 555
    cmp-long v2, v2, v32

    .line 556
    .line 557
    if-eqz v2, :cond_33

    .line 558
    .line 559
    iget-object v1, v1, Lq8/T7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 560
    .line 561
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 562
    .line 563
    .line 564
    :cond_33
    return-void

    .line 565
    :catchall_0
    move-exception v0

    .line 566
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 567
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/T7;->j0:J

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
    iput-wide v0, p0, Lq8/T7;->j0:J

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

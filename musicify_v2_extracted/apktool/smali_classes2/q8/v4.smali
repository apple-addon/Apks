.class public final Lq8/v4;
.super Lq8/I2;
.source "MusicApp"


# static fields
.field public static final d0:Landroid/util/SparseIntArray;


# instance fields
.field public c0:J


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
    sput-object v0, Lq8/v4;->d0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0094

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0264

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0692

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a02a2

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x6

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a0725

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x7

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x13e

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    const/16 v0, 0x1bd

    .line 10
    .line 11
    if-ne v0, p1, :cond_1

    .line 12
    .line 13
    check-cast p2, Ljava/lang/Integer;

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/16 v0, 0x114

    .line 17
    .line 18
    if-ne v0, p1, :cond_2

    .line 19
    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    iput-object p2, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/v4;->c0:J

    .line 26
    .line 27
    const-wide/16 v2, 0x4

    .line 28
    .line 29
    or-long/2addr p1, v2

    .line 30
    iput-wide p1, p0, Lq8/v4;->c0:J

    .line 31
    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1

    .line 43
    :cond_2
    const/16 v0, 0x13d

    .line 44
    .line 45
    if-ne v0, p1, :cond_3

    .line 46
    .line 47
    check-cast p2, Ljava/lang/String;

    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/16 v0, 0x3e

    .line 51
    .line 52
    if-ne v0, p1, :cond_4

    .line 53
    .line 54
    check-cast p2, Ljava/lang/String;

    .line 55
    .line 56
    iput-object p2, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 57
    .line 58
    monitor-enter p0

    .line 59
    :try_start_2
    iget-wide p1, p0, Lq8/v4;->c0:J

    .line 60
    .line 61
    const-wide/16 v2, 0x10

    .line 62
    .line 63
    or-long/2addr p1, v2

    .line 64
    iput-wide p1, p0, Lq8/v4;->c0:J

    .line 65
    .line 66
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 67
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :catchall_1
    move-exception p1

    .line 75
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 76
    throw p1

    .line 77
    :cond_4
    const/4 p0, 0x0

    .line 78
    return p0
.end method

.method public final l()V
    .locals 13

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/v4;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/v4;->c0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 14
    .line 15
    check-cast v5, Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v6, 0x30

    .line 18
    .line 19
    and-long v8, v0, v6

    .line 20
    .line 21
    cmp-long v8, v8, v2

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    if-eqz v8, :cond_3

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    const/4 v10, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v10, v9

    .line 31
    :goto_0
    if-eqz v8, :cond_2

    .line 32
    .line 33
    if-eqz v10, :cond_1

    .line 34
    .line 35
    const-wide/16 v11, 0x80

    .line 36
    .line 37
    :goto_1
    or-long/2addr v0, v11

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    const-wide/16 v11, 0x40

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    :goto_2
    if-eqz v10, :cond_3

    .line 43
    .line 44
    const/16 v9, 0x8

    .line 45
    .line 46
    :cond_3
    and-long/2addr v6, v0

    .line 47
    cmp-long v6, v6, v2

    .line 48
    .line 49
    if-eqz v6, :cond_4

    .line 50
    .line 51
    iget-object v6, p0, Lq8/I2;->Z:Landroid/view/View;

    .line 52
    .line 53
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 54
    .line 55
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    iget-object v6, p0, Lq8/I2;->Z:Landroid/view/View;

    .line 59
    .line 60
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 61
    .line 62
    invoke-static {v6, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    :cond_4
    const-wide/16 v5, 0x24

    .line 66
    .line 67
    and-long/2addr v0, v5

    .line 68
    cmp-long v0, v0, v2

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    iget-object v0, p0, Lq8/I2;->X:Landroid/view/View;

    .line 73
    .line 74
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 75
    .line 76
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 77
    .line 78
    .line 79
    :cond_5
    iget-object p0, p0, Lq8/I2;->a0:Ljava/lang/Object;

    .line 80
    .line 81
    check-cast p0, Landroidx/databinding/p;

    .line 82
    .line 83
    iget-object p0, p0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 84
    .line 85
    if-eqz p0, :cond_6

    .line 86
    .line 87
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 88
    .line 89
    .line 90
    :cond_6
    return-void

    .line 91
    :catchall_0
    move-exception v0

    .line 92
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 93
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/v4;->c0:J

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
    iput-wide v0, p0, Lq8/v4;->c0:J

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

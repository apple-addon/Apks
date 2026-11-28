.class public final Lq8/F1;
.super Lq8/E1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final f0:Landroid/util/SparseIntArray;


# instance fields
.field public final c0:LU8/b;

.field public final d0:LU8/c;

.field public e0:J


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
    sput-object v0, Lq8/F1;->f0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 7

    .line 1
    sget-object v0, Lq8/F1;->f0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x2

    .line 10
    aget-object v3, v0, v1

    .line 11
    .line 12
    check-cast v3, Landroid/view/View;

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    aget-object v5, v0, v4

    .line 16
    .line 17
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v3, v5}, Lq8/E1;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v5, -0x1

    .line 23
    .line 24
    iput-wide v5, p0, Lq8/F1;->e0:J

    .line 25
    .line 26
    iget-object p1, p0, Lq8/E1;->X:Landroid/view/View;

    .line 27
    .line 28
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    aget-object p1, v0, p1

    .line 35
    .line 36
    check-cast p1, Landroid/widget/FrameLayout;

    .line 37
    .line 38
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    const p1, 0x7f0a02dc

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    new-instance p1, LU8/b;

    .line 48
    .line 49
    invoke-direct {p1, p0, v4}, LU8/b;-><init>(LU8/b$a;I)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lq8/F1;->c0:LU8/b;

    .line 53
    .line 54
    new-instance p1, LU8/c;

    .line 55
    .line 56
    invoke-direct {p1, p0, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lq8/F1;->d0:LU8/c;

    .line 60
    .line 61
    invoke-virtual {p0}, Lq8/F1;->x()V

    .line 62
    .line 63
    .line 64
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
    iget-wide p2, p0, Lq8/F1;->e0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/F1;->e0:J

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
    iget-wide p2, p0, Lq8/F1;->e0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/F1;->e0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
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
    const/16 v1, 0x5f

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/E1;->Y:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/F1;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/F1;->e0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0xdb

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    return v0

    .line 39
    :cond_1
    const/16 v1, 0x150

    .line 40
    .line 41
    if-ne v1, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/Integer;

    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    iput p1, p0, Lq8/E1;->Z:I

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/F1;->e0:J

    .line 53
    .line 54
    const-wide/16 v2, 0x8

    .line 55
    .line 56
    or-long/2addr p1, v2

    .line 57
    iput-wide p1, p0, Lq8/F1;->e0:J

    .line 58
    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 64
    .line 65
    .line 66
    return v0

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 69
    throw p1

    .line 70
    :cond_2
    const/4 v1, 0x0

    .line 71
    const/16 v2, 0x5c

    .line 72
    .line 73
    if-ne v2, p1, :cond_3

    .line 74
    .line 75
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 76
    .line 77
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 78
    .line 79
    .line 80
    iput-object p2, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/F1;->e0:J

    .line 84
    .line 85
    const-wide/16 v3, 0x1

    .line 86
    .line 87
    or-long/2addr p1, v3

    .line 88
    iput-wide p1, p0, Lq8/F1;->e0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v0

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 100
    throw p1

    .line 101
    :cond_3
    return v1
.end method

.method public final l()V
    .locals 8

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/F1;->e0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/F1;->e0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/E1;->b0:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast v4, Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v5, 0x31

    .line 14
    .line 15
    and-long/2addr v5, v0

    .line 16
    cmp-long v5, v5, v2

    .line 17
    .line 18
    if-eqz v5, :cond_0

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v4, 0x0

    .line 28
    :goto_0
    const-wide/16 v6, 0x20

    .line 29
    .line 30
    and-long/2addr v0, v6

    .line 31
    cmp-long v0, v0, v2

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lq8/E1;->X:Landroid/view/View;

    .line 36
    .line 37
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    iget-object v1, p0, Lq8/F1;->c0:LU8/b;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lq8/E1;->X:Landroid/view/View;

    .line 45
    .line 46
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    iget-object v1, p0, Lq8/F1;->d0:LU8/c;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    if-eqz v5, :cond_2

    .line 54
    .line 55
    iget-object p0, p0, Lq8/E1;->X:Landroid/view/View;

    .line 56
    .line 57
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    invoke-static {p0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void

    .line 63
    :catchall_0
    move-exception v0

    .line 64
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/F1;->e0:J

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
    iput-wide v0, p0, Lq8/F1;->e0:J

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

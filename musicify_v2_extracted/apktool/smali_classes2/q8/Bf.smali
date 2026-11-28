.class public final Lq8/Bf;
.super Lq8/b0;
.source "MusicApp"


# static fields
.field public static final b0:Landroid/util/SparseIntArray;


# instance fields
.field public final Z:Landroid/widget/LinearLayout;

.field public a0:J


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
    sput-object v0, Lq8/Bf;->b0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0af3

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0749

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a01e5

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a0953

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x6

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a00d4

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x7

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 41
    .line 42
    .line 43
    const v1, 0x7f0a0171

    .line 44
    .line 45
    .line 46
    const/16 v2, 0x8

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 49
    .line 50
    .line 51
    const v1, 0x7f0a0645

    .line 52
    .line 53
    .line 54
    const/16 v2, 0x9

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 57
    .line 58
    .line 59
    const v1, 0x7f0a0646

    .line 60
    .line 61
    .line 62
    const/16 v2, 0xa

    .line 63
    .line 64
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/Bf;->b0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 14
    .line 15
    const/4 v3, 0x7

    .line 16
    aget-object v3, v0, v3

    .line 17
    .line 18
    check-cast v3, Landroid/widget/FrameLayout;

    .line 19
    .line 20
    const/16 v3, 0x8

    .line 21
    .line 22
    aget-object v3, v0, v3

    .line 23
    .line 24
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 25
    .line 26
    const/4 v3, 0x5

    .line 27
    aget-object v3, v0, v3

    .line 28
    .line 29
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/16 v3, 0x9

    .line 32
    .line 33
    aget-object v3, v0, v3

    .line 34
    .line 35
    check-cast v3, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 36
    .line 37
    const/16 v3, 0xa

    .line 38
    .line 39
    aget-object v3, v0, v3

    .line 40
    .line 41
    check-cast v3, Landroidx/appcompat/widget/SwitchCompat;

    .line 42
    .line 43
    const/4 v3, 0x1

    .line 44
    aget-object v3, v0, v3

    .line 45
    .line 46
    check-cast v3, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 47
    .line 48
    const/4 v4, 0x4

    .line 49
    aget-object v4, v0, v4

    .line 50
    .line 51
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const/4 v4, 0x6

    .line 54
    aget-object v4, v0, v4

    .line 55
    .line 56
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/4 v4, 0x3

    .line 59
    aget-object v4, v0, v4

    .line 60
    .line 61
    check-cast v4, Landroidx/appcompat/widget/Toolbar;

    .line 62
    .line 63
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/b0;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 64
    .line 65
    .line 66
    const-wide/16 v3, -0x1

    .line 67
    .line 68
    iput-wide v3, p0, Lq8/Bf;->a0:J

    .line 69
    .line 70
    iget-object p1, p0, Lq8/b0;->X:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 73
    .line 74
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p1, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 80
    .line 81
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/4 p1, 0x2

    .line 85
    aget-object p1, v0, p1

    .line 86
    .line 87
    check-cast p1, Landroid/widget/LinearLayout;

    .line 88
    .line 89
    iput-object p1, p0, Lq8/Bf;->Z:Landroid/widget/LinearLayout;

    .line 90
    .line 91
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const p1, 0x7f0a02dc

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lq8/Bf;->x()V

    .line 101
    .line 102
    .line 103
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
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l()V
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Bf;->a0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/Bf;->a0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const-wide/16 v4, 0x1

    .line 10
    .line 11
    and-long/2addr v0, v4

    .line 12
    cmp-long v0, v0, v2

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v2, 0x7f07013a

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-static {v0, v1}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v0, v1}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lq8/Bf;->Z:Landroid/widget/LinearLayout;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    invoke-static {v0, v1}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 60
    .line 61
    .line 62
    iget-object p0, p0, Lq8/Bf;->Z:Landroid/widget/LinearLayout;

    .line 63
    .line 64
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-static {p0, v0}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 73
    .line 74
    .line 75
    :cond_0
    return-void

    .line 76
    :catchall_0
    move-exception v0

    .line 77
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 78
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Bf;->a0:J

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
    const-wide/16 v0, 0x1

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Bf;->a0:J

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

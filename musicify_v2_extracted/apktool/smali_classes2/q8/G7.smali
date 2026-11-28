.class public final Lq8/G7;
.super Lq8/F7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final g0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:LU8/b;

.field public final m0:LU8/c;

.field public n0:J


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
    sput-object v0, Lq8/G7;->o0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a06ef

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/G7;->o0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xa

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
    const/4 v1, 0x4

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Landroid/view/View;

    .line 15
    .line 16
    const/16 v1, 0x9

    .line 17
    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    check-cast v1, Landroid/widget/LinearLayout;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    aget-object v3, v0, v1

    .line 24
    .line 25
    move-object v7, v3

    .line 26
    check-cast v7, Landroid/widget/ImageView;

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    aget-object v3, v0, v3

    .line 30
    .line 31
    move-object v8, v3

    .line 32
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    const/4 v10, 0x1

    .line 35
    aget-object v3, v0, v10

    .line 36
    .line 37
    move-object v9, v3

    .line 38
    check-cast v9, Landroid/view/View;

    .line 39
    .line 40
    move-object v3, p0

    .line 41
    move-object v4, p1

    .line 42
    move-object v5, p2

    .line 43
    invoke-direct/range {v3 .. v9}, Lq8/F7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;)V

    .line 44
    .line 45
    .line 46
    const-wide/16 p0, -0x1

    .line 47
    .line 48
    iput-wide p0, v3, Lq8/G7;->n0:J

    .line 49
    .line 50
    const-class p0, Lq8/w0;

    .line 51
    .line 52
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, v3, Lq8/F7;->X:Landroid/view/View;

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v3, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v3, Lq8/F7;->f0:Landroid/view/View;

    .line 66
    .line 67
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 68
    .line 69
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    aget-object p0, v0, p0

    .line 74
    .line 75
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 76
    .line 77
    iput-object p0, v3, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/4 p0, 0x5

    .line 83
    aget-object p0, v0, p0

    .line 84
    .line 85
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    iput-object p0, v3, Lq8/G7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x6

    .line 93
    aget-object p0, v0, p0

    .line 94
    .line 95
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 96
    .line 97
    iput-object p0, v3, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    const/4 p0, 0x7

    .line 103
    aget-object p0, v0, p0

    .line 104
    .line 105
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 106
    .line 107
    iput-object p0, v3, Lq8/G7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    const/16 p0, 0x8

    .line 113
    .line 114
    aget-object p0, v0, p0

    .line 115
    .line 116
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 117
    .line 118
    iput-object p0, v3, Lq8/G7;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object p0, v3, Lq8/F7;->e0:Landroid/view/View;

    .line 124
    .line 125
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    const p0, 0x7f0a02dc

    .line 129
    .line 130
    .line 131
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    new-instance p0, LU8/b;

    .line 135
    .line 136
    invoke-direct {p0, v3, v10}, LU8/b;-><init>(LU8/b$a;I)V

    .line 137
    .line 138
    .line 139
    iput-object p0, v3, Lq8/G7;->l0:LU8/b;

    .line 140
    .line 141
    new-instance p0, LU8/c;

    .line 142
    .line 143
    invoke-direct {p0, v3, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 144
    .line 145
    .line 146
    iput-object p0, v3, Lq8/G7;->m0:LU8/c;

    .line 147
    .line 148
    invoke-virtual {v3}, Lq8/G7;->x()V

    .line 149
    .line 150
    .line 151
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
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/G7;->n0:J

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
    const/16 p3, 0x10f

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/G7;->n0:J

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
    const/16 p3, 0xbe

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x40

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/G7;->n0:J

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
    const/16 p3, 0xbf

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x80

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/G7;->n0:J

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
    const/16 p3, 0x1b9

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x100

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/G7;->n0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    const/16 p3, 0x89

    .line 91
    .line 92
    if-ne p2, p3, :cond_6

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_5
    iget-wide p2, p0, Lq8/G7;->n0:J

    .line 96
    .line 97
    const-wide/16 v0, 0x200

    .line 98
    .line 99
    or-long/2addr p2, v0

    .line 100
    iput-wide p2, p0, Lq8/G7;->n0:J

    .line 101
    .line 102
    monitor-exit p0

    .line 103
    return p1

    .line 104
    :catchall_5
    move-exception p1

    .line 105
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 106
    throw p1

    .line 107
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 108
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/F7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/F7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput-object p2, p0, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/G7;->n0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/G7;->n0:J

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
    iput p1, p0, Lq8/F7;->b0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/G7;->n0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/G7;->n0:J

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
    const/16 v2, 0x108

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
    iput-boolean p1, p0, Lq8/F7;->c0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/G7;->n0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/G7;->n0:J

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
    return v1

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
    iput-object p2, p0, Lq8/F7;->a0:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/G7;->n0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/G7;->n0:J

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
    return v1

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
    const/16 v2, 0xaf

    .line 123
    .line 124
    if-ne v2, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Lq8/F7;->d0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/G7;->n0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/G7;->n0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v1

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    return v0
.end method

.method public final l()V
    .locals 47

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/G7;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/G7;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/F7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v0, v1, Lq8/F7;->b0:I

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/F7;->c0:Z

    .line 16
    .line 17
    iget v7, v1, Lq8/F7;->d0:I

    .line 18
    .line 19
    const-wide/16 v10, 0x7c5

    .line 20
    .line 21
    and-long/2addr v10, v2

    .line 22
    cmp-long v8, v10, v4

    .line 23
    .line 24
    const-wide/16 v17, 0x4c1

    .line 25
    .line 26
    const-wide/16 v19, 0x701

    .line 27
    .line 28
    const-wide/16 v12, 0x401

    .line 29
    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    if-eqz v8, :cond_d

    .line 33
    .line 34
    and-long v21, v2, v12

    .line 35
    .line 36
    cmp-long v8, v21, v4

    .line 37
    .line 38
    move-wide/from16 v21, v4

    .line 39
    .line 40
    if-eqz v8, :cond_9

    .line 41
    .line 42
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    invoke-static {v4, v9}, Lq8/H7;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I

    .line 49
    .line 50
    .line 51
    move-result v4

    .line 52
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v5

    .line 58
    instance-of v10, v9, Lcom/apple/android/music/model/Playlist;

    .line 59
    .line 60
    if-eqz v10, :cond_0

    .line 61
    .line 62
    move-object/from16 v23, v9

    .line 63
    .line 64
    check-cast v23, Lcom/apple/android/music/model/Playlist;

    .line 65
    .line 66
    invoke-virtual/range {v23 .. v23}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLastModifiedDate()Ljava/util/Date;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    invoke-static {v5, v11}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    const/4 v5, 0x0

    .line 76
    :goto_0
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 77
    .line 78
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-static {v11, v9}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v11

    .line 86
    move-wide/from16 v25, v12

    .line 87
    .line 88
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    if-eqz v10, :cond_1

    .line 95
    .line 96
    move-object v10, v9

    .line 97
    check-cast v10, Lcom/apple/android/music/model/Playlist;

    .line 98
    .line 99
    invoke-virtual {v10}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLastModifiedDate()Ljava/util/Date;

    .line 100
    .line 101
    .line 102
    move-result-object v10

    .line 103
    invoke-static {v12, v10}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    goto :goto_1

    .line 108
    :cond_1
    const/4 v10, 0x0

    .line 109
    :goto_1
    if-eqz v10, :cond_2

    .line 110
    .line 111
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    if-nez v10, :cond_2

    .line 116
    .line 117
    move/from16 v10, v16

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_2
    const/16 v10, 0x8

    .line 121
    .line 122
    :goto_2
    if-eqz v9, :cond_3

    .line 123
    .line 124
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 125
    .line 126
    .line 127
    move-result v12

    .line 128
    goto :goto_3

    .line 129
    :cond_3
    const/4 v12, 0x0

    .line 130
    :goto_3
    if-nez v5, :cond_4

    .line 131
    .line 132
    const/4 v13, 0x1

    .line 133
    goto :goto_4

    .line 134
    :cond_4
    move/from16 v13, v16

    .line 135
    .line 136
    :goto_4
    if-nez v11, :cond_5

    .line 137
    .line 138
    const/16 v23, 0x1

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_5
    move/from16 v23, v16

    .line 142
    .line 143
    :goto_5
    if-eqz v8, :cond_7

    .line 144
    .line 145
    if-eqz v13, :cond_6

    .line 146
    .line 147
    const-wide/16 v27, 0x1000

    .line 148
    .line 149
    :goto_6
    or-long v2, v2, v27

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_6
    const-wide/16 v27, 0x800

    .line 153
    .line 154
    goto :goto_6

    .line 155
    :cond_7
    :goto_7
    and-long v27, v2, v25

    .line 156
    .line 157
    cmp-long v8, v27, v21

    .line 158
    .line 159
    if-eqz v8, :cond_a

    .line 160
    .line 161
    if-eqz v23, :cond_8

    .line 162
    .line 163
    const-wide/32 v27, 0x400000

    .line 164
    .line 165
    .line 166
    :goto_8
    or-long v2, v2, v27

    .line 167
    .line 168
    goto :goto_9

    .line 169
    :cond_8
    const-wide/32 v27, 0x200000

    .line 170
    .line 171
    .line 172
    goto :goto_8

    .line 173
    :cond_9
    move-wide/from16 v25, v12

    .line 174
    .line 175
    move/from16 v4, v16

    .line 176
    .line 177
    move v10, v4

    .line 178
    move v13, v10

    .line 179
    move/from16 v23, v13

    .line 180
    .line 181
    const/4 v5, 0x0

    .line 182
    const/4 v11, 0x0

    .line 183
    const/4 v12, 0x0

    .line 184
    :cond_a
    :goto_9
    and-long v27, v2, v19

    .line 185
    .line 186
    cmp-long v8, v27, v21

    .line 187
    .line 188
    if-eqz v8, :cond_b

    .line 189
    .line 190
    if-eqz v9, :cond_b

    .line 191
    .line 192
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v27

    .line 200
    goto :goto_a

    .line 201
    :cond_b
    move/from16 v8, v16

    .line 202
    .line 203
    const/16 v27, 0x0

    .line 204
    .line 205
    :goto_a
    and-long v28, v2, v17

    .line 206
    .line 207
    cmp-long v28, v28, v21

    .line 208
    .line 209
    if-eqz v28, :cond_c

    .line 210
    .line 211
    if-eqz v9, :cond_c

    .line 212
    .line 213
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v28

    .line 217
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v29

    .line 221
    move-object/from16 v30, v27

    .line 222
    .line 223
    goto :goto_b

    .line 224
    :cond_c
    move-object/from16 v30, v27

    .line 225
    .line 226
    const/16 v28, 0x0

    .line 227
    .line 228
    const/16 v29, 0x0

    .line 229
    .line 230
    goto :goto_b

    .line 231
    :cond_d
    move-wide/from16 v21, v4

    .line 232
    .line 233
    move-wide/from16 v25, v12

    .line 234
    .line 235
    move/from16 v4, v16

    .line 236
    .line 237
    move v8, v4

    .line 238
    move v10, v8

    .line 239
    move v13, v10

    .line 240
    move/from16 v23, v13

    .line 241
    .line 242
    const/4 v5, 0x0

    .line 243
    const/4 v11, 0x0

    .line 244
    const/4 v12, 0x0

    .line 245
    const/16 v28, 0x0

    .line 246
    .line 247
    const/16 v29, 0x0

    .line 248
    .line 249
    const/16 v30, 0x0

    .line 250
    .line 251
    :goto_b
    const-wide/16 v31, 0x412

    .line 252
    .line 253
    and-long v33, v2, v31

    .line 254
    .line 255
    cmp-long v27, v33, v21

    .line 256
    .line 257
    const-wide/16 v33, 0x402

    .line 258
    .line 259
    if-eqz v27, :cond_16

    .line 260
    .line 261
    and-long v35, v2, v33

    .line 262
    .line 263
    cmp-long v27, v35, v21

    .line 264
    .line 265
    if-eqz v27, :cond_11

    .line 266
    .line 267
    if-nez v0, :cond_e

    .line 268
    .line 269
    const/16 v35, 0x1

    .line 270
    .line 271
    goto :goto_c

    .line 272
    :cond_e
    move/from16 v35, v16

    .line 273
    .line 274
    :goto_c
    if-eqz v27, :cond_10

    .line 275
    .line 276
    if-eqz v35, :cond_f

    .line 277
    .line 278
    const-wide/16 v36, 0x4000

    .line 279
    .line 280
    :goto_d
    or-long v2, v2, v36

    .line 281
    .line 282
    goto :goto_e

    .line 283
    :cond_f
    const-wide/16 v36, 0x2000

    .line 284
    .line 285
    goto :goto_d

    .line 286
    :cond_10
    :goto_e
    if-eqz v35, :cond_11

    .line 287
    .line 288
    iget-object v14, v1, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 289
    .line 290
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 291
    .line 292
    .line 293
    move-result-object v14

    .line 294
    const v15, 0x7f0705a2

    .line 295
    .line 296
    .line 297
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 298
    .line 299
    .line 300
    move-result v14

    .line 301
    goto :goto_f

    .line 302
    :cond_11
    const/4 v14, 0x0

    .line 303
    :goto_f
    if-ne v0, v7, :cond_12

    .line 304
    .line 305
    const/4 v7, 0x1

    .line 306
    goto :goto_10

    .line 307
    :cond_12
    move/from16 v7, v16

    .line 308
    .line 309
    :goto_10
    and-long v36, v2, v31

    .line 310
    .line 311
    cmp-long v15, v36, v21

    .line 312
    .line 313
    if-eqz v15, :cond_14

    .line 314
    .line 315
    if-eqz v7, :cond_13

    .line 316
    .line 317
    const-wide/32 v36, 0x10000

    .line 318
    .line 319
    .line 320
    :goto_11
    or-long v2, v2, v36

    .line 321
    .line 322
    goto :goto_12

    .line 323
    :cond_13
    const-wide/32 v36, 0x8000

    .line 324
    .line 325
    .line 326
    goto :goto_11

    .line 327
    :cond_14
    :goto_12
    if-eqz v7, :cond_15

    .line 328
    .line 329
    const/16 v7, 0x8

    .line 330
    .line 331
    goto :goto_13

    .line 332
    :cond_15
    move/from16 v7, v16

    .line 333
    .line 334
    goto :goto_13

    .line 335
    :cond_16
    move/from16 v7, v16

    .line 336
    .line 337
    const/4 v14, 0x0

    .line 338
    :goto_13
    const-wide/16 v36, 0x425

    .line 339
    .line 340
    and-long v38, v2, v36

    .line 341
    .line 342
    cmp-long v15, v38, v21

    .line 343
    .line 344
    const-wide/16 v38, 0x405

    .line 345
    .line 346
    const-wide/32 v40, 0x80000

    .line 347
    .line 348
    .line 349
    if-eqz v15, :cond_19

    .line 350
    .line 351
    if-eqz v15, :cond_18

    .line 352
    .line 353
    if-eqz v6, :cond_17

    .line 354
    .line 355
    const-wide/32 v42, 0x100000

    .line 356
    .line 357
    .line 358
    or-long v2, v2, v42

    .line 359
    .line 360
    goto :goto_14

    .line 361
    :cond_17
    or-long v2, v2, v40

    .line 362
    .line 363
    :cond_18
    :goto_14
    and-long v42, v2, v38

    .line 364
    .line 365
    cmp-long v15, v42, v21

    .line 366
    .line 367
    if-eqz v15, :cond_19

    .line 368
    .line 369
    invoke-static {v9, v6}, Lq8/H7;->P(Lcom/apple/android/music/model/CollectionItemView;Z)F

    .line 370
    .line 371
    .line 372
    move-result v15

    .line 373
    move/from16 v27, v15

    .line 374
    .line 375
    goto :goto_15

    .line 376
    :cond_19
    const/16 v27, 0x0

    .line 377
    .line 378
    :goto_15
    and-long v42, v2, v25

    .line 379
    .line 380
    cmp-long v15, v42, v21

    .line 381
    .line 382
    if-eqz v15, :cond_1c

    .line 383
    .line 384
    if-eqz v13, :cond_1a

    .line 385
    .line 386
    const-string v5, ""

    .line 387
    .line 388
    :cond_1a
    if-eqz v23, :cond_1b

    .line 389
    .line 390
    const-string v11, ""

    .line 391
    .line 392
    :cond_1b
    invoke-static {v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 393
    .line 394
    .line 395
    move-result-object v5

    .line 396
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 397
    .line 398
    .line 399
    move-result-object v11

    .line 400
    goto :goto_16

    .line 401
    :cond_1c
    const/4 v5, 0x0

    .line 402
    const/4 v11, 0x0

    .line 403
    :goto_16
    and-long v40, v2, v40

    .line 404
    .line 405
    cmp-long v13, v40, v21

    .line 406
    .line 407
    move/from16 v23, v8

    .line 408
    .line 409
    const/4 v8, 0x2

    .line 410
    if-eqz v13, :cond_22

    .line 411
    .line 412
    if-eqz v9, :cond_1d

    .line 413
    .line 414
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 415
    .line 416
    .line 417
    move-result v40

    .line 418
    move/from16 v15, v40

    .line 419
    .line 420
    goto :goto_17

    .line 421
    :cond_1d
    move/from16 v15, v16

    .line 422
    .line 423
    :goto_17
    if-ne v15, v8, :cond_1e

    .line 424
    .line 425
    const/4 v15, 0x1

    .line 426
    goto :goto_18

    .line 427
    :cond_1e
    move/from16 v15, v16

    .line 428
    .line 429
    :goto_18
    if-eqz v13, :cond_20

    .line 430
    .line 431
    if-eqz v15, :cond_1f

    .line 432
    .line 433
    const-wide/32 v41, 0x40000

    .line 434
    .line 435
    .line 436
    :goto_19
    or-long v2, v2, v41

    .line 437
    .line 438
    goto :goto_1a

    .line 439
    :cond_1f
    const-wide/32 v41, 0x20000

    .line 440
    .line 441
    .line 442
    goto :goto_19

    .line 443
    :cond_20
    :goto_1a
    if-eqz v15, :cond_21

    .line 444
    .line 445
    goto :goto_1b

    .line 446
    :cond_21
    const/4 v13, 0x4

    .line 447
    goto :goto_1c

    .line 448
    :cond_22
    :goto_1b
    move/from16 v13, v16

    .line 449
    .line 450
    :goto_1c
    and-long v36, v2, v36

    .line 451
    .line 452
    cmp-long v36, v36, v21

    .line 453
    .line 454
    if-eqz v36, :cond_24

    .line 455
    .line 456
    if-eqz v6, :cond_23

    .line 457
    .line 458
    const/16 v24, 0x8

    .line 459
    .line 460
    goto :goto_1d

    .line 461
    :cond_23
    move/from16 v24, v13

    .line 462
    .line 463
    :goto_1d
    move/from16 v16, v24

    .line 464
    .line 465
    :cond_24
    and-long v31, v2, v31

    .line 466
    .line 467
    cmp-long v6, v31, v21

    .line 468
    .line 469
    if-eqz v6, :cond_25

    .line 470
    .line 471
    iget-object v6, v1, Lq8/F7;->X:Landroid/view/View;

    .line 472
    .line 473
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 474
    .line 475
    .line 476
    :cond_25
    and-long v6, v2, v25

    .line 477
    .line 478
    cmp-long v6, v6, v21

    .line 479
    .line 480
    if-eqz v6, :cond_2a

    .line 481
    .line 482
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 483
    .line 484
    check-cast v6, Lq8/w0;

    .line 485
    .line 486
    iget-object v7, v1, Lq8/F7;->X:Landroid/view/View;

    .line 487
    .line 488
    const/4 v13, 0x0

    .line 489
    move v15, v14

    .line 490
    const/4 v14, 0x0

    .line 491
    move/from16 v24, v8

    .line 492
    .line 493
    const/4 v8, 0x0

    .line 494
    move/from16 v25, v10

    .line 495
    .line 496
    const/4 v10, 0x0

    .line 497
    move-object/from16 v26, v11

    .line 498
    .line 499
    const/4 v11, 0x0

    .line 500
    move/from16 v31, v12

    .line 501
    .line 502
    const/4 v12, 0x0

    .line 503
    move/from16 v32, v15

    .line 504
    .line 505
    const/4 v15, 0x0

    .line 506
    move/from16 v37, v16

    .line 507
    .line 508
    const/16 v16, 0x0

    .line 509
    .line 510
    move-wide/from16 v41, v2

    .line 511
    .line 512
    move/from16 v44, v23

    .line 513
    .line 514
    move/from16 v2, v24

    .line 515
    .line 516
    move/from16 v45, v27

    .line 517
    .line 518
    move/from16 v3, v31

    .line 519
    .line 520
    move/from16 v46, v37

    .line 521
    .line 522
    move/from16 v23, v0

    .line 523
    .line 524
    move-object/from16 v0, v26

    .line 525
    .line 526
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 527
    .line 528
    .line 529
    iget-object v6, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 530
    .line 531
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 532
    .line 533
    sget v7, Lq8/H7;->c:I

    .line 534
    .line 535
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 536
    .line 537
    .line 538
    move-result v7

    .line 539
    const v8, 0x7f0701c8

    .line 540
    .line 541
    .line 542
    const/4 v10, 0x6

    .line 543
    const v11, 0x7f0701cc

    .line 544
    .line 545
    .line 546
    if-eq v7, v2, :cond_26

    .line 547
    .line 548
    const/4 v12, 0x4

    .line 549
    if-eq v7, v12, :cond_26

    .line 550
    .line 551
    if-eq v7, v10, :cond_27

    .line 552
    .line 553
    :cond_26
    move v7, v11

    .line 554
    goto :goto_1e

    .line 555
    :cond_27
    move v7, v8

    .line 556
    :goto_1e
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 557
    .line 558
    .line 559
    move-result-object v12

    .line 560
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 561
    .line 562
    .line 563
    move-result-object v12

    .line 564
    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 565
    .line 566
    .line 567
    move-result v7

    .line 568
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 569
    .line 570
    .line 571
    move-result-object v12

    .line 572
    float-to-int v7, v7

    .line 573
    iput v7, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 574
    .line 575
    invoke-virtual {v6, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 576
    .line 577
    .line 578
    iget-object v6, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 579
    .line 580
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 581
    .line 582
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 583
    .line 584
    .line 585
    move-result v7

    .line 586
    if-eq v7, v2, :cond_28

    .line 587
    .line 588
    const/4 v12, 0x4

    .line 589
    if-eq v7, v12, :cond_28

    .line 590
    .line 591
    if-eq v7, v10, :cond_29

    .line 592
    .line 593
    :cond_28
    move v8, v11

    .line 594
    :cond_29
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 595
    .line 596
    .line 597
    move-result-object v2

    .line 598
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    invoke-virtual {v2, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 603
    .line 604
    .line 605
    move-result v2

    .line 606
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 607
    .line 608
    .line 609
    move-result-object v7

    .line 610
    float-to-int v2, v2

    .line 611
    iput v2, v7, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 612
    .line 613
    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 614
    .line 615
    .line 616
    iget-object v2, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 617
    .line 618
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 619
    .line 620
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 621
    .line 622
    .line 623
    iget-object v2, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 624
    .line 625
    check-cast v2, Lcom/apple/android/music/common/CustomImageView;

    .line 626
    .line 627
    invoke-virtual {v2, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 628
    .line 629
    .line 630
    iget-object v2, v1, Lq8/G7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 631
    .line 632
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 633
    .line 634
    .line 635
    iget-object v0, v1, Lq8/G7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 636
    .line 637
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 638
    .line 639
    .line 640
    iget-object v0, v1, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 641
    .line 642
    invoke-static {v0, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 643
    .line 644
    .line 645
    iget-object v0, v1, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 646
    .line 647
    invoke-static {v0, v9}, Lq8/G0;->C(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 648
    .line 649
    .line 650
    iget-object v0, v1, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 651
    .line 652
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 653
    .line 654
    .line 655
    iget-object v0, v1, Lq8/G7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 656
    .line 657
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 658
    .line 659
    .line 660
    iget-object v0, v1, Lq8/G7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 661
    .line 662
    move/from16 v10, v25

    .line 663
    .line 664
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 665
    .line 666
    .line 667
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 668
    .line 669
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 670
    .line 671
    .line 672
    move-result-object v0

    .line 673
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 674
    .line 675
    check-cast v2, Lq8/w0;

    .line 676
    .line 677
    iget-object v2, v1, Lq8/G7;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 678
    .line 679
    invoke-virtual {v0, v2, v9}, Lq8/W2;->J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 680
    .line 681
    .line 682
    goto :goto_1f

    .line 683
    :cond_2a
    move-wide/from16 v41, v2

    .line 684
    .line 685
    move/from16 v32, v14

    .line 686
    .line 687
    move/from16 v46, v16

    .line 688
    .line 689
    move/from16 v44, v23

    .line 690
    .line 691
    move/from16 v45, v27

    .line 692
    .line 693
    move/from16 v23, v0

    .line 694
    .line 695
    :goto_1f
    if-eqz v36, :cond_2b

    .line 696
    .line 697
    iget-object v0, v1, Lq8/F7;->Y:Landroid/widget/ImageView;

    .line 698
    .line 699
    move/from16 v2, v46

    .line 700
    .line 701
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 702
    .line 703
    .line 704
    :cond_2b
    const-wide/16 v2, 0x400

    .line 705
    .line 706
    and-long v2, v41, v2

    .line 707
    .line 708
    cmp-long v0, v2, v21

    .line 709
    .line 710
    if-eqz v0, :cond_2c

    .line 711
    .line 712
    iget-object v0, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 713
    .line 714
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 715
    .line 716
    const/4 v2, 0x1

    .line 717
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setSmallBadgeSize(Z)V

    .line 718
    .line 719
    .line 720
    iget-object v0, v1, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 721
    .line 722
    iget-object v2, v1, Lq8/G7;->l0:LU8/b;

    .line 723
    .line 724
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 725
    .line 726
    .line 727
    iget-object v0, v1, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 728
    .line 729
    iget-object v2, v1, Lq8/G7;->m0:LU8/c;

    .line 730
    .line 731
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 732
    .line 733
    .line 734
    :cond_2c
    and-long v2, v41, v17

    .line 735
    .line 736
    cmp-long v0, v2, v21

    .line 737
    .line 738
    if-eqz v0, :cond_2d

    .line 739
    .line 740
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 741
    .line 742
    move-object v6, v0

    .line 743
    check-cast v6, Lq8/w0;

    .line 744
    .line 745
    iget-object v0, v1, Lq8/F7;->f0:Landroid/view/View;

    .line 746
    .line 747
    move-object v7, v0

    .line 748
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 749
    .line 750
    const/4 v13, 0x0

    .line 751
    const/4 v14, 0x0

    .line 752
    const/4 v10, 0x0

    .line 753
    const/4 v11, 0x0

    .line 754
    const/4 v15, 0x0

    .line 755
    const/16 v16, 0x0

    .line 756
    .line 757
    move-object/from16 v8, v28

    .line 758
    .line 759
    move-object/from16 v12, v29

    .line 760
    .line 761
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 762
    .line 763
    .line 764
    :cond_2d
    and-long v2, v41, v33

    .line 765
    .line 766
    cmp-long v0, v2, v21

    .line 767
    .line 768
    if-eqz v0, :cond_2e

    .line 769
    .line 770
    iget-object v0, v1, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 771
    .line 772
    move/from16 v15, v32

    .line 773
    .line 774
    invoke-static {v0, v15}, LI2/f;->f(Landroid/view/View;F)V

    .line 775
    .line 776
    .line 777
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 778
    .line 779
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 780
    .line 781
    .line 782
    move-result-object v0

    .line 783
    iget-object v2, v1, Lq8/F7;->e0:Landroid/view/View;

    .line 784
    .line 785
    move/from16 v3, v23

    .line 786
    .line 787
    const/4 v4, 0x0

    .line 788
    invoke-interface {v0, v3, v2, v4}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 789
    .line 790
    .line 791
    :cond_2e
    and-long v2, v41, v38

    .line 792
    .line 793
    cmp-long v0, v2, v21

    .line 794
    .line 795
    if-eqz v0, :cond_2f

    .line 796
    .line 797
    iget-object v0, v1, Lq8/G7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 798
    .line 799
    move/from16 v15, v45

    .line 800
    .line 801
    invoke-static {v0, v15}, LI2/f;->c(Landroid/view/View;F)V

    .line 802
    .line 803
    .line 804
    :cond_2f
    const-wide/16 v2, 0x501

    .line 805
    .line 806
    and-long v2, v41, v2

    .line 807
    .line 808
    cmp-long v0, v2, v21

    .line 809
    .line 810
    if-eqz v0, :cond_30

    .line 811
    .line 812
    iget-object v0, v1, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 813
    .line 814
    move-object/from16 v2, v30

    .line 815
    .line 816
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 817
    .line 818
    .line 819
    goto :goto_20

    .line 820
    :cond_30
    move-object/from16 v2, v30

    .line 821
    .line 822
    :goto_20
    and-long v3, v41, v19

    .line 823
    .line 824
    cmp-long v0, v3, v21

    .line 825
    .line 826
    if-eqz v0, :cond_31

    .line 827
    .line 828
    iget-object v0, v1, Lq8/G7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 829
    .line 830
    move/from16 v8, v44

    .line 831
    .line 832
    invoke-static {v0, v8, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 833
    .line 834
    .line 835
    :cond_31
    return-void

    .line 836
    :catchall_0
    move-exception v0

    .line 837
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 838
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/G7;->n0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/G7;->n0:J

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

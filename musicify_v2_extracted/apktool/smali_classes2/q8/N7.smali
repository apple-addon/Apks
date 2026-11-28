.class public final Lq8/N7;
.super Lq8/M7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final k0:Landroid/util/SparseIntArray;


# instance fields
.field public final g0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final h0:LU8/b;

.field public final i0:LU8/c;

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
    sput-object v0, Lq8/N7;->k0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0aff

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0160

    .line 16
    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 21
    .line 22
    .line 23
    const v1, 0x7f0a065c

    .line 24
    .line 25
    .line 26
    const/16 v2, 0x9

    .line 27
    .line 28
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 29
    .line 30
    .line 31
    const v1, 0x7f0a0684

    .line 32
    .line 33
    .line 34
    const/16 v2, 0xa

    .line 35
    .line 36
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/N7;->k0:Landroid/util/SparseIntArray;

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
    const/16 v1, 0x8

    .line 11
    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    aget-object v3, v0, v1

    .line 18
    .line 19
    move-object v9, v3

    .line 20
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/4 v3, 0x4

    .line 23
    aget-object v3, v0, v3

    .line 24
    .line 25
    move-object v10, v3

    .line 26
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    const/4 v3, 0x6

    .line 29
    aget-object v3, v0, v3

    .line 30
    .line 31
    move-object v6, v3

    .line 32
    check-cast v6, Landroid/view/View;

    .line 33
    .line 34
    const/16 v3, 0x9

    .line 35
    .line 36
    aget-object v3, v0, v3

    .line 37
    .line 38
    check-cast v3, Landroid/widget/Space;

    .line 39
    .line 40
    const/16 v3, 0xa

    .line 41
    .line 42
    aget-object v3, v0, v3

    .line 43
    .line 44
    check-cast v3, Landroid/widget/Space;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    aget-object v4, v0, v3

    .line 48
    .line 49
    move-object v8, v4

    .line 50
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 51
    .line 52
    const/4 v4, 0x5

    .line 53
    aget-object v4, v0, v4

    .line 54
    .line 55
    move-object v11, v4

    .line 56
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/4 v4, 0x3

    .line 59
    aget-object v4, v0, v4

    .line 60
    .line 61
    move-object v12, v4

    .line 62
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    const/4 v4, 0x7

    .line 65
    aget-object v4, v0, v4

    .line 66
    .line 67
    check-cast v4, Landroidx/constraintlayout/widget/Guideline;

    .line 68
    .line 69
    move-object v4, p0

    .line 70
    move-object v7, p1

    .line 71
    move-object v5, p2

    .line 72
    invoke-direct/range {v4 .. v12}, Lq8/M7;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 73
    .line 74
    .line 75
    const-wide/16 p0, -0x1

    .line 76
    .line 77
    iput-wide p0, v4, Lq8/N7;->j0:J

    .line 78
    .line 79
    const-class p0, Lq8/w0;

    .line 80
    .line 81
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 82
    .line 83
    .line 84
    iget-object p0, v4, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p0, v4, Lq8/M7;->c0:Landroid/view/View;

    .line 90
    .line 91
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, v4, Lq8/M7;->f0:Landroid/view/View;

    .line 97
    .line 98
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object p0, v4, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 102
    .line 103
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x0

    .line 107
    aget-object p0, v0, p0

    .line 108
    .line 109
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 110
    .line 111
    iput-object p0, v4, Lq8/N7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 112
    .line 113
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    iget-object p0, v4, Lq8/M7;->d0:Landroid/view/View;

    .line 117
    .line 118
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 119
    .line 120
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object p0, v4, Lq8/M7;->e0:Landroid/view/View;

    .line 124
    .line 125
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    const p0, 0x7f0a02dc

    .line 131
    .line 132
    .line 133
    invoke-virtual {v5, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance p0, LU8/b;

    .line 137
    .line 138
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 139
    .line 140
    .line 141
    iput-object p0, v4, Lq8/N7;->h0:LU8/b;

    .line 142
    .line 143
    new-instance p0, LU8/c;

    .line 144
    .line 145
    invoke-direct {p0, v4, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 146
    .line 147
    .line 148
    iput-object p0, v4, Lq8/N7;->i0:LU8/c;

    .line 149
    .line 150
    invoke-virtual {v4}, Lq8/N7;->x()V

    .line 151
    .line 152
    .line 153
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
    iget-wide p2, p0, Lq8/N7;->j0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/N7;->j0:J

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
    iget-wide p2, p0, Lq8/N7;->j0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/N7;->j0:J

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
    iget-wide p2, p0, Lq8/N7;->j0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/N7;->j0:J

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
    iget-wide p2, p0, Lq8/N7;->j0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/N7;->j0:J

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
    iget-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/M7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/M7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/M7;->b0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/N7;->j0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/N7;->j0:J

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
    iput-object p2, p0, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/N7;->j0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/N7;->j0:J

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
    iput-object p2, p0, Lq8/M7;->a0:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/N7;->j0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/N7;->j0:J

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
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/N7;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/N7;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/M7;->b0:I

    .line 12
    .line 13
    iget-object v9, v1, Lq8/M7;->Z:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x42

    .line 16
    .line 17
    and-long v10, v2, v6

    .line 18
    .line 19
    cmp-long v8, v10, v4

    .line 20
    .line 21
    const/4 v10, 0x1

    .line 22
    const/4 v11, 0x0

    .line 23
    if-eqz v8, :cond_3

    .line 24
    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    move v0, v10

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v11

    .line 30
    :goto_0
    if-eqz v8, :cond_2

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    const-wide/16 v12, 0x100

    .line 35
    .line 36
    :goto_1
    or-long/2addr v2, v12

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    const-wide/16 v12, 0x80

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 42
    .line 43
    const/16 v0, 0x8

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move v0, v11

    .line 47
    :goto_3
    const-wide/16 v12, 0x79

    .line 48
    .line 49
    and-long/2addr v12, v2

    .line 50
    cmp-long v8, v12, v4

    .line 51
    .line 52
    const-wide/16 v12, 0x49

    .line 53
    .line 54
    const-wide/16 v17, 0x71

    .line 55
    .line 56
    const-wide/16 v14, 0x41

    .line 57
    .line 58
    const/16 v16, 0x0

    .line 59
    .line 60
    if-eqz v8, :cond_d

    .line 61
    .line 62
    and-long v19, v2, v14

    .line 63
    .line 64
    cmp-long v8, v19, v4

    .line 65
    .line 66
    move-wide/from16 v19, v4

    .line 67
    .line 68
    if-eqz v8, :cond_9

    .line 69
    .line 70
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 71
    .line 72
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    invoke-static {v4, v9}, Lq8/H7;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 81
    .line 82
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    invoke-static {v5, v9}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v5

    .line 90
    move-wide/from16 v21, v6

    .line 91
    .line 92
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 93
    .line 94
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    invoke-static {v9}, Lq8/H7;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 102
    .line 103
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 104
    .line 105
    .line 106
    invoke-static {v9}, Lq8/H7;->L(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-nez v5, :cond_4

    .line 111
    .line 112
    move/from16 v23, v10

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    move/from16 v23, v11

    .line 116
    .line 117
    :goto_4
    if-nez v6, :cond_5

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_5
    move v10, v11

    .line 121
    :goto_5
    if-eqz v8, :cond_7

    .line 122
    .line 123
    if-eqz v23, :cond_6

    .line 124
    .line 125
    const-wide/16 v24, 0x1000

    .line 126
    .line 127
    :goto_6
    or-long v2, v2, v24

    .line 128
    .line 129
    goto :goto_7

    .line 130
    :cond_6
    const-wide/16 v24, 0x800

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :cond_7
    :goto_7
    and-long v24, v2, v14

    .line 134
    .line 135
    cmp-long v8, v24, v19

    .line 136
    .line 137
    if-eqz v8, :cond_a

    .line 138
    .line 139
    if-eqz v10, :cond_8

    .line 140
    .line 141
    const-wide/16 v24, 0x400

    .line 142
    .line 143
    :goto_8
    or-long v2, v2, v24

    .line 144
    .line 145
    goto :goto_9

    .line 146
    :cond_8
    const-wide/16 v24, 0x200

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_9
    move-wide/from16 v21, v6

    .line 150
    .line 151
    move v4, v11

    .line 152
    move v7, v4

    .line 153
    move v10, v7

    .line 154
    move/from16 v23, v10

    .line 155
    .line 156
    move-object/from16 v5, v16

    .line 157
    .line 158
    move-object v6, v5

    .line 159
    :cond_a
    :goto_9
    and-long v24, v2, v17

    .line 160
    .line 161
    cmp-long v8, v24, v19

    .line 162
    .line 163
    if-eqz v8, :cond_b

    .line 164
    .line 165
    if-eqz v9, :cond_b

    .line 166
    .line 167
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 168
    .line 169
    .line 170
    move-result v11

    .line 171
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v8

    .line 175
    goto :goto_a

    .line 176
    :cond_b
    move-object/from16 v8, v16

    .line 177
    .line 178
    :goto_a
    and-long v24, v2, v12

    .line 179
    .line 180
    cmp-long v24, v24, v19

    .line 181
    .line 182
    if-eqz v24, :cond_c

    .line 183
    .line 184
    if-eqz v9, :cond_c

    .line 185
    .line 186
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v24

    .line 190
    move/from16 v26, v7

    .line 191
    .line 192
    move v7, v4

    .line 193
    move-object v4, v8

    .line 194
    move/from16 v8, v26

    .line 195
    .line 196
    move/from16 v26, v11

    .line 197
    .line 198
    move v11, v10

    .line 199
    move/from16 v10, v26

    .line 200
    .line 201
    goto :goto_b

    .line 202
    :cond_c
    move/from16 v24, v7

    .line 203
    .line 204
    move v7, v4

    .line 205
    move-object v4, v8

    .line 206
    move/from16 v8, v24

    .line 207
    .line 208
    move/from16 v24, v11

    .line 209
    .line 210
    move v11, v10

    .line 211
    move/from16 v10, v24

    .line 212
    .line 213
    move-object/from16 v24, v16

    .line 214
    .line 215
    goto :goto_b

    .line 216
    :cond_d
    move-wide/from16 v19, v4

    .line 217
    .line 218
    move-wide/from16 v21, v6

    .line 219
    .line 220
    move v7, v11

    .line 221
    move v8, v7

    .line 222
    move v10, v8

    .line 223
    move/from16 v23, v10

    .line 224
    .line 225
    move-object/from16 v4, v16

    .line 226
    .line 227
    move-object v5, v4

    .line 228
    move-object v6, v5

    .line 229
    move-object/from16 v24, v6

    .line 230
    .line 231
    :goto_b
    and-long/2addr v14, v2

    .line 232
    cmp-long v14, v14, v19

    .line 233
    .line 234
    if-eqz v14, :cond_10

    .line 235
    .line 236
    if-eqz v11, :cond_e

    .line 237
    .line 238
    const-string v6, ""

    .line 239
    .line 240
    :cond_e
    if-eqz v23, :cond_f

    .line 241
    .line 242
    const-string v5, ""

    .line 243
    .line 244
    :cond_f
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 245
    .line 246
    .line 247
    move-result-object v16

    .line 248
    invoke-static {v5}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 249
    .line 250
    .line 251
    move-result-object v5

    .line 252
    move-object/from16 v6, v16

    .line 253
    .line 254
    goto :goto_c

    .line 255
    :cond_10
    move-object/from16 v5, v16

    .line 256
    .line 257
    move-object v6, v5

    .line 258
    :goto_c
    if-eqz v14, :cond_11

    .line 259
    .line 260
    iget-object v11, v1, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 261
    .line 262
    invoke-static {v11, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    iget-object v5, v1, Lq8/M7;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 266
    .line 267
    invoke-virtual {v5, v7}, Landroid/view/View;->setVisibility(I)V

    .line 268
    .line 269
    .line 270
    iget-object v5, v1, Lq8/M7;->c0:Landroid/view/View;

    .line 271
    .line 272
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 273
    .line 274
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 275
    .line 276
    .line 277
    iget-object v5, v1, Lq8/M7;->c0:Landroid/view/View;

    .line 278
    .line 279
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 280
    .line 281
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 282
    .line 283
    .line 284
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 285
    .line 286
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 291
    .line 292
    check-cast v6, Lq8/w0;

    .line 293
    .line 294
    iget-object v6, v1, Lq8/M7;->d0:Landroid/view/View;

    .line 295
    .line 296
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 297
    .line 298
    invoke-virtual {v5, v6, v9}, Lq8/W2;->J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 299
    .line 300
    .line 301
    iget-object v5, v1, Lq8/M7;->e0:Landroid/view/View;

    .line 302
    .line 303
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 304
    .line 305
    invoke-static {v5, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 306
    .line 307
    .line 308
    iget-object v5, v1, Lq8/M7;->e0:Landroid/view/View;

    .line 309
    .line 310
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    invoke-static {v5, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 313
    .line 314
    .line 315
    :cond_11
    and-long v5, v2, v21

    .line 316
    .line 317
    cmp-long v5, v5, v19

    .line 318
    .line 319
    if-eqz v5, :cond_12

    .line 320
    .line 321
    iget-object v5, v1, Lq8/M7;->f0:Landroid/view/View;

    .line 322
    .line 323
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 324
    .line 325
    .line 326
    :cond_12
    and-long v5, v2, v12

    .line 327
    .line 328
    cmp-long v0, v5, v19

    .line 329
    .line 330
    if-eqz v0, :cond_13

    .line 331
    .line 332
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 333
    .line 334
    move-object v6, v0

    .line 335
    check-cast v6, Lq8/w0;

    .line 336
    .line 337
    iget-object v7, v1, Lq8/M7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 338
    .line 339
    move v11, v10

    .line 340
    sget-object v10, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 341
    .line 342
    const/4 v13, 0x0

    .line 343
    const/4 v14, 0x0

    .line 344
    move v0, v11

    .line 345
    const/4 v11, 0x0

    .line 346
    const/4 v12, 0x0

    .line 347
    const/4 v15, 0x0

    .line 348
    const/16 v16, 0x0

    .line 349
    .line 350
    move-object/from16 v8, v24

    .line 351
    .line 352
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 353
    .line 354
    .line 355
    goto :goto_d

    .line 356
    :cond_13
    move v0, v10

    .line 357
    :goto_d
    const-wide/16 v5, 0x40

    .line 358
    .line 359
    and-long/2addr v5, v2

    .line 360
    cmp-long v5, v5, v19

    .line 361
    .line 362
    if-eqz v5, :cond_14

    .line 363
    .line 364
    iget-object v5, v1, Lq8/N7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 365
    .line 366
    iget-object v6, v1, Lq8/N7;->h0:LU8/b;

    .line 367
    .line 368
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 369
    .line 370
    .line 371
    iget-object v5, v1, Lq8/N7;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 372
    .line 373
    iget-object v6, v1, Lq8/N7;->i0:LU8/c;

    .line 374
    .line 375
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 376
    .line 377
    .line 378
    :cond_14
    const-wide/16 v5, 0x51

    .line 379
    .line 380
    and-long/2addr v5, v2

    .line 381
    cmp-long v5, v5, v19

    .line 382
    .line 383
    if-eqz v5, :cond_15

    .line 384
    .line 385
    iget-object v5, v1, Lq8/M7;->e0:Landroid/view/View;

    .line 386
    .line 387
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 388
    .line 389
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 390
    .line 391
    .line 392
    :cond_15
    and-long v2, v2, v17

    .line 393
    .line 394
    cmp-long v2, v2, v19

    .line 395
    .line 396
    if-eqz v2, :cond_16

    .line 397
    .line 398
    iget-object v1, v1, Lq8/M7;->e0:Landroid/view/View;

    .line 399
    .line 400
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 401
    .line 402
    invoke-static {v1, v0, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 403
    .line 404
    .line 405
    :cond_16
    return-void

    .line 406
    :catchall_0
    move-exception v0

    .line 407
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 408
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/N7;->j0:J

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
    iput-wide v0, p0, Lq8/N7;->j0:J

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

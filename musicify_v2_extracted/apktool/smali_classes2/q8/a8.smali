.class public final Lq8/a8;
.super Lq8/Z7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final i0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final m0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final n0:LU8/b;

.field public final o0:LU8/c;

.field public p0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    const/16 v0, 0xa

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
    const/16 v2, 0x9

    .line 9
    .line 10
    aget-object v2, v0, v2

    .line 11
    .line 12
    move-object v6, v2

    .line 13
    check-cast v6, Landroid/widget/ImageView;

    .line 14
    .line 15
    const/4 v2, 0x4

    .line 16
    aget-object v2, v0, v2

    .line 17
    .line 18
    move-object v7, v2

    .line 19
    check-cast v7, Landroid/view/View;

    .line 20
    .line 21
    const/4 v2, 0x2

    .line 22
    aget-object v3, v0, v2

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Landroid/widget/ImageView;

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v9, v3

    .line 31
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 32
    .line 33
    const/4 v11, 0x1

    .line 34
    aget-object v3, v0, v11

    .line 35
    .line 36
    move-object v10, v3

    .line 37
    check-cast v10, Landroid/view/View;

    .line 38
    .line 39
    move-object v3, p0

    .line 40
    move-object v4, p1

    .line 41
    move-object v5, p2

    .line 42
    invoke-direct/range {v3 .. v10}, Lq8/Z7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;)V

    .line 43
    .line 44
    .line 45
    const-wide/16 p0, -0x1

    .line 46
    .line 47
    iput-wide p0, v3, Lq8/a8;->p0:J

    .line 48
    .line 49
    const-class p0, Lq8/w0;

    .line 50
    .line 51
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v3, Lq8/Z7;->X:Landroid/widget/ImageView;

    .line 55
    .line 56
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v3, Lq8/Z7;->Y:Landroid/view/View;

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, v3, Lq8/Z7;->Z:Landroid/widget/ImageView;

    .line 65
    .line 66
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p0, v3, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 70
    .line 71
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const/4 p0, 0x0

    .line 75
    aget-object p0, v0, p0

    .line 76
    .line 77
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 78
    .line 79
    iput-object p0, v3, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 80
    .line 81
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x5

    .line 85
    aget-object p0, v0, p0

    .line 86
    .line 87
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 88
    .line 89
    iput-object p0, v3, Lq8/a8;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    const/4 p0, 0x6

    .line 95
    aget-object p0, v0, p0

    .line 96
    .line 97
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    iput-object p0, v3, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const/4 p0, 0x7

    .line 105
    aget-object p0, v0, p0

    .line 106
    .line 107
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    iput-object p0, v3, Lq8/a8;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    const/16 p0, 0x8

    .line 115
    .line 116
    aget-object p0, v0, p0

    .line 117
    .line 118
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 119
    .line 120
    iput-object p0, v3, Lq8/a8;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, v3, Lq8/Z7;->b0:Landroid/view/View;

    .line 126
    .line 127
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    const p0, 0x7f0a02dc

    .line 131
    .line 132
    .line 133
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance p0, LU8/b;

    .line 137
    .line 138
    invoke-direct {p0, v3, v11}, LU8/b;-><init>(LU8/b$a;I)V

    .line 139
    .line 140
    .line 141
    iput-object p0, v3, Lq8/a8;->n0:LU8/b;

    .line 142
    .line 143
    new-instance p0, LU8/c;

    .line 144
    .line 145
    invoke-direct {p0, v3, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 146
    .line 147
    .line 148
    iput-object p0, v3, Lq8/a8;->o0:LU8/c;

    .line 149
    .line 150
    invoke-virtual {v3}, Lq8/a8;->x()V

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x40

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x80

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x100

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x200

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-wide p2, p0, Lq8/a8;->p0:J

    .line 96
    .line 97
    const-wide/16 v0, 0x400

    .line 98
    .line 99
    or-long/2addr p2, v0

    .line 100
    iput-wide p2, p0, Lq8/a8;->p0:J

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
    iget-object p2, p0, Lq8/Z7;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Z7;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Z7;->c0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/Z7;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Z7;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Z7;->c0:Lcom/apple/android/music/model/CollectionItemView;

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
    iput-object p2, p0, Lq8/Z7;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/a8;->p0:J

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
    iput p1, p0, Lq8/Z7;->e0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/a8;->p0:J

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
    const/16 v2, 0xd2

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
    iput-boolean p1, p0, Lq8/Z7;->h0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/a8;->p0:J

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
    const/16 v2, 0x108

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput-boolean p1, p0, Lq8/Z7;->f0:Z

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 109
    .line 110
    const-wide/16 v3, 0x8

    .line 111
    .line 112
    or-long/2addr p1, v3

    .line 113
    iput-wide p1, p0, Lq8/a8;->p0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v1

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v2, 0x5f

    .line 127
    .line 128
    if-ne v2, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/Z7;->d0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/a8;->p0:J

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
    const/16 v2, 0xaf

    .line 154
    .line 155
    if-ne v2, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Ljava/lang/Integer;

    .line 158
    .line 159
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    iput p1, p0, Lq8/Z7;->g0:I

    .line 164
    .line 165
    monitor-enter p0

    .line 166
    :try_start_a
    iget-wide p1, p0, Lq8/a8;->p0:J

    .line 167
    .line 168
    const-wide/16 v3, 0x20

    .line 169
    .line 170
    or-long/2addr p1, v3

    .line 171
    iput-wide p1, p0, Lq8/a8;->p0:J

    .line 172
    .line 173
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 174
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 178
    .line 179
    .line 180
    return v1

    .line 181
    :catchall_5
    move-exception p1

    .line 182
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 183
    throw p1

    .line 184
    :cond_5
    return v0
.end method

.method public final l()V
    .locals 57

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/a8;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/a8;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/Z7;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget v0, v1, Lq8/Z7;->e0:I

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/Z7;->h0:Z

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/Z7;->f0:Z

    .line 18
    .line 19
    iget v8, v1, Lq8/Z7;->g0:I

    .line 20
    .line 21
    const-wide/16 v10, 0xf89

    .line 22
    .line 23
    and-long/2addr v10, v2

    .line 24
    cmp-long v10, v10, v4

    .line 25
    .line 26
    const-wide/16 v17, 0x981

    .line 27
    .line 28
    const-wide/16 v19, 0xe01

    .line 29
    .line 30
    const-wide/16 v13, 0x801

    .line 31
    .line 32
    move-wide/from16 v21, v4

    .line 33
    .line 34
    if-eqz v10, :cond_c

    .line 35
    .line 36
    and-long v23, v2, v13

    .line 37
    .line 38
    cmp-long v10, v23, v21

    .line 39
    .line 40
    if-eqz v10, :cond_8

    .line 41
    .line 42
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v11

    .line 48
    invoke-static {v11, v9}, Lq8/H7;->N(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)I

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v12

    .line 58
    invoke-static {v12, v9}, Lq8/H7;->M(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v12

    .line 62
    move-wide/from16 v24, v13

    .line 63
    .line 64
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 65
    .line 66
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    invoke-static {v9}, Lq8/H7;->O(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    if-eqz v9, :cond_1

    .line 74
    .line 75
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    if-eqz v14, :cond_1

    .line 80
    .line 81
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v14

    .line 85
    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    .line 86
    .line 87
    .line 88
    move-result v14

    .line 89
    if-eqz v14, :cond_0

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    const/4 v14, 0x0

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    :goto_0
    const/16 v14, 0x8

    .line 95
    .line 96
    :goto_1
    if-eqz v9, :cond_2

    .line 97
    .line 98
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 99
    .line 100
    .line 101
    move-result v26

    .line 102
    goto :goto_2

    .line 103
    :cond_2
    const/16 v26, 0x0

    .line 104
    .line 105
    :goto_2
    if-nez v12, :cond_3

    .line 106
    .line 107
    const/16 v27, 0x1

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_3
    const/16 v27, 0x0

    .line 111
    .line 112
    :goto_3
    if-nez v13, :cond_4

    .line 113
    .line 114
    const/16 v28, 0x1

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    const/16 v28, 0x0

    .line 118
    .line 119
    :goto_4
    if-eqz v10, :cond_6

    .line 120
    .line 121
    if-eqz v27, :cond_5

    .line 122
    .line 123
    const-wide/32 v29, 0x2000000

    .line 124
    .line 125
    .line 126
    :goto_5
    or-long v2, v2, v29

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_5
    const-wide/32 v29, 0x1000000

    .line 130
    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_6
    :goto_6
    and-long v29, v2, v24

    .line 134
    .line 135
    cmp-long v10, v29, v21

    .line 136
    .line 137
    if-eqz v10, :cond_9

    .line 138
    .line 139
    if-eqz v28, :cond_7

    .line 140
    .line 141
    const-wide/32 v29, 0x800000

    .line 142
    .line 143
    .line 144
    :goto_7
    or-long v2, v2, v29

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_7
    const-wide/32 v29, 0x400000

    .line 148
    .line 149
    .line 150
    goto :goto_7

    .line 151
    :cond_8
    move-wide/from16 v24, v13

    .line 152
    .line 153
    const/4 v11, 0x0

    .line 154
    const/4 v12, 0x0

    .line 155
    const/4 v13, 0x0

    .line 156
    const/4 v14, 0x0

    .line 157
    const/16 v26, 0x0

    .line 158
    .line 159
    const/16 v27, 0x0

    .line 160
    .line 161
    const/16 v28, 0x0

    .line 162
    .line 163
    :cond_9
    :goto_8
    and-long v29, v2, v19

    .line 164
    .line 165
    cmp-long v10, v29, v21

    .line 166
    .line 167
    if-eqz v10, :cond_a

    .line 168
    .line 169
    if-eqz v9, :cond_a

    .line 170
    .line 171
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 172
    .line 173
    .line 174
    move-result v10

    .line 175
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v29

    .line 179
    goto :goto_9

    .line 180
    :cond_a
    const/4 v10, 0x0

    .line 181
    const/16 v29, 0x0

    .line 182
    .line 183
    :goto_9
    and-long v30, v2, v17

    .line 184
    .line 185
    cmp-long v30, v30, v21

    .line 186
    .line 187
    if-eqz v30, :cond_b

    .line 188
    .line 189
    if-eqz v9, :cond_b

    .line 190
    .line 191
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v30

    .line 195
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v31

    .line 199
    move/from16 v5, v26

    .line 200
    .line 201
    move-object/from16 v32, v29

    .line 202
    .line 203
    goto :goto_a

    .line 204
    :cond_b
    move/from16 v5, v26

    .line 205
    .line 206
    move-object/from16 v32, v29

    .line 207
    .line 208
    const/16 v30, 0x0

    .line 209
    .line 210
    const/16 v31, 0x0

    .line 211
    .line 212
    goto :goto_a

    .line 213
    :cond_c
    move-wide/from16 v24, v13

    .line 214
    .line 215
    const/4 v5, 0x0

    .line 216
    const/4 v10, 0x0

    .line 217
    const/4 v11, 0x0

    .line 218
    const/4 v12, 0x0

    .line 219
    const/4 v13, 0x0

    .line 220
    const/4 v14, 0x0

    .line 221
    const/16 v27, 0x0

    .line 222
    .line 223
    const/16 v28, 0x0

    .line 224
    .line 225
    const/16 v30, 0x0

    .line 226
    .line 227
    const/16 v31, 0x0

    .line 228
    .line 229
    const/16 v32, 0x0

    .line 230
    .line 231
    :goto_a
    const-wide/16 v33, 0x822

    .line 232
    .line 233
    and-long v35, v2, v33

    .line 234
    .line 235
    cmp-long v29, v35, v21

    .line 236
    .line 237
    const-wide/16 v35, 0x802

    .line 238
    .line 239
    if-eqz v29, :cond_14

    .line 240
    .line 241
    and-long v37, v2, v35

    .line 242
    .line 243
    cmp-long v29, v37, v21

    .line 244
    .line 245
    if-eqz v29, :cond_10

    .line 246
    .line 247
    if-nez v0, :cond_d

    .line 248
    .line 249
    const/16 v37, 0x1

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_d
    const/16 v37, 0x0

    .line 253
    .line 254
    :goto_b
    if-eqz v29, :cond_f

    .line 255
    .line 256
    if-eqz v37, :cond_e

    .line 257
    .line 258
    const-wide/16 v38, 0x2000

    .line 259
    .line 260
    :goto_c
    or-long v2, v2, v38

    .line 261
    .line 262
    goto :goto_d

    .line 263
    :cond_e
    const-wide/16 v38, 0x1000

    .line 264
    .line 265
    goto :goto_c

    .line 266
    :cond_f
    :goto_d
    if-eqz v37, :cond_10

    .line 267
    .line 268
    iget-object v15, v1, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 269
    .line 270
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 271
    .line 272
    .line 273
    move-result-object v15

    .line 274
    const v4, 0x7f0705a2

    .line 275
    .line 276
    .line 277
    invoke-virtual {v15, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 278
    .line 279
    .line 280
    move-result v4

    .line 281
    goto :goto_e

    .line 282
    :cond_10
    const/4 v4, 0x0

    .line 283
    :goto_e
    if-ne v0, v8, :cond_11

    .line 284
    .line 285
    const/4 v8, 0x1

    .line 286
    goto :goto_f

    .line 287
    :cond_11
    const/4 v8, 0x0

    .line 288
    :goto_f
    and-long v38, v2, v33

    .line 289
    .line 290
    cmp-long v15, v38, v21

    .line 291
    .line 292
    if-eqz v15, :cond_13

    .line 293
    .line 294
    if-eqz v8, :cond_12

    .line 295
    .line 296
    const-wide/32 v38, 0x8000

    .line 297
    .line 298
    .line 299
    :goto_10
    or-long v2, v2, v38

    .line 300
    .line 301
    goto :goto_11

    .line 302
    :cond_12
    const-wide/16 v38, 0x4000

    .line 303
    .line 304
    goto :goto_10

    .line 305
    :cond_13
    :goto_11
    if-eqz v8, :cond_15

    .line 306
    .line 307
    const/16 v8, 0x8

    .line 308
    .line 309
    goto :goto_12

    .line 310
    :cond_14
    const/4 v4, 0x0

    .line 311
    :cond_15
    const/4 v8, 0x0

    .line 312
    :goto_12
    const-wide/16 v38, 0x804

    .line 313
    .line 314
    and-long v40, v2, v38

    .line 315
    .line 316
    cmp-long v15, v40, v21

    .line 317
    .line 318
    if-eqz v15, :cond_19

    .line 319
    .line 320
    if-eqz v15, :cond_17

    .line 321
    .line 322
    if-eqz v6, :cond_16

    .line 323
    .line 324
    const-wide/32 v40, 0x80000

    .line 325
    .line 326
    .line 327
    :goto_13
    or-long v2, v2, v40

    .line 328
    .line 329
    goto :goto_14

    .line 330
    :cond_16
    const-wide/32 v40, 0x40000

    .line 331
    .line 332
    .line 333
    goto :goto_13

    .line 334
    :cond_17
    :goto_14
    if-eqz v6, :cond_18

    .line 335
    .line 336
    goto :goto_15

    .line 337
    :cond_18
    const/16 v6, 0x8

    .line 338
    .line 339
    goto :goto_16

    .line 340
    :cond_19
    :goto_15
    const/4 v6, 0x0

    .line 341
    :goto_16
    const-wide/16 v40, 0x849

    .line 342
    .line 343
    and-long v42, v2, v40

    .line 344
    .line 345
    cmp-long v15, v42, v21

    .line 346
    .line 347
    const-wide/16 v42, 0x809

    .line 348
    .line 349
    const-wide/32 v44, 0x100000

    .line 350
    .line 351
    .line 352
    if-eqz v15, :cond_1c

    .line 353
    .line 354
    if-eqz v15, :cond_1b

    .line 355
    .line 356
    if-eqz v7, :cond_1a

    .line 357
    .line 358
    const-wide/32 v46, 0x200000

    .line 359
    .line 360
    .line 361
    or-long v2, v2, v46

    .line 362
    .line 363
    goto :goto_17

    .line 364
    :cond_1a
    or-long v2, v2, v44

    .line 365
    .line 366
    :cond_1b
    :goto_17
    and-long v46, v2, v42

    .line 367
    .line 368
    cmp-long v15, v46, v21

    .line 369
    .line 370
    if-eqz v15, :cond_1c

    .line 371
    .line 372
    invoke-static {v9, v7}, Lq8/H7;->P(Lcom/apple/android/music/model/CollectionItemView;Z)F

    .line 373
    .line 374
    .line 375
    move-result v15

    .line 376
    goto :goto_18

    .line 377
    :cond_1c
    const/4 v15, 0x0

    .line 378
    :goto_18
    and-long v44, v2, v44

    .line 379
    .line 380
    cmp-long v29, v44, v21

    .line 381
    .line 382
    move/from16 v44, v10

    .line 383
    .line 384
    const/4 v10, 0x2

    .line 385
    if-eqz v29, :cond_22

    .line 386
    .line 387
    if-eqz v9, :cond_1d

    .line 388
    .line 389
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 390
    .line 391
    .line 392
    move-result v46

    .line 393
    move-wide/from16 v55, v2

    .line 394
    .line 395
    move/from16 v2, v46

    .line 396
    .line 397
    move-wide/from16 v46, v55

    .line 398
    .line 399
    goto :goto_19

    .line 400
    :cond_1d
    move-wide/from16 v46, v2

    .line 401
    .line 402
    const/4 v2, 0x0

    .line 403
    :goto_19
    if-ne v2, v10, :cond_1e

    .line 404
    .line 405
    const/4 v2, 0x1

    .line 406
    goto :goto_1a

    .line 407
    :cond_1e
    const/4 v2, 0x0

    .line 408
    :goto_1a
    if-eqz v29, :cond_20

    .line 409
    .line 410
    if-eqz v2, :cond_1f

    .line 411
    .line 412
    const-wide/32 v48, 0x20000

    .line 413
    .line 414
    .line 415
    :goto_1b
    or-long v46, v46, v48

    .line 416
    .line 417
    goto :goto_1c

    .line 418
    :cond_1f
    const-wide/32 v48, 0x10000

    .line 419
    .line 420
    .line 421
    goto :goto_1b

    .line 422
    :cond_20
    :goto_1c
    if-eqz v2, :cond_21

    .line 423
    .line 424
    const/4 v2, 0x0

    .line 425
    goto :goto_1d

    .line 426
    :cond_21
    const/4 v2, 0x4

    .line 427
    :goto_1d
    move/from16 v29, v2

    .line 428
    .line 429
    move-wide/from16 v2, v46

    .line 430
    .line 431
    goto :goto_1e

    .line 432
    :cond_22
    move-wide/from16 v46, v2

    .line 433
    .line 434
    const/16 v29, 0x0

    .line 435
    .line 436
    :goto_1e
    and-long v24, v2, v24

    .line 437
    .line 438
    cmp-long v24, v24, v21

    .line 439
    .line 440
    if-eqz v24, :cond_25

    .line 441
    .line 442
    if-eqz v28, :cond_23

    .line 443
    .line 444
    const-string v13, ""

    .line 445
    .line 446
    :cond_23
    if-eqz v27, :cond_24

    .line 447
    .line 448
    const-string v12, ""

    .line 449
    .line 450
    :cond_24
    invoke-static {v13}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 451
    .line 452
    .line 453
    move-result-object v13

    .line 454
    invoke-static {v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 455
    .line 456
    .line 457
    move-result-object v12

    .line 458
    goto :goto_1f

    .line 459
    :cond_25
    const/4 v12, 0x0

    .line 460
    const/4 v13, 0x0

    .line 461
    :goto_1f
    and-long v27, v2, v40

    .line 462
    .line 463
    cmp-long v25, v27, v21

    .line 464
    .line 465
    if-eqz v25, :cond_27

    .line 466
    .line 467
    if-eqz v7, :cond_26

    .line 468
    .line 469
    const/16 v16, 0x8

    .line 470
    .line 471
    goto :goto_20

    .line 472
    :cond_26
    move/from16 v16, v29

    .line 473
    .line 474
    goto :goto_20

    .line 475
    :cond_27
    const/16 v16, 0x0

    .line 476
    .line 477
    :goto_20
    and-long v27, v2, v38

    .line 478
    .line 479
    cmp-long v7, v27, v21

    .line 480
    .line 481
    if-eqz v7, :cond_28

    .line 482
    .line 483
    iget-object v7, v1, Lq8/Z7;->X:Landroid/widget/ImageView;

    .line 484
    .line 485
    invoke-virtual {v7, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 486
    .line 487
    .line 488
    :cond_28
    and-long v6, v2, v33

    .line 489
    .line 490
    cmp-long v6, v6, v21

    .line 491
    .line 492
    if-eqz v6, :cond_29

    .line 493
    .line 494
    iget-object v6, v1, Lq8/Z7;->Y:Landroid/view/View;

    .line 495
    .line 496
    invoke-virtual {v6, v8}, Landroid/view/View;->setVisibility(I)V

    .line 497
    .line 498
    .line 499
    :cond_29
    if-eqz v24, :cond_2e

    .line 500
    .line 501
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 502
    .line 503
    check-cast v6, Lq8/w0;

    .line 504
    .line 505
    iget-object v7, v1, Lq8/Z7;->Y:Landroid/view/View;

    .line 506
    .line 507
    move-object v8, v13

    .line 508
    const/4 v13, 0x0

    .line 509
    move/from16 v23, v14

    .line 510
    .line 511
    const/4 v14, 0x0

    .line 512
    move-object/from16 v24, v8

    .line 513
    .line 514
    const/4 v8, 0x0

    .line 515
    move/from16 v27, v10

    .line 516
    .line 517
    const/4 v10, 0x0

    .line 518
    move/from16 v28, v11

    .line 519
    .line 520
    const/4 v11, 0x0

    .line 521
    move-object/from16 v29, v12

    .line 522
    .line 523
    const/4 v12, 0x0

    .line 524
    move/from16 v33, v15

    .line 525
    .line 526
    const/4 v15, 0x0

    .line 527
    move/from16 v34, v16

    .line 528
    .line 529
    const/16 v16, 0x0

    .line 530
    .line 531
    move-wide/from16 v38, v2

    .line 532
    .line 533
    move/from16 v3, v23

    .line 534
    .line 535
    move-object/from16 v53, v24

    .line 536
    .line 537
    move/from16 v2, v28

    .line 538
    .line 539
    move-object/from16 v52, v29

    .line 540
    .line 541
    move/from16 v51, v33

    .line 542
    .line 543
    move/from16 v54, v34

    .line 544
    .line 545
    move/from16 v50, v44

    .line 546
    .line 547
    move/from16 v23, v0

    .line 548
    .line 549
    move/from16 v0, v27

    .line 550
    .line 551
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 552
    .line 553
    .line 554
    iget-object v6, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 555
    .line 556
    sget v7, Lq8/H7;->c:I

    .line 557
    .line 558
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 559
    .line 560
    .line 561
    move-result v7

    .line 562
    const v8, 0x7f0701c8

    .line 563
    .line 564
    .line 565
    const/4 v10, 0x6

    .line 566
    const v11, 0x7f0701cc

    .line 567
    .line 568
    .line 569
    if-eq v7, v0, :cond_2a

    .line 570
    .line 571
    const/4 v12, 0x4

    .line 572
    if-eq v7, v12, :cond_2a

    .line 573
    .line 574
    if-eq v7, v10, :cond_2b

    .line 575
    .line 576
    :cond_2a
    move v7, v11

    .line 577
    goto :goto_21

    .line 578
    :cond_2b
    move v7, v8

    .line 579
    :goto_21
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 580
    .line 581
    .line 582
    move-result-object v12

    .line 583
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 584
    .line 585
    .line 586
    move-result-object v12

    .line 587
    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 588
    .line 589
    .line 590
    move-result v7

    .line 591
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 592
    .line 593
    .line 594
    move-result-object v12

    .line 595
    float-to-int v7, v7

    .line 596
    iput v7, v12, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 597
    .line 598
    invoke-virtual {v6, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 599
    .line 600
    .line 601
    iget-object v6, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 602
    .line 603
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 604
    .line 605
    .line 606
    move-result v7

    .line 607
    if-eq v7, v0, :cond_2c

    .line 608
    .line 609
    const/4 v12, 0x4

    .line 610
    if-eq v7, v12, :cond_2c

    .line 611
    .line 612
    if-eq v7, v10, :cond_2d

    .line 613
    .line 614
    :cond_2c
    move v8, v11

    .line 615
    :cond_2d
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 616
    .line 617
    .line 618
    move-result-object v0

    .line 619
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 620
    .line 621
    .line 622
    move-result-object v0

    .line 623
    invoke-virtual {v0, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 624
    .line 625
    .line 626
    move-result v0

    .line 627
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 628
    .line 629
    .line 630
    move-result-object v7

    .line 631
    float-to-int v0, v0

    .line 632
    iput v0, v7, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 633
    .line 634
    invoke-virtual {v6, v7}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 635
    .line 636
    .line 637
    iget-object v0, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 638
    .line 639
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 640
    .line 641
    .line 642
    iget-object v0, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 643
    .line 644
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 645
    .line 646
    .line 647
    iget-object v0, v1, Lq8/a8;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 648
    .line 649
    move-object/from16 v12, v52

    .line 650
    .line 651
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 652
    .line 653
    .line 654
    iget-object v0, v1, Lq8/a8;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 655
    .line 656
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 657
    .line 658
    .line 659
    iget-object v0, v1, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 660
    .line 661
    invoke-static {v0, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 662
    .line 663
    .line 664
    iget-object v0, v1, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 665
    .line 666
    invoke-static {v0, v9}, Lq8/G0;->C(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 667
    .line 668
    .line 669
    iget-object v0, v1, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 670
    .line 671
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 672
    .line 673
    .line 674
    iget-object v0, v1, Lq8/a8;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 675
    .line 676
    move-object/from16 v8, v53

    .line 677
    .line 678
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 679
    .line 680
    .line 681
    iget-object v0, v1, Lq8/a8;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 682
    .line 683
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 684
    .line 685
    .line 686
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 687
    .line 688
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 693
    .line 694
    check-cast v2, Lq8/w0;

    .line 695
    .line 696
    iget-object v2, v1, Lq8/a8;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 697
    .line 698
    invoke-virtual {v0, v2, v9}, Lq8/W2;->J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 699
    .line 700
    .line 701
    goto :goto_22

    .line 702
    :cond_2e
    move/from16 v23, v0

    .line 703
    .line 704
    move-wide/from16 v38, v2

    .line 705
    .line 706
    move/from16 v51, v15

    .line 707
    .line 708
    move/from16 v54, v16

    .line 709
    .line 710
    move/from16 v50, v44

    .line 711
    .line 712
    :goto_22
    if-eqz v25, :cond_2f

    .line 713
    .line 714
    iget-object v0, v1, Lq8/Z7;->Z:Landroid/widget/ImageView;

    .line 715
    .line 716
    move/from16 v2, v54

    .line 717
    .line 718
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 719
    .line 720
    .line 721
    :cond_2f
    const-wide/16 v2, 0x800

    .line 722
    .line 723
    and-long v2, v38, v2

    .line 724
    .line 725
    cmp-long v0, v2, v21

    .line 726
    .line 727
    if-eqz v0, :cond_30

    .line 728
    .line 729
    iget-object v0, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 730
    .line 731
    const/4 v2, 0x1

    .line 732
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setSmallBadgeSize(Z)V

    .line 733
    .line 734
    .line 735
    iget-object v0, v1, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 736
    .line 737
    iget-object v2, v1, Lq8/a8;->n0:LU8/b;

    .line 738
    .line 739
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 740
    .line 741
    .line 742
    iget-object v0, v1, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 743
    .line 744
    iget-object v2, v1, Lq8/a8;->o0:LU8/c;

    .line 745
    .line 746
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 747
    .line 748
    .line 749
    :cond_30
    and-long v2, v38, v17

    .line 750
    .line 751
    cmp-long v0, v2, v21

    .line 752
    .line 753
    if-eqz v0, :cond_31

    .line 754
    .line 755
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 756
    .line 757
    move-object v6, v0

    .line 758
    check-cast v6, Lq8/w0;

    .line 759
    .line 760
    iget-object v7, v1, Lq8/Z7;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 761
    .line 762
    const/4 v13, 0x0

    .line 763
    const/4 v14, 0x0

    .line 764
    const/4 v10, 0x0

    .line 765
    const/4 v11, 0x0

    .line 766
    const/4 v15, 0x0

    .line 767
    const/16 v16, 0x0

    .line 768
    .line 769
    move-object/from16 v8, v30

    .line 770
    .line 771
    move-object/from16 v12, v31

    .line 772
    .line 773
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 774
    .line 775
    .line 776
    :cond_31
    and-long v2, v38, v35

    .line 777
    .line 778
    cmp-long v0, v2, v21

    .line 779
    .line 780
    if-eqz v0, :cond_32

    .line 781
    .line 782
    iget-object v0, v1, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 783
    .line 784
    invoke-static {v0, v4}, LI2/f;->f(Landroid/view/View;F)V

    .line 785
    .line 786
    .line 787
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 788
    .line 789
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 790
    .line 791
    .line 792
    move-result-object v0

    .line 793
    iget-object v2, v1, Lq8/Z7;->b0:Landroid/view/View;

    .line 794
    .line 795
    move/from16 v3, v23

    .line 796
    .line 797
    const/4 v4, 0x0

    .line 798
    invoke-interface {v0, v3, v2, v4}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 799
    .line 800
    .line 801
    :cond_32
    and-long v2, v38, v42

    .line 802
    .line 803
    cmp-long v0, v2, v21

    .line 804
    .line 805
    if-eqz v0, :cond_33

    .line 806
    .line 807
    iget-object v0, v1, Lq8/a8;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 808
    .line 809
    move/from16 v15, v51

    .line 810
    .line 811
    invoke-static {v0, v15}, LI2/f;->c(Landroid/view/View;F)V

    .line 812
    .line 813
    .line 814
    :cond_33
    const-wide/16 v2, 0xa01

    .line 815
    .line 816
    and-long v2, v38, v2

    .line 817
    .line 818
    cmp-long v0, v2, v21

    .line 819
    .line 820
    if-eqz v0, :cond_34

    .line 821
    .line 822
    iget-object v0, v1, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 823
    .line 824
    move-object/from16 v5, v32

    .line 825
    .line 826
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 827
    .line 828
    .line 829
    goto :goto_23

    .line 830
    :cond_34
    move-object/from16 v5, v32

    .line 831
    .line 832
    :goto_23
    and-long v2, v38, v19

    .line 833
    .line 834
    cmp-long v0, v2, v21

    .line 835
    .line 836
    if-eqz v0, :cond_35

    .line 837
    .line 838
    iget-object v0, v1, Lq8/a8;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 839
    .line 840
    move/from16 v10, v50

    .line 841
    .line 842
    invoke-static {v0, v10, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 843
    .line 844
    .line 845
    :cond_35
    return-void

    .line 846
    :catchall_0
    move-exception v0

    .line 847
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 848
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/a8;->p0:J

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
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/a8;->p0:J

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

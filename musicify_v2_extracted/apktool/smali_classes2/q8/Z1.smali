.class public final Lq8/Z1;
.super Lq8/Y1;
.source "MusicApp"


# static fields
.field public static final j0:Landroidx/databinding/ViewDataBinding$f;

.field public static final k0:Landroid/util/SparseIntArray;


# instance fields
.field public i0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Z1;->j0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "calendar_badge_large"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x5

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d0162

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x1

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Landroid/util/SparseIntArray;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lq8/Z1;->k0:Landroid/util/SparseIntArray;

    .line 38
    .line 39
    const v1, 0x7f0a0352

    .line 40
    .line 41
    .line 42
    const/4 v2, 0x6

    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a076c

    .line 47
    .line 48
    .line 49
    const/4 v2, 0x7

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 51
    .line 52
    .line 53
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
    check-cast p3, Lq8/z1;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Z1;->i0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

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
    iput-object p2, p0, Lq8/Y1;->h0:Ljava/lang/Integer;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Z1;->i0:J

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
    const/16 v1, 0x67

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Y1;->g0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Z1;->i0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x1b9

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Y1;->d0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x8

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Z1;->i0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0x1a8

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Y1;->e0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x10

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Z1;->i0:J

    .line 98
    .line 99
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 104
    .line 105
    .line 106
    return v0

    .line 107
    :catchall_3
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 109
    throw p1

    .line 110
    :cond_3
    const/16 v1, 0x127

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/Y1;->f0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/Z1;->i0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x20

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/Z1;->i0:J

    .line 125
    .line 126
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 127
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :catchall_4
    move-exception p1

    .line 135
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 136
    throw p1

    .line 137
    :cond_4
    const/4 p0, 0x0

    .line 138
    return p0
.end method

.method public final l()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Z1;->i0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Z1;->i0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Y1;->h0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Y1;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Y1;->d0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Y1;->e0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Y1;->f0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v10, 0x42

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x0

    .line 28
    if-eqz v12, :cond_3

    .line 29
    .line 30
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_0

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move v0, v13

    .line 39
    :goto_0
    if-eqz v12, :cond_2

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const-wide/16 v14, 0x100

    .line 44
    .line 45
    :goto_1
    or-long/2addr v2, v14

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    const-wide/16 v14, 0x80

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    :goto_2
    if-eqz v0, :cond_3

    .line 51
    .line 52
    const/16 v13, 0x8

    .line 53
    .line 54
    :cond_3
    const-wide/16 v14, 0x44

    .line 55
    .line 56
    and-long/2addr v14, v2

    .line 57
    cmp-long v0, v14, v4

    .line 58
    .line 59
    const-wide/16 v14, 0x48

    .line 60
    .line 61
    and-long/2addr v14, v2

    .line 62
    cmp-long v12, v14, v4

    .line 63
    .line 64
    const-wide/16 v14, 0x50

    .line 65
    .line 66
    and-long/2addr v14, v2

    .line 67
    cmp-long v14, v14, v4

    .line 68
    .line 69
    const-wide/16 v15, 0x60

    .line 70
    .line 71
    and-long/2addr v15, v2

    .line 72
    cmp-long v15, v15, v4

    .line 73
    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 77
    .line 78
    invoke-virtual {v0, v6}, Lq8/z1;->p0(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_4
    const-wide/16 v16, 0x40

    .line 82
    .line 83
    and-long v16, v2, v16

    .line 84
    .line 85
    cmp-long v0, v16, v4

    .line 86
    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 90
    .line 91
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 92
    .line 93
    move-wide/from16 v16, v4

    .line 94
    .line 95
    const v4, 0x7f0603f0

    .line 96
    .line 97
    .line 98
    invoke-static {v6, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-virtual {v0, v4}, Lq8/z1;->o0(I)V

    .line 103
    .line 104
    .line 105
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 106
    .line 107
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 108
    .line 109
    const v5, 0x7f06010f

    .line 110
    .line 111
    .line 112
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    invoke-virtual {v0, v4}, Lq8/z1;->q0(I)V

    .line 117
    .line 118
    .line 119
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 120
    .line 121
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 122
    .line 123
    const v5, 0x7f060081

    .line 124
    .line 125
    .line 126
    invoke-static {v4, v5}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    invoke-virtual {v0, v4}, Lq8/z1;->s0(I)V

    .line 131
    .line 132
    .line 133
    goto :goto_3

    .line 134
    :cond_5
    move-wide/from16 v16, v4

    .line 135
    .line 136
    :goto_3
    if-eqz v15, :cond_6

    .line 137
    .line 138
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 139
    .line 140
    invoke-virtual {v0, v9}, Lq8/z1;->r0(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    and-long/2addr v2, v10

    .line 144
    cmp-long v0, v2, v16

    .line 145
    .line 146
    if-eqz v0, :cond_7

    .line 147
    .line 148
    iget-object v0, v1, Lq8/Y1;->Y:Landroid/view/View;

    .line 149
    .line 150
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 151
    .line 152
    .line 153
    :cond_7
    if-eqz v14, :cond_8

    .line 154
    .line 155
    iget-object v0, v1, Lq8/Y1;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 156
    .line 157
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 158
    .line 159
    .line 160
    :cond_8
    if-eqz v12, :cond_9

    .line 161
    .line 162
    iget-object v0, v1, Lq8/Y1;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 163
    .line 164
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 165
    .line 166
    .line 167
    :cond_9
    iget-object v0, v1, Lq8/Y1;->X:Lq8/z1;

    .line 168
    .line 169
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :catchall_0
    move-exception v0

    .line 174
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 175
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Z1;->i0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object p0, p0, Lq8/Y1;->X:Lq8/z1;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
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
    iput-wide v0, p0, Lq8/Z1;->i0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Y1;->X:Lq8/z1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method

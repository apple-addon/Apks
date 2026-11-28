.class public final Lq8/he;
.super Lq8/ge;
.source "MusicApp"


# static fields
.field public static final g0:Landroid/util/SparseIntArray;


# instance fields
.field public f0:J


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
    sput-object v0, Lq8/he;->g0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0630

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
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
    const/16 v0, 0xba

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xe0

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput-boolean p1, p0, Lq8/ge;->e0:Z

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/he;->f0:J

    .line 26
    .line 27
    const-wide/16 v2, 0x2

    .line 28
    .line 29
    or-long/2addr p1, v2

    .line 30
    iput-wide p1, p0, Lq8/he;->f0:J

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
    :cond_1
    const/16 v0, 0xbe

    .line 44
    .line 45
    if-ne v0, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/String;

    .line 48
    .line 49
    iput-object p2, p0, Lq8/ge;->c0:Ljava/lang/String;

    .line 50
    .line 51
    monitor-enter p0

    .line 52
    :try_start_2
    iget-wide p1, p0, Lq8/he;->f0:J

    .line 53
    .line 54
    const-wide/16 v2, 0x4

    .line 55
    .line 56
    or-long/2addr p1, v2

    .line 57
    iput-wide p1, p0, Lq8/he;->f0:J

    .line 58
    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 60
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 64
    .line 65
    .line 66
    return v1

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
    const/16 v0, 0xdf

    .line 71
    .line 72
    if-ne v0, p1, :cond_3

    .line 73
    .line 74
    check-cast p2, Ljava/lang/Boolean;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    iput-boolean p1, p0, Lq8/ge;->d0:Z

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/he;->f0:J

    .line 84
    .line 85
    const-wide/16 v2, 0x8

    .line 86
    .line 87
    or-long/2addr p1, v2

    .line 88
    iput-wide p1, p0, Lq8/he;->f0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v1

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
    const/16 v0, 0x1a

    .line 102
    .line 103
    if-ne v0, p1, :cond_4

    .line 104
    .line 105
    check-cast p2, Ljava/lang/String;

    .line 106
    .line 107
    return v1

    .line 108
    :cond_4
    const/16 v0, 0x1b9

    .line 109
    .line 110
    if-ne v0, p1, :cond_5

    .line 111
    .line 112
    check-cast p2, Ljava/lang/String;

    .line 113
    .line 114
    iput-object p2, p0, Lq8/ge;->a0:Ljava/lang/String;

    .line 115
    .line 116
    monitor-enter p0

    .line 117
    :try_start_6
    iget-wide p1, p0, Lq8/he;->f0:J

    .line 118
    .line 119
    const-wide/16 v2, 0x20

    .line 120
    .line 121
    or-long/2addr p1, v2

    .line 122
    iput-wide p1, p0, Lq8/he;->f0:J

    .line 123
    .line 124
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 125
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 129
    .line 130
    .line 131
    return v1

    .line 132
    :catchall_3
    move-exception p1

    .line 133
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 134
    throw p1

    .line 135
    :cond_5
    const/16 v0, 0x1a8

    .line 136
    .line 137
    if-ne v0, p1, :cond_6

    .line 138
    .line 139
    check-cast p2, Ljava/lang/String;

    .line 140
    .line 141
    iput-object p2, p0, Lq8/ge;->b0:Ljava/lang/String;

    .line 142
    .line 143
    monitor-enter p0

    .line 144
    :try_start_8
    iget-wide p1, p0, Lq8/he;->f0:J

    .line 145
    .line 146
    const-wide/16 v2, 0x40

    .line 147
    .line 148
    or-long/2addr p1, v2

    .line 149
    iput-wide p1, p0, Lq8/he;->f0:J

    .line 150
    .line 151
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 152
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 156
    .line 157
    .line 158
    return v1

    .line 159
    :catchall_4
    move-exception p1

    .line 160
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 161
    throw p1

    .line 162
    :cond_6
    const/4 p0, 0x0

    .line 163
    return p0
.end method

.method public final l()V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/he;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/he;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/ge;->e0:Z

    .line 12
    .line 13
    iget-object v8, v1, Lq8/ge;->c0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v6, v1, Lq8/ge;->d0:Z

    .line 16
    .line 17
    iget-object v7, v1, Lq8/ge;->a0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/ge;->b0:Ljava/lang/String;

    .line 20
    .line 21
    const-wide/16 v10, 0xaa

    .line 22
    .line 23
    and-long/2addr v10, v2

    .line 24
    cmp-long v10, v10, v4

    .line 25
    .line 26
    const-wide/16 v11, 0x84

    .line 27
    .line 28
    and-long/2addr v11, v2

    .line 29
    cmp-long v11, v11, v4

    .line 30
    .line 31
    const-wide/16 v12, 0xc0

    .line 32
    .line 33
    and-long/2addr v12, v2

    .line 34
    cmp-long v12, v12, v4

    .line 35
    .line 36
    if-eqz v12, :cond_0

    .line 37
    .line 38
    iget-object v12, v1, Lq8/ge;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-static {v12, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    const-wide/16 v12, 0xa0

    .line 44
    .line 45
    and-long/2addr v12, v2

    .line 46
    cmp-long v9, v12, v4

    .line 47
    .line 48
    if-eqz v9, :cond_1

    .line 49
    .line 50
    iget-object v9, v1, Lq8/ge;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    invoke-static {v9, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    if-eqz v10, :cond_2

    .line 56
    .line 57
    iget-object v9, v1, Lq8/ge;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    invoke-static {v9, v6, v0, v7}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    const-wide/16 v6, 0x80

    .line 63
    .line 64
    and-long/2addr v2, v6

    .line 65
    cmp-long v0, v2, v4

    .line 66
    .line 67
    if-eqz v0, :cond_3

    .line 68
    .line 69
    iget-object v0, v1, Lq8/ge;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 70
    .line 71
    const v2, 0x3fe38e39

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 75
    .line 76
    .line 77
    :cond_3
    if-eqz v11, :cond_4

    .line 78
    .line 79
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 80
    .line 81
    move-object v6, v0

    .line 82
    check-cast v6, Lq8/w0;

    .line 83
    .line 84
    iget-object v7, v1, Lq8/ge;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 85
    .line 86
    sget-object v12, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 87
    .line 88
    const/4 v13, 0x0

    .line 89
    const/4 v14, 0x0

    .line 90
    const/4 v9, 0x0

    .line 91
    const/4 v10, 0x0

    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 97
    .line 98
    .line 99
    :cond_4
    return-void

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 102
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/he;->f0:J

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
    iput-wide v0, p0, Lq8/he;->f0:J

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

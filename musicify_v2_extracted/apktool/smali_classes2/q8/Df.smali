.class public final Lq8/Df;
.super Lq8/Cf;
.source "MusicApp"


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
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
    sput-object v0, Lq8/Df;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a06c3

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0a22

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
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
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xbe

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Cf;->d0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Df;->h0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Df;->h0:J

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
    const/16 v1, 0x1a8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Cf;->f0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Df;->h0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Df;->h0:J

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
    const/16 v1, 0x64

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Cf;->g0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Df;->h0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Df;->h0:J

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
    const/16 v1, 0x1b9

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Cf;->e0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Df;->h0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Df;->h0:J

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
    const/4 p0, 0x0

    .line 111
    return p0
.end method

.method public final l()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Df;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Df;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/Cf;->d0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v1, Lq8/Cf;->f0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/Cf;->g0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/Cf;->e0:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x12

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x1

    .line 26
    const/4 v13, 0x0

    .line 27
    if-eqz v11, :cond_4

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    move v14, v12

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v14, v13

    .line 34
    :goto_0
    if-eqz v11, :cond_2

    .line 35
    .line 36
    if-eqz v14, :cond_1

    .line 37
    .line 38
    const-wide/16 v15, 0x140

    .line 39
    .line 40
    :goto_1
    or-long/2addr v2, v15

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    const-wide/16 v15, 0xa0

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    :goto_2
    if-eqz v14, :cond_3

    .line 46
    .line 47
    const/16 v11, 0x8

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move v11, v13

    .line 51
    goto :goto_3

    .line 52
    :cond_4
    move v11, v13

    .line 53
    move v14, v11

    .line 54
    :goto_3
    const-wide/16 v15, 0x14

    .line 55
    .line 56
    and-long v17, v2, v15

    .line 57
    .line 58
    cmp-long v17, v17, v4

    .line 59
    .line 60
    if-eqz v17, :cond_8

    .line 61
    .line 62
    if-nez v6, :cond_5

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_5
    move v12, v13

    .line 66
    :goto_4
    if-eqz v17, :cond_6

    .line 67
    .line 68
    if-eqz v12, :cond_7

    .line 69
    .line 70
    const-wide/16 v17, 0x400

    .line 71
    .line 72
    :goto_5
    or-long v2, v2, v17

    .line 73
    .line 74
    :cond_6
    move v13, v12

    .line 75
    goto :goto_6

    .line 76
    :cond_7
    const-wide/16 v17, 0x200

    .line 77
    .line 78
    goto :goto_5

    .line 79
    :cond_8
    :goto_6
    const-wide/16 v17, 0x18

    .line 80
    .line 81
    and-long v17, v2, v17

    .line 82
    .line 83
    cmp-long v12, v17, v4

    .line 84
    .line 85
    and-long/2addr v9, v2

    .line 86
    cmp-long v9, v9, v4

    .line 87
    .line 88
    const/4 v10, 0x0

    .line 89
    if-eqz v9, :cond_a

    .line 90
    .line 91
    if-eqz v14, :cond_9

    .line 92
    .line 93
    const-string v0, ""

    .line 94
    .line 95
    :cond_9
    invoke-static {v0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    goto :goto_7

    .line 100
    :cond_a
    move-object v0, v10

    .line 101
    :goto_7
    and-long v14, v2, v15

    .line 102
    .line 103
    cmp-long v14, v14, v4

    .line 104
    .line 105
    if-eqz v14, :cond_c

    .line 106
    .line 107
    if-eqz v13, :cond_b

    .line 108
    .line 109
    const-string v6, ""

    .line 110
    .line 111
    :cond_b
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 112
    .line 113
    .line 114
    move-result-object v10

    .line 115
    :cond_c
    if-eqz v14, :cond_d

    .line 116
    .line 117
    iget-object v6, v1, Lq8/Cf;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    invoke-static {v6, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    :cond_d
    if-eqz v9, :cond_e

    .line 123
    .line 124
    iget-object v6, v1, Lq8/Cf;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 125
    .line 126
    invoke-static {v6, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    iget-object v0, v1, Lq8/Cf;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 130
    .line 131
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 132
    .line 133
    .line 134
    :cond_e
    if-eqz v12, :cond_f

    .line 135
    .line 136
    iget-object v0, v1, Lq8/Cf;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 137
    .line 138
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    :cond_f
    const-wide/16 v6, 0x11

    .line 142
    .line 143
    and-long/2addr v2, v6

    .line 144
    cmp-long v0, v2, v4

    .line 145
    .line 146
    if-eqz v0, :cond_10

    .line 147
    .line 148
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 149
    .line 150
    move-object v6, v0

    .line 151
    check-cast v6, Lq8/w0;

    .line 152
    .line 153
    iget-object v7, v1, Lq8/Cf;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 154
    .line 155
    sget-object v12, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 156
    .line 157
    const/4 v13, 0x0

    .line 158
    const/4 v14, 0x0

    .line 159
    const/4 v9, 0x0

    .line 160
    const/4 v10, 0x0

    .line 161
    const/4 v11, 0x0

    .line 162
    const/4 v15, 0x0

    .line 163
    const/16 v16, 0x1

    .line 164
    .line 165
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 166
    .line 167
    .line 168
    :cond_10
    return-void

    .line 169
    :catchall_0
    move-exception v0

    .line 170
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 171
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Df;->h0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Df;->h0:J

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

.class public final Lq8/E;
.super Lq8/o;
.source "MusicApp"


# static fields
.field public static final c0:Landroid/util/SparseIntArray;


# instance fields
.field public b0:J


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
    sput-object v0, Lq8/E;->c0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0697

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x2

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0182

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x3

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0178

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x4

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a0698

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x5

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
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
    const/16 v1, 0xc9

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/o;->a0:Ljava/io/Serializable;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/E;->b0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/E;->b0:J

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
    const/16 v1, 0xc8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/o;->Z:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/E;->b0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/E;->b0:J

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
    const/16 v1, 0xc7

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/o;->Y:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/E;->b0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/E;->b0:J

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
    const/4 p0, 0x0

    .line 84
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
    iget-wide v2, v1, Lq8/E;->b0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/E;->b0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/o;->a0:Ljava/io/Serializable;

    .line 12
    .line 13
    check-cast v0, Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/o;->Z:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v6, Ljava/lang/String;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/o;->Y:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v7, Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v8, 0xf

    .line 24
    .line 25
    and-long v10, v2, v8

    .line 26
    .line 27
    cmp-long v10, v10, v4

    .line 28
    .line 29
    const-wide/16 v11, 0x20

    .line 30
    .line 31
    const/4 v13, 0x1

    .line 32
    const/4 v14, 0x0

    .line 33
    if-eqz v10, :cond_2

    .line 34
    .line 35
    if-eqz v7, :cond_0

    .line 36
    .line 37
    move v15, v13

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move v15, v14

    .line 40
    :goto_0
    if-eqz v10, :cond_3

    .line 41
    .line 42
    if-eqz v15, :cond_1

    .line 43
    .line 44
    or-long/2addr v2, v11

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const-wide/16 v16, 0x10

    .line 47
    .line 48
    or-long v2, v2, v16

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move v15, v14

    .line 52
    :cond_3
    :goto_1
    and-long v10, v2, v11

    .line 53
    .line 54
    cmp-long v10, v10, v4

    .line 55
    .line 56
    if-eqz v10, :cond_4

    .line 57
    .line 58
    if-eqz v6, :cond_4

    .line 59
    .line 60
    move v10, v13

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    move v10, v14

    .line 63
    :goto_2
    and-long v11, v2, v8

    .line 64
    .line 65
    cmp-long v11, v11, v4

    .line 66
    .line 67
    const-wide/16 v16, 0x200

    .line 68
    .line 69
    if-eqz v11, :cond_7

    .line 70
    .line 71
    if-eqz v15, :cond_5

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_5
    move v10, v14

    .line 75
    :goto_3
    if-eqz v11, :cond_8

    .line 76
    .line 77
    if-eqz v10, :cond_6

    .line 78
    .line 79
    or-long v2, v2, v16

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_6
    const-wide/16 v11, 0x100

    .line 83
    .line 84
    or-long/2addr v2, v11

    .line 85
    goto :goto_4

    .line 86
    :cond_7
    move v10, v14

    .line 87
    :cond_8
    :goto_4
    and-long v11, v2, v16

    .line 88
    .line 89
    cmp-long v11, v11, v4

    .line 90
    .line 91
    if-eqz v11, :cond_9

    .line 92
    .line 93
    if-eqz v0, :cond_9

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_9
    move v13, v14

    .line 97
    :goto_5
    and-long v11, v2, v8

    .line 98
    .line 99
    cmp-long v11, v11, v4

    .line 100
    .line 101
    const-wide/16 v15, 0x80

    .line 102
    .line 103
    if-eqz v11, :cond_c

    .line 104
    .line 105
    if-eqz v10, :cond_a

    .line 106
    .line 107
    move v14, v13

    .line 108
    :cond_a
    if-eqz v11, :cond_c

    .line 109
    .line 110
    if-eqz v14, :cond_b

    .line 111
    .line 112
    or-long/2addr v2, v15

    .line 113
    goto :goto_6

    .line 114
    :cond_b
    const-wide/16 v10, 0x40

    .line 115
    .line 116
    or-long/2addr v2, v10

    .line 117
    :cond_c
    :goto_6
    and-long v10, v2, v15

    .line 118
    .line 119
    cmp-long v10, v10, v4

    .line 120
    .line 121
    const/4 v11, 0x0

    .line 122
    if-eqz v10, :cond_d

    .line 123
    .line 124
    iget-object v10, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 127
    .line 128
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 129
    .line 130
    .line 131
    move-result-object v10

    .line 132
    const v12, 0x7f140b1f

    .line 133
    .line 134
    .line 135
    filled-new-array {v7, v6, v0}, [Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {v10, v12, v0}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    goto :goto_7

    .line 144
    :cond_d
    move-object v0, v11

    .line 145
    :goto_7
    and-long/2addr v2, v8

    .line 146
    cmp-long v2, v2, v4

    .line 147
    .line 148
    if-eqz v2, :cond_f

    .line 149
    .line 150
    if-eqz v14, :cond_e

    .line 151
    .line 152
    :goto_8
    move-object v11, v0

    .line 153
    goto :goto_9

    .line 154
    :cond_e
    iget-object v0, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    const v3, 0x7f140b20

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    goto :goto_8

    .line 170
    :cond_f
    :goto_9
    if-eqz v2, :cond_10

    .line 171
    .line 172
    iget-object v0, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 175
    .line 176
    invoke-static {v0, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 177
    .line 178
    .line 179
    :cond_10
    return-void

    .line 180
    :catchall_0
    move-exception v0

    .line 181
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 182
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/E;->b0:J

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/E;->b0:J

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

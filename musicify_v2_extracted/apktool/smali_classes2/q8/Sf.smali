.class public final Lq8/Sf;
.super Lq8/Rf;
.source "MusicApp"


# static fields
.field public static final h0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public g0:J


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
    sput-object v0, Lq8/Sf;->h0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0316

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a02e4

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/Sf;->h0:Landroid/util/SparseIntArray;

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
    new-instance v1, Landroidx/databinding/p;

    .line 10
    .line 11
    const/4 v3, 0x2

    .line 12
    aget-object v3, v0, v3

    .line 13
    .line 14
    check-cast v3, Landroid/view/ViewStub;

    .line 15
    .line 16
    invoke-direct {v1, v3}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 17
    .line 18
    .line 19
    new-instance v3, Landroidx/databinding/p;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    aget-object v4, v0, v4

    .line 23
    .line 24
    check-cast v4, Landroid/view/ViewStub;

    .line 25
    .line 26
    invoke-direct {v3, v4}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 27
    .line 28
    .line 29
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/Rf;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/databinding/p;Landroidx/databinding/p;)V

    .line 30
    .line 31
    .line 32
    const-wide/16 v3, -0x1

    .line 33
    .line 34
    iput-wide v3, p0, Lq8/Sf;->g0:J

    .line 35
    .line 36
    const-class p1, Lq8/w0;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 42
    .line 43
    iput-object p0, p1, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 44
    .line 45
    iget-object p1, p0, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 46
    .line 47
    iput-object p0, p1, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    aget-object p1, v0, p1

    .line 51
    .line 52
    check-cast p1, Landroid/widget/FrameLayout;

    .line 53
    .line 54
    iput-object p1, p0, Lq8/Sf;->f0:Landroid/widget/FrameLayout;

    .line 55
    .line 56
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const p1, 0x7f0a02dc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0}, Lq8/Sf;->x()V

    .line 66
    .line 67
    .line 68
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
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Sf;->g0:J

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdb

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lq8/Rf;->b0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Sf;->g0:J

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
    const/16 v1, 0xd

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/Rf;->c0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Sf;->g0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    return v0

    .line 74
    :cond_2
    const/16 v1, 0x157

    .line 75
    .line 76
    if-ne v1, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Ljava/lang/Float;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    iput p1, p0, Lq8/Rf;->d0:F

    .line 85
    .line 86
    monitor-enter p0

    .line 87
    :try_start_4
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 88
    .line 89
    const-wide/16 v2, 0x10

    .line 90
    .line 91
    or-long/2addr p1, v2

    .line 92
    iput-wide p1, p0, Lq8/Sf;->g0:J

    .line 93
    .line 94
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 95
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 99
    .line 100
    .line 101
    return v0

    .line 102
    :catchall_2
    move-exception p1

    .line 103
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 104
    throw p1

    .line 105
    :cond_3
    const/16 v1, 0xe9

    .line 106
    .line 107
    if-ne v1, p1, :cond_4

    .line 108
    .line 109
    check-cast p2, Ljava/lang/Boolean;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :cond_4
    const/4 v1, 0x0

    .line 116
    const/16 v2, 0x5c

    .line 117
    .line 118
    if-ne v2, p1, :cond_5

    .line 119
    .line 120
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 121
    .line 122
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 123
    .line 124
    .line 125
    iput-object p2, p0, Lq8/Rf;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 126
    .line 127
    monitor-enter p0

    .line 128
    :try_start_6
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 129
    .line 130
    const-wide/16 v3, 0x1

    .line 131
    .line 132
    or-long/2addr p1, v3

    .line 133
    iput-wide p1, p0, Lq8/Sf;->g0:J

    .line 134
    .line 135
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 136
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 140
    .line 141
    .line 142
    return v0

    .line 143
    :catchall_3
    move-exception p1

    .line 144
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 145
    throw p1

    .line 146
    :cond_5
    const/16 v2, 0xca

    .line 147
    .line 148
    if-ne v2, p1, :cond_6

    .line 149
    .line 150
    check-cast p2, Ljava/lang/Boolean;

    .line 151
    .line 152
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    .line 154
    .line 155
    return v0

    .line 156
    :cond_6
    const/16 v2, 0x106

    .line 157
    .line 158
    if-ne v2, p1, :cond_7

    .line 159
    .line 160
    check-cast p2, Ljava/lang/Boolean;

    .line 161
    .line 162
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    iput-boolean p1, p0, Lq8/Rf;->e0:Z

    .line 167
    .line 168
    monitor-enter p0

    .line 169
    :try_start_8
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 170
    .line 171
    const-wide/16 v3, 0x80

    .line 172
    .line 173
    or-long/2addr p1, v3

    .line 174
    iput-wide p1, p0, Lq8/Sf;->g0:J

    .line 175
    .line 176
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 177
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 181
    .line 182
    .line 183
    return v0

    .line 184
    :catchall_4
    move-exception p1

    .line 185
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 186
    throw p1

    .line 187
    :cond_7
    const/16 v2, 0x5f

    .line 188
    .line 189
    if-ne v2, p1, :cond_8

    .line 190
    .line 191
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 192
    .line 193
    iput-object p2, p0, Lq8/Rf;->a0:Lcom/apple/android/music/common/R0;

    .line 194
    .line 195
    monitor-enter p0

    .line 196
    :try_start_a
    iget-wide p1, p0, Lq8/Sf;->g0:J

    .line 197
    .line 198
    const-wide/16 v3, 0x100

    .line 199
    .line 200
    or-long/2addr p1, v3

    .line 201
    iput-wide p1, p0, Lq8/Sf;->g0:J

    .line 202
    .line 203
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 204
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 208
    .line 209
    .line 210
    return v0

    .line 211
    :catchall_5
    move-exception p1

    .line 212
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 213
    throw p1

    .line 214
    :cond_8
    return v1
.end method

.method public final l()V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Sf;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Sf;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Rf;->b0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Rf;->c0:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/Rf;->d0:F

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Rf;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/Rf;->e0:Z

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Rf;->a0:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    const-wide/16 v11, 0x217

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/16 v14, 0x8

    .line 30
    .line 31
    const/4 v15, 0x0

    .line 32
    if-eqz v13, :cond_6

    .line 33
    .line 34
    invoke-static {v8, v0, v6, v7}, Lcom/apple/android/music/common/TrackActionButton;->j(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z

    .line 35
    .line 36
    .line 37
    move-result v16

    .line 38
    invoke-static {v8, v0, v6, v7}, Lcom/apple/android/music/common/TrackActionButton;->k(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z

    .line 39
    .line 40
    .line 41
    move-result v17

    .line 42
    if-eqz v13, :cond_1

    .line 43
    .line 44
    if-eqz v16, :cond_0

    .line 45
    .line 46
    const-wide/32 v18, 0x8000

    .line 47
    .line 48
    .line 49
    :goto_0
    or-long v2, v2, v18

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const-wide/16 v18, 0x4000

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    :goto_1
    and-long v18, v2, v11

    .line 56
    .line 57
    cmp-long v13, v18, v4

    .line 58
    .line 59
    if-eqz v13, :cond_3

    .line 60
    .line 61
    if-eqz v17, :cond_2

    .line 62
    .line 63
    const-wide/16 v18, 0x2000

    .line 64
    .line 65
    :goto_2
    or-long v2, v2, v18

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_2
    const-wide/16 v18, 0x1000

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    :goto_3
    if-eqz v16, :cond_4

    .line 72
    .line 73
    move v13, v15

    .line 74
    goto :goto_4

    .line 75
    :cond_4
    move v13, v14

    .line 76
    :goto_4
    if-eqz v17, :cond_5

    .line 77
    .line 78
    move/from16 v16, v15

    .line 79
    .line 80
    goto :goto_5

    .line 81
    :cond_5
    move/from16 v16, v14

    .line 82
    .line 83
    :goto_5
    move-wide/from16 v22, v4

    .line 84
    .line 85
    move/from16 v4, v16

    .line 86
    .line 87
    move-wide/from16 v16, v22

    .line 88
    .line 89
    goto :goto_6

    .line 90
    :cond_6
    move-wide/from16 v16, v4

    .line 91
    .line 92
    move v4, v15

    .line 93
    move v13, v4

    .line 94
    :goto_6
    const-wide/16 v18, 0x280

    .line 95
    .line 96
    and-long v20, v2, v18

    .line 97
    .line 98
    cmp-long v5, v20, v16

    .line 99
    .line 100
    if-eqz v5, :cond_9

    .line 101
    .line 102
    if-eqz v5, :cond_8

    .line 103
    .line 104
    if-eqz v9, :cond_7

    .line 105
    .line 106
    const-wide/16 v20, 0x800

    .line 107
    .line 108
    :goto_7
    or-long v2, v2, v20

    .line 109
    .line 110
    goto :goto_8

    .line 111
    :cond_7
    const-wide/16 v20, 0x400

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_8
    :goto_8
    if-eqz v9, :cond_a

    .line 115
    .line 116
    :cond_9
    move v14, v15

    .line 117
    :cond_a
    const-wide/16 v20, 0x300

    .line 118
    .line 119
    and-long v20, v2, v20

    .line 120
    .line 121
    cmp-long v5, v20, v16

    .line 122
    .line 123
    and-long/2addr v11, v2

    .line 124
    cmp-long v9, v11, v16

    .line 125
    .line 126
    if-eqz v9, :cond_c

    .line 127
    .line 128
    iget-object v9, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 129
    .line 130
    invoke-virtual {v9}, Landroidx/databinding/p;->a()Z

    .line 131
    .line 132
    .line 133
    move-result v9

    .line 134
    if-nez v9, :cond_b

    .line 135
    .line 136
    iget-object v9, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 137
    .line 138
    iget-object v9, v9, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 139
    .line 140
    invoke-virtual {v9, v4}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 141
    .line 142
    .line 143
    :cond_b
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 144
    .line 145
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    if-nez v4, :cond_c

    .line 150
    .line 151
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 152
    .line 153
    iget-object v4, v4, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 154
    .line 155
    invoke-virtual {v4, v13}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 156
    .line 157
    .line 158
    :cond_c
    const-wide/16 v11, 0x201

    .line 159
    .line 160
    and-long/2addr v11, v2

    .line 161
    cmp-long v4, v11, v16

    .line 162
    .line 163
    if-eqz v4, :cond_e

    .line 164
    .line 165
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 166
    .line 167
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    const/16 v9, 0x158

    .line 172
    .line 173
    if-eqz v4, :cond_d

    .line 174
    .line 175
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 176
    .line 177
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 178
    .line 179
    invoke-virtual {v4, v9, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_d
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 183
    .line 184
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    if-eqz v4, :cond_e

    .line 189
    .line 190
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 191
    .line 192
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 193
    .line 194
    invoke-virtual {v4, v9, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    :cond_e
    if-eqz v5, :cond_10

    .line 198
    .line 199
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 200
    .line 201
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 202
    .line 203
    .line 204
    move-result v4

    .line 205
    const/16 v5, 0x5f

    .line 206
    .line 207
    if-eqz v4, :cond_f

    .line 208
    .line 209
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 210
    .line 211
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 212
    .line 213
    invoke-virtual {v4, v5, v10}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    :cond_f
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 217
    .line 218
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    if-eqz v4, :cond_10

    .line 223
    .line 224
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 225
    .line 226
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 227
    .line 228
    invoke-virtual {v4, v5, v10}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    :cond_10
    const-wide/16 v4, 0x202

    .line 232
    .line 233
    and-long/2addr v4, v2

    .line 234
    cmp-long v4, v4, v16

    .line 235
    .line 236
    if-eqz v4, :cond_12

    .line 237
    .line 238
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 239
    .line 240
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 241
    .line 242
    .line 243
    move-result v4

    .line 244
    const/16 v5, 0xdb

    .line 245
    .line 246
    if-eqz v4, :cond_11

    .line 247
    .line 248
    iget-object v4, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 249
    .line 250
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 251
    .line 252
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 253
    .line 254
    .line 255
    move-result-object v9

    .line 256
    invoke-virtual {v4, v5, v9}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    :cond_11
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 260
    .line 261
    invoke-virtual {v4}, Landroidx/databinding/p;->a()Z

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    if-eqz v4, :cond_12

    .line 266
    .line 267
    iget-object v4, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 268
    .line 269
    iget-object v4, v4, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 270
    .line 271
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    invoke-virtual {v4, v5, v0}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    :cond_12
    const-wide/16 v4, 0x204

    .line 279
    .line 280
    and-long/2addr v4, v2

    .line 281
    cmp-long v0, v4, v16

    .line 282
    .line 283
    if-eqz v0, :cond_14

    .line 284
    .line 285
    iget-object v0, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 286
    .line 287
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    const/16 v4, 0xd

    .line 292
    .line 293
    if-eqz v0, :cond_13

    .line 294
    .line 295
    iget-object v0, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 296
    .line 297
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 298
    .line 299
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 300
    .line 301
    .line 302
    move-result-object v5

    .line 303
    invoke-virtual {v0, v4, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    :cond_13
    iget-object v0, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 307
    .line 308
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_14

    .line 313
    .line 314
    iget-object v0, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 315
    .line 316
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 317
    .line 318
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 319
    .line 320
    .line 321
    move-result-object v5

    .line 322
    invoke-virtual {v0, v4, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 323
    .line 324
    .line 325
    :cond_14
    const-wide/16 v4, 0x210

    .line 326
    .line 327
    and-long/2addr v4, v2

    .line 328
    cmp-long v0, v4, v16

    .line 329
    .line 330
    if-eqz v0, :cond_16

    .line 331
    .line 332
    iget-object v0, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 333
    .line 334
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 335
    .line 336
    .line 337
    move-result v0

    .line 338
    const/16 v4, 0x157

    .line 339
    .line 340
    if-eqz v0, :cond_15

    .line 341
    .line 342
    iget-object v0, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 343
    .line 344
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 345
    .line 346
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 347
    .line 348
    .line 349
    move-result-object v5

    .line 350
    invoke-virtual {v0, v4, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    :cond_15
    iget-object v0, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 354
    .line 355
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_16

    .line 360
    .line 361
    iget-object v0, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 362
    .line 363
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 364
    .line 365
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    invoke-virtual {v0, v4, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    :cond_16
    const-wide/16 v4, 0x200

    .line 373
    .line 374
    and-long/2addr v4, v2

    .line 375
    cmp-long v0, v4, v16

    .line 376
    .line 377
    if-eqz v0, :cond_17

    .line 378
    .line 379
    iget-object v0, v1, Lq8/Sf;->f0:Landroid/widget/FrameLayout;

    .line 380
    .line 381
    invoke-virtual {v0, v15}, Landroid/view/View;->setClickable(Z)V

    .line 382
    .line 383
    .line 384
    :cond_17
    and-long v4, v2, v18

    .line 385
    .line 386
    cmp-long v0, v4, v16

    .line 387
    .line 388
    if-eqz v0, :cond_18

    .line 389
    .line 390
    iget-object v0, v1, Lq8/Sf;->f0:Landroid/widget/FrameLayout;

    .line 391
    .line 392
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 393
    .line 394
    .line 395
    :cond_18
    const-wide/16 v4, 0x205

    .line 396
    .line 397
    and-long/2addr v2, v4

    .line 398
    cmp-long v0, v2, v16

    .line 399
    .line 400
    if-eqz v0, :cond_19

    .line 401
    .line 402
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 403
    .line 404
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 405
    .line 406
    .line 407
    move-result-object v0

    .line 408
    iget-object v2, v1, Lq8/Sf;->f0:Landroid/widget/FrameLayout;

    .line 409
    .line 410
    invoke-interface {v0, v2, v8}, Lq8/w0;->h(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 411
    .line 412
    .line 413
    :cond_19
    iget-object v0, v1, Lq8/Rf;->X:Landroidx/databinding/p;

    .line 414
    .line 415
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 416
    .line 417
    if-eqz v0, :cond_1a

    .line 418
    .line 419
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 420
    .line 421
    .line 422
    :cond_1a
    iget-object v0, v1, Lq8/Rf;->Y:Landroidx/databinding/p;

    .line 423
    .line 424
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 425
    .line 426
    if-eqz v0, :cond_1b

    .line 427
    .line 428
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 429
    .line 430
    .line 431
    :cond_1b
    return-void

    .line 432
    :catchall_0
    move-exception v0

    .line 433
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 434
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Sf;->g0:J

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Sf;->g0:J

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

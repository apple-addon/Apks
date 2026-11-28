.class public final Lq8/z6;
.super Lq8/y6;
.source "MusicApp"


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final n0:Landroid/widget/ImageView;

.field public final o0:Lcom/apple/android/music/common/views/CustomTextView;

.field public p0:J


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
    sput-object v0, Lq8/z6;->q0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0b01

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0161

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a064a

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xa

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 14

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/z6;->q0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xb

    .line 6
    .line 7
    const/4 v12, 0x0

    .line 8
    invoke-static {p1, v2, v1, v12, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v13

    .line 12
    const/4 v0, 0x4

    .line 13
    aget-object v0, v13, v0

    .line 14
    .line 15
    move-object v3, v0

    .line 16
    check-cast v3, Lcom/google/android/material/card/MaterialCardView;

    .line 17
    .line 18
    const/16 v0, 0x9

    .line 19
    .line 20
    aget-object v0, v13, v0

    .line 21
    .line 22
    move-object v4, v0

    .line 23
    check-cast v4, Landroid/view/View;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    aget-object v0, v13, v0

    .line 27
    .line 28
    move-object v5, v0

    .line 29
    check-cast v5, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    aget-object v0, v13, v0

    .line 33
    .line 34
    move-object v6, v0

    .line 35
    check-cast v6, Landroid/widget/FrameLayout;

    .line 36
    .line 37
    const/4 v0, 0x7

    .line 38
    aget-object v0, v13, v0

    .line 39
    .line 40
    move-object v7, v0

    .line 41
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 42
    .line 43
    const/16 v0, 0xa

    .line 44
    .line 45
    aget-object v0, v13, v0

    .line 46
    .line 47
    move-object v8, v0

    .line 48
    check-cast v8, Landroid/widget/ImageButton;

    .line 49
    .line 50
    const/4 v0, 0x2

    .line 51
    aget-object v0, v13, v0

    .line 52
    .line 53
    move-object v9, v0

    .line 54
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 55
    .line 56
    const/16 v0, 0x8

    .line 57
    .line 58
    aget-object v0, v13, v0

    .line 59
    .line 60
    move-object v10, v0

    .line 61
    check-cast v10, Landroid/view/View;

    .line 62
    .line 63
    const/4 v0, 0x3

    .line 64
    aget-object v0, v13, v0

    .line 65
    .line 66
    move-object v11, v0

    .line 67
    check-cast v11, Landroid/view/TextureView;

    .line 68
    .line 69
    move-object v0, p0

    .line 70
    move-object v1, p1

    .line 71
    invoke-direct/range {v0 .. v11}, Lq8/y6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Landroid/view/View;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageButton;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;Landroid/view/TextureView;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v3, -0x1

    .line 75
    .line 76
    iput-wide v3, p0, Lq8/z6;->p0:J

    .line 77
    .line 78
    iget-object p1, p0, Lq8/y6;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 79
    .line 80
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lq8/y6;->Z:Landroid/widget/FrameLayout;

    .line 84
    .line 85
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lq8/y6;->a0:Landroid/widget/FrameLayout;

    .line 89
    .line 90
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lq8/y6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    const/4 p1, 0x5

    .line 99
    aget-object p1, v13, p1

    .line 100
    .line 101
    check-cast p1, Landroid/widget/ImageView;

    .line 102
    .line 103
    iput-object p1, p0, Lq8/z6;->n0:Landroid/widget/ImageView;

    .line 104
    .line 105
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x6

    .line 109
    aget-object p1, v13, p1

    .line 110
    .line 111
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 112
    .line 113
    iput-object p1, p0, Lq8/z6;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 114
    .line 115
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    iget-object p1, p0, Lq8/y6;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 119
    .line 120
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Lq8/y6;->f0:Landroid/view/TextureView;

    .line 124
    .line 125
    invoke-virtual {p1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    const p1, 0x7f0a02dc

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Lq8/z6;->x()V

    .line 135
    .line 136
    .line 137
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
    iput-object p2, p0, Lq8/y6;->h0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/z6;->p0:J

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
    const/16 v1, 0x1cc

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/y6;->i0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/z6;->p0:J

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
    const/16 v1, 0x1af

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Integer;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput p1, p0, Lq8/y6;->k0:I

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/z6;->p0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
    const/16 v1, 0x14

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/y6;->m0:Ljava/lang/String;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x8

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/z6;->p0:J

    .line 102
    .line 103
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 104
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 113
    throw p1

    .line 114
    :cond_3
    const/16 v1, 0xc0

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/Integer;

    .line 119
    .line 120
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    iput p1, p0, Lq8/y6;->l0:I

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/z6;->p0:J

    .line 133
    .line 134
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 135
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 139
    .line 140
    .line 141
    return v0

    .line 142
    :catchall_4
    move-exception p1

    .line 143
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 144
    throw p1

    .line 145
    :cond_4
    const/16 v1, 0x1a

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/String;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/y6;->j0:Ljava/lang/String;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x20

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/z6;->p0:J

    .line 160
    .line 161
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 162
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 166
    .line 167
    .line 168
    return v0

    .line 169
    :catchall_5
    move-exception p1

    .line 170
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 171
    throw p1

    .line 172
    :cond_5
    const/16 v1, 0x1b9

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Ljava/lang/String;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/y6;->g0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/z6;->p0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/z6;->p0:J

    .line 187
    .line 188
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 189
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 193
    .line 194
    .line 195
    return v0

    .line 196
    :catchall_6
    move-exception p1

    .line 197
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 198
    throw p1

    .line 199
    :cond_6
    const/4 p0, 0x0

    .line 200
    return p0
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/z6;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/z6;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/y6;->h0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v0, v1, Lq8/y6;->i0:Ljava/lang/String;

    .line 14
    .line 15
    iget v6, v1, Lq8/y6;->k0:I

    .line 16
    .line 17
    iget-object v7, v1, Lq8/y6;->m0:Ljava/lang/String;

    .line 18
    .line 19
    iget v9, v1, Lq8/y6;->l0:I

    .line 20
    .line 21
    iget-object v10, v1, Lq8/y6;->j0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/y6;->g0:Ljava/lang/String;

    .line 24
    .line 25
    const-wide/16 v17, 0x82

    .line 26
    .line 27
    and-long v12, v2, v17

    .line 28
    .line 29
    cmp-long v12, v12, v4

    .line 30
    .line 31
    const/16 v13, 0x8

    .line 32
    .line 33
    const/4 v14, 0x0

    .line 34
    if-eqz v12, :cond_2

    .line 35
    .line 36
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v12, :cond_1

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    const-wide/16 v15, 0x800

    .line 45
    .line 46
    :goto_0
    or-long/2addr v2, v15

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-wide/16 v15, 0x400

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 52
    .line 53
    move v0, v13

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    move v0, v14

    .line 56
    :goto_2
    const-wide/16 v15, 0x88

    .line 57
    .line 58
    and-long v19, v2, v15

    .line 59
    .line 60
    cmp-long v12, v19, v4

    .line 61
    .line 62
    if-eqz v12, :cond_5

    .line 63
    .line 64
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v19

    .line 68
    if-eqz v12, :cond_4

    .line 69
    .line 70
    if-eqz v19, :cond_3

    .line 71
    .line 72
    const-wide/16 v20, 0x200

    .line 73
    .line 74
    :goto_3
    or-long v2, v2, v20

    .line 75
    .line 76
    goto :goto_4

    .line 77
    :cond_3
    const-wide/16 v20, 0x100

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    :goto_4
    if-eqz v19, :cond_5

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_5
    move v13, v14

    .line 84
    :goto_5
    const-wide/16 v19, 0x90

    .line 85
    .line 86
    and-long v19, v2, v19

    .line 87
    .line 88
    cmp-long v12, v19, v4

    .line 89
    .line 90
    const-wide/16 v19, 0xa0

    .line 91
    .line 92
    and-long v19, v2, v19

    .line 93
    .line 94
    cmp-long v19, v19, v4

    .line 95
    .line 96
    if-eqz v19, :cond_6

    .line 97
    .line 98
    invoke-static {v10}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 99
    .line 100
    .line 101
    move-result v10

    .line 102
    goto :goto_6

    .line 103
    :cond_6
    move v10, v14

    .line 104
    :goto_6
    const-wide/16 v20, 0xc0

    .line 105
    .line 106
    and-long v20, v2, v20

    .line 107
    .line 108
    cmp-long v20, v20, v4

    .line 109
    .line 110
    and-long/2addr v15, v2

    .line 111
    cmp-long v15, v15, v4

    .line 112
    .line 113
    if-eqz v15, :cond_7

    .line 114
    .line 115
    iget-object v15, v1, Lq8/y6;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 116
    .line 117
    invoke-virtual {v15, v13}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    iget-object v13, v1, Lq8/z6;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-static {v13, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    :cond_7
    if-eqz v12, :cond_8

    .line 126
    .line 127
    iget-object v7, v1, Lq8/y6;->a0:Landroid/widget/FrameLayout;

    .line 128
    .line 129
    invoke-virtual {v7, v9}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    :cond_8
    if-eqz v20, :cond_9

    .line 133
    .line 134
    iget-object v7, v1, Lq8/y6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 135
    .line 136
    invoke-static {v7, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 137
    .line 138
    .line 139
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 140
    .line 141
    const/4 v9, 0x4

    .line 142
    if-lt v7, v9, :cond_9

    .line 143
    .line 144
    iget-object v7, v1, Lq8/y6;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 145
    .line 146
    invoke-virtual {v7, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    :cond_9
    const-wide/16 v11, 0x84

    .line 150
    .line 151
    and-long/2addr v11, v2

    .line 152
    cmp-long v7, v11, v4

    .line 153
    .line 154
    if-eqz v7, :cond_a

    .line 155
    .line 156
    iget-object v7, v1, Lq8/y6;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 159
    .line 160
    .line 161
    iget-object v7, v1, Lq8/z6;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-virtual {v7, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 164
    .line 165
    .line 166
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 167
    .line 168
    const/16 v9, 0x15

    .line 169
    .line 170
    if-lt v7, v9, :cond_a

    .line 171
    .line 172
    iget-object v7, v1, Lq8/z6;->n0:Landroid/widget/ImageView;

    .line 173
    .line 174
    invoke-static {v6}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    invoke-virtual {v7, v6}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 179
    .line 180
    .line 181
    :cond_a
    if-eqz v19, :cond_b

    .line 182
    .line 183
    iget-object v6, v1, Lq8/y6;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 184
    .line 185
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    .line 186
    .line 187
    invoke-direct {v7, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {v6, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 191
    .line 192
    .line 193
    :cond_b
    const-wide/16 v6, 0x80

    .line 194
    .line 195
    and-long/2addr v6, v2

    .line 196
    cmp-long v6, v6, v4

    .line 197
    .line 198
    if-eqz v6, :cond_c

    .line 199
    .line 200
    iget-object v6, v1, Lq8/y6;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 201
    .line 202
    invoke-virtual {v6, v14}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 203
    .line 204
    .line 205
    :cond_c
    const-wide/16 v6, 0x81

    .line 206
    .line 207
    and-long/2addr v6, v2

    .line 208
    cmp-long v6, v6, v4

    .line 209
    .line 210
    if-eqz v6, :cond_d

    .line 211
    .line 212
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 213
    .line 214
    check-cast v6, Lq8/w0;

    .line 215
    .line 216
    iget-object v7, v1, Lq8/y6;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 217
    .line 218
    const/4 v15, 0x0

    .line 219
    const/16 v16, 0x0

    .line 220
    .line 221
    const/4 v9, 0x0

    .line 222
    const/4 v10, 0x0

    .line 223
    const/4 v11, 0x0

    .line 224
    const/4 v12, 0x0

    .line 225
    const/4 v13, 0x0

    .line 226
    const/4 v14, 0x0

    .line 227
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 228
    .line 229
    .line 230
    :cond_d
    and-long v2, v2, v17

    .line 231
    .line 232
    cmp-long v2, v2, v4

    .line 233
    .line 234
    if-eqz v2, :cond_e

    .line 235
    .line 236
    iget-object v1, v1, Lq8/y6;->f0:Landroid/view/TextureView;

    .line 237
    .line 238
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 239
    .line 240
    .line 241
    :cond_e
    return-void

    .line 242
    :catchall_0
    move-exception v0

    .line 243
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 244
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/z6;->p0:J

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
    iput-wide v0, p0, Lq8/z6;->p0:J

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

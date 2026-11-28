.class public final Lq8/Rb;
.super Lq8/Qb;
.source "MusicApp"


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:Landroidx/constraintlayout/widget/ConstraintLayout;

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
    sput-object v0, Lq8/Rb;->q0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0aff

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0160

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0789

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0116

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0a0684

    .line 39
    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a01b0

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xb

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/Rb;->q0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xc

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
    const/16 v1, 0x9

    .line 11
    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    check-cast v1, Landroid/widget/FrameLayout;

    .line 15
    .line 16
    const/4 v1, 0x7

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 20
    .line 21
    const/16 v1, 0xb

    .line 22
    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v6, v1

    .line 31
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 32
    .line 33
    const/16 v1, 0xa

    .line 34
    .line 35
    aget-object v1, v0, v1

    .line 36
    .line 37
    check-cast v1, Landroid/widget/Space;

    .line 38
    .line 39
    const/16 v1, 0x8

    .line 40
    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 44
    .line 45
    const/4 v1, 0x2

    .line 46
    aget-object v1, v0, v1

    .line 47
    .line 48
    move-object v7, v1

    .line 49
    check-cast v7, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 50
    .line 51
    const/4 v1, 0x5

    .line 52
    aget-object v1, v0, v1

    .line 53
    .line 54
    move-object v8, v1

    .line 55
    check-cast v8, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 56
    .line 57
    const/4 v1, 0x4

    .line 58
    aget-object v1, v0, v1

    .line 59
    .line 60
    move-object v9, v1

    .line 61
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    const/4 v1, 0x3

    .line 64
    aget-object v1, v0, v1

    .line 65
    .line 66
    move-object v10, v1

    .line 67
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    const/4 v1, 0x6

    .line 70
    aget-object v1, v0, v1

    .line 71
    .line 72
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 73
    .line 74
    move-object v3, p0

    .line 75
    move-object v4, p1

    .line 76
    move-object v5, p2

    .line 77
    invoke-direct/range {v3 .. v10}, Lq8/Qb;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;Lcom/apple/android/music/common/views/CustomCheckBox;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 78
    .line 79
    .line 80
    const-wide/16 p0, -0x1

    .line 81
    .line 82
    iput-wide p0, v3, Lq8/Rb;->p0:J

    .line 83
    .line 84
    iget-object p0, v3, Lq8/Qb;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 85
    .line 86
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x0

    .line 90
    aget-object p0, v0, p0

    .line 91
    .line 92
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 93
    .line 94
    iput-object p0, v3, Lq8/Rb;->o0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 95
    .line 96
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, v3, Lq8/Qb;->Y:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 100
    .line 101
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, v3, Lq8/Qb;->Z:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 105
    .line 106
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p0, v3, Lq8/Qb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object p0, v3, Lq8/Qb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    const p0, 0x7f0a02dc

    .line 120
    .line 121
    .line 122
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3}, Lq8/Rb;->x()V

    .line 126
    .line 127
    .line 128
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
    const/16 v1, 0xfd

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Qb;->k0:Ljava/lang/Boolean;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0xbe

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Qb;->c0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0xdf

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput-boolean p1, p0, Lq8/Qb;->n0:Z

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0xf7

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput-boolean p1, p0, Lq8/Qb;->l0:Z

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    const/16 v1, 0x1a8

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/String;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/Qb;->i0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0x143

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/Integer;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/Qb;->g0:Ljava/lang/Integer;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x20

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0x1a

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Ljava/lang/String;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/Qb;->d0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/Rb;->p0:J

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
    const/16 v1, 0x83

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Ljava/lang/Integer;

    .line 204
    .line 205
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    iput p1, p0, Lq8/Qb;->j0:I

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 218
    .line 219
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 220
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 224
    .line 225
    .line 226
    return v0

    .line 227
    :catchall_7
    move-exception p1

    .line 228
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 229
    throw p1

    .line 230
    :cond_7
    const/16 v1, 0xd3

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/Boolean;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Qb;->f0:Ljava/lang/Boolean;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x100

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 245
    .line 246
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 247
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 251
    .line 252
    .line 253
    return v0

    .line 254
    :catchall_8
    move-exception p1

    .line 255
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 256
    throw p1

    .line 257
    :cond_8
    const/16 v1, 0x1b9

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/String;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Qb;->h0:Ljava/lang/String;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x200

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 272
    .line 273
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 274
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 278
    .line 279
    .line 280
    return v0

    .line 281
    :catchall_9
    move-exception p1

    .line 282
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 283
    throw p1

    .line 284
    :cond_9
    const/16 v1, 0x152

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/Float;

    .line 289
    .line 290
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 291
    .line 292
    .line 293
    move-result p1

    .line 294
    iput p1, p0, Lq8/Qb;->m0:F

    .line 295
    .line 296
    monitor-enter p0

    .line 297
    :try_start_14
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 298
    .line 299
    const-wide/16 v2, 0x400

    .line 300
    .line 301
    or-long/2addr p1, v2

    .line 302
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 303
    .line 304
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 305
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 309
    .line 310
    .line 311
    return v0

    .line 312
    :catchall_a
    move-exception p1

    .line 313
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 314
    throw p1

    .line 315
    :cond_a
    const/16 v1, 0x54

    .line 316
    .line 317
    if-ne v1, p1, :cond_b

    .line 318
    .line 319
    check-cast p2, Ljava/lang/Integer;

    .line 320
    .line 321
    iput-object p2, p0, Lq8/Qb;->e0:Ljava/lang/Integer;

    .line 322
    .line 323
    monitor-enter p0

    .line 324
    :try_start_16
    iget-wide p1, p0, Lq8/Rb;->p0:J

    .line 325
    .line 326
    const-wide/16 v2, 0x800

    .line 327
    .line 328
    or-long/2addr p1, v2

    .line 329
    iput-wide p1, p0, Lq8/Rb;->p0:J

    .line 330
    .line 331
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 332
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 336
    .line 337
    .line 338
    return v0

    .line 339
    :catchall_b
    move-exception p1

    .line 340
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 341
    throw p1

    .line 342
    :cond_b
    const/4 p0, 0x0

    .line 343
    return p0
.end method

.method public final l()V
    .locals 35

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Rb;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Rb;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v6, v1, Lq8/Qb;->k0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v9, v1, Lq8/Qb;->c0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Qb;->n0:Z

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/Qb;->l0:Z

    .line 18
    .line 19
    iget-object v10, v1, Lq8/Qb;->i0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v15, v1, Lq8/Qb;->g0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Qb;->d0:Ljava/lang/String;

    .line 24
    .line 25
    iget v12, v1, Lq8/Qb;->j0:I

    .line 26
    .line 27
    iget-object v13, v1, Lq8/Qb;->f0:Ljava/lang/Boolean;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Qb;->h0:Ljava/lang/String;

    .line 30
    .line 31
    move-wide/from16 v22, v4

    .line 32
    .line 33
    iget v4, v1, Lq8/Qb;->m0:F

    .line 34
    .line 35
    iget-object v5, v1, Lq8/Qb;->e0:Ljava/lang/Integer;

    .line 36
    .line 37
    const-wide/16 v24, 0x1001

    .line 38
    .line 39
    and-long v16, v2, v24

    .line 40
    .line 41
    cmp-long v16, v16, v22

    .line 42
    .line 43
    const/16 v17, 0x0

    .line 44
    .line 45
    if-eqz v16, :cond_0

    .line 46
    .line 47
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move/from16 v6, v17

    .line 53
    .line 54
    :goto_0
    const-wide/16 v26, 0x1008

    .line 55
    .line 56
    and-long v18, v2, v26

    .line 57
    .line 58
    cmp-long v16, v18, v22

    .line 59
    .line 60
    const/16 v18, 0x8

    .line 61
    .line 62
    if-eqz v16, :cond_4

    .line 63
    .line 64
    if-eqz v16, :cond_2

    .line 65
    .line 66
    if-eqz v8, :cond_1

    .line 67
    .line 68
    const-wide/32 v19, 0x40000

    .line 69
    .line 70
    .line 71
    :goto_1
    or-long v2, v2, v19

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    const-wide/32 v19, 0x20000

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    :goto_2
    if-eqz v8, :cond_3

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    move/from16 v8, v18

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_4
    :goto_3
    move/from16 v8, v17

    .line 85
    .line 86
    :goto_4
    const-wide/16 v19, 0x1010

    .line 87
    .line 88
    and-long v28, v2, v19

    .line 89
    .line 90
    cmp-long v16, v28, v22

    .line 91
    .line 92
    if-eqz v16, :cond_9

    .line 93
    .line 94
    if-nez v10, :cond_5

    .line 95
    .line 96
    const/16 v21, 0x1

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_5
    move/from16 v21, v17

    .line 100
    .line 101
    :goto_5
    if-eqz v16, :cond_7

    .line 102
    .line 103
    if-eqz v21, :cond_6

    .line 104
    .line 105
    const-wide/32 v28, 0x14000

    .line 106
    .line 107
    .line 108
    :goto_6
    or-long v2, v2, v28

    .line 109
    .line 110
    goto :goto_7

    .line 111
    :cond_6
    const-wide/32 v28, 0xa000

    .line 112
    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_7
    :goto_7
    if-eqz v21, :cond_8

    .line 116
    .line 117
    move/from16 v17, v18

    .line 118
    .line 119
    :cond_8
    move/from16 v30, v17

    .line 120
    .line 121
    move/from16 v17, v21

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_9
    move/from16 v30, v17

    .line 125
    .line 126
    :goto_8
    const-wide/16 v28, 0x1040

    .line 127
    .line 128
    and-long v28, v2, v28

    .line 129
    .line 130
    cmp-long v16, v28, v22

    .line 131
    .line 132
    const-wide/16 v28, 0x1900

    .line 133
    .line 134
    and-long v28, v2, v28

    .line 135
    .line 136
    cmp-long v18, v28, v22

    .line 137
    .line 138
    const-wide/16 v28, 0x1400

    .line 139
    .line 140
    and-long v28, v2, v28

    .line 141
    .line 142
    cmp-long v28, v28, v22

    .line 143
    .line 144
    and-long v19, v2, v19

    .line 145
    .line 146
    cmp-long v29, v19, v22

    .line 147
    .line 148
    if-eqz v29, :cond_b

    .line 149
    .line 150
    if-eqz v17, :cond_a

    .line 151
    .line 152
    const-string v10, ""

    .line 153
    .line 154
    :cond_a
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 155
    .line 156
    .line 157
    move-result-object v10

    .line 158
    goto :goto_9

    .line 159
    :cond_b
    const/4 v10, 0x0

    .line 160
    :goto_9
    if-eqz v16, :cond_c

    .line 161
    .line 162
    iget-object v0, v1, Lq8/Qb;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 163
    .line 164
    invoke-virtual {v0, v11}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_c
    const-wide/16 v16, 0x10a2

    .line 168
    .line 169
    and-long v16, v2, v16

    .line 170
    .line 171
    cmp-long v0, v16, v22

    .line 172
    .line 173
    if-eqz v0, :cond_d

    .line 174
    .line 175
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 176
    .line 177
    check-cast v0, Lq8/w0;

    .line 178
    .line 179
    move/from16 v17, v8

    .line 180
    .line 181
    iget-object v8, v1, Lq8/Qb;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 182
    .line 183
    move-object v11, v13

    .line 184
    sget-object v13, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 185
    .line 186
    move/from16 v16, v12

    .line 187
    .line 188
    const/4 v12, 0x0

    .line 189
    move-object/from16 v19, v14

    .line 190
    .line 191
    const/4 v14, 0x0

    .line 192
    move-object/from16 v20, v10

    .line 193
    .line 194
    const/4 v10, 0x0

    .line 195
    move-object/from16 v21, v11

    .line 196
    .line 197
    const/4 v11, 0x0

    .line 198
    move/from16 v31, v17

    .line 199
    .line 200
    const/16 v17, 0x0

    .line 201
    .line 202
    move/from16 v32, v7

    .line 203
    .line 204
    move-object v7, v0

    .line 205
    move/from16 v0, v32

    .line 206
    .line 207
    move-wide/from16 v33, v2

    .line 208
    .line 209
    move/from16 v3, v31

    .line 210
    .line 211
    move-wide/from16 v31, v33

    .line 212
    .line 213
    move-object/from16 v2, v19

    .line 214
    .line 215
    move-object/from16 v19, v5

    .line 216
    .line 217
    move-object/from16 v5, v20

    .line 218
    .line 219
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 220
    .line 221
    .line 222
    goto :goto_a

    .line 223
    :cond_d
    move-wide/from16 v31, v2

    .line 224
    .line 225
    move-object/from16 v19, v5

    .line 226
    .line 227
    move v0, v7

    .line 228
    move v3, v8

    .line 229
    move-object v5, v10

    .line 230
    move-object/from16 v21, v13

    .line 231
    .line 232
    move-object v2, v14

    .line 233
    :goto_a
    if-eqz v18, :cond_e

    .line 234
    .line 235
    iget-object v7, v1, Lq8/Rb;->o0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 236
    .line 237
    sget-object v8, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 238
    .line 239
    const-string v8, "view"

    .line 240
    .line 241
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    const-string v9, "getContext(...)"

    .line 249
    .line 250
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    new-instance v9, LI/H0;

    .line 254
    .line 255
    const/4 v10, 0x7

    .line 256
    invoke-direct {v9, v10}, LI/H0;-><init>(I)V

    .line 257
    .line 258
    .line 259
    const v18, 0x7f0603e4

    .line 260
    .line 261
    .line 262
    move-object/from16 v17, v21

    .line 263
    .line 264
    const/16 v21, 0x10

    .line 265
    .line 266
    move-object/from16 v16, v8

    .line 267
    .line 268
    move-object/from16 v20, v9

    .line 269
    .line 270
    invoke-static/range {v16 .. v21}, Lq8/T1;->e(Landroid/content/Context;Ljava/lang/Boolean;ILjava/lang/Integer;Loi/l;I)I

    .line 271
    .line 272
    .line 273
    move-result v8

    .line 274
    move-object/from16 v11, v17

    .line 275
    .line 276
    move-object/from16 v9, v19

    .line 277
    .line 278
    invoke-virtual {v7, v8}, Landroid/view/View;->setBackgroundColor(I)V

    .line 279
    .line 280
    .line 281
    iget-object v7, v1, Lq8/Qb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 282
    .line 283
    invoke-static {v7, v11, v9}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 284
    .line 285
    .line 286
    iget-object v7, v1, Lq8/Qb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 287
    .line 288
    invoke-static {v7, v11, v9}, Lq8/T1;->o(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 289
    .line 290
    .line 291
    goto :goto_b

    .line 292
    :cond_e
    move-object/from16 v11, v21

    .line 293
    .line 294
    :goto_b
    and-long v7, v31, v26

    .line 295
    .line 296
    cmp-long v7, v7, v22

    .line 297
    .line 298
    if-eqz v7, :cond_f

    .line 299
    .line 300
    iget-object v7, v1, Lq8/Qb;->Y:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 301
    .line 302
    invoke-virtual {v7, v3}, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    :cond_f
    if-eqz v28, :cond_10

    .line 306
    .line 307
    iget-object v3, v1, Lq8/Qb;->Y:Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;

    .line 308
    .line 309
    sget-object v7, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 310
    .line 311
    invoke-virtual {v3, v4}, Lcom/apple/android/music/collection/mediaapi/model/PreviewProgressView;->setPreviewProgress(F)V

    .line 312
    .line 313
    .line 314
    :cond_10
    const-wide/16 v3, 0x1100

    .line 315
    .line 316
    and-long v3, v31, v3

    .line 317
    .line 318
    cmp-long v3, v3, v22

    .line 319
    .line 320
    if-eqz v3, :cond_11

    .line 321
    .line 322
    iget-object v3, v1, Lq8/Qb;->Z:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 323
    .line 324
    sget-object v4, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 325
    .line 326
    const-string v4, "view"

    .line 327
    .line 328
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    const-string v7, "getContext(...)"

    .line 336
    .line 337
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    new-instance v7, Lcom/apple/android/music/player2/A0;

    .line 341
    .line 342
    const/4 v10, 0x7

    .line 343
    invoke-direct {v7, v10}, Lcom/apple/android/music/player2/A0;-><init>(I)V

    .line 344
    .line 345
    .line 346
    const v18, 0x7f06010f

    .line 347
    .line 348
    .line 349
    const/16 v21, 0x18

    .line 350
    .line 351
    const/16 v19, 0x0

    .line 352
    .line 353
    move-object/from16 v16, v4

    .line 354
    .line 355
    move-object/from16 v20, v7

    .line 356
    .line 357
    move-object/from16 v17, v11

    .line 358
    .line 359
    invoke-static/range {v16 .. v21}, Lq8/T1;->e(Landroid/content/Context;Ljava/lang/Boolean;ILjava/lang/Integer;Loi/l;I)I

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 364
    .line 365
    .line 366
    move-result-object v4

    .line 367
    invoke-virtual {v3, v4}, Landroid/widget/CompoundButton;->setButtonTintList(Landroid/content/res/ColorStateList;)V

    .line 368
    .line 369
    .line 370
    iget-object v3, v1, Lq8/Qb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 371
    .line 372
    invoke-static {v3, v11}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 373
    .line 374
    .line 375
    :cond_11
    and-long v3, v31, v24

    .line 376
    .line 377
    cmp-long v3, v3, v22

    .line 378
    .line 379
    if-eqz v3, :cond_12

    .line 380
    .line 381
    iget-object v3, v1, Lq8/Qb;->Z:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 382
    .line 383
    invoke-static {v3, v6}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 384
    .line 385
    .line 386
    :cond_12
    if-eqz v29, :cond_13

    .line 387
    .line 388
    iget-object v3, v1, Lq8/Qb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 389
    .line 390
    invoke-static {v3, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    iget-object v3, v1, Lq8/Qb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 394
    .line 395
    move/from16 v4, v30

    .line 396
    .line 397
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 398
    .line 399
    .line 400
    :cond_13
    const-wide/16 v3, 0x1200

    .line 401
    .line 402
    and-long v3, v31, v3

    .line 403
    .line 404
    cmp-long v3, v3, v22

    .line 405
    .line 406
    if-eqz v3, :cond_14

    .line 407
    .line 408
    iget-object v3, v1, Lq8/Qb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 409
    .line 410
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 411
    .line 412
    .line 413
    :cond_14
    const-wide/16 v3, 0x1204

    .line 414
    .line 415
    and-long v3, v31, v3

    .line 416
    .line 417
    cmp-long v3, v3, v22

    .line 418
    .line 419
    if-eqz v3, :cond_15

    .line 420
    .line 421
    iget-object v1, v1, Lq8/Qb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 422
    .line 423
    invoke-static {v1, v0, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 424
    .line 425
    .line 426
    :cond_15
    return-void

    .line 427
    :catchall_0
    move-exception v0

    .line 428
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 429
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Rb;->p0:J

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
    const-wide/16 v0, 0x1000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Rb;->p0:J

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

.class public final Lq8/Jc;
.super Lq8/Ic;
.source "MusicApp"


# static fields
.field public static final s0:Landroid/util/SparseIntArray;


# instance fields
.field public final q0:Landroid/view/View;

.field public r0:J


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
    sput-object v0, Lq8/Jc;->s0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a03b0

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
    .locals 13

    .line 1
    sget-object v0, Lq8/Jc;->s0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    const/4 v11, 0x0

    .line 6
    invoke-static {p1, p2, v1, v11, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v12

    .line 10
    const/4 v0, 0x1

    .line 11
    aget-object v0, v12, v0

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 14
    .line 15
    const/16 v1, 0x9

    .line 16
    .line 17
    aget-object v1, v12, v1

    .line 18
    .line 19
    check-cast v1, Landroid/widget/Space;

    .line 20
    .line 21
    const/4 v1, 0x7

    .line 22
    aget-object v1, v12, v1

    .line 23
    .line 24
    move-object v4, v1

    .line 25
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    aget-object v1, v12, v1

    .line 30
    .line 31
    move-object v5, v1

    .line 32
    check-cast v5, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    aget-object v1, v12, v1

    .line 36
    .line 37
    move-object v6, v1

    .line 38
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 39
    .line 40
    const/4 v1, 0x5

    .line 41
    aget-object v1, v12, v1

    .line 42
    .line 43
    move-object v7, v1

    .line 44
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 45
    .line 46
    const/4 v1, 0x4

    .line 47
    aget-object v1, v12, v1

    .line 48
    .line 49
    move-object v8, v1

    .line 50
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/4 v1, 0x3

    .line 53
    aget-object v1, v12, v1

    .line 54
    .line 55
    move-object v9, v1

    .line 56
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/4 v1, 0x2

    .line 59
    aget-object v1, v12, v1

    .line 60
    .line 61
    move-object v10, v1

    .line 62
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    move-object v1, p1

    .line 65
    move-object v2, p2

    .line 66
    move-object v3, v0

    .line 67
    move-object v0, p0

    .line 68
    invoke-direct/range {v0 .. v10}, Lq8/Ic;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 69
    .line 70
    .line 71
    const-wide/16 v3, -0x1

    .line 72
    .line 73
    iput-wide v3, p0, Lq8/Jc;->r0:J

    .line 74
    .line 75
    iget-object v1, p0, Lq8/Ic;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const/4 v1, 0x6

    .line 81
    aget-object v1, v12, v1

    .line 82
    .line 83
    check-cast v1, Landroid/view/View;

    .line 84
    .line 85
    iput-object v1, p0, Lq8/Jc;->q0:Landroid/view/View;

    .line 86
    .line 87
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lq8/Ic;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lq8/Ic;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 96
    .line 97
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lq8/Ic;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 101
    .line 102
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lq8/Ic;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 106
    .line 107
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lq8/Ic;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    iget-object v1, p0, Lq8/Ic;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 116
    .line 117
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iget-object v1, p0, Lq8/Ic;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    const v1, 0x7f0a02dc

    .line 126
    .line 127
    .line 128
    invoke-virtual {p2, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0}, Lq8/Jc;->x()V

    .line 132
    .line 133
    .line 134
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
    const/16 v1, 0xba

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/Ic;->m0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Jc;->r0:J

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
    const/16 v1, 0x18b

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/Ic;->o0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0xbe

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/Ic;->f0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/Jc;->r0:J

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
    const/16 v1, 0x172

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    return v0

    .line 94
    :cond_3
    const/16 v1, 0x1ad

    .line 95
    .line 96
    if-ne v1, p1, :cond_4

    .line 97
    .line 98
    check-cast p2, Ljava/lang/String;

    .line 99
    .line 100
    iput-object p2, p0, Lq8/Ic;->i0:Ljava/lang/String;

    .line 101
    .line 102
    monitor-enter p0

    .line 103
    :try_start_6
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 104
    .line 105
    const-wide/16 v2, 0x10

    .line 106
    .line 107
    or-long/2addr p1, v2

    .line 108
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 109
    .line 110
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 111
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 115
    .line 116
    .line 117
    return v0

    .line 118
    :catchall_3
    move-exception p1

    .line 119
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 120
    throw p1

    .line 121
    :cond_4
    const/16 v1, 0x1a8

    .line 122
    .line 123
    if-ne v1, p1, :cond_5

    .line 124
    .line 125
    check-cast p2, Ljava/lang/String;

    .line 126
    .line 127
    iput-object p2, p0, Lq8/Ic;->j0:Ljava/lang/String;

    .line 128
    .line 129
    monitor-enter p0

    .line 130
    :try_start_8
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 131
    .line 132
    const-wide/16 v2, 0x20

    .line 133
    .line 134
    or-long/2addr p1, v2

    .line 135
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 136
    .line 137
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 138
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 142
    .line 143
    .line 144
    return v0

    .line 145
    :catchall_4
    move-exception p1

    .line 146
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 147
    throw p1

    .line 148
    :cond_5
    const/16 v1, 0x170

    .line 149
    .line 150
    if-ne v1, p1, :cond_6

    .line 151
    .line 152
    check-cast p2, Ljava/lang/String;

    .line 153
    .line 154
    iput-object p2, p0, Lq8/Ic;->p0:Ljava/lang/String;

    .line 155
    .line 156
    monitor-enter p0

    .line 157
    :try_start_a
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 158
    .line 159
    const-wide/16 v2, 0x40

    .line 160
    .line 161
    or-long/2addr p1, v2

    .line 162
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 163
    .line 164
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 165
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 169
    .line 170
    .line 171
    return v0

    .line 172
    :catchall_5
    move-exception p1

    .line 173
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 174
    throw p1

    .line 175
    :cond_6
    const/16 v1, 0x44

    .line 176
    .line 177
    if-ne v1, p1, :cond_7

    .line 178
    .line 179
    check-cast p2, Ljava/lang/String;

    .line 180
    .line 181
    iput-object p2, p0, Lq8/Ic;->k0:Ljava/lang/String;

    .line 182
    .line 183
    monitor-enter p0

    .line 184
    :try_start_c
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 185
    .line 186
    const-wide/16 v2, 0x80

    .line 187
    .line 188
    or-long/2addr p1, v2

    .line 189
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 190
    .line 191
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 192
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 196
    .line 197
    .line 198
    return v0

    .line 199
    :catchall_6
    move-exception p1

    .line 200
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 201
    throw p1

    .line 202
    :cond_7
    const/16 v1, 0x143

    .line 203
    .line 204
    if-ne v1, p1, :cond_8

    .line 205
    .line 206
    check-cast p2, Ljava/lang/Integer;

    .line 207
    .line 208
    return v0

    .line 209
    :cond_8
    const/16 v1, 0x1a

    .line 210
    .line 211
    if-ne v1, p1, :cond_9

    .line 212
    .line 213
    check-cast p2, Ljava/lang/String;

    .line 214
    .line 215
    iput-object p2, p0, Lq8/Ic;->g0:Ljava/lang/String;

    .line 216
    .line 217
    monitor-enter p0

    .line 218
    :try_start_e
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 219
    .line 220
    const-wide/16 v2, 0x200

    .line 221
    .line 222
    or-long/2addr p1, v2

    .line 223
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 224
    .line 225
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 226
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 230
    .line 231
    .line 232
    return v0

    .line 233
    :catchall_7
    move-exception p1

    .line 234
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 235
    throw p1

    .line 236
    :cond_9
    const/16 v1, 0x18c

    .line 237
    .line 238
    if-ne v1, p1, :cond_a

    .line 239
    .line 240
    check-cast p2, Ljava/lang/Boolean;

    .line 241
    .line 242
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 243
    .line 244
    .line 245
    move-result p1

    .line 246
    iput-boolean p1, p0, Lq8/Ic;->n0:Z

    .line 247
    .line 248
    monitor-enter p0

    .line 249
    :try_start_10
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 250
    .line 251
    const-wide/16 v2, 0x400

    .line 252
    .line 253
    or-long/2addr p1, v2

    .line 254
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 255
    .line 256
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 257
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 261
    .line 262
    .line 263
    return v0

    .line 264
    :catchall_8
    move-exception p1

    .line 265
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 266
    throw p1

    .line 267
    :cond_a
    const/16 v1, 0x83

    .line 268
    .line 269
    if-ne v1, p1, :cond_b

    .line 270
    .line 271
    check-cast p2, Ljava/lang/Integer;

    .line 272
    .line 273
    iput-object p2, p0, Lq8/Ic;->l0:Ljava/lang/Integer;

    .line 274
    .line 275
    monitor-enter p0

    .line 276
    :try_start_12
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 277
    .line 278
    const-wide/16 v2, 0x800

    .line 279
    .line 280
    or-long/2addr p1, v2

    .line 281
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 282
    .line 283
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 284
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 288
    .line 289
    .line 290
    return v0

    .line 291
    :catchall_9
    move-exception p1

    .line 292
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 293
    throw p1

    .line 294
    :cond_b
    const/16 v1, 0x1b9

    .line 295
    .line 296
    if-ne v1, p1, :cond_c

    .line 297
    .line 298
    check-cast p2, Ljava/lang/String;

    .line 299
    .line 300
    iput-object p2, p0, Lq8/Ic;->h0:Ljava/lang/String;

    .line 301
    .line 302
    monitor-enter p0

    .line 303
    :try_start_14
    iget-wide p1, p0, Lq8/Jc;->r0:J

    .line 304
    .line 305
    const-wide/16 v2, 0x1000

    .line 306
    .line 307
    or-long/2addr p1, v2

    .line 308
    iput-wide p1, p0, Lq8/Jc;->r0:J

    .line 309
    .line 310
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 311
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 312
    .line 313
    .line 314
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 315
    .line 316
    .line 317
    return v0

    .line 318
    :catchall_a
    move-exception p1

    .line 319
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 320
    throw p1

    .line 321
    :cond_c
    const/4 p0, 0x0

    .line 322
    return p0
.end method

.method public final l()V
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Jc;->r0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Jc;->r0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Ic;->m0:F

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Ic;->o0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v9, v1, Lq8/Ic;->f0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/Ic;->i0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/Ic;->j0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v12, v1, Lq8/Ic;->p0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/Ic;->k0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/Ic;->g0:Ljava/lang/String;

    .line 26
    .line 27
    iget-boolean v13, v1, Lq8/Ic;->n0:Z

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Ic;->l0:Ljava/lang/Integer;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Ic;->h0:Ljava/lang/String;

    .line 32
    .line 33
    const-wide/16 v21, 0x2010

    .line 34
    .line 35
    and-long v16, v2, v21

    .line 36
    .line 37
    cmp-long v16, v16, v4

    .line 38
    .line 39
    const/16 v17, 0x8

    .line 40
    .line 41
    const/16 v18, 0x1

    .line 42
    .line 43
    const/16 v19, 0x0

    .line 44
    .line 45
    if-eqz v16, :cond_4

    .line 46
    .line 47
    if-nez v7, :cond_0

    .line 48
    .line 49
    move/from16 v20, v18

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    move/from16 v20, v19

    .line 53
    .line 54
    :goto_0
    if-eqz v16, :cond_2

    .line 55
    .line 56
    if-eqz v20, :cond_1

    .line 57
    .line 58
    const-wide/32 v23, 0x800000

    .line 59
    .line 60
    .line 61
    :goto_1
    or-long v2, v2, v23

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    const-wide/32 v23, 0x400000

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_2
    if-eqz v20, :cond_3

    .line 69
    .line 70
    move/from16 v16, v17

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    move/from16 v16, v19

    .line 74
    .line 75
    :goto_3
    move-wide/from16 v23, v4

    .line 76
    .line 77
    move/from16 v4, v16

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    move-wide/from16 v23, v4

    .line 81
    .line 82
    move/from16 v4, v19

    .line 83
    .line 84
    :goto_4
    const-wide/16 v25, 0x2020

    .line 85
    .line 86
    and-long v27, v2, v25

    .line 87
    .line 88
    cmp-long v5, v27, v23

    .line 89
    .line 90
    if-eqz v5, :cond_a

    .line 91
    .line 92
    if-nez v8, :cond_5

    .line 93
    .line 94
    move/from16 v16, v18

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_5
    move/from16 v16, v19

    .line 98
    .line 99
    :goto_5
    if-eqz v5, :cond_7

    .line 100
    .line 101
    if-eqz v16, :cond_6

    .line 102
    .line 103
    const-wide/32 v27, 0x2008000

    .line 104
    .line 105
    .line 106
    :goto_6
    or-long v2, v2, v27

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_6
    const-wide/32 v27, 0x1004000

    .line 110
    .line 111
    .line 112
    goto :goto_6

    .line 113
    :cond_7
    :goto_7
    if-eqz v16, :cond_8

    .line 114
    .line 115
    move/from16 v5, v17

    .line 116
    .line 117
    goto :goto_8

    .line 118
    :cond_8
    move/from16 v5, v19

    .line 119
    .line 120
    :goto_8
    if-eqz v16, :cond_9

    .line 121
    .line 122
    const/16 v16, 0x2

    .line 123
    .line 124
    goto :goto_9

    .line 125
    :cond_9
    move/from16 v16, v18

    .line 126
    .line 127
    :goto_9
    move/from16 v29, v16

    .line 128
    .line 129
    goto :goto_a

    .line 130
    :cond_a
    move/from16 v5, v19

    .line 131
    .line 132
    move/from16 v29, v5

    .line 133
    .line 134
    :goto_a
    const-wide/16 v27, 0x2040

    .line 135
    .line 136
    and-long v30, v2, v27

    .line 137
    .line 138
    cmp-long v16, v30, v23

    .line 139
    .line 140
    if-eqz v16, :cond_f

    .line 141
    .line 142
    if-nez v12, :cond_b

    .line 143
    .line 144
    move/from16 v20, v18

    .line 145
    .line 146
    goto :goto_b

    .line 147
    :cond_b
    move/from16 v20, v19

    .line 148
    .line 149
    :goto_b
    if-eqz v16, :cond_d

    .line 150
    .line 151
    if-eqz v20, :cond_c

    .line 152
    .line 153
    const-wide/32 v30, 0x20000

    .line 154
    .line 155
    .line 156
    :goto_c
    or-long v2, v2, v30

    .line 157
    .line 158
    goto :goto_d

    .line 159
    :cond_c
    const-wide/32 v30, 0x10000

    .line 160
    .line 161
    .line 162
    goto :goto_c

    .line 163
    :cond_d
    :goto_d
    if-eqz v20, :cond_e

    .line 164
    .line 165
    move/from16 v16, v17

    .line 166
    .line 167
    goto :goto_e

    .line 168
    :cond_e
    move/from16 v16, v19

    .line 169
    .line 170
    :goto_e
    move/from16 v40, v16

    .line 171
    .line 172
    move/from16 v16, v0

    .line 173
    .line 174
    move/from16 v0, v40

    .line 175
    .line 176
    goto :goto_f

    .line 177
    :cond_f
    move/from16 v16, v0

    .line 178
    .line 179
    move/from16 v0, v19

    .line 180
    .line 181
    :goto_f
    const-wide/16 v30, 0x2400

    .line 182
    .line 183
    and-long v32, v2, v30

    .line 184
    .line 185
    cmp-long v20, v32, v23

    .line 186
    .line 187
    if-eqz v20, :cond_13

    .line 188
    .line 189
    if-eqz v20, :cond_11

    .line 190
    .line 191
    if-eqz v13, :cond_10

    .line 192
    .line 193
    const-wide/32 v32, 0x200000

    .line 194
    .line 195
    .line 196
    :goto_10
    or-long v2, v2, v32

    .line 197
    .line 198
    goto :goto_11

    .line 199
    :cond_10
    const-wide/32 v32, 0x100000

    .line 200
    .line 201
    .line 202
    goto :goto_10

    .line 203
    :cond_11
    :goto_11
    if-eqz v13, :cond_12

    .line 204
    .line 205
    move/from16 v17, v19

    .line 206
    .line 207
    :cond_12
    move/from16 v13, v17

    .line 208
    .line 209
    goto :goto_12

    .line 210
    :cond_13
    move/from16 v13, v19

    .line 211
    .line 212
    :goto_12
    const-wide/16 v32, 0x2801

    .line 213
    .line 214
    and-long v34, v2, v32

    .line 215
    .line 216
    cmp-long v17, v34, v23

    .line 217
    .line 218
    const-wide/32 v34, 0x4000000

    .line 219
    .line 220
    .line 221
    if-eqz v17, :cond_17

    .line 222
    .line 223
    invoke-static {v14}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 224
    .line 225
    .line 226
    move-result v14

    .line 227
    move-wide/from16 v36, v2

    .line 228
    .line 229
    const/16 v2, 0x1e

    .line 230
    .line 231
    if-ne v14, v2, :cond_14

    .line 232
    .line 233
    move/from16 v2, v18

    .line 234
    .line 235
    goto :goto_13

    .line 236
    :cond_14
    move/from16 v2, v19

    .line 237
    .line 238
    :goto_13
    if-eqz v17, :cond_15

    .line 239
    .line 240
    if-eqz v2, :cond_16

    .line 241
    .line 242
    const-wide/32 v38, 0x8000000

    .line 243
    .line 244
    .line 245
    or-long v36, v36, v38

    .line 246
    .line 247
    :cond_15
    :goto_14
    move/from16 v40, v14

    .line 248
    .line 249
    move v14, v2

    .line 250
    move/from16 v2, v40

    .line 251
    .line 252
    goto :goto_15

    .line 253
    :cond_16
    or-long v36, v36, v34

    .line 254
    .line 255
    goto :goto_14

    .line 256
    :cond_17
    move-wide/from16 v36, v2

    .line 257
    .line 258
    move/from16 v2, v19

    .line 259
    .line 260
    move v14, v2

    .line 261
    :goto_15
    and-long v34, v36, v34

    .line 262
    .line 263
    cmp-long v3, v34, v23

    .line 264
    .line 265
    if-eqz v3, :cond_18

    .line 266
    .line 267
    const/16 v3, 0x1b

    .line 268
    .line 269
    if-ne v2, v3, :cond_18

    .line 270
    .line 271
    move/from16 v2, v18

    .line 272
    .line 273
    goto :goto_16

    .line 274
    :cond_18
    move/from16 v2, v19

    .line 275
    .line 276
    :goto_16
    and-long v34, v36, v32

    .line 277
    .line 278
    cmp-long v3, v34, v23

    .line 279
    .line 280
    if-eqz v3, :cond_1c

    .line 281
    .line 282
    if-eqz v14, :cond_19

    .line 283
    .line 284
    goto :goto_17

    .line 285
    :cond_19
    move/from16 v18, v2

    .line 286
    .line 287
    :goto_17
    if-eqz v3, :cond_1b

    .line 288
    .line 289
    if-eqz v18, :cond_1a

    .line 290
    .line 291
    const-wide/32 v2, 0x80000

    .line 292
    .line 293
    .line 294
    :goto_18
    or-long v2, v36, v2

    .line 295
    .line 296
    move/from16 v19, v18

    .line 297
    .line 298
    goto :goto_19

    .line 299
    :cond_1a
    const-wide/32 v2, 0x40000

    .line 300
    .line 301
    .line 302
    goto :goto_18

    .line 303
    :cond_1b
    move/from16 v19, v18

    .line 304
    .line 305
    :cond_1c
    move-wide/from16 v2, v36

    .line 306
    .line 307
    :goto_19
    and-long v17, v2, v32

    .line 308
    .line 309
    cmp-long v32, v17, v23

    .line 310
    .line 311
    if-eqz v32, :cond_1d

    .line 312
    .line 313
    if-eqz v19, :cond_1e

    .line 314
    .line 315
    const/high16 v14, 0x3f800000    # 1.0f

    .line 316
    .line 317
    move/from16 v16, v14

    .line 318
    .line 319
    goto :goto_1a

    .line 320
    :cond_1d
    const/16 v16, 0x0

    .line 321
    .line 322
    :cond_1e
    :goto_1a
    const-wide/16 v17, 0x2080

    .line 323
    .line 324
    and-long v17, v2, v17

    .line 325
    .line 326
    cmp-long v14, v17, v23

    .line 327
    .line 328
    if-eqz v14, :cond_1f

    .line 329
    .line 330
    iget-object v14, v1, Lq8/Ic;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 331
    .line 332
    invoke-static {v14, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 333
    .line 334
    .line 335
    :cond_1f
    and-long v17, v2, v30

    .line 336
    .line 337
    cmp-long v10, v17, v23

    .line 338
    .line 339
    if-eqz v10, :cond_20

    .line 340
    .line 341
    iget-object v10, v1, Lq8/Jc;->q0:Landroid/view/View;

    .line 342
    .line 343
    invoke-virtual {v10, v13}, Landroid/view/View;->setVisibility(I)V

    .line 344
    .line 345
    .line 346
    :cond_20
    const-wide/16 v13, 0x2002

    .line 347
    .line 348
    and-long/2addr v13, v2

    .line 349
    cmp-long v10, v13, v23

    .line 350
    .line 351
    if-eqz v10, :cond_21

    .line 352
    .line 353
    iget-object v10, v1, Lq8/Ic;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 354
    .line 355
    invoke-static {v10, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 356
    .line 357
    .line 358
    :cond_21
    and-long v13, v2, v27

    .line 359
    .line 360
    cmp-long v6, v13, v23

    .line 361
    .line 362
    if-eqz v6, :cond_22

    .line 363
    .line 364
    iget-object v6, v1, Lq8/Ic;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 365
    .line 366
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 370
    .line 371
    move-object v10, v0

    .line 372
    check-cast v10, Lq8/w0;

    .line 373
    .line 374
    move-object v0, v11

    .line 375
    iget-object v11, v1, Lq8/Ic;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 376
    .line 377
    const/16 v19, 0x0

    .line 378
    .line 379
    const/16 v20, 0x0

    .line 380
    .line 381
    const/4 v13, 0x0

    .line 382
    const/4 v14, 0x0

    .line 383
    move-object v6, v15

    .line 384
    const/4 v15, 0x0

    .line 385
    move/from16 v17, v16

    .line 386
    .line 387
    const/16 v16, 0x0

    .line 388
    .line 389
    move/from16 v18, v17

    .line 390
    .line 391
    const/16 v17, 0x0

    .line 392
    .line 393
    move/from16 v27, v18

    .line 394
    .line 395
    const/16 v18, 0x0

    .line 396
    .line 397
    move-wide/from16 v40, v2

    .line 398
    .line 399
    move/from16 v2, v27

    .line 400
    .line 401
    move-wide/from16 v27, v40

    .line 402
    .line 403
    invoke-static/range {v10 .. v20}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 404
    .line 405
    .line 406
    goto :goto_1b

    .line 407
    :cond_22
    move-wide/from16 v27, v2

    .line 408
    .line 409
    move-object v0, v11

    .line 410
    move-object v6, v15

    .line 411
    move/from16 v2, v16

    .line 412
    .line 413
    :goto_1b
    if-eqz v32, :cond_23

    .line 414
    .line 415
    iget-object v3, v1, Lq8/Ic;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 416
    .line 417
    invoke-virtual {v3, v2}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 418
    .line 419
    .line 420
    :cond_23
    const-wide/16 v2, 0x2200

    .line 421
    .line 422
    and-long v2, v27, v2

    .line 423
    .line 424
    cmp-long v2, v2, v23

    .line 425
    .line 426
    if-eqz v2, :cond_24

    .line 427
    .line 428
    iget-object v2, v1, Lq8/Ic;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 429
    .line 430
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 431
    .line 432
    .line 433
    :cond_24
    const-wide/16 v2, 0x2004

    .line 434
    .line 435
    and-long v2, v27, v2

    .line 436
    .line 437
    cmp-long v0, v2, v23

    .line 438
    .line 439
    if-eqz v0, :cond_25

    .line 440
    .line 441
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 442
    .line 443
    check-cast v0, Lq8/w0;

    .line 444
    .line 445
    move-object v2, v8

    .line 446
    iget-object v8, v1, Lq8/Ic;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 447
    .line 448
    const/16 v16, 0x0

    .line 449
    .line 450
    const/16 v17, 0x0

    .line 451
    .line 452
    const/4 v10, 0x0

    .line 453
    const/4 v11, 0x0

    .line 454
    const/4 v12, 0x0

    .line 455
    const/4 v13, 0x0

    .line 456
    const/4 v14, 0x0

    .line 457
    const/4 v15, 0x0

    .line 458
    move-object/from16 v40, v7

    .line 459
    .line 460
    move-object v7, v0

    .line 461
    move-object/from16 v0, v40

    .line 462
    .line 463
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 464
    .line 465
    .line 466
    goto :goto_1c

    .line 467
    :cond_25
    move-object v0, v7

    .line 468
    move-object v2, v8

    .line 469
    :goto_1c
    and-long v7, v27, v25

    .line 470
    .line 471
    cmp-long v3, v7, v23

    .line 472
    .line 473
    if-eqz v3, :cond_26

    .line 474
    .line 475
    iget-object v3, v1, Lq8/Ic;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 476
    .line 477
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 478
    .line 479
    .line 480
    iget-object v2, v1, Lq8/Ic;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 481
    .line 482
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 483
    .line 484
    .line 485
    iget-object v2, v1, Lq8/Ic;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 486
    .line 487
    move/from16 v3, v29

    .line 488
    .line 489
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 490
    .line 491
    .line 492
    :cond_26
    and-long v2, v27, v21

    .line 493
    .line 494
    cmp-long v2, v2, v23

    .line 495
    .line 496
    if-eqz v2, :cond_27

    .line 497
    .line 498
    iget-object v2, v1, Lq8/Ic;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 499
    .line 500
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 501
    .line 502
    .line 503
    iget-object v0, v1, Lq8/Ic;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 504
    .line 505
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 506
    .line 507
    .line 508
    :cond_27
    const-wide/16 v2, 0x3000

    .line 509
    .line 510
    and-long v2, v27, v2

    .line 511
    .line 512
    cmp-long v0, v2, v23

    .line 513
    .line 514
    if-eqz v0, :cond_28

    .line 515
    .line 516
    iget-object v0, v1, Lq8/Ic;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 517
    .line 518
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 519
    .line 520
    .line 521
    :cond_28
    return-void

    .line 522
    :catchall_0
    move-exception v0

    .line 523
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 524
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Jc;->r0:J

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
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Jc;->r0:J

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

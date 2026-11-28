.class public final Lq8/Le;
.super Lq8/Ke;
.source "MusicApp"


# static fields
.field public static final s0:Landroid/util/SparseIntArray;


# instance fields
.field public final p0:Landroid/widget/LinearLayout;

.field public final q0:Lcom/apple/android/music/common/views/CustomTextView;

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
    sput-object v0, Lq8/Le;->s0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0704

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
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/Le;->s0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0x9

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
    const/4 v1, 0x3

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v1, 0x4

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v7, v1

    .line 20
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/4 v1, 0x6

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v8, v1

    .line 26
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    check-cast v1, Lcom/apple/android/music/common/SquareFrameLayout;

    .line 33
    .line 34
    const/4 v1, 0x5

    .line 35
    aget-object v1, v0, v1

    .line 36
    .line 37
    move-object v9, v1

    .line 38
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    move-object v10, v1

    .line 44
    check-cast v10, Lcom/apple/android/music/common/CustomImageView;

    .line 45
    .line 46
    move-object v3, p0

    .line 47
    move-object v4, p1

    .line 48
    move-object v5, p2

    .line 49
    invoke-direct/range {v3 .. v10}, Lq8/Ke;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;)V

    .line 50
    .line 51
    .line 52
    const-wide/16 p0, -0x1

    .line 53
    .line 54
    iput-wide p0, v3, Lq8/Le;->r0:J

    .line 55
    .line 56
    iget-object p0, v3, Lq8/Ke;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, v3, Lq8/Ke;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, v3, Lq8/Ke;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x0

    .line 72
    aget-object p0, v0, p0

    .line 73
    .line 74
    check-cast p0, Landroid/widget/FrameLayout;

    .line 75
    .line 76
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/4 p0, 0x2

    .line 80
    aget-object p0, v0, p0

    .line 81
    .line 82
    check-cast p0, Landroid/widget/LinearLayout;

    .line 83
    .line 84
    iput-object p0, v3, Lq8/Le;->p0:Landroid/widget/LinearLayout;

    .line 85
    .line 86
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const/4 p0, 0x7

    .line 90
    aget-object p0, v0, p0

    .line 91
    .line 92
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 93
    .line 94
    iput-object p0, v3, Lq8/Le;->q0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, v3, Lq8/Ke;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, v3, Lq8/Ke;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 105
    .line 106
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const p0, 0x7f0a02dc

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Lq8/Le;->x()V

    .line 116
    .line 117
    .line 118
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
    iput p1, p0, Lq8/Ke;->l0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Le;->r0:J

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
    const/16 v1, 0xe0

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
    iput-boolean p1, p0, Lq8/Ke;->i0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Le;->r0:J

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
    const/16 v1, 0xbe

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/String;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Ke;->k0:Ljava/lang/String;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0xdf

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput-boolean p1, p0, Lq8/Ke;->h0:Z

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0x5d

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Integer;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    iput p1, p0, Lq8/Ke;->j0:I

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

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
    const/16 v1, 0x46

    .line 154
    .line 155
    if-ne v1, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Ljava/lang/String;

    .line 158
    .line 159
    iput-object p2, p0, Lq8/Ke;->g0:Ljava/lang/String;

    .line 160
    .line 161
    monitor-enter p0

    .line 162
    :try_start_a
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 163
    .line 164
    const-wide/16 v2, 0x20

    .line 165
    .line 166
    or-long/2addr p1, v2

    .line 167
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 168
    .line 169
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 170
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 174
    .line 175
    .line 176
    return v0

    .line 177
    :catchall_5
    move-exception p1

    .line 178
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 179
    throw p1

    .line 180
    :cond_5
    const/16 v1, 0x6c

    .line 181
    .line 182
    if-ne v1, p1, :cond_6

    .line 183
    .line 184
    check-cast p2, Ljava/lang/String;

    .line 185
    .line 186
    iput-object p2, p0, Lq8/Ke;->e0:Ljava/lang/String;

    .line 187
    .line 188
    monitor-enter p0

    .line 189
    :try_start_c
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 190
    .line 191
    const-wide/16 v2, 0x40

    .line 192
    .line 193
    or-long/2addr p1, v2

    .line 194
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 195
    .line 196
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 197
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 201
    .line 202
    .line 203
    return v0

    .line 204
    :catchall_6
    move-exception p1

    .line 205
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 206
    throw p1

    .line 207
    :cond_6
    const/16 v1, 0x1a8

    .line 208
    .line 209
    if-ne v1, p1, :cond_7

    .line 210
    .line 211
    check-cast p2, Ljava/lang/String;

    .line 212
    .line 213
    iput-object p2, p0, Lq8/Ke;->d0:Ljava/lang/String;

    .line 214
    .line 215
    monitor-enter p0

    .line 216
    :try_start_e
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 217
    .line 218
    const-wide/16 v2, 0x80

    .line 219
    .line 220
    or-long/2addr p1, v2

    .line 221
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 222
    .line 223
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 224
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 228
    .line 229
    .line 230
    return v0

    .line 231
    :catchall_7
    move-exception p1

    .line 232
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 233
    throw p1

    .line 234
    :cond_7
    const/16 v1, 0x1a

    .line 235
    .line 236
    if-ne v1, p1, :cond_8

    .line 237
    .line 238
    check-cast p2, Ljava/lang/String;

    .line 239
    .line 240
    iput-object p2, p0, Lq8/Ke;->m0:Ljava/lang/String;

    .line 241
    .line 242
    monitor-enter p0

    .line 243
    :try_start_10
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 244
    .line 245
    const-wide/16 v2, 0x100

    .line 246
    .line 247
    or-long/2addr p1, v2

    .line 248
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 249
    .line 250
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 251
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 255
    .line 256
    .line 257
    return v0

    .line 258
    :catchall_8
    move-exception p1

    .line 259
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 260
    throw p1

    .line 261
    :cond_8
    const/16 v1, 0x1c

    .line 262
    .line 263
    if-ne v1, p1, :cond_9

    .line 264
    .line 265
    check-cast p2, Lcom/apple/android/music/i0;

    .line 266
    .line 267
    iput-object p2, p0, Lq8/Ke;->o0:Lcom/apple/android/music/i0;

    .line 268
    .line 269
    monitor-enter p0

    .line 270
    :try_start_12
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 271
    .line 272
    const-wide/16 v2, 0x200

    .line 273
    .line 274
    or-long/2addr p1, v2

    .line 275
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 276
    .line 277
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 278
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 282
    .line 283
    .line 284
    return v0

    .line 285
    :catchall_9
    move-exception p1

    .line 286
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 287
    throw p1

    .line 288
    :cond_9
    const/16 v1, 0x83

    .line 289
    .line 290
    if-ne v1, p1, :cond_a

    .line 291
    .line 292
    check-cast p2, Ljava/lang/Integer;

    .line 293
    .line 294
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 295
    .line 296
    .line 297
    move-result p1

    .line 298
    iput p1, p0, Lq8/Ke;->n0:I

    .line 299
    .line 300
    monitor-enter p0

    .line 301
    :try_start_14
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 302
    .line 303
    const-wide/16 v2, 0x400

    .line 304
    .line 305
    or-long/2addr p1, v2

    .line 306
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 307
    .line 308
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 309
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 313
    .line 314
    .line 315
    return v0

    .line 316
    :catchall_a
    move-exception p1

    .line 317
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 318
    throw p1

    .line 319
    :cond_a
    const/16 v1, 0x1b9

    .line 320
    .line 321
    if-ne v1, p1, :cond_b

    .line 322
    .line 323
    check-cast p2, Ljava/lang/String;

    .line 324
    .line 325
    iput-object p2, p0, Lq8/Ke;->c0:Ljava/lang/String;

    .line 326
    .line 327
    monitor-enter p0

    .line 328
    :try_start_16
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 329
    .line 330
    const-wide/16 v2, 0x800

    .line 331
    .line 332
    or-long/2addr p1, v2

    .line 333
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 334
    .line 335
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 336
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 340
    .line 341
    .line 342
    return v0

    .line 343
    :catchall_b
    move-exception p1

    .line 344
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 345
    throw p1

    .line 346
    :cond_b
    const/16 v1, 0x45

    .line 347
    .line 348
    if-ne v1, p1, :cond_c

    .line 349
    .line 350
    check-cast p2, Ljava/lang/String;

    .line 351
    .line 352
    iput-object p2, p0, Lq8/Ke;->f0:Ljava/lang/String;

    .line 353
    .line 354
    monitor-enter p0

    .line 355
    :try_start_18
    iget-wide p1, p0, Lq8/Le;->r0:J

    .line 356
    .line 357
    const-wide/16 v2, 0x1000

    .line 358
    .line 359
    or-long/2addr p1, v2

    .line 360
    iput-wide p1, p0, Lq8/Le;->r0:J

    .line 361
    .line 362
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 363
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 367
    .line 368
    .line 369
    return v0

    .line 370
    :catchall_c
    move-exception p1

    .line 371
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 372
    throw p1

    .line 373
    :cond_c
    const/4 p0, 0x0

    .line 374
    return p0
.end method

.method public final l()V
    .locals 50

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Le;->r0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Le;->r0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Ke;->l0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Ke;->i0:Z

    .line 14
    .line 15
    iget-object v9, v1, Lq8/Ke;->k0:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v7, v1, Lq8/Ke;->h0:Z

    .line 18
    .line 19
    iget v8, v1, Lq8/Ke;->j0:I

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Ke;->g0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Ke;->e0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/Ke;->d0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/Ke;->m0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/Ke;->o0:Lcom/apple/android/music/i0;

    .line 30
    .line 31
    iget v15, v1, Lq8/Ke;->n0:I

    .line 32
    .line 33
    move-wide/from16 v16, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Ke;->c0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Ke;->f0:Ljava/lang/String;

    .line 38
    .line 39
    const-wide/16 v18, 0x280a

    .line 40
    .line 41
    and-long v20, v2, v18

    .line 42
    .line 43
    cmp-long v20, v20, v16

    .line 44
    .line 45
    const-wide/16 v21, 0x2800

    .line 46
    .line 47
    const/16 v23, 0x8

    .line 48
    .line 49
    const/16 v24, 0x0

    .line 50
    .line 51
    if-eqz v20, :cond_3

    .line 52
    .line 53
    and-long v25, v2, v21

    .line 54
    .line 55
    cmp-long v20, v25, v16

    .line 56
    .line 57
    if-eqz v20, :cond_3

    .line 58
    .line 59
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v25

    .line 63
    if-eqz v20, :cond_1

    .line 64
    .line 65
    if-eqz v25, :cond_0

    .line 66
    .line 67
    const-wide/32 v26, 0x2000000

    .line 68
    .line 69
    .line 70
    :goto_0
    or-long v2, v2, v26

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    const-wide/32 v26, 0x1000000

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    :goto_1
    if-eqz v25, :cond_2

    .line 78
    .line 79
    move/from16 v20, v23

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    move/from16 v20, v24

    .line 83
    .line 84
    :goto_2
    move-wide/from16 v25, v2

    .line 85
    .line 86
    move/from16 v2, v20

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_3
    move-wide/from16 v25, v2

    .line 90
    .line 91
    move/from16 v2, v24

    .line 92
    .line 93
    :goto_3
    const-wide/16 v27, 0x3010

    .line 94
    .line 95
    and-long v29, v25, v27

    .line 96
    .line 97
    cmp-long v3, v29, v16

    .line 98
    .line 99
    const-wide/32 v29, 0x20000

    .line 100
    .line 101
    .line 102
    const/16 v20, 0x1

    .line 103
    .line 104
    if-eqz v3, :cond_6

    .line 105
    .line 106
    move/from16 v31, v3

    .line 107
    .line 108
    const/16 v3, 0xc

    .line 109
    .line 110
    if-ne v8, v3, :cond_4

    .line 111
    .line 112
    move/from16 v3, v20

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    move/from16 v3, v24

    .line 116
    .line 117
    :goto_4
    if-eqz v31, :cond_7

    .line 118
    .line 119
    if-eqz v3, :cond_5

    .line 120
    .line 121
    or-long v25, v25, v29

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_5
    const-wide/32 v31, 0x10000

    .line 125
    .line 126
    .line 127
    or-long v25, v25, v31

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_6
    move/from16 v3, v24

    .line 131
    .line 132
    :cond_7
    :goto_5
    const-wide/16 v31, 0x2020

    .line 133
    .line 134
    and-long v33, v25, v31

    .line 135
    .line 136
    cmp-long v8, v33, v16

    .line 137
    .line 138
    if-eqz v8, :cond_a

    .line 139
    .line 140
    if-nez v10, :cond_8

    .line 141
    .line 142
    move/from16 v33, v20

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_8
    move/from16 v33, v24

    .line 146
    .line 147
    :goto_6
    if-eqz v8, :cond_b

    .line 148
    .line 149
    if-eqz v33, :cond_9

    .line 150
    .line 151
    const-wide/32 v34, 0x8000000

    .line 152
    .line 153
    .line 154
    :goto_7
    or-long v25, v25, v34

    .line 155
    .line 156
    goto :goto_8

    .line 157
    :cond_9
    const-wide/32 v34, 0x4000000

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :cond_a
    move/from16 v33, v24

    .line 162
    .line 163
    :cond_b
    :goto_8
    const-wide/16 v34, 0x2040

    .line 164
    .line 165
    and-long v36, v25, v34

    .line 166
    .line 167
    cmp-long v8, v36, v16

    .line 168
    .line 169
    if-eqz v8, :cond_e

    .line 170
    .line 171
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v36

    .line 175
    if-eqz v8, :cond_d

    .line 176
    .line 177
    if-eqz v36, :cond_c

    .line 178
    .line 179
    const-wide/32 v37, 0x800000

    .line 180
    .line 181
    .line 182
    :goto_9
    or-long v25, v25, v37

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_c
    const-wide/32 v37, 0x400000

    .line 186
    .line 187
    .line 188
    goto :goto_9

    .line 189
    :cond_d
    :goto_a
    if-eqz v36, :cond_e

    .line 190
    .line 191
    move/from16 v8, v23

    .line 192
    .line 193
    goto :goto_b

    .line 194
    :cond_e
    move/from16 v8, v24

    .line 195
    .line 196
    :goto_b
    const-wide/16 v36, 0x2080

    .line 197
    .line 198
    and-long v38, v25, v36

    .line 199
    .line 200
    cmp-long v38, v38, v16

    .line 201
    .line 202
    if-eqz v38, :cond_12

    .line 203
    .line 204
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 205
    .line 206
    .line 207
    move-result v39

    .line 208
    if-eqz v38, :cond_10

    .line 209
    .line 210
    if-eqz v39, :cond_f

    .line 211
    .line 212
    const-wide/32 v40, 0x80000

    .line 213
    .line 214
    .line 215
    :goto_c
    or-long v25, v25, v40

    .line 216
    .line 217
    goto :goto_d

    .line 218
    :cond_f
    const-wide/32 v40, 0x40000

    .line 219
    .line 220
    .line 221
    goto :goto_c

    .line 222
    :cond_10
    :goto_d
    if-eqz v39, :cond_11

    .line 223
    .line 224
    move/from16 v38, v23

    .line 225
    .line 226
    goto :goto_e

    .line 227
    :cond_11
    move/from16 v38, v24

    .line 228
    .line 229
    :goto_e
    move/from16 v49, v38

    .line 230
    .line 231
    move/from16 v38, v3

    .line 232
    .line 233
    move/from16 v3, v49

    .line 234
    .line 235
    goto :goto_f

    .line 236
    :cond_12
    move/from16 v38, v3

    .line 237
    .line 238
    move/from16 v3, v24

    .line 239
    .line 240
    :goto_f
    const-wide/16 v39, 0x3000

    .line 241
    .line 242
    and-long v41, v25, v39

    .line 243
    .line 244
    cmp-long v41, v41, v16

    .line 245
    .line 246
    const-wide/32 v42, 0x100000

    .line 247
    .line 248
    .line 249
    const-wide/32 v44, 0x200000

    .line 250
    .line 251
    .line 252
    if-eqz v41, :cond_15

    .line 253
    .line 254
    if-nez v5, :cond_13

    .line 255
    .line 256
    move/from16 v46, v20

    .line 257
    .line 258
    goto :goto_10

    .line 259
    :cond_13
    move/from16 v46, v24

    .line 260
    .line 261
    :goto_10
    if-eqz v41, :cond_16

    .line 262
    .line 263
    if-eqz v46, :cond_14

    .line 264
    .line 265
    or-long v25, v25, v44

    .line 266
    .line 267
    goto :goto_11

    .line 268
    :cond_14
    or-long v25, v25, v42

    .line 269
    .line 270
    goto :goto_11

    .line 271
    :cond_15
    move/from16 v46, v24

    .line 272
    .line 273
    :cond_16
    :goto_11
    and-long v47, v25, v31

    .line 274
    .line 275
    cmp-long v41, v47, v16

    .line 276
    .line 277
    const/16 v47, 0x0

    .line 278
    .line 279
    if-eqz v41, :cond_18

    .line 280
    .line 281
    if-eqz v33, :cond_17

    .line 282
    .line 283
    const-string v10, ""

    .line 284
    .line 285
    :cond_17
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 286
    .line 287
    .line 288
    move-result-object v10

    .line 289
    goto :goto_12

    .line 290
    :cond_18
    move-object/from16 v10, v47

    .line 291
    .line 292
    :goto_12
    and-long v29, v25, v29

    .line 293
    .line 294
    cmp-long v29, v29, v16

    .line 295
    .line 296
    if-eqz v29, :cond_1c

    .line 297
    .line 298
    if-nez v5, :cond_19

    .line 299
    .line 300
    goto :goto_13

    .line 301
    :cond_19
    move/from16 v20, v24

    .line 302
    .line 303
    :goto_13
    and-long v29, v25, v39

    .line 304
    .line 305
    cmp-long v29, v29, v16

    .line 306
    .line 307
    if-eqz v29, :cond_1a

    .line 308
    .line 309
    if-eqz v20, :cond_1b

    .line 310
    .line 311
    or-long v25, v25, v44

    .line 312
    .line 313
    :cond_1a
    :goto_14
    move/from16 v46, v20

    .line 314
    .line 315
    goto :goto_15

    .line 316
    :cond_1b
    or-long v25, v25, v42

    .line 317
    .line 318
    goto :goto_14

    .line 319
    :cond_1c
    :goto_15
    and-long v29, v25, v27

    .line 320
    .line 321
    cmp-long v20, v29, v16

    .line 322
    .line 323
    if-eqz v20, :cond_21

    .line 324
    .line 325
    if-eqz v38, :cond_1d

    .line 326
    .line 327
    move/from16 v29, v46

    .line 328
    .line 329
    goto :goto_16

    .line 330
    :cond_1d
    move/from16 v29, v24

    .line 331
    .line 332
    :goto_16
    if-eqz v20, :cond_1f

    .line 333
    .line 334
    if-eqz v29, :cond_1e

    .line 335
    .line 336
    const-wide/32 v41, 0x8000

    .line 337
    .line 338
    .line 339
    :goto_17
    or-long v25, v25, v41

    .line 340
    .line 341
    goto :goto_18

    .line 342
    :cond_1e
    const-wide/16 v41, 0x4000

    .line 343
    .line 344
    goto :goto_17

    .line 345
    :cond_1f
    :goto_18
    if-eqz v29, :cond_20

    .line 346
    .line 347
    goto :goto_19

    .line 348
    :cond_20
    move/from16 v23, v24

    .line 349
    .line 350
    :goto_19
    move-object/from16 v20, v5

    .line 351
    .line 352
    move/from16 v5, v23

    .line 353
    .line 354
    goto :goto_1a

    .line 355
    :cond_21
    move-object/from16 v20, v5

    .line 356
    .line 357
    move/from16 v5, v24

    .line 358
    .line 359
    :goto_1a
    and-long v23, v25, v39

    .line 360
    .line 361
    cmp-long v23, v23, v16

    .line 362
    .line 363
    if-eqz v23, :cond_23

    .line 364
    .line 365
    if-eqz v46, :cond_22

    .line 366
    .line 367
    const-string v20, ""

    .line 368
    .line 369
    :cond_22
    invoke-static/range {v20 .. v20}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 370
    .line 371
    .line 372
    move-result-object v47

    .line 373
    :cond_23
    move-object/from16 v20, v9

    .line 374
    .line 375
    move-object/from16 v9, v47

    .line 376
    .line 377
    if-eqz v23, :cond_24

    .line 378
    .line 379
    move-object/from16 v23, v14

    .line 380
    .line 381
    iget-object v14, v1, Lq8/Ke;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 382
    .line 383
    invoke-static {v14, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    goto :goto_1b

    .line 387
    :cond_24
    move-object/from16 v23, v14

    .line 388
    .line 389
    :goto_1b
    and-long v29, v25, v31

    .line 390
    .line 391
    cmp-long v9, v29, v16

    .line 392
    .line 393
    if-eqz v9, :cond_25

    .line 394
    .line 395
    iget-object v9, v1, Lq8/Ke;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 396
    .line 397
    invoke-static {v9, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 398
    .line 399
    .line 400
    :cond_25
    and-long v9, v25, v36

    .line 401
    .line 402
    cmp-long v9, v9, v16

    .line 403
    .line 404
    if-eqz v9, :cond_26

    .line 405
    .line 406
    iget-object v9, v1, Lq8/Ke;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 407
    .line 408
    invoke-virtual {v9, v3}, Landroid/view/View;->setVisibility(I)V

    .line 409
    .line 410
    .line 411
    iget-object v3, v1, Lq8/Ke;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 412
    .line 413
    invoke-static {v3, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 414
    .line 415
    .line 416
    :cond_26
    and-long v9, v25, v27

    .line 417
    .line 418
    cmp-long v3, v9, v16

    .line 419
    .line 420
    if-eqz v3, :cond_27

    .line 421
    .line 422
    iget-object v3, v1, Lq8/Le;->p0:Landroid/widget/LinearLayout;

    .line 423
    .line 424
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 425
    .line 426
    .line 427
    :cond_27
    and-long v9, v25, v34

    .line 428
    .line 429
    cmp-long v3, v9, v16

    .line 430
    .line 431
    if-eqz v3, :cond_28

    .line 432
    .line 433
    iget-object v3, v1, Lq8/Le;->q0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 434
    .line 435
    invoke-virtual {v3, v8}, Landroid/view/View;->setVisibility(I)V

    .line 436
    .line 437
    .line 438
    iget-object v3, v1, Lq8/Le;->q0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 439
    .line 440
    invoke-static {v3, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 441
    .line 442
    .line 443
    :cond_28
    and-long v8, v25, v21

    .line 444
    .line 445
    cmp-long v3, v8, v16

    .line 446
    .line 447
    if-eqz v3, :cond_29

    .line 448
    .line 449
    iget-object v3, v1, Lq8/Ke;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 450
    .line 451
    invoke-static {v3, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 452
    .line 453
    .line 454
    iget-object v3, v1, Lq8/Ke;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 455
    .line 456
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 457
    .line 458
    .line 459
    :cond_29
    and-long v2, v25, v18

    .line 460
    .line 461
    cmp-long v2, v2, v16

    .line 462
    .line 463
    if-eqz v2, :cond_2a

    .line 464
    .line 465
    iget-object v2, v1, Lq8/Ke;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 466
    .line 467
    invoke-static {v2, v7, v6, v4}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 468
    .line 469
    .line 470
    :cond_2a
    const-wide/16 v2, 0x2100

    .line 471
    .line 472
    and-long v2, v25, v2

    .line 473
    .line 474
    cmp-long v2, v2, v16

    .line 475
    .line 476
    if-eqz v2, :cond_2b

    .line 477
    .line 478
    iget-object v2, v1, Lq8/Ke;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 479
    .line 480
    invoke-virtual {v2, v13}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 481
    .line 482
    .line 483
    :cond_2b
    const-wide/16 v2, 0x2001

    .line 484
    .line 485
    and-long v2, v25, v2

    .line 486
    .line 487
    cmp-long v2, v2, v16

    .line 488
    .line 489
    if-eqz v2, :cond_2c

    .line 490
    .line 491
    iget-object v2, v1, Lq8/Ke;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 492
    .line 493
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 494
    .line 495
    .line 496
    :cond_2c
    const-wide/16 v2, 0x2604

    .line 497
    .line 498
    and-long v2, v25, v2

    .line 499
    .line 500
    cmp-long v0, v2, v16

    .line 501
    .line 502
    if-eqz v0, :cond_2d

    .line 503
    .line 504
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 505
    .line 506
    move-object v7, v0

    .line 507
    check-cast v7, Lq8/w0;

    .line 508
    .line 509
    iget-object v8, v1, Lq8/Ke;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 510
    .line 511
    sget-object v13, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 512
    .line 513
    const/4 v12, 0x0

    .line 514
    move/from16 v16, v15

    .line 515
    .line 516
    const/4 v15, 0x0

    .line 517
    const/4 v10, 0x0

    .line 518
    const/4 v11, 0x0

    .line 519
    const/16 v17, 0x0

    .line 520
    .line 521
    move-object/from16 v9, v20

    .line 522
    .line 523
    move-object/from16 v14, v23

    .line 524
    .line 525
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 526
    .line 527
    .line 528
    :cond_2d
    return-void

    .line 529
    :catchall_0
    move-exception v0

    .line 530
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 531
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Le;->r0:J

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
    iput-wide v0, p0, Lq8/Le;->r0:J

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

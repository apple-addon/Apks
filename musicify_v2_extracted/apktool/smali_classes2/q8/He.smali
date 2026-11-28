.class public final Lq8/He;
.super Lq8/Ge;
.source "MusicApp"


# static fields
.field public static final s0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final q0:Lq8/Rd;

.field public r0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/He;->s0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "social_badges"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x6

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d074f

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object v0, Lq8/He;->s0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x2

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v9, v1

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    aget-object v1, v0, v1

    .line 35
    .line 36
    move-object v10, v1

    .line 37
    check-cast v10, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    aget-object v1, v0, v1

    .line 41
    .line 42
    move-object v11, v1

    .line 43
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    move-object v3, p0

    .line 46
    move-object v4, p1

    .line 47
    move-object v5, p2

    .line 48
    invoke-direct/range {v3 .. v11}, Lq8/Ge;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 49
    .line 50
    .line 51
    const-wide/16 p0, -0x1

    .line 52
    .line 53
    iput-wide p0, v3, Lq8/He;->r0:J

    .line 54
    .line 55
    iget-object p0, v3, Lq8/Ge;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v3, Lq8/Ge;->Y:Landroid/widget/FrameLayout;

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const/4 p0, 0x6

    .line 66
    aget-object p0, v0, p0

    .line 67
    .line 68
    check-cast p0, Lq8/Rd;

    .line 69
    .line 70
    iput-object p0, v3, Lq8/He;->q0:Lq8/Rd;

    .line 71
    .line 72
    if-eqz p0, :cond_0

    .line 73
    .line 74
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 75
    .line 76
    :cond_0
    iget-object p0, v3, Lq8/Ge;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p0, v3, Lq8/Ge;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 82
    .line 83
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v3, Lq8/Ge;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v3, Lq8/Ge;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 92
    .line 93
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    const p0, 0x7f0a02dc

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3}, Lq8/He;->x()V

    .line 103
    .line 104
    .line 105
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
    iput p1, p0, Lq8/Ge;->l0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/He;->r0:J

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
    iput-boolean p1, p0, Lq8/Ge;->o0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/He;->r0:J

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
    const/16 v1, 0xdf

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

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
    iput-boolean p1, p0, Lq8/Ge;->n0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x4

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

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
    const/16 v1, 0xb5

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Float;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/Ge;->p0:Ljava/lang/Float;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/He;->r0:J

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
    const/16 v1, 0x29

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/util/List;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Ge;->m0:Ljava/util/List;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x1a

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Ge;->e0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/16 v1, 0x1a9

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Ge;->j0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 191
    .line 192
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 193
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :catchall_6
    move-exception p1

    .line 201
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 202
    throw p1

    .line 203
    :cond_6
    const/16 v1, 0xbe

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Ge;->d0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/He;->r0:J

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
    const/16 v1, 0x1a8

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/String;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Ge;->i0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x100

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/He;->r0:J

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
    const/16 v1, 0x143

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/Integer;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Ge;->f0:Ljava/lang/Integer;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x200

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/He;->r0:J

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
    const/16 v1, 0x1c

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Lcom/apple/android/music/i0;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Ge;->g0:Lcom/apple/android/music/i0;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x400

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 299
    .line 300
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 301
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 305
    .line 306
    .line 307
    return v0

    .line 308
    :catchall_a
    move-exception p1

    .line 309
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 310
    throw p1

    .line 311
    :cond_a
    const/16 v1, 0x83

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/Integer;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/Ge;->k0:Ljava/lang/Integer;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x800

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 326
    .line 327
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 328
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 332
    .line 333
    .line 334
    return v0

    .line 335
    :catchall_b
    move-exception p1

    .line 336
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 337
    throw p1

    .line 338
    :cond_b
    const/16 v1, 0x1b9

    .line 339
    .line 340
    if-ne v1, p1, :cond_c

    .line 341
    .line 342
    check-cast p2, Ljava/lang/String;

    .line 343
    .line 344
    iput-object p2, p0, Lq8/Ge;->h0:Ljava/lang/String;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/He;->r0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x1000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/He;->r0:J

    .line 353
    .line 354
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 355
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 359
    .line 360
    .line 361
    return v0

    .line 362
    :catchall_c
    move-exception p1

    .line 363
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 364
    throw p1

    .line 365
    :cond_c
    const/4 p0, 0x0

    .line 366
    return p0
.end method

.method public final l()V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/He;->r0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/He;->r0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Ge;->l0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Ge;->o0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Ge;->n0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Ge;->p0:Ljava/lang/Float;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Ge;->m0:Ljava/util/List;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Ge;->e0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Ge;->j0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v14, v1, Lq8/Ge;->d0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/Ge;->i0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/Ge;->f0:Ljava/lang/Integer;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/Ge;->g0:Lcom/apple/android/music/i0;

    .line 32
    .line 33
    move-wide/from16 v23, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Ge;->k0:Ljava/lang/Integer;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Ge;->h0:Ljava/lang/String;

    .line 38
    .line 39
    const-wide/16 v16, 0x2001

    .line 40
    .line 41
    and-long v18, v2, v16

    .line 42
    .line 43
    cmp-long v18, v18, v23

    .line 44
    .line 45
    const/16 v19, 0x0

    .line 46
    .line 47
    const/16 v20, 0x1

    .line 48
    .line 49
    const/16 v21, 0x0

    .line 50
    .line 51
    if-eqz v18, :cond_4

    .line 52
    .line 53
    const/high16 v22, 0x3f800000    # 1.0f

    .line 54
    .line 55
    cmpl-float v22, v0, v22

    .line 56
    .line 57
    if-lez v22, :cond_0

    .line 58
    .line 59
    move/from16 v22, v20

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    move/from16 v22, v21

    .line 63
    .line 64
    :goto_0
    if-eqz v18, :cond_2

    .line 65
    .line 66
    if-eqz v22, :cond_1

    .line 67
    .line 68
    const-wide/32 v25, 0x20000

    .line 69
    .line 70
    .line 71
    :goto_1
    or-long v2, v2, v25

    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    const-wide/32 v25, 0x10000

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_2
    :goto_2
    move-wide/from16 v25, v2

    .line 79
    .line 80
    iget-object v2, v1, Lq8/Ge;->Y:Landroid/widget/FrameLayout;

    .line 81
    .line 82
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    if-eqz v22, :cond_3

    .line 87
    .line 88
    const v3, 0x7f140bf1

    .line 89
    .line 90
    .line 91
    :goto_3
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    goto :goto_4

    .line 96
    :cond_3
    const v3, 0x7f140ac9

    .line 97
    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_4
    move-wide/from16 v25, v2

    .line 101
    .line 102
    move-object/from16 v2, v19

    .line 103
    .line 104
    :goto_4
    const-wide/16 v27, 0x2008

    .line 105
    .line 106
    and-long v29, v25, v27

    .line 107
    .line 108
    cmp-long v3, v29, v23

    .line 109
    .line 110
    if-eqz v3, :cond_5

    .line 111
    .line 112
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 113
    .line 114
    .line 115
    move-result v3

    .line 116
    goto :goto_5

    .line 117
    :cond_5
    const/4 v3, 0x0

    .line 118
    :goto_5
    const-wide/16 v29, 0x2040

    .line 119
    .line 120
    and-long v31, v25, v29

    .line 121
    .line 122
    cmp-long v8, v31, v23

    .line 123
    .line 124
    const/16 v18, 0x8

    .line 125
    .line 126
    if-eqz v8, :cond_c

    .line 127
    .line 128
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 129
    .line 130
    .line 131
    move-result v22

    .line 132
    if-nez v11, :cond_6

    .line 133
    .line 134
    move/from16 v31, v20

    .line 135
    .line 136
    goto :goto_6

    .line 137
    :cond_6
    move/from16 v31, v21

    .line 138
    .line 139
    :goto_6
    if-eqz v8, :cond_8

    .line 140
    .line 141
    if-eqz v22, :cond_7

    .line 142
    .line 143
    const-wide/32 v32, 0x8000

    .line 144
    .line 145
    .line 146
    :goto_7
    or-long v25, v25, v32

    .line 147
    .line 148
    goto :goto_8

    .line 149
    :cond_7
    const-wide/16 v32, 0x4000

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    :goto_8
    and-long v32, v25, v29

    .line 153
    .line 154
    cmp-long v8, v32, v23

    .line 155
    .line 156
    if-eqz v8, :cond_a

    .line 157
    .line 158
    if-eqz v31, :cond_9

    .line 159
    .line 160
    const-wide/32 v32, 0x2000000

    .line 161
    .line 162
    .line 163
    :goto_9
    or-long v25, v25, v32

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_9
    const-wide/32 v32, 0x1000000

    .line 167
    .line 168
    .line 169
    goto :goto_9

    .line 170
    :cond_a
    :goto_a
    if-eqz v22, :cond_b

    .line 171
    .line 172
    move/from16 v8, v18

    .line 173
    .line 174
    goto :goto_b

    .line 175
    :cond_b
    move/from16 v8, v21

    .line 176
    .line 177
    goto :goto_b

    .line 178
    :cond_c
    move/from16 v8, v21

    .line 179
    .line 180
    move/from16 v31, v8

    .line 181
    .line 182
    :goto_b
    const-wide/16 v32, 0x2e80

    .line 183
    .line 184
    and-long v34, v25, v32

    .line 185
    .line 186
    cmp-long v22, v34, v23

    .line 187
    .line 188
    const-wide/16 v34, 0x2400

    .line 189
    .line 190
    if-eqz v22, :cond_11

    .line 191
    .line 192
    and-long v36, v25, v34

    .line 193
    .line 194
    cmp-long v22, v36, v23

    .line 195
    .line 196
    move-object/from16 v36, v4

    .line 197
    .line 198
    if-eqz v22, :cond_f

    .line 199
    .line 200
    sget-object v4, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 201
    .line 202
    if-ne v15, v4, :cond_d

    .line 203
    .line 204
    move/from16 v4, v20

    .line 205
    .line 206
    goto :goto_c

    .line 207
    :cond_d
    move/from16 v4, v21

    .line 208
    .line 209
    :goto_c
    if-eqz v22, :cond_10

    .line 210
    .line 211
    if-eqz v4, :cond_e

    .line 212
    .line 213
    const-wide/32 v37, 0x800000

    .line 214
    .line 215
    .line 216
    :goto_d
    or-long v25, v25, v37

    .line 217
    .line 218
    goto :goto_e

    .line 219
    :cond_e
    const-wide/32 v37, 0x400000

    .line 220
    .line 221
    .line 222
    goto :goto_d

    .line 223
    :cond_f
    move/from16 v4, v21

    .line 224
    .line 225
    :cond_10
    :goto_e
    invoke-static/range {v36 .. v36}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 226
    .line 227
    .line 228
    move-result v22

    .line 229
    goto :goto_f

    .line 230
    :cond_11
    move/from16 v4, v21

    .line 231
    .line 232
    move/from16 v22, v4

    .line 233
    .line 234
    :goto_f
    const-wide/16 v36, 0x2100

    .line 235
    .line 236
    and-long v38, v25, v36

    .line 237
    .line 238
    cmp-long v38, v38, v23

    .line 239
    .line 240
    if-eqz v38, :cond_18

    .line 241
    .line 242
    if-nez v12, :cond_12

    .line 243
    .line 244
    goto :goto_10

    .line 245
    :cond_12
    move/from16 v20, v21

    .line 246
    .line 247
    :goto_10
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v39

    .line 251
    if-eqz v38, :cond_14

    .line 252
    .line 253
    if-eqz v20, :cond_13

    .line 254
    .line 255
    const-wide/32 v40, 0x80000

    .line 256
    .line 257
    .line 258
    :goto_11
    or-long v25, v25, v40

    .line 259
    .line 260
    goto :goto_12

    .line 261
    :cond_13
    const-wide/32 v40, 0x40000

    .line 262
    .line 263
    .line 264
    goto :goto_11

    .line 265
    :cond_14
    :goto_12
    and-long v40, v25, v36

    .line 266
    .line 267
    cmp-long v38, v40, v23

    .line 268
    .line 269
    if-eqz v38, :cond_16

    .line 270
    .line 271
    if-eqz v39, :cond_15

    .line 272
    .line 273
    const-wide/32 v40, 0x200000

    .line 274
    .line 275
    .line 276
    :goto_13
    or-long v25, v25, v40

    .line 277
    .line 278
    goto :goto_14

    .line 279
    :cond_15
    const-wide/32 v40, 0x100000

    .line 280
    .line 281
    .line 282
    goto :goto_13

    .line 283
    :cond_16
    :goto_14
    if-eqz v39, :cond_17

    .line 284
    .line 285
    move/from16 v21, v18

    .line 286
    .line 287
    :cond_17
    move/from16 v42, v21

    .line 288
    .line 289
    move/from16 v21, v20

    .line 290
    .line 291
    goto :goto_15

    .line 292
    :cond_18
    move/from16 v42, v21

    .line 293
    .line 294
    :goto_15
    and-long v36, v25, v36

    .line 295
    .line 296
    cmp-long v36, v36, v23

    .line 297
    .line 298
    if-eqz v36, :cond_1a

    .line 299
    .line 300
    if-eqz v21, :cond_19

    .line 301
    .line 302
    const-string v12, ""

    .line 303
    .line 304
    :cond_19
    invoke-static {v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 305
    .line 306
    .line 307
    move-result-object v12

    .line 308
    goto :goto_16

    .line 309
    :cond_1a
    move-object/from16 v12, v19

    .line 310
    .line 311
    :goto_16
    and-long v20, v25, v29

    .line 312
    .line 313
    cmp-long v29, v20, v23

    .line 314
    .line 315
    if-eqz v29, :cond_1c

    .line 316
    .line 317
    if-eqz v31, :cond_1b

    .line 318
    .line 319
    const-string v11, ""

    .line 320
    .line 321
    :cond_1b
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 322
    .line 323
    .line 324
    move-result-object v19

    .line 325
    :cond_1c
    move-object/from16 v11, v19

    .line 326
    .line 327
    and-long v16, v25, v16

    .line 328
    .line 329
    cmp-long v16, v16, v23

    .line 330
    .line 331
    if-eqz v16, :cond_1d

    .line 332
    .line 333
    move-object/from16 v16, v12

    .line 334
    .line 335
    iget-object v12, v1, Lq8/Ge;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 336
    .line 337
    invoke-virtual {v12, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 338
    .line 339
    .line 340
    iget-object v0, v1, Lq8/Ge;->Y:Landroid/widget/FrameLayout;

    .line 341
    .line 342
    invoke-static {v0, v2}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    goto :goto_17

    .line 346
    :cond_1d
    move-object/from16 v16, v12

    .line 347
    .line 348
    :goto_17
    and-long v17, v25, v34

    .line 349
    .line 350
    cmp-long v0, v17, v23

    .line 351
    .line 352
    if-eqz v0, :cond_1e

    .line 353
    .line 354
    iget-object v0, v1, Lq8/Ge;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 355
    .line 356
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 357
    .line 358
    .line 359
    :cond_1e
    const-wide/16 v17, 0x2020

    .line 360
    .line 361
    and-long v17, v25, v17

    .line 362
    .line 363
    cmp-long v0, v17, v23

    .line 364
    .line 365
    if-eqz v0, :cond_1f

    .line 366
    .line 367
    iget-object v0, v1, Lq8/Ge;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 368
    .line 369
    invoke-virtual {v0, v10}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    :cond_1f
    and-long v17, v25, v32

    .line 373
    .line 374
    cmp-long v0, v17, v23

    .line 375
    .line 376
    if-eqz v0, :cond_20

    .line 377
    .line 378
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 379
    .line 380
    move-object v12, v0

    .line 381
    check-cast v12, Lq8/w0;

    .line 382
    .line 383
    move-object/from16 v20, v13

    .line 384
    .line 385
    iget-object v13, v1, Lq8/Ge;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 386
    .line 387
    const/16 v17, 0x0

    .line 388
    .line 389
    const/16 v18, 0x0

    .line 390
    .line 391
    move-object/from16 v19, v15

    .line 392
    .line 393
    const/4 v15, 0x0

    .line 394
    move-object/from16 v0, v16

    .line 395
    .line 396
    const/16 v16, 0x0

    .line 397
    .line 398
    move/from16 v21, v22

    .line 399
    .line 400
    const/16 v22, 0x0

    .line 401
    .line 402
    invoke-static/range {v12 .. v22}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 403
    .line 404
    .line 405
    goto :goto_18

    .line 406
    :cond_20
    move-object/from16 v0, v16

    .line 407
    .line 408
    :goto_18
    const-wide/16 v12, 0x2010

    .line 409
    .line 410
    and-long v12, v25, v12

    .line 411
    .line 412
    cmp-long v2, v12, v23

    .line 413
    .line 414
    if-eqz v2, :cond_21

    .line 415
    .line 416
    iget-object v2, v1, Lq8/He;->q0:Lq8/Rd;

    .line 417
    .line 418
    invoke-virtual {v2, v9}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 419
    .line 420
    .line 421
    :cond_21
    if-eqz v29, :cond_22

    .line 422
    .line 423
    iget-object v2, v1, Lq8/Ge;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 424
    .line 425
    invoke-static {v2, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 426
    .line 427
    .line 428
    iget-object v2, v1, Lq8/Ge;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 429
    .line 430
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 431
    .line 432
    .line 433
    :cond_22
    if-eqz v36, :cond_23

    .line 434
    .line 435
    iget-object v2, v1, Lq8/Ge;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 436
    .line 437
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 438
    .line 439
    .line 440
    iget-object v0, v1, Lq8/Ge;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 441
    .line 442
    move/from16 v2, v42

    .line 443
    .line 444
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 445
    .line 446
    .line 447
    :cond_23
    and-long v8, v25, v27

    .line 448
    .line 449
    cmp-long v0, v8, v23

    .line 450
    .line 451
    if-eqz v0, :cond_24

    .line 452
    .line 453
    iget-object v0, v1, Lq8/Ge;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 454
    .line 455
    invoke-static {v0, v3}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 456
    .line 457
    .line 458
    iget-object v0, v1, Lq8/Ge;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 459
    .line 460
    invoke-static {v0, v3}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 461
    .line 462
    .line 463
    :cond_24
    const-wide/16 v2, 0x3000

    .line 464
    .line 465
    and-long v2, v25, v2

    .line 466
    .line 467
    cmp-long v0, v2, v23

    .line 468
    .line 469
    if-eqz v0, :cond_25

    .line 470
    .line 471
    iget-object v0, v1, Lq8/Ge;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 472
    .line 473
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 474
    .line 475
    .line 476
    :cond_25
    const-wide/16 v2, 0x3006

    .line 477
    .line 478
    and-long v2, v25, v2

    .line 479
    .line 480
    cmp-long v0, v2, v23

    .line 481
    .line 482
    if-eqz v0, :cond_26

    .line 483
    .line 484
    iget-object v0, v1, Lq8/Ge;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 485
    .line 486
    invoke-static {v0, v7, v6, v5}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 487
    .line 488
    .line 489
    :cond_26
    iget-object v0, v1, Lq8/He;->q0:Lq8/Rd;

    .line 490
    .line 491
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 492
    .line 493
    .line 494
    return-void

    .line 495
    :catchall_0
    move-exception v0

    .line 496
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 497
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/He;->r0:J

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
    iget-object p0, p0, Lq8/He;->q0:Lq8/Rd;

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
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/He;->r0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/He;->q0:Lq8/Rd;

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

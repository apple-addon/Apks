.class public final Lq8/Pe;
.super Lq8/Oe;
.source "MusicApp"


# static fields
.field public static final r0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final p0:Lq8/Rd;

.field public q0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/Pe;->r0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v2, 0x5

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
    .locals 11

    .line 1
    sget-object v0, Lq8/Pe;->r0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x6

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
    move-object v8, v1

    .line 13
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v5, v1

    .line 19
    check-cast v5, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v9, v1

    .line 25
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v6, v1

    .line 31
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    aget-object v1, v0, v1

    .line 35
    .line 36
    move-object v10, v1

    .line 37
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    move-object v3, p0

    .line 40
    move-object v7, p1

    .line 41
    move-object v4, p2

    .line 42
    invoke-direct/range {v3 .. v10}, Lq8/Oe;-><init>(Landroid/view/View;Landroid/widget/FrameLayout;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 43
    .line 44
    .line 45
    const-wide/16 p0, -0x1

    .line 46
    .line 47
    iput-wide p0, v3, Lq8/Pe;->q0:J

    .line 48
    .line 49
    iget-object p0, v3, Lq8/Oe;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 50
    .line 51
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v3, Lq8/Oe;->Y:Landroid/widget/FrameLayout;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 p0, 0x5

    .line 60
    aget-object p0, v0, p0

    .line 61
    .line 62
    check-cast p0, Lq8/Rd;

    .line 63
    .line 64
    iput-object p0, v3, Lq8/Pe;->p0:Lq8/Rd;

    .line 65
    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 69
    .line 70
    :cond_0
    iget-object p0, v3, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, v3, Lq8/Oe;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, v3, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const p0, 0x7f0a02dc

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3}, Lq8/Pe;->x()V

    .line 92
    .line 93
    .line 94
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
    check-cast p3, Landroidx/lifecycle/H;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Pe;->q0:J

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

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lq8/Pe;->p0:Lq8/Rd;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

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
    iput p1, p0, Lq8/Oe;->l0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    iput-boolean p1, p0, Lq8/Oe;->m0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    iput-boolean p1, p0, Lq8/Oe;->n0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/16 v1, 0xd1

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Boolean;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput-boolean p1, p0, Lq8/Oe;->e0:Z

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x10

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/Pe;->q0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v0

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v1, 0x29

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/util/List;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/Oe;->o0:Ljava/util/List;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x20

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/16 v1, 0x1a

    .line 154
    .line 155
    if-ne v1, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Ljava/lang/String;

    .line 158
    .line 159
    iput-object p2, p0, Lq8/Oe;->f0:Ljava/lang/String;

    .line 160
    .line 161
    monitor-enter p0

    .line 162
    :try_start_a
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 163
    .line 164
    const-wide/16 v2, 0x40

    .line 165
    .line 166
    or-long/2addr p1, v2

    .line 167
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/16 v1, 0x50

    .line 181
    .line 182
    if-ne v1, p1, :cond_6

    .line 183
    .line 184
    check-cast p2, Ljava/lang/String;

    .line 185
    .line 186
    iput-object p2, p0, Lq8/Oe;->d0:Ljava/lang/String;

    .line 187
    .line 188
    monitor-enter p0

    .line 189
    :try_start_c
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 190
    .line 191
    const-wide/16 v2, 0x80

    .line 192
    .line 193
    or-long/2addr p1, v2

    .line 194
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    iput-object p2, p0, Lq8/Oe;->j0:Ljava/lang/String;

    .line 214
    .line 215
    monitor-enter p0

    .line 216
    :try_start_e
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 217
    .line 218
    const-wide/16 v2, 0x100

    .line 219
    .line 220
    or-long/2addr p1, v2

    .line 221
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/16 v1, 0x143

    .line 235
    .line 236
    if-ne v1, p1, :cond_8

    .line 237
    .line 238
    check-cast p2, Ljava/lang/Integer;

    .line 239
    .line 240
    iput-object p2, p0, Lq8/Oe;->g0:Ljava/lang/Integer;

    .line 241
    .line 242
    monitor-enter p0

    .line 243
    :try_start_10
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 244
    .line 245
    const-wide/16 v2, 0x200

    .line 246
    .line 247
    or-long/2addr p1, v2

    .line 248
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    iput-object p2, p0, Lq8/Oe;->h0:Lcom/apple/android/music/i0;

    .line 268
    .line 269
    monitor-enter p0

    .line 270
    :try_start_12
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 271
    .line 272
    const-wide/16 v2, 0x400

    .line 273
    .line 274
    or-long/2addr p1, v2

    .line 275
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    iput-object p2, p0, Lq8/Oe;->k0:Ljava/lang/Integer;

    .line 295
    .line 296
    monitor-enter p0

    .line 297
    :try_start_14
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 298
    .line 299
    const-wide/16 v2, 0x800

    .line 300
    .line 301
    or-long/2addr p1, v2

    .line 302
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/16 v1, 0x1b9

    .line 316
    .line 317
    if-ne v1, p1, :cond_b

    .line 318
    .line 319
    check-cast p2, Ljava/lang/String;

    .line 320
    .line 321
    iput-object p2, p0, Lq8/Oe;->i0:Ljava/lang/String;

    .line 322
    .line 323
    monitor-enter p0

    .line 324
    :try_start_16
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 325
    .line 326
    const-wide/16 v2, 0x1000

    .line 327
    .line 328
    or-long/2addr p1, v2

    .line 329
    iput-wide p1, p0, Lq8/Pe;->q0:J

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
    const/4 v1, 0x0

    .line 343
    const/16 v2, 0xbf

    .line 344
    .line 345
    if-ne v2, p1, :cond_c

    .line 346
    .line 347
    check-cast p2, Landroidx/lifecycle/H;

    .line 348
    .line 349
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 350
    .line 351
    .line 352
    iput-object p2, p0, Lq8/Oe;->c0:Landroidx/lifecycle/H;

    .line 353
    .line 354
    monitor-enter p0

    .line 355
    :try_start_18
    iget-wide p1, p0, Lq8/Pe;->q0:J

    .line 356
    .line 357
    const-wide/16 v3, 0x1

    .line 358
    .line 359
    or-long/2addr p1, v3

    .line 360
    iput-wide p1, p0, Lq8/Pe;->q0:J

    .line 361
    .line 362
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 363
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 44

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Pe;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Pe;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Oe;->l0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Oe;->m0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Oe;->n0:Z

    .line 16
    .line 17
    iget-boolean v13, v1, Lq8/Oe;->e0:Z

    .line 18
    .line 19
    iget-object v8, v1, Lq8/Oe;->o0:Ljava/util/List;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/Oe;->f0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v12, v1, Lq8/Oe;->d0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v10, v1, Lq8/Oe;->j0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v11, v1, Lq8/Oe;->g0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v15, v1, Lq8/Oe;->h0:Lcom/apple/android/music/i0;

    .line 30
    .line 31
    iget-object v14, v1, Lq8/Oe;->k0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v19, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Oe;->i0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Oe;->c0:Landroidx/lifecycle/H;

    .line 38
    .line 39
    const-wide/16 v16, 0x2002

    .line 40
    .line 41
    and-long v21, v2, v16

    .line 42
    .line 43
    cmp-long v18, v21, v19

    .line 44
    .line 45
    move-wide/from16 v21, v2

    .line 46
    .line 47
    const/16 v23, 0x0

    .line 48
    .line 49
    if-eqz v18, :cond_4

    .line 50
    .line 51
    const/high16 v24, 0x3f800000    # 1.0f

    .line 52
    .line 53
    cmpl-float v24, v0, v24

    .line 54
    .line 55
    if-lez v24, :cond_0

    .line 56
    .line 57
    const/16 v24, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move/from16 v24, v23

    .line 61
    .line 62
    :goto_0
    if-eqz v18, :cond_2

    .line 63
    .line 64
    if-eqz v24, :cond_1

    .line 65
    .line 66
    const-wide/32 v25, 0x20000

    .line 67
    .line 68
    .line 69
    :goto_1
    or-long v21, v21, v25

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_1
    const-wide/32 v25, 0x10000

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    :goto_2
    if-eqz v24, :cond_3

    .line 77
    .line 78
    iget-object v3, v1, Lq8/Oe;->Y:Landroid/widget/FrameLayout;

    .line 79
    .line 80
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    const v2, 0x7f140bf1

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    iget-object v2, v1, Lq8/Oe;->Y:Landroid/widget/FrameLayout;

    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    const v3, 0x7f140ac9

    .line 99
    .line 100
    .line 101
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    goto :goto_3

    .line 106
    :cond_4
    const/4 v2, 0x0

    .line 107
    :goto_3
    const-wide/16 v25, 0x2e91

    .line 108
    .line 109
    and-long v27, v21, v25

    .line 110
    .line 111
    cmp-long v3, v27, v19

    .line 112
    .line 113
    const-wide/32 v27, 0x8000000

    .line 114
    .line 115
    .line 116
    move/from16 v29, v3

    .line 117
    .line 118
    const-wide/16 v30, 0x2400

    .line 119
    .line 120
    if-eqz v29, :cond_13

    .line 121
    .line 122
    and-long v32, v21, v30

    .line 123
    .line 124
    cmp-long v29, v32, v19

    .line 125
    .line 126
    if-eqz v29, :cond_a

    .line 127
    .line 128
    sget-object v3, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 129
    .line 130
    if-ne v15, v3, :cond_5

    .line 131
    .line 132
    const/4 v3, 0x1

    .line 133
    goto :goto_4

    .line 134
    :cond_5
    move/from16 v3, v23

    .line 135
    .line 136
    :goto_4
    if-eqz v29, :cond_7

    .line 137
    .line 138
    if-eqz v3, :cond_6

    .line 139
    .line 140
    const-wide/32 v33, 0x22800000

    .line 141
    .line 142
    .line 143
    :goto_5
    or-long v21, v21, v33

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_6
    const-wide/32 v33, 0x11400000

    .line 147
    .line 148
    .line 149
    goto :goto_5

    .line 150
    :cond_7
    :goto_6
    if-eqz v3, :cond_8

    .line 151
    .line 152
    const/16 v29, 0x11

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_8
    const v29, 0x800003

    .line 156
    .line 157
    .line 158
    :goto_7
    if-eqz v3, :cond_9

    .line 159
    .line 160
    const/16 v33, 0x4

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_9
    const/16 v33, 0x5

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :cond_a
    move/from16 v3, v23

    .line 167
    .line 168
    move/from16 v29, v3

    .line 169
    .line 170
    move/from16 v33, v29

    .line 171
    .line 172
    :goto_8
    invoke-static {v14}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 173
    .line 174
    .line 175
    move-result v14

    .line 176
    if-eqz v5, :cond_b

    .line 177
    .line 178
    invoke-virtual {v5}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object v5

    .line 182
    check-cast v5, [Ljava/lang/String;

    .line 183
    .line 184
    goto :goto_9

    .line 185
    :cond_b
    const/4 v5, 0x0

    .line 186
    :goto_9
    move/from16 v34, v3

    .line 187
    .line 188
    if-eqz v5, :cond_c

    .line 189
    .line 190
    array-length v3, v5

    .line 191
    :goto_a
    move-object/from16 v24, v5

    .line 192
    .line 193
    const/4 v5, 0x1

    .line 194
    goto :goto_b

    .line 195
    :cond_c
    move/from16 v3, v23

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :goto_b
    if-ne v3, v5, :cond_d

    .line 199
    .line 200
    move/from16 v35, v5

    .line 201
    .line 202
    goto :goto_c

    .line 203
    :cond_d
    move/from16 v35, v23

    .line 204
    .line 205
    :goto_c
    if-le v3, v5, :cond_e

    .line 206
    .line 207
    move v3, v5

    .line 208
    goto :goto_d

    .line 209
    :cond_e
    move/from16 v3, v23

    .line 210
    .line 211
    :goto_d
    and-long v36, v21, v25

    .line 212
    .line 213
    cmp-long v36, v36, v19

    .line 214
    .line 215
    if-eqz v36, :cond_10

    .line 216
    .line 217
    if-eqz v35, :cond_f

    .line 218
    .line 219
    or-long v21, v21, v27

    .line 220
    .line 221
    goto :goto_e

    .line 222
    :cond_f
    const-wide/32 v36, 0x4000000

    .line 223
    .line 224
    .line 225
    or-long v21, v21, v36

    .line 226
    .line 227
    :cond_10
    :goto_e
    and-long v36, v21, v25

    .line 228
    .line 229
    cmp-long v36, v36, v19

    .line 230
    .line 231
    if-eqz v36, :cond_11

    .line 232
    .line 233
    if-eqz v3, :cond_12

    .line 234
    .line 235
    const-wide/32 v36, 0x8000

    .line 236
    .line 237
    .line 238
    :goto_f
    or-long v21, v21, v36

    .line 239
    .line 240
    :cond_11
    move/from16 v5, v29

    .line 241
    .line 242
    move-object/from16 v29, v8

    .line 243
    .line 244
    move/from16 v8, v33

    .line 245
    .line 246
    move/from16 v43, v14

    .line 247
    .line 248
    move v14, v3

    .line 249
    move/from16 v3, v34

    .line 250
    .line 251
    move-wide/from16 v33, v16

    .line 252
    .line 253
    move/from16 v17, v43

    .line 254
    .line 255
    goto :goto_10

    .line 256
    :cond_12
    const-wide/16 v36, 0x4000

    .line 257
    .line 258
    goto :goto_f

    .line 259
    :cond_13
    move-object/from16 v29, v8

    .line 260
    .line 261
    move-wide/from16 v33, v16

    .line 262
    .line 263
    move/from16 v3, v23

    .line 264
    .line 265
    move v5, v3

    .line 266
    move v8, v5

    .line 267
    move v14, v8

    .line 268
    move/from16 v17, v14

    .line 269
    .line 270
    move/from16 v35, v17

    .line 271
    .line 272
    const/16 v24, 0x0

    .line 273
    .line 274
    :goto_10
    const-wide/16 v36, 0x2100

    .line 275
    .line 276
    and-long v38, v21, v36

    .line 277
    .line 278
    cmp-long v38, v38, v19

    .line 279
    .line 280
    if-eqz v38, :cond_1a

    .line 281
    .line 282
    if-nez v10, :cond_14

    .line 283
    .line 284
    const/16 v23, 0x1

    .line 285
    .line 286
    :cond_14
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 287
    .line 288
    .line 289
    move-result v39

    .line 290
    if-eqz v38, :cond_16

    .line 291
    .line 292
    if-eqz v23, :cond_15

    .line 293
    .line 294
    const-wide/32 v40, 0x200000

    .line 295
    .line 296
    .line 297
    :goto_11
    or-long v21, v21, v40

    .line 298
    .line 299
    goto :goto_12

    .line 300
    :cond_15
    const-wide/32 v40, 0x100000

    .line 301
    .line 302
    .line 303
    goto :goto_11

    .line 304
    :cond_16
    :goto_12
    and-long v40, v21, v36

    .line 305
    .line 306
    cmp-long v38, v40, v19

    .line 307
    .line 308
    if-eqz v38, :cond_18

    .line 309
    .line 310
    if-eqz v39, :cond_17

    .line 311
    .line 312
    const-wide/32 v40, 0x80000

    .line 313
    .line 314
    .line 315
    :goto_13
    or-long v21, v21, v40

    .line 316
    .line 317
    goto :goto_14

    .line 318
    :cond_17
    const-wide/32 v40, 0x40000

    .line 319
    .line 320
    .line 321
    goto :goto_13

    .line 322
    :cond_18
    :goto_14
    if-eqz v39, :cond_19

    .line 323
    .line 324
    const/16 v16, 0x2

    .line 325
    .line 326
    goto :goto_15

    .line 327
    :cond_19
    const/16 v16, 0x1

    .line 328
    .line 329
    :goto_15
    move/from16 v42, v16

    .line 330
    .line 331
    goto :goto_16

    .line 332
    :cond_1a
    move/from16 v42, v23

    .line 333
    .line 334
    :goto_16
    and-long v25, v21, v25

    .line 335
    .line 336
    cmp-long v16, v25, v19

    .line 337
    .line 338
    if-eqz v16, :cond_1b

    .line 339
    .line 340
    if-eqz v14, :cond_1b

    .line 341
    .line 342
    move-object/from16 v14, v24

    .line 343
    .line 344
    goto :goto_17

    .line 345
    :cond_1b
    const/4 v14, 0x0

    .line 346
    :goto_17
    and-long v25, v21, v27

    .line 347
    .line 348
    cmp-long v25, v25, v19

    .line 349
    .line 350
    if-eqz v25, :cond_1c

    .line 351
    .line 352
    if-eqz v24, :cond_1c

    .line 353
    .line 354
    invoke-static/range {v24 .. v24}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v24

    .line 358
    check-cast v24, Ljava/lang/String;

    .line 359
    .line 360
    goto :goto_18

    .line 361
    :cond_1c
    const/16 v24, 0x0

    .line 362
    .line 363
    :goto_18
    and-long v25, v21, v36

    .line 364
    .line 365
    cmp-long v25, v25, v19

    .line 366
    .line 367
    if-eqz v25, :cond_1e

    .line 368
    .line 369
    if-eqz v23, :cond_1d

    .line 370
    .line 371
    const-string v10, ""

    .line 372
    .line 373
    :cond_1d
    invoke-static {v10}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 374
    .line 375
    .line 376
    move-result-object v10

    .line 377
    goto :goto_19

    .line 378
    :cond_1e
    const/4 v10, 0x0

    .line 379
    :goto_19
    if-eqz v16, :cond_1f

    .line 380
    .line 381
    if-eqz v35, :cond_1f

    .line 382
    .line 383
    move-object/from16 v18, v24

    .line 384
    .line 385
    goto :goto_1a

    .line 386
    :cond_1f
    const/16 v18, 0x0

    .line 387
    .line 388
    :goto_1a
    and-long v23, v21, v33

    .line 389
    .line 390
    cmp-long v23, v23, v19

    .line 391
    .line 392
    if-eqz v23, :cond_20

    .line 393
    .line 394
    move-object/from16 v23, v10

    .line 395
    .line 396
    iget-object v10, v1, Lq8/Oe;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 397
    .line 398
    invoke-virtual {v10, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 399
    .line 400
    .line 401
    iget-object v0, v1, Lq8/Oe;->Y:Landroid/widget/FrameLayout;

    .line 402
    .line 403
    invoke-static {v0, v2}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 404
    .line 405
    .line 406
    goto :goto_1b

    .line 407
    :cond_20
    move-object/from16 v23, v10

    .line 408
    .line 409
    :goto_1b
    and-long v26, v21, v30

    .line 410
    .line 411
    cmp-long v0, v26, v19

    .line 412
    .line 413
    if-eqz v0, :cond_21

    .line 414
    .line 415
    iget-object v0, v1, Lq8/Oe;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 416
    .line 417
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 418
    .line 419
    .line 420
    iget-object v0, v1, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 421
    .line 422
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 423
    .line 424
    .line 425
    iget-object v0, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 426
    .line 427
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 428
    .line 429
    .line 430
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 431
    .line 432
    const/16 v2, 0x11

    .line 433
    .line 434
    if-lt v0, v2, :cond_21

    .line 435
    .line 436
    iget-object v0, v1, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 437
    .line 438
    invoke-virtual {v0, v8}, Landroid/view/View;->setTextAlignment(I)V

    .line 439
    .line 440
    .line 441
    iget-object v0, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 442
    .line 443
    invoke-virtual {v0, v8}, Landroid/view/View;->setTextAlignment(I)V

    .line 444
    .line 445
    .line 446
    :cond_21
    const-wide/16 v2, 0x2040

    .line 447
    .line 448
    and-long v2, v21, v2

    .line 449
    .line 450
    cmp-long v0, v2, v19

    .line 451
    .line 452
    if-eqz v0, :cond_22

    .line 453
    .line 454
    iget-object v0, v1, Lq8/Oe;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 455
    .line 456
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    :cond_22
    if-eqz v16, :cond_23

    .line 460
    .line 461
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 462
    .line 463
    move-object v8, v0

    .line 464
    check-cast v8, Lq8/w0;

    .line 465
    .line 466
    iget-object v9, v1, Lq8/Oe;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 467
    .line 468
    move-object/from16 v10, v18

    .line 469
    .line 470
    const/16 v18, 0x0

    .line 471
    .line 472
    move-object/from16 v16, v11

    .line 473
    .line 474
    move-object v11, v14

    .line 475
    const/4 v14, 0x0

    .line 476
    move-object/from16 v2, v23

    .line 477
    .line 478
    move-object/from16 v0, v29

    .line 479
    .line 480
    invoke-static/range {v8 .. v18}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 481
    .line 482
    .line 483
    goto :goto_1c

    .line 484
    :cond_23
    move-object/from16 v2, v23

    .line 485
    .line 486
    move-object/from16 v0, v29

    .line 487
    .line 488
    :goto_1c
    const-wide/16 v8, 0x2020

    .line 489
    .line 490
    and-long v8, v21, v8

    .line 491
    .line 492
    cmp-long v3, v8, v19

    .line 493
    .line 494
    if-eqz v3, :cond_24

    .line 495
    .line 496
    iget-object v3, v1, Lq8/Pe;->p0:Lq8/Rd;

    .line 497
    .line 498
    invoke-virtual {v3, v0}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 499
    .line 500
    .line 501
    :cond_24
    if-eqz v25, :cond_25

    .line 502
    .line 503
    iget-object v0, v1, Lq8/Oe;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 504
    .line 505
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 506
    .line 507
    .line 508
    iget-object v0, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 509
    .line 510
    move/from16 v2, v42

    .line 511
    .line 512
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 513
    .line 514
    .line 515
    :cond_25
    const-wide/16 v2, 0x3000

    .line 516
    .line 517
    and-long v2, v21, v2

    .line 518
    .line 519
    cmp-long v0, v2, v19

    .line 520
    .line 521
    if-eqz v0, :cond_26

    .line 522
    .line 523
    iget-object v0, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 524
    .line 525
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 526
    .line 527
    .line 528
    :cond_26
    const-wide/16 v2, 0x300c

    .line 529
    .line 530
    and-long v2, v21, v2

    .line 531
    .line 532
    cmp-long v0, v2, v19

    .line 533
    .line 534
    if-eqz v0, :cond_27

    .line 535
    .line 536
    iget-object v0, v1, Lq8/Oe;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 537
    .line 538
    invoke-static {v0, v7, v6, v4}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 539
    .line 540
    .line 541
    :cond_27
    iget-object v0, v1, Lq8/Pe;->p0:Lq8/Rd;

    .line 542
    .line 543
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 544
    .line 545
    .line 546
    return-void

    .line 547
    :catchall_0
    move-exception v0

    .line 548
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 549
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Pe;->q0:J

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
    iget-object p0, p0, Lq8/Pe;->p0:Lq8/Rd;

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
    iput-wide v0, p0, Lq8/Pe;->q0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Pe;->p0:Lq8/Rd;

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

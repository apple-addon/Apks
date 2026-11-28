.class public final Lq8/b;
.super Lq8/a;
.source "MusicApp"


# static fields
.field public static final m0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final k0:Lq8/Wa;

.field public l0:J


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
    sput-object v0, Lq8/b;->m0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "paragraph_a2_body"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x4

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d04a1

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x2

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    const-string v1, "paragraph_a2_description"

    .line 32
    .line 33
    filled-new-array {v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x5

    .line 38
    filled-new-array {v2}, [I

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    const v3, 0x7f0d04a3

    .line 43
    .line 44
    .line 45
    filled-new-array {v3}, [I

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const/4 v4, 0x3

    .line 50
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/b;->m0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lq8/Ra;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    move-object v3, p0

    .line 28
    move-object v4, p1

    .line 29
    move-object v5, p2

    .line 30
    invoke-direct/range {v3 .. v8}, Lq8/a;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/Ra;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 31
    .line 32
    .line 33
    const-wide/16 p0, -0x1

    .line 34
    .line 35
    iput-wide p0, v3, Lq8/b;->l0:J

    .line 36
    .line 37
    iget-object p0, v3, Lq8/a;->X:Lq8/Ra;

    .line 38
    .line 39
    if-eqz p0, :cond_0

    .line 40
    .line 41
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 42
    .line 43
    :cond_0
    iget-object p0, v3, Lq8/a;->Y:Landroid/widget/FrameLayout;

    .line 44
    .line 45
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    const/4 p0, 0x0

    .line 49
    aget-object p0, v0, p0

    .line 50
    .line 51
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 52
    .line 53
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x3

    .line 57
    aget-object p0, v0, p0

    .line 58
    .line 59
    check-cast p0, Landroid/widget/FrameLayout;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x5

    .line 65
    aget-object p0, v0, p0

    .line 66
    .line 67
    check-cast p0, Lq8/Wa;

    .line 68
    .line 69
    iput-object p0, v3, Lq8/b;->k0:Lq8/Wa;

    .line 70
    .line 71
    if-eqz p0, :cond_1

    .line 72
    .line 73
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    :cond_1
    iget-object p0, v3, Lq8/a;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const p0, 0x7f0a02dc

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3}, Lq8/b;->x()V

    .line 87
    .line 88
    .line 89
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
    check-cast p3, Lq8/Ra;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/b;->l0:J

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xaa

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
    iput-boolean p1, p0, Lq8/a;->c0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/b;->l0:J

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
    const/16 v1, 0x86

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/a;->j0:Landroid/view/View$OnClickListener;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/b;->l0:J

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
    const/16 v1, 0xe5

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/a;->e0:Ljava/lang/Boolean;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/b;->l0:J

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
    const/16 v1, 0xdd

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Boolean;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/a;->i0:Ljava/lang/Boolean;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x10

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/b;->l0:J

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
    const/16 v1, 0xb3

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/a;->d0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x20

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 129
    .line 130
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 131
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 135
    .line 136
    .line 137
    return v0

    .line 138
    :catchall_4
    move-exception p1

    .line 139
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 140
    throw p1

    .line 141
    :cond_4
    const/16 v1, 0x2f

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/String;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/a;->f0:Ljava/lang/String;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x40

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 156
    .line 157
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 158
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 162
    .line 163
    .line 164
    return v0

    .line 165
    :catchall_5
    move-exception p1

    .line 166
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 167
    throw p1

    .line 168
    :cond_5
    const/16 v1, 0x98

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Ljava/lang/String;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/a;->g0:Ljava/lang/String;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x80

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 183
    .line 184
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 185
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 189
    .line 190
    .line 191
    return v0

    .line 192
    :catchall_6
    move-exception p1

    .line 193
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 194
    throw p1

    .line 195
    :cond_6
    const/16 v1, 0x1b9

    .line 196
    .line 197
    if-ne v1, p1, :cond_7

    .line 198
    .line 199
    check-cast p2, Ljava/lang/String;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/a;->a0:Ljava/lang/String;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x100

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 210
    .line 211
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 212
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 216
    .line 217
    .line 218
    return v0

    .line 219
    :catchall_7
    move-exception p1

    .line 220
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 221
    throw p1

    .line 222
    :cond_7
    const/16 v1, 0x6c

    .line 223
    .line 224
    if-ne v1, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Ljava/lang/String;

    .line 227
    .line 228
    iput-object p2, p0, Lq8/a;->b0:Ljava/lang/String;

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_10
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x200

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 237
    .line 238
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 239
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 243
    .line 244
    .line 245
    return v0

    .line 246
    :catchall_8
    move-exception p1

    .line 247
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 248
    throw p1

    .line 249
    :cond_8
    const/16 v1, 0x1ce

    .line 250
    .line 251
    if-ne v1, p1, :cond_9

    .line 252
    .line 253
    check-cast p2, Ljava/lang/Float;

    .line 254
    .line 255
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    iput p1, p0, Lq8/a;->h0:F

    .line 260
    .line 261
    monitor-enter p0

    .line 262
    :try_start_12
    iget-wide p1, p0, Lq8/b;->l0:J

    .line 263
    .line 264
    const-wide/16 v2, 0x400

    .line 265
    .line 266
    or-long/2addr p1, v2

    .line 267
    iput-wide p1, p0, Lq8/b;->l0:J

    .line 268
    .line 269
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 270
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 274
    .line 275
    .line 276
    return v0

    .line 277
    :catchall_9
    move-exception p1

    .line 278
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 279
    throw p1

    .line 280
    :cond_9
    const/4 p0, 0x0

    .line 281
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/b;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/b;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/a;->c0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/a;->j0:Landroid/view/View$OnClickListener;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/a;->e0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/a;->i0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/a;->d0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/a;->f0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/a;->g0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/a;->a0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/a;->b0:Ljava/lang/String;

    .line 28
    .line 29
    iget v14, v1, Lq8/a;->h0:F

    .line 30
    .line 31
    const-wide/16 v15, 0x802

    .line 32
    .line 33
    and-long/2addr v15, v2

    .line 34
    cmp-long v15, v15, v4

    .line 35
    .line 36
    const-wide/16 v16, 0x804

    .line 37
    .line 38
    and-long v16, v2, v16

    .line 39
    .line 40
    cmp-long v16, v16, v4

    .line 41
    .line 42
    const-wide/16 v17, 0x808

    .line 43
    .line 44
    and-long v17, v2, v17

    .line 45
    .line 46
    cmp-long v17, v17, v4

    .line 47
    .line 48
    const-wide/16 v18, 0x810

    .line 49
    .line 50
    and-long v18, v2, v18

    .line 51
    .line 52
    cmp-long v18, v18, v4

    .line 53
    .line 54
    const-wide/16 v19, 0x820

    .line 55
    .line 56
    and-long v19, v2, v19

    .line 57
    .line 58
    cmp-long v19, v19, v4

    .line 59
    .line 60
    const-wide/16 v20, 0x840

    .line 61
    .line 62
    and-long v20, v2, v20

    .line 63
    .line 64
    cmp-long v20, v20, v4

    .line 65
    .line 66
    const-wide/16 v21, 0x880

    .line 67
    .line 68
    and-long v21, v2, v21

    .line 69
    .line 70
    cmp-long v21, v21, v4

    .line 71
    .line 72
    const-wide/16 v22, 0x900

    .line 73
    .line 74
    and-long v22, v2, v22

    .line 75
    .line 76
    cmp-long v22, v22, v4

    .line 77
    .line 78
    const-wide/16 v23, 0xa00

    .line 79
    .line 80
    and-long v23, v2, v23

    .line 81
    .line 82
    cmp-long v23, v23, v4

    .line 83
    .line 84
    const-wide/16 v24, 0xc00

    .line 85
    .line 86
    and-long v2, v2, v24

    .line 87
    .line 88
    cmp-long v2, v2, v4

    .line 89
    .line 90
    if-eqz v16, :cond_0

    .line 91
    .line 92
    iget-object v3, v1, Lq8/a;->X:Lq8/Ra;

    .line 93
    .line 94
    invoke-virtual {v3, v6}, Lq8/Ra;->o0(Landroid/view/View$OnClickListener;)V

    .line 95
    .line 96
    .line 97
    :cond_0
    if-eqz v15, :cond_1

    .line 98
    .line 99
    iget-object v3, v1, Lq8/a;->X:Lq8/Ra;

    .line 100
    .line 101
    invoke-virtual {v3, v0}, Lq8/Ra;->p0(Z)V

    .line 102
    .line 103
    .line 104
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    :cond_1
    if-eqz v18, :cond_2

    .line 110
    .line 111
    iget-object v0, v1, Lq8/a;->X:Lq8/Ra;

    .line 112
    .line 113
    invoke-virtual {v0, v8}, Lq8/Ra;->q0(Ljava/lang/Boolean;)V

    .line 114
    .line 115
    .line 116
    :cond_2
    if-eqz v23, :cond_3

    .line 117
    .line 118
    iget-object v0, v1, Lq8/a;->X:Lq8/Ra;

    .line 119
    .line 120
    invoke-virtual {v0, v13}, Lq8/Ra;->setText(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    :cond_3
    if-eqz v2, :cond_4

    .line 124
    .line 125
    iget-object v0, v1, Lq8/a;->Y:Landroid/widget/FrameLayout;

    .line 126
    .line 127
    sget-object v2, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 134
    .line 135
    iput v14, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->R:F

    .line 136
    .line 137
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 138
    .line 139
    .line 140
    iget-object v0, v1, Lq8/a;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 147
    .line 148
    iput v14, v2, Landroidx/constraintlayout/widget/ConstraintLayout$b;->R:F

    .line 149
    .line 150
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 151
    .line 152
    .line 153
    :cond_4
    if-eqz v17, :cond_5

    .line 154
    .line 155
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 156
    .line 157
    invoke-virtual {v0, v7}, Lq8/Wa;->r0(Ljava/lang/Boolean;)V

    .line 158
    .line 159
    .line 160
    :cond_5
    if-eqz v20, :cond_6

    .line 161
    .line 162
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 163
    .line 164
    invoke-virtual {v0, v10}, Lq8/Wa;->o0(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_6
    if-eqz v21, :cond_7

    .line 168
    .line 169
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 170
    .line 171
    invoke-virtual {v0, v11}, Lq8/Wa;->p0(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_7
    if-eqz v19, :cond_8

    .line 175
    .line 176
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 177
    .line 178
    invoke-virtual {v0, v9}, Lq8/Wa;->q0(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    :cond_8
    if-eqz v22, :cond_9

    .line 182
    .line 183
    iget-object v0, v1, Lq8/a;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 184
    .line 185
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 186
    .line 187
    .line 188
    :cond_9
    iget-object v0, v1, Lq8/a;->X:Lq8/Ra;

    .line 189
    .line 190
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 191
    .line 192
    .line 193
    iget-object v0, v1, Lq8/b;->k0:Lq8/Wa;

    .line 194
    .line 195
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :catchall_0
    move-exception v0

    .line 200
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 201
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/b;->l0:J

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
    iget-object v0, p0, Lq8/a;->X:Lq8/Ra;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/b;->k0:Lq8/Wa;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/b;->l0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/a;->X:Lq8/Ra;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/b;->k0:Lq8/Wa;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

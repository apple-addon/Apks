.class public final Lq8/tc;
.super Lq8/sc;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:LU8/b;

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
    sput-object v0, Lq8/tc;->q0:Landroid/util/SparseIntArray;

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
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

    .line 1
    sget-object v0, Lq8/tc;->q0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0x8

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
    const/4 v1, 0x7

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v6, v1

    .line 19
    check-cast v6, Landroid/widget/ImageView;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v7, v1

    .line 25
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    aget-object v3, v0, v1

    .line 29
    .line 30
    move-object v8, v3

    .line 31
    check-cast v8, Landroid/widget/ImageView;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    aget-object v3, v0, v3

    .line 35
    .line 36
    move-object v9, v3

    .line 37
    check-cast v9, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    const/4 v3, 0x4

    .line 40
    aget-object v3, v0, v3

    .line 41
    .line 42
    move-object v10, v3

    .line 43
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    const/4 v3, 0x3

    .line 46
    aget-object v3, v0, v3

    .line 47
    .line 48
    move-object v11, v3

    .line 49
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    const/4 v3, 0x6

    .line 52
    aget-object v0, v0, v3

    .line 53
    .line 54
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 55
    .line 56
    move-object v3, p0

    .line 57
    move-object v4, p1

    .line 58
    move-object v5, p2

    .line 59
    invoke-direct/range {v3 .. v11}, Lq8/sc;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 60
    .line 61
    .line 62
    const-wide/16 p0, -0x1

    .line 63
    .line 64
    iput-wide p0, v3, Lq8/tc;->p0:J

    .line 65
    .line 66
    iget-object p0, v3, Lq8/sc;->X:Landroid/widget/ImageView;

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object p0, v3, Lq8/sc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 72
    .line 73
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object p0, v3, Lq8/sc;->Z:Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p0, v3, Lq8/sc;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 82
    .line 83
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v3, Lq8/sc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v3, Lq8/sc;->c0:Lcom/apple/android/music/common/views/CustomTextView;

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
    new-instance p0, LU8/b;

    .line 103
    .line 104
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 105
    .line 106
    .line 107
    iput-object p0, v3, Lq8/tc;->o0:LU8/b;

    .line 108
    .line 109
    invoke-virtual {v3}, Lq8/tc;->x()V

    .line 110
    .line 111
    .line 112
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
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/tc;->p0:J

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

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/sc;->l0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xe0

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
    iput-boolean p1, p0, Lq8/sc;->n0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    const/16 v1, 0x50

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/sc;->g0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    const/16 v1, 0xd1

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput-boolean p1, p0, Lq8/sc;->h0:Z

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    const/16 v1, 0x9b

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/sc;->m0:Ljava/lang/Boolean;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x10

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    iput-object p2, p0, Lq8/sc;->k0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x20

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    iput-object p2, p0, Lq8/sc;->f0:Ljava/lang/Integer;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x40

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    iput-object p2, p0, Lq8/sc;->e0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x80

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    iput-object p2, p0, Lq8/sc;->i0:Ljava/lang/Integer;

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_e
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x100

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/tc;->p0:J

    .line 214
    .line 215
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 216
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 220
    .line 221
    .line 222
    return v0

    .line 223
    :catchall_7
    move-exception p1

    .line 224
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 225
    throw p1

    .line 226
    :cond_7
    const/16 v1, 0x4f

    .line 227
    .line 228
    if-ne v1, p1, :cond_8

    .line 229
    .line 230
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/sc;->l0:Landroid/view/View$OnClickListener;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_10
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x200

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/tc;->p0:J

    .line 241
    .line 242
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 243
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 247
    .line 248
    .line 249
    return v0

    .line 250
    :catchall_8
    move-exception p1

    .line 251
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 252
    throw p1

    .line 253
    :cond_8
    const/16 v1, 0x1b9

    .line 254
    .line 255
    if-ne v1, p1, :cond_9

    .line 256
    .line 257
    check-cast p2, Ljava/lang/String;

    .line 258
    .line 259
    iput-object p2, p0, Lq8/sc;->j0:Ljava/lang/String;

    .line 260
    .line 261
    monitor-enter p0

    .line 262
    :try_start_12
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 263
    .line 264
    const-wide/16 v2, 0x400

    .line 265
    .line 266
    or-long/2addr p1, v2

    .line 267
    iput-wide p1, p0, Lq8/tc;->p0:J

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
    const/4 v1, 0x0

    .line 281
    const/16 v2, 0xbf

    .line 282
    .line 283
    if-ne v2, p1, :cond_a

    .line 284
    .line 285
    check-cast p2, Landroidx/lifecycle/H;

    .line 286
    .line 287
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 288
    .line 289
    .line 290
    iput-object p2, p0, Lq8/sc;->d0:Landroidx/lifecycle/H;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/tc;->p0:J

    .line 294
    .line 295
    const-wide/16 v3, 0x1

    .line 296
    .line 297
    or-long/2addr p1, v3

    .line 298
    iput-wide p1, p0, Lq8/tc;->p0:J

    .line 299
    .line 300
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 301
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/tc;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/tc;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/sc;->n0:Z

    .line 12
    .line 13
    iget-object v10, v1, Lq8/sc;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v11, v1, Lq8/sc;->h0:Z

    .line 16
    .line 17
    iget-object v6, v1, Lq8/sc;->m0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v7, v1, Lq8/sc;->k0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v14, v1, Lq8/sc;->f0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v8, v1, Lq8/sc;->e0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v9, v1, Lq8/sc;->i0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/sc;->j0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/sc;->d0:Landroidx/lifecycle/H;

    .line 30
    .line 31
    const-wide/16 v17, 0x802

    .line 32
    .line 33
    and-long v15, v2, v17

    .line 34
    .line 35
    cmp-long v15, v15, v4

    .line 36
    .line 37
    const/16 v16, 0x0

    .line 38
    .line 39
    if-eqz v15, :cond_3

    .line 40
    .line 41
    if-eqz v15, :cond_1

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    const-wide/32 v19, 0x20000

    .line 46
    .line 47
    .line 48
    :goto_0
    or-long v2, v2, v19

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    const-wide/32 v19, 0x10000

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    const/4 v0, 0x4

    .line 59
    goto :goto_3

    .line 60
    :cond_3
    :goto_2
    move/from16 v0, v16

    .line 61
    .line 62
    :goto_3
    const-wide/16 v19, 0x94d

    .line 63
    .line 64
    and-long v21, v2, v19

    .line 65
    .line 66
    cmp-long v15, v21, v4

    .line 67
    .line 68
    const-wide/32 v21, 0x80000

    .line 69
    .line 70
    .line 71
    const/16 v23, 0x0

    .line 72
    .line 73
    if-eqz v15, :cond_c

    .line 74
    .line 75
    invoke-static {v9}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-eqz v13, :cond_4

    .line 80
    .line 81
    invoke-virtual {v13}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v13

    .line 85
    check-cast v13, [Ljava/lang/String;

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_4
    move-object/from16 v13, v23

    .line 89
    .line 90
    :goto_4
    move-wide/from16 v24, v4

    .line 91
    .line 92
    if-eqz v13, :cond_5

    .line 93
    .line 94
    array-length v4, v13

    .line 95
    goto :goto_5

    .line 96
    :cond_5
    move/from16 v4, v16

    .line 97
    .line 98
    :goto_5
    const/4 v5, 0x1

    .line 99
    if-le v4, v5, :cond_6

    .line 100
    .line 101
    move/from16 v26, v5

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_6
    move/from16 v26, v16

    .line 105
    .line 106
    :goto_6
    if-ne v4, v5, :cond_7

    .line 107
    .line 108
    goto :goto_7

    .line 109
    :cond_7
    move/from16 v5, v16

    .line 110
    .line 111
    :goto_7
    if-eqz v15, :cond_9

    .line 112
    .line 113
    if-eqz v26, :cond_8

    .line 114
    .line 115
    const-wide/16 v27, 0x2000

    .line 116
    .line 117
    :goto_8
    or-long v2, v2, v27

    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_8
    const-wide/16 v27, 0x1000

    .line 121
    .line 122
    goto :goto_8

    .line 123
    :cond_9
    :goto_9
    and-long v27, v2, v19

    .line 124
    .line 125
    cmp-long v4, v27, v24

    .line 126
    .line 127
    if-eqz v4, :cond_a

    .line 128
    .line 129
    if-eqz v5, :cond_b

    .line 130
    .line 131
    or-long v2, v2, v21

    .line 132
    .line 133
    :cond_a
    :goto_a
    move v15, v9

    .line 134
    goto :goto_b

    .line 135
    :cond_b
    const-wide/32 v27, 0x40000

    .line 136
    .line 137
    .line 138
    or-long v2, v2, v27

    .line 139
    .line 140
    goto :goto_a

    .line 141
    :cond_c
    move-wide/from16 v24, v4

    .line 142
    .line 143
    move/from16 v5, v16

    .line 144
    .line 145
    move v15, v5

    .line 146
    move/from16 v26, v15

    .line 147
    .line 148
    move-object/from16 v13, v23

    .line 149
    .line 150
    :goto_b
    const-wide/16 v27, 0x810

    .line 151
    .line 152
    and-long v29, v2, v27

    .line 153
    .line 154
    cmp-long v4, v29, v24

    .line 155
    .line 156
    const/16 v9, 0x8

    .line 157
    .line 158
    if-eqz v4, :cond_10

    .line 159
    .line 160
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 161
    .line 162
    .line 163
    move-result v6

    .line 164
    if-eqz v4, :cond_e

    .line 165
    .line 166
    if-eqz v6, :cond_d

    .line 167
    .line 168
    const-wide/32 v29, 0x200000

    .line 169
    .line 170
    .line 171
    :goto_c
    or-long v2, v2, v29

    .line 172
    .line 173
    goto :goto_d

    .line 174
    :cond_d
    const-wide/32 v29, 0x100000

    .line 175
    .line 176
    .line 177
    goto :goto_c

    .line 178
    :cond_e
    :goto_d
    if-eqz v6, :cond_f

    .line 179
    .line 180
    goto :goto_e

    .line 181
    :cond_f
    move v4, v9

    .line 182
    goto :goto_f

    .line 183
    :cond_10
    :goto_e
    move/from16 v4, v16

    .line 184
    .line 185
    :goto_f
    const-wide/16 v29, 0x820

    .line 186
    .line 187
    and-long v31, v2, v29

    .line 188
    .line 189
    cmp-long v6, v31, v24

    .line 190
    .line 191
    if-eqz v6, :cond_13

    .line 192
    .line 193
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v31

    .line 197
    if-eqz v6, :cond_12

    .line 198
    .line 199
    if-eqz v31, :cond_11

    .line 200
    .line 201
    const-wide/32 v32, 0x8000

    .line 202
    .line 203
    .line 204
    :goto_10
    or-long v2, v2, v32

    .line 205
    .line 206
    goto :goto_11

    .line 207
    :cond_11
    const-wide/16 v32, 0x4000

    .line 208
    .line 209
    goto :goto_10

    .line 210
    :cond_12
    :goto_11
    if-eqz v31, :cond_13

    .line 211
    .line 212
    move/from16 v16, v9

    .line 213
    .line 214
    :cond_13
    const-wide/16 v31, 0x880

    .line 215
    .line 216
    and-long v31, v2, v31

    .line 217
    .line 218
    cmp-long v6, v31, v24

    .line 219
    .line 220
    const-wide/16 v31, 0xc00

    .line 221
    .line 222
    and-long v31, v2, v31

    .line 223
    .line 224
    cmp-long v31, v31, v24

    .line 225
    .line 226
    and-long v19, v2, v19

    .line 227
    .line 228
    cmp-long v9, v19, v24

    .line 229
    .line 230
    if-eqz v9, :cond_14

    .line 231
    .line 232
    if-eqz v26, :cond_14

    .line 233
    .line 234
    move-object/from16 v19, v13

    .line 235
    .line 236
    goto :goto_12

    .line 237
    :cond_14
    move-object/from16 v19, v23

    .line 238
    .line 239
    :goto_12
    and-long v20, v2, v21

    .line 240
    .line 241
    cmp-long v20, v20, v24

    .line 242
    .line 243
    if-eqz v20, :cond_15

    .line 244
    .line 245
    if-eqz v13, :cond_15

    .line 246
    .line 247
    invoke-static {v13}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v13

    .line 251
    check-cast v13, Ljava/lang/String;

    .line 252
    .line 253
    goto :goto_13

    .line 254
    :cond_15
    move-object/from16 v13, v23

    .line 255
    .line 256
    :goto_13
    if-eqz v9, :cond_16

    .line 257
    .line 258
    if-eqz v5, :cond_16

    .line 259
    .line 260
    move-object/from16 v23, v13

    .line 261
    .line 262
    :cond_16
    and-long v20, v2, v27

    .line 263
    .line 264
    cmp-long v5, v20, v24

    .line 265
    .line 266
    if-eqz v5, :cond_17

    .line 267
    .line 268
    iget-object v5, v1, Lq8/sc;->X:Landroid/widget/ImageView;

    .line 269
    .line 270
    invoke-virtual {v5, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 271
    .line 272
    .line 273
    :cond_17
    if-eqz v6, :cond_18

    .line 274
    .line 275
    iget-object v4, v1, Lq8/sc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 276
    .line 277
    invoke-virtual {v4, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    :cond_18
    if-eqz v9, :cond_19

    .line 281
    .line 282
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 283
    .line 284
    move-object v6, v4

    .line 285
    check-cast v6, Lq8/w0;

    .line 286
    .line 287
    move-object v4, v7

    .line 288
    iget-object v7, v1, Lq8/sc;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 289
    .line 290
    move-object v5, v12

    .line 291
    const/4 v12, 0x0

    .line 292
    const/4 v13, 0x0

    .line 293
    move/from16 v8, v16

    .line 294
    .line 295
    const/16 v16, 0x0

    .line 296
    .line 297
    move-object/from16 v9, v19

    .line 298
    .line 299
    move-wide/from16 v19, v2

    .line 300
    .line 301
    move v2, v8

    .line 302
    move-object/from16 v8, v23

    .line 303
    .line 304
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 305
    .line 306
    .line 307
    goto :goto_14

    .line 308
    :cond_19
    move-wide/from16 v19, v2

    .line 309
    .line 310
    move-object v4, v7

    .line 311
    move-object v5, v12

    .line 312
    move/from16 v2, v16

    .line 313
    .line 314
    :goto_14
    and-long v6, v19, v17

    .line 315
    .line 316
    cmp-long v3, v6, v24

    .line 317
    .line 318
    if-eqz v3, :cond_1a

    .line 319
    .line 320
    iget-object v3, v1, Lq8/sc;->Z:Landroid/widget/ImageView;

    .line 321
    .line 322
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    :cond_1a
    const-wide/16 v6, 0x800

    .line 326
    .line 327
    and-long v6, v19, v6

    .line 328
    .line 329
    cmp-long v0, v6, v24

    .line 330
    .line 331
    if-eqz v0, :cond_1b

    .line 332
    .line 333
    iget-object v0, v1, Lq8/sc;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 334
    .line 335
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    const v6, 0x7f070527

    .line 340
    .line 341
    .line 342
    invoke-virtual {v3, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 343
    .line 344
    .line 345
    move-result v3

    .line 346
    iget-object v6, v1, Lq8/sc;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 347
    .line 348
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 349
    .line 350
    .line 351
    move-result-object v6

    .line 352
    const v7, 0x7f070194

    .line 353
    .line 354
    .line 355
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 356
    .line 357
    .line 358
    move-result v6

    .line 359
    sub-float/2addr v3, v6

    .line 360
    invoke-static {v0, v3}, LI2/f;->e(Landroid/view/View;F)V

    .line 361
    .line 362
    .line 363
    iget-object v0, v1, Lq8/sc;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 364
    .line 365
    iget-object v3, v1, Lq8/tc;->o0:LU8/b;

    .line 366
    .line 367
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    .line 369
    .line 370
    :cond_1b
    and-long v6, v19, v29

    .line 371
    .line 372
    cmp-long v0, v6, v24

    .line 373
    .line 374
    if-eqz v0, :cond_1c

    .line 375
    .line 376
    iget-object v0, v1, Lq8/sc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 377
    .line 378
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    iget-object v0, v1, Lq8/sc;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 384
    .line 385
    .line 386
    :cond_1c
    if-eqz v31, :cond_1d

    .line 387
    .line 388
    iget-object v0, v1, Lq8/sc;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 389
    .line 390
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 391
    .line 392
    .line 393
    :cond_1d
    return-void

    .line 394
    :catchall_0
    move-exception v0

    .line 395
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 396
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/tc;->p0:J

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
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/tc;->p0:J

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

.class public final Lq8/nf;
.super Lq8/mf;
.source "MusicApp"


# static fields
.field public static final o0:Landroidx/databinding/ViewDataBinding$f;

.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final m0:Landroid/widget/FrameLayout;

.field public n0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/nf;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "swiping_download_progress_button"

    .line 10
    .line 11
    const-string v2, "swiping_view_waiting_ring"

    .line 12
    .line 13
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x3

    .line 18
    const/4 v3, 0x4

    .line 19
    filled-new-array {v2, v3}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f0d0769

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0d0782

    .line 27
    .line 28
    .line 29
    filled-new-array {v3, v4}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Landroid/util/SparseIntArray;

    .line 38
    .line 39
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lq8/nf;->p0:Landroid/util/SparseIntArray;

    .line 43
    .line 44
    const v1, 0x7f0a0063

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x2

    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/nf;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/nf;->p0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x5

    .line 6
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v5, v1

    .line 14
    check-cast v5, Landroid/widget/ImageView;

    .line 15
    .line 16
    new-instance v6, Landroidx/databinding/p;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    aget-object v1, v0, v1

    .line 20
    .line 21
    check-cast v1, Landroid/view/ViewStub;

    .line 22
    .line 23
    invoke-direct {v6, v1}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    aget-object v1, v0, v1

    .line 28
    .line 29
    move-object v7, v1

    .line 30
    check-cast v7, Lq8/of;

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    aget-object v1, v0, v1

    .line 34
    .line 35
    move-object v8, v1

    .line 36
    check-cast v8, Lq8/Ae;

    .line 37
    .line 38
    move-object v2, p0

    .line 39
    move-object v3, p1

    .line 40
    move-object v4, p2

    .line 41
    invoke-direct/range {v2 .. v8}, Lq8/mf;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroidx/databinding/p;Lq8/of;Lq8/Ae;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 p0, -0x1

    .line 45
    .line 46
    iput-wide p0, v2, Lq8/nf;->n0:J

    .line 47
    .line 48
    iget-object p0, v2, Lq8/mf;->X:Landroid/widget/ImageView;

    .line 49
    .line 50
    const/4 p1, 0x0

    .line 51
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v2, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 55
    .line 56
    iput-object v2, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 57
    .line 58
    iget-object p0, v2, Lq8/mf;->Z:Lq8/of;

    .line 59
    .line 60
    if-eqz p0, :cond_0

    .line 61
    .line 62
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 63
    .line 64
    :cond_0
    iget-object p0, v2, Lq8/mf;->a0:Lq8/Ae;

    .line 65
    .line 66
    if-eqz p0, :cond_1

    .line 67
    .line 68
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 69
    .line 70
    :cond_1
    const/4 p0, 0x0

    .line 71
    aget-object p0, v0, p0

    .line 72
    .line 73
    check-cast p0, Landroid/widget/FrameLayout;

    .line 74
    .line 75
    iput-object p0, v2, Lq8/nf;->m0:Landroid/widget/FrameLayout;

    .line 76
    .line 77
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const p0, 0x7f0a02dc

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Lq8/nf;->x()V

    .line 87
    .line 88
    .line 89
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lq8/of;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Lq8/Ae;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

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
    iput-boolean p1, p0, Lq8/mf;->c0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/nf;->n0:J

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
    const/16 v1, 0xfe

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
    iput-boolean p1, p0, Lq8/mf;->i0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x8

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/nf;->n0:J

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
    const/16 v1, 0xd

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
    iput-boolean p1, p0, Lq8/mf;->d0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x10

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/nf;->n0:J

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
    const/16 v1, 0x150

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lq8/mf;->f0:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x20

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/nf;->n0:J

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
    const/16 v1, 0x140

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/lang/Long;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 133
    .line 134
    .line 135
    move-result-wide p1

    .line 136
    iput-wide p1, p0, Lq8/mf;->k0:J

    .line 137
    .line 138
    monitor-enter p0

    .line 139
    :try_start_8
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 140
    .line 141
    const-wide/16 v2, 0x40

    .line 142
    .line 143
    or-long/2addr p1, v2

    .line 144
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 145
    .line 146
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 147
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 151
    .line 152
    .line 153
    return v0

    .line 154
    :catchall_4
    move-exception p1

    .line 155
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 156
    throw p1

    .line 157
    :cond_4
    const/16 v1, 0x157

    .line 158
    .line 159
    if-ne v1, p1, :cond_5

    .line 160
    .line 161
    check-cast p2, Ljava/lang/Float;

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    iput p1, p0, Lq8/mf;->e0:F

    .line 168
    .line 169
    monitor-enter p0

    .line 170
    :try_start_a
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 171
    .line 172
    const-wide/16 v2, 0x80

    .line 173
    .line 174
    or-long/2addr p1, v2

    .line 175
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 176
    .line 177
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 178
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 182
    .line 183
    .line 184
    return v0

    .line 185
    :catchall_5
    move-exception p1

    .line 186
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 187
    throw p1

    .line 188
    :cond_5
    const/16 v1, 0x5d

    .line 189
    .line 190
    if-ne v1, p1, :cond_6

    .line 191
    .line 192
    check-cast p2, Ljava/lang/Integer;

    .line 193
    .line 194
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    iput p1, p0, Lq8/mf;->l0:I

    .line 199
    .line 200
    monitor-enter p0

    .line 201
    :try_start_c
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 202
    .line 203
    const-wide/16 v2, 0x100

    .line 204
    .line 205
    or-long/2addr p1, v2

    .line 206
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 207
    .line 208
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 209
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 213
    .line 214
    .line 215
    return v0

    .line 216
    :catchall_6
    move-exception p1

    .line 217
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 218
    throw p1

    .line 219
    :cond_6
    const/16 v1, 0xe9

    .line 220
    .line 221
    if-ne v1, p1, :cond_7

    .line 222
    .line 223
    check-cast p2, Ljava/lang/Boolean;

    .line 224
    .line 225
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    iput-boolean p1, p0, Lq8/mf;->g0:Z

    .line 230
    .line 231
    monitor-enter p0

    .line 232
    :try_start_e
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 233
    .line 234
    const-wide/16 v2, 0x200

    .line 235
    .line 236
    or-long/2addr p1, v2

    .line 237
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 238
    .line 239
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 240
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 244
    .line 245
    .line 246
    return v0

    .line 247
    :catchall_7
    move-exception p1

    .line 248
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 249
    throw p1

    .line 250
    :cond_7
    const/16 v1, 0x101

    .line 251
    .line 252
    if-ne v1, p1, :cond_8

    .line 253
    .line 254
    check-cast p2, Ljava/lang/Boolean;

    .line 255
    .line 256
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 257
    .line 258
    .line 259
    monitor-enter p0

    .line 260
    :try_start_10
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 261
    .line 262
    const-wide/16 v2, 0x400

    .line 263
    .line 264
    or-long/2addr p1, v2

    .line 265
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 266
    .line 267
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 268
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 272
    .line 273
    .line 274
    return v0

    .line 275
    :catchall_8
    move-exception p1

    .line 276
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 277
    throw p1

    .line 278
    :cond_8
    const/16 v1, 0xca

    .line 279
    .line 280
    if-ne v1, p1, :cond_9

    .line 281
    .line 282
    check-cast p2, Ljava/lang/Boolean;

    .line 283
    .line 284
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 285
    .line 286
    .line 287
    move-result p1

    .line 288
    iput-boolean p1, p0, Lq8/mf;->h0:Z

    .line 289
    .line 290
    monitor-enter p0

    .line 291
    :try_start_12
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 292
    .line 293
    const-wide/16 v2, 0x800

    .line 294
    .line 295
    or-long/2addr p1, v2

    .line 296
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 297
    .line 298
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 299
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 303
    .line 304
    .line 305
    return v0

    .line 306
    :catchall_9
    move-exception p1

    .line 307
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 308
    throw p1

    .line 309
    :cond_9
    const/16 v1, 0x5f

    .line 310
    .line 311
    if-ne v1, p1, :cond_a

    .line 312
    .line 313
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 314
    .line 315
    iput-object p2, p0, Lq8/mf;->b0:Lcom/apple/android/music/common/R0;

    .line 316
    .line 317
    monitor-enter p0

    .line 318
    :try_start_14
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 319
    .line 320
    const-wide/16 v2, 0x1000

    .line 321
    .line 322
    or-long/2addr p1, v2

    .line 323
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 324
    .line 325
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 326
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 330
    .line 331
    .line 332
    return v0

    .line 333
    :catchall_a
    move-exception p1

    .line 334
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 335
    throw p1

    .line 336
    :cond_a
    const/16 v1, 0x38

    .line 337
    .line 338
    if-ne v1, p1, :cond_b

    .line 339
    .line 340
    check-cast p2, Ljava/lang/Integer;

    .line 341
    .line 342
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 343
    .line 344
    .line 345
    move-result p1

    .line 346
    iput p1, p0, Lq8/mf;->j0:I

    .line 347
    .line 348
    monitor-enter p0

    .line 349
    :try_start_16
    iget-wide p1, p0, Lq8/nf;->n0:J

    .line 350
    .line 351
    const-wide/16 v2, 0x2000

    .line 352
    .line 353
    or-long/2addr p1, v2

    .line 354
    iput-wide p1, p0, Lq8/nf;->n0:J

    .line 355
    .line 356
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 357
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 361
    .line 362
    .line 363
    return v0

    .line 364
    :catchall_b
    move-exception p1

    .line 365
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 366
    throw p1

    .line 367
    :cond_b
    const/4 p0, 0x0

    .line 368
    return p0
.end method

.method public final l()V
    .locals 39

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/nf;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/nf;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v8, v1, Lq8/mf;->c0:Z

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/mf;->i0:Z

    .line 14
    .line 15
    iget-boolean v9, v1, Lq8/mf;->d0:Z

    .line 16
    .line 17
    iget v12, v1, Lq8/mf;->f0:I

    .line 18
    .line 19
    iget-wide v6, v1, Lq8/mf;->k0:J

    .line 20
    .line 21
    iget v10, v1, Lq8/mf;->e0:F

    .line 22
    .line 23
    iget v13, v1, Lq8/mf;->l0:I

    .line 24
    .line 25
    iget-boolean v14, v1, Lq8/mf;->g0:Z

    .line 26
    .line 27
    iget-boolean v15, v1, Lq8/mf;->h0:Z

    .line 28
    .line 29
    iget-object v11, v1, Lq8/mf;->b0:Lcom/apple/android/music/common/R0;

    .line 30
    .line 31
    move-object/from16 v16, v11

    .line 32
    .line 33
    iget v11, v1, Lq8/mf;->j0:I

    .line 34
    .line 35
    const-wide/16 v17, 0x4118

    .line 36
    .line 37
    and-long v19, v2, v17

    .line 38
    .line 39
    cmp-long v19, v19, v4

    .line 40
    .line 41
    const-wide/32 v20, 0x8000

    .line 42
    .line 43
    .line 44
    if-eqz v19, :cond_1

    .line 45
    .line 46
    if-eqz v19, :cond_1

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    const-wide/32 v22, 0x10000

    .line 51
    .line 52
    .line 53
    or-long v2, v2, v22

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    or-long v2, v2, v20

    .line 57
    .line 58
    :cond_1
    :goto_0
    const-wide/16 v22, 0x60d4

    .line 59
    .line 60
    and-long v24, v2, v22

    .line 61
    .line 62
    cmp-long v19, v24, v4

    .line 63
    .line 64
    const/16 v24, 0x1

    .line 65
    .line 66
    move-wide/from16 v25, v4

    .line 67
    .line 68
    const/4 v4, 0x3

    .line 69
    const/4 v5, 0x4

    .line 70
    const/16 v27, 0x0

    .line 71
    .line 72
    const-wide/16 v28, 0x6094

    .line 73
    .line 74
    const/16 v30, 0x8

    .line 75
    .line 76
    if-eqz v19, :cond_d

    .line 77
    .line 78
    and-long v31, v2, v28

    .line 79
    .line 80
    cmp-long v19, v31, v25

    .line 81
    .line 82
    if-eqz v19, :cond_9

    .line 83
    .line 84
    sget v31, Lcom/apple/android/music/common/SwipingTrackActionButton;->Q:I

    .line 85
    .line 86
    if-nez v8, :cond_5

    .line 87
    .line 88
    if-eqz v9, :cond_2

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_2
    if-ne v11, v5, :cond_3

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    if-ne v11, v4, :cond_4

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_4
    const/16 v31, 0x0

    .line 98
    .line 99
    cmpl-float v31, v10, v31

    .line 100
    .line 101
    if-lez v31, :cond_5

    .line 102
    .line 103
    :goto_1
    move/from16 v31, v24

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_5
    :goto_2
    move/from16 v31, v27

    .line 107
    .line 108
    :goto_3
    if-eqz v19, :cond_7

    .line 109
    .line 110
    if-eqz v31, :cond_6

    .line 111
    .line 112
    const-wide/32 v32, 0x40000

    .line 113
    .line 114
    .line 115
    :goto_4
    or-long v2, v2, v32

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_6
    const-wide/32 v32, 0x20000

    .line 119
    .line 120
    .line 121
    goto :goto_4

    .line 122
    :cond_7
    :goto_5
    if-eqz v31, :cond_8

    .line 123
    .line 124
    goto :goto_7

    .line 125
    :cond_8
    move/from16 v19, v30

    .line 126
    .line 127
    :goto_6
    move-object/from16 v34, v16

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_9
    :goto_7
    move/from16 v19, v27

    .line 131
    .line 132
    goto :goto_6

    .line 133
    :goto_8
    invoke-static/range {v6 .. v11}, Lcom/apple/android/music/common/SwipingTrackActionButton;->r(JZZFI)Z

    .line 134
    .line 135
    .line 136
    move-result v16

    .line 137
    and-long v31, v2, v22

    .line 138
    .line 139
    cmp-long v31, v31, v25

    .line 140
    .line 141
    if-eqz v31, :cond_b

    .line 142
    .line 143
    if-eqz v16, :cond_a

    .line 144
    .line 145
    const-wide/32 v31, 0x100000

    .line 146
    .line 147
    .line 148
    :goto_9
    or-long v2, v2, v31

    .line 149
    .line 150
    goto :goto_a

    .line 151
    :cond_a
    const-wide/32 v31, 0x80000

    .line 152
    .line 153
    .line 154
    goto :goto_9

    .line 155
    :cond_b
    :goto_a
    if-eqz v16, :cond_c

    .line 156
    .line 157
    move/from16 v16, v27

    .line 158
    .line 159
    goto :goto_b

    .line 160
    :cond_c
    move/from16 v16, v30

    .line 161
    .line 162
    :goto_b
    move/from16 v35, v16

    .line 163
    .line 164
    move/from16 v36, v19

    .line 165
    .line 166
    goto :goto_c

    .line 167
    :cond_d
    move-object/from16 v34, v16

    .line 168
    .line 169
    move/from16 v35, v27

    .line 170
    .line 171
    move/from16 v36, v35

    .line 172
    .line 173
    :goto_c
    const-wide/16 v31, 0x6454

    .line 174
    .line 175
    and-long v37, v2, v31

    .line 176
    .line 177
    cmp-long v16, v37, v25

    .line 178
    .line 179
    if-eqz v16, :cond_13

    .line 180
    .line 181
    sget v19, Lcom/apple/android/music/common/SwipingTrackActionButton;->Q:I

    .line 182
    .line 183
    sget-object v19, Lt8/e;->b:Lt8/e$a;

    .line 184
    .line 185
    invoke-virtual/range {v19 .. v19}, Lt8/e$a;->a()Lt8/e;

    .line 186
    .line 187
    .line 188
    move-result-object v5

    .line 189
    move/from16 v19, v0

    .line 190
    .line 191
    invoke-static {v6, v7}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v5, v0}, Lt8/e;->c(Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eq v11, v4, :cond_f

    .line 200
    .line 201
    if-eqz v0, :cond_e

    .line 202
    .line 203
    goto :goto_d

    .line 204
    :cond_e
    move/from16 v0, v27

    .line 205
    .line 206
    goto :goto_e

    .line 207
    :cond_f
    :goto_d
    move/from16 v0, v24

    .line 208
    .line 209
    :goto_e
    if-eqz v16, :cond_11

    .line 210
    .line 211
    if-eqz v0, :cond_10

    .line 212
    .line 213
    const-wide/32 v37, 0x400000

    .line 214
    .line 215
    .line 216
    :goto_f
    or-long v2, v2, v37

    .line 217
    .line 218
    goto :goto_10

    .line 219
    :cond_10
    const-wide/32 v37, 0x200000

    .line 220
    .line 221
    .line 222
    goto :goto_f

    .line 223
    :cond_11
    :goto_10
    if-eqz v0, :cond_12

    .line 224
    .line 225
    goto :goto_11

    .line 226
    :cond_12
    move/from16 v0, v30

    .line 227
    .line 228
    goto :goto_12

    .line 229
    :cond_13
    move/from16 v19, v0

    .line 230
    .line 231
    :goto_11
    move/from16 v0, v27

    .line 232
    .line 233
    :goto_12
    and-long v20, v2, v20

    .line 234
    .line 235
    cmp-long v5, v20, v25

    .line 236
    .line 237
    if-eqz v5, :cond_14

    .line 238
    .line 239
    sget v5, Lcom/apple/android/music/common/SwipingTrackActionButton;->Q:I

    .line 240
    .line 241
    if-eqz v9, :cond_14

    .line 242
    .line 243
    if-eq v13, v4, :cond_14

    .line 244
    .line 245
    const/4 v4, 0x4

    .line 246
    if-eq v13, v4, :cond_14

    .line 247
    .line 248
    const/4 v4, 0x5

    .line 249
    if-eq v13, v4, :cond_14

    .line 250
    .line 251
    const/16 v4, 0x21

    .line 252
    .line 253
    if-eq v13, v4, :cond_14

    .line 254
    .line 255
    const/16 v4, 0x23

    .line 256
    .line 257
    if-eq v13, v4, :cond_14

    .line 258
    .line 259
    move/from16 v4, v24

    .line 260
    .line 261
    goto :goto_13

    .line 262
    :cond_14
    move/from16 v4, v27

    .line 263
    .line 264
    :goto_13
    and-long v20, v2, v17

    .line 265
    .line 266
    cmp-long v5, v20, v25

    .line 267
    .line 268
    if-eqz v5, :cond_19

    .line 269
    .line 270
    if-eqz v19, :cond_15

    .line 271
    .line 272
    goto :goto_14

    .line 273
    :cond_15
    move/from16 v24, v4

    .line 274
    .line 275
    :goto_14
    if-eqz v5, :cond_17

    .line 276
    .line 277
    if-eqz v24, :cond_16

    .line 278
    .line 279
    const-wide/32 v4, 0x1000000

    .line 280
    .line 281
    .line 282
    :goto_15
    or-long/2addr v2, v4

    .line 283
    goto :goto_16

    .line 284
    :cond_16
    const-wide/32 v4, 0x800000

    .line 285
    .line 286
    .line 287
    goto :goto_15

    .line 288
    :cond_17
    :goto_16
    if-eqz v24, :cond_18

    .line 289
    .line 290
    goto :goto_17

    .line 291
    :cond_18
    move/from16 v27, v30

    .line 292
    .line 293
    :cond_19
    :goto_17
    move/from16 v4, v27

    .line 294
    .line 295
    and-long v19, v2, v31

    .line 296
    .line 297
    cmp-long v5, v19, v25

    .line 298
    .line 299
    if-eqz v5, :cond_1a

    .line 300
    .line 301
    iget-object v5, v1, Lq8/mf;->X:Landroid/widget/ImageView;

    .line 302
    .line 303
    invoke-virtual {v5, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 304
    .line 305
    .line 306
    :cond_1a
    const-wide/16 v19, 0x4010

    .line 307
    .line 308
    and-long v19, v2, v19

    .line 309
    .line 310
    cmp-long v0, v19, v25

    .line 311
    .line 312
    if-eqz v0, :cond_1c

    .line 313
    .line 314
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 315
    .line 316
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 317
    .line 318
    .line 319
    move-result v0

    .line 320
    if-eqz v0, :cond_1b

    .line 321
    .line 322
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 323
    .line 324
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 325
    .line 326
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 327
    .line 328
    .line 329
    move-result-object v5

    .line 330
    const/16 v13, 0xd

    .line 331
    .line 332
    invoke-virtual {v0, v13, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    :cond_1b
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 336
    .line 337
    invoke-virtual {v0, v9}, Lq8/of;->o0(Z)V

    .line 338
    .line 339
    .line 340
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 341
    .line 342
    invoke-virtual {v0, v9}, Lq8/Ae;->o0(Z)V

    .line 343
    .line 344
    .line 345
    :cond_1c
    const-wide/16 v19, 0x4020

    .line 346
    .line 347
    and-long v19, v2, v19

    .line 348
    .line 349
    cmp-long v0, v19, v25

    .line 350
    .line 351
    if-eqz v0, :cond_1d

    .line 352
    .line 353
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 354
    .line 355
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_1d

    .line 360
    .line 361
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 362
    .line 363
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 364
    .line 365
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 366
    .line 367
    .line 368
    move-result-object v5

    .line 369
    const/16 v9, 0x4c

    .line 370
    .line 371
    invoke-virtual {v0, v9, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    :cond_1d
    const-wide/16 v12, 0x5000

    .line 375
    .line 376
    and-long/2addr v12, v2

    .line 377
    cmp-long v0, v12, v25

    .line 378
    .line 379
    if-eqz v0, :cond_1e

    .line 380
    .line 381
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 382
    .line 383
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 384
    .line 385
    .line 386
    move-result v0

    .line 387
    if-eqz v0, :cond_1e

    .line 388
    .line 389
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 390
    .line 391
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 392
    .line 393
    const/16 v5, 0x5f

    .line 394
    .line 395
    move-object/from16 v9, v34

    .line 396
    .line 397
    invoke-virtual {v0, v5, v9}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    :cond_1e
    const-wide/16 v12, 0x4004

    .line 401
    .line 402
    and-long/2addr v12, v2

    .line 403
    cmp-long v0, v12, v25

    .line 404
    .line 405
    if-eqz v0, :cond_20

    .line 406
    .line 407
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 408
    .line 409
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 410
    .line 411
    .line 412
    move-result v0

    .line 413
    if-eqz v0, :cond_1f

    .line 414
    .line 415
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 416
    .line 417
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 418
    .line 419
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 420
    .line 421
    .line 422
    move-result-object v5

    .line 423
    const/16 v9, 0xdb

    .line 424
    .line 425
    invoke-virtual {v0, v9, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 426
    .line 427
    .line 428
    :cond_1f
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 429
    .line 430
    invoke-virtual {v0, v8}, Lq8/of;->q0(Z)V

    .line 431
    .line 432
    .line 433
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 434
    .line 435
    invoke-virtual {v0, v8}, Lq8/Ae;->q0(Z)V

    .line 436
    .line 437
    .line 438
    :cond_20
    const-wide/16 v8, 0x4200

    .line 439
    .line 440
    and-long/2addr v8, v2

    .line 441
    cmp-long v0, v8, v25

    .line 442
    .line 443
    if-eqz v0, :cond_21

    .line 444
    .line 445
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 446
    .line 447
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 448
    .line 449
    .line 450
    move-result v0

    .line 451
    if-eqz v0, :cond_21

    .line 452
    .line 453
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 454
    .line 455
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 456
    .line 457
    invoke-static {v14}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 458
    .line 459
    .line 460
    move-result-object v5

    .line 461
    const/16 v8, 0xe9

    .line 462
    .line 463
    invoke-virtual {v0, v8, v5}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    :cond_21
    and-long v8, v2, v17

    .line 467
    .line 468
    cmp-long v0, v8, v25

    .line 469
    .line 470
    if-eqz v0, :cond_22

    .line 471
    .line 472
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 473
    .line 474
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 475
    .line 476
    .line 477
    move-result v0

    .line 478
    if-nez v0, :cond_22

    .line 479
    .line 480
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 481
    .line 482
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 483
    .line 484
    invoke-virtual {v0, v4}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 485
    .line 486
    .line 487
    :cond_22
    const-wide/16 v4, 0x4080

    .line 488
    .line 489
    and-long/2addr v4, v2

    .line 490
    cmp-long v0, v4, v25

    .line 491
    .line 492
    if-eqz v0, :cond_23

    .line 493
    .line 494
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 495
    .line 496
    invoke-virtual {v0, v10}, Lq8/of;->setProgress(F)V

    .line 497
    .line 498
    .line 499
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 500
    .line 501
    invoke-virtual {v0, v10}, Lq8/Ae;->setProgress(F)V

    .line 502
    .line 503
    .line 504
    :cond_23
    const-wide/16 v4, 0x4040

    .line 505
    .line 506
    and-long/2addr v4, v2

    .line 507
    cmp-long v0, v4, v25

    .line 508
    .line 509
    if-eqz v0, :cond_24

    .line 510
    .line 511
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 512
    .line 513
    invoke-virtual {v0, v6, v7}, Lq8/of;->setPersistentId(J)V

    .line 514
    .line 515
    .line 516
    :cond_24
    const-wide/16 v4, 0x6000

    .line 517
    .line 518
    and-long/2addr v4, v2

    .line 519
    cmp-long v0, v4, v25

    .line 520
    .line 521
    if-eqz v0, :cond_25

    .line 522
    .line 523
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 524
    .line 525
    invoke-virtual {v0, v11}, Lq8/of;->p0(I)V

    .line 526
    .line 527
    .line 528
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 529
    .line 530
    invoke-virtual {v0, v11}, Lq8/Ae;->p0(I)V

    .line 531
    .line 532
    .line 533
    :cond_25
    and-long v4, v2, v22

    .line 534
    .line 535
    cmp-long v0, v4, v25

    .line 536
    .line 537
    if-eqz v0, :cond_26

    .line 538
    .line 539
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 540
    .line 541
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 542
    .line 543
    move/from16 v4, v35

    .line 544
    .line 545
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 546
    .line 547
    .line 548
    :cond_26
    and-long v4, v2, v28

    .line 549
    .line 550
    cmp-long v0, v4, v25

    .line 551
    .line 552
    if-eqz v0, :cond_27

    .line 553
    .line 554
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 555
    .line 556
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 557
    .line 558
    move/from16 v4, v36

    .line 559
    .line 560
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 561
    .line 562
    .line 563
    :cond_27
    const-wide/16 v4, 0x4800

    .line 564
    .line 565
    and-long/2addr v2, v4

    .line 566
    cmp-long v0, v2, v25

    .line 567
    .line 568
    if-eqz v0, :cond_28

    .line 569
    .line 570
    iget-object v0, v1, Lq8/nf;->m0:Landroid/widget/FrameLayout;

    .line 571
    .line 572
    invoke-virtual {v0, v15}, Landroid/view/View;->setClickable(Z)V

    .line 573
    .line 574
    .line 575
    :cond_28
    iget-object v0, v1, Lq8/mf;->a0:Lq8/Ae;

    .line 576
    .line 577
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 578
    .line 579
    .line 580
    iget-object v0, v1, Lq8/mf;->Z:Lq8/of;

    .line 581
    .line 582
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 583
    .line 584
    .line 585
    iget-object v0, v1, Lq8/mf;->Y:Landroidx/databinding/p;

    .line 586
    .line 587
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 588
    .line 589
    if-eqz v0, :cond_29

    .line 590
    .line 591
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 592
    .line 593
    .line 594
    :cond_29
    return-void

    .line 595
    :catchall_0
    move-exception v0

    .line 596
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 597
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/nf;->n0:J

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
    iget-object v0, p0, Lq8/mf;->a0:Lq8/Ae;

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
    iget-object p0, p0, Lq8/mf;->Z:Lq8/of;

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
    const-wide/16 v0, 0x4000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/nf;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/mf;->a0:Lq8/Ae;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/mf;->Z:Lq8/of;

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

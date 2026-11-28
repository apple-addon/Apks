.class public final Lq8/jd;
.super Lq8/id;
.source "MusicApp"


# static fields
.field public static final l0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final j0:Lq8/fd;

.field public k0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/jd;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "small_list_d_item"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d073d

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
    .locals 10

    .line 1
    sget-object v0, Lq8/jd;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x0

    .line 13
    move-object v3, p0

    .line 14
    move-object v4, p1

    .line 15
    move-object v5, p2

    .line 16
    invoke-direct/range {v3 .. v9}, Lq8/id;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/view/View;Lq8/nd;Landroid/widget/FrameLayout;)V

    .line 17
    .line 18
    .line 19
    const-wide/16 p0, -0x1

    .line 20
    .line 21
    iput-wide p0, v3, Lq8/jd;->k0:J

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    aget-object p0, v0, p0

    .line 25
    .line 26
    check-cast p0, Lq8/fd;

    .line 27
    .line 28
    iput-object p0, v3, Lq8/jd;->j0:Lq8/fd;

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 33
    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    aget-object p0, v0, p0

    .line 36
    .line 37
    check-cast p0, Landroid/widget/FrameLayout;

    .line 38
    .line 39
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const p0, 0x7f0a02dc

    .line 43
    .line 44
    .line 45
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v3}, Lq8/jd;->x()V

    .line 49
    .line 50
    .line 51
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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    check-cast p3, Lq8/nd;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    iput-boolean p1, p0, Lq8/id;->f0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    const/16 v1, 0xc4

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/id;->i0:F

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x8

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    iput-boolean p1, p0, Lq8/id;->g0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x10

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    iput p1, p0, Lq8/id;->d0:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x20

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    const/16 v1, 0x5f

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x40

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    const/16 v1, 0x2d

    .line 154
    .line 155
    if-ne v1, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Lq8/w0;

    .line 158
    .line 159
    iput-object p2, p0, Lq8/id;->h0:Lq8/w0;

    .line 160
    .line 161
    monitor-enter p0

    .line 162
    :try_start_a
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 163
    .line 164
    const-wide/16 v2, 0x80

    .line 165
    .line 166
    or-long/2addr p1, v2

    .line 167
    iput-wide p1, p0, Lq8/jd;->k0:J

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
    const/16 v1, 0xe9

    .line 181
    .line 182
    if-ne v1, p1, :cond_6

    .line 183
    .line 184
    check-cast p2, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    iput-boolean p1, p0, Lq8/id;->e0:Z

    .line 191
    .line 192
    monitor-enter p0

    .line 193
    :try_start_c
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 194
    .line 195
    const-wide/16 v2, 0x100

    .line 196
    .line 197
    or-long/2addr p1, v2

    .line 198
    iput-wide p1, p0, Lq8/jd;->k0:J

    .line 199
    .line 200
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 201
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 205
    .line 206
    .line 207
    return v0

    .line 208
    :catchall_6
    move-exception p1

    .line 209
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 210
    throw p1

    .line 211
    :cond_6
    const/16 v1, 0x5c

    .line 212
    .line 213
    if-ne v1, p1, :cond_7

    .line 214
    .line 215
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 216
    .line 217
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 218
    .line 219
    .line 220
    iput-object p2, p0, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 221
    .line 222
    monitor-enter p0

    .line 223
    :try_start_e
    iget-wide p1, p0, Lq8/jd;->k0:J

    .line 224
    .line 225
    const-wide/16 v2, 0x2

    .line 226
    .line 227
    or-long/2addr p1, v2

    .line 228
    iput-wide p1, p0, Lq8/jd;->k0:J

    .line 229
    .line 230
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 231
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 235
    .line 236
    .line 237
    return v0

    .line 238
    :catchall_7
    move-exception p1

    .line 239
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 240
    throw p1

    .line 241
    :cond_7
    const/4 p0, 0x0

    .line 242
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
    iget-wide v2, v1, Lq8/jd;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/jd;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/id;->f0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/id;->i0:F

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/id;->g0:Z

    .line 16
    .line 17
    iget v8, v1, Lq8/id;->d0:I

    .line 18
    .line 19
    iget-object v9, v1, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/id;->h0:Lq8/w0;

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/id;->e0:Z

    .line 24
    .line 25
    iget-object v12, v1, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    const-wide/16 v13, 0x204

    .line 28
    .line 29
    and-long/2addr v13, v2

    .line 30
    cmp-long v13, v13, v4

    .line 31
    .line 32
    const-wide/16 v14, 0x208

    .line 33
    .line 34
    and-long/2addr v14, v2

    .line 35
    cmp-long v14, v14, v4

    .line 36
    .line 37
    const-wide/16 v15, 0x210

    .line 38
    .line 39
    and-long/2addr v15, v2

    .line 40
    cmp-long v15, v15, v4

    .line 41
    .line 42
    const-wide/16 v16, 0x220

    .line 43
    .line 44
    and-long v16, v2, v16

    .line 45
    .line 46
    cmp-long v16, v16, v4

    .line 47
    .line 48
    const-wide/16 v17, 0x240

    .line 49
    .line 50
    and-long v17, v2, v17

    .line 51
    .line 52
    cmp-long v17, v17, v4

    .line 53
    .line 54
    const-wide/16 v18, 0x280

    .line 55
    .line 56
    and-long v18, v2, v18

    .line 57
    .line 58
    cmp-long v18, v18, v4

    .line 59
    .line 60
    const-wide/16 v19, 0x300

    .line 61
    .line 62
    and-long v19, v2, v19

    .line 63
    .line 64
    cmp-long v19, v19, v4

    .line 65
    .line 66
    const-wide/16 v20, 0x202

    .line 67
    .line 68
    and-long v2, v2, v20

    .line 69
    .line 70
    cmp-long v2, v2, v4

    .line 71
    .line 72
    if-eqz v15, :cond_0

    .line 73
    .line 74
    iget-object v3, v1, Lq8/jd;->j0:Lq8/fd;

    .line 75
    .line 76
    invoke-virtual {v3, v7}, Lq8/fd;->o0(Z)V

    .line 77
    .line 78
    .line 79
    :cond_0
    if-eqz v18, :cond_1

    .line 80
    .line 81
    iget-object v3, v1, Lq8/jd;->j0:Lq8/fd;

    .line 82
    .line 83
    invoke-virtual {v3, v10}, Lq8/fd;->q0(Lq8/w0;)V

    .line 84
    .line 85
    .line 86
    :cond_1
    if-eqz v2, :cond_2

    .line 87
    .line 88
    iget-object v2, v1, Lq8/jd;->j0:Lq8/fd;

    .line 89
    .line 90
    invoke-virtual {v2, v12}, Lq8/fd;->r0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    if-eqz v17, :cond_3

    .line 94
    .line 95
    iget-object v2, v1, Lq8/jd;->j0:Lq8/fd;

    .line 96
    .line 97
    invoke-virtual {v2, v9}, Lq8/fd;->s0(Lcom/apple/android/music/common/R0;)V

    .line 98
    .line 99
    .line 100
    :cond_3
    if-eqz v14, :cond_4

    .line 101
    .line 102
    iget-object v2, v1, Lq8/jd;->j0:Lq8/fd;

    .line 103
    .line 104
    invoke-virtual {v2, v6}, Lq8/fd;->t0(F)V

    .line 105
    .line 106
    .line 107
    :cond_4
    if-eqz v13, :cond_5

    .line 108
    .line 109
    iget-object v2, v1, Lq8/jd;->j0:Lq8/fd;

    .line 110
    .line 111
    invoke-virtual {v2, v0}, Lq8/fd;->v0(Z)V

    .line 112
    .line 113
    .line 114
    :cond_5
    if-eqz v19, :cond_6

    .line 115
    .line 116
    iget-object v0, v1, Lq8/jd;->j0:Lq8/fd;

    .line 117
    .line 118
    invoke-virtual {v0, v11}, Lq8/fd;->w0(Z)V

    .line 119
    .line 120
    .line 121
    :cond_6
    if-eqz v16, :cond_7

    .line 122
    .line 123
    iget-object v0, v1, Lq8/jd;->j0:Lq8/fd;

    .line 124
    .line 125
    invoke-virtual {v0, v8}, Lq8/fd;->setPosition(I)V

    .line 126
    .line 127
    .line 128
    :cond_7
    iget-object v0, v1, Lq8/jd;->j0:Lq8/fd;

    .line 129
    .line 130
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 136
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/jd;->k0:J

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
    iget-object p0, p0, Lq8/jd;->j0:Lq8/fd;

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/jd;->k0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/jd;->j0:Lq8/fd;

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

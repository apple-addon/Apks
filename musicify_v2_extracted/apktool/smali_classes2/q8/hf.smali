.class public final Lq8/hf;
.super Lq8/gf;
.source "MusicApp"


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:Lcom/apple/android/music/common/views/CustomTextView;

.field public m0:J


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
    sput-object v0, Lq8/hf;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0abf

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/hf;->n0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x6

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    check-cast v1, Landroid/view/View;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    aget-object v3, v0, v3

    .line 17
    .line 18
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 19
    .line 20
    const/4 v4, 0x7

    .line 21
    aget-object v4, v0, v4

    .line 22
    .line 23
    check-cast v4, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    invoke-direct {p0, p2, v1, p1, v3}, Lq8/gf;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;)V

    .line 26
    .line 27
    .line 28
    const-wide/16 v3, -0x1

    .line 29
    .line 30
    iput-wide v3, p0, Lq8/hf;->m0:J

    .line 31
    .line 32
    const-class p1, Lq8/w0;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lq8/gf;->X:Landroid/view/View;

    .line 38
    .line 39
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lq8/gf;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 43
    .line 44
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const/4 p1, 0x0

    .line 48
    aget-object p1, v0, p1

    .line 49
    .line 50
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 51
    .line 52
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    const/4 p1, 0x2

    .line 56
    aget-object p1, v0, p1

    .line 57
    .line 58
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    iput-object p1, p0, Lq8/hf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const/4 p1, 0x3

    .line 66
    aget-object p1, v0, p1

    .line 67
    .line 68
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    iput-object p1, p0, Lq8/hf;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    const/4 p1, 0x4

    .line 76
    aget-object p1, v0, p1

    .line 77
    .line 78
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    iput-object p1, p0, Lq8/hf;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const/4 p1, 0x5

    .line 86
    aget-object p1, v0, p1

    .line 87
    .line 88
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    iput-object p1, p0, Lq8/hf;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const p1, 0x7f0a02dc

    .line 96
    .line 97
    .line 98
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lq8/hf;->x()V

    .line 102
    .line 103
    .line 104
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
    iput p1, p0, Lq8/gf;->d0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/gf;->Z:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    iput-object p2, p0, Lq8/gf;->f0:Ljava/lang/String;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    const/16 v1, 0x6c

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/gf;->c0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    iput-object p2, p0, Lq8/gf;->b0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    iput-object p2, p0, Lq8/gf;->h0:Ljava/lang/Integer;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x20

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    iput-object p2, p0, Lq8/gf;->e0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    const/16 v1, 0x1b9

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Ljava/lang/String;

    .line 204
    .line 205
    iput-object p2, p0, Lq8/gf;->a0:Ljava/lang/String;

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_e
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x80

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    const/16 v1, 0x187

    .line 227
    .line 228
    if-ne v1, p1, :cond_8

    .line 229
    .line 230
    check-cast p2, Ljava/lang/String;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/gf;->g0:Ljava/lang/String;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_10
    iget-wide p1, p0, Lq8/hf;->m0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x100

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/hf;->m0:J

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
    const/4 p0, 0x0

    .line 254
    return p0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/hf;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/hf;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/gf;->d0:F

    .line 12
    .line 13
    iget v6, v1, Lq8/gf;->Z:I

    .line 14
    .line 15
    iget-object v9, v1, Lq8/gf;->f0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/gf;->c0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/gf;->b0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v15, v1, Lq8/gf;->h0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v10, v1, Lq8/gf;->e0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/gf;->a0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/gf;->g0:Ljava/lang/String;

    .line 28
    .line 29
    const-wide/16 v13, 0x208

    .line 30
    .line 31
    and-long v16, v2, v13

    .line 32
    .line 33
    cmp-long v16, v16, v4

    .line 34
    .line 35
    const/16 v17, 0x1

    .line 36
    .line 37
    const/16 v18, 0x8

    .line 38
    .line 39
    const/16 v19, 0x0

    .line 40
    .line 41
    if-eqz v16, :cond_6

    .line 42
    .line 43
    if-nez v7, :cond_0

    .line 44
    .line 45
    move/from16 v20, v17

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move/from16 v20, v19

    .line 49
    .line 50
    :goto_0
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 51
    .line 52
    .line 53
    move-result v21

    .line 54
    if-eqz v16, :cond_2

    .line 55
    .line 56
    if-eqz v20, :cond_1

    .line 57
    .line 58
    const-wide/32 v22, 0x20000

    .line 59
    .line 60
    .line 61
    :goto_1
    or-long v2, v2, v22

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    const-wide/32 v22, 0x10000

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_2
    :goto_2
    and-long v22, v2, v13

    .line 69
    .line 70
    cmp-long v16, v22, v4

    .line 71
    .line 72
    if-eqz v16, :cond_4

    .line 73
    .line 74
    if-eqz v21, :cond_3

    .line 75
    .line 76
    const-wide/16 v22, 0x2000

    .line 77
    .line 78
    :goto_3
    or-long v2, v2, v22

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_3
    const-wide/16 v22, 0x1000

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_4
    :goto_4
    if-eqz v21, :cond_5

    .line 85
    .line 86
    move/from16 v16, v18

    .line 87
    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move/from16 v16, v19

    .line 90
    .line 91
    :goto_5
    move-wide/from16 v31, v4

    .line 92
    .line 93
    move/from16 v5, v20

    .line 94
    .line 95
    move-wide/from16 v20, v31

    .line 96
    .line 97
    move/from16 v4, v16

    .line 98
    .line 99
    goto :goto_6

    .line 100
    :cond_6
    move-wide/from16 v20, v4

    .line 101
    .line 102
    move/from16 v4, v19

    .line 103
    .line 104
    move v5, v4

    .line 105
    :goto_6
    const-wide/16 v22, 0x210

    .line 106
    .line 107
    and-long v24, v2, v22

    .line 108
    .line 109
    cmp-long v16, v24, v20

    .line 110
    .line 111
    if-eqz v16, :cond_d

    .line 112
    .line 113
    if-nez v8, :cond_7

    .line 114
    .line 115
    goto :goto_7

    .line 116
    :cond_7
    move/from16 v17, v19

    .line 117
    .line 118
    :goto_7
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v24

    .line 122
    if-eqz v16, :cond_9

    .line 123
    .line 124
    if-eqz v17, :cond_8

    .line 125
    .line 126
    const-wide/32 v25, 0x8000

    .line 127
    .line 128
    .line 129
    :goto_8
    or-long v2, v2, v25

    .line 130
    .line 131
    goto :goto_9

    .line 132
    :cond_8
    const-wide/16 v25, 0x4000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_9
    :goto_9
    and-long v25, v2, v22

    .line 136
    .line 137
    cmp-long v16, v25, v20

    .line 138
    .line 139
    if-eqz v16, :cond_b

    .line 140
    .line 141
    if-eqz v24, :cond_a

    .line 142
    .line 143
    const-wide/16 v25, 0x800

    .line 144
    .line 145
    :goto_a
    or-long v2, v2, v25

    .line 146
    .line 147
    goto :goto_b

    .line 148
    :cond_a
    const-wide/16 v25, 0x400

    .line 149
    .line 150
    goto :goto_a

    .line 151
    :cond_b
    :goto_b
    if-eqz v24, :cond_c

    .line 152
    .line 153
    move/from16 v16, v18

    .line 154
    .line 155
    goto :goto_c

    .line 156
    :cond_c
    move/from16 v16, v19

    .line 157
    .line 158
    :goto_c
    move/from16 v27, v16

    .line 159
    .line 160
    goto :goto_d

    .line 161
    :cond_d
    move/from16 v17, v19

    .line 162
    .line 163
    move/from16 v27, v17

    .line 164
    .line 165
    :goto_d
    const-wide/16 v24, 0x300

    .line 166
    .line 167
    and-long v28, v2, v24

    .line 168
    .line 169
    cmp-long v16, v28, v20

    .line 170
    .line 171
    if-eqz v16, :cond_11

    .line 172
    .line 173
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 174
    .line 175
    .line 176
    move-result v26

    .line 177
    if-eqz v16, :cond_f

    .line 178
    .line 179
    if-eqz v26, :cond_e

    .line 180
    .line 181
    const-wide/32 v28, 0x80000

    .line 182
    .line 183
    .line 184
    :goto_e
    or-long v2, v2, v28

    .line 185
    .line 186
    goto :goto_f

    .line 187
    :cond_e
    const-wide/32 v28, 0x40000

    .line 188
    .line 189
    .line 190
    goto :goto_e

    .line 191
    :cond_f
    :goto_f
    if-eqz v26, :cond_10

    .line 192
    .line 193
    goto :goto_10

    .line 194
    :cond_10
    move/from16 v18, v19

    .line 195
    .line 196
    :goto_10
    move/from16 v30, v18

    .line 197
    .line 198
    goto :goto_11

    .line 199
    :cond_11
    move/from16 v30, v19

    .line 200
    .line 201
    :goto_11
    and-long v18, v2, v22

    .line 202
    .line 203
    cmp-long v18, v18, v20

    .line 204
    .line 205
    move-wide/from16 v22, v13

    .line 206
    .line 207
    const/4 v13, 0x0

    .line 208
    if-eqz v18, :cond_13

    .line 209
    .line 210
    if-eqz v17, :cond_12

    .line 211
    .line 212
    const-string v8, ""

    .line 213
    .line 214
    :cond_12
    invoke-static {v8}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 215
    .line 216
    .line 217
    move-result-object v8

    .line 218
    goto :goto_12

    .line 219
    :cond_13
    move-object v8, v13

    .line 220
    :goto_12
    and-long v16, v2, v22

    .line 221
    .line 222
    cmp-long v19, v16, v20

    .line 223
    .line 224
    if-eqz v19, :cond_15

    .line 225
    .line 226
    if-eqz v5, :cond_14

    .line 227
    .line 228
    const-string v7, ""

    .line 229
    .line 230
    :cond_14
    invoke-static {v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    goto :goto_13

    .line 235
    :cond_15
    move-object v5, v13

    .line 236
    :goto_13
    const-wide/16 v16, 0x202

    .line 237
    .line 238
    and-long v16, v2, v16

    .line 239
    .line 240
    cmp-long v7, v16, v20

    .line 241
    .line 242
    if-eqz v7, :cond_16

    .line 243
    .line 244
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 245
    .line 246
    invoke-interface {v7}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 247
    .line 248
    .line 249
    move-result-object v7

    .line 250
    iget-object v14, v1, Lq8/gf;->X:Landroid/view/View;

    .line 251
    .line 252
    invoke-interface {v7, v6, v14, v13}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 253
    .line 254
    .line 255
    :cond_16
    const-wide/16 v6, 0x240

    .line 256
    .line 257
    and-long/2addr v6, v2

    .line 258
    cmp-long v6, v6, v20

    .line 259
    .line 260
    if-eqz v6, :cond_17

    .line 261
    .line 262
    iget-object v6, v1, Lq8/gf;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 263
    .line 264
    invoke-virtual {v6, v10}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    :cond_17
    const-wide/16 v6, 0x201

    .line 268
    .line 269
    and-long/2addr v6, v2

    .line 270
    cmp-long v6, v6, v20

    .line 271
    .line 272
    if-eqz v6, :cond_18

    .line 273
    .line 274
    iget-object v6, v1, Lq8/gf;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 275
    .line 276
    invoke-virtual {v6, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 277
    .line 278
    .line 279
    :cond_18
    const-wide/16 v6, 0x224

    .line 280
    .line 281
    and-long/2addr v6, v2

    .line 282
    cmp-long v0, v6, v20

    .line 283
    .line 284
    if-eqz v0, :cond_19

    .line 285
    .line 286
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 287
    .line 288
    move-object v7, v0

    .line 289
    check-cast v7, Lq8/w0;

    .line 290
    .line 291
    move-object v13, v8

    .line 292
    iget-object v8, v1, Lq8/gf;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 293
    .line 294
    move-object v0, v13

    .line 295
    const/4 v13, 0x0

    .line 296
    const/4 v14, 0x0

    .line 297
    const/4 v10, 0x0

    .line 298
    move-object v6, v11

    .line 299
    const/4 v11, 0x0

    .line 300
    move-object/from16 v16, v12

    .line 301
    .line 302
    const/4 v12, 0x0

    .line 303
    move-object/from16 v17, v16

    .line 304
    .line 305
    const/16 v16, 0x0

    .line 306
    .line 307
    move-object/from16 v22, v17

    .line 308
    .line 309
    const/16 v17, 0x0

    .line 310
    .line 311
    move-wide/from16 v31, v2

    .line 312
    .line 313
    move-object v2, v0

    .line 314
    move-object/from16 v0, v22

    .line 315
    .line 316
    move-wide/from16 v22, v31

    .line 317
    .line 318
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 319
    .line 320
    .line 321
    goto :goto_14

    .line 322
    :cond_19
    move-wide/from16 v22, v2

    .line 323
    .line 324
    move-object v2, v8

    .line 325
    move-object v6, v11

    .line 326
    move-object v0, v12

    .line 327
    :goto_14
    const-wide/16 v7, 0x280

    .line 328
    .line 329
    and-long v7, v22, v7

    .line 330
    .line 331
    cmp-long v3, v7, v20

    .line 332
    .line 333
    if-eqz v3, :cond_1a

    .line 334
    .line 335
    iget-object v3, v1, Lq8/hf;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 336
    .line 337
    invoke-static {v3, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 338
    .line 339
    .line 340
    :cond_1a
    if-eqz v18, :cond_1b

    .line 341
    .line 342
    iget-object v3, v1, Lq8/hf;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 343
    .line 344
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 345
    .line 346
    .line 347
    iget-object v2, v1, Lq8/hf;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 348
    .line 349
    move/from16 v3, v27

    .line 350
    .line 351
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 352
    .line 353
    .line 354
    :cond_1b
    if-eqz v19, :cond_1c

    .line 355
    .line 356
    iget-object v2, v1, Lq8/hf;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 357
    .line 358
    invoke-static {v2, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 359
    .line 360
    .line 361
    iget-object v2, v1, Lq8/hf;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 362
    .line 363
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 364
    .line 365
    .line 366
    :cond_1c
    and-long v2, v22, v24

    .line 367
    .line 368
    cmp-long v2, v2, v20

    .line 369
    .line 370
    if-eqz v2, :cond_1d

    .line 371
    .line 372
    iget-object v2, v1, Lq8/hf;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 373
    .line 374
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 375
    .line 376
    .line 377
    iget-object v0, v1, Lq8/hf;->l0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 378
    .line 379
    move/from16 v1, v30

    .line 380
    .line 381
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 382
    .line 383
    .line 384
    :cond_1d
    return-void

    .line 385
    :catchall_0
    move-exception v0

    .line 386
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 387
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/hf;->m0:J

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/hf;->m0:J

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

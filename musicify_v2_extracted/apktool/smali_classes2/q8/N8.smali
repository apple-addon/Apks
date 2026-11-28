.class public final Lq8/N8;
.super Lq8/M8;
.source "MusicApp"


# static fields
.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final m0:Landroid/view/View;

.field public n0:J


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
    sput-object v0, Lq8/N8;->o0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a01b0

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
    sget-object v0, Lq8/N8;->o0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xa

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
    move-object v6, v1

    .line 14
    check-cast v6, Landroid/widget/ImageButton;

    .line 15
    .line 16
    const/16 v1, 0x9

    .line 17
    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 21
    .line 22
    const/4 v1, 0x7

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v7, v1

    .line 26
    check-cast v7, Landroid/widget/ImageButton;

    .line 27
    .line 28
    const/16 v1, 0x8

    .line 29
    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    move-object v8, v1

    .line 33
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 34
    .line 35
    const/4 v1, 0x2

    .line 36
    aget-object v1, v0, v1

    .line 37
    .line 38
    move-object v9, v1

    .line 39
    check-cast v9, Lcom/apple/android/music/common/views/Monogram;

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    aget-object v1, v0, v1

    .line 43
    .line 44
    move-object v10, v1

    .line 45
    check-cast v10, Lcom/apple/android/music/common/CustomImageView;

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    aget-object v1, v0, v1

    .line 49
    .line 50
    move-object v11, v1

    .line 51
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const/4 v1, 0x4

    .line 54
    aget-object v1, v0, v1

    .line 55
    .line 56
    move-object v12, v1

    .line 57
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    move-object v3, p0

    .line 60
    move-object v4, p1

    .line 61
    move-object v5, p2

    .line 62
    invoke-direct/range {v3 .. v12}, Lq8/M8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageButton;Landroid/widget/ImageButton;Lcom/apple/android/music/common/views/CustomTextToggleButton;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 p0, -0x1

    .line 66
    .line 67
    iput-wide p0, v3, Lq8/N8;->n0:J

    .line 68
    .line 69
    iget-object p0, v3, Lq8/M8;->X:Landroid/widget/ImageButton;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p0, v3, Lq8/M8;->Y:Landroid/widget/ImageButton;

    .line 75
    .line 76
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    iget-object p0, v3, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 80
    .line 81
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x0

    .line 85
    aget-object p0, v0, p0

    .line 86
    .line 87
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    const/4 p0, 0x1

    .line 93
    aget-object p0, v0, p0

    .line 94
    .line 95
    check-cast p0, Landroid/view/View;

    .line 96
    .line 97
    iput-object p0, v3, Lq8/N8;->m0:Landroid/view/View;

    .line 98
    .line 99
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p0, v3, Lq8/M8;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 103
    .line 104
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object p0, v3, Lq8/M8;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 108
    .line 109
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iget-object p0, v3, Lq8/M8;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object p0, v3, Lq8/M8;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const p0, 0x7f0a02dc

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3}, Lq8/N8;->x()V

    .line 129
    .line 130
    .line 131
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
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x182

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    iput-object p2, p0, Lq8/M8;->i0:Ljava/lang/Boolean;

    .line 19
    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 22
    .line 23
    const-wide/16 v2, 0x2

    .line 24
    .line 25
    or-long/2addr p1, v2

    .line 26
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 27
    .line 28
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    throw p1

    .line 39
    :cond_1
    const/16 v0, 0xbe

    .line 40
    .line 41
    if-ne v0, p1, :cond_2

    .line 42
    .line 43
    check-cast p2, Ljava/lang/String;

    .line 44
    .line 45
    iput-object p2, p0, Lq8/M8;->g0:Ljava/lang/String;

    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_2
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 49
    .line 50
    const-wide/16 v2, 0x4

    .line 51
    .line 52
    or-long/2addr p1, v2

    .line 53
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 54
    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 56
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 60
    .line 61
    .line 62
    return v1

    .line 63
    :catchall_1
    move-exception p1

    .line 64
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 65
    throw p1

    .line 66
    :cond_2
    const/16 v0, 0x195

    .line 67
    .line 68
    if-ne v0, p1, :cond_3

    .line 69
    .line 70
    check-cast p2, Ljava/lang/String;

    .line 71
    .line 72
    return v1

    .line 73
    :cond_3
    const/16 v0, 0x1a8

    .line 74
    .line 75
    if-ne v0, p1, :cond_4

    .line 76
    .line 77
    check-cast p2, Ljava/lang/String;

    .line 78
    .line 79
    iput-object p2, p0, Lq8/M8;->f0:Ljava/lang/String;

    .line 80
    .line 81
    monitor-enter p0

    .line 82
    :try_start_4
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 83
    .line 84
    const-wide/16 v2, 0x10

    .line 85
    .line 86
    or-long/2addr p1, v2

    .line 87
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 88
    .line 89
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 90
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 94
    .line 95
    .line 96
    return v1

    .line 97
    :catchall_2
    move-exception p1

    .line 98
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 99
    throw p1

    .line 100
    :cond_4
    const/16 v0, 0x181

    .line 101
    .line 102
    if-ne v0, p1, :cond_5

    .line 103
    .line 104
    check-cast p2, Ljava/lang/Boolean;

    .line 105
    .line 106
    iput-object p2, p0, Lq8/M8;->j0:Ljava/lang/Boolean;

    .line 107
    .line 108
    monitor-enter p0

    .line 109
    :try_start_6
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 110
    .line 111
    const-wide/16 v2, 0x20

    .line 112
    .line 113
    or-long/2addr p1, v2

    .line 114
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 115
    .line 116
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 117
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 121
    .line 122
    .line 123
    return v1

    .line 124
    :catchall_3
    move-exception p1

    .line 125
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 126
    throw p1

    .line 127
    :cond_5
    const/16 v0, 0x41

    .line 128
    .line 129
    if-ne v0, p1, :cond_6

    .line 130
    .line 131
    check-cast p2, Ljava/lang/String;

    .line 132
    .line 133
    iput-object p2, p0, Lq8/M8;->k0:Ljava/lang/String;

    .line 134
    .line 135
    monitor-enter p0

    .line 136
    :try_start_8
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 137
    .line 138
    const-wide/16 v2, 0x40

    .line 139
    .line 140
    or-long/2addr p1, v2

    .line 141
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 142
    .line 143
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 144
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 148
    .line 149
    .line 150
    return v1

    .line 151
    :catchall_4
    move-exception p1

    .line 152
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 153
    throw p1

    .line 154
    :cond_6
    const/16 v0, 0x17e

    .line 155
    .line 156
    if-ne v0, p1, :cond_7

    .line 157
    .line 158
    check-cast p2, Ljava/lang/Boolean;

    .line 159
    .line 160
    iput-object p2, p0, Lq8/M8;->h0:Ljava/lang/Boolean;

    .line 161
    .line 162
    monitor-enter p0

    .line 163
    :try_start_a
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 164
    .line 165
    const-wide/16 v2, 0x80

    .line 166
    .line 167
    or-long/2addr p1, v2

    .line 168
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 169
    .line 170
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 171
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 175
    .line 176
    .line 177
    return v1

    .line 178
    :catchall_5
    move-exception p1

    .line 179
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 180
    throw p1

    .line 181
    :cond_7
    const/16 v0, 0xe3

    .line 182
    .line 183
    if-ne v0, p1, :cond_8

    .line 184
    .line 185
    check-cast p2, Ljava/lang/Boolean;

    .line 186
    .line 187
    iput-object p2, p0, Lq8/M8;->l0:Ljava/lang/Boolean;

    .line 188
    .line 189
    monitor-enter p0

    .line 190
    :try_start_c
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 191
    .line 192
    const-wide/16 v2, 0x100

    .line 193
    .line 194
    or-long/2addr p1, v2

    .line 195
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 196
    .line 197
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 198
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 202
    .line 203
    .line 204
    return v1

    .line 205
    :catchall_6
    move-exception p1

    .line 206
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 207
    throw p1

    .line 208
    :cond_8
    const/16 v0, 0x1b9

    .line 209
    .line 210
    if-ne v0, p1, :cond_9

    .line 211
    .line 212
    check-cast p2, Ljava/lang/String;

    .line 213
    .line 214
    iput-object p2, p0, Lq8/M8;->e0:Ljava/lang/String;

    .line 215
    .line 216
    monitor-enter p0

    .line 217
    :try_start_e
    iget-wide p1, p0, Lq8/N8;->n0:J

    .line 218
    .line 219
    const-wide/16 v2, 0x200

    .line 220
    .line 221
    or-long/2addr p1, v2

    .line 222
    iput-wide p1, p0, Lq8/N8;->n0:J

    .line 223
    .line 224
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 225
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 229
    .line 230
    .line 231
    return v1

    .line 232
    :catchall_7
    move-exception p1

    .line 233
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 234
    throw p1

    .line 235
    :cond_9
    const/4 p0, 0x0

    .line 236
    return p0
.end method

.method public final l()V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/N8;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/N8;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/M8;->i0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v8, v1, Lq8/M8;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, v1, Lq8/M8;->f0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/M8;->j0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/M8;->k0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/M8;->h0:Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/M8;->l0:Ljava/lang/Boolean;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/M8;->e0:Ljava/lang/String;

    .line 26
    .line 27
    const-wide/16 v13, 0x402

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const/16 v16, 0x8

    .line 34
    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    if-eqz v15, :cond_3

    .line 38
    .line 39
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v15, :cond_1

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    const-wide/16 v18, 0x4000

    .line 48
    .line 49
    :goto_0
    or-long v2, v2, v18

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_0
    const-wide/16 v18, 0x2000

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
    move/from16 v0, v16

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    :goto_2
    move/from16 v0, v17

    .line 62
    .line 63
    :goto_3
    const-wide/16 v18, 0x404

    .line 64
    .line 65
    and-long v20, v2, v18

    .line 66
    .line 67
    cmp-long v15, v20, v4

    .line 68
    .line 69
    move-wide/from16 v20, v4

    .line 70
    .line 71
    const/4 v4, 0x1

    .line 72
    if-eqz v15, :cond_8

    .line 73
    .line 74
    if-eqz v8, :cond_4

    .line 75
    .line 76
    move v5, v4

    .line 77
    goto :goto_4

    .line 78
    :cond_4
    move/from16 v5, v17

    .line 79
    .line 80
    :goto_4
    if-eqz v15, :cond_6

    .line 81
    .line 82
    if-eqz v5, :cond_5

    .line 83
    .line 84
    const-wide/32 v22, 0x100000

    .line 85
    .line 86
    .line 87
    :goto_5
    or-long v2, v2, v22

    .line 88
    .line 89
    goto :goto_6

    .line 90
    :cond_5
    const-wide/32 v22, 0x80000

    .line 91
    .line 92
    .line 93
    goto :goto_5

    .line 94
    :cond_6
    :goto_6
    if-eqz v5, :cond_7

    .line 95
    .line 96
    goto :goto_7

    .line 97
    :cond_7
    move/from16 v5, v16

    .line 98
    .line 99
    goto :goto_8

    .line 100
    :cond_8
    :goto_7
    move/from16 v5, v17

    .line 101
    .line 102
    :goto_8
    const-wide/16 v22, 0x410

    .line 103
    .line 104
    and-long v24, v2, v22

    .line 105
    .line 106
    cmp-long v15, v24, v20

    .line 107
    .line 108
    if-eqz v15, :cond_c

    .line 109
    .line 110
    if-nez v6, :cond_9

    .line 111
    .line 112
    move/from16 v24, v4

    .line 113
    .line 114
    goto :goto_9

    .line 115
    :cond_9
    move/from16 v24, v17

    .line 116
    .line 117
    :goto_9
    if-eqz v15, :cond_b

    .line 118
    .line 119
    if-eqz v24, :cond_a

    .line 120
    .line 121
    const-wide/16 v25, 0x1000

    .line 122
    .line 123
    :goto_a
    or-long v2, v2, v25

    .line 124
    .line 125
    goto :goto_b

    .line 126
    :cond_a
    const-wide/16 v25, 0x800

    .line 127
    .line 128
    goto :goto_a

    .line 129
    :cond_b
    :goto_b
    if-eqz v24, :cond_c

    .line 130
    .line 131
    move/from16 v15, v16

    .line 132
    .line 133
    goto :goto_c

    .line 134
    :cond_c
    move/from16 v15, v17

    .line 135
    .line 136
    :goto_c
    const-wide/16 v24, 0x420

    .line 137
    .line 138
    and-long v26, v2, v24

    .line 139
    .line 140
    cmp-long v26, v26, v20

    .line 141
    .line 142
    if-eqz v26, :cond_11

    .line 143
    .line 144
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    if-ne v7, v4, :cond_d

    .line 149
    .line 150
    goto :goto_d

    .line 151
    :cond_d
    move/from16 v4, v17

    .line 152
    .line 153
    :goto_d
    if-eqz v26, :cond_f

    .line 154
    .line 155
    if-eqz v4, :cond_e

    .line 156
    .line 157
    const-wide/32 v26, 0x40000

    .line 158
    .line 159
    .line 160
    :goto_e
    or-long v2, v2, v26

    .line 161
    .line 162
    goto :goto_f

    .line 163
    :cond_e
    const-wide/32 v26, 0x20000

    .line 164
    .line 165
    .line 166
    goto :goto_e

    .line 167
    :cond_f
    :goto_f
    if-eqz v4, :cond_10

    .line 168
    .line 169
    goto :goto_10

    .line 170
    :cond_10
    move/from16 v4, v16

    .line 171
    .line 172
    goto :goto_11

    .line 173
    :cond_11
    :goto_10
    move/from16 v4, v17

    .line 174
    .line 175
    :goto_11
    const-wide/16 v26, 0x480

    .line 176
    .line 177
    and-long v28, v2, v26

    .line 178
    .line 179
    cmp-long v7, v28, v20

    .line 180
    .line 181
    if-eqz v7, :cond_15

    .line 182
    .line 183
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 184
    .line 185
    .line 186
    move-result v10

    .line 187
    if-eqz v7, :cond_13

    .line 188
    .line 189
    if-eqz v10, :cond_12

    .line 190
    .line 191
    const-wide/32 v28, 0x10000

    .line 192
    .line 193
    .line 194
    :goto_12
    or-long v2, v2, v28

    .line 195
    .line 196
    goto :goto_13

    .line 197
    :cond_12
    const-wide/32 v28, 0x8000

    .line 198
    .line 199
    .line 200
    goto :goto_12

    .line 201
    :cond_13
    :goto_13
    if-eqz v10, :cond_14

    .line 202
    .line 203
    move/from16 v16, v17

    .line 204
    .line 205
    :cond_14
    move/from16 v7, v16

    .line 206
    .line 207
    goto :goto_14

    .line 208
    :cond_15
    move/from16 v7, v17

    .line 209
    .line 210
    :goto_14
    const-wide/16 v28, 0x500

    .line 211
    .line 212
    and-long v28, v2, v28

    .line 213
    .line 214
    cmp-long v10, v28, v20

    .line 215
    .line 216
    if-eqz v10, :cond_16

    .line 217
    .line 218
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 219
    .line 220
    .line 221
    move-result v17

    .line 222
    :cond_16
    move/from16 v11, v17

    .line 223
    .line 224
    const-wide/16 v16, 0x600

    .line 225
    .line 226
    and-long v16, v2, v16

    .line 227
    .line 228
    cmp-long v16, v16, v20

    .line 229
    .line 230
    and-long v26, v2, v26

    .line 231
    .line 232
    cmp-long v17, v26, v20

    .line 233
    .line 234
    move-wide/from16 v26, v13

    .line 235
    .line 236
    if-eqz v17, :cond_17

    .line 237
    .line 238
    iget-object v13, v1, Lq8/M8;->X:Landroid/widget/ImageButton;

    .line 239
    .line 240
    invoke-virtual {v13, v7}, Landroid/view/View;->setVisibility(I)V

    .line 241
    .line 242
    .line 243
    iget-object v13, v1, Lq8/M8;->Y:Landroid/widget/ImageButton;

    .line 244
    .line 245
    invoke-virtual {v13, v7}, Landroid/view/View;->setVisibility(I)V

    .line 246
    .line 247
    .line 248
    :cond_17
    if-eqz v10, :cond_18

    .line 249
    .line 250
    iget-object v7, v1, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 251
    .line 252
    invoke-static {v7, v11}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 253
    .line 254
    .line 255
    :cond_18
    const-wide/16 v10, 0x440

    .line 256
    .line 257
    and-long/2addr v10, v2

    .line 258
    cmp-long v7, v10, v20

    .line 259
    .line 260
    if-eqz v7, :cond_19

    .line 261
    .line 262
    iget-object v7, v1, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 263
    .line 264
    invoke-static {v7, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 265
    .line 266
    .line 267
    :cond_19
    and-long v9, v2, v26

    .line 268
    .line 269
    cmp-long v7, v9, v20

    .line 270
    .line 271
    if-eqz v7, :cond_1a

    .line 272
    .line 273
    iget-object v7, v1, Lq8/M8;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 274
    .line 275
    invoke-virtual {v7, v0}, Landroid/view/View;->setVisibility(I)V

    .line 276
    .line 277
    .line 278
    :cond_1a
    and-long v9, v2, v24

    .line 279
    .line 280
    cmp-long v0, v9, v20

    .line 281
    .line 282
    if-eqz v0, :cond_1b

    .line 283
    .line 284
    iget-object v0, v1, Lq8/N8;->m0:Landroid/view/View;

    .line 285
    .line 286
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 287
    .line 288
    .line 289
    :cond_1b
    if-eqz v16, :cond_1c

    .line 290
    .line 291
    iget-object v0, v1, Lq8/M8;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 292
    .line 293
    invoke-virtual {v0, v12}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    iget-object v0, v1, Lq8/M8;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 297
    .line 298
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 299
    .line 300
    .line 301
    :cond_1c
    and-long v9, v2, v18

    .line 302
    .line 303
    cmp-long v0, v9, v20

    .line 304
    .line 305
    if-eqz v0, :cond_1d

    .line 306
    .line 307
    iget-object v0, v1, Lq8/M8;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 308
    .line 309
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 310
    .line 311
    .line 312
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 313
    .line 314
    check-cast v0, Lq8/w0;

    .line 315
    .line 316
    iget-object v7, v1, Lq8/M8;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 317
    .line 318
    move/from16 v17, v15

    .line 319
    .line 320
    const/4 v15, 0x0

    .line 321
    const/16 v16, 0x0

    .line 322
    .line 323
    const/4 v9, 0x0

    .line 324
    const/4 v10, 0x0

    .line 325
    const/4 v11, 0x0

    .line 326
    const/4 v12, 0x0

    .line 327
    const/4 v13, 0x0

    .line 328
    const/4 v14, 0x0

    .line 329
    move-object v4, v6

    .line 330
    move-object v6, v0

    .line 331
    move-object v0, v4

    .line 332
    move/from16 v4, v17

    .line 333
    .line 334
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 335
    .line 336
    .line 337
    goto :goto_15

    .line 338
    :cond_1d
    move-object v0, v6

    .line 339
    move v4, v15

    .line 340
    :goto_15
    and-long v2, v2, v22

    .line 341
    .line 342
    cmp-long v2, v2, v20

    .line 343
    .line 344
    if-eqz v2, :cond_1e

    .line 345
    .line 346
    iget-object v2, v1, Lq8/M8;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 347
    .line 348
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 349
    .line 350
    .line 351
    iget-object v0, v1, Lq8/M8;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 352
    .line 353
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 354
    .line 355
    .line 356
    :cond_1e
    return-void

    .line 357
    :catchall_0
    move-exception v0

    .line 358
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 359
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/N8;->n0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/N8;->n0:J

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

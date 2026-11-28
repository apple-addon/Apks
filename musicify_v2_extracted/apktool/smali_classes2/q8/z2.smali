.class public final Lq8/z2;
.super Lq8/y2;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final l0:LU8/b;

.field public m0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v8, v3

    .line 11
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    move-object v9, v3

    .line 17
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aget-object v3, v0, v3

    .line 21
    .line 22
    move-object v6, v3

    .line 23
    check-cast v6, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    aget-object v0, v0, v3

    .line 27
    .line 28
    move-object v10, v0

    .line 29
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    move-object v4, p0

    .line 32
    move-object v7, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v4 .. v10}, Lq8/y2;-><init>(Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v4, Lq8/z2;->m0:J

    .line 40
    .line 41
    iget-object p0, v4, Lq8/y2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v4, Lq8/y2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v4, Lq8/y2;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v4, Lq8/y2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const p0, 0x7f0a02dc

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LU8/b;

    .line 68
    .line 69
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v4, Lq8/z2;->l0:LU8/b;

    .line 73
    .line 74
    invoke-virtual {v4}, Lq8/z2;->x()V

    .line 75
    .line 76
    .line 77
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

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/y2;->k0:Landroid/view/View$OnClickListener;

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
    iput p1, p0, Lq8/y2;->f0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0xcf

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
    iput-boolean p1, p0, Lq8/y2;->j0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    iput-object p2, p0, Lq8/y2;->b0:Ljava/lang/String;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x8d

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/y2;->i0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x8

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x143

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/Integer;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/y2;->d0:Ljava/lang/Integer;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x10

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x1a

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/String;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/y2;->c0:Ljava/lang/String;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x20

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x138

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/y2;->k0:Landroid/view/View$OnClickListener;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x1c

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Lcom/apple/android/music/i0;

    .line 204
    .line 205
    iput-object p2, p0, Lq8/y2;->e0:Lcom/apple/android/music/i0;

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_e
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x80

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    const/16 v1, 0x83

    .line 227
    .line 228
    if-ne v1, p1, :cond_8

    .line 229
    .line 230
    check-cast p2, Ljava/lang/Integer;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/y2;->g0:Ljava/lang/Integer;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_10
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x100

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    check-cast p2, Landroid/text/SpannableString;

    .line 258
    .line 259
    iput-object p2, p0, Lq8/y2;->h0:Landroid/text/SpannableString;

    .line 260
    .line 261
    monitor-enter p0

    .line 262
    :try_start_12
    iget-wide p1, p0, Lq8/z2;->m0:J

    .line 263
    .line 264
    const-wide/16 v2, 0x200

    .line 265
    .line 266
    or-long/2addr p1, v2

    .line 267
    iput-wide p1, p0, Lq8/z2;->m0:J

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
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/z2;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/z2;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/y2;->f0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/y2;->j0:Z

    .line 14
    .line 15
    iget-object v9, v1, Lq8/y2;->b0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/y2;->i0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v15, v1, Lq8/y2;->d0:Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v8, v1, Lq8/y2;->c0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v14, v1, Lq8/y2;->e0:Lcom/apple/android/music/i0;

    .line 24
    .line 25
    iget-object v10, v1, Lq8/y2;->g0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v11, v1, Lq8/y2;->h0:Landroid/text/SpannableString;

    .line 28
    .line 29
    const-wide/16 v18, 0x402

    .line 30
    .line 31
    and-long v12, v2, v18

    .line 32
    .line 33
    cmp-long v12, v12, v4

    .line 34
    .line 35
    if-eqz v12, :cond_3

    .line 36
    .line 37
    if-eqz v12, :cond_1

    .line 38
    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    const-wide/32 v16, 0x10000

    .line 42
    .line 43
    .line 44
    :goto_0
    or-long v2, v2, v16

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const-wide/32 v16, 0x8000

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 52
    .line 53
    iget-object v6, v1, Lq8/y2;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 54
    .line 55
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const v12, 0x7f070204

    .line 60
    .line 61
    .line 62
    :goto_2
    invoke-virtual {v6, v12}, Landroid/content/res/Resources;->getDimension(I)F

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    goto :goto_3

    .line 67
    :cond_2
    iget-object v6, v1, Lq8/y2;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 68
    .line 69
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const v12, 0x7f07050a

    .line 74
    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    const/4 v6, 0x0

    .line 78
    :goto_3
    const-wide/16 v16, 0x594

    .line 79
    .line 80
    and-long v20, v2, v16

    .line 81
    .line 82
    cmp-long v12, v20, v4

    .line 83
    .line 84
    const-wide/16 v20, 0x480

    .line 85
    .line 86
    const/16 v22, 0x0

    .line 87
    .line 88
    if-eqz v12, :cond_8

    .line 89
    .line 90
    and-long v23, v2, v20

    .line 91
    .line 92
    cmp-long v12, v23, v4

    .line 93
    .line 94
    move-wide/from16 v23, v4

    .line 95
    .line 96
    if-eqz v12, :cond_6

    .line 97
    .line 98
    sget-object v4, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 99
    .line 100
    if-ne v14, v4, :cond_4

    .line 101
    .line 102
    const/4 v4, 0x1

    .line 103
    goto :goto_4

    .line 104
    :cond_4
    move/from16 v4, v22

    .line 105
    .line 106
    :goto_4
    if-eqz v12, :cond_7

    .line 107
    .line 108
    if-eqz v4, :cond_5

    .line 109
    .line 110
    const-wide/16 v25, 0x1000

    .line 111
    .line 112
    :goto_5
    or-long v2, v2, v25

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_5
    const-wide/16 v25, 0x800

    .line 116
    .line 117
    goto :goto_5

    .line 118
    :cond_6
    move/from16 v4, v22

    .line 119
    .line 120
    :cond_7
    :goto_6
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    goto :goto_7

    .line 125
    :cond_8
    move-wide/from16 v23, v4

    .line 126
    .line 127
    move/from16 v4, v22

    .line 128
    .line 129
    move v5, v4

    .line 130
    :goto_7
    const-wide/16 v25, 0x408

    .line 131
    .line 132
    and-long v27, v2, v25

    .line 133
    .line 134
    cmp-long v10, v27, v23

    .line 135
    .line 136
    if-eqz v10, :cond_c

    .line 137
    .line 138
    iget-object v12, v1, Lq8/y2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 139
    .line 140
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object v12

    .line 144
    const v13, 0x7f14024c

    .line 145
    .line 146
    .line 147
    move-wide/from16 v29, v2

    .line 148
    .line 149
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    invoke-virtual {v12, v13, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    if-eqz v10, :cond_a

    .line 162
    .line 163
    if-eqz v3, :cond_9

    .line 164
    .line 165
    const-wide/16 v12, 0x4000

    .line 166
    .line 167
    :goto_8
    or-long v12, v29, v12

    .line 168
    .line 169
    goto :goto_9

    .line 170
    :cond_9
    const-wide/16 v12, 0x2000

    .line 171
    .line 172
    goto :goto_8

    .line 173
    :cond_a
    move-wide/from16 v12, v29

    .line 174
    .line 175
    :goto_9
    if-eqz v3, :cond_b

    .line 176
    .line 177
    const/16 v22, 0x8

    .line 178
    .line 179
    :cond_b
    move-object v10, v2

    .line 180
    move-wide v2, v12

    .line 181
    goto :goto_a

    .line 182
    :cond_c
    move-wide/from16 v29, v2

    .line 183
    .line 184
    const/4 v10, 0x0

    .line 185
    :goto_a
    const-wide/16 v12, 0x420

    .line 186
    .line 187
    and-long/2addr v12, v2

    .line 188
    cmp-long v12, v12, v23

    .line 189
    .line 190
    const-wide/16 v29, 0x600

    .line 191
    .line 192
    and-long v29, v2, v29

    .line 193
    .line 194
    cmp-long v29, v29, v23

    .line 195
    .line 196
    if-eqz v29, :cond_d

    .line 197
    .line 198
    iget-object v13, v1, Lq8/y2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    move-wide/from16 v30, v2

    .line 205
    .line 206
    const v2, 0x7f14024d

    .line 207
    .line 208
    .line 209
    filled-new-array {v11}, [Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-virtual {v13, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    goto :goto_b

    .line 218
    :cond_d
    move-wide/from16 v30, v2

    .line 219
    .line 220
    const/4 v2, 0x0

    .line 221
    :goto_b
    const-wide/16 v32, 0x401

    .line 222
    .line 223
    and-long v32, v30, v32

    .line 224
    .line 225
    cmp-long v3, v32, v23

    .line 226
    .line 227
    if-eqz v3, :cond_e

    .line 228
    .line 229
    iget-object v3, v1, Lq8/y2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 230
    .line 231
    invoke-virtual {v3, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 232
    .line 233
    .line 234
    :cond_e
    and-long v20, v30, v20

    .line 235
    .line 236
    cmp-long v0, v20, v23

    .line 237
    .line 238
    if-eqz v0, :cond_f

    .line 239
    .line 240
    iget-object v0, v1, Lq8/y2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 241
    .line 242
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 243
    .line 244
    .line 245
    :cond_f
    if-eqz v12, :cond_10

    .line 246
    .line 247
    iget-object v0, v1, Lq8/y2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 248
    .line 249
    invoke-virtual {v0, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    :cond_10
    and-long v3, v30, v16

    .line 253
    .line 254
    cmp-long v0, v3, v23

    .line 255
    .line 256
    if-eqz v0, :cond_11

    .line 257
    .line 258
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 259
    .line 260
    check-cast v0, Lq8/w0;

    .line 261
    .line 262
    iget-object v8, v1, Lq8/y2;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 263
    .line 264
    const/4 v12, 0x0

    .line 265
    const/4 v13, 0x0

    .line 266
    move-object/from16 v27, v10

    .line 267
    .line 268
    const/4 v10, 0x0

    .line 269
    move-object v3, v11

    .line 270
    const/4 v11, 0x0

    .line 271
    const/16 v17, 0x0

    .line 272
    .line 273
    move-object v4, v7

    .line 274
    move-object v7, v0

    .line 275
    move-object v0, v4

    .line 276
    move/from16 v16, v5

    .line 277
    .line 278
    move/from16 v4, v22

    .line 279
    .line 280
    move-object/from16 v5, v27

    .line 281
    .line 282
    invoke-static/range {v7 .. v17}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 283
    .line 284
    .line 285
    goto :goto_c

    .line 286
    :cond_11
    move-object v0, v7

    .line 287
    move-object v5, v10

    .line 288
    move-object v3, v11

    .line 289
    move/from16 v4, v22

    .line 290
    .line 291
    :goto_c
    and-long v7, v30, v25

    .line 292
    .line 293
    cmp-long v7, v7, v23

    .line 294
    .line 295
    const/4 v8, 0x4

    .line 296
    if-eqz v7, :cond_13

    .line 297
    .line 298
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 299
    .line 300
    if-lt v7, v8, :cond_12

    .line 301
    .line 302
    iget-object v7, v1, Lq8/y2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 303
    .line 304
    invoke-virtual {v7, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    :cond_12
    iget-object v5, v1, Lq8/y2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 308
    .line 309
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 310
    .line 311
    .line 312
    iget-object v0, v1, Lq8/y2;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 313
    .line 314
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 315
    .line 316
    .line 317
    :cond_13
    const-wide/16 v4, 0x400

    .line 318
    .line 319
    and-long v4, v30, v4

    .line 320
    .line 321
    cmp-long v0, v4, v23

    .line 322
    .line 323
    if-eqz v0, :cond_14

    .line 324
    .line 325
    iget-object v0, v1, Lq8/y2;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 326
    .line 327
    iget-object v4, v1, Lq8/z2;->l0:LU8/b;

    .line 328
    .line 329
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 330
    .line 331
    .line 332
    :cond_14
    and-long v4, v30, v18

    .line 333
    .line 334
    cmp-long v0, v4, v23

    .line 335
    .line 336
    if-eqz v0, :cond_15

    .line 337
    .line 338
    iget-object v0, v1, Lq8/y2;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 339
    .line 340
    const/4 v4, 0x0

    .line 341
    invoke-static {v0, v4, v6}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 342
    .line 343
    .line 344
    :cond_15
    if-eqz v29, :cond_17

    .line 345
    .line 346
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 347
    .line 348
    if-lt v0, v8, :cond_16

    .line 349
    .line 350
    iget-object v0, v1, Lq8/y2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 351
    .line 352
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 353
    .line 354
    .line 355
    :cond_16
    iget-object v0, v1, Lq8/y2;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 356
    .line 357
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 358
    .line 359
    .line 360
    :cond_17
    return-void

    .line 361
    :catchall_0
    move-exception v0

    .line 362
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 363
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/z2;->m0:J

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
    iput-wide v0, p0, Lq8/z2;->m0:J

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

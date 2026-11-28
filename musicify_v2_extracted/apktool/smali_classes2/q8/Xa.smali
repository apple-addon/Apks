.class public final Lq8/Xa;
.super Lq8/Wa;
.source "MusicApp"


# instance fields
.field public final b0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Landroid/widget/Space;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final g0:Landroid/widget/Space;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v3, -0x1

    .line 13
    .line 14
    iput-wide v3, p0, Lq8/Xa;->j0:J

    .line 15
    .line 16
    aget-object p1, v0, v2

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    aget-object p1, v0, p1

    .line 25
    .line 26
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 27
    .line 28
    iput-object p1, p0, Lq8/Xa;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x2

    .line 34
    aget-object p1, v0, p1

    .line 35
    .line 36
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    iput-object p1, p0, Lq8/Xa;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    const/4 p1, 0x3

    .line 44
    aget-object p1, v0, p1

    .line 45
    .line 46
    check-cast p1, Landroid/widget/Space;

    .line 47
    .line 48
    iput-object p1, p0, Lq8/Xa;->d0:Landroid/widget/Space;

    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p1, 0x4

    .line 54
    aget-object p1, v0, p1

    .line 55
    .line 56
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    iput-object p1, p0, Lq8/Xa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x5

    .line 64
    aget-object p1, v0, p1

    .line 65
    .line 66
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    iput-object p1, p0, Lq8/Xa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    const/4 p1, 0x6

    .line 74
    aget-object p1, v0, p1

    .line 75
    .line 76
    check-cast p1, Landroid/widget/Space;

    .line 77
    .line 78
    iput-object p1, p0, Lq8/Xa;->g0:Landroid/widget/Space;

    .line 79
    .line 80
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 p1, 0x7

    .line 84
    aget-object p1, v0, p1

    .line 85
    .line 86
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    iput-object p1, p0, Lq8/Xa;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 p1, 0x8

    .line 94
    .line 95
    aget-object p1, v0, p1

    .line 96
    .line 97
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    iput-object p1, p0, Lq8/Xa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const p1, 0x7f0a02dc

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0}, Lq8/Xa;->x()V

    .line 111
    .line 112
    .line 113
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
    .locals 2

    .line 1
    const/16 v0, 0xaa

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x150

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xe5

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/Xa;->r0(Ljava/lang/Boolean;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0xb3

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/Xa;->q0(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x98

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/Xa;->p0(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x2f

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Ljava/lang/String;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/Xa;->o0(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/16 p0, 0xae

    .line 63
    .line 64
    if-ne p0, p1, :cond_6

    .line 65
    .line 66
    check-cast p2, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_6
    const/4 p0, 0x0

    .line 73
    return p0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Xa;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Xa;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Wa;->Y:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Wa;->a0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Wa;->X:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Wa;->Z:Ljava/lang/String;

    .line 18
    .line 19
    const-wide/16 v9, 0x84

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    if-eqz v11, :cond_3

    .line 26
    .line 27
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v11, :cond_1

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-wide/32 v11, 0x8000

    .line 36
    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v11

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v11, 0x4000

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, v1, Lq8/Xa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const v11, 0x7f140578

    .line 52
    .line 53
    .line 54
    :goto_2
    invoke-virtual {v0, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    goto :goto_3

    .line 59
    :cond_2
    iget-object v0, v1, Lq8/Xa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    const v11, 0x7f14026d

    .line 66
    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    const/4 v0, 0x0

    .line 70
    :goto_3
    const-wide/16 v11, 0x88

    .line 71
    .line 72
    and-long v13, v2, v11

    .line 73
    .line 74
    cmp-long v13, v13, v4

    .line 75
    .line 76
    const/16 v14, 0x8

    .line 77
    .line 78
    const/4 v15, 0x1

    .line 79
    const/16 v16, 0x0

    .line 80
    .line 81
    if-eqz v13, :cond_8

    .line 82
    .line 83
    if-eqz v6, :cond_4

    .line 84
    .line 85
    move/from16 v17, v15

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_4
    move/from16 v17, v16

    .line 89
    .line 90
    :goto_4
    if-eqz v13, :cond_6

    .line 91
    .line 92
    if-eqz v17, :cond_5

    .line 93
    .line 94
    const-wide/16 v18, 0x800

    .line 95
    .line 96
    :goto_5
    or-long v2, v2, v18

    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_5
    const-wide/16 v18, 0x400

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_6
    :goto_6
    if-eqz v17, :cond_7

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_7
    move v13, v14

    .line 106
    goto :goto_8

    .line 107
    :cond_8
    :goto_7
    move/from16 v13, v16

    .line 108
    .line 109
    :goto_8
    const-wide/16 v17, 0x90

    .line 110
    .line 111
    and-long v19, v2, v17

    .line 112
    .line 113
    cmp-long v19, v19, v4

    .line 114
    .line 115
    if-eqz v19, :cond_d

    .line 116
    .line 117
    if-eqz v7, :cond_9

    .line 118
    .line 119
    move/from16 v20, v15

    .line 120
    .line 121
    goto :goto_9

    .line 122
    :cond_9
    move/from16 v20, v16

    .line 123
    .line 124
    :goto_9
    if-eqz v19, :cond_b

    .line 125
    .line 126
    if-eqz v20, :cond_a

    .line 127
    .line 128
    const-wide/16 v21, 0x200

    .line 129
    .line 130
    :goto_a
    or-long v2, v2, v21

    .line 131
    .line 132
    goto :goto_b

    .line 133
    :cond_a
    const-wide/16 v21, 0x100

    .line 134
    .line 135
    goto :goto_a

    .line 136
    :cond_b
    :goto_b
    if-eqz v20, :cond_c

    .line 137
    .line 138
    move/from16 v19, v16

    .line 139
    .line 140
    goto :goto_c

    .line 141
    :cond_c
    move/from16 v19, v14

    .line 142
    .line 143
    :goto_c
    move-wide/from16 v25, v4

    .line 144
    .line 145
    move/from16 v4, v19

    .line 146
    .line 147
    move-wide/from16 v19, v25

    .line 148
    .line 149
    goto :goto_d

    .line 150
    :cond_d
    move-wide/from16 v19, v4

    .line 151
    .line 152
    move/from16 v4, v16

    .line 153
    .line 154
    :goto_d
    const-wide/16 v21, 0xa0

    .line 155
    .line 156
    and-long v23, v2, v21

    .line 157
    .line 158
    cmp-long v5, v23, v19

    .line 159
    .line 160
    if-eqz v5, :cond_11

    .line 161
    .line 162
    if-eqz v8, :cond_e

    .line 163
    .line 164
    goto :goto_e

    .line 165
    :cond_e
    move/from16 v15, v16

    .line 166
    .line 167
    :goto_e
    if-eqz v5, :cond_10

    .line 168
    .line 169
    if-eqz v15, :cond_f

    .line 170
    .line 171
    const-wide/16 v23, 0x2000

    .line 172
    .line 173
    :goto_f
    or-long v2, v2, v23

    .line 174
    .line 175
    goto :goto_10

    .line 176
    :cond_f
    const-wide/16 v23, 0x1000

    .line 177
    .line 178
    goto :goto_f

    .line 179
    :cond_10
    :goto_10
    if-eqz v15, :cond_12

    .line 180
    .line 181
    :cond_11
    move/from16 v14, v16

    .line 182
    .line 183
    :cond_12
    and-long/2addr v11, v2

    .line 184
    cmp-long v5, v11, v19

    .line 185
    .line 186
    if-eqz v5, :cond_13

    .line 187
    .line 188
    iget-object v5, v1, Lq8/Xa;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 189
    .line 190
    invoke-virtual {v5, v13}, Landroid/view/View;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    iget-object v5, v1, Lq8/Xa;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 194
    .line 195
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    iget-object v5, v1, Lq8/Xa;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    invoke-virtual {v5, v13}, Landroid/view/View;->setVisibility(I)V

    .line 201
    .line 202
    .line 203
    :cond_13
    and-long v5, v2, v21

    .line 204
    .line 205
    cmp-long v5, v5, v19

    .line 206
    .line 207
    if-eqz v5, :cond_14

    .line 208
    .line 209
    iget-object v5, v1, Lq8/Xa;->d0:Landroid/widget/Space;

    .line 210
    .line 211
    invoke-virtual {v5, v14}, Landroid/view/View;->setVisibility(I)V

    .line 212
    .line 213
    .line 214
    iget-object v5, v1, Lq8/Xa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 215
    .line 216
    invoke-virtual {v5, v14}, Landroid/view/View;->setVisibility(I)V

    .line 217
    .line 218
    .line 219
    iget-object v5, v1, Lq8/Xa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 220
    .line 221
    invoke-static {v5, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 222
    .line 223
    .line 224
    iget-object v5, v1, Lq8/Xa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 225
    .line 226
    invoke-virtual {v5, v14}, Landroid/view/View;->setVisibility(I)V

    .line 227
    .line 228
    .line 229
    :cond_14
    and-long v5, v2, v9

    .line 230
    .line 231
    cmp-long v5, v5, v19

    .line 232
    .line 233
    if-eqz v5, :cond_15

    .line 234
    .line 235
    iget-object v5, v1, Lq8/Xa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 236
    .line 237
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 238
    .line 239
    .line 240
    :cond_15
    and-long v2, v2, v17

    .line 241
    .line 242
    cmp-long v0, v2, v19

    .line 243
    .line 244
    if-eqz v0, :cond_16

    .line 245
    .line 246
    iget-object v0, v1, Lq8/Xa;->g0:Landroid/widget/Space;

    .line 247
    .line 248
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 249
    .line 250
    .line 251
    iget-object v0, v1, Lq8/Xa;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 252
    .line 253
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 254
    .line 255
    .line 256
    iget-object v0, v1, Lq8/Xa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 257
    .line 258
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 259
    .line 260
    .line 261
    iget-object v0, v1, Lq8/Xa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 262
    .line 263
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 264
    .line 265
    .line 266
    :cond_16
    return-void

    .line 267
    :catchall_0
    move-exception v0

    .line 268
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 269
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Wa;->Z:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Xa;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Xa;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x2f

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final p0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Wa;->X:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Xa;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Xa;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x98

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Wa;->a0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Xa;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Xa;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb3

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final r0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Wa;->Y:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Xa;->j0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Xa;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe5

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Xa;->j0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Xa;->j0:J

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

.class public final Lq8/n6;
.super Lq8/m6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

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
    const/4 v2, 0x3

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Landroid/widget/ImageView;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    aget-object v0, v0, v2

    .line 27
    .line 28
    move-object v9, v0

    .line 29
    check-cast v9, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/m6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Lcom/apple/android/music/common/views/AutosizeTextView;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/n6;->g0:J

    .line 40
    .line 41
    iget-object p0, v3, Lq8/m6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/m6;->Y:Landroid/widget/ImageView;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/m6;->Z:Landroid/widget/RelativeLayout;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v3, Lq8/m6;->a0:Lcom/apple/android/music/common/views/AutosizeTextView;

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
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    new-instance p0, LU8/b;

    .line 68
    .line 69
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p0, v3, Lq8/n6;->f0:LU8/b;

    .line 73
    .line 74
    invoke-virtual {v3}, Lq8/n6;->x()V

    .line 75
    .line 76
    .line 77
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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/n6;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/n6;->g0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/n6;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/n6;->g0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x6c

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/n6;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x20

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/n6;->g0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 57
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/m6;->d0:Lcom/apple/android/music/common/r;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/m6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p2, v0, p1, p0}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/n6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xa8

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/n6;->q0(Z)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x5f

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Lcom/apple/android/music/common/r;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/n6;->p0(Lcom/apple/android/music/common/r;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x167

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Boolean;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lq8/n6;->r0(Z)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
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
    iget-wide v2, v1, Lq8/n6;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/n6;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/m6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/m6;->e0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/m6;->c0:Z

    .line 16
    .line 17
    const-wide/16 v8, 0x71

    .line 18
    .line 19
    and-long/2addr v8, v2

    .line 20
    cmp-long v8, v8, v4

    .line 21
    .line 22
    const-wide/16 v9, 0x51

    .line 23
    .line 24
    const/4 v11, 0x1

    .line 25
    const-wide/16 v12, 0x61

    .line 26
    .line 27
    const/4 v14, 0x0

    .line 28
    const/4 v15, 0x0

    .line 29
    if-eqz v8, :cond_5

    .line 30
    .line 31
    and-long v16, v2, v9

    .line 32
    .line 33
    cmp-long v8, v16, v4

    .line 34
    .line 35
    if-eqz v8, :cond_0

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move-object v8, v14

    .line 45
    :goto_0
    and-long v16, v2, v12

    .line 46
    .line 47
    cmp-long v16, v16, v4

    .line 48
    .line 49
    if-eqz v16, :cond_4

    .line 50
    .line 51
    if-eqz v0, :cond_1

    .line 52
    .line 53
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v17

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move-object/from16 v17, v14

    .line 59
    .line 60
    :goto_1
    if-nez v17, :cond_2

    .line 61
    .line 62
    move/from16 v18, v11

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    move/from16 v18, v15

    .line 66
    .line 67
    :goto_2
    if-eqz v16, :cond_6

    .line 68
    .line 69
    if-eqz v18, :cond_3

    .line 70
    .line 71
    const-wide/16 v19, 0x100

    .line 72
    .line 73
    :goto_3
    or-long v2, v2, v19

    .line 74
    .line 75
    goto :goto_5

    .line 76
    :cond_3
    const-wide/16 v19, 0x80

    .line 77
    .line 78
    goto :goto_3

    .line 79
    :cond_4
    move-object/from16 v17, v14

    .line 80
    .line 81
    :goto_4
    move/from16 v18, v15

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_5
    move-object v8, v14

    .line 85
    move-object/from16 v17, v8

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_6
    :goto_5
    const-wide/16 v19, 0x43

    .line 89
    .line 90
    and-long v21, v2, v19

    .line 91
    .line 92
    cmp-long v16, v21, v4

    .line 93
    .line 94
    const-wide/16 v21, 0x800

    .line 95
    .line 96
    if-eqz v16, :cond_8

    .line 97
    .line 98
    if-eqz v16, :cond_8

    .line 99
    .line 100
    if-eqz v6, :cond_7

    .line 101
    .line 102
    const-wide/16 v23, 0x1000

    .line 103
    .line 104
    or-long v2, v2, v23

    .line 105
    .line 106
    goto :goto_6

    .line 107
    :cond_7
    or-long v2, v2, v21

    .line 108
    .line 109
    :cond_8
    :goto_6
    const-wide/16 v23, 0x48

    .line 110
    .line 111
    and-long v25, v2, v23

    .line 112
    .line 113
    cmp-long v16, v25, v4

    .line 114
    .line 115
    const/16 v25, 0x8

    .line 116
    .line 117
    if-eqz v16, :cond_b

    .line 118
    .line 119
    if-eqz v16, :cond_a

    .line 120
    .line 121
    if-eqz v7, :cond_9

    .line 122
    .line 123
    const-wide/16 v26, 0x4000

    .line 124
    .line 125
    :goto_7
    or-long v2, v2, v26

    .line 126
    .line 127
    goto :goto_8

    .line 128
    :cond_9
    const-wide/16 v26, 0x2000

    .line 129
    .line 130
    goto :goto_7

    .line 131
    :cond_a
    :goto_8
    if-eqz v7, :cond_b

    .line 132
    .line 133
    move/from16 v7, v25

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_b
    move v7, v15

    .line 137
    :goto_9
    and-long v26, v2, v12

    .line 138
    .line 139
    cmp-long v16, v26, v4

    .line 140
    .line 141
    if-eqz v16, :cond_d

    .line 142
    .line 143
    if-eqz v18, :cond_c

    .line 144
    .line 145
    const-string v17, ""

    .line 146
    .line 147
    :cond_c
    invoke-static/range {v17 .. v17}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 148
    .line 149
    .line 150
    move-result-object v16

    .line 151
    move-wide/from16 v28, v4

    .line 152
    .line 153
    move-object/from16 v4, v16

    .line 154
    .line 155
    move-wide/from16 v16, v28

    .line 156
    .line 157
    goto :goto_a

    .line 158
    :cond_d
    move-wide/from16 v16, v4

    .line 159
    .line 160
    move-object v4, v14

    .line 161
    :goto_a
    and-long v21, v2, v21

    .line 162
    .line 163
    cmp-long v5, v21, v16

    .line 164
    .line 165
    if-eqz v5, :cond_f

    .line 166
    .line 167
    if-eqz v0, :cond_e

    .line 168
    .line 169
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v14

    .line 173
    :cond_e
    if-nez v14, :cond_f

    .line 174
    .line 175
    move v0, v11

    .line 176
    goto :goto_b

    .line 177
    :cond_f
    move v0, v15

    .line 178
    :goto_b
    and-long v21, v2, v19

    .line 179
    .line 180
    cmp-long v5, v21, v16

    .line 181
    .line 182
    if-eqz v5, :cond_13

    .line 183
    .line 184
    if-eqz v6, :cond_10

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_10
    move v11, v0

    .line 188
    :goto_c
    if-eqz v5, :cond_12

    .line 189
    .line 190
    if-eqz v11, :cond_11

    .line 191
    .line 192
    const-wide/16 v5, 0x400

    .line 193
    .line 194
    :goto_d
    or-long/2addr v2, v5

    .line 195
    goto :goto_e

    .line 196
    :cond_11
    const-wide/16 v5, 0x200

    .line 197
    .line 198
    goto :goto_d

    .line 199
    :cond_12
    :goto_e
    if-eqz v11, :cond_13

    .line 200
    .line 201
    move/from16 v15, v25

    .line 202
    .line 203
    :cond_13
    and-long v5, v2, v12

    .line 204
    .line 205
    cmp-long v0, v5, v16

    .line 206
    .line 207
    if-eqz v0, :cond_14

    .line 208
    .line 209
    iget-object v0, v1, Lq8/m6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 210
    .line 211
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 212
    .line 213
    .line 214
    :cond_14
    and-long v4, v2, v19

    .line 215
    .line 216
    cmp-long v0, v4, v16

    .line 217
    .line 218
    if-eqz v0, :cond_15

    .line 219
    .line 220
    iget-object v0, v1, Lq8/m6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 221
    .line 222
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 223
    .line 224
    .line 225
    :cond_15
    const-wide/16 v4, 0x40

    .line 226
    .line 227
    and-long/2addr v4, v2

    .line 228
    cmp-long v0, v4, v16

    .line 229
    .line 230
    if-eqz v0, :cond_16

    .line 231
    .line 232
    iget-object v0, v1, Lq8/m6;->Y:Landroid/widget/ImageView;

    .line 233
    .line 234
    iget-object v4, v1, Lq8/n6;->f0:LU8/b;

    .line 235
    .line 236
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 237
    .line 238
    .line 239
    :cond_16
    and-long v4, v2, v23

    .line 240
    .line 241
    cmp-long v0, v4, v16

    .line 242
    .line 243
    if-eqz v0, :cond_17

    .line 244
    .line 245
    iget-object v0, v1, Lq8/m6;->Y:Landroid/widget/ImageView;

    .line 246
    .line 247
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 248
    .line 249
    .line 250
    :cond_17
    and-long/2addr v2, v9

    .line 251
    cmp-long v0, v2, v16

    .line 252
    .line 253
    if-eqz v0, :cond_18

    .line 254
    .line 255
    iget-object v0, v1, Lq8/m6;->a0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 256
    .line 257
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    :cond_18
    return-void

    .line 261
    :catchall_0
    move-exception v0

    .line 262
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 263
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/m6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/n6;->g0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/n6;->g0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final p0(Lcom/apple/android/music/common/r;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/m6;->d0:Lcom/apple/android/music/common/r;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/n6;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/n6;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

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

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/m6;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/n6;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/n6;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xa8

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

.method public final r0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/m6;->c0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/n6;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/n6;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x167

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
    iget-wide v0, p0, Lq8/n6;->g0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/n6;->g0:J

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

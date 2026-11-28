.class public final Lq8/V6;
.super Lq8/U6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final e0:Landroid/widget/LinearLayout;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x4

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/view/View;

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    aget-object v2, v0, v2

    .line 27
    .line 28
    move-object v9, v2

    .line 29
    check-cast v9, Landroid/widget/LinearLayout;

    .line 30
    .line 31
    move-object v3, p0

    .line 32
    move-object v4, p1

    .line 33
    move-object v5, p2

    .line 34
    invoke-direct/range {v3 .. v9}, Lq8/U6;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;)V

    .line 35
    .line 36
    .line 37
    const-wide/16 p0, -0x1

    .line 38
    .line 39
    iput-wide p0, v3, Lq8/V6;->g0:J

    .line 40
    .line 41
    const-class p0, Lq8/w0;

    .line 42
    .line 43
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, v3, Lq8/U6;->X:Landroid/view/View;

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/U6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v3, Lq8/U6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, v3, Lq8/U6;->a0:Landroid/widget/LinearLayout;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const/4 p0, 0x1

    .line 67
    aget-object p1, v0, p0

    .line 68
    .line 69
    check-cast p1, Landroid/widget/LinearLayout;

    .line 70
    .line 71
    iput-object p1, v3, Lq8/V6;->e0:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const p1, 0x7f0a02dc

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p1, LU8/b;

    .line 83
    .line 84
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 85
    .line 86
    .line 87
    iput-object p1, v3, Lq8/V6;->f0:LU8/b;

    .line 88
    .line 89
    invoke-virtual {v3}, Lq8/V6;->x()V

    .line 90
    .line 91
    .line 92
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
    iget-wide p2, p0, Lq8/V6;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/V6;->g0:J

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
    iget-wide p2, p0, Lq8/V6;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/V6;->g0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lq8/U6;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/U6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/U6;->d0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/V6;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/V6;->g0:J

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
    const/16 v1, 0x5c

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 38
    .line 39
    invoke-virtual {p0, p2}, Lq8/V6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 40
    .line 41
    .line 42
    return v0

    .line 43
    :cond_1
    const/16 v1, 0xfa

    .line 44
    .line 45
    if-ne v1, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :cond_2
    const/16 v1, 0x5f

    .line 54
    .line 55
    if-ne v1, p1, :cond_3

    .line 56
    .line 57
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 58
    .line 59
    invoke-virtual {p0, p2}, Lq8/V6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 60
    .line 61
    .line 62
    return v0

    .line 63
    :cond_3
    const/4 p0, 0x0

    .line 64
    return p0
.end method

.method public final l()V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/V6;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/V6;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v11, v1, Lq8/U6;->d0:I

    .line 12
    .line 13
    iget-object v0, v1, Lq8/U6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x31

    .line 16
    .line 17
    and-long v8, v2, v6

    .line 18
    .line 19
    cmp-long v8, v8, v4

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const-wide/16 v12, 0x21

    .line 23
    .line 24
    const/4 v10, 0x0

    .line 25
    if-eqz v8, :cond_b

    .line 26
    .line 27
    and-long v14, v2, v12

    .line 28
    .line 29
    cmp-long v8, v14, v4

    .line 30
    .line 31
    const/16 v14, 0x8

    .line 32
    .line 33
    if-eqz v8, :cond_5

    .line 34
    .line 35
    sget v15, Lq8/I8;->b:I

    .line 36
    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v15

    .line 43
    if-nez v15, :cond_0

    .line 44
    .line 45
    move v15, v14

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v15, v9

    .line 48
    :goto_0
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isDividerVisible()Z

    .line 51
    .line 52
    .line 53
    move-result v16

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    move/from16 v16, v9

    .line 56
    .line 57
    :goto_1
    if-eqz v8, :cond_3

    .line 58
    .line 59
    if-eqz v16, :cond_2

    .line 60
    .line 61
    const-wide/16 v17, 0x80

    .line 62
    .line 63
    :goto_2
    or-long v2, v2, v17

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_2
    const-wide/16 v17, 0x40

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_3
    if-eqz v16, :cond_4

    .line 70
    .line 71
    move v8, v9

    .line 72
    goto :goto_4

    .line 73
    :cond_4
    move v8, v14

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move v8, v9

    .line 76
    move v15, v8

    .line 77
    :goto_4
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v10

    .line 83
    :cond_6
    iget-object v0, v1, Lq8/U6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    move-wide/from16 v16, v4

    .line 90
    .line 91
    const v4, 0x7f14024d

    .line 92
    .line 93
    .line 94
    filled-new-array {v10}, [Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v0, v4, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    if-nez v10, :cond_7

    .line 103
    .line 104
    const/4 v4, 0x1

    .line 105
    goto :goto_5

    .line 106
    :cond_7
    move v4, v9

    .line 107
    :goto_5
    and-long v18, v2, v6

    .line 108
    .line 109
    cmp-long v5, v18, v16

    .line 110
    .line 111
    if-eqz v5, :cond_9

    .line 112
    .line 113
    if-eqz v4, :cond_8

    .line 114
    .line 115
    const-wide/16 v18, 0x200

    .line 116
    .line 117
    :goto_6
    or-long v2, v2, v18

    .line 118
    .line 119
    goto :goto_7

    .line 120
    :cond_8
    const-wide/16 v18, 0x100

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_9
    :goto_7
    if-eqz v4, :cond_a

    .line 124
    .line 125
    move v9, v14

    .line 126
    :cond_a
    move-object v4, v10

    .line 127
    move-object v10, v0

    .line 128
    move v0, v9

    .line 129
    move v9, v8

    .line 130
    goto :goto_8

    .line 131
    :cond_b
    move-wide/from16 v16, v4

    .line 132
    .line 133
    move v0, v9

    .line 134
    move v15, v0

    .line 135
    move-object v4, v10

    .line 136
    :goto_8
    and-long/2addr v12, v2

    .line 137
    cmp-long v5, v12, v16

    .line 138
    .line 139
    if-eqz v5, :cond_c

    .line 140
    .line 141
    iget-object v5, v1, Lq8/U6;->X:Landroid/view/View;

    .line 142
    .line 143
    invoke-virtual {v5, v9}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    iget-object v5, v1, Lq8/U6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 147
    .line 148
    invoke-virtual {v5, v15}, Landroid/view/View;->setVisibility(I)V

    .line 149
    .line 150
    .line 151
    :cond_c
    const-wide/16 v8, 0x20

    .line 152
    .line 153
    and-long/2addr v8, v2

    .line 154
    cmp-long v5, v8, v16

    .line 155
    .line 156
    if-eqz v5, :cond_d

    .line 157
    .line 158
    iget-object v5, v1, Lq8/U6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 159
    .line 160
    iget-object v8, v1, Lq8/V6;->f0:LU8/b;

    .line 161
    .line 162
    invoke-virtual {v5, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 163
    .line 164
    .line 165
    :cond_d
    and-long v5, v2, v6

    .line 166
    .line 167
    cmp-long v5, v5, v16

    .line 168
    .line 169
    if-eqz v5, :cond_f

    .line 170
    .line 171
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 172
    .line 173
    const/4 v6, 0x4

    .line 174
    if-lt v5, v6, :cond_e

    .line 175
    .line 176
    iget-object v5, v1, Lq8/U6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 177
    .line 178
    invoke-virtual {v5, v10}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    :cond_e
    iget-object v5, v1, Lq8/U6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 182
    .line 183
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 184
    .line 185
    .line 186
    iget-object v4, v1, Lq8/V6;->e0:Landroid/widget/LinearLayout;

    .line 187
    .line 188
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 189
    .line 190
    .line 191
    :cond_f
    const-wide/16 v4, 0x22

    .line 192
    .line 193
    and-long/2addr v2, v4

    .line 194
    cmp-long v0, v2, v16

    .line 195
    .line 196
    if-eqz v0, :cond_10

    .line 197
    .line 198
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 199
    .line 200
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    iget-object v7, v1, Lq8/U6;->a0:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    const v2, 0x7f07013a

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 214
    .line 215
    .line 216
    move-result v8

    .line 217
    iget-object v0, v1, Lq8/U6;->a0:Landroid/widget/LinearLayout;

    .line 218
    .line 219
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 224
    .line 225
    .line 226
    move-result v9

    .line 227
    const/4 v10, 0x0

    .line 228
    invoke-interface/range {v6 .. v11}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 229
    .line 230
    .line 231
    :cond_10
    return-void

    .line 232
    :catchall_0
    move-exception v0

    .line 233
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 234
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
    iput-object p1, p0, Lq8/U6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/V6;->g0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/V6;->g0:J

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

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/U6;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/V6;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/V6;->g0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/V6;->g0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/V6;->g0:J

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

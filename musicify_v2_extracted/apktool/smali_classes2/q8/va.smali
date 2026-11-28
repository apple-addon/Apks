.class public final Lq8/va;
.super Lq8/ua;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final j0:LU8/b;

.field public k0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    aget-object v0, v0, v2

    .line 21
    .line 22
    move-object v8, v0

    .line 23
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lq8/ua;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v3, Lq8/va;->k0:J

    .line 34
    .line 35
    iget-object p0, v3, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, v3, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, v3, Lq8/ua;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const p0, 0x7f0a02dc

    .line 51
    .line 52
    .line 53
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, LU8/b;

    .line 57
    .line 58
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 59
    .line 60
    .line 61
    iput-object p0, v3, Lq8/va;->j0:LU8/b;

    .line 62
    .line 63
    invoke-virtual {v3}, Lq8/va;->x()V

    .line 64
    .line 65
    .line 66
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
    iget-object p0, p0, Lq8/ua;->i0:Landroid/view/View$OnClickListener;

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
    const/16 v1, 0xcf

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
    iput-boolean p1, p0, Lq8/ua;->c0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0xb5

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Float;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/ua;->d0:Ljava/lang/Float;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0x26

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Integer;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/ua;->h0:Ljava/lang/Integer;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0x1a8

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/ua;->b0:Ljava/lang/String;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x8

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0x1be

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/Float;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/ua;->e0:Ljava/lang/Float;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x10

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0x1a

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/Integer;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/ua;->g0:Ljava/lang/Integer;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x20

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0x138

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/ua;->i0:Landroid/view/View$OnClickListener;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x40

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/va;->k0:J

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
    check-cast p2, Landroid/text/SpannableString;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/ua;->a0:Landroid/text/SpannableString;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x80

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/16 v1, 0xd3

    .line 223
    .line 224
    if-ne v1, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Ljava/lang/Boolean;

    .line 227
    .line 228
    iput-object p2, p0, Lq8/ua;->f0:Ljava/lang/Boolean;

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_10
    iget-wide p1, p0, Lq8/va;->k0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x100

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/va;->k0:J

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
    const/4 p0, 0x0

    .line 250
    return p0
.end method

.method public final l()V
    .locals 45

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/va;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/va;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v6, v1, Lq8/ua;->c0:Z

    .line 12
    .line 13
    iget-object v7, v1, Lq8/ua;->d0:Ljava/lang/Float;

    .line 14
    .line 15
    iget-object v8, v1, Lq8/ua;->h0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/ua;->b0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v10, v1, Lq8/ua;->e0:Ljava/lang/Float;

    .line 20
    .line 21
    iget-object v14, v1, Lq8/ua;->g0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/ua;->i0:Landroid/view/View$OnClickListener;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/ua;->a0:Landroid/text/SpannableString;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/ua;->f0:Ljava/lang/Boolean;

    .line 28
    .line 29
    const-wide/16 v15, 0x201

    .line 30
    .line 31
    and-long v17, v2, v15

    .line 32
    .line 33
    cmp-long v17, v17, v4

    .line 34
    .line 35
    const/16 v18, 0x0

    .line 36
    .line 37
    if-eqz v17, :cond_3

    .line 38
    .line 39
    if-eqz v17, :cond_1

    .line 40
    .line 41
    if-eqz v6, :cond_0

    .line 42
    .line 43
    const-wide/32 v19, 0x8000

    .line 44
    .line 45
    .line 46
    :goto_0
    or-long v2, v2, v19

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_0
    const-wide/16 v19, 0x4000

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 53
    .line 54
    iget-object v6, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 55
    .line 56
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    const/16 v17, 0x1

    .line 61
    .line 62
    const v0, 0x7f070204

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    goto :goto_2

    .line 70
    :cond_2
    const/16 v17, 0x1

    .line 71
    .line 72
    iget-object v0, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    const v6, 0x7f07050a

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    goto :goto_2

    .line 86
    :cond_3
    const/16 v17, 0x1

    .line 87
    .line 88
    move/from16 v0, v18

    .line 89
    .line 90
    :goto_2
    const-wide/16 v19, 0x202

    .line 91
    .line 92
    and-long v21, v2, v19

    .line 93
    .line 94
    cmp-long v6, v21, v4

    .line 95
    .line 96
    move-wide/from16 v21, v4

    .line 97
    .line 98
    if-eqz v6, :cond_6

    .line 99
    .line 100
    if-nez v7, :cond_4

    .line 101
    .line 102
    move/from16 v5, v17

    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_4
    const/4 v5, 0x0

    .line 106
    :goto_3
    if-eqz v6, :cond_7

    .line 107
    .line 108
    if-eqz v5, :cond_5

    .line 109
    .line 110
    const-wide/32 v23, 0x80000

    .line 111
    .line 112
    .line 113
    :goto_4
    or-long v2, v2, v23

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_5
    const-wide/32 v23, 0x40000

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_6
    const/4 v5, 0x0

    .line 121
    :cond_7
    :goto_5
    const-wide/16 v23, 0x204

    .line 122
    .line 123
    and-long v25, v2, v23

    .line 124
    .line 125
    cmp-long v6, v25, v21

    .line 126
    .line 127
    if-eqz v6, :cond_a

    .line 128
    .line 129
    if-nez v8, :cond_8

    .line 130
    .line 131
    move/from16 v25, v17

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_8
    const/16 v25, 0x0

    .line 135
    .line 136
    :goto_6
    if-eqz v6, :cond_b

    .line 137
    .line 138
    if-eqz v25, :cond_9

    .line 139
    .line 140
    const-wide/16 v26, 0x2000

    .line 141
    .line 142
    :goto_7
    or-long v2, v2, v26

    .line 143
    .line 144
    goto :goto_8

    .line 145
    :cond_9
    const-wide/16 v26, 0x1000

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_a
    const/16 v25, 0x0

    .line 149
    .line 150
    :cond_b
    :goto_8
    const-wide/16 v26, 0x208

    .line 151
    .line 152
    and-long v28, v2, v26

    .line 153
    .line 154
    cmp-long v6, v28, v21

    .line 155
    .line 156
    const/16 v28, 0x0

    .line 157
    .line 158
    if-eqz v6, :cond_f

    .line 159
    .line 160
    move-wide/from16 v29, v15

    .line 161
    .line 162
    iget-object v15, v1, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 163
    .line 164
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v15

    .line 168
    const v4, 0x7f14024c

    .line 169
    .line 170
    .line 171
    move-wide/from16 v31, v2

    .line 172
    .line 173
    filled-new-array {v9}, [Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v15, v4, v2}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    if-eqz v6, :cond_d

    .line 186
    .line 187
    if-eqz v3, :cond_c

    .line 188
    .line 189
    const-wide/16 v15, 0x800

    .line 190
    .line 191
    :goto_9
    or-long v15, v31, v15

    .line 192
    .line 193
    goto :goto_a

    .line 194
    :cond_c
    const-wide/16 v15, 0x400

    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_d
    move-wide/from16 v15, v31

    .line 198
    .line 199
    :goto_a
    if-eqz v3, :cond_e

    .line 200
    .line 201
    const/16 v3, 0x8

    .line 202
    .line 203
    goto :goto_b

    .line 204
    :cond_e
    const/4 v3, 0x0

    .line 205
    :goto_b
    move-object v4, v2

    .line 206
    move v6, v3

    .line 207
    move-wide v2, v15

    .line 208
    goto :goto_c

    .line 209
    :cond_f
    move-wide/from16 v31, v2

    .line 210
    .line 211
    move-wide/from16 v29, v15

    .line 212
    .line 213
    move-object/from16 v4, v28

    .line 214
    .line 215
    const/4 v6, 0x0

    .line 216
    :goto_c
    const-wide/16 v15, 0x210

    .line 217
    .line 218
    and-long v31, v2, v15

    .line 219
    .line 220
    cmp-long v31, v31, v21

    .line 221
    .line 222
    if-eqz v31, :cond_10

    .line 223
    .line 224
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 225
    .line 226
    .line 227
    move-result v10

    .line 228
    goto :goto_d

    .line 229
    :cond_10
    move/from16 v10, v18

    .line 230
    .line 231
    :goto_d
    const-wide/16 v31, 0x3a0

    .line 232
    .line 233
    and-long v33, v2, v31

    .line 234
    .line 235
    cmp-long v33, v33, v21

    .line 236
    .line 237
    const-wide/16 v34, 0x280

    .line 238
    .line 239
    const-wide/16 v36, 0x320

    .line 240
    .line 241
    if-eqz v33, :cond_16

    .line 242
    .line 243
    and-long v38, v2, v36

    .line 244
    .line 245
    cmp-long v33, v38, v21

    .line 246
    .line 247
    if-eqz v33, :cond_13

    .line 248
    .line 249
    if-eqz v14, :cond_11

    .line 250
    .line 251
    move/from16 v38, v17

    .line 252
    .line 253
    goto :goto_e

    .line 254
    :cond_11
    const/16 v38, 0x0

    .line 255
    .line 256
    :goto_e
    if-eqz v33, :cond_14

    .line 257
    .line 258
    if-eqz v38, :cond_12

    .line 259
    .line 260
    const-wide/32 v39, 0x200000

    .line 261
    .line 262
    .line 263
    :goto_f
    or-long v2, v2, v39

    .line 264
    .line 265
    goto :goto_10

    .line 266
    :cond_12
    const-wide/32 v39, 0x100000

    .line 267
    .line 268
    .line 269
    goto :goto_f

    .line 270
    :cond_13
    const/16 v38, 0x0

    .line 271
    .line 272
    :cond_14
    :goto_10
    and-long v39, v2, v34

    .line 273
    .line 274
    cmp-long v33, v39, v21

    .line 275
    .line 276
    if-eqz v33, :cond_15

    .line 277
    .line 278
    move-wide/from16 v39, v15

    .line 279
    .line 280
    iget-object v15, v1, Lq8/ua;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 281
    .line 282
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 283
    .line 284
    .line 285
    move-result-object v15

    .line 286
    move-wide/from16 v41, v2

    .line 287
    .line 288
    const v2, 0x7f14024d

    .line 289
    .line 290
    .line 291
    filled-new-array {v12}, [Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    invoke-virtual {v15, v2, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v2

    .line 299
    move-object v15, v2

    .line 300
    move-wide/from16 v2, v41

    .line 301
    .line 302
    goto :goto_11

    .line 303
    :cond_15
    move-wide/from16 v41, v2

    .line 304
    .line 305
    move-wide/from16 v39, v15

    .line 306
    .line 307
    move-object/from16 v15, v28

    .line 308
    .line 309
    goto :goto_11

    .line 310
    :cond_16
    move-wide/from16 v39, v15

    .line 311
    .line 312
    move-object/from16 v15, v28

    .line 313
    .line 314
    const/16 v38, 0x0

    .line 315
    .line 316
    :goto_11
    const-wide/16 v41, 0x240

    .line 317
    .line 318
    and-long v43, v2, v41

    .line 319
    .line 320
    cmp-long v16, v43, v21

    .line 321
    .line 322
    if-eqz v16, :cond_1a

    .line 323
    .line 324
    if-nez v11, :cond_17

    .line 325
    .line 326
    move/from16 v11, v17

    .line 327
    .line 328
    goto :goto_12

    .line 329
    :cond_17
    const/4 v11, 0x0

    .line 330
    :goto_12
    if-eqz v16, :cond_19

    .line 331
    .line 332
    if-eqz v11, :cond_18

    .line 333
    .line 334
    const-wide/32 v43, 0x20000

    .line 335
    .line 336
    .line 337
    :goto_13
    or-long v2, v2, v43

    .line 338
    .line 339
    goto :goto_14

    .line 340
    :cond_18
    const-wide/32 v43, 0x10000

    .line 341
    .line 342
    .line 343
    goto :goto_13

    .line 344
    :cond_19
    :goto_14
    if-eqz v11, :cond_1a

    .line 345
    .line 346
    const/4 v11, 0x2

    .line 347
    goto :goto_15

    .line 348
    :cond_1a
    const/4 v11, 0x0

    .line 349
    :goto_15
    and-long v23, v2, v23

    .line 350
    .line 351
    cmp-long v16, v23, v21

    .line 352
    .line 353
    if-eqz v16, :cond_1c

    .line 354
    .line 355
    if-eqz v25, :cond_1b

    .line 356
    .line 357
    iget-object v8, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 358
    .line 359
    move-wide/from16 v23, v2

    .line 360
    .line 361
    const v2, 0x106000d

    .line 362
    .line 363
    .line 364
    invoke-static {v8, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 365
    .line 366
    .line 367
    move-result v2

    .line 368
    goto :goto_16

    .line 369
    :cond_1b
    move-wide/from16 v23, v2

    .line 370
    .line 371
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    goto :goto_16

    .line 376
    :cond_1c
    move-wide/from16 v23, v2

    .line 377
    .line 378
    const/4 v2, 0x0

    .line 379
    :goto_16
    and-long v19, v23, v19

    .line 380
    .line 381
    cmp-long v3, v19, v21

    .line 382
    .line 383
    if-eqz v3, :cond_1e

    .line 384
    .line 385
    if-eqz v5, :cond_1d

    .line 386
    .line 387
    iget-object v5, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 388
    .line 389
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 390
    .line 391
    .line 392
    move-result-object v5

    .line 393
    const v7, 0x7f07013a

    .line 394
    .line 395
    .line 396
    invoke-virtual {v5, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 397
    .line 398
    .line 399
    move-result v5

    .line 400
    :goto_17
    move/from16 v18, v5

    .line 401
    .line 402
    goto :goto_18

    .line 403
    :cond_1d
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    .line 404
    .line 405
    .line 406
    move-result v5

    .line 407
    goto :goto_17

    .line 408
    :cond_1e
    :goto_18
    move/from16 v5, v18

    .line 409
    .line 410
    and-long v7, v23, v36

    .line 411
    .line 412
    cmp-long v7, v7, v21

    .line 413
    .line 414
    if-eqz v7, :cond_1f

    .line 415
    .line 416
    if-eqz v38, :cond_1f

    .line 417
    .line 418
    move-object/from16 v28, v13

    .line 419
    .line 420
    :cond_1f
    move-object/from16 v8, v28

    .line 421
    .line 422
    if-eqz v16, :cond_20

    .line 423
    .line 424
    move/from16 v16, v3

    .line 425
    .line 426
    iget-object v3, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 427
    .line 428
    move/from16 v18, v7

    .line 429
    .line 430
    new-instance v7, Landroid/graphics/drawable/ColorDrawable;

    .line 431
    .line 432
    invoke-direct {v7, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v3, v7}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 436
    .line 437
    .line 438
    goto :goto_19

    .line 439
    :cond_20
    move/from16 v16, v3

    .line 440
    .line 441
    move/from16 v18, v7

    .line 442
    .line 443
    :goto_19
    and-long v2, v23, v41

    .line 444
    .line 445
    cmp-long v2, v2, v21

    .line 446
    .line 447
    if-eqz v2, :cond_21

    .line 448
    .line 449
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 450
    .line 451
    const/16 v3, 0x10

    .line 452
    .line 453
    if-lt v2, v3, :cond_21

    .line 454
    .line 455
    iget-object v2, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 456
    .line 457
    invoke-virtual {v2, v11}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 458
    .line 459
    .line 460
    :cond_21
    and-long v2, v23, v39

    .line 461
    .line 462
    cmp-long v2, v2, v21

    .line 463
    .line 464
    if-eqz v2, :cond_22

    .line 465
    .line 466
    iget-object v2, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 467
    .line 468
    invoke-static {v2, v10}, LI2/f;->f(Landroid/view/View;F)V

    .line 469
    .line 470
    .line 471
    :cond_22
    if-eqz v16, :cond_23

    .line 472
    .line 473
    iget-object v2, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 474
    .line 475
    invoke-static {v2, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 476
    .line 477
    .line 478
    iget-object v2, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 479
    .line 480
    invoke-static {v2, v5}, LI2/f;->d(Landroid/view/View;F)V

    .line 481
    .line 482
    .line 483
    :cond_23
    and-long v2, v23, v29

    .line 484
    .line 485
    cmp-long v2, v2, v21

    .line 486
    .line 487
    if-eqz v2, :cond_24

    .line 488
    .line 489
    iget-object v2, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 490
    .line 491
    invoke-static {v2, v0}, LI2/f;->c(Landroid/view/View;F)V

    .line 492
    .line 493
    .line 494
    :cond_24
    const-wide/16 v2, 0x200

    .line 495
    .line 496
    and-long v2, v23, v2

    .line 497
    .line 498
    cmp-long v0, v2, v21

    .line 499
    .line 500
    if-eqz v0, :cond_25

    .line 501
    .line 502
    iget-object v0, v1, Lq8/ua;->X:Landroid/widget/LinearLayout;

    .line 503
    .line 504
    iget-object v2, v1, Lq8/va;->j0:LU8/b;

    .line 505
    .line 506
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 507
    .line 508
    .line 509
    :cond_25
    and-long v2, v23, v26

    .line 510
    .line 511
    cmp-long v0, v2, v21

    .line 512
    .line 513
    const/4 v2, 0x4

    .line 514
    if-eqz v0, :cond_27

    .line 515
    .line 516
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 517
    .line 518
    if-lt v0, v2, :cond_26

    .line 519
    .line 520
    iget-object v0, v1, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 521
    .line 522
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 523
    .line 524
    .line 525
    :cond_26
    iget-object v0, v1, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 526
    .line 527
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 528
    .line 529
    .line 530
    iget-object v0, v1, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 531
    .line 532
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 533
    .line 534
    .line 535
    :cond_27
    if-eqz v18, :cond_28

    .line 536
    .line 537
    iget-object v0, v1, Lq8/ua;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 538
    .line 539
    invoke-static {v0, v8, v14}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 540
    .line 541
    .line 542
    iget-object v0, v1, Lq8/ua;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 543
    .line 544
    invoke-static {v0, v8}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 545
    .line 546
    .line 547
    :cond_28
    and-long v3, v23, v34

    .line 548
    .line 549
    cmp-long v0, v3, v21

    .line 550
    .line 551
    if-eqz v0, :cond_29

    .line 552
    .line 553
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 554
    .line 555
    if-lt v0, v2, :cond_29

    .line 556
    .line 557
    iget-object v0, v1, Lq8/ua;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 558
    .line 559
    invoke-virtual {v0, v15}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 560
    .line 561
    .line 562
    :cond_29
    and-long v2, v23, v31

    .line 563
    .line 564
    cmp-long v0, v2, v21

    .line 565
    .line 566
    if-eqz v0, :cond_2e

    .line 567
    .line 568
    iget-object v0, v1, Lq8/ua;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 569
    .line 570
    sget-object v1, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 571
    .line 572
    const-string v1, "view"

    .line 573
    .line 574
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 575
    .line 576
    .line 577
    if-nez v12, :cond_2a

    .line 578
    .line 579
    goto :goto_1c

    .line 580
    :cond_2a
    invoke-virtual {v0, v12}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 581
    .line 582
    .line 583
    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    const-class v2, Landroid/text/style/ImageSpan;

    .line 588
    .line 589
    const/4 v3, 0x0

    .line 590
    invoke-interface {v12, v3, v1, v2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    check-cast v1, [Landroid/text/style/ImageSpan;

    .line 595
    .line 596
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 597
    .line 598
    .line 599
    array-length v2, v1

    .line 600
    if-nez v2, :cond_2b

    .line 601
    .line 602
    goto :goto_1c

    .line 603
    :cond_2b
    if-eqz v14, :cond_2c

    .line 604
    .line 605
    if-eqz v13, :cond_2c

    .line 606
    .line 607
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 608
    .line 609
    .line 610
    move-result-object v11

    .line 611
    const-string v2, "getContext(...)"

    .line 612
    .line 613
    invoke-static {v11, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 614
    .line 615
    .line 616
    new-instance v15, LK/y0;

    .line 617
    .line 618
    const/4 v2, 0x7

    .line 619
    invoke-direct {v15, v2}, LK/y0;-><init>(I)V

    .line 620
    .line 621
    .line 622
    move-object v12, v13

    .line 623
    const v13, 0x7f0603f2

    .line 624
    .line 625
    .line 626
    const/16 v16, 0x10

    .line 627
    .line 628
    invoke-static/range {v11 .. v16}, Lq8/T1;->e(Landroid/content/Context;Ljava/lang/Boolean;ILjava/lang/Integer;Loi/l;I)I

    .line 629
    .line 630
    .line 631
    move-result v2

    .line 632
    goto :goto_1a

    .line 633
    :cond_2c
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 634
    .line 635
    .line 636
    move-result-object v2

    .line 637
    const v4, 0x7f06010f

    .line 638
    .line 639
    .line 640
    invoke-virtual {v2, v4}, Landroid/content/Context;->getColor(I)I

    .line 641
    .line 642
    .line 643
    move-result v2

    .line 644
    :goto_1a
    array-length v4, v1

    .line 645
    :goto_1b
    if-ge v3, v4, :cond_2d

    .line 646
    .line 647
    aget-object v5, v1, v3

    .line 648
    .line 649
    invoke-virtual {v5}, Landroid/text/style/ImageSpan;->getDrawable()Landroid/graphics/drawable/Drawable;

    .line 650
    .line 651
    .line 652
    move-result-object v5

    .line 653
    invoke-virtual {v5, v2}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 654
    .line 655
    .line 656
    add-int/lit8 v3, v3, 0x1

    .line 657
    .line 658
    goto :goto_1b

    .line 659
    :cond_2d
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 660
    .line 661
    .line 662
    :cond_2e
    :goto_1c
    return-void

    .line 663
    :catchall_0
    move-exception v0

    .line 664
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 665
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/va;->k0:J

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
    iput-wide v0, p0, Lq8/va;->k0:J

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

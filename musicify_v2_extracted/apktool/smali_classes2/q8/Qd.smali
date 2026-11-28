.class public final Lq8/Qd;
.super Lq8/Pd;
.source "MusicApp"


# instance fields
.field public final f0:Lcom/apple/android/music/common/views/CustomTextView;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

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
    const/4 v2, 0x1

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Landroidx/appcompat/widget/SwitchCompat;

    .line 24
    .line 25
    move-object v3, p0

    .line 26
    move-object v4, p1

    .line 27
    move-object v5, p2

    .line 28
    invoke-direct/range {v3 .. v8}, Lq8/Pd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/appcompat/widget/SwitchCompat;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v3, Lq8/Qd;->g0:J

    .line 34
    .line 35
    const-class p0, Lq8/w0;

    .line 36
    .line 37
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x2

    .line 41
    aget-object p0, v0, p0

    .line 42
    .line 43
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    iput-object p0, v3, Lq8/Qd;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, v3, Lq8/Pd;->X:Landroid/widget/LinearLayout;

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, v3, Lq8/Pd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v3, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 61
    .line 62
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    const p0, 0x7f0a02dc

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v3}, Lq8/Qd;->x()V

    .line 72
    .line 73
    .line 74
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
    const/16 v1, 0xfd

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/Pd;->c0:Ljava/lang/Boolean;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Qd;->g0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Qd;->g0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x74

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/Pd;->a0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Qd;->g0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Qd;->g0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x73

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/Pd;->b0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/Qd;->g0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/Qd;->g0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0xb7

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/Float;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/Pd;->e0:Ljava/lang/Float;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/Qd;->g0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/Qd;->g0:J

    .line 98
    .line 99
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 104
    .line 105
    .line 106
    return v0

    .line 107
    :catchall_3
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 109
    throw p1

    .line 110
    :cond_3
    const/16 v1, 0x193

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/Boolean;

    .line 115
    .line 116
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 117
    .line 118
    .line 119
    move-result p1

    .line 120
    iput-boolean p1, p0, Lq8/Pd;->d0:Z

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/Qd;->g0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x10

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/Qd;->g0:J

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
    const/4 p0, 0x0

    .line 142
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
    iget-wide v2, v1, Lq8/Qd;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Qd;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Pd;->c0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Pd;->a0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Pd;->b0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Pd;->e0:Ljava/lang/Float;

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/Pd;->d0:Z

    .line 20
    .line 21
    const-wide/16 v10, 0x21

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x0

    .line 28
    if-eqz v12, :cond_0

    .line 29
    .line 30
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v13

    .line 36
    :goto_0
    const-wide/16 v14, 0x24

    .line 37
    .line 38
    and-long v16, v2, v14

    .line 39
    .line 40
    cmp-long v12, v16, v4

    .line 41
    .line 42
    const/16 v16, 0x1

    .line 43
    .line 44
    if-eqz v12, :cond_5

    .line 45
    .line 46
    if-eqz v7, :cond_1

    .line 47
    .line 48
    move/from16 v17, v16

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    move/from16 v17, v13

    .line 52
    .line 53
    :goto_1
    if-eqz v12, :cond_3

    .line 54
    .line 55
    if-eqz v17, :cond_2

    .line 56
    .line 57
    const-wide/16 v18, 0x200

    .line 58
    .line 59
    :goto_2
    or-long v2, v2, v18

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_2
    const-wide/16 v18, 0x100

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_3
    :goto_3
    if-eqz v17, :cond_4

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    const/16 v12, 0x8

    .line 69
    .line 70
    goto :goto_5

    .line 71
    :cond_5
    :goto_4
    move v12, v13

    .line 72
    :goto_5
    const-wide/16 v17, 0x28

    .line 73
    .line 74
    and-long v19, v2, v17

    .line 75
    .line 76
    cmp-long v19, v19, v4

    .line 77
    .line 78
    if-eqz v19, :cond_8

    .line 79
    .line 80
    if-nez v8, :cond_6

    .line 81
    .line 82
    move/from16 v13, v16

    .line 83
    .line 84
    :cond_6
    if-eqz v19, :cond_8

    .line 85
    .line 86
    if-eqz v13, :cond_7

    .line 87
    .line 88
    const-wide/16 v19, 0x80

    .line 89
    .line 90
    :goto_6
    or-long v2, v2, v19

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_7
    const-wide/16 v19, 0x40

    .line 94
    .line 95
    goto :goto_6

    .line 96
    :cond_8
    :goto_7
    const-wide/16 v19, 0x30

    .line 97
    .line 98
    and-long v21, v2, v19

    .line 99
    .line 100
    cmp-long v16, v21, v4

    .line 101
    .line 102
    const/16 v21, 0x0

    .line 103
    .line 104
    if-eqz v16, :cond_c

    .line 105
    .line 106
    if-eqz v16, :cond_a

    .line 107
    .line 108
    if-eqz v9, :cond_9

    .line 109
    .line 110
    const-wide/16 v22, 0x800

    .line 111
    .line 112
    :goto_8
    or-long v2, v2, v22

    .line 113
    .line 114
    goto :goto_9

    .line 115
    :cond_9
    const-wide/16 v22, 0x400

    .line 116
    .line 117
    goto :goto_8

    .line 118
    :cond_a
    :goto_9
    if-eqz v9, :cond_b

    .line 119
    .line 120
    goto :goto_a

    .line 121
    :cond_b
    iget-object v9, v1, Lq8/Pd;->X:Landroid/widget/LinearLayout;

    .line 122
    .line 123
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v9

    .line 127
    move-wide/from16 v22, v4

    .line 128
    .line 129
    const v4, 0x7f0700e6

    .line 130
    .line 131
    .line 132
    invoke-virtual {v9, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    goto :goto_b

    .line 137
    :cond_c
    :goto_a
    move-wide/from16 v22, v4

    .line 138
    .line 139
    move/from16 v4, v21

    .line 140
    .line 141
    :goto_b
    and-long v16, v2, v17

    .line 142
    .line 143
    cmp-long v5, v16, v22

    .line 144
    .line 145
    if-eqz v5, :cond_e

    .line 146
    .line 147
    if-eqz v13, :cond_d

    .line 148
    .line 149
    iget-object v8, v1, Lq8/Pd;->X:Landroid/widget/LinearLayout;

    .line 150
    .line 151
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v8

    .line 155
    const v9, 0x7f07013a

    .line 156
    .line 157
    .line 158
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getDimension(I)F

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    :goto_c
    move/from16 v21, v8

    .line 163
    .line 164
    goto :goto_d

    .line 165
    :cond_d
    invoke-virtual {v8}, Ljava/lang/Float;->floatValue()F

    .line 166
    .line 167
    .line 168
    move-result v8

    .line 169
    goto :goto_c

    .line 170
    :cond_e
    :goto_d
    move/from16 v26, v21

    .line 171
    .line 172
    and-long v8, v2, v14

    .line 173
    .line 174
    cmp-long v8, v8, v22

    .line 175
    .line 176
    if-eqz v8, :cond_f

    .line 177
    .line 178
    iget-object v8, v1, Lq8/Qd;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-static {v8, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 181
    .line 182
    .line 183
    iget-object v7, v1, Lq8/Qd;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 184
    .line 185
    invoke-virtual {v7, v12}, Landroid/view/View;->setVisibility(I)V

    .line 186
    .line 187
    .line 188
    :cond_f
    and-long v7, v2, v19

    .line 189
    .line 190
    cmp-long v7, v7, v22

    .line 191
    .line 192
    if-eqz v7, :cond_10

    .line 193
    .line 194
    iget-object v7, v1, Lq8/Pd;->X:Landroid/widget/LinearLayout;

    .line 195
    .line 196
    invoke-static {v7, v4}, LI2/f;->f(Landroid/view/View;F)V

    .line 197
    .line 198
    .line 199
    :cond_10
    if-eqz v5, :cond_11

    .line 200
    .line 201
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 202
    .line 203
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 204
    .line 205
    .line 206
    move-result-object v24

    .line 207
    iget-object v4, v1, Lq8/Pd;->X:Landroid/widget/LinearLayout;

    .line 208
    .line 209
    const/16 v28, 0x0

    .line 210
    .line 211
    const/16 v29, 0x0

    .line 212
    .line 213
    move/from16 v27, v26

    .line 214
    .line 215
    move-object/from16 v25, v4

    .line 216
    .line 217
    invoke-interface/range {v24 .. v29}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 218
    .line 219
    .line 220
    :cond_11
    const-wide/16 v4, 0x22

    .line 221
    .line 222
    and-long/2addr v4, v2

    .line 223
    cmp-long v4, v4, v22

    .line 224
    .line 225
    if-eqz v4, :cond_12

    .line 226
    .line 227
    iget-object v4, v1, Lq8/Pd;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 228
    .line 229
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 230
    .line 231
    .line 232
    :cond_12
    and-long/2addr v2, v10

    .line 233
    cmp-long v2, v2, v22

    .line 234
    .line 235
    if-eqz v2, :cond_13

    .line 236
    .line 237
    iget-object v1, v1, Lq8/Pd;->Z:Landroidx/appcompat/widget/SwitchCompat;

    .line 238
    .line 239
    invoke-static {v1, v0}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 240
    .line 241
    .line 242
    :cond_13
    return-void

    .line 243
    :catchall_0
    move-exception v0

    .line 244
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 245
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Qd;->g0:J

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
    iput-wide v0, p0, Lq8/Qd;->g0:J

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

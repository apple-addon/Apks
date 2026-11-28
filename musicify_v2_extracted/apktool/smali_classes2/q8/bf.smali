.class public final Lq8/bf;
.super Lq8/af;
.source "MusicApp"


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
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
    sput-object v0, Lq8/bf;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0a87

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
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
    const/16 v1, 0x12f

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/af;->j0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/bf;->m0:J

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
    const/16 v1, 0x1a

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/af;->g0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/bf;->m0:J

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
    const/16 v1, 0x194

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/af;->l0:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/bf;->m0:J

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
    const/16 v1, 0xbe

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/af;->f0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/bf;->m0:J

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
    const/16 v1, 0x1a8

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/af;->i0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/bf;->m0:J

    .line 125
    .line 126
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 127
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :catchall_4
    move-exception p1

    .line 135
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 136
    throw p1

    .line 137
    :cond_4
    const/16 v1, 0x83

    .line 138
    .line 139
    if-ne v1, p1, :cond_5

    .line 140
    .line 141
    check-cast p2, Ljava/lang/Integer;

    .line 142
    .line 143
    iput-object p2, p0, Lq8/af;->k0:Ljava/lang/Integer;

    .line 144
    .line 145
    monitor-enter p0

    .line 146
    :try_start_a
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 147
    .line 148
    const-wide/16 v2, 0x20

    .line 149
    .line 150
    or-long/2addr p1, v2

    .line 151
    iput-wide p1, p0, Lq8/bf;->m0:J

    .line 152
    .line 153
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 154
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 158
    .line 159
    .line 160
    return v0

    .line 161
    :catchall_5
    move-exception p1

    .line 162
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 163
    throw p1

    .line 164
    :cond_5
    const/16 v1, 0x1b9

    .line 165
    .line 166
    if-ne v1, p1, :cond_6

    .line 167
    .line 168
    check-cast p2, Ljava/lang/String;

    .line 169
    .line 170
    iput-object p2, p0, Lq8/af;->h0:Ljava/lang/String;

    .line 171
    .line 172
    monitor-enter p0

    .line 173
    :try_start_c
    iget-wide p1, p0, Lq8/bf;->m0:J

    .line 174
    .line 175
    const-wide/16 v2, 0x40

    .line 176
    .line 177
    or-long/2addr p1, v2

    .line 178
    iput-wide p1, p0, Lq8/bf;->m0:J

    .line 179
    .line 180
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 181
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 185
    .line 186
    .line 187
    return v0

    .line 188
    :catchall_6
    move-exception p1

    .line 189
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 190
    throw p1

    .line 191
    :cond_6
    const/4 p0, 0x0

    .line 192
    return p0
.end method

.method public final l()V
    .locals 50

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/bf;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/bf;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v6, v1, Lq8/af;->j0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v1, Lq8/af;->g0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v1, Lq8/af;->l0:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 16
    .line 17
    iget-object v11, v1, Lq8/af;->f0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/af;->i0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/af;->k0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget-object v12, v1, Lq8/af;->h0:Ljava/lang/String;

    .line 24
    .line 25
    const-wide/16 v13, 0xa5

    .line 26
    .line 27
    and-long v15, v2, v13

    .line 28
    .line 29
    cmp-long v15, v15, v4

    .line 30
    .line 31
    move-wide/from16 v20, v4

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const-wide/16 v16, 0x84

    .line 35
    .line 36
    if-eqz v15, :cond_4

    .line 37
    .line 38
    and-long v18, v2, v16

    .line 39
    .line 40
    cmp-long v5, v18, v20

    .line 41
    .line 42
    if-eqz v5, :cond_4

    .line 43
    .line 44
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    sget-object v15, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 51
    .line 52
    sget-object v15, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 53
    .line 54
    if-ne v8, v15, :cond_0

    .line 55
    .line 56
    const v18, 0x7f060432

    .line 57
    .line 58
    .line 59
    move-wide/from16 v48, v13

    .line 60
    .line 61
    move/from16 v13, v18

    .line 62
    .line 63
    move-wide/from16 v18, v48

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    move-wide/from16 v18, v13

    .line 67
    .line 68
    sget-object v13, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 69
    .line 70
    if-ne v8, v13, :cond_1

    .line 71
    .line 72
    const v13, 0x7f0603f2

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const v13, 0x7f060452

    .line 77
    .line 78
    .line 79
    :goto_0
    invoke-virtual {v5, v13}, Landroid/content/Context;->getColor(I)I

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-ne v8, v15, :cond_2

    .line 84
    .line 85
    const v13, 0x7f08049a

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    sget-object v13, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 90
    .line 91
    if-ne v8, v13, :cond_3

    .line 92
    .line 93
    const v13, 0x7f08049b

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const v13, 0x7f080499

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    move-wide/from16 v18, v13

    .line 102
    .line 103
    move v5, v4

    .line 104
    move v13, v5

    .line 105
    :goto_1
    const-wide/16 v14, 0xe8

    .line 106
    .line 107
    and-long/2addr v14, v2

    .line 108
    cmp-long v14, v14, v20

    .line 109
    .line 110
    const-wide/16 v22, 0x100

    .line 111
    .line 112
    const-wide/16 v24, 0xa8

    .line 113
    .line 114
    const-wide/16 v26, 0xc8

    .line 115
    .line 116
    if-eqz v14, :cond_8

    .line 117
    .line 118
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    and-long v28, v2, v24

    .line 123
    .line 124
    cmp-long v15, v28, v20

    .line 125
    .line 126
    if-eqz v15, :cond_6

    .line 127
    .line 128
    if-eqz v14, :cond_5

    .line 129
    .line 130
    const-wide/16 v28, 0x200

    .line 131
    .line 132
    or-long v2, v2, v28

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_5
    or-long v2, v2, v22

    .line 136
    .line 137
    :cond_6
    :goto_2
    and-long v28, v2, v26

    .line 138
    .line 139
    cmp-long v15, v28, v20

    .line 140
    .line 141
    if-eqz v15, :cond_9

    .line 142
    .line 143
    if-eqz v14, :cond_7

    .line 144
    .line 145
    const-wide/16 v28, 0x2000

    .line 146
    .line 147
    :goto_3
    or-long v2, v2, v28

    .line 148
    .line 149
    goto :goto_4

    .line 150
    :cond_7
    const-wide/16 v28, 0x1000

    .line 151
    .line 152
    goto :goto_3

    .line 153
    :cond_8
    move v14, v4

    .line 154
    :cond_9
    :goto_4
    const-wide/16 v28, 0x90

    .line 155
    .line 156
    and-long v30, v2, v28

    .line 157
    .line 158
    cmp-long v15, v30, v20

    .line 159
    .line 160
    if-eqz v15, :cond_b

    .line 161
    .line 162
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 163
    .line 164
    .line 165
    move-result v30

    .line 166
    if-eqz v15, :cond_c

    .line 167
    .line 168
    if-eqz v30, :cond_a

    .line 169
    .line 170
    const-wide/32 v31, 0x20000

    .line 171
    .line 172
    .line 173
    :goto_5
    or-long v2, v2, v31

    .line 174
    .line 175
    goto :goto_6

    .line 176
    :cond_a
    const-wide/32 v31, 0x10000

    .line 177
    .line 178
    .line 179
    goto :goto_5

    .line 180
    :cond_b
    move/from16 v30, v4

    .line 181
    .line 182
    :cond_c
    :goto_6
    const-wide/16 v31, 0xad

    .line 183
    .line 184
    and-long v31, v2, v31

    .line 185
    .line 186
    cmp-long v15, v31, v20

    .line 187
    .line 188
    const-wide/16 v31, 0xa4

    .line 189
    .line 190
    const/16 v34, 0x8

    .line 191
    .line 192
    const-wide/16 v35, 0xa0

    .line 193
    .line 194
    const/16 v37, 0x0

    .line 195
    .line 196
    if-eqz v15, :cond_1a

    .line 197
    .line 198
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 199
    .line 200
    .line 201
    move-result v10

    .line 202
    and-long v38, v2, v18

    .line 203
    .line 204
    cmp-long v15, v38, v20

    .line 205
    .line 206
    if-eqz v15, :cond_d

    .line 207
    .line 208
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 209
    .line 210
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 211
    .line 212
    .line 213
    move-result-object v15

    .line 214
    invoke-static {v15, v10, v8, v4, v6}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v15

    .line 218
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 219
    .line 220
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 221
    .line 222
    .line 223
    move-result-object v4

    .line 224
    const/4 v0, 0x1

    .line 225
    invoke-static {v4, v10, v8, v0, v6}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 230
    .line 231
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    move-wide/from16 v40, v2

    .line 236
    .line 237
    const/4 v2, -0x1

    .line 238
    invoke-static {v0, v10, v8, v2, v6}, Lq8/G0;->f(Landroid/content/Context;ILcom/apple/android/music/model/SocialProfileStatus;ILjava/lang/String;)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    goto :goto_7

    .line 243
    :cond_d
    move-wide/from16 v40, v2

    .line 244
    .line 245
    move-object/from16 v0, v37

    .line 246
    .line 247
    move-object v4, v0

    .line 248
    move-object v15, v4

    .line 249
    :goto_7
    and-long v2, v40, v35

    .line 250
    .line 251
    cmp-long v2, v2, v20

    .line 252
    .line 253
    const/16 v3, 0xd

    .line 254
    .line 255
    if-eqz v2, :cond_16

    .line 256
    .line 257
    const/16 v6, 0x25

    .line 258
    .line 259
    if-ne v10, v6, :cond_e

    .line 260
    .line 261
    const/4 v6, 0x1

    .line 262
    goto :goto_8

    .line 263
    :cond_e
    const/4 v6, 0x0

    .line 264
    :goto_8
    if-eq v10, v3, :cond_f

    .line 265
    .line 266
    const/16 v42, 0x1

    .line 267
    .line 268
    goto :goto_9

    .line 269
    :cond_f
    const/16 v42, 0x0

    .line 270
    .line 271
    :goto_9
    if-eqz v2, :cond_11

    .line 272
    .line 273
    if-eqz v6, :cond_10

    .line 274
    .line 275
    const-wide/32 v43, 0x800000

    .line 276
    .line 277
    .line 278
    :goto_a
    or-long v40, v40, v43

    .line 279
    .line 280
    goto :goto_b

    .line 281
    :cond_10
    const-wide/32 v43, 0x400000

    .line 282
    .line 283
    .line 284
    goto :goto_a

    .line 285
    :cond_11
    :goto_b
    and-long v43, v40, v35

    .line 286
    .line 287
    cmp-long v2, v43, v20

    .line 288
    .line 289
    if-eqz v2, :cond_13

    .line 290
    .line 291
    if-eqz v42, :cond_12

    .line 292
    .line 293
    const-wide/32 v43, 0x200000

    .line 294
    .line 295
    .line 296
    :goto_c
    or-long v40, v40, v43

    .line 297
    .line 298
    goto :goto_d

    .line 299
    :cond_12
    const-wide/32 v43, 0x100000

    .line 300
    .line 301
    .line 302
    goto :goto_c

    .line 303
    :cond_13
    :goto_d
    if-eqz v6, :cond_14

    .line 304
    .line 305
    move/from16 v2, v34

    .line 306
    .line 307
    goto :goto_e

    .line 308
    :cond_14
    const/4 v2, 0x0

    .line 309
    :goto_e
    if-eqz v42, :cond_15

    .line 310
    .line 311
    goto :goto_f

    .line 312
    :cond_15
    move/from16 v6, v34

    .line 313
    .line 314
    goto :goto_10

    .line 315
    :cond_16
    const/4 v2, 0x0

    .line 316
    :goto_f
    const/4 v6, 0x0

    .line 317
    :goto_10
    and-long v42, v40, v31

    .line 318
    .line 319
    cmp-long v42, v42, v20

    .line 320
    .line 321
    if-eqz v42, :cond_19

    .line 322
    .line 323
    sget-object v42, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 324
    .line 325
    if-eq v10, v3, :cond_18

    .line 326
    .line 327
    sget-object v3, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 328
    .line 329
    if-eq v8, v3, :cond_17

    .line 330
    .line 331
    sget-object v3, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 332
    .line 333
    if-ne v8, v3, :cond_18

    .line 334
    .line 335
    :cond_17
    const/4 v3, 0x1

    .line 336
    goto :goto_11

    .line 337
    :cond_18
    const/4 v3, 0x0

    .line 338
    :goto_11
    move-object v8, v4

    .line 339
    move v4, v2

    .line 340
    move-object v2, v15

    .line 341
    move v15, v10

    .line 342
    move v10, v6

    .line 343
    move v6, v3

    .line 344
    goto :goto_12

    .line 345
    :cond_19
    move-object v8, v4

    .line 346
    move v4, v2

    .line 347
    move-object v2, v15

    .line 348
    move v15, v10

    .line 349
    move v10, v6

    .line 350
    const/4 v6, 0x0

    .line 351
    goto :goto_12

    .line 352
    :cond_1a
    move-wide/from16 v40, v2

    .line 353
    .line 354
    move-object/from16 v0, v37

    .line 355
    .line 356
    move-object v2, v0

    .line 357
    move-object v8, v2

    .line 358
    const/4 v4, 0x0

    .line 359
    const/4 v6, 0x0

    .line 360
    const/4 v10, 0x0

    .line 361
    const/4 v15, 0x0

    .line 362
    :goto_12
    and-long v42, v40, v26

    .line 363
    .line 364
    cmp-long v3, v42, v20

    .line 365
    .line 366
    if-eqz v3, :cond_1c

    .line 367
    .line 368
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 369
    .line 370
    .line 371
    move-result v42

    .line 372
    const/16 v33, 0x1

    .line 373
    .line 374
    xor-int/lit8 v43, v42, 0x1

    .line 375
    .line 376
    if-eqz v3, :cond_1d

    .line 377
    .line 378
    if-nez v42, :cond_1b

    .line 379
    .line 380
    const-wide/16 v44, 0x800

    .line 381
    .line 382
    :goto_13
    or-long v40, v40, v44

    .line 383
    .line 384
    goto :goto_14

    .line 385
    :cond_1b
    const-wide/16 v44, 0x400

    .line 386
    .line 387
    goto :goto_13

    .line 388
    :cond_1c
    const/16 v33, 0x1

    .line 389
    .line 390
    const/16 v43, 0x0

    .line 391
    .line 392
    :cond_1d
    :goto_14
    and-long v22, v40, v22

    .line 393
    .line 394
    cmp-long v3, v22, v20

    .line 395
    .line 396
    if-eqz v3, :cond_1e

    .line 397
    .line 398
    const/16 v3, 0x25

    .line 399
    .line 400
    if-eq v15, v3, :cond_1e

    .line 401
    .line 402
    move/from16 v3, v33

    .line 403
    .line 404
    goto :goto_15

    .line 405
    :cond_1e
    const/4 v3, 0x0

    .line 406
    :goto_15
    and-long v22, v40, v26

    .line 407
    .line 408
    cmp-long v22, v22, v20

    .line 409
    .line 410
    if-eqz v22, :cond_24

    .line 411
    .line 412
    if-eqz v43, :cond_1f

    .line 413
    .line 414
    move/from16 v23, v14

    .line 415
    .line 416
    goto :goto_16

    .line 417
    :cond_1f
    const/16 v23, 0x0

    .line 418
    .line 419
    :goto_16
    if-eqz v14, :cond_20

    .line 420
    .line 421
    move-object/from16 v39, v12

    .line 422
    .line 423
    goto :goto_17

    .line 424
    :cond_20
    move-object/from16 v39, v37

    .line 425
    .line 426
    :goto_17
    if-eqz v22, :cond_22

    .line 427
    .line 428
    if-eqz v23, :cond_21

    .line 429
    .line 430
    const-wide/32 v42, 0x8000

    .line 431
    .line 432
    .line 433
    :goto_18
    or-long v40, v40, v42

    .line 434
    .line 435
    goto :goto_19

    .line 436
    :cond_21
    const-wide/16 v42, 0x4000

    .line 437
    .line 438
    goto :goto_18

    .line 439
    :cond_22
    :goto_19
    if-eqz v23, :cond_23

    .line 440
    .line 441
    const/16 v34, 0x0

    .line 442
    .line 443
    :cond_23
    move/from16 v46, v34

    .line 444
    .line 445
    move-object/from16 v47, v39

    .line 446
    .line 447
    goto :goto_1a

    .line 448
    :cond_24
    move-object/from16 v47, v37

    .line 449
    .line 450
    const/16 v46, 0x0

    .line 451
    .line 452
    :goto_1a
    and-long v22, v40, v28

    .line 453
    .line 454
    cmp-long v22, v22, v20

    .line 455
    .line 456
    if-eqz v22, :cond_26

    .line 457
    .line 458
    if-eqz v30, :cond_25

    .line 459
    .line 460
    const-string v9, ""

    .line 461
    .line 462
    :cond_25
    move-object/from16 v37, v9

    .line 463
    .line 464
    :cond_26
    and-long v22, v40, v24

    .line 465
    .line 466
    cmp-long v9, v22, v20

    .line 467
    .line 468
    if-eqz v9, :cond_2a

    .line 469
    .line 470
    if-eqz v14, :cond_27

    .line 471
    .line 472
    goto :goto_1b

    .line 473
    :cond_27
    move/from16 v33, v3

    .line 474
    .line 475
    :goto_1b
    if-eqz v9, :cond_29

    .line 476
    .line 477
    if-eqz v33, :cond_28

    .line 478
    .line 479
    const-wide/32 v22, 0x80000

    .line 480
    .line 481
    .line 482
    :goto_1c
    or-long v40, v40, v22

    .line 483
    .line 484
    goto :goto_1d

    .line 485
    :cond_28
    const-wide/32 v22, 0x40000

    .line 486
    .line 487
    .line 488
    goto :goto_1c

    .line 489
    :cond_29
    :goto_1d
    if-eqz v33, :cond_2a

    .line 490
    .line 491
    const/4 v3, 0x4

    .line 492
    goto :goto_1e

    .line 493
    :cond_2a
    const/4 v3, 0x0

    .line 494
    :goto_1e
    and-long v22, v40, v35

    .line 495
    .line 496
    cmp-long v9, v22, v20

    .line 497
    .line 498
    if-eqz v9, :cond_2b

    .line 499
    .line 500
    iget-object v9, v1, Lq8/af;->X:Landroid/widget/ImageView;

    .line 501
    .line 502
    invoke-virtual {v9, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 503
    .line 504
    .line 505
    iget-object v9, v1, Lq8/af;->c0:Landroid/widget/ImageView;

    .line 506
    .line 507
    invoke-virtual {v9, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 508
    .line 509
    .line 510
    :cond_2b
    and-long v9, v40, v16

    .line 511
    .line 512
    cmp-long v4, v9, v20

    .line 513
    .line 514
    if-eqz v4, :cond_2c

    .line 515
    .line 516
    iget-object v4, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 517
    .line 518
    invoke-virtual {v4, v13}, Lq/C;->setBackgroundResource(I)V

    .line 519
    .line 520
    .line 521
    iget-object v4, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 522
    .line 523
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 524
    .line 525
    .line 526
    :cond_2c
    and-long v4, v40, v31

    .line 527
    .line 528
    cmp-long v4, v4, v20

    .line 529
    .line 530
    if-eqz v4, :cond_2d

    .line 531
    .line 532
    iget-object v4, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 533
    .line 534
    invoke-static {v4, v6}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 535
    .line 536
    .line 537
    :cond_2d
    and-long v4, v40, v18

    .line 538
    .line 539
    cmp-long v4, v4, v20

    .line 540
    .line 541
    if-eqz v4, :cond_2e

    .line 542
    .line 543
    iget-object v4, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 544
    .line 545
    invoke-static {v4, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 546
    .line 547
    .line 548
    iget-object v2, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 549
    .line 550
    invoke-virtual {v2, v0}, Landroid/widget/ToggleButton;->setTextOff(Ljava/lang/CharSequence;)V

    .line 551
    .line 552
    .line 553
    iget-object v0, v1, Lq8/af;->Y:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 554
    .line 555
    invoke-virtual {v0, v8}, Landroid/widget/ToggleButton;->setTextOn(Ljava/lang/CharSequence;)V

    .line 556
    .line 557
    .line 558
    :cond_2e
    and-long v4, v40, v24

    .line 559
    .line 560
    cmp-long v0, v4, v20

    .line 561
    .line 562
    if-eqz v0, :cond_2f

    .line 563
    .line 564
    iget-object v0, v1, Lq8/af;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 565
    .line 566
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 567
    .line 568
    .line 569
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 570
    .line 571
    move-object v9, v0

    .line 572
    check-cast v9, Lq8/w0;

    .line 573
    .line 574
    iget-object v10, v1, Lq8/af;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 575
    .line 576
    move/from16 v18, v15

    .line 577
    .line 578
    sget-object v15, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 579
    .line 580
    sget-object v16, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 581
    .line 582
    const/4 v14, 0x0

    .line 583
    const/16 v17, 0x0

    .line 584
    .line 585
    move-object v0, v12

    .line 586
    const/4 v12, 0x0

    .line 587
    const/4 v13, 0x0

    .line 588
    const/16 v19, 0x0

    .line 589
    .line 590
    move-object/from16 v2, v37

    .line 591
    .line 592
    invoke-static/range {v9 .. v19}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 593
    .line 594
    .line 595
    goto :goto_1f

    .line 596
    :cond_2f
    move-object v0, v12

    .line 597
    move-object/from16 v2, v37

    .line 598
    .line 599
    :goto_1f
    const-wide/16 v3, 0x82

    .line 600
    .line 601
    and-long v3, v40, v3

    .line 602
    .line 603
    cmp-long v3, v3, v20

    .line 604
    .line 605
    if-eqz v3, :cond_30

    .line 606
    .line 607
    iget-object v3, v1, Lq8/af;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 608
    .line 609
    invoke-virtual {v3, v7}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 610
    .line 611
    .line 612
    :cond_30
    and-long v3, v40, v26

    .line 613
    .line 614
    cmp-long v3, v3, v20

    .line 615
    .line 616
    if-eqz v3, :cond_31

    .line 617
    .line 618
    iget-object v3, v1, Lq8/af;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 619
    .line 620
    move/from16 v4, v46

    .line 621
    .line 622
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 623
    .line 624
    .line 625
    iget-object v3, v1, Lq8/af;->a0:Lcom/apple/android/music/common/views/Monogram;

    .line 626
    .line 627
    move-object/from16 v4, v47

    .line 628
    .line 629
    invoke-virtual {v3, v4}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    :cond_31
    and-long v3, v40, v28

    .line 633
    .line 634
    cmp-long v3, v3, v20

    .line 635
    .line 636
    if-eqz v3, :cond_32

    .line 637
    .line 638
    iget-object v3, v1, Lq8/af;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 639
    .line 640
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 641
    .line 642
    .line 643
    :cond_32
    const-wide/16 v2, 0xc0

    .line 644
    .line 645
    and-long v2, v40, v2

    .line 646
    .line 647
    cmp-long v2, v2, v20

    .line 648
    .line 649
    if-eqz v2, :cond_33

    .line 650
    .line 651
    iget-object v1, v1, Lq8/af;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 652
    .line 653
    invoke-static {v1, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 654
    .line 655
    .line 656
    :cond_33
    return-void

    .line 657
    :catchall_0
    move-exception v0

    .line 658
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 659
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/bf;->m0:J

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
    iput-wide v0, p0, Lq8/bf;->m0:J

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

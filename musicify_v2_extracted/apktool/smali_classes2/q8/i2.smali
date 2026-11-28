.class public final Lq8/i2;
.super Lq8/b0;
.source "MusicApp"


# instance fields
.field public Z:J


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
    check-cast p3, Lcom/apple/android/music/model/ConnectPost;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/i2;->Z:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/i2;->Z:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/ConnectPost;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq8/b0;->Y:Ljava/lang/Object;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/i2;->Z:J

    .line 15
    .line 16
    const-wide/16 v2, 0x1

    .line 17
    .line 18
    or-long/2addr p1, v2

    .line 19
    iput-wide p1, p0, Lq8/i2;->Z:J

    .line 20
    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0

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
    return v0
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
    iget-wide v2, v1, Lq8/i2;->Z:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/i2;->Z:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/b0;->Y:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/ConnectPost;

    .line 14
    .line 15
    const-wide/16 v6, 0x3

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
    const/4 v10, 0x0

    .line 23
    if-eqz v8, :cond_a

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v11, v0, Lcom/apple/android/music/model/ConnectPost;->message:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/model/ConnectPost;->getDescription()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, v10

    .line 35
    move-object v11, v0

    .line 36
    :goto_0
    sget v12, Lq8/s2;->b:I

    .line 37
    .line 38
    sget-object v12, Lm8/c;->a:Ljava/util/regex/Pattern;

    .line 39
    .line 40
    invoke-virtual {v12, v11}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 41
    .line 42
    .line 43
    move-result-object v12

    .line 44
    new-instance v13, Landroid/text/SpannableStringBuilder;

    .line 45
    .line 46
    invoke-direct {v13}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    move v14, v9

    .line 50
    :goto_1
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->find()Z

    .line 51
    .line 52
    .line 53
    move-result v15

    .line 54
    move-wide/from16 v16, v4

    .line 55
    .line 56
    const/4 v4, 0x1

    .line 57
    if-eqz v15, :cond_5

    .line 58
    .line 59
    invoke-virtual {v12, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    if-eqz v5, :cond_1

    .line 64
    .line 65
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 66
    .line 67
    .line 68
    move-result v15

    .line 69
    if-nez v15, :cond_1

    .line 70
    .line 71
    const-string v15, ":"

    .line 72
    .line 73
    move-wide/from16 v18, v6

    .line 74
    .line 75
    const/4 v6, 0x3

    .line 76
    invoke-virtual {v5, v15, v6}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    array-length v7, v5

    .line 81
    if-ne v7, v6, :cond_2

    .line 82
    .line 83
    aget-object v6, v5, v9

    .line 84
    .line 85
    aget-object v6, v5, v4

    .line 86
    .line 87
    const/4 v6, 0x2

    .line 88
    aget-object v5, v5, v6

    .line 89
    .line 90
    if-eqz v5, :cond_2

    .line 91
    .line 92
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    if-nez v6, :cond_2

    .line 97
    .line 98
    const-string v6, "\""

    .line 99
    .line 100
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_3

    .line 105
    .line 106
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-eqz v6, :cond_3

    .line 111
    .line 112
    invoke-static {v4, v4, v5}, LJ3/F;->c(IILjava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v5

    .line 116
    goto :goto_2

    .line 117
    :cond_1
    move-wide/from16 v18, v6

    .line 118
    .line 119
    :cond_2
    move-object v5, v10

    .line 120
    :cond_3
    :goto_2
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->start()I

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    invoke-virtual {v11, v14, v4}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {v13, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v13}, Landroid/text/SpannableStringBuilder;->length()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-eqz v5, :cond_4

    .line 136
    .line 137
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    if-nez v6, :cond_4

    .line 142
    .line 143
    invoke-virtual {v13, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 144
    .line 145
    .line 146
    new-instance v6, Lm8/a;

    .line 147
    .line 148
    invoke-direct {v6}, Landroid/text/style/ClickableSpan;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 152
    .line 153
    .line 154
    move-result v7

    .line 155
    add-int/2addr v7, v4

    .line 156
    const/16 v14, 0x11

    .line 157
    .line 158
    invoke-virtual {v13, v6, v4, v7, v14}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 159
    .line 160
    .line 161
    new-instance v6, Lm8/b;

    .line 162
    .line 163
    const/high16 v7, -0x1000000

    .line 164
    .line 165
    invoke-direct {v6, v7}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    add-int/2addr v5, v4

    .line 173
    invoke-virtual {v13, v6, v4, v5, v14}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 174
    .line 175
    .line 176
    :cond_4
    invoke-virtual {v12}, Ljava/util/regex/Matcher;->end()I

    .line 177
    .line 178
    .line 179
    move-result v14

    .line 180
    move-wide/from16 v4, v16

    .line 181
    .line 182
    move-wide/from16 v6, v18

    .line 183
    .line 184
    goto/16 :goto_1

    .line 185
    .line 186
    :cond_5
    move-wide/from16 v18, v6

    .line 187
    .line 188
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    invoke-virtual {v11, v14, v5}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 193
    .line 194
    .line 195
    move-result-object v5

    .line 196
    invoke-virtual {v13, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 197
    .line 198
    .line 199
    if-eqz v0, :cond_6

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_6
    move v4, v9

    .line 203
    :goto_3
    if-eqz v8, :cond_8

    .line 204
    .line 205
    if-eqz v4, :cond_7

    .line 206
    .line 207
    const-wide/16 v5, 0x8

    .line 208
    .line 209
    :goto_4
    or-long/2addr v2, v5

    .line 210
    goto :goto_5

    .line 211
    :cond_7
    const-wide/16 v5, 0x4

    .line 212
    .line 213
    goto :goto_4

    .line 214
    :cond_8
    :goto_5
    if-eqz v4, :cond_9

    .line 215
    .line 216
    goto :goto_6

    .line 217
    :cond_9
    const/16 v9, 0x8

    .line 218
    .line 219
    :goto_6
    move-object v10, v13

    .line 220
    goto :goto_7

    .line 221
    :cond_a
    move-wide/from16 v16, v4

    .line 222
    .line 223
    move-wide/from16 v18, v6

    .line 224
    .line 225
    :goto_7
    and-long v2, v2, v18

    .line 226
    .line 227
    cmp-long v0, v2, v16

    .line 228
    .line 229
    if-eqz v0, :cond_b

    .line 230
    .line 231
    iget-object v0, v1, Lq8/b0;->X:Ljava/lang/Object;

    .line 232
    .line 233
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 234
    .line 235
    invoke-static {v0, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 236
    .line 237
    .line 238
    iget-object v0, v1, Lq8/b0;->X:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 241
    .line 242
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    :cond_b
    return-void

    .line 246
    :catchall_0
    move-exception v0

    .line 247
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 248
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/i2;->Z:J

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
    const-wide/16 v0, 0x2

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/i2;->Z:J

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

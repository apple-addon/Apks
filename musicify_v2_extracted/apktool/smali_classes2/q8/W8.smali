.class public final Lq8/W8;
.super Lq8/V8;
.source "MusicApp"


# static fields
.field public static final f0:Landroid/util/SparseIntArray;


# instance fields
.field public e0:J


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
    sput-object v0, Lq8/W8;->f0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0aff

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a094f

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0abb

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x6

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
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
    const/16 v1, 0x1a7

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/V8;->c0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/W8;->e0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/W8;->e0:J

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
    const/16 v1, 0x1b9

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/V8;->b0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/W8;->e0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/W8;->e0:J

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
    const/16 v1, 0xad

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    iput-boolean p1, p0, Lq8/V8;->d0:Z

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/W8;->e0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x4

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/W8;->e0:J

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
    const/4 p0, 0x0

    .line 88
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/W8;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/W8;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/V8;->c0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/V8;->b0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/V8;->d0:Z

    .line 16
    .line 17
    const-wide/16 v8, 0x9

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v10, :cond_3

    .line 27
    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v13

    .line 32
    if-eqz v10, :cond_1

    .line 33
    .line 34
    if-nez v13, :cond_0

    .line 35
    .line 36
    const-wide/16 v14, 0x200

    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v14

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v14, 0x100

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    if-nez v13, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    move v10, v11

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    :goto_2
    move v10, v12

    .line 49
    :goto_3
    const-wide/16 v13, 0xa

    .line 50
    .line 51
    and-long v15, v2, v13

    .line 52
    .line 53
    cmp-long v15, v15, v4

    .line 54
    .line 55
    const/16 v16, 0x0

    .line 56
    .line 57
    if-eqz v15, :cond_a

    .line 58
    .line 59
    if-nez v6, :cond_4

    .line 60
    .line 61
    const/16 v17, 0x1

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_4
    move/from16 v17, v12

    .line 65
    .line 66
    :goto_4
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 67
    .line 68
    .line 69
    move-result v18

    .line 70
    move-wide/from16 v19, v4

    .line 71
    .line 72
    iget-object v4, v1, Lq8/V8;->X:Landroid/widget/ImageView;

    .line 73
    .line 74
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    const v5, 0x7f140241

    .line 79
    .line 80
    .line 81
    move-wide/from16 v21, v8

    .line 82
    .line 83
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    if-eqz v15, :cond_6

    .line 92
    .line 93
    if-eqz v17, :cond_5

    .line 94
    .line 95
    const-wide/16 v8, 0x20

    .line 96
    .line 97
    :goto_5
    or-long/2addr v2, v8

    .line 98
    goto :goto_6

    .line 99
    :cond_5
    const-wide/16 v8, 0x10

    .line 100
    .line 101
    goto :goto_5

    .line 102
    :cond_6
    :goto_6
    and-long v8, v2, v13

    .line 103
    .line 104
    cmp-long v5, v8, v19

    .line 105
    .line 106
    if-eqz v5, :cond_8

    .line 107
    .line 108
    if-eqz v18, :cond_7

    .line 109
    .line 110
    const-wide/16 v8, 0x80

    .line 111
    .line 112
    :goto_7
    or-long/2addr v2, v8

    .line 113
    goto :goto_8

    .line 114
    :cond_7
    const-wide/16 v8, 0x40

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_8
    :goto_8
    if-eqz v18, :cond_9

    .line 118
    .line 119
    move v5, v11

    .line 120
    goto :goto_9

    .line 121
    :cond_9
    move v5, v12

    .line 122
    goto :goto_9

    .line 123
    :cond_a
    move-wide/from16 v19, v4

    .line 124
    .line 125
    move-wide/from16 v21, v8

    .line 126
    .line 127
    move v5, v12

    .line 128
    move/from16 v17, v5

    .line 129
    .line 130
    move-object/from16 v4, v16

    .line 131
    .line 132
    :goto_9
    const-wide/16 v8, 0xc

    .line 133
    .line 134
    and-long v23, v2, v8

    .line 135
    .line 136
    cmp-long v15, v23, v19

    .line 137
    .line 138
    if-eqz v15, :cond_e

    .line 139
    .line 140
    if-eqz v15, :cond_c

    .line 141
    .line 142
    if-eqz v7, :cond_b

    .line 143
    .line 144
    const-wide/16 v23, 0x800

    .line 145
    .line 146
    :goto_a
    or-long v2, v2, v23

    .line 147
    .line 148
    goto :goto_b

    .line 149
    :cond_b
    const-wide/16 v23, 0x400

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_c
    :goto_b
    if-eqz v7, :cond_d

    .line 153
    .line 154
    goto :goto_c

    .line 155
    :cond_d
    move v11, v12

    .line 156
    :goto_c
    move v12, v11

    .line 157
    :cond_e
    and-long/2addr v13, v2

    .line 158
    cmp-long v7, v13, v19

    .line 159
    .line 160
    if-eqz v7, :cond_10

    .line 161
    .line 162
    if-eqz v17, :cond_f

    .line 163
    .line 164
    const-string v6, ""

    .line 165
    .line 166
    :cond_f
    invoke-static {v6}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 167
    .line 168
    .line 169
    move-result-object v16

    .line 170
    :cond_10
    move-object/from16 v6, v16

    .line 171
    .line 172
    if-eqz v7, :cond_12

    .line 173
    .line 174
    sget v7, Landroidx/databinding/ViewDataBinding;->L:I

    .line 175
    .line 176
    const/4 v11, 0x4

    .line 177
    if-lt v7, v11, :cond_11

    .line 178
    .line 179
    iget-object v7, v1, Lq8/V8;->X:Landroid/widget/ImageView;

    .line 180
    .line 181
    invoke-virtual {v7, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 182
    .line 183
    .line 184
    :cond_11
    iget-object v4, v1, Lq8/V8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 185
    .line 186
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 187
    .line 188
    .line 189
    iget-object v4, v1, Lq8/V8;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 190
    .line 191
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 192
    .line 193
    .line 194
    :cond_12
    and-long v4, v2, v8

    .line 195
    .line 196
    cmp-long v4, v4, v19

    .line 197
    .line 198
    if-eqz v4, :cond_13

    .line 199
    .line 200
    iget-object v4, v1, Lq8/V8;->X:Landroid/widget/ImageView;

    .line 201
    .line 202
    invoke-virtual {v4, v12}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 203
    .line 204
    .line 205
    :cond_13
    and-long v2, v2, v21

    .line 206
    .line 207
    cmp-long v2, v2, v19

    .line 208
    .line 209
    if-eqz v2, :cond_14

    .line 210
    .line 211
    iget-object v2, v1, Lq8/V8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 212
    .line 213
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 214
    .line 215
    .line 216
    iget-object v0, v1, Lq8/V8;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 217
    .line 218
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 219
    .line 220
    .line 221
    :cond_14
    return-void

    .line 222
    :catchall_0
    move-exception v0

    .line 223
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 224
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/W8;->e0:J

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
    const-wide/16 v0, 0x8

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/W8;->e0:J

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

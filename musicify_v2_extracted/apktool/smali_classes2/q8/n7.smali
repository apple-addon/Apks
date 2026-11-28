.class public final Lq8/n7;
.super Lq8/o;
.source "MusicApp"


# static fields
.field public static final c0:Landroid/util/SparseIntArray;


# instance fields
.field public b0:J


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
    sput-object v0, Lq8/n7;->c0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a074b

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a072b

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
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
    iget-wide p2, p0, Lq8/n7;->b0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/n7;->b0:J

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/n7;->b0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x4

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/n7;->b0:J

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
    const/16 p3, 0xbf

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/n7;->b0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x8

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/n7;->b0:J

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
    const/16 p3, 0x1b9

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/n7;->b0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x10

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/n7;->b0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    const/16 p3, 0x1a7

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/n7;->b0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x20

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/n7;->b0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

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
    const/4 v0, 0x0

    .line 13
    const/16 v2, 0x5c

    .line 14
    .line 15
    if-ne v2, p1, :cond_1

    .line 16
    .line 17
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lq8/o;->a0:Ljava/io/Serializable;

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/n7;->b0:J

    .line 26
    .line 27
    const-wide/16 v3, 0x1

    .line 28
    .line 29
    or-long/2addr p1, v3

    .line 30
    iput-wide p1, p0, Lq8/n7;->b0:J

    .line 31
    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1

    .line 43
    :cond_1
    return v0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/n7;->b0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/n7;->b0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/o;->a0:Ljava/io/Serializable;

    .line 12
    .line 13
    move-object v9, v0

    .line 14
    check-cast v9, Lcom/apple/android/music/model/CollectionItemView;

    .line 15
    .line 16
    const-wide/16 v6, 0x7d

    .line 17
    .line 18
    and-long/2addr v6, v2

    .line 19
    cmp-long v0, v6, v4

    .line 20
    .line 21
    const-wide/16 v17, 0x41

    .line 22
    .line 23
    const-wide/16 v6, 0x4d

    .line 24
    .line 25
    const-wide/16 v19, 0x51

    .line 26
    .line 27
    const-wide/16 v10, 0x61

    .line 28
    .line 29
    const/4 v8, 0x0

    .line 30
    const/4 v12, 0x0

    .line 31
    const/4 v13, 0x0

    .line 32
    if-eqz v0, :cond_7

    .line 33
    .line 34
    and-long v14, v2, v10

    .line 35
    .line 36
    cmp-long v0, v14, v4

    .line 37
    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    if-eqz v9, :cond_0

    .line 41
    .line 42
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v14

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object v14, v12

    .line 48
    :goto_0
    if-nez v14, :cond_1

    .line 49
    .line 50
    const/4 v8, 0x1

    .line 51
    :cond_1
    if-eqz v0, :cond_4

    .line 52
    .line 53
    if-eqz v8, :cond_2

    .line 54
    .line 55
    const-wide/16 v15, 0x100

    .line 56
    .line 57
    :goto_1
    or-long/2addr v2, v15

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    const-wide/16 v15, 0x80

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object v14, v12

    .line 63
    :cond_4
    :goto_2
    and-long v15, v2, v19

    .line 64
    .line 65
    cmp-long v0, v15, v4

    .line 66
    .line 67
    if-eqz v0, :cond_5

    .line 68
    .line 69
    if-eqz v9, :cond_5

    .line 70
    .line 71
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    goto :goto_3

    .line 76
    :cond_5
    move-object v0, v12

    .line 77
    :goto_3
    and-long v15, v2, v6

    .line 78
    .line 79
    cmp-long v15, v15, v4

    .line 80
    .line 81
    if-eqz v15, :cond_6

    .line 82
    .line 83
    if-eqz v9, :cond_6

    .line 84
    .line 85
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v15

    .line 89
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v16

    .line 93
    goto :goto_4

    .line 94
    :cond_6
    move-object v15, v12

    .line 95
    move-object/from16 v16, v15

    .line 96
    .line 97
    :goto_4
    and-long v21, v2, v17

    .line 98
    .line 99
    cmp-long v21, v21, v4

    .line 100
    .line 101
    if-eqz v21, :cond_8

    .line 102
    .line 103
    if-eqz v9, :cond_8

    .line 104
    .line 105
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 106
    .line 107
    .line 108
    move-result v13

    .line 109
    goto :goto_5

    .line 110
    :cond_7
    move-object v0, v12

    .line 111
    move-object v14, v0

    .line 112
    move-object v15, v14

    .line 113
    move-object/from16 v16, v15

    .line 114
    .line 115
    :cond_8
    :goto_5
    and-long/2addr v10, v2

    .line 116
    cmp-long v21, v10, v4

    .line 117
    .line 118
    if-eqz v21, :cond_a

    .line 119
    .line 120
    if-eqz v8, :cond_9

    .line 121
    .line 122
    const-string v14, ""

    .line 123
    .line 124
    :cond_9
    invoke-static {v14}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 125
    .line 126
    .line 127
    move-result-object v12

    .line 128
    :cond_a
    and-long/2addr v6, v2

    .line 129
    cmp-long v6, v6, v4

    .line 130
    .line 131
    if-eqz v6, :cond_b

    .line 132
    .line 133
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 134
    .line 135
    check-cast v6, Lq8/w0;

    .line 136
    .line 137
    iget-object v7, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 140
    .line 141
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 142
    .line 143
    move v8, v13

    .line 144
    const/4 v13, 0x0

    .line 145
    const/4 v14, 0x0

    .line 146
    const/4 v10, 0x0

    .line 147
    move/from16 v22, v8

    .line 148
    .line 149
    move-object v8, v15

    .line 150
    const/4 v15, 0x0

    .line 151
    move-object/from16 v23, v12

    .line 152
    .line 153
    move-object/from16 v12, v16

    .line 154
    .line 155
    const/16 v16, 0x0

    .line 156
    .line 157
    move-wide/from16 v24, v4

    .line 158
    .line 159
    move/from16 v4, v22

    .line 160
    .line 161
    move-object/from16 v5, v23

    .line 162
    .line 163
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 164
    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_b
    move-wide/from16 v24, v4

    .line 168
    .line 169
    move-object v5, v12

    .line 170
    move v4, v13

    .line 171
    :goto_6
    and-long v6, v2, v17

    .line 172
    .line 173
    cmp-long v6, v6, v24

    .line 174
    .line 175
    if-eqz v6, :cond_c

    .line 176
    .line 177
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 178
    .line 179
    invoke-interface {v6}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 180
    .line 181
    .line 182
    move-result-object v6

    .line 183
    iget-object v7, v1, Lq8/o;->X:Ljava/lang/Object;

    .line 184
    .line 185
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 186
    .line 187
    invoke-interface {v6, v7, v4, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 188
    .line 189
    .line 190
    :cond_c
    and-long v2, v2, v19

    .line 191
    .line 192
    cmp-long v2, v2, v24

    .line 193
    .line 194
    if-eqz v2, :cond_d

    .line 195
    .line 196
    iget-object v2, v1, Lq8/o;->Y:Ljava/lang/Object;

    .line 197
    .line 198
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 201
    .line 202
    .line 203
    :cond_d
    if-eqz v21, :cond_e

    .line 204
    .line 205
    iget-object v0, v1, Lq8/o;->Z:Ljava/lang/Object;

    .line 206
    .line 207
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 208
    .line 209
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    :cond_e
    return-void

    .line 213
    :catchall_0
    move-exception v0

    .line 214
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 215
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/n7;->b0:J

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
    iput-wide v0, p0, Lq8/n7;->b0:J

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

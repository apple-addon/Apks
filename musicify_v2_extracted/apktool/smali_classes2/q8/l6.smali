.class public final Lq8/l6;
.super Lq8/I2;
.source "MusicApp"


# static fields
.field public static final e0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final c0:Lq8/m6;

.field public d0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/l6;->e0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "header_page_b_common"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x3

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d03ac

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/l6;->e0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/widget/LinearLayout;

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 26
    .line 27
    move-object v3, p0

    .line 28
    move-object v4, p1

    .line 29
    move-object v5, p2

    .line 30
    invoke-direct/range {v3 .. v8}, Lq8/I2;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;)V

    .line 31
    .line 32
    .line 33
    const-wide/16 p0, -0x1

    .line 34
    .line 35
    iput-wide p0, v3, Lq8/l6;->d0:J

    .line 36
    .line 37
    iget-object p0, v3, Lq8/I2;->Z:Landroid/view/View;

    .line 38
    .line 39
    check-cast p0, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, v3, Lq8/I2;->a0:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 47
    .line 48
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/I2;->X:Landroid/view/View;

    .line 52
    .line 53
    check-cast p0, Lcom/apple/android/music/common/CustomImageView;

    .line 54
    .line 55
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x3

    .line 59
    aget-object p0, v0, p0

    .line 60
    .line 61
    check-cast p0, Lq8/m6;

    .line 62
    .line 63
    iput-object p0, v3, Lq8/l6;->c0:Lq8/m6;

    .line 64
    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 68
    .line 69
    :cond_0
    const p0, 0x7f0a02dc

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Lq8/l6;->x()V

    .line 76
    .line 77
    .line 78
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_2

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/l6;->d0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/l6;->d0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    const/16 p1, 0xbe

    .line 25
    .line 26
    if-ne p2, p1, :cond_3

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/l6;->d0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x8

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/l6;->d0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    check-cast p3, Lcom/apple/android/music/model/Editor;

    .line 42
    .line 43
    if-nez p2, :cond_3

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/l6;->d0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/l6;->d0:J

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return v0

    .line 55
    :catchall_2
    move-exception p1

    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 57
    throw p1

    .line 58
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x5c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 12
    .line 13
    monitor-enter p0

    .line 14
    :try_start_0
    iget-wide p1, p0, Lq8/l6;->d0:J

    .line 15
    .line 16
    const-wide/16 v2, 0x2

    .line 17
    .line 18
    or-long/2addr p1, v2

    .line 19
    iput-wide p1, p0, Lq8/l6;->d0:J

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
    return v0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_0
    const/16 v1, 0x5f

    .line 33
    .line 34
    if-ne v1, p1, :cond_1

    .line 35
    .line 36
    check-cast p2, Lcom/apple/android/music/common/r;

    .line 37
    .line 38
    iput-object p2, p0, Lq8/I2;->b0:Ljava/lang/Object;

    .line 39
    .line 40
    monitor-enter p0

    .line 41
    :try_start_2
    iget-wide p1, p0, Lq8/l6;->d0:J

    .line 42
    .line 43
    const-wide/16 v2, 0x4

    .line 44
    .line 45
    or-long/2addr p1, v2

    .line 46
    iput-wide p1, p0, Lq8/l6;->d0:J

    .line 47
    .line 48
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 49
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 53
    .line 54
    .line 55
    return v0

    .line 56
    :catchall_1
    move-exception p1

    .line 57
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 58
    throw p1

    .line 59
    :cond_1
    const/4 p0, 0x0

    .line 60
    return p0
.end method

.method public final l()V
    .locals 40

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-wide v2, v1, Lq8/l6;->d0:J

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    iput-wide v4, v1, Lq8/l6;->d0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v6, v1, Lq8/I2;->Y:Ljava/io/Serializable;

    .line 13
    .line 14
    move-object v10, v6

    .line 15
    check-cast v10, Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object v6, v1, Lq8/I2;->b0:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v6, Lcom/apple/android/music/common/r;

    .line 20
    .line 21
    const-wide/16 v7, 0x1b

    .line 22
    .line 23
    and-long/2addr v7, v2

    .line 24
    cmp-long v7, v7, v4

    .line 25
    .line 26
    const/16 v11, 0xb

    .line 27
    .line 28
    const/16 v12, 0xc

    .line 29
    .line 30
    const-wide/16 v13, 0x12

    .line 31
    .line 32
    const-wide/16 v15, 0x200

    .line 33
    .line 34
    const/16 v17, 0x8

    .line 35
    .line 36
    const-wide/16 v18, 0x13

    .line 37
    .line 38
    const/16 v20, 0x0

    .line 39
    .line 40
    move-wide/from16 v21, v4

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz v7, :cond_b

    .line 44
    .line 45
    and-long v23, v2, v18

    .line 46
    .line 47
    cmp-long v5, v23, v21

    .line 48
    .line 49
    if-eqz v5, :cond_1

    .line 50
    .line 51
    instance-of v7, v10, Lcom/apple/android/music/model/Editor;

    .line 52
    .line 53
    xor-int/lit8 v23, v7, 0x1

    .line 54
    .line 55
    if-eqz v5, :cond_2

    .line 56
    .line 57
    if-nez v7, :cond_0

    .line 58
    .line 59
    const-wide/16 v24, 0x400

    .line 60
    .line 61
    or-long v2, v2, v24

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    or-long/2addr v2, v15

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move/from16 v23, v4

    .line 67
    .line 68
    :cond_2
    :goto_0
    and-long v24, v2, v13

    .line 69
    .line 70
    cmp-long v5, v24, v21

    .line 71
    .line 72
    if-eqz v5, :cond_9

    .line 73
    .line 74
    sget-object v7, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 75
    .line 76
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    const-wide/16 v24, 0x1a

    .line 81
    .line 82
    const/16 v8, 0xa

    .line 83
    .line 84
    if-eq v7, v8, :cond_3

    .line 85
    .line 86
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    if-eq v7, v12, :cond_3

    .line 91
    .line 92
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    const/4 v8, 0x6

    .line 97
    if-eq v7, v8, :cond_3

    .line 98
    .line 99
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-eq v7, v11, :cond_3

    .line 104
    .line 105
    move v7, v0

    .line 106
    goto :goto_1

    .line 107
    :cond_3
    move v7, v4

    .line 108
    :goto_1
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    if-nez v8, :cond_4

    .line 113
    .line 114
    move/from16 v8, v17

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_4
    move v8, v4

    .line 118
    :goto_2
    const-string v9, "bannerUber"

    .line 119
    .line 120
    move-wide/from16 v26, v13

    .line 121
    .line 122
    const-string v13, "subscriptionCover"

    .line 123
    .line 124
    filled-new-array {v9, v13}, [Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    invoke-interface {v10, v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v9

    .line 132
    if-nez v9, :cond_5

    .line 133
    .line 134
    move v13, v0

    .line 135
    goto :goto_3

    .line 136
    :cond_5
    move v13, v4

    .line 137
    :goto_3
    if-eqz v5, :cond_7

    .line 138
    .line 139
    if-eqz v13, :cond_6

    .line 140
    .line 141
    const-wide/16 v28, 0x1000

    .line 142
    .line 143
    :goto_4
    or-long v2, v2, v28

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_6
    const-wide/16 v28, 0x800

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_7
    :goto_5
    if-eqz v13, :cond_8

    .line 150
    .line 151
    move/from16 v5, v17

    .line 152
    .line 153
    goto :goto_6

    .line 154
    :cond_8
    move v5, v4

    .line 155
    goto :goto_6

    .line 156
    :cond_9
    move-wide/from16 v26, v13

    .line 157
    .line 158
    const-wide/16 v24, 0x1a

    .line 159
    .line 160
    move v5, v4

    .line 161
    move v7, v5

    .line 162
    move v8, v7

    .line 163
    move-object/from16 v9, v20

    .line 164
    .line 165
    :goto_6
    and-long v13, v2, v24

    .line 166
    .line 167
    cmp-long v13, v13, v21

    .line 168
    .line 169
    if-eqz v13, :cond_a

    .line 170
    .line 171
    if-eqz v10, :cond_a

    .line 172
    .line 173
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v13

    .line 177
    move-object/from16 v30, v13

    .line 178
    .line 179
    goto :goto_7

    .line 180
    :cond_a
    move-object/from16 v30, v20

    .line 181
    .line 182
    goto :goto_7

    .line 183
    :cond_b
    move-wide/from16 v26, v13

    .line 184
    .line 185
    const-wide/16 v24, 0x1a

    .line 186
    .line 187
    move v5, v4

    .line 188
    move v7, v5

    .line 189
    move v8, v7

    .line 190
    move/from16 v23, v8

    .line 191
    .line 192
    move-object/from16 v9, v20

    .line 193
    .line 194
    move-object/from16 v30, v9

    .line 195
    .line 196
    :goto_7
    and-long v13, v2, v15

    .line 197
    .line 198
    cmp-long v13, v13, v21

    .line 199
    .line 200
    if-eqz v13, :cond_e

    .line 201
    .line 202
    if-eqz v10, :cond_c

    .line 203
    .line 204
    move-object v13, v10

    .line 205
    check-cast v13, Lcom/apple/android/music/model/Editor;

    .line 206
    .line 207
    goto :goto_8

    .line 208
    :cond_c
    move-object/from16 v13, v20

    .line 209
    .line 210
    :goto_8
    invoke-virtual {v1, v4, v13}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 211
    .line 212
    .line 213
    if-eqz v13, :cond_d

    .line 214
    .line 215
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getBrandType()Lcom/apple/android/music/model/Editor$BrandType;

    .line 216
    .line 217
    .line 218
    move-result-object v20

    .line 219
    :cond_d
    move-object/from16 v13, v20

    .line 220
    .line 221
    sget-object v14, Lcom/apple/android/music/model/Editor$BrandType;->SHOW:Lcom/apple/android/music/model/Editor$BrandType;

    .line 222
    .line 223
    if-eq v13, v14, :cond_e

    .line 224
    .line 225
    move v13, v0

    .line 226
    goto :goto_9

    .line 227
    :cond_e
    move v13, v4

    .line 228
    :goto_9
    and-long v14, v2, v18

    .line 229
    .line 230
    cmp-long v14, v14, v21

    .line 231
    .line 232
    const-wide/16 v15, 0x4000

    .line 233
    .line 234
    if-eqz v14, :cond_11

    .line 235
    .line 236
    if-eqz v23, :cond_f

    .line 237
    .line 238
    move v13, v0

    .line 239
    :cond_f
    if-eqz v14, :cond_12

    .line 240
    .line 241
    if-eqz v13, :cond_10

    .line 242
    .line 243
    or-long/2addr v2, v15

    .line 244
    goto :goto_a

    .line 245
    :cond_10
    const-wide/16 v28, 0x2000

    .line 246
    .line 247
    or-long v2, v2, v28

    .line 248
    .line 249
    goto :goto_a

    .line 250
    :cond_11
    move v13, v4

    .line 251
    :cond_12
    :goto_a
    and-long v28, v2, v15

    .line 252
    .line 253
    cmp-long v14, v28, v21

    .line 254
    .line 255
    const-wide/16 v28, 0x20

    .line 256
    .line 257
    if-eqz v14, :cond_16

    .line 258
    .line 259
    if-eqz v10, :cond_13

    .line 260
    .line 261
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 262
    .line 263
    .line 264
    move-result v20

    .line 265
    move/from16 v4, v20

    .line 266
    .line 267
    :cond_13
    if-ne v4, v11, :cond_14

    .line 268
    .line 269
    move v11, v0

    .line 270
    goto :goto_b

    .line 271
    :cond_14
    const/4 v11, 0x0

    .line 272
    :goto_b
    if-eqz v14, :cond_17

    .line 273
    .line 274
    if-eqz v11, :cond_15

    .line 275
    .line 276
    const-wide/16 v31, 0x40

    .line 277
    .line 278
    or-long v2, v2, v31

    .line 279
    .line 280
    goto :goto_c

    .line 281
    :cond_15
    or-long v2, v2, v28

    .line 282
    .line 283
    goto :goto_c

    .line 284
    :cond_16
    const/4 v4, 0x0

    .line 285
    const/4 v11, 0x0

    .line 286
    :cond_17
    :goto_c
    and-long v28, v2, v28

    .line 287
    .line 288
    cmp-long v14, v28, v21

    .line 289
    .line 290
    if-eqz v14, :cond_18

    .line 291
    .line 292
    if-ne v4, v12, :cond_18

    .line 293
    .line 294
    move v4, v0

    .line 295
    goto :goto_d

    .line 296
    :cond_18
    const/4 v4, 0x0

    .line 297
    :goto_d
    and-long v14, v2, v15

    .line 298
    .line 299
    cmp-long v12, v14, v21

    .line 300
    .line 301
    if-eqz v12, :cond_19

    .line 302
    .line 303
    if-eqz v11, :cond_1a

    .line 304
    .line 305
    move v4, v0

    .line 306
    goto :goto_e

    .line 307
    :cond_19
    const/4 v4, 0x0

    .line 308
    :cond_1a
    :goto_e
    and-long v11, v2, v18

    .line 309
    .line 310
    cmp-long v11, v11, v21

    .line 311
    .line 312
    if-eqz v11, :cond_1f

    .line 313
    .line 314
    if-eqz v13, :cond_1b

    .line 315
    .line 316
    goto :goto_f

    .line 317
    :cond_1b
    const/4 v4, 0x0

    .line 318
    :goto_f
    if-eqz v11, :cond_1d

    .line 319
    .line 320
    if-eqz v4, :cond_1c

    .line 321
    .line 322
    const-wide/16 v11, 0x100

    .line 323
    .line 324
    :goto_10
    or-long/2addr v2, v11

    .line 325
    goto :goto_11

    .line 326
    :cond_1c
    const-wide/16 v11, 0x80

    .line 327
    .line 328
    goto :goto_10

    .line 329
    :cond_1d
    :goto_11
    if-eqz v4, :cond_1e

    .line 330
    .line 331
    const/16 v17, 0x0

    .line 332
    .line 333
    :cond_1e
    move/from16 v4, v17

    .line 334
    .line 335
    goto :goto_12

    .line 336
    :cond_1f
    const/4 v4, 0x0

    .line 337
    :goto_12
    and-long v11, v2, v18

    .line 338
    .line 339
    cmp-long v11, v11, v21

    .line 340
    .line 341
    if-eqz v11, :cond_20

    .line 342
    .line 343
    iget-object v11, v1, Lq8/I2;->a0:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v11, Lcom/apple/android/music/common/CustomImageView;

    .line 346
    .line 347
    invoke-virtual {v11, v4}, Landroid/view/View;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    :cond_20
    and-long v11, v2, v24

    .line 351
    .line 352
    cmp-long v4, v11, v21

    .line 353
    .line 354
    if-eqz v4, :cond_21

    .line 355
    .line 356
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 357
    .line 358
    move-object/from16 v28, v4

    .line 359
    .line 360
    check-cast v28, Lq8/w0;

    .line 361
    .line 362
    iget-object v4, v1, Lq8/I2;->a0:Ljava/lang/Object;

    .line 363
    .line 364
    move-object/from16 v29, v4

    .line 365
    .line 366
    check-cast v29, Lcom/apple/android/music/common/CustomImageView;

    .line 367
    .line 368
    sget-object v32, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 369
    .line 370
    sget-object v33, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 371
    .line 372
    const/16 v35, 0x0

    .line 373
    .line 374
    const/16 v36, 0x0

    .line 375
    .line 376
    const/16 v31, 0x0

    .line 377
    .line 378
    const/16 v34, 0x0

    .line 379
    .line 380
    const/16 v37, 0x0

    .line 381
    .line 382
    const/16 v38, 0x0

    .line 383
    .line 384
    invoke-static/range {v28 .. v38}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 385
    .line 386
    .line 387
    :cond_21
    const-wide/16 v11, 0x10

    .line 388
    .line 389
    and-long/2addr v11, v2

    .line 390
    cmp-long v4, v11, v21

    .line 391
    .line 392
    if-eqz v4, :cond_22

    .line 393
    .line 394
    iget-object v4, v1, Lq8/I2;->X:Landroid/view/View;

    .line 395
    .line 396
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 397
    .line 398
    invoke-virtual {v4, v0}, Lcom/apple/android/music/common/CustomImageView;->setGradientMask(Z)V

    .line 399
    .line 400
    .line 401
    iget-object v4, v1, Lq8/l6;->c0:Lq8/m6;

    .line 402
    .line 403
    invoke-virtual {v4, v0}, Lq8/m6;->q0(Z)V

    .line 404
    .line 405
    .line 406
    :cond_22
    and-long v11, v2, v26

    .line 407
    .line 408
    cmp-long v0, v11, v21

    .line 409
    .line 410
    if-eqz v0, :cond_23

    .line 411
    .line 412
    iget-object v0, v1, Lq8/I2;->X:Landroid/view/View;

    .line 413
    .line 414
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 415
    .line 416
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 417
    .line 418
    .line 419
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 420
    .line 421
    check-cast v0, Lq8/w0;

    .line 422
    .line 423
    iget-object v4, v1, Lq8/I2;->X:Landroid/view/View;

    .line 424
    .line 425
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 426
    .line 427
    sget-object v11, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 428
    .line 429
    const/4 v14, 0x0

    .line 430
    const/4 v15, 0x0

    .line 431
    const/4 v12, 0x0

    .line 432
    const/4 v13, 0x0

    .line 433
    const/16 v16, 0x0

    .line 434
    .line 435
    const/16 v17, 0x0

    .line 436
    .line 437
    move/from16 v39, v7

    .line 438
    .line 439
    move-object v7, v0

    .line 440
    move/from16 v0, v39

    .line 441
    .line 442
    move/from16 v39, v8

    .line 443
    .line 444
    move-object v8, v4

    .line 445
    move/from16 v4, v39

    .line 446
    .line 447
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 448
    .line 449
    .line 450
    iget-object v5, v1, Lq8/l6;->c0:Lq8/m6;

    .line 451
    .line 452
    iget-object v5, v5, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 453
    .line 454
    invoke-virtual {v5, v4}, Landroid/view/View;->setVisibility(I)V

    .line 455
    .line 456
    .line 457
    iget-object v4, v1, Lq8/l6;->c0:Lq8/m6;

    .line 458
    .line 459
    invoke-virtual {v4, v10}, Lq8/m6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 460
    .line 461
    .line 462
    iget-object v4, v1, Lq8/l6;->c0:Lq8/m6;

    .line 463
    .line 464
    invoke-virtual {v4, v0}, Lq8/m6;->r0(Z)V

    .line 465
    .line 466
    .line 467
    :cond_23
    const-wide/16 v4, 0x14

    .line 468
    .line 469
    and-long/2addr v2, v4

    .line 470
    cmp-long v0, v2, v21

    .line 471
    .line 472
    if-eqz v0, :cond_24

    .line 473
    .line 474
    iget-object v0, v1, Lq8/l6;->c0:Lq8/m6;

    .line 475
    .line 476
    invoke-virtual {v0, v6}, Lq8/m6;->p0(Lcom/apple/android/music/common/r;)V

    .line 477
    .line 478
    .line 479
    :cond_24
    iget-object v0, v1, Lq8/l6;->c0:Lq8/m6;

    .line 480
    .line 481
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 482
    .line 483
    .line 484
    return-void

    .line 485
    :catchall_0
    move-exception v0

    .line 486
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 487
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/l6;->d0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object p0, p0, Lq8/l6;->c0:Lq8/m6;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/l6;->d0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/l6;->c0:Lq8/m6;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method

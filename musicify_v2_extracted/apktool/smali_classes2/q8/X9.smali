.class public final Lq8/X9;
.super Lq8/V9;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final C0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/b;

.field public B0:J

.field public final v0:LU8/c;

.field public final w0:LU8/b;

.field public final x0:LU8/b;

.field public final y0:LU8/b;

.field public final z0:LU8/b;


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
    sput-object v0, Lq8/X9;->C0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a01b2

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0b4b

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xb

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0797

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xc

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 22

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/X9;->C0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object/from16 v4, p1

    .line 9
    .line 10
    invoke-static {v4, v2, v1, v3, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const/16 v1, 0xa

    .line 15
    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 19
    .line 20
    const/16 v1, 0x8

    .line 21
    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v6, v1

    .line 25
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    aget-object v5, v0, v1

    .line 29
    .line 30
    move-object v7, v5

    .line 31
    check-cast v7, Landroid/widget/ImageView;

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    aget-object v8, v0, v5

    .line 35
    .line 36
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 37
    .line 38
    const/4 v9, 0x4

    .line 39
    aget-object v10, v0, v9

    .line 40
    .line 41
    check-cast v10, Landroid/view/View;

    .line 42
    .line 43
    const/4 v11, 0x3

    .line 44
    aget-object v12, v0, v11

    .line 45
    .line 46
    check-cast v12, Landroid/view/View;

    .line 47
    .line 48
    const/4 v13, 0x7

    .line 49
    aget-object v13, v0, v13

    .line 50
    .line 51
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const/4 v14, 0x0

    .line 54
    aget-object v14, v0, v14

    .line 55
    .line 56
    check-cast v14, Landroid/widget/FrameLayout;

    .line 57
    .line 58
    const/4 v15, 0x6

    .line 59
    aget-object v16, v0, v15

    .line 60
    .line 61
    check-cast v16, Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    const/16 v17, 0xc

    .line 64
    .line 65
    aget-object v17, v0, v17

    .line 66
    .line 67
    check-cast v17, Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;

    .line 68
    .line 69
    const/16 v17, 0x9

    .line 70
    .line 71
    aget-object v17, v0, v17

    .line 72
    .line 73
    check-cast v17, Landroid/widget/ImageView;

    .line 74
    .line 75
    const/4 v3, 0x5

    .line 76
    aget-object v18, v0, v3

    .line 77
    .line 78
    check-cast v18, Lcom/apple/android/music/player/NowPlayingContentView;

    .line 79
    .line 80
    const/16 v19, 0xb

    .line 81
    .line 82
    aget-object v0, v0, v19

    .line 83
    .line 84
    check-cast v0, Landroidx/cardview/widget/CardView;

    .line 85
    .line 86
    move/from16 v19, v3

    .line 87
    .line 88
    const/4 v3, 0x0

    .line 89
    const/4 v4, 0x0

    .line 90
    move/from16 v20, v5

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    move/from16 v21, v15

    .line 94
    .line 95
    const/4 v15, 0x0

    .line 96
    move-object/from16 v1, p1

    .line 97
    .line 98
    move-object v9, v10

    .line 99
    move-object v10, v12

    .line 100
    move-object v11, v13

    .line 101
    move-object v12, v14

    .line 102
    move-object/from16 v13, v16

    .line 103
    .line 104
    move-object/from16 v14, v17

    .line 105
    .line 106
    move-object/from16 v16, v18

    .line 107
    .line 108
    move-object/from16 v17, v0

    .line 109
    .line 110
    move-object/from16 v0, p0

    .line 111
    .line 112
    invoke-direct/range {v0 .. v17}, Lq8/V9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/player/NowPlayingContentView;Landroidx/cardview/widget/CardView;)V

    .line 113
    .line 114
    .line 115
    const-wide/16 v3, -0x1

    .line 116
    .line 117
    iput-wide v3, v0, Lq8/X9;->B0:J

    .line 118
    .line 119
    const-class v1, Lq8/kb;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 122
    .line 123
    .line 124
    iget-object v1, v0, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, v0, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 136
    .line 137
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iget-object v1, v0, Lq8/V9;->d0:Landroid/view/View;

    .line 141
    .line 142
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, v0, Lq8/V9;->e0:Landroid/view/View;

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v1, v0, Lq8/V9;->g0:Landroid/widget/FrameLayout;

    .line 156
    .line 157
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v0, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 161
    .line 162
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iget-object v1, v0, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 171
    .line 172
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    const v1, 0x7f0a02dc

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v1, LU8/c;

    .line 182
    .line 183
    const/4 v2, 0x2

    .line 184
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 185
    .line 186
    .line 187
    iput-object v1, v0, Lq8/X9;->v0:LU8/c;

    .line 188
    .line 189
    new-instance v1, LU8/b;

    .line 190
    .line 191
    const/4 v2, 0x5

    .line 192
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 193
    .line 194
    .line 195
    iput-object v1, v0, Lq8/X9;->w0:LU8/b;

    .line 196
    .line 197
    new-instance v1, LU8/b;

    .line 198
    .line 199
    const/4 v2, 0x1

    .line 200
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 201
    .line 202
    .line 203
    iput-object v1, v0, Lq8/X9;->x0:LU8/b;

    .line 204
    .line 205
    new-instance v1, LU8/b;

    .line 206
    .line 207
    const/4 v2, 0x4

    .line 208
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 209
    .line 210
    .line 211
    iput-object v1, v0, Lq8/X9;->y0:LU8/b;

    .line 212
    .line 213
    new-instance v1, LU8/b;

    .line 214
    .line 215
    const/4 v2, 0x6

    .line 216
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 217
    .line 218
    .line 219
    iput-object v1, v0, Lq8/X9;->z0:LU8/b;

    .line 220
    .line 221
    new-instance v1, LU8/b;

    .line 222
    .line 223
    const/4 v2, 0x3

    .line 224
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 225
    .line 226
    .line 227
    iput-object v1, v0, Lq8/X9;->A0:LU8/b;

    .line 228
    .line 229
    invoke-virtual {v0}, Lq8/X9;->x()V

    .line 230
    .line 231
    .line 232
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    if-nez p2, :cond_8

    .line 14
    .line 15
    monitor-enter p0

    .line 16
    :try_start_0
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 17
    .line 18
    const-wide/16 v1, 0x4

    .line 19
    .line 20
    or-long/2addr p1, v1

    .line 21
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 22
    .line 23
    monitor-exit p0

    .line 24
    return v0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    throw p1

    .line 28
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 29
    .line 30
    if-nez p2, :cond_2

    .line 31
    .line 32
    monitor-enter p0

    .line 33
    :try_start_1
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 34
    .line 35
    const-wide/16 v1, 0x2

    .line 36
    .line 37
    or-long/2addr p1, v1

    .line 38
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 39
    .line 40
    monitor-exit p0

    .line 41
    return v0

    .line 42
    :catchall_1
    move-exception p1

    .line 43
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 44
    throw p1

    .line 45
    :cond_2
    const/16 p1, 0xbe

    .line 46
    .line 47
    if-ne p2, p1, :cond_3

    .line 48
    .line 49
    monitor-enter p0

    .line 50
    :try_start_2
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 51
    .line 52
    const-wide/16 v1, 0x800

    .line 53
    .line 54
    or-long/2addr p1, v1

    .line 55
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 56
    .line 57
    monitor-exit p0

    .line 58
    return v0

    .line 59
    :catchall_2
    move-exception p1

    .line 60
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 61
    throw p1

    .line 62
    :cond_3
    const/16 p1, 0x1b9

    .line 63
    .line 64
    if-ne p2, p1, :cond_4

    .line 65
    .line 66
    monitor-enter p0

    .line 67
    :try_start_3
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 68
    .line 69
    const-wide/16 v1, 0x1000

    .line 70
    .line 71
    or-long/2addr p1, v1

    .line 72
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 73
    .line 74
    monitor-exit p0

    .line 75
    return v0

    .line 76
    :catchall_3
    move-exception p1

    .line 77
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 78
    throw p1

    .line 79
    :cond_4
    const/16 p1, 0x89

    .line 80
    .line 81
    if-ne p2, p1, :cond_8

    .line 82
    .line 83
    monitor-enter p0

    .line 84
    :try_start_4
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 85
    .line 86
    const-wide/16 v1, 0x2000

    .line 87
    .line 88
    or-long/2addr p1, v1

    .line 89
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 90
    .line 91
    monitor-exit p0

    .line 92
    return v0

    .line 93
    :catchall_4
    move-exception p1

    .line 94
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 95
    throw p1

    .line 96
    :cond_5
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 97
    .line 98
    if-nez p2, :cond_6

    .line 99
    .line 100
    monitor-enter p0

    .line 101
    :try_start_5
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 102
    .line 103
    const-wide/16 v1, 0x1

    .line 104
    .line 105
    or-long/2addr p1, v1

    .line 106
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 107
    .line 108
    monitor-exit p0

    .line 109
    return v0

    .line 110
    :catchall_5
    move-exception p1

    .line 111
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 112
    throw p1

    .line 113
    :cond_6
    const/16 p1, 0x113

    .line 114
    .line 115
    if-ne p2, p1, :cond_7

    .line 116
    .line 117
    monitor-enter p0

    .line 118
    :try_start_6
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 119
    .line 120
    const-wide/16 v1, 0x200

    .line 121
    .line 122
    or-long/2addr p1, v1

    .line 123
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 124
    .line 125
    monitor-exit p0

    .line 126
    return v0

    .line 127
    :catchall_6
    move-exception p1

    .line 128
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 129
    throw p1

    .line 130
    :cond_7
    const/16 p1, 0x146

    .line 131
    .line 132
    if-ne p2, p1, :cond_8

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_7
    iget-wide p1, p0, Lq8/X9;->B0:J

    .line 136
    .line 137
    const-wide/16 v1, 0x400

    .line 138
    .line 139
    or-long/2addr p1, v1

    .line 140
    iput-wide p1, p0, Lq8/X9;->B0:J

    .line 141
    .line 142
    monitor-exit p0

    .line 143
    return v0

    .line 144
    :catchall_7
    move-exception p1

    .line 145
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 146
    throw p1

    .line 147
    :cond_8
    :goto_0
    const/4 p0, 0x0

    .line 148
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_4

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p2, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x5

    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x6

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p2, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 18
    .line 19
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 20
    .line 21
    if-eqz p2, :cond_5

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-virtual {p2, v0, p1, p0}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 29
    .line 30
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 31
    .line 32
    if-eqz p1, :cond_5

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->C0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 39
    .line 40
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 41
    .line 42
    if-eqz p1, :cond_5

    .line 43
    .line 44
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->D0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    iget-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 49
    .line 50
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 51
    .line 52
    if-eqz p1, :cond_5

    .line 53
    .line 54
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->E0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    iget-object p0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 59
    .line 60
    if-eqz p0, :cond_5

    .line 61
    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/player/e1;->z0()V

    .line 63
    .line 64
    .line 65
    :cond_5
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_0
    return v1
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x14a

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/X9;->u0(Lcom/apple/android/music/player/Y0;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x1c5

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Landroid/content/res/ColorStateList;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/X9;->w0(Landroid/content/res/ColorStateList;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5c

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/X9;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x171

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/X9;->v0(Ljava/lang/Integer;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x132

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/X9;->s0(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x5b

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/X9;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/16 v0, 0x133

    .line 63
    .line 64
    if-ne v0, p1, :cond_6

    .line 65
    .line 66
    check-cast p2, Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {p0, p2}, Lq8/X9;->t0(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    return v1

    .line 72
    :cond_6
    const/16 v0, 0x5f

    .line 73
    .line 74
    if-ne v0, p1, :cond_7

    .line 75
    .line 76
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 77
    .line 78
    invoke-virtual {p0, p2}, Lq8/X9;->q0(Lcom/apple/android/music/player/e1;)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_7
    const/16 v0, 0x10b

    .line 83
    .line 84
    if-ne v0, p1, :cond_8

    .line 85
    .line 86
    check-cast p2, Ljava/lang/Integer;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Lq8/X9;->r0(Ljava/lang/Integer;)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_8
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method public final l()V
    .locals 60

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/X9;->B0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/V9;->p0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/V9;->u0:Landroid/content/res/ColorStateList;

    .line 14
    .line 15
    iget-object v10, v1, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/V9;->t0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/V9;->q0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/V9;->r0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/V9;->s0:Ljava/lang/Integer;

    .line 26
    .line 27
    const-wide/16 v13, 0x4607

    .line 28
    .line 29
    and-long/2addr v13, v2

    .line 30
    cmp-long v13, v13, v4

    .line 31
    .line 32
    const-wide/16 v14, 0x4601

    .line 33
    .line 34
    const/16 v16, 0x0

    .line 35
    .line 36
    if-eqz v13, :cond_0

    .line 37
    .line 38
    and-long v17, v2, v14

    .line 39
    .line 40
    cmp-long v13, v17, v4

    .line 41
    .line 42
    if-eqz v13, :cond_0

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget v13, v0, Lcom/apple/android/music/player/Y0;->d:I

    .line 47
    .line 48
    move-wide/from16 v17, v4

    .line 49
    .line 50
    iget-boolean v4, v0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-wide/from16 v17, v4

    .line 54
    .line 55
    move/from16 v4, v16

    .line 56
    .line 57
    move v13, v4

    .line 58
    :goto_0
    const-wide/16 v19, 0x4008

    .line 59
    .line 60
    and-long v21, v2, v19

    .line 61
    .line 62
    cmp-long v5, v21, v17

    .line 63
    .line 64
    const/16 v21, 0x1

    .line 65
    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    if-nez v6, :cond_1

    .line 69
    .line 70
    move/from16 v22, v21

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move/from16 v22, v16

    .line 74
    .line 75
    :goto_1
    if-eqz v5, :cond_4

    .line 76
    .line 77
    if-eqz v22, :cond_2

    .line 78
    .line 79
    const-wide v23, 0x400110000L

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    :goto_2
    or-long v2, v2, v23

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_2
    const-wide v23, 0x200088000L

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move/from16 v22, v16

    .line 94
    .line 95
    :cond_4
    :goto_3
    const-wide/16 v23, 0x7827

    .line 96
    .line 97
    and-long v23, v2, v23

    .line 98
    .line 99
    cmp-long v5, v23, v17

    .line 100
    .line 101
    const-wide/16 v23, 0x4802

    .line 102
    .line 103
    const-wide/16 v25, 0x7002

    .line 104
    .line 105
    const-wide v27, 0x100000000L

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    const-wide/16 v29, 0x4002

    .line 111
    .line 112
    const-wide/16 v31, 0x4022

    .line 113
    .line 114
    const/16 v33, 0x0

    .line 115
    .line 116
    if-eqz v5, :cond_10

    .line 117
    .line 118
    and-long v34, v2, v31

    .line 119
    .line 120
    cmp-long v5, v34, v17

    .line 121
    .line 122
    if-eqz v5, :cond_7

    .line 123
    .line 124
    if-eqz v10, :cond_5

    .line 125
    .line 126
    invoke-interface {v10}, Lcom/apple/android/music/model/PlaybackItem;->getArtistName()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v34

    .line 130
    goto :goto_4

    .line 131
    :cond_5
    move-object/from16 v34, v33

    .line 132
    .line 133
    :goto_4
    invoke-static/range {v34 .. v34}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v35

    .line 137
    xor-int/lit8 v36, v35, 0x1

    .line 138
    .line 139
    if-eqz v5, :cond_8

    .line 140
    .line 141
    if-nez v35, :cond_6

    .line 142
    .line 143
    or-long v2, v2, v27

    .line 144
    .line 145
    goto :goto_5

    .line 146
    :cond_6
    const-wide v37, 0x80000000L

    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    or-long v2, v2, v37

    .line 152
    .line 153
    goto :goto_5

    .line 154
    :cond_7
    move/from16 v36, v16

    .line 155
    .line 156
    move-object/from16 v34, v33

    .line 157
    .line 158
    :cond_8
    :goto_5
    and-long v37, v2, v25

    .line 159
    .line 160
    cmp-long v5, v37, v17

    .line 161
    .line 162
    if-eqz v5, :cond_9

    .line 163
    .line 164
    if-eqz v10, :cond_9

    .line 165
    .line 166
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v35

    .line 174
    goto :goto_6

    .line 175
    :cond_9
    move/from16 v5, v16

    .line 176
    .line 177
    move-object/from16 v35, v33

    .line 178
    .line 179
    :goto_6
    and-long v37, v2, v23

    .line 180
    .line 181
    cmp-long v37, v37, v17

    .line 182
    .line 183
    if-eqz v37, :cond_a

    .line 184
    .line 185
    if-eqz v10, :cond_a

    .line 186
    .line 187
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v37

    .line 191
    goto :goto_7

    .line 192
    :cond_a
    move-object/from16 v37, v33

    .line 193
    .line 194
    :goto_7
    and-long v38, v2, v29

    .line 195
    .line 196
    cmp-long v38, v38, v17

    .line 197
    .line 198
    if-eqz v38, :cond_f

    .line 199
    .line 200
    if-eqz v10, :cond_b

    .line 201
    .line 202
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v39

    .line 206
    :goto_8
    move-wide/from16 v40, v14

    .line 207
    .line 208
    goto :goto_9

    .line 209
    :cond_b
    move-object/from16 v39, v33

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :goto_9
    invoke-static/range {v39 .. v39}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    move-result v14

    .line 216
    const/4 v15, -0x1

    .line 217
    if-eq v14, v15, :cond_c

    .line 218
    .line 219
    move/from16 v14, v21

    .line 220
    .line 221
    goto :goto_a

    .line 222
    :cond_c
    move/from16 v14, v16

    .line 223
    .line 224
    :goto_a
    if-eqz v38, :cond_d

    .line 225
    .line 226
    if-eqz v14, :cond_e

    .line 227
    .line 228
    const-wide/32 v42, 0x10000000

    .line 229
    .line 230
    .line 231
    :goto_b
    or-long v2, v2, v42

    .line 232
    .line 233
    :cond_d
    :goto_c
    move-object/from16 v15, v34

    .line 234
    .line 235
    move-wide/from16 v58, v2

    .line 236
    .line 237
    move-object/from16 v2, v35

    .line 238
    .line 239
    move-wide/from16 v34, v58

    .line 240
    .line 241
    goto :goto_d

    .line 242
    :cond_e
    const-wide/32 v42, 0x8000000

    .line 243
    .line 244
    .line 245
    goto :goto_b

    .line 246
    :cond_f
    move-wide/from16 v40, v14

    .line 247
    .line 248
    move/from16 v14, v16

    .line 249
    .line 250
    move-object/from16 v39, v33

    .line 251
    .line 252
    goto :goto_c

    .line 253
    :cond_10
    move-wide/from16 v40, v14

    .line 254
    .line 255
    move-wide/from16 v34, v2

    .line 256
    .line 257
    move/from16 v5, v16

    .line 258
    .line 259
    move v14, v5

    .line 260
    move/from16 v36, v14

    .line 261
    .line 262
    move-object/from16 v2, v33

    .line 263
    .line 264
    move-object v15, v2

    .line 265
    move-object/from16 v37, v15

    .line 266
    .line 267
    move-object/from16 v39, v37

    .line 268
    .line 269
    :goto_d
    const-wide/16 v42, 0x4010

    .line 270
    .line 271
    and-long v44, v34, v42

    .line 272
    .line 273
    cmp-long v3, v44, v17

    .line 274
    .line 275
    if-eqz v3, :cond_13

    .line 276
    .line 277
    if-nez v7, :cond_11

    .line 278
    .line 279
    move/from16 v38, v21

    .line 280
    .line 281
    goto :goto_e

    .line 282
    :cond_11
    move/from16 v38, v16

    .line 283
    .line 284
    :goto_e
    if-eqz v3, :cond_14

    .line 285
    .line 286
    if-eqz v38, :cond_12

    .line 287
    .line 288
    const-wide/32 v44, 0x4000000

    .line 289
    .line 290
    .line 291
    :goto_f
    or-long v34, v34, v44

    .line 292
    .line 293
    goto :goto_10

    .line 294
    :cond_12
    const-wide/32 v44, 0x2000000

    .line 295
    .line 296
    .line 297
    goto :goto_f

    .line 298
    :cond_13
    move/from16 v38, v16

    .line 299
    .line 300
    :cond_14
    :goto_10
    const-wide/16 v44, 0x4020

    .line 301
    .line 302
    and-long v46, v34, v44

    .line 303
    .line 304
    cmp-long v3, v46, v17

    .line 305
    .line 306
    const/16 v46, 0x8

    .line 307
    .line 308
    const-wide/32 v47, 0x200000

    .line 309
    .line 310
    .line 311
    const-wide/32 v49, 0x400000

    .line 312
    .line 313
    .line 314
    if-eqz v3, :cond_18

    .line 315
    .line 316
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 317
    .line 318
    .line 319
    move-result v51

    .line 320
    if-eqz v3, :cond_16

    .line 321
    .line 322
    if-eqz v51, :cond_15

    .line 323
    .line 324
    or-long v34, v34, v49

    .line 325
    .line 326
    goto :goto_11

    .line 327
    :cond_15
    or-long v34, v34, v47

    .line 328
    .line 329
    :cond_16
    :goto_11
    if-eqz v51, :cond_17

    .line 330
    .line 331
    move/from16 v3, v46

    .line 332
    .line 333
    goto :goto_12

    .line 334
    :cond_17
    move/from16 v3, v16

    .line 335
    .line 336
    goto :goto_12

    .line 337
    :cond_18
    move/from16 v3, v16

    .line 338
    .line 339
    move/from16 v51, v3

    .line 340
    .line 341
    :goto_12
    const-wide/16 v52, 0x4100

    .line 342
    .line 343
    and-long v54, v34, v52

    .line 344
    .line 345
    cmp-long v54, v54, v17

    .line 346
    .line 347
    if-eqz v54, :cond_1b

    .line 348
    .line 349
    if-nez v12, :cond_19

    .line 350
    .line 351
    goto :goto_13

    .line 352
    :cond_19
    move/from16 v21, v16

    .line 353
    .line 354
    :goto_13
    if-eqz v54, :cond_1c

    .line 355
    .line 356
    if-eqz v21, :cond_1a

    .line 357
    .line 358
    const-wide/32 v54, 0x40040000

    .line 359
    .line 360
    .line 361
    :goto_14
    or-long v34, v34, v54

    .line 362
    .line 363
    goto :goto_15

    .line 364
    :cond_1a
    const-wide/32 v54, 0x20020000

    .line 365
    .line 366
    .line 367
    goto :goto_14

    .line 368
    :cond_1b
    move/from16 v21, v16

    .line 369
    .line 370
    :cond_1c
    :goto_15
    and-long v54, v34, v19

    .line 371
    .line 372
    cmp-long v54, v54, v17

    .line 373
    .line 374
    if-eqz v54, :cond_20

    .line 375
    .line 376
    move-object/from16 v54, v6

    .line 377
    .line 378
    if-eqz v22, :cond_1d

    .line 379
    .line 380
    iget-object v6, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 381
    .line 382
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 383
    .line 384
    .line 385
    move-result-object v6

    .line 386
    move-object/from16 v56, v7

    .line 387
    .line 388
    const v7, 0x7f0603c2

    .line 389
    .line 390
    .line 391
    invoke-static {v6, v7}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 392
    .line 393
    .line 394
    move-result-object v6

    .line 395
    goto :goto_16

    .line 396
    :cond_1d
    move-object/from16 v56, v7

    .line 397
    .line 398
    const v7, 0x7f0603c2

    .line 399
    .line 400
    .line 401
    move-object/from16 v6, v54

    .line 402
    .line 403
    :goto_16
    if-eqz v22, :cond_1e

    .line 404
    .line 405
    iget-object v7, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 406
    .line 407
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 408
    .line 409
    .line 410
    move-result-object v7

    .line 411
    move-object/from16 v57, v6

    .line 412
    .line 413
    const v6, 0x7f0603c2

    .line 414
    .line 415
    .line 416
    invoke-static {v7, v6}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 417
    .line 418
    .line 419
    move-result-object v7

    .line 420
    goto :goto_17

    .line 421
    :cond_1e
    move-object/from16 v57, v6

    .line 422
    .line 423
    move v6, v7

    .line 424
    move-object/from16 v7, v54

    .line 425
    .line 426
    :goto_17
    if-eqz v22, :cond_1f

    .line 427
    .line 428
    iget-object v6, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 429
    .line 430
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 431
    .line 432
    .line 433
    move-result-object v6

    .line 434
    move-object/from16 v22, v7

    .line 435
    .line 436
    const v7, 0x7f0603c2

    .line 437
    .line 438
    .line 439
    invoke-static {v6, v7}, Ll2/a;->b(Landroid/content/Context;I)Landroid/content/res/ColorStateList;

    .line 440
    .line 441
    .line 442
    move-result-object v6

    .line 443
    goto :goto_18

    .line 444
    :cond_1f
    move-object/from16 v22, v7

    .line 445
    .line 446
    move-object/from16 v6, v54

    .line 447
    .line 448
    :goto_18
    move-object/from16 v7, v22

    .line 449
    .line 450
    move-object/from16 v22, v8

    .line 451
    .line 452
    move-object v8, v7

    .line 453
    move-object/from16 v7, v57

    .line 454
    .line 455
    goto :goto_19

    .line 456
    :cond_20
    move-object/from16 v56, v7

    .line 457
    .line 458
    move-object/from16 v22, v8

    .line 459
    .line 460
    move-object/from16 v6, v33

    .line 461
    .line 462
    move-object v7, v6

    .line 463
    move-object v8, v7

    .line 464
    :goto_19
    and-long v54, v34, v52

    .line 465
    .line 466
    cmp-long v54, v54, v17

    .line 467
    .line 468
    if-eqz v54, :cond_23

    .line 469
    .line 470
    move-object/from16 v54, v12

    .line 471
    .line 472
    const v12, 0x7f06010f

    .line 473
    .line 474
    .line 475
    move/from16 v55, v14

    .line 476
    .line 477
    if-eqz v21, :cond_21

    .line 478
    .line 479
    iget-object v14, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 480
    .line 481
    invoke-static {v14, v12}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 482
    .line 483
    .line 484
    move-result v14

    .line 485
    goto :goto_1a

    .line 486
    :cond_21
    invoke-virtual/range {v54 .. v54}, Ljava/lang/Integer;->intValue()I

    .line 487
    .line 488
    .line 489
    move-result v14

    .line 490
    :goto_1a
    if-eqz v21, :cond_22

    .line 491
    .line 492
    move/from16 v21, v14

    .line 493
    .line 494
    iget-object v14, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 495
    .line 496
    invoke-static {v14, v12}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 497
    .line 498
    .line 499
    move-result v12

    .line 500
    goto :goto_1b

    .line 501
    :cond_22
    move/from16 v21, v14

    .line 502
    .line 503
    invoke-virtual/range {v54 .. v54}, Ljava/lang/Integer;->intValue()I

    .line 504
    .line 505
    .line 506
    move-result v12

    .line 507
    :goto_1b
    move/from16 v14, v21

    .line 508
    .line 509
    goto :goto_1c

    .line 510
    :cond_23
    move/from16 v55, v14

    .line 511
    .line 512
    move/from16 v12, v16

    .line 513
    .line 514
    move v14, v12

    .line 515
    :goto_1c
    and-long v27, v34, v27

    .line 516
    .line 517
    cmp-long v21, v27, v17

    .line 518
    .line 519
    if-eqz v21, :cond_25

    .line 520
    .line 521
    invoke-static/range {v22 .. v22}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 522
    .line 523
    .line 524
    move-result v51

    .line 525
    and-long v21, v34, v44

    .line 526
    .line 527
    cmp-long v21, v21, v17

    .line 528
    .line 529
    if-eqz v21, :cond_25

    .line 530
    .line 531
    if-eqz v51, :cond_24

    .line 532
    .line 533
    or-long v34, v34, v49

    .line 534
    .line 535
    goto :goto_1d

    .line 536
    :cond_24
    or-long v34, v34, v47

    .line 537
    .line 538
    :cond_25
    :goto_1d
    and-long v21, v34, v42

    .line 539
    .line 540
    cmp-long v21, v21, v17

    .line 541
    .line 542
    if-eqz v21, :cond_27

    .line 543
    .line 544
    if-eqz v38, :cond_26

    .line 545
    .line 546
    move/from16 v21, v12

    .line 547
    .line 548
    iget-object v12, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 549
    .line 550
    move/from16 v22, v3

    .line 551
    .line 552
    const v3, 0x7f0603f2

    .line 553
    .line 554
    .line 555
    invoke-static {v12, v3}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 556
    .line 557
    .line 558
    move-result v3

    .line 559
    goto :goto_1e

    .line 560
    :cond_26
    move/from16 v22, v3

    .line 561
    .line 562
    move/from16 v21, v12

    .line 563
    .line 564
    invoke-virtual/range {v56 .. v56}, Ljava/lang/Integer;->intValue()I

    .line 565
    .line 566
    .line 567
    move-result v3

    .line 568
    goto :goto_1e

    .line 569
    :cond_27
    move/from16 v22, v3

    .line 570
    .line 571
    move/from16 v21, v12

    .line 572
    .line 573
    move/from16 v3, v16

    .line 574
    .line 575
    :goto_1e
    and-long v27, v34, v29

    .line 576
    .line 577
    cmp-long v12, v27, v17

    .line 578
    .line 579
    if-eqz v12, :cond_29

    .line 580
    .line 581
    if-eqz v55, :cond_28

    .line 582
    .line 583
    move-object/from16 v27, v11

    .line 584
    .line 585
    move-object/from16 v33, v39

    .line 586
    .line 587
    goto :goto_1f

    .line 588
    :cond_28
    iget-object v12, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 589
    .line 590
    move-object/from16 v27, v11

    .line 591
    .line 592
    const v11, 0x7f06002e

    .line 593
    .line 594
    .line 595
    invoke-static {v12, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 596
    .line 597
    .line 598
    move-result v11

    .line 599
    int-to-long v11, v11

    .line 600
    invoke-static {v11, v12}, Lcom/apple/android/music/utils/F;->j(J)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v11

    .line 604
    move-object/from16 v33, v11

    .line 605
    .line 606
    :goto_1f
    move-object/from16 v11, v33

    .line 607
    .line 608
    goto :goto_20

    .line 609
    :cond_29
    move-object/from16 v27, v11

    .line 610
    .line 611
    goto :goto_1f

    .line 612
    :goto_20
    and-long v38, v34, v31

    .line 613
    .line 614
    cmp-long v12, v38, v17

    .line 615
    .line 616
    if-eqz v12, :cond_2e

    .line 617
    .line 618
    if-eqz v36, :cond_2a

    .line 619
    .line 620
    goto :goto_21

    .line 621
    :cond_2a
    move/from16 v51, v16

    .line 622
    .line 623
    :goto_21
    if-eqz v12, :cond_2c

    .line 624
    .line 625
    if-eqz v51, :cond_2b

    .line 626
    .line 627
    const-wide/32 v38, 0x1000000

    .line 628
    .line 629
    .line 630
    :goto_22
    or-long v34, v34, v38

    .line 631
    .line 632
    goto :goto_23

    .line 633
    :cond_2b
    const-wide/32 v38, 0x800000

    .line 634
    .line 635
    .line 636
    goto :goto_22

    .line 637
    :cond_2c
    :goto_23
    if-eqz v51, :cond_2d

    .line 638
    .line 639
    goto :goto_24

    .line 640
    :cond_2d
    move/from16 v16, v46

    .line 641
    .line 642
    :cond_2e
    :goto_24
    move/from16 v12, v16

    .line 643
    .line 644
    and-long v38, v34, v42

    .line 645
    .line 646
    cmp-long v16, v38, v17

    .line 647
    .line 648
    if-eqz v16, :cond_2f

    .line 649
    .line 650
    move/from16 v16, v5

    .line 651
    .line 652
    iget-object v5, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 653
    .line 654
    invoke-virtual {v5, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 655
    .line 656
    .line 657
    goto :goto_25

    .line 658
    :cond_2f
    move/from16 v16, v5

    .line 659
    .line 660
    :goto_25
    and-long v28, v34, v29

    .line 661
    .line 662
    cmp-long v3, v28, v17

    .line 663
    .line 664
    if-eqz v3, :cond_30

    .line 665
    .line 666
    iget-object v3, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 667
    .line 668
    invoke-static {v3, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 669
    .line 670
    .line 671
    iget-object v3, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 672
    .line 673
    invoke-virtual {v3, v11}, Lcom/apple/android/music/player/NowPlayingContentView;->setBackgroundColor(Ljava/lang/String;)V

    .line 674
    .line 675
    .line 676
    :cond_30
    and-long v28, v34, v31

    .line 677
    .line 678
    cmp-long v3, v28, v17

    .line 679
    .line 680
    if-eqz v3, :cond_31

    .line 681
    .line 682
    iget-object v3, v1, Lq8/V9;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 683
    .line 684
    invoke-virtual {v3, v12}, Landroid/view/View;->setVisibility(I)V

    .line 685
    .line 686
    .line 687
    :cond_31
    const-wide/16 v11, 0x4000

    .line 688
    .line 689
    and-long v11, v34, v11

    .line 690
    .line 691
    cmp-long v3, v11, v17

    .line 692
    .line 693
    if-eqz v3, :cond_32

    .line 694
    .line 695
    iget-object v3, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 696
    .line 697
    iget-object v5, v1, Lq8/X9;->A0:LU8/b;

    .line 698
    .line 699
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 700
    .line 701
    .line 702
    iget-object v3, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 703
    .line 704
    iget-object v5, v1, Lq8/X9;->x0:LU8/b;

    .line 705
    .line 706
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 707
    .line 708
    .line 709
    iget-object v3, v1, Lq8/V9;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 710
    .line 711
    iget-object v5, v1, Lq8/X9;->v0:LU8/c;

    .line 712
    .line 713
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 714
    .line 715
    .line 716
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 717
    .line 718
    check-cast v3, Landroid/widget/ImageView;

    .line 719
    .line 720
    iget-object v5, v1, Lq8/X9;->w0:LU8/b;

    .line 721
    .line 722
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 723
    .line 724
    .line 725
    iget-object v3, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 726
    .line 727
    check-cast v3, Landroid/widget/ImageView;

    .line 728
    .line 729
    iget-object v5, v1, Lq8/X9;->y0:LU8/b;

    .line 730
    .line 731
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 732
    .line 733
    .line 734
    iget-object v3, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 735
    .line 736
    iget-object v5, v1, Lq8/X9;->z0:LU8/b;

    .line 737
    .line 738
    invoke-virtual {v3, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 739
    .line 740
    .line 741
    :cond_32
    and-long v11, v34, v19

    .line 742
    .line 743
    cmp-long v3, v11, v17

    .line 744
    .line 745
    const/16 v5, 0x15

    .line 746
    .line 747
    if-eqz v3, :cond_33

    .line 748
    .line 749
    sget v3, Landroidx/databinding/ViewDataBinding;->L:I

    .line 750
    .line 751
    if-lt v3, v5, :cond_33

    .line 752
    .line 753
    iget-object v3, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 754
    .line 755
    invoke-virtual {v3, v8}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 756
    .line 757
    .line 758
    iget-object v3, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 759
    .line 760
    check-cast v3, Landroid/widget/ImageView;

    .line 761
    .line 762
    invoke-virtual {v3, v6}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 763
    .line 764
    .line 765
    iget-object v3, v1, Lq8/V9;->i0:Landroid/widget/ImageView;

    .line 766
    .line 767
    invoke-virtual {v3, v7}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 768
    .line 769
    .line 770
    :cond_33
    const-wide/16 v6, 0x4007

    .line 771
    .line 772
    and-long v6, v34, v6

    .line 773
    .line 774
    cmp-long v3, v6, v17

    .line 775
    .line 776
    if-eqz v3, :cond_34

    .line 777
    .line 778
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 779
    .line 780
    invoke-interface {v3}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 781
    .line 782
    .line 783
    move-result-object v3

    .line 784
    iget-object v6, v1, Lq8/V9;->b0:Landroid/widget/ImageView;

    .line 785
    .line 786
    check-cast v3, Lcom/apple/android/music/player/E0;

    .line 787
    .line 788
    invoke-virtual {v3, v6, v0, v10, v9}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 789
    .line 790
    .line 791
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 792
    .line 793
    invoke-interface {v3}, Landroidx/databinding/f;->o()Lq8/kb;

    .line 794
    .line 795
    .line 796
    move-result-object v3

    .line 797
    iget-object v6, v1, Lq8/V9;->d0:Landroid/view/View;

    .line 798
    .line 799
    check-cast v6, Landroid/widget/ImageView;

    .line 800
    .line 801
    check-cast v3, Lcom/apple/android/music/player/E0;

    .line 802
    .line 803
    invoke-virtual {v3, v6, v0, v10, v9}, Lcom/apple/android/music/player/E0;->Q(Landroid/widget/ImageView;Lcom/apple/android/music/player/Y0;Lcom/apple/android/music/model/PlaybackItem;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 804
    .line 805
    .line 806
    :cond_34
    and-long v6, v34, v52

    .line 807
    .line 808
    cmp-long v0, v6, v17

    .line 809
    .line 810
    if-eqz v0, :cond_36

    .line 811
    .line 812
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 813
    .line 814
    if-lt v0, v5, :cond_35

    .line 815
    .line 816
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 817
    .line 818
    check-cast v0, Landroid/widget/ImageView;

    .line 819
    .line 820
    invoke-static/range {v21 .. v21}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 821
    .line 822
    .line 823
    move-result-object v3

    .line 824
    invoke-virtual {v0, v3}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 825
    .line 826
    .line 827
    :cond_35
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 828
    .line 829
    invoke-virtual {v0, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 830
    .line 831
    .line 832
    :cond_36
    and-long v5, v34, v40

    .line 833
    .line 834
    cmp-long v0, v5, v17

    .line 835
    .line 836
    if-eqz v0, :cond_37

    .line 837
    .line 838
    iget-object v0, v1, Lq8/V9;->e0:Landroid/view/View;

    .line 839
    .line 840
    check-cast v0, Landroid/widget/ImageView;

    .line 841
    .line 842
    invoke-static {v0, v4, v13}, Lcom/apple/android/music/player/e1;->w0(Landroid/widget/ImageView;ZI)V

    .line 843
    .line 844
    .line 845
    :cond_37
    const-wide/16 v3, 0x5002

    .line 846
    .line 847
    and-long v3, v34, v3

    .line 848
    .line 849
    cmp-long v0, v3, v17

    .line 850
    .line 851
    if-eqz v0, :cond_38

    .line 852
    .line 853
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 854
    .line 855
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 856
    .line 857
    .line 858
    :cond_38
    and-long v3, v34, v25

    .line 859
    .line 860
    cmp-long v0, v3, v17

    .line 861
    .line 862
    if-eqz v0, :cond_39

    .line 863
    .line 864
    iget-object v0, v1, Lq8/V9;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 865
    .line 866
    move/from16 v5, v16

    .line 867
    .line 868
    invoke-static {v0, v5, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 869
    .line 870
    .line 871
    :cond_39
    const-wide/16 v2, 0x4040

    .line 872
    .line 873
    and-long v2, v34, v2

    .line 874
    .line 875
    cmp-long v0, v2, v17

    .line 876
    .line 877
    if-eqz v0, :cond_3a

    .line 878
    .line 879
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 880
    .line 881
    move-object/from16 v2, v27

    .line 882
    .line 883
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 884
    .line 885
    .line 886
    :cond_3a
    and-long v2, v34, v44

    .line 887
    .line 888
    cmp-long v0, v2, v17

    .line 889
    .line 890
    if-eqz v0, :cond_3b

    .line 891
    .line 892
    iget-object v0, v1, Lq8/V9;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 893
    .line 894
    move/from16 v3, v22

    .line 895
    .line 896
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 897
    .line 898
    .line 899
    :cond_3b
    and-long v2, v34, v23

    .line 900
    .line 901
    cmp-long v0, v2, v17

    .line 902
    .line 903
    if-eqz v0, :cond_3c

    .line 904
    .line 905
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 906
    .line 907
    move-object v7, v0

    .line 908
    check-cast v7, Lq8/w0;

    .line 909
    .line 910
    iget-object v8, v1, Lq8/V9;->k0:Lcom/apple/android/music/player/NowPlayingContentView;

    .line 911
    .line 912
    const/4 v14, 0x0

    .line 913
    const/4 v15, 0x0

    .line 914
    const/4 v11, 0x0

    .line 915
    const/4 v12, 0x0

    .line 916
    const/4 v13, 0x0

    .line 917
    const/16 v16, 0x0

    .line 918
    .line 919
    const/16 v17, 0x0

    .line 920
    .line 921
    move-object/from16 v9, v37

    .line 922
    .line 923
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 924
    .line 925
    .line 926
    :cond_3c
    return-void

    .line 927
    :catchall_0
    move-exception v0

    .line 928
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 929
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/V9;->o0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5b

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

.method public final p0(Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/V9;->n0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/X9;->B0:J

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

.method public final q0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->m0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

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

.method public final r0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->s0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x10b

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

.method public final s0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->q0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x132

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

.method public final t0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->r0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x133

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

.method public final u0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/V9;->p0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x14a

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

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

.method public final v0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->t0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x171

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

.method public final w0(Landroid/content/res/ColorStateList;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V9;->u0:Landroid/content/res/ColorStateList;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/X9;->B0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/X9;->B0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1c5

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/X9;->B0:J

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

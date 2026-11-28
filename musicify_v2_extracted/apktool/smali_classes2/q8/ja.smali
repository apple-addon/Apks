.class public final Lq8/ja;
.super Lq8/ia;
.source "MusicApp"


# static fields
.field public static final A0:Landroidx/databinding/ViewDataBinding$f;

.field public static final B0:Landroid/util/SparseIntArray;


# instance fields
.field public final y0:Lq8/Rd;

.field public z0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x11

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/ja;->A0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "social_badges"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0xe

    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d074f

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x6

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/util/SparseIntArray;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lq8/ja;->B0:Landroid/util/SparseIntArray;

    .line 39
    .line 40
    const v1, 0x7f0a0abb

    .line 41
    .line 42
    .line 43
    const/16 v2, 0xf

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a03e0

    .line 49
    .line 50
    .line 51
    const/16 v2, 0x10

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 19

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ja;->A0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/ja;->B0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x11

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v18

    .line 15
    const/16 v0, 0x10

    .line 16
    .line 17
    aget-object v0, v18, v0

    .line 18
    .line 19
    move-object v3, v0

    .line 20
    check-cast v3, Landroid/view/View;

    .line 21
    .line 22
    const/4 v0, 0x3

    .line 23
    aget-object v0, v18, v0

    .line 24
    .line 25
    check-cast v0, Landroid/widget/ImageView;

    .line 26
    .line 27
    const/16 v1, 0x8

    .line 28
    .line 29
    aget-object v1, v18, v1

    .line 30
    .line 31
    move-object v5, v1

    .line 32
    check-cast v5, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    const/4 v1, 0x7

    .line 35
    aget-object v1, v18, v1

    .line 36
    .line 37
    move-object v6, v1

    .line 38
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    aget-object v1, v18, v1

    .line 42
    .line 43
    move-object v7, v1

    .line 44
    check-cast v7, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    .line 46
    const/4 v1, 0x2

    .line 47
    aget-object v1, v18, v1

    .line 48
    .line 49
    move-object v8, v1

    .line 50
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/4 v1, 0x1

    .line 53
    aget-object v1, v18, v1

    .line 54
    .line 55
    move-object v9, v1

    .line 56
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/16 v1, 0xc

    .line 59
    .line 60
    aget-object v1, v18, v1

    .line 61
    .line 62
    move-object v10, v1

    .line 63
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    const/16 v1, 0xb

    .line 66
    .line 67
    aget-object v1, v18, v1

    .line 68
    .line 69
    move-object v11, v1

    .line 70
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    const/16 v1, 0xd

    .line 73
    .line 74
    aget-object v1, v18, v1

    .line 75
    .line 76
    move-object v12, v1

    .line 77
    check-cast v12, Landroid/widget/ImageView;

    .line 78
    .line 79
    const/16 v1, 0xa

    .line 80
    .line 81
    aget-object v1, v18, v1

    .line 82
    .line 83
    move-object v13, v1

    .line 84
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 85
    .line 86
    const/4 v1, 0x5

    .line 87
    aget-object v1, v18, v1

    .line 88
    .line 89
    move-object v14, v1

    .line 90
    check-cast v14, Lcom/google/android/material/card/MaterialCardView;

    .line 91
    .line 92
    const/4 v1, 0x6

    .line 93
    aget-object v1, v18, v1

    .line 94
    .line 95
    move-object v15, v1

    .line 96
    check-cast v15, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 97
    .line 98
    const/16 v1, 0xf

    .line 99
    .line 100
    aget-object v1, v18, v1

    .line 101
    .line 102
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 103
    .line 104
    const/4 v1, 0x4

    .line 105
    aget-object v1, v18, v1

    .line 106
    .line 107
    move-object/from16 v16, v1

    .line 108
    .line 109
    check-cast v16, Landroid/widget/Space;

    .line 110
    .line 111
    const/16 v1, 0x9

    .line 112
    .line 113
    aget-object v1, v18, v1

    .line 114
    .line 115
    move-object/from16 v17, v1

    .line 116
    .line 117
    check-cast v17, Landroid/view/TextureView;

    .line 118
    .line 119
    move-object v1, v4

    .line 120
    move-object v4, v0

    .line 121
    move-object/from16 v0, p0

    .line 122
    .line 123
    invoke-direct/range {v0 .. v17}, Lq8/ia;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/Space;Landroid/view/TextureView;)V

    .line 124
    .line 125
    .line 126
    const-wide/16 v3, -0x1

    .line 127
    .line 128
    iput-wide v3, v0, Lq8/ja;->z0:J

    .line 129
    .line 130
    const/16 v1, 0xe

    .line 131
    .line 132
    aget-object v1, v18, v1

    .line 133
    .line 134
    check-cast v1, Lq8/Rd;

    .line 135
    .line 136
    iput-object v1, v0, Lq8/ja;->y0:Lq8/Rd;

    .line 137
    .line 138
    if-eqz v1, :cond_0

    .line 139
    .line 140
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 141
    .line 142
    :cond_0
    iget-object v1, v0, Lq8/ia;->Y:Landroid/widget/ImageView;

    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v0, Lq8/ia;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 149
    .line 150
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object v1, v0, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 154
    .line 155
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iget-object v1, v0, Lq8/ia;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 159
    .line 160
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    iget-object v1, v0, Lq8/ia;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 164
    .line 165
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    iget-object v1, v0, Lq8/ia;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 169
    .line 170
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iget-object v1, v0, Lq8/ia;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 174
    .line 175
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, v0, Lq8/ia;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v1, v0, Lq8/ia;->g0:Landroid/widget/ImageView;

    .line 184
    .line 185
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    iget-object v1, v0, Lq8/ia;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 189
    .line 190
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    iget-object v1, v0, Lq8/ia;->i0:Lcom/google/android/material/card/MaterialCardView;

    .line 194
    .line 195
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iget-object v1, v0, Lq8/ia;->j0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    iget-object v1, v0, Lq8/ia;->k0:Landroid/widget/Space;

    .line 204
    .line 205
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    iget-object v1, v0, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 209
    .line 210
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    const v1, 0x7f0a02dc

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v0}, Lq8/ja;->x()V

    .line 220
    .line 221
    .line 222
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
    const/16 v1, 0x1cc

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/ia;->q0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0x1b8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/ia;->r0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0x29

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/util/List;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/ia;->v0:Ljava/util/List;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0x18a

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Ljava/lang/String;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/ia;->s0:Ljava/lang/String;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0x1a

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/String;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/ia;->o0:Ljava/lang/String;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0xac

    .line 138
    .line 139
    if-ne v1, p1, :cond_5

    .line 140
    .line 141
    check-cast p2, Ljava/lang/Boolean;

    .line 142
    .line 143
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    iput-boolean p1, p0, Lq8/ia;->x0:Z

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x20

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/ja;->z0:J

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
    const/16 v1, 0xad

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Ljava/lang/Boolean;

    .line 173
    .line 174
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 175
    .line 176
    .line 177
    move-result p1

    .line 178
    iput-boolean p1, p0, Lq8/ia;->w0:Z

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x40

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 187
    .line 188
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 189
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 193
    .line 194
    .line 195
    return v0

    .line 196
    :catchall_6
    move-exception p1

    .line 197
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 198
    throw p1

    .line 199
    :cond_6
    const/16 v1, 0x150

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Ljava/lang/Integer;

    .line 204
    .line 205
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    iput p1, p0, Lq8/ia;->u0:I

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x80

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 218
    .line 219
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 220
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 224
    .line 225
    .line 226
    return v0

    .line 227
    :catchall_7
    move-exception p1

    .line 228
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 229
    throw p1

    .line 230
    :cond_7
    const/16 v1, 0xbe

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/String;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/ia;->p0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x100

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 245
    .line 246
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 247
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 251
    .line 252
    .line 253
    return v0

    .line 254
    :catchall_8
    move-exception p1

    .line 255
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 256
    throw p1

    .line 257
    :cond_8
    const/16 v1, 0x1a1

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/String;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/ia;->m0:Ljava/lang/String;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x200

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 272
    .line 273
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 274
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 275
    .line 276
    .line 277
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 278
    .line 279
    .line 280
    return v0

    .line 281
    :catchall_9
    move-exception p1

    .line 282
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 283
    throw p1

    .line 284
    :cond_9
    const/16 v1, 0x1a0

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/String;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/ia;->n0:Ljava/lang/String;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x400

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 299
    .line 300
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 301
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 305
    .line 306
    .line 307
    return v0

    .line 308
    :catchall_a
    move-exception p1

    .line 309
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 310
    throw p1

    .line 311
    :cond_a
    const/16 v1, 0x180

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/String;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/ia;->t0:Ljava/lang/String;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/ja;->z0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x800

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/ja;->z0:J

    .line 326
    .line 327
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 328
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 332
    .line 333
    .line 334
    return v0

    .line 335
    :catchall_b
    move-exception p1

    .line 336
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 337
    throw p1

    .line 338
    :cond_b
    const/4 p0, 0x0

    .line 339
    return p0
.end method

.method public final l()V
    .locals 57

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ja;->z0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ja;->z0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/ia;->q0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/ia;->r0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/ia;->v0:Ljava/util/List;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/ia;->s0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/ia;->o0:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/ia;->x0:Z

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/ia;->w0:Z

    .line 24
    .line 25
    iget v12, v1, Lq8/ia;->u0:I

    .line 26
    .line 27
    iget-object v15, v1, Lq8/ia;->p0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/ia;->m0:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v14, v1, Lq8/ia;->n0:Ljava/lang/String;

    .line 32
    .line 33
    move-wide/from16 v24, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/ia;->t0:Ljava/lang/String;

    .line 36
    .line 37
    const-wide/16 v26, 0x1001

    .line 38
    .line 39
    and-long v16, v2, v26

    .line 40
    .line 41
    cmp-long v5, v16, v24

    .line 42
    .line 43
    const/16 v16, 0x8

    .line 44
    .line 45
    move-object/from16 v17, v0

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    invoke-static/range {v17 .. v17}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v17

    .line 53
    if-eqz v5, :cond_1

    .line 54
    .line 55
    if-eqz v17, :cond_0

    .line 56
    .line 57
    const-wide/32 v18, 0x100000

    .line 58
    .line 59
    .line 60
    :goto_0
    or-long v2, v2, v18

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    const-wide/32 v18, 0x80000

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_1
    :goto_1
    if-eqz v17, :cond_2

    .line 68
    .line 69
    move/from16 v5, v16

    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    const/4 v5, 0x0

    .line 73
    :goto_2
    const-wide/16 v28, 0x1002

    .line 74
    .line 75
    and-long v17, v2, v28

    .line 76
    .line 77
    cmp-long v17, v17, v24

    .line 78
    .line 79
    const/16 v18, 0x1

    .line 80
    .line 81
    if-eqz v17, :cond_5

    .line 82
    .line 83
    if-nez v6, :cond_3

    .line 84
    .line 85
    move/from16 v19, v18

    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_3
    const/16 v19, 0x0

    .line 89
    .line 90
    :goto_3
    if-eqz v17, :cond_6

    .line 91
    .line 92
    if-eqz v19, :cond_4

    .line 93
    .line 94
    const-wide/16 v20, 0x4000

    .line 95
    .line 96
    :goto_4
    or-long v2, v2, v20

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_4
    const-wide/16 v20, 0x2000

    .line 100
    .line 101
    goto :goto_4

    .line 102
    :cond_5
    const/16 v19, 0x0

    .line 103
    .line 104
    :cond_6
    :goto_5
    const-wide/16 v20, 0x1010

    .line 105
    .line 106
    and-long v22, v2, v20

    .line 107
    .line 108
    cmp-long v17, v22, v24

    .line 109
    .line 110
    if-eqz v17, :cond_9

    .line 111
    .line 112
    invoke-static {v9}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 113
    .line 114
    .line 115
    move-result v9

    .line 116
    const/4 v0, -0x1

    .line 117
    if-eq v9, v0, :cond_7

    .line 118
    .line 119
    move/from16 v0, v18

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_7
    const/4 v0, 0x0

    .line 123
    :goto_6
    if-eqz v17, :cond_a

    .line 124
    .line 125
    if-eqz v0, :cond_8

    .line 126
    .line 127
    const-wide/32 v30, 0x4400000

    .line 128
    .line 129
    .line 130
    :goto_7
    or-long v2, v2, v30

    .line 131
    .line 132
    goto :goto_8

    .line 133
    :cond_8
    const-wide/32 v30, 0x2200000

    .line 134
    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_9
    const/4 v0, 0x0

    .line 138
    const/4 v9, 0x0

    .line 139
    :cond_a
    :goto_8
    const-wide/16 v30, 0x1020

    .line 140
    .line 141
    and-long v32, v2, v30

    .line 142
    .line 143
    cmp-long v17, v32, v24

    .line 144
    .line 145
    if-eqz v17, :cond_d

    .line 146
    .line 147
    if-eqz v17, :cond_c

    .line 148
    .line 149
    if-eqz v10, :cond_b

    .line 150
    .line 151
    const-wide v32, 0x400000000L

    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    :goto_9
    or-long v2, v2, v32

    .line 157
    .line 158
    goto :goto_a

    .line 159
    :cond_b
    const-wide v32, 0x200000000L

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    goto :goto_9

    .line 165
    :cond_c
    :goto_a
    if-eqz v10, :cond_d

    .line 166
    .line 167
    move/from16 v10, v16

    .line 168
    .line 169
    goto :goto_b

    .line 170
    :cond_d
    const/4 v10, 0x0

    .line 171
    :goto_b
    const-wide/16 v32, 0x1040

    .line 172
    .line 173
    and-long v34, v2, v32

    .line 174
    .line 175
    cmp-long v17, v34, v24

    .line 176
    .line 177
    const-wide/32 v34, 0x800000

    .line 178
    .line 179
    .line 180
    const-wide/32 v36, 0x1000000

    .line 181
    .line 182
    .line 183
    if-eqz v17, :cond_11

    .line 184
    .line 185
    if-eqz v17, :cond_f

    .line 186
    .line 187
    if-eqz v11, :cond_e

    .line 188
    .line 189
    or-long v2, v2, v36

    .line 190
    .line 191
    goto :goto_c

    .line 192
    :cond_e
    or-long v2, v2, v34

    .line 193
    .line 194
    :cond_f
    :goto_c
    if-eqz v11, :cond_10

    .line 195
    .line 196
    move/from16 v17, v16

    .line 197
    .line 198
    goto :goto_d

    .line 199
    :cond_10
    const/16 v17, 0x0

    .line 200
    .line 201
    :goto_d
    move/from16 v56, v17

    .line 202
    .line 203
    move/from16 v17, v0

    .line 204
    .line 205
    move/from16 v0, v56

    .line 206
    .line 207
    goto :goto_e

    .line 208
    :cond_11
    move/from16 v17, v0

    .line 209
    .line 210
    const/4 v0, 0x0

    .line 211
    :goto_e
    const-wide/16 v38, 0x1080

    .line 212
    .line 213
    and-long v40, v2, v38

    .line 214
    .line 215
    cmp-long v23, v40, v24

    .line 216
    .line 217
    const/16 v40, 0x0

    .line 218
    .line 219
    move-wide/from16 v41, v2

    .line 220
    .line 221
    if-eqz v23, :cond_12

    .line 222
    .line 223
    iget-object v2, v1, Lq8/ia;->i0:Lcom/google/android/material/card/MaterialCardView;

    .line 224
    .line 225
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 226
    .line 227
    .line 228
    move-result-object v2

    .line 229
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 230
    .line 231
    .line 232
    move-result-object v3

    .line 233
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    const v12, 0x7f140243

    .line 238
    .line 239
    .line 240
    invoke-virtual {v2, v12, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    goto :goto_f

    .line 245
    :cond_12
    move-object/from16 v2, v40

    .line 246
    .line 247
    :goto_f
    const-wide/16 v43, 0x1640

    .line 248
    .line 249
    and-long v45, v41, v43

    .line 250
    .line 251
    cmp-long v3, v45, v24

    .line 252
    .line 253
    const-wide v45, 0x100000000L

    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    const-wide/16 v47, 0x1200

    .line 259
    .line 260
    if-eqz v3, :cond_1d

    .line 261
    .line 262
    and-long v49, v41, v47

    .line 263
    .line 264
    cmp-long v3, v49, v24

    .line 265
    .line 266
    if-eqz v3, :cond_16

    .line 267
    .line 268
    iget-object v12, v1, Lq8/ia;->g0:Landroid/widget/ImageView;

    .line 269
    .line 270
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 271
    .line 272
    .line 273
    move-result-object v12

    .line 274
    move/from16 v23, v3

    .line 275
    .line 276
    const v3, 0x7f140242

    .line 277
    .line 278
    .line 279
    move-object/from16 v49, v6

    .line 280
    .line 281
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 282
    .line 283
    .line 284
    move-result-object v6

    .line 285
    invoke-virtual {v12, v3, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    if-nez v13, :cond_13

    .line 290
    .line 291
    goto :goto_10

    .line 292
    :cond_13
    const/16 v18, 0x0

    .line 293
    .line 294
    :goto_10
    iget-object v6, v1, Lq8/ia;->Y:Landroid/widget/ImageView;

    .line 295
    .line 296
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 297
    .line 298
    .line 299
    move-result-object v6

    .line 300
    const v12, 0x7f140241

    .line 301
    .line 302
    .line 303
    move-object/from16 v50, v3

    .line 304
    .line 305
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    invoke-virtual {v6, v12, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    if-eqz v23, :cond_14

    .line 314
    .line 315
    if-eqz v18, :cond_15

    .line 316
    .line 317
    const-wide v51, 0x1000000000L

    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    :goto_11
    or-long v41, v41, v51

    .line 323
    .line 324
    :cond_14
    move-object v6, v3

    .line 325
    move-object/from16 v3, v50

    .line 326
    .line 327
    goto :goto_12

    .line 328
    :cond_15
    const-wide v51, 0x800000000L

    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    goto :goto_11

    .line 334
    :cond_16
    move-object/from16 v49, v6

    .line 335
    .line 336
    move-object/from16 v3, v40

    .line 337
    .line 338
    move-object v6, v3

    .line 339
    const/16 v18, 0x0

    .line 340
    .line 341
    :goto_12
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 342
    .line 343
    .line 344
    move-result v12

    .line 345
    and-long v50, v41, v47

    .line 346
    .line 347
    cmp-long v23, v50, v24

    .line 348
    .line 349
    if-eqz v23, :cond_18

    .line 350
    .line 351
    if-eqz v12, :cond_17

    .line 352
    .line 353
    const-wide/32 v50, 0x10000

    .line 354
    .line 355
    .line 356
    :goto_13
    or-long v41, v41, v50

    .line 357
    .line 358
    goto :goto_14

    .line 359
    :cond_17
    const-wide/32 v50, 0x8000

    .line 360
    .line 361
    .line 362
    goto :goto_13

    .line 363
    :cond_18
    :goto_14
    and-long v50, v41, v43

    .line 364
    .line 365
    cmp-long v23, v50, v24

    .line 366
    .line 367
    if-eqz v23, :cond_1a

    .line 368
    .line 369
    if-eqz v12, :cond_19

    .line 370
    .line 371
    or-long v41, v41, v45

    .line 372
    .line 373
    goto :goto_15

    .line 374
    :cond_19
    const-wide v50, 0x80000000L

    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    or-long v41, v41, v50

    .line 380
    .line 381
    :cond_1a
    :goto_15
    and-long v50, v41, v47

    .line 382
    .line 383
    cmp-long v23, v50, v24

    .line 384
    .line 385
    if-eqz v23, :cond_1c

    .line 386
    .line 387
    if-eqz v12, :cond_1b

    .line 388
    .line 389
    move/from16 v23, v16

    .line 390
    .line 391
    goto :goto_16

    .line 392
    :cond_1b
    const/16 v23, 0x0

    .line 393
    .line 394
    :goto_16
    move/from16 v56, v23

    .line 395
    .line 396
    move/from16 v23, v9

    .line 397
    .line 398
    move/from16 v9, v56

    .line 399
    .line 400
    goto :goto_17

    .line 401
    :cond_1c
    move/from16 v23, v9

    .line 402
    .line 403
    const/4 v9, 0x0

    .line 404
    goto :goto_17

    .line 405
    :cond_1d
    move-object/from16 v49, v6

    .line 406
    .line 407
    move/from16 v23, v9

    .line 408
    .line 409
    move-object/from16 v3, v40

    .line 410
    .line 411
    move-object v6, v3

    .line 412
    const/4 v9, 0x0

    .line 413
    const/4 v12, 0x0

    .line 414
    const/16 v18, 0x0

    .line 415
    .line 416
    :goto_17
    const-wide/16 v50, 0x1400

    .line 417
    .line 418
    and-long v52, v41, v50

    .line 419
    .line 420
    cmp-long v52, v52, v24

    .line 421
    .line 422
    if-eqz v52, :cond_21

    .line 423
    .line 424
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 425
    .line 426
    .line 427
    move-result v53

    .line 428
    if-eqz v52, :cond_1f

    .line 429
    .line 430
    if-nez v53, :cond_1e

    .line 431
    .line 432
    const-wide/32 v54, 0x10000000

    .line 433
    .line 434
    .line 435
    :goto_18
    or-long v41, v41, v54

    .line 436
    .line 437
    goto :goto_19

    .line 438
    :cond_1e
    const-wide/32 v54, 0x8000000

    .line 439
    .line 440
    .line 441
    goto :goto_18

    .line 442
    :cond_1f
    :goto_19
    if-nez v53, :cond_20

    .line 443
    .line 444
    const/16 v52, 0x0

    .line 445
    .line 446
    goto :goto_1a

    .line 447
    :cond_20
    move/from16 v52, v16

    .line 448
    .line 449
    :goto_1a
    move/from16 v56, v52

    .line 450
    .line 451
    move/from16 v52, v11

    .line 452
    .line 453
    move/from16 v11, v56

    .line 454
    .line 455
    goto :goto_1b

    .line 456
    :cond_21
    move/from16 v52, v11

    .line 457
    .line 458
    const/4 v11, 0x0

    .line 459
    const/16 v53, 0x0

    .line 460
    .line 461
    :goto_1b
    and-long v54, v41, v28

    .line 462
    .line 463
    cmp-long v54, v54, v24

    .line 464
    .line 465
    if-eqz v54, :cond_23

    .line 466
    .line 467
    if-eqz v19, :cond_22

    .line 468
    .line 469
    const-string v19, ""

    .line 470
    .line 471
    move-object/from16 v49, v19

    .line 472
    .line 473
    :cond_22
    invoke-static/range {v49 .. v49}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 474
    .line 475
    .line 476
    move-result-object v19

    .line 477
    move-object/from16 v56, v19

    .line 478
    .line 479
    move/from16 v19, v12

    .line 480
    .line 481
    move-object/from16 v12, v56

    .line 482
    .line 483
    goto :goto_1c

    .line 484
    :cond_23
    move/from16 v19, v12

    .line 485
    .line 486
    move-object/from16 v12, v40

    .line 487
    .line 488
    :goto_1c
    and-long v54, v41, v20

    .line 489
    .line 490
    cmp-long v49, v54, v24

    .line 491
    .line 492
    if-eqz v49, :cond_26

    .line 493
    .line 494
    move-object/from16 v49, v13

    .line 495
    .line 496
    const v13, 0x7f06002e

    .line 497
    .line 498
    .line 499
    move-object/from16 v54, v14

    .line 500
    .line 501
    if-eqz v17, :cond_24

    .line 502
    .line 503
    move/from16 v14, v23

    .line 504
    .line 505
    goto :goto_1d

    .line 506
    :cond_24
    iget-object v14, v1, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 507
    .line 508
    invoke-static {v14, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 509
    .line 510
    .line 511
    move-result v14

    .line 512
    :goto_1d
    if-eqz v17, :cond_25

    .line 513
    .line 514
    move/from16 v17, v14

    .line 515
    .line 516
    goto :goto_1e

    .line 517
    :cond_25
    move/from16 v17, v14

    .line 518
    .line 519
    iget-object v14, v1, Lq8/ia;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 520
    .line 521
    invoke-static {v14, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 522
    .line 523
    .line 524
    move-result v13

    .line 525
    move/from16 v23, v13

    .line 526
    .line 527
    :goto_1e
    move/from16 v14, v17

    .line 528
    .line 529
    move/from16 v13, v23

    .line 530
    .line 531
    goto :goto_1f

    .line 532
    :cond_26
    move-object/from16 v49, v13

    .line 533
    .line 534
    move-object/from16 v54, v14

    .line 535
    .line 536
    const/4 v13, 0x0

    .line 537
    const/4 v14, 0x0

    .line 538
    :goto_1f
    and-long v45, v41, v45

    .line 539
    .line 540
    cmp-long v17, v45, v24

    .line 541
    .line 542
    if-eqz v17, :cond_27

    .line 543
    .line 544
    invoke-static/range {v54 .. v54}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 545
    .line 546
    .line 547
    move-result v53

    .line 548
    :cond_27
    and-long v45, v41, v47

    .line 549
    .line 550
    cmp-long v17, v45, v24

    .line 551
    .line 552
    if-eqz v17, :cond_29

    .line 553
    .line 554
    if-eqz v18, :cond_28

    .line 555
    .line 556
    const-string v17, ""

    .line 557
    .line 558
    goto :goto_20

    .line 559
    :cond_28
    move-object/from16 v17, v49

    .line 560
    .line 561
    :goto_20
    invoke-static/range {v17 .. v17}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 562
    .line 563
    .line 564
    move-result-object v40

    .line 565
    :cond_29
    move-object/from16 v17, v15

    .line 566
    .line 567
    move-object/from16 v15, v40

    .line 568
    .line 569
    and-long v45, v41, v43

    .line 570
    .line 571
    cmp-long v18, v45, v24

    .line 572
    .line 573
    const-wide/32 v45, 0x40000000

    .line 574
    .line 575
    .line 576
    if-eqz v18, :cond_2c

    .line 577
    .line 578
    if-eqz v19, :cond_2a

    .line 579
    .line 580
    goto :goto_21

    .line 581
    :cond_2a
    const/16 v53, 0x0

    .line 582
    .line 583
    :goto_21
    if-eqz v18, :cond_2d

    .line 584
    .line 585
    if-eqz v53, :cond_2b

    .line 586
    .line 587
    or-long v41, v41, v45

    .line 588
    .line 589
    goto :goto_22

    .line 590
    :cond_2b
    const-wide/32 v18, 0x20000000

    .line 591
    .line 592
    .line 593
    or-long v41, v41, v18

    .line 594
    .line 595
    goto :goto_22

    .line 596
    :cond_2c
    const/16 v53, 0x0

    .line 597
    .line 598
    :cond_2d
    :goto_22
    and-long v18, v41, v45

    .line 599
    .line 600
    cmp-long v18, v18, v24

    .line 601
    .line 602
    if-eqz v18, :cond_2f

    .line 603
    .line 604
    and-long v18, v41, v32

    .line 605
    .line 606
    cmp-long v18, v18, v24

    .line 607
    .line 608
    if-eqz v18, :cond_2f

    .line 609
    .line 610
    if-eqz v52, :cond_2e

    .line 611
    .line 612
    or-long v41, v41, v36

    .line 613
    .line 614
    goto :goto_23

    .line 615
    :cond_2e
    or-long v41, v41, v34

    .line 616
    .line 617
    :cond_2f
    :goto_23
    and-long v18, v41, v43

    .line 618
    .line 619
    cmp-long v18, v18, v24

    .line 620
    .line 621
    if-eqz v18, :cond_34

    .line 622
    .line 623
    if-eqz v53, :cond_30

    .line 624
    .line 625
    goto :goto_24

    .line 626
    :cond_30
    const/16 v52, 0x0

    .line 627
    .line 628
    :goto_24
    if-eqz v18, :cond_32

    .line 629
    .line 630
    if-eqz v52, :cond_31

    .line 631
    .line 632
    const-wide/32 v18, 0x40000

    .line 633
    .line 634
    .line 635
    :goto_25
    or-long v41, v41, v18

    .line 636
    .line 637
    goto :goto_26

    .line 638
    :cond_31
    const-wide/32 v18, 0x20000

    .line 639
    .line 640
    .line 641
    goto :goto_25

    .line 642
    :cond_32
    :goto_26
    if-eqz v52, :cond_33

    .line 643
    .line 644
    goto :goto_27

    .line 645
    :cond_33
    const/16 v16, 0x0

    .line 646
    .line 647
    :goto_27
    move/from16 v34, v5

    .line 648
    .line 649
    move/from16 v5, v16

    .line 650
    .line 651
    goto :goto_28

    .line 652
    :cond_34
    move/from16 v34, v5

    .line 653
    .line 654
    const/4 v5, 0x0

    .line 655
    :goto_28
    const-wide/16 v18, 0x1004

    .line 656
    .line 657
    and-long v18, v41, v18

    .line 658
    .line 659
    cmp-long v16, v18, v24

    .line 660
    .line 661
    move/from16 v35, v5

    .line 662
    .line 663
    if-eqz v16, :cond_35

    .line 664
    .line 665
    iget-object v5, v1, Lq8/ja;->y0:Lq8/Rd;

    .line 666
    .line 667
    invoke-virtual {v5, v7}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 668
    .line 669
    .line 670
    :cond_35
    and-long v18, v41, v47

    .line 671
    .line 672
    cmp-long v5, v18, v24

    .line 673
    .line 674
    const/4 v7, 0x4

    .line 675
    if-eqz v5, :cond_37

    .line 676
    .line 677
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 678
    .line 679
    if-lt v5, v7, :cond_36

    .line 680
    .line 681
    iget-object v5, v1, Lq8/ia;->Y:Landroid/widget/ImageView;

    .line 682
    .line 683
    invoke-virtual {v5, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 684
    .line 685
    .line 686
    iget-object v5, v1, Lq8/ia;->g0:Landroid/widget/ImageView;

    .line 687
    .line 688
    invoke-virtual {v5, v3}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 689
    .line 690
    .line 691
    :cond_36
    iget-object v3, v1, Lq8/ia;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 692
    .line 693
    invoke-static {v3, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 694
    .line 695
    .line 696
    iget-object v3, v1, Lq8/ia;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 697
    .line 698
    invoke-virtual {v3, v9}, Landroid/view/View;->setVisibility(I)V

    .line 699
    .line 700
    .line 701
    :cond_37
    and-long v5, v41, v32

    .line 702
    .line 703
    cmp-long v3, v5, v24

    .line 704
    .line 705
    if-eqz v3, :cond_38

    .line 706
    .line 707
    iget-object v3, v1, Lq8/ia;->Y:Landroid/widget/ImageView;

    .line 708
    .line 709
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 710
    .line 711
    .line 712
    :cond_38
    and-long v5, v41, v20

    .line 713
    .line 714
    cmp-long v0, v5, v24

    .line 715
    .line 716
    if-eqz v0, :cond_39

    .line 717
    .line 718
    iget-object v0, v1, Lq8/ia;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 719
    .line 720
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 721
    .line 722
    invoke-direct {v3, v13}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 726
    .line 727
    .line 728
    iget-object v0, v1, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 729
    .line 730
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 731
    .line 732
    invoke-direct {v3, v14}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 733
    .line 734
    .line 735
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 736
    .line 737
    .line 738
    :cond_39
    const-wide/16 v5, 0x1000

    .line 739
    .line 740
    and-long v5, v41, v5

    .line 741
    .line 742
    cmp-long v0, v5, v24

    .line 743
    .line 744
    if-eqz v0, :cond_3a

    .line 745
    .line 746
    iget-object v0, v1, Lq8/ia;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 747
    .line 748
    const/4 v3, 0x0

    .line 749
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 750
    .line 751
    .line 752
    iget-object v0, v1, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 753
    .line 754
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 755
    .line 756
    .line 757
    iget-object v0, v1, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 758
    .line 759
    sget-object v3, Lcom/apple/android/music/common/CustomImageView$d;->POSITIVE_Y_BY_VIEW_HEIGHT:Lcom/apple/android/music/common/CustomImageView$d;

    .line 760
    .line 761
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/CustomImageView;->setTranslationStyle(Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 762
    .line 763
    .line 764
    :cond_3a
    const-wide/16 v5, 0x1100

    .line 765
    .line 766
    and-long v5, v41, v5

    .line 767
    .line 768
    cmp-long v0, v5, v24

    .line 769
    .line 770
    if-eqz v0, :cond_3b

    .line 771
    .line 772
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 773
    .line 774
    move-object v13, v0

    .line 775
    check-cast v13, Lq8/w0;

    .line 776
    .line 777
    iget-object v14, v1, Lq8/ia;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 778
    .line 779
    move-object/from16 v15, v17

    .line 780
    .line 781
    sget-object v17, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 782
    .line 783
    const/16 v22, 0x0

    .line 784
    .line 785
    const/16 v23, 0x0

    .line 786
    .line 787
    const/16 v16, 0x0

    .line 788
    .line 789
    const/16 v18, 0x0

    .line 790
    .line 791
    const/16 v19, 0x0

    .line 792
    .line 793
    const/16 v20, 0x0

    .line 794
    .line 795
    const/16 v21, 0x0

    .line 796
    .line 797
    move-object/from16 v0, v54

    .line 798
    .line 799
    invoke-static/range {v13 .. v23}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 800
    .line 801
    .line 802
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 803
    .line 804
    move-object v13, v3

    .line 805
    check-cast v13, Lq8/w0;

    .line 806
    .line 807
    iget-object v14, v1, Lq8/ia;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 808
    .line 809
    sget-object v21, Lq8/G0$c;->MULTIPLY_SHOWCASE:Lq8/G0$c;

    .line 810
    .line 811
    invoke-static/range {v13 .. v23}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 812
    .line 813
    .line 814
    goto :goto_29

    .line 815
    :cond_3b
    move-object/from16 v0, v54

    .line 816
    .line 817
    :goto_29
    and-long v5, v41, v50

    .line 818
    .line 819
    cmp-long v3, v5, v24

    .line 820
    .line 821
    if-eqz v3, :cond_3c

    .line 822
    .line 823
    iget-object v3, v1, Lq8/ia;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 824
    .line 825
    invoke-static {v3, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 826
    .line 827
    .line 828
    iget-object v0, v1, Lq8/ia;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 829
    .line 830
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 831
    .line 832
    .line 833
    :cond_3c
    const-wide/16 v5, 0x1800

    .line 834
    .line 835
    and-long v5, v41, v5

    .line 836
    .line 837
    cmp-long v0, v5, v24

    .line 838
    .line 839
    if-eqz v0, :cond_3d

    .line 840
    .line 841
    iget-object v0, v1, Lq8/ia;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 842
    .line 843
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 844
    .line 845
    .line 846
    :cond_3d
    const-wide/16 v3, 0x1008

    .line 847
    .line 848
    and-long v3, v41, v3

    .line 849
    .line 850
    cmp-long v0, v3, v24

    .line 851
    .line 852
    if-eqz v0, :cond_3e

    .line 853
    .line 854
    iget-object v0, v1, Lq8/ia;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 855
    .line 856
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 857
    .line 858
    .line 859
    :cond_3e
    and-long v3, v41, v30

    .line 860
    .line 861
    cmp-long v0, v3, v24

    .line 862
    .line 863
    if-eqz v0, :cond_3f

    .line 864
    .line 865
    iget-object v0, v1, Lq8/ia;->g0:Landroid/widget/ImageView;

    .line 866
    .line 867
    invoke-virtual {v0, v10}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 868
    .line 869
    .line 870
    :cond_3f
    and-long v3, v41, v28

    .line 871
    .line 872
    cmp-long v0, v3, v24

    .line 873
    .line 874
    if-eqz v0, :cond_40

    .line 875
    .line 876
    iget-object v0, v1, Lq8/ia;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 877
    .line 878
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 879
    .line 880
    .line 881
    :cond_40
    and-long v3, v41, v38

    .line 882
    .line 883
    cmp-long v0, v3, v24

    .line 884
    .line 885
    if-eqz v0, :cond_41

    .line 886
    .line 887
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 888
    .line 889
    if-lt v0, v7, :cond_41

    .line 890
    .line 891
    iget-object v0, v1, Lq8/ia;->i0:Lcom/google/android/material/card/MaterialCardView;

    .line 892
    .line 893
    invoke-virtual {v0, v2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 894
    .line 895
    .line 896
    :cond_41
    and-long v2, v41, v43

    .line 897
    .line 898
    cmp-long v0, v2, v24

    .line 899
    .line 900
    if-eqz v0, :cond_42

    .line 901
    .line 902
    iget-object v0, v1, Lq8/ia;->k0:Landroid/widget/Space;

    .line 903
    .line 904
    move/from16 v2, v35

    .line 905
    .line 906
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 907
    .line 908
    .line 909
    :cond_42
    and-long v2, v41, v26

    .line 910
    .line 911
    cmp-long v0, v2, v24

    .line 912
    .line 913
    if-eqz v0, :cond_43

    .line 914
    .line 915
    iget-object v0, v1, Lq8/ia;->l0:Landroid/view/TextureView;

    .line 916
    .line 917
    move/from16 v5, v34

    .line 918
    .line 919
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 920
    .line 921
    .line 922
    :cond_43
    iget-object v0, v1, Lq8/ja;->y0:Lq8/Rd;

    .line 923
    .line 924
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 925
    .line 926
    .line 927
    return-void

    .line 928
    :catchall_0
    move-exception v0

    .line 929
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 930
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ja;->z0:J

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
    iget-object p0, p0, Lq8/ja;->y0:Lq8/Rd;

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
    const-wide/16 v0, 0x1000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ja;->z0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/ja;->y0:Lq8/Rd;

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

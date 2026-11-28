.class public final Lq8/ga;
.super Lq8/fa;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final v0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:Lcom/google/android/material/card/MaterialCardView;

.field public final p0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final q0:LU8/b;

.field public final r0:LU8/b;

.field public final s0:LU8/c;

.field public final t0:LU8/b;

.field public u0:J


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
    sput-object v0, Lq8/ga;->v0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a094f

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xc

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a030c

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0ae4

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xe

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a03e0

    .line 33
    .line 34
    .line 35
    const/16 v2, 0xf

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 21

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ga;->v0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x10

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
    move-result-object v17

    .line 14
    const/16 v0, 0xd

    .line 15
    .line 16
    aget-object v0, v17, v0

    .line 17
    .line 18
    check-cast v0, Landroid/view/View;

    .line 19
    .line 20
    const/16 v1, 0xf

    .line 21
    .line 22
    aget-object v1, v17, v1

    .line 23
    .line 24
    check-cast v1, Landroid/view/View;

    .line 25
    .line 26
    const/4 v5, 0x2

    .line 27
    aget-object v6, v17, v5

    .line 28
    .line 29
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v7, 0x7

    .line 32
    aget-object v7, v17, v7

    .line 33
    .line 34
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    const/4 v8, 0x6

    .line 37
    aget-object v8, v17, v8

    .line 38
    .line 39
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 40
    .line 41
    const/4 v9, 0x0

    .line 42
    aget-object v9, v17, v9

    .line 43
    .line 44
    check-cast v9, Landroid/view/View;

    .line 45
    .line 46
    const/4 v10, 0x3

    .line 47
    aget-object v11, v17, v10

    .line 48
    .line 49
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    const/4 v12, 0x1

    .line 52
    aget-object v13, v17, v12

    .line 53
    .line 54
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    const/16 v14, 0xa

    .line 57
    .line 58
    aget-object v14, v17, v14

    .line 59
    .line 60
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 61
    .line 62
    const/16 v15, 0x9

    .line 63
    .line 64
    aget-object v15, v17, v15

    .line 65
    .line 66
    check-cast v15, Lcom/apple/android/music/common/views/CustomTextView;

    .line 67
    .line 68
    const/16 v16, 0xb

    .line 69
    .line 70
    aget-object v16, v17, v16

    .line 71
    .line 72
    check-cast v16, Landroid/widget/ImageView;

    .line 73
    .line 74
    const/16 v18, 0x8

    .line 75
    .line 76
    aget-object v18, v17, v18

    .line 77
    .line 78
    check-cast v18, Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    const/16 v19, 0xc

    .line 81
    .line 82
    aget-object v19, v17, v19

    .line 83
    .line 84
    check-cast v19, Landroidx/constraintlayout/widget/Guideline;

    .line 85
    .line 86
    const/16 v19, 0xe

    .line 87
    .line 88
    aget-object v19, v17, v19

    .line 89
    .line 90
    check-cast v19, Landroid/widget/Space;

    .line 91
    .line 92
    move/from16 v19, v12

    .line 93
    .line 94
    move-object v12, v15

    .line 95
    const/4 v15, 0x0

    .line 96
    move/from16 v20, v10

    .line 97
    .line 98
    move-object v10, v13

    .line 99
    move-object/from16 v13, v16

    .line 100
    .line 101
    const/16 v16, 0x0

    .line 102
    .line 103
    move-object v3, v4

    .line 104
    move-object v4, v1

    .line 105
    move-object v1, v3

    .line 106
    move-object v3, v0

    .line 107
    move-object v5, v6

    .line 108
    move-object v6, v7

    .line 109
    move-object v7, v8

    .line 110
    move-object v8, v9

    .line 111
    move-object v9, v11

    .line 112
    move-object v11, v14

    .line 113
    move-object/from16 v14, v18

    .line 114
    .line 115
    move-object/from16 v0, p0

    .line 116
    .line 117
    invoke-direct/range {v0 .. v16}, Lq8/fa;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 118
    .line 119
    .line 120
    const-wide/16 v3, -0x1

    .line 121
    .line 122
    iput-wide v3, v0, Lq8/ga;->u0:J

    .line 123
    .line 124
    const-class v1, Lq8/w0;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 127
    .line 128
    .line 129
    const/4 v1, 0x4

    .line 130
    aget-object v3, v17, v1

    .line 131
    .line 132
    check-cast v3, Lcom/google/android/material/card/MaterialCardView;

    .line 133
    .line 134
    iput-object v3, v0, Lq8/ga;->o0:Lcom/google/android/material/card/MaterialCardView;

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    const/4 v3, 0x5

    .line 141
    aget-object v3, v17, v3

    .line 142
    .line 143
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 144
    .line 145
    iput-object v3, v0, Lq8/ga;->p0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 146
    .line 147
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v3, v0, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v3, v0, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 156
    .line 157
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iget-object v3, v0, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 161
    .line 162
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iget-object v3, v0, Lq8/fa;->c0:Landroid/view/View;

    .line 166
    .line 167
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    iget-object v3, v0, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 171
    .line 172
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v3, v0, Lq8/fa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 176
    .line 177
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    iget-object v3, v0, Lq8/fa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    iget-object v3, v0, Lq8/fa;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 186
    .line 187
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object v3, v0, Lq8/fa;->h0:Landroid/widget/ImageView;

    .line 191
    .line 192
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    iget-object v3, v0, Lq8/fa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    invoke-virtual {v3, v4}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    const v3, 0x7f0a02dc

    .line 201
    .line 202
    .line 203
    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    new-instance v2, LU8/b;

    .line 207
    .line 208
    const/4 v3, 0x1

    .line 209
    invoke-direct {v2, v0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 210
    .line 211
    .line 212
    iput-object v2, v0, Lq8/ga;->q0:LU8/b;

    .line 213
    .line 214
    new-instance v2, LU8/b;

    .line 215
    .line 216
    const/4 v3, 0x2

    .line 217
    invoke-direct {v2, v0, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 218
    .line 219
    .line 220
    iput-object v2, v0, Lq8/ga;->r0:LU8/b;

    .line 221
    .line 222
    new-instance v2, LU8/c;

    .line 223
    .line 224
    const/4 v3, 0x3

    .line 225
    invoke-direct {v2, v0, v3}, LU8/c;-><init>(LU8/c$a;I)V

    .line 226
    .line 227
    .line 228
    iput-object v2, v0, Lq8/ga;->s0:LU8/c;

    .line 229
    .line 230
    new-instance v2, LU8/b;

    .line 231
    .line 232
    invoke-direct {v2, v0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 233
    .line 234
    .line 235
    iput-object v2, v0, Lq8/ga;->t0:LU8/b;

    .line 236
    .line 237
    invoke-virtual {v0}, Lq8/ga;->x()V

    .line 238
    .line 239
    .line 240
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/RadioShow;

    .line 8
    .line 9
    if-nez p2, :cond_1

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/ga;->u0:J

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
    const/16 p1, 0x44

    .line 25
    .line 26
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x20

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/ga;->u0:J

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
    const/16 p1, 0x1b9

    .line 42
    .line 43
    if-ne p2, p1, :cond_3

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x40

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/ga;->u0:J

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
    const/16 p1, 0x6c

    .line 59
    .line 60
    if-ne p2, p1, :cond_5

    .line 61
    .line 62
    monitor-enter p0

    .line 63
    :try_start_3
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 64
    .line 65
    const-wide/16 v1, 0x80

    .line 66
    .line 67
    or-long/2addr p1, v1

    .line 68
    iput-wide p1, p0, Lq8/ga;->u0:J

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return v0

    .line 72
    :catchall_3
    move-exception p1

    .line 73
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 74
    throw p1

    .line 75
    :cond_4
    check-cast p3, Lcom/apple/android/music/common/y0;

    .line 76
    .line 77
    if-nez p2, :cond_5

    .line 78
    .line 79
    monitor-enter p0

    .line 80
    :try_start_4
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 81
    .line 82
    const-wide/16 v1, 0x1

    .line 83
    .line 84
    or-long/2addr p1, v1

    .line 85
    iput-wide p1, p0, Lq8/ga;->u0:J

    .line 86
    .line 87
    monitor-exit p0

    .line 88
    return v0

    .line 89
    :catchall_4
    move-exception p1

    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 91
    throw p1

    .line 92
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 93
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget v0, p0, Lq8/fa;->n0:I

    .line 14
    .line 15
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 16
    .line 17
    if-eqz p2, :cond_3

    .line 18
    .line 19
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_1
    iget-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 24
    .line 25
    iget v0, p0, Lq8/fa;->n0:I

    .line 26
    .line 27
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 28
    .line 29
    if-eqz p2, :cond_3

    .line 30
    .line 31
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :cond_2
    iget-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 36
    .line 37
    iget v0, p0, Lq8/fa;->n0:I

    .line 38
    .line 39
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 40
    .line 41
    if-eqz p2, :cond_3

    .line 42
    .line 43
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 44
    .line 45
    .line 46
    :cond_3
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/fa;->n0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/16 v0, 0x126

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
    check-cast p2, Lcom/apple/android/music/common/y0;

    .line 18
    .line 19
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 20
    .line 21
    .line 22
    iput-object p2, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 26
    .line 27
    const-wide/16 v3, 0x1

    .line 28
    .line 29
    or-long/2addr p1, v3

    .line 30
    iput-wide p1, p0, Lq8/ga;->u0:J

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
    const/16 v2, 0x150

    .line 44
    .line 45
    if-ne v2, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lq8/fa;->n0:I

    .line 54
    .line 55
    monitor-enter p0

    .line 56
    :try_start_2
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 57
    .line 58
    const-wide/16 v3, 0x8

    .line 59
    .line 60
    or-long/2addr p1, v3

    .line 61
    iput-wide p1, p0, Lq8/ga;->u0:J

    .line 62
    .line 63
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 64
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 68
    .line 69
    .line 70
    return v1

    .line 71
    :catchall_1
    move-exception p1

    .line 72
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 73
    throw p1

    .line 74
    :cond_2
    const/16 v2, 0x5f

    .line 75
    .line 76
    if-ne v2, p1, :cond_3

    .line 77
    .line 78
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 79
    .line 80
    iput-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 81
    .line 82
    monitor-enter p0

    .line 83
    :try_start_4
    iget-wide p1, p0, Lq8/ga;->u0:J

    .line 84
    .line 85
    const-wide/16 v3, 0x10

    .line 86
    .line 87
    or-long/2addr p1, v3

    .line 88
    iput-wide p1, p0, Lq8/ga;->u0:J

    .line 89
    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 91
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 95
    .line 96
    .line 97
    return v1

    .line 98
    :catchall_2
    move-exception p1

    .line 99
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 100
    throw p1

    .line 101
    :cond_3
    return v0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ga;->u0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ga;->u0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 12
    .line 13
    iget v6, v1, Lq8/fa;->n0:I

    .line 14
    .line 15
    const-wide/16 v7, 0x1e3

    .line 16
    .line 17
    and-long/2addr v7, v2

    .line 18
    cmp-long v7, v7, v4

    .line 19
    .line 20
    const-wide/16 v10, 0x101

    .line 21
    .line 22
    const/4 v13, 0x0

    .line 23
    if-eqz v7, :cond_8

    .line 24
    .line 25
    and-long v14, v2, v10

    .line 26
    .line 27
    cmp-long v7, v14, v4

    .line 28
    .line 29
    const/4 v14, 0x1

    .line 30
    if-eqz v7, :cond_7

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getSubTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v15

    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v16

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v17

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object v15, v13

    .line 48
    move-object/from16 v16, v15

    .line 49
    .line 50
    move-object/from16 v17, v16

    .line 51
    .line 52
    :goto_0
    invoke-static {v15}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 53
    .line 54
    .line 55
    move-result v18

    .line 56
    move-wide/from16 v19, v4

    .line 57
    .line 58
    iget-object v4, v1, Lq8/fa;->h0:Landroid/widget/ImageView;

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    const v5, 0x7f140242

    .line 65
    .line 66
    .line 67
    const-wide/16 v21, 0x123

    .line 68
    .line 69
    filled-new-array/range {v16 .. v16}, [Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    iget-object v5, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    const v8, 0x7f140241

    .line 84
    .line 85
    .line 86
    filled-new-array/range {v16 .. v16}, [Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v9

    .line 90
    invoke-virtual {v5, v8, v9}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-static/range {v17 .. v17}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    const/4 v9, -0x1

    .line 99
    if-eq v8, v9, :cond_1

    .line 100
    .line 101
    move v9, v14

    .line 102
    goto :goto_1

    .line 103
    :cond_1
    const/4 v9, 0x0

    .line 104
    :goto_1
    if-eqz v7, :cond_3

    .line 105
    .line 106
    if-nez v18, :cond_2

    .line 107
    .line 108
    const-wide/16 v16, 0x1000

    .line 109
    .line 110
    :goto_2
    or-long v2, v2, v16

    .line 111
    .line 112
    goto :goto_3

    .line 113
    :cond_2
    const-wide/16 v16, 0x800

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_3
    :goto_3
    and-long v16, v2, v10

    .line 117
    .line 118
    cmp-long v7, v16, v19

    .line 119
    .line 120
    if-eqz v7, :cond_5

    .line 121
    .line 122
    if-eqz v9, :cond_4

    .line 123
    .line 124
    const-wide/16 v16, 0x4400

    .line 125
    .line 126
    :goto_4
    or-long v2, v2, v16

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_4
    const-wide/16 v16, 0x2200

    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_5
    :goto_5
    if-nez v18, :cond_6

    .line 133
    .line 134
    const/4 v7, 0x0

    .line 135
    goto :goto_6

    .line 136
    :cond_6
    const/16 v7, 0x8

    .line 137
    .line 138
    goto :goto_6

    .line 139
    :cond_7
    move-wide/from16 v19, v4

    .line 140
    .line 141
    const-wide/16 v21, 0x123

    .line 142
    .line 143
    move-object v4, v13

    .line 144
    move-object v5, v4

    .line 145
    move-object v15, v5

    .line 146
    const/4 v7, 0x0

    .line 147
    const/4 v8, 0x0

    .line 148
    const/4 v9, 0x0

    .line 149
    :goto_6
    invoke-virtual {v1, v14, v13}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 150
    .line 151
    .line 152
    and-long v16, v2, v21

    .line 153
    .line 154
    cmp-long v16, v16, v19

    .line 155
    .line 156
    if-eqz v16, :cond_9

    .line 157
    .line 158
    if-eqz v16, :cond_a

    .line 159
    .line 160
    const-wide/32 v16, 0x10000

    .line 161
    .line 162
    .line 163
    or-long v2, v2, v16

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_8
    move-wide/from16 v19, v4

    .line 167
    .line 168
    const-wide/16 v21, 0x123

    .line 169
    .line 170
    move-object v4, v13

    .line 171
    move-object v5, v4

    .line 172
    move-object v15, v5

    .line 173
    const/4 v7, 0x0

    .line 174
    const/4 v8, 0x0

    .line 175
    const/4 v9, 0x0

    .line 176
    :cond_9
    const/4 v14, 0x0

    .line 177
    :cond_a
    :goto_7
    const-wide/16 v16, 0x108

    .line 178
    .line 179
    and-long v16, v2, v16

    .line 180
    .line 181
    cmp-long v16, v16, v19

    .line 182
    .line 183
    move-wide/from16 v17, v10

    .line 184
    .line 185
    if-eqz v16, :cond_b

    .line 186
    .line 187
    iget-object v10, v1, Lq8/ga;->o0:Lcom/google/android/material/card/MaterialCardView;

    .line 188
    .line 189
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 190
    .line 191
    .line 192
    move-result-object v10

    .line 193
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v6

    .line 201
    const v11, 0x7f140243

    .line 202
    .line 203
    .line 204
    invoke-virtual {v10, v11, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    goto :goto_8

    .line 209
    :cond_b
    move-object v6, v13

    .line 210
    :goto_8
    and-long v10, v2, v17

    .line 211
    .line 212
    cmp-long v10, v10, v19

    .line 213
    .line 214
    if-eqz v10, :cond_e

    .line 215
    .line 216
    const v11, 0x7f06002e

    .line 217
    .line 218
    .line 219
    if-eqz v9, :cond_c

    .line 220
    .line 221
    move v13, v8

    .line 222
    goto :goto_9

    .line 223
    :cond_c
    iget-object v13, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 224
    .line 225
    invoke-static {v13, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 226
    .line 227
    .line 228
    move-result v13

    .line 229
    :goto_9
    if-eqz v9, :cond_d

    .line 230
    .line 231
    goto :goto_a

    .line 232
    :cond_d
    iget-object v8, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 233
    .line 234
    invoke-static {v8, v11}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    goto :goto_a

    .line 239
    :cond_e
    const/4 v8, 0x0

    .line 240
    const/4 v13, 0x0

    .line 241
    :goto_a
    and-long v21, v2, v21

    .line 242
    .line 243
    cmp-long v9, v21, v19

    .line 244
    .line 245
    if-eqz v9, :cond_10

    .line 246
    .line 247
    if-eqz v14, :cond_f

    .line 248
    .line 249
    const-string v11, ""

    .line 250
    .line 251
    goto :goto_b

    .line 252
    :cond_f
    const/4 v11, 0x0

    .line 253
    :goto_b
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 254
    .line 255
    .line 256
    move-result-object v11

    .line 257
    goto :goto_c

    .line 258
    :cond_10
    const/4 v11, 0x0

    .line 259
    :goto_c
    const/4 v14, 0x4

    .line 260
    if-eqz v16, :cond_11

    .line 261
    .line 262
    sget v12, Landroidx/databinding/ViewDataBinding;->L:I

    .line 263
    .line 264
    if-lt v12, v14, :cond_11

    .line 265
    .line 266
    iget-object v12, v1, Lq8/ga;->o0:Lcom/google/android/material/card/MaterialCardView;

    .line 267
    .line 268
    invoke-virtual {v12, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 269
    .line 270
    .line 271
    :cond_11
    const-wide/16 v21, 0x100

    .line 272
    .line 273
    and-long v21, v2, v21

    .line 274
    .line 275
    cmp-long v6, v21, v19

    .line 276
    .line 277
    if-eqz v6, :cond_12

    .line 278
    .line 279
    iget-object v6, v1, Lq8/ga;->p0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 280
    .line 281
    iget-object v12, v1, Lq8/ga;->r0:LU8/b;

    .line 282
    .line 283
    invoke-virtual {v6, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 284
    .line 285
    .line 286
    iget-object v6, v1, Lq8/ga;->p0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 287
    .line 288
    iget-object v12, v1, Lq8/ga;->s0:LU8/c;

    .line 289
    .line 290
    invoke-virtual {v6, v12}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 291
    .line 292
    .line 293
    iget-object v6, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 294
    .line 295
    iget-object v12, v1, Lq8/ga;->q0:LU8/b;

    .line 296
    .line 297
    invoke-virtual {v6, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 298
    .line 299
    .line 300
    iget-object v6, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 301
    .line 302
    const/4 v12, 0x0

    .line 303
    invoke-virtual {v6, v12}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 304
    .line 305
    .line 306
    iget-object v6, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 307
    .line 308
    invoke-virtual {v6, v12}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 309
    .line 310
    .line 311
    iget-object v6, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 312
    .line 313
    sget-object v12, Lcom/apple/android/music/common/CustomImageView$d;->POSITIVE_Y_BY_VIEW_HEIGHT:Lcom/apple/android/music/common/CustomImageView$d;

    .line 314
    .line 315
    invoke-virtual {v6, v12}, Lcom/apple/android/music/common/CustomImageView;->setTranslationStyle(Lcom/apple/android/music/common/CustomImageView$d;)V

    .line 316
    .line 317
    .line 318
    iget-object v6, v1, Lq8/fa;->h0:Landroid/widget/ImageView;

    .line 319
    .line 320
    iget-object v12, v1, Lq8/ga;->t0:LU8/b;

    .line 321
    .line 322
    invoke-virtual {v6, v12}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 323
    .line 324
    .line 325
    :cond_12
    if-eqz v10, :cond_14

    .line 326
    .line 327
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 328
    .line 329
    if-lt v6, v14, :cond_13

    .line 330
    .line 331
    iget-object v6, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 332
    .line 333
    invoke-virtual {v6, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 334
    .line 335
    .line 336
    iget-object v5, v1, Lq8/fa;->h0:Landroid/widget/ImageView;

    .line 337
    .line 338
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 339
    .line 340
    .line 341
    :cond_13
    iget-object v4, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 342
    .line 343
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 344
    .line 345
    invoke-direct {v5, v13}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {v4, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 349
    .line 350
    .line 351
    iget-object v4, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 352
    .line 353
    new-instance v5, Landroid/graphics/drawable/ColorDrawable;

    .line 354
    .line 355
    invoke-direct {v5, v8}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v4, v5}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 359
    .line 360
    .line 361
    iget-object v4, v1, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 362
    .line 363
    invoke-static {v4, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 364
    .line 365
    .line 366
    iget-object v4, v1, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 367
    .line 368
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 369
    .line 370
    .line 371
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 372
    .line 373
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 374
    .line 375
    .line 376
    move-result-object v4

    .line 377
    iget-object v5, v1, Lq8/fa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 378
    .line 379
    invoke-virtual {v4, v5, v0}, Lq8/W2;->M(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 380
    .line 381
    .line 382
    :cond_14
    const-wide/16 v4, 0x103

    .line 383
    .line 384
    and-long/2addr v4, v2

    .line 385
    cmp-long v0, v4, v19

    .line 386
    .line 387
    if-eqz v0, :cond_15

    .line 388
    .line 389
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 390
    .line 391
    move-object/from16 v21, v0

    .line 392
    .line 393
    check-cast v21, Lq8/w0;

    .line 394
    .line 395
    iget-object v0, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 396
    .line 397
    sget-object v25, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 398
    .line 399
    const/16 v28, 0x0

    .line 400
    .line 401
    const/16 v29, 0x0

    .line 402
    .line 403
    const/16 v23, 0x0

    .line 404
    .line 405
    const/16 v24, 0x0

    .line 406
    .line 407
    const/16 v26, 0x0

    .line 408
    .line 409
    const/16 v27, 0x0

    .line 410
    .line 411
    const/16 v30, 0x0

    .line 412
    .line 413
    const/16 v31, 0x0

    .line 414
    .line 415
    move-object/from16 v22, v0

    .line 416
    .line 417
    invoke-static/range {v21 .. v31}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 418
    .line 419
    .line 420
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 421
    .line 422
    move-object/from16 v22, v0

    .line 423
    .line 424
    check-cast v22, Lq8/w0;

    .line 425
    .line 426
    iget-object v0, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 427
    .line 428
    sget-object v30, Lq8/G0$c;->MULTIPLY_SHOWCASE:Lq8/G0$c;

    .line 429
    .line 430
    move-object/from16 v26, v25

    .line 431
    .line 432
    const/16 v25, 0x0

    .line 433
    .line 434
    const/16 v31, 0x0

    .line 435
    .line 436
    const/16 v32, 0x0

    .line 437
    .line 438
    move-object/from16 v24, v23

    .line 439
    .line 440
    move-object/from16 v23, v0

    .line 441
    .line 442
    invoke-static/range {v22 .. v32}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 443
    .line 444
    .line 445
    :cond_15
    const-wide/16 v4, 0x183

    .line 446
    .line 447
    and-long/2addr v4, v2

    .line 448
    cmp-long v0, v4, v19

    .line 449
    .line 450
    if-eqz v0, :cond_16

    .line 451
    .line 452
    iget-object v0, v1, Lq8/fa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 453
    .line 454
    const/4 v4, 0x0

    .line 455
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 456
    .line 457
    .line 458
    goto :goto_d

    .line 459
    :cond_16
    const/4 v4, 0x0

    .line 460
    :goto_d
    const-wide/16 v5, 0x143

    .line 461
    .line 462
    and-long/2addr v2, v5

    .line 463
    cmp-long v0, v2, v19

    .line 464
    .line 465
    if-eqz v0, :cond_17

    .line 466
    .line 467
    iget-object v0, v1, Lq8/fa;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 468
    .line 469
    invoke-static {v0, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 470
    .line 471
    .line 472
    :cond_17
    if-eqz v9, :cond_18

    .line 473
    .line 474
    iget-object v0, v1, Lq8/fa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 475
    .line 476
    invoke-static {v0, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 477
    .line 478
    .line 479
    :cond_18
    return-void

    .line 480
    :catchall_0
    move-exception v0

    .line 481
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 482
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ga;->u0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ga;->u0:J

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

.class public final Lq8/ha;
.super Lq8/fa;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final t0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final p0:LU8/b;

.field public final q0:LU8/c;

.field public final r0:LU8/b;

.field public s0:J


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
    sput-object v0, Lq8/ha;->t0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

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
    const v1, 0x7f0a03e0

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
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 21

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ha;->t0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xe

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
    const/16 v0, 0xc

    .line 15
    .line 16
    aget-object v0, v17, v0

    .line 17
    .line 18
    check-cast v0, Landroid/view/View;

    .line 19
    .line 20
    const/16 v1, 0xd

    .line 21
    .line 22
    aget-object v1, v17, v1

    .line 23
    .line 24
    check-cast v1, Landroid/view/View;

    .line 25
    .line 26
    const/16 v5, 0xb

    .line 27
    .line 28
    aget-object v5, v17, v5

    .line 29
    .line 30
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    const/4 v6, 0x7

    .line 33
    aget-object v6, v17, v6

    .line 34
    .line 35
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 36
    .line 37
    const/4 v7, 0x6

    .line 38
    aget-object v7, v17, v7

    .line 39
    .line 40
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 41
    .line 42
    const/4 v8, 0x0

    .line 43
    aget-object v8, v17, v8

    .line 44
    .line 45
    check-cast v8, Landroid/view/View;

    .line 46
    .line 47
    const/4 v9, 0x3

    .line 48
    aget-object v10, v17, v9

    .line 49
    .line 50
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/4 v11, 0x2

    .line 53
    aget-object v12, v17, v11

    .line 54
    .line 55
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    const/16 v13, 0xa

    .line 58
    .line 59
    aget-object v13, v17, v13

    .line 60
    .line 61
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    const/16 v14, 0x9

    .line 64
    .line 65
    aget-object v14, v17, v14

    .line 66
    .line 67
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    const/16 v15, 0x8

    .line 70
    .line 71
    aget-object v15, v17, v15

    .line 72
    .line 73
    check-cast v15, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    const/16 v16, 0x4

    .line 76
    .line 77
    aget-object v16, v17, v16

    .line 78
    .line 79
    check-cast v16, Lcom/google/android/material/card/MaterialCardView;

    .line 80
    .line 81
    move-object/from16 v18, v13

    .line 82
    .line 83
    const/4 v13, 0x1

    .line 84
    aget-object v19, v17, v13

    .line 85
    .line 86
    check-cast v19, Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    move/from16 v20, v13

    .line 89
    .line 90
    const/4 v13, 0x0

    .line 91
    move-object v3, v4

    .line 92
    move-object v4, v1

    .line 93
    move-object v1, v3

    .line 94
    move-object v3, v0

    .line 95
    move-object v9, v10

    .line 96
    move-object v10, v12

    .line 97
    move-object v12, v14

    .line 98
    move-object v14, v15

    .line 99
    move-object/from16 v15, v16

    .line 100
    .line 101
    move-object/from16 v11, v18

    .line 102
    .line 103
    move-object/from16 v16, v19

    .line 104
    .line 105
    move-object/from16 v0, p0

    .line 106
    .line 107
    invoke-direct/range {v0 .. v16}, Lq8/fa;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 108
    .line 109
    .line 110
    const-wide/16 v3, -0x1

    .line 111
    .line 112
    iput-wide v3, v0, Lq8/ha;->s0:J

    .line 113
    .line 114
    const-class v1, Lq8/w0;

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 117
    .line 118
    .line 119
    const/4 v1, 0x5

    .line 120
    aget-object v1, v17, v1

    .line 121
    .line 122
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 123
    .line 124
    iput-object v1, v0, Lq8/ha;->o0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, v0, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 131
    .line 132
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v1, v0, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 136
    .line 137
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    iget-object v1, v0, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 141
    .line 142
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, v0, Lq8/fa;->c0:Landroid/view/View;

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 151
    .line 152
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v1, v0, Lq8/fa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 156
    .line 157
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v0, Lq8/fa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 161
    .line 162
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iget-object v1, v0, Lq8/fa;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    iget-object v1, v0, Lq8/fa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 171
    .line 172
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    iget-object v1, v0, Lq8/fa;->j0:Lcom/google/android/material/card/MaterialCardView;

    .line 176
    .line 177
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    iget-object v1, v0, Lq8/fa;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 181
    .line 182
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    const v1, 0x7f0a02dc

    .line 186
    .line 187
    .line 188
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    new-instance v1, LU8/b;

    .line 192
    .line 193
    const/4 v2, 0x1

    .line 194
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 195
    .line 196
    .line 197
    iput-object v1, v0, Lq8/ha;->p0:LU8/b;

    .line 198
    .line 199
    new-instance v1, LU8/c;

    .line 200
    .line 201
    const/4 v2, 0x2

    .line 202
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 203
    .line 204
    .line 205
    iput-object v1, v0, Lq8/ha;->q0:LU8/c;

    .line 206
    .line 207
    new-instance v1, LU8/b;

    .line 208
    .line 209
    const/4 v2, 0x3

    .line 210
    invoke-direct {v1, v0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 211
    .line 212
    .line 213
    iput-object v1, v0, Lq8/ha;->r0:LU8/b;

    .line 214
    .line 215
    invoke-virtual {v0}, Lq8/ha;->x()V

    .line 216
    .line 217
    .line 218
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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x20

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x40

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 64
    .line 65
    const-wide/16 v1, 0x80

    .line 66
    .line 67
    or-long/2addr p1, v1

    .line 68
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 81
    .line 82
    const-wide/16 v1, 0x1

    .line 83
    .line 84
    or-long/2addr p1, v1

    .line 85
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/fa;->n0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/fa;->m0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/fa;->n0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/fa;->l0:Lcom/apple/android/music/common/y0;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    :cond_2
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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 26
    .line 27
    const-wide/16 v3, 0x1

    .line 28
    .line 29
    or-long/2addr p1, v3

    .line 30
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 57
    .line 58
    const-wide/16 v3, 0x8

    .line 59
    .line 60
    or-long/2addr p1, v3

    .line 61
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    iget-wide p1, p0, Lq8/ha;->s0:J

    .line 84
    .line 85
    const-wide/16 v3, 0x10

    .line 86
    .line 87
    or-long/2addr p1, v3

    .line 88
    iput-wide p1, p0, Lq8/ha;->s0:J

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
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ha;->s0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ha;->s0:J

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
    const-wide/16 v11, 0x101

    .line 21
    .line 22
    const/4 v14, 0x0

    .line 23
    if-eqz v7, :cond_d

    .line 24
    .line 25
    and-long v15, v2, v11

    .line 26
    .line 27
    cmp-long v7, v15, v4

    .line 28
    .line 29
    const/4 v15, 0x1

    .line 30
    if-eqz v7, :cond_9

    .line 31
    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getSubTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v16

    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v17

    .line 42
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseCollectionItemView;->getArtworkBGColor()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v18

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move-object/from16 v16, v14

    .line 48
    .line 49
    move-object/from16 v17, v16

    .line 50
    .line 51
    move-object/from16 v18, v17

    .line 52
    .line 53
    :goto_0
    invoke-static/range {v16 .. v16}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v19

    .line 57
    move-wide/from16 v20, v4

    .line 58
    .line 59
    iget-object v4, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    const v5, 0x7f140241

    .line 66
    .line 67
    .line 68
    const-wide/16 v22, 0x123

    .line 69
    .line 70
    filled-new-array/range {v17 .. v17}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static/range {v18 .. v18}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    if-eqz v7, :cond_2

    .line 83
    .line 84
    if-eqz v19, :cond_1

    .line 85
    .line 86
    const-wide/16 v7, 0x4000

    .line 87
    .line 88
    :goto_1
    or-long/2addr v2, v7

    .line 89
    goto :goto_2

    .line 90
    :cond_1
    const-wide/16 v7, 0x2000

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    :goto_2
    const/16 v7, 0x8

    .line 94
    .line 95
    if-eqz v19, :cond_3

    .line 96
    .line 97
    const/4 v8, 0x4

    .line 98
    goto :goto_3

    .line 99
    :cond_3
    move v8, v7

    .line 100
    :goto_3
    const/4 v9, -0x1

    .line 101
    if-eq v5, v9, :cond_4

    .line 102
    .line 103
    move v9, v15

    .line 104
    goto :goto_4

    .line 105
    :cond_4
    const/4 v9, 0x0

    .line 106
    :goto_4
    and-long v17, v2, v11

    .line 107
    .line 108
    cmp-long v17, v17, v20

    .line 109
    .line 110
    if-eqz v17, :cond_6

    .line 111
    .line 112
    if-nez v19, :cond_5

    .line 113
    .line 114
    const-wide/16 v17, 0x1000

    .line 115
    .line 116
    :goto_5
    or-long v2, v2, v17

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_5
    const-wide/16 v17, 0x800

    .line 120
    .line 121
    goto :goto_5

    .line 122
    :cond_6
    :goto_6
    and-long v17, v2, v11

    .line 123
    .line 124
    cmp-long v17, v17, v20

    .line 125
    .line 126
    if-eqz v17, :cond_8

    .line 127
    .line 128
    if-eqz v9, :cond_7

    .line 129
    .line 130
    const-wide/32 v17, 0x10400

    .line 131
    .line 132
    .line 133
    :goto_7
    or-long v2, v2, v17

    .line 134
    .line 135
    goto :goto_8

    .line 136
    :cond_7
    const-wide/32 v17, 0x8200

    .line 137
    .line 138
    .line 139
    goto :goto_7

    .line 140
    :cond_8
    :goto_8
    if-nez v19, :cond_a

    .line 141
    .line 142
    const/4 v7, 0x0

    .line 143
    goto :goto_9

    .line 144
    :cond_9
    move-wide/from16 v20, v4

    .line 145
    .line 146
    const-wide/16 v22, 0x123

    .line 147
    .line 148
    move-object v4, v14

    .line 149
    move-object/from16 v16, v4

    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    const/4 v7, 0x0

    .line 153
    const/4 v8, 0x0

    .line 154
    const/4 v9, 0x0

    .line 155
    :cond_a
    :goto_9
    invoke-virtual {v1, v15, v14}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 156
    .line 157
    .line 158
    and-long v17, v2, v22

    .line 159
    .line 160
    cmp-long v17, v17, v20

    .line 161
    .line 162
    if-eqz v17, :cond_b

    .line 163
    .line 164
    if-eqz v17, :cond_c

    .line 165
    .line 166
    const-wide/32 v17, 0x40000

    .line 167
    .line 168
    .line 169
    or-long v2, v2, v17

    .line 170
    .line 171
    goto :goto_a

    .line 172
    :cond_b
    const/4 v15, 0x0

    .line 173
    :cond_c
    :goto_a
    move-wide/from16 v36, v11

    .line 174
    .line 175
    move-object/from16 v11, v16

    .line 176
    .line 177
    move-wide/from16 v16, v36

    .line 178
    .line 179
    goto :goto_b

    .line 180
    :cond_d
    move-wide/from16 v20, v4

    .line 181
    .line 182
    const-wide/16 v22, 0x123

    .line 183
    .line 184
    move-wide/from16 v16, v11

    .line 185
    .line 186
    move-object v4, v14

    .line 187
    move-object v11, v4

    .line 188
    const/4 v5, 0x0

    .line 189
    const/4 v7, 0x0

    .line 190
    const/4 v8, 0x0

    .line 191
    const/4 v9, 0x0

    .line 192
    const/4 v15, 0x0

    .line 193
    :goto_b
    const-wide/16 v18, 0x108

    .line 194
    .line 195
    and-long v18, v2, v18

    .line 196
    .line 197
    cmp-long v12, v18, v20

    .line 198
    .line 199
    if-eqz v12, :cond_e

    .line 200
    .line 201
    iget-object v14, v1, Lq8/fa;->j0:Lcom/google/android/material/card/MaterialCardView;

    .line 202
    .line 203
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 204
    .line 205
    .line 206
    move-result-object v14

    .line 207
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    filled-new-array {v6}, [Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    const v10, 0x7f140243

    .line 216
    .line 217
    .line 218
    invoke-virtual {v14, v10, v6}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v6

    .line 222
    goto :goto_c

    .line 223
    :cond_e
    const/4 v6, 0x0

    .line 224
    :goto_c
    and-long v16, v2, v16

    .line 225
    .line 226
    cmp-long v10, v16, v20

    .line 227
    .line 228
    if-eqz v10, :cond_11

    .line 229
    .line 230
    const v14, 0x7f06002e

    .line 231
    .line 232
    .line 233
    if-eqz v9, :cond_f

    .line 234
    .line 235
    move v13, v5

    .line 236
    goto :goto_d

    .line 237
    :cond_f
    iget-object v13, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 238
    .line 239
    invoke-static {v13, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 240
    .line 241
    .line 242
    move-result v13

    .line 243
    :goto_d
    if-eqz v9, :cond_10

    .line 244
    .line 245
    goto :goto_e

    .line 246
    :cond_10
    iget-object v5, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 247
    .line 248
    invoke-static {v5, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    goto :goto_e

    .line 253
    :cond_11
    const/4 v5, 0x0

    .line 254
    const/4 v13, 0x0

    .line 255
    :goto_e
    and-long v22, v2, v22

    .line 256
    .line 257
    cmp-long v9, v22, v20

    .line 258
    .line 259
    if-eqz v9, :cond_13

    .line 260
    .line 261
    if-eqz v15, :cond_12

    .line 262
    .line 263
    const-string v14, ""

    .line 264
    .line 265
    goto :goto_f

    .line 266
    :cond_12
    const/4 v14, 0x0

    .line 267
    :goto_f
    invoke-static {v14}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 268
    .line 269
    .line 270
    move-result-object v14

    .line 271
    goto :goto_10

    .line 272
    :cond_13
    const/4 v14, 0x0

    .line 273
    :goto_10
    const-wide/16 v22, 0x100

    .line 274
    .line 275
    and-long v22, v2, v22

    .line 276
    .line 277
    cmp-long v15, v22, v20

    .line 278
    .line 279
    if-eqz v15, :cond_14

    .line 280
    .line 281
    iget-object v15, v1, Lq8/ha;->o0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 282
    .line 283
    move-wide/from16 v22, v2

    .line 284
    .line 285
    iget-object v2, v1, Lq8/ha;->p0:LU8/b;

    .line 286
    .line 287
    invoke-virtual {v15, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    .line 289
    .line 290
    iget-object v2, v1, Lq8/ha;->o0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 291
    .line 292
    iget-object v3, v1, Lq8/ha;->q0:LU8/c;

    .line 293
    .line 294
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 295
    .line 296
    .line 297
    iget-object v2, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    iget-object v3, v1, Lq8/ha;->r0:LU8/b;

    .line 300
    .line 301
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 302
    .line 303
    .line 304
    iget-object v2, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 305
    .line 306
    const/4 v3, 0x0

    .line 307
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 308
    .line 309
    .line 310
    iget-object v2, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 311
    .line 312
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 313
    .line 314
    .line 315
    goto :goto_11

    .line 316
    :cond_14
    move-wide/from16 v22, v2

    .line 317
    .line 318
    :goto_11
    if-eqz v10, :cond_16

    .line 319
    .line 320
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 321
    .line 322
    const/4 v3, 0x4

    .line 323
    if-lt v2, v3, :cond_15

    .line 324
    .line 325
    iget-object v2, v1, Lq8/fa;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 326
    .line 327
    invoke-virtual {v2, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 328
    .line 329
    .line 330
    :cond_15
    iget-object v2, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 331
    .line 332
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 333
    .line 334
    invoke-direct {v3, v13}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 338
    .line 339
    .line 340
    iget-object v2, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 341
    .line 342
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 343
    .line 344
    invoke-direct {v3, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 348
    .line 349
    .line 350
    iget-object v2, v1, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 351
    .line 352
    invoke-static {v2, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 353
    .line 354
    .line 355
    iget-object v2, v1, Lq8/fa;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 356
    .line 357
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 358
    .line 359
    .line 360
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 361
    .line 362
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 363
    .line 364
    .line 365
    move-result-object v2

    .line 366
    iget-object v3, v1, Lq8/fa;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 367
    .line 368
    invoke-virtual {v2, v3, v0}, Lq8/W2;->M(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 369
    .line 370
    .line 371
    iget-object v0, v1, Lq8/fa;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 372
    .line 373
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 374
    .line 375
    .line 376
    :cond_16
    const-wide/16 v2, 0x103

    .line 377
    .line 378
    and-long v2, v22, v2

    .line 379
    .line 380
    cmp-long v0, v2, v20

    .line 381
    .line 382
    if-eqz v0, :cond_17

    .line 383
    .line 384
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 385
    .line 386
    move-object/from16 v24, v0

    .line 387
    .line 388
    check-cast v24, Lq8/w0;

    .line 389
    .line 390
    iget-object v0, v1, Lq8/fa;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 391
    .line 392
    sget-object v28, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 393
    .line 394
    const/16 v31, 0x0

    .line 395
    .line 396
    const/16 v32, 0x0

    .line 397
    .line 398
    const/16 v26, 0x0

    .line 399
    .line 400
    const/16 v27, 0x0

    .line 401
    .line 402
    const/16 v29, 0x0

    .line 403
    .line 404
    const/16 v30, 0x0

    .line 405
    .line 406
    const/16 v33, 0x0

    .line 407
    .line 408
    const/16 v34, 0x0

    .line 409
    .line 410
    move-object/from16 v25, v0

    .line 411
    .line 412
    invoke-static/range {v24 .. v34}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 413
    .line 414
    .line 415
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 416
    .line 417
    move-object/from16 v25, v0

    .line 418
    .line 419
    check-cast v25, Lq8/w0;

    .line 420
    .line 421
    iget-object v0, v1, Lq8/fa;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 422
    .line 423
    sget-object v33, Lq8/G0$c;->MULTIPLY_SHOWCASE:Lq8/G0$c;

    .line 424
    .line 425
    move-object/from16 v29, v28

    .line 426
    .line 427
    const/16 v28, 0x0

    .line 428
    .line 429
    const/16 v34, 0x0

    .line 430
    .line 431
    const/16 v35, 0x0

    .line 432
    .line 433
    move-object/from16 v27, v26

    .line 434
    .line 435
    move-object/from16 v26, v0

    .line 436
    .line 437
    invoke-static/range {v25 .. v35}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 438
    .line 439
    .line 440
    :cond_17
    const-wide/16 v2, 0x183

    .line 441
    .line 442
    and-long v2, v22, v2

    .line 443
    .line 444
    cmp-long v0, v2, v20

    .line 445
    .line 446
    if-eqz v0, :cond_18

    .line 447
    .line 448
    iget-object v0, v1, Lq8/fa;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 449
    .line 450
    const/4 v2, 0x0

    .line 451
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 452
    .line 453
    .line 454
    goto :goto_12

    .line 455
    :cond_18
    const/4 v2, 0x0

    .line 456
    :goto_12
    const-wide/16 v3, 0x143

    .line 457
    .line 458
    and-long v3, v22, v3

    .line 459
    .line 460
    cmp-long v0, v3, v20

    .line 461
    .line 462
    if-eqz v0, :cond_19

    .line 463
    .line 464
    iget-object v0, v1, Lq8/fa;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 465
    .line 466
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 467
    .line 468
    .line 469
    :cond_19
    if-eqz v9, :cond_1a

    .line 470
    .line 471
    iget-object v0, v1, Lq8/fa;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 472
    .line 473
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 474
    .line 475
    .line 476
    :cond_1a
    if-eqz v12, :cond_1b

    .line 477
    .line 478
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 479
    .line 480
    const/4 v3, 0x4

    .line 481
    if-lt v0, v3, :cond_1b

    .line 482
    .line 483
    iget-object v0, v1, Lq8/fa;->j0:Lcom/google/android/material/card/MaterialCardView;

    .line 484
    .line 485
    invoke-virtual {v0, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 486
    .line 487
    .line 488
    :cond_1b
    return-void

    .line 489
    :catchall_0
    move-exception v0

    .line 490
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 491
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ha;->s0:J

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
    iput-wide v0, p0, Lq8/ha;->s0:J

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

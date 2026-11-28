.class public final Lq8/Cb;
.super Lq8/Bb;
.source "MusicApp"


# static fields
.field public static final I0:Landroidx/databinding/ViewDataBinding$f;

.field public static final J0:Landroid/util/SparseIntArray;


# instance fields
.field public final F0:Lq8/Rd;

.field public G0:J

.field public H0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x14

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Cb;->I0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "social_badges"

    .line 11
    .line 12
    const-string v2, "entitled_upcoming_badge"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0xd

    .line 19
    .line 20
    const/16 v3, 0xe

    .line 21
    .line 22
    filled-new-array {v2, v3}, [I

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const v3, 0x7f0d074f

    .line 27
    .line 28
    .line 29
    const v4, 0x7f0d0217

    .line 30
    .line 31
    .line 32
    filled-new-array {v3, v4}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x1

    .line 37
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 38
    .line 39
    .line 40
    new-instance v0, Landroid/util/SparseIntArray;

    .line 41
    .line 42
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 43
    .line 44
    .line 45
    sput-object v0, Lq8/Cb;->J0:Landroid/util/SparseIntArray;

    .line 46
    .line 47
    const v1, 0x7f0a0712

    .line 48
    .line 49
    .line 50
    const/16 v2, 0xc

    .line 51
    .line 52
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 53
    .line 54
    .line 55
    const v1, 0x7f0a01c2

    .line 56
    .line 57
    .line 58
    const/16 v2, 0xf

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f0a0160

    .line 64
    .line 65
    .line 66
    const/16 v2, 0x10

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a0a44

    .line 72
    .line 73
    .line 74
    const/16 v2, 0x11

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    const v1, 0x7f0a0355

    .line 80
    .line 81
    .line 82
    const/16 v2, 0x12

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 85
    .line 86
    .line 87
    const v1, 0x7f0a013e

    .line 88
    .line 89
    .line 90
    const/16 v2, 0x13

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 93
    .line 94
    .line 95
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 19

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Cb;->I0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/Cb;->J0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x14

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
    const/16 v0, 0x13

    .line 16
    .line 17
    aget-object v0, v18, v0

    .line 18
    .line 19
    check-cast v0, Landroidx/constraintlayout/widget/Barrier;

    .line 20
    .line 21
    const/16 v0, 0x10

    .line 22
    .line 23
    aget-object v0, v18, v0

    .line 24
    .line 25
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 26
    .line 27
    const/16 v0, 0xf

    .line 28
    .line 29
    aget-object v0, v18, v0

    .line 30
    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, Landroid/view/View;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    aget-object v0, v18, v0

    .line 36
    .line 37
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    const/16 v1, 0xb

    .line 40
    .line 41
    aget-object v1, v18, v1

    .line 42
    .line 43
    move-object v5, v1

    .line 44
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    const/4 v1, 0x7

    .line 47
    aget-object v1, v18, v1

    .line 48
    .line 49
    move-object v6, v1

    .line 50
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    const/4 v1, 0x6

    .line 53
    aget-object v1, v18, v1

    .line 54
    .line 55
    move-object v7, v1

    .line 56
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/16 v1, 0x12

    .line 59
    .line 60
    aget-object v1, v18, v1

    .line 61
    .line 62
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 63
    .line 64
    const/16 v1, 0x8

    .line 65
    .line 66
    aget-object v1, v18, v1

    .line 67
    .line 68
    move-object v8, v1

    .line 69
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    const/4 v1, 0x2

    .line 72
    aget-object v1, v18, v1

    .line 73
    .line 74
    move-object v9, v1

    .line 75
    check-cast v9, Lcom/apple/android/music/common/CustomImageView;

    .line 76
    .line 77
    const/4 v1, 0x5

    .line 78
    aget-object v1, v18, v1

    .line 79
    .line 80
    move-object v10, v1

    .line 81
    check-cast v10, Landroid/view/View;

    .line 82
    .line 83
    const/4 v1, 0x4

    .line 84
    aget-object v1, v18, v1

    .line 85
    .line 86
    move-object v11, v1

    .line 87
    check-cast v11, Landroid/view/View;

    .line 88
    .line 89
    const/16 v1, 0xc

    .line 90
    .line 91
    aget-object v1, v18, v1

    .line 92
    .line 93
    move-object v12, v1

    .line 94
    check-cast v12, Landroid/view/View;

    .line 95
    .line 96
    const/4 v1, 0x0

    .line 97
    aget-object v1, v18, v1

    .line 98
    .line 99
    move-object v13, v1

    .line 100
    check-cast v13, Lcom/google/android/material/card/MaterialCardView;

    .line 101
    .line 102
    const/16 v1, 0x11

    .line 103
    .line 104
    aget-object v1, v18, v1

    .line 105
    .line 106
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 107
    .line 108
    const/16 v1, 0xa

    .line 109
    .line 110
    aget-object v1, v18, v1

    .line 111
    .line 112
    move-object v14, v1

    .line 113
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 114
    .line 115
    const/16 v1, 0x9

    .line 116
    .line 117
    aget-object v1, v18, v1

    .line 118
    .line 119
    move-object v15, v1

    .line 120
    check-cast v15, Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    const/16 v1, 0xe

    .line 123
    .line 124
    aget-object v1, v18, v1

    .line 125
    .line 126
    move-object/from16 v16, v1

    .line 127
    .line 128
    check-cast v16, Lq8/D3;

    .line 129
    .line 130
    const/4 v1, 0x3

    .line 131
    aget-object v1, v18, v1

    .line 132
    .line 133
    move-object/from16 v17, v1

    .line 134
    .line 135
    check-cast v17, Landroid/view/TextureView;

    .line 136
    .line 137
    move-object v1, v4

    .line 138
    move-object v4, v0

    .line 139
    move-object/from16 v0, p0

    .line 140
    .line 141
    invoke-direct/range {v0 .. v17}, Lq8/Bb;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lq8/D3;Landroid/view/TextureView;)V

    .line 142
    .line 143
    .line 144
    const-wide/16 v3, -0x1

    .line 145
    .line 146
    iput-wide v3, v0, Lq8/Cb;->G0:J

    .line 147
    .line 148
    iput-wide v3, v0, Lq8/Cb;->H0:J

    .line 149
    .line 150
    iget-object v1, v0, Lq8/Bb;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    iget-object v1, v0, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 159
    .line 160
    .line 161
    iget-object v1, v0, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    iget-object v1, v0, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 167
    .line 168
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    iget-object v1, v0, Lq8/Bb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 172
    .line 173
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    iget-object v1, v0, Lq8/Bb;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 177
    .line 178
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    iget-object v1, v0, Lq8/Bb;->e0:Landroid/view/View;

    .line 182
    .line 183
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    iget-object v1, v0, Lq8/Bb;->f0:Landroid/view/View;

    .line 187
    .line 188
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 189
    .line 190
    .line 191
    const/16 v1, 0xd

    .line 192
    .line 193
    aget-object v1, v18, v1

    .line 194
    .line 195
    check-cast v1, Lq8/Rd;

    .line 196
    .line 197
    iput-object v1, v0, Lq8/Cb;->F0:Lq8/Rd;

    .line 198
    .line 199
    if-eqz v1, :cond_0

    .line 200
    .line 201
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 202
    .line 203
    :cond_0
    iget-object v1, v0, Lq8/Bb;->h0:Lcom/google/android/material/card/MaterialCardView;

    .line 204
    .line 205
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    iget-object v1, v0, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 209
    .line 210
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    iget-object v1, v0, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 214
    .line 215
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    iget-object v1, v0, Lq8/Bb;->k0:Lq8/D3;

    .line 219
    .line 220
    if-eqz v1, :cond_1

    .line 221
    .line 222
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 223
    .line 224
    :cond_1
    iget-object v1, v0, Lq8/Bb;->l0:Landroid/view/TextureView;

    .line 225
    .line 226
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    const v1, 0x7f0a02dc

    .line 230
    .line 231
    .line 232
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0}, Lq8/Cb;->x()V

    .line 236
    .line 237
    .line 238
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
    check-cast p3, Lq8/D3;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Cb;->G0:J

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
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdf

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput-boolean p1, p0, Lq8/Bb;->v0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v0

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
    const/16 v1, 0x88

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/String;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/Bb;->m0:Ljava/lang/String;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0x19b

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/Bb;->r0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/Cb;->G0:J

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
    const/16 v1, 0x71

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Boolean;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput-boolean p1, p0, Lq8/Bb;->z0:Z

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x10

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    const/16 v1, 0x1a

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/String;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/Bb;->o0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x20

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 133
    .line 134
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 135
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 139
    .line 140
    .line 141
    return v0

    .line 142
    :catchall_4
    move-exception p1

    .line 143
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 144
    throw p1

    .line 145
    :cond_4
    const/16 v1, 0xec

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/Boolean;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/Bb;->B0:Ljava/lang/Boolean;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x40

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 160
    .line 161
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 162
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 166
    .line 167
    .line 168
    return v0

    .line 169
    :catchall_5
    move-exception p1

    .line 170
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 171
    throw p1

    .line 172
    :cond_5
    const/16 v1, 0xbe

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Ljava/lang/String;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/Bb;->n0:Ljava/lang/String;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x80

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/Cb;->G0:J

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
    const/16 v1, 0x19c

    .line 200
    .line 201
    if-ne v1, p1, :cond_7

    .line 202
    .line 203
    check-cast p2, Ljava/lang/String;

    .line 204
    .line 205
    iput-object p2, p0, Lq8/Bb;->q0:Ljava/lang/String;

    .line 206
    .line 207
    monitor-enter p0

    .line 208
    :try_start_e
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 209
    .line 210
    const-wide/16 v2, 0x100

    .line 211
    .line 212
    or-long/2addr p1, v2

    .line 213
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 214
    .line 215
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 216
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 220
    .line 221
    .line 222
    return v0

    .line 223
    :catchall_7
    move-exception p1

    .line 224
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 225
    throw p1

    .line 226
    :cond_7
    const/16 v1, 0x1b0

    .line 227
    .line 228
    if-ne v1, p1, :cond_8

    .line 229
    .line 230
    check-cast p2, Ljava/lang/Integer;

    .line 231
    .line 232
    iput-object p2, p0, Lq8/Bb;->w0:Ljava/lang/Integer;

    .line 233
    .line 234
    monitor-enter p0

    .line 235
    :try_start_10
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 236
    .line 237
    const-wide/16 v2, 0x200

    .line 238
    .line 239
    or-long/2addr p1, v2

    .line 240
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 241
    .line 242
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 243
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 247
    .line 248
    .line 249
    return v0

    .line 250
    :catchall_8
    move-exception p1

    .line 251
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 252
    throw p1

    .line 253
    :cond_8
    const/16 v1, 0x1b9

    .line 254
    .line 255
    if-ne v1, p1, :cond_9

    .line 256
    .line 257
    check-cast p2, Ljava/lang/String;

    .line 258
    .line 259
    iput-object p2, p0, Lq8/Bb;->s0:Ljava/lang/String;

    .line 260
    .line 261
    monitor-enter p0

    .line 262
    :try_start_12
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 263
    .line 264
    const-wide/16 v2, 0x400

    .line 265
    .line 266
    or-long/2addr p1, v2

    .line 267
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 268
    .line 269
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 270
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 274
    .line 275
    .line 276
    return v0

    .line 277
    :catchall_9
    move-exception p1

    .line 278
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 279
    throw p1

    .line 280
    :cond_9
    const/16 v1, 0x1cc

    .line 281
    .line 282
    if-ne v1, p1, :cond_a

    .line 283
    .line 284
    check-cast p2, Ljava/lang/String;

    .line 285
    .line 286
    iput-object p2, p0, Lq8/Bb;->p0:Ljava/lang/String;

    .line 287
    .line 288
    monitor-enter p0

    .line 289
    :try_start_14
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 290
    .line 291
    const-wide/16 v2, 0x800

    .line 292
    .line 293
    or-long/2addr p1, v2

    .line 294
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 295
    .line 296
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 297
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 301
    .line 302
    .line 303
    return v0

    .line 304
    :catchall_a
    move-exception p1

    .line 305
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 306
    throw p1

    .line 307
    :cond_a
    const/16 v1, 0xde

    .line 308
    .line 309
    if-ne v1, p1, :cond_b

    .line 310
    .line 311
    check-cast p2, Ljava/lang/Boolean;

    .line 312
    .line 313
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    iput-boolean p1, p0, Lq8/Bb;->y0:Z

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/Cb;->G0:J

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
    const/16 v1, 0x29

    .line 339
    .line 340
    if-ne v1, p1, :cond_c

    .line 341
    .line 342
    check-cast p2, Ljava/util/List;

    .line 343
    .line 344
    iput-object p2, p0, Lq8/Bb;->E0:Ljava/util/List;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x2000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 353
    .line 354
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 355
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 359
    .line 360
    .line 361
    return v0

    .line 362
    :catchall_c
    move-exception p1

    .line 363
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 364
    throw p1

    .line 365
    :cond_c
    const/16 v1, 0x1c6

    .line 366
    .line 367
    if-ne v1, p1, :cond_d

    .line 368
    .line 369
    check-cast p2, Ljava/lang/String;

    .line 370
    .line 371
    iput-object p2, p0, Lq8/Bb;->D0:Ljava/lang/String;

    .line 372
    .line 373
    monitor-enter p0

    .line 374
    :try_start_1a
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 375
    .line 376
    const-wide/16 v2, 0x4000

    .line 377
    .line 378
    or-long/2addr p1, v2

    .line 379
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 380
    .line 381
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 382
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 386
    .line 387
    .line 388
    return v0

    .line 389
    :catchall_d
    move-exception p1

    .line 390
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 391
    throw p1

    .line 392
    :cond_d
    const/16 v1, 0x99

    .line 393
    .line 394
    if-ne v1, p1, :cond_e

    .line 395
    .line 396
    check-cast p2, Ljava/lang/String;

    .line 397
    .line 398
    iput-object p2, p0, Lq8/Bb;->A0:Ljava/lang/String;

    .line 399
    .line 400
    monitor-enter p0

    .line 401
    :try_start_1c
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 402
    .line 403
    const-wide/32 v2, 0x8000

    .line 404
    .line 405
    .line 406
    or-long/2addr p1, v2

    .line 407
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 408
    .line 409
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 410
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 414
    .line 415
    .line 416
    return v0

    .line 417
    :catchall_e
    move-exception p1

    .line 418
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 419
    throw p1

    .line 420
    :cond_e
    const/16 v1, 0x6c

    .line 421
    .line 422
    if-ne v1, p1, :cond_f

    .line 423
    .line 424
    check-cast p2, Ljava/lang/String;

    .line 425
    .line 426
    iput-object p2, p0, Lq8/Bb;->u0:Ljava/lang/String;

    .line 427
    .line 428
    monitor-enter p0

    .line 429
    :try_start_1e
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 430
    .line 431
    const-wide/32 v2, 0x10000

    .line 432
    .line 433
    .line 434
    or-long/2addr p1, v2

    .line 435
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 436
    .line 437
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 438
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 442
    .line 443
    .line 444
    return v0

    .line 445
    :catchall_f
    move-exception p1

    .line 446
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 447
    throw p1

    .line 448
    :cond_f
    const/16 v1, 0x1a8

    .line 449
    .line 450
    if-ne v1, p1, :cond_10

    .line 451
    .line 452
    check-cast p2, Ljava/lang/String;

    .line 453
    .line 454
    iput-object p2, p0, Lq8/Bb;->t0:Ljava/lang/String;

    .line 455
    .line 456
    monitor-enter p0

    .line 457
    :try_start_20
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 458
    .line 459
    const-wide/32 v2, 0x20000

    .line 460
    .line 461
    .line 462
    or-long/2addr p1, v2

    .line 463
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 464
    .line 465
    monitor-exit p0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 466
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 467
    .line 468
    .line 469
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 470
    .line 471
    .line 472
    return v0

    .line 473
    :catchall_10
    move-exception p1

    .line 474
    :try_start_21
    monitor-exit p0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    .line 475
    throw p1

    .line 476
    :cond_10
    const/16 v1, 0x143

    .line 477
    .line 478
    if-ne v1, p1, :cond_11

    .line 479
    .line 480
    check-cast p2, Ljava/lang/Integer;

    .line 481
    .line 482
    iput-object p2, p0, Lq8/Bb;->C0:Ljava/lang/Integer;

    .line 483
    .line 484
    monitor-enter p0

    .line 485
    :try_start_22
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 486
    .line 487
    const-wide/32 v2, 0x40000

    .line 488
    .line 489
    .line 490
    or-long/2addr p1, v2

    .line 491
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 492
    .line 493
    monitor-exit p0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_11

    .line 494
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 498
    .line 499
    .line 500
    return v0

    .line 501
    :catchall_11
    move-exception p1

    .line 502
    :try_start_23
    monitor-exit p0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_11

    .line 503
    throw p1

    .line 504
    :cond_11
    const/16 v1, 0x83

    .line 505
    .line 506
    if-ne v1, p1, :cond_12

    .line 507
    .line 508
    check-cast p2, Ljava/lang/Integer;

    .line 509
    .line 510
    iput-object p2, p0, Lq8/Bb;->x0:Ljava/lang/Integer;

    .line 511
    .line 512
    monitor-enter p0

    .line 513
    :try_start_24
    iget-wide p1, p0, Lq8/Cb;->G0:J

    .line 514
    .line 515
    const-wide/32 v2, 0x80000

    .line 516
    .line 517
    .line 518
    or-long/2addr p1, v2

    .line 519
    iput-wide p1, p0, Lq8/Cb;->G0:J

    .line 520
    .line 521
    monitor-exit p0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_12

    .line 522
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 526
    .line 527
    .line 528
    return v0

    .line 529
    :catchall_12
    move-exception p1

    .line 530
    :try_start_25
    monitor-exit p0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_12

    .line 531
    throw p1

    .line 532
    :cond_12
    const/4 p0, 0x0

    .line 533
    return p0
.end method

.method public final l()V
    .locals 129

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Cb;->G0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Cb;->G0:J

    .line 9
    .line 10
    iget-wide v6, v1, Lq8/Cb;->H0:J

    .line 11
    .line 12
    iput-wide v4, v1, Lq8/Cb;->H0:J

    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    iget-boolean v0, v1, Lq8/Bb;->v0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Bb;->m0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Bb;->r0:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/Bb;->z0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Bb;->o0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/Bb;->B0:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v15, v1, Lq8/Bb;->n0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/Bb;->q0:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v14, v1, Lq8/Bb;->w0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v24, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Bb;->s0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Bb;->p0:Ljava/lang/String;

    .line 38
    .line 39
    move-wide/from16 v16, v2

    .line 40
    .line 41
    iget-boolean v2, v1, Lq8/Bb;->y0:Z

    .line 42
    .line 43
    iget-object v3, v1, Lq8/Bb;->E0:Ljava/util/List;

    .line 44
    .line 45
    move/from16 v18, v2

    .line 46
    .line 47
    iget-object v2, v1, Lq8/Bb;->D0:Ljava/lang/String;

    .line 48
    .line 49
    move-object/from16 v19, v5

    .line 50
    .line 51
    iget-object v5, v1, Lq8/Bb;->A0:Ljava/lang/String;

    .line 52
    .line 53
    move-object/from16 v20, v5

    .line 54
    .line 55
    iget-object v5, v1, Lq8/Bb;->u0:Ljava/lang/String;

    .line 56
    .line 57
    move-object/from16 v21, v5

    .line 58
    .line 59
    iget-object v5, v1, Lq8/Bb;->t0:Ljava/lang/String;

    .line 60
    .line 61
    move-object/from16 v22, v5

    .line 62
    .line 63
    iget-object v5, v1, Lq8/Bb;->C0:Ljava/lang/Integer;

    .line 64
    .line 65
    move-object/from16 v23, v5

    .line 66
    .line 67
    iget-object v5, v1, Lq8/Bb;->x0:Ljava/lang/Integer;

    .line 68
    .line 69
    const-wide/32 v26, 0x100402

    .line 70
    .line 71
    .line 72
    and-long v28, v16, v26

    .line 73
    .line 74
    cmp-long v28, v28, v24

    .line 75
    .line 76
    const-wide v29, 0x80008000000000L

    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    const-wide v31, 0x100010000000000L

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    const-wide/32 v33, 0x100400

    .line 87
    .line 88
    .line 89
    const/16 v35, 0x8

    .line 90
    .line 91
    move-object/from16 v36, v5

    .line 92
    .line 93
    if-eqz v28, :cond_4

    .line 94
    .line 95
    and-long v37, v16, v33

    .line 96
    .line 97
    cmp-long v28, v37, v24

    .line 98
    .line 99
    if-eqz v28, :cond_4

    .line 100
    .line 101
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 102
    .line 103
    .line 104
    move-result v37

    .line 105
    if-eqz v28, :cond_1

    .line 106
    .line 107
    if-eqz v37, :cond_0

    .line 108
    .line 109
    or-long v16, v16, v31

    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_0
    or-long v16, v16, v29

    .line 113
    .line 114
    :cond_1
    :goto_0
    if-eqz v37, :cond_2

    .line 115
    .line 116
    move/from16 v28, v35

    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_2
    const/16 v28, 0x0

    .line 120
    .line 121
    :goto_1
    if-eqz v37, :cond_3

    .line 122
    .line 123
    const/high16 v37, 0x3f800000    # 1.0f

    .line 124
    .line 125
    goto :goto_2

    .line 126
    :cond_3
    const v37, 0x3f4ccccd    # 0.8f

    .line 127
    .line 128
    .line 129
    :goto_2
    move/from16 v39, v28

    .line 130
    .line 131
    :goto_3
    move/from16 v40, v37

    .line 132
    .line 133
    goto :goto_4

    .line 134
    :cond_4
    const/16 v37, 0x0

    .line 135
    .line 136
    const/16 v39, 0x0

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :goto_4
    const-wide/32 v37, 0x100008

    .line 140
    .line 141
    .line 142
    and-long v41, v16, v37

    .line 143
    .line 144
    cmp-long v28, v41, v24

    .line 145
    .line 146
    const/16 v41, 0x2

    .line 147
    .line 148
    const-wide/16 v42, 0x2

    .line 149
    .line 150
    const/16 v44, 0x1

    .line 151
    .line 152
    const-wide v45, 0x200000000000L

    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    const-wide/16 v47, 0x4

    .line 158
    .line 159
    const-wide v49, 0x400000000000L

    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    if-eqz v28, :cond_c

    .line 165
    .line 166
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v51

    .line 170
    if-nez v9, :cond_5

    .line 171
    .line 172
    move/from16 v52, v44

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_5
    const/16 v52, 0x0

    .line 176
    .line 177
    :goto_5
    if-eqz v28, :cond_7

    .line 178
    .line 179
    if-eqz v51, :cond_6

    .line 180
    .line 181
    or-long v16, v16, v49

    .line 182
    .line 183
    or-long v6, v6, v47

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_6
    or-long v16, v16, v45

    .line 187
    .line 188
    or-long v6, v6, v42

    .line 189
    .line 190
    :cond_7
    :goto_6
    and-long v53, v16, v37

    .line 191
    .line 192
    cmp-long v28, v53, v24

    .line 193
    .line 194
    if-eqz v28, :cond_9

    .line 195
    .line 196
    if-eqz v52, :cond_8

    .line 197
    .line 198
    const-wide v53, 0x400000000L

    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    :goto_7
    or-long v16, v16, v53

    .line 204
    .line 205
    goto :goto_8

    .line 206
    :cond_8
    const-wide v53, 0x200000000L

    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_9
    :goto_8
    if-eqz v51, :cond_a

    .line 213
    .line 214
    move/from16 v28, v35

    .line 215
    .line 216
    goto :goto_9

    .line 217
    :cond_a
    const/16 v28, 0x0

    .line 218
    .line 219
    :goto_9
    if-eqz v51, :cond_b

    .line 220
    .line 221
    move/from16 v51, v41

    .line 222
    .line 223
    goto :goto_a

    .line 224
    :cond_b
    move/from16 v51, v44

    .line 225
    .line 226
    :goto_a
    move/from16 v5, v28

    .line 227
    .line 228
    move-wide/from16 v127, v6

    .line 229
    .line 230
    move/from16 v6, v51

    .line 231
    .line 232
    move/from16 v7, v52

    .line 233
    .line 234
    move-wide/from16 v51, v127

    .line 235
    .line 236
    goto :goto_b

    .line 237
    :cond_c
    move-wide/from16 v51, v6

    .line 238
    .line 239
    const/4 v5, 0x0

    .line 240
    const/4 v6, 0x0

    .line 241
    const/4 v7, 0x0

    .line 242
    :goto_b
    const-wide/32 v53, 0x13051c

    .line 243
    .line 244
    .line 245
    and-long v53, v16, v53

    .line 246
    .line 247
    cmp-long v53, v53, v24

    .line 248
    .line 249
    const-wide/32 v54, 0x130414

    .line 250
    .line 251
    .line 252
    const-wide/32 v56, 0x100118

    .line 253
    .line 254
    .line 255
    const-wide/32 v58, 0x10000

    .line 256
    .line 257
    .line 258
    const-wide v60, 0x100000000L

    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    if-eqz v53, :cond_10

    .line 264
    .line 265
    and-long v62, v16, v54

    .line 266
    .line 267
    cmp-long v53, v62, v24

    .line 268
    .line 269
    if-eqz v53, :cond_e

    .line 270
    .line 271
    if-eqz v10, :cond_d

    .line 272
    .line 273
    or-long v16, v16, v60

    .line 274
    .line 275
    goto :goto_c

    .line 276
    :cond_d
    const-wide v62, 0x80000000L

    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    or-long v16, v16, v62

    .line 282
    .line 283
    :cond_e
    :goto_c
    and-long v62, v16, v56

    .line 284
    .line 285
    cmp-long v53, v62, v24

    .line 286
    .line 287
    if-eqz v53, :cond_10

    .line 288
    .line 289
    if-eqz v10, :cond_f

    .line 290
    .line 291
    or-long v51, v51, v58

    .line 292
    .line 293
    goto :goto_d

    .line 294
    :cond_f
    const-wide/32 v62, 0x8000

    .line 295
    .line 296
    .line 297
    or-long v51, v51, v62

    .line 298
    .line 299
    :cond_10
    :goto_d
    const-wide/32 v62, 0x100020

    .line 300
    .line 301
    .line 302
    and-long v64, v16, v62

    .line 303
    .line 304
    cmp-long v53, v64, v24

    .line 305
    .line 306
    if-eqz v53, :cond_11

    .line 307
    .line 308
    invoke-static {v11}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 309
    .line 310
    .line 311
    move-result v11

    .line 312
    goto :goto_e

    .line 313
    :cond_11
    const/4 v11, 0x0

    .line 314
    :goto_e
    const-wide/32 v64, 0x100040

    .line 315
    .line 316
    .line 317
    and-long v66, v16, v64

    .line 318
    .line 319
    cmp-long v53, v66, v24

    .line 320
    .line 321
    if-eqz v53, :cond_15

    .line 322
    .line 323
    invoke-static {v12}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 324
    .line 325
    .line 326
    move-result v12

    .line 327
    if-eqz v53, :cond_13

    .line 328
    .line 329
    if-eqz v12, :cond_12

    .line 330
    .line 331
    const-wide/16 v66, 0x10

    .line 332
    .line 333
    :goto_f
    or-long v51, v51, v66

    .line 334
    .line 335
    goto :goto_10

    .line 336
    :cond_12
    const-wide/16 v66, 0x8

    .line 337
    .line 338
    goto :goto_f

    .line 339
    :cond_13
    :goto_10
    if-eqz v12, :cond_14

    .line 340
    .line 341
    goto :goto_11

    .line 342
    :cond_14
    move/from16 v12, v35

    .line 343
    .line 344
    goto :goto_12

    .line 345
    :cond_15
    :goto_11
    const/4 v12, 0x0

    .line 346
    :goto_12
    const-wide/32 v66, 0x1c0080

    .line 347
    .line 348
    .line 349
    and-long v68, v16, v66

    .line 350
    .line 351
    cmp-long v53, v68, v24

    .line 352
    .line 353
    if-eqz v53, :cond_16

    .line 354
    .line 355
    invoke-static/range {v36 .. v36}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 356
    .line 357
    .line 358
    move-result v36

    .line 359
    goto :goto_13

    .line 360
    :cond_16
    const/16 v36, 0x0

    .line 361
    .line 362
    :goto_13
    const-wide/32 v68, 0x100100

    .line 363
    .line 364
    .line 365
    and-long v70, v16, v68

    .line 366
    .line 367
    cmp-long v53, v70, v24

    .line 368
    .line 369
    const-wide/32 v70, 0x20000

    .line 370
    .line 371
    .line 372
    const-wide/high16 v72, 0x800000000000000L

    .line 373
    .line 374
    const-wide/32 v74, 0x40000

    .line 375
    .line 376
    .line 377
    const-wide/high16 v76, 0x1000000000000000L

    .line 378
    .line 379
    const-wide/high16 v78, 0x20000000000000L

    .line 380
    .line 381
    if-eqz v53, :cond_1e

    .line 382
    .line 383
    if-nez v13, :cond_17

    .line 384
    .line 385
    move/from16 v80, v44

    .line 386
    .line 387
    goto :goto_14

    .line 388
    :cond_17
    const/16 v80, 0x0

    .line 389
    .line 390
    :goto_14
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 391
    .line 392
    .line 393
    move-result v81

    .line 394
    if-eqz v53, :cond_19

    .line 395
    .line 396
    if-eqz v80, :cond_18

    .line 397
    .line 398
    const-wide/high16 v82, 0x40000000000000L

    .line 399
    .line 400
    or-long v16, v16, v82

    .line 401
    .line 402
    goto :goto_15

    .line 403
    :cond_18
    or-long v16, v16, v78

    .line 404
    .line 405
    :cond_19
    :goto_15
    and-long v82, v16, v68

    .line 406
    .line 407
    cmp-long v53, v82, v24

    .line 408
    .line 409
    if-eqz v53, :cond_1b

    .line 410
    .line 411
    if-eqz v81, :cond_1a

    .line 412
    .line 413
    or-long v16, v16, v76

    .line 414
    .line 415
    or-long v51, v51, v74

    .line 416
    .line 417
    goto :goto_16

    .line 418
    :cond_1a
    or-long v16, v16, v72

    .line 419
    .line 420
    or-long v51, v51, v70

    .line 421
    .line 422
    :cond_1b
    :goto_16
    if-eqz v81, :cond_1c

    .line 423
    .line 424
    goto :goto_17

    .line 425
    :cond_1c
    move/from16 v41, v44

    .line 426
    .line 427
    :goto_17
    if-eqz v81, :cond_1d

    .line 428
    .line 429
    move/from16 v53, v35

    .line 430
    .line 431
    goto :goto_18

    .line 432
    :cond_1d
    const/16 v53, 0x0

    .line 433
    .line 434
    :goto_18
    move/from16 v127, v41

    .line 435
    .line 436
    move/from16 v41, v7

    .line 437
    .line 438
    move/from16 v7, v127

    .line 439
    .line 440
    move/from16 v127, v53

    .line 441
    .line 442
    move-object/from16 v53, v9

    .line 443
    .line 444
    move/from16 v9, v127

    .line 445
    .line 446
    goto :goto_19

    .line 447
    :cond_1e
    move/from16 v41, v7

    .line 448
    .line 449
    move-object/from16 v53, v9

    .line 450
    .line 451
    const/4 v7, 0x0

    .line 452
    const/4 v9, 0x0

    .line 453
    const/16 v80, 0x0

    .line 454
    .line 455
    :goto_19
    const-wide/32 v81, 0x100200

    .line 456
    .line 457
    .line 458
    and-long v83, v16, v81

    .line 459
    .line 460
    cmp-long v83, v83, v24

    .line 461
    .line 462
    if-eqz v83, :cond_21

    .line 463
    .line 464
    if-nez v14, :cond_1f

    .line 465
    .line 466
    move/from16 v84, v44

    .line 467
    .line 468
    goto :goto_1a

    .line 469
    :cond_1f
    const/16 v84, 0x0

    .line 470
    .line 471
    :goto_1a
    if-eqz v83, :cond_22

    .line 472
    .line 473
    if-eqz v84, :cond_20

    .line 474
    .line 475
    const-wide v85, 0x4001001000400000L    # 2.12503051944077

    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    or-long v16, v16, v85

    .line 481
    .line 482
    const-wide/16 v85, 0x40

    .line 483
    .line 484
    :goto_1b
    or-long v51, v51, v85

    .line 485
    .line 486
    goto :goto_1c

    .line 487
    :cond_20
    const-wide v85, 0x2000800800200000L

    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    or-long v16, v16, v85

    .line 493
    .line 494
    const-wide/16 v85, 0x20

    .line 495
    .line 496
    goto :goto_1b

    .line 497
    :cond_21
    const/16 v84, 0x0

    .line 498
    .line 499
    :cond_22
    :goto_1c
    const-wide/32 v85, 0x100800

    .line 500
    .line 501
    .line 502
    and-long v87, v16, v85

    .line 503
    .line 504
    cmp-long v83, v87, v24

    .line 505
    .line 506
    if-eqz v83, :cond_26

    .line 507
    .line 508
    invoke-static/range {v19 .. v19}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 509
    .line 510
    .line 511
    move-result v19

    .line 512
    if-eqz v83, :cond_24

    .line 513
    .line 514
    if-eqz v19, :cond_23

    .line 515
    .line 516
    const-wide/32 v87, 0x40000000

    .line 517
    .line 518
    .line 519
    :goto_1d
    or-long v16, v16, v87

    .line 520
    .line 521
    goto :goto_1e

    .line 522
    :cond_23
    const-wide/32 v87, 0x20000000

    .line 523
    .line 524
    .line 525
    goto :goto_1d

    .line 526
    :cond_24
    :goto_1e
    if-eqz v19, :cond_25

    .line 527
    .line 528
    move/from16 v19, v35

    .line 529
    .line 530
    goto :goto_1f

    .line 531
    :cond_25
    const/16 v19, 0x0

    .line 532
    .line 533
    :goto_1f
    move/from16 v127, v19

    .line 534
    .line 535
    move/from16 v19, v10

    .line 536
    .line 537
    move/from16 v10, v127

    .line 538
    .line 539
    goto :goto_20

    .line 540
    :cond_26
    move/from16 v19, v10

    .line 541
    .line 542
    const/4 v10, 0x0

    .line 543
    :goto_20
    const-wide/32 v87, 0x101000

    .line 544
    .line 545
    .line 546
    and-long v89, v16, v87

    .line 547
    .line 548
    cmp-long v83, v89, v24

    .line 549
    .line 550
    if-eqz v83, :cond_2a

    .line 551
    .line 552
    if-eqz v83, :cond_28

    .line 553
    .line 554
    if-eqz v18, :cond_27

    .line 555
    .line 556
    const-wide/16 v89, 0x1

    .line 557
    .line 558
    or-long v51, v51, v89

    .line 559
    .line 560
    goto :goto_21

    .line 561
    :cond_27
    const-wide/high16 v89, -0x8000000000000000L

    .line 562
    .line 563
    or-long v16, v16, v89

    .line 564
    .line 565
    :cond_28
    :goto_21
    if-eqz v18, :cond_29

    .line 566
    .line 567
    const/16 v18, 0x0

    .line 568
    .line 569
    goto :goto_22

    .line 570
    :cond_29
    move/from16 v18, v35

    .line 571
    .line 572
    :goto_22
    move/from16 v127, v18

    .line 573
    .line 574
    move-object/from16 v18, v13

    .line 575
    .line 576
    move/from16 v13, v127

    .line 577
    .line 578
    goto :goto_23

    .line 579
    :cond_2a
    move-object/from16 v18, v13

    .line 580
    .line 581
    const/4 v13, 0x0

    .line 582
    :goto_23
    const-wide/32 v89, 0x104000

    .line 583
    .line 584
    .line 585
    and-long v91, v16, v89

    .line 586
    .line 587
    cmp-long v83, v91, v24

    .line 588
    .line 589
    if-eqz v83, :cond_2e

    .line 590
    .line 591
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 592
    .line 593
    .line 594
    move-result v91

    .line 595
    if-eqz v83, :cond_2c

    .line 596
    .line 597
    if-eqz v91, :cond_2b

    .line 598
    .line 599
    const-wide/32 v92, 0x1000000

    .line 600
    .line 601
    .line 602
    :goto_24
    or-long v16, v16, v92

    .line 603
    .line 604
    goto :goto_25

    .line 605
    :cond_2b
    const-wide/32 v92, 0x800000

    .line 606
    .line 607
    .line 608
    goto :goto_24

    .line 609
    :cond_2c
    :goto_25
    if-eqz v91, :cond_2d

    .line 610
    .line 611
    move/from16 v83, v35

    .line 612
    .line 613
    goto :goto_26

    .line 614
    :cond_2d
    const/16 v83, 0x0

    .line 615
    .line 616
    :goto_26
    move/from16 v127, v83

    .line 617
    .line 618
    move/from16 v83, v10

    .line 619
    .line 620
    move/from16 v10, v127

    .line 621
    .line 622
    goto :goto_27

    .line 623
    :cond_2e
    move/from16 v83, v10

    .line 624
    .line 625
    const/4 v10, 0x0

    .line 626
    :goto_27
    const-wide/32 v91, 0x108000

    .line 627
    .line 628
    .line 629
    and-long v93, v16, v91

    .line 630
    .line 631
    cmp-long v93, v93, v24

    .line 632
    .line 633
    const-wide/32 v94, 0x8000000

    .line 634
    .line 635
    .line 636
    const/16 v96, 0x0

    .line 637
    .line 638
    if-eqz v93, :cond_33

    .line 639
    .line 640
    invoke-static/range {v20 .. v20}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 641
    .line 642
    .line 643
    move-result v97

    .line 644
    if-eqz v93, :cond_30

    .line 645
    .line 646
    if-eqz v97, :cond_2f

    .line 647
    .line 648
    const-wide/32 v98, 0x10000000

    .line 649
    .line 650
    .line 651
    or-long v16, v16, v98

    .line 652
    .line 653
    or-long v51, v51, v68

    .line 654
    .line 655
    goto :goto_28

    .line 656
    :cond_2f
    or-long v16, v16, v94

    .line 657
    .line 658
    const-wide/32 v98, 0x80080

    .line 659
    .line 660
    .line 661
    or-long v51, v51, v98

    .line 662
    .line 663
    :cond_30
    :goto_28
    move-object/from16 v93, v14

    .line 664
    .line 665
    if-eqz v97, :cond_31

    .line 666
    .line 667
    iget-object v14, v1, Lq8/Bb;->e0:Landroid/view/View;

    .line 668
    .line 669
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 670
    .line 671
    .line 672
    move-result-object v14

    .line 673
    move-object/from16 v98, v15

    .line 674
    .line 675
    const v15, 0x7f0807b0

    .line 676
    .line 677
    .line 678
    invoke-static {v14, v15}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 679
    .line 680
    .line 681
    move-result-object v14

    .line 682
    goto :goto_29

    .line 683
    :cond_31
    move-object/from16 v98, v15

    .line 684
    .line 685
    move-object/from16 v14, v96

    .line 686
    .line 687
    :goto_29
    if-eqz v97, :cond_32

    .line 688
    .line 689
    iget-object v15, v1, Lq8/Bb;->f0:Landroid/view/View;

    .line 690
    .line 691
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 692
    .line 693
    .line 694
    move-result-object v15

    .line 695
    move-object/from16 v99, v14

    .line 696
    .line 697
    const v14, 0x7f08084d

    .line 698
    .line 699
    .line 700
    invoke-static {v15, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 701
    .line 702
    .line 703
    move-result-object v14

    .line 704
    goto :goto_2a

    .line 705
    :cond_32
    move-object/from16 v99, v14

    .line 706
    .line 707
    move-object/from16 v14, v96

    .line 708
    .line 709
    :goto_2a
    move-object v15, v14

    .line 710
    move-object/from16 v14, v99

    .line 711
    .line 712
    goto :goto_2b

    .line 713
    :cond_33
    move-object/from16 v93, v14

    .line 714
    .line 715
    move-object/from16 v98, v15

    .line 716
    .line 717
    move-object/from16 v14, v96

    .line 718
    .line 719
    move-object v15, v14

    .line 720
    const/16 v97, 0x0

    .line 721
    .line 722
    :goto_2b
    const-wide/32 v99, 0x110000

    .line 723
    .line 724
    .line 725
    and-long v101, v16, v99

    .line 726
    .line 727
    cmp-long v101, v101, v24

    .line 728
    .line 729
    const-wide/high16 v102, 0x200000000000000L

    .line 730
    .line 731
    const-wide/high16 v104, 0x400000000000000L

    .line 732
    .line 733
    if-eqz v101, :cond_3a

    .line 734
    .line 735
    if-nez v21, :cond_34

    .line 736
    .line 737
    move/from16 v106, v44

    .line 738
    .line 739
    goto :goto_2c

    .line 740
    :cond_34
    const/16 v106, 0x0

    .line 741
    .line 742
    :goto_2c
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 743
    .line 744
    .line 745
    move-result v107

    .line 746
    if-eqz v101, :cond_36

    .line 747
    .line 748
    if-eqz v106, :cond_35

    .line 749
    .line 750
    const-wide v108, 0x100000000000L

    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    :goto_2d
    or-long v16, v16, v108

    .line 756
    .line 757
    goto :goto_2e

    .line 758
    :cond_35
    const-wide v108, 0x80000000000L

    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    goto :goto_2d

    .line 764
    :cond_36
    :goto_2e
    and-long v108, v16, v99

    .line 765
    .line 766
    cmp-long v101, v108, v24

    .line 767
    .line 768
    if-eqz v101, :cond_38

    .line 769
    .line 770
    if-eqz v107, :cond_37

    .line 771
    .line 772
    or-long v16, v16, v104

    .line 773
    .line 774
    goto :goto_2f

    .line 775
    :cond_37
    or-long v16, v16, v102

    .line 776
    .line 777
    :cond_38
    :goto_2f
    if-eqz v107, :cond_39

    .line 778
    .line 779
    move/from16 v101, v35

    .line 780
    .line 781
    goto :goto_30

    .line 782
    :cond_39
    const/16 v101, 0x0

    .line 783
    .line 784
    :goto_30
    move/from16 v127, v101

    .line 785
    .line 786
    move-object/from16 v101, v14

    .line 787
    .line 788
    move/from16 v14, v127

    .line 789
    .line 790
    goto :goto_31

    .line 791
    :cond_3a
    move-object/from16 v101, v14

    .line 792
    .line 793
    const/4 v14, 0x0

    .line 794
    const/16 v106, 0x0

    .line 795
    .line 796
    :goto_31
    const-wide/32 v107, 0x120000

    .line 797
    .line 798
    .line 799
    and-long v109, v16, v107

    .line 800
    .line 801
    cmp-long v109, v109, v24

    .line 802
    .line 803
    if-eqz v109, :cond_41

    .line 804
    .line 805
    invoke-static/range {v22 .. v22}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 806
    .line 807
    .line 808
    move-result v110

    .line 809
    if-nez v22, :cond_3b

    .line 810
    .line 811
    move/from16 v111, v44

    .line 812
    .line 813
    goto :goto_32

    .line 814
    :cond_3b
    const/16 v111, 0x0

    .line 815
    .line 816
    :goto_32
    if-eqz v109, :cond_3d

    .line 817
    .line 818
    if-eqz v110, :cond_3c

    .line 819
    .line 820
    const-wide/16 v112, 0x1000

    .line 821
    .line 822
    :goto_33
    or-long v51, v51, v112

    .line 823
    .line 824
    goto :goto_34

    .line 825
    :cond_3c
    const-wide/16 v112, 0x800

    .line 826
    .line 827
    goto :goto_33

    .line 828
    :cond_3d
    :goto_34
    if-eqz v109, :cond_3f

    .line 829
    .line 830
    if-eqz v111, :cond_3e

    .line 831
    .line 832
    const-wide/32 v112, 0x4000000

    .line 833
    .line 834
    .line 835
    :goto_35
    or-long v16, v16, v112

    .line 836
    .line 837
    goto :goto_36

    .line 838
    :cond_3e
    const-wide/32 v112, 0x2000000

    .line 839
    .line 840
    .line 841
    goto :goto_35

    .line 842
    :cond_3f
    :goto_36
    if-eqz v110, :cond_40

    .line 843
    .line 844
    move/from16 v109, v35

    .line 845
    .line 846
    goto :goto_37

    .line 847
    :cond_40
    const/16 v109, 0x0

    .line 848
    .line 849
    :goto_37
    move/from16 v127, v109

    .line 850
    .line 851
    move/from16 v109, v10

    .line 852
    .line 853
    move/from16 v10, v127

    .line 854
    .line 855
    goto :goto_38

    .line 856
    :cond_41
    move/from16 v109, v10

    .line 857
    .line 858
    const/4 v10, 0x0

    .line 859
    const/16 v111, 0x0

    .line 860
    .line 861
    :goto_38
    and-long v112, v16, v81

    .line 862
    .line 863
    cmp-long v110, v112, v24

    .line 864
    .line 865
    if-eqz v110, :cond_47

    .line 866
    .line 867
    move-object/from16 v110, v15

    .line 868
    .line 869
    const v15, 0x7f060452

    .line 870
    .line 871
    .line 872
    move-object/from16 v112, v2

    .line 873
    .line 874
    if-eqz v84, :cond_42

    .line 875
    .line 876
    iget-object v2, v1, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 877
    .line 878
    invoke-static {v2, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 879
    .line 880
    .line 881
    move-result v2

    .line 882
    goto :goto_39

    .line 883
    :cond_42
    invoke-virtual/range {v93 .. v93}, Ljava/lang/Integer;->intValue()I

    .line 884
    .line 885
    .line 886
    move-result v2

    .line 887
    :goto_39
    move/from16 v113, v2

    .line 888
    .line 889
    if-eqz v84, :cond_43

    .line 890
    .line 891
    iget-object v2, v1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 892
    .line 893
    invoke-static {v2, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 894
    .line 895
    .line 896
    move-result v2

    .line 897
    goto :goto_3a

    .line 898
    :cond_43
    invoke-virtual/range {v93 .. v93}, Ljava/lang/Integer;->intValue()I

    .line 899
    .line 900
    .line 901
    move-result v2

    .line 902
    :goto_3a
    move/from16 v114, v2

    .line 903
    .line 904
    if-eqz v84, :cond_44

    .line 905
    .line 906
    iget-object v2, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 907
    .line 908
    invoke-static {v2, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 909
    .line 910
    .line 911
    move-result v2

    .line 912
    goto :goto_3b

    .line 913
    :cond_44
    invoke-virtual/range {v93 .. v93}, Ljava/lang/Integer;->intValue()I

    .line 914
    .line 915
    .line 916
    move-result v2

    .line 917
    :goto_3b
    move/from16 v115, v0

    .line 918
    .line 919
    if-eqz v84, :cond_45

    .line 920
    .line 921
    iget-object v0, v1, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 922
    .line 923
    invoke-static {v0, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 924
    .line 925
    .line 926
    move-result v0

    .line 927
    goto :goto_3c

    .line 928
    :cond_45
    invoke-virtual/range {v93 .. v93}, Ljava/lang/Integer;->intValue()I

    .line 929
    .line 930
    .line 931
    move-result v0

    .line 932
    :goto_3c
    if-eqz v84, :cond_46

    .line 933
    .line 934
    move/from16 v84, v0

    .line 935
    .line 936
    iget-object v0, v1, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 937
    .line 938
    invoke-static {v0, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 939
    .line 940
    .line 941
    move-result v0

    .line 942
    goto :goto_3d

    .line 943
    :cond_46
    move/from16 v84, v0

    .line 944
    .line 945
    invoke-virtual/range {v93 .. v93}, Ljava/lang/Integer;->intValue()I

    .line 946
    .line 947
    .line 948
    move-result v0

    .line 949
    :goto_3d
    const/high16 v15, 0x3f000000    # 0.5f

    .line 950
    .line 951
    invoke-static {v15, v2}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 952
    .line 953
    .line 954
    move-result v15

    .line 955
    move/from16 v93, v10

    .line 956
    .line 957
    move v10, v2

    .line 958
    move/from16 v2, v84

    .line 959
    .line 960
    move/from16 v84, v93

    .line 961
    .line 962
    move/from16 v93, v113

    .line 963
    .line 964
    move/from16 v113, v15

    .line 965
    .line 966
    move/from16 v15, v93

    .line 967
    .line 968
    move-object/from16 v93, v4

    .line 969
    .line 970
    move/from16 v4, v114

    .line 971
    .line 972
    goto :goto_3e

    .line 973
    :cond_47
    move/from16 v115, v0

    .line 974
    .line 975
    move-object/from16 v112, v2

    .line 976
    .line 977
    move-object/from16 v110, v15

    .line 978
    .line 979
    move-object/from16 v93, v4

    .line 980
    .line 981
    move/from16 v84, v10

    .line 982
    .line 983
    const/4 v0, 0x0

    .line 984
    const/4 v2, 0x0

    .line 985
    const/4 v4, 0x0

    .line 986
    const/4 v10, 0x0

    .line 987
    const/4 v15, 0x0

    .line 988
    const/16 v113, 0x0

    .line 989
    .line 990
    :goto_3e
    and-long v116, v16, v60

    .line 991
    .line 992
    cmp-long v114, v116, v24

    .line 993
    .line 994
    const-wide v116, 0x20000000000L

    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    if-eqz v114, :cond_49

    .line 1000
    .line 1001
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1002
    .line 1003
    .line 1004
    move-result v118

    .line 1005
    xor-int/lit8 v119, v118, 0x1

    .line 1006
    .line 1007
    if-eqz v114, :cond_4a

    .line 1008
    .line 1009
    if-nez v118, :cond_48

    .line 1010
    .line 1011
    const-wide v120, 0x40000000000L

    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    or-long v16, v16, v120

    .line 1017
    .line 1018
    goto :goto_3f

    .line 1019
    :cond_48
    or-long v16, v16, v116

    .line 1020
    .line 1021
    goto :goto_3f

    .line 1022
    :cond_49
    const/16 v119, 0x0

    .line 1023
    .line 1024
    :cond_4a
    :goto_3f
    and-long v78, v16, v78

    .line 1025
    .line 1026
    cmp-long v78, v78, v24

    .line 1027
    .line 1028
    const-wide/high16 v120, 0x8000000000000L

    .line 1029
    .line 1030
    if-nez v78, :cond_4b

    .line 1031
    .line 1032
    and-long v78, v51, v58

    .line 1033
    .line 1034
    cmp-long v78, v78, v24

    .line 1035
    .line 1036
    if-eqz v78, :cond_4f

    .line 1037
    .line 1038
    :cond_4b
    and-long v78, v51, v58

    .line 1039
    .line 1040
    cmp-long v78, v78, v24

    .line 1041
    .line 1042
    if-eqz v78, :cond_4f

    .line 1043
    .line 1044
    invoke-static/range {v18 .. v18}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1045
    .line 1046
    .line 1047
    move-result v78

    .line 1048
    and-long v122, v16, v68

    .line 1049
    .line 1050
    cmp-long v79, v122, v24

    .line 1051
    .line 1052
    if-eqz v79, :cond_4d

    .line 1053
    .line 1054
    if-eqz v78, :cond_4c

    .line 1055
    .line 1056
    or-long v16, v16, v76

    .line 1057
    .line 1058
    or-long v51, v51, v74

    .line 1059
    .line 1060
    goto :goto_40

    .line 1061
    :cond_4c
    or-long v16, v16, v72

    .line 1062
    .line 1063
    or-long v51, v51, v70

    .line 1064
    .line 1065
    :cond_4d
    :goto_40
    xor-int/lit8 v70, v78, 0x1

    .line 1066
    .line 1067
    and-long v71, v51, v58

    .line 1068
    .line 1069
    cmp-long v71, v71, v24

    .line 1070
    .line 1071
    if-eqz v71, :cond_50

    .line 1072
    .line 1073
    if-nez v78, :cond_4e

    .line 1074
    .line 1075
    const-wide/high16 v71, 0x10000000000000L

    .line 1076
    .line 1077
    or-long v16, v16, v71

    .line 1078
    .line 1079
    goto :goto_41

    .line 1080
    :cond_4e
    or-long v16, v16, v120

    .line 1081
    .line 1082
    goto :goto_41

    .line 1083
    :cond_4f
    const/16 v70, 0x0

    .line 1084
    .line 1085
    :cond_50
    :goto_41
    and-long v71, v16, v94

    .line 1086
    .line 1087
    cmp-long v71, v71, v24

    .line 1088
    .line 1089
    if-eqz v71, :cond_51

    .line 1090
    .line 1091
    invoke-static/range {v20 .. v20}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 1092
    .line 1093
    .line 1094
    move-result v20

    .line 1095
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1096
    .line 1097
    .line 1098
    move-result-object v20

    .line 1099
    goto :goto_42

    .line 1100
    :cond_51
    move-object/from16 v20, v96

    .line 1101
    .line 1102
    :goto_42
    and-long v71, v16, v107

    .line 1103
    .line 1104
    cmp-long v71, v71, v24

    .line 1105
    .line 1106
    if-eqz v71, :cond_53

    .line 1107
    .line 1108
    if-eqz v111, :cond_52

    .line 1109
    .line 1110
    const-string v71, ""

    .line 1111
    .line 1112
    goto :goto_43

    .line 1113
    :cond_52
    move-object/from16 v71, v22

    .line 1114
    .line 1115
    :goto_43
    invoke-static/range {v71 .. v71}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v71

    .line 1119
    move-object/from16 v124, v71

    .line 1120
    .line 1121
    goto :goto_44

    .line 1122
    :cond_53
    move-object/from16 v124, v96

    .line 1123
    .line 1124
    :goto_44
    and-long v71, v16, v91

    .line 1125
    .line 1126
    cmp-long v71, v71, v24

    .line 1127
    .line 1128
    if-eqz v71, :cond_55

    .line 1129
    .line 1130
    if-eqz v97, :cond_54

    .line 1131
    .line 1132
    move-object/from16 v20, v96

    .line 1133
    .line 1134
    :cond_54
    move-object/from16 v71, v3

    .line 1135
    .line 1136
    move-object/from16 v3, v20

    .line 1137
    .line 1138
    goto :goto_45

    .line 1139
    :cond_55
    move-object/from16 v71, v3

    .line 1140
    .line 1141
    move-object/from16 v3, v96

    .line 1142
    .line 1143
    :goto_45
    and-long v72, v16, v37

    .line 1144
    .line 1145
    cmp-long v20, v72, v24

    .line 1146
    .line 1147
    if-eqz v20, :cond_57

    .line 1148
    .line 1149
    if-eqz v41, :cond_56

    .line 1150
    .line 1151
    const-string v41, ""

    .line 1152
    .line 1153
    goto :goto_46

    .line 1154
    :cond_56
    move-object/from16 v41, v53

    .line 1155
    .line 1156
    :goto_46
    invoke-static/range {v41 .. v41}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 1157
    .line 1158
    .line 1159
    move-result-object v41

    .line 1160
    move-object/from16 v127, v41

    .line 1161
    .line 1162
    move/from16 v41, v12

    .line 1163
    .line 1164
    move-object/from16 v12, v127

    .line 1165
    .line 1166
    goto :goto_47

    .line 1167
    :cond_57
    move/from16 v41, v12

    .line 1168
    .line 1169
    move-object/from16 v12, v96

    .line 1170
    .line 1171
    :goto_47
    and-long v72, v16, v99

    .line 1172
    .line 1173
    cmp-long v72, v72, v24

    .line 1174
    .line 1175
    if-eqz v72, :cond_59

    .line 1176
    .line 1177
    if-eqz v106, :cond_58

    .line 1178
    .line 1179
    const-string v72, ""

    .line 1180
    .line 1181
    goto :goto_48

    .line 1182
    :cond_58
    move-object/from16 v72, v21

    .line 1183
    .line 1184
    :goto_48
    invoke-static/range {v72 .. v72}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 1185
    .line 1186
    .line 1187
    move-result-object v72

    .line 1188
    move-object/from16 v127, v72

    .line 1189
    .line 1190
    move-object/from16 v72, v3

    .line 1191
    .line 1192
    move-object/from16 v3, v127

    .line 1193
    .line 1194
    goto :goto_49

    .line 1195
    :cond_59
    move-object/from16 v72, v3

    .line 1196
    .line 1197
    move-object/from16 v3, v96

    .line 1198
    .line 1199
    :goto_49
    and-long v73, v16, v68

    .line 1200
    .line 1201
    cmp-long v73, v73, v24

    .line 1202
    .line 1203
    if-eqz v73, :cond_5b

    .line 1204
    .line 1205
    if-eqz v80, :cond_5a

    .line 1206
    .line 1207
    const-string v18, ""

    .line 1208
    .line 1209
    :cond_5a
    invoke-static/range {v18 .. v18}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 1210
    .line 1211
    .line 1212
    move-result-object v96

    .line 1213
    :cond_5b
    move/from16 v18, v11

    .line 1214
    .line 1215
    move-object/from16 v11, v96

    .line 1216
    .line 1217
    and-long v73, v16, v120

    .line 1218
    .line 1219
    cmp-long v73, v73, v24

    .line 1220
    .line 1221
    if-eqz v73, :cond_5e

    .line 1222
    .line 1223
    invoke-static/range {v53 .. v53}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1224
    .line 1225
    .line 1226
    move-result v53

    .line 1227
    if-eqz v20, :cond_5d

    .line 1228
    .line 1229
    if-eqz v53, :cond_5c

    .line 1230
    .line 1231
    or-long v16, v16, v49

    .line 1232
    .line 1233
    or-long v51, v51, v47

    .line 1234
    .line 1235
    goto :goto_4a

    .line 1236
    :cond_5c
    or-long v16, v16, v45

    .line 1237
    .line 1238
    or-long v51, v51, v42

    .line 1239
    .line 1240
    :cond_5d
    :goto_4a
    xor-int/lit8 v20, v53, 0x1

    .line 1241
    .line 1242
    goto :goto_4b

    .line 1243
    :cond_5e
    const/16 v20, 0x0

    .line 1244
    .line 1245
    :goto_4b
    and-long v42, v16, v116

    .line 1246
    .line 1247
    cmp-long v42, v42, v24

    .line 1248
    .line 1249
    if-eqz v42, :cond_61

    .line 1250
    .line 1251
    invoke-static/range {v93 .. v93}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v42

    .line 1255
    and-long v45, v16, v33

    .line 1256
    .line 1257
    cmp-long v43, v45, v24

    .line 1258
    .line 1259
    if-eqz v43, :cond_60

    .line 1260
    .line 1261
    if-eqz v42, :cond_5f

    .line 1262
    .line 1263
    or-long v16, v16, v31

    .line 1264
    .line 1265
    goto :goto_4c

    .line 1266
    :cond_5f
    or-long v16, v16, v29

    .line 1267
    .line 1268
    :cond_60
    :goto_4c
    xor-int/lit8 v29, v42, 0x1

    .line 1269
    .line 1270
    goto :goto_4d

    .line 1271
    :cond_61
    const/16 v29, 0x0

    .line 1272
    .line 1273
    :goto_4d
    and-long v30, v16, v60

    .line 1274
    .line 1275
    cmp-long v30, v30, v24

    .line 1276
    .line 1277
    const-wide/high16 v31, 0x2000000000000L

    .line 1278
    .line 1279
    if-eqz v30, :cond_64

    .line 1280
    .line 1281
    if-eqz v119, :cond_62

    .line 1282
    .line 1283
    move/from16 v29, v44

    .line 1284
    .line 1285
    :cond_62
    if-eqz v30, :cond_65

    .line 1286
    .line 1287
    if-eqz v29, :cond_63

    .line 1288
    .line 1289
    const-wide/high16 v42, 0x4000000000000L

    .line 1290
    .line 1291
    or-long v16, v16, v42

    .line 1292
    .line 1293
    goto :goto_4e

    .line 1294
    :cond_63
    or-long v16, v16, v31

    .line 1295
    .line 1296
    goto :goto_4e

    .line 1297
    :cond_64
    const/16 v29, 0x0

    .line 1298
    .line 1299
    :cond_65
    :goto_4e
    and-long v42, v51, v58

    .line 1300
    .line 1301
    cmp-long v30, v42, v24

    .line 1302
    .line 1303
    if-eqz v30, :cond_66

    .line 1304
    .line 1305
    if-eqz v70, :cond_67

    .line 1306
    .line 1307
    move/from16 v20, v44

    .line 1308
    .line 1309
    goto :goto_4f

    .line 1310
    :cond_66
    const/16 v20, 0x0

    .line 1311
    .line 1312
    :cond_67
    :goto_4f
    and-long v42, v16, v56

    .line 1313
    .line 1314
    cmp-long v30, v42, v24

    .line 1315
    .line 1316
    if-eqz v30, :cond_6a

    .line 1317
    .line 1318
    if-eqz v19, :cond_68

    .line 1319
    .line 1320
    goto :goto_50

    .line 1321
    :cond_68
    const/16 v20, 0x0

    .line 1322
    .line 1323
    :goto_50
    if-eqz v20, :cond_69

    .line 1324
    .line 1325
    const/16 v20, 0x0

    .line 1326
    .line 1327
    goto :goto_51

    .line 1328
    :cond_69
    move/from16 v20, v35

    .line 1329
    .line 1330
    :goto_51
    move/from16 v125, v20

    .line 1331
    .line 1332
    goto :goto_52

    .line 1333
    :cond_6a
    const/16 v125, 0x0

    .line 1334
    .line 1335
    :goto_52
    and-long v30, v16, v31

    .line 1336
    .line 1337
    cmp-long v20, v30, v24

    .line 1338
    .line 1339
    if-eqz v20, :cond_6b

    .line 1340
    .line 1341
    invoke-static/range {v22 .. v22}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1342
    .line 1343
    .line 1344
    move-result v20

    .line 1345
    xor-int/lit8 v20, v20, 0x1

    .line 1346
    .line 1347
    goto :goto_53

    .line 1348
    :cond_6b
    const/16 v20, 0x0

    .line 1349
    .line 1350
    :goto_53
    and-long v30, v16, v60

    .line 1351
    .line 1352
    cmp-long v22, v30, v24

    .line 1353
    .line 1354
    const-wide v30, 0x2000000000L

    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    if-eqz v22, :cond_6e

    .line 1360
    .line 1361
    if-eqz v29, :cond_6c

    .line 1362
    .line 1363
    move/from16 v20, v44

    .line 1364
    .line 1365
    :cond_6c
    if-eqz v22, :cond_6f

    .line 1366
    .line 1367
    if-eqz v20, :cond_6d

    .line 1368
    .line 1369
    const-wide v42, 0x4000000000L

    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    or-long v16, v16, v42

    .line 1375
    .line 1376
    goto :goto_54

    .line 1377
    :cond_6d
    or-long v16, v16, v30

    .line 1378
    .line 1379
    goto :goto_54

    .line 1380
    :cond_6e
    const/16 v20, 0x0

    .line 1381
    .line 1382
    :cond_6f
    :goto_54
    and-long v29, v16, v30

    .line 1383
    .line 1384
    cmp-long v22, v29, v24

    .line 1385
    .line 1386
    if-eqz v22, :cond_72

    .line 1387
    .line 1388
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1389
    .line 1390
    .line 1391
    move-result v21

    .line 1392
    and-long v29, v16, v99

    .line 1393
    .line 1394
    cmp-long v22, v29, v24

    .line 1395
    .line 1396
    if-eqz v22, :cond_71

    .line 1397
    .line 1398
    if-eqz v21, :cond_70

    .line 1399
    .line 1400
    or-long v16, v16, v104

    .line 1401
    .line 1402
    goto :goto_55

    .line 1403
    :cond_70
    or-long v16, v16, v102

    .line 1404
    .line 1405
    :cond_71
    :goto_55
    xor-int/lit8 v21, v21, 0x1

    .line 1406
    .line 1407
    :goto_56
    move-wide/from16 v29, v16

    .line 1408
    .line 1409
    goto :goto_57

    .line 1410
    :cond_72
    const/16 v21, 0x0

    .line 1411
    .line 1412
    goto :goto_56

    .line 1413
    :goto_57
    and-long v16, v29, v60

    .line 1414
    .line 1415
    cmp-long v16, v16, v24

    .line 1416
    .line 1417
    if-eqz v16, :cond_74

    .line 1418
    .line 1419
    if-eqz v20, :cond_73

    .line 1420
    .line 1421
    goto :goto_58

    .line 1422
    :cond_73
    move/from16 v44, v21

    .line 1423
    .line 1424
    goto :goto_58

    .line 1425
    :cond_74
    const/16 v44, 0x0

    .line 1426
    .line 1427
    :goto_58
    and-long v16, v29, v54

    .line 1428
    .line 1429
    cmp-long v31, v16, v24

    .line 1430
    .line 1431
    if-eqz v31, :cond_77

    .line 1432
    .line 1433
    if-eqz v19, :cond_75

    .line 1434
    .line 1435
    goto :goto_59

    .line 1436
    :cond_75
    const/16 v44, 0x0

    .line 1437
    .line 1438
    :goto_59
    if-eqz v44, :cond_76

    .line 1439
    .line 1440
    const/16 v35, 0x0

    .line 1441
    .line 1442
    :cond_76
    move/from16 v126, v35

    .line 1443
    .line 1444
    goto :goto_5a

    .line 1445
    :cond_77
    const/16 v126, 0x0

    .line 1446
    .line 1447
    :goto_5a
    and-long v16, v29, v81

    .line 1448
    .line 1449
    cmp-long v16, v16, v24

    .line 1450
    .line 1451
    if-eqz v16, :cond_78

    .line 1452
    .line 1453
    move/from16 v16, v13

    .line 1454
    .line 1455
    iget-object v13, v1, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1456
    .line 1457
    invoke-virtual {v13, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1458
    .line 1459
    .line 1460
    iget-object v2, v1, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1461
    .line 1462
    invoke-virtual {v2, v15}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1463
    .line 1464
    .line 1465
    iget-object v2, v1, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1466
    .line 1467
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1468
    .line 1469
    .line 1470
    iget-object v0, v1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1471
    .line 1472
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1473
    .line 1474
    .line 1475
    iget-object v0, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1476
    .line 1477
    invoke-virtual {v0, v10}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1478
    .line 1479
    .line 1480
    iget-object v0, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1481
    .line 1482
    invoke-static/range {v113 .. v113}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1483
    .line 1484
    .line 1485
    move-result-object v2

    .line 1486
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 1487
    .line 1488
    .line 1489
    goto :goto_5b

    .line 1490
    :cond_78
    move/from16 v16, v13

    .line 1491
    .line 1492
    :goto_5b
    and-long v19, v29, v99

    .line 1493
    .line 1494
    cmp-long v0, v19, v24

    .line 1495
    .line 1496
    if-eqz v0, :cond_79

    .line 1497
    .line 1498
    iget-object v0, v1, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1499
    .line 1500
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1501
    .line 1502
    .line 1503
    iget-object v0, v1, Lq8/Bb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1504
    .line 1505
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 1506
    .line 1507
    .line 1508
    :cond_79
    and-long v2, v29, v37

    .line 1509
    .line 1510
    cmp-long v0, v2, v24

    .line 1511
    .line 1512
    if-eqz v0, :cond_7a

    .line 1513
    .line 1514
    iget-object v0, v1, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1515
    .line 1516
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1517
    .line 1518
    .line 1519
    iget-object v0, v1, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1520
    .line 1521
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1522
    .line 1523
    .line 1524
    iget-object v0, v1, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1525
    .line 1526
    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 1527
    .line 1528
    .line 1529
    :cond_7a
    and-long v2, v29, v68

    .line 1530
    .line 1531
    cmp-long v0, v2, v24

    .line 1532
    .line 1533
    if-eqz v0, :cond_7b

    .line 1534
    .line 1535
    iget-object v0, v1, Lq8/Bb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1536
    .line 1537
    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 1538
    .line 1539
    .line 1540
    iget-object v0, v1, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1541
    .line 1542
    invoke-static {v0, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1543
    .line 1544
    .line 1545
    iget-object v0, v1, Lq8/Bb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1546
    .line 1547
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 1548
    .line 1549
    .line 1550
    :cond_7b
    const-wide/32 v2, 0x100004

    .line 1551
    .line 1552
    .line 1553
    and-long v2, v29, v2

    .line 1554
    .line 1555
    cmp-long v0, v2, v24

    .line 1556
    .line 1557
    if-eqz v0, :cond_7c

    .line 1558
    .line 1559
    iget-object v0, v1, Lq8/Bb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1560
    .line 1561
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1562
    .line 1563
    .line 1564
    :cond_7c
    and-long v2, v29, v87

    .line 1565
    .line 1566
    cmp-long v0, v2, v24

    .line 1567
    .line 1568
    if-eqz v0, :cond_7d

    .line 1569
    .line 1570
    iget-object v0, v1, Lq8/Bb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1571
    .line 1572
    move/from16 v2, v16

    .line 1573
    .line 1574
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1575
    .line 1576
    .line 1577
    :cond_7d
    and-long v2, v29, v62

    .line 1578
    .line 1579
    cmp-long v0, v2, v24

    .line 1580
    .line 1581
    if-eqz v0, :cond_7e

    .line 1582
    .line 1583
    iget-object v0, v1, Lq8/Bb;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 1584
    .line 1585
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 1586
    .line 1587
    move/from16 v11, v18

    .line 1588
    .line 1589
    invoke-direct {v2, v11}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 1590
    .line 1591
    .line 1592
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1593
    .line 1594
    .line 1595
    iget-object v0, v1, Lq8/Bb;->h0:Lcom/google/android/material/card/MaterialCardView;

    .line 1596
    .line 1597
    invoke-virtual {v0, v11}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 1598
    .line 1599
    .line 1600
    :cond_7e
    const-wide/32 v2, 0x100000

    .line 1601
    .line 1602
    .line 1603
    and-long v2, v29, v2

    .line 1604
    .line 1605
    cmp-long v0, v2, v24

    .line 1606
    .line 1607
    if-eqz v0, :cond_7f

    .line 1608
    .line 1609
    iget-object v0, v1, Lq8/Bb;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 1610
    .line 1611
    const/4 v2, 0x0

    .line 1612
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 1613
    .line 1614
    .line 1615
    :cond_7f
    and-long v2, v29, v66

    .line 1616
    .line 1617
    cmp-long v0, v2, v24

    .line 1618
    .line 1619
    if-eqz v0, :cond_80

    .line 1620
    .line 1621
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1622
    .line 1623
    move-object v13, v0

    .line 1624
    check-cast v13, Lq8/w0;

    .line 1625
    .line 1626
    iget-object v14, v1, Lq8/Bb;->d0:Lcom/apple/android/music/common/CustomImageView;

    .line 1627
    .line 1628
    sget-object v19, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 1629
    .line 1630
    sget-object v20, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 1631
    .line 1632
    const/16 v17, 0x0

    .line 1633
    .line 1634
    const/16 v18, 0x0

    .line 1635
    .line 1636
    const/16 v16, 0x0

    .line 1637
    .line 1638
    move-object/from16 v21, v23

    .line 1639
    .line 1640
    const/16 v23, 0x0

    .line 1641
    .line 1642
    move/from16 v22, v36

    .line 1643
    .line 1644
    move-object/from16 v15, v98

    .line 1645
    .line 1646
    move-object/from16 v0, v101

    .line 1647
    .line 1648
    move-object/from16 v2, v110

    .line 1649
    .line 1650
    invoke-static/range {v13 .. v23}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 1651
    .line 1652
    .line 1653
    goto :goto_5c

    .line 1654
    :cond_80
    move-object/from16 v0, v101

    .line 1655
    .line 1656
    move-object/from16 v2, v110

    .line 1657
    .line 1658
    :goto_5c
    and-long v3, v29, v91

    .line 1659
    .line 1660
    cmp-long v3, v3, v24

    .line 1661
    .line 1662
    if-eqz v3, :cond_81

    .line 1663
    .line 1664
    iget-object v3, v1, Lq8/Bb;->e0:Landroid/view/View;

    .line 1665
    .line 1666
    invoke-virtual {v3, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1667
    .line 1668
    .line 1669
    iget-object v0, v1, Lq8/Bb;->e0:Landroid/view/View;

    .line 1670
    .line 1671
    const v3, 0x106000d

    .line 1672
    .line 1673
    .line 1674
    invoke-static {v0, v3}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 1675
    .line 1676
    .line 1677
    move-result v3

    .line 1678
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1679
    .line 1680
    .line 1681
    move-result-object v3

    .line 1682
    move-object/from16 v4, v72

    .line 1683
    .line 1684
    invoke-static {v0, v3, v4}, Lq8/T1;->q(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 1685
    .line 1686
    .line 1687
    iget-object v0, v1, Lq8/Bb;->f0:Landroid/view/View;

    .line 1688
    .line 1689
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 1690
    .line 1691
    .line 1692
    iget-object v0, v1, Lq8/Bb;->f0:Landroid/view/View;

    .line 1693
    .line 1694
    const v2, 0x106000d

    .line 1695
    .line 1696
    .line 1697
    invoke-static {v0, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 1698
    .line 1699
    .line 1700
    move-result v2

    .line 1701
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1702
    .line 1703
    .line 1704
    move-result-object v2

    .line 1705
    invoke-static {v0, v4, v2}, Lq8/T1;->q(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 1706
    .line 1707
    .line 1708
    :cond_81
    if-eqz v31, :cond_82

    .line 1709
    .line 1710
    iget-object v0, v1, Lq8/Bb;->e0:Landroid/view/View;

    .line 1711
    .line 1712
    move/from16 v2, v126

    .line 1713
    .line 1714
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1715
    .line 1716
    .line 1717
    :cond_82
    and-long v2, v29, v56

    .line 1718
    .line 1719
    cmp-long v0, v2, v24

    .line 1720
    .line 1721
    if-eqz v0, :cond_83

    .line 1722
    .line 1723
    iget-object v0, v1, Lq8/Bb;->f0:Landroid/view/View;

    .line 1724
    .line 1725
    move/from16 v2, v125

    .line 1726
    .line 1727
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1728
    .line 1729
    .line 1730
    :cond_83
    and-long v2, v29, v64

    .line 1731
    .line 1732
    cmp-long v0, v2, v24

    .line 1733
    .line 1734
    if-eqz v0, :cond_84

    .line 1735
    .line 1736
    iget-object v0, v1, Lq8/Bb;->g0:Landroid/view/View;

    .line 1737
    .line 1738
    move/from16 v12, v41

    .line 1739
    .line 1740
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 1741
    .line 1742
    .line 1743
    :cond_84
    const-wide/32 v2, 0x102000

    .line 1744
    .line 1745
    .line 1746
    and-long v2, v29, v2

    .line 1747
    .line 1748
    cmp-long v0, v2, v24

    .line 1749
    .line 1750
    if-eqz v0, :cond_85

    .line 1751
    .line 1752
    iget-object v0, v1, Lq8/Cb;->F0:Lq8/Rd;

    .line 1753
    .line 1754
    move-object/from16 v2, v71

    .line 1755
    .line 1756
    invoke-virtual {v0, v2}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 1757
    .line 1758
    .line 1759
    :cond_85
    and-long v2, v29, v33

    .line 1760
    .line 1761
    cmp-long v0, v2, v24

    .line 1762
    .line 1763
    if-eqz v0, :cond_87

    .line 1764
    .line 1765
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 1766
    .line 1767
    const/16 v2, 0xb

    .line 1768
    .line 1769
    if-lt v0, v2, :cond_86

    .line 1770
    .line 1771
    iget-object v0, v1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1772
    .line 1773
    move/from16 v2, v40

    .line 1774
    .line 1775
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 1776
    .line 1777
    .line 1778
    :cond_86
    iget-object v0, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1779
    .line 1780
    move-object/from16 v2, v93

    .line 1781
    .line 1782
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1783
    .line 1784
    .line 1785
    iget-object v0, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1786
    .line 1787
    move/from16 v5, v39

    .line 1788
    .line 1789
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 1790
    .line 1791
    .line 1792
    goto :goto_5d

    .line 1793
    :cond_87
    move-object/from16 v2, v93

    .line 1794
    .line 1795
    :goto_5d
    and-long v3, v29, v107

    .line 1796
    .line 1797
    cmp-long v0, v3, v24

    .line 1798
    .line 1799
    if-eqz v0, :cond_88

    .line 1800
    .line 1801
    iget-object v0, v1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1802
    .line 1803
    move-object/from16 v3, v124

    .line 1804
    .line 1805
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1806
    .line 1807
    .line 1808
    iget-object v0, v1, Lq8/Bb;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1809
    .line 1810
    move/from16 v3, v84

    .line 1811
    .line 1812
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 1813
    .line 1814
    .line 1815
    :cond_88
    and-long v3, v29, v26

    .line 1816
    .line 1817
    cmp-long v0, v3, v24

    .line 1818
    .line 1819
    if-eqz v0, :cond_89

    .line 1820
    .line 1821
    iget-object v0, v1, Lq8/Bb;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1822
    .line 1823
    move/from16 v3, v115

    .line 1824
    .line 1825
    invoke-static {v0, v3, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1826
    .line 1827
    .line 1828
    :cond_89
    and-long v2, v29, v89

    .line 1829
    .line 1830
    cmp-long v0, v2, v24

    .line 1831
    .line 1832
    if-eqz v0, :cond_8a

    .line 1833
    .line 1834
    iget-object v0, v1, Lq8/Bb;->k0:Lq8/D3;

    .line 1835
    .line 1836
    move-object/from16 v2, v112

    .line 1837
    .line 1838
    invoke-virtual {v0, v2}, Lq8/D3;->o0(Ljava/lang/String;)V

    .line 1839
    .line 1840
    .line 1841
    iget-object v0, v1, Lq8/Bb;->k0:Lq8/D3;

    .line 1842
    .line 1843
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1844
    .line 1845
    move/from16 v2, v109

    .line 1846
    .line 1847
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1848
    .line 1849
    .line 1850
    :cond_8a
    and-long v2, v29, v85

    .line 1851
    .line 1852
    cmp-long v0, v2, v24

    .line 1853
    .line 1854
    if-eqz v0, :cond_8b

    .line 1855
    .line 1856
    iget-object v0, v1, Lq8/Bb;->l0:Landroid/view/TextureView;

    .line 1857
    .line 1858
    move/from16 v2, v83

    .line 1859
    .line 1860
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1861
    .line 1862
    .line 1863
    :cond_8b
    iget-object v0, v1, Lq8/Cb;->F0:Lq8/Rd;

    .line 1864
    .line 1865
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1866
    .line 1867
    .line 1868
    iget-object v0, v1, Lq8/Bb;->k0:Lq8/D3;

    .line 1869
    .line 1870
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1871
    .line 1872
    .line 1873
    return-void

    .line 1874
    :catchall_0
    move-exception v0

    .line 1875
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1876
    throw v0
.end method

.method public final v()Z
    .locals 6

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Cb;->G0:J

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
    if-nez v0, :cond_3

    .line 10
    .line 11
    iget-wide v4, p0, Lq8/Cb;->H0:J

    .line 12
    .line 13
    cmp-long v0, v4, v2

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    iget-object v0, p0, Lq8/Cb;->F0:Lq8/Rd;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    return v1

    .line 28
    :cond_1
    iget-object p0, p0, Lq8/Bb;->k0:Lq8/D3;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    return v1

    .line 37
    :cond_2
    const/4 p0, 0x0

    .line 38
    return p0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    goto :goto_1

    .line 41
    :cond_3
    :goto_0
    :try_start_1
    monitor-exit p0

    .line 42
    return v1

    .line 43
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/32 v0, 0x100000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/Cb;->G0:J

    .line 6
    .line 7
    const-wide/16 v0, 0x0

    .line 8
    .line 9
    iput-wide v0, p0, Lq8/Cb;->H0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v0, p0, Lq8/Cb;->F0:Lq8/Rd;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/Bb;->k0:Lq8/D3;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

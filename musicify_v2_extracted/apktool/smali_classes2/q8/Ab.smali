.class public final Lq8/Ab;
.super Lq8/zb;
.source "MusicApp"


# static fields
.field public static final B0:Landroidx/databinding/ViewDataBinding$f;

.field public static final C0:Landroid/util/SparseIntArray;


# instance fields
.field public A0:J

.field public final z0:Lq8/Rd;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x12

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Ab;->B0:Landroidx/databinding/ViewDataBinding$f;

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
    const/16 v2, 0xa

    .line 19
    .line 20
    const/16 v3, 0xb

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
    sput-object v0, Lq8/Ab;->C0:Landroid/util/SparseIntArray;

    .line 46
    .line 47
    const v1, 0x7f0a0712

    .line 48
    .line 49
    .line 50
    const/16 v2, 0x9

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
    const/16 v2, 0xc

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 61
    .line 62
    .line 63
    const v1, 0x7f0a0aff

    .line 64
    .line 65
    .line 66
    const/16 v2, 0xd

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a0160

    .line 72
    .line 73
    .line 74
    const/16 v2, 0xe

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    const v1, 0x7f0a0a44

    .line 80
    .line 81
    .line 82
    const/16 v2, 0xf

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 85
    .line 86
    .line 87
    const v1, 0x7f0a0355

    .line 88
    .line 89
    .line 90
    const/16 v2, 0x10

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 93
    .line 94
    .line 95
    const v1, 0x7f0a013e

    .line 96
    .line 97
    .line 98
    const/16 v2, 0x11

    .line 99
    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Ab;->B0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/Ab;->C0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0x12

    .line 8
    .line 9
    move-object/from16 v4, p1

    .line 10
    .line 11
    invoke-static {v4, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v15

    .line 15
    const/16 v0, 0x11

    .line 16
    .line 17
    aget-object v0, v15, v0

    .line 18
    .line 19
    check-cast v0, Landroidx/constraintlayout/widget/Barrier;

    .line 20
    .line 21
    const/16 v0, 0xe

    .line 22
    .line 23
    aget-object v0, v15, v0

    .line 24
    .line 25
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 26
    .line 27
    const/16 v0, 0xc

    .line 28
    .line 29
    aget-object v0, v15, v0

    .line 30
    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, Landroid/view/View;

    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    aget-object v0, v15, v0

    .line 36
    .line 37
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 38
    .line 39
    const/16 v1, 0x8

    .line 40
    .line 41
    aget-object v1, v15, v1

    .line 42
    .line 43
    move-object v5, v1

    .line 44
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    const/16 v1, 0x10

    .line 47
    .line 48
    aget-object v1, v15, v1

    .line 49
    .line 50
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    aget-object v1, v15, v1

    .line 54
    .line 55
    move-object v6, v1

    .line 56
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/4 v1, 0x3

    .line 59
    aget-object v1, v15, v1

    .line 60
    .line 61
    move-object v7, v1

    .line 62
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 63
    .line 64
    const/4 v1, 0x2

    .line 65
    aget-object v1, v15, v1

    .line 66
    .line 67
    move-object v8, v1

    .line 68
    check-cast v8, Lcom/google/android/material/card/MaterialCardView;

    .line 69
    .line 70
    const/16 v1, 0x9

    .line 71
    .line 72
    aget-object v1, v15, v1

    .line 73
    .line 74
    move-object v9, v1

    .line 75
    check-cast v9, Landroid/view/View;

    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    aget-object v1, v15, v1

    .line 79
    .line 80
    move-object v10, v1

    .line 81
    check-cast v10, Lcom/google/android/material/card/MaterialCardView;

    .line 82
    .line 83
    const/16 v1, 0xf

    .line 84
    .line 85
    aget-object v1, v15, v1

    .line 86
    .line 87
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 88
    .line 89
    const/4 v1, 0x7

    .line 90
    aget-object v1, v15, v1

    .line 91
    .line 92
    move-object v11, v1

    .line 93
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 94
    .line 95
    const/4 v1, 0x6

    .line 96
    aget-object v1, v15, v1

    .line 97
    .line 98
    move-object v12, v1

    .line 99
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 100
    .line 101
    const/16 v1, 0xd

    .line 102
    .line 103
    aget-object v1, v15, v1

    .line 104
    .line 105
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 106
    .line 107
    const/16 v1, 0xb

    .line 108
    .line 109
    aget-object v1, v15, v1

    .line 110
    .line 111
    move-object v13, v1

    .line 112
    check-cast v13, Lq8/D3;

    .line 113
    .line 114
    const/4 v1, 0x4

    .line 115
    aget-object v1, v15, v1

    .line 116
    .line 117
    move-object v14, v1

    .line 118
    check-cast v14, Landroid/view/TextureView;

    .line 119
    .line 120
    move-object v1, v4

    .line 121
    move-object v4, v0

    .line 122
    move-object/from16 v0, p0

    .line 123
    .line 124
    invoke-direct/range {v0 .. v14}, Lq8/zb;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Lcom/google/android/material/card/MaterialCardView;Landroid/view/View;Lcom/google/android/material/card/MaterialCardView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lq8/D3;Landroid/view/TextureView;)V

    .line 125
    .line 126
    .line 127
    const-wide/16 v3, -0x1

    .line 128
    .line 129
    iput-wide v3, v0, Lq8/Ab;->A0:J

    .line 130
    .line 131
    iget-object v1, v0, Lq8/zb;->Y:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 132
    .line 133
    const/4 v3, 0x0

    .line 134
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    iget-object v1, v0, Lq8/zb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 138
    .line 139
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v1, v0, Lq8/zb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 143
    .line 144
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    iget-object v1, v0, Lq8/zb;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 148
    .line 149
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    iget-object v1, v0, Lq8/zb;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 153
    .line 154
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    const/16 v1, 0xa

    .line 158
    .line 159
    aget-object v1, v15, v1

    .line 160
    .line 161
    check-cast v1, Lq8/Rd;

    .line 162
    .line 163
    iput-object v1, v0, Lq8/Ab;->z0:Lq8/Rd;

    .line 164
    .line 165
    if-eqz v1, :cond_0

    .line 166
    .line 167
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 168
    .line 169
    :cond_0
    iget-object v1, v0, Lq8/zb;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 170
    .line 171
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, v0, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 175
    .line 176
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object v1, v0, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 180
    .line 181
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object v1, v0, Lq8/zb;->h0:Lq8/D3;

    .line 185
    .line 186
    if-eqz v1, :cond_1

    .line 187
    .line 188
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 189
    .line 190
    :cond_1
    iget-object v1, v0, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 191
    .line 192
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    const v1, 0x7f0a02dc

    .line 196
    .line 197
    .line 198
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {v0}, Lq8/Ab;->x()V

    .line 202
    .line 203
    .line 204
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    check-cast p3, Lq8/D3;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/Ab;->z0:Lq8/Rd;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lq8/zb;->h0:Lq8/D3;

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x48

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/zb;->n0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x4

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0x1cc

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/zb;->p0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x8

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0xdf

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
    iput-boolean p1, p0, Lq8/zb;->t0:Z

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x10

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0x88

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/zb;->j0:Ljava/lang/String;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x20

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 102
    .line 103
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 104
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 113
    throw p1

    .line 114
    :cond_3
    const/16 v1, 0xde

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    iput-boolean p1, p0, Lq8/zb;->v0:Z

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x40

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0xd1

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    iput-boolean p1, p0, Lq8/zb;->m0:Z

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x80

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/16 v1, 0x29

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/util/List;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/zb;->y0:Ljava/util/List;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x100

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 191
    .line 192
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 193
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :catchall_6
    move-exception p1

    .line 201
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 202
    throw p1

    .line 203
    :cond_6
    const/16 v1, 0x1a

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/zb;->o0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x200

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0x1c6

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/String;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/zb;->x0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x400

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Ab;->A0:J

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
    const/16 v1, 0xec

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/Boolean;

    .line 262
    .line 263
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 264
    .line 265
    .line 266
    move-result p1

    .line 267
    iput-boolean p1, p0, Lq8/zb;->w0:Z

    .line 268
    .line 269
    monitor-enter p0

    .line 270
    :try_start_12
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 271
    .line 272
    const-wide/16 v2, 0x800

    .line 273
    .line 274
    or-long/2addr p1, v2

    .line 275
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 276
    .line 277
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 278
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 282
    .line 283
    .line 284
    return v0

    .line 285
    :catchall_9
    move-exception p1

    .line 286
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 287
    throw p1

    .line 288
    :cond_9
    const/16 v1, 0x50

    .line 289
    .line 290
    if-ne v1, p1, :cond_a

    .line 291
    .line 292
    check-cast p2, Ljava/lang/String;

    .line 293
    .line 294
    iput-object p2, p0, Lq8/zb;->l0:Ljava/lang/String;

    .line 295
    .line 296
    monitor-enter p0

    .line 297
    :try_start_14
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 298
    .line 299
    const-wide/16 v2, 0x1000

    .line 300
    .line 301
    or-long/2addr p1, v2

    .line 302
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 303
    .line 304
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 305
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 309
    .line 310
    .line 311
    return v0

    .line 312
    :catchall_a
    move-exception p1

    .line 313
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 314
    throw p1

    .line 315
    :cond_a
    const/16 v1, 0x6c

    .line 316
    .line 317
    if-ne v1, p1, :cond_b

    .line 318
    .line 319
    check-cast p2, Ljava/lang/String;

    .line 320
    .line 321
    iput-object p2, p0, Lq8/zb;->s0:Ljava/lang/String;

    .line 322
    .line 323
    monitor-enter p0

    .line 324
    :try_start_16
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 325
    .line 326
    const-wide/16 v2, 0x2000

    .line 327
    .line 328
    or-long/2addr p1, v2

    .line 329
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 330
    .line 331
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 332
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 336
    .line 337
    .line 338
    return v0

    .line 339
    :catchall_b
    move-exception p1

    .line 340
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 341
    throw p1

    .line 342
    :cond_b
    const/16 v1, 0x1a8

    .line 343
    .line 344
    if-ne v1, p1, :cond_c

    .line 345
    .line 346
    check-cast p2, Ljava/lang/String;

    .line 347
    .line 348
    iput-object p2, p0, Lq8/zb;->r0:Ljava/lang/String;

    .line 349
    .line 350
    monitor-enter p0

    .line 351
    :try_start_18
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 352
    .line 353
    const-wide/16 v2, 0x4000

    .line 354
    .line 355
    or-long/2addr p1, v2

    .line 356
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 357
    .line 358
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 359
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 363
    .line 364
    .line 365
    return v0

    .line 366
    :catchall_c
    move-exception p1

    .line 367
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 368
    throw p1

    .line 369
    :cond_c
    const/16 v1, 0x83

    .line 370
    .line 371
    if-ne v1, p1, :cond_d

    .line 372
    .line 373
    check-cast p2, Ljava/lang/Integer;

    .line 374
    .line 375
    iput-object p2, p0, Lq8/zb;->u0:Ljava/lang/Integer;

    .line 376
    .line 377
    monitor-enter p0

    .line 378
    :try_start_1a
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 379
    .line 380
    const-wide/32 v2, 0x8000

    .line 381
    .line 382
    .line 383
    or-long/2addr p1, v2

    .line 384
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 385
    .line 386
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 387
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 391
    .line 392
    .line 393
    return v0

    .line 394
    :catchall_d
    move-exception p1

    .line 395
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 396
    throw p1

    .line 397
    :cond_d
    const/16 v1, 0x1b9

    .line 398
    .line 399
    if-ne v1, p1, :cond_e

    .line 400
    .line 401
    check-cast p2, Ljava/lang/String;

    .line 402
    .line 403
    iput-object p2, p0, Lq8/zb;->q0:Ljava/lang/String;

    .line 404
    .line 405
    monitor-enter p0

    .line 406
    :try_start_1c
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 407
    .line 408
    const-wide/32 v2, 0x10000

    .line 409
    .line 410
    .line 411
    or-long/2addr p1, v2

    .line 412
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 413
    .line 414
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 415
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 419
    .line 420
    .line 421
    return v0

    .line 422
    :catchall_e
    move-exception p1

    .line 423
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 424
    throw p1

    .line 425
    :cond_e
    const/16 v1, 0xbf

    .line 426
    .line 427
    if-ne v1, p1, :cond_f

    .line 428
    .line 429
    check-cast p2, Landroidx/lifecycle/H;

    .line 430
    .line 431
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 432
    .line 433
    .line 434
    iput-object p2, p0, Lq8/zb;->k0:Landroidx/lifecycle/H;

    .line 435
    .line 436
    monitor-enter p0

    .line 437
    :try_start_1e
    iget-wide p1, p0, Lq8/Ab;->A0:J

    .line 438
    .line 439
    const-wide/16 v2, 0x2

    .line 440
    .line 441
    or-long/2addr p1, v2

    .line 442
    iput-wide p1, p0, Lq8/Ab;->A0:J

    .line 443
    .line 444
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 445
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 449
    .line 450
    .line 451
    return v0

    .line 452
    :catchall_f
    move-exception p1

    .line 453
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 454
    throw p1

    .line 455
    :cond_f
    const/4 p0, 0x0

    .line 456
    return p0
.end method

.method public final l()V
    .locals 77

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ab;->A0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ab;->A0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/zb;->n0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/zb;->p0:Ljava/lang/String;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/zb;->t0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/zb;->j0:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/zb;->v0:Z

    .line 20
    .line 21
    iget-boolean v15, v1, Lq8/zb;->m0:Z

    .line 22
    .line 23
    iget-object v10, v1, Lq8/zb;->y0:Ljava/util/List;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/zb;->o0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/zb;->x0:Ljava/lang/String;

    .line 28
    .line 29
    iget-boolean v13, v1, Lq8/zb;->w0:Z

    .line 30
    .line 31
    iget-object v14, v1, Lq8/zb;->l0:Ljava/lang/String;

    .line 32
    .line 33
    move-wide/from16 v21, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/zb;->s0:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/zb;->r0:Ljava/lang/String;

    .line 38
    .line 39
    move-object/from16 v16, v0

    .line 40
    .line 41
    iget-object v0, v1, Lq8/zb;->u0:Ljava/lang/Integer;

    .line 42
    .line 43
    move-object/from16 v17, v0

    .line 44
    .line 45
    iget-object v0, v1, Lq8/zb;->q0:Ljava/lang/String;

    .line 46
    .line 47
    move-wide/from16 v18, v2

    .line 48
    .line 49
    iget-object v2, v1, Lq8/zb;->k0:Landroidx/lifecycle/H;

    .line 50
    .line 51
    const-wide/32 v23, 0x20004

    .line 52
    .line 53
    .line 54
    and-long v25, v18, v23

    .line 55
    .line 56
    cmp-long v3, v25, v21

    .line 57
    .line 58
    move-object/from16 v20, v2

    .line 59
    .line 60
    if-eqz v3, :cond_0

    .line 61
    .line 62
    invoke-static/range {v16 .. v16}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 63
    .line 64
    .line 65
    move-result v3

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/4 v3, 0x0

    .line 68
    :goto_0
    const-wide/32 v25, 0x20008

    .line 69
    .line 70
    .line 71
    and-long v27, v18, v25

    .line 72
    .line 73
    cmp-long v16, v27, v21

    .line 74
    .line 75
    const/16 v27, 0x8

    .line 76
    .line 77
    if-eqz v16, :cond_3

    .line 78
    .line 79
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    if-eqz v16, :cond_2

    .line 84
    .line 85
    if-eqz v6, :cond_1

    .line 86
    .line 87
    const-wide v28, 0x80000000L

    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    :goto_1
    or-long v18, v18, v28

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_1
    const-wide/32 v28, 0x40000000

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    :goto_2
    if-eqz v6, :cond_3

    .line 100
    .line 101
    move/from16 v6, v27

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_3
    const/4 v6, 0x0

    .line 105
    :goto_3
    const-wide/32 v28, 0x30010

    .line 106
    .line 107
    .line 108
    and-long v30, v18, v28

    .line 109
    .line 110
    cmp-long v16, v30, v21

    .line 111
    .line 112
    const v2, 0x7f060452

    .line 113
    .line 114
    .line 115
    const-wide/32 v31, 0x30000

    .line 116
    .line 117
    .line 118
    if-eqz v16, :cond_8

    .line 119
    .line 120
    and-long v33, v18, v31

    .line 121
    .line 122
    cmp-long v16, v33, v21

    .line 123
    .line 124
    if-eqz v16, :cond_8

    .line 125
    .line 126
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 127
    .line 128
    .line 129
    move-result v33

    .line 130
    if-eqz v16, :cond_5

    .line 131
    .line 132
    if-eqz v33, :cond_4

    .line 133
    .line 134
    const-wide v34, 0x28000000000L

    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    :goto_4
    or-long v18, v18, v34

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_4
    const-wide v34, 0x14000000000L

    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_5
    :goto_5
    if-eqz v33, :cond_6

    .line 149
    .line 150
    move/from16 v16, v27

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_6
    const/16 v16, 0x0

    .line 154
    .line 155
    :goto_6
    if-eqz v33, :cond_7

    .line 156
    .line 157
    move-object/from16 v33, v4

    .line 158
    .line 159
    iget-object v4, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 160
    .line 161
    :goto_7
    invoke-static {v4, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    goto :goto_8

    .line 166
    :cond_7
    move-object/from16 v33, v4

    .line 167
    .line 168
    iget-object v4, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 169
    .line 170
    const v2, 0x7f060464

    .line 171
    .line 172
    .line 173
    goto :goto_7

    .line 174
    :goto_8
    move/from16 v2, v16

    .line 175
    .line 176
    goto :goto_9

    .line 177
    :cond_8
    move-object/from16 v33, v4

    .line 178
    .line 179
    const/4 v2, 0x0

    .line 180
    const/4 v4, 0x0

    .line 181
    :goto_9
    const-wide/32 v35, 0x20c40

    .line 182
    .line 183
    .line 184
    and-long v37, v18, v35

    .line 185
    .line 186
    cmp-long v16, v37, v21

    .line 187
    .line 188
    const-wide/32 v37, 0x2000000

    .line 189
    .line 190
    .line 191
    if-eqz v16, :cond_a

    .line 192
    .line 193
    if-eqz v16, :cond_a

    .line 194
    .line 195
    if-eqz v9, :cond_9

    .line 196
    .line 197
    or-long v18, v18, v37

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_9
    const-wide/32 v39, 0x1000000

    .line 201
    .line 202
    .line 203
    or-long v18, v18, v39

    .line 204
    .line 205
    :cond_a
    :goto_a
    const-wide/32 v39, 0x29082

    .line 206
    .line 207
    .line 208
    and-long v41, v18, v39

    .line 209
    .line 210
    cmp-long v16, v41, v21

    .line 211
    .line 212
    const-wide v41, 0x80000000000L

    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    move-object/from16 v43, v5

    .line 218
    .line 219
    const/16 v44, 0x0

    .line 220
    .line 221
    if-eqz v16, :cond_13

    .line 222
    .line 223
    invoke-static/range {v17 .. v17}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 224
    .line 225
    .line 226
    move-result v17

    .line 227
    if-eqz v20, :cond_b

    .line 228
    .line 229
    invoke-virtual/range {v20 .. v20}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v20

    .line 233
    check-cast v20, [Ljava/lang/String;

    .line 234
    .line 235
    move-object/from16 v5, v20

    .line 236
    .line 237
    goto :goto_b

    .line 238
    :cond_b
    move-object/from16 v5, v44

    .line 239
    .line 240
    :goto_b
    move/from16 v45, v9

    .line 241
    .line 242
    if-eqz v5, :cond_c

    .line 243
    .line 244
    array-length v9, v5

    .line 245
    :goto_c
    move-object/from16 v46, v5

    .line 246
    .line 247
    const/4 v5, 0x1

    .line 248
    goto :goto_d

    .line 249
    :cond_c
    const/4 v9, 0x0

    .line 250
    goto :goto_c

    .line 251
    :goto_d
    if-ne v9, v5, :cond_d

    .line 252
    .line 253
    move/from16 v47, v5

    .line 254
    .line 255
    goto :goto_e

    .line 256
    :cond_d
    const/16 v47, 0x0

    .line 257
    .line 258
    :goto_e
    if-le v9, v5, :cond_e

    .line 259
    .line 260
    const/4 v5, 0x1

    .line 261
    goto :goto_f

    .line 262
    :cond_e
    const/4 v5, 0x0

    .line 263
    :goto_f
    if-eqz v16, :cond_10

    .line 264
    .line 265
    if-eqz v47, :cond_f

    .line 266
    .line 267
    or-long v18, v18, v41

    .line 268
    .line 269
    goto :goto_10

    .line 270
    :cond_f
    const-wide v48, 0x40000000000L

    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    or-long v18, v18, v48

    .line 276
    .line 277
    :cond_10
    :goto_10
    and-long v48, v18, v39

    .line 278
    .line 279
    cmp-long v9, v48, v21

    .line 280
    .line 281
    if-eqz v9, :cond_11

    .line 282
    .line 283
    if-eqz v5, :cond_12

    .line 284
    .line 285
    const-wide/32 v48, 0x80000

    .line 286
    .line 287
    .line 288
    :goto_11
    or-long v18, v18, v48

    .line 289
    .line 290
    :cond_11
    move-wide/from16 v75, v18

    .line 291
    .line 292
    move/from16 v19, v17

    .line 293
    .line 294
    move-wide/from16 v16, v75

    .line 295
    .line 296
    goto :goto_12

    .line 297
    :cond_12
    const-wide/32 v48, 0x40000

    .line 298
    .line 299
    .line 300
    goto :goto_11

    .line 301
    :cond_13
    move/from16 v45, v9

    .line 302
    .line 303
    move-wide/from16 v16, v18

    .line 304
    .line 305
    move-object/from16 v46, v44

    .line 306
    .line 307
    const/4 v5, 0x0

    .line 308
    const/16 v19, 0x0

    .line 309
    .line 310
    const/16 v47, 0x0

    .line 311
    .line 312
    :goto_12
    const-wide/32 v48, 0x20200

    .line 313
    .line 314
    .line 315
    and-long v50, v16, v48

    .line 316
    .line 317
    cmp-long v9, v50, v21

    .line 318
    .line 319
    if-eqz v9, :cond_14

    .line 320
    .line 321
    invoke-static {v11}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 322
    .line 323
    .line 324
    move-result v9

    .line 325
    goto :goto_13

    .line 326
    :cond_14
    const/4 v9, 0x0

    .line 327
    :goto_13
    const-wide/32 v50, 0x20400

    .line 328
    .line 329
    .line 330
    and-long v52, v16, v50

    .line 331
    .line 332
    cmp-long v11, v52, v21

    .line 333
    .line 334
    const-wide/32 v52, 0x400000

    .line 335
    .line 336
    .line 337
    const-wide/32 v54, 0x800000

    .line 338
    .line 339
    .line 340
    if-eqz v11, :cond_18

    .line 341
    .line 342
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 343
    .line 344
    .line 345
    move-result v18

    .line 346
    if-eqz v11, :cond_16

    .line 347
    .line 348
    if-eqz v18, :cond_15

    .line 349
    .line 350
    or-long v16, v16, v54

    .line 351
    .line 352
    goto :goto_14

    .line 353
    :cond_15
    or-long v16, v16, v52

    .line 354
    .line 355
    :cond_16
    :goto_14
    if-eqz v18, :cond_17

    .line 356
    .line 357
    move/from16 v11, v27

    .line 358
    .line 359
    goto :goto_15

    .line 360
    :cond_17
    const/4 v11, 0x0

    .line 361
    goto :goto_15

    .line 362
    :cond_18
    const/4 v11, 0x0

    .line 363
    const/16 v18, 0x0

    .line 364
    .line 365
    :goto_15
    const-wide/32 v56, 0x20800

    .line 366
    .line 367
    .line 368
    and-long v58, v16, v56

    .line 369
    .line 370
    cmp-long v58, v58, v21

    .line 371
    .line 372
    const-wide v59, 0x400000000L

    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    const-wide v61, 0x800000000L

    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    if-eqz v58, :cond_1c

    .line 383
    .line 384
    if-eqz v58, :cond_1a

    .line 385
    .line 386
    if-eqz v13, :cond_19

    .line 387
    .line 388
    or-long v16, v16, v61

    .line 389
    .line 390
    goto :goto_16

    .line 391
    :cond_19
    or-long v16, v16, v59

    .line 392
    .line 393
    :cond_1a
    :goto_16
    if-eqz v13, :cond_1b

    .line 394
    .line 395
    const/16 v58, 0x0

    .line 396
    .line 397
    goto :goto_17

    .line 398
    :cond_1b
    move/from16 v58, v27

    .line 399
    .line 400
    :goto_17
    move/from16 v75, v58

    .line 401
    .line 402
    move/from16 v58, v5

    .line 403
    .line 404
    move/from16 v5, v75

    .line 405
    .line 406
    goto :goto_18

    .line 407
    :cond_1c
    move/from16 v58, v5

    .line 408
    .line 409
    const/4 v5, 0x0

    .line 410
    :goto_18
    const-wide/32 v63, 0x22000

    .line 411
    .line 412
    .line 413
    and-long v65, v16, v63

    .line 414
    .line 415
    cmp-long v65, v65, v21

    .line 416
    .line 417
    if-eqz v65, :cond_23

    .line 418
    .line 419
    if-nez v33, :cond_1d

    .line 420
    .line 421
    const/16 v66, 0x1

    .line 422
    .line 423
    goto :goto_19

    .line 424
    :cond_1d
    const/16 v66, 0x0

    .line 425
    .line 426
    :goto_19
    invoke-static/range {v33 .. v33}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 427
    .line 428
    .line 429
    move-result v67

    .line 430
    if-eqz v65, :cond_1f

    .line 431
    .line 432
    if-eqz v66, :cond_1e

    .line 433
    .line 434
    const-wide v68, 0x200000000000L

    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    :goto_1a
    or-long v16, v16, v68

    .line 440
    .line 441
    goto :goto_1b

    .line 442
    :cond_1e
    const-wide v68, 0x100000000000L

    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    goto :goto_1a

    .line 448
    :cond_1f
    :goto_1b
    and-long v68, v16, v63

    .line 449
    .line 450
    cmp-long v65, v68, v21

    .line 451
    .line 452
    if-eqz v65, :cond_21

    .line 453
    .line 454
    if-eqz v67, :cond_20

    .line 455
    .line 456
    const-wide/32 v68, 0x200000

    .line 457
    .line 458
    .line 459
    :goto_1c
    or-long v16, v16, v68

    .line 460
    .line 461
    goto :goto_1d

    .line 462
    :cond_20
    const-wide/32 v68, 0x100000

    .line 463
    .line 464
    .line 465
    goto :goto_1c

    .line 466
    :cond_21
    :goto_1d
    if-eqz v67, :cond_22

    .line 467
    .line 468
    move/from16 v65, v27

    .line 469
    .line 470
    goto :goto_1e

    .line 471
    :cond_22
    const/16 v65, 0x0

    .line 472
    .line 473
    :goto_1e
    move/from16 v75, v65

    .line 474
    .line 475
    move-object/from16 v65, v10

    .line 476
    .line 477
    move/from16 v10, v75

    .line 478
    .line 479
    goto :goto_1f

    .line 480
    :cond_23
    move-object/from16 v65, v10

    .line 481
    .line 482
    const/4 v10, 0x0

    .line 483
    const/16 v66, 0x0

    .line 484
    .line 485
    :goto_1f
    const-wide/32 v67, 0x24000

    .line 486
    .line 487
    .line 488
    and-long v69, v16, v67

    .line 489
    .line 490
    cmp-long v69, v69, v21

    .line 491
    .line 492
    if-eqz v69, :cond_2a

    .line 493
    .line 494
    if-nez v43, :cond_24

    .line 495
    .line 496
    const/16 v70, 0x1

    .line 497
    .line 498
    goto :goto_20

    .line 499
    :cond_24
    const/16 v70, 0x0

    .line 500
    .line 501
    :goto_20
    invoke-static/range {v43 .. v43}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 502
    .line 503
    .line 504
    move-result v71

    .line 505
    if-eqz v69, :cond_26

    .line 506
    .line 507
    if-eqz v70, :cond_25

    .line 508
    .line 509
    const-wide/32 v72, 0x8000000

    .line 510
    .line 511
    .line 512
    :goto_21
    or-long v16, v16, v72

    .line 513
    .line 514
    goto :goto_22

    .line 515
    :cond_25
    const-wide/32 v72, 0x4000000

    .line 516
    .line 517
    .line 518
    goto :goto_21

    .line 519
    :cond_26
    :goto_22
    and-long v72, v16, v67

    .line 520
    .line 521
    cmp-long v69, v72, v21

    .line 522
    .line 523
    if-eqz v69, :cond_28

    .line 524
    .line 525
    if-eqz v71, :cond_27

    .line 526
    .line 527
    const-wide v72, 0x2000000000L

    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    :goto_23
    or-long v16, v16, v72

    .line 533
    .line 534
    goto :goto_24

    .line 535
    :cond_27
    const-wide v72, 0x1000000000L

    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    goto :goto_23

    .line 541
    :cond_28
    :goto_24
    if-eqz v71, :cond_29

    .line 542
    .line 543
    move/from16 v69, v27

    .line 544
    .line 545
    goto :goto_25

    .line 546
    :cond_29
    const/16 v69, 0x0

    .line 547
    .line 548
    :goto_25
    move/from16 v75, v69

    .line 549
    .line 550
    move/from16 v69, v6

    .line 551
    .line 552
    move/from16 v6, v75

    .line 553
    .line 554
    goto :goto_26

    .line 555
    :cond_2a
    move/from16 v69, v6

    .line 556
    .line 557
    const/4 v6, 0x0

    .line 558
    const/16 v70, 0x0

    .line 559
    .line 560
    :goto_26
    and-long v71, v16, v39

    .line 561
    .line 562
    cmp-long v71, v71, v21

    .line 563
    .line 564
    if-eqz v71, :cond_2b

    .line 565
    .line 566
    if-eqz v58, :cond_2b

    .line 567
    .line 568
    move-object/from16 v58, v46

    .line 569
    .line 570
    goto :goto_27

    .line 571
    :cond_2b
    move-object/from16 v58, v44

    .line 572
    .line 573
    :goto_27
    and-long v41, v16, v41

    .line 574
    .line 575
    cmp-long v41, v41, v21

    .line 576
    .line 577
    if-eqz v41, :cond_2c

    .line 578
    .line 579
    if-eqz v46, :cond_2c

    .line 580
    .line 581
    invoke-static/range {v46 .. v46}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v41

    .line 585
    check-cast v41, Ljava/lang/String;

    .line 586
    .line 587
    goto :goto_28

    .line 588
    :cond_2c
    move-object/from16 v41, v44

    .line 589
    .line 590
    :goto_28
    and-long v71, v16, v67

    .line 591
    .line 592
    cmp-long v42, v71, v21

    .line 593
    .line 594
    if-eqz v42, :cond_2e

    .line 595
    .line 596
    if-eqz v70, :cond_2d

    .line 597
    .line 598
    const-string v42, ""

    .line 599
    .line 600
    goto :goto_29

    .line 601
    :cond_2d
    move-object/from16 v42, v43

    .line 602
    .line 603
    :goto_29
    invoke-static/range {v42 .. v42}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 604
    .line 605
    .line 606
    move-result-object v42

    .line 607
    move-object/from16 v75, v42

    .line 608
    .line 609
    move/from16 v42, v7

    .line 610
    .line 611
    move-object/from16 v7, v75

    .line 612
    .line 613
    goto :goto_2a

    .line 614
    :cond_2e
    move/from16 v42, v7

    .line 615
    .line 616
    move-object/from16 v7, v44

    .line 617
    .line 618
    :goto_2a
    and-long v37, v16, v37

    .line 619
    .line 620
    cmp-long v37, v37, v21

    .line 621
    .line 622
    if-eqz v37, :cond_31

    .line 623
    .line 624
    and-long v37, v16, v56

    .line 625
    .line 626
    cmp-long v37, v37, v21

    .line 627
    .line 628
    if-eqz v37, :cond_2f

    .line 629
    .line 630
    if-eqz v13, :cond_30

    .line 631
    .line 632
    or-long v16, v16, v61

    .line 633
    .line 634
    :cond_2f
    :goto_2b
    const/16 v20, 0x1

    .line 635
    .line 636
    goto :goto_2c

    .line 637
    :cond_30
    or-long v16, v16, v59

    .line 638
    .line 639
    goto :goto_2b

    .line 640
    :goto_2c
    xor-int/lit8 v13, v13, 0x1

    .line 641
    .line 642
    goto :goto_2d

    .line 643
    :cond_31
    const/4 v13, 0x0

    .line 644
    :goto_2d
    and-long v37, v16, v63

    .line 645
    .line 646
    cmp-long v20, v37, v21

    .line 647
    .line 648
    if-eqz v20, :cond_33

    .line 649
    .line 650
    if-eqz v66, :cond_32

    .line 651
    .line 652
    const-string v20, ""

    .line 653
    .line 654
    move-object/from16 v33, v20

    .line 655
    .line 656
    :cond_32
    invoke-static/range {v33 .. v33}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 657
    .line 658
    .line 659
    move-result-object v20

    .line 660
    move-object/from16 v75, v20

    .line 661
    .line 662
    move/from16 v20, v11

    .line 663
    .line 664
    move-object/from16 v11, v75

    .line 665
    .line 666
    goto :goto_2e

    .line 667
    :cond_33
    move/from16 v20, v11

    .line 668
    .line 669
    move-object/from16 v11, v44

    .line 670
    .line 671
    :goto_2e
    and-long v37, v16, v35

    .line 672
    .line 673
    cmp-long v33, v37, v21

    .line 674
    .line 675
    const-wide v37, 0x200000000L

    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    if-eqz v33, :cond_36

    .line 681
    .line 682
    if-eqz v45, :cond_34

    .line 683
    .line 684
    goto :goto_2f

    .line 685
    :cond_34
    const/4 v13, 0x0

    .line 686
    :goto_2f
    if-eqz v33, :cond_37

    .line 687
    .line 688
    if-eqz v13, :cond_35

    .line 689
    .line 690
    or-long v16, v16, v37

    .line 691
    .line 692
    goto :goto_30

    .line 693
    :cond_35
    const-wide v45, 0x100000000L

    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    or-long v16, v16, v45

    .line 699
    .line 700
    goto :goto_30

    .line 701
    :cond_36
    const/4 v13, 0x0

    .line 702
    :cond_37
    :goto_30
    and-long v45, v16, v39

    .line 703
    .line 704
    cmp-long v33, v45, v21

    .line 705
    .line 706
    if-eqz v33, :cond_38

    .line 707
    .line 708
    if-eqz v47, :cond_38

    .line 709
    .line 710
    move-object/from16 v44, v41

    .line 711
    .line 712
    :cond_38
    and-long v37, v16, v37

    .line 713
    .line 714
    cmp-long v33, v37, v21

    .line 715
    .line 716
    if-eqz v33, :cond_3a

    .line 717
    .line 718
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 719
    .line 720
    .line 721
    move-result v18

    .line 722
    and-long v37, v16, v50

    .line 723
    .line 724
    cmp-long v33, v37, v21

    .line 725
    .line 726
    if-eqz v33, :cond_3a

    .line 727
    .line 728
    if-eqz v18, :cond_39

    .line 729
    .line 730
    or-long v16, v16, v54

    .line 731
    .line 732
    goto :goto_31

    .line 733
    :cond_39
    or-long v16, v16, v52

    .line 734
    .line 735
    :cond_3a
    :goto_31
    and-long v37, v16, v35

    .line 736
    .line 737
    cmp-long v33, v37, v21

    .line 738
    .line 739
    if-eqz v33, :cond_3f

    .line 740
    .line 741
    if-eqz v13, :cond_3b

    .line 742
    .line 743
    goto :goto_32

    .line 744
    :cond_3b
    const/16 v18, 0x0

    .line 745
    .line 746
    :goto_32
    if-eqz v33, :cond_3d

    .line 747
    .line 748
    if-eqz v18, :cond_3c

    .line 749
    .line 750
    const-wide/32 v37, 0x20000000

    .line 751
    .line 752
    .line 753
    :goto_33
    or-long v16, v16, v37

    .line 754
    .line 755
    goto :goto_34

    .line 756
    :cond_3c
    const-wide/32 v37, 0x10000000

    .line 757
    .line 758
    .line 759
    goto :goto_33

    .line 760
    :cond_3d
    :goto_34
    if-eqz v18, :cond_3e

    .line 761
    .line 762
    const/16 v27, 0x0

    .line 763
    .line 764
    :cond_3e
    move/from16 v13, v27

    .line 765
    .line 766
    :goto_35
    move-wide/from16 v37, v16

    .line 767
    .line 768
    goto :goto_36

    .line 769
    :cond_3f
    const/4 v13, 0x0

    .line 770
    goto :goto_35

    .line 771
    :goto_36
    and-long v16, v37, v63

    .line 772
    .line 773
    cmp-long v16, v16, v21

    .line 774
    .line 775
    if-eqz v16, :cond_40

    .line 776
    .line 777
    move-object/from16 v16, v12

    .line 778
    .line 779
    iget-object v12, v1, Lq8/zb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 780
    .line 781
    invoke-static {v12, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 782
    .line 783
    .line 784
    iget-object v11, v1, Lq8/zb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 785
    .line 786
    invoke-virtual {v11, v10}, Landroid/view/View;->setVisibility(I)V

    .line 787
    .line 788
    .line 789
    goto :goto_37

    .line 790
    :cond_40
    move-object/from16 v16, v12

    .line 791
    .line 792
    :goto_37
    const-wide/32 v10, 0x20020

    .line 793
    .line 794
    .line 795
    and-long v10, v37, v10

    .line 796
    .line 797
    cmp-long v10, v10, v21

    .line 798
    .line 799
    if-eqz v10, :cond_41

    .line 800
    .line 801
    iget-object v10, v1, Lq8/zb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 802
    .line 803
    invoke-static {v10, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 804
    .line 805
    .line 806
    :cond_41
    and-long v10, v37, v35

    .line 807
    .line 808
    cmp-long v8, v10, v21

    .line 809
    .line 810
    if-eqz v8, :cond_42

    .line 811
    .line 812
    iget-object v8, v1, Lq8/zb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 813
    .line 814
    invoke-virtual {v8, v13}, Landroid/view/View;->setVisibility(I)V

    .line 815
    .line 816
    .line 817
    :cond_42
    and-long v10, v37, v48

    .line 818
    .line 819
    cmp-long v8, v10, v21

    .line 820
    .line 821
    if-eqz v8, :cond_43

    .line 822
    .line 823
    iget-object v8, v1, Lq8/zb;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 824
    .line 825
    new-instance v10, Landroid/graphics/drawable/ColorDrawable;

    .line 826
    .line 827
    invoke-direct {v10, v9}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v8, v10}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 831
    .line 832
    .line 833
    iget-object v8, v1, Lq8/zb;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 834
    .line 835
    invoke-virtual {v8, v9}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 836
    .line 837
    .line 838
    :cond_43
    const-wide/32 v8, 0x20000

    .line 839
    .line 840
    .line 841
    and-long v8, v37, v8

    .line 842
    .line 843
    cmp-long v8, v8, v21

    .line 844
    .line 845
    if-eqz v8, :cond_44

    .line 846
    .line 847
    iget-object v8, v1, Lq8/zb;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 848
    .line 849
    const/4 v9, 0x0

    .line 850
    invoke-virtual {v8, v9}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 851
    .line 852
    .line 853
    iget-object v8, v1, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 854
    .line 855
    const v9, 0x7f060452

    .line 856
    .line 857
    .line 858
    invoke-static {v8, v9}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 859
    .line 860
    .line 861
    move-result v9

    .line 862
    const/high16 v10, 0x3f000000    # 0.5f

    .line 863
    .line 864
    invoke-static {v10, v9}, Lcom/apple/android/music/utils/F;->e(FI)I

    .line 865
    .line 866
    .line 867
    move-result v9

    .line 868
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 869
    .line 870
    .line 871
    move-result-object v9

    .line 872
    invoke-virtual {v8, v9}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 873
    .line 874
    .line 875
    sget v8, Landroidx/databinding/ViewDataBinding;->L:I

    .line 876
    .line 877
    const/16 v9, 0x15

    .line 878
    .line 879
    if-lt v8, v9, :cond_44

    .line 880
    .line 881
    iget-object v8, v1, Lq8/zb;->d0:Landroid/view/View;

    .line 882
    .line 883
    invoke-virtual {v8}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 884
    .line 885
    .line 886
    move-result-object v9

    .line 887
    const v10, 0x7f07052d

    .line 888
    .line 889
    .line 890
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 891
    .line 892
    .line 893
    move-result v9

    .line 894
    invoke-virtual {v8, v9}, Landroid/view/View;->setElevation(F)V

    .line 895
    .line 896
    .line 897
    iget-object v8, v1, Lq8/Ab;->z0:Lq8/Rd;

    .line 898
    .line 899
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 900
    .line 901
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 902
    .line 903
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 904
    .line 905
    .line 906
    move-result-object v9

    .line 907
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 908
    .line 909
    .line 910
    move-result v9

    .line 911
    invoke-virtual {v8, v9}, Landroid/view/View;->setElevation(F)V

    .line 912
    .line 913
    .line 914
    iget-object v8, v1, Lq8/zb;->h0:Lq8/D3;

    .line 915
    .line 916
    iget-object v8, v8, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 917
    .line 918
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 919
    .line 920
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 921
    .line 922
    .line 923
    move-result-object v9

    .line 924
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimension(I)F

    .line 925
    .line 926
    .line 927
    move-result v9

    .line 928
    invoke-virtual {v8, v9}, Landroid/view/View;->setElevation(F)V

    .line 929
    .line 930
    .line 931
    :cond_44
    and-long v8, v37, v39

    .line 932
    .line 933
    cmp-long v8, v8, v21

    .line 934
    .line 935
    if-eqz v8, :cond_45

    .line 936
    .line 937
    iget-object v8, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 938
    .line 939
    move-object v10, v8

    .line 940
    check-cast v10, Lq8/w0;

    .line 941
    .line 942
    iget-object v11, v1, Lq8/zb;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 943
    .line 944
    move-object/from16 v8, v16

    .line 945
    .line 946
    sget-object v16, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 947
    .line 948
    sget-object v17, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 949
    .line 950
    move/from16 v30, v20

    .line 951
    .line 952
    const/16 v20, 0x0

    .line 953
    .line 954
    const/16 v18, 0x0

    .line 955
    .line 956
    move-object v9, v8

    .line 957
    move/from16 v74, v30

    .line 958
    .line 959
    move-object/from16 v12, v44

    .line 960
    .line 961
    move-object/from16 v13, v58

    .line 962
    .line 963
    move-object/from16 v8, v65

    .line 964
    .line 965
    invoke-static/range {v10 .. v20}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 966
    .line 967
    .line 968
    goto :goto_38

    .line 969
    :cond_45
    move-object/from16 v9, v16

    .line 970
    .line 971
    move/from16 v74, v20

    .line 972
    .line 973
    move-object/from16 v8, v65

    .line 974
    .line 975
    :goto_38
    and-long v10, v37, v56

    .line 976
    .line 977
    cmp-long v10, v10, v21

    .line 978
    .line 979
    if-eqz v10, :cond_46

    .line 980
    .line 981
    iget-object v10, v1, Lq8/zb;->d0:Landroid/view/View;

    .line 982
    .line 983
    invoke-virtual {v10, v5}, Landroid/view/View;->setVisibility(I)V

    .line 984
    .line 985
    .line 986
    :cond_46
    const-wide/32 v10, 0x20100

    .line 987
    .line 988
    .line 989
    and-long v10, v37, v10

    .line 990
    .line 991
    cmp-long v5, v10, v21

    .line 992
    .line 993
    if-eqz v5, :cond_47

    .line 994
    .line 995
    iget-object v5, v1, Lq8/Ab;->z0:Lq8/Rd;

    .line 996
    .line 997
    invoke-virtual {v5, v8}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 998
    .line 999
    .line 1000
    :cond_47
    and-long v10, v37, v23

    .line 1001
    .line 1002
    cmp-long v5, v10, v21

    .line 1003
    .line 1004
    if-eqz v5, :cond_48

    .line 1005
    .line 1006
    iget-object v5, v1, Lq8/zb;->e0:Lcom/google/android/material/card/MaterialCardView;

    .line 1007
    .line 1008
    invoke-virtual {v5, v3}, Lcom/google/android/material/card/MaterialCardView;->setCardBackgroundColor(I)V

    .line 1009
    .line 1010
    .line 1011
    :cond_48
    and-long v10, v37, v31

    .line 1012
    .line 1013
    cmp-long v3, v10, v21

    .line 1014
    .line 1015
    if-eqz v3, :cond_49

    .line 1016
    .line 1017
    iget-object v3, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1018
    .line 1019
    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 1020
    .line 1021
    .line 1022
    iget-object v3, v1, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1023
    .line 1024
    invoke-static {v3, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1025
    .line 1026
    .line 1027
    iget-object v3, v1, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1028
    .line 1029
    invoke-virtual {v3, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1030
    .line 1031
    .line 1032
    :cond_49
    and-long v2, v37, v67

    .line 1033
    .line 1034
    cmp-long v2, v2, v21

    .line 1035
    .line 1036
    if-eqz v2, :cond_4a

    .line 1037
    .line 1038
    iget-object v2, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1039
    .line 1040
    invoke-static {v2, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1041
    .line 1042
    .line 1043
    iget-object v2, v1, Lq8/zb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1044
    .line 1045
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 1046
    .line 1047
    .line 1048
    :cond_4a
    and-long v2, v37, v28

    .line 1049
    .line 1050
    cmp-long v2, v2, v21

    .line 1051
    .line 1052
    if-eqz v2, :cond_4b

    .line 1053
    .line 1054
    iget-object v2, v1, Lq8/zb;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1055
    .line 1056
    move/from16 v3, v42

    .line 1057
    .line 1058
    invoke-static {v2, v3, v0}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1059
    .line 1060
    .line 1061
    :cond_4b
    and-long v2, v37, v50

    .line 1062
    .line 1063
    cmp-long v0, v2, v21

    .line 1064
    .line 1065
    if-eqz v0, :cond_4c

    .line 1066
    .line 1067
    iget-object v0, v1, Lq8/zb;->h0:Lq8/D3;

    .line 1068
    .line 1069
    invoke-virtual {v0, v9}, Lq8/D3;->o0(Ljava/lang/String;)V

    .line 1070
    .line 1071
    .line 1072
    iget-object v0, v1, Lq8/zb;->h0:Lq8/D3;

    .line 1073
    .line 1074
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 1075
    .line 1076
    move/from16 v11, v74

    .line 1077
    .line 1078
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 1079
    .line 1080
    .line 1081
    :cond_4c
    and-long v2, v37, v25

    .line 1082
    .line 1083
    cmp-long v0, v2, v21

    .line 1084
    .line 1085
    if-eqz v0, :cond_4d

    .line 1086
    .line 1087
    iget-object v0, v1, Lq8/zb;->i0:Landroid/view/TextureView;

    .line 1088
    .line 1089
    move/from16 v2, v69

    .line 1090
    .line 1091
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1092
    .line 1093
    .line 1094
    :cond_4d
    iget-object v0, v1, Lq8/Ab;->z0:Lq8/Rd;

    .line 1095
    .line 1096
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1097
    .line 1098
    .line 1099
    iget-object v0, v1, Lq8/zb;->h0:Lq8/D3;

    .line 1100
    .line 1101
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1102
    .line 1103
    .line 1104
    return-void

    .line 1105
    :catchall_0
    move-exception v0

    .line 1106
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1107
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ab;->A0:J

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
    iget-object v0, p0, Lq8/Ab;->z0:Lq8/Rd;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/zb;->h0:Lq8/D3;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/32 v0, 0x20000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/Ab;->A0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/Ab;->z0:Lq8/Rd;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/zb;->h0:Lq8/D3;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw v0
.end method

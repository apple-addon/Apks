.class public final Lq8/J0;
.super Lq8/I0;
.source "MusicApp"


# static fields
.field public static final d0:Landroidx/databinding/ViewDataBinding$f;

.field public static final e0:Landroid/util/SparseIntArray;


# instance fields
.field public final b0:Lq8/Vf;

.field public c0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/J0;->d0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "view_loader_include"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x4

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d07a8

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
    const-string v1, "bubble_tip_standard"

    .line 32
    .line 33
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const/4 v2, 0x2

    .line 38
    const/4 v3, 0x3

    .line 39
    filled-new-array {v2, v3}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const v3, 0x7f0d0152

    .line 44
    .line 45
    .line 46
    filled-new-array {v3, v3}, [I

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/4 v4, 0x1

    .line 51
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Landroid/util/SparseIntArray;

    .line 55
    .line 56
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lq8/J0;->e0:Landroid/util/SparseIntArray;

    .line 60
    .line 61
    const v1, 0x7f0a0937

    .line 62
    .line 63
    .line 64
    const/4 v2, 0x5

    .line 65
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/J0;->d0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/J0;->e0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x1

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v5, v1

    .line 14
    check-cast v5, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 15
    .line 16
    const/4 v1, 0x3

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v6, v1

    .line 20
    check-cast v6, Lq8/T0;

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v7, v1

    .line 26
    check-cast v7, Lq8/T0;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    move-object v8, v1

    .line 32
    check-cast v8, Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 33
    .line 34
    move-object v2, p0

    .line 35
    move-object v3, p1

    .line 36
    move-object v4, p2

    .line 37
    invoke-direct/range {v2 .. v8}, Lq8/I0;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Lq8/T0;Lq8/T0;Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;)V

    .line 38
    .line 39
    .line 40
    const-wide/16 p0, -0x1

    .line 41
    .line 42
    iput-wide p0, v2, Lq8/J0;->c0:J

    .line 43
    .line 44
    iget-object p0, v2, Lq8/I0;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, v2, Lq8/I0;->Y:Lq8/T0;

    .line 51
    .line 52
    if-eqz p0, :cond_0

    .line 53
    .line 54
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 55
    .line 56
    :cond_0
    const/4 p0, 0x0

    .line 57
    aget-object p0, v0, p0

    .line 58
    .line 59
    check-cast p0, Landroid/widget/FrameLayout;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x4

    .line 65
    aget-object p0, v0, p0

    .line 66
    .line 67
    check-cast p0, Lq8/Vf;

    .line 68
    .line 69
    iput-object p0, v2, Lq8/J0;->b0:Lq8/Vf;

    .line 70
    .line 71
    if-eqz p0, :cond_1

    .line 72
    .line 73
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    :cond_1
    iget-object p0, v2, Lq8/I0;->Z:Lq8/T0;

    .line 76
    .line 77
    if-eqz p0, :cond_2

    .line 78
    .line 79
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 80
    .line 81
    :cond_2
    const p0, 0x7f0a02dc

    .line 82
    .line 83
    .line 84
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2}, Lq8/J0;->x()V

    .line 88
    .line 89
    .line 90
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
    check-cast p3, Lq8/T0;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/J0;->c0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/J0;->c0:J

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
    check-cast p3, Lq8/T0;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/J0;->c0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/J0;->c0:J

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

.method public final j0(ILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final l()V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/J0;->c0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/J0;->c0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    const-wide/16 v4, 0x4

    .line 10
    .line 11
    and-long/2addr v0, v4

    .line 12
    cmp-long v0, v0, v2

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v2, 0x7f07013a

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Lq8/T0;->o0(F)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {v0, v1}, Lq8/T0;->t0(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 41
    .line 42
    iget-object v3, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    const v4, 0x7f0705e8

    .line 49
    .line 50
    .line 51
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    invoke-virtual {v0, v3}, Lq8/T0;->v0(F)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 59
    .line 60
    const/high16 v3, -0x40800000    # -1.0f

    .line 61
    .line 62
    invoke-virtual {v0, v3}, Lq8/T0;->u0(F)V

    .line 63
    .line 64
    .line 65
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Lq8/T0;->A0(Z)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 71
    .line 72
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object v5

    .line 78
    const v6, 0x7f0705f9

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    invoke-virtual {v0, v5}, Lq8/T0;->s0(F)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 89
    .line 90
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const v6, 0x7f0705f8

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimension(I)F

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    invoke-virtual {v0, v5}, Lq8/T0;->p0(F)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 107
    .line 108
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 109
    .line 110
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    const v6, 0x7f080856

    .line 115
    .line 116
    .line 117
    invoke-static {v5, v6}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 118
    .line 119
    .line 120
    move-result-object v5

    .line 121
    invoke-virtual {v0, v5}, Lq8/T0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 125
    .line 126
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 127
    .line 128
    const v6, 0x7f0603f2

    .line 129
    .line 130
    .line 131
    invoke-static {v5, v6}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 136
    .line 137
    .line 138
    move-result-object v5

    .line 139
    invoke-virtual {v0, v5}, Lq8/T0;->r0(Ljava/lang/Integer;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 143
    .line 144
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 145
    .line 146
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    const v6, 0x7f140b35

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    invoke-virtual {v0, v5}, Lq8/T0;->setTitle(Ljava/lang/String;)V

    .line 158
    .line 159
    .line 160
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 161
    .line 162
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 163
    .line 164
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    const v6, 0x7f140b34

    .line 169
    .line 170
    .line 171
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    invoke-virtual {v0, v5}, Lq8/T0;->w0(Ljava/lang/String;)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 179
    .line 180
    iget-object v5, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 181
    .line 182
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    invoke-virtual {v5, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    invoke-virtual {v0, v2}, Lq8/T0;->o0(F)V

    .line 191
    .line 192
    .line 193
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 194
    .line 195
    invoke-virtual {v0, v1}, Lq8/T0;->t0(Z)V

    .line 196
    .line 197
    .line 198
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 199
    .line 200
    iget-object v2, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 201
    .line 202
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    invoke-virtual {v2, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    invoke-virtual {v0, v2}, Lq8/T0;->v0(F)V

    .line 211
    .line 212
    .line 213
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 214
    .line 215
    invoke-virtual {v0, v3}, Lq8/T0;->u0(F)V

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Lq8/T0;->A0(Z)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 224
    .line 225
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 226
    .line 227
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    const v2, 0x7f0705ed

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    invoke-virtual {v0, v1}, Lq8/T0;->s0(F)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 242
    .line 243
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 244
    .line 245
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    const v2, 0x7f0705ec

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimension(I)F

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    invoke-virtual {v0, v1}, Lq8/T0;->p0(F)V

    .line 257
    .line 258
    .line 259
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 260
    .line 261
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 262
    .line 263
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    const v2, 0x7f0804f4

    .line 268
    .line 269
    .line 270
    invoke-static {v1, v2}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 271
    .line 272
    .line 273
    move-result-object v1

    .line 274
    invoke-virtual {v0, v1}, Lq8/T0;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 275
    .line 276
    .line 277
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 278
    .line 279
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 280
    .line 281
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 282
    .line 283
    .line 284
    move-result-object v1

    .line 285
    const v2, 0x7f140b30

    .line 286
    .line 287
    .line 288
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    invoke-virtual {v0, v1}, Lq8/T0;->setTitle(Ljava/lang/String;)V

    .line 293
    .line 294
    .line 295
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 296
    .line 297
    iget-object v1, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 298
    .line 299
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    const v2, 0x7f140b2f

    .line 304
    .line 305
    .line 306
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {v0, v1}, Lq8/T0;->w0(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    :cond_0
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 314
    .line 315
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 316
    .line 317
    .line 318
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 319
    .line 320
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 321
    .line 322
    .line 323
    iget-object p0, p0, Lq8/J0;->b0:Lq8/Vf;

    .line 324
    .line 325
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 326
    .line 327
    .line 328
    return-void

    .line 329
    :catchall_0
    move-exception v0

    .line 330
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 331
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/J0;->c0:J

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
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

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
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object p0, p0, Lq8/J0;->b0:Lq8/Vf;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x4

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/J0;->c0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/I0;->Z:Lq8/T0;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/I0;->Y:Lq8/T0;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/J0;->b0:Lq8/Vf;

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

.class public final Lq8/uf;
.super Lq8/tf;
.source "MusicApp"


# static fields
.field public static final h0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final e0:Landroid/widget/FrameLayout;

.field public final f0:Lq8/R9;

.field public g0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/uf;->h0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "medium_list_item"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x1

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0440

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
    .locals 5

    .line 1
    sget-object v0, Lq8/uf;->h0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-direct {p0, p1, p2, v1}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    const-wide/16 v3, -0x1

    .line 14
    .line 15
    iput-wide v3, p0, Lq8/uf;->g0:J

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    aget-object p1, v0, p1

    .line 19
    .line 20
    check-cast p1, Landroid/widget/FrameLayout;

    .line 21
    .line 22
    iput-object p1, p0, Lq8/uf;->e0:Landroid/widget/FrameLayout;

    .line 23
    .line 24
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    aget-object p1, v0, v1

    .line 28
    .line 29
    check-cast p1, Lq8/R9;

    .line 30
    .line 31
    iput-object p1, p0, Lq8/uf;->f0:Lq8/R9;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 36
    .line 37
    :cond_0
    const p1, 0x7f0a02dc

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lq8/uf;->x()V

    .line 44
    .line 45
    .line 46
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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/uf;->g0:J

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
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdb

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
    iput-boolean p1, p0, Lq8/tf;->a0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/uf;->g0:J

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
    const/16 v1, 0xd

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/tf;->b0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/tf;->Z:I

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v1, 0x25

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    return v0

    .line 105
    :cond_3
    const/16 v1, 0x5f

    .line 106
    .line 107
    if-ne v1, p1, :cond_4

    .line 108
    .line 109
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 110
    .line 111
    iput-object p2, p0, Lq8/tf;->Y:Lcom/apple/android/music/common/R0;

    .line 112
    .line 113
    monitor-enter p0

    .line 114
    :try_start_6
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 115
    .line 116
    const-wide/16 v2, 0x20

    .line 117
    .line 118
    or-long/2addr p1, v2

    .line 119
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 120
    .line 121
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 122
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 126
    .line 127
    .line 128
    return v0

    .line 129
    :catchall_3
    move-exception p1

    .line 130
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 131
    throw p1

    .line 132
    :cond_4
    const/16 v1, 0x2d

    .line 133
    .line 134
    if-ne v1, p1, :cond_5

    .line 135
    .line 136
    check-cast p2, Lq8/w0;

    .line 137
    .line 138
    iput-object p2, p0, Lq8/tf;->c0:Lq8/w0;

    .line 139
    .line 140
    monitor-enter p0

    .line 141
    :try_start_8
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 142
    .line 143
    const-wide/16 v2, 0x40

    .line 144
    .line 145
    or-long/2addr p1, v2

    .line 146
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 147
    .line 148
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 149
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 153
    .line 154
    .line 155
    return v0

    .line 156
    :catchall_4
    move-exception p1

    .line 157
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 158
    throw p1

    .line 159
    :cond_5
    const/16 v1, 0xe9

    .line 160
    .line 161
    if-ne v1, p1, :cond_6

    .line 162
    .line 163
    check-cast p2, Ljava/lang/Boolean;

    .line 164
    .line 165
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    .line 167
    .line 168
    move-result p1

    .line 169
    iput-boolean p1, p0, Lq8/tf;->d0:Z

    .line 170
    .line 171
    monitor-enter p0

    .line 172
    :try_start_a
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 173
    .line 174
    const-wide/16 v2, 0x80

    .line 175
    .line 176
    or-long/2addr p1, v2

    .line 177
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 178
    .line 179
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 180
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 184
    .line 185
    .line 186
    return v0

    .line 187
    :catchall_5
    move-exception p1

    .line 188
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 189
    throw p1

    .line 190
    :cond_6
    const/4 v1, 0x0

    .line 191
    const/16 v2, 0x5c

    .line 192
    .line 193
    if-ne v2, p1, :cond_7

    .line 194
    .line 195
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 196
    .line 197
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 198
    .line 199
    .line 200
    iput-object p2, p0, Lq8/tf;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 201
    .line 202
    monitor-enter p0

    .line 203
    :try_start_c
    iget-wide p1, p0, Lq8/uf;->g0:J

    .line 204
    .line 205
    const-wide/16 v3, 0x1

    .line 206
    .line 207
    or-long/2addr p1, v3

    .line 208
    iput-wide p1, p0, Lq8/uf;->g0:J

    .line 209
    .line 210
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 211
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 215
    .line 216
    .line 217
    return v0

    .line 218
    :catchall_6
    move-exception p1

    .line 219
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 220
    throw p1

    .line 221
    :cond_7
    const/16 p0, 0x118

    .line 222
    .line 223
    if-ne p0, p1, :cond_8

    .line 224
    .line 225
    check-cast p2, Ljava/lang/Integer;

    .line 226
    .line 227
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    return v0

    .line 231
    :cond_8
    return v1
.end method

.method public final l()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/uf;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/uf;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/tf;->a0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/tf;->b0:Z

    .line 14
    .line 15
    iget v7, v1, Lq8/tf;->Z:I

    .line 16
    .line 17
    iget-object v8, v1, Lq8/tf;->Y:Lcom/apple/android/music/common/R0;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/tf;->c0:Lq8/w0;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/tf;->d0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/tf;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 24
    .line 25
    const-wide/16 v12, 0x202

    .line 26
    .line 27
    and-long/2addr v12, v2

    .line 28
    cmp-long v12, v12, v4

    .line 29
    .line 30
    const-wide/16 v13, 0x204

    .line 31
    .line 32
    and-long/2addr v13, v2

    .line 33
    cmp-long v13, v13, v4

    .line 34
    .line 35
    const-wide/16 v14, 0x208

    .line 36
    .line 37
    and-long/2addr v14, v2

    .line 38
    cmp-long v14, v14, v4

    .line 39
    .line 40
    const-wide/16 v15, 0x220

    .line 41
    .line 42
    and-long/2addr v15, v2

    .line 43
    cmp-long v15, v15, v4

    .line 44
    .line 45
    const-wide/16 v16, 0x240

    .line 46
    .line 47
    and-long v16, v2, v16

    .line 48
    .line 49
    cmp-long v16, v16, v4

    .line 50
    .line 51
    const-wide/16 v17, 0x280

    .line 52
    .line 53
    and-long v17, v2, v17

    .line 54
    .line 55
    cmp-long v17, v17, v4

    .line 56
    .line 57
    const-wide/16 v18, 0x201

    .line 58
    .line 59
    and-long v18, v2, v18

    .line 60
    .line 61
    cmp-long v18, v18, v4

    .line 62
    .line 63
    const-wide/16 v19, 0x200

    .line 64
    .line 65
    and-long v2, v2, v19

    .line 66
    .line 67
    cmp-long v2, v2, v4

    .line 68
    .line 69
    if-eqz v2, :cond_0

    .line 70
    .line 71
    iget-object v2, v1, Lq8/uf;->e0:Landroid/widget/FrameLayout;

    .line 72
    .line 73
    const v3, 0x7f0603f0

    .line 74
    .line 75
    .line 76
    invoke-static {v2, v3}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    new-instance v4, Landroid/graphics/drawable/ColorDrawable;

    .line 81
    .line 82
    invoke-direct {v4, v3}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v2, v4}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 86
    .line 87
    .line 88
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 89
    .line 90
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 91
    .line 92
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    const v4, 0x7f0700e6

    .line 97
    .line 98
    .line 99
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    invoke-virtual {v2, v3}, Lq8/R9;->u0(F)V

    .line 104
    .line 105
    .line 106
    :cond_0
    if-eqz v13, :cond_1

    .line 107
    .line 108
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 109
    .line 110
    invoke-virtual {v2, v6}, Lq8/R9;->o0(Z)V

    .line 111
    .line 112
    .line 113
    :cond_1
    if-eqz v16, :cond_2

    .line 114
    .line 115
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 116
    .line 117
    invoke-virtual {v2, v9}, Lq8/R9;->p0(Lq8/w0;)V

    .line 118
    .line 119
    .line 120
    :cond_2
    if-eqz v18, :cond_3

    .line 121
    .line 122
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 123
    .line 124
    invoke-virtual {v2, v11}, Lq8/R9;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    if-eqz v15, :cond_4

    .line 128
    .line 129
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 130
    .line 131
    invoke-virtual {v2, v8}, Lq8/R9;->r0(Lcom/apple/android/music/common/R0;)V

    .line 132
    .line 133
    .line 134
    :cond_4
    if-eqz v12, :cond_5

    .line 135
    .line 136
    iget-object v2, v1, Lq8/uf;->f0:Lq8/R9;

    .line 137
    .line 138
    invoke-virtual {v2, v0}, Lq8/R9;->s0(Z)V

    .line 139
    .line 140
    .line 141
    :cond_5
    if-eqz v17, :cond_6

    .line 142
    .line 143
    iget-object v0, v1, Lq8/uf;->f0:Lq8/R9;

    .line 144
    .line 145
    invoke-virtual {v0, v10}, Lq8/R9;->t0(Z)V

    .line 146
    .line 147
    .line 148
    :cond_6
    if-eqz v14, :cond_7

    .line 149
    .line 150
    iget-object v0, v1, Lq8/uf;->f0:Lq8/R9;

    .line 151
    .line 152
    invoke-virtual {v0, v7}, Lq8/R9;->setPosition(I)V

    .line 153
    .line 154
    .line 155
    :cond_7
    iget-object v0, v1, Lq8/uf;->f0:Lq8/R9;

    .line 156
    .line 157
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 158
    .line 159
    .line 160
    return-void

    .line 161
    :catchall_0
    move-exception v0

    .line 162
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 163
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/uf;->g0:J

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
    iget-object p0, p0, Lq8/uf;->f0:Lq8/R9;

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/uf;->g0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/uf;->f0:Lq8/R9;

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

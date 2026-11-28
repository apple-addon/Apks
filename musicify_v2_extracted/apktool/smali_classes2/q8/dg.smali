.class public final Lq8/dg;
.super Lq8/cg;
.source "MusicApp"

# interfaces
.implements LU8/d$a;


# static fields
.field public static final p0:Landroidx/databinding/ViewDataBinding$f;

.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final m0:Landroid/widget/FrameLayout;

.field public final n0:LU8/d;

.field public o0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/dg;->p0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "download_progress_button"

    .line 10
    .line 11
    const-string v2, "view_waiting_ring"

    .line 12
    .line 13
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x3

    .line 18
    const/4 v3, 0x4

    .line 19
    filled-new-array {v2, v3}, [I

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f0d0202

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0d07b4

    .line 27
    .line 28
    .line 29
    filled-new-array {v3, v4}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Landroid/util/SparseIntArray;

    .line 38
    .line 39
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 40
    .line 41
    .line 42
    sput-object v0, Lq8/dg;->q0:Landroid/util/SparseIntArray;

    .line 43
    .line 44
    const v1, 0x7f0a0063

    .line 45
    .line 46
    .line 47
    const/4 v2, 0x2

    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/dg;->p0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/dg;->q0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x5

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
    check-cast v5, Lcom/apple/android/music/common/views/TintableImageView;

    .line 15
    .line 16
    new-instance v6, Landroidx/databinding/p;

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    aget-object v1, v0, v1

    .line 20
    .line 21
    check-cast v1, Landroid/view/ViewStub;

    .line 22
    .line 23
    invoke-direct {v6, v1}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 24
    .line 25
    .line 26
    const/4 v1, 0x4

    .line 27
    aget-object v1, v0, v1

    .line 28
    .line 29
    move-object v7, v1

    .line 30
    check-cast v7, Lq8/gg;

    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    aget-object v1, v0, v1

    .line 34
    .line 35
    move-object v8, v1

    .line 36
    check-cast v8, Lq8/b3;

    .line 37
    .line 38
    move-object v2, p0

    .line 39
    move-object v3, p1

    .line 40
    move-object v4, p2

    .line 41
    invoke-direct/range {v2 .. v8}, Lq8/cg;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/TintableImageView;Landroidx/databinding/p;Lq8/gg;Lq8/b3;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 p0, -0x1

    .line 45
    .line 46
    iput-wide p0, v2, Lq8/dg;->o0:J

    .line 47
    .line 48
    const-class p0, Lq8/w0;

    .line 49
    .line 50
    invoke-virtual {v2, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v2, Lq8/cg;->X:Lcom/apple/android/music/common/views/TintableImageView;

    .line 54
    .line 55
    const/4 p1, 0x0

    .line 56
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v2, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 60
    .line 61
    iput-object v2, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 62
    .line 63
    iget-object p0, v2, Lq8/cg;->Z:Lq8/gg;

    .line 64
    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 68
    .line 69
    :cond_0
    iget-object p0, v2, Lq8/cg;->a0:Lq8/b3;

    .line 70
    .line 71
    if-eqz p0, :cond_1

    .line 72
    .line 73
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 74
    .line 75
    :cond_1
    const/4 p0, 0x0

    .line 76
    aget-object p0, v0, p0

    .line 77
    .line 78
    check-cast p0, Landroid/widget/FrameLayout;

    .line 79
    .line 80
    iput-object p0, v2, Lq8/dg;->m0:Landroid/widget/FrameLayout;

    .line 81
    .line 82
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    const p0, 0x7f0a02dc

    .line 86
    .line 87
    .line 88
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    new-instance p0, LU8/d;

    .line 92
    .line 93
    invoke-direct {p0, v2}, LU8/d;-><init>(LU8/d$a;)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v2, Lq8/dg;->n0:LU8/d;

    .line 97
    .line 98
    invoke-virtual {v2}, Lq8/dg;->x()V

    .line 99
    .line 100
    .line 101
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
    if-eq p1, v0, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    check-cast p3, Lq8/gg;

    .line 11
    .line 12
    if-nez p2, :cond_3

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 16
    .line 17
    const-wide/16 v1, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v1

    .line 20
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 21
    .line 22
    monitor-exit p0

    .line 23
    return v0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p1

    .line 27
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 28
    .line 29
    if-nez p2, :cond_3

    .line 30
    .line 31
    monitor-enter p0

    .line 32
    :try_start_1
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 33
    .line 34
    const-wide/16 v1, 0x2

    .line 35
    .line 36
    or-long/2addr p1, v1

    .line 37
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return v0

    .line 41
    :catchall_1
    move-exception p1

    .line 42
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 43
    throw p1

    .line 44
    :cond_2
    check-cast p3, Lq8/b3;

    .line 45
    .line 46
    if-nez p2, :cond_3

    .line 47
    .line 48
    monitor-enter p0

    .line 49
    :try_start_2
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    or-long/2addr p1, v1

    .line 54
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 55
    .line 56
    monitor-exit p0

    .line 57
    return v0

    .line 58
    :catchall_2
    move-exception p1

    .line 59
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 60
    throw p1

    .line 61
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 62
    return p0
.end method

.method public final h(Landroid/view/View;Landroid/view/MotionEvent;)Z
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
    iput-boolean p1, p0, Lq8/cg;->d0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x8

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/dg;->o0:J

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
    const/16 v1, 0xfe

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
    iput-boolean p1, p0, Lq8/cg;->j0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x10

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/dg;->o0:J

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
    const/16 v1, 0xd

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/cg;->e0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x20

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/dg;->o0:J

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
    const/16 v1, 0x150

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lq8/cg;->g0:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x40

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v0

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v1, 0x157

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/lang/Float;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lq8/cg;->f0:F

    .line 137
    .line 138
    monitor-enter p0

    .line 139
    :try_start_8
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 140
    .line 141
    const-wide/16 v2, 0x80

    .line 142
    .line 143
    or-long/2addr p1, v2

    .line 144
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 145
    .line 146
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 147
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 151
    .line 152
    .line 153
    return v0

    .line 154
    :catchall_4
    move-exception p1

    .line 155
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 156
    throw p1

    .line 157
    :cond_4
    const/16 v1, 0xe9

    .line 158
    .line 159
    if-ne v1, p1, :cond_5

    .line 160
    .line 161
    check-cast p2, Ljava/lang/Boolean;

    .line 162
    .line 163
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    iput-boolean p1, p0, Lq8/cg;->h0:Z

    .line 168
    .line 169
    monitor-enter p0

    .line 170
    :try_start_a
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 171
    .line 172
    const-wide/16 v2, 0x100

    .line 173
    .line 174
    or-long/2addr p1, v2

    .line 175
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 176
    .line 177
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 178
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 182
    .line 183
    .line 184
    return v0

    .line 185
    :catchall_5
    move-exception p1

    .line 186
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 187
    throw p1

    .line 188
    :cond_5
    const/16 v1, 0x5c

    .line 189
    .line 190
    if-ne v1, p1, :cond_6

    .line 191
    .line 192
    check-cast p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 193
    .line 194
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 195
    .line 196
    .line 197
    iput-object p2, p0, Lq8/cg;->b0:Lcom/apple/android/music/model/BaseContentItem;

    .line 198
    .line 199
    monitor-enter p0

    .line 200
    :try_start_c
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 201
    .line 202
    const-wide/16 v2, 0x2

    .line 203
    .line 204
    or-long/2addr p1, v2

    .line 205
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 206
    .line 207
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 208
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 212
    .line 213
    .line 214
    return v0

    .line 215
    :catchall_6
    move-exception p1

    .line 216
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 217
    throw p1

    .line 218
    :cond_6
    const/16 v1, 0xce

    .line 219
    .line 220
    if-ne v1, p1, :cond_7

    .line 221
    .line 222
    check-cast p2, Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 225
    .line 226
    .line 227
    move-result p1

    .line 228
    iput-boolean p1, p0, Lq8/cg;->l0:Z

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_e
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x200

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 237
    .line 238
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 239
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 243
    .line 244
    .line 245
    return v0

    .line 246
    :catchall_7
    move-exception p1

    .line 247
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 248
    throw p1

    .line 249
    :cond_7
    const/16 v1, 0x101

    .line 250
    .line 251
    if-ne v1, p1, :cond_8

    .line 252
    .line 253
    check-cast p2, Ljava/lang/Boolean;

    .line 254
    .line 255
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 256
    .line 257
    .line 258
    move-result p1

    .line 259
    iput-boolean p1, p0, Lq8/cg;->k0:Z

    .line 260
    .line 261
    monitor-enter p0

    .line 262
    :try_start_10
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 263
    .line 264
    const-wide/16 v2, 0x400

    .line 265
    .line 266
    or-long/2addr p1, v2

    .line 267
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 268
    .line 269
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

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
    :catchall_8
    move-exception p1

    .line 278
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 279
    throw p1

    .line 280
    :cond_8
    const/16 v1, 0xca

    .line 281
    .line 282
    if-ne v1, p1, :cond_9

    .line 283
    .line 284
    check-cast p2, Ljava/lang/Boolean;

    .line 285
    .line 286
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 287
    .line 288
    .line 289
    move-result p1

    .line 290
    iput-boolean p1, p0, Lq8/cg;->i0:Z

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_12
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x800

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 299
    .line 300
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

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
    :catchall_9
    move-exception p1

    .line 309
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 310
    throw p1

    .line 311
    :cond_9
    const/16 v1, 0x5f

    .line 312
    .line 313
    if-ne v1, p1, :cond_a

    .line 314
    .line 315
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/cg;->c0:Lcom/apple/android/music/common/R0;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_14
    iget-wide p1, p0, Lq8/dg;->o0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/dg;->o0:J

    .line 326
    .line 327
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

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
    :catchall_a
    move-exception p1

    .line 336
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 337
    throw p1

    .line 338
    :cond_a
    const/4 p0, 0x0

    .line 339
    return p0
.end method

.method public final l()V
    .locals 37

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/dg;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/dg;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/cg;->d0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/cg;->j0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/cg;->e0:Z

    .line 16
    .line 17
    iget v8, v1, Lq8/cg;->g0:I

    .line 18
    .line 19
    iget v9, v1, Lq8/cg;->f0:F

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/cg;->h0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/cg;->b0:Lcom/apple/android/music/model/BaseContentItem;

    .line 24
    .line 25
    iget-boolean v12, v1, Lq8/cg;->l0:Z

    .line 26
    .line 27
    iget-boolean v13, v1, Lq8/cg;->k0:Z

    .line 28
    .line 29
    iget-boolean v14, v1, Lq8/cg;->i0:Z

    .line 30
    .line 31
    iget-object v15, v1, Lq8/cg;->c0:Lcom/apple/android/music/common/R0;

    .line 32
    .line 33
    const-wide/16 v16, 0x2032

    .line 34
    .line 35
    and-long v18, v2, v16

    .line 36
    .line 37
    cmp-long v18, v18, v4

    .line 38
    .line 39
    const-wide/16 v19, 0x4000

    .line 40
    .line 41
    if-eqz v18, :cond_1

    .line 42
    .line 43
    if-eqz v18, :cond_1

    .line 44
    .line 45
    if-eqz v6, :cond_0

    .line 46
    .line 47
    const-wide/32 v21, 0x8000

    .line 48
    .line 49
    .line 50
    or-long v2, v2, v21

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    or-long v2, v2, v19

    .line 54
    .line 55
    :cond_1
    :goto_0
    const-wide/16 v21, 0x20aa

    .line 56
    .line 57
    and-long v23, v2, v21

    .line 58
    .line 59
    cmp-long v18, v23, v4

    .line 60
    .line 61
    move-wide/from16 v23, v4

    .line 62
    .line 63
    if-eqz v18, :cond_8

    .line 64
    .line 65
    invoke-static {v11, v0, v7, v9}, Lcom/apple/android/music/common/TrackActionButton;->j(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z

    .line 66
    .line 67
    .line 68
    move-result v25

    .line 69
    invoke-static {v11, v0, v7, v9}, Lcom/apple/android/music/common/TrackActionButton;->k(Lcom/apple/android/music/model/BaseContentItem;ZZF)Z

    .line 70
    .line 71
    .line 72
    move-result v26

    .line 73
    if-eqz v18, :cond_3

    .line 74
    .line 75
    if-eqz v25, :cond_2

    .line 76
    .line 77
    const-wide/32 v27, 0x800000

    .line 78
    .line 79
    .line 80
    :goto_1
    or-long v2, v2, v27

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    const-wide/32 v27, 0x400000

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    :goto_2
    and-long v27, v2, v21

    .line 88
    .line 89
    cmp-long v18, v27, v23

    .line 90
    .line 91
    if-eqz v18, :cond_5

    .line 92
    .line 93
    if-eqz v26, :cond_4

    .line 94
    .line 95
    const-wide/32 v27, 0x80000

    .line 96
    .line 97
    .line 98
    :goto_3
    or-long v2, v2, v27

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    const-wide/32 v27, 0x40000

    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_5
    :goto_4
    if-eqz v25, :cond_6

    .line 106
    .line 107
    const/16 v18, 0x0

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_6
    const/16 v18, 0x8

    .line 111
    .line 112
    :goto_5
    if-eqz v26, :cond_7

    .line 113
    .line 114
    const/16 v25, 0x0

    .line 115
    .line 116
    goto :goto_6

    .line 117
    :cond_7
    const/16 v25, 0x8

    .line 118
    .line 119
    :goto_6
    move/from16 v5, v18

    .line 120
    .line 121
    move/from16 v29, v25

    .line 122
    .line 123
    goto :goto_7

    .line 124
    :cond_8
    const/4 v5, 0x0

    .line 125
    const/16 v29, 0x0

    .line 126
    .line 127
    :goto_7
    const-wide/16 v25, 0x242a

    .line 128
    .line 129
    and-long v27, v2, v25

    .line 130
    .line 131
    cmp-long v27, v27, v23

    .line 132
    .line 133
    const/16 v28, 0x1

    .line 134
    .line 135
    if-eqz v27, :cond_17

    .line 136
    .line 137
    sget v30, Lcom/apple/android/music/common/TrackActionButton;->x:I

    .line 138
    .line 139
    if-eqz v13, :cond_10

    .line 140
    .line 141
    if-eqz v11, :cond_f

    .line 142
    .line 143
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 148
    .line 149
    .line 150
    move-result-wide v31

    .line 151
    move-wide/from16 v33, v2

    .line 152
    .line 153
    invoke-static/range {v31 .. v32}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v4, v2}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    if-eqz v2, :cond_9

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_9
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    if-eqz v2, :cond_b

    .line 169
    .line 170
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 171
    .line 172
    .line 173
    move-result v2

    .line 174
    if-eqz v2, :cond_b

    .line 175
    .line 176
    :cond_a
    :goto_8
    move/from16 v2, v28

    .line 177
    .line 178
    goto :goto_9

    .line 179
    :cond_b
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_c

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_c
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_d

    .line 191
    .line 192
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 193
    .line 194
    .line 195
    move-result v2

    .line 196
    if-nez v2, :cond_d

    .line 197
    .line 198
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 199
    .line 200
    .line 201
    move-result v2

    .line 202
    if-nez v2, :cond_d

    .line 203
    .line 204
    if-nez v7, :cond_d

    .line 205
    .line 206
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 207
    .line 208
    .line 209
    move-result v2

    .line 210
    if-eqz v2, :cond_a

    .line 211
    .line 212
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 213
    .line 214
    .line 215
    move-result v2

    .line 216
    if-eqz v2, :cond_a

    .line 217
    .line 218
    :cond_d
    if-eqz v0, :cond_e

    .line 219
    .line 220
    goto :goto_8

    .line 221
    :cond_e
    const/4 v2, 0x0

    .line 222
    goto :goto_9

    .line 223
    :cond_f
    move-wide/from16 v33, v2

    .line 224
    .line 225
    goto :goto_8

    .line 226
    :goto_9
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 230
    .line 231
    .line 232
    goto :goto_b

    .line 233
    :cond_10
    move-wide/from16 v33, v2

    .line 234
    .line 235
    if-eqz v11, :cond_11

    .line 236
    .line 237
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 238
    .line 239
    .line 240
    move-result-wide v2

    .line 241
    cmp-long v2, v2, v23

    .line 242
    .line 243
    if-lez v2, :cond_11

    .line 244
    .line 245
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 246
    .line 247
    .line 248
    move-result-object v2

    .line 249
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getPersistentId()J

    .line 250
    .line 251
    .line 252
    move-result-wide v3

    .line 253
    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-virtual {v2, v3}, Lt8/e;->c(Ljava/lang/String;)Z

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    goto :goto_a

    .line 262
    :cond_11
    const/4 v2, 0x0

    .line 263
    :goto_a
    if-eqz v11, :cond_13

    .line 264
    .line 265
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-nez v3, :cond_12

    .line 270
    .line 271
    if-eqz v2, :cond_13

    .line 272
    .line 273
    :cond_12
    move/from16 v2, v28

    .line 274
    .line 275
    goto :goto_b

    .line 276
    :cond_13
    const/4 v2, 0x0

    .line 277
    :goto_b
    if-eqz v27, :cond_15

    .line 278
    .line 279
    if-eqz v2, :cond_14

    .line 280
    .line 281
    const-wide/32 v3, 0x20000

    .line 282
    .line 283
    .line 284
    :goto_c
    or-long v3, v33, v3

    .line 285
    .line 286
    goto :goto_d

    .line 287
    :cond_14
    const-wide/32 v3, 0x10000

    .line 288
    .line 289
    .line 290
    goto :goto_c

    .line 291
    :cond_15
    move-wide/from16 v3, v33

    .line 292
    .line 293
    :goto_d
    if-eqz v2, :cond_16

    .line 294
    .line 295
    const/4 v2, 0x0

    .line 296
    goto :goto_e

    .line 297
    :cond_16
    const/16 v2, 0x8

    .line 298
    .line 299
    :goto_e
    move-wide/from16 v35, v3

    .line 300
    .line 301
    move v4, v2

    .line 302
    move-wide/from16 v2, v35

    .line 303
    .line 304
    goto :goto_f

    .line 305
    :cond_17
    move-wide/from16 v33, v2

    .line 306
    .line 307
    const/4 v4, 0x0

    .line 308
    :goto_f
    and-long v19, v2, v19

    .line 309
    .line 310
    cmp-long v19, v19, v23

    .line 311
    .line 312
    if-eqz v19, :cond_18

    .line 313
    .line 314
    sget v19, Lcom/apple/android/music/common/TrackActionButton;->x:I

    .line 315
    .line 316
    if-eqz v7, :cond_18

    .line 317
    .line 318
    move-wide/from16 v19, v2

    .line 319
    .line 320
    invoke-virtual {v11}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    const/4 v3, 0x3

    .line 325
    if-eq v2, v3, :cond_19

    .line 326
    .line 327
    const/4 v3, 0x4

    .line 328
    if-eq v2, v3, :cond_19

    .line 329
    .line 330
    const/4 v3, 0x5

    .line 331
    if-eq v2, v3, :cond_19

    .line 332
    .line 333
    const/16 v3, 0x21

    .line 334
    .line 335
    if-eq v2, v3, :cond_19

    .line 336
    .line 337
    const/16 v3, 0x23

    .line 338
    .line 339
    if-eq v2, v3, :cond_19

    .line 340
    .line 341
    move/from16 v2, v28

    .line 342
    .line 343
    goto :goto_10

    .line 344
    :cond_18
    move-wide/from16 v19, v2

    .line 345
    .line 346
    :cond_19
    const/4 v2, 0x0

    .line 347
    :goto_10
    and-long v31, v19, v16

    .line 348
    .line 349
    cmp-long v3, v31, v23

    .line 350
    .line 351
    if-eqz v3, :cond_1e

    .line 352
    .line 353
    if-eqz v6, :cond_1a

    .line 354
    .line 355
    goto :goto_11

    .line 356
    :cond_1a
    move/from16 v28, v2

    .line 357
    .line 358
    :goto_11
    if-eqz v3, :cond_1c

    .line 359
    .line 360
    if-eqz v28, :cond_1b

    .line 361
    .line 362
    const-wide/32 v2, 0x200000

    .line 363
    .line 364
    .line 365
    :goto_12
    or-long v2, v19, v2

    .line 366
    .line 367
    goto :goto_13

    .line 368
    :cond_1b
    const-wide/32 v2, 0x100000

    .line 369
    .line 370
    .line 371
    goto :goto_12

    .line 372
    :cond_1c
    move-wide/from16 v2, v19

    .line 373
    .line 374
    :goto_13
    if-eqz v28, :cond_1d

    .line 375
    .line 376
    const/16 v18, 0x0

    .line 377
    .line 378
    goto :goto_14

    .line 379
    :cond_1d
    const/16 v18, 0x8

    .line 380
    .line 381
    :goto_14
    move/from16 v6, v18

    .line 382
    .line 383
    goto :goto_15

    .line 384
    :cond_1e
    move-wide/from16 v2, v19

    .line 385
    .line 386
    const/4 v6, 0x0

    .line 387
    :goto_15
    const-wide/16 v18, 0x2000

    .line 388
    .line 389
    and-long v18, v2, v18

    .line 390
    .line 391
    cmp-long v18, v18, v23

    .line 392
    .line 393
    if-eqz v18, :cond_1f

    .line 394
    .line 395
    move-wide/from16 v18, v2

    .line 396
    .line 397
    iget-object v2, v1, Lq8/cg;->X:Lcom/apple/android/music/common/views/TintableImageView;

    .line 398
    .line 399
    iget-object v3, v1, Lq8/dg;->n0:LU8/d;

    .line 400
    .line 401
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 402
    .line 403
    .line 404
    goto :goto_16

    .line 405
    :cond_1f
    move-wide/from16 v18, v2

    .line 406
    .line 407
    :goto_16
    and-long v2, v18, v25

    .line 408
    .line 409
    cmp-long v2, v2, v23

    .line 410
    .line 411
    if-eqz v2, :cond_21

    .line 412
    .line 413
    iget-object v2, v1, Lq8/cg;->X:Lcom/apple/android/music/common/views/TintableImageView;

    .line 414
    .line 415
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 416
    .line 417
    .line 418
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 419
    .line 420
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 421
    .line 422
    .line 423
    move-result-object v2

    .line 424
    iget-object v3, v1, Lq8/cg;->X:Lcom/apple/android/music/common/views/TintableImageView;

    .line 425
    .line 426
    if-eqz v7, :cond_20

    .line 427
    .line 428
    const/16 v4, 0x8

    .line 429
    .line 430
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 431
    .line 432
    .line 433
    goto :goto_17

    .line 434
    :cond_20
    invoke-virtual {v2, v3, v11, v0, v13}, Lq8/W2;->K(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;ZZ)V

    .line 435
    .line 436
    .line 437
    :cond_21
    :goto_17
    const-wide/16 v2, 0x2020

    .line 438
    .line 439
    and-long v2, v18, v2

    .line 440
    .line 441
    cmp-long v2, v2, v23

    .line 442
    .line 443
    if-eqz v2, :cond_23

    .line 444
    .line 445
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 446
    .line 447
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 448
    .line 449
    .line 450
    move-result v2

    .line 451
    if-eqz v2, :cond_22

    .line 452
    .line 453
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 454
    .line 455
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 456
    .line 457
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 458
    .line 459
    .line 460
    move-result-object v3

    .line 461
    const/16 v4, 0xd

    .line 462
    .line 463
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    :cond_22
    iget-object v2, v1, Lq8/cg;->Z:Lq8/gg;

    .line 467
    .line 468
    invoke-virtual {v2, v7}, Lq8/gg;->o0(Z)V

    .line 469
    .line 470
    .line 471
    iget-object v2, v1, Lq8/cg;->a0:Lq8/b3;

    .line 472
    .line 473
    invoke-virtual {v2, v7}, Lq8/b3;->o0(Z)V

    .line 474
    .line 475
    .line 476
    :cond_23
    const-wide/16 v2, 0x2002

    .line 477
    .line 478
    and-long v2, v18, v2

    .line 479
    .line 480
    cmp-long v2, v2, v23

    .line 481
    .line 482
    if-eqz v2, :cond_25

    .line 483
    .line 484
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 485
    .line 486
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 487
    .line 488
    .line 489
    move-result v2

    .line 490
    if-eqz v2, :cond_24

    .line 491
    .line 492
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 493
    .line 494
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 495
    .line 496
    const/16 v3, 0x4b

    .line 497
    .line 498
    invoke-virtual {v2, v3, v11}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    :cond_24
    iget-object v2, v1, Lq8/cg;->Z:Lq8/gg;

    .line 502
    .line 503
    invoke-virtual {v2, v11}, Lq8/gg;->r0(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 504
    .line 505
    .line 506
    iget-object v2, v1, Lq8/cg;->a0:Lq8/b3;

    .line 507
    .line 508
    invoke-virtual {v2, v11}, Lq8/b3;->r0(Lcom/apple/android/music/model/BaseContentItem;)V

    .line 509
    .line 510
    .line 511
    :cond_25
    const-wide/16 v2, 0x2040

    .line 512
    .line 513
    and-long v2, v18, v2

    .line 514
    .line 515
    cmp-long v2, v2, v23

    .line 516
    .line 517
    if-eqz v2, :cond_26

    .line 518
    .line 519
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 520
    .line 521
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 522
    .line 523
    .line 524
    move-result v2

    .line 525
    if-eqz v2, :cond_26

    .line 526
    .line 527
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 528
    .line 529
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 530
    .line 531
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    const/16 v4, 0x4c

    .line 536
    .line 537
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 538
    .line 539
    .line 540
    :cond_26
    const-wide/16 v2, 0x3000

    .line 541
    .line 542
    and-long v2, v18, v2

    .line 543
    .line 544
    cmp-long v2, v2, v23

    .line 545
    .line 546
    if-eqz v2, :cond_28

    .line 547
    .line 548
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 549
    .line 550
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 551
    .line 552
    .line 553
    move-result v2

    .line 554
    if-eqz v2, :cond_27

    .line 555
    .line 556
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 557
    .line 558
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 559
    .line 560
    const/16 v3, 0x5f

    .line 561
    .line 562
    invoke-virtual {v2, v3, v15}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    :cond_27
    iget-object v2, v1, Lq8/cg;->Z:Lq8/gg;

    .line 566
    .line 567
    invoke-virtual {v2, v15}, Lq8/gg;->p0(Lcom/apple/android/music/common/R0;)V

    .line 568
    .line 569
    .line 570
    iget-object v2, v1, Lq8/cg;->a0:Lq8/b3;

    .line 571
    .line 572
    invoke-virtual {v2, v15}, Lq8/b3;->p0(Lcom/apple/android/music/common/R0;)V

    .line 573
    .line 574
    .line 575
    :cond_28
    const-wide/16 v2, 0x2008

    .line 576
    .line 577
    and-long v2, v18, v2

    .line 578
    .line 579
    cmp-long v2, v2, v23

    .line 580
    .line 581
    if-eqz v2, :cond_2a

    .line 582
    .line 583
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 584
    .line 585
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 586
    .line 587
    .line 588
    move-result v2

    .line 589
    if-eqz v2, :cond_29

    .line 590
    .line 591
    iget-object v2, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 592
    .line 593
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 594
    .line 595
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 596
    .line 597
    .line 598
    move-result-object v3

    .line 599
    const/16 v4, 0xdb

    .line 600
    .line 601
    invoke-virtual {v2, v4, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    :cond_29
    iget-object v2, v1, Lq8/cg;->Z:Lq8/gg;

    .line 605
    .line 606
    invoke-virtual {v2, v0}, Lq8/gg;->q0(Z)V

    .line 607
    .line 608
    .line 609
    iget-object v2, v1, Lq8/cg;->a0:Lq8/b3;

    .line 610
    .line 611
    invoke-virtual {v2, v0}, Lq8/b3;->q0(Z)V

    .line 612
    .line 613
    .line 614
    :cond_2a
    const-wide/16 v2, 0x2100

    .line 615
    .line 616
    and-long v2, v18, v2

    .line 617
    .line 618
    cmp-long v0, v2, v23

    .line 619
    .line 620
    if-eqz v0, :cond_2b

    .line 621
    .line 622
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 623
    .line 624
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_2b

    .line 629
    .line 630
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 631
    .line 632
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 633
    .line 634
    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 635
    .line 636
    .line 637
    move-result-object v2

    .line 638
    const/16 v3, 0xe9

    .line 639
    .line 640
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 641
    .line 642
    .line 643
    :cond_2b
    const-wide/16 v2, 0x2200

    .line 644
    .line 645
    and-long v2, v18, v2

    .line 646
    .line 647
    cmp-long v0, v2, v23

    .line 648
    .line 649
    if-eqz v0, :cond_2c

    .line 650
    .line 651
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 652
    .line 653
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 654
    .line 655
    .line 656
    move-result v0

    .line 657
    if-eqz v0, :cond_2c

    .line 658
    .line 659
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 660
    .line 661
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 662
    .line 663
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    const/16 v3, 0xce

    .line 668
    .line 669
    invoke-virtual {v0, v3, v2}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 670
    .line 671
    .line 672
    :cond_2c
    and-long v2, v18, v16

    .line 673
    .line 674
    cmp-long v0, v2, v23

    .line 675
    .line 676
    if-eqz v0, :cond_2d

    .line 677
    .line 678
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 679
    .line 680
    invoke-virtual {v0}, Landroidx/databinding/p;->a()Z

    .line 681
    .line 682
    .line 683
    move-result v0

    .line 684
    if-nez v0, :cond_2d

    .line 685
    .line 686
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 687
    .line 688
    iget-object v0, v0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 689
    .line 690
    invoke-virtual {v0, v6}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 691
    .line 692
    .line 693
    :cond_2d
    const-wide/16 v2, 0x2080

    .line 694
    .line 695
    and-long v2, v18, v2

    .line 696
    .line 697
    cmp-long v0, v2, v23

    .line 698
    .line 699
    if-eqz v0, :cond_2e

    .line 700
    .line 701
    iget-object v0, v1, Lq8/cg;->Z:Lq8/gg;

    .line 702
    .line 703
    invoke-virtual {v0, v9}, Lq8/gg;->setProgress(F)V

    .line 704
    .line 705
    .line 706
    iget-object v0, v1, Lq8/cg;->a0:Lq8/b3;

    .line 707
    .line 708
    invoke-virtual {v0, v9}, Lq8/b3;->setProgress(F)V

    .line 709
    .line 710
    .line 711
    :cond_2e
    and-long v2, v18, v21

    .line 712
    .line 713
    cmp-long v0, v2, v23

    .line 714
    .line 715
    if-eqz v0, :cond_2f

    .line 716
    .line 717
    iget-object v0, v1, Lq8/cg;->Z:Lq8/gg;

    .line 718
    .line 719
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 720
    .line 721
    move/from16 v2, v29

    .line 722
    .line 723
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 724
    .line 725
    .line 726
    iget-object v0, v1, Lq8/cg;->a0:Lq8/b3;

    .line 727
    .line 728
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 729
    .line 730
    invoke-virtual {v0, v5}, Landroid/view/View;->setVisibility(I)V

    .line 731
    .line 732
    .line 733
    :cond_2f
    const-wide/16 v2, 0x2800

    .line 734
    .line 735
    and-long v2, v18, v2

    .line 736
    .line 737
    cmp-long v0, v2, v23

    .line 738
    .line 739
    if-eqz v0, :cond_30

    .line 740
    .line 741
    iget-object v0, v1, Lq8/dg;->m0:Landroid/widget/FrameLayout;

    .line 742
    .line 743
    invoke-virtual {v0, v14}, Landroid/view/View;->setClickable(Z)V

    .line 744
    .line 745
    .line 746
    :cond_30
    const-wide/16 v2, 0x2022

    .line 747
    .line 748
    and-long v2, v18, v2

    .line 749
    .line 750
    cmp-long v0, v2, v23

    .line 751
    .line 752
    if-eqz v0, :cond_31

    .line 753
    .line 754
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 755
    .line 756
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 757
    .line 758
    .line 759
    move-result-object v0

    .line 760
    iget-object v2, v1, Lq8/dg;->m0:Landroid/widget/FrameLayout;

    .line 761
    .line 762
    invoke-interface {v0, v2, v11}, Lq8/w0;->h(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 763
    .line 764
    .line 765
    :cond_31
    iget-object v0, v1, Lq8/cg;->a0:Lq8/b3;

    .line 766
    .line 767
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 768
    .line 769
    .line 770
    iget-object v0, v1, Lq8/cg;->Z:Lq8/gg;

    .line 771
    .line 772
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 773
    .line 774
    .line 775
    iget-object v0, v1, Lq8/cg;->Y:Landroidx/databinding/p;

    .line 776
    .line 777
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 778
    .line 779
    if-eqz v0, :cond_32

    .line 780
    .line 781
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 782
    .line 783
    .line 784
    :cond_32
    return-void

    .line 785
    :catchall_0
    move-exception v0

    .line 786
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 787
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/dg;->o0:J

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
    iget-object v0, p0, Lq8/cg;->a0:Lq8/b3;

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
    iget-object p0, p0, Lq8/cg;->Z:Lq8/gg;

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
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/dg;->o0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/cg;->a0:Lq8/b3;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/cg;->Z:Lq8/gg;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

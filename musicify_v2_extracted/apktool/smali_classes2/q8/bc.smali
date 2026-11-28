.class public final Lq8/bc;
.super Lq8/Zb;
.source "MusicApp"


# static fields
.field public static final w0:Landroidx/databinding/ViewDataBinding$f;

.field public static final x0:Landroid/util/SparseIntArray;


# instance fields
.field public final u0:Lq8/Rd;

.field public v0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/bc;->w0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v2, 0x7

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d074f

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Landroid/util/SparseIntArray;

    .line 33
    .line 34
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 35
    .line 36
    .line 37
    sput-object v0, Lq8/bc;->x0:Landroid/util/SparseIntArray;

    .line 38
    .line 39
    const v1, 0x7f0a0aff

    .line 40
    .line 41
    .line 42
    const/16 v2, 0x8

    .line 43
    .line 44
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 45
    .line 46
    .line 47
    const v1, 0x7f0a0160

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
    const v1, 0x7f0a0684

    .line 56
    .line 57
    .line 58
    const/16 v2, 0xa

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/bc;->w0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/bc;->x0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v2, 0xb

    .line 6
    .line 7
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x9

    .line 12
    .line 13
    aget-object v1, v0, v1

    .line 14
    .line 15
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    move-object v7, v1

    .line 21
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    aget-object v1, v0, v1

    .line 25
    .line 26
    move-object v8, v1

    .line 27
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 28
    .line 29
    const/4 v1, 0x6

    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    move-object v4, v1

    .line 33
    check-cast v4, Landroid/view/View;

    .line 34
    .line 35
    const/16 v1, 0xa

    .line 36
    .line 37
    aget-object v1, v0, v1

    .line 38
    .line 39
    check-cast v1, Landroid/widget/Space;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    aget-object v1, v0, v1

    .line 43
    .line 44
    move-object v6, v1

    .line 45
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    aget-object v1, v0, v1

    .line 49
    .line 50
    move-object v9, v1

    .line 51
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const/4 v1, 0x3

    .line 54
    aget-object v1, v0, v1

    .line 55
    .line 56
    move-object v10, v1

    .line 57
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    const/16 v1, 0x8

    .line 60
    .line 61
    aget-object v1, v0, v1

    .line 62
    .line 63
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 64
    .line 65
    move-object v2, p0

    .line 66
    move-object v5, p1

    .line 67
    move-object v3, p2

    .line 68
    invoke-direct/range {v2 .. v10}, Lq8/Zb;-><init>(Landroid/view/View;Landroid/view/View;Landroidx/databinding/f;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 69
    .line 70
    .line 71
    const-wide/16 p0, -0x1

    .line 72
    .line 73
    iput-wide p0, v2, Lq8/bc;->v0:J

    .line 74
    .line 75
    iget-object p0, v2, Lq8/Zb;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    const/4 p1, 0x0

    .line 78
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p0, v2, Lq8/Zb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 82
    .line 83
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    iget-object p0, v2, Lq8/Zb;->Z:Landroid/view/View;

    .line 87
    .line 88
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, v2, Lq8/Zb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 92
    .line 93
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    const/4 p0, 0x0

    .line 97
    aget-object p0, v0, p0

    .line 98
    .line 99
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 100
    .line 101
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const/4 p0, 0x7

    .line 105
    aget-object p0, v0, p0

    .line 106
    .line 107
    check-cast p0, Lq8/Rd;

    .line 108
    .line 109
    iput-object p0, v2, Lq8/bc;->u0:Lq8/Rd;

    .line 110
    .line 111
    if-eqz p0, :cond_0

    .line 112
    .line 113
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 114
    .line 115
    :cond_0
    iget-object p0, v2, Lq8/Zb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 116
    .line 117
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    iget-object p0, v2, Lq8/Zb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    const p0, 0x7f0a02dc

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Lq8/bc;->x()V

    .line 132
    .line 133
    .line 134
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
    check-cast p3, Landroidx/lifecycle/H;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    iput-boolean p1, p0, Lq8/Zb;->s0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0xd1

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
    iput-boolean p1, p0, Lq8/Zb;->g0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x29

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/util/List;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Zb;->t0:Ljava/util/List;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x8

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/bc;->v0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    const/16 v1, 0x44

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/String;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/Zb;->k0:Ljava/lang/String;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x10

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    iput-object p2, p0, Lq8/Zb;->h0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x20

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x188

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/Integer;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/Zb;->q0:Ljava/lang/Integer;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x40

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x150

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Ljava/lang/Integer;

    .line 177
    .line 178
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    iput p1, p0, Lq8/Zb;->d0:I

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x80

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x50

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/String;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Zb;->f0:Ljava/lang/String;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x100

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x1a8

    .line 231
    .line 232
    if-ne v1, p1, :cond_8

    .line 233
    .line 234
    check-cast p2, Ljava/lang/String;

    .line 235
    .line 236
    iput-object p2, p0, Lq8/Zb;->n0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x200

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x143

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/Integer;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Zb;->i0:Ljava/lang/Integer;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x400

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x1c

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Lcom/apple/android/music/i0;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Zb;->j0:Lcom/apple/android/music/i0;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x800

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x47

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/Integer;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/Zb;->l0:Ljava/lang/Integer;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x83

    .line 339
    .line 340
    if-ne v1, p1, :cond_c

    .line 341
    .line 342
    check-cast p2, Ljava/lang/Integer;

    .line 343
    .line 344
    iput-object p2, p0, Lq8/Zb;->r0:Ljava/lang/Integer;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x2000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/16 v1, 0x1b9

    .line 366
    .line 367
    if-ne v1, p1, :cond_d

    .line 368
    .line 369
    check-cast p2, Ljava/lang/String;

    .line 370
    .line 371
    iput-object p2, p0, Lq8/Zb;->m0:Ljava/lang/String;

    .line 372
    .line 373
    monitor-enter p0

    .line 374
    :try_start_1a
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 375
    .line 376
    const-wide/16 v2, 0x4000

    .line 377
    .line 378
    or-long/2addr p1, v2

    .line 379
    iput-wide p1, p0, Lq8/bc;->v0:J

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
    const/4 v1, 0x0

    .line 393
    const/16 v2, 0xbf

    .line 394
    .line 395
    if-ne v2, p1, :cond_e

    .line 396
    .line 397
    check-cast p2, Landroidx/lifecycle/H;

    .line 398
    .line 399
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 400
    .line 401
    .line 402
    iput-object p2, p0, Lq8/Zb;->e0:Landroidx/lifecycle/H;

    .line 403
    .line 404
    monitor-enter p0

    .line 405
    :try_start_1c
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 406
    .line 407
    const-wide/16 v3, 0x1

    .line 408
    .line 409
    or-long/2addr p1, v3

    .line 410
    iput-wide p1, p0, Lq8/bc;->v0:J

    .line 411
    .line 412
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 413
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 417
    .line 418
    .line 419
    return v0

    .line 420
    :catchall_e
    move-exception p1

    .line 421
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 422
    throw p1

    .line 423
    :cond_e
    const/16 v2, 0x1ab

    .line 424
    .line 425
    if-ne v2, p1, :cond_f

    .line 426
    .line 427
    check-cast p2, Ljava/lang/Integer;

    .line 428
    .line 429
    iput-object p2, p0, Lq8/Zb;->o0:Ljava/lang/Integer;

    .line 430
    .line 431
    monitor-enter p0

    .line 432
    :try_start_1e
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 433
    .line 434
    const-wide/32 v3, 0x8000

    .line 435
    .line 436
    .line 437
    or-long/2addr p1, v3

    .line 438
    iput-wide p1, p0, Lq8/bc;->v0:J

    .line 439
    .line 440
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 441
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 442
    .line 443
    .line 444
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 445
    .line 446
    .line 447
    return v0

    .line 448
    :catchall_f
    move-exception p1

    .line 449
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 450
    throw p1

    .line 451
    :cond_f
    const/16 v2, 0x187

    .line 452
    .line 453
    if-ne v2, p1, :cond_10

    .line 454
    .line 455
    check-cast p2, Ljava/lang/String;

    .line 456
    .line 457
    iput-object p2, p0, Lq8/Zb;->p0:Ljava/lang/String;

    .line 458
    .line 459
    monitor-enter p0

    .line 460
    :try_start_20
    iget-wide p1, p0, Lq8/bc;->v0:J

    .line 461
    .line 462
    const-wide/32 v3, 0x10000

    .line 463
    .line 464
    .line 465
    or-long/2addr p1, v3

    .line 466
    iput-wide p1, p0, Lq8/bc;->v0:J

    .line 467
    .line 468
    monitor-exit p0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 469
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 473
    .line 474
    .line 475
    return v0

    .line 476
    :catchall_10
    move-exception p1

    .line 477
    :try_start_21
    monitor-exit p0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    .line 478
    throw p1

    .line 479
    :cond_10
    return v1
.end method

.method public final l()V
    .locals 51

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/bc;->v0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/bc;->v0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Zb;->s0:Z

    .line 12
    .line 13
    iget-boolean v11, v1, Lq8/Zb;->g0:Z

    .line 14
    .line 15
    iget-object v6, v1, Lq8/Zb;->t0:Ljava/util/List;

    .line 16
    .line 17
    iget-object v7, v1, Lq8/Zb;->k0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v8, v1, Lq8/Zb;->h0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v9, v1, Lq8/Zb;->q0:Ljava/lang/Integer;

    .line 22
    .line 23
    iget v10, v1, Lq8/Zb;->d0:I

    .line 24
    .line 25
    move v12, v10

    .line 26
    iget-object v10, v1, Lq8/Zb;->f0:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v13, v1, Lq8/Zb;->n0:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v14, v1, Lq8/Zb;->i0:Ljava/lang/Integer;

    .line 31
    .line 32
    move-object v15, v13

    .line 33
    iget-object v13, v1, Lq8/Zb;->j0:Lcom/apple/android/music/i0;

    .line 34
    .line 35
    move-wide/from16 v17, v4

    .line 36
    .line 37
    iget-object v4, v1, Lq8/Zb;->l0:Ljava/lang/Integer;

    .line 38
    .line 39
    iget-object v5, v1, Lq8/Zb;->r0:Ljava/lang/Integer;

    .line 40
    .line 41
    move-wide/from16 v19, v2

    .line 42
    .line 43
    iget-object v2, v1, Lq8/Zb;->m0:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v1, Lq8/Zb;->e0:Landroidx/lifecycle/H;

    .line 46
    .line 47
    move-object/from16 v16, v3

    .line 48
    .line 49
    iget-object v3, v1, Lq8/Zb;->o0:Ljava/lang/Integer;

    .line 50
    .line 51
    move-object/from16 v21, v3

    .line 52
    .line 53
    iget-object v3, v1, Lq8/Zb;->p0:Ljava/lang/String;

    .line 54
    .line 55
    const-wide/32 v22, 0x22d05

    .line 56
    .line 57
    .line 58
    and-long v24, v19, v22

    .line 59
    .line 60
    cmp-long v24, v24, v17

    .line 61
    .line 62
    const-wide v25, 0x80000000L

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    const/16 v27, 0x0

    .line 68
    .line 69
    move-object/from16 v28, v4

    .line 70
    .line 71
    const/16 v29, 0x0

    .line 72
    .line 73
    if-eqz v24, :cond_8

    .line 74
    .line 75
    invoke-static {v5}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-eqz v16, :cond_0

    .line 80
    .line 81
    invoke-virtual/range {v16 .. v16}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v16

    .line 85
    check-cast v16, [Ljava/lang/String;

    .line 86
    .line 87
    move-object/from16 v4, v16

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_0
    move-object/from16 v4, v27

    .line 91
    .line 92
    :goto_0
    move/from16 v30, v5

    .line 93
    .line 94
    if-eqz v4, :cond_1

    .line 95
    .line 96
    array-length v5, v4

    .line 97
    :goto_1
    move-object/from16 v16, v4

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    goto :goto_2

    .line 101
    :cond_1
    move/from16 v5, v29

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :goto_2
    if-ne v5, v4, :cond_2

    .line 105
    .line 106
    move/from16 v31, v4

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_2
    move/from16 v31, v29

    .line 110
    .line 111
    :goto_3
    if-le v5, v4, :cond_3

    .line 112
    .line 113
    move v5, v4

    .line 114
    goto :goto_4

    .line 115
    :cond_3
    move/from16 v5, v29

    .line 116
    .line 117
    :goto_4
    if-eqz v24, :cond_5

    .line 118
    .line 119
    if-eqz v31, :cond_4

    .line 120
    .line 121
    or-long v19, v19, v25

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_4
    const-wide/32 v32, 0x40000000

    .line 125
    .line 126
    .line 127
    or-long v19, v19, v32

    .line 128
    .line 129
    :cond_5
    :goto_5
    and-long v32, v19, v22

    .line 130
    .line 131
    cmp-long v24, v32, v17

    .line 132
    .line 133
    if-eqz v24, :cond_6

    .line 134
    .line 135
    if-eqz v5, :cond_7

    .line 136
    .line 137
    const-wide/32 v32, 0x80000

    .line 138
    .line 139
    .line 140
    :goto_6
    or-long v19, v19, v32

    .line 141
    .line 142
    :cond_6
    move-object/from16 v24, v15

    .line 143
    .line 144
    move/from16 v15, v30

    .line 145
    .line 146
    goto :goto_7

    .line 147
    :cond_7
    const-wide/32 v32, 0x40000

    .line 148
    .line 149
    .line 150
    goto :goto_6

    .line 151
    :cond_8
    const/4 v4, 0x1

    .line 152
    move-object/from16 v24, v15

    .line 153
    .line 154
    move-object/from16 v16, v27

    .line 155
    .line 156
    move/from16 v5, v29

    .line 157
    .line 158
    move v15, v5

    .line 159
    move/from16 v31, v15

    .line 160
    .line 161
    :goto_7
    const-wide/32 v32, 0x20010

    .line 162
    .line 163
    .line 164
    and-long v34, v19, v32

    .line 165
    .line 166
    cmp-long v30, v34, v17

    .line 167
    .line 168
    if-eqz v30, :cond_b

    .line 169
    .line 170
    if-nez v7, :cond_9

    .line 171
    .line 172
    move/from16 v34, v4

    .line 173
    .line 174
    goto :goto_8

    .line 175
    :cond_9
    move/from16 v34, v29

    .line 176
    .line 177
    :goto_8
    if-eqz v30, :cond_c

    .line 178
    .line 179
    if-eqz v34, :cond_a

    .line 180
    .line 181
    const-wide/32 v35, 0x800000

    .line 182
    .line 183
    .line 184
    :goto_9
    or-long v19, v19, v35

    .line 185
    .line 186
    goto :goto_a

    .line 187
    :cond_a
    const-wide/32 v35, 0x400000

    .line 188
    .line 189
    .line 190
    goto :goto_9

    .line 191
    :cond_b
    move/from16 v34, v29

    .line 192
    .line 193
    :cond_c
    :goto_a
    const-wide/32 v35, 0x20040

    .line 194
    .line 195
    .line 196
    and-long v37, v19, v35

    .line 197
    .line 198
    cmp-long v30, v37, v17

    .line 199
    .line 200
    if-eqz v30, :cond_f

    .line 201
    .line 202
    if-nez v9, :cond_d

    .line 203
    .line 204
    move/from16 v37, v4

    .line 205
    .line 206
    goto :goto_b

    .line 207
    :cond_d
    move/from16 v37, v29

    .line 208
    .line 209
    :goto_b
    if-eqz v30, :cond_10

    .line 210
    .line 211
    if-eqz v37, :cond_e

    .line 212
    .line 213
    const-wide v38, 0x200000000L

    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    :goto_c
    or-long v19, v19, v38

    .line 219
    .line 220
    goto :goto_d

    .line 221
    :cond_e
    const-wide v38, 0x100000000L

    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    goto :goto_c

    .line 227
    :cond_f
    move/from16 v37, v29

    .line 228
    .line 229
    :cond_10
    :goto_d
    const-wide/32 v38, 0x20080

    .line 230
    .line 231
    .line 232
    and-long v40, v19, v38

    .line 233
    .line 234
    cmp-long v30, v40, v17

    .line 235
    .line 236
    if-eqz v30, :cond_14

    .line 237
    .line 238
    if-nez v12, :cond_11

    .line 239
    .line 240
    move v12, v4

    .line 241
    goto :goto_e

    .line 242
    :cond_11
    move/from16 v12, v29

    .line 243
    .line 244
    :goto_e
    if-eqz v30, :cond_13

    .line 245
    .line 246
    if-eqz v12, :cond_12

    .line 247
    .line 248
    const-wide/32 v40, 0x20000000

    .line 249
    .line 250
    .line 251
    :goto_f
    or-long v19, v19, v40

    .line 252
    .line 253
    goto :goto_10

    .line 254
    :cond_12
    const-wide/32 v40, 0x10000000

    .line 255
    .line 256
    .line 257
    goto :goto_f

    .line 258
    :cond_13
    :goto_10
    if-eqz v12, :cond_14

    .line 259
    .line 260
    const/16 v12, 0x8

    .line 261
    .line 262
    goto :goto_11

    .line 263
    :cond_14
    move/from16 v12, v29

    .line 264
    .line 265
    :goto_11
    const-wide/32 v40, 0x20200

    .line 266
    .line 267
    .line 268
    and-long v42, v19, v40

    .line 269
    .line 270
    cmp-long v30, v42, v17

    .line 271
    .line 272
    if-eqz v30, :cond_17

    .line 273
    .line 274
    if-nez v24, :cond_15

    .line 275
    .line 276
    move/from16 v42, v4

    .line 277
    .line 278
    goto :goto_12

    .line 279
    :cond_15
    move/from16 v42, v29

    .line 280
    .line 281
    :goto_12
    if-eqz v30, :cond_18

    .line 282
    .line 283
    if-eqz v42, :cond_16

    .line 284
    .line 285
    const-wide/32 v43, 0x200000

    .line 286
    .line 287
    .line 288
    :goto_13
    or-long v19, v19, v43

    .line 289
    .line 290
    goto :goto_14

    .line 291
    :cond_16
    const-wide/32 v43, 0x100000

    .line 292
    .line 293
    .line 294
    goto :goto_13

    .line 295
    :cond_17
    move/from16 v42, v29

    .line 296
    .line 297
    :cond_18
    :goto_14
    const-wide/32 v43, 0x21000

    .line 298
    .line 299
    .line 300
    and-long v45, v19, v43

    .line 301
    .line 302
    cmp-long v30, v45, v17

    .line 303
    .line 304
    if-eqz v30, :cond_1b

    .line 305
    .line 306
    if-nez v28, :cond_19

    .line 307
    .line 308
    move/from16 v45, v4

    .line 309
    .line 310
    goto :goto_15

    .line 311
    :cond_19
    move/from16 v45, v29

    .line 312
    .line 313
    :goto_15
    if-eqz v30, :cond_1c

    .line 314
    .line 315
    if-eqz v45, :cond_1a

    .line 316
    .line 317
    const-wide/32 v46, 0x8000000

    .line 318
    .line 319
    .line 320
    :goto_16
    or-long v19, v19, v46

    .line 321
    .line 322
    goto :goto_17

    .line 323
    :cond_1a
    const-wide/32 v46, 0x4000000

    .line 324
    .line 325
    .line 326
    goto :goto_16

    .line 327
    :cond_1b
    move/from16 v45, v29

    .line 328
    .line 329
    :cond_1c
    :goto_17
    const-wide/32 v46, 0x28000

    .line 330
    .line 331
    .line 332
    and-long v48, v19, v46

    .line 333
    .line 334
    cmp-long v30, v48, v17

    .line 335
    .line 336
    if-eqz v30, :cond_1f

    .line 337
    .line 338
    if-nez v21, :cond_1d

    .line 339
    .line 340
    goto :goto_18

    .line 341
    :cond_1d
    move/from16 v4, v29

    .line 342
    .line 343
    :goto_18
    if-eqz v30, :cond_20

    .line 344
    .line 345
    if-eqz v4, :cond_1e

    .line 346
    .line 347
    const-wide/32 v48, 0x2000000

    .line 348
    .line 349
    .line 350
    :goto_19
    or-long v19, v19, v48

    .line 351
    .line 352
    goto :goto_1a

    .line 353
    :cond_1e
    const-wide/32 v48, 0x1000000

    .line 354
    .line 355
    .line 356
    goto :goto_19

    .line 357
    :cond_1f
    move/from16 v4, v29

    .line 358
    .line 359
    :cond_20
    :goto_1a
    const-wide/32 v48, 0x30000

    .line 360
    .line 361
    .line 362
    and-long v48, v19, v48

    .line 363
    .line 364
    cmp-long v30, v48, v17

    .line 365
    .line 366
    and-long v22, v19, v22

    .line 367
    .line 368
    cmp-long v22, v22, v17

    .line 369
    .line 370
    if-eqz v22, :cond_21

    .line 371
    .line 372
    if-eqz v5, :cond_21

    .line 373
    .line 374
    move-object/from16 v5, v16

    .line 375
    .line 376
    goto :goto_1b

    .line 377
    :cond_21
    move-object/from16 v5, v27

    .line 378
    .line 379
    :goto_1b
    and-long v25, v19, v25

    .line 380
    .line 381
    cmp-long v23, v25, v17

    .line 382
    .line 383
    if-eqz v23, :cond_22

    .line 384
    .line 385
    if-eqz v16, :cond_22

    .line 386
    .line 387
    invoke-static/range {v16 .. v16}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    .line 389
    .line 390
    move-result-object v16

    .line 391
    check-cast v16, Ljava/lang/String;

    .line 392
    .line 393
    goto :goto_1c

    .line 394
    :cond_22
    move-object/from16 v16, v27

    .line 395
    .line 396
    :goto_1c
    and-long v25, v19, v40

    .line 397
    .line 398
    cmp-long v23, v25, v17

    .line 399
    .line 400
    if-eqz v23, :cond_24

    .line 401
    .line 402
    if-eqz v42, :cond_23

    .line 403
    .line 404
    const-string v24, ""

    .line 405
    .line 406
    :cond_23
    invoke-static/range {v24 .. v24}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 407
    .line 408
    .line 409
    move-result-object v24

    .line 410
    move-object/from16 v50, v24

    .line 411
    .line 412
    move/from16 v24, v4

    .line 413
    .line 414
    move-object/from16 v4, v50

    .line 415
    .line 416
    goto :goto_1d

    .line 417
    :cond_24
    move/from16 v24, v4

    .line 418
    .line 419
    move-object/from16 v4, v27

    .line 420
    .line 421
    :goto_1d
    and-long v25, v19, v32

    .line 422
    .line 423
    cmp-long v25, v25, v17

    .line 424
    .line 425
    if-eqz v25, :cond_26

    .line 426
    .line 427
    if-eqz v34, :cond_25

    .line 428
    .line 429
    const-string v7, ""

    .line 430
    .line 431
    :cond_25
    invoke-static {v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 432
    .line 433
    .line 434
    move-result-object v7

    .line 435
    goto :goto_1e

    .line 436
    :cond_26
    move-object/from16 v7, v27

    .line 437
    .line 438
    :goto_1e
    and-long v32, v19, v46

    .line 439
    .line 440
    cmp-long v26, v32, v17

    .line 441
    .line 442
    if-eqz v26, :cond_28

    .line 443
    .line 444
    if-eqz v24, :cond_27

    .line 445
    .line 446
    move/from16 v21, v29

    .line 447
    .line 448
    goto :goto_1f

    .line 449
    :cond_27
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    .line 450
    .line 451
    .line 452
    move-result v21

    .line 453
    :goto_1f
    move/from16 v50, v21

    .line 454
    .line 455
    move-object/from16 v21, v5

    .line 456
    .line 457
    move/from16 v5, v50

    .line 458
    .line 459
    goto :goto_20

    .line 460
    :cond_28
    move-object/from16 v21, v5

    .line 461
    .line 462
    move/from16 v5, v29

    .line 463
    .line 464
    :goto_20
    and-long v32, v19, v43

    .line 465
    .line 466
    cmp-long v24, v32, v17

    .line 467
    .line 468
    if-eqz v24, :cond_2a

    .line 469
    .line 470
    if-eqz v45, :cond_29

    .line 471
    .line 472
    move/from16 v28, v29

    .line 473
    .line 474
    goto :goto_21

    .line 475
    :cond_29
    invoke-virtual/range {v28 .. v28}, Ljava/lang/Integer;->intValue()I

    .line 476
    .line 477
    .line 478
    move-result v28

    .line 479
    :goto_21
    move/from16 v50, v28

    .line 480
    .line 481
    move-object/from16 v28, v6

    .line 482
    .line 483
    move/from16 v6, v50

    .line 484
    .line 485
    goto :goto_22

    .line 486
    :cond_2a
    move-object/from16 v28, v6

    .line 487
    .line 488
    move/from16 v6, v29

    .line 489
    .line 490
    :goto_22
    and-long v32, v19, v35

    .line 491
    .line 492
    cmp-long v32, v32, v17

    .line 493
    .line 494
    if-eqz v32, :cond_2c

    .line 495
    .line 496
    if-eqz v37, :cond_2b

    .line 497
    .line 498
    goto :goto_23

    .line 499
    :cond_2b
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 500
    .line 501
    .line 502
    move-result v29

    .line 503
    :cond_2c
    :goto_23
    if-eqz v22, :cond_2d

    .line 504
    .line 505
    if-eqz v31, :cond_2d

    .line 506
    .line 507
    move-object/from16 v27, v16

    .line 508
    .line 509
    :cond_2d
    if-eqz v25, :cond_2e

    .line 510
    .line 511
    iget-object v9, v1, Lq8/Zb;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 512
    .line 513
    invoke-static {v9, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 514
    .line 515
    .line 516
    :cond_2e
    if-eqz v24, :cond_2f

    .line 517
    .line 518
    iget-object v7, v1, Lq8/Zb;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 519
    .line 520
    invoke-virtual {v7, v6}, Landroid/view/View;->setVisibility(I)V

    .line 521
    .line 522
    .line 523
    :cond_2f
    if-eqz v23, :cond_30

    .line 524
    .line 525
    iget-object v6, v1, Lq8/Zb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 526
    .line 527
    invoke-static {v6, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 528
    .line 529
    .line 530
    :cond_30
    if-eqz v26, :cond_31

    .line 531
    .line 532
    iget-object v4, v1, Lq8/Zb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 533
    .line 534
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 535
    .line 536
    .line 537
    :cond_31
    and-long v4, v19, v38

    .line 538
    .line 539
    cmp-long v4, v4, v17

    .line 540
    .line 541
    if-eqz v4, :cond_32

    .line 542
    .line 543
    iget-object v4, v1, Lq8/Zb;->Z:Landroid/view/View;

    .line 544
    .line 545
    invoke-virtual {v4, v12}, Landroid/view/View;->setVisibility(I)V

    .line 546
    .line 547
    .line 548
    :cond_32
    const-wide/32 v4, 0x20020

    .line 549
    .line 550
    .line 551
    and-long v4, v19, v4

    .line 552
    .line 553
    cmp-long v4, v4, v17

    .line 554
    .line 555
    if-eqz v4, :cond_33

    .line 556
    .line 557
    iget-object v4, v1, Lq8/Zb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 558
    .line 559
    invoke-virtual {v4, v8}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 560
    .line 561
    .line 562
    :cond_33
    if-eqz v22, :cond_34

    .line 563
    .line 564
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 565
    .line 566
    move-object v6, v4

    .line 567
    check-cast v6, Lq8/w0;

    .line 568
    .line 569
    iget-object v7, v1, Lq8/Zb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 570
    .line 571
    sget-object v12, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 572
    .line 573
    const/16 v16, 0x0

    .line 574
    .line 575
    move-object/from16 v9, v21

    .line 576
    .line 577
    move-object/from16 v8, v27

    .line 578
    .line 579
    move-object/from16 v4, v28

    .line 580
    .line 581
    move/from16 v5, v29

    .line 582
    .line 583
    invoke-static/range {v6 .. v16}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 584
    .line 585
    .line 586
    goto :goto_24

    .line 587
    :cond_34
    move-object/from16 v4, v28

    .line 588
    .line 589
    move/from16 v5, v29

    .line 590
    .line 591
    :goto_24
    const-wide/32 v6, 0x20008

    .line 592
    .line 593
    .line 594
    and-long v6, v19, v6

    .line 595
    .line 596
    cmp-long v6, v6, v17

    .line 597
    .line 598
    if-eqz v6, :cond_35

    .line 599
    .line 600
    iget-object v6, v1, Lq8/bc;->u0:Lq8/Rd;

    .line 601
    .line 602
    invoke-virtual {v6, v4}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 603
    .line 604
    .line 605
    :cond_35
    if-eqz v30, :cond_36

    .line 606
    .line 607
    iget-object v4, v1, Lq8/Zb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 608
    .line 609
    invoke-static {v4, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 610
    .line 611
    .line 612
    :cond_36
    if-eqz v32, :cond_37

    .line 613
    .line 614
    iget-object v3, v1, Lq8/Zb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 615
    .line 616
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 617
    .line 618
    .line 619
    :cond_37
    const-wide/32 v3, 0x24000

    .line 620
    .line 621
    .line 622
    and-long v3, v19, v3

    .line 623
    .line 624
    cmp-long v3, v3, v17

    .line 625
    .line 626
    if-eqz v3, :cond_38

    .line 627
    .line 628
    iget-object v3, v1, Lq8/Zb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 629
    .line 630
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 631
    .line 632
    .line 633
    :cond_38
    const-wide/32 v3, 0x24002

    .line 634
    .line 635
    .line 636
    and-long v3, v19, v3

    .line 637
    .line 638
    cmp-long v3, v3, v17

    .line 639
    .line 640
    if-eqz v3, :cond_39

    .line 641
    .line 642
    iget-object v3, v1, Lq8/Zb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 643
    .line 644
    invoke-static {v3, v0, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 645
    .line 646
    .line 647
    :cond_39
    iget-object v0, v1, Lq8/bc;->u0:Lq8/Rd;

    .line 648
    .line 649
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 650
    .line 651
    .line 652
    return-void

    .line 653
    :catchall_0
    move-exception v0

    .line 654
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 655
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/bc;->v0:J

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
    iget-object p0, p0, Lq8/bc;->u0:Lq8/Rd;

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
    const-wide/32 v0, 0x20000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/bc;->v0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/bc;->u0:Lq8/Rd;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw v0
.end method

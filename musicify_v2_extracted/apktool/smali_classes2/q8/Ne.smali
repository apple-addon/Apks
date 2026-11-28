.class public final Lq8/Ne;
.super Lq8/Me;
.source "MusicApp"


# static fields
.field public static final w0:Landroidx/databinding/ViewDataBinding$f;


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
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Ne;->w0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "calendar_badge_extra_small"

    .line 11
    .line 12
    const-string v2, "social_badges"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x6

    .line 19
    const/4 v3, 0x7

    .line 20
    filled-new-array {v2, v3}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const v3, 0x7f0d0161

    .line 25
    .line 26
    .line 27
    const v4, 0x7f0d074f

    .line 28
    .line 29
    .line 30
    filled-new-array {v3, v4}, [I

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/Ne;->w0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x6

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Lq8/x1;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v7, v1

    .line 20
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v8, v1

    .line 26
    check-cast v8, Landroid/widget/FrameLayout;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    move-object v9, v1

    .line 32
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 33
    .line 34
    const/4 v1, 0x4

    .line 35
    aget-object v1, v0, v1

    .line 36
    .line 37
    move-object v10, v1

    .line 38
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    aget-object v1, v0, v1

    .line 42
    .line 43
    move-object v11, v1

    .line 44
    check-cast v11, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    aget-object v1, v0, v1

    .line 48
    .line 49
    move-object v12, v1

    .line 50
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 51
    .line 52
    move-object v3, p0

    .line 53
    move-object v4, p1

    .line 54
    move-object v5, p2

    .line 55
    invoke-direct/range {v3 .. v12}, Lq8/Me;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/x1;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 56
    .line 57
    .line 58
    const-wide/16 p0, -0x1

    .line 59
    .line 60
    iput-wide p0, v3, Lq8/Ne;->v0:J

    .line 61
    .line 62
    iget-object p0, v3, Lq8/Me;->X:Lq8/x1;

    .line 63
    .line 64
    if-eqz p0, :cond_0

    .line 65
    .line 66
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 67
    .line 68
    :cond_0
    iget-object p0, v3, Lq8/Me;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 69
    .line 70
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v3, Lq8/Me;->Z:Landroid/widget/FrameLayout;

    .line 74
    .line 75
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const/4 p0, 0x7

    .line 79
    aget-object p0, v0, p0

    .line 80
    .line 81
    check-cast p0, Lq8/Rd;

    .line 82
    .line 83
    iput-object p0, v3, Lq8/Ne;->u0:Lq8/Rd;

    .line 84
    .line 85
    if-eqz p0, :cond_1

    .line 86
    .line 87
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 88
    .line 89
    :cond_1
    iget-object p0, v3, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, v3, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object p0, v3, Lq8/Me;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 100
    .line 101
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, v3, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 105
    .line 106
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const p0, 0x7f0a02dc

    .line 110
    .line 111
    .line 112
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v3}, Lq8/Ne;->x()V

    .line 116
    .line 117
    .line 118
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
    check-cast p3, Lq8/x1;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0xba

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/Me;->m0:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0xe0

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
    iput-boolean p1, p0, Lq8/Me;->p0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0xdf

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
    iput-boolean p1, p0, Lq8/Me;->o0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x29

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/util/List;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/Me;->n0:Ljava/util/List;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x10

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/Ne;->v0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0x1a

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/String;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/Me;->f0:Ljava/lang/String;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x20

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/Ne;->v0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x1a9

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Ljava/lang/String;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/Me;->k0:Ljava/lang/String;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x40

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x127

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Ljava/lang/String;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/Me;->q0:Ljava/lang/String;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x80

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x54

    .line 204
    .line 205
    if-ne v1, p1, :cond_7

    .line 206
    .line 207
    check-cast p2, Ljava/lang/Integer;

    .line 208
    .line 209
    iput-object p2, p0, Lq8/Me;->t0:Ljava/lang/Integer;

    .line 210
    .line 211
    monitor-enter p0

    .line 212
    :try_start_e
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 213
    .line 214
    const-wide/16 v2, 0x100

    .line 215
    .line 216
    or-long/2addr p1, v2

    .line 217
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    iput-object p2, p0, Lq8/Me;->e0:Ljava/lang/String;

    .line 237
    .line 238
    monitor-enter p0

    .line 239
    :try_start_10
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 240
    .line 241
    const-wide/16 v2, 0x200

    .line 242
    .line 243
    or-long/2addr p1, v2

    .line 244
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x1a8

    .line 258
    .line 259
    if-ne v1, p1, :cond_9

    .line 260
    .line 261
    check-cast p2, Ljava/lang/String;

    .line 262
    .line 263
    iput-object p2, p0, Lq8/Me;->j0:Ljava/lang/String;

    .line 264
    .line 265
    monitor-enter p0

    .line 266
    :try_start_12
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 267
    .line 268
    const-wide/16 v2, 0x400

    .line 269
    .line 270
    or-long/2addr p1, v2

    .line 271
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x143

    .line 285
    .line 286
    if-ne v1, p1, :cond_a

    .line 287
    .line 288
    check-cast p2, Ljava/lang/Integer;

    .line 289
    .line 290
    iput-object p2, p0, Lq8/Me;->g0:Ljava/lang/Integer;

    .line 291
    .line 292
    monitor-enter p0

    .line 293
    :try_start_14
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 294
    .line 295
    const-wide/16 v2, 0x800

    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x1c

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Lcom/apple/android/music/i0;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/Me;->h0:Lcom/apple/android/music/i0;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 321
    .line 322
    const-wide/16 v2, 0x1000

    .line 323
    .line 324
    or-long/2addr p1, v2

    .line 325
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    iput-object p2, p0, Lq8/Me;->l0:Ljava/lang/Integer;

    .line 345
    .line 346
    monitor-enter p0

    .line 347
    :try_start_18
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 348
    .line 349
    const-wide/16 v2, 0x2000

    .line 350
    .line 351
    or-long/2addr p1, v2

    .line 352
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x67

    .line 366
    .line 367
    if-ne v1, p1, :cond_d

    .line 368
    .line 369
    check-cast p2, Ljava/lang/String;

    .line 370
    .line 371
    iput-object p2, p0, Lq8/Me;->r0:Ljava/lang/String;

    .line 372
    .line 373
    monitor-enter p0

    .line 374
    :try_start_1a
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 375
    .line 376
    const-wide/16 v2, 0x4000

    .line 377
    .line 378
    or-long/2addr p1, v2

    .line 379
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0x1b9

    .line 393
    .line 394
    if-ne v1, p1, :cond_e

    .line 395
    .line 396
    check-cast p2, Ljava/lang/String;

    .line 397
    .line 398
    iput-object p2, p0, Lq8/Me;->i0:Ljava/lang/String;

    .line 399
    .line 400
    monitor-enter p0

    .line 401
    :try_start_1c
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 402
    .line 403
    const-wide/32 v2, 0x8000

    .line 404
    .line 405
    .line 406
    or-long/2addr p1, v2

    .line 407
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/16 v1, 0xd3

    .line 421
    .line 422
    if-ne v1, p1, :cond_f

    .line 423
    .line 424
    check-cast p2, Ljava/lang/Boolean;

    .line 425
    .line 426
    iput-object p2, p0, Lq8/Me;->s0:Ljava/lang/Boolean;

    .line 427
    .line 428
    monitor-enter p0

    .line 429
    :try_start_1e
    iget-wide p1, p0, Lq8/Ne;->v0:J

    .line 430
    .line 431
    const-wide/32 v2, 0x10000

    .line 432
    .line 433
    .line 434
    or-long/2addr p1, v2

    .line 435
    iput-wide p1, p0, Lq8/Ne;->v0:J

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
    const/4 p0, 0x0

    .line 449
    return p0
.end method

.method public final l()V
    .locals 56

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ne;->v0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ne;->v0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Me;->m0:F

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Me;->p0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Me;->o0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Me;->n0:Ljava/util/List;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Me;->f0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Me;->k0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Me;->q0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/Me;->t0:Ljava/lang/Integer;

    .line 26
    .line 27
    iget-object v15, v1, Lq8/Me;->e0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v13, v1, Lq8/Me;->j0:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v14, v1, Lq8/Me;->g0:Ljava/lang/Integer;

    .line 32
    .line 33
    move-wide/from16 v24, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/Me;->h0:Lcom/apple/android/music/i0;

    .line 36
    .line 37
    iget-object v5, v1, Lq8/Me;->l0:Ljava/lang/Integer;

    .line 38
    .line 39
    move-wide/from16 v16, v2

    .line 40
    .line 41
    iget-object v2, v1, Lq8/Me;->r0:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, v1, Lq8/Me;->i0:Ljava/lang/String;

    .line 44
    .line 45
    move-object/from16 v18, v5

    .line 46
    .line 47
    iget-object v5, v1, Lq8/Me;->s0:Ljava/lang/Boolean;

    .line 48
    .line 49
    const-wide/32 v19, 0x20002

    .line 50
    .line 51
    .line 52
    and-long v21, v16, v19

    .line 53
    .line 54
    cmp-long v21, v21, v24

    .line 55
    .line 56
    const/16 v22, 0x1

    .line 57
    .line 58
    move-object/from16 v23, v5

    .line 59
    .line 60
    const/16 v26, 0x0

    .line 61
    .line 62
    if-eqz v21, :cond_4

    .line 63
    .line 64
    const/high16 v27, 0x3f800000    # 1.0f

    .line 65
    .line 66
    cmpl-float v27, v0, v27

    .line 67
    .line 68
    if-lez v27, :cond_0

    .line 69
    .line 70
    move/from16 v27, v22

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    move/from16 v27, v26

    .line 74
    .line 75
    :goto_0
    if-eqz v21, :cond_2

    .line 76
    .line 77
    if-eqz v27, :cond_1

    .line 78
    .line 79
    const-wide/32 v28, 0x2000000

    .line 80
    .line 81
    .line 82
    :goto_1
    or-long v16, v16, v28

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_1
    const-wide/32 v28, 0x1000000

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    :goto_2
    if-eqz v27, :cond_3

    .line 90
    .line 91
    iget-object v5, v1, Lq8/Me;->Z:Landroid/widget/FrameLayout;

    .line 92
    .line 93
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    move-object/from16 v21, v10

    .line 98
    .line 99
    const v10, 0x7f140bf1

    .line 100
    .line 101
    .line 102
    :goto_3
    invoke-virtual {v5, v10}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    goto :goto_4

    .line 107
    :cond_3
    move-object/from16 v21, v10

    .line 108
    .line 109
    iget-object v5, v1, Lq8/Me;->Z:Landroid/widget/FrameLayout;

    .line 110
    .line 111
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    const v10, 0x7f140ac9

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_4
    move-object/from16 v21, v10

    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    :goto_4
    const-wide/32 v28, 0x20040

    .line 123
    .line 124
    .line 125
    and-long v30, v16, v28

    .line 126
    .line 127
    cmp-long v10, v30, v24

    .line 128
    .line 129
    const/16 v30, 0x8

    .line 130
    .line 131
    if-eqz v10, :cond_b

    .line 132
    .line 133
    invoke-static/range {v21 .. v21}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 134
    .line 135
    .line 136
    move-result v31

    .line 137
    if-nez v21, :cond_5

    .line 138
    .line 139
    move/from16 v32, v22

    .line 140
    .line 141
    goto :goto_5

    .line 142
    :cond_5
    move/from16 v32, v26

    .line 143
    .line 144
    :goto_5
    if-eqz v10, :cond_7

    .line 145
    .line 146
    if-eqz v31, :cond_6

    .line 147
    .line 148
    const-wide/32 v33, 0x200000

    .line 149
    .line 150
    .line 151
    :goto_6
    or-long v16, v16, v33

    .line 152
    .line 153
    goto :goto_7

    .line 154
    :cond_6
    const-wide/32 v33, 0x100000

    .line 155
    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_7
    :goto_7
    and-long v33, v16, v28

    .line 159
    .line 160
    cmp-long v10, v33, v24

    .line 161
    .line 162
    if-eqz v10, :cond_9

    .line 163
    .line 164
    if-eqz v32, :cond_8

    .line 165
    .line 166
    const-wide v33, 0x2000000000L

    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    :goto_8
    or-long v16, v16, v33

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_8
    const-wide v33, 0x1000000000L

    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    goto :goto_8

    .line 180
    :cond_9
    :goto_9
    if-eqz v31, :cond_a

    .line 181
    .line 182
    move/from16 v10, v30

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_a
    move/from16 v10, v26

    .line 186
    .line 187
    goto :goto_a

    .line 188
    :cond_b
    move/from16 v10, v26

    .line 189
    .line 190
    move/from16 v32, v10

    .line 191
    .line 192
    :goto_a
    const-wide/32 v33, 0x30100

    .line 193
    .line 194
    .line 195
    and-long v35, v16, v33

    .line 196
    .line 197
    cmp-long v31, v35, v24

    .line 198
    .line 199
    if-eqz v31, :cond_e

    .line 200
    .line 201
    if-eqz v12, :cond_c

    .line 202
    .line 203
    move/from16 v35, v22

    .line 204
    .line 205
    goto :goto_b

    .line 206
    :cond_c
    move/from16 v35, v26

    .line 207
    .line 208
    :goto_b
    if-eqz v31, :cond_f

    .line 209
    .line 210
    if-eqz v35, :cond_d

    .line 211
    .line 212
    const-wide/32 v36, 0x80000

    .line 213
    .line 214
    .line 215
    :goto_c
    or-long v16, v16, v36

    .line 216
    .line 217
    goto :goto_d

    .line 218
    :cond_d
    const-wide/32 v36, 0x40000

    .line 219
    .line 220
    .line 221
    goto :goto_c

    .line 222
    :cond_e
    move/from16 v35, v26

    .line 223
    .line 224
    :cond_f
    :goto_d
    const-wide/32 v36, 0x23a00

    .line 225
    .line 226
    .line 227
    and-long v38, v16, v36

    .line 228
    .line 229
    cmp-long v31, v38, v24

    .line 230
    .line 231
    move-object/from16 v38, v13

    .line 232
    .line 233
    const-wide/32 v39, 0x21000

    .line 234
    .line 235
    .line 236
    if-eqz v31, :cond_16

    .line 237
    .line 238
    and-long v41, v16, v39

    .line 239
    .line 240
    cmp-long v31, v41, v24

    .line 241
    .line 242
    if-eqz v31, :cond_15

    .line 243
    .line 244
    sget-object v13, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 245
    .line 246
    if-ne v4, v13, :cond_10

    .line 247
    .line 248
    move/from16 v13, v22

    .line 249
    .line 250
    goto :goto_e

    .line 251
    :cond_10
    move/from16 v13, v26

    .line 252
    .line 253
    :goto_e
    if-eqz v31, :cond_12

    .line 254
    .line 255
    if-eqz v13, :cond_11

    .line 256
    .line 257
    const-wide v42, 0x20a00000000L

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    :goto_f
    or-long v16, v16, v42

    .line 263
    .line 264
    goto :goto_10

    .line 265
    :cond_11
    const-wide v42, 0x10500000000L

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    goto :goto_f

    .line 271
    :cond_12
    :goto_10
    if-eqz v13, :cond_13

    .line 272
    .line 273
    const/16 v31, 0x11

    .line 274
    .line 275
    goto :goto_11

    .line 276
    :cond_13
    const v31, 0x800003

    .line 277
    .line 278
    .line 279
    :goto_11
    if-eqz v13, :cond_14

    .line 280
    .line 281
    const/16 v42, 0x4

    .line 282
    .line 283
    goto :goto_12

    .line 284
    :cond_14
    const/16 v42, 0x5

    .line 285
    .line 286
    goto :goto_12

    .line 287
    :cond_15
    move/from16 v13, v26

    .line 288
    .line 289
    move/from16 v31, v13

    .line 290
    .line 291
    move/from16 v42, v31

    .line 292
    .line 293
    :goto_12
    invoke-static/range {v18 .. v18}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 294
    .line 295
    .line 296
    move-result v18

    .line 297
    move/from16 v55, v31

    .line 298
    .line 299
    move-object/from16 v31, v4

    .line 300
    .line 301
    move/from16 v4, v55

    .line 302
    .line 303
    move/from16 v55, v42

    .line 304
    .line 305
    move-object/from16 v42, v14

    .line 306
    .line 307
    move/from16 v14, v55

    .line 308
    .line 309
    goto :goto_13

    .line 310
    :cond_16
    move-object/from16 v31, v4

    .line 311
    .line 312
    move-object/from16 v42, v14

    .line 313
    .line 314
    move/from16 v4, v26

    .line 315
    .line 316
    move v13, v4

    .line 317
    move v14, v13

    .line 318
    move/from16 v18, v14

    .line 319
    .line 320
    :goto_13
    const-wide/32 v43, 0x20400

    .line 321
    .line 322
    .line 323
    and-long v45, v16, v43

    .line 324
    .line 325
    cmp-long v45, v45, v24

    .line 326
    .line 327
    if-eqz v45, :cond_1e

    .line 328
    .line 329
    if-nez v38, :cond_17

    .line 330
    .line 331
    move/from16 v46, v22

    .line 332
    .line 333
    goto :goto_14

    .line 334
    :cond_17
    move/from16 v46, v26

    .line 335
    .line 336
    :goto_14
    invoke-static/range {v38 .. v38}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 337
    .line 338
    .line 339
    move-result v47

    .line 340
    if-eqz v45, :cond_19

    .line 341
    .line 342
    if-eqz v46, :cond_18

    .line 343
    .line 344
    const-wide/32 v48, 0x20000000

    .line 345
    .line 346
    .line 347
    :goto_15
    or-long v16, v16, v48

    .line 348
    .line 349
    goto :goto_16

    .line 350
    :cond_18
    const-wide/32 v48, 0x10000000

    .line 351
    .line 352
    .line 353
    goto :goto_15

    .line 354
    :cond_19
    :goto_16
    and-long v48, v16, v43

    .line 355
    .line 356
    cmp-long v45, v48, v24

    .line 357
    .line 358
    if-eqz v45, :cond_1b

    .line 359
    .line 360
    if-eqz v47, :cond_1a

    .line 361
    .line 362
    const-wide v48, 0x88000000L

    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    :goto_17
    or-long v16, v16, v48

    .line 368
    .line 369
    goto :goto_18

    .line 370
    :cond_1a
    const-wide/32 v48, 0x44000000

    .line 371
    .line 372
    .line 373
    goto :goto_17

    .line 374
    :cond_1b
    :goto_18
    if-eqz v47, :cond_1c

    .line 375
    .line 376
    const/16 v22, 0x2

    .line 377
    .line 378
    :cond_1c
    if-eqz v47, :cond_1d

    .line 379
    .line 380
    move/from16 v45, v30

    .line 381
    .line 382
    goto :goto_19

    .line 383
    :cond_1d
    move/from16 v45, v26

    .line 384
    .line 385
    :goto_19
    move/from16 v55, v45

    .line 386
    .line 387
    move/from16 v45, v6

    .line 388
    .line 389
    move/from16 v6, v22

    .line 390
    .line 391
    move/from16 v22, v46

    .line 392
    .line 393
    move/from16 v46, v7

    .line 394
    .line 395
    move/from16 v7, v55

    .line 396
    .line 397
    goto :goto_1a

    .line 398
    :cond_1e
    move/from16 v45, v6

    .line 399
    .line 400
    move/from16 v46, v7

    .line 401
    .line 402
    move/from16 v6, v26

    .line 403
    .line 404
    move v7, v6

    .line 405
    move/from16 v22, v7

    .line 406
    .line 407
    :goto_1a
    const-wide/32 v47, 0x24080

    .line 408
    .line 409
    .line 410
    and-long v49, v16, v47

    .line 411
    .line 412
    cmp-long v49, v49, v24

    .line 413
    .line 414
    const-wide/32 v50, 0x800000

    .line 415
    .line 416
    .line 417
    if-eqz v49, :cond_20

    .line 418
    .line 419
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 420
    .line 421
    .line 422
    move-result v52

    .line 423
    if-eqz v49, :cond_21

    .line 424
    .line 425
    if-eqz v52, :cond_1f

    .line 426
    .line 427
    or-long v16, v16, v50

    .line 428
    .line 429
    goto :goto_1b

    .line 430
    :cond_1f
    const-wide/32 v53, 0x400000

    .line 431
    .line 432
    .line 433
    or-long v16, v16, v53

    .line 434
    .line 435
    goto :goto_1b

    .line 436
    :cond_20
    move/from16 v52, v26

    .line 437
    .line 438
    :cond_21
    :goto_1b
    and-long v53, v16, v43

    .line 439
    .line 440
    cmp-long v49, v53, v24

    .line 441
    .line 442
    if-eqz v49, :cond_23

    .line 443
    .line 444
    if-eqz v22, :cond_22

    .line 445
    .line 446
    const-string v22, ""

    .line 447
    .line 448
    goto :goto_1c

    .line 449
    :cond_22
    move-object/from16 v22, v38

    .line 450
    .line 451
    :goto_1c
    invoke-static/range {v22 .. v22}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 452
    .line 453
    .line 454
    move-result-object v22

    .line 455
    move-object/from16 v38, v3

    .line 456
    .line 457
    move-object/from16 v3, v22

    .line 458
    .line 459
    goto :goto_1d

    .line 460
    :cond_23
    move-object/from16 v38, v3

    .line 461
    .line 462
    const/4 v3, 0x0

    .line 463
    :goto_1d
    and-long v49, v16, v50

    .line 464
    .line 465
    cmp-long v22, v49, v24

    .line 466
    .line 467
    if-eqz v22, :cond_24

    .line 468
    .line 469
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 470
    .line 471
    .line 472
    move-result v22

    .line 473
    goto :goto_1e

    .line 474
    :cond_24
    move/from16 v22, v26

    .line 475
    .line 476
    :goto_1e
    and-long v49, v16, v28

    .line 477
    .line 478
    cmp-long v49, v49, v24

    .line 479
    .line 480
    if-eqz v49, :cond_26

    .line 481
    .line 482
    if-eqz v32, :cond_25

    .line 483
    .line 484
    const-string v21, ""

    .line 485
    .line 486
    :cond_25
    invoke-static/range {v21 .. v21}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 487
    .line 488
    .line 489
    move-result-object v21

    .line 490
    move/from16 v32, v6

    .line 491
    .line 492
    move-object/from16 v6, v21

    .line 493
    .line 494
    goto :goto_1f

    .line 495
    :cond_26
    move/from16 v32, v6

    .line 496
    .line 497
    const/4 v6, 0x0

    .line 498
    :goto_1f
    and-long v49, v16, v33

    .line 499
    .line 500
    cmp-long v21, v49, v24

    .line 501
    .line 502
    if-eqz v21, :cond_28

    .line 503
    .line 504
    if-eqz v35, :cond_27

    .line 505
    .line 506
    goto :goto_20

    .line 507
    :cond_27
    const/16 v23, 0x0

    .line 508
    .line 509
    :goto_20
    move/from16 v35, v7

    .line 510
    .line 511
    move-object/from16 v7, v23

    .line 512
    .line 513
    goto :goto_21

    .line 514
    :cond_28
    move/from16 v35, v7

    .line 515
    .line 516
    const/4 v7, 0x0

    .line 517
    :goto_21
    and-long v49, v16, v47

    .line 518
    .line 519
    cmp-long v21, v49, v24

    .line 520
    .line 521
    if-eqz v21, :cond_2c

    .line 522
    .line 523
    if-eqz v52, :cond_29

    .line 524
    .line 525
    goto :goto_22

    .line 526
    :cond_29
    move/from16 v22, v26

    .line 527
    .line 528
    :goto_22
    if-eqz v21, :cond_2b

    .line 529
    .line 530
    if-eqz v22, :cond_2a

    .line 531
    .line 532
    const-wide v49, 0x8000000000L

    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    :goto_23
    or-long v16, v16, v49

    .line 538
    .line 539
    goto :goto_24

    .line 540
    :cond_2a
    const-wide v49, 0x4000000000L

    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    goto :goto_23

    .line 546
    :cond_2b
    :goto_24
    if-eqz v22, :cond_2c

    .line 547
    .line 548
    move/from16 v26, v30

    .line 549
    .line 550
    :cond_2c
    move-wide/from16 v49, v16

    .line 551
    .line 552
    move-object/from16 v16, v15

    .line 553
    .line 554
    move/from16 v15, v26

    .line 555
    .line 556
    and-long v21, v49, v47

    .line 557
    .line 558
    cmp-long v17, v21, v24

    .line 559
    .line 560
    move-object/from16 v26, v3

    .line 561
    .line 562
    if-eqz v17, :cond_2d

    .line 563
    .line 564
    iget-object v3, v1, Lq8/Me;->X:Lq8/x1;

    .line 565
    .line 566
    iget-object v3, v3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 567
    .line 568
    invoke-virtual {v3, v15}, Landroid/view/View;->setVisibility(I)V

    .line 569
    .line 570
    .line 571
    :cond_2d
    const-wide/32 v21, 0x20000

    .line 572
    .line 573
    .line 574
    and-long v21, v49, v21

    .line 575
    .line 576
    cmp-long v3, v21, v24

    .line 577
    .line 578
    if-eqz v3, :cond_2e

    .line 579
    .line 580
    iget-object v3, v1, Lq8/Me;->X:Lq8/x1;

    .line 581
    .line 582
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 583
    .line 584
    move-object/from16 v30, v7

    .line 585
    .line 586
    const v7, 0x7f0603f0

    .line 587
    .line 588
    .line 589
    invoke-static {v15, v7}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 590
    .line 591
    .line 592
    move-result v7

    .line 593
    invoke-virtual {v3, v7}, Lq8/x1;->o0(I)V

    .line 594
    .line 595
    .line 596
    iget-object v3, v1, Lq8/Me;->X:Lq8/x1;

    .line 597
    .line 598
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 599
    .line 600
    const v15, 0x7f06010f

    .line 601
    .line 602
    .line 603
    invoke-static {v7, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 604
    .line 605
    .line 606
    move-result v7

    .line 607
    invoke-virtual {v3, v7}, Lq8/x1;->q0(I)V

    .line 608
    .line 609
    .line 610
    iget-object v3, v1, Lq8/Me;->X:Lq8/x1;

    .line 611
    .line 612
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 613
    .line 614
    const v15, 0x7f060081

    .line 615
    .line 616
    .line 617
    invoke-static {v7, v15}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 618
    .line 619
    .line 620
    move-result v7

    .line 621
    invoke-virtual {v3, v7}, Lq8/x1;->s0(I)V

    .line 622
    .line 623
    .line 624
    goto :goto_25

    .line 625
    :cond_2e
    move-object/from16 v30, v7

    .line 626
    .line 627
    :goto_25
    const-wide/32 v21, 0x24000

    .line 628
    .line 629
    .line 630
    and-long v21, v49, v21

    .line 631
    .line 632
    cmp-long v3, v21, v24

    .line 633
    .line 634
    if-eqz v3, :cond_2f

    .line 635
    .line 636
    iget-object v3, v1, Lq8/Me;->X:Lq8/x1;

    .line 637
    .line 638
    invoke-virtual {v3, v2}, Lq8/x1;->p0(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    :cond_2f
    const-wide/32 v2, 0x20080

    .line 642
    .line 643
    .line 644
    and-long v2, v49, v2

    .line 645
    .line 646
    cmp-long v2, v2, v24

    .line 647
    .line 648
    if-eqz v2, :cond_30

    .line 649
    .line 650
    iget-object v2, v1, Lq8/Me;->X:Lq8/x1;

    .line 651
    .line 652
    invoke-virtual {v2, v11}, Lq8/x1;->r0(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    :cond_30
    and-long v2, v49, v19

    .line 656
    .line 657
    cmp-long v2, v2, v24

    .line 658
    .line 659
    if-eqz v2, :cond_31

    .line 660
    .line 661
    iget-object v2, v1, Lq8/Me;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 662
    .line 663
    invoke-virtual {v2, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 664
    .line 665
    .line 666
    iget-object v0, v1, Lq8/Me;->Z:Landroid/widget/FrameLayout;

    .line 667
    .line 668
    invoke-static {v0, v5}, Lq8/G0;->a(Landroid/view/View;Ljava/lang/String;)V

    .line 669
    .line 670
    .line 671
    :cond_31
    and-long v2, v49, v39

    .line 672
    .line 673
    cmp-long v0, v2, v24

    .line 674
    .line 675
    if-eqz v0, :cond_32

    .line 676
    .line 677
    iget-object v0, v1, Lq8/Me;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 678
    .line 679
    invoke-virtual {v0, v13}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 680
    .line 681
    .line 682
    iget-object v0, v1, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 683
    .line 684
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 685
    .line 686
    .line 687
    iget-object v0, v1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 688
    .line 689
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 690
    .line 691
    .line 692
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 693
    .line 694
    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setGravity(I)V

    .line 695
    .line 696
    .line 697
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 698
    .line 699
    const/16 v2, 0x11

    .line 700
    .line 701
    if-lt v0, v2, :cond_32

    .line 702
    .line 703
    iget-object v0, v1, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 704
    .line 705
    invoke-virtual {v0, v14}, Landroid/view/View;->setTextAlignment(I)V

    .line 706
    .line 707
    .line 708
    iget-object v0, v1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 709
    .line 710
    invoke-virtual {v0, v14}, Landroid/view/View;->setTextAlignment(I)V

    .line 711
    .line 712
    .line 713
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 714
    .line 715
    invoke-virtual {v0, v14}, Landroid/view/View;->setTextAlignment(I)V

    .line 716
    .line 717
    .line 718
    :cond_32
    const-wide/32 v2, 0x20020

    .line 719
    .line 720
    .line 721
    and-long v2, v49, v2

    .line 722
    .line 723
    cmp-long v0, v2, v24

    .line 724
    .line 725
    if-eqz v0, :cond_33

    .line 726
    .line 727
    iget-object v0, v1, Lq8/Me;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 728
    .line 729
    invoke-virtual {v0, v9}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 730
    .line 731
    .line 732
    :cond_33
    and-long v2, v49, v36

    .line 733
    .line 734
    cmp-long v0, v2, v24

    .line 735
    .line 736
    if-eqz v0, :cond_34

    .line 737
    .line 738
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 739
    .line 740
    move-object v13, v0

    .line 741
    check-cast v13, Lq8/w0;

    .line 742
    .line 743
    iget-object v14, v1, Lq8/Me;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 744
    .line 745
    move/from16 v22, v18

    .line 746
    .line 747
    const/16 v18, 0x0

    .line 748
    .line 749
    const/16 v19, 0x0

    .line 750
    .line 751
    move-object/from16 v15, v16

    .line 752
    .line 753
    const/16 v16, 0x0

    .line 754
    .line 755
    const/16 v17, 0x0

    .line 756
    .line 757
    const/16 v23, 0x0

    .line 758
    .line 759
    move-object/from16 v20, v31

    .line 760
    .line 761
    move-object/from16 v21, v42

    .line 762
    .line 763
    invoke-static/range {v13 .. v23}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 764
    .line 765
    .line 766
    :cond_34
    const-wide/32 v2, 0x20010

    .line 767
    .line 768
    .line 769
    and-long v2, v49, v2

    .line 770
    .line 771
    cmp-long v0, v2, v24

    .line 772
    .line 773
    if-eqz v0, :cond_35

    .line 774
    .line 775
    iget-object v0, v1, Lq8/Ne;->u0:Lq8/Rd;

    .line 776
    .line 777
    invoke-virtual {v0, v8}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 778
    .line 779
    .line 780
    :cond_35
    and-long v2, v49, v28

    .line 781
    .line 782
    cmp-long v0, v2, v24

    .line 783
    .line 784
    if-eqz v0, :cond_36

    .line 785
    .line 786
    iget-object v0, v1, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 787
    .line 788
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 789
    .line 790
    .line 791
    iget-object v0, v1, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 792
    .line 793
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 794
    .line 795
    .line 796
    :cond_36
    and-long v2, v49, v33

    .line 797
    .line 798
    cmp-long v0, v2, v24

    .line 799
    .line 800
    if-eqz v0, :cond_37

    .line 801
    .line 802
    iget-object v0, v1, Lq8/Me;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 803
    .line 804
    move-object/from16 v2, v30

    .line 805
    .line 806
    invoke-static {v0, v2, v12}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 807
    .line 808
    .line 809
    iget-object v0, v1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 810
    .line 811
    invoke-static {v0, v2, v12}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 812
    .line 813
    .line 814
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 815
    .line 816
    invoke-static {v0, v2, v12}, Lq8/T1;->o(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 817
    .line 818
    .line 819
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 820
    .line 821
    const/4 v3, 0x0

    .line 822
    invoke-static {v0, v2, v12, v3}, Lq8/T1;->p(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 823
    .line 824
    .line 825
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 826
    .line 827
    invoke-static {v0, v2}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 828
    .line 829
    .line 830
    :cond_37
    and-long v2, v49, v43

    .line 831
    .line 832
    cmp-long v0, v2, v24

    .line 833
    .line 834
    if-eqz v0, :cond_38

    .line 835
    .line 836
    iget-object v0, v1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 837
    .line 838
    move-object/from16 v2, v26

    .line 839
    .line 840
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 841
    .line 842
    .line 843
    iget-object v0, v1, Lq8/Me;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 844
    .line 845
    move/from16 v2, v35

    .line 846
    .line 847
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 848
    .line 849
    .line 850
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 851
    .line 852
    move/from16 v2, v32

    .line 853
    .line 854
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 855
    .line 856
    .line 857
    :cond_38
    const-wide/32 v2, 0x28000

    .line 858
    .line 859
    .line 860
    and-long v2, v49, v2

    .line 861
    .line 862
    cmp-long v0, v2, v24

    .line 863
    .line 864
    if-eqz v0, :cond_39

    .line 865
    .line 866
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 867
    .line 868
    move-object/from16 v2, v38

    .line 869
    .line 870
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 871
    .line 872
    .line 873
    goto :goto_26

    .line 874
    :cond_39
    move-object/from16 v2, v38

    .line 875
    .line 876
    :goto_26
    const-wide/32 v3, 0x2800c

    .line 877
    .line 878
    .line 879
    and-long v3, v49, v3

    .line 880
    .line 881
    cmp-long v0, v3, v24

    .line 882
    .line 883
    if-eqz v0, :cond_3a

    .line 884
    .line 885
    iget-object v0, v1, Lq8/Me;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 886
    .line 887
    move/from16 v3, v45

    .line 888
    .line 889
    move/from16 v4, v46

    .line 890
    .line 891
    invoke-static {v0, v4, v3, v2}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 892
    .line 893
    .line 894
    :cond_3a
    iget-object v0, v1, Lq8/Me;->X:Lq8/x1;

    .line 895
    .line 896
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 897
    .line 898
    .line 899
    iget-object v0, v1, Lq8/Ne;->u0:Lq8/Rd;

    .line 900
    .line 901
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 902
    .line 903
    .line 904
    return-void

    .line 905
    :catchall_0
    move-exception v0

    .line 906
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 907
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Ne;->v0:J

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
    iget-object v0, p0, Lq8/Me;->X:Lq8/x1;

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
    iget-object p0, p0, Lq8/Ne;->u0:Lq8/Rd;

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
    iput-wide v0, p0, Lq8/Ne;->v0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/Me;->X:Lq8/x1;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/Ne;->u0:Lq8/Rd;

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

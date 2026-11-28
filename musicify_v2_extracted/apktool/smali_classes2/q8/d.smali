.class public final Lq8/d;
.super Lq8/c;
.source "MusicApp"


# static fields
.field public static final l0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final i0:Lq8/Wa;

.field public final j0:Landroid/widget/Space;

.field public k0:J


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
    sput-object v0, Lq8/d;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "paragraph_a2_body"

    .line 10
    .line 11
    const-string v2, "paragraph_a2_description"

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
    const v3, 0x7f0d04a1

    .line 24
    .line 25
    .line 26
    const v4, 0x7f0d04a3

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
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/d;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x3

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Lq8/Ra;

    .line 13
    .line 14
    const/4 v3, 0x1

    .line 15
    aget-object v3, v0, v3

    .line 16
    .line 17
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    invoke-direct {p0, p1, p2, v1, v3}, Lq8/c;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/Ra;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 20
    .line 21
    .line 22
    const-wide/16 v3, -0x1

    .line 23
    .line 24
    iput-wide v3, p0, Lq8/d;->k0:J

    .line 25
    .line 26
    iget-object p1, p0, Lq8/c;->X:Lq8/Ra;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 31
    .line 32
    :cond_0
    const/4 p1, 0x0

    .line 33
    aget-object p1, v0, p1

    .line 34
    .line 35
    check-cast p1, Landroid/widget/LinearLayout;

    .line 36
    .line 37
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x4

    .line 41
    aget-object p1, v0, p1

    .line 42
    .line 43
    check-cast p1, Lq8/Wa;

    .line 44
    .line 45
    iput-object p1, p0, Lq8/d;->i0:Lq8/Wa;

    .line 46
    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 50
    .line 51
    :cond_1
    const/4 p1, 0x2

    .line 52
    aget-object p1, v0, p1

    .line 53
    .line 54
    check-cast p1, Landroid/widget/Space;

    .line 55
    .line 56
    iput-object p1, p0, Lq8/d;->j0:Landroid/widget/Space;

    .line 57
    .line 58
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lq8/c;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 62
    .line 63
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    const p1, 0x7f0a02dc

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lq8/d;->x()V

    .line 73
    .line 74
    .line 75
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
    check-cast p3, Lq8/Ra;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0xaa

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
    iput-boolean p1, p0, Lq8/c;->b0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0x86

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/c;->h0:Landroid/view/View$OnClickListener;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0xe5

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/c;->d0:Ljava/lang/Boolean;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0xdd

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Boolean;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/c;->g0:Ljava/lang/Boolean;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x10

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0xb3

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/c;->c0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x20

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/d;->k0:J

    .line 129
    .line 130
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 131
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 135
    .line 136
    .line 137
    return v0

    .line 138
    :catchall_4
    move-exception p1

    .line 139
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 140
    throw p1

    .line 141
    :cond_4
    const/16 v1, 0x2f

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/String;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/c;->e0:Ljava/lang/String;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x40

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/d;->k0:J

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
    const/16 v1, 0x98

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Ljava/lang/String;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/c;->f0:Ljava/lang/String;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x80

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/d;->k0:J

    .line 183
    .line 184
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 185
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 189
    .line 190
    .line 191
    return v0

    .line 192
    :catchall_6
    move-exception p1

    .line 193
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 194
    throw p1

    .line 195
    :cond_6
    const/16 v1, 0x1b9

    .line 196
    .line 197
    if-ne v1, p1, :cond_7

    .line 198
    .line 199
    check-cast p2, Ljava/lang/String;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/c;->Z:Ljava/lang/String;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x100

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/d;->k0:J

    .line 210
    .line 211
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 212
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 216
    .line 217
    .line 218
    return v0

    .line 219
    :catchall_7
    move-exception p1

    .line 220
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 221
    throw p1

    .line 222
    :cond_7
    const/16 v1, 0x6c

    .line 223
    .line 224
    if-ne v1, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Ljava/lang/String;

    .line 227
    .line 228
    iput-object p2, p0, Lq8/c;->a0:Ljava/lang/String;

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_10
    iget-wide p1, p0, Lq8/d;->k0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x200

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/d;->k0:J

    .line 237
    .line 238
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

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
    :catchall_8
    move-exception p1

    .line 247
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 248
    throw p1

    .line 249
    :cond_8
    const/4 p0, 0x0

    .line 250
    return p0
.end method

.method public final l()V
    .locals 25

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/d;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/d;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/c;->b0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/c;->h0:Landroid/view/View$OnClickListener;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/c;->d0:Ljava/lang/Boolean;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/c;->g0:Ljava/lang/Boolean;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/c;->c0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/c;->e0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/c;->f0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/c;->Z:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/c;->a0:Ljava/lang/String;

    .line 28
    .line 29
    const-wide/16 v14, 0x420

    .line 30
    .line 31
    and-long v16, v2, v14

    .line 32
    .line 33
    cmp-long v16, v16, v4

    .line 34
    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    if-eqz v16, :cond_4

    .line 38
    .line 39
    if-eqz v9, :cond_0

    .line 40
    .line 41
    const/16 v18, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move/from16 v18, v17

    .line 45
    .line 46
    :goto_0
    if-eqz v16, :cond_2

    .line 47
    .line 48
    if-eqz v18, :cond_1

    .line 49
    .line 50
    const-wide/16 v19, 0x1000

    .line 51
    .line 52
    :goto_1
    or-long v2, v2, v19

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_1
    const-wide/16 v19, 0x800

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    :goto_2
    if-eqz v18, :cond_3

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const/16 v17, 0x8

    .line 62
    .line 63
    :cond_4
    :goto_3
    move-wide/from16 v23, v4

    .line 64
    .line 65
    move/from16 v4, v17

    .line 66
    .line 67
    move-wide/from16 v16, v23

    .line 68
    .line 69
    const-wide/16 v18, 0x440

    .line 70
    .line 71
    and-long v18, v2, v18

    .line 72
    .line 73
    cmp-long v5, v18, v16

    .line 74
    .line 75
    const-wide/16 v18, 0x480

    .line 76
    .line 77
    and-long v18, v2, v18

    .line 78
    .line 79
    cmp-long v18, v18, v16

    .line 80
    .line 81
    const-wide/16 v19, 0x500

    .line 82
    .line 83
    and-long v19, v2, v19

    .line 84
    .line 85
    cmp-long v19, v19, v16

    .line 86
    .line 87
    const-wide/16 v20, 0x600

    .line 88
    .line 89
    and-long v20, v2, v20

    .line 90
    .line 91
    cmp-long v20, v20, v16

    .line 92
    .line 93
    const-wide/16 v21, 0x404

    .line 94
    .line 95
    and-long v21, v2, v21

    .line 96
    .line 97
    cmp-long v21, v21, v16

    .line 98
    .line 99
    if-eqz v21, :cond_5

    .line 100
    .line 101
    move-wide/from16 v21, v14

    .line 102
    .line 103
    iget-object v14, v1, Lq8/c;->X:Lq8/Ra;

    .line 104
    .line 105
    invoke-virtual {v14, v6}, Lq8/Ra;->o0(Landroid/view/View$OnClickListener;)V

    .line 106
    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    move-wide/from16 v21, v14

    .line 110
    .line 111
    :goto_4
    const-wide/16 v14, 0x402

    .line 112
    .line 113
    and-long/2addr v14, v2

    .line 114
    cmp-long v6, v14, v16

    .line 115
    .line 116
    if-eqz v6, :cond_6

    .line 117
    .line 118
    iget-object v6, v1, Lq8/c;->X:Lq8/Ra;

    .line 119
    .line 120
    invoke-virtual {v6, v0}, Lq8/Ra;->p0(Z)V

    .line 121
    .line 122
    .line 123
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 124
    .line 125
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    :cond_6
    const-wide/16 v14, 0x410

    .line 129
    .line 130
    and-long/2addr v14, v2

    .line 131
    cmp-long v0, v14, v16

    .line 132
    .line 133
    if-eqz v0, :cond_7

    .line 134
    .line 135
    iget-object v0, v1, Lq8/c;->X:Lq8/Ra;

    .line 136
    .line 137
    invoke-virtual {v0, v8}, Lq8/Ra;->q0(Ljava/lang/Boolean;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    if-eqz v20, :cond_8

    .line 141
    .line 142
    iget-object v0, v1, Lq8/c;->X:Lq8/Ra;

    .line 143
    .line 144
    invoke-virtual {v0, v13}, Lq8/Ra;->setText(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    :cond_8
    const-wide/16 v13, 0x408

    .line 148
    .line 149
    and-long/2addr v13, v2

    .line 150
    cmp-long v0, v13, v16

    .line 151
    .line 152
    if-eqz v0, :cond_9

    .line 153
    .line 154
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 155
    .line 156
    invoke-virtual {v0, v7}, Lq8/Wa;->r0(Ljava/lang/Boolean;)V

    .line 157
    .line 158
    .line 159
    :cond_9
    if-eqz v5, :cond_a

    .line 160
    .line 161
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 162
    .line 163
    invoke-virtual {v0, v10}, Lq8/Wa;->o0(Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    :cond_a
    if-eqz v18, :cond_b

    .line 167
    .line 168
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 169
    .line 170
    invoke-virtual {v0, v11}, Lq8/Wa;->p0(Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    :cond_b
    and-long v2, v2, v21

    .line 174
    .line 175
    cmp-long v0, v2, v16

    .line 176
    .line 177
    if-eqz v0, :cond_c

    .line 178
    .line 179
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 180
    .line 181
    invoke-virtual {v0, v9}, Lq8/Wa;->q0(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    iget-object v0, v1, Lq8/d;->j0:Landroid/widget/Space;

    .line 185
    .line 186
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 187
    .line 188
    .line 189
    :cond_c
    if-eqz v19, :cond_d

    .line 190
    .line 191
    iget-object v0, v1, Lq8/c;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 192
    .line 193
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 194
    .line 195
    .line 196
    :cond_d
    iget-object v0, v1, Lq8/c;->X:Lq8/Ra;

    .line 197
    .line 198
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 199
    .line 200
    .line 201
    iget-object v0, v1, Lq8/d;->i0:Lq8/Wa;

    .line 202
    .line 203
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :catchall_0
    move-exception v0

    .line 208
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/d;->k0:J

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
    iget-object v0, p0, Lq8/c;->X:Lq8/Ra;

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
    iget-object p0, p0, Lq8/d;->i0:Lq8/Wa;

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/d;->k0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/c;->X:Lq8/Ra;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/d;->i0:Lq8/Wa;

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

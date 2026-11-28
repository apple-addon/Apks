.class public final Lq8/m1;
.super Lq8/l1;
.source "MusicApp"

# interfaces
.implements LU8/a$a;


# instance fields
.field public final f0:Lcom/apple/android/music/common/views/CustomCheckBox;

.field public final g0:LU8/a;

.field public h0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 8
    .line 9
    .line 10
    const-wide/16 v3, -0x1

    .line 11
    .line 12
    iput-wide v3, p0, Lq8/m1;->h0:J

    .line 13
    .line 14
    const-class p1, Lq8/w0;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    aget-object p1, v2, p1

    .line 21
    .line 22
    check-cast p1, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 23
    .line 24
    iput-object p1, p0, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const p1, 0x7f0a02dc

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    new-instance p1, LU8/a;

    .line 36
    .line 37
    invoke-direct {p1, p0, v0}, LU8/a;-><init>(LU8/a$a;I)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lq8/m1;->g0:LU8/a;

    .line 41
    .line 42
    invoke-virtual {p0}, Lq8/m1;->x()V

    .line 43
    .line 44
    .line 45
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
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/m1;->h0:J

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

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lq8/l1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget-object v0, p0, Lq8/l1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iget p0, p0, Lq8/l1;->b0:I

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2, p3, v0, p0}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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
    iput-boolean p1, p0, Lq8/l1;->Z:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/m1;->h0:J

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
    iput-boolean p1, p0, Lq8/l1;->a0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/m1;->h0:J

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
    const/4 v1, 0x0

    .line 65
    const/16 v2, 0x4b

    .line 66
    .line 67
    if-ne v2, p1, :cond_2

    .line 68
    .line 69
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 70
    .line 71
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Lq8/l1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x1

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x4c

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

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
    iput p1, p0, Lq8/l1;->b0:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 109
    .line 110
    const-wide/16 v3, 0x8

    .line 111
    .line 112
    or-long/2addr p1, v3

    .line 113
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x4d

    .line 127
    .line 128
    if-ne v2, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Ljava/lang/Integer;

    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    iput p1, p0, Lq8/l1;->d0:I

    .line 137
    .line 138
    monitor-enter p0

    .line 139
    :try_start_8
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 140
    .line 141
    const-wide/16 v3, 0x10

    .line 142
    .line 143
    or-long/2addr p1, v3

    .line 144
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 145
    .line 146
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 147
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x5f

    .line 158
    .line 159
    if-ne v2, p1, :cond_5

    .line 160
    .line 161
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 162
    .line 163
    iput-object p2, p0, Lq8/l1;->Y:Lcom/apple/android/music/common/R0;

    .line 164
    .line 165
    monitor-enter p0

    .line 166
    :try_start_a
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 167
    .line 168
    const-wide/16 v3, 0x20

    .line 169
    .line 170
    or-long/2addr p1, v3

    .line 171
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 172
    .line 173
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 174
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 178
    .line 179
    .line 180
    return v0

    .line 181
    :catchall_5
    move-exception p1

    .line 182
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 183
    throw p1

    .line 184
    :cond_5
    const/16 v2, 0xe9

    .line 185
    .line 186
    if-ne v2, p1, :cond_6

    .line 187
    .line 188
    check-cast p2, Ljava/lang/Boolean;

    .line 189
    .line 190
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    iput-boolean p1, p0, Lq8/l1;->c0:Z

    .line 195
    .line 196
    monitor-enter p0

    .line 197
    :try_start_c
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 198
    .line 199
    const-wide/16 v3, 0x40

    .line 200
    .line 201
    or-long/2addr p1, v3

    .line 202
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 203
    .line 204
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 205
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 209
    .line 210
    .line 211
    return v0

    .line 212
    :catchall_6
    move-exception p1

    .line 213
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 214
    throw p1

    .line 215
    :cond_6
    const/16 v2, 0xce

    .line 216
    .line 217
    if-ne v2, p1, :cond_7

    .line 218
    .line 219
    check-cast p2, Ljava/lang/Boolean;

    .line 220
    .line 221
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 222
    .line 223
    .line 224
    move-result p1

    .line 225
    iput-boolean p1, p0, Lq8/l1;->e0:Z

    .line 226
    .line 227
    monitor-enter p0

    .line 228
    :try_start_e
    iget-wide p1, p0, Lq8/m1;->h0:J

    .line 229
    .line 230
    const-wide/16 v3, 0x80

    .line 231
    .line 232
    or-long/2addr p1, v3

    .line 233
    iput-wide p1, p0, Lq8/m1;->h0:J

    .line 234
    .line 235
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 236
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 240
    .line 241
    .line 242
    return v0

    .line 243
    :catchall_7
    move-exception p1

    .line 244
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 245
    throw p1

    .line 246
    :cond_7
    return v1
.end method

.method public final l()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/m1;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/m1;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/l1;->Z:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/l1;->a0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/l1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget v8, v1, Lq8/l1;->d0:I

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/l1;->c0:Z

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/l1;->e0:Z

    .line 22
    .line 23
    const-wide/16 v11, 0x107

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    if-eqz v13, :cond_1

    .line 30
    .line 31
    if-eqz v13, :cond_1

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const-wide/16 v13, 0x1000

    .line 36
    .line 37
    :goto_0
    or-long/2addr v2, v13

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const-wide/16 v13, 0x800

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    :goto_1
    and-long v13, v2, v11

    .line 43
    .line 44
    cmp-long v13, v13, v4

    .line 45
    .line 46
    const-wide/16 v14, 0x400

    .line 47
    .line 48
    const/16 v16, 0x0

    .line 49
    .line 50
    if-eqz v13, :cond_4

    .line 51
    .line 52
    if-eqz v0, :cond_2

    .line 53
    .line 54
    const/4 v6, 0x1

    .line 55
    :cond_2
    if-eqz v13, :cond_5

    .line 56
    .line 57
    if-eqz v6, :cond_3

    .line 58
    .line 59
    or-long/2addr v2, v14

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const-wide/16 v17, 0x200

    .line 62
    .line 63
    or-long v2, v2, v17

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_4
    move/from16 v6, v16

    .line 67
    .line 68
    :cond_5
    :goto_2
    and-long v13, v2, v14

    .line 69
    .line 70
    cmp-long v0, v13, v4

    .line 71
    .line 72
    const/4 v13, 0x0

    .line 73
    if-eqz v0, :cond_7

    .line 74
    .line 75
    if-eqz v7, :cond_6

    .line 76
    .line 77
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result v16

    .line 81
    :cond_6
    move/from16 v0, v16

    .line 82
    .line 83
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 84
    .line 85
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 86
    .line 87
    .line 88
    move-result-object v7

    .line 89
    invoke-static {v7, v0}, Lcom/apple/android/music/utils/L0;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    goto :goto_3

    .line 94
    :cond_7
    move-object v0, v13

    .line 95
    :goto_3
    and-long/2addr v11, v2

    .line 96
    cmp-long v7, v11, v4

    .line 97
    .line 98
    if-eqz v7, :cond_9

    .line 99
    .line 100
    if-eqz v6, :cond_8

    .line 101
    .line 102
    :goto_4
    move-object v13, v0

    .line 103
    goto :goto_5

    .line 104
    :cond_8
    iget-object v0, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    const v6, 0x7f140910

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_4

    .line 118
    :cond_9
    :goto_5
    const-wide/16 v11, 0x140

    .line 119
    .line 120
    and-long/2addr v11, v2

    .line 121
    cmp-long v0, v11, v4

    .line 122
    .line 123
    if-eqz v0, :cond_a

    .line 124
    .line 125
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 126
    .line 127
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v6, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 132
    .line 133
    invoke-virtual {v0, v6, v9}, Lq8/W2;->D(Landroid/widget/CheckBox;Z)V

    .line 134
    .line 135
    .line 136
    :cond_a
    if-eqz v7, :cond_b

    .line 137
    .line 138
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 139
    .line 140
    const/4 v6, 0x4

    .line 141
    if-lt v0, v6, :cond_b

    .line 142
    .line 143
    iget-object v0, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 144
    .line 145
    invoke-virtual {v0, v13}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    :cond_b
    const-wide/16 v6, 0x180

    .line 149
    .line 150
    and-long/2addr v6, v2

    .line 151
    cmp-long v0, v6, v4

    .line 152
    .line 153
    if-eqz v0, :cond_c

    .line 154
    .line 155
    iget-object v0, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 156
    .line 157
    invoke-virtual {v0, v10}, Landroid/view/View;->setEnabled(Z)V

    .line 158
    .line 159
    .line 160
    :cond_c
    const-wide/16 v6, 0x110

    .line 161
    .line 162
    and-long/2addr v6, v2

    .line 163
    cmp-long v0, v6, v4

    .line 164
    .line 165
    if-eqz v0, :cond_d

    .line 166
    .line 167
    iget-object v0, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 168
    .line 169
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 170
    .line 171
    .line 172
    :cond_d
    const-wide/16 v6, 0x100

    .line 173
    .line 174
    and-long/2addr v2, v6

    .line 175
    cmp-long v0, v2, v4

    .line 176
    .line 177
    if-eqz v0, :cond_e

    .line 178
    .line 179
    iget-object v0, v1, Lq8/m1;->f0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 180
    .line 181
    iget-object v1, v1, Lq8/m1;->g0:LU8/a;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 184
    .line 185
    .line 186
    :cond_e
    return-void

    .line 187
    :catchall_0
    move-exception v0

    .line 188
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 189
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/m1;->h0:J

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
    iput-wide v0, p0, Lq8/m1;->h0:J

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

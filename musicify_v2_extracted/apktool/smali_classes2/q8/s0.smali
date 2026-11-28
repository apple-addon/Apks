.class public final Lq8/s0;
.super Lq8/r0;
.source "MusicApp"


# static fields
.field public static final k0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public j0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/s0;->k0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "epoxy_layout_collection_page_footer"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x3

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0219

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
    check-cast p3, Lq8/H3;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x10c

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/util/List;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/r0;->i0:Ljava/util/List;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0xd8

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    iput-boolean p1, p0, Lq8/r0;->b0:Z

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x60

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/r0;->g0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x1a

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/r0;->d0:Ljava/lang/Integer;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x10

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x77

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/r0;->e0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x20

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0xd3

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/Boolean;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/r0;->c0:Ljava/lang/Boolean;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x40

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x166

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Ljava/lang/String;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/r0;->f0:Ljava/lang/String;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x80

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/16 v1, 0x134

    .line 196
    .line 197
    if-ne v1, p1, :cond_7

    .line 198
    .line 199
    check-cast p2, Ljava/lang/Integer;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/r0;->h0:Ljava/lang/Integer;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/s0;->j0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x100

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/s0;->j0:J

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
    const/4 p0, 0x0

    .line 223
    return p0
.end method

.method public final l()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-wide v2, v1, Lq8/s0;->j0:J

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    iput-wide v4, v1, Lq8/s0;->j0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    iget-object v6, v1, Lq8/r0;->i0:Ljava/util/List;

    .line 13
    .line 14
    iget-boolean v7, v1, Lq8/r0;->b0:Z

    .line 15
    .line 16
    iget-object v8, v1, Lq8/r0;->g0:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v9, v1, Lq8/r0;->d0:Ljava/lang/Integer;

    .line 19
    .line 20
    iget-object v10, v1, Lq8/r0;->e0:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v11, v1, Lq8/r0;->c0:Ljava/lang/Boolean;

    .line 23
    .line 24
    iget-object v12, v1, Lq8/r0;->f0:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v13, v1, Lq8/r0;->h0:Ljava/lang/Integer;

    .line 27
    .line 28
    const-wide/16 v14, 0x300

    .line 29
    .line 30
    and-long v16, v2, v14

    .line 31
    .line 32
    cmp-long v16, v16, v4

    .line 33
    .line 34
    move-wide/from16 v17, v4

    .line 35
    .line 36
    const-wide/16 v19, 0x4000

    .line 37
    .line 38
    if-eqz v16, :cond_7

    .line 39
    .line 40
    invoke-static {v13}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 41
    .line 42
    .line 43
    move-result v21

    .line 44
    if-nez v13, :cond_0

    .line 45
    .line 46
    move/from16 v22, v0

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/16 v22, 0x0

    .line 50
    .line 51
    :goto_0
    if-eqz v16, :cond_2

    .line 52
    .line 53
    if-eqz v22, :cond_1

    .line 54
    .line 55
    const-wide/32 v23, 0x8000

    .line 56
    .line 57
    .line 58
    or-long v2, v2, v23

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_1
    or-long v2, v2, v19

    .line 62
    .line 63
    :cond_2
    :goto_1
    if-lez v21, :cond_3

    .line 64
    .line 65
    move/from16 v16, v0

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    const/16 v16, 0x0

    .line 69
    .line 70
    :goto_2
    and-long v23, v2, v14

    .line 71
    .line 72
    cmp-long v23, v23, v17

    .line 73
    .line 74
    if-eqz v23, :cond_5

    .line 75
    .line 76
    if-eqz v16, :cond_4

    .line 77
    .line 78
    const-wide/16 v23, 0x800

    .line 79
    .line 80
    :goto_3
    or-long v2, v2, v23

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_4
    const-wide/16 v23, 0x400

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_5
    :goto_4
    if-eqz v16, :cond_6

    .line 87
    .line 88
    const/16 v16, 0x0

    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_6
    const/16 v16, 0x8

    .line 92
    .line 93
    :goto_5
    move-wide/from16 v25, v14

    .line 94
    .line 95
    move/from16 v14, v16

    .line 96
    .line 97
    move/from16 v15, v21

    .line 98
    .line 99
    move/from16 v16, v22

    .line 100
    .line 101
    move-wide/from16 v21, v25

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_7
    move-wide/from16 v21, v14

    .line 105
    .line 106
    const/4 v14, 0x0

    .line 107
    const/4 v15, 0x0

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    :goto_6
    and-long v19, v2, v19

    .line 111
    .line 112
    cmp-long v19, v19, v17

    .line 113
    .line 114
    if-eqz v19, :cond_8

    .line 115
    .line 116
    if-nez v15, :cond_8

    .line 117
    .line 118
    move v15, v0

    .line 119
    goto :goto_7

    .line 120
    :cond_8
    const/4 v15, 0x0

    .line 121
    :goto_7
    and-long v19, v2, v21

    .line 122
    .line 123
    cmp-long v19, v19, v17

    .line 124
    .line 125
    const-wide/16 v23, 0x1000

    .line 126
    .line 127
    if-eqz v19, :cond_b

    .line 128
    .line 129
    if-eqz v16, :cond_9

    .line 130
    .line 131
    move v15, v0

    .line 132
    :cond_9
    if-eqz v19, :cond_c

    .line 133
    .line 134
    if-eqz v15, :cond_a

    .line 135
    .line 136
    const-wide/16 v19, 0x2000

    .line 137
    .line 138
    or-long v2, v2, v19

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_a
    or-long v2, v2, v23

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_b
    const/4 v15, 0x0

    .line 145
    :cond_c
    :goto_8
    and-long v19, v2, v23

    .line 146
    .line 147
    cmp-long v16, v19, v17

    .line 148
    .line 149
    const/16 v19, 0x0

    .line 150
    .line 151
    if-eqz v16, :cond_d

    .line 152
    .line 153
    iget-object v4, v1, Lq8/r0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 154
    .line 155
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    const v5, 0x7f120024

    .line 160
    .line 161
    .line 162
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    invoke-virtual {v4, v5, v13}, Landroid/content/res/Resources;->getQuantityString(II)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    goto :goto_9

    .line 171
    :cond_d
    move-object/from16 v4, v19

    .line 172
    .line 173
    :goto_9
    and-long v21, v2, v21

    .line 174
    .line 175
    cmp-long v5, v21, v17

    .line 176
    .line 177
    if-eqz v5, :cond_e

    .line 178
    .line 179
    if-eqz v15, :cond_f

    .line 180
    .line 181
    :cond_e
    move-object/from16 v4, v19

    .line 182
    .line 183
    :cond_f
    if-eqz v5, :cond_10

    .line 184
    .line 185
    iget-object v5, v1, Lq8/r0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 186
    .line 187
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 188
    .line 189
    .line 190
    iget-object v4, v1, Lq8/r0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 191
    .line 192
    invoke-virtual {v4, v14}, Landroid/view/View;->setVisibility(I)V

    .line 193
    .line 194
    .line 195
    iget-object v4, v1, Lq8/r0;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 196
    .line 197
    invoke-virtual {v4, v14}, Landroid/view/View;->setVisibility(I)V

    .line 198
    .line 199
    .line 200
    :cond_10
    const-wide/16 v4, 0x250

    .line 201
    .line 202
    and-long/2addr v4, v2

    .line 203
    cmp-long v4, v4, v17

    .line 204
    .line 205
    if-eqz v4, :cond_12

    .line 206
    .line 207
    iget-object v4, v1, Lq8/r0;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 208
    .line 209
    invoke-static {v4, v11, v9}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 210
    .line 211
    .line 212
    iget-object v4, v1, Lq8/r0;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 213
    .line 214
    const-string v5, "constraintLayout"

    .line 215
    .line 216
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 220
    .line 221
    .line 222
    move-result v5

    .line 223
    const/4 v13, 0x0

    .line 224
    :goto_a
    if-ge v13, v5, :cond_12

    .line 225
    .line 226
    invoke-virtual {v4, v13}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 227
    .line 228
    .line 229
    move-result-object v14

    .line 230
    sget-object v15, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 231
    .line 232
    invoke-static {v14}, Landroidx/databinding/ViewDataBinding;->o(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 233
    .line 234
    .line 235
    move-result-object v14

    .line 236
    if-eqz v14, :cond_11

    .line 237
    .line 238
    const/16 v15, 0xd3

    .line 239
    .line 240
    invoke-virtual {v14, v15, v11}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 241
    .line 242
    .line 243
    const/16 v15, 0x1a

    .line 244
    .line 245
    invoke-virtual {v14, v15, v9}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    invoke-virtual {v14}, Landroidx/databinding/ViewDataBinding;->n()V

    .line 249
    .line 250
    .line 251
    :cond_11
    add-int/2addr v13, v0

    .line 252
    goto :goto_a

    .line 253
    :cond_12
    const-wide/16 v4, 0x204

    .line 254
    .line 255
    and-long/2addr v4, v2

    .line 256
    cmp-long v4, v4, v17

    .line 257
    .line 258
    if-eqz v4, :cond_13

    .line 259
    .line 260
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 261
    .line 262
    invoke-virtual {v4, v7}, Lq8/H3;->r0(Z)V

    .line 263
    .line 264
    .line 265
    :cond_13
    const-wide/16 v4, 0x240

    .line 266
    .line 267
    and-long/2addr v4, v2

    .line 268
    cmp-long v4, v4, v17

    .line 269
    .line 270
    if-eqz v4, :cond_14

    .line 271
    .line 272
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 273
    .line 274
    invoke-virtual {v4, v11}, Lq8/H3;->q0(Ljava/lang/Boolean;)V

    .line 275
    .line 276
    .line 277
    :cond_14
    const-wide/16 v4, 0x210

    .line 278
    .line 279
    and-long/2addr v4, v2

    .line 280
    cmp-long v4, v4, v17

    .line 281
    .line 282
    if-eqz v4, :cond_15

    .line 283
    .line 284
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 285
    .line 286
    invoke-virtual {v4, v9}, Lq8/H3;->o0(Ljava/lang/Integer;)V

    .line 287
    .line 288
    .line 289
    :cond_15
    const-wide/16 v4, 0x220

    .line 290
    .line 291
    and-long/2addr v4, v2

    .line 292
    cmp-long v4, v4, v17

    .line 293
    .line 294
    if-eqz v4, :cond_16

    .line 295
    .line 296
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 297
    .line 298
    invoke-virtual {v4, v10}, Lq8/H3;->p0(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    :cond_16
    const-wide/16 v4, 0x280

    .line 302
    .line 303
    and-long/2addr v4, v2

    .line 304
    cmp-long v4, v4, v17

    .line 305
    .line 306
    if-eqz v4, :cond_17

    .line 307
    .line 308
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 309
    .line 310
    invoke-virtual {v4, v12}, Lq8/H3;->s0(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    :cond_17
    const-wide/16 v4, 0x208

    .line 314
    .line 315
    and-long/2addr v4, v2

    .line 316
    cmp-long v4, v4, v17

    .line 317
    .line 318
    if-eqz v4, :cond_18

    .line 319
    .line 320
    iget-object v4, v1, Lq8/r0;->Z:Lq8/H3;

    .line 321
    .line 322
    invoke-virtual {v4, v8}, Lq8/H3;->setCopyright(Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    :cond_18
    const-wide/16 v4, 0x202

    .line 326
    .line 327
    and-long/2addr v2, v4

    .line 328
    cmp-long v2, v2, v17

    .line 329
    .line 330
    if-eqz v2, :cond_1d

    .line 331
    .line 332
    iget-object v2, v1, Lq8/r0;->a0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 333
    .line 334
    sget-object v3, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 335
    .line 336
    const-string v3, "constraintLayout"

    .line 337
    .line 338
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 339
    .line 340
    .line 341
    if-eqz v6, :cond_1c

    .line 342
    .line 343
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 344
    .line 345
    .line 346
    new-instance v3, Landroidx/constraintlayout/helper/widget/Flow;

    .line 347
    .line 348
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    invoke-direct {v3, v4}, Landroidx/constraintlayout/helper/widget/Flow;-><init>(Landroid/content/Context;)V

    .line 353
    .line 354
    .line 355
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    invoke-virtual {v3, v4}, Landroid/view/View;->setId(I)V

    .line 360
    .line 361
    .line 362
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/helper/widget/Flow;->setWrapMode(I)V

    .line 363
    .line 364
    .line 365
    const/4 v4, 0x2

    .line 366
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/helper/widget/Flow;->setHorizontalStyle(I)V

    .line 367
    .line 368
    .line 369
    const/4 v4, 0x0

    .line 370
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/helper/widget/Flow;->setHorizontalAlign(I)V

    .line 371
    .line 372
    .line 373
    const/4 v5, 0x0

    .line 374
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/helper/widget/Flow;->setHorizontalBias(F)V

    .line 375
    .line 376
    .line 377
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/helper/widget/Flow;->setOrientation(I)V

    .line 378
    .line 379
    .line 380
    new-instance v5, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 381
    .line 382
    invoke-direct {v5, v4}, Landroidx/constraintlayout/widget/ConstraintLayout$b;-><init>(I)V

    .line 383
    .line 384
    .line 385
    iput v4, v5, Landroidx/constraintlayout/widget/ConstraintLayout$b;->i:I

    .line 386
    .line 387
    iput v4, v5, Landroidx/constraintlayout/widget/ConstraintLayout$b;->l:I

    .line 388
    .line 389
    iput v4, v5, Landroidx/constraintlayout/widget/ConstraintLayout$b;->t:I

    .line 390
    .line 391
    iput v4, v5, Landroidx/constraintlayout/widget/ConstraintLayout$b;->v:I

    .line 392
    .line 393
    invoke-virtual {v3, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 397
    .line 398
    .line 399
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    new-array v5, v4, [I

    .line 404
    .line 405
    const/4 v7, 0x0

    .line 406
    :goto_b
    if-ge v7, v4, :cond_1b

    .line 407
    .line 408
    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v8

    .line 412
    check-cast v8, Landroid/view/View;

    .line 413
    .line 414
    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 415
    .line 416
    .line 417
    move-result-object v9

    .line 418
    instance-of v10, v9, Landroid/view/ViewManager;

    .line 419
    .line 420
    if-eqz v10, :cond_19

    .line 421
    .line 422
    check-cast v9, Landroid/view/ViewManager;

    .line 423
    .line 424
    goto :goto_c

    .line 425
    :cond_19
    move-object/from16 v9, v19

    .line 426
    .line 427
    :goto_c
    if-eqz v9, :cond_1a

    .line 428
    .line 429
    invoke-interface {v9, v8}, Landroid/view/ViewManager;->removeView(Landroid/view/View;)V

    .line 430
    .line 431
    .line 432
    :cond_1a
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 433
    .line 434
    .line 435
    move-result v9

    .line 436
    invoke-virtual {v8, v9}, Landroid/view/View;->setId(I)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v2, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 440
    .line 441
    .line 442
    sget-object v9, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 443
    .line 444
    invoke-virtual {v8}, Landroid/view/View;->getId()I

    .line 445
    .line 446
    .line 447
    move-result v8

    .line 448
    aput v8, v5, v7

    .line 449
    .line 450
    add-int/2addr v7, v0

    .line 451
    goto :goto_b

    .line 452
    :cond_1b
    invoke-virtual {v3, v5}, Landroidx/constraintlayout/widget/b;->setReferencedIds([I)V

    .line 453
    .line 454
    .line 455
    const/4 v4, 0x0

    .line 456
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 457
    .line 458
    .line 459
    goto :goto_d

    .line 460
    :cond_1c
    const/16 v0, 0x8

    .line 461
    .line 462
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 463
    .line 464
    .line 465
    :cond_1d
    :goto_d
    iget-object v0, v1, Lq8/r0;->Z:Lq8/H3;

    .line 466
    .line 467
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 468
    .line 469
    .line 470
    return-void

    .line 471
    :catchall_0
    move-exception v0

    .line 472
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 473
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/s0;->j0:J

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
    iget-object p0, p0, Lq8/r0;->Z:Lq8/H3;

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
    iput-wide v0, p0, Lq8/s0;->j0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/r0;->Z:Lq8/H3;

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

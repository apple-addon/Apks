.class public final Lq8/L3;
.super Lq8/J3;
.source "MusicApp"


# static fields
.field public static final H0:Landroidx/databinding/ViewDataBinding$f;

.field public static final I0:Landroid/util/SparseIntArray;


# instance fields
.field public G0:J


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x15

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/L3;->H0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "button_group_play_shuffle_buttons"

    .line 11
    .line 12
    const-string v2, "button_group_play_shuffle_action_buttons"

    .line 13
    .line 14
    const-string v3, "social_badges"

    .line 15
    .line 16
    filled-new-array {v3, v1, v2}, [Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const/16 v2, 0xe

    .line 21
    .line 22
    const/16 v3, 0xf

    .line 23
    .line 24
    const/16 v4, 0xc

    .line 25
    .line 26
    filled-new-array {v4, v2, v3}, [I

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const v3, 0x7f0d015f

    .line 31
    .line 32
    .line 33
    const v4, 0x7f0d015d

    .line 34
    .line 35
    .line 36
    const v5, 0x7f0d074f

    .line 37
    .line 38
    .line 39
    filled-new-array {v5, v3, v4}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const/4 v4, 0x0

    .line 44
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 45
    .line 46
    .line 47
    const-string v1, "product_header_audio_badges"

    .line 48
    .line 49
    filled-new-array {v1}, [Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const/16 v2, 0xd

    .line 54
    .line 55
    filled-new-array {v2}, [I

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    const v3, 0x7f0d04cb

    .line 60
    .line 61
    .line 62
    filled-new-array {v3}, [I

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    const/4 v4, 0x7

    .line 67
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 68
    .line 69
    .line 70
    new-instance v0, Landroid/util/SparseIntArray;

    .line 71
    .line 72
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 73
    .line 74
    .line 75
    sput-object v0, Lq8/L3;->I0:Landroid/util/SparseIntArray;

    .line 76
    .line 77
    const v1, 0x7f0a02c0

    .line 78
    .line 79
    .line 80
    const/16 v2, 0x10

    .line 81
    .line 82
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 83
    .line 84
    .line 85
    const v1, 0x7f0a02c2

    .line 86
    .line 87
    .line 88
    const/16 v2, 0x11

    .line 89
    .line 90
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 91
    .line 92
    .line 93
    const v1, 0x7f0a061e

    .line 94
    .line 95
    .line 96
    const/16 v2, 0x12

    .line 97
    .line 98
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 99
    .line 100
    .line 101
    const v1, 0x7f0a0add

    .line 102
    .line 103
    .line 104
    const/16 v2, 0x13

    .line 105
    .line 106
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 107
    .line 108
    .line 109
    const v1, 0x7f0a0162

    .line 110
    .line 111
    .line 112
    const/16 v2, 0x14

    .line 113
    .line 114
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 115
    .line 116
    .line 117
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_4

    .line 3
    .line 4
    if-eq p1, v0, :cond_3

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 17
    .line 18
    if-nez p2, :cond_5

    .line 19
    .line 20
    monitor-enter p0

    .line 21
    :try_start_0
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 22
    .line 23
    const-wide/16 v1, 0x10

    .line 24
    .line 25
    or-long/2addr p1, v1

    .line 26
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 27
    .line 28
    monitor-exit p0

    .line 29
    return v0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    throw p1

    .line 33
    :cond_1
    check-cast p3, Lq8/n1;

    .line 34
    .line 35
    if-nez p2, :cond_5

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_1
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 39
    .line 40
    const-wide/16 v1, 0x8

    .line 41
    .line 42
    or-long/2addr p1, v1

    .line 43
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 44
    .line 45
    monitor-exit p0

    .line 46
    return v0

    .line 47
    :catchall_1
    move-exception p1

    .line 48
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 49
    throw p1

    .line 50
    :cond_2
    check-cast p3, Lq8/t1;

    .line 51
    .line 52
    if-nez p2, :cond_5

    .line 53
    .line 54
    monitor-enter p0

    .line 55
    :try_start_2
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 56
    .line 57
    const-wide/16 v1, 0x4

    .line 58
    .line 59
    or-long/2addr p1, v1

    .line 60
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 61
    .line 62
    monitor-exit p0

    .line 63
    return v0

    .line 64
    :catchall_2
    move-exception p1

    .line 65
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 66
    throw p1

    .line 67
    :cond_3
    check-cast p3, Lq8/Rd;

    .line 68
    .line 69
    if-nez p2, :cond_5

    .line 70
    .line 71
    monitor-enter p0

    .line 72
    :try_start_3
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 73
    .line 74
    const-wide/16 v1, 0x2

    .line 75
    .line 76
    or-long/2addr p1, v1

    .line 77
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 78
    .line 79
    monitor-exit p0

    .line 80
    return v0

    .line 81
    :catchall_3
    move-exception p1

    .line 82
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 83
    throw p1

    .line 84
    :cond_4
    check-cast p3, Lq8/Db;

    .line 85
    .line 86
    if-nez p2, :cond_5

    .line 87
    .line 88
    monitor-enter p0

    .line 89
    :try_start_4
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 90
    .line 91
    const-wide/16 v1, 0x1

    .line 92
    .line 93
    or-long/2addr p1, v1

    .line 94
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 95
    .line 96
    monitor-exit p0

    .line 97
    return v0

    .line 98
    :catchall_4
    move-exception p1

    .line 99
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 100
    throw p1

    .line 101
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 102
    return p0
.end method

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/J3;->o0:Lq8/Rd;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/J3;->Z:Lq8/Db;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lq8/J3;->m0:Lq8/t1;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p0, Lq8/J3;->l0:Lq8/n1;

    .line 20
    .line 21
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xfc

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
    iput-boolean p1, p0, Lq8/J3;->z0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x20

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/L3;->G0:J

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
    const/16 v1, 0x1a

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/J3;->r0:Ljava/lang/Integer;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x40

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/L3;->G0:J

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
    const/16 v1, 0x131

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/J3;->x0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x80

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/L3;->G0:J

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
    const/4 v1, 0x7

    .line 88
    if-ne v1, p1, :cond_3

    .line 89
    .line 90
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 91
    .line 92
    iput-object p2, p0, Lq8/J3;->E0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 93
    .line 94
    monitor-enter p0

    .line 95
    :try_start_6
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 96
    .line 97
    const-wide/16 v2, 0x100

    .line 98
    .line 99
    or-long/2addr p1, v2

    .line 100
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 101
    .line 102
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 103
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 107
    .line 108
    .line 109
    return v0

    .line 110
    :catchall_3
    move-exception p1

    .line 111
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 112
    throw p1

    .line 113
    :cond_3
    const/16 v1, 0x1b9

    .line 114
    .line 115
    if-ne v1, p1, :cond_4

    .line 116
    .line 117
    check-cast p2, Ljava/lang/String;

    .line 118
    .line 119
    iput-object p2, p0, Lq8/J3;->u0:Ljava/lang/String;

    .line 120
    .line 121
    monitor-enter p0

    .line 122
    :try_start_8
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 123
    .line 124
    const-wide/16 v2, 0x200

    .line 125
    .line 126
    or-long/2addr p1, v2

    .line 127
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 128
    .line 129
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 130
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 134
    .line 135
    .line 136
    return v0

    .line 137
    :catchall_4
    move-exception p1

    .line 138
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 139
    throw p1

    .line 140
    :cond_4
    const/16 v1, 0xe0

    .line 141
    .line 142
    if-ne v1, p1, :cond_5

    .line 143
    .line 144
    check-cast p2, Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iput-boolean p1, p0, Lq8/J3;->C0:Z

    .line 151
    .line 152
    monitor-enter p0

    .line 153
    :try_start_a
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 154
    .line 155
    const-wide/16 v2, 0x400

    .line 156
    .line 157
    or-long/2addr p1, v2

    .line 158
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 159
    .line 160
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 161
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 165
    .line 166
    .line 167
    return v0

    .line 168
    :catchall_5
    move-exception p1

    .line 169
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 170
    throw p1

    .line 171
    :cond_5
    const/16 v1, 0x1cc

    .line 172
    .line 173
    if-ne v1, p1, :cond_6

    .line 174
    .line 175
    check-cast p2, Ljava/lang/String;

    .line 176
    .line 177
    iput-object p2, p0, Lq8/J3;->s0:Ljava/lang/String;

    .line 178
    .line 179
    monitor-enter p0

    .line 180
    :try_start_c
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 181
    .line 182
    const-wide/16 v2, 0x800

    .line 183
    .line 184
    or-long/2addr p1, v2

    .line 185
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 186
    .line 187
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 188
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 192
    .line 193
    .line 194
    return v0

    .line 195
    :catchall_6
    move-exception p1

    .line 196
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 197
    throw p1

    .line 198
    :cond_6
    const/16 v1, 0xcd

    .line 199
    .line 200
    if-ne v1, p1, :cond_7

    .line 201
    .line 202
    check-cast p2, Ljava/lang/Boolean;

    .line 203
    .line 204
    iput-object p2, p0, Lq8/J3;->y0:Ljava/lang/Boolean;

    .line 205
    .line 206
    monitor-enter p0

    .line 207
    :try_start_e
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 208
    .line 209
    const-wide/16 v2, 0x1000

    .line 210
    .line 211
    or-long/2addr p1, v2

    .line 212
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 213
    .line 214
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 215
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 219
    .line 220
    .line 221
    return v0

    .line 222
    :catchall_7
    move-exception p1

    .line 223
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 224
    throw p1

    .line 225
    :cond_7
    const/16 v1, 0x5e

    .line 226
    .line 227
    if-ne v1, p1, :cond_8

    .line 228
    .line 229
    check-cast p2, Ljava/lang/Integer;

    .line 230
    .line 231
    iput-object p2, p0, Lq8/J3;->F0:Ljava/lang/Integer;

    .line 232
    .line 233
    return v0

    .line 234
    :cond_8
    const/16 v1, 0x20

    .line 235
    .line 236
    if-ne v1, p1, :cond_9

    .line 237
    .line 238
    check-cast p2, Ljava/lang/Integer;

    .line 239
    .line 240
    iput-object p2, p0, Lq8/J3;->A0:Ljava/lang/Integer;

    .line 241
    .line 242
    monitor-enter p0

    .line 243
    :try_start_10
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 244
    .line 245
    const-wide/16 v2, 0x4000

    .line 246
    .line 247
    or-long/2addr p1, v2

    .line 248
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 249
    .line 250
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 251
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 255
    .line 256
    .line 257
    return v0

    .line 258
    :catchall_8
    move-exception p1

    .line 259
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 260
    throw p1

    .line 261
    :cond_9
    const/16 v1, 0x6c

    .line 262
    .line 263
    if-ne v1, p1, :cond_a

    .line 264
    .line 265
    check-cast p2, Ljava/lang/String;

    .line 266
    .line 267
    iput-object p2, p0, Lq8/J3;->w0:Ljava/lang/String;

    .line 268
    .line 269
    monitor-enter p0

    .line 270
    :try_start_12
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 271
    .line 272
    const-wide/32 v2, 0x8000

    .line 273
    .line 274
    .line 275
    or-long/2addr p1, v2

    .line 276
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 277
    .line 278
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 279
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 283
    .line 284
    .line 285
    return v0

    .line 286
    :catchall_9
    move-exception p1

    .line 287
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 288
    throw p1

    .line 289
    :cond_a
    const/16 v1, 0x1a8

    .line 290
    .line 291
    if-ne v1, p1, :cond_b

    .line 292
    .line 293
    check-cast p2, Ljava/lang/String;

    .line 294
    .line 295
    iput-object p2, p0, Lq8/J3;->v0:Ljava/lang/String;

    .line 296
    .line 297
    monitor-enter p0

    .line 298
    :try_start_14
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 299
    .line 300
    const-wide/32 v2, 0x10000

    .line 301
    .line 302
    .line 303
    or-long/2addr p1, v2

    .line 304
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 305
    .line 306
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 307
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 311
    .line 312
    .line 313
    return v0

    .line 314
    :catchall_a
    move-exception p1

    .line 315
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 316
    throw p1

    .line 317
    :cond_b
    const/16 v1, 0x143

    .line 318
    .line 319
    if-ne v1, p1, :cond_c

    .line 320
    .line 321
    check-cast p2, Ljava/lang/Integer;

    .line 322
    .line 323
    iput-object p2, p0, Lq8/J3;->t0:Ljava/lang/Integer;

    .line 324
    .line 325
    monitor-enter p0

    .line 326
    :try_start_16
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 327
    .line 328
    const-wide/32 v2, 0x20000

    .line 329
    .line 330
    .line 331
    or-long/2addr p1, v2

    .line 332
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 333
    .line 334
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 335
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 339
    .line 340
    .line 341
    return v0

    .line 342
    :catchall_b
    move-exception p1

    .line 343
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 344
    throw p1

    .line 345
    :cond_c
    const/16 v1, 0xd3

    .line 346
    .line 347
    if-ne v1, p1, :cond_d

    .line 348
    .line 349
    check-cast p2, Ljava/lang/Boolean;

    .line 350
    .line 351
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 352
    .line 353
    .line 354
    move-result p1

    .line 355
    iput-boolean p1, p0, Lq8/J3;->D0:Z

    .line 356
    .line 357
    monitor-enter p0

    .line 358
    :try_start_18
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 359
    .line 360
    const-wide/32 v2, 0x40000

    .line 361
    .line 362
    .line 363
    or-long/2addr p1, v2

    .line 364
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 365
    .line 366
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 367
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 368
    .line 369
    .line 370
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 371
    .line 372
    .line 373
    return v0

    .line 374
    :catchall_c
    move-exception p1

    .line 375
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 376
    throw p1

    .line 377
    :cond_d
    const/16 v1, 0x153

    .line 378
    .line 379
    if-ne v1, p1, :cond_e

    .line 380
    .line 381
    check-cast p2, Ljava/util/List;

    .line 382
    .line 383
    iput-object p2, p0, Lq8/J3;->B0:Ljava/util/List;

    .line 384
    .line 385
    monitor-enter p0

    .line 386
    :try_start_1a
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 387
    .line 388
    const-wide/32 v2, 0x80000

    .line 389
    .line 390
    .line 391
    or-long/2addr p1, v2

    .line 392
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 393
    .line 394
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 395
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 399
    .line 400
    .line 401
    return v0

    .line 402
    :catchall_d
    move-exception p1

    .line 403
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 404
    throw p1

    .line 405
    :cond_e
    const/16 v1, 0xbf

    .line 406
    .line 407
    if-ne v1, p1, :cond_f

    .line 408
    .line 409
    check-cast p2, Landroidx/lifecycle/H;

    .line 410
    .line 411
    const/4 p1, 0x4

    .line 412
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 413
    .line 414
    .line 415
    iput-object p2, p0, Lq8/J3;->q0:Landroidx/lifecycle/H;

    .line 416
    .line 417
    monitor-enter p0

    .line 418
    :try_start_1c
    iget-wide p1, p0, Lq8/L3;->G0:J

    .line 419
    .line 420
    const-wide/16 v2, 0x10

    .line 421
    .line 422
    or-long/2addr p1, v2

    .line 423
    iput-wide p1, p0, Lq8/L3;->G0:J

    .line 424
    .line 425
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 426
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 430
    .line 431
    .line 432
    return v0

    .line 433
    :catchall_e
    move-exception p1

    .line 434
    :try_start_1d
    monitor-exit p0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_e

    .line 435
    throw p1

    .line 436
    :cond_f
    const/4 p0, 0x0

    .line 437
    return p0
.end method

.method public final l()V
    .locals 50

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/L3;->G0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/L3;->G0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/J3;->z0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/J3;->r0:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/J3;->x0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/J3;->E0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/J3;->u0:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/J3;->C0:Z

    .line 22
    .line 23
    iget-object v11, v1, Lq8/J3;->s0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/J3;->y0:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/J3;->A0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/J3;->w0:Ljava/lang/String;

    .line 30
    .line 31
    iget-object v15, v1, Lq8/J3;->v0:Ljava/lang/String;

    .line 32
    .line 33
    move-wide/from16 v27, v4

    .line 34
    .line 35
    iget-object v4, v1, Lq8/J3;->t0:Ljava/lang/Integer;

    .line 36
    .line 37
    iget-boolean v5, v1, Lq8/J3;->D0:Z

    .line 38
    .line 39
    move-wide/from16 v16, v2

    .line 40
    .line 41
    iget-object v2, v1, Lq8/J3;->B0:Ljava/util/List;

    .line 42
    .line 43
    iget-object v3, v1, Lq8/J3;->q0:Landroidx/lifecycle/H;

    .line 44
    .line 45
    const-wide/32 v18, 0x100080

    .line 46
    .line 47
    .line 48
    and-long v20, v16, v18

    .line 49
    .line 50
    cmp-long v20, v20, v27

    .line 51
    .line 52
    move-object/from16 v21, v3

    .line 53
    .line 54
    const/16 v22, 0x8

    .line 55
    .line 56
    if-eqz v20, :cond_6

    .line 57
    .line 58
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 59
    .line 60
    .line 61
    move-result v24

    .line 62
    if-nez v7, :cond_0

    .line 63
    .line 64
    const/16 v25, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const/16 v25, 0x0

    .line 68
    .line 69
    :goto_0
    if-eqz v20, :cond_2

    .line 70
    .line 71
    if-eqz v24, :cond_1

    .line 72
    .line 73
    const-wide/32 v29, 0x10000000

    .line 74
    .line 75
    .line 76
    :goto_1
    or-long v16, v16, v29

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_1
    const-wide/32 v29, 0x8000000

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    :goto_2
    and-long v29, v16, v18

    .line 84
    .line 85
    cmp-long v20, v29, v27

    .line 86
    .line 87
    if-eqz v20, :cond_4

    .line 88
    .line 89
    if-eqz v25, :cond_3

    .line 90
    .line 91
    const-wide v29, 0x400000000L

    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    :goto_3
    or-long v16, v16, v29

    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_3
    const-wide v29, 0x200000000L

    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    goto :goto_3

    .line 105
    :cond_4
    :goto_4
    if-eqz v24, :cond_5

    .line 106
    .line 107
    move/from16 v20, v22

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_5
    const/16 v20, 0x0

    .line 111
    .line 112
    :goto_5
    move/from16 v3, v20

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_6
    const/4 v3, 0x0

    .line 116
    const/16 v25, 0x0

    .line 117
    .line 118
    :goto_6
    const-wide/32 v29, 0x100800

    .line 119
    .line 120
    .line 121
    and-long v31, v16, v29

    .line 122
    .line 123
    cmp-long v24, v31, v27

    .line 124
    .line 125
    if-eqz v24, :cond_9

    .line 126
    .line 127
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 128
    .line 129
    .line 130
    move-result v11

    .line 131
    if-eqz v24, :cond_8

    .line 132
    .line 133
    if-eqz v11, :cond_7

    .line 134
    .line 135
    const-wide/32 v31, 0x1000000

    .line 136
    .line 137
    .line 138
    :goto_7
    or-long v16, v16, v31

    .line 139
    .line 140
    goto :goto_8

    .line 141
    :cond_7
    const-wide/32 v31, 0x800000

    .line 142
    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_8
    :goto_8
    if-eqz v11, :cond_9

    .line 146
    .line 147
    move/from16 v11, v22

    .line 148
    .line 149
    goto :goto_9

    .line 150
    :cond_9
    const/4 v11, 0x0

    .line 151
    :goto_9
    const-wide/32 v31, 0x101000

    .line 152
    .line 153
    .line 154
    and-long v33, v16, v31

    .line 155
    .line 156
    cmp-long v24, v33, v27

    .line 157
    .line 158
    if-eqz v24, :cond_e

    .line 159
    .line 160
    invoke-static {v12}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 161
    .line 162
    .line 163
    move-result v12

    .line 164
    if-eqz v24, :cond_b

    .line 165
    .line 166
    if-eqz v12, :cond_a

    .line 167
    .line 168
    const-wide v33, 0x4004000000L

    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    :goto_a
    or-long v16, v16, v33

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_a
    const-wide v33, 0x2002000000L

    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    goto :goto_a

    .line 182
    :cond_b
    :goto_b
    xor-int/lit8 v24, v12, 0x1

    .line 183
    .line 184
    if-eqz v12, :cond_c

    .line 185
    .line 186
    move/from16 v26, v22

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_c
    const/16 v26, 0x0

    .line 190
    .line 191
    :goto_c
    if-eqz v12, :cond_d

    .line 192
    .line 193
    const/4 v12, 0x0

    .line 194
    goto :goto_d

    .line 195
    :cond_d
    move/from16 v12, v22

    .line 196
    .line 197
    :goto_d
    move/from16 v48, v24

    .line 198
    .line 199
    move-object/from16 v24, v4

    .line 200
    .line 201
    move/from16 v4, v48

    .line 202
    .line 203
    move/from16 v48, v26

    .line 204
    .line 205
    move-object/from16 v26, v7

    .line 206
    .line 207
    move/from16 v7, v48

    .line 208
    .line 209
    goto :goto_e

    .line 210
    :cond_e
    move-object/from16 v24, v4

    .line 211
    .line 212
    move-object/from16 v26, v7

    .line 213
    .line 214
    const/4 v4, 0x0

    .line 215
    const/4 v7, 0x0

    .line 216
    const/4 v12, 0x0

    .line 217
    :goto_e
    const-wide/32 v33, 0x108000

    .line 218
    .line 219
    .line 220
    and-long v35, v16, v33

    .line 221
    .line 222
    cmp-long v35, v35, v27

    .line 223
    .line 224
    if-eqz v35, :cond_13

    .line 225
    .line 226
    if-nez v14, :cond_f

    .line 227
    .line 228
    const/16 v36, 0x1

    .line 229
    .line 230
    goto :goto_f

    .line 231
    :cond_f
    const/16 v36, 0x0

    .line 232
    .line 233
    :goto_f
    if-eqz v35, :cond_11

    .line 234
    .line 235
    if-eqz v36, :cond_10

    .line 236
    .line 237
    const-wide v37, 0x100000000L

    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    :goto_10
    or-long v16, v16, v37

    .line 243
    .line 244
    goto :goto_11

    .line 245
    :cond_10
    const-wide v37, 0x80000000L

    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    goto :goto_10

    .line 251
    :cond_11
    :goto_11
    if-eqz v36, :cond_12

    .line 252
    .line 253
    goto :goto_12

    .line 254
    :cond_12
    const/16 v22, 0x0

    .line 255
    .line 256
    :goto_12
    move/from16 v35, v11

    .line 257
    .line 258
    move/from16 v11, v22

    .line 259
    .line 260
    goto :goto_13

    .line 261
    :cond_13
    move/from16 v35, v11

    .line 262
    .line 263
    const/4 v11, 0x0

    .line 264
    :goto_13
    const-wide/32 v36, 0x110000

    .line 265
    .line 266
    .line 267
    and-long v38, v16, v36

    .line 268
    .line 269
    cmp-long v22, v38, v27

    .line 270
    .line 271
    if-eqz v22, :cond_18

    .line 272
    .line 273
    if-nez v15, :cond_14

    .line 274
    .line 275
    const/16 v38, 0x1

    .line 276
    .line 277
    goto :goto_14

    .line 278
    :cond_14
    const/16 v38, 0x0

    .line 279
    .line 280
    :goto_14
    if-eqz v22, :cond_16

    .line 281
    .line 282
    if-eqz v38, :cond_15

    .line 283
    .line 284
    const-wide/32 v39, 0x400000

    .line 285
    .line 286
    .line 287
    :goto_15
    or-long v16, v16, v39

    .line 288
    .line 289
    goto :goto_16

    .line 290
    :cond_15
    const-wide/32 v39, 0x200000

    .line 291
    .line 292
    .line 293
    goto :goto_15

    .line 294
    :cond_16
    :goto_16
    if-eqz v38, :cond_17

    .line 295
    .line 296
    const/16 v22, 0x2

    .line 297
    .line 298
    goto :goto_17

    .line 299
    :cond_17
    const/16 v22, 0x1

    .line 300
    .line 301
    :goto_17
    move-object/from16 v38, v2

    .line 302
    .line 303
    move/from16 v2, v22

    .line 304
    .line 305
    goto :goto_18

    .line 306
    :cond_18
    move-object/from16 v38, v2

    .line 307
    .line 308
    const/4 v2, 0x0

    .line 309
    :goto_18
    const-wide/32 v39, 0x120010

    .line 310
    .line 311
    .line 312
    and-long v41, v16, v39

    .line 313
    .line 314
    cmp-long v22, v41, v27

    .line 315
    .line 316
    const-wide v41, 0x1000000000L

    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    move/from16 v43, v0

    .line 322
    .line 323
    if-eqz v22, :cond_21

    .line 324
    .line 325
    if-eqz v21, :cond_19

    .line 326
    .line 327
    invoke-virtual/range {v21 .. v21}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v21

    .line 331
    check-cast v21, [Ljava/lang/String;

    .line 332
    .line 333
    move-object/from16 v0, v21

    .line 334
    .line 335
    goto :goto_19

    .line 336
    :cond_19
    const/4 v0, 0x0

    .line 337
    :goto_19
    move-object/from16 v44, v8

    .line 338
    .line 339
    if-eqz v0, :cond_1a

    .line 340
    .line 341
    array-length v8, v0

    .line 342
    :goto_1a
    move-object/from16 v23, v0

    .line 343
    .line 344
    const/4 v0, 0x1

    .line 345
    goto :goto_1b

    .line 346
    :cond_1a
    const/4 v8, 0x0

    .line 347
    goto :goto_1a

    .line 348
    :goto_1b
    if-ne v8, v0, :cond_1b

    .line 349
    .line 350
    move/from16 v45, v0

    .line 351
    .line 352
    goto :goto_1c

    .line 353
    :cond_1b
    const/16 v45, 0x0

    .line 354
    .line 355
    :goto_1c
    if-le v8, v0, :cond_1c

    .line 356
    .line 357
    goto :goto_1d

    .line 358
    :cond_1c
    const/4 v0, 0x0

    .line 359
    :goto_1d
    if-eqz v22, :cond_1e

    .line 360
    .line 361
    if-eqz v45, :cond_1d

    .line 362
    .line 363
    or-long v16, v16, v41

    .line 364
    .line 365
    goto :goto_1e

    .line 366
    :cond_1d
    const-wide v46, 0x800000000L

    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    or-long v16, v16, v46

    .line 372
    .line 373
    :cond_1e
    :goto_1e
    and-long v46, v16, v39

    .line 374
    .line 375
    cmp-long v8, v46, v27

    .line 376
    .line 377
    if-eqz v8, :cond_1f

    .line 378
    .line 379
    if-eqz v0, :cond_20

    .line 380
    .line 381
    const-wide/32 v46, 0x40000000

    .line 382
    .line 383
    .line 384
    :goto_1f
    or-long v16, v16, v46

    .line 385
    .line 386
    :cond_1f
    move-wide/from16 v48, v16

    .line 387
    .line 388
    move/from16 v16, v45

    .line 389
    .line 390
    move-wide/from16 v45, v48

    .line 391
    .line 392
    move v8, v0

    .line 393
    move-object/from16 v0, v23

    .line 394
    .line 395
    goto :goto_20

    .line 396
    :cond_20
    const-wide/32 v46, 0x20000000

    .line 397
    .line 398
    .line 399
    goto :goto_1f

    .line 400
    :cond_21
    move-object/from16 v44, v8

    .line 401
    .line 402
    move-wide/from16 v45, v16

    .line 403
    .line 404
    const/4 v0, 0x0

    .line 405
    const/4 v8, 0x0

    .line 406
    const/16 v16, 0x0

    .line 407
    .line 408
    :goto_20
    const-wide/32 v22, 0x180000

    .line 409
    .line 410
    .line 411
    and-long v22, v45, v22

    .line 412
    .line 413
    cmp-long v47, v22, v27

    .line 414
    .line 415
    and-long v22, v45, v41

    .line 416
    .line 417
    cmp-long v17, v22, v27

    .line 418
    .line 419
    if-eqz v17, :cond_22

    .line 420
    .line 421
    if-eqz v0, :cond_22

    .line 422
    .line 423
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object v17

    .line 427
    check-cast v17, Ljava/lang/String;

    .line 428
    .line 429
    goto :goto_21

    .line 430
    :cond_22
    const/16 v17, 0x0

    .line 431
    .line 432
    :goto_21
    and-long v22, v45, v39

    .line 433
    .line 434
    cmp-long v22, v22, v27

    .line 435
    .line 436
    if-eqz v22, :cond_23

    .line 437
    .line 438
    if-eqz v8, :cond_23

    .line 439
    .line 440
    goto :goto_22

    .line 441
    :cond_23
    const/4 v0, 0x0

    .line 442
    :goto_22
    and-long v18, v45, v18

    .line 443
    .line 444
    cmp-long v8, v18, v27

    .line 445
    .line 446
    if-eqz v8, :cond_25

    .line 447
    .line 448
    if-eqz v25, :cond_24

    .line 449
    .line 450
    const-string v18, ""

    .line 451
    .line 452
    goto :goto_23

    .line 453
    :cond_24
    move-object/from16 v18, v26

    .line 454
    .line 455
    :goto_23
    invoke-static/range {v18 .. v18}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 456
    .line 457
    .line 458
    move-result-object v18

    .line 459
    move-object/from16 v48, v18

    .line 460
    .line 461
    move-object/from16 v18, v0

    .line 462
    .line 463
    move-object/from16 v0, v48

    .line 464
    .line 465
    goto :goto_24

    .line 466
    :cond_25
    move-object/from16 v18, v0

    .line 467
    .line 468
    const/4 v0, 0x0

    .line 469
    :goto_24
    if-eqz v22, :cond_26

    .line 470
    .line 471
    if-eqz v16, :cond_26

    .line 472
    .line 473
    goto :goto_25

    .line 474
    :cond_26
    const/16 v17, 0x0

    .line 475
    .line 476
    :goto_25
    const-wide/32 v25, 0x100040

    .line 477
    .line 478
    .line 479
    and-long v25, v45, v25

    .line 480
    .line 481
    cmp-long v16, v25, v27

    .line 482
    .line 483
    if-eqz v16, :cond_27

    .line 484
    .line 485
    move/from16 v16, v8

    .line 486
    .line 487
    iget-object v8, v1, Lq8/J3;->Y:Landroid/view/View;

    .line 488
    .line 489
    invoke-static {v8, v6}, Lq8/T1;->m(Landroid/view/View;Ljava/lang/Integer;)V

    .line 490
    .line 491
    .line 492
    iget-object v8, v1, Lq8/J3;->Z:Lq8/Db;

    .line 493
    .line 494
    invoke-virtual {v8, v6}, Lq8/Db;->o0(Ljava/lang/Integer;)V

    .line 495
    .line 496
    .line 497
    iget-object v8, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 498
    .line 499
    move/from16 v39, v10

    .line 500
    .line 501
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 502
    .line 503
    .line 504
    move-result v10

    .line 505
    move-object/from16 v40, v9

    .line 506
    .line 507
    new-instance v9, Landroid/graphics/drawable/ColorDrawable;

    .line 508
    .line 509
    invoke-direct {v9, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v8, v9}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 513
    .line 514
    .line 515
    goto :goto_26

    .line 516
    :cond_27
    move/from16 v16, v8

    .line 517
    .line 518
    move-object/from16 v40, v9

    .line 519
    .line 520
    move/from16 v39, v10

    .line 521
    .line 522
    :goto_26
    const-wide/32 v8, 0x140000

    .line 523
    .line 524
    .line 525
    and-long v8, v45, v8

    .line 526
    .line 527
    cmp-long v8, v8, v27

    .line 528
    .line 529
    if-eqz v8, :cond_28

    .line 530
    .line 531
    iget-object v8, v1, Lq8/J3;->Z:Lq8/Db;

    .line 532
    .line 533
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 534
    .line 535
    .line 536
    move-result-object v9

    .line 537
    invoke-virtual {v8, v9}, Lq8/Db;->q0(Ljava/lang/Boolean;)V

    .line 538
    .line 539
    .line 540
    iget-object v8, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 541
    .line 542
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 543
    .line 544
    .line 545
    move-result-object v9

    .line 546
    invoke-static {v8, v9}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 547
    .line 548
    .line 549
    iget-object v8, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 550
    .line 551
    invoke-virtual {v8, v5}, Lcom/apple/android/music/common/views/EditorsTextParagraph;->setDarkBg(Z)V

    .line 552
    .line 553
    .line 554
    iget-object v8, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 555
    .line 556
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 557
    .line 558
    .line 559
    move-result-object v9

    .line 560
    const/4 v10, 0x0

    .line 561
    invoke-static {v8, v9, v10, v10}, Lq8/T1;->p(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 562
    .line 563
    .line 564
    iget-object v8, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 565
    .line 566
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 567
    .line 568
    .line 569
    move-result-object v9

    .line 570
    invoke-static {v8, v9}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 571
    .line 572
    .line 573
    iget-object v8, v1, Lq8/J3;->l0:Lq8/n1;

    .line 574
    .line 575
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 576
    .line 577
    .line 578
    move-result-object v9

    .line 579
    invoke-virtual {v8, v9}, Lq8/n1;->q0(Ljava/lang/Boolean;)V

    .line 580
    .line 581
    .line 582
    iget-object v8, v1, Lq8/J3;->m0:Lq8/t1;

    .line 583
    .line 584
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 585
    .line 586
    .line 587
    move-result-object v9

    .line 588
    invoke-virtual {v8, v9}, Lq8/t1;->p0(Ljava/lang/Boolean;)V

    .line 589
    .line 590
    .line 591
    :cond_28
    const-wide/32 v8, 0x104000

    .line 592
    .line 593
    .line 594
    and-long v8, v45, v8

    .line 595
    .line 596
    cmp-long v8, v8, v27

    .line 597
    .line 598
    if-eqz v8, :cond_29

    .line 599
    .line 600
    iget-object v8, v1, Lq8/J3;->Z:Lq8/Db;

    .line 601
    .line 602
    invoke-virtual {v8, v13}, Lq8/Db;->p0(Ljava/lang/Integer;)V

    .line 603
    .line 604
    .line 605
    :cond_29
    const-wide/32 v8, 0x140040

    .line 606
    .line 607
    .line 608
    and-long v8, v45, v8

    .line 609
    .line 610
    cmp-long v8, v8, v27

    .line 611
    .line 612
    if-eqz v8, :cond_2a

    .line 613
    .line 614
    iget-object v8, v1, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 615
    .line 616
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 617
    .line 618
    .line 619
    move-result-object v9

    .line 620
    invoke-static {v8, v9, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 621
    .line 622
    .line 623
    iget-object v8, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 624
    .line 625
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 626
    .line 627
    .line 628
    move-result-object v9

    .line 629
    invoke-static {v8, v9, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 630
    .line 631
    .line 632
    iget-object v8, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 633
    .line 634
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 635
    .line 636
    .line 637
    move-result-object v9

    .line 638
    invoke-static {v8, v9, v6}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 639
    .line 640
    .line 641
    iget-object v8, v1, Lq8/J3;->k0:Lcom/google/android/material/card/MaterialCardView;

    .line 642
    .line 643
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 644
    .line 645
    .line 646
    move-result-object v5

    .line 647
    invoke-static {v8, v6, v5}, Lq8/T1;->l(Lcom/google/android/material/card/MaterialCardView;Ljava/lang/Integer;Ljava/lang/Boolean;)V

    .line 648
    .line 649
    .line 650
    :cond_2a
    and-long v5, v45, v36

    .line 651
    .line 652
    cmp-long v5, v5, v27

    .line 653
    .line 654
    if-eqz v5, :cond_2b

    .line 655
    .line 656
    iget-object v5, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 657
    .line 658
    invoke-static {v5, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 659
    .line 660
    .line 661
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 662
    .line 663
    const/16 v6, 0x10

    .line 664
    .line 665
    if-lt v5, v6, :cond_2b

    .line 666
    .line 667
    iget-object v5, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 668
    .line 669
    invoke-virtual {v5, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 670
    .line 671
    .line 672
    :cond_2b
    and-long v5, v45, v31

    .line 673
    .line 674
    cmp-long v2, v5, v27

    .line 675
    .line 676
    if-eqz v2, :cond_2c

    .line 677
    .line 678
    iget-object v2, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 679
    .line 680
    invoke-virtual {v2, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 681
    .line 682
    .line 683
    iget-object v2, v1, Lq8/J3;->l0:Lq8/n1;

    .line 684
    .line 685
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 686
    .line 687
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 688
    .line 689
    .line 690
    iget-object v2, v1, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 691
    .line 692
    invoke-virtual {v2, v12}, Landroid/view/View;->setVisibility(I)V

    .line 693
    .line 694
    .line 695
    :cond_2c
    and-long v4, v45, v33

    .line 696
    .line 697
    cmp-long v2, v4, v27

    .line 698
    .line 699
    if-eqz v2, :cond_2d

    .line 700
    .line 701
    iget-object v2, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 702
    .line 703
    invoke-static {v2, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 704
    .line 705
    .line 706
    iget-object v2, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 707
    .line 708
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 709
    .line 710
    .line 711
    :cond_2d
    if-eqz v16, :cond_2e

    .line 712
    .line 713
    iget-object v2, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 714
    .line 715
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 716
    .line 717
    .line 718
    iget-object v0, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 719
    .line 720
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 721
    .line 722
    .line 723
    :cond_2e
    const-wide/32 v2, 0x100000

    .line 724
    .line 725
    .line 726
    and-long v2, v45, v2

    .line 727
    .line 728
    cmp-long v0, v2, v27

    .line 729
    .line 730
    if-eqz v0, :cond_2f

    .line 731
    .line 732
    iget-object v0, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 733
    .line 734
    const/4 v2, 0x0

    .line 735
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 736
    .line 737
    .line 738
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 739
    .line 740
    invoke-virtual {v0, v2}, Lq8/n1;->r0(Z)V

    .line 741
    .line 742
    .line 743
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 744
    .line 745
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 746
    .line 747
    invoke-virtual {v0, v3}, Lq8/n1;->p0(Ljava/lang/Boolean;)V

    .line 748
    .line 749
    .line 750
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 751
    .line 752
    invoke-virtual {v0, v2}, Lq8/t1;->q0(Z)V

    .line 753
    .line 754
    .line 755
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 756
    .line 757
    invoke-virtual {v0, v3}, Lq8/t1;->r0(Ljava/lang/Boolean;)V

    .line 758
    .line 759
    .line 760
    :cond_2f
    if-eqz v22, :cond_30

    .line 761
    .line 762
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 763
    .line 764
    move-object/from16 v16, v0

    .line 765
    .line 766
    check-cast v16, Lq8/w0;

    .line 767
    .line 768
    iget-object v0, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 769
    .line 770
    sget-object v20, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 771
    .line 772
    sget-object v21, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 773
    .line 774
    const/16 v19, 0x0

    .line 775
    .line 776
    move-object/from16 v23, v24

    .line 777
    .line 778
    const/16 v24, 0x0

    .line 779
    .line 780
    const/16 v25, 0x0

    .line 781
    .line 782
    const/16 v26, 0x0

    .line 783
    .line 784
    move-object/from16 v22, v18

    .line 785
    .line 786
    move-object/from16 v18, v17

    .line 787
    .line 788
    move-object/from16 v17, v0

    .line 789
    .line 790
    invoke-static/range {v16 .. v26}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 791
    .line 792
    .line 793
    :cond_30
    const-wide/32 v2, 0x100200

    .line 794
    .line 795
    .line 796
    and-long v2, v45, v2

    .line 797
    .line 798
    cmp-long v0, v2, v27

    .line 799
    .line 800
    if-eqz v0, :cond_31

    .line 801
    .line 802
    iget-object v0, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 803
    .line 804
    move-object/from16 v2, v40

    .line 805
    .line 806
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 807
    .line 808
    .line 809
    goto :goto_27

    .line 810
    :cond_31
    move-object/from16 v2, v40

    .line 811
    .line 812
    :goto_27
    const-wide/32 v3, 0x100600

    .line 813
    .line 814
    .line 815
    and-long v3, v45, v3

    .line 816
    .line 817
    cmp-long v0, v3, v27

    .line 818
    .line 819
    if-eqz v0, :cond_32

    .line 820
    .line 821
    iget-object v0, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 822
    .line 823
    move/from16 v3, v39

    .line 824
    .line 825
    invoke-static {v0, v3, v2}, Lq8/T1;->c(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 826
    .line 827
    .line 828
    :cond_32
    const-wide/32 v2, 0x100100

    .line 829
    .line 830
    .line 831
    and-long v2, v45, v2

    .line 832
    .line 833
    cmp-long v0, v2, v27

    .line 834
    .line 835
    if-eqz v0, :cond_33

    .line 836
    .line 837
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 838
    .line 839
    move-object/from16 v2, v44

    .line 840
    .line 841
    invoke-virtual {v0, v2}, Lq8/n1;->o0(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;)V

    .line 842
    .line 843
    .line 844
    :cond_33
    const-wide/32 v2, 0x100020

    .line 845
    .line 846
    .line 847
    and-long v2, v45, v2

    .line 848
    .line 849
    cmp-long v0, v2, v27

    .line 850
    .line 851
    if-eqz v0, :cond_34

    .line 852
    .line 853
    iget-object v0, v1, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 854
    .line 855
    move/from16 v2, v43

    .line 856
    .line 857
    invoke-static {v0, v2}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 858
    .line 859
    .line 860
    :cond_34
    if-eqz v47, :cond_35

    .line 861
    .line 862
    iget-object v0, v1, Lq8/J3;->o0:Lq8/Rd;

    .line 863
    .line 864
    move-object/from16 v2, v38

    .line 865
    .line 866
    invoke-virtual {v0, v2}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 867
    .line 868
    .line 869
    :cond_35
    and-long v2, v45, v29

    .line 870
    .line 871
    cmp-long v0, v2, v27

    .line 872
    .line 873
    if-eqz v0, :cond_36

    .line 874
    .line 875
    iget-object v0, v1, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 876
    .line 877
    move/from16 v11, v35

    .line 878
    .line 879
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 880
    .line 881
    .line 882
    :cond_36
    iget-object v0, v1, Lq8/J3;->o0:Lq8/Rd;

    .line 883
    .line 884
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 885
    .line 886
    .line 887
    iget-object v0, v1, Lq8/J3;->Z:Lq8/Db;

    .line 888
    .line 889
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 890
    .line 891
    .line 892
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 893
    .line 894
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 895
    .line 896
    .line 897
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 898
    .line 899
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 900
    .line 901
    .line 902
    return-void

    .line 903
    :catchall_0
    move-exception v0

    .line 904
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 905
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/L3;->G0:J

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
    iget-object v0, p0, Lq8/J3;->o0:Lq8/Rd;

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
    iget-object v0, p0, Lq8/J3;->Z:Lq8/Db;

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
    iget-object v0, p0, Lq8/J3;->m0:Lq8/t1;

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    iget-object p0, p0, Lq8/J3;->l0:Lq8/n1;

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_4

    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/4 p0, 0x0

    .line 53
    return p0

    .line 54
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 55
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
    iput-wide v0, p0, Lq8/L3;->G0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/J3;->o0:Lq8/Rd;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/J3;->Z:Lq8/Db;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lq8/J3;->m0:Lq8/t1;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lq8/J3;->l0:Lq8/n1;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :catchall_0
    move-exception v0

    .line 33
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    throw v0
.end method

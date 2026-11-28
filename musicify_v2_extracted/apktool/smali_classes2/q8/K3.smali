.class public final Lq8/K3;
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
    const/16 v1, 0x1a

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/K3;->H0:Landroidx/databinding/ViewDataBinding$f;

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
    const/16 v2, 0x11

    .line 21
    .line 22
    const/16 v3, 0x12

    .line 23
    .line 24
    const/16 v4, 0xf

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
    const/16 v2, 0x10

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
    const/16 v4, 0x8

    .line 67
    .line 68
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 69
    .line 70
    .line 71
    new-instance v0, Landroid/util/SparseIntArray;

    .line 72
    .line 73
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lq8/K3;->I0:Landroid/util/SparseIntArray;

    .line 77
    .line 78
    const v1, 0x7f0a02c2

    .line 79
    .line 80
    .line 81
    const/16 v2, 0x13

    .line 82
    .line 83
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 84
    .line 85
    .line 86
    const v1, 0x7f0a02c0

    .line 87
    .line 88
    .line 89
    const/16 v2, 0x14

    .line 90
    .line 91
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 92
    .line 93
    .line 94
    const v1, 0x7f0a02c1

    .line 95
    .line 96
    .line 97
    const/16 v2, 0x15

    .line 98
    .line 99
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 100
    .line 101
    .line 102
    const v1, 0x7f0a0abc

    .line 103
    .line 104
    .line 105
    const/16 v2, 0x16

    .line 106
    .line 107
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 108
    .line 109
    .line 110
    const v1, 0x7f0a0ac0

    .line 111
    .line 112
    .line 113
    const/16 v2, 0x17

    .line 114
    .line 115
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 116
    .line 117
    .line 118
    const v1, 0x7f0a010f

    .line 119
    .line 120
    .line 121
    const/16 v2, 0x18

    .line 122
    .line 123
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 124
    .line 125
    .line 126
    const v1, 0x7f0a010e

    .line 127
    .line 128
    .line 129
    const/16 v2, 0x19

    .line 130
    .line 131
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 132
    .line 133
    .line 134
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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 22
    .line 23
    const-wide/16 v1, 0x10

    .line 24
    .line 25
    or-long/2addr p1, v1

    .line 26
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 39
    .line 40
    const-wide/16 v1, 0x8

    .line 41
    .line 42
    or-long/2addr p1, v1

    .line 43
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 56
    .line 57
    const-wide/16 v1, 0x4

    .line 58
    .line 59
    or-long/2addr p1, v1

    .line 60
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 73
    .line 74
    const-wide/16 v1, 0x2

    .line 75
    .line 76
    or-long/2addr p1, v1

    .line 77
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 90
    .line 91
    const-wide/16 v1, 0x1

    .line 92
    .line 93
    or-long/2addr p1, v1

    .line 94
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x20

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x40

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x80

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 96
    .line 97
    const-wide/16 v2, 0x100

    .line 98
    .line 99
    or-long/2addr p1, v2

    .line 100
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 123
    .line 124
    const-wide/16 v2, 0x200

    .line 125
    .line 126
    or-long/2addr p1, v2

    .line 127
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 154
    .line 155
    const-wide/16 v2, 0x400

    .line 156
    .line 157
    or-long/2addr p1, v2

    .line 158
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 181
    .line 182
    const-wide/16 v2, 0x800

    .line 183
    .line 184
    or-long/2addr p1, v2

    .line 185
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 208
    .line 209
    const-wide/16 v2, 0x1000

    .line 210
    .line 211
    or-long/2addr p1, v2

    .line 212
    iput-wide p1, p0, Lq8/K3;->G0:J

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
    monitor-enter p0

    .line 234
    :try_start_10
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 235
    .line 236
    const-wide/16 v2, 0x2000

    .line 237
    .line 238
    or-long/2addr p1, v2

    .line 239
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 240
    .line 241
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 242
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 246
    .line 247
    .line 248
    return v0

    .line 249
    :catchall_8
    move-exception p1

    .line 250
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 251
    throw p1

    .line 252
    :cond_8
    const/16 v1, 0x20

    .line 253
    .line 254
    if-ne v1, p1, :cond_9

    .line 255
    .line 256
    check-cast p2, Ljava/lang/Integer;

    .line 257
    .line 258
    iput-object p2, p0, Lq8/J3;->A0:Ljava/lang/Integer;

    .line 259
    .line 260
    monitor-enter p0

    .line 261
    :try_start_12
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 262
    .line 263
    const-wide/16 v2, 0x4000

    .line 264
    .line 265
    or-long/2addr p1, v2

    .line 266
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 267
    .line 268
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 269
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 273
    .line 274
    .line 275
    return v0

    .line 276
    :catchall_9
    move-exception p1

    .line 277
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 278
    throw p1

    .line 279
    :cond_9
    const/16 v1, 0x6c

    .line 280
    .line 281
    if-ne v1, p1, :cond_a

    .line 282
    .line 283
    check-cast p2, Ljava/lang/String;

    .line 284
    .line 285
    iput-object p2, p0, Lq8/J3;->w0:Ljava/lang/String;

    .line 286
    .line 287
    monitor-enter p0

    .line 288
    :try_start_14
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 289
    .line 290
    const-wide/32 v2, 0x8000

    .line 291
    .line 292
    .line 293
    or-long/2addr p1, v2

    .line 294
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 295
    .line 296
    monitor-exit p0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_a

    .line 297
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 301
    .line 302
    .line 303
    return v0

    .line 304
    :catchall_a
    move-exception p1

    .line 305
    :try_start_15
    monitor-exit p0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_a

    .line 306
    throw p1

    .line 307
    :cond_a
    const/16 v1, 0x1a8

    .line 308
    .line 309
    if-ne v1, p1, :cond_b

    .line 310
    .line 311
    check-cast p2, Ljava/lang/String;

    .line 312
    .line 313
    iput-object p2, p0, Lq8/J3;->v0:Ljava/lang/String;

    .line 314
    .line 315
    monitor-enter p0

    .line 316
    :try_start_16
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 317
    .line 318
    const-wide/32 v2, 0x10000

    .line 319
    .line 320
    .line 321
    or-long/2addr p1, v2

    .line 322
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 323
    .line 324
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 325
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 329
    .line 330
    .line 331
    return v0

    .line 332
    :catchall_b
    move-exception p1

    .line 333
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 334
    throw p1

    .line 335
    :cond_b
    const/16 v1, 0x143

    .line 336
    .line 337
    if-ne v1, p1, :cond_c

    .line 338
    .line 339
    check-cast p2, Ljava/lang/Integer;

    .line 340
    .line 341
    iput-object p2, p0, Lq8/J3;->t0:Ljava/lang/Integer;

    .line 342
    .line 343
    monitor-enter p0

    .line 344
    :try_start_18
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 345
    .line 346
    const-wide/32 v2, 0x20000

    .line 347
    .line 348
    .line 349
    or-long/2addr p1, v2

    .line 350
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 351
    .line 352
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 353
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 357
    .line 358
    .line 359
    return v0

    .line 360
    :catchall_c
    move-exception p1

    .line 361
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 362
    throw p1

    .line 363
    :cond_c
    const/16 v1, 0xd3

    .line 364
    .line 365
    if-ne v1, p1, :cond_d

    .line 366
    .line 367
    check-cast p2, Ljava/lang/Boolean;

    .line 368
    .line 369
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 370
    .line 371
    .line 372
    move-result p1

    .line 373
    iput-boolean p1, p0, Lq8/J3;->D0:Z

    .line 374
    .line 375
    monitor-enter p0

    .line 376
    :try_start_1a
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 377
    .line 378
    const-wide/32 v2, 0x40000

    .line 379
    .line 380
    .line 381
    or-long/2addr p1, v2

    .line 382
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 383
    .line 384
    monitor-exit p0
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_d

    .line 385
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 389
    .line 390
    .line 391
    return v0

    .line 392
    :catchall_d
    move-exception p1

    .line 393
    :try_start_1b
    monitor-exit p0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_d

    .line 394
    throw p1

    .line 395
    :cond_d
    const/16 v1, 0x153

    .line 396
    .line 397
    if-ne v1, p1, :cond_e

    .line 398
    .line 399
    check-cast p2, Ljava/util/List;

    .line 400
    .line 401
    iput-object p2, p0, Lq8/J3;->B0:Ljava/util/List;

    .line 402
    .line 403
    monitor-enter p0

    .line 404
    :try_start_1c
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 405
    .line 406
    const-wide/32 v2, 0x80000

    .line 407
    .line 408
    .line 409
    or-long/2addr p1, v2

    .line 410
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 411
    .line 412
    monitor-exit p0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_e

    .line 413
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v1, 0xbf

    .line 424
    .line 425
    if-ne v1, p1, :cond_f

    .line 426
    .line 427
    check-cast p2, Landroidx/lifecycle/H;

    .line 428
    .line 429
    const/4 p1, 0x4

    .line 430
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 431
    .line 432
    .line 433
    iput-object p2, p0, Lq8/J3;->q0:Landroidx/lifecycle/H;

    .line 434
    .line 435
    monitor-enter p0

    .line 436
    :try_start_1e
    iget-wide p1, p0, Lq8/K3;->G0:J

    .line 437
    .line 438
    const-wide/16 v2, 0x10

    .line 439
    .line 440
    or-long/2addr p1, v2

    .line 441
    iput-wide p1, p0, Lq8/K3;->G0:J

    .line 442
    .line 443
    monitor-exit p0
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_f

    .line 444
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 445
    .line 446
    .line 447
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 448
    .line 449
    .line 450
    return v0

    .line 451
    :catchall_f
    move-exception p1

    .line 452
    :try_start_1f
    monitor-exit p0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_f

    .line 453
    throw p1

    .line 454
    :cond_f
    const/4 p0, 0x0

    .line 455
    return p0
.end method

.method public final l()V
    .locals 54

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v3, v1, Lq8/K3;->G0:J

    .line 5
    .line 6
    const-wide/16 v5, 0x0

    .line 7
    .line 8
    iput-wide v5, v1, Lq8/K3;->G0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v7, v1, Lq8/J3;->z0:Z

    .line 12
    .line 13
    iget-object v8, v1, Lq8/J3;->r0:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v9, v1, Lq8/J3;->x0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v10, v1, Lq8/J3;->E0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 18
    .line 19
    iget-object v11, v1, Lq8/J3;->u0:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v12, v1, Lq8/J3;->C0:Z

    .line 22
    .line 23
    iget-object v13, v1, Lq8/J3;->s0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v14, v1, Lq8/J3;->y0:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v15, v1, Lq8/J3;->F0:Ljava/lang/Integer;

    .line 28
    .line 29
    move-wide/from16 v16, v5

    .line 30
    .line 31
    iget-object v5, v1, Lq8/J3;->A0:Ljava/lang/Integer;

    .line 32
    .line 33
    iget-object v6, v1, Lq8/J3;->w0:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v0, v1, Lq8/J3;->v0:Ljava/lang/String;

    .line 36
    .line 37
    const/16 v18, 0x1

    .line 38
    .line 39
    iget-object v2, v1, Lq8/J3;->t0:Ljava/lang/Integer;

    .line 40
    .line 41
    move-object/from16 v25, v2

    .line 42
    .line 43
    iget-boolean v2, v1, Lq8/J3;->D0:Z

    .line 44
    .line 45
    move-wide/from16 v19, v3

    .line 46
    .line 47
    iget-object v3, v1, Lq8/J3;->B0:Ljava/util/List;

    .line 48
    .line 49
    iget-object v4, v1, Lq8/J3;->q0:Landroidx/lifecycle/H;

    .line 50
    .line 51
    const-wide/32 v21, 0x100080

    .line 52
    .line 53
    .line 54
    and-long v23, v19, v21

    .line 55
    .line 56
    cmp-long v23, v23, v16

    .line 57
    .line 58
    move-object/from16 v24, v4

    .line 59
    .line 60
    const/16 v26, 0x8

    .line 61
    .line 62
    if-eqz v23, :cond_6

    .line 63
    .line 64
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result v27

    .line 68
    if-nez v9, :cond_0

    .line 69
    .line 70
    move/from16 v28, v18

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    const/16 v28, 0x0

    .line 74
    .line 75
    :goto_0
    if-eqz v23, :cond_2

    .line 76
    .line 77
    if-eqz v27, :cond_1

    .line 78
    .line 79
    const-wide/32 v29, 0x10000000

    .line 80
    .line 81
    .line 82
    :goto_1
    or-long v19, v19, v29

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_1
    const-wide/32 v29, 0x8000000

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    :goto_2
    and-long v29, v19, v21

    .line 90
    .line 91
    cmp-long v23, v29, v16

    .line 92
    .line 93
    if-eqz v23, :cond_4

    .line 94
    .line 95
    if-eqz v28, :cond_3

    .line 96
    .line 97
    const-wide v29, 0x4000000000L

    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    :goto_3
    or-long v19, v19, v29

    .line 103
    .line 104
    goto :goto_4

    .line 105
    :cond_3
    const-wide v29, 0x2000000000L

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    goto :goto_3

    .line 111
    :cond_4
    :goto_4
    if-eqz v27, :cond_5

    .line 112
    .line 113
    move/from16 v23, v26

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_5
    const/16 v23, 0x0

    .line 117
    .line 118
    :goto_5
    move/from16 v31, v23

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_6
    const/16 v28, 0x0

    .line 122
    .line 123
    const/16 v31, 0x0

    .line 124
    .line 125
    :goto_6
    const-wide/32 v29, 0x100800

    .line 126
    .line 127
    .line 128
    and-long v32, v19, v29

    .line 129
    .line 130
    cmp-long v23, v32, v16

    .line 131
    .line 132
    if-eqz v23, :cond_9

    .line 133
    .line 134
    invoke-static {v13}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result v13

    .line 138
    if-eqz v23, :cond_8

    .line 139
    .line 140
    if-eqz v13, :cond_7

    .line 141
    .line 142
    const-wide/32 v32, 0x1000000

    .line 143
    .line 144
    .line 145
    :goto_7
    or-long v19, v19, v32

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_7
    const-wide/32 v32, 0x800000

    .line 149
    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    :goto_8
    if-eqz v13, :cond_9

    .line 153
    .line 154
    move/from16 v13, v26

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_9
    const/4 v13, 0x0

    .line 158
    :goto_9
    const-wide/32 v32, 0x101000

    .line 159
    .line 160
    .line 161
    and-long v34, v19, v32

    .line 162
    .line 163
    cmp-long v23, v34, v16

    .line 164
    .line 165
    if-eqz v23, :cond_e

    .line 166
    .line 167
    invoke-static {v14}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 168
    .line 169
    .line 170
    move-result v14

    .line 171
    if-eqz v23, :cond_b

    .line 172
    .line 173
    if-eqz v14, :cond_a

    .line 174
    .line 175
    const-wide v34, 0x40004000000L

    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    :goto_a
    or-long v19, v19, v34

    .line 181
    .line 182
    goto :goto_b

    .line 183
    :cond_a
    const-wide v34, 0x20002000000L

    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    goto :goto_a

    .line 189
    :cond_b
    :goto_b
    xor-int/lit8 v23, v14, 0x1

    .line 190
    .line 191
    if-eqz v14, :cond_c

    .line 192
    .line 193
    move/from16 v27, v26

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_c
    const/16 v27, 0x0

    .line 197
    .line 198
    :goto_c
    if-eqz v14, :cond_d

    .line 199
    .line 200
    const/4 v14, 0x0

    .line 201
    goto :goto_d

    .line 202
    :cond_d
    move/from16 v14, v26

    .line 203
    .line 204
    :goto_d
    move/from16 v4, v27

    .line 205
    .line 206
    move-object/from16 v27, v9

    .line 207
    .line 208
    move v9, v4

    .line 209
    move/from16 v4, v23

    .line 210
    .line 211
    goto :goto_e

    .line 212
    :cond_e
    move-object/from16 v27, v9

    .line 213
    .line 214
    const/4 v4, 0x0

    .line 215
    const/4 v9, 0x0

    .line 216
    const/4 v14, 0x0

    .line 217
    :goto_e
    const-wide/32 v34, 0x108000

    .line 218
    .line 219
    .line 220
    and-long v36, v19, v34

    .line 221
    .line 222
    cmp-long v36, v36, v16

    .line 223
    .line 224
    if-eqz v36, :cond_13

    .line 225
    .line 226
    if-nez v6, :cond_f

    .line 227
    .line 228
    move/from16 v37, v18

    .line 229
    .line 230
    goto :goto_f

    .line 231
    :cond_f
    const/16 v37, 0x0

    .line 232
    .line 233
    :goto_f
    if-eqz v36, :cond_11

    .line 234
    .line 235
    if-eqz v37, :cond_10

    .line 236
    .line 237
    const-wide v38, 0x400000000L

    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    :goto_10
    or-long v19, v19, v38

    .line 243
    .line 244
    goto :goto_11

    .line 245
    :cond_10
    const-wide v38, 0x200000000L

    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    goto :goto_10

    .line 251
    :cond_11
    :goto_11
    if-eqz v37, :cond_12

    .line 252
    .line 253
    goto :goto_12

    .line 254
    :cond_12
    const/16 v26, 0x0

    .line 255
    .line 256
    :goto_12
    move/from16 v36, v13

    .line 257
    .line 258
    move/from16 v13, v26

    .line 259
    .line 260
    goto :goto_13

    .line 261
    :cond_13
    move/from16 v36, v13

    .line 262
    .line 263
    const/4 v13, 0x0

    .line 264
    :goto_13
    const-wide/32 v37, 0x110000

    .line 265
    .line 266
    .line 267
    and-long v39, v19, v37

    .line 268
    .line 269
    cmp-long v26, v39, v16

    .line 270
    .line 271
    if-eqz v26, :cond_18

    .line 272
    .line 273
    if-nez v0, :cond_14

    .line 274
    .line 275
    move/from16 v39, v18

    .line 276
    .line 277
    goto :goto_14

    .line 278
    :cond_14
    const/16 v39, 0x0

    .line 279
    .line 280
    :goto_14
    if-eqz v26, :cond_16

    .line 281
    .line 282
    if-eqz v39, :cond_15

    .line 283
    .line 284
    const-wide/32 v40, 0x400000

    .line 285
    .line 286
    .line 287
    :goto_15
    or-long v19, v19, v40

    .line 288
    .line 289
    goto :goto_16

    .line 290
    :cond_15
    const-wide/32 v40, 0x200000

    .line 291
    .line 292
    .line 293
    goto :goto_15

    .line 294
    :cond_16
    :goto_16
    if-eqz v39, :cond_17

    .line 295
    .line 296
    const/16 v26, 0x2

    .line 297
    .line 298
    goto :goto_17

    .line 299
    :cond_17
    move/from16 v26, v18

    .line 300
    .line 301
    :goto_17
    move/from16 v39, v7

    .line 302
    .line 303
    move/from16 v7, v26

    .line 304
    .line 305
    goto :goto_18

    .line 306
    :cond_18
    move/from16 v39, v7

    .line 307
    .line 308
    const/4 v7, 0x0

    .line 309
    :goto_18
    const-wide/32 v40, 0x120010

    .line 310
    .line 311
    .line 312
    and-long v42, v19, v40

    .line 313
    .line 314
    cmp-long v26, v42, v16

    .line 315
    .line 316
    const-wide v42, 0x10000000000L

    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    move-object/from16 v44, v10

    .line 322
    .line 323
    if-eqz v26, :cond_21

    .line 324
    .line 325
    if-eqz v24, :cond_19

    .line 326
    .line 327
    invoke-virtual/range {v24 .. v24}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v24

    .line 331
    check-cast v24, [Ljava/lang/String;

    .line 332
    .line 333
    move-object/from16 v10, v24

    .line 334
    .line 335
    goto :goto_19

    .line 336
    :cond_19
    const/4 v10, 0x0

    .line 337
    :goto_19
    move/from16 v45, v12

    .line 338
    .line 339
    if-eqz v10, :cond_1a

    .line 340
    .line 341
    array-length v12, v10

    .line 342
    move-object/from16 v46, v10

    .line 343
    .line 344
    move v10, v12

    .line 345
    :goto_1a
    move/from16 v12, v18

    .line 346
    .line 347
    goto :goto_1b

    .line 348
    :cond_1a
    move-object/from16 v46, v10

    .line 349
    .line 350
    const/4 v10, 0x0

    .line 351
    goto :goto_1a

    .line 352
    :goto_1b
    if-ne v10, v12, :cond_1b

    .line 353
    .line 354
    move/from16 v47, v12

    .line 355
    .line 356
    goto :goto_1c

    .line 357
    :cond_1b
    const/16 v47, 0x0

    .line 358
    .line 359
    :goto_1c
    if-le v10, v12, :cond_1c

    .line 360
    .line 361
    const/4 v10, 0x1

    .line 362
    goto :goto_1d

    .line 363
    :cond_1c
    const/4 v10, 0x0

    .line 364
    :goto_1d
    if-eqz v26, :cond_1e

    .line 365
    .line 366
    if-eqz v47, :cond_1d

    .line 367
    .line 368
    or-long v19, v19, v42

    .line 369
    .line 370
    goto :goto_1e

    .line 371
    :cond_1d
    const-wide v48, 0x8000000000L

    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    or-long v19, v19, v48

    .line 377
    .line 378
    :cond_1e
    :goto_1e
    and-long v48, v19, v40

    .line 379
    .line 380
    cmp-long v12, v48, v16

    .line 381
    .line 382
    if-eqz v12, :cond_1f

    .line 383
    .line 384
    if-eqz v10, :cond_20

    .line 385
    .line 386
    const-wide/32 v48, 0x40000000

    .line 387
    .line 388
    .line 389
    :goto_1f
    or-long v19, v19, v48

    .line 390
    .line 391
    :cond_1f
    move v12, v10

    .line 392
    move-object/from16 v10, v46

    .line 393
    .line 394
    goto :goto_20

    .line 395
    :cond_20
    const-wide/32 v48, 0x20000000

    .line 396
    .line 397
    .line 398
    goto :goto_1f

    .line 399
    :cond_21
    move/from16 v45, v12

    .line 400
    .line 401
    const/4 v10, 0x0

    .line 402
    const/4 v12, 0x0

    .line 403
    const/16 v47, 0x0

    .line 404
    .line 405
    :goto_20
    const-wide/32 v48, 0x180000

    .line 406
    .line 407
    .line 408
    and-long v50, v19, v48

    .line 409
    .line 410
    cmp-long v26, v50, v16

    .line 411
    .line 412
    const-wide v50, 0x80000000L

    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    if-eqz v26, :cond_24

    .line 418
    .line 419
    if-nez v3, :cond_22

    .line 420
    .line 421
    const/16 v46, 0x1

    .line 422
    .line 423
    goto :goto_21

    .line 424
    :cond_22
    const/16 v46, 0x0

    .line 425
    .line 426
    :goto_21
    if-eqz v26, :cond_25

    .line 427
    .line 428
    if-eqz v46, :cond_23

    .line 429
    .line 430
    const-wide v52, 0x100000000L

    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    or-long v19, v19, v52

    .line 436
    .line 437
    goto :goto_22

    .line 438
    :cond_23
    or-long v19, v19, v50

    .line 439
    .line 440
    goto :goto_22

    .line 441
    :cond_24
    const/16 v46, 0x0

    .line 442
    .line 443
    :cond_25
    :goto_22
    and-long v42, v19, v42

    .line 444
    .line 445
    cmp-long v26, v42, v16

    .line 446
    .line 447
    if-eqz v26, :cond_26

    .line 448
    .line 449
    if-eqz v10, :cond_26

    .line 450
    .line 451
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    .line 453
    .line 454
    move-result-object v26

    .line 455
    check-cast v26, Ljava/lang/String;

    .line 456
    .line 457
    goto :goto_23

    .line 458
    :cond_26
    const/16 v26, 0x0

    .line 459
    .line 460
    :goto_23
    and-long v42, v19, v50

    .line 461
    .line 462
    cmp-long v42, v42, v16

    .line 463
    .line 464
    if-eqz v42, :cond_28

    .line 465
    .line 466
    if-eqz v3, :cond_27

    .line 467
    .line 468
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 469
    .line 470
    .line 471
    move-result v42

    .line 472
    move/from16 v43, v42

    .line 473
    .line 474
    move-object/from16 v42, v10

    .line 475
    .line 476
    move/from16 v10, v43

    .line 477
    .line 478
    :goto_24
    move/from16 v43, v12

    .line 479
    .line 480
    const/4 v12, 0x2

    .line 481
    goto :goto_25

    .line 482
    :cond_27
    move-object/from16 v42, v10

    .line 483
    .line 484
    const/4 v10, 0x0

    .line 485
    goto :goto_24

    .line 486
    :goto_25
    if-ge v10, v12, :cond_29

    .line 487
    .line 488
    const/4 v10, 0x1

    .line 489
    goto :goto_26

    .line 490
    :cond_28
    move-object/from16 v42, v10

    .line 491
    .line 492
    move/from16 v43, v12

    .line 493
    .line 494
    :cond_29
    const/4 v10, 0x0

    .line 495
    :goto_26
    and-long v50, v19, v40

    .line 496
    .line 497
    cmp-long v12, v50, v16

    .line 498
    .line 499
    if-eqz v12, :cond_2a

    .line 500
    .line 501
    if-eqz v43, :cond_2a

    .line 502
    .line 503
    goto :goto_27

    .line 504
    :cond_2a
    const/16 v42, 0x0

    .line 505
    .line 506
    :goto_27
    and-long v50, v19, v21

    .line 507
    .line 508
    cmp-long v12, v50, v16

    .line 509
    .line 510
    if-eqz v12, :cond_2c

    .line 511
    .line 512
    if-eqz v28, :cond_2b

    .line 513
    .line 514
    const-string v12, ""

    .line 515
    .line 516
    goto :goto_28

    .line 517
    :cond_2b
    move-object/from16 v12, v27

    .line 518
    .line 519
    :goto_28
    invoke-static {v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 520
    .line 521
    .line 522
    move-result-object v12

    .line 523
    goto :goto_29

    .line 524
    :cond_2c
    const/4 v12, 0x0

    .line 525
    :goto_29
    and-long v27, v19, v48

    .line 526
    .line 527
    cmp-long v27, v27, v16

    .line 528
    .line 529
    if-eqz v27, :cond_31

    .line 530
    .line 531
    if-eqz v46, :cond_2d

    .line 532
    .line 533
    const/4 v10, 0x1

    .line 534
    :cond_2d
    if-eqz v27, :cond_2f

    .line 535
    .line 536
    if-eqz v10, :cond_2e

    .line 537
    .line 538
    const-wide v27, 0x1000000000L

    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    :goto_2a
    or-long v19, v19, v27

    .line 544
    .line 545
    goto :goto_2b

    .line 546
    :cond_2e
    const-wide v27, 0x800000000L

    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    goto :goto_2a

    .line 552
    :cond_2f
    :goto_2b
    if-eqz v10, :cond_30

    .line 553
    .line 554
    goto :goto_2d

    .line 555
    :cond_30
    iget-object v10, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 556
    .line 557
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 558
    .line 559
    .line 560
    move-result-object v10

    .line 561
    move-object/from16 v43, v11

    .line 562
    .line 563
    const v11, 0x7f0804e0

    .line 564
    .line 565
    .line 566
    invoke-static {v10, v11}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 567
    .line 568
    .line 569
    move-result-object v10

    .line 570
    :goto_2c
    move-wide/from16 v50, v19

    .line 571
    .line 572
    goto :goto_2e

    .line 573
    :cond_31
    :goto_2d
    move-object/from16 v43, v11

    .line 574
    .line 575
    const/4 v10, 0x0

    .line 576
    goto :goto_2c

    .line 577
    :goto_2e
    and-long v19, v50, v40

    .line 578
    .line 579
    cmp-long v11, v19, v16

    .line 580
    .line 581
    if-eqz v11, :cond_33

    .line 582
    .line 583
    if-eqz v47, :cond_32

    .line 584
    .line 585
    goto :goto_2f

    .line 586
    :cond_32
    const/16 v26, 0x0

    .line 587
    .line 588
    :goto_2f
    move-object/from16 v20, v26

    .line 589
    .line 590
    goto :goto_30

    .line 591
    :cond_33
    const/16 v20, 0x0

    .line 592
    .line 593
    :goto_30
    const-wide/32 v26, 0x102000

    .line 594
    .line 595
    .line 596
    and-long v26, v50, v26

    .line 597
    .line 598
    cmp-long v19, v26, v16

    .line 599
    .line 600
    if-eqz v19, :cond_35

    .line 601
    .line 602
    move/from16 v19, v11

    .line 603
    .line 604
    iget-object v11, v1, Lq8/J3;->X:Landroid/view/View;

    .line 605
    .line 606
    move-object/from16 v26, v12

    .line 607
    .line 608
    iget-object v12, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 609
    .line 610
    move/from16 v27, v13

    .line 611
    .line 612
    const-string v13, "view"

    .line 613
    .line 614
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 615
    .line 616
    .line 617
    if-eqz v15, :cond_36

    .line 618
    .line 619
    if-nez v12, :cond_34

    .line 620
    .line 621
    goto :goto_31

    .line 622
    :cond_34
    new-instance v13, Lq8/L5;

    .line 623
    .line 624
    invoke-direct {v13, v11, v12, v15}, Lq8/L5;-><init>(Landroid/view/View;Landroid/view/View;Ljava/lang/Integer;)V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v12, v13}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 628
    .line 629
    .line 630
    new-instance v12, Lie/p;

    .line 631
    .line 632
    const/4 v13, 0x2

    .line 633
    invoke-direct {v12, v11, v13}, Lie/p;-><init>(Ljava/lang/Object;I)V

    .line 634
    .line 635
    .line 636
    move v15, v14

    .line 637
    const-wide/16 v13, 0x64

    .line 638
    .line 639
    invoke-virtual {v11, v12, v13, v14}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 640
    .line 641
    .line 642
    goto :goto_32

    .line 643
    :cond_35
    move/from16 v19, v11

    .line 644
    .line 645
    move-object/from16 v26, v12

    .line 646
    .line 647
    move/from16 v27, v13

    .line 648
    .line 649
    :cond_36
    :goto_31
    move v15, v14

    .line 650
    :goto_32
    const-wide/32 v11, 0x100040

    .line 651
    .line 652
    .line 653
    and-long v11, v50, v11

    .line 654
    .line 655
    cmp-long v11, v11, v16

    .line 656
    .line 657
    if-eqz v11, :cond_37

    .line 658
    .line 659
    iget-object v11, v1, Lq8/J3;->Y:Landroid/view/View;

    .line 660
    .line 661
    invoke-static {v11, v8}, Lq8/T1;->m(Landroid/view/View;Ljava/lang/Integer;)V

    .line 662
    .line 663
    .line 664
    iget-object v11, v1, Lq8/J3;->Z:Lq8/Db;

    .line 665
    .line 666
    invoke-virtual {v11, v8}, Lq8/Db;->o0(Ljava/lang/Integer;)V

    .line 667
    .line 668
    .line 669
    iget-object v11, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 670
    .line 671
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 672
    .line 673
    .line 674
    move-result v12

    .line 675
    new-instance v13, Landroid/graphics/drawable/ColorDrawable;

    .line 676
    .line 677
    invoke-direct {v13, v12}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 678
    .line 679
    .line 680
    invoke-virtual {v11, v13}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 681
    .line 682
    .line 683
    :cond_37
    const-wide/32 v11, 0x140000

    .line 684
    .line 685
    .line 686
    and-long v11, v50, v11

    .line 687
    .line 688
    cmp-long v11, v11, v16

    .line 689
    .line 690
    if-eqz v11, :cond_38

    .line 691
    .line 692
    iget-object v11, v1, Lq8/J3;->Z:Lq8/Db;

    .line 693
    .line 694
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 695
    .line 696
    .line 697
    move-result-object v12

    .line 698
    invoke-virtual {v11, v12}, Lq8/Db;->q0(Ljava/lang/Boolean;)V

    .line 699
    .line 700
    .line 701
    iget-object v11, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 702
    .line 703
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 704
    .line 705
    .line 706
    move-result-object v12

    .line 707
    invoke-static {v11, v12}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 708
    .line 709
    .line 710
    iget-object v11, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 711
    .line 712
    invoke-virtual {v11, v2}, Lcom/apple/android/music/common/views/EditorsTextParagraph;->setDarkBg(Z)V

    .line 713
    .line 714
    .line 715
    iget-object v11, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 716
    .line 717
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 718
    .line 719
    .line 720
    move-result-object v12

    .line 721
    const/4 v13, 0x0

    .line 722
    invoke-static {v11, v12, v13, v13}, Lq8/T1;->p(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 723
    .line 724
    .line 725
    iget-object v11, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 726
    .line 727
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 728
    .line 729
    .line 730
    move-result-object v12

    .line 731
    invoke-static {v11, v12}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 732
    .line 733
    .line 734
    iget-object v11, v1, Lq8/J3;->j0:Landroid/view/View;

    .line 735
    .line 736
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 737
    .line 738
    .line 739
    move-result-object v12

    .line 740
    invoke-static {v11, v12}, Lq8/T1;->i(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 741
    .line 742
    .line 743
    iget-object v11, v1, Lq8/J3;->l0:Lq8/n1;

    .line 744
    .line 745
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 746
    .line 747
    .line 748
    move-result-object v12

    .line 749
    invoke-virtual {v11, v12}, Lq8/n1;->q0(Ljava/lang/Boolean;)V

    .line 750
    .line 751
    .line 752
    iget-object v11, v1, Lq8/J3;->m0:Lq8/t1;

    .line 753
    .line 754
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 755
    .line 756
    .line 757
    move-result-object v12

    .line 758
    invoke-virtual {v11, v12}, Lq8/t1;->p0(Ljava/lang/Boolean;)V

    .line 759
    .line 760
    .line 761
    :cond_38
    const-wide/32 v11, 0x104000

    .line 762
    .line 763
    .line 764
    and-long v11, v50, v11

    .line 765
    .line 766
    cmp-long v11, v11, v16

    .line 767
    .line 768
    if-eqz v11, :cond_39

    .line 769
    .line 770
    iget-object v11, v1, Lq8/J3;->Z:Lq8/Db;

    .line 771
    .line 772
    invoke-virtual {v11, v5}, Lq8/Db;->p0(Ljava/lang/Integer;)V

    .line 773
    .line 774
    .line 775
    :cond_39
    const-wide/32 v11, 0x140040

    .line 776
    .line 777
    .line 778
    and-long v11, v50, v11

    .line 779
    .line 780
    cmp-long v5, v11, v16

    .line 781
    .line 782
    if-eqz v5, :cond_3a

    .line 783
    .line 784
    iget-object v5, v1, Lq8/J3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 785
    .line 786
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 787
    .line 788
    .line 789
    move-result-object v11

    .line 790
    invoke-static {v5, v11, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 791
    .line 792
    .line 793
    iget-object v5, v1, Lq8/J3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 794
    .line 795
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 796
    .line 797
    .line 798
    move-result-object v11

    .line 799
    invoke-static {v5, v11, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 800
    .line 801
    .line 802
    iget-object v5, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 803
    .line 804
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 805
    .line 806
    .line 807
    move-result-object v11

    .line 808
    invoke-static {v5, v11, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 809
    .line 810
    .line 811
    iget-object v5, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 812
    .line 813
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 814
    .line 815
    .line 816
    move-result-object v11

    .line 817
    invoke-static {v5, v11, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 818
    .line 819
    .line 820
    iget-object v5, v1, Lq8/J3;->k0:Lcom/google/android/material/card/MaterialCardView;

    .line 821
    .line 822
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 823
    .line 824
    .line 825
    move-result-object v2

    .line 826
    invoke-static {v5, v8, v2}, Lq8/T1;->l(Lcom/google/android/material/card/MaterialCardView;Ljava/lang/Integer;Ljava/lang/Boolean;)V

    .line 827
    .line 828
    .line 829
    :cond_3a
    and-long v11, v50, v37

    .line 830
    .line 831
    cmp-long v2, v11, v16

    .line 832
    .line 833
    if-eqz v2, :cond_3b

    .line 834
    .line 835
    iget-object v2, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 836
    .line 837
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 838
    .line 839
    .line 840
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 841
    .line 842
    const/16 v2, 0x10

    .line 843
    .line 844
    if-lt v0, v2, :cond_3b

    .line 845
    .line 846
    iget-object v0, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 847
    .line 848
    invoke-virtual {v0, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 849
    .line 850
    .line 851
    :cond_3b
    and-long v7, v50, v32

    .line 852
    .line 853
    cmp-long v0, v7, v16

    .line 854
    .line 855
    if-eqz v0, :cond_3c

    .line 856
    .line 857
    iget-object v0, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 858
    .line 859
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 860
    .line 861
    .line 862
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 863
    .line 864
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 865
    .line 866
    invoke-virtual {v0, v9}, Landroid/view/View;->setVisibility(I)V

    .line 867
    .line 868
    .line 869
    iget-object v0, v1, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 870
    .line 871
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 872
    .line 873
    .line 874
    :cond_3c
    and-long v4, v50, v48

    .line 875
    .line 876
    cmp-long v0, v4, v16

    .line 877
    .line 878
    if-eqz v0, :cond_3e

    .line 879
    .line 880
    iget-object v0, v1, Lq8/J3;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 881
    .line 882
    if-eqz v10, :cond_3d

    .line 883
    .line 884
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 885
    .line 886
    .line 887
    move-result v2

    .line 888
    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 889
    .line 890
    .line 891
    move-result v4

    .line 892
    const/4 v5, 0x0

    .line 893
    invoke-virtual {v10, v5, v5, v2, v4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 894
    .line 895
    .line 896
    goto :goto_33

    .line 897
    :cond_3d
    const/4 v5, 0x0

    .line 898
    :goto_33
    invoke-virtual {v0}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 899
    .line 900
    .line 901
    move-result-object v2

    .line 902
    aget-object v4, v2, v5

    .line 903
    .line 904
    const/16 v18, 0x1

    .line 905
    .line 906
    aget-object v5, v2, v18

    .line 907
    .line 908
    const/4 v7, 0x3

    .line 909
    aget-object v2, v2, v7

    .line 910
    .line 911
    invoke-virtual {v0, v4, v5, v10, v2}, Lq/A;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 912
    .line 913
    .line 914
    iget-object v0, v1, Lq8/J3;->o0:Lq8/Rd;

    .line 915
    .line 916
    invoke-virtual {v0, v3}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 917
    .line 918
    .line 919
    :cond_3e
    and-long v2, v50, v34

    .line 920
    .line 921
    cmp-long v0, v2, v16

    .line 922
    .line 923
    if-eqz v0, :cond_3f

    .line 924
    .line 925
    iget-object v0, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 926
    .line 927
    invoke-static {v0, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 928
    .line 929
    .line 930
    iget-object v0, v1, Lq8/J3;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 931
    .line 932
    move/from16 v2, v27

    .line 933
    .line 934
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 935
    .line 936
    .line 937
    :cond_3f
    and-long v2, v50, v21

    .line 938
    .line 939
    cmp-long v0, v2, v16

    .line 940
    .line 941
    if-eqz v0, :cond_40

    .line 942
    .line 943
    iget-object v0, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 944
    .line 945
    move-object/from16 v12, v26

    .line 946
    .line 947
    invoke-static {v0, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 948
    .line 949
    .line 950
    iget-object v0, v1, Lq8/J3;->f0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 951
    .line 952
    move/from16 v4, v31

    .line 953
    .line 954
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 955
    .line 956
    .line 957
    :cond_40
    const-wide/32 v2, 0x100000

    .line 958
    .line 959
    .line 960
    and-long v2, v50, v2

    .line 961
    .line 962
    cmp-long v0, v2, v16

    .line 963
    .line 964
    if-eqz v0, :cond_41

    .line 965
    .line 966
    iget-object v0, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 967
    .line 968
    const/4 v5, 0x0

    .line 969
    invoke-virtual {v0, v5}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 970
    .line 971
    .line 972
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 973
    .line 974
    invoke-virtual {v0, v5}, Lq8/n1;->r0(Z)V

    .line 975
    .line 976
    .line 977
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 978
    .line 979
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 980
    .line 981
    invoke-virtual {v0, v2}, Lq8/n1;->p0(Ljava/lang/Boolean;)V

    .line 982
    .line 983
    .line 984
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 985
    .line 986
    invoke-virtual {v0, v5}, Lq8/t1;->q0(Z)V

    .line 987
    .line 988
    .line 989
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 990
    .line 991
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 992
    .line 993
    invoke-virtual {v0, v2}, Lq8/t1;->r0(Ljava/lang/Boolean;)V

    .line 994
    .line 995
    .line 996
    :cond_41
    if-eqz v19, :cond_42

    .line 997
    .line 998
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 999
    .line 1000
    move-object/from16 v18, v0

    .line 1001
    .line 1002
    check-cast v18, Lq8/w0;

    .line 1003
    .line 1004
    iget-object v0, v1, Lq8/J3;->g0:Lcom/apple/android/music/common/CustomImageView;

    .line 1005
    .line 1006
    sget-object v22, Lj7/a;->BOUNDED_BOX:Lj7/a;

    .line 1007
    .line 1008
    sget-object v23, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 1009
    .line 1010
    const/16 v21, 0x0

    .line 1011
    .line 1012
    const/16 v26, 0x0

    .line 1013
    .line 1014
    const/16 v27, 0x0

    .line 1015
    .line 1016
    const/16 v28, 0x0

    .line 1017
    .line 1018
    move-object/from16 v19, v0

    .line 1019
    .line 1020
    move-object/from16 v24, v42

    .line 1021
    .line 1022
    invoke-static/range {v18 .. v28}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1023
    .line 1024
    .line 1025
    :cond_42
    const-wide/32 v2, 0x100200

    .line 1026
    .line 1027
    .line 1028
    and-long v2, v50, v2

    .line 1029
    .line 1030
    cmp-long v0, v2, v16

    .line 1031
    .line 1032
    if-eqz v0, :cond_43

    .line 1033
    .line 1034
    iget-object v0, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1035
    .line 1036
    move-object/from16 v2, v43

    .line 1037
    .line 1038
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1039
    .line 1040
    .line 1041
    goto :goto_34

    .line 1042
    :cond_43
    move-object/from16 v2, v43

    .line 1043
    .line 1044
    :goto_34
    const-wide/32 v3, 0x100600

    .line 1045
    .line 1046
    .line 1047
    and-long v3, v50, v3

    .line 1048
    .line 1049
    cmp-long v0, v3, v16

    .line 1050
    .line 1051
    if-eqz v0, :cond_44

    .line 1052
    .line 1053
    iget-object v0, v1, Lq8/J3;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1054
    .line 1055
    move/from16 v3, v45

    .line 1056
    .line 1057
    invoke-static {v0, v3, v2}, Lq8/T1;->c(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1058
    .line 1059
    .line 1060
    :cond_44
    const-wide/32 v2, 0x100100

    .line 1061
    .line 1062
    .line 1063
    and-long v2, v50, v2

    .line 1064
    .line 1065
    cmp-long v0, v2, v16

    .line 1066
    .line 1067
    if-eqz v0, :cond_45

    .line 1068
    .line 1069
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 1070
    .line 1071
    move-object/from16 v2, v44

    .line 1072
    .line 1073
    invoke-virtual {v0, v2}, Lq8/n1;->o0(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;)V

    .line 1074
    .line 1075
    .line 1076
    :cond_45
    const-wide/32 v2, 0x100020

    .line 1077
    .line 1078
    .line 1079
    and-long v2, v50, v2

    .line 1080
    .line 1081
    cmp-long v0, v2, v16

    .line 1082
    .line 1083
    if-eqz v0, :cond_46

    .line 1084
    .line 1085
    iget-object v0, v1, Lq8/J3;->n0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1086
    .line 1087
    move/from16 v2, v39

    .line 1088
    .line 1089
    invoke-static {v0, v2}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 1090
    .line 1091
    .line 1092
    :cond_46
    and-long v2, v50, v29

    .line 1093
    .line 1094
    cmp-long v0, v2, v16

    .line 1095
    .line 1096
    if-eqz v0, :cond_47

    .line 1097
    .line 1098
    iget-object v0, v1, Lq8/J3;->p0:Landroid/view/TextureView;

    .line 1099
    .line 1100
    move/from16 v4, v36

    .line 1101
    .line 1102
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1103
    .line 1104
    .line 1105
    :cond_47
    iget-object v0, v1, Lq8/J3;->o0:Lq8/Rd;

    .line 1106
    .line 1107
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1108
    .line 1109
    .line 1110
    iget-object v0, v1, Lq8/J3;->Z:Lq8/Db;

    .line 1111
    .line 1112
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1113
    .line 1114
    .line 1115
    iget-object v0, v1, Lq8/J3;->m0:Lq8/t1;

    .line 1116
    .line 1117
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1118
    .line 1119
    .line 1120
    iget-object v0, v1, Lq8/J3;->l0:Lq8/n1;

    .line 1121
    .line 1122
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1123
    .line 1124
    .line 1125
    return-void

    .line 1126
    :catchall_0
    move-exception v0

    .line 1127
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1128
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/K3;->G0:J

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
    iput-wide v0, p0, Lq8/K3;->G0:J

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

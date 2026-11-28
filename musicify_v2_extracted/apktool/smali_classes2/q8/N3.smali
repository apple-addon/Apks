.class public final Lq8/N3;
.super Lq8/M3;
.source "MusicApp"


# static fields
.field public static final K0:Landroidx/databinding/ViewDataBinding$f;

.field public static final L0:Landroid/util/SparseIntArray;


# instance fields
.field public J0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x19

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/N3;->K0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "button_group_play_shuffle_buttons"

    .line 11
    .line 12
    const-string v2, "button_group_play_shuffle_action_buttons"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/16 v2, 0x10

    .line 19
    .line 20
    const/16 v3, 0x11

    .line 21
    .line 22
    filled-new-array {v2, v3}, [I

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const v3, 0x7f0d015f

    .line 27
    .line 28
    .line 29
    const v4, 0x7f0d015d

    .line 30
    .line 31
    .line 32
    filled-new-array {v3, v4}, [I

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 38
    .line 39
    .line 40
    const-string v1, "product_header_audio_badges"

    .line 41
    .line 42
    filled-new-array {v1}, [Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const/16 v2, 0xf

    .line 47
    .line 48
    filled-new-array {v2}, [I

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const v3, 0x7f0d04cb

    .line 53
    .line 54
    .line 55
    filled-new-array {v3}, [I

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const/16 v4, 0x8

    .line 60
    .line 61
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 62
    .line 63
    .line 64
    new-instance v0, Landroid/util/SparseIntArray;

    .line 65
    .line 66
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 67
    .line 68
    .line 69
    sput-object v0, Lq8/N3;->L0:Landroid/util/SparseIntArray;

    .line 70
    .line 71
    const v1, 0x7f0a0844

    .line 72
    .line 73
    .line 74
    const/16 v2, 0x12

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    const v1, 0x7f0a0845

    .line 80
    .line 81
    .line 82
    const/16 v2, 0x13

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 85
    .line 86
    .line 87
    const v1, 0x7f0a03bd

    .line 88
    .line 89
    .line 90
    const/16 v2, 0x14

    .line 91
    .line 92
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 93
    .line 94
    .line 95
    const v1, 0x7f0a03ba

    .line 96
    .line 97
    .line 98
    const/16 v2, 0x15

    .line 99
    .line 100
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 101
    .line 102
    .line 103
    const v1, 0x7f0a06c3

    .line 104
    .line 105
    .line 106
    const/16 v2, 0x16

    .line 107
    .line 108
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 109
    .line 110
    .line 111
    const v1, 0x7f0a0abc

    .line 112
    .line 113
    .line 114
    const/16 v2, 0x17

    .line 115
    .line 116
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 117
    .line 118
    .line 119
    const v1, 0x7f0a0ac0

    .line 120
    .line 121
    .line 122
    const/16 v2, 0x18

    .line 123
    .line 124
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 125
    .line 126
    .line 127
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
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 22
    .line 23
    const-wide/16 v1, 0x10

    .line 24
    .line 25
    or-long/2addr p1, v1

    .line 26
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    check-cast p3, Landroidx/lifecycle/H;

    .line 34
    .line 35
    if-nez p2, :cond_5

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_1
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 39
    .line 40
    const-wide/16 v1, 0x8

    .line 41
    .line 42
    or-long/2addr p1, v1

    .line 43
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 56
    .line 57
    const-wide/16 v1, 0x4

    .line 58
    .line 59
    or-long/2addr p1, v1

    .line 60
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    check-cast p3, Lq8/n1;

    .line 68
    .line 69
    if-nez p2, :cond_5

    .line 70
    .line 71
    monitor-enter p0

    .line 72
    :try_start_3
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 73
    .line 74
    const-wide/16 v1, 0x2

    .line 75
    .line 76
    or-long/2addr p1, v1

    .line 77
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 90
    .line 91
    const-wide/16 v1, 0x1

    .line 92
    .line 93
    or-long/2addr p1, v1

    .line 94
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    iget-object v0, p0, Lq8/M3;->X:Lq8/Db;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/M3;->o0:Lq8/t1;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lq8/M3;->n0:Lq8/n1;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x1ba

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
    iput-boolean p1, p0, Lq8/M3;->C0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x20

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0xfc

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
    iput-boolean p1, p0, Lq8/M3;->A0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x40

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x1a

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/M3;->E0:Ljava/lang/Integer;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x80

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x8c

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Float;

    .line 96
    .line 97
    iput-object p2, p0, Lq8/M3;->D0:Ljava/lang/Float;

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x100

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x131

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Ljava/lang/String;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/M3;->x0:Ljava/lang/String;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x200

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/4 v1, 0x7

    .line 146
    if-ne v1, p1, :cond_5

    .line 147
    .line 148
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 149
    .line 150
    iput-object p2, p0, Lq8/M3;->I0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 151
    .line 152
    monitor-enter p0

    .line 153
    :try_start_a
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 154
    .line 155
    const-wide/16 v2, 0x400

    .line 156
    .line 157
    or-long/2addr p1, v2

    .line 158
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x1b9

    .line 172
    .line 173
    if-ne v1, p1, :cond_6

    .line 174
    .line 175
    check-cast p2, Ljava/lang/String;

    .line 176
    .line 177
    iput-object p2, p0, Lq8/M3;->u0:Ljava/lang/String;

    .line 178
    .line 179
    monitor-enter p0

    .line 180
    :try_start_c
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 181
    .line 182
    const-wide/16 v2, 0x800

    .line 183
    .line 184
    or-long/2addr p1, v2

    .line 185
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0xe0

    .line 199
    .line 200
    if-ne v1, p1, :cond_7

    .line 201
    .line 202
    check-cast p2, Ljava/lang/Boolean;

    .line 203
    .line 204
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 205
    .line 206
    .line 207
    move-result p1

    .line 208
    iput-boolean p1, p0, Lq8/M3;->G0:Z

    .line 209
    .line 210
    monitor-enter p0

    .line 211
    :try_start_e
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 212
    .line 213
    const-wide/16 v2, 0x1000

    .line 214
    .line 215
    or-long/2addr p1, v2

    .line 216
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 217
    .line 218
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 219
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 223
    .line 224
    .line 225
    return v0

    .line 226
    :catchall_7
    move-exception p1

    .line 227
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 228
    throw p1

    .line 229
    :cond_7
    const/16 v1, 0x1cc

    .line 230
    .line 231
    if-ne v1, p1, :cond_8

    .line 232
    .line 233
    check-cast p2, Ljava/lang/String;

    .line 234
    .line 235
    iput-object p2, p0, Lq8/M3;->s0:Ljava/lang/String;

    .line 236
    .line 237
    monitor-enter p0

    .line 238
    :try_start_10
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 239
    .line 240
    const-wide/16 v2, 0x2000

    .line 241
    .line 242
    or-long/2addr p1, v2

    .line 243
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 244
    .line 245
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 246
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 250
    .line 251
    .line 252
    return v0

    .line 253
    :catchall_8
    move-exception p1

    .line 254
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 255
    throw p1

    .line 256
    :cond_8
    const/16 v1, 0xcd

    .line 257
    .line 258
    if-ne v1, p1, :cond_9

    .line 259
    .line 260
    check-cast p2, Ljava/lang/Boolean;

    .line 261
    .line 262
    iput-object p2, p0, Lq8/M3;->z0:Ljava/lang/Boolean;

    .line 263
    .line 264
    monitor-enter p0

    .line 265
    :try_start_12
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 266
    .line 267
    const-wide/16 v2, 0x4000

    .line 268
    .line 269
    or-long/2addr p1, v2

    .line 270
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 271
    .line 272
    monitor-exit p0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 273
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 277
    .line 278
    .line 279
    return v0

    .line 280
    :catchall_9
    move-exception p1

    .line 281
    :try_start_13
    monitor-exit p0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 282
    throw p1

    .line 283
    :cond_9
    const/16 v1, 0x8b

    .line 284
    .line 285
    if-ne v1, p1, :cond_a

    .line 286
    .line 287
    check-cast p2, Ljava/lang/Integer;

    .line 288
    .line 289
    iput-object p2, p0, Lq8/M3;->F0:Ljava/lang/Integer;

    .line 290
    .line 291
    monitor-enter p0

    .line 292
    :try_start_14
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 293
    .line 294
    const-wide/32 v2, 0x8000

    .line 295
    .line 296
    .line 297
    or-long/2addr p1, v2

    .line 298
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x20

    .line 312
    .line 313
    if-ne v1, p1, :cond_b

    .line 314
    .line 315
    check-cast p2, Ljava/lang/Integer;

    .line 316
    .line 317
    iput-object p2, p0, Lq8/M3;->y0:Ljava/lang/Integer;

    .line 318
    .line 319
    monitor-enter p0

    .line 320
    :try_start_16
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 321
    .line 322
    const-wide/32 v2, 0x10000

    .line 323
    .line 324
    .line 325
    or-long/2addr p1, v2

    .line 326
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 327
    .line 328
    monitor-exit p0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_b

    .line 329
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 333
    .line 334
    .line 335
    return v0

    .line 336
    :catchall_b
    move-exception p1

    .line 337
    :try_start_17
    monitor-exit p0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_b

    .line 338
    throw p1

    .line 339
    :cond_b
    const/16 v1, 0x6c

    .line 340
    .line 341
    if-ne v1, p1, :cond_c

    .line 342
    .line 343
    check-cast p2, Ljava/lang/String;

    .line 344
    .line 345
    iput-object p2, p0, Lq8/M3;->w0:Ljava/lang/String;

    .line 346
    .line 347
    monitor-enter p0

    .line 348
    :try_start_18
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 349
    .line 350
    const-wide/32 v2, 0x20000

    .line 351
    .line 352
    .line 353
    or-long/2addr p1, v2

    .line 354
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 355
    .line 356
    monitor-exit p0
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    .line 357
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 361
    .line 362
    .line 363
    return v0

    .line 364
    :catchall_c
    move-exception p1

    .line 365
    :try_start_19
    monitor-exit p0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_c

    .line 366
    throw p1

    .line 367
    :cond_c
    const/16 v1, 0x1a8

    .line 368
    .line 369
    if-ne v1, p1, :cond_d

    .line 370
    .line 371
    check-cast p2, Ljava/lang/String;

    .line 372
    .line 373
    iput-object p2, p0, Lq8/M3;->v0:Ljava/lang/String;

    .line 374
    .line 375
    monitor-enter p0

    .line 376
    :try_start_1a
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 377
    .line 378
    const-wide/32 v2, 0x40000

    .line 379
    .line 380
    .line 381
    or-long/2addr p1, v2

    .line 382
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x143

    .line 396
    .line 397
    if-ne v1, p1, :cond_e

    .line 398
    .line 399
    check-cast p2, Ljava/lang/Integer;

    .line 400
    .line 401
    iput-object p2, p0, Lq8/M3;->H0:Ljava/lang/Integer;

    .line 402
    .line 403
    monitor-enter p0

    .line 404
    :try_start_1c
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 405
    .line 406
    const-wide/32 v2, 0x80000

    .line 407
    .line 408
    .line 409
    or-long/2addr p1, v2

    .line 410
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x1a2

    .line 424
    .line 425
    if-ne v1, p1, :cond_f

    .line 426
    .line 427
    check-cast p2, Landroidx/lifecycle/H;

    .line 428
    .line 429
    const/4 p1, 0x3

    .line 430
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 431
    .line 432
    .line 433
    iput-object p2, p0, Lq8/M3;->r0:Landroidx/lifecycle/H;

    .line 434
    .line 435
    monitor-enter p0

    .line 436
    :try_start_1e
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 437
    .line 438
    const-wide/16 v2, 0x8

    .line 439
    .line 440
    or-long/2addr p1, v2

    .line 441
    iput-wide p1, p0, Lq8/N3;->J0:J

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
    const/16 v1, 0x83

    .line 455
    .line 456
    if-ne v1, p1, :cond_10

    .line 457
    .line 458
    check-cast p2, Ljava/lang/Integer;

    .line 459
    .line 460
    iput-object p2, p0, Lq8/M3;->t0:Ljava/lang/Integer;

    .line 461
    .line 462
    monitor-enter p0

    .line 463
    :try_start_20
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 464
    .line 465
    const-wide/32 v2, 0x100000

    .line 466
    .line 467
    .line 468
    or-long/2addr p1, v2

    .line 469
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 470
    .line 471
    monitor-exit p0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_10

    .line 472
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 476
    .line 477
    .line 478
    return v0

    .line 479
    :catchall_10
    move-exception p1

    .line 480
    :try_start_21
    monitor-exit p0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_10

    .line 481
    throw p1

    .line 482
    :cond_10
    const/16 v1, 0xd3

    .line 483
    .line 484
    if-ne v1, p1, :cond_11

    .line 485
    .line 486
    check-cast p2, Ljava/lang/Boolean;

    .line 487
    .line 488
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 489
    .line 490
    .line 491
    move-result p1

    .line 492
    iput-boolean p1, p0, Lq8/M3;->B0:Z

    .line 493
    .line 494
    monitor-enter p0

    .line 495
    :try_start_22
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 496
    .line 497
    const-wide/32 v2, 0x200000

    .line 498
    .line 499
    .line 500
    or-long/2addr p1, v2

    .line 501
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 502
    .line 503
    monitor-exit p0
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_11

    .line 504
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 505
    .line 506
    .line 507
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 508
    .line 509
    .line 510
    return v0

    .line 511
    :catchall_11
    move-exception p1

    .line 512
    :try_start_23
    monitor-exit p0
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_11

    .line 513
    throw p1

    .line 514
    :cond_11
    const/16 v1, 0xbf

    .line 515
    .line 516
    if-ne v1, p1, :cond_12

    .line 517
    .line 518
    check-cast p2, Landroidx/lifecycle/H;

    .line 519
    .line 520
    const/4 p1, 0x4

    .line 521
    invoke-virtual {p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 522
    .line 523
    .line 524
    iput-object p2, p0, Lq8/M3;->q0:Landroidx/lifecycle/H;

    .line 525
    .line 526
    monitor-enter p0

    .line 527
    :try_start_24
    iget-wide p1, p0, Lq8/N3;->J0:J

    .line 528
    .line 529
    const-wide/16 v2, 0x10

    .line 530
    .line 531
    or-long/2addr p1, v2

    .line 532
    iput-wide p1, p0, Lq8/N3;->J0:J

    .line 533
    .line 534
    monitor-exit p0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_12

    .line 535
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 536
    .line 537
    .line 538
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 539
    .line 540
    .line 541
    return v0

    .line 542
    :catchall_12
    move-exception p1

    .line 543
    :try_start_25
    monitor-exit p0
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_12

    .line 544
    throw p1

    .line 545
    :cond_12
    const/4 p0, 0x0

    .line 546
    return p0
.end method

.method public final l()V
    .locals 66

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/N3;->J0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/N3;->J0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v6, v1, Lq8/M3;->C0:Z

    .line 12
    .line 13
    iget-boolean v7, v1, Lq8/M3;->A0:Z

    .line 14
    .line 15
    iget-object v8, v1, Lq8/M3;->E0:Ljava/lang/Integer;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/M3;->D0:Ljava/lang/Float;

    .line 18
    .line 19
    iget-object v10, v1, Lq8/M3;->x0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v11, v1, Lq8/M3;->I0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 22
    .line 23
    iget-object v12, v1, Lq8/M3;->u0:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v13, v1, Lq8/M3;->G0:Z

    .line 26
    .line 27
    iget-object v14, v1, Lq8/M3;->s0:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v15, v1, Lq8/M3;->z0:Ljava/lang/Boolean;

    .line 30
    .line 31
    move-wide/from16 v16, v4

    .line 32
    .line 33
    iget-object v4, v1, Lq8/M3;->F0:Ljava/lang/Integer;

    .line 34
    .line 35
    iget-object v5, v1, Lq8/M3;->y0:Ljava/lang/Integer;

    .line 36
    .line 37
    const/16 v18, 0x1

    .line 38
    .line 39
    iget-object v0, v1, Lq8/M3;->w0:Ljava/lang/String;

    .line 40
    .line 41
    move-wide/from16 v19, v2

    .line 42
    .line 43
    iget-object v2, v1, Lq8/M3;->v0:Ljava/lang/String;

    .line 44
    .line 45
    iget-object v3, v1, Lq8/M3;->H0:Ljava/lang/Integer;

    .line 46
    .line 47
    move-object/from16 v29, v3

    .line 48
    .line 49
    iget-object v3, v1, Lq8/M3;->r0:Landroidx/lifecycle/H;

    .line 50
    .line 51
    move-object/from16 v21, v3

    .line 52
    .line 53
    iget-object v3, v1, Lq8/M3;->t0:Ljava/lang/Integer;

    .line 54
    .line 55
    move-object/from16 v22, v3

    .line 56
    .line 57
    iget-boolean v3, v1, Lq8/M3;->B0:Z

    .line 58
    .line 59
    move-object/from16 v23, v4

    .line 60
    .line 61
    iget-object v4, v1, Lq8/M3;->q0:Landroidx/lifecycle/H;

    .line 62
    .line 63
    const-wide/32 v24, 0x400020

    .line 64
    .line 65
    .line 66
    and-long v26, v19, v24

    .line 67
    .line 68
    cmp-long v26, v26, v16

    .line 69
    .line 70
    move-object/from16 v27, v4

    .line 71
    .line 72
    if-eqz v26, :cond_2

    .line 73
    .line 74
    if-eqz v26, :cond_1

    .line 75
    .line 76
    if-eqz v6, :cond_0

    .line 77
    .line 78
    const-wide v30, 0x10000000000L

    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    :goto_0
    or-long v19, v19, v30

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_0
    const-wide v30, 0x8000000000L

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 93
    .line 94
    const/4 v6, 0x4

    .line 95
    goto :goto_2

    .line 96
    :cond_2
    const/4 v6, 0x0

    .line 97
    :goto_2
    const-wide/32 v30, 0x600080

    .line 98
    .line 99
    .line 100
    and-long v32, v19, v30

    .line 101
    .line 102
    cmp-long v26, v32, v16

    .line 103
    .line 104
    const-wide/32 v32, 0x600000

    .line 105
    .line 106
    .line 107
    if-eqz v26, :cond_6

    .line 108
    .line 109
    and-long v34, v19, v32

    .line 110
    .line 111
    cmp-long v26, v34, v16

    .line 112
    .line 113
    if-eqz v26, :cond_4

    .line 114
    .line 115
    if-eqz v3, :cond_3

    .line 116
    .line 117
    const-wide v34, 0x100000000L

    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    :goto_3
    or-long v19, v19, v34

    .line 123
    .line 124
    goto :goto_4

    .line 125
    :cond_3
    const-wide v34, 0x80000000L

    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_4
    :goto_4
    and-long v34, v19, v32

    .line 132
    .line 133
    cmp-long v26, v34, v16

    .line 134
    .line 135
    if-eqz v26, :cond_6

    .line 136
    .line 137
    if-eqz v3, :cond_5

    .line 138
    .line 139
    iget-object v4, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 140
    .line 141
    move-object/from16 v28, v10

    .line 142
    .line 143
    const v10, 0x7f060461

    .line 144
    .line 145
    .line 146
    :goto_5
    invoke-static {v4, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 147
    .line 148
    .line 149
    move-result v4

    .line 150
    goto :goto_6

    .line 151
    :cond_5
    move-object/from16 v28, v10

    .line 152
    .line 153
    iget-object v4, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 154
    .line 155
    const v10, 0x7f060046

    .line 156
    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_6
    move-object/from16 v28, v10

    .line 160
    .line 161
    const/4 v4, 0x0

    .line 162
    :goto_6
    const-wide/32 v34, 0x400200

    .line 163
    .line 164
    .line 165
    and-long v36, v19, v34

    .line 166
    .line 167
    cmp-long v10, v36, v16

    .line 168
    .line 169
    const/16 v36, 0x8

    .line 170
    .line 171
    if-eqz v10, :cond_b

    .line 172
    .line 173
    if-nez v28, :cond_7

    .line 174
    .line 175
    move/from16 v37, v18

    .line 176
    .line 177
    goto :goto_7

    .line 178
    :cond_7
    const/16 v37, 0x0

    .line 179
    .line 180
    :goto_7
    if-eqz v10, :cond_9

    .line 181
    .line 182
    if-eqz v37, :cond_8

    .line 183
    .line 184
    const-wide v38, 0x41000000000L

    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    :goto_8
    or-long v19, v19, v38

    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_8
    const-wide v38, 0x20800000000L

    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    goto :goto_8

    .line 198
    :cond_9
    :goto_9
    if-eqz v37, :cond_a

    .line 199
    .line 200
    move/from16 v10, v36

    .line 201
    .line 202
    goto :goto_a

    .line 203
    :cond_a
    const/4 v10, 0x0

    .line 204
    goto :goto_a

    .line 205
    :cond_b
    const/4 v10, 0x0

    .line 206
    const/16 v37, 0x0

    .line 207
    .line 208
    :goto_a
    const-wide/32 v38, 0x400000

    .line 209
    .line 210
    .line 211
    and-long v40, v19, v38

    .line 212
    .line 213
    cmp-long v40, v40, v16

    .line 214
    .line 215
    if-eqz v40, :cond_d

    .line 216
    .line 217
    if-eqz v40, :cond_d

    .line 218
    .line 219
    sget-object v40, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 220
    .line 221
    sget-object v40, Lja/c;->X:Lai/t;

    .line 222
    .line 223
    invoke-virtual/range {v40 .. v40}, Lai/t;->getValue()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v40

    .line 227
    check-cast v40, LQj/x0;

    .line 228
    .line 229
    invoke-interface/range {v40 .. v40}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v40

    .line 233
    check-cast v40, Ljava/lang/Boolean;

    .line 234
    .line 235
    invoke-virtual/range {v40 .. v40}, Ljava/lang/Boolean;->booleanValue()Z

    .line 236
    .line 237
    .line 238
    move-result v40

    .line 239
    if-eqz v40, :cond_c

    .line 240
    .line 241
    const-wide v40, 0x4000000000L

    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    :goto_b
    or-long v19, v19, v40

    .line 247
    .line 248
    goto :goto_c

    .line 249
    :cond_c
    const-wide v40, 0x2000000000L

    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    goto :goto_b

    .line 255
    :cond_d
    :goto_c
    const-wide/32 v40, 0x402000

    .line 256
    .line 257
    .line 258
    and-long v42, v19, v40

    .line 259
    .line 260
    cmp-long v42, v42, v16

    .line 261
    .line 262
    if-eqz v42, :cond_10

    .line 263
    .line 264
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 265
    .line 266
    .line 267
    move-result v14

    .line 268
    if-eqz v42, :cond_f

    .line 269
    .line 270
    if-eqz v14, :cond_e

    .line 271
    .line 272
    const-wide/32 v42, 0x10000000

    .line 273
    .line 274
    .line 275
    :goto_d
    or-long v19, v19, v42

    .line 276
    .line 277
    goto :goto_e

    .line 278
    :cond_e
    const-wide/32 v42, 0x8000000

    .line 279
    .line 280
    .line 281
    goto :goto_d

    .line 282
    :cond_f
    :goto_e
    if-eqz v14, :cond_10

    .line 283
    .line 284
    move/from16 v14, v36

    .line 285
    .line 286
    goto :goto_f

    .line 287
    :cond_10
    const/4 v14, 0x0

    .line 288
    :goto_f
    const-wide/32 v42, 0x404000

    .line 289
    .line 290
    .line 291
    and-long v44, v19, v42

    .line 292
    .line 293
    cmp-long v44, v44, v16

    .line 294
    .line 295
    if-eqz v44, :cond_15

    .line 296
    .line 297
    invoke-static {v15}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 298
    .line 299
    .line 300
    move-result v15

    .line 301
    if-eqz v44, :cond_12

    .line 302
    .line 303
    if-eqz v15, :cond_11

    .line 304
    .line 305
    const-wide v44, 0x400040000000L

    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    :goto_10
    or-long v19, v19, v44

    .line 311
    .line 312
    goto :goto_11

    .line 313
    :cond_11
    const-wide v44, 0x200020000000L

    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    goto :goto_10

    .line 319
    :cond_12
    :goto_11
    xor-int/lit8 v44, v15, 0x1

    .line 320
    .line 321
    if-eqz v15, :cond_13

    .line 322
    .line 323
    move/from16 v45, v36

    .line 324
    .line 325
    goto :goto_12

    .line 326
    :cond_13
    const/16 v45, 0x0

    .line 327
    .line 328
    :goto_12
    if-eqz v15, :cond_14

    .line 329
    .line 330
    const/4 v15, 0x0

    .line 331
    goto :goto_13

    .line 332
    :cond_14
    move/from16 v15, v36

    .line 333
    .line 334
    :goto_13
    move/from16 v65, v44

    .line 335
    .line 336
    move/from16 v44, v4

    .line 337
    .line 338
    move/from16 v4, v65

    .line 339
    .line 340
    move/from16 v65, v45

    .line 341
    .line 342
    move/from16 v45, v7

    .line 343
    .line 344
    move/from16 v7, v65

    .line 345
    .line 346
    goto :goto_14

    .line 347
    :cond_15
    move/from16 v44, v4

    .line 348
    .line 349
    move/from16 v45, v7

    .line 350
    .line 351
    const/4 v4, 0x0

    .line 352
    const/4 v7, 0x0

    .line 353
    const/4 v15, 0x0

    .line 354
    :goto_14
    const-wide/32 v46, 0x408080

    .line 355
    .line 356
    .line 357
    and-long v48, v19, v46

    .line 358
    .line 359
    cmp-long v48, v48, v16

    .line 360
    .line 361
    if-eqz v48, :cond_18

    .line 362
    .line 363
    if-eqz v23, :cond_16

    .line 364
    .line 365
    move/from16 v49, v18

    .line 366
    .line 367
    goto :goto_15

    .line 368
    :cond_16
    const/16 v49, 0x0

    .line 369
    .line 370
    :goto_15
    if-eqz v48, :cond_19

    .line 371
    .line 372
    if-eqz v49, :cond_17

    .line 373
    .line 374
    const-wide/32 v50, 0x1000000

    .line 375
    .line 376
    .line 377
    :goto_16
    or-long v19, v19, v50

    .line 378
    .line 379
    goto :goto_17

    .line 380
    :cond_17
    const-wide/32 v50, 0x800000

    .line 381
    .line 382
    .line 383
    goto :goto_16

    .line 384
    :cond_18
    const/16 v49, 0x0

    .line 385
    .line 386
    :cond_19
    :goto_17
    const-wide/32 v50, 0x420000

    .line 387
    .line 388
    .line 389
    and-long v52, v19, v50

    .line 390
    .line 391
    cmp-long v48, v52, v16

    .line 392
    .line 393
    if-eqz v48, :cond_1e

    .line 394
    .line 395
    if-nez v0, :cond_1a

    .line 396
    .line 397
    move/from16 v52, v18

    .line 398
    .line 399
    goto :goto_18

    .line 400
    :cond_1a
    const/16 v52, 0x0

    .line 401
    .line 402
    :goto_18
    if-eqz v48, :cond_1c

    .line 403
    .line 404
    if-eqz v52, :cond_1b

    .line 405
    .line 406
    const-wide v53, 0x400000000L

    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    :goto_19
    or-long v19, v19, v53

    .line 412
    .line 413
    goto :goto_1a

    .line 414
    :cond_1b
    const-wide v53, 0x200000000L

    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    goto :goto_19

    .line 420
    :cond_1c
    :goto_1a
    if-eqz v52, :cond_1d

    .line 421
    .line 422
    move/from16 v48, v36

    .line 423
    .line 424
    goto :goto_1b

    .line 425
    :cond_1d
    const/16 v48, 0x0

    .line 426
    .line 427
    :goto_1b
    move/from16 v65, v48

    .line 428
    .line 429
    move-object/from16 v48, v11

    .line 430
    .line 431
    move/from16 v11, v65

    .line 432
    .line 433
    goto :goto_1c

    .line 434
    :cond_1e
    move-object/from16 v48, v11

    .line 435
    .line 436
    const/4 v11, 0x0

    .line 437
    :goto_1c
    const-wide/32 v52, 0x440000

    .line 438
    .line 439
    .line 440
    and-long v54, v19, v52

    .line 441
    .line 442
    cmp-long v54, v54, v16

    .line 443
    .line 444
    if-eqz v54, :cond_23

    .line 445
    .line 446
    if-nez v2, :cond_1f

    .line 447
    .line 448
    move/from16 v55, v18

    .line 449
    .line 450
    goto :goto_1d

    .line 451
    :cond_1f
    const/16 v55, 0x0

    .line 452
    .line 453
    :goto_1d
    if-eqz v54, :cond_21

    .line 454
    .line 455
    if-eqz v55, :cond_20

    .line 456
    .line 457
    const-wide/32 v56, 0x4000000

    .line 458
    .line 459
    .line 460
    :goto_1e
    or-long v19, v19, v56

    .line 461
    .line 462
    goto :goto_1f

    .line 463
    :cond_20
    const-wide/32 v56, 0x2000000

    .line 464
    .line 465
    .line 466
    goto :goto_1e

    .line 467
    :cond_21
    :goto_1f
    if-eqz v55, :cond_22

    .line 468
    .line 469
    const/16 v54, 0x2

    .line 470
    .line 471
    goto :goto_20

    .line 472
    :cond_22
    move/from16 v54, v18

    .line 473
    .line 474
    :goto_20
    move/from16 v65, v54

    .line 475
    .line 476
    move/from16 v54, v14

    .line 477
    .line 478
    move/from16 v14, v65

    .line 479
    .line 480
    goto :goto_21

    .line 481
    :cond_23
    move/from16 v54, v14

    .line 482
    .line 483
    const/4 v14, 0x0

    .line 484
    :goto_21
    const-wide/32 v55, 0x580010

    .line 485
    .line 486
    .line 487
    and-long v57, v19, v55

    .line 488
    .line 489
    cmp-long v57, v57, v16

    .line 490
    .line 491
    const-wide v58, 0x100000000000L

    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    move-object/from16 v60, v9

    .line 497
    .line 498
    if-eqz v57, :cond_29

    .line 499
    .line 500
    invoke-static/range {v22 .. v22}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 501
    .line 502
    .line 503
    move-result v22

    .line 504
    if-eqz v27, :cond_24

    .line 505
    .line 506
    invoke-virtual/range {v27 .. v27}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v27

    .line 510
    check-cast v27, [Ljava/lang/String;

    .line 511
    .line 512
    move-object/from16 v9, v27

    .line 513
    .line 514
    goto :goto_22

    .line 515
    :cond_24
    const/4 v9, 0x0

    .line 516
    :goto_22
    move/from16 v61, v13

    .line 517
    .line 518
    if-eqz v9, :cond_25

    .line 519
    .line 520
    array-length v13, v9

    .line 521
    :goto_23
    move-object/from16 v62, v9

    .line 522
    .line 523
    move/from16 v9, v18

    .line 524
    .line 525
    goto :goto_24

    .line 526
    :cond_25
    const/4 v13, 0x0

    .line 527
    goto :goto_23

    .line 528
    :goto_24
    if-ne v13, v9, :cond_26

    .line 529
    .line 530
    const/4 v9, 0x1

    .line 531
    goto :goto_25

    .line 532
    :cond_26
    const/4 v9, 0x0

    .line 533
    :goto_25
    if-eqz v57, :cond_27

    .line 534
    .line 535
    if-eqz v9, :cond_28

    .line 536
    .line 537
    or-long v19, v19, v58

    .line 538
    .line 539
    :cond_27
    :goto_26
    move v13, v9

    .line 540
    move-object/from16 v9, v62

    .line 541
    .line 542
    goto :goto_27

    .line 543
    :cond_28
    const-wide v63, 0x80000000000L

    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    or-long v19, v19, v63

    .line 549
    .line 550
    goto :goto_26

    .line 551
    :cond_29
    move/from16 v61, v13

    .line 552
    .line 553
    const/4 v9, 0x0

    .line 554
    const/4 v13, 0x0

    .line 555
    const/16 v22, 0x0

    .line 556
    .line 557
    :goto_27
    const-wide/32 v62, 0x400008

    .line 558
    .line 559
    .line 560
    and-long v62, v19, v62

    .line 561
    .line 562
    cmp-long v57, v62, v16

    .line 563
    .line 564
    if-eqz v57, :cond_2b

    .line 565
    .line 566
    if-eqz v21, :cond_2a

    .line 567
    .line 568
    invoke-virtual/range {v21 .. v21}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v21

    .line 572
    check-cast v21, Ljava/lang/Integer;

    .line 573
    .line 574
    goto :goto_28

    .line 575
    :cond_2a
    const/16 v21, 0x0

    .line 576
    .line 577
    :goto_28
    invoke-static/range {v21 .. v21}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 578
    .line 579
    .line 580
    move-result v21

    .line 581
    move/from16 v65, v21

    .line 582
    .line 583
    move-object/from16 v21, v9

    .line 584
    .line 585
    move/from16 v9, v65

    .line 586
    .line 587
    goto :goto_29

    .line 588
    :cond_2b
    move-object/from16 v21, v9

    .line 589
    .line 590
    const/4 v9, 0x0

    .line 591
    :goto_29
    and-long v58, v19, v58

    .line 592
    .line 593
    cmp-long v58, v58, v16

    .line 594
    .line 595
    if-eqz v58, :cond_2c

    .line 596
    .line 597
    if-eqz v21, :cond_2c

    .line 598
    .line 599
    invoke-static/range {v21 .. v21}, Landroidx/databinding/ViewDataBinding;->r([Ljava/lang/Object;)Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v21

    .line 603
    check-cast v21, Ljava/lang/String;

    .line 604
    .line 605
    goto :goto_2a

    .line 606
    :cond_2c
    const/16 v21, 0x0

    .line 607
    .line 608
    :goto_2a
    and-long v34, v19, v34

    .line 609
    .line 610
    cmp-long v34, v34, v16

    .line 611
    .line 612
    if-eqz v34, :cond_2e

    .line 613
    .line 614
    if-eqz v37, :cond_2d

    .line 615
    .line 616
    const-string v28, ""

    .line 617
    .line 618
    :cond_2d
    invoke-static/range {v28 .. v28}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 619
    .line 620
    .line 621
    move-result-object v28

    .line 622
    move-object/from16 v65, v28

    .line 623
    .line 624
    move/from16 v28, v13

    .line 625
    .line 626
    move-object/from16 v13, v65

    .line 627
    .line 628
    goto :goto_2b

    .line 629
    :cond_2e
    move/from16 v28, v13

    .line 630
    .line 631
    const/4 v13, 0x0

    .line 632
    :goto_2b
    and-long v46, v19, v46

    .line 633
    .line 634
    cmp-long v35, v46, v16

    .line 635
    .line 636
    if-eqz v35, :cond_30

    .line 637
    .line 638
    if-eqz v49, :cond_2f

    .line 639
    .line 640
    goto :goto_2c

    .line 641
    :cond_2f
    move-object/from16 v23, v8

    .line 642
    .line 643
    goto :goto_2c

    .line 644
    :cond_30
    const/16 v23, 0x0

    .line 645
    .line 646
    :goto_2c
    and-long v46, v19, v55

    .line 647
    .line 648
    cmp-long v37, v46, v16

    .line 649
    .line 650
    if-eqz v37, :cond_31

    .line 651
    .line 652
    if-eqz v28, :cond_31

    .line 653
    .line 654
    goto :goto_2d

    .line 655
    :cond_31
    const/16 v21, 0x0

    .line 656
    .line 657
    :goto_2d
    and-long v32, v19, v32

    .line 658
    .line 659
    cmp-long v28, v32, v16

    .line 660
    .line 661
    if-eqz v28, :cond_32

    .line 662
    .line 663
    move/from16 v32, v9

    .line 664
    .line 665
    iget-object v9, v1, Lq8/M3;->X:Lq8/Db;

    .line 666
    .line 667
    move-object/from16 v33, v12

    .line 668
    .line 669
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 670
    .line 671
    .line 672
    move-result-object v12

    .line 673
    invoke-virtual {v9, v12}, Lq8/Db;->q0(Ljava/lang/Boolean;)V

    .line 674
    .line 675
    .line 676
    iget-object v9, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 677
    .line 678
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 679
    .line 680
    .line 681
    move-result-object v12

    .line 682
    invoke-static {v9, v12}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 683
    .line 684
    .line 685
    iget-object v9, v1, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 686
    .line 687
    invoke-virtual {v9, v3}, Lcom/apple/android/music/common/views/EditorsTextParagraph;->setDarkBg(Z)V

    .line 688
    .line 689
    .line 690
    iget-object v9, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 691
    .line 692
    invoke-static/range {v44 .. v44}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 693
    .line 694
    .line 695
    move-result-object v12

    .line 696
    move/from16 v28, v3

    .line 697
    .line 698
    const/4 v3, 0x0

    .line 699
    invoke-static {v9, v3, v3, v12}, Lq8/T1;->p(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V

    .line 700
    .line 701
    .line 702
    iget-object v3, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 703
    .line 704
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 705
    .line 706
    .line 707
    move-result-object v9

    .line 708
    invoke-static {v3, v9}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 709
    .line 710
    .line 711
    iget-object v3, v1, Lq8/M3;->h0:Landroid/view/View;

    .line 712
    .line 713
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 714
    .line 715
    .line 716
    move-result-object v9

    .line 717
    invoke-static {v3, v9}, Lq8/T1;->i(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 718
    .line 719
    .line 720
    iget-object v3, v1, Lq8/M3;->n0:Lq8/n1;

    .line 721
    .line 722
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 723
    .line 724
    .line 725
    move-result-object v9

    .line 726
    invoke-virtual {v3, v9}, Lq8/n1;->q0(Ljava/lang/Boolean;)V

    .line 727
    .line 728
    .line 729
    iget-object v3, v1, Lq8/M3;->o0:Lq8/t1;

    .line 730
    .line 731
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 732
    .line 733
    .line 734
    move-result-object v9

    .line 735
    invoke-virtual {v3, v9}, Lq8/t1;->p0(Ljava/lang/Boolean;)V

    .line 736
    .line 737
    .line 738
    goto :goto_2e

    .line 739
    :cond_32
    move/from16 v28, v3

    .line 740
    .line 741
    move/from16 v32, v9

    .line 742
    .line 743
    move-object/from16 v33, v12

    .line 744
    .line 745
    :goto_2e
    const-wide/32 v46, 0x400080

    .line 746
    .line 747
    .line 748
    and-long v46, v19, v46

    .line 749
    .line 750
    cmp-long v3, v46, v16

    .line 751
    .line 752
    if-eqz v3, :cond_33

    .line 753
    .line 754
    iget-object v3, v1, Lq8/M3;->X:Lq8/Db;

    .line 755
    .line 756
    invoke-virtual {v3, v8}, Lq8/Db;->o0(Ljava/lang/Integer;)V

    .line 757
    .line 758
    .line 759
    :cond_33
    const-wide/32 v46, 0x410000

    .line 760
    .line 761
    .line 762
    and-long v46, v19, v46

    .line 763
    .line 764
    cmp-long v3, v46, v16

    .line 765
    .line 766
    if-eqz v3, :cond_34

    .line 767
    .line 768
    iget-object v3, v1, Lq8/M3;->X:Lq8/Db;

    .line 769
    .line 770
    invoke-virtual {v3, v5}, Lq8/Db;->p0(Ljava/lang/Integer;)V

    .line 771
    .line 772
    .line 773
    :cond_34
    and-long v30, v19, v30

    .line 774
    .line 775
    cmp-long v3, v30, v16

    .line 776
    .line 777
    if-eqz v3, :cond_35

    .line 778
    .line 779
    iget-object v3, v1, Lq8/M3;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 780
    .line 781
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 782
    .line 783
    .line 784
    move-result-object v5

    .line 785
    invoke-static {v3, v5, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 786
    .line 787
    .line 788
    iget-object v3, v1, Lq8/M3;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 789
    .line 790
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 791
    .line 792
    .line 793
    move-result-object v5

    .line 794
    invoke-static {v3, v5, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 795
    .line 796
    .line 797
    iget-object v3, v1, Lq8/M3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 798
    .line 799
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 800
    .line 801
    .line 802
    move-result-object v5

    .line 803
    invoke-static {v3, v5, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 804
    .line 805
    .line 806
    iget-object v3, v1, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 807
    .line 808
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 809
    .line 810
    .line 811
    move-result-object v5

    .line 812
    invoke-static {v3, v5, v8}, Lq8/T1;->k(Landroid/widget/TextView;Ljava/lang/Boolean;Ljava/lang/Integer;)V

    .line 813
    .line 814
    .line 815
    :cond_35
    and-long v8, v19, v52

    .line 816
    .line 817
    cmp-long v3, v8, v16

    .line 818
    .line 819
    if-eqz v3, :cond_37

    .line 820
    .line 821
    sget v3, Landroidx/databinding/ViewDataBinding;->L:I

    .line 822
    .line 823
    const/16 v5, 0x10

    .line 824
    .line 825
    if-lt v3, v5, :cond_36

    .line 826
    .line 827
    iget-object v3, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 828
    .line 829
    invoke-virtual {v3, v14}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 830
    .line 831
    .line 832
    :cond_36
    iget-object v3, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 833
    .line 834
    invoke-static {v3, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 835
    .line 836
    .line 837
    :cond_37
    and-long v2, v19, v24

    .line 838
    .line 839
    cmp-long v2, v2, v16

    .line 840
    .line 841
    if-eqz v2, :cond_38

    .line 842
    .line 843
    iget-object v2, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 844
    .line 845
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 846
    .line 847
    .line 848
    iget-object v2, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 849
    .line 850
    invoke-virtual {v2, v6}, Landroid/view/View;->setVisibility(I)V

    .line 851
    .line 852
    .line 853
    :cond_38
    and-long v2, v19, v42

    .line 854
    .line 855
    cmp-long v2, v2, v16

    .line 856
    .line 857
    if-eqz v2, :cond_39

    .line 858
    .line 859
    iget-object v2, v1, Lq8/M3;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 860
    .line 861
    invoke-virtual {v2, v4}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 862
    .line 863
    .line 864
    iget-object v2, v1, Lq8/M3;->n0:Lq8/n1;

    .line 865
    .line 866
    iget-object v2, v2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 867
    .line 868
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 869
    .line 870
    .line 871
    iget-object v2, v1, Lq8/M3;->p0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 872
    .line 873
    invoke-virtual {v2, v15}, Landroid/view/View;->setVisibility(I)V

    .line 874
    .line 875
    .line 876
    :cond_39
    and-long v2, v19, v50

    .line 877
    .line 878
    cmp-long v2, v2, v16

    .line 879
    .line 880
    if-eqz v2, :cond_3a

    .line 881
    .line 882
    iget-object v2, v1, Lq8/M3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 883
    .line 884
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 885
    .line 886
    .line 887
    iget-object v0, v1, Lq8/M3;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 888
    .line 889
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 890
    .line 891
    .line 892
    :cond_3a
    if-eqz v34, :cond_3b

    .line 893
    .line 894
    iget-object v0, v1, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 895
    .line 896
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 897
    .line 898
    .line 899
    iget-object v0, v1, Lq8/M3;->d0:Lcom/apple/android/music/common/views/EditorsTextParagraph;

    .line 900
    .line 901
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 902
    .line 903
    .line 904
    :cond_3b
    if-eqz v35, :cond_3d

    .line 905
    .line 906
    iget-object v0, v1, Lq8/M3;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 907
    .line 908
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Integer;->intValue()I

    .line 909
    .line 910
    .line 911
    move-result v2

    .line 912
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 913
    .line 914
    invoke-direct {v3, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 915
    .line 916
    .line 917
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 918
    .line 919
    .line 920
    iget-object v0, v1, Lq8/M3;->i0:Landroid/view/View;

    .line 921
    .line 922
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Integer;->intValue()I

    .line 923
    .line 924
    .line 925
    move-result v2

    .line 926
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 927
    .line 928
    invoke-direct {v3, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 929
    .line 930
    .line 931
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 932
    .line 933
    .line 934
    iget-object v0, v1, Lq8/M3;->j0:Landroid/view/View;

    .line 935
    .line 936
    const v2, 0x106000d

    .line 937
    .line 938
    .line 939
    invoke-static {v0, v2}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 940
    .line 941
    .line 942
    move-result v2

    .line 943
    sget-object v3, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 944
    .line 945
    invoke-virtual/range {v23 .. v23}, Ljava/lang/Integer;->intValue()I

    .line 946
    .line 947
    .line 948
    move-result v3

    .line 949
    invoke-static {v2, v3}, Lq8/T1;->d(II)[I

    .line 950
    .line 951
    .line 952
    move-result-object v2

    .line 953
    const/16 v3, 0x14

    .line 954
    .line 955
    new-array v4, v3, [F

    .line 956
    .line 957
    const/4 v5, 0x0

    .line 958
    :goto_2f
    if-ge v5, v3, :cond_3c

    .line 959
    .line 960
    int-to-float v6, v5

    .line 961
    int-to-float v7, v3

    .line 962
    const/high16 v8, 0x3f800000    # 1.0f

    .line 963
    .line 964
    sub-float/2addr v7, v8

    .line 965
    div-float/2addr v6, v7

    .line 966
    aput v6, v4, v5

    .line 967
    .line 968
    const/4 v9, 0x1

    .line 969
    add-int/2addr v5, v9

    .line 970
    goto :goto_2f

    .line 971
    :cond_3c
    const/4 v9, 0x1

    .line 972
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    .line 973
    .line 974
    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 975
    .line 976
    .line 977
    sget-object v5, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    .line 978
    .line 979
    invoke-virtual {v3, v5}, Landroid/graphics/drawable/GradientDrawable;->setOrientation(Landroid/graphics/drawable/GradientDrawable$Orientation;)V

    .line 980
    .line 981
    .line 982
    invoke-virtual {v3, v2, v4}, Landroid/graphics/drawable/GradientDrawable;->setColors([I[F)V

    .line 983
    .line 984
    .line 985
    invoke-virtual {v3, v9}, Landroid/graphics/drawable/GradientDrawable;->setDither(Z)V

    .line 986
    .line 987
    .line 988
    invoke-virtual {v0, v3}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 989
    .line 990
    .line 991
    :cond_3d
    and-long v2, v19, v38

    .line 992
    .line 993
    cmp-long v0, v2, v16

    .line 994
    .line 995
    if-eqz v0, :cond_3f

    .line 996
    .line 997
    iget-object v0, v1, Lq8/M3;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 998
    .line 999
    const/4 v2, 0x0

    .line 1000
    invoke-virtual {v0, v2}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 1001
    .line 1002
    .line 1003
    iget-object v0, v1, Lq8/M3;->h0:Landroid/view/View;

    .line 1004
    .line 1005
    sget-object v3, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 1006
    .line 1007
    sget-object v3, Lja/c;->X:Lai/t;

    .line 1008
    .line 1009
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v3

    .line 1013
    check-cast v3, LQj/x0;

    .line 1014
    .line 1015
    invoke-interface {v3}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v3

    .line 1019
    check-cast v3, Ljava/lang/Boolean;

    .line 1020
    .line 1021
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v3

    .line 1025
    if-eqz v3, :cond_3e

    .line 1026
    .line 1027
    move/from16 v4, v36

    .line 1028
    .line 1029
    goto :goto_30

    .line 1030
    :cond_3e
    move v4, v2

    .line 1031
    :goto_30
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1032
    .line 1033
    .line 1034
    iget-object v0, v1, Lq8/M3;->n0:Lq8/n1;

    .line 1035
    .line 1036
    const/4 v9, 0x1

    .line 1037
    invoke-virtual {v0, v9}, Lq8/n1;->r0(Z)V

    .line 1038
    .line 1039
    .line 1040
    iget-object v0, v1, Lq8/M3;->n0:Lq8/n1;

    .line 1041
    .line 1042
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1043
    .line 1044
    invoke-virtual {v0, v2}, Lq8/n1;->p0(Ljava/lang/Boolean;)V

    .line 1045
    .line 1046
    .line 1047
    iget-object v0, v1, Lq8/M3;->o0:Lq8/t1;

    .line 1048
    .line 1049
    invoke-virtual {v0, v9}, Lq8/t1;->q0(Z)V

    .line 1050
    .line 1051
    .line 1052
    iget-object v0, v1, Lq8/M3;->o0:Lq8/t1;

    .line 1053
    .line 1054
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 1055
    .line 1056
    invoke-virtual {v0, v2}, Lq8/t1;->r0(Ljava/lang/Boolean;)V

    .line 1057
    .line 1058
    .line 1059
    :cond_3f
    if-eqz v37, :cond_40

    .line 1060
    .line 1061
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 1062
    .line 1063
    check-cast v0, Lq8/w0;

    .line 1064
    .line 1065
    iget-object v2, v1, Lq8/M3;->e0:Lcom/apple/android/music/common/CustomImageView;

    .line 1066
    .line 1067
    sget-object v27, Lj7/a;->SOURCE_SIZE:Lj7/a;

    .line 1068
    .line 1069
    sget-object v28, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 1070
    .line 1071
    const/16 v25, 0x0

    .line 1072
    .line 1073
    const/16 v26, 0x0

    .line 1074
    .line 1075
    const/16 v24, 0x0

    .line 1076
    .line 1077
    const/16 v31, 0x0

    .line 1078
    .line 1079
    move-object/from16 v23, v21

    .line 1080
    .line 1081
    move/from16 v30, v22

    .line 1082
    .line 1083
    move-object/from16 v21, v0

    .line 1084
    .line 1085
    move-object/from16 v22, v2

    .line 1086
    .line 1087
    invoke-static/range {v21 .. v31}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 1088
    .line 1089
    .line 1090
    :cond_40
    const-wide/32 v2, 0x400800

    .line 1091
    .line 1092
    .line 1093
    and-long v2, v19, v2

    .line 1094
    .line 1095
    cmp-long v0, v2, v16

    .line 1096
    .line 1097
    if-eqz v0, :cond_41

    .line 1098
    .line 1099
    iget-object v0, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1100
    .line 1101
    move-object/from16 v2, v33

    .line 1102
    .line 1103
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1104
    .line 1105
    .line 1106
    goto :goto_31

    .line 1107
    :cond_41
    move-object/from16 v2, v33

    .line 1108
    .line 1109
    :goto_31
    const-wide/32 v3, 0x401800

    .line 1110
    .line 1111
    .line 1112
    and-long v3, v19, v3

    .line 1113
    .line 1114
    cmp-long v0, v3, v16

    .line 1115
    .line 1116
    if-eqz v0, :cond_42

    .line 1117
    .line 1118
    iget-object v0, v1, Lq8/M3;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1119
    .line 1120
    move/from16 v3, v61

    .line 1121
    .line 1122
    invoke-static {v0, v3, v2}, Lq8/T1;->c(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1123
    .line 1124
    .line 1125
    :cond_42
    const-wide/32 v2, 0x400100

    .line 1126
    .line 1127
    .line 1128
    and-long v2, v19, v2

    .line 1129
    .line 1130
    cmp-long v0, v2, v16

    .line 1131
    .line 1132
    if-eqz v0, :cond_43

    .line 1133
    .line 1134
    iget-object v0, v1, Lq8/M3;->j0:Landroid/view/View;

    .line 1135
    .line 1136
    move-object/from16 v2, v60

    .line 1137
    .line 1138
    invoke-static {v0, v2}, Lq8/T1;->n(Landroid/view/View;Ljava/lang/Float;)V

    .line 1139
    .line 1140
    .line 1141
    :cond_43
    if-eqz v57, :cond_44

    .line 1142
    .line 1143
    iget-object v0, v1, Lq8/M3;->k0:Landroid/widget/Space;

    .line 1144
    .line 1145
    move/from16 v2, v32

    .line 1146
    .line 1147
    int-to-float v2, v2

    .line 1148
    const/4 v3, 0x0

    .line 1149
    invoke-static {v0, v2, v3}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 1150
    .line 1151
    .line 1152
    :cond_44
    and-long v2, v19, v40

    .line 1153
    .line 1154
    cmp-long v0, v2, v16

    .line 1155
    .line 1156
    if-eqz v0, :cond_45

    .line 1157
    .line 1158
    iget-object v0, v1, Lq8/M3;->m0:Landroid/view/TextureView;

    .line 1159
    .line 1160
    move/from16 v14, v54

    .line 1161
    .line 1162
    invoke-virtual {v0, v14}, Landroid/view/View;->setVisibility(I)V

    .line 1163
    .line 1164
    .line 1165
    :cond_45
    const-wide/32 v2, 0x400400

    .line 1166
    .line 1167
    .line 1168
    and-long v2, v19, v2

    .line 1169
    .line 1170
    cmp-long v0, v2, v16

    .line 1171
    .line 1172
    if-eqz v0, :cond_46

    .line 1173
    .line 1174
    iget-object v0, v1, Lq8/M3;->n0:Lq8/n1;

    .line 1175
    .line 1176
    move-object/from16 v2, v48

    .line 1177
    .line 1178
    invoke-virtual {v0, v2}, Lq8/n1;->o0(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;)V

    .line 1179
    .line 1180
    .line 1181
    :cond_46
    const-wide/32 v2, 0x400040

    .line 1182
    .line 1183
    .line 1184
    and-long v2, v19, v2

    .line 1185
    .line 1186
    cmp-long v0, v2, v16

    .line 1187
    .line 1188
    if-eqz v0, :cond_47

    .line 1189
    .line 1190
    iget-object v0, v1, Lq8/M3;->p0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 1191
    .line 1192
    move/from16 v2, v45

    .line 1193
    .line 1194
    invoke-static {v0, v2}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 1195
    .line 1196
    .line 1197
    :cond_47
    iget-object v0, v1, Lq8/M3;->X:Lq8/Db;

    .line 1198
    .line 1199
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1200
    .line 1201
    .line 1202
    iget-object v0, v1, Lq8/M3;->o0:Lq8/t1;

    .line 1203
    .line 1204
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1205
    .line 1206
    .line 1207
    iget-object v0, v1, Lq8/M3;->n0:Lq8/n1;

    .line 1208
    .line 1209
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 1210
    .line 1211
    .line 1212
    return-void

    .line 1213
    :catchall_0
    move-exception v0

    .line 1214
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1215
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/N3;->J0:J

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
    iget-object v0, p0, Lq8/M3;->X:Lq8/Db;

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
    iget-object v0, p0, Lq8/M3;->o0:Lq8/t1;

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
    iget-object p0, p0, Lq8/M3;->n0:Lq8/n1;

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
    const-wide/32 v0, 0x400000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/N3;->J0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lq8/M3;->X:Lq8/Db;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lq8/M3;->o0:Lq8/t1;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lq8/M3;->n0:Lq8/n1;

    .line 19
    .line 20
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    throw v0
.end method

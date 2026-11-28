.class public final Lq8/o1;
.super Lq8/n1;
.source "MusicApp"


# static fields
.field public static final h0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final f0:Landroid/widget/Space;

.field public g0:J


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
    sput-object v0, Lq8/o1;->h0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "button_c"

    .line 10
    .line 11
    const-string v2, "button_b_knockout"

    .line 12
    .line 13
    filled-new-array {v1, v2, v1}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x4

    .line 18
    const/4 v3, 0x2

    .line 19
    const/4 v4, 0x3

    .line 20
    filled-new-array {v3, v4, v2}, [I

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const v3, 0x7f0d015a

    .line 25
    .line 26
    .line 27
    const v4, 0x7f0d0159

    .line 28
    .line 29
    .line 30
    filled-new-array {v3, v4, v3}, [I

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
    .locals 10

    .line 1
    sget-object v0, Lq8/o1;->h0:Landroidx/databinding/ViewDataBinding$f;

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
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lq8/j1;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    const/4 v1, 0x3

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v8, v1

    .line 25
    check-cast v8, Lq8/h1;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v9, v1

    .line 31
    check-cast v9, Lq8/j1;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p1

    .line 35
    move-object v5, p2

    .line 36
    invoke-direct/range {v3 .. v9}, Lq8/n1;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/j1;Landroid/widget/LinearLayout;Lq8/h1;Lq8/j1;)V

    .line 37
    .line 38
    .line 39
    const-wide/16 p0, -0x1

    .line 40
    .line 41
    iput-wide p0, v3, Lq8/o1;->g0:J

    .line 42
    .line 43
    iget-object p0, v3, Lq8/n1;->X:Lq8/j1;

    .line 44
    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 48
    .line 49
    :cond_0
    iget-object p0, v3, Lq8/n1;->Y:Landroid/widget/LinearLayout;

    .line 50
    .line 51
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v3, Lq8/n1;->Z:Lq8/h1;

    .line 55
    .line 56
    if-eqz p0, :cond_1

    .line 57
    .line 58
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 59
    .line 60
    :cond_1
    iget-object p0, v3, Lq8/n1;->a0:Lq8/j1;

    .line 61
    .line 62
    if-eqz p0, :cond_2

    .line 63
    .line 64
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 65
    .line 66
    :cond_2
    const/4 p0, 0x1

    .line 67
    aget-object p0, v0, p0

    .line 68
    .line 69
    check-cast p0, Landroid/widget/Space;

    .line 70
    .line 71
    iput-object p0, v3, Lq8/o1;->f0:Landroid/widget/Space;

    .line 72
    .line 73
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    const p0, 0x7f0a02dc

    .line 77
    .line 78
    .line 79
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3}, Lq8/o1;->x()V

    .line 83
    .line 84
    .line 85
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
    check-cast p3, Lq8/h1;

    .line 11
    .line 12
    if-nez p2, :cond_3

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/o1;->g0:J

    .line 16
    .line 17
    const-wide/16 v1, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v1

    .line 20
    iput-wide p1, p0, Lq8/o1;->g0:J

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
    check-cast p3, Lq8/j1;

    .line 28
    .line 29
    if-nez p2, :cond_3

    .line 30
    .line 31
    monitor-enter p0

    .line 32
    :try_start_1
    iget-wide p1, p0, Lq8/o1;->g0:J

    .line 33
    .line 34
    const-wide/16 v1, 0x2

    .line 35
    .line 36
    or-long/2addr p1, v1

    .line 37
    iput-wide p1, p0, Lq8/o1;->g0:J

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
    check-cast p3, Lq8/j1;

    .line 45
    .line 46
    if-nez p2, :cond_3

    .line 47
    .line 48
    monitor-enter p0

    .line 49
    :try_start_2
    iget-wide p1, p0, Lq8/o1;->g0:J

    .line 50
    .line 51
    const-wide/16 v1, 0x1

    .line 52
    .line 53
    or-long/2addr p1, v1

    .line 54
    iput-wide p1, p0, Lq8/o1;->g0:J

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

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/n1;->a0:Lq8/j1;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/n1;->Z:Lq8/h1;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lq8/n1;->X:Lq8/j1;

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
    const/16 v0, 0x150

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xf

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/o1;->p0(Ljava/lang/Boolean;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/4 v0, 0x7

    .line 23
    if-ne v0, p1, :cond_2

    .line 24
    .line 25
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 26
    .line 27
    invoke-virtual {p0, p2}, Lq8/o1;->o0(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;)V

    .line 28
    .line 29
    .line 30
    return v1

    .line 31
    :cond_2
    const/16 v0, 0x5f

    .line 32
    .line 33
    if-ne v0, p1, :cond_3

    .line 34
    .line 35
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 36
    .line 37
    iput-object p2, p0, Lq8/n1;->b0:Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    monitor-enter p0

    .line 40
    :try_start_0
    iget-wide p1, p0, Lq8/o1;->g0:J

    .line 41
    .line 42
    const-wide/16 v2, 0x40

    .line 43
    .line 44
    or-long/2addr p1, v2

    .line 45
    iput-wide p1, p0, Lq8/o1;->g0:J

    .line 46
    .line 47
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 52
    .line 53
    .line 54
    return v1

    .line 55
    :catchall_0
    move-exception p1

    .line 56
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw p1

    .line 58
    :cond_3
    const/16 v0, 0xd3

    .line 59
    .line 60
    if-ne v0, p1, :cond_4

    .line 61
    .line 62
    check-cast p2, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lq8/o1;->q0(Ljava/lang/Boolean;)V

    .line 65
    .line 66
    .line 67
    return v1

    .line 68
    :cond_4
    const/16 v0, 0x107

    .line 69
    .line 70
    if-ne v0, p1, :cond_5

    .line 71
    .line 72
    check-cast p2, Ljava/lang/Boolean;

    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    invoke-virtual {p0, p1}, Lq8/o1;->r0(Z)V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :cond_5
    const/4 p0, 0x0

    .line 83
    return p0
.end method

.method public final l()V
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/o1;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/o1;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/n1;->d0:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/n1;->e0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/n1;->b0:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/n1;->c0:Ljava/lang/Boolean;

    .line 18
    .line 19
    const-wide/16 v9, 0x210

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x1

    .line 26
    const/4 v13, 0x0

    .line 27
    if-eqz v11, :cond_2

    .line 28
    .line 29
    if-nez v0, :cond_0

    .line 30
    .line 31
    move v14, v12

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v14, v13

    .line 34
    :goto_0
    if-eqz v11, :cond_3

    .line 35
    .line 36
    if-eqz v14, :cond_1

    .line 37
    .line 38
    const-wide/32 v15, 0x2000000

    .line 39
    .line 40
    .line 41
    :goto_1
    or-long/2addr v2, v15

    .line 42
    goto :goto_2

    .line 43
    :cond_1
    const-wide/32 v15, 0x1000000

    .line 44
    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    move v14, v13

    .line 48
    :cond_3
    :goto_2
    const-wide/16 v15, 0x220

    .line 49
    .line 50
    and-long v17, v2, v15

    .line 51
    .line 52
    cmp-long v11, v17, v4

    .line 53
    .line 54
    const-wide/32 v17, 0x400000

    .line 55
    .line 56
    .line 57
    if-eqz v11, :cond_9

    .line 58
    .line 59
    if-eqz v6, :cond_4

    .line 60
    .line 61
    move/from16 v19, v12

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_4
    move/from16 v19, v13

    .line 65
    .line 66
    :goto_3
    if-nez v6, :cond_5

    .line 67
    .line 68
    move/from16 v20, v12

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_5
    move/from16 v20, v13

    .line 72
    .line 73
    :goto_4
    if-eqz v11, :cond_7

    .line 74
    .line 75
    if-eqz v19, :cond_6

    .line 76
    .line 77
    const-wide/32 v21, 0x2a000

    .line 78
    .line 79
    .line 80
    :goto_5
    or-long v2, v2, v21

    .line 81
    .line 82
    goto :goto_6

    .line 83
    :cond_6
    const-wide/32 v21, 0x15000

    .line 84
    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_7
    :goto_6
    and-long v21, v2, v15

    .line 88
    .line 89
    cmp-long v11, v21, v4

    .line 90
    .line 91
    if-eqz v11, :cond_a

    .line 92
    .line 93
    if-eqz v20, :cond_8

    .line 94
    .line 95
    const-wide/32 v21, 0x800000

    .line 96
    .line 97
    .line 98
    or-long v2, v2, v21

    .line 99
    .line 100
    goto :goto_7

    .line 101
    :cond_8
    or-long v2, v2, v17

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_9
    move/from16 v19, v13

    .line 105
    .line 106
    move/from16 v20, v19

    .line 107
    .line 108
    :cond_a
    :goto_7
    const-wide/16 v21, 0x280

    .line 109
    .line 110
    and-long v23, v2, v21

    .line 111
    .line 112
    cmp-long v11, v23, v4

    .line 113
    .line 114
    const-wide/32 v23, 0x4000000

    .line 115
    .line 116
    .line 117
    if-eqz v11, :cond_d

    .line 118
    .line 119
    if-nez v8, :cond_b

    .line 120
    .line 121
    move/from16 v25, v12

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_b
    move/from16 v25, v13

    .line 125
    .line 126
    :goto_8
    if-eqz v11, :cond_e

    .line 127
    .line 128
    if-eqz v25, :cond_c

    .line 129
    .line 130
    const-wide/32 v26, 0x8000000

    .line 131
    .line 132
    .line 133
    or-long v2, v2, v26

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_c
    or-long v2, v2, v23

    .line 137
    .line 138
    goto :goto_9

    .line 139
    :cond_d
    move/from16 v25, v13

    .line 140
    .line 141
    :cond_e
    :goto_9
    and-long v17, v2, v17

    .line 142
    .line 143
    cmp-long v11, v17, v4

    .line 144
    .line 145
    if-eqz v11, :cond_f

    .line 146
    .line 147
    if-eqz v6, :cond_f

    .line 148
    .line 149
    iget-boolean v11, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->d:Z

    .line 150
    .line 151
    goto :goto_a

    .line 152
    :cond_f
    move v11, v13

    .line 153
    :goto_a
    const-wide/32 v17, 0x8000

    .line 154
    .line 155
    .line 156
    and-long v17, v2, v17

    .line 157
    .line 158
    cmp-long v17, v17, v4

    .line 159
    .line 160
    if-eqz v17, :cond_10

    .line 161
    .line 162
    if-eqz v6, :cond_10

    .line 163
    .line 164
    move-wide/from16 v17, v4

    .line 165
    .line 166
    iget-boolean v4, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->c:Z

    .line 167
    .line 168
    goto :goto_b

    .line 169
    :cond_10
    move-wide/from16 v17, v4

    .line 170
    .line 171
    move v4, v13

    .line 172
    :goto_b
    const-wide/32 v26, 0x20000

    .line 173
    .line 174
    .line 175
    and-long v26, v2, v26

    .line 176
    .line 177
    cmp-long v5, v26, v17

    .line 178
    .line 179
    const/16 v26, 0x0

    .line 180
    .line 181
    if-eqz v5, :cond_12

    .line 182
    .line 183
    if-eqz v6, :cond_11

    .line 184
    .line 185
    iget v5, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->b:I

    .line 186
    .line 187
    :goto_c
    move-wide/from16 v27, v9

    .line 188
    .line 189
    goto :goto_d

    .line 190
    :cond_11
    move v5, v13

    .line 191
    goto :goto_c

    .line 192
    :goto_d
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 193
    .line 194
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 195
    .line 196
    .line 197
    move-result-object v9

    .line 198
    invoke-virtual {v9, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v5

    .line 202
    goto :goto_e

    .line 203
    :cond_12
    move-wide/from16 v27, v9

    .line 204
    .line 205
    move-object/from16 v5, v26

    .line 206
    .line 207
    :goto_e
    const-wide/16 v9, 0x2000

    .line 208
    .line 209
    and-long/2addr v9, v2

    .line 210
    cmp-long v9, v9, v17

    .line 211
    .line 212
    if-eqz v9, :cond_13

    .line 213
    .line 214
    if-eqz v6, :cond_13

    .line 215
    .line 216
    iget-object v6, v6, Lcom/apple/android/music/collection/mediaapi/viewmodel/b;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/a;

    .line 217
    .line 218
    goto :goto_f

    .line 219
    :cond_13
    move-object/from16 v6, v26

    .line 220
    .line 221
    :goto_f
    and-long v9, v2, v23

    .line 222
    .line 223
    cmp-long v9, v9, v17

    .line 224
    .line 225
    if-eqz v9, :cond_17

    .line 226
    .line 227
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 228
    .line 229
    .line 230
    move-result v10

    .line 231
    if-eqz v9, :cond_15

    .line 232
    .line 233
    if-eqz v10, :cond_14

    .line 234
    .line 235
    const-wide/32 v23, 0x200000

    .line 236
    .line 237
    .line 238
    :goto_10
    or-long v2, v2, v23

    .line 239
    .line 240
    goto :goto_11

    .line 241
    :cond_14
    const-wide/32 v23, 0x100000

    .line 242
    .line 243
    .line 244
    goto :goto_10

    .line 245
    :cond_15
    :goto_11
    if-eqz v10, :cond_16

    .line 246
    .line 247
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 248
    .line 249
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 250
    .line 251
    .line 252
    move-result-object v9

    .line 253
    const v10, 0x7f0803bb

    .line 254
    .line 255
    .line 256
    :goto_12
    invoke-static {v9, v10}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 257
    .line 258
    .line 259
    move-result-object v9

    .line 260
    goto :goto_13

    .line 261
    :cond_16
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 262
    .line 263
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 264
    .line 265
    .line 266
    move-result-object v9

    .line 267
    const v10, 0x7f0803b9

    .line 268
    .line 269
    .line 270
    goto :goto_12

    .line 271
    :cond_17
    move-object/from16 v9, v26

    .line 272
    .line 273
    :goto_13
    and-long v23, v2, v27

    .line 274
    .line 275
    cmp-long v10, v23, v17

    .line 276
    .line 277
    const/16 v23, 0x8

    .line 278
    .line 279
    if-eqz v10, :cond_1b

    .line 280
    .line 281
    if-eqz v14, :cond_18

    .line 282
    .line 283
    move v0, v12

    .line 284
    goto :goto_14

    .line 285
    :cond_18
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 286
    .line 287
    .line 288
    move-result v0

    .line 289
    :goto_14
    if-eqz v10, :cond_1a

    .line 290
    .line 291
    if-eqz v0, :cond_19

    .line 292
    .line 293
    const-wide/32 v29, 0x80000

    .line 294
    .line 295
    .line 296
    :goto_15
    or-long v2, v2, v29

    .line 297
    .line 298
    goto :goto_16

    .line 299
    :cond_19
    const-wide/32 v29, 0x40000

    .line 300
    .line 301
    .line 302
    goto :goto_15

    .line 303
    :cond_1a
    :goto_16
    if-eqz v0, :cond_1b

    .line 304
    .line 305
    move/from16 v0, v23

    .line 306
    .line 307
    goto :goto_17

    .line 308
    :cond_1b
    move v0, v13

    .line 309
    :goto_17
    and-long v29, v2, v15

    .line 310
    .line 311
    cmp-long v10, v29, v17

    .line 312
    .line 313
    if-eqz v10, :cond_23

    .line 314
    .line 315
    if-eqz v19, :cond_1c

    .line 316
    .line 317
    goto :goto_18

    .line 318
    :cond_1c
    move-object/from16 v6, v26

    .line 319
    .line 320
    :goto_18
    if-eqz v19, :cond_1d

    .line 321
    .line 322
    goto :goto_19

    .line 323
    :cond_1d
    move v4, v13

    .line 324
    :goto_19
    if-eqz v19, :cond_1e

    .line 325
    .line 326
    goto :goto_1a

    .line 327
    :cond_1e
    move-object/from16 v5, v26

    .line 328
    .line 329
    :goto_1a
    if-eqz v20, :cond_1f

    .line 330
    .line 331
    goto :goto_1b

    .line 332
    :cond_1f
    move v12, v11

    .line 333
    :goto_1b
    if-eqz v10, :cond_21

    .line 334
    .line 335
    if-eqz v12, :cond_20

    .line 336
    .line 337
    const-wide/16 v10, 0x800

    .line 338
    .line 339
    :goto_1c
    or-long/2addr v2, v10

    .line 340
    goto :goto_1d

    .line 341
    :cond_20
    const-wide/16 v10, 0x400

    .line 342
    .line 343
    goto :goto_1c

    .line 344
    :cond_21
    :goto_1d
    if-eqz v12, :cond_22

    .line 345
    .line 346
    goto :goto_1e

    .line 347
    :cond_22
    move/from16 v13, v23

    .line 348
    .line 349
    goto :goto_1e

    .line 350
    :cond_23
    move v4, v13

    .line 351
    move-object/from16 v5, v26

    .line 352
    .line 353
    move-object v6, v5

    .line 354
    :goto_1e
    and-long v10, v2, v21

    .line 355
    .line 356
    cmp-long v10, v10, v17

    .line 357
    .line 358
    if-eqz v10, :cond_25

    .line 359
    .line 360
    if-eqz v25, :cond_24

    .line 361
    .line 362
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 363
    .line 364
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 365
    .line 366
    .line 367
    move-result-object v9

    .line 368
    const v11, 0x7f0803b8

    .line 369
    .line 370
    .line 371
    invoke-static {v9, v11}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 372
    .line 373
    .line 374
    move-result-object v9

    .line 375
    :cond_24
    move-object/from16 v26, v9

    .line 376
    .line 377
    :cond_25
    move-object/from16 v9, v26

    .line 378
    .line 379
    and-long v11, v2, v15

    .line 380
    .line 381
    cmp-long v11, v11, v17

    .line 382
    .line 383
    if-eqz v11, :cond_26

    .line 384
    .line 385
    iget-object v11, v1, Lq8/n1;->X:Lq8/j1;

    .line 386
    .line 387
    iget-object v11, v11, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 388
    .line 389
    invoke-virtual {v11, v13}, Landroid/view/View;->setVisibility(I)V

    .line 390
    .line 391
    .line 392
    iget-object v11, v1, Lq8/n1;->X:Lq8/j1;

    .line 393
    .line 394
    invoke-virtual {v11, v6}, Lq8/j1;->r0(Lcom/apple/android/music/collection/mediaapi/viewmodel/a;)V

    .line 395
    .line 396
    .line 397
    iget-object v6, v1, Lq8/n1;->X:Lq8/j1;

    .line 398
    .line 399
    invoke-virtual {v6, v5}, Lq8/j1;->o0(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    iget-object v5, v1, Lq8/n1;->X:Lq8/j1;

    .line 403
    .line 404
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 405
    .line 406
    .line 407
    move-result-object v4

    .line 408
    invoke-virtual {v5, v4}, Lq8/j1;->p0(Ljava/lang/Boolean;)V

    .line 409
    .line 410
    .line 411
    :cond_26
    const-wide/16 v4, 0x200

    .line 412
    .line 413
    and-long/2addr v4, v2

    .line 414
    cmp-long v4, v4, v17

    .line 415
    .line 416
    if-eqz v4, :cond_27

    .line 417
    .line 418
    iget-object v4, v1, Lq8/n1;->X:Lq8/j1;

    .line 419
    .line 420
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 421
    .line 422
    invoke-virtual {v4, v5}, Lq8/j1;->u0(Ljava/lang/Boolean;)V

    .line 423
    .line 424
    .line 425
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 426
    .line 427
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 428
    .line 429
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 430
    .line 431
    .line 432
    move-result-object v6

    .line 433
    const v11, 0x7f0803b4

    .line 434
    .line 435
    .line 436
    invoke-static {v6, v11}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-virtual {v4, v6}, Lq8/h1;->p0(Landroid/graphics/drawable/Drawable;)V

    .line 441
    .line 442
    .line 443
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 444
    .line 445
    invoke-virtual {v4, v5}, Lq8/h1;->t0(Ljava/lang/Boolean;)V

    .line 446
    .line 447
    .line 448
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 449
    .line 450
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 451
    .line 452
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 453
    .line 454
    .line 455
    move-result-object v5

    .line 456
    const v6, 0x7f1407d1

    .line 457
    .line 458
    .line 459
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 460
    .line 461
    .line 462
    move-result-object v5

    .line 463
    invoke-virtual {v4, v5}, Lq8/h1;->q0(Ljava/lang/String;)V

    .line 464
    .line 465
    .line 466
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 467
    .line 468
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 469
    .line 470
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 471
    .line 472
    .line 473
    move-result-object v5

    .line 474
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v5

    .line 478
    invoke-virtual {v4, v5}, Lq8/h1;->o0(Ljava/lang/String;)V

    .line 479
    .line 480
    .line 481
    iget-object v4, v1, Lq8/n1;->a0:Lq8/j1;

    .line 482
    .line 483
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 484
    .line 485
    invoke-virtual {v4, v5}, Lq8/j1;->u0(Ljava/lang/Boolean;)V

    .line 486
    .line 487
    .line 488
    iget-object v4, v1, Lq8/n1;->a0:Lq8/j1;

    .line 489
    .line 490
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 491
    .line 492
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 493
    .line 494
    .line 495
    move-result-object v5

    .line 496
    const v6, 0x7f1407da

    .line 497
    .line 498
    .line 499
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 500
    .line 501
    .line 502
    move-result-object v5

    .line 503
    invoke-virtual {v4, v5}, Lq8/j1;->o0(Ljava/lang/String;)V

    .line 504
    .line 505
    .line 506
    :cond_27
    const-wide/16 v4, 0x240

    .line 507
    .line 508
    and-long/2addr v4, v2

    .line 509
    cmp-long v4, v4, v17

    .line 510
    .line 511
    if-eqz v4, :cond_28

    .line 512
    .line 513
    iget-object v4, v1, Lq8/n1;->X:Lq8/j1;

    .line 514
    .line 515
    invoke-virtual {v4, v7}, Lq8/j1;->s0(Lcom/apple/android/music/common/R0;)V

    .line 516
    .line 517
    .line 518
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 519
    .line 520
    invoke-virtual {v4, v7}, Lq8/h1;->r0(Lcom/apple/android/music/common/R0;)V

    .line 521
    .line 522
    .line 523
    iget-object v4, v1, Lq8/n1;->a0:Lq8/j1;

    .line 524
    .line 525
    invoke-virtual {v4, v7}, Lq8/j1;->s0(Lcom/apple/android/music/common/R0;)V

    .line 526
    .line 527
    .line 528
    :cond_28
    if-eqz v10, :cond_29

    .line 529
    .line 530
    iget-object v4, v1, Lq8/n1;->X:Lq8/j1;

    .line 531
    .line 532
    invoke-virtual {v4, v8}, Lq8/j1;->t0(Ljava/lang/Boolean;)V

    .line 533
    .line 534
    .line 535
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 536
    .line 537
    invoke-virtual {v4, v8}, Lq8/h1;->s0(Ljava/lang/Boolean;)V

    .line 538
    .line 539
    .line 540
    iget-object v4, v1, Lq8/n1;->a0:Lq8/j1;

    .line 541
    .line 542
    invoke-virtual {v4, v9}, Lq8/j1;->q0(Landroid/graphics/drawable/Drawable;)V

    .line 543
    .line 544
    .line 545
    iget-object v4, v1, Lq8/n1;->a0:Lq8/j1;

    .line 546
    .line 547
    invoke-virtual {v4, v8}, Lq8/j1;->t0(Ljava/lang/Boolean;)V

    .line 548
    .line 549
    .line 550
    :cond_29
    const-wide/16 v4, 0x300

    .line 551
    .line 552
    and-long/2addr v4, v2

    .line 553
    cmp-long v4, v4, v17

    .line 554
    .line 555
    if-eqz v4, :cond_2a

    .line 556
    .line 557
    iget-object v4, v1, Lq8/n1;->Z:Lq8/h1;

    .line 558
    .line 559
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 560
    .line 561
    .line 562
    :cond_2a
    and-long v2, v2, v27

    .line 563
    .line 564
    cmp-long v2, v2, v17

    .line 565
    .line 566
    if-eqz v2, :cond_2b

    .line 567
    .line 568
    iget-object v2, v1, Lq8/o1;->f0:Landroid/widget/Space;

    .line 569
    .line 570
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 571
    .line 572
    .line 573
    :cond_2b
    iget-object v0, v1, Lq8/n1;->a0:Lq8/j1;

    .line 574
    .line 575
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 576
    .line 577
    .line 578
    iget-object v0, v1, Lq8/n1;->Z:Lq8/h1;

    .line 579
    .line 580
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 581
    .line 582
    .line 583
    iget-object v0, v1, Lq8/n1;->X:Lq8/j1;

    .line 584
    .line 585
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 586
    .line 587
    .line 588
    return-void

    .line 589
    :catchall_0
    move-exception v0

    .line 590
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 591
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/collection/mediaapi/viewmodel/b;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n1;->e0:Lcom/apple/android/music/collection/mediaapi/viewmodel/b;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o1;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o1;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/4 p1, 0x7

    .line 13
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public final p0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n1;->d0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o1;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o1;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xf

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final q0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/n1;->c0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/o1;->g0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/o1;->g0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd3

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final r0(Z)V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/o1;->g0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x100

    .line 5
    .line 6
    or-long/2addr v0, v2

    .line 7
    iput-wide v0, p0, Lq8/o1;->g0:J

    .line 8
    .line 9
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    const/16 p1, 0x107

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/o1;->g0:J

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
    iget-object v0, p0, Lq8/n1;->a0:Lq8/j1;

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
    iget-object v0, p0, Lq8/n1;->Z:Lq8/h1;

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
    iget-object p0, p0, Lq8/n1;->X:Lq8/j1;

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/o1;->g0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/n1;->a0:Lq8/j1;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/n1;->Z:Lq8/h1;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/n1;->X:Lq8/j1;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

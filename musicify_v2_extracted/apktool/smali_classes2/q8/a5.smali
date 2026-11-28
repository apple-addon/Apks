.class public final Lq8/a5;
.super Lq8/Z4;
.source "MusicApp"


# static fields
.field public static final o0:Landroidx/databinding/ViewDataBinding$f;

.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public n0:J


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
    sput-object v0, Lq8/a5;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "mini_player"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0x8

    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d0443

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    const-string v1, "view_motion_container"

    .line 34
    .line 35
    filled-new-array {v1, v1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x6

    .line 40
    const/4 v3, 0x7

    .line 41
    filled-new-array {v2, v3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0d07aa

    .line 46
    .line 47
    .line 48
    filled-new-array {v3, v3}, [I

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const/4 v4, 0x3

    .line 53
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 54
    .line 55
    .line 56
    new-instance v0, Landroid/util/SparseIntArray;

    .line 57
    .line 58
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lq8/a5;->p0:Landroid/util/SparseIntArray;

    .line 62
    .line 63
    const v1, 0x7f0a0134

    .line 64
    .line 65
    .line 66
    const/16 v2, 0x9

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a073c

    .line 72
    .line 73
    .line 74
    const/16 v2, 0xa

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :pswitch_0
    check-cast p3, Lq8/V9;

    .line 8
    .line 9
    if-nez p2, :cond_0

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x80

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :pswitch_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 25
    .line 26
    if-nez p2, :cond_0

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x40

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :pswitch_2
    check-cast p3, Landroidx/lifecycle/H;

    .line 42
    .line 43
    if-nez p2, :cond_0

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x20

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return v0

    .line 55
    :catchall_2
    move-exception p1

    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 57
    throw p1

    .line 58
    :pswitch_3
    check-cast p3, Lq8/Xf;

    .line 59
    .line 60
    if-nez p2, :cond_0

    .line 61
    .line 62
    monitor-enter p0

    .line 63
    :try_start_3
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 64
    .line 65
    const-wide/16 v1, 0x10

    .line 66
    .line 67
    or-long/2addr p1, v1

    .line 68
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 69
    .line 70
    monitor-exit p0

    .line 71
    return v0

    .line 72
    :catchall_3
    move-exception p1

    .line 73
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 74
    throw p1

    .line 75
    :pswitch_4
    check-cast p3, Lcom/apple/android/music/model/PlaybackItem;

    .line 76
    .line 77
    if-nez p2, :cond_0

    .line 78
    .line 79
    monitor-enter p0

    .line 80
    :try_start_4
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 81
    .line 82
    const-wide/16 v1, 0x8

    .line 83
    .line 84
    or-long/2addr p1, v1

    .line 85
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 86
    .line 87
    monitor-exit p0

    .line 88
    return v0

    .line 89
    :catchall_4
    move-exception p1

    .line 90
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 91
    throw p1

    .line 92
    :pswitch_5
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 93
    .line 94
    if-nez p2, :cond_0

    .line 95
    .line 96
    monitor-enter p0

    .line 97
    :try_start_5
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 98
    .line 99
    const-wide/16 v1, 0x4

    .line 100
    .line 101
    or-long/2addr p1, v1

    .line 102
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 103
    .line 104
    monitor-exit p0

    .line 105
    return v0

    .line 106
    :catchall_5
    move-exception p1

    .line 107
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 108
    throw p1

    .line 109
    :pswitch_6
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 110
    .line 111
    if-nez p2, :cond_0

    .line 112
    .line 113
    monitor-enter p0

    .line 114
    :try_start_6
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 115
    .line 116
    const-wide/16 v1, 0x2

    .line 117
    .line 118
    or-long/2addr p1, v1

    .line 119
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 120
    .line 121
    monitor-exit p0

    .line 122
    return v0

    .line 123
    :catchall_6
    move-exception p1

    .line 124
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 125
    throw p1

    .line 126
    :pswitch_7
    check-cast p3, Lq8/Xf;

    .line 127
    .line 128
    if-nez p2, :cond_0

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_7
    iget-wide p1, p0, Lq8/a5;->n0:J

    .line 132
    .line 133
    const-wide/16 v1, 0x1

    .line 134
    .line 135
    or-long/2addr p1, v1

    .line 136
    iput-wide p1, p0, Lq8/a5;->n0:J

    .line 137
    .line 138
    monitor-exit p0

    .line 139
    return v0

    .line 140
    :catchall_7
    move-exception p1

    .line 141
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 142
    throw p1

    .line 143
    :cond_0
    :goto_0
    const/4 p0, 0x0

    .line 144
    return p0

    .line 145
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final g0(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lq8/Z4;->b0:Lq8/Xf;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lq8/Z4;->c0:Lq8/Xf;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x14a

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/player/Y0;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/a5;->s0(Lcom/apple/android/music/player/Y0;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5b

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/a5;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5c

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/model/PlaybackItem;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/a5;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x129

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Landroidx/lifecycle/H;

    .line 37
    .line 38
    invoke-virtual {p0, p2}, Lq8/a5;->r0(Landroidx/lifecycle/H;)V

    .line 39
    .line 40
    .line 41
    return v1

    .line 42
    :cond_3
    const/16 v0, 0x1a2

    .line 43
    .line 44
    if-ne v0, p1, :cond_4

    .line 45
    .line 46
    check-cast p2, Landroidx/lifecycle/H;

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lq8/a5;->t0(Landroidx/lifecycle/H;)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_4
    const/16 v0, 0x5f

    .line 53
    .line 54
    if-ne v0, p1, :cond_5

    .line 55
    .line 56
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 57
    .line 58
    invoke-virtual {p0, p2}, Lq8/a5;->q0(Lcom/apple/android/music/player/e1;)V

    .line 59
    .line 60
    .line 61
    return v1

    .line 62
    :cond_5
    const/4 p0, 0x0

    .line 63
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
    iget-wide v2, v1, Lq8/a5;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/a5;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Z4;->m0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Z4;->l0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Z4;->k0:Lcom/apple/android/music/model/PlaybackItem;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Z4;->i0:Landroidx/lifecycle/H;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Z4;->h0:Landroidx/lifecycle/H;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Z4;->j0:Lcom/apple/android/music/player/e1;

    .line 22
    .line 23
    const-wide/16 v11, 0x220

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/4 v14, 0x2

    .line 30
    const/4 v15, 0x0

    .line 31
    const-wide/16 v16, 0x2000

    .line 32
    .line 33
    const/16 v18, 0x0

    .line 34
    .line 35
    if-eqz v13, :cond_3

    .line 36
    .line 37
    if-eqz v13, :cond_1

    .line 38
    .line 39
    iget-object v13, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 40
    .line 41
    invoke-virtual {v13}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v13

    .line 45
    sget-object v19, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 46
    .line 47
    move-wide/from16 v19, v4

    .line 48
    .line 49
    const-string v4, "context"

    .line 50
    .line 51
    invoke-static {v13, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v13}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const-string v5, "navigation_mode"

    .line 59
    .line 60
    invoke-static {v4, v5, v15}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-ne v4, v14, :cond_0

    .line 65
    .line 66
    const-wide/16 v4, 0x1000

    .line 67
    .line 68
    or-long/2addr v2, v4

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    or-long v2, v2, v16

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move-wide/from16 v19, v4

    .line 74
    .line 75
    :goto_0
    if-eqz v8, :cond_2

    .line 76
    .line 77
    invoke-virtual {v8}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    check-cast v4, Ljava/lang/Integer;

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    move-object/from16 v4, v18

    .line 85
    .line 86
    :goto_1
    invoke-static {v4}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move-wide/from16 v19, v4

    .line 92
    .line 93
    move v5, v15

    .line 94
    move-object/from16 v4, v18

    .line 95
    .line 96
    :goto_2
    const-wide/16 v21, 0x240

    .line 97
    .line 98
    and-long v23, v2, v21

    .line 99
    .line 100
    cmp-long v8, v23, v19

    .line 101
    .line 102
    if-eqz v8, :cond_5

    .line 103
    .line 104
    if-eqz v9, :cond_4

    .line 105
    .line 106
    invoke-virtual {v9}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    move-object/from16 v18, v8

    .line 111
    .line 112
    check-cast v18, Ljava/lang/Integer;

    .line 113
    .line 114
    :cond_4
    invoke-static/range {v18 .. v18}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    iget-object v9, v1, Lq8/Z4;->Z:Landroidx/constraintlayout/widget/Guideline;

    .line 119
    .line 120
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v9

    .line 124
    const v13, 0x7f0700dc

    .line 125
    .line 126
    .line 127
    invoke-virtual {v9, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    float-to-int v9, v9

    .line 132
    add-int/2addr v9, v8

    .line 133
    goto :goto_3

    .line 134
    :cond_5
    move v8, v15

    .line 135
    move v9, v8

    .line 136
    :goto_3
    and-long v16, v2, v16

    .line 137
    .line 138
    cmp-long v13, v16, v19

    .line 139
    .line 140
    const/16 v16, 0x1

    .line 141
    .line 142
    if-eqz v13, :cond_6

    .line 143
    .line 144
    if-eqz v4, :cond_6

    .line 145
    .line 146
    move/from16 v4, v16

    .line 147
    .line 148
    goto :goto_4

    .line 149
    :cond_6
    move v4, v15

    .line 150
    :goto_4
    and-long v17, v2, v11

    .line 151
    .line 152
    cmp-long v13, v17, v19

    .line 153
    .line 154
    const-wide/32 v17, 0x8000

    .line 155
    .line 156
    .line 157
    move-wide/from16 v23, v11

    .line 158
    .line 159
    if-eqz v13, :cond_9

    .line 160
    .line 161
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 162
    .line 163
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v11

    .line 167
    sget-object v12, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 168
    .line 169
    const-string v12, "context"

    .line 170
    .line 171
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v11}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 175
    .line 176
    .line 177
    move-result-object v11

    .line 178
    const-string v12, "navigation_mode"

    .line 179
    .line 180
    invoke-static {v11, v12, v15}, Landroid/provider/Settings$Secure;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 181
    .line 182
    .line 183
    move-result v11

    .line 184
    if-ne v11, v14, :cond_7

    .line 185
    .line 186
    move v4, v15

    .line 187
    :cond_7
    if-eqz v13, :cond_a

    .line 188
    .line 189
    if-eqz v4, :cond_8

    .line 190
    .line 191
    or-long v2, v2, v17

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_8
    const-wide/16 v11, 0x4000

    .line 195
    .line 196
    or-long/2addr v2, v11

    .line 197
    goto :goto_5

    .line 198
    :cond_9
    move v4, v15

    .line 199
    :cond_a
    :goto_5
    and-long v11, v2, v17

    .line 200
    .line 201
    cmp-long v11, v11, v19

    .line 202
    .line 203
    if-eqz v11, :cond_b

    .line 204
    .line 205
    if-lez v5, :cond_b

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_b
    move/from16 v16, v15

    .line 209
    .line 210
    :goto_6
    and-long v11, v2, v23

    .line 211
    .line 212
    cmp-long v11, v11, v19

    .line 213
    .line 214
    if-eqz v11, :cond_10

    .line 215
    .line 216
    if-eqz v4, :cond_c

    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_c
    move/from16 v16, v15

    .line 220
    .line 221
    :goto_7
    if-eqz v11, :cond_e

    .line 222
    .line 223
    if-eqz v16, :cond_d

    .line 224
    .line 225
    const-wide/16 v11, 0x800

    .line 226
    .line 227
    :goto_8
    or-long/2addr v2, v11

    .line 228
    goto :goto_9

    .line 229
    :cond_d
    const-wide/16 v11, 0x400

    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_e
    :goto_9
    if-eqz v16, :cond_f

    .line 233
    .line 234
    goto :goto_a

    .line 235
    :cond_f
    const/4 v15, 0x4

    .line 236
    :cond_10
    :goto_a
    and-long v11, v2, v21

    .line 237
    .line 238
    cmp-long v4, v11, v19

    .line 239
    .line 240
    const/4 v11, 0x0

    .line 241
    if-eqz v4, :cond_12

    .line 242
    .line 243
    iget-object v4, v1, Lq8/Z4;->Z:Landroidx/constraintlayout/widget/Guideline;

    .line 244
    .line 245
    sget-object v12, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 246
    .line 247
    const-string v12, "view"

    .line 248
    .line 249
    invoke-static {v4, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 253
    .line 254
    .line 255
    move-result-object v12

    .line 256
    if-eqz v12, :cond_11

    .line 257
    .line 258
    check-cast v12, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 259
    .line 260
    iput v9, v12, Landroidx/constraintlayout/widget/ConstraintLayout$b;->a:I

    .line 261
    .line 262
    invoke-virtual {v4, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 263
    .line 264
    .line 265
    iget-object v4, v1, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 266
    .line 267
    int-to-float v8, v8

    .line 268
    invoke-static {v4, v8, v11}, Lq8/G0;->B(Landroid/view/View;FF)V

    .line 269
    .line 270
    .line 271
    goto :goto_b

    .line 272
    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    .line 273
    .line 274
    const-string v1, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"

    .line 275
    .line 276
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    throw v0

    .line 280
    :cond_12
    :goto_b
    const-wide/16 v8, 0x300

    .line 281
    .line 282
    and-long/2addr v8, v2

    .line 283
    cmp-long v4, v8, v19

    .line 284
    .line 285
    if-eqz v4, :cond_13

    .line 286
    .line 287
    iget-object v4, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 288
    .line 289
    invoke-virtual {v4, v10}, Lq8/V9;->q0(Lcom/apple/android/music/player/e1;)V

    .line 290
    .line 291
    .line 292
    :cond_13
    const-wide/16 v8, 0x208

    .line 293
    .line 294
    and-long/2addr v8, v2

    .line 295
    cmp-long v4, v8, v19

    .line 296
    .line 297
    if-eqz v4, :cond_14

    .line 298
    .line 299
    iget-object v4, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 300
    .line 301
    invoke-virtual {v4, v7}, Lq8/V9;->p0(Lcom/apple/android/music/model/PlaybackItem;)V

    .line 302
    .line 303
    .line 304
    :cond_14
    const-wide/16 v7, 0x204

    .line 305
    .line 306
    and-long/2addr v7, v2

    .line 307
    cmp-long v4, v7, v19

    .line 308
    .line 309
    if-eqz v4, :cond_15

    .line 310
    .line 311
    iget-object v4, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 312
    .line 313
    invoke-virtual {v4, v6}, Lq8/V9;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 314
    .line 315
    .line 316
    :cond_15
    const-wide/16 v6, 0x202

    .line 317
    .line 318
    and-long/2addr v6, v2

    .line 319
    cmp-long v4, v6, v19

    .line 320
    .line 321
    if-eqz v4, :cond_16

    .line 322
    .line 323
    iget-object v4, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 324
    .line 325
    invoke-virtual {v4, v0}, Lq8/V9;->u0(Lcom/apple/android/music/player/Y0;)V

    .line 326
    .line 327
    .line 328
    :cond_16
    and-long v2, v2, v23

    .line 329
    .line 330
    cmp-long v0, v2, v19

    .line 331
    .line 332
    if-eqz v0, :cond_17

    .line 333
    .line 334
    iget-object v0, v1, Lq8/Z4;->e0:Landroid/view/View;

    .line 335
    .line 336
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 337
    .line 338
    .line 339
    iget-object v0, v1, Lq8/Z4;->f0:Landroid/widget/FrameLayout;

    .line 340
    .line 341
    int-to-float v2, v5

    .line 342
    invoke-static {v0, v11, v2}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 343
    .line 344
    .line 345
    :cond_17
    iget-object v0, v1, Lq8/Z4;->b0:Lq8/Xf;

    .line 346
    .line 347
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 348
    .line 349
    .line 350
    iget-object v0, v1, Lq8/Z4;->c0:Lq8/Xf;

    .line 351
    .line 352
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 353
    .line 354
    .line 355
    iget-object v0, v1, Lq8/Z4;->a0:Lq8/V9;

    .line 356
    .line 357
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 358
    .line 359
    .line 360
    return-void

    .line 361
    :catchall_0
    move-exception v0

    .line 362
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 363
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Z4;->l0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5b

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final p0(Lcom/apple/android/music/model/PlaybackItem;)V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Z4;->k0:Lcom/apple/android/music/model/PlaybackItem;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x8

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final q0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Z4;->j0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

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

.method public final r0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Z4;->i0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x20

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x129

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final s0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Z4;->m0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x14a

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final t0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Z4;->h0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x40

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x1a2

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/a5;->n0:J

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
    iget-object v0, p0, Lq8/Z4;->b0:Lq8/Xf;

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
    iget-object v0, p0, Lq8/Z4;->c0:Lq8/Xf;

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
    iget-object p0, p0, Lq8/Z4;->a0:Lq8/V9;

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
    iput-wide v0, p0, Lq8/a5;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Z4;->b0:Lq8/Xf;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/Z4;->c0:Lq8/Xf;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/Z4;->a0:Lq8/V9;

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

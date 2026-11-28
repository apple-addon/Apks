.class public final Lq8/Cd;
.super Lq8/Bd;
.source "MusicApp"

# interfaces
.implements LU8/d$a;


# static fields
.field public static final l0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:LU8/d;

.field public k0:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Landroid/util/SparseIntArray;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lq8/Cd;->l0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0150

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/Cd;->l0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x5

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aget-object v1, v0, v1

    .line 16
    .line 17
    move-object v6, v1

    .line 18
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    aget-object v1, v0, v1

    .line 22
    .line 23
    move-object v7, v1

    .line 24
    check-cast v7, Landroid/widget/ImageView;

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    aget-object v1, v0, v1

    .line 28
    .line 29
    move-object v8, v1

    .line 30
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    const/4 v1, 0x2

    .line 33
    aget-object v1, v0, v1

    .line 34
    .line 35
    move-object v9, v1

    .line 36
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    aget-object v0, v0, v1

    .line 40
    .line 41
    move-object v10, v0

    .line 42
    check-cast v10, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 43
    .line 44
    move-object v3, p0

    .line 45
    move-object v4, p1

    .line 46
    move-object v5, p2

    .line 47
    invoke-direct/range {v3 .. v10}, Lq8/Bd;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 48
    .line 49
    .line 50
    const-wide/16 p0, -0x1

    .line 51
    .line 52
    iput-wide p0, v3, Lq8/Cd;->k0:J

    .line 53
    .line 54
    iget-object p0, v3, Lq8/Bd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v3, Lq8/Bd;->Y:Landroid/widget/ImageView;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object p0, v3, Lq8/Bd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 65
    .line 66
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    iget-object p0, v3, Lq8/Bd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object p0, v3, Lq8/Bd;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 75
    .line 76
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const p0, 0x7f0a02dc

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    new-instance p0, LU8/d;

    .line 86
    .line 87
    invoke-direct {p0, v3}, LU8/d;-><init>(LU8/d$a;)V

    .line 88
    .line 89
    .line 90
    iput-object p0, v3, Lq8/Cd;->j0:LU8/d;

    .line 91
    .line 92
    invoke-virtual {v3}, Lq8/Cd;->x()V

    .line 93
    .line 94
    .line 95
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final h(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lq8/Bd;->d0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/android/music/player/e1;->W:Landroidx/recyclerview/widget/p;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-nez p2, :cond_2

    .line 15
    .line 16
    iget-object p2, p0, Lcom/apple/android/music/player/e1;->W:Landroidx/recyclerview/widget/p;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/player/e1;->U:Landroidx/recyclerview/widget/RecyclerView;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->F(Landroid/view/View;)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-nez p1, :cond_1

    .line 25
    .line 26
    const/4 p0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->N(Landroid/view/View;)Landroidx/recyclerview/widget/RecyclerView$D;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    :goto_0
    invoke-virtual {p2, p0}, Landroidx/recyclerview/widget/p;->t(Landroidx/recyclerview/widget/RecyclerView$D;)V

    .line 33
    .line 34
    .line 35
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x79

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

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
    invoke-virtual {p0, p1}, Lq8/Cd;->setEditable(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0xdf

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    invoke-virtual {p0, p1}, Lq8/Cd;->p0(Z)V

    .line 27
    .line 28
    .line 29
    return v1

    .line 30
    :cond_1
    const/16 v0, 0x15e

    .line 31
    .line 32
    if-ne v0, p1, :cond_2

    .line 33
    .line 34
    check-cast p2, Lz3/w;

    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lq8/Cd;->q0(Lz3/w;)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0x2b

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Ljava/lang/String;

    .line 45
    .line 46
    return v1

    .line 47
    :cond_3
    const/16 v0, 0x156

    .line 48
    .line 49
    if-ne v0, p1, :cond_4

    .line 50
    .line 51
    check-cast p2, Ljava/lang/String;

    .line 52
    .line 53
    return v1

    .line 54
    :cond_4
    const/16 v0, 0xd5

    .line 55
    .line 56
    if-ne v0, p1, :cond_5

    .line 57
    .line 58
    check-cast p2, Ljava/lang/Boolean;

    .line 59
    .line 60
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput-boolean p1, p0, Lq8/Bd;->h0:Z

    .line 65
    .line 66
    monitor-enter p0

    .line 67
    :try_start_0
    iget-wide p1, p0, Lq8/Cd;->k0:J

    .line 68
    .line 69
    const-wide/16 v2, 0x20

    .line 70
    .line 71
    or-long/2addr p1, v2

    .line 72
    iput-wide p1, p0, Lq8/Cd;->k0:J

    .line 73
    .line 74
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 75
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 79
    .line 80
    .line 81
    return v1

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw p1

    .line 85
    :cond_5
    const/16 v0, 0x1a

    .line 86
    .line 87
    if-ne v0, p1, :cond_6

    .line 88
    .line 89
    check-cast p2, Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {p0, p2}, Lq8/Cd;->setArtworkBGColor(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return v1

    .line 95
    :cond_6
    const/16 v0, 0x5f

    .line 96
    .line 97
    if-ne v0, p1, :cond_7

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 100
    .line 101
    invoke-virtual {p0, p2}, Lq8/Cd;->o0(Lcom/apple/android/music/player/e1;)V

    .line 102
    .line 103
    .line 104
    return v1

    .line 105
    :cond_7
    const/16 v0, 0x1d

    .line 106
    .line 107
    if-ne v0, p1, :cond_8

    .line 108
    .line 109
    check-cast p2, Ljava/lang/String;

    .line 110
    .line 111
    invoke-virtual {p0, p2}, Lq8/Cd;->setArtworkUrl(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    return v1

    .line 115
    :cond_8
    const/4 p0, 0x0

    .line 116
    return p0
.end method

.method public final l()V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Cd;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Bd;->e0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Bd;->i0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Bd;->c0:Lz3/w;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/Bd;->h0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/Bd;->g0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v12, v1, Lq8/Bd;->f0:Ljava/lang/String;

    .line 22
    .line 23
    const-wide/16 v21, 0x201

    .line 24
    .line 25
    and-long v10, v2, v21

    .line 26
    .line 27
    cmp-long v10, v10, v4

    .line 28
    .line 29
    const/4 v13, 0x0

    .line 30
    if-eqz v10, :cond_3

    .line 31
    .line 32
    if-eqz v10, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const-wide/16 v14, 0x800

    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v14

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v14, 0x400

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/4 v0, 0x4

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    :goto_2
    move v0, v13

    .line 49
    :goto_3
    const-wide/16 v23, 0x206

    .line 50
    .line 51
    and-long v14, v2, v23

    .line 52
    .line 53
    cmp-long v10, v14, v4

    .line 54
    .line 55
    const-wide/16 v14, 0x204

    .line 56
    .line 57
    const/16 v16, 0x0

    .line 58
    .line 59
    const/16 v17, 0x0

    .line 60
    .line 61
    if-eqz v10, :cond_b

    .line 62
    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    iget-object v10, v7, Lz3/w;->d:Lz3/y;

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    move-object/from16 v10, v16

    .line 69
    .line 70
    :goto_4
    move-wide/from16 v25, v4

    .line 71
    .line 72
    if-eqz v10, :cond_5

    .line 73
    .line 74
    iget-object v4, v10, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_5
    move-object/from16 v4, v16

    .line 78
    .line 79
    :goto_5
    and-long v18, v2, v14

    .line 80
    .line 81
    cmp-long v5, v18, v25

    .line 82
    .line 83
    move-wide/from16 v18, v14

    .line 84
    .line 85
    if-eqz v5, :cond_6

    .line 86
    .line 87
    iget-object v14, v1, Lq8/Bd;->Y:Landroid/widget/ImageView;

    .line 88
    .line 89
    invoke-virtual {v14}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 90
    .line 91
    .line 92
    move-result-object v14

    .line 93
    const v15, 0x7f14023a

    .line 94
    .line 95
    .line 96
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    invoke-virtual {v14, v15, v11}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v11

    .line 104
    goto :goto_6

    .line 105
    :cond_6
    move-object/from16 v11, v16

    .line 106
    .line 107
    :goto_6
    if-eqz v5, :cond_7

    .line 108
    .line 109
    if-eqz v10, :cond_7

    .line 110
    .line 111
    iget-object v10, v10, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 112
    .line 113
    move-object/from16 v16, v10

    .line 114
    .line 115
    :cond_7
    if-eqz v5, :cond_a

    .line 116
    .line 117
    sget v5, Lq8/I8;->b:I

    .line 118
    .line 119
    if-eqz v7, :cond_8

    .line 120
    .line 121
    iget-object v5, v7, Lz3/w;->d:Lz3/y;

    .line 122
    .line 123
    iget-object v5, v5, Lz3/y;->J:Landroid/os/Bundle;

    .line 124
    .line 125
    if-eqz v5, :cond_8

    .line 126
    .line 127
    const-string v7, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 128
    .line 129
    invoke-virtual {v5, v7, v13}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 130
    .line 131
    .line 132
    move-result v5

    .line 133
    goto :goto_7

    .line 134
    :cond_8
    move v5, v13

    .line 135
    :goto_7
    const/4 v7, 0x2

    .line 136
    if-eq v5, v7, :cond_9

    .line 137
    .line 138
    const/4 v7, 0x3

    .line 139
    if-eq v5, v7, :cond_9

    .line 140
    .line 141
    const/4 v7, 0x4

    .line 142
    if-eq v5, v7, :cond_9

    .line 143
    .line 144
    const/4 v7, 0x6

    .line 145
    if-eq v5, v7, :cond_9

    .line 146
    .line 147
    const/high16 v5, 0x3f800000    # 1.0f

    .line 148
    .line 149
    :goto_8
    move/from16 v17, v5

    .line 150
    .line 151
    goto :goto_9

    .line 152
    :cond_9
    const v5, 0x3fe38e39

    .line 153
    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_a
    :goto_9
    move-object/from16 v5, v16

    .line 157
    .line 158
    :goto_a
    move/from16 v7, v17

    .line 159
    .line 160
    goto :goto_b

    .line 161
    :cond_b
    move-wide/from16 v25, v4

    .line 162
    .line 163
    move-wide/from16 v18, v14

    .line 164
    .line 165
    move-object/from16 v4, v16

    .line 166
    .line 167
    move-object v5, v4

    .line 168
    move-object v11, v5

    .line 169
    goto :goto_a

    .line 170
    :goto_b
    const-wide/16 v27, 0x220

    .line 171
    .line 172
    and-long v14, v2, v27

    .line 173
    .line 174
    cmp-long v10, v14, v25

    .line 175
    .line 176
    if-eqz v10, :cond_f

    .line 177
    .line 178
    if-eqz v10, :cond_d

    .line 179
    .line 180
    if-eqz v8, :cond_c

    .line 181
    .line 182
    const-wide/16 v13, 0x2000

    .line 183
    .line 184
    :goto_c
    or-long/2addr v2, v13

    .line 185
    goto :goto_d

    .line 186
    :cond_c
    const-wide/16 v13, 0x1000

    .line 187
    .line 188
    goto :goto_c

    .line 189
    :cond_d
    :goto_d
    if-eqz v8, :cond_e

    .line 190
    .line 191
    iget-object v8, v1, Lq8/Bd;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 192
    .line 193
    const v10, 0x7f06003c

    .line 194
    .line 195
    .line 196
    :goto_e
    invoke-static {v8, v10}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 197
    .line 198
    .line 199
    move-result v8

    .line 200
    move v13, v8

    .line 201
    goto :goto_f

    .line 202
    :cond_e
    iget-object v8, v1, Lq8/Bd;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 203
    .line 204
    const v10, 0x7f0603e9

    .line 205
    .line 206
    .line 207
    goto :goto_e

    .line 208
    :cond_f
    :goto_f
    move v8, v13

    .line 209
    const-wide/16 v13, 0x240

    .line 210
    .line 211
    and-long/2addr v13, v2

    .line 212
    cmp-long v10, v13, v25

    .line 213
    .line 214
    const-wide/16 v13, 0x300

    .line 215
    .line 216
    and-long/2addr v13, v2

    .line 217
    cmp-long v13, v13, v25

    .line 218
    .line 219
    and-long v14, v2, v18

    .line 220
    .line 221
    cmp-long v14, v14, v25

    .line 222
    .line 223
    if-eqz v14, :cond_10

    .line 224
    .line 225
    iget-object v14, v1, Lq8/Bd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 226
    .line 227
    invoke-virtual {v14, v7}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 228
    .line 229
    .line 230
    iget-object v7, v1, Lq8/Bd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 231
    .line 232
    invoke-static {v7, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 233
    .line 234
    .line 235
    iget-object v5, v1, Lq8/Bd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 236
    .line 237
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 238
    .line 239
    .line 240
    sget v5, Landroidx/databinding/ViewDataBinding;->L:I

    .line 241
    .line 242
    const/4 v7, 0x4

    .line 243
    if-lt v5, v7, :cond_10

    .line 244
    .line 245
    iget-object v5, v1, Lq8/Bd;->Y:Landroid/widget/ImageView;

    .line 246
    .line 247
    invoke-virtual {v5, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 248
    .line 249
    .line 250
    :cond_10
    if-eqz v10, :cond_11

    .line 251
    .line 252
    iget-object v5, v1, Lq8/Bd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 253
    .line 254
    invoke-virtual {v5, v9}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 255
    .line 256
    .line 257
    :cond_11
    if-eqz v13, :cond_12

    .line 258
    .line 259
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 260
    .line 261
    move-object v10, v5

    .line 262
    check-cast v10, Lq8/w0;

    .line 263
    .line 264
    iget-object v11, v1, Lq8/Bd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 265
    .line 266
    const/16 v17, 0x0

    .line 267
    .line 268
    const/16 v18, 0x0

    .line 269
    .line 270
    const/4 v13, 0x0

    .line 271
    const/4 v14, 0x0

    .line 272
    const/4 v15, 0x0

    .line 273
    const/16 v16, 0x0

    .line 274
    .line 275
    const/16 v19, 0x0

    .line 276
    .line 277
    const/16 v20, 0x0

    .line 278
    .line 279
    invoke-static/range {v10 .. v20}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 280
    .line 281
    .line 282
    :cond_12
    and-long v9, v2, v21

    .line 283
    .line 284
    cmp-long v5, v9, v25

    .line 285
    .line 286
    if-eqz v5, :cond_13

    .line 287
    .line 288
    iget-object v5, v1, Lq8/Bd;->Y:Landroid/widget/ImageView;

    .line 289
    .line 290
    invoke-virtual {v5, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    :cond_13
    const-wide/16 v9, 0x200

    .line 294
    .line 295
    and-long/2addr v9, v2

    .line 296
    cmp-long v0, v9, v25

    .line 297
    .line 298
    if-eqz v0, :cond_14

    .line 299
    .line 300
    iget-object v0, v1, Lq8/Bd;->Y:Landroid/widget/ImageView;

    .line 301
    .line 302
    iget-object v5, v1, Lq8/Cd;->j0:LU8/d;

    .line 303
    .line 304
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 305
    .line 306
    .line 307
    :cond_14
    and-long v9, v2, v23

    .line 308
    .line 309
    cmp-long v0, v9, v25

    .line 310
    .line 311
    if-eqz v0, :cond_15

    .line 312
    .line 313
    iget-object v0, v1, Lq8/Bd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 314
    .line 315
    invoke-static {v0, v6, v4}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 316
    .line 317
    .line 318
    :cond_15
    and-long v2, v2, v27

    .line 319
    .line 320
    cmp-long v0, v2, v25

    .line 321
    .line 322
    if-eqz v0, :cond_16

    .line 323
    .line 324
    iget-object v0, v1, Lq8/Bd;->b0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 325
    .line 326
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 327
    .line 328
    invoke-direct {v1, v8}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 329
    .line 330
    .line 331
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 332
    .line 333
    .line 334
    :cond_16
    return-void

    .line 335
    :catchall_0
    move-exception v0

    .line 336
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 337
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Bd;->d0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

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

.method public final p0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/Bd;->i0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xdf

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

.method public final q0(Lz3/w;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Bd;->c0:Lz3/w;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x15e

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

.method public final setArtworkBGColor(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Bd;->g0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1a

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

.method public final setArtworkUrl(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Bd;->f0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1d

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

.method public final setEditable(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/Bd;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Cd;->k0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x79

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Cd;->k0:J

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
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Cd;->k0:J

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

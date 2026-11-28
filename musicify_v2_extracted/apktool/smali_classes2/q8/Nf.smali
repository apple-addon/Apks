.class public final Lq8/Nf;
.super Lq8/Mf;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final g0:Landroid/util/SparseIntArray;


# instance fields
.field public final d0:LU8/b;

.field public final e0:LU8/b;

.field public f0:J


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
    sput-object v0, Lq8/Nf;->g0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0192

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
    sget-object v0, Lq8/Nf;->g0:Landroid/util/SparseIntArray;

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
    check-cast v1, Landroid/widget/ProgressBar;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    aget-object v3, v0, v1

    .line 16
    .line 17
    move-object v7, v3

    .line 18
    check-cast v7, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    const/4 v3, 0x3

    .line 21
    aget-object v3, v0, v3

    .line 22
    .line 23
    move-object v8, v3

    .line 24
    check-cast v8, Landroid/widget/ImageView;

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    aget-object v4, v0, v3

    .line 28
    .line 29
    move-object v9, v4

    .line 30
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 31
    .line 32
    const/4 v4, 0x4

    .line 33
    aget-object v4, v0, v4

    .line 34
    .line 35
    move-object v10, v4

    .line 36
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 37
    .line 38
    move-object v4, p0

    .line 39
    move-object v5, p1

    .line 40
    move-object v6, p2

    .line 41
    invoke-direct/range {v4 .. v10}, Lq8/Mf;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 p0, -0x1

    .line 45
    .line 46
    iput-wide p0, v4, Lq8/Nf;->f0:J

    .line 47
    .line 48
    iget-object p0, v4, Lq8/Mf;->X:Landroid/widget/LinearLayout;

    .line 49
    .line 50
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    aget-object p0, v0, p0

    .line 55
    .line 56
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    iget-object p0, v4, Lq8/Mf;->Z:Landroid/view/View;

    .line 62
    .line 63
    check-cast p0, Landroid/widget/ImageView;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, v4, Lq8/Mf;->a0:Landroid/view/View;

    .line 69
    .line 70
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, v4, Lq8/Mf;->b0:Landroid/view/View;

    .line 76
    .line 77
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const p0, 0x7f0a02dc

    .line 83
    .line 84
    .line 85
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    new-instance p0, LU8/b;

    .line 89
    .line 90
    invoke-direct {p0, v4, v3}, LU8/b;-><init>(LU8/b$a;I)V

    .line 91
    .line 92
    .line 93
    iput-object p0, v4, Lq8/Nf;->d0:LU8/b;

    .line 94
    .line 95
    new-instance p0, LU8/b;

    .line 96
    .line 97
    invoke-direct {p0, v4, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 98
    .line 99
    .line 100
    iput-object p0, v4, Lq8/Nf;->e0:LU8/b;

    .line 101
    .line 102
    invoke-virtual {v4}, Lq8/Nf;->x()V

    .line 103
    .line 104
    .line 105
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
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/Nf;->f0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Nf;->f0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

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
    const/16 p3, 0xc3

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Nf;->f0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x4

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Nf;->f0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x75

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Nf;->f0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x8

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Nf;->f0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x157

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Nf;->f0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x10

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Nf;->f0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/Mf;->Y:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/Mf;->Y:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget-object p0, p0, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Nf;->f0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/Nf;->f0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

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
    const/16 v2, 0x5f

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/Mf;->Y:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/Nf;->f0:J

    .line 43
    .line 44
    const-wide/16 v3, 0x2

    .line 45
    .line 46
    or-long/2addr p1, v3

    .line 47
    iput-wide p1, p0, Lq8/Nf;->f0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v1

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
    return v0
.end method

.method public final l()V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Nf;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Nf;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Mf;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x3d

    .line 14
    .line 15
    and-long v8, v2, v6

    .line 16
    .line 17
    cmp-long v8, v8, v4

    .line 18
    .line 19
    const-wide/16 v9, 0x25

    .line 20
    .line 21
    const-wide/16 v11, 0x2000

    .line 22
    .line 23
    const-wide/16 v13, 0x4000

    .line 24
    .line 25
    const-wide/32 v15, 0x8000

    .line 26
    .line 27
    .line 28
    const/high16 v17, -0x40800000    # -1.0f

    .line 29
    .line 30
    const-wide/16 v18, 0x40

    .line 31
    .line 32
    const-wide/16 v20, 0x80

    .line 33
    .line 34
    const/16 v22, 0x1

    .line 35
    .line 36
    const-wide/16 v23, 0x31

    .line 37
    .line 38
    const-wide/16 v25, 0x29

    .line 39
    .line 40
    const/16 v27, 0x8

    .line 41
    .line 42
    const/16 v28, 0x0

    .line 43
    .line 44
    const/16 v29, 0x0

    .line 45
    .line 46
    if-eqz v8, :cond_12

    .line 47
    .line 48
    and-long v30, v2, v25

    .line 49
    .line 50
    cmp-long v8, v30, v4

    .line 51
    .line 52
    if-eqz v8, :cond_4

    .line 53
    .line 54
    if-eqz v0, :cond_0

    .line 55
    .line 56
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 57
    .line 58
    .line 59
    move-result v30

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    move/from16 v30, v28

    .line 62
    .line 63
    :goto_0
    if-eqz v8, :cond_2

    .line 64
    .line 65
    if-eqz v30, :cond_1

    .line 66
    .line 67
    or-long v2, v2, v20

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    or-long v2, v2, v18

    .line 71
    .line 72
    :cond_2
    :goto_1
    if-eqz v30, :cond_3

    .line 73
    .line 74
    move/from16 v8, v28

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    move/from16 v8, v27

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_4
    move/from16 v8, v28

    .line 81
    .line 82
    move/from16 v30, v8

    .line 83
    .line 84
    :goto_2
    and-long v31, v2, v23

    .line 85
    .line 86
    cmp-long v31, v31, v4

    .line 87
    .line 88
    if-eqz v31, :cond_a

    .line 89
    .line 90
    if-eqz v0, :cond_5

    .line 91
    .line 92
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getProgress()F

    .line 93
    .line 94
    .line 95
    move-result v29

    .line 96
    :cond_5
    cmpl-float v32, v29, v17

    .line 97
    .line 98
    if-nez v32, :cond_6

    .line 99
    .line 100
    move/from16 v32, v22

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_6
    move/from16 v32, v28

    .line 104
    .line 105
    :goto_3
    if-eqz v31, :cond_8

    .line 106
    .line 107
    if-eqz v32, :cond_7

    .line 108
    .line 109
    or-long/2addr v2, v15

    .line 110
    goto :goto_4

    .line 111
    :cond_7
    or-long/2addr v2, v13

    .line 112
    :cond_8
    :goto_4
    if-eqz v32, :cond_9

    .line 113
    .line 114
    move/from16 v31, v27

    .line 115
    .line 116
    goto :goto_5

    .line 117
    :cond_9
    move/from16 v31, v28

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_a
    move/from16 v31, v28

    .line 121
    .line 122
    move/from16 v32, v31

    .line 123
    .line 124
    :goto_5
    if-eqz v0, :cond_b

    .line 125
    .line 126
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 127
    .line 128
    .line 129
    move-result v33

    .line 130
    goto :goto_6

    .line 131
    :cond_b
    move/from16 v33, v28

    .line 132
    .line 133
    :goto_6
    and-long v34, v2, v6

    .line 134
    .line 135
    cmp-long v34, v34, v4

    .line 136
    .line 137
    if-eqz v34, :cond_d

    .line 138
    .line 139
    if-eqz v33, :cond_c

    .line 140
    .line 141
    or-long/2addr v2, v11

    .line 142
    goto :goto_7

    .line 143
    :cond_c
    const-wide/16 v34, 0x1000

    .line 144
    .line 145
    or-long v2, v2, v34

    .line 146
    .line 147
    :cond_d
    :goto_7
    and-long v34, v2, v9

    .line 148
    .line 149
    cmp-long v34, v34, v4

    .line 150
    .line 151
    if-eqz v34, :cond_11

    .line 152
    .line 153
    if-eqz v34, :cond_f

    .line 154
    .line 155
    if-nez v33, :cond_e

    .line 156
    .line 157
    const-wide/16 v34, 0x800

    .line 158
    .line 159
    :goto_8
    or-long v2, v2, v34

    .line 160
    .line 161
    goto :goto_9

    .line 162
    :cond_e
    const-wide/16 v34, 0x400

    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_f
    :goto_9
    if-nez v33, :cond_10

    .line 166
    .line 167
    move/from16 v34, v28

    .line 168
    .line 169
    goto :goto_a

    .line 170
    :cond_10
    move/from16 v34, v27

    .line 171
    .line 172
    :goto_a
    move-wide/from16 v36, v6

    .line 173
    .line 174
    move/from16 v6, v34

    .line 175
    .line 176
    move-wide/from16 v34, v36

    .line 177
    .line 178
    :goto_b
    move-wide/from16 v36, v4

    .line 179
    .line 180
    move/from16 v4, v31

    .line 181
    .line 182
    move/from16 v5, v32

    .line 183
    .line 184
    move-wide/from16 v31, v36

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_11
    move-wide/from16 v34, v6

    .line 188
    .line 189
    move/from16 v6, v28

    .line 190
    .line 191
    goto :goto_b

    .line 192
    :cond_12
    move-wide/from16 v31, v4

    .line 193
    .line 194
    move-wide/from16 v34, v6

    .line 195
    .line 196
    move/from16 v4, v28

    .line 197
    .line 198
    move v5, v4

    .line 199
    move v6, v5

    .line 200
    move v8, v6

    .line 201
    move/from16 v30, v8

    .line 202
    .line 203
    move/from16 v33, v30

    .line 204
    .line 205
    :goto_c
    and-long/2addr v11, v2

    .line 206
    cmp-long v7, v11, v31

    .line 207
    .line 208
    if-eqz v7, :cond_16

    .line 209
    .line 210
    if-eqz v0, :cond_13

    .line 211
    .line 212
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 213
    .line 214
    .line 215
    move-result v30

    .line 216
    :cond_13
    and-long v11, v2, v25

    .line 217
    .line 218
    cmp-long v7, v11, v31

    .line 219
    .line 220
    if-eqz v7, :cond_15

    .line 221
    .line 222
    if-eqz v30, :cond_14

    .line 223
    .line 224
    or-long v2, v2, v20

    .line 225
    .line 226
    goto :goto_d

    .line 227
    :cond_14
    or-long v2, v2, v18

    .line 228
    .line 229
    :cond_15
    :goto_d
    xor-int/lit8 v7, v30, 0x1

    .line 230
    .line 231
    goto :goto_e

    .line 232
    :cond_16
    move/from16 v7, v28

    .line 233
    .line 234
    :goto_e
    and-long v11, v2, v34

    .line 235
    .line 236
    cmp-long v11, v11, v31

    .line 237
    .line 238
    const-wide/16 v18, 0x200

    .line 239
    .line 240
    if-eqz v11, :cond_19

    .line 241
    .line 242
    if-eqz v33, :cond_17

    .line 243
    .line 244
    goto :goto_f

    .line 245
    :cond_17
    move/from16 v7, v28

    .line 246
    .line 247
    :goto_f
    if-eqz v11, :cond_1a

    .line 248
    .line 249
    if-eqz v7, :cond_18

    .line 250
    .line 251
    or-long v2, v2, v18

    .line 252
    .line 253
    goto :goto_10

    .line 254
    :cond_18
    const-wide/16 v11, 0x100

    .line 255
    .line 256
    or-long/2addr v2, v11

    .line 257
    goto :goto_10

    .line 258
    :cond_19
    move/from16 v7, v28

    .line 259
    .line 260
    :cond_1a
    :goto_10
    and-long v11, v2, v18

    .line 261
    .line 262
    cmp-long v11, v11, v31

    .line 263
    .line 264
    if-eqz v11, :cond_1f

    .line 265
    .line 266
    if-eqz v0, :cond_1b

    .line 267
    .line 268
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getProgress()F

    .line 269
    .line 270
    .line 271
    move-result v29

    .line 272
    :cond_1b
    cmpl-float v0, v29, v17

    .line 273
    .line 274
    if-nez v0, :cond_1c

    .line 275
    .line 276
    goto :goto_11

    .line 277
    :cond_1c
    move/from16 v22, v28

    .line 278
    .line 279
    :goto_11
    and-long v11, v2, v23

    .line 280
    .line 281
    cmp-long v0, v11, v31

    .line 282
    .line 283
    if-eqz v0, :cond_1d

    .line 284
    .line 285
    if-eqz v22, :cond_1e

    .line 286
    .line 287
    or-long/2addr v2, v15

    .line 288
    :cond_1d
    :goto_12
    move/from16 v5, v22

    .line 289
    .line 290
    goto :goto_13

    .line 291
    :cond_1e
    or-long/2addr v2, v13

    .line 292
    goto :goto_12

    .line 293
    :cond_1f
    :goto_13
    and-long v11, v2, v34

    .line 294
    .line 295
    cmp-long v0, v11, v31

    .line 296
    .line 297
    if-eqz v0, :cond_24

    .line 298
    .line 299
    if-eqz v7, :cond_20

    .line 300
    .line 301
    goto :goto_14

    .line 302
    :cond_20
    move/from16 v5, v28

    .line 303
    .line 304
    :goto_14
    if-eqz v0, :cond_22

    .line 305
    .line 306
    if-eqz v5, :cond_21

    .line 307
    .line 308
    const-wide/32 v11, 0x20000

    .line 309
    .line 310
    .line 311
    :goto_15
    or-long/2addr v2, v11

    .line 312
    goto :goto_16

    .line 313
    :cond_21
    const-wide/32 v11, 0x10000

    .line 314
    .line 315
    .line 316
    goto :goto_15

    .line 317
    :cond_22
    :goto_16
    if-eqz v5, :cond_23

    .line 318
    .line 319
    move/from16 v27, v28

    .line 320
    .line 321
    :cond_23
    move/from16 v0, v27

    .line 322
    .line 323
    goto :goto_17

    .line 324
    :cond_24
    move/from16 v0, v28

    .line 325
    .line 326
    :goto_17
    const-wide/16 v11, 0x20

    .line 327
    .line 328
    and-long/2addr v11, v2

    .line 329
    cmp-long v5, v11, v31

    .line 330
    .line 331
    if-eqz v5, :cond_25

    .line 332
    .line 333
    iget-object v5, v1, Lq8/Mf;->X:Landroid/widget/LinearLayout;

    .line 334
    .line 335
    iget-object v7, v1, Lq8/Nf;->e0:LU8/b;

    .line 336
    .line 337
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 338
    .line 339
    .line 340
    iget-object v5, v1, Lq8/Mf;->Z:Landroid/view/View;

    .line 341
    .line 342
    check-cast v5, Landroid/widget/ImageView;

    .line 343
    .line 344
    iget-object v7, v1, Lq8/Nf;->d0:LU8/b;

    .line 345
    .line 346
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 347
    .line 348
    .line 349
    :cond_25
    and-long/2addr v9, v2

    .line 350
    cmp-long v5, v9, v31

    .line 351
    .line 352
    if-eqz v5, :cond_26

    .line 353
    .line 354
    iget-object v5, v1, Lq8/Mf;->X:Landroid/widget/LinearLayout;

    .line 355
    .line 356
    invoke-virtual {v5, v6}, Landroid/view/View;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    :cond_26
    and-long v5, v2, v34

    .line 360
    .line 361
    cmp-long v5, v5, v31

    .line 362
    .line 363
    if-eqz v5, :cond_27

    .line 364
    .line 365
    iget-object v5, v1, Lq8/Mf;->Z:Landroid/view/View;

    .line 366
    .line 367
    check-cast v5, Landroid/widget/ImageView;

    .line 368
    .line 369
    invoke-virtual {v5, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 370
    .line 371
    .line 372
    :cond_27
    and-long v5, v2, v25

    .line 373
    .line 374
    cmp-long v0, v5, v31

    .line 375
    .line 376
    if-eqz v0, :cond_28

    .line 377
    .line 378
    iget-object v0, v1, Lq8/Mf;->a0:Landroid/view/View;

    .line 379
    .line 380
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 381
    .line 382
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 383
    .line 384
    .line 385
    :cond_28
    and-long v2, v2, v23

    .line 386
    .line 387
    cmp-long v0, v2, v31

    .line 388
    .line 389
    if-eqz v0, :cond_29

    .line 390
    .line 391
    iget-object v0, v1, Lq8/Mf;->b0:Landroid/view/View;

    .line 392
    .line 393
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 394
    .line 395
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 396
    .line 397
    .line 398
    :cond_29
    return-void

    .line 399
    :catchall_0
    move-exception v0

    .line 400
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 401
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Nf;->f0:J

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Nf;->f0:J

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

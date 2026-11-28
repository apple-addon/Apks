.class public final Lq8/R6;
.super Lq8/Q6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final i0:Landroid/util/SparseIntArray;


# instance fields
.field public final e0:Landroid/widget/RelativeLayout;

.field public final f0:LU8/b;

.field public final g0:LU8/b;

.field public h0:J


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
    sput-object v0, Lq8/R6;->i0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x4

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0ae8

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x5

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/R6;->i0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/view/View;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    aget-object v3, v0, v1

    .line 17
    .line 18
    move-object v7, v3

    .line 19
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    const/4 v10, 0x2

    .line 22
    aget-object v3, v0, v10

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v9, v3

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    const/4 v3, 0x5

    .line 34
    aget-object v3, v0, v3

    .line 35
    .line 36
    check-cast v3, Landroid/widget/LinearLayout;

    .line 37
    .line 38
    move-object v3, p0

    .line 39
    move-object v4, p1

    .line 40
    move-object v5, p2

    .line 41
    invoke-direct/range {v3 .. v9}, Lq8/Q6;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 42
    .line 43
    .line 44
    const-wide/16 p0, -0x1

    .line 45
    .line 46
    iput-wide p0, v3, Lq8/R6;->h0:J

    .line 47
    .line 48
    const-class p0, Lq8/w0;

    .line 49
    .line 50
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, v3, Lq8/Q6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 54
    .line 55
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, v3, Lq8/Q6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, v3, Lq8/Q6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const/4 p0, 0x0

    .line 69
    aget-object p0, v0, p0

    .line 70
    .line 71
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 72
    .line 73
    iput-object p0, v3, Lq8/R6;->e0:Landroid/widget/RelativeLayout;

    .line 74
    .line 75
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    const p0, 0x7f0a02dc

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    new-instance p0, LU8/b;

    .line 85
    .line 86
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 87
    .line 88
    .line 89
    iput-object p0, v3, Lq8/R6;->f0:LU8/b;

    .line 90
    .line 91
    new-instance p0, LU8/b;

    .line 92
    .line 93
    invoke-direct {p0, v3, v10}, LU8/b;-><init>(LU8/b$a;I)V

    .line 94
    .line 95
    .line 96
    iput-object p0, v3, Lq8/R6;->g0:LU8/b;

    .line 97
    .line 98
    invoke-virtual {v3}, Lq8/R6;->x()V

    .line 99
    .line 100
    .line 101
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
    iget-wide p2, p0, Lq8/R6;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/R6;->h0:J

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/R6;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/R6;->h0:J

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
    const/16 p3, 0x172

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/R6;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/R6;->h0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 57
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
    iget-object p2, p0, Lq8/Q6;->d0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/Q6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/Q6;->d0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget-object p0, p0, Lq8/Q6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 25
    .line 26
    .line 27
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/R6;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xfa

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput-boolean p1, p0, Lq8/Q6;->c0:Z

    .line 23
    .line 24
    monitor-enter p0

    .line 25
    :try_start_0
    iget-wide p1, p0, Lq8/R6;->h0:J

    .line 26
    .line 27
    const-wide/16 v2, 0x2

    .line 28
    .line 29
    or-long/2addr p1, v2

    .line 30
    iput-wide p1, p0, Lq8/R6;->h0:J

    .line 31
    .line 32
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw p1

    .line 43
    :cond_1
    const/16 v0, 0x5f

    .line 44
    .line 45
    if-ne v0, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 48
    .line 49
    invoke-virtual {p0, p2}, Lq8/R6;->p0(Lcom/apple/android/music/common/R0;)V

    .line 50
    .line 51
    .line 52
    return v1

    .line 53
    :cond_2
    const/4 p0, 0x0

    .line 54
    return p0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/R6;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/R6;->h0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Q6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/Q6;->c0:Z

    .line 14
    .line 15
    const-wide/16 v7, 0x39

    .line 16
    .line 17
    and-long/2addr v7, v2

    .line 18
    cmp-long v7, v7, v4

    .line 19
    .line 20
    const/16 v10, 0x8

    .line 21
    .line 22
    const-wide/16 v11, 0x29

    .line 23
    .line 24
    const-wide/16 v13, 0x40

    .line 25
    .line 26
    const-wide/16 v15, 0x80

    .line 27
    .line 28
    const-wide/16 v17, 0x31

    .line 29
    .line 30
    const/16 v19, 0x1

    .line 31
    .line 32
    const/16 v20, 0x0

    .line 33
    .line 34
    const/16 v21, 0x0

    .line 35
    .line 36
    if-eqz v7, :cond_c

    .line 37
    .line 38
    and-long v22, v2, v17

    .line 39
    .line 40
    cmp-long v7, v22, v4

    .line 41
    .line 42
    if-eqz v7, :cond_3

    .line 43
    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v22

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object/from16 v22, v20

    .line 52
    .line 53
    :goto_0
    if-nez v22, :cond_1

    .line 54
    .line 55
    move/from16 v23, v19

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    move/from16 v23, v21

    .line 59
    .line 60
    :goto_1
    if-eqz v7, :cond_4

    .line 61
    .line 62
    if-eqz v23, :cond_2

    .line 63
    .line 64
    or-long/2addr v2, v15

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    or-long/2addr v2, v13

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    move-object/from16 v22, v20

    .line 69
    .line 70
    move/from16 v23, v21

    .line 71
    .line 72
    :cond_4
    :goto_2
    and-long v24, v2, v11

    .line 73
    .line 74
    cmp-long v7, v24, v4

    .line 75
    .line 76
    if-eqz v7, :cond_9

    .line 77
    .line 78
    if-eqz v0, :cond_5

    .line 79
    .line 80
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v24

    .line 84
    :goto_3
    move-wide/from16 v25, v4

    .line 85
    .line 86
    goto :goto_4

    .line 87
    :cond_5
    move-object/from16 v24, v20

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :goto_4
    iget-object v4, v1, Lq8/Q6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 91
    .line 92
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    const v5, 0x7f14024d

    .line 97
    .line 98
    .line 99
    const-wide/16 v27, 0x21

    .line 100
    .line 101
    filled-new-array/range {v24 .. v24}, [Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v8

    .line 105
    invoke-virtual {v4, v5, v8}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    if-nez v24, :cond_6

    .line 110
    .line 111
    move/from16 v5, v19

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_6
    move/from16 v5, v21

    .line 115
    .line 116
    :goto_5
    if-eqz v7, :cond_8

    .line 117
    .line 118
    if-eqz v5, :cond_7

    .line 119
    .line 120
    const-wide/16 v7, 0x800

    .line 121
    .line 122
    :goto_6
    or-long/2addr v2, v7

    .line 123
    goto :goto_7

    .line 124
    :cond_7
    const-wide/16 v7, 0x400

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_8
    :goto_7
    if-eqz v5, :cond_a

    .line 128
    .line 129
    move v5, v10

    .line 130
    goto :goto_8

    .line 131
    :cond_9
    move-wide/from16 v25, v4

    .line 132
    .line 133
    const-wide/16 v27, 0x21

    .line 134
    .line 135
    move-object/from16 v4, v20

    .line 136
    .line 137
    :cond_a
    move/from16 v5, v21

    .line 138
    .line 139
    :goto_8
    and-long v7, v2, v27

    .line 140
    .line 141
    cmp-long v7, v7, v25

    .line 142
    .line 143
    if-eqz v7, :cond_b

    .line 144
    .line 145
    invoke-static {v0}, Lq8/G0;->j(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    goto :goto_9

    .line 150
    :cond_b
    move/from16 v7, v21

    .line 151
    .line 152
    goto :goto_9

    .line 153
    :cond_c
    move-wide/from16 v25, v4

    .line 154
    .line 155
    const-wide/16 v27, 0x21

    .line 156
    .line 157
    move-object/from16 v4, v20

    .line 158
    .line 159
    move-object/from16 v22, v4

    .line 160
    .line 161
    move/from16 v5, v21

    .line 162
    .line 163
    move v7, v5

    .line 164
    move/from16 v23, v7

    .line 165
    .line 166
    :goto_9
    const-wide/16 v8, 0x33

    .line 167
    .line 168
    and-long v29, v2, v8

    .line 169
    .line 170
    cmp-long v24, v29, v25

    .line 171
    .line 172
    const-wide/16 v29, 0x1000

    .line 173
    .line 174
    if-eqz v24, :cond_e

    .line 175
    .line 176
    if-eqz v24, :cond_e

    .line 177
    .line 178
    if-eqz v6, :cond_d

    .line 179
    .line 180
    const-wide/16 v31, 0x2000

    .line 181
    .line 182
    or-long v2, v2, v31

    .line 183
    .line 184
    goto :goto_a

    .line 185
    :cond_d
    or-long v2, v2, v29

    .line 186
    .line 187
    :cond_e
    :goto_a
    and-long v29, v2, v29

    .line 188
    .line 189
    cmp-long v24, v29, v25

    .line 190
    .line 191
    if-eqz v24, :cond_12

    .line 192
    .line 193
    if-eqz v0, :cond_f

    .line 194
    .line 195
    invoke-interface {v0}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v22

    .line 199
    :cond_f
    if-nez v22, :cond_10

    .line 200
    .line 201
    move/from16 v23, v19

    .line 202
    .line 203
    goto :goto_b

    .line 204
    :cond_10
    move/from16 v23, v21

    .line 205
    .line 206
    :goto_b
    and-long v29, v2, v17

    .line 207
    .line 208
    cmp-long v24, v29, v25

    .line 209
    .line 210
    if-eqz v24, :cond_12

    .line 211
    .line 212
    if-eqz v23, :cond_11

    .line 213
    .line 214
    or-long/2addr v2, v15

    .line 215
    goto :goto_c

    .line 216
    :cond_11
    or-long/2addr v2, v13

    .line 217
    :cond_12
    :goto_c
    and-long v13, v2, v8

    .line 218
    .line 219
    cmp-long v13, v13, v25

    .line 220
    .line 221
    if-eqz v13, :cond_16

    .line 222
    .line 223
    if-eqz v6, :cond_13

    .line 224
    .line 225
    goto :goto_d

    .line 226
    :cond_13
    move/from16 v19, v23

    .line 227
    .line 228
    :goto_d
    if-eqz v13, :cond_15

    .line 229
    .line 230
    if-eqz v19, :cond_14

    .line 231
    .line 232
    const-wide/16 v13, 0x200

    .line 233
    .line 234
    :goto_e
    or-long/2addr v2, v13

    .line 235
    goto :goto_f

    .line 236
    :cond_14
    const-wide/16 v13, 0x100

    .line 237
    .line 238
    goto :goto_e

    .line 239
    :cond_15
    :goto_f
    if-eqz v19, :cond_16

    .line 240
    .line 241
    goto :goto_10

    .line 242
    :cond_16
    move/from16 v10, v21

    .line 243
    .line 244
    :goto_10
    and-long v13, v2, v17

    .line 245
    .line 246
    cmp-long v6, v13, v25

    .line 247
    .line 248
    if-eqz v6, :cond_18

    .line 249
    .line 250
    if-eqz v23, :cond_17

    .line 251
    .line 252
    const-string v22, ""

    .line 253
    .line 254
    :cond_17
    invoke-static/range {v22 .. v22}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 255
    .line 256
    .line 257
    move-result-object v20

    .line 258
    :cond_18
    move-object/from16 v13, v20

    .line 259
    .line 260
    and-long/2addr v11, v2

    .line 261
    cmp-long v11, v11, v25

    .line 262
    .line 263
    if-eqz v11, :cond_1a

    .line 264
    .line 265
    sget v11, Landroidx/databinding/ViewDataBinding;->L:I

    .line 266
    .line 267
    const/4 v12, 0x4

    .line 268
    if-lt v11, v12, :cond_19

    .line 269
    .line 270
    iget-object v11, v1, Lq8/Q6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 271
    .line 272
    invoke-virtual {v11, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 273
    .line 274
    .line 275
    :cond_19
    iget-object v4, v1, Lq8/R6;->e0:Landroid/widget/RelativeLayout;

    .line 276
    .line 277
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 278
    .line 279
    .line 280
    :cond_1a
    and-long v4, v2, v27

    .line 281
    .line 282
    cmp-long v4, v4, v25

    .line 283
    .line 284
    if-eqz v4, :cond_1b

    .line 285
    .line 286
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 287
    .line 288
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 289
    .line 290
    .line 291
    move-result-object v4

    .line 292
    iget-object v5, v1, Lq8/Q6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 293
    .line 294
    invoke-virtual {v4, v5, v0, v7}, Lq8/W2;->G(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 295
    .line 296
    .line 297
    iget-object v4, v1, Lq8/Q6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 298
    .line 299
    iget-object v5, v1, Lq8/R6;->f0:LU8/b;

    .line 300
    .line 301
    invoke-static {v4, v5, v7}, LI2/f;->b(Landroid/view/View;LU8/b;Z)V

    .line 302
    .line 303
    .line 304
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 305
    .line 306
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 307
    .line 308
    .line 309
    move-result-object v4

    .line 310
    iget-object v5, v1, Lq8/Q6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 311
    .line 312
    invoke-interface {v4, v5, v0}, Lq8/w0;->l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 313
    .line 314
    .line 315
    :cond_1b
    if-eqz v6, :cond_1c

    .line 316
    .line 317
    iget-object v0, v1, Lq8/Q6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 318
    .line 319
    invoke-static {v0, v13}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 320
    .line 321
    .line 322
    :cond_1c
    and-long v4, v2, v8

    .line 323
    .line 324
    cmp-long v0, v4, v25

    .line 325
    .line 326
    if-eqz v0, :cond_1d

    .line 327
    .line 328
    iget-object v0, v1, Lq8/Q6;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 329
    .line 330
    invoke-virtual {v0, v10}, Landroid/view/View;->setVisibility(I)V

    .line 331
    .line 332
    .line 333
    :cond_1d
    const-wide/16 v4, 0x20

    .line 334
    .line 335
    and-long/2addr v2, v4

    .line 336
    cmp-long v0, v2, v25

    .line 337
    .line 338
    if-eqz v0, :cond_1e

    .line 339
    .line 340
    iget-object v0, v1, Lq8/Q6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 341
    .line 342
    iget-object v1, v1, Lq8/R6;->g0:LU8/b;

    .line 343
    .line 344
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 345
    .line 346
    .line 347
    :cond_1e
    return-void

    .line 348
    :catchall_0
    move-exception v0

    .line 349
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 350
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Q6;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/R6;->h0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/R6;->h0:J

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

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Q6;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/R6;->h0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/R6;->h0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/R6;->h0:J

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
    iput-wide v0, p0, Lq8/R6;->h0:J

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

.class public final Lq8/q7;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/Monogram;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-direct {p0, p1, p2, v2}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 9
    .line 10
    .line 11
    const-wide/16 v3, -0x1

    .line 12
    .line 13
    iput-wide v3, p0, Lq8/q7;->g0:J

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    aget-object p1, v0, p1

    .line 17
    .line 18
    check-cast p1, Landroid/widget/LinearLayout;

    .line 19
    .line 20
    iput-object p1, p0, Lq8/q7;->a0:Landroid/widget/LinearLayout;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    aget-object p1, v0, v2

    .line 26
    .line 27
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 28
    .line 29
    iput-object p1, p0, Lq8/q7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    aget-object p1, v0, p1

    .line 36
    .line 37
    check-cast p1, Lcom/apple/android/music/common/views/Monogram;

    .line 38
    .line 39
    iput-object p1, p0, Lq8/q7;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x3

    .line 45
    aget-object p1, v0, p1

    .line 46
    .line 47
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    iput-object p1, p0, Lq8/q7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x4

    .line 55
    aget-object p1, v0, p1

    .line 56
    .line 57
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    iput-object p1, p0, Lq8/q7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const p1, 0x7f0a02dc

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p1, LU8/b;

    .line 71
    .line 72
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lq8/q7;->f0:LU8/b;

    .line 76
    .line 77
    invoke-virtual {p0}, Lq8/q7;->x()V

    .line 78
    .line 79
    .line 80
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
    iget-wide p2, p0, Lq8/q7;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/q7;->g0:J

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
    iget-wide p2, p0, Lq8/q7;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/q7;->g0:J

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
    const/16 p3, 0xbe

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/q7;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/q7;->g0:J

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
    const/16 p3, 0xbf

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/q7;->g0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/q7;->g0:J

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
    iget-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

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
    const/16 v1, 0x150

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lq8/b1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/q7;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/q7;->g0:J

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
    const/4 v1, 0x0

    .line 34
    const/16 v2, 0x5c

    .line 35
    .line 36
    if-ne v2, p1, :cond_1

    .line 37
    .line 38
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/q7;->g0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/q7;->g0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x5f

    .line 65
    .line 66
    if-ne v2, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/q7;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/q7;->g0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/q7;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/q7;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x79

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const/4 v6, 0x4

    .line 19
    const-wide/16 v7, 0x41

    .line 20
    .line 21
    const-wide/16 v10, 0x100

    .line 22
    .line 23
    const-wide/16 v12, 0x71

    .line 24
    .line 25
    const-wide/16 v17, 0x51

    .line 26
    .line 27
    const/4 v14, 0x1

    .line 28
    const-wide/16 v15, 0x49

    .line 29
    .line 30
    const/16 v19, 0x0

    .line 31
    .line 32
    const/16 v20, 0x0

    .line 33
    .line 34
    const/16 v21, 0x0

    .line 35
    .line 36
    if-eqz v0, :cond_f

    .line 37
    .line 38
    and-long v22, v2, v15

    .line 39
    .line 40
    cmp-long v0, v22, v4

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    if-eqz v9, :cond_0

    .line 45
    .line 46
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v22

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move-object/from16 v22, v19

    .line 52
    .line 53
    :goto_0
    if-nez v22, :cond_1

    .line 54
    .line 55
    move/from16 v23, v14

    .line 56
    .line 57
    :goto_1
    move-wide/from16 v24, v4

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_1
    move/from16 v23, v20

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :goto_2
    iget-object v4, v1, Lq8/q7;->a0:Landroid/widget/LinearLayout;

    .line 64
    .line 65
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    const v5, 0x7f1409d6

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    filled-new-array/range {v22 .. v22}, [Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v4

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    if-eqz v23, :cond_2

    .line 87
    .line 88
    const-wide/16 v26, 0x400

    .line 89
    .line 90
    :goto_3
    or-long v2, v2, v26

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_2
    const-wide/16 v26, 0x200

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_3
    move-wide/from16 v24, v4

    .line 97
    .line 98
    move-object/from16 v4, v19

    .line 99
    .line 100
    move-object/from16 v22, v4

    .line 101
    .line 102
    move/from16 v23, v20

    .line 103
    .line 104
    :cond_4
    :goto_4
    and-long v26, v2, v12

    .line 105
    .line 106
    cmp-long v0, v26, v24

    .line 107
    .line 108
    if-eqz v0, :cond_9

    .line 109
    .line 110
    if-eqz v9, :cond_5

    .line 111
    .line 112
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    goto :goto_5

    .line 121
    :cond_5
    move-object/from16 v0, v19

    .line 122
    .line 123
    move-object v5, v0

    .line 124
    :goto_5
    and-long v26, v2, v17

    .line 125
    .line 126
    cmp-long v26, v26, v24

    .line 127
    .line 128
    if-eqz v26, :cond_8

    .line 129
    .line 130
    if-nez v0, :cond_6

    .line 131
    .line 132
    move/from16 v27, v14

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_6
    move/from16 v27, v20

    .line 136
    .line 137
    :goto_6
    if-eqz v26, :cond_a

    .line 138
    .line 139
    if-eqz v27, :cond_7

    .line 140
    .line 141
    or-long/2addr v2, v10

    .line 142
    goto :goto_8

    .line 143
    :cond_7
    const-wide/16 v28, 0x80

    .line 144
    .line 145
    or-long v2, v2, v28

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_8
    :goto_7
    move/from16 v27, v20

    .line 149
    .line 150
    goto :goto_8

    .line 151
    :cond_9
    move-object/from16 v0, v19

    .line 152
    .line 153
    move-object v5, v0

    .line 154
    goto :goto_7

    .line 155
    :cond_a
    :goto_8
    and-long v28, v2, v7

    .line 156
    .line 157
    cmp-long v26, v28, v24

    .line 158
    .line 159
    move-wide/from16 v28, v7

    .line 160
    .line 161
    if-eqz v26, :cond_e

    .line 162
    .line 163
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 164
    .line 165
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 166
    .line 167
    .line 168
    move-result-object v7

    .line 169
    sget-object v8, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 170
    .line 171
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    move-wide/from16 v30, v10

    .line 176
    .line 177
    const/4 v10, 0x3

    .line 178
    if-eq v8, v10, :cond_d

    .line 179
    .line 180
    if-eq v8, v6, :cond_c

    .line 181
    .line 182
    const/4 v10, 0x6

    .line 183
    if-eq v8, v10, :cond_b

    .line 184
    .line 185
    const-string v7, ""

    .line 186
    .line 187
    goto :goto_9

    .line 188
    :cond_b
    const v8, 0x7f1407e6

    .line 189
    .line 190
    .line 191
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v7

    .line 195
    goto :goto_9

    .line 196
    :cond_c
    const v8, 0x7f1407e7

    .line 197
    .line 198
    .line 199
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    goto :goto_9

    .line 204
    :cond_d
    const v8, 0x7f1407e5

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v7

    .line 211
    :goto_9
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 212
    .line 213
    .line 214
    move-result v21

    .line 215
    move-object v8, v0

    .line 216
    :goto_a
    move/from16 v0, v21

    .line 217
    .line 218
    move-object/from16 v10, v22

    .line 219
    .line 220
    goto :goto_b

    .line 221
    :cond_e
    move-wide/from16 v30, v10

    .line 222
    .line 223
    move-object v8, v0

    .line 224
    move-object/from16 v7, v19

    .line 225
    .line 226
    goto :goto_a

    .line 227
    :cond_f
    move-wide/from16 v24, v4

    .line 228
    .line 229
    move-wide/from16 v28, v7

    .line 230
    .line 231
    move-wide/from16 v30, v10

    .line 232
    .line 233
    move-object/from16 v4, v19

    .line 234
    .line 235
    move-object v5, v4

    .line 236
    move-object v7, v5

    .line 237
    move-object v8, v7

    .line 238
    move-object v10, v8

    .line 239
    move/from16 v23, v20

    .line 240
    .line 241
    move/from16 v27, v23

    .line 242
    .line 243
    move/from16 v0, v21

    .line 244
    .line 245
    :goto_b
    and-long v21, v2, v15

    .line 246
    .line 247
    cmp-long v11, v21, v24

    .line 248
    .line 249
    if-eqz v11, :cond_11

    .line 250
    .line 251
    if-eqz v23, :cond_10

    .line 252
    .line 253
    const-string v11, ""

    .line 254
    .line 255
    goto :goto_c

    .line 256
    :cond_10
    move-object v11, v10

    .line 257
    :goto_c
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 258
    .line 259
    .line 260
    move-result-object v19

    .line 261
    :cond_11
    move-object/from16 v11, v19

    .line 262
    .line 263
    and-long v21, v2, v30

    .line 264
    .line 265
    cmp-long v19, v21, v24

    .line 266
    .line 267
    if-eqz v19, :cond_13

    .line 268
    .line 269
    if-eqz v9, :cond_12

    .line 270
    .line 271
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 272
    .line 273
    .line 274
    move-result v19

    .line 275
    move-wide/from16 v21, v12

    .line 276
    .line 277
    move/from16 v12, v19

    .line 278
    .line 279
    goto :goto_d

    .line 280
    :cond_12
    move-wide/from16 v21, v12

    .line 281
    .line 282
    move/from16 v12, v20

    .line 283
    .line 284
    :goto_d
    const/16 v13, 0x25

    .line 285
    .line 286
    if-ne v12, v13, :cond_14

    .line 287
    .line 288
    goto :goto_e

    .line 289
    :cond_13
    move-wide/from16 v21, v12

    .line 290
    .line 291
    :cond_14
    move/from16 v14, v20

    .line 292
    .line 293
    :goto_e
    and-long v12, v2, v17

    .line 294
    .line 295
    cmp-long v12, v12, v24

    .line 296
    .line 297
    if-eqz v12, :cond_19

    .line 298
    .line 299
    if-eqz v27, :cond_15

    .line 300
    .line 301
    goto :goto_f

    .line 302
    :cond_15
    move/from16 v14, v20

    .line 303
    .line 304
    :goto_f
    if-eqz v12, :cond_17

    .line 305
    .line 306
    if-eqz v14, :cond_16

    .line 307
    .line 308
    const-wide/16 v12, 0x1000

    .line 309
    .line 310
    :goto_10
    or-long/2addr v2, v12

    .line 311
    goto :goto_11

    .line 312
    :cond_16
    const-wide/16 v12, 0x800

    .line 313
    .line 314
    goto :goto_10

    .line 315
    :cond_17
    :goto_11
    if-eqz v14, :cond_18

    .line 316
    .line 317
    goto :goto_12

    .line 318
    :cond_18
    const/16 v20, 0x8

    .line 319
    .line 320
    :cond_19
    :goto_12
    and-long v12, v2, v15

    .line 321
    .line 322
    cmp-long v12, v12, v24

    .line 323
    .line 324
    if-eqz v12, :cond_1b

    .line 325
    .line 326
    sget v12, Landroidx/databinding/ViewDataBinding;->L:I

    .line 327
    .line 328
    if-lt v12, v6, :cond_1a

    .line 329
    .line 330
    iget-object v6, v1, Lq8/q7;->a0:Landroid/widget/LinearLayout;

    .line 331
    .line 332
    invoke-virtual {v6, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 333
    .line 334
    .line 335
    :cond_1a
    iget-object v4, v1, Lq8/q7;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 336
    .line 337
    invoke-virtual {v4, v10}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    iget-object v4, v1, Lq8/q7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 341
    .line 342
    invoke-static {v4, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 343
    .line 344
    .line 345
    :cond_1b
    const-wide/16 v10, 0x40

    .line 346
    .line 347
    and-long/2addr v10, v2

    .line 348
    cmp-long v4, v10, v24

    .line 349
    .line 350
    if-eqz v4, :cond_1c

    .line 351
    .line 352
    iget-object v4, v1, Lq8/q7;->a0:Landroid/widget/LinearLayout;

    .line 353
    .line 354
    iget-object v6, v1, Lq8/q7;->f0:LU8/b;

    .line 355
    .line 356
    invoke-virtual {v4, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 357
    .line 358
    .line 359
    :cond_1c
    and-long v10, v2, v28

    .line 360
    .line 361
    cmp-long v4, v10, v24

    .line 362
    .line 363
    if-eqz v4, :cond_1d

    .line 364
    .line 365
    iget-object v4, v1, Lq8/q7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 366
    .line 367
    invoke-virtual {v4, v0}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 368
    .line 369
    .line 370
    iget-object v0, v1, Lq8/q7;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 371
    .line 372
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 373
    .line 374
    .line 375
    iget-object v0, v1, Lq8/q7;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 376
    .line 377
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 378
    .line 379
    .line 380
    :cond_1d
    and-long v6, v2, v21

    .line 381
    .line 382
    cmp-long v0, v6, v24

    .line 383
    .line 384
    if-eqz v0, :cond_1e

    .line 385
    .line 386
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 387
    .line 388
    move-object v6, v0

    .line 389
    check-cast v6, Lq8/w0;

    .line 390
    .line 391
    iget-object v7, v1, Lq8/q7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 392
    .line 393
    const/4 v13, 0x0

    .line 394
    const/4 v14, 0x0

    .line 395
    const/4 v10, 0x0

    .line 396
    const/4 v11, 0x0

    .line 397
    const/4 v15, 0x0

    .line 398
    const/16 v16, 0x0

    .line 399
    .line 400
    move-object v12, v5

    .line 401
    move/from16 v0, v20

    .line 402
    .line 403
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 404
    .line 405
    .line 406
    goto :goto_13

    .line 407
    :cond_1e
    move/from16 v0, v20

    .line 408
    .line 409
    :goto_13
    and-long v2, v2, v17

    .line 410
    .line 411
    cmp-long v2, v2, v24

    .line 412
    .line 413
    if-eqz v2, :cond_1f

    .line 414
    .line 415
    iget-object v1, v1, Lq8/q7;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 416
    .line 417
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 418
    .line 419
    .line 420
    :cond_1f
    return-void

    .line 421
    :catchall_0
    move-exception v0

    .line 422
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 423
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/q7;->g0:J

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/q7;->g0:J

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

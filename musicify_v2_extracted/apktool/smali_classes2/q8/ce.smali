.class public final Lq8/ce;
.super Lq8/Ib;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:LU8/c;

.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    const/4 v0, 0x4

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
    iput-wide v3, p0, Lq8/ce;->g0:J

    .line 14
    .line 15
    const-class p1, Lq8/w0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    aget-object p1, v0, p1

    .line 22
    .line 23
    check-cast p1, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    iput-object p1, p0, Lq8/ce;->a0:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    aget-object p1, v0, v2

    .line 31
    .line 32
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    iput-object p1, p0, Lq8/ce;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x2

    .line 40
    aget-object v3, v0, p1

    .line 41
    .line 42
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    iput-object v3, p0, Lq8/ce;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 v3, 0x3

    .line 50
    aget-object v0, v0, v3

    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    iput-object v0, p0, Lq8/ce;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const v0, 0x7f0a02dc

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    new-instance p2, LU8/c;

    .line 66
    .line 67
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/ce;->e0:LU8/c;

    .line 71
    .line 72
    new-instance p1, LU8/b;

    .line 73
    .line 74
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lq8/ce;->f0:LU8/b;

    .line 78
    .line 79
    invoke-virtual {p0}, Lq8/ce;->x()V

    .line 80
    .line 81
    .line 82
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
    check-cast p3, Lcom/apple/android/music/model/Editor;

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
    iget-wide p2, p0, Lq8/ce;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/ce;->g0:J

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/ce;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/ce;->g0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/Ib;->X:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Ib;->Y:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/Editor;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/Ib;->X:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Ib;->Y:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/model/Editor;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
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
    iput p1, p0, Lq8/Ib;->Y:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/ce;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/ce;->g0:J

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
    check-cast p2, Lcom/apple/android/music/model/Editor;

    .line 39
    .line 40
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 41
    .line 42
    .line 43
    iput-object p2, p0, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/ce;->g0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/ce;->g0:J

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
    iput-object p2, p0, Lq8/Ib;->X:Lcom/apple/android/music/common/R0;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/ce;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/ce;->g0:J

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
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ce;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ce;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/Ib;->Y:I

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Ib;->Z:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    move-object v10, v6

    .line 16
    check-cast v10, Lcom/apple/android/music/model/Editor;

    .line 17
    .line 18
    const-wide/16 v6, 0x1b

    .line 19
    .line 20
    and-long/2addr v6, v2

    .line 21
    cmp-long v6, v6, v4

    .line 22
    .line 23
    const-wide/16 v7, 0x19

    .line 24
    .line 25
    const-wide/16 v11, 0x11

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v13, 0x0

    .line 29
    const/4 v14, 0x0

    .line 30
    if-eqz v6, :cond_b

    .line 31
    .line 32
    and-long v15, v2, v11

    .line 33
    .line 34
    cmp-long v6, v15, v4

    .line 35
    .line 36
    if-eqz v6, :cond_9

    .line 37
    .line 38
    if-eqz v10, :cond_0

    .line 39
    .line 40
    invoke-virtual {v10}, Lcom/apple/android/music/model/Editor;->getShortName()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v14

    .line 44
    invoke-virtual {v10}, Lcom/apple/android/music/model/Editor;->getTitle()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v15

    .line 48
    invoke-virtual {v10}, Lcom/apple/android/music/model/BaseContentItem;->getPosition()I

    .line 49
    .line 50
    .line 51
    move-result v16

    .line 52
    invoke-virtual {v10}, Lcom/apple/android/music/model/BaseContentItem;->getImageAspectRatio()F

    .line 53
    .line 54
    .line 55
    move-result v17

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move-object v15, v9

    .line 58
    move/from16 v16, v13

    .line 59
    .line 60
    move/from16 v17, v14

    .line 61
    .line 62
    move-object v14, v15

    .line 63
    :goto_0
    const/16 v18, 0x1

    .line 64
    .line 65
    if-nez v15, :cond_1

    .line 66
    .line 67
    move/from16 v19, v18

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_1
    move/from16 v19, v13

    .line 71
    .line 72
    :goto_1
    if-lez v16, :cond_2

    .line 73
    .line 74
    move/from16 v16, v18

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_2
    move/from16 v16, v13

    .line 78
    .line 79
    :goto_2
    if-eqz v6, :cond_4

    .line 80
    .line 81
    if-eqz v19, :cond_3

    .line 82
    .line 83
    const-wide/16 v20, 0x100

    .line 84
    .line 85
    :goto_3
    or-long v2, v2, v20

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_3
    const-wide/16 v20, 0x80

    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_4
    :goto_4
    and-long v20, v2, v11

    .line 92
    .line 93
    cmp-long v6, v20, v4

    .line 94
    .line 95
    if-eqz v6, :cond_6

    .line 96
    .line 97
    if-eqz v16, :cond_5

    .line 98
    .line 99
    const-wide/16 v20, 0x40

    .line 100
    .line 101
    :goto_5
    or-long v2, v2, v20

    .line 102
    .line 103
    goto :goto_6

    .line 104
    :cond_5
    const-wide/16 v20, 0x20

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_6
    :goto_6
    if-eqz v19, :cond_7

    .line 108
    .line 109
    const/16 v13, 0x8

    .line 110
    .line 111
    :cond_7
    if-eqz v16, :cond_8

    .line 112
    .line 113
    goto :goto_7

    .line 114
    :cond_8
    const/4 v6, 0x2

    .line 115
    move/from16 v18, v6

    .line 116
    .line 117
    :goto_7
    move v6, v13

    .line 118
    move/from16 v13, v18

    .line 119
    .line 120
    goto :goto_8

    .line 121
    :cond_9
    move-object v15, v9

    .line 122
    move v6, v13

    .line 123
    move/from16 v17, v14

    .line 124
    .line 125
    move-object v14, v15

    .line 126
    :goto_8
    and-long v18, v2, v7

    .line 127
    .line 128
    cmp-long v16, v18, v4

    .line 129
    .line 130
    if-eqz v16, :cond_a

    .line 131
    .line 132
    if-eqz v10, :cond_a

    .line 133
    .line 134
    invoke-virtual {v10}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v9

    .line 138
    :cond_a
    move-object/from16 v18, v14

    .line 139
    .line 140
    move v14, v6

    .line 141
    move-object v6, v9

    .line 142
    move-object/from16 v9, v18

    .line 143
    .line 144
    move-wide/from16 v18, v4

    .line 145
    .line 146
    move/from16 v4, v17

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_b
    move-wide/from16 v18, v4

    .line 150
    .line 151
    move-object v6, v9

    .line 152
    move-object v15, v6

    .line 153
    move v4, v14

    .line 154
    move v14, v13

    .line 155
    :goto_9
    const-wide/16 v16, 0x10

    .line 156
    .line 157
    and-long v16, v2, v16

    .line 158
    .line 159
    cmp-long v5, v16, v18

    .line 160
    .line 161
    if-eqz v5, :cond_c

    .line 162
    .line 163
    iget-object v5, v1, Lq8/ce;->a0:Landroid/widget/LinearLayout;

    .line 164
    .line 165
    move-wide/from16 v16, v7

    .line 166
    .line 167
    iget-object v7, v1, Lq8/ce;->f0:LU8/b;

    .line 168
    .line 169
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 170
    .line 171
    .line 172
    iget-object v5, v1, Lq8/ce;->a0:Landroid/widget/LinearLayout;

    .line 173
    .line 174
    iget-object v7, v1, Lq8/ce;->e0:LU8/c;

    .line 175
    .line 176
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 177
    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_c
    move-wide/from16 v16, v7

    .line 181
    .line 182
    :goto_a
    and-long v7, v2, v11

    .line 183
    .line 184
    cmp-long v5, v7, v18

    .line 185
    .line 186
    if-eqz v5, :cond_d

    .line 187
    .line 188
    iget-object v5, v1, Lq8/ce;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 189
    .line 190
    invoke-virtual {v5, v4}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 191
    .line 192
    .line 193
    iget-object v4, v1, Lq8/ce;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 194
    .line 195
    invoke-virtual {v4, v13}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 196
    .line 197
    .line 198
    iget-object v4, v1, Lq8/ce;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 199
    .line 200
    invoke-static {v4, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 201
    .line 202
    .line 203
    iget-object v4, v1, Lq8/ce;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 204
    .line 205
    invoke-static {v4, v10}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 206
    .line 207
    .line 208
    iget-object v4, v1, Lq8/ce;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 209
    .line 210
    invoke-static {v4, v15}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 211
    .line 212
    .line 213
    iget-object v4, v1, Lq8/ce;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 214
    .line 215
    invoke-virtual {v4, v14}, Landroid/view/View;->setVisibility(I)V

    .line 216
    .line 217
    .line 218
    iget-object v4, v1, Lq8/ce;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 219
    .line 220
    invoke-static {v4, v10}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 221
    .line 222
    .line 223
    :cond_d
    and-long v4, v2, v16

    .line 224
    .line 225
    cmp-long v4, v4, v18

    .line 226
    .line 227
    if-eqz v4, :cond_e

    .line 228
    .line 229
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 230
    .line 231
    move-object v7, v4

    .line 232
    check-cast v7, Lq8/w0;

    .line 233
    .line 234
    iget-object v8, v1, Lq8/ce;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 235
    .line 236
    sget-object v12, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 237
    .line 238
    const/4 v14, 0x0

    .line 239
    const/4 v15, 0x0

    .line 240
    const/4 v11, 0x0

    .line 241
    const/4 v13, 0x0

    .line 242
    const/16 v16, 0x0

    .line 243
    .line 244
    const/16 v17, 0x0

    .line 245
    .line 246
    move-object v9, v6

    .line 247
    invoke-static/range {v7 .. v17}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 248
    .line 249
    .line 250
    :cond_e
    const-wide/16 v4, 0x13

    .line 251
    .line 252
    and-long/2addr v2, v4

    .line 253
    cmp-long v2, v2, v18

    .line 254
    .line 255
    if-eqz v2, :cond_f

    .line 256
    .line 257
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 258
    .line 259
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    iget-object v1, v1, Lq8/ce;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 264
    .line 265
    invoke-interface {v2, v0, v1, v10}, Lq8/w0;->a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 266
    .line 267
    .line 268
    :cond_f
    return-void

    .line 269
    :catchall_0
    move-exception v0

    .line 270
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 271
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ce;->g0:J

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
    const-wide/16 v0, 0x10

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/ce;->g0:J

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

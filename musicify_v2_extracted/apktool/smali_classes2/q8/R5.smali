.class public final Lq8/R5;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:LU8/b;

.field public final f0:LU8/c;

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
    iput-wide v3, p0, Lq8/R5;->g0:J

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
    iput-object p1, p0, Lq8/R5;->a0:Landroid/widget/LinearLayout;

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
    iput-object p1, p0, Lq8/R5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x2

    .line 35
    aget-object v3, v0, p1

    .line 36
    .line 37
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    iput-object v3, p0, Lq8/R5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x3

    .line 45
    aget-object v0, v0, v3

    .line 46
    .line 47
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    iput-object v0, p0, Lq8/R5;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0a02dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, LU8/b;

    .line 61
    .line 62
    invoke-direct {p2, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 63
    .line 64
    .line 65
    iput-object p2, p0, Lq8/R5;->e0:LU8/b;

    .line 66
    .line 67
    new-instance p2, LU8/c;

    .line 68
    .line 69
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 70
    .line 71
    .line 72
    iput-object p2, p0, Lq8/R5;->f0:LU8/c;

    .line 73
    .line 74
    invoke-virtual {p0}, Lq8/R5;->x()V

    .line 75
    .line 76
    .line 77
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
    iget-wide p2, p0, Lq8/R5;->g0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/R5;->g0:J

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
    const/16 p3, 0x44

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/R5;->g0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/R5;->g0:J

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
    iget-wide p2, p0, Lq8/R5;->g0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/R5;->g0:J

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

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/b1;->Y:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/b1;->Z:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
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
    iput p1, p0, Lq8/b1;->Z:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/R5;->g0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/R5;->g0:J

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
    iget-wide p1, p0, Lq8/R5;->g0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/R5;->g0:J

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
    iget-wide p1, p0, Lq8/R5;->g0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/R5;->g0:J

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
    iget-wide v2, v1, Lq8/R5;->g0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/R5;->g0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/b1;->X:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    const-wide/16 v6, 0x39

    .line 14
    .line 15
    and-long/2addr v6, v2

    .line 16
    cmp-long v0, v6, v4

    .line 17
    .line 18
    const-wide/16 v6, 0x21

    .line 19
    .line 20
    const-wide/16 v10, 0x31

    .line 21
    .line 22
    const-wide/16 v12, 0x29

    .line 23
    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    if-eqz v0, :cond_f

    .line 27
    .line 28
    and-long v15, v2, v10

    .line 29
    .line 30
    cmp-long v0, v15, v4

    .line 31
    .line 32
    const/4 v15, 0x1

    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    if-eqz v9, :cond_0

    .line 36
    .line 37
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v16

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object/from16 v16, v8

    .line 43
    .line 44
    :goto_0
    if-nez v16, :cond_1

    .line 45
    .line 46
    move/from16 v17, v15

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move/from16 v17, v14

    .line 50
    .line 51
    :goto_1
    if-eqz v0, :cond_4

    .line 52
    .line 53
    if-eqz v17, :cond_2

    .line 54
    .line 55
    const-wide/16 v18, 0x800

    .line 56
    .line 57
    :goto_2
    or-long v2, v2, v18

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_2
    const-wide/16 v18, 0x400

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    move-object/from16 v16, v8

    .line 64
    .line 65
    move/from16 v17, v14

    .line 66
    .line 67
    :cond_4
    :goto_3
    and-long v18, v2, v12

    .line 68
    .line 69
    cmp-long v0, v18, v4

    .line 70
    .line 71
    if-eqz v0, :cond_d

    .line 72
    .line 73
    if-eqz v9, :cond_5

    .line 74
    .line 75
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getCaption()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v18

    .line 79
    goto :goto_4

    .line 80
    :cond_5
    move-object/from16 v18, v8

    .line 81
    .line 82
    :goto_4
    if-eqz v18, :cond_6

    .line 83
    .line 84
    move/from16 v19, v15

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_6
    move/from16 v19, v14

    .line 88
    .line 89
    :goto_5
    if-nez v18, :cond_7

    .line 90
    .line 91
    goto :goto_6

    .line 92
    :cond_7
    move v15, v14

    .line 93
    :goto_6
    if-eqz v0, :cond_9

    .line 94
    .line 95
    if-eqz v19, :cond_8

    .line 96
    .line 97
    const-wide/16 v20, 0x200

    .line 98
    .line 99
    :goto_7
    or-long v2, v2, v20

    .line 100
    .line 101
    goto :goto_8

    .line 102
    :cond_8
    const-wide/16 v20, 0x100

    .line 103
    .line 104
    goto :goto_7

    .line 105
    :cond_9
    :goto_8
    and-long v20, v2, v12

    .line 106
    .line 107
    cmp-long v0, v20, v4

    .line 108
    .line 109
    if-eqz v0, :cond_b

    .line 110
    .line 111
    if-eqz v15, :cond_a

    .line 112
    .line 113
    const-wide/16 v20, 0x80

    .line 114
    .line 115
    :goto_9
    or-long v2, v2, v20

    .line 116
    .line 117
    goto :goto_a

    .line 118
    :cond_a
    const-wide/16 v20, 0x40

    .line 119
    .line 120
    goto :goto_9

    .line 121
    :cond_b
    :goto_a
    if-eqz v19, :cond_c

    .line 122
    .line 123
    goto :goto_b

    .line 124
    :cond_c
    const/16 v14, 0x8

    .line 125
    .line 126
    :goto_b
    move v0, v14

    .line 127
    move v14, v15

    .line 128
    goto :goto_c

    .line 129
    :cond_d
    move-object/from16 v18, v8

    .line 130
    .line 131
    move v0, v14

    .line 132
    :goto_c
    and-long v19, v2, v6

    .line 133
    .line 134
    cmp-long v15, v19, v4

    .line 135
    .line 136
    if-eqz v15, :cond_e

    .line 137
    .line 138
    if-eqz v9, :cond_e

    .line 139
    .line 140
    const-string v15, "subscriptionHero"

    .line 141
    .line 142
    move-wide/from16 v19, v4

    .line 143
    .line 144
    const-string v4, "subscriptionCover"

    .line 145
    .line 146
    filled-new-array {v15, v4}, [Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v4

    .line 150
    invoke-interface {v9, v4}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    goto :goto_d

    .line 155
    :cond_e
    move-wide/from16 v19, v4

    .line 156
    .line 157
    move-object v4, v8

    .line 158
    goto :goto_d

    .line 159
    :cond_f
    move-wide/from16 v19, v4

    .line 160
    .line 161
    move-object v4, v8

    .line 162
    move-object/from16 v16, v4

    .line 163
    .line 164
    move-object/from16 v18, v16

    .line 165
    .line 166
    move v0, v14

    .line 167
    move/from16 v17, v0

    .line 168
    .line 169
    :goto_d
    and-long/2addr v12, v2

    .line 170
    cmp-long v5, v12, v19

    .line 171
    .line 172
    if-eqz v5, :cond_11

    .line 173
    .line 174
    if-eqz v14, :cond_10

    .line 175
    .line 176
    const-string v18, ""

    .line 177
    .line 178
    :cond_10
    invoke-static/range {v18 .. v18}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 179
    .line 180
    .line 181
    move-result-object v12

    .line 182
    goto :goto_e

    .line 183
    :cond_11
    move-object v12, v8

    .line 184
    :goto_e
    and-long/2addr v10, v2

    .line 185
    cmp-long v18, v10, v19

    .line 186
    .line 187
    if-eqz v18, :cond_13

    .line 188
    .line 189
    if-eqz v17, :cond_12

    .line 190
    .line 191
    const-string v16, ""

    .line 192
    .line 193
    :cond_12
    invoke-static/range {v16 .. v16}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    :cond_13
    const-wide/16 v10, 0x20

    .line 198
    .line 199
    and-long/2addr v10, v2

    .line 200
    cmp-long v10, v10, v19

    .line 201
    .line 202
    if-eqz v10, :cond_14

    .line 203
    .line 204
    iget-object v10, v1, Lq8/R5;->a0:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    iget-object v11, v1, Lq8/R5;->e0:LU8/b;

    .line 207
    .line 208
    invoke-virtual {v10, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object v10, v1, Lq8/R5;->a0:Landroid/widget/LinearLayout;

    .line 212
    .line 213
    iget-object v11, v1, Lq8/R5;->f0:LU8/c;

    .line 214
    .line 215
    invoke-virtual {v10, v11}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 216
    .line 217
    .line 218
    :cond_14
    and-long/2addr v2, v6

    .line 219
    cmp-long v2, v2, v19

    .line 220
    .line 221
    if-eqz v2, :cond_15

    .line 222
    .line 223
    iget-object v2, v1, Lq8/R5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 224
    .line 225
    invoke-virtual {v2, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 229
    .line 230
    move-object v6, v2

    .line 231
    check-cast v6, Lq8/w0;

    .line 232
    .line 233
    iget-object v7, v1, Lq8/R5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 234
    .line 235
    sget-object v10, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 236
    .line 237
    const/4 v13, 0x0

    .line 238
    const/4 v14, 0x0

    .line 239
    const/4 v11, 0x0

    .line 240
    move-object v2, v12

    .line 241
    const/4 v12, 0x0

    .line 242
    const/4 v15, 0x0

    .line 243
    const/16 v16, 0x0

    .line 244
    .line 245
    move-object v3, v8

    .line 246
    move-object v8, v4

    .line 247
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 248
    .line 249
    .line 250
    goto :goto_f

    .line 251
    :cond_15
    move-object v3, v8

    .line 252
    move-object v2, v12

    .line 253
    :goto_f
    if-eqz v5, :cond_16

    .line 254
    .line 255
    iget-object v4, v1, Lq8/R5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 256
    .line 257
    invoke-static {v4, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 258
    .line 259
    .line 260
    iget-object v2, v1, Lq8/R5;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 261
    .line 262
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 263
    .line 264
    .line 265
    :cond_16
    if-eqz v18, :cond_17

    .line 266
    .line 267
    iget-object v0, v1, Lq8/R5;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 268
    .line 269
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 270
    .line 271
    .line 272
    :cond_17
    return-void

    .line 273
    :catchall_0
    move-exception v0

    .line 274
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 275
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/R5;->g0:J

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
    iput-wide v0, p0, Lq8/R5;->g0:J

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

.class public final Lq8/b4;
.super Lq8/b1;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# instance fields
.field public final a0:Landroid/widget/LinearLayout;

.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final e0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final f0:LU8/c;

.field public final g0:LU8/b;

.field public h0:J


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
    iput-wide v3, p0, Lq8/b4;->h0:J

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
    iput-object p1, p0, Lq8/b4;->a0:Landroid/widget/LinearLayout;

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
    iput-object p1, p0, Lq8/b4;->b0:Lcom/apple/android/music/common/CustomImageView;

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
    iput-object v3, p0, Lq8/b4;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x3

    .line 45
    aget-object v3, v0, v3

    .line 46
    .line 47
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    iput-object v3, p0, Lq8/b4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    const/4 v3, 0x4

    .line 55
    aget-object v0, v0, v3

    .line 56
    .line 57
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 58
    .line 59
    iput-object v0, p0, Lq8/b4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const v0, 0x7f0a02dc

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v0, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, LU8/c;

    .line 71
    .line 72
    invoke-direct {p2, p0, p1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lq8/b4;->f0:LU8/c;

    .line 76
    .line 77
    new-instance p1, LU8/b;

    .line 78
    .line 79
    invoke-direct {p1, p0, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lq8/b4;->g0:LU8/b;

    .line 83
    .line 84
    invoke-virtual {p0}, Lq8/b4;->x()V

    .line 85
    .line 86
    .line 87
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
    iget-wide p2, p0, Lq8/b4;->h0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/b4;->h0:J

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
    iget-wide p2, p0, Lq8/b4;->h0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/b4;->h0:J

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
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/b4;->h0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/b4;->h0:J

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
    const/16 p3, 0x1a7

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/b4;->h0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/b4;->h0:J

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
    iget-wide p1, p0, Lq8/b4;->h0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/b4;->h0:J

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
    iget-wide p1, p0, Lq8/b4;->h0:J

    .line 47
    .line 48
    const-wide/16 v3, 0x1

    .line 49
    .line 50
    or-long/2addr p1, v3

    .line 51
    iput-wide p1, p0, Lq8/b4;->h0:J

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
    iget-wide p1, p0, Lq8/b4;->h0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/b4;->h0:J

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
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/b4;->h0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/b4;->h0:J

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
    const-wide/16 v10, 0x4000

    .line 19
    .line 20
    const-wide/16 v12, 0x49

    .line 21
    .line 22
    const-wide/16 v17, 0x51

    .line 23
    .line 24
    const-wide/16 v14, 0x61

    .line 25
    .line 26
    const/4 v8, 0x1

    .line 27
    const-wide/16 v19, 0x41

    .line 28
    .line 29
    const/16 v16, 0x0

    .line 30
    .line 31
    const/16 v21, 0x0

    .line 32
    .line 33
    const/16 v22, 0x0

    .line 34
    .line 35
    if-eqz v0, :cond_11

    .line 36
    .line 37
    and-long v23, v2, v17

    .line 38
    .line 39
    cmp-long v0, v23, v4

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    if-eqz v9, :cond_0

    .line 44
    .line 45
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    move-object/from16 v0, v16

    .line 51
    .line 52
    :goto_0
    and-long v23, v2, v12

    .line 53
    .line 54
    cmp-long v23, v23, v4

    .line 55
    .line 56
    if-eqz v23, :cond_1

    .line 57
    .line 58
    if-eqz v9, :cond_1

    .line 59
    .line 60
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v24

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    move-object/from16 v24, v16

    .line 66
    .line 67
    :goto_1
    const-wide/16 v25, 0x69

    .line 68
    .line 69
    and-long v25, v2, v25

    .line 70
    .line 71
    cmp-long v25, v25, v4

    .line 72
    .line 73
    if-eqz v25, :cond_e

    .line 74
    .line 75
    if-eqz v9, :cond_2

    .line 76
    .line 77
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 78
    .line 79
    .line 80
    move-result v25

    .line 81
    move-wide/from16 v31, v4

    .line 82
    .line 83
    move/from16 v4, v25

    .line 84
    .line 85
    move-wide/from16 v25, v31

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_2
    move-wide/from16 v25, v4

    .line 89
    .line 90
    move/from16 v4, v21

    .line 91
    .line 92
    :goto_2
    if-eqz v23, :cond_a

    .line 93
    .line 94
    const/4 v5, 0x6

    .line 95
    if-ne v4, v5, :cond_3

    .line 96
    .line 97
    move v5, v8

    .line 98
    goto :goto_3

    .line 99
    :cond_3
    move/from16 v5, v21

    .line 100
    .line 101
    :goto_3
    if-eqz v23, :cond_5

    .line 102
    .line 103
    if-eqz v5, :cond_4

    .line 104
    .line 105
    const-wide/16 v27, 0x400

    .line 106
    .line 107
    :goto_4
    or-long v2, v2, v27

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_4
    const-wide/16 v27, 0x200

    .line 111
    .line 112
    goto :goto_4

    .line 113
    :cond_5
    :goto_5
    and-long v27, v2, v19

    .line 114
    .line 115
    cmp-long v23, v27, v25

    .line 116
    .line 117
    if-eqz v23, :cond_7

    .line 118
    .line 119
    if-eqz v5, :cond_6

    .line 120
    .line 121
    const-wide/16 v27, 0x1000

    .line 122
    .line 123
    :goto_6
    or-long v2, v2, v27

    .line 124
    .line 125
    goto :goto_7

    .line 126
    :cond_6
    const-wide/16 v27, 0x800

    .line 127
    .line 128
    goto :goto_6

    .line 129
    :cond_7
    :goto_7
    if-eqz v5, :cond_8

    .line 130
    .line 131
    sget-object v23, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 132
    .line 133
    goto :goto_8

    .line 134
    :cond_8
    sget-object v23, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 135
    .line 136
    :goto_8
    and-long v27, v2, v19

    .line 137
    .line 138
    cmp-long v27, v27, v25

    .line 139
    .line 140
    if-eqz v27, :cond_9

    .line 141
    .line 142
    if-eqz v5, :cond_9

    .line 143
    .line 144
    const/16 v5, 0x8

    .line 145
    .line 146
    goto :goto_a

    .line 147
    :cond_9
    :goto_9
    move/from16 v5, v21

    .line 148
    .line 149
    goto :goto_a

    .line 150
    :cond_a
    move-object/from16 v23, v16

    .line 151
    .line 152
    goto :goto_9

    .line 153
    :goto_a
    and-long v27, v2, v14

    .line 154
    .line 155
    cmp-long v27, v27, v25

    .line 156
    .line 157
    if-eqz v27, :cond_d

    .line 158
    .line 159
    const-wide/16 v27, 0x2000

    .line 160
    .line 161
    const/4 v6, 0x4

    .line 162
    if-ne v4, v6, :cond_b

    .line 163
    .line 164
    move v4, v8

    .line 165
    goto :goto_b

    .line 166
    :cond_b
    move/from16 v4, v21

    .line 167
    .line 168
    :goto_b
    const-wide/16 v6, 0xe1

    .line 169
    .line 170
    and-long/2addr v6, v2

    .line 171
    cmp-long v6, v6, v25

    .line 172
    .line 173
    if-eqz v6, :cond_f

    .line 174
    .line 175
    if-eqz v4, :cond_c

    .line 176
    .line 177
    or-long/2addr v2, v10

    .line 178
    goto :goto_c

    .line 179
    :cond_c
    or-long v2, v2, v27

    .line 180
    .line 181
    goto :goto_c

    .line 182
    :cond_d
    const-wide/16 v27, 0x2000

    .line 183
    .line 184
    move/from16 v4, v21

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_e
    move-wide/from16 v25, v4

    .line 188
    .line 189
    const-wide/16 v27, 0x2000

    .line 190
    .line 191
    move-object/from16 v23, v16

    .line 192
    .line 193
    move/from16 v4, v21

    .line 194
    .line 195
    move v5, v4

    .line 196
    :cond_f
    :goto_c
    and-long v6, v2, v19

    .line 197
    .line 198
    cmp-long v6, v6, v25

    .line 199
    .line 200
    if-eqz v6, :cond_10

    .line 201
    .line 202
    if-eqz v9, :cond_10

    .line 203
    .line 204
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 205
    .line 206
    .line 207
    move-result v22

    .line 208
    :cond_10
    :goto_d
    move/from16 v6, v22

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_11
    move-wide/from16 v25, v4

    .line 212
    .line 213
    const-wide/16 v27, 0x2000

    .line 214
    .line 215
    move-object/from16 v0, v16

    .line 216
    .line 217
    move-object/from16 v23, v0

    .line 218
    .line 219
    move-object/from16 v24, v23

    .line 220
    .line 221
    move/from16 v4, v21

    .line 222
    .line 223
    move v5, v4

    .line 224
    goto :goto_d

    .line 225
    :goto_e
    const-wide/16 v29, 0x6000

    .line 226
    .line 227
    and-long v29, v2, v29

    .line 228
    .line 229
    cmp-long v7, v29, v25

    .line 230
    .line 231
    if-eqz v7, :cond_14

    .line 232
    .line 233
    and-long v27, v2, v27

    .line 234
    .line 235
    cmp-long v7, v27, v25

    .line 236
    .line 237
    if-eqz v7, :cond_12

    .line 238
    .line 239
    if-eqz v9, :cond_12

    .line 240
    .line 241
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v7

    .line 245
    goto :goto_f

    .line 246
    :cond_12
    move-object/from16 v7, v16

    .line 247
    .line 248
    :goto_f
    and-long/2addr v10, v2

    .line 249
    cmp-long v10, v10, v25

    .line 250
    .line 251
    if-eqz v10, :cond_13

    .line 252
    .line 253
    if-eqz v9, :cond_13

    .line 254
    .line 255
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    goto :goto_10

    .line 260
    :cond_13
    move-object/from16 v10, v16

    .line 261
    .line 262
    goto :goto_10

    .line 263
    :cond_14
    move-object/from16 v7, v16

    .line 264
    .line 265
    move-object v10, v7

    .line 266
    :goto_10
    and-long v27, v2, v14

    .line 267
    .line 268
    cmp-long v11, v27, v25

    .line 269
    .line 270
    if-eqz v11, :cond_19

    .line 271
    .line 272
    if-eqz v4, :cond_15

    .line 273
    .line 274
    move-object v7, v10

    .line 275
    :cond_15
    if-nez v7, :cond_16

    .line 276
    .line 277
    goto :goto_11

    .line 278
    :cond_16
    move/from16 v8, v21

    .line 279
    .line 280
    :goto_11
    if-eqz v11, :cond_17

    .line 281
    .line 282
    if-eqz v8, :cond_18

    .line 283
    .line 284
    const-wide/16 v10, 0x100

    .line 285
    .line 286
    :goto_12
    or-long/2addr v2, v10

    .line 287
    :cond_17
    move/from16 v21, v8

    .line 288
    .line 289
    goto :goto_13

    .line 290
    :cond_18
    const-wide/16 v10, 0x80

    .line 291
    .line 292
    goto :goto_12

    .line 293
    :cond_19
    move-object/from16 v7, v16

    .line 294
    .line 295
    :goto_13
    and-long v10, v2, v14

    .line 296
    .line 297
    cmp-long v4, v10, v25

    .line 298
    .line 299
    if-eqz v4, :cond_1b

    .line 300
    .line 301
    if-eqz v21, :cond_1a

    .line 302
    .line 303
    const-string v7, ""

    .line 304
    .line 305
    :cond_1a
    invoke-static {v7}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 306
    .line 307
    .line 308
    move-result-object v16

    .line 309
    :cond_1b
    const-wide/16 v7, 0x40

    .line 310
    .line 311
    and-long/2addr v7, v2

    .line 312
    cmp-long v7, v7, v25

    .line 313
    .line 314
    if-eqz v7, :cond_1c

    .line 315
    .line 316
    iget-object v7, v1, Lq8/b4;->a0:Landroid/widget/LinearLayout;

    .line 317
    .line 318
    iget-object v8, v1, Lq8/b4;->g0:LU8/b;

    .line 319
    .line 320
    invoke-virtual {v7, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 321
    .line 322
    .line 323
    iget-object v7, v1, Lq8/b4;->a0:Landroid/widget/LinearLayout;

    .line 324
    .line 325
    iget-object v8, v1, Lq8/b4;->f0:LU8/c;

    .line 326
    .line 327
    invoke-virtual {v7, v8}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 328
    .line 329
    .line 330
    :cond_1c
    and-long v7, v2, v19

    .line 331
    .line 332
    cmp-long v7, v7, v25

    .line 333
    .line 334
    if-eqz v7, :cond_1d

    .line 335
    .line 336
    iget-object v7, v1, Lq8/b4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 337
    .line 338
    invoke-virtual {v7, v6}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 339
    .line 340
    .line 341
    iget-object v6, v1, Lq8/b4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 342
    .line 343
    invoke-virtual {v6, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 344
    .line 345
    .line 346
    iget-object v6, v1, Lq8/b4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 347
    .line 348
    invoke-virtual {v6, v5}, Landroid/view/View;->setVisibility(I)V

    .line 349
    .line 350
    .line 351
    iget-object v5, v1, Lq8/b4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 352
    .line 353
    invoke-static {v5, v9}, Lq8/G0;->D(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 354
    .line 355
    .line 356
    :cond_1d
    and-long v5, v2, v12

    .line 357
    .line 358
    cmp-long v5, v5, v25

    .line 359
    .line 360
    if-eqz v5, :cond_1e

    .line 361
    .line 362
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 363
    .line 364
    move-object v6, v5

    .line 365
    check-cast v6, Lq8/w0;

    .line 366
    .line 367
    iget-object v7, v1, Lq8/b4;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 368
    .line 369
    const/4 v13, 0x0

    .line 370
    const/4 v14, 0x0

    .line 371
    const/4 v10, 0x0

    .line 372
    const/4 v12, 0x0

    .line 373
    const/4 v15, 0x0

    .line 374
    move-object/from16 v5, v16

    .line 375
    .line 376
    const/16 v16, 0x0

    .line 377
    .line 378
    move-object/from16 v11, v23

    .line 379
    .line 380
    move-object/from16 v8, v24

    .line 381
    .line 382
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 383
    .line 384
    .line 385
    goto :goto_14

    .line 386
    :cond_1e
    move-object/from16 v5, v16

    .line 387
    .line 388
    :goto_14
    and-long v2, v2, v17

    .line 389
    .line 390
    cmp-long v2, v2, v25

    .line 391
    .line 392
    if-eqz v2, :cond_1f

    .line 393
    .line 394
    iget-object v2, v1, Lq8/b4;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 395
    .line 396
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 397
    .line 398
    .line 399
    :cond_1f
    if-eqz v4, :cond_20

    .line 400
    .line 401
    iget-object v0, v1, Lq8/b4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 402
    .line 403
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    :cond_20
    return-void

    .line 407
    :catchall_0
    move-exception v0

    .line 408
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 409
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/b4;->h0:J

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
    iput-wide v0, p0, Lq8/b4;->h0:J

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

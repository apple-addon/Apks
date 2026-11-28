.class public final Lq8/L7;
.super Lq8/K7;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final g0:Landroid/util/SparseIntArray;


# instance fields
.field public final b0:Lcom/apple/android/music/common/CustomImageView;

.field public final c0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final d0:Lcom/apple/android/music/common/views/TintableImageView;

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
    sput-object v0, Lq8/L7;->g0:Landroid/util/SparseIntArray;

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
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 5

    .line 1
    sget-object v0, Lq8/L7;->g0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x5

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
    check-cast v1, Landroid/view/View;

    .line 13
    .line 14
    invoke-direct {p0, p1, p2, v1}, Lq8/K7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v3, -0x1

    .line 18
    .line 19
    iput-wide v3, p0, Lq8/L7;->f0:J

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    aget-object p1, v0, p1

    .line 23
    .line 24
    check-cast p1, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x1

    .line 30
    aget-object v1, v0, p1

    .line 31
    .line 32
    check-cast v1, Lcom/apple/android/music/common/CustomImageView;

    .line 33
    .line 34
    iput-object v1, p0, Lq8/L7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    const/4 v1, 0x2

    .line 40
    aget-object v1, v0, v1

    .line 41
    .line 42
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 43
    .line 44
    iput-object v1, p0, Lq8/L7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 v1, 0x3

    .line 50
    aget-object v0, v0, v1

    .line 51
    .line 52
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 53
    .line 54
    iput-object v0, p0, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 55
    .line 56
    invoke-virtual {v0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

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
    new-instance p2, LU8/b;

    .line 66
    .line 67
    invoke-direct {p2, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/L7;->e0:LU8/b;

    .line 71
    .line 72
    invoke-virtual {p0}, Lq8/L7;->x()V

    .line 73
    .line 74
    .line 75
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
    iget-wide p2, p0, Lq8/L7;->f0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/L7;->f0:J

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
    iget-wide p2, p0, Lq8/L7;->f0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x8

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/L7;->f0:J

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
    iget-wide p2, p0, Lq8/L7;->f0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x10

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/L7;->f0:J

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
    const/16 p3, 0x90

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/L7;->f0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x20

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/L7;->f0:J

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
    iget-object p2, p0, Lq8/K7;->Z:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/K7;->a0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/K7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    iput p1, p0, Lq8/K7;->a0:I

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/L7;->f0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/L7;->f0:J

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
    const/16 v1, 0x5f

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/K7;->Z:Lcom/apple/android/music/common/R0;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/L7;->f0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/L7;->f0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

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
    const/4 v1, 0x0

    .line 61
    const/16 v2, 0x5c

    .line 62
    .line 63
    if-ne v2, p1, :cond_2

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 66
    .line 67
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 68
    .line 69
    .line 70
    iput-object p2, p0, Lq8/K7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/L7;->f0:J

    .line 74
    .line 75
    const-wide/16 v3, 0x1

    .line 76
    .line 77
    or-long/2addr p1, v3

    .line 78
    iput-wide p1, p0, Lq8/L7;->f0:J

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
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/L7;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/L7;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/K7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    const-wide/16 v6, 0x41

    .line 19
    .line 20
    const-wide/16 v10, 0x49

    .line 21
    .line 22
    const-wide/16 v17, 0x61

    .line 23
    .line 24
    const-wide/16 v19, 0x71

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v12, 0x0

    .line 28
    if-eqz v0, :cond_c

    .line 29
    .line 30
    and-long v13, v2, v10

    .line 31
    .line 32
    cmp-long v0, v13, v4

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    if-eqz v9, :cond_0

    .line 37
    .line 38
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move-object v0, v8

    .line 44
    :goto_0
    and-long v13, v2, v19

    .line 45
    .line 46
    cmp-long v13, v13, v4

    .line 47
    .line 48
    if-eqz v13, :cond_a

    .line 49
    .line 50
    const/4 v13, 0x0

    .line 51
    if-eqz v9, :cond_1

    .line 52
    .line 53
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isFollowing()Z

    .line 54
    .line 55
    .line 56
    move-result v14

    .line 57
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v15

    .line 61
    :goto_1
    move-wide/from16 v21, v4

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    move-object v15, v8

    .line 65
    move v14, v13

    .line 66
    goto :goto_1

    .line 67
    :goto_2
    const/4 v4, 0x1

    .line 68
    if-ne v14, v4, :cond_2

    .line 69
    .line 70
    move v13, v4

    .line 71
    :cond_2
    and-long v4, v2, v17

    .line 72
    .line 73
    cmp-long v4, v4, v21

    .line 74
    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    if-eqz v13, :cond_3

    .line 78
    .line 79
    const-wide/16 v4, 0x100

    .line 80
    .line 81
    :goto_3
    or-long/2addr v2, v4

    .line 82
    goto :goto_4

    .line 83
    :cond_3
    const-wide/16 v4, 0x80

    .line 84
    .line 85
    goto :goto_3

    .line 86
    :cond_4
    :goto_4
    and-long v4, v2, v19

    .line 87
    .line 88
    cmp-long v4, v4, v21

    .line 89
    .line 90
    if-eqz v4, :cond_6

    .line 91
    .line 92
    if-eqz v13, :cond_5

    .line 93
    .line 94
    const-wide/16 v4, 0x400

    .line 95
    .line 96
    :goto_5
    or-long/2addr v2, v4

    .line 97
    goto :goto_6

    .line 98
    :cond_5
    const-wide/16 v4, 0x200

    .line 99
    .line 100
    goto :goto_5

    .line 101
    :cond_6
    :goto_6
    and-long v4, v2, v17

    .line 102
    .line 103
    cmp-long v4, v4, v21

    .line 104
    .line 105
    if-eqz v4, :cond_8

    .line 106
    .line 107
    iget-object v4, v1, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 108
    .line 109
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 110
    .line 111
    .line 112
    move-result-object v4

    .line 113
    if-eqz v13, :cond_7

    .line 114
    .line 115
    const v5, 0x7f080316

    .line 116
    .line 117
    .line 118
    :goto_7
    invoke-static {v4, v5}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    move-object v8, v4

    .line 123
    goto :goto_8

    .line 124
    :cond_7
    const v5, 0x7f08030d

    .line 125
    .line 126
    .line 127
    goto :goto_7

    .line 128
    :cond_8
    :goto_8
    iget-object v4, v1, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 129
    .line 130
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 131
    .line 132
    .line 133
    move-result-object v4

    .line 134
    if-eqz v13, :cond_9

    .line 135
    .line 136
    const v5, 0x7f14056e

    .line 137
    .line 138
    .line 139
    :goto_9
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v4

    .line 143
    goto :goto_a

    .line 144
    :cond_9
    const v5, 0x7f140796

    .line 145
    .line 146
    .line 147
    goto :goto_9

    .line 148
    :goto_a
    invoke-static {v4, v15}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v4

    .line 152
    move-object v5, v8

    .line 153
    move-object v8, v15

    .line 154
    goto :goto_b

    .line 155
    :cond_a
    move-wide/from16 v21, v4

    .line 156
    .line 157
    move-object v4, v8

    .line 158
    move-object v5, v4

    .line 159
    :goto_b
    and-long v13, v2, v6

    .line 160
    .line 161
    cmp-long v13, v13, v21

    .line 162
    .line 163
    if-eqz v13, :cond_b

    .line 164
    .line 165
    if-eqz v9, :cond_b

    .line 166
    .line 167
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 168
    .line 169
    .line 170
    move-result v12

    .line 171
    :cond_b
    move-object/from16 v23, v8

    .line 172
    .line 173
    move-object v8, v0

    .line 174
    move-object/from16 v0, v23

    .line 175
    .line 176
    goto :goto_c

    .line 177
    :cond_c
    move-wide/from16 v21, v4

    .line 178
    .line 179
    move-object v0, v8

    .line 180
    move-object v4, v0

    .line 181
    move-object v5, v4

    .line 182
    :goto_c
    and-long/2addr v6, v2

    .line 183
    cmp-long v6, v6, v21

    .line 184
    .line 185
    if-eqz v6, :cond_d

    .line 186
    .line 187
    iget-object v6, v1, Lq8/L7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 188
    .line 189
    invoke-virtual {v6, v12}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 190
    .line 191
    .line 192
    :cond_d
    and-long v6, v2, v10

    .line 193
    .line 194
    cmp-long v6, v6, v21

    .line 195
    .line 196
    if-eqz v6, :cond_e

    .line 197
    .line 198
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 199
    .line 200
    check-cast v6, Lq8/w0;

    .line 201
    .line 202
    iget-object v7, v1, Lq8/L7;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 203
    .line 204
    const/4 v13, 0x0

    .line 205
    const/4 v14, 0x0

    .line 206
    const/4 v10, 0x0

    .line 207
    const/4 v11, 0x0

    .line 208
    const/4 v12, 0x0

    .line 209
    const/4 v15, 0x0

    .line 210
    const/16 v16, 0x0

    .line 211
    .line 212
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 213
    .line 214
    .line 215
    :cond_e
    const-wide/16 v6, 0x51

    .line 216
    .line 217
    and-long/2addr v6, v2

    .line 218
    cmp-long v6, v6, v21

    .line 219
    .line 220
    if-eqz v6, :cond_f

    .line 221
    .line 222
    iget-object v6, v1, Lq8/L7;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 223
    .line 224
    invoke-static {v6, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 225
    .line 226
    .line 227
    :cond_f
    const-wide/16 v6, 0x40

    .line 228
    .line 229
    and-long/2addr v6, v2

    .line 230
    cmp-long v0, v6, v21

    .line 231
    .line 232
    if-eqz v0, :cond_10

    .line 233
    .line 234
    iget-object v0, v1, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 235
    .line 236
    iget-object v6, v1, Lq8/L7;->e0:LU8/b;

    .line 237
    .line 238
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 239
    .line 240
    .line 241
    :cond_10
    and-long v6, v2, v19

    .line 242
    .line 243
    cmp-long v0, v6, v21

    .line 244
    .line 245
    if-eqz v0, :cond_11

    .line 246
    .line 247
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 248
    .line 249
    const/4 v6, 0x4

    .line 250
    if-lt v0, v6, :cond_11

    .line 251
    .line 252
    iget-object v0, v1, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 253
    .line 254
    invoke-virtual {v0, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 255
    .line 256
    .line 257
    :cond_11
    and-long v2, v2, v17

    .line 258
    .line 259
    cmp-long v0, v2, v21

    .line 260
    .line 261
    if-eqz v0, :cond_12

    .line 262
    .line 263
    iget-object v0, v1, Lq8/L7;->d0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 264
    .line 265
    invoke-virtual {v0, v5}, Lq/o;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 266
    .line 267
    .line 268
    :cond_12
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
    iget-wide v0, p0, Lq8/L7;->f0:J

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
    iput-wide v0, p0, Lq8/L7;->f0:J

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

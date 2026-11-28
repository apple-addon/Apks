.class public final Lq8/ze;
.super Lq8/ye;
.source "MusicApp"


# static fields
.field public static final D0:Landroid/util/SparseIntArray;


# instance fields
.field public final B0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public C0:J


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
    sput-object v0, Lq8/ze;->D0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0aff

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xc

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0160

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0789

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xe

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a0684

    .line 33
    .line 34
    .line 35
    const/16 v2, 0xf

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0a01b0

    .line 41
    .line 42
    .line 43
    const/16 v2, 0x10

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/ze;->D0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x11

    .line 6
    .line 7
    const/4 v14, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v14, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v15

    .line 14
    const/16 v0, 0xd

    .line 15
    .line 16
    aget-object v0, v15, v0

    .line 17
    .line 18
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 19
    .line 20
    const/16 v0, 0x10

    .line 21
    .line 22
    aget-object v0, v15, v0

    .line 23
    .line 24
    check-cast v0, Landroidx/constraintlayout/widget/Barrier;

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    aget-object v0, v15, v0

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/16 v1, 0xb

    .line 32
    .line 33
    aget-object v1, v15, v1

    .line 34
    .line 35
    move-object v4, v1

    .line 36
    check-cast v4, Landroid/view/View;

    .line 37
    .line 38
    const/4 v1, 0x2

    .line 39
    aget-object v1, v15, v1

    .line 40
    .line 41
    move-object v5, v1

    .line 42
    check-cast v5, Lcom/apple/android/music/common/CustomImageView;

    .line 43
    .line 44
    const/16 v1, 0xf

    .line 45
    .line 46
    aget-object v1, v15, v1

    .line 47
    .line 48
    check-cast v1, Landroid/widget/Space;

    .line 49
    .line 50
    const/4 v1, 0x3

    .line 51
    aget-object v1, v15, v1

    .line 52
    .line 53
    move-object v6, v1

    .line 54
    check-cast v6, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    aget-object v1, v15, v1

    .line 58
    .line 59
    move-object v7, v1

    .line 60
    check-cast v7, Landroid/widget/ImageView;

    .line 61
    .line 62
    const/16 v1, 0x9

    .line 63
    .line 64
    aget-object v1, v15, v1

    .line 65
    .line 66
    move-object v8, v1

    .line 67
    check-cast v8, Landroid/widget/ImageView;

    .line 68
    .line 69
    const/16 v1, 0xe

    .line 70
    .line 71
    aget-object v1, v15, v1

    .line 72
    .line 73
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 74
    .line 75
    const/16 v1, 0xa

    .line 76
    .line 77
    aget-object v1, v15, v1

    .line 78
    .line 79
    move-object v9, v1

    .line 80
    check-cast v9, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 81
    .line 82
    const/4 v1, 0x7

    .line 83
    aget-object v1, v15, v1

    .line 84
    .line 85
    move-object v10, v1

    .line 86
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    const/4 v1, 0x6

    .line 89
    aget-object v1, v15, v1

    .line 90
    .line 91
    move-object v11, v1

    .line 92
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 93
    .line 94
    const/16 v1, 0x8

    .line 95
    .line 96
    aget-object v1, v15, v1

    .line 97
    .line 98
    move-object v12, v1

    .line 99
    check-cast v12, Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 100
    .line 101
    const/4 v1, 0x5

    .line 102
    aget-object v1, v15, v1

    .line 103
    .line 104
    move-object v13, v1

    .line 105
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 106
    .line 107
    const/16 v1, 0xc

    .line 108
    .line 109
    aget-object v1, v15, v1

    .line 110
    .line 111
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 112
    .line 113
    move-object v1, v3

    .line 114
    move-object v3, v0

    .line 115
    move-object/from16 v0, p0

    .line 116
    .line 117
    invoke-direct/range {v0 .. v13}, Lq8/ye;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/ContentArtDancingBarView;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomCheckBox;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/SwipingTrackActionButton;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 118
    .line 119
    .line 120
    const-wide/16 v3, -0x1

    .line 121
    .line 122
    iput-wide v3, v0, Lq8/ze;->C0:J

    .line 123
    .line 124
    iget-object v1, v0, Lq8/ye;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 125
    .line 126
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iget-object v1, v0, Lq8/ye;->Y:Landroid/view/View;

    .line 130
    .line 131
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    iget-object v1, v0, Lq8/ye;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 135
    .line 136
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, Lq8/ye;->a0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 140
    .line 141
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    iget-object v1, v0, Lq8/ye;->b0:Landroid/widget/ImageView;

    .line 145
    .line 146
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    const/4 v1, 0x0

    .line 150
    aget-object v1, v15, v1

    .line 151
    .line 152
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 153
    .line 154
    iput-object v1, v0, Lq8/ze;->B0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 155
    .line 156
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    iget-object v1, v0, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 160
    .line 161
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 162
    .line 163
    .line 164
    iget-object v1, v0, Lq8/ye;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 165
    .line 166
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    iget-object v1, v0, Lq8/ye;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    iget-object v1, v0, Lq8/ye;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 175
    .line 176
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    iget-object v1, v0, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 180
    .line 181
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    iget-object v1, v0, Lq8/ye;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 185
    .line 186
    invoke-virtual {v1, v14}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    const v1, 0x7f0a02dc

    .line 190
    .line 191
    .line 192
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v0}, Lq8/ze;->x()V

    .line 196
    .line 197
    .line 198
    return-void
.end method


# virtual methods
.method public final A0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->o0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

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

.method public final B0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->p0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x8000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x1a8

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final S(IILjava/lang/Object;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/16 v0, 0xba

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xe0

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
    invoke-virtual {p0, p1}, Lq8/ze;->v0(Z)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0xdf

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Boolean;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lq8/ze;->u0(Z)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0xcd

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    invoke-virtual {p0, p1}, Lq8/ze;->t0(Z)V

    .line 51
    .line 52
    .line 53
    return v1

    .line 54
    :cond_3
    const/16 v0, 0x44

    .line 55
    .line 56
    if-ne v0, p1, :cond_4

    .line 57
    .line 58
    check-cast p2, Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {p0, p2}, Lq8/ze;->setCaption(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    return v1

    .line 64
    :cond_4
    const/16 v0, 0xe4

    .line 65
    .line 66
    if-ne v0, p1, :cond_5

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/ye;->z0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_0
    iget-wide p1, p0, Lq8/ze;->C0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x20

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/ze;->C0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :catchall_0
    move-exception p1

    .line 93
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    throw p1

    .line 95
    :cond_5
    const/16 v0, 0x1a

    .line 96
    .line 97
    if-ne v0, p1, :cond_6

    .line 98
    .line 99
    check-cast p2, Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p0, p2}, Lq8/ze;->setArtworkBGColor(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return v1

    .line 105
    :cond_6
    const/16 v0, 0x38

    .line 106
    .line 107
    if-ne v0, p1, :cond_7

    .line 108
    .line 109
    check-cast p2, Ljava/lang/Integer;

    .line 110
    .line 111
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    invoke-virtual {p0, p1}, Lq8/ze;->p0(I)V

    .line 116
    .line 117
    .line 118
    return v1

    .line 119
    :cond_7
    const/16 v0, 0xfd

    .line 120
    .line 121
    if-ne v0, p1, :cond_8

    .line 122
    .line 123
    check-cast p2, Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-virtual {p0, p2}, Lq8/ze;->x0(Ljava/lang/Boolean;)V

    .line 126
    .line 127
    .line 128
    return v1

    .line 129
    :cond_8
    const/16 v0, 0x150

    .line 130
    .line 131
    if-ne v0, p1, :cond_9

    .line 132
    .line 133
    check-cast p2, Ljava/lang/Integer;

    .line 134
    .line 135
    invoke-virtual {p0, p2}, Lq8/ze;->A0(Ljava/lang/Integer;)V

    .line 136
    .line 137
    .line 138
    return v1

    .line 139
    :cond_9
    const/16 v0, 0x92

    .line 140
    .line 141
    if-ne v0, p1, :cond_a

    .line 142
    .line 143
    check-cast p2, Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {p0, p2}, Lq8/ze;->r0(Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    return v1

    .line 149
    :cond_a
    const/16 v0, 0x140

    .line 150
    .line 151
    if-ne v0, p1, :cond_b

    .line 152
    .line 153
    check-cast p2, Ljava/lang/Long;

    .line 154
    .line 155
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 156
    .line 157
    .line 158
    move-result-wide p1

    .line 159
    invoke-virtual {p0, p1, p2}, Lq8/ze;->setPersistentId(J)V

    .line 160
    .line 161
    .line 162
    return v1

    .line 163
    :cond_b
    const/16 v0, 0xbe

    .line 164
    .line 165
    if-ne v0, p1, :cond_c

    .line 166
    .line 167
    check-cast p2, Ljava/lang/String;

    .line 168
    .line 169
    invoke-virtual {p0, p2}, Lq8/ze;->setImageUrl(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    return v1

    .line 173
    :cond_c
    const/16 v0, 0xab

    .line 174
    .line 175
    if-ne v0, p1, :cond_d

    .line 176
    .line 177
    check-cast p2, Ljava/lang/Boolean;

    .line 178
    .line 179
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 180
    .line 181
    .line 182
    move-result p1

    .line 183
    invoke-virtual {p0, p1}, Lq8/ze;->s0(Z)V

    .line 184
    .line 185
    .line 186
    return v1

    .line 187
    :cond_d
    const/16 v0, 0xf0

    .line 188
    .line 189
    if-ne v0, p1, :cond_e

    .line 190
    .line 191
    check-cast p2, Ljava/lang/Boolean;

    .line 192
    .line 193
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    invoke-virtual {p0, p1}, Lq8/ze;->w0(Z)V

    .line 198
    .line 199
    .line 200
    return v1

    .line 201
    :cond_e
    const/16 v0, 0x1a8

    .line 202
    .line 203
    if-ne v0, p1, :cond_f

    .line 204
    .line 205
    check-cast p2, Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {p0, p2}, Lq8/ze;->B0(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return v1

    .line 211
    :cond_f
    const/16 v0, 0x143

    .line 212
    .line 213
    if-ne v0, p1, :cond_10

    .line 214
    .line 215
    check-cast p2, Ljava/lang/Integer;

    .line 216
    .line 217
    invoke-virtual {p0, p2}, Lq8/ze;->y0(Ljava/lang/Integer;)V

    .line 218
    .line 219
    .line 220
    return v1

    .line 221
    :cond_10
    const/16 v0, 0x1c

    .line 222
    .line 223
    if-ne v0, p1, :cond_11

    .line 224
    .line 225
    check-cast p2, Lcom/apple/android/music/i0;

    .line 226
    .line 227
    invoke-virtual {p0, p2}, Lq8/ze;->o0(Lcom/apple/android/music/i0;)V

    .line 228
    .line 229
    .line 230
    return v1

    .line 231
    :cond_11
    const/16 v0, 0x83

    .line 232
    .line 233
    if-ne v0, p1, :cond_12

    .line 234
    .line 235
    check-cast p2, Ljava/lang/Integer;

    .line 236
    .line 237
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    invoke-virtual {p0, p1}, Lq8/ze;->q0(I)V

    .line 242
    .line 243
    .line 244
    return v1

    .line 245
    :cond_12
    const/16 v0, 0x1b9

    .line 246
    .line 247
    if-ne v0, p1, :cond_13

    .line 248
    .line 249
    check-cast p2, Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual {p0, p2}, Lq8/ze;->setTitle(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    return v1

    .line 255
    :cond_13
    const/4 p0, 0x0

    .line 256
    return p0
.end method

.method public final l()V
    .locals 60

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/ze;->C0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/ye;->x0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/ye;->y0:Z

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/ye;->w0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/ye;->m0:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/ye;->z0:Z

    .line 20
    .line 21
    iget-object v10, v1, Lq8/ye;->j0:Ljava/lang/String;

    .line 22
    .line 23
    iget v11, v1, Lq8/ye;->s0:I

    .line 24
    .line 25
    iget-object v12, v1, Lq8/ye;->t0:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v13, v1, Lq8/ye;->o0:Ljava/lang/Integer;

    .line 28
    .line 29
    iget-object v14, v1, Lq8/ye;->q0:Ljava/lang/String;

    .line 30
    .line 31
    move-wide v15, v4

    .line 32
    iget-wide v4, v1, Lq8/ye;->u0:J

    .line 33
    .line 34
    move-wide/from16 v28, v15

    .line 35
    .line 36
    iget-object v15, v1, Lq8/ye;->i0:Ljava/lang/String;

    .line 37
    .line 38
    move/from16 v16, v0

    .line 39
    .line 40
    iget-boolean v0, v1, Lq8/ye;->v0:Z

    .line 41
    .line 42
    move/from16 v17, v0

    .line 43
    .line 44
    iget-boolean v0, v1, Lq8/ye;->A0:Z

    .line 45
    .line 46
    move-wide/from16 v18, v2

    .line 47
    .line 48
    iget-object v2, v1, Lq8/ye;->p0:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v3, v1, Lq8/ye;->k0:Ljava/lang/Integer;

    .line 51
    .line 52
    move-object/from16 v20, v2

    .line 53
    .line 54
    iget-object v2, v1, Lq8/ye;->l0:Lcom/apple/android/music/i0;

    .line 55
    .line 56
    move-object/from16 v25, v3

    .line 57
    .line 58
    iget v3, v1, Lq8/ye;->r0:I

    .line 59
    .line 60
    move/from16 v26, v3

    .line 61
    .line 62
    iget-object v3, v1, Lq8/ye;->n0:Ljava/lang/String;

    .line 63
    .line 64
    const-wide/32 v30, 0x100002

    .line 65
    .line 66
    .line 67
    and-long v21, v18, v30

    .line 68
    .line 69
    cmp-long v21, v21, v28

    .line 70
    .line 71
    const/16 v22, 0x0

    .line 72
    .line 73
    if-eqz v21, :cond_3

    .line 74
    .line 75
    if-eqz v21, :cond_1

    .line 76
    .line 77
    if-eqz v16, :cond_0

    .line 78
    .line 79
    const-wide/32 v23, 0x4000000

    .line 80
    .line 81
    .line 82
    :goto_0
    or-long v18, v18, v23

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_0
    const-wide/32 v23, 0x2000000

    .line 86
    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_1
    :goto_1
    if-eqz v16, :cond_2

    .line 90
    .line 91
    move/from16 v16, v22

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    const/16 v16, 0x4

    .line 95
    .line 96
    :goto_2
    move/from16 v59, v16

    .line 97
    .line 98
    move/from16 v16, v7

    .line 99
    .line 100
    move/from16 v7, v59

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_3
    move/from16 v16, v7

    .line 104
    .line 105
    move/from16 v7, v22

    .line 106
    .line 107
    :goto_3
    const-wide/32 v32, 0x100008

    .line 108
    .line 109
    .line 110
    and-long v23, v18, v32

    .line 111
    .line 112
    cmp-long v21, v23, v28

    .line 113
    .line 114
    const/16 v23, 0x8

    .line 115
    .line 116
    if-eqz v21, :cond_8

    .line 117
    .line 118
    if-eqz v21, :cond_5

    .line 119
    .line 120
    if-eqz v16, :cond_4

    .line 121
    .line 122
    const-wide v34, 0x40400000000L

    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    :goto_4
    or-long v18, v18, v34

    .line 128
    .line 129
    goto :goto_5

    .line 130
    :cond_4
    const-wide v34, 0x20200000000L

    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_5
    :goto_5
    if-eqz v16, :cond_6

    .line 137
    .line 138
    move/from16 v21, v23

    .line 139
    .line 140
    goto :goto_6

    .line 141
    :cond_6
    move/from16 v21, v22

    .line 142
    .line 143
    :goto_6
    if-eqz v16, :cond_7

    .line 144
    .line 145
    move/from16 v16, v22

    .line 146
    .line 147
    goto :goto_7

    .line 148
    :cond_7
    move/from16 v16, v23

    .line 149
    .line 150
    :goto_7
    move/from16 v59, v16

    .line 151
    .line 152
    move-object/from16 v16, v12

    .line 153
    .line 154
    move/from16 v12, v59

    .line 155
    .line 156
    move/from16 v59, v21

    .line 157
    .line 158
    move-object/from16 v21, v13

    .line 159
    .line 160
    move/from16 v13, v59

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :cond_8
    move-object/from16 v16, v12

    .line 164
    .line 165
    move-object/from16 v21, v13

    .line 166
    .line 167
    move/from16 v12, v22

    .line 168
    .line 169
    move v13, v12

    .line 170
    :goto_8
    const-wide/32 v34, 0x100010

    .line 171
    .line 172
    .line 173
    and-long v36, v18, v34

    .line 174
    .line 175
    cmp-long v24, v36, v28

    .line 176
    .line 177
    if-eqz v24, :cond_c

    .line 178
    .line 179
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v27

    .line 183
    if-eqz v24, :cond_a

    .line 184
    .line 185
    if-eqz v27, :cond_9

    .line 186
    .line 187
    const-wide/32 v36, 0x40000000

    .line 188
    .line 189
    .line 190
    :goto_9
    or-long v18, v18, v36

    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_9
    const-wide/32 v36, 0x20000000

    .line 194
    .line 195
    .line 196
    goto :goto_9

    .line 197
    :cond_a
    :goto_a
    if-eqz v27, :cond_b

    .line 198
    .line 199
    move/from16 v24, v23

    .line 200
    .line 201
    goto :goto_b

    .line 202
    :cond_b
    move/from16 v24, v22

    .line 203
    .line 204
    :goto_b
    move/from16 v59, v24

    .line 205
    .line 206
    move-object/from16 v24, v15

    .line 207
    .line 208
    move/from16 v15, v59

    .line 209
    .line 210
    goto :goto_c

    .line 211
    :cond_c
    move-object/from16 v24, v15

    .line 212
    .line 213
    move/from16 v15, v22

    .line 214
    .line 215
    :goto_c
    const-wide/32 v36, 0x100100

    .line 216
    .line 217
    .line 218
    and-long v38, v18, v36

    .line 219
    .line 220
    cmp-long v27, v38, v28

    .line 221
    .line 222
    if-eqz v27, :cond_d

    .line 223
    .line 224
    invoke-static/range {v16 .. v16}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 225
    .line 226
    .line 227
    move-result v16

    .line 228
    move/from16 v59, v16

    .line 229
    .line 230
    move/from16 v16, v6

    .line 231
    .line 232
    move/from16 v6, v59

    .line 233
    .line 234
    goto :goto_d

    .line 235
    :cond_d
    move/from16 v16, v6

    .line 236
    .line 237
    move/from16 v6, v22

    .line 238
    .line 239
    :goto_d
    const-wide/32 v38, 0x100200

    .line 240
    .line 241
    .line 242
    and-long v40, v18, v38

    .line 243
    .line 244
    cmp-long v27, v40, v28

    .line 245
    .line 246
    const/16 v40, 0x1

    .line 247
    .line 248
    if-eqz v27, :cond_12

    .line 249
    .line 250
    invoke-static/range {v21 .. v21}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 251
    .line 252
    .line 253
    move-result v21

    .line 254
    if-nez v21, :cond_e

    .line 255
    .line 256
    move/from16 v21, v40

    .line 257
    .line 258
    goto :goto_e

    .line 259
    :cond_e
    move/from16 v21, v22

    .line 260
    .line 261
    :goto_e
    if-eqz v27, :cond_10

    .line 262
    .line 263
    if-eqz v21, :cond_f

    .line 264
    .line 265
    const-wide v41, 0x10000000000L

    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    :goto_f
    or-long v18, v18, v41

    .line 271
    .line 272
    goto :goto_10

    .line 273
    :cond_f
    const-wide v41, 0x8000000000L

    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    goto :goto_f

    .line 279
    :cond_10
    :goto_10
    if-eqz v21, :cond_11

    .line 280
    .line 281
    move/from16 v21, v23

    .line 282
    .line 283
    goto :goto_11

    .line 284
    :cond_11
    move/from16 v21, v22

    .line 285
    .line 286
    :goto_11
    move/from16 v41, v9

    .line 287
    .line 288
    move/from16 v9, v21

    .line 289
    .line 290
    goto :goto_12

    .line 291
    :cond_12
    move/from16 v41, v9

    .line 292
    .line 293
    move/from16 v9, v22

    .line 294
    .line 295
    :goto_12
    const-wide/32 v42, 0x100400

    .line 296
    .line 297
    .line 298
    and-long v44, v18, v42

    .line 299
    .line 300
    cmp-long v21, v44, v28

    .line 301
    .line 302
    if-eqz v21, :cond_16

    .line 303
    .line 304
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 305
    .line 306
    .line 307
    move-result v27

    .line 308
    if-eqz v21, :cond_14

    .line 309
    .line 310
    if-eqz v27, :cond_13

    .line 311
    .line 312
    const-wide v44, 0x4000000000L

    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    :goto_13
    or-long v18, v18, v44

    .line 318
    .line 319
    goto :goto_14

    .line 320
    :cond_13
    const-wide v44, 0x2000000000L

    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    goto :goto_13

    .line 326
    :cond_14
    :goto_14
    if-eqz v27, :cond_15

    .line 327
    .line 328
    move/from16 v21, v23

    .line 329
    .line 330
    goto :goto_15

    .line 331
    :cond_15
    move/from16 v21, v22

    .line 332
    .line 333
    :goto_15
    move-object/from16 v44, v3

    .line 334
    .line 335
    move/from16 v3, v21

    .line 336
    .line 337
    goto :goto_16

    .line 338
    :cond_16
    move-object/from16 v44, v3

    .line 339
    .line 340
    move/from16 v3, v22

    .line 341
    .line 342
    :goto_16
    const-wide/32 v45, 0x102000

    .line 343
    .line 344
    .line 345
    and-long v47, v18, v45

    .line 346
    .line 347
    cmp-long v21, v47, v28

    .line 348
    .line 349
    const/16 v27, 0x0

    .line 350
    .line 351
    if-eqz v21, :cond_1a

    .line 352
    .line 353
    if-eqz v21, :cond_18

    .line 354
    .line 355
    if-eqz v17, :cond_17

    .line 356
    .line 357
    const-wide/32 v47, 0x10000000

    .line 358
    .line 359
    .line 360
    :goto_17
    or-long v18, v18, v47

    .line 361
    .line 362
    goto :goto_18

    .line 363
    :cond_17
    const-wide/32 v47, 0x8000000

    .line 364
    .line 365
    .line 366
    goto :goto_17

    .line 367
    :cond_18
    :goto_18
    move-wide/from16 v47, v4

    .line 368
    .line 369
    if-eqz v17, :cond_19

    .line 370
    .line 371
    goto :goto_19

    .line 372
    :cond_19
    iget-object v4, v1, Lq8/ze;->B0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 373
    .line 374
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 375
    .line 376
    .line 377
    move-result-object v4

    .line 378
    const v5, 0x7f07013a

    .line 379
    .line 380
    .line 381
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 382
    .line 383
    .line 384
    move-result v27

    .line 385
    :goto_19
    move/from16 v4, v27

    .line 386
    .line 387
    goto :goto_1a

    .line 388
    :cond_1a
    move-wide/from16 v47, v4

    .line 389
    .line 390
    goto :goto_19

    .line 391
    :goto_1a
    const-wide/32 v49, 0x104000

    .line 392
    .line 393
    .line 394
    and-long v51, v18, v49

    .line 395
    .line 396
    cmp-long v5, v51, v28

    .line 397
    .line 398
    if-eqz v5, :cond_1e

    .line 399
    .line 400
    if-eqz v5, :cond_1c

    .line 401
    .line 402
    if-eqz v0, :cond_1b

    .line 403
    .line 404
    const-wide/32 v51, 0x400000

    .line 405
    .line 406
    .line 407
    :goto_1b
    or-long v18, v18, v51

    .line 408
    .line 409
    goto :goto_1c

    .line 410
    :cond_1b
    const-wide/32 v51, 0x200000

    .line 411
    .line 412
    .line 413
    goto :goto_1b

    .line 414
    :cond_1c
    :goto_1c
    if-eqz v0, :cond_1d

    .line 415
    .line 416
    goto :goto_1d

    .line 417
    :cond_1d
    move/from16 v5, v23

    .line 418
    .line 419
    goto :goto_1e

    .line 420
    :cond_1e
    :goto_1d
    move/from16 v5, v22

    .line 421
    .line 422
    :goto_1e
    const-wide/32 v51, 0x108000

    .line 423
    .line 424
    .line 425
    and-long v53, v18, v51

    .line 426
    .line 427
    cmp-long v17, v53, v28

    .line 428
    .line 429
    if-eqz v17, :cond_25

    .line 430
    .line 431
    if-nez v20, :cond_1f

    .line 432
    .line 433
    move/from16 v21, v40

    .line 434
    .line 435
    goto :goto_1f

    .line 436
    :cond_1f
    move/from16 v21, v22

    .line 437
    .line 438
    :goto_1f
    invoke-static/range {v20 .. v20}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 439
    .line 440
    .line 441
    move-result v27

    .line 442
    if-eqz v17, :cond_21

    .line 443
    .line 444
    if-eqz v21, :cond_20

    .line 445
    .line 446
    const-wide/32 v53, 0x1000000

    .line 447
    .line 448
    .line 449
    :goto_20
    or-long v18, v18, v53

    .line 450
    .line 451
    goto :goto_21

    .line 452
    :cond_20
    const-wide/32 v53, 0x800000

    .line 453
    .line 454
    .line 455
    goto :goto_20

    .line 456
    :cond_21
    :goto_21
    and-long v53, v18, v51

    .line 457
    .line 458
    cmp-long v17, v53, v28

    .line 459
    .line 460
    if-eqz v17, :cond_23

    .line 461
    .line 462
    if-eqz v27, :cond_22

    .line 463
    .line 464
    const-wide v53, 0x100000000L

    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    :goto_22
    or-long v17, v18, v53

    .line 470
    .line 471
    move-wide/from16 v18, v17

    .line 472
    .line 473
    goto :goto_23

    .line 474
    :cond_22
    const-wide v53, 0x80000000L

    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    goto :goto_22

    .line 480
    :cond_23
    :goto_23
    if-eqz v27, :cond_24

    .line 481
    .line 482
    goto :goto_24

    .line 483
    :cond_24
    move/from16 v23, v22

    .line 484
    .line 485
    :goto_24
    move/from16 v53, v11

    .line 486
    .line 487
    move/from16 v11, v23

    .line 488
    .line 489
    goto :goto_25

    .line 490
    :cond_25
    move/from16 v53, v11

    .line 491
    .line 492
    move/from16 v11, v22

    .line 493
    .line 494
    move/from16 v21, v11

    .line 495
    .line 496
    :goto_25
    const-wide/32 v54, 0x120000

    .line 497
    .line 498
    .line 499
    and-long v56, v18, v54

    .line 500
    .line 501
    cmp-long v17, v56, v28

    .line 502
    .line 503
    move/from16 v56, v11

    .line 504
    .line 505
    if-eqz v17, :cond_28

    .line 506
    .line 507
    sget-object v11, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 508
    .line 509
    if-ne v2, v11, :cond_26

    .line 510
    .line 511
    move/from16 v22, v40

    .line 512
    .line 513
    :cond_26
    if-eqz v17, :cond_28

    .line 514
    .line 515
    if-eqz v22, :cond_27

    .line 516
    .line 517
    const-wide v57, 0x1000000000L

    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    :goto_26
    or-long v18, v18, v57

    .line 523
    .line 524
    goto :goto_27

    .line 525
    :cond_27
    const-wide v57, 0x800000000L

    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    goto :goto_26

    .line 531
    :cond_28
    :goto_27
    move-wide/from16 v57, v18

    .line 532
    .line 533
    move/from16 v2, v22

    .line 534
    .line 535
    and-long v17, v57, v51

    .line 536
    .line 537
    cmp-long v11, v17, v28

    .line 538
    .line 539
    if-eqz v11, :cond_2a

    .line 540
    .line 541
    if-eqz v21, :cond_29

    .line 542
    .line 543
    const-string v17, ""

    .line 544
    .line 545
    goto :goto_28

    .line 546
    :cond_29
    move-object/from16 v17, v20

    .line 547
    .line 548
    :goto_28
    invoke-static/range {v17 .. v17}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 549
    .line 550
    .line 551
    move-result-object v17

    .line 552
    :goto_29
    move/from16 v40, v11

    .line 553
    .line 554
    move-object/from16 v11, v17

    .line 555
    .line 556
    goto :goto_2a

    .line 557
    :cond_2a
    const/16 v17, 0x0

    .line 558
    .line 559
    goto :goto_29

    .line 560
    :goto_2a
    and-long v17, v57, v34

    .line 561
    .line 562
    cmp-long v17, v17, v28

    .line 563
    .line 564
    move-object/from16 v34, v11

    .line 565
    .line 566
    if-eqz v17, :cond_2b

    .line 567
    .line 568
    iget-object v11, v1, Lq8/ye;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 569
    .line 570
    invoke-static {v11, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 571
    .line 572
    .line 573
    iget-object v8, v1, Lq8/ye;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 574
    .line 575
    invoke-virtual {v8, v15}, Landroid/view/View;->setVisibility(I)V

    .line 576
    .line 577
    .line 578
    :cond_2b
    and-long v17, v57, v38

    .line 579
    .line 580
    cmp-long v8, v17, v28

    .line 581
    .line 582
    if-eqz v8, :cond_2c

    .line 583
    .line 584
    iget-object v8, v1, Lq8/ye;->Y:Landroid/view/View;

    .line 585
    .line 586
    invoke-virtual {v8, v9}, Landroid/view/View;->setVisibility(I)V

    .line 587
    .line 588
    .line 589
    :cond_2c
    const-wide/32 v8, 0x100040

    .line 590
    .line 591
    .line 592
    and-long v8, v57, v8

    .line 593
    .line 594
    cmp-long v8, v8, v28

    .line 595
    .line 596
    if-eqz v8, :cond_2d

    .line 597
    .line 598
    iget-object v8, v1, Lq8/ye;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 599
    .line 600
    invoke-virtual {v8, v10}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 601
    .line 602
    .line 603
    :cond_2d
    and-long v8, v57, v54

    .line 604
    .line 605
    cmp-long v8, v8, v28

    .line 606
    .line 607
    if-eqz v8, :cond_2e

    .line 608
    .line 609
    iget-object v8, v1, Lq8/ye;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 610
    .line 611
    invoke-virtual {v8, v2}, Lcom/apple/android/music/common/CustomImageView;->setCircularImage(Z)V

    .line 612
    .line 613
    .line 614
    :cond_2e
    const-wide/32 v8, 0x151000

    .line 615
    .line 616
    .line 617
    and-long v8, v57, v8

    .line 618
    .line 619
    cmp-long v2, v8, v28

    .line 620
    .line 621
    if-eqz v2, :cond_2f

    .line 622
    .line 623
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 624
    .line 625
    move-object/from16 v17, v2

    .line 626
    .line 627
    check-cast v17, Lq8/w0;

    .line 628
    .line 629
    iget-object v2, v1, Lq8/ye;->Z:Lcom/apple/android/music/common/CustomImageView;

    .line 630
    .line 631
    sget-object v23, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 632
    .line 633
    const/16 v22, 0x0

    .line 634
    .line 635
    move-object/from16 v19, v24

    .line 636
    .line 637
    const/16 v24, 0x0

    .line 638
    .line 639
    const/16 v20, 0x0

    .line 640
    .line 641
    const/16 v21, 0x0

    .line 642
    .line 643
    const/16 v27, 0x0

    .line 644
    .line 645
    move-object/from16 v18, v2

    .line 646
    .line 647
    invoke-static/range {v17 .. v27}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 648
    .line 649
    .line 650
    :cond_2f
    move/from16 v2, v26

    .line 651
    .line 652
    and-long v8, v57, v49

    .line 653
    .line 654
    cmp-long v8, v8, v28

    .line 655
    .line 656
    if-eqz v8, :cond_30

    .line 657
    .line 658
    iget-object v8, v1, Lq8/ye;->a0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 659
    .line 660
    invoke-virtual {v8, v5}, Landroid/view/View;->setVisibility(I)V

    .line 661
    .line 662
    .line 663
    iget-object v5, v1, Lq8/ye;->a0:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 664
    .line 665
    invoke-virtual {v5, v0}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 666
    .line 667
    .line 668
    :cond_30
    and-long v8, v57, v30

    .line 669
    .line 670
    cmp-long v0, v8, v28

    .line 671
    .line 672
    if-eqz v0, :cond_31

    .line 673
    .line 674
    iget-object v0, v1, Lq8/ye;->b0:Landroid/widget/ImageView;

    .line 675
    .line 676
    invoke-virtual {v0, v7}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 677
    .line 678
    .line 679
    :cond_31
    and-long v7, v57, v45

    .line 680
    .line 681
    cmp-long v0, v7, v28

    .line 682
    .line 683
    if-eqz v0, :cond_32

    .line 684
    .line 685
    iget-object v0, v1, Lq8/ze;->B0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 686
    .line 687
    invoke-static {v0, v4}, LI2/f;->d(Landroid/view/View;F)V

    .line 688
    .line 689
    .line 690
    :cond_32
    and-long v4, v57, v32

    .line 691
    .line 692
    cmp-long v0, v4, v28

    .line 693
    .line 694
    if-eqz v0, :cond_33

    .line 695
    .line 696
    iget-object v0, v1, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 697
    .line 698
    invoke-virtual {v0, v13}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 699
    .line 700
    .line 701
    iget-object v0, v1, Lq8/ye;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 702
    .line 703
    invoke-virtual {v0, v12}, Landroid/view/View;->setVisibility(I)V

    .line 704
    .line 705
    .line 706
    iget-object v0, v1, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 707
    .line 708
    invoke-virtual {v0, v13}, Landroid/view/View;->setVisibility(I)V

    .line 709
    .line 710
    .line 711
    :cond_33
    and-long v4, v57, v36

    .line 712
    .line 713
    cmp-long v0, v4, v28

    .line 714
    .line 715
    if-eqz v0, :cond_34

    .line 716
    .line 717
    iget-object v0, v1, Lq8/ye;->d0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 718
    .line 719
    invoke-static {v0, v6}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 720
    .line 721
    .line 722
    :cond_34
    and-long v4, v57, v42

    .line 723
    .line 724
    cmp-long v0, v4, v28

    .line 725
    .line 726
    if-eqz v0, :cond_35

    .line 727
    .line 728
    iget-object v0, v1, Lq8/ye;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 729
    .line 730
    invoke-static {v0, v14}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 731
    .line 732
    .line 733
    iget-object v0, v1, Lq8/ye;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 734
    .line 735
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 736
    .line 737
    .line 738
    :cond_35
    if-eqz v40, :cond_36

    .line 739
    .line 740
    iget-object v0, v1, Lq8/ye;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 741
    .line 742
    move-object/from16 v3, v34

    .line 743
    .line 744
    invoke-static {v0, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 745
    .line 746
    .line 747
    iget-object v0, v1, Lq8/ye;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 748
    .line 749
    move/from16 v3, v56

    .line 750
    .line 751
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 752
    .line 753
    .line 754
    :cond_36
    const-wide/32 v3, 0x140880

    .line 755
    .line 756
    .line 757
    and-long v3, v57, v3

    .line 758
    .line 759
    cmp-long v0, v3, v28

    .line 760
    .line 761
    if-eqz v0, :cond_37

    .line 762
    .line 763
    iget-object v0, v1, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 764
    .line 765
    move-wide/from16 v4, v47

    .line 766
    .line 767
    move/from16 v3, v53

    .line 768
    .line 769
    invoke-static {v0, v3, v2, v4, v5}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->d(Lcom/apple/android/music/common/SwipingAddDownloadStateButton;IIJ)V

    .line 770
    .line 771
    .line 772
    :cond_37
    const-wide/32 v2, 0x180000

    .line 773
    .line 774
    .line 775
    and-long v2, v57, v2

    .line 776
    .line 777
    cmp-long v0, v2, v28

    .line 778
    .line 779
    if-eqz v0, :cond_38

    .line 780
    .line 781
    iget-object v0, v1, Lq8/ye;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 782
    .line 783
    move-object/from16 v2, v44

    .line 784
    .line 785
    invoke-static {v0, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 786
    .line 787
    .line 788
    goto :goto_2b

    .line 789
    :cond_38
    move-object/from16 v2, v44

    .line 790
    .line 791
    :goto_2b
    const-wide/32 v3, 0x100020

    .line 792
    .line 793
    .line 794
    and-long v3, v57, v3

    .line 795
    .line 796
    cmp-long v0, v3, v28

    .line 797
    .line 798
    if-eqz v0, :cond_39

    .line 799
    .line 800
    iget-object v0, v1, Lq8/ye;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 801
    .line 802
    move/from16 v3, v41

    .line 803
    .line 804
    invoke-virtual {v0, v3}, Lcom/apple/android/music/common/views/CustomTextView;->setIsGreyedOut(Z)V

    .line 805
    .line 806
    .line 807
    :cond_39
    const-wide/32 v3, 0x180004

    .line 808
    .line 809
    .line 810
    and-long v3, v57, v3

    .line 811
    .line 812
    cmp-long v0, v3, v28

    .line 813
    .line 814
    if-eqz v0, :cond_3a

    .line 815
    .line 816
    iget-object v0, v1, Lq8/ye;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 817
    .line 818
    move/from16 v1, v16

    .line 819
    .line 820
    invoke-static {v0, v1, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 821
    .line 822
    .line 823
    :cond_3a
    return-void

    .line 824
    :catchall_0
    move-exception v0

    .line 825
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 826
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/i0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->l0:Lcom/apple/android/music/i0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x20000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x1c

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/ye;->s0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x38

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

.method public final q0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/ye;->r0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x40000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x83

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final r0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->q0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x92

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

.method public final s0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/ye;->v0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xab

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
    iput-object p1, p0, Lq8/ye;->j0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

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

.method public final setCaption(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->m0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x44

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

.method public final setImageUrl(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->i0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbe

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

.method public final setPersistentId(J)V
    .locals 2

    .line 1
    iput-wide p1, p0, Lq8/ye;->u0:J

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide p1, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v0, 0x800

    .line 7
    .line 8
    or-long/2addr p1, v0

    .line 9
    iput-wide p1, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x140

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

.method public final setTitle(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->n0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x80000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x1b9

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final t0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/ye;->w0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xcd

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

.method public final u0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/ye;->y0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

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

.method public final v0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/ye;->x0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe0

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

.method public final w0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/ye;->A0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4000

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xf0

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/32 v0, 0x100000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

.method public final x0(Ljava/lang/Boolean;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->t0:Ljava/lang/Boolean;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xfd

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

.method public final y0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/ye;->k0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/ze;->C0:J

    .line 5
    .line 6
    const-wide/32 v2, 0x10000

    .line 7
    .line 8
    .line 9
    or-long/2addr v0, v2

    .line 10
    iput-wide v0, p0, Lq8/ze;->C0:J

    .line 11
    .line 12
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    const/16 p1, 0x143

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

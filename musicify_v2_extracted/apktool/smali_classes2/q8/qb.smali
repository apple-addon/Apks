.class public final Lq8/qb;
.super Lq8/pb;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final k0:LM0/k;

.field public final l0:LO6/a;

.field public final m0:LE5/b;

.field public final n0:LU8/b;

.field public o0:J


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
    sput-object v0, Lq8/qb;->p0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0123

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x9

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a06b0

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xa

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 15

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/qb;->p0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xb

    .line 6
    .line 7
    const/4 v12, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v12, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    const/16 v0, 0x9

    .line 15
    .line 16
    aget-object v0, v13, v0

    .line 17
    .line 18
    check-cast v0, Landroid/widget/ImageView;

    .line 19
    .line 20
    const/4 v0, 0x7

    .line 21
    aget-object v0, v13, v0

    .line 22
    .line 23
    check-cast v0, Landroid/widget/ImageView;

    .line 24
    .line 25
    const/4 v1, 0x6

    .line 26
    aget-object v1, v13, v1

    .line 27
    .line 28
    move-object v4, v1

    .line 29
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v1, 0x5

    .line 32
    aget-object v1, v13, v1

    .line 33
    .line 34
    move-object v5, v1

    .line 35
    check-cast v5, Landroid/widget/LinearLayout;

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    aget-object v1, v13, v1

    .line 39
    .line 40
    move-object v6, v1

    .line 41
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 42
    .line 43
    const/16 v1, 0x8

    .line 44
    .line 45
    aget-object v1, v13, v1

    .line 46
    .line 47
    move-object v7, v1

    .line 48
    check-cast v7, Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 49
    .line 50
    const/16 v1, 0xa

    .line 51
    .line 52
    aget-object v1, v13, v1

    .line 53
    .line 54
    move-object v8, v1

    .line 55
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    aget-object v1, v13, v1

    .line 59
    .line 60
    move-object v9, v1

    .line 61
    check-cast v9, Lcom/apple/android/music/common/MinimalSeekBar;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    aget-object v1, v13, v1

    .line 65
    .line 66
    move-object v10, v1

    .line 67
    check-cast v10, Landroid/widget/LinearLayout;

    .line 68
    .line 69
    const/4 v14, 0x4

    .line 70
    aget-object v1, v13, v14

    .line 71
    .line 72
    move-object v11, v1

    .line 73
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    move-object v1, v3

    .line 76
    move-object v3, v0

    .line 77
    move-object v0, p0

    .line 78
    invoke-direct/range {v0 .. v11}, Lq8/pb;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/MinimalSeekBar;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 79
    .line 80
    .line 81
    const-wide/16 v3, -0x1

    .line 82
    .line 83
    iput-wide v3, p0, Lq8/qb;->o0:J

    .line 84
    .line 85
    const-class v1, Lq8/w0;

    .line 86
    .line 87
    invoke-virtual {p0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 88
    .line 89
    .line 90
    iget-object v1, p0, Lq8/pb;->X:Landroid/widget/ImageView;

    .line 91
    .line 92
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lq8/pb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 96
    .line 97
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iget-object v1, p0, Lq8/pb;->Z:Landroid/widget/LinearLayout;

    .line 101
    .line 102
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lq8/pb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 106
    .line 107
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    iget-object v1, p0, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 111
    .line 112
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const/4 v1, 0x2

    .line 116
    aget-object v1, v13, v1

    .line 117
    .line 118
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 119
    .line 120
    iput-object v1, p0, Lq8/qb;->j0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 121
    .line 122
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object v1, p0, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 126
    .line 127
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, p0, Lq8/pb;->e0:Landroid/widget/LinearLayout;

    .line 131
    .line 132
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    iget-object v1, p0, Lq8/pb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 136
    .line 137
    invoke-virtual {v1, v12}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    const v1, 0x7f0a02dc

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    new-instance v1, LM0/k;

    .line 147
    .line 148
    invoke-direct {v1, p0}, LM0/k;-><init>(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    iput-object v1, p0, Lq8/qb;->k0:LM0/k;

    .line 152
    .line 153
    new-instance v1, LO6/a;

    .line 154
    .line 155
    invoke-direct {v1, p0}, LO6/a;-><init>(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    iput-object v1, p0, Lq8/qb;->l0:LO6/a;

    .line 159
    .line 160
    new-instance v1, LE5/b;

    .line 161
    .line 162
    invoke-direct {v1, p0}, LE5/b;-><init>(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    iput-object v1, p0, Lq8/qb;->m0:LE5/b;

    .line 166
    .line 167
    new-instance v1, LU8/b;

    .line 168
    .line 169
    invoke-direct {v1, p0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 170
    .line 171
    .line 172
    iput-object v1, p0, Lq8/qb;->n0:LU8/b;

    .line 173
    .line 174
    invoke-virtual {p0}, Lq8/qb;->x()V

    .line 175
    .line 176
    .line 177
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    check-cast p3, Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 12
    .line 13
    const-wide/16 v0, 0x1

    .line 14
    .line 15
    or-long/2addr p2, v0

    .line 16
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1

    .line 23
    :cond_1
    const/16 p3, 0x113

    .line 24
    .line 25
    if-ne p2, p3, :cond_2

    .line 26
    .line 27
    monitor-enter p0

    .line 28
    :try_start_1
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 29
    .line 30
    const-wide/16 v0, 0x8

    .line 31
    .line 32
    or-long/2addr p2, v0

    .line 33
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return p1

    .line 37
    :catchall_1
    move-exception p1

    .line 38
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    throw p1

    .line 40
    :cond_2
    const/16 p3, 0x177

    .line 41
    .line 42
    if-ne p2, p3, :cond_3

    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :try_start_2
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 46
    .line 47
    const-wide/16 v0, 0x10

    .line 48
    .line 49
    or-long/2addr p2, v0

    .line 50
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return p1

    .line 54
    :catchall_2
    move-exception p1

    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 56
    throw p1

    .line 57
    :cond_3
    const/16 p3, 0x7a

    .line 58
    .line 59
    if-ne p2, p3, :cond_4

    .line 60
    .line 61
    monitor-enter p0

    .line 62
    :try_start_3
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 63
    .line 64
    const-wide/16 v0, 0x20

    .line 65
    .line 66
    or-long/2addr p2, v0

    .line 67
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return p1

    .line 71
    :catchall_3
    move-exception p1

    .line 72
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 73
    throw p1

    .line 74
    :cond_4
    const/16 p3, 0x1c0

    .line 75
    .line 76
    if-ne p2, p3, :cond_5

    .line 77
    .line 78
    monitor-enter p0

    .line 79
    :try_start_4
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 80
    .line 81
    const-wide/16 v0, 0x40

    .line 82
    .line 83
    or-long/2addr p2, v0

    .line 84
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 85
    .line 86
    monitor-exit p0

    .line 87
    return p1

    .line 88
    :catchall_4
    move-exception p1

    .line 89
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 90
    throw p1

    .line 91
    :cond_5
    const/16 p3, 0x146

    .line 92
    .line 93
    if-ne p2, p3, :cond_6

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_5
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 97
    .line 98
    const-wide/16 v0, 0x80

    .line 99
    .line 100
    or-long/2addr p2, v0

    .line 101
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 102
    .line 103
    monitor-exit p0

    .line 104
    return p1

    .line 105
    :catchall_5
    move-exception p1

    .line 106
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 107
    throw p1

    .line 108
    :cond_6
    const/16 p3, 0x7b

    .line 109
    .line 110
    if-ne p2, p3, :cond_7

    .line 111
    .line 112
    monitor-enter p0

    .line 113
    :try_start_6
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 114
    .line 115
    const-wide/16 v0, 0x100

    .line 116
    .line 117
    or-long/2addr p2, v0

    .line 118
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 119
    .line 120
    monitor-exit p0

    .line 121
    return p1

    .line 122
    :catchall_6
    move-exception p1

    .line 123
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 124
    throw p1

    .line 125
    :cond_7
    const/16 p3, 0x178

    .line 126
    .line 127
    if-ne p2, p3, :cond_8

    .line 128
    .line 129
    monitor-enter p0

    .line 130
    :try_start_7
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 131
    .line 132
    const-wide/16 v0, 0x200

    .line 133
    .line 134
    or-long/2addr p2, v0

    .line 135
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 136
    .line 137
    monitor-exit p0

    .line 138
    return p1

    .line 139
    :catchall_7
    move-exception p1

    .line 140
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    .line 141
    throw p1

    .line 142
    :cond_8
    const/16 p3, 0x1c1

    .line 143
    .line 144
    if-ne p2, p3, :cond_9

    .line 145
    .line 146
    monitor-enter p0

    .line 147
    :try_start_8
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 148
    .line 149
    const-wide/16 v0, 0x400

    .line 150
    .line 151
    or-long/2addr p2, v0

    .line 152
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 153
    .line 154
    monitor-exit p0

    .line 155
    return p1

    .line 156
    :catchall_8
    move-exception p1

    .line 157
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    .line 158
    throw p1

    .line 159
    :cond_9
    const/16 p3, 0x21

    .line 160
    .line 161
    if-ne p2, p3, :cond_a

    .line 162
    .line 163
    monitor-enter p0

    .line 164
    :try_start_9
    iget-wide p2, p0, Lq8/qb;->o0:J

    .line 165
    .line 166
    const-wide/16 v0, 0x800

    .line 167
    .line 168
    or-long/2addr p2, v0

    .line 169
    iput-wide p2, p0, Lq8/qb;->o0:J

    .line 170
    .line 171
    monitor-exit p0

    .line 172
    return p1

    .line 173
    :catchall_9
    move-exception p1

    .line 174
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_9

    .line 175
    throw p1

    .line 176
    :cond_a
    :goto_0
    const/4 p0, 0x0

    .line 177
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 5

    .line 1
    iget-object p2, p0, Lq8/pb;->h0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    iget-object p0, p0, Lq8/pb;->g0:Lcom/apple/android/music/player/Y0;

    .line 4
    .line 5
    if-eqz p2, :cond_5

    .line 6
    .line 7
    if-eqz p0, :cond_5

    .line 8
    .line 9
    iget p0, p0, Lcom/apple/android/music/player/Y0;->W:I

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const v0, 0x7f0a0126

    .line 16
    .line 17
    .line 18
    if-eq p1, v0, :cond_0

    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :cond_0
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 31
    .line 32
    const v1, 0x7f0d01ff

    .line 33
    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-static {p1, v1, v2, v3, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Lq8/X2;

    .line 42
    .line 43
    const v0, 0x7f0804ff

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lq8/X2;->o0(I)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 50
    .line 51
    iget v1, v0, Lcom/apple/android/music/player/Y0;->U:I

    .line 52
    .line 53
    int-to-float v1, v1

    .line 54
    const/high16 v3, 0x447a0000    # 1000.0f

    .line 55
    .line 56
    div-float/2addr v1, v3

    .line 57
    iget v3, v0, Lcom/apple/android/music/player/Y0;->T:I

    .line 58
    .line 59
    if-lez v3, :cond_2

    .line 60
    .line 61
    const/4 v3, 0x0

    .line 62
    cmpl-float v4, v1, v3

    .line 63
    .line 64
    if-lez v4, :cond_2

    .line 65
    .line 66
    iget-object v0, v0, Lcom/apple/android/music/player/Y0;->V:Ljava/lang/String;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    const/high16 v4, 0x3f800000    # 1.0f

    .line 75
    .line 76
    rem-float v4, v1, v4

    .line 77
    .line 78
    cmpl-float v3, v4, v3

    .line 79
    .line 80
    if-nez v3, :cond_1

    .line 81
    .line 82
    const v3, 0x7f14083e

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    const v3, 0x7f14083f

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-object v3, p2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 94
    .line 95
    iget v3, v3, Lcom/apple/android/music/player/Y0;->T:I

    .line 96
    .line 97
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    iget-object v4, p2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 106
    .line 107
    iget-object v4, v4, Lcom/apple/android/music/player/Y0;->V:Ljava/lang/String;

    .line 108
    .line 109
    filled-new-array {v3, v1, v4}, [Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    goto :goto_1

    .line 118
    :cond_2
    move-object v0, v2

    .line 119
    :goto_1
    const/4 v1, 0x3

    .line 120
    if-ne p0, v1, :cond_3

    .line 121
    .line 122
    const p0, 0x7f1407e8

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p0}, Lq8/X2;->r0(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Lq8/X2;->p0(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_3
    const/4 v1, 0x2

    .line 133
    if-ne p0, v1, :cond_5

    .line 134
    .line 135
    const p0, 0x7f1407e9

    .line 136
    .line 137
    .line 138
    invoke-virtual {p1, p0}, Lq8/X2;->r0(I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p1, v0}, Lq8/X2;->p0(Ljava/lang/String;)V

    .line 142
    .line 143
    .line 144
    iget-object p0, p2, Lcom/apple/android/music/player/e1;->V:Lcom/apple/android/music/player/Y0;

    .line 145
    .line 146
    iget p0, p0, Lcom/apple/android/music/player/Y0;->X:I

    .line 147
    .line 148
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    sget-object v1, Lcom/apple/android/music/model/AudioCapability;->HiResLossless:Lcom/apple/android/music/model/AudioCapability;

    .line 153
    .line 154
    invoke-static {p0, v1}, Lcom/apple/android/music/util/AudioDeviceCapabilities;->a(Ljava/lang/Integer;Lcom/apple/android/music/model/AudioCapability;)Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    if-eqz p0, :cond_4

    .line 159
    .line 160
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    const v1, 0x7f140645

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    invoke-virtual {p1, p0}, Lq8/X2;->q0(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :cond_4
    :goto_2
    new-instance p0, Lcom/apple/android/music/player/b1;

    .line 175
    .line 176
    invoke-direct {p0, p2, v0}, Lcom/apple/android/music/player/b1;-><init>(Lcom/apple/android/music/player/e1;Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    new-instance v1, Lcom/apple/android/music/player/c1;

    .line 180
    .line 181
    invoke-direct {v1, p2, v0}, Lcom/apple/android/music/player/c1;-><init>(Lcom/apple/android/music/player/e1;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    new-instance v0, Landroidx/appcompat/app/d$a;

    .line 185
    .line 186
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    invoke-direct {v0, v3}, Landroidx/appcompat/app/d$a;-><init>(Landroid/content/Context;)V

    .line 191
    .line 192
    .line 193
    iget-object v3, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 194
    .line 195
    invoke-virtual {v0, v3}, Landroidx/appcompat/app/d$a;->setView(Landroid/view/View;)Landroidx/appcompat/app/d$a;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    const v3, 0x7f1400ee

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0, v3, p0}, Landroidx/appcompat/app/d$a;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/d$a;

    .line 203
    .line 204
    .line 205
    move-result-object p0

    .line 206
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    const v3, 0x7f140938

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-virtual {p0, v0, v1}, Landroidx/appcompat/app/d$a;->b(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p0}, Landroidx/appcompat/app/d$a;->create()Landroidx/appcompat/app/d;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 225
    .line 226
    .line 227
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 228
    .line 229
    .line 230
    move-result-object p0

    .line 231
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 232
    .line 233
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 234
    .line 235
    const-string v3, "AudioQualityDisclosure"

    .line 236
    .line 237
    invoke-static {p0, v0, v1, v3, v2}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 238
    .line 239
    .line 240
    invoke-virtual {p2}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    new-instance v0, Lcom/apple/android/music/player/d1;

    .line 245
    .line 246
    invoke-direct {v0, p2, p1}, Lcom/apple/android/music/player/d1;-><init>(Lcom/apple/android/music/player/e1;Lq8/X2;)V

    .line 247
    .line 248
    .line 249
    invoke-static {p0, v0}, Lcom/apple/android/music/metrics/b;->B(Landroid/content/Context;LN8/d;)V

    .line 250
    .line 251
    .line 252
    :cond_5
    :goto_3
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
    invoke-virtual {p0, p2}, Lq8/qb;->q0(Lcom/apple/android/music/player/Y0;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xb6

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/qb;->p0(Ljava/lang/Float;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x5f

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 27
    .line 28
    invoke-virtual {p0, p2}, Lq8/qb;->o0(Lcom/apple/android/music/player/e1;)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final l()V
    .locals 43

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/qb;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/qb;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/pb;->g0:Lcom/apple/android/music/player/Y0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/pb;->i0:Ljava/lang/Float;

    .line 14
    .line 15
    const-wide/16 v7, 0x1ff9

    .line 16
    .line 17
    and-long/2addr v7, v2

    .line 18
    cmp-long v7, v7, v4

    .line 19
    .line 20
    move-wide/from16 v16, v4

    .line 21
    .line 22
    const-wide/16 v18, 0x1009

    .line 23
    .line 24
    const-wide/16 v20, 0x1081

    .line 25
    .line 26
    const-wide/16 v22, 0x1201

    .line 27
    .line 28
    const-wide/16 v24, 0x1041

    .line 29
    .line 30
    const-wide/16 v26, 0x1061

    .line 31
    .line 32
    const-wide/16 v28, 0x1401

    .line 33
    .line 34
    if-eqz v7, :cond_11

    .line 35
    .line 36
    and-long v30, v2, v26

    .line 37
    .line 38
    cmp-long v7, v30, v16

    .line 39
    .line 40
    if-eqz v7, :cond_5

    .line 41
    .line 42
    if-eqz v0, :cond_0

    .line 43
    .line 44
    iget v7, v0, Lcom/apple/android/music/player/Y0;->b:I

    .line 45
    .line 46
    const-wide/16 v30, 0x1011

    .line 47
    .line 48
    iget v10, v0, Lcom/apple/android/music/player/Y0;->c:I

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const-wide/16 v30, 0x1011

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    const/4 v10, 0x0

    .line 55
    :goto_0
    and-long v32, v2, v24

    .line 56
    .line 57
    cmp-long v11, v32, v16

    .line 58
    .line 59
    if-eqz v11, :cond_3

    .line 60
    .line 61
    if-lez v10, :cond_1

    .line 62
    .line 63
    const/16 v32, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    const/16 v32, 0x0

    .line 67
    .line 68
    :goto_1
    if-eqz v11, :cond_4

    .line 69
    .line 70
    if-eqz v32, :cond_2

    .line 71
    .line 72
    const-wide/16 v33, 0x4000

    .line 73
    .line 74
    :goto_2
    or-long v2, v2, v33

    .line 75
    .line 76
    goto :goto_3

    .line 77
    :cond_2
    const-wide/16 v33, 0x2000

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const/16 v32, 0x0

    .line 81
    .line 82
    :cond_4
    :goto_3
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 83
    .line 84
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v11

    .line 88
    sget-object v33, LL7/b;->a:LL7/b;

    .line 89
    .line 90
    const-wide/16 v33, 0x1101

    .line 91
    .line 92
    const-string v12, "context"

    .line 93
    .line 94
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {v11, v7}, LBj/a;->g(Landroid/content/Context;I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v12

    .line 101
    const v13, 0x7f140492

    .line 102
    .line 103
    .line 104
    invoke-virtual {v11, v13}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v13

    .line 108
    const-wide/16 v35, 0x1801

    .line 109
    .line 110
    invoke-static {v11, v10}, LBj/a;->g(Landroid/content/Context;I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v14

    .line 114
    const v15, 0x7f14048f

    .line 115
    .line 116
    .line 117
    invoke-virtual {v11, v15}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v11

    .line 121
    invoke-static {v12, v13, v14, v11}, LI3/d;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    goto :goto_4

    .line 126
    :cond_5
    const-wide/16 v30, 0x1011

    .line 127
    .line 128
    const-wide/16 v33, 0x1101

    .line 129
    .line 130
    const-wide/16 v35, 0x1801

    .line 131
    .line 132
    const/4 v7, 0x0

    .line 133
    const/4 v10, 0x0

    .line 134
    const/4 v11, 0x0

    .line 135
    const/16 v32, 0x0

    .line 136
    .line 137
    :goto_4
    and-long v12, v2, v22

    .line 138
    .line 139
    cmp-long v12, v12, v16

    .line 140
    .line 141
    if-eqz v12, :cond_6

    .line 142
    .line 143
    if-eqz v0, :cond_6

    .line 144
    .line 145
    iget-boolean v12, v0, Lcom/apple/android/music/player/Y0;->g:Z

    .line 146
    .line 147
    goto :goto_5

    .line 148
    :cond_6
    const/4 v12, 0x0

    .line 149
    :goto_5
    and-long v13, v2, v20

    .line 150
    .line 151
    cmp-long v13, v13, v16

    .line 152
    .line 153
    if-eqz v13, :cond_8

    .line 154
    .line 155
    if-eqz v0, :cond_7

    .line 156
    .line 157
    iget v13, v0, Lcom/apple/android/music/player/Y0;->d:I

    .line 158
    .line 159
    goto :goto_6

    .line 160
    :cond_7
    const/4 v13, 0x0

    .line 161
    :goto_6
    if-nez v13, :cond_8

    .line 162
    .line 163
    const/4 v13, 0x1

    .line 164
    goto :goto_7

    .line 165
    :cond_8
    const/4 v13, 0x0

    .line 166
    :goto_7
    and-long v14, v2, v18

    .line 167
    .line 168
    cmp-long v14, v14, v16

    .line 169
    .line 170
    if-eqz v14, :cond_c

    .line 171
    .line 172
    if-eqz v0, :cond_9

    .line 173
    .line 174
    iget-boolean v15, v0, Lcom/apple/android/music/player/Y0;->a:Z

    .line 175
    .line 176
    goto :goto_8

    .line 177
    :cond_9
    const/4 v15, 0x0

    .line 178
    :goto_8
    if-eqz v14, :cond_b

    .line 179
    .line 180
    if-eqz v15, :cond_a

    .line 181
    .line 182
    const-wide/32 v37, 0x10000

    .line 183
    .line 184
    .line 185
    :goto_9
    or-long v2, v2, v37

    .line 186
    .line 187
    goto :goto_a

    .line 188
    :cond_a
    const-wide/32 v37, 0x8000

    .line 189
    .line 190
    .line 191
    goto :goto_9

    .line 192
    :cond_b
    :goto_a
    if-eqz v15, :cond_c

    .line 193
    .line 194
    const/4 v14, 0x4

    .line 195
    goto :goto_b

    .line 196
    :cond_c
    const/4 v14, 0x0

    .line 197
    :goto_b
    and-long v37, v2, v35

    .line 198
    .line 199
    cmp-long v15, v37, v16

    .line 200
    .line 201
    if-eqz v15, :cond_d

    .line 202
    .line 203
    if-eqz v0, :cond_d

    .line 204
    .line 205
    iget v15, v0, Lcom/apple/android/music/player/Y0;->W:I

    .line 206
    .line 207
    goto :goto_c

    .line 208
    :cond_d
    const/4 v15, 0x0

    .line 209
    :goto_c
    and-long v37, v2, v33

    .line 210
    .line 211
    cmp-long v37, v37, v16

    .line 212
    .line 213
    if-eqz v37, :cond_e

    .line 214
    .line 215
    if-eqz v0, :cond_e

    .line 216
    .line 217
    iget-object v4, v0, Lcom/apple/android/music/player/Y0;->j:Ljava/lang/StringBuilder;

    .line 218
    .line 219
    iget v8, v0, Lcom/apple/android/music/player/Y0;->b:I

    .line 220
    .line 221
    invoke-static {v8, v4}, LBj/a;->d(ILjava/lang/StringBuilder;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    goto :goto_d

    .line 226
    :cond_e
    const/4 v4, 0x0

    .line 227
    :goto_d
    and-long v39, v2, v30

    .line 228
    .line 229
    cmp-long v8, v39, v16

    .line 230
    .line 231
    if-eqz v8, :cond_f

    .line 232
    .line 233
    if-eqz v0, :cond_f

    .line 234
    .line 235
    iget-boolean v8, v0, Lcom/apple/android/music/player/Y0;->h:Z

    .line 236
    .line 237
    goto :goto_e

    .line 238
    :cond_f
    const/4 v8, 0x0

    .line 239
    :goto_e
    and-long v39, v2, v28

    .line 240
    .line 241
    cmp-long v39, v39, v16

    .line 242
    .line 243
    if-eqz v39, :cond_10

    .line 244
    .line 245
    if-eqz v0, :cond_10

    .line 246
    .line 247
    new-instance v5, Ljava/lang/StringBuilder;

    .line 248
    .line 249
    const-string v9, "-"

    .line 250
    .line 251
    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    iget v9, v0, Lcom/apple/android/music/player/Y0;->c:I

    .line 255
    .line 256
    move-wide/from16 v41, v2

    .line 257
    .line 258
    iget v2, v0, Lcom/apple/android/music/player/Y0;->b:I

    .line 259
    .line 260
    sub-int/2addr v9, v2

    .line 261
    const/4 v2, 0x0

    .line 262
    invoke-static {v2, v9}, Ljava/lang/Math;->max(II)I

    .line 263
    .line 264
    .line 265
    move-result v3

    .line 266
    iget-object v0, v0, Lcom/apple/android/music/player/Y0;->k:Ljava/lang/StringBuilder;

    .line 267
    .line 268
    invoke-static {v3, v0}, LBj/a;->d(ILjava/lang/StringBuilder;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v0

    .line 272
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object v0

    .line 279
    move-wide/from16 v2, v41

    .line 280
    .line 281
    goto :goto_f

    .line 282
    :cond_10
    move-wide/from16 v41, v2

    .line 283
    .line 284
    move-wide/from16 v2, v41

    .line 285
    .line 286
    const/4 v0, 0x0

    .line 287
    goto :goto_f

    .line 288
    :cond_11
    const-wide/16 v30, 0x1011

    .line 289
    .line 290
    const-wide/16 v33, 0x1101

    .line 291
    .line 292
    const-wide/16 v35, 0x1801

    .line 293
    .line 294
    const/4 v0, 0x0

    .line 295
    const/4 v4, 0x0

    .line 296
    const/4 v7, 0x0

    .line 297
    const/4 v8, 0x0

    .line 298
    const/4 v10, 0x0

    .line 299
    const/4 v11, 0x0

    .line 300
    const/4 v12, 0x0

    .line 301
    const/4 v13, 0x0

    .line 302
    const/4 v14, 0x0

    .line 303
    const/4 v15, 0x0

    .line 304
    const/16 v32, 0x0

    .line 305
    .line 306
    :goto_f
    const-wide/16 v41, 0x1002

    .line 307
    .line 308
    and-long v41, v2, v41

    .line 309
    .line 310
    cmp-long v5, v41, v16

    .line 311
    .line 312
    if-eqz v5, :cond_12

    .line 313
    .line 314
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 315
    .line 316
    .line 317
    move-result v6

    .line 318
    goto :goto_10

    .line 319
    :cond_12
    const/4 v6, 0x0

    .line 320
    :goto_10
    and-long v24, v2, v24

    .line 321
    .line 322
    cmp-long v24, v24, v16

    .line 323
    .line 324
    if-eqz v24, :cond_14

    .line 325
    .line 326
    if-eqz v32, :cond_13

    .line 327
    .line 328
    goto :goto_11

    .line 329
    :cond_13
    const/16 v10, 0x64

    .line 330
    .line 331
    goto :goto_11

    .line 332
    :cond_14
    const/4 v10, 0x0

    .line 333
    :goto_11
    and-long v35, v2, v35

    .line 334
    .line 335
    cmp-long v25, v35, v16

    .line 336
    .line 337
    if-eqz v25, :cond_15

    .line 338
    .line 339
    iget-object v9, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 340
    .line 341
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 342
    .line 343
    .line 344
    move-result-object v9

    .line 345
    move-wide/from16 v35, v2

    .line 346
    .line 347
    iget-object v2, v1, Lq8/pb;->X:Landroid/widget/ImageView;

    .line 348
    .line 349
    const/4 v3, 0x1

    .line 350
    invoke-virtual {v9, v2, v15, v3}, Lq8/W2;->F(Landroid/view/View;IZ)V

    .line 351
    .line 352
    .line 353
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 354
    .line 355
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 356
    .line 357
    .line 358
    move-result-object v2

    .line 359
    iget-object v9, v1, Lq8/pb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 360
    .line 361
    invoke-virtual {v2, v9, v15, v3}, Lq8/W2;->I(Landroid/view/View;IZ)V

    .line 362
    .line 363
    .line 364
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 365
    .line 366
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    iget-object v9, v1, Lq8/pb;->Z:Landroid/widget/LinearLayout;

    .line 371
    .line 372
    invoke-virtual {v2, v9, v15, v3}, Lq8/W2;->I(Landroid/view/View;IZ)V

    .line 373
    .line 374
    .line 375
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 376
    .line 377
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 378
    .line 379
    .line 380
    move-result-object v2

    .line 381
    iget-object v3, v1, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 382
    .line 383
    const/4 v9, 0x0

    .line 384
    invoke-virtual {v2, v3, v15, v9}, Lq8/W2;->F(Landroid/view/View;IZ)V

    .line 385
    .line 386
    .line 387
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 388
    .line 389
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 390
    .line 391
    .line 392
    move-result-object v2

    .line 393
    iget-object v3, v1, Lq8/pb;->b0:Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;

    .line 394
    .line 395
    invoke-virtual {v2, v3, v15, v9}, Lq8/W2;->I(Landroid/view/View;IZ)V

    .line 396
    .line 397
    .line 398
    goto :goto_12

    .line 399
    :cond_15
    move-wide/from16 v35, v2

    .line 400
    .line 401
    :goto_12
    const-wide/16 v2, 0x1000

    .line 402
    .line 403
    and-long v2, v35, v2

    .line 404
    .line 405
    cmp-long v2, v2, v16

    .line 406
    .line 407
    if-eqz v2, :cond_17

    .line 408
    .line 409
    iget-object v2, v1, Lq8/pb;->Z:Landroid/widget/LinearLayout;

    .line 410
    .line 411
    iget-object v3, v1, Lq8/qb;->n0:LU8/b;

    .line 412
    .line 413
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 414
    .line 415
    .line 416
    iget-object v2, v1, Lq8/qb;->j0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 417
    .line 418
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 419
    .line 420
    .line 421
    move-result-object v3

    .line 422
    const v9, 0x7f070401

    .line 423
    .line 424
    .line 425
    invoke-virtual {v3, v9}, Landroid/content/res/Resources;->getDimension(I)F

    .line 426
    .line 427
    .line 428
    move-result v3

    .line 429
    neg-float v3, v3

    .line 430
    const/4 v9, 0x0

    .line 431
    invoke-static {v2, v3, v9}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 432
    .line 433
    .line 434
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 435
    .line 436
    iget-object v3, v1, Lq8/qb;->l0:LO6/a;

    .line 437
    .line 438
    iget-object v9, v1, Lq8/qb;->m0:LE5/b;

    .line 439
    .line 440
    iget-object v15, v1, Lq8/qb;->k0:LM0/k;

    .line 441
    .line 442
    if-nez v3, :cond_16

    .line 443
    .line 444
    if-nez v9, :cond_16

    .line 445
    .line 446
    if-nez v15, :cond_16

    .line 447
    .line 448
    move/from16 v25, v5

    .line 449
    .line 450
    const/4 v5, 0x0

    .line 451
    invoke-virtual {v2, v5}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 452
    .line 453
    .line 454
    goto :goto_13

    .line 455
    :cond_16
    move/from16 v25, v5

    .line 456
    .line 457
    new-instance v5, LI2/c;

    .line 458
    .line 459
    invoke-direct {v5, v15, v3, v9}, LI2/c;-><init>(LM0/k;LO6/a;LE5/b;)V

    .line 460
    .line 461
    .line 462
    invoke-virtual {v2, v5}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 463
    .line 464
    .line 465
    goto :goto_13

    .line 466
    :cond_17
    move/from16 v25, v5

    .line 467
    .line 468
    :goto_13
    and-long v2, v35, v33

    .line 469
    .line 470
    cmp-long v2, v2, v16

    .line 471
    .line 472
    if-eqz v2, :cond_18

    .line 473
    .line 474
    iget-object v2, v1, Lq8/pb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 475
    .line 476
    invoke-static {v2, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 477
    .line 478
    .line 479
    :cond_18
    and-long v2, v35, v22

    .line 480
    .line 481
    cmp-long v2, v2, v16

    .line 482
    .line 483
    if-eqz v2, :cond_19

    .line 484
    .line 485
    iget-object v2, v1, Lq8/pb;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 486
    .line 487
    invoke-virtual {v2, v12}, Landroid/view/View;->setSelected(Z)V

    .line 488
    .line 489
    .line 490
    iget-object v2, v1, Lq8/pb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 491
    .line 492
    invoke-virtual {v2, v12}, Landroid/view/View;->setSelected(Z)V

    .line 493
    .line 494
    .line 495
    :cond_19
    and-long v2, v35, v30

    .line 496
    .line 497
    cmp-long v2, v2, v16

    .line 498
    .line 499
    if-eqz v2, :cond_1a

    .line 500
    .line 501
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 502
    .line 503
    invoke-virtual {v2, v8}, Landroid/view/View;->setEnabled(Z)V

    .line 504
    .line 505
    .line 506
    :cond_1a
    and-long v2, v35, v26

    .line 507
    .line 508
    cmp-long v2, v2, v16

    .line 509
    .line 510
    if-eqz v2, :cond_1b

    .line 511
    .line 512
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 513
    .line 514
    const/4 v3, 0x4

    .line 515
    if-lt v2, v3, :cond_1b

    .line 516
    .line 517
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 518
    .line 519
    invoke-virtual {v2, v11}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 520
    .line 521
    .line 522
    :cond_1b
    and-long v2, v35, v20

    .line 523
    .line 524
    cmp-long v2, v2, v16

    .line 525
    .line 526
    if-eqz v2, :cond_1c

    .line 527
    .line 528
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 529
    .line 530
    invoke-virtual {v2, v13}, Landroid/widget/ProgressBar;->setIndeterminate(Z)V

    .line 531
    .line 532
    .line 533
    :cond_1c
    if-eqz v24, :cond_1d

    .line 534
    .line 535
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 536
    .line 537
    invoke-virtual {v2, v10}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 538
    .line 539
    .line 540
    :cond_1d
    const-wide/16 v2, 0x1021

    .line 541
    .line 542
    and-long v2, v35, v2

    .line 543
    .line 544
    cmp-long v2, v2, v16

    .line 545
    .line 546
    if-eqz v2, :cond_1e

    .line 547
    .line 548
    iget-object v2, v1, Lq8/pb;->d0:Lcom/apple/android/music/common/MinimalSeekBar;

    .line 549
    .line 550
    invoke-virtual {v2}, Landroid/widget/ProgressBar;->getProgress()I

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    if-eq v7, v3, :cond_1e

    .line 555
    .line 556
    invoke-virtual {v2, v7}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 557
    .line 558
    .line 559
    :cond_1e
    if-eqz v25, :cond_1f

    .line 560
    .line 561
    iget-object v2, v1, Lq8/pb;->e0:Landroid/widget/LinearLayout;

    .line 562
    .line 563
    invoke-static {v6}, LI2/f;->a(F)I

    .line 564
    .line 565
    .line 566
    move-result v3

    .line 567
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 568
    .line 569
    .line 570
    move-result v4

    .line 571
    invoke-virtual {v2}, Landroid/view/View;->getPaddingRight()I

    .line 572
    .line 573
    .line 574
    move-result v5

    .line 575
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 576
    .line 577
    .line 578
    move-result v7

    .line 579
    invoke-virtual {v2, v3, v4, v5, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 580
    .line 581
    .line 582
    iget-object v2, v1, Lq8/pb;->e0:Landroid/widget/LinearLayout;

    .line 583
    .line 584
    invoke-static {v6}, LI2/f;->a(F)I

    .line 585
    .line 586
    .line 587
    move-result v3

    .line 588
    invoke-virtual {v2}, Landroid/view/View;->getPaddingLeft()I

    .line 589
    .line 590
    .line 591
    move-result v4

    .line 592
    invoke-virtual {v2}, Landroid/view/View;->getPaddingTop()I

    .line 593
    .line 594
    .line 595
    move-result v5

    .line 596
    invoke-virtual {v2}, Landroid/view/View;->getPaddingBottom()I

    .line 597
    .line 598
    .line 599
    move-result v6

    .line 600
    invoke-virtual {v2, v4, v5, v3, v6}, Landroid/view/View;->setPadding(IIII)V

    .line 601
    .line 602
    .line 603
    :cond_1f
    and-long v2, v35, v18

    .line 604
    .line 605
    cmp-long v2, v2, v16

    .line 606
    .line 607
    if-eqz v2, :cond_20

    .line 608
    .line 609
    iget-object v2, v1, Lq8/pb;->e0:Landroid/widget/LinearLayout;

    .line 610
    .line 611
    invoke-virtual {v2, v14}, Landroid/view/View;->setVisibility(I)V

    .line 612
    .line 613
    .line 614
    :cond_20
    and-long v2, v35, v28

    .line 615
    .line 616
    cmp-long v2, v2, v16

    .line 617
    .line 618
    if-eqz v2, :cond_21

    .line 619
    .line 620
    iget-object v1, v1, Lq8/pb;->f0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 621
    .line 622
    invoke-static {v1, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 623
    .line 624
    .line 625
    :cond_21
    return-void

    .line 626
    :catchall_0
    move-exception v0

    .line 627
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 628
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/pb;->h0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/qb;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/qb;->o0:J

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

.method public final p0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/pb;->i0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/qb;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/qb;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb6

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

.method public final q0(Lcom/apple/android/music/player/Y0;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/pb;->g0:Lcom/apple/android/music/player/Y0;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/qb;->o0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/qb;->o0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/qb;->o0:J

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
    const-wide/16 v0, 0x1000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/qb;->o0:J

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

.class public final Lq8/Ed;
.super Lq8/Dd;
.source "MusicApp"

# interfaces
.implements LU8/d$a;


# static fields
.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final n0:LU8/d;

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
    sput-object v0, Lq8/Ed;->p0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a013a

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0150

    .line 16
    .line 17
    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/Ed;->p0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x7

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    aget-object v1, v0, v1

    .line 23
    .line 24
    move-object v6, v1

    .line 25
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    aget-object v1, v0, v1

    .line 29
    .line 30
    move-object v7, v1

    .line 31
    check-cast v7, Landroid/widget/ImageView;

    .line 32
    .line 33
    const/4 v1, 0x5

    .line 34
    aget-object v1, v0, v1

    .line 35
    .line 36
    move-object v8, v1

    .line 37
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    const/4 v1, 0x4

    .line 40
    aget-object v1, v0, v1

    .line 41
    .line 42
    move-object v9, v1

    .line 43
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    aget-object v1, v0, v1

    .line 47
    .line 48
    move-object v10, v1

    .line 49
    check-cast v10, Lcom/apple/android/music/common/CustomImageView;

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    aget-object v1, v0, v1

    .line 53
    .line 54
    move-object v11, v1

    .line 55
    check-cast v11, Lcom/apple/android/music/common/views/Monogram;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    aget-object v0, v0, v1

    .line 59
    .line 60
    move-object v12, v0

    .line 61
    check-cast v12, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 62
    .line 63
    move-object v3, p0

    .line 64
    move-object v4, p1

    .line 65
    move-object v5, p2

    .line 66
    invoke-direct/range {v3 .. v12}, Lq8/Dd;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/Monogram;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 67
    .line 68
    .line 69
    const-wide/16 p0, -0x1

    .line 70
    .line 71
    iput-wide p0, v3, Lq8/Ed;->o0:J

    .line 72
    .line 73
    iget-object p0, v3, Lq8/Dd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 74
    .line 75
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, v3, Lq8/Dd;->Y:Landroid/widget/ImageView;

    .line 79
    .line 80
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, v3, Lq8/Dd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, v3, Lq8/Dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, v3, Lq8/Dd;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 94
    .line 95
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, v3, Lq8/Dd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 99
    .line 100
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object p0, v3, Lq8/Dd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    const p0, 0x7f0a02dc

    .line 109
    .line 110
    .line 111
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    new-instance p0, LU8/d;

    .line 115
    .line 116
    invoke-direct {p0, v3}, LU8/d;-><init>(LU8/d$a;)V

    .line 117
    .line 118
    .line 119
    iput-object p0, v3, Lq8/Ed;->n0:LU8/d;

    .line 120
    .line 121
    invoke-virtual {v3}, Lq8/Ed;->x()V

    .line 122
    .line 123
    .line 124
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
    iget-object p0, p0, Lq8/Dd;->f0:Lcom/apple/android/music/player/e1;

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
    const/16 v0, 0xdf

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
    invoke-virtual {p0, p1}, Lq8/Ed;->q0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x15e

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Lz3/w;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/Ed;->s0(Lz3/w;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x1a

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/Ed;->setArtworkBGColor(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x1d

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/Ed;->setArtworkUrl(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0x150

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    return v1

    .line 56
    :cond_4
    const/16 v0, 0x79

    .line 57
    .line 58
    if-ne v0, p1, :cond_5

    .line 59
    .line 60
    check-cast p2, Ljava/lang/Boolean;

    .line 61
    .line 62
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1}, Lq8/Ed;->setEditable(Z)V

    .line 67
    .line 68
    .line 69
    return v1

    .line 70
    :cond_5
    const/16 v0, 0x2b

    .line 71
    .line 72
    if-ne v0, p1, :cond_6

    .line 73
    .line 74
    check-cast p2, Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p0, p2}, Lq8/Ed;->o0(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    return v1

    .line 80
    :cond_6
    const/16 v0, 0x156

    .line 81
    .line 82
    if-ne v0, p1, :cond_7

    .line 83
    .line 84
    check-cast p2, Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0, p2}, Lq8/Ed;->r0(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    return v1

    .line 90
    :cond_7
    const/16 v0, 0xd5

    .line 91
    .line 92
    if-ne v0, p1, :cond_8

    .line 93
    .line 94
    check-cast p2, Ljava/lang/Boolean;

    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    iput-boolean p1, p0, Lq8/Dd;->k0:Z

    .line 101
    .line 102
    monitor-enter p0

    .line 103
    :try_start_0
    iget-wide p1, p0, Lq8/Ed;->o0:J

    .line 104
    .line 105
    const-wide/16 v2, 0x100

    .line 106
    .line 107
    or-long/2addr p1, v2

    .line 108
    iput-wide p1, p0, Lq8/Ed;->o0:J

    .line 109
    .line 110
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 115
    .line 116
    .line 117
    return v1

    .line 118
    :catchall_0
    move-exception p1

    .line 119
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 120
    throw p1

    .line 121
    :cond_8
    const/16 v0, 0x5f

    .line 122
    .line 123
    if-ne v0, p1, :cond_9

    .line 124
    .line 125
    check-cast p2, Lcom/apple/android/music/player/e1;

    .line 126
    .line 127
    invoke-virtual {p0, p2}, Lq8/Ed;->p0(Lcom/apple/android/music/player/e1;)V

    .line 128
    .line 129
    .line 130
    return v1

    .line 131
    :cond_9
    const/4 p0, 0x0

    .line 132
    return p0
.end method

.method public final l()V
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Ed;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Dd;->m0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/Dd;->e0:Lz3/w;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Dd;->j0:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v10, v1, Lq8/Dd;->h0:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v8, v1, Lq8/Dd;->g0:Z

    .line 20
    .line 21
    iget-object v9, v1, Lq8/Dd;->i0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/Dd;->l0:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean v12, v1, Lq8/Dd;->k0:Z

    .line 26
    .line 27
    const-wide/16 v19, 0x403

    .line 28
    .line 29
    and-long v13, v2, v19

    .line 30
    .line 31
    cmp-long v13, v13, v4

    .line 32
    .line 33
    const-wide/16 v21, 0x402

    .line 34
    .line 35
    if-eqz v13, :cond_4

    .line 36
    .line 37
    if-eqz v6, :cond_0

    .line 38
    .line 39
    iget-object v6, v6, Lz3/w;->d:Lz3/y;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    const/4 v6, 0x0

    .line 43
    :goto_0
    if-eqz v6, :cond_1

    .line 44
    .line 45
    iget-object v13, v6, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const/4 v13, 0x0

    .line 49
    :goto_1
    and-long v15, v2, v21

    .line 50
    .line 51
    cmp-long v15, v15, v4

    .line 52
    .line 53
    move-wide/from16 v23, v4

    .line 54
    .line 55
    if-eqz v15, :cond_2

    .line 56
    .line 57
    iget-object v4, v1, Lq8/Dd;->Y:Landroid/widget/ImageView;

    .line 58
    .line 59
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    const v5, 0x7f14023a

    .line 64
    .line 65
    .line 66
    filled-new-array {v13}, [Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v14

    .line 70
    invoke-virtual {v4, v5, v14}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    const/4 v4, 0x0

    .line 76
    :goto_2
    if-eqz v15, :cond_3

    .line 77
    .line 78
    if-eqz v6, :cond_3

    .line 79
    .line 80
    iget-object v14, v6, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 81
    .line 82
    move-object v6, v4

    .line 83
    move-object v5, v13

    .line 84
    move-object v4, v14

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    move-object v6, v4

    .line 87
    move-object v5, v13

    .line 88
    const/4 v4, 0x0

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    move-wide/from16 v23, v4

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    const/4 v6, 0x0

    .line 95
    :goto_3
    const-wide/16 v25, 0x420

    .line 96
    .line 97
    and-long v13, v2, v25

    .line 98
    .line 99
    cmp-long v13, v13, v23

    .line 100
    .line 101
    const/4 v15, 0x0

    .line 102
    if-eqz v13, :cond_8

    .line 103
    .line 104
    if-eqz v13, :cond_6

    .line 105
    .line 106
    if-eqz v8, :cond_5

    .line 107
    .line 108
    const-wide/16 v16, 0x1000

    .line 109
    .line 110
    :goto_4
    or-long v2, v2, v16

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_5
    const-wide/16 v16, 0x800

    .line 114
    .line 115
    goto :goto_4

    .line 116
    :cond_6
    :goto_5
    if-eqz v8, :cond_7

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_7
    const/4 v8, 0x4

    .line 120
    goto :goto_7

    .line 121
    :cond_8
    :goto_6
    move v8, v15

    .line 122
    :goto_7
    const-wide/16 v16, 0x4c0

    .line 123
    .line 124
    and-long v27, v2, v16

    .line 125
    .line 126
    cmp-long v13, v27, v23

    .line 127
    .line 128
    const-wide/32 v27, 0x10000

    .line 129
    .line 130
    .line 131
    const/16 v18, 0x1

    .line 132
    .line 133
    const/16 v29, 0x8

    .line 134
    .line 135
    const-wide/16 v30, 0x440

    .line 136
    .line 137
    if-eqz v13, :cond_f

    .line 138
    .line 139
    if-nez v9, :cond_9

    .line 140
    .line 141
    move/from16 v32, v18

    .line 142
    .line 143
    goto :goto_8

    .line 144
    :cond_9
    move/from16 v32, v15

    .line 145
    .line 146
    :goto_8
    if-eqz v13, :cond_b

    .line 147
    .line 148
    if-eqz v32, :cond_a

    .line 149
    .line 150
    or-long v2, v2, v27

    .line 151
    .line 152
    goto :goto_9

    .line 153
    :cond_a
    const-wide/32 v33, 0x8000

    .line 154
    .line 155
    .line 156
    or-long v2, v2, v33

    .line 157
    .line 158
    :cond_b
    :goto_9
    and-long v33, v2, v30

    .line 159
    .line 160
    cmp-long v13, v33, v23

    .line 161
    .line 162
    if-eqz v13, :cond_d

    .line 163
    .line 164
    if-eqz v32, :cond_c

    .line 165
    .line 166
    const-wide/32 v33, 0x100000

    .line 167
    .line 168
    .line 169
    :goto_a
    or-long v2, v2, v33

    .line 170
    .line 171
    goto :goto_b

    .line 172
    :cond_c
    const-wide/32 v33, 0x80000

    .line 173
    .line 174
    .line 175
    goto :goto_a

    .line 176
    :cond_d
    :goto_b
    and-long v33, v2, v30

    .line 177
    .line 178
    cmp-long v13, v33, v23

    .line 179
    .line 180
    if-eqz v13, :cond_e

    .line 181
    .line 182
    if-eqz v32, :cond_e

    .line 183
    .line 184
    move/from16 v13, v29

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_e
    move v13, v15

    .line 188
    goto :goto_c

    .line 189
    :cond_f
    move v13, v15

    .line 190
    move/from16 v32, v13

    .line 191
    .line 192
    :goto_c
    const-wide/16 v33, 0x500

    .line 193
    .line 194
    and-long v35, v2, v33

    .line 195
    .line 196
    cmp-long v35, v35, v23

    .line 197
    .line 198
    if-eqz v35, :cond_13

    .line 199
    .line 200
    if-eqz v35, :cond_11

    .line 201
    .line 202
    if-eqz v12, :cond_10

    .line 203
    .line 204
    const-wide/16 v35, 0x4000

    .line 205
    .line 206
    :goto_d
    or-long v2, v2, v35

    .line 207
    .line 208
    goto :goto_e

    .line 209
    :cond_10
    const-wide/16 v35, 0x2000

    .line 210
    .line 211
    goto :goto_d

    .line 212
    :cond_11
    :goto_e
    if-eqz v12, :cond_12

    .line 213
    .line 214
    iget-object v12, v1, Lq8/Dd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 215
    .line 216
    const v14, 0x7f06003c

    .line 217
    .line 218
    .line 219
    :goto_f
    invoke-static {v12, v14}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 220
    .line 221
    .line 222
    move-result v12

    .line 223
    goto :goto_10

    .line 224
    :cond_12
    iget-object v12, v1, Lq8/Dd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 225
    .line 226
    const v14, 0x7f0603e9

    .line 227
    .line 228
    .line 229
    goto :goto_f

    .line 230
    :cond_13
    move v12, v15

    .line 231
    :goto_10
    and-long v27, v2, v27

    .line 232
    .line 233
    cmp-long v14, v27, v23

    .line 234
    .line 235
    if-eqz v14, :cond_17

    .line 236
    .line 237
    if-nez v11, :cond_14

    .line 238
    .line 239
    goto :goto_11

    .line 240
    :cond_14
    move/from16 v18, v15

    .line 241
    .line 242
    :goto_11
    if-eqz v14, :cond_16

    .line 243
    .line 244
    if-eqz v18, :cond_15

    .line 245
    .line 246
    const-wide/32 v27, 0x40000

    .line 247
    .line 248
    .line 249
    :goto_12
    or-long v2, v2, v27

    .line 250
    .line 251
    goto :goto_13

    .line 252
    :cond_15
    const-wide/32 v27, 0x20000

    .line 253
    .line 254
    .line 255
    goto :goto_12

    .line 256
    :cond_16
    :goto_13
    if-eqz v18, :cond_17

    .line 257
    .line 258
    move/from16 v14, v29

    .line 259
    .line 260
    goto :goto_14

    .line 261
    :cond_17
    move v14, v15

    .line 262
    :goto_14
    and-long v16, v2, v16

    .line 263
    .line 264
    cmp-long v27, v16, v23

    .line 265
    .line 266
    if-eqz v27, :cond_19

    .line 267
    .line 268
    if-eqz v32, :cond_18

    .line 269
    .line 270
    move v15, v14

    .line 271
    goto :goto_15

    .line 272
    :cond_18
    move/from16 v15, v29

    .line 273
    .line 274
    :cond_19
    :goto_15
    const-wide/16 v16, 0x404

    .line 275
    .line 276
    and-long v16, v2, v16

    .line 277
    .line 278
    cmp-long v14, v16, v23

    .line 279
    .line 280
    if-eqz v14, :cond_1a

    .line 281
    .line 282
    iget-object v14, v1, Lq8/Dd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 283
    .line 284
    invoke-virtual {v14, v7}, Lcom/apple/android/music/common/CustomImageView;->setBackgroundColor(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    :cond_1a
    const-wide/16 v16, 0x408

    .line 288
    .line 289
    and-long v16, v2, v16

    .line 290
    .line 291
    cmp-long v7, v16, v23

    .line 292
    .line 293
    if-eqz v7, :cond_1b

    .line 294
    .line 295
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 296
    .line 297
    check-cast v7, Lq8/w0;

    .line 298
    .line 299
    move-object v14, v9

    .line 300
    iget-object v9, v1, Lq8/Dd;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 301
    .line 302
    move/from16 v16, v15

    .line 303
    .line 304
    const/4 v15, 0x0

    .line 305
    move/from16 v17, v16

    .line 306
    .line 307
    const/16 v16, 0x0

    .line 308
    .line 309
    move-object/from16 v18, v11

    .line 310
    .line 311
    const/4 v11, 0x0

    .line 312
    move/from16 v28, v12

    .line 313
    .line 314
    const/4 v12, 0x0

    .line 315
    move/from16 v29, v13

    .line 316
    .line 317
    const/4 v13, 0x0

    .line 318
    move-object/from16 v32, v14

    .line 319
    .line 320
    const/4 v14, 0x0

    .line 321
    move/from16 v36, v17

    .line 322
    .line 323
    const/16 v17, 0x0

    .line 324
    .line 325
    move-object/from16 v37, v18

    .line 326
    .line 327
    const/16 v18, 0x0

    .line 328
    .line 329
    move/from16 v39, v28

    .line 330
    .line 331
    move/from16 v38, v29

    .line 332
    .line 333
    move/from16 v40, v36

    .line 334
    .line 335
    move-wide/from16 v28, v2

    .line 336
    .line 337
    move v3, v8

    .line 338
    const/4 v2, 0x4

    .line 339
    move-object v8, v7

    .line 340
    move-object/from16 v7, v37

    .line 341
    .line 342
    invoke-static/range {v8 .. v18}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 343
    .line 344
    .line 345
    goto :goto_16

    .line 346
    :cond_1b
    move-wide/from16 v28, v2

    .line 347
    .line 348
    move v3, v8

    .line 349
    move-object/from16 v32, v9

    .line 350
    .line 351
    move-object v7, v11

    .line 352
    move/from16 v39, v12

    .line 353
    .line 354
    move/from16 v38, v13

    .line 355
    .line 356
    move/from16 v40, v15

    .line 357
    .line 358
    const/4 v2, 0x4

    .line 359
    :goto_16
    and-long v8, v28, v21

    .line 360
    .line 361
    cmp-long v8, v8, v23

    .line 362
    .line 363
    if-eqz v8, :cond_1d

    .line 364
    .line 365
    sget v8, Landroidx/databinding/ViewDataBinding;->L:I

    .line 366
    .line 367
    if-lt v8, v2, :cond_1c

    .line 368
    .line 369
    iget-object v2, v1, Lq8/Dd;->Y:Landroid/widget/ImageView;

    .line 370
    .line 371
    invoke-virtual {v2, v6}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 372
    .line 373
    .line 374
    :cond_1c
    iget-object v2, v1, Lq8/Dd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 375
    .line 376
    invoke-static {v2, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 377
    .line 378
    .line 379
    iget-object v2, v1, Lq8/Dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 380
    .line 381
    invoke-static {v2, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 382
    .line 383
    .line 384
    :cond_1d
    and-long v8, v28, v25

    .line 385
    .line 386
    cmp-long v2, v8, v23

    .line 387
    .line 388
    if-eqz v2, :cond_1e

    .line 389
    .line 390
    iget-object v2, v1, Lq8/Dd;->Y:Landroid/widget/ImageView;

    .line 391
    .line 392
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 393
    .line 394
    .line 395
    :cond_1e
    const-wide/16 v2, 0x400

    .line 396
    .line 397
    and-long v2, v28, v2

    .line 398
    .line 399
    cmp-long v2, v2, v23

    .line 400
    .line 401
    if-eqz v2, :cond_1f

    .line 402
    .line 403
    iget-object v2, v1, Lq8/Dd;->Y:Landroid/widget/ImageView;

    .line 404
    .line 405
    iget-object v3, v1, Lq8/Ed;->n0:LU8/d;

    .line 406
    .line 407
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 408
    .line 409
    .line 410
    :cond_1f
    and-long v2, v28, v19

    .line 411
    .line 412
    cmp-long v2, v2, v23

    .line 413
    .line 414
    if-eqz v2, :cond_20

    .line 415
    .line 416
    iget-object v2, v1, Lq8/Dd;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 417
    .line 418
    invoke-static {v2, v0, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 419
    .line 420
    .line 421
    :cond_20
    and-long v2, v28, v30

    .line 422
    .line 423
    cmp-long v0, v2, v23

    .line 424
    .line 425
    if-eqz v0, :cond_21

    .line 426
    .line 427
    iget-object v0, v1, Lq8/Dd;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 428
    .line 429
    move/from16 v15, v38

    .line 430
    .line 431
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 432
    .line 433
    .line 434
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 435
    .line 436
    move-object v11, v0

    .line 437
    check-cast v11, Lq8/w0;

    .line 438
    .line 439
    iget-object v12, v1, Lq8/Dd;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 440
    .line 441
    sget-object v17, Lj7/a;->SQUARE_CENTER_CROP:Lj7/a;

    .line 442
    .line 443
    sget-object v18, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 444
    .line 445
    const/16 v16, 0x0

    .line 446
    .line 447
    const/16 v19, 0x0

    .line 448
    .line 449
    const/4 v14, 0x0

    .line 450
    const/4 v15, 0x0

    .line 451
    const/16 v20, 0x25

    .line 452
    .line 453
    const/16 v21, 0x0

    .line 454
    .line 455
    move-object/from16 v13, v32

    .line 456
    .line 457
    invoke-static/range {v11 .. v21}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 458
    .line 459
    .line 460
    :cond_21
    if-eqz v27, :cond_22

    .line 461
    .line 462
    iget-object v0, v1, Lq8/Dd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 463
    .line 464
    move/from16 v15, v40

    .line 465
    .line 466
    invoke-virtual {v0, v15}, Landroid/view/View;->setVisibility(I)V

    .line 467
    .line 468
    .line 469
    :cond_22
    const-wide/16 v2, 0x480

    .line 470
    .line 471
    and-long v2, v28, v2

    .line 472
    .line 473
    cmp-long v0, v2, v23

    .line 474
    .line 475
    if-eqz v0, :cond_23

    .line 476
    .line 477
    iget-object v0, v1, Lq8/Dd;->c0:Lcom/apple/android/music/common/views/Monogram;

    .line 478
    .line 479
    invoke-virtual {v0, v7}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    :cond_23
    and-long v2, v28, v33

    .line 483
    .line 484
    cmp-long v0, v2, v23

    .line 485
    .line 486
    if-eqz v0, :cond_24

    .line 487
    .line 488
    iget-object v0, v1, Lq8/Dd;->d0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 489
    .line 490
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 491
    .line 492
    move/from16 v15, v39

    .line 493
    .line 494
    invoke-direct {v1, v15}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 498
    .line 499
    .line 500
    :cond_24
    return-void

    .line 501
    :catchall_0
    move-exception v0

    .line 502
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 503
    throw v0
.end method

.method public final o0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Dd;->i0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x2b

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

.method public final p0(Lcom/apple/android/music/player/e1;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Dd;->f0:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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

.method public final q0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/Dd;->m0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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

.method public final r0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Dd;->l0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x156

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

.method public final s0(Lz3/w;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Dd;->e0:Lz3/w;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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
    iput-object p1, p0, Lq8/Dd;->j0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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
    iput-object p1, p0, Lq8/Dd;->h0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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
    iput-boolean p1, p0, Lq8/Dd;->g0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Ed;->o0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Ed;->o0:J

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
    iget-wide v0, p0, Lq8/Ed;->o0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Ed;->o0:J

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

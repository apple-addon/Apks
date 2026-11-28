.class public final Lq8/f;
.super Lq8/e;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:LU8/b;

.field public final p0:LU8/b;

.field public q0:J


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
    sput-object v0, Lq8/f;->r0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0142

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x6

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0afe

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x7

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a015f

    .line 23
    .line 24
    .line 25
    const/16 v2, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0a0a43

    .line 31
    .line 32
    .line 33
    const/16 v2, 0x9

    .line 34
    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 36
    .line 37
    .line 38
    const v1, 0x7f0a0354

    .line 39
    .line 40
    .line 41
    const/16 v2, 0xa

    .line 42
    .line 43
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 44
    .line 45
    .line 46
    const v1, 0x7f0a015d

    .line 47
    .line 48
    .line 49
    const/16 v2, 0xb

    .line 50
    .line 51
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 52
    .line 53
    .line 54
    const v1, 0x7f0a030c

    .line 55
    .line 56
    .line 57
    const/16 v2, 0xc

    .line 58
    .line 59
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/f;->r0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    const/4 v10, 0x0

    .line 6
    invoke-static {p1, p2, v1, v10, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x4

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v3, v1

    .line 14
    check-cast v3, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v4, v1

    .line 20
    check-cast v4, Lcom/google/android/material/card/MaterialCardView;

    .line 21
    .line 22
    const/4 v1, 0x5

    .line 23
    aget-object v1, v0, v1

    .line 24
    .line 25
    move-object v5, v1

    .line 26
    check-cast v5, Landroid/widget/ImageView;

    .line 27
    .line 28
    const/4 v1, 0x6

    .line 29
    aget-object v1, v0, v1

    .line 30
    .line 31
    check-cast v1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 32
    .line 33
    const/4 v1, 0x3

    .line 34
    aget-object v1, v0, v1

    .line 35
    .line 36
    move-object v6, v1

    .line 37
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 38
    .line 39
    const/4 v11, 0x1

    .line 40
    aget-object v1, v0, v11

    .line 41
    .line 42
    move-object v7, v1

    .line 43
    check-cast v7, Landroid/widget/ImageView;

    .line 44
    .line 45
    const/4 v12, 0x2

    .line 46
    aget-object v1, v0, v12

    .line 47
    .line 48
    move-object v8, v1

    .line 49
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    const/16 v1, 0xb

    .line 52
    .line 53
    aget-object v1, v0, v1

    .line 54
    .line 55
    check-cast v1, Landroidx/constraintlayout/widget/Barrier;

    .line 56
    .line 57
    const/16 v1, 0x8

    .line 58
    .line 59
    aget-object v1, v0, v1

    .line 60
    .line 61
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 62
    .line 63
    const/16 v1, 0xc

    .line 64
    .line 65
    aget-object v1, v0, v1

    .line 66
    .line 67
    move-object v9, v1

    .line 68
    check-cast v9, Landroid/view/View;

    .line 69
    .line 70
    const/16 v1, 0xa

    .line 71
    .line 72
    aget-object v1, v0, v1

    .line 73
    .line 74
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 75
    .line 76
    const/16 v1, 0x9

    .line 77
    .line 78
    aget-object v1, v0, v1

    .line 79
    .line 80
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 81
    .line 82
    const/4 v1, 0x7

    .line 83
    aget-object v0, v0, v1

    .line 84
    .line 85
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 86
    .line 87
    move-object v0, p0

    .line 88
    move-object v1, p1

    .line 89
    move-object v2, p2

    .line 90
    invoke-direct/range {v0 .. v9}, Lq8/e;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;)V

    .line 91
    .line 92
    .line 93
    const-wide/16 v3, -0x1

    .line 94
    .line 95
    iput-wide v3, p0, Lq8/f;->q0:J

    .line 96
    .line 97
    iget-object p1, p0, Lq8/e;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 98
    .line 99
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iget-object p1, p0, Lq8/e;->Y:Lcom/google/android/material/card/MaterialCardView;

    .line 103
    .line 104
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p0, Lq8/e;->Z:Landroid/widget/ImageView;

    .line 108
    .line 109
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lq8/e;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    iget-object p1, p0, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 118
    .line 119
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    iget-object p1, p0, Lq8/e;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 123
    .line 124
    invoke-virtual {p1, v10}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    const p1, 0x7f0a02dc

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    new-instance p1, LU8/b;

    .line 134
    .line 135
    invoke-direct {p1, p0, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 136
    .line 137
    .line 138
    iput-object p1, p0, Lq8/f;->o0:LU8/b;

    .line 139
    .line 140
    new-instance p1, LU8/b;

    .line 141
    .line 142
    invoke-direct {p1, p0, v11}, LU8/b;-><init>(LU8/b$a;I)V

    .line 143
    .line 144
    .line 145
    iput-object p1, p0, Lq8/f;->p0:LU8/b;

    .line 146
    .line 147
    invoke-virtual {p0}, Lq8/f;->x()V

    .line 148
    .line 149
    .line 150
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
    iget-object p0, p0, Lq8/e;->n0:Landroid/view/View$OnClickListener;

    .line 9
    .line 10
    if-eqz p0, :cond_2

    .line 11
    .line 12
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_1
    iget-object p0, p0, Lq8/e;->m0:Landroid/view/View$OnClickListener;

    .line 17
    .line 18
    if-eqz p0, :cond_2

    .line 19
    .line 20
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    :cond_2
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0xbb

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
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/f;->s0(F)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/16 v0, 0x6c

    .line 17
    .line 18
    if-ne v0, p1, :cond_1

    .line 19
    .line 20
    check-cast p2, Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {p0, p2}, Lq8/f;->setDescription(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0xc1

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/Float;

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    invoke-virtual {p0, p1}, Lq8/f;->v0(F)V

    .line 37
    .line 38
    .line 39
    return v1

    .line 40
    :cond_2
    const/16 v0, 0xbd

    .line 41
    .line 42
    if-ne v0, p1, :cond_3

    .line 43
    .line 44
    check-cast p2, Ljava/lang/Integer;

    .line 45
    .line 46
    invoke-virtual {p0, p2}, Lq8/f;->u0(Ljava/lang/Integer;)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/16 v0, 0xb4

    .line 51
    .line 52
    if-ne v0, p1, :cond_4

    .line 53
    .line 54
    check-cast p2, Ljava/lang/Float;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p0, p1}, Lq8/f;->r0(F)V

    .line 61
    .line 62
    .line 63
    return v1

    .line 64
    :cond_4
    const/16 v0, 0x70

    .line 65
    .line 66
    if-ne v0, p1, :cond_5

    .line 67
    .line 68
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 69
    .line 70
    invoke-virtual {p0, p2}, Lq8/f;->q0(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :cond_5
    const/16 v0, 0xc

    .line 75
    .line 76
    if-ne v0, p1, :cond_6

    .line 77
    .line 78
    check-cast p2, Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {p0, p2}, Lq8/f;->p0(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    return v1

    .line 84
    :cond_6
    const/16 v0, 0x1b9

    .line 85
    .line 86
    if-ne v0, p1, :cond_7

    .line 87
    .line 88
    check-cast p2, Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {p0, p2}, Lq8/f;->setTitle(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    return v1

    .line 94
    :cond_7
    const/16 v0, 0x8

    .line 95
    .line 96
    if-ne v0, p1, :cond_8

    .line 97
    .line 98
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 99
    .line 100
    invoke-virtual {p0, p2}, Lq8/f;->o0(Landroid/view/View$OnClickListener;)V

    .line 101
    .line 102
    .line 103
    return v1

    .line 104
    :cond_8
    const/16 v0, 0xbc

    .line 105
    .line 106
    if-ne v0, p1, :cond_9

    .line 107
    .line 108
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 109
    .line 110
    invoke-virtual {p0, p2}, Lq8/f;->t0(Landroid/graphics/drawable/Drawable;)V

    .line 111
    .line 112
    .line 113
    return v1

    .line 114
    :cond_9
    const/4 p0, 0x0

    .line 115
    return p0
.end method

.method public final l()V
    .locals 29

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/f;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/e;->g0:F

    .line 12
    .line 13
    iget-object v6, v1, Lq8/e;->k0:Ljava/lang/String;

    .line 14
    .line 15
    iget v7, v1, Lq8/e;->f0:F

    .line 16
    .line 17
    iget-object v8, v1, Lq8/e;->i0:Ljava/lang/Integer;

    .line 18
    .line 19
    iget v9, v1, Lq8/e;->e0:F

    .line 20
    .line 21
    iget-object v10, v1, Lq8/e;->l0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/e;->j0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v1, Lq8/e;->h0:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    const-wide/16 v13, 0x402

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    const/16 v16, 0x1

    .line 34
    .line 35
    const/16 v17, 0x0

    .line 36
    .line 37
    if-eqz v15, :cond_3

    .line 38
    .line 39
    if-nez v6, :cond_0

    .line 40
    .line 41
    move/from16 v18, v16

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    move/from16 v18, v17

    .line 45
    .line 46
    :goto_0
    if-eqz v15, :cond_2

    .line 47
    .line 48
    if-eqz v18, :cond_1

    .line 49
    .line 50
    const-wide/32 v19, 0x10000

    .line 51
    .line 52
    .line 53
    :goto_1
    or-long v2, v2, v19

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_1
    const-wide/32 v19, 0x8000

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_2
    :goto_2
    if-eqz v18, :cond_3

    .line 61
    .line 62
    const/16 v15, 0x8

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_3
    move/from16 v15, v17

    .line 66
    .line 67
    :goto_3
    const-wide/16 v18, 0x408

    .line 68
    .line 69
    and-long v20, v2, v18

    .line 70
    .line 71
    cmp-long v20, v20, v4

    .line 72
    .line 73
    if-eqz v20, :cond_b

    .line 74
    .line 75
    if-nez v8, :cond_4

    .line 76
    .line 77
    move/from16 v21, v16

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    move/from16 v21, v17

    .line 81
    .line 82
    :goto_4
    if-eqz v8, :cond_5

    .line 83
    .line 84
    goto :goto_5

    .line 85
    :cond_5
    move/from16 v16, v17

    .line 86
    .line 87
    :goto_5
    if-eqz v20, :cond_7

    .line 88
    .line 89
    if-eqz v21, :cond_6

    .line 90
    .line 91
    const-wide/16 v22, 0x1000

    .line 92
    .line 93
    :goto_6
    or-long v2, v2, v22

    .line 94
    .line 95
    goto :goto_7

    .line 96
    :cond_6
    const-wide/16 v22, 0x800

    .line 97
    .line 98
    goto :goto_6

    .line 99
    :cond_7
    :goto_7
    and-long v22, v2, v18

    .line 100
    .line 101
    cmp-long v20, v22, v4

    .line 102
    .line 103
    if-eqz v20, :cond_9

    .line 104
    .line 105
    if-eqz v16, :cond_8

    .line 106
    .line 107
    const-wide/16 v22, 0x4000

    .line 108
    .line 109
    :goto_8
    or-long v2, v2, v22

    .line 110
    .line 111
    goto :goto_9

    .line 112
    :cond_8
    const-wide/16 v22, 0x2000

    .line 113
    .line 114
    goto :goto_8

    .line 115
    :cond_9
    :goto_9
    if-eqz v16, :cond_a

    .line 116
    .line 117
    sget-object v16, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 118
    .line 119
    goto :goto_a

    .line 120
    :cond_a
    sget-object v16, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 121
    .line 122
    :goto_a
    move-wide/from16 v27, v4

    .line 123
    .line 124
    move/from16 v5, v21

    .line 125
    .line 126
    move-wide/from16 v20, v27

    .line 127
    .line 128
    :goto_b
    move-object/from16 v4, v16

    .line 129
    .line 130
    goto :goto_c

    .line 131
    :cond_b
    const/16 v16, 0x0

    .line 132
    .line 133
    move-wide/from16 v20, v4

    .line 134
    .line 135
    move/from16 v5, v17

    .line 136
    .line 137
    goto :goto_b

    .line 138
    :goto_c
    const-wide/16 v22, 0x410

    .line 139
    .line 140
    and-long v22, v2, v22

    .line 141
    .line 142
    cmp-long v16, v22, v20

    .line 143
    .line 144
    const-wide/16 v22, 0x440

    .line 145
    .line 146
    and-long v22, v2, v22

    .line 147
    .line 148
    cmp-long v22, v22, v20

    .line 149
    .line 150
    const-wide/16 v23, 0x480

    .line 151
    .line 152
    and-long v23, v2, v23

    .line 153
    .line 154
    cmp-long v23, v23, v20

    .line 155
    .line 156
    const-wide/16 v24, 0x600

    .line 157
    .line 158
    and-long v24, v2, v24

    .line 159
    .line 160
    cmp-long v24, v24, v20

    .line 161
    .line 162
    and-long v18, v2, v18

    .line 163
    .line 164
    cmp-long v18, v18, v20

    .line 165
    .line 166
    if-eqz v18, :cond_d

    .line 167
    .line 168
    if-eqz v5, :cond_c

    .line 169
    .line 170
    goto :goto_d

    .line 171
    :cond_c
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v17

    .line 175
    :cond_d
    :goto_d
    if-eqz v22, :cond_e

    .line 176
    .line 177
    iget-object v5, v1, Lq8/e;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 178
    .line 179
    invoke-static {v5, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 180
    .line 181
    .line 182
    :cond_e
    const-wide/16 v25, 0x400

    .line 183
    .line 184
    and-long v25, v2, v25

    .line 185
    .line 186
    cmp-long v5, v25, v20

    .line 187
    .line 188
    if-eqz v5, :cond_f

    .line 189
    .line 190
    iget-object v5, v1, Lq8/e;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 191
    .line 192
    iget-object v8, v1, Lq8/f;->p0:LU8/b;

    .line 193
    .line 194
    invoke-virtual {v5, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 195
    .line 196
    .line 197
    iget-object v5, v1, Lq8/e;->Z:Landroid/widget/ImageView;

    .line 198
    .line 199
    iget-object v8, v1, Lq8/f;->o0:LU8/b;

    .line 200
    .line 201
    invoke-virtual {v5, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    :cond_f
    if-eqz v16, :cond_10

    .line 205
    .line 206
    iget-object v5, v1, Lq8/e;->Y:Lcom/google/android/material/card/MaterialCardView;

    .line 207
    .line 208
    invoke-static {v5, v9}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 209
    .line 210
    .line 211
    iget-object v5, v1, Lq8/e;->Y:Lcom/google/android/material/card/MaterialCardView;

    .line 212
    .line 213
    invoke-static {v5, v9}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 214
    .line 215
    .line 216
    :cond_10
    and-long v8, v2, v13

    .line 217
    .line 218
    cmp-long v5, v8, v20

    .line 219
    .line 220
    if-eqz v5, :cond_11

    .line 221
    .line 222
    iget-object v5, v1, Lq8/e;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 223
    .line 224
    invoke-virtual {v5, v15}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    iget-object v5, v1, Lq8/e;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 228
    .line 229
    invoke-static {v5, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 230
    .line 231
    .line 232
    :cond_11
    const-wide/16 v5, 0x404

    .line 233
    .line 234
    and-long/2addr v5, v2

    .line 235
    cmp-long v5, v5, v20

    .line 236
    .line 237
    if-eqz v5, :cond_13

    .line 238
    .line 239
    iget-object v5, v1, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 240
    .line 241
    sget-object v6, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 242
    .line 243
    const/4 v6, 0x0

    .line 244
    cmpl-float v6, v7, v6

    .line 245
    .line 246
    if-lez v6, :cond_13

    .line 247
    .line 248
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 249
    .line 250
    .line 251
    move-result-object v6

    .line 252
    if-eqz v6, :cond_12

    .line 253
    .line 254
    float-to-int v7, v7

    .line 255
    iput v7, v6, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 256
    .line 257
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 258
    .line 259
    invoke-virtual {v5, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 260
    .line 261
    .line 262
    goto :goto_e

    .line 263
    :cond_12
    new-instance v0, Ljava/lang/NullPointerException;

    .line 264
    .line 265
    const-string v1, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"

    .line 266
    .line 267
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    throw v0

    .line 271
    :cond_13
    :goto_e
    const-wide/16 v5, 0x401

    .line 272
    .line 273
    and-long/2addr v2, v5

    .line 274
    cmp-long v2, v2, v20

    .line 275
    .line 276
    if-eqz v2, :cond_14

    .line 277
    .line 278
    iget-object v2, v1, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 279
    .line 280
    invoke-static {v2, v0}, Lq8/G0;->v(Landroid/view/View;F)V

    .line 281
    .line 282
    .line 283
    :cond_14
    if-eqz v24, :cond_15

    .line 284
    .line 285
    iget-object v0, v1, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 286
    .line 287
    invoke-virtual {v0, v12}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 288
    .line 289
    .line 290
    :cond_15
    if-eqz v18, :cond_17

    .line 291
    .line 292
    sget v0, Landroidx/databinding/ViewDataBinding;->L:I

    .line 293
    .line 294
    const/16 v2, 0x15

    .line 295
    .line 296
    if-lt v0, v2, :cond_16

    .line 297
    .line 298
    iget-object v0, v1, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 299
    .line 300
    invoke-static/range {v17 .. v17}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 305
    .line 306
    .line 307
    :cond_16
    iget-object v0, v1, Lq8/e;->b0:Landroid/widget/ImageView;

    .line 308
    .line 309
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 310
    .line 311
    .line 312
    :cond_17
    if-eqz v23, :cond_18

    .line 313
    .line 314
    iget-object v0, v1, Lq8/e;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 315
    .line 316
    invoke-static {v0, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 317
    .line 318
    .line 319
    :cond_18
    return-void

    .line 320
    :catchall_0
    move-exception v0

    .line 321
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 322
    throw v0
.end method

.method public final o0(Landroid/view/View$OnClickListener;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->m0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x8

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

.method public final p0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->l0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc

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

.method public final q0(Landroid/view/View$OnClickListener;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->n0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x70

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

.method public final r0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/e;->e0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb4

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

.method public final s0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/e;->g0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbb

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

.method public final setDescription(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->k0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6c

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
    iput-object p1, p0, Lq8/e;->j0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1b9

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

.method public final t0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->h0:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbc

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

.method public final u0(Ljava/lang/Integer;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/e;->i0:Ljava/lang/Integer;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xbd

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
    iget-wide v0, p0, Lq8/f;->q0:J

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

.method public final v0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/e;->f0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/f;->q0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/f;->q0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc1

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/f;->q0:J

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

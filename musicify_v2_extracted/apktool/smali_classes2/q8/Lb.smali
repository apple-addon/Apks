.class public final Lq8/Lb;
.super Lq8/Kb;
.source "MusicApp"


# static fields
.field public static final f0:Landroid/util/SparseIntArray;


# instance fields
.field public e0:J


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
    sput-object v0, Lq8/Lb;->f0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0142

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0afe

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a015f

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    const v1, 0x7f0a0a43

    .line 30
    .line 31
    .line 32
    const/4 v2, 0x6

    .line 33
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 34
    .line 35
    .line 36
    const v1, 0x7f0a0354

    .line 37
    .line 38
    .line 39
    const/4 v2, 0x7

    .line 40
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 41
    .line 42
    .line 43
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

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0x157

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
    invoke-virtual {p0, p2}, Lq8/Lb;->r0(Ljava/lang/Float;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xb4

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0, p1}, Lq8/Lb;->o0(F)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x123

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/Lb;->q0(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0xc5

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lq8/Lb;->p0(I)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
    return p0
.end method

.method public final l()V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Lb;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Lb;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Kb;->c0:Ljava/lang/Float;

    .line 12
    .line 13
    iget v6, v1, Lq8/Kb;->a0:F

    .line 14
    .line 15
    iget-object v7, v1, Lq8/Kb;->b0:Ljava/lang/String;

    .line 16
    .line 17
    iget v8, v1, Lq8/Kb;->d0:I

    .line 18
    .line 19
    const-wide/16 v9, 0x11

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    const/4 v12, 0x0

    .line 26
    if-eqz v11, :cond_5

    .line 27
    .line 28
    const/4 v13, 0x1

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v14, v13

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v14, v12

    .line 34
    :goto_0
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v11, :cond_2

    .line 39
    .line 40
    if-eqz v14, :cond_1

    .line 41
    .line 42
    const-wide/16 v15, 0x40

    .line 43
    .line 44
    :goto_1
    or-long/2addr v2, v15

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    const-wide/16 v15, 0x20

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_2
    if-eqz v14, :cond_3

    .line 50
    .line 51
    move v11, v12

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    const/16 v11, 0x8

    .line 54
    .line 55
    :goto_3
    const/4 v14, 0x0

    .line 56
    cmpg-float v14, v0, v14

    .line 57
    .line 58
    if-gtz v14, :cond_4

    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_4
    move v13, v12

    .line 62
    :goto_4
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    goto :goto_5

    .line 67
    :cond_5
    move v0, v12

    .line 68
    move v11, v0

    .line 69
    move v13, v11

    .line 70
    :goto_5
    const-wide/16 v14, 0x12

    .line 71
    .line 72
    and-long/2addr v14, v2

    .line 73
    cmp-long v14, v14, v4

    .line 74
    .line 75
    const-wide/16 v15, 0x14

    .line 76
    .line 77
    and-long/2addr v15, v2

    .line 78
    cmp-long v15, v15, v4

    .line 79
    .line 80
    const-wide/16 v16, 0x18

    .line 81
    .line 82
    and-long v16, v2, v16

    .line 83
    .line 84
    cmp-long v16, v16, v4

    .line 85
    .line 86
    if-eqz v16, :cond_6

    .line 87
    .line 88
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 89
    .line 90
    invoke-virtual {v12}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    invoke-virtual {v12, v8}, Landroid/content/Context;->getColor(I)I

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    :cond_6
    if-eqz v14, :cond_7

    .line 99
    .line 100
    iget-object v8, v1, Lq8/Kb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 101
    .line 102
    invoke-static {v8, v6}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 103
    .line 104
    .line 105
    iget-object v8, v1, Lq8/Kb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 106
    .line 107
    invoke-static {v8, v6}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 108
    .line 109
    .line 110
    :cond_7
    if-eqz v15, :cond_8

    .line 111
    .line 112
    iget-object v6, v1, Lq8/Kb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-static {v6, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 115
    .line 116
    .line 117
    :cond_8
    and-long/2addr v2, v9

    .line 118
    cmp-long v2, v2, v4

    .line 119
    .line 120
    if-eqz v2, :cond_9

    .line 121
    .line 122
    iget-object v2, v1, Lq8/Kb;->Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 123
    .line 124
    invoke-virtual {v2, v13}, Lvf/b;->setIndeterminate(Z)V

    .line 125
    .line 126
    .line 127
    iget-object v2, v1, Lq8/Kb;->Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 128
    .line 129
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 130
    .line 131
    .line 132
    iget-object v2, v1, Lq8/Kb;->Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 133
    .line 134
    invoke-static {v2, v0}, Lq8/Q0;->a(Landroid/view/View;I)V

    .line 135
    .line 136
    .line 137
    :cond_9
    if-eqz v16, :cond_a

    .line 138
    .line 139
    iget-object v0, v1, Lq8/Kb;->Z:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 140
    .line 141
    const-string v1, "view"

    .line 142
    .line 143
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    filled-new-array {v12}, [I

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-virtual {v0, v1}, Lcom/google/android/material/progressindicator/LinearProgressIndicator;->setIndicatorColor([I)V

    .line 151
    .line 152
    .line 153
    :cond_a
    return-void

    .line 154
    :catchall_0
    move-exception v0

    .line 155
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    throw v0
.end method

.method public final o0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/Kb;->a0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Lb;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Lb;->e0:J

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

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/Kb;->d0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Lb;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Lb;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc5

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

.method public final q0(Ljava/lang/String;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Kb;->b0:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Lb;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Lb;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x123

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

.method public final r0(Ljava/lang/Float;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/Kb;->c0:Ljava/lang/Float;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Lb;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Lb;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x157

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
    iget-wide v0, p0, Lq8/Lb;->e0:J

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
    iput-wide v0, p0, Lq8/Lb;->e0:J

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

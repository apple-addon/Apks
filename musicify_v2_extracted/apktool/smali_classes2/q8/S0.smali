.class public final Lq8/S0;
.super Lq8/R0;
.source "MusicApp"


# instance fields
.field public f0:J


# virtual methods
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
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xb6

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput p1, p0, Lq8/R0;->Z:F

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/S0;->f0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/S0;->f0:J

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
    const/16 v1, 0x14e

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    invoke-virtual {p0, p1}, Lq8/S0;->q0(F)V

    .line 44
    .line 45
    .line 46
    return v0

    .line 47
    :cond_1
    const/16 v1, 0x14d

    .line 48
    .line 49
    if-ne v1, p1, :cond_2

    .line 50
    .line 51
    check-cast p2, Ljava/lang/Float;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-virtual {p0, p1}, Lq8/S0;->p0(F)V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :cond_2
    const/16 v1, 0xf6

    .line 62
    .line 63
    if-ne v1, p1, :cond_3

    .line 64
    .line 65
    check-cast p2, Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    iput-boolean p1, p0, Lq8/R0;->d0:Z

    .line 72
    .line 73
    monitor-enter p0

    .line 74
    :try_start_2
    iget-wide p1, p0, Lq8/S0;->f0:J

    .line 75
    .line 76
    const-wide/16 v2, 0x8

    .line 77
    .line 78
    or-long/2addr p1, v2

    .line 79
    iput-wide p1, p0, Lq8/S0;->f0:J

    .line 80
    .line 81
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 82
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 86
    .line 87
    .line 88
    return v0

    .line 89
    :catchall_1
    move-exception p1

    .line 90
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 91
    throw p1

    .line 92
    :cond_3
    const/16 v1, 0x1ca

    .line 93
    .line 94
    if-ne v1, p1, :cond_4

    .line 95
    .line 96
    check-cast p2, Ljava/lang/Boolean;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0, p1}, Lq8/S0;->r0(Z)V

    .line 103
    .line 104
    .line 105
    return v0

    .line 106
    :cond_4
    const/16 v1, 0x61

    .line 107
    .line 108
    if-ne v1, p1, :cond_5

    .line 109
    .line 110
    check-cast p2, Ljava/lang/Float;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-virtual {p0, p1}, Lq8/S0;->o0(F)V

    .line 117
    .line 118
    .line 119
    return v0

    .line 120
    :cond_5
    const/4 p0, 0x0

    .line 121
    return p0
.end method

.method public final l()V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/S0;->f0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/S0;->f0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget v0, v1, Lq8/R0;->Z:F

    .line 12
    .line 13
    iget v6, v1, Lq8/R0;->b0:F

    .line 14
    .line 15
    iget v7, v1, Lq8/R0;->c0:F

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/R0;->d0:Z

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/R0;->e0:Z

    .line 20
    .line 21
    iget v10, v1, Lq8/R0;->a0:F

    .line 22
    .line 23
    const-wide/16 v11, 0x5e

    .line 24
    .line 25
    and-long v13, v2, v11

    .line 26
    .line 27
    cmp-long v13, v13, v4

    .line 28
    .line 29
    const/4 v14, 0x0

    .line 30
    const-wide/16 v15, 0x48

    .line 31
    .line 32
    if-eqz v13, :cond_4

    .line 33
    .line 34
    and-long v17, v2, v15

    .line 35
    .line 36
    cmp-long v13, v17, v4

    .line 37
    .line 38
    if-eqz v13, :cond_1

    .line 39
    .line 40
    if-eqz v8, :cond_0

    .line 41
    .line 42
    const-wide/16 v17, 0x500

    .line 43
    .line 44
    :goto_0
    or-long v2, v2, v17

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_0
    const-wide/16 v17, 0x280

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_1
    :goto_1
    and-long v17, v2, v15

    .line 51
    .line 52
    cmp-long v13, v17, v4

    .line 53
    .line 54
    if-eqz v13, :cond_4

    .line 55
    .line 56
    const v13, 0x7f0705e8

    .line 57
    .line 58
    .line 59
    const v14, 0x7f0705f6

    .line 60
    .line 61
    .line 62
    move-wide/from16 v17, v4

    .line 63
    .line 64
    iget-object v4, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 65
    .line 66
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v8, :cond_2

    .line 71
    .line 72
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    invoke-virtual {v4, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    iget-object v5, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 82
    .line 83
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v5

    .line 87
    invoke-virtual {v5, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    add-float/2addr v5, v4

    .line 92
    move v4, v5

    .line 93
    :goto_2
    iget-object v5, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 94
    .line 95
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 96
    .line 97
    .line 98
    move-result-object v5

    .line 99
    if-eqz v8, :cond_3

    .line 100
    .line 101
    invoke-virtual {v5, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    iget-object v13, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 106
    .line 107
    invoke-virtual {v13}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 108
    .line 109
    .line 110
    move-result-object v13

    .line 111
    invoke-virtual {v13, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    add-float/2addr v13, v5

    .line 116
    move v14, v13

    .line 117
    goto :goto_3

    .line 118
    :cond_3
    invoke-virtual {v5, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 119
    .line 120
    .line 121
    move-result v5

    .line 122
    move v14, v5

    .line 123
    goto :goto_3

    .line 124
    :cond_4
    move-wide/from16 v17, v4

    .line 125
    .line 126
    move v4, v14

    .line 127
    :goto_3
    const-wide/16 v19, 0x60

    .line 128
    .line 129
    and-long v19, v2, v19

    .line 130
    .line 131
    cmp-long v5, v19, v17

    .line 132
    .line 133
    if-eqz v5, :cond_5

    .line 134
    .line 135
    iget-object v5, v1, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 136
    .line 137
    invoke-virtual {v5, v10}, Lcom/google/android/material/card/MaterialCardView;->setRadius(F)V

    .line 138
    .line 139
    .line 140
    :cond_5
    and-long v10, v2, v11

    .line 141
    .line 142
    cmp-long v5, v10, v17

    .line 143
    .line 144
    if-eqz v5, :cond_6

    .line 145
    .line 146
    iget-object v5, v1, Lq8/R0;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 147
    .line 148
    invoke-static {v5, v6, v7, v8, v9}, Lq8/Q0;->b(Landroid/view/View;FFZZ)V

    .line 149
    .line 150
    .line 151
    :cond_6
    const-wide/16 v5, 0x41

    .line 152
    .line 153
    and-long/2addr v5, v2

    .line 154
    cmp-long v5, v5, v17

    .line 155
    .line 156
    if-eqz v5, :cond_7

    .line 157
    .line 158
    iget-object v5, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 159
    .line 160
    invoke-static {v5, v0}, LI2/f;->e(Landroid/view/View;F)V

    .line 161
    .line 162
    .line 163
    iget-object v5, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 164
    .line 165
    invoke-static {v5, v0}, LI2/f;->d(Landroid/view/View;F)V

    .line 166
    .line 167
    .line 168
    :cond_7
    and-long/2addr v2, v15

    .line 169
    cmp-long v0, v2, v17

    .line 170
    .line 171
    if-eqz v0, :cond_8

    .line 172
    .line 173
    iget-object v0, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 174
    .line 175
    invoke-static {v0, v14}, LI2/f;->f(Landroid/view/View;F)V

    .line 176
    .line 177
    .line 178
    iget-object v0, v1, Lq8/R0;->Y:Landroid/widget/FrameLayout;

    .line 179
    .line 180
    invoke-static {v0, v4}, LI2/f;->c(Landroid/view/View;F)V

    .line 181
    .line 182
    .line 183
    :cond_8
    return-void

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 186
    throw v0
.end method

.method public final o0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R0;->a0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S0;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S0;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x61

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

.method public final p0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R0;->c0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S0;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S0;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x14d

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

.method public final q0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R0;->b0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S0;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S0;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x14e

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

.method public final r0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/R0;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S0;->f0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S0;->f0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x1ca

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
    iget-wide v0, p0, Lq8/S0;->f0:J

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
    iput-wide v0, p0, Lq8/S0;->f0:J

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

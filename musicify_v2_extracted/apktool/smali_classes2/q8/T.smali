.class public final Lq8/T;
.super Lq8/S;
.source "MusicApp"


# static fields
.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public p0:J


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
    sput-object v0, Lq8/T;->q0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0826

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x3

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0afc

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a02ff

    .line 23
    .line 24
    .line 25
    const/4 v2, 0x5

    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 27
    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_5

    .line 3
    .line 4
    if-eq p1, v0, :cond_4

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_3

    .line 8
    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_2

    .line 11
    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x5

    .line 16
    if-eq p1, v1, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    check-cast p3, Landroidx/lifecycle/H;

    .line 20
    .line 21
    if-nez p2, :cond_6

    .line 22
    .line 23
    monitor-enter p0

    .line 24
    :try_start_0
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 25
    .line 26
    const-wide/16 v1, 0x20

    .line 27
    .line 28
    or-long/2addr p1, v1

    .line 29
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 30
    .line 31
    monitor-exit p0

    .line 32
    return v0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    throw p1

    .line 36
    :cond_1
    check-cast p3, Landroidx/lifecycle/H;

    .line 37
    .line 38
    if-nez p2, :cond_6

    .line 39
    .line 40
    monitor-enter p0

    .line 41
    :try_start_1
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 42
    .line 43
    const-wide/16 v1, 0x10

    .line 44
    .line 45
    or-long/2addr p1, v1

    .line 46
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 47
    .line 48
    monitor-exit p0

    .line 49
    return v0

    .line 50
    :catchall_1
    move-exception p1

    .line 51
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    throw p1

    .line 53
    :cond_2
    check-cast p3, Landroidx/lifecycle/H;

    .line 54
    .line 55
    if-nez p2, :cond_6

    .line 56
    .line 57
    monitor-enter p0

    .line 58
    :try_start_2
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 59
    .line 60
    const-wide/16 v1, 0x8

    .line 61
    .line 62
    or-long/2addr p1, v1

    .line 63
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 64
    .line 65
    monitor-exit p0

    .line 66
    return v0

    .line 67
    :catchall_2
    move-exception p1

    .line 68
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 69
    throw p1

    .line 70
    :cond_3
    check-cast p3, Landroidx/lifecycle/H;

    .line 71
    .line 72
    if-nez p2, :cond_6

    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_3
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 76
    .line 77
    const-wide/16 v1, 0x4

    .line 78
    .line 79
    or-long/2addr p1, v1

    .line 80
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 81
    .line 82
    monitor-exit p0

    .line 83
    return v0

    .line 84
    :catchall_3
    move-exception p1

    .line 85
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 86
    throw p1

    .line 87
    :cond_4
    check-cast p3, Landroidx/lifecycle/H;

    .line 88
    .line 89
    if-nez p2, :cond_6

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_4
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 93
    .line 94
    const-wide/16 v1, 0x2

    .line 95
    .line 96
    or-long/2addr p1, v1

    .line 97
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 98
    .line 99
    monitor-exit p0

    .line 100
    return v0

    .line 101
    :catchall_4
    move-exception p1

    .line 102
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 103
    throw p1

    .line 104
    :cond_5
    check-cast p3, Landroidx/lifecycle/H;

    .line 105
    .line 106
    if-nez p2, :cond_6

    .line 107
    .line 108
    monitor-enter p0

    .line 109
    :try_start_5
    iget-wide p1, p0, Lq8/T;->p0:J

    .line 110
    .line 111
    const-wide/16 v1, 0x1

    .line 112
    .line 113
    or-long/2addr p1, v1

    .line 114
    iput-wide p1, p0, Lq8/T;->p0:J

    .line 115
    .line 116
    monitor-exit p0

    .line 117
    return v0

    .line 118
    :catchall_5
    move-exception p1

    .line 119
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 120
    throw p1

    .line 121
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 122
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    check-cast p2, Landroidx/lifecycle/H;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Lq8/T;->p0(Landroidx/lifecycle/H;)V

    .line 8
    .line 9
    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v0, 0x6

    .line 12
    if-ne v0, p1, :cond_1

    .line 13
    .line 14
    check-cast p2, Landroidx/lifecycle/H;

    .line 15
    .line 16
    invoke-virtual {p0, p2}, Lq8/T;->r0(Landroidx/lifecycle/H;)V

    .line 17
    .line 18
    .line 19
    return v1

    .line 20
    :cond_1
    const/4 v0, 0x5

    .line 21
    if-ne v0, p1, :cond_2

    .line 22
    .line 23
    check-cast p2, Landroidx/lifecycle/H;

    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lq8/T;->q0(Landroidx/lifecycle/H;)V

    .line 26
    .line 27
    .line 28
    return v1

    .line 29
    :cond_2
    const/16 v0, 0x91

    .line 30
    .line 31
    if-ne v0, p1, :cond_3

    .line 32
    .line 33
    check-cast p2, Loi/l;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/S;->o0:Loi/l;

    .line 36
    .line 37
    return v1

    .line 38
    :cond_3
    const/16 v0, 0x129

    .line 39
    .line 40
    if-ne v0, p1, :cond_4

    .line 41
    .line 42
    check-cast p2, Landroidx/lifecycle/H;

    .line 43
    .line 44
    iput-object p2, p0, Lq8/S;->j0:Landroidx/lifecycle/H;

    .line 45
    .line 46
    return v1

    .line 47
    :cond_4
    const/16 v0, 0x1a2

    .line 48
    .line 49
    if-ne v0, p1, :cond_5

    .line 50
    .line 51
    check-cast p2, Landroidx/lifecycle/H;

    .line 52
    .line 53
    invoke-virtual {p0, p2}, Lq8/T;->u0(Landroidx/lifecycle/H;)V

    .line 54
    .line 55
    .line 56
    return v1

    .line 57
    :cond_5
    const/4 v0, 0x3

    .line 58
    if-ne v0, p1, :cond_6

    .line 59
    .line 60
    check-cast p2, Landroidx/lifecycle/H;

    .line 61
    .line 62
    invoke-virtual {p0, p2}, Lq8/T;->o0(Landroidx/lifecycle/H;)V

    .line 63
    .line 64
    .line 65
    return v1

    .line 66
    :cond_6
    const/4 p0, 0x0

    .line 67
    return p0
.end method

.method public final l()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/T;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/T;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/S;->m0:Landroidx/lifecycle/H;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/S;->k0:Landroidx/lifecycle/H;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/S;->l0:Landroidx/lifecycle/H;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/S;->i0:Landroidx/lifecycle/H;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/S;->n0:Landroidx/lifecycle/H;

    .line 20
    .line 21
    const-wide/16 v10, 0x81

    .line 22
    .line 23
    and-long/2addr v10, v2

    .line 24
    cmp-long v10, v10, v4

    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    if-eqz v10, :cond_0

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Ljava/lang/String;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    move-object v0, v11

    .line 39
    :goto_0
    const-wide/16 v12, 0x82

    .line 40
    .line 41
    and-long/2addr v12, v2

    .line 42
    cmp-long v12, v12, v4

    .line 43
    .line 44
    const/4 v13, 0x0

    .line 45
    if-eqz v12, :cond_2

    .line 46
    .line 47
    if-eqz v6, :cond_1

    .line 48
    .line 49
    invoke-virtual {v6}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    check-cast v6, Ljava/lang/Float;

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_1
    move-object v6, v11

    .line 57
    :goto_1
    invoke-static {v6}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    move v6, v13

    .line 63
    :goto_2
    const-wide/16 v14, 0x84

    .line 64
    .line 65
    and-long/2addr v14, v2

    .line 66
    cmp-long v14, v14, v4

    .line 67
    .line 68
    const/4 v15, 0x0

    .line 69
    if-eqz v14, :cond_4

    .line 70
    .line 71
    if-eqz v7, :cond_3

    .line 72
    .line 73
    invoke-virtual {v7}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    check-cast v7, Ljava/lang/Integer;

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    move-object v7, v11

    .line 81
    :goto_3
    invoke-static {v7}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    goto :goto_4

    .line 86
    :cond_4
    move v7, v15

    .line 87
    :goto_4
    const-wide/16 v16, 0x90

    .line 88
    .line 89
    and-long v16, v2, v16

    .line 90
    .line 91
    cmp-long v16, v16, v4

    .line 92
    .line 93
    if-eqz v16, :cond_6

    .line 94
    .line 95
    if-eqz v8, :cond_5

    .line 96
    .line 97
    invoke-virtual {v8}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    check-cast v8, Ljava/lang/Integer;

    .line 102
    .line 103
    goto :goto_5

    .line 104
    :cond_5
    move-object v8, v11

    .line 105
    :goto_5
    invoke-static {v8}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 106
    .line 107
    .line 108
    move-result v8

    .line 109
    goto :goto_6

    .line 110
    :cond_6
    move v8, v15

    .line 111
    :goto_6
    const-wide/16 v17, 0xa0

    .line 112
    .line 113
    and-long v2, v2, v17

    .line 114
    .line 115
    cmp-long v2, v2, v4

    .line 116
    .line 117
    if-eqz v2, :cond_8

    .line 118
    .line 119
    if-eqz v9, :cond_7

    .line 120
    .line 121
    invoke-virtual {v9}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    move-object v11, v3

    .line 126
    check-cast v11, Ljava/lang/Float;

    .line 127
    .line 128
    :cond_7
    invoke-static {v11}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 129
    .line 130
    .line 131
    move-result v13

    .line 132
    :cond_8
    if-eqz v2, :cond_9

    .line 133
    .line 134
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 135
    .line 136
    invoke-virtual {v2, v15, v13}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 137
    .line 138
    .line 139
    :cond_9
    if-eqz v12, :cond_a

    .line 140
    .line 141
    sget v2, Landroidx/databinding/ViewDataBinding;->L:I

    .line 142
    .line 143
    const/16 v3, 0xb

    .line 144
    .line 145
    if-lt v2, v3, :cond_a

    .line 146
    .line 147
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 148
    .line 149
    invoke-virtual {v2, v6}, Landroid/view/View;->setTranslationY(F)V

    .line 150
    .line 151
    .line 152
    :cond_a
    if-eqz v10, :cond_b

    .line 153
    .line 154
    iget-object v2, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    :cond_b
    if-eqz v14, :cond_c

    .line 160
    .line 161
    iget-object v0, v1, Lq8/S;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 162
    .line 163
    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setTextColor(I)V

    .line 164
    .line 165
    .line 166
    :cond_c
    if-eqz v16, :cond_d

    .line 167
    .line 168
    iget-object v0, v1, Lq8/S;->f0:Landroidx/appcompat/widget/Toolbar;

    .line 169
    .line 170
    int-to-float v1, v8

    .line 171
    invoke-static {v0, v1}, LI2/f;->f(Landroid/view/View;F)V

    .line 172
    .line 173
    .line 174
    :cond_d
    return-void

    .line 175
    :catchall_0
    move-exception v0

    .line 176
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 177
    throw v0
.end method

.method public final o0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->n0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x20

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T;->p0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x3

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final p0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->m0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T;->p0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x4

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final q0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->l0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x4

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T;->p0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x5

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final r0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->k0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x2

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T;->p0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/4 p1, 0x6

    .line 17
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw p1
.end method

.method public final s0(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "Landroid/view/View;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/S;->o0:Loi/l;

    .line 2
    .line 3
    return-void
.end method

.method public final t0(Landroidx/lifecycle/H;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lq8/S;->j0:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-void
.end method

.method public final u0(Landroidx/lifecycle/H;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->m0(ILandroidx/lifecycle/H;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/S;->i0:Landroidx/lifecycle/H;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/T;->p0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x10

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/T;->p0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x1a2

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
    iget-wide v0, p0, Lq8/T;->p0:J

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
    const-wide/16 v0, 0x80

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/T;->p0:J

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

.class public final Lq8/B8;
.super Lq8/A8;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final h0:LU8/b;

.field public final i0:LU8/b;

.field public j0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 12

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
    const/4 v2, 0x4

    .line 8
    aget-object v2, v0, v2

    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Landroid/widget/ImageView;

    .line 12
    .line 13
    const/4 v2, 0x3

    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    move-object v7, v2

    .line 17
    check-cast v7, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    aget-object v2, v0, v2

    .line 21
    .line 22
    move-object v8, v2

    .line 23
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    aget-object v3, v0, v2

    .line 27
    .line 28
    move-object v9, v3

    .line 29
    check-cast v9, Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 30
    .line 31
    const/4 v11, 0x1

    .line 32
    aget-object v0, v0, v11

    .line 33
    .line 34
    move-object v10, v0

    .line 35
    check-cast v10, Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 36
    .line 37
    move-object v3, p0

    .line 38
    move-object v4, p1

    .line 39
    move-object v5, p2

    .line 40
    invoke-direct/range {v3 .. v10}, Lq8/A8;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/AutosizeTextView;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/google/android/material/progressindicator/LinearProgressIndicator;Lcom/apple/android/music/common/views/AutosizeTextView;)V

    .line 41
    .line 42
    .line 43
    const-wide/16 p0, -0x1

    .line 44
    .line 45
    iput-wide p0, v3, Lq8/B8;->j0:J

    .line 46
    .line 47
    iget-object p0, v3, Lq8/A8;->X:Landroid/widget/ImageView;

    .line 48
    .line 49
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, v3, Lq8/A8;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 53
    .line 54
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, v3, Lq8/A8;->Z:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 58
    .line 59
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v3, Lq8/A8;->a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 63
    .line 64
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v3, Lq8/A8;->b0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const p0, 0x7f0a02dc

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    new-instance p0, LU8/b;

    .line 79
    .line 80
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 81
    .line 82
    .line 83
    iput-object p0, v3, Lq8/B8;->h0:LU8/b;

    .line 84
    .line 85
    new-instance p0, LU8/b;

    .line 86
    .line 87
    invoke-direct {p0, v3, v11}, LU8/b;-><init>(LU8/b$a;I)V

    .line 88
    .line 89
    .line 90
    iput-object p0, v3, Lq8/B8;->i0:LU8/b;

    .line 91
    .line 92
    invoke-virtual {v3}, Lq8/B8;->x()V

    .line 93
    .line 94
    .line 95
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
    iget-object p0, p0, Lq8/A8;->g0:Landroid/view/View$OnClickListener;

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
    iget-object p0, p0, Lq8/A8;->f0:Landroid/view/View$OnClickListener;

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
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x157

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Float;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/A8;->d0:Ljava/lang/Float;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/B8;->j0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/B8;->j0:J

    .line 17
    .line 18
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return v0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw p1

    .line 29
    :cond_0
    const/16 v1, 0x84

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/String;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/A8;->e0:Ljava/lang/String;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/B8;->j0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/B8;->j0:J

    .line 44
    .line 45
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 46
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 50
    .line 51
    .line 52
    return v0

    .line 53
    :catchall_1
    move-exception p1

    .line 54
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 55
    throw p1

    .line 56
    :cond_1
    const/16 v1, 0x1a3

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/A8;->c0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/B8;->j0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/B8;->j0:J

    .line 71
    .line 72
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 73
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 77
    .line 78
    .line 79
    return v0

    .line 80
    :catchall_2
    move-exception p1

    .line 81
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 82
    throw p1

    .line 83
    :cond_2
    const/16 v1, 0x169

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/A8;->f0:Landroid/view/View$OnClickListener;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/B8;->j0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/B8;->j0:J

    .line 98
    .line 99
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 100
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 104
    .line 105
    .line 106
    return v0

    .line 107
    :catchall_3
    move-exception p1

    .line 108
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 109
    throw p1

    .line 110
    :cond_3
    const/16 v1, 0x70

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/A8;->g0:Landroid/view/View$OnClickListener;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/B8;->j0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/B8;->j0:J

    .line 125
    .line 126
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 127
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 131
    .line 132
    .line 133
    return v0

    .line 134
    :catchall_4
    move-exception p1

    .line 135
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 136
    throw p1

    .line 137
    :cond_4
    const/4 p0, 0x0

    .line 138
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
    iget-wide v2, v1, Lq8/B8;->j0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/B8;->j0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/A8;->d0:Ljava/lang/Float;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/A8;->e0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/A8;->c0:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v8, 0x21

    .line 18
    .line 19
    and-long v10, v2, v8

    .line 20
    .line 21
    cmp-long v10, v10, v4

    .line 22
    .line 23
    const/16 v11, 0x8

    .line 24
    .line 25
    const/4 v12, 0x1

    .line 26
    const/4 v13, 0x0

    .line 27
    if-eqz v10, :cond_5

    .line 28
    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    move v14, v12

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v14, v13

    .line 34
    :goto_0
    invoke-static {v0}, Landroidx/databinding/ViewDataBinding;->c0(Ljava/lang/Float;)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v10, :cond_2

    .line 39
    .line 40
    if-eqz v14, :cond_1

    .line 41
    .line 42
    const-wide/16 v15, 0x80

    .line 43
    .line 44
    :goto_1
    or-long/2addr v2, v15

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    const-wide/16 v15, 0x40

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_2
    if-eqz v14, :cond_3

    .line 50
    .line 51
    move v10, v13

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move v10, v11

    .line 54
    :goto_3
    const/4 v14, 0x0

    .line 55
    cmpg-float v14, v0, v14

    .line 56
    .line 57
    if-gtz v14, :cond_4

    .line 58
    .line 59
    move v14, v12

    .line 60
    goto :goto_4

    .line 61
    :cond_4
    move v14, v13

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
    move v0, v13

    .line 68
    move v10, v0

    .line 69
    move v14, v10

    .line 70
    :goto_5
    const-wide/16 v15, 0x22

    .line 71
    .line 72
    and-long v17, v2, v15

    .line 73
    .line 74
    cmp-long v17, v17, v4

    .line 75
    .line 76
    if-eqz v17, :cond_a

    .line 77
    .line 78
    if-eqz v6, :cond_6

    .line 79
    .line 80
    goto :goto_6

    .line 81
    :cond_6
    move v12, v13

    .line 82
    :goto_6
    if-eqz v17, :cond_8

    .line 83
    .line 84
    if-eqz v12, :cond_7

    .line 85
    .line 86
    const-wide/16 v17, 0x200

    .line 87
    .line 88
    :goto_7
    or-long v2, v2, v17

    .line 89
    .line 90
    goto :goto_8

    .line 91
    :cond_7
    const-wide/16 v17, 0x100

    .line 92
    .line 93
    goto :goto_7

    .line 94
    :cond_8
    :goto_8
    if-eqz v12, :cond_9

    .line 95
    .line 96
    move v11, v13

    .line 97
    :cond_9
    move v13, v11

    .line 98
    :cond_a
    const-wide/16 v11, 0x24

    .line 99
    .line 100
    and-long/2addr v11, v2

    .line 101
    cmp-long v11, v11, v4

    .line 102
    .line 103
    const-wide/16 v17, 0x20

    .line 104
    .line 105
    and-long v17, v2, v17

    .line 106
    .line 107
    cmp-long v12, v17, v4

    .line 108
    .line 109
    if-eqz v12, :cond_b

    .line 110
    .line 111
    iget-object v12, v1, Lq8/A8;->X:Landroid/widget/ImageView;

    .line 112
    .line 113
    move-wide/from16 v17, v4

    .line 114
    .line 115
    iget-object v4, v1, Lq8/B8;->h0:LU8/b;

    .line 116
    .line 117
    invoke-virtual {v12, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 118
    .line 119
    .line 120
    iget-object v4, v1, Lq8/A8;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 121
    .line 122
    iget-object v5, v1, Lq8/B8;->i0:LU8/b;

    .line 123
    .line 124
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 125
    .line 126
    .line 127
    goto :goto_9

    .line 128
    :cond_b
    move-wide/from16 v17, v4

    .line 129
    .line 130
    :goto_9
    and-long v4, v2, v15

    .line 131
    .line 132
    cmp-long v4, v4, v17

    .line 133
    .line 134
    if-eqz v4, :cond_c

    .line 135
    .line 136
    iget-object v4, v1, Lq8/A8;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 137
    .line 138
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    iget-object v4, v1, Lq8/A8;->Y:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 142
    .line 143
    invoke-virtual {v4, v13}, Landroid/view/View;->setVisibility(I)V

    .line 144
    .line 145
    .line 146
    :cond_c
    and-long/2addr v2, v8

    .line 147
    cmp-long v2, v2, v17

    .line 148
    .line 149
    if-eqz v2, :cond_d

    .line 150
    .line 151
    iget-object v2, v1, Lq8/A8;->a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 152
    .line 153
    invoke-virtual {v2, v14}, Lvf/b;->setIndeterminate(Z)V

    .line 154
    .line 155
    .line 156
    iget-object v2, v1, Lq8/A8;->a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 157
    .line 158
    invoke-virtual {v2, v10}, Landroid/view/View;->setVisibility(I)V

    .line 159
    .line 160
    .line 161
    iget-object v2, v1, Lq8/A8;->a0:Lcom/google/android/material/progressindicator/LinearProgressIndicator;

    .line 162
    .line 163
    invoke-static {v2, v0}, Lq8/Q0;->a(Landroid/view/View;I)V

    .line 164
    .line 165
    .line 166
    :cond_d
    if-eqz v11, :cond_e

    .line 167
    .line 168
    iget-object v0, v1, Lq8/A8;->b0:Lcom/apple/android/music/common/views/AutosizeTextView;

    .line 169
    .line 170
    invoke-static {v0, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 171
    .line 172
    .line 173
    :cond_e
    return-void

    .line 174
    :catchall_0
    move-exception v0

    .line 175
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 176
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/B8;->j0:J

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
    iput-wide v0, p0, Lq8/B8;->j0:J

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

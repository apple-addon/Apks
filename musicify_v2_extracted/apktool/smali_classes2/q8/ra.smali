.class public final Lq8/ra;
.super Lq8/qa;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final f0:LU8/b;

.field public g0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    const/4 v0, 0x3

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
    aget-object v3, v0, v2

    .line 9
    .line 10
    move-object v7, v3

    .line 11
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 12
    .line 13
    const/4 v3, 0x2

    .line 14
    aget-object v3, v0, v3

    .line 15
    .line 16
    move-object v8, v3

    .line 17
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    aget-object v0, v0, v3

    .line 21
    .line 22
    move-object v9, v0

    .line 23
    check-cast v9, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    move-object v4, p0

    .line 26
    move-object v5, p1

    .line 27
    move-object v6, p2

    .line 28
    invoke-direct/range {v4 .. v9}, Lq8/qa;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;)V

    .line 29
    .line 30
    .line 31
    const-wide/16 p0, -0x1

    .line 32
    .line 33
    iput-wide p0, v4, Lq8/ra;->g0:J

    .line 34
    .line 35
    iget-object p0, v4, Lq8/qa;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iget-object p0, v4, Lq8/qa;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, v4, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    invoke-virtual {p0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    const p0, 0x7f0a02dc

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, p0, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    new-instance p0, LU8/b;

    .line 57
    .line 58
    invoke-direct {p0, v4, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 59
    .line 60
    .line 61
    iput-object p0, v4, Lq8/ra;->f0:LU8/b;

    .line 62
    .line 63
    invoke-virtual {v4}, Lq8/ra;->x()V

    .line 64
    .line 65
    .line 66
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
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/qa;->c0:Landroid/view/View$OnClickListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x1a

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/qa;->e0:Ljava/lang/Integer;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/ra;->g0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x1

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/ra;->g0:J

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
    const/16 v1, 0xb7

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/lang/Integer;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/qa;->b0:Ljava/lang/Integer;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/ra;->g0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x2

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/ra;->g0:J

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
    const/16 v1, 0x72

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

    .line 59
    .line 60
    check-cast p2, Ljava/lang/String;

    .line 61
    .line 62
    iput-object p2, p0, Lq8/qa;->a0:Ljava/lang/String;

    .line 63
    .line 64
    monitor-enter p0

    .line 65
    :try_start_4
    iget-wide p1, p0, Lq8/ra;->g0:J

    .line 66
    .line 67
    const-wide/16 v2, 0x4

    .line 68
    .line 69
    or-long/2addr p1, v2

    .line 70
    iput-wide p1, p0, Lq8/ra;->g0:J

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
    const/16 v1, 0x4f

    .line 84
    .line 85
    if-ne v1, p1, :cond_3

    .line 86
    .line 87
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 88
    .line 89
    iput-object p2, p0, Lq8/qa;->c0:Landroid/view/View$OnClickListener;

    .line 90
    .line 91
    monitor-enter p0

    .line 92
    :try_start_6
    iget-wide p1, p0, Lq8/ra;->g0:J

    .line 93
    .line 94
    const-wide/16 v2, 0x8

    .line 95
    .line 96
    or-long/2addr p1, v2

    .line 97
    iput-wide p1, p0, Lq8/ra;->g0:J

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
    const/16 v1, 0xd3

    .line 111
    .line 112
    if-ne v1, p1, :cond_4

    .line 113
    .line 114
    check-cast p2, Ljava/lang/Boolean;

    .line 115
    .line 116
    iput-object p2, p0, Lq8/qa;->d0:Ljava/lang/Boolean;

    .line 117
    .line 118
    monitor-enter p0

    .line 119
    :try_start_8
    iget-wide p1, p0, Lq8/ra;->g0:J

    .line 120
    .line 121
    const-wide/16 v2, 0x10

    .line 122
    .line 123
    or-long/2addr p1, v2

    .line 124
    iput-wide p1, p0, Lq8/ra;->g0:J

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
    .locals 15

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ra;->g0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    iput-wide v2, p0, Lq8/ra;->g0:J

    .line 7
    .line 8
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v4, p0, Lq8/qa;->e0:Ljava/lang/Integer;

    .line 10
    .line 11
    iget-object v5, p0, Lq8/qa;->b0:Ljava/lang/Integer;

    .line 12
    .line 13
    iget-object v6, p0, Lq8/qa;->a0:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, p0, Lq8/qa;->d0:Ljava/lang/Boolean;

    .line 16
    .line 17
    const-wide/16 v8, 0x22

    .line 18
    .line 19
    and-long v10, v0, v8

    .line 20
    .line 21
    cmp-long v10, v10, v2

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    if-eqz v10, :cond_2

    .line 25
    .line 26
    if-nez v5, :cond_0

    .line 27
    .line 28
    const/4 v12, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v12, v11

    .line 31
    :goto_0
    if-eqz v10, :cond_3

    .line 32
    .line 33
    if-eqz v12, :cond_1

    .line 34
    .line 35
    const-wide/16 v13, 0x80

    .line 36
    .line 37
    :goto_1
    or-long/2addr v0, v13

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    const-wide/16 v13, 0x40

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v12, v11

    .line 43
    :cond_3
    :goto_2
    const-wide/16 v13, 0x24

    .line 44
    .line 45
    and-long/2addr v13, v0

    .line 46
    cmp-long v10, v13, v2

    .line 47
    .line 48
    and-long/2addr v8, v0

    .line 49
    cmp-long v8, v8, v2

    .line 50
    .line 51
    if-eqz v8, :cond_5

    .line 52
    .line 53
    if-eqz v12, :cond_4

    .line 54
    .line 55
    iget-object v5, p0, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 56
    .line 57
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    const v9, 0x7f070527

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v9}, Landroid/content/res/Resources;->getDimension(I)F

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    int-to-float v5, v5

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/4 v5, 0x0

    .line 76
    :goto_3
    const-wide/16 v12, 0x20

    .line 77
    .line 78
    and-long/2addr v12, v0

    .line 79
    cmp-long v9, v12, v2

    .line 80
    .line 81
    if-eqz v9, :cond_6

    .line 82
    .line 83
    iget-object v9, p0, Lq8/qa;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 84
    .line 85
    invoke-virtual {v9, v11}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 86
    .line 87
    .line 88
    iget-object v9, p0, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 89
    .line 90
    iget-object v11, p0, Lq8/ra;->f0:LU8/b;

    .line 91
    .line 92
    invoke-virtual {v9, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    :cond_6
    const-wide/16 v11, 0x31

    .line 96
    .line 97
    and-long/2addr v11, v0

    .line 98
    cmp-long v9, v11, v2

    .line 99
    .line 100
    if-eqz v9, :cond_9

    .line 101
    .line 102
    iget-object v9, p0, Lq8/qa;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 103
    .line 104
    sget-object v11, Lq8/T1;->a:Landroid/view/animation/PathInterpolator;

    .line 105
    .line 106
    const-string v11, "view"

    .line 107
    .line 108
    invoke-static {v9, v11}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v9}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object v11

    .line 115
    const-string v12, "getContext(...)"

    .line 116
    .line 117
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    if-nez v7, :cond_7

    .line 121
    .line 122
    const v4, 0x7f06010f

    .line 123
    .line 124
    .line 125
    invoke-virtual {v11, v4}, Landroid/content/Context;->getColor(I)I

    .line 126
    .line 127
    .line 128
    move-result v4

    .line 129
    goto :goto_4

    .line 130
    :cond_7
    sget-object v11, Lm7/d;->l:[[I

    .line 131
    .line 132
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    invoke-static {v11}, Lm7/d$b;->a(Z)Lm7/d;

    .line 137
    .line 138
    .line 139
    move-result-object v11

    .line 140
    const-string v12, "it"

    .line 141
    .line 142
    invoke-static {v11, v12}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    iget v11, v11, Lm7/d;->a:I

    .line 146
    .line 147
    if-eqz v4, :cond_8

    .line 148
    .line 149
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 154
    .line 155
    .line 156
    move-result v12

    .line 157
    invoke-static {v4, v11, v12}, Lcom/apple/android/music/utils/F;->a(IIZ)I

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    goto :goto_4

    .line 162
    :cond_8
    move v4, v11

    .line 163
    :goto_4
    invoke-static {v4}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 164
    .line 165
    .line 166
    move-result-object v4

    .line 167
    invoke-virtual {v9, v4}, Landroid/widget/ImageView;->setImageTintList(Landroid/content/res/ColorStateList;)V

    .line 168
    .line 169
    .line 170
    :cond_9
    if-eqz v10, :cond_a

    .line 171
    .line 172
    iget-object v4, p0, Lq8/qa;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 173
    .line 174
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 175
    .line 176
    .line 177
    :cond_a
    const-wide/16 v9, 0x30

    .line 178
    .line 179
    and-long/2addr v0, v9

    .line 180
    cmp-long v0, v0, v2

    .line 181
    .line 182
    if-eqz v0, :cond_b

    .line 183
    .line 184
    iget-object v0, p0, Lq8/qa;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 185
    .line 186
    invoke-static {v0, v7}, Lq8/T1;->j(Landroid/widget/TextView;Ljava/lang/Boolean;)V

    .line 187
    .line 188
    .line 189
    iget-object v0, p0, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 190
    .line 191
    invoke-static {v0, v7}, Lq8/T1;->g(Landroid/view/View;Ljava/lang/Boolean;)V

    .line 192
    .line 193
    .line 194
    :cond_b
    if-eqz v8, :cond_c

    .line 195
    .line 196
    iget-object v0, p0, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 197
    .line 198
    invoke-static {v0, v5}, LI2/f;->d(Landroid/view/View;F)V

    .line 199
    .line 200
    .line 201
    iget-object p0, p0, Lq8/qa;->Z:Landroid/widget/LinearLayout;

    .line 202
    .line 203
    invoke-static {p0, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 204
    .line 205
    .line 206
    :cond_c
    return-void

    .line 207
    :catchall_0
    move-exception v0

    .line 208
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/ra;->g0:J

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
    iput-wide v0, p0, Lq8/ra;->g0:J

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

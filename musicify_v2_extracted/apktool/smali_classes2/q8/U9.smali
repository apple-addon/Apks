.class public final Lq8/U9;
.super Lq8/T9;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# instance fields
.field public final d0:LU8/b;

.field public e0:J


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p1, p2, v0, v1, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    const/4 v3, 0x0

    .line 8
    aget-object v2, v2, v3

    .line 9
    .line 10
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 11
    .line 12
    invoke-direct {p0, p1, p2, v2}, Lq8/T9;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, -0x1

    .line 16
    .line 17
    iput-wide v2, p0, Lq8/U9;->e0:J

    .line 18
    .line 19
    iget-object p1, p0, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const p1, 0x7f0a02dc

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    new-instance p1, LU8/b;

    .line 31
    .line 32
    invoke-direct {p1, p0, v0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Lq8/U9;->d0:LU8/b;

    .line 36
    .line 37
    invoke-virtual {p0}, Lq8/U9;->x()V

    .line 38
    .line 39
    .line 40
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
    iget-object p0, p0, Lq8/T9;->c0:Loi/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lkotlin/Unit;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    const/16 v0, 0xb8

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Landroid/graphics/drawable/Drawable;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/U9;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xdc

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
    invoke-virtual {p0, p1}, Lq8/U9;->q0(Z)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_1
    const/16 v0, 0x1b9

    .line 27
    .line 28
    if-ne v0, p1, :cond_2

    .line 29
    .line 30
    check-cast p2, Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {p0, p2}, Lq8/U9;->setTitle(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x137

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Loi/l;

    .line 41
    .line 42
    invoke-virtual {p0, p2}, Lq8/U9;->r0(Loi/l;)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0xd9

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-virtual {p0, p1}, Lq8/U9;->p0(Z)V

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :cond_4
    const/4 p0, 0x0

    .line 61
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
    iget-wide v2, v1, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/U9;->e0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/T9;->Z:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/T9;->b0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/T9;->Y:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/T9;->a0:Z

    .line 18
    .line 19
    const-wide/16 v9, 0x22

    .line 20
    .line 21
    and-long v11, v2, v9

    .line 22
    .line 23
    cmp-long v11, v11, v4

    .line 24
    .line 25
    if-eqz v11, :cond_3

    .line 26
    .line 27
    if-eqz v11, :cond_1

    .line 28
    .line 29
    if-eqz v6, :cond_0

    .line 30
    .line 31
    const-wide/16 v11, 0x80

    .line 32
    .line 33
    :goto_0
    or-long/2addr v2, v11

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const-wide/16 v11, 0x40

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 39
    .line 40
    const/high16 v11, 0x3f800000    # 1.0f

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    iget-object v11, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    const v12, 0x7f06045d

    .line 46
    .line 47
    .line 48
    invoke-static {v11, v12}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 49
    .line 50
    .line 51
    move-result v11

    .line 52
    invoke-static {v11}, Landroid/graphics/Color;->valueOf(I)Landroid/graphics/Color;

    .line 53
    .line 54
    .line 55
    move-result-object v11

    .line 56
    invoke-virtual {v11}, Landroid/graphics/Color;->alpha()F

    .line 57
    .line 58
    .line 59
    move-result v11

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v11, 0x0

    .line 62
    :goto_2
    const-wide/16 v12, 0x30

    .line 63
    .line 64
    and-long v14, v2, v12

    .line 65
    .line 66
    cmp-long v14, v14, v4

    .line 67
    .line 68
    const/4 v15, 0x0

    .line 69
    if-eqz v14, :cond_6

    .line 70
    .line 71
    if-eqz v14, :cond_5

    .line 72
    .line 73
    if-eqz v8, :cond_4

    .line 74
    .line 75
    const-wide/16 v16, 0x200

    .line 76
    .line 77
    :goto_3
    or-long v2, v2, v16

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_4
    const-wide/16 v16, 0x100

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_5
    :goto_4
    if-eqz v8, :cond_6

    .line 84
    .line 85
    iget-object v8, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 86
    .line 87
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 88
    .line 89
    .line 90
    move-result-object v8

    .line 91
    const v14, 0x7f08038a

    .line 92
    .line 93
    .line 94
    invoke-static {v8, v14}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 95
    .line 96
    .line 97
    move-result-object v15

    .line 98
    :cond_6
    and-long/2addr v12, v2

    .line 99
    cmp-long v8, v12, v4

    .line 100
    .line 101
    if-eqz v8, :cond_7

    .line 102
    .line 103
    iget-object v8, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 104
    .line 105
    invoke-virtual {v8, v15}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 106
    .line 107
    .line 108
    :cond_7
    and-long v8, v2, v9

    .line 109
    .line 110
    cmp-long v8, v8, v4

    .line 111
    .line 112
    if-eqz v8, :cond_9

    .line 113
    .line 114
    sget v8, Landroidx/databinding/ViewDataBinding;->L:I

    .line 115
    .line 116
    const/16 v9, 0xb

    .line 117
    .line 118
    if-lt v8, v9, :cond_8

    .line 119
    .line 120
    iget-object v8, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-virtual {v8, v11}, Landroid/view/View;->setAlpha(F)V

    .line 123
    .line 124
    .line 125
    :cond_8
    iget-object v8, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    invoke-virtual {v8, v6}, Lcom/apple/android/music/common/views/CustomTextView;->setEnabled(Z)V

    .line 128
    .line 129
    .line 130
    :cond_9
    const-wide/16 v8, 0x24

    .line 131
    .line 132
    and-long/2addr v8, v2

    .line 133
    cmp-long v6, v8, v4

    .line 134
    .line 135
    if-eqz v6, :cond_a

    .line 136
    .line 137
    iget-object v6, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 138
    .line 139
    invoke-static {v6, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 140
    .line 141
    .line 142
    :cond_a
    const-wide/16 v6, 0x21

    .line 143
    .line 144
    and-long/2addr v6, v2

    .line 145
    cmp-long v6, v6, v4

    .line 146
    .line 147
    if-eqz v6, :cond_c

    .line 148
    .line 149
    iget-object v6, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 150
    .line 151
    const/4 v7, 0x0

    .line 152
    if-eqz v0, :cond_b

    .line 153
    .line 154
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 155
    .line 156
    .line 157
    move-result v8

    .line 158
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    invoke-virtual {v0, v7, v7, v8, v9}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 163
    .line 164
    .line 165
    :cond_b
    invoke-virtual {v6}, Landroid/widget/TextView;->getCompoundDrawablesRelative()[Landroid/graphics/drawable/Drawable;

    .line 166
    .line 167
    .line 168
    move-result-object v8

    .line 169
    aget-object v7, v8, v7

    .line 170
    .line 171
    const/4 v9, 0x1

    .line 172
    aget-object v9, v8, v9

    .line 173
    .line 174
    const/4 v10, 0x3

    .line 175
    aget-object v8, v8, v10

    .line 176
    .line 177
    invoke-virtual {v6, v7, v9, v0, v8}, Lq/A;->setCompoundDrawablesRelative(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 178
    .line 179
    .line 180
    :cond_c
    const-wide/16 v6, 0x20

    .line 181
    .line 182
    and-long/2addr v2, v6

    .line 183
    cmp-long v0, v2, v4

    .line 184
    .line 185
    if-eqz v0, :cond_d

    .line 186
    .line 187
    iget-object v0, v1, Lq8/T9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    iget-object v1, v1, Lq8/U9;->d0:LU8/b;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 192
    .line 193
    .line 194
    :cond_d
    return-void

    .line 195
    :catchall_0
    move-exception v0

    .line 196
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 197
    throw v0
.end method

.method public final o0(Landroid/graphics/drawable/Drawable;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/T9;->Z:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x1

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U9;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xb8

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

.method public final p0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/T9;->a0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U9;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd9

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
    iput-boolean p1, p0, Lq8/T9;->b0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U9;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xdc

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

.method public final r0(Loi/l;)V
    .locals 4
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
    iput-object p1, p0, Lq8/T9;->c0:Loi/l;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U9;->e0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x137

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
    iput-object p1, p0, Lq8/T9;->Y:Ljava/lang/String;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/U9;->e0:J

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

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/U9;->e0:J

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
    iput-wide v0, p0, Lq8/U9;->e0:J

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

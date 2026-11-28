.class public final Lq8/A7;
.super Lq8/z7;
.source "MusicApp"

# interfaces
.implements LU8/a$a;
.implements LU8/b$a;


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public final k0:LU8/a;

.field public final l0:LU8/b;

.field public m0:J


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
    sput-object v0, Lq8/A7;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a015e

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/A7;->n0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x5

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/view/View;

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    move-object v7, v1

    .line 19
    check-cast v7, Landroid/widget/ImageView;

    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    aget-object v3, v0, v1

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Landroid/widget/ImageView;

    .line 26
    .line 27
    const/4 v3, 0x3

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v9, v3

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    const/4 v12, 0x1

    .line 34
    aget-object v3, v0, v12

    .line 35
    .line 36
    move-object v10, v3

    .line 37
    check-cast v10, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    aget-object v0, v0, v3

    .line 41
    .line 42
    move-object v11, v0

    .line 43
    check-cast v11, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 44
    .line 45
    move-object v3, p0

    .line 46
    move-object v4, p1

    .line 47
    move-object v5, p2

    .line 48
    invoke-direct/range {v3 .. v11}, Lq8/z7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomCheckBox;Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 49
    .line 50
    .line 51
    const-wide/16 p0, -0x1

    .line 52
    .line 53
    iput-wide p0, v3, Lq8/A7;->m0:J

    .line 54
    .line 55
    iget-object p0, v3, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    iget-object p0, v3, Lq8/z7;->Z:Landroid/widget/ImageView;

    .line 61
    .line 62
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iget-object p0, v3, Lq8/z7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    iget-object p0, v3, Lq8/z7;->b0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 71
    .line 72
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, v3, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 76
    .line 77
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const p0, 0x7f0a02dc

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    new-instance p0, LU8/a;

    .line 87
    .line 88
    invoke-direct {p0, v3, v1}, LU8/a;-><init>(LU8/a$a;I)V

    .line 89
    .line 90
    .line 91
    iput-object p0, v3, Lq8/A7;->k0:LU8/a;

    .line 92
    .line 93
    new-instance p0, LU8/b;

    .line 94
    .line 95
    invoke-direct {p0, v3, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 96
    .line 97
    .line 98
    iput-object p0, v3, Lq8/A7;->l0:LU8/b;

    .line 99
    .line 100
    invoke-virtual {v3}, Lq8/A7;->x()V

    .line 101
    .line 102
    .line 103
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
    iget-object p0, p0, Lq8/z7;->i0:Landroid/view/View$OnClickListener;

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

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/z7;->j0:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0, p2, p3}, Landroid/widget/CompoundButton$OnCheckedChangeListener;->onCheckedChanged(Landroid/widget/CompoundButton;Z)V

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
    const/16 v1, 0xfd

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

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
    iput-boolean p1, p0, Lq8/z7;->g0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/A7;->m0:J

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
    const/16 v1, 0xdb

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput-boolean p1, p0, Lq8/z7;->f0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x2

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 52
    .line 53
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 54
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 58
    .line 59
    .line 60
    return v0

    .line 61
    :catchall_1
    move-exception p1

    .line 62
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 63
    throw p1

    .line 64
    :cond_1
    const/16 v1, 0x174

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lcom/apple/android/music/library/model/LibrarySections;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/z7;->d0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 71
    .line 72
    monitor-enter p0

    .line 73
    :try_start_4
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 74
    .line 75
    const-wide/16 v2, 0x4

    .line 76
    .line 77
    or-long/2addr p1, v2

    .line 78
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 79
    .line 80
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 81
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 85
    .line 86
    .line 87
    return v0

    .line 88
    :catchall_2
    move-exception p1

    .line 89
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 90
    throw p1

    .line 91
    :cond_2
    const/16 v1, 0x17c

    .line 92
    .line 93
    if-ne v1, p1, :cond_3

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Boolean;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput-boolean p1, p0, Lq8/z7;->e0:Z

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 105
    .line 106
    const-wide/16 v2, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v2

    .line 109
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v0

    .line 119
    :catchall_3
    move-exception p1

    .line 120
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 121
    throw p1

    .line 122
    :cond_3
    const/16 v1, 0xb5

    .line 123
    .line 124
    if-ne v1, p1, :cond_4

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Float;

    .line 127
    .line 128
    iput-object p2, p0, Lq8/z7;->h0:Ljava/lang/Float;

    .line 129
    .line 130
    monitor-enter p0

    .line 131
    :try_start_8
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 132
    .line 133
    const-wide/16 v2, 0x10

    .line 134
    .line 135
    or-long/2addr p1, v2

    .line 136
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 137
    .line 138
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 139
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 143
    .line 144
    .line 145
    return v0

    .line 146
    :catchall_4
    move-exception p1

    .line 147
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 148
    throw p1

    .line 149
    :cond_4
    const/16 v1, 0x4f

    .line 150
    .line 151
    if-ne v1, p1, :cond_5

    .line 152
    .line 153
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 154
    .line 155
    iput-object p2, p0, Lq8/z7;->i0:Landroid/view/View$OnClickListener;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_a
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 159
    .line 160
    const-wide/16 v2, 0x20

    .line 161
    .line 162
    or-long/2addr p1, v2

    .line 163
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 164
    .line 165
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 166
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 170
    .line 171
    .line 172
    return v0

    .line 173
    :catchall_5
    move-exception p1

    .line 174
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 175
    throw p1

    .line 176
    :cond_5
    const/16 v1, 0x4e

    .line 177
    .line 178
    if-ne v1, p1, :cond_6

    .line 179
    .line 180
    check-cast p2, Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 181
    .line 182
    iput-object p2, p0, Lq8/z7;->j0:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 183
    .line 184
    monitor-enter p0

    .line 185
    :try_start_c
    iget-wide p1, p0, Lq8/A7;->m0:J

    .line 186
    .line 187
    const-wide/16 v2, 0x40

    .line 188
    .line 189
    or-long/2addr p1, v2

    .line 190
    iput-wide p1, p0, Lq8/A7;->m0:J

    .line 191
    .line 192
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 193
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 197
    .line 198
    .line 199
    return v0

    .line 200
    :catchall_6
    move-exception p1

    .line 201
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 202
    throw p1

    .line 203
    :cond_6
    const/4 p0, 0x0

    .line 204
    return p0
.end method

.method public final l()V
    .locals 26

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/A7;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/A7;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/z7;->g0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/z7;->f0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/z7;->d0:Lcom/apple/android/music/library/model/LibrarySections;

    .line 16
    .line 17
    iget-boolean v8, v1, Lq8/z7;->e0:Z

    .line 18
    .line 19
    iget-object v9, v1, Lq8/z7;->h0:Ljava/lang/Float;

    .line 20
    .line 21
    const-wide/16 v10, 0x82

    .line 22
    .line 23
    and-long v12, v2, v10

    .line 24
    .line 25
    cmp-long v12, v12, v4

    .line 26
    .line 27
    const/4 v13, 0x0

    .line 28
    if-eqz v12, :cond_3

    .line 29
    .line 30
    if-eqz v12, :cond_1

    .line 31
    .line 32
    if-eqz v6, :cond_0

    .line 33
    .line 34
    const-wide/16 v14, 0x800

    .line 35
    .line 36
    :goto_0
    or-long/2addr v2, v14

    .line 37
    goto :goto_1

    .line 38
    :cond_0
    const-wide/16 v14, 0x400

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    :goto_1
    if-eqz v6, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    const/16 v6, 0x8

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_3
    :goto_2
    move v6, v13

    .line 48
    :goto_3
    const-wide/16 v14, 0x84

    .line 49
    .line 50
    and-long v16, v2, v14

    .line 51
    .line 52
    cmp-long v12, v16, v4

    .line 53
    .line 54
    if-eqz v12, :cond_5

    .line 55
    .line 56
    if-eqz v7, :cond_4

    .line 57
    .line 58
    invoke-virtual {v7}, Lcom/apple/android/music/library/model/LibrarySections;->getIconResource()I

    .line 59
    .line 60
    .line 61
    move-result v12

    .line 62
    invoke-virtual {v7}, Lcom/apple/android/music/library/model/LibrarySections;->getTitleResourceId()I

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    :goto_4
    move-wide/from16 v16, v4

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_4
    move v7, v13

    .line 70
    move v12, v7

    .line 71
    goto :goto_4

    .line 72
    :goto_5
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 73
    .line 74
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    iget-object v5, v1, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {v5}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    const v7, 0x7f14023a

    .line 89
    .line 90
    .line 91
    move-wide/from16 v18, v10

    .line 92
    .line 93
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v10

    .line 97
    invoke-virtual {v5, v7, v10}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    goto :goto_6

    .line 102
    :cond_5
    move-wide/from16 v16, v4

    .line 103
    .line 104
    move-wide/from16 v18, v10

    .line 105
    .line 106
    const/4 v4, 0x0

    .line 107
    move-object v5, v4

    .line 108
    move v12, v13

    .line 109
    :goto_6
    const-wide/16 v10, 0x88

    .line 110
    .line 111
    and-long v20, v2, v10

    .line 112
    .line 113
    cmp-long v7, v20, v16

    .line 114
    .line 115
    move-wide/from16 v20, v10

    .line 116
    .line 117
    const/4 v10, 0x0

    .line 118
    if-eqz v7, :cond_9

    .line 119
    .line 120
    if-eqz v7, :cond_7

    .line 121
    .line 122
    if-eqz v8, :cond_6

    .line 123
    .line 124
    const-wide/16 v22, 0x2000

    .line 125
    .line 126
    :goto_7
    or-long v2, v2, v22

    .line 127
    .line 128
    goto :goto_8

    .line 129
    :cond_6
    const-wide/16 v22, 0x1000

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    :goto_8
    iget-object v7, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 133
    .line 134
    invoke-virtual {v7}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    if-eqz v8, :cond_8

    .line 139
    .line 140
    const v8, 0x7f0701e1

    .line 141
    .line 142
    .line 143
    :goto_9
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 144
    .line 145
    .line 146
    move-result v7

    .line 147
    goto :goto_a

    .line 148
    :cond_8
    const v8, 0x7f0701e3

    .line 149
    .line 150
    .line 151
    goto :goto_9

    .line 152
    :cond_9
    move v7, v10

    .line 153
    :goto_a
    const-wide/16 v22, 0x90

    .line 154
    .line 155
    and-long v24, v2, v22

    .line 156
    .line 157
    cmp-long v8, v24, v16

    .line 158
    .line 159
    if-eqz v8, :cond_c

    .line 160
    .line 161
    if-nez v9, :cond_a

    .line 162
    .line 163
    const/4 v13, 0x1

    .line 164
    :cond_a
    if-eqz v8, :cond_c

    .line 165
    .line 166
    if-eqz v13, :cond_b

    .line 167
    .line 168
    const-wide/16 v24, 0x200

    .line 169
    .line 170
    :goto_b
    or-long v2, v2, v24

    .line 171
    .line 172
    goto :goto_c

    .line 173
    :cond_b
    const-wide/16 v24, 0x100

    .line 174
    .line 175
    goto :goto_b

    .line 176
    :cond_c
    :goto_c
    and-long v22, v2, v22

    .line 177
    .line 178
    cmp-long v8, v22, v16

    .line 179
    .line 180
    if-eqz v8, :cond_e

    .line 181
    .line 182
    if-eqz v13, :cond_d

    .line 183
    .line 184
    iget-object v9, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 185
    .line 186
    invoke-virtual {v9}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 187
    .line 188
    .line 189
    move-result-object v9

    .line 190
    const v11, 0x7f07013a

    .line 191
    .line 192
    .line 193
    invoke-virtual {v9, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 194
    .line 195
    .line 196
    move-result v9

    .line 197
    goto :goto_d

    .line 198
    :cond_d
    invoke-virtual {v9}, Ljava/lang/Float;->floatValue()F

    .line 199
    .line 200
    .line 201
    move-result v9

    .line 202
    goto :goto_d

    .line 203
    :cond_e
    move v9, v10

    .line 204
    :goto_d
    and-long v13, v2, v14

    .line 205
    .line 206
    cmp-long v11, v13, v16

    .line 207
    .line 208
    if-eqz v11, :cond_10

    .line 209
    .line 210
    sget v11, Landroidx/databinding/ViewDataBinding;->L:I

    .line 211
    .line 212
    const/4 v13, 0x4

    .line 213
    if-lt v11, v13, :cond_f

    .line 214
    .line 215
    iget-object v11, v1, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 216
    .line 217
    invoke-virtual {v11, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 218
    .line 219
    .line 220
    iget-object v5, v1, Lq8/z7;->b0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 221
    .line 222
    invoke-virtual {v5, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 223
    .line 224
    .line 225
    :cond_f
    iget-object v5, v1, Lq8/z7;->Z:Landroid/widget/ImageView;

    .line 226
    .line 227
    sget-object v11, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 228
    .line 229
    invoke-virtual {v5, v12}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 230
    .line 231
    .line 232
    iget-object v5, v1, Lq8/z7;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 233
    .line 234
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 235
    .line 236
    .line 237
    :cond_10
    and-long v4, v2, v18

    .line 238
    .line 239
    cmp-long v4, v4, v16

    .line 240
    .line 241
    if-eqz v4, :cond_11

    .line 242
    .line 243
    iget-object v4, v1, Lq8/z7;->Y:Landroid/widget/ImageView;

    .line 244
    .line 245
    invoke-virtual {v4, v6}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 246
    .line 247
    .line 248
    iget-object v4, v1, Lq8/z7;->b0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 249
    .line 250
    invoke-virtual {v4, v6}, Landroid/view/View;->setVisibility(I)V

    .line 251
    .line 252
    .line 253
    :cond_11
    const-wide/16 v4, 0x81

    .line 254
    .line 255
    and-long/2addr v4, v2

    .line 256
    cmp-long v4, v4, v16

    .line 257
    .line 258
    if-eqz v4, :cond_12

    .line 259
    .line 260
    iget-object v4, v1, Lq8/z7;->b0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 261
    .line 262
    invoke-static {v4, v0}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 263
    .line 264
    .line 265
    :cond_12
    const-wide/16 v4, 0x80

    .line 266
    .line 267
    and-long/2addr v4, v2

    .line 268
    cmp-long v0, v4, v16

    .line 269
    .line 270
    if-eqz v0, :cond_13

    .line 271
    .line 272
    iget-object v0, v1, Lq8/z7;->b0:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 273
    .line 274
    iget-object v4, v1, Lq8/A7;->k0:LU8/a;

    .line 275
    .line 276
    invoke-virtual {v0, v4}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 277
    .line 278
    .line 279
    iget-object v0, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 280
    .line 281
    iget-object v4, v1, Lq8/A7;->l0:LU8/b;

    .line 282
    .line 283
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 284
    .line 285
    .line 286
    :cond_13
    if-eqz v8, :cond_14

    .line 287
    .line 288
    iget-object v0, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 289
    .line 290
    invoke-static {v0, v9}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 291
    .line 292
    .line 293
    iget-object v0, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 294
    .line 295
    invoke-static {v0, v9}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 296
    .line 297
    .line 298
    :cond_14
    and-long v2, v2, v20

    .line 299
    .line 300
    cmp-long v0, v2, v16

    .line 301
    .line 302
    if-eqz v0, :cond_15

    .line 303
    .line 304
    iget-object v0, v1, Lq8/z7;->c0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 305
    .line 306
    invoke-static {v0, v10, v7}, Lq8/G0;->A(Landroid/view/View;FF)V

    .line 307
    .line 308
    .line 309
    :cond_15
    return-void

    .line 310
    :catchall_0
    move-exception v0

    .line 311
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 312
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/A7;->m0:J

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
    iput-wide v0, p0, Lq8/A7;->m0:J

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

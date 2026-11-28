.class public final Lq8/za;
.super Lq8/ya;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final l0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final i0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final j0:LU8/b;

.field public k0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/za;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "header_swiping_button_b"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x4

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d03c3

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/za;->l0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {p1, p2, v1, v0, v2}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Lq8/d7;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    aget-object v3, v0, v1

    .line 17
    .line 18
    move-object v7, v3

    .line 19
    check-cast v7, Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 20
    .line 21
    const/4 v3, 0x3

    .line 22
    aget-object v3, v0, v3

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    move-object v9, v3

    .line 31
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 32
    .line 33
    move-object v3, p0

    .line 34
    move-object v4, p1

    .line 35
    move-object v5, p2

    .line 36
    invoke-direct/range {v3 .. v9}, Lq8/ya;-><init>(Landroidx/databinding/f;Landroid/view/View;Lq8/d7;Landroidx/appcompat/widget/LinearLayoutCompat;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 37
    .line 38
    .line 39
    const-wide/16 p0, -0x1

    .line 40
    .line 41
    iput-wide p0, v3, Lq8/za;->k0:J

    .line 42
    .line 43
    iget-object p0, v3, Lq8/ya;->X:Lq8/d7;

    .line 44
    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 48
    .line 49
    :cond_0
    iget-object p0, v3, Lq8/ya;->Y:Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 50
    .line 51
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object p0, v3, Lq8/ya;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 55
    .line 56
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    iget-object p0, v3, Lq8/ya;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 60
    .line 61
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    aget-object p0, v0, p0

    .line 66
    .line 67
    check-cast p0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 68
    .line 69
    iput-object p0, v3, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    const p0, 0x7f0a02dc

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, LU8/b;

    .line 81
    .line 82
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 83
    .line 84
    .line 85
    iput-object p0, v3, Lq8/za;->j0:LU8/b;

    .line 86
    .line 87
    invoke-virtual {v3}, Lq8/za;->x()V

    .line 88
    .line 89
    .line 90
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    check-cast p3, Lq8/d7;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq8/ya;->f0:Landroid/view/View$OnClickListener;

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
    const/16 v1, 0xcf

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
    iput-boolean p1, p0, Lq8/ya;->d0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/za;->k0:J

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
    const/16 v1, 0xb5

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Float;

    .line 38
    .line 39
    iput-object p2, p0, Lq8/ya;->e0:Ljava/lang/Float;

    .line 40
    .line 41
    monitor-enter p0

    .line 42
    :try_start_2
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 43
    .line 44
    const-wide/16 v2, 0x4

    .line 45
    .line 46
    or-long/2addr p1, v2

    .line 47
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 48
    .line 49
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 50
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 54
    .line 55
    .line 56
    return v0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    const/16 v1, 0x1a8

    .line 61
    .line 62
    if-ne v1, p1, :cond_2

    .line 63
    .line 64
    check-cast p2, Ljava/lang/String;

    .line 65
    .line 66
    iput-object p2, p0, Lq8/ya;->c0:Ljava/lang/String;

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 75
    .line 76
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 81
    .line 82
    .line 83
    return v0

    .line 84
    :catchall_2
    move-exception p1

    .line 85
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 86
    throw p1

    .line 87
    :cond_2
    const/16 v1, 0x3c

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    iput p1, p0, Lq8/ya;->h0:I

    .line 98
    .line 99
    monitor-enter p0

    .line 100
    :try_start_6
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 101
    .line 102
    const-wide/16 v2, 0x10

    .line 103
    .line 104
    or-long/2addr p1, v2

    .line 105
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 106
    .line 107
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 108
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 112
    .line 113
    .line 114
    return v0

    .line 115
    :catchall_3
    move-exception p1

    .line 116
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 117
    throw p1

    .line 118
    :cond_3
    const/16 v1, 0x138

    .line 119
    .line 120
    if-ne v1, p1, :cond_4

    .line 121
    .line 122
    check-cast p2, Landroid/view/View$OnClickListener;

    .line 123
    .line 124
    iput-object p2, p0, Lq8/ya;->f0:Landroid/view/View$OnClickListener;

    .line 125
    .line 126
    monitor-enter p0

    .line 127
    :try_start_8
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 128
    .line 129
    const-wide/16 v2, 0x20

    .line 130
    .line 131
    or-long/2addr p1, v2

    .line 132
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 133
    .line 134
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 135
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 139
    .line 140
    .line 141
    return v0

    .line 142
    :catchall_4
    move-exception p1

    .line 143
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 144
    throw p1

    .line 145
    :cond_4
    const/16 v1, 0x65

    .line 146
    .line 147
    if-ne v1, p1, :cond_5

    .line 148
    .line 149
    check-cast p2, Ljava/lang/String;

    .line 150
    .line 151
    iput-object p2, p0, Lq8/ya;->g0:Ljava/lang/String;

    .line 152
    .line 153
    monitor-enter p0

    .line 154
    :try_start_a
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 155
    .line 156
    const-wide/16 v2, 0x40

    .line 157
    .line 158
    or-long/2addr p1, v2

    .line 159
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 160
    .line 161
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 162
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 166
    .line 167
    .line 168
    return v0

    .line 169
    :catchall_5
    move-exception p1

    .line 170
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 171
    throw p1

    .line 172
    :cond_5
    const/16 v1, 0x1b9

    .line 173
    .line 174
    if-ne v1, p1, :cond_6

    .line 175
    .line 176
    check-cast p2, Landroid/text/SpannableString;

    .line 177
    .line 178
    iput-object p2, p0, Lq8/ya;->b0:Landroid/text/SpannableString;

    .line 179
    .line 180
    monitor-enter p0

    .line 181
    :try_start_c
    iget-wide p1, p0, Lq8/za;->k0:J

    .line 182
    .line 183
    const-wide/16 v2, 0x80

    .line 184
    .line 185
    or-long/2addr p1, v2

    .line 186
    iput-wide p1, p0, Lq8/za;->k0:J

    .line 187
    .line 188
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 189
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 193
    .line 194
    .line 195
    return v0

    .line 196
    :catchall_6
    move-exception p1

    .line 197
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 198
    throw p1

    .line 199
    :cond_6
    const/4 p0, 0x0

    .line 200
    return p0
.end method

.method public final l()V
    .locals 33

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/za;->k0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/za;->k0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/ya;->d0:Z

    .line 12
    .line 13
    iget-object v6, v1, Lq8/ya;->e0:Ljava/lang/Float;

    .line 14
    .line 15
    iget-object v7, v1, Lq8/ya;->c0:Ljava/lang/String;

    .line 16
    .line 17
    iget v8, v1, Lq8/ya;->h0:I

    .line 18
    .line 19
    iget-object v9, v1, Lq8/ya;->f0:Landroid/view/View$OnClickListener;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/ya;->g0:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v1, Lq8/ya;->b0:Landroid/text/SpannableString;

    .line 24
    .line 25
    const-wide/16 v12, 0x102

    .line 26
    .line 27
    and-long v14, v2, v12

    .line 28
    .line 29
    cmp-long v14, v14, v4

    .line 30
    .line 31
    if-eqz v14, :cond_3

    .line 32
    .line 33
    if-eqz v14, :cond_1

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    const-wide/16 v16, 0x1000

    .line 38
    .line 39
    :goto_0
    or-long v2, v2, v16

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const-wide/16 v16, 0x800

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v0, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const v14, 0x7f070204

    .line 54
    .line 55
    .line 56
    :goto_2
    invoke-virtual {v0, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    goto :goto_3

    .line 61
    :cond_2
    iget-object v0, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 62
    .line 63
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v14, 0x7f07050a

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    const/4 v0, 0x0

    .line 72
    :goto_3
    const-wide/16 v16, 0x104

    .line 73
    .line 74
    and-long v18, v2, v16

    .line 75
    .line 76
    cmp-long v14, v18, v4

    .line 77
    .line 78
    const/16 v18, 0x1

    .line 79
    .line 80
    const/16 v19, 0x0

    .line 81
    .line 82
    if-eqz v14, :cond_6

    .line 83
    .line 84
    if-nez v6, :cond_4

    .line 85
    .line 86
    move/from16 v20, v18

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_4
    move/from16 v20, v19

    .line 90
    .line 91
    :goto_4
    if-eqz v14, :cond_7

    .line 92
    .line 93
    if-eqz v20, :cond_5

    .line 94
    .line 95
    const-wide/32 v21, 0x40000

    .line 96
    .line 97
    .line 98
    :goto_5
    or-long v2, v2, v21

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_5
    const-wide/32 v21, 0x20000

    .line 102
    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    move/from16 v20, v19

    .line 106
    .line 107
    :cond_7
    :goto_6
    const-wide/16 v21, 0x108

    .line 108
    .line 109
    and-long v23, v2, v21

    .line 110
    .line 111
    cmp-long v14, v23, v4

    .line 112
    .line 113
    const/16 v23, 0x8

    .line 114
    .line 115
    const/16 v24, 0x0

    .line 116
    .line 117
    move-wide/from16 v25, v4

    .line 118
    .line 119
    if-eqz v14, :cond_b

    .line 120
    .line 121
    iget-object v4, v1, Lq8/ya;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 122
    .line 123
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    const v5, 0x7f14024c

    .line 128
    .line 129
    .line 130
    move-wide/from16 v27, v12

    .line 131
    .line 132
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v12

    .line 136
    invoke-virtual {v4, v5, v12}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v4

    .line 140
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    if-eqz v14, :cond_9

    .line 145
    .line 146
    if-eqz v5, :cond_8

    .line 147
    .line 148
    const-wide/16 v12, 0x400

    .line 149
    .line 150
    :goto_7
    or-long/2addr v2, v12

    .line 151
    goto :goto_8

    .line 152
    :cond_8
    const-wide/16 v12, 0x200

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_9
    :goto_8
    if-eqz v5, :cond_a

    .line 156
    .line 157
    move/from16 v5, v23

    .line 158
    .line 159
    goto :goto_9

    .line 160
    :cond_a
    move/from16 v5, v19

    .line 161
    .line 162
    goto :goto_9

    .line 163
    :cond_b
    move-wide/from16 v27, v12

    .line 164
    .line 165
    move/from16 v5, v19

    .line 166
    .line 167
    move-object/from16 v4, v24

    .line 168
    .line 169
    :goto_9
    const-wide/16 v12, 0x120

    .line 170
    .line 171
    and-long v29, v2, v12

    .line 172
    .line 173
    cmp-long v14, v29, v25

    .line 174
    .line 175
    if-eqz v14, :cond_f

    .line 176
    .line 177
    if-nez v9, :cond_c

    .line 178
    .line 179
    goto :goto_a

    .line 180
    :cond_c
    move/from16 v18, v19

    .line 181
    .line 182
    :goto_a
    if-eqz v14, :cond_e

    .line 183
    .line 184
    if-eqz v18, :cond_d

    .line 185
    .line 186
    const-wide/32 v29, 0x10000

    .line 187
    .line 188
    .line 189
    :goto_b
    or-long v2, v2, v29

    .line 190
    .line 191
    goto :goto_c

    .line 192
    :cond_d
    const-wide/32 v29, 0x8000

    .line 193
    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_e
    :goto_c
    if-eqz v18, :cond_f

    .line 197
    .line 198
    const/4 v9, 0x2

    .line 199
    goto :goto_d

    .line 200
    :cond_f
    move/from16 v9, v19

    .line 201
    .line 202
    :goto_d
    const-wide/16 v29, 0x140

    .line 203
    .line 204
    and-long v31, v2, v29

    .line 205
    .line 206
    cmp-long v14, v31, v25

    .line 207
    .line 208
    if-eqz v14, :cond_12

    .line 209
    .line 210
    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 211
    .line 212
    .line 213
    move-result v18

    .line 214
    if-eqz v14, :cond_11

    .line 215
    .line 216
    if-eqz v18, :cond_10

    .line 217
    .line 218
    const-wide/16 v31, 0x4000

    .line 219
    .line 220
    :goto_e
    or-long v2, v2, v31

    .line 221
    .line 222
    goto :goto_f

    .line 223
    :cond_10
    const-wide/16 v31, 0x2000

    .line 224
    .line 225
    goto :goto_e

    .line 226
    :cond_11
    :goto_f
    if-eqz v18, :cond_12

    .line 227
    .line 228
    move/from16 v19, v23

    .line 229
    .line 230
    :cond_12
    move/from16 v14, v19

    .line 231
    .line 232
    const-wide/16 v18, 0x180

    .line 233
    .line 234
    and-long v18, v2, v18

    .line 235
    .line 236
    cmp-long v18, v18, v25

    .line 237
    .line 238
    move-wide/from16 v31, v12

    .line 239
    .line 240
    if-eqz v18, :cond_13

    .line 241
    .line 242
    iget-object v12, v1, Lq8/ya;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 243
    .line 244
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 245
    .line 246
    .line 247
    move-result-object v12

    .line 248
    const v13, 0x7f14024d

    .line 249
    .line 250
    .line 251
    filled-new-array {v11}, [Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v15

    .line 255
    invoke-virtual {v12, v13, v15}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v24

    .line 259
    :cond_13
    move-object/from16 v12, v24

    .line 260
    .line 261
    and-long v15, v2, v16

    .line 262
    .line 263
    cmp-long v13, v15, v25

    .line 264
    .line 265
    if-eqz v13, :cond_15

    .line 266
    .line 267
    if-eqz v20, :cond_14

    .line 268
    .line 269
    iget-object v6, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 270
    .line 271
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 272
    .line 273
    .line 274
    move-result-object v6

    .line 275
    const v15, 0x7f07013a

    .line 276
    .line 277
    .line 278
    invoke-virtual {v6, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 279
    .line 280
    .line 281
    move-result v6

    .line 282
    :goto_10
    move v15, v6

    .line 283
    goto :goto_11

    .line 284
    :cond_14
    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    goto :goto_10

    .line 289
    :cond_15
    const/4 v15, 0x0

    .line 290
    :goto_11
    and-long v16, v2, v29

    .line 291
    .line 292
    cmp-long v6, v16, v25

    .line 293
    .line 294
    if-eqz v6, :cond_16

    .line 295
    .line 296
    iget-object v6, v1, Lq8/ya;->X:Lq8/d7;

    .line 297
    .line 298
    iget-object v6, v6, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 299
    .line 300
    invoke-virtual {v6, v14}, Landroid/view/View;->setVisibility(I)V

    .line 301
    .line 302
    .line 303
    iget-object v6, v1, Lq8/ya;->X:Lq8/d7;

    .line 304
    .line 305
    invoke-virtual {v6, v10}, Lq8/d7;->q0(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    iget-object v6, v1, Lq8/ya;->X:Lq8/d7;

    .line 309
    .line 310
    invoke-virtual {v6, v10}, Lq8/d7;->o0(Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    :cond_16
    const-wide/16 v16, 0x110

    .line 314
    .line 315
    and-long v16, v2, v16

    .line 316
    .line 317
    cmp-long v6, v16, v25

    .line 318
    .line 319
    if-eqz v6, :cond_17

    .line 320
    .line 321
    iget-object v6, v1, Lq8/ya;->X:Lq8/d7;

    .line 322
    .line 323
    invoke-virtual {v6, v8}, Lq8/d7;->p0(I)V

    .line 324
    .line 325
    .line 326
    :cond_17
    const-wide/16 v16, 0x100

    .line 327
    .line 328
    and-long v16, v2, v16

    .line 329
    .line 330
    cmp-long v6, v16, v25

    .line 331
    .line 332
    if-eqz v6, :cond_18

    .line 333
    .line 334
    iget-object v6, v1, Lq8/ya;->X:Lq8/d7;

    .line 335
    .line 336
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 337
    .line 338
    invoke-virtual {v6, v8}, Lq8/d7;->r0(Ljava/lang/Boolean;)V

    .line 339
    .line 340
    .line 341
    iget-object v6, v1, Lq8/ya;->Y:Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 342
    .line 343
    iget-object v8, v1, Lq8/za;->j0:LU8/b;

    .line 344
    .line 345
    invoke-virtual {v6, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 346
    .line 347
    .line 348
    :cond_18
    and-long v16, v2, v31

    .line 349
    .line 350
    cmp-long v6, v16, v25

    .line 351
    .line 352
    if-eqz v6, :cond_19

    .line 353
    .line 354
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 355
    .line 356
    const/16 v8, 0x10

    .line 357
    .line 358
    if-lt v6, v8, :cond_19

    .line 359
    .line 360
    iget-object v6, v1, Lq8/ya;->Y:Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 361
    .line 362
    invoke-virtual {v6, v9}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 363
    .line 364
    .line 365
    :cond_19
    and-long v8, v2, v21

    .line 366
    .line 367
    cmp-long v6, v8, v25

    .line 368
    .line 369
    const/4 v8, 0x4

    .line 370
    if-eqz v6, :cond_1b

    .line 371
    .line 372
    sget v6, Landroidx/databinding/ViewDataBinding;->L:I

    .line 373
    .line 374
    if-lt v6, v8, :cond_1a

    .line 375
    .line 376
    iget-object v6, v1, Lq8/ya;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 377
    .line 378
    invoke-virtual {v6, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 379
    .line 380
    .line 381
    :cond_1a
    iget-object v4, v1, Lq8/ya;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 382
    .line 383
    invoke-static {v4, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 384
    .line 385
    .line 386
    iget-object v4, v1, Lq8/ya;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 387
    .line 388
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 389
    .line 390
    .line 391
    :cond_1b
    if-eqz v18, :cond_1d

    .line 392
    .line 393
    sget v4, Landroidx/databinding/ViewDataBinding;->L:I

    .line 394
    .line 395
    if-lt v4, v8, :cond_1c

    .line 396
    .line 397
    iget-object v4, v1, Lq8/ya;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 398
    .line 399
    invoke-virtual {v4, v12}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 400
    .line 401
    .line 402
    :cond_1c
    iget-object v4, v1, Lq8/ya;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 403
    .line 404
    invoke-static {v4, v11}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 405
    .line 406
    .line 407
    :cond_1d
    if-eqz v13, :cond_1e

    .line 408
    .line 409
    iget-object v4, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 410
    .line 411
    invoke-static {v4, v15}, Lq8/I8;->z(Landroid/view/View;F)V

    .line 412
    .line 413
    .line 414
    iget-object v4, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 415
    .line 416
    invoke-static {v4, v15}, Lq8/I8;->y(Landroid/view/View;F)V

    .line 417
    .line 418
    .line 419
    :cond_1e
    and-long v2, v2, v27

    .line 420
    .line 421
    cmp-long v2, v2, v25

    .line 422
    .line 423
    if-eqz v2, :cond_1f

    .line 424
    .line 425
    iget-object v2, v1, Lq8/za;->i0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 426
    .line 427
    invoke-static {v2, v0}, LI2/f;->c(Landroid/view/View;F)V

    .line 428
    .line 429
    .line 430
    :cond_1f
    iget-object v0, v1, Lq8/ya;->X:Lq8/d7;

    .line 431
    .line 432
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 433
    .line 434
    .line 435
    return-void

    .line 436
    :catchall_0
    move-exception v0

    .line 437
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 438
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/za;->k0:J

    .line 3
    .line 4
    const-wide/16 v2, 0x0

    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return v1

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    iget-object p0, p0, Lq8/ya;->X:Lq8/d7;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0

    .line 27
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/za;->k0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/ya;->X:Lq8/d7;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
.end method

.class public final Lq8/se;
.super Lq8/re;
.source "MusicApp"


# static fields
.field public static final q0:Landroidx/databinding/ViewDataBinding$f;

.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final o0:Lq8/Rd;

.field public p0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/se;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "social_badges"

    .line 11
    .line 12
    const-string v2, "entitled_upcoming_badge"

    .line 13
    .line 14
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const/4 v2, 0x7

    .line 19
    const/16 v3, 0x8

    .line 20
    .line 21
    filled-new-array {v2, v3}, [I

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    const v3, 0x7f0d074f

    .line 26
    .line 27
    .line 28
    const v4, 0x7f0d0217

    .line 29
    .line 30
    .line 31
    filled-new-array {v3, v4}, [I

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x1

    .line 36
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Landroid/util/SparseIntArray;

    .line 40
    .line 41
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lq8/se;->r0:Landroid/util/SparseIntArray;

    .line 45
    .line 46
    const v1, 0x7f0a0712

    .line 47
    .line 48
    .line 49
    const/4 v2, 0x6

    .line 50
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 51
    .line 52
    .line 53
    const v1, 0x7f0a0714

    .line 54
    .line 55
    .line 56
    const/16 v2, 0x9

    .line 57
    .line 58
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 59
    .line 60
    .line 61
    const v1, 0x7f0a0713

    .line 62
    .line 63
    .line 64
    const/16 v2, 0xa

    .line 65
    .line 66
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 13

    .line 1
    sget-object v0, Lq8/se;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/se;->r0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v2, 0xb

    .line 6
    .line 7
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    aget-object v1, v0, v1

    .line 13
    .line 14
    move-object v5, v1

    .line 15
    check-cast v5, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    aget-object v1, v0, v1

    .line 19
    .line 20
    move-object v6, v1

    .line 21
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 22
    .line 23
    const/4 v1, 0x4

    .line 24
    aget-object v1, v0, v1

    .line 25
    .line 26
    move-object v7, v1

    .line 27
    check-cast v7, Landroid/view/View;

    .line 28
    .line 29
    const/4 v1, 0x6

    .line 30
    aget-object v1, v0, v1

    .line 31
    .line 32
    move-object v8, v1

    .line 33
    check-cast v8, Landroid/view/View;

    .line 34
    .line 35
    const/16 v1, 0xa

    .line 36
    .line 37
    aget-object v1, v0, v1

    .line 38
    .line 39
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 40
    .line 41
    const/16 v1, 0x9

    .line 42
    .line 43
    aget-object v1, v0, v1

    .line 44
    .line 45
    check-cast v1, Landroidx/constraintlayout/widget/Guideline;

    .line 46
    .line 47
    const/4 v1, 0x5

    .line 48
    aget-object v1, v0, v1

    .line 49
    .line 50
    move-object v9, v1

    .line 51
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    aget-object v1, v0, v1

    .line 55
    .line 56
    move-object v10, v1

    .line 57
    check-cast v10, Lcom/google/android/material/card/MaterialCardView;

    .line 58
    .line 59
    const/16 v1, 0x8

    .line 60
    .line 61
    aget-object v1, v0, v1

    .line 62
    .line 63
    move-object v11, v1

    .line 64
    check-cast v11, Lq8/D3;

    .line 65
    .line 66
    const/4 v1, 0x3

    .line 67
    aget-object v1, v0, v1

    .line 68
    .line 69
    move-object v12, v1

    .line 70
    check-cast v12, Landroid/view/TextureView;

    .line 71
    .line 72
    move-object v2, p0

    .line 73
    move-object v3, p1

    .line 74
    move-object v4, p2

    .line 75
    invoke-direct/range {v2 .. v12}, Lq8/re;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/apple/android/music/common/CustomImageView;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/material/card/MaterialCardView;Lq8/D3;Landroid/view/TextureView;)V

    .line 76
    .line 77
    .line 78
    const-wide/16 p0, -0x1

    .line 79
    .line 80
    iput-wide p0, v2, Lq8/se;->p0:J

    .line 81
    .line 82
    iget-object p0, v2, Lq8/re;->X:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 83
    .line 84
    const/4 p1, 0x0

    .line 85
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, v2, Lq8/re;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, v2, Lq8/re;->Z:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    const/4 p0, 0x7

    .line 99
    aget-object p0, v0, p0

    .line 100
    .line 101
    check-cast p0, Lq8/Rd;

    .line 102
    .line 103
    iput-object p0, v2, Lq8/se;->o0:Lq8/Rd;

    .line 104
    .line 105
    if-eqz p0, :cond_0

    .line 106
    .line 107
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 108
    .line 109
    :cond_0
    iget-object p0, v2, Lq8/re;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object p0, v2, Lq8/re;->c0:Lcom/google/android/material/card/MaterialCardView;

    .line 115
    .line 116
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    iget-object p0, v2, Lq8/re;->d0:Lq8/D3;

    .line 120
    .line 121
    if-eqz p0, :cond_1

    .line 122
    .line 123
    iput-object v2, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 124
    .line 125
    :cond_1
    iget-object p0, v2, Lq8/re;->e0:Landroid/view/TextureView;

    .line 126
    .line 127
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    const p0, 0x7f0a02dc

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, p0, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v2}, Lq8/se;->x()V

    .line 137
    .line 138
    .line 139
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
    check-cast p3, Lq8/D3;

    .line 5
    .line 6
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/se;->p0:J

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

.method public final j0(ILjava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x1cc

    .line 3
    .line 4
    if-ne v1, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, Lq8/re;->h0:Ljava/lang/String;

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 12
    .line 13
    const-wide/16 v2, 0x2

    .line 14
    .line 15
    or-long/2addr p1, v2

    .line 16
    iput-wide p1, p0, Lq8/se;->p0:J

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
    const/16 v1, 0x29

    .line 30
    .line 31
    if-ne v1, p1, :cond_1

    .line 32
    .line 33
    check-cast p2, Ljava/util/List;

    .line 34
    .line 35
    iput-object p2, p0, Lq8/re;->n0:Ljava/util/List;

    .line 36
    .line 37
    monitor-enter p0

    .line 38
    :try_start_2
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 39
    .line 40
    const-wide/16 v2, 0x4

    .line 41
    .line 42
    or-long/2addr p1, v2

    .line 43
    iput-wide p1, p0, Lq8/se;->p0:J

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
    const/16 v1, 0x71

    .line 57
    .line 58
    if-ne v1, p1, :cond_2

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
    iput-boolean p1, p0, Lq8/re;->k0:Z

    .line 67
    .line 68
    monitor-enter p0

    .line 69
    :try_start_4
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 70
    .line 71
    const-wide/16 v2, 0x8

    .line 72
    .line 73
    or-long/2addr p1, v2

    .line 74
    iput-wide p1, p0, Lq8/se;->p0:J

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
    const/16 v1, 0x1a

    .line 88
    .line 89
    if-ne v1, p1, :cond_3

    .line 90
    .line 91
    check-cast p2, Ljava/lang/String;

    .line 92
    .line 93
    iput-object p2, p0, Lq8/re;->g0:Ljava/lang/String;

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_6
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 97
    .line 98
    const-wide/16 v2, 0x10

    .line 99
    .line 100
    or-long/2addr p1, v2

    .line 101
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 102
    .line 103
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 104
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 108
    .line 109
    .line 110
    return v0

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 113
    throw p1

    .line 114
    :cond_3
    const/16 v1, 0x1c6

    .line 115
    .line 116
    if-ne v1, p1, :cond_4

    .line 117
    .line 118
    check-cast p2, Ljava/lang/String;

    .line 119
    .line 120
    iput-object p2, p0, Lq8/re;->m0:Ljava/lang/String;

    .line 121
    .line 122
    monitor-enter p0

    .line 123
    :try_start_8
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 124
    .line 125
    const-wide/16 v2, 0x20

    .line 126
    .line 127
    or-long/2addr p1, v2

    .line 128
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 129
    .line 130
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 131
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 135
    .line 136
    .line 137
    return v0

    .line 138
    :catchall_4
    move-exception p1

    .line 139
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 140
    throw p1

    .line 141
    :cond_4
    const/16 v1, 0xec

    .line 142
    .line 143
    if-ne v1, p1, :cond_5

    .line 144
    .line 145
    check-cast p2, Ljava/lang/Boolean;

    .line 146
    .line 147
    iput-object p2, p0, Lq8/re;->l0:Ljava/lang/Boolean;

    .line 148
    .line 149
    monitor-enter p0

    .line 150
    :try_start_a
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 151
    .line 152
    const-wide/16 v2, 0x40

    .line 153
    .line 154
    or-long/2addr p1, v2

    .line 155
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 156
    .line 157
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 158
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 162
    .line 163
    .line 164
    return v0

    .line 165
    :catchall_5
    move-exception p1

    .line 166
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 167
    throw p1

    .line 168
    :cond_5
    const/16 v1, 0xbe

    .line 169
    .line 170
    if-ne v1, p1, :cond_6

    .line 171
    .line 172
    check-cast p2, Ljava/lang/String;

    .line 173
    .line 174
    iput-object p2, p0, Lq8/re;->f0:Ljava/lang/String;

    .line 175
    .line 176
    monitor-enter p0

    .line 177
    :try_start_c
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 178
    .line 179
    const-wide/16 v2, 0x80

    .line 180
    .line 181
    or-long/2addr p1, v2

    .line 182
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 183
    .line 184
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 185
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 189
    .line 190
    .line 191
    return v0

    .line 192
    :catchall_6
    move-exception p1

    .line 193
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 194
    throw p1

    .line 195
    :cond_6
    const/16 v1, 0x131

    .line 196
    .line 197
    if-ne v1, p1, :cond_7

    .line 198
    .line 199
    check-cast p2, Ljava/lang/String;

    .line 200
    .line 201
    iput-object p2, p0, Lq8/re;->i0:Ljava/lang/String;

    .line 202
    .line 203
    monitor-enter p0

    .line 204
    :try_start_e
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 205
    .line 206
    const-wide/16 v2, 0x100

    .line 207
    .line 208
    or-long/2addr p1, v2

    .line 209
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 210
    .line 211
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 212
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 216
    .line 217
    .line 218
    return v0

    .line 219
    :catchall_7
    move-exception p1

    .line 220
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 221
    throw p1

    .line 222
    :cond_7
    const/16 v1, 0x83

    .line 223
    .line 224
    if-ne v1, p1, :cond_8

    .line 225
    .line 226
    check-cast p2, Ljava/lang/Integer;

    .line 227
    .line 228
    iput-object p2, p0, Lq8/re;->j0:Ljava/lang/Integer;

    .line 229
    .line 230
    monitor-enter p0

    .line 231
    :try_start_10
    iget-wide p1, p0, Lq8/se;->p0:J

    .line 232
    .line 233
    const-wide/16 v2, 0x200

    .line 234
    .line 235
    or-long/2addr p1, v2

    .line 236
    iput-wide p1, p0, Lq8/se;->p0:J

    .line 237
    .line 238
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    .line 239
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 243
    .line 244
    .line 245
    return v0

    .line 246
    :catchall_8
    move-exception p1

    .line 247
    :try_start_11
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 248
    throw p1

    .line 249
    :cond_8
    const/4 p0, 0x0

    .line 250
    return p0
.end method

.method public final l()V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/se;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/se;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/re;->h0:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/re;->n0:Ljava/util/List;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/re;->k0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/re;->g0:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/re;->m0:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/re;->l0:Ljava/lang/Boolean;

    .line 22
    .line 23
    iget-object v13, v1, Lq8/re;->f0:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v11, v1, Lq8/re;->i0:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v12, v1, Lq8/re;->j0:Ljava/lang/Integer;

    .line 28
    .line 29
    const-wide/16 v22, 0x402

    .line 30
    .line 31
    and-long v14, v2, v22

    .line 32
    .line 33
    cmp-long v14, v14, v4

    .line 34
    .line 35
    move-wide/from16 v24, v4

    .line 36
    .line 37
    if-eqz v14, :cond_2

    .line 38
    .line 39
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v14, :cond_1

    .line 44
    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    const-wide/32 v16, 0x10000

    .line 48
    .line 49
    .line 50
    :goto_0
    or-long v2, v2, v16

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_0
    const-wide/32 v16, 0x8000

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 58
    .line 59
    const/16 v0, 0x8

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    :goto_2
    const-wide/16 v26, 0x508

    .line 64
    .line 65
    and-long v16, v2, v26

    .line 66
    .line 67
    cmp-long v5, v16, v24

    .line 68
    .line 69
    const-wide/32 v16, 0x100000

    .line 70
    .line 71
    .line 72
    if-eqz v5, :cond_4

    .line 73
    .line 74
    if-eqz v5, :cond_4

    .line 75
    .line 76
    if-eqz v7, :cond_3

    .line 77
    .line 78
    or-long v2, v2, v16

    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    const-wide/32 v18, 0x80000

    .line 82
    .line 83
    .line 84
    or-long v2, v2, v18

    .line 85
    .line 86
    :cond_4
    :goto_3
    const-wide/16 v18, 0x410

    .line 87
    .line 88
    and-long v20, v2, v18

    .line 89
    .line 90
    cmp-long v5, v20, v24

    .line 91
    .line 92
    if-eqz v5, :cond_5

    .line 93
    .line 94
    invoke-static {v8}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    goto :goto_4

    .line 99
    :cond_5
    const/4 v5, 0x0

    .line 100
    :goto_4
    const-wide/16 v28, 0x420

    .line 101
    .line 102
    and-long v20, v2, v28

    .line 103
    .line 104
    cmp-long v8, v20, v24

    .line 105
    .line 106
    if-eqz v8, :cond_8

    .line 107
    .line 108
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 109
    .line 110
    .line 111
    move-result v14

    .line 112
    if-eqz v8, :cond_7

    .line 113
    .line 114
    if-eqz v14, :cond_6

    .line 115
    .line 116
    const-wide/16 v20, 0x1000

    .line 117
    .line 118
    :goto_5
    or-long v2, v2, v20

    .line 119
    .line 120
    goto :goto_6

    .line 121
    :cond_6
    const-wide/16 v20, 0x800

    .line 122
    .line 123
    goto :goto_5

    .line 124
    :cond_7
    :goto_6
    if-eqz v14, :cond_8

    .line 125
    .line 126
    const/16 v8, 0x8

    .line 127
    .line 128
    goto :goto_7

    .line 129
    :cond_8
    const/4 v8, 0x0

    .line 130
    :goto_7
    const-wide/16 v20, 0x400

    .line 131
    .line 132
    and-long v30, v2, v20

    .line 133
    .line 134
    cmp-long v14, v30, v24

    .line 135
    .line 136
    const v15, 0x7f050017

    .line 137
    .line 138
    .line 139
    if-eqz v14, :cond_a

    .line 140
    .line 141
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 142
    .line 143
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v4, v15}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 148
    .line 149
    .line 150
    move-result v4

    .line 151
    if-eqz v14, :cond_a

    .line 152
    .line 153
    if-eqz v4, :cond_9

    .line 154
    .line 155
    const-wide/32 v32, 0x404000

    .line 156
    .line 157
    .line 158
    :goto_8
    or-long v2, v2, v32

    .line 159
    .line 160
    goto :goto_9

    .line 161
    :cond_9
    const-wide/32 v32, 0x202000

    .line 162
    .line 163
    .line 164
    goto :goto_8

    .line 165
    :cond_a
    :goto_9
    const-wide/16 v32, 0x440

    .line 166
    .line 167
    and-long v34, v2, v32

    .line 168
    .line 169
    cmp-long v4, v34, v24

    .line 170
    .line 171
    if-eqz v4, :cond_e

    .line 172
    .line 173
    invoke-static {v10}, Landroidx/databinding/ViewDataBinding;->f0(Ljava/lang/Boolean;)Z

    .line 174
    .line 175
    .line 176
    move-result v10

    .line 177
    if-eqz v4, :cond_c

    .line 178
    .line 179
    if-eqz v10, :cond_b

    .line 180
    .line 181
    const-wide/32 v34, 0x40000

    .line 182
    .line 183
    .line 184
    :goto_a
    or-long v2, v2, v34

    .line 185
    .line 186
    goto :goto_b

    .line 187
    :cond_b
    const-wide/32 v34, 0x20000

    .line 188
    .line 189
    .line 190
    goto :goto_a

    .line 191
    :cond_c
    :goto_b
    if-eqz v10, :cond_d

    .line 192
    .line 193
    goto :goto_c

    .line 194
    :cond_d
    const/16 v4, 0x8

    .line 195
    .line 196
    goto :goto_d

    .line 197
    :cond_e
    :goto_c
    const/4 v4, 0x0

    .line 198
    :goto_d
    const-wide/16 v34, 0x680

    .line 199
    .line 200
    and-long v36, v2, v34

    .line 201
    .line 202
    cmp-long v10, v36, v24

    .line 203
    .line 204
    if-eqz v10, :cond_f

    .line 205
    .line 206
    invoke-static {v12}, Landroidx/databinding/ViewDataBinding;->e0(Ljava/lang/Integer;)I

    .line 207
    .line 208
    .line 209
    move-result v10

    .line 210
    goto :goto_e

    .line 211
    :cond_f
    const/4 v10, 0x0

    .line 212
    :goto_e
    const-wide/16 v36, 0x500

    .line 213
    .line 214
    and-long v38, v2, v36

    .line 215
    .line 216
    cmp-long v12, v38, v24

    .line 217
    .line 218
    const-wide/32 v38, 0x8000000

    .line 219
    .line 220
    .line 221
    const-wide/32 v40, 0x10000000

    .line 222
    .line 223
    .line 224
    const/4 v14, 0x1

    .line 225
    if-eqz v12, :cond_16

    .line 226
    .line 227
    if-nez v11, :cond_10

    .line 228
    .line 229
    move/from16 v42, v14

    .line 230
    .line 231
    goto :goto_f

    .line 232
    :cond_10
    const/16 v42, 0x0

    .line 233
    .line 234
    :goto_f
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 235
    .line 236
    .line 237
    move-result v43

    .line 238
    if-eqz v12, :cond_12

    .line 239
    .line 240
    if-eqz v42, :cond_11

    .line 241
    .line 242
    const-wide/32 v44, 0x1000000

    .line 243
    .line 244
    .line 245
    :goto_10
    or-long v2, v2, v44

    .line 246
    .line 247
    goto :goto_11

    .line 248
    :cond_11
    const-wide/32 v44, 0x800000

    .line 249
    .line 250
    .line 251
    goto :goto_10

    .line 252
    :cond_12
    :goto_11
    and-long v44, v2, v36

    .line 253
    .line 254
    cmp-long v12, v44, v24

    .line 255
    .line 256
    if-eqz v12, :cond_14

    .line 257
    .line 258
    if-eqz v43, :cond_13

    .line 259
    .line 260
    or-long v2, v2, v40

    .line 261
    .line 262
    goto :goto_12

    .line 263
    :cond_13
    or-long v2, v2, v38

    .line 264
    .line 265
    :cond_14
    :goto_12
    if-eqz v43, :cond_15

    .line 266
    .line 267
    const/16 v12, 0x8

    .line 268
    .line 269
    goto :goto_13

    .line 270
    :cond_15
    const/4 v12, 0x0

    .line 271
    goto :goto_13

    .line 272
    :cond_16
    const/4 v12, 0x0

    .line 273
    const/16 v42, 0x0

    .line 274
    .line 275
    :goto_13
    const-wide/32 v43, 0x900000

    .line 276
    .line 277
    .line 278
    and-long v43, v2, v43

    .line 279
    .line 280
    cmp-long v43, v43, v24

    .line 281
    .line 282
    if-eqz v43, :cond_19

    .line 283
    .line 284
    and-long v16, v2, v16

    .line 285
    .line 286
    cmp-long v16, v16, v24

    .line 287
    .line 288
    if-eqz v16, :cond_19

    .line 289
    .line 290
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 291
    .line 292
    .line 293
    move-result v16

    .line 294
    and-long v43, v2, v36

    .line 295
    .line 296
    cmp-long v17, v43, v24

    .line 297
    .line 298
    if-eqz v17, :cond_18

    .line 299
    .line 300
    if-eqz v16, :cond_17

    .line 301
    .line 302
    or-long v2, v2, v40

    .line 303
    .line 304
    goto :goto_14

    .line 305
    :cond_17
    or-long v2, v2, v38

    .line 306
    .line 307
    :cond_18
    :goto_14
    xor-int/lit8 v14, v16, 0x1

    .line 308
    .line 309
    goto :goto_15

    .line 310
    :cond_19
    const/4 v14, 0x0

    .line 311
    :goto_15
    and-long v16, v2, v26

    .line 312
    .line 313
    cmp-long v16, v16, v24

    .line 314
    .line 315
    if-eqz v16, :cond_1e

    .line 316
    .line 317
    if-eqz v7, :cond_1a

    .line 318
    .line 319
    goto :goto_16

    .line 320
    :cond_1a
    const/4 v14, 0x0

    .line 321
    :goto_16
    if-eqz v16, :cond_1c

    .line 322
    .line 323
    if-eqz v14, :cond_1b

    .line 324
    .line 325
    const-wide/32 v16, 0x4000000

    .line 326
    .line 327
    .line 328
    :goto_17
    or-long v2, v2, v16

    .line 329
    .line 330
    goto :goto_18

    .line 331
    :cond_1b
    const-wide/32 v16, 0x2000000

    .line 332
    .line 333
    .line 334
    goto :goto_17

    .line 335
    :cond_1c
    :goto_18
    if-eqz v14, :cond_1d

    .line 336
    .line 337
    const/16 v30, 0x0

    .line 338
    .line 339
    goto :goto_19

    .line 340
    :cond_1d
    const/16 v30, 0x8

    .line 341
    .line 342
    :goto_19
    move/from16 v7, v30

    .line 343
    .line 344
    goto :goto_1a

    .line 345
    :cond_1e
    const/4 v7, 0x0

    .line 346
    :goto_1a
    and-long v16, v2, v36

    .line 347
    .line 348
    cmp-long v30, v16, v24

    .line 349
    .line 350
    if-eqz v30, :cond_20

    .line 351
    .line 352
    if-eqz v42, :cond_1f

    .line 353
    .line 354
    const-string v11, ""

    .line 355
    .line 356
    :cond_1f
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 357
    .line 358
    .line 359
    move-result-object v11

    .line 360
    goto :goto_1b

    .line 361
    :cond_20
    const/4 v11, 0x0

    .line 362
    :goto_1b
    and-long v16, v2, v18

    .line 363
    .line 364
    cmp-long v14, v16, v24

    .line 365
    .line 366
    if-eqz v14, :cond_21

    .line 367
    .line 368
    iget-object v14, v1, Lq8/re;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 369
    .line 370
    new-instance v15, Landroid/graphics/drawable/ColorDrawable;

    .line 371
    .line 372
    invoke-direct {v15, v5}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v14, v15}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 376
    .line 377
    .line 378
    :cond_21
    and-long v14, v2, v20

    .line 379
    .line 380
    cmp-long v5, v14, v24

    .line 381
    .line 382
    if-eqz v5, :cond_24

    .line 383
    .line 384
    iget-object v5, v1, Lq8/re;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 385
    .line 386
    const/4 v14, 0x0

    .line 387
    invoke-virtual {v5, v14}, Lcom/apple/android/music/common/CustomImageView;->setDefaultBackgroundVisible(Z)V

    .line 388
    .line 389
    .line 390
    iget-object v5, v1, Lq8/se;->o0:Lq8/Rd;

    .line 391
    .line 392
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 393
    .line 394
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 395
    .line 396
    .line 397
    move-result-object v15

    .line 398
    const v14, 0x7f050017

    .line 399
    .line 400
    .line 401
    invoke-virtual {v15, v14}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 402
    .line 403
    .line 404
    move-result v15

    .line 405
    if-eqz v15, :cond_22

    .line 406
    .line 407
    const v15, 0x7f0a084c

    .line 408
    .line 409
    .line 410
    goto :goto_1c

    .line 411
    :cond_22
    const/4 v15, -0x1

    .line 412
    :goto_1c
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 413
    .line 414
    .line 415
    move-result-object v15

    .line 416
    invoke-virtual {v5, v15}, Lq8/Rd;->p0(Ljava/lang/Integer;)V

    .line 417
    .line 418
    .line 419
    iget-object v5, v1, Lq8/se;->o0:Lq8/Rd;

    .line 420
    .line 421
    iget-object v15, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 422
    .line 423
    invoke-virtual {v15}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 424
    .line 425
    .line 426
    move-result-object v15

    .line 427
    const v14, 0x7f050017

    .line 428
    .line 429
    .line 430
    invoke-virtual {v15, v14}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 431
    .line 432
    .line 433
    move-result v14

    .line 434
    if-eqz v14, :cond_23

    .line 435
    .line 436
    const/16 v31, -0x1

    .line 437
    .line 438
    goto :goto_1d

    .line 439
    :cond_23
    const/16 v31, 0x0

    .line 440
    .line 441
    :goto_1d
    invoke-static/range {v31 .. v31}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 442
    .line 443
    .line 444
    move-result-object v14

    .line 445
    invoke-virtual {v5, v14}, Lq8/Rd;->o0(Ljava/lang/Integer;)V

    .line 446
    .line 447
    .line 448
    :cond_24
    and-long v14, v2, v34

    .line 449
    .line 450
    cmp-long v5, v14, v24

    .line 451
    .line 452
    if-eqz v5, :cond_25

    .line 453
    .line 454
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 455
    .line 456
    check-cast v5, Lq8/w0;

    .line 457
    .line 458
    move/from16 v31, v12

    .line 459
    .line 460
    iget-object v12, v1, Lq8/re;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 461
    .line 462
    sget-object v17, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 463
    .line 464
    sget-object v18, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 465
    .line 466
    const/16 v16, 0x0

    .line 467
    .line 468
    const/16 v19, 0x0

    .line 469
    .line 470
    const/4 v14, 0x0

    .line 471
    const/4 v15, 0x0

    .line 472
    const/16 v21, 0x0

    .line 473
    .line 474
    move/from16 v20, v10

    .line 475
    .line 476
    move-object v10, v11

    .line 477
    move-object v11, v5

    .line 478
    move/from16 v5, v31

    .line 479
    .line 480
    invoke-static/range {v11 .. v21}, Lq8/G0;->n(Lq8/w0;Landroid/view/View;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;ZLj7/a;Lcom/apple/android/music/i0;Ljava/lang/Integer;IZ)V

    .line 481
    .line 482
    .line 483
    goto :goto_1e

    .line 484
    :cond_25
    move-object v10, v11

    .line 485
    move v5, v12

    .line 486
    :goto_1e
    and-long v11, v2, v26

    .line 487
    .line 488
    cmp-long v11, v11, v24

    .line 489
    .line 490
    if-eqz v11, :cond_26

    .line 491
    .line 492
    iget-object v11, v1, Lq8/re;->Z:Landroid/view/View;

    .line 493
    .line 494
    invoke-virtual {v11, v7}, Landroid/view/View;->setVisibility(I)V

    .line 495
    .line 496
    .line 497
    :cond_26
    and-long v11, v2, v32

    .line 498
    .line 499
    cmp-long v7, v11, v24

    .line 500
    .line 501
    if-eqz v7, :cond_27

    .line 502
    .line 503
    iget-object v7, v1, Lq8/re;->a0:Landroid/view/View;

    .line 504
    .line 505
    invoke-virtual {v7, v4}, Landroid/view/View;->setVisibility(I)V

    .line 506
    .line 507
    .line 508
    :cond_27
    const-wide/16 v11, 0x404

    .line 509
    .line 510
    and-long/2addr v11, v2

    .line 511
    cmp-long v4, v11, v24

    .line 512
    .line 513
    if-eqz v4, :cond_28

    .line 514
    .line 515
    iget-object v4, v1, Lq8/se;->o0:Lq8/Rd;

    .line 516
    .line 517
    invoke-virtual {v4, v6}, Lq8/Rd;->q0(Ljava/util/List;)V

    .line 518
    .line 519
    .line 520
    :cond_28
    if-eqz v30, :cond_29

    .line 521
    .line 522
    iget-object v4, v1, Lq8/re;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 523
    .line 524
    invoke-static {v4, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 525
    .line 526
    .line 527
    iget-object v4, v1, Lq8/re;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 528
    .line 529
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 530
    .line 531
    .line 532
    :cond_29
    and-long v4, v2, v28

    .line 533
    .line 534
    cmp-long v4, v4, v24

    .line 535
    .line 536
    if-eqz v4, :cond_2a

    .line 537
    .line 538
    iget-object v4, v1, Lq8/re;->d0:Lq8/D3;

    .line 539
    .line 540
    invoke-virtual {v4, v9}, Lq8/D3;->o0(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    iget-object v4, v1, Lq8/re;->d0:Lq8/D3;

    .line 544
    .line 545
    iget-object v4, v4, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 546
    .line 547
    invoke-virtual {v4, v8}, Landroid/view/View;->setVisibility(I)V

    .line 548
    .line 549
    .line 550
    :cond_2a
    and-long v2, v2, v22

    .line 551
    .line 552
    cmp-long v2, v2, v24

    .line 553
    .line 554
    if-eqz v2, :cond_2b

    .line 555
    .line 556
    iget-object v2, v1, Lq8/re;->e0:Landroid/view/TextureView;

    .line 557
    .line 558
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 559
    .line 560
    .line 561
    :cond_2b
    iget-object v0, v1, Lq8/se;->o0:Lq8/Rd;

    .line 562
    .line 563
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 564
    .line 565
    .line 566
    iget-object v0, v1, Lq8/re;->d0:Lq8/D3;

    .line 567
    .line 568
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 569
    .line 570
    .line 571
    return-void

    .line 572
    :catchall_0
    move-exception v0

    .line 573
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 574
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/se;->p0:J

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
    iget-object v0, p0, Lq8/se;->o0:Lq8/Rd;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    return v1

    .line 25
    :cond_1
    iget-object p0, p0, Lq8/re;->d0:Lq8/D3;

    .line 26
    .line 27
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0

    .line 36
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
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
    iput-wide v0, p0, Lq8/se;->p0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/se;->o0:Lq8/Rd;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/re;->d0:Lq8/D3;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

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
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

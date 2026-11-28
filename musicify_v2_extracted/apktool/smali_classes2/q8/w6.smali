.class public final Lq8/w6;
.super Lq8/v6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final q0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final h0:Lq8/Oc;

.field public final i0:Lcom/apple/android/music/common/views/TintableImageView;

.field public final j0:Lq8/Qc;

.field public final k0:Lcom/apple/android/music/common/PageHeaderActionButton;

.field public final l0:LU8/b;

.field public final m0:LU8/b;

.field public final n0:LU8/b;

.field public final o0:LU8/b;

.field public p0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xd

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/w6;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "shows_bookmark_bar"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/16 v2, 0xb

    .line 17
    .line 18
    filled-new-array {v2}, [I

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const v3, 0x7f0d072d

    .line 23
    .line 24
    .line 25
    filled-new-array {v3}, [I

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    const-string v1, "shows_header_page_bottom"

    .line 34
    .line 35
    filled-new-array {v1}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/16 v2, 0xc

    .line 40
    .line 41
    filled-new-array {v2}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0d072e

    .line 46
    .line 47
    .line 48
    filled-new-array {v3}, [I

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    const/4 v4, 0x4

    .line 53
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/w6;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    const/16 v1, 0xd

    .line 6
    .line 7
    const/4 v11, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v0, v11}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    const/4 v0, 0x7

    .line 15
    aget-object v0, v12, v0

    .line 16
    .line 17
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    aget-object v1, v12, v1

    .line 21
    .line 22
    move-object v4, v1

    .line 23
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 24
    .line 25
    const/4 v13, 0x1

    .line 26
    aget-object v1, v12, v13

    .line 27
    .line 28
    move-object v5, v1

    .line 29
    check-cast v5, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    const/4 v1, 0x6

    .line 32
    aget-object v1, v12, v1

    .line 33
    .line 34
    move-object v6, v1

    .line 35
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    aget-object v1, v12, v1

    .line 39
    .line 40
    move-object v7, v1

    .line 41
    check-cast v7, Landroid/view/View;

    .line 42
    .line 43
    const/4 v14, 0x2

    .line 44
    aget-object v1, v12, v14

    .line 45
    .line 46
    move-object v8, v1

    .line 47
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 48
    .line 49
    const/4 v15, 0x3

    .line 50
    aget-object v1, v12, v15

    .line 51
    .line 52
    move-object v9, v1

    .line 53
    check-cast v9, Landroid/widget/ImageView;

    .line 54
    .line 55
    const/16 v1, 0x8

    .line 56
    .line 57
    aget-object v1, v12, v1

    .line 58
    .line 59
    move-object v10, v1

    .line 60
    check-cast v10, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 61
    .line 62
    move-object v1, v3

    .line 63
    move-object v3, v0

    .line 64
    move-object/from16 v0, p0

    .line 65
    .line 66
    invoke-direct/range {v0 .. v10}, Lq8/v6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V

    .line 67
    .line 68
    .line 69
    const-wide/16 v3, -0x1

    .line 70
    .line 71
    iput-wide v3, v0, Lq8/w6;->p0:J

    .line 72
    .line 73
    iget-object v1, v0, Lq8/v6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object v1, v0, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 79
    .line 80
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, Lq8/v6;->Z:Landroid/widget/FrameLayout;

    .line 84
    .line 85
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    iget-object v1, v0, Lq8/v6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 89
    .line 90
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, Lq8/v6;->b0:Landroid/view/View;

    .line 94
    .line 95
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    iget-object v1, v0, Lq8/v6;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 99
    .line 100
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    iget-object v1, v0, Lq8/v6;->d0:Landroid/widget/ImageView;

    .line 104
    .line 105
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    const/16 v1, 0xb

    .line 109
    .line 110
    aget-object v1, v12, v1

    .line 111
    .line 112
    check-cast v1, Lq8/Oc;

    .line 113
    .line 114
    iput-object v1, v0, Lq8/w6;->h0:Lq8/Oc;

    .line 115
    .line 116
    if-eqz v1, :cond_0

    .line 117
    .line 118
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 119
    .line 120
    :cond_0
    const/16 v1, 0xa

    .line 121
    .line 122
    aget-object v1, v12, v1

    .line 123
    .line 124
    check-cast v1, Lcom/apple/android/music/common/views/TintableImageView;

    .line 125
    .line 126
    iput-object v1, v0, Lq8/w6;->i0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 127
    .line 128
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    const/4 v1, 0x4

    .line 132
    aget-object v3, v12, v1

    .line 133
    .line 134
    check-cast v3, Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-virtual {v3, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    const/16 v3, 0xc

    .line 140
    .line 141
    aget-object v3, v12, v3

    .line 142
    .line 143
    check-cast v3, Lq8/Qc;

    .line 144
    .line 145
    iput-object v3, v0, Lq8/w6;->j0:Lq8/Qc;

    .line 146
    .line 147
    if-eqz v3, :cond_1

    .line 148
    .line 149
    iput-object v0, v3, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 150
    .line 151
    :cond_1
    const/16 v3, 0x9

    .line 152
    .line 153
    aget-object v3, v12, v3

    .line 154
    .line 155
    check-cast v3, Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 156
    .line 157
    iput-object v3, v0, Lq8/w6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 158
    .line 159
    invoke-virtual {v3, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    iget-object v3, v0, Lq8/v6;->e0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 163
    .line 164
    invoke-virtual {v3, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    const v3, 0x7f0a02dc

    .line 168
    .line 169
    .line 170
    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v2, LU8/b;

    .line 174
    .line 175
    invoke-direct {v2, v0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 176
    .line 177
    .line 178
    iput-object v2, v0, Lq8/w6;->l0:LU8/b;

    .line 179
    .line 180
    new-instance v2, LU8/b;

    .line 181
    .line 182
    invoke-direct {v2, v0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 183
    .line 184
    .line 185
    iput-object v2, v0, Lq8/w6;->m0:LU8/b;

    .line 186
    .line 187
    new-instance v2, LU8/b;

    .line 188
    .line 189
    invoke-direct {v2, v0, v15}, LU8/b;-><init>(LU8/b$a;I)V

    .line 190
    .line 191
    .line 192
    iput-object v2, v0, Lq8/w6;->n0:LU8/b;

    .line 193
    .line 194
    new-instance v2, LU8/b;

    .line 195
    .line 196
    invoke-direct {v2, v0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 197
    .line 198
    .line 199
    iput-object v2, v0, Lq8/w6;->o0:LU8/b;

    .line 200
    .line 201
    invoke-virtual {v0}, Lq8/w6;->x()V

    .line 202
    .line 203
    .line 204
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    if-eq p1, v0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/TvEpisode;

    .line 8
    .line 9
    if-nez p2, :cond_3

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/w6;->p0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/w6;->p0:J

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return v0

    .line 21
    :catchall_0
    move-exception p1

    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw p1

    .line 24
    :cond_1
    check-cast p3, Lcom/apple/android/music/model/BaseShow;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/w6;->p0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/w6;->p0:J

    .line 35
    .line 36
    monitor-exit p0

    .line 37
    return v0

    .line 38
    :catchall_1
    move-exception p1

    .line 39
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw p1

    .line 41
    :cond_2
    const/16 p1, 0xbe

    .line 42
    .line 43
    if-ne p2, p1, :cond_3

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/w6;->p0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x20

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/w6;->p0:J

    .line 52
    .line 53
    monitor-exit p0

    .line 54
    return v0

    .line 55
    :catchall_2
    move-exception p1

    .line 56
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 57
    throw p1

    .line 58
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 59
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p2, v0, :cond_3

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x4

    .line 11
    if-eq p2, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 15
    .line 16
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 17
    .line 18
    if-eqz p2, :cond_4

    .line 19
    .line 20
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->f(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 25
    .line 26
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 27
    .line 28
    if-eqz p2, :cond_4

    .line 29
    .line 30
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_2
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 35
    .line 36
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 37
    .line 38
    if-eqz p2, :cond_4

    .line 39
    .line 40
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 45
    .line 46
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 47
    .line 48
    if-eqz p2, :cond_4

    .line 49
    .line 50
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 51
    .line 52
    .line 53
    :cond_4
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/16 v2, 0x5c

    .line 4
    .line 5
    if-ne v2, p1, :cond_0

    .line 6
    .line 7
    check-cast p2, Lcom/apple/android/music/model/BaseShow;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 10
    .line 11
    .line 12
    iput-object p2, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/w6;->p0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/w6;->p0:J

    .line 21
    .line 22
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 27
    .line 28
    .line 29
    return v1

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
    const/16 v2, 0xdb

    .line 34
    .line 35
    if-ne v2, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    return v1

    .line 43
    :cond_1
    const/16 v2, 0x150

    .line 44
    .line 45
    if-ne v2, p1, :cond_2

    .line 46
    .line 47
    check-cast p2, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    return v1

    .line 53
    :cond_2
    const/16 v2, 0x5f

    .line 54
    .line 55
    if-ne v2, p1, :cond_3

    .line 56
    .line 57
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 58
    .line 59
    iput-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 60
    .line 61
    monitor-enter p0

    .line 62
    :try_start_2
    iget-wide p1, p0, Lq8/w6;->p0:J

    .line 63
    .line 64
    const-wide/16 v3, 0x10

    .line 65
    .line 66
    or-long/2addr p1, v3

    .line 67
    iput-wide p1, p0, Lq8/w6;->p0:J

    .line 68
    .line 69
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 70
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 74
    .line 75
    .line 76
    return v1

    .line 77
    :catchall_1
    move-exception p1

    .line 78
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 79
    throw p1

    .line 80
    :cond_3
    return v0
.end method

.method public final l()V
    .locals 44

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/w6;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/w6;->p0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v7, v1, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 12
    .line 13
    const-wide/16 v8, 0x63

    .line 14
    .line 15
    and-long/2addr v8, v2

    .line 16
    cmp-long v0, v8, v4

    .line 17
    .line 18
    const-wide/16 v10, 0x100

    .line 19
    .line 20
    const-wide/16 v12, 0x61

    .line 21
    .line 22
    const-wide/32 v14, 0x10000

    .line 23
    .line 24
    .line 25
    const-wide/16 v16, 0x43

    .line 26
    .line 27
    const-wide/16 v18, 0x41

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    const/16 v20, 0x0

    .line 31
    .line 32
    const/16 v21, 0x0

    .line 33
    .line 34
    if-eqz v0, :cond_17

    .line 35
    .line 36
    and-long v22, v2, v18

    .line 37
    .line 38
    cmp-long v0, v22, v4

    .line 39
    .line 40
    if-eqz v0, :cond_c

    .line 41
    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    invoke-virtual {v7}, Lcom/apple/android/music/model/BasePlaybackItem;->getArtistName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v22

    .line 48
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->getDescription()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v23

    .line 52
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->getExtraInfo()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v24

    .line 56
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v25

    .line 60
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v26

    .line 64
    goto :goto_0

    .line 65
    :cond_0
    move-object/from16 v22, v20

    .line 66
    .line 67
    move-object/from16 v23, v22

    .line 68
    .line 69
    move-object/from16 v24, v23

    .line 70
    .line 71
    move-object/from16 v25, v24

    .line 72
    .line 73
    move-object/from16 v26, v25

    .line 74
    .line 75
    :goto_0
    if-nez v23, :cond_1

    .line 76
    .line 77
    move/from16 v27, v6

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    move/from16 v27, v21

    .line 81
    .line 82
    :goto_1
    if-nez v24, :cond_2

    .line 83
    .line 84
    move/from16 v28, v6

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_2
    move/from16 v28, v21

    .line 88
    .line 89
    :goto_2
    if-nez v26, :cond_3

    .line 90
    .line 91
    move/from16 v26, v6

    .line 92
    .line 93
    goto :goto_3

    .line 94
    :cond_3
    move/from16 v26, v21

    .line 95
    .line 96
    :goto_3
    if-eqz v0, :cond_5

    .line 97
    .line 98
    if-eqz v27, :cond_4

    .line 99
    .line 100
    const-wide/16 v29, 0x400

    .line 101
    .line 102
    :goto_4
    or-long v2, v2, v29

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_4
    const-wide/16 v29, 0x200

    .line 106
    .line 107
    goto :goto_4

    .line 108
    :cond_5
    :goto_5
    and-long v29, v2, v18

    .line 109
    .line 110
    cmp-long v0, v29, v4

    .line 111
    .line 112
    if-eqz v0, :cond_7

    .line 113
    .line 114
    if-eqz v28, :cond_6

    .line 115
    .line 116
    const-wide/16 v29, 0x1000

    .line 117
    .line 118
    :goto_6
    or-long v2, v2, v29

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_6
    const-wide/16 v29, 0x800

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_7
    :goto_7
    and-long v29, v2, v18

    .line 125
    .line 126
    cmp-long v0, v29, v4

    .line 127
    .line 128
    if-eqz v0, :cond_9

    .line 129
    .line 130
    if-eqz v26, :cond_8

    .line 131
    .line 132
    const-wide/32 v29, 0x40000

    .line 133
    .line 134
    .line 135
    :goto_8
    or-long v2, v2, v29

    .line 136
    .line 137
    goto :goto_9

    .line 138
    :cond_8
    const-wide/32 v29, 0x20000

    .line 139
    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_9
    :goto_9
    const/16 v0, 0x8

    .line 143
    .line 144
    if-eqz v28, :cond_a

    .line 145
    .line 146
    move/from16 v28, v0

    .line 147
    .line 148
    goto :goto_a

    .line 149
    :cond_a
    move/from16 v28, v21

    .line 150
    .line 151
    :goto_a
    if-eqz v26, :cond_b

    .line 152
    .line 153
    goto :goto_b

    .line 154
    :cond_b
    move/from16 v0, v21

    .line 155
    .line 156
    goto :goto_b

    .line 157
    :cond_c
    move-object/from16 v22, v20

    .line 158
    .line 159
    move-object/from16 v23, v22

    .line 160
    .line 161
    move-object/from16 v24, v23

    .line 162
    .line 163
    move-object/from16 v25, v24

    .line 164
    .line 165
    move/from16 v0, v21

    .line 166
    .line 167
    move/from16 v27, v0

    .line 168
    .line 169
    move/from16 v28, v27

    .line 170
    .line 171
    :goto_b
    and-long v29, v2, v16

    .line 172
    .line 173
    cmp-long v26, v29, v4

    .line 174
    .line 175
    if-eqz v26, :cond_10

    .line 176
    .line 177
    if-eqz v7, :cond_d

    .line 178
    .line 179
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 180
    .line 181
    .line 182
    move-result v29

    .line 183
    move-wide/from16 v42, v4

    .line 184
    .line 185
    move/from16 v4, v29

    .line 186
    .line 187
    move-wide/from16 v29, v42

    .line 188
    .line 189
    goto :goto_c

    .line 190
    :cond_d
    move-wide/from16 v29, v4

    .line 191
    .line 192
    move/from16 v4, v21

    .line 193
    .line 194
    :goto_c
    const/16 v5, 0x1b

    .line 195
    .line 196
    if-ne v4, v5, :cond_e

    .line 197
    .line 198
    move v4, v6

    .line 199
    goto :goto_d

    .line 200
    :cond_e
    move/from16 v4, v21

    .line 201
    .line 202
    :goto_d
    if-eqz v26, :cond_11

    .line 203
    .line 204
    if-eqz v4, :cond_f

    .line 205
    .line 206
    or-long/2addr v2, v14

    .line 207
    goto :goto_e

    .line 208
    :cond_f
    const-wide/32 v31, 0x8000

    .line 209
    .line 210
    .line 211
    or-long v2, v2, v31

    .line 212
    .line 213
    goto :goto_e

    .line 214
    :cond_10
    move-wide/from16 v29, v4

    .line 215
    .line 216
    move/from16 v4, v21

    .line 217
    .line 218
    :cond_11
    :goto_e
    and-long v31, v2, v12

    .line 219
    .line 220
    cmp-long v5, v31, v29

    .line 221
    .line 222
    if-eqz v5, :cond_16

    .line 223
    .line 224
    if-eqz v7, :cond_12

    .line 225
    .line 226
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 227
    .line 228
    .line 229
    move-result v26

    .line 230
    move/from16 v8, v26

    .line 231
    .line 232
    :goto_f
    const-wide/16 v31, 0x80

    .line 233
    .line 234
    goto :goto_10

    .line 235
    :cond_12
    move/from16 v8, v21

    .line 236
    .line 237
    goto :goto_f

    .line 238
    :goto_10
    const/16 v9, 0x1e

    .line 239
    .line 240
    if-ne v8, v9, :cond_13

    .line 241
    .line 242
    move v8, v6

    .line 243
    goto :goto_11

    .line 244
    :cond_13
    move/from16 v8, v21

    .line 245
    .line 246
    :goto_11
    if-eqz v5, :cond_14

    .line 247
    .line 248
    if-eqz v8, :cond_15

    .line 249
    .line 250
    or-long/2addr v2, v10

    .line 251
    :cond_14
    :goto_12
    move-object/from16 v5, v22

    .line 252
    .line 253
    move-object/from16 v9, v24

    .line 254
    .line 255
    move-wide/from16 v42, v10

    .line 256
    .line 257
    move-object/from16 v10, v25

    .line 258
    .line 259
    move-wide/from16 v24, v42

    .line 260
    .line 261
    move/from16 v11, v28

    .line 262
    .line 263
    goto :goto_13

    .line 264
    :cond_15
    or-long v2, v2, v31

    .line 265
    .line 266
    goto :goto_12

    .line 267
    :cond_16
    const-wide/16 v31, 0x80

    .line 268
    .line 269
    move/from16 v8, v21

    .line 270
    .line 271
    goto :goto_12

    .line 272
    :cond_17
    move-wide/from16 v29, v4

    .line 273
    .line 274
    const-wide/16 v31, 0x80

    .line 275
    .line 276
    move-wide/from16 v24, v10

    .line 277
    .line 278
    move-object/from16 v5, v20

    .line 279
    .line 280
    move-object v9, v5

    .line 281
    move-object v10, v9

    .line 282
    move-object/from16 v23, v10

    .line 283
    .line 284
    move/from16 v0, v21

    .line 285
    .line 286
    move v4, v0

    .line 287
    move v8, v4

    .line 288
    move v11, v8

    .line 289
    move/from16 v27, v11

    .line 290
    .line 291
    :goto_13
    and-long v24, v2, v24

    .line 292
    .line 293
    cmp-long v22, v24, v29

    .line 294
    .line 295
    if-eqz v22, :cond_18

    .line 296
    .line 297
    if-eqz v7, :cond_18

    .line 298
    .line 299
    move-wide/from16 v24, v12

    .line 300
    .line 301
    const-string v12, "subscriptionCover"

    .line 302
    .line 303
    const-string v13, "subscriptionHero"

    .line 304
    .line 305
    filled-new-array {v12, v13}, [Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v12

    .line 309
    invoke-virtual {v7, v12}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v12

    .line 313
    goto :goto_14

    .line 314
    :cond_18
    move-wide/from16 v24, v12

    .line 315
    .line 316
    move-object/from16 v12, v20

    .line 317
    .line 318
    :goto_14
    and-long v33, v2, v18

    .line 319
    .line 320
    cmp-long v13, v33, v29

    .line 321
    .line 322
    if-eqz v13, :cond_19

    .line 323
    .line 324
    if-eqz v27, :cond_1a

    .line 325
    .line 326
    const-string v23, ""

    .line 327
    .line 328
    goto :goto_15

    .line 329
    :cond_19
    move-object/from16 v23, v20

    .line 330
    .line 331
    :cond_1a
    :goto_15
    and-long v26, v2, v31

    .line 332
    .line 333
    cmp-long v13, v26, v29

    .line 334
    .line 335
    if-eqz v13, :cond_1b

    .line 336
    .line 337
    if-eqz v7, :cond_1b

    .line 338
    .line 339
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 340
    .line 341
    .line 342
    move-result-object v13

    .line 343
    goto :goto_16

    .line 344
    :cond_1b
    move-object/from16 v13, v20

    .line 345
    .line 346
    :goto_16
    and-long/2addr v14, v2

    .line 347
    cmp-long v14, v14, v29

    .line 348
    .line 349
    if-eqz v14, :cond_21

    .line 350
    .line 351
    if-eqz v7, :cond_1c

    .line 352
    .line 353
    move-object v15, v7

    .line 354
    check-cast v15, Lcom/apple/android/music/model/TvEpisode;

    .line 355
    .line 356
    goto :goto_17

    .line 357
    :cond_1c
    move-object/from16 v15, v20

    .line 358
    .line 359
    :goto_17
    invoke-virtual {v1, v6, v15}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 360
    .line 361
    .line 362
    if-eqz v15, :cond_1d

    .line 363
    .line 364
    invoke-virtual {v15}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 365
    .line 366
    .line 367
    move-result-object v15

    .line 368
    goto :goto_18

    .line 369
    :cond_1d
    move-object/from16 v15, v20

    .line 370
    .line 371
    :goto_18
    sget-object v6, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->TRAILER:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 372
    .line 373
    if-ne v15, v6, :cond_1e

    .line 374
    .line 375
    const/4 v6, 0x1

    .line 376
    goto :goto_19

    .line 377
    :cond_1e
    move/from16 v6, v21

    .line 378
    .line 379
    :goto_19
    if-eqz v14, :cond_20

    .line 380
    .line 381
    if-eqz v6, :cond_1f

    .line 382
    .line 383
    const-wide/16 v14, 0x4000

    .line 384
    .line 385
    :goto_1a
    or-long/2addr v2, v14

    .line 386
    goto :goto_1b

    .line 387
    :cond_1f
    const-wide/16 v14, 0x2000

    .line 388
    .line 389
    goto :goto_1a

    .line 390
    :cond_20
    :goto_1b
    if-eqz v6, :cond_21

    .line 391
    .line 392
    const/4 v6, 0x4

    .line 393
    goto :goto_1c

    .line 394
    :cond_21
    move/from16 v6, v21

    .line 395
    .line 396
    :goto_1c
    and-long v14, v2, v24

    .line 397
    .line 398
    cmp-long v22, v14, v29

    .line 399
    .line 400
    if-eqz v22, :cond_23

    .line 401
    .line 402
    if-eqz v8, :cond_22

    .line 403
    .line 404
    move-object/from16 v20, v12

    .line 405
    .line 406
    goto :goto_1d

    .line 407
    :cond_22
    move-object/from16 v20, v13

    .line 408
    .line 409
    :cond_23
    :goto_1d
    move-object/from16 v33, v20

    .line 410
    .line 411
    and-long v12, v2, v16

    .line 412
    .line 413
    cmp-long v17, v12, v29

    .line 414
    .line 415
    if-eqz v17, :cond_24

    .line 416
    .line 417
    if-eqz v4, :cond_24

    .line 418
    .line 419
    move/from16 v21, v6

    .line 420
    .line 421
    :cond_24
    move/from16 v4, v21

    .line 422
    .line 423
    and-long v12, v2, v18

    .line 424
    .line 425
    cmp-long v6, v12, v29

    .line 426
    .line 427
    if-eqz v6, :cond_25

    .line 428
    .line 429
    iget-object v6, v1, Lq8/v6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 430
    .line 431
    invoke-virtual {v6, v0}, Landroid/view/View;->setVisibility(I)V

    .line 432
    .line 433
    .line 434
    iget-object v0, v1, Lq8/v6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 435
    .line 436
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 437
    .line 438
    .line 439
    iget-object v0, v1, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 440
    .line 441
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 442
    .line 443
    .line 444
    iget-object v0, v1, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 445
    .line 446
    invoke-virtual {v0, v11}, Landroid/view/View;->setVisibility(I)V

    .line 447
    .line 448
    .line 449
    iget-object v0, v1, Lq8/v6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 450
    .line 451
    invoke-static {v0, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 452
    .line 453
    .line 454
    iget-object v0, v1, Lq8/w6;->h0:Lq8/Oc;

    .line 455
    .line 456
    invoke-virtual {v0, v7}, Lq8/Oc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 457
    .line 458
    .line 459
    iget-object v0, v1, Lq8/w6;->j0:Lq8/Qc;

    .line 460
    .line 461
    invoke-virtual {v0, v7}, Lq8/Qc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 462
    .line 463
    .line 464
    iget-object v6, v1, Lq8/w6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 465
    .line 466
    const/4 v13, 0x0

    .line 467
    const/4 v14, 0x0

    .line 468
    const/4 v8, 0x0

    .line 469
    const/4 v9, 0x0

    .line 470
    const/4 v10, 0x0

    .line 471
    const/4 v11, 0x0

    .line 472
    const/4 v12, 0x0

    .line 473
    const/4 v15, 0x0

    .line 474
    const/16 v16, 0x0

    .line 475
    .line 476
    move-object/from16 v0, v23

    .line 477
    .line 478
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 479
    .line 480
    .line 481
    iget-object v5, v1, Lq8/v6;->e0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 482
    .line 483
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 484
    .line 485
    .line 486
    :cond_25
    const-wide/16 v5, 0x40

    .line 487
    .line 488
    and-long/2addr v2, v5

    .line 489
    cmp-long v0, v2, v29

    .line 490
    .line 491
    if-eqz v0, :cond_26

    .line 492
    .line 493
    iget-object v0, v1, Lq8/v6;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 494
    .line 495
    iget-object v2, v1, Lq8/w6;->m0:LU8/b;

    .line 496
    .line 497
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 498
    .line 499
    .line 500
    iget-object v0, v1, Lq8/v6;->d0:Landroid/widget/ImageView;

    .line 501
    .line 502
    iget-object v2, v1, Lq8/w6;->l0:LU8/b;

    .line 503
    .line 504
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 505
    .line 506
    .line 507
    iget-object v0, v1, Lq8/w6;->i0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 508
    .line 509
    iget-object v2, v1, Lq8/w6;->o0:LU8/b;

    .line 510
    .line 511
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 512
    .line 513
    .line 514
    iget-object v0, v1, Lq8/w6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 515
    .line 516
    iget-object v2, v1, Lq8/w6;->n0:LU8/b;

    .line 517
    .line 518
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 519
    .line 520
    .line 521
    :cond_26
    if-eqz v22, :cond_27

    .line 522
    .line 523
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 524
    .line 525
    move-object/from16 v31, v0

    .line 526
    .line 527
    check-cast v31, Lq8/w0;

    .line 528
    .line 529
    iget-object v0, v1, Lq8/v6;->c0:Lcom/apple/android/music/common/CustomImageView;

    .line 530
    .line 531
    sget-object v35, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 532
    .line 533
    const/16 v38, 0x0

    .line 534
    .line 535
    const/16 v39, 0x0

    .line 536
    .line 537
    const/16 v34, 0x0

    .line 538
    .line 539
    const/16 v36, 0x0

    .line 540
    .line 541
    const/16 v37, 0x0

    .line 542
    .line 543
    const/16 v40, 0x0

    .line 544
    .line 545
    const/16 v41, 0x0

    .line 546
    .line 547
    move-object/from16 v32, v0

    .line 548
    .line 549
    invoke-static/range {v31 .. v41}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 550
    .line 551
    .line 552
    :cond_27
    if-eqz v17, :cond_28

    .line 553
    .line 554
    iget-object v0, v1, Lq8/w6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 555
    .line 556
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 557
    .line 558
    .line 559
    :cond_28
    iget-object v0, v1, Lq8/w6;->h0:Lq8/Oc;

    .line 560
    .line 561
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 562
    .line 563
    .line 564
    iget-object v0, v1, Lq8/w6;->j0:Lq8/Qc;

    .line 565
    .line 566
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 567
    .line 568
    .line 569
    return-void

    .line 570
    :catchall_0
    move-exception v0

    .line 571
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 572
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/w6;->p0:J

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
    iget-object v0, p0, Lq8/w6;->h0:Lq8/Oc;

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
    iget-object p0, p0, Lq8/w6;->j0:Lq8/Qc;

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/w6;->p0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/w6;->h0:Lq8/Oc;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/w6;->j0:Lq8/Qc;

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

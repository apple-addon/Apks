.class public final Lq8/x6;
.super Lq8/v6;
.source "MusicApp"

# interfaces
.implements LU8/b$a;


# static fields
.field public static final q0:Landroidx/databinding/ViewDataBinding$f;

.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final h0:Lq8/Oc;

.field public final i0:Lcom/apple/android/music/common/CustomImageView;

.field public final j0:Lq8/Qc;

.field public final k0:Lcom/apple/android/music/common/PageHeaderActionButton;

.field public final l0:Lcom/apple/android/music/common/views/TintableImageView;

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
    const/16 v1, 0xf

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/x6;->q0:Landroidx/databinding/ViewDataBinding$f;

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
    const/16 v2, 0xa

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
    const/16 v2, 0xb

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
    new-instance v0, Landroid/util/SparseIntArray;

    .line 57
    .line 58
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 59
    .line 60
    .line 61
    sput-object v0, Lq8/x6;->r0:Landroid/util/SparseIntArray;

    .line 62
    .line 63
    const v1, 0x7f0a0619

    .line 64
    .line 65
    .line 66
    const/16 v2, 0xc

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 69
    .line 70
    .line 71
    const v1, 0x7f0a0624

    .line 72
    .line 73
    .line 74
    const/16 v2, 0xd

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 77
    .line 78
    .line 79
    const v1, 0x7f0a0625

    .line 80
    .line 81
    .line 82
    const/16 v2, 0xe

    .line 83
    .line 84
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 14

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/x6;->q0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    sget-object v1, Lq8/x6;->r0:Landroid/util/SparseIntArray;

    .line 6
    .line 7
    const/16 v3, 0xf

    .line 8
    .line 9
    invoke-static {p1, v2, v3, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v11

    .line 13
    const/4 v0, 0x5

    .line 14
    aget-object v0, v11, v0

    .line 15
    .line 16
    move-object v4, v0

    .line 17
    check-cast v4, Lcom/apple/android/music/common/views/CustomTextView;

    .line 18
    .line 19
    const/16 v0, 0xc

    .line 20
    .line 21
    aget-object v0, v11, v0

    .line 22
    .line 23
    check-cast v0, Landroidx/constraintlayout/widget/Guideline;

    .line 24
    .line 25
    const/16 v0, 0xd

    .line 26
    .line 27
    aget-object v0, v11, v0

    .line 28
    .line 29
    check-cast v0, Landroid/widget/FrameLayout;

    .line 30
    .line 31
    const/16 v0, 0xe

    .line 32
    .line 33
    aget-object v0, v11, v0

    .line 34
    .line 35
    check-cast v0, Landroid/widget/FrameLayout;

    .line 36
    .line 37
    const/4 v12, 0x1

    .line 38
    aget-object v0, v11, v12

    .line 39
    .line 40
    move-object v5, v0

    .line 41
    check-cast v5, Landroid/widget/FrameLayout;

    .line 42
    .line 43
    const/4 v0, 0x6

    .line 44
    aget-object v0, v11, v0

    .line 45
    .line 46
    move-object v6, v0

    .line 47
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 48
    .line 49
    const/4 v0, 0x0

    .line 50
    aget-object v0, v11, v0

    .line 51
    .line 52
    move-object v7, v0

    .line 53
    check-cast v7, Landroid/view/View;

    .line 54
    .line 55
    const/4 v13, 0x3

    .line 56
    aget-object v0, v11, v13

    .line 57
    .line 58
    move-object v9, v0

    .line 59
    check-cast v9, Landroid/widget/ImageView;

    .line 60
    .line 61
    const/4 v0, 0x7

    .line 62
    aget-object v0, v11, v0

    .line 63
    .line 64
    move-object v10, v0

    .line 65
    check-cast v10, Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    const/4 v8, 0x0

    .line 69
    move-object v0, p0

    .line 70
    move-object v1, p1

    .line 71
    invoke-direct/range {v0 .. v10}, Lq8/v6;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/ExpandCollapseTextView;)V

    .line 72
    .line 73
    .line 74
    const-wide/16 v3, -0x1

    .line 75
    .line 76
    iput-wide v3, p0, Lq8/x6;->p0:J

    .line 77
    .line 78
    const-class p1, Lq8/w0;

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 84
    .line 85
    const/4 v1, 0x0

    .line 86
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lq8/v6;->Z:Landroid/widget/FrameLayout;

    .line 90
    .line 91
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lq8/v6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 95
    .line 96
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lq8/v6;->b0:Landroid/view/View;

    .line 100
    .line 101
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lq8/v6;->d0:Landroid/widget/ImageView;

    .line 105
    .line 106
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    const/16 p1, 0xa

    .line 110
    .line 111
    aget-object p1, v11, p1

    .line 112
    .line 113
    check-cast p1, Lq8/Oc;

    .line 114
    .line 115
    iput-object p1, p0, Lq8/x6;->h0:Lq8/Oc;

    .line 116
    .line 117
    if-eqz p1, :cond_0

    .line 118
    .line 119
    iput-object p0, p1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 120
    .line 121
    :cond_0
    const/4 p1, 0x2

    .line 122
    aget-object v3, v11, p1

    .line 123
    .line 124
    check-cast v3, Lcom/apple/android/music/common/CustomImageView;

    .line 125
    .line 126
    iput-object v3, p0, Lq8/x6;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 127
    .line 128
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    const/4 v3, 0x4

    .line 132
    aget-object v3, v11, v3

    .line 133
    .line 134
    check-cast v3, Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    const/16 v3, 0xb

    .line 140
    .line 141
    aget-object v3, v11, v3

    .line 142
    .line 143
    check-cast v3, Lq8/Qc;

    .line 144
    .line 145
    iput-object v3, p0, Lq8/x6;->j0:Lq8/Qc;

    .line 146
    .line 147
    if-eqz v3, :cond_1

    .line 148
    .line 149
    iput-object p0, v3, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 150
    .line 151
    :cond_1
    const/16 v3, 0x8

    .line 152
    .line 153
    aget-object v3, v11, v3

    .line 154
    .line 155
    check-cast v3, Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 156
    .line 157
    iput-object v3, p0, Lq8/x6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 158
    .line 159
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    const/16 v3, 0x9

    .line 163
    .line 164
    aget-object v3, v11, v3

    .line 165
    .line 166
    check-cast v3, Lcom/apple/android/music/common/views/TintableImageView;

    .line 167
    .line 168
    iput-object v3, p0, Lq8/x6;->l0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 169
    .line 170
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iget-object v3, p0, Lq8/v6;->e0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 174
    .line 175
    invoke-virtual {v3, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    const v1, 0x7f0a02dc

    .line 179
    .line 180
    .line 181
    invoke-virtual {v2, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    new-instance v1, LU8/b;

    .line 185
    .line 186
    invoke-direct {v1, p0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 187
    .line 188
    .line 189
    iput-object v1, p0, Lq8/x6;->m0:LU8/b;

    .line 190
    .line 191
    new-instance v1, LU8/b;

    .line 192
    .line 193
    invoke-direct {v1, p0, v12}, LU8/b;-><init>(LU8/b$a;I)V

    .line 194
    .line 195
    .line 196
    iput-object v1, p0, Lq8/x6;->n0:LU8/b;

    .line 197
    .line 198
    new-instance v1, LU8/b;

    .line 199
    .line 200
    invoke-direct {v1, p0, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 201
    .line 202
    .line 203
    iput-object v1, p0, Lq8/x6;->o0:LU8/b;

    .line 204
    .line 205
    invoke-virtual {p0}, Lq8/x6;->x()V

    .line 206
    .line 207
    .line 208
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
    iget-wide p1, p0, Lq8/x6;->p0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/x6;->p0:J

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
    iget-wide p1, p0, Lq8/x6;->p0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/x6;->p0:J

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
    iget-wide p1, p0, Lq8/x6;->p0:J

    .line 47
    .line 48
    const-wide/16 v1, 0x20

    .line 49
    .line 50
    or-long/2addr p1, v1

    .line 51
    iput-wide p1, p0, Lq8/x6;->p0:J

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
    if-eq p2, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 12
    .line 13
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 14
    .line 15
    if-eqz p2, :cond_3

    .line 16
    .line 17
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->f(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 24
    .line 25
    if-eqz p2, :cond_3

    .line 26
    .line 27
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    iget-object p2, p0, Lq8/v6;->f0:Lcom/apple/android/music/common/R0;

    .line 32
    .line 33
    iget-object p0, p0, Lq8/v6;->g0:Lcom/apple/android/music/model/BaseShow;

    .line 34
    .line 35
    if-eqz p2, :cond_3

    .line 36
    .line 37
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 38
    .line 39
    .line 40
    :cond_3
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
    iget-wide p1, p0, Lq8/x6;->p0:J

    .line 16
    .line 17
    const-wide/16 v3, 0x1

    .line 18
    .line 19
    or-long/2addr p1, v3

    .line 20
    iput-wide p1, p0, Lq8/x6;->p0:J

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
    iget-wide p1, p0, Lq8/x6;->p0:J

    .line 63
    .line 64
    const-wide/16 v3, 0x10

    .line 65
    .line 66
    or-long/2addr p1, v3

    .line 67
    iput-wide p1, p0, Lq8/x6;->p0:J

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
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/x6;->p0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/x6;->p0:J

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
    if-eqz v0, :cond_13

    .line 35
    .line 36
    and-long v22, v2, v18

    .line 37
    .line 38
    cmp-long v0, v22, v4

    .line 39
    .line 40
    if-eqz v0, :cond_8

    .line 41
    .line 42
    if-eqz v7, :cond_0

    .line 43
    .line 44
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->getDescription()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v22

    .line 48
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->getExtraInfo()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v23

    .line 52
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v24

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move-object/from16 v22, v20

    .line 58
    .line 59
    move-object/from16 v23, v22

    .line 60
    .line 61
    move-object/from16 v24, v23

    .line 62
    .line 63
    :goto_0
    if-nez v22, :cond_1

    .line 64
    .line 65
    move/from16 v25, v6

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move/from16 v25, v21

    .line 69
    .line 70
    :goto_1
    if-nez v23, :cond_2

    .line 71
    .line 72
    move/from16 v26, v6

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    move/from16 v26, v21

    .line 76
    .line 77
    :goto_2
    if-eqz v0, :cond_4

    .line 78
    .line 79
    if-eqz v25, :cond_3

    .line 80
    .line 81
    const-wide/16 v27, 0x400

    .line 82
    .line 83
    :goto_3
    or-long v2, v2, v27

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_3
    const-wide/16 v27, 0x200

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_4
    :goto_4
    and-long v27, v2, v18

    .line 90
    .line 91
    cmp-long v0, v27, v4

    .line 92
    .line 93
    if-eqz v0, :cond_6

    .line 94
    .line 95
    if-eqz v26, :cond_5

    .line 96
    .line 97
    const-wide/16 v27, 0x1000

    .line 98
    .line 99
    :goto_5
    or-long v2, v2, v27

    .line 100
    .line 101
    goto :goto_6

    .line 102
    :cond_5
    const-wide/16 v27, 0x800

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_6
    :goto_6
    if-eqz v26, :cond_7

    .line 106
    .line 107
    const/16 v0, 0x8

    .line 108
    .line 109
    goto :goto_7

    .line 110
    :cond_7
    move/from16 v0, v21

    .line 111
    .line 112
    goto :goto_7

    .line 113
    :cond_8
    move-object/from16 v22, v20

    .line 114
    .line 115
    move-object/from16 v23, v22

    .line 116
    .line 117
    move-object/from16 v24, v23

    .line 118
    .line 119
    move/from16 v0, v21

    .line 120
    .line 121
    move/from16 v25, v0

    .line 122
    .line 123
    :goto_7
    and-long v26, v2, v16

    .line 124
    .line 125
    cmp-long v26, v26, v4

    .line 126
    .line 127
    if-eqz v26, :cond_c

    .line 128
    .line 129
    if-eqz v7, :cond_9

    .line 130
    .line 131
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 132
    .line 133
    .line 134
    move-result v27

    .line 135
    move-wide/from16 v40, v4

    .line 136
    .line 137
    move/from16 v4, v27

    .line 138
    .line 139
    move-wide/from16 v27, v40

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_9
    move-wide/from16 v27, v4

    .line 143
    .line 144
    move/from16 v4, v21

    .line 145
    .line 146
    :goto_8
    const/16 v5, 0x1b

    .line 147
    .line 148
    if-ne v4, v5, :cond_a

    .line 149
    .line 150
    move v4, v6

    .line 151
    goto :goto_9

    .line 152
    :cond_a
    move/from16 v4, v21

    .line 153
    .line 154
    :goto_9
    if-eqz v26, :cond_d

    .line 155
    .line 156
    if-eqz v4, :cond_b

    .line 157
    .line 158
    or-long/2addr v2, v14

    .line 159
    goto :goto_a

    .line 160
    :cond_b
    const-wide/32 v29, 0x8000

    .line 161
    .line 162
    .line 163
    or-long v2, v2, v29

    .line 164
    .line 165
    goto :goto_a

    .line 166
    :cond_c
    move-wide/from16 v27, v4

    .line 167
    .line 168
    move/from16 v4, v21

    .line 169
    .line 170
    :cond_d
    :goto_a
    and-long v29, v2, v12

    .line 171
    .line 172
    cmp-long v5, v29, v27

    .line 173
    .line 174
    if-eqz v5, :cond_12

    .line 175
    .line 176
    if-eqz v7, :cond_e

    .line 177
    .line 178
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 179
    .line 180
    .line 181
    move-result v26

    .line 182
    move/from16 v8, v26

    .line 183
    .line 184
    :goto_b
    const-wide/16 v29, 0x80

    .line 185
    .line 186
    goto :goto_c

    .line 187
    :cond_e
    move/from16 v8, v21

    .line 188
    .line 189
    goto :goto_b

    .line 190
    :goto_c
    const/16 v9, 0x1e

    .line 191
    .line 192
    if-ne v8, v9, :cond_f

    .line 193
    .line 194
    move v8, v6

    .line 195
    goto :goto_d

    .line 196
    :cond_f
    move/from16 v8, v21

    .line 197
    .line 198
    :goto_d
    if-eqz v5, :cond_10

    .line 199
    .line 200
    if-eqz v8, :cond_11

    .line 201
    .line 202
    or-long/2addr v2, v10

    .line 203
    :cond_10
    :goto_e
    move-object/from16 v5, v23

    .line 204
    .line 205
    move-object/from16 v9, v24

    .line 206
    .line 207
    goto :goto_f

    .line 208
    :cond_11
    or-long v2, v2, v29

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_12
    const-wide/16 v29, 0x80

    .line 212
    .line 213
    move/from16 v8, v21

    .line 214
    .line 215
    goto :goto_e

    .line 216
    :cond_13
    move-wide/from16 v27, v4

    .line 217
    .line 218
    const-wide/16 v29, 0x80

    .line 219
    .line 220
    move-object/from16 v5, v20

    .line 221
    .line 222
    move-object v9, v5

    .line 223
    move-object/from16 v22, v9

    .line 224
    .line 225
    move/from16 v0, v21

    .line 226
    .line 227
    move v4, v0

    .line 228
    move v8, v4

    .line 229
    move/from16 v25, v8

    .line 230
    .line 231
    :goto_f
    and-long/2addr v10, v2

    .line 232
    cmp-long v10, v10, v27

    .line 233
    .line 234
    if-eqz v10, :cond_14

    .line 235
    .line 236
    if-eqz v7, :cond_14

    .line 237
    .line 238
    const-string v10, "subscriptionCover"

    .line 239
    .line 240
    const-string v11, "subscriptionHero"

    .line 241
    .line 242
    filled-new-array {v10, v11}, [Ljava/lang/String;

    .line 243
    .line 244
    .line 245
    move-result-object v10

    .line 246
    invoke-virtual {v7, v10}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v10

    .line 250
    goto :goto_10

    .line 251
    :cond_14
    move-object/from16 v10, v20

    .line 252
    .line 253
    :goto_10
    and-long v23, v2, v18

    .line 254
    .line 255
    cmp-long v11, v23, v27

    .line 256
    .line 257
    if-eqz v11, :cond_15

    .line 258
    .line 259
    if-eqz v25, :cond_16

    .line 260
    .line 261
    const-string v22, ""

    .line 262
    .line 263
    goto :goto_11

    .line 264
    :cond_15
    move-object/from16 v22, v20

    .line 265
    .line 266
    :cond_16
    :goto_11
    and-long v23, v2, v29

    .line 267
    .line 268
    cmp-long v11, v23, v27

    .line 269
    .line 270
    if-eqz v11, :cond_17

    .line 271
    .line 272
    if-eqz v7, :cond_17

    .line 273
    .line 274
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v11

    .line 278
    goto :goto_12

    .line 279
    :cond_17
    move-object/from16 v11, v20

    .line 280
    .line 281
    :goto_12
    and-long/2addr v14, v2

    .line 282
    cmp-long v14, v14, v27

    .line 283
    .line 284
    if-eqz v14, :cond_1d

    .line 285
    .line 286
    if-eqz v7, :cond_18

    .line 287
    .line 288
    move-object v15, v7

    .line 289
    check-cast v15, Lcom/apple/android/music/model/TvEpisode;

    .line 290
    .line 291
    goto :goto_13

    .line 292
    :cond_18
    move-object/from16 v15, v20

    .line 293
    .line 294
    :goto_13
    invoke-virtual {v1, v6, v15}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 295
    .line 296
    .line 297
    if-eqz v15, :cond_19

    .line 298
    .line 299
    invoke-virtual {v15}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 300
    .line 301
    .line 302
    move-result-object v15

    .line 303
    goto :goto_14

    .line 304
    :cond_19
    move-object/from16 v15, v20

    .line 305
    .line 306
    :goto_14
    sget-object v6, Lcom/apple/android/music/model/TvEpisode$VideoSubType;->TRAILER:Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    .line 307
    .line 308
    if-ne v15, v6, :cond_1a

    .line 309
    .line 310
    const/4 v6, 0x1

    .line 311
    goto :goto_15

    .line 312
    :cond_1a
    move/from16 v6, v21

    .line 313
    .line 314
    :goto_15
    if-eqz v14, :cond_1c

    .line 315
    .line 316
    if-eqz v6, :cond_1b

    .line 317
    .line 318
    const-wide/16 v14, 0x4000

    .line 319
    .line 320
    :goto_16
    or-long/2addr v2, v14

    .line 321
    goto :goto_17

    .line 322
    :cond_1b
    const-wide/16 v14, 0x2000

    .line 323
    .line 324
    goto :goto_16

    .line 325
    :cond_1c
    :goto_17
    if-eqz v6, :cond_1d

    .line 326
    .line 327
    const/4 v6, 0x4

    .line 328
    goto :goto_18

    .line 329
    :cond_1d
    move/from16 v6, v21

    .line 330
    .line 331
    :goto_18
    and-long/2addr v12, v2

    .line 332
    cmp-long v23, v12, v27

    .line 333
    .line 334
    if-eqz v23, :cond_1f

    .line 335
    .line 336
    if-eqz v8, :cond_1e

    .line 337
    .line 338
    move-object/from16 v20, v10

    .line 339
    .line 340
    goto :goto_19

    .line 341
    :cond_1e
    move-object/from16 v20, v11

    .line 342
    .line 343
    :cond_1f
    :goto_19
    move-object/from16 v31, v20

    .line 344
    .line 345
    and-long v10, v2, v16

    .line 346
    .line 347
    cmp-long v17, v10, v27

    .line 348
    .line 349
    if-eqz v17, :cond_20

    .line 350
    .line 351
    if-eqz v4, :cond_20

    .line 352
    .line 353
    move/from16 v21, v6

    .line 354
    .line 355
    :cond_20
    move/from16 v4, v21

    .line 356
    .line 357
    and-long v10, v2, v18

    .line 358
    .line 359
    cmp-long v6, v10, v27

    .line 360
    .line 361
    if-eqz v6, :cond_21

    .line 362
    .line 363
    iget-object v6, v1, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 364
    .line 365
    invoke-static {v6, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 366
    .line 367
    .line 368
    iget-object v5, v1, Lq8/v6;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 369
    .line 370
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 371
    .line 372
    .line 373
    iget-object v0, v1, Lq8/v6;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    invoke-static {v0, v9}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 379
    .line 380
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    iget-object v5, v1, Lq8/v6;->b0:Landroid/view/View;

    .line 385
    .line 386
    check-cast v5, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 387
    .line 388
    invoke-interface {v0, v5, v7}, Lq8/w0;->r(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 389
    .line 390
    .line 391
    iget-object v0, v1, Lq8/x6;->h0:Lq8/Oc;

    .line 392
    .line 393
    invoke-virtual {v0, v7}, Lq8/Oc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 394
    .line 395
    .line 396
    iget-object v0, v1, Lq8/x6;->j0:Lq8/Qc;

    .line 397
    .line 398
    invoke-virtual {v0, v7}, Lq8/Qc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 399
    .line 400
    .line 401
    iget-object v6, v1, Lq8/x6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 402
    .line 403
    const/4 v13, 0x0

    .line 404
    const/4 v14, 0x0

    .line 405
    const/4 v8, 0x0

    .line 406
    const/4 v9, 0x0

    .line 407
    const/4 v10, 0x0

    .line 408
    const/4 v11, 0x0

    .line 409
    const/4 v12, 0x0

    .line 410
    const/4 v15, 0x0

    .line 411
    const/16 v16, 0x0

    .line 412
    .line 413
    move-object/from16 v0, v22

    .line 414
    .line 415
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 416
    .line 417
    .line 418
    iget-object v5, v1, Lq8/v6;->e0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 419
    .line 420
    invoke-static {v5, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 421
    .line 422
    .line 423
    :cond_21
    const-wide/16 v5, 0x40

    .line 424
    .line 425
    and-long/2addr v2, v5

    .line 426
    cmp-long v0, v2, v27

    .line 427
    .line 428
    if-eqz v0, :cond_22

    .line 429
    .line 430
    iget-object v0, v1, Lq8/v6;->d0:Landroid/widget/ImageView;

    .line 431
    .line 432
    iget-object v2, v1, Lq8/x6;->n0:LU8/b;

    .line 433
    .line 434
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 435
    .line 436
    .line 437
    iget-object v0, v1, Lq8/x6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 438
    .line 439
    iget-object v2, v1, Lq8/x6;->o0:LU8/b;

    .line 440
    .line 441
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 442
    .line 443
    .line 444
    iget-object v0, v1, Lq8/x6;->l0:Lcom/apple/android/music/common/views/TintableImageView;

    .line 445
    .line 446
    iget-object v2, v1, Lq8/x6;->m0:LU8/b;

    .line 447
    .line 448
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 449
    .line 450
    .line 451
    :cond_22
    if-eqz v23, :cond_23

    .line 452
    .line 453
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 454
    .line 455
    move-object/from16 v29, v0

    .line 456
    .line 457
    check-cast v29, Lq8/w0;

    .line 458
    .line 459
    iget-object v0, v1, Lq8/x6;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 460
    .line 461
    sget-object v33, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 462
    .line 463
    const/16 v36, 0x0

    .line 464
    .line 465
    const/16 v37, 0x0

    .line 466
    .line 467
    const/16 v32, 0x0

    .line 468
    .line 469
    const/16 v34, 0x0

    .line 470
    .line 471
    const/16 v35, 0x0

    .line 472
    .line 473
    const/16 v38, 0x0

    .line 474
    .line 475
    const/16 v39, 0x0

    .line 476
    .line 477
    move-object/from16 v30, v0

    .line 478
    .line 479
    invoke-static/range {v29 .. v39}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 480
    .line 481
    .line 482
    :cond_23
    if-eqz v17, :cond_24

    .line 483
    .line 484
    iget-object v0, v1, Lq8/x6;->k0:Lcom/apple/android/music/common/PageHeaderActionButton;

    .line 485
    .line 486
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 487
    .line 488
    .line 489
    :cond_24
    iget-object v0, v1, Lq8/x6;->h0:Lq8/Oc;

    .line 490
    .line 491
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 492
    .line 493
    .line 494
    iget-object v0, v1, Lq8/x6;->j0:Lq8/Qc;

    .line 495
    .line 496
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 497
    .line 498
    .line 499
    return-void

    .line 500
    :catchall_0
    move-exception v0

    .line 501
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 502
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/x6;->p0:J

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
    iget-object v0, p0, Lq8/x6;->h0:Lq8/Oc;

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
    iget-object p0, p0, Lq8/x6;->j0:Lq8/Qc;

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
    iput-wide v0, p0, Lq8/x6;->p0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/x6;->h0:Lq8/Oc;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/x6;->j0:Lq8/Qc;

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

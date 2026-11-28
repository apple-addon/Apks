.class public final Lq8/Od;
.super Lq8/Nd;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public final h0:Landroid/widget/FrameLayout;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:LU8/b;

.field public final k0:LU8/c;

.field public l0:J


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
    sput-object v0, Lq8/Od;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a06f7

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a030c

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x4

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0a0ac5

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

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 9

    .line 1
    sget-object v0, Lq8/Od;->m0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x4

    .line 10
    aget-object v1, v0, v1

    .line 11
    .line 12
    move-object v6, v1

    .line 13
    check-cast v6, Landroid/view/View;

    .line 14
    .line 15
    new-instance v7, Landroidx/databinding/p;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    aget-object v3, v0, v1

    .line 19
    .line 20
    check-cast v3, Landroid/view/ViewStub;

    .line 21
    .line 22
    invoke-direct {v7, v3}, Landroidx/databinding/p;-><init>(Landroid/view/ViewStub;)V

    .line 23
    .line 24
    .line 25
    const/4 v3, 0x3

    .line 26
    aget-object v3, v0, v3

    .line 27
    .line 28
    move-object v8, v3

    .line 29
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v3, 0x5

    .line 32
    aget-object v3, v0, v3

    .line 33
    .line 34
    check-cast v3, Landroid/widget/LinearLayout;

    .line 35
    .line 36
    move-object v3, p0

    .line 37
    move-object v4, p1

    .line 38
    move-object v5, p2

    .line 39
    invoke-direct/range {v3 .. v8}, Lq8/Nd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Landroidx/databinding/p;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 40
    .line 41
    .line 42
    const-wide/16 p0, -0x1

    .line 43
    .line 44
    iput-wide p0, v3, Lq8/Od;->l0:J

    .line 45
    .line 46
    const-class p0, Lq8/w0;

    .line 47
    .line 48
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 49
    .line 50
    .line 51
    iget-object p0, v3, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 52
    .line 53
    iput-object v3, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 54
    .line 55
    iget-object p0, v3, Lq8/Nd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    const/4 p0, 0x0

    .line 61
    aget-object p0, v0, p0

    .line 62
    .line 63
    check-cast p0, Landroid/widget/FrameLayout;

    .line 64
    .line 65
    iput-object p0, v3, Lq8/Od;->h0:Landroid/widget/FrameLayout;

    .line 66
    .line 67
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x2

    .line 71
    aget-object p1, v0, p0

    .line 72
    .line 73
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 74
    .line 75
    iput-object p1, v3, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    const p1, 0x7f0a02dc

    .line 81
    .line 82
    .line 83
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    new-instance p1, LU8/b;

    .line 87
    .line 88
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 89
    .line 90
    .line 91
    iput-object p1, v3, Lq8/Od;->j0:LU8/b;

    .line 92
    .line 93
    new-instance p0, LU8/c;

    .line 94
    .line 95
    invoke-direct {p0, v3, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 96
    .line 97
    .line 98
    iput-object p0, v3, Lq8/Od;->k0:LU8/c;

    .line 99
    .line 100
    invoke-virtual {v3}, Lq8/Od;->x()V

    .line 101
    .line 102
    .line 103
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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-nez p2, :cond_1

    .line 8
    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-wide p2, p0, Lq8/Od;->l0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Od;->l0:J

    .line 16
    .line 17
    monitor-exit p0

    .line 18
    return p1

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
    const/16 p3, 0x1b9

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Od;->l0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x80

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Od;->l0:J

    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return p1

    .line 36
    :catchall_1
    move-exception p1

    .line 37
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 38
    throw p1

    .line 39
    :cond_2
    const/16 p3, 0x89

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Od;->l0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x100

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Od;->l0:J

    .line 50
    .line 51
    monitor-exit p0

    .line 52
    return p1

    .line 53
    :catchall_2
    move-exception p1

    .line 54
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 55
    throw p1

    .line 56
    :cond_3
    const/16 p3, 0x172

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Od;->l0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x200

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Od;->l0:J

    .line 67
    .line 68
    monitor-exit p0

    .line 69
    return p1

    .line 70
    :catchall_3
    move-exception p1

    .line 71
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 72
    throw p1

    .line 73
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 74
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/Nd;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/Nd;->c0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Nd;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/Nd;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Nd;->c0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Nd;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, v1, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0xdb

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
    iput-boolean p1, p0, Lq8/Nd;->e0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Od;->l0:J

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
    const/16 v1, 0x150

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Integer;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/Nd;->c0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Od;->l0:J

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
    const/16 v1, 0x2d

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Lq8/w0;

    .line 69
    .line 70
    iput-object p2, p0, Lq8/Nd;->f0:Lq8/w0;

    .line 71
    .line 72
    return v0

    .line 73
    :cond_2
    const/16 v1, 0xe9

    .line 74
    .line 75
    if-ne v1, p1, :cond_3

    .line 76
    .line 77
    check-cast p2, Ljava/lang/Boolean;

    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput-boolean p1, p0, Lq8/Nd;->d0:Z

    .line 84
    .line 85
    monitor-enter p0

    .line 86
    :try_start_4
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 87
    .line 88
    const-wide/16 v2, 0x10

    .line 89
    .line 90
    or-long/2addr p1, v2

    .line 91
    iput-wide p1, p0, Lq8/Od;->l0:J

    .line 92
    .line 93
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 94
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 98
    .line 99
    .line 100
    return v0

    .line 101
    :catchall_2
    move-exception p1

    .line 102
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 103
    throw p1

    .line 104
    :cond_3
    const/4 v1, 0x0

    .line 105
    const/16 v2, 0x5c

    .line 106
    .line 107
    if-ne v2, p1, :cond_4

    .line 108
    .line 109
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 110
    .line 111
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 112
    .line 113
    .line 114
    iput-object p2, p0, Lq8/Nd;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 115
    .line 116
    monitor-enter p0

    .line 117
    :try_start_6
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 118
    .line 119
    const-wide/16 v3, 0x1

    .line 120
    .line 121
    or-long/2addr p1, v3

    .line 122
    iput-wide p1, p0, Lq8/Od;->l0:J

    .line 123
    .line 124
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 125
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 129
    .line 130
    .line 131
    return v0

    .line 132
    :catchall_3
    move-exception p1

    .line 133
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 134
    throw p1

    .line 135
    :cond_4
    const/16 v2, 0xce

    .line 136
    .line 137
    if-ne v2, p1, :cond_5

    .line 138
    .line 139
    check-cast p2, Ljava/lang/Boolean;

    .line 140
    .line 141
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 142
    .line 143
    .line 144
    move-result p1

    .line 145
    iput-boolean p1, p0, Lq8/Nd;->g0:Z

    .line 146
    .line 147
    monitor-enter p0

    .line 148
    :try_start_8
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 149
    .line 150
    const-wide/16 v3, 0x20

    .line 151
    .line 152
    or-long/2addr p1, v3

    .line 153
    iput-wide p1, p0, Lq8/Od;->l0:J

    .line 154
    .line 155
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 156
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 160
    .line 161
    .line 162
    return v0

    .line 163
    :catchall_4
    move-exception p1

    .line 164
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 165
    throw p1

    .line 166
    :cond_5
    const/16 v2, 0x5f

    .line 167
    .line 168
    if-ne v2, p1, :cond_6

    .line 169
    .line 170
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 171
    .line 172
    iput-object p2, p0, Lq8/Nd;->b0:Lcom/apple/android/music/common/R0;

    .line 173
    .line 174
    monitor-enter p0

    .line 175
    :try_start_a
    iget-wide p1, p0, Lq8/Od;->l0:J

    .line 176
    .line 177
    const-wide/16 v3, 0x40

    .line 178
    .line 179
    or-long/2addr p1, v3

    .line 180
    iput-wide p1, p0, Lq8/Od;->l0:J

    .line 181
    .line 182
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 183
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 187
    .line 188
    .line 189
    return v0

    .line 190
    :catchall_5
    move-exception p1

    .line 191
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 192
    throw p1

    .line 193
    :cond_6
    return v1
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
    iget-wide v2, v1, Lq8/Od;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Od;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/Nd;->e0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/Nd;->c0:I

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/Nd;->d0:Z

    .line 16
    .line 17
    iget-object v8, v1, Lq8/Nd;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/Nd;->g0:Z

    .line 20
    .line 21
    iget-object v10, v1, Lq8/Nd;->b0:Lcom/apple/android/music/common/R0;

    .line 22
    .line 23
    const-wide/16 v11, 0x402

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
    if-eqz v13, :cond_3

    .line 31
    .line 32
    if-eqz v13, :cond_1

    .line 33
    .line 34
    if-eqz v0, :cond_0

    .line 35
    .line 36
    const-wide/16 v15, 0x1000

    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v15

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v15, 0x800

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v13, 0x8

    .line 47
    .line 48
    goto :goto_3

    .line 49
    :cond_3
    :goto_2
    move v13, v14

    .line 50
    :goto_3
    const-wide/16 v15, 0x404

    .line 51
    .line 52
    and-long/2addr v15, v2

    .line 53
    cmp-long v15, v15, v4

    .line 54
    .line 55
    const-wide/16 v16, 0x410

    .line 56
    .line 57
    and-long v16, v2, v16

    .line 58
    .line 59
    cmp-long v16, v16, v4

    .line 60
    .line 61
    const-wide/16 v17, 0x781

    .line 62
    .line 63
    and-long v17, v2, v17

    .line 64
    .line 65
    cmp-long v17, v17, v4

    .line 66
    .line 67
    const-wide/16 v18, 0x581

    .line 68
    .line 69
    const-wide/16 v20, 0x601

    .line 70
    .line 71
    const-wide/16 v22, 0x401

    .line 72
    .line 73
    const/16 v24, 0x0

    .line 74
    .line 75
    if-eqz v17, :cond_7

    .line 76
    .line 77
    and-long v25, v2, v22

    .line 78
    .line 79
    cmp-long v17, v25, v4

    .line 80
    .line 81
    if-eqz v17, :cond_4

    .line 82
    .line 83
    invoke-static {v8}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 84
    .line 85
    .line 86
    move-result v17

    .line 87
    move-wide/from16 v25, v4

    .line 88
    .line 89
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 90
    .line 91
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-static {v4, v8}, Lq8/I8;->H(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Landroid/graphics/drawable/Drawable;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-static {v8}, Lq8/I8;->J(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    goto :goto_4

    .line 104
    :cond_4
    move-wide/from16 v25, v4

    .line 105
    .line 106
    move v5, v14

    .line 107
    move/from16 v17, v5

    .line 108
    .line 109
    move-object/from16 v4, v24

    .line 110
    .line 111
    :goto_4
    and-long v27, v2, v20

    .line 112
    .line 113
    cmp-long v27, v27, v25

    .line 114
    .line 115
    if-eqz v27, :cond_5

    .line 116
    .line 117
    if-eqz v8, :cond_5

    .line 118
    .line 119
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v27

    .line 123
    goto :goto_5

    .line 124
    :cond_5
    move-object/from16 v27, v24

    .line 125
    .line 126
    :goto_5
    and-long v28, v2, v18

    .line 127
    .line 128
    cmp-long v28, v28, v25

    .line 129
    .line 130
    if-eqz v28, :cond_6

    .line 131
    .line 132
    if-eqz v8, :cond_6

    .line 133
    .line 134
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 135
    .line 136
    .line 137
    move-result v14

    .line 138
    invoke-interface {v8}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v24

    .line 142
    :cond_6
    move-wide/from16 v31, v11

    .line 143
    .line 144
    move-object/from16 v12, v27

    .line 145
    .line 146
    move-wide/from16 v27, v31

    .line 147
    .line 148
    move-object v11, v4

    .line 149
    move v4, v14

    .line 150
    move/from16 v14, v17

    .line 151
    .line 152
    move/from16 v17, v0

    .line 153
    .line 154
    move-object/from16 v0, v24

    .line 155
    .line 156
    goto :goto_6

    .line 157
    :cond_7
    move-wide/from16 v25, v4

    .line 158
    .line 159
    move/from16 v17, v0

    .line 160
    .line 161
    move-wide/from16 v27, v11

    .line 162
    .line 163
    move v4, v14

    .line 164
    move v5, v4

    .line 165
    move-object/from16 v0, v24

    .line 166
    .line 167
    move-object v11, v0

    .line 168
    move-object v12, v11

    .line 169
    :goto_6
    const-wide/16 v29, 0x420

    .line 170
    .line 171
    and-long v29, v2, v29

    .line 172
    .line 173
    cmp-long v24, v29, v25

    .line 174
    .line 175
    const-wide/16 v29, 0x440

    .line 176
    .line 177
    and-long v29, v2, v29

    .line 178
    .line 179
    cmp-long v29, v29, v25

    .line 180
    .line 181
    and-long v22, v2, v22

    .line 182
    .line 183
    cmp-long v22, v22, v25

    .line 184
    .line 185
    if-eqz v22, :cond_9

    .line 186
    .line 187
    move-wide/from16 v22, v2

    .line 188
    .line 189
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 190
    .line 191
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 192
    .line 193
    .line 194
    move-result v2

    .line 195
    if-eqz v2, :cond_8

    .line 196
    .line 197
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 198
    .line 199
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 200
    .line 201
    const/16 v3, 0x4b

    .line 202
    .line 203
    invoke-virtual {v2, v3, v8}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    :cond_8
    iget-object v2, v1, Lq8/Od;->h0:Landroid/widget/FrameLayout;

    .line 207
    .line 208
    invoke-virtual {v2, v11}, Landroid/view/View;->setForeground(Landroid/graphics/drawable/Drawable;)V

    .line 209
    .line 210
    .line 211
    iget-object v2, v1, Lq8/Od;->h0:Landroid/widget/FrameLayout;

    .line 212
    .line 213
    iget-object v3, v1, Lq8/Od;->j0:LU8/b;

    .line 214
    .line 215
    invoke-static {v2, v3, v5}, LI2/f;->b(Landroid/view/View;LU8/b;Z)V

    .line 216
    .line 217
    .line 218
    iget-object v2, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 219
    .line 220
    invoke-virtual {v2, v14}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 221
    .line 222
    .line 223
    iget-object v2, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 224
    .line 225
    invoke-static {v2, v8}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 226
    .line 227
    .line 228
    iget-object v2, v1, Lq8/Nd;->f0:Lq8/w0;

    .line 229
    .line 230
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    iget-object v3, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 235
    .line 236
    invoke-interface {v2, v3, v8}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 237
    .line 238
    .line 239
    iget-object v2, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 240
    .line 241
    invoke-static {v2, v8}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 242
    .line 243
    .line 244
    goto :goto_7

    .line 245
    :cond_9
    move-wide/from16 v22, v2

    .line 246
    .line 247
    :goto_7
    if-eqz v29, :cond_a

    .line 248
    .line 249
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 250
    .line 251
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_a

    .line 256
    .line 257
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 258
    .line 259
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 260
    .line 261
    const/16 v3, 0x5f

    .line 262
    .line 263
    invoke-virtual {v2, v3, v10}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    :cond_a
    and-long v2, v22, v27

    .line 267
    .line 268
    cmp-long v2, v2, v25

    .line 269
    .line 270
    if-eqz v2, :cond_d

    .line 271
    .line 272
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 273
    .line 274
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 275
    .line 276
    .line 277
    move-result v2

    .line 278
    if-eqz v2, :cond_b

    .line 279
    .line 280
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 281
    .line 282
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 283
    .line 284
    invoke-static/range {v17 .. v17}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    const/16 v5, 0xdb

    .line 289
    .line 290
    invoke-virtual {v2, v5, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    :cond_b
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 294
    .line 295
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_c

    .line 300
    .line 301
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 302
    .line 303
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 304
    .line 305
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 306
    .line 307
    .line 308
    move-result-object v3

    .line 309
    const/16 v5, 0x4d

    .line 310
    .line 311
    invoke-virtual {v2, v5, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    :cond_c
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 315
    .line 316
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 317
    .line 318
    .line 319
    move-result v2

    .line 320
    if-nez v2, :cond_d

    .line 321
    .line 322
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 323
    .line 324
    iget-object v2, v2, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 325
    .line 326
    invoke-virtual {v2, v13}, Landroid/view/ViewStub;->setVisibility(I)V

    .line 327
    .line 328
    .line 329
    :cond_d
    if-eqz v15, :cond_e

    .line 330
    .line 331
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 332
    .line 333
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 334
    .line 335
    .line 336
    move-result v2

    .line 337
    if-eqz v2, :cond_e

    .line 338
    .line 339
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 340
    .line 341
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 342
    .line 343
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    const/16 v5, 0x4c

    .line 348
    .line 349
    invoke-virtual {v2, v5, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    :cond_e
    if-eqz v24, :cond_f

    .line 353
    .line 354
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 355
    .line 356
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 357
    .line 358
    .line 359
    move-result v2

    .line 360
    if-eqz v2, :cond_f

    .line 361
    .line 362
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 363
    .line 364
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 365
    .line 366
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    const/16 v5, 0xce

    .line 371
    .line 372
    invoke-virtual {v2, v5, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 373
    .line 374
    .line 375
    :cond_f
    if-eqz v16, :cond_10

    .line 376
    .line 377
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 378
    .line 379
    invoke-virtual {v2}, Landroidx/databinding/p;->a()Z

    .line 380
    .line 381
    .line 382
    move-result v2

    .line 383
    if-eqz v2, :cond_10

    .line 384
    .line 385
    iget-object v2, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 386
    .line 387
    iget-object v2, v2, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 388
    .line 389
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    const/16 v5, 0xe9

    .line 394
    .line 395
    invoke-virtual {v2, v5, v3}, Landroidx/databinding/ViewDataBinding;->j0(ILjava/lang/Object;)Z

    .line 396
    .line 397
    .line 398
    :cond_10
    and-long v2, v22, v20

    .line 399
    .line 400
    cmp-long v2, v2, v25

    .line 401
    .line 402
    if-eqz v2, :cond_11

    .line 403
    .line 404
    iget-object v2, v1, Lq8/Nd;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 405
    .line 406
    invoke-static {v2, v12}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 407
    .line 408
    .line 409
    :cond_11
    const-wide/16 v2, 0x400

    .line 410
    .line 411
    and-long v2, v22, v2

    .line 412
    .line 413
    cmp-long v2, v2, v25

    .line 414
    .line 415
    if-eqz v2, :cond_12

    .line 416
    .line 417
    iget-object v2, v1, Lq8/Od;->h0:Landroid/widget/FrameLayout;

    .line 418
    .line 419
    iget-object v3, v1, Lq8/Od;->k0:LU8/c;

    .line 420
    .line 421
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 422
    .line 423
    .line 424
    :cond_12
    const-wide/16 v2, 0x481

    .line 425
    .line 426
    and-long v2, v22, v2

    .line 427
    .line 428
    cmp-long v2, v2, v25

    .line 429
    .line 430
    if-eqz v2, :cond_13

    .line 431
    .line 432
    iget-object v2, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 433
    .line 434
    invoke-static {v2, v0}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 435
    .line 436
    .line 437
    :cond_13
    and-long v2, v22, v18

    .line 438
    .line 439
    cmp-long v2, v2, v25

    .line 440
    .line 441
    if-eqz v2, :cond_14

    .line 442
    .line 443
    iget-object v2, v1, Lq8/Od;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 444
    .line 445
    invoke-static {v2, v4, v0}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 446
    .line 447
    .line 448
    :cond_14
    iget-object v0, v1, Lq8/Nd;->Y:Landroidx/databinding/p;

    .line 449
    .line 450
    iget-object v0, v0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 451
    .line 452
    if-eqz v0, :cond_15

    .line 453
    .line 454
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 455
    .line 456
    .line 457
    :cond_15
    return-void

    .line 458
    :catchall_0
    move-exception v0

    .line 459
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 460
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Od;->l0:J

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
    const-wide/16 v0, 0x400

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Od;->l0:J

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

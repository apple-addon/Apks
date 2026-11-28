.class public final Lq8/kd;
.super Lq8/id;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final o0:Landroidx/databinding/ViewDataBinding$f;

.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final j0:Lq8/zd;

.field public final k0:Lq8/vd;

.field public final l0:LU8/c;

.field public final m0:LU8/b;

.field public n0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/kd;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 8
    .line 9
    const-string v1, "small_list_d_item_end"

    .line 10
    .line 11
    filled-new-array {v1}, [Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x5

    .line 16
    filled-new-array {v2}, [I

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const v3, 0x7f0d0740

    .line 21
    .line 22
    .line 23
    filled-new-array {v3}, [I

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    const/4 v4, 0x1

    .line 28
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 29
    .line 30
    .line 31
    const-string v1, "small_list_d_start_collection"

    .line 32
    .line 33
    const-string v2, "small_list_d_mid_collection"

    .line 34
    .line 35
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const/4 v2, 0x3

    .line 40
    const/4 v3, 0x4

    .line 41
    filled-new-array {v2, v3}, [I

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const v3, 0x7f0d0745

    .line 46
    .line 47
    .line 48
    const v4, 0x7f0d0743

    .line 49
    .line 50
    .line 51
    filled-new-array {v3, v4}, [I

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const/4 v4, 0x2

    .line 56
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroid/util/SparseIntArray;

    .line 60
    .line 61
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 62
    .line 63
    .line 64
    sput-object v0, Lq8/kd;->p0:Landroid/util/SparseIntArray;

    .line 65
    .line 66
    const v1, 0x7f0a030c

    .line 67
    .line 68
    .line 69
    const/4 v2, 0x6

    .line 70
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/kd;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/kd;->p0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    invoke-static {p1, p2, v2, v0, v1}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x2

    .line 11
    aget-object v2, v0, v1

    .line 12
    .line 13
    move-object v6, v2

    .line 14
    check-cast v6, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    const/4 v2, 0x6

    .line 17
    aget-object v2, v0, v2

    .line 18
    .line 19
    move-object v7, v2

    .line 20
    check-cast v7, Landroid/view/View;

    .line 21
    .line 22
    const/4 v2, 0x5

    .line 23
    aget-object v2, v0, v2

    .line 24
    .line 25
    move-object v8, v2

    .line 26
    check-cast v8, Lq8/nd;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    aget-object v2, v0, v2

    .line 30
    .line 31
    move-object v9, v2

    .line 32
    check-cast v9, Landroid/widget/FrameLayout;

    .line 33
    .line 34
    move-object v3, p0

    .line 35
    move-object v4, p1

    .line 36
    move-object v5, p2

    .line 37
    invoke-direct/range {v3 .. v9}, Lq8/id;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Landroid/view/View;Lq8/nd;Landroid/widget/FrameLayout;)V

    .line 38
    .line 39
    .line 40
    const-wide/16 p0, -0x1

    .line 41
    .line 42
    iput-wide p0, v3, Lq8/kd;->n0:J

    .line 43
    .line 44
    const-class p0, Lq8/w0;

    .line 45
    .line 46
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, v3, Lq8/id;->X:Landroid/widget/LinearLayout;

    .line 50
    .line 51
    const/4 p1, 0x0

    .line 52
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget-object p0, v3, Lq8/id;->Z:Lq8/nd;

    .line 56
    .line 57
    if-eqz p0, :cond_0

    .line 58
    .line 59
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 60
    .line 61
    :cond_0
    const/4 p0, 0x1

    .line 62
    aget-object p2, v0, p0

    .line 63
    .line 64
    check-cast p2, Landroid/widget/RelativeLayout;

    .line 65
    .line 66
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    const/4 p2, 0x3

    .line 70
    aget-object p2, v0, p2

    .line 71
    .line 72
    check-cast p2, Lq8/zd;

    .line 73
    .line 74
    iput-object p2, v3, Lq8/kd;->j0:Lq8/zd;

    .line 75
    .line 76
    if-eqz p2, :cond_1

    .line 77
    .line 78
    iput-object v3, p2, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 79
    .line 80
    :cond_1
    const/4 p2, 0x4

    .line 81
    aget-object p2, v0, p2

    .line 82
    .line 83
    check-cast p2, Lq8/vd;

    .line 84
    .line 85
    iput-object p2, v3, Lq8/kd;->k0:Lq8/vd;

    .line 86
    .line 87
    if-eqz p2, :cond_2

    .line 88
    .line 89
    iput-object v3, p2, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 90
    .line 91
    :cond_2
    iget-object p2, v3, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 92
    .line 93
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    const p1, 0x7f0a02dc

    .line 97
    .line 98
    .line 99
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    new-instance p1, LU8/c;

    .line 103
    .line 104
    invoke-direct {p1, v3, v1}, LU8/c;-><init>(LU8/c$a;I)V

    .line 105
    .line 106
    .line 107
    iput-object p1, v3, Lq8/kd;->l0:LU8/c;

    .line 108
    .line 109
    new-instance p1, LU8/b;

    .line 110
    .line 111
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 112
    .line 113
    .line 114
    iput-object p1, v3, Lq8/kd;->m0:LU8/b;

    .line 115
    .line 116
    invoke-virtual {v3}, Lq8/kd;->x()V

    .line 117
    .line 118
    .line 119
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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/kd;->n0:J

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
    check-cast p3, Lq8/nd;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/kd;->n0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/id;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/id;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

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
    .locals 4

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
    iput-boolean p1, p0, Lq8/id;->f0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x4

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/kd;->n0:J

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
    const/16 v1, 0xc4

    .line 34
    .line 35
    if-ne v1, p1, :cond_1

    .line 36
    .line 37
    check-cast p2, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iput p1, p0, Lq8/id;->i0:F

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x8

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/kd;->n0:J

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
    const/16 v1, 0xd

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput-boolean p1, p0, Lq8/id;->g0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x10

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 89
    .line 90
    .line 91
    return v0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 94
    throw p1

    .line 95
    :cond_2
    const/16 v1, 0x150

    .line 96
    .line 97
    if-ne v1, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Ljava/lang/Integer;

    .line 100
    .line 101
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    iput p1, p0, Lq8/id;->d0:I

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 109
    .line 110
    const-wide/16 v2, 0x20

    .line 111
    .line 112
    or-long/2addr p1, v2

    .line 113
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 120
    .line 121
    .line 122
    return v0

    .line 123
    :catchall_3
    move-exception p1

    .line 124
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 125
    throw p1

    .line 126
    :cond_3
    const/16 v1, 0x5f

    .line 127
    .line 128
    if-ne v1, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 136
    .line 137
    const-wide/16 v2, 0x40

    .line 138
    .line 139
    or-long/2addr p1, v2

    .line 140
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 147
    .line 148
    .line 149
    return v0

    .line 150
    :catchall_4
    move-exception p1

    .line 151
    :try_start_9
    monitor-exit p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 152
    throw p1

    .line 153
    :cond_4
    const/16 v1, 0x2d

    .line 154
    .line 155
    if-ne v1, p1, :cond_5

    .line 156
    .line 157
    check-cast p2, Lq8/w0;

    .line 158
    .line 159
    iput-object p2, p0, Lq8/id;->h0:Lq8/w0;

    .line 160
    .line 161
    monitor-enter p0

    .line 162
    :try_start_a
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 163
    .line 164
    const-wide/16 v2, 0x80

    .line 165
    .line 166
    or-long/2addr p1, v2

    .line 167
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 168
    .line 169
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    .line 170
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 174
    .line 175
    .line 176
    return v0

    .line 177
    :catchall_5
    move-exception p1

    .line 178
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 179
    throw p1

    .line 180
    :cond_5
    const/16 v1, 0xe9

    .line 181
    .line 182
    if-ne v1, p1, :cond_6

    .line 183
    .line 184
    check-cast p2, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    iput-boolean p1, p0, Lq8/id;->e0:Z

    .line 191
    .line 192
    monitor-enter p0

    .line 193
    :try_start_c
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 194
    .line 195
    const-wide/16 v2, 0x100

    .line 196
    .line 197
    or-long/2addr p1, v2

    .line 198
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 199
    .line 200
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 201
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 205
    .line 206
    .line 207
    return v0

    .line 208
    :catchall_6
    move-exception p1

    .line 209
    :try_start_d
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    .line 210
    throw p1

    .line 211
    :cond_6
    const/16 v1, 0x5c

    .line 212
    .line 213
    if-ne v1, p1, :cond_7

    .line 214
    .line 215
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 216
    .line 217
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 218
    .line 219
    .line 220
    iput-object p2, p0, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 221
    .line 222
    monitor-enter p0

    .line 223
    :try_start_e
    iget-wide p1, p0, Lq8/kd;->n0:J

    .line 224
    .line 225
    const-wide/16 v2, 0x2

    .line 226
    .line 227
    or-long/2addr p1, v2

    .line 228
    iput-wide p1, p0, Lq8/kd;->n0:J

    .line 229
    .line 230
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .line 231
    invoke-virtual {p0, v1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 235
    .line 236
    .line 237
    return v0

    .line 238
    :catchall_7
    move-exception p1

    .line 239
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 240
    throw p1

    .line 241
    :cond_7
    const/4 p0, 0x0

    .line 242
    return p0
.end method

.method public final l()V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/kd;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/kd;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/id;->f0:Z

    .line 12
    .line 13
    iget v6, v1, Lq8/id;->i0:F

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/id;->g0:Z

    .line 16
    .line 17
    iget v8, v1, Lq8/id;->d0:I

    .line 18
    .line 19
    iget-object v9, v1, Lq8/id;->c0:Lcom/apple/android/music/common/R0;

    .line 20
    .line 21
    iget-object v10, v1, Lq8/id;->h0:Lq8/w0;

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/id;->e0:Z

    .line 24
    .line 25
    iget-object v12, v1, Lq8/id;->b0:Lcom/apple/android/music/model/CollectionItemView;

    .line 26
    .line 27
    const-wide/16 v13, 0x204

    .line 28
    .line 29
    and-long/2addr v13, v2

    .line 30
    cmp-long v13, v13, v4

    .line 31
    .line 32
    const-wide/16 v14, 0x208

    .line 33
    .line 34
    and-long/2addr v14, v2

    .line 35
    cmp-long v14, v14, v4

    .line 36
    .line 37
    const-wide/16 v15, 0x210

    .line 38
    .line 39
    and-long/2addr v15, v2

    .line 40
    cmp-long v15, v15, v4

    .line 41
    .line 42
    const-wide/16 v16, 0x220

    .line 43
    .line 44
    and-long v16, v2, v16

    .line 45
    .line 46
    cmp-long v16, v16, v4

    .line 47
    .line 48
    const-wide/16 v17, 0x240

    .line 49
    .line 50
    and-long v17, v2, v17

    .line 51
    .line 52
    cmp-long v17, v17, v4

    .line 53
    .line 54
    const-wide/16 v18, 0x280

    .line 55
    .line 56
    and-long v18, v2, v18

    .line 57
    .line 58
    cmp-long v18, v18, v4

    .line 59
    .line 60
    const-wide/16 v19, 0x300

    .line 61
    .line 62
    and-long v19, v2, v19

    .line 63
    .line 64
    cmp-long v19, v19, v4

    .line 65
    .line 66
    const-wide/16 v20, 0x202

    .line 67
    .line 68
    and-long v20, v2, v20

    .line 69
    .line 70
    cmp-long v20, v20, v4

    .line 71
    .line 72
    if-eqz v15, :cond_0

    .line 73
    .line 74
    iget-object v15, v1, Lq8/id;->Z:Lq8/nd;

    .line 75
    .line 76
    invoke-virtual {v15, v7}, Lq8/nd;->o0(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v15, v1, Lq8/kd;->j0:Lq8/zd;

    .line 80
    .line 81
    invoke-virtual {v15, v7}, Lq8/zd;->o0(Z)V

    .line 82
    .line 83
    .line 84
    :cond_0
    if-eqz v18, :cond_1

    .line 85
    .line 86
    iget-object v7, v1, Lq8/id;->Z:Lq8/nd;

    .line 87
    .line 88
    invoke-virtual {v7, v10}, Lq8/nd;->p0(Lq8/w0;)V

    .line 89
    .line 90
    .line 91
    iget-object v7, v1, Lq8/kd;->j0:Lq8/zd;

    .line 92
    .line 93
    invoke-virtual {v7, v10}, Lq8/zd;->p0(Lq8/w0;)V

    .line 94
    .line 95
    .line 96
    :cond_1
    if-eqz v20, :cond_2

    .line 97
    .line 98
    iget-object v7, v1, Lq8/id;->Z:Lq8/nd;

    .line 99
    .line 100
    invoke-virtual {v7, v12}, Lq8/nd;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 101
    .line 102
    .line 103
    iget-object v7, v1, Lq8/kd;->j0:Lq8/zd;

    .line 104
    .line 105
    invoke-virtual {v7, v12}, Lq8/zd;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 106
    .line 107
    .line 108
    iget-object v7, v1, Lq8/kd;->k0:Lq8/vd;

    .line 109
    .line 110
    invoke-virtual {v7, v12}, Lq8/vd;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 111
    .line 112
    .line 113
    :cond_2
    if-eqz v17, :cond_3

    .line 114
    .line 115
    iget-object v7, v1, Lq8/id;->Z:Lq8/nd;

    .line 116
    .line 117
    invoke-virtual {v7, v9}, Lq8/nd;->r0(Lcom/apple/android/music/common/R0;)V

    .line 118
    .line 119
    .line 120
    iget-object v7, v1, Lq8/kd;->j0:Lq8/zd;

    .line 121
    .line 122
    invoke-virtual {v7, v9}, Lq8/zd;->r0(Lcom/apple/android/music/common/R0;)V

    .line 123
    .line 124
    .line 125
    :cond_3
    if-eqz v13, :cond_4

    .line 126
    .line 127
    iget-object v7, v1, Lq8/id;->Z:Lq8/nd;

    .line 128
    .line 129
    invoke-virtual {v7, v0}, Lq8/nd;->t0(Z)V

    .line 130
    .line 131
    .line 132
    iget-object v7, v1, Lq8/kd;->j0:Lq8/zd;

    .line 133
    .line 134
    invoke-virtual {v7, v0}, Lq8/zd;->s0(Z)V

    .line 135
    .line 136
    .line 137
    :cond_4
    if-eqz v19, :cond_5

    .line 138
    .line 139
    iget-object v0, v1, Lq8/id;->Z:Lq8/nd;

    .line 140
    .line 141
    invoke-virtual {v0, v11}, Lq8/nd;->u0(Z)V

    .line 142
    .line 143
    .line 144
    iget-object v0, v1, Lq8/kd;->j0:Lq8/zd;

    .line 145
    .line 146
    invoke-virtual {v0, v11}, Lq8/zd;->t0(Z)V

    .line 147
    .line 148
    .line 149
    :cond_5
    if-eqz v16, :cond_6

    .line 150
    .line 151
    iget-object v0, v1, Lq8/id;->Z:Lq8/nd;

    .line 152
    .line 153
    invoke-virtual {v0, v8}, Lq8/nd;->setPosition(I)V

    .line 154
    .line 155
    .line 156
    iget-object v0, v1, Lq8/kd;->j0:Lq8/zd;

    .line 157
    .line 158
    invoke-virtual {v0, v8}, Lq8/zd;->setPosition(I)V

    .line 159
    .line 160
    .line 161
    :cond_6
    if-eqz v14, :cond_7

    .line 162
    .line 163
    iget-object v0, v1, Lq8/kd;->j0:Lq8/zd;

    .line 164
    .line 165
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    iget-object v0, v1, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 169
    .line 170
    invoke-static {v0, v6}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 171
    .line 172
    .line 173
    iget-object v0, v1, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 174
    .line 175
    invoke-static {v0, v6}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 176
    .line 177
    .line 178
    :cond_7
    const-wide/16 v6, 0x200

    .line 179
    .line 180
    and-long/2addr v2, v6

    .line 181
    cmp-long v0, v2, v4

    .line 182
    .line 183
    if-eqz v0, :cond_8

    .line 184
    .line 185
    iget-object v0, v1, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 186
    .line 187
    iget-object v2, v1, Lq8/kd;->m0:LU8/b;

    .line 188
    .line 189
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v1, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 193
    .line 194
    iget-object v2, v1, Lq8/kd;->l0:LU8/c;

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 197
    .line 198
    .line 199
    iget-object v0, v1, Lq8/id;->h0:Lq8/w0;

    .line 200
    .line 201
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 202
    .line 203
    .line 204
    move-result-object v2

    .line 205
    iget-object v3, v1, Lq8/id;->a0:Landroid/widget/FrameLayout;

    .line 206
    .line 207
    const/4 v4, 0x0

    .line 208
    const/4 v5, 0x0

    .line 209
    const/4 v6, 0x0

    .line 210
    const/4 v7, 0x0

    .line 211
    invoke-interface/range {v2 .. v7}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 212
    .line 213
    .line 214
    :cond_8
    iget-object v0, v1, Lq8/kd;->j0:Lq8/zd;

    .line 215
    .line 216
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 217
    .line 218
    .line 219
    iget-object v0, v1, Lq8/kd;->k0:Lq8/vd;

    .line 220
    .line 221
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 222
    .line 223
    .line 224
    iget-object v0, v1, Lq8/id;->Z:Lq8/nd;

    .line 225
    .line 226
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :catchall_0
    move-exception v0

    .line 231
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 232
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/kd;->n0:J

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
    iget-object v0, p0, Lq8/kd;->j0:Lq8/zd;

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
    iget-object v0, p0, Lq8/kd;->k0:Lq8/vd;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    return v1

    .line 34
    :cond_2
    iget-object p0, p0, Lq8/id;->Z:Lq8/nd;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->v()Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    return v1

    .line 43
    :cond_3
    const/4 p0, 0x0

    .line 44
    return p0

    .line 45
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw v0
.end method

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x200

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/kd;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/kd;->j0:Lq8/zd;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/kd;->k0:Lq8/vd;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/id;->Z:Lq8/nd;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0
.end method

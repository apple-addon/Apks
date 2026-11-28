.class public final Lq8/Q9;
.super Lq8/P9;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final p0:Landroidx/databinding/ViewDataBinding$f;

.field public static final q0:Landroid/util/SparseIntArray;


# instance fields
.field public final g0:Landroid/widget/RelativeLayout;

.field public final h0:Lq8/Oc;

.field public final i0:Lcom/apple/android/music/common/CustomImageView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:LU8/c;

.field public final m0:LU8/b;

.field public final n0:LU8/b;

.field public o0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/Q9;->p0:Landroidx/databinding/ViewDataBinding$f;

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
    const/16 v2, 0x8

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
    const/4 v4, 0x2

    .line 30
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Landroid/util/SparseIntArray;

    .line 34
    .line 35
    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lq8/Q9;->q0:Landroid/util/SparseIntArray;

    .line 39
    .line 40
    const v1, 0x7f0a070b

    .line 41
    .line 42
    .line 43
    const/16 v2, 0x9

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/Q9;->p0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/Q9;->q0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v2, 0xa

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
    aget-object v2, v0, v1

    .line 13
    .line 14
    move-object v6, v2

    .line 15
    check-cast v6, Landroid/widget/ImageView;

    .line 16
    .line 17
    const/4 v2, 0x6

    .line 18
    aget-object v2, v0, v2

    .line 19
    .line 20
    move-object v7, v2

    .line 21
    check-cast v7, Lcom/apple/android/music/common/views/TintableImageView;

    .line 22
    .line 23
    const/4 v2, 0x2

    .line 24
    aget-object v3, v0, v2

    .line 25
    .line 26
    move-object v8, v3

    .line 27
    check-cast v8, Landroid/widget/FrameLayout;

    .line 28
    .line 29
    const/16 v3, 0x9

    .line 30
    .line 31
    aget-object v3, v0, v3

    .line 32
    .line 33
    check-cast v3, Landroid/widget/LinearLayout;

    .line 34
    .line 35
    const/4 v3, 0x7

    .line 36
    aget-object v3, v0, v3

    .line 37
    .line 38
    move-object v9, v3

    .line 39
    check-cast v9, Lcom/apple/android/music/common/TrackActionButton;

    .line 40
    .line 41
    move-object v3, p0

    .line 42
    move-object v4, p1

    .line 43
    move-object v5, p2

    .line 44
    invoke-direct/range {v3 .. v9}, Lq8/P9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/TrackActionButton;)V

    .line 45
    .line 46
    .line 47
    const-wide/16 p0, -0x1

    .line 48
    .line 49
    iput-wide p0, v3, Lq8/Q9;->o0:J

    .line 50
    .line 51
    const-class p0, Lq8/w0;

    .line 52
    .line 53
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v3, Lq8/P9;->X:Landroid/widget/ImageView;

    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v3, Lq8/P9;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 63
    .line 64
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v3, Lq8/P9;->Z:Landroid/widget/FrameLayout;

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    aget-object p0, v0, p0

    .line 74
    .line 75
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 76
    .line 77
    iput-object p0, v3, Lq8/Q9;->g0:Landroid/widget/RelativeLayout;

    .line 78
    .line 79
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    const/16 p0, 0x8

    .line 83
    .line 84
    aget-object p0, v0, p0

    .line 85
    .line 86
    check-cast p0, Lq8/Oc;

    .line 87
    .line 88
    iput-object p0, v3, Lq8/Q9;->h0:Lq8/Oc;

    .line 89
    .line 90
    if-eqz p0, :cond_0

    .line 91
    .line 92
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 93
    .line 94
    :cond_0
    const/4 p0, 0x3

    .line 95
    aget-object p2, v0, p0

    .line 96
    .line 97
    check-cast p2, Lcom/apple/android/music/common/CustomImageView;

    .line 98
    .line 99
    iput-object p2, v3, Lq8/Q9;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 100
    .line 101
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    const/4 p2, 0x4

    .line 105
    aget-object p2, v0, p2

    .line 106
    .line 107
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 108
    .line 109
    iput-object p2, v3, Lq8/Q9;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    const/4 p2, 0x5

    .line 115
    aget-object p2, v0, p2

    .line 116
    .line 117
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 118
    .line 119
    iput-object p2, v3, Lq8/Q9;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 120
    .line 121
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 122
    .line 123
    .line 124
    iget-object p2, v3, Lq8/P9;->a0:Lcom/apple/android/music/common/TrackActionButton;

    .line 125
    .line 126
    invoke-virtual {p2, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    const p1, 0x7f0a02dc

    .line 130
    .line 131
    .line 132
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    new-instance p1, LU8/c;

    .line 136
    .line 137
    invoke-direct {p1, v3, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 138
    .line 139
    .line 140
    iput-object p1, v3, Lq8/Q9;->l0:LU8/c;

    .line 141
    .line 142
    new-instance p1, LU8/b;

    .line 143
    .line 144
    invoke-direct {p1, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 145
    .line 146
    .line 147
    iput-object p1, v3, Lq8/Q9;->m0:LU8/b;

    .line 148
    .line 149
    new-instance p1, LU8/b;

    .line 150
    .line 151
    invoke-direct {p1, v3, p0}, LU8/b;-><init>(LU8/b$a;I)V

    .line 152
    .line 153
    .line 154
    iput-object p1, v3, Lq8/Q9;->n0:LU8/b;

    .line 155
    .line 156
    invoke-virtual {v3}, Lq8/Q9;->x()V

    .line 157
    .line 158
    .line 159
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
    check-cast p3, Lcom/apple/android/music/model/BaseShow;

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
    iget-wide p2, p0, Lq8/Q9;->o0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Q9;->o0:J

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
    const/16 p3, 0xbe

    .line 23
    .line 24
    if-ne p2, p3, :cond_2

    .line 25
    .line 26
    monitor-enter p0

    .line 27
    :try_start_1
    iget-wide p2, p0, Lq8/Q9;->o0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Q9;->o0:J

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
    :goto_0
    const/4 p0, 0x0

    .line 40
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
    const/4 v0, 0x3

    .line 5
    if-eq p2, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object p2, p0, Lq8/P9;->c0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/P9;->d0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/P9;->b0:Lcom/apple/android/music/model/BaseShow;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/P9;->c0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/P9;->d0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/P9;->b0:Lcom/apple/android/music/model/BaseShow;

    .line 25
    .line 26
    if-eqz p2, :cond_2

    .line 27
    .line 28
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 29
    .line 30
    .line 31
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/P9;->c0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/P9;->d0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/P9;->b0:Lcom/apple/android/music/model/BaseShow;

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
    iput-boolean p1, p0, Lq8/P9;->e0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Q9;->o0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Q9;->o0:J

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
    const/16 v1, 0xd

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
    iput-boolean p1, p0, Lq8/P9;->f0:Z

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Q9;->o0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Q9;->o0:J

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
    const/16 v1, 0x150

    .line 65
    .line 66
    if-ne v1, p1, :cond_2

    .line 67
    .line 68
    check-cast p2, Ljava/lang/Integer;

    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    iput p1, p0, Lq8/P9;->d0:I

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Q9;->o0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/Q9;->o0:J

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
    const/4 v1, 0x0

    .line 96
    const/16 v2, 0x5c

    .line 97
    .line 98
    if-ne v2, p1, :cond_3

    .line 99
    .line 100
    check-cast p2, Lcom/apple/android/music/model/BaseShow;

    .line 101
    .line 102
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 103
    .line 104
    .line 105
    iput-object p2, p0, Lq8/P9;->b0:Lcom/apple/android/music/model/BaseShow;

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/Q9;->o0:J

    .line 109
    .line 110
    const-wide/16 v3, 0x1

    .line 111
    .line 112
    or-long/2addr p1, v3

    .line 113
    iput-wide p1, p0, Lq8/Q9;->o0:J

    .line 114
    .line 115
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 116
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x5f

    .line 127
    .line 128
    if-ne v2, p1, :cond_4

    .line 129
    .line 130
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    iput-object p2, p0, Lq8/P9;->c0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/Q9;->o0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/Q9;->o0:J

    .line 141
    .line 142
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 143
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 34

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Q9;->o0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Q9;->o0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v10, v1, Lq8/P9;->e0:Z

    .line 12
    .line 13
    iget-boolean v11, v1, Lq8/P9;->f0:Z

    .line 14
    .line 15
    iget-object v15, v1, Lq8/P9;->b0:Lcom/apple/android/music/model/BaseShow;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/P9;->c0:Lcom/apple/android/music/common/R0;

    .line 18
    .line 19
    const-wide/16 v6, 0x57

    .line 20
    .line 21
    and-long v12, v2, v6

    .line 22
    .line 23
    cmp-long v0, v12, v4

    .line 24
    .line 25
    const-wide/16 v12, 0x42

    .line 26
    .line 27
    const/4 v14, 0x0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    and-long v16, v2, v12

    .line 31
    .line 32
    cmp-long v0, v16, v4

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    if-eqz v10, :cond_0

    .line 37
    .line 38
    const-wide/16 v16, 0x4000

    .line 39
    .line 40
    :goto_0
    or-long v2, v2, v16

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    const-wide/16 v16, 0x2000

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :goto_1
    and-long v16, v2, v12

    .line 47
    .line 48
    cmp-long v0, v16, v4

    .line 49
    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    if-eqz v10, :cond_2

    .line 53
    .line 54
    const/16 v0, 0x8

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    move v0, v14

    .line 58
    :goto_2
    const-wide/16 v16, 0x77

    .line 59
    .line 60
    and-long v16, v2, v16

    .line 61
    .line 62
    cmp-long v16, v16, v4

    .line 63
    .line 64
    const-wide/16 v17, 0x61

    .line 65
    .line 66
    const/16 v19, 0x0

    .line 67
    .line 68
    const-wide/16 v20, 0x41

    .line 69
    .line 70
    const/16 v22, 0x0

    .line 71
    .line 72
    if-eqz v16, :cond_c

    .line 73
    .line 74
    and-long v23, v2, v20

    .line 75
    .line 76
    cmp-long v16, v23, v4

    .line 77
    .line 78
    if-eqz v16, :cond_a

    .line 79
    .line 80
    if-eqz v15, :cond_3

    .line 81
    .line 82
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseShow;->isExplicit()Z

    .line 83
    .line 84
    .line 85
    move-result v23

    .line 86
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v24

    .line 90
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseShow;->getSubTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v25

    .line 94
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 95
    .line 96
    .line 97
    move-result v26

    .line 98
    goto :goto_3

    .line 99
    :cond_3
    move/from16 v23, v14

    .line 100
    .line 101
    move/from16 v26, v23

    .line 102
    .line 103
    move-object/from16 v24, v22

    .line 104
    .line 105
    move-object/from16 v25, v24

    .line 106
    .line 107
    :goto_3
    if-nez v25, :cond_4

    .line 108
    .line 109
    const/16 v27, 0x1

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_4
    move/from16 v27, v14

    .line 113
    .line 114
    :goto_4
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    .line 116
    .line 117
    move-result-object v26

    .line 118
    invoke-static/range {v26 .. v26}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 119
    .line 120
    .line 121
    move-result v26

    .line 122
    if-eqz v16, :cond_6

    .line 123
    .line 124
    if-eqz v27, :cond_5

    .line 125
    .line 126
    const-wide/16 v28, 0x100

    .line 127
    .line 128
    :goto_5
    or-long v2, v2, v28

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_5
    const-wide/16 v28, 0x80

    .line 132
    .line 133
    goto :goto_5

    .line 134
    :cond_6
    :goto_6
    and-long v28, v2, v20

    .line 135
    .line 136
    cmp-long v16, v28, v4

    .line 137
    .line 138
    if-eqz v16, :cond_8

    .line 139
    .line 140
    if-eqz v26, :cond_7

    .line 141
    .line 142
    const-wide/32 v28, 0x10400

    .line 143
    .line 144
    .line 145
    :goto_7
    or-long v2, v2, v28

    .line 146
    .line 147
    goto :goto_8

    .line 148
    :cond_7
    const-wide/32 v28, 0x8200

    .line 149
    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_8
    :goto_8
    move-wide/from16 v28, v4

    .line 153
    .line 154
    if-eqz v26, :cond_9

    .line 155
    .line 156
    goto :goto_9

    .line 157
    :cond_9
    iget-object v4, v1, Lq8/Q9;->g0:Landroid/widget/RelativeLayout;

    .line 158
    .line 159
    invoke-virtual {v4}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    const v5, 0x7f07050c

    .line 164
    .line 165
    .line 166
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 167
    .line 168
    .line 169
    move-result v19

    .line 170
    goto :goto_9

    .line 171
    :cond_a
    move-wide/from16 v28, v4

    .line 172
    .line 173
    move/from16 v23, v14

    .line 174
    .line 175
    move/from16 v26, v23

    .line 176
    .line 177
    move/from16 v27, v26

    .line 178
    .line 179
    move-object/from16 v24, v22

    .line 180
    .line 181
    move-object/from16 v25, v24

    .line 182
    .line 183
    :goto_9
    and-long v4, v2, v17

    .line 184
    .line 185
    cmp-long v4, v4, v28

    .line 186
    .line 187
    if-eqz v4, :cond_b

    .line 188
    .line 189
    if-eqz v15, :cond_b

    .line 190
    .line 191
    invoke-virtual {v15}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    move/from16 v5, v19

    .line 196
    .line 197
    :goto_a
    move-wide/from16 v32, v6

    .line 198
    .line 199
    move/from16 v6, v23

    .line 200
    .line 201
    move-object/from16 v7, v24

    .line 202
    .line 203
    move-wide/from16 v23, v32

    .line 204
    .line 205
    goto :goto_b

    .line 206
    :cond_b
    move/from16 v5, v19

    .line 207
    .line 208
    move-object/from16 v4, v22

    .line 209
    .line 210
    goto :goto_a

    .line 211
    :cond_c
    move-wide/from16 v28, v4

    .line 212
    .line 213
    move-wide/from16 v23, v6

    .line 214
    .line 215
    move v6, v14

    .line 216
    move/from16 v26, v6

    .line 217
    .line 218
    move/from16 v27, v26

    .line 219
    .line 220
    move/from16 v5, v19

    .line 221
    .line 222
    move-object/from16 v4, v22

    .line 223
    .line 224
    move-object v7, v4

    .line 225
    move-object/from16 v25, v7

    .line 226
    .line 227
    :goto_b
    and-long v30, v2, v20

    .line 228
    .line 229
    cmp-long v16, v30, v28

    .line 230
    .line 231
    if-eqz v16, :cond_e

    .line 232
    .line 233
    if-eqz v27, :cond_d

    .line 234
    .line 235
    const-string v25, ""

    .line 236
    .line 237
    :cond_d
    invoke-static/range {v25 .. v25}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 238
    .line 239
    .line 240
    move-result-object v22

    .line 241
    :cond_e
    move-object/from16 v8, v22

    .line 242
    .line 243
    const-wide/16 v30, 0x400

    .line 244
    .line 245
    and-long v30, v2, v30

    .line 246
    .line 247
    cmp-long v19, v30, v28

    .line 248
    .line 249
    if-eqz v19, :cond_12

    .line 250
    .line 251
    invoke-static {v15}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 252
    .line 253
    .line 254
    move-result v22

    .line 255
    if-eqz v19, :cond_10

    .line 256
    .line 257
    if-eqz v22, :cond_f

    .line 258
    .line 259
    const-wide/16 v30, 0x1000

    .line 260
    .line 261
    :goto_c
    or-long v2, v2, v30

    .line 262
    .line 263
    goto :goto_d

    .line 264
    :cond_f
    const-wide/16 v30, 0x800

    .line 265
    .line 266
    goto :goto_c

    .line 267
    :cond_10
    :goto_d
    if-eqz v22, :cond_11

    .line 268
    .line 269
    goto :goto_e

    .line 270
    :cond_11
    const/16 v19, 0x4

    .line 271
    .line 272
    goto :goto_f

    .line 273
    :cond_12
    :goto_e
    move/from16 v19, v14

    .line 274
    .line 275
    :goto_f
    and-long v20, v2, v20

    .line 276
    .line 277
    cmp-long v20, v20, v28

    .line 278
    .line 279
    if-eqz v20, :cond_14

    .line 280
    .line 281
    if-eqz v26, :cond_13

    .line 282
    .line 283
    move/from16 v16, v19

    .line 284
    .line 285
    goto :goto_10

    .line 286
    :cond_13
    const/16 v16, 0x8

    .line 287
    .line 288
    :goto_10
    move/from16 v14, v16

    .line 289
    .line 290
    :cond_14
    if-eqz v20, :cond_15

    .line 291
    .line 292
    move-wide/from16 v19, v12

    .line 293
    .line 294
    iget-object v12, v1, Lq8/P9;->X:Landroid/widget/ImageView;

    .line 295
    .line 296
    invoke-virtual {v12, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 297
    .line 298
    .line 299
    iget-object v12, v1, Lq8/Q9;->g0:Landroid/widget/RelativeLayout;

    .line 300
    .line 301
    invoke-static {v12, v5}, LI2/f;->e(Landroid/view/View;F)V

    .line 302
    .line 303
    .line 304
    iget-object v5, v1, Lq8/Q9;->h0:Lq8/Oc;

    .line 305
    .line 306
    invoke-virtual {v5, v15}, Lq8/Oc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 307
    .line 308
    .line 309
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 310
    .line 311
    invoke-interface {v5}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 312
    .line 313
    .line 314
    move-result-object v5

    .line 315
    iget-object v12, v1, Lq8/Q9;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 316
    .line 317
    invoke-virtual {v5, v12, v15}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 318
    .line 319
    .line 320
    iget-object v5, v1, Lq8/Q9;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 321
    .line 322
    invoke-static {v5, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    iget-object v5, v1, Lq8/Q9;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 326
    .line 327
    invoke-static {v5, v15}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 328
    .line 329
    .line 330
    iget-object v5, v1, Lq8/Q9;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 331
    .line 332
    invoke-static {v5, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 333
    .line 334
    .line 335
    iget-object v5, v1, Lq8/Q9;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 336
    .line 337
    invoke-static {v5, v15}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 338
    .line 339
    .line 340
    iget-object v5, v1, Lq8/Q9;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 341
    .line 342
    invoke-static {v5, v15}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 343
    .line 344
    .line 345
    iget-object v5, v1, Lq8/Q9;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 346
    .line 347
    invoke-static {v5, v6, v7}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 348
    .line 349
    .line 350
    goto :goto_11

    .line 351
    :cond_15
    move-wide/from16 v19, v12

    .line 352
    .line 353
    :goto_11
    const-wide/16 v5, 0x40

    .line 354
    .line 355
    and-long/2addr v5, v2

    .line 356
    cmp-long v5, v5, v28

    .line 357
    .line 358
    if-eqz v5, :cond_16

    .line 359
    .line 360
    iget-object v5, v1, Lq8/P9;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 361
    .line 362
    iget-object v6, v1, Lq8/Q9;->n0:LU8/b;

    .line 363
    .line 364
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 365
    .line 366
    .line 367
    iget-object v5, v1, Lq8/Q9;->g0:Landroid/widget/RelativeLayout;

    .line 368
    .line 369
    iget-object v6, v1, Lq8/Q9;->m0:LU8/b;

    .line 370
    .line 371
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 372
    .line 373
    .line 374
    iget-object v5, v1, Lq8/Q9;->g0:Landroid/widget/RelativeLayout;

    .line 375
    .line 376
    iget-object v6, v1, Lq8/Q9;->l0:LU8/c;

    .line 377
    .line 378
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 379
    .line 380
    .line 381
    :cond_16
    and-long v5, v2, v19

    .line 382
    .line 383
    cmp-long v5, v5, v28

    .line 384
    .line 385
    if-eqz v5, :cond_17

    .line 386
    .line 387
    iget-object v5, v1, Lq8/P9;->Y:Lcom/apple/android/music/common/views/TintableImageView;

    .line 388
    .line 389
    invoke-virtual {v5, v0}, Landroid/view/View;->setVisibility(I)V

    .line 390
    .line 391
    .line 392
    :cond_17
    and-long v5, v2, v17

    .line 393
    .line 394
    cmp-long v0, v5, v28

    .line 395
    .line 396
    if-eqz v0, :cond_18

    .line 397
    .line 398
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 399
    .line 400
    move-object v12, v0

    .line 401
    check-cast v12, Lq8/w0;

    .line 402
    .line 403
    iget-object v13, v1, Lq8/Q9;->i0:Lcom/apple/android/music/common/CustomImageView;

    .line 404
    .line 405
    const/16 v19, 0x0

    .line 406
    .line 407
    const/16 v20, 0x0

    .line 408
    .line 409
    const/16 v16, 0x0

    .line 410
    .line 411
    const/16 v17, 0x0

    .line 412
    .line 413
    const/16 v18, 0x0

    .line 414
    .line 415
    const/16 v21, 0x0

    .line 416
    .line 417
    const/16 v22, 0x0

    .line 418
    .line 419
    move-object v14, v4

    .line 420
    invoke-static/range {v12 .. v22}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 421
    .line 422
    .line 423
    :cond_18
    and-long v2, v2, v23

    .line 424
    .line 425
    cmp-long v0, v2, v28

    .line 426
    .line 427
    if-eqz v0, :cond_19

    .line 428
    .line 429
    iget-object v6, v1, Lq8/P9;->a0:Lcom/apple/android/music/common/TrackActionButton;

    .line 430
    .line 431
    const/4 v13, 0x0

    .line 432
    const/4 v14, 0x0

    .line 433
    const/4 v8, 0x0

    .line 434
    const/4 v12, 0x0

    .line 435
    move-object v7, v15

    .line 436
    const/4 v15, 0x1

    .line 437
    const/16 v16, 0x0

    .line 438
    .line 439
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 440
    .line 441
    .line 442
    :cond_19
    iget-object v0, v1, Lq8/Q9;->h0:Lq8/Oc;

    .line 443
    .line 444
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 445
    .line 446
    .line 447
    return-void

    .line 448
    :catchall_0
    move-exception v0

    .line 449
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 450
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Q9;->o0:J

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
    iget-object p0, p0, Lq8/Q9;->h0:Lq8/Oc;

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
    const-wide/16 v0, 0x40

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Q9;->o0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Q9;->h0:Lq8/Oc;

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

.class public final Lq8/Y7;
.super Lq8/X7;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final o0:Landroidx/databinding/ViewDataBinding$f;

.field public static final p0:Landroid/util/SparseIntArray;


# instance fields
.field public final g0:Landroid/widget/RelativeLayout;

.field public final h0:Lq8/Oc;

.field public final i0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:LU8/c;

.field public final l0:LU8/b;

.field public final m0:LU8/b;

.field public n0:J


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
    sput-object v0, Lq8/Y7;->o0:Landroidx/databinding/ViewDataBinding$f;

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
    sput-object v0, Lq8/Y7;->p0:Landroid/util/SparseIntArray;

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
    .locals 12

    .line 1
    sget-object v0, Lq8/Y7;->o0:Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    sget-object v1, Lq8/Y7;->p0:Landroid/util/SparseIntArray;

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
    const/4 v1, 0x3

    .line 12
    aget-object v2, v0, v1

    .line 13
    .line 14
    move-object v6, v2

    .line 15
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    aget-object v3, v0, v2

    .line 19
    .line 20
    move-object v7, v3

    .line 21
    check-cast v7, Landroid/widget/ImageView;

    .line 22
    .line 23
    const/4 v3, 0x6

    .line 24
    aget-object v3, v0, v3

    .line 25
    .line 26
    move-object v8, v3

    .line 27
    check-cast v8, Lcom/apple/android/music/common/views/TintableImageView;

    .line 28
    .line 29
    const/4 v11, 0x2

    .line 30
    aget-object v3, v0, v11

    .line 31
    .line 32
    move-object v9, v3

    .line 33
    check-cast v9, Landroid/widget/FrameLayout;

    .line 34
    .line 35
    const/16 v3, 0x9

    .line 36
    .line 37
    aget-object v3, v0, v3

    .line 38
    .line 39
    check-cast v3, Landroid/widget/LinearLayout;

    .line 40
    .line 41
    const/4 v3, 0x7

    .line 42
    aget-object v3, v0, v3

    .line 43
    .line 44
    move-object v10, v3

    .line 45
    check-cast v10, Lcom/apple/android/music/common/TrackActionButton;

    .line 46
    .line 47
    move-object v3, p0

    .line 48
    move-object v4, p1

    .line 49
    move-object v5, p2

    .line 50
    invoke-direct/range {v3 .. v10}, Lq8/X7;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/CustomImageView;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/TrackActionButton;)V

    .line 51
    .line 52
    .line 53
    const-wide/16 p0, -0x1

    .line 54
    .line 55
    iput-wide p0, v3, Lq8/Y7;->n0:J

    .line 56
    .line 57
    const-class p0, Lq8/w0;

    .line 58
    .line 59
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v3, Lq8/X7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    iget-object p0, v3, Lq8/X7;->Y:Landroid/widget/ImageView;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    iget-object p0, v3, Lq8/X7;->Z:Lcom/apple/android/music/common/views/TintableImageView;

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    iget-object p0, v3, Lq8/X7;->a0:Landroid/widget/FrameLayout;

    .line 79
    .line 80
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    const/4 p0, 0x0

    .line 84
    aget-object p0, v0, p0

    .line 85
    .line 86
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 87
    .line 88
    iput-object p0, v3, Lq8/Y7;->g0:Landroid/widget/RelativeLayout;

    .line 89
    .line 90
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    const/16 p0, 0x8

    .line 94
    .line 95
    aget-object p0, v0, p0

    .line 96
    .line 97
    check-cast p0, Lq8/Oc;

    .line 98
    .line 99
    iput-object p0, v3, Lq8/Y7;->h0:Lq8/Oc;

    .line 100
    .line 101
    if-eqz p0, :cond_0

    .line 102
    .line 103
    iput-object v3, p0, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 104
    .line 105
    :cond_0
    const/4 p0, 0x4

    .line 106
    aget-object p0, v0, p0

    .line 107
    .line 108
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 109
    .line 110
    iput-object p0, v3, Lq8/Y7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const/4 p0, 0x5

    .line 116
    aget-object p0, v0, p0

    .line 117
    .line 118
    check-cast p0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 119
    .line 120
    iput-object p0, v3, Lq8/Y7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    iget-object p0, v3, Lq8/X7;->b0:Lcom/apple/android/music/common/TrackActionButton;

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
    invoke-virtual {v5, p0, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    new-instance p0, LU8/c;

    .line 137
    .line 138
    invoke-direct {p0, v3, v11}, LU8/c;-><init>(LU8/c$a;I)V

    .line 139
    .line 140
    .line 141
    iput-object p0, v3, Lq8/Y7;->k0:LU8/c;

    .line 142
    .line 143
    new-instance p0, LU8/b;

    .line 144
    .line 145
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 146
    .line 147
    .line 148
    iput-object p0, v3, Lq8/Y7;->l0:LU8/b;

    .line 149
    .line 150
    new-instance p0, LU8/b;

    .line 151
    .line 152
    invoke-direct {p0, v3, v2}, LU8/b;-><init>(LU8/b$a;I)V

    .line 153
    .line 154
    .line 155
    iput-object p0, v3, Lq8/Y7;->m0:LU8/b;

    .line 156
    .line 157
    invoke-virtual {v3}, Lq8/Y7;->x()V

    .line 158
    .line 159
    .line 160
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
    iget-wide p2, p0, Lq8/Y7;->n0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Y7;->n0:J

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
    iget-wide p2, p0, Lq8/Y7;->n0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x10

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Y7;->n0:J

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
    iget-object p2, p0, Lq8/X7;->d0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/X7;->e0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/X7;->c0:Lcom/apple/android/music/model/BaseShow;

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
    iget-object p2, p0, Lq8/X7;->d0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/X7;->e0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/X7;->c0:Lcom/apple/android/music/model/BaseShow;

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
    iget-object v0, p0, Lq8/X7;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/X7;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/X7;->c0:Lcom/apple/android/music/model/BaseShow;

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
    iput-boolean p1, p0, Lq8/X7;->f0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/Y7;->n0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/Y7;->n0:J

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
    iput p1, p0, Lq8/X7;->e0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/Y7;->n0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/Y7;->n0:J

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
    const/4 v1, 0x0

    .line 65
    const/16 v2, 0x5c

    .line 66
    .line 67
    if-ne v2, p1, :cond_2

    .line 68
    .line 69
    check-cast p2, Lcom/apple/android/music/model/BaseShow;

    .line 70
    .line 71
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 72
    .line 73
    .line 74
    iput-object p2, p0, Lq8/X7;->c0:Lcom/apple/android/music/model/BaseShow;

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/Y7;->n0:J

    .line 78
    .line 79
    const-wide/16 v3, 0x1

    .line 80
    .line 81
    or-long/2addr p1, v3

    .line 82
    iput-wide p1, p0, Lq8/Y7;->n0:J

    .line 83
    .line 84
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 85
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    const/16 v2, 0x5f

    .line 96
    .line 97
    if-ne v2, p1, :cond_3

    .line 98
    .line 99
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 100
    .line 101
    iput-object p2, p0, Lq8/X7;->d0:Lcom/apple/android/music/common/R0;

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_6
    iget-wide p1, p0, Lq8/Y7;->n0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x8

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/Y7;->n0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    return v1
.end method

.method public final l()V
    .locals 32

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Y7;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Y7;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v10, v1, Lq8/X7;->f0:Z

    .line 12
    .line 13
    iget-object v7, v1, Lq8/X7;->c0:Lcom/apple/android/music/model/BaseShow;

    .line 14
    .line 15
    iget-object v9, v1, Lq8/X7;->d0:Lcom/apple/android/music/common/R0;

    .line 16
    .line 17
    const-wide/16 v22, 0x2b

    .line 18
    .line 19
    and-long v11, v2, v22

    .line 20
    .line 21
    cmp-long v0, v11, v4

    .line 22
    .line 23
    const-wide/16 v24, 0x22

    .line 24
    .line 25
    const/4 v8, 0x0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    and-long v11, v2, v24

    .line 29
    .line 30
    cmp-long v0, v11, v4

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    if-eqz v10, :cond_0

    .line 35
    .line 36
    const-wide/16 v11, 0x2000

    .line 37
    .line 38
    :goto_0
    or-long/2addr v2, v11

    .line 39
    goto :goto_1

    .line 40
    :cond_0
    const-wide/16 v11, 0x1000

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    :goto_1
    and-long v11, v2, v24

    .line 44
    .line 45
    cmp-long v0, v11, v4

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    if-eqz v10, :cond_2

    .line 50
    .line 51
    const/16 v0, 0x8

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    move v0, v8

    .line 55
    :goto_2
    const-wide/16 v11, 0x3b

    .line 56
    .line 57
    and-long/2addr v11, v2

    .line 58
    cmp-long v11, v11, v4

    .line 59
    .line 60
    const-wide/16 v12, 0x31

    .line 61
    .line 62
    const/4 v14, 0x0

    .line 63
    const-wide/16 v15, 0x21

    .line 64
    .line 65
    const/16 v17, 0x0

    .line 66
    .line 67
    if-eqz v11, :cond_c

    .line 68
    .line 69
    and-long v18, v2, v15

    .line 70
    .line 71
    cmp-long v11, v18, v4

    .line 72
    .line 73
    if-eqz v11, :cond_a

    .line 74
    .line 75
    if-eqz v7, :cond_3

    .line 76
    .line 77
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->isExplicit()Z

    .line 78
    .line 79
    .line 80
    move-result v18

    .line 81
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v19

    .line 85
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseShow;->getSubTitle()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v20

    .line 89
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getContentType()I

    .line 90
    .line 91
    .line 92
    move-result v21

    .line 93
    goto :goto_3

    .line 94
    :cond_3
    move/from16 v18, v8

    .line 95
    .line 96
    move/from16 v21, v18

    .line 97
    .line 98
    move-object/from16 v19, v17

    .line 99
    .line 100
    move-object/from16 v20, v19

    .line 101
    .line 102
    :goto_3
    if-nez v20, :cond_4

    .line 103
    .line 104
    const/16 v26, 0x1

    .line 105
    .line 106
    goto :goto_4

    .line 107
    :cond_4
    move/from16 v26, v8

    .line 108
    .line 109
    :goto_4
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 110
    .line 111
    .line 112
    move-result-object v21

    .line 113
    invoke-static/range {v21 .. v21}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 114
    .line 115
    .line 116
    move-result v21

    .line 117
    if-eqz v11, :cond_6

    .line 118
    .line 119
    if-eqz v26, :cond_5

    .line 120
    .line 121
    const-wide/16 v27, 0x80

    .line 122
    .line 123
    :goto_5
    or-long v2, v2, v27

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_5
    const-wide/16 v27, 0x40

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_6
    :goto_6
    and-long v27, v2, v15

    .line 130
    .line 131
    cmp-long v11, v27, v4

    .line 132
    .line 133
    if-eqz v11, :cond_8

    .line 134
    .line 135
    if-eqz v21, :cond_7

    .line 136
    .line 137
    const-wide/32 v27, 0x8200

    .line 138
    .line 139
    .line 140
    :goto_7
    or-long v2, v2, v27

    .line 141
    .line 142
    goto :goto_8

    .line 143
    :cond_7
    const-wide/16 v27, 0x4100

    .line 144
    .line 145
    goto :goto_7

    .line 146
    :cond_8
    :goto_8
    if-eqz v21, :cond_9

    .line 147
    .line 148
    goto :goto_9

    .line 149
    :cond_9
    iget-object v11, v1, Lq8/Y7;->g0:Landroid/widget/RelativeLayout;

    .line 150
    .line 151
    invoke-virtual {v11}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 152
    .line 153
    .line 154
    move-result-object v11

    .line 155
    const v14, 0x7f07050c

    .line 156
    .line 157
    .line 158
    invoke-virtual {v11, v14}, Landroid/content/res/Resources;->getDimension(I)F

    .line 159
    .line 160
    .line 161
    move-result v14

    .line 162
    goto :goto_9

    .line 163
    :cond_a
    move/from16 v18, v8

    .line 164
    .line 165
    move/from16 v21, v18

    .line 166
    .line 167
    move/from16 v26, v21

    .line 168
    .line 169
    move-object/from16 v19, v17

    .line 170
    .line 171
    move-object/from16 v20, v19

    .line 172
    .line 173
    :goto_9
    and-long v27, v2, v12

    .line 174
    .line 175
    cmp-long v11, v27, v4

    .line 176
    .line 177
    if-eqz v11, :cond_b

    .line 178
    .line 179
    if-eqz v7, :cond_b

    .line 180
    .line 181
    invoke-virtual {v7}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v11

    .line 185
    move-wide/from16 v30, v4

    .line 186
    .line 187
    move/from16 v4, v18

    .line 188
    .line 189
    move/from16 v18, v26

    .line 190
    .line 191
    move-wide/from16 v26, v30

    .line 192
    .line 193
    :goto_a
    move-object/from16 v5, v19

    .line 194
    .line 195
    goto :goto_b

    .line 196
    :cond_b
    move-wide/from16 v30, v4

    .line 197
    .line 198
    move/from16 v4, v18

    .line 199
    .line 200
    move/from16 v18, v26

    .line 201
    .line 202
    move-wide/from16 v26, v30

    .line 203
    .line 204
    move-object/from16 v11, v17

    .line 205
    .line 206
    goto :goto_a

    .line 207
    :cond_c
    move-wide/from16 v26, v4

    .line 208
    .line 209
    move v4, v8

    .line 210
    move/from16 v18, v4

    .line 211
    .line 212
    move/from16 v21, v18

    .line 213
    .line 214
    move-object/from16 v5, v17

    .line 215
    .line 216
    move-object v11, v5

    .line 217
    move-object/from16 v20, v11

    .line 218
    .line 219
    :goto_b
    and-long v28, v2, v15

    .line 220
    .line 221
    cmp-long v19, v28, v26

    .line 222
    .line 223
    if-eqz v19, :cond_e

    .line 224
    .line 225
    if-eqz v18, :cond_d

    .line 226
    .line 227
    const-string v20, ""

    .line 228
    .line 229
    :cond_d
    invoke-static/range {v20 .. v20}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 230
    .line 231
    .line 232
    move-result-object v17

    .line 233
    :cond_e
    move-object/from16 v6, v17

    .line 234
    .line 235
    const-wide/16 v19, 0x200

    .line 236
    .line 237
    and-long v19, v2, v19

    .line 238
    .line 239
    cmp-long v17, v19, v26

    .line 240
    .line 241
    if-eqz v17, :cond_12

    .line 242
    .line 243
    invoke-static {v7}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 244
    .line 245
    .line 246
    move-result v19

    .line 247
    if-eqz v17, :cond_10

    .line 248
    .line 249
    if-eqz v19, :cond_f

    .line 250
    .line 251
    const-wide/16 v28, 0x800

    .line 252
    .line 253
    :goto_c
    or-long v2, v2, v28

    .line 254
    .line 255
    goto :goto_d

    .line 256
    :cond_f
    const-wide/16 v28, 0x400

    .line 257
    .line 258
    goto :goto_c

    .line 259
    :cond_10
    :goto_d
    if-eqz v19, :cond_11

    .line 260
    .line 261
    goto :goto_e

    .line 262
    :cond_11
    const/16 v17, 0x4

    .line 263
    .line 264
    goto :goto_f

    .line 265
    :cond_12
    :goto_e
    move/from16 v17, v8

    .line 266
    .line 267
    :goto_f
    and-long/2addr v15, v2

    .line 268
    cmp-long v28, v15, v26

    .line 269
    .line 270
    if-eqz v28, :cond_14

    .line 271
    .line 272
    if-eqz v21, :cond_13

    .line 273
    .line 274
    goto :goto_10

    .line 275
    :cond_13
    const/16 v17, 0x8

    .line 276
    .line 277
    :goto_10
    move/from16 v8, v17

    .line 278
    .line 279
    :cond_14
    and-long/2addr v12, v2

    .line 280
    cmp-long v12, v12, v26

    .line 281
    .line 282
    if-eqz v12, :cond_15

    .line 283
    .line 284
    iget-object v12, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 285
    .line 286
    check-cast v12, Lq8/w0;

    .line 287
    .line 288
    move-object v13, v11

    .line 289
    move-object v11, v12

    .line 290
    iget-object v12, v1, Lq8/X7;->X:Lcom/apple/android/music/common/CustomImageView;

    .line 291
    .line 292
    sget-object v15, Lj7/a;->SPECIFIC_RECTANGLE:Lj7/a;

    .line 293
    .line 294
    const/16 v18, 0x0

    .line 295
    .line 296
    const/16 v19, 0x0

    .line 297
    .line 298
    const/16 v16, 0x0

    .line 299
    .line 300
    const/16 v17, 0x0

    .line 301
    .line 302
    const/16 v20, 0x0

    .line 303
    .line 304
    const/16 v21, 0x0

    .line 305
    .line 306
    move/from16 v30, v14

    .line 307
    .line 308
    move-object v14, v7

    .line 309
    move/from16 v7, v30

    .line 310
    .line 311
    invoke-static/range {v11 .. v21}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 312
    .line 313
    .line 314
    goto :goto_11

    .line 315
    :cond_15
    move/from16 v30, v14

    .line 316
    .line 317
    move-object v14, v7

    .line 318
    move/from16 v7, v30

    .line 319
    .line 320
    :goto_11
    if-eqz v28, :cond_16

    .line 321
    .line 322
    iget-object v11, v1, Lq8/X7;->Y:Landroid/widget/ImageView;

    .line 323
    .line 324
    invoke-virtual {v11, v8}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 325
    .line 326
    .line 327
    iget-object v8, v1, Lq8/Y7;->g0:Landroid/widget/RelativeLayout;

    .line 328
    .line 329
    invoke-static {v8, v7}, LI2/f;->e(Landroid/view/View;F)V

    .line 330
    .line 331
    .line 332
    iget-object v7, v1, Lq8/Y7;->h0:Lq8/Oc;

    .line 333
    .line 334
    invoke-virtual {v7, v14}, Lq8/Oc;->o0(Lcom/apple/android/music/model/BaseShow;)V

    .line 335
    .line 336
    .line 337
    iget-object v7, v1, Lq8/Y7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 338
    .line 339
    invoke-static {v7, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 340
    .line 341
    .line 342
    iget-object v7, v1, Lq8/Y7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 343
    .line 344
    invoke-static {v7, v14}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 345
    .line 346
    .line 347
    iget-object v7, v1, Lq8/Y7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 348
    .line 349
    invoke-static {v7, v14}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 350
    .line 351
    .line 352
    iget-object v7, v1, Lq8/Y7;->i0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 353
    .line 354
    invoke-static {v7, v4, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 355
    .line 356
    .line 357
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 358
    .line 359
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 360
    .line 361
    .line 362
    move-result-object v4

    .line 363
    iget-object v5, v1, Lq8/Y7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 364
    .line 365
    invoke-virtual {v4, v5, v14}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 366
    .line 367
    .line 368
    iget-object v4, v1, Lq8/Y7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 369
    .line 370
    invoke-static {v4, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 371
    .line 372
    .line 373
    iget-object v4, v1, Lq8/Y7;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 374
    .line 375
    invoke-static {v4, v14}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 376
    .line 377
    .line 378
    :cond_16
    const-wide/16 v4, 0x20

    .line 379
    .line 380
    and-long/2addr v4, v2

    .line 381
    cmp-long v4, v4, v26

    .line 382
    .line 383
    if-eqz v4, :cond_17

    .line 384
    .line 385
    iget-object v4, v1, Lq8/X7;->Z:Lcom/apple/android/music/common/views/TintableImageView;

    .line 386
    .line 387
    iget-object v5, v1, Lq8/Y7;->l0:LU8/b;

    .line 388
    .line 389
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 390
    .line 391
    .line 392
    iget-object v4, v1, Lq8/Y7;->g0:Landroid/widget/RelativeLayout;

    .line 393
    .line 394
    iget-object v5, v1, Lq8/Y7;->m0:LU8/b;

    .line 395
    .line 396
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 397
    .line 398
    .line 399
    iget-object v4, v1, Lq8/Y7;->g0:Landroid/widget/RelativeLayout;

    .line 400
    .line 401
    iget-object v5, v1, Lq8/Y7;->k0:LU8/c;

    .line 402
    .line 403
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 404
    .line 405
    .line 406
    :cond_17
    and-long v4, v2, v24

    .line 407
    .line 408
    cmp-long v4, v4, v26

    .line 409
    .line 410
    if-eqz v4, :cond_18

    .line 411
    .line 412
    iget-object v4, v1, Lq8/X7;->Z:Lcom/apple/android/music/common/views/TintableImageView;

    .line 413
    .line 414
    invoke-virtual {v4, v0}, Landroid/view/View;->setVisibility(I)V

    .line 415
    .line 416
    .line 417
    :cond_18
    and-long v2, v2, v22

    .line 418
    .line 419
    cmp-long v0, v2, v26

    .line 420
    .line 421
    if-eqz v0, :cond_19

    .line 422
    .line 423
    iget-object v6, v1, Lq8/X7;->b0:Lcom/apple/android/music/common/TrackActionButton;

    .line 424
    .line 425
    const/4 v13, 0x0

    .line 426
    move-object v7, v14

    .line 427
    const/4 v14, 0x0

    .line 428
    const/4 v8, 0x0

    .line 429
    const/4 v11, 0x0

    .line 430
    const/4 v12, 0x0

    .line 431
    const/4 v15, 0x1

    .line 432
    const/16 v16, 0x0

    .line 433
    .line 434
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 435
    .line 436
    .line 437
    :cond_19
    iget-object v0, v1, Lq8/Y7;->h0:Lq8/Oc;

    .line 438
    .line 439
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 440
    .line 441
    .line 442
    return-void

    .line 443
    :catchall_0
    move-exception v0

    .line 444
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 445
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/Y7;->n0:J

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
    iget-object p0, p0, Lq8/Y7;->h0:Lq8/Oc;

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
    const-wide/16 v0, 0x20

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Y7;->n0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/Y7;->h0:Lq8/Oc;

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

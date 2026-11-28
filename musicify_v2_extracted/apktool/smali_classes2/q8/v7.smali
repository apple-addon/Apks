.class public final Lq8/v7;
.super Lq8/u7;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/a$a;
.implements LU8/b$a;


# static fields
.field public static final m0:Landroid/util/SparseIntArray;


# instance fields
.field public final f0:Landroid/widget/FrameLayout;

.field public final g0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final h0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final i0:LU8/c;

.field public final j0:LU8/a;

.field public final k0:LU8/b;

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
    sput-object v0, Lq8/v7;->m0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x5

    .line 12
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 13
    .line 14
    .line 15
    const v1, 0x7f0a0ac5

    .line 16
    .line 17
    .line 18
    const/4 v2, 0x6

    .line 19
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/v7;->m0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/4 v1, 0x7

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
    const/4 v1, 0x1

    .line 16
    aget-object v3, v0, v1

    .line 17
    .line 18
    move-object v7, v3

    .line 19
    check-cast v7, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 20
    .line 21
    const/4 v9, 0x2

    .line 22
    aget-object v3, v0, v9

    .line 23
    .line 24
    move-object v8, v3

    .line 25
    check-cast v8, Lcom/apple/android/music/common/CustomImageView;

    .line 26
    .line 27
    const/4 v3, 0x6

    .line 28
    aget-object v3, v0, v3

    .line 29
    .line 30
    check-cast v3, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    move-object v3, p0

    .line 33
    move-object v4, p1

    .line 34
    move-object v5, p2

    .line 35
    invoke-direct/range {v3 .. v8}, Lq8/u7;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomCheckBox;Lcom/apple/android/music/common/CustomImageView;)V

    .line 36
    .line 37
    .line 38
    const-wide/16 p0, -0x1

    .line 39
    .line 40
    iput-wide p0, v3, Lq8/v7;->l0:J

    .line 41
    .line 42
    const-class p0, Lq8/w0;

    .line 43
    .line 44
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    iget-object p0, v3, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 48
    .line 49
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const/4 p0, 0x0

    .line 53
    aget-object p0, v0, p0

    .line 54
    .line 55
    check-cast p0, Landroid/widget/FrameLayout;

    .line 56
    .line 57
    iput-object p0, v3, Lq8/v7;->f0:Landroid/widget/FrameLayout;

    .line 58
    .line 59
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    aget-object p1, v0, p0

    .line 64
    .line 65
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 66
    .line 67
    iput-object p1, v3, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    const/4 p1, 0x4

    .line 73
    aget-object p1, v0, p1

    .line 74
    .line 75
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    iput-object p1, v3, Lq8/v7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 78
    .line 79
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    iget-object p1, v3, Lq8/u7;->d0:Landroid/view/View;

    .line 83
    .line 84
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 85
    .line 86
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    const p1, 0x7f0a02dc

    .line 90
    .line 91
    .line 92
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    new-instance p1, LU8/c;

    .line 96
    .line 97
    invoke-direct {p1, v3, v9}, LU8/c;-><init>(LU8/c$a;I)V

    .line 98
    .line 99
    .line 100
    iput-object p1, v3, Lq8/v7;->i0:LU8/c;

    .line 101
    .line 102
    new-instance p1, LU8/a;

    .line 103
    .line 104
    invoke-direct {p1, v3, p0}, LU8/a;-><init>(LU8/a$a;I)V

    .line 105
    .line 106
    .line 107
    iput-object p1, v3, Lq8/v7;->j0:LU8/a;

    .line 108
    .line 109
    new-instance p0, LU8/b;

    .line 110
    .line 111
    invoke-direct {p0, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 112
    .line 113
    .line 114
    iput-object p0, v3, Lq8/v7;->k0:LU8/b;

    .line 115
    .line 116
    invoke-virtual {v3}, Lq8/v7;->x()V

    .line 117
    .line 118
    .line 119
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
    iget-wide p2, p0, Lq8/v7;->l0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/v7;->l0:J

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
    iget-wide p2, p0, Lq8/v7;->l0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x80

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/v7;->l0:J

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
    const/16 p3, 0x1b9

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/v7;->l0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x100

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/v7;->l0:J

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
    const/16 p3, 0x89

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/v7;->l0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x200

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/v7;->l0:J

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
    iget-object p2, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/u7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/u7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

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

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/u7;->b0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1, p2, p3, p0, v0}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/16 v0, 0xdb

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0xd

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Ljava/lang/Boolean;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x150

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lq8/u7;->b0:I

    .line 33
    .line 34
    monitor-enter p0

    .line 35
    :try_start_0
    iget-wide p1, p0, Lq8/v7;->l0:J

    .line 36
    .line 37
    const-wide/16 v2, 0x8

    .line 38
    .line 39
    or-long/2addr p1, v2

    .line 40
    iput-wide p1, p0, Lq8/v7;->l0:J

    .line 41
    .line 42
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :catchall_0
    move-exception p1

    .line 51
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw p1

    .line 53
    :cond_2
    const/16 v0, 0x2d

    .line 54
    .line 55
    if-ne v0, p1, :cond_3

    .line 56
    .line 57
    check-cast p2, Lq8/w0;

    .line 58
    .line 59
    iput-object p2, p0, Lq8/u7;->e0:Ljava/lang/Object;

    .line 60
    .line 61
    return v1

    .line 62
    :cond_3
    const/16 v0, 0xe9

    .line 63
    .line 64
    if-ne v0, p1, :cond_4

    .line 65
    .line 66
    check-cast p2, Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iput-boolean p1, p0, Lq8/u7;->Z:Z

    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_2
    iget-wide p1, p0, Lq8/v7;->l0:J

    .line 76
    .line 77
    const-wide/16 v2, 0x20

    .line 78
    .line 79
    or-long/2addr p1, v2

    .line 80
    iput-wide p1, p0, Lq8/v7;->l0:J

    .line 81
    .line 82
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 83
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 87
    .line 88
    .line 89
    return v1

    .line 90
    :catchall_1
    move-exception p1

    .line 91
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 92
    throw p1

    .line 93
    :cond_4
    const/4 v0, 0x0

    .line 94
    const/16 v2, 0x5c

    .line 95
    .line 96
    if-ne v2, p1, :cond_5

    .line 97
    .line 98
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 99
    .line 100
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 101
    .line 102
    .line 103
    iput-object p2, p0, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 104
    .line 105
    monitor-enter p0

    .line 106
    :try_start_4
    iget-wide p1, p0, Lq8/v7;->l0:J

    .line 107
    .line 108
    const-wide/16 v3, 0x1

    .line 109
    .line 110
    or-long/2addr p1, v3

    .line 111
    iput-wide p1, p0, Lq8/v7;->l0:J

    .line 112
    .line 113
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 114
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 118
    .line 119
    .line 120
    return v1

    .line 121
    :catchall_2
    move-exception p1

    .line 122
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 123
    throw p1

    .line 124
    :cond_5
    const/16 v2, 0x5f

    .line 125
    .line 126
    if-ne v2, p1, :cond_6

    .line 127
    .line 128
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 129
    .line 130
    iput-object p2, p0, Lq8/u7;->a0:Lcom/apple/android/music/common/R0;

    .line 131
    .line 132
    monitor-enter p0

    .line 133
    :try_start_6
    iget-wide p1, p0, Lq8/v7;->l0:J

    .line 134
    .line 135
    const-wide/16 v3, 0x40

    .line 136
    .line 137
    or-long/2addr p1, v3

    .line 138
    iput-wide p1, p0, Lq8/v7;->l0:J

    .line 139
    .line 140
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 141
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 145
    .line 146
    .line 147
    return v1

    .line 148
    :catchall_3
    move-exception p1

    .line 149
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 150
    throw p1

    .line 151
    :cond_6
    return v0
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
    iget-wide v2, v1, Lq8/v7;->l0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/v7;->l0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/u7;->Z:Z

    .line 12
    .line 13
    iget-object v9, v1, Lq8/u7;->Y:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    const-wide/16 v6, 0x420

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const-wide/16 v7, 0x781

    .line 21
    .line 22
    and-long/2addr v7, v2

    .line 23
    cmp-long v7, v7, v4

    .line 24
    .line 25
    const-wide/16 v10, 0x481

    .line 26
    .line 27
    const-wide/16 v12, 0x701

    .line 28
    .line 29
    const-wide/16 v14, 0x401

    .line 30
    .line 31
    const/4 v8, 0x0

    .line 32
    move-wide/from16 v16, v4

    .line 33
    .line 34
    const/4 v4, 0x0

    .line 35
    if-eqz v7, :cond_3

    .line 36
    .line 37
    and-long v18, v2, v14

    .line 38
    .line 39
    cmp-long v5, v18, v16

    .line 40
    .line 41
    if-eqz v5, :cond_0

    .line 42
    .line 43
    invoke-static {v9}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    move v5, v4

    .line 49
    :goto_0
    and-long v18, v2, v12

    .line 50
    .line 51
    cmp-long v7, v18, v16

    .line 52
    .line 53
    if-eqz v7, :cond_1

    .line 54
    .line 55
    if-eqz v9, :cond_1

    .line 56
    .line 57
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 58
    .line 59
    .line 60
    move-result v7

    .line 61
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v18

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v7, v4

    .line 67
    move-object/from16 v18, v8

    .line 68
    .line 69
    :goto_1
    and-long v19, v2, v10

    .line 70
    .line 71
    cmp-long v19, v19, v16

    .line 72
    .line 73
    if-eqz v19, :cond_2

    .line 74
    .line 75
    if-eqz v9, :cond_2

    .line 76
    .line 77
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    :cond_2
    move-object/from16 v21, v18

    .line 82
    .line 83
    move-object/from16 v18, v8

    .line 84
    .line 85
    move-object/from16 v8, v21

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    move v5, v4

    .line 89
    move v7, v5

    .line 90
    move-object/from16 v18, v8

    .line 91
    .line 92
    :goto_2
    if-eqz v6, :cond_4

    .line 93
    .line 94
    iget-object v6, v1, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 95
    .line 96
    invoke-static {v6, v0}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 97
    .line 98
    .line 99
    :cond_4
    const-wide/16 v19, 0x400

    .line 100
    .line 101
    and-long v19, v2, v19

    .line 102
    .line 103
    cmp-long v0, v19, v16

    .line 104
    .line 105
    if-eqz v0, :cond_5

    .line 106
    .line 107
    iget-object v0, v1, Lq8/u7;->X:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 108
    .line 109
    iget-object v6, v1, Lq8/v7;->j0:LU8/a;

    .line 110
    .line 111
    invoke-virtual {v0, v6}, Lcom/apple/android/music/common/views/CustomCheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, v1, Lq8/v7;->f0:Landroid/widget/FrameLayout;

    .line 115
    .line 116
    iget-object v6, v1, Lq8/v7;->k0:LU8/b;

    .line 117
    .line 118
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, v1, Lq8/v7;->f0:Landroid/widget/FrameLayout;

    .line 122
    .line 123
    iget-object v6, v1, Lq8/v7;->i0:LU8/c;

    .line 124
    .line 125
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    and-long/2addr v14, v2

    .line 129
    cmp-long v0, v14, v16

    .line 130
    .line 131
    if-eqz v0, :cond_6

    .line 132
    .line 133
    iget-object v0, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 134
    .line 135
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 136
    .line 137
    .line 138
    iget-object v0, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 139
    .line 140
    invoke-static {v0, v9}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v0, Lq8/w0;

    .line 146
    .line 147
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    iget-object v5, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 152
    .line 153
    invoke-interface {v0, v5, v9}, Lq8/w0;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 154
    .line 155
    .line 156
    iget-object v0, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 157
    .line 158
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v0, Lq8/w0;

    .line 164
    .line 165
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 166
    .line 167
    .line 168
    move-result-object v0

    .line 169
    iget-object v5, v1, Lq8/v7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 170
    .line 171
    invoke-virtual {v0, v5, v9}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, v1, Lq8/v7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 175
    .line 176
    invoke-static {v0, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 180
    .line 181
    check-cast v0, Lq8/w0;

    .line 182
    .line 183
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-object v5, v1, Lq8/v7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 188
    .line 189
    invoke-interface {v0, v5, v9}, Lq8/w0;->m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v0, Lq8/w0;

    .line 195
    .line 196
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    iget-object v5, v1, Lq8/v7;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 201
    .line 202
    invoke-interface {v0, v5, v9, v4}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 203
    .line 204
    .line 205
    :cond_6
    const-wide/16 v4, 0x501

    .line 206
    .line 207
    and-long/2addr v4, v2

    .line 208
    cmp-long v0, v4, v16

    .line 209
    .line 210
    if-eqz v0, :cond_7

    .line 211
    .line 212
    iget-object v0, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 213
    .line 214
    invoke-static {v0, v8}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 215
    .line 216
    .line 217
    :cond_7
    and-long v4, v2, v12

    .line 218
    .line 219
    cmp-long v0, v4, v16

    .line 220
    .line 221
    if-eqz v0, :cond_8

    .line 222
    .line 223
    iget-object v0, v1, Lq8/v7;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 224
    .line 225
    invoke-static {v0, v7, v8}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 226
    .line 227
    .line 228
    :cond_8
    and-long/2addr v2, v10

    .line 229
    cmp-long v0, v2, v16

    .line 230
    .line 231
    if-eqz v0, :cond_9

    .line 232
    .line 233
    iget-object v0, v1, Lq8/u7;->e0:Ljava/lang/Object;

    .line 234
    .line 235
    move-object v6, v0

    .line 236
    check-cast v6, Lq8/w0;

    .line 237
    .line 238
    iget-object v0, v1, Lq8/u7;->d0:Landroid/view/View;

    .line 239
    .line 240
    move-object v7, v0

    .line 241
    check-cast v7, Lcom/apple/android/music/common/CustomImageView;

    .line 242
    .line 243
    const/4 v13, 0x0

    .line 244
    const/4 v14, 0x0

    .line 245
    const/4 v10, 0x0

    .line 246
    const/4 v11, 0x0

    .line 247
    const/4 v12, 0x0

    .line 248
    const/4 v15, 0x0

    .line 249
    const/16 v16, 0x0

    .line 250
    .line 251
    move-object/from16 v8, v18

    .line 252
    .line 253
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 254
    .line 255
    .line 256
    :cond_9
    return-void

    .line 257
    :catchall_0
    move-exception v0

    .line 258
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 259
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/v7;->l0:J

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
    iput-wide v0, p0, Lq8/v7;->l0:J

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

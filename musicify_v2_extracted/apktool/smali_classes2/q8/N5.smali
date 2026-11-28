.class public final Lq8/N5;
.super Lq8/M5;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final o0:Landroid/util/SparseIntArray;


# instance fields
.field public final g0:Landroid/widget/FrameLayout;

.field public final h0:Landroid/widget/ImageView;

.field public final i0:Landroid/widget/LinearLayout;

.field public final j0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final k0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final l0:LU8/b;

.field public final m0:LU8/c;

.field public n0:J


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
    sput-object v0, Lq8/N5;->o0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0704

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xa

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 11

    .line 1
    sget-object v0, Lq8/N5;->o0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xb

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p1, p2, v1, v2, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x4

    .line 11
    aget-object v1, v0, v1

    .line 12
    .line 13
    move-object v6, v1

    .line 14
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 15
    .line 16
    const/4 v1, 0x5

    .line 17
    aget-object v1, v0, v1

    .line 18
    .line 19
    move-object v7, v1

    .line 20
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    aget-object v1, v0, v1

    .line 25
    .line 26
    move-object v8, v1

    .line 27
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 28
    .line 29
    const/16 v1, 0xa

    .line 30
    .line 31
    aget-object v1, v0, v1

    .line 32
    .line 33
    check-cast v1, Lcom/apple/android/music/common/SquareFrameLayout;

    .line 34
    .line 35
    const/4 v1, 0x7

    .line 36
    aget-object v1, v0, v1

    .line 37
    .line 38
    move-object v9, v1

    .line 39
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    aget-object v3, v0, v1

    .line 43
    .line 44
    move-object v10, v3

    .line 45
    check-cast v10, Lcom/apple/android/music/common/CustomImageView;

    .line 46
    .line 47
    move-object v3, p0

    .line 48
    move-object v4, p1

    .line 49
    move-object v5, p2

    .line 50
    invoke-direct/range {v3 .. v10}, Lq8/M5;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/CustomImageView;)V

    .line 51
    .line 52
    .line 53
    const-wide/16 p0, -0x1

    .line 54
    .line 55
    iput-wide p0, v3, Lq8/N5;->n0:J

    .line 56
    .line 57
    const-class p0, Lq8/w0;

    .line 58
    .line 59
    invoke-virtual {v3, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 60
    .line 61
    .line 62
    iget-object p0, v3, Lq8/M5;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    iget-object p0, v3, Lq8/M5;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 68
    .line 69
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iget-object p0, v3, Lq8/M5;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 73
    .line 74
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    const/4 p0, 0x0

    .line 78
    aget-object p0, v0, p0

    .line 79
    .line 80
    check-cast p0, Landroid/widget/FrameLayout;

    .line 81
    .line 82
    iput-object p0, v3, Lq8/N5;->g0:Landroid/widget/FrameLayout;

    .line 83
    .line 84
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const/4 p0, 0x2

    .line 88
    aget-object p1, v0, p0

    .line 89
    .line 90
    check-cast p1, Landroid/widget/ImageView;

    .line 91
    .line 92
    iput-object p1, v3, Lq8/N5;->h0:Landroid/widget/ImageView;

    .line 93
    .line 94
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x3

    .line 98
    aget-object p1, v0, p1

    .line 99
    .line 100
    check-cast p1, Landroid/widget/LinearLayout;

    .line 101
    .line 102
    iput-object p1, v3, Lq8/N5;->i0:Landroid/widget/LinearLayout;

    .line 103
    .line 104
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    const/4 p1, 0x6

    .line 108
    aget-object p1, v0, p1

    .line 109
    .line 110
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 111
    .line 112
    iput-object p1, v3, Lq8/N5;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 113
    .line 114
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    const/16 p1, 0x9

    .line 118
    .line 119
    aget-object p1, v0, p1

    .line 120
    .line 121
    check-cast p1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 122
    .line 123
    iput-object p1, v3, Lq8/N5;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 124
    .line 125
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, v3, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 129
    .line 130
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    iget-object p1, v3, Lq8/M5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 134
    .line 135
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    const p1, 0x7f0a02dc

    .line 139
    .line 140
    .line 141
    invoke-virtual {v5, p1, v3}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    new-instance p1, LU8/b;

    .line 145
    .line 146
    invoke-direct {p1, v3, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 147
    .line 148
    .line 149
    iput-object p1, v3, Lq8/N5;->l0:LU8/b;

    .line 150
    .line 151
    new-instance p1, LU8/c;

    .line 152
    .line 153
    invoke-direct {p1, v3, p0}, LU8/c;-><init>(LU8/c$a;I)V

    .line 154
    .line 155
    .line 156
    iput-object p1, v3, Lq8/N5;->m0:LU8/c;

    .line 157
    .line 158
    invoke-virtual {v3}, Lq8/N5;->x()V

    .line 159
    .line 160
    .line 161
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
    iget-wide p2, p0, Lq8/N5;->n0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/N5;->n0:J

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
    iget-wide p2, p0, Lq8/N5;->n0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x40

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/N5;->n0:J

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
    const/16 p3, 0xbf

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/N5;->n0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x80

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/N5;->n0:J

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
    const/16 p3, 0x1b9

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/N5;->n0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x100

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/N5;->n0:J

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
    const/16 p3, 0x89

    .line 74
    .line 75
    if-ne p2, p3, :cond_5

    .line 76
    .line 77
    monitor-enter p0

    .line 78
    :try_start_4
    iget-wide p2, p0, Lq8/N5;->n0:J

    .line 79
    .line 80
    const-wide/16 v0, 0x200

    .line 81
    .line 82
    or-long/2addr p2, v0

    .line 83
    iput-wide p2, p0, Lq8/N5;->n0:J

    .line 84
    .line 85
    monitor-exit p0

    .line 86
    return p1

    .line 87
    :catchall_4
    move-exception p1

    .line 88
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 89
    throw p1

    .line 90
    :cond_5
    :goto_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public final a(Landroid/view/View;I)V
    .locals 1

    .line 1
    iget-object p2, p0, Lq8/M5;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/M5;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/M5;->c0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/M5;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/M5;->e0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/M5;->c0:Lcom/apple/android/music/model/CollectionItemView;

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
    const/16 v0, 0x126

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Ljava/lang/Integer;

    .line 7
    .line 8
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x5c

    .line 13
    .line 14
    if-ne v0, p1, :cond_1

    .line 15
    .line 16
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lq8/N5;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xeb

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x150

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Integer;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lq8/N5;->setPosition(I)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0xef

    .line 47
    .line 48
    if-ne v0, p1, :cond_4

    .line 49
    .line 50
    check-cast p2, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iput-boolean p1, p0, Lq8/M5;->f0:Z

    .line 57
    .line 58
    monitor-enter p0

    .line 59
    :try_start_0
    iget-wide p1, p0, Lq8/N5;->n0:J

    .line 60
    .line 61
    const-wide/16 v2, 0x10

    .line 62
    .line 63
    or-long/2addr p1, v2

    .line 64
    iput-wide p1, p0, Lq8/N5;->n0:J

    .line 65
    .line 66
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 67
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :catchall_0
    move-exception p1

    .line 75
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 76
    throw p1

    .line 77
    :cond_4
    const/16 v0, 0x5f

    .line 78
    .line 79
    if-ne v0, p1, :cond_5

    .line 80
    .line 81
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 82
    .line 83
    invoke-virtual {p0, p2}, Lq8/N5;->p0(Lcom/apple/android/music/common/R0;)V

    .line 84
    .line 85
    .line 86
    return v1

    .line 87
    :cond_5
    const/4 p0, 0x0

    .line 88
    return p0
.end method

.method public final l()V
    .locals 38

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/N5;->n0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/N5;->n0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v9, v1, Lq8/M5;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/M5;->f0:Z

    .line 14
    .line 15
    const-wide/16 v6, 0x7d1

    .line 16
    .line 17
    and-long/2addr v6, v2

    .line 18
    cmp-long v6, v6, v4

    .line 19
    .line 20
    const-wide/16 v17, 0x4c1

    .line 21
    .line 22
    const-wide/32 v10, 0x10000

    .line 23
    .line 24
    .line 25
    const-wide/16 v19, 0x701

    .line 26
    .line 27
    const-wide/16 v14, 0x401

    .line 28
    .line 29
    const/16 v16, 0x0

    .line 30
    .line 31
    move-wide/from16 v21, v4

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    if-eqz v6, :cond_f

    .line 36
    .line 37
    and-long v23, v2, v19

    .line 38
    .line 39
    cmp-long v6, v23, v21

    .line 40
    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    if-eqz v9, :cond_0

    .line 44
    .line 45
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 46
    .line 47
    .line 48
    move-result v6

    .line 49
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v23

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v6, v4

    .line 55
    move-object/from16 v23, v16

    .line 56
    .line 57
    :goto_0
    invoke-static {v9}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 58
    .line 59
    .line 60
    move-result v24

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move v6, v4

    .line 63
    move/from16 v24, v6

    .line 64
    .line 65
    move-object/from16 v23, v16

    .line 66
    .line 67
    :goto_1
    and-long v25, v2, v14

    .line 68
    .line 69
    cmp-long v25, v25, v21

    .line 70
    .line 71
    if-eqz v25, :cond_c

    .line 72
    .line 73
    if-eqz v9, :cond_2

    .line 74
    .line 75
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 80
    .line 81
    .line 82
    move-result v26

    .line 83
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 84
    .line 85
    .line 86
    move-result v27

    .line 87
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 88
    .line 89
    .line 90
    move-result v28

    .line 91
    move/from16 v7, v27

    .line 92
    .line 93
    :goto_2
    const-wide/32 v29, 0x40000

    .line 94
    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_2
    move v7, v4

    .line 98
    move/from16 v26, v7

    .line 99
    .line 100
    move/from16 v28, v5

    .line 101
    .line 102
    move/from16 v5, v26

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :goto_3
    if-eqz v25, :cond_4

    .line 106
    .line 107
    if-eqz v5, :cond_3

    .line 108
    .line 109
    const-wide/16 v31, 0x1000

    .line 110
    .line 111
    :goto_4
    or-long v2, v2, v31

    .line 112
    .line 113
    goto :goto_5

    .line 114
    :cond_3
    const-wide/16 v31, 0x800

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_4
    :goto_5
    if-eqz v5, :cond_5

    .line 118
    .line 119
    move v5, v4

    .line 120
    goto :goto_6

    .line 121
    :cond_5
    const/16 v5, 0x8

    .line 122
    .line 123
    :goto_6
    const/16 v8, 0xc

    .line 124
    .line 125
    if-ne v7, v8, :cond_6

    .line 126
    .line 127
    const/4 v7, 0x1

    .line 128
    goto :goto_7

    .line 129
    :cond_6
    move v7, v4

    .line 130
    :goto_7
    and-long v31, v2, v14

    .line 131
    .line 132
    cmp-long v8, v31, v21

    .line 133
    .line 134
    if-eqz v8, :cond_8

    .line 135
    .line 136
    if-eqz v7, :cond_7

    .line 137
    .line 138
    or-long/2addr v2, v10

    .line 139
    goto :goto_8

    .line 140
    :cond_7
    const-wide/32 v31, 0x8000

    .line 141
    .line 142
    .line 143
    or-long v2, v2, v31

    .line 144
    .line 145
    :cond_8
    :goto_8
    const-wide/16 v31, 0x2401

    .line 146
    .line 147
    and-long v31, v2, v31

    .line 148
    .line 149
    cmp-long v8, v31, v21

    .line 150
    .line 151
    if-eqz v8, :cond_a

    .line 152
    .line 153
    if-eqz v7, :cond_9

    .line 154
    .line 155
    or-long v2, v2, v29

    .line 156
    .line 157
    goto :goto_9

    .line 158
    :cond_9
    const-wide/32 v31, 0x20000

    .line 159
    .line 160
    .line 161
    or-long v2, v2, v31

    .line 162
    .line 163
    :cond_a
    :goto_9
    const-wide/32 v31, 0x200401

    .line 164
    .line 165
    .line 166
    and-long v31, v2, v31

    .line 167
    .line 168
    cmp-long v8, v31, v21

    .line 169
    .line 170
    if-eqz v8, :cond_d

    .line 171
    .line 172
    if-eqz v7, :cond_b

    .line 173
    .line 174
    const-wide/32 v31, 0x100000

    .line 175
    .line 176
    .line 177
    :goto_a
    or-long v2, v2, v31

    .line 178
    .line 179
    goto :goto_b

    .line 180
    :cond_b
    const-wide/32 v31, 0x80000

    .line 181
    .line 182
    .line 183
    goto :goto_a

    .line 184
    :cond_c
    const-wide/32 v29, 0x40000

    .line 185
    .line 186
    .line 187
    move v7, v4

    .line 188
    move/from16 v26, v7

    .line 189
    .line 190
    move/from16 v28, v5

    .line 191
    .line 192
    move/from16 v5, v26

    .line 193
    .line 194
    :cond_d
    :goto_b
    and-long v31, v2, v17

    .line 195
    .line 196
    cmp-long v8, v31, v21

    .line 197
    .line 198
    if-eqz v8, :cond_e

    .line 199
    .line 200
    if-eqz v9, :cond_e

    .line 201
    .line 202
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v8

    .line 206
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v25

    .line 210
    move-object/from16 v27, v23

    .line 211
    .line 212
    move-object/from16 v23, v8

    .line 213
    .line 214
    move-object/from16 v8, v27

    .line 215
    .line 216
    move-wide/from16 v36, v10

    .line 217
    .line 218
    move/from16 v10, v26

    .line 219
    .line 220
    move-wide/from16 v26, v36

    .line 221
    .line 222
    move/from16 v33, v24

    .line 223
    .line 224
    goto :goto_c

    .line 225
    :cond_e
    move-wide/from16 v36, v10

    .line 226
    .line 227
    move/from16 v10, v26

    .line 228
    .line 229
    move-wide/from16 v26, v36

    .line 230
    .line 231
    move-object/from16 v25, v16

    .line 232
    .line 233
    move-object/from16 v8, v23

    .line 234
    .line 235
    move/from16 v33, v24

    .line 236
    .line 237
    move-object/from16 v23, v25

    .line 238
    .line 239
    goto :goto_c

    .line 240
    :cond_f
    const-wide/32 v29, 0x40000

    .line 241
    .line 242
    .line 243
    move v6, v4

    .line 244
    move v7, v6

    .line 245
    move/from16 v33, v7

    .line 246
    .line 247
    move/from16 v28, v5

    .line 248
    .line 249
    move-wide/from16 v26, v10

    .line 250
    .line 251
    move-object/from16 v8, v16

    .line 252
    .line 253
    move-object/from16 v23, v8

    .line 254
    .line 255
    move-object/from16 v25, v23

    .line 256
    .line 257
    move/from16 v5, v33

    .line 258
    .line 259
    move v10, v5

    .line 260
    :goto_c
    const-wide/32 v31, 0x1f0000

    .line 261
    .line 262
    .line 263
    and-long v31, v2, v31

    .line 264
    .line 265
    cmp-long v11, v31, v21

    .line 266
    .line 267
    if-eqz v11, :cond_18

    .line 268
    .line 269
    const-wide/32 v31, 0xa0000

    .line 270
    .line 271
    .line 272
    and-long v31, v2, v31

    .line 273
    .line 274
    cmp-long v11, v31, v21

    .line 275
    .line 276
    if-eqz v11, :cond_10

    .line 277
    .line 278
    if-eqz v9, :cond_10

    .line 279
    .line 280
    invoke-interface {v9}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v11

    .line 284
    goto :goto_d

    .line 285
    :cond_10
    move-object/from16 v11, v16

    .line 286
    .line 287
    :goto_d
    and-long v29, v2, v29

    .line 288
    .line 289
    cmp-long v24, v29, v21

    .line 290
    .line 291
    if-eqz v24, :cond_12

    .line 292
    .line 293
    sget-object v24, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 294
    .line 295
    instance-of v12, v9, Lcom/apple/android/music/model/Editor;

    .line 296
    .line 297
    if-eqz v12, :cond_11

    .line 298
    .line 299
    move-object v12, v9

    .line 300
    check-cast v12, Lcom/apple/android/music/model/Editor;

    .line 301
    .line 302
    invoke-virtual {v12}, Lcom/apple/android/music/model/Editor;->getStartTime()Ljava/util/Date;

    .line 303
    .line 304
    .line 305
    move-result-object v29

    .line 306
    if-eqz v29, :cond_11

    .line 307
    .line 308
    invoke-virtual {v12}, Lcom/apple/android/music/model/Editor;->getEndTime()Ljava/util/Date;

    .line 309
    .line 310
    .line 311
    move-result-object v29

    .line 312
    if-eqz v29, :cond_11

    .line 313
    .line 314
    invoke-virtual {v12}, Lcom/apple/android/music/model/Editor;->getEndTime()Ljava/util/Date;

    .line 315
    .line 316
    .line 317
    move-result-object v29

    .line 318
    invoke-virtual/range {v29 .. v29}, Ljava/util/Date;->getTime()J

    .line 319
    .line 320
    .line 321
    move-result-wide v29

    .line 322
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 323
    .line 324
    .line 325
    move-result-wide v31

    .line 326
    cmp-long v29, v29, v31

    .line 327
    .line 328
    if-lez v29, :cond_11

    .line 329
    .line 330
    invoke-virtual {v12}, Lcom/apple/android/music/model/Editor;->getStartTime()Ljava/util/Date;

    .line 331
    .line 332
    .line 333
    move-result-object v13

    .line 334
    invoke-virtual {v12}, Lcom/apple/android/music/model/Editor;->getEndTime()Ljava/util/Date;

    .line 335
    .line 336
    .line 337
    move-result-object v12

    .line 338
    move-wide/from16 v30, v14

    .line 339
    .line 340
    new-array v14, v4, [I

    .line 341
    .line 342
    invoke-static {v13, v12, v4, v14}, Lcom/apple/android/music/utils/L0;->d(Ljava/util/Date;Ljava/util/Date;Z[I)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v12

    .line 346
    goto :goto_e

    .line 347
    :cond_11
    move-wide/from16 v30, v14

    .line 348
    .line 349
    const-string v12, ""

    .line 350
    .line 351
    goto :goto_e

    .line 352
    :cond_12
    move-wide/from16 v30, v14

    .line 353
    .line 354
    move-object/from16 v12, v16

    .line 355
    .line 356
    :goto_e
    const-wide/32 v13, 0x110000

    .line 357
    .line 358
    .line 359
    and-long/2addr v13, v2

    .line 360
    cmp-long v13, v13, v21

    .line 361
    .line 362
    if-eqz v13, :cond_17

    .line 363
    .line 364
    sget-object v13, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 365
    .line 366
    instance-of v13, v9, Lcom/apple/android/music/model/Editor;

    .line 367
    .line 368
    if-eqz v13, :cond_14

    .line 369
    .line 370
    move-object v13, v9

    .line 371
    check-cast v13, Lcom/apple/android/music/model/Editor;

    .line 372
    .line 373
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getStartTime()Ljava/util/Date;

    .line 374
    .line 375
    .line 376
    move-result-object v14

    .line 377
    if-eqz v14, :cond_14

    .line 378
    .line 379
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getEndTime()Ljava/util/Date;

    .line 380
    .line 381
    .line 382
    move-result-object v14

    .line 383
    if-eqz v14, :cond_14

    .line 384
    .line 385
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getEndTime()Ljava/util/Date;

    .line 386
    .line 387
    .line 388
    move-result-object v14

    .line 389
    invoke-virtual {v14}, Ljava/util/Date;->getTime()J

    .line 390
    .line 391
    .line 392
    move-result-wide v14

    .line 393
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 394
    .line 395
    .line 396
    move-result-wide v34

    .line 397
    cmp-long v14, v14, v34

    .line 398
    .line 399
    if-lez v14, :cond_14

    .line 400
    .line 401
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getStartTime()Ljava/util/Date;

    .line 402
    .line 403
    .line 404
    move-result-object v14

    .line 405
    invoke-virtual {v14}, Ljava/util/Date;->getTime()J

    .line 406
    .line 407
    .line 408
    move-result-wide v14

    .line 409
    invoke-static {v14, v15}, Landroid/text/format/DateUtils;->isToday(J)Z

    .line 410
    .line 411
    .line 412
    move-result v14

    .line 413
    if-eqz v14, :cond_13

    .line 414
    .line 415
    sget-object v13, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 416
    .line 417
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 418
    .line 419
    .line 420
    move-result-object v13

    .line 421
    const v14, 0x7f140b2b

    .line 422
    .line 423
    .line 424
    invoke-virtual {v13, v14}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v13

    .line 428
    move/from16 v32, v5

    .line 429
    .line 430
    goto :goto_f

    .line 431
    :cond_13
    sget-object v14, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 432
    .line 433
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 434
    .line 435
    .line 436
    move-result-object v14

    .line 437
    invoke-virtual {v13}, Lcom/apple/android/music/model/Editor;->getStartTime()Ljava/util/Date;

    .line 438
    .line 439
    .line 440
    move-result-object v13

    .line 441
    move/from16 v32, v5

    .line 442
    .line 443
    invoke-virtual {v13}, Ljava/util/Date;->getTime()J

    .line 444
    .line 445
    .line 446
    move-result-wide v4

    .line 447
    const v13, 0x10018

    .line 448
    .line 449
    .line 450
    invoke-static {v14, v4, v5, v13}, Landroid/text/format/DateUtils;->formatDateTime(Landroid/content/Context;JI)Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v4

    .line 454
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 455
    .line 456
    .line 457
    move-result-object v13

    .line 458
    :goto_f
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 459
    .line 460
    .line 461
    invoke-static {}, Lcom/apple/android/music/utils/i;->e()Z

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    if-eqz v4, :cond_15

    .line 466
    .line 467
    invoke-virtual {v13}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v13

    .line 471
    goto :goto_10

    .line 472
    :cond_14
    move/from16 v32, v5

    .line 473
    .line 474
    const-string v13, ""

    .line 475
    .line 476
    :cond_15
    :goto_10
    and-long v4, v2, v26

    .line 477
    .line 478
    cmp-long v4, v4, v21

    .line 479
    .line 480
    if-eqz v4, :cond_16

    .line 481
    .line 482
    if-eqz v13, :cond_16

    .line 483
    .line 484
    const/4 v4, 0x1

    .line 485
    goto :goto_12

    .line 486
    :cond_16
    :goto_11
    const/4 v4, 0x0

    .line 487
    goto :goto_12

    .line 488
    :cond_17
    move/from16 v32, v5

    .line 489
    .line 490
    move-object/from16 v13, v16

    .line 491
    .line 492
    goto :goto_11

    .line 493
    :cond_18
    move/from16 v32, v5

    .line 494
    .line 495
    move-wide/from16 v30, v14

    .line 496
    .line 497
    move-object/from16 v11, v16

    .line 498
    .line 499
    move-object v12, v11

    .line 500
    move-object v13, v12

    .line 501
    goto :goto_11

    .line 502
    :goto_12
    and-long v26, v2, v30

    .line 503
    .line 504
    cmp-long v5, v26, v21

    .line 505
    .line 506
    if-eqz v5, :cond_25

    .line 507
    .line 508
    if-eqz v7, :cond_19

    .line 509
    .line 510
    goto :goto_13

    .line 511
    :cond_19
    const/4 v4, 0x0

    .line 512
    :goto_13
    if-eqz v7, :cond_1a

    .line 513
    .line 514
    goto :goto_14

    .line 515
    :cond_1a
    move-object v12, v11

    .line 516
    :goto_14
    if-eqz v7, :cond_1b

    .line 517
    .line 518
    move-object v11, v13

    .line 519
    :cond_1b
    if-eqz v5, :cond_1d

    .line 520
    .line 521
    if-eqz v4, :cond_1c

    .line 522
    .line 523
    const-wide/32 v13, 0x1000000

    .line 524
    .line 525
    .line 526
    :goto_15
    or-long/2addr v2, v13

    .line 527
    goto :goto_16

    .line 528
    :cond_1c
    const-wide/32 v13, 0x800000

    .line 529
    .line 530
    .line 531
    goto :goto_15

    .line 532
    :cond_1d
    :goto_16
    if-eqz v4, :cond_1e

    .line 533
    .line 534
    const/16 v24, 0x0

    .line 535
    .line 536
    goto :goto_17

    .line 537
    :cond_1e
    const/16 v24, 0x8

    .line 538
    .line 539
    :goto_17
    if-nez v12, :cond_1f

    .line 540
    .line 541
    const/4 v4, 0x1

    .line 542
    goto :goto_18

    .line 543
    :cond_1f
    const/4 v4, 0x0

    .line 544
    :goto_18
    if-nez v11, :cond_20

    .line 545
    .line 546
    const/4 v13, 0x1

    .line 547
    goto :goto_19

    .line 548
    :cond_20
    const/4 v13, 0x0

    .line 549
    :goto_19
    and-long v14, v2, v30

    .line 550
    .line 551
    cmp-long v5, v14, v21

    .line 552
    .line 553
    if-eqz v5, :cond_22

    .line 554
    .line 555
    if-eqz v4, :cond_21

    .line 556
    .line 557
    const-wide/16 v14, 0x4000

    .line 558
    .line 559
    :goto_1a
    or-long/2addr v2, v14

    .line 560
    goto :goto_1b

    .line 561
    :cond_21
    const-wide/16 v14, 0x2000

    .line 562
    .line 563
    goto :goto_1a

    .line 564
    :cond_22
    :goto_1b
    and-long v14, v2, v30

    .line 565
    .line 566
    cmp-long v5, v14, v21

    .line 567
    .line 568
    if-eqz v5, :cond_23

    .line 569
    .line 570
    if-eqz v13, :cond_24

    .line 571
    .line 572
    const-wide/32 v14, 0x400000

    .line 573
    .line 574
    .line 575
    :goto_1c
    or-long/2addr v2, v14

    .line 576
    :cond_23
    move/from16 v15, v24

    .line 577
    .line 578
    goto :goto_1d

    .line 579
    :cond_24
    const-wide/32 v14, 0x200000

    .line 580
    .line 581
    .line 582
    goto :goto_1c

    .line 583
    :cond_25
    move-object/from16 v11, v16

    .line 584
    .line 585
    move-object v12, v11

    .line 586
    const/4 v4, 0x0

    .line 587
    const/4 v13, 0x0

    .line 588
    const/4 v15, 0x0

    .line 589
    :goto_1d
    and-long v26, v2, v30

    .line 590
    .line 591
    cmp-long v5, v26, v21

    .line 592
    .line 593
    if-eqz v5, :cond_28

    .line 594
    .line 595
    if-eqz v4, :cond_26

    .line 596
    .line 597
    const-string v12, ""

    .line 598
    .line 599
    :cond_26
    if-eqz v13, :cond_27

    .line 600
    .line 601
    const-string v11, ""

    .line 602
    .line 603
    :cond_27
    invoke-static {v12}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 604
    .line 605
    .line 606
    move-result-object v16

    .line 607
    invoke-static {v11}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 608
    .line 609
    .line 610
    move-result-object v4

    .line 611
    move-object/from16 v7, v16

    .line 612
    .line 613
    goto :goto_1e

    .line 614
    :cond_28
    move-object/from16 v4, v16

    .line 615
    .line 616
    move-object v7, v4

    .line 617
    :goto_1e
    if-eqz v5, :cond_29

    .line 618
    .line 619
    iget-object v5, v1, Lq8/M5;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 620
    .line 621
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 622
    .line 623
    .line 624
    iget-object v4, v1, Lq8/M5;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 625
    .line 626
    invoke-static {v4, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 627
    .line 628
    .line 629
    iget-object v4, v1, Lq8/N5;->h0:Landroid/widget/ImageView;

    .line 630
    .line 631
    move/from16 v5, v32

    .line 632
    .line 633
    invoke-virtual {v4, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 634
    .line 635
    .line 636
    iget-object v4, v1, Lq8/N5;->i0:Landroid/widget/LinearLayout;

    .line 637
    .line 638
    invoke-virtual {v4, v15}, Landroid/view/View;->setVisibility(I)V

    .line 639
    .line 640
    .line 641
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 642
    .line 643
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 644
    .line 645
    .line 646
    move-result-object v4

    .line 647
    iget-object v5, v1, Lq8/N5;->j0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 648
    .line 649
    invoke-interface {v4, v5, v10}, Lq8/w0;->j(Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 650
    .line 651
    .line 652
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 653
    .line 654
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    iget-object v5, v1, Lq8/N5;->k0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 659
    .line 660
    invoke-virtual {v4, v5, v9}, Lq8/W2;->E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 661
    .line 662
    .line 663
    iget-object v4, v1, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 664
    .line 665
    invoke-static {v4, v9}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 666
    .line 667
    .line 668
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 669
    .line 670
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 671
    .line 672
    .line 673
    move-result-object v4

    .line 674
    iget-object v5, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 675
    .line 676
    check-cast v5, Lq8/w0;

    .line 677
    .line 678
    iget-object v7, v1, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 679
    .line 680
    invoke-interface {v4, v5, v7, v9}, Lq8/w0;->e(Lq8/w0;Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 681
    .line 682
    .line 683
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 684
    .line 685
    check-cast v4, Lq8/w0;

    .line 686
    .line 687
    iget-object v7, v1, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 688
    .line 689
    const/4 v13, 0x0

    .line 690
    const/4 v14, 0x0

    .line 691
    move-object/from16 v16, v8

    .line 692
    .line 693
    const/4 v8, 0x0

    .line 694
    const/4 v10, 0x0

    .line 695
    const/4 v11, 0x0

    .line 696
    const/4 v12, 0x0

    .line 697
    const/4 v15, 0x0

    .line 698
    move-object/from16 v5, v16

    .line 699
    .line 700
    const/16 v16, 0x0

    .line 701
    .line 702
    move/from16 v26, v6

    .line 703
    .line 704
    move-object v6, v4

    .line 705
    move/from16 v4, v26

    .line 706
    .line 707
    move-wide/from16 v26, v2

    .line 708
    .line 709
    move/from16 v2, v28

    .line 710
    .line 711
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 712
    .line 713
    .line 714
    iget-object v3, v1, Lq8/M5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 715
    .line 716
    invoke-virtual {v3, v9}, Lcom/apple/android/music/common/CustomImageView;->setBadgeContentItem(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 717
    .line 718
    .line 719
    iget-object v3, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 720
    .line 721
    invoke-interface {v3}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 722
    .line 723
    .line 724
    move-result-object v3

    .line 725
    iget-object v6, v1, Lq8/M5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 726
    .line 727
    invoke-interface {v3, v6, v2, v9}, Lq8/w0;->v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V

    .line 728
    .line 729
    .line 730
    goto :goto_1f

    .line 731
    :cond_29
    move-wide/from16 v26, v2

    .line 732
    .line 733
    move v4, v6

    .line 734
    move-object v5, v8

    .line 735
    :goto_1f
    const-wide/16 v2, 0x411

    .line 736
    .line 737
    and-long v2, v26, v2

    .line 738
    .line 739
    cmp-long v2, v2, v21

    .line 740
    .line 741
    if-eqz v2, :cond_2a

    .line 742
    .line 743
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 744
    .line 745
    invoke-interface {v2}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 746
    .line 747
    .line 748
    move-result-object v2

    .line 749
    iget-object v3, v1, Lq8/M5;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 750
    .line 751
    invoke-interface {v2, v3, v9, v0}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 752
    .line 753
    .line 754
    :cond_2a
    const-wide/16 v2, 0x400

    .line 755
    .line 756
    and-long v2, v26, v2

    .line 757
    .line 758
    cmp-long v0, v2, v21

    .line 759
    .line 760
    if-eqz v0, :cond_2b

    .line 761
    .line 762
    iget-object v0, v1, Lq8/N5;->g0:Landroid/widget/FrameLayout;

    .line 763
    .line 764
    iget-object v2, v1, Lq8/N5;->l0:LU8/b;

    .line 765
    .line 766
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 767
    .line 768
    .line 769
    iget-object v0, v1, Lq8/N5;->g0:Landroid/widget/FrameLayout;

    .line 770
    .line 771
    iget-object v2, v1, Lq8/N5;->m0:LU8/c;

    .line 772
    .line 773
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 774
    .line 775
    .line 776
    :cond_2b
    const-wide/16 v2, 0x501

    .line 777
    .line 778
    and-long v2, v26, v2

    .line 779
    .line 780
    cmp-long v0, v2, v21

    .line 781
    .line 782
    if-eqz v0, :cond_2c

    .line 783
    .line 784
    iget-object v0, v1, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 785
    .line 786
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 787
    .line 788
    .line 789
    :cond_2c
    and-long v2, v26, v19

    .line 790
    .line 791
    cmp-long v0, v2, v21

    .line 792
    .line 793
    if-eqz v0, :cond_2d

    .line 794
    .line 795
    iget-object v0, v1, Lq8/M5;->a0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 796
    .line 797
    move/from16 v2, v33

    .line 798
    .line 799
    invoke-static {v0, v4, v2, v5}, Lq8/T1;->a(Lcom/apple/android/music/common/views/CustomTextView;ZZLjava/lang/CharSequence;)V

    .line 800
    .line 801
    .line 802
    :cond_2d
    and-long v2, v26, v17

    .line 803
    .line 804
    cmp-long v0, v2, v21

    .line 805
    .line 806
    if-eqz v0, :cond_2e

    .line 807
    .line 808
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 809
    .line 810
    move-object v6, v0

    .line 811
    check-cast v6, Lq8/w0;

    .line 812
    .line 813
    iget-object v7, v1, Lq8/M5;->b0:Lcom/apple/android/music/common/CustomImageView;

    .line 814
    .line 815
    sget-object v11, Lcom/apple/android/music/i0;->SQUARE:Lcom/apple/android/music/i0;

    .line 816
    .line 817
    const/4 v13, 0x0

    .line 818
    const/4 v14, 0x0

    .line 819
    const/4 v10, 0x0

    .line 820
    const/4 v15, 0x0

    .line 821
    const/16 v16, 0x0

    .line 822
    .line 823
    move-object/from16 v8, v23

    .line 824
    .line 825
    move-object/from16 v12, v25

    .line 826
    .line 827
    invoke-static/range {v6 .. v16}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 828
    .line 829
    .line 830
    :cond_2e
    return-void

    .line 831
    :catchall_0
    move-exception v0

    .line 832
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 833
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/M5;->c0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/N5;->n0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/N5;->n0:J

    .line 14
    .line 15
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    const/16 p1, 0x5c

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 27
    throw p1
.end method

.method public final p0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/M5;->d0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/N5;->n0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/N5;->n0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x5f

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/M5;->e0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/N5;->n0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/N5;->n0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x150

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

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
    move-exception p1

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw p1
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/N5;->n0:J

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
    iput-wide v0, p0, Lq8/N5;->n0:J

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

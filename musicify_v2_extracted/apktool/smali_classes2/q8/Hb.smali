.class public final Lq8/Hb;
.super Lq8/Gb;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final n0:Landroid/util/SparseIntArray;


# instance fields
.field public final h0:Landroid/widget/RelativeLayout;

.field public final i0:Landroid/widget/ImageView;

.field public final j0:LU8/b;

.field public final k0:LU8/c;

.field public final l0:LU8/b;

.field public m0:J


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
    sput-object v0, Lq8/Hb;->n0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a08f5

    .line 9
    .line 10
    .line 11
    const/16 v2, 0x8

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a08f8

    .line 17
    .line 18
    .line 19
    const/16 v2, 0x9

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 14

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/Hb;->n0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xa

    .line 6
    .line 7
    const/4 v9, 0x0

    .line 8
    invoke-static {p1, v2, v1, v9, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v10

    .line 12
    const/4 v11, 0x1

    .line 13
    aget-object v0, v10, v11

    .line 14
    .line 15
    move-object v3, v0

    .line 16
    check-cast v3, Lcom/apple/android/music/common/views/Monogram;

    .line 17
    .line 18
    const/16 v0, 0x8

    .line 19
    .line 20
    aget-object v0, v10, v0

    .line 21
    .line 22
    check-cast v0, Landroid/widget/FrameLayout;

    .line 23
    .line 24
    const/4 v12, 0x2

    .line 25
    aget-object v0, v10, v12

    .line 26
    .line 27
    move-object v4, v0

    .line 28
    check-cast v4, Lcom/apple/android/music/common/CustomImageView;

    .line 29
    .line 30
    const/16 v0, 0x9

    .line 31
    .line 32
    aget-object v0, v10, v0

    .line 33
    .line 34
    check-cast v0, Landroid/widget/LinearLayout;

    .line 35
    .line 36
    const/4 v0, 0x7

    .line 37
    aget-object v0, v10, v0

    .line 38
    .line 39
    move-object v5, v0

    .line 40
    check-cast v5, Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 41
    .line 42
    const/4 v13, 0x3

    .line 43
    aget-object v0, v10, v13

    .line 44
    .line 45
    move-object v6, v0

    .line 46
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 47
    .line 48
    const/4 v0, 0x6

    .line 49
    aget-object v0, v10, v0

    .line 50
    .line 51
    move-object v7, v0

    .line 52
    check-cast v7, Lcom/apple/android/music/common/views/CustomTextView;

    .line 53
    .line 54
    const/4 v0, 0x5

    .line 55
    aget-object v0, v10, v0

    .line 56
    .line 57
    move-object v8, v0

    .line 58
    check-cast v8, Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    move-object v0, p0

    .line 61
    move-object v1, p1

    .line 62
    invoke-direct/range {v0 .. v8}, Lq8/Gb;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/Monogram;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextToggleButton;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 63
    .line 64
    .line 65
    const-wide/16 v3, -0x1

    .line 66
    .line 67
    iput-wide v3, p0, Lq8/Hb;->m0:J

    .line 68
    .line 69
    const/4 p1, 0x0

    .line 70
    aget-object p1, v10, p1

    .line 71
    .line 72
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 73
    .line 74
    iput-object p1, p0, Lq8/Hb;->h0:Landroid/widget/RelativeLayout;

    .line 75
    .line 76
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    const/4 p1, 0x4

    .line 80
    aget-object p1, v10, p1

    .line 81
    .line 82
    check-cast p1, Landroid/widget/ImageView;

    .line 83
    .line 84
    iput-object p1, p0, Lq8/Hb;->i0:Landroid/widget/ImageView;

    .line 85
    .line 86
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lq8/Gb;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 90
    .line 91
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lq8/Gb;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 95
    .line 96
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lq8/Gb;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 100
    .line 101
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    iget-object p1, p0, Lq8/Gb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 105
    .line 106
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    iget-object p1, p0, Lq8/Gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 110
    .line 111
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iget-object p1, p0, Lq8/Gb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    invoke-virtual {p1, v9}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    const p1, 0x7f0a02dc

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2, p1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    new-instance p1, LU8/b;

    .line 126
    .line 127
    invoke-direct {p1, p0, v11}, LU8/b;-><init>(LU8/b$a;I)V

    .line 128
    .line 129
    .line 130
    iput-object p1, p0, Lq8/Hb;->j0:LU8/b;

    .line 131
    .line 132
    new-instance p1, LU8/c;

    .line 133
    .line 134
    invoke-direct {p1, p0, v12}, LU8/c;-><init>(LU8/c$a;I)V

    .line 135
    .line 136
    .line 137
    iput-object p1, p0, Lq8/Hb;->k0:LU8/c;

    .line 138
    .line 139
    new-instance p1, LU8/b;

    .line 140
    .line 141
    invoke-direct {p1, p0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 142
    .line 143
    .line 144
    iput-object p1, p0, Lq8/Hb;->l0:LU8/b;

    .line 145
    .line 146
    invoke-virtual {p0}, Lq8/Hb;->x()V

    .line 147
    .line 148
    .line 149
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
    check-cast p3, Lcom/apple/android/music/model/SocialProfile;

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
    iget-wide p2, p0, Lq8/Hb;->m0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/Hb;->m0:J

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
    iget-wide p2, p0, Lq8/Hb;->m0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/Hb;->m0:J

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
    const/16 p3, 0x12d

    .line 40
    .line 41
    if-ne p2, p3, :cond_3

    .line 42
    .line 43
    monitor-enter p0

    .line 44
    :try_start_2
    iget-wide p2, p0, Lq8/Hb;->m0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x40

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/Hb;->m0:J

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
    const/16 p3, 0x194

    .line 57
    .line 58
    if-ne p2, p3, :cond_4

    .line 59
    .line 60
    monitor-enter p0

    .line 61
    :try_start_3
    iget-wide p2, p0, Lq8/Hb;->m0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x80

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/Hb;->m0:J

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
    iget-object p2, p0, Lq8/Gb;->e0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/Gb;->f0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/Gb;->d0:Lcom/apple/android/music/model/SocialProfile;

    .line 13
    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->y(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    iget-object p2, p0, Lq8/Gb;->e0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/Gb;->f0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/Gb;->d0:Lcom/apple/android/music/model/SocialProfile;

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
    iget-object v0, p0, Lq8/Gb;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/Gb;->f0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/Gb;->d0:Lcom/apple/android/music/model/SocialProfile;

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
    .locals 2

    .line 1
    const/16 v0, 0x5c

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lcom/apple/android/music/model/SocialProfile;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/Hb;->o0(Lcom/apple/android/music/model/SocialProfile;)V

    .line 9
    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    const/16 v0, 0x12e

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
    invoke-virtual {p0, p1}, Lq8/Hb;->setPosition(I)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0xc4

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Float;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lq8/Hb;->q0(F)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/16 v0, 0x5f

    .line 51
    .line 52
    if-ne v0, p1, :cond_4

    .line 53
    .line 54
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 55
    .line 56
    invoke-virtual {p0, p2}, Lq8/Hb;->p0(Lcom/apple/android/music/common/R0;)V

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :cond_4
    const/4 p0, 0x0

    .line 61
    return p0
.end method

.method public final l()V
    .locals 48

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/Hb;->m0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/Hb;->m0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/Gb;->d0:Lcom/apple/android/music/model/SocialProfile;

    .line 12
    .line 13
    iget v6, v1, Lq8/Gb;->g0:F

    .line 14
    .line 15
    const-wide/16 v7, 0x1e1

    .line 16
    .line 17
    and-long/2addr v7, v2

    .line 18
    cmp-long v7, v7, v4

    .line 19
    .line 20
    const-wide/16 v12, 0x121

    .line 21
    .line 22
    const-wide/16 v14, 0x141

    .line 23
    .line 24
    const-wide/16 v16, 0x101

    .line 25
    .line 26
    const-wide/16 v18, 0x181

    .line 27
    .line 28
    const/16 v20, 0x8

    .line 29
    .line 30
    const/16 v21, 0x0

    .line 31
    .line 32
    const/16 v22, 0x1

    .line 33
    .line 34
    const/16 v23, 0x0

    .line 35
    .line 36
    const/16 v24, 0x0

    .line 37
    .line 38
    if-eqz v7, :cond_1c

    .line 39
    .line 40
    and-long v25, v2, v16

    .line 41
    .line 42
    cmp-long v7, v25, v4

    .line 43
    .line 44
    if-eqz v7, :cond_7

    .line 45
    .line 46
    invoke-static {v0}, Lq8/G0;->G(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 47
    .line 48
    .line 49
    move-result v24

    .line 50
    move-wide/from16 v25, v4

    .line 51
    .line 52
    iget-object v4, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4, v0}, Lq8/G0;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-static {v0}, Lq8/G0;->e(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v7, :cond_1

    .line 67
    .line 68
    if-eqz v24, :cond_0

    .line 69
    .line 70
    const-wide/32 v27, 0x10000

    .line 71
    .line 72
    .line 73
    :goto_0
    or-long v2, v2, v27

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_0
    const-wide/32 v27, 0x8000

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    :goto_1
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getImageAspectRatio()F

    .line 85
    .line 86
    .line 87
    move-result v27

    .line 88
    if-eqz v24, :cond_2

    .line 89
    .line 90
    move/from16 v24, v23

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_2
    move/from16 v24, v20

    .line 94
    .line 95
    :goto_2
    if-eqz v4, :cond_3

    .line 96
    .line 97
    move/from16 v28, v22

    .line 98
    .line 99
    goto :goto_3

    .line 100
    :cond_3
    move/from16 v28, v23

    .line 101
    .line 102
    :goto_3
    and-long v29, v2, v16

    .line 103
    .line 104
    cmp-long v29, v29, v25

    .line 105
    .line 106
    if-eqz v29, :cond_5

    .line 107
    .line 108
    if-eqz v28, :cond_4

    .line 109
    .line 110
    const-wide/16 v29, 0x400

    .line 111
    .line 112
    :goto_4
    or-long v2, v2, v29

    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_4
    const-wide/16 v29, 0x200

    .line 116
    .line 117
    goto :goto_4

    .line 118
    :cond_5
    :goto_5
    if-eqz v28, :cond_6

    .line 119
    .line 120
    move/from16 v28, v23

    .line 121
    .line 122
    goto :goto_6

    .line 123
    :cond_6
    move/from16 v28, v20

    .line 124
    .line 125
    :goto_6
    move/from16 v47, v27

    .line 126
    .line 127
    move/from16 v27, v24

    .line 128
    .line 129
    move/from16 v24, v47

    .line 130
    .line 131
    goto :goto_7

    .line 132
    :cond_7
    move-wide/from16 v25, v4

    .line 133
    .line 134
    move-object/from16 v4, v21

    .line 135
    .line 136
    move-object v7, v4

    .line 137
    move/from16 v5, v23

    .line 138
    .line 139
    move/from16 v27, v5

    .line 140
    .line 141
    move/from16 v28, v27

    .line 142
    .line 143
    :goto_7
    and-long v29, v2, v18

    .line 144
    .line 145
    cmp-long v29, v29, v25

    .line 146
    .line 147
    if-eqz v29, :cond_c

    .line 148
    .line 149
    if-eqz v0, :cond_8

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialProfile;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    .line 152
    .line 153
    .line 154
    move-result-object v30

    .line 155
    move-object/from16 v8, v30

    .line 156
    .line 157
    :goto_8
    const-wide/16 v30, 0x2000

    .line 158
    .line 159
    goto :goto_9

    .line 160
    :cond_8
    move-object/from16 v8, v21

    .line 161
    .line 162
    goto :goto_8

    .line 163
    :goto_9
    sget-object v9, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 164
    .line 165
    if-ne v8, v9, :cond_9

    .line 166
    .line 167
    move/from16 v9, v22

    .line 168
    .line 169
    :goto_a
    const-wide/32 v32, 0x80000

    .line 170
    .line 171
    .line 172
    goto :goto_b

    .line 173
    :cond_9
    move/from16 v9, v23

    .line 174
    .line 175
    goto :goto_a

    .line 176
    :goto_b
    invoke-static {v8}, Lq8/G0;->d(Lcom/apple/android/music/model/SocialProfileStatus;)I

    .line 177
    .line 178
    .line 179
    move-result v10

    .line 180
    if-eqz v29, :cond_b

    .line 181
    .line 182
    if-eqz v9, :cond_a

    .line 183
    .line 184
    const-wide/32 v34, 0x100000

    .line 185
    .line 186
    .line 187
    or-long v2, v2, v34

    .line 188
    .line 189
    goto :goto_c

    .line 190
    :cond_a
    or-long v2, v2, v32

    .line 191
    .line 192
    :cond_b
    :goto_c
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 193
    .line 194
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 195
    .line 196
    .line 197
    move-result-object v11

    .line 198
    invoke-virtual {v11, v10}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v10

    .line 202
    goto :goto_d

    .line 203
    :cond_c
    const-wide/16 v30, 0x2000

    .line 204
    .line 205
    const-wide/32 v32, 0x80000

    .line 206
    .line 207
    .line 208
    move-object/from16 v8, v21

    .line 209
    .line 210
    move-object v10, v8

    .line 211
    move/from16 v9, v23

    .line 212
    .line 213
    :goto_d
    and-long v34, v2, v14

    .line 214
    .line 215
    cmp-long v11, v34, v25

    .line 216
    .line 217
    if-eqz v11, :cond_10

    .line 218
    .line 219
    if-eqz v0, :cond_d

    .line 220
    .line 221
    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialProfile;->getNetworkBadgeUrl()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v29

    .line 225
    goto :goto_e

    .line 226
    :cond_d
    move-object/from16 v29, v21

    .line 227
    .line 228
    :goto_e
    if-eqz v29, :cond_e

    .line 229
    .line 230
    move/from16 v34, v22

    .line 231
    .line 232
    goto :goto_f

    .line 233
    :cond_e
    move/from16 v34, v23

    .line 234
    .line 235
    :goto_f
    if-eqz v11, :cond_11

    .line 236
    .line 237
    if-eqz v34, :cond_f

    .line 238
    .line 239
    const-wide/16 v35, 0x4000

    .line 240
    .line 241
    or-long v2, v2, v35

    .line 242
    .line 243
    goto :goto_10

    .line 244
    :cond_f
    or-long v2, v2, v30

    .line 245
    .line 246
    goto :goto_10

    .line 247
    :cond_10
    move-object/from16 v29, v21

    .line 248
    .line 249
    move/from16 v34, v23

    .line 250
    .line 251
    :cond_11
    :goto_10
    and-long v35, v2, v12

    .line 252
    .line 253
    cmp-long v11, v35, v25

    .line 254
    .line 255
    if-eqz v11, :cond_1b

    .line 256
    .line 257
    if-eqz v0, :cond_12

    .line 258
    .line 259
    invoke-virtual {v0}, Lcom/apple/android/music/model/BaseContentItem;->getImageUrl()Ljava/lang/String;

    .line 260
    .line 261
    .line 262
    move-result-object v21

    .line 263
    :cond_12
    if-nez v21, :cond_13

    .line 264
    .line 265
    move/from16 v35, v22

    .line 266
    .line 267
    goto :goto_11

    .line 268
    :cond_13
    move/from16 v35, v23

    .line 269
    .line 270
    :goto_11
    if-eqz v21, :cond_14

    .line 271
    .line 272
    move/from16 v36, v22

    .line 273
    .line 274
    goto :goto_12

    .line 275
    :cond_14
    move/from16 v36, v23

    .line 276
    .line 277
    :goto_12
    if-eqz v11, :cond_16

    .line 278
    .line 279
    if-eqz v35, :cond_15

    .line 280
    .line 281
    const-wide/32 v37, 0x400000

    .line 282
    .line 283
    .line 284
    :goto_13
    or-long v2, v2, v37

    .line 285
    .line 286
    goto :goto_14

    .line 287
    :cond_15
    const-wide/32 v37, 0x200000

    .line 288
    .line 289
    .line 290
    goto :goto_13

    .line 291
    :cond_16
    :goto_14
    and-long v37, v2, v12

    .line 292
    .line 293
    cmp-long v11, v37, v25

    .line 294
    .line 295
    if-eqz v11, :cond_18

    .line 296
    .line 297
    if-eqz v36, :cond_17

    .line 298
    .line 299
    const-wide/16 v37, 0x1000

    .line 300
    .line 301
    :goto_15
    or-long v2, v2, v37

    .line 302
    .line 303
    goto :goto_16

    .line 304
    :cond_17
    const-wide/16 v37, 0x800

    .line 305
    .line 306
    goto :goto_15

    .line 307
    :cond_18
    :goto_16
    if-eqz v35, :cond_19

    .line 308
    .line 309
    move/from16 v11, v20

    .line 310
    .line 311
    goto :goto_17

    .line 312
    :cond_19
    move/from16 v11, v23

    .line 313
    .line 314
    :goto_17
    if-eqz v36, :cond_1a

    .line 315
    .line 316
    move/from16 v35, v20

    .line 317
    .line 318
    goto :goto_18

    .line 319
    :cond_1a
    move/from16 v35, v23

    .line 320
    .line 321
    :goto_18
    move-wide/from16 v37, v2

    .line 322
    .line 323
    move-wide/from16 v45, v14

    .line 324
    .line 325
    move-object/from16 v36, v21

    .line 326
    .line 327
    move/from16 v14, v27

    .line 328
    .line 329
    move/from16 v15, v28

    .line 330
    .line 331
    move/from16 v2, v35

    .line 332
    .line 333
    :goto_19
    move-wide/from16 v27, v12

    .line 334
    .line 335
    move/from16 v13, v24

    .line 336
    .line 337
    move-object/from16 v12, v29

    .line 338
    .line 339
    goto :goto_1a

    .line 340
    :cond_1b
    move-wide/from16 v37, v2

    .line 341
    .line 342
    move-wide/from16 v45, v14

    .line 343
    .line 344
    move-object/from16 v36, v21

    .line 345
    .line 346
    move/from16 v2, v23

    .line 347
    .line 348
    move v11, v2

    .line 349
    move/from16 v14, v27

    .line 350
    .line 351
    move/from16 v15, v28

    .line 352
    .line 353
    goto :goto_19

    .line 354
    :cond_1c
    move-wide/from16 v25, v4

    .line 355
    .line 356
    const-wide/16 v30, 0x2000

    .line 357
    .line 358
    const-wide/32 v32, 0x80000

    .line 359
    .line 360
    .line 361
    move-wide/from16 v37, v2

    .line 362
    .line 363
    move-wide/from16 v27, v12

    .line 364
    .line 365
    move-wide/from16 v45, v14

    .line 366
    .line 367
    move-object/from16 v4, v21

    .line 368
    .line 369
    move-object v7, v4

    .line 370
    move-object v8, v7

    .line 371
    move-object v10, v8

    .line 372
    move-object v12, v10

    .line 373
    move-object/from16 v36, v12

    .line 374
    .line 375
    move/from16 v2, v23

    .line 376
    .line 377
    move v5, v2

    .line 378
    move v9, v5

    .line 379
    move v11, v9

    .line 380
    move v14, v11

    .line 381
    move v15, v14

    .line 382
    move/from16 v34, v15

    .line 383
    .line 384
    move/from16 v13, v24

    .line 385
    .line 386
    :goto_1a
    and-long v29, v37, v30

    .line 387
    .line 388
    cmp-long v3, v29, v25

    .line 389
    .line 390
    if-eqz v3, :cond_1d

    .line 391
    .line 392
    if-eqz v0, :cond_1d

    .line 393
    .line 394
    iget-boolean v0, v0, Lcom/apple/android/music/model/SocialProfile;->isVerified:Z

    .line 395
    .line 396
    goto :goto_1b

    .line 397
    :cond_1d
    move/from16 v0, v23

    .line 398
    .line 399
    :goto_1b
    and-long v29, v37, v32

    .line 400
    .line 401
    cmp-long v3, v29, v25

    .line 402
    .line 403
    if-eqz v3, :cond_1e

    .line 404
    .line 405
    sget-object v3, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 406
    .line 407
    if-ne v8, v3, :cond_1e

    .line 408
    .line 409
    move/from16 v3, v22

    .line 410
    .line 411
    goto :goto_1c

    .line 412
    :cond_1e
    move/from16 v3, v23

    .line 413
    .line 414
    :goto_1c
    and-long v29, v37, v45

    .line 415
    .line 416
    cmp-long v21, v29, v25

    .line 417
    .line 418
    if-eqz v21, :cond_23

    .line 419
    .line 420
    if-eqz v34, :cond_1f

    .line 421
    .line 422
    move/from16 v0, v22

    .line 423
    .line 424
    :cond_1f
    if-eqz v21, :cond_21

    .line 425
    .line 426
    if-eqz v0, :cond_20

    .line 427
    .line 428
    const-wide/32 v29, 0x1000000

    .line 429
    .line 430
    .line 431
    :goto_1d
    or-long v29, v37, v29

    .line 432
    .line 433
    goto :goto_1e

    .line 434
    :cond_20
    const-wide/32 v29, 0x800000

    .line 435
    .line 436
    .line 437
    goto :goto_1d

    .line 438
    :cond_21
    move-wide/from16 v29, v37

    .line 439
    .line 440
    :goto_1e
    if-eqz v0, :cond_22

    .line 441
    .line 442
    move/from16 v20, v23

    .line 443
    .line 444
    :cond_22
    move/from16 v0, v20

    .line 445
    .line 446
    move-wide/from16 v37, v29

    .line 447
    .line 448
    goto :goto_1f

    .line 449
    :cond_23
    move/from16 v0, v23

    .line 450
    .line 451
    :goto_1f
    and-long v20, v37, v18

    .line 452
    .line 453
    cmp-long v20, v20, v25

    .line 454
    .line 455
    const-wide/32 v29, 0x20000

    .line 456
    .line 457
    .line 458
    if-eqz v20, :cond_26

    .line 459
    .line 460
    if-eqz v9, :cond_24

    .line 461
    .line 462
    move/from16 v3, v22

    .line 463
    .line 464
    :cond_24
    if-eqz v20, :cond_27

    .line 465
    .line 466
    if-eqz v3, :cond_25

    .line 467
    .line 468
    const-wide/32 v20, 0x40000

    .line 469
    .line 470
    .line 471
    or-long v37, v37, v20

    .line 472
    .line 473
    goto :goto_20

    .line 474
    :cond_25
    or-long v37, v37, v29

    .line 475
    .line 476
    goto :goto_20

    .line 477
    :cond_26
    move/from16 v3, v23

    .line 478
    .line 479
    :cond_27
    :goto_20
    and-long v20, v37, v29

    .line 480
    .line 481
    cmp-long v9, v20, v25

    .line 482
    .line 483
    if-eqz v9, :cond_28

    .line 484
    .line 485
    sget-object v9, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 486
    .line 487
    if-ne v8, v9, :cond_28

    .line 488
    .line 489
    move/from16 v8, v22

    .line 490
    .line 491
    goto :goto_21

    .line 492
    :cond_28
    move/from16 v8, v23

    .line 493
    .line 494
    :goto_21
    and-long v20, v37, v18

    .line 495
    .line 496
    cmp-long v9, v20, v25

    .line 497
    .line 498
    if-eqz v9, :cond_2c

    .line 499
    .line 500
    if-eqz v3, :cond_29

    .line 501
    .line 502
    move/from16 v8, v22

    .line 503
    .line 504
    :cond_29
    if-eqz v9, :cond_2b

    .line 505
    .line 506
    if-eqz v8, :cond_2a

    .line 507
    .line 508
    const-wide/32 v20, 0x4000000

    .line 509
    .line 510
    .line 511
    :goto_22
    or-long v37, v37, v20

    .line 512
    .line 513
    goto :goto_23

    .line 514
    :cond_2a
    const-wide/32 v20, 0x2000000

    .line 515
    .line 516
    .line 517
    goto :goto_22

    .line 518
    :cond_2b
    :goto_23
    xor-int/lit8 v23, v8, 0x1

    .line 519
    .line 520
    :cond_2c
    move/from16 v3, v23

    .line 521
    .line 522
    move-wide/from16 v8, v37

    .line 523
    .line 524
    const-wide/16 v20, 0x100

    .line 525
    .line 526
    and-long v20, v8, v20

    .line 527
    .line 528
    cmp-long v20, v20, v25

    .line 529
    .line 530
    if-eqz v20, :cond_2d

    .line 531
    .line 532
    move-wide/from16 v20, v8

    .line 533
    .line 534
    iget-object v8, v1, Lq8/Hb;->h0:Landroid/widget/RelativeLayout;

    .line 535
    .line 536
    iget-object v9, v1, Lq8/Hb;->j0:LU8/b;

    .line 537
    .line 538
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 539
    .line 540
    .line 541
    iget-object v8, v1, Lq8/Hb;->h0:Landroid/widget/RelativeLayout;

    .line 542
    .line 543
    iget-object v9, v1, Lq8/Hb;->k0:LU8/c;

    .line 544
    .line 545
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 546
    .line 547
    .line 548
    iget-object v8, v1, Lq8/Gb;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 549
    .line 550
    iget-object v9, v1, Lq8/Hb;->l0:LU8/b;

    .line 551
    .line 552
    invoke-virtual {v8, v9}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 553
    .line 554
    .line 555
    goto :goto_24

    .line 556
    :cond_2d
    move-wide/from16 v20, v8

    .line 557
    .line 558
    :goto_24
    const-wide/16 v8, 0x108

    .line 559
    .line 560
    and-long v8, v20, v8

    .line 561
    .line 562
    cmp-long v8, v8, v25

    .line 563
    .line 564
    if-eqz v8, :cond_2e

    .line 565
    .line 566
    iget-object v8, v1, Lq8/Hb;->h0:Landroid/widget/RelativeLayout;

    .line 567
    .line 568
    invoke-static {v8, v6}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 569
    .line 570
    .line 571
    iget-object v8, v1, Lq8/Hb;->h0:Landroid/widget/RelativeLayout;

    .line 572
    .line 573
    invoke-static {v8, v6}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 574
    .line 575
    .line 576
    :cond_2e
    and-long v8, v20, v16

    .line 577
    .line 578
    cmp-long v6, v8, v25

    .line 579
    .line 580
    if-eqz v6, :cond_2f

    .line 581
    .line 582
    iget-object v6, v1, Lq8/Hb;->i0:Landroid/widget/ImageView;

    .line 583
    .line 584
    sget-object v8, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 585
    .line 586
    invoke-virtual {v6, v5}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 587
    .line 588
    .line 589
    iget-object v5, v1, Lq8/Hb;->i0:Landroid/widget/ImageView;

    .line 590
    .line 591
    invoke-virtual {v5, v14}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 592
    .line 593
    .line 594
    iget-object v5, v1, Lq8/Gb;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 595
    .line 596
    invoke-virtual {v5, v7}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 597
    .line 598
    .line 599
    iget-object v5, v1, Lq8/Gb;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 600
    .line 601
    invoke-virtual {v5, v13}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 602
    .line 603
    .line 604
    iget-object v5, v1, Lq8/Gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 605
    .line 606
    invoke-static {v5, v4}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 607
    .line 608
    .line 609
    iget-object v4, v1, Lq8/Gb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 610
    .line 611
    invoke-virtual {v4, v15}, Landroid/view/View;->setVisibility(I)V

    .line 612
    .line 613
    .line 614
    iget-object v4, v1, Lq8/Gb;->c0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 615
    .line 616
    invoke-static {v4, v7}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 617
    .line 618
    .line 619
    :cond_2f
    and-long v4, v20, v27

    .line 620
    .line 621
    cmp-long v4, v4, v25

    .line 622
    .line 623
    if-eqz v4, :cond_30

    .line 624
    .line 625
    iget-object v4, v1, Lq8/Gb;->X:Lcom/apple/android/music/common/views/Monogram;

    .line 626
    .line 627
    invoke-virtual {v4, v2}, Landroid/view/View;->setVisibility(I)V

    .line 628
    .line 629
    .line 630
    iget-object v2, v1, Lq8/Gb;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 631
    .line 632
    invoke-virtual {v2, v11}, Landroid/view/View;->setVisibility(I)V

    .line 633
    .line 634
    .line 635
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 636
    .line 637
    move-object/from16 v34, v2

    .line 638
    .line 639
    check-cast v34, Lq8/w0;

    .line 640
    .line 641
    iget-object v2, v1, Lq8/Gb;->Y:Lcom/apple/android/music/common/CustomImageView;

    .line 642
    .line 643
    sget-object v39, Lcom/apple/android/music/i0;->CIRCLE:Lcom/apple/android/music/i0;

    .line 644
    .line 645
    const/16 v41, 0x0

    .line 646
    .line 647
    const/16 v42, 0x0

    .line 648
    .line 649
    const/16 v37, 0x0

    .line 650
    .line 651
    const/16 v38, 0x0

    .line 652
    .line 653
    const/16 v40, 0x0

    .line 654
    .line 655
    const/16 v43, 0x0

    .line 656
    .line 657
    const/16 v44, 0x0

    .line 658
    .line 659
    move-object/from16 v35, v2

    .line 660
    .line 661
    invoke-static/range {v34 .. v44}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 662
    .line 663
    .line 664
    :cond_30
    and-long v4, v20, v18

    .line 665
    .line 666
    cmp-long v2, v4, v25

    .line 667
    .line 668
    if-eqz v2, :cond_31

    .line 669
    .line 670
    iget-object v2, v1, Lq8/Gb;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 671
    .line 672
    invoke-static {v2, v3}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 673
    .line 674
    .line 675
    iget-object v2, v1, Lq8/Gb;->Z:Lcom/apple/android/music/common/views/CustomTextToggleButton;

    .line 676
    .line 677
    invoke-static {v2, v10}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 678
    .line 679
    .line 680
    :cond_31
    and-long v2, v20, v45

    .line 681
    .line 682
    cmp-long v2, v2, v25

    .line 683
    .line 684
    if-eqz v2, :cond_32

    .line 685
    .line 686
    iget-object v2, v1, Lq8/Gb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 687
    .line 688
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 689
    .line 690
    .line 691
    iget-object v0, v1, Lq8/Gb;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 692
    .line 693
    invoke-static {v0, v12}, Lq8/G0;->o(Landroid/view/View;Ljava/lang/String;)V

    .line 694
    .line 695
    .line 696
    :cond_32
    return-void

    .line 697
    :catchall_0
    move-exception v0

    .line 698
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 699
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/SocialProfile;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/Gb;->d0:Lcom/apple/android/music/model/SocialProfile;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/Hb;->m0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/Hb;->m0:J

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
    iput-object p1, p0, Lq8/Gb;->e0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Hb;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Hb;->m0:J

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

.method public final q0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/Gb;->g0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Hb;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Hb;->m0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xc4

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
    iput p1, p0, Lq8/Gb;->f0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/Hb;->m0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/Hb;->m0:J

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
    iget-wide v0, p0, Lq8/Hb;->m0:J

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
    const-wide/16 v0, 0x100

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/Hb;->m0:J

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

.class public final Lq8/hd;
.super Lq8/fd;
.source "MusicApp"

# interfaces
.implements LU8/b$a;
.implements LU8/c$a;


# static fields
.field public static final A0:Landroidx/databinding/ViewDataBinding$f;


# instance fields
.field public final v0:Lq8/xd;

.field public final w0:Lq8/sd;

.field public final x0:LU8/b;

.field public final y0:LU8/c;

.field public z0:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/databinding/ViewDataBinding$f;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroidx/databinding/ViewDataBinding$f;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lq8/hd;->A0:Landroidx/databinding/ViewDataBinding$f;

    .line 9
    .line 10
    const-string v1, "small_list_d_item_end"

    .line 11
    .line 12
    filled-new-array {v1}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x7

    .line 17
    filled-new-array {v2}, [I

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f0d0740

    .line 22
    .line 23
    .line 24
    filled-new-array {v3}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    const/4 v4, 0x1

    .line 29
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 30
    .line 31
    .line 32
    const-string v1, "small_list_d_start"

    .line 33
    .line 34
    const-string v2, "small_list_d_mid"

    .line 35
    .line 36
    filled-new-array {v1, v2}, [Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x5

    .line 41
    const/4 v3, 0x6

    .line 42
    filled-new-array {v2, v3}, [I

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const v3, 0x7f0d0744

    .line 47
    .line 48
    .line 49
    const v4, 0x7f0d0742

    .line 50
    .line 51
    .line 52
    filled-new-array {v3, v4}, [I

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    const/4 v4, 0x4

    .line 57
    invoke-virtual {v0, v4, v1, v2, v3}, Landroidx/databinding/ViewDataBinding$f;->a(I[Ljava/lang/String;[I[I)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 17

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/hd;->A0:Landroidx/databinding/ViewDataBinding$f;

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    const/4 v15, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v0, v15}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v16

    .line 14
    const/4 v0, 0x4

    .line 15
    aget-object v0, v16, v0

    .line 16
    .line 17
    check-cast v0, Landroid/widget/LinearLayout;

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    aget-object v4, v16, v1

    .line 21
    .line 22
    move-object v5, v4

    .line 23
    check-cast v5, Landroid/view/View;

    .line 24
    .line 25
    const/4 v4, 0x7

    .line 26
    aget-object v4, v16, v4

    .line 27
    .line 28
    move-object v6, v4

    .line 29
    check-cast v6, Lq8/nd;

    .line 30
    .line 31
    const/4 v4, 0x3

    .line 32
    aget-object v4, v16, v4

    .line 33
    .line 34
    move-object v10, v4

    .line 35
    check-cast v10, Landroid/widget/ImageView;

    .line 36
    .line 37
    const/4 v4, 0x0

    .line 38
    aget-object v4, v16, v4

    .line 39
    .line 40
    move-object v13, v4

    .line 41
    check-cast v13, Landroid/widget/FrameLayout;

    .line 42
    .line 43
    const/4 v11, 0x0

    .line 44
    const/4 v14, 0x0

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v7, 0x0

    .line 47
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    const/4 v12, 0x0

    .line 50
    move-object v1, v3

    .line 51
    move-object v3, v0

    .line 52
    move-object/from16 v0, p0

    .line 53
    .line 54
    invoke-direct/range {v0 .. v14}, Lq8/fd;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/LinearLayout;Lcom/apple/android/music/common/views/CustomTextView;Landroid/view/View;Lq8/nd;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/views/CustomCheckBox;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/TintableImageView;Lcom/apple/android/music/common/TrackActionButton;Landroid/widget/FrameLayout;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 55
    .line 56
    .line 57
    const-wide/16 v3, -0x1

    .line 58
    .line 59
    iput-wide v3, v0, Lq8/hd;->z0:J

    .line 60
    .line 61
    const-class v1, Lq8/w0;

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v0, Lq8/fd;->X:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    iget-object v1, v0, Lq8/fd;->Z:Landroid/view/View;

    .line 72
    .line 73
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v1, v0, Lq8/fd;->a0:Lq8/nd;

    .line 77
    .line 78
    if-eqz v1, :cond_0

    .line 79
    .line 80
    iput-object v0, v1, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 81
    .line 82
    :cond_0
    iget-object v1, v0, Lq8/fd;->e0:Landroid/widget/ImageView;

    .line 83
    .line 84
    invoke-virtual {v1, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    const/4 v1, 0x1

    .line 88
    aget-object v3, v16, v1

    .line 89
    .line 90
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 91
    .line 92
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    const/4 v3, 0x5

    .line 96
    aget-object v3, v16, v3

    .line 97
    .line 98
    check-cast v3, Lq8/xd;

    .line 99
    .line 100
    iput-object v3, v0, Lq8/hd;->v0:Lq8/xd;

    .line 101
    .line 102
    if-eqz v3, :cond_1

    .line 103
    .line 104
    iput-object v0, v3, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 105
    .line 106
    :cond_1
    const/4 v3, 0x6

    .line 107
    aget-object v3, v16, v3

    .line 108
    .line 109
    check-cast v3, Lq8/sd;

    .line 110
    .line 111
    iput-object v3, v0, Lq8/hd;->w0:Lq8/sd;

    .line 112
    .line 113
    if-eqz v3, :cond_2

    .line 114
    .line 115
    iput-object v0, v3, Landroidx/databinding/ViewDataBinding;->l:Landroidx/databinding/ViewDataBinding;

    .line 116
    .line 117
    :cond_2
    iget-object v3, v0, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 118
    .line 119
    invoke-virtual {v3, v15}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    const v3, 0x7f0a02dc

    .line 123
    .line 124
    .line 125
    invoke-virtual {v2, v3, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    new-instance v2, LU8/b;

    .line 129
    .line 130
    invoke-direct {v2, v0, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 131
    .line 132
    .line 133
    iput-object v2, v0, Lq8/hd;->x0:LU8/b;

    .line 134
    .line 135
    new-instance v1, LU8/c;

    .line 136
    .line 137
    const/4 v2, 0x2

    .line 138
    invoke-direct {v1, v0, v2}, LU8/c;-><init>(LU8/c$a;I)V

    .line 139
    .line 140
    .line 141
    iput-object v1, v0, Lq8/hd;->y0:LU8/c;

    .line 142
    .line 143
    invoke-virtual {v0}, Lq8/hd;->x()V

    .line 144
    .line 145
    .line 146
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
    check-cast p3, Lq8/nd;

    .line 8
    .line 9
    if-nez p2, :cond_2

    .line 10
    .line 11
    monitor-enter p0

    .line 12
    :try_start_0
    iget-wide p1, p0, Lq8/hd;->z0:J

    .line 13
    .line 14
    const-wide/16 v1, 0x2

    .line 15
    .line 16
    or-long/2addr p1, v1

    .line 17
    iput-wide p1, p0, Lq8/hd;->z0:J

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
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 25
    .line 26
    if-nez p2, :cond_2

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_1
    iget-wide p1, p0, Lq8/hd;->z0:J

    .line 30
    .line 31
    const-wide/16 v1, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v1

    .line 34
    iput-wide p1, p0, Lq8/hd;->z0:J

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
    iget-object p2, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v0, p0, Lq8/fd;->l0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/fd;->l0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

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
    const/16 v0, 0x2d

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, p1, :cond_0

    .line 5
    .line 6
    check-cast p2, Lq8/w0;

    .line 7
    .line 8
    invoke-virtual {p0, p2}, Lq8/hd;->q0(Lq8/w0;)V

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
    invoke-virtual {p0, p2}, Lq8/hd;->r0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0xce

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Boolean;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    invoke-virtual {p0, p1}, Lq8/hd;->u0(Z)V

    .line 33
    .line 34
    .line 35
    return v1

    .line 36
    :cond_2
    const/16 v0, 0x25

    .line 37
    .line 38
    if-ne v0, p1, :cond_3

    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    invoke-virtual {p0, p1}, Lq8/hd;->p0(I)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    const/16 v0, 0xdb

    .line 51
    .line 52
    if-ne v0, p1, :cond_4

    .line 53
    .line 54
    check-cast p2, Ljava/lang/Boolean;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    invoke-virtual {p0, p1}, Lq8/hd;->v0(Z)V

    .line 61
    .line 62
    .line 63
    return v1

    .line 64
    :cond_4
    const/16 v0, 0xfe

    .line 65
    .line 66
    if-ne v0, p1, :cond_5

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
    invoke-virtual {p0, p1}, Lq8/hd;->x0(Z)V

    .line 75
    .line 76
    .line 77
    return v1

    .line 78
    :cond_5
    const/16 v0, 0xd

    .line 79
    .line 80
    if-ne v0, p1, :cond_6

    .line 81
    .line 82
    check-cast p2, Ljava/lang/Boolean;

    .line 83
    .line 84
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    invoke-virtual {p0, p1}, Lq8/hd;->o0(Z)V

    .line 89
    .line 90
    .line 91
    return v1

    .line 92
    :cond_6
    const/16 v0, 0x150

    .line 93
    .line 94
    if-ne v0, p1, :cond_7

    .line 95
    .line 96
    check-cast p2, Ljava/lang/Integer;

    .line 97
    .line 98
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    invoke-virtual {p0, p1}, Lq8/hd;->setPosition(I)V

    .line 103
    .line 104
    .line 105
    return v1

    .line 106
    :cond_7
    const/16 v0, 0xe9

    .line 107
    .line 108
    if-ne v0, p1, :cond_8

    .line 109
    .line 110
    check-cast p2, Ljava/lang/Boolean;

    .line 111
    .line 112
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    invoke-virtual {p0, p1}, Lq8/hd;->w0(Z)V

    .line 117
    .line 118
    .line 119
    return v1

    .line 120
    :cond_8
    const/16 v0, 0xc4

    .line 121
    .line 122
    if-ne v0, p1, :cond_9

    .line 123
    .line 124
    check-cast p2, Ljava/lang/Float;

    .line 125
    .line 126
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    invoke-virtual {p0, p1}, Lq8/hd;->t0(F)V

    .line 131
    .line 132
    .line 133
    return v1

    .line 134
    :cond_9
    const/16 v0, 0x5f

    .line 135
    .line 136
    if-ne v0, p1, :cond_a

    .line 137
    .line 138
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 139
    .line 140
    invoke-virtual {p0, p2}, Lq8/hd;->s0(Lcom/apple/android/music/common/R0;)V

    .line 141
    .line 142
    .line 143
    return v1

    .line 144
    :cond_a
    const/16 v0, 0xaf

    .line 145
    .line 146
    if-ne v0, p1, :cond_b

    .line 147
    .line 148
    check-cast p2, Ljava/lang/Integer;

    .line 149
    .line 150
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    iput p1, p0, Lq8/fd;->t0:I

    .line 155
    .line 156
    monitor-enter p0

    .line 157
    :try_start_0
    iget-wide p1, p0, Lq8/hd;->z0:J

    .line 158
    .line 159
    const-wide/16 v2, 0x1000

    .line 160
    .line 161
    or-long/2addr p1, v2

    .line 162
    iput-wide p1, p0, Lq8/hd;->z0:J

    .line 163
    .line 164
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    invoke-virtual {p0, v0}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 169
    .line 170
    .line 171
    return v1

    .line 172
    :catchall_0
    move-exception p1

    .line 173
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 174
    throw p1

    .line 175
    :cond_b
    const/4 p0, 0x0

    .line 176
    return p0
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
    iget-wide v2, v1, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/hd;->z0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, v1, Lq8/fd;->p0:Lq8/w0;

    .line 12
    .line 13
    iget-object v6, v1, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget-boolean v7, v1, Lq8/fd;->u0:Z

    .line 16
    .line 17
    iget v8, v1, Lq8/fd;->r0:I

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/fd;->n0:Z

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/fd;->s0:Z

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/fd;->o0:Z

    .line 24
    .line 25
    iget v12, v1, Lq8/fd;->l0:I

    .line 26
    .line 27
    iget-boolean v13, v1, Lq8/fd;->m0:Z

    .line 28
    .line 29
    iget v14, v1, Lq8/fd;->q0:F

    .line 30
    .line 31
    iget-object v15, v1, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 32
    .line 33
    move-wide/from16 v16, v4

    .line 34
    .line 35
    iget v4, v1, Lq8/fd;->t0:I

    .line 36
    .line 37
    const-wide/16 v18, 0x2001

    .line 38
    .line 39
    and-long v20, v2, v18

    .line 40
    .line 41
    cmp-long v5, v20, v16

    .line 42
    .line 43
    const-wide/32 v20, 0x80000

    .line 44
    .line 45
    .line 46
    const/16 v22, 0x0

    .line 47
    .line 48
    if-eqz v5, :cond_2

    .line 49
    .line 50
    if-eqz v6, :cond_0

    .line 51
    .line 52
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 53
    .line 54
    .line 55
    move-result v23

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    move/from16 v23, v22

    .line 58
    .line 59
    :goto_0
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v23

    .line 63
    invoke-static/range {v23 .. v23}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 64
    .line 65
    .line 66
    move-result v23

    .line 67
    if-eqz v5, :cond_3

    .line 68
    .line 69
    if-eqz v23, :cond_1

    .line 70
    .line 71
    or-long v2, v2, v20

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const-wide/32 v24, 0x40000

    .line 75
    .line 76
    .line 77
    or-long v2, v2, v24

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    move/from16 v23, v22

    .line 81
    .line 82
    :cond_3
    :goto_1
    const-wide/16 v24, 0x2010

    .line 83
    .line 84
    and-long v26, v2, v24

    .line 85
    .line 86
    cmp-long v5, v26, v16

    .line 87
    .line 88
    const/16 v26, 0x1

    .line 89
    .line 90
    if-eqz v5, :cond_6

    .line 91
    .line 92
    if-nez v8, :cond_4

    .line 93
    .line 94
    move/from16 v27, v26

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_4
    move/from16 v27, v22

    .line 98
    .line 99
    :goto_2
    if-eqz v5, :cond_7

    .line 100
    .line 101
    if-eqz v27, :cond_5

    .line 102
    .line 103
    const-wide/32 v28, 0x8000

    .line 104
    .line 105
    .line 106
    :goto_3
    or-long v2, v2, v28

    .line 107
    .line 108
    goto :goto_4

    .line 109
    :cond_5
    const-wide/16 v28, 0x4000

    .line 110
    .line 111
    goto :goto_3

    .line 112
    :cond_6
    move/from16 v27, v22

    .line 113
    .line 114
    :cond_7
    :goto_4
    const-wide/16 v28, 0x3100

    .line 115
    .line 116
    and-long v30, v2, v28

    .line 117
    .line 118
    cmp-long v5, v30, v16

    .line 119
    .line 120
    const/16 v30, 0x8

    .line 121
    .line 122
    if-eqz v5, :cond_b

    .line 123
    .line 124
    if-ne v12, v4, :cond_8

    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_8
    move/from16 v26, v22

    .line 128
    .line 129
    :goto_5
    if-eqz v5, :cond_a

    .line 130
    .line 131
    if-eqz v26, :cond_9

    .line 132
    .line 133
    const-wide/32 v4, 0x20000

    .line 134
    .line 135
    .line 136
    :goto_6
    or-long/2addr v2, v4

    .line 137
    goto :goto_7

    .line 138
    :cond_9
    const-wide/32 v4, 0x10000

    .line 139
    .line 140
    .line 141
    goto :goto_6

    .line 142
    :cond_a
    :goto_7
    if-eqz v26, :cond_b

    .line 143
    .line 144
    move/from16 v4, v30

    .line 145
    .line 146
    goto :goto_8

    .line 147
    :cond_b
    move/from16 v4, v22

    .line 148
    .line 149
    :goto_8
    and-long v31, v2, v24

    .line 150
    .line 151
    cmp-long v5, v31, v16

    .line 152
    .line 153
    if-eqz v5, :cond_c

    .line 154
    .line 155
    if-eqz v27, :cond_d

    .line 156
    .line 157
    iget-object v5, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 158
    .line 159
    const v8, 0x106000d

    .line 160
    .line 161
    .line 162
    invoke-static {v5, v8}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    goto :goto_9

    .line 167
    :cond_c
    move/from16 v8, v22

    .line 168
    .line 169
    :cond_d
    :goto_9
    and-long v20, v2, v20

    .line 170
    .line 171
    cmp-long v5, v20, v16

    .line 172
    .line 173
    if-eqz v5, :cond_11

    .line 174
    .line 175
    invoke-static {v6}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 176
    .line 177
    .line 178
    move-result v20

    .line 179
    if-eqz v5, :cond_f

    .line 180
    .line 181
    if-eqz v20, :cond_e

    .line 182
    .line 183
    const-wide/32 v26, 0x200000

    .line 184
    .line 185
    .line 186
    :goto_a
    or-long v2, v2, v26

    .line 187
    .line 188
    goto :goto_b

    .line 189
    :cond_e
    const-wide/32 v26, 0x100000

    .line 190
    .line 191
    .line 192
    goto :goto_a

    .line 193
    :cond_f
    :goto_b
    if-eqz v20, :cond_10

    .line 194
    .line 195
    goto :goto_c

    .line 196
    :cond_10
    const/4 v5, 0x4

    .line 197
    goto :goto_d

    .line 198
    :cond_11
    :goto_c
    move/from16 v5, v22

    .line 199
    .line 200
    :goto_d
    and-long v18, v2, v18

    .line 201
    .line 202
    cmp-long v18, v18, v16

    .line 203
    .line 204
    if-eqz v18, :cond_13

    .line 205
    .line 206
    if-eqz v23, :cond_12

    .line 207
    .line 208
    move/from16 v22, v5

    .line 209
    .line 210
    goto :goto_e

    .line 211
    :cond_12
    move/from16 v22, v30

    .line 212
    .line 213
    :cond_13
    :goto_e
    move/from16 v5, v22

    .line 214
    .line 215
    and-long v19, v2, v28

    .line 216
    .line 217
    cmp-long v19, v19, v16

    .line 218
    .line 219
    if-eqz v19, :cond_14

    .line 220
    .line 221
    move-wide/from16 v19, v2

    .line 222
    .line 223
    iget-object v2, v1, Lq8/fd;->Z:Landroid/view/View;

    .line 224
    .line 225
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 226
    .line 227
    .line 228
    goto :goto_f

    .line 229
    :cond_14
    move-wide/from16 v19, v2

    .line 230
    .line 231
    :goto_f
    const-wide/16 v2, 0x2080

    .line 232
    .line 233
    and-long v2, v19, v2

    .line 234
    .line 235
    cmp-long v2, v2, v16

    .line 236
    .line 237
    if-eqz v2, :cond_15

    .line 238
    .line 239
    iget-object v2, v1, Lq8/fd;->a0:Lq8/nd;

    .line 240
    .line 241
    invoke-virtual {v2, v11}, Lq8/nd;->o0(Z)V

    .line 242
    .line 243
    .line 244
    iget-object v2, v1, Lq8/hd;->v0:Lq8/xd;

    .line 245
    .line 246
    invoke-virtual {v2, v11}, Lq8/xd;->o0(Z)V

    .line 247
    .line 248
    .line 249
    :cond_15
    const-wide/16 v2, 0x2040

    .line 250
    .line 251
    and-long v2, v19, v2

    .line 252
    .line 253
    cmp-long v2, v2, v16

    .line 254
    .line 255
    if-eqz v2, :cond_16

    .line 256
    .line 257
    iget-object v2, v1, Lq8/fd;->a0:Lq8/nd;

    .line 258
    .line 259
    invoke-virtual {v2, v10}, Lq8/nd;->v0(Z)V

    .line 260
    .line 261
    .line 262
    :cond_16
    const-wide/16 v2, 0x2004

    .line 263
    .line 264
    and-long v2, v19, v2

    .line 265
    .line 266
    cmp-long v2, v2, v16

    .line 267
    .line 268
    if-eqz v2, :cond_17

    .line 269
    .line 270
    iget-object v2, v1, Lq8/fd;->a0:Lq8/nd;

    .line 271
    .line 272
    invoke-virtual {v2, v0}, Lq8/nd;->p0(Lq8/w0;)V

    .line 273
    .line 274
    .line 275
    iget-object v2, v1, Lq8/hd;->v0:Lq8/xd;

    .line 276
    .line 277
    invoke-virtual {v2, v0}, Lq8/xd;->p0(Lq8/w0;)V

    .line 278
    .line 279
    .line 280
    :cond_17
    if-eqz v18, :cond_18

    .line 281
    .line 282
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 283
    .line 284
    invoke-virtual {v0, v6}, Lq8/nd;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 285
    .line 286
    .line 287
    iget-object v0, v1, Lq8/fd;->e0:Landroid/widget/ImageView;

    .line 288
    .line 289
    invoke-virtual {v0, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 293
    .line 294
    invoke-virtual {v0, v6}, Lq8/xd;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 295
    .line 296
    .line 297
    iget-object v0, v1, Lq8/hd;->w0:Lq8/sd;

    .line 298
    .line 299
    invoke-virtual {v0, v6}, Lq8/sd;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 300
    .line 301
    .line 302
    :cond_18
    const-wide/16 v2, 0x2800

    .line 303
    .line 304
    and-long v2, v19, v2

    .line 305
    .line 306
    cmp-long v0, v2, v16

    .line 307
    .line 308
    if-eqz v0, :cond_19

    .line 309
    .line 310
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 311
    .line 312
    invoke-virtual {v0, v15}, Lq8/nd;->r0(Lcom/apple/android/music/common/R0;)V

    .line 313
    .line 314
    .line 315
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 316
    .line 317
    invoke-virtual {v0, v15}, Lq8/xd;->r0(Lcom/apple/android/music/common/R0;)V

    .line 318
    .line 319
    .line 320
    :cond_19
    const-wide/16 v2, 0x2020

    .line 321
    .line 322
    and-long v2, v19, v2

    .line 323
    .line 324
    cmp-long v0, v2, v16

    .line 325
    .line 326
    if-eqz v0, :cond_1a

    .line 327
    .line 328
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 329
    .line 330
    invoke-virtual {v0, v9}, Lq8/nd;->t0(Z)V

    .line 331
    .line 332
    .line 333
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 334
    .line 335
    invoke-virtual {v0, v9}, Lq8/xd;->t0(Z)V

    .line 336
    .line 337
    .line 338
    :cond_1a
    const-wide/16 v2, 0x2200

    .line 339
    .line 340
    and-long v2, v19, v2

    .line 341
    .line 342
    cmp-long v0, v2, v16

    .line 343
    .line 344
    if-eqz v0, :cond_1b

    .line 345
    .line 346
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 347
    .line 348
    invoke-virtual {v0, v13}, Lq8/nd;->u0(Z)V

    .line 349
    .line 350
    .line 351
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 352
    .line 353
    invoke-virtual {v0, v13}, Lq8/xd;->u0(Z)V

    .line 354
    .line 355
    .line 356
    :cond_1b
    const-wide/16 v2, 0x2008

    .line 357
    .line 358
    and-long v2, v19, v2

    .line 359
    .line 360
    cmp-long v0, v2, v16

    .line 361
    .line 362
    if-eqz v0, :cond_1c

    .line 363
    .line 364
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 365
    .line 366
    invoke-virtual {v0, v7}, Lq8/nd;->s0(Z)V

    .line 367
    .line 368
    .line 369
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 370
    .line 371
    invoke-virtual {v0, v7}, Lq8/xd;->s0(Z)V

    .line 372
    .line 373
    .line 374
    :cond_1c
    const-wide/16 v2, 0x2100

    .line 375
    .line 376
    and-long v2, v19, v2

    .line 377
    .line 378
    cmp-long v0, v2, v16

    .line 379
    .line 380
    if-eqz v0, :cond_1d

    .line 381
    .line 382
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 383
    .line 384
    invoke-virtual {v0, v12}, Lq8/nd;->setPosition(I)V

    .line 385
    .line 386
    .line 387
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 388
    .line 389
    invoke-virtual {v0, v12}, Lq8/xd;->setPosition(I)V

    .line 390
    .line 391
    .line 392
    :cond_1d
    const-wide/16 v2, 0x2400

    .line 393
    .line 394
    and-long v2, v19, v2

    .line 395
    .line 396
    cmp-long v0, v2, v16

    .line 397
    .line 398
    if-eqz v0, :cond_1e

    .line 399
    .line 400
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 401
    .line 402
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 403
    .line 404
    .line 405
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 406
    .line 407
    invoke-static {v0, v14}, Lq8/G0;->z(Landroid/view/View;F)V

    .line 408
    .line 409
    .line 410
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 411
    .line 412
    invoke-static {v0, v14}, Lq8/G0;->y(Landroid/view/View;F)V

    .line 413
    .line 414
    .line 415
    :cond_1e
    const-wide/16 v2, 0x2000

    .line 416
    .line 417
    and-long v2, v19, v2

    .line 418
    .line 419
    cmp-long v0, v2, v16

    .line 420
    .line 421
    if-eqz v0, :cond_1f

    .line 422
    .line 423
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 424
    .line 425
    iget-object v2, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 426
    .line 427
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 428
    .line 429
    .line 430
    move-result-object v2

    .line 431
    iget-object v3, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 432
    .line 433
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 434
    .line 435
    .line 436
    move-result-object v3

    .line 437
    const v4, 0x7f070194

    .line 438
    .line 439
    .line 440
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimension(I)F

    .line 441
    .line 442
    .line 443
    move-result v3

    .line 444
    invoke-static {v3, v2}, Lq8/G0;->c(FLandroid/content/Context;)F

    .line 445
    .line 446
    .line 447
    move-result v2

    .line 448
    invoke-static {v0, v2}, LI2/f;->e(Landroid/view/View;F)V

    .line 449
    .line 450
    .line 451
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 452
    .line 453
    iget-object v2, v1, Lq8/hd;->x0:LU8/b;

    .line 454
    .line 455
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 456
    .line 457
    .line 458
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 459
    .line 460
    iget-object v2, v1, Lq8/hd;->y0:LU8/c;

    .line 461
    .line 462
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 463
    .line 464
    .line 465
    iget-object v0, v1, Lq8/fd;->p0:Lq8/w0;

    .line 466
    .line 467
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 468
    .line 469
    .line 470
    move-result-object v2

    .line 471
    iget-object v3, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 472
    .line 473
    const/4 v4, 0x0

    .line 474
    const/4 v5, 0x0

    .line 475
    const/4 v6, 0x0

    .line 476
    const/4 v7, 0x0

    .line 477
    invoke-interface/range {v2 .. v7}, Lq8/w0;->u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V

    .line 478
    .line 479
    .line 480
    :cond_1f
    and-long v2, v19, v24

    .line 481
    .line 482
    cmp-long v0, v2, v16

    .line 483
    .line 484
    if-eqz v0, :cond_20

    .line 485
    .line 486
    iget-object v0, v1, Lq8/fd;->h0:Landroid/widget/FrameLayout;

    .line 487
    .line 488
    new-instance v2, Landroid/graphics/drawable/ColorDrawable;

    .line 489
    .line 490
    invoke-direct {v2, v8}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v0, v2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 494
    .line 495
    .line 496
    :cond_20
    iget-object v0, v1, Lq8/hd;->v0:Lq8/xd;

    .line 497
    .line 498
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 499
    .line 500
    .line 501
    iget-object v0, v1, Lq8/hd;->w0:Lq8/sd;

    .line 502
    .line 503
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 504
    .line 505
    .line 506
    iget-object v0, v1, Lq8/fd;->a0:Lq8/nd;

    .line 507
    .line 508
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->m()V

    .line 509
    .line 510
    .line 511
    return-void

    .line 512
    :catchall_0
    move-exception v0

    .line 513
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 514
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->o0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xd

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

.method public final p0(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/fd;->r0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x25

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

.method public final q0(Lq8/w0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/fd;->p0:Lq8/w0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x2d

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

.method public final r0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/fd;->j0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/hd;->z0:J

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

.method public final s0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/fd;->k0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x800

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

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
    iput p1, p0, Lq8/fd;->l0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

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

.method public final t0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/fd;->q0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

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

.method public final u0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->u0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xce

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
    iget-wide v0, p0, Lq8/hd;->z0:J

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
    iget-object v0, p0, Lq8/hd;->v0:Lq8/xd;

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
    iget-object v0, p0, Lq8/hd;->w0:Lq8/sd;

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
    iget-object p0, p0, Lq8/fd;->a0:Lq8/nd;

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

.method public final v0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->n0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xdb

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

.method public final w0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->m0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe9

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

.method public final x()V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    const-wide/16 v0, 0x2000

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    iget-object v0, p0, Lq8/hd;->v0:Lq8/xd;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lq8/hd;->w0:Lq8/sd;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lq8/fd;->a0:Lq8/nd;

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

.method public final x0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/fd;->s0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/hd;->z0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/hd;->z0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xfe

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

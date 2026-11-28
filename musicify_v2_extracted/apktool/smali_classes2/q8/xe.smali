.class public final Lq8/xe;
.super Lq8/we;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final r0:Landroid/util/SparseIntArray;


# instance fields
.field public final k0:Landroid/widget/LinearLayout;

.field public final l0:Landroid/widget/RelativeLayout;

.field public final m0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final n0:LU8/c;

.field public final o0:LU8/b;

.field public final p0:LU8/b;

.field public q0:J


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
    sput-object v0, Lq8/xe;->r0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a030c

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
    const v1, 0x7f0a0adc

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xb

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/xe;->r0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0xc

    .line 6
    .line 7
    const/4 v11, 0x0

    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-static {v3, v2, v1, v11, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    const/16 v0, 0xa

    .line 15
    .line 16
    aget-object v0, v12, v0

    .line 17
    .line 18
    check-cast v0, Landroid/view/View;

    .line 19
    .line 20
    const/4 v13, 0x3

    .line 21
    aget-object v1, v12, v13

    .line 22
    .line 23
    move-object v4, v1

    .line 24
    check-cast v4, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 25
    .line 26
    const/4 v14, 0x1

    .line 27
    aget-object v1, v12, v14

    .line 28
    .line 29
    move-object v5, v1

    .line 30
    check-cast v5, Landroid/widget/ImageView;

    .line 31
    .line 32
    const/4 v15, 0x2

    .line 33
    aget-object v1, v12, v15

    .line 34
    .line 35
    move-object v6, v1

    .line 36
    check-cast v6, Lcom/apple/android/music/common/CustomImageView;

    .line 37
    .line 38
    const/16 v1, 0x8

    .line 39
    .line 40
    aget-object v1, v12, v1

    .line 41
    .line 42
    move-object v7, v1

    .line 43
    check-cast v7, Lcom/apple/android/music/common/TrackActionButton;

    .line 44
    .line 45
    const/16 v1, 0x9

    .line 46
    .line 47
    aget-object v1, v12, v1

    .line 48
    .line 49
    move-object v8, v1

    .line 50
    check-cast v8, Landroid/widget/ImageView;

    .line 51
    .line 52
    const/4 v1, 0x5

    .line 53
    aget-object v1, v12, v1

    .line 54
    .line 55
    move-object v9, v1

    .line 56
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 57
    .line 58
    const/4 v1, 0x7

    .line 59
    aget-object v1, v12, v1

    .line 60
    .line 61
    move-object v10, v1

    .line 62
    check-cast v10, Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    const/16 v1, 0xb

    .line 65
    .line 66
    aget-object v1, v12, v1

    .line 67
    .line 68
    check-cast v1, Landroid/widget/LinearLayout;

    .line 69
    .line 70
    move-object v1, v3

    .line 71
    move-object v3, v0

    .line 72
    move-object/from16 v0, p0

    .line 73
    .line 74
    invoke-direct/range {v0 .. v10}, Lq8/we;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/ContentArtDancingBarView;Landroid/widget/ImageView;Lcom/apple/android/music/common/CustomImageView;Lcom/apple/android/music/common/TrackActionButton;Landroid/widget/ImageView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 75
    .line 76
    .line 77
    const-wide/16 v3, -0x1

    .line 78
    .line 79
    iput-wide v3, v0, Lq8/xe;->q0:J

    .line 80
    .line 81
    const-class v1, Lq8/w0;

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lq8/we;->Y:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 87
    .line 88
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v1, v0, Lq8/we;->Z:Landroid/widget/ImageView;

    .line 92
    .line 93
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iget-object v1, v0, Lq8/we;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 97
    .line 98
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v1, v0, Lq8/we;->b0:Lcom/apple/android/music/common/TrackActionButton;

    .line 102
    .line 103
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    const/4 v1, 0x0

    .line 107
    aget-object v1, v12, v1

    .line 108
    .line 109
    check-cast v1, Landroid/widget/LinearLayout;

    .line 110
    .line 111
    iput-object v1, v0, Lq8/xe;->k0:Landroid/widget/LinearLayout;

    .line 112
    .line 113
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    const/4 v1, 0x4

    .line 117
    aget-object v1, v12, v1

    .line 118
    .line 119
    check-cast v1, Landroid/widget/RelativeLayout;

    .line 120
    .line 121
    iput-object v1, v0, Lq8/xe;->l0:Landroid/widget/RelativeLayout;

    .line 122
    .line 123
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    const/4 v1, 0x6

    .line 127
    aget-object v1, v12, v1

    .line 128
    .line 129
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 130
    .line 131
    iput-object v1, v0, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 132
    .line 133
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object v1, v0, Lq8/we;->c0:Landroid/widget/ImageView;

    .line 137
    .line 138
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 139
    .line 140
    .line 141
    iget-object v1, v0, Lq8/we;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 142
    .line 143
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    iget-object v1, v0, Lq8/we;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 147
    .line 148
    invoke-virtual {v1, v11}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    const v1, 0x7f0a02dc

    .line 152
    .line 153
    .line 154
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    new-instance v1, LU8/c;

    .line 158
    .line 159
    invoke-direct {v1, v0, v15}, LU8/c;-><init>(LU8/c$a;I)V

    .line 160
    .line 161
    .line 162
    iput-object v1, v0, Lq8/xe;->n0:LU8/c;

    .line 163
    .line 164
    new-instance v1, LU8/b;

    .line 165
    .line 166
    invoke-direct {v1, v0, v14}, LU8/b;-><init>(LU8/b$a;I)V

    .line 167
    .line 168
    .line 169
    iput-object v1, v0, Lq8/xe;->o0:LU8/b;

    .line 170
    .line 171
    new-instance v1, LU8/b;

    .line 172
    .line 173
    invoke-direct {v1, v0, v13}, LU8/b;-><init>(LU8/b$a;I)V

    .line 174
    .line 175
    .line 176
    iput-object v1, v0, Lq8/xe;->p0:LU8/b;

    .line 177
    .line 178
    invoke-virtual {v0}, Lq8/xe;->x()V

    .line 179
    .line 180
    .line 181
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
    iget-wide p2, p0, Lq8/xe;->q0:J

    .line 11
    .line 12
    const-wide/16 v0, 0x1

    .line 13
    .line 14
    or-long/2addr p2, v0

    .line 15
    iput-wide p2, p0, Lq8/xe;->q0:J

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
    iget-wide p2, p0, Lq8/xe;->q0:J

    .line 28
    .line 29
    const-wide/16 v0, 0x20

    .line 30
    .line 31
    or-long/2addr p2, v0

    .line 32
    iput-wide p2, p0, Lq8/xe;->q0:J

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
    iget-wide p2, p0, Lq8/xe;->q0:J

    .line 45
    .line 46
    const-wide/16 v0, 0x40

    .line 47
    .line 48
    or-long/2addr p2, v0

    .line 49
    iput-wide p2, p0, Lq8/xe;->q0:J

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
    iget-wide p2, p0, Lq8/xe;->q0:J

    .line 62
    .line 63
    const-wide/16 v0, 0x80

    .line 64
    .line 65
    or-long/2addr p2, v0

    .line 66
    iput-wide p2, p0, Lq8/xe;->q0:J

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
    iget-object p2, p0, Lq8/we;->g0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget v0, p0, Lq8/we;->h0:I

    .line 11
    .line 12
    iget-object p0, p0, Lq8/we;->f0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object p2, p0, Lq8/we;->g0:Lcom/apple/android/music/common/R0;

    .line 21
    .line 22
    iget v0, p0, Lq8/we;->h0:I

    .line 23
    .line 24
    iget-object p0, p0, Lq8/we;->f0:Lcom/apple/android/music/model/CollectionItemView;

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
    iget-object v0, p0, Lq8/we;->g0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/we;->h0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/we;->f0:Lcom/apple/android/music/model/CollectionItemView;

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
    iput-boolean p1, p0, Lq8/we;->i0:Z

    .line 13
    .line 14
    monitor-enter p0

    .line 15
    :try_start_0
    iget-wide p1, p0, Lq8/xe;->q0:J

    .line 16
    .line 17
    const-wide/16 v2, 0x2

    .line 18
    .line 19
    or-long/2addr p1, v2

    .line 20
    iput-wide p1, p0, Lq8/xe;->q0:J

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
    iput p1, p0, Lq8/we;->h0:I

    .line 44
    .line 45
    monitor-enter p0

    .line 46
    :try_start_2
    iget-wide p1, p0, Lq8/xe;->q0:J

    .line 47
    .line 48
    const-wide/16 v2, 0x4

    .line 49
    .line 50
    or-long/2addr p1, v2

    .line 51
    iput-wide p1, p0, Lq8/xe;->q0:J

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
    const/16 v1, 0xf0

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
    iput-boolean p1, p0, Lq8/we;->j0:Z

    .line 75
    .line 76
    monitor-enter p0

    .line 77
    :try_start_4
    iget-wide p1, p0, Lq8/xe;->q0:J

    .line 78
    .line 79
    const-wide/16 v2, 0x8

    .line 80
    .line 81
    or-long/2addr p1, v2

    .line 82
    iput-wide p1, p0, Lq8/xe;->q0:J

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
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 101
    .line 102
    invoke-virtual {p0, v1, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 103
    .line 104
    .line 105
    iput-object p2, p0, Lq8/we;->f0:Lcom/apple/android/music/model/CollectionItemView;

    .line 106
    .line 107
    monitor-enter p0

    .line 108
    :try_start_6
    iget-wide p1, p0, Lq8/xe;->q0:J

    .line 109
    .line 110
    const-wide/16 v3, 0x1

    .line 111
    .line 112
    or-long/2addr p1, v3

    .line 113
    iput-wide p1, p0, Lq8/xe;->q0:J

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
    iput-object p2, p0, Lq8/we;->g0:Lcom/apple/android/music/common/R0;

    .line 133
    .line 134
    monitor-enter p0

    .line 135
    :try_start_8
    iget-wide p1, p0, Lq8/xe;->q0:J

    .line 136
    .line 137
    const-wide/16 v3, 0x10

    .line 138
    .line 139
    or-long/2addr p1, v3

    .line 140
    iput-wide p1, p0, Lq8/xe;->q0:J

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
    .locals 41

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/xe;->q0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/xe;->q0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v10, v1, Lq8/we;->i0:Z

    .line 12
    .line 13
    iget-boolean v0, v1, Lq8/we;->j0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/we;->f0:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    iget-object v9, v1, Lq8/we;->g0:Lcom/apple/android/music/common/R0;

    .line 18
    .line 19
    const-wide/16 v17, 0x100

    .line 20
    .line 21
    and-long v11, v2, v17

    .line 22
    .line 23
    cmp-long v6, v11, v4

    .line 24
    .line 25
    if-eqz v6, :cond_1

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    iget-object v6, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 30
    .line 31
    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-static {v6}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 36
    .line 37
    .line 38
    move-result v6

    .line 39
    if-eqz v6, :cond_0

    .line 40
    .line 41
    const-wide/16 v11, 0x1000

    .line 42
    .line 43
    :goto_0
    or-long/2addr v2, v11

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    const-wide/16 v11, 0x800

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    :goto_1
    const-wide/16 v11, 0x108

    .line 49
    .line 50
    and-long v13, v2, v11

    .line 51
    .line 52
    cmp-long v6, v13, v4

    .line 53
    .line 54
    const/4 v8, 0x0

    .line 55
    if-eqz v6, :cond_5

    .line 56
    .line 57
    if-eqz v6, :cond_3

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    const-wide/16 v13, 0x4000

    .line 62
    .line 63
    :goto_2
    or-long/2addr v2, v13

    .line 64
    goto :goto_3

    .line 65
    :cond_2
    const-wide/16 v13, 0x2000

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    :goto_3
    if-eqz v0, :cond_4

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_4
    const/16 v6, 0x8

    .line 72
    .line 73
    goto :goto_5

    .line 74
    :cond_5
    :goto_4
    move v6, v8

    .line 75
    :goto_5
    const-wide/16 v13, 0x1f3

    .line 76
    .line 77
    and-long/2addr v13, v2

    .line 78
    cmp-long v13, v13, v4

    .line 79
    .line 80
    const-wide/16 v14, 0x121

    .line 81
    .line 82
    const-wide/16 v19, 0x1c1

    .line 83
    .line 84
    const-wide/16 v21, 0x101

    .line 85
    .line 86
    const/16 v16, 0x0

    .line 87
    .line 88
    if-eqz v13, :cond_e

    .line 89
    .line 90
    and-long v23, v2, v21

    .line 91
    .line 92
    cmp-long v13, v23, v4

    .line 93
    .line 94
    if-eqz v13, :cond_b

    .line 95
    .line 96
    invoke-static {v7}, Lq8/I8;->I(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 97
    .line 98
    .line 99
    move-result v23

    .line 100
    if-eqz v7, :cond_6

    .line 101
    .line 102
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 103
    .line 104
    .line 105
    move-result v24

    .line 106
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getPositionInPlaylist()I

    .line 107
    .line 108
    .line 109
    move-result v25

    .line 110
    move-wide/from16 v39, v4

    .line 111
    .line 112
    move/from16 v4, v24

    .line 113
    .line 114
    move/from16 v5, v25

    .line 115
    .line 116
    move-wide/from16 v24, v39

    .line 117
    .line 118
    :goto_6
    move-wide/from16 v26, v11

    .line 119
    .line 120
    goto :goto_7

    .line 121
    :cond_6
    move-wide/from16 v24, v4

    .line 122
    .line 123
    move v4, v8

    .line 124
    move v5, v4

    .line 125
    goto :goto_6

    .line 126
    :goto_7
    const/4 v11, 0x2

    .line 127
    if-ne v4, v11, :cond_7

    .line 128
    .line 129
    const/4 v4, 0x1

    .line 130
    goto :goto_8

    .line 131
    :cond_7
    move v4, v8

    .line 132
    :goto_8
    if-eqz v13, :cond_9

    .line 133
    .line 134
    if-eqz v4, :cond_8

    .line 135
    .line 136
    const-wide/16 v11, 0x400

    .line 137
    .line 138
    :goto_9
    or-long/2addr v2, v11

    .line 139
    goto :goto_a

    .line 140
    :cond_8
    const-wide/16 v11, 0x200

    .line 141
    .line 142
    goto :goto_9

    .line 143
    :cond_9
    :goto_a
    if-eqz v4, :cond_a

    .line 144
    .line 145
    move v4, v8

    .line 146
    goto :goto_b

    .line 147
    :cond_a
    const/4 v4, 0x4

    .line 148
    goto :goto_b

    .line 149
    :cond_b
    move-wide/from16 v24, v4

    .line 150
    .line 151
    move-wide/from16 v26, v11

    .line 152
    .line 153
    move v4, v8

    .line 154
    move v5, v4

    .line 155
    move/from16 v23, v5

    .line 156
    .line 157
    :goto_b
    and-long v11, v2, v19

    .line 158
    .line 159
    cmp-long v11, v11, v24

    .line 160
    .line 161
    if-eqz v11, :cond_c

    .line 162
    .line 163
    if-eqz v7, :cond_c

    .line 164
    .line 165
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 166
    .line 167
    .line 168
    move-result v11

    .line 169
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v12

    .line 173
    goto :goto_c

    .line 174
    :cond_c
    move v11, v8

    .line 175
    move-object/from16 v12, v16

    .line 176
    .line 177
    :goto_c
    and-long v28, v2, v14

    .line 178
    .line 179
    cmp-long v13, v28, v24

    .line 180
    .line 181
    if-eqz v13, :cond_d

    .line 182
    .line 183
    if-eqz v7, :cond_d

    .line 184
    .line 185
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v16

    .line 189
    :cond_d
    move-object/from16 v30, v16

    .line 190
    .line 191
    move-object/from16 v16, v12

    .line 192
    .line 193
    move/from16 v12, v23

    .line 194
    .line 195
    goto :goto_d

    .line 196
    :cond_e
    move-wide/from16 v24, v4

    .line 197
    .line 198
    move-wide/from16 v26, v11

    .line 199
    .line 200
    move v4, v8

    .line 201
    move v5, v4

    .line 202
    move v11, v5

    .line 203
    move v12, v11

    .line 204
    move-object/from16 v30, v16

    .line 205
    .line 206
    :goto_d
    and-long v26, v2, v26

    .line 207
    .line 208
    cmp-long v13, v26, v24

    .line 209
    .line 210
    if-eqz v13, :cond_f

    .line 211
    .line 212
    iget-object v13, v1, Lq8/we;->Y:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 213
    .line 214
    invoke-virtual {v13, v6}, Landroid/view/View;->setVisibility(I)V

    .line 215
    .line 216
    .line 217
    iget-object v6, v1, Lq8/we;->Y:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 218
    .line 219
    invoke-virtual {v6, v0}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 220
    .line 221
    .line 222
    :cond_f
    and-long v21, v2, v21

    .line 223
    .line 224
    cmp-long v0, v21, v24

    .line 225
    .line 226
    if-eqz v0, :cond_10

    .line 227
    .line 228
    iget-object v0, v1, Lq8/we;->Z:Landroid/widget/ImageView;

    .line 229
    .line 230
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 231
    .line 232
    .line 233
    iget-object v0, v1, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 234
    .line 235
    invoke-virtual {v0, v12}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 236
    .line 237
    .line 238
    iget-object v0, v1, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 239
    .line 240
    invoke-static {v0, v7}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 241
    .line 242
    .line 243
    iget-object v0, v1, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 244
    .line 245
    invoke-static {v0, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 246
    .line 247
    .line 248
    iget-object v0, v1, Lq8/we;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 249
    .line 250
    invoke-static {v0, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 251
    .line 252
    .line 253
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 254
    .line 255
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    iget-object v4, v1, Lq8/we;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 260
    .line 261
    invoke-interface {v0, v4, v5}, Lq8/w0;->j(Lcom/apple/android/music/common/views/CustomTextView;I)V

    .line 262
    .line 263
    .line 264
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 265
    .line 266
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    iget-object v4, v1, Lq8/we;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 271
    .line 272
    invoke-virtual {v0, v4, v7}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 273
    .line 274
    .line 275
    iget-object v0, v1, Lq8/we;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 276
    .line 277
    invoke-static {v0, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 278
    .line 279
    .line 280
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 281
    .line 282
    invoke-interface {v0}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 283
    .line 284
    .line 285
    move-result-object v0

    .line 286
    iget-object v4, v1, Lq8/we;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 287
    .line 288
    invoke-interface {v0, v4, v7, v8}, Lq8/w0;->d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 289
    .line 290
    .line 291
    :cond_10
    and-long v4, v2, v14

    .line 292
    .line 293
    cmp-long v0, v4, v24

    .line 294
    .line 295
    if-eqz v0, :cond_11

    .line 296
    .line 297
    iget-object v0, v1, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 298
    .line 299
    move-object/from16 v28, v0

    .line 300
    .line 301
    check-cast v28, Lq8/w0;

    .line 302
    .line 303
    iget-object v0, v1, Lq8/we;->a0:Lcom/apple/android/music/common/CustomImageView;

    .line 304
    .line 305
    const/16 v35, 0x0

    .line 306
    .line 307
    const/16 v36, 0x0

    .line 308
    .line 309
    const/16 v31, 0x0

    .line 310
    .line 311
    const/16 v32, 0x0

    .line 312
    .line 313
    const/16 v33, 0x0

    .line 314
    .line 315
    const/16 v34, 0x0

    .line 316
    .line 317
    const/16 v37, 0x0

    .line 318
    .line 319
    const/16 v38, 0x0

    .line 320
    .line 321
    move-object/from16 v29, v0

    .line 322
    .line 323
    invoke-static/range {v28 .. v38}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 324
    .line 325
    .line 326
    :cond_11
    const-wide/16 v4, 0x113

    .line 327
    .line 328
    and-long/2addr v4, v2

    .line 329
    cmp-long v0, v4, v24

    .line 330
    .line 331
    if-eqz v0, :cond_12

    .line 332
    .line 333
    iget-object v6, v1, Lq8/we;->b0:Lcom/apple/android/music/common/TrackActionButton;

    .line 334
    .line 335
    const/4 v13, 0x0

    .line 336
    const/4 v14, 0x0

    .line 337
    move v0, v8

    .line 338
    const/4 v8, 0x0

    .line 339
    move v4, v11

    .line 340
    const/4 v11, 0x0

    .line 341
    const/4 v12, 0x0

    .line 342
    const/4 v15, 0x0

    .line 343
    move-object/from16 v5, v16

    .line 344
    .line 345
    const/16 v16, 0x0

    .line 346
    .line 347
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 348
    .line 349
    .line 350
    goto :goto_e

    .line 351
    :cond_12
    move v0, v8

    .line 352
    move v4, v11

    .line 353
    move-object/from16 v5, v16

    .line 354
    .line 355
    :goto_e
    and-long v6, v2, v17

    .line 356
    .line 357
    cmp-long v6, v6, v24

    .line 358
    .line 359
    if-eqz v6, :cond_14

    .line 360
    .line 361
    iget-object v6, v1, Lq8/xe;->k0:Landroid/widget/LinearLayout;

    .line 362
    .line 363
    iget-object v7, v1, Lq8/xe;->o0:LU8/b;

    .line 364
    .line 365
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 366
    .line 367
    .line 368
    iget-object v6, v1, Lq8/xe;->k0:Landroid/widget/LinearLayout;

    .line 369
    .line 370
    iget-object v7, v1, Lq8/xe;->n0:LU8/c;

    .line 371
    .line 372
    invoke-virtual {v6, v7}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 373
    .line 374
    .line 375
    iget-object v6, v1, Lq8/xe;->l0:Landroid/widget/RelativeLayout;

    .line 376
    .line 377
    iget-object v7, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 378
    .line 379
    invoke-virtual {v7}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    invoke-static {v7}, Lcom/apple/android/music/utils/f1;->j(Landroid/content/Context;)Z

    .line 384
    .line 385
    .line 386
    move-result v7

    .line 387
    if-eqz v7, :cond_13

    .line 388
    .line 389
    move v8, v0

    .line 390
    goto :goto_f

    .line 391
    :cond_13
    iget-object v0, v1, Lq8/xe;->l0:Landroid/widget/RelativeLayout;

    .line 392
    .line 393
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    const v7, 0x7f070600

    .line 398
    .line 399
    .line 400
    invoke-virtual {v0, v7}, Landroid/content/res/Resources;->getDimension(I)F

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    float-to-int v8, v0

    .line 405
    :goto_f
    int-to-float v0, v8

    .line 406
    invoke-static {v6, v0}, LI2/f;->d(Landroid/view/View;F)V

    .line 407
    .line 408
    .line 409
    iget-object v0, v1, Lq8/we;->c0:Landroid/widget/ImageView;

    .line 410
    .line 411
    iget-object v6, v1, Lq8/xe;->p0:LU8/b;

    .line 412
    .line 413
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 414
    .line 415
    .line 416
    :cond_14
    const-wide/16 v6, 0x141

    .line 417
    .line 418
    and-long/2addr v6, v2

    .line 419
    cmp-long v0, v6, v24

    .line 420
    .line 421
    if-eqz v0, :cond_15

    .line 422
    .line 423
    iget-object v0, v1, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 424
    .line 425
    invoke-static {v0, v5}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 426
    .line 427
    .line 428
    :cond_15
    and-long v2, v2, v19

    .line 429
    .line 430
    cmp-long v0, v2, v24

    .line 431
    .line 432
    if-eqz v0, :cond_16

    .line 433
    .line 434
    iget-object v0, v1, Lq8/xe;->m0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 435
    .line 436
    invoke-static {v0, v4, v5}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 437
    .line 438
    .line 439
    :cond_16
    return-void

    .line 440
    :catchall_0
    move-exception v0

    .line 441
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 442
    throw v0
.end method

.method public final v()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-wide v0, p0, Lq8/xe;->q0:J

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
    iput-wide v0, p0, Lq8/xe;->q0:J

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

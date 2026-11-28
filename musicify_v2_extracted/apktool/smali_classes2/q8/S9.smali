.class public final Lq8/S9;
.super Lq8/R9;
.source "MusicApp"

# interfaces
.implements LU8/c$a;
.implements LU8/b$a;


# static fields
.field public static final u0:Landroid/util/SparseIntArray;


# instance fields
.field public final i0:Landroid/widget/RelativeLayout;

.field public final j0:Lcom/apple/android/music/common/CustomImageView;

.field public final k0:Lcom/apple/android/music/common/views/Monogram;

.field public final l0:Landroid/widget/ImageView;

.field public final m0:Landroid/widget/ImageView;

.field public final n0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final o0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final p0:Lcom/apple/android/music/common/views/CustomTextView;

.field public final q0:LU8/c;

.field public final r0:LU8/b;

.field public final s0:LU8/b;

.field public t0:J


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
    sput-object v0, Lq8/S9;->u0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a0703

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xb

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a070b

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xc

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 10

    .line 1
    sget-object v0, Lq8/S9;->u0:Landroid/util/SparseIntArray;

    .line 2
    .line 3
    const/16 v1, 0xd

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
    const/4 v1, 0x1

    .line 11
    aget-object v3, v0, v1

    .line 12
    .line 13
    move-object v7, v3

    .line 14
    check-cast v7, Landroid/widget/ImageView;

    .line 15
    .line 16
    const/16 v3, 0xb

    .line 17
    .line 18
    aget-object v3, v0, v3

    .line 19
    .line 20
    check-cast v3, Landroid/widget/FrameLayout;

    .line 21
    .line 22
    const/16 v3, 0xc

    .line 23
    .line 24
    aget-object v3, v0, v3

    .line 25
    .line 26
    check-cast v3, Landroid/widget/LinearLayout;

    .line 27
    .line 28
    const/16 v3, 0xa

    .line 29
    .line 30
    aget-object v3, v0, v3

    .line 31
    .line 32
    move-object v8, v3

    .line 33
    check-cast v8, Lcom/apple/android/music/common/TrackActionButton;

    .line 34
    .line 35
    const/4 v3, 0x6

    .line 36
    aget-object v3, v0, v3

    .line 37
    .line 38
    move-object v9, v3

    .line 39
    check-cast v9, Lcom/apple/android/music/common/views/CustomTextView;

    .line 40
    .line 41
    move-object v4, p0

    .line 42
    move-object v5, p1

    .line 43
    move-object v6, p2

    .line 44
    invoke-direct/range {v4 .. v9}, Lq8/R9;-><init>(Landroidx/databinding/f;Landroid/view/View;Landroid/widget/ImageView;Lcom/apple/android/music/common/TrackActionButton;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 45
    .line 46
    .line 47
    const-wide/16 p0, -0x1

    .line 48
    .line 49
    iput-wide p0, v4, Lq8/S9;->t0:J

    .line 50
    .line 51
    const-class p0, Lq8/w0;

    .line 52
    .line 53
    invoke-virtual {v4, p0}, Landroidx/databinding/ViewDataBinding;->k(Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, v4, Lq8/R9;->X:Landroid/widget/ImageView;

    .line 57
    .line 58
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    const/4 p0, 0x0

    .line 62
    aget-object p0, v0, p0

    .line 63
    .line 64
    check-cast p0, Landroid/widget/RelativeLayout;

    .line 65
    .line 66
    iput-object p0, v4, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 67
    .line 68
    invoke-virtual {p0, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    const/4 p0, 0x2

    .line 72
    aget-object p1, v0, p0

    .line 73
    .line 74
    check-cast p1, Lcom/apple/android/music/common/CustomImageView;

    .line 75
    .line 76
    iput-object p1, v4, Lq8/S9;->j0:Lcom/apple/android/music/common/CustomImageView;

    .line 77
    .line 78
    invoke-virtual {p1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const/4 p1, 0x3

    .line 82
    aget-object p2, v0, p1

    .line 83
    .line 84
    check-cast p2, Lcom/apple/android/music/common/views/Monogram;

    .line 85
    .line 86
    iput-object p2, v4, Lq8/S9;->k0:Lcom/apple/android/music/common/views/Monogram;

    .line 87
    .line 88
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    const/4 p2, 0x4

    .line 92
    aget-object p2, v0, p2

    .line 93
    .line 94
    check-cast p2, Landroid/widget/ImageView;

    .line 95
    .line 96
    iput-object p2, v4, Lq8/S9;->l0:Landroid/widget/ImageView;

    .line 97
    .line 98
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    const/4 p2, 0x5

    .line 102
    aget-object p2, v0, p2

    .line 103
    .line 104
    check-cast p2, Landroid/widget/ImageView;

    .line 105
    .line 106
    iput-object p2, v4, Lq8/S9;->m0:Landroid/widget/ImageView;

    .line 107
    .line 108
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    const/4 p2, 0x7

    .line 112
    aget-object p2, v0, p2

    .line 113
    .line 114
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 115
    .line 116
    iput-object p2, v4, Lq8/S9;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 117
    .line 118
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    const/16 p2, 0x8

    .line 122
    .line 123
    aget-object p2, v0, p2

    .line 124
    .line 125
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 126
    .line 127
    iput-object p2, v4, Lq8/S9;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 128
    .line 129
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    const/16 p2, 0x9

    .line 133
    .line 134
    aget-object p2, v0, p2

    .line 135
    .line 136
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 137
    .line 138
    iput-object p2, v4, Lq8/S9;->p0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 139
    .line 140
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object p2, v4, Lq8/R9;->Y:Lcom/apple/android/music/common/TrackActionButton;

    .line 144
    .line 145
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 146
    .line 147
    .line 148
    iget-object p2, v4, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 149
    .line 150
    invoke-virtual {p2, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    const p2, 0x7f0a02dc

    .line 154
    .line 155
    .line 156
    invoke-virtual {v6, p2, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    new-instance p2, LU8/c;

    .line 160
    .line 161
    invoke-direct {p2, v4, p0}, LU8/c;-><init>(LU8/c$a;I)V

    .line 162
    .line 163
    .line 164
    iput-object p2, v4, Lq8/S9;->q0:LU8/c;

    .line 165
    .line 166
    new-instance p0, LU8/b;

    .line 167
    .line 168
    invoke-direct {p0, v4, p1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 169
    .line 170
    .line 171
    iput-object p0, v4, Lq8/S9;->r0:LU8/b;

    .line 172
    .line 173
    new-instance p0, LU8/b;

    .line 174
    .line 175
    invoke-direct {p0, v4, v1}, LU8/b;-><init>(LU8/b$a;I)V

    .line 176
    .line 177
    .line 178
    iput-object p0, v4, Lq8/S9;->s0:LU8/b;

    .line 179
    .line 180
    invoke-virtual {v4}, Lq8/S9;->x()V

    .line 181
    .line 182
    .line 183
    return-void
.end method


# virtual methods
.method public final S(IILjava/lang/Object;)Z
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    check-cast p3, Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    if-nez p2, :cond_1

    .line 9
    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 12
    .line 13
    const-wide/16 v0, 0x1

    .line 14
    .line 15
    or-long/2addr p2, v0

    .line 16
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 17
    .line 18
    monitor-exit p0

    .line 19
    return p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    throw p1

    .line 23
    :cond_1
    const/16 p3, 0xbe

    .line 24
    .line 25
    if-ne p2, p3, :cond_2

    .line 26
    .line 27
    monitor-enter p0

    .line 28
    :try_start_1
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 29
    .line 30
    const-wide/16 v0, 0x200

    .line 31
    .line 32
    or-long/2addr p2, v0

    .line 33
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 34
    .line 35
    monitor-exit p0

    .line 36
    return p1

    .line 37
    :catchall_1
    move-exception p1

    .line 38
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 39
    throw p1

    .line 40
    :cond_2
    const/16 p3, 0xbf

    .line 41
    .line 42
    if-ne p2, p3, :cond_3

    .line 43
    .line 44
    monitor-enter p0

    .line 45
    :try_start_2
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 46
    .line 47
    const-wide/16 v0, 0x400

    .line 48
    .line 49
    or-long/2addr p2, v0

    .line 50
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 51
    .line 52
    monitor-exit p0

    .line 53
    return p1

    .line 54
    :catchall_2
    move-exception p1

    .line 55
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 56
    throw p1

    .line 57
    :cond_3
    const/16 p3, 0x1b9

    .line 58
    .line 59
    if-ne p2, p3, :cond_4

    .line 60
    .line 61
    monitor-enter p0

    .line 62
    :try_start_3
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 63
    .line 64
    const-wide/16 v0, 0x800

    .line 65
    .line 66
    or-long/2addr p2, v0

    .line 67
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 68
    .line 69
    monitor-exit p0

    .line 70
    return p1

    .line 71
    :catchall_3
    move-exception p1

    .line 72
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 73
    throw p1

    .line 74
    :cond_4
    const/16 p3, 0x89

    .line 75
    .line 76
    if-ne p2, p3, :cond_5

    .line 77
    .line 78
    monitor-enter p0

    .line 79
    :try_start_4
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 80
    .line 81
    const-wide/16 v0, 0x1000

    .line 82
    .line 83
    or-long/2addr p2, v0

    .line 84
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 85
    .line 86
    monitor-exit p0

    .line 87
    return p1

    .line 88
    :catchall_4
    move-exception p1

    .line 89
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 90
    throw p1

    .line 91
    :cond_5
    const/16 p3, 0x1a7

    .line 92
    .line 93
    if-ne p2, p3, :cond_6

    .line 94
    .line 95
    monitor-enter p0

    .line 96
    :try_start_5
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 97
    .line 98
    const-wide/16 v0, 0x2000

    .line 99
    .line 100
    or-long/2addr p2, v0

    .line 101
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 102
    .line 103
    monitor-exit p0

    .line 104
    return p1

    .line 105
    :catchall_5
    move-exception p1

    .line 106
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 107
    throw p1

    .line 108
    :cond_6
    const/16 p3, 0x172

    .line 109
    .line 110
    if-ne p2, p3, :cond_7

    .line 111
    .line 112
    monitor-enter p0

    .line 113
    :try_start_6
    iget-wide p2, p0, Lq8/S9;->t0:J

    .line 114
    .line 115
    const-wide/16 v0, 0x4000

    .line 116
    .line 117
    or-long/2addr p2, v0

    .line 118
    iput-wide p2, p0, Lq8/S9;->t0:J

    .line 119
    .line 120
    monitor-exit p0

    .line 121
    return p1

    .line 122
    :catchall_6
    move-exception p1

    .line 123
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 124
    throw p1

    .line 125
    :cond_7
    :goto_0
    const/4 p0, 0x0

    .line 126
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
    iget-object p2, p0, Lq8/R9;->b0:Lcom/apple/android/music/common/R0;

    .line 9
    .line 10
    iget-object p0, p0, Lq8/R9;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eqz p2, :cond_2

    .line 13
    .line 14
    invoke-interface {p2, p1, p0}, Lcom/apple/android/music/common/R0;->b(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    iget-object p2, p0, Lq8/R9;->b0:Lcom/apple/android/music/common/R0;

    .line 19
    .line 20
    iget v0, p0, Lq8/R9;->c0:I

    .line 21
    .line 22
    iget-object p0, p0, Lq8/R9;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    if-eqz p2, :cond_2

    .line 25
    .line 26
    invoke-interface {p2, v0, p1, p0}, Lcom/apple/android/music/common/R0;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 27
    .line 28
    .line 29
    :cond_2
    :goto_0
    return-void
.end method

.method public final c(Landroid/view/View;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lq8/R9;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    iget v1, p0, Lq8/R9;->c0:I

    .line 4
    .line 5
    iget-object p0, p0, Lq8/R9;->a0:Lcom/apple/android/music/model/CollectionItemView;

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
    invoke-virtual {p0, p2}, Lq8/S9;->p0(Lq8/w0;)V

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
    invoke-virtual {p0, p2}, Lq8/S9;->q0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 19
    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    const/16 v0, 0x25

    .line 23
    .line 24
    if-ne v0, p1, :cond_2

    .line 25
    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_2
    const/16 v0, 0x118

    .line 33
    .line 34
    if-ne v0, p1, :cond_3

    .line 35
    .line 36
    check-cast p2, Ljava/lang/Float;

    .line 37
    .line 38
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-virtual {p0, p1}, Lq8/S9;->u0(F)V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_3
    const/16 v0, 0xdb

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
    invoke-virtual {p0, p1}, Lq8/S9;->s0(Z)V

    .line 57
    .line 58
    .line 59
    return v1

    .line 60
    :cond_4
    const/16 v0, 0xd

    .line 61
    .line 62
    if-ne v0, p1, :cond_5

    .line 63
    .line 64
    check-cast p2, Ljava/lang/Boolean;

    .line 65
    .line 66
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {p0, p1}, Lq8/S9;->o0(Z)V

    .line 71
    .line 72
    .line 73
    return v1

    .line 74
    :cond_5
    const/16 v0, 0x150

    .line 75
    .line 76
    if-ne v0, p1, :cond_6

    .line 77
    .line 78
    check-cast p2, Ljava/lang/Integer;

    .line 79
    .line 80
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    invoke-virtual {p0, p1}, Lq8/S9;->setPosition(I)V

    .line 85
    .line 86
    .line 87
    return v1

    .line 88
    :cond_6
    const/16 v0, 0xe9

    .line 89
    .line 90
    if-ne v0, p1, :cond_7

    .line 91
    .line 92
    check-cast p2, Ljava/lang/Boolean;

    .line 93
    .line 94
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 95
    .line 96
    .line 97
    move-result p1

    .line 98
    invoke-virtual {p0, p1}, Lq8/S9;->t0(Z)V

    .line 99
    .line 100
    .line 101
    return v1

    .line 102
    :cond_7
    const/16 v0, 0x5f

    .line 103
    .line 104
    if-ne v0, p1, :cond_8

    .line 105
    .line 106
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 107
    .line 108
    invoke-virtual {p0, p2}, Lq8/S9;->r0(Lcom/apple/android/music/common/R0;)V

    .line 109
    .line 110
    .line 111
    return v1

    .line 112
    :cond_8
    const/4 p0, 0x0

    .line 113
    return p0
.end method

.method public final l()V
    .locals 66

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/S9;->t0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v8, v1, Lq8/R9;->f0:Lq8/w0;

    .line 12
    .line 13
    iget-object v7, v1, Lq8/R9;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    iget v0, v1, Lq8/R9;->h0:F

    .line 16
    .line 17
    iget-boolean v6, v1, Lq8/R9;->d0:Z

    .line 18
    .line 19
    iget-boolean v9, v1, Lq8/R9;->e0:Z

    .line 20
    .line 21
    iget v10, v1, Lq8/R9;->c0:I

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/R9;->g0:Z

    .line 24
    .line 25
    iget-object v12, v1, Lq8/R9;->b0:Lcom/apple/android/music/common/R0;

    .line 26
    .line 27
    const-wide/32 v13, 0xfffb

    .line 28
    .line 29
    .line 30
    and-long/2addr v13, v2

    .line 31
    cmp-long v13, v13, v4

    .line 32
    .line 33
    const-wide/32 v15, 0x8000000

    .line 34
    .line 35
    .line 36
    const-wide/32 v17, 0x100000

    .line 37
    .line 38
    .line 39
    const-wide/32 v19, 0x8009

    .line 40
    .line 41
    .line 42
    const-wide/32 v21, 0x800000

    .line 43
    .line 44
    .line 45
    const-wide/32 v23, 0x8601

    .line 46
    .line 47
    .line 48
    const-wide/32 v25, 0x9801

    .line 49
    .line 50
    .line 51
    const-wide/32 v27, 0xa001

    .line 52
    .line 53
    .line 54
    const-wide/32 v29, 0xc001

    .line 55
    .line 56
    .line 57
    const-wide/32 v31, 0x8201

    .line 58
    .line 59
    .line 60
    const-wide/32 v33, 0x8001

    .line 61
    .line 62
    .line 63
    const/16 v35, 0x8

    .line 64
    .line 65
    const/16 v36, 0x0

    .line 66
    .line 67
    const/16 v37, 0x1

    .line 68
    .line 69
    const/16 v38, 0x0

    .line 70
    .line 71
    if-eqz v13, :cond_20

    .line 72
    .line 73
    and-long v39, v2, v33

    .line 74
    .line 75
    cmp-long v13, v39, v4

    .line 76
    .line 77
    if-eqz v13, :cond_8

    .line 78
    .line 79
    invoke-static {v7}, Lq8/G0;->G(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 80
    .line 81
    .line 82
    move-result v39

    .line 83
    sget v40, Lq8/I8;->b:I

    .line 84
    .line 85
    if-eqz v7, :cond_1

    .line 86
    .line 87
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v40

    .line 91
    if-eqz v40, :cond_1

    .line 92
    .line 93
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v40

    .line 97
    invoke-virtual/range {v40 .. v40}, Ljava/lang/String;->isEmpty()Z

    .line 98
    .line 99
    .line 100
    move-result v40

    .line 101
    if-eqz v40, :cond_0

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_0
    move/from16 v40, v38

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    :goto_0
    move/from16 v40, v35

    .line 108
    .line 109
    :goto_1
    if-eqz v7, :cond_3

    .line 110
    .line 111
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v41

    .line 115
    if-eqz v41, :cond_3

    .line 116
    .line 117
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getStationProviderName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v41

    .line 121
    invoke-virtual/range {v41 .. v41}, Ljava/lang/String;->isEmpty()Z

    .line 122
    .line 123
    .line 124
    move-result v41

    .line 125
    if-eqz v41, :cond_2

    .line 126
    .line 127
    goto :goto_2

    .line 128
    :cond_2
    move/from16 v41, v38

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_3
    :goto_2
    move/from16 v41, v35

    .line 132
    .line 133
    :goto_3
    invoke-static {v7}, Lq8/G0;->e(Lcom/apple/android/music/model/CollectionItemView;)I

    .line 134
    .line 135
    .line 136
    move-result v42

    .line 137
    if-eqz v13, :cond_5

    .line 138
    .line 139
    if-eqz v39, :cond_4

    .line 140
    .line 141
    const-wide/32 v43, 0x20000000

    .line 142
    .line 143
    .line 144
    :goto_4
    or-long v2, v2, v43

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :cond_4
    const-wide/32 v43, 0x10000000

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_5
    :goto_5
    if-eqz v7, :cond_6

    .line 152
    .line 153
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageAspectRatio()F

    .line 154
    .line 155
    .line 156
    move-result v13

    .line 157
    goto :goto_6

    .line 158
    :cond_6
    move/from16 v13, v36

    .line 159
    .line 160
    :goto_6
    if-eqz v39, :cond_7

    .line 161
    .line 162
    move/from16 v39, v38

    .line 163
    .line 164
    goto :goto_7

    .line 165
    :cond_7
    move/from16 v39, v35

    .line 166
    .line 167
    goto :goto_7

    .line 168
    :cond_8
    move/from16 v13, v36

    .line 169
    .line 170
    move/from16 v39, v38

    .line 171
    .line 172
    move/from16 v40, v39

    .line 173
    .line 174
    move/from16 v41, v40

    .line 175
    .line 176
    move/from16 v42, v41

    .line 177
    .line 178
    :goto_7
    and-long v43, v2, v25

    .line 179
    .line 180
    cmp-long v43, v43, v4

    .line 181
    .line 182
    if-eqz v43, :cond_9

    .line 183
    .line 184
    if-eqz v7, :cond_9

    .line 185
    .line 186
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 187
    .line 188
    .line 189
    move-result v43

    .line 190
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v44

    .line 194
    goto :goto_8

    .line 195
    :cond_9
    move/from16 v43, v38

    .line 196
    .line 197
    const/16 v44, 0x0

    .line 198
    .line 199
    :goto_8
    and-long v45, v2, v23

    .line 200
    .line 201
    cmp-long v45, v45, v4

    .line 202
    .line 203
    if-eqz v45, :cond_e

    .line 204
    .line 205
    if-eqz v7, :cond_a

    .line 206
    .line 207
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v45

    .line 211
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrls()[Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v46

    .line 215
    goto :goto_9

    .line 216
    :cond_a
    const/16 v45, 0x0

    .line 217
    .line 218
    const/16 v46, 0x0

    .line 219
    .line 220
    :goto_9
    and-long v47, v2, v31

    .line 221
    .line 222
    cmp-long v47, v47, v4

    .line 223
    .line 224
    if-eqz v47, :cond_d

    .line 225
    .line 226
    if-nez v45, :cond_b

    .line 227
    .line 228
    move/from16 v48, v37

    .line 229
    .line 230
    goto :goto_a

    .line 231
    :cond_b
    move/from16 v48, v38

    .line 232
    .line 233
    :goto_a
    if-eqz v47, :cond_f

    .line 234
    .line 235
    if-eqz v48, :cond_c

    .line 236
    .line 237
    or-long v2, v2, v21

    .line 238
    .line 239
    goto :goto_b

    .line 240
    :cond_c
    const-wide/32 v49, 0x400000

    .line 241
    .line 242
    .line 243
    or-long v2, v2, v49

    .line 244
    .line 245
    goto :goto_b

    .line 246
    :cond_d
    move/from16 v48, v38

    .line 247
    .line 248
    goto :goto_b

    .line 249
    :cond_e
    move/from16 v48, v38

    .line 250
    .line 251
    const/16 v45, 0x0

    .line 252
    .line 253
    const/16 v46, 0x0

    .line 254
    .line 255
    :cond_f
    :goto_b
    and-long v49, v2, v29

    .line 256
    .line 257
    cmp-long v47, v49, v4

    .line 258
    .line 259
    if-eqz v47, :cond_13

    .line 260
    .line 261
    if-eqz v7, :cond_10

    .line 262
    .line 263
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object v49

    .line 267
    goto :goto_c

    .line 268
    :cond_10
    const/16 v49, 0x0

    .line 269
    .line 270
    :goto_c
    if-nez v49, :cond_11

    .line 271
    .line 272
    move/from16 v50, v37

    .line 273
    .line 274
    goto :goto_d

    .line 275
    :cond_11
    move/from16 v50, v38

    .line 276
    .line 277
    :goto_d
    if-eqz v47, :cond_14

    .line 278
    .line 279
    if-eqz v50, :cond_12

    .line 280
    .line 281
    const-wide v51, 0x80000000L

    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    :goto_e
    or-long v2, v2, v51

    .line 287
    .line 288
    goto :goto_f

    .line 289
    :cond_12
    const-wide/32 v51, 0x40000000

    .line 290
    .line 291
    .line 292
    goto :goto_e

    .line 293
    :cond_13
    move/from16 v50, v38

    .line 294
    .line 295
    const/16 v49, 0x0

    .line 296
    .line 297
    :cond_14
    :goto_f
    and-long v51, v2, v27

    .line 298
    .line 299
    cmp-long v47, v51, v4

    .line 300
    .line 301
    if-eqz v47, :cond_18

    .line 302
    .line 303
    if-eqz v7, :cond_15

    .line 304
    .line 305
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v51

    .line 309
    goto :goto_10

    .line 310
    :cond_15
    const/16 v51, 0x0

    .line 311
    .line 312
    :goto_10
    if-nez v51, :cond_16

    .line 313
    .line 314
    move/from16 v52, v37

    .line 315
    .line 316
    goto :goto_11

    .line 317
    :cond_16
    move/from16 v52, v38

    .line 318
    .line 319
    :goto_11
    if-eqz v47, :cond_19

    .line 320
    .line 321
    if-eqz v52, :cond_17

    .line 322
    .line 323
    const-wide/32 v53, 0x20000

    .line 324
    .line 325
    .line 326
    :goto_12
    or-long v2, v2, v53

    .line 327
    .line 328
    goto :goto_13

    .line 329
    :cond_17
    const-wide/32 v53, 0x10000

    .line 330
    .line 331
    .line 332
    goto :goto_12

    .line 333
    :cond_18
    move/from16 v52, v38

    .line 334
    .line 335
    const/16 v51, 0x0

    .line 336
    .line 337
    :cond_19
    :goto_13
    and-long v53, v2, v19

    .line 338
    .line 339
    cmp-long v47, v53, v4

    .line 340
    .line 341
    if-eqz v47, :cond_1e

    .line 342
    .line 343
    if-eqz v7, :cond_1a

    .line 344
    .line 345
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 346
    .line 347
    .line 348
    move-result v53

    .line 349
    goto :goto_14

    .line 350
    :cond_1a
    move/from16 v53, v38

    .line 351
    .line 352
    :goto_14
    invoke-static/range {v53 .. v53}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 353
    .line 354
    .line 355
    move-result-object v53

    .line 356
    invoke-static/range {v53 .. v53}, Lcom/apple/android/music/collection/mediaapi/controller/b$c;->a(Ljava/lang/Integer;)Z

    .line 357
    .line 358
    .line 359
    move-result v53

    .line 360
    if-eqz v47, :cond_1c

    .line 361
    .line 362
    if-eqz v53, :cond_1b

    .line 363
    .line 364
    const-wide/32 v54, 0x200000

    .line 365
    .line 366
    .line 367
    or-long v2, v2, v54

    .line 368
    .line 369
    goto :goto_15

    .line 370
    :cond_1b
    or-long v2, v2, v17

    .line 371
    .line 372
    :cond_1c
    :goto_15
    and-long v54, v2, v33

    .line 373
    .line 374
    cmp-long v47, v54, v4

    .line 375
    .line 376
    if-eqz v47, :cond_1f

    .line 377
    .line 378
    if-eqz v53, :cond_1d

    .line 379
    .line 380
    or-long/2addr v2, v15

    .line 381
    goto :goto_16

    .line 382
    :cond_1d
    const-wide/32 v54, 0x4000000

    .line 383
    .line 384
    .line 385
    or-long v2, v2, v54

    .line 386
    .line 387
    goto :goto_16

    .line 388
    :cond_1e
    move/from16 v53, v38

    .line 389
    .line 390
    :cond_1f
    :goto_16
    move/from16 v14, v41

    .line 391
    .line 392
    move-wide/from16 v64, v15

    .line 393
    .line 394
    move/from16 v16, v0

    .line 395
    .line 396
    move/from16 v15, v42

    .line 397
    .line 398
    move/from16 v0, v43

    .line 399
    .line 400
    move-wide/from16 v42, v64

    .line 401
    .line 402
    move-wide/from16 v64, v2

    .line 403
    .line 404
    move v3, v11

    .line 405
    move-object/from16 v2, v44

    .line 406
    .line 407
    move-object/from16 v11, v45

    .line 408
    .line 409
    move-wide/from16 v44, v64

    .line 410
    .line 411
    move-wide/from16 v64, v4

    .line 412
    .line 413
    move/from16 v4, v39

    .line 414
    .line 415
    move/from16 v5, v40

    .line 416
    .line 417
    move-wide/from16 v39, v64

    .line 418
    .line 419
    goto :goto_17

    .line 420
    :cond_20
    move-wide/from16 v44, v2

    .line 421
    .line 422
    move-wide/from16 v39, v4

    .line 423
    .line 424
    move v3, v11

    .line 425
    move-wide/from16 v42, v15

    .line 426
    .line 427
    move/from16 v13, v36

    .line 428
    .line 429
    move/from16 v4, v38

    .line 430
    .line 431
    move v5, v4

    .line 432
    move v14, v5

    .line 433
    move v15, v14

    .line 434
    move/from16 v48, v15

    .line 435
    .line 436
    move/from16 v50, v48

    .line 437
    .line 438
    move/from16 v52, v50

    .line 439
    .line 440
    move/from16 v53, v52

    .line 441
    .line 442
    const/4 v2, 0x0

    .line 443
    const/4 v11, 0x0

    .line 444
    const/16 v46, 0x0

    .line 445
    .line 446
    const/16 v49, 0x0

    .line 447
    .line 448
    const/16 v51, 0x0

    .line 449
    .line 450
    move/from16 v16, v0

    .line 451
    .line 452
    move/from16 v0, v53

    .line 453
    .line 454
    :goto_17
    const-wide/32 v54, 0x8008

    .line 455
    .line 456
    .line 457
    and-long v56, v44, v54

    .line 458
    .line 459
    cmp-long v47, v56, v39

    .line 460
    .line 461
    const-wide/32 v56, 0x40000

    .line 462
    .line 463
    .line 464
    const-wide/32 v58, 0x80000

    .line 465
    .line 466
    .line 467
    const-wide/32 v60, 0x108008

    .line 468
    .line 469
    .line 470
    if-eqz v47, :cond_23

    .line 471
    .line 472
    cmpl-float v47, v16, v36

    .line 473
    .line 474
    if-nez v47, :cond_21

    .line 475
    .line 476
    move/from16 v47, v37

    .line 477
    .line 478
    goto :goto_18

    .line 479
    :cond_21
    move/from16 v47, v38

    .line 480
    .line 481
    :goto_18
    and-long v62, v44, v60

    .line 482
    .line 483
    cmp-long v62, v62, v39

    .line 484
    .line 485
    if-eqz v62, :cond_24

    .line 486
    .line 487
    if-eqz v47, :cond_22

    .line 488
    .line 489
    or-long v44, v44, v58

    .line 490
    .line 491
    goto :goto_19

    .line 492
    :cond_22
    or-long v44, v44, v56

    .line 493
    .line 494
    goto :goto_19

    .line 495
    :cond_23
    move/from16 v47, v38

    .line 496
    .line 497
    :cond_24
    :goto_19
    and-long v62, v44, v27

    .line 498
    .line 499
    cmp-long v62, v62, v39

    .line 500
    .line 501
    if-eqz v62, :cond_26

    .line 502
    .line 503
    if-eqz v52, :cond_25

    .line 504
    .line 505
    const-string v51, ""

    .line 506
    .line 507
    :cond_25
    invoke-static/range {v51 .. v51}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 508
    .line 509
    .line 510
    move-result-object v51

    .line 511
    move-object/from16 v64, v51

    .line 512
    .line 513
    move/from16 v51, v3

    .line 514
    .line 515
    move-object/from16 v3, v64

    .line 516
    .line 517
    goto :goto_1a

    .line 518
    :cond_26
    move/from16 v51, v3

    .line 519
    .line 520
    const/4 v3, 0x0

    .line 521
    :goto_1a
    and-long v17, v44, v17

    .line 522
    .line 523
    cmp-long v17, v17, v39

    .line 524
    .line 525
    if-eqz v17, :cond_29

    .line 526
    .line 527
    cmpl-float v17, v16, v36

    .line 528
    .line 529
    if-nez v17, :cond_27

    .line 530
    .line 531
    move/from16 v47, v37

    .line 532
    .line 533
    goto :goto_1b

    .line 534
    :cond_27
    move/from16 v47, v38

    .line 535
    .line 536
    :goto_1b
    and-long v17, v44, v60

    .line 537
    .line 538
    cmp-long v17, v17, v39

    .line 539
    .line 540
    if-eqz v17, :cond_29

    .line 541
    .line 542
    if-eqz v47, :cond_28

    .line 543
    .line 544
    or-long v44, v44, v58

    .line 545
    .line 546
    goto :goto_1c

    .line 547
    :cond_28
    or-long v44, v44, v56

    .line 548
    .line 549
    :cond_29
    :goto_1c
    and-long v17, v44, v42

    .line 550
    .line 551
    cmp-long v17, v17, v39

    .line 552
    .line 553
    if-eqz v17, :cond_2d

    .line 554
    .line 555
    invoke-static {v7}, Lcom/apple/android/music/collection/mediaapi/controller/b;->p(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 556
    .line 557
    .line 558
    move-result v18

    .line 559
    if-eqz v17, :cond_2b

    .line 560
    .line 561
    if-eqz v18, :cond_2a

    .line 562
    .line 563
    const-wide v42, 0x200000000L

    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    :goto_1d
    or-long v44, v44, v42

    .line 569
    .line 570
    goto :goto_1e

    .line 571
    :cond_2a
    const-wide v42, 0x100000000L

    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    goto :goto_1d

    .line 577
    :cond_2b
    :goto_1e
    if-eqz v18, :cond_2c

    .line 578
    .line 579
    goto :goto_1f

    .line 580
    :cond_2c
    const/16 v17, 0x4

    .line 581
    .line 582
    goto :goto_20

    .line 583
    :cond_2d
    :goto_1f
    move/from16 v17, v38

    .line 584
    .line 585
    :goto_20
    and-long v42, v44, v29

    .line 586
    .line 587
    cmp-long v18, v42, v39

    .line 588
    .line 589
    if-eqz v18, :cond_2f

    .line 590
    .line 591
    if-eqz v50, :cond_2e

    .line 592
    .line 593
    const-string v49, ""

    .line 594
    .line 595
    :cond_2e
    invoke-static/range {v49 .. v49}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 596
    .line 597
    .line 598
    move-result-object v18

    .line 599
    move/from16 v42, v6

    .line 600
    .line 601
    move-object/from16 v6, v18

    .line 602
    .line 603
    goto :goto_21

    .line 604
    :cond_2f
    move/from16 v42, v6

    .line 605
    .line 606
    const/4 v6, 0x0

    .line 607
    :goto_21
    and-long v21, v44, v21

    .line 608
    .line 609
    cmp-long v18, v21, v39

    .line 610
    .line 611
    if-eqz v18, :cond_31

    .line 612
    .line 613
    if-eqz v7, :cond_30

    .line 614
    .line 615
    invoke-interface {v7}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 616
    .line 617
    .line 618
    move-result v18

    .line 619
    move-object/from16 v21, v8

    .line 620
    .line 621
    move/from16 v8, v18

    .line 622
    .line 623
    :goto_22
    move/from16 v18, v9

    .line 624
    .line 625
    goto :goto_23

    .line 626
    :cond_30
    move-object/from16 v21, v8

    .line 627
    .line 628
    move/from16 v8, v38

    .line 629
    .line 630
    goto :goto_22

    .line 631
    :goto_23
    const/16 v9, 0x25

    .line 632
    .line 633
    if-ne v8, v9, :cond_32

    .line 634
    .line 635
    goto :goto_24

    .line 636
    :cond_31
    move-object/from16 v21, v8

    .line 637
    .line 638
    move/from16 v18, v9

    .line 639
    .line 640
    :cond_32
    move/from16 v37, v38

    .line 641
    .line 642
    :goto_24
    and-long v8, v44, v31

    .line 643
    .line 644
    cmp-long v8, v8, v39

    .line 645
    .line 646
    if-eqz v8, :cond_37

    .line 647
    .line 648
    if-eqz v48, :cond_33

    .line 649
    .line 650
    goto :goto_25

    .line 651
    :cond_33
    move/from16 v37, v38

    .line 652
    .line 653
    :goto_25
    if-eqz v8, :cond_35

    .line 654
    .line 655
    if-eqz v37, :cond_34

    .line 656
    .line 657
    const-wide/32 v8, 0x2000000

    .line 658
    .line 659
    .line 660
    :goto_26
    or-long v44, v44, v8

    .line 661
    .line 662
    goto :goto_27

    .line 663
    :cond_34
    const-wide/32 v8, 0x1000000

    .line 664
    .line 665
    .line 666
    goto :goto_26

    .line 667
    :cond_35
    :goto_27
    if-eqz v37, :cond_36

    .line 668
    .line 669
    goto :goto_28

    .line 670
    :cond_36
    move/from16 v8, v35

    .line 671
    .line 672
    goto :goto_29

    .line 673
    :cond_37
    :goto_28
    move/from16 v8, v38

    .line 674
    .line 675
    :goto_29
    and-long v33, v44, v33

    .line 676
    .line 677
    cmp-long v9, v33, v39

    .line 678
    .line 679
    if-eqz v9, :cond_39

    .line 680
    .line 681
    if-eqz v53, :cond_38

    .line 682
    .line 683
    move/from16 v35, v17

    .line 684
    .line 685
    :cond_38
    move/from16 v17, v9

    .line 686
    .line 687
    move/from16 v9, v35

    .line 688
    .line 689
    goto :goto_2a

    .line 690
    :cond_39
    move/from16 v17, v9

    .line 691
    .line 692
    move/from16 v9, v38

    .line 693
    .line 694
    :goto_2a
    and-long v33, v44, v60

    .line 695
    .line 696
    cmp-long v22, v33, v39

    .line 697
    .line 698
    if-eqz v22, :cond_3b

    .line 699
    .line 700
    move/from16 v22, v10

    .line 701
    .line 702
    if-eqz v47, :cond_3a

    .line 703
    .line 704
    iget-object v10, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 705
    .line 706
    invoke-virtual {v10}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 707
    .line 708
    .line 709
    move-result-object v10

    .line 710
    move-object/from16 v33, v11

    .line 711
    .line 712
    const v11, 0x7f07013a

    .line 713
    .line 714
    .line 715
    invoke-virtual {v10, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 716
    .line 717
    .line 718
    move-result v10

    .line 719
    move/from16 v16, v10

    .line 720
    .line 721
    goto :goto_2b

    .line 722
    :cond_3a
    move-object/from16 v33, v11

    .line 723
    .line 724
    :goto_2b
    move/from16 v10, v16

    .line 725
    .line 726
    goto :goto_2c

    .line 727
    :cond_3b
    move/from16 v22, v10

    .line 728
    .line 729
    move-object/from16 v33, v11

    .line 730
    .line 731
    move/from16 v10, v36

    .line 732
    .line 733
    :goto_2c
    and-long v19, v44, v19

    .line 734
    .line 735
    cmp-long v11, v19, v39

    .line 736
    .line 737
    if-eqz v11, :cond_3d

    .line 738
    .line 739
    if-eqz v53, :cond_3c

    .line 740
    .line 741
    move/from16 v16, v11

    .line 742
    .line 743
    iget-object v11, v1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 744
    .line 745
    invoke-virtual {v11}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 746
    .line 747
    .line 748
    move-result-object v11

    .line 749
    move-object/from16 v19, v12

    .line 750
    .line 751
    iget-object v12, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 752
    .line 753
    invoke-virtual {v12}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 754
    .line 755
    .line 756
    move-result-object v12

    .line 757
    move/from16 v20, v0

    .line 758
    .line 759
    const v0, 0x7f070195

    .line 760
    .line 761
    .line 762
    invoke-virtual {v12, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 763
    .line 764
    .line 765
    move-result v0

    .line 766
    invoke-static {v0, v11}, Lq8/G0;->c(FLandroid/content/Context;)F

    .line 767
    .line 768
    .line 769
    move-result v0

    .line 770
    move/from16 v36, v0

    .line 771
    .line 772
    goto :goto_2d

    .line 773
    :cond_3c
    move/from16 v20, v0

    .line 774
    .line 775
    move/from16 v16, v11

    .line 776
    .line 777
    move-object/from16 v19, v12

    .line 778
    .line 779
    move/from16 v36, v10

    .line 780
    .line 781
    :goto_2d
    move/from16 v0, v36

    .line 782
    .line 783
    goto :goto_2e

    .line 784
    :cond_3d
    move/from16 v20, v0

    .line 785
    .line 786
    move/from16 v16, v11

    .line 787
    .line 788
    move-object/from16 v19, v12

    .line 789
    .line 790
    goto :goto_2d

    .line 791
    :goto_2e
    if-eqz v17, :cond_3f

    .line 792
    .line 793
    iget-object v11, v1, Lq8/R9;->X:Landroid/widget/ImageView;

    .line 794
    .line 795
    invoke-virtual {v11, v9}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 796
    .line 797
    .line 798
    iget-object v9, v1, Lq8/S9;->j0:Lcom/apple/android/music/common/CustomImageView;

    .line 799
    .line 800
    invoke-virtual {v9, v13}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 801
    .line 802
    .line 803
    iget-object v9, v1, Lq8/R9;->f0:Lq8/w0;

    .line 804
    .line 805
    invoke-interface {v9}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 806
    .line 807
    .line 808
    move-result-object v9

    .line 809
    iget-object v11, v1, Lq8/S9;->l0:Landroid/widget/ImageView;

    .line 810
    .line 811
    invoke-interface {v9, v11, v7}, Lq8/w0;->y(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 812
    .line 813
    .line 814
    iget-object v9, v1, Lq8/S9;->m0:Landroid/widget/ImageView;

    .line 815
    .line 816
    sget-object v11, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 817
    .line 818
    invoke-virtual {v9, v15}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 819
    .line 820
    .line 821
    iget-object v9, v1, Lq8/S9;->m0:Landroid/widget/ImageView;

    .line 822
    .line 823
    invoke-virtual {v9, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 824
    .line 825
    .line 826
    iget-object v4, v1, Lq8/R9;->f0:Lq8/w0;

    .line 827
    .line 828
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 829
    .line 830
    .line 831
    move-result-object v4

    .line 832
    iget-object v9, v1, Lq8/S9;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 833
    .line 834
    invoke-virtual {v4, v9, v7}, Lq8/W2;->H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 835
    .line 836
    .line 837
    iget-object v4, v1, Lq8/S9;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 838
    .line 839
    invoke-static {v4, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 840
    .line 841
    .line 842
    iget-object v4, v1, Lq8/S9;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 843
    .line 844
    invoke-virtual {v4, v5}, Landroid/view/View;->setVisibility(I)V

    .line 845
    .line 846
    .line 847
    iget-object v4, v1, Lq8/S9;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 848
    .line 849
    invoke-static {v4, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 850
    .line 851
    .line 852
    iget-object v4, v1, Lq8/R9;->f0:Lq8/w0;

    .line 853
    .line 854
    invoke-interface {v4}, Landroidx/databinding/f;->p()Lq8/W2;

    .line 855
    .line 856
    .line 857
    iget-object v4, v1, Lq8/S9;->p0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 858
    .line 859
    if-eqz v7, :cond_3e

    .line 860
    .line 861
    instance-of v5, v7, Lcom/apple/android/music/model/RadioStation;

    .line 862
    .line 863
    if-eqz v5, :cond_3e

    .line 864
    .line 865
    move-object v5, v7

    .line 866
    check-cast v5, Lcom/apple/android/music/model/RadioStation;

    .line 867
    .line 868
    invoke-virtual {v5}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v5

    .line 872
    if-eqz v5, :cond_3e

    .line 873
    .line 874
    sget-object v9, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 875
    .line 876
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 877
    .line 878
    .line 879
    move-result-object v9

    .line 880
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 881
    .line 882
    .line 883
    move-result-object v9

    .line 884
    const v11, 0x7f140855

    .line 885
    .line 886
    .line 887
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 888
    .line 889
    .line 890
    move-result-object v5

    .line 891
    invoke-virtual {v9, v11, v5}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 892
    .line 893
    .line 894
    move-result-object v5

    .line 895
    goto :goto_2f

    .line 896
    :cond_3e
    const/4 v5, 0x0

    .line 897
    :goto_2f
    invoke-static {v4, v5}, Lq8/W2;->N(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    iget-object v4, v1, Lq8/S9;->p0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 901
    .line 902
    invoke-virtual {v4, v14}, Landroid/view/View;->setVisibility(I)V

    .line 903
    .line 904
    .line 905
    iget-object v4, v1, Lq8/S9;->p0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 906
    .line 907
    invoke-static {v4, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 908
    .line 909
    .line 910
    iget-object v4, v1, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 911
    .line 912
    invoke-static {v4, v7}, Lq8/G0;->w(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 913
    .line 914
    .line 915
    iget-object v4, v1, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 916
    .line 917
    invoke-static {v4, v7}, Lq8/G0;->t(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 918
    .line 919
    .line 920
    :cond_3f
    const-wide/32 v4, 0x8000

    .line 921
    .line 922
    .line 923
    and-long v4, v44, v4

    .line 924
    .line 925
    cmp-long v4, v4, v39

    .line 926
    .line 927
    if-eqz v4, :cond_40

    .line 928
    .line 929
    iget-object v4, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 930
    .line 931
    iget-object v5, v1, Lq8/S9;->s0:LU8/b;

    .line 932
    .line 933
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 934
    .line 935
    .line 936
    iget-object v4, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 937
    .line 938
    iget-object v5, v1, Lq8/S9;->q0:LU8/c;

    .line 939
    .line 940
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 941
    .line 942
    .line 943
    iget-object v4, v1, Lq8/S9;->l0:Landroid/widget/ImageView;

    .line 944
    .line 945
    iget-object v5, v1, Lq8/S9;->r0:LU8/b;

    .line 946
    .line 947
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 948
    .line 949
    .line 950
    :cond_40
    and-long v4, v44, v54

    .line 951
    .line 952
    cmp-long v4, v4, v39

    .line 953
    .line 954
    if-eqz v4, :cond_41

    .line 955
    .line 956
    iget-object v4, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 957
    .line 958
    invoke-static {v4, v10}, LI2/f;->d(Landroid/view/View;F)V

    .line 959
    .line 960
    .line 961
    :cond_41
    if-eqz v16, :cond_42

    .line 962
    .line 963
    iget-object v4, v1, Lq8/S9;->i0:Landroid/widget/RelativeLayout;

    .line 964
    .line 965
    invoke-static {v4, v0}, LI2/f;->e(Landroid/view/View;F)V

    .line 966
    .line 967
    .line 968
    :cond_42
    and-long v4, v44, v23

    .line 969
    .line 970
    cmp-long v0, v4, v39

    .line 971
    .line 972
    if-eqz v0, :cond_43

    .line 973
    .line 974
    iget-object v9, v1, Lq8/R9;->f0:Lq8/w0;

    .line 975
    .line 976
    iget-object v10, v1, Lq8/S9;->j0:Lcom/apple/android/music/common/CustomImageView;

    .line 977
    .line 978
    const/16 v16, 0x0

    .line 979
    .line 980
    const/16 v17, 0x0

    .line 981
    .line 982
    const/4 v13, 0x0

    .line 983
    const/4 v14, 0x0

    .line 984
    move/from16 v11, v18

    .line 985
    .line 986
    const/16 v18, 0x0

    .line 987
    .line 988
    move-object/from16 v0, v19

    .line 989
    .line 990
    const/16 v19, 0x0

    .line 991
    .line 992
    move-object v4, v0

    .line 993
    move-object v12, v7

    .line 994
    move v0, v11

    .line 995
    move-object/from16 v11, v33

    .line 996
    .line 997
    move-object/from16 v15, v46

    .line 998
    .line 999
    invoke-static/range {v9 .. v19}, Lq8/G0;->m(Lq8/w0;Landroid/view/View;Ljava/lang/String;Lcom/apple/android/music/model/CollectionItemView;Lj7/a;Lcom/apple/android/music/i0;[Ljava/lang/String;Ljava/lang/Integer;Lq8/G0$c;FLcom/apple/android/music/model/ArtworkVariantType;)V

    .line 1000
    .line 1001
    .line 1002
    goto :goto_30

    .line 1003
    :cond_43
    move/from16 v0, v18

    .line 1004
    .line 1005
    move-object/from16 v4, v19

    .line 1006
    .line 1007
    :goto_30
    const-wide/32 v9, 0x8801

    .line 1008
    .line 1009
    .line 1010
    and-long v9, v44, v9

    .line 1011
    .line 1012
    cmp-long v5, v9, v39

    .line 1013
    .line 1014
    if-eqz v5, :cond_44

    .line 1015
    .line 1016
    iget-object v5, v1, Lq8/S9;->k0:Lcom/apple/android/music/common/views/Monogram;

    .line 1017
    .line 1018
    invoke-virtual {v5, v2}, Lcom/apple/android/music/common/views/Monogram;->setUserName(Ljava/lang/String;)V

    .line 1019
    .line 1020
    .line 1021
    iget-object v5, v1, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1022
    .line 1023
    invoke-static {v5, v2}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1024
    .line 1025
    .line 1026
    :cond_44
    and-long v9, v44, v31

    .line 1027
    .line 1028
    cmp-long v5, v9, v39

    .line 1029
    .line 1030
    if-eqz v5, :cond_45

    .line 1031
    .line 1032
    iget-object v5, v1, Lq8/S9;->k0:Lcom/apple/android/music/common/views/Monogram;

    .line 1033
    .line 1034
    invoke-virtual {v5, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1035
    .line 1036
    .line 1037
    :cond_45
    and-long v8, v44, v27

    .line 1038
    .line 1039
    cmp-long v5, v8, v39

    .line 1040
    .line 1041
    if-eqz v5, :cond_46

    .line 1042
    .line 1043
    iget-object v5, v1, Lq8/S9;->n0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1044
    .line 1045
    invoke-static {v5, v3}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1046
    .line 1047
    .line 1048
    :cond_46
    and-long v8, v44, v29

    .line 1049
    .line 1050
    cmp-long v3, v8, v39

    .line 1051
    .line 1052
    if-eqz v3, :cond_47

    .line 1053
    .line 1054
    iget-object v3, v1, Lq8/S9;->o0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1055
    .line 1056
    invoke-static {v3, v6}, LI2/e;->a(Landroid/widget/TextView;Ljava/lang/CharSequence;)V

    .line 1057
    .line 1058
    .line 1059
    :cond_47
    const-wide/32 v5, 0x81f3

    .line 1060
    .line 1061
    .line 1062
    and-long v5, v44, v5

    .line 1063
    .line 1064
    cmp-long v3, v5, v39

    .line 1065
    .line 1066
    if-eqz v3, :cond_48

    .line 1067
    .line 1068
    iget-object v6, v1, Lq8/R9;->Y:Lcom/apple/android/music/common/TrackActionButton;

    .line 1069
    .line 1070
    const/16 v16, 0x0

    .line 1071
    .line 1072
    const/4 v14, 0x0

    .line 1073
    const/4 v15, 0x1

    .line 1074
    move v11, v0

    .line 1075
    move-object v9, v4

    .line 1076
    move-object/from16 v8, v21

    .line 1077
    .line 1078
    move/from16 v13, v22

    .line 1079
    .line 1080
    move/from16 v10, v42

    .line 1081
    .line 1082
    move/from16 v12, v51

    .line 1083
    .line 1084
    invoke-static/range {v6 .. v16}, Lcom/apple/android/music/common/a;->a(Lcom/apple/android/music/common/a;Lcom/apple/android/music/model/CollectionItemView;Lq8/w0;Lcom/apple/android/music/common/R0;ZZZIZZZ)V

    .line 1085
    .line 1086
    .line 1087
    :cond_48
    and-long v3, v44, v25

    .line 1088
    .line 1089
    cmp-long v0, v3, v39

    .line 1090
    .line 1091
    if-eqz v0, :cond_49

    .line 1092
    .line 1093
    iget-object v0, v1, Lq8/R9;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1094
    .line 1095
    move/from16 v1, v20

    .line 1096
    .line 1097
    invoke-static {v0, v1, v2}, Lq8/T1;->b(Lcom/apple/android/music/common/views/CustomTextView;ZLjava/lang/CharSequence;)V

    .line 1098
    .line 1099
    .line 1100
    :cond_49
    return-void

    .line 1101
    :catchall_0
    move-exception v0

    .line 1102
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 1103
    throw v0
.end method

.method public final o0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/R9;->e0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final p0(Lq8/w0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/R9;->f0:Lq8/w0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final q0(Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0, p1}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lq8/R9;->a0:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 9
    .line 10
    const-wide/16 v2, 0x1

    .line 11
    .line 12
    or-long/2addr v0, v2

    .line 13
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final r0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/R9;->b0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final s0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/R9;->d0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final setPosition(I)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R9;->c0:I

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x40

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final t0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/R9;->g0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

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

.method public final u0(F)V
    .locals 4

    .line 1
    iput p1, p0, Lq8/R9;->h0:F

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/S9;->t0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/S9;->t0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x118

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
    iget-wide v0, p0, Lq8/S9;->t0:J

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
    const-wide/32 v0, 0x8000

    .line 3
    .line 4
    .line 5
    :try_start_0
    iput-wide v0, p0, Lq8/S9;->t0:J

    .line 6
    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v0

    .line 13
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    throw v0
.end method

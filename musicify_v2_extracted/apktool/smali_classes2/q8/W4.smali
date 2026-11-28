.class public final Lq8/W4;
.super Lq8/V4;
.source "MusicApp"

# interfaces
.implements LU8/a$a;


# static fields
.field public static final D0:Landroid/util/SparseIntArray;


# instance fields
.field public final A0:LU8/a;

.field public final B0:LU8/a;

.field public C0:J

.field public final y0:LU8/a;

.field public final z0:LU8/a;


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
    sput-object v0, Lq8/W4;->D0:Landroid/util/SparseIntArray;

    .line 7
    .line 8
    const v1, 0x7f0a02f7

    .line 9
    .line 10
    .line 11
    const/16 v2, 0xc

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 14
    .line 15
    .line 16
    const v1, 0x7f0a0872

    .line 17
    .line 18
    .line 19
    const/16 v2, 0xd

    .line 20
    .line 21
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0a0112

    .line 25
    .line 26
    .line 27
    const/16 v2, 0xe

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a0110

    .line 33
    .line 34
    .line 35
    const/16 v2, 0xf

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 38
    .line 39
    .line 40
    const v1, 0x7f0a030d

    .line 41
    .line 42
    .line 43
    const/16 v2, 0x10

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 46
    .line 47
    .line 48
    const v1, 0x7f0a030f

    .line 49
    .line 50
    .line 51
    const/16 v2, 0x11

    .line 52
    .line 53
    invoke-virtual {v0, v1, v2}, Landroid/util/SparseIntArray;->put(II)V

    .line 54
    .line 55
    .line 56
    return-void
.end method

.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;)V
    .locals 22

    .line 1
    move-object/from16 v2, p2

    .line 2
    .line 3
    sget-object v0, Lq8/W4;->D0:Landroid/util/SparseIntArray;

    .line 4
    .line 5
    const/16 v1, 0x12

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    move-object/from16 v4, p1

    .line 9
    .line 10
    invoke-static {v4, v2, v1, v3, v0}, Landroidx/databinding/ViewDataBinding;->C(Landroidx/databinding/f;Landroid/view/View;ILandroidx/databinding/ViewDataBinding$f;Landroid/util/SparseIntArray;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v18

    .line 14
    const/16 v0, 0xf

    .line 15
    .line 16
    aget-object v0, v18, v0

    .line 17
    .line 18
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 19
    .line 20
    const/16 v0, 0xe

    .line 21
    .line 22
    aget-object v0, v18, v0

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    aget-object v1, v18, v0

    .line 28
    .line 29
    check-cast v1, Lcom/apple/android/music/common/views/CustomTextView;

    .line 30
    .line 31
    const/4 v5, 0x3

    .line 32
    aget-object v6, v18, v5

    .line 33
    .line 34
    check-cast v6, Lcom/apple/android/music/common/views/CustomTextView;

    .line 35
    .line 36
    const/16 v7, 0xc

    .line 37
    .line 38
    aget-object v7, v18, v7

    .line 39
    .line 40
    check-cast v7, Landroid/widget/LinearLayout;

    .line 41
    .line 42
    const/16 v8, 0x10

    .line 43
    .line 44
    aget-object v8, v18, v8

    .line 45
    .line 46
    check-cast v8, Landroid/view/View;

    .line 47
    .line 48
    const/4 v9, 0x5

    .line 49
    aget-object v9, v18, v9

    .line 50
    .line 51
    check-cast v9, Landroid/view/View;

    .line 52
    .line 53
    const/16 v10, 0x11

    .line 54
    .line 55
    aget-object v10, v18, v10

    .line 56
    .line 57
    check-cast v10, Landroid/view/View;

    .line 58
    .line 59
    const/16 v11, 0xb

    .line 60
    .line 61
    aget-object v11, v18, v11

    .line 62
    .line 63
    check-cast v11, Lcom/apple/android/music/common/views/CustomTextView;

    .line 64
    .line 65
    const/16 v12, 0xa

    .line 66
    .line 67
    aget-object v12, v18, v12

    .line 68
    .line 69
    check-cast v12, Lcom/apple/android/music/common/views/CustomTextView;

    .line 70
    .line 71
    const/16 v13, 0xd

    .line 72
    .line 73
    aget-object v13, v18, v13

    .line 74
    .line 75
    check-cast v13, Lcom/apple/android/music/common/views/CustomTextView;

    .line 76
    .line 77
    const/16 v14, 0x8

    .line 78
    .line 79
    aget-object v14, v18, v14

    .line 80
    .line 81
    check-cast v14, Lcom/apple/android/music/common/views/CustomTextView;

    .line 82
    .line 83
    const/4 v15, 0x7

    .line 84
    aget-object v15, v18, v15

    .line 85
    .line 86
    check-cast v15, Lcom/apple/android/music/common/views/CustomTextView;

    .line 87
    .line 88
    const/16 v16, 0x9

    .line 89
    .line 90
    aget-object v16, v18, v16

    .line 91
    .line 92
    check-cast v16, Lcom/apple/android/music/common/views/CustomSwitch;

    .line 93
    .line 94
    const/4 v0, 0x1

    .line 95
    aget-object v19, v18, v0

    .line 96
    .line 97
    check-cast v19, Lcom/apple/android/music/common/views/CustomSwitch;

    .line 98
    .line 99
    const/4 v0, 0x2

    .line 100
    aget-object v20, v18, v0

    .line 101
    .line 102
    check-cast v20, Lcom/apple/android/music/common/views/CustomSwitch;

    .line 103
    .line 104
    const/16 v21, 0x6

    .line 105
    .line 106
    aget-object v21, v18, v21

    .line 107
    .line 108
    check-cast v21, Lcom/apple/android/music/common/views/CustomSwitch;

    .line 109
    .line 110
    move-object/from16 v0, p0

    .line 111
    .line 112
    move-object v3, v1

    .line 113
    move-object v1, v4

    .line 114
    move-object v4, v6

    .line 115
    move-object v5, v7

    .line 116
    move-object v6, v8

    .line 117
    move-object v7, v9

    .line 118
    move-object v8, v10

    .line 119
    move-object v9, v11

    .line 120
    move-object v10, v12

    .line 121
    move-object v11, v13

    .line 122
    move-object v12, v14

    .line 123
    move-object v13, v15

    .line 124
    move-object/from16 v14, v16

    .line 125
    .line 126
    move-object/from16 v15, v19

    .line 127
    .line 128
    move-object/from16 v16, v20

    .line 129
    .line 130
    move-object/from16 v17, v21

    .line 131
    .line 132
    invoke-direct/range {v0 .. v17}, Lq8/V4;-><init>(Landroidx/databinding/f;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Landroid/widget/LinearLayout;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/common/views/CustomSwitch;Lcom/apple/android/music/common/views/CustomSwitch;Lcom/apple/android/music/common/views/CustomSwitch;Lcom/apple/android/music/common/views/CustomSwitch;)V

    .line 133
    .line 134
    .line 135
    const-wide/16 v3, -0x1

    .line 136
    .line 137
    iput-wide v3, v0, Lq8/W4;->C0:J

    .line 138
    .line 139
    iget-object v1, v0, Lq8/V4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 140
    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    iget-object v1, v0, Lq8/V4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    iget-object v1, v0, Lq8/V4;->b0:Landroid/view/View;

    .line 151
    .line 152
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iget-object v1, v0, Lq8/V4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 156
    .line 157
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    iget-object v1, v0, Lq8/V4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 161
    .line 162
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    const/4 v1, 0x0

    .line 166
    aget-object v1, v18, v1

    .line 167
    .line 168
    check-cast v1, Landroid/widget/LinearLayout;

    .line 169
    .line 170
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    iget-object v1, v0, Lq8/V4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 174
    .line 175
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    iget-object v1, v0, Lq8/V4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 179
    .line 180
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    iget-object v1, v0, Lq8/V4;->i0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 184
    .line 185
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    iget-object v1, v0, Lq8/V4;->j0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 189
    .line 190
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    iget-object v1, v0, Lq8/V4;->k0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 194
    .line 195
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    iget-object v1, v0, Lq8/V4;->l0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 199
    .line 200
    invoke-virtual {v1, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    const v1, 0x7f0a02dc

    .line 204
    .line 205
    .line 206
    invoke-virtual {v2, v1, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    new-instance v1, LU8/a;

    .line 210
    .line 211
    const/4 v2, 0x4

    .line 212
    invoke-direct {v1, v0, v2}, LU8/a;-><init>(LU8/a$a;I)V

    .line 213
    .line 214
    .line 215
    iput-object v1, v0, Lq8/W4;->y0:LU8/a;

    .line 216
    .line 217
    new-instance v1, LU8/a;

    .line 218
    .line 219
    const/4 v2, 0x1

    .line 220
    invoke-direct {v1, v0, v2}, LU8/a;-><init>(LU8/a$a;I)V

    .line 221
    .line 222
    .line 223
    iput-object v1, v0, Lq8/W4;->z0:LU8/a;

    .line 224
    .line 225
    new-instance v1, LU8/a;

    .line 226
    .line 227
    const/4 v2, 0x2

    .line 228
    invoke-direct {v1, v0, v2}, LU8/a;-><init>(LU8/a$a;I)V

    .line 229
    .line 230
    .line 231
    iput-object v1, v0, Lq8/W4;->A0:LU8/a;

    .line 232
    .line 233
    new-instance v1, LU8/a;

    .line 234
    .line 235
    const/4 v2, 0x3

    .line 236
    invoke-direct {v1, v0, v2}, LU8/a;-><init>(LU8/a$a;I)V

    .line 237
    .line 238
    .line 239
    iput-object v1, v0, Lq8/W4;->B0:LU8/a;

    .line 240
    .line 241
    invoke-virtual {v0}, Lq8/W4;->x()V

    .line 242
    .line 243
    .line 244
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
    if-nez p2, :cond_1

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-wide p1, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    const-wide/16 v0, 0x1

    .line 12
    .line 13
    or-long/2addr p1, v0

    .line 14
    iput-wide p1, p0, Lq8/W4;->C0:J

    .line 15
    .line 16
    monitor-exit p0

    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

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
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final i(ILandroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    const/4 p3, 0x1

    .line 2
    if-eq p1, p3, :cond_3

    .line 3
    .line 4
    const/4 p3, 0x2

    .line 5
    if-eq p1, p3, :cond_2

    .line 6
    .line 7
    const/4 p3, 0x3

    .line 8
    if-eq p1, p3, :cond_1

    .line 9
    .line 10
    const/4 p3, 0x4

    .line 11
    if-eq p1, p3, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lq8/V4;->u0:Lcom/apple/android/music/common/R0;

    .line 15
    .line 16
    iget p3, p0, Lq8/V4;->w0:I

    .line 17
    .line 18
    iget-object p0, p0, Lq8/V4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    if-eqz p2, :cond_4

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-interface {p1, p2, v0, p0, p3}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object p1, p0, Lq8/V4;->u0:Lcom/apple/android/music/common/R0;

    .line 33
    .line 34
    iget p3, p0, Lq8/V4;->w0:I

    .line 35
    .line 36
    iget-object p0, p0, Lq8/V4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 37
    .line 38
    if-eqz p1, :cond_4

    .line 39
    .line 40
    if-eqz p2, :cond_4

    .line 41
    .line 42
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-interface {p1, p2, v0, p0, p3}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_2
    iget-object p1, p0, Lq8/V4;->u0:Lcom/apple/android/music/common/R0;

    .line 51
    .line 52
    iget p3, p0, Lq8/V4;->w0:I

    .line 53
    .line 54
    iget-object p0, p0, Lq8/V4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 55
    .line 56
    if-eqz p1, :cond_4

    .line 57
    .line 58
    if-eqz p2, :cond_4

    .line 59
    .line 60
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-interface {p1, p2, v0, p0, p3}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_3
    iget-object p1, p0, Lq8/V4;->u0:Lcom/apple/android/music/common/R0;

    .line 69
    .line 70
    iget p3, p0, Lq8/V4;->w0:I

    .line 71
    .line 72
    iget-object p0, p0, Lq8/V4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 73
    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    if-eqz p2, :cond_4

    .line 77
    .line 78
    invoke-virtual {p2}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    invoke-interface {p1, p2, v0, p0, p3}, Lcom/apple/android/music/common/R0;->e(Landroid/widget/CompoundButton;ZLcom/apple/android/music/model/CollectionItemView;I)V

    .line 83
    .line 84
    .line 85
    :cond_4
    :goto_0
    return-void
.end method

.method public final j0(ILjava/lang/Object;)Z
    .locals 5

    .line 1
    const/16 v0, 0x6a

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
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    invoke-virtual {p0, p1}, Lq8/W4;->s0(Z)V

    .line 13
    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    const/16 v2, 0x5c

    .line 18
    .line 19
    if-ne v2, p1, :cond_1

    .line 20
    .line 21
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    invoke-virtual {p0, v0, p2}, Landroidx/databinding/ViewDataBinding;->n0(ILandroidx/databinding/h;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lq8/V4;->v0:Lcom/apple/android/music/model/CollectionItemView;

    .line 27
    .line 28
    monitor-enter p0

    .line 29
    :try_start_0
    iget-wide p1, p0, Lq8/W4;->C0:J

    .line 30
    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    or-long/2addr p1, v3

    .line 34
    iput-wide p1, p0, Lq8/W4;->C0:J

    .line 35
    .line 36
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 41
    .line 42
    .line 43
    return v1

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    throw p1

    .line 47
    :cond_1
    const/16 v2, 0x100

    .line 48
    .line 49
    if-ne v2, p1, :cond_2

    .line 50
    .line 51
    check-cast p2, Ljava/lang/Boolean;

    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-virtual {p0, p1}, Lq8/W4;->w0(Z)V

    .line 58
    .line 59
    .line 60
    return v1

    .line 61
    :cond_2
    const/16 v2, 0x58

    .line 62
    .line 63
    if-ne v2, p1, :cond_3

    .line 64
    .line 65
    check-cast p2, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 66
    .line 67
    invoke-virtual {p0, p2}, Lq8/W4;->p0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 68
    .line 69
    .line 70
    return v1

    .line 71
    :cond_3
    const/16 v2, 0x96

    .line 72
    .line 73
    if-ne v2, p1, :cond_4

    .line 74
    .line 75
    check-cast p2, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 76
    .line 77
    invoke-virtual {p0, p2}, Lq8/W4;->u0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 78
    .line 79
    .line 80
    return v1

    .line 81
    :cond_4
    const/16 v2, 0x18

    .line 82
    .line 83
    if-ne v2, p1, :cond_5

    .line 84
    .line 85
    check-cast p2, Lcom/apple/android/music/model/PushNotificationSetting;

    .line 86
    .line 87
    invoke-virtual {p0, p2}, Lq8/W4;->o0(Lcom/apple/android/music/model/PushNotificationSetting;)V

    .line 88
    .line 89
    .line 90
    return v1

    .line 91
    :cond_5
    const/16 v2, 0x150

    .line 92
    .line 93
    if-ne v2, p1, :cond_6

    .line 94
    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput p1, p0, Lq8/V4;->w0:I

    .line 102
    .line 103
    monitor-enter p0

    .line 104
    :try_start_2
    iget-wide p1, p0, Lq8/W4;->C0:J

    .line 105
    .line 106
    const-wide/16 v3, 0x40

    .line 107
    .line 108
    or-long/2addr p1, v3

    .line 109
    iput-wide p1, p0, Lq8/W4;->C0:J

    .line 110
    .line 111
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 112
    invoke-virtual {p0, v2}, Landroidx/databinding/a;->notifyPropertyChanged(I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 116
    .line 117
    .line 118
    return v1

    .line 119
    :catchall_1
    move-exception p1

    .line 120
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 121
    throw p1

    .line 122
    :cond_6
    const/16 v2, 0x6b

    .line 123
    .line 124
    if-ne v2, p1, :cond_7

    .line 125
    .line 126
    check-cast p2, Ljava/lang/Boolean;

    .line 127
    .line 128
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    invoke-virtual {p0, p1}, Lq8/W4;->t0(Z)V

    .line 133
    .line 134
    .line 135
    return v1

    .line 136
    :cond_7
    const/16 v2, 0x5f

    .line 137
    .line 138
    if-ne v2, p1, :cond_8

    .line 139
    .line 140
    check-cast p2, Lcom/apple/android/music/common/R0;

    .line 141
    .line 142
    invoke-virtual {p0, p2}, Lq8/W4;->q0(Lcom/apple/android/music/common/R0;)V

    .line 143
    .line 144
    .line 145
    return v1

    .line 146
    :cond_8
    const/16 v2, 0x69

    .line 147
    .line 148
    if-ne v2, p1, :cond_9

    .line 149
    .line 150
    check-cast p2, Ljava/lang/Boolean;

    .line 151
    .line 152
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 153
    .line 154
    .line 155
    move-result p1

    .line 156
    invoke-virtual {p0, p1}, Lq8/W4;->r0(Z)V

    .line 157
    .line 158
    .line 159
    return v1

    .line 160
    :cond_9
    const/16 v2, 0xe8

    .line 161
    .line 162
    if-ne v2, p1, :cond_a

    .line 163
    .line 164
    check-cast p2, Ljava/lang/Boolean;

    .line 165
    .line 166
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    invoke-virtual {p0, p1}, Lq8/W4;->v0(Z)V

    .line 171
    .line 172
    .line 173
    return v1

    .line 174
    :cond_a
    return v0
.end method

.method public final l()V
    .locals 46

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v2, v1, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v4, 0x0

    .line 7
    .line 8
    iput-wide v4, v1, Lq8/W4;->C0:J

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-boolean v0, v1, Lq8/V4;->o0:Z

    .line 12
    .line 13
    iget-boolean v6, v1, Lq8/V4;->q0:Z

    .line 14
    .line 15
    iget-object v7, v1, Lq8/V4;->t0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 16
    .line 17
    iget-object v8, v1, Lq8/V4;->r0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 18
    .line 19
    iget-object v9, v1, Lq8/V4;->s0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 20
    .line 21
    iget-boolean v10, v1, Lq8/V4;->m0:Z

    .line 22
    .line 23
    iget-boolean v11, v1, Lq8/V4;->n0:Z

    .line 24
    .line 25
    iget-boolean v12, v1, Lq8/V4;->p0:Z

    .line 26
    .line 27
    const-wide/16 v13, 0x800

    .line 28
    .line 29
    and-long v15, v2, v13

    .line 30
    .line 31
    cmp-long v15, v15, v4

    .line 32
    .line 33
    if-eqz v15, :cond_3

    .line 34
    .line 35
    if-eqz v15, :cond_1

    .line 36
    .line 37
    invoke-static {}, Lq8/G0;->i()Z

    .line 38
    .line 39
    .line 40
    move-result v15

    .line 41
    if-eqz v15, :cond_0

    .line 42
    .line 43
    const-wide/32 v15, 0x8000000

    .line 44
    .line 45
    .line 46
    :goto_0
    or-long/2addr v2, v15

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    const-wide/32 v15, 0x4000000

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    :goto_1
    and-long v15, v2, v13

    .line 53
    .line 54
    cmp-long v15, v15, v4

    .line 55
    .line 56
    if-eqz v15, :cond_3

    .line 57
    .line 58
    sget-object v15, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 59
    .line 60
    invoke-static {}, Lj8/w;->c()Z

    .line 61
    .line 62
    .line 63
    move-result v15

    .line 64
    if-eqz v15, :cond_2

    .line 65
    .line 66
    const-wide/32 v15, 0x200000

    .line 67
    .line 68
    .line 69
    :goto_2
    or-long/2addr v2, v15

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    const-wide/32 v15, 0x100000

    .line 72
    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_3
    :goto_3
    const-wide/16 v15, 0x804

    .line 76
    .line 77
    and-long v17, v2, v15

    .line 78
    .line 79
    cmp-long v17, v17, v4

    .line 80
    .line 81
    const-wide/32 v18, 0x401000

    .line 82
    .line 83
    .line 84
    const-wide/32 v20, 0x802000

    .line 85
    .line 86
    .line 87
    const/16 v22, 0x0

    .line 88
    .line 89
    if-eqz v17, :cond_8

    .line 90
    .line 91
    if-eqz v17, :cond_4

    .line 92
    .line 93
    if-eqz v6, :cond_5

    .line 94
    .line 95
    or-long v2, v2, v20

    .line 96
    .line 97
    :cond_4
    :goto_4
    move-wide/from16 v23, v4

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_5
    or-long v2, v2, v18

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :goto_5
    const v4, 0x7f06043b

    .line 104
    .line 105
    .line 106
    if-eqz v6, :cond_6

    .line 107
    .line 108
    iget-object v5, v1, Lq8/V4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 109
    .line 110
    move-wide/from16 v25, v13

    .line 111
    .line 112
    const v13, 0x7f0603f2

    .line 113
    .line 114
    .line 115
    invoke-static {v5, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    goto :goto_6

    .line 120
    :cond_6
    move-wide/from16 v25, v13

    .line 121
    .line 122
    iget-object v5, v1, Lq8/V4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 123
    .line 124
    invoke-static {v5, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 125
    .line 126
    .line 127
    move-result v5

    .line 128
    :goto_6
    if-eqz v6, :cond_7

    .line 129
    .line 130
    iget-object v4, v1, Lq8/V4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 131
    .line 132
    const v13, 0x7f06010f

    .line 133
    .line 134
    .line 135
    invoke-static {v4, v13}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    goto :goto_7

    .line 140
    :cond_7
    iget-object v13, v1, Lq8/V4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 141
    .line 142
    invoke-static {v13, v4}, Landroidx/databinding/ViewDataBinding;->p(Landroid/view/View;I)I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    goto :goto_7

    .line 147
    :cond_8
    move-wide/from16 v23, v4

    .line 148
    .line 149
    move-wide/from16 v25, v13

    .line 150
    .line 151
    move/from16 v4, v22

    .line 152
    .line 153
    move v5, v4

    .line 154
    :goto_7
    const-wide/16 v13, 0x80a

    .line 155
    .line 156
    and-long v27, v2, v13

    .line 157
    .line 158
    cmp-long v17, v27, v23

    .line 159
    .line 160
    const-wide/32 v27, 0x2000000

    .line 161
    .line 162
    .line 163
    const/16 v29, 0x1

    .line 164
    .line 165
    if-eqz v17, :cond_b

    .line 166
    .line 167
    if-eqz v7, :cond_9

    .line 168
    .line 169
    move/from16 v30, v29

    .line 170
    .line 171
    goto :goto_8

    .line 172
    :cond_9
    move/from16 v30, v22

    .line 173
    .line 174
    :goto_8
    if-eqz v17, :cond_c

    .line 175
    .line 176
    if-eqz v30, :cond_a

    .line 177
    .line 178
    or-long v2, v2, v27

    .line 179
    .line 180
    goto :goto_9

    .line 181
    :cond_a
    const-wide/32 v31, 0x1000000

    .line 182
    .line 183
    .line 184
    or-long v2, v2, v31

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_b
    move/from16 v30, v22

    .line 188
    .line 189
    :cond_c
    :goto_9
    const-wide/16 v31, 0x890

    .line 190
    .line 191
    and-long v33, v2, v31

    .line 192
    .line 193
    cmp-long v17, v33, v23

    .line 194
    .line 195
    const-wide/32 v33, 0x20000

    .line 196
    .line 197
    .line 198
    if-eqz v17, :cond_f

    .line 199
    .line 200
    if-eqz v8, :cond_d

    .line 201
    .line 202
    move/from16 v35, v29

    .line 203
    .line 204
    goto :goto_a

    .line 205
    :cond_d
    move/from16 v35, v22

    .line 206
    .line 207
    :goto_a
    if-eqz v17, :cond_10

    .line 208
    .line 209
    if-eqz v35, :cond_e

    .line 210
    .line 211
    or-long v2, v2, v33

    .line 212
    .line 213
    goto :goto_b

    .line 214
    :cond_e
    const-wide/32 v36, 0x10000

    .line 215
    .line 216
    .line 217
    or-long v2, v2, v36

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_f
    move/from16 v35, v22

    .line 221
    .line 222
    :cond_10
    :goto_b
    const-wide/16 v36, 0xa20

    .line 223
    .line 224
    and-long v38, v2, v36

    .line 225
    .line 226
    cmp-long v17, v38, v23

    .line 227
    .line 228
    const-wide/32 v38, 0x8000

    .line 229
    .line 230
    .line 231
    if-eqz v17, :cond_13

    .line 232
    .line 233
    if-eqz v9, :cond_11

    .line 234
    .line 235
    goto :goto_c

    .line 236
    :cond_11
    move/from16 v29, v22

    .line 237
    .line 238
    :goto_c
    if-eqz v17, :cond_14

    .line 239
    .line 240
    if-eqz v29, :cond_12

    .line 241
    .line 242
    or-long v2, v2, v38

    .line 243
    .line 244
    goto :goto_d

    .line 245
    :cond_12
    const-wide/16 v40, 0x4000

    .line 246
    .line 247
    or-long v2, v2, v40

    .line 248
    .line 249
    goto :goto_d

    .line 250
    :cond_13
    move/from16 v29, v22

    .line 251
    .line 252
    :cond_14
    :goto_d
    const-wide/16 v40, 0xc04

    .line 253
    .line 254
    and-long v42, v2, v40

    .line 255
    .line 256
    cmp-long v17, v42, v23

    .line 257
    .line 258
    const-wide/32 v42, 0x80000

    .line 259
    .line 260
    .line 261
    if-eqz v17, :cond_16

    .line 262
    .line 263
    if-eqz v17, :cond_16

    .line 264
    .line 265
    if-eqz v12, :cond_15

    .line 266
    .line 267
    or-long v2, v2, v42

    .line 268
    .line 269
    goto :goto_e

    .line 270
    :cond_15
    const-wide/32 v44, 0x40000

    .line 271
    .line 272
    .line 273
    or-long v2, v2, v44

    .line 274
    .line 275
    :cond_16
    :goto_e
    and-long v42, v2, v42

    .line 276
    .line 277
    cmp-long v17, v42, v23

    .line 278
    .line 279
    if-eqz v17, :cond_18

    .line 280
    .line 281
    and-long v42, v2, v15

    .line 282
    .line 283
    cmp-long v17, v42, v23

    .line 284
    .line 285
    if-eqz v17, :cond_18

    .line 286
    .line 287
    if-eqz v6, :cond_17

    .line 288
    .line 289
    or-long v2, v2, v20

    .line 290
    .line 291
    goto :goto_f

    .line 292
    :cond_17
    or-long v2, v2, v18

    .line 293
    .line 294
    :cond_18
    :goto_f
    and-long v17, v2, v38

    .line 295
    .line 296
    cmp-long v17, v17, v23

    .line 297
    .line 298
    const/16 v18, 0x0

    .line 299
    .line 300
    if-eqz v17, :cond_19

    .line 301
    .line 302
    if-eqz v9, :cond_19

    .line 303
    .line 304
    invoke-virtual {v9}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 305
    .line 306
    .line 307
    move-result-object v9

    .line 308
    goto :goto_10

    .line 309
    :cond_19
    move-object/from16 v9, v18

    .line 310
    .line 311
    :goto_10
    and-long v19, v2, v33

    .line 312
    .line 313
    cmp-long v17, v19, v23

    .line 314
    .line 315
    if-eqz v17, :cond_1a

    .line 316
    .line 317
    if-eqz v8, :cond_1a

    .line 318
    .line 319
    invoke-virtual {v8}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    goto :goto_11

    .line 324
    :cond_1a
    move-object/from16 v8, v18

    .line 325
    .line 326
    :goto_11
    and-long v19, v2, v27

    .line 327
    .line 328
    cmp-long v17, v19, v23

    .line 329
    .line 330
    if-eqz v17, :cond_1b

    .line 331
    .line 332
    if-eqz v7, :cond_1b

    .line 333
    .line 334
    invoke-virtual {v7}, Lcom/apple/android/music/model/PushNotificationSetting;->getIsEnabled()Ljava/lang/Boolean;

    .line 335
    .line 336
    .line 337
    move-result-object v18

    .line 338
    :cond_1b
    and-long v19, v2, v36

    .line 339
    .line 340
    cmp-long v7, v19, v23

    .line 341
    .line 342
    if-eqz v7, :cond_1c

    .line 343
    .line 344
    if-eqz v29, :cond_1d

    .line 345
    .line 346
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 347
    .line 348
    .line 349
    move-result v11

    .line 350
    goto :goto_12

    .line 351
    :cond_1c
    move/from16 v11, v22

    .line 352
    .line 353
    :cond_1d
    :goto_12
    and-long v19, v2, v31

    .line 354
    .line 355
    cmp-long v9, v19, v23

    .line 356
    .line 357
    if-eqz v9, :cond_1e

    .line 358
    .line 359
    if-eqz v35, :cond_1f

    .line 360
    .line 361
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 362
    .line 363
    .line 364
    move-result v10

    .line 365
    goto :goto_13

    .line 366
    :cond_1e
    move/from16 v10, v22

    .line 367
    .line 368
    :cond_1f
    :goto_13
    and-long v19, v2, v40

    .line 369
    .line 370
    cmp-long v8, v19, v23

    .line 371
    .line 372
    if-eqz v8, :cond_20

    .line 373
    .line 374
    if-eqz v12, :cond_20

    .line 375
    .line 376
    goto :goto_14

    .line 377
    :cond_20
    move/from16 v6, v22

    .line 378
    .line 379
    :goto_14
    and-long/2addr v13, v2

    .line 380
    cmp-long v13, v13, v23

    .line 381
    .line 382
    if-eqz v13, :cond_21

    .line 383
    .line 384
    if-eqz v30, :cond_22

    .line 385
    .line 386
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    .line 387
    .line 388
    .line 389
    move-result v0

    .line 390
    goto :goto_15

    .line 391
    :cond_21
    move/from16 v0, v22

    .line 392
    .line 393
    :cond_22
    :goto_15
    and-long v17, v2, v25

    .line 394
    .line 395
    cmp-long v14, v17, v23

    .line 396
    .line 397
    if-eqz v14, :cond_2a

    .line 398
    .line 399
    iget-object v14, v1, Lq8/V4;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 400
    .line 401
    sget-object v17, Lq8/G0;->a:Ljava/text/DateFormat;

    .line 402
    .line 403
    invoke-static {}, Lj8/w;->c()Z

    .line 404
    .line 405
    .line 406
    move-result v17

    .line 407
    const/16 v18, 0x8

    .line 408
    .line 409
    move-wide/from16 v19, v15

    .line 410
    .line 411
    if-eqz v17, :cond_23

    .line 412
    .line 413
    move/from16 v15, v22

    .line 414
    .line 415
    goto :goto_16

    .line 416
    :cond_23
    move/from16 v15, v18

    .line 417
    .line 418
    :goto_16
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 419
    .line 420
    .line 421
    iget-object v14, v1, Lq8/V4;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 422
    .line 423
    invoke-static {}, Lj8/w;->c()Z

    .line 424
    .line 425
    .line 426
    move-result v15

    .line 427
    if-eqz v15, :cond_24

    .line 428
    .line 429
    move/from16 v15, v22

    .line 430
    .line 431
    goto :goto_17

    .line 432
    :cond_24
    move/from16 v15, v18

    .line 433
    .line 434
    :goto_17
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 435
    .line 436
    .line 437
    iget-object v14, v1, Lq8/V4;->b0:Landroid/view/View;

    .line 438
    .line 439
    invoke-static {}, Lj8/w;->c()Z

    .line 440
    .line 441
    .line 442
    move-result v15

    .line 443
    if-eqz v15, :cond_25

    .line 444
    .line 445
    move/from16 v15, v22

    .line 446
    .line 447
    goto :goto_18

    .line 448
    :cond_25
    move/from16 v15, v18

    .line 449
    .line 450
    :goto_18
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 451
    .line 452
    .line 453
    iget-object v14, v1, Lq8/V4;->d0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 454
    .line 455
    invoke-static {}, Lq8/G0;->i()Z

    .line 456
    .line 457
    .line 458
    move-result v15

    .line 459
    if-eqz v15, :cond_26

    .line 460
    .line 461
    move/from16 v15, v22

    .line 462
    .line 463
    goto :goto_19

    .line 464
    :cond_26
    move/from16 v15, v18

    .line 465
    .line 466
    :goto_19
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 467
    .line 468
    .line 469
    iget-object v14, v1, Lq8/V4;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 470
    .line 471
    invoke-static {}, Lq8/G0;->i()Z

    .line 472
    .line 473
    .line 474
    move-result v15

    .line 475
    if-eqz v15, :cond_27

    .line 476
    .line 477
    move/from16 v15, v22

    .line 478
    .line 479
    goto :goto_1a

    .line 480
    :cond_27
    move/from16 v15, v18

    .line 481
    .line 482
    :goto_1a
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 483
    .line 484
    .line 485
    iget-object v14, v1, Lq8/V4;->i0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 486
    .line 487
    invoke-static {}, Lq8/G0;->i()Z

    .line 488
    .line 489
    .line 490
    move-result v15

    .line 491
    if-eqz v15, :cond_28

    .line 492
    .line 493
    move/from16 v15, v22

    .line 494
    .line 495
    goto :goto_1b

    .line 496
    :cond_28
    move/from16 v15, v18

    .line 497
    .line 498
    :goto_1b
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 499
    .line 500
    .line 501
    iget-object v14, v1, Lq8/V4;->i0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 502
    .line 503
    iget-object v15, v1, Lq8/W4;->y0:LU8/a;

    .line 504
    .line 505
    invoke-virtual {v14, v15}, Lcom/apple/android/music/common/views/CustomSwitch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 506
    .line 507
    .line 508
    iget-object v14, v1, Lq8/V4;->j0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 509
    .line 510
    iget-object v15, v1, Lq8/W4;->z0:LU8/a;

    .line 511
    .line 512
    invoke-virtual {v14, v15}, Lcom/apple/android/music/common/views/CustomSwitch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 513
    .line 514
    .line 515
    iget-object v14, v1, Lq8/V4;->k0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 516
    .line 517
    invoke-static {}, Lj8/w;->c()Z

    .line 518
    .line 519
    .line 520
    move-result v15

    .line 521
    if-eqz v15, :cond_29

    .line 522
    .line 523
    move/from16 v15, v22

    .line 524
    .line 525
    goto :goto_1c

    .line 526
    :cond_29
    move/from16 v15, v18

    .line 527
    .line 528
    :goto_1c
    invoke-virtual {v14, v15}, Landroid/view/View;->setVisibility(I)V

    .line 529
    .line 530
    .line 531
    iget-object v14, v1, Lq8/V4;->k0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 532
    .line 533
    iget-object v15, v1, Lq8/W4;->A0:LU8/a;

    .line 534
    .line 535
    invoke-virtual {v14, v15}, Lcom/apple/android/music/common/views/CustomSwitch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 536
    .line 537
    .line 538
    iget-object v14, v1, Lq8/V4;->l0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 539
    .line 540
    iget-object v15, v1, Lq8/W4;->B0:LU8/a;

    .line 541
    .line 542
    invoke-virtual {v14, v15}, Lcom/apple/android/music/common/views/CustomSwitch;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 543
    .line 544
    .line 545
    goto :goto_1d

    .line 546
    :cond_2a
    move-wide/from16 v19, v15

    .line 547
    .line 548
    :goto_1d
    and-long v14, v2, v19

    .line 549
    .line 550
    cmp-long v14, v14, v23

    .line 551
    .line 552
    if-eqz v14, :cond_2b

    .line 553
    .line 554
    iget-object v14, v1, Lq8/V4;->g0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 555
    .line 556
    invoke-virtual {v14, v5}, Landroid/widget/TextView;->setTextColor(I)V

    .line 557
    .line 558
    .line 559
    iget-object v5, v1, Lq8/V4;->h0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 560
    .line 561
    invoke-virtual {v5, v4}, Landroid/widget/TextView;->setTextColor(I)V

    .line 562
    .line 563
    .line 564
    :cond_2b
    if-eqz v7, :cond_2c

    .line 565
    .line 566
    iget-object v4, v1, Lq8/V4;->j0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 567
    .line 568
    invoke-static {v4, v11}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 569
    .line 570
    .line 571
    :cond_2c
    const-wide/16 v4, 0xc00

    .line 572
    .line 573
    and-long/2addr v2, v4

    .line 574
    cmp-long v2, v2, v23

    .line 575
    .line 576
    if-eqz v2, :cond_2d

    .line 577
    .line 578
    iget-object v2, v1, Lq8/V4;->j0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 579
    .line 580
    invoke-virtual {v2, v12}, Landroid/view/View;->setEnabled(Z)V

    .line 581
    .line 582
    .line 583
    :cond_2d
    if-eqz v13, :cond_2e

    .line 584
    .line 585
    iget-object v2, v1, Lq8/V4;->k0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 586
    .line 587
    invoke-static {v2, v0}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 588
    .line 589
    .line 590
    :cond_2e
    if-eqz v9, :cond_2f

    .line 591
    .line 592
    iget-object v0, v1, Lq8/V4;->l0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 593
    .line 594
    invoke-static {v0, v10}, LI2/a;->a(Landroid/widget/CompoundButton;Z)V

    .line 595
    .line 596
    .line 597
    :cond_2f
    if-eqz v8, :cond_30

    .line 598
    .line 599
    iget-object v0, v1, Lq8/V4;->l0:Lcom/apple/android/music/common/views/CustomSwitch;

    .line 600
    .line 601
    invoke-virtual {v0, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 602
    .line 603
    .line 604
    :cond_30
    return-void

    .line 605
    :catchall_0
    move-exception v0

    .line 606
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 607
    throw v0
.end method

.method public final o0(Lcom/apple/android/music/model/PushNotificationSetting;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V4;->s0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x20

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x18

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

.method public final p0(Lcom/apple/android/music/model/PushNotificationSetting;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V4;->t0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x8

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x58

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

.method public final q0(Lcom/apple/android/music/common/R0;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V4;->u0:Lcom/apple/android/music/common/R0;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x100

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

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

.method public final r0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/V4;->n0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x200

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x69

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
    iput-boolean p1, p0, Lq8/V4;->o0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x2

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6a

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
    iput-boolean p1, p0, Lq8/V4;->m0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x80

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x6b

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

.method public final u0(Lcom/apple/android/music/model/PushNotificationSetting;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq8/V4;->r0:Lcom/apple/android/music/model/PushNotificationSetting;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x10

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x96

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
    iget-wide v0, p0, Lq8/W4;->C0:J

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

.method public final v0(Z)V
    .locals 4

    .line 1
    iput-boolean p1, p0, Lq8/V4;->p0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x400

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0xe8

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
    iput-boolean p1, p0, Lq8/V4;->q0:Z

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-wide v0, p0, Lq8/W4;->C0:J

    .line 5
    .line 6
    const-wide/16 v2, 0x4

    .line 7
    .line 8
    or-long/2addr v0, v2

    .line 9
    iput-wide v0, p0, Lq8/W4;->C0:J

    .line 10
    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    const/16 p1, 0x100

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
    const-wide/16 v0, 0x800

    .line 3
    .line 4
    :try_start_0
    iput-wide v0, p0, Lq8/W4;->C0:J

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

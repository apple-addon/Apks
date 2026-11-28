.class public final Lׅ/t61;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/gm;
.implements Lׅ/yb;
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A:Landroid/content/Context;

.field public B:I

.field public C:Lׅ/q61;

.field public H:Landroid/view/View;

.field public K:F

.field public O:F

.field public P:Lcom/auris/widget/base/NonOverlappingView;

.field public final X:Lcom/auris/widget/base/MenuPlaceholderLayout;

.field public a:Lׅ/r40;

.field public b:[I

.field public c:Lcom/auris/widget/MsgBus;

.field public d:Landroid/view/ViewGroup;

.field public final e:[I

.field public f:Lcom/auris/widget/StateBus;

.field public g:Lcom/auris/widget/base/InvisibleView;

.field public h:Landroid/view/ViewGroup$LayoutParams;

.field public final i:Lׅ/r90;

.field public final j:Lׅ/r61;

.field public final k:Lׅ/yf0;

.field public final l:Lׅ/X;

.field public o:Lcom/auris/widget/base/LoadableBehavior;

.field public p:Lׅ/xd;

.field public final x:I

.field public y:F

.field public О:I

.field public Р:I

.field public С:Lׅ/ac;

.field public о:F

.field public р:Ljava/lang/Object;

.field public с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auris/widget/base/MenuPlaceholderLayout;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lׅ/t61;->B:I

    .line 6
    .line 7
    sget-object v1, Lcom/auris/widget/MsgBus;->В:Lׅ/wx0;

    .line 8
    .line 9
    iput-object v1, p0, Lׅ/t61;->c:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    new-array v1, v1, [I

    .line 13
    .line 14
    iput-object v1, p0, Lׅ/t61;->e:[I

    .line 15
    .line 16
    new-instance v1, Lׅ/r90;

    .line 17
    .line 18
    invoke-direct {v1}, Lׅ/r90;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lׅ/t61;->i:Lׅ/r90;

    .line 22
    .line 23
    new-instance v1, Lׅ/r61;

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    invoke-direct {v1, p0, v2}, Lׅ/r61;-><init>(Lcom/auris/widget/MsgBusSubscriber;I)V

    .line 27
    .line 28
    .line 29
    iput-object v1, p0, Lׅ/t61;->j:Lׅ/r61;

    .line 30
    .line 31
    new-instance v1, Lׅ/yf0;

    .line 32
    .line 33
    const/16 v2, 0x17

    .line 34
    .line 35
    invoke-direct {v1, v2, p0}, Lׅ/yf0;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lׅ/t61;->k:Lׅ/yf0;

    .line 39
    .line 40
    new-instance v1, Lׅ/X;

    .line 41
    .line 42
    const/16 v2, 0x8

    .line 43
    .line 44
    invoke-direct {v1, v2, p0}, Lׅ/X;-><init>(ILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iput-object v1, p0, Lׅ/t61;->l:Lׅ/X;

    .line 48
    .line 49
    iput-object p1, p0, Lׅ/t61;->A:Landroid/content/Context;

    .line 50
    .line 51
    iput-object p2, p0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 52
    .line 53
    if-eqz p3, :cond_0

    .line 54
    .line 55
    sget-object p2, Lׅ/wa1;->g0:[I

    .line 56
    .line 57
    invoke-virtual {p1, p3, p2, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    const/high16 p2, -0x1000000

    .line 62
    .line 63
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    iput p2, p0, Lׅ/t61;->x:I

    .line 68
    .line 69
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 70
    .line 71
    .line 72
    :cond_0
    return-void
.end method


# virtual methods
.method public final B(Z)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lׅ/t61;->B:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    if-eq v1, v4, :cond_0

    .line 11
    .line 12
    if-eq v1, v3, :cond_0

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_0
    iget-object v1, v0, Lׅ/t61;->H:Landroid/view/View;

    .line 17
    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_1
    iget-object v2, v0, Lׅ/t61;->р:Ljava/lang/Object;

    .line 23
    .line 24
    if-nez v2, :cond_2

    .line 25
    .line 26
    goto/16 :goto_5

    .line 27
    .line 28
    :cond_2
    iget-object v5, v0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 29
    .line 30
    iget-object v5, v5, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 31
    .line 32
    if-eqz p1, :cond_3

    .line 33
    .line 34
    iget-object v6, v0, Lׅ/t61;->p:Lׅ/xd;

    .line 35
    .line 36
    if-eqz v6, :cond_3

    .line 37
    .line 38
    iget v7, v6, Lׅ/xd;->B:I

    .line 39
    .line 40
    packed-switch v7, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    const/4 v6, 0x1

    .line 44
    goto :goto_0

    .line 45
    :pswitch_0
    iget-object v6, v6, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 46
    .line 47
    check-cast v6, Lcom/auris/widget/base/В;

    .line 48
    .line 49
    invoke-virtual {v6, v2}, Lcom/auris/widget/base/В;->t1(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    :goto_0
    if-nez v6, :cond_3

    .line 54
    .line 55
    goto/16 :goto_5

    .line 56
    .line 57
    :cond_3
    iget v6, v0, Lׅ/t61;->B:I

    .line 58
    .line 59
    iget-object v7, v0, Lׅ/t61;->l:Lׅ/X;

    .line 60
    .line 61
    const/4 v8, 0x0

    .line 62
    if-ne v6, v3, :cond_4

    .line 63
    .line 64
    if-nez p1, :cond_10

    .line 65
    .line 66
    invoke-virtual {v5, v4, v8, v7}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_4
    if-ne v6, v4, :cond_5

    .line 71
    .line 72
    iget-object v6, v0, Lׅ/t61;->k:Lׅ/yf0;

    .line 73
    .line 74
    invoke-virtual {v5, v4, v8, v6}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 75
    .line 76
    .line 77
    :cond_5
    iget-object v6, v0, Lׅ/t61;->p:Lׅ/xd;

    .line 78
    .line 79
    if-eqz v6, :cond_8

    .line 80
    .line 81
    iget v9, v6, Lׅ/xd;->B:I

    .line 82
    .line 83
    packed-switch v9, :pswitch_data_1

    .line 84
    .line 85
    .line 86
    goto :goto_2

    .line 87
    :pswitch_1
    iget-object v6, v6, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 88
    .line 89
    check-cast v6, Lcom/auris/widget/base/В;

    .line 90
    .line 91
    move-object v9, v2

    .line 92
    check-cast v9, Lׅ/yd;

    .line 93
    .line 94
    iget-object v10, v9, Lׅ/yd;->B:Lׅ/yn1;

    .line 95
    .line 96
    if-eqz v10, :cond_8

    .line 97
    .line 98
    check-cast v10, Lׅ/do1;

    .line 99
    .line 100
    iget v10, v10, Lׅ/do1;->X:I

    .line 101
    .line 102
    iget v9, v9, Lׅ/yd;->х:I

    .line 103
    .line 104
    if-eq v10, v9, :cond_8

    .line 105
    .line 106
    const v9, 0x7f0d0133

    .line 107
    .line 108
    .line 109
    if-nez v10, :cond_6

    .line 110
    .line 111
    const v10, 0x7f0d0133

    .line 112
    .line 113
    .line 114
    :cond_6
    invoke-virtual {v1, v10}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v10

    .line 118
    check-cast v10, Lׅ/zn1;

    .line 119
    .line 120
    if-eqz v10, :cond_8

    .line 121
    .line 122
    iget v11, v10, Lׅ/zn1;->X:I

    .line 123
    .line 124
    if-eqz v11, :cond_8

    .line 125
    .line 126
    iget v10, v10, Lׅ/zn1;->A:I

    .line 127
    .line 128
    const/high16 v11, 0x2000000

    .line 129
    .line 130
    and-int/2addr v10, v11

    .line 131
    if-nez v10, :cond_8

    .line 132
    .line 133
    invoke-virtual {v6}, Lcom/auris/widget/base/В;->w1()Lׅ/t61;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    iget v6, v6, Lׅ/t61;->О:I

    .line 138
    .line 139
    if-nez v6, :cond_7

    .line 140
    .line 141
    goto :goto_1

    .line 142
    :cond_7
    move v9, v6

    .line 143
    :goto_1
    invoke-virtual {v1, v9}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Lׅ/zn1;

    .line 148
    .line 149
    const/4 v9, 0x4

    .line 150
    invoke-virtual {v6, v9}, Lׅ/zn1;->А(I)V

    .line 151
    .line 152
    .line 153
    :cond_8
    :goto_2
    iget-object v6, v0, Lׅ/t61;->a:Lׅ/r40;

    .line 154
    .line 155
    const/4 v9, 0x0

    .line 156
    if-eqz v6, :cond_b

    .line 157
    .line 158
    iget-object v10, v0, Lׅ/t61;->b:[I

    .line 159
    .line 160
    if-nez v10, :cond_9

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_9
    iget-object v11, v0, Lׅ/t61;->d:Landroid/view/ViewGroup;

    .line 164
    .line 165
    if-nez v11, :cond_a

    .line 166
    .line 167
    goto :goto_3

    .line 168
    :cond_a
    sget-object v12, Lׅ/rx1;->х:[I

    .line 169
    .line 170
    invoke-static {v11, v12}, Lcom/auris/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 171
    .line 172
    .line 173
    iget-object v11, v0, Lׅ/t61;->e:[I

    .line 174
    .line 175
    aget v13, v11, v9

    .line 176
    .line 177
    aget v14, v12, v9

    .line 178
    .line 179
    aget v15, v10, v9

    .line 180
    .line 181
    sub-int/2addr v14, v15

    .line 182
    add-int/2addr v14, v13

    .line 183
    iput v14, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 184
    .line 185
    aget v11, v11, v4

    .line 186
    .line 187
    aget v12, v12, v4

    .line 188
    .line 189
    aget v10, v10, v4

    .line 190
    .line 191
    sub-int/2addr v12, v10

    .line 192
    add-int/2addr v12, v11

    .line 193
    iput v12, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 194
    .line 195
    :cond_b
    :goto_3
    iget v6, v0, Lׅ/t61;->О:I

    .line 196
    .line 197
    invoke-virtual {v5, v6, v9}, Lׅ/do1;->р(IZ)Z

    .line 198
    .line 199
    .line 200
    move-result v6

    .line 201
    if-eqz v6, :cond_10

    .line 202
    .line 203
    iput v3, v0, Lׅ/t61;->B:I

    .line 204
    .line 205
    iget v3, v0, Lׅ/t61;->K:F

    .line 206
    .line 207
    instance-of v6, v1, Lׅ/m61;

    .line 208
    .line 209
    if-eqz v6, :cond_c

    .line 210
    .line 211
    check-cast v1, Lׅ/m61;

    .line 212
    .line 213
    const/high16 v6, 0x447a0000    # 1000.0f

    .line 214
    .line 215
    mul-float v6, v6, v3

    .line 216
    .line 217
    const/high16 v10, 0x3f000000    # 0.5f

    .line 218
    .line 219
    add-float/2addr v6, v10

    .line 220
    float-to-int v6, v6

    .line 221
    invoke-interface {v1, v6}, Lׅ/m61;->О(I)V

    .line 222
    .line 223
    .line 224
    :cond_c
    iget-object v1, v0, Lׅ/t61;->p:Lׅ/xd;

    .line 225
    .line 226
    if-eqz v1, :cond_d

    .line 227
    .line 228
    iget v6, v1, Lׅ/xd;->B:I

    .line 229
    .line 230
    packed-switch v6, :pswitch_data_2

    .line 231
    .line 232
    .line 233
    goto :goto_4

    .line 234
    :pswitch_2
    iget-object v1, v1, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 235
    .line 236
    check-cast v1, Lcom/auris/widget/base/В;

    .line 237
    .line 238
    const/4 v6, 0x1

    .line 239
    iput-boolean v6, v1, Lcom/auris/widget/base/В;->b0:Z

    .line 240
    .line 241
    check-cast v2, Lׅ/yd;

    .line 242
    .line 243
    :cond_d
    :goto_4
    iget v1, v0, Lׅ/t61;->B:I

    .line 244
    .line 245
    if-ne v1, v4, :cond_e

    .line 246
    .line 247
    const/4 v9, 0x1

    .line 248
    :cond_e
    xor-int/lit8 v1, v9, 0x1

    .line 249
    .line 250
    if-eqz p1, :cond_f

    .line 251
    .line 252
    add-float/2addr v8, v3

    .line 253
    :cond_f
    invoke-virtual {v5, v1, v8, v7}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 254
    .line 255
    .line 256
    :cond_10
    :goto_5
    return-void

    .line 257
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch

    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_2
    .end packed-switch
.end method

.method public final I0(Landroid/view/View;)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t61;->H:Landroid/view/View;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lׅ/q61;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, p0, v1}, Lׅ/q61;-><init>(Lׅ/t61;I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 24
    .line 25
    const-wide/16 v1, 0x32

    .line 26
    .line 27
    iget-object v3, p0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 28
    .line 29
    invoke-virtual {v3, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lׅ/t61;->p:Lׅ/xd;

    .line 33
    .line 34
    iget v1, p0, Lׅ/t61;->B:I

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-interface {v0, p1}, Lׅ/gm;->I0(Landroid/view/View;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 48
    return p1
.end method

.method public final synthetic T(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic V(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic g0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/t61;->H:Landroid/view/View;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->isClickable()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    new-instance v0, Lׅ/q61;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-direct {v0, p0, v1}, Lׅ/q61;-><init>(Lׅ/t61;I)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 22
    .line 23
    :cond_0
    iget-object v0, p0, Lׅ/t61;->C:Lׅ/q61;

    .line 24
    .line 25
    const-wide/16 v1, 0x32

    .line 26
    .line 27
    iget-object v3, p0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 28
    .line 29
    invoke-virtual {v3, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v0, p0, Lׅ/t61;->p:Lׅ/xd;

    .line 33
    .line 34
    iget v1, p0, Lׅ/t61;->B:I

    .line 35
    .line 36
    const/4 v2, 0x2

    .line 37
    if-ne v1, v2, :cond_3

    .line 38
    .line 39
    if-nez v0, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-interface {v0, p1}, Lׅ/gm;->l(Landroid/view/View;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    return p1

    .line 47
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 48
    return p1
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d005a

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_1

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    if-ne p3, p1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-virtual {p0, p1}, Lׅ/t61;->B(Z)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    const p1, 0x7f0d03bb

    .line 16
    .line 17
    .line 18
    if-ne p2, p1, :cond_2

    .line 19
    .line 20
    iget p1, p0, Lׅ/t61;->B:I

    .line 21
    .line 22
    const/4 p2, 0x2

    .line 23
    if-ne p1, p2, :cond_2

    .line 24
    .line 25
    iget-object p1, p0, Lׅ/t61;->H:Landroid/view/View;

    .line 26
    .line 27
    if-eqz p1, :cond_2

    .line 28
    .line 29
    new-instance p2, Lׅ/q61;

    .line 30
    .line 31
    const/4 p3, 0x1

    .line 32
    invoke-direct {p2, p0, p3}, Lׅ/q61;-><init>(Lׅ/t61;I)V

    .line 33
    .line 34
    .line 35
    const-wide/16 p3, 0x0

    .line 36
    .line 37
    invoke-virtual {p1, p2, p3, p4}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public final r0()Z
    .locals 3

    .line 1
    iget v0, p0, Lׅ/t61;->B:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    if-ne v0, v2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0

    .line 12
    :cond_1
    :goto_0
    invoke-virtual {p0, v2}, Lׅ/t61;->B(Z)V

    .line 13
    .line 14
    .line 15
    return v2
.end method

.method public final А(Landroid/view/View;IIIZZFFLjava/lang/Object;Lׅ/xd;)Z
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v12, p10

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/t61;->В()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v13, 0x0

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    return v13

    .line 15
    :cond_0
    iget-object v14, v0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 16
    .line 17
    iget-object v2, v14, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 18
    .line 19
    invoke-static/range {p7 .. p7}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    iput v3, v0, Lׅ/t61;->y:F

    .line 24
    .line 25
    invoke-static/range {p8 .. p8}, Lcom/auris/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    iput v3, v0, Lׅ/t61;->K:F

    .line 30
    .line 31
    move/from16 v3, p2

    .line 32
    .line 33
    iput v3, v0, Lׅ/t61;->О:I

    .line 34
    .line 35
    new-instance v15, Lcom/auris/widget/base/NonOverlappingView;

    .line 36
    .line 37
    iget-object v3, v0, Lׅ/t61;->A:Landroid/content/Context;

    .line 38
    .line 39
    invoke-direct {v15, v3}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    iget v4, v0, Lׅ/t61;->x:I

    .line 43
    .line 44
    invoke-virtual {v15, v4}, Landroid/view/View;->setBackgroundColor(I)V

    .line 45
    .line 46
    .line 47
    const/4 v4, 0x2

    .line 48
    invoke-virtual {v15, v4}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 49
    .line 50
    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-virtual {v15, v4, v5}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 53
    .line 54
    .line 55
    const/4 v6, 0x1

    .line 56
    invoke-virtual {v15, v6}, Landroid/view/View;->setClickable(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v15, v13}, Landroid/view/View;->setFocusable(Z)V

    .line 60
    .line 61
    .line 62
    iget-object v7, v0, Lׅ/t61;->j:Lׅ/r61;

    .line 63
    .line 64
    invoke-virtual {v15, v7}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 65
    .line 66
    .line 67
    const/16 v7, 0x8

    .line 68
    .line 69
    invoke-virtual {v15, v7}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    const/4 v7, -0x1

    .line 73
    invoke-virtual {v14, v15, v7, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 74
    .line 75
    .line 76
    move-object v8, v3

    .line 77
    new-instance v3, Lׅ/zn1;

    .line 78
    .line 79
    invoke-direct {v3, v15, v6}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, v13}, Lׅ/zn1;->А(I)V

    .line 83
    .line 84
    .line 85
    move-object v9, v5

    .line 86
    iget v5, v0, Lׅ/t61;->О:I

    .line 87
    .line 88
    move-object/from16 v16, v8

    .line 89
    .line 90
    const/4 v8, 0x0

    .line 91
    move-object/from16 v17, v9

    .line 92
    .line 93
    const/4 v9, 0x0

    .line 94
    const/16 v18, 0x1

    .line 95
    .line 96
    const/4 v6, 0x0

    .line 97
    const/16 v19, -0x1

    .line 98
    .line 99
    const/4 v7, 0x0

    .line 100
    move/from16 v4, p3

    .line 101
    .line 102
    move-object/from16 p2, v15

    .line 103
    .line 104
    move-object/from16 v10, v16

    .line 105
    .line 106
    const/4 v13, 0x2

    .line 107
    const/4 v15, 0x1

    .line 108
    const/16 v16, 0x0

    .line 109
    .line 110
    invoke-virtual/range {v2 .. v9}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    check-cast v3, Landroid/view/ViewGroup;

    .line 118
    .line 119
    const/4 v4, 0x0

    .line 120
    if-eqz v3, :cond_8

    .line 121
    .line 122
    if-eq v3, v14, :cond_8

    .line 123
    .line 124
    iget-object v5, v0, Lׅ/t61;->e:[I

    .line 125
    .line 126
    invoke-static {v1, v5}, Lcom/auris/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 127
    .line 128
    .line 129
    sget-object v6, Lׅ/rx1;->х:[I

    .line 130
    .line 131
    invoke-virtual {v14, v6}, Landroid/view/View;->getLocationInWindow([I)V

    .line 132
    .line 133
    .line 134
    aget v7, v5, v16

    .line 135
    .line 136
    aget v8, v6, v16

    .line 137
    .line 138
    sub-int/2addr v7, v8

    .line 139
    aput v7, v5, v16

    .line 140
    .line 141
    aget v7, v5, v15

    .line 142
    .line 143
    aget v6, v6, v15

    .line 144
    .line 145
    sub-int/2addr v7, v6

    .line 146
    aput v7, v5, v15

    .line 147
    .line 148
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    sget-object v9, Lׅ/rx1;->Х:[F

    .line 167
    .line 168
    array-length v4, v9

    .line 169
    if-lt v4, v13, :cond_7

    .line 170
    .line 171
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    aput v4, v9, v16

    .line 176
    .line 177
    invoke-virtual {v1}, Landroid/view/View;->getScaleY()F

    .line 178
    .line 179
    .line 180
    move-result v4

    .line 181
    aput v4, v9, v15

    .line 182
    .line 183
    invoke-virtual {v1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 184
    .line 185
    .line 186
    move-result v4

    .line 187
    if-nez v4, :cond_2

    .line 188
    .line 189
    const/16 v18, 0x1

    .line 190
    .line 191
    :cond_1
    move-object v4, v6

    .line 192
    goto :goto_1

    .line 193
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    const/16 v18, 0x1

    .line 198
    .line 199
    :goto_0
    instance-of v15, v4, Landroid/view/View;

    .line 200
    .line 201
    if-eqz v15, :cond_1

    .line 202
    .line 203
    check-cast v4, Landroid/view/View;

    .line 204
    .line 205
    aget v15, v9, v16

    .line 206
    .line 207
    invoke-virtual {v4}, Landroid/view/View;->getScaleX()F

    .line 208
    .line 209
    .line 210
    move-result v19

    .line 211
    mul-float v19, v19, v15

    .line 212
    .line 213
    aput v19, v9, v16

    .line 214
    .line 215
    aget v15, v9, v18

    .line 216
    .line 217
    invoke-virtual {v4}, Landroid/view/View;->getScaleY()F

    .line 218
    .line 219
    .line 220
    move-result v19

    .line 221
    mul-float v19, v19, v15

    .line 222
    .line 223
    aput v19, v9, v18

    .line 224
    .line 225
    invoke-virtual {v4}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 226
    .line 227
    .line 228
    move-result-object v4

    .line 229
    goto :goto_0

    .line 230
    :goto_1
    new-instance v6, Lׅ/r40;

    .line 231
    .line 232
    invoke-direct {v6, v7, v8}, Lׅ/r40;-><init>(II)V

    .line 233
    .line 234
    .line 235
    aget v7, v5, v16

    .line 236
    .line 237
    iput v7, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 238
    .line 239
    aget v5, v5, v18

    .line 240
    .line 241
    iput v5, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 242
    .line 243
    if-eqz p5, :cond_4

    .line 244
    .line 245
    iput-object v6, v0, Lׅ/t61;->a:Lׅ/r40;

    .line 246
    .line 247
    iget-object v5, v0, Lׅ/t61;->b:[I

    .line 248
    .line 249
    if-nez v5, :cond_3

    .line 250
    .line 251
    new-array v5, v13, [I

    .line 252
    .line 253
    iput-object v5, v0, Lׅ/t61;->b:[I

    .line 254
    .line 255
    :cond_3
    invoke-static {v3, v5}, Lcom/auris/utils/AUtils;->f(Landroid/view/View;[I)V

    .line 256
    .line 257
    .line 258
    iput-object v3, v0, Lׅ/t61;->d:Landroid/view/ViewGroup;

    .line 259
    .line 260
    :cond_4
    move-object v5, v3

    .line 261
    new-instance v3, Lׅ/zn1;

    .line 262
    .line 263
    const/4 v15, 0x1

    .line 264
    invoke-direct {v3, v1, v15}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 265
    .line 266
    .line 267
    invoke-virtual {v3, v15}, Lׅ/zn1;->В(I)V

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/view/View;->getElevation()F

    .line 271
    .line 272
    .line 273
    move-result v7

    .line 274
    iput v7, v3, Lׅ/zn1;->C:F

    .line 275
    .line 276
    iget v7, v3, Lׅ/zn1;->A:I

    .line 277
    .line 278
    const v8, 0x8000

    .line 279
    .line 280
    .line 281
    or-int/2addr v8, v7

    .line 282
    iput v8, v3, Lׅ/zn1;->A:I

    .line 283
    .line 284
    aget v8, v9, v16

    .line 285
    .line 286
    iput v8, v3, Lׅ/zn1;->Р:F

    .line 287
    .line 288
    const v8, 0x8400

    .line 289
    .line 290
    .line 291
    or-int/2addr v7, v8

    .line 292
    iput v7, v3, Lׅ/zn1;->A:I

    .line 293
    .line 294
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 295
    .line 296
    .line 297
    move-result v7

    .line 298
    iput v7, v3, Lׅ/zn1;->K:F

    .line 299
    .line 300
    iget v7, v3, Lׅ/zn1;->A:I

    .line 301
    .line 302
    or-int/lit16 v7, v7, 0x100

    .line 303
    .line 304
    iput v7, v3, Lׅ/zn1;->A:I

    .line 305
    .line 306
    move-object v7, v4

    .line 307
    iget v4, v0, Lׅ/t61;->О:I

    .line 308
    .line 309
    const/4 v8, 0x0

    .line 310
    move-object v13, v9

    .line 311
    const/4 v9, 0x0

    .line 312
    move-object v15, v5

    .line 313
    const/4 v5, 0x0

    .line 314
    move-object/from16 v19, v7

    .line 315
    .line 316
    const/4 v7, 0x0

    .line 317
    move-object/from16 v11, v19

    .line 318
    .line 319
    move-object/from16 v19, v13

    .line 320
    .line 321
    move/from16 v13, p3

    .line 322
    .line 323
    invoke-virtual/range {v2 .. v9}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 324
    .line 325
    .line 326
    invoke-static {v1}, Lׅ/t72;->х(Landroid/view/View;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v15, v1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v15}, Landroid/view/View;->invalidate()V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 336
    .line 337
    .line 338
    move-result v3

    .line 339
    iput v3, v0, Lׅ/t61;->O:F

    .line 340
    .line 341
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 342
    .line 343
    .line 344
    move-result v3

    .line 345
    iput v3, v0, Lׅ/t61;->о:F

    .line 346
    .line 347
    aget v3, v19, v16

    .line 348
    .line 349
    invoke-virtual {v1, v3}, Landroid/view/View;->setScaleX(F)V

    .line 350
    .line 351
    .line 352
    const/16 v18, 0x1

    .line 353
    .line 354
    aget v3, v19, v18

    .line 355
    .line 356
    invoke-virtual {v1, v3}, Landroid/view/View;->setScaleY(F)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v14, v1, v6}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 360
    .line 361
    .line 362
    if-eqz p6, :cond_6

    .line 363
    .line 364
    iget-object v3, v0, Lׅ/t61;->g:Lcom/auris/widget/base/InvisibleView;

    .line 365
    .line 366
    if-nez v3, :cond_5

    .line 367
    .line 368
    new-instance v3, Lcom/auris/widget/base/InvisibleView;

    .line 369
    .line 370
    const/4 v4, 0x0

    .line 371
    const/4 v9, 0x0

    .line 372
    invoke-direct {v3, v10, v9, v4}, Lcom/auris/widget/base/InvisibleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 373
    .line 374
    .line 375
    iput-object v3, v0, Lׅ/t61;->g:Lcom/auris/widget/base/InvisibleView;

    .line 376
    .line 377
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getId()I

    .line 378
    .line 379
    .line 380
    move-result v4

    .line 381
    invoke-virtual {v3, v4}, Landroid/view/View;->setId(I)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v15, v3, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 385
    .line 386
    .line 387
    :cond_6
    invoke-static {v1}, Lׅ/t72;->A(Landroid/view/View;)V

    .line 388
    .line 389
    .line 390
    goto :goto_2

    .line 391
    :cond_7
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 392
    .line 393
    const-string v2, "outScale"

    .line 394
    .line 395
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    throw v1

    .line 399
    :cond_8
    move/from16 v13, p3

    .line 400
    .line 401
    move-object v15, v3

    .line 402
    if-nez v15, :cond_9

    .line 403
    .line 404
    invoke-virtual {v14, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 405
    .line 406
    .line 407
    :cond_9
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 408
    .line 409
    .line 410
    move-result-object v6

    .line 411
    new-instance v3, Lׅ/zn1;

    .line 412
    .line 413
    const/4 v15, 0x1

    .line 414
    invoke-direct {v3, v1, v15}, Lׅ/zn1;-><init>(Landroid/view/View;Z)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v3, v15}, Lׅ/zn1;->В(I)V

    .line 418
    .line 419
    .line 420
    iget v4, v0, Lׅ/t61;->О:I

    .line 421
    .line 422
    const/4 v8, 0x0

    .line 423
    const/4 v9, 0x0

    .line 424
    const/4 v5, 0x0

    .line 425
    const/4 v7, 0x0

    .line 426
    invoke-virtual/range {v2 .. v9}, Lׅ/do1;->B(Lׅ/zn1;IILandroid/view/ViewGroup$LayoutParams;Landroid/util/AttributeSet;II)V

    .line 427
    .line 428
    .line 429
    :goto_2
    iput-object v12, v0, Lׅ/t61;->p:Lׅ/xd;

    .line 430
    .line 431
    const-class v3, Lcom/auris/widget/base/LoadableBehavior;

    .line 432
    .line 433
    const v4, 0x7f0d0290

    .line 434
    .line 435
    .line 436
    invoke-static {v3, v1, v4}, Lׅ/qq0;->С(Ljava/lang/Class;Landroid/view/View;I)Lׅ/kg;

    .line 437
    .line 438
    .line 439
    move-result-object v3

    .line 440
    check-cast v3, Lcom/auris/widget/base/LoadableBehavior;

    .line 441
    .line 442
    if-eqz v3, :cond_a

    .line 443
    .line 444
    invoke-virtual {v3, v13}, Lcom/auris/widget/base/LoadableBehavior;->А(I)V

    .line 445
    .line 446
    .line 447
    :cond_a
    iput-object v3, v0, Lׅ/t61;->o:Lcom/auris/widget/base/LoadableBehavior;

    .line 448
    .line 449
    if-eqz v12, :cond_c

    .line 450
    .line 451
    iget v3, v12, Lׅ/xd;->B:I

    .line 452
    .line 453
    packed-switch v3, :pswitch_data_0

    .line 454
    .line 455
    .line 456
    iget-object v3, v12, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 457
    .line 458
    check-cast v3, Lcom/auris/audioplayer/list/ListWidget;

    .line 459
    .line 460
    move-object/from16 v4, p9

    .line 461
    .line 462
    check-cast v4, Lׅ/nm0;

    .line 463
    .line 464
    iget-object v4, v4, Lׅ/nm0;->Х:Lׅ/x61;

    .line 465
    .line 466
    iget-object v5, v3, Lׅ/om0;->g0:[I

    .line 467
    .line 468
    const/16 v16, 0x0

    .line 469
    .line 470
    aget v5, v5, v16

    .line 471
    .line 472
    if-eqz v5, :cond_b

    .line 473
    .line 474
    const/4 v6, -0x1

    .line 475
    if-eq v5, v6, :cond_b

    .line 476
    .line 477
    const v6, 0x7f0d02cd

    .line 478
    .line 479
    .line 480
    invoke-virtual {v1, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    const-string v7, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 485
    .line 486
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    check-cast v6, Landroid/view/ViewGroup;

    .line 490
    .line 491
    invoke-virtual {v3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 492
    .line 493
    .line 494
    move-result-object v7

    .line 495
    invoke-static {v7}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 496
    .line 497
    .line 498
    move-result-object v7

    .line 499
    invoke-virtual {v7}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 500
    .line 501
    .line 502
    move-result-object v7

    .line 503
    const-string v8, "null cannot be cast to non-null type com.auris.widget.base.BaseLayoutInflater"

    .line 504
    .line 505
    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 506
    .line 507
    .line 508
    check-cast v7, Lׅ/od;

    .line 509
    .line 510
    invoke-virtual {v7, v5, v6}, Lׅ/od;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 511
    .line 512
    .line 513
    iget-object v5, v3, Lcom/auris/audioplayer/list/ListWidget;->z0:Lׅ/p31;

    .line 514
    .line 515
    iget-object v5, v5, Lׅ/p31;->о:Lׅ/sd;

    .line 516
    .line 517
    if-eqz v5, :cond_b

    .line 518
    .line 519
    invoke-virtual {v5, v4, v6}, Lׅ/sd;->d0(Lׅ/x61;Landroid/view/ViewGroup;)V

    .line 520
    .line 521
    .line 522
    :cond_b
    sget-object v4, Lׅ/oc0;->B:Lׅ/oc0;

    .line 523
    .line 524
    invoke-virtual {v3, v4}, Lcom/auris/widget/list/PowerList;->a0(Lׅ/c81;)V

    .line 525
    .line 526
    .line 527
    goto :goto_3

    .line 528
    :pswitch_0
    iget-object v3, v12, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 529
    .line 530
    check-cast v3, Lcom/auris/widget/base/В;

    .line 531
    .line 532
    const/4 v15, 0x1

    .line 533
    iput v15, v3, Lcom/auris/widget/base/В;->I:I

    .line 534
    .line 535
    const/4 v4, 0x0

    .line 536
    invoke-virtual {v3, v4}, Landroid/view/View;->setLongClickable(Z)V

    .line 537
    .line 538
    .line 539
    move-object/from16 v11, p9

    .line 540
    .line 541
    invoke-virtual {v3, v1, v11}, Lcom/auris/widget/base/В;->F1(Landroid/view/View;Ljava/lang/Object;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v3, v15}, Landroid/view/View;->setClipToOutline(Z)V

    .line 545
    .line 546
    .line 547
    iget-boolean v5, v3, Lcom/auris/widget/base/В;->S:Z

    .line 548
    .line 549
    if-eqz v5, :cond_d

    .line 550
    .line 551
    invoke-virtual {v3, v4}, Landroid/view/View;->setOverScrollMode(I)V

    .line 552
    .line 553
    .line 554
    invoke-virtual {v3, v15}, Landroid/view/View;->setVerticalScrollBarEnabled(Z)V

    .line 555
    .line 556
    .line 557
    iget-object v5, v3, Lcom/auris/widget/base/В;->T:Lׅ/b82;

    .line 558
    .line 559
    if-nez v5, :cond_d

    .line 560
    .line 561
    new-instance v5, Lׅ/b82;

    .line 562
    .line 563
    iget v6, v3, Lcom/auris/widget/base/В;->c0:I

    .line 564
    .line 565
    invoke-direct {v5, v6, v3, v4}, Lׅ/b82;-><init>(ILandroid/view/View;Z)V

    .line 566
    .line 567
    .line 568
    iput-object v5, v3, Lcom/auris/widget/base/В;->T:Lׅ/b82;

    .line 569
    .line 570
    goto :goto_4

    .line 571
    :cond_c
    :goto_3
    move-object/from16 v11, p9

    .line 572
    .line 573
    :cond_d
    :goto_4
    invoke-virtual {v14}, Lcom/auris/widget/base/FastLayout;->forceLayout()V

    .line 574
    .line 575
    .line 576
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredWidth()I

    .line 577
    .line 578
    .line 579
    move-result v3

    .line 580
    const/high16 v4, 0x40000000    # 2.0f

    .line 581
    .line 582
    invoke-static {v3, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 583
    .line 584
    .line 585
    move-result v3

    .line 586
    invoke-virtual {v14}, Landroid/view/View;->getMeasuredHeight()I

    .line 587
    .line 588
    .line 589
    move-result v5

    .line 590
    invoke-static {v5, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 591
    .line 592
    .line 593
    move-result v4

    .line 594
    invoke-virtual {v14, v3, v4}, Landroid/view/View;->measure(II)V

    .line 595
    .line 596
    .line 597
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 598
    .line 599
    .line 600
    move-result v3

    .line 601
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 602
    .line 603
    .line 604
    move-result v4

    .line 605
    invoke-virtual {v14}, Landroid/view/View;->getRight()I

    .line 606
    .line 607
    .line 608
    move-result v5

    .line 609
    invoke-virtual {v14}, Landroid/view/View;->getBottom()I

    .line 610
    .line 611
    .line 612
    move-result v6

    .line 613
    invoke-virtual {v14, v3, v4, v5, v6}, Landroid/view/View;->layout(IIII)V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v1, v13}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v3

    .line 620
    instance-of v4, v3, Lׅ/zn1;

    .line 621
    .line 622
    const-string v5, " for itemView="

    .line 623
    .line 624
    if-eqz v4, :cond_15

    .line 625
    .line 626
    check-cast v3, Lׅ/zn1;

    .line 627
    .line 628
    iget-object v3, v3, Lׅ/zn1;->p:Landroid/view/ViewGroup$LayoutParams;

    .line 629
    .line 630
    instance-of v4, v3, Lׅ/r40;

    .line 631
    .line 632
    if-eqz v4, :cond_14

    .line 633
    .line 634
    const/4 v4, 0x0

    .line 635
    invoke-virtual {v2, v13, v4}, Lׅ/do1;->р(IZ)Z

    .line 636
    .line 637
    .line 638
    move-result v3

    .line 639
    if-eqz v3, :cond_13

    .line 640
    .line 641
    instance-of v3, v1, Lׅ/m61;

    .line 642
    .line 643
    if-eqz v3, :cond_e

    .line 644
    .line 645
    move-object v3, v1

    .line 646
    check-cast v3, Lׅ/m61;

    .line 647
    .line 648
    const/high16 v4, 0x447a0000    # 1000.0f

    .line 649
    .line 650
    mul-float v4, v4, p7

    .line 651
    .line 652
    const/high16 v5, 0x3f000000    # 0.5f

    .line 653
    .line 654
    add-float/2addr v4, v5

    .line 655
    float-to-int v4, v4

    .line 656
    invoke-interface {v3, v4}, Lׅ/m61;->К(I)V

    .line 657
    .line 658
    .line 659
    :cond_e
    if-eqz v12, :cond_f

    .line 660
    .line 661
    iget v3, v12, Lׅ/xd;->B:I

    .line 662
    .line 663
    packed-switch v3, :pswitch_data_1

    .line 664
    .line 665
    .line 666
    move-object v3, v11

    .line 667
    check-cast v3, Lׅ/nm0;

    .line 668
    .line 669
    iget-boolean v3, v3, Lׅ/nm0;->y:Z

    .line 670
    .line 671
    if-eqz v3, :cond_f

    .line 672
    .line 673
    iget-object v3, v12, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 674
    .line 675
    check-cast v3, Lcom/auris/audioplayer/list/ListWidget;

    .line 676
    .line 677
    iget-object v3, v3, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 678
    .line 679
    invoke-virtual {v3}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 680
    .line 681
    .line 682
    move-result-object v3

    .line 683
    instance-of v4, v3, Lׅ/h0;

    .line 684
    .line 685
    if-eqz v4, :cond_f

    .line 686
    .line 687
    check-cast v3, Lׅ/h0;

    .line 688
    .line 689
    iget-object v3, v3, Lׅ/h0;->O:Lׅ/el;

    .line 690
    .line 691
    if-eqz v3, :cond_f

    .line 692
    .line 693
    iget-object v3, v3, Lׅ/el;->Р:Lׅ/x61;

    .line 694
    .line 695
    if-eqz v3, :cond_f

    .line 696
    .line 697
    iget-object v3, v3, Lׅ/x61;->A:Landroid/view/View;

    .line 698
    .line 699
    check-cast v3, Landroid/view/ViewGroup;

    .line 700
    .line 701
    if-eqz v3, :cond_f

    .line 702
    .line 703
    const/4 v4, 0x4

    .line 704
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 705
    .line 706
    .line 707
    const/4 v4, 0x0

    .line 708
    invoke-virtual {v3, v4}, Landroid/view/View;->setAlpha(F)V

    .line 709
    .line 710
    .line 711
    goto :goto_5

    .line 712
    :pswitch_1
    const/4 v4, 0x0

    .line 713
    iget-object v3, v12, Lׅ/xd;->A:Landroid/view/ViewGroup;

    .line 714
    .line 715
    check-cast v3, Lcom/auris/widget/base/В;

    .line 716
    .line 717
    const/4 v15, 0x1

    .line 718
    iput-boolean v15, v3, Lcom/auris/widget/base/В;->b0:Z

    .line 719
    .line 720
    move-object v5, v11

    .line 721
    check-cast v5, Lׅ/yd;

    .line 722
    .line 723
    invoke-virtual {v3}, Lcom/auris/widget/base/В;->E1()V

    .line 724
    .line 725
    .line 726
    :goto_5
    move-object/from16 v3, p2

    .line 727
    .line 728
    goto :goto_6

    .line 729
    :cond_f
    const/4 v4, 0x0

    .line 730
    goto :goto_5

    .line 731
    :goto_6
    iput-object v3, v0, Lׅ/t61;->P:Lcom/auris/widget/base/NonOverlappingView;

    .line 732
    .line 733
    iput-object v1, v0, Lׅ/t61;->H:Landroid/view/View;

    .line 734
    .line 735
    instance-of v3, v1, Landroid/view/ViewGroup;

    .line 736
    .line 737
    if-eqz v3, :cond_10

    .line 738
    .line 739
    check-cast v1, Landroid/view/ViewGroup;

    .line 740
    .line 741
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    .line 742
    .line 743
    .line 744
    move-result v13

    .line 745
    goto :goto_7

    .line 746
    :cond_10
    const/4 v13, 0x0

    .line 747
    :goto_7
    iput v13, v0, Lׅ/t61;->Р:I

    .line 748
    .line 749
    iput-object v11, v0, Lׅ/t61;->р:Ljava/lang/Object;

    .line 750
    .line 751
    const/4 v15, 0x1

    .line 752
    iput v15, v0, Lׅ/t61;->B:I

    .line 753
    .line 754
    move/from16 v10, p4

    .line 755
    .line 756
    iput v10, v0, Lׅ/t61;->с:I

    .line 757
    .line 758
    iget v1, v0, Lׅ/t61;->y:F

    .line 759
    .line 760
    add-float/2addr v1, v4

    .line 761
    iget-object v3, v0, Lׅ/t61;->k:Lׅ/yf0;

    .line 762
    .line 763
    invoke-virtual {v2, v15, v1, v3}, Lׅ/do1;->Х(ZFLׅ/sn1;)V

    .line 764
    .line 765
    .line 766
    if-eqz v10, :cond_11

    .line 767
    .line 768
    iget-object v1, v0, Lׅ/t61;->c:Lcom/auris/widget/MsgBus;

    .line 769
    .line 770
    invoke-interface {v1, v0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 771
    .line 772
    .line 773
    iget-object v1, v0, Lׅ/t61;->c:Lcom/auris/widget/MsgBus;

    .line 774
    .line 775
    const/4 v2, 0x0

    .line 776
    const/4 v3, 0x0

    .line 777
    const v4, 0x7f0d0058

    .line 778
    .line 779
    .line 780
    move-object/from16 p6, v0

    .line 781
    .line 782
    move-object/from16 p5, v1

    .line 783
    .line 784
    move-object/from16 p10, v3

    .line 785
    .line 786
    move/from16 p8, v10

    .line 787
    .line 788
    const p7, 0x7f0d0058

    .line 789
    .line 790
    .line 791
    const/16 p9, 0x0

    .line 792
    .line 793
    invoke-interface/range {p5 .. p10}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 794
    .line 795
    .line 796
    :cond_11
    invoke-virtual {v14}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 797
    .line 798
    .line 799
    move-result-object v1

    .line 800
    sget-boolean v2, Lׅ/ac;->Р:Z

    .line 801
    .line 802
    invoke-static {v1}, Lׅ/uh;->k(Landroid/content/Context;)Lׅ/ac;

    .line 803
    .line 804
    .line 805
    move-result-object v1

    .line 806
    iput-object v1, v0, Lׅ/t61;->С:Lׅ/ac;

    .line 807
    .line 808
    if-eqz v1, :cond_12

    .line 809
    .line 810
    invoke-virtual {v1, v0}, Lׅ/ac;->B(Lׅ/yb;)V

    .line 811
    .line 812
    .line 813
    const/16 v18, 0x1

    .line 814
    .line 815
    return v18

    .line 816
    :cond_12
    const/16 v18, 0x1

    .line 817
    .line 818
    return v18

    .line 819
    :cond_13
    const/4 v9, 0x0

    .line 820
    iput-object v9, v0, Lׅ/t61;->p:Lׅ/xd;

    .line 821
    .line 822
    const/16 v16, 0x0

    .line 823
    .line 824
    return v16

    .line 825
    :cond_14
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 826
    .line 827
    .line 828
    move-result-object v2

    .line 829
    new-instance v4, Ljava/lang/RuntimeException;

    .line 830
    .line 831
    new-instance v6, Ljava/lang/StringBuilder;

    .line 832
    .line 833
    const-string v7, "bad SceneParams (need FastLayout params) layout params="

    .line 834
    .line 835
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 839
    .line 840
    .line 841
    const-string v3, " for scene="

    .line 842
    .line 843
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 844
    .line 845
    .line 846
    invoke-virtual {v2, v13}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v2

    .line 850
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 857
    .line 858
    .line 859
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 860
    .line 861
    .line 862
    move-result-object v1

    .line 863
    invoke-direct {v4, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 864
    .line 865
    .line 866
    throw v4

    .line 867
    :cond_15
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 868
    .line 869
    .line 870
    move-result-object v2

    .line 871
    new-instance v3, Ljava/lang/RuntimeException;

    .line 872
    .line 873
    new-instance v4, Ljava/lang/StringBuilder;

    .line 874
    .line 875
    const-string v6, "no SceneParams for scene="

    .line 876
    .line 877
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 878
    .line 879
    .line 880
    invoke-virtual {v2, v13}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v2

    .line 884
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 885
    .line 886
    .line 887
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 888
    .line 889
    .line 890
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 891
    .line 892
    .line 893
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 894
    .line 895
    .line 896
    move-result-object v1

    .line 897
    invoke-direct {v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 898
    .line 899
    .line 900
    throw v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
.end method

.method public final В()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/t61;->f:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const v0, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lׅ/t61;->A:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/auris/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lׅ/t61;->f:Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const v2, 0x7f0d03d2

    .line 22
    .line 23
    .line 24
    invoke-interface {v0, v2}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    if-eqz v0, :cond_2

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_2
    iget-object v0, p0, Lׅ/t61;->X:Lcom/auris/widget/base/MenuPlaceholderLayout;

    .line 32
    .line 33
    iget-object v0, v0, Lcom/auris/widget/base/SceneFastLayout;->u:Lׅ/do1;

    .line 34
    .line 35
    iget v2, p0, Lׅ/t61;->B:I

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget v2, v0, Lׅ/do1;->X:I

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    iget v0, v0, Lׅ/do1;->B:I

    .line 44
    .line 45
    if-nez v0, :cond_3

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    return v0

    .line 49
    :cond_3
    :goto_1
    return v1
.end method

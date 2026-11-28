.class public Lcom/maxmpz/widget/player/SelectionMenuBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/gm1;
.implements Lׅ/xb;


# instance fields
.field public final A:F

.field public final B:F

.field public H:Lcom/maxmpz/widget/MsgBus;

.field public final K:Lcom/maxmpz/widget/base/FastLayout;

.field public P:Lׅ/zb;

.field public X:I

.field public x:I

.field public y:I

.field public Р:Lcom/maxmpz/widget/base/SceneFastLayout;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 7

    const/4 v6, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Z)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;Z)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f000000    # 0.5f

    .line 3
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->B:F

    .line 4
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->A:F

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 6
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 7
    instance-of v1, p5, Lcom/maxmpz/widget/base/FastLayout;

    if-eqz v1, :cond_1

    .line 8
    check-cast p5, Lcom/maxmpz/widget/base/FastLayout;

    iput-object p5, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->K:Lcom/maxmpz/widget/base/FastLayout;

    if-eqz p6, :cond_0

    .line 9
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 10
    :cond_0
    sget-object p5, Lׅ/m91;->z0:[I

    invoke-virtual {p1, p2, p5, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0x1f4

    .line 11
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p2

    const/4 p3, 0x1

    .line 12
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result p3

    int-to-float p2, p2

    const/high16 p4, 0x447a0000    # 1000.0f

    div-float/2addr p2, p4

    const/4 p5, 0x0

    add-float/2addr p2, p5

    .line 13
    iput p2, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->B:F

    int-to-float p2, p3

    div-float/2addr p2, p4

    add-float/2addr p2, p5

    .line 14
    iput p2, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->A:F

    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void

    .line 16
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "not a FastLayout="

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final B()Z
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->K:Lcom/maxmpz/widget/base/FastLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const v1, 0x7f0d015d

    .line 8
    .line 9
    .line 10
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const v1, 0x7f0d03b7

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    const/4 v6, 0x0

    .line 29
    const v3, 0x7f0d03bb

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    move-object v2, p0

    .line 34
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x1

    .line 38
    return v0

    .line 39
    :cond_0
    const/4 v0, 0x0

    .line 40
    return v0
.end method

.method public final G(IZZ)V
    .locals 5

    .line 1
    if-nez p2, :cond_4

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    const p3, 0x7f0d0148

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-ne p1, p3, :cond_1

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 12
    .line 13
    sget-object p1, Lׅ/ga0;->INSTANCE:Lׅ/ga0;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object p1, Lׅ/q20;->J:Lׅ/ci0;

    .line 19
    .line 20
    iget p3, p1, Lׅ/zf0;->А:I

    .line 21
    .line 22
    and-int/lit8 p3, p3, 0x40

    .line 23
    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    sget p3, Lׅ/ga0;->В:I

    .line 27
    .line 28
    and-int/lit8 p3, p3, 0x40

    .line 29
    .line 30
    if-nez p3, :cond_4

    .line 31
    .line 32
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    sget-object p3, Lׅ/p20;->H1:Lׅ/fn0;

    .line 37
    .line 38
    iget-wide v3, p3, Lׅ/gn0;->B:J

    .line 39
    .line 40
    sub-long/2addr v1, v3

    .line 41
    int-to-long v3, v0

    .line 42
    cmp-long p3, v1, v3

    .line 43
    .line 44
    if-gez p3, :cond_4

    .line 45
    .line 46
    :cond_0
    iget p3, p1, Lׅ/zf0;->А:I

    .line 47
    .line 48
    or-int/lit8 p3, p3, 0x40

    .line 49
    .line 50
    invoke-virtual {p1, p3}, Lׅ/zf0;->у(I)V

    .line 51
    .line 52
    .line 53
    sget p1, Lׅ/ga0;->В:I

    .line 54
    .line 55
    or-int/lit8 p1, p1, 0x40

    .line 56
    .line 57
    sput p1, Lׅ/ga0;->В:I

    .line 58
    .line 59
    iget-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 60
    .line 61
    const p3, 0x7f0400cd

    .line 62
    .line 63
    .line 64
    invoke-static {v0}, Lׅ/t52;->toArg(Z)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const v1, 0x7f0d022d

    .line 69
    .line 70
    .line 71
    invoke-interface {p1, v1, p3, v0, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_1
    if-nez p1, :cond_4

    .line 76
    .line 77
    iget p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 78
    .line 79
    if-nez p1, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->P:Lׅ/zb;

    .line 83
    .line 84
    if-eqz p1, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 87
    .line 88
    .line 89
    :cond_3
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->x:I

    .line 90
    .line 91
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->y:I

    .line 92
    .line 93
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 94
    .line 95
    iget-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 96
    .line 97
    const v1, 0x7f0d0059

    .line 98
    .line 99
    .line 100
    invoke-interface {p1, v1, p3, v0, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_4
    :goto_0
    return-void
.end method

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    const v5, 0x7f0d005a

    .line 12
    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v7, 0x2

    .line 16
    const/4 v8, 0x3

    .line 17
    const/4 v9, 0x1

    .line 18
    if-ne v0, v5, :cond_1

    .line 19
    .line 20
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 21
    .line 22
    if-eq v0, v9, :cond_0

    .line 23
    .line 24
    if-eq v0, v8, :cond_0

    .line 25
    .line 26
    if-ne v0, v7, :cond_1b

    .line 27
    .line 28
    :cond_0
    invoke-virtual {v1, v6}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->В(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    const v5, 0x7f0d017e

    .line 33
    .line 34
    .line 35
    iget-object v10, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->K:Lcom/maxmpz/widget/base/FastLayout;

    .line 36
    .line 37
    if-ne v0, v5, :cond_17

    .line 38
    .line 39
    instance-of v0, v4, [I

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    move-object v0, v4

    .line 45
    check-cast v0, [I

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    move-object v0, v5

    .line 49
    :goto_0
    iget-object v4, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->Р:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 50
    .line 51
    if-nez v4, :cond_3

    .line 52
    .line 53
    goto/16 :goto_a

    .line 54
    .line 55
    :cond_3
    iget v11, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->x:I

    .line 56
    .line 57
    if-eq v11, v2, :cond_6

    .line 58
    .line 59
    iget v11, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 60
    .line 61
    if-eq v11, v9, :cond_5

    .line 62
    .line 63
    if-eq v11, v8, :cond_5

    .line 64
    .line 65
    if-ne v11, v7, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/4 v7, 0x1

    .line 69
    :goto_1
    const/4 v11, 0x1

    .line 70
    :goto_2
    const/4 v12, 0x1

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    :goto_3
    invoke-virtual {v1, v6}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->В(Z)V

    .line 73
    .line 74
    .line 75
    const/4 v7, 0x1

    .line 76
    const/4 v11, 0x0

    .line 77
    goto :goto_2

    .line 78
    :cond_6
    iget v7, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 79
    .line 80
    if-eq v7, v8, :cond_8

    .line 81
    .line 82
    if-ne v7, v9, :cond_7

    .line 83
    .line 84
    goto :goto_4

    .line 85
    :cond_7
    const/4 v7, 0x0

    .line 86
    goto :goto_1

    .line 87
    :cond_8
    :goto_4
    const/4 v7, 0x0

    .line 88
    const/4 v11, 0x1

    .line 89
    const/4 v12, 0x0

    .line 90
    :goto_5
    iput v2, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->x:I

    .line 91
    .line 92
    iput v3, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->y:I

    .line 93
    .line 94
    const v13, 0x7f0d0148

    .line 95
    .line 96
    .line 97
    if-eqz v7, :cond_10

    .line 98
    .line 99
    const-class v7, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 100
    .line 101
    const v14, 0x7f0d02dd

    .line 102
    .line 103
    .line 104
    invoke-static {v7, v10, v14}, Lׅ/tt0;->p(Ljava/lang/Class;Landroid/view/View;I)Lׅ/jg;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    check-cast v7, Lcom/maxmpz/widget/base/LoadableBehavior;

    .line 109
    .line 110
    invoke-virtual {v7, v13}, Lcom/maxmpz/widget/base/LoadableBehavior;->А(I)V

    .line 111
    .line 112
    .line 113
    const v7, 0x7f0d02e0

    .line 114
    .line 115
    .line 116
    invoke-virtual {v10, v7}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v7

    .line 120
    check-cast v7, Lcom/maxmpz/widget/base/FastLayout;

    .line 121
    .line 122
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object v14

    .line 126
    invoke-static {v14}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 127
    .line 128
    .line 129
    move-result-object v14

    .line 130
    invoke-virtual {v14}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 131
    .line 132
    .line 133
    move-result-object v14

    .line 134
    check-cast v14, Lׅ/od;

    .line 135
    .line 136
    const/4 v15, -0x1

    .line 137
    invoke-virtual {v14, v2, v7, v15, v5}, Lׅ/od;->х(ILandroid/view/ViewGroup;ILׅ/nd;)V

    .line 138
    .line 139
    .line 140
    const v2, 0x7f0d02de

    .line 141
    .line 142
    .line 143
    invoke-virtual {v10, v2}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    check-cast v2, Lcom/maxmpz/widget/base/FastLayout;

    .line 148
    .line 149
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 150
    .line 151
    .line 152
    move-result v5

    .line 153
    const/4 v14, 0x0

    .line 154
    :goto_6
    if-ge v14, v5, :cond_b

    .line 155
    .line 156
    invoke-virtual {v2, v14}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v15

    .line 160
    instance-of v6, v15, Lׅ/zw1;

    .line 161
    .line 162
    const/16 v16, 0x1

    .line 163
    .line 164
    const v9, 0x7f0d0208

    .line 165
    .line 166
    .line 167
    if-eqz v6, :cond_9

    .line 168
    .line 169
    move-object v6, v15

    .line 170
    check-cast v6, Lׅ/zw1;

    .line 171
    .line 172
    invoke-interface {v6}, Lׅ/zw1;->getStateBusId()I

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    if-ne v8, v9, :cond_9

    .line 177
    .line 178
    invoke-interface {v6, v3}, Lׅ/zw1;->S(I)V

    .line 179
    .line 180
    .line 181
    :cond_9
    instance-of v6, v15, Lׅ/tu0;

    .line 182
    .line 183
    if-eqz v6, :cond_a

    .line 184
    .line 185
    check-cast v15, Lׅ/tu0;

    .line 186
    .line 187
    invoke-interface {v15}, Lׅ/tu0;->I()I

    .line 188
    .line 189
    .line 190
    move-result v6

    .line 191
    if-ne v6, v9, :cond_a

    .line 192
    .line 193
    invoke-interface {v15, v3}, Lׅ/tu0;->S0(I)V

    .line 194
    .line 195
    .line 196
    :cond_a
    add-int/lit8 v14, v14, 0x1

    .line 197
    .line 198
    const/4 v6, 0x0

    .line 199
    const/4 v8, 0x3

    .line 200
    const/4 v9, 0x1

    .line 201
    goto :goto_6

    .line 202
    :cond_b
    const/16 v16, 0x1

    .line 203
    .line 204
    invoke-virtual {v7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 205
    .line 206
    .line 207
    move-result v2

    .line 208
    const/4 v5, 0x0

    .line 209
    :goto_7
    if-ge v5, v2, :cond_e

    .line 210
    .line 211
    invoke-virtual {v7, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    instance-of v8, v6, Lׅ/tu0;

    .line 216
    .line 217
    if-eqz v8, :cond_c

    .line 218
    .line 219
    move-object v8, v6

    .line 220
    check-cast v8, Lׅ/tu0;

    .line 221
    .line 222
    invoke-interface {v8, v3}, Lׅ/tu0;->S0(I)V

    .line 223
    .line 224
    .line 225
    :cond_c
    instance-of v8, v6, Lׅ/zw1;

    .line 226
    .line 227
    if-eqz v8, :cond_d

    .line 228
    .line 229
    check-cast v6, Lׅ/zw1;

    .line 230
    .line 231
    invoke-interface {v6, v3}, Lׅ/zw1;->S(I)V

    .line 232
    .line 233
    .line 234
    :cond_d
    add-int/lit8 v5, v5, 0x1

    .line 235
    .line 236
    goto :goto_7

    .line 237
    :cond_e
    if-eqz v0, :cond_11

    .line 238
    .line 239
    array-length v2, v0

    .line 240
    const/4 v6, 0x0

    .line 241
    :goto_8
    if-ge v6, v2, :cond_11

    .line 242
    .line 243
    aget v3, v0, v6

    .line 244
    .line 245
    invoke-virtual {v7, v3}, Lcom/maxmpz/widget/base/FastLayout;->j1(I)Landroid/view/View;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    if-eqz v3, :cond_f

    .line 250
    .line 251
    const/16 v5, 0x8

    .line 252
    .line 253
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 254
    .line 255
    .line 256
    :cond_f
    add-int/lit8 v6, v6, 0x1

    .line 257
    .line 258
    goto :goto_8

    .line 259
    :cond_10
    const/16 v16, 0x1

    .line 260
    .line 261
    :cond_11
    if-eqz v12, :cond_13

    .line 262
    .line 263
    iget-object v0, v4, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 264
    .line 265
    if-eqz v11, :cond_12

    .line 266
    .line 267
    iget v2, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->B:F

    .line 268
    .line 269
    invoke-static {v2}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    goto :goto_9

    .line 274
    :cond_12
    const/4 v2, 0x0

    .line 275
    :goto_9
    xor-int/lit8 v3, v11, 0x1

    .line 276
    .line 277
    invoke-virtual {v0, v13, v2, v3, v1}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 278
    .line 279
    .line 280
    :cond_13
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 281
    .line 282
    if-nez v0, :cond_16

    .line 283
    .line 284
    iget-object v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->P:Lׅ/zb;

    .line 285
    .line 286
    if-nez v0, :cond_14

    .line 287
    .line 288
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    sget-boolean v2, Lׅ/zb;->Р:Z

    .line 293
    .line 294
    invoke-static {v0}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    iput-object v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->P:Lׅ/zb;

    .line 299
    .line 300
    :cond_14
    if-eqz v0, :cond_15

    .line 301
    .line 302
    invoke-virtual {v0, v1}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 303
    .line 304
    .line 305
    :cond_15
    iget-object v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 306
    .line 307
    const/4 v4, 0x0

    .line 308
    const/4 v5, 0x0

    .line 309
    const v2, 0x7f0d0058

    .line 310
    .line 311
    .line 312
    const v3, 0x7f0d0148

    .line 313
    .line 314
    .line 315
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_16
    const/4 v4, 0x3

    .line 319
    iput v4, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 320
    .line 321
    return-void

    .line 322
    :cond_17
    const/4 v4, 0x3

    .line 323
    const/16 v16, 0x1

    .line 324
    .line 325
    const v5, 0x7f0d017f

    .line 326
    .line 327
    .line 328
    if-ne v0, v5, :cond_1a

    .line 329
    .line 330
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 331
    .line 332
    const/4 v5, 0x1

    .line 333
    if-eq v0, v5, :cond_18

    .line 334
    .line 335
    if-ne v0, v4, :cond_1b

    .line 336
    .line 337
    :cond_18
    if-eqz v2, :cond_19

    .line 338
    .line 339
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->x:I

    .line 340
    .line 341
    if-ne v0, v2, :cond_1b

    .line 342
    .line 343
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->y:I

    .line 344
    .line 345
    if-ne v0, v3, :cond_1b

    .line 346
    .line 347
    :cond_19
    const/4 v5, 0x1

    .line 348
    invoke-virtual {v1, v5}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->В(Z)V

    .line 349
    .line 350
    .line 351
    return-void

    .line 352
    :cond_1a
    const/4 v5, 0x1

    .line 353
    const v2, 0x7f0d03ba

    .line 354
    .line 355
    .line 356
    if-ne v0, v2, :cond_1b

    .line 357
    .line 358
    iget v0, v1, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 359
    .line 360
    if-ne v0, v5, :cond_1b

    .line 361
    .line 362
    invoke-virtual {v10, v7}, Landroid/view/View;->requestFocus(I)Z

    .line 363
    .line 364
    .line 365
    :cond_1b
    :goto_a
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f0d015d

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->K:Lcom/maxmpz/widget/base/FastLayout;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    const-string v2, "bad parent != selectionMenuContainer="

    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    check-cast v0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->Р:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 40
    .line 41
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 4
    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final s0()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 5
    .line 6
    const/4 v2, 0x3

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
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->В(Z)V

    .line 13
    .line 14
    .line 15
    return v1
.end method

.method public final В(Z)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    iput v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->X:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->K:Lcom/maxmpz/widget/base/FastLayout;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->B()Z

    .line 13
    .line 14
    .line 15
    :cond_0
    iget v1, p0, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->y:I

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContext(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    const v4, 0x7f0d017d

    .line 30
    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v3, p0

    .line 36
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-object v3, p0

    .line 41
    :goto_0
    iget-object v0, v3, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->H:Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    const v1, 0x7f0400cd

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    const v4, 0x7f0d022e

    .line 48
    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    invoke-interface {v0, v4, v1, v5, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    iget-object v0, v3, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->Р:Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 59
    .line 60
    if-eqz p1, :cond_2

    .line 61
    .line 62
    iget p1, v3, Lcom/maxmpz/widget/player/SelectionMenuBehavior;->A:F

    .line 63
    .line 64
    invoke-static {p1}, Lcom/maxmpz/widget/player/AnimTimeHelper;->calcAnimTime(F)F

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    const/4 p1, 0x0

    .line 70
    :goto_1
    invoke-virtual {v0, v5, p1, v5, p0}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 71
    .line 72
    .line 73
    :cond_3
    return-void
.end method

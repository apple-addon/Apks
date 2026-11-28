.class public final Lcom/maxmpz/widget/player/DSPScoreLayout;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/rl;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public D:Z

.field public E:I

.field public F:I

.field public G:Lׅ/wx0;

.field public I:Lׅ/wx0;

.field public t:Lcom/maxmpz/widget/StateBus;

.field public u:Lcom/maxmpz/widget/MsgBus;

.field public v:Lcom/maxmpz/widget/StateBus;

.field public w:Lcom/maxmpz/widget/MsgBus;

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    .line 1
    const/16 v5, 0xe

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPScoreLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 2
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPScoreLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 3
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/DSPScoreLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->t:Lcom/maxmpz/widget/StateBus;

    .line 6
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->u:Lcom/maxmpz/widget/MsgBus;

    .line 7
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->v:Lcom/maxmpz/widget/StateBus;

    .line 8
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->w:Lcom/maxmpz/widget/MsgBus;

    .line 9
    sget-object v0, Lׅ/m91;->b:[I

    invoke-virtual {p1, p2, v0, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/4 p2, 0x3

    const p3, 0x7f0e0167

    .line 10
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    const/4 p2, 0x2

    const p3, 0x7f0e0166

    .line 11
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    const/4 p2, 0x0

    const p3, 0x7f0e0164

    .line 12
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    const/4 p2, 0x1

    const p3, 0x7f0e0165

    .line 13
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    const/4 p2, 0x4

    const p3, 0x7f0e0168

    .line 14
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 15
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    .line 16
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/DSPScoreLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public static v1(Lׅ/wx0;IZZ)V
    .locals 5

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    goto/16 :goto_2

    .line 4
    .line 5
    :cond_0
    if-lez p1, :cond_e

    .line 6
    .line 7
    if-eqz p2, :cond_d

    .line 8
    .line 9
    if-eqz p0, :cond_f

    .line 10
    .line 11
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object p3, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p3, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    if-eqz p3, :cond_1

    .line 22
    .line 23
    goto/16 :goto_2

    .line 24
    .line 25
    :cond_1
    iget-object p3, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    iput-object v0, p0, Lׅ/wx0;->w0:Lׅ/vx0;

    .line 31
    .line 32
    invoke-virtual {p3}, Lׅ/e5;->B()Lׅ/e5;

    .line 33
    .line 34
    .line 35
    :cond_2
    iget-object p3, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 36
    .line 37
    if-eqz p3, :cond_3

    .line 38
    .line 39
    iput-object v0, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 40
    .line 41
    invoke-virtual {p0, p3}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 42
    .line 43
    .line 44
    :cond_3
    iget-object p3, p0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 45
    .line 46
    if-eqz p3, :cond_4

    .line 47
    .line 48
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    goto :goto_0

    .line 53
    :cond_4
    sget-object p3, Lkotlin/random/Random;->Default:Lkotlin/random/Random$Default;

    .line 54
    .line 55
    invoke-virtual {p3}, Lkotlin/random/Random$Default;->nextDouble()D

    .line 56
    .line 57
    .line 58
    move-result-wide v1

    .line 59
    const-wide v3, 0x3fb9999999999998L    # 0.09999999999999998

    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    mul-double v1, v1, v3

    .line 65
    .line 66
    const-wide/high16 v3, 0x3fe8000000000000L    # 0.75

    .line 67
    .line 68
    add-double/2addr v1, v3

    .line 69
    int-to-double v3, p1

    .line 70
    mul-double v3, v3, v1

    .line 71
    .line 72
    double-to-int p3, v3

    .line 73
    if-ne p3, p1, :cond_7

    .line 74
    .line 75
    if-lez p1, :cond_5

    .line 76
    .line 77
    add-int/lit8 p3, p1, -0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_5
    if-gez p1, :cond_6

    .line 81
    .line 82
    add-int/lit8 p3, p1, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_6
    move p3, p1

    .line 86
    :cond_7
    :goto_0
    if-ne p3, p1, :cond_9

    .line 87
    .line 88
    iput-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 89
    .line 90
    iget-object p3, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 91
    .line 92
    if-eqz p3, :cond_8

    .line 93
    .line 94
    iput-object v0, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 95
    .line 96
    invoke-virtual {p0, p3}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 97
    .line 98
    .line 99
    :cond_8
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 100
    .line 101
    .line 102
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    invoke-virtual {p0, p2, p1}, Lׅ/wx0;->Y(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_9
    invoke-virtual {p0}, Lׅ/wx0;->V()Z

    .line 111
    .line 112
    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_b

    .line 115
    .line 116
    iput-object v0, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v1, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 119
    .line 120
    if-eqz v1, :cond_a

    .line 121
    .line 122
    iput-object v0, p0, Lׅ/wx0;->x0:Ljava/lang/Runnable;

    .line 123
    .line 124
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 125
    .line 126
    .line 127
    :cond_a
    invoke-virtual {p0}, Lׅ/wx0;->b0()V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p0, p2, p3, p1}, Lׅ/wx0;->Z(Ljava/lang/String;II)V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_b
    iput p3, p0, Lׅ/wx0;->z0:I

    .line 135
    .line 136
    iput p1, p0, Lׅ/wx0;->A0:I

    .line 137
    .line 138
    iput-object p2, p0, Lׅ/wx0;->y0:Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 141
    .line 142
    .line 143
    move-result p3

    .line 144
    if-eqz p3, :cond_c

    .line 145
    .line 146
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget p3, p0, Lׅ/wx0;->E0:I

    .line 151
    .line 152
    add-int/lit8 p3, p3, 0x1

    .line 153
    .line 154
    iput p3, p0, Lׅ/wx0;->E0:I

    .line 155
    .line 156
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 157
    .line 158
    .line 159
    iget p2, p0, Lׅ/wx0;->E0:I

    .line 160
    .line 161
    add-int/lit8 p2, p2, -0x1

    .line 162
    .line 163
    iput p2, p0, Lׅ/wx0;->E0:I

    .line 164
    .line 165
    iput-object p1, p0, Lׅ/wx0;->D0:Ljava/lang/Integer;

    .line 166
    .line 167
    goto :goto_1

    .line 168
    :catchall_0
    move-exception p1

    .line 169
    iget p2, p0, Lׅ/wx0;->E0:I

    .line 170
    .line 171
    add-int/lit8 p2, p2, -0x1

    .line 172
    .line 173
    iput p2, p0, Lׅ/wx0;->E0:I

    .line 174
    .line 175
    throw p1

    .line 176
    :cond_c
    :goto_1
    invoke-virtual {p0}, Lׅ/wx0;->W()V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_d
    if-eqz p0, :cond_f

    .line 181
    .line 182
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :cond_e
    if-eqz p0, :cond_f

    .line 191
    .line 192
    const-string p1, "-"

    .line 193
    .line 194
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 195
    .line 196
    .line 197
    :cond_f
    :goto_2
    return-void
.end method


# virtual methods
.method public final J0(Landroid/view/View;)I
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0d076f

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 19
    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 23
    .line 24
    invoke-direct {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f08027d

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const v0, 0x7f0d0770

    .line 39
    .line 40
    .line 41
    if-ne p1, v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Lcom/maxmpz/audioplayer/common/BaseActivity;

    .line 52
    .line 53
    if-eqz p1, :cond_1

    .line 54
    .line 55
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 56
    .line 57
    invoke-direct {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 58
    .line 59
    .line 60
    const p1, 0x7f08022e

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setMessage(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->show()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 68
    .line 69
    .line 70
    :cond_1
    :goto_0
    const/4 p1, 0x2

    .line 71
    return p1
.end method

.method public final synthetic l(Landroid/view/View;)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->D:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const v1, 0x7f0d0035

    .line 13
    .line 14
    .line 15
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->v:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iput-object v1, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->w:Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    const v1, 0x7f0d0033

    .line 31
    .line 32
    .line 33
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->t:Lcom/maxmpz/widget/StateBus;

    .line 38
    .line 39
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->u:Lcom/maxmpz/widget/MsgBus;

    .line 44
    .line 45
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/DSPScoreLayout;->u1()V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d00f1

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const p1, 0x7f0d0092

    .line 7
    .line 8
    .line 9
    if-eq p2, p1, :cond_1

    .line 10
    .line 11
    const p1, 0x7f0d008e

    .line 12
    .line 13
    .line 14
    if-eq p2, p1, :cond_1

    .line 15
    .line 16
    const p1, 0x7f0d0096

    .line 17
    .line 18
    .line 19
    if-eq p2, p1, :cond_1

    .line 20
    .line 21
    const p1, 0x7f0d02c8

    .line 22
    .line 23
    .line 24
    if-eq p2, p1, :cond_1

    .line 25
    .line 26
    const p1, 0x7f0d04f1

    .line 27
    .line 28
    .line 29
    if-ne p2, p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void

    .line 33
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/DSPScoreLayout;->u1()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->D:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->w:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->w:Lcom/maxmpz/widget/MsgBus;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->u:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->u:Lcom/maxmpz/widget/MsgBus;

    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onFinishInflate()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/tl;

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/4 v2, 0x0

    .line 11
    const v3, 0x7f01087b

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-direct {v0, v1, v2, v3, v4}, Lׅ/tl;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Lׅ/f30;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    invoke-direct {v1, v5, v2, v3, v4}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lׅ/tl;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v3, 0x7f01087c

    .line 37
    .line 38
    .line 39
    invoke-direct {v0, v1, v2, v3, v4}, Lׅ/tl;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lׅ/f30;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-direct {v1, v5, v2, v3, v4}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    .line 53
    .line 54
    new-instance v0, Lׅ/wx0;

    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const v3, 0x7f01087f

    .line 61
    .line 62
    .line 63
    invoke-direct {v0, v1, v3}, Lׅ/wx0;-><init>(Landroid/content/Context;I)V

    .line 64
    .line 65
    .line 66
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->G:Lׅ/wx0;

    .line 67
    .line 68
    new-instance v1, Lׅ/f30;

    .line 69
    .line 70
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    invoke-direct {v1, v5, v2, v3, v4}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 78
    .line 79
    .line 80
    new-instance v0, Lׅ/wx0;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    const v3, 0x7f010880

    .line 87
    .line 88
    .line 89
    invoke-direct {v0, v1, v3}, Lׅ/wx0;-><init>(Landroid/content/Context;I)V

    .line 90
    .line 91
    .line 92
    const-wide/16 v5, 0xfa

    .line 93
    .line 94
    iput-wide v5, v0, Lׅ/wx0;->F0:J

    .line 95
    .line 96
    iput-object v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->I:Lׅ/wx0;

    .line 97
    .line 98
    new-instance v1, Lׅ/f30;

    .line 99
    .line 100
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    invoke-direct {v1, v5, v2, v3, v4}, Lׅ/f30;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->D:Z

    .line 3
    .line 4
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/DSPScoreLayout;->D:Z

    .line 3
    .line 4
    return-void
.end method

.method public final u1()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->t:Lcom/maxmpz/widget/StateBus;

    .line 4
    .line 5
    const v2, 0x7f0d038a

    .line 6
    .line 7
    .line 8
    invoke-interface {v1, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Lׅ/m31;

    .line 13
    .line 14
    iget-object v2, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->t:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v3, 0x7f0d00a2

    .line 17
    .line 18
    .line 19
    invoke-interface {v2, v3}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lׅ/m22;

    .line 24
    .line 25
    iget-object v3, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->t:Lcom/maxmpz/widget/StateBus;

    .line 26
    .line 27
    const/4 v4, -0x1

    .line 28
    const v13, 0xbb80

    .line 29
    .line 30
    .line 31
    const/4 v15, 0x1

    .line 32
    const/16 v16, 0x0

    .line 33
    .line 34
    const-wide/32 v17, 0x4000000

    .line 35
    .line 36
    .line 37
    if-eqz v1, :cond_25

    .line 38
    .line 39
    iget-object v5, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 40
    .line 41
    iget v6, v1, Lׅ/m31;->Х:I

    .line 42
    .line 43
    const-wide/32 v19, 0x2000000

    .line 44
    .line 45
    .line 46
    iget v7, v1, Lׅ/m31;->y:I

    .line 47
    .line 48
    iget v8, v1, Lׅ/m31;->x:I

    .line 49
    .line 50
    if-nez v2, :cond_0

    .line 51
    .line 52
    :goto_0
    const/high16 v21, 0x100000

    .line 53
    .line 54
    const-wide/16 v22, 0x0

    .line 55
    .line 56
    const/high16 v26, 0x3f400000    # 0.75f

    .line 57
    .line 58
    const/16 v27, 0x2

    .line 59
    .line 60
    goto/16 :goto_d

    .line 61
    .line 62
    :cond_0
    const/high16 v21, 0x100000

    .line 63
    .line 64
    const-wide/16 v22, 0x0

    .line 65
    .line 66
    iget-wide v10, v1, Lׅ/m31;->В:J

    .line 67
    .line 68
    move-wide/from16 v24, v10

    .line 69
    .line 70
    const/high16 v12, 0x3f400000    # 0.75f

    .line 71
    .line 72
    iget-wide v9, v1, Lׅ/m31;->р:J

    .line 73
    .line 74
    sget-object v11, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 75
    .line 76
    invoke-virtual {v11}, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;->B()Z

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    if-eqz v11, :cond_1

    .line 81
    .line 82
    const/4 v11, 0x6

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    const/4 v11, 0x0

    .line 85
    :goto_1
    and-long v26, v24, v19

    .line 86
    .line 87
    cmp-long v28, v26, v22

    .line 88
    .line 89
    if-eqz v28, :cond_2

    .line 90
    .line 91
    add-int/lit8 v11, v11, 0x3

    .line 92
    .line 93
    :cond_2
    const-wide/32 v26, 0x800000

    .line 94
    .line 95
    .line 96
    and-long v26, v24, v26

    .line 97
    .line 98
    cmp-long v28, v26, v22

    .line 99
    .line 100
    if-eqz v28, :cond_3

    .line 101
    .line 102
    add-int/lit8 v11, v11, 0x5

    .line 103
    .line 104
    :cond_3
    const-wide/32 v26, 0x1000000

    .line 105
    .line 106
    .line 107
    and-long v26, v24, v26

    .line 108
    .line 109
    cmp-long v28, v26, v22

    .line 110
    .line 111
    if-eqz v28, :cond_4

    .line 112
    .line 113
    add-int/lit8 v11, v11, 0xa

    .line 114
    .line 115
    :cond_4
    const-wide/16 v26, 0x20

    .line 116
    .line 117
    and-long v26, v24, v26

    .line 118
    .line 119
    cmp-long v28, v26, v22

    .line 120
    .line 121
    if-eqz v28, :cond_5

    .line 122
    .line 123
    add-int/lit8 v11, v11, 0x3

    .line 124
    .line 125
    :cond_5
    const-wide/32 v26, 0x20000000

    .line 126
    .line 127
    .line 128
    and-long v26, v24, v26

    .line 129
    .line 130
    cmp-long v28, v26, v22

    .line 131
    .line 132
    if-eqz v28, :cond_6

    .line 133
    .line 134
    add-int/lit8 v11, v11, 0x3

    .line 135
    .line 136
    :cond_6
    const-wide/high16 v26, 0x1000000000000000L

    .line 137
    .line 138
    and-long v9, v9, v26

    .line 139
    .line 140
    cmp-long v26, v9, v22

    .line 141
    .line 142
    if-eqz v26, :cond_7

    .line 143
    .line 144
    add-int/lit8 v11, v11, 0x3

    .line 145
    .line 146
    :cond_7
    iget v9, v5, Lׅ/pz0;->B:I

    .line 147
    .line 148
    iget-object v5, v5, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 149
    .line 150
    invoke-static {v9}, Lׅ/cz0;->y(I)Z

    .line 151
    .line 152
    .line 153
    move-result v10

    .line 154
    const/high16 v26, 0x3f400000    # 0.75f

    .line 155
    .line 156
    const-string v12, "com.maxmpz.audioplayer/output.usbx"

    .line 157
    .line 158
    const/16 v27, 0x2

    .line 159
    .line 160
    const/4 v14, 0x3

    .line 161
    if-eqz v10, :cond_a

    .line 162
    .line 163
    if-eqz v9, :cond_9

    .line 164
    .line 165
    if-eq v9, v14, :cond_8

    .line 166
    .line 167
    goto :goto_2

    .line 168
    :cond_8
    iget-object v9, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 169
    .line 170
    invoke-static {v9, v12}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v9

    .line 174
    if-eqz v9, :cond_a

    .line 175
    .line 176
    iget v9, v1, Lׅ/m31;->p:I

    .line 177
    .line 178
    const v10, 0x3ff03ff0

    .line 179
    .line 180
    .line 181
    and-int/2addr v9, v10

    .line 182
    invoke-static {v9}, Ljava/lang/Integer;->bitCount(I)I

    .line 183
    .line 184
    .line 185
    move-result v9

    .line 186
    div-int/lit8 v9, v9, 0x2

    .line 187
    .line 188
    add-int/2addr v11, v9

    .line 189
    goto :goto_2

    .line 190
    :cond_9
    add-int/lit8 v11, v11, 0x5

    .line 191
    .line 192
    :cond_a
    :goto_2
    iget v9, v1, Lׅ/m31;->X:I

    .line 193
    .line 194
    packed-switch v9, :pswitch_data_0

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :pswitch_0
    add-int/lit8 v11, v11, 0x5

    .line 199
    .line 200
    :goto_3
    packed-switch v7, :pswitch_data_1

    .line 201
    .line 202
    .line 203
    goto :goto_4

    .line 204
    :pswitch_1
    add-int/lit8 v11, v11, 0x5

    .line 205
    .line 206
    :goto_4
    iget-object v9, v1, Lׅ/m31;->Р:Lׅ/w82;

    .line 207
    .line 208
    sget-object v10, Lׅ/w82;->O:Lׅ/w82;

    .line 209
    .line 210
    if-eq v9, v10, :cond_b

    .line 211
    .line 212
    sget-object v10, Lׅ/w82;->o:Lׅ/w82;

    .line 213
    .line 214
    if-ne v9, v10, :cond_c

    .line 215
    .line 216
    :cond_b
    add-int/lit8 v11, v11, 0x5

    .line 217
    .line 218
    :cond_c
    invoke-static {v6}, Lׅ/pl2;->m(I)I

    .line 219
    .line 220
    .line 221
    move-result v9

    .line 222
    invoke-static {v9}, Lׅ/pl2;->k(I)I

    .line 223
    .line 224
    .line 225
    move-result v9

    .line 226
    if-lez v9, :cond_e

    .line 227
    .line 228
    if-lez v6, :cond_d

    .line 229
    .line 230
    const/16 v10, 0x10

    .line 231
    .line 232
    invoke-static {v10}, Lׅ/pl2;->k(I)I

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    sub-int/2addr v9, v10

    .line 237
    int-to-float v9, v9

    .line 238
    mul-float v9, v9, v26

    .line 239
    .line 240
    invoke-static {v9}, Lkotlin/math/MathKt;->А(F)I

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    :goto_5
    add-int/2addr v11, v9

    .line 245
    goto :goto_6

    .line 246
    :cond_d
    if-gez v6, :cond_e

    .line 247
    .line 248
    invoke-static/range {v21 .. v21}, Lׅ/pl2;->k(I)I

    .line 249
    .line 250
    .line 251
    move-result v10

    .line 252
    sub-int/2addr v9, v10

    .line 253
    int-to-float v9, v9

    .line 254
    mul-float v9, v9, v26

    .line 255
    .line 256
    invoke-static {v9}, Lkotlin/math/MathKt;->А(F)I

    .line 257
    .line 258
    .line 259
    move-result v9

    .line 260
    goto :goto_5

    .line 261
    :cond_e
    :goto_6
    if-ne v6, v8, :cond_f

    .line 262
    .line 263
    add-int/lit8 v11, v11, 0xb

    .line 264
    .line 265
    goto :goto_7

    .line 266
    :cond_f
    and-long v9, v24, v17

    .line 267
    .line 268
    cmp-long v28, v9, v22

    .line 269
    .line 270
    if-eqz v28, :cond_10

    .line 271
    .line 272
    add-int/lit8 v11, v11, 0x5

    .line 273
    .line 274
    if-gez v8, :cond_10

    .line 275
    .line 276
    invoke-static {v8}, Lׅ/pl2;->m(I)I

    .line 277
    .line 278
    .line 279
    move-result v9

    .line 280
    invoke-static {v9}, Lׅ/pl2;->k(I)I

    .line 281
    .line 282
    .line 283
    move-result v9

    .line 284
    if-lez v9, :cond_10

    .line 285
    .line 286
    invoke-static/range {v21 .. v21}, Lׅ/pl2;->k(I)I

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    sub-int/2addr v9, v10

    .line 291
    div-int/lit8 v9, v9, 0x2

    .line 292
    .line 293
    add-int/2addr v11, v9

    .line 294
    :cond_10
    :goto_7
    const-wide/32 v9, 0x8000000

    .line 295
    .line 296
    .line 297
    and-long v9, v24, v9

    .line 298
    .line 299
    cmp-long v24, v9, v22

    .line 300
    .line 301
    if-eqz v24, :cond_11

    .line 302
    .line 303
    add-int/lit8 v11, v11, 0xa

    .line 304
    .line 305
    :cond_11
    iget v9, v2, Lׅ/m22;->t:I

    .line 306
    .line 307
    if-ne v9, v6, :cond_12

    .line 308
    .line 309
    add-int/lit8 v11, v11, 0xb

    .line 310
    .line 311
    :cond_12
    iget v6, v2, Lׅ/m22;->u:I

    .line 312
    .line 313
    packed-switch v6, :pswitch_data_2

    .line 314
    .line 315
    .line 316
    iget v9, v2, Lׅ/m22;->v:I

    .line 317
    .line 318
    if-lez v9, :cond_13

    .line 319
    .line 320
    goto :goto_8

    .line 321
    :cond_13
    invoke-static {v6}, Lׅ/yn1;->К(I)I

    .line 322
    .line 323
    .line 324
    move-result v9

    .line 325
    :goto_8
    div-int/lit8 v6, v9, 0x8

    .line 326
    .line 327
    add-int/2addr v6, v11

    .line 328
    goto :goto_9

    .line 329
    :pswitch_2
    add-int/lit8 v6, v11, 0x4

    .line 330
    .line 331
    const/4 v9, 0x1

    .line 332
    :goto_9
    invoke-static {v7}, Lׅ/yn1;->К(I)I

    .line 333
    .line 334
    .line 335
    move-result v10

    .line 336
    if-lt v10, v9, :cond_14

    .line 337
    .line 338
    add-int/lit8 v6, v6, 0xa

    .line 339
    .line 340
    :cond_14
    iget-boolean v10, v2, Lׅ/m22;->L:Z

    .line 341
    .line 342
    if-eqz v10, :cond_15

    .line 343
    .line 344
    add-int/lit8 v6, v6, 0x3

    .line 345
    .line 346
    :cond_15
    sget-object v10, Lׅ/z30;->Р:Lׅ/es2;

    .line 347
    .line 348
    iget v11, v2, Lׅ/m22;->I:I

    .line 349
    .line 350
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 351
    .line 352
    .line 353
    invoke-static {v11}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 354
    .line 355
    .line 356
    move-result-object v10

    .line 357
    if-nez v10, :cond_16

    .line 358
    .line 359
    iget v10, v2, Lׅ/m22;->e:I

    .line 360
    .line 361
    invoke-static {v10}, Lׅ/es2;->X(I)Lׅ/z30;

    .line 362
    .line 363
    .line 364
    move-result-object v10

    .line 365
    :cond_16
    if-eqz v10, :cond_18

    .line 366
    .line 367
    iget v11, v10, Lׅ/z30;->H:I

    .line 368
    .line 369
    add-int/2addr v6, v11

    .line 370
    sget-object v11, Lׅ/z30;->p:Lׅ/z30;

    .line 371
    .line 372
    if-eq v10, v11, :cond_17

    .line 373
    .line 374
    sget-object v11, Lׅ/z30;->р:Lׅ/z30;

    .line 375
    .line 376
    if-ne v10, v11, :cond_18

    .line 377
    .line 378
    :cond_17
    iget-object v10, v2, Lׅ/m22;->J:Ljava/lang/String;

    .line 379
    .line 380
    if-eqz v10, :cond_18

    .line 381
    .line 382
    const-string v11, " alac"

    .line 383
    .line 384
    invoke-static {v11, v10}, Lkotlin/text/StringsKt;->Х(Ljava/lang/String;Ljava/lang/CharSequence;)Z

    .line 385
    .line 386
    .line 387
    move-result v10

    .line 388
    if-ne v10, v15, :cond_18

    .line 389
    .line 390
    sget-object v10, Lׅ/z30;->О:Lׅ/z30;

    .line 391
    .line 392
    iget v10, v10, Lׅ/z30;->H:I

    .line 393
    .line 394
    add-int/2addr v6, v10

    .line 395
    :cond_18
    iget-object v5, v5, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 396
    .line 397
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 398
    .line 399
    .line 400
    move-result v10

    .line 401
    const v11, -0x30a068b9

    .line 402
    .line 403
    .line 404
    if-eq v10, v11, :cond_1c

    .line 405
    .line 406
    const v11, 0x75d735d6

    .line 407
    .line 408
    .line 409
    if-eq v10, v11, :cond_1b

    .line 410
    .line 411
    const v11, 0x75e048db

    .line 412
    .line 413
    .line 414
    if-eq v10, v11, :cond_19

    .line 415
    .line 416
    goto :goto_a

    .line 417
    :cond_19
    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    move-result v5

    .line 421
    if-nez v5, :cond_1a

    .line 422
    .line 423
    goto :goto_a

    .line 424
    :cond_1a
    add-int/lit8 v6, v6, 0x5

    .line 425
    .line 426
    goto :goto_a

    .line 427
    :cond_1b
    const-string v10, "com.maxmpz.audioplayer/output.athd"

    .line 428
    .line 429
    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    move-result v5

    .line 433
    if-nez v5, :cond_1a

    .line 434
    .line 435
    goto :goto_a

    .line 436
    :cond_1c
    const-string v10, "com.maxmpz.audioplayer/output.aa"

    .line 437
    .line 438
    invoke-virtual {v5, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 439
    .line 440
    .line 441
    move-result v5

    .line 442
    if-nez v5, :cond_1d

    .line 443
    .line 444
    goto :goto_a

    .line 445
    :cond_1d
    add-int/lit8 v6, v6, 0x3

    .line 446
    .line 447
    :goto_a
    if-lez v8, :cond_24

    .line 448
    .line 449
    const v5, 0x7f0d04ff

    .line 450
    .line 451
    .line 452
    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 453
    .line 454
    .line 455
    move-result v5

    .line 456
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 457
    .line 458
    .line 459
    move-result v5

    .line 460
    if-eqz v5, :cond_22

    .line 461
    .line 462
    if-ge v5, v8, :cond_1f

    .line 463
    .line 464
    int-to-float v10, v8

    .line 465
    int-to-float v11, v5

    .line 466
    div-float/2addr v10, v11

    .line 467
    int-to-float v11, v14

    .line 468
    mul-float v10, v10, v11

    .line 469
    .line 470
    float-to-double v10, v10

    .line 471
    invoke-static {v10, v11}, Ljava/lang/Math;->ceil(D)D

    .line 472
    .line 473
    .line 474
    move-result-wide v10

    .line 475
    double-to-float v10, v10

    .line 476
    float-to-int v10, v10

    .line 477
    const/16 v11, 0x18

    .line 478
    .line 479
    if-le v10, v11, :cond_1e

    .line 480
    .line 481
    const/16 v10, 0x18

    .line 482
    .line 483
    :cond_1e
    sub-int/2addr v6, v10

    .line 484
    :cond_1f
    if-eq v5, v8, :cond_22

    .line 485
    .line 486
    rem-int/2addr v8, v13

    .line 487
    if-nez v8, :cond_20

    .line 488
    .line 489
    const/4 v8, 0x1

    .line 490
    goto :goto_b

    .line 491
    :cond_20
    const/4 v8, 0x0

    .line 492
    :goto_b
    rem-int/2addr v5, v13

    .line 493
    if-nez v5, :cond_21

    .line 494
    .line 495
    const/4 v5, 0x1

    .line 496
    goto :goto_c

    .line 497
    :cond_21
    const/4 v5, 0x0

    .line 498
    :goto_c
    if-eq v8, v5, :cond_22

    .line 499
    .line 500
    add-int/lit8 v6, v6, -0x8

    .line 501
    .line 502
    :cond_22
    const v5, 0x7f0d04fe

    .line 503
    .line 504
    .line 505
    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    if-eq v3, v4, :cond_24

    .line 510
    .line 511
    invoke-static {v3}, Lׅ/yn1;->К(I)I

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    invoke-static {v7}, Lׅ/yn1;->К(I)I

    .line 516
    .line 517
    .line 518
    move-result v5

    .line 519
    if-ge v3, v5, :cond_23

    .line 520
    .line 521
    add-int/lit8 v6, v6, -0x6

    .line 522
    .line 523
    :cond_23
    if-ge v3, v9, :cond_24

    .line 524
    .line 525
    add-int/lit8 v6, v6, -0x6

    .line 526
    .line 527
    :cond_24
    if-gez v6, :cond_26

    .line 528
    .line 529
    :goto_d
    const/4 v6, 0x0

    .line 530
    goto :goto_e

    .line 531
    :cond_25
    const-wide/32 v19, 0x2000000

    .line 532
    .line 533
    .line 534
    goto/16 :goto_0

    .line 535
    .line 536
    :cond_26
    :goto_e
    iget-object v3, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->v:Lcom/maxmpz/widget/StateBus;

    .line 537
    .line 538
    if-eqz v1, :cond_28

    .line 539
    .line 540
    if-nez v2, :cond_27

    .line 541
    .line 542
    goto :goto_f

    .line 543
    :cond_27
    iget-wide v7, v1, Lׅ/m31;->В:J

    .line 544
    .line 545
    iget-wide v9, v1, Lׅ/m31;->р:J

    .line 546
    .line 547
    const v5, 0x7f0d05af

    .line 548
    .line 549
    .line 550
    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 551
    .line 552
    .line 553
    move-result v5

    .line 554
    if-nez v5, :cond_29

    .line 555
    .line 556
    :cond_28
    :goto_f
    const/4 v2, 0x0

    .line 557
    goto/16 :goto_20

    .line 558
    .line 559
    :cond_29
    and-long v11, v7, v17

    .line 560
    .line 561
    cmp-long v5, v11, v22

    .line 562
    .line 563
    if-eqz v5, :cond_2a

    .line 564
    .line 565
    const/16 v5, 0xf

    .line 566
    .line 567
    goto :goto_10

    .line 568
    :cond_2a
    const/4 v5, 0x0

    .line 569
    :goto_10
    const-wide v11, 0x80000000L

    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    and-long/2addr v9, v11

    .line 575
    cmp-long v11, v9, v22

    .line 576
    .line 577
    if-eqz v11, :cond_2b

    .line 578
    .line 579
    add-int/lit8 v5, v5, 0x5

    .line 580
    .line 581
    :cond_2b
    and-long v9, v7, v19

    .line 582
    .line 583
    cmp-long v11, v9, v22

    .line 584
    .line 585
    if-eqz v11, :cond_2c

    .line 586
    .line 587
    add-int/lit8 v5, v5, 0xf

    .line 588
    .line 589
    :cond_2c
    iget-object v9, v1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 590
    .line 591
    iget-object v9, v9, Lׅ/pz0;->А:Ljava/lang/String;

    .line 592
    .line 593
    if-eqz v9, :cond_2e

    .line 594
    .line 595
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 596
    .line 597
    .line 598
    move-result v9

    .line 599
    if-nez v9, :cond_2d

    .line 600
    .line 601
    goto :goto_11

    .line 602
    :cond_2d
    add-int/lit8 v5, v5, 0xa

    .line 603
    .line 604
    :cond_2e
    :goto_11
    iget v2, v2, Lׅ/m22;->t:I

    .line 605
    .line 606
    iget v9, v1, Lׅ/m31;->Х:I

    .line 607
    .line 608
    if-eq v2, v9, :cond_2f

    .line 609
    .line 610
    const/4 v2, 0x1

    .line 611
    goto :goto_12

    .line 612
    :cond_2f
    const/4 v2, 0x0

    .line 613
    :goto_12
    if-eqz v2, :cond_30

    .line 614
    .line 615
    add-int/lit8 v5, v5, 0x3

    .line 616
    .line 617
    :cond_30
    if-eqz v2, :cond_31

    .line 618
    .line 619
    sget-object v2, Lׅ/p20;->O1:Lׅ/pt1;

    .line 620
    .line 621
    iget v2, v2, Lׅ/zf0;->А:I

    .line 622
    .line 623
    if-eqz v2, :cond_31

    .line 624
    .line 625
    add-int/lit8 v5, v5, 0x3

    .line 626
    .line 627
    :cond_31
    if-le v9, v13, :cond_32

    .line 628
    .line 629
    div-int/2addr v9, v13

    .line 630
    :goto_13
    add-int/2addr v5, v9

    .line 631
    goto :goto_14

    .line 632
    :cond_32
    if-gez v9, :cond_33

    .line 633
    .line 634
    invoke-static/range {v21 .. v21}, Lׅ/pl2;->l(I)I

    .line 635
    .line 636
    .line 637
    move-result v2

    .line 638
    div-int/2addr v9, v2

    .line 639
    goto :goto_13

    .line 640
    :cond_33
    :goto_14
    const-wide/16 v9, 0x80

    .line 641
    .line 642
    and-long/2addr v9, v7

    .line 643
    cmp-long v2, v9, v22

    .line 644
    .line 645
    if-eqz v2, :cond_34

    .line 646
    .line 647
    add-int/lit8 v5, v5, 0x5

    .line 648
    .line 649
    :cond_34
    const-wide/16 v9, 0x10

    .line 650
    .line 651
    and-long/2addr v7, v9

    .line 652
    cmp-long v2, v7, v22

    .line 653
    .line 654
    if-eqz v2, :cond_35

    .line 655
    .line 656
    const/4 v2, 0x1

    .line 657
    goto :goto_15

    .line 658
    :cond_35
    const/4 v2, 0x0

    .line 659
    :goto_15
    if-eqz v2, :cond_36

    .line 660
    .line 661
    add-int/lit8 v5, v5, 0x5

    .line 662
    .line 663
    :cond_36
    if-eqz v2, :cond_37

    .line 664
    .line 665
    const v2, 0x7f0d058e

    .line 666
    .line 667
    .line 668
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 669
    .line 670
    .line 671
    move-result v2

    .line 672
    if-eqz v2, :cond_37

    .line 673
    .line 674
    add-int/lit8 v5, v5, 0x2

    .line 675
    .line 676
    :cond_37
    const v2, 0x7f0d010a

    .line 677
    .line 678
    .line 679
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 680
    .line 681
    .line 682
    move-result v2

    .line 683
    if-eqz v2, :cond_38

    .line 684
    .line 685
    add-int/lit8 v5, v5, 0x3

    .line 686
    .line 687
    :cond_38
    const v2, 0x7f0d010b

    .line 688
    .line 689
    .line 690
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    if-eqz v2, :cond_39

    .line 695
    .line 696
    add-int/lit8 v5, v5, 0x2

    .line 697
    .line 698
    :cond_39
    const v2, 0x7f0d010c

    .line 699
    .line 700
    .line 701
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 702
    .line 703
    .line 704
    move-result v2

    .line 705
    if-eqz v2, :cond_3a

    .line 706
    .line 707
    add-int/lit8 v5, v5, 0x1

    .line 708
    .line 709
    :cond_3a
    const v2, 0x7f0d0110

    .line 710
    .line 711
    .line 712
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 713
    .line 714
    .line 715
    move-result v2

    .line 716
    if-eqz v2, :cond_3b

    .line 717
    .line 718
    add-int/lit8 v5, v5, 0x3

    .line 719
    .line 720
    :cond_3b
    const v2, 0x7f0d010d

    .line 721
    .line 722
    .line 723
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 724
    .line 725
    .line 726
    move-result v2

    .line 727
    const/high16 v7, 0x3f000000    # 0.5f

    .line 728
    .line 729
    const/4 v8, 0x0

    .line 730
    if-eqz v2, :cond_3c

    .line 731
    .line 732
    const v2, 0x7f0d0122

    .line 733
    .line 734
    .line 735
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    invoke-static {v2, v8, v7}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 740
    .line 741
    .line 742
    move-result v2

    .line 743
    const/high16 v9, 0x41000000    # 8.0f

    .line 744
    .line 745
    mul-float v2, v2, v9

    .line 746
    .line 747
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 748
    .line 749
    .line 750
    move-result v2

    .line 751
    add-int/2addr v5, v2

    .line 752
    :cond_3c
    const v2, 0x7f0d0114

    .line 753
    .line 754
    .line 755
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 756
    .line 757
    .line 758
    move-result v2

    .line 759
    cmpg-float v2, v2, v7

    .line 760
    .line 761
    if-nez v2, :cond_3d

    .line 762
    .line 763
    goto :goto_16

    .line 764
    :cond_3d
    add-int/lit8 v5, v5, 0x1

    .line 765
    .line 766
    :goto_16
    const v2, 0x7f0d0108

    .line 767
    .line 768
    .line 769
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 770
    .line 771
    .line 772
    move-result v2

    .line 773
    const v9, 0x7f0d0109

    .line 774
    .line 775
    .line 776
    invoke-interface {v3, v9}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 777
    .line 778
    .line 779
    move-result v9

    .line 780
    const v10, 0x7f0d047b

    .line 781
    .line 782
    .line 783
    invoke-interface {v3, v10}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 784
    .line 785
    .line 786
    move-result v10

    .line 787
    if-eqz v9, :cond_3e

    .line 788
    .line 789
    const v9, 0x7f0d0484

    .line 790
    .line 791
    .line 792
    invoke-interface {v3, v9}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 793
    .line 794
    .line 795
    move-result-object v9

    .line 796
    check-cast v9, [Lcom/maxmpz/dsp/data/Band;

    .line 797
    .line 798
    if-eqz v9, :cond_3e

    .line 799
    .line 800
    array-length v11, v9

    .line 801
    const/4 v12, 0x2

    .line 802
    if-lt v11, v12, :cond_3e

    .line 803
    .line 804
    aget-object v11, v9, v16

    .line 805
    .line 806
    iget v11, v11, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 807
    .line 808
    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    .line 809
    .line 810
    .line 811
    move-result v11

    .line 812
    const/high16 v12, 0x3f400000    # 0.75f

    .line 813
    .line 814
    invoke-static {v11, v8, v12}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 815
    .line 816
    .line 817
    move-result v11

    .line 818
    const/high16 v12, 0x41700000    # 15.0f

    .line 819
    .line 820
    mul-float v11, v11, v12

    .line 821
    .line 822
    invoke-static {v11}, Lkotlin/math/MathKt;->А(F)I

    .line 823
    .line 824
    .line 825
    move-result v11

    .line 826
    add-int/2addr v11, v5

    .line 827
    aget-object v5, v9, v15

    .line 828
    .line 829
    iget v5, v5, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 830
    .line 831
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 832
    .line 833
    .line 834
    move-result v5

    .line 835
    invoke-static {v5, v8, v7}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 836
    .line 837
    .line 838
    move-result v5

    .line 839
    const/high16 v7, 0x41200000    # 10.0f

    .line 840
    .line 841
    mul-float v5, v5, v7

    .line 842
    .line 843
    invoke-static {v5}, Lkotlin/math/MathKt;->А(F)I

    .line 844
    .line 845
    .line 846
    move-result v5

    .line 847
    add-int/2addr v5, v11

    .line 848
    :cond_3e
    if-eqz v2, :cond_45

    .line 849
    .line 850
    const v2, 0x7f0d047a

    .line 851
    .line 852
    .line 853
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v2

    .line 857
    check-cast v2, [Lcom/maxmpz/dsp/data/Band;

    .line 858
    .line 859
    if-eqz v2, :cond_45

    .line 860
    .line 861
    array-length v7, v2

    .line 862
    const/4 v9, 0x0

    .line 863
    const/4 v11, 0x0

    .line 864
    const/4 v12, 0x0

    .line 865
    :goto_17
    if-ge v9, v7, :cond_44

    .line 866
    .line 867
    aget-object v13, v2, v9

    .line 868
    .line 869
    invoke-virtual {v13}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 870
    .line 871
    .line 872
    move-result v14

    .line 873
    if-eq v14, v12, :cond_43

    .line 874
    .line 875
    iget v12, v13, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 876
    .line 877
    cmpg-float v12, v12, v8

    .line 878
    .line 879
    if-nez v12, :cond_3f

    .line 880
    .line 881
    goto :goto_19

    .line 882
    :cond_3f
    const v12, 0x3fe66666    # 1.8f

    .line 883
    .line 884
    .line 885
    add-float/2addr v11, v12

    .line 886
    if-eqz v10, :cond_41

    .line 887
    .line 888
    invoke-virtual {v13}, Lcom/maxmpz/dsp/data/Band;->А()F

    .line 889
    .line 890
    .line 891
    move-result v12

    .line 892
    const/high16 v14, 0x3fc00000    # 1.5f

    .line 893
    .line 894
    cmpg-float v12, v12, v14

    .line 895
    .line 896
    if-nez v12, :cond_40

    .line 897
    .line 898
    goto :goto_18

    .line 899
    :cond_40
    add-float/2addr v11, v14

    .line 900
    :cond_41
    :goto_18
    if-eqz v10, :cond_42

    .line 901
    .line 902
    invoke-virtual {v13}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 903
    .line 904
    .line 905
    move-result v12

    .line 906
    if-eq v12, v4, :cond_42

    .line 907
    .line 908
    const/high16 v4, 0x40100000    # 2.25f

    .line 909
    .line 910
    add-float/2addr v11, v4

    .line 911
    :cond_42
    invoke-virtual {v13}, Lcom/maxmpz/dsp/data/Band;->A()I

    .line 912
    .line 913
    .line 914
    move-result v4

    .line 915
    :goto_19
    invoke-virtual {v13}, Lcom/maxmpz/dsp/data/Band;->B()I

    .line 916
    .line 917
    .line 918
    move-result v12

    .line 919
    :cond_43
    add-int/lit8 v9, v9, 0x1

    .line 920
    .line 921
    goto :goto_17

    .line 922
    :cond_44
    invoke-static {v11}, Lkotlin/math/MathKt;->А(F)I

    .line 923
    .line 924
    .line 925
    move-result v2

    .line 926
    add-int/2addr v5, v2

    .line 927
    :cond_45
    const v2, 0x7f0d0105

    .line 928
    .line 929
    .line 930
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 931
    .line 932
    .line 933
    move-result v2

    .line 934
    cmpg-float v2, v2, v8

    .line 935
    .line 936
    if-nez v2, :cond_46

    .line 937
    .line 938
    goto :goto_1a

    .line 939
    :cond_46
    add-int/lit8 v5, v5, 0x2

    .line 940
    .line 941
    :goto_1a
    const v2, 0x7f0d0115

    .line 942
    .line 943
    .line 944
    invoke-interface {v3, v2}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 945
    .line 946
    .line 947
    move-result v2

    .line 948
    cmpl-float v4, v2, v8

    .line 949
    .line 950
    if-lez v4, :cond_47

    .line 951
    .line 952
    add-int/lit8 v5, v5, 0x1

    .line 953
    .line 954
    :cond_47
    const/high16 v4, 0x40400000    # 3.0f

    .line 955
    .line 956
    mul-float v2, v2, v4

    .line 957
    .line 958
    invoke-static {v2}, Lkotlin/math/MathKt;->А(F)I

    .line 959
    .line 960
    .line 961
    move-result v2

    .line 962
    add-int/2addr v2, v5

    .line 963
    const v4, 0x7f0d042a

    .line 964
    .line 965
    .line 966
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v4

    .line 970
    if-eqz v4, :cond_49

    .line 971
    .line 972
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 973
    .line 974
    .line 975
    move-result v4

    .line 976
    if-nez v4, :cond_48

    .line 977
    .line 978
    goto :goto_1b

    .line 979
    :cond_48
    add-int/lit8 v2, v2, 0x4

    .line 980
    .line 981
    :cond_49
    :goto_1b
    const v4, 0x7f0d05a4

    .line 982
    .line 983
    .line 984
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 985
    .line 986
    .line 987
    move-result v4

    .line 988
    const v5, 0x7f0d0557

    .line 989
    .line 990
    .line 991
    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 992
    .line 993
    .line 994
    move-result v5

    .line 995
    if-eqz v4, :cond_4b

    .line 996
    .line 997
    if-nez v5, :cond_4b

    .line 998
    .line 999
    const v4, 0x7f0d0118

    .line 1000
    .line 1001
    .line 1002
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 1003
    .line 1004
    .line 1005
    move-result-object v4

    .line 1006
    if-eqz v4, :cond_4b

    .line 1007
    .line 1008
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1009
    .line 1010
    .line 1011
    move-result v4

    .line 1012
    if-nez v4, :cond_4a

    .line 1013
    .line 1014
    goto :goto_1c

    .line 1015
    :cond_4a
    add-int/lit8 v2, v2, 0xa

    .line 1016
    .line 1017
    :cond_4b
    :goto_1c
    const v4, 0x7f0d0429

    .line 1018
    .line 1019
    .line 1020
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 1021
    .line 1022
    .line 1023
    move-result v3

    .line 1024
    invoke-static {v3}, Lׅ/cz0;->y(I)Z

    .line 1025
    .line 1026
    .line 1027
    move-result v3

    .line 1028
    if-eqz v3, :cond_4c

    .line 1029
    .line 1030
    add-int/lit8 v2, v2, 0x5

    .line 1031
    .line 1032
    :cond_4c
    const/16 v3, 0xa

    .line 1033
    .line 1034
    if-eq v5, v3, :cond_4e

    .line 1035
    .line 1036
    const/16 v3, 0x14

    .line 1037
    .line 1038
    if-eq v5, v3, :cond_4d

    .line 1039
    .line 1040
    goto :goto_1d

    .line 1041
    :cond_4d
    add-int/lit8 v2, v2, 0x7

    .line 1042
    .line 1043
    goto :goto_1d

    .line 1044
    :cond_4e
    add-int/lit8 v2, v2, 0x5

    .line 1045
    .line 1046
    :goto_1d
    sget-object v3, Lׅ/p20;->P1:Lׅ/pt1;

    .line 1047
    .line 1048
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1049
    .line 1050
    if-eqz v3, :cond_4f

    .line 1051
    .line 1052
    add-int/lit8 v2, v2, 0x2

    .line 1053
    .line 1054
    :cond_4f
    sget-object v3, Lׅ/p20;->t:Lׅ/pt1;

    .line 1055
    .line 1056
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1057
    .line 1058
    if-eqz v3, :cond_50

    .line 1059
    .line 1060
    add-int/lit8 v2, v2, 0x3

    .line 1061
    .line 1062
    :cond_50
    sget-object v3, Lׅ/p20;->C:Lׅ/mt1;

    .line 1063
    .line 1064
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1065
    .line 1066
    if-eqz v3, :cond_51

    .line 1067
    .line 1068
    add-int/lit8 v2, v2, 0x2

    .line 1069
    .line 1070
    :cond_51
    sget-object v3, Lׅ/p20;->С:Lׅ/mt1;

    .line 1071
    .line 1072
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1073
    .line 1074
    if-eqz v3, :cond_52

    .line 1075
    .line 1076
    add-int/lit8 v2, v2, 0x2

    .line 1077
    .line 1078
    :cond_52
    sget-object v3, Lׅ/p20;->p:Lׅ/pt1;

    .line 1079
    .line 1080
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1081
    .line 1082
    if-lez v3, :cond_53

    .line 1083
    .line 1084
    add-int/lit8 v2, v2, 0x2

    .line 1085
    .line 1086
    :cond_53
    sget-object v3, Lׅ/p20;->P:Lׅ/pt1;

    .line 1087
    .line 1088
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1089
    .line 1090
    if-lez v3, :cond_54

    .line 1091
    .line 1092
    add-int/lit8 v2, v2, 0x2

    .line 1093
    .line 1094
    :cond_54
    sget-object v3, Lׅ/p20;->m2:Lׅ/pt1;

    .line 1095
    .line 1096
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1097
    .line 1098
    if-eqz v3, :cond_55

    .line 1099
    .line 1100
    add-int/lit8 v2, v2, 0x1

    .line 1101
    .line 1102
    :cond_55
    sget-object v3, Lׅ/p20;->n2:Lׅ/pt1;

    .line 1103
    .line 1104
    iget v3, v3, Lׅ/zf0;->А:I

    .line 1105
    .line 1106
    if-eqz v3, :cond_56

    .line 1107
    .line 1108
    add-int/lit8 v2, v2, 0x1

    .line 1109
    .line 1110
    :cond_56
    sget-object v3, Lׅ/p20;->s0:Lׅ/mt1;

    .line 1111
    .line 1112
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1113
    .line 1114
    if-eqz v3, :cond_57

    .line 1115
    .line 1116
    add-int/lit8 v2, v2, 0x1

    .line 1117
    .line 1118
    :cond_57
    sget-object v3, Lׅ/p20;->r0:Lׅ/mt1;

    .line 1119
    .line 1120
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1121
    .line 1122
    if-eqz v3, :cond_58

    .line 1123
    .line 1124
    add-int/lit8 v2, v2, 0x1

    .line 1125
    .line 1126
    :cond_58
    sget-object v3, Lׅ/p20;->t0:Lׅ/mt1;

    .line 1127
    .line 1128
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1129
    .line 1130
    if-eqz v3, :cond_59

    .line 1131
    .line 1132
    add-int/lit8 v2, v2, 0x1

    .line 1133
    .line 1134
    :cond_59
    sget-object v3, Lׅ/p20;->w2:Lׅ/mt1;

    .line 1135
    .line 1136
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1137
    .line 1138
    if-eqz v3, :cond_5a

    .line 1139
    .line 1140
    add-int/lit8 v2, v2, 0x1

    .line 1141
    .line 1142
    :cond_5a
    sget-object v3, Lׅ/p20;->A0:Lׅ/mt1;

    .line 1143
    .line 1144
    iget-boolean v3, v3, Lׅ/hh;->А:Z

    .line 1145
    .line 1146
    if-eqz v3, :cond_5b

    .line 1147
    .line 1148
    add-int/lit8 v2, v2, 0x1

    .line 1149
    .line 1150
    :cond_5b
    iget-object v1, v1, Lׅ/m31;->Р:Lׅ/w82;

    .line 1151
    .line 1152
    sget-object v3, Lׅ/w82;->О:Lׅ/w82;

    .line 1153
    .line 1154
    if-ne v1, v3, :cond_5c

    .line 1155
    .line 1156
    :goto_1e
    add-int/lit8 v2, v2, 0x5

    .line 1157
    .line 1158
    goto :goto_1f

    .line 1159
    :cond_5c
    sget-object v3, Lׅ/w82;->p:Lׅ/w82;

    .line 1160
    .line 1161
    if-ne v1, v3, :cond_5d

    .line 1162
    .line 1163
    goto :goto_1e

    .line 1164
    :cond_5d
    :goto_1f
    if-gez v2, :cond_5e

    .line 1165
    .line 1166
    goto/16 :goto_f

    .line 1167
    .line 1168
    :cond_5e
    :goto_20
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1169
    .line 1170
    .line 1171
    move-result-wide v3

    .line 1172
    iget-boolean v1, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->z:Z

    .line 1173
    .line 1174
    iget v5, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->F:I

    .line 1175
    .line 1176
    if-eq v6, v5, :cond_5f

    .line 1177
    .line 1178
    const/4 v7, 0x1

    .line 1179
    goto :goto_21

    .line 1180
    :cond_5f
    const/4 v7, 0x0

    .line 1181
    :goto_21
    iget v8, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->E:I

    .line 1182
    .line 1183
    if-eq v2, v8, :cond_60

    .line 1184
    .line 1185
    const/4 v8, 0x1

    .line 1186
    goto :goto_22

    .line 1187
    :cond_60
    const/4 v8, 0x0

    .line 1188
    :goto_22
    if-nez v1, :cond_62

    .line 1189
    .line 1190
    sget-wide v9, Lׅ/pl2;->К:J

    .line 1191
    .line 1192
    cmp-long v11, v9, v22

    .line 1193
    .line 1194
    if-eqz v11, :cond_61

    .line 1195
    .line 1196
    sub-long v9, v3, v9

    .line 1197
    .line 1198
    const-wide/32 v11, 0xea60

    .line 1199
    .line 1200
    .line 1201
    cmp-long v13, v9, v11

    .line 1202
    .line 1203
    if-ltz v13, :cond_62

    .line 1204
    .line 1205
    :cond_61
    const/4 v9, 0x1

    .line 1206
    goto :goto_23

    .line 1207
    :cond_62
    const/4 v9, 0x0

    .line 1208
    :goto_23
    sput-wide v3, Lׅ/pl2;->К:J

    .line 1209
    .line 1210
    iput-boolean v15, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->z:Z

    .line 1211
    .line 1212
    iget-object v3, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->G:Lׅ/wx0;

    .line 1213
    .line 1214
    if-nez v9, :cond_64

    .line 1215
    .line 1216
    if-eqz v5, :cond_63

    .line 1217
    .line 1218
    if-eqz v7, :cond_63

    .line 1219
    .line 1220
    goto :goto_24

    .line 1221
    :cond_63
    const/4 v4, 0x0

    .line 1222
    goto :goto_25

    .line 1223
    :cond_64
    :goto_24
    const/4 v4, 0x1

    .line 1224
    :goto_25
    if-eqz v1, :cond_66

    .line 1225
    .line 1226
    if-eqz v7, :cond_65

    .line 1227
    .line 1228
    goto :goto_26

    .line 1229
    :cond_65
    const/4 v5, 0x0

    .line 1230
    goto :goto_27

    .line 1231
    :cond_66
    :goto_26
    const/4 v5, 0x1

    .line 1232
    :goto_27
    invoke-static {v3, v6, v4, v5}, Lcom/maxmpz/widget/player/DSPScoreLayout;->v1(Lׅ/wx0;IZZ)V

    .line 1233
    .line 1234
    .line 1235
    iget-object v3, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->I:Lׅ/wx0;

    .line 1236
    .line 1237
    if-nez v9, :cond_68

    .line 1238
    .line 1239
    iget v4, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->E:I

    .line 1240
    .line 1241
    if-eqz v4, :cond_67

    .line 1242
    .line 1243
    if-eqz v8, :cond_67

    .line 1244
    .line 1245
    goto :goto_28

    .line 1246
    :cond_67
    const/4 v4, 0x0

    .line 1247
    goto :goto_29

    .line 1248
    :cond_68
    :goto_28
    const/4 v4, 0x1

    .line 1249
    :goto_29
    if-eqz v1, :cond_6a

    .line 1250
    .line 1251
    if-eqz v8, :cond_69

    .line 1252
    .line 1253
    goto :goto_2a

    .line 1254
    :cond_69
    const/4 v15, 0x0

    .line 1255
    :cond_6a
    :goto_2a
    invoke-static {v3, v2, v4, v15}, Lcom/maxmpz/widget/player/DSPScoreLayout;->v1(Lׅ/wx0;IZZ)V

    .line 1256
    .line 1257
    .line 1258
    iput v6, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->F:I

    .line 1259
    .line 1260
    iput v2, v0, Lcom/maxmpz/widget/player/DSPScoreLayout;->E:I

    .line 1261
    .line 1262
    return-void

    .line 1263
    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    :pswitch_data_1
    .packed-switch 0x16
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    :pswitch_data_2
    .packed-switch 0x16
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch
.end method

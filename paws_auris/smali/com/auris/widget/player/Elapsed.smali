.class public Lcom/auris/widget/player/Elapsed;
.super Lcom/auris/widget/base/FastTextView;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;
.implements Lcom/auris/widget/MsgBusSubscriber;


# instance fields
.field public final A0:Landroid/database/CharArrayBuffer;

.field public B0:Z

.field public final C0:Lcom/auris/widget/StateBus;

.field public final D0:Lcom/auris/widget/MsgBus;

.field public final E0:Lcom/auris/widget/MsgBus;

.field public final F0:Landroid/app/Activity;

.field public w0:Z

.field public x0:Z

.field public y0:Z

.field public z0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/auris/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    const/high16 p2, -0x80000000

    .line 6
    .line 7
    iput p2, p0, Lcom/auris/widget/player/Elapsed;->z0:I

    .line 8
    .line 9
    new-instance p2, Landroid/database/CharArrayBuffer;

    .line 10
    .line 11
    const/16 v0, 0x10

    .line 12
    .line 13
    invoke-direct {p2, v0}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/auris/widget/player/Elapsed;->A0:Landroid/database/CharArrayBuffer;

    .line 17
    .line 18
    const p2, 0x7f0d0033

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Lcom/auris/widget/player/Elapsed;->C0:Lcom/auris/widget/StateBus;

    .line 26
    .line 27
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/auris/widget/player/Elapsed;->D0:Lcom/auris/widget/MsgBus;

    .line 32
    .line 33
    sget-object v2, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 34
    .line 35
    if-eq v0, v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v1}, Lcom/auris/widget/MsgBus;->getId()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-ne v0, p2, :cond_0

    .line 42
    .line 43
    const p2, 0x7f0d015d

    .line 44
    .line 45
    .line 46
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    iput-object p2, p0, Lcom/auris/widget/player/Elapsed;->E0:Lcom/auris/widget/MsgBus;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iput-object p1, p0, Lcom/auris/widget/player/Elapsed;->F0:Landroid/app/Activity;

    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 62
    .line 63
    .line 64
    throw p1
.end method


# virtual methods
.method public final V(ZZ)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->C0:Lcom/auris/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00aa

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-gez v0, :cond_1

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    :goto_0
    invoke-virtual {p0, v0, p2}, Lcom/auris/widget/player/Elapsed;->W(IZ)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final W(IZ)V
    .locals 4

    .line 1
    add-int/lit16 p1, p1, 0x1f4

    .line 2
    .line 3
    div-int/lit16 p1, p1, 0x3e8

    .line 4
    .line 5
    iget v0, p0, Lcom/auris/widget/player/Elapsed;->z0:I

    .line 6
    .line 7
    if-eq v0, p1, :cond_2

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->A0:Landroid/database/CharArrayBuffer;

    .line 10
    .line 11
    iget v1, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 12
    .line 13
    sget-object v2, Lׅ/rx1;->K:Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v2, p1, v3}, Lcom/auris/utils/Utils;->х(Ljava/lang/StringBuilder;IZ)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v0}, Lׅ/uh;->g0(Ljava/lang/StringBuilder;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 23
    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    iget p2, v0, Landroid/database/CharArrayBuffer;->sizeCopied:I

    .line 28
    .line 29
    if-eq p2, v1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v3, 0x1

    .line 33
    :cond_1
    :goto_0
    invoke-virtual {p0, v0, v3}, Lcom/auris/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 34
    .line 35
    .line 36
    iput p1, p0, Lcom/auris/widget/player/Elapsed;->z0:I

    .line 37
    .line 38
    :cond_2
    return-void
.end method

.method public final Y(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->x0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->B0:Z

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, v1, p1}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 17
    .line 18
    .line 19
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 20
    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    iput-boolean v1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 24
    .line 25
    const-wide/16 v0, 0x1f4

    .line 26
    .line 27
    invoke-virtual {p0, p0, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-virtual {p0, v1, p1}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public final Z()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 7
    .line 8
    iget-boolean v1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 13
    .line 14
    invoke-virtual {p0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final a0(I)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 4
    .line 5
    .line 6
    if-ne p1, v0, :cond_0

    .line 7
    .line 8
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->x0:Z

    .line 9
    .line 10
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 11
    .line 12
    if-eqz p1, :cond_2

    .line 13
    .line 14
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->B0:Z

    .line 15
    .line 16
    if-nez p1, :cond_2

    .line 17
    .line 18
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 19
    .line 20
    if-nez p1, :cond_2

    .line 21
    .line 22
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 23
    .line 24
    const-wide/16 v0, 0x1f4

    .line 25
    .line 26
    invoke-virtual {p0, p0, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iput-boolean v1, p0, Lcom/auris/widget/player/Elapsed;->x0:Z

    .line 31
    .line 32
    iget-boolean v2, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 33
    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    iput-boolean v1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 37
    .line 38
    invoke-virtual {p0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    :cond_1
    if-nez p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p0, v1, v0}, Lcom/auris/widget/player/Elapsed;->W(IZ)V

    .line 44
    .line 45
    .line 46
    :cond_2
    return-void
.end method

.method public final g()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/auris/widget/base/FastTextView;->g()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/16 v1, 0x3a

    .line 12
    .line 13
    const/16 v2, 0x20

    .line 14
    .line 15
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->D0:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->E0:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    const v0, 0x7f0d00a0

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/auris/widget/player/Elapsed;->C0:Lcom/auris/widget/StateBus;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lcom/auris/widget/StateBus;->getBooleanState(I)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const v0, 0x7f0d00a7

    .line 26
    .line 27
    .line 28
    invoke-interface {v1, v0}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/Elapsed;->a0(I)V

    .line 33
    .line 34
    .line 35
    :cond_0
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/Elapsed;->Y(Z)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 2

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auris/widget/player/Elapsed;->C0:Lcom/auris/widget/StateBus;

    .line 7
    .line 8
    const p2, 0x7f0d00a7

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Lcom/auris/widget/StateBus;->getIntState(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Elapsed;->a0(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const p1, 0x7f0d0097

    .line 20
    .line 21
    .line 22
    if-ne p2, p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, p3}, Lcom/auris/widget/player/Elapsed;->a0(I)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    const p1, 0x7f0d0098

    .line 29
    .line 30
    .line 31
    const/4 p4, 0x0

    .line 32
    if-ne p2, p1, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0, p4, p4}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    const p1, 0x7f0d0096

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    if-ne p2, p1, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p4, v0}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    const p1, 0x7f0d0099

    .line 49
    .line 50
    .line 51
    if-ne p2, p1, :cond_4

    .line 52
    .line 53
    invoke-virtual {p0, v0, v0}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_4
    const p1, 0x7f0d0186

    .line 58
    .line 59
    .line 60
    iget-object v1, p0, Lcom/auris/widget/player/Elapsed;->F0:Landroid/app/Activity;

    .line 61
    .line 62
    if-ne p2, p1, :cond_5

    .line 63
    .line 64
    if-ne p5, v1, :cond_b

    .line 65
    .line 66
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/Elapsed;->Y(Z)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_5
    const p1, 0x7f0d0188

    .line 71
    .line 72
    .line 73
    if-eq p2, p1, :cond_a

    .line 74
    .line 75
    const p1, 0x7f0d0189

    .line 76
    .line 77
    .line 78
    if-ne p2, p1, :cond_6

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_6
    const p1, 0x7f0d00ed

    .line 82
    .line 83
    .line 84
    if-ne p2, p1, :cond_8

    .line 85
    .line 86
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 87
    .line 88
    if-eqz p1, :cond_7

    .line 89
    .line 90
    iput-boolean p4, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 91
    .line 92
    invoke-virtual {p0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 93
    .line 94
    .line 95
    :cond_7
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->B0:Z

    .line 96
    .line 97
    return-void

    .line 98
    :cond_8
    const p1, 0x7f0d00ee

    .line 99
    .line 100
    .line 101
    if-ne p2, p1, :cond_9

    .line 102
    .line 103
    invoke-virtual {p0, p3, v0}, Lcom/auris/widget/player/Elapsed;->W(IZ)V

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :cond_9
    const p1, 0x7f0d00ef

    .line 108
    .line 109
    .line 110
    if-ne p2, p1, :cond_b

    .line 111
    .line 112
    iput-boolean p4, p0, Lcom/auris/widget/player/Elapsed;->B0:Z

    .line 113
    .line 114
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->w0:Z

    .line 115
    .line 116
    if-eqz p1, :cond_b

    .line 117
    .line 118
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->x0:Z

    .line 119
    .line 120
    if-eqz p1, :cond_b

    .line 121
    .line 122
    iget-boolean p1, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 123
    .line 124
    if-nez p1, :cond_b

    .line 125
    .line 126
    iput-boolean v0, p0, Lcom/auris/widget/player/Elapsed;->y0:Z

    .line 127
    .line 128
    const-wide/16 p1, 0x1f4

    .line 129
    .line 130
    invoke-virtual {p0, p0, p1, p2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_a
    :goto_0
    if-ne p5, v1, :cond_b

    .line 135
    .line 136
    invoke-virtual {p0}, Lcom/auris/widget/player/Elapsed;->Z()V

    .line 137
    .line 138
    .line 139
    :cond_b
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/player/Elapsed;->Z()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->D0:Lcom/auris/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auris/widget/player/Elapsed;->E0:Lcom/auris/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/auris/widget/player/Elapsed;->Y(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auris/widget/player/Elapsed;->Z()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/auris/widget/base/FastTextView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    move p2, p1

    .line 11
    :cond_0
    if-nez p2, :cond_1

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Elapsed;->Y(Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    invoke-virtual {p0}, Lcom/auris/widget/player/Elapsed;->Z()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final onWindowVisibilityChanged(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/Elapsed;->Y(Z)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/auris/widget/player/Elapsed;->Z()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final performLongClick()Z
    .locals 9

    .line 1
    invoke-super {p0}, Landroid/view/View;->performLongClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-static {p0, v1}, Lׅ/e0;->р(Landroid/view/View;I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const v2, 0x7f0d0034

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    const/4 v7, 0x1

    .line 21
    const/4 v8, 0x0

    .line 22
    const v5, 0x7f0d00d3

    .line 23
    .line 24
    .line 25
    const/4 v6, 0x0

    .line 26
    move-object v4, p0

    .line 27
    invoke-interface/range {v3 .. v8}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    return v0
.end method

.method public final run()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v0, v1}, Lcom/auris/widget/player/Elapsed;->V(ZZ)V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0xfa

    .line 7
    .line 8
    invoke-virtual {p0, p0, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

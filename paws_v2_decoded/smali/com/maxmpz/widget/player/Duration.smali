.class public Lcom/maxmpz/widget/player/Duration;
.super Lcom/maxmpz/widget/base/FastTextView;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A0:Landroid/app/Activity;

.field public final w0:Landroid/database/CharArrayBuffer;

.field public final x0:Lcom/maxmpz/widget/StateBus;

.field public final y0:Lcom/maxmpz/widget/MsgBus;

.field public final z0:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/Duration;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    .line 2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/base/FastTextView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    new-instance p2, Landroid/database/CharArrayBuffer;

    const/16 p3, 0x10

    invoke-direct {p2, p3}, Landroid/database/CharArrayBuffer;-><init>(I)V

    iput-object p2, p0, Lcom/maxmpz/widget/player/Duration;->w0:Landroid/database/CharArrayBuffer;

    const p2, 0x7f0d0033

    .line 4
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    move-result-object p3

    iput-object p3, p0, Lcom/maxmpz/widget/player/Duration;->x0:Lcom/maxmpz/widget/StateBus;

    .line 5
    invoke-interface {p3}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    move-result-object p4

    iput-object p4, p0, Lcom/maxmpz/widget/player/Duration;->y0:Lcom/maxmpz/widget/MsgBus;

    .line 6
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    iput-object v0, p0, Lcom/maxmpz/widget/player/Duration;->A0:Landroid/app/Activity;

    const v0, 0x7f0d015d

    .line 7
    invoke-static {p1, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/widget/player/Duration;->z0:Lcom/maxmpz/widget/MsgBus;

    .line 8
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    if-eq p3, p1, :cond_0

    invoke-interface {p4}, Lcom/maxmpz/widget/MsgBus;->getId()I

    move-result p1

    if-ne p1, p2, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    throw p1
.end method


# virtual methods
.method public final V()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->x0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d00a2

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lׅ/m22;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/maxmpz/widget/player/Duration;->w0:Landroid/database/CharArrayBuffer;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget v5, v0, Lׅ/m22;->e:I

    .line 20
    .line 21
    invoke-static {v5}, Lׅ/ww0;->k(I)Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x7f01065b

    .line 32
    .line 33
    .line 34
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->D(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v4, v3}, Lcom/maxmpz/widget/base/FastTextView;->J(ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    invoke-virtual {p0, v3, v4}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0}, Lׅ/m22;->Н()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    sget-object v3, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 55
    .line 56
    .line 57
    invoke-static {v3, v0, v2}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 58
    .line 59
    .line 60
    invoke-static {v3, v1}, Lׅ/mr;->F(Ljava/lang/StringBuilder;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1, v4}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_1
    invoke-virtual {p0, v3, v4}, Lcom/maxmpz/widget/base/FastTextView;->w(Landroid/graphics/drawable/Drawable;I)V

    .line 68
    .line 69
    .line 70
    sget-object v0, Lׅ/kx1;->K:Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 73
    .line 74
    .line 75
    invoke-static {v0, v4, v2}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 76
    .line 77
    .line 78
    invoke-static {v0, v1}, Lׅ/mr;->F(Ljava/lang/StringBuilder;Landroid/database/CharArrayBuffer;)Landroid/database/CharArrayBuffer;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v1, v4}, Lcom/maxmpz/widget/base/FastTextView;->T(Landroid/database/CharArrayBuffer;I)V

    .line 82
    .line 83
    .line 84
    return-void
.end method

.method public final g()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastTextView;->g()Ljava/lang/String;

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
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->y0:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->z0:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->x0:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v1, 0x7f0d00a0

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
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/Duration;->V()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d008e

    .line 2
    .line 3
    .line 4
    if-ne p2, p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/Duration;->V()V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    const p1, 0x7f0d0096

    .line 11
    .line 12
    .line 13
    if-ne p2, p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/Duration;->V()V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_1
    const p1, 0x7f0d0186

    .line 20
    .line 21
    .line 22
    if-ne p2, p1, :cond_2

    .line 23
    .line 24
    iget-object p1, p0, Lcom/maxmpz/widget/player/Duration;->A0:Landroid/app/Activity;

    .line 25
    .line 26
    if-ne p5, p1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/Duration;->V()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->y0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/widget/player/Duration;->z0:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

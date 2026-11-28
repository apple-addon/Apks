.class public Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;
.super Lcom/maxmpz/widget/base/BusActionButton;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public G0:Lcom/maxmpz/widget/StateBus;

.field public H0:Z

.field public I0:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/maxmpz/widget/base/BusActionButton;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->G0:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    const/16 p1, 0x8

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final Z()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->G0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d03bd

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/maxmpz/widget/base/BusActionButton;->getVisibility()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    const/high16 v2, 0x3f800000    # 1.0f

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Lcom/maxmpz/widget/base/FastTextView;->setAlpha(F)V

    .line 22
    .line 23
    .line 24
    const v2, 0x7f0d0032

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lׅ/nm1;

    .line 32
    .line 33
    invoke-virtual {v2, v1}, Lׅ/nm1;->А(I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 40
    .line 41
    invoke-static {v1}, Lׅ/mr;->y(Landroid/database/CharArrayBuffer;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-static {v1, v0}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    const/4 v0, 0x1

    .line 55
    return v0

    .line 56
    :cond_2
    const/4 v0, 0x0

    .line 57
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->a0()V

    .line 61
    .line 62
    .line 63
    return v1
.end method

.method public final a0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/FastTextView;->L(Ljava/lang/String;)V

    .line 3
    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/base/BusActionButton;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f0d0032

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lׅ/nm1;

    .line 18
    .line 19
    invoke-virtual {v1, v0}, Lׅ/nm1;->А(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Lׅ/cx1;->В(Landroid/content/Context;)Lׅ/bx1;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const v2, 0x7f0d0208

    .line 17
    .line 18
    .line 19
    invoke-interface {v1, v2}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->G0:Lcom/maxmpz/widget/StateBus;

    .line 24
    .line 25
    invoke-interface {v0}, Lׅ/bx1;->A()Lׅ/bx1;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f0d015d

    .line 30
    .line 31
    .line 32
    invoke-interface {v0, v1}, Lׅ/bx1;->B(I)Lcom/maxmpz/widget/StateBus;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 41
    .line 42
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    .line 45
    iget-boolean v1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 46
    .line 47
    if-nez v1, :cond_0

    .line 48
    .line 49
    const v1, 0x7f0d04e2

    .line 50
    .line 51
    .line 52
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const v1, 0x7f0d0054

    .line 57
    .line 58
    .line 59
    if-ne v0, v1, :cond_0

    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->Z()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    iput-boolean v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 66
    .line 67
    :cond_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0055

    .line 2
    .line 3
    .line 4
    if-eq p2, p1, :cond_1

    .line 5
    .line 6
    const p1, 0x7f0d0052

    .line 7
    .line 8
    .line 9
    if-eq p2, p1, :cond_1

    .line 10
    .line 11
    const p1, 0x7f0d0628

    .line 12
    .line 13
    .line 14
    if-eq p2, p1, :cond_1

    .line 15
    .line 16
    const p1, 0x7f0d0053

    .line 17
    .line 18
    .line 19
    if-ne p2, p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const p1, 0x7f0d0054

    .line 23
    .line 24
    .line 25
    if-ne p2, p1, :cond_2

    .line 26
    .line 27
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->Z()Z

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    :goto_0
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    iput-boolean p1, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->H0:Z

    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->I0:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->G0:Lcom/maxmpz/widget/StateBus;

    .line 13
    .line 14
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->onDetachedFromWindow()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final performClick()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/ListSearchTargetButton;->a0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/base/BusActionButton;->performClick()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    return v0
.end method

.method public final y0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/base/FastTextView;->R:Landroid/database/CharArrayBuffer;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.class public Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/jg;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/maxmpz/widget/MsgBus;

.field public final B:Lׅ/d41;

.field public final X:Lcom/maxmpz/widget/MsgBus;

.field public final x:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p5, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 5
    .line 6
    .line 7
    const p2, 0x7f0d0033

    .line 8
    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    const p2, 0x7f0d015d

    .line 17
    .line 18
    .line 19
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->X:Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    new-instance p3, Lׅ/d41;

    .line 26
    .line 27
    invoke-direct {p3, p0, p1}, Lׅ/d41;-><init>(Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    iput-object p3, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->B:Lׅ/d41;

    .line 31
    .line 32
    const/4 p4, 0x1

    .line 33
    invoke-virtual {p3, p4}, Lׅ/c41;->В(Z)V

    .line 34
    .line 35
    .line 36
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->x:Landroid/app/Activity;

    .line 41
    .line 42
    invoke-virtual {p5}, Landroid/view/View;->isAttachedToWindow()Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_0

    .line 47
    .line 48
    invoke-interface {p2, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 6

    .line 1
    const p1, 0x7f0d0185

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->B:Lׅ/d41;

    .line 5
    .line 6
    iget-object p4, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->x:Landroid/app/Activity;

    .line 7
    .line 8
    if-ne p2, p1, :cond_1

    .line 9
    .line 10
    if-ne p5, p4, :cond_3

    .line 11
    .line 12
    iget p1, p3, Lׅ/c41;->В:I

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    invoke-virtual {p3, p1}, Lׅ/c41;->В(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    const p1, 0x7f0d0188

    .line 22
    .line 23
    .line 24
    if-ne p2, p1, :cond_3

    .line 25
    .line 26
    if-ne p5, p4, :cond_3

    .line 27
    .line 28
    iget p1, p3, Lׅ/c41;->В:I

    .line 29
    .line 30
    if-nez p1, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    const/4 v4, 0x0

    .line 34
    const/4 v5, 0x0

    .line 35
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    const v2, 0x7f0d008f

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    move-object v1, p0

    .line 42
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p3}, Lׅ/c41;->B()V

    .line 46
    .line 47
    .line 48
    :cond_3
    :goto_0
    return-void
.end method

.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->B:Lׅ/d41;

    .line 2
    .line 3
    iget v0, p1, Lׅ/c41;->В:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-virtual {p1, v0}, Lׅ/c41;->В(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->X:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 7

    .line 1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->B:Lׅ/d41;

    .line 2
    .line 3
    iget v0, p1, Lׅ/c41;->В:I

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    move-object v2, p0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->A:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    const v3, 0x7f0d008f

    .line 14
    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    move-object v2, p0

    .line 18
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/c41;->B()V

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object p1, v2, Lcom/maxmpz/audioplayer/widget/PlayerConnectionBehavior;->X:Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    .line 29
    return-void
.end method

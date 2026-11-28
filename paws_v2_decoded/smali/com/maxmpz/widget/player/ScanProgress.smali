.class public Lcom/maxmpz/widget/player/ScanProgress;
.super Landroid/widget/ProgressBar;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public A:Lcom/maxmpz/widget/StateBus;

.field public B:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;)V

    .line 2
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->B:Lcom/maxmpz/widget/MsgBus;

    .line 3
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 5
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->B:Lcom/maxmpz/widget/MsgBus;

    .line 6
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/ProgressBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 8
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->B:Lcom/maxmpz/widget/MsgBus;

    .line 9
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    return-void
.end method


# virtual methods
.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/widget/ProgressBar;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v1, 0x7f0d015b

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    .line 16
    .line 17
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Lcom/maxmpz/widget/player/ScanProgress;->B:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/16 v1, 0x8

    .line 31
    .line 32
    if-eq v0, v1, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    .line 35
    .line 36
    const v1, 0x7f0d004c

    .line 37
    .line 38
    .line 39
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_0

    .line 44
    .line 45
    const/4 v0, 0x4

    .line 46
    invoke-super {p0, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_0
    const/4 v0, 0x0

    .line 51
    invoke-super {p0, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0045

    .line 2
    .line 3
    .line 4
    const/16 p3, 0x8

    .line 5
    .line 6
    if-eq p2, p1, :cond_1

    .line 7
    .line 8
    const p1, 0x7f0d0047

    .line 9
    .line 10
    .line 11
    if-ne p2, p1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const p1, 0x7f0d0048

    .line 15
    .line 16
    .line 17
    if-ne p2, p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eq p1, p3, :cond_2

    .line 24
    .line 25
    const/4 p1, 0x4

    .line 26
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eq p1, p3, :cond_2

    .line 35
    .line 36
    const/4 p1, 0x0

    .line 37
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 38
    .line 39
    .line 40
    :cond_2
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/ScanProgress;->B:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Landroid/widget/ProgressBar;->onDetachedFromWindow()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final performClick()Z
    .locals 9

    .line 1
    invoke-super {p0}, Landroid/widget/ProgressBar;->performClick()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const v2, 0x7f0d015c

    .line 10
    .line 11
    .line 12
    invoke-static {v1, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "settings/library"

    .line 21
    .line 22
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v1, v2}, Lcom/maxmpz/widget/app/В;->Х(Landroid/content/Context;Landroid/net/Uri;)Landroid/os/Bundle;

    .line 27
    .line 28
    .line 29
    move-result-object v8

    .line 30
    const v5, 0x7f0d003e

    .line 31
    .line 32
    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v4, p0

    .line 36
    invoke-interface/range {v3 .. v8}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return v0
.end method

.method public final setVisibility(I)V
    .locals 1

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    iget-object p1, p0, Lcom/maxmpz/widget/player/ScanProgress;->A:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    const v0, 0x7f0d004c

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    const/4 p1, 0x4

    .line 17
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

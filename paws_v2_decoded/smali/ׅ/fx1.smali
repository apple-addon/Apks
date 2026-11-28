.class public final Lׅ/fx1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/StateBus;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lcom/maxmpz/widget/MsgBus;

.field public B:Lcom/maxmpz/widget/StateBus;

.field public final X:I

.field public final x:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/app/base/BaseApplication;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 7
    .line 8
    iget-object p1, p1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->B:Lׅ/xu0;

    .line 9
    .line 10
    const v0, 0x7f0d0035

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lׅ/xu0;->getMsgBus(I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Lׅ/fx1;->A:Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    const v0, 0x7f0d00f1

    .line 20
    .line 21
    .line 22
    const v1, 0x7f0d00f2

    .line 23
    .line 24
    .line 25
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    iput v0, p0, Lׅ/fx1;->X:I

    .line 29
    .line 30
    iput v1, p0, Lׅ/fx1;->x:I

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final getBooleanState(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final getFloatState(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final getIntState(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final getLongState(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getObjectState(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final getStateBusId()I
    .locals 1

    .line 1
    const v0, 0x7f0d0035

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final getStateMsgBus()Lcom/maxmpz/widget/MsgBus;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->A:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getStringState(I)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/fx1;->X:I

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    instance-of p1, p5, Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    check-cast p5, Lcom/maxmpz/widget/StateBus;

    .line 10
    .line 11
    iput-object p5, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 12
    .line 13
    invoke-interface {p5}, Lcom/maxmpz/widget/StateBus;->getStateBusId()I

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget p1, p0, Lׅ/fx1;->x:I

    .line 18
    .line 19
    if-ne p2, p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 22
    .line 23
    if-ne p5, p1, :cond_1

    .line 24
    .line 25
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 26
    .line 27
    iput-object p1, p0, Lׅ/fx1;->B:Lcom/maxmpz/widget/StateBus;

    .line 28
    .line 29
    :cond_1
    return-void
.end method

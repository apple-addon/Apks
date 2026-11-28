.class public final Lcom/maxmpz/widget/player/LimiterDSPCheckBox;
.super Lcom/maxmpz/widget/player/DSPCheckBox;
.source "_"


# static fields
.field public static final synthetic h1:I


# instance fields
.field public T0:Lcom/maxmpz/widget/StateBus;

.field public U0:Lcom/maxmpz/widget/MsgBus;

.field public V0:Ljava/nio/ByteBuffer;

.field public W0:I

.field public final X0:Lׅ/a00;

.field public final Y0:J

.field public final Z0:I

.field public a1:I

.field public b1:Z

.field public c1:Z

.field public d1:[I

.field public e1:[I

.field public final f1:Lׅ/fk0;

.field public final g1:Lׅ/fk0;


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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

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

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 4
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/DSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 5
    sget-object p1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 6
    sget-object p1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->U0:Lcom/maxmpz/widget/MsgBus;

    .line 7
    new-instance p1, Lׅ/a00;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Lׅ/a00;-><init>(I)V

    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->X0:Lׅ/a00;

    const/16 p1, 0x64

    int-to-long p2, p1

    .line 8
    iput-wide p2, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->Y0:J

    const/16 p2, 0x96

    .line 9
    div-int/2addr p2, p1

    const/4 p1, 0x1

    if-ge p2, p1, :cond_0

    const/4 p2, 0x1

    :cond_0
    iput p2, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->Z0:I

    .line 10
    new-instance p1, Lׅ/fk0;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lׅ/fk0;-><init>(Lcom/maxmpz/widget/player/LimiterDSPCheckBox;I)V

    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f1:Lׅ/fk0;

    .line 11
    new-instance p1, Lׅ/fk0;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p2}, Lׅ/fk0;-><init>(Lcom/maxmpz/widget/player/LimiterDSPCheckBox;I)V

    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->g1:Lׅ/fk0;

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

    .line 12
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final a0(I)[I
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastCheckBox;->onCreateDrawableState(I)[I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    invoke-super {p0, p1}, Lcom/maxmpz/widget/base/FastCheckBox;->onCreateDrawableState(I)[I

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    array-length v0, p1

    .line 17
    add-int/lit8 v0, v0, -0x2

    .line 18
    .line 19
    const v1, 0x7f010c04

    .line 20
    .line 21
    .line 22
    aput v1, p1, v0

    .line 23
    .line 24
    return-object p1
.end method

.method public final b0()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c1:Z

    .line 8
    .line 9
    iget-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f1:Lׅ/fk0;

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->g1:Lׅ/fk0;

    .line 15
    .line 16
    invoke-virtual {p0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->U0:Lcom/maxmpz/widget/MsgBus;

    .line 20
    .line 21
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    .line 24
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 25
    .line 26
    iput-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->U0:Lcom/maxmpz/widget/MsgBus;

    .line 27
    .line 28
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 29
    .line 30
    iput-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    iput-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->V0:Ljava/nio/ByteBuffer;

    .line 34
    .line 35
    iput v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a1:I

    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f0(Z)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final c0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 2
    .line 3
    const v1, 0x7f0d0795

    .line 4
    .line 5
    .line 6
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->V0:Ljava/nio/ByteBuffer;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    const v1, 0x7f0d06d4

    .line 17
    .line 18
    .line 19
    invoke-interface {v0, v1}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iput v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->W0:I

    .line 24
    .line 25
    iget-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->X0:Lׅ/a00;

    .line 26
    .line 27
    iget-object v1, v0, Lׅ/a00;->А:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, [F

    .line 30
    .line 31
    array-length v2, v1

    .line 32
    const/4 v3, 0x0

    .line 33
    const/high16 v4, 0x3f800000    # 1.0f

    .line 34
    .line 35
    invoke-static {v1, v3, v2, v4}, Ljava/util/Arrays;->fill([FIIF)V

    .line 36
    .line 37
    .line 38
    iput v3, v0, Lׅ/a00;->B:I

    .line 39
    .line 40
    iput v3, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a1:I

    .line 41
    .line 42
    return-void
.end method

.method public final f0(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b1:Z

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b1:Z

    .line 6
    .line 7
    invoke-super {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final g0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c1:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c1:Z

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 20
    .line 21
    sget-object v2, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 22
    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const v1, 0x7f0d0033

    .line 30
    .line 31
    .line 32
    invoke-static {v0, v1}, Lcom/maxmpz/widget/StateBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    iput-object v2, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->T0:Lcom/maxmpz/widget/StateBus;

    .line 37
    .line 38
    invoke-static {v0, v1, p0}, Lcom/maxmpz/widget/MsgBusHelper;->B(Landroid/content/Context;ILcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->U0:Lcom/maxmpz/widget/MsgBus;

    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c0()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->f1:Lׅ/fk0;

    .line 48
    .line 49
    iget-wide v1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->Y0:J

    .line 50
    .line 51
    invoke-virtual {p0, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_2
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b0()V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/maxmpz/widget/player/DSPCheckBox;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->g0()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/maxmpz/widget/player/DSPCheckBox;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0092

    .line 5
    .line 6
    .line 7
    if-eq p2, p1, :cond_1

    .line 8
    .line 9
    const p1, 0x7f0d0093

    .line 10
    .line 11
    .line 12
    if-ne p2, p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void

    .line 16
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->c0()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a0(I)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b1:Z

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_2

    .line 12
    .line 13
    iget-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->e1:[I

    .line 14
    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a0(I)[I

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->e1:[I

    .line 22
    .line 23
    :cond_1
    return-object p1

    .line 24
    :cond_2
    iget-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->d1:[I

    .line 25
    .line 26
    if-nez p1, :cond_3

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->a0(I)[I

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->d1:[I

    .line 33
    .line 34
    :cond_3
    return-object p1
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->b0()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lcom/maxmpz/widget/player/DSPCheckBox;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/base/FastTextView;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->g1:Lׅ/fk0;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final refreshDrawableState()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->d1:[I

    .line 3
    .line 4
    iput-object v0, p0, Lcom/maxmpz/widget/player/LimiterDSPCheckBox;->e1:[I

    .line 5
    .line 6
    invoke-super {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

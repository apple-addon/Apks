.class public Lcom/maxmpz/widget/player/MilkWidget;
.super Landroid/view/SurfaceView;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Landroid/view/SurfaceHolder$Callback;
.implements Lׅ/iu0;
.implements Lׅ/st0;


# instance fields
.field public A:Z

.field public final B:Lcom/maxmpz/milk/MilkRenderer;

.field public C:Z

.field public H:Lcom/maxmpz/widget/MsgBus;

.field public final K:Z

.field public final O:Landroid/app/Activity;

.field public P:Lcom/maxmpz/widget/MsgBus;

.field public o:Z

.field public p:Z

.field public final x:F

.field public final y:F

.field public О:Z

.field public final Р:Lcom/maxmpz/widget/StateBus;

.field public о:Lׅ/xt0;

.field public final р:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/MilkWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 17

    move-object/from16 v2, p0

    move-object/from16 v12, p1

    .line 2
    invoke-direct/range {p0 .. p4}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 v13, 0x1

    .line 3
    iput-boolean v13, v2, Lcom/maxmpz/widget/player/MilkWidget;->A:Z

    .line 4
    sget-object v0, Lׅ/e91;->В:[I

    move-object/from16 v1, p2

    move/from16 v3, p3

    move/from16 v4, p4

    invoke-virtual {v12, v1, v0, v3, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v14

    const/high16 v0, -0x1000000

    const/4 v15, 0x0

    .line 5
    invoke-virtual {v14, v15, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    const/4 v0, -0x1

    .line 6
    invoke-virtual {v14, v13, v0}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v6

    const/16 v1, 0xc

    const/high16 v3, 0x3f800000    # 1.0f

    .line 7
    invoke-virtual {v14, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, v2, Lcom/maxmpz/widget/player/MilkWidget;->x:F

    const/16 v1, 0x9

    .line 8
    invoke-virtual {v14, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    iput v1, v2, Lcom/maxmpz/widget/player/MilkWidget;->y:F

    const/16 v1, 0xf

    .line 9
    invoke-virtual {v14, v1, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v7

    const/16 v0, 0xb

    const/high16 v1, -0x40800000    # -1.0f

    .line 10
    invoke-virtual {v14, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v8

    const/16 v0, 0xa

    const/4 v1, 0x0

    .line 11
    invoke-virtual {v14, v0, v1}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v9

    const/16 v0, 0x8

    .line 12
    invoke-virtual {v14, v0, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v10

    const/16 v0, 0xe

    .line 13
    invoke-virtual {v14, v0, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v0

    invoke-static {v12, v0}, Lׅ/mr;->р(Landroid/content/Context;I)Lׅ/i0;

    move-result-object v0

    const/16 v1, 0xd

    .line 14
    invoke-virtual {v14, v1, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v1

    invoke-static {v12, v1}, Lׅ/mr;->р(Landroid/content/Context;I)Lׅ/i0;

    move-result-object v1

    const/16 v3, 0x11

    .line 15
    invoke-virtual {v14, v3, v15}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v3

    invoke-static {v12, v3}, Lׅ/mr;->р(Landroid/content/Context;I)Lׅ/i0;

    move-result-object v3

    const/4 v4, 0x3

    .line 16
    new-array v4, v4, [Lׅ/i0;

    aput-object v0, v4, v15

    aput-object v1, v4, v13

    const/4 v0, 0x2

    aput-object v3, v4, v0

    .line 17
    new-instance v0, Lcom/maxmpz/milk/MilkRenderer;

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v3, 0x2

    move-object v11, v4

    .line 18
    sget-boolean v4, Lׅ/y70;->A:Z

    move-object/from16 v16, v11

    const/4 v11, 0x0

    move-object/from16 v15, v16

    invoke-direct/range {v0 .. v11}, Lcom/maxmpz/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 19
    iget-object v1, v0, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    iput-object v15, v1, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 20
    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    const/16 v0, 0x10

    .line 21
    invoke-virtual {v14, v0, v13}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->K:Z

    .line 22
    invoke-virtual {v14}, Landroid/content/res/TypedArray;->recycle()V

    .line 23
    invoke-virtual {v2}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0, v2}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    const/4 v0, 0x0

    .line 24
    invoke-virtual {v2, v0, v0}, Lcom/maxmpz/widget/player/MilkWidget;->B(IZ)V

    .line 25
    invoke-static {v12}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->O:Landroid/app/Activity;

    const v0, 0x7f0d015d

    .line 26
    invoke-static {v12, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->H:Lcom/maxmpz/widget/MsgBus;

    const v0, 0x7f0d0033

    .line 27
    invoke-static {v12, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->Р:Lcom/maxmpz/widget/StateBus;

    .line 28
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->P:Lcom/maxmpz/widget/MsgBus;

    const v0, 0x7f0d0034

    .line 29
    invoke-static {v12, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 30
    iget-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->H:Lcom/maxmpz/widget/MsgBus;

    invoke-interface {v0, v2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 31
    iget-object v0, v2, Lcom/maxmpz/widget/player/MilkWidget;->P:Lcom/maxmpz/widget/MsgBus;

    invoke-interface {v0, v2}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 32
    invoke-virtual {v2}, Lcom/maxmpz/widget/player/MilkWidget;->Х()V

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/String;Lׅ/ah;ZLׅ/rt0;I)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {p1, p2, p3, p4, p5}, Lcom/maxmpz/milk/MilkRenderer;->c(Lׅ/bm;ZLׅ/rt0;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final B(IZ)V
    .locals 8

    .line 1
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 2
    .line 3
    const/4 v6, 0x0

    .line 4
    const/4 v7, 0x1

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    sget-object v0, Lׅ/q20;->U0:Lׅ/mt1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setKeepScreenOn(Z)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_1

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 22
    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->o:Z

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 30
    .line 31
    if-nez v0, :cond_3

    .line 32
    .line 33
    const/4 v4, 0x1

    .line 34
    const/4 v5, 0x0

    .line 35
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 36
    .line 37
    const v2, 0x7f0d00ec

    .line 38
    .line 39
    .line 40
    const/4 v3, 0x1

    .line 41
    move-object v1, p0

    .line 42
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v7, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 49
    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->o:Z

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 57
    .line 58
    if-nez v0, :cond_3

    .line 59
    .line 60
    :cond_2
    const/4 v4, 0x0

    .line 61
    const/4 v5, 0x0

    .line 62
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    const v2, 0x7f0d00ec

    .line 65
    .line 66
    .line 67
    const/4 v3, 0x1

    .line 68
    move-object v1, p0

    .line 69
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-boolean v6, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 73
    .line 74
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 75
    .line 76
    iget-object v2, v0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 77
    .line 78
    iget-boolean v0, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 79
    .line 80
    if-nez v0, :cond_4

    .line 81
    .line 82
    const/16 v0, 0xd

    .line 83
    .line 84
    invoke-virtual {v2, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v0, p2, p1}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 92
    .line 93
    .line 94
    :cond_4
    return-void
.end method

.method public final X(Lׅ/xt0;)V
    .locals 6

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->о:Lׅ/xt0;

    .line 4
    .line 5
    if-eq v0, p1, :cond_3

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v1, p1, Lׅ/xt0;->y:I

    .line 10
    .line 11
    iget v2, v0, Lׅ/xt0;->y:I

    .line 12
    .line 13
    if-eq v1, v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_1
    :goto_0
    const/4 v1, 0x1

    .line 19
    :goto_1
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-wide v2, v0, Lׅ/xt0;->В:J

    .line 22
    .line 23
    iget-wide v4, p1, Lׅ/xt0;->В:J

    .line 24
    .line 25
    cmp-long v0, v2, v4

    .line 26
    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    :cond_2
    iget-object v0, p1, Lׅ/xt0;->А:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v2, p1, Lׅ/xt0;->Х:Ljava/lang/String;

    .line 34
    .line 35
    iget-object v3, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 36
    .line 37
    invoke-virtual {v3, v0, v2, v1}, Lcom/maxmpz/milk/MilkRenderer;->C(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/maxmpz/widget/player/MilkWidget;->о:Lׅ/xt0;

    .line 41
    .line 42
    :cond_3
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final onAttachedToWindow()V
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkWidget;->x()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 7
    .line 8
    iget-boolean v2, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    const/16 v2, 0xc

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-virtual {v1, v2, v4, v5, v3}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V

    .line 25
    .line 26
    .line 27
    :cond_0
    const v1, 0x7f0d00c4

    .line 28
    .line 29
    .line 30
    iget-object v2, p0, Lcom/maxmpz/widget/player/MilkWidget;->Р:Lcom/maxmpz/widget/StateBus;

    .line 31
    .line 32
    invoke-interface {v2, v1}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lׅ/xt0;

    .line 37
    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lcom/maxmpz/widget/player/MilkWidget;->X(Lׅ/xt0;)V

    .line 41
    .line 42
    .line 43
    :cond_1
    const v1, 0x7f0d00c7

    .line 44
    .line 45
    .line 46
    invoke-interface {v2, v1}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 47
    .line 48
    .line 49
    move-result-wide v1

    .line 50
    const-wide/16 v3, 0x0

    .line 51
    .line 52
    cmp-long v5, v1, v3

    .line 53
    .line 54
    if-eqz v5, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 12

    .line 1
    move-object/from16 v2, p5

    .line 2
    .line 3
    const v3, 0x7f0d005c

    .line 4
    .line 5
    .line 6
    if-ne p2, v3, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkWidget;->Х()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const v3, 0x7f0d008e

    .line 13
    .line 14
    .line 15
    iget-object v6, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 16
    .line 17
    if-ne p2, v3, :cond_2

    .line 18
    .line 19
    const v0, 0x7f0d00c4

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, Lcom/maxmpz/widget/player/MilkWidget;->Р:Lcom/maxmpz/widget/StateBus;

    .line 23
    .line 24
    invoke-interface {v2, v0}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lׅ/xt0;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/MilkWidget;->X(Lׅ/xt0;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    const v0, 0x7f0d00c7

    .line 36
    .line 37
    .line 38
    invoke-interface {v2, v0}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 39
    .line 40
    .line 41
    move-result-wide v2

    .line 42
    const-wide/16 v4, 0x0

    .line 43
    .line 44
    cmp-long v0, v2, v4

    .line 45
    .line 46
    if-eqz v0, :cond_10

    .line 47
    .line 48
    invoke-virtual {v6, v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    const v3, 0x7f0d0094

    .line 53
    .line 54
    .line 55
    if-ne p2, v3, :cond_3

    .line 56
    .line 57
    int-to-long v2, p3

    .line 58
    move/from16 v0, p4

    .line 59
    .line 60
    int-to-long v4, v0

    .line 61
    const/16 v0, 0x20

    .line 62
    .line 63
    shl-long/2addr v4, v0

    .line 64
    or-long/2addr v2, v4

    .line 65
    invoke-virtual {v6, v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_3
    const v3, 0x7f0d0095

    .line 70
    .line 71
    .line 72
    if-ne p2, v3, :cond_4

    .line 73
    .line 74
    move-object v0, v2

    .line 75
    check-cast v0, Lׅ/xt0;

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Lcom/maxmpz/widget/player/MilkWidget;->X(Lׅ/xt0;)V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_4
    const v3, 0x7f0d0185

    .line 82
    .line 83
    .line 84
    const/16 v7, 0xb

    .line 85
    .line 86
    const/16 v8, 0xa

    .line 87
    .line 88
    const/16 v9, 0x1e

    .line 89
    .line 90
    const/4 v10, 0x1

    .line 91
    const/4 v11, 0x0

    .line 92
    iget-object v4, p0, Lcom/maxmpz/widget/player/MilkWidget;->O:Landroid/app/Activity;

    .line 93
    .line 94
    if-ne p2, v3, :cond_8

    .line 95
    .line 96
    if-ne v2, v4, :cond_10

    .line 97
    .line 98
    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_10

    .line 103
    .line 104
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/MilkWidget;->o:Z

    .line 105
    .line 106
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 107
    .line 108
    if-eqz v0, :cond_5

    .line 109
    .line 110
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 111
    .line 112
    if-nez v0, :cond_5

    .line 113
    .line 114
    const/4 v4, 0x1

    .line 115
    const/4 v5, 0x0

    .line 116
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 117
    .line 118
    const v2, 0x7f0d00ec

    .line 119
    .line 120
    .line 121
    const/4 v3, 0x1

    .line 122
    move-object v1, p0

    .line 123
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 127
    .line 128
    :cond_5
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->A:Z

    .line 129
    .line 130
    if-nez v0, :cond_6

    .line 131
    .line 132
    goto :goto_0

    .line 133
    :cond_6
    const/4 v9, 0x0

    .line 134
    :goto_0
    iget-object v0, v6, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 135
    .line 136
    iget-boolean v2, v6, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 137
    .line 138
    if-nez v2, :cond_7

    .line 139
    .line 140
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v0, v8, v9, v11}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 151
    .line 152
    .line 153
    :cond_7
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->A:Z

    .line 154
    .line 155
    return-void

    .line 156
    :cond_8
    const v3, 0x7f0d0186

    .line 157
    .line 158
    .line 159
    if-ne p2, v3, :cond_d

    .line 160
    .line 161
    if-ne v2, v4, :cond_10

    .line 162
    .line 163
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 164
    .line 165
    if-eqz v0, :cond_9

    .line 166
    .line 167
    sget-object v0, Lׅ/q20;->U0:Lׅ/mt1;

    .line 168
    .line 169
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 170
    .line 171
    if-eqz v0, :cond_9

    .line 172
    .line 173
    const/4 v0, 0x1

    .line 174
    goto :goto_1

    .line 175
    :cond_9
    const/4 v0, 0x0

    .line 176
    :goto_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setKeepScreenOn(Z)V

    .line 177
    .line 178
    .line 179
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->О:Z

    .line 180
    .line 181
    if-eqz v0, :cond_10

    .line 182
    .line 183
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/MilkWidget;->o:Z

    .line 184
    .line 185
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->C:Z

    .line 186
    .line 187
    if-eqz v0, :cond_a

    .line 188
    .line 189
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 190
    .line 191
    if-nez v0, :cond_a

    .line 192
    .line 193
    const/4 v4, 0x1

    .line 194
    const/4 v5, 0x0

    .line 195
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 196
    .line 197
    const v2, 0x7f0d00ec

    .line 198
    .line 199
    .line 200
    const/4 v3, 0x1

    .line 201
    move-object v1, p0

    .line 202
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 206
    .line 207
    :cond_a
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->A:Z

    .line 208
    .line 209
    if-nez v0, :cond_b

    .line 210
    .line 211
    goto :goto_2

    .line 212
    :cond_b
    const/4 v9, 0x0

    .line 213
    :goto_2
    iget-object v0, v6, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 214
    .line 215
    iget-boolean v2, v6, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 216
    .line 217
    if-nez v2, :cond_c

    .line 218
    .line 219
    invoke-virtual {v0, v8}, Landroid/os/Handler;->removeMessages(I)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v0, v7}, Landroid/os/Handler;->removeMessages(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v0, v8, v9, v11}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 230
    .line 231
    .line 232
    :cond_c
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->A:Z

    .line 233
    .line 234
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->О:Z

    .line 235
    .line 236
    return-void

    .line 237
    :cond_d
    const v3, 0x7f0d0187

    .line 238
    .line 239
    .line 240
    if-ne p2, v3, :cond_e

    .line 241
    .line 242
    if-ne v2, v4, :cond_10

    .line 243
    .line 244
    :try_start_0
    invoke-virtual {v4, v10}, Landroid/app/Activity;->requestVisibleBehind(Z)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :catchall_0
    move-exception v0

    .line 249
    const-string v2, "MilkWidget"

    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 256
    .line 257
    .line 258
    :goto_3
    iput-boolean v10, p0, Lcom/maxmpz/widget/player/MilkWidget;->О:Z

    .line 259
    .line 260
    return-void

    .line 261
    :cond_e
    const v3, 0x7f0d0188

    .line 262
    .line 263
    .line 264
    if-ne p2, v3, :cond_f

    .line 265
    .line 266
    if-ne v2, v4, :cond_10

    .line 267
    .line 268
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->О:Z

    .line 269
    .line 270
    invoke-virtual {v6}, Lcom/maxmpz/milk/MilkRenderer;->e()V

    .line 271
    .line 272
    .line 273
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->o:Z

    .line 274
    .line 275
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 276
    .line 277
    if-eqz v0, :cond_10

    .line 278
    .line 279
    const/4 v4, 0x0

    .line 280
    const/4 v5, 0x0

    .line 281
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->р:Lcom/maxmpz/widget/MsgBus;

    .line 282
    .line 283
    const v2, 0x7f0d00ec

    .line 284
    .line 285
    .line 286
    const/4 v3, 0x1

    .line 287
    move-object v1, p0

    .line 288
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    iput-boolean v11, p0, Lcom/maxmpz/widget/player/MilkWidget;->p:Z

    .line 292
    .line 293
    return-void

    .line 294
    :cond_f
    const v3, 0x7f0d0189

    .line 295
    .line 296
    .line 297
    if-ne p2, v3, :cond_10

    .line 298
    .line 299
    if-ne v2, v4, :cond_10

    .line 300
    .line 301
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkWidget;->y()V

    .line 302
    .line 303
    .line 304
    :cond_10
    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkWidget;->y()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Landroid/view/SurfaceView;->onDetachedFromWindow()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/SurfaceView;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    iget-object p2, p1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 4
    .line 5
    iget-boolean p1, p1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x5

    .line 10
    invoke-virtual {p2, p1}, Landroid/os/Handler;->removeMessages(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1, p3, p4}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 6
    .line 7
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->o(Landroid/view/Surface;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    monitor-enter p1

    .line 4
    :try_start_0
    iget-boolean v0, p1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/maxmpz/milk/MilkRenderer;->В()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p1, Lcom/maxmpz/milk/MilkRenderer;->К:Z

    .line 13
    .line 14
    iget-object v0, p1, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 17
    :try_start_1
    iget-object v1, p1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 18
    .line 19
    const/16 v2, 0x10

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeMessages(I)V

    .line 22
    .line 23
    .line 24
    iget-object v1, p1, Lcom/maxmpz/milk/MilkRenderer;->b:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 27
    .line 28
    .line 29
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 30
    :try_start_2
    iget-object v0, p1, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 31
    .line 32
    monitor-enter v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 33
    :try_start_3
    iget-object v1, p1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 34
    .line 35
    const/4 v2, -0x3

    .line 36
    invoke-virtual {v1, v2}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Landroid/os/Message;->sendToTarget()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 41
    .line 42
    .line 43
    :try_start_4
    iget-object v1, p1, Lcom/maxmpz/milk/MilkRenderer;->d:Ljava/lang/Object;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    goto :goto_1

    .line 51
    :catch_0
    move-exception v1

    .line 52
    :try_start_5
    const-string v2, "MilkRenderer"

    .line 53
    .line 54
    const-string v3, ""

    .line 55
    .line 56
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 57
    .line 58
    .line 59
    :goto_0
    monitor-exit v0

    .line 60
    goto :goto_2

    .line 61
    :goto_1
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 62
    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    goto :goto_3

    .line 65
    :catchall_2
    move-exception v1

    .line 66
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 67
    :try_start_8
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 68
    :cond_0
    :goto_2
    monitor-exit p1

    .line 69
    return-void

    .line 70
    :goto_3
    :try_start_9
    monitor-exit p1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 71
    throw v0
.end method

.method public final x()V
    .locals 14

    .line 1
    invoke-super {p0}, Landroid/view/SurfaceView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 5
    .line 6
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget v7, v0, Lcom/maxmpz/milk/MilkRenderer;->e:I

    .line 11
    .line 12
    iget v8, v0, Lcom/maxmpz/milk/MilkRenderer;->f:I

    .line 13
    .line 14
    iget-object v1, v0, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 15
    .line 16
    iget v9, v1, Lcom/maxmpz/milk/MilkLoader;->х:I

    .line 17
    .line 18
    iget v10, v1, Lcom/maxmpz/milk/MilkLoader;->Х:F

    .line 19
    .line 20
    iget v11, v1, Lcom/maxmpz/milk/MilkLoader;->X:F

    .line 21
    .line 22
    iget v12, v1, Lcom/maxmpz/milk/MilkLoader;->x:F

    .line 23
    .line 24
    iget v13, v0, Lcom/maxmpz/milk/MilkRenderer;->o:F

    .line 25
    .line 26
    iget-object v0, v1, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 27
    .line 28
    new-instance v2, Lcom/maxmpz/milk/MilkRenderer;

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/4 v5, 0x2

    .line 35
    sget-boolean v6, Lׅ/y70;->A:Z

    .line 36
    .line 37
    move-object v4, p0

    .line 38
    invoke-direct/range {v2 .. v13}, Lcom/maxmpz/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 39
    .line 40
    .line 41
    iget-object v1, v2, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 42
    .line 43
    iput-object v0, v1, Lcom/maxmpz/milk/MilkLoader;->P:[Lׅ/i0;

    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/widget/player/MilkWidget;->H:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/maxmpz/widget/player/MilkWidget;->H:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/maxmpz/widget/player/MilkWidget;->P:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v2, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/maxmpz/widget/player/MilkWidget;->P:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p0, v1}, Landroid/view/View;->setKeepScreenOn(Z)V

    .line 25
    .line 26
    .line 27
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 28
    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->С()V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final А(ZZZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/maxmpz/milk/MilkRenderer;->B(ZZZ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final В(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/maxmpz/milk/MilkRenderer;->с(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х()V
    .locals 7

    .line 1
    sget-object v0, Lׅ/q20;->q:Lׅ/pt1;

    .line 2
    .line 3
    iget v0, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    .line 8
    .line 9
    iput v0, v1, Lcom/maxmpz/milk/MilkLoader;->К:I

    .line 10
    .line 11
    sget-object v0, Lׅ/q20;->s:Lׅ/pt1;

    .line 12
    .line 13
    iget v0, v0, Lׅ/zf0;->А:I

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    const/16 v3, 0xa

    .line 17
    .line 18
    if-ge v0, v3, :cond_0

    .line 19
    .line 20
    shl-int v0, v2, v0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const v0, 0x7fffffff

    .line 24
    .line 25
    .line 26
    :goto_0
    iput v0, v1, Lcom/maxmpz/milk/MilkLoader;->K:I

    .line 27
    .line 28
    sget-object v0, Lׅ/q20;->t:Lׅ/pt1;

    .line 29
    .line 30
    iget v0, v0, Lׅ/zf0;->А:I

    .line 31
    .line 32
    int-to-float v0, v0

    .line 33
    const/high16 v4, 0x42c80000    # 100.0f

    .line 34
    .line 35
    div-float/2addr v0, v4

    .line 36
    iget v5, p0, Lcom/maxmpz/widget/player/MilkWidget;->x:F

    .line 37
    .line 38
    mul-float v0, v0, v5

    .line 39
    .line 40
    iput v0, v1, Lcom/maxmpz/milk/MilkLoader;->y:F

    .line 41
    .line 42
    sget-object v0, Lׅ/q20;->r:Lׅ/pt1;

    .line 43
    .line 44
    iget v0, v0, Lׅ/zf0;->А:I

    .line 45
    .line 46
    int-to-float v0, v0

    .line 47
    div-float/2addr v0, v4

    .line 48
    iget v4, p0, Lcom/maxmpz/widget/player/MilkWidget;->y:F

    .line 49
    .line 50
    mul-float v0, v0, v4

    .line 51
    .line 52
    iput v0, v1, Lcom/maxmpz/milk/MilkLoader;->у:F

    .line 53
    .line 54
    sget-object v0, Lׅ/q20;->s0:Lׅ/pt1;

    .line 55
    .line 56
    iget v0, v0, Lׅ/zf0;->А:I

    .line 57
    .line 58
    sget-object v4, Lׅ/q20;->t0:Lׅ/st1;

    .line 59
    .line 60
    iget-object v4, v4, Lׅ/zx1;->А:Ljava/lang/String;

    .line 61
    .line 62
    iget-boolean v5, p0, Lcom/maxmpz/widget/player/MilkWidget;->K:Z

    .line 63
    .line 64
    const/4 v6, 0x0

    .line 65
    if-eqz v5, :cond_1

    .line 66
    .line 67
    sget-object v5, Lׅ/q20;->u0:Lׅ/mt1;

    .line 68
    .line 69
    iget-boolean v5, v5, Lׅ/hh;->А:Z

    .line 70
    .line 71
    if-eqz v5, :cond_1

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const/4 v2, 0x0

    .line 75
    :goto_1
    invoke-static {v0, v6, v3}, Lcom/maxmpz/utils/Utils;->у(III)I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget v3, v1, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 80
    .line 81
    if-ne v0, v3, :cond_3

    .line 82
    .line 83
    iget-object v3, v1, Lcom/maxmpz/milk/MilkLoader;->H:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v3, v4}, Lcom/maxmpz/utils/TUtils;->y(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_3

    .line 90
    .line 91
    iget-boolean v3, v1, Lcom/maxmpz/milk/MilkLoader;->Р:Z

    .line 92
    .line 93
    if-eq v2, v3, :cond_2

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_2
    return-void

    .line 97
    :cond_3
    :goto_2
    iput v0, v1, Lcom/maxmpz/milk/MilkLoader;->Н:I

    .line 98
    .line 99
    iput-object v4, v1, Lcom/maxmpz/milk/MilkLoader;->H:Ljava/lang/String;

    .line 100
    .line 101
    iput-boolean v2, v1, Lcom/maxmpz/milk/MilkLoader;->Р:Z

    .line 102
    .line 103
    iput v6, v1, Lcom/maxmpz/milk/MilkLoader;->o:I

    .line 104
    .line 105
    return-void
.end method

.method public final х(IIII)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkWidget;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/maxmpz/milk/MilkRenderer;->b(IIII)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.class public Lcom/maxmpz/widget/player/MilkFRS;
.super Lׅ/hu0;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# static fields
.field public static final C:Lׅ/у;


# instance fields
.field public H:Lcom/maxmpz/widget/MsgBus;

.field public final K:Lcom/maxmpz/widget/StateBus;

.field public final O:Ljava/lang/String;

.field public P:Z

.field public o:Z

.field public final p:Landroid/app/Activity;

.field public y:Lcom/maxmpz/widget/MsgBus;

.field public final О:I

.field public final Р:Lcom/maxmpz/widget/MsgBus;

.field public о:J

.field public р:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/у;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, Lׅ/у;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/maxmpz/widget/player/MilkFRS;->C:Lׅ/у;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, p1, v0, v1, v1}, Lcom/maxmpz/widget/player/MilkFRS;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/player/MilkFRS;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 19

    move-object/from16 v2, p0

    move-object/from16 v12, p1

    move-object/from16 v13, p2

    move/from16 v14, p3

    move/from16 v15, p4

    .line 3
    invoke-direct/range {p0 .. p3}, Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    sget-object v0, Lׅ/e91;->В:[I

    invoke-virtual {v12, v13, v0, v14, v15}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    const/4 v1, 0x0

    const/high16 v3, -0x1000000

    .line 5
    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v5

    const/4 v4, 0x1

    .line 6
    invoke-virtual {v0, v4, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v6

    if-eqz v5, :cond_0

    if-nez v6, :cond_1

    .line 7
    :cond_0
    invoke-virtual {v2, v1}, Landroid/view/TextureView;->setOpaque(Z)V

    :cond_1
    const/4 v3, 0x2

    const/4 v7, 0x0

    .line 8
    invoke-virtual {v0, v3, v7}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v11

    move-object v3, v0

    .line 9
    new-instance v0, Lcom/maxmpz/milk/MilkRenderer;

    const/4 v7, 0x0

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    const/4 v9, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    move-object v8, v3

    const/4 v3, 0x1

    const/16 v16, 0x1

    const/4 v4, 0x2

    const/16 v17, 0x0

    const/4 v7, -0x1

    move-object/from16 v18, v8

    const/high16 v8, -0x40800000    # -1.0f

    move-object/from16 v12, v18

    const/4 v13, 0x0

    invoke-direct/range {v0 .. v11}, Lcom/maxmpz/milk/MilkRenderer;-><init>(Landroid/content/Context;Landroid/view/View;IIIIIFFFF)V

    .line 10
    iput-object v0, v2, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    const/4 v1, 0x6

    const/high16 v3, 0x3f800000    # 1.0f

    .line 11
    invoke-virtual {v12, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    .line 12
    iget-object v0, v0, Lcom/maxmpz/milk/MilkRenderer;->х:Lcom/maxmpz/milk/MilkLoader;

    iput v1, v0, Lcom/maxmpz/milk/MilkLoader;->y:F

    const/4 v1, 0x5

    .line 13
    invoke-virtual {v12, v1, v13}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    .line 14
    iput v1, v0, Lcom/maxmpz/milk/MilkLoader;->К:I

    const/4 v1, 0x4

    const/16 v4, 0x20

    .line 15
    invoke-virtual {v12, v1, v4}, Landroid/content/res/TypedArray;->getInteger(II)I

    move-result v1

    .line 16
    iput v1, v0, Lcom/maxmpz/milk/MilkLoader;->K:I

    const/4 v1, 0x7

    .line 17
    invoke-virtual {v12, v1, v3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v1

    .line 18
    iput v1, v0, Lcom/maxmpz/milk/MilkLoader;->у:F

    .line 19
    invoke-virtual {v12}, Landroid/content/res/TypedArray;->recycle()V

    .line 20
    invoke-virtual {v2, v2}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    .line 21
    sget-object v0, Lׅ/m91;->Z:[I

    move-object/from16 v12, p1

    move-object/from16 v1, p2

    invoke-virtual {v12, v1, v0, v14, v15}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    .line 22
    invoke-virtual {v0, v13, v13}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v1

    iput v1, v2, Lcom/maxmpz/widget/player/MilkFRS;->О:I

    const/4 v3, 0x1

    .line 23
    invoke-virtual {v0, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 24
    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v4, :cond_2

    .line 25
    const-string v4, "internal://#fft2inv"

    .line 26
    :cond_2
    iput-object v4, v2, Lcom/maxmpz/widget/player/MilkFRS;->O:Ljava/lang/String;

    if-eqz v1, :cond_3

    .line 27
    sget-object v0, Lcom/maxmpz/widget/player/MilkFRS;->C:Lׅ/у;

    invoke-virtual {v2, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 28
    invoke-virtual {v2, v3}, Landroid/view/View;->setClipToOutline(Z)V

    :cond_3
    const v0, 0x7f0d015d

    .line 29
    invoke-static {v12, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->y:Lcom/maxmpz/widget/MsgBus;

    .line 30
    invoke-static {v12}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->p:Landroid/app/Activity;

    const v0, 0x7f0d0034

    .line 31
    invoke-static {v12, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->Р:Lcom/maxmpz/widget/MsgBus;

    const v0, 0x7f0d0033

    .line 32
    invoke-static {v12, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->K:Lcom/maxmpz/widget/StateBus;

    .line 33
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    move-result-object v0

    iput-object v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->H:Lcom/maxmpz/widget/MsgBus;

    return-void
.end method


# virtual methods
.method public final X()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->o:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-wide v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->о:J

    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->p:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->P:Z

    .line 34
    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    const/4 v6, 0x0

    .line 39
    iget-object v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    const v3, 0x7f0d00ec

    .line 42
    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    move-object v2, p0

    .line 46
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    iput-boolean v0, v2, Lcom/maxmpz/widget/player/MilkFRS;->P:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    move-object v2, p0

    .line 54
    :goto_0
    iget-object v0, v2, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 55
    .line 56
    iget-object v1, v0, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 57
    .line 58
    iget-boolean v0, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 59
    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    const/16 v0, 0xa

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeMessages(I)V

    .line 65
    .line 66
    .line 67
    const/16 v3, 0xb

    .line 68
    .line 69
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 70
    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-virtual {v1, v0, v3, v3}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 78
    .line 79
    .line 80
    return-void

    .line 81
    :cond_1
    move-object v2, p0

    .line 82
    :cond_2
    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 6

    .line 1
    invoke-super {p0}, Lׅ/hu0;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->y:Lcom/maxmpz/widget/MsgBus;

    .line 5
    .line 6
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->H:Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->o:Z

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 18
    .line 19
    iget-object v2, v1, Lcom/maxmpz/milk/MilkRenderer;->В:Lcom/maxmpz/milk/B;

    .line 20
    .line 21
    iget-boolean v3, v1, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    const/16 v3, 0xc

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeMessages(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v3, v0, v5, v4}, Landroid/os/Handler;->obtainMessage(IIILjava/lang/Object;)Landroid/os/Message;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 37
    .line 38
    .line 39
    :cond_0
    sget-object v0, Lׅ/q20;->e:Lׅ/pt1;

    .line 40
    .line 41
    iget v0, v0, Lׅ/zf0;->А:I

    .line 42
    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->O:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {v1, v0, v4, v5}, Lcom/maxmpz/milk/MilkRenderer;->C(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    :cond_2
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->p:Landroid/app/Activity;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-nez v2, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_4

    .line 66
    .line 67
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->K:Lcom/maxmpz/widget/StateBus;

    .line 68
    .line 69
    const v2, 0x7f0d00c7

    .line 70
    .line 71
    .line 72
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    const-wide/16 v4, 0x0

    .line 77
    .line 78
    cmp-long v0, v2, v4

    .line 79
    .line 80
    if-eqz v0, :cond_3

    .line 81
    .line 82
    iput-wide v2, p0, Lcom/maxmpz/widget/player/MilkFRS;->о:J

    .line 83
    .line 84
    invoke-virtual {v1, v2, v3}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 85
    .line 86
    .line 87
    :cond_3
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkFRS;->X()V

    .line 88
    .line 89
    .line 90
    :cond_4
    :goto_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    const v0, 0x7f0d008e

    .line 4
    .line 5
    .line 6
    if-ne p2, v0, :cond_1

    .line 7
    .line 8
    iget-object p2, p0, Lcom/maxmpz/widget/player/MilkFRS;->K:Lcom/maxmpz/widget/StateBus;

    .line 9
    .line 10
    const p3, 0x7f0d00c7

    .line 11
    .line 12
    .line 13
    invoke-interface {p2, p3}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide p2

    .line 17
    const-wide/16 p4, 0x0

    .line 18
    .line 19
    cmp-long v0, p2, p4

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iput-wide p2, p0, Lcom/maxmpz/widget/player/MilkFRS;->о:J

    .line 24
    .line 25
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    move-object v3, p0

    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :cond_1
    const v0, 0x7f0d0094

    .line 33
    .line 34
    .line 35
    if-ne p2, v0, :cond_2

    .line 36
    .line 37
    int-to-long p2, p3

    .line 38
    int-to-long p4, p4

    .line 39
    const/16 v0, 0x20

    .line 40
    .line 41
    shl-long/2addr p4, v0

    .line 42
    or-long/2addr p2, p4

    .line 43
    iput-wide p2, p0, Lcom/maxmpz/widget/player/MilkFRS;->о:J

    .line 44
    .line 45
    invoke-virtual {p1, p2, p3}, Lcom/maxmpz/milk/MilkRenderer;->a(J)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkFRS;->X()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_2
    const p3, 0x7f0d0185

    .line 53
    .line 54
    .line 55
    const/4 p4, 0x1

    .line 56
    iget-object v0, p0, Lcom/maxmpz/widget/player/MilkFRS;->p:Landroid/app/Activity;

    .line 57
    .line 58
    if-ne p2, p3, :cond_3

    .line 59
    .line 60
    if-ne p5, v0, :cond_0

    .line 61
    .line 62
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_0

    .line 67
    .line 68
    iput-boolean p4, p0, Lcom/maxmpz/widget/player/MilkFRS;->o:Z

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkFRS;->X()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    const p3, 0x7f0d0186

    .line 75
    .line 76
    .line 77
    const/4 v1, 0x0

    .line 78
    if-ne p2, p3, :cond_4

    .line 79
    .line 80
    if-ne p5, v0, :cond_0

    .line 81
    .line 82
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/MilkFRS;->р:Z

    .line 83
    .line 84
    if-eqz p1, :cond_0

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkFRS;->X()V

    .line 87
    .line 88
    .line 89
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->р:Z

    .line 90
    .line 91
    return-void

    .line 92
    :cond_4
    const p3, 0x7f0d0187

    .line 93
    .line 94
    .line 95
    if-ne p2, p3, :cond_5

    .line 96
    .line 97
    if-ne p5, v0, :cond_0

    .line 98
    .line 99
    iput-boolean p4, p0, Lcom/maxmpz/widget/player/MilkFRS;->р:Z

    .line 100
    .line 101
    return-void

    .line 102
    :cond_5
    const p3, 0x7f0d0188

    .line 103
    .line 104
    .line 105
    if-ne p2, p3, :cond_6

    .line 106
    .line 107
    if-ne p5, v0, :cond_0

    .line 108
    .line 109
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->o:Z

    .line 110
    .line 111
    iput-boolean v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->р:Z

    .line 112
    .line 113
    invoke-virtual {p1}, Lcom/maxmpz/milk/MilkRenderer;->e()V

    .line 114
    .line 115
    .line 116
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/MilkFRS;->P:Z

    .line 117
    .line 118
    if-eqz p1, :cond_0

    .line 119
    .line 120
    const/4 v6, 0x0

    .line 121
    const/4 v7, 0x0

    .line 122
    iget-object v2, p0, Lcom/maxmpz/widget/player/MilkFRS;->Р:Lcom/maxmpz/widget/MsgBus;

    .line 123
    .line 124
    const v4, 0x7f0d00ec

    .line 125
    .line 126
    .line 127
    const/4 v5, 0x0

    .line 128
    move-object v3, p0

    .line 129
    invoke-interface/range {v2 .. v7}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    iput-boolean v1, v3, Lcom/maxmpz/widget/player/MilkFRS;->P:Z

    .line 133
    .line 134
    return-void

    .line 135
    :cond_6
    move-object v3, p0

    .line 136
    const p1, 0x7f0d0189

    .line 137
    .line 138
    .line 139
    if-ne p2, p1, :cond_7

    .line 140
    .line 141
    if-ne p5, v0, :cond_7

    .line 142
    .line 143
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/MilkFRS;->Х()V

    .line 144
    .line 145
    .line 146
    :cond_7
    :goto_0
    return-void
.end method

.method public final Х()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/hu0;->B:Lcom/maxmpz/milk/MilkRenderer;

    .line 2
    .line 3
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->y:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    invoke-interface {v1, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->y:Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/maxmpz/widget/player/MilkFRS;->H:Lcom/maxmpz/widget/MsgBus;

    .line 17
    .line 18
    invoke-interface {v2, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Lcom/maxmpz/widget/player/MilkFRS;->H:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    :cond_0
    iget-boolean v1, v0, Lcom/maxmpz/milk/MilkRenderer;->p:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/maxmpz/milk/MilkRenderer;->С()V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lׅ/hu0;->A:Landroid/view/Surface;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/view/Surface;->release()V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-object v0, p0, Lׅ/hu0;->A:Landroid/view/Surface;

    .line 39
    .line 40
    iput-object v0, p0, Lׅ/hu0;->x:Landroid/graphics/SurfaceTexture;

    .line 41
    .line 42
    :cond_1
    return-void
.end method

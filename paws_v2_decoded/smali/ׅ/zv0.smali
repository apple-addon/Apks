.class public abstract Lׅ/zv0;
.super Lcom/maxmpz/widget/base/FastLayout;
.source "_"

# interfaces
.implements Lׅ/rl;
.implements Lcom/maxmpz/widget/MsgBusSubscriber;
.implements Lׅ/v10;
.implements Lׅ/xb;
.implements Lׅ/fm1;
.implements Lׅ/hm1;


# static fields
.field public static final d0:Lׅ/bg;


# instance fields
.field public D:Lcom/maxmpz/widget/player/NavbarExtension;

.field public final E:Lׅ/w10;

.field public F:I

.field public G:I

.field public I:Lׅ/zb;

.field public final J:Lcom/maxmpz/widget/MsgBus;

.field public final L:Lcom/maxmpz/widget/StateBus;

.field public final M:Lcom/maxmpz/widget/MsgBus;

.field public final N:Lcom/maxmpz/widget/StateBus;

.field public final Q:Lcom/maxmpz/widget/StateBus;

.field public R:Lׅ/yv0;

.field public S:Landroid/graphics/drawable/Drawable;

.field public T:Landroid/graphics/drawable/Drawable;

.field public U:Z

.field public V:F

.field public W:Z

.field public a0:Z

.field public final b0:Lׅ/bf1;

.field public c0:Z

.field public final t:Lׅ/qo;

.field public u:Landroid/view/ViewGroup;

.field public v:Z

.field public w:Z

.field public final z:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lׅ/ox0;->В:Lׅ/bg;

    .line 2
    .line 3
    sput-object v0, Lׅ/zv0;->d0:Lׅ/bg;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0, v0}, Lcom/maxmpz/widget/base/FastLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Lׅ/w10;

    .line 6
    .line 7
    invoke-direct {p2, p0}, Lׅ/w10;-><init>(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lׅ/zv0;->E:Lׅ/w10;

    .line 11
    .line 12
    const/4 p2, -0x1

    .line 13
    iput p2, p0, Lׅ/zv0;->G:I

    .line 14
    .line 15
    new-instance p2, Lׅ/qo;

    .line 16
    .line 17
    invoke-direct {p2, p1}, Lׅ/qo;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object p2, p0, Lׅ/zv0;->t:Lׅ/qo;

    .line 21
    .line 22
    instance-of p2, p1, Landroid/app/Application;

    .line 23
    .line 24
    if-nez p2, :cond_0

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object p2, p1

    .line 32
    :goto_0
    const-string v0, "RestLibrary"

    .line 33
    .line 34
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    check-cast p2, Lׅ/bf1;

    .line 39
    .line 40
    if-eqz p2, :cond_2

    .line 41
    .line 42
    iput-object p2, p0, Lׅ/zv0;->b0:Lׅ/bf1;

    .line 43
    .line 44
    const p2, 0x7f0d015d

    .line 45
    .line 46
    .line 47
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 52
    .line 53
    const v0, 0x7f0d015b

    .line 54
    .line 55
    .line 56
    invoke-static {p1, v0}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Lׅ/zv0;->Q:Lcom/maxmpz/widget/StateBus;

    .line 61
    .line 62
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lׅ/zv0;->J:Lcom/maxmpz/widget/MsgBus;

    .line 67
    .line 68
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    iput-object p2, p0, Lׅ/zv0;->L:Lcom/maxmpz/widget/StateBus;

    .line 73
    .line 74
    const p2, 0x7f0d0033

    .line 75
    .line 76
    .line 77
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lׅ/zv0;->N:Lcom/maxmpz/widget/StateBus;

    .line 82
    .line 83
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    iput-object p1, p0, Lׅ/zv0;->M:Lcom/maxmpz/widget/MsgBus;

    .line 88
    .line 89
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 90
    .line 91
    const/16 p2, 0x1c

    .line 92
    .line 93
    if-lt p1, p2, :cond_1

    .line 94
    .line 95
    sget-object p1, Lׅ/iz0;->В:Lׅ/у;

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 98
    .line 99
    .line 100
    :cond_1
    return-void

    .line 101
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 102
    .line 103
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p1
.end method


# virtual methods
.method public final I0(Lׅ/nm1;IZ)V
    .locals 3

    .line 1
    iget-object p1, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p1, Lׅ/yv0;

    .line 4
    .line 5
    if-eqz p1, :cond_5

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lׅ/zv0;->U:Z

    .line 9
    .line 10
    iput-object p1, p0, Lׅ/zv0;->R:Lׅ/yv0;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getDrawableState()[I

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object p3, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 17
    .line 18
    iget-object p1, p1, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    sget-object v0, Lׅ/zv0;->d0:Lׅ/bg;

    .line 21
    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    if-eq p1, p3, :cond_1

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    if-eqz p3, :cond_0

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getConstantState()Landroid/graphics/drawable/Drawable$ConstantState;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    if-ne v1, v2, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iput-object p1, p0, Lׅ/zv0;->T:Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    .line 49
    .line 50
    .line 51
    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->К(Landroid/graphics/drawable/Drawable;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_0
    iput-object v0, p0, Lׅ/zv0;->T:Landroid/graphics/drawable/Drawable;

    .line 59
    .line 60
    move-object p1, v0

    .line 61
    :cond_2
    :goto_1
    if-eqz p3, :cond_4

    .line 62
    .line 63
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    const/16 v0, 0xff

    .line 68
    .line 69
    if-eq p2, v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    sget-object p2, Lׅ/ox0;->В:Lׅ/bg;

    .line 80
    .line 81
    if-eq p1, p2, :cond_4

    .line 82
    .line 83
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_2
    const/4 p1, 0x0

    .line 87
    iput p1, p0, Lׅ/zv0;->V:F

    .line 88
    .line 89
    const/4 p1, 0x0

    .line 90
    iput-boolean p1, p0, Lׅ/zv0;->U:Z

    .line 91
    .line 92
    :cond_5
    return-void
.end method

.method public final J0(Landroid/view/View;)I
    .locals 9

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v0, :cond_4

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const v1, 0x7f0d014b

    .line 14
    .line 15
    .line 16
    if-ne v0, v1, :cond_4

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    instance-of p1, p1, Lcom/maxmpz/widget/base/BusActionButton;

    .line 23
    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const p1, 0x7f0d0050

    .line 28
    .line 29
    .line 30
    if-eq v3, p1, :cond_3

    .line 31
    .line 32
    iget-boolean p1, p0, Lׅ/zv0;->v:Z

    .line 33
    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object p1, p0, Lׅ/zv0;->L:Lcom/maxmpz/widget/StateBus;

    .line 38
    .line 39
    const v0, 0x7f0d0089

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v0}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v4, -0x1

    .line 52
    const/4 v5, 0x1

    .line 53
    const/4 v6, 0x0

    .line 54
    move-object v2, p0

    .line 55
    invoke-virtual/range {v2 .. v8}, Lׅ/zv0;->v1(IIZZZLandroid/net/Uri;)V

    .line 56
    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    :goto_0
    invoke-virtual {p0}, Lׅ/zv0;->w1()V

    .line 60
    .line 61
    .line 62
    :goto_1
    const/4 p1, 0x2

    .line 63
    return p1

    .line 64
    :cond_4
    const/4 p1, 0x1

    .line 65
    return p1
.end method

.method public final Q(Lׅ/nm1;ZII)V
    .locals 4

    .line 1
    iget-object p1, p0, Lׅ/zv0;->R:Lׅ/yv0;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lׅ/zv0;->U:Z

    .line 8
    .line 9
    iget-object p3, p0, Lׅ/zv0;->T:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    sget-object v0, Lׅ/zv0;->d0:Lׅ/bg;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/16 v2, 0xff

    .line 16
    .line 17
    if-eqz p2, :cond_1

    .line 18
    .line 19
    if-eq p3, v0, :cond_3

    .line 20
    .line 21
    iput-boolean p1, p0, Lׅ/zv0;->W:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    invoke-super {p0, p3}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 40
    .line 41
    .line 42
    iput-object p3, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    invoke-virtual {p0, p1, p2, v3, v0}, Landroid/view/View;->setPadding(IIII)V

    .line 45
    .line 46
    .line 47
    iput-boolean p4, p0, Lׅ/zv0;->W:Z

    .line 48
    .line 49
    if-eqz p3, :cond_3

    .line 50
    .line 51
    invoke-virtual {p3}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-eq p1, v2, :cond_3

    .line 56
    .line 57
    invoke-virtual {p3, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    iget-object p1, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p1, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 66
    .line 67
    .line 68
    :cond_2
    if-eqz p3, :cond_3

    .line 69
    .line 70
    if-eq p3, v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {p3, v1}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 73
    .line 74
    .line 75
    :cond_3
    :goto_0
    iput-boolean p4, p0, Lׅ/zv0;->U:Z

    .line 76
    .line 77
    iput-object v1, p0, Lׅ/zv0;->T:Landroid/graphics/drawable/Drawable;

    .line 78
    .line 79
    iput-object v1, p0, Lׅ/zv0;->R:Lׅ/yv0;

    .line 80
    .line 81
    return-void
.end method

.method public final synthetic U(FFZ)V
    .locals 0

    .line 1
    return-void
.end method

.method public final synthetic W(FFZ)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final W0(Lׅ/nm1;F)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/zv0;->R:Lׅ/yv0;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 7
    .line 8
    cmpl-float v0, p2, p1

    .line 9
    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    const/high16 p2, 0x3f800000    # 1.0f

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    cmpg-float v0, p2, p1

    .line 17
    .line 18
    if-gez v0, :cond_2

    .line 19
    .line 20
    const/4 p2, 0x0

    .line 21
    :cond_2
    :goto_0
    iput p2, p0, Lׅ/zv0;->V:F

    .line 22
    .line 23
    return-void
.end method

.method public final synthetic h0(FF)V
    .locals 0

    .line 1
    return-void
.end method

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final i0(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->E:Lׅ/w10;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/w10;->i0(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final invalidateDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/zv0;->U:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->invalidateDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/View;)I
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Landroid/view/View;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const v2, 0x7f0d014b

    .line 15
    .line 16
    .line 17
    if-ne v0, v2, :cond_6

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const p1, 0x7f0d004d

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    if-ne v4, p1, :cond_0

    .line 28
    .line 29
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lׅ/zv0;->b0:Lׅ/bf1;

    .line 33
    .line 34
    iget-object v9, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 35
    .line 36
    const/4 v5, -0x1

    .line 37
    const/4 v6, 0x1

    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v8, 0x0

    .line 40
    move-object v3, p0

    .line 41
    invoke-virtual/range {v3 .. v9}, Lׅ/zv0;->v1(IIZZZLandroid/net/Uri;)V

    .line 42
    .line 43
    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_0
    move-object v3, p0

    .line 47
    const p1, 0x7f0d0051

    .line 48
    .line 49
    .line 50
    const-string v2, "android.intent.action.MAIN"

    .line 51
    .line 52
    if-ne v4, p1, :cond_2

    .line 53
    .line 54
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 55
    .line 56
    .line 57
    move-object p1, v3

    .line 58
    check-cast p1, Lcom/maxmpz/audioplayer/widget/Navbar;

    .line 59
    .line 60
    iget-object v4, p1, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 61
    .line 62
    if-eqz v4, :cond_1

    .line 63
    .line 64
    invoke-virtual {v4, v0, v1}, Lcom/maxmpz/widget/player/NavbarExtension;->d(ZZ)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance v0, Landroid/content/Intent;

    .line 72
    .line 73
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/EqPresetsActivity;

    .line 77
    .line 78
    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const p1, 0x7f0d0050

    .line 87
    .line 88
    .line 89
    if-ne v4, p1, :cond_5

    .line 90
    .line 91
    invoke-static {p0, v0}, Lׅ/h0;->О(Landroid/view/View;I)V

    .line 92
    .line 93
    .line 94
    move-object p1, v3

    .line 95
    check-cast p1, Lcom/maxmpz/audioplayer/widget/Navbar;

    .line 96
    .line 97
    iget-object v0, p1, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 98
    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    new-instance v4, Lׅ/f50;

    .line 102
    .line 103
    const/16 v5, 0x14

    .line 104
    .line 105
    invoke-direct {v4, v5, p1}, Lׅ/f50;-><init>(ILjava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    const-wide/16 v5, 0xfa

    .line 109
    .line 110
    invoke-virtual {v0, v4, v5, v6}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 111
    .line 112
    .line 113
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    new-instance v0, Landroid/content/Intent;

    .line 118
    .line 119
    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    const-class v2, Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 123
    .line 124
    invoke-virtual {v0, p1, v2}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    sget-object v2, Lׅ/q20;->H:Lׅ/fi0;

    .line 129
    .line 130
    iget-object v4, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 131
    .line 132
    if-nez v4, :cond_4

    .line 133
    .line 134
    const-string v4, "ui_theme"

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    const-string v4, "ui_theme_opts"

    .line 138
    .line 139
    :goto_0
    const-string v5, "open_path"

    .line 140
    .line 141
    invoke-virtual {v0, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    const-string v4, "theme_pak"

    .line 145
    .line 146
    iget-object v2, v2, Lׅ/zx1;->А:Ljava/lang/String;

    .line 147
    .line 148
    invoke-virtual {v0, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 149
    .line 150
    .line 151
    sget-object v2, Lׅ/q20;->Р:Lׅ/ci0;

    .line 152
    .line 153
    iget v2, v2, Lׅ/zf0;->А:I

    .line 154
    .line 155
    const-string v4, "theme_id"

    .line 156
    .line 157
    invoke-virtual {v0, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 158
    .line 159
    .line 160
    const-string v2, "no_backstack"

    .line 161
    .line 162
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 166
    .line 167
    .line 168
    :cond_5
    :goto_1
    const/4 p1, 0x2

    .line 169
    return p1

    .line 170
    :cond_6
    move-object v3, p0

    .line 171
    return v1
.end method

.method public final l0(Lׅ/nm1;ILandroid/util/AttributeSet;IIILׅ/nm1;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p6

    .line 5
    sget-object v0, Lׅ/m91;->x:[I

    .line 6
    .line 7
    invoke-virtual {p6, p3, v0, p4, p5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    iget-object p4, p1, Lׅ/nm1;->С:Lׅ/nm1;

    .line 12
    .line 13
    iget-object p5, p4, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p5, Lׅ/yv0;

    .line 16
    .line 17
    if-nez p5, :cond_0

    .line 18
    .line 19
    new-instance p5, Lׅ/yv0;

    .line 20
    .line 21
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    iget-object p6, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    iput-object p6, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    iput-object p5, p4, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 29
    .line 30
    :cond_0
    const p4, 0x7f0d0133

    .line 31
    .line 32
    .line 33
    if-ne p2, p4, :cond_1

    .line 34
    .line 35
    iget p2, p1, Lׅ/nm1;->о:I

    .line 36
    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance p5, Lׅ/yv0;

    .line 41
    .line 42
    invoke-direct {p5}, Ljava/lang/Object;-><init>()V

    .line 43
    .line 44
    .line 45
    if-eqz p7, :cond_2

    .line 46
    .line 47
    iget-object p2, p7, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p2, Lׅ/yv0;

    .line 50
    .line 51
    if-eqz p2, :cond_2

    .line 52
    .line 53
    iget-object p2, p2, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    iput-object p2, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 56
    .line 57
    :cond_2
    :goto_0
    iput-object p5, p1, Lׅ/nm1;->с:Ljava/lang/Object;

    .line 58
    .line 59
    const/4 p1, 0x0

    .line 60
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->getType(I)I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    const/16 p4, 0x10

    .line 65
    .line 66
    const/4 p6, 0x0

    .line 67
    if-lt p2, p4, :cond_3

    .line 68
    .line 69
    const/16 p4, 0x1f

    .line 70
    .line 71
    if-gt p2, p4, :cond_3

    .line 72
    .line 73
    invoke-virtual {p3, p1, p1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 74
    .line 75
    .line 76
    move-result p4

    .line 77
    if-nez p4, :cond_3

    .line 78
    .line 79
    iput-object p6, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_3
    if-eqz p2, :cond_4

    .line 83
    .line 84
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iput-object p1, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 92
    .line 93
    const/16 p4, 0x16

    .line 94
    .line 95
    if-lt p2, p4, :cond_5

    .line 96
    .line 97
    invoke-virtual {p3, p1}, Landroid/content/res/TypedArray;->hasValueOrEmpty(I)Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_5

    .line 102
    .line 103
    iput-object p6, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    iget-object p1, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 107
    .line 108
    if-nez p1, :cond_6

    .line 109
    .line 110
    sget-object p1, Lׅ/zv0;->d0:Lׅ/bg;

    .line 111
    .line 112
    iput-object p1, p5, Lׅ/yv0;->В:Landroid/graphics/drawable/Drawable;

    .line 113
    .line 114
    :cond_6
    :goto_1
    invoke-virtual {p3}, Landroid/content/res/TypedArray;->recycle()V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0d014a

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/maxmpz/widget/player/NavbarExtension;

    .line 21
    .line 22
    iput-object v0, p0, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iput-object p0, v0, Lcom/maxmpz/widget/player/NavbarExtension;->G:Lׅ/zv0;

    .line 27
    .line 28
    :cond_0
    const v0, 0x7f0d014b

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/view/ViewGroup;

    .line 36
    .line 37
    iput-object v0, p0, Lׅ/zv0;->u:Landroid/view/ViewGroup;

    .line 38
    .line 39
    iget-object v0, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 40
    .line 41
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lׅ/zv0;->J:Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lׅ/zv0;->M:Lcom/maxmpz/widget/MsgBus;

    .line 50
    .line 51
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 12

    .line 1
    const v2, 0x7f0d0097

    .line 2
    .line 3
    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    if-ne p2, v2, :cond_1

    .line 7
    .line 8
    if-ne p3, v4, :cond_0

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    :cond_0
    const v1, 0x7f010472

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1, v3}, Lׅ/zv0;->z(IZ)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_1
    const v5, 0x7f0d005a

    .line 19
    .line 20
    .line 21
    if-ne p2, v5, :cond_2

    .line 22
    .line 23
    iget-boolean v1, p0, Lׅ/zv0;->v:Z

    .line 24
    .line 25
    if-eqz v1, :cond_4

    .line 26
    .line 27
    invoke-virtual {p0, v4}, Lׅ/zv0;->u1(Z)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    const v5, 0x7f0d0050

    .line 32
    .line 33
    .line 34
    if-ne p2, v5, :cond_3

    .line 35
    .line 36
    invoke-virtual {p0}, Lׅ/zv0;->w1()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_3
    const v6, 0x7f0d0628

    .line 41
    .line 42
    .line 43
    const v7, 0x7f0d0054

    .line 44
    .line 45
    .line 46
    const v8, 0x7f0d0053

    .line 47
    .line 48
    .line 49
    const v9, 0x7f0d0052

    .line 50
    .line 51
    .line 52
    const v10, 0x7f0d0055

    .line 53
    .line 54
    .line 55
    if-eq p2, v10, :cond_5

    .line 56
    .line 57
    if-eq p2, v9, :cond_5

    .line 58
    .line 59
    if-eq p2, v8, :cond_5

    .line 60
    .line 61
    if-eq p2, v7, :cond_5

    .line 62
    .line 63
    if-ne p2, v6, :cond_4

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_4
    return-void

    .line 67
    :cond_5
    :goto_0
    const/high16 v11, 0x10000000

    .line 68
    .line 69
    and-int v11, p4, v11

    .line 70
    .line 71
    if-eqz v11, :cond_6

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_6
    const/4 v4, 0x0

    .line 75
    :goto_1
    if-ne p2, v10, :cond_7

    .line 76
    .line 77
    const v5, 0x7f0d0051

    .line 78
    .line 79
    .line 80
    const v1, 0x7f0d0051

    .line 81
    .line 82
    .line 83
    goto :goto_2

    .line 84
    :cond_7
    if-ne p2, v9, :cond_8

    .line 85
    .line 86
    const v5, 0x7f0d004d

    .line 87
    .line 88
    .line 89
    const v1, 0x7f0d004d

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_8
    if-ne p2, v8, :cond_9

    .line 94
    .line 95
    const v5, 0x7f0d004e

    .line 96
    .line 97
    .line 98
    const v1, 0x7f0d004e

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_9
    if-ne p2, v7, :cond_a

    .line 103
    .line 104
    const v5, 0x7f0d004f

    .line 105
    .line 106
    .line 107
    const v1, 0x7f0d004f

    .line 108
    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_a
    if-ne p2, v5, :cond_b

    .line 112
    .line 113
    const v1, 0x7f0d0050

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_b
    if-ne p2, v6, :cond_c

    .line 118
    .line 119
    const v1, 0x7f0d0628

    .line 120
    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_c
    const/4 v5, -0x1

    .line 124
    const/4 v1, -0x1

    .line 125
    :goto_2
    const/4 v5, 0x1

    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v3, 0x0

    .line 128
    move-object v0, p0

    .line 129
    move v2, p3

    .line 130
    invoke-virtual/range {v0 .. v6}, Lׅ/zv0;->v1(IIZZZLandroid/net/Uri;)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public final onCreateDrawableState(I)[I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/zv0;->E:Lׅ/w10;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onCreateDrawableState(I)[I

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-object v1, v0, Lׅ/w10;->A:Lׅ/cx;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    iget v1, v1, Lׅ/cx;->B:I

    .line 17
    .line 18
    :goto_0
    add-int/2addr v1, p1

    .line 19
    invoke-super {p0, v1}, Landroid/view/ViewGroup;->onCreateDrawableState(I)[I

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {v0, p1}, Lׅ/w10;->B([I)[I

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method

.method public onDetachedFromWindow()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/zv0;->J:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lׅ/zv0;->M:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->onDetachedFromWindow()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget-object v2, p0, Lׅ/zv0;->R:Lׅ/yv0;

    .line 10
    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    const/high16 v2, 0x437f0000    # 255.0f

    .line 14
    .line 15
    iget v3, p0, Lׅ/zv0;->V:F

    .line 16
    .line 17
    mul-float v3, v3, v2

    .line 18
    .line 19
    const/high16 v2, 0x3f000000    # 0.5f

    .line 20
    .line 21
    add-float/2addr v3, v2

    .line 22
    float-to-int v2, v3

    .line 23
    rsub-int v3, v2, 0xff

    .line 24
    .line 25
    iget-object v4, p0, Lׅ/zv0;->T:Landroid/graphics/drawable/Drawable;

    .line 26
    .line 27
    iget-object v5, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    sget-object v6, Lׅ/zv0;->d0:Lׅ/bg;

    .line 30
    .line 31
    const/4 v7, 0x1

    .line 32
    const/4 v8, 0x0

    .line 33
    if-ne v4, v6, :cond_0

    .line 34
    .line 35
    if-eqz v5, :cond_3

    .line 36
    .line 37
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getAlpha()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/16 v1, 0xff

    .line 42
    .line 43
    if-eq v0, v1, :cond_3

    .line 44
    .line 45
    iput-boolean v7, p0, Lׅ/zv0;->U:Z

    .line 46
    .line 47
    invoke-virtual {v5, v1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 48
    .line 49
    .line 50
    iput-boolean v8, p0, Lׅ/zv0;->U:Z

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    if-eqz v4, :cond_2

    .line 54
    .line 55
    iput-boolean v7, p0, Lׅ/zv0;->U:Z

    .line 56
    .line 57
    invoke-virtual {v4, v2}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 58
    .line 59
    .line 60
    iget-boolean v2, p0, Lׅ/zv0;->a0:Z

    .line 61
    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    iput-boolean v8, p0, Lׅ/zv0;->a0:Z

    .line 65
    .line 66
    invoke-virtual {v4, v8, v8, v1, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 67
    .line 68
    .line 69
    :cond_1
    iput-boolean v8, p0, Lׅ/zv0;->U:Z

    .line 70
    .line 71
    invoke-virtual {v4, p1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    if-eqz v5, :cond_3

    .line 75
    .line 76
    iput-boolean v7, p0, Lׅ/zv0;->U:Z

    .line 77
    .line 78
    invoke-virtual {v5, v3}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 79
    .line 80
    .line 81
    iput-boolean v8, p0, Lׅ/zv0;->U:Z

    .line 82
    .line 83
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lׅ/zv0;->a0:Z

    .line 3
    .line 4
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final requestLayout()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/zv0;->W:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0}, Lcom/maxmpz/widget/base/FastLayout;->requestLayout()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final s0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/zv0;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-virtual {p0, v0}, Lׅ/zv0;->u1(Z)V

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final setBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/zv0;->S:Landroid/graphics/drawable/Drawable;

    .line 5
    .line 6
    return-void
.end method

.method public final u1(Z)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/zv0;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/zv0;->u:Landroid/view/ViewGroup;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const v2, 0x7f0d0050

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iput-boolean v1, p0, Lׅ/zv0;->v:Z

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p0, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p1, v1, v0}, Lcom/maxmpz/widget/player/NavbarExtension;->d(ZZ)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-object p1, p0, Lׅ/zv0;->I:Lׅ/zb;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Lׅ/zb;->х(Lׅ/xb;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    const p1, 0x7f0d0013

    .line 42
    .line 43
    .line 44
    const/4 v0, 0x0

    .line 45
    iget-object v2, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 46
    .line 47
    const v3, 0x7f0d0059

    .line 48
    .line 49
    .line 50
    invoke-interface {v2, v3, p1, v1, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    return-void
.end method

.method public final v1(IIZZZLandroid/net/Uri;)V
    .locals 9

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_14

    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    goto/16 :goto_8

    .line 7
    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lׅ/zv0;->u1(Z)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, Lׅ/zv0;->F:I

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-ne v1, p1, :cond_1

    .line 16
    .line 17
    iget v1, p0, Lׅ/zv0;->G:I

    .line 18
    .line 19
    if-eq v1, p2, :cond_8

    .line 20
    .line 21
    :cond_1
    iput p1, p0, Lׅ/zv0;->F:I

    .line 22
    .line 23
    iput p2, p0, Lׅ/zv0;->G:I

    .line 24
    .line 25
    iget-object v1, p0, Lׅ/zv0;->u:Landroid/view/ViewGroup;

    .line 26
    .line 27
    if-eqz v1, :cond_8

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    :goto_0
    if-ge v4, v3, :cond_8

    .line 35
    .line 36
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    instance-of v6, v5, Lcom/maxmpz/widget/base/BusActionButton;

    .line 41
    .line 42
    const v7, 0x7f0d0050

    .line 43
    .line 44
    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    move-object v6, v5

    .line 48
    check-cast v6, Lcom/maxmpz/widget/base/BusActionButton;

    .line 49
    .line 50
    iget-object v6, v6, Lcom/maxmpz/widget/base/BusActionButton;->z0:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 51
    .line 52
    iget v8, v6, Lcom/maxmpz/widget/base/BusActionBehavior;->x:I

    .line 53
    .line 54
    if-ne v8, p1, :cond_3

    .line 55
    .line 56
    if-ltz p2, :cond_2

    .line 57
    .line 58
    iget v6, v6, Lcom/maxmpz/widget/base/BusActionBehavior;->H:I

    .line 59
    .line 60
    if-ne v6, p2, :cond_3

    .line 61
    .line 62
    :cond_2
    invoke-virtual {v5, v0}, Landroid/view/View;->setActivated(Z)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_3
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 67
    .line 68
    .line 69
    move-result v6

    .line 70
    if-eq v6, v7, :cond_7

    .line 71
    .line 72
    invoke-virtual {v5, v2}, Landroid/view/View;->setActivated(Z)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    instance-of v6, v5, Lcom/maxmpz/widget/base/FastButton;

    .line 77
    .line 78
    if-eqz v6, :cond_7

    .line 79
    .line 80
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-ne v6, v7, :cond_5

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_5
    if-eq v6, p1, :cond_6

    .line 88
    .line 89
    invoke-virtual {v5, v2}, Landroid/view/View;->setActivated(Z)V

    .line 90
    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    invoke-virtual {v5, v0}, Landroid/view/View;->setActivated(Z)V

    .line 94
    .line 95
    .line 96
    :cond_7
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_8
    if-eqz p5, :cond_12

    .line 100
    .line 101
    iget-boolean p5, p0, Lׅ/zv0;->c0:Z

    .line 102
    .line 103
    const v1, 0x7f0d004e

    .line 104
    .line 105
    .line 106
    if-ne p1, v1, :cond_9

    .line 107
    .line 108
    move v1, p5

    .line 109
    const/4 v3, 0x0

    .line 110
    goto :goto_4

    .line 111
    :cond_9
    sget-object v1, Lׅ/q20;->l0:Lׅ/mt1;

    .line 112
    .line 113
    iget-boolean v1, v1, Lׅ/hh;->А:Z

    .line 114
    .line 115
    if-nez v1, :cond_b

    .line 116
    .line 117
    const v1, 0x7f0d053c

    .line 118
    .line 119
    .line 120
    if-ne p1, v1, :cond_a

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_a
    const/4 v1, 0x0

    .line 124
    goto :goto_3

    .line 125
    :cond_b
    :goto_2
    const/4 v1, 0x1

    .line 126
    :goto_3
    const/4 v3, 0x1

    .line 127
    :goto_4
    iget-boolean v4, p0, Lׅ/zv0;->w:Z

    .line 128
    .line 129
    if-ne v3, v4, :cond_c

    .line 130
    .line 131
    if-eq v1, p5, :cond_12

    .line 132
    .line 133
    :cond_c
    iput-boolean v3, p0, Lׅ/zv0;->w:Z

    .line 134
    .line 135
    iput-boolean v1, p0, Lׅ/zv0;->c0:Z

    .line 136
    .line 137
    iget-object p5, p0, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 138
    .line 139
    if-eqz p5, :cond_d

    .line 140
    .line 141
    iget-boolean v4, p0, Lׅ/zv0;->v:Z

    .line 142
    .line 143
    invoke-virtual {p5, v4, v3, v1, p4}, Lcom/maxmpz/widget/player/NavbarExtension;->u1(ZZZZ)V

    .line 144
    .line 145
    .line 146
    :cond_d
    move-object p5, p0

    .line 147
    check-cast p5, Lcom/maxmpz/audioplayer/widget/Navbar;

    .line 148
    .line 149
    if-eqz v3, :cond_11

    .line 150
    .line 151
    iget-object v1, p5, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 152
    .line 153
    if-nez v1, :cond_10

    .line 154
    .line 155
    const v1, 0x7f0d014d

    .line 156
    .line 157
    .line 158
    invoke-virtual {p5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    check-cast v1, Lcom/maxmpz/widget/list/PowerList;

    .line 163
    .line 164
    iput-object v1, p5, Lcom/maxmpz/audioplayer/widget/Navbar;->e0:Lcom/maxmpz/widget/list/PowerList;

    .line 165
    .line 166
    if-eqz v1, :cond_10

    .line 167
    .line 168
    invoke-virtual {p5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 169
    .line 170
    .line 171
    move-result-object v4

    .line 172
    iget-object v5, p5, Lcom/maxmpz/audioplayer/widget/Navbar;->g0:Lׅ/u62;

    .line 173
    .line 174
    if-nez v5, :cond_f

    .line 175
    .line 176
    const v6, 0x7f0d0208

    .line 177
    .line 178
    .line 179
    invoke-static {v4, v6}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainTh(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 180
    .line 181
    .line 182
    move-result-object v4

    .line 183
    if-eqz v4, :cond_e

    .line 184
    .line 185
    const v5, 0x7f0d016b

    .line 186
    .line 187
    .line 188
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v4

    .line 192
    move-object v5, v4

    .line 193
    check-cast v5, Lׅ/u62;

    .line 194
    .line 195
    iput-object v5, p5, Lcom/maxmpz/audioplayer/widget/Navbar;->g0:Lׅ/u62;

    .line 196
    .line 197
    :cond_e
    if-nez v5, :cond_f

    .line 198
    .line 199
    new-instance v4, Lׅ/u62;

    .line 200
    .line 201
    invoke-direct {v4}, Lׅ/u62;-><init>()V

    .line 202
    .line 203
    .line 204
    iput-object v4, p5, Lcom/maxmpz/audioplayer/widget/Navbar;->g0:Lׅ/u62;

    .line 205
    .line 206
    :cond_f
    iput-object p5, v1, Lcom/maxmpz/widget/list/PowerList;->C:Lcom/maxmpz/audioplayer/widget/Navbar;

    .line 207
    .line 208
    iput-object p5, v1, Lcom/maxmpz/widget/list/PowerList;->P:Lׅ/ug0;

    .line 209
    .line 210
    iput-object p5, v1, Lcom/maxmpz/widget/list/PowerList;->o:Lcom/maxmpz/widget/base/FastLayout;

    .line 211
    .line 212
    :cond_10
    invoke-virtual {p5, v0}, Landroid/view/View;->setClipToOutline(Z)V

    .line 213
    .line 214
    .line 215
    goto :goto_5

    .line 216
    :cond_11
    invoke-virtual {p5, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 217
    .line 218
    .line 219
    :goto_5
    if-eqz v3, :cond_12

    .line 220
    .line 221
    invoke-virtual {p5, v2}, Lcom/maxmpz/audioplayer/widget/Navbar;->A1(Z)V

    .line 222
    .line 223
    .line 224
    :cond_12
    if-eqz p3, :cond_14

    .line 225
    .line 226
    if-eqz p4, :cond_13

    .line 227
    .line 228
    const/high16 v2, 0x10000000

    .line 229
    .line 230
    const/high16 p5, 0x10000000

    .line 231
    .line 232
    :goto_6
    move p3, p1

    .line 233
    goto :goto_7

    .line 234
    :cond_13
    const/4 p5, 0x0

    .line 235
    goto :goto_6

    .line 236
    :goto_7
    iget-object p1, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 237
    .line 238
    move p4, p2

    .line 239
    move-object p2, p0

    .line 240
    invoke-interface/range {p1 .. p6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    :cond_14
    :goto_8
    return-void
.end method

.method public final w1()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lׅ/zv0;->v:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0, v1}, Lׅ/zv0;->u1(Z)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    if-nez v0, :cond_5

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/zv0;->u:Landroid/view/ViewGroup;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    const v2, 0x7f0d0050

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/view/View;->setActivated(Z)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iput-boolean v1, p0, Lׅ/zv0;->v:Z

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/zv0;->D:Lcom/maxmpz/widget/player/NavbarExtension;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-boolean v2, p0, Lׅ/zv0;->w:Z

    .line 35
    .line 36
    iget-boolean v3, p0, Lׅ/zv0;->c0:Z

    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/maxmpz/widget/player/NavbarExtension;->u1(ZZZZ)V

    .line 40
    .line 41
    .line 42
    :cond_2
    iget-object v0, p0, Lׅ/zv0;->I:Lׅ/zb;

    .line 43
    .line 44
    if-nez v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    sget-boolean v1, Lׅ/zb;->Р:Z

    .line 51
    .line 52
    invoke-static {v0}, Lׅ/mr;->b(Landroid/content/Context;)Lׅ/zb;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lׅ/zv0;->I:Lׅ/zb;

    .line 57
    .line 58
    :cond_3
    if-eqz v0, :cond_4

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Lׅ/zb;->B(Lׅ/xb;)V

    .line 61
    .line 62
    .line 63
    :cond_4
    const/4 v5, 0x0

    .line 64
    const/4 v6, 0x0

    .line 65
    iget-object v1, p0, Lׅ/zv0;->z:Lcom/maxmpz/widget/MsgBus;

    .line 66
    .line 67
    const v3, 0x7f0d0058

    .line 68
    .line 69
    .line 70
    const v4, 0x7f0d0013

    .line 71
    .line 72
    .line 73
    move-object v2, p0

    .line 74
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_5
    return-void
.end method

.method public final z(IZ)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->E:Lׅ/w10;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, Lׅ/w10;->z(IZ)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final х()Lׅ/qo;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/zv0;->t:Lׅ/qo;

    .line 2
    .line 3
    return-object v0
.end method

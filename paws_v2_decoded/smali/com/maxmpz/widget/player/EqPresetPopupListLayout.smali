.class public Lcom/maxmpz/widget/player/EqPresetPopupListLayout;
.super Lׅ/fq;
.source "_"

# interfaces
.implements Lׅ/c2;


# static fields
.field public static final X0:[I

.field public static final Y0:[Ljava/lang/String;


# instance fields
.field public I0:Lcom/maxmpz/widget/StateBus;

.field public final J0:I

.field public final K0:I

.field public final L0:I

.field public final M0:I

.field public final N0:Z

.field public final O0:Z

.field public final P0:I

.field public final Q0:Ljava/lang/String;

.field public final R0:Z

.field public S0:Z

.field public final T0:Ljava/lang/String;

.field public final U0:Ljava/lang/String;

.field public V0:Z

.field public W0:Lׅ/yz;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    const v0, 0x7f08024f

    .line 2
    .line 3
    .line 4
    const v1, 0x7f08024e

    .line 5
    .line 6
    .line 7
    filled-new-array {v0, v1}, [I

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->X0:[I

    .line 12
    .line 13
    const-string v15, "meta_bound_devices"

    .line 14
    .line 15
    const-string v16, "meta_bound_device_name"

    .line 16
    .line 17
    const-string v1, "eq_presets._id"

    .line 18
    .line 19
    const-string v2, "preset"

    .line 20
    .line 21
    const-string v3, "eq_presets._data"

    .line 22
    .line 23
    const-string v4, "eq_presets.name"

    .line 24
    .line 25
    const-string v5, "bind_to_speaker"

    .line 26
    .line 27
    const-string v6, "bind_to_wired"

    .line 28
    .line 29
    const-string v7, "bind_to_bt"

    .line 30
    .line 31
    const-string v8, "bind_to_usb"

    .line 32
    .line 33
    const-string v9, "bind_to_other"

    .line 34
    .line 35
    const-string v10, "bind_to_cc"

    .line 36
    .line 37
    const-string v11, "0"

    .line 38
    .line 39
    const-string v12, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 40
    .line 41
    const-string v13, "parametric"

    .line 42
    .line 43
    const-string v14, "eq_presets.meta"

    .line 44
    .line 45
    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Y0:[Ljava/lang/String;

    .line 50
    .line 51
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 7

    .line 2
    const/16 v5, 0x8

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-direct/range {v0 .. v6}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 2

    .line 3
    invoke-direct {p0, p1, p2, p3, p4}, Lׅ/fq;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    .line 4
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    iput-object v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->I0:Lcom/maxmpz/widget/StateBus;

    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->P0:I

    .line 6
    sget-object v1, Lׅ/m91;->l:[I

    invoke-virtual {p1, p2, v1, p3, p4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0x14

    const/4 p3, 0x0

    .line 7
    invoke-virtual {p1, p3, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->J0:I

    const/4 p2, 0x2

    .line 8
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->K0:I

    const/4 p2, 0x3

    .line 9
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->L0:I

    const/4 p2, 0x1

    .line 10
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p4

    iput p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->M0:I

    const/4 p4, 0x4

    .line 11
    invoke-virtual {p1, p4, p3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p4

    iput-boolean p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->N0:Z

    .line 12
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p4, :cond_1

    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/maxmpz/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 14
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 15
    const-string p4, "search"

    invoke-virtual {p1, p4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 16
    const-string p4, "assign_mode"

    invoke-virtual {p1, p4, p3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p4

    iput-boolean p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 17
    const-string p4, "checked"

    invoke-virtual {p1, p4, p3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p4

    iput-boolean p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 18
    const-string p4, "filters"

    invoke-virtual {p1, p4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    iput-object p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->U0:Ljava/lang/String;

    .line 19
    iget-boolean p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    if-nez p4, :cond_0

    iget-object p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 20
    sget-object v1, Lׅ/n20;->Р:Lׅ/yx1;

    .line 21
    invoke-virtual {v1, p4}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 22
    :cond_0
    const-string p4, "selectAndAssignMode"

    invoke-virtual {p1, p4, p3}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p4

    if-eqz p4, :cond_1

    .line 23
    const-string p4, "selectAndAssignDeviceId"

    invoke-virtual {p1, p4, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p4

    .line 24
    invoke-static {p4}, Lׅ/cz0;->y(I)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 25
    iput-boolean p2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 26
    iput p4, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->P0:I

    .line 27
    const-string p4, "selectAndAssignProfileName"

    invoke-virtual {p1, p4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Q0:Ljava/lang/String;

    .line 28
    iput-boolean p2, p0, Lׅ/be;->x0:Z

    .line 29
    :cond_1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    if-nez p1, :cond_2

    const p1, 0x7f040090

    .line 30
    iput p1, p0, Lׅ/be;->n0:I

    .line 31
    const-string p1, "eq_preset_song_bind_data"

    .line 32
    iput-object p1, p0, Lׅ/fq;->E0:Ljava/lang/String;

    const p1, 0x7f0d00ff

    .line 33
    iput p1, p0, Lׅ/fq;->F0:I

    .line 34
    iput p2, p0, Lׅ/fq;->D0:I

    .line 35
    iput-boolean p3, p0, Lׅ/be;->x0:Z

    return-void

    .line 36
    :cond_2
    iput-boolean p2, p0, Lׅ/be;->x0:Z

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    const/4 p4, 0x0

    .line 37
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method


# virtual methods
.method public final A1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/rd;->N1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->a2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final G1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->I0:Lcom/maxmpz/widget/StateBus;

    .line 6
    .line 7
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 8
    .line 9
    if-ne p2, v0, :cond_0

    .line 10
    .line 11
    const p2, 0x7f0d0033

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->I0:Lcom/maxmpz/widget/StateBus;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1, p0}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lׅ/rd;->S1()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final K1()Lׅ/aj0;
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v4, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    iget-object v5, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 12
    .line 13
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lׅ/c00;

    .line 17
    .line 18
    iget v3, p0, Lׅ/be;->k0:I

    .line 19
    .line 20
    iget v6, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->J0:I

    .line 21
    .line 22
    move-object v2, p0

    .line 23
    invoke-direct/range {v1 .. v6}, Lׅ/c00;-><init>(Lcom/maxmpz/widget/player/EqPresetPopupListLayout;IFLׅ/c4;I)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public final L1(Landroid/content/Context;Lׅ/u62;Lׅ/ae;)Lׅ/c4;
    .locals 1

    .line 1
    new-instance v0, Lׅ/b00;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lׅ/b00;-><init>(Lcom/maxmpz/widget/player/EqPresetPopupListLayout;Landroid/content/Context;Lׅ/u62;Lcom/maxmpz/widget/list/PowerList;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final O(Lׅ/s51;Landroid/view/View;)Z
    .locals 7

    .line 1
    iget-boolean p1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    instance-of p1, p2, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    check-cast p2, Lcom/maxmpz/widget/base/FastCheckBox;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const v1, 0x7f0d060d

    .line 17
    .line 18
    .line 19
    if-ne p1, v1, :cond_2

    .line 20
    .line 21
    iget-boolean p1, p2, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 22
    .line 23
    iput-boolean p1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 24
    .line 25
    iget-object v6, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->W0:Lׅ/yz;

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    iget-wide v1, v6, Lׅ/rv0;->В:J

    .line 30
    .line 31
    const-wide/16 v3, 0x0

    .line 32
    .line 33
    cmp-long p2, v1, v3

    .line 34
    .line 35
    if-eqz p2, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const v1, 0x7f0d0036

    .line 42
    .line 43
    .line 44
    invoke-static {p2, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    const/4 v5, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p1, -0x1

    .line 53
    const/4 v5, -0x1

    .line 54
    :goto_0
    const v3, 0x7f0d00ff

    .line 55
    .line 56
    .line 57
    const/4 v4, 0x0

    .line 58
    move-object v2, p0

    .line 59
    invoke-interface/range {v1 .. v6}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return v0

    .line 63
    :cond_1
    move-object v2, p0

    .line 64
    goto :goto_1

    .line 65
    :cond_2
    move-object v2, p0

    .line 66
    const v1, 0x7f0d0568

    .line 67
    .line 68
    .line 69
    if-ne p1, v1, :cond_3

    .line 70
    .line 71
    iget-boolean p1, p2, Lcom/maxmpz/widget/base/FastCheckBox;->w0:Z

    .line 72
    .line 73
    iput-boolean p1, v2, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->V0:Z

    .line 74
    .line 75
    return v0

    .line 76
    :cond_3
    const/4 p1, 0x0

    .line 77
    return p1

    .line 78
    :goto_1
    return v0
.end method

.method public final O1()V
    .locals 0

    .line 1
    invoke-super {p0}, Lׅ/fq;->O1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->a2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final P1(I)Lׅ/ae;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/d00;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v0, v2}, Lׅ/d00;-><init>(Lׅ/rd;ILandroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    return-object v1
.end method

.method public final T1()Landroid/net/Uri;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/app/Application;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    const-string v1, "RestLibrary"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/bf1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    return-object v0

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/AssertionError;

    .line 33
    .line 34
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 35
    .line 36
    .line 37
    throw v0
.end method

.method public final V1(Lׅ/ae1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/be1;

    .line 2
    .line 3
    return p1
.end method

.method public final X1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/fq;->Y1()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    if-eqz v0, :cond_3

    .line 10
    .line 11
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 12
    .line 13
    iget v1, v0, Lׅ/wn1;->B:I

    .line 14
    .line 15
    if-lez v1, :cond_3

    .line 16
    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/wn1;->X:[I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    :goto_0
    if-eqz v0, :cond_2

    .line 24
    .line 25
    array-length v1, v0

    .line 26
    if-lez v1, :cond_2

    .line 27
    .line 28
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 29
    .line 30
    const-string v2, "null cannot be cast to non-null type com.maxmpz.widget.player.EqPresetPopupListLayout.EqPresetPopupListProvider"

    .line 31
    .line 32
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v1, Lׅ/b00;

    .line 36
    .line 37
    array-length v2, v0

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    const/4 v3, 0x2

    .line 41
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-ltz v2, :cond_2

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    :goto_1
    aget v5, v0, v4

    .line 50
    .line 51
    if-eqz v5, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1, v4}, Lׅ/b00;->i(I)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_1

    .line 58
    .line 59
    aput v3, v0, v4

    .line 60
    .line 61
    :cond_1
    if-eq v4, v2, :cond_2

    .line 62
    .line 63
    add-int/lit8 v4, v4, 0x1

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-super {p0}, Lׅ/fq;->X1()V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method public final Z1(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lׅ/n20;->Р:Lׅ/yx1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const-string p1, ""

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->b2(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->v1()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final a2()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-boolean v1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->V0:Z

    .line 10
    .line 11
    iget-object v2, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v2, :cond_2

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x4

    .line 27
    if-ge v3, v4, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    const-string v3, "__DbAPI"

    .line 35
    .line 36
    invoke-virtual {v0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const-string v3, "null cannot be cast to non-null type com.maxmpz.audioplayer.data.DbAPI"

    .line 41
    .line 42
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v0, Lׅ/hr;

    .line 46
    .line 47
    invoke-interface {v0}, Lׅ/hr;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v3, Lׅ/a12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 52
    .line 53
    new-instance v4, Lׅ/rn;

    .line 54
    .line 55
    invoke-direct {v4, v0, v2, v1}, Lׅ/rn;-><init>(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->I0:Lcom/maxmpz/widget/StateBus;

    .line 62
    .line 63
    sget-object v1, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 64
    .line 65
    if-eq v0, v1, :cond_3

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/maxmpz/widget/StateBus;->getStateMsgBus()Lcom/maxmpz/widget/MsgBus;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0, p0}, Lcom/maxmpz/widget/MsgBus;->unsubscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    iput-object v1, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->I0:Lcom/maxmpz/widget/StateBus;

    .line 75
    .line 76
    :cond_3
    sget-object v0, Lׅ/n20;->INSTANCE:Lׅ/n20;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final b2(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {p1}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    sget-object v0, Lׅ/n20;->Р:Lׅ/yx1;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/zx1;->у(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, v0, Lׅ/zx1;->А:Ljava/lang/String;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 28
    .line 29
    instance-of v0, p1, Lׅ/cd;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p1, Lׅ/cd;

    .line 34
    .line 35
    invoke-virtual {p1}, Lׅ/cd;->С()V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v6, p2

    .line 4
    .line 5
    move-object/from16 v7, p5

    .line 6
    .line 7
    const v0, 0x7f0d006f

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x4

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v6, v0, :cond_0

    .line 14
    .line 15
    iget-object v0, v1, Lׅ/be;->i0:Lׅ/ae;

    .line 16
    .line 17
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T1()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object v6

    .line 21
    iget-object v5, v1, Lׅ/be;->j0:Lׅ/c4;

    .line 22
    .line 23
    check-cast v5, Lׅ/b00;

    .line 24
    .line 25
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v11

    .line 29
    invoke-virtual {v1}, Lׅ/fq;->Y1()Z

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    if-eqz v7, :cond_3

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 38
    .line 39
    iget v7, v0, Lׅ/wn1;->B:I

    .line 40
    .line 41
    if-ne v7, v4, :cond_3

    .line 42
    .line 43
    if-eqz v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Lׅ/wn1;->X()[J

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {v0}, Lׅ/wn1;->x()[I

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    iget-object v9, v5, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 54
    .line 55
    if-eqz v7, :cond_3

    .line 56
    .line 57
    array-length v10, v7

    .line 58
    if-lt v10, v4, :cond_3

    .line 59
    .line 60
    aget-wide v12, v7, v3

    .line 61
    .line 62
    const-wide/16 v14, 0x0

    .line 63
    .line 64
    cmp-long v10, v12, v14

    .line 65
    .line 66
    if-eqz v10, :cond_3

    .line 67
    .line 68
    if-eqz v8, :cond_3

    .line 69
    .line 70
    array-length v10, v8

    .line 71
    if-lt v10, v4, :cond_3

    .line 72
    .line 73
    if-eqz v9, :cond_3

    .line 74
    .line 75
    aget v3, v8, v3

    .line 76
    .line 77
    invoke-interface {v9, v3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-interface {v9}, Landroid/database/Cursor;->getColumnCount()I

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    const/16 v8, 0x10

    .line 88
    .line 89
    if-lt v3, v8, :cond_3

    .line 90
    .line 91
    invoke-virtual {v5, v9}, Lׅ/b00;->h(Landroid/database/Cursor;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    new-instance v8, Landroid/content/ContentValues;

    .line 96
    .line 97
    invoke-direct {v8}, Landroid/content/ContentValues;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    const-string v5, "bind_to_speaker"

    .line 109
    .line 110
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 111
    .line 112
    .line 113
    const/4 v2, 0x5

    .line 114
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    const-string v5, "bind_to_wired"

    .line 123
    .line 124
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 125
    .line 126
    .line 127
    const/4 v2, 0x6

    .line 128
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    const-string v5, "bind_to_bt"

    .line 137
    .line 138
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 139
    .line 140
    .line 141
    const/4 v2, 0x7

    .line 142
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    const-string v5, "bind_to_usb"

    .line 151
    .line 152
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 153
    .line 154
    .line 155
    const/16 v2, 0x8

    .line 156
    .line 157
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 162
    .line 163
    .line 164
    move-result-object v2

    .line 165
    const-string v5, "bind_to_other"

    .line 166
    .line 167
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 168
    .line 169
    .line 170
    const/16 v2, 0xa

    .line 171
    .line 172
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 173
    .line 174
    .line 175
    move-result-wide v9

    .line 176
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 177
    .line 178
    .line 179
    move-result-object v2

    .line 180
    const-string v5, "__bound_track_id"

    .line 181
    .line 182
    invoke-virtual {v8, v5, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 183
    .line 184
    .line 185
    const-string v2, "__bind_to_track"

    .line 186
    .line 187
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    invoke-virtual {v8, v2, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 192
    .line 193
    .line 194
    new-instance v9, Landroid/os/Bundle;

    .line 195
    .line 196
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 197
    .line 198
    .line 199
    const-string v2, "dialog_edit_label"

    .line 200
    .line 201
    invoke-virtual {v9, v2, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    const v2, 0x7f0800e0

    .line 205
    .line 206
    .line 207
    invoke-virtual {v11, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    const-string v3, "dialog_title"

    .line 212
    .line 213
    invoke-virtual {v9, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    new-instance v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 217
    .line 218
    const/16 v10, 0x10

    .line 219
    .line 220
    invoke-direct/range {v5 .. v10}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 221
    .line 222
    .line 223
    const/4 v12, 0x0

    .line 224
    const/4 v13, 0x0

    .line 225
    const-string v8, "dialogs.EqPresetAssignActivity"

    .line 226
    .line 227
    const/4 v9, 0x0

    .line 228
    const/4 v10, 0x0

    .line 229
    move-object v7, v11

    .line 230
    move-object v11, v5

    .line 231
    invoke-static/range {v7 .. v13}, Lcom/maxmpz/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0, v4}, Lׅ/wn1;->х(Z)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_0
    const v0, 0x7f0d0466

    .line 239
    .line 240
    .line 241
    if-ne v6, v0, :cond_1

    .line 242
    .line 243
    iget-object v0, v1, Lׅ/be;->i0:Lׅ/ae;

    .line 244
    .line 245
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T1()Landroid/net/Uri;

    .line 246
    .line 247
    .line 248
    move-result-object v6

    .line 249
    iget-object v2, v1, Lׅ/be;->j0:Lׅ/c4;

    .line 250
    .line 251
    check-cast v2, Lׅ/b00;

    .line 252
    .line 253
    invoke-virtual {v1}, Lׅ/fq;->Y1()Z

    .line 254
    .line 255
    .line 256
    move-result v5

    .line 257
    if-eqz v5, :cond_3

    .line 258
    .line 259
    if-eqz v0, :cond_3

    .line 260
    .line 261
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 262
    .line 263
    iget v5, v0, Lׅ/wn1;->B:I

    .line 264
    .line 265
    if-lez v5, :cond_3

    .line 266
    .line 267
    if-eqz v2, :cond_3

    .line 268
    .line 269
    invoke-virtual {v0}, Lׅ/wn1;->X()[J

    .line 270
    .line 271
    .line 272
    move-result-object v7

    .line 273
    invoke-virtual {v0, v4}, Lׅ/wn1;->х(Z)V

    .line 274
    .line 275
    .line 276
    new-instance v5, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 277
    .line 278
    const/4 v9, 0x0

    .line 279
    const/16 v10, 0x10

    .line 280
    .line 281
    const/4 v8, 0x0

    .line 282
    invoke-direct/range {v5 .. v10}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 286
    .line 287
    .line 288
    move-result-object v0

    .line 289
    const v2, 0x7f0d0037

    .line 290
    .line 291
    .line 292
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    const v2, 0x7f0d0467

    .line 297
    .line 298
    .line 299
    invoke-interface {v0, v2, v3, v3, v5}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    return-void

    .line 303
    :cond_1
    const v0, 0x7f0d0462

    .line 304
    .line 305
    .line 306
    const v5, 0x7f0d015b

    .line 307
    .line 308
    .line 309
    if-ne v6, v0, :cond_4

    .line 310
    .line 311
    iget-object v0, v1, Lׅ/be;->i0:Lׅ/ae;

    .line 312
    .line 313
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T1()Landroid/net/Uri;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    iget-object v3, v1, Lׅ/be;->j0:Lׅ/c4;

    .line 318
    .line 319
    check-cast v3, Lׅ/b00;

    .line 320
    .line 321
    invoke-virtual {v1}, Lׅ/fq;->Y1()Z

    .line 322
    .line 323
    .line 324
    move-result v6

    .line 325
    if-eqz v6, :cond_3

    .line 326
    .line 327
    if-eqz v0, :cond_3

    .line 328
    .line 329
    iget-object v0, v0, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 330
    .line 331
    iget v6, v0, Lׅ/wn1;->B:I

    .line 332
    .line 333
    if-lez v6, :cond_3

    .line 334
    .line 335
    if-eqz v3, :cond_3

    .line 336
    .line 337
    invoke-virtual {v0}, Lׅ/wn1;->X()[J

    .line 338
    .line 339
    .line 340
    move-result-object v8

    .line 341
    invoke-virtual {v0, v4}, Lׅ/wn1;->х(Z)V

    .line 342
    .line 343
    .line 344
    if-eqz v8, :cond_3

    .line 345
    .line 346
    array-length v0, v8

    .line 347
    if-lez v0, :cond_3

    .line 348
    .line 349
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    new-instance v6, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 354
    .line 355
    new-instance v10, Landroid/os/Bundle;

    .line 356
    .line 357
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 358
    .line 359
    .line 360
    const/16 v11, 0x10

    .line 361
    .line 362
    const/4 v9, 0x0

    .line 363
    invoke-direct/range {v6 .. v11}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 364
    .line 365
    .line 366
    invoke-static {v0, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 367
    .line 368
    .line 369
    move-result-object v3

    .line 370
    new-instance v4, Lׅ/k21;

    .line 371
    .line 372
    const/4 v5, 0x2

    .line 373
    invoke-direct {v4, v6, v5, v0}, Lׅ/k21;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 374
    .line 375
    .line 376
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 377
    .line 378
    .line 379
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 380
    .line 381
    .line 382
    move-result-object v3

    .line 383
    const-string v4, "__DataAPI"

    .line 384
    .line 385
    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    if-nez v3, :cond_2

    .line 390
    .line 391
    goto :goto_0

    .line 392
    :cond_2
    check-cast v3, Lׅ/yq;

    .line 393
    .line 394
    new-instance v4, Lׅ/nc;

    .line 395
    .line 396
    invoke-direct {v4, v3, v2, v0}, Lׅ/nc;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    iget-object v0, v3, Lׅ/yq;->А:Lׅ/e10;

    .line 400
    .line 401
    invoke-virtual {v0}, Lׅ/e10;->B()Lׅ/hd;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    iput-object v0, v4, Lׅ/ez0;->X:Lׅ/a10;

    .line 406
    .line 407
    new-instance v0, Lׅ/t71;

    .line 408
    .line 409
    invoke-direct {v0, v8}, Lׅ/t71;-><init>([J)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v4, v0}, Lׅ/ez0;->х(Ljava/lang/Object;)Lׅ/ez0;

    .line 413
    .line 414
    .line 415
    :cond_3
    :goto_0
    return-void

    .line 416
    :cond_4
    const v0, 0x7f0d0464

    .line 417
    .line 418
    .line 419
    if-ne v6, v0, :cond_6

    .line 420
    .line 421
    invoke-virtual {v1}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->T1()Landroid/net/Uri;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    iget-object v2, v1, Lׅ/be;->i0:Lׅ/ae;

    .line 426
    .line 427
    if-eqz v2, :cond_5

    .line 428
    .line 429
    iget-object v2, v2, Lcom/maxmpz/widget/list/PowerList;->H:Lׅ/wn1;

    .line 430
    .line 431
    if-eqz v2, :cond_5

    .line 432
    .line 433
    invoke-virtual {v2, v4}, Lׅ/wn1;->х(Z)V

    .line 434
    .line 435
    .line 436
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    invoke-static {v2, v5}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 441
    .line 442
    .line 443
    move-result-object v4

    .line 444
    new-instance v5, Lׅ/k21;

    .line 445
    .line 446
    const/4 v6, 0x3

    .line 447
    invoke-direct {v5, v0, v6, v2}, Lׅ/k21;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    invoke-interface {v4, v5}, Lcom/maxmpz/widget/MsgBus;->subscribe(Lcom/maxmpz/widget/MsgBusSubscriber;)Lcom/maxmpz/widget/MsgBus;

    .line 451
    .line 452
    .line 453
    const v0, 0x7f0d015c

    .line 454
    .line 455
    .line 456
    invoke-static {v2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    new-instance v2, Lׅ/dz0;

    .line 461
    .line 462
    const-string v4, "*/*"

    .line 463
    .line 464
    invoke-direct {v2, v4}, Lׅ/dz0;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    const v4, 0x7f0d03e9

    .line 468
    .line 469
    .line 470
    invoke-interface {v0, v4, v3, v3, v2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    return-void

    .line 474
    :cond_6
    const v0, 0x7f0d00f3

    .line 475
    .line 476
    .line 477
    if-ne v6, v0, :cond_7

    .line 478
    .line 479
    iget v0, v1, Lcom/maxmpz/widget/base/В;->I:I

    .line 480
    .line 481
    if-ne v0, v4, :cond_e

    .line 482
    .line 483
    iget-boolean v0, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 484
    .line 485
    if-nez v0, :cond_e

    .line 486
    .line 487
    iget-object v0, v1, Lׅ/be;->j0:Lׅ/c4;

    .line 488
    .line 489
    iget-object v2, v1, Lׅ/be;->i0:Lׅ/ae;

    .line 490
    .line 491
    iget-object v3, v1, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 492
    .line 493
    const v4, 0x7f0d0119

    .line 494
    .line 495
    .line 496
    invoke-interface {v3, v4}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    .line 497
    .line 498
    .line 499
    move-result-wide v3

    .line 500
    if-eqz v2, :cond_e

    .line 501
    .line 502
    if-eqz v0, :cond_e

    .line 503
    .line 504
    check-cast v0, Lׅ/cd;

    .line 505
    .line 506
    iget-wide v8, v0, Lׅ/cd;->o:J

    .line 507
    .line 508
    cmp-long v5, v8, v3

    .line 509
    .line 510
    if-eqz v5, :cond_e

    .line 511
    .line 512
    iput-wide v3, v0, Lׅ/cd;->o:J

    .line 513
    .line 514
    iget-object v0, v2, Lcom/maxmpz/widget/list/PowerList;->B:Lׅ/ej0;

    .line 515
    .line 516
    invoke-virtual {v0}, Lׅ/ej0;->К()Lׅ/aj0;

    .line 517
    .line 518
    .line 519
    move-result-object v0

    .line 520
    invoke-static {v0, v3, v4}, Lׅ/s21;->p(Lׅ/aj0;J)Lׅ/s51;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    invoke-static {v0, v2}, Lׅ/s21;->у(Lׅ/aj0;Lׅ/s51;)V

    .line 525
    .line 526
    .line 527
    goto/16 :goto_2

    .line 528
    .line 529
    :cond_7
    const v0, 0x7f0d0096

    .line 530
    .line 531
    .line 532
    if-ne v6, v0, :cond_8

    .line 533
    .line 534
    iget-object v0, v1, Lׅ/be;->j0:Lׅ/c4;

    .line 535
    .line 536
    check-cast v0, Lׅ/b00;

    .line 537
    .line 538
    if-eqz v0, :cond_e

    .line 539
    .line 540
    iget-object v0, v0, Lׅ/cd;->о:Lׅ/bf1;

    .line 541
    .line 542
    invoke-virtual {v0}, Lׅ/bf1;->getEqPresets()Lׅ/be1;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    invoke-virtual {v1, v3, v0}, Lׅ/rd;->U1(ILjava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    goto :goto_2

    .line 550
    :cond_8
    const v0, 0x7f0d051f

    .line 551
    .line 552
    .line 553
    if-ne v6, v0, :cond_9

    .line 554
    .line 555
    invoke-virtual {v1}, Lׅ/rd;->W1()V

    .line 556
    .line 557
    .line 558
    goto :goto_2

    .line 559
    :cond_9
    const v0, 0x7f0d0174

    .line 560
    .line 561
    .line 562
    if-ne v6, v0, :cond_a

    .line 563
    .line 564
    instance-of v0, v7, Ljava/lang/String;

    .line 565
    .line 566
    if-eqz v0, :cond_e

    .line 567
    .line 568
    move-object v0, v7

    .line 569
    check-cast v0, Ljava/lang/String;

    .line 570
    .line 571
    iget-boolean v2, v1, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 572
    .line 573
    if-nez v2, :cond_e

    .line 574
    .line 575
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->b2(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    goto :goto_2

    .line 579
    :cond_a
    const v0, 0x7f0d050b

    .line 580
    .line 581
    .line 582
    if-ne v6, v0, :cond_b

    .line 583
    .line 584
    invoke-virtual {v1, v3}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Z1(Z)V

    .line 585
    .line 586
    .line 587
    goto :goto_2

    .line 588
    :cond_b
    const v0, 0x7f0d0520

    .line 589
    .line 590
    .line 591
    if-ne v6, v0, :cond_c

    .line 592
    .line 593
    invoke-virtual {v1, v4}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Z1(Z)V

    .line 594
    .line 595
    .line 596
    goto :goto_2

    .line 597
    :cond_c
    const v0, 0x7f0d0521

    .line 598
    .line 599
    .line 600
    if-ne v6, v0, :cond_e

    .line 601
    .line 602
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    const v2, 0x7f0d0033

    .line 607
    .line 608
    .line 609
    invoke-static {v0, v2}, Lcom/maxmpz/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/StateBus;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    const v2, 0x7f0d00bd

    .line 614
    .line 615
    .line 616
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v5

    .line 620
    if-nez v5, :cond_d

    .line 621
    .line 622
    const-string v0, ""

    .line 623
    .line 624
    goto :goto_1

    .line 625
    :cond_d
    move-object v0, v5

    .line 626
    :goto_1
    invoke-virtual {v1, v0}, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->b2(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    iget-object v0, v1, Lׅ/be;->o0:Lcom/maxmpz/widget/MsgBus;

    .line 630
    .line 631
    if-eqz v0, :cond_e

    .line 632
    .line 633
    const/4 v3, 0x0

    .line 634
    const/4 v4, 0x0

    .line 635
    const v2, 0x7f0d0174

    .line 636
    .line 637
    .line 638
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 639
    .line 640
    .line 641
    :cond_e
    :goto_2
    invoke-super/range {p0 .. p5}, Lׅ/fq;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 642
    .line 643
    .line 644
    return-void
.end method

.method public final onItemClick(Lׅ/s51;)V
    .locals 12

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    iget-object v2, p0, Lׅ/be;->j0:Lׅ/c4;

    .line 4
    .line 5
    check-cast v2, Lׅ/b00;

    .line 6
    .line 7
    if-eqz v0, :cond_7

    .line 8
    .line 9
    if-eqz v2, :cond_7

    .line 10
    .line 11
    iget v0, v0, Lcom/maxmpz/widget/list/PowerList;->A:I

    .line 12
    .line 13
    if-nez v0, :cond_7

    .line 14
    .line 15
    iget-boolean v0, v2, Lׅ/b00;->d:Z

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget v0, p1, Lׅ/s51;->В:I

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Lׅ/b00;->j(I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    iget v0, p1, Lׅ/s51;->В:I

    .line 29
    .line 30
    iget-object v3, v2, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    invoke-interface {v3, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-interface {v3, v6}, Landroid/database/Cursor;->getLong(I)J

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    const-wide/16 v7, 0x0

    .line 46
    .line 47
    cmp-long v0, v3, v7

    .line 48
    .line 49
    if-lez v0, :cond_2

    .line 50
    .line 51
    iget-object v0, v2, Lׅ/b00;->f:Lcom/maxmpz/widget/player/EqPresetPopupListLayout;

    .line 52
    .line 53
    iget-boolean v5, v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 54
    .line 55
    if-eqz v5, :cond_1

    .line 56
    .line 57
    new-instance v5, Lׅ/yz;

    .line 58
    .line 59
    iget v7, v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->P0:I

    .line 60
    .line 61
    iget-object v0, v0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->Q0:Ljava/lang/String;

    .line 62
    .line 63
    invoke-direct {v5, v7, v0, v3, v4}, Lׅ/yz;-><init>(ILjava/lang/String;J)V

    .line 64
    .line 65
    .line 66
    :goto_0
    move-object v7, v5

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    new-instance v5, Lׅ/yz;

    .line 69
    .line 70
    const/4 v0, 0x6

    .line 71
    invoke-direct {v5, v0, v3, v4}, Lׅ/yz;-><init>(IJ)V

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_2
    const/4 v5, 0x0

    .line 76
    goto :goto_0

    .line 77
    :goto_1
    if-eqz v7, :cond_7

    .line 78
    .line 79
    iget-wide v3, v7, Lׅ/rv0;->В:J

    .line 80
    .line 81
    iput-wide v3, v2, Lׅ/cd;->o:J

    .line 82
    .line 83
    iput-object v7, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->W0:Lׅ/yz;

    .line 84
    .line 85
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 86
    .line 87
    const/4 v8, 0x1

    .line 88
    if-eqz v0, :cond_3

    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    goto :goto_4

    .line 92
    :cond_3
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 93
    .line 94
    if-eqz v0, :cond_4

    .line 95
    .line 96
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 97
    .line 98
    move v9, v0

    .line 99
    goto :goto_2

    .line 100
    :cond_4
    const/4 v9, 0x0

    .line 101
    :goto_2
    iget v0, p1, Lׅ/s51;->В:I

    .line 102
    .line 103
    invoke-virtual {v2, v0}, Lׅ/b00;->j(I)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    sget-object v10, Lׅ/q20;->a0:Lׅ/yf0;

    .line 108
    .line 109
    iget v11, v10, Lׅ/zf0;->А:I

    .line 110
    .line 111
    const/4 v2, 0x3

    .line 112
    if-ge v11, v2, :cond_6

    .line 113
    .line 114
    if-eqz v0, :cond_6

    .line 115
    .line 116
    iget-object v0, p0, Lׅ/fq;->H0:Lcom/maxmpz/widget/StateBus;

    .line 117
    .line 118
    const v2, 0x7f0d047b

    .line 119
    .line 120
    .line 121
    invoke-interface {v0, v2}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-eqz v0, :cond_5

    .line 126
    .line 127
    goto :goto_3

    .line 128
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    const v2, 0x7f0d015d

    .line 133
    .line 134
    .line 135
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    const/16 v4, 0x1388

    .line 140
    .line 141
    sget-object v5, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->X0:[I

    .line 142
    .line 143
    const v2, 0x7f0d0056

    .line 144
    .line 145
    .line 146
    const v3, 0x7f010677

    .line 147
    .line 148
    .line 149
    move-object v1, p0

    .line 150
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    add-int/2addr v11, v8

    .line 154
    invoke-virtual {v10, v11}, Lׅ/zf0;->у(I)V

    .line 155
    .line 156
    .line 157
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 158
    .line 159
    invoke-virtual {v0, v6}, Lׅ/m30;->c(Z)V

    .line 160
    .line 161
    .line 162
    :cond_6
    :goto_3
    move v4, v9

    .line 163
    :goto_4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    const v1, 0x7f0d0036

    .line 168
    .line 169
    .line 170
    invoke-static {v0, v1}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    const v2, 0x7f0d00ff

    .line 175
    .line 176
    .line 177
    const/4 v3, 0x0

    .line 178
    move-object v1, p0

    .line 179
    move-object v5, v7

    .line 180
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    :cond_7
    invoke-super/range {p0 .. p1}, Lׅ/be;->onItemClick(Lׅ/s51;)V

    .line 184
    .line 185
    .line 186
    return-void
.end method

.method public final v1()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/widget/player/EqPresetPopupListLayout;->N0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/maxmpz/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/maxmpz/widget/base/DialogBehavior;->d(ZZ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    invoke-super {p0}, Lcom/maxmpz/widget/base/В;->v1()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

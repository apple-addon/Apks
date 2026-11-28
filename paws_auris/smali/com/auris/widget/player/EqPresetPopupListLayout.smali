.class public Lcom/auris/widget/player/EqPresetPopupListLayout;
.super Lׅ/mr;
.source "_"

# interfaces
.implements Lׅ/b2;


# static fields
.field public static final X0:[Ljava/lang/String;


# instance fields
.field public I0:Lcom/auris/widget/StateBus;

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

.field public W0:Lׅ/k10;


# direct methods
.method static constructor <clinit>()V
    .locals 17

    .line 1
    const-string v15, "meta_bound_devices"

    .line 2
    .line 3
    const-string v16, "meta_bound_device_name"

    .line 4
    .line 5
    const-string v1, "eq_presets._id"

    .line 6
    .line 7
    const-string v2, "preset"

    .line 8
    .line 9
    const-string v3, "eq_presets._data"

    .line 10
    .line 11
    const-string v4, "eq_presets.name"

    .line 12
    .line 13
    const-string v5, "bind_to_speaker"

    .line 14
    .line 15
    const-string v6, "bind_to_wired"

    .line 16
    .line 17
    const-string v7, "bind_to_bt"

    .line 18
    .line 19
    const-string v8, "bind_to_usb"

    .line 20
    .line 21
    const-string v9, "bind_to_other"

    .line 22
    .line 23
    const-string v10, "bind_to_cc"

    .line 24
    .line 25
    const-string v11, "0"

    .line 26
    .line 27
    const-string v12, "COALESCE(eq_presets.data_blob,eq_presets.default_blob)"

    .line 28
    .line 29
    const-string v13, "parametric"

    .line 30
    .line 31
    const-string v14, "eq_presets.meta"

    .line 32
    .line 33
    filled-new-array/range {v1 .. v16}, [Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lcom/auris/widget/player/EqPresetPopupListLayout;->X0:[Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/auris/widget/player/EqPresetPopupListLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 3

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lׅ/mr;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    iput-object v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->I0:Lcom/auris/widget/StateBus;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->P0:I

    .line 5
    sget-object v1, Lׅ/wa1;->j:[I

    const/4 v2, 0x0

    invoke-virtual {p1, p2, v1, p3, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    const/16 p2, 0x14

    .line 6
    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p2

    iput p2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->J0:I

    const/4 p2, 0x2

    .line 7
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->K0:I

    const/4 p2, 0x3

    .line 8
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    iput p2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->L0:I

    const/4 p2, 0x1

    .line 9
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result p3

    iput p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->M0:I

    const/4 p3, 0x4

    .line 10
    invoke-virtual {p1, p3, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result p3

    iput-boolean p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->N0:Z

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p3, :cond_1

    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/auris/utils/AUtils;->Н(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 13
    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 14
    const-string p3, "search"

    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 15
    const-string p3, "assign_mode"

    invoke-virtual {p1, p3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    iput-boolean p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 16
    const-string p3, "checked"

    invoke-virtual {p1, p3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    iput-boolean p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 17
    const-string p3, "filters"

    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->U0:Ljava/lang/String;

    .line 18
    iget-boolean p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    if-nez p3, :cond_0

    iget-object p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

    .line 19
    sget-object v1, Lׅ/z30;->H:Lׅ/ey1;

    .line 20
    invoke-virtual {v1, p3}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 21
    :cond_0
    const-string p3, "selectAndAssignMode"

    invoke-virtual {p1, p3, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p3

    if-eqz p3, :cond_1

    .line 22
    const-string p3, "selectAndAssignDeviceId"

    invoke-virtual {p1, p3, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p3

    .line 23
    invoke-static {p3}, Lׅ/su0;->Н(I)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 24
    iput-boolean p2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 25
    iput p3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->P0:I

    .line 26
    const-string p3, "selectAndAssignProfileName"

    invoke-virtual {p1, p3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->Q0:Ljava/lang/String;

    .line 27
    iput-boolean p2, p0, Lׅ/be;->x0:Z

    .line 28
    :cond_1
    iget-boolean p1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->O0:Z

    if-nez p1, :cond_2

    const p1, 0x7f040090

    .line 29
    iput p1, p0, Lׅ/be;->n0:I

    .line 30
    const-string p1, "eq_preset_song_bind_data"

    .line 31
    iput-object p1, p0, Lׅ/mr;->E0:Ljava/lang/String;

    const p1, 0x7f0d00ff

    .line 32
    iput p1, p0, Lׅ/mr;->F0:I

    .line 33
    iput p2, p0, Lׅ/mr;->D0:I

    .line 34
    iput-boolean v2, p0, Lׅ/be;->x0:Z

    return-void

    .line 35
    :cond_2
    iput-boolean p2, p0, Lׅ/be;->x0:Z

    return-void
.end method


# virtual methods
.method public final F1(Landroid/view/View;Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->I0:Lcom/auris/widget/StateBus;

    .line 6
    .line 7
    sget-object v0, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 8
    .line 9
    if-ne p2, v0, :cond_0

    .line 10
    .line 11
    const p2, 0x7f0d0033

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrThrow(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->I0:Lcom/auris/widget/StateBus;

    .line 19
    .line 20
    invoke-interface {p1}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1, p0}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    :cond_0
    invoke-virtual {p0}, Lׅ/rd;->R1()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final J1()Lׅ/rj0;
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
    iget-object v5, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 12
    .line 13
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Lׅ/n10;

    .line 17
    .line 18
    iget v3, p0, Lׅ/be;->k0:I

    .line 19
    .line 20
    iget v6, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->J0:I

    .line 21
    .line 22
    move-object v2, p0

    .line 23
    invoke-direct/range {v1 .. v6}, Lׅ/n10;-><init>(Lcom/auris/widget/player/EqPresetPopupListLayout;IFLׅ/e4;I)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public final K1(Landroid/content/Context;Lׅ/e72;Lׅ/ae;)Lׅ/e4;
    .locals 1

    .line 1
    new-instance v0, Lׅ/m10;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lׅ/m10;-><init>(Lcom/auris/widget/player/EqPresetPopupListLayout;Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final N1()V
    .locals 0

    .line 1
    invoke-super {p0}, Lׅ/mr;->N1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->Z1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final O(Lׅ/x61;Landroid/view/View;)Z
    .locals 7

    .line 1
    iget-boolean p1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    instance-of p1, p2, Lcom/auris/widget/base/FastCheckBox;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    check-cast p2, Lcom/auris/widget/base/FastCheckBox;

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
    iget-boolean p1, p2, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 22
    .line 23
    iput-boolean p1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 24
    .line 25
    iget-object v6, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->W0:Lׅ/k10;

    .line 26
    .line 27
    if-eqz v6, :cond_1

    .line 28
    .line 29
    iget-wide v1, v6, Lׅ/yw0;->В:J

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
    invoke-static {p2, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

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
    invoke-interface/range {v1 .. v6}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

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
    iget-boolean p1, p2, Lcom/auris/widget/base/FastCheckBox;->w0:Z

    .line 72
    .line 73
    iput-boolean p1, v2, Lcom/auris/widget/player/EqPresetPopupListLayout;->V0:Z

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

.method public final O1(I)Lׅ/ae;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lׅ/o10;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, p1, v0, v2}, Lׅ/o10;-><init>(Lׅ/rd;ILandroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    return-object v1
.end method

.method public final S1()Landroid/net/Uri;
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
    check-cast v0, Lׅ/mg1;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lׅ/ge;->A0()Landroid/net/Uri;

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

.method public final U1(Lׅ/lf1;)Z
    .locals 0

    .line 1
    instance-of p1, p1, Lׅ/mf1;

    .line 2
    .line 3
    return p1
.end method

.method public final W1()V
    .locals 6

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    invoke-virtual {p0}, Lׅ/mr;->X1()Z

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
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 12
    .line 13
    iget v1, v0, Lׅ/jp1;->B:I

    .line 14
    .line 15
    if-lez v1, :cond_3

    .line 16
    .line 17
    if-lez v1, :cond_0

    .line 18
    .line 19
    iget-object v0, v0, Lׅ/jp1;->X:[I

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
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 29
    .line 30
    const-string v2, "null cannot be cast to non-null type com.auris.widget.player.EqPresetPopupListLayout.EqPresetPopupListProvider"

    .line 31
    .line 32
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v1, Lׅ/m10;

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
    invoke-virtual {v1, v4}, Lׅ/m10;->i(I)Z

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
    invoke-super {p0}, Lׅ/mr;->W1()V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void
.end method

.method public final Y1(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lׅ/z30;->H:Lׅ/ey1;

    .line 6
    .line 7
    iget-object v0, v0, Lׅ/fy1;->А:Ljava/lang/String;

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
    invoke-virtual {p0, p1}, Lcom/auris/widget/player/EqPresetPopupListLayout;->a2(Ljava/lang/String;)V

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
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->u1()V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public final Z1()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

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
    iget-boolean v1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->V0:Z

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->T0:Ljava/lang/String;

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
    const-string v3, "null cannot be cast to non-null type com.auris.audioplayer.data.DbAPI"

    .line 41
    .line 42
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    check-cast v0, Lׅ/qs;

    .line 46
    .line 47
    invoke-interface {v0}, Lׅ/qs;->В()Landroid/database/sqlite/SQLiteDatabase;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sget-object v3, Lׅ/d12;->B:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 52
    .line 53
    new-instance v4, Lׅ/ko;

    .line 54
    .line 55
    invoke-direct {v4, v0, v2, v1}, Lׅ/ko;-><init>(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 59
    .line 60
    .line 61
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->I0:Lcom/auris/widget/StateBus;

    .line 62
    .line 63
    sget-object v1, Lcom/auris/widget/StateBus;->А:Lׅ/xx0;

    .line 64
    .line 65
    if-eq v0, v1, :cond_3

    .line 66
    .line 67
    invoke-interface {v0}, Lcom/auris/widget/StateBus;->getStateMsgBus()Lcom/auris/widget/MsgBus;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-interface {v0, p0}, Lcom/auris/widget/MsgBus;->unsubscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 72
    .line 73
    .line 74
    iput-object v1, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->I0:Lcom/auris/widget/StateBus;

    .line 75
    .line 76
    :cond_3
    sget-object v0, Lׅ/z30;->INSTANCE:Lׅ/z30;

    .line 77
    .line 78
    const/4 v1, 0x0

    .line 79
    invoke-virtual {v0, v1}, Lׅ/y40;->С(Z)V

    .line 80
    .line 81
    .line 82
    return-void
.end method

.method public final a2(Ljava/lang/String;)V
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
    sget-object v0, Lׅ/z30;->H:Lׅ/ey1;

    .line 10
    .line 11
    iget-object v1, v0, Lׅ/fy1;->А:Ljava/lang/String;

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
    invoke-virtual {v0, p1}, Lׅ/fy1;->у(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, v0, Lׅ/fy1;->А:Ljava/lang/String;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object p1, p0, Lׅ/be;->j0:Lׅ/e4;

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

.method public final onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 14

    .line 1
    move/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p5

    .line 4
    .line 5
    const v2, 0x7f0d006f

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x1

    .line 10
    if-ne v0, v2, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->S1()Landroid/net/Uri;

    .line 15
    .line 16
    .line 17
    move-result-object v6

    .line 18
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 19
    .line 20
    check-cast v1, Lׅ/m10;

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {p0}, Lׅ/mr;->X1()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    if-eqz v5, :cond_3

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 35
    .line 36
    iget v5, v0, Lׅ/jp1;->B:I

    .line 37
    .line 38
    if-ne v5, v4, :cond_3

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Lׅ/jp1;->X()[J

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-virtual {v0}, Lׅ/jp1;->x()[I

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    iget-object v8, v1, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 51
    .line 52
    if-eqz v7, :cond_3

    .line 53
    .line 54
    array-length v9, v7

    .line 55
    if-lt v9, v4, :cond_3

    .line 56
    .line 57
    aget-wide v9, v7, v3

    .line 58
    .line 59
    const-wide/16 v11, 0x0

    .line 60
    .line 61
    cmp-long v13, v9, v11

    .line 62
    .line 63
    if-eqz v13, :cond_3

    .line 64
    .line 65
    if-eqz v5, :cond_3

    .line 66
    .line 67
    array-length v9, v5

    .line 68
    if-lt v9, v4, :cond_3

    .line 69
    .line 70
    if-eqz v8, :cond_3

    .line 71
    .line 72
    aget v3, v5, v3

    .line 73
    .line 74
    invoke-interface {v8, v3}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    if-eqz v3, :cond_3

    .line 79
    .line 80
    invoke-interface {v8}, Landroid/database/Cursor;->getColumnCount()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    const/16 v5, 0x10

    .line 85
    .line 86
    if-lt v3, v5, :cond_3

    .line 87
    .line 88
    invoke-virtual {v1, v8}, Lׅ/m10;->h(Landroid/database/Cursor;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v3, Landroid/content/ContentValues;

    .line 93
    .line 94
    invoke-direct {v3}, Landroid/content/ContentValues;-><init>()V

    .line 95
    .line 96
    .line 97
    const/4 v5, 0x4

    .line 98
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    const-string v9, "bind_to_speaker"

    .line 107
    .line 108
    invoke-virtual {v3, v9, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 109
    .line 110
    .line 111
    const/4 v5, 0x5

    .line 112
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 113
    .line 114
    .line 115
    move-result v5

    .line 116
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    .line 118
    .line 119
    move-result-object v5

    .line 120
    const-string v9, "bind_to_wired"

    .line 121
    .line 122
    invoke-virtual {v3, v9, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 123
    .line 124
    .line 125
    const/4 v5, 0x6

    .line 126
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    const-string v9, "bind_to_bt"

    .line 135
    .line 136
    invoke-virtual {v3, v9, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 137
    .line 138
    .line 139
    const/4 v5, 0x7

    .line 140
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 141
    .line 142
    .line 143
    move-result v5

    .line 144
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    const-string v9, "bind_to_usb"

    .line 149
    .line 150
    invoke-virtual {v3, v9, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 151
    .line 152
    .line 153
    const/16 v5, 0x8

    .line 154
    .line 155
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getInt(I)I

    .line 156
    .line 157
    .line 158
    move-result v5

    .line 159
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    const-string v9, "bind_to_other"

    .line 164
    .line 165
    invoke-virtual {v3, v9, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 166
    .line 167
    .line 168
    const/16 v5, 0xa

    .line 169
    .line 170
    invoke-interface {v8, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 171
    .line 172
    .line 173
    move-result-wide v8

    .line 174
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    const-string v8, "__bound_track_id"

    .line 179
    .line 180
    invoke-virtual {v3, v8, v5}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 181
    .line 182
    .line 183
    const-string v5, "__bind_to_track"

    .line 184
    .line 185
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    invoke-virtual {v3, v5, v8}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 190
    .line 191
    .line 192
    new-instance v9, Landroid/os/Bundle;

    .line 193
    .line 194
    invoke-direct {v9}, Landroid/os/Bundle;-><init>()V

    .line 195
    .line 196
    .line 197
    const-string v5, "dialog_edit_label"

    .line 198
    .line 199
    invoke-virtual {v9, v5, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    .line 201
    .line 202
    const v1, 0x7f08007f

    .line 203
    .line 204
    .line 205
    invoke-virtual {v2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v1

    .line 209
    const-string v5, "dialog_title"

    .line 210
    .line 211
    invoke-virtual {v9, v5, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    new-instance v11, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 215
    .line 216
    const/16 v10, 0x10

    .line 217
    .line 218
    move-object v8, v3

    .line 219
    move-object v5, v11

    .line 220
    invoke-direct/range {v5 .. v10}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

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
    move-object v7, v2

    .line 230
    invoke-static/range {v7 .. v13}, Lcom/auris/widget/app/В;->К(Landroid/content/Context;Ljava/lang/String;IILjava/lang/Object;Landroid/net/Uri;Landroid/os/Bundle;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v0, v4}, Lׅ/jp1;->х(Z)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_0
    const v2, 0x7f0d0466

    .line 238
    .line 239
    .line 240
    if-ne v0, v2, :cond_1

    .line 241
    .line 242
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 243
    .line 244
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->S1()Landroid/net/Uri;

    .line 245
    .line 246
    .line 247
    move-result-object v6

    .line 248
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 249
    .line 250
    check-cast v1, Lׅ/m10;

    .line 251
    .line 252
    invoke-virtual {p0}, Lׅ/mr;->X1()Z

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    if-eqz v2, :cond_3

    .line 257
    .line 258
    if-eqz v0, :cond_3

    .line 259
    .line 260
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 261
    .line 262
    iget v2, v0, Lׅ/jp1;->B:I

    .line 263
    .line 264
    if-lez v2, :cond_3

    .line 265
    .line 266
    if-eqz v1, :cond_3

    .line 267
    .line 268
    invoke-virtual {v0}, Lׅ/jp1;->X()[J

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    invoke-virtual {v0, v4}, Lׅ/jp1;->х(Z)V

    .line 273
    .line 274
    .line 275
    new-instance v5, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 276
    .line 277
    const/4 v9, 0x0

    .line 278
    const/16 v10, 0x10

    .line 279
    .line 280
    const/4 v8, 0x0

    .line 281
    invoke-direct/range {v5 .. v10}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    const v1, 0x7f0d0037

    .line 289
    .line 290
    .line 291
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    const v1, 0x7f0d0467

    .line 296
    .line 297
    .line 298
    invoke-interface {v0, v1, v3, v3, v5}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :cond_1
    const v2, 0x7f0d0462

    .line 303
    .line 304
    .line 305
    const v5, 0x7f0d015b

    .line 306
    .line 307
    .line 308
    if-ne v0, v2, :cond_4

    .line 309
    .line 310
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 311
    .line 312
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->S1()Landroid/net/Uri;

    .line 313
    .line 314
    .line 315
    move-result-object v7

    .line 316
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 317
    .line 318
    check-cast v1, Lׅ/m10;

    .line 319
    .line 320
    invoke-virtual {p0}, Lׅ/mr;->X1()Z

    .line 321
    .line 322
    .line 323
    move-result v2

    .line 324
    if-eqz v2, :cond_3

    .line 325
    .line 326
    if-eqz v0, :cond_3

    .line 327
    .line 328
    iget-object v0, v0, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 329
    .line 330
    iget v2, v0, Lׅ/jp1;->B:I

    .line 331
    .line 332
    if-lez v2, :cond_3

    .line 333
    .line 334
    if-eqz v1, :cond_3

    .line 335
    .line 336
    invoke-virtual {v0}, Lׅ/jp1;->X()[J

    .line 337
    .line 338
    .line 339
    move-result-object v8

    .line 340
    invoke-virtual {v0, v4}, Lׅ/jp1;->х(Z)V

    .line 341
    .line 342
    .line 343
    if-eqz v8, :cond_3

    .line 344
    .line 345
    array-length v0, v8

    .line 346
    if-lez v0, :cond_3

    .line 347
    .line 348
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    new-instance v6, Lcom/auris/audioplayer/rest/library/UriAndIds;

    .line 353
    .line 354
    new-instance v10, Landroid/os/Bundle;

    .line 355
    .line 356
    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    .line 357
    .line 358
    .line 359
    const/16 v11, 0x10

    .line 360
    .line 361
    const/4 v9, 0x0

    .line 362
    invoke-direct/range {v6 .. v11}, Lcom/auris/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;I)V

    .line 363
    .line 364
    .line 365
    invoke-static {v0, v5}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 366
    .line 367
    .line 368
    move-result-object v1

    .line 369
    new-instance v2, Lׅ/m31;

    .line 370
    .line 371
    const/4 v3, 0x2

    .line 372
    invoke-direct {v2, v6, v3, v0}, Lׅ/m31;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    invoke-interface {v1, v2}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 376
    .line 377
    .line 378
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 379
    .line 380
    .line 381
    move-result-object v1

    .line 382
    const-string v2, "__DataAPI"

    .line 383
    .line 384
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v1

    .line 388
    if-nez v1, :cond_2

    .line 389
    .line 390
    goto :goto_0

    .line 391
    :cond_2
    check-cast v1, Lׅ/fs;

    .line 392
    .line 393
    new-instance v2, Lׅ/oc;

    .line 394
    .line 395
    const/4 v3, 0x4

    .line 396
    invoke-direct {v2, v1, v3, v0}, Lׅ/oc;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 397
    .line 398
    .line 399
    iget-object v0, v1, Lׅ/fs;->А:Lׅ/p20;

    .line 400
    .line 401
    invoke-virtual {v0}, Lׅ/p20;->B()Lׅ/hd;

    .line 402
    .line 403
    .line 404
    move-result-object v0

    .line 405
    iput-object v0, v2, Lׅ/j01;->X:Lׅ/l20;

    .line 406
    .line 407
    new-instance v0, Lׅ/x81;

    .line 408
    .line 409
    invoke-direct {v0, v8}, Lׅ/x81;-><init>([J)V

    .line 410
    .line 411
    .line 412
    invoke-virtual {v2, v0}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 413
    .line 414
    .line 415
    :cond_3
    :goto_0
    return-void

    .line 416
    :cond_4
    const v2, 0x7f0d0464

    .line 417
    .line 418
    .line 419
    if-ne v0, v2, :cond_6

    .line 420
    .line 421
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->S1()Landroid/net/Uri;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    iget-object v1, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 426
    .line 427
    if-eqz v1, :cond_5

    .line 428
    .line 429
    iget-object v1, v1, Lcom/auris/widget/list/PowerList;->H:Lׅ/jp1;

    .line 430
    .line 431
    if-eqz v1, :cond_5

    .line 432
    .line 433
    invoke-virtual {v1, v4}, Lׅ/jp1;->х(Z)V

    .line 434
    .line 435
    .line 436
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    invoke-static {v1, v5}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    new-instance v4, Lׅ/m31;

    .line 445
    .line 446
    const/4 v5, 0x3

    .line 447
    invoke-direct {v4, v0, v5, v1}, Lׅ/m31;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    invoke-interface {v2, v4}, Lcom/auris/widget/MsgBus;->subscribe(Lcom/auris/widget/MsgBusSubscriber;)Lcom/auris/widget/MsgBus;

    .line 451
    .line 452
    .line 453
    const v0, 0x7f0d015c

    .line 454
    .line 455
    .line 456
    invoke-static {v1, v0}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    new-instance v1, Lׅ/i01;

    .line 461
    .line 462
    const-string v2, "*/*"

    .line 463
    .line 464
    invoke-direct {v1, v2}, Lׅ/i01;-><init>(Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    const v2, 0x7f0d03e9

    .line 468
    .line 469
    .line 470
    invoke-interface {v0, v2, v3, v3, v1}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    return-void

    .line 474
    :cond_6
    const v2, 0x7f0d00f3

    .line 475
    .line 476
    .line 477
    if-ne v0, v2, :cond_7

    .line 478
    .line 479
    iget v2, p0, Lcom/auris/widget/base/В;->I:I

    .line 480
    .line 481
    if-ne v2, v4, :cond_e

    .line 482
    .line 483
    iget-boolean v2, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 484
    .line 485
    if-nez v2, :cond_e

    .line 486
    .line 487
    iget-object v2, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 488
    .line 489
    iget-object v3, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 490
    .line 491
    iget-object v4, p0, Lׅ/mr;->H0:Lcom/auris/widget/StateBus;

    .line 492
    .line 493
    const v5, 0x7f0d0119

    .line 494
    .line 495
    .line 496
    invoke-interface {v4, v5}, Lcom/auris/widget/StateBus;->getLongState(I)J

    .line 497
    .line 498
    .line 499
    move-result-wide v4

    .line 500
    if-eqz v3, :cond_e

    .line 501
    .line 502
    if-eqz v2, :cond_e

    .line 503
    .line 504
    check-cast v2, Lׅ/cd;

    .line 505
    .line 506
    iget-wide v6, v2, Lׅ/cd;->o:J

    .line 507
    .line 508
    cmp-long v8, v6, v4

    .line 509
    .line 510
    if-eqz v8, :cond_e

    .line 511
    .line 512
    iput-wide v4, v2, Lׅ/cd;->o:J

    .line 513
    .line 514
    iget-object v2, v3, Lcom/auris/widget/list/PowerList;->B:Lׅ/vj0;

    .line 515
    .line 516
    invoke-virtual {v2}, Lׅ/vj0;->К()Lׅ/rj0;

    .line 517
    .line 518
    .line 519
    move-result-object v2

    .line 520
    invoke-static {v2, v4, v5}, Lׅ/yu0;->р(Lׅ/rj0;J)Lׅ/x61;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    invoke-static {v2, v3}, Lׅ/yu0;->К(Lׅ/rj0;Lׅ/x61;)V

    .line 525
    .line 526
    .line 527
    goto/16 :goto_2

    .line 528
    .line 529
    :cond_7
    const v2, 0x7f0d0096

    .line 530
    .line 531
    .line 532
    if-ne v0, v2, :cond_8

    .line 533
    .line 534
    iget-object v2, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 535
    .line 536
    check-cast v2, Lׅ/m10;

    .line 537
    .line 538
    if-eqz v2, :cond_e

    .line 539
    .line 540
    iget-object v2, v2, Lׅ/cd;->о:Lׅ/mg1;

    .line 541
    .line 542
    invoke-virtual {v2}, Lׅ/mg1;->getEqPresets()Lׅ/mf1;

    .line 543
    .line 544
    .line 545
    move-result-object v2

    .line 546
    invoke-virtual {p0, v3, v2}, Lׅ/rd;->T1(ILjava/lang/Object;)V

    .line 547
    .line 548
    .line 549
    goto :goto_2

    .line 550
    :cond_8
    const v2, 0x7f0d051f

    .line 551
    .line 552
    .line 553
    if-ne v0, v2, :cond_9

    .line 554
    .line 555
    invoke-virtual {p0}, Lׅ/rd;->V1()V

    .line 556
    .line 557
    .line 558
    goto :goto_2

    .line 559
    :cond_9
    const v2, 0x7f0d0174

    .line 560
    .line 561
    .line 562
    if-ne v0, v2, :cond_a

    .line 563
    .line 564
    instance-of v2, v1, Ljava/lang/String;

    .line 565
    .line 566
    if-eqz v2, :cond_e

    .line 567
    .line 568
    move-object v2, v1

    .line 569
    check-cast v2, Ljava/lang/String;

    .line 570
    .line 571
    iget-boolean v3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 572
    .line 573
    if-nez v3, :cond_e

    .line 574
    .line 575
    invoke-virtual {p0, v2}, Lcom/auris/widget/player/EqPresetPopupListLayout;->a2(Ljava/lang/String;)V

    .line 576
    .line 577
    .line 578
    goto :goto_2

    .line 579
    :cond_a
    const v2, 0x7f0d050b

    .line 580
    .line 581
    .line 582
    if-ne v0, v2, :cond_b

    .line 583
    .line 584
    invoke-virtual {p0, v3}, Lcom/auris/widget/player/EqPresetPopupListLayout;->Y1(Z)V

    .line 585
    .line 586
    .line 587
    goto :goto_2

    .line 588
    :cond_b
    const v2, 0x7f0d0520

    .line 589
    .line 590
    .line 591
    if-ne v0, v2, :cond_c

    .line 592
    .line 593
    invoke-virtual {p0, v4}, Lcom/auris/widget/player/EqPresetPopupListLayout;->Y1(Z)V

    .line 594
    .line 595
    .line 596
    goto :goto_2

    .line 597
    :cond_c
    const v2, 0x7f0d0521

    .line 598
    .line 599
    .line 600
    if-ne v0, v2, :cond_e

    .line 601
    .line 602
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 603
    .line 604
    .line 605
    move-result-object v2

    .line 606
    const v3, 0x7f0d0033

    .line 607
    .line 608
    .line 609
    invoke-static {v2, v3}, Lcom/auris/widget/StateBusHelper;->fromContextMainThOrNoop(Landroid/content/Context;I)Lcom/auris/widget/StateBus;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    const v3, 0x7f0d00bd

    .line 614
    .line 615
    .line 616
    invoke-interface {v2, v3}, Lcom/auris/widget/StateBus;->getStringState(I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object v9

    .line 620
    if-nez v9, :cond_d

    .line 621
    .line 622
    const-string v2, ""

    .line 623
    .line 624
    goto :goto_1

    .line 625
    :cond_d
    move-object v2, v9

    .line 626
    :goto_1
    invoke-virtual {p0, v2}, Lcom/auris/widget/player/EqPresetPopupListLayout;->a2(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    iget-object v4, p0, Lׅ/be;->o0:Lcom/auris/widget/MsgBus;

    .line 630
    .line 631
    if-eqz v4, :cond_e

    .line 632
    .line 633
    const/4 v7, 0x0

    .line 634
    const/4 v8, 0x0

    .line 635
    const v6, 0x7f0d0174

    .line 636
    .line 637
    .line 638
    move-object v5, p0

    .line 639
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 640
    .line 641
    .line 642
    :cond_e
    :goto_2
    invoke-super/range {p0 .. p5}, Lׅ/mr;->onBusMsg(Lcom/auris/widget/MsgBus;IIILjava/lang/Object;)V

    .line 643
    .line 644
    .line 645
    return-void
.end method

.method public final onItemClick(Lׅ/x61;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/be;->i0:Lׅ/ae;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/be;->j0:Lׅ/e4;

    .line 4
    .line 5
    check-cast v1, Lׅ/m10;

    .line 6
    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    if-eqz v1, :cond_6

    .line 10
    .line 11
    iget v0, v0, Lcom/auris/widget/list/PowerList;->A:I

    .line 12
    .line 13
    if-nez v0, :cond_6

    .line 14
    .line 15
    iget-boolean v0, v1, Lׅ/m10;->d:Z

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget v0, p1, Lׅ/x61;->В:I

    .line 20
    .line 21
    iget-object v2, v1, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v2, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface {v2}, Landroid/database/Cursor;->getColumnCount()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/16 v3, 0xc

    .line 36
    .line 37
    if-le v0, v3, :cond_1

    .line 38
    .line 39
    invoke-interface {v2, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    :goto_0
    iget v0, p1, Lׅ/x61;->В:I

    .line 54
    .line 55
    iget-object v2, v1, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 56
    .line 57
    const/4 v3, 0x0

    .line 58
    if-eqz v2, :cond_3

    .line 59
    .line 60
    invoke-interface {v2, v0}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 67
    .line 68
    .line 69
    move-result-wide v4

    .line 70
    const-wide/16 v6, 0x0

    .line 71
    .line 72
    cmp-long v0, v4, v6

    .line 73
    .line 74
    if-lez v0, :cond_3

    .line 75
    .line 76
    iget-object v0, v1, Lׅ/m10;->f:Lcom/auris/widget/player/EqPresetPopupListLayout;

    .line 77
    .line 78
    iget-boolean v2, v0, Lcom/auris/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 79
    .line 80
    if-eqz v2, :cond_2

    .line 81
    .line 82
    new-instance v2, Lׅ/k10;

    .line 83
    .line 84
    iget v6, v0, Lcom/auris/widget/player/EqPresetPopupListLayout;->P0:I

    .line 85
    .line 86
    iget-object v0, v0, Lcom/auris/widget/player/EqPresetPopupListLayout;->Q0:Ljava/lang/String;

    .line 87
    .line 88
    invoke-direct {v2, v6, v0, v4, v5}, Lׅ/k10;-><init>(ILjava/lang/String;J)V

    .line 89
    .line 90
    .line 91
    :goto_1
    move-object v9, v2

    .line 92
    goto :goto_2

    .line 93
    :cond_2
    new-instance v2, Lׅ/k10;

    .line 94
    .line 95
    const/4 v0, 0x6

    .line 96
    invoke-direct {v2, v0, v4, v5}, Lׅ/k10;-><init>(IJ)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    const/4 v2, 0x0

    .line 101
    goto :goto_1

    .line 102
    :goto_2
    if-eqz v9, :cond_6

    .line 103
    .line 104
    iget-wide v4, v9, Lׅ/yw0;->В:J

    .line 105
    .line 106
    iput-wide v4, v1, Lׅ/cd;->o:J

    .line 107
    .line 108
    iput-object v9, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->W0:Lׅ/k10;

    .line 109
    .line 110
    iget-boolean v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->O0:Z

    .line 111
    .line 112
    if-eqz v0, :cond_4

    .line 113
    .line 114
    const/4 v0, 0x1

    .line 115
    const/4 v8, 0x1

    .line 116
    goto :goto_3

    .line 117
    :cond_4
    iget-boolean v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->R0:Z

    .line 118
    .line 119
    if-eqz v0, :cond_5

    .line 120
    .line 121
    iget-boolean v3, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->S0:Z

    .line 122
    .line 123
    :cond_5
    move v8, v3

    .line 124
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    const v1, 0x7f0d0036

    .line 129
    .line 130
    .line 131
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    const v6, 0x7f0d00ff

    .line 136
    .line 137
    .line 138
    const/4 v7, 0x0

    .line 139
    move-object v5, p0

    .line 140
    invoke-interface/range {v4 .. v9}, Lcom/auris/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    :cond_6
    invoke-super {p0, p1}, Lׅ/be;->onItemClick(Lׅ/x61;)V

    .line 144
    .line 145
    .line 146
    return-void
.end method

.method public final u1()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auris/widget/player/EqPresetPopupListLayout;->N0:Z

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
    invoke-static {v0}, Lcom/auris/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/auris/widget/base/DialogBehavior;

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
    invoke-virtual {v0, v1, v2}, Lcom/auris/widget/base/DialogBehavior;->d(ZZ)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    invoke-super {p0}, Lcom/auris/widget/base/В;->u1()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final z1()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lׅ/rd;->M1()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auris/widget/player/EqPresetPopupListLayout;->Z1()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

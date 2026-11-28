.class public Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;
.super Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;
.source "_"


# static fields
.field public static final О:[F


# instance fields
.field public volatile p:Z

.field public final р:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/high16 v1, 0x3f000000    # 0.5f

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput v1, v0, v2

    .line 8
    .line 9
    sput-object v0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->О:[F

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->О:[F

    .line 2
    .line 3
    const-string v1, "plugins.tempo"

    .line 4
    .line 5
    invoke-direct {p0, p1, p2, v0, v1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;[FLjava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    iput-boolean p2, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->p:Z

    .line 10
    .line 11
    const p2, 0x7f0d0034

    .line 12
    .line 13
    .line 14
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrNoop(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->р:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final H(Lׅ/d51;Z)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->H(Lׅ/d51;Z)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->р:Lcom/maxmpz/widget/MsgBus;

    .line 9
    .line 10
    const v2, 0x7f0d0313

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    move-object v1, p0

    .line 15
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final O()F
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->p:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aget v0, v0, v2

    .line 15
    .line 16
    const/high16 v2, 0x3f000000    # 0.5f

    .line 17
    .line 18
    cmpl-float v3, v0, v2

    .line 19
    .line 20
    if-ltz v3, :cond_0

    .line 21
    .line 22
    sub-float/2addr v0, v2

    .line 23
    const/high16 v2, 0x40000000    # 2.0f

    .line 24
    .line 25
    mul-float v0, v0, v2

    .line 26
    .line 27
    mul-float v0, v0, v2

    .line 28
    .line 29
    add-float/2addr v0, v1

    .line 30
    return v0

    .line 31
    :cond_0
    add-float/2addr v0, v2

    .line 32
    return v0

    .line 33
    :cond_1
    return v1
.end method

.method public final P(Lׅ/d51;)V
    .locals 6

    .line 1
    invoke-super {p0, p1}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->P(Lׅ/d51;)V

    .line 2
    .line 3
    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->р:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    const v2, 0x7f0d0313

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v1, p0

    .line 13
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final О(Z)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->K:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->x:[F

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    aget p1, v0, v1

    .line 11
    .line 12
    const/high16 v0, 0x3f800000    # 1.0f

    .line 13
    .line 14
    cmpg-float p1, p1, v0

    .line 15
    .line 16
    if-gez p1, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    aget p1, v0, v1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    cmpl-float p1, p1, v0

    .line 23
    .line 24
    if-lez p1, :cond_1

    .line 25
    .line 26
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_1
    return v1
.end method

.method public final Р(Lׅ/d51;IF)Z
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/plugin/BaseFloatParamsPluginService;->Р(Lׅ/d51;IF)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x0

    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/plugin/tempo/TempoPluginService;->р:Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    const v2, 0x7f0d0313

    .line 10
    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    move-object v1, p0

    .line 14
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->B(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return p1
.end method

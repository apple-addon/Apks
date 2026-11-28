.class public Lcom/auris/audioplayer/decoder/mod/ModPluginService;
.super Lׅ/ah0;
.source "_"

# interfaces
.implements Lׅ/yg0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auris/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/ah0;-><init>(Landroid/content/Context;Lcom/auris/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f02049a

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final В(Lׅ/g61;)V
    .locals 9

    .line 1
    sget-object v0, Lׅ/b40;->l2:Lׅ/av1;

    .line 2
    .line 3
    iget v5, v0, Lׅ/qg0;->А:I

    .line 4
    .line 5
    sget-object v0, Lׅ/b40;->m2:Lׅ/av1;

    .line 6
    .line 7
    iget v6, v0, Lׅ/qg0;->А:I

    .line 8
    .line 9
    const/4 v8, 0x0

    .line 10
    move-object v1, p1

    .line 11
    check-cast v1, Lcom/auris/audioplayer/player/PlayerServiceCore;

    .line 12
    .line 13
    iget v2, p0, Lׅ/ah0;->A:I

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const v4, 0x8000

    .line 17
    .line 18
    .line 19
    const/4 v7, 0x0

    .line 20
    invoke-virtual/range {v1 .. v8}, Lcom/auris/audioplayer/player/PlayerServiceCore;->В(IIIIIII)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final Х(ILׅ/g61;)V
    .locals 8

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lׅ/b40;->l2:Lׅ/av1;

    .line 6
    .line 7
    iget v4, p1, Lׅ/qg0;->А:I

    .line 8
    .line 9
    sget-object p1, Lׅ/b40;->m2:Lׅ/av1;

    .line 10
    .line 11
    iget v5, p1, Lׅ/qg0;->А:I

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    const/4 v7, 0x0

    .line 15
    iget v1, p0, Lׅ/ah0;->A:I

    .line 16
    .line 17
    const/4 v2, 0x1

    .line 18
    const/16 v3, 0x1000

    .line 19
    .line 20
    move-object v0, p2

    .line 21
    invoke-interface/range {v0 .. v7}, Lׅ/g61;->В(IIIIIII)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final х()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

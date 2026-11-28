.class public Lcom/maxmpz/audioplayer/decoder/mod/ModPluginService;
.super Lׅ/jg0;
.source "_"

# interfaces
.implements Lׅ/hg0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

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

.method public final В(Lׅ/d51;)V
    .locals 9

    .line 1
    sget-object v0, Lׅ/p20;->m2:Lׅ/pt1;

    .line 2
    .line 3
    iget v5, v0, Lׅ/zf0;->А:I

    .line 4
    .line 5
    sget-object v0, Lׅ/p20;->n2:Lׅ/pt1;

    .line 6
    .line 7
    iget v6, v0, Lׅ/zf0;->А:I

    .line 8
    .line 9
    sget-object v0, Lׅ/p20;->C2:Lׅ/pt1;

    .line 10
    .line 11
    iget v7, v0, Lׅ/zf0;->А:I

    .line 12
    .line 13
    const/4 v8, 0x0

    .line 14
    move-object v1, p1

    .line 15
    check-cast v1, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;

    .line 16
    .line 17
    iget v2, p0, Lׅ/jg0;->A:I

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const v4, 0x8000

    .line 21
    .line 22
    .line 23
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/audioplayer/player/PlayerServiceCore;->В(IIIIIII)Z

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final Х(ILׅ/d51;)V
    .locals 8

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lׅ/p20;->m2:Lׅ/pt1;

    .line 6
    .line 7
    iget v4, p1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    sget-object p1, Lׅ/p20;->n2:Lׅ/pt1;

    .line 10
    .line 11
    iget v5, p1, Lׅ/zf0;->А:I

    .line 12
    .line 13
    sget-object p1, Lׅ/p20;->C2:Lׅ/pt1;

    .line 14
    .line 15
    iget v6, p1, Lׅ/zf0;->А:I

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    iget v1, p0, Lׅ/jg0;->A:I

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    const/16 v3, 0x1000

    .line 22
    .line 23
    move-object v0, p2

    .line 24
    invoke-interface/range {v0 .. v7}, Lׅ/d51;->В(IIIIIII)Z

    .line 25
    .line 26
    .line 27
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

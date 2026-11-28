.class public Lcom/maxmpz/audioplayer/output/at/AtPluginService;
.super Lׅ/jg0;
.source "_"


# instance fields
.field public x:Lׅ/c7;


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
.method public final A()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public final B()I
    .locals 1

    .line 1
    const v0, 0x7f020213

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final А()I
    .locals 1

    .line 1
    const v0, 0x7f0201cd

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public final Х(ILׅ/d51;)V
    .locals 1

    .line 1
    instance-of v0, p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    check-cast p2, Lcom/maxmpz/audioplayer/processing/Pipeline2;

    .line 6
    .line 7
    invoke-virtual {p2}, Lcom/maxmpz/audioplayer/processing/Pipeline2;->p()Lׅ/pz0;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p2, p2, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 12
    .line 13
    iget-object v0, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 14
    .line 15
    if-ne p2, v0, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, Lcom/maxmpz/audioplayer/output/at/AtPluginService;->x:Lׅ/c7;

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    new-instance p2, Lׅ/c7;

    .line 22
    .line 23
    iget-object v0, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 24
    .line 25
    invoke-direct {p2, v0}, Lׅ/c7;-><init>(Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lcom/maxmpz/audioplayer/output/at/AtPluginService;->x:Lׅ/c7;

    .line 29
    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p2, p1, v0}, Lׅ/c7;->A(IZ)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final х()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

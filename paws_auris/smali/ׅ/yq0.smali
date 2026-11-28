.class public Lׅ/yq0;
.super Lׅ/wq0;
.source "_"


# instance fields
.field public final synthetic Р:Lׅ/er0;


# direct methods
.method public constructor <init>(Lׅ/er0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lׅ/yq0;->Р:Lׅ/er0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lׅ/wq0;-><init>(Lׅ/er0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/xq0;

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/yq0;->Р:Lׅ/er0;

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, Lׅ/xq0;-><init>(Lׅ/yq0;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService;->onCreate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final Р()Landroid/os/Bundle;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/yq0;->Р:Lׅ/er0;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 4
    .line 5
    if-eqz v1, :cond_2

    .line 6
    .line 7
    iget-object v2, v0, Lׅ/er0;->X:Lׅ/sq0;

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/s11;->X:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v0, Lׅ/uq0;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/service/media/MediaBrowserService;->getBrowserRootHints()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0

    .line 20
    :cond_0
    iget-object v1, v1, Lׅ/sq0;->х:Landroid/os/Bundle;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance v1, Landroid/os/Bundle;

    .line 27
    .line 28
    iget-object v0, v0, Lׅ/er0;->K:Lׅ/sq0;

    .line 29
    .line 30
    iget-object v0, v0, Lׅ/sq0;->х:Landroid/os/Bundle;

    .line 31
    .line 32
    invoke-direct {v1, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 33
    .line 34
    .line 35
    return-object v1

    .line 36
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v1, "This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0
.end method

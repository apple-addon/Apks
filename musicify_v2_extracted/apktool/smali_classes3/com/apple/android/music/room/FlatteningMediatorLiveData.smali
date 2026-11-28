.class public Lcom/apple/android/music/room/FlatteningMediatorLiveData;
.super Landroidx/lifecycle/MediatorLiveData;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/lifecycle/MediatorLiveData<",
        "TT;>;"
    }
.end annotation


# instance fields
.field currentSource:Landroidx/lifecycle/H;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/MediatorLiveData;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TS;>;",
            "Landroidx/lifecycle/K<",
            "-TS;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/FlatteningMediatorLiveData;->currentSource:Landroidx/lifecycle/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/room/FlatteningMediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1, p2}, Landroidx/lifecycle/MediatorLiveData;->addSource(Landroidx/lifecycle/H;Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/apple/android/music/room/FlatteningMediatorLiveData;->currentSource:Landroidx/lifecycle/H;

    .line 12
    .line 13
    return-void
.end method

.method public removeSource(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<S:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/H<",
            "TS;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/room/FlatteningMediatorLiveData;->currentSource:Landroidx/lifecycle/H;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/apple/android/music/room/FlatteningMediatorLiveData;->currentSource:Landroidx/lifecycle/H;

    .line 7
    .line 8
    :cond_0
    invoke-super {p0, p1}, Landroidx/lifecycle/MediatorLiveData;->removeSource(Landroidx/lifecycle/H;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

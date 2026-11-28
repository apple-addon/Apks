.class public Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;
.source "MusicApp"


# instance fields
.field private isSharePlayConnected:Z

.field private final playAction:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field

.field private routeType:Ljava/lang/String;

.field private sharePlayRouterName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->playAction:Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public clearPlayAction()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->playAction:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public getLivePlayAction()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->playAction:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRouteTypeString(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->routeType:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lxc/a;->GroupSessionRouteTypeUnknown:Lxc/a;

    .line 10
    .line 11
    invoke-virtual {p0}, Lxc/a;->a()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->routeType:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {p0}, Lxc/a;->valueOf(Ljava/lang/String;)Lxc/a;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Lxc/a;->a()I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const v1, 0x7f03002d

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const v2, 0x7f03002c

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    const/4 v2, 0x0

    .line 49
    :goto_1
    array-length v3, v0

    .line 50
    const/4 v4, -0x1

    .line 51
    if-ge v2, v3, :cond_2

    .line 52
    .line 53
    aget v3, v0, v2

    .line 54
    .line 55
    if-ne v3, p0, :cond_1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_2
    move v2, v4

    .line 62
    :goto_2
    if-eq v2, v4, :cond_3

    .line 63
    .line 64
    aget-object p0, v1, v2

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_3
    const p0, 0x7f1409cd

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method public getSharePlayConnected()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->isSharePlayConnected:Z

    .line 2
    .line 3
    return p0
.end method

.method public getSharePlayRouterName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->sharePlayRouterName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public notifyPlayActionAvailable(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->playAction:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setIsSharePlayConnected(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->isSharePlayConnected:Z

    .line 2
    .line 3
    return-void
.end method

.method public setRouteType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->routeType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSharePlayRouterName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/PlayerActivityViewModel;->sharePlayRouterName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

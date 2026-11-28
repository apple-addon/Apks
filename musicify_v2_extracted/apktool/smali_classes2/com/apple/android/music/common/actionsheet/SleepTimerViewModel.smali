.class public final Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;
.super Landroidx/lifecycle/b0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u000f\u001a\u0004\u0008\u0015\u0010\u0011\"\u0004\u0008\u0016\u0010\u0013R(\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00178\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\"\u0004\u0008\u001c\u0010\u001d\u00a8\u0006 "
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;",
        "Landroidx/lifecycle/b0;",
        "<init>",
        "()V",
        "Landroid/os/Bundle;",
        "bundle",
        "",
        "parseArguments",
        "(Landroid/os/Bundle;)V",
        "",
        "event",
        "postEvent",
        "(I)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "getEntity",
        "()Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "setEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "container",
        "getContainer",
        "setContainer",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "eventsLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getEventsLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "setEventsLiveData",
        "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V",
        "Companion",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field private static final CLOSE_DIALOG:I

.field public static final Companion:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;


# instance fields
.field private container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field private eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/lifecycle/b0;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 10
    .line 11
    return-void
.end method

.method public static final synthetic access$getCLOSE_DIALOG$cp()I
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->CLOSE_DIALOG:I

    .line 2
    .line 3
    return v0
.end method


# virtual methods
.method public final getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEventsLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object p0
.end method

.method public final parseArguments(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_0

    .line 3
    .line 4
    const-string v1, "mediaentity_item"

    .line 5
    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v1, v0

    .line 12
    :goto_0
    instance-of v2, v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object v1, v0

    .line 20
    :goto_1
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    const-string v1, "mediaentity_container"

    .line 25
    .line 26
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    goto :goto_2

    .line 31
    :cond_2
    move-object p1, v0

    .line 32
    :goto_2
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 33
    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    move-object v0, p1

    .line 37
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 38
    .line 39
    :cond_3
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    return-void
.end method

.method public final postEvent(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setContainer(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->container:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->entity:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    return-void
.end method

.method public final setEventsLiveData(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->eventsLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 7
    .line 8
    return-void
.end method

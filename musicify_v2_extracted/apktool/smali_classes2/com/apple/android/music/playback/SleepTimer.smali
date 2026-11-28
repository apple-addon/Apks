.class public final Lcom/apple/android/music/playback/SleepTimer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/SleepTimer$Companion;,
        Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;,
        Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0003()*B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\tJ\r\u0010\u0017\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\tJ\r\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\u0008\u0018\u00010\u001bR\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\u0008\u0018\u00010\u001eR\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'\u00a8\u0006+"
    }
    d2 = {
        "Lcom/apple/android/music/playback/SleepTimer;",
        "Lia/a$a;",
        "Lia/a$c;",
        "Landroid/app/Application;",
        "applicationContext",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "connectMediaBrowser",
        "()V",
        "LJ4/x;",
        "mediaBrowser",
        "onBrowserConnected",
        "(LJ4/x;)V",
        "",
        "timerLength",
        "setTimer",
        "(J)V",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "entity",
        "setTimerEndofEntity",
        "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V",
        "stopPlayback",
        "cleanup",
        "",
        "isSleepTimerSet",
        "()Z",
        "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;",
        "timeBasedTimerListener",
        "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;",
        "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;",
        "contentBasedTimerListener",
        "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;",
        "Lcom/apple/android/music/common/actionsheet/d0$a;",
        "currentlySelectedOption",
        "Lcom/apple/android/music/common/actionsheet/d0$a;",
        "getCurrentlySelectedOption",
        "()Lcom/apple/android/music/common/actionsheet/d0$a;",
        "setCurrentlySelectedOption",
        "(Lcom/apple/android/music/common/actionsheet/d0$a;)V",
        "Companion",
        "TimerMediaControllerListener",
        "PredefinedTimerListener",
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

.field private static appContext:Landroid/content/Context;

.field private static volatile instance:Lcom/apple/android/music/playback/SleepTimer;

.field private static isSleepTimerSet:Z

.field private static onFinishLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field private static onSleepTimerEndedLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private static onTickLiveData:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private static timer:Landroid/os/CountDownTimer;


# instance fields
.field private contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

.field private currentlySelectedOption:Lcom/apple/android/music/common/actionsheet/d0$a;

.field private timeBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/SleepTimer$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/playback/SleepTimer;->$stable:I

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 14
    .line 15
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 16
    .line 17
    .line 18
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->onFinishLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 19
    .line 20
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 21
    .line 22
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->onTickLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 28
    .line 29
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 37
    .line 38
    .line 39
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 42
    .line 43
    invoke-direct {v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;-><init>()V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerEndedLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 47
    .line 48
    return-void
.end method

.method private constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object p1, Lcom/apple/android/music/common/actionsheet/d0$a;->TIMER_OFF:Lcom/apple/android/music/common/actionsheet/d0$a;

    iput-object p1, p0, Lcom/apple/android/music/playback/SleepTimer;->currentlySelectedOption:Lcom/apple/android/music/common/actionsheet/d0$a;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/app/Application;Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/playback/SleepTimer;-><init>(Landroid/app/Application;)V

    return-void
.end method

.method public static final synthetic access$connectMediaBrowser(Lcom/apple/android/music/playback/SleepTimer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/SleepTimer;->connectMediaBrowser()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$getInstance$cp()Lcom/apple/android/music/playback/SleepTimer;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->instance:Lcom/apple/android/music/playback/SleepTimer;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getOnFinishLiveData$cp()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onFinishLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getOnPlayerQueueLiveData$cp()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getOnSleepTimerEndedLiveData$cp()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerEndedLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getOnSleepTimerSetLiveData$cp()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getOnTickLiveData$cp()Landroidx/lifecycle/MutableLiveData;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onTickLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setAppContext$cp(Landroid/content/Context;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->appContext:Landroid/content/Context;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setInstance$cp(Lcom/apple/android/music/playback/SleepTimer;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->instance:Lcom/apple/android/music/playback/SleepTimer;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setOnFinishLiveData$cp(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->onFinishLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setOnPlayerQueueLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setOnSleepTimerEndedLiveData$cp(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerEndedLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setOnSleepTimerSetLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setOnTickLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/playback/SleepTimer;->onTickLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-void
.end method

.method private final connectMediaBrowser()V
    .locals 2

    .line 1
    invoke-static {p0}, Lia/a;->a(Lia/a$a;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    iget-object v0, v0, LJ4/B;->c:LJ4/B$b;

    .line 9
    .line 10
    invoke-interface {v0}, LJ4/B$b;->k()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/SleepTimer;->onBrowserConnected(LJ4/x;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    invoke-static {}, Lia/a;->b()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static final getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final cleanup()V
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->timer:Landroid/os/CountDownTimer;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->timer:Landroid/os/CountDownTimer;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->cancel()V

    .line 21
    .line 22
    .line 23
    :cond_0
    sput-object v1, Lcom/apple/android/music/playback/SleepTimer;->timer:Landroid/os/CountDownTimer;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->timeBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/apple/android/music/playback/SleepTimer;->timeBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;

    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    invoke-static {v0}, Lcom/apple/android/music/player/e;->G(Lz3/F$c;)V

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 42
    .line 43
    :cond_3
    sget-object v0, Lcom/apple/android/music/common/actionsheet/d0$a;->TIMER_OFF:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 44
    .line 45
    iput-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->currentlySelectedOption:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 46
    .line 47
    sget-object p0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerEndedLiveData:Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 48
    .line 49
    sget-boolean v0, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 50
    .line 51
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;->postEvent(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    const/4 p0, 0x0

    .line 59
    sput-boolean p0, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 60
    .line 61
    sget-object v0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lcom/apple/android/music/playback/SleepTimer;->onTickLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/playback/SleepTimer;->onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public final getCurrentlySelectedOption()Lcom/apple/android/music/common/actionsheet/d0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer;->currentlySelectedOption:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic getMediaBrowser()LJ4/x;
    .locals 0

    .line 1
    invoke-super {p0}, Lia/a$c;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final isSleepTimerSet()Z
    .locals 0

    .line 1
    sget-boolean p0, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 2
    .line 3
    return p0
.end method

.method public onBrowserConnected(LJ4/x;)V
    .locals 0

    .line 1
    const-string p0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onConnectionFailed()V
    .locals 0

    .line 1
    return-void
.end method

.method public final setCurrentlySelectedOption(Lcom/apple/android/music/common/actionsheet/d0$a;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/SleepTimer;->currentlySelectedOption:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 7
    .line 8
    return-void
.end method

.method public final setTimer(J)V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, v0, LJ4/B;->c:LJ4/B$b;

    .line 15
    .line 16
    invoke-interface {v0}, LJ4/B$b;->k()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;-><init>(Lcom/apple/android/music/playback/SleepTimer;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->timeBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    :catch_0
    new-instance v0, Lcom/apple/android/music/playback/SleepTimer$setTimer$2;

    .line 34
    .line 35
    invoke-direct {v0, p1, p2, p0}, Lcom/apple/android/music/playback/SleepTimer$setTimer$2;-><init>(JLcom/apple/android/music/playback/SleepTimer;)V

    .line 36
    .line 37
    .line 38
    sput-object v0, Lcom/apple/android/music/playback/SleepTimer;->timer:Landroid/os/CountDownTimer;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;

    .line 41
    .line 42
    .line 43
    sput-boolean v1, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 44
    .line 45
    sget-object p0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final setTimerEndofEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    iget-object v0, v0, LJ4/B;->c:LJ4/B$b;

    .line 15
    .line 16
    invoke-interface {v0}, LJ4/B$b;->k()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_5

    .line 22
    .line 23
    :try_start_0
    new-instance v0, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 24
    .line 25
    sget-object v2, Lcom/apple/android/music/playback/SleepTimer;->onPlayerQueueLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    invoke-direct {v0, p0, p1, v2}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;-><init>(Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroidx/lifecycle/MutableLiveData;)V

    .line 28
    .line 29
    .line 30
    invoke-static {v0}, Lcom/apple/android/music/player/e;->E(Lz3/F$c;)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 34
    .line 35
    sput-boolean v1, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    if-eqz p1, :cond_4

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    invoke-virtual {p1}, LJ4/B;->getCurrentTimeline()Lz3/M;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-string v2, "getCurrentTimeline(...)"

    .line 52
    .line 53
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->onTimelineChanged(Lz3/M;I)V

    .line 58
    .line 59
    .line 60
    :cond_1
    invoke-virtual {p1}, LJ4/B;->c()Lz3/w;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-eqz v0, :cond_2

    .line 65
    .line 66
    iget-object v1, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 67
    .line 68
    if-eqz v1, :cond_2

    .line 69
    .line 70
    iget-object v0, v0, Lz3/w;->d:Lz3/y;

    .line 71
    .line 72
    const-string v2, "mediaMetadata"

    .line 73
    .line 74
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v0}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->onMediaMetadataChanged(Lz3/y;)V

    .line 78
    .line 79
    .line 80
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 81
    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    invoke-virtual {p1}, LJ4/B;->getPlaybackState()I

    .line 85
    .line 86
    .line 87
    move-result v1

    .line 88
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->onPlaybackStateChanged(I)V

    .line 89
    .line 90
    .line 91
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/playback/SleepTimer;->contentBasedTimerListener:Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;

    .line 92
    .line 93
    if-eqz p0, :cond_4

    .line 94
    .line 95
    invoke-virtual {p1}, LJ4/B;->getRepeatMode()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    invoke-virtual {p0, p1}, Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;->onRepeatModeChanged(I)V

    .line 100
    .line 101
    .line 102
    :cond_4
    sget-object p0, Lcom/apple/android/music/playback/SleepTimer;->onSleepTimerSetLiveData:Landroidx/lifecycle/MutableLiveData;

    .line 103
    .line 104
    sget-boolean p1, Lcom/apple/android/music/playback/SleepTimer;->isSleepTimerSet:Z

    .line 105
    .line 106
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 111
    .line 112
    .line 113
    :catch_0
    :cond_5
    return-void
.end method

.method public final stopPlayback()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    const-string v0, "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON_ARGUMENT1"

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {v1, v0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    new-instance v2, LJ4/r4;

    .line 25
    .line 26
    const-string v3, "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"

    .line 27
    .line 28
    invoke-direct {v2, v3, v0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2, v0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 32
    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->getMediaBrowser()LJ4/x;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    invoke-virtual {v0}, LJ4/B;->pause()V

    .line 41
    .line 42
    .line 43
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/playback/SleepTimer;->cleanup()V

    .line 44
    .line 45
    .line 46
    return-void
.end method

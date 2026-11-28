.class public final Lcom/apple/android/music/playback/SleepTimer$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/SleepTimer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\t\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0010\u0010\u000c\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR.\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u001f\u0010\u0019\"\u0004\u0008 \u0010\u001bR \u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0016X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\"\u0010\u0019\"\u0004\u0008#\u0010\u001bR \u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008%\u0010\u0012\"\u0004\u0008&\u0010\u0014\u00a8\u0006\'"
    }
    d2 = {
        "Lcom/apple/android/music/playback/SleepTimer$Companion;",
        "",
        "<init>",
        "()V",
        "instance",
        "Lcom/apple/android/music/playback/SleepTimer;",
        "appContext",
        "Landroid/content/Context;",
        "timer",
        "Landroid/os/CountDownTimer;",
        "isSleepTimerSet",
        "",
        "getInstance",
        "application",
        "Landroid/app/Application;",
        "onFinishLiveData",
        "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "getOnFinishLiveData",
        "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;",
        "setOnFinishLiveData",
        "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V",
        "onTickLiveData",
        "Landroidx/lifecycle/MutableLiveData;",
        "",
        "getOnTickLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "setOnTickLiveData",
        "(Landroidx/lifecycle/MutableLiveData;)V",
        "onPlayerQueueLiveData",
        "Lkotlin/Pair;",
        "",
        "getOnPlayerQueueLiveData",
        "setOnPlayerQueueLiveData",
        "onSleepTimerSetLiveData",
        "getOnSleepTimerSetLiveData",
        "setOnSleepTimerSetLiveData",
        "onSleepTimerEndedLiveData",
        "getOnSleepTimerEndedLiveData",
        "setOnSleepTimerEndedLiveData",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/SleepTimer$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getInstance$cp()Lcom/apple/android/music/playback/SleepTimer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    monitor-enter p0

    .line 13
    :try_start_0
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setAppContext$cp(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getInstance$cp()Lcom/apple/android/music/playback/SleepTimer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    new-instance v0, Lcom/apple/android/music/playback/SleepTimer;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/playback/SleepTimer;-><init>(Landroid/app/Application;Lkotlin/jvm/internal/g;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lcom/apple/android/music/playback/SleepTimer;->access$connectMediaBrowser(Lcom/apple/android/music/playback/SleepTimer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p0

    .line 35
    goto :goto_2

    .line 36
    :goto_1
    monitor-exit p0

    .line 37
    throw p1

    .line 38
    :cond_1
    :goto_2
    invoke-static {v0}, Lcom/apple/android/music/playback/SleepTimer;->access$setInstance$cp(Lcom/apple/android/music/playback/SleepTimer;)V

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getInstance$cp()Lcom/apple/android/music/playback/SleepTimer;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p0
.end method

.method public final getOnFinishLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getOnFinishLiveData$cp()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getOnPlayerQueueLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getOnPlayerQueueLiveData$cp()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getOnSleepTimerEndedLiveData()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getOnSleepTimerEndedLiveData$cp()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getOnSleepTimerSetLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getOnSleepTimerSetLiveData$cp()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final getOnTickLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/playback/SleepTimer;->access$getOnTickLiveData$cp()Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final setOnFinishLiveData(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setOnFinishLiveData$cp(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setOnPlayerQueueLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setOnPlayerQueueLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setOnSleepTimerEndedLiveData(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setOnSleepTimerEndedLiveData$cp(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setOnSleepTimerSetLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setOnSleepTimerSetLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final setOnTickLiveData(Landroidx/lifecycle/MutableLiveData;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string p0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/android/music/playback/SleepTimer;->access$setOnTickLiveData$cp(Landroidx/lifecycle/MutableLiveData;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

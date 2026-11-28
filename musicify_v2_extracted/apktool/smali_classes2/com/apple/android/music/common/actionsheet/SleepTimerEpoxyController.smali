.class public final Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0014\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;",
        "Lcom/airbnb/epoxy/r;",
        "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;",
        "viewModel",
        "Landroid/content/Context;",
        "context",
        "<init>",
        "(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V",
        "",
        "isSkipEntity",
        "()Z",
        "",
        "buildModels",
        "()V",
        "",
        "Lcom/apple/android/music/common/actionsheet/d0$a;",
        "options",
        "setData",
        "([Lcom/apple/android/music/common/actionsheet/d0$a;)V",
        "Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;",
        "getViewModel",
        "()Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;",
        "Landroid/content/Context;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "sleepTimerOptions",
        "[Lcom/apple/android/music/common/actionsheet/d0$a;",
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


# instance fields
.field private final TAG:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private sleepTimerOptions:[Lcom/apple/android/music/common/actionsheet/d0$a;

.field private final viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "viewModel"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Lcom/airbnb/epoxy/r;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->context:Landroid/content/Context;

    .line 17
    .line 18
    const-string p1, "SleepTimerEpoxyController"

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->TAG:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method

.method public static synthetic a(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p5}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Lcom/apple/android/music/s0;Lcom/airbnb/epoxy/l$a;I)V
    .locals 0

    .line 1
    iget-object p3, p4, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p3, p3, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    new-instance p4, Lcom/apple/android/music/common/actionsheet/Z;

    .line 6
    .line 7
    invoke-direct {p4, p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/Z;-><init>(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p3, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private static final buildModels$lambda$4$lambda$3$lambda$2$lambda$1(Lcom/apple/android/music/common/actionsheet/d0$a;Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;Landroid/view/View;)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/music/playback/SleepTimer;->getCurrentlySelectedOption()Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eq p0, p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p3, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 14
    .line 15
    invoke-virtual {p3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    .line 18
    move-result-object p3

    .line 19
    invoke-virtual {p0, p1, p3}, Lcom/apple/android/music/common/actionsheet/d0$a;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget-object p1, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->TAG:Ljava/lang/String;

    .line 24
    .line 25
    :goto_0
    iget-object p1, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 26
    .line 27
    sget-object p3, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;

    .line 28
    .line 29
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->access$getCLOSE_DIALOG$cp()I

    .line 33
    .line 34
    .line 35
    move-result p3

    .line 36
    invoke-virtual {p1, p3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->postEvent(I)V

    .line 37
    .line 38
    .line 39
    iget-object p1, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->context:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {p1}, Lcom/apple/android/music/metrics/b;->p(Ljava/lang/Object;)LN8/q;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    const-string p3, "getMetricsProvider(...)"

    .line 46
    .line 47
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    iget-object v0, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->context:Landroid/content/Context;

    .line 51
    .line 52
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 53
    .line 54
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 55
    .line 56
    iget-object p2, p2, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 57
    .line 58
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/actionsheet/d0$a;->p(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-interface {p1}, LN8/q;->getMetricPageContext()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    const/4 v5, 0x0

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    const-string v8, "sleepTimer"

    .line 74
    .line 75
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method private final isSkipEntity()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_4

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/16 v3, 0x9

    .line 16
    .line 17
    if-ne v0, v3, :cond_4

    .line 18
    .line 19
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    instance-of v0, p0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    check-cast p0, Lcom/apple/android/music/mediaapi/models/RadioStation;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move-object p0, v3

    .line 34
    :goto_0
    if-eqz p0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    :cond_1
    if-eqz v3, :cond_6

    .line 41
    .line 42
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    const-string p0, "EPISODE"

    .line 52
    .line 53
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getStreamingRadioSubType()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_2

    .line 62
    .line 63
    return v2

    .line 64
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTrackNumber()Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    if-nez p0, :cond_3

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    const/4 v0, -0x1

    .line 76
    if-eq p0, v0, :cond_6

    .line 77
    .line 78
    :goto_1
    return v2

    .line 79
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 80
    .line 81
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    if-eqz v0, :cond_5

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-ne v0, v1, :cond_5

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    if-eqz p0, :cond_6

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const/16 v0, 0x1b

    .line 107
    .line 108
    if-ne p0, v0, :cond_6

    .line 109
    .line 110
    :goto_2
    return v2

    .line 111
    :cond_6
    return v1
.end method


# virtual methods
.method public buildModels()V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    sget-object v2, Lcom/apple/android/music/playback/SleepTimer;->Companion:Lcom/apple/android/music/playback/SleepTimer$Companion;

    .line 4
    .line 5
    sget-object v3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v2, v3}, Lcom/apple/android/music/playback/SleepTimer$Companion;->getInstance(Landroid/app/Application;)Lcom/apple/android/music/playback/SleepTimer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    new-instance v3, Lcom/apple/android/music/t0;

    .line 16
    .line 17
    invoke-direct {v3}, Lcom/apple/android/music/t0;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v4, "timerVal_title"

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 23
    .line 24
    .line 25
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->context:Landroid/content/Context;

    .line 26
    .line 27
    const v5, 0x7f140a21

    .line 28
    .line 29
    .line 30
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v3}, Lcom/airbnb/epoxy/w;->t()V

    .line 35
    .line 36
    .line 37
    iput-object v4, v3, Lcom/apple/android/music/t0;->k:Ljava/lang/String;

    .line 38
    .line 39
    invoke-interface {p0, v3}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 40
    .line 41
    .line 42
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 43
    .line 44
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    if-eqz v3, :cond_0

    .line 49
    .line 50
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    :cond_0
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 62
    .line 63
    .line 64
    :cond_1
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 65
    .line 66
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 76
    .line 77
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_3

    .line 82
    .line 83
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 84
    .line 85
    .line 86
    :cond_3
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 87
    .line 88
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    if-eqz v3, :cond_4

    .line 93
    .line 94
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    goto :goto_0

    .line 103
    :cond_4
    const/4 v3, 0x0

    .line 104
    :goto_0
    if-eqz v3, :cond_6

    .line 105
    .line 106
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 107
    .line 108
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    if-eqz v3, :cond_5

    .line 113
    .line 114
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 115
    .line 116
    .line 117
    move-result v3

    .line 118
    const/4 v4, 0x4

    .line 119
    if-ne v3, v4, :cond_5

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 123
    .line 124
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    if-eqz v3, :cond_6

    .line 129
    .line 130
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    const/4 v4, 0x3

    .line 135
    if-ne v3, v4, :cond_6

    .line 136
    .line 137
    :goto_1
    move v3, v0

    .line 138
    goto :goto_2

    .line 139
    :cond_6
    move v3, v1

    .line 140
    :goto_2
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 141
    .line 142
    invoke-virtual {v4}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    if-eqz v4, :cond_7

    .line 147
    .line 148
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 149
    .line 150
    .line 151
    :cond_7
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 152
    .line 153
    invoke-virtual {v4}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    if-eqz v4, :cond_8

    .line 158
    .line 159
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 160
    .line 161
    .line 162
    :cond_8
    invoke-direct {p0}, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->isSkipEntity()Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    iget-object v5, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 167
    .line 168
    invoke-virtual {v5}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    if-eqz v5, :cond_9

    .line 173
    .line 174
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 175
    .line 176
    .line 177
    :cond_9
    iget-object v5, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->sleepTimerOptions:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 178
    .line 179
    if-eqz v5, :cond_d

    .line 180
    .line 181
    array-length v6, v5

    .line 182
    move v7, v0

    .line 183
    :goto_3
    if-ge v7, v6, :cond_d

    .line 184
    .line 185
    aget-object v8, v5, v7

    .line 186
    .line 187
    if-eqz v3, :cond_a

    .line 188
    .line 189
    sget-object v9, Lcom/apple/android/music/common/actionsheet/d0$a;->END_OF_CONTAINER:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 190
    .line 191
    if-ne v8, v9, :cond_a

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_a
    if-eqz v4, :cond_b

    .line 195
    .line 196
    sget-object v9, Lcom/apple/android/music/common/actionsheet/d0$a;->END_OF_ITEM:Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 197
    .line 198
    if-ne v8, v9, :cond_b

    .line 199
    .line 200
    goto :goto_5

    .line 201
    :cond_b
    new-instance v9, Lcom/apple/android/music/s0;

    .line 202
    .line 203
    invoke-direct {v9}, Lcom/apple/android/music/s0;-><init>()V

    .line 204
    .line 205
    .line 206
    iget-object v10, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 207
    .line 208
    invoke-virtual {v10}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 209
    .line 210
    .line 211
    move-result-object v10

    .line 212
    invoke-virtual {v8, v10}, Lcom/apple/android/music/common/actionsheet/d0$a;->r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v10

    .line 216
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 217
    .line 218
    .line 219
    iput-object v10, v9, Lcom/apple/android/music/s0;->l:Ljava/lang/String;

    .line 220
    .line 221
    iget-object v10, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 222
    .line 223
    invoke-virtual {v10}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->getContainer()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 224
    .line 225
    .line 226
    move-result-object v10

    .line 227
    invoke-virtual {v8, v10}, Lcom/apple/android/music/common/actionsheet/d0$a;->r(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v10

    .line 231
    invoke-virtual {v9, v10}, Lcom/airbnb/epoxy/w;->p(Ljava/lang/CharSequence;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {v2}, Lcom/apple/android/music/playback/SleepTimer;->getCurrentlySelectedOption()Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 235
    .line 236
    .line 237
    move-result-object v10

    .line 238
    if-ne v8, v10, :cond_c

    .line 239
    .line 240
    move v10, v1

    .line 241
    goto :goto_4

    .line 242
    :cond_c
    move v10, v0

    .line 243
    :goto_4
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 244
    .line 245
    .line 246
    iput-boolean v10, v9, Lcom/apple/android/music/s0;->x:Z

    .line 247
    .line 248
    new-instance v10, Lcom/apple/android/music/common/actionsheet/a0;

    .line 249
    .line 250
    invoke-direct {v10, v0, v8, v2, p0}, Lcom/apple/android/music/common/actionsheet/a0;-><init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    invoke-virtual {v9}, Lcom/airbnb/epoxy/w;->t()V

    .line 254
    .line 255
    .line 256
    iput-object v10, v9, Lcom/apple/android/music/s0;->k:Lcom/airbnb/epoxy/b0;

    .line 257
    .line 258
    invoke-interface {p0, v9}, Lcom/airbnb/epoxy/X;->add(Lcom/airbnb/epoxy/w;)V

    .line 259
    .line 260
    .line 261
    :goto_5
    add-int/2addr v7, v1

    .line 262
    goto :goto_3

    .line 263
    :cond_d
    return-void
.end method

.method public final getViewModel()Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->viewModel:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setData([Lcom/apple/android/music/common/actionsheet/d0$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/SleepTimerEpoxyController;->sleepTimerOptions:[Lcom/apple/android/music/common/actionsheet/d0$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

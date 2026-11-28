.class public final Lcom/apple/android/music/common/MainActivityViewModel;
.super Lcom/apple/android/music/common/SystemBarsAwareViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/MainActivityViewModel$a;,
        Lcom/apple/android/music/common/MainActivityViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000u\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008*\u0001\u0010\u0008\u0007\u0018\u0000 G2\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\u000c\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\r\u0010\u000e\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u00060\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00078\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001e\u0010 R\u001d\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u0018\u001a\u0004\u0008#\u0010$R%\u0010\'\u001a\u0010\u0012\u000c\u0012\n &*\u0004\u0018\u00010%0%0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010\u0018\u001a\u0004\u0008(\u0010$R\u001f\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010\u0018\u001a\u0004\u0008+\u0010$R%\u0010,\u001a\u0010\u0012\u000c\u0012\n &*\u0004\u0018\u00010!0!0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010\u0018\u001a\u0004\u0008-\u0010$R%\u0010.\u001a\u0010\u0012\u000c\u0012\n &*\u0004\u0018\u00010)0)0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010\u0018\u001a\u0004\u0008/\u0010$R%\u00100\u001a\u0010\u0012\u000c\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00080\u0010\u0018\u001a\u0004\u00080\u0010$R%\u00101\u001a\u0010\u0012\u000c\u0012\n &*\u0004\u0018\u00010\u00070\u00070\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010\u0018\u001a\u0004\u00081\u0010$R\u001d\u00102\u001a\u0008\u0012\u0004\u0012\u00020%0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00082\u0010\u0018\u001a\u0004\u00083\u0010$R\u001d\u00104\u001a\u0008\u0012\u0004\u0012\u00020%0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00084\u0010\u0018\u001a\u0004\u00085\u0010$R\u001d\u00106\u001a\u0008\u0012\u0004\u0012\u00020%0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00086\u0010\u0018\u001a\u0004\u00087\u0010$R\u001d\u00109\u001a\u0008\u0012\u0004\u0012\u0002080\u00168\u0006\u00a2\u0006\u000c\n\u0004\u00089\u0010\u0018\u001a\u0004\u0008:\u0010$R\u001d\u0010<\u001a\u0008\u0012\u0004\u0012\u00020;0\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008<\u0010\u0018\u001a\u0004\u0008=\u0010$R\u001a\u0010@\u001a\u0008\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u001d\u0010C\u001a\u0008\u0012\u0004\u0012\u00020?0B8\u0006\u00a2\u0006\u000c\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\u00a8\u0006J"
    }
    d2 = {
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "Lcom/apple/android/music/common/SystemBarsAwareViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Landroidx/lifecycle/H;",
        "",
        "condition",
        "",
        "addInitializationCondition",
        "(Landroidx/lifecycle/H;)V",
        "onConsumptionOnlyResolved",
        "()V",
        "requestPlayerSheetCollapse",
        "requestPlayerSheetExpand",
        "com/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1",
        "initializationConditionObserver",
        "Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;",
        "",
        "initializationConditions",
        "Ljava/util/List;",
        "Landroidx/lifecycle/MutableLiveData;",
        "_liveIsConsumptionOnlyResolved",
        "Landroidx/lifecycle/MutableLiveData;",
        "liveIsConsumptionOnlyResolved",
        "Landroidx/lifecycle/H;",
        "getLiveIsConsumptionOnlyResolved",
        "()Landroidx/lifecycle/H;",
        "value",
        "isInitializationComplete",
        "Z",
        "()Z",
        "",
        "actionBarTitleTranslationY",
        "getActionBarTitleTranslationY",
        "()Landroidx/lifecycle/MutableLiveData;",
        "",
        "kotlin.jvm.PlatformType",
        "actionBarTitleColor",
        "getActionBarTitleColor",
        "",
        "actionBarTitle",
        "getActionBarTitle",
        "actionBarMainTitleTextSize",
        "getActionBarMainTitleTextSize",
        "libraryTabName",
        "getLibraryTabName",
        "isTopGradientVisible",
        "isBottomGradientVisible",
        "musicContentContainerGradientsBaseColor",
        "getMusicContentContainerGradientsBaseColor",
        "musicContentContainerTopGradientOverlayColor",
        "getMusicContentContainerTopGradientOverlayColor",
        "musicContentContainerBottomGradientOverlayColor",
        "getMusicContentContainerBottomGradientOverlayColor",
        "LBa/l0;",
        "floatingElementColorScheme",
        "getFloatingElementColorScheme",
        "Lcom/apple/android/music/viewmodel/h;",
        "systemBarAppearance",
        "getSystemBarAppearance",
        "LQj/i0;",
        "Lcom/apple/android/music/common/MainActivityViewModel$b;",
        "mutablePlayerSheetSignalChannel",
        "LQj/i0;",
        "LQj/n0;",
        "playerSheetSignalChannel",
        "LQj/n0;",
        "getPlayerSheetSignalChannel",
        "()LQj/n0;",
        "Companion",
        "a",
        "b",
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

.field public static final Companion:Lcom/apple/android/music/common/MainActivityViewModel$a;

.field private static final TAG:Ljava/lang/String; = "MainActivityViewModel"


# instance fields
.field private final _liveIsConsumptionOnlyResolved:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final actionBarMainTitleTextSize:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final actionBarTitle:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final actionBarTitleColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final actionBarTitleTranslationY:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private final floatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LBa/l0;",
            ">;"
        }
    .end annotation
.end field

.field private final initializationConditionObserver:Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;

.field private final initializationConditions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;>;"
        }
    .end annotation
.end field

.field private final isBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private isInitializationComplete:Z

.field private final isTopGradientVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final libraryTabName:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final liveIsConsumptionOnlyResolved:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final musicContentContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final musicContentContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final musicContentContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final mutablePlayerSheetSignalChannel:LQj/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/i0<",
            "Lcom/apple/android/music/common/MainActivityViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final playerSheetSignalChannel:LQj/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LQj/n0<",
            "Lcom/apple/android/music/common/MainActivityViewModel$b;",
            ">;"
        }
    .end annotation
.end field

.field private final systemBarAppearance:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/viewmodel/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/common/MainActivityViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/common/MainActivityViewModel;->Companion:Lcom/apple/android/music/common/MainActivityViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 4

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;-><init>(Lcom/apple/android/music/common/MainActivityViewModel;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditionObserver:Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;

    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroidx/lifecycle/H;

    .line 36
    .line 37
    iget-object v3, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditionObserver:Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditions:Ljava/util/List;

    .line 44
    .line 45
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 48
    .line 49
    .line 50
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->_liveIsConsumptionOnlyResolved:Landroidx/lifecycle/MutableLiveData;

    .line 51
    .line 52
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->liveIsConsumptionOnlyResolved:Landroidx/lifecycle/H;

    .line 53
    .line 54
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 55
    .line 56
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitleTranslationY:Landroidx/lifecycle/MutableLiveData;

    .line 60
    .line 61
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    const v2, 0x7f06010f

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroid/content/Context;->getColor(I)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v0, v1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitleColor:Landroidx/lifecycle/MutableLiveData;

    .line 82
    .line 83
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 84
    .line 85
    invoke-direct {v0}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitle:Landroidx/lifecycle/MutableLiveData;

    .line 89
    .line 90
    new-instance v0, Landroidx/lifecycle/MutableLiveData;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const v1, 0x7f0705e6

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-direct {v0, p1}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    iput-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarMainTitleTextSize:Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 117
    .line 118
    sget-object v0, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->libraryTabName:Landroidx/lifecycle/MutableLiveData;

    .line 128
    .line 129
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 130
    .line 131
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isTopGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 137
    .line 138
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 139
    .line 140
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 144
    .line 145
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 146
    .line 147
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 148
    .line 149
    .line 150
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;

    .line 151
    .line 152
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 153
    .line 154
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 155
    .line 156
    .line 157
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 158
    .line 159
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 160
    .line 161
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 162
    .line 163
    .line 164
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 165
    .line 166
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 167
    .line 168
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 169
    .line 170
    .line 171
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->floatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;

    .line 172
    .line 173
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 174
    .line 175
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 176
    .line 177
    .line 178
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->systemBarAppearance:Landroidx/lifecycle/MutableLiveData;

    .line 179
    .line 180
    const/4 p1, 0x0

    .line 181
    const/4 v0, 0x0

    .line 182
    const/4 v1, 0x7

    .line 183
    invoke-static {p1, p1, v0, v1}, LQj/q0;->b(IILPj/a;I)LQj/o0;

    .line 184
    .line 185
    .line 186
    move-result-object p1

    .line 187
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->mutablePlayerSheetSignalChannel:LQj/i0;

    .line 188
    .line 189
    invoke-static {p1}, Lcom/apple/android/music/library3/Q0;->e(LQj/o0;)LQj/k0;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->playerSheetSignalChannel:LQj/n0;

    .line 194
    .line 195
    return-void
.end method

.method public static final synthetic access$getInitializationConditions$p(Lcom/apple/android/music/common/MainActivityViewModel;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMutablePlayerSheetSignalChannel$p(Lcom/apple/android/music/common/MainActivityViewModel;)LQj/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->mutablePlayerSheetSignalChannel:LQj/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$setInitializationComplete$p(Lcom/apple/android/music/common/MainActivityViewModel;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isInitializationComplete:Z

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public final addInitializationCondition(Landroidx/lifecycle/H;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "condition"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditionObserver:Lcom/apple/android/music/common/MainActivityViewModel$initializationConditionObserver$1;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroidx/lifecycle/H;->observeForever(Landroidx/lifecycle/K;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->initializationConditions:Ljava/util/List;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final getActionBarMainTitleTextSize()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarMainTitleTextSize:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActionBarTitle()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitle:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActionBarTitleColor()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitleColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActionBarTitleTranslationY()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->actionBarTitleTranslationY:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFloatingElementColorScheme()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "LBa/l0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->floatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLibraryTabName()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->libraryTabName:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLiveIsConsumptionOnlyResolved()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->liveIsConsumptionOnlyResolved:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusicContentContainerBottomGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusicContentContainerGradientsBaseColor()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMusicContentContainerTopGradientOverlayColor()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->musicContentContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlayerSheetSignalChannel()LQj/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LQj/n0<",
            "Lcom/apple/android/music/common/MainActivityViewModel$b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->playerSheetSignalChannel:LQj/n0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSystemBarAppearance()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/viewmodel/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->systemBarAppearance:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isBottomGradientVisible()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isInitializationComplete()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isInitializationComplete:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isTopGradientVisible()Landroidx/lifecycle/MutableLiveData;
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
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->isTopGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final onConsumptionOnlyResolved()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/MainActivityViewModel;->_liveIsConsumptionOnlyResolved:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final requestPlayerSheetCollapse()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/MainActivityViewModel$c;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/MainActivityViewModel$c;-><init>(Lcom/apple/android/music/common/MainActivityViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final requestPlayerSheetExpand()V
    .locals 3

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/apple/android/music/common/MainActivityViewModel$d;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p0, v2}, Lcom/apple/android/music/common/MainActivityViewModel$d;-><init>(Lcom/apple/android/music/common/MainActivityViewModel;Lkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x3

    .line 12
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 13
    .line 14
    .line 15
    return-void
.end method

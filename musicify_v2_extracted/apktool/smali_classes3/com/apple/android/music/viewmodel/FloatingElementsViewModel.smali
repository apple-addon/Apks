.class public final Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0018\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\u000c\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u000f\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00082\u0008\u0008\u0001\u0010\u0010\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0014\u0010\u0012J\u0015\u0010\u0017\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00082\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u001d\u00a2\u0006\u0004\u0008\u001f\u0010 R\u001a\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u001d\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008%\u0010\'R\u001a\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010#R\u001d\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010&\u001a\u0004\u0008)\u0010\'R\u001a\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00060!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010#R\u001d\u0010+\u001a\u0008\u0012\u0004\u0012\u00020\u00060$8\u0006\u00a2\u0006\u000c\n\u0004\u0008+\u0010&\u001a\u0004\u0008+\u0010\'R\"\u0010-\u001a\u0010\u0012\u000c\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010#R\u001d\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\r0$8\u0006\u00a2\u0006\u000c\n\u0004\u0008.\u0010&\u001a\u0004\u0008/\u0010\'R\"\u00100\u001a\u0010\u0012\u000c\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u0010#R\u001d\u00101\u001a\u0008\u0012\u0004\u0012\u00020\r0$8\u0006\u00a2\u0006\u000c\n\u0004\u00081\u0010&\u001a\u0004\u00082\u0010\'R\"\u00103\u001a\u0010\u0012\u000c\u0012\n ,*\u0004\u0018\u00010\r0\r0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010#R\u001d\u00104\u001a\u0008\u0012\u0004\u0012\u00020\r0$8\u0006\u00a2\u0006\u000c\n\u0004\u00084\u0010&\u001a\u0004\u00085\u0010\'R\"\u00106\u001a\u0010\u0012\u000c\u0012\n ,*\u0004\u0018\u00010\u00150\u00150!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u0010#R\u001d\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u00150$8\u0006\u00a2\u0006\u000c\n\u0004\u00087\u0010&\u001a\u0004\u00088\u0010\'R\"\u00109\u001a\u0010\u0012\u000c\u0012\n ,*\u0004\u0018\u00010\u00190\u00190!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010#R\u001d\u0010:\u001a\u0008\u0012\u0004\u0012\u00020\u00190$8\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010&\u001a\u0004\u0008;\u0010\'\u00a8\u0006<"
    }
    d2 = {
        "Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "",
        "isVisible",
        "",
        "setPageTitleVisible",
        "(Z)V",
        "setTopGradientVisible",
        "setBottomGradientVisible",
        "",
        "getDefaultGradientBaseColor",
        "()I",
        "bgColor",
        "setContainerGradientsBaseColor",
        "(I)V",
        "setContainerTopGradientOverlayColor",
        "setContainerBottomGradientOverlayColor",
        "LBa/l0;",
        "colorScheme",
        "setFloatingElementColorScheme",
        "(LBa/l0;)V",
        "Lcom/apple/android/music/viewmodel/h;",
        "appearance",
        "setSystemBarAppearance",
        "(Lcom/apple/android/music/viewmodel/h;)V",
        "Lm7/c;",
        "scheme",
        "propagate",
        "(Lm7/c;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "livePageTitleVisible",
        "Landroidx/lifecycle/MutableLiveData;",
        "Landroidx/lifecycle/H;",
        "isPageTitleVisible",
        "Landroidx/lifecycle/H;",
        "()Landroidx/lifecycle/H;",
        "liveTopGradientVisible",
        "isTopGradientVisible",
        "liveBottomGradientVisible",
        "isBottomGradientVisible",
        "kotlin.jvm.PlatformType",
        "liveContainerGradientsBaseColor",
        "containerGradientsBaseColor",
        "getContainerGradientsBaseColor",
        "liveContainerTopGradientOverlayColor",
        "containerTopGradientOverlayColor",
        "getContainerTopGradientOverlayColor",
        "liveContainerBottomGradientOverlayColor",
        "containerBottomGradientOverlayColor",
        "getContainerBottomGradientOverlayColor",
        "liveFloatingElementColorScheme",
        "floatingElementColorScheme",
        "getFloatingElementColorScheme",
        "liveSystemBarAppearance",
        "systemBarAppearance",
        "getSystemBarAppearance",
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
.field private final containerBottomGradientOverlayColor:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final containerGradientsBaseColor:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final containerTopGradientOverlayColor:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final floatingElementColorScheme:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "LBa/l0;",
            ">;"
        }
    .end annotation
.end field

.field private final isBottomGradientVisible:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isPageTitleVisible:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final isTopGradientVisible:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final liveBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final liveContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final liveContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final liveContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final liveFloatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "LBa/l0;",
            ">;"
        }
    .end annotation
.end field

.field private final livePageTitleVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final liveSystemBarAppearance:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/viewmodel/h;",
            ">;"
        }
    .end annotation
.end field

.field private final liveTopGradientVisible:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final systemBarAppearance:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/viewmodel/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 10
    .line 11
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->livePageTitleVisible:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isPageTitleVisible:Landroidx/lifecycle/H;

    .line 17
    .line 18
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 19
    .line 20
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveTopGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isTopGradientVisible:Landroidx/lifecycle/H;

    .line 28
    .line 29
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 30
    .line 31
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isBottomGradientVisible:Landroidx/lifecycle/H;

    .line 37
    .line 38
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->getDefaultGradientBaseColor()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;

    .line 52
    .line 53
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerGradientsBaseColor:Landroidx/lifecycle/H;

    .line 54
    .line 55
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 56
    .line 57
    const/4 v0, 0x0

    .line 58
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 66
    .line 67
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerTopGradientOverlayColor:Landroidx/lifecycle/H;

    .line 68
    .line 69
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 70
    .line 71
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerBottomGradientOverlayColor:Landroidx/lifecycle/H;

    .line 77
    .line 78
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 79
    .line 80
    sget-object v0, LBa/l0;->c:LBa/l0;

    .line 81
    .line 82
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveFloatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;

    .line 86
    .line 87
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->floatingElementColorScheme:Landroidx/lifecycle/H;

    .line 88
    .line 89
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 90
    .line 91
    sget-object v0, Lcom/apple/android/music/viewmodel/h;->AUTO:Lcom/apple/android/music/viewmodel/h;

    .line 92
    .line 93
    invoke-direct {p1, v0}, Landroidx/lifecycle/MutableLiveData;-><init>(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveSystemBarAppearance:Landroidx/lifecycle/MutableLiveData;

    .line 97
    .line 98
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->systemBarAppearance:Landroidx/lifecycle/H;

    .line 99
    .line 100
    return-void
.end method

.method public static synthetic a(Lm7/c;)I
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->propagate$lambda$0(Lm7/c;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final propagate$lambda$0(Lm7/c;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lm7/c;->b()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final getContainerBottomGradientOverlayColor()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerBottomGradientOverlayColor:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContainerGradientsBaseColor()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerGradientsBaseColor:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getContainerTopGradientOverlayColor()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->containerTopGradientOverlayColor:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDefaultGradientBaseColor()I
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/music/U;->a()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f060031

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final getFloatingElementColorScheme()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "LBa/l0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->floatingElementColorScheme:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSystemBarAppearance()Landroidx/lifecycle/H;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/viewmodel/h;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->systemBarAppearance:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isBottomGradientVisible()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isBottomGradientVisible:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPageTitleVisible()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isPageTitleVisible:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isTopGradientVisible()Landroidx/lifecycle/H;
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
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->isTopGradientVisible:Landroidx/lifecycle/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final propagate(Lm7/c;)V
    .locals 4

    .line 1
    const-string v0, "scheme"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lm7/c;->b()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setContainerGradientsBaseColor(I)V

    .line 11
    .line 12
    .line 13
    new-instance v0, LBa/l0;

    .line 14
    .line 15
    invoke-virtual {p1}, Lm7/c;->d()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    new-instance v2, LI/A0;

    .line 20
    .line 21
    const/16 v3, 0xd

    .line 22
    .line 23
    invoke-direct {v2, p1, v3}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v2, v1}, LBa/l0;-><init>(Loi/a;Z)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setFloatingElementColorScheme(LBa/l0;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lm7/c;->d()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->DARK:Lcom/apple/android/music/viewmodel/h;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    sget-object p1, Lcom/apple/android/music/viewmodel/h;->LIGHT:Lcom/apple/android/music/viewmodel/h;

    .line 42
    .line 43
    :goto_0
    invoke-virtual {p0, p1}, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final setBottomGradientVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveBottomGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setContainerBottomGradientOverlayColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerBottomGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setContainerGradientsBaseColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerGradientsBaseColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setContainerTopGradientOverlayColor(I)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveContainerTopGradientOverlayColor:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setFloatingElementColorScheme(LBa/l0;)V
    .locals 1

    .line 1
    const-string v0, "colorScheme"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveFloatingElementColorScheme:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setPageTitleVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->livePageTitleVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final setSystemBarAppearance(Lcom/apple/android/music/viewmodel/h;)V
    .locals 1

    .line 1
    const-string v0, "appearance"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveSystemBarAppearance:Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final setTopGradientVisible(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;->liveTopGradientVisible:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

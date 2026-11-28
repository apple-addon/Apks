.class public final Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"

# interfaces
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0008\u0005*\u00015\u0008\u0007\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00162\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u0004R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008*\u0010+R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00080\u00101R\u0014\u00103\u001a\u0002028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107\u00a8\u00069"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;",
        "Lcom/google/android/material/bottomsheet/c;",
        "Lia/a$c;",
        "<init>",
        "()V",
        "",
        "updateCastInfo",
        "LJ4/x;",
        "browser",
        "updateMediaInfo",
        "(LJ4/x;)V",
        "updateSkipForwardButton",
        "",
        "playWhenReady",
        "updatePlayPauseButton",
        "(Z)V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "Landroid/app/Dialog;",
        "onCreateDialog",
        "(Landroid/os/Bundle;)Landroid/app/Dialog;",
        "",
        "getTheme",
        "()I",
        "onDestroyView",
        "Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel$delegate",
        "Lai/k;",
        "getMainViewModel",
        "()Lcom/apple/android/music/common/MainActivityViewModel;",
        "mainViewModel",
        "Lq8/C1;",
        "binding",
        "Lq8/C1;",
        "Lce/e;",
        "castSession",
        "Lce/e;",
        "LNj/G;",
        "workScope",
        "LNj/G;",
        "Lz3/F$c;",
        "mediaBrowserListener",
        "Lz3/F$c;",
        "com/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1",
        "castVolumeListener",
        "Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;",
        "Companion",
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

.field public static final Companion:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private binding:Lq8/C1;

.field private castSession:Lce/e;

.field private final castVolumeListener:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

.field private final mainViewModel$delegate:Lai/k;

.field private final mediaBrowserListener:Lz3/F$c;

.field private final workScope:LNj/G;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->$stable:I

    .line 12
    .line 13
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    const-class v1, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->TAG:Ljava/lang/String;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$1;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$1;-><init>(Landroidx/fragment/app/o;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$2;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v2, v3, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$2;-><init>(Loi/a;Landroidx/fragment/app/o;)V

    .line 21
    .line 22
    .line 23
    new-instance v3, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$3;

    .line 24
    .line 25
    invoke-direct {v3, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$activityViewModels$default$3;-><init>(Landroidx/fragment/app/o;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->mainViewModel$delegate:Lai/k;

    .line 33
    .line 34
    invoke-static {}, LGj/p;->c()LNj/L0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 39
    .line 40
    sget-object v1, LXj/b;->b:LXj/b;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 43
    .line 44
    .line 45
    sget-object v1, LXj/j;->b:LXj/j;

    .line 46
    .line 47
    const-string v2, "CastControllerDialogFragment"

    .line 48
    .line 49
    const/4 v3, 0x1

    .line 50
    invoke-virtual {v1, v3, v2}, LXj/j;->v0(ILjava/lang/String;)LNj/C;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-static {v0, v1}, Lei/e$a$a;->c(Lei/e$a;Lei/e;)Lei/e;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    sget-object v1, LNj/D$a;->a:LNj/D$a;

    .line 59
    .line 60
    new-instance v2, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$CoroutineExceptionHandler$1;

    .line 61
    .line 62
    invoke-direct {v2, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$special$$inlined$CoroutineExceptionHandler$1;-><init>(LNj/D$a;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v2}, Lei/e;->plus(Lei/e;)Lei/e;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->workScope:LNj/G;

    .line 74
    .line 75
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;

    .line 76
    .line 77
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$mediaBrowserListener$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 78
    .line 79
    .line 80
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->mediaBrowserListener:Lz3/F$c;

    .line 81
    .line 82
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 83
    .line 84
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castVolumeListener:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 88
    .line 89
    return-void
.end method

.method public static final synthetic access$getCastSession$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lce/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getCastVolumeListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castVolumeListener:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getMediaBrowserListener$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)Lz3/F$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->mediaBrowserListener:Lz3/F$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setCastSession$p(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lce/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$updateCastInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->updateCastInfo()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$updateMediaInfo(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;LJ4/x;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->updateMediaInfo(LJ4/x;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$updatePlayPauseButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->updatePlayPauseButton(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$updateSkipForwardButton(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->updateSkipForwardButton()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->onViewCreated$lambda$2(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->onViewCreated$lambda$5(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->onViewCreated$lambda$7(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic g1(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->onViewCreated$lambda$4(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->mainViewModel$delegate:Lai/k;

    .line 2
    .line 3
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method private static final onViewCreated$lambda$2(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/B;->w()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private static final onViewCreated$lambda$4(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/B;->getPlayWhenReady()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, LJ4/B;->pause()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, LJ4/B;->play()V

    .line 18
    .line 19
    .line 20
    :cond_1
    return-void
.end method

.method private static final onViewCreated$lambda$5(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/B;->I()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method private static final onViewCreated$lambda$7(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_3

    .line 6
    .line 7
    sget-object v0, Lca/a;->b:Lca/a;

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    const-class v0, Lca/a;

    .line 12
    .line 13
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    sget-object v1, Lca/a;->b:Lca/a;

    .line 21
    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    new-instance v1, Lca/a;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string v2, "getApplicationContext(...)"

    .line 31
    .line 32
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, p1}, Lca/a;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    sput-object v1, Lca/a;->b:Lca/a;

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    monitor-exit v0

    .line 46
    goto :goto_2

    .line 47
    :goto_1
    monitor-exit v0

    .line 48
    throw p0

    .line 49
    :cond_1
    :goto_2
    sget-object p1, Lca/a;->b:Lca/a;

    .line 50
    .line 51
    if-eqz p1, :cond_2

    .line 52
    .line 53
    iget-object p1, p1, Lca/a;->a:Lcom/apple/android/music/player/mediarouter/cast/CastManager;

    .line 54
    .line 55
    const/4 v0, 0x2

    .line 56
    invoke-virtual {p1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->unselectRoute(I)V

    .line 57
    .line 58
    .line 59
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_2
    const-string p0, "instance"

    .line 68
    .line 69
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const/4 p0, 0x0

    .line 73
    throw p0

    .line 74
    :cond_3
    return-void
.end method

.method private final updateCastInfo()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lce/e;->j()Lcom/google/android/gms/cast/CastDevice;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lcom/google/android/gms/cast/CastDevice;->d:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const-string v0, ""

    .line 16
    .line 17
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    iget-object v1, v1, Lq8/C1;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 22
    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 29
    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Lce/e;->l()D

    .line 33
    .line 34
    .line 35
    move-result-wide v0

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 37
    .line 38
    if-eqz p0, :cond_3

    .line 39
    .line 40
    iget-object p0, p0, Lq8/C1;->f0:Landroid/widget/SeekBar;

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    const/16 v2, 0x14

    .line 45
    .line 46
    int-to-double v2, v2

    .line 47
    mul-double/2addr v0, v2

    .line 48
    invoke-static {v0, v1}, Lqi/a;->a(D)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-virtual {p0, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 53
    .line 54
    .line 55
    :cond_3
    return-void
.end method

.method private final updateMediaInfo(LJ4/x;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, LJ4/B;->i0()Lz3/y;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "getMediaMetadata(...)"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f140b78

    .line 11
    .line 12
    .line 13
    iget-object v1, p1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 25
    .line 26
    if-eqz v2, :cond_2

    .line 27
    .line 28
    iget-object v2, v2, Lq8/C1;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 37
    .line 38
    if-eqz v1, :cond_2

    .line 39
    .line 40
    iget-object v1, v1, Lq8/C1;->e0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 41
    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_1
    iget-object v1, p1, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 48
    .line 49
    if-eqz v1, :cond_4

    .line 50
    .line 51
    invoke-static {v1}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 59
    .line 60
    if-eqz v0, :cond_5

    .line 61
    .line 62
    iget-object v0, v0, Lq8/C1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    if-eqz v0, :cond_5

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :cond_4
    :goto_2
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 71
    .line 72
    if-eqz v1, :cond_5

    .line 73
    .line 74
    iget-object v1, v1, Lq8/C1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 75
    .line 76
    if-eqz v1, :cond_5

    .line 77
    .line 78
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 79
    .line 80
    .line 81
    :cond_5
    :goto_3
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 82
    .line 83
    if-eqz v0, :cond_6

    .line 84
    .line 85
    iget-object v0, v0, Lq8/C1;->X:Landroid/widget/ImageView;

    .line 86
    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->workScope:LNj/G;

    .line 90
    .line 91
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$updateMediaInfo$1$1;

    .line 92
    .line 93
    const/4 v2, 0x0

    .line 94
    invoke-direct {v1, p1, v0, v2}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$updateMediaInfo$1$1;-><init>(Lz3/y;Landroid/widget/ImageView;Lkotlin/coroutines/Continuation;)V

    .line 95
    .line 96
    .line 97
    const/4 p1, 0x3

    .line 98
    invoke-static {p0, v2, v2, v1, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 99
    .line 100
    .line 101
    :cond_6
    return-void
.end method

.method private final updatePlayPauseButton(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lq8/C1;->b0:Landroid/widget/ImageView;

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const p1, 0x7f080614

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const p1, 0x7f080615

    .line 16
    .line 17
    .line 18
    :goto_0
    invoke-virtual {p0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 19
    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method private final updateSkipForwardButton()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Lq8/C1;->d0:Landroid/widget/ImageView;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, LJ4/B;->B()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method


# virtual methods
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

.method public getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f15001e

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 1

    .line 1
    invoke-super {p0, p1}, Lcom/google/android/material/bottomsheet/c;->onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string p1, "onCreateDialog(...)"

    .line 6
    .line 7
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    instance-of p1, p0, Lcom/google/android/material/bottomsheet/b;

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    move-object p1, p0

    .line 15
    check-cast p1, Lcom/google/android/material/bottomsheet/b;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object v0, p1, Lcom/google/android/material/bottomsheet/b;->f:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/google/android/material/bottomsheet/b;->e()V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object p1, p1, Lcom/google/android/material/bottomsheet/b;->f:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    const/4 v0, 0x3

    .line 33
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->M(I)V

    .line 34
    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->l0:Z

    .line 38
    .line 39
    :cond_2
    return-object p0
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d0164

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/C1;

    .line 17
    .line 18
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    invoke-virtual {p1, p2}, Lq8/C1;->o0(Landroidx/lifecycle/H;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 30
    .line 31
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 32
    .line 33
    return-object p0
.end method

.method public onDestroyView()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castVolumeListener:Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$castVolumeListener$1;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lce/e;->m(Lbe/e$c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->castSession:Lce/e;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->getMediaBrowser()LJ4/x;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->mediaBrowserListener:Lz3/F$c;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, LJ4/B;->m(Lz3/F$c;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->workScope:LNj/G;

    .line 25
    .line 26
    invoke-static {v1, v0}, LNj/H;->d(LNj/G;Ljava/util/concurrent/CancellationException;)V

    .line 27
    .line 28
    .line 29
    invoke-super {p0}, Landroidx/fragment/app/DialogFragment;->onDestroyView()V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 33
    .line 34
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p1, Lq8/C1;->f0:Landroid/widget/SeekBar;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/16 p2, 0x14

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 23
    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object p1, p1, Lq8/C1;->c0:Landroid/widget/ImageView;

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    new-instance p2, La7/h;

    .line 31
    .line 32
    const/4 v0, 0x2

    .line 33
    invoke-direct {p2, p0, v0}, La7/h;-><init>(Landroidx/fragment/app/o;I)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    iget-object p1, p1, Lq8/C1;->b0:Landroid/widget/ImageView;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    new-instance p2, La7/i;

    .line 48
    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-direct {p2, p0, v0}, La7/i;-><init>(Landroidx/fragment/app/o;I)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    iget-object p1, p1, Lq8/C1;->d0:Landroid/widget/ImageView;

    .line 61
    .line 62
    if-eqz p1, :cond_3

    .line 63
    .line 64
    new-instance p2, Lcom/apple/android/music/commerce/fragments/W;

    .line 65
    .line 66
    const/4 v0, 0x1

    .line 67
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/commerce/fragments/W;-><init>(Landroidx/fragment/app/DialogFragment;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 74
    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    iget-object p1, p1, Lq8/C1;->a0:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 78
    .line 79
    if-eqz p1, :cond_4

    .line 80
    .line 81
    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/a;

    .line 82
    .line 83
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/mediarouter/cast/a;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 87
    .line 88
    .line 89
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string p2, "getViewLifecycleOwner(...)"

    .line 94
    .line 95
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5;

    .line 103
    .line 104
    const/4 v0, 0x0

    .line 105
    invoke-direct {p2, p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$5;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;Lkotlin/coroutines/Continuation;)V

    .line 106
    .line 107
    .line 108
    const/4 v1, 0x3

    .line 109
    invoke-static {p1, v0, v0, p2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 110
    .line 111
    .line 112
    iget-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;->binding:Lq8/C1;

    .line 113
    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    iget-object p1, p1, Lq8/C1;->f0:Landroid/widget/SeekBar;

    .line 117
    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    new-instance p2, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6;

    .line 121
    .line 122
    invoke-direct {p2, p0}, Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment$onViewCreated$6;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastControllerDialogFragment;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, p2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 126
    .line 127
    .line 128
    :cond_5
    return-void
.end method

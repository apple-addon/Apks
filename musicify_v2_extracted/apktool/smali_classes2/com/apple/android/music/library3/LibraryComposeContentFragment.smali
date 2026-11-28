.class public Lcom/apple/android/music/library3/LibraryComposeContentFragment;
.super LYb/i;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/library2/J;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/library3/LibraryComposeContentFragment$l;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006+\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0008\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0015\u001a\u0004\u0018\u00010\u00148\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001c\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001d\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001e\u001a\u00020\u00078\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010!\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\"\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010#\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010$\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010%\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002\u00b2\u0006\u0012\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020&0\u00118\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
        "LYb/i;",
        "Lcom/apple/android/music/library2/J;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/common/ActivityViewModel;",
        "activityViewModel",
        "",
        "isSubscriberEnabled",
        "Lcom/apple/android/music/library3/H;",
        "libraryLoadingError",
        "Lcom/apple/android/music/library3/G;",
        "showLibraryLoader",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "pinItems",
        "recentItemsList",
        "",
        "Lcom/apple/android/music/library/model/LibrarySections;",
        "headerSectionsList",
        "Lcom/apple/android/music/library2/a;",
        "bannerProgress",
        "LQ7/e;",
        "actionBanner",
        "Lcom/apple/android/music/library2/I;",
        "titles",
        "Lcom/apple/android/music/library/model/LibraryState;",
        "libraryState",
        "isEditPinsMode",
        "isLibraryPinsTooltipAlreadyDismissed",
        "isRefreshing",
        "",
        "pinItemMovePositionOffset",
        "isRefreshingWorkaround",
        "showBottomMenu",
        "isLibraryCreated",
        "isLibraryReady",
        "isOverlapWithNavTabs",
        "LBa/C$d;",
        "builder",
        "libraryPins",
        "Lcom/apple/android/music/common/BaseViewModel;",
        "baseViewModel",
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
.field public static final synthetic U:I


# instance fields
.field public final H:Lcom/apple/android/music/common/B;

.field public L:LNj/J0;

.field public M:Lcom/apple/android/music/common/t0;

.field public Q:LNj/J0;

.field public T:Lh9/a;

.field public a:LNj/r0;

.field public b:LNj/r0;

.field public c:LNj/r0;

.field public d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

.field public e:Z

.field public final f:Landroidx/lifecycle/d0;

.field public final g:Landroidx/lifecycle/d0;

.field public final h:Landroidx/lifecycle/d0;

.field public j:Lcom/apple/android/music/library3/h;

.field public k:Landroidx/lifecycle/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/K<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public l:Lcom/apple/android/music/library3/l;

.field public x:LNj/J0;

.field public y:LNj/J0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$A;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$A;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$B;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$B;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/library3/LibraryComposeContentFragment$C;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$C;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->f:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    const-class v1, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$D;

    .line 40
    .line 41
    invoke-direct {v2, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$D;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$E;

    .line 45
    .line 46
    invoke-direct {v3, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$E;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, Lcom/apple/android/music/library3/LibraryComposeContentFragment$F;

    .line 50
    .line 51
    invoke-direct {v4, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$F;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->g:Landroidx/lifecycle/d0;

    .line 59
    .line 60
    const-class v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    new-instance v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$G;

    .line 67
    .line 68
    invoke-direct {v1, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$G;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 69
    .line 70
    .line 71
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$H;

    .line 72
    .line 73
    invoke-direct {v2, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$H;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 74
    .line 75
    .line 76
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$I;

    .line 77
    .line 78
    invoke-direct {v3, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$I;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 79
    .line 80
    .line 81
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    iput-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->h:Landroidx/lifecycle/d0;

    .line 86
    .line 87
    new-instance v0, Lcom/apple/android/music/common/B;

    .line 88
    .line 89
    invoke-direct {v0}, Lcom/apple/android/music/common/B;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->H:Lcom/apple/android/music/common/B;

    .line 93
    .line 94
    return-void
.end method

.method public static t1(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    const-string v0, "menuItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public static u1(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public final A1()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/library2/I;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/16 v6, 0x8

    .line 22
    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v2, 0x1

    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged$default(Lcom/apple/android/music/library2/LibraryViewModel;ZZZZILjava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public B1()Ljava/lang/String;
    .locals 1

    .line 1
    const v0, 0x7f140861

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    const-string v0, "getString(...)"

    .line 9
    .line 10
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public C1(LQ7/e;)Z
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p1, LQ7/e;->a:LQ7/e$a;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    :goto_0
    if-nez p0, :cond_1

    .line 8
    .line 9
    const/4 p0, -0x1

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    sget-object p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$l;->c:[I

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    aget p0, p1, p0

    .line 18
    .line 19
    :goto_1
    const/4 p1, 0x1

    .line 20
    if-eq p0, p1, :cond_2

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq p0, v0, :cond_2

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    if-eq p0, v0, :cond_2

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    if-eq p0, v0, :cond_2

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    return p0

    .line 33
    :cond_2
    return p1
.end method

.method public final D1()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-eqz p0, :cond_1

    .line 14
    .line 15
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$c;

    .line 16
    .line 17
    invoke-direct {v0}, Lcom/apple/android/music/commerce/fragments/b$c;-><init>()V

    .line 18
    .line 19
    .line 20
    const v1, 0x7f14060c

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 28
    .line 29
    const v1, 0x7f14060b

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final E1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isFragmentFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->i0()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y:LNj/J0;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 16
    .line 17
    const-string v2, "Refreshing Library content; cancel the previous wait task"

    .line 18
    .line 19
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v1, "getViewLifecycleOwner(...)"

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-instance v1, Lcom/apple/android/music/library3/D;

    .line 39
    .line 40
    const/4 v2, 0x2

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-direct {v1, v2, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 43
    .line 44
    .line 45
    const/4 v2, 0x3

    .line 46
    invoke-static {v0, v3, v3, v1, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, LS/M0;

    .line 51
    .line 52
    const/16 v2, 0xa

    .line 53
    .line 54
    invoke-direct {v1, p0, v2}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y:LNj/J0;

    .line 61
    .line 62
    return-void
.end method

.method public final F()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "Showing MediaLibrary content now. No longer need to observe initial library state for progress bars."

    .line 6
    .line 7
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setToolbarCollapseViewVisible(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->removeErrorPage()V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x:LNj/J0;

    .line 18
    .line 19
    if-nez v1, :cond_3

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {p0, v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->showLoader(Z)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x:LNj/J0;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    new-instance v2, Ljava/util/concurrent/CancellationException;

    .line 30
    .line 31
    const-string v3, "Reloading Library content; cancel the previous wait task"

    .line 32
    .line 33
    invoke-direct {v2, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1, v2}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const-string v2, "getViewLifecycleOwner(...)"

    .line 44
    .line 45
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Lcom/apple/android/music/library3/w;

    .line 53
    .line 54
    const/4 v3, 0x2

    .line 55
    const/4 v4, 0x0

    .line 56
    invoke-direct {v2, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 57
    .line 58
    .line 59
    const/4 v3, 0x3

    .line 60
    invoke-static {v1, v4, v4, v2, v3}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v2, LCk/W;

    .line 65
    .line 66
    const/4 v3, 0x2

    .line 67
    invoke-direct {v2, p0, v3}, LCk/W;-><init>(Ljava/lang/Object;I)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v1, v2}, LNj/x0;->G(Loi/l;)LNj/a0;

    .line 71
    .line 72
    .line 73
    iput-object v1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x:LNj/J0;

    .line 74
    .line 75
    invoke-static {}, LA/b;->g()Z

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    if-eqz v1, :cond_3

    .line 80
    .line 81
    sget-object v1, LQb/a;->a:LQb/a;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-static {}, LQb/a;->h()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_3

    .line 91
    .line 92
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->j:Lcom/apple/android/music/library3/h;

    .line 96
    .line 97
    if-eqz v0, :cond_2

    .line 98
    .line 99
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 139
    .line 140
    .line 141
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k:Landroidx/lifecycle/K;

    .line 142
    .line 143
    if-eqz v0, :cond_3

    .line 144
    .line 145
    :try_start_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getShowLibraryBottomSheetEditMenuLiveResult()Landroidx/lifecycle/H;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :catch_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getShowLibraryBottomSheetEditMenuLiveResult()Landroidx/lifecycle/H;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getShowLibraryBottomSheetEditMenuLiveResult()Landroidx/lifecycle/H;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 181
    .line 182
    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v1, v2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 185
    .line 186
    .line 187
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 188
    .line 189
    .line 190
    return-void
.end method

.method public final H0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->c:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-object p0
.end method

.method public final K0(ILjava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/library3/G;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p1, p2, v1, p3}, Lcom/apple/android/music/library3/G;-><init>(ILjava/lang/String;ZZ)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoaderDataChanged(Lcom/apple/android/music/library3/G;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final P0(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final PageContent(Lz0/n;I)V
    .locals 3

    .line 1
    const v0, 0x3a520409

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->isSubscriberEnabled()LQj/x0;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x40573a69

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/Boolean;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    const/4 v1, 0x0

    .line 36
    if-nez v0, :cond_3

    .line 37
    .line 38
    invoke-static {p1}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    const v0, 0x40575020

    .line 43
    .line 44
    .line 45
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p1, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    if-nez v0, :cond_0

    .line 57
    .line 58
    sget-object v0, Lz0/n$a;->a:Lz0/n$a$a;

    .line 59
    .line 60
    if-ne v2, v0, :cond_1

    .line 61
    .line 62
    :cond_0
    new-instance v2, Lb7/a;

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    invoke-direct {v2, p0, v0}, Lb7/a;-><init>(Ljava/lang/Object;I)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    check-cast v2, Loi/a;

    .line 72
    .line 73
    invoke-interface {p1}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    invoke-static {p2, v2, p1, v1}, Lcom/apple/android/music/library3/i1;->a(Lmh/w;Loi/a;Lz0/n;I)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1}, LRb/I;->a(Lz0/n;)Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_2

    .line 84
    .line 85
    sget-object p0, LRb/n;->b:Lz0/E1;

    .line 86
    .line 87
    invoke-virtual {p0, p2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    sget-object p2, Lcom/apple/android/music/library3/a;->a:LH0/h;

    .line 92
    .line 93
    const/16 v0, 0x38

    .line 94
    .line 95
    invoke-static {p0, p2, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 96
    .line 97
    .line 98
    :cond_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 99
    .line 100
    .line 101
    invoke-interface {p1}, Lz0/n;->J()V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_3
    invoke-interface {p1}, Lz0/n;->J()V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryLoadingErrorState()LQj/x0;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-static {v0, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Lcom/apple/android/music/library3/H;

    .line 125
    .line 126
    const v2, 0x40578d21

    .line 127
    .line 128
    .line 129
    invoke-interface {p1, v2}, Lz0/n;->P(I)V

    .line 130
    .line 131
    .line 132
    if-nez v0, :cond_5

    .line 133
    .line 134
    invoke-interface {p1}, Lz0/n;->J()V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryLoaderState()LQj/x0;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-static {v0, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    check-cast v1, Lcom/apple/android/music/library3/G;

    .line 154
    .line 155
    const v1, 0x4057b676

    .line 156
    .line 157
    .line 158
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 159
    .line 160
    .line 161
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    check-cast v1, Lcom/apple/android/music/library3/G;

    .line 166
    .line 167
    if-eqz v1, :cond_4

    .line 168
    .line 169
    iget-boolean v1, v1, Lcom/apple/android/music/library3/G;->a:Z

    .line 170
    .line 171
    const/4 v2, 0x1

    .line 172
    if-ne v1, v2, :cond_4

    .line 173
    .line 174
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    check-cast v0, Lcom/apple/android/music/library3/G;

    .line 179
    .line 180
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    shl-int/lit8 p2, p2, 0x3

    .line 184
    .line 185
    and-int/lit8 p2, p2, 0x70

    .line 186
    .line 187
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y1(Lcom/apple/android/music/library3/G;Lz0/n;I)V

    .line 188
    .line 189
    .line 190
    invoke-interface {p1}, Lz0/n;->J()V

    .line 191
    .line 192
    .line 193
    invoke-interface {p1}, Lz0/n;->J()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_4
    invoke-interface {p1}, Lz0/n;->J()V

    .line 198
    .line 199
    .line 200
    and-int/lit8 p2, p2, 0xe

    .line 201
    .line 202
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->w1(Lz0/n;I)V

    .line 203
    .line 204
    .line 205
    invoke-interface {p1}, Lz0/n;->J()V

    .line 206
    .line 207
    .line 208
    return-void

    .line 209
    :cond_5
    invoke-static {v0, p1, v1}, Lcom/apple/android/music/library3/v0;->g(Lcom/apple/android/music/library3/H;Lz0/n;I)V

    .line 210
    .line 211
    .line 212
    invoke-interface {p1}, Lz0/n;->J()V

    .line 213
    .line 214
    .line 215
    invoke-interface {p1}, Lz0/n;->J()V

    .line 216
    .line 217
    .line 218
    return-void
.end method

.method public final Q(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->a:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public final Q0()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->e:Z

    .line 3
    .line 4
    return-void
.end method

.method public final R0(LNj/J0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->L:LNj/J0;

    .line 2
    .line 3
    return-void
.end method

.method public final S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->d:Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;

    .line 2
    .line 3
    return-void
.end method

.method public final V()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/H;->hasActiveObservers()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final W(LNj/r0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->c:LNj/r0;

    .line 2
    .line 3
    return-void
.end method

.method public b0()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryComposeContentFragment"

    .line 2
    .line 3
    return-object p0
.end method

.method public final e0()Lcom/apple/android/music/common/views/Loader;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final g0()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/library3/G;

    .line 6
    .line 7
    const/16 v1, 0xe

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, v2, v1}, Lcom/apple/android/music/library3/G;-><init>(ZI)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoaderDataChanged(Lcom/apple/android/music/library3/G;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageDetails()Ljava/util/HashMap;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->j()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->g:Landroidx/lifecycle/d0;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->h:Landroidx/lifecycle/d0;

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getProgressStatus()Lcom/apple/android/music/mli/n;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/mli/n;->a()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    new-instance v0, Lkotlin/Pair;

    .line 47
    .line 48
    const-string v1, "referralStatus"

    .line 49
    .line 50
    invoke-direct {v0, v1, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    filled-new-array {v0}, [Lkotlin/Pair;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_0
    const/4 p0, 0x0

    .line 63
    return-object p0

    .line 64
    :cond_1
    new-instance p0, Lkotlin/Pair;

    .line 65
    .line 66
    const-string v0, "name"

    .line 67
    .line 68
    const-string v1, "upsell"

    .line 69
    .line 70
    invoke-direct {p0, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    filled-new-array {p0}, [Lkotlin/Pair;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Lbi/H;->r([Lkotlin/Pair;)Ljava/util/HashMap;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "LibraryMenuSelection"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Library"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageUrl()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getOptionsMenuLayout()I
    .locals 0

    .line 1
    const p0, 0x7f0f000b

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final getRecyclerView()Landroidx/recyclerview/widget/RecyclerView;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getRefUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->h:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mli/MLIViewModel;->getMetricsRefUrl()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 10

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto/16 :goto_3

    .line 19
    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryPins()LQj/x0;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/util/Collection;

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/util/List;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    if-eqz v1, :cond_1

    .line 54
    .line 55
    check-cast v1, Ljava/util/Collection;

    .line 56
    .line 57
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    const/4 v3, 0x1

    .line 62
    xor-int/2addr v1, v3

    .line 63
    if-ne v1, v3, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    move v3, v2

    .line 67
    :goto_0
    if-eqz v0, :cond_2

    .line 68
    .line 69
    if-eqz v3, :cond_3

    .line 70
    .line 71
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    invoke-virtual {p0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->updatePullToRefreshState(Z)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    if-nez v0, :cond_4

    .line 104
    .line 105
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 106
    .line 107
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    :cond_4
    if-nez p1, :cond_5

    .line 112
    .line 113
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u0()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    :cond_5
    move-object v4, p1

    .line 118
    const-string p1, "getString(...)"

    .line 119
    .line 120
    if-nez p2, :cond_6

    .line 121
    .line 122
    const v1, 0x7f140499

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    move-object v5, v1

    .line 133
    goto :goto_1

    .line 134
    :cond_6
    move-object v5, p2

    .line 135
    :goto_1
    const/4 v1, 0x0

    .line 136
    if-eqz p4, :cond_8

    .line 137
    .line 138
    if-nez p3, :cond_7

    .line 139
    .line 140
    const p3, 0x7f1405f9

    .line 141
    .line 142
    .line 143
    invoke-virtual {v0, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p3

    .line 147
    invoke-static {p3, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    :cond_7
    move-object v7, p3

    .line 151
    goto :goto_2

    .line 152
    :cond_8
    move-object v7, v1

    .line 153
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance p3, Lcom/apple/android/music/library3/G;

    .line 158
    .line 159
    const/16 p4, 0xe

    .line 160
    .line 161
    invoke-direct {p3, v2, p4}, Lcom/apple/android/music/library3/G;-><init>(ZI)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {p1, p3}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoaderDataChanged(Lcom/apple/android/music/library3/G;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {p0, v2}, Lcom/apple/android/music/common/BaseActivityFragment;->setDisplayOfflineBanner(Z)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-interface {p1}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 175
    .line 176
    .line 177
    move-result-object p1

    .line 178
    invoke-virtual {p1}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    sget-object p3, Landroidx/lifecycle/u$b;->STARTED:Landroidx/lifecycle/u$b;

    .line 183
    .line 184
    invoke-virtual {p1, p3}, Landroidx/lifecycle/u$b;->a(Landroidx/lifecycle/u$b;)Z

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-eqz p1, :cond_9

    .line 189
    .line 190
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance v3, Lcom/apple/android/music/library3/H;

    .line 195
    .line 196
    new-instance v8, LF7/j;

    .line 197
    .line 198
    const/4 p2, 0x4

    .line 199
    invoke-direct {v8, p0, p2}, LF7/j;-><init>(Ljava/lang/Object;I)V

    .line 200
    .line 201
    .line 202
    const/4 v6, 0x0

    .line 203
    invoke-direct/range {v3 .. v8}, Lcom/apple/android/music/library3/H;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Loi/a;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v3}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    const-string p3, "getViewLifecycleOwner(...)"

    .line 215
    .line 216
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 220
    .line 221
    .line 222
    move-result-object p1

    .line 223
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;

    .line 224
    .line 225
    const/4 v9, 0x0

    .line 226
    move-object v6, p2

    .line 227
    move-object v8, v5

    .line 228
    move-object v5, v4

    .line 229
    move-object v4, p0

    .line 230
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 231
    .line 232
    .line 233
    const/4 p0, 0x3

    .line 234
    invoke-static {p1, v1, v1, v3, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 235
    .line 236
    .line 237
    :cond_a
    :goto_3
    return-void
.end method

.method public final m()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->B(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$observeChangesForNavigationFragment$1;

    .line 15
    .line 16
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Landroidx/lifecycle/C;)V

    .line 17
    .line 18
    .line 19
    const/16 p0, 0x3f

    .line 20
    .line 21
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackPressed()Z
    .locals 2

    .line 1
    new-instance v0, LSa/o;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, p0, v1}, LSa/o;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->o0(Loi/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public final onCollectionsDownloadedRefresh()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    const-wide/16 v3, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v3, v4, v2}, Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;-><init>(IJLjava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->f:Landroidx/lifecycle/d0;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 21
    .line 22
    invoke-virtual {p1, v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->init(Lcom/apple/android/music/viewmodel/b;Lcom/apple/android/music/viewmodel/c;)Lcom/apple/android/music/library2/LibraryViewModel;

    .line 23
    .line 24
    .line 25
    new-instance p1, Lcom/apple/android/music/commerce/fragments/d;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/commerce/fragments/d;-><init>(Landroidx/fragment/app/o;I)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k:Landroidx/lifecycle/K;

    .line 32
    .line 33
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 2

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, LYb/f;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string p2, "library"

    .line 11
    .line 12
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const-string p3, "getParentFragmentManager(...)"

    .line 20
    .line 21
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->z1(Z)Lcom/apple/android/music/common/t0;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->M:Lcom/apple/android/music/common/t0;

    .line 30
    .line 31
    new-instance p2, Lh9/a;

    .line 32
    .line 33
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    const-string v0, "requireContext(...)"

    .line 38
    .line 39
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getPlaylistSession()LJ9/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-direct {p2, p3, v1, v0, v1}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->T:Lh9/a;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    if-nez p2, :cond_0

    .line 65
    .line 66
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    invoke-virtual {p3}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    invoke-static {p3}, Lcom/apple/android/music/library/model/LibraryStateInterpretor;->generateState(Lcom/apple/android/music/library/model/LibraryState;)Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;

    .line 79
    .line 80
    .line 81
    move-result-object p3

    .line 82
    const-string v0, "generateState(...)"

    .line 83
    .line 84
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, p3}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyModeChanged(Lcom/apple/android/music/library/model/LibraryStateInterpretor$State;)V

    .line 88
    .line 89
    .line 90
    :cond_0
    new-instance p2, Lcom/apple/android/music/library3/h;

    .line 91
    .line 92
    const/4 p3, 0x0

    .line 93
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/library3/h;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 94
    .line 95
    .line 96
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->j:Lcom/apple/android/music/library3/h;

    .line 97
    .line 98
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/k;

    .line 99
    .line 100
    const/4 p3, 0x1

    .line 101
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/mediaapi/fragment/k;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 102
    .line 103
    .line 104
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k:Landroidx/lifecycle/K;

    .line 105
    .line 106
    new-instance p2, Lcom/apple/android/music/library3/l;

    .line 107
    .line 108
    const/4 p3, 0x0

    .line 109
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/library3/l;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 110
    .line 111
    .line 112
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->l:Lcom/apple/android/music/library3/l;

    .line 113
    .line 114
    sget-object p3, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 115
    .line 116
    if-eqz p3, :cond_1

    .line 117
    .line 118
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {p3, v0, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 123
    .line 124
    .line 125
    :cond_1
    new-instance p2, LF7/r;

    .line 126
    .line 127
    const/16 p3, 0x8

    .line 128
    .line 129
    invoke-direct {p2, p0, p3}, LF7/r;-><init>(Ljava/lang/Object;I)V

    .line 130
    .line 131
    .line 132
    iget-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->H:Lcom/apple/android/music/common/B;

    .line 133
    .line 134
    invoke-virtual {p3, p2}, Lcom/apple/android/music/common/B;->b(Loi/l;)V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    if-nez p2, :cond_2

    .line 142
    .line 143
    new-instance p2, LO4/A;

    .line 144
    .line 145
    const/4 p3, 0x3

    .line 146
    invoke-direct {p2, p0, p3}, LO4/A;-><init>(Ljava/lang/Object;I)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p0, p2}, Lcom/apple/android/music/library2/J;->b1(Loi/a;)V

    .line 150
    .line 151
    .line 152
    return-object p1

    .line 153
    :cond_2
    invoke-static {}, LF9/o;->t()Z

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    if-eqz p2, :cond_3

    .line 158
    .line 159
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->F()V

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_3
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->Z0()V

    .line 164
    .line 165
    .line 166
    :goto_0
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->u()V

    .line 167
    .line 168
    .line 169
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-static {v0, v2, v1, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->commitChangesToLibrarySections$default(Lcom/apple/android/music/library2/LibraryViewModel;Ljava/util/List;ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->j:Lcom/apple/android/music/library3/h;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->j:Lcom/apple/android/music/library3/h;

    .line 41
    .line 42
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k:Landroidx/lifecycle/K;

    .line 43
    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v1}, Lcom/apple/android/music/library2/LibraryViewModel;->getShowLibraryBottomSheetEditMenuLiveResult()Landroidx/lifecycle/H;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 55
    .line 56
    .line 57
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->k:Landroidx/lifecycle/K;

    .line 58
    .line 59
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->l:Lcom/apple/android/music/library3/l;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    sget-object v1, Lcom/apple/android/music/utils/StoreListener;->i:Landroidx/lifecycle/MutableLiveData;

    .line 64
    .line 65
    if-eqz v1, :cond_3

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->l:Lcom/apple/android/music/library3/l;

    .line 71
    .line 72
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->a:LNj/r0;

    .line 73
    .line 74
    const-string v1, "fragment view destroyed"

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->a:LNj/r0;

    .line 82
    .line 83
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b:LNj/r0;

    .line 84
    .line 85
    if-eqz v0, :cond_6

    .line 86
    .line 87
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    :cond_6
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->b:LNj/r0;

    .line 91
    .line 92
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->c:LNj/r0;

    .line 93
    .line 94
    if-eqz v0, :cond_7

    .line 95
    .line 96
    invoke-static {v0, v1}, LJ3/I;->a(LNj/r0;Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :cond_7
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->c:LNj/r0;

    .line 100
    .line 101
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->L:LNj/J0;

    .line 102
    .line 103
    if-eqz v0, :cond_8

    .line 104
    .line 105
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 106
    .line 107
    invoke-direct {v3, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 111
    .line 112
    .line 113
    :cond_8
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->L:LNj/J0;

    .line 114
    .line 115
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->Q:LNj/J0;

    .line 116
    .line 117
    if-eqz v0, :cond_9

    .line 118
    .line 119
    new-instance v3, Ljava/util/concurrent/CancellationException;

    .line 120
    .line 121
    invoke-direct {v3, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v3}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 125
    .line 126
    .line 127
    :cond_9
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->Q:LNj/J0;

    .line 128
    .line 129
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->M:Lcom/apple/android/music/common/t0;

    .line 130
    .line 131
    iput-object v2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->T:Lh9/a;

    .line 132
    .line 133
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->H:Lcom/apple/android/music/common/B;

    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/apple/android/music/common/B;->a()V

    .line 136
    .line 137
    .line 138
    return-void
.end method

.method public final onDownloadStateChanged(Lt8/b;Lt8/d;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/fragment/a;->onDownloadStateChanged(Lt8/b;Lt8/d;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iget-wide v2, p1, Lt8/b;->c:J

    .line 9
    .line 10
    cmp-long p1, v2, v0

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    sget-object p1, Lt8/d;->COMPLETE:Lt8/d;

    .line 15
    .line 16
    if-ne p2, p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    if-ne p1, p2, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentSectionHeaders()Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    if-eqz p1, :cond_0

    .line 36
    .line 37
    sget-object p2, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 38
    .line 39
    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-nez p1, :cond_0

    .line 44
    .line 45
    const/4 p1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move p1, v0

    .line 48
    :goto_0
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-interface {p0, v0}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void
.end method

.method public final onFragmentChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onFragmentChange(Z)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->reload()V

    .line 7
    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public final onHiddenChanged(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "getParentFragmentManager(...)"

    .line 11
    .line 12
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onNetworkConnectionStateChangeEvent()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$p;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$p;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 7
    .line 8
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$q;

    .line 9
    .line 10
    invoke-direct {v2, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$q;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment$p;)V

    .line 11
    .line 12
    .line 13
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 18
    .line 19
    const-class v2, Lcom/apple/android/music/common/BaseViewModel;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$r;

    .line 26
    .line 27
    invoke-direct {v2, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$r;-><init>(Lai/k;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment$s;

    .line 31
    .line 32
    invoke-direct {v3, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$s;-><init>(Lai/k;)V

    .line 33
    .line 34
    .line 35
    new-instance v4, Lcom/apple/android/music/library3/LibraryComposeContentFragment$t;

    .line 36
    .line 37
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$t;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lai/k;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    check-cast v0, Lcom/apple/android/music/common/BaseViewModel;

    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseViewModel;->updateNetworkConnectionStatus()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryLoadingErrorState()LQj/x0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lcom/apple/android/music/library3/H;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryLoadingErrorState()LQj/x0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/apple/android/music/library3/H;

    .line 80
    .line 81
    if-eqz v0, :cond_0

    .line 82
    .line 83
    const/4 v1, 0x1

    .line 84
    iget-boolean v0, v0, Lcom/apple/android/music/library3/H;->c:Z

    .line 85
    .line 86
    if-ne v0, v1, :cond_0

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->removeErrorPage()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->reload()V

    .line 92
    .line 93
    .line 94
    return-void

    .line 95
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->refreshViews()V

    .line 96
    .line 97
    .line 98
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LSa/L;

    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    invoke-direct {v0, p0, v1}, LSa/L;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p0, p1, v0}, Lcom/apple/android/music/library2/J;->n0(Landroid/view/MenuItem;Loi/l;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    .line 1
    const-string p0, "menu"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const p0, 0x7f0a083b

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, p0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, LQb/a;->a:LQb/a;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-static {}, LQb/a;->h()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 v0, 0x1

    .line 37
    if-ne p1, v0, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v0, 0x0

    .line 41
    :goto_0
    if-eqz p0, :cond_1

    .line 42
    .line 43
    invoke-interface {p0, v0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 0

    .line 1
    const-string p0, "event"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentSectionHeaders()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x1

    .line 32
    if-ne p1, v0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move v0, v1

    .line 36
    :goto_0
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 2

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentSectionHeaders()Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->DOWNLOADED:Lcom/apple/android/music/library/model/LibrarySections;

    .line 26
    .line 27
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move p1, v1

    .line 36
    :goto_0
    if-eqz p1, :cond_1

    .line 37
    .line 38
    invoke-interface {p0, v1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onStop()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->S(Lcom/apple/android/medialibrary/events/updateLibrary/UpdateLibraryEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final onSubscriptionStatusUpdateEvent(LI7/b;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/b;->c()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->reload()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p1}, LI7/b;->d()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p1}, LI7/b;->a()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void

    .line 36
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->reload()V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/common/MainActivityViewModel;->getLibraryTabName()Landroidx/lifecycle/MutableLiveData;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    sget-object p2, Lcom/apple/android/music/common/z;->LIBRARY:Lcom/apple/android/music/common/z;

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/music/common/z;->p()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-static {p1, p2}, Lcom/apple/android/music/utils/ExtensionsKt;->x(Landroidx/lifecycle/MutableLiveData;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-class p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 31
    .line 32
    if-ne p1, p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string p2, "requireActivity(...)"

    .line 39
    .line 40
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$u;

    .line 44
    .line 45
    invoke-direct {p2, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$u;-><init>(Landroidx/fragment/app/t;)V

    .line 46
    .line 47
    .line 48
    sget-object p2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 49
    .line 50
    const-class v0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 51
    .line 52
    invoke-virtual {p2, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$v;

    .line 57
    .line 58
    invoke-direct {v0, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$v;-><init>(Landroidx/fragment/app/t;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$w;

    .line 62
    .line 63
    invoke-direct {v0, p1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$w;-><init>(Landroidx/fragment/app/t;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    invoke-virtual {p1}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {p1}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    const-string v2, "factory"

    .line 79
    .line 80
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    new-instance v2, Lu3/d;

    .line 84
    .line 85
    invoke-direct {v2, v0, v1, p1}, Lu3/d;-><init>(Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)V

    .line 86
    .line 87
    .line 88
    invoke-interface {p2}, Lvi/d;->h()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    if-eqz p1, :cond_0

    .line 93
    .line 94
    const-string v0, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 95
    .line 96
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v2, p1, p2}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/apple/android/music/common/ActivityViewModel;

    .line 105
    .line 106
    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 107
    .line 108
    const/16 v0, 0x46

    .line 109
    .line 110
    invoke-virtual {p1, v0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModel;->notifyEvent(ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 115
    .line 116
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 117
    .line 118
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    throw p0

    .line 122
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->reload()V

    .line 123
    .line 124
    .line 125
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-interface {p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-eqz p1, :cond_2

    .line 138
    .line 139
    sget-object p1, LQb/a;->a:LQb/a;

    .line 140
    .line 141
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    .line 143
    .line 144
    invoke-static {}, LQb/a;->h()Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_2

    .line 149
    .line 150
    iget-object p1, p0, Lcom/apple/android/music/common/BaseActivityFragment;->pageUrl:Ljava/lang/String;

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    const-string p2, "getViewLifecycleOwner(...)"

    .line 160
    .line 161
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$x;

    .line 169
    .line 170
    const/4 v1, 0x0

    .line 171
    invoke-direct {v0, p0, v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$x;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 172
    .line 173
    .line 174
    const/4 v2, 0x3

    .line 175
    invoke-static {p1, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 179
    .line 180
    .line 181
    move-result-object p1

    .line 182
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {p1}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    new-instance p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$y;

    .line 190
    .line 191
    invoke-direct {p2, p0, v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$y;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 192
    .line 193
    .line 194
    invoke-static {p1, v1, v1, p2, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->Q:LNj/J0;

    .line 199
    .line 200
    return-void
.end method

.method public final p0()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->a:LNj/r0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final refreshViews()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->removeErrorPage()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->e:Z

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    const-string v1, "LF_NetworkEvent"

    .line 13
    .line 14
    const-string v2, "recoverLibraryFromStateError: "

    .line 15
    .line 16
    invoke-static {v1, v2, v0}, Ldc/c;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p0}, Lcom/apple/android/music/library2/J;->B0()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final reload()V
    .locals 4

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, LQb/a;->a:LQb/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    invoke-static {}, LQb/a;->h()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->setSubscriberEnabled(Z)V

    .line 26
    .line 27
    .line 28
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_1
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 36
    .line 37
    iget-object v2, v1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 38
    .line 39
    const-string v3, "state(...)"

    .line 40
    .line 41
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {p0, v2}, Lcom/apple/android/music/library2/J;->I0(Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;)Z

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iget-object v1, v1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 49
    .line 50
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    if-nez v2, :cond_2

    .line 56
    .line 57
    invoke-static {}, LF9/o;->t()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->F()V

    .line 64
    .line 65
    .line 66
    :cond_2
    :goto_1
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->E1()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->forceNextLibraryRecentsRequery()V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-interface {p0, p1}, Lcom/apple/android/music/library2/J;->l(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final removeErrorPage()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final shouldListenToDownloadState()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final showLoader(Z)V
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/List;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    check-cast v0, Ljava/util/Collection;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    const/4 v1, 0x1

    .line 26
    xor-int/2addr v0, v1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x:LNj/J0;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 35
    .line 36
    const-string v2, "Loader is explicitly dismissed; cancel the Library page content wait task."

    .line 37
    .line 38
    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showLoader(Z)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    new-instance v0, Lcom/apple/android/music/library3/G;

    .line 52
    .line 53
    const/16 v1, 0xe

    .line 54
    .line 55
    invoke-direct {v0, p1, v1}, Lcom/apple/android/music/library3/G;-><init>(ZI)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoaderDataChanged(Lcom/apple/android/music/library3/G;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final showNetworkErrorPage()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->removeErrorPage()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getUseCellularData(Landroid/content/Context;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/16 v1, 0x10

    .line 17
    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {v2}, Lgc/d;->e(Landroid/content/Context;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v2, Lcom/apple/android/music/library3/H;

    .line 42
    .line 43
    const v3, 0x7f1402e9

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const v4, 0x7f1402e8

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-direct {v2, v3, p0, v1}, Lcom/apple/android/music/library3/H;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    new-instance v2, Lcom/apple/android/music/library3/H;

    .line 69
    .line 70
    const v3, 0x7f140388

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const v4, 0x7f140386

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v4}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-direct {v2, v3, p0, v1}, Lcom/apple/android/music/library3/H;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public final v1(Ljava/util/List;Lz0/n;I)V
    .locals 27
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    const v3, -0x5ebeae1e

    .line 8
    .line 9
    .line 10
    move-object/from16 v4, p2

    .line 11
    .line 12
    invoke-interface {v4, v3}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v11

    .line 16
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x2

    .line 21
    if-eqz v3, :cond_0

    .line 22
    .line 23
    const/4 v3, 0x4

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v3, v4

    .line 26
    :goto_0
    or-int/2addr v3, v2

    .line 27
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_1

    .line 32
    .line 33
    const/16 v5, 0x20

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    const/16 v5, 0x10

    .line 37
    .line 38
    :goto_1
    or-int/2addr v3, v5

    .line 39
    and-int/lit8 v3, v3, 0x13

    .line 40
    .line 41
    const/16 v5, 0x12

    .line 42
    .line 43
    if-ne v3, v5, :cond_3

    .line 44
    .line 45
    invoke-virtual {v11}, Lz0/q;->j()Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-nez v3, :cond_2

    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-virtual {v11}, Lz0/q;->I()V

    .line 53
    .line 54
    .line 55
    goto/16 :goto_8

    .line 56
    .line 57
    :cond_3
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v3}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-static {v3, v11}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    const v5, 0xd1defc

    .line 70
    .line 71
    .line 72
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    sget-object v14, Lz0/n$a;->a:Lz0/n$a$a;

    .line 80
    .line 81
    if-ne v5, v14, :cond_4

    .line 82
    .line 83
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 84
    .line 85
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 86
    .line 87
    .line 88
    move-result-object v5

    .line 89
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    :cond_4
    check-cast v5, Lz0/t0;

    .line 93
    .line 94
    const/4 v15, 0x0

    .line 95
    const v6, 0xd1e99c

    .line 96
    .line 97
    .line 98
    invoke-static {v6, v11, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    if-ne v6, v14, :cond_5

    .line 103
    .line 104
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 105
    .line 106
    invoke-static {v6}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    :cond_5
    check-cast v6, Lz0/t0;

    .line 114
    .line 115
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 116
    .line 117
    .line 118
    sget-object v7, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    const v8, 0xd1f530

    .line 121
    .line 122
    .line 123
    invoke-virtual {v11, v8}, Lz0/q;->P(I)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    const/4 v10, 0x0

    .line 135
    if-nez v8, :cond_6

    .line 136
    .line 137
    if-ne v9, v14, :cond_7

    .line 138
    .line 139
    :cond_6
    new-instance v9, Lcom/apple/android/music/library3/LibraryComposeContentFragment$a;

    .line 140
    .line 141
    invoke-direct {v9, v0, v5, v10}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$a;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_7
    check-cast v9, Loi/p;

    .line 148
    .line 149
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 150
    .line 151
    .line 152
    invoke-static {v7, v9, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 153
    .line 154
    .line 155
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    check-cast v5, Ljava/lang/Boolean;

    .line 160
    .line 161
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 162
    .line 163
    .line 164
    const v7, 0xd22080

    .line 165
    .line 166
    .line 167
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v7

    .line 174
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-nez v7, :cond_8

    .line 179
    .line 180
    if-ne v8, v14, :cond_9

    .line 181
    .line 182
    :cond_8
    new-instance v8, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;

    .line 183
    .line 184
    invoke-direct {v8, v0, v6, v10}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$b;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v11, v8}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_9
    check-cast v8, Loi/p;

    .line 191
    .line 192
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 193
    .line 194
    .line 195
    invoke-static {v5, v8, v11}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 196
    .line 197
    .line 198
    const v5, 0xd25edc

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    if-ne v5, v14, :cond_a

    .line 209
    .line 210
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 211
    .line 212
    invoke-static {v5}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 213
    .line 214
    .line 215
    move-result-object v5

    .line 216
    invoke-virtual {v11, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_a
    check-cast v5, Lz0/t0;

    .line 220
    .line 221
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 222
    .line 223
    .line 224
    const v7, -0x14ee182a

    .line 225
    .line 226
    .line 227
    invoke-virtual {v11, v7}, Lz0/q;->P(I)V

    .line 228
    .line 229
    .line 230
    sget-object v7, Lf/g;->a:Lz0/J;

    .line 231
    .line 232
    invoke-virtual {v11, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v7

    .line 236
    check-cast v7, Landroid/app/Activity;

    .line 237
    .line 238
    instance-of v8, v7, Le/i;

    .line 239
    .line 240
    if-eqz v8, :cond_26

    .line 241
    .line 242
    check-cast v7, Landroidx/lifecycle/g0;

    .line 243
    .line 244
    instance-of v8, v7, Landroidx/lifecycle/q;

    .line 245
    .line 246
    if-eqz v8, :cond_b

    .line 247
    .line 248
    move-object v8, v7

    .line 249
    check-cast v8, Landroidx/lifecycle/q;

    .line 250
    .line 251
    invoke-interface {v8}, Landroidx/lifecycle/q;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 252
    .line 253
    .line 254
    move-result-object v8

    .line 255
    goto :goto_3

    .line 256
    :cond_b
    sget-object v8, Ls3/a$a;->b:Ls3/a$a;

    .line 257
    .line 258
    :goto_3
    sget-object v9, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 259
    .line 260
    const-class v12, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 261
    .line 262
    invoke-virtual {v9, v12}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 263
    .line 264
    .line 265
    move-result-object v9

    .line 266
    invoke-static {v9, v7, v8, v11}, Lt3/b;->a(Lvi/d;Landroidx/lifecycle/g0;Ls3/a;Lz0/n;)Landroidx/lifecycle/b0;

    .line 267
    .line 268
    .line 269
    move-result-object v7

    .line 270
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 271
    .line 272
    .line 273
    check-cast v7, Lcom/apple/android/music/common/NavTabsViewModel;

    .line 274
    .line 275
    invoke-virtual {v7}, Lcom/apple/android/music/common/NavTabsViewModel;->getTopNavTabsCoordinates()Lm1/A;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    check-cast v3, Lcom/apple/android/music/library/model/LibraryState;

    .line 284
    .line 285
    if-nez v3, :cond_c

    .line 286
    .line 287
    const/4 v3, -0x1

    .line 288
    goto :goto_4

    .line 289
    :cond_c
    sget-object v8, Lcom/apple/android/music/library3/LibraryComposeContentFragment$l;->a:[I

    .line 290
    .line 291
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    .line 292
    .line 293
    .line 294
    move-result v3

    .line 295
    aget v3, v8, v3

    .line 296
    .line 297
    :goto_4
    sget-object v8, LO0/i$a;->a:LO0/i$a;

    .line 298
    .line 299
    const/4 v9, 0x1

    .line 300
    const/16 v12, 0x36

    .line 301
    .line 302
    const v13, 0x7f070550

    .line 303
    .line 304
    .line 305
    if-eq v3, v9, :cond_13

    .line 306
    .line 307
    const v5, 0x7f0804f0

    .line 308
    .line 309
    .line 310
    const v6, 0x7f1405d8

    .line 311
    .line 312
    .line 313
    if-eq v3, v4, :cond_10

    .line 314
    .line 315
    const/4 v4, 0x3

    .line 316
    if-eq v3, v4, :cond_d

    .line 317
    .line 318
    const v3, 0x19e27f95

    .line 319
    .line 320
    .line 321
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 325
    .line 326
    .line 327
    goto/16 :goto_8

    .line 328
    .line 329
    :cond_d
    const v3, 0x19c4d73f

    .line 330
    .line 331
    .line 332
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 333
    .line 334
    .line 335
    sget-object v4, LBa/C;->a:LBa/C;

    .line 336
    .line 337
    invoke-static {v11, v13}, LE1/M;->f(Lz0/n;I)F

    .line 338
    .line 339
    .line 340
    move-result v3

    .line 341
    invoke-static {v8, v3}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-static {v11, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v7

    .line 349
    invoke-static {v5, v11, v12}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 350
    .line 351
    .line 352
    move-result-object v8

    .line 353
    sget-wide v5, LV0/y;->i:J

    .line 354
    .line 355
    new-instance v9, LV0/y;

    .line 356
    .line 357
    invoke-direct {v9, v5, v6}, LV0/y;-><init>(J)V

    .line 358
    .line 359
    .line 360
    const v5, 0xd4ffa1

    .line 361
    .line 362
    .line 363
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    invoke-virtual {v11, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 371
    .line 372
    .line 373
    move-result v6

    .line 374
    or-int/2addr v5, v6

    .line 375
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v6

    .line 379
    if-nez v5, :cond_e

    .line 380
    .line 381
    if-ne v6, v14, :cond_f

    .line 382
    .line 383
    :cond_e
    new-instance v6, Lb0/Q;

    .line 384
    .line 385
    const/4 v5, 0x1

    .line 386
    invoke-direct {v6, v0, v5, v1}, Lb0/Q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    :cond_f
    move-object v10, v6

    .line 393
    check-cast v10, Loi/a;

    .line 394
    .line 395
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 396
    .line 397
    .line 398
    const/4 v13, 0x2

    .line 399
    const/4 v6, 0x0

    .line 400
    const v12, 0x186000

    .line 401
    .line 402
    .line 403
    move-object v5, v3

    .line 404
    invoke-virtual/range {v4 .. v13}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 408
    .line 409
    .line 410
    goto/16 :goto_8

    .line 411
    .line 412
    :cond_10
    const v3, 0x19cf0e06

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 416
    .line 417
    .line 418
    sget-object v3, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 419
    .line 420
    invoke-virtual {v11, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 421
    .line 422
    .line 423
    move-result-object v3

    .line 424
    check-cast v3, Landroid/content/Context;

    .line 425
    .line 426
    sget-object v4, LBa/C;->a:LBa/C;

    .line 427
    .line 428
    invoke-static {v11, v13}, LE1/M;->f(Lz0/n;I)F

    .line 429
    .line 430
    .line 431
    move-result v7

    .line 432
    invoke-static {v8, v7}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 433
    .line 434
    .line 435
    move-result-object v7

    .line 436
    invoke-static {v11, v6}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    invoke-static {v5, v11, v12}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 441
    .line 442
    .line 443
    move-result-object v8

    .line 444
    sget-wide v9, LV0/y;->i:J

    .line 445
    .line 446
    new-instance v5, LV0/y;

    .line 447
    .line 448
    invoke-direct {v5, v9, v10}, LV0/y;-><init>(J)V

    .line 449
    .line 450
    .line 451
    const v9, 0xd55a27

    .line 452
    .line 453
    .line 454
    invoke-virtual {v11, v9}, Lz0/q;->P(I)V

    .line 455
    .line 456
    .line 457
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v9

    .line 461
    invoke-virtual {v11, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 462
    .line 463
    .line 464
    move-result v10

    .line 465
    or-int/2addr v9, v10

    .line 466
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object v10

    .line 470
    if-nez v9, :cond_11

    .line 471
    .line 472
    if-ne v10, v14, :cond_12

    .line 473
    .line 474
    :cond_11
    new-instance v10, LCk/z0;

    .line 475
    .line 476
    const/4 v9, 0x3

    .line 477
    invoke-direct {v10, v0, v9, v3}, LCk/z0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v11, v10}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 481
    .line 482
    .line 483
    :cond_12
    check-cast v10, Loi/a;

    .line 484
    .line 485
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 486
    .line 487
    .line 488
    const/4 v13, 0x2

    .line 489
    move-object v9, v5

    .line 490
    move-object v5, v7

    .line 491
    move-object v7, v6

    .line 492
    const/4 v6, 0x0

    .line 493
    const v12, 0x186000

    .line 494
    .line 495
    .line 496
    invoke-virtual/range {v4 .. v13}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 497
    .line 498
    .line 499
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 500
    .line 501
    .line 502
    goto/16 :goto_8

    .line 503
    .line 504
    :cond_13
    const v3, 0x197fab1a

    .line 505
    .line 506
    .line 507
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 508
    .line 509
    .line 510
    sget-object v3, LQb/a;->a:LQb/a;

    .line 511
    .line 512
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 513
    .line 514
    .line 515
    invoke-static {}, LQb/a;->h()Z

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    if-eqz v3, :cond_14

    .line 520
    .line 521
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 522
    .line 523
    .line 524
    move-result-object v3

    .line 525
    check-cast v3, Ljava/lang/Boolean;

    .line 526
    .line 527
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 528
    .line 529
    .line 530
    move-result v3

    .line 531
    if-eqz v3, :cond_14

    .line 532
    .line 533
    move v3, v9

    .line 534
    goto :goto_5

    .line 535
    :cond_14
    move v3, v15

    .line 536
    :goto_5
    const v4, 0xd296e2

    .line 537
    .line 538
    .line 539
    invoke-virtual {v11, v4}, Lz0/q;->P(I)V

    .line 540
    .line 541
    .line 542
    const/4 v4, 0x0

    .line 543
    const v9, 0x7f140784

    .line 544
    .line 545
    .line 546
    if-eqz v3, :cond_19

    .line 547
    .line 548
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 549
    .line 550
    .line 551
    move-result-object v16

    .line 552
    check-cast v16, Ljava/lang/Boolean;

    .line 553
    .line 554
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    .line 555
    .line 556
    .line 557
    move-result v16

    .line 558
    if-nez v16, :cond_19

    .line 559
    .line 560
    sget-object v16, LBa/C;->a:LBa/C;

    .line 561
    .line 562
    sget-object v10, LRb/n;->c:Lz0/E1;

    .line 563
    .line 564
    invoke-virtual {v11, v10}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 565
    .line 566
    .line 567
    move-result-object v10

    .line 568
    check-cast v10, Lbc/l;

    .line 569
    .line 570
    iget v10, v10, Lbc/l;->u:F

    .line 571
    .line 572
    const/16 v12, 0xb

    .line 573
    .line 574
    invoke-static {v4, v4, v10, v4, v12}, LS/O0;->b(FFFFI)LS/T0;

    .line 575
    .line 576
    .line 577
    move-result-object v10

    .line 578
    invoke-static {v11, v13}, LE1/M;->f(Lz0/n;I)F

    .line 579
    .line 580
    .line 581
    move-result v12

    .line 582
    invoke-static {v8, v12}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 583
    .line 584
    .line 585
    move-result-object v8

    .line 586
    const v12, 0xd2c7ab

    .line 587
    .line 588
    .line 589
    invoke-virtual {v11, v12}, Lz0/q;->P(I)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v11, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    move-result v12

    .line 596
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 597
    .line 598
    .line 599
    move-result-object v13

    .line 600
    if-nez v12, :cond_15

    .line 601
    .line 602
    if-ne v13, v14, :cond_16

    .line 603
    .line 604
    :cond_15
    new-instance v13, LW/t;

    .line 605
    .line 606
    const/4 v12, 0x1

    .line 607
    invoke-direct {v13, v7, v12, v5}, LW/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v11, v13}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 611
    .line 612
    .line 613
    :cond_16
    check-cast v13, Loi/l;

    .line 614
    .line 615
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 616
    .line 617
    .line 618
    invoke-static {v8, v13}, Lm1/n0;->a(LO0/i;Loi/l;)LO0/i;

    .line 619
    .line 620
    .line 621
    move-result-object v7

    .line 622
    move-object v8, v5

    .line 623
    move-object v5, v7

    .line 624
    invoke-static {v11, v9}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 625
    .line 626
    .line 627
    move-result-object v7

    .line 628
    const v12, 0x7f080855

    .line 629
    .line 630
    .line 631
    const/16 v13, 0x36

    .line 632
    .line 633
    invoke-static {v12, v11, v13}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 634
    .line 635
    .line 636
    move-result-object v12

    .line 637
    const v13, 0xd35174

    .line 638
    .line 639
    .line 640
    invoke-virtual {v11, v13}, Lz0/q;->P(I)V

    .line 641
    .line 642
    .line 643
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 644
    .line 645
    .line 646
    move-result v13

    .line 647
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v4

    .line 651
    if-nez v13, :cond_17

    .line 652
    .line 653
    if-ne v4, v14, :cond_18

    .line 654
    .line 655
    :cond_17
    new-instance v4, LX8/t;

    .line 656
    .line 657
    const/4 v13, 0x2

    .line 658
    invoke-direct {v4, v0, v13}, LX8/t;-><init>(Ljava/lang/Object;I)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 662
    .line 663
    .line 664
    :cond_18
    check-cast v4, Loi/a;

    .line 665
    .line 666
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 667
    .line 668
    .line 669
    const/16 v13, 0x10

    .line 670
    .line 671
    move/from16 v18, v9

    .line 672
    .line 673
    const/4 v9, 0x0

    .line 674
    move-object/from16 v19, v8

    .line 675
    .line 676
    move-object v8, v12

    .line 677
    const/high16 v12, 0x180000

    .line 678
    .line 679
    move-object/from16 v17, v6

    .line 680
    .line 681
    move-object v6, v10

    .line 682
    move-object v10, v4

    .line 683
    move-object/from16 v4, v16

    .line 684
    .line 685
    const/16 v16, 0x0

    .line 686
    .line 687
    invoke-virtual/range {v4 .. v13}, LBa/C;->f(LO0/i;LS/R0;Ljava/lang/String;Lb1/d;LV0/y;Loi/a;Lz0/n;II)V

    .line 688
    .line 689
    .line 690
    goto :goto_6

    .line 691
    :cond_19
    move-object/from16 v19, v5

    .line 692
    .line 693
    move-object/from16 v17, v6

    .line 694
    .line 695
    move-object/from16 v16, v10

    .line 696
    .line 697
    :goto_6
    const v4, 0xd369ad

    .line 698
    .line 699
    .line 700
    invoke-static {v4, v11, v15}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v4

    .line 704
    if-ne v4, v14, :cond_1a

    .line 705
    .line 706
    new-instance v4, LRb/j;

    .line 707
    .line 708
    const/4 v5, 0x6

    .line 709
    invoke-direct {v4, v5}, LRb/j;-><init>(I)V

    .line 710
    .line 711
    .line 712
    invoke-virtual {v11, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 713
    .line 714
    .line 715
    :cond_1a
    check-cast v4, Loi/a;

    .line 716
    .line 717
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 718
    .line 719
    .line 720
    invoke-static {v4}, Lai/l;->b(Loi/a;)Lai/t;

    .line 721
    .line 722
    .line 723
    move-result-object v4

    .line 724
    const v5, 0xd37c98

    .line 725
    .line 726
    .line 727
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 728
    .line 729
    .line 730
    if-eqz v3, :cond_1d

    .line 731
    .line 732
    invoke-interface/range {v19 .. v19}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 733
    .line 734
    .line 735
    move-result-object v3

    .line 736
    check-cast v3, Ljava/lang/Boolean;

    .line 737
    .line 738
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 739
    .line 740
    .line 741
    move-result v3

    .line 742
    if-eqz v3, :cond_1d

    .line 743
    .line 744
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 745
    .line 746
    .line 747
    move-result-object v3

    .line 748
    check-cast v3, Ljava/util/List;

    .line 749
    .line 750
    const v5, 0x7f140784

    .line 751
    .line 752
    .line 753
    invoke-static {v11, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 754
    .line 755
    .line 756
    move-result-object v21

    .line 757
    const v5, 0xd3aa1c

    .line 758
    .line 759
    .line 760
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 764
    .line 765
    .line 766
    move-result v5

    .line 767
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 768
    .line 769
    .line 770
    move-result-object v6

    .line 771
    if-nez v5, :cond_1b

    .line 772
    .line 773
    if-ne v6, v14, :cond_1c

    .line 774
    .line 775
    :cond_1b
    new-instance v6, LN5/P;

    .line 776
    .line 777
    const/4 v5, 0x5

    .line 778
    invoke-direct {v6, v0, v5}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 779
    .line 780
    .line 781
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 782
    .line 783
    .line 784
    :cond_1c
    move-object/from16 v25, v6

    .line 785
    .line 786
    check-cast v25, Loi/a;

    .line 787
    .line 788
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 789
    .line 790
    .line 791
    new-instance v20, LBa/C$d;

    .line 792
    .line 793
    const/16 v24, 0x0

    .line 794
    .line 795
    const/16 v26, 0xc

    .line 796
    .line 797
    const v22, 0x7f080855

    .line 798
    .line 799
    .line 800
    const/16 v23, 0x0

    .line 801
    .line 802
    invoke-direct/range {v20 .. v26}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 803
    .line 804
    .line 805
    move-object/from16 v5, v20

    .line 806
    .line 807
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 808
    .line 809
    .line 810
    :cond_1d
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 811
    .line 812
    .line 813
    const v3, 0xd3c960

    .line 814
    .line 815
    .line 816
    invoke-virtual {v11, v3}, Lz0/q;->P(I)V

    .line 817
    .line 818
    .line 819
    invoke-interface/range {v17 .. v17}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 820
    .line 821
    .line 822
    move-result-object v3

    .line 823
    check-cast v3, Ljava/lang/Boolean;

    .line 824
    .line 825
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 826
    .line 827
    .line 828
    move-result v3

    .line 829
    if-eqz v3, :cond_23

    .line 830
    .line 831
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 832
    .line 833
    .line 834
    move-result-object v3

    .line 835
    invoke-virtual {v3}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryPins()LQj/x0;

    .line 836
    .line 837
    .line 838
    move-result-object v3

    .line 839
    invoke-static {v3, v11}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 840
    .line 841
    .line 842
    move-result-object v3

    .line 843
    const v5, 0xd3d85a

    .line 844
    .line 845
    .line 846
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 847
    .line 848
    .line 849
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 850
    .line 851
    .line 852
    move-result-object v3

    .line 853
    check-cast v3, Ljava/util/List;

    .line 854
    .line 855
    check-cast v3, Ljava/util/Collection;

    .line 856
    .line 857
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 858
    .line 859
    .line 860
    move-result v3

    .line 861
    if-nez v3, :cond_20

    .line 862
    .line 863
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 864
    .line 865
    .line 866
    move-result-object v3

    .line 867
    check-cast v3, Ljava/util/List;

    .line 868
    .line 869
    const v5, 0x7f1405d7

    .line 870
    .line 871
    .line 872
    invoke-static {v11, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 873
    .line 874
    .line 875
    move-result-object v21

    .line 876
    const v5, 0xd40708

    .line 877
    .line 878
    .line 879
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 880
    .line 881
    .line 882
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 883
    .line 884
    .line 885
    move-result v5

    .line 886
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 887
    .line 888
    .line 889
    move-result-object v6

    .line 890
    if-nez v5, :cond_1e

    .line 891
    .line 892
    if-ne v6, v14, :cond_1f

    .line 893
    .line 894
    :cond_1e
    new-instance v6, LN5/Q;

    .line 895
    .line 896
    const/4 v5, 0x3

    .line 897
    invoke-direct {v6, v0, v5}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 898
    .line 899
    .line 900
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 901
    .line 902
    .line 903
    :cond_1f
    move-object/from16 v25, v6

    .line 904
    .line 905
    check-cast v25, Loi/a;

    .line 906
    .line 907
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 908
    .line 909
    .line 910
    new-instance v20, LBa/C$d;

    .line 911
    .line 912
    const/16 v24, 0x0

    .line 913
    .line 914
    const/16 v26, 0xc

    .line 915
    .line 916
    const v22, 0x7f080338

    .line 917
    .line 918
    .line 919
    const/16 v23, 0x0

    .line 920
    .line 921
    invoke-direct/range {v20 .. v26}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 922
    .line 923
    .line 924
    move-object/from16 v5, v20

    .line 925
    .line 926
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 927
    .line 928
    .line 929
    :cond_20
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 930
    .line 931
    .line 932
    invoke-virtual {v4}, Lai/t;->getValue()Ljava/lang/Object;

    .line 933
    .line 934
    .line 935
    move-result-object v3

    .line 936
    check-cast v3, Ljava/util/List;

    .line 937
    .line 938
    const v5, 0x7f1405d6

    .line 939
    .line 940
    .line 941
    invoke-static {v11, v5}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v21

    .line 945
    const v5, 0xd47f5d

    .line 946
    .line 947
    .line 948
    invoke-virtual {v11, v5}, Lz0/q;->P(I)V

    .line 949
    .line 950
    .line 951
    invoke-virtual {v11, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 952
    .line 953
    .line 954
    move-result v5

    .line 955
    invoke-virtual {v11}, Lz0/q;->A()Ljava/lang/Object;

    .line 956
    .line 957
    .line 958
    move-result-object v6

    .line 959
    if-nez v5, :cond_21

    .line 960
    .line 961
    if-ne v6, v14, :cond_22

    .line 962
    .line 963
    :cond_21
    new-instance v6, LN5/S;

    .line 964
    .line 965
    const/4 v5, 0x3

    .line 966
    invoke-direct {v6, v0, v5}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 967
    .line 968
    .line 969
    invoke-virtual {v11, v6}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 970
    .line 971
    .line 972
    :cond_22
    move-object/from16 v25, v6

    .line 973
    .line 974
    check-cast v25, Loi/a;

    .line 975
    .line 976
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 977
    .line 978
    .line 979
    new-instance v20, LBa/C$d;

    .line 980
    .line 981
    const/16 v24, 0x0

    .line 982
    .line 983
    const/16 v26, 0xc

    .line 984
    .line 985
    const v22, 0x7f080334

    .line 986
    .line 987
    .line 988
    const/16 v23, 0x0

    .line 989
    .line 990
    invoke-direct/range {v20 .. v26}, LBa/C$d;-><init>(Ljava/lang/String;ILV0/y;Loi/l;Loi/a;I)V

    .line 991
    .line 992
    .line 993
    move-object/from16 v5, v20

    .line 994
    .line 995
    invoke-interface {v3, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 996
    .line 997
    .line 998
    :cond_23
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 999
    .line 1000
    .line 1001
    move-object v3, v4

    .line 1002
    sget-object v4, LBa/C;->a:LBa/C;

    .line 1003
    .line 1004
    sget-object v5, LRb/n;->c:Lz0/E1;

    .line 1005
    .line 1006
    invoke-virtual {v11, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v5

    .line 1010
    check-cast v5, Lbc/l;

    .line 1011
    .line 1012
    iget v5, v5, Lbc/l;->u:F

    .line 1013
    .line 1014
    const/16 v6, 0xe

    .line 1015
    .line 1016
    const/4 v7, 0x0

    .line 1017
    invoke-static {v5, v7, v7, v7, v6}, LS/O0;->b(FFFFI)LS/T0;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v6

    .line 1021
    invoke-virtual {v3}, Lai/t;->isInitialized()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v5

    .line 1025
    if-eqz v5, :cond_24

    .line 1026
    .line 1027
    invoke-virtual {v3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v3

    .line 1031
    move-object v10, v3

    .line 1032
    check-cast v10, Ljava/util/List;

    .line 1033
    .line 1034
    move-object v7, v10

    .line 1035
    goto :goto_7

    .line 1036
    :cond_24
    move-object/from16 v7, v16

    .line 1037
    .line 1038
    :goto_7
    const/4 v10, 0x1

    .line 1039
    const/4 v5, 0x0

    .line 1040
    const/16 v9, 0xc00

    .line 1041
    .line 1042
    move-object v8, v11

    .line 1043
    invoke-virtual/range {v4 .. v10}, LBa/C;->o(LO0/i;LS/R0;Ljava/util/List;Lz0/n;II)V

    .line 1044
    .line 1045
    .line 1046
    invoke-virtual {v11, v15}, Lz0/q;->Y(Z)V

    .line 1047
    .line 1048
    .line 1049
    :goto_8
    invoke-virtual {v11}, Lz0/q;->a0()Lz0/S0;

    .line 1050
    .line 1051
    .line 1052
    move-result-object v3

    .line 1053
    if-eqz v3, :cond_25

    .line 1054
    .line 1055
    new-instance v4, LS/r;

    .line 1056
    .line 1057
    invoke-direct {v4, v0, v1, v2}, LS/r;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/util/List;I)V

    .line 1058
    .line 1059
    .line 1060
    iput-object v4, v3, Lz0/S0;->d:Loi/p;

    .line 1061
    .line 1062
    :cond_25
    return-void

    .line 1063
    :cond_26
    move-object/from16 v16, v10

    .line 1064
    .line 1065
    new-instance v0, Landroid/content/ActivityNotFoundException;

    .line 1066
    .line 1067
    if-eqz v7, :cond_27

    .line 1068
    .line 1069
    invoke-static {v7}, LC3/b;->f(Ljava/lang/Object;)Ljava/lang/String;

    .line 1070
    .line 1071
    .line 1072
    move-result-object v10

    .line 1073
    goto :goto_9

    .line 1074
    :cond_27
    move-object/from16 v10, v16

    .line 1075
    .line 1076
    :goto_9
    const-string v1, "Activity ("

    .line 1077
    .line 1078
    const-string v2, ") is not a ViewModelStoreOwner"

    .line 1079
    .line 1080
    invoke-static {v1, v10, v2}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1081
    .line 1082
    .line 1083
    move-result-object v1

    .line 1084
    invoke-direct {v0, v1}, Landroid/content/ActivityNotFoundException;-><init>(Ljava/lang/String;)V

    .line 1085
    .line 1086
    .line 1087
    throw v0
.end method

.method public final w1(Lz0/n;I)V
    .locals 39

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x3

    .line 5
    const v4, 0x6528c819

    .line 6
    .line 7
    .line 8
    move-object/from16 v5, p1

    .line 9
    .line 10
    invoke-interface {v5, v4}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    const/4 v5, 0x6

    .line 15
    and-int/lit8 v6, p2, 0x6

    .line 16
    .line 17
    const/4 v7, 0x2

    .line 18
    if-nez v6, :cond_1

    .line 19
    .line 20
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    const/4 v6, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v6, v7

    .line 29
    :goto_0
    or-int v6, p2, v6

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move/from16 v6, p2

    .line 33
    .line 34
    :goto_1
    and-int/2addr v6, v2

    .line 35
    if-ne v6, v7, :cond_3

    .line 36
    .line 37
    invoke-virtual {v4}, Lz0/q;->j()Z

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-nez v6, :cond_2

    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_2
    invoke-virtual {v4}, Lz0/q;->I()V

    .line 45
    .line 46
    .line 47
    move-object v15, v4

    .line 48
    goto/16 :goto_10

    .line 49
    .line 50
    :cond_3
    :goto_2
    invoke-virtual {v3}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 51
    .line 52
    .line 53
    move-result-object v6

    .line 54
    const v8, -0x58d4177    # -3.1510009E35f

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4, v8}, Lz0/q;->P(I)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v8

    .line 64
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v9

    .line 68
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 69
    .line 70
    if-nez v8, :cond_4

    .line 71
    .line 72
    if-ne v9, v10, :cond_5

    .line 73
    .line 74
    :cond_4
    new-instance v9, Lcom/apple/android/music/library3/e;

    .line 75
    .line 76
    invoke-direct {v9, v3, v1}, Lcom/apple/android/music/library3/e;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4, v9}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    :cond_5
    check-cast v9, Loi/l;

    .line 83
    .line 84
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 85
    .line 86
    .line 87
    invoke-static {v6, v9, v4}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    invoke-virtual {v6}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryPins()LQj/x0;

    .line 95
    .line 96
    .line 97
    move-result-object v6

    .line 98
    invoke-static {v6, v4}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 103
    .line 104
    .line 105
    move-result-object v8

    .line 106
    invoke-virtual {v8}, Lcom/apple/android/music/library2/LibraryViewModel;->getRecentItemsLiveResult()Landroidx/lifecycle/H;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    invoke-static {v8, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 111
    .line 112
    .line 113
    move-result-object v8

    .line 114
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 115
    .line 116
    .line 117
    move-result-object v9

    .line 118
    invoke-virtual {v9}, Lcom/apple/android/music/library2/LibraryViewModel;->getHeadersLiveResult()Landroidx/lifecycle/H;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    invoke-static {v9, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 123
    .line 124
    .line 125
    move-result-object v12

    .line 126
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    invoke-virtual {v9}, Lcom/apple/android/music/library2/LibraryViewModel;->getBannerProgressLiveResult()Landroidx/lifecycle/H;

    .line 131
    .line 132
    .line 133
    move-result-object v9

    .line 134
    invoke-static {v9, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 135
    .line 136
    .line 137
    move-result-object v13

    .line 138
    iget-object v9, v3, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->g:Landroidx/lifecycle/d0;

    .line 139
    .line 140
    invoke-virtual {v9}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v9

    .line 144
    check-cast v9, Lcom/apple/android/music/common/banner/ActionBannerViewModel;

    .line 145
    .line 146
    invoke-virtual {v9}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->getActionBannerLiveResult()Landroidx/lifecycle/H;

    .line 147
    .line 148
    .line 149
    move-result-object v9

    .line 150
    invoke-static {v9, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 151
    .line 152
    .line 153
    move-result-object v15

    .line 154
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 155
    .line 156
    .line 157
    move-result-object v9

    .line 158
    invoke-virtual {v9}, Lcom/apple/android/music/library2/LibraryViewModel;->getTitlesLiveResult()Landroidx/lifecycle/H;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    invoke-static {v9, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    invoke-virtual {v9}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 171
    .line 172
    .line 173
    move-result-object v9

    .line 174
    invoke-static {v9, v4}, Lcom/apple/android/music/library3/librarypin/j;->g(Landroidx/lifecycle/H;Lz0/n;)Lz0/t0;

    .line 175
    .line 176
    .line 177
    move-result-object v9

    .line 178
    const v11, -0x58c0a2b

    .line 179
    .line 180
    .line 181
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v11

    .line 188
    if-ne v11, v10, :cond_6

    .line 189
    .line 190
    new-instance v11, LSa/t;

    .line 191
    .line 192
    invoke-direct {v11, v9, v2}, LSa/t;-><init>(Ljava/lang/Object;I)V

    .line 193
    .line 194
    .line 195
    invoke-static {v11}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 196
    .line 197
    .line 198
    move-result-object v11

    .line 199
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    :cond_6
    move-object/from16 v18, v11

    .line 203
    .line 204
    check-cast v18, Lz0/D1;

    .line 205
    .line 206
    const v2, -0x58bb314

    .line 207
    .line 208
    .line 209
    invoke-static {v2, v4, v1}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-ne v2, v10, :cond_7

    .line 214
    .line 215
    sget-object v2, Lja/Y;->a:Lja/Y;

    .line 216
    .line 217
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 218
    .line 219
    .line 220
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 221
    .line 222
    .line 223
    move-result-object v2

    .line 224
    sget-object v11, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 225
    .line 226
    move/from16 p1, v5

    .line 227
    .line 228
    sget-object v5, Lja/Y;->g:LO2/e$a;

    .line 229
    .line 230
    invoke-virtual {v2, v5, v11}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 231
    .line 232
    .line 233
    move-result-object v2

    .line 234
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_7
    move/from16 p1, v5

    .line 239
    .line 240
    :goto_3
    check-cast v2, LQj/g;

    .line 241
    .line 242
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 243
    .line 244
    .line 245
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 246
    .line 247
    const/16 v11, 0x30

    .line 248
    .line 249
    invoke-static {v2, v5, v4, v11}, Lq3/b;->b(LQj/g;Ljava/lang/Object;Lz0/n;I)Lz0/t0;

    .line 250
    .line 251
    .line 252
    move-result-object v2

    .line 253
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v5

    .line 257
    check-cast v5, Ljava/util/List;

    .line 258
    .line 259
    if-eqz v5, :cond_8

    .line 260
    .line 261
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 262
    .line 263
    .line 264
    :cond_8
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 265
    .line 266
    .line 267
    move-result-object v5

    .line 268
    check-cast v5, Ljava/util/List;

    .line 269
    .line 270
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 271
    .line 272
    .line 273
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    check-cast v5, Ljava/util/List;

    .line 278
    .line 279
    if-eqz v5, :cond_9

    .line 280
    .line 281
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 282
    .line 283
    .line 284
    :cond_9
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 285
    .line 286
    .line 287
    move-result-object v5

    .line 288
    invoke-virtual {v5}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-static {v5, v4}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 293
    .line 294
    .line 295
    move-result-object v5

    .line 296
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v11

    .line 300
    check-cast v11, Ljava/lang/Boolean;

    .line 301
    .line 302
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 303
    .line 304
    .line 305
    const v11, -0x58b11d8

    .line 306
    .line 307
    .line 308
    invoke-virtual {v4, v11}, Lz0/q;->P(I)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v11

    .line 315
    if-ne v11, v10, :cond_a

    .line 316
    .line 317
    new-instance v11, Lz0/A0;

    .line 318
    .line 319
    invoke-direct {v11, v1}, Lz0/A0;-><init>(I)V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 323
    .line 324
    .line 325
    :cond_a
    check-cast v11, Lz0/r0;

    .line 326
    .line 327
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 328
    .line 329
    .line 330
    invoke-static {v4}, LV/c0;->a(Lz0/n;)LV/Z;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    const v7, -0x58af208

    .line 335
    .line 336
    .line 337
    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    move-result v7

    .line 344
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v19

    .line 348
    or-int v7, v7, v19

    .line 349
    .line 350
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v1

    .line 354
    move-object/from16 v20, v2

    .line 355
    .line 356
    const/4 v2, 0x0

    .line 357
    if-nez v7, :cond_b

    .line 358
    .line 359
    if-ne v1, v10, :cond_c

    .line 360
    .line 361
    :cond_b
    new-instance v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment$i;

    .line 362
    .line 363
    invoke-direct {v1, v12, v11, v3, v2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$i;-><init>(Lz0/t0;Lz0/r0;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v4, v1}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 367
    .line 368
    .line 369
    :cond_c
    check-cast v1, Loi/r;

    .line 370
    .line 371
    const/4 v7, 0x0

    .line 372
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 373
    .line 374
    .line 375
    invoke-static {v0, v1, v4}, LCk/Y;->b(LV/Z;Loi/r;Lz0/n;)LCk/c0;

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    const v1, -0x58aa9dc

    .line 380
    .line 381
    .line 382
    invoke-virtual {v4, v1}, Lz0/q;->P(I)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v21

    .line 393
    or-int v1, v1, v21

    .line 394
    .line 395
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    move-result-object v2

    .line 399
    if-nez v1, :cond_d

    .line 400
    .line 401
    if-ne v2, v10, :cond_e

    .line 402
    .line 403
    :cond_d
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;

    .line 404
    .line 405
    const/4 v1, 0x0

    .line 406
    invoke-direct {v2, v6, v11, v3, v1}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$j;-><init>(Lz0/t0;Lz0/r0;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lkotlin/coroutines/Continuation;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 410
    .line 411
    .line 412
    :cond_e
    check-cast v2, Loi/r;

    .line 413
    .line 414
    const/4 v1, 0x0

    .line 415
    invoke-virtual {v4, v1}, Lz0/q;->Y(Z)V

    .line 416
    .line 417
    .line 418
    invoke-static {v0, v2, v4}, LCk/Y;->b(LV/Z;Loi/r;Lz0/n;)LCk/c0;

    .line 419
    .line 420
    .line 421
    move-result-object v1

    .line 422
    const v2, -0x58a6491

    .line 423
    .line 424
    .line 425
    invoke-virtual {v4, v2}, Lz0/q;->P(I)V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v4, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    move-result v2

    .line 432
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 433
    .line 434
    .line 435
    move-result v22

    .line 436
    or-int v2, v2, v22

    .line 437
    .line 438
    move/from16 v22, v2

    .line 439
    .line 440
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    if-nez v22, :cond_10

    .line 445
    .line 446
    if-ne v2, v10, :cond_f

    .line 447
    .line 448
    goto :goto_4

    .line 449
    :cond_f
    move-object/from16 v22, v11

    .line 450
    .line 451
    goto :goto_5

    .line 452
    :cond_10
    :goto_4
    new-instance v2, LL1/i;

    .line 453
    .line 454
    move-object/from16 v22, v11

    .line 455
    .line 456
    const/4 v11, 0x2

    .line 457
    invoke-direct {v2, v3, v11, v6}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v4, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    :goto_5
    check-cast v2, Loi/a;

    .line 464
    .line 465
    const v11, -0x58a1c30

    .line 466
    .line 467
    .line 468
    move-object/from16 v23, v8

    .line 469
    .line 470
    const/4 v8, 0x0

    .line 471
    invoke-static {v11, v4, v8}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v11

    .line 475
    if-ne v11, v10, :cond_11

    .line 476
    .line 477
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 478
    .line 479
    .line 480
    move-result-object v8

    .line 481
    check-cast v8, Ljava/lang/Boolean;

    .line 482
    .line 483
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 484
    .line 485
    .line 486
    invoke-static {v8}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 487
    .line 488
    .line 489
    move-result-object v11

    .line 490
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    :cond_11
    move-object v8, v11

    .line 494
    check-cast v8, Lz0/t0;

    .line 495
    .line 496
    const/4 v11, 0x0

    .line 497
    invoke-virtual {v4, v11}, Lz0/q;->Y(Z)V

    .line 498
    .line 499
    .line 500
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v11

    .line 504
    check-cast v11, Ljava/lang/Boolean;

    .line 505
    .line 506
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 507
    .line 508
    .line 509
    move-object/from16 v24, v7

    .line 510
    .line 511
    const v7, -0x58a1102

    .line 512
    .line 513
    .line 514
    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v4, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 518
    .line 519
    .line 520
    move-result v7

    .line 521
    move/from16 v25, v7

    .line 522
    .line 523
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 524
    .line 525
    .line 526
    move-result-object v7

    .line 527
    if-nez v25, :cond_13

    .line 528
    .line 529
    if-ne v7, v10, :cond_12

    .line 530
    .line 531
    goto :goto_6

    .line 532
    :cond_12
    move-object/from16 v25, v2

    .line 533
    .line 534
    goto :goto_7

    .line 535
    :cond_13
    :goto_6
    new-instance v7, LK/H;

    .line 536
    .line 537
    move-object/from16 v25, v2

    .line 538
    .line 539
    const/4 v2, 0x5

    .line 540
    invoke-direct {v7, v5, v2, v8}, LK/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v4, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 544
    .line 545
    .line 546
    :goto_7
    check-cast v7, Loi/l;

    .line 547
    .line 548
    const/4 v2, 0x0

    .line 549
    invoke-virtual {v4, v2}, Lz0/q;->Y(Z)V

    .line 550
    .line 551
    .line 552
    invoke-static {v11, v7, v4}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 553
    .line 554
    .line 555
    invoke-interface {v8}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v2

    .line 559
    check-cast v2, Ljava/lang/Boolean;

    .line 560
    .line 561
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 562
    .line 563
    .line 564
    move-result v2

    .line 565
    const v7, -0x589fc72

    .line 566
    .line 567
    .line 568
    invoke-virtual {v4, v7}, Lz0/q;->P(I)V

    .line 569
    .line 570
    .line 571
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 572
    .line 573
    .line 574
    move-result v7

    .line 575
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 576
    .line 577
    .line 578
    move-result-object v11

    .line 579
    if-nez v7, :cond_14

    .line 580
    .line 581
    if-ne v11, v10, :cond_15

    .line 582
    .line 583
    :cond_14
    new-instance v11, LCk/e0;

    .line 584
    .line 585
    const/4 v7, 0x5

    .line 586
    invoke-direct {v11, v3, v7}, LCk/e0;-><init>(Ljava/lang/Object;I)V

    .line 587
    .line 588
    .line 589
    invoke-virtual {v4, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 590
    .line 591
    .line 592
    :cond_15
    check-cast v11, Loi/a;

    .line 593
    .line 594
    const/4 v7, 0x0

    .line 595
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 596
    .line 597
    .line 598
    invoke-static {v2, v11, v4}, LEi/k0;->i(ZLoi/a;Lz0/n;)Lu0/m;

    .line 599
    .line 600
    .line 601
    move-result-object v2

    .line 602
    sget-object v7, LRb/n;->m:Lz0/E1;

    .line 603
    .line 604
    invoke-virtual {v4, v7}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v7

    .line 608
    check-cast v7, LQj/g;

    .line 609
    .line 610
    sget-object v11, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 611
    .line 612
    move-object/from16 v16, v5

    .line 613
    .line 614
    const v5, -0x589dc4e

    .line 615
    .line 616
    .line 617
    invoke-virtual {v4, v5}, Lz0/q;->P(I)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {v4, v7}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 625
    .line 626
    .line 627
    move-result v26

    .line 628
    or-int v5, v5, v26

    .line 629
    .line 630
    move/from16 v26, v5

    .line 631
    .line 632
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 633
    .line 634
    .line 635
    move-result-object v5

    .line 636
    if-nez v26, :cond_17

    .line 637
    .line 638
    if-ne v5, v10, :cond_16

    .line 639
    .line 640
    goto :goto_8

    .line 641
    :cond_16
    move-object/from16 v26, v8

    .line 642
    .line 643
    const/4 v8, 0x0

    .line 644
    goto :goto_9

    .line 645
    :cond_17
    :goto_8
    new-instance v5, Lcom/apple/android/music/library3/LibraryComposeContentFragment$c;

    .line 646
    .line 647
    move-object/from16 v26, v8

    .line 648
    .line 649
    const/4 v8, 0x0

    .line 650
    invoke-direct {v5, v7, v0, v8}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$c;-><init>(LQj/g;LV/Z;Lkotlin/coroutines/Continuation;)V

    .line 651
    .line 652
    .line 653
    invoke-virtual {v4, v5}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 654
    .line 655
    .line 656
    :goto_9
    check-cast v5, Loi/p;

    .line 657
    .line 658
    const/4 v7, 0x0

    .line 659
    invoke-virtual {v4, v7}, Lz0/q;->Y(Z)V

    .line 660
    .line 661
    .line 662
    invoke-static {v11, v5, v4}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 663
    .line 664
    .line 665
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v5

    .line 669
    check-cast v5, Ljava/util/List;

    .line 670
    .line 671
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 672
    .line 673
    .line 674
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 675
    .line 676
    .line 677
    move-result-object v5

    .line 678
    check-cast v5, Lcom/apple/android/music/library/model/LibraryState;

    .line 679
    .line 680
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    invoke-interface/range {v20 .. v20}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 684
    .line 685
    .line 686
    move-result-object v5

    .line 687
    check-cast v5, Ljava/lang/Boolean;

    .line 688
    .line 689
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 690
    .line 691
    .line 692
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 693
    .line 694
    .line 695
    move-result-object v5

    .line 696
    invoke-virtual {v5}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 697
    .line 698
    .line 699
    move-result-object v5

    .line 700
    invoke-interface {v5}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 701
    .line 702
    .line 703
    move-result v5

    .line 704
    if-eqz v5, :cond_18

    .line 705
    .line 706
    sget-object v5, LQb/a;->a:LQb/a;

    .line 707
    .line 708
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 709
    .line 710
    .line 711
    invoke-static {}, LQb/a;->j()Z

    .line 712
    .line 713
    .line 714
    move-result v5

    .line 715
    :cond_18
    invoke-interface/range {v23 .. v23}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 716
    .line 717
    .line 718
    move-result-object v5

    .line 719
    check-cast v5, Ljava/util/List;

    .line 720
    .line 721
    if-eqz v5, :cond_19

    .line 722
    .line 723
    check-cast v5, Ljava/util/Collection;

    .line 724
    .line 725
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 726
    .line 727
    .line 728
    :cond_19
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 729
    .line 730
    .line 731
    move-result-object v5

    .line 732
    if-eqz v5, :cond_1a

    .line 733
    .line 734
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 735
    .line 736
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 737
    .line 738
    .line 739
    :cond_1a
    invoke-interface {v6}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 740
    .line 741
    .line 742
    move-result-object v5

    .line 743
    check-cast v5, Ljava/util/List;

    .line 744
    .line 745
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 746
    .line 747
    .line 748
    move-result v5

    .line 749
    const/4 v7, 0x1

    .line 750
    if-eqz v5, :cond_1b

    .line 751
    .line 752
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 753
    .line 754
    .line 755
    move-result-object v5

    .line 756
    check-cast v5, Lcom/apple/android/music/library/model/LibraryState;

    .line 757
    .line 758
    sget-object v11, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 759
    .line 760
    if-ne v5, v11, :cond_1b

    .line 761
    .line 762
    invoke-interface/range {v20 .. v20}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 763
    .line 764
    .line 765
    move-result-object v5

    .line 766
    check-cast v5, Ljava/lang/Boolean;

    .line 767
    .line 768
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 769
    .line 770
    .line 771
    move-result v5

    .line 772
    if-nez v5, :cond_1b

    .line 773
    .line 774
    invoke-static {}, LA/b;->g()Z

    .line 775
    .line 776
    .line 777
    move-result v5

    .line 778
    if-eqz v5, :cond_1b

    .line 779
    .line 780
    sget-object v5, LQb/a;->a:LQb/a;

    .line 781
    .line 782
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 783
    .line 784
    .line 785
    invoke-static {}, LQb/a;->j()Z

    .line 786
    .line 787
    .line 788
    move-result v5

    .line 789
    if-eqz v5, :cond_1b

    .line 790
    .line 791
    invoke-interface/range {v23 .. v23}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 792
    .line 793
    .line 794
    move-result-object v5

    .line 795
    check-cast v5, Ljava/util/List;

    .line 796
    .line 797
    if-eqz v5, :cond_1b

    .line 798
    .line 799
    check-cast v5, Ljava/util/Collection;

    .line 800
    .line 801
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 802
    .line 803
    .line 804
    move-result v5

    .line 805
    xor-int/2addr v5, v7

    .line 806
    if-ne v5, v7, :cond_1b

    .line 807
    .line 808
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 809
    .line 810
    .line 811
    move-result-object v5

    .line 812
    if-eqz v5, :cond_1b

    .line 813
    .line 814
    check-cast v5, Lcom/apple/android/medialibrary/library/a;

    .line 815
    .line 816
    invoke-virtual {v5}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 817
    .line 818
    .line 819
    move-result v5

    .line 820
    if-ne v5, v7, :cond_1b

    .line 821
    .line 822
    move v5, v7

    .line 823
    goto :goto_a

    .line 824
    :cond_1b
    const/4 v5, 0x0

    .line 825
    :goto_a
    invoke-interface {v13}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 826
    .line 827
    .line 828
    move-result-object v11

    .line 829
    check-cast v11, Lcom/apple/android/music/library2/a;

    .line 830
    .line 831
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 832
    .line 833
    .line 834
    move-result-object v20

    .line 835
    if-eqz v20, :cond_1c

    .line 836
    .line 837
    move-object/from16 v8, v20

    .line 838
    .line 839
    check-cast v8, Lcom/apple/android/medialibrary/library/a;

    .line 840
    .line 841
    iget-object v8, v8, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 842
    .line 843
    :cond_1c
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 844
    .line 845
    .line 846
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    invoke-static {v4}, LGj/f;->m(Lz0/n;)Lmh/w;

    .line 850
    .line 851
    .line 852
    move-result-object v11

    .line 853
    invoke-interface/range {v16 .. v16}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 854
    .line 855
    .line 856
    move-result-object v8

    .line 857
    check-cast v8, Ljava/lang/Boolean;

    .line 858
    .line 859
    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    .line 860
    .line 861
    .line 862
    move-result v8

    .line 863
    if-nez v8, :cond_1d

    .line 864
    .line 865
    invoke-interface {v9}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v8

    .line 869
    check-cast v8, Lcom/apple/android/music/library/model/LibraryState;

    .line 870
    .line 871
    sget-object v7, Lcom/apple/android/music/library/model/LibraryState;->NORMAL:Lcom/apple/android/music/library/model/LibraryState;

    .line 872
    .line 873
    if-ne v8, v7, :cond_1d

    .line 874
    .line 875
    const/4 v7, 0x1

    .line 876
    goto :goto_b

    .line 877
    :cond_1d
    const/4 v7, 0x0

    .line 878
    :goto_b
    invoke-static {v4}, LRb/I;->a(Lz0/n;)Z

    .line 879
    .line 880
    .line 881
    move-result v8

    .line 882
    move-object/from16 v20, v0

    .line 883
    .line 884
    const v0, -0x5b2a1cd4

    .line 885
    .line 886
    .line 887
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 888
    .line 889
    .line 890
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 891
    .line 892
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 893
    .line 894
    .line 895
    move-result-object v21

    .line 896
    move-object/from16 v27, v10

    .line 897
    .line 898
    move-object/from16 v10, v21

    .line 899
    .line 900
    check-cast v10, Lbc/l;

    .line 901
    .line 902
    iget-object v10, v10, Lbc/l;->a:Loi/q;

    .line 903
    .line 904
    move-object/from16 v21, v1

    .line 905
    .line 906
    sget-object v1, LW8/c;->b:LW8/c;

    .line 907
    .line 908
    move-object/from16 v28, v6

    .line 909
    .line 910
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 911
    .line 912
    .line 913
    move-result-object v6

    .line 914
    invoke-interface {v10, v1, v4, v6}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 915
    .line 916
    .line 917
    move-result-object v1

    .line 918
    check-cast v1, LW8/b;

    .line 919
    .line 920
    iget v1, v1, LW8/b;->c:F

    .line 921
    .line 922
    float-to-int v1, v1

    .line 923
    const/4 v6, 0x0

    .line 924
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 925
    .line 926
    .line 927
    const v6, -0x1d7a33a4

    .line 928
    .line 929
    .line 930
    invoke-virtual {v4, v6}, Lz0/q;->P(I)V

    .line 931
    .line 932
    .line 933
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 934
    .line 935
    .line 936
    move-result-object v6

    .line 937
    check-cast v6, Lbc/l;

    .line 938
    .line 939
    iget-object v6, v6, Lbc/l;->a:Loi/q;

    .line 940
    .line 941
    sget-object v10, LW8/c;->lsm6:LW8/c;

    .line 942
    .line 943
    move/from16 v29, v1

    .line 944
    .line 945
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 946
    .line 947
    .line 948
    move-result-object v1

    .line 949
    invoke-interface {v6, v10, v4, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 950
    .line 951
    .line 952
    move-result-object v1

    .line 953
    check-cast v1, LW8/b;

    .line 954
    .line 955
    iget v1, v1, LW8/b;->c:F

    .line 956
    .line 957
    float-to-int v1, v1

    .line 958
    const/4 v6, 0x0

    .line 959
    invoke-virtual {v4, v6}, Lz0/q;->Y(Z)V

    .line 960
    .line 961
    .line 962
    invoke-virtual {v3}, Lcom/apple/android/music/common/BaseActivityFragment;->isDownloadedMusicMode()Z

    .line 963
    .line 964
    .line 965
    move-result v6

    .line 966
    if-eqz v6, :cond_1e

    .line 967
    .line 968
    instance-of v6, v3, Lcom/apple/android/music/library3/LibraryDownloadsComposeContentFragment;

    .line 969
    .line 970
    if-eqz v6, :cond_1e

    .line 971
    .line 972
    const/4 v6, 0x1

    .line 973
    goto :goto_c

    .line 974
    :cond_1e
    const/4 v6, 0x0

    .line 975
    :goto_c
    sget-object v10, LO0/i$a;->a:LO0/i$a;

    .line 976
    .line 977
    invoke-static {v2, v7}, Lcom/google/android/gms/internal/measurement/j2;->g(Lu0/m;Z)LO0/i;

    .line 978
    .line 979
    .line 980
    move-result-object v7

    .line 981
    move-object/from16 v30, v2

    .line 982
    .line 983
    sget-object v2, LO0/c$a;->a:LO0/e;

    .line 984
    .line 985
    move/from16 v31, v1

    .line 986
    .line 987
    const/4 v1, 0x0

    .line 988
    invoke-static {v2, v1}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 989
    .line 990
    .line 991
    move-result-object v2

    .line 992
    move-object/from16 v32, v2

    .line 993
    .line 994
    iget-wide v1, v4, Lz0/q;->T:J

    .line 995
    .line 996
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 997
    .line 998
    .line 999
    move-result v1

    .line 1000
    invoke-virtual {v4}, Lz0/q;->T()Lz0/J0;

    .line 1001
    .line 1002
    .line 1003
    move-result-object v2

    .line 1004
    invoke-static {v7, v4}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 1005
    .line 1006
    .line 1007
    move-result-object v7

    .line 1008
    sget-object v33, Lo1/g;->I:Lo1/g$a;

    .line 1009
    .line 1010
    invoke-virtual/range {v33 .. v33}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1011
    .line 1012
    .line 1013
    move/from16 v33, v1

    .line 1014
    .line 1015
    sget-object v1, Lo1/g$a;->b:Lo1/E$a;

    .line 1016
    .line 1017
    invoke-virtual {v4}, Lz0/q;->G()V

    .line 1018
    .line 1019
    .line 1020
    move/from16 v34, v5

    .line 1021
    .line 1022
    iget-boolean v5, v4, Lz0/q;->S:Z

    .line 1023
    .line 1024
    if-eqz v5, :cond_1f

    .line 1025
    .line 1026
    invoke-virtual {v4, v1}, Lz0/q;->H(Loi/a;)V

    .line 1027
    .line 1028
    .line 1029
    goto :goto_d

    .line 1030
    :cond_1f
    invoke-virtual {v4}, Lz0/q;->r()V

    .line 1031
    .line 1032
    .line 1033
    :goto_d
    sget-object v1, Lo1/g$a;->f:Lo1/g$a$c;

    .line 1034
    .line 1035
    move-object/from16 v5, v32

    .line 1036
    .line 1037
    invoke-static {v5, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1038
    .line 1039
    .line 1040
    sget-object v1, Lo1/g$a;->e:Lo1/g$a$e;

    .line 1041
    .line 1042
    invoke-static {v2, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1043
    .line 1044
    .line 1045
    invoke-static/range {v33 .. v33}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v1

    .line 1049
    sget-object v2, Lo1/g$a;->g:Lo1/g$a$b;

    .line 1050
    .line 1051
    invoke-static {v4, v1, v2}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 1052
    .line 1053
    .line 1054
    sget-object v1, Lo1/g$a;->h:Lo1/g$a$a;

    .line 1055
    .line 1056
    invoke-static {v4, v1}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 1057
    .line 1058
    .line 1059
    sget-object v1, Lo1/g$a;->d:Lo1/g$a$d;

    .line 1060
    .line 1061
    invoke-static {v7, v1, v4}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 1062
    .line 1063
    .line 1064
    sget-object v1, LS/q;->a:LS/q;

    .line 1065
    .line 1066
    sget-object v2, LSb/v;->a:LSb/v;

    .line 1067
    .line 1068
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1069
    .line 1070
    .line 1071
    const/4 v2, 0x0

    .line 1072
    const/16 v5, 0x180

    .line 1073
    .line 1074
    const/4 v7, 0x2

    .line 1075
    invoke-static {v8, v2, v4, v5, v7}, LSb/v;->e(ZFLz0/n;II)LS/T0;

    .line 1076
    .line 1077
    .line 1078
    move-result-object v32

    .line 1079
    new-instance v5, LV/b$a;

    .line 1080
    .line 1081
    const/16 v7, 0xc

    .line 1082
    .line 1083
    invoke-direct {v5, v7}, LV/b$a;-><init>(I)V

    .line 1084
    .line 1085
    .line 1086
    sget-object v7, LS/e;->a:LS/e$k;

    .line 1087
    .line 1088
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1089
    .line 1090
    .line 1091
    move-result-object v7

    .line 1092
    check-cast v7, Lbc/l;

    .line 1093
    .line 1094
    iget v7, v7, Lbc/l;->c:F

    .line 1095
    .line 1096
    invoke-static {v7}, LS/e;->g(F)LS/e$j;

    .line 1097
    .line 1098
    .line 1099
    move-result-object v33

    .line 1100
    invoke-virtual {v4, v0}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 1101
    .line 1102
    .line 1103
    move-result-object v0

    .line 1104
    check-cast v0, Lbc/l;

    .line 1105
    .line 1106
    iget v0, v0, Lbc/l;->b:F

    .line 1107
    .line 1108
    const/4 v7, 0x2

    .line 1109
    invoke-static {v10, v0, v2, v7}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 1110
    .line 1111
    .line 1112
    move-result-object v0

    .line 1113
    move/from16 v7, p1

    .line 1114
    .line 1115
    invoke-static {v0, v11, v2, v7}, LGj/f;->k(LO0/i;Lmh/w;FI)LO0/i;

    .line 1116
    .line 1117
    .line 1118
    move-result-object v35

    .line 1119
    const v0, 0x365449fc

    .line 1120
    .line 1121
    .line 1122
    invoke-virtual {v4, v0}, Lz0/q;->P(I)V

    .line 1123
    .line 1124
    .line 1125
    invoke-virtual {v4, v9}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1126
    .line 1127
    .line 1128
    move-result v0

    .line 1129
    invoke-virtual {v4, v8}, Lz0/q;->c(Z)Z

    .line 1130
    .line 1131
    .line 1132
    move-result v2

    .line 1133
    or-int/2addr v0, v2

    .line 1134
    invoke-virtual {v4, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 1135
    .line 1136
    .line 1137
    move-result v2

    .line 1138
    or-int/2addr v0, v2

    .line 1139
    invoke-virtual {v4, v12}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1140
    .line 1141
    .line 1142
    move-result v2

    .line 1143
    or-int/2addr v0, v2

    .line 1144
    invoke-virtual {v4, v11}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1145
    .line 1146
    .line 1147
    move-result v2

    .line 1148
    or-int/2addr v0, v2

    .line 1149
    invoke-virtual {v4, v6}, Lz0/q;->c(Z)Z

    .line 1150
    .line 1151
    .line 1152
    move-result v2

    .line 1153
    or-int/2addr v0, v2

    .line 1154
    invoke-virtual {v4, v13}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1155
    .line 1156
    .line 1157
    move-result v2

    .line 1158
    or-int/2addr v0, v2

    .line 1159
    invoke-virtual {v4, v14}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1160
    .line 1161
    .line 1162
    move-result v2

    .line 1163
    or-int/2addr v0, v2

    .line 1164
    invoke-virtual {v4, v15}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1165
    .line 1166
    .line 1167
    move-result v2

    .line 1168
    or-int/2addr v0, v2

    .line 1169
    move/from16 v7, v34

    .line 1170
    .line 1171
    invoke-virtual {v4, v7}, Lz0/q;->c(Z)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v2

    .line 1175
    or-int/2addr v0, v2

    .line 1176
    move-object/from16 v2, v28

    .line 1177
    .line 1178
    invoke-virtual {v4, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1179
    .line 1180
    .line 1181
    move-result v17

    .line 1182
    or-int v0, v0, v17

    .line 1183
    .line 1184
    move/from16 p1, v0

    .line 1185
    .line 1186
    move/from16 v0, v31

    .line 1187
    .line 1188
    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    .line 1189
    .line 1190
    .line 1191
    move-result v17

    .line 1192
    or-int v17, p1, v17

    .line 1193
    .line 1194
    move-object/from16 v0, v21

    .line 1195
    .line 1196
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1197
    .line 1198
    .line 1199
    move-result v21

    .line 1200
    or-int v17, v17, v21

    .line 1201
    .line 1202
    move-object/from16 v21, v0

    .line 1203
    .line 1204
    move-object/from16 v0, v25

    .line 1205
    .line 1206
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1207
    .line 1208
    .line 1209
    move-result v25

    .line 1210
    or-int v17, v17, v25

    .line 1211
    .line 1212
    move-object/from16 v25, v0

    .line 1213
    .line 1214
    move-object/from16 v0, v24

    .line 1215
    .line 1216
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1217
    .line 1218
    .line 1219
    move-result v24

    .line 1220
    or-int v17, v17, v24

    .line 1221
    .line 1222
    move-object/from16 v24, v0

    .line 1223
    .line 1224
    move-object/from16 v0, v23

    .line 1225
    .line 1226
    invoke-virtual {v4, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 1227
    .line 1228
    .line 1229
    move-result v23

    .line 1230
    or-int v17, v17, v23

    .line 1231
    .line 1232
    move-object/from16 v23, v0

    .line 1233
    .line 1234
    move/from16 v0, v29

    .line 1235
    .line 1236
    invoke-virtual {v4, v0}, Lz0/q;->e(I)Z

    .line 1237
    .line 1238
    .line 1239
    move-result v28

    .line 1240
    or-int v17, v17, v28

    .line 1241
    .line 1242
    invoke-virtual {v4}, Lz0/q;->A()Ljava/lang/Object;

    .line 1243
    .line 1244
    .line 1245
    move-result-object v0

    .line 1246
    move-object/from16 p1, v1

    .line 1247
    .line 1248
    if-nez v17, :cond_21

    .line 1249
    .line 1250
    move-object/from16 v1, v27

    .line 1251
    .line 1252
    if-ne v0, v1, :cond_20

    .line 1253
    .line 1254
    goto :goto_e

    .line 1255
    :cond_20
    move-object/from16 v38, p1

    .line 1256
    .line 1257
    move-object v15, v4

    .line 1258
    move-object/from16 v21, v5

    .line 1259
    .line 1260
    move/from16 v19, v6

    .line 1261
    .line 1262
    move v3, v8

    .line 1263
    move-object/from16 v37, v10

    .line 1264
    .line 1265
    move-object v2, v11

    .line 1266
    move-object v1, v12

    .line 1267
    goto :goto_f

    .line 1268
    :cond_21
    :goto_e
    new-instance v0, Lcom/apple/android/music/library3/f;

    .line 1269
    .line 1270
    move-object/from16 v1, v21

    .line 1271
    .line 1272
    move-object/from16 v21, v5

    .line 1273
    .line 1274
    move-object v5, v1

    .line 1275
    move-object/from16 v38, p1

    .line 1276
    .line 1277
    move-object/from16 v17, v2

    .line 1278
    .line 1279
    move-object/from16 v36, v4

    .line 1280
    .line 1281
    move v2, v6

    .line 1282
    move/from16 v16, v7

    .line 1283
    .line 1284
    move v1, v8

    .line 1285
    move-object/from16 v37, v10

    .line 1286
    .line 1287
    move-object/from16 v19, v23

    .line 1288
    .line 1289
    move-object/from16 v7, v24

    .line 1290
    .line 1291
    move-object/from16 v6, v25

    .line 1292
    .line 1293
    move/from16 v8, v29

    .line 1294
    .line 1295
    move/from16 v4, v31

    .line 1296
    .line 1297
    move-object v10, v9

    .line 1298
    move-object/from16 v9, v22

    .line 1299
    .line 1300
    invoke-direct/range {v0 .. v19}, Lcom/apple/android/music/library3/f;-><init>(ZZLcom/apple/android/music/library3/LibraryComposeContentFragment;ILCk/c0;Loi/a;LCk/c0;ILz0/r0;Lz0/t0;Lmh/w;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;ZLz0/t0;Lz0/D1;Lz0/t0;)V

    .line 1301
    .line 1302
    .line 1303
    move v3, v1

    .line 1304
    move/from16 v19, v2

    .line 1305
    .line 1306
    move-object v2, v11

    .line 1307
    move-object v1, v12

    .line 1308
    move-object/from16 v15, v36

    .line 1309
    .line 1310
    invoke-virtual {v15, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 1311
    .line 1312
    .line 1313
    :goto_f
    move-object v14, v0

    .line 1314
    check-cast v14, Loi/l;

    .line 1315
    .line 1316
    const/4 v7, 0x0

    .line 1317
    invoke-virtual {v15, v7}, Lz0/q;->Y(Z)V

    .line 1318
    .line 1319
    .line 1320
    const/4 v13, 0x0

    .line 1321
    const/16 v16, 0x0

    .line 1322
    .line 1323
    const/4 v9, 0x0

    .line 1324
    const/4 v11, 0x0

    .line 1325
    const/4 v12, 0x0

    .line 1326
    const/16 v17, 0x3b0

    .line 1327
    .line 1328
    move-object/from16 v7, v20

    .line 1329
    .line 1330
    move-object/from16 v5, v21

    .line 1331
    .line 1332
    move-object/from16 v8, v32

    .line 1333
    .line 1334
    move-object/from16 v10, v33

    .line 1335
    .line 1336
    move-object/from16 v6, v35

    .line 1337
    .line 1338
    invoke-static/range {v5 .. v17}, LV/h;->a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 1339
    .line 1340
    .line 1341
    sget-object v0, LRb/n;->b:Lz0/E1;

    .line 1342
    .line 1343
    invoke-virtual {v0, v2}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 1344
    .line 1345
    .line 1346
    move-result-object v6

    .line 1347
    new-instance v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;

    .line 1348
    .line 1349
    move-object/from16 v4, p0

    .line 1350
    .line 1351
    move-object v5, v1

    .line 1352
    move v2, v3

    .line 1353
    move/from16 v1, v19

    .line 1354
    .line 1355
    move-object/from16 v3, v20

    .line 1356
    .line 1357
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$f;-><init>(ZZLV/Z;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;)V

    .line 1358
    .line 1359
    .line 1360
    move-object v3, v4

    .line 1361
    const v1, -0x2d0b40a1

    .line 1362
    .line 1363
    .line 1364
    const/4 v2, 0x1

    .line 1365
    invoke-static {v1, v2, v0, v15}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 1366
    .line 1367
    .line 1368
    move-result-object v0

    .line 1369
    const/16 v1, 0x38

    .line 1370
    .line 1371
    invoke-static {v6, v0, v15, v1}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 1372
    .line 1373
    .line 1374
    sget-object v0, LO0/c$a;->b:LO0/e;

    .line 1375
    .line 1376
    move-object/from16 v1, v37

    .line 1377
    .line 1378
    move-object/from16 v4, v38

    .line 1379
    .line 1380
    invoke-virtual {v4, v1, v0}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 1381
    .line 1382
    .line 1383
    move-result-object v0

    .line 1384
    sget-object v1, LS/w1;->x:Ljava/util/WeakHashMap;

    .line 1385
    .line 1386
    invoke-static {v15}, LS/w1$a;->c(Lz0/n;)LS/w1;

    .line 1387
    .line 1388
    .line 1389
    move-result-object v1

    .line 1390
    new-instance v4, LS/z0;

    .line 1391
    .line 1392
    iget-object v1, v1, LS/w1;->l:LS/k1;

    .line 1393
    .line 1394
    const/16 v5, 0x10

    .line 1395
    .line 1396
    invoke-direct {v4, v1, v5}, LS/z0;-><init>(LS/t1;I)V

    .line 1397
    .line 1398
    .line 1399
    invoke-static {v0, v4}, LS/y1;->c(LO0/i;LS/t1;)LO0/i;

    .line 1400
    .line 1401
    .line 1402
    move-result-object v7

    .line 1403
    invoke-interface/range {v26 .. v26}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 1404
    .line 1405
    .line 1406
    move-result-object v0

    .line 1407
    check-cast v0, Ljava/lang/Boolean;

    .line 1408
    .line 1409
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 1410
    .line 1411
    .line 1412
    move-result v5

    .line 1413
    const-wide/16 v8, 0x0

    .line 1414
    .line 1415
    const-wide/16 v10, 0x0

    .line 1416
    .line 1417
    const/16 v13, 0x40

    .line 1418
    .line 1419
    move-object v12, v15

    .line 1420
    move-object/from16 v6, v30

    .line 1421
    .line 1422
    invoke-static/range {v5 .. v13}, Lu0/h;->b(ZLu0/m;LO0/i;JJLz0/n;I)V

    .line 1423
    .line 1424
    .line 1425
    invoke-virtual {v15, v2}, Lz0/q;->Y(Z)V

    .line 1426
    .line 1427
    .line 1428
    :goto_10
    invoke-virtual {v15}, Lz0/q;->a0()Lz0/S0;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v0

    .line 1432
    if-eqz v0, :cond_22

    .line 1433
    .line 1434
    new-instance v1, Lcom/apple/android/music/library3/g;

    .line 1435
    .line 1436
    move/from16 v2, p2

    .line 1437
    .line 1438
    invoke-direct {v1, v3, v2}, Lcom/apple/android/music/library3/g;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;I)V

    .line 1439
    .line 1440
    .line 1441
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 1442
    .line 1443
    :cond_22
    return-void
.end method

.method public final x1(Ljava/lang/String;Ljava/util/List;Lmh/w;Lz0/n;I)V
    .locals 30
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;",
            "Lmh/w;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v4, p3

    .line 6
    .line 7
    const v0, 0x18043c5a

    .line 8
    .line 9
    .line 10
    move-object/from16 v2, p4

    .line 11
    .line 12
    invoke-interface {v2, v0}, Lz0/n;->i(I)Lz0/q;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object/from16 v2, p1

    .line 17
    .line 18
    invoke-virtual {v0, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    if-eqz v5, :cond_0

    .line 23
    .line 24
    const/4 v5, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v5, 0x2

    .line 27
    :goto_0
    or-int v5, p5, v5

    .line 28
    .line 29
    invoke-virtual {v0, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    const/16 v6, 0x20

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/16 v6, 0x10

    .line 39
    .line 40
    :goto_1
    or-int/2addr v5, v6

    .line 41
    invoke-virtual {v0, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    const/16 v6, 0x100

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_2
    const/16 v6, 0x80

    .line 51
    .line 52
    :goto_2
    or-int/2addr v5, v6

    .line 53
    invoke-virtual {v0, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_3

    .line 58
    .line 59
    const/16 v6, 0x800

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v6, 0x400

    .line 63
    .line 64
    :goto_3
    or-int/2addr v5, v6

    .line 65
    and-int/lit16 v6, v5, 0x493

    .line 66
    .line 67
    const/16 v7, 0x492

    .line 68
    .line 69
    if-ne v6, v7, :cond_5

    .line 70
    .line 71
    invoke-virtual {v0}, Lz0/q;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-nez v6, :cond_4

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_4
    invoke-virtual {v0}, Lz0/q;->I()V

    .line 79
    .line 80
    .line 81
    move-object v5, v0

    .line 82
    goto/16 :goto_8

    .line 83
    .line 84
    :cond_5
    :goto_4
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 85
    .line 86
    sget-object v7, LS/e;->c:LS/e$l;

    .line 87
    .line 88
    sget-object v8, LO0/c$a;->m:LO0/e$a;

    .line 89
    .line 90
    const/4 v9, 0x0

    .line 91
    invoke-static {v7, v8, v0, v9}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    iget-wide v8, v0, Lz0/q;->T:J

    .line 96
    .line 97
    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-static {v6, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 106
    .line 107
    .line 108
    move-result-object v10

    .line 109
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 110
    .line 111
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    .line 113
    .line 114
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 115
    .line 116
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 117
    .line 118
    .line 119
    iget-boolean v12, v0, Lz0/q;->S:Z

    .line 120
    .line 121
    if-eqz v12, :cond_6

    .line 122
    .line 123
    invoke-virtual {v0, v11}, Lz0/q;->H(Loi/a;)V

    .line 124
    .line 125
    .line 126
    goto :goto_5

    .line 127
    :cond_6
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 128
    .line 129
    .line 130
    :goto_5
    sget-object v12, Lo1/g$a;->f:Lo1/g$a$c;

    .line 131
    .line 132
    invoke-static {v7, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 133
    .line 134
    .line 135
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 136
    .line 137
    invoke-static {v9, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v8

    .line 144
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 145
    .line 146
    invoke-static {v0, v8, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 147
    .line 148
    .line 149
    sget-object v8, Lo1/g$a;->h:Lo1/g$a$a;

    .line 150
    .line 151
    invoke-static {v0, v8}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 152
    .line 153
    .line 154
    sget-object v13, Lo1/g$a;->d:Lo1/g$a$d;

    .line 155
    .line 156
    invoke-static {v10, v13, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 157
    .line 158
    .line 159
    const v10, 0x7f070602

    .line 160
    .line 161
    .line 162
    invoke-static {v0, v10}, LE1/M;->f(Lz0/n;I)F

    .line 163
    .line 164
    .line 165
    move-result v10

    .line 166
    invoke-static {v6, v10}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    invoke-static {v10, v0}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 171
    .line 172
    .line 173
    sget-object v10, LO0/c$a;->k:LO0/e$b;

    .line 174
    .line 175
    sget-object v14, LS/e;->a:LS/e$k;

    .line 176
    .line 177
    const/16 v15, 0x30

    .line 178
    .line 179
    invoke-static {v14, v10, v0, v15}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 180
    .line 181
    .line 182
    move-result-object v10

    .line 183
    iget-wide v14, v0, Lz0/q;->T:J

    .line 184
    .line 185
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 186
    .line 187
    .line 188
    move-result v14

    .line 189
    invoke-virtual {v0}, Lz0/q;->T()Lz0/J0;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    invoke-static {v6, v0}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    invoke-virtual {v0}, Lz0/q;->G()V

    .line 198
    .line 199
    .line 200
    move/from16 p4, v5

    .line 201
    .line 202
    iget-boolean v5, v0, Lz0/q;->S:Z

    .line 203
    .line 204
    if-eqz v5, :cond_7

    .line 205
    .line 206
    invoke-virtual {v0, v11}, Lz0/q;->H(Loi/a;)V

    .line 207
    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_7
    invoke-virtual {v0}, Lz0/q;->r()V

    .line 211
    .line 212
    .line 213
    :goto_6
    invoke-static {v10, v12, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 214
    .line 215
    .line 216
    invoke-static {v15, v7, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 217
    .line 218
    .line 219
    invoke-static {v14, v0, v9, v0, v8}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v2, v13, v0}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 223
    .line 224
    .line 225
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 226
    .line 227
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    check-cast v2, Lbc/g;

    .line 232
    .line 233
    iget-object v2, v2, Lbc/g;->b:Lg8/a;

    .line 234
    .line 235
    invoke-virtual {v2, v0}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 236
    .line 237
    .line 238
    move-result-object v25

    .line 239
    sget-object v2, LRb/n;->d:Lz0/E1;

    .line 240
    .line 241
    invoke-virtual {v0, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    check-cast v2, Lbc/a;

    .line 246
    .line 247
    iget-wide v7, v2, Lbc/a;->z:J

    .line 248
    .line 249
    const-string v2, "library_header"

    .line 250
    .line 251
    invoke-static {v6, v2, v0}, Lcom/apple/android/music/utils/ExtensionsKt;->b(LO0/i;Ljava/lang/String;Lz0/n;)LO0/i;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    const/high16 v5, 0x3f800000    # 1.0f

    .line 256
    .line 257
    float-to-double v9, v5

    .line 258
    const-wide/16 v11, 0x0

    .line 259
    .line 260
    cmpl-double v9, v9, v11

    .line 261
    .line 262
    if-lez v9, :cond_8

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_8
    const-string v9, "invalid weight; must be greater than zero"

    .line 266
    .line 267
    invoke-static {v9}, LT/a;->a(Ljava/lang/String;)V

    .line 268
    .line 269
    .line 270
    :goto_7
    new-instance v9, LS/x0;

    .line 271
    .line 272
    const/4 v10, 0x1

    .line 273
    invoke-direct {v9, v5, v10}, LS/x0;-><init>(FZ)V

    .line 274
    .line 275
    .line 276
    invoke-interface {v2, v9}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 277
    .line 278
    .line 279
    move-result-object v2

    .line 280
    and-int/lit8 v27, p4, 0xe

    .line 281
    .line 282
    const/16 v23, 0x0

    .line 283
    .line 284
    const/16 v24, 0x0

    .line 285
    .line 286
    move v5, v10

    .line 287
    const-wide/16 v9, 0x0

    .line 288
    .line 289
    const/4 v11, 0x0

    .line 290
    const/4 v12, 0x0

    .line 291
    const/4 v13, 0x0

    .line 292
    const-wide/16 v14, 0x0

    .line 293
    .line 294
    const/16 v16, 0x0

    .line 295
    .line 296
    const/16 v17, 0x0

    .line 297
    .line 298
    const-wide/16 v18, 0x0

    .line 299
    .line 300
    const/16 v20, 0x0

    .line 301
    .line 302
    const/16 v21, 0x0

    .line 303
    .line 304
    const/16 v22, 0x0

    .line 305
    .line 306
    const/16 v28, 0x0

    .line 307
    .line 308
    const v29, 0x1fff8

    .line 309
    .line 310
    .line 311
    move-object/from16 v26, v0

    .line 312
    .line 313
    move-object v0, v6

    .line 314
    move-object v6, v2

    .line 315
    move v2, v5

    .line 316
    move-object/from16 v5, p1

    .line 317
    .line 318
    invoke-static/range {v5 .. v29}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 319
    .line 320
    .line 321
    move-object/from16 v5, v26

    .line 322
    .line 323
    sget-object v6, LRb/n;->b:Lz0/E1;

    .line 324
    .line 325
    invoke-virtual {v6, v4}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 326
    .line 327
    .line 328
    move-result-object v6

    .line 329
    new-instance v7, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;

    .line 330
    .line 331
    invoke-direct {v7, v1, v3}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/util/List;)V

    .line 332
    .line 333
    .line 334
    const v8, -0x49d00d00

    .line 335
    .line 336
    .line 337
    invoke-static {v8, v2, v7, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 338
    .line 339
    .line 340
    move-result-object v7

    .line 341
    const/16 v8, 0x38

    .line 342
    .line 343
    invoke-static {v6, v7, v5, v8}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 347
    .line 348
    .line 349
    const v6, 0x7f070601

    .line 350
    .line 351
    .line 352
    invoke-static {v5, v6}, LE1/M;->f(Lz0/n;I)F

    .line 353
    .line 354
    .line 355
    move-result v6

    .line 356
    invoke-static {v0, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    invoke-static {v0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 361
    .line 362
    .line 363
    invoke-virtual {v5, v2}, Lz0/q;->Y(Z)V

    .line 364
    .line 365
    .line 366
    :goto_8
    invoke-virtual {v5}, Lz0/q;->a0()Lz0/S0;

    .line 367
    .line 368
    .line 369
    move-result-object v6

    .line 370
    if-eqz v6, :cond_9

    .line 371
    .line 372
    new-instance v0, Lcom/apple/android/music/library3/k;

    .line 373
    .line 374
    move-object/from16 v2, p1

    .line 375
    .line 376
    move/from16 v5, p5

    .line 377
    .line 378
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/library3/k;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;Ljava/util/List;Lmh/w;I)V

    .line 379
    .line 380
    .line 381
    iput-object v0, v6, Lz0/S0;->d:Loi/p;

    .line 382
    .line 383
    :cond_9
    return-void
.end method

.method public final y()LNj/r0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->L:LNj/J0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y1(Lcom/apple/android/music/library3/G;Lz0/n;I)V
    .locals 31

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    const v2, 0x2ee96fd3

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v12

    .line 14
    and-int/lit8 v2, v1, 0x6

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    const/4 v4, 0x4

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v12, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    move v2, v4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v2, v3

    .line 29
    :goto_0
    or-int/2addr v2, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v2, v1

    .line 32
    :goto_1
    and-int/lit8 v5, v2, 0x3

    .line 33
    .line 34
    if-ne v5, v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {v12}, Lz0/q;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_2
    invoke-virtual {v12}, Lz0/q;->I()V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_6

    .line 47
    .line 48
    :cond_3
    :goto_2
    sget-object v14, LO0/i$a;->a:LO0/i$a;

    .line 49
    .line 50
    const/high16 v3, 0x3f800000    # 1.0f

    .line 51
    .line 52
    invoke-static {v14, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 53
    .line 54
    .line 55
    move-result-object v5

    .line 56
    sget-object v6, LS/e;->e:LS/e$c;

    .line 57
    .line 58
    sget-object v7, LO0/c$a;->n:LO0/e$a;

    .line 59
    .line 60
    const/16 v8, 0x36

    .line 61
    .line 62
    invoke-static {v6, v7, v12, v8}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    iget-wide v7, v12, Lz0/q;->T:J

    .line 67
    .line 68
    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    .line 69
    .line 70
    .line 71
    move-result v7

    .line 72
    invoke-virtual {v12}, Lz0/q;->T()Lz0/J0;

    .line 73
    .line 74
    .line 75
    move-result-object v8

    .line 76
    invoke-static {v5, v12}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    sget-object v9, Lo1/g;->I:Lo1/g$a;

    .line 81
    .line 82
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    sget-object v9, Lo1/g$a;->b:Lo1/E$a;

    .line 86
    .line 87
    invoke-virtual {v12}, Lz0/q;->G()V

    .line 88
    .line 89
    .line 90
    iget-boolean v10, v12, Lz0/q;->S:Z

    .line 91
    .line 92
    if-eqz v10, :cond_4

    .line 93
    .line 94
    invoke-virtual {v12, v9}, Lz0/q;->H(Loi/a;)V

    .line 95
    .line 96
    .line 97
    goto :goto_3

    .line 98
    :cond_4
    invoke-virtual {v12}, Lz0/q;->r()V

    .line 99
    .line 100
    .line 101
    :goto_3
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 102
    .line 103
    invoke-static {v6, v9, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 104
    .line 105
    .line 106
    sget-object v6, Lo1/g$a;->e:Lo1/g$a$e;

    .line 107
    .line 108
    invoke-static {v8, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    sget-object v7, Lo1/g$a;->g:Lo1/g$a$b;

    .line 116
    .line 117
    invoke-static {v12, v6, v7}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 118
    .line 119
    .line 120
    sget-object v6, Lo1/g$a;->h:Lo1/g$a$a;

    .line 121
    .line 122
    invoke-static {v12, v6}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 123
    .line 124
    .line 125
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 126
    .line 127
    invoke-static {v5, v6, v12}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 128
    .line 129
    .line 130
    const/4 v15, 0x1

    .line 131
    const/4 v13, 0x0

    .line 132
    iget-boolean v5, v0, Lcom/apple/android/music/library3/G;->b:Z

    .line 133
    .line 134
    const v6, 0x7f0603dc

    .line 135
    .line 136
    .line 137
    const v7, 0x7f06010f

    .line 138
    .line 139
    .line 140
    const/16 v8, 0x50

    .line 141
    .line 142
    const v9, 0x7f0705ab

    .line 143
    .line 144
    .line 145
    if-eqz v5, :cond_5

    .line 146
    .line 147
    const v2, -0x3e64f116

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12, v2}, Lz0/q;->P(I)V

    .line 151
    .line 152
    .line 153
    invoke-static {v12, v9}, LE1/M;->f(Lz0/n;I)F

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    int-to-float v4, v8

    .line 158
    invoke-static {v14, v4, v2}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    invoke-static {v2, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 163
    .line 164
    .line 165
    move-result-object v2

    .line 166
    sget-object v3, LRb/n;->f:Lz0/E1;

    .line 167
    .line 168
    invoke-virtual {v12, v3}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    check-cast v3, Lbc/f;

    .line 173
    .line 174
    iget-object v3, v3, Lbc/f;->e:La0/g;

    .line 175
    .line 176
    invoke-static {v2, v3}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-static {v12, v7}, Lu1/a;->a(Lz0/n;I)J

    .line 181
    .line 182
    .line 183
    move-result-wide v4

    .line 184
    invoke-static {v12, v6}, Lu1/a;->a(Lz0/n;I)J

    .line 185
    .line 186
    .line 187
    move-result-wide v6

    .line 188
    int-to-float v9, v13

    .line 189
    move-object/from16 v24, v12

    .line 190
    .line 191
    const/16 v12, 0x8

    .line 192
    .line 193
    const/4 v8, 0x0

    .line 194
    const/16 v11, 0x6000

    .line 195
    .line 196
    move-object/from16 v10, v24

    .line 197
    .line 198
    invoke-static/range {v3 .. v12}, Lw0/w3;->d(LO0/i;JJIFLz0/n;II)V

    .line 199
    .line 200
    .line 201
    move-object v12, v10

    .line 202
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 203
    .line 204
    .line 205
    move v2, v13

    .line 206
    goto/16 :goto_5

    .line 207
    .line 208
    :cond_5
    const v5, -0x3e5bb0bc

    .line 209
    .line 210
    .line 211
    invoke-virtual {v12, v5}, Lz0/q;->P(I)V

    .line 212
    .line 213
    .line 214
    invoke-static {v12, v9}, LE1/M;->f(Lz0/n;I)F

    .line 215
    .line 216
    .line 217
    move-result v5

    .line 218
    int-to-float v8, v8

    .line 219
    invoke-static {v14, v8, v5}, LS/O0;->g(LO0/i;FF)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    invoke-static {v5, v3}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    sget-object v5, LRb/n;->f:Lz0/E1;

    .line 228
    .line 229
    invoke-virtual {v12, v5}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 230
    .line 231
    .line 232
    move-result-object v5

    .line 233
    check-cast v5, Lbc/f;

    .line 234
    .line 235
    iget-object v5, v5, Lbc/f;->e:La0/g;

    .line 236
    .line 237
    invoke-static {v3, v5}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 238
    .line 239
    .line 240
    move-result-object v3

    .line 241
    invoke-static {v12, v7}, Lu1/a;->a(Lz0/n;I)J

    .line 242
    .line 243
    .line 244
    move-result-wide v7

    .line 245
    invoke-static {v12, v6}, Lu1/a;->a(Lz0/n;I)J

    .line 246
    .line 247
    .line 248
    move-result-wide v5

    .line 249
    int-to-float v10, v13

    .line 250
    const v9, 0x58d3faf9

    .line 251
    .line 252
    .line 253
    invoke-virtual {v12, v9}, Lz0/q;->P(I)V

    .line 254
    .line 255
    .line 256
    and-int/lit8 v2, v2, 0xe

    .line 257
    .line 258
    if-ne v2, v4, :cond_6

    .line 259
    .line 260
    move v2, v15

    .line 261
    goto :goto_4

    .line 262
    :cond_6
    move v2, v13

    .line 263
    :goto_4
    invoke-virtual {v12}, Lz0/q;->A()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v4

    .line 267
    sget-object v9, Lz0/n$a;->a:Lz0/n$a$a;

    .line 268
    .line 269
    if-nez v2, :cond_7

    .line 270
    .line 271
    if-ne v4, v9, :cond_8

    .line 272
    .line 273
    :cond_7
    new-instance v4, LSa/p;

    .line 274
    .line 275
    const/4 v2, 0x3

    .line 276
    invoke-direct {v4, v0, v2}, LSa/p;-><init>(Ljava/lang/Object;I)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {v12, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 280
    .line 281
    .line 282
    :cond_8
    check-cast v4, Loi/a;

    .line 283
    .line 284
    const v2, 0x58d41482

    .line 285
    .line 286
    .line 287
    invoke-static {v2, v12, v13}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 288
    .line 289
    .line 290
    move-result-object v2

    .line 291
    if-ne v2, v9, :cond_9

    .line 292
    .line 293
    new-instance v2, LSb/A2;

    .line 294
    .line 295
    const/4 v9, 0x4

    .line 296
    invoke-direct {v2, v9}, LSb/A2;-><init>(I)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v12, v2}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 300
    .line 301
    .line 302
    :cond_9
    move-object v11, v2

    .line 303
    check-cast v11, Loi/l;

    .line 304
    .line 305
    invoke-virtual {v12, v13}, Lz0/q;->Y(Z)V

    .line 306
    .line 307
    .line 308
    move v2, v13

    .line 309
    const/high16 v13, 0x1b0000

    .line 310
    .line 311
    const/4 v9, 0x0

    .line 312
    move-object/from16 v29, v4

    .line 313
    .line 314
    move-object v4, v3

    .line 315
    move-object/from16 v3, v29

    .line 316
    .line 317
    move-wide/from16 v29, v7

    .line 318
    .line 319
    move-wide v7, v5

    .line 320
    move-wide/from16 v5, v29

    .line 321
    .line 322
    invoke-static/range {v3 .. v13}, Lw0/w3;->c(Loi/a;LO0/i;JJIFLoi/l;Lz0/n;I)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 326
    .line 327
    .line 328
    :goto_5
    const v3, 0x7f0700e6

    .line 329
    .line 330
    .line 331
    invoke-static {v12, v3}, LE1/M;->f(Lz0/n;I)F

    .line 332
    .line 333
    .line 334
    move-result v3

    .line 335
    invoke-static {v14, v3}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    invoke-static {v3, v12}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 340
    .line 341
    .line 342
    const v3, 0x58d42bbc

    .line 343
    .line 344
    .line 345
    invoke-virtual {v12, v3}, Lz0/q;->P(I)V

    .line 346
    .line 347
    .line 348
    iget-object v3, v0, Lcom/apple/android/music/library3/G;->c:Ljava/lang/String;

    .line 349
    .line 350
    if-eqz v3, :cond_a

    .line 351
    .line 352
    sget-object v4, LRb/n;->e:Lz0/E1;

    .line 353
    .line 354
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    check-cast v4, Lbc/g;

    .line 359
    .line 360
    iget-object v4, v4, Lbc/g;->D:Lg8/a;

    .line 361
    .line 362
    invoke-virtual {v4, v12}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 363
    .line 364
    .line 365
    move-result-object v23

    .line 366
    sget-object v4, LRb/n;->d:Lz0/E1;

    .line 367
    .line 368
    invoke-virtual {v12, v4}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 369
    .line 370
    .line 371
    move-result-object v4

    .line 372
    check-cast v4, Lbc/a;

    .line 373
    .line 374
    iget-wide v5, v4, Lbc/a;->z:J

    .line 375
    .line 376
    move v4, v15

    .line 377
    new-instance v15, LK1/h;

    .line 378
    .line 379
    const/4 v7, 0x3

    .line 380
    invoke-direct {v15, v7}, LK1/h;-><init>(I)V

    .line 381
    .line 382
    .line 383
    const/16 v22, 0x0

    .line 384
    .line 385
    const/16 v25, 0x0

    .line 386
    .line 387
    move v7, v4

    .line 388
    const/4 v4, 0x0

    .line 389
    move v9, v7

    .line 390
    const-wide/16 v7, 0x0

    .line 391
    .line 392
    move v10, v9

    .line 393
    const/4 v9, 0x0

    .line 394
    move v11, v10

    .line 395
    const/4 v10, 0x0

    .line 396
    move v13, v11

    .line 397
    const/4 v11, 0x0

    .line 398
    move-object/from16 v24, v12

    .line 399
    .line 400
    move v14, v13

    .line 401
    const-wide/16 v12, 0x0

    .line 402
    .line 403
    move/from16 v16, v14

    .line 404
    .line 405
    const/4 v14, 0x0

    .line 406
    move/from16 v18, v16

    .line 407
    .line 408
    const-wide/16 v16, 0x0

    .line 409
    .line 410
    move/from16 v19, v18

    .line 411
    .line 412
    const/16 v18, 0x0

    .line 413
    .line 414
    move/from16 v20, v19

    .line 415
    .line 416
    const/16 v19, 0x0

    .line 417
    .line 418
    move/from16 v21, v20

    .line 419
    .line 420
    const/16 v20, 0x0

    .line 421
    .line 422
    move/from16 v26, v21

    .line 423
    .line 424
    const/16 v21, 0x0

    .line 425
    .line 426
    move/from16 v27, v26

    .line 427
    .line 428
    const/16 v26, 0x0

    .line 429
    .line 430
    move/from16 v28, v27

    .line 431
    .line 432
    const v27, 0x1fbfa

    .line 433
    .line 434
    .line 435
    invoke-static/range {v3 .. v27}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 436
    .line 437
    .line 438
    move-object/from16 v12, v24

    .line 439
    .line 440
    :cond_a
    invoke-virtual {v12, v2}, Lz0/q;->Y(Z)V

    .line 441
    .line 442
    .line 443
    const/4 v4, 0x1

    .line 444
    invoke-virtual {v12, v4}, Lz0/q;->Y(Z)V

    .line 445
    .line 446
    .line 447
    :goto_6
    invoke-virtual {v12}, Lz0/q;->a0()Lz0/S0;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    if-eqz v2, :cond_b

    .line 452
    .line 453
    new-instance v3, Lcom/apple/android/music/library3/d;

    .line 454
    .line 455
    move-object/from16 v4, p0

    .line 456
    .line 457
    invoke-direct {v3, v4, v0, v1}, Lcom/apple/android/music/library3/d;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lcom/apple/android/music/library3/G;I)V

    .line 458
    .line 459
    .line 460
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 461
    .line 462
    :cond_b
    return-void
.end method

.method public z1(Z)Lcom/apple/android/music/common/t0;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment$m;

    .line 14
    .line 15
    invoke-direct {v2, p1, v0, v1, p0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$m;-><init>(ZLandroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 16
    .line 17
    .line 18
    return-object v2
.end method

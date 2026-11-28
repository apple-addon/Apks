.class public Lcom/apple/android/music/library/fragments/LibraryPinsFragment;
.super Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0012\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0008\u001a\u00020\u00068\nX\u008a\u0084\u0002\u00b2\u0006\u0012\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\r\u001a\u00020\u000c8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u000e\u001a\u00020\u000c8\nX\u008a\u0084\u0002\u00b2\u0006\u0014\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0010\u001a\u00020\u000c8\n@\nX\u008a\u008e\u0002\u00b2\u0006\u000e\u0010\u0011\u001a\u00020\u000c8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/library/fragments/LibraryPinsFragment;",
        "Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "libraryViewModel",
        "",
        "errorTitle",
        "errorDescription",
        "",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "pinItems",
        "",
        "isRefreshing",
        "isEditMode",
        "pinnedItems",
        "isRefreshingWorkaround",
        "showBottomMenu",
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
.field public static final synthetic Q:I


# instance fields
.field public final H:Landroidx/lifecycle/d0;

.field public L:Lcom/apple/android/music/commerce/fragments/Y;

.field public M:LNj/J0;

.field public x:Lcom/apple/android/music/library/fragments/U;

.field public y:Lh9/a;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$l;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$l;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$m;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$m;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment$l;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$n;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$n;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$o;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$o;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$p;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$p;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->H:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final A1(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->isEditMode()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    new-instance v2, Lcom/apple/android/music/library/fragments/N;

    .line 29
    .line 30
    const/4 v3, 0x0

    .line 31
    invoke-direct {v2, p0, v3, p1}, Lcom/apple/android/music/library/fragments/N;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, p1, v1, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->unpinItem(Lcom/apple/android/music/mediaapi/models/MediaEntity;ZLoi/a;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    invoke-static {}, LA/b;->g()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    sget-object p1, LQb/a;->a:LQb/a;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {}, LQb/a;->j()Z

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_2

    .line 54
    .line 55
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_1

    .line 60
    .line 61
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    return-void

    .line 65
    :cond_2
    new-instance p1, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;

    .line 66
    .line 67
    const-string v0, "subscribe"

    .line 68
    .line 69
    const/4 v1, 0x0

    .line 70
    invoke-direct {p1, v0, v1, v1}, Lcom/apple/android/music/viewmodel/payloads/CommerceUIPageEventPayload;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const/16 v0, 0xf

    .line 74
    .line 75
    invoke-virtual {p0, v0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->notifyActivityOfEvent(ILjava/lang/Object;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public final B1()V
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

.method public final PageContent(Lz0/n;I)V
    .locals 8

    .line 1
    const v0, -0x5f69b393

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getErrorTitle()LQj/x0;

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
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getErrorDescription()LQj/x0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v1, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getPinItems()LQj/x0;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-static {v2, p1}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Ljava/util/List;

    .line 48
    .line 49
    check-cast v3, Ljava/util/Collection;

    .line 50
    .line 51
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-nez v3, :cond_0

    .line 56
    .line 57
    const v0, 0x5004b6ac

    .line 58
    .line 59
    .line 60
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/util/List;

    .line 68
    .line 69
    shl-int/lit8 p2, p2, 0x3

    .line 70
    .line 71
    and-int/lit8 p2, p2, 0x70

    .line 72
    .line 73
    invoke-virtual {p0, v0, p1, p2}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x1(Ljava/util/List;Lz0/n;I)V

    .line 74
    .line 75
    .line 76
    invoke-interface {p1}, Lz0/n;->J()V

    .line 77
    .line 78
    .line 79
    move-object v7, p1

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    const p0, 0x5005aa12

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    move-object v6, p0

    .line 92
    check-cast v6, Ljava/lang/String;

    .line 93
    .line 94
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    move-object v5, p0

    .line 99
    check-cast v5, Ljava/lang/String;

    .line 100
    .line 101
    const/16 v3, 0xa

    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    const/4 v2, 0x0

    .line 105
    move-object v7, p1

    .line 106
    invoke-static/range {v2 .. v7}, LSb/Z0;->b(IILO0/i;Ljava/lang/String;Ljava/lang/String;Lz0/n;)V

    .line 107
    .line 108
    .line 109
    invoke-interface {v7}, Lz0/n;->J()V

    .line 110
    .line 111
    .line 112
    :goto_0
    invoke-interface {v7}, Lz0/n;->J()V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public final getOptionsMenuLayout()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    const/4 v0, 0x1

    .line 18
    if-ne p0, v0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_0
    const p0, 0x7f0f000b

    .line 23
    .line 24
    .line 25
    return p0
.end method

.method public final loadData()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final observeChangesForNavigationFragment()V
    .locals 3

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->observeChangesForNavigationFragment()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;->observeChangesFromActivity:Lcom/apple/android/music/viewmodel/d;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;

    .line 16
    .line 17
    invoke-direct {v2, p0, v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$observeChangesForNavigationFragment$1;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Landroidx/lifecycle/C;)V

    .line 18
    .line 19
    .line 20
    const/16 p0, 0x3c

    .line 21
    .line 22
    invoke-interface {v0, p0, v2}, Lcom/apple/android/music/viewmodel/d;->observeEvent(ILcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    return-void
.end method

.method public final onAddToLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/AddToLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v0, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$h;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$h;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$i;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$i;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$j;

    .line 23
    .line 24
    invoke-direct {v2, p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$j;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, p1, v0, v1, v2}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    check-cast p1, Lcom/apple/android/music/library2/LibraryViewModel;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/library2/LibraryViewModel;->getCurrentLibraryState()Lcom/apple/android/music/library/model/LibraryState;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setCurrentLibraryState(Lcom/apple/android/music/library/model/LibraryState;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-eqz p1, :cond_0

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->parseArguments(Landroid/os/Bundle;)V

    .line 59
    .line 60
    .line 61
    :cond_0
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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    new-instance v1, Lcom/apple/android/music/library/fragments/U;

    .line 23
    .line 24
    invoke-static {p2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, p2, p3, v0}, Lcom/apple/android/music/library2/m;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x:Lcom/apple/android/music/library/fragments/U;

    .line 34
    .line 35
    new-instance p2, Lh9/a;

    .line 36
    .line 37
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object p3

    .line 41
    const-string v0, "requireContext(...)"

    .line 42
    .line 43
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->getPlaylistSession()LJ9/a;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-direct {p2, p3, v1, v0, v1}, Lh9/c;-><init>(Landroid/content/Context;Lf9/b;LJ9/a;Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V

    .line 52
    .line 53
    .line 54
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y:Lh9/a;

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 57
    .line 58
    .line 59
    move-result-object p2

    .line 60
    invoke-virtual {p2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->createView()V

    .line 61
    .line 62
    .line 63
    new-instance p2, Lcom/apple/android/music/commerce/fragments/Y;

    .line 64
    .line 65
    const/4 p3, 0x1

    .line 66
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/commerce/fragments/Y;-><init>(Landroidx/fragment/app/o;I)V

    .line 67
    .line 68
    .line 69
    iput-object p2, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->L:Lcom/apple/android/music/commerce/fragments/Y;

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    invoke-virtual {p3}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 76
    .line 77
    .line 78
    move-result-object p3

    .line 79
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p3, v0, p2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 84
    .line 85
    .line 86
    new-instance p2, Ljava/lang/StringBuffer;

    .line 87
    .line 88
    const-string p3, "library / "

    .line 89
    .line 90
    invoke-direct {p2, p3}, Ljava/lang/StringBuffer;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 94
    .line 95
    .line 96
    move-result p3

    .line 97
    if-eqz p3, :cond_0

    .line 98
    .line 99
    const-string p3, "downloaded_music / "

    .line 100
    .line 101
    invoke-virtual {p2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 102
    .line 103
    .line 104
    :cond_0
    const-string p3, "pins"

    .line 105
    .line 106
    invoke-virtual {p2, p3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 107
    .line 108
    .line 109
    invoke-virtual {p2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p2

    .line 113
    const-string p3, "toString(...)"

    .line 114
    .line 115
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->L:Lcom/apple/android/music/commerce/fragments/Y;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryStateLiveResult()Landroidx/lifecycle/H;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2, v0}, Landroidx/lifecycle/H;->removeObserver(Landroidx/lifecycle/K;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->L:Lcom/apple/android/music/commerce/fragments/Y;

    .line 21
    .line 22
    :cond_0
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->x:Lcom/apple/android/music/library/fragments/U;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y:Lh9/a;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->M:LNj/J0;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    new-instance v2, Ljava/util/concurrent/CancellationException;

    .line 31
    .line 32
    const-string v3, "fragment view destroyed"

    .line 33
    .line 34
    invoke-direct {v2, v3}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, LNj/x0;->Q(Ljava/util/concurrent/CancellationException;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    iput-object v1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->M:LNj/J0;

    .line 41
    .line 42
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
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a06cc

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    invoke-virtual {p0, p1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->setIsShowLibrarySectionEditMode(Z)V

    .line 17
    .line 18
    .line 19
    return p1

    .line 20
    :cond_0
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    return p0
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onPrepareOptionsMenu(Landroid/view/Menu;)V
    .locals 1

    .line 1
    const-string v0, "menu"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a06cc

    .line 7
    .line 8
    .line 9
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {}, LA/b;->g()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    const/4 p0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    :goto_0
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 37
    .line 38
    .line 39
    :cond_1
    return-void
.end method

.method public final onRemoveFromLibrarySuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveFromLibrarySuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onRemoveOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/RemoveOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "event"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->getOptionsMenuLayout()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0}, Landroidx/fragment/app/o;->setHasOptionsMenu(Z)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const-string v0, "intent_key_library_downloaded_music"

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onSetOfflineAvailableSuccessMLEvent(Lcom/apple/android/music/medialibrary/events/SetOfflineAvailableSuccessMLEvent;)V
    .locals 1

    .line 1
    const-string v0, "e"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isDownloadedMusicMode()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/fragment/a;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->onStart()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    const/4 p1, 0x0

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-static {p0, p1, p2, p1}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string v0, "getViewLifecycleOwner(...)"

    .line 19
    .line 20
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {p2}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance v0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$k;

    .line 28
    .line 29
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$k;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Lkotlin/coroutines/Continuation;)V

    .line 30
    .line 31
    .line 32
    const/4 v1, 0x3

    .line 33
    invoke-static {p2, p1, p1, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->M:LNj/J0;

    .line 38
    .line 39
    return-void
.end method

.method public final t1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->onDownloadedLibraryStateChanged()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->loadData()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final w1(Lz0/n;I)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, -0x23dd2ba0

    .line 6
    .line 7
    .line 8
    move-object/from16 v3, p1

    .line 9
    .line 10
    invoke-interface {v3, v2}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v13

    .line 14
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v2, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v2, v3

    .line 24
    :goto_0
    or-int/2addr v2, v1

    .line 25
    and-int/lit8 v2, v2, 0x3

    .line 26
    .line 27
    if-ne v2, v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {v13}, Lz0/q;->j()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v13}, Lz0/q;->I()V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_2
    :goto_1
    const v2, 0x63205ecb

    .line 42
    .line 43
    .line 44
    invoke-virtual {v13, v2}, Lz0/q;->P(I)V

    .line 45
    .line 46
    .line 47
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->a:Lz0/T;

    .line 48
    .line 49
    invoke-virtual {v13, v2}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/content/res/Configuration;

    .line 54
    .line 55
    iget v2, v2, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 56
    .line 57
    int-to-float v2, v2

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 60
    .line 61
    .line 62
    const v5, 0x3eaaa64c    # 0.3333f

    .line 63
    .line 64
    .line 65
    mul-float/2addr v2, v5

    .line 66
    sget-object v5, LO0/i$a;->a:LO0/i$a;

    .line 67
    .line 68
    const v6, 0x7f070084

    .line 69
    .line 70
    .line 71
    invoke-static {v13, v6}, LE1/M;->f(Lz0/n;I)F

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    invoke-static {v5, v6}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    invoke-static {v6, v13}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 80
    .line 81
    .line 82
    const/high16 v6, 0x3f800000    # 1.0f

    .line 83
    .line 84
    invoke-static {v5, v6}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 85
    .line 86
    .line 87
    move-result-object v6

    .line 88
    const v7, 0x7f07013a

    .line 89
    .line 90
    .line 91
    invoke-static {v13, v7}, LE1/M;->f(Lz0/n;I)F

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    const/4 v8, 0x0

    .line 96
    invoke-static {v6, v7, v8, v3}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v6

    .line 100
    sget-object v7, LS/e;->e:LS/e$c;

    .line 101
    .line 102
    sget-object v9, LO0/c$a;->j:LO0/e$b;

    .line 103
    .line 104
    const/4 v10, 0x6

    .line 105
    invoke-static {v7, v9, v13, v10}, LS/Y0;->a(LS/e$e;LO0/e$b;Lz0/n;I)LS/a1;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    iget-wide v9, v13, Lz0/q;->T:J

    .line 110
    .line 111
    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    .line 112
    .line 113
    .line 114
    move-result v9

    .line 115
    invoke-virtual {v13}, Lz0/q;->T()Lz0/J0;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    invoke-static {v6, v13}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 120
    .line 121
    .line 122
    move-result-object v6

    .line 123
    sget-object v11, Lo1/g;->I:Lo1/g$a;

    .line 124
    .line 125
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 126
    .line 127
    .line 128
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 129
    .line 130
    invoke-virtual {v13}, Lz0/q;->G()V

    .line 131
    .line 132
    .line 133
    iget-boolean v12, v13, Lz0/q;->S:Z

    .line 134
    .line 135
    if-eqz v12, :cond_3

    .line 136
    .line 137
    invoke-virtual {v13, v11}, Lz0/q;->H(Loi/a;)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_3
    invoke-virtual {v13}, Lz0/q;->r()V

    .line 142
    .line 143
    .line 144
    :goto_2
    sget-object v11, Lo1/g$a;->f:Lo1/g$a$c;

    .line 145
    .line 146
    invoke-static {v7, v11, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 147
    .line 148
    .line 149
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 150
    .line 151
    invoke-static {v10, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 152
    .line 153
    .line 154
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    .line 156
    .line 157
    move-result-object v7

    .line 158
    sget-object v9, Lo1/g$a;->g:Lo1/g$a$b;

    .line 159
    .line 160
    invoke-static {v13, v7, v9}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 161
    .line 162
    .line 163
    sget-object v7, Lo1/g$a;->h:Lo1/g$a$a;

    .line 164
    .line 165
    invoke-static {v13, v7}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 166
    .line 167
    .line 168
    sget-object v7, Lo1/g$a;->d:Lo1/g$a$d;

    .line 169
    .line 170
    invoke-static {v6, v7, v13}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 171
    .line 172
    .line 173
    const v6, -0x2d6a6295

    .line 174
    .line 175
    .line 176
    invoke-virtual {v13, v6}, Lz0/q;->P(I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v13, v0}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v6

    .line 183
    invoke-virtual {v13}, Lz0/q;->A()Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v7

    .line 187
    if-nez v6, :cond_4

    .line 188
    .line 189
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 190
    .line 191
    if-ne v7, v6, :cond_5

    .line 192
    .line 193
    :cond_4
    new-instance v7, LI/A0;

    .line 194
    .line 195
    const/16 v6, 0x8

    .line 196
    .line 197
    invoke-direct {v7, v0, v6}, LI/A0;-><init>(Ljava/lang/Object;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v13, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    :cond_5
    check-cast v7, Loi/a;

    .line 204
    .line 205
    invoke-virtual {v13, v4}, Lz0/q;->Y(Z)V

    .line 206
    .line 207
    .line 208
    const v4, 0x7f070082

    .line 209
    .line 210
    .line 211
    invoke-static {v13, v4}, LE1/M;->f(Lz0/n;I)F

    .line 212
    .line 213
    .line 214
    move-result v4

    .line 215
    invoke-static {v5, v4, v8, v3}, LS/f1;->h(LO0/i;FFI)LO0/i;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    invoke-static {v4, v2, v8, v3}, LS/f1;->t(LO0/i;FFI)LO0/i;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    const v2, 0x7f0700d4

    .line 224
    .line 225
    .line 226
    invoke-static {v13, v2}, LE1/M;->f(Lz0/n;I)F

    .line 227
    .line 228
    .line 229
    move-result v2

    .line 230
    invoke-static {v2}, La0/h;->a(F)La0/g;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    const v2, 0x7f060081

    .line 235
    .line 236
    .line 237
    invoke-static {v13, v2}, Lu1/a;->a(Lz0/n;I)J

    .line 238
    .line 239
    .line 240
    move-result-wide v15

    .line 241
    const v3, 0x7f060452

    .line 242
    .line 243
    .line 244
    invoke-static {v13, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 245
    .line 246
    .line 247
    move-result-wide v17

    .line 248
    invoke-static {v13, v2}, Lu1/a;->a(Lz0/n;I)J

    .line 249
    .line 250
    .line 251
    move-result-wide v21

    .line 252
    invoke-static {v13, v3}, Lu1/a;->a(Lz0/n;I)J

    .line 253
    .line 254
    .line 255
    move-result-wide v19

    .line 256
    new-instance v14, Lw0/B;

    .line 257
    .line 258
    invoke-direct/range {v14 .. v22}, Lw0/B;-><init>(JJJJ)V

    .line 259
    .line 260
    .line 261
    sget-object v12, Lcom/apple/android/music/library/fragments/b;->a:LH0/h;

    .line 262
    .line 263
    const/4 v10, 0x0

    .line 264
    const/4 v11, 0x0

    .line 265
    const/4 v5, 0x0

    .line 266
    const/4 v8, 0x0

    .line 267
    const/4 v9, 0x0

    .line 268
    move-object v3, v7

    .line 269
    move-object v7, v14

    .line 270
    const/high16 v14, 0x30000000

    .line 271
    .line 272
    const/16 v15, 0x1e4

    .line 273
    .line 274
    invoke-static/range {v3 .. v15}, Lw0/L;->a(Loi/a;LO0/i;ZLV0/f0;Lw0/B;Lw0/F;LK/M;LS/T0;LQ/k;Loi/q;Lz0/n;II)V

    .line 275
    .line 276
    .line 277
    const/4 v2, 0x1

    .line 278
    invoke-virtual {v13, v2}, Lz0/q;->Y(Z)V

    .line 279
    .line 280
    .line 281
    :goto_3
    invoke-virtual {v13}, Lz0/q;->a0()Lz0/S0;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    if-eqz v2, :cond_6

    .line 286
    .line 287
    new-instance v3, Lcom/apple/android/music/commerce/fragments/Z;

    .line 288
    .line 289
    const/4 v4, 0x1

    .line 290
    invoke-direct {v3, v1, v4, v0}, Lcom/apple/android/music/commerce/fragments/Z;-><init>(IILjava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    iput-object v3, v2, Lz0/S0;->d:Loi/p;

    .line 294
    .line 295
    :cond_6
    return-void
.end method

.method public final x1(Ljava/util/List;Lz0/n;I)V
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lz0/n;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v3, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    const v0, -0x7908a80c

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p2

    .line 9
    .line 10
    invoke-interface {v1, v0}, Lz0/n;->i(I)Lz0/q;

    .line 11
    .line 12
    .line 13
    move-result-object v10

    .line 14
    and-int/lit8 v0, p3, 0x6

    .line 15
    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v10, v8}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x2

    .line 27
    :goto_0
    or-int v0, p3, v0

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move/from16 v0, p3

    .line 31
    .line 32
    :goto_1
    and-int/lit8 v2, p3, 0x30

    .line 33
    .line 34
    if-nez v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    const/16 v2, 0x20

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_2
    const/16 v2, 0x10

    .line 46
    .line 47
    :goto_2
    or-int/2addr v0, v2

    .line 48
    :cond_3
    and-int/lit8 v0, v0, 0x13

    .line 49
    .line 50
    const/16 v2, 0x12

    .line 51
    .line 52
    if-ne v0, v2, :cond_5

    .line 53
    .line 54
    invoke-virtual {v10}, Lz0/q;->j()Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_4

    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_4
    invoke-virtual {v10}, Lz0/q;->I()V

    .line 62
    .line 63
    .line 64
    move-object v2, v10

    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_5
    :goto_3
    invoke-virtual {v3}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getLibraryRefreshingState()LQj/x0;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-static {v0, v10}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v3}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->z1()Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v2}, Lcom/apple/android/music/library/LibraryPinsViewModel;->getLibraryPinsState()LQj/x0;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    invoke-static {v2, v10}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 88
    .line 89
    .line 90
    move-result-object v6

    .line 91
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 92
    .line 93
    .line 94
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    check-cast v2, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    const v2, 0x2fef3bee

    .line 104
    .line 105
    .line 106
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v10, v8}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v4

    .line 117
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 118
    .line 119
    if-nez v2, :cond_6

    .line 120
    .line 121
    if-ne v4, v5, :cond_7

    .line 122
    .line 123
    :cond_6
    invoke-static {v8}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v10, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_7
    check-cast v4, Lz0/t0;

    .line 131
    .line 132
    const/4 v11, 0x0

    .line 133
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 134
    .line 135
    .line 136
    invoke-static {v10}, LV/c0;->a(Lz0/n;)LV/Z;

    .line 137
    .line 138
    .line 139
    move-result-object v12

    .line 140
    const v2, 0x2fef5441

    .line 141
    .line 142
    .line 143
    invoke-virtual {v10, v2}, Lz0/q;->P(I)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v2

    .line 150
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    const/4 v13, 0x0

    .line 155
    if-nez v2, :cond_8

    .line 156
    .line 157
    if-ne v7, v5, :cond_9

    .line 158
    .line 159
    :cond_8
    new-instance v7, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;

    .line 160
    .line 161
    invoke-direct {v7, v4, v13}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment$g;-><init>(Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_9
    check-cast v7, Loi/r;

    .line 168
    .line 169
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 170
    .line 171
    .line 172
    invoke-static {v12, v7, v10}, LCk/Y;->b(LV/Z;Loi/r;Lz0/n;)LCk/c0;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    const v7, 0x2fef7aa6

    .line 177
    .line 178
    .line 179
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v7

    .line 186
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    or-int/2addr v7, v14

    .line 191
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v14

    .line 195
    if-nez v7, :cond_a

    .line 196
    .line 197
    if-ne v14, v5, :cond_b

    .line 198
    .line 199
    :cond_a
    new-instance v14, Lcom/apple/android/music/collection/mediaapi/fragment/U0;

    .line 200
    .line 201
    const/4 v7, 0x1

    .line 202
    invoke-direct {v14, v3, v7, v4}, Lcom/apple/android/music/collection/mediaapi/fragment/U0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {v10, v14}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    check-cast v14, Loi/a;

    .line 209
    .line 210
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 211
    .line 212
    .line 213
    const v7, 0x2fefb672

    .line 214
    .line 215
    .line 216
    invoke-virtual {v10, v7}, Lz0/q;->P(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    move-result v7

    .line 223
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v15

    .line 227
    if-nez v7, :cond_c

    .line 228
    .line 229
    if-ne v15, v5, :cond_d

    .line 230
    .line 231
    :cond_c
    new-instance v15, LI/E0;

    .line 232
    .line 233
    const/4 v7, 0x5

    .line 234
    invoke-direct {v15, v3, v7}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v10, v15}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 238
    .line 239
    .line 240
    :cond_d
    check-cast v15, Loi/l;

    .line 241
    .line 242
    const v7, 0x2fefd228

    .line 243
    .line 244
    .line 245
    invoke-static {v7, v10, v11}, LJ3/C;->d(ILz0/q;Z)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v7

    .line 249
    if-ne v7, v5, :cond_e

    .line 250
    .line 251
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    move-result-object v7

    .line 255
    check-cast v7, Ljava/lang/Boolean;

    .line 256
    .line 257
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 258
    .line 259
    .line 260
    invoke-static {v7}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 261
    .line 262
    .line 263
    move-result-object v7

    .line 264
    invoke-virtual {v10, v7}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    :cond_e
    check-cast v7, Lz0/t0;

    .line 268
    .line 269
    invoke-virtual {v10, v11}, Lz0/q;->Y(Z)V

    .line 270
    .line 271
    .line 272
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v16

    .line 276
    move-object/from16 v13, v16

    .line 277
    .line 278
    check-cast v13, Ljava/lang/Boolean;

    .line 279
    .line 280
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 281
    .line 282
    .line 283
    const v1, 0x2fefdd56

    .line 284
    .line 285
    .line 286
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v10, v0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v11

    .line 297
    if-nez v1, :cond_f

    .line 298
    .line 299
    if-ne v11, v5, :cond_10

    .line 300
    .line 301
    :cond_f
    new-instance v11, LI/F0;

    .line 302
    .line 303
    const/4 v1, 0x2

    .line 304
    invoke-direct {v11, v0, v1, v7}, LI/F0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :cond_10
    check-cast v11, Loi/l;

    .line 311
    .line 312
    const/4 v0, 0x0

    .line 313
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 314
    .line 315
    .line 316
    invoke-static {v13, v11, v10}, Lz0/V;->c(Ljava/lang/Object;Loi/l;Lz0/n;)V

    .line 317
    .line 318
    .line 319
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    check-cast v0, Ljava/lang/Boolean;

    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 326
    .line 327
    .line 328
    move-result v0

    .line 329
    const v1, 0x2feff1f7

    .line 330
    .line 331
    .line 332
    invoke-virtual {v10, v1}, Lz0/q;->P(I)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v1

    .line 339
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v11

    .line 343
    if-nez v1, :cond_11

    .line 344
    .line 345
    if-ne v11, v5, :cond_12

    .line 346
    .line 347
    :cond_11
    new-instance v11, LK/K0;

    .line 348
    .line 349
    const/4 v1, 0x5

    .line 350
    invoke-direct {v11, v3, v1}, LK/K0;-><init>(Ljava/lang/Object;I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v10, v11}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    :cond_12
    check-cast v11, Loi/a;

    .line 357
    .line 358
    const/4 v1, 0x0

    .line 359
    invoke-virtual {v10, v1}, Lz0/q;->Y(Z)V

    .line 360
    .line 361
    .line 362
    invoke-static {v0, v11, v10}, LEi/k0;->i(ZLoi/a;Lz0/n;)Lu0/m;

    .line 363
    .line 364
    .line 365
    move-result-object v11

    .line 366
    invoke-static {v10}, Lcom/apple/android/music/library3/librarypin/q;->n(Lz0/n;)Lp1/M0;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 371
    .line 372
    invoke-virtual {v10, v1}, Lz0/q;->y(Lz0/C;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    check-cast v1, Landroid/content/Context;

    .line 377
    .line 378
    sget-object v13, LO0/i$a;->a:LO0/i$a;

    .line 379
    .line 380
    invoke-interface {v7}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v18

    .line 384
    check-cast v18, Ljava/lang/Boolean;

    .line 385
    .line 386
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    .line 387
    .line 388
    .line 389
    move-result v18

    .line 390
    const/16 v23, 0x1

    .line 391
    .line 392
    xor-int/lit8 v8, v18, 0x1

    .line 393
    .line 394
    invoke-static {v11, v8}, Lcom/google/android/gms/internal/measurement/j2;->g(Lu0/m;Z)LO0/i;

    .line 395
    .line 396
    .line 397
    move-result-object v8

    .line 398
    move-object/from16 v18, v7

    .line 399
    .line 400
    sget-object v7, LO0/c$a;->a:LO0/e;

    .line 401
    .line 402
    move-object/from16 v19, v11

    .line 403
    .line 404
    const/4 v11, 0x0

    .line 405
    invoke-static {v7, v11}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 406
    .line 407
    .line 408
    move-result-object v7

    .line 409
    move-object/from16 v20, v12

    .line 410
    .line 411
    iget-wide v11, v10, Lz0/q;->T:J

    .line 412
    .line 413
    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    .line 414
    .line 415
    .line 416
    move-result v11

    .line 417
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 418
    .line 419
    .line 420
    move-result-object v12

    .line 421
    invoke-static {v8, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 422
    .line 423
    .line 424
    move-result-object v8

    .line 425
    sget-object v21, Lo1/g;->I:Lo1/g$a;

    .line 426
    .line 427
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    .line 429
    .line 430
    move/from16 v21, v11

    .line 431
    .line 432
    sget-object v11, Lo1/g$a;->b:Lo1/E$a;

    .line 433
    .line 434
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 435
    .line 436
    .line 437
    iget-boolean v9, v10, Lz0/q;->S:Z

    .line 438
    .line 439
    if-eqz v9, :cond_13

    .line 440
    .line 441
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 442
    .line 443
    .line 444
    goto :goto_4

    .line 445
    :cond_13
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 446
    .line 447
    .line 448
    :goto_4
    sget-object v9, Lo1/g$a;->f:Lo1/g$a$c;

    .line 449
    .line 450
    invoke-static {v7, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 451
    .line 452
    .line 453
    sget-object v7, Lo1/g$a;->e:Lo1/g$a$e;

    .line 454
    .line 455
    invoke-static {v12, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 456
    .line 457
    .line 458
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 459
    .line 460
    .line 461
    move-result-object v12

    .line 462
    move-object/from16 v21, v5

    .line 463
    .line 464
    sget-object v5, Lo1/g$a;->g:Lo1/g$a$b;

    .line 465
    .line 466
    invoke-static {v10, v12, v5}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 467
    .line 468
    .line 469
    sget-object v12, Lo1/g$a;->h:Lo1/g$a$a;

    .line 470
    .line 471
    invoke-static {v10, v12}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 472
    .line 473
    .line 474
    move-object/from16 v22, v6

    .line 475
    .line 476
    sget-object v6, Lo1/g$a;->d:Lo1/g$a$d;

    .line 477
    .line 478
    invoke-static {v8, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 479
    .line 480
    .line 481
    sget-object v8, LS/q;->a:LS/q;

    .line 482
    .line 483
    move-object/from16 v24, v8

    .line 484
    .line 485
    const/high16 v8, 0x3f800000    # 1.0f

    .line 486
    .line 487
    invoke-static {v13, v8}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 488
    .line 489
    .line 490
    move-result-object v25

    .line 491
    const v8, 0x7f0703f3

    .line 492
    .line 493
    .line 494
    invoke-static {v10, v8}, LE1/M;->f(Lz0/n;I)F

    .line 495
    .line 496
    .line 497
    move-result v27

    .line 498
    const v8, 0x7f07050a

    .line 499
    .line 500
    .line 501
    invoke-static {v10, v8}, LE1/M;->f(Lz0/n;I)F

    .line 502
    .line 503
    .line 504
    move-result v29

    .line 505
    const/16 v26, 0x0

    .line 506
    .line 507
    const/16 v28, 0x0

    .line 508
    .line 509
    const/16 v30, 0x5

    .line 510
    .line 511
    invoke-static/range {v25 .. v30}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 512
    .line 513
    .line 514
    move-result-object v8

    .line 515
    move-object/from16 v25, v14

    .line 516
    .line 517
    const v14, 0x7f07013a

    .line 518
    .line 519
    .line 520
    invoke-static {v10, v14}, LE1/M;->f(Lz0/n;I)F

    .line 521
    .line 522
    .line 523
    move-result v14

    .line 524
    move-object/from16 v26, v15

    .line 525
    .line 526
    const/4 v15, 0x0

    .line 527
    move-object/from16 v27, v2

    .line 528
    .line 529
    const/4 v2, 0x2

    .line 530
    invoke-static {v8, v14, v15, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    sget-object v8, LS/e;->c:LS/e$l;

    .line 535
    .line 536
    sget-object v14, LO0/c$a;->m:LO0/e$a;

    .line 537
    .line 538
    const/4 v15, 0x0

    .line 539
    invoke-static {v8, v14, v10, v15}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 540
    .line 541
    .line 542
    move-result-object v8

    .line 543
    iget-wide v14, v10, Lz0/q;->T:J

    .line 544
    .line 545
    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    .line 546
    .line 547
    .line 548
    move-result v14

    .line 549
    invoke-virtual {v10}, Lz0/q;->T()Lz0/J0;

    .line 550
    .line 551
    .line 552
    move-result-object v15

    .line 553
    invoke-static {v2, v10}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 554
    .line 555
    .line 556
    move-result-object v2

    .line 557
    invoke-virtual {v10}, Lz0/q;->G()V

    .line 558
    .line 559
    .line 560
    move-object/from16 v28, v4

    .line 561
    .line 562
    iget-boolean v4, v10, Lz0/q;->S:Z

    .line 563
    .line 564
    if-eqz v4, :cond_14

    .line 565
    .line 566
    invoke-virtual {v10, v11}, Lz0/q;->H(Loi/a;)V

    .line 567
    .line 568
    .line 569
    goto :goto_5

    .line 570
    :cond_14
    invoke-virtual {v10}, Lz0/q;->r()V

    .line 571
    .line 572
    .line 573
    :goto_5
    invoke-static {v8, v9, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 574
    .line 575
    .line 576
    invoke-static {v15, v7, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 577
    .line 578
    .line 579
    invoke-static {v14, v10, v5, v10, v12}, LJ3/x;->f(ILz0/q;Lo1/g$a$b;Lz0/q;Lo1/g$a$a;)V

    .line 580
    .line 581
    .line 582
    invoke-static {v2, v6, v10}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 583
    .line 584
    .line 585
    sget-object v2, LSb/v;->a:LSb/v;

    .line 586
    .line 587
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 588
    .line 589
    .line 590
    const/16 v2, 0x30

    .line 591
    .line 592
    move/from16 v4, v23

    .line 593
    .line 594
    const/4 v5, 0x0

    .line 595
    invoke-static {v5, v10, v2, v4}, LSb/v;->d(FLz0/n;II)LS/T0;

    .line 596
    .line 597
    .line 598
    move-result-object v8

    .line 599
    new-instance v9, LV/b$a;

    .line 600
    .line 601
    invoke-virtual {v3, v1}, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->y1(Landroid/content/Context;)I

    .line 602
    .line 603
    .line 604
    move-result v2

    .line 605
    invoke-direct {v9, v2}, LV/b$a;-><init>(I)V

    .line 606
    .line 607
    .line 608
    const/high16 v2, 0x3f800000    # 1.0f

    .line 609
    .line 610
    invoke-static {v13, v2}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 611
    .line 612
    .line 613
    move-result-object v2

    .line 614
    const/4 v4, 0x0

    .line 615
    invoke-static {v2, v0, v4}, Lh1/f;->a(LO0/i;Lh1/a;Lh1/b;)LO0/i;

    .line 616
    .line 617
    .line 618
    move-result-object v11

    .line 619
    const v0, 0x7f0703f3

    .line 620
    .line 621
    .line 622
    invoke-static {v10, v0}, LE1/M;->f(Lz0/n;I)F

    .line 623
    .line 624
    .line 625
    move-result v2

    .line 626
    invoke-static {v2}, LS/e;->g(F)LS/e$j;

    .line 627
    .line 628
    .line 629
    move-result-object v15

    .line 630
    invoke-static {v10, v0}, LE1/M;->f(Lz0/n;I)F

    .line 631
    .line 632
    .line 633
    move-result v0

    .line 634
    invoke-static {v0}, LS/e;->g(F)LS/e$j;

    .line 635
    .line 636
    .line 637
    move-result-object v14

    .line 638
    const v0, 0x248f4caf

    .line 639
    .line 640
    .line 641
    invoke-virtual {v10, v0}, Lz0/q;->P(I)V

    .line 642
    .line 643
    .line 644
    move-object/from16 v4, v28

    .line 645
    .line 646
    invoke-virtual {v10, v4}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 647
    .line 648
    .line 649
    move-result v0

    .line 650
    move-object/from16 v2, v27

    .line 651
    .line 652
    invoke-virtual {v10, v2}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 653
    .line 654
    .line 655
    move-result v5

    .line 656
    or-int/2addr v0, v5

    .line 657
    invoke-virtual {v10, v3}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 658
    .line 659
    .line 660
    move-result v5

    .line 661
    or-int/2addr v0, v5

    .line 662
    move-object/from16 v5, v26

    .line 663
    .line 664
    invoke-virtual {v10, v5}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 665
    .line 666
    .line 667
    move-result v6

    .line 668
    or-int/2addr v0, v6

    .line 669
    move-object/from16 v6, v25

    .line 670
    .line 671
    invoke-virtual {v10, v6}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 672
    .line 673
    .line 674
    move-result v7

    .line 675
    or-int/2addr v0, v7

    .line 676
    move-object/from16 v7, v22

    .line 677
    .line 678
    invoke-virtual {v10, v7}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 679
    .line 680
    .line 681
    move-result v12

    .line 682
    or-int/2addr v0, v12

    .line 683
    invoke-virtual {v10, v1}, Lz0/q;->C(Ljava/lang/Object;)Z

    .line 684
    .line 685
    .line 686
    move-result v12

    .line 687
    or-int/2addr v0, v12

    .line 688
    invoke-virtual {v10}, Lz0/q;->A()Ljava/lang/Object;

    .line 689
    .line 690
    .line 691
    move-result-object v12

    .line 692
    if-nez v0, :cond_16

    .line 693
    .line 694
    move-object/from16 v0, v21

    .line 695
    .line 696
    if-ne v12, v0, :cond_15

    .line 697
    .line 698
    goto :goto_6

    .line 699
    :cond_15
    move-object/from16 v25, v18

    .line 700
    .line 701
    goto :goto_7

    .line 702
    :cond_16
    :goto_6
    new-instance v0, Lcom/apple/android/music/library/fragments/K;

    .line 703
    .line 704
    move-object/from16 v25, v7

    .line 705
    .line 706
    move-object v7, v1

    .line 707
    move-object v1, v4

    .line 708
    move-object v4, v5

    .line 709
    move-object v5, v6

    .line 710
    move-object/from16 v6, v25

    .line 711
    .line 712
    move-object/from16 v25, v18

    .line 713
    .line 714
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/library/fragments/K;-><init>(Lz0/t0;LCk/c0;Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Loi/l;Loi/a;Lz0/t0;Landroid/content/Context;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {v10, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 718
    .line 719
    .line 720
    move-object v12, v0

    .line 721
    :goto_7
    check-cast v12, Loi/l;

    .line 722
    .line 723
    const/4 v0, 0x0

    .line 724
    invoke-virtual {v10, v0}, Lz0/q;->Y(Z)V

    .line 725
    .line 726
    .line 727
    const/16 v18, 0x0

    .line 728
    .line 729
    const/16 v21, 0x0

    .line 730
    .line 731
    const/16 v16, 0x0

    .line 732
    .line 733
    const/16 v17, 0x0

    .line 734
    .line 735
    const/16 v22, 0x390

    .line 736
    .line 737
    move-object v1, v13

    .line 738
    move-object/from16 v0, v19

    .line 739
    .line 740
    move-object v13, v8

    .line 741
    move-object/from16 v19, v12

    .line 742
    .line 743
    move-object/from16 v12, v20

    .line 744
    .line 745
    move-object/from16 v20, v10

    .line 746
    .line 747
    move-object v10, v9

    .line 748
    invoke-static/range {v10 .. v22}, LV/h;->a(LV/b$a;LO0/i;LV/Z;LS/T0;LS/e$m;LS/e$e;LO/C;ZLK/X0;Loi/l;Lz0/n;II)V

    .line 749
    .line 750
    .line 751
    move-object/from16 v2, v20

    .line 752
    .line 753
    const/4 v4, 0x1

    .line 754
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 755
    .line 756
    .line 757
    sget-object v4, LO0/c$a;->b:LO0/e;

    .line 758
    .line 759
    move-object/from16 v5, v24

    .line 760
    .line 761
    invoke-virtual {v5, v1, v4}, LS/q;->a(LO0/i;LO0/e;)LO0/i;

    .line 762
    .line 763
    .line 764
    move-result-object v12

    .line 765
    invoke-interface/range {v25 .. v25}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 766
    .line 767
    .line 768
    move-result-object v1

    .line 769
    check-cast v1, Ljava/lang/Boolean;

    .line 770
    .line 771
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 772
    .line 773
    .line 774
    move-result v10

    .line 775
    const-wide/16 v13, 0x0

    .line 776
    .line 777
    const-wide/16 v15, 0x0

    .line 778
    .line 779
    const/16 v18, 0x40

    .line 780
    .line 781
    move-object v11, v0

    .line 782
    move-object/from16 v17, v2

    .line 783
    .line 784
    invoke-static/range {v10 .. v18}, Lu0/h;->b(ZLu0/m;LO0/i;JJLz0/n;I)V

    .line 785
    .line 786
    .line 787
    const/4 v4, 0x1

    .line 788
    invoke-virtual {v2, v4}, Lz0/q;->Y(Z)V

    .line 789
    .line 790
    .line 791
    :goto_8
    invoke-virtual {v2}, Lz0/q;->a0()Lz0/S0;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    if-eqz v0, :cond_17

    .line 796
    .line 797
    new-instance v1, Lcom/apple/android/music/library/fragments/L;

    .line 798
    .line 799
    move-object/from16 v8, p1

    .line 800
    .line 801
    move/from16 v9, p3

    .line 802
    .line 803
    invoke-direct {v1, v3, v8, v9}, Lcom/apple/android/music/library/fragments/L;-><init>(Lcom/apple/android/music/library/fragments/LibraryPinsFragment;Ljava/util/List;I)V

    .line 804
    .line 805
    .line 806
    iput-object v1, v0, Lz0/S0;->d:Loi/p;

    .line 807
    .line 808
    :cond_17
    return-void
.end method

.method public final y1(Landroid/content/Context;)I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    invoke-static {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-ne p0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const p1, 0x7f0b0078

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, p1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x3

    .line 33
    invoke-static {p0, p1, v1}, LW/K;->e(ILandroid/content/Context;Z)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0
.end method

.method public final z1()Lcom/apple/android/music/library/LibraryPinsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryPinsFragment;->H:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

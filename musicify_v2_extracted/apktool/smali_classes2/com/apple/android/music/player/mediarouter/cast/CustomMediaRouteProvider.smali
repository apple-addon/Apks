.class public Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider;
.super Landroidx/mediarouter/app/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory;,
        Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteControllerDialogFragment;,
        Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouterChooserDialogFragment;
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/mediarouter/app/b;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory;

    .line 5
    .line 6
    invoke-direct {p1}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory;-><init>()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/b;->setDialogFactory(Landroidx/mediarouter/app/m;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onCreateActionView()Landroid/view/View;
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/mediarouter/app/b;->onCreateActionView()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public onCreateMediaRouteButton()Landroidx/mediarouter/app/c;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;

    .line 2
    .line 3
    invoke-virtual {p0}, Lx2/b;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;-><init>(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    const v1, 0x7f0700e6

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    invoke-virtual {v0, p0, p0, p0, p0}, Landroid/view/View;->setPadding(IIII)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

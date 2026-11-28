.class public Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteDialogFactory;
.super Landroidx/mediarouter/app/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ThemeableMediaRouteDialogFactory"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/mediarouter/app/m;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public onCreateChooserDialogFragment()Landroidx/mediarouter/app/e;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouterChooserDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouterChooserDialogFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public onCreateControllerDialogFragment()Landroidx/mediarouter/app/l;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteControllerDialogFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteProvider$ThemeableMediaRouteControllerDialogFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.class public Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;
.super Landroidx/mediarouter/app/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton$ThemeableMediaRouterChooserDialogFragment;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "CustomMediaRouteButton"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/mediarouter/app/c;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2}, Landroidx/mediarouter/app/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroidx/mediarouter/app/c;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private showCastControllerDialog(Lk/d;)V
    .locals 0

    .line 1
    const p0, 0x7f0a01d3

    .line 2
    .line 3
    .line 4
    invoke-static {p1, p0}, LM9/p;->a(Landroid/content/Context;I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private showDevicePickerDialog(Lk/d;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton$ThemeableMediaRouterChooserDialogFragment;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton$ThemeableMediaRouterChooserDialogFragment;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->getRouteSelector()LN4/l;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {v0, p0}, Landroidx/mediarouter/app/e;->setRouteSelector(LN4/l;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Landroidx/fragment/app/t;->M()Landroidx/fragment/app/H;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string p1, "MediaRouteChooserDialog"

    .line 18
    .line 19
    invoke-virtual {v0, p0, p1}, Landroidx/fragment/app/DialogFragment;->show(Landroidx/fragment/app/G;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public showDialog()Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/ContextThemeWrapper;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/ContextThemeWrapper;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    instance-of v1, v0, Lo/d;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    check-cast v0, Lo/d;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_1
    instance-of v1, v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 30
    .line 31
    invoke-interface {v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->tryConnectToCast()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    iget-boolean v1, v0, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;->showCastControllerDialog(Lk/d;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CustomMediaRouteButton;->showDevicePickerDialog(Lk/d;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    const/4 p0, 0x1

    .line 49
    return p0

    .line 50
    :cond_3
    const/4 p0, 0x0

    .line 51
    return p0
.end method

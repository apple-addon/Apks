.class public interface abstract Lcom/apple/android/music/player/mediarouter/cast/CastSender;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;,
        Lcom/apple/android/music/player/mediarouter/cast/CastSender$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000e\n\u0002\u0008\u0005\u0008f\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0011J\'\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0018J\'\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001f\u00c0\u0006\u0003"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastSender;",
        "Lia/a$c;",
        "",
        "itemType",
        "",
        "isMediaItemTypeAllowedToCast",
        "(I)Z",
        "Lcom/apple/android/music/common/activity/BaseActivity;",
        "activity",
        "Lw2/a;",
        "shouldForcePlayLocally",
        "LW7/d$c;",
        "action",
        "",
        "showCastNotSupported",
        "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V",
        "preDisconnectFromChromecast",
        "(Lcom/apple/android/music/common/activity/BaseActivity;)V",
        "tryConnectToCast",
        "()Z",
        "showCannotConnectCastVideo",
        "showCannotConnectCastLiveRadio",
        "showCannotConnectCastContent",
        "showCastVideoNotSupported",
        "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V",
        "showCastRadioNotSupported",
        "",
        "message",
        "showCastErrorMessage",
        "(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V",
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
.field public static final Companion:Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;->$$INSTANCE:Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;

    .line 2
    .line 3
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;

    .line 4
    .line 5
    return-void
.end method

.method public static synthetic access$getMediaBrowser$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)LJ4/x;
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$showCannotConnectCastContent$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastContent(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCannotConnectCastLiveRadio$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastLiveRadio(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCannotConnectCastVideo$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastVideo(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCastErrorMessage$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastErrorMessage(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCastNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCastRadioNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastRadioNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$showCastVideoNotSupported$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastVideoNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$tryConnectToCast$jd(Lcom/apple/android/music/player/mediarouter/cast/CastSender;)Z
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->tryConnectToCast()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private isMediaItemTypeAllowedToCast(I)Z
    .locals 0

    .line 1
    invoke-static {}, Lja/B;->a()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;->access$getNOT_CASTABLE_MEDIA_ITEM_TYPES$p()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private preDisconnectFromChromecast(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LW7/d$c;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    move-result-object v0

    .line 3
    new-instance v1, Lcom/apple/android/music/player/mediarouter/cast/h;

    invoke-direct {v1, p0, p1, p2}, Lcom/apple/android/music/player/mediarouter/cast/h;-><init>(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V

    invoke-static {v0, p3, v1}, LW7/d;->f(Landroid/view/View;LW7/d$c;Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private static showCastNotSupported$lambda$0(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->preDisconnectFromChromecast(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    invoke-interface {p2, p0}, Lw2/a;->accept(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public static synthetic w(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported$lambda$0(Lcom/apple/android/music/player/mediarouter/cast/CastSender;Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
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

.method public showCannotConnectCastContent(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, LW7/d$c;->CHROMECAST_CANT_PLAY_GENERAL:LW7/d$c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1, v0}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p0, v2, p1, v0, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public showCannotConnectCastLiveRadio(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, LW7/d$c;->CHROMECAST_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1, v0}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p0, v2, p1, v0, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public showCannotConnectCastVideo(Lcom/apple/android/music/common/activity/BaseActivity;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/common/activity/BaseActivity;->y0()Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, LW7/d$c;->CHROMECAST_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p1, v1, v0}, LW7/d$c;->g(ILjava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {p0, v2, p1, v0, v1}, LW7/d;->g(Landroid/view/View;Ljava/lang/String;LW7/d$c;Lcom/google/android/material/snackbar/Snackbar$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public showCastErrorMessage(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string p0, "activity"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/ArrayList;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/commerce/fragments/b$d;

    .line 13
    .line 14
    const v1, 0x7f1407a7

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/commerce/fragments/b$d;-><init>(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v0}, LI6/P;->d(Ljava/util/ArrayList;Lcom/apple/android/music/commerce/fragments/b$d;)Lcom/apple/android/music/commerce/fragments/b$c;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v1, 0x7f1402f6

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, v0, Lcom/apple/android/music/commerce/fragments/b$c;->a:Ljava/lang/String;

    .line 37
    .line 38
    iput-object p2, v0, Lcom/apple/android/music/commerce/fragments/b$c;->b:Ljava/lang/String;

    .line 39
    .line 40
    iput-object p0, v0, Lcom/apple/android/music/commerce/fragments/b$c;->c:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {p1, v0}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->l0(Lcom/apple/android/music/commerce/fragments/b$c;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    const-string v0, "activity"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_GENERAL:LW7/d$c;

    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V

    return-void
.end method

.method public showCastRadioNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_LIVE_RADIO:LW7/d$c;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public showCastVideoNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lw2/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LW7/d$c;->CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS:LW7/d$c;

    .line 7
    .line 8
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCastNotSupported(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public tryConnectToCast()Z
    .locals 8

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
    const/4 v1, 0x0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v0, Lcom/apple/android/music/common/event/UpsellEvent;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/common/event/UpsellEvent;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return v1

    .line 26
    :cond_0
    instance-of v0, p0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;->access$getTAG$p()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-interface {p0}, Lvi/d;->h()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    return v1

    .line 47
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->getMediaBrowser()LJ4/x;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    const/4 v2, 0x1

    .line 52
    if-eqz v0, :cond_9

    .line 53
    .line 54
    move-object v3, p0

    .line 55
    check-cast v3, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 56
    .line 57
    iget-boolean v4, v3, Lcom/apple/android/music/common/activity/BaseActivity;->x0:Z

    .line 58
    .line 59
    if-nez v4, :cond_9

    .line 60
    .line 61
    invoke-virtual {v0}, LJ4/B;->i0()Lz3/y;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v0, v0, Lz3/y;->J:Landroid/os/Bundle;

    .line 66
    .line 67
    if-eqz v0, :cond_9

    .line 68
    .line 69
    const-string v4, "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"

    .line 70
    .line 71
    invoke-virtual {v0, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const-string v5, "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"

    .line 76
    .line 77
    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    const-string v6, "com.apple.android.music.playback.metadata.METADATA_KEY_STREAM_TYPE"

    .line 82
    .line 83
    invoke-virtual {v0, v6}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    sget-object v7, Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;->HLS:Lcom/apple/android/music/playback/model/PlayerRadioMediaItem$StreamType;

    .line 88
    .line 89
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-ne v6, v7, :cond_2

    .line 94
    .line 95
    move v6, v2

    .line 96
    goto :goto_0

    .line 97
    :cond_2
    move v6, v1

    .line 98
    :goto_0
    if-eqz v5, :cond_3

    .line 99
    .line 100
    invoke-static {v4}, Lcom/apple/android/music/playback/queue/radio/LiveRadioConstants;->isAppleMusicLiveRadio(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    if-eqz v4, :cond_3

    .line 105
    .line 106
    move v4, v2

    .line 107
    goto :goto_1

    .line 108
    :cond_3
    move v4, v1

    .line 109
    :goto_1
    if-nez v5, :cond_4

    .line 110
    .line 111
    if-nez v6, :cond_4

    .line 112
    .line 113
    move v6, v2

    .line 114
    goto :goto_2

    .line 115
    :cond_4
    move v6, v1

    .line 116
    :goto_2
    const-string v7, "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"

    .line 117
    .line 118
    invoke-virtual {v0, v7}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-nez v4, :cond_5

    .line 123
    .line 124
    if-eqz v6, :cond_6

    .line 125
    .line 126
    :cond_5
    invoke-direct {p0, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->isMediaItemTypeAllowedToCast(I)Z

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-eqz v4, :cond_6

    .line 131
    .line 132
    goto :goto_3

    .line 133
    :cond_6
    const/4 v2, 0x2

    .line 134
    if-ne v0, v2, :cond_7

    .line 135
    .line 136
    invoke-interface {p0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastVideo(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 137
    .line 138
    .line 139
    return v1

    .line 140
    :cond_7
    if-eqz v5, :cond_8

    .line 141
    .line 142
    invoke-interface {p0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastLiveRadio(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 143
    .line 144
    .line 145
    return v1

    .line 146
    :cond_8
    invoke-interface {p0, v3}, Lcom/apple/android/music/player/mediarouter/cast/CastSender;->showCannotConnectCastContent(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 147
    .line 148
    .line 149
    return v1

    .line 150
    :cond_9
    :goto_3
    return v2
.end method

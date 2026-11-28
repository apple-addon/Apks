.class public final Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MediaRouterCallback"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0017\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0010J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0017\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\'\u0010\u0014\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u000fJ\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u000fJ\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010\u001dJ!\u0010\"\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0008\u0010!\u001a\u0004\u0018\u00010 H\u0017\u00a2\u0006\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;",
        "LN4/m$a;",
        "<init>",
        "()V",
        "",
        "reason",
        "",
        "unselectReasonString",
        "(I)Ljava/lang/String;",
        "LN4/m;",
        "router",
        "LN4/m$g;",
        "route",
        "",
        "onRouteSelected",
        "(LN4/m;LN4/m$g;)V",
        "(LN4/m;LN4/m$g;I)V",
        "selectedRoute",
        "requestedRoute",
        "(LN4/m;LN4/m$g;ILN4/m$g;)V",
        "onRouteUnselected",
        "onRouteAdded",
        "onRouteRemoved",
        "onRouteChanged",
        "onRouteVolumeChanged",
        "onRoutePresentationDisplayChanged",
        "LN4/m$f;",
        "provider",
        "onProviderAdded",
        "(LN4/m;LN4/m$f;)V",
        "onProviderRemoved",
        "onProviderChanged",
        "LN4/q;",
        "params",
        "onRouterParamsChanged",
        "(LN4/m;LN4/q;)V",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final unselectReasonString(I)Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    if-eq p1, p0, :cond_2

    .line 3
    .line 4
    const/4 p0, 0x2

    .line 5
    if-eq p1, p0, :cond_1

    .line 6
    .line 7
    const/4 p0, 0x3

    .line 8
    if-eq p1, p0, :cond_0

    .line 9
    .line 10
    const-string p0, "UNKNOWN"

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const-string p0, "ROUTE_CHANGED"

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    const-string p0, "STOPPED"

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_2
    const-string p0, "DISCONNECTED"

    .line 20
    .line 21
    return-object p0
.end method


# virtual methods
.method public onProviderAdded(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "provider"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$f;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onProviderChanged(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "provider"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$f;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onProviderRemoved(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "provider"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$f;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRouteAdded(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "route"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "route"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRoutePresentationDisplayChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "route"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRouteRemoved(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "route"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRouteSelected(LN4/m;LN4/m$g;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    const-string p0, "router"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "route"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    return-void
.end method

.method public onRouteSelected(LN4/m;LN4/m$g;I)V
    .locals 1

    const-string v0, "router"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "route"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-direct {p0, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;->unselectReasonString(I)Ljava/lang/String;

    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    return-void
.end method

.method public onRouteSelected(LN4/m;LN4/m$g;ILN4/m$g;)V
    .locals 1

    const-string v0, "router"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "selectedRoute"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "requestedRoute"

    invoke-static {p4, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-direct {p0, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;->unselectReasonString(I)Ljava/lang/String;

    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    invoke-virtual {p4}, LN4/m$g;->toString()Ljava/lang/String;

    return-void
.end method

.method public onRouteUnselected(LN4/m;LN4/m$g;)V
    .locals 0
    .annotation runtime Lai/d;
    .end annotation

    const-string p0, "router"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "route"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    return-void
.end method

.method public onRouteUnselected(LN4/m;LN4/m$g;I)V
    .locals 1

    const-string v0, "router"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "route"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    invoke-direct {p0, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastManager$MediaRouterCallback;->unselectReasonString(I)Ljava/lang/String;

    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    return-void
.end method

.method public onRouteVolumeChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "route"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p2}, LN4/m$g;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onRouterParamsChanged(LN4/m;LN4/q;)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "RestrictedApi"
        }
    .end annotation

    .line 1
    const-string p0, "router"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/player/mediarouter/cast/CastManager;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

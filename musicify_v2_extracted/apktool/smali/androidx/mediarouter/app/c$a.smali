.class public final Landroidx/mediarouter/app/c$a;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/c;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onProviderAdded(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onProviderChanged(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onProviderRemoved(LN4/m;LN4/m$f;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteAdded(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteRemoved(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteSelected(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouteUnselected(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/mediarouter/app/c;->refreshRoute()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onRouterParamsChanged(LN4/m;LN4/q;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "androidx.mediarouter.media.MediaRouterParams.FIXED_CAST_ICON"

    .line 4
    .line 5
    iget-object p2, p2, LN4/q;->f:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iget-object p0, p0, Landroidx/mediarouter/app/c$a;->a:Landroidx/mediarouter/app/c;

    .line 14
    .line 15
    iget-boolean p2, p0, Landroidx/mediarouter/app/c;->mIsFixedIcon:Z

    .line 16
    .line 17
    if-eq p2, p1, :cond_1

    .line 18
    .line 19
    iput-boolean p1, p0, Landroidx/mediarouter/app/c;->mIsFixedIcon:Z

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->refreshDrawableState()V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

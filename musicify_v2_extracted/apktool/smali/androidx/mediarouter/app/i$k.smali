.class public final Landroidx/mediarouter/app/i$k;
.super LN4/m$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/i;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/i$k;->a:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    invoke-direct {p0}, LN4/m$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onRouteChanged(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/i$k;->a:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/i;->q(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRouteUnselected(LN4/m;LN4/m$g;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/i$k;->a:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, Landroidx/mediarouter/app/i;->q(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onRouteVolumeChanged(LN4/m;LN4/m$g;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/i$k;->a:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    iget-object p1, p0, Landroidx/mediarouter/app/i;->t0:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/widget/SeekBar;

    .line 10
    .line 11
    iget v0, p2, LN4/m$g;->p:I

    .line 12
    .line 13
    sget v1, Landroidx/mediarouter/app/i;->R0:I

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 18
    .line 19
    if-eq p0, p2, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

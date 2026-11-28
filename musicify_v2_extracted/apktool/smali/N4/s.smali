.class public final LN4/s;
.super Landroid/media/MediaRouter$VolumeCallback;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroid/media/MediaRouter$VolumeCallback;"
    }
.end annotation


# instance fields
.field public final a:LN4/t$b;


# direct methods
.method public constructor <init>(LN4/t$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/media/MediaRouter$VolumeCallback;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/s;->a:LN4/t$b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onVolumeSetRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN4/s;->a:LN4/t$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LN4/t$b;->m(Landroid/media/MediaRouter$RouteInfo;)LN4/t$b$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LN4/t$b$c;->a:LN4/m$g;

    .line 13
    .line 14
    invoke-virtual {p0, p2}, LN4/m$g;->j(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onVolumeUpdateRequest(Landroid/media/MediaRouter$RouteInfo;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LN4/s;->a:LN4/t$b;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, LN4/t$b;->m(Landroid/media/MediaRouter$RouteInfo;)LN4/t$b$c;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LN4/t$b$c;->a:LN4/m$g;

    .line 13
    .line 14
    invoke-virtual {p0, p2}, LN4/m$g;->k(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

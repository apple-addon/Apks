.class public final LK4/n;
.super LK4/g$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK4/g$g<",
        "LK4/d$h;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic f:LK4/g$h;


# direct methods
.method public constructor <init>(Ljava/lang/String;LK4/g$h;)V
    .locals 0

    .line 1
    iput-object p2, p0, LK4/n;->f:LK4/g$h;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LK4/g$g;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, LK4/n;->f:LK4/g$h;

    .line 2
    .line 3
    iget-object p0, p0, LK4/g$h;->a:Landroid/service/media/MediaBrowserService$Result;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/service/media/MediaBrowserService$Result;->detach()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final d(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, LK4/d$h;

    .line 2
    .line 3
    iget-object p0, p0, LK4/n;->f:LK4/g$h;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, LK4/g$h;->a(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-virtual {p1, v0, v1}, LK4/d$h;->writeToParcel(Landroid/os/Parcel;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, LK4/g$h;->a(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

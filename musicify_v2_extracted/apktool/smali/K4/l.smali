.class public final LK4/l;
.super LK4/g$g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK4/g$g<",
        "Ljava/util/List<",
        "LK4/d$h;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic f:LK4/g$h;


# direct methods
.method public constructor <init>(Ljava/lang/String;LK4/g$h;)V
    .locals 0

    .line 1
    iput-object p2, p0, LK4/l;->f:LK4/g$h;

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
    iget-object p0, p0, LK4/l;->f:LK4/g$h;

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
    .locals 4

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    goto :goto_1

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, LK4/d$h;

    .line 31
    .line 32
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const/4 v3, 0x0

    .line 37
    invoke-virtual {v1, v2, v3}, LK4/d$h;->writeToParcel(Landroid/os/Parcel;I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    move-object p1, v0

    .line 45
    :goto_1
    iget-object p0, p0, LK4/l;->f:LK4/g$h;

    .line 46
    .line 47
    invoke-virtual {p0, p1}, LK4/g$h;->a(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

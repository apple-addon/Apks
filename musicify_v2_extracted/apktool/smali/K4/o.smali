.class public final LK4/o;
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

.field public final synthetic g:Landroid/os/Bundle;

.field public final synthetic h:LK4/g$e;


# direct methods
.method public constructor <init>(LK4/g$e;Ljava/lang/String;LK4/g$h;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK4/o;->h:LK4/g$e;

    .line 2
    .line 3
    iput-object p3, p0, LK4/o;->f:LK4/g$h;

    .line 4
    .line 5
    iput-object p4, p0, LK4/o;->g:Landroid/os/Bundle;

    .line 6
    .line 7
    invoke-direct {p0, p2}, LK4/g$g;-><init>(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, LK4/o;->f:LK4/g$h;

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
    iget-object v0, p0, LK4/o;->f:LK4/g$h;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    invoke-virtual {v0, p0}, LK4/g$h;->a(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget v1, p0, LK4/g$g;->e:I

    .line 13
    .line 14
    and-int/lit8 v1, v1, 0x1

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, LK4/o;->h:LK4/g$e;

    .line 19
    .line 20
    iget-object v1, v1, LK4/g$e;->e:LK4/g;

    .line 21
    .line 22
    iget-object p0, p0, LK4/o;->g:Landroid/os/Bundle;

    .line 23
    .line 24
    invoke-static {p1, p0}, LK4/g;->a(Ljava/util/List;Landroid/os/Bundle;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-nez p1, :cond_2

    .line 32
    .line 33
    move v2, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    :goto_0
    invoke-direct {p0, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    .line 41
    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, LK4/d$h;

    .line 59
    .line 60
    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v2, v3, v1}, LK4/d$h;->writeToParcel(Landroid/os/Parcel;I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-virtual {v0, p0}, LK4/g$h;->a(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    return-void
.end method

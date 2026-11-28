.class public final LK4/g$e$a;
.super LK4/g$d$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/g$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic b:LK4/g$e;


# direct methods
.method public constructor <init>(LK4/g$e;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK4/g$e$a;->b:LK4/g$e;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, LK4/g$d$a;-><init>(LK4/g$e;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLoadChildren(Ljava/lang/String;Landroid/service/media/MediaBrowserService$Result;Landroid/os/Bundle;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/service/media/MediaBrowserService$Result<",
            "Ljava/util/List<",
            "Landroid/media/browse/MediaBrowser$MediaItem;",
            ">;>;",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p3}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    iget-object p0, p0, LK4/g$e$a;->b:LK4/g$e;

    .line 6
    .line 7
    iget-object v0, p0, LK4/g$e;->e:LK4/g;

    .line 8
    .line 9
    new-instance v1, LK4/g$h;

    .line 10
    .line 11
    invoke-direct {v1, p2}, LK4/g$h;-><init>(Landroid/service/media/MediaBrowserService$Result;)V

    .line 12
    .line 13
    .line 14
    new-instance p2, LK4/o;

    .line 15
    .line 16
    invoke-direct {p2, p0, p1, v1, p3}, LK4/o;-><init>(LK4/g$e;Ljava/lang/String;LK4/g$h;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, LK4/g;->c:LK4/g$c;

    .line 20
    .line 21
    iput-object v1, v0, LK4/g;->f:LK4/g$c;

    .line 22
    .line 23
    invoke-virtual {v0, p1, p2, p3}, LK4/g;->e(Ljava/lang/String;LK4/g$g;Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    iput-object p1, v0, LK4/g;->f:LK4/g$c;

    .line 28
    .line 29
    iget-object p0, p0, LK4/g$e;->e:LK4/g;

    .line 30
    .line 31
    iput-object p1, p0, LK4/g;->f:LK4/g$c;

    .line 32
    .line 33
    return-void
.end method

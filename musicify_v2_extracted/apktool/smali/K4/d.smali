.class public final LK4/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/d$f;,
        LK4/d$b;,
        LK4/d$e;,
        LK4/d$k;,
        LK4/d$c;,
        LK4/d$d;,
        LK4/d$i;,
        LK4/d$a;,
        LK4/d$j;,
        LK4/d$g;,
        LK4/d$h;
    }
.end annotation


# instance fields
.field public final a:LK4/d$f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/ComponentName;LJ4/o1$a;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LK4/d$f;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3, p4}, LK4/d$e;-><init>(Landroid/content/Context;Landroid/content/ComponentName;LJ4/o1$a;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK4/d;->a:LK4/d$f;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 1
    iget-object p0, p0, LK4/d;->a:LK4/d$f;

    .line 2
    .line 3
    iget-object v0, p0, LK4/d$e;->f:LK4/d$i;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, LK4/d$e;->g:Landroid/os/Messenger;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v2, 0x7

    .line 12
    const/4 v3, 0x0

    .line 13
    :try_start_0
    invoke-virtual {v0, v2, v3, v1}, LK4/d$i;->a(ILandroid/os/Bundle;Landroid/os/Messenger;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    const-string v0, "Remote error unregistering client messenger."

    .line 18
    .line 19
    invoke-static {v0}, LC3/x;->f(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    iget-object p0, p0, LK4/d$e;->b:Landroid/media/browse/MediaBrowser;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/media/browse/MediaBrowser;->disconnect()V

    .line 25
    .line 26
    .line 27
    return-void
.end method

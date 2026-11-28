.class public final synthetic LJ4/v2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/G2;

.field public final synthetic b:Z

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(LJ4/G2;ZLJ4/q2$e;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/v2;->a:LJ4/G2;

    .line 5
    .line 6
    iput-boolean p2, p0, LJ4/v2;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, LJ4/v2;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput-object p4, p0, LJ4/v2;->d:Ljava/lang/Runnable;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LJ4/v2;->a:LJ4/G2;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/v2;->c:LJ4/q2$e;

    .line 7
    .line 8
    iget-boolean v2, p0, LJ4/v2;->b:Z

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    new-instance v2, LJ4/r4;

    .line 13
    .line 14
    sget-object v3, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 15
    .line 16
    const-string v4, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY"

    .line 17
    .line 18
    invoke-direct {v2, v4, v3}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    new-instance v3, LFd/b;

    .line 22
    .line 23
    invoke-direct {v3, v2}, LFd/b;-><init>(LJ4/r4;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1, v3}, LJ4/G2;->e(LJ4/q2$e;LJ4/G2$e;)LZf/q;

    .line 27
    .line 28
    .line 29
    :cond_0
    iget-object p0, p0, LJ4/v2;->d:Ljava/lang/Runnable;

    .line 30
    .line 31
    invoke-interface {p0}, Ljava/lang/Runnable;->run()V

    .line 32
    .line 33
    .line 34
    iget-object p0, v0, LJ4/G2;->g:LJ4/i4;

    .line 35
    .line 36
    iget-object p0, p0, LJ4/i4;->h:LJ4/k;

    .line 37
    .line 38
    invoke-virtual {p0, v1}, LJ4/k;->d(LJ4/q2$e;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

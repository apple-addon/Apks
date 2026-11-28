.class public LK4/A$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK4/A$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK4/A;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LK4/A$d$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/media/session/MediaSession;

.field public final b:LK4/A$d$a;

.field public final c:LK4/A$h;

.field public final d:Ljava/lang/Object;

.field public final e:Landroid/os/Bundle;

.field public final f:Landroid/os/RemoteCallbackList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/RemoteCallbackList<",
            "LK4/a;",
            ">;"
        }
    .end annotation
.end field

.field public g:LK4/C;

.field public h:Ljava/util/ArrayList;

.field public i:LK4/z;

.field public j:I

.field public k:I

.field public l:LK4/A$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 10
    .line 11
    new-instance v0, Landroid/os/RemoteCallbackList;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/os/RemoteCallbackList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LK4/A$d;->f:Landroid/os/RemoteCallbackList;

    .line 17
    .line 18
    invoke-virtual {p0, p1, p2, p3}, LK4/A$d;->b(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroid/media/session/MediaSession;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 23
    .line 24
    new-instance p2, LK4/A$d$a;

    .line 25
    .line 26
    move-object v0, p0

    .line 27
    check-cast v0, LK4/A$e;

    .line 28
    .line 29
    invoke-direct {p2, v0}, LK4/A$d$a;-><init>(LK4/A$e;)V

    .line 30
    .line 31
    .line 32
    iput-object p2, p0, LK4/A$d;->b:LK4/A$d$a;

    .line 33
    .line 34
    new-instance v0, LK4/A$h;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/media/session/MediaSession;->getSessionToken()Landroid/media/session/MediaSession$Token;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-direct {v0, v1, p2}, LK4/A$h;-><init>(Landroid/media/session/MediaSession$Token;LK4/b;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, LK4/A$d;->c:LK4/A$h;

    .line 44
    .line 45
    iput-object p3, p0, LK4/A$d;->e:Landroid/os/Bundle;

    .line 46
    .line 47
    const/4 p0, 0x3

    .line 48
    invoke-virtual {p1, p0}, Landroid/media/session/MediaSession;->setFlags(I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method


# virtual methods
.method public a(LK4/B$b;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    monitor-exit p0

    .line 5
    return-void

    .line 6
    :catchall_0
    move-exception p1

    .line 7
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    throw p1
.end method

.method public b(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)Landroid/media/session/MediaSession;
    .locals 0

    .line 1
    new-instance p0, Landroid/media/session/MediaSession;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final getCallback()LK4/A$b;
    .locals 1

    .line 1
    iget-object v0, p0, LK4/A$d;->d:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, LK4/A$d;->l:LK4/A$b;

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object p0

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
.end method

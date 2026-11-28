.class public final synthetic LI3/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/e1$c;
.implements LJ4/a3$g;
.implements Lcom/airbnb/epoxy/i0;
.implements LVe/f;
.implements LDh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LX8/m0;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI3/B;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    iput-object p1, p0, LI3/B;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;

    .line 4
    .line 5
    check-cast p1, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;->f(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteClient;Lorg/json/JSONObject;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->d1(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/n4;->stop()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/G1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, LX8/m0;

    .line 9
    .line 10
    if-ne p3, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Landroidx/media3/exoplayer/c;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/media3/exoplayer/c;->Q:Lz3/F$a;

    .line 8
    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onAvailableCommandsChanged(Lz3/F$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onFailure(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    new-instance p1, LO/H;

    .line 4
    .line 5
    const/4 v0, 0x3

    .line 6
    invoke-direct {p1, v0}, LO/H;-><init>(I)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, LI3/B;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lcom/apple/android/music/AppleMusicApplication;

    .line 12
    .line 13
    invoke-static {p0, p1}, LC3/b;->j(Ljava/lang/Object;Loi/a;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lja/b;->a:Lja/b;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lja/b;->a()Lja/E0;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    const/4 p1, 0x0

    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    sget-object v0, Lja/b;->f:LO2/e$a;

    .line 31
    .line 32
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

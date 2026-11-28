.class public interface abstract Lcom/apple/android/music/player/D0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;
.implements Lia/a$c;


# virtual methods
.method public abstract i(LJ4/x;)V
.end method

.method public onBrowserConnected(LJ4/x;)V
    .locals 3

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LJ4/B;->m(Lz3/F$c;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1, v0}, LJ4/B;->Y(Lz3/F$c;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lcom/apple/android/music/player/a;

    .line 15
    .line 16
    invoke-virtual {p1}, LJ4/B;->getPlayWhenReady()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/a;-><init>(Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, LJ4/B;->i0()Lz3/y;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-static {v0, v1}, Lcom/apple/android/music/player/e;->I(Lcom/apple/android/music/player/a;Lz3/y;)Lcom/apple/android/music/player/a;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget-object v1, Lcom/apple/android/music/player/e;->f:LQj/y0;

    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v2, v0}, LQj/y0;->j(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    invoke-interface {p0, p1}, Lcom/apple/android/music/player/D0;->i(LJ4/x;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

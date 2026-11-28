.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->M3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lc6/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lc6/b;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lc6/b;->b()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 8
    .line 9
    invoke-virtual {p1}, Lc6/b;->a()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-class v1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistBean;

    .line 14
    .line 15
    invoke-static {p1, v1}, Lcom/alibaba/fastjson/JSON;->parseObject(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/auraudio/music/online/onlinesource/b;

    .line 20
    .line 21
    iput-object p1, v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->getInstance()Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 30
    .line 31
    iget-object v1, v1, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/qobuz/QobuzManager;->isUserPlaylist(Lcom/auraudio/music/online/onlinesource/b;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    invoke-static {p1, v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->x3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;Z)Z

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 41
    .line 42
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->G3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lp6/d;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 47
    .line 48
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lp6/d;->j(Lcom/auraudio/music/online/onlinesource/b;)Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 55
    .line 56
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->G3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lp6/d;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, p1}, Lp6/d;->q(Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 64
    .line 65
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->G3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)Lp6/d;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->L:Lcom/auraudio/music/online/onlinesource/b;

    .line 72
    .line 73
    invoke-interface {v0}, Lcom/auraudio/music/online/onlinesource/b;->getSize()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-virtual {p1, v0}, Lp6/d;->r(I)V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->y3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 83
    .line 84
    .line 85
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 86
    .line 87
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;->z3(Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lc6/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity$f;->a(Lc6/b;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

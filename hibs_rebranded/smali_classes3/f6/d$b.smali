.class public Lf6/d$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf6/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lf6/d;


# direct methods
.method public constructor <init>(Lf6/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf6/d$b;->a:Lf6/d;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Lf6/d$b;->a:Lf6/d;

    .line 12
    .line 13
    invoke-static {v0}, Lf6/d;->c(Lf6/d;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;

    .line 22
    .line 23
    new-instance v9, Lp6/d;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getContentId()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getTitle()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getImage()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ImageBean;->getLarge()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v7

    .line 49
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean;->getArtist()Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzAlbumListBean$AlbumsBean$ItemsBean$ArtistBean;->getId()I

    .line 54
    .line 55
    .line 56
    move-result v8

    .line 57
    const-string v1, "ALBUMS"

    .line 58
    .line 59
    const/4 v2, 0x0

    .line 60
    const-string v6, ""

    .line 61
    .line 62
    move-object v0, v9

    .line 63
    invoke-direct/range {v0 .. v8}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lf6/d$b;->a:Lf6/d;

    .line 67
    .line 68
    invoke-static {p1}, Lf6/d;->d(Lf6/d;)Landroid/content/Context;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, Landroid/content/Intent;

    .line 73
    .line 74
    iget-object v1, p0, Lf6/d$b;->a:Lf6/d;

    .line 75
    .line 76
    invoke-static {v1}, Lf6/d;->d(Lf6/d;)Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const-class v2, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 81
    .line 82
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 86
    .line 87
    .line 88
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    new-instance v0, LH4/h;

    .line 93
    .line 94
    const/16 v1, 0x2c

    .line 95
    .line 96
    const/16 v2, 0x2d

    .line 97
    .line 98
    invoke-direct {v0, v1, v2, v9}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-void
.end method

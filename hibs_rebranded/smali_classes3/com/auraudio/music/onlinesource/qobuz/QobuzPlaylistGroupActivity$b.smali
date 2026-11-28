.class public Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 2
    .line 3
    new-instance v1, Landroid/content/Intent;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity$b;->a:Lcom/auraudio/music/onlinesource/qobuz/QobuzPlaylistGroupActivity;

    .line 6
    .line 7
    const-class v3, Lcom/auraudio/music/onlinesource/qobuz/QobuzAlbumInfoActivity;

    .line 8
    .line 9
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lp6/d;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getContentId()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getName()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v8

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getCover()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v9

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/qobuz/bean/QobuzPlaylistListBean$PlaylistsBean$ItemsBean;->getArtistName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v11

    .line 33
    const/4 v12, 0x0

    .line 34
    const-string v5, "PLAYLISTS"

    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    const-string v10, ""

    .line 38
    .line 39
    move-object v4, v0

    .line 40
    invoke-direct/range {v4 .. v12}, Lp6/d;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    new-instance v1, LH4/h;

    .line 48
    .line 49
    const/16 v2, 0x2e

    .line 50
    .line 51
    const/16 v3, 0x2d

    .line 52
    .line 53
    invoke-direct {v1, v2, v3, v0}, LH4/h;-><init>(IILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v1}, Lorg/greenrobot/eventbus/EventBus;->postSticky(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

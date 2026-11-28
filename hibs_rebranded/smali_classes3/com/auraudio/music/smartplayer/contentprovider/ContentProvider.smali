.class public Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;


# static fields
.field public static final LOCAL:Ljava/lang/String; = "local"

.field public static final SMARTLINK:Ljava/lang/String; = "smartlink"

.field private static instance:Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

.field public static scanFileCallbackList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private curType:Ljava/lang/String;

.field private mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

.field private mContext:Landroid/content/Context;

.field mMap_Observer:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->curType:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContext:Landroid/content/Context;

    .line 15
    .line 16
    const-string p1, "local"

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->updateProviderRealize(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public static addScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static checkIsSmartLinking()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->getInstance()Lcom/hiby/music/smartlink/client/ControllerModelImpl;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/client/ControllerModelImpl;->checkIsConnect()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->instance:Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;

    .line 6
    .line 7
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->instance:Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 15
    .line 16
    :cond_0
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->instance:Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 17
    .line 18
    return-object v0
.end method

.method private getSupportObserverType()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public static removeScanFileCallback(Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->scanFileCallbackList:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OnClear(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnClear(ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OnClearAll()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnClearAll()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OnDestory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnDestory()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OnPauseAll()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnPauseAll()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public OnResume(ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->OnResume(ILjava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 4
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    .line 6
    invoke-interface {p4, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    :goto_0
    return-void
.end method

.method public addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/event/ComeFrom;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    if-eqz v0, :cond_0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 8
    invoke-interface/range {v0 .. v6}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    .line 9
    invoke-interface {p6, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    :goto_0
    return-void
.end method

.method public addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->addToPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    .line 3
    invoke-interface {p4, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;->callback(I)V

    :goto_0
    return-void
.end method

.method public createPlaylist(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->createPlaylist(Ljava/lang/String;ZLcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 10
    .line 11
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$CreatePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deleteFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p3, p1, p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeleteFromPlaylistCallBack;->callback(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public deletePlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deletePlaylist(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p1, ""

    .line 10
    .line 11
    sget-object p2, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 12
    .line 13
    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->deletePlaylists(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string p1, ""

    .line 10
    .line 11
    sget-object p2, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 12
    .line 13
    invoke-interface {p3, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$DeletePlaylistCallBack;->onError(Ljava/lang/String;Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public getAlbumPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistForArtist(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistForStyle(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAlbumPlaylistListForArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistListForArtist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAlbumPlaylistListForStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAlbumPlaylistListForStyle(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAllAlbumPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllAlbumPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAllArtistPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllArtistPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAllSongPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllSongPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getAllStylePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getArtistPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public getFavPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public getFavPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFavPlaylistPersist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFileList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiFileCallBack;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getFileTrackList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getFileTrackList(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$TrackInfoCallBack;->callback(Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getListMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getListMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getLocalAudioMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getLocalAudioMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getOnlineSourceMenuDefaultList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getOnlineSourceMenuDefaultList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getOnlineSourceMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getOnlineSourceMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistDisplayName(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method public getPlaylistNameForList(Ljava/util/List;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPlaylistNameForList(Ljava/util/List;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPluginMenuList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MenuListCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getPositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getPositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public getRecentPlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentPlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public getRecentlyAddFilePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentlyAddFilePlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getRecentlyAddFilePlaylistName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentlyAddFilePlaylistName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRecentlyPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getRootStoragePath(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getRootStoragePath(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-interface {p1, v1, v1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RootStoragePathCallBack;->callback(Ljava/util/List;Ljava/util/List;Z)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public getSongListPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getSongListPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public getStatisticsPlayList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStatisticsPlayList(Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public getStatisticsPlayListName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStatisticsPlayListName()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, ""

    .line 11
    .line 12
    :goto_0
    return-object v0
.end method

.method public getStylePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getStylePlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public onChange(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;

    .line 41
    .line 42
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;->onChange()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    return-void
.end method

.method public registerContentObserve(ILcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/List;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 41
    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->removeFromPlaylist(Ljava/lang/String;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    invoke-interface {p3, p1, p2, v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$RemoveFromPlaylistCallBack;->callback(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    return-void
.end method

.method public renamePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->renamePlaylist(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    sget-object p1, Lcom/hiby/music/smartlink/source/ActionMsg;->UnknowError:Lcom/hiby/music/smartlink/source/ActionMsg;

    .line 10
    .line 11
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$ReNamePlaylistCallBack;->onError(Lcom/hiby/music/smartlink/source/ActionMsg;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public resetAllPlaylist()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->resetAllPlaylist()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public saveListMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveListMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public saveLocalAudioMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveLocalAudioMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public saveOnlieSrouceMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->saveOnlieSrouceMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public savePluginMenuList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->savePluginMenuList(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public savePositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->savePositionCacheForStorage(Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public searchAllSongPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V
    .locals 1

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p2}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchAllSongPlaylist(Ljava/lang/String;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    invoke-interface {p2, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V
    .locals 1

    .line 1
    if-eqz p3, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1, p2, p3}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->searchTypePlaylist(Ljava/lang/String;ILcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    invoke-interface {p3, p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$MultiPlaylistCallback;->callback(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
    return-void
.end method

.method public unregisterContentObserve(Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider$ContentObserver;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getSupportObserverType()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/lang/Integer;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-nez v2, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mMap_Observer:Ljava/util/Map;

    .line 31
    .line 32
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-interface {v1, p1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return-void
.end method

.method public updateProviderRealize(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "local"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

    .line 14
    .line 15
    if-nez p1, :cond_3

    .line 16
    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->OnDestory()V

    .line 18
    .line 19
    .line 20
    new-instance p1, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContext:Landroid/content/Context;

    .line 23
    .line 24
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;-><init>(Landroid/content/Context;)V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "smartlink"

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_3

    .line 37
    .line 38
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 39
    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    .line 43
    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->OnDestory()V

    .line 47
    .line 48
    .line 49
    new-instance p1, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContext:Landroid/content/Context;

    .line 52
    .line 53
    invoke-direct {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;-><init>(Landroid/content/Context;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->mContentProvider:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;

    .line 57
    .line 58
    :cond_3
    :goto_0
    return-void
.end method

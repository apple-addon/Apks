.class Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$SmartLinkTagCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;->OnResume(ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/SmartLinkContentProvider;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OnFileList(Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiFileImpl;->resumeGetItems()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OnPlaylist(Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/contentprovider/MultiPlaylistImpl;->resumeGetItems()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public OnSongList(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->resumeGetItems()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.class Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/medialist/MediaListTool$AudioListCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->addToPlaylistBatch(Lcom/auraudio/music/smartplayer/medialist/MediaList;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Ljava/lang/String;Lcom/auraudio/music/smartplayer/event/ComeFrom;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

.field final synthetic val$addCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

.field final synthetic val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->val$addCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public callback(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->this$0:Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->val$toList:Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider$1;->val$addCallBack:Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;

    .line 6
    .line 7
    invoke-static {v0, v1, p1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;->access$000(Lcom/auraudio/music/smartplayer/contentprovider/LocalContentProvider;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;Ljava/util/List;Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$AddToPlaylistCallBack;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

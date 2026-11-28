.class Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize$SinglePlaylistCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;->createCurrentAudioInfoByDetail(Lcom/hiby/music/smartlink/source/MediaInfo;Lcom/hiby/music/smartlink/source/BriefMetaInfo;Lcom/hiby/music/smartlink/client/SmartLinkUI;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer$1;->this$0:Lcom/auraudio/music/smartplayer/player/HibyLinkPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->clear()V

    .line 4
    .line 5
    .line 6
    :cond_0
    return-void
.end method

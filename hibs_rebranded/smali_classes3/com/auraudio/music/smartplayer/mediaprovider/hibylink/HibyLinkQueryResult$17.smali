.class Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$SizeChangeCallBack;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->checkAudioInfo(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSizeChange(Ljava/lang/String;II)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iput p2, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->curSize:I

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$600(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput p3, p1, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$SizeData;->realSize:I

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult$17;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;->access$200(Lcom/auraudio/music/smartplayer/mediaprovider/hibylink/HibyLinkQueryResult;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

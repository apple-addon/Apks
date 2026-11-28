.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer$2;
.super Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->play(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer$2;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/medialist/MediaListOnChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###play..."

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;

    .line 25
    .line 26
    iget v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer$2;->val$position:I

    .line 27
    .line 28
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbMediaExplorer;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

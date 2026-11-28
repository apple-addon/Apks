.class Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;->loadAudioAsync()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    if-eqz v0, :cond_0

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "###err->"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->getStackTraceInfo(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 4
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, Lcom/auraudio/music/smartplayer/event/LoadFailedEvent;

    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;->error:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo$LoadException;

    invoke-direct {v1, p1}, Lcom/auraudio/music/smartplayer/event/LoadFailedEvent;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult$1;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;->access$000(Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult;)V

    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/smb/SmbAudioQueryResult$1;->accept(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method

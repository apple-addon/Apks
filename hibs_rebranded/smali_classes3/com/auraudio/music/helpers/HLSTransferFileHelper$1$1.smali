.class Lcom/auraudio/music/helpers/HLSTransferFileHelper$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;->onSendFileDatas(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/HLSTransferFileHelper$1$1;->this$1:Lcom/auraudio/music/helpers/HLSTransferFileHelper$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->getInstance()Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/helpers/ChooseOnlineCoverCallbackHelper;->chooseOnlineCover()V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lcom/auraudio/music/widget/x;->p(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.class Lcom/auraudio/music/tools/OptionMenuUtils$18;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->insertNextPlayToWaitPlaySongList(Landroid/content/Context;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$audioList:Ljava/util/List;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$currentPlayingAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field final synthetic val$dialog:Landroid/app/Dialog;


# direct methods
.method public constructor <init>(Landroid/app/Dialog;Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$dialog:Landroid/app/Dialog;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$currentPlayingAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$audioList:Ljava/util/List;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Integer;)V
    .locals 4
    .param p1    # Ljava/lang/Integer;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatMatches"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 2
    iget-object v2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v2}, Landroid/app/Dialog;->isShowing()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    iget-object v2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$dialog:Landroid/app/Dialog;

    invoke-virtual {v2}, Landroid/app/Dialog;->dismiss()V

    .line 4
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lez v2, :cond_1

    .line 5
    iget-object v2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    const v3, 0x7f130696

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v3

    new-array v0, v0, [Ljava/lang/Object;

    aput-object p1, v0, v1

    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    move-result-object p1

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getState()Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    move-result-object p1

    sget-object v0, Lcom/hiby/music/sdk/MediaPlayer$PlayerState;->STOP:Lcom/hiby/music/sdk/MediaPlayer$PlayerState;

    if-ne p1, v0, :cond_5

    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$currentPlayingAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-nez p1, :cond_5

    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/JiShiHouBo;->get()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    move-result-object p1

    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->playIndex(I)Z

    goto :goto_0

    .line 8
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const v2, 0x7f130738

    if-nez p1, :cond_4

    .line 9
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$audioList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-ne p1, v0, :cond_2

    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$currentPlayingAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-eqz p1, :cond_2

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$audioList:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;->uuid()Ljava/lang/String;

    move-result-object v0

    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 13
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    const v0, 0x7f130295

    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 14
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$currentPlayingAudio:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    if-nez p1, :cond_3

    .line 15
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 17
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$18;->val$context:Landroid/content/Context;

    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "StringFormatMatches"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils$18;->accept(Ljava/lang/Integer;)V

    return-void
.end method

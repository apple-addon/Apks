.class Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$IAsyncPlayEvent;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->sendPlayCommand(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

.field final synthetic val$index:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;->val$index:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onGetAudioItemComplete(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 2
    .line 3
    const-string v1, "PlayAudio"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/meta/playlist/BasePlaylist;->hasCommand(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;

    .line 15
    .line 16
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist$1;->val$index:I

    .line 17
    .line 18
    iput v1, v0, Lcom/auraudio/music/smartplayer/meta/playlist/PathBasePlaylist;->mPosition:I

    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getDefaultPlayer()Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$IPlayer;->play(Lcom/auraudio/music/smartplayer/meta/AudioItem;)Z

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget v1, Lcom/auraudio/music/smartplayer/R$string;->get_meta_failed:I

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const/4 v1, 0x0

    .line 47
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void
.end method

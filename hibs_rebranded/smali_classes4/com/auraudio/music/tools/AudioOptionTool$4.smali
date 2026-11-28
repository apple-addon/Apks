.class Lcom/auraudio/music/tools/AudioOptionTool$4;
.super Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOptionTool;->addSongToList(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/tools/AudioOptionTool;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/tools/AudioOptionTool;Ljava/lang/ref/WeakReference;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOptionTool$4;->this$0:Lcom/auraudio/music/tools/AudioOptionTool;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;-><init>(Ljava/lang/ref/WeakReference;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callback(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/tools/AudioOptionTool$AddAudioToPlaylistCallBack;->callback(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

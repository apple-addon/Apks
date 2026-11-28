.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;
.super Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlaylistUpdateInfo"
.end annotation


# instance fields
.field countNeedToUpdate:I

.field currentCount:I

.field currentUpdatingPlaylist:Ljava/lang/String;

.field stage:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager$PlaylistUpdateInfo;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlaylistManager;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Component$UpdateInfo;-><init>(Lcom/auraudio/music/smartplayer/meta/playlist/Component;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

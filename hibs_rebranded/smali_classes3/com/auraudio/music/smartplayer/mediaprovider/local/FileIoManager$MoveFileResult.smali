.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MoveFileResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "MoveFileResult"
.end annotation


# instance fields
.field dstDirectory:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field src:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;


# direct methods
.method public constructor <init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MoveFileResult;->src:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MoveFileResult;->dstDirectory:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 7
    .line 8
    return-void
.end method

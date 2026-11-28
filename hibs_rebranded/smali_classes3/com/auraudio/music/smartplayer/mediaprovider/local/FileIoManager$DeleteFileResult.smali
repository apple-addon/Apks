.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DeleteFileResult"
.end annotation


# instance fields
.field mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

.field path:Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;-><init>(I)V

    return-void
.end method

.method public constructor <init>(ILcom/auraudio/music/smartplayer/mediaprovider/MediaPath;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;-><init>(I)V

    .line 2
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;->mediaPath:Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 3
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$DeleteFileResult;->path:Ljava/lang/String;

    return-void
.end method

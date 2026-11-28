.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
.super Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "AcquireFileResult"
.end annotation


# instance fields
.field file:Ljava/io/File;

.field info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;


# direct methods
.method public constructor <init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;-><init>(I)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->file:Ljava/io/File;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;->info:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 7
    .line 8
    return-void
.end method

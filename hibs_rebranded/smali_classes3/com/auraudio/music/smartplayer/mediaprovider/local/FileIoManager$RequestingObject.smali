.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RequestingObject"
.end annotation


# instance fields
.field callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

.field file:Ljava/io/File;

.field result:I

.field rxResult:LOa/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOa/e<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 5
    .line 6
    iput v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->result:I

    .line 7
    .line 8
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 11
    .line 12
    return-void
.end method

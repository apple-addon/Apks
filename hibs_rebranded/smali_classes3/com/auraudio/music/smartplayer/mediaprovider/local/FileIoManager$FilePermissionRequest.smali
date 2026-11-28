.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FilePermissionRequest"
.end annotation


# instance fields
.field done:Z

.field final lock:Ljava/lang/Object;

.field path:Ljava/lang/String;

.field resp:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->lock:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->path:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

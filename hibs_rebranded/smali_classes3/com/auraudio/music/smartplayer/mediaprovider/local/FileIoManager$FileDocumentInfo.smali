.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "FileDocumentInfo"
.end annotation


# instance fields
.field fileUri:Landroid/net/Uri;

.field parentTreePath:Ljava/lang/String;

.field parentTreeUri:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Ljava/lang/String;Landroid/net/Uri;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreeUri:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->parentTreePath:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 9
    .line 10
    return-void
.end method

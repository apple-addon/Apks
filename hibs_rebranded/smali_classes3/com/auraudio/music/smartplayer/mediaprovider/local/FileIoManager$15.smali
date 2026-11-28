.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->acquirePermission(Ljava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

.field final synthetic val$file:Ljava/io/File;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->val$file:Ljava/io/File;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$1802(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->val$callback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;

    .line 8
    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 10
    .line 11
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 12
    .line 13
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$15;->val$file:Ljava/io/File;

    .line 14
    .line 15
    invoke-direct {v1, v2, v3, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;->onResult(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestPermissionFromSystem(Ljava/lang/String;)Lja/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->access$1300(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->access$1400(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

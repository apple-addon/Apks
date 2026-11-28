.class Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$MetadataDeleteCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->removeAudioList(Ljava/util/List;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDeleted(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$2;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

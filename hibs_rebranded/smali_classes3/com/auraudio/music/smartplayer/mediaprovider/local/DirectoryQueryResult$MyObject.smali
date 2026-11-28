.class Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$MyObject;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyObject"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onModify()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$002(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->access$100(Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DirectoryQueryResult;->loadFileAsync()V

    .line 15
    .line 16
    .line 17
    return-void
.end method

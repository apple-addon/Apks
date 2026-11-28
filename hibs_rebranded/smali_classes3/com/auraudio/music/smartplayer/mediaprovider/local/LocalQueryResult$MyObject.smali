.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/IoManager$IQueryClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyObject"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;)V

    return-void
.end method


# virtual methods
.method public onModify()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->mPendingLoadRequest:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->access$102(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;Z)Z

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult$MyObject;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalQueryResult;->loadAsync()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

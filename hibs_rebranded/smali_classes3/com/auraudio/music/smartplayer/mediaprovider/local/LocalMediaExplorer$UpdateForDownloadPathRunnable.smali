.class Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateForDownloadPathRunnable"
.end annotation


# instance fields
.field private mFilterMode:Z

.field private mIgnoreCache:Z

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;)V

    return-void
.end method

.method public static synthetic access$202(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->mIgnoreCache:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$302(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->mFilterMode:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->mIgnoreCache:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer$UpdateForDownloadPathRunnable;->mFilterMode:Z

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer;ZZ)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

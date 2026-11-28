.class Lcom/auraudio/music/media/api/service/PlayerService$1;
.super Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/media/api/service/PlayerService;->current()Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/media/api/service/PlayerService;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/media/api/service/PlayerService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/media/api/service/PlayerService$1;->this$0:Lcom/auraudio/music/media/api/service/PlayerService;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public type()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public uuid()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method

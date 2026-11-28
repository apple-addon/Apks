.class Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$CookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayIndexCookCallback"
.end annotation


# instance fields
.field index:I

.field startLocation:I

.field final synthetic this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;II)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->index:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->startLocation:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->this$0:Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->index:I

    .line 4
    .line 5
    iget v2, p0, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl$PlayIndexCookCallback;->startLocation:I

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->playInternal(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;II)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onError()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/playlist/v3/PlayIndexCookImpl;->access$000()Lorg/apache/log4j/Logger;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "PlayIndexCookCallback error"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

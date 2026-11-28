.class Lcom/auraudio/music/tools/OptionMenuUtils$22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/OptionMenuUtils$MediaPathListCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/OptionMenuUtils;->onClickDeletedButton(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$list_position:Ljava/util/List;

.field final synthetic val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field final synthetic val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$list_position:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$resultCallback:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onResult(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance p1, Lcom/auraudio/music/tools/H1;

    .line 8
    .line 9
    invoke-direct {p1}, Lcom/auraudio/music/tools/H1;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->myResult()Lcom/auraudio/music/smartplayer/mediaprovider/query/QueryResult;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    instance-of v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/SlidingWindowLocalQueryResult;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/tools/OptionMenuUtils;->getMediaExplorer()Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$mediaList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/auraudio/music/tools/OptionMenuUtils$22;->val$list_position:Ljava/util/List;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    invoke-interface {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    .line 57
    .line 58
    invoke-static {v0}, Lcom/auraudio/music/tools/OptionMenuUtils;->getMediaExplorer(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    const/4 v0, 0x0

    .line 64
    :goto_0
    if-eqz v0, :cond_3

    .line 65
    .line 66
    new-instance v1, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;

    .line 67
    .line 68
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/tools/OptionMenuUtils$22$1;-><init>(Lcom/auraudio/music/tools/OptionMenuUtils$22;Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->delete(Ljava/util/List;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer$ResultCallback;)V

    .line 72
    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    new-instance p1, Lcom/auraudio/music/tools/H1;

    .line 76
    .line 77
    invoke-direct {p1}, Lcom/auraudio/music/tools/H1;-><init>()V

    .line 78
    .line 79
    .line 80
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    return-void
.end method

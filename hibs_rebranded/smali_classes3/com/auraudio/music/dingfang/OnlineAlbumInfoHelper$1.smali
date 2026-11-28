.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;
.super Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->addAllSongMethod(Landroid/content/Context;Lorg/json/JSONObject;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$albumJsonObject:Lorg/json/JSONObject;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Lorg/json/JSONObject;ILandroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$position:I

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$context:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public todo()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDataList(Ljava/lang/Object;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 15
    .line 16
    iget v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$position:I

    .line 17
    .line 18
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->getDiskNum(Ljava/util/List;I)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, Lorg/json/JSONObject;

    .line 43
    .line 44
    new-instance v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;

    .line 45
    .line 46
    invoke-direct {v3, v2}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/df/DingFingAlbumAudioInfo;-><init>(Lorg/json/JSONObject;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 54
    .line 55
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$1;->val$context:Landroid/content/Context;

    .line 56
    .line 57
    invoke-static {v1, v2, v0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$000(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

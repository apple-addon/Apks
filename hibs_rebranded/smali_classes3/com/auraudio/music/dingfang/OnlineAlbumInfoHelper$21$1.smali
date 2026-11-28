.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21$1;
.super Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;->success(Ljava/lang/Object;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;

.field final synthetic val$musicJsonObject:Lorg/json/JSONObject;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;Lorg/json/JSONObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21$1;->val$musicJsonObject:Lorg/json/JSONObject;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public todo()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21$1;->this$1:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21;->val$exeTask2:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$21$1;->val$musicJsonObject:Lorg/json/JSONObject;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;->todo(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

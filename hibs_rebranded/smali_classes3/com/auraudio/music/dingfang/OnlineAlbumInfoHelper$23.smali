.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;
.super Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadAllSongs(Landroid/content/Context;Lorg/json/JSONObject;I)V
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
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$position:I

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
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$albumJsonObject:Lorg/json/JSONObject;

    .line 6
    .line 7
    iget v3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$23;->val$position:I

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$600(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

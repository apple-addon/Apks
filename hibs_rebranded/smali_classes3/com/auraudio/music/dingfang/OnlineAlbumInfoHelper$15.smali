.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;
.super Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->downloadSong(Landroid/content/Context;Lorg/json/JSONObject;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

.field final synthetic val$context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$ExeTask2;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public todo(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$15;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    check-cast p1, Lorg/json/JSONObject;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v0, v1, p1, v2, v2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->access$300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;Landroid/content/Context;Lorg/json/JSONObject;IZ)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

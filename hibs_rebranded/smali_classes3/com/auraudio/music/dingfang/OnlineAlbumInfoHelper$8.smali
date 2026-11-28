.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->initContentUI(Landroid/content/Context;LP6/A;Lorg/json/JSONArray;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$audioId:Ljava/lang/String;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$dialog:LP6/A;

.field final synthetic val$jsonArray:Lorg/json/JSONArray;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONArray;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$context:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$audioId:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$jsonArray:Lorg/json/JSONArray;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$dialog:LP6/A;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$audioId:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showCreatePlaylistDialog(Landroid/content/Context;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$context:Landroid/content/Context;

    .line 12
    .line 13
    invoke-static {p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->showloaddingDialog(Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;

    .line 17
    .line 18
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$jsonArray:Lorg/json/JSONArray;

    .line 19
    .line 20
    add-int/lit8 p3, p3, -0x1

    .line 21
    .line 22
    invoke-direct {p1, p2, p3}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;-><init>(Lorg/json/JSONArray;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->getInstance()Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$audioId:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/auraudio/music/dingfang/CustomPlaylistInfo;->playlistId()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    new-instance p4, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;

    .line 36
    .line 37
    invoke-direct {p4, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p3, p1, p4}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->addTrackToSongSheet(Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$dialog:LP6/A;

    .line 44
    .line 45
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

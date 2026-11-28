.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f1302af

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->dismissLoadDialog()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onSuccess(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8$1;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper$8;->val$context:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoHelper;->dismissLoadDialog()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

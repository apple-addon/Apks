.class Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ShowContextMenu"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->access$000(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/app/Activity;

    .line 14
    .line 15
    new-instance v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;

    .line 16
    .line 17
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;-><init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-static {v0, p1, v1}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->isLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

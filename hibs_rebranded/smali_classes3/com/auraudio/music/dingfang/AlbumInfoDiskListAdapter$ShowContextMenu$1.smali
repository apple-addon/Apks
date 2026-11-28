.class Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;

.field final synthetic val$gA_P:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->this$1:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->val$gA_P:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Boolean;)V
    .locals 2

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->this$1:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;

    iget-object p1, p1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->access$000(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->this$1:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;

    iget-object v0, v0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->access$100(Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;)Lorg/json/JSONObject;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->val$gA_P:Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;

    iget v1, v1, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$GetA_P;->pos:I

    invoke-static {p1, v0, v1}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->showOptionMenuForOnlineAlbumInfo(Landroid/content/Context;Lorg/json/JSONObject;I)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter$ShowContextMenu$1;->onSuccess(Ljava/lang/Boolean;)V

    return-void
.end method

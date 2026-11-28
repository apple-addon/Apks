.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ListViewItemClickListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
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
    filled-new-array {p3}, [I

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 p2, 0x0

    .line 6
    aget p3, p1, p2

    .line 7
    .line 8
    const/4 p4, 0x1

    .line 9
    sub-int/2addr p3, p4

    .line 10
    aput p3, p1, p2

    .line 11
    .line 12
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 13
    .line 14
    invoke-static {p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1100(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p3

    .line 18
    aget p5, p1, p2

    .line 19
    .line 20
    invoke-static {p3, p5}, Lcom/auraudio/music/dingfang/OnlineAlbumDataTool;->checkIsTitle(Ljava/lang/Object;I)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 28
    .line 29
    invoke-static {p3}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1200(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    aget p5, p1, p2

    .line 34
    .line 35
    invoke-virtual {p3, p5}, Lcom/auraudio/music/dingfang/AlbumInfoDiskListAdapter;->getItem(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    check-cast p3, Lorg/json/JSONObject;

    .line 40
    .line 41
    if-nez p3, :cond_1

    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object p3, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 45
    .line 46
    aget p2, p1, p2

    .line 47
    .line 48
    invoke-static {p3, p2}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;->access$1300(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;I)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 52
    .line 53
    new-instance p3, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;

    .line 54
    .line 55
    invoke-direct {p3, p0, p1}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ListViewItemClickListener;[I)V

    .line 56
    .line 57
    .line 58
    invoke-static {p2, p4, p3}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->isLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

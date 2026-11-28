.class Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->refreshVipInfo()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 3

    .line 2
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiVipData;->getEndDate()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$700(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Lcom/auraudio/music/online/df/HiFiVipData;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/online/df/HiFiVipData;->getEndDate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getEndDate()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$800(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Lcom/auraudio/music/online/df/HiFiDownloadData;

    move-result-object v1

    invoke-virtual {v1}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getEndDate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$900(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)I

    move-result v0

    const/16 v1, 0xa

    if-ge v0, v1, :cond_0

    .line 4
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getHandler()Landroid/os/Handler;

    move-result-object p1

    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$1000(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/lang/Runnable;

    move-result-object v0

    const-wide/16 v1, 0x3e8

    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$902(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;I)I

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHifiVipData()Lcom/auraudio/music/online/df/HiFiVipData;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$702(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Lcom/auraudio/music/online/df/HiFiVipData;)Lcom/auraudio/music/online/df/HiFiVipData;

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$802(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Lcom/auraudio/music/online/df/HiFiDownloadData;)Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 8
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    :goto_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$4;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method

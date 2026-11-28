.class Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->updataMemberActivated()V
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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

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
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    invoke-static {p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$000(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$1;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method

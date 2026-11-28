.class Lcom/auraudio/music/smartplayer/user/HibyUser$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/user/HibyUser;->updateSonyVipData(Lcom/auraudio/music/smartplayer/user/Callback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/online/sony/SonyUserVipData;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

.field final synthetic val$callback:Lcom/auraudio/music/smartplayer/user/Callback;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/smartplayer/user/Callback;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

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
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setBindSonyHires(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onError(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/online/sony/SonyUserVipData;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->access$202(Lcom/auraudio/music/smartplayer/user/HibyUser;Lcom/auraudio/music/online/sony/SonyUserVipData;)Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->this$0:Lcom/auraudio/music/smartplayer/user/HibyUser;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setBindSonyHires(Z)V

    .line 4
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->updateSonyVip()V

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->val$callback:Lcom/auraudio/music/smartplayer/user/Callback;

    if-eqz v0, :cond_0

    .line 6
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/user/Callback;->onSuccess(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/online/sony/SonyUserVipData;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/user/HibyUser$4;->onSuccess(Lcom/auraudio/music/online/sony/SonyUserVipData;)V

    return-void
.end method

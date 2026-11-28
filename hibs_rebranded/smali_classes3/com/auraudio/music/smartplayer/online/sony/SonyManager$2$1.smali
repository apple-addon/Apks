.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;->onSuccess(Lc6/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult<",
        "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public Error(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onFail(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public arrayList(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2$1;->this$1:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$2;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-interface {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;->onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

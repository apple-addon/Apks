.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

.field final synthetic val$accessType:Ljava/lang/String;

.field final synthetic val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

.field final synthetic val$requestType:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;Ljava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$accessType:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$requestType:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->onResult(Ljava/lang/String;)V

    return-void
.end method

.method public onResult(Ljava/lang/String;)V
    .locals 3

    .line 2
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    iput-object p1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->localResult:Ljava/lang/String;

    .line 4
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1$1;

    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1$1;-><init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;)V

    const-class v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    invoke-static {p1, v1, v0}, Lcom/auraudio/music/tools/AliJsonUtil;->getArrayListSync(Ljava/lang/String;Ljava/lang/Class;Lcom/auraudio/music/tools/AliJsonUtil$AliJsonResult;)V

    goto :goto_0

    .line 5
    :cond_0
    iget p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$requestType:I

    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    if-ne p1, v0, :cond_1

    .line 6
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$accessType:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$1;->val$requestListListener:Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;

    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    :cond_1
    :goto_0
    return-void
.end method

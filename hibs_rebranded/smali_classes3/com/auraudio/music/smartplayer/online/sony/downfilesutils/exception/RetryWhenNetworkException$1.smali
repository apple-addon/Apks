.class Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->apply(Lja/l;)Lja/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/o<",
        "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;",
        "Lja/l<",
        "*>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Lja/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;",
            ")",
            "Lja/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Ljava/net/ConnectException;

    if-nez v0, :cond_0

    .line 3
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Ljava/net/SocketTimeoutException;

    if-nez v0, :cond_0

    .line 4
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Ljava/lang/Throwable;

    move-result-object v0

    instance-of v0, v0, Ljava/util/concurrent/TimeoutException;

    if-eqz v0, :cond_1

    .line 5
    :cond_0
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)I

    move-result v0

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    invoke-static {v1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->access$200(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    if-ge v0, v1, :cond_1

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "retry---->"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "tag"

    invoke-static {v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->access$300(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)J

    move-result-wide v0

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$100(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    int-to-long v2, p1

    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;->access$400(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)J

    move-result-wide v4

    mul-long v2, v2, v4

    add-long/2addr v0, v2

    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v0, v1, p1}, Lja/l;->o7(JLjava/util/concurrent/TimeUnit;)Lja/l;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;->access$000(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-static {p1}, Lja/l;->f2(Ljava/lang/Throwable;)Lja/l;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$1;->apply(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;)Lja/l;

    move-result-object p1

    return-object p1
.end method

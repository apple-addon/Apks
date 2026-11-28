.class Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/c;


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
        "Lra/c<",
        "Ljava/lang/Throwable;",
        "Ljava/lang/Integer;",
        "Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Throwable;Ljava/lang/Integer;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    new-instance v0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;

    iget-object v1, p0, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;->this$0:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-direct {v0, v1, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;-><init>(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException;Ljava/lang/Throwable;I)V

    return-object v0
.end method

.method public bridge synthetic apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$2;->apply(Ljava/lang/Throwable;Ljava/lang/Integer;)Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/exception/RetryWhenNetworkException$Wrappers;

    move-result-object p1

    return-object p1
.end method

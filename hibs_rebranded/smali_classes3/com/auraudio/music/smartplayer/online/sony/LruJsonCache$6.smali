.class Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->getAsStringSync(Ljava/lang/String;Lja/J;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lra/g<",
        "Ljava/lang/Throwable;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

.field final synthetic val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;->this$0:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;->val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic accept(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;->accept(Ljava/lang/Throwable;)V

    return-void
.end method

.method public accept(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$6;->val$result:Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;

    const-string v0, ""

    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache$ReadResult;->onResult(Ljava/lang/Object;)V

    return-void
.end method

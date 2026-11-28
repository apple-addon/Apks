.class Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->updateDownloadedAudios(Lc6/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

.field final synthetic val$callback:Lc6/a;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Lc6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->val$callback:Lc6/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1300(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1202(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->updateDownloadAudioList(Lja/D;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1400(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Lja/D;)V

    .line 18
    .line 19
    .line 20
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lja/k;->onNext(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->val$callback:Lc6/a;

    .line 26
    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 30
    .line 31
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1500(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$3;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 35
    .line 36
    const/4 v0, 0x0

    .line 37
    iput-boolean v0, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->isLoading:Z

    .line 38
    .line 39
    return-void
.end method

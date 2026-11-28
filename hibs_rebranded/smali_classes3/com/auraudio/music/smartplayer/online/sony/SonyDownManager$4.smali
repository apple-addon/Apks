.class Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->addCompleteDownload(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/E<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

.field final synthetic val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

.field final synthetic val$sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public subscribe(Lja/D;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/D<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;

    .line 2
    .line 3
    invoke-direct {p1}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->setSavePath(Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getReadLength()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->setReadLength(J)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$info:Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getCountLength()J

    .line 27
    .line 28
    .line 29
    move-result-wide v0

    .line 30
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->setCountLength(J)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 34
    .line 35
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;->setSonyAudioInfoBean(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 39
    .line 40
    invoke-static {v0, p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1600(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Lcom/auraudio/music/smartplayer/online/sony/DownLoadInfo;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1700(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 50
    .line 51
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$4;->val$sonyAudioInfoBean:Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 57
    .line 58
    invoke-static {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->access$1800(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

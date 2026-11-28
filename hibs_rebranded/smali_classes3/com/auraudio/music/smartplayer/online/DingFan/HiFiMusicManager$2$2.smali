.class Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG2/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->onSuccess(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onErrorResponse(LG2/t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$dataListener:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$RequestStringDataListener;->onFail(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 9
    .line 10
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->this$0:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;->access$100(Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager;)Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->get(Landroid/content/Context;)Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2$2;->this$1:Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/DingFan/HiFiMusicManager$2;->val$key:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/LruJsonCache;->remove(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    return-void
.end method

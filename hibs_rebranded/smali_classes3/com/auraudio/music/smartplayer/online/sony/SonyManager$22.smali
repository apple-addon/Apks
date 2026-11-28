.class Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestPaiMusic()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFail(Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public onLoad()V
    .locals 0

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;Z)V
    .locals 1

    .line 1
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 2
    .line 3
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$900(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast p1, Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p3, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 21
    .line 22
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->paidMusicListAll:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 28
    .line 29
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$900(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Ljava/util/Map;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result p3

    .line 45
    if-eqz p3, :cond_0

    .line 46
    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    check-cast p3, Ljava/util/List;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 54
    .line 55
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->paidMusicListAll:Ljava/util/List;

    .line 56
    .line 57
    invoke-interface {v0, p3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 62
    .line 63
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$1000(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    invoke-virtual {p3}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p3

    .line 75
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 76
    .line 77
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->paidMusicListAll:Ljava/util/List;

    .line 78
    .line 79
    invoke-virtual {p1, p3, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->savePaidMusic(Ljava/lang/String;Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getCurrent()I

    .line 83
    .line 84
    .line 85
    move-result p1

    .line 86
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPagination;->getPages()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-ge p1, p2, :cond_1

    .line 91
    .line 92
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 93
    .line 94
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$708(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)I

    .line 95
    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager$22;->this$0:Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 98
    .line 99
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->access$800(Lcom/auraudio/music/smartplayer/online/sony/SonyManager;)V

    .line 100
    .line 101
    .line 102
    :cond_1
    return-void
.end method

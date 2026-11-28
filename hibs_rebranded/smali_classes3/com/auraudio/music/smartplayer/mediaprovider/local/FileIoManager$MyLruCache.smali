.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;
.super Landroid/util/LruCache;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyLruCache"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Landroid/util/LruCache<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;I)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 3
    invoke-direct {p0, p2}, Landroid/util/LruCache;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;ILcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;I)V

    return-void
.end method


# virtual methods
.method public entryRemoved(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    instance-of p1, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    check-cast p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$300(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_1

    .line 24
    .line 25
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$IQueryClient;

    .line 30
    .line 31
    iget-object p4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 32
    .line 33
    invoke-static {p4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$400(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/Map;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    invoke-interface {p4, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;

    .line 42
    .line 43
    iget-object p2, p2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Client;->path:Ljava/lang/String;

    .line 44
    .line 45
    if-eqz p2, :cond_0

    .line 46
    .line 47
    iget-object p4, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->mPath:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {p2, p4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_0

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyLruCache;->this$0:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 57
    .line 58
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$500(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Ljava/util/HashMap;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    iget-object p2, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$CacheInfo;->mPath:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$MyFolderObserver;

    .line 69
    .line 70
    if-eqz p1, :cond_2

    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/os/FileObserver;->stopWatching()V

    .line 73
    .line 74
    .line 75
    :cond_2
    :goto_0
    return-void
.end method

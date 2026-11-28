.class public Lcom/auraudio/music/ui/adapters/DownloadedAdapter;
.super Lcom/auraudio/music/ui/adapters/FileAdapter;
.source "SourceFile"


# static fields
.field private static final UP_DATA:I = 0x1


# instance fields
.field private downloadedFragment:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

.field private mHandler:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V
    .locals 1

    .line 1
    iget-object v0, p2, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->m:Landroid/widget/ListView;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0}, Lcom/auraudio/music/ui/adapters/FileAdapter;-><init>(Landroid/content/Context;Landroid/widget/ListView;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lcom/auraudio/music/ui/adapters/DownloadedAdapter$1;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/auraudio/music/ui/adapters/DownloadedAdapter$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadedAdapter;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;->mHandler:Landroid/os/Handler;

    .line 12
    .line 13
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;->downloadedFragment:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters/FileAdapter;->isDownloadFragment:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteCache(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/util/List;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;->downloadedFragment:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Ljava/lang/String;

    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;->downloadedFragment:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 25
    .line 26
    iget-object p3, p3, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->s:Ljava/util/List;

    .line 27
    .line 28
    new-instance v0, Ljava/io/File;

    .line 29
    .line 30
    invoke-direct {v0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p3, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-static {}, Landroid/os/Message;->obtain()Landroid/os/Message;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 p2, 0x1

    .line 42
    iput p2, p1, Landroid/os/Message;->what:I

    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadedAdapter;->mHandler:Landroid/os/Handler;

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 47
    .line 48
    .line 49
    :cond_1
    return-void
.end method

.method public deleteFile(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/io/File;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/auraudio/music/ui/adapters/FileAdapter;->deleteFile(Lcom/auraudio/music/smartplayer/meta/AudioItem;ILjava/io/File;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

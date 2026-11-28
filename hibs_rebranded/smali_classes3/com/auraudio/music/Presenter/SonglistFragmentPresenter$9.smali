.class Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->creatM3uPlaylist()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/io/File;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 12
    .line 13
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$000(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-static {}, Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService;->getProvider()Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->getInstance()Lcom/auraudio/music/smartplayer/utils/M3UHandler;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2, v1, v0}, Lcom/auraudio/music/smartplayer/utils/M3UHandler;->createM3UPlayList(Lcom/auraudio/music/smartplayer/meta/MetaDataProviderService$IMetaDataProvider;Ljava/io/File;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 32
    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$002(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :cond_0
    new-instance v0, Landroid/os/Message;

    .line 38
    .line 39
    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    .line 40
    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    iput v1, v0, Landroid/os/Message;->what:I

    .line 44
    .line 45
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter$9;->this$0:Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;

    .line 46
    .line 47
    invoke-static {v1}, Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;->access$800(Lcom/auraudio/music/Presenter/SonglistFragmentPresenter;)Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-wide/16 v2, 0x12c

    .line 52
    .line 53
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    .line 54
    .line 55
    .line 56
    return-void
.end method

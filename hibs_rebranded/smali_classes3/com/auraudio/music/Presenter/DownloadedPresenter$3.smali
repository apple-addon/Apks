.class Lcom/auraudio/music/Presenter/DownloadedPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/local/LocalMediaExplorer2$ILoadAudioInfosCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/DownloadedPresenter;->onClickFile(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/DownloadedPresenter;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/PathbaseAudioInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$100(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->val$position:I

    .line 12
    .line 13
    if-lt p1, v0, :cond_2

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$100(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->val$position:I

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 38
    .line 39
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->val$position:I

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioListInPosition(IZ)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-lez v1, :cond_1

    .line 55
    .line 56
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 57
    .line 58
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-nez v1, :cond_0

    .line 63
    .line 64
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 65
    .line 66
    new-instance v2, LP6/g;

    .line 67
    .line 68
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    iget-object v4, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 73
    .line 74
    invoke-static {v4}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-direct {v2, v3, v4}, LP6/g;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$202(Lcom/auraudio/music/Presenter/DownloadedPresenter;LP6/g;)LP6/g;

    .line 82
    .line 83
    .line 84
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 85
    .line 86
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1, p1, v0}, LP6/g;->l(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 91
    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 94
    .line 95
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, LP6/g;->m()V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$3;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 110
    .line 111
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    const v1, 0x7f13047f

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_2
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

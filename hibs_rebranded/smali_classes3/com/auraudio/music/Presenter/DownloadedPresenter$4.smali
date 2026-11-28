.class Lcom/auraudio/music/Presenter/DownloadedPresenter$4;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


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

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->val$position:I

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;",
            ">(",
            "Lcom/auraudio/music/smartplayer/medialist/MediaList<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->removeOnChangedListener(Lcom/auraudio/music/smartplayer/medialist/MediaList$OnChangedListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$100(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->val$position:I

    .line 15
    .line 16
    if-lt p1, v0, :cond_2

    .line 17
    .line 18
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 19
    .line 20
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$100(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iget v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->val$position:I

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iget v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->val$position:I

    .line 47
    .line 48
    const/4 v2, 0x1

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->audioListInPosition(IZ)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-lez v1, :cond_1

    .line 58
    .line 59
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 60
    .line 61
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-nez v1, :cond_0

    .line 66
    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 68
    .line 69
    new-instance v2, LP6/g;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    iget-object v4, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 76
    .line 77
    invoke-static {v4}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$000(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-direct {v2, v3, v4}, LP6/g;-><init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$202(Lcom/auraudio/music/Presenter/DownloadedPresenter;LP6/g;)LP6/g;

    .line 85
    .line 86
    .line 87
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 88
    .line 89
    invoke-static {v1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1, p1, v0}, LP6/g;->l(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 94
    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$200(Lcom/auraudio/music/Presenter/DownloadedPresenter;)LP6/g;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-virtual {p1}, LP6/g;->m()V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 107
    .line 108
    invoke-static {p1}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    iget-object v0, p0, Lcom/auraudio/music/Presenter/DownloadedPresenter$4;->this$0:Lcom/auraudio/music/Presenter/DownloadedPresenter;

    .line 113
    .line 114
    invoke-static {v0}, Lcom/auraudio/music/Presenter/DownloadedPresenter;->access$300(Lcom/auraudio/music/Presenter/DownloadedPresenter;)Landroid/app/Activity;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const v1, 0x7f13047f

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    :cond_2
    :goto_0
    return-void
.end method

.class Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;
.super Lcom/auraudio/music/helpers/MediaListOnChangeListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/SmbActivityPresenter;->onClickFile(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

.field final synthetic val$position:I

.field final synthetic val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/SmbActivityPresenter;ILcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->val$position:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-direct {p0}, Lcom/auraudio/music/helpers/MediaListOnChangeListener;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 2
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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iget v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->val$position:I

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    instance-of p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->val$position:I

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->get(I)Lcom/auraudio/music/smartplayer/mediaprovider/IMediaInfo;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 33
    .line 34
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 39
    .line 40
    const/4 v1, 0x2

    .line 41
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$502(Lcom/auraudio/music/Presenter/SmbActivityPresenter;I)I

    .line 42
    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 45
    .line 46
    iget-object v1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->val$subList:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$902(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 52
    .line 53
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 61
    .line 62
    invoke-static {p1}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-interface {p1}, Lt5/X$a;->k()V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/X$a;->k()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Presenter/SmbActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/SmbActivityPresenter;

    .line 11
    .line 12
    invoke-static {v0}, Lcom/auraudio/music/Presenter/SmbActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/SmbActivityPresenter;)Lt5/X$a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, p1}, Lt5/X$a;->E0(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

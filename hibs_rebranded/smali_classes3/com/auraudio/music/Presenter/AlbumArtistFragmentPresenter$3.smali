.class Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;
.super Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/plugin/localesource/ScanFileMe;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanEnd()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$2;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$2;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onScanStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$1;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$1;-><init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.class Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;->onScanStart()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3$1;->this$1:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter$3;->this$0:Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/auraudio/music/Presenter/AlbumArtistFragmentPresenter;->mView:Lt5/i$a;

    .line 6
    .line 7
    invoke-interface {v0}, Lt5/i$a;->k()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

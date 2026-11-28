.class Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/mediaprovider/MediaProviderManager$MediaProviderEventListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->registerProviderListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProviderChanged(Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->onClickCloseButton()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

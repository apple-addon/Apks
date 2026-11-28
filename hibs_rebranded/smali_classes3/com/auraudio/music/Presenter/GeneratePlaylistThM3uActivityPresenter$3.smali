.class Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/tools/SortCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->prepare()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public UpdateDate(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/GeneratePlaylistThM3uActivityPresenter;->mAdapter:Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/GeneratePlaylistThM3uListViewAdapter;->setdata(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

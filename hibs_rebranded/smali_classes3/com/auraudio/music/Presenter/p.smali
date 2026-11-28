.class public final synthetic Lcom/auraudio/music/Presenter/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/model/ItemModel;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Lcom/auraudio/music/smartplayer/model/ItemModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/p;->a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/p;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/p;->a:Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/p;->b:Lcom/auraudio/music/smartplayer/model/ItemModel;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;->v(Lcom/auraudio/music/Presenter/AlbumInfoActivityPresenter;Lcom/auraudio/music/smartplayer/model/ItemModel;)V

    return-void
.end method

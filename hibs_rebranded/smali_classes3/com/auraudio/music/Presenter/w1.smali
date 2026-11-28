.class public final synthetic Lcom/auraudio/music/Presenter/w1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/w1;->a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/w1;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/w1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/w1;->a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/w1;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/w1;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->b(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    return-void
.end method

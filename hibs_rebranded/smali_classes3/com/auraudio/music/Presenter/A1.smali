.class public final synthetic Lcom/auraudio/music/Presenter/A1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/r1$d;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/A1;->a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/A1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/A1;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/A1;->a:Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/A1;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/A1;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;->a(Lcom/auraudio/music/Presenter/FileExplorerActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;Ljava/lang/String;)V

    return-void
.end method

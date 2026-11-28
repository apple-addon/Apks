.class public final synthetic Lcom/auraudio/music/Presenter/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/P;->a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/P;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p3, p0, Lcom/auraudio/music/Presenter/P;->c:I

    iput-object p4, p0, Lcom/auraudio/music/Presenter/P;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/P;->a:Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/P;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v2, p0, Lcom/auraudio/music/Presenter/P;->c:I

    iget-object v3, p0, Lcom/auraudio/music/Presenter/P;->d:Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->v(Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;Lcom/auraudio/music/smartplayer/medialist/MediaList;ILjava/lang/String;)V

    return-void
.end method

.class public final synthetic Lcom/auraudio/music/Presenter/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/f;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/f;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/f;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p4, p0, Lcom/auraudio/music/Presenter/f;->d:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/f;->a:Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/f;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/f;->c:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v3, p0, Lcom/auraudio/music/Presenter/f;->d:I

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->x(Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

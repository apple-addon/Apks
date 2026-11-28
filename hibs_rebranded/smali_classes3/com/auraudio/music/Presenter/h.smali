.class public final synthetic Lcom/auraudio/music/Presenter/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/h;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p2, p0, Lcom/auraudio/music/Presenter/h;->b:I

    iput-object p3, p0, Lcom/auraudio/music/Presenter/h;->c:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/h;->a:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v1, p0, Lcom/auraudio/music/Presenter/h;->b:I

    iget-object v2, p0, Lcom/auraudio/music/Presenter/h;->c:Landroid/content/Context;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/AlbumArtistInfoActivityPresenter;->z(Lcom/auraudio/music/smartplayer/medialist/MediaList;ILandroid/content/Context;)V

    return-void
.end method

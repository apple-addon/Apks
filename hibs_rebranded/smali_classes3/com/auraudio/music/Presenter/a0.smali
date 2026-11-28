.class public final synthetic Lcom/auraudio/music/Presenter/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/a0;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/a0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iput p3, p0, Lcom/auraudio/music/Presenter/a0;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/a0;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/a0;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    iget v2, p0, Lcom/auraudio/music/Presenter/a0;->c:I

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/ArtistInfoActivityPresenter;->x(Landroid/content/Context;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    return-void
.end method

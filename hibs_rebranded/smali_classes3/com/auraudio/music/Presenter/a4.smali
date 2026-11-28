.class public final synthetic Lcom/auraudio/music/Presenter/a4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/a4;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/a4;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/a4;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/a4;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamAlbumInfoActivityPresenter;->w(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    return-void
.end method

.class public final synthetic Lcom/auraudio/music/Presenter/M5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/M5;->a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/M5;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/M5;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/M5;->a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/M5;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/M5;->c:Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;->b(Lcom/auraudio/music/Presenter/WebdavActivityPresenter$5;Ljava/lang/String;Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileAudioInfo;)V

    return-void
.end method

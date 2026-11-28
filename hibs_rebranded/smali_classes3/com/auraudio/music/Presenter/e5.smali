.class public final synthetic Lcom/auraudio/music/Presenter/e5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;

.field public final synthetic b:Lcom/auraudio/subsonicapi/entity/PodcastChannel;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;Lcom/auraudio/subsonicapi/entity/PodcastChannel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/e5;->a:Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/e5;->b:Lcom/auraudio/subsonicapi/entity/PodcastChannel;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/e5;->a:Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/e5;->b:Lcom/auraudio/subsonicapi/entity/PodcastChannel;

    invoke-static {v0, v1}, Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;->v(Lcom/auraudio/music/Presenter/StreamPodcastInfoActivityPresenter;Lcom/auraudio/subsonicapi/entity/PodcastChannel;)V

    return-void
.end method

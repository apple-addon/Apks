.class public final synthetic Lcom/auraudio/music/Presenter/O1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/LanActivityPresenter;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/O1;->a:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/O1;->b:Ljava/util/List;

    iput-boolean p3, p0, Lcom/auraudio/music/Presenter/O1;->c:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/O1;->a:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/O1;->b:Ljava/util/List;

    iget-boolean v2, p0, Lcom/auraudio/music/Presenter/O1;->c:Z

    invoke-static {v0, v1, v2}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->a(Lcom/auraudio/music/Presenter/LanActivityPresenter;Ljava/util/List;Z)V

    return-void
.end method

.class public final synthetic Lcom/auraudio/music/Presenter/H5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/H5;->a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/H5;->b:Ljava/lang/String;

    iput-object p3, p0, Lcom/auraudio/music/Presenter/H5;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/auraudio/music/Presenter/H5;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/auraudio/music/Presenter/H5;->e:Ljava/lang/String;

    iput-object p6, p0, Lcom/auraudio/music/Presenter/H5;->f:Ljava/lang/String;

    iput-boolean p7, p0, Lcom/auraudio/music/Presenter/H5;->g:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/H5;->a:Lcom/auraudio/music/Presenter/WebdavActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/H5;->b:Ljava/lang/String;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/H5;->c:Ljava/lang/String;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/H5;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/H5;->e:Ljava/lang/String;

    iget-object v5, p0, Lcom/auraudio/music/Presenter/H5;->f:Ljava/lang/String;

    iget-boolean v6, p0, Lcom/auraudio/music/Presenter/H5;->g:Z

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/Presenter/WebdavActivityPresenter;->b(Lcom/auraudio/music/Presenter/WebdavActivityPresenter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

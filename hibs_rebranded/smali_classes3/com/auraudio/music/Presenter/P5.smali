.class public final synthetic Lcom/auraudio/music/Presenter/P5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;

.field public final synthetic b:Lc7/n;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/P5;->a:Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/P5;->b:Lc7/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/P5;->a:Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/P5;->b:Lc7/n;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;->c(Lcom/auraudio/music/Presenter/WebdavListActivityPresenter;Lc7/n;Landroid/view/View;)V

    return-void
.end method

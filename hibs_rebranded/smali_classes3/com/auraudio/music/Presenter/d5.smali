.class public final synthetic Lcom/auraudio/music/Presenter/d5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/StreamListActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/StreamListActivityPresenter;Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/d5;->a:Lcom/auraudio/music/Presenter/StreamListActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/d5;->b:Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/d5;->a:Lcom/auraudio/music/Presenter/StreamListActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/d5;->b:Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/StreamListActivityPresenter;->a(Lcom/auraudio/music/Presenter/StreamListActivityPresenter;Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;Landroid/view/View;)V

    return-void
.end method

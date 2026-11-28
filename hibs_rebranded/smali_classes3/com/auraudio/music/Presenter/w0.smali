.class public final synthetic Lcom/auraudio/music/Presenter/w0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/w0;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/w0;->a:Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;

    check-cast p1, Lcom/auraudio/music/tools/IsFavoriteEvent;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;->c(Lcom/auraudio/music/Presenter/AudioPlayActivityPresenter;Lcom/auraudio/music/tools/IsFavoriteEvent;)V

    return-void
.end method

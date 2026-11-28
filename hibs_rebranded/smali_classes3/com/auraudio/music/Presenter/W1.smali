.class public final synthetic Lcom/auraudio/music/Presenter/W1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/W1;->a:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/W1;->a:Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;->b(Lcom/auraudio/music/Presenter/MainMusicActivityPresenter;)V

    return-void
.end method

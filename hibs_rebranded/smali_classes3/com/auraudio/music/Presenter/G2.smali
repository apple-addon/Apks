.class public final synthetic Lcom/auraudio/music/Presenter/G2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/G2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/G2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->updateUsbHidMessage()V

    return-void
.end method

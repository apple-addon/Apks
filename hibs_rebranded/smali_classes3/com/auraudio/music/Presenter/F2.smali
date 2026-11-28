.class public final synthetic Lcom/auraudio/music/Presenter/F2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hiby/music/sdk/MediaPlayer$OnUsbPreparedListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/F2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onUsbPrepared()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/F2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-virtual {v0}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->onUsbPrepared()V

    return-void
.end method

.class public final synthetic Lcom/auraudio/music/Presenter/M1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/LanActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/M1;->a:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/M1;->a:Lcom/auraudio/music/Presenter/LanActivityPresenter;

    invoke-static {v0}, Lcom/auraudio/music/Presenter/LanActivityPresenter;->c(Lcom/auraudio/music/Presenter/LanActivityPresenter;)V

    return-void
.end method

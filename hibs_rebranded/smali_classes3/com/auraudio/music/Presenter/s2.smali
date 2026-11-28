.class public final synthetic Lcom/auraudio/music/Presenter/s2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/s2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    return-void
.end method


# virtual methods
.method public final onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/s2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->q(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

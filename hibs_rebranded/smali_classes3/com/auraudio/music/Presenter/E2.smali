.class public final synthetic Lcom/auraudio/music/Presenter/E2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/E2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/E2;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    return-void
.end method


# virtual methods
.method public final onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/E2;->a:Lcom/auraudio/music/Presenter/PeqActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/E2;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/PeqActivityPresenter;->j(Lcom/auraudio/music/Presenter/PeqActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PeqData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

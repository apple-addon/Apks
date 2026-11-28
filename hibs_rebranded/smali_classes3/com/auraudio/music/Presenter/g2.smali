.class public final synthetic Lcom/auraudio/music/Presenter/g2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/soundeffect/PluginDataManager$OnSaveItemCallback;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field public final synthetic b:Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Presenter/g2;->a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    iput-object p2, p0, Lcom/auraudio/music/Presenter/g2;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    return-void
.end method


# virtual methods
.method public final onSuccess(Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/g2;->a:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/g2;->b:Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->e(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$MsebData;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    return-void
.end method

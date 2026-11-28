.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem$1;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem$1;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$DownloadPluginItem;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$800(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;->IsCanNotSavePluginvalues(Z)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/PluginDatabaseHelper$PliginDataUtils$Downloadlistener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public faild()V
    .locals 0

    return-void
.end method

.method public succed(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$302(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Z)Z

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$400(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 21
    .line 22
    invoke-static {v0, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->access$500(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;Ljava/util/List;)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable$2;->this$1:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;

    .line 26
    .line 27
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;->access$600(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$LoadOnlineDspRunnable;ZLjava/util/List;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

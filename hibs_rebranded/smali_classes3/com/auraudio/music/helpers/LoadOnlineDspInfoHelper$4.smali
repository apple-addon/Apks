.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->showUpgradeDialog(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

.field final synthetic val$needUpgrdgeList:Ljava/util/List;

.field final synthetic val$tipDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->val$needUpgrdgeList:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->val$tipDialog:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->val$needUpgrdgeList:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$700(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$4;->val$tipDialog:LP6/A;

    .line 9
    .line 10
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

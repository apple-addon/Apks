.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;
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

.field final synthetic val$tipDialog:LP6/A;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;->val$tipDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;->val$tipDialog:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$5;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$800(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-interface {p1, v0}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;->IsCanNotSavePluginvalues(Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

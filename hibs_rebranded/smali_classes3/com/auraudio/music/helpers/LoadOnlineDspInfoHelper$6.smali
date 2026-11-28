.class Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/DialogInterface$OnKeyListener;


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


# direct methods
.method public constructor <init>(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$6;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    const/4 p1, 0x4

    .line 2
    if-ne p2, p1, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$6;->this$0:Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;

    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;->access$800(Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper;)Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-interface {p1, p2}, Lcom/auraudio/music/helpers/LoadOnlineDspInfoHelper$IsCanNotSavePluginValuesLisenter;->IsCanNotSavePluginvalues(Z)V

    .line 12
    .line 13
    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

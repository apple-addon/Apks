.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemLongClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initLocalListView(Landroid/widget/ListView;Landroid/widget/AdapterView$OnItemClickListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)Z"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 4
    .line 5
    const p2, 0x7f1303fe

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 13
    .line 14
    invoke-static {p2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 23
    .line 24
    invoke-virtual {p2}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    if-nez p1, :cond_0

    .line 33
    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$19;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 35
    .line 36
    invoke-static {p1, p3}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1300(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    const/4 p1, 0x1

    .line 40
    return p1
.end method

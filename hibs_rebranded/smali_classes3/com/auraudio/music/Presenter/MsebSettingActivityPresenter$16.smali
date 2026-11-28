.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showTuningStyleDialog()V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$900(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p3}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebDateLocalAdapter;->updataViewShow(I)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;->getName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 27
    .line 28
    iget-object p2, p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const p3, 0x7f1303fe

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    if-nez p2, :cond_0

    .line 46
    .line 47
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 48
    .line 49
    invoke-virtual {p2, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->importCallback(Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 57
    .line 58
    iget-object p3, p3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 59
    .line 60
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    const-string p4, "mseb_data_is_checked"

    .line 65
    .line 66
    invoke-virtual {p2, p4, p1, p3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 70
    .line 71
    iget-object p2, p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 72
    .line 73
    invoke-interface {p2, p1}, Lt5/G$a;->F(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$16;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->resetProgress()V

    .line 80
    .line 81
    .line 82
    :goto_0
    return-void
.end method

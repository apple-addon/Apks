.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initRadioView(Landroid/view/View;)V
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
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 10
    .line 11
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 12
    .line 13
    iget-object p2, p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2}, LO5/g;->h(Landroid/content/Context;)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 26
    .line 27
    invoke-static {p2, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$6;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const p2, 0x7f130457

    .line 40
    .line 41
    .line 42
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method

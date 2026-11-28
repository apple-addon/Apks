.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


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

.field final synthetic val$listView:Landroid/widget/ListView;

.field final synthetic val$network_tips:Landroid/widget/TextView;

.field final synthetic val$online_list_layout:Landroid/view/View;

.field final synthetic val$radioGroup:Landroid/widget/RadioGroup;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/RadioGroup;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/ListView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$radioGroup:Landroid/widget/RadioGroup;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$online_list_layout:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$network_tips:Landroid/widget/TextView;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$listView:Landroid/widget/ListView;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$radioGroup:Landroid/widget/RadioGroup;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    if-eq p1, v1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$radioGroup:Landroid/widget/RadioGroup;

    .line 13
    .line 14
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$online_list_layout:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 23
    .line 24
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-static {p1}, LO5/g;->h(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$network_tips:Landroid/widget/TextView;

    .line 37
    .line 38
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$listView:Landroid/widget/ListView;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initOnlineData()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$listView:Landroid/widget/ListView;

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$7;->val$network_tips:Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    :goto_0
    return-void
.end method

.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->setEqsavaOnClickListener(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field final synthetic val$online_list_layout:Landroid/view/View;

.field final synthetic val$radioGroup:Landroid/widget/RadioGroup;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Landroid/widget/RadioGroup;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->val$radioGroup:Landroid/widget/RadioGroup;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->val$online_list_layout:Landroid/view/View;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->val$radioGroup:Landroid/widget/RadioGroup;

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
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->val$radioGroup:Landroid/widget/RadioGroup;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->val$online_list_layout:Landroid/view/View;

    .line 16
    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 27
    .line 28
    invoke-static {v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/app/Activity;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "Mseb_is_open"

    .line 33
    .line 34
    invoke-virtual {p1, v2, v1, v0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 35
    .line 36
    .line 37
    new-instance p1, LP6/l0;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$3;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Landroid/app/Activity;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-direct {p1, v1}, LP6/l0;-><init>(Landroid/content/Context;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, LP6/l0;->B(I)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, LP6/l0;->U()V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->showDleteDialog(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

.field final synthetic val$mDialog:LP6/A;

.field final synthetic val$position:I


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;ILP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->val$position:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->val$mDialog:LP6/A;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1000(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->val$position:I

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$1400(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/soundeffect/PluginDataManager$PluginDataItem;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$20;->val$mDialog:LP6/A;

    .line 21
    .line 22
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

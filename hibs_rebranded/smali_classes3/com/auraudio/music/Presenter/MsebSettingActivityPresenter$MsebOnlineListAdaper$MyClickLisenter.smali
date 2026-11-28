.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyClickLisenter"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;->this$1:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;->this$1:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 8
    .line 9
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 10
    .line 11
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;->this$1:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;

    .line 24
    .line 25
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 26
    .line 27
    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->access$500(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

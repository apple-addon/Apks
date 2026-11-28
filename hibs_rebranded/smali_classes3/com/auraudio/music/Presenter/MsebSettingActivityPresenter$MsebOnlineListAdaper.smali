.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MsebOnlineListAdaper"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "MsebOnlineListAdaper"


# instance fields
.field private myClickLisenter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;

.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 5
    .line 6
    iget-object p2, p2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 7
    .line 8
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    const v1, 0x7f0d00e8

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    :cond_0
    iget-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->myClickLisenter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;

    .line 20
    .line 21
    if-nez p3, :cond_1

    .line 22
    .line 23
    new-instance p3, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-direct {p3, p0, v1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;-><init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$1;)V

    .line 27
    .line 28
    .line 29
    iput-object p3, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->myClickLisenter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;

    .line 30
    .line 31
    :cond_1
    const p3, 0x7f0a087b

    .line 32
    .line 33
    .line 34
    invoke-virtual {p2, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object p3

    .line 38
    check-cast p3, Landroid/widget/TextView;

    .line 39
    .line 40
    const v1, 0x7f0a0241

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Landroid/widget/ImageView;

    .line 48
    .line 49
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-virtual {v1, v2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iget-object v2, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->myClickLisenter:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper$MyClickLisenter;

    .line 57
    .line 58
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->getItem(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 66
    .line 67
    if-eqz v2, :cond_3

    .line 68
    .line 69
    invoke-virtual {v2}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getDescribes()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    if-eqz v2, :cond_2

    .line 78
    .line 79
    const/4 v0, 0x4

    .line 80
    :cond_2
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 81
    .line 82
    .line 83
    :cond_3
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 84
    .line 85
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 86
    .line 87
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;

    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;->getShowName()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 98
    .line 99
    .line 100
    return-object p2
.end method

.method public setDataList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$MsebOnlineListAdaper;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mOnlineDataMSList:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 16
    .line 17
    .line 18
    return-void
.end method

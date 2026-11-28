.class Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VipOnClickListener"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a080f

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_3

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/online/df/DownloadSet;

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isHiFiVip()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 31
    .line 32
    iget-object p1, p1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 33
    .line 34
    const-string v0, "\u975e\u4f1a\u5458\u65e0\u6cd5\u8d2d\u4e70\u4e0b\u8f7d\u589e\u91cf\u5305\uff0c\u8bf7\u5148\u5f00\u901aHiFi\u97f3\u4e50\u4f1a\u5458\u3002"

    .line 35
    .line 36
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getHiFiDownloadData()Lcom/auraudio/music/online/df/HiFiDownloadData;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/HiFiDownloadData;->getCanBuy()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "N"

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 57
    .line 58
    iget-object p1, p1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 59
    .line 60
    const-string v0, "\u60a8\u5df2\u8d2d\u4e70\u4e0b\u8f7d\u589e\u91cf\u5305\uff0c\u8bf7\u589e\u91cf\u5305\u5230\u671f\u540e\u518d\u8fdb\u884c\u8d2d\u4e70\u3002"

    .line 61
    .line 62
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 67
    .line 68
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 69
    .line 70
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->access$300(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_2

    .line 75
    .line 76
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 77
    .line 78
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 79
    .line 80
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->access$400(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)Landroid/widget/CheckBox;

    .line 81
    .line 82
    .line 83
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 88
    .line 89
    iget-object v1, v1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 90
    .line 91
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/HibyPayTool;->requestHiFiDownloadPay(Landroid/app/Activity;Lcom/auraudio/music/online/df/DownloadSet;)V

    .line 96
    .line 97
    .line 98
    goto :goto_0

    .line 99
    :cond_2
    new-instance p1, Landroid/content/Intent;

    .line 100
    .line 101
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 102
    .line 103
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 104
    .line 105
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-class v1, Lcom/auraudio/music/Activity/Activity3/ChangeBindMobileActivity;

    .line 110
    .line 111
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 112
    .line 113
    .line 114
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 115
    .line 116
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 117
    .line 118
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 119
    .line 120
    .line 121
    :cond_3
    :goto_0
    return-void
.end method

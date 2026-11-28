.class Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VipOnClickListener"
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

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
    if-ne v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Lcom/auraudio/music/online/df/MonthlySet;

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MonthlySet;->getCanBuy()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "N"

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 29
    .line 30
    iget-object p1, p1, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 31
    .line 32
    const-string v0, "\u4f1a\u5458\u670d\u52a1\u8d2d\u4e70\u5df2\u8fbe\u4e0a\u9650\uff08\u6700\u9ad82\u5e74\uff09\uff0c\u8bf7\u5f85\u4f1a\u5458\u6709\u6548\u671f\u51cf\u5c11\u540e\u518d\u8fdb\u884c\u8d2d\u4e70\u3002"

    .line 33
    .line 34
    invoke-static {p1, v0}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;->access$100(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 39
    .line 40
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 41
    .line 42
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;->access$200(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;)Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_1

    .line 47
    .line 48
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 49
    .line 50
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;->access$300(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;)Landroid/widget/CheckBox;

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 60
    .line 61
    iget-object v1, v1, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1, p1}, Lcom/auraudio/music/tools/HibyPayTool;->requestHiFiMusicVipPay(Landroid/app/Activity;Lcom/auraudio/music/online/df/MonthlySet;)V

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    new-instance p1, Landroid/content/Intent;

    .line 72
    .line 73
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 74
    .line 75
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 76
    .line 77
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-class v1, Lcom/auraudio/music/Activity/Activity3/ChangeBindMobileActivity;

    .line 82
    .line 83
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;->this$1:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;

    .line 87
    .line 88
    iget-object v0, v0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 89
    .line 90
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_0
    return-void
.end method

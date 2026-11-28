.class public Lcom/auraudio/music/dingfang/bills/OrderListActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;
.implements Landroid/view/View$OnClickListener;


# instance fields
.field private data:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mImageButton_Back:Landroid/widget/ImageButton;

.field private mView_FailedLoad:Landroid/view/View;

.field private orderListAdapter:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

.field private order_list:Landroid/widget/ListView;

.field private pagerNumber:I

.field private pagerSum:I

.field private progBarDialog:LP6/s1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->data:Ljava/util/List;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerSum:I

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    iput v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerNumber:I

    .line 16
    .line 17
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerNumber:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerNumber:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerSum:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->pagerSum:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$200(Lcom/auraudio/music/dingfang/bills/OrderListActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->loadData(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$300(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->showDatasView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$400(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->data:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)Lcom/auraudio/music/dingfang/bills/OrderListAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->orderListAdapter:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->showFailedView()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$700(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)LP6/s1;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 2
    .line 3
    return-object p0
.end method

.method private synthetic lambda$onCreate$0(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private loadData(I)V
    .locals 8

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    new-instance v1, LP6/s1;

    .line 16
    .line 17
    const v2, 0x7f140154

    .line 18
    .line 19
    .line 20
    invoke-direct {v1, p0, v2}, LP6/s1;-><init>(Landroid/content/Context;I)V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 24
    .line 25
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 28
    .line 29
    .line 30
    new-instance v1, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->email()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    const/4 v5, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v3, 0x0

    .line 39
    move-object v2, v1

    .line 40
    move v6, p1

    .line 41
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 42
    .line 43
    .line 44
    new-instance p1, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;

    .line 45
    .line 46
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity$2;-><init>(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v1, p1}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest;->querybillsInfo(Lcom/auraudio/music/smartplayer/online/commodity/CriteriaInfo;Lcom/auraudio/music/smartplayer/online/commodity/CommodityRequest$CommodityInterface;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method private showDatasView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mView_FailedLoad:Landroid/view/View;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private showFailedView()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mView_FailedLoad:Landroid/view/View;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/dingfang/bills/OrderListActivity;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->lambda$onCreate$0(Z)V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a03e9

    .line 6
    .line 7
    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f0d0103

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0a07d2

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;

    .line 18
    .line 19
    new-instance v0, Lcom/auraudio/music/dingfang/bills/a;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/bills/a;-><init>(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout;->setOnSlidingFinish(Lcom/auraudio/music/ui/widgets/SlidingFinishFrameForLToRLayout$a;)V

    .line 25
    .line 26
    .line 27
    const p1, 0x7f0a0642

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroid/widget/ListView;

    .line 35
    .line 36
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 37
    .line 38
    new-instance p1, Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 39
    .line 40
    invoke-direct {p1, p0}, Lcom/auraudio/music/dingfang/bills/OrderListAdapter;-><init>(Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->orderListAdapter:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 48
    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->loadData(I)V

    .line 52
    .line 53
    .line 54
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 55
    .line 56
    new-instance v1, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;

    .line 57
    .line 58
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/bills/OrderListActivity$1;-><init>(Lcom/auraudio/music/dingfang/bills/OrderListActivity;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Landroid/widget/AbsListView;->setOnScrollListener(Landroid/widget/AbsListView$OnScrollListener;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->order_list:Landroid/widget/ListView;

    .line 65
    .line 66
    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 67
    .line 68
    .line 69
    const v0, 0x7f0a03e9

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/widget/ImageButton;

    .line 77
    .line 78
    iput-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mImageButton_Back:Landroid/widget/ImageButton;

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 81
    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mImageButton_Back:Landroid/widget/ImageButton;

    .line 84
    .line 85
    const v0, 0x7f1300fa

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 93
    .line 94
    .line 95
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mImageButton_Back:Landroid/widget/ImageButton;

    .line 96
    .line 97
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    const p1, 0x7f0a094a

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    check-cast p1, Landroid/widget/TextView;

    .line 108
    .line 109
    const v0, 0x7f1300bf

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    const p1, 0x7f0a0604

    .line 120
    .line 121
    .line 122
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iput-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->mView_FailedLoad:Landroid/view/View;

    .line 127
    .line 128
    const p1, 0x7f0a01ec

    .line 129
    .line 130
    .line 131
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->setStatusBarHeight(Landroid/view/View;)V

    .line 136
    .line 137
    .line 138
    return-void
.end method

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
    iget-object p1, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->orderListAdapter:Lcom/auraudio/music/dingfang/bills/OrderListAdapter;

    .line 2
    .line 3
    invoke-virtual {p1, p3}, Lcom/auraudio/music/dingfang/bills/OrderListAdapter;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;

    .line 8
    .line 9
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 10
    .line 11
    new-instance p3, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string p4, "mPurchaseOrderInfo : "

    .line 17
    .line 18
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->getBillNo()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance p2, Landroid/content/Intent;

    .line 36
    .line 37
    const-class p3, Lcom/auraudio/music/dingfang/bills/OrderListCommodityListActivity;

    .line 38
    .line 39
    invoke-direct {p2, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    const-string p3, "commodityInfo"

    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/commodity/PurchaseOrderInfo;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    invoke-virtual {p2, p3, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, p2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onStop()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/Activity/BaseActivity;->onStop()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/bills/OrderListActivity;->progBarDialog:LP6/s1;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

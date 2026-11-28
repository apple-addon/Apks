.class Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HifiVipInfoListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;,
        Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;
    }
.end annotation


# instance fields
.field private monthlySets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->setData(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/DownloadSet;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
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
    invoke-static {}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;->access$100()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/online/df/DownloadSet;

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment;

    .line 14
    .line 15
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    const p3, 0x7f0d02ba

    .line 24
    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    new-instance p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;

    .line 32
    .line 33
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;)V

    .line 34
    .line 35
    .line 36
    const v0, 0x7f0a0812

    .line 37
    .line 38
    .line 39
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->title_tv:Landroid/widget/TextView;

    .line 46
    .line 47
    const v0, 0x7f0a0811

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/TextView;

    .line 55
    .line 56
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->summary_tv:Landroid/widget/TextView;

    .line 57
    .line 58
    const v0, 0x7f0a0810

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroid/widget/TextView;

    .line 66
    .line 67
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->price_tv:Landroid/widget/TextView;

    .line 68
    .line 69
    const v0, 0x7f0a080f

    .line 70
    .line 71
    .line 72
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/widget/TextView;

    .line 77
    .line 78
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p3

    .line 88
    check-cast p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;

    .line 89
    .line 90
    :goto_0
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->title_tv:Landroid/widget/TextView;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/DownloadSet;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->summary_tv:Landroid/widget/TextView;

    .line 100
    .line 101
    const/16 v1, 0x8

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->price_tv:Landroid/widget/TextView;

    .line 107
    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 109
    .line 110
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 111
    .line 112
    .line 113
    const-string v2, "\u00a5"

    .line 114
    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/DownloadSet;->getPrice()F

    .line 119
    .line 120
    .line 121
    move-result v2

    .line 122
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 133
    .line 134
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;

    .line 135
    .line 136
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;-><init>(Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 143
    .line 144
    const-string v1, "\u8ba2\u8d2d"

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 150
    .line 151
    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    iget-object p3, p3, Lcom/auraudio/music/dingfang/HiFiDownloadTypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 159
    .line 160
    const/4 v0, 0x1

    .line 161
    invoke-virtual {p1, p3, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 162
    .line 163
    .line 164
    return-object p2
.end method

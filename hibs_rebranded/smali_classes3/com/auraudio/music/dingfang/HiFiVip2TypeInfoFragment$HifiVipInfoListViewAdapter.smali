.class Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HifiVipInfoListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;,
        Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;
    }
.end annotation


# instance fields
.field private monthlySets:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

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
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->setData(Ljava/util/List;)V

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
            "Lcom/auraudio/music/online/df/MonthlySet;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 9
    .line 10
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->monthlySets:Ljava/util/List;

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
    .locals 6

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->getItem(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/online/df/MonthlySet;

    .line 6
    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment;

    .line 10
    .line 11
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const p3, 0x7f0d02ba

    .line 20
    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;

    .line 28
    .line 29
    invoke-direct {p3, p0}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;)V

    .line 30
    .line 31
    .line 32
    const v0, 0x7f0a0812

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Landroid/widget/TextView;

    .line 40
    .line 41
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->title_tv:Landroid/widget/TextView;

    .line 42
    .line 43
    const v0, 0x7f0a0811

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    check-cast v0, Landroid/widget/TextView;

    .line 51
    .line 52
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->summary_tv:Landroid/widget/TextView;

    .line 53
    .line 54
    const v0, 0x7f0a0810

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    check-cast v0, Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->price_tv:Landroid/widget/TextView;

    .line 64
    .line 65
    const v0, 0x7f0a080f

    .line 66
    .line 67
    .line 68
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    check-cast v0, Landroid/widget/TextView;

    .line 73
    .line 74
    iput-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 75
    .line 76
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    check-cast p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;

    .line 85
    .line 86
    :goto_0
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->title_tv:Landroid/widget/TextView;

    .line 87
    .line 88
    new-instance v1, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MonthlySet;->getMonth()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    const-string v2, "\u4e2a\u6708\u4f1a\u5458"

    .line 101
    .line 102
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->summary_tv:Landroid/widget/TextView;

    .line 113
    .line 114
    new-instance v1, Ljava/lang/StringBuilder;

    .line 115
    .line 116
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 117
    .line 118
    .line 119
    const-string v2, "\u4e13\u8f91\u8d2d\u4e70"

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MonthlySet;->getDiscount()D

    .line 125
    .line 126
    .line 127
    move-result-wide v2

    .line 128
    const-wide/high16 v4, 0x4024000000000000L    # 10.0

    .line 129
    .line 130
    mul-double v2, v2, v4

    .line 131
    .line 132
    double-to-int v2, v2

    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v2, "\u6298"

    .line 137
    .line 138
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->price_tv:Landroid/widget/TextView;

    .line 149
    .line 150
    new-instance v1, Ljava/lang/StringBuilder;

    .line 151
    .line 152
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v2, "\u00a5"

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/MonthlySet;->getPrice()F

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 175
    .line 176
    new-instance v1, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;

    .line 177
    .line 178
    invoke-direct {v1, p0}, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$VipOnClickListener;-><init>(Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 182
    .line 183
    .line 184
    iget-object v0, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 185
    .line 186
    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iget-object p3, p3, Lcom/auraudio/music/dingfang/HiFiVip2TypeInfoFragment$HifiVipInfoListViewAdapter$ViewHolder;->pay_tv:Landroid/widget/TextView;

    .line 194
    .line 195
    const/4 v0, 0x1

    .line 196
    invoke-virtual {p1, p3, v0}, Lcom/auraudio/music/skinloader/a;->d(Landroid/view/View;Z)V

    .line 197
    .line 198
    .line 199
    return-object p2
.end method

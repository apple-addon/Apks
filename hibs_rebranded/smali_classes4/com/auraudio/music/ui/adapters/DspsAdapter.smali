.class public Lcom/auraudio/music/ui/adapters/DspsAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;,
        Lcom/auraudio/music/ui/adapters/DspsAdapter$CheckedChangeListener;
    }
.end annotation


# instance fields
.field private ENABLE:Ljava/lang/String;

.field private mContext:Landroid/content/Context;

.field private mData:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mInflater:Landroid/view/LayoutInflater;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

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
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

    .line 10
    .line 11
    const-string v0, "enable"

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->ENABLE:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mContext:Landroid/content/Context;

    .line 16
    .line 17
    const-string v0, "layout_inflater"

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/view/LayoutInflater;

    .line 24
    .line 25
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 26
    .line 27
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/DspsAdapter;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->ENABLE:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mInflater:Landroid/view/LayoutInflater;

    .line 5
    .line 6
    const v1, 0x7f0d0127

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, v1, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    new-instance p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;

    .line 14
    .line 15
    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;-><init>(Lcom/auraudio/music/ui/adapters/DspsAdapter;)V

    .line 16
    .line 17
    .line 18
    const v1, 0x7f0a0298

    .line 19
    .line 20
    .line 21
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->dspName:Landroid/widget/TextView;

    .line 28
    .line 29
    const v1, 0x7f0a02aa

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Landroid/widget/CheckBox;

    .line 37
    .line 38
    iput-object v1, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 39
    .line 40
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    check-cast p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;

    .line 49
    .line 50
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

    .line 51
    .line 52
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 57
    .line 58
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->dspName:Landroid/widget/TextView;

    .line 59
    .line 60
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v2, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 68
    .line 69
    const/4 v2, 0x0

    .line 70
    invoke-virtual {v1, v2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 71
    .line 72
    .line 73
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    iget-object v2, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 78
    .line 79
    const v3, 0x7f0804c4

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 83
    .line 84
    .line 85
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->ENABLE:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v1, p1, v2}, Lcom/hiby/music/sdk/util/DspUtil;->GetDspInfoInt(ILjava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    const/4 v2, 0x1

    .line 96
    if-lt v1, v2, :cond_1

    .line 97
    .line 98
    iget-object v0, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 101
    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_1
    iget-object v1, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 105
    .line 106
    invoke-virtual {v1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 107
    .line 108
    .line 109
    :goto_1
    iget-object p3, p3, Lcom/auraudio/music/ui/adapters/DspsAdapter$ViewHolder;->diable:Landroid/widget/CheckBox;

    .line 110
    .line 111
    new-instance v0, Lcom/auraudio/music/ui/adapters/DspsAdapter$CheckedChangeListener;

    .line 112
    .line 113
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/ui/adapters/DspsAdapter$CheckedChangeListener;-><init>(Lcom/auraudio/music/ui/adapters/DspsAdapter;I)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p3, v0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 117
    .line 118
    .line 119
    return-object p2
.end method

.method public setData(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/DspPluginItemInfo;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DspsAdapter;->mData:Ljava/util/List;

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
